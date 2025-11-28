package com.bytedance.sdk.component.bh.fxn;

import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class tw {
    private static volatile com.bytedance.sdk.component.bh.fxn.rb.fxn hie;
    private static tw rlu;
    private volatile com.bytedance.sdk.component.bh.fxn.hm.kg.fxn bh;
    private long ckl;
    private volatile com.bytedance.sdk.component.bh.fxn.kg.gff dgx;
    private volatile Context fxn;
    private volatile com.bytedance.sdk.component.bh.fxn.hm.kg.fxn gff;
    private volatile com.bytedance.sdk.component.bh.fxn.hm.kg.fxn hm;
    private volatile rb jq;
    private volatile com.bytedance.sdk.component.bh.fxn.hm.kg.fxn kg;
    private volatile Map<Integer, com.bytedance.sdk.component.bh.fxn.kg.gff> mvp;
    private volatile com.bytedance.sdk.component.bh.fxn.hm.kg.fxn rb;

    /* renamed from: sg */
    private volatile com.bytedance.sdk.component.bh.fxn.fxn.rb f19999sg;
    private volatile boolean tw;
    private final AtomicBoolean zu = new AtomicBoolean(false);

    private tw() {
    }

    public static com.bytedance.sdk.component.bh.fxn.rb.fxn rb() {
        if (hie == null) {
            synchronized (tw.class) {
                try {
                    if (hie == null) {
                        hie = new com.bytedance.sdk.component.bh.fxn.rb.kg();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return hie;
    }

    public static synchronized tw sg() {
        try {
            if (rlu == null) {
                rlu = new tw();
            }
        } catch (Throwable th) {
            throw th;
        }
        return rlu;
    }

    public Context bh() {
        return this.fxn;
    }

    public com.bytedance.sdk.component.bh.fxn.hm.kg.fxn ckl() {
        return this.rb;
    }

    public void dgx() {
        com.bytedance.sdk.component.bh.fxn.kg.hm.fxn.gff();
    }

    public boolean fxn() {
        return this.zu.get();
    }

    public Map<Integer, com.bytedance.sdk.component.bh.fxn.kg.gff> gff() {
        return this.mvp;
    }

    public com.bytedance.sdk.component.bh.fxn.hm.kg.fxn hie() {
        return this.bh;
    }

    public com.bytedance.sdk.component.bh.fxn.fxn.rb hm() {
        return this.f19999sg;
    }

    public void jq() {
        com.bytedance.sdk.component.bh.fxn.kg.hm.fxn.kg();
    }

    public boolean kg() {
        return this.tw;
    }

    public com.bytedance.sdk.component.bh.fxn.hm.kg.fxn mvp() {
        return this.kg;
    }

    public com.bytedance.sdk.component.bh.fxn.hm.kg.fxn rlu() {
        return this.gff;
    }

    public long rmu() {
        return this.ckl * 86400000;
    }

    public com.bytedance.sdk.component.bh.fxn.kg.gff tw() {
        return this.dgx;
    }

    public rb xdg() {
        return this.jq;
    }

    public com.bytedance.sdk.component.bh.fxn.hm.kg.fxn zu() {
        return this.hm;
    }

    public void fxn(boolean z) {
        this.zu.set(z);
    }

    public void gff(com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar) {
        this.gff = fxnVar;
    }

    public void hm(com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar) {
        this.hm = fxnVar;
    }

    public void kg(boolean z) {
        this.tw = z;
    }

    public void fxn(com.bytedance.sdk.component.bh.fxn.fxn.rb rbVar) {
        this.f19999sg = rbVar;
    }

    public void kg(com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar) {
        this.kg = fxnVar;
    }

    public void fxn(Context context) {
        this.fxn = context;
    }

    public void fxn(com.bytedance.sdk.component.bh.fxn.kg.gff gffVar) {
        this.dgx = gffVar;
    }

    public void fxn(com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar) {
        this.bh = fxnVar;
    }

    public void fxn(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar) {
        if (fxnVar == null) {
            return;
        }
        fxnVar.fxn(System.currentTimeMillis());
        com.bytedance.sdk.component.bh.fxn.kg.hm.fxn.fxn(fxnVar, fxnVar.hm());
    }

    public void rb(com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar) {
        this.rb = fxnVar;
    }

    public void fxn(String str, boolean z) {
        com.bytedance.sdk.component.bh.fxn.bh.fxn.fxn().fxn(str, z);
    }

    public void fxn(String str, List<String> list, boolean z, Map<String, String> map, int i, String str2) {
        com.bytedance.sdk.component.bh.fxn.bh.fxn.fxn().fxn(str, list, z, map, i, str2);
    }

    public void fxn(rb rbVar) {
        this.jq = rbVar;
    }

    public void fxn(long j) {
        this.ckl = j;
    }
}
