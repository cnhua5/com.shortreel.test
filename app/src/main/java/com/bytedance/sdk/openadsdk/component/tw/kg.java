package com.bytedance.sdk.openadsdk.component.tw;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.hm.rb.kg.ckl;
import com.bytedance.sdk.openadsdk.hm.sg;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class kg extends com.bytedance.sdk.openadsdk.core.rlu.hm.fxn {
    public kg(Context context, ViewGroup viewGroup, jz jzVar) {
        super(context, viewGroup, jzVar, null);
    }

    public void fxn(ckl.fxn fxnVar) {
        com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(this.f20159sg, fxnVar, (sg) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.fxn
    public void xdg() throws JSONException {
        ckl.fxn fxnVar = new ckl.fxn();
        fxnVar.kg(bh());
        fxnVar.hm(jq());
        fxnVar.gff(sg());
        fxnVar.hm(tw());
        com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.rb(this.f20159sg, fxnVar);
    }
}
