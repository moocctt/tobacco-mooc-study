package com.zxy.video.danmuku.danmaku.renderer.android;

import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.model.IDisplayer;
import com.zxy.video.danmuku.danmaku.model.android.Danmakus;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DanmakusRetainer {
    private IDanmakusRetainer fbdrInstance;
    private IDanmakusRetainer ftdrInstance;
    private IDanmakusRetainer lrdrInstance;
    private IDanmakusRetainer rldrInstance;

    private static class AlignBottomRetainer extends FTDanmakusRetainer {
        protected RetainerConsumer mConsumer;
        protected Danmakus mVisibleDanmakus;

        protected class RetainerConsumer extends IDanmakus.Consumer<BaseDanmaku, RetainerState> {
            public IDisplayer disp;
            public BaseDanmaku drawItem;
            public BaseDanmaku firstItem;
            int lines;
            public BaseDanmaku removeItem;
            final /* synthetic */ AlignBottomRetainer this$0;
            float topPos;
            boolean willHit;

            /* JADX WARN: Invalid debug info offset */
            protected RetainerConsumer(final AlignBottomRetainer this$0) {
            }

            /* JADX WARN: Invalid debug info offset */
            /* JADX INFO: renamed from: accept, reason: avoid collision after fix types in other method */
            public int accept2(BaseDanmaku item) {
                return 0;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public /* bridge */ /* synthetic */ int accept(BaseDanmaku item) {
                return 0;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public void before() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public RetainerState result() {
                return null;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public /* bridge */ /* synthetic */ RetainerState result() {
                return null;
            }
        }

        /* JADX WARN: Invalid debug info offset */
        private AlignBottomRetainer() {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ AlignBottomRetainer(AnonymousClass1 anonymousClass1) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.renderer.android.DanmakusRetainer.AlignTopRetainer, com.zxy.video.danmuku.danmaku.renderer.android.DanmakusRetainer.IDanmakusRetainer
        public void clear() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.renderer.android.DanmakusRetainer.AlignTopRetainer, com.zxy.video.danmuku.danmaku.renderer.android.DanmakusRetainer.IDanmakusRetainer
        public void fix(BaseDanmaku drawItem, IDisplayer disp, Verifier verifier) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.renderer.android.DanmakusRetainer.FTDanmakusRetainer, com.zxy.video.danmuku.danmaku.renderer.android.DanmakusRetainer.AlignTopRetainer
        protected boolean isOutVerticalEdge(boolean overwriteInsert, BaseDanmaku drawItem, IDisplayer disp, float topPos, BaseDanmaku firstItem, BaseDanmaku lastItem) {
            return false;
        }
    }

    private static class AlignTopRetainer implements IDanmakusRetainer {
        protected boolean mCancelFixingFlag;
        protected RetainerConsumer mConsumer;
        protected Danmakus mVisibleDanmakus;

        protected class RetainerConsumer extends IDanmakus.Consumer<BaseDanmaku, RetainerState> {
            public IDisplayer disp;
            public BaseDanmaku drawItem;
            public BaseDanmaku firstItem;
            public BaseDanmaku insertItem;
            public BaseDanmaku lastItem;
            int lines;
            public BaseDanmaku minRightRow;
            boolean overwriteInsert;
            boolean shown;
            final /* synthetic */ AlignTopRetainer this$0;
            boolean willHit;

            /* JADX WARN: Invalid debug info offset */
            protected RetainerConsumer(final AlignTopRetainer this$0) {
            }

            /* JADX WARN: Invalid debug info offset */
            /* JADX INFO: renamed from: accept, reason: avoid collision after fix types in other method */
            public int accept2(BaseDanmaku item) {
                return 0;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public /* bridge */ /* synthetic */ int accept(BaseDanmaku item) {
                return 0;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public void before() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public RetainerState result() {
                return null;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
            public /* bridge */ /* synthetic */ RetainerState result() {
                return null;
            }
        }

        /* JADX WARN: Invalid debug info offset */
        private AlignTopRetainer() {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ AlignTopRetainer(AnonymousClass1 anonymousClass1) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.renderer.android.DanmakusRetainer.IDanmakusRetainer
        public void clear() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.renderer.android.DanmakusRetainer.IDanmakusRetainer
        public void fix(BaseDanmaku drawItem, IDisplayer disp, Verifier verifier) {
        }

        /* JADX WARN: Invalid debug info offset */
        protected boolean isOutVerticalEdge(boolean overwriteInsert, BaseDanmaku drawItem, IDisplayer disp, float topPos, BaseDanmaku firstItem, BaseDanmaku lastItem) {
            return false;
        }
    }

    private static class FTDanmakusRetainer extends AlignTopRetainer {
        /* JADX WARN: Invalid debug info offset */
        private FTDanmakusRetainer() {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ FTDanmakusRetainer(AnonymousClass1 anonymousClass1) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.renderer.android.DanmakusRetainer.AlignTopRetainer
        protected boolean isOutVerticalEdge(boolean overwriteInsert, BaseDanmaku drawItem, IDisplayer disp, float topPos, BaseDanmaku firstItem, BaseDanmaku lastItem) {
            return false;
        }
    }

    public interface IDanmakusRetainer {
        void clear();

        void fix(BaseDanmaku drawItem, IDisplayer disp, Verifier verifier);
    }

    private static class RetainerState {
        public BaseDanmaku firstItem;
        public BaseDanmaku insertItem;
        public BaseDanmaku lastItem;
        public int lines;
        public BaseDanmaku minRightRow;
        public boolean overwriteInsert;
        public BaseDanmaku removeItem;
        public boolean shown;
        public boolean willHit;

        /* JADX WARN: Invalid debug info offset */
        private RetainerState() {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ RetainerState(AnonymousClass1 anonymousClass1) {
        }
    }

    public interface Verifier {
        boolean skipLayout(BaseDanmaku danmaku, float fixedTop, int lines, boolean willHit);
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakusRetainer(boolean alignBottom) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void alignBottom(boolean alignBottom) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void clear() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void fix(BaseDanmaku danmaku, IDisplayer disp, Verifier verifier) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void release() {
    }
}
