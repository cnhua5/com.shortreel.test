package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.component.reward.view.hie;
import com.bytedance.sdk.openadsdk.core.model.jz;
import java.util.Map;

/* loaded from: classes4.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void fxn(long j, long j2) throws NumberFormatException {
        int i = (int) (j / 1000);
        hie hieVar = this.kg.mve;
        if (hieVar != null && hieVar.fxn() != null) {
            this.kg.mve.fxn().setTime(String.valueOf(this.bh), i, 0, false);
            this.kg.mve.fxn().fxn(j, j2);
        }
        hie hieVar2 = this.kg.mve;
        if ((hieVar2 == null || !hieVar2.jq()) && !this.kg.kg.obr()) {
            return;
        }
        gff(i);
        if (this.bh >= 0) {
            this.kg.yws.hm(true);
            this.kg.yws.fxn(String.valueOf(this.bh), null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean iwp() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public FrameLayout ke() {
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        return (kgVar == null || !(kgVar instanceof com.bytedance.sdk.openadsdk.component.reward.kg.tw) || this.kg.kwc) ? this.kg.mve.kg() : ((com.bytedance.sdk.openadsdk.component.reward.kg.tw) kgVar).ggo();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void mve() throws NumberFormatException {
        if (jz.rb(this.kg.kg)) {
            finish();
            return;
        }
        hie hieVar = this.kg.mve;
        if (hieVar == null || hieVar.fxn() == null) {
            return;
        }
        this.kg.mve.fxn().setTime("0", 0, 0, false);
        if (this.kg.mve.jq()) {
            this.kg.yws.fxn("0", "X");
            this.kg.yws.rb(true);
            this.kg.yws.gff();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        jz();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void sg() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean ums() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public Map<String, Object> zn() {
        return this.kg.bh();
    }
}
