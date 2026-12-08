package com.zxy.video.danmuku.impl;

import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.DanmakuTimer;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.model.IDisplayer;
import com.zxy.video.danmuku.danmaku.model.android.DanmakuContext;
import com.zxy.video.danmuku.danmaku.model.android.Danmakus;
import com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class BiliDanmukuParser extends BaseDanmakuParser {
    protected float mDispScaleX;
    protected float mDispScaleY;

    public class XmlContentHandler extends DefaultHandler {
        private static final String TRUE_STRING = "true";
        public boolean completed;
        public int index;
        public BaseDanmaku item;
        public Danmakus result;
        final /* synthetic */ BiliDanmukuParser this$0;

        /* JADX WARN: Invalid debug info offset */
        public XmlContentHandler(final BiliDanmukuParser this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        private String decodeXmlString(String title) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0049
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] r31, int r32, int r33) {
            /*
                Method dump skipped, instruction units count: 637
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.impl.BiliDanmukuParser.XmlContentHandler.characters(char[], int, int):void");
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endDocument() throws SAXException {
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x003c
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(java.lang.String r1, java.lang.String r2, java.lang.String r3) throws org.xml.sax.SAXException {
            /*
                r0 = this;
                return
            L45:
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.impl.BiliDanmukuParser.XmlContentHandler.endElement(java.lang.String, java.lang.String, java.lang.String):void");
        }

        /* JADX WARN: Invalid debug info offset */
        public Danmakus getResult() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startDocument() throws SAXException {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuContext access$000(BiliDanmukuParser biliDanmukuParser) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ float access$100(BiliDanmukuParser biliDanmukuParser, String str) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuContext access$1000(BiliDanmukuParser biliDanmukuParser) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuContext access$1100(BiliDanmukuParser biliDanmukuParser) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuContext access$1200(BiliDanmukuParser biliDanmukuParser) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$200(BiliDanmukuParser biliDanmukuParser, String str) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ long access$300(BiliDanmukuParser biliDanmukuParser, String str) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuContext access$400(BiliDanmukuParser biliDanmukuParser) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuContext access$500(BiliDanmukuParser biliDanmukuParser) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ float access$600(BiliDanmukuParser biliDanmukuParser) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuTimer access$700(BiliDanmukuParser biliDanmukuParser) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuContext access$800(BiliDanmukuParser biliDanmukuParser) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$900(BiliDanmukuParser biliDanmukuParser, String str) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    private boolean isPercentageNumber(String number) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    private float parseFloat(String floatStr) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    private int parseInteger(String intStr) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private long parseLong(String longStr) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser
    public /* bridge */ /* synthetic */ IDanmakus parse() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0008
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser
    public com.zxy.video.danmuku.danmaku.model.android.Danmakus parse() {
        /*
            r4 = this;
            r0 = 0
            return r0
        L25:
        L2a:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.impl.BiliDanmukuParser.parse():com.zxy.video.danmuku.danmaku.model.android.Danmakus");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser
    public BaseDanmakuParser setDisplayer(IDisplayer disp) {
        return null;
    }

    static {
        System.setProperty("org.xml.sax.driver", "org.xmlpull.v1.sax2.Driver");
    }
}
