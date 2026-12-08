package com.zxy.video.danmuku.danmaku.loader;

import com.zxy.video.danmuku.danmaku.parser.IDataSource;
import java.io.InputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface ILoader {
    IDataSource<?> getDataSource();

    void load(InputStream in) throws IllegalDataException;

    void load(String uri) throws IllegalDataException;
}
