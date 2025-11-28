package com.bytedance.sdk.openadsdk.core.jq;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.mvp;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class jz extends GestureDetector {
    private final fxn fxn;
    private final com.bytedance.sdk.openadsdk.core.gff.bh kg;

    public static class fxn extends GestureDetector.SimpleOnGestureListener {
        boolean fxn = false;

        public void fxn() {
            this.fxn = false;
        }

        public boolean kg() {
            return this.fxn;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            this.fxn = true;
            return super.onSingleTapUp(motionEvent);
        }
    }

    public jz(Context context) {
        this(context, new fxn());
    }

    public void fxn() {
        this.fxn.fxn();
    }

    public boolean kg() {
        return this.fxn.kg();
    }

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.kg.fxn(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public jz(Context context, fxn fxnVar) {
        super(context, fxnVar);
        this.fxn = fxnVar;
        this.kg = new com.bytedance.sdk.openadsdk.core.gff.bh();
        setIsLongpressEnabled(false);
    }

    public com.bytedance.sdk.openadsdk.core.model.mvp fxn(Context context, View view) {
        if (this.kg == null) {
            return new mvp.fxn().fxn();
        }
        return new mvp.fxn().bh(this.kg.fxn).rb(this.kg.kg).hm(this.kg.gff).gff(this.kg.hm).kg(this.kg.rb).fxn(this.kg.bh).fxn(wc.fxn(view)).kg(wc.gff(view)).hm(this.kg.f20108sg).rb(this.kg.tw).bh(this.kg.jq).fxn(this.kg.mvp).kg(com.bytedance.sdk.openadsdk.core.jq.kg().fxn() ? 1 : 2).fxn("vessel").fxn(wc.tw(context)).gff(wc.hie(context)).kg(wc.jq(context)).fxn();
    }
}
