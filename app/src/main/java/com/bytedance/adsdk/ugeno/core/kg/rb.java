package com.bytedance.adsdk.ugeno.core.kg;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.bytedance.adsdk.ugeno.core.ckl;
import com.bytedance.adsdk.ugeno.core.rlu;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class rb {
    private boolean dgx;
    private Context hie;
    private String jq;
    private boolean mvp;
    private fxn rlu;

    /* renamed from: sg, reason: collision with root package name */
    private rlu f19915sg;
    private rlu tw;
    private float fxn = Float.MIN_VALUE;
    private float kg = Float.MIN_VALUE;
    private int gff = 0;
    private int hm = Integer.MAX_VALUE;
    private int rb = Integer.MAX_VALUE;
    private AtomicBoolean bh = new AtomicBoolean(true);

    public rb(Context context, rlu rluVar, boolean z, boolean z2) {
        this.hie = context;
        this.f19915sg = rluVar;
        this.dgx = z;
        this.mvp = z2;
        gff();
    }

    private void gff() {
        if (this.mvp) {
            this.rlu = new fxn();
        }
        rlu rluVar = this.f19915sg;
        if (rluVar == null) {
            return;
        }
        this.gff = rluVar.gff().optInt("slideThreshold");
        this.jq = this.f19915sg.gff().optString("slideDirection");
        this.hm = this.f19915sg.gff().optInt("frequency", Integer.MAX_VALUE);
        this.rb = this.f19915sg.gff().optInt("effectiveDuration", Integer.MAX_VALUE);
        Log.d("GesThrough_UGSREvent", "mFrequency: " + this.hm + ", mEffectiveDuration: " + this.rb + ", inEffectiveDuation: " + this.bh.get());
    }

    public void kg() {
        this.fxn = Float.MIN_VALUE;
        this.kg = Float.MIN_VALUE;
    }

    public void fxn() {
        if (this.rb == Integer.MAX_VALUE) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.kg.rb.1
            @Override // java.lang.Runnable
            public void run() {
                rb.this.bh.set(false);
                Log.d("GesThrough_UGSREvent", "inEffectiveDuation -> false");
            }
        }, this.rb);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean fxn(com.bytedance.adsdk.ugeno.core.ckl r8, com.bytedance.adsdk.ugeno.kg.gff r9, android.view.MotionEvent r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.core.kg.rb.fxn(com.bytedance.adsdk.ugeno.core.ckl, com.bytedance.adsdk.ugeno.kg.gff, android.view.MotionEvent, boolean):boolean");
    }

    public rb(Context context, rlu rluVar, rlu rluVar2, boolean z, boolean z2) {
        this.hie = context;
        this.f19915sg = rluVar;
        this.tw = rluVar2;
        this.dgx = z;
        this.mvp = z2;
        gff();
    }

    private void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        if (this.rlu != null) {
            Log.d("GesThrough_UGSREvent", "need gesture through, replayGestureMotions");
            this.rlu.fxn(gffVar);
        }
    }

    private void fxn(ckl cklVar, rlu rluVar, com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        if (this.hm <= 0) {
            Log.d("GesThrough_UGSREvent", "frequency <= 0, no trigger slide");
            fxn(gffVar);
        } else {
            if (!this.bh.get()) {
                Log.d("GesThrough_UGSREvent", "not in effective duration, no trigger slide");
                fxn(gffVar);
                return;
            }
            cklVar.fxn(rluVar, gffVar, gffVar);
            int i = this.hm;
            if (i != Integer.MAX_VALUE) {
                this.hm = i - 1;
            }
        }
    }
}
