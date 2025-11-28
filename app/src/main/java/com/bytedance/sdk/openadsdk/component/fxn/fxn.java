package com.bytedance.sdk.openadsdk.component.fxn;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.bx.kg.rb;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.model.jz;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class fxn extends com.bytedance.sdk.openadsdk.core.gff.fxn {
    private final com.bytedance.sdk.openadsdk.component.tw.fxn fxn;

    public fxn(@NonNull Context context, @NonNull jz jzVar, @NonNull String str, int i, com.bytedance.sdk.openadsdk.component.tw.fxn fxnVar) {
        super(context, jzVar, str, i);
        this.fxn = fxnVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.gff.fxn, com.bytedance.sdk.openadsdk.core.gff.kg, com.bytedance.sdk.openadsdk.core.gff.gff
    public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) {
        if (view.getTag() == "open_ad_click_button_tag") {
            fxn("click_bar");
        } else {
            fxn("click_material");
        }
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(this.fxn.gff()));
        fxn(map);
        super.fxn(view, f, f2, f3, f4, sparseArray, z);
        rb.fxn(((com.bytedance.sdk.openadsdk.core.gff.kg) this).bh, 9);
    }
}
