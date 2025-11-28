package com.bytedance.adsdk.ugeno;

import android.content.Context;
import com.bytedance.adsdk.ugeno.hm.hie;
import com.bytedance.adsdk.ugeno.hm.tw;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class rb {
    private static volatile rb fxn;
    private com.bytedance.adsdk.ugeno.core.kg.hm bh;
    private com.bytedance.adsdk.ugeno.core.gff gff;
    private fxn hm;
    private List<com.bytedance.adsdk.ugeno.core.kg> kg;
    private com.bytedance.adsdk.ugeno.gff.fxn rb;

    /* renamed from: sg */
    private com.bytedance.adsdk.ugeno.core.fxn.fxn f19936sg;

    private rb() {
    }

    private void bh() {
        ArrayList arrayList = new ArrayList();
        this.kg = arrayList;
        com.bytedance.adsdk.ugeno.core.gff gffVar = this.gff;
        if (gffVar != null) {
            arrayList.addAll(gffVar.fxn());
        }
        com.bytedance.adsdk.ugeno.core.hm.fxn(this.kg);
    }

    public static rb fxn() {
        if (fxn == null) {
            synchronized (rb.class) {
                try {
                    if (fxn == null) {
                        fxn = new rb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    public com.bytedance.adsdk.ugeno.gff.fxn gff() {
        return this.rb;
    }

    public com.bytedance.adsdk.ugeno.core.kg.hm hm() {
        return this.bh;
    }

    public fxn kg() {
        return this.hm;
    }

    public com.bytedance.adsdk.ugeno.core.fxn.fxn rb() {
        return this.f19936sg;
    }

    public void fxn(Context context, com.bytedance.adsdk.ugeno.core.gff gffVar, fxn fxnVar) {
        this.gff = gffVar;
        this.hm = fxnVar;
        bh();
    }

    public void fxn(com.bytedance.adsdk.ugeno.gff.fxn fxnVar) {
        this.rb = fxnVar;
    }

    public void fxn(tw twVar) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.hm.fxn().fxn());
        if (twVar != null) {
            arrayList.addAll(twVar.fxn());
        }
        hie.fxn(arrayList);
    }

    public void fxn(com.bytedance.adsdk.ugeno.hm.gff gffVar) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.hm.rb().fxn());
        if (gffVar != null) {
            arrayList.addAll(gffVar.fxn());
        }
        com.bytedance.adsdk.ugeno.hm.hm.fxn(arrayList);
    }
}
