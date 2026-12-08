//go:build linux

package main

import (
	"bytes"
	"fmt"
	"io"
	"os"
	"strconv"
	"strings"
	"syscall"
	"time"
)

// ptrace_dump: attach 到进程，读 /proc/pid/mem 找 dex magic，dump 出 dex 文件。
// 用法: ptrace_dump <pid> <outdir>
func main() {
	if len(os.Args) != 3 {
		fmt.Fprintln(os.Stderr, "usage: ptrace_dump PID OUTDIR")
		os.Exit(2)
	}
	pid, err := strconv.Atoi(os.Args[1])
	if err != nil {
		fmt.Fprintln(os.Stderr, "bad pid")
		os.Exit(2)
	}
	outdir := os.Args[2]
	os.MkdirAll(outdir, 0o755)

	fmt.Printf("ATTACH pid=%d\n", pid)
	t0 := time.Now()
	if err := syscall.PtraceAttach(pid); err != nil {
		fmt.Printf("ATTACH_FAILED %v\n", err)
		os.Exit(1)
	}
	fmt.Printf("attached in %v\n", time.Since(t0))

	// attach 所有线程
	if entries, err := os.ReadDir(fmt.Sprintf("/proc/%d/task", pid)); err == nil {
		for _, item := range entries {
			if tid, perr := strconv.Atoi(item.Name()); perr == nil && tid != pid {
				syscall.PtraceAttach(tid)
			}
		}
	}

	// 读 maps，找候选区域（匿名可读，含 dex 可能）
	mapsData, err := os.ReadFile(fmt.Sprintf("/proc/%d/maps", pid))
	if err != nil {
		fmt.Printf("MAPS_ERR %v\n", err)
		os.Exit(3)
	}
	memFile, err := os.Open(fmt.Sprintf("/proc/%d/mem", pid))
	if err != nil {
		fmt.Printf("MEM_ERR %v\n", err)
		os.Exit(3)
	}
	defer memFile.Close()

	magic := []byte("dex\n")
	count := 0
	for _, line := range strings.Split(string(mapsData), "\n") {
		line = strings.TrimSpace(line)
		if line == "" {
			continue
		}
		fields := strings.Fields(line)
		if len(fields) < 6 {
			continue
		}
		addrRange := fields[0]
		perms := fields[1]
		path := ""
		if len(fields) >= 6 {
			path = fields[len(fields)-1]
		}
		// 只扫可读区域
		if !strings.Contains(perms, "r") {
			continue
		}
		// 跳过系统库映射（dex 通常在匿名区域）
		if strings.HasPrefix(path, "/") && (strings.Contains(path, ".so") || strings.Contains(path, ".apk") || strings.Contains(path, ".jar") || strings.Contains(path, ".oat") || strings.Contains(path, ".vdex")) {
			continue
		}
		parts := strings.Split(addrRange, "-")
		if len(parts) != 2 {
			continue
		}
		start, err1 := strconv.ParseUint(parts[0], 16, 64)
		end, err2 := strconv.ParseUint(parts[1], 16, 64)
		if err1 != nil || err2 != nil || end <= start {
			continue
		}
		size := end - start
		// dex 区域通常 > 1KB
		if size < 0x1000 {
			continue
		}
		// 读整个区域找 magic（分块读）
		buf := make([]byte, 0, 1<<20)
		chunk := make([]byte, 1<<20)
		offset := start
		for offset < end {
			n := end - offset
			if n > uint64(len(chunk)) {
				n = uint64(len(chunk))
			}
			rn, rerr := memFile.ReadAt(chunk[:n], int64(offset))
			if rn > 0 {
				buf = append(buf, chunk[:rn]...)
				if idx := bytes.Index(buf, magic); idx >= 0 {
					// 找到了 dex magic，读 dex header 的 file_size
					dexAddr := start + uint64(idx) - uint64(len(buf)) + uint64(rn) // 计算绝对地址
					// 简化：直接从 magic 位置读 file_size
					hdr := make([]byte, 0x70)
					absOff := int64(start + uint64(idx) - uint64(len(buf)-rn))
					if _, herr := memFile.ReadAt(hdr, absOff); herr == nil {
						fileSize := uint32(hdr[0x20]) | uint32(hdr[0x21])<<8 | uint32(hdr[0x22])<<16 | uint32(hdr[0x23])<<24
						if fileSize > 0x100 && fileSize < 0x8000000 {
							// dump
							fn := fmt.Sprintf("%s/dump_%x_%d.dex", outdir, absOff, fileSize)
							if f, ferr := os.Create(fn); ferr == nil {
								remaining := int64(fileSize)
								b2 := make([]byte, 1<<20)
								for remaining > 0 {
									rn2 := int64(1 << 20)
									if remaining < rn2 {
										rn2 = remaining
									}
									rn3, _ := memFile.ReadAt(b2[:rn2], absOff+int64(fileSize)-remaining)
									if rn3 <= 0 {
										break
									}
									f.Write(b2[:rn3])
									remaining -= int64(rn3)
								}
								f.Close()
								fmt.Printf("DEX_FOUND addr=0x%x size=%d -> %s\n", absOff, fileSize, fn)
								count++
							}
						}
					}
					_ = dexAddr
				}
				// 保留尾部用于跨块匹配
				if len(buf) > len(magic) {
					buf = buf[len(buf)-len(magic):]
				}
			}
			if rerr != nil || rn <= 0 {
				break
			}
			offset += uint64(rn)
		}
	}
	fmt.Printf("DONE count=%d elapsed=%v\n", count, time.Since(t0))

	// detach 所有线程
	if entries, err := os.ReadDir(fmt.Sprintf("/proc/%d/task", pid)); err == nil {
		for _, item := range entries {
			if tid, perr := strconv.Atoi(item.Name()); perr == nil {
				syscall.PtraceDetach(tid)
			}
		}
	}
	_ = io.Discard
}
