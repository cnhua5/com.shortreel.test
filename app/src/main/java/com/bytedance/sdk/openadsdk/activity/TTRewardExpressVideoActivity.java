package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.view.hie;
import java.util.Map;

/* loaded from: classes4.dex */
public class TTRewardExpressVideoActivity extends TTRewardVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void fxn(long j, long j2) throws NumberFormatException {
        int iRqh = this.kg.kg.rqh();
        boolean z = this.kg.mve.jq() && iRqh >= 0;
        int i = (int) (j / 1000);
        gff(j, j2);
        hie hieVar = this.kg.mve;
        if (hieVar != null && hieVar.fxn() != null) {
            this.kg.mve.fxn().setTime(String.valueOf(this.bh), i, 0, false);
            this.kg.mve.fxn().fxn(j, j2);
        }
        int i2 = this.bh;
        if (i2 > 0) {
            if (!z) {
                this.kg.yws.fxn(String.valueOf(i2), null);
                return;
            }
            if (i < iRqh) {
                this.kg.yws.fxn(String.valueOf(i2), null);
                return;
            }
            if (this.kg.kg.fe() == 5 || this.kg.kg.fe() == 33) {
                this.kg.yws.fxn(String.valueOf(this.bh), null);
                return;
            }
            this.kg.fxn(true);
            this.kg.yws.fxn(String.valueOf(this.bh), TTAdDislikeToast.getSkipText());
            this.kg.yws.rb(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean iwp() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public FrameLayout ke() {
        return this.kg.mve.kg();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        jz();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void sg() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean ums() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public Map<String, Object> zn() {
        return this.kg.bh();
    }
}
