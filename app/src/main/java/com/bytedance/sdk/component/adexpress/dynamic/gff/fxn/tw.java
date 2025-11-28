package com.bytedance.sdk.component.adexpress.dynamic.gff.fxn;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes3.dex */
public class tw implements View.OnTouchListener {
    private float bh;
    private final com.bytedance.sdk.component.adexpress.dynamic.gff.tw fxn;
    private final int gff = 10;
    private float hm;
    private final boolean kg;
    private float rb;

    /* renamed from: sg, reason: collision with root package name */
    private float f19968sg;

    public tw(com.bytedance.sdk.component.adexpress.dynamic.gff.tw twVar, boolean z) {
        this.fxn = twVar;
        this.kg = z;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.gff.tw twVar;
        com.bytedance.sdk.component.adexpress.dynamic.gff.tw twVar2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.hm = motionEvent.getX();
            this.rb = motionEvent.getY();
            new StringBuilder(", mStartY: ").append(this.rb);
        } else if (action == 1) {
            this.bh = motionEvent.getX();
            this.f19968sg = motionEvent.getY();
            new StringBuilder(", mEndY: ").append(this.f19968sg);
            if (this.kg || (twVar2 = this.fxn) == null) {
                float f = this.bh - this.hm;
                float f2 = this.f19968sg - this.rb;
                if (com.bytedance.sdk.component.adexpress.hm.sg.kg(com.bytedance.sdk.component.adexpress.hm.fxn(), Math.abs((float) Math.sqrt((f * f) + (f2 * f2)))) > 10.0f && (twVar = this.fxn) != null) {
                    twVar.fxn();
                }
            } else {
                twVar2.fxn();
            }
        }
        return true;
    }
}
