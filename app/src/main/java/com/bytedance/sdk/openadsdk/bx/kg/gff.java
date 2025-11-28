package com.bytedance.sdk.openadsdk.bx.kg;

import android.view.View;
import com.bytedance.sdk.openadsdk.bx.kg.rb;
import com.bytedance.sdk.openadsdk.core.model.jz;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class gff extends kg {
    private int hm;

    public gff(Integer num, View view, jz jzVar, rb.fxn fxnVar) {
        super(num, view, jzVar, 1000, fxnVar);
        this.hm = -1;
        kg(view);
    }

    @Override // com.bytedance.sdk.openadsdk.bx.kg.kg
    public int bh() {
        jz jzVar = this.kg;
        return (jzVar != null && jzVar.wc() && this.kg.md() == 1) ? 1000 : 100;
    }

    @Override // com.bytedance.sdk.openadsdk.bx.kg.kg
    public boolean gff() {
        WeakReference<View> weakReference = this.fxn;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        View view = this.fxn.get();
        if (this.hm == -1) {
            kg(view);
        }
        return bh.fxn(view, this.hm == 1, this.kg.va());
    }

    @Override // com.bytedance.sdk.openadsdk.bx.kg.kg
    public void hm() {
        super.hm();
    }

    @Override // com.bytedance.sdk.openadsdk.bx.kg.kg
    public void kg(int i) {
    }

    private void kg(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.hm = width * height >= 242500 ? 1 : 0;
        }
    }
}
