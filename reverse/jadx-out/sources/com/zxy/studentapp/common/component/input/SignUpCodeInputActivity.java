package com.zxy.studentapp.common.component.input;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.alipay.sdk.util.j;
import com.zxy.studentapp.R;
import com.zxy.studentapp.business.BaseActivity;
import com.zxy.studentapp.common.utils.ActivityUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class SignUpCodeInputActivity extends BaseActivity {
    private GridView gridView;
    private String strCode;
    private TextView[] tvList = new TextView[6];
    private ArrayList<Map<String, String>> valueList = new ArrayList<>();
    private int currentIndex = -1;
    BaseAdapter adapter = new BaseAdapter(this) { // from class: com.zxy.studentapp.common.component.input.SignUpCodeInputActivity.3
        final /* synthetic */ SignUpCodeInputActivity this$0;

        /* JADX WARN: Invalid debug info offset */
        @Override // android.widget.Adapter
        public int getCount() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            return null;
        }
    };

    public final class ViewHolder {
        public TextView btnKey;
        final /* synthetic */ SignUpCodeInputActivity this$0;

        /* JADX WARN: Invalid debug info offset */
        public ViewHolder(final SignUpCodeInputActivity this$0) {
        }
    }

    @Override // com.zxy.studentapp.business.BaseActivity
    protected int getLayout() {
        return R.layout.sign_up_code_layout;
    }

    static /* synthetic */ int access$104(SignUpCodeInputActivity signUpCodeInputActivity) {
        int i = signUpCodeInputActivity.currentIndex + 1;
        signUpCodeInputActivity.currentIndex = i;
        return i;
    }

    static /* synthetic */ int access$110(SignUpCodeInputActivity signUpCodeInputActivity) {
        int i = signUpCodeInputActivity.currentIndex;
        signUpCodeInputActivity.currentIndex = i - 1;
        return i;
    }

    @Override // com.zxy.studentapp.business.BaseActivity
    protected void initContent() {
        initView();
        this.titleView.getTitleTv().setText(R.string.sign_up_code_title);
        this.titleView.getMoreView().setVisibility(4);
    }

    private void initView() {
        this.tvList[0] = (TextView) findViewById(R.id.tpwdview_pass1_tv);
        this.tvList[1] = (TextView) findViewById(R.id.tpwdview_pass2_tv);
        this.tvList[2] = (TextView) findViewById(R.id.tpwdview_pass3_tv);
        this.tvList[3] = (TextView) findViewById(R.id.tpwdview_pass4_tv);
        this.tvList[4] = (TextView) findViewById(R.id.tpwdview_pass5_tv);
        this.tvList[5] = (TextView) findViewById(R.id.tpwdview_pass6_tv);
        this.tvList[5].addTextChangedListener(new TextWatcher(this) { // from class: com.zxy.studentapp.common.component.input.SignUpCodeInputActivity.1
            final /* synthetic */ SignUpCodeInputActivity this$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
        this.gridView = (GridView) findViewById(R.id.pwdview_keybord_gv);
        setView();
    }

    private void setView() {
        for (int i = 1; i < 13; i++) {
            HashMap map = new HashMap();
            if (i < 10) {
                map.put("name", String.valueOf(i));
            } else if (i == 10) {
                map.put("name", "");
            } else if (i == 11) {
                map.put("name", String.valueOf(0));
            } else if (i == 12) {
                map.put("name", "");
            }
            this.valueList.add(map);
        }
        this.gridView.setAdapter((ListAdapter) this.adapter);
        this.gridView.setOnItemClickListener(new AdapterView.OnItemClickListener(this) { // from class: com.zxy.studentapp.common.component.input.SignUpCodeInputActivity.2
            final /* synthetic */ SignUpCodeInputActivity this$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initPwdTv() {
        this.strCode = "";
        for (int i = 0; i < 6; i++) {
            this.strCode += this.tvList[i].getText().toString().trim();
            this.tvList[i].setText("");
        }
        this.currentIndex = -1;
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString(j.c, this.strCode);
        intent.putExtras(bundle);
        setResult(0, intent);
        ActivityUtils.finishActivity(this);
    }
}
