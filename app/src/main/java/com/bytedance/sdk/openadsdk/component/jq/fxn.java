package com.bytedance.sdk.openadsdk.component.jq;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.model.xdg;

/* loaded from: classes4.dex */
public class fxn extends com.bytedance.sdk.openadsdk.core.jq.fxn {
    private dx fxn;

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

    public void fxn(dx dxVar) {
        this.fxn = dxVar;
        dxVar.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }
}
