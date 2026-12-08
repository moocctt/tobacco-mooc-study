//go:build linux

package main

import (
	"fmt"
	"os"
	"strconv"
	"syscall"
	"time"
)

// dump_range: ptrace attach 后 dump 指定地址范围到文件。
// 用法: dump_range <pid> <start_hex> <end_hex> <outfile>
func main() {
	if len(os.Args) != 5 {
		fmt.Fprintln(os.Stderr, "usage: dump_range PID START_HEX END_HEX OUTFILE")
		os.Exit(2)
	}
	pid, _ := strconv.Atoi(os.Args[1])
	start, _ := strconv.ParseUint(os.Args[2], 16, 64)
	end, _ := strconv.ParseUint(os.Args[3], 16, 64)
	out := os.Args[4]

	if err := syscall.PtraceAttach(pid); err != nil {
		fmt.Printf("ATTACH_FAILED %v\n", err)
		os.Exit(1)
	}
	t0 := time.Now()

	memFile, err := os.Open(fmt.Sprintf("/proc/%d/mem", pid))
	if err != nil {
		fmt.Printf("MEM_ERR %v\n", err)
		os.Exit(3)
	}
	defer memFile.Close()

	f, err := os.Create(out)
	if err != nil {
		fmt.Printf("CREATE_ERR %v\n", err)
		os.Exit(4)
	}
	defer f.Close()

	buf := make([]byte, 1<<20)
	offset := start
	for offset < end {
		n := end - offset
		if n > uint64(len(buf)) {
			n = uint64(len(buf))
		}
		rn, rerr := memFile.ReadAt(buf[:n], int64(offset))
		if rn > 0 {
			f.Write(buf[:rn])
		}
		if rerr != nil || rn <= 0 {
			break
		}
		offset += uint64(rn)
	}
	fmt.Printf("DUMPED %s range=0x%x-0x%x bytes=%d elapsed=%v\n", out, start, end, offset-start, time.Since(t0))

	syscall.PtraceDetach(pid)
}
