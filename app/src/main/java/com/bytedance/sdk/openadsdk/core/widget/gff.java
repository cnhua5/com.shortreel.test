package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class gff extends com.bytedance.sdk.openadsdk.core.bh.hm {
    public gff(Context context) {
        super(context);
        fxn();
    }

    private void fxn() {
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.xdg.wh);
    }

    public void fxn(int i, jz jzVar) {
        if (jzVar.ew() || (jzVar.xa() && jzVar.ud())) {
            wc.fxn((View) this, 0);
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn((int) wc.fxn(getContext(), i, true), this, jzVar);
        }
    }
}
