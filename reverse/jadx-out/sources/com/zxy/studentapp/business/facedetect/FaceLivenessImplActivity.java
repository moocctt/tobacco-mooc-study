package com.zxy.studentapp.business.facedetect;

import android.content.Intent;
import com.baidu.idl.face.platform.FaceStatusEnum;
import com.baidu.idl.face.platform.ui.FaceLivenessActivity;
import com.zhixueyun.commonlib.utils.ResourceUtils;
import com.zxy.studentapp.R;
import com.zxy.studentapp.common.utils.ToastUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class FaceLivenessImplActivity extends FaceLivenessActivity {
    @Override // com.baidu.idl.face.platform.ui.FaceLivenessActivity, com.baidu.idl.face.platform.ILivenessStrategyCallback
    public void onLivenessCompletion(FaceStatusEnum status, String message, HashMap<String, String> base64ImageMap) {
        super.onLivenessCompletion(status, message, base64ImageMap);
        if (status == FaceStatusEnum.OK && this.mIsCompletion) {
            Intent intent = new Intent();
            intent.putExtra(Constants.RESULT_INTENT, base64ImageMap.get("bestImage0"));
            setResult(Constants.RESULT_OK, intent);
            finish();
            return;
        }
        if (status == FaceStatusEnum.Error_DetectTimeout || status == FaceStatusEnum.Error_LivenessTimeout || status == FaceStatusEnum.Error_Timeout) {
            ToastUtils.show(this, ResourceUtils.getString(this, R.string.facedetect_timeout));
        }
    }
}
