package com.bytedance.sdk.openadsdk.core.hm;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.core.ij;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.utils.yws;

/* loaded from: classes4.dex */
public class bh extends com.bytedance.adsdk.ugeno.bh.fxn<View> implements mve.fxn {
    private boolean bh;
    private final ViewTreeObserver.OnScrollChangedListener dgx;
    private final Runnable hie;
    private final Handler hm;
    private fxn jq;
    private long rb;

    /* renamed from: sg, reason: collision with root package name */
    private boolean f20112sg;
    private kg tw;

    public interface fxn {
        void fxn(boolean z);
    }

    public interface kg {
        void fxn(boolean z);
    }

    public bh(Context context) {
        super(context);
        this.hm = new mve(zu.kg().getLooper(), this);
        this.bh = true;
        this.f20112sg = true;
        this.hie = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.hm.bh.1
            @Override // java.lang.Runnable
            public void run() {
                if (bh.this.jq != null) {
                    bh.this.jq.fxn(bh.this.f20112sg);
                }
            }
        };
        this.dgx = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.hm.bh.2
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - bh.this.rb > 500) {
                    bh.this.rb = jElapsedRealtime;
                    bh.this.hm.sendEmptyMessageDelayed(1, 500L);
                }
            }
        };
    }

    private void sg() {
        boolean zFxn = ij.fxn(this, 50, -1, false);
        this.f20112sg = zFxn;
        if (zFxn == this.bh) {
            return;
        }
        this.bh = zFxn;
        yws.fxn(this.hie);
    }

    @Override // com.bytedance.adsdk.ugeno.bh.fxn
    public View hie(int i) {
        return (View) this.fxn.get(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.dgx);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnScrollChangedListener(this.dgx);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        kg kgVar = this.tw;
        if (kgVar != null) {
            kgVar.fxn(z);
        }
    }

    public void setSwiperVisibleChangeListener(fxn fxnVar) {
        this.jq = fxnVar;
    }

    public void setSwiperWindowFocusChangedListener(kg kgVar) {
        this.tw = kgVar;
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) {
        if (message.what == 1) {
            sg();
        }
    }
}
