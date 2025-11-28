package com.bytedance.sdk.openadsdk.core.jq;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class xdg extends com.bytedance.sdk.openadsdk.core.rlu.kg.bh implements View.OnClickListener {
    private boolean rmu;

    public xdg(@NonNull Context context, @NonNull com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str, com.bytedance.sdk.openadsdk.hm.sg sgVar, boolean z) {
        super(context, jzVar, false, str, false, false, sgVar);
        this.rmu = false;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
        setNeedSelfManagerVideo(!z);
    }

    private void je() {
        wc.fxn((View) this.f20161sg, 0);
        wc.fxn((View) this.tw, 0);
        wc.fxn((View) this.hie, 8);
    }

    private void ud() {
        sg();
        RelativeLayout relativeLayout = this.f20161sg;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            } else {
                com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.fxn.zc().hie(), this.fxn.zc().gff(), this.fxn.zc().kg(), this.tw, this.fxn);
            }
        }
        je();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh
    public void fxn(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh
    public void gff() {
        if (this.rmu) {
            super.gff();
        }
    }

    public void hm() {
        ImageView imageView = this.hie;
        if (imageView != null) {
            wc.fxn((View) imageView, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh
    public void kg() {
        if (!this.rb || !bx.kg(this.mvp)) {
            this.hm = false;
        }
        super.kg();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.jq;
        if (imageView != null && imageView.getVisibility() == 0) {
            wc.rb(this.f20161sg);
        }
        gff();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh, android.view.View
    public void onWindowFocusChanged(boolean z) {
        ImageView imageView = this.jq;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowFocusChanged(z);
        } else {
            ud();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh, android.view.View
    public void onWindowVisibilityChanged(int i) {
        ImageView imageView = this.jq;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowVisibilityChanged(i);
        } else {
            ud();
        }
    }

    public void rb() {
        sg();
        wc.fxn((View) this.f20161sg, 0);
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.rmu = z;
    }

    public void setShouldCheckNetChange(boolean z) {
        com.bytedance.sdk.openadsdk.core.rlu.kg.gff gffVar = this.kg;
        if (gffVar != null) {
            gffVar.rb(z);
        }
    }

    public void setShowAdInteractionView(boolean z) {
        com.bytedance.sdk.openadsdk.core.rlu.kg.rb rbVarMvp;
        com.bytedance.sdk.openadsdk.core.rlu.kg.gff gffVar = this.kg;
        if (gffVar == null || (rbVarMvp = gffVar.mvp()) == null) {
            return;
        }
        rbVarMvp.fxn(z);
    }

    public void fxn(int i, int i2) {
        com.bytedance.sdk.openadsdk.core.rlu.kg.gff gffVar = this.kg;
        if (gffVar != null) {
            gffVar.kg(i, i2);
        }
    }
}
