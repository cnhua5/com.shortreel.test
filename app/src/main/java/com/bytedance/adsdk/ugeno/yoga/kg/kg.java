package com.bytedance.adsdk.ugeno.yoga.kg;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.yoga.dgx;
import com.bytedance.adsdk.ugeno.yoga.hie;
import com.bytedance.adsdk.ugeno.yoga.kg.gff;
import com.bytedance.adsdk.ugeno.yoga.sg;

/* loaded from: classes3.dex */
public class kg extends ViewGroup {
    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof kg) {
            throw null;
        }
        hie hieVarFxn = dgx.fxn();
        gff.fxn(new gff.fxn(layoutParams), hieVarFxn, view);
        hieVarFxn.fxn(view);
        hieVarFxn.fxn((sg) new gff.kg());
        throw null;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof gff.fxn;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new gff.fxn(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new gff.fxn(layoutParams);
    }

    public hie getYogaNode() {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        throw new RuntimeException("Attempting to layout a VirtualYogaLayout");
    }
}
