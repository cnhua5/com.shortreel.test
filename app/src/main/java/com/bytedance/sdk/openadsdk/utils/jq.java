package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class jq implements zu, Runnable {
    private boolean bh;
    private long hm;
    private final Activity kg;
    private long rb;

    /* renamed from: sg, reason: collision with root package name */
    private final fxn f20211sg;
    private boolean tw;
    private final AtomicBoolean jq = new AtomicBoolean(false);
    private final Handler gff = new Handler(Looper.getMainLooper());
    private View fxn = hm();

    public interface fxn {
        View fxn();

        void kg();
    }

    private jq(Activity activity, int i, fxn fxnVar) {
        this.f20211sg = fxnVar;
        this.kg = activity;
        this.hm = i;
    }

    private void bh() {
        Activity activity;
        View childAt;
        if (this.bh || (activity = this.kg) == null || activity.isFinishing() || this.kg.isDestroyed()) {
            return;
        }
        if (this.fxn == null) {
            this.fxn = hm();
        }
        View view = this.fxn;
        if (view != null) {
            if (kg(view)) {
                fxn(this.fxn);
                View view2 = this.fxn;
                if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0 && (childAt = ((ViewGroup) this.fxn).getChildAt(0)) != null && kg(childAt)) {
                    fxn(childAt);
                }
                fxn fxnVar = this.f20211sg;
                if (fxnVar != null) {
                    fxnVar.kg();
                }
            }
            sg();
        }
        this.bh = true;
    }

    public static zu fxn(Activity activity, fxn fxnVar) {
        int iYx = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().yx();
        return iYx < 0 ? new zu() { // from class: com.bytedance.sdk.openadsdk.utils.jq.1
            @Override // com.bytedance.sdk.openadsdk.utils.zu
            public void fxn() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.zu
            public void gff() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.zu
            public void kg() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.zu
            public void fxn(long j) {
            }
        } : new jq(activity, Math.min(iYx, 50) * 1000, fxnVar);
    }

    private View hm() {
        fxn fxnVar = this.f20211sg;
        if (fxnVar != null) {
            return fxnVar.fxn();
        }
        return null;
    }

    private void rb() {
        this.tw = false;
        this.rb = SystemClock.elapsedRealtime();
        Handler handler = this.gff;
        if (handler != null) {
            handler.postDelayed(this, this.hm);
        }
    }

    private void sg() {
        ViewParent parent = this.fxn.getParent();
        if (parent instanceof ViewGroup) {
            if (((ViewGroup) parent).indexOfChild(this.fxn) != r0.getChildCount() - 1) {
                this.fxn.bringToFront();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.zu
    public void gff() {
        if (this.bh) {
            return;
        }
        this.bh = true;
        Handler handler = this.gff;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.gff(th.getMessage(), new Object[0]);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.zu
    public void kg() {
        if (this.rb <= 0 || this.bh) {
            return;
        }
        if (!this.tw) {
            this.hm -= SystemClock.elapsedRealtime() - this.rb;
        }
        this.tw = true;
        if (this.hm <= 0) {
            bh();
            return;
        }
        Handler handler = this.gff;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.gff(th.getMessage(), new Object[0]);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        bh();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.zu
    public void fxn(long j) {
        if (this.jq.compareAndSet(false, true)) {
            if (j < 0) {
                j = 0;
            }
            this.hm += j;
            rb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.zu
    public void fxn() {
        if (this.rb == 0 || !this.tw) {
            return;
        }
        rb();
    }

    private void fxn(View view) {
        view.setVisibility(0);
        view.setAlpha(1.0f);
    }

    private boolean kg(View view) {
        if (view == null) {
            return true;
        }
        return !view.isShown() || ((double) view.getAlpha()) <= 0.9d;
    }
}
