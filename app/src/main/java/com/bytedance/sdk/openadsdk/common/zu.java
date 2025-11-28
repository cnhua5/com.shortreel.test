package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes4.dex */
public class zu extends View {
    private final fxn fxn;
    private View kg;

    public interface fxn {
        View fxn(Context context);
    }

    public zu(Context context, fxn fxnVar) {
        super(context);
        this.fxn = fxnVar;
        fxn();
    }

    private void fxn() {
        setVisibility(8);
        setWillNotDraw(true);
    }

    private View kg() {
        fxn fxnVar;
        if (this.kg == null && (fxnVar = this.fxn) != null) {
            this.kg = fxnVar.fxn(getContext());
            fxn(this.kg, (ViewGroup) getParent());
        }
        return this.kg;
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        View view = this.kg;
        if (view != null) {
            view.setVisibility(i);
            return;
        }
        super.setVisibility(i);
        if (i == 0 || i == 4) {
            kg();
        }
    }

    private void fxn(View view, ViewGroup viewGroup) {
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }
}
