package com.bytedance.adsdk.ugeno.fxn;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class bh {
    private List<gff> fxn;
    private Context gff;
    private com.bytedance.adsdk.ugeno.kg.gff hm;
    private List<fxn> kg;

    public bh(Context context, com.bytedance.adsdk.ugeno.kg.gff gffVar, List<gff> list) {
        this.hm = gffVar;
        this.gff = context;
        this.fxn = list;
        hm();
    }

    private void hm() {
        this.kg = new ArrayList();
        List<gff> list = this.fxn;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.fxn.size(); i++) {
            gff gffVar = this.fxn.get(i);
            if (gffVar != null) {
                this.kg.add(new fxn(this.gff, this.hm, gffVar));
            }
        }
    }

    public void fxn() {
        List<fxn> list = this.kg;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (fxn fxnVar : this.kg) {
            if (fxnVar != null) {
                fxnVar.hm();
            }
        }
    }

    public void gff() {
        List<fxn> list = this.kg;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (fxn fxnVar : this.kg) {
            if (fxnVar != null) {
                fxnVar.gff();
            }
        }
    }

    public void kg() {
        List<fxn> list = this.kg;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (fxn fxnVar : this.kg) {
            if (fxnVar != null) {
                fxnVar.fxn();
            }
        }
    }

    public void fxn(Canvas canvas) {
        List<fxn> list = this.kg;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (fxn fxnVar : this.kg) {
            if (fxnVar != null) {
                fxnVar.fxn(canvas);
            }
        }
    }

    public void kg(Canvas canvas) {
        List<fxn> list = this.kg;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (fxn fxnVar : this.kg) {
            if (fxnVar != null) {
                fxnVar.kg(canvas);
            }
        }
    }

    public void fxn(int i, int i2) {
        List<fxn> list = this.kg;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (fxn fxnVar : this.kg) {
            if (fxnVar != null) {
                fxnVar.fxn(i, i2);
            }
        }
    }

    public fxn fxn(String str) {
        List<fxn> list = this.kg;
        if (list != null && !list.isEmpty()) {
            for (fxn fxnVar : this.kg) {
                if (fxnVar != null && TextUtils.equals(fxnVar.rb(), str)) {
                    return fxnVar;
                }
            }
        }
        return null;
    }
}
