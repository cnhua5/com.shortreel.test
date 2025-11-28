package com.bytedance.sdk.openadsdk.core.dgx.gff;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.jq.ckl;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.rmu;

/* loaded from: classes4.dex */
public class kg {
    private gff fxn;
    private jz gff;
    private com.bytedance.sdk.openadsdk.core.dgx.gff.fxn hm;
    private Context kg;
    private final boolean rb;

    public static class fxn {
        public static gff fxn(Context context, jz jzVar, boolean z) {
            if (rmu.fxn(jzVar, z)) {
                return new hm(context, jzVar, z);
            }
            return null;
        }
    }

    public kg(Context context, jz jzVar) {
        this(context, jzVar, false);
    }

    public void fxn(ckl cklVar) {
        gff gffVarFxn = fxn.fxn(this.kg, this.gff, this.rb);
        this.fxn = gffVarFxn;
        if (gffVarFxn != null) {
            gffVarFxn.fxn();
            this.fxn.fxn(cklVar);
        }
    }

    public View gff() {
        gff gffVar = this.fxn;
        if (gffVar != null) {
            return gffVar.hm();
        }
        return null;
    }

    public void hm() {
        gff gffVar = this.fxn;
        if (gffVar != null) {
            gffVar.gff();
        }
    }

    public void kg() {
        gff gffVar = this.fxn;
        if (gffVar != null) {
            gffVar.kg();
        }
    }

    public kg(Context context, jz jzVar, boolean z) {
        this.kg = context;
        this.gff = jzVar;
        this.rb = z;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.dgx.gff.fxn fxnVar) {
        this.hm = fxnVar;
        gff gffVar = this.fxn;
        if (gffVar != null) {
            gffVar.fxn(fxnVar);
        }
    }

    public void fxn(int i) {
        ils ilsVarRb;
        gff gffVar = this.fxn;
        if (!(gffVar instanceof hm) || (ilsVarRb = ((hm) gffVar).rb()) == null || ilsVarRb.fxn() == null) {
            return;
        }
        ilsVarRb.fxn().fxn(i);
    }

    public gff fxn() {
        return this.fxn;
    }
}
