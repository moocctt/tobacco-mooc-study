package com.zxy.studentapp.business.epub.activity;

import android.app.FragmentTransaction;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.zxy.studentapp.R;
import com.zxy.studentapp.business.epub.controller.LanguageChooser;
import com.zxy.studentapp.business.epub.inter.EPUBImpl;
import com.zxy.studentapp.business.epub.ui.EpudDirView;
import com.zxy.studentapp.business.epub.ui.SFPopupWindow;
import com.zxy.studentapp.business.epub.util.ContentItem;
import com.zxy.studentapp.business.epub.util.EpubManipulator;
import com.zxy.studentapp.business.epub.util.EpubMenuBean;
import com.zxy.studentapp.business.epub.util.EpubNavigator;
import com.zxy.studentapp.business.epub.util.SplitPanel;
import com.zxy.studentapp.business.share.SharePopupWindow;
import com.zxy.studentapp.common.bean.MediaPlayBean;
import com.zxy.studentapp.common.view.TitleView;
import com.zxy.video.Constants;
import java.util.ArrayList;
import java.util.List;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class EpubMainActivity extends MediaBaseActivity implements View.OnClickListener {
    public static final String BOOK_PATH_KEY = "path";
    public static final String FONT_SIZE_VALUE = "fontSizeValue";
    public static final String SPIN_BACKCOLOR_VALUE = "spinBackColorValue";
    public static final String SPIN_COLOR_VALUE = "spinColorValue";
    public static int bookSelector;
    public static EPUBImpl epubImpl;
    private RelativeLayout alphaDirLayout;
    private ImageView back_btn;
    private EpudDirView dirLayout;
    private TextView docNameText;
    private EpubManipulator epubManipulator;
    private TextView epub_content;
    private ImageView iv_open;
    LinearLayout ll_decrease_size;
    LinearLayout ll_default_size;
    LinearLayout ll_increase_size;
    LinearLayout ll_more;
    private View loadingLayout;
    private LinearLayout mainLayout;
    private ImageView maskImg;
    public EpubNavigator navigator;
    LinearLayout option_wrapper_layout;
    private TextView pageNumber;
    private SeekBar pageSlider;
    protected int panelCount;
    private String path;
    private SFPopupWindow popupWindow;
    SharedPreferences preferences;
    protected String[] settings;
    private SharePopupWindow sharePopupWindow;
    public int size;
    private TitleView titleView;
    private List<String> titles;
    private ArrayList<EpubMenuBean> epubMenuBeen = new ArrayList<>();
    private Runnable timeRun = null;
    private boolean initFlag = false;
    private Handler mHandler = new Handler(new Handler.Callback(this) { // from class: com.zxy.studentapp.business.epub.activity.EpubMainActivity.5
        final /* synthetic */ EpubMainActivity this$0;

        /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.activity.EpubMainActivity$5$1, reason: invalid class name */
        class AnonymousClass1 implements SeekBar.OnSeekBarChangeListener {
            final /* synthetic */ AnonymousClass5 this$1;

            /* JADX WARN: Invalid debug info offset */
            AnonymousClass1(final AnonymousClass5 this$1) {
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0014
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // android.os.Handler.Callback
        public boolean handleMessage(android.os.Message r6) {
            /*
                Method dump skipped, instruction units count: 266
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.epub.activity.EpubMainActivity.AnonymousClass5.handleMessage(android.os.Message):boolean");
        }
    });

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.activity.EpubMainActivity$4, reason: invalid class name */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ EpubMainActivity this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass4(final EpubMainActivity this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0080
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.lang.Runnable
        public void run() {
            /*
                r4 = this;
                return
            La2:
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.epub.activity.EpubMainActivity.AnonymousClass4.run():void");
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.activity.EpubMainActivity$6, reason: invalid class name */
    class AnonymousClass6 implements EpubNavigator.UiInterFace {
        final /* synthetic */ EpubMainActivity this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass6(final EpubMainActivity this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.studentapp.business.epub.util.EpubNavigator.UiInterFace
        public void afterUIContol() {
        }
    }

    class L implements View.OnClickListener {
        final /* synthetic */ EpubMainActivity this$0;

        /* JADX WARN: Invalid debug info offset */
        L(final EpubMainActivity this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    static {
        C.i(33554550);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void finishThis();

    private native void playBack();

    private native void startThread();

    public native int getHeight();

    @Override // com.zxy.studentapp.business.epub.activity.MediaBaseActivity
    public native MediaPlayBean getMediaPlayBean();

    public native TextView getPageNumber();

    public native SeekBar getPageSlider();

    @Override // com.zxy.studentapp.business.epub.activity.MediaBaseActivity
    public float getProgress() {
        return 0.0f;
    }

    @Override // com.zxy.studentapp.business.epub.activity.MediaBaseActivity
    public native int getVideoViewCurrentPosition();

    public native int getWidth();

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

    @Override // android.app.Activity
    protected native void onDestroy();

    @Override // com.zxy.studentapp.business.epub.activity.MediaBaseActivity, android.app.Activity
    protected native void onPause();

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        return true;
    }

    @Override // com.zxy.studentapp.business.epub.activity.MediaBaseActivity, android.app.Activity
    protected native void onResume();

    public native void setCSS();

    @Override // com.zxy.studentapp.business.epub.activity.MediaBaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_epubmain);
        this.titleView = (TitleView) findViewById(R.id.topBar0Main);
        this.mainLayout = (LinearLayout) findViewById(R.id.MainLayout);
        this.alphaDirLayout = (RelativeLayout) findViewById(R.id.dir_bg_layout);
        this.maskImg = (ImageView) findViewById(2131231424);
        ImageView backView = this.titleView.getBackView();
        this.back_btn = backView;
        backView.setOnClickListener(new View.OnClickListener(this) { // from class: com.zxy.studentapp.business.epub.activity.EpubMainActivity.1
            final /* synthetic */ EpubMainActivity this$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
            }
        });
        this.docNameText = this.titleView.getTitleTv();
        ImageView moreView = this.titleView.getMoreView();
        this.iv_open = moreView;
        moreView.setOnClickListener(new View.OnClickListener(this) { // from class: com.zxy.studentapp.business.epub.activity.EpubMainActivity.2
            final /* synthetic */ EpubMainActivity this$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
            }
        });
        this.loadingLayout = findViewById(R.id.loadingLayout);
        this.epub_content = (TextView) findViewById(R.id.epub_content);
        EpudDirView epudDirView = (EpudDirView) findViewById(R.id.dirLayout);
        this.dirLayout = epudDirView;
        epudDirView.setActivity(this);
        this.loadingLayout.setVisibility(0);
        this.navigator = new EpubNavigator(2, this);
        this.pageSlider = (SeekBar) findViewById(R.id.pageSlider);
        TextView textView = (TextView) findViewById(R.id.pageNumber);
        this.pageNumber = textView;
        textView.setVisibility(8);
        this.epub_content.setOnClickListener(this);
        this.epub_content.setVisibility(8);
        this.dirLayout.setBtn(this.epub_content);
        startThread();
    }

    public void optionBtn(View view) {
        if (this.initFlag) {
            showBtn();
            Runnable runnable = this.timeRun;
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            Runnable runnable2 = new Runnable(this) { // from class: com.zxy.studentapp.business.epub.activity.EpubMainActivity.3
                final /* synthetic */ EpubMainActivity this$0;

                /* JADX WARN: Invalid debug info offset */
                @Override // java.lang.Runnable
                public void run() {
                }
            };
            this.timeRun = runnable2;
            view.postDelayed(runnable2, Constants.AUTO_PROGRESS_VALUE);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return true;
        }
        finishThis();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initMenuData() {
        EpubManipulator epubManipulator = this.navigator.getBook()[bookSelector];
        getMenuData(epubManipulator.getChildren());
        this.dirLayout.updateData(this.epubMenuBeen);
        this.dirLayout.setEpubManipulator(epubManipulator);
        this.dirLayout.setEpubNavigator(this.navigator);
    }

    private void getMenuData(List<ContentItem> children) {
        int size = children.size();
        for (int i = 0; i < size; i++) {
            EpubMenuBean epubMenuBean = new EpubMenuBean();
            ContentItem contentItem = children.get(i);
            List<ContentItem> children2 = contentItem.getChildren();
            if (children2 != null && children2.size() > 0) {
                getMenuData(children2);
            }
            epubMenuBean.setName(contentItem.getTitle());
            epubMenuBean.setUrl(contentItem.getUrl());
            this.epubMenuBeen.add(epubMenuBean);
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (this.panelCount == 0) {
            this.navigator.loadViews(getPreferences(0));
        }
        if (resultCode == -1) {
            this.navigator.openBook(data.getStringExtra(getString(R.string.bpath)), bookSelector);
        }
        SharePopupWindow sharePopupWindow = this.sharePopupWindow;
        if (sharePopupWindow != null) {
            sharePopupWindow.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        SharePopupWindow sharePopupWindow = this.sharePopupWindow;
        if (sharePopupWindow != null) {
            sharePopupWindow.onNewIntent(intent);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        return super.onOptionsItemSelected(item);
    }

    public void addPanel(SplitPanel p) {
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.MainLayout, p, p.getTag());
            fragmentTransactionBeginTransaction.commit();
            this.panelCount++;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void attachPanel(SplitPanel p) {
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.attach(p);
        fragmentTransactionBeginTransaction.commit();
        this.panelCount++;
    }

    public void detachPanel(SplitPanel p) {
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.detach(p);
        fragmentTransactionBeginTransaction.commit();
        this.panelCount--;
    }

    public void removePanelWithoutClosing(SplitPanel p) {
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(p);
            fragmentTransactionBeginTransaction.commit();
            this.panelCount--;
        } catch (Exception unused) {
        }
    }

    public void removePanel(SplitPanel p) {
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(p);
        fragmentTransactionBeginTransaction.commit();
        int i = this.panelCount - 1;
        this.panelCount = i;
        if (i <= 0) {
            finishThis();
        }
    }

    public void chooseLanguage(int book) {
        String[] languagesBook = this.navigator.getLanguagesBook(book);
        if (languagesBook.length == 2) {
            refreshLanguages(book, 0, 1);
            return;
        }
        if (languagesBook.length > 0) {
            Bundle bundle = new Bundle();
            bundle.putInt(getString(R.string.tome), book);
            bundle.putStringArray(getString(R.string.lang), languagesBook);
            LanguageChooser languageChooser = new LanguageChooser();
            languageChooser.setArguments(bundle);
            languageChooser.show(getFragmentManager(), "");
            return;
        }
        errorMessage(getString(R.string.error_noOtherLanguages));
    }

    public void refreshLanguages(int book, int first, int second) {
        this.navigator.parallelText(book, first, second);
    }

    public void setBackColor(String my_backColor) {
        this.settings[1] = my_backColor;
    }

    public void setColor(String my_color) {
        this.settings[0] = my_color;
    }

    public void setFontType(String my_fontFamily) {
        this.settings[2] = my_fontFamily;
    }

    public void setFontSize(String my_fontSize) {
        this.settings[3] = my_fontSize;
    }

    public void setLineHeight(String my_lineHeight) {
        if (my_lineHeight != null) {
            this.settings[4] = my_lineHeight;
        }
    }

    public void setAlign(String my_Align) {
        this.settings[5] = my_Align;
    }

    public void setMarginLeft(String mLeft) {
        this.settings[6] = mLeft;
    }

    public void setMarginRight(String mRight) {
        this.settings[7] = mRight;
    }

    protected void changeViewsSize(float weight) {
        this.navigator.changeViewsSize(weight);
    }

    protected void saveState(SharedPreferences.Editor editor) {
        this.navigator.saveState(editor);
    }

    protected void loadState(SharedPreferences preferences) {
        this.navigator.loadState(preferences);
    }

    public void errorMessage(String message) {
        Toast.makeText(getApplicationContext(), message, 0).show();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4 && event.getRepeatCount() == 0) {
            SFPopupWindow sFPopupWindow = this.popupWindow;
            if (sFPopupWindow != null && sFPopupWindow.isShowing()) {
                this.popupWindow.dismiss();
            } else if (this.dirLayout.getVisibility() == 0) {
                this.dirLayout.closeDir(true);
            } else {
                playBack();
            }
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id == 2131230952) {
            this.dirLayout.closeDir(true);
        } else {
            if (id != 2131230975) {
                return;
            }
            if (this.dirLayout.getVisibility() == 8) {
                this.dirLayout.showDir();
            } else {
                this.dirLayout.closeDir(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPop(View v) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.epub_pop_new_open, (ViewGroup) null);
        this.ll_default_size = (LinearLayout) viewInflate.findViewById(R.id.ll_default_size);
        this.ll_increase_size = (LinearLayout) viewInflate.findViewById(R.id.ll_increase_size);
        this.ll_decrease_size = (LinearLayout) viewInflate.findViewById(R.id.ll_decrease_size);
        this.option_wrapper_layout = (LinearLayout) viewInflate.findViewById(R.id.option_wrapper_layout);
        this.ll_more = (LinearLayout) viewInflate.findViewById(R.id.ll_more);
        this.ll_default_size.setOnClickListener(new L(this));
        this.ll_increase_size.setOnClickListener(new L(this));
        this.ll_decrease_size.setOnClickListener(new L(this));
        this.option_wrapper_layout.setOnClickListener(new L(this));
        this.ll_more.setOnClickListener(new L(this));
        SFPopupWindow sFPopupWindow = new SFPopupWindow(viewInflate, -1, -1);
        this.popupWindow = sFPopupWindow;
        sFPopupWindow.setOutsideTouchable(true);
        this.popupWindow.setFocusable(true);
        this.popupWindow.setBackgroundDrawable(new BitmapDrawable());
        if (this.popupWindow.isShowing()) {
            this.popupWindow.dismiss();
        } else if (this.initFlag) {
            this.popupWindow.showAsDropDown(this.titleView);
        }
    }

    @Override // com.zxy.studentapp.business.epub.activity.MediaBaseActivity
    public long getInTime() {
        return System.currentTimeMillis() / 1000;
    }

    public void showBg() {
        RelativeLayout relativeLayout = this.alphaDirLayout;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setVisibility(0);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(500L);
        this.alphaDirLayout.setAnimation(alphaAnimation);
    }

    public void hideBg() {
        RelativeLayout relativeLayout = this.alphaDirLayout;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setVisibility(8);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(300L);
        this.alphaDirLayout.setAnimation(alphaAnimation);
    }

    public void showBtn() {
        if (this.epub_content.getVisibility() == 8) {
            this.epub_content.setVisibility(0);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            this.epub_content.setAnimation(alphaAnimation);
        }
    }

    public void hideBtn() {
        if (this.epub_content.getVisibility() == 0) {
            this.epub_content.setVisibility(8);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            this.epub_content.setAnimation(alphaAnimation);
        }
    }
}
