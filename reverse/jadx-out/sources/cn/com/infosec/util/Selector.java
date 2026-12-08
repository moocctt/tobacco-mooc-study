package cn.com.infosec.util;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public interface Selector extends Cloneable {
    Object clone();

    boolean match(Object obj);
}
