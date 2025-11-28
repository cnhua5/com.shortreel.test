package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.component.reward.fxn.ckl;
import com.bytedance.sdk.openadsdk.component.reward.fxn.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;

/* loaded from: classes4.dex */
public class tw {
    private final com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxn;
    private boolean gff;
    private rmu hm;

    @Nullable
    private RFEndCardBackUpLayout kg;
    private boolean rb;

    public tw(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        this.fxn = fxnVar;
    }

    public void fxn() {
        if (this.gff) {
            return;
        }
        this.gff = true;
        RFEndCardBackUpLayout rFEndCardBackUpLayout = (RFEndCardBackUpLayout) this.fxn.wc.findViewById(xdg.rrd);
        this.kg = rFEndCardBackUpLayout;
        if (rFEndCardBackUpLayout != null) {
            rFEndCardBackUpLayout.init(this.fxn);
        }
        if (this.fxn.kg.ew()) {
            this.hm = new rmu(this.fxn);
        }
    }

    public void gff() {
        rmu rmuVar = this.hm;
        if (rmuVar != null) {
            rmuVar.fxn();
        }
    }

    public void hm() {
        rmu rmuVar = this.hm;
        if (rmuVar != null) {
            rmuVar.kg();
        }
    }

    public void kg() {
        this.rb = true;
        wc.fxn((View) this.kg, 0);
    }

    public boolean rb() {
        return this.rb;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.gff.rb rbVar) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.kg;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        wc.fxn(rFEndCardBackUpLayout, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.tw.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mFLEndCardBackupContainer");
        rmu rmuVar = this.hm;
        if (rmuVar != null) {
            rmuVar.fxn(rbVar);
        }
    }

    public boolean fxn(ckl cklVar) {
        this.rb = true;
        rmu rmuVar = this.hm;
        if (rmuVar == null || !rmuVar.fxn(cklVar)) {
            return false;
        }
        wc.fxn((View) this.kg, 0);
        return true;
    }

    public void fxn(int i) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.kg;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        rFEndCardBackUpLayout.setShownAdCount(i);
    }
}
