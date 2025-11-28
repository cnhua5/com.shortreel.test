package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.mve;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class sg extends View implements mve.fxn {

    @Nullable
    private List<View> bh;
    private ViewTreeObserver.OnGlobalLayoutListener dgx;
    private boolean fxn;
    private fxn gff;
    private final AtomicBoolean hie;
    private View hm;
    private final Handler jq;
    private boolean kg;
    private boolean mvp;
    private List<View> rb;
    private boolean rlu;

    /* renamed from: sg, reason: collision with root package name */
    private boolean f20166sg;
    private int tw;
    private final Runnable zu;

    public interface fxn {
        void fxn();

        void fxn(View view);

        void fxn(boolean z);

        void kg();
    }

    public sg(Context context, View view, boolean z) {
        super(rmu.fxn());
        this.jq = new com.bytedance.sdk.component.utils.mve(zu.kg().getLooper(), this);
        this.hie = new AtomicBoolean(true);
        this.rlu = false;
        this.zu = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.sg.3
            @Override // java.lang.Runnable
            public void run() {
                if (sg.this.gff != null) {
                    sg.this.gff.fxn(sg.this.hm);
                }
            }
        };
        this.mvp = z;
        this.hm = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.dgx = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.sg.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (sg.this.rlu) {
                    return;
                }
                sg.this.rb();
                sg.this.hm();
            }
        };
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f20166sg = false;
        kg();
        if (this.dgx != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.dgx);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rb();
        this.f20166sg = true;
        gff();
        fxn(false);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        kg();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        gff();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        fxn fxnVar = this.gff;
        if (fxnVar != null) {
            fxnVar.fxn(z);
        }
    }

    public void setAdType(int i) {
        this.tw = i;
    }

    public void setCallback(fxn fxnVar) {
        this.gff = fxnVar;
    }

    public void setNeedCheckingShow(boolean z) {
        this.kg = z;
        if (!z && this.fxn) {
            rb();
        } else {
            if (!z || this.fxn) {
                return;
            }
            hm();
        }
    }

    public void setRefClickViews(List<View> list) {
        this.rb = list;
    }

    public void setRefCreativeViews(@Nullable List<View> list) {
        this.bh = list;
    }

    private boolean bh() {
        View view = this.hm;
        if (view instanceof com.bytedance.sdk.openadsdk.core.jq.dx) {
            return ((com.bytedance.sdk.openadsdk.core.jq.dx) view).jz();
        }
        return true;
    }

    private void gff() {
        fxn fxnVar;
        if (this.hie.getAndSet(true) || (fxnVar = this.gff) == null) {
            return;
        }
        fxnVar.kg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hm() {
        if (!this.kg || this.fxn) {
            return;
        }
        this.fxn = true;
        this.jq.sendEmptyMessage(1);
    }

    private void kg() {
        fxn fxnVar;
        if (!this.hie.getAndSet(false) || (fxnVar = this.gff) == null) {
            return;
        }
        fxnVar.fxn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rb() {
        if (this.fxn) {
            this.jq.removeCallbacksAndMessages(null);
            this.fxn = false;
        }
    }

    public void fxn() {
        fxn(this.rb, (com.bytedance.sdk.openadsdk.core.gff.gff) null);
        fxn(this.bh, (com.bytedance.sdk.openadsdk.core.gff.gff) null);
    }

    public void fxn(List<View> list, com.bytedance.sdk.openadsdk.core.gff.gff gffVar) {
        if (com.bytedance.sdk.component.utils.rlu.kg(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(gffVar);
                    view.setOnTouchListener(gffVar);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) {
        if (message.what == 1 && this.fxn) {
            if (bh() && ij.fxn(this.hm, 20, this.tw, this.mvp)) {
                rb();
                this.rlu = true;
                zu.gff().post(this.zu);
                fxn(true);
                return;
            }
            this.jq.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    private void fxn(final boolean z) {
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        com.bytedance.sdk.component.utils.jq.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.sg.2
            @Override // java.lang.Runnable
            public void run() {
                ViewTreeObserver viewTreeObserver2;
                if (sg.this.dgx != null && (viewTreeObserver2 = viewTreeObserver) != null) {
                    try {
                        viewTreeObserver2.removeOnGlobalLayoutListener(sg.this.dgx);
                    } catch (Exception unused) {
                    }
                }
                if (z) {
                    sg.this.dgx = null;
                }
            }
        });
    }
}
