package com.zxy.video.danmuku.danmaku.renderer.android;

import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.DanmakuTimer;
import com.zxy.video.danmuku.danmaku.model.ICacheManager;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.model.IDisplayer;
import com.zxy.video.danmuku.danmaku.model.android.DanmakuContext;
import com.zxy.video.danmuku.danmaku.renderer.IRenderer;
import com.zxy.video.danmuku.danmaku.renderer.Renderer;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DanmakuRenderer extends Renderer {
    private ICacheManager mCacheManager;
    private Consumer mConsumer;
    private final DanmakuContext mContext;
    private final DanmakusRetainer mDanmakusRetainer;
    private IRenderer.OnDanmakuShownListener mOnDanmakuShownListener;
    private DanmakuTimer mStartTimer;
    private DanmakusRetainer.Verifier mVerifier;
    private final DanmakusRetainer.Verifier verifier;

    /* JADX INFO: renamed from: com.zxy.video.danmuku.danmaku.renderer.android.DanmakuRenderer$1, reason: invalid class name */
    class AnonymousClass1 implements DanmakusRetainer.Verifier {
        final /* synthetic */ DanmakuRenderer this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final DanmakuRenderer this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.renderer.android.DanmakusRetainer.Verifier
        public boolean skipLayout(BaseDanmaku danmaku, float fixedTop, int lines, boolean willHit) {
            return false;
        }
    }

    private class Consumer extends IDanmakus.DefaultConsumer<BaseDanmaku> {
        public IDisplayer disp;
        private BaseDanmaku lastItem;
        public IRenderer.RenderingState renderingState;
        public long startRenderTime;
        final /* synthetic */ DanmakuRenderer this$0;

        /* JADX WARN: Invalid debug info offset */
        private Consumer(final DanmakuRenderer this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ Consumer(DanmakuRenderer danmakuRenderer, AnonymousClass1 anonymousClass1) {
        }

        /* JADX WARN: Invalid debug info offset */
        public int accept(BaseDanmaku drawItem) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
        public /* bridge */ /* synthetic */ int accept(Object drawItem) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer
        public void after() {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuRenderer(DanmakuContext config) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuContext access$000(DanmakuRenderer danmakuRenderer) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ICacheManager access$100(DanmakuRenderer danmakuRenderer) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakusRetainer.Verifier access$200(DanmakuRenderer danmakuRenderer) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakusRetainer access$300(DanmakuRenderer danmakuRenderer) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ IRenderer.OnDanmakuShownListener access$400(DanmakuRenderer danmakuRenderer) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ DanmakuTimer access$500(DanmakuRenderer danmakuRenderer) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.renderer.IRenderer
    public void alignBottom(boolean enable) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.renderer.IRenderer
    public void clear() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.renderer.IRenderer
    public void clearRetainer() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.renderer.IRenderer
    public void draw(final IDisplayer disp, IDanmakus danmakus, long startRenderTime, final IRenderer.RenderingState renderingState) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.renderer.IRenderer
    public void release() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.renderer.IRenderer
    public void removeOnDanmakuShownListener() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.renderer.IRenderer
    public void setCacheManager(ICacheManager cacheManager) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.renderer.IRenderer
    public void setOnDanmakuShownListener(IRenderer.OnDanmakuShownListener onDanmakuShownListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.renderer.IRenderer
    public void setVerifierEnabled(boolean enabled) {
    }
}
