package com.bytedance.sdk.openadsdk.fxn.kg.fxn;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.jq.ud;
import com.bytedance.sdk.openadsdk.core.model.jz;

/* loaded from: classes4.dex */
public class kg extends gff {
    public kg(@NonNull Context context, jz jzVar, AdSlot adSlot) {
        super(context, jzVar, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.fxn.kg.fxn.gff
    public void fxn() {
        ud udVar = new ud(((gff) this).tw, this.kg, ((gff) this).jq, this.dgx, false);
        this.hie = udVar;
        this.fxn.fxn(udVar.getVideoController());
        gff();
    }

    public com.bytedance.sdk.openadsdk.multipro.kg.fxn kg() {
        dx dxVar = this.hie;
        if (dxVar != null) {
            return ((ud) dxVar).getVideoModel();
        }
        return null;
    }
}
