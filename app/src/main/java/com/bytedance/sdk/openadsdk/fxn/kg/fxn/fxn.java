package com.bytedance.sdk.openadsdk.fxn.kg.fxn;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.model.xdg;

/* loaded from: classes4.dex */
public class fxn extends com.bytedance.sdk.openadsdk.core.jq.fxn {
    private dx fxn;
    private com.bytedance.sdk.openadsdk.fxn.kg.fxn rlu;

    public fxn(@NonNull Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.fxn
    public void fxn(View view, int i, xdg xdgVar) {
        dx dxVar = this.fxn;
        if (dxVar != null) {
            dxVar.fxn(view, i, xdgVar);
        }
    }

    public void setExtraFuncationHelper(com.bytedance.sdk.openadsdk.fxn.kg.fxn fxnVar) {
        this.rlu = fxnVar;
    }

    public void fxn(dx dxVar) {
        this.fxn = dxVar;
        dxVar.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }
}
