package com.bytedance.adsdk.ugeno.yoga.kg;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.fxn.sg;
import com.bytedance.adsdk.ugeno.fxn.tw;
import com.bytedance.adsdk.ugeno.hm;
import com.bytedance.adsdk.ugeno.yoga.bh;
import com.bytedance.adsdk.ugeno.yoga.dgx;
import com.bytedance.adsdk.ugeno.yoga.hie;
import com.bytedance.adsdk.ugeno.yoga.jq;
import com.bytedance.adsdk.ugeno.yoga.rb;
import com.bytedance.adsdk.ugeno.yoga.rlu;
import com.bytedance.adsdk.ugeno.yoga.zu;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class gff extends ViewGroup implements sg, com.bytedance.adsdk.ugeno.kg.kg {
    private final Map<View, hie> fxn;
    private hm gff;
    private tw hm;
    private final hie kg;

    public gff(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        hie hieVarFxn;
        this.kg.fxn((com.bytedance.adsdk.ugeno.yoga.sg) null);
        if (view instanceof com.bytedance.adsdk.ugeno.yoga.kg.kg) {
            throw null;
        }
        super.addView(view, i, layoutParams);
        if (this.fxn.containsKey(view)) {
            return;
        }
        if (view instanceof gff) {
            hieVarFxn = ((gff) view).getYogaNode();
        } else {
            hieVarFxn = this.fxn.containsKey(view) ? this.fxn.get(view) : dgx.fxn();
            hieVarFxn.fxn(view);
            hieVarFxn.fxn((com.bytedance.adsdk.ugeno.yoga.sg) new kg());
        }
        fxn((fxn) view.getLayoutParams(), hieVarFxn, view);
        this.fxn.put(view, hieVarFxn);
        if (view.getVisibility() == 8) {
            view.setTag(151060224, Integer.valueOf(this.kg.fxn()));
        } else {
            hie hieVar = this.kg;
            hieVar.fxn(hieVarFxn, hieVar.fxn());
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof fxn;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        hm hmVar = this.gff;
        if (hmVar != null) {
            hmVar.kg(canvas);
        }
    }

    public hie fxn(View view) {
        return this.fxn.get(view);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new fxn(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new fxn(layoutParams);
    }

    public float getBorderRadius() {
        return this.hm.fxn();
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.sg
    public float getRipple() {
        return this.hm.getRipple();
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.sg
    public float getRubIn() {
        return this.hm.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.sg
    public float getShine() {
        return this.hm.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.sg
    public float getStretch() {
        return this.hm.getStretch();
    }

    public hie getYogaNode() {
        return this.kg;
    }

    @Override // com.bytedance.adsdk.ugeno.kg.kg
    public void gff(View view, int i) {
        hm(view, i);
    }

    public void hm(View view, int i) {
        int iFxn;
        view.setVisibility(i);
        try {
            hie hieVar = this.fxn.get(view);
            Object tag = view.getTag(151060224);
            if (i != 0) {
                if (i != 8 || (iFxn = this.kg.fxn(hieVar)) == -1) {
                    return;
                }
                this.kg.kg(iFxn);
                view.setTag(151060224, Integer.valueOf(iFxn));
                fxn(this.kg);
                return;
            }
            if (tag == null || this.kg.fxn(hieVar) != -1) {
                return;
            }
            int iIntValue = ((Integer) tag).intValue();
            if (iIntValue < this.kg.fxn()) {
                this.kg.fxn(this.fxn.get(view), iIntValue);
            } else {
                this.kg.fxn(this.fxn.get(view), this.kg.fxn());
            }
            fxn(this.kg);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.kg
    public void kg(int i) {
        hie hieVar = this.kg;
        if (hieVar != null) {
            kg(hieVar, i);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        hm hmVar = this.gff;
        if (hmVar != null) {
            hmVar.sg();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hm hmVar = this.gff;
        if (hmVar != null) {
            hmVar.tw();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        hm hmVar = this.gff;
        if (hmVar != null) {
            hmVar.fxn(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hm hmVar = this.gff;
        if (hmVar != null) {
            hmVar.bh();
        }
        if (!(getParent() instanceof gff)) {
            fxn(View.MeasureSpec.makeMeasureSpec(i3 - i, 1073741824), View.MeasureSpec.makeMeasureSpec(i4 - i2, 1073741824));
        }
        fxn(this.kg, 0.0f, 0.0f);
        hm hmVar2 = this.gff;
        if (hmVar2 != null) {
            hmVar2.fxn(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (!(getParent() instanceof gff)) {
            fxn(i, i2);
        }
        hm hmVar = this.gff;
        if (hmVar != null) {
            int[] iArrFxn = hmVar.fxn(i, i2);
            setMeasuredDimension(iArrFxn[0], iArrFxn[1]);
        } else {
            setMeasuredDimension(Math.round(this.kg.tw()), Math.round(this.kg.jq()));
        }
        hm hmVar2 = this.gff;
        if (hmVar2 != null) {
            hmVar2.rb();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        hm hmVar = this.gff;
        if (hmVar != null) {
            hmVar.kg(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            fxn(getChildAt(i), false);
        }
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            fxn(getChildAt(i), true);
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        fxn(view, false);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        fxn(getChildAt(i), false);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        fxn(view, true);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            fxn(getChildAt(i3), false);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            fxn(getChildAt(i3), true);
        }
        super.removeViewsInLayout(i, i2);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.hm.fxn(i);
    }

    public void setBorderRadius(float f) {
        this.hm.fxn(f);
    }

    public void setRipple(float f) {
        tw twVar = this.hm;
        if (twVar != null) {
            twVar.kg(f);
        }
    }

    public void setRubIn(float f) {
        tw twVar = this.hm;
        if (twVar != null) {
            twVar.rb(f);
        }
    }

    public void setShine(float f) {
        tw twVar = this.hm;
        if (twVar != null) {
            twVar.gff(f);
        }
    }

    public void setStretch(float f) {
        tw twVar = this.hm;
        if (twVar != null) {
            twVar.hm(f);
        }
    }

    public gff(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.hm = new tw(this);
        hie hieVarFxn = dgx.fxn();
        this.kg = hieVarFxn;
        this.fxn = new HashMap();
        hieVarFxn.fxn(this);
        hieVarFxn.fxn((com.bytedance.adsdk.ugeno.yoga.sg) new kg());
        fxn((fxn) generateDefaultLayoutParams(), hieVarFxn, this);
    }

    @Override // com.bytedance.adsdk.ugeno.kg.kg
    public void fxn(int i) {
        hie hieVar = this.kg;
        if (hieVar != null) {
            fxn(hieVar, i);
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.kg
    public void kg(View view, int i) {
        hie hieVarFxn;
        if (view == null || (hieVarFxn = fxn(view)) == null) {
            return;
        }
        kg(hieVarFxn, i);
        view.requestLayout();
    }

    @Override // com.bytedance.adsdk.ugeno.kg.kg
    public void fxn(View view, int i) {
        hie hieVarFxn;
        if (view == null || (hieVarFxn = fxn(view)) == null) {
            return;
        }
        fxn(hieVarFxn, i);
        view.requestLayout();
    }

    private void kg(hie hieVar, int i) {
        if (i == -1) {
            hieVar.sg(100.0f);
        } else if (i == -2) {
            hieVar.rb();
        } else {
            hieVar.bh(i);
        }
    }

    private void fxn(hie hieVar, int i) {
        if (i == -1) {
            hieVar.rb(100.0f);
        } else if (i == -2) {
            hieVar.hm();
        } else {
            hieVar.hm(i);
        }
    }

    public static class kg implements com.bytedance.adsdk.ugeno.yoga.sg {
        @Override // com.bytedance.adsdk.ugeno.yoga.sg
        public long fxn(hie hieVar, float f, com.bytedance.adsdk.ugeno.yoga.tw twVar, float f2, com.bytedance.adsdk.ugeno.yoga.tw twVar2) {
            View view = (View) hieVar.hie();
            if (view == null || (view instanceof gff)) {
                return jq.fxn(0, 0);
            }
            view.measure(View.MeasureSpec.makeMeasureSpec((int) f, fxn(twVar)), View.MeasureSpec.makeMeasureSpec((int) f2, fxn(twVar2)));
            return jq.fxn(view.getMeasuredWidth(), view.getMeasuredHeight());
        }

        private int fxn(com.bytedance.adsdk.ugeno.yoga.tw twVar) {
            if (twVar == com.bytedance.adsdk.ugeno.yoga.tw.AT_MOST) {
                return Integer.MIN_VALUE;
            }
            return twVar == com.bytedance.adsdk.ugeno.yoga.tw.EXACTLY ? 1073741824 : 0;
        }
    }

    public static class fxn extends ViewGroup.LayoutParams {
        private float bh;
        private float ckl;
        private float dgx;
        SparseArray<Float> fxn;
        private float gff;
        private float hie;
        private float hm;
        private float je;
        private float jq;
        SparseArray<String> kg;
        private float mvp;
        private float rb;
        private float rlu;
        private float rmu;

        /* renamed from: sg */
        private float f19946sg;
        private float tw;
        private float ud;
        private float xdg;
        private float zu;

        public fxn(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (layoutParams instanceof fxn) {
                fxn fxnVar = (fxn) layoutParams;
                this.fxn = fxnVar.fxn.clone();
                this.kg = fxnVar.kg.clone();
                return;
            }
            this.fxn = new SparseArray<>();
            this.kg = new SparseArray<>();
            if (layoutParams.width >= 0) {
                this.fxn.put(15, Float.valueOf(((ViewGroup.LayoutParams) this).width));
            }
            if (layoutParams.height >= 0) {
                this.fxn.put(16, Float.valueOf(((ViewGroup.LayoutParams) this).height));
            }
        }

        public void bh(float f) {
            this.mvp = f;
            this.fxn.put(14, Float.valueOf(f));
        }

        public void ckl(float f) {
            this.rmu = f;
            this.fxn.put(25, Float.valueOf(f));
        }

        public void dgx(float f) {
            this.gff = f;
            this.fxn.put(17, Float.valueOf(f));
        }

        public void fxn(float f) {
            this.f19946sg = f;
            this.fxn.put(5, Float.valueOf(f));
        }

        public void gff(float f) {
            this.jq = f;
            this.fxn.put(7, Float.valueOf(f));
        }

        public void hie(float f) {
            this.xdg = f;
            this.fxn.put(13, Float.valueOf(f));
        }

        public void hm(float f) {
            this.hie = f;
            this.fxn.put(8, Float.valueOf(f));
        }

        public void jq(float f) {
            this.ckl = f;
            this.fxn.put(12, Float.valueOf(f));
        }

        public void kg(float f) {
            this.tw = f;
            this.fxn.put(6, Float.valueOf(f));
        }

        public void mvp(float f) {
            this.hm = f;
            this.fxn.put(18, Float.valueOf(f));
        }

        public void rb(float f) {
            this.dgx = f;
            this.fxn.put(9, Float.valueOf(f));
        }

        public void rlu(float f) {
            this.rb = f;
            this.fxn.put(19, Float.valueOf(f));
        }

        public void rmu(float f) {
            this.ud = f;
            this.fxn.put(28, Float.valueOf(f));
        }

        public void sg(float f) {
            this.rlu = f;
            this.fxn.put(10, Float.valueOf(f));
        }

        public void tw(float f) {
            this.zu = f;
            this.fxn.put(11, Float.valueOf(f));
        }

        public void xdg(float f) {
            this.je = f;
            this.fxn.put(27, Float.valueOf(f));
        }

        public void zu(float f) {
            this.bh = f;
            this.fxn.put(20, Float.valueOf(f));
        }

        public fxn(int i, int i2) {
            super(i, i2);
            this.fxn = new SparseArray<>();
            this.kg = new SparseArray<>();
            if (i == -2 || i == -1 || i >= 0) {
                this.fxn.put(15, Float.valueOf(i));
            }
            if (i2 == -2 || i2 == -1 || i2 >= 0) {
                this.fxn.put(16, Float.valueOf(i2));
            }
        }
    }

    private void fxn(hie hieVar) {
        if (hieVar.kg() != null) {
            fxn(hieVar.kg());
        } else {
            hieVar.fxn(Float.NaN, Float.NaN);
        }
    }

    private void fxn(View view, boolean z) {
        hie hieVar = this.fxn.get(view);
        if (hieVar == null) {
            return;
        }
        hie hieVarKg = hieVar.kg();
        int i = 0;
        while (true) {
            if (i >= hieVarKg.fxn()) {
                break;
            }
            if (hieVarKg.fxn(i).equals(hieVar)) {
                hieVarKg.kg(i);
                break;
            }
            i++;
        }
        hieVar.fxn((Object) null);
        this.fxn.remove(view);
        if (z) {
            this.kg.fxn(Float.NaN, Float.NaN);
        }
    }

    private void fxn(hie hieVar, float f, float f2) {
        View view = (View) hieVar.hie();
        if (view != null && view != this) {
            if (view.getVisibility() == 8) {
                return;
            }
            int iRound = Math.round(hieVar.bh() + f);
            int iRound2 = Math.round(hieVar.sg() + f2);
            view.measure(View.MeasureSpec.makeMeasureSpec(Math.round(hieVar.tw()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(hieVar.jq()), 1073741824));
            view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
        }
        int iFxn = hieVar.fxn();
        for (int i = 0; i < iFxn; i++) {
            if (equals(view)) {
                fxn(hieVar.fxn(i), f, f2);
            } else if (!(view instanceof gff)) {
                fxn(hieVar.fxn(i), hieVar.bh() + f, hieVar.sg() + f2);
            }
        }
    }

    private void fxn(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == 1073741824) {
            this.kg.bh(size2);
        }
        if (mode == 1073741824) {
            this.kg.hm(size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.kg.dgx(size2);
        }
        if (mode == Integer.MIN_VALUE) {
            this.kg.hie(size);
        }
        this.kg.fxn(Float.NaN, Float.NaN);
    }

    public static void fxn(fxn fxnVar, hie hieVar, View view) {
        if (view.getResources().getConfiguration().getLayoutDirection() == 1) {
            hieVar.fxn(com.bytedance.adsdk.ugeno.yoga.gff.RTL);
        }
        Drawable background = view.getBackground();
        if (background != null) {
            if (background.getPadding(new Rect())) {
                hieVar.kg(com.bytedance.adsdk.ugeno.yoga.hm.LEFT, r0.left);
                hieVar.kg(com.bytedance.adsdk.ugeno.yoga.hm.TOP, r0.top);
                hieVar.kg(com.bytedance.adsdk.ugeno.yoga.hm.RIGHT, r0.right);
                hieVar.kg(com.bytedance.adsdk.ugeno.yoga.hm.BOTTOM, r0.bottom);
            }
        }
        for (int i = 0; i < fxnVar.fxn.size(); i++) {
            int iKeyAt = fxnVar.fxn.keyAt(i);
            float fFloatValue = fxnVar.fxn.valueAt(i).floatValue();
            if (iKeyAt == 4) {
                hieVar.gff(com.bytedance.adsdk.ugeno.yoga.fxn.fxn(Math.round(fFloatValue)));
            } else if (iKeyAt == 0) {
                hieVar.fxn(com.bytedance.adsdk.ugeno.yoga.fxn.fxn(Math.round(fFloatValue)));
            } else if (iKeyAt == 9) {
                hieVar.kg(com.bytedance.adsdk.ugeno.yoga.fxn.fxn(Math.round(fFloatValue)));
            } else if (iKeyAt == 25) {
                hieVar.mvp(fFloatValue);
            } else if (iKeyAt == 8) {
                if (fFloatValue < 0.0f) {
                    hieVar.gff();
                } else {
                    hieVar.gff(fFloatValue);
                }
            } else if (iKeyAt == 1) {
                hieVar.fxn(rb.fxn(Math.round(fFloatValue)));
            } else if (iKeyAt == 6) {
                hieVar.fxn(fFloatValue);
            } else if (iKeyAt == 7) {
                hieVar.kg(fFloatValue);
            } else if (iKeyAt == 16) {
                if (fFloatValue == -1.0f) {
                    hieVar.sg(100.0f);
                } else if (fFloatValue == -2.0f) {
                    hieVar.rb();
                } else {
                    hieVar.bh(fFloatValue);
                }
            } else if (iKeyAt == 18) {
                hieVar.fxn(com.bytedance.adsdk.ugeno.yoga.hm.LEFT, fFloatValue);
            } else if (iKeyAt == 3) {
                hieVar.fxn(bh.fxn(Math.round(fFloatValue)));
            } else if (iKeyAt == 17) {
                hieVar.fxn(com.bytedance.adsdk.ugeno.yoga.hm.TOP, fFloatValue);
            } else if (iKeyAt == 20) {
                hieVar.fxn(com.bytedance.adsdk.ugeno.yoga.hm.RIGHT, fFloatValue);
            } else if (iKeyAt == 19) {
                hieVar.fxn(com.bytedance.adsdk.ugeno.yoga.hm.BOTTOM, fFloatValue);
            } else if (iKeyAt == 28) {
                hieVar.jq(fFloatValue);
            } else if (iKeyAt == 27) {
                hieVar.tw(fFloatValue);
            } else if (iKeyAt == 22) {
                hieVar.kg(com.bytedance.adsdk.ugeno.yoga.hm.LEFT, fFloatValue);
            } else if (iKeyAt == 21) {
                hieVar.kg(com.bytedance.adsdk.ugeno.yoga.hm.TOP, fFloatValue);
            } else if (iKeyAt == 24) {
                hieVar.kg(com.bytedance.adsdk.ugeno.yoga.hm.RIGHT, fFloatValue);
            } else if (iKeyAt == 23) {
                hieVar.kg(com.bytedance.adsdk.ugeno.yoga.hm.BOTTOM, fFloatValue);
            } else if (iKeyAt == 11) {
                hieVar.gff(com.bytedance.adsdk.ugeno.yoga.hm.LEFT, fFloatValue);
            } else if (iKeyAt == 10) {
                hieVar.gff(com.bytedance.adsdk.ugeno.yoga.hm.TOP, fFloatValue);
            } else if (iKeyAt == 13) {
                hieVar.gff(com.bytedance.adsdk.ugeno.yoga.hm.RIGHT, fFloatValue);
            } else if (iKeyAt == 12) {
                hieVar.gff(com.bytedance.adsdk.ugeno.yoga.hm.BOTTOM, fFloatValue);
            } else if (iKeyAt == 14) {
                hieVar.fxn(rlu.fxn(Math.round(fFloatValue)));
            } else if (iKeyAt == 15) {
                if (fFloatValue == -1.0f) {
                    hieVar.rb(100.0f);
                } else if (fFloatValue == -2.0f) {
                    hieVar.hm();
                } else {
                    hieVar.hm(fFloatValue);
                }
            } else if (iKeyAt == 2) {
                hieVar.fxn(zu.fxn(Math.round(fFloatValue)));
            }
        }
    }

    public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        this.gff = gffVar;
    }
}
