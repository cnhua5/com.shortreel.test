package com.bytedance.adsdk.ugeno.bh;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* loaded from: classes3.dex */
public class kg extends fxn<com.bytedance.adsdk.ugeno.kg.gff> {
    private com.bytedance.adsdk.ugeno.hm hm;

    public kg(Context context) {
        super(context);
    }

    public void fxn(com.bytedance.adsdk.ugeno.hm hmVar) {
        this.hm = hmVar;
    }

    @Override // com.bytedance.adsdk.ugeno.bh.fxn
    public View hie(int i) {
        return ((com.bytedance.adsdk.ugeno.kg.gff) this.fxn.get(i)).dgx();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.hm hmVar = this.hm;
        if (hmVar != null) {
            hmVar.sg();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.hm hmVar = this.hm;
        if (hmVar != null) {
            hmVar.tw();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.hm hmVar = this.hm;
        if (hmVar != null) {
            hmVar.bh();
        }
        super.onLayout(z, i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.hm hmVar2 = this.hm;
        if (hmVar2 != null) {
            hmVar2.fxn(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.hm hmVar = this.hm;
        if (hmVar != null) {
            int[] iArrFxn = hmVar.fxn(i, i2);
            super.onMeasure(iArrFxn[0], iArrFxn[1]);
        } else {
            super.onMeasure(i, i2);
        }
        com.bytedance.adsdk.ugeno.hm hmVar2 = this.hm;
        if (hmVar2 != null) {
            hmVar2.rb();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.hm hmVar = this.hm;
        if (hmVar != null) {
            hmVar.kg(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }
}
