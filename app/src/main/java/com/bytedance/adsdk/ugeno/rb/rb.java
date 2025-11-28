package com.bytedance.adsdk.ugeno.rb;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.rb.hm;
import com.bytedance.adsdk.ugeno.sg.sg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class rb extends ViewGroup implements com.bytedance.adsdk.ugeno.rb.fxn {
    private int bh;
    private hm ckl;
    private int dgx;
    private int fxn;
    private int gff;
    private int hie;
    private int hm;
    private hm.fxn je;
    private int jq;
    private int kg;
    private int mvp;
    private int rb;
    private int[] rlu;
    private com.bytedance.adsdk.ugeno.hm rmu;

    /* renamed from: sg, reason: collision with root package name */
    private Drawable f19938sg;
    private Drawable tw;
    private List<gff> xdg;
    private SparseIntArray zu;

    public static class fxn extends ViewGroup.MarginLayoutParams implements kg {
        public static final Parcelable.Creator<fxn> CREATOR = new Parcelable.Creator<fxn>() { // from class: com.bytedance.adsdk.ugeno.rb.rb.fxn.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public fxn createFromParcel(Parcel parcel) {
                return new fxn(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public fxn[] newArray(int i) {
                return new fxn[i];
            }
        };
        private int bh;
        private int fxn;
        private float gff;
        private boolean hie;
        private int hm;
        private int jq;
        private float kg;
        private float rb;

        /* renamed from: sg, reason: collision with root package name */
        private int f19939sg;
        private int tw;

        public fxn(fxn fxnVar) {
            super((ViewGroup.MarginLayoutParams) fxnVar);
            this.fxn = 1;
            this.kg = 0.0f;
            this.gff = 0.0f;
            this.hm = -1;
            this.rb = -1.0f;
            this.bh = -1;
            this.f19939sg = -1;
            this.tw = ViewCompat.MEASURED_SIZE_MASK;
            this.jq = ViewCompat.MEASURED_SIZE_MASK;
            this.fxn = fxnVar.fxn;
            this.kg = fxnVar.kg;
            this.gff = fxnVar.gff;
            this.hm = fxnVar.hm;
            this.rb = fxnVar.rb;
            this.bh = fxnVar.bh;
            this.f19939sg = fxnVar.f19939sg;
            this.tw = fxnVar.tw;
            this.jq = fxnVar.jq;
            this.hie = fxnVar.hie;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public int bh() {
            return this.hm;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public int ckl() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public boolean dgx() {
            return this.hie;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public int fxn() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public int gff() {
            return this.fxn;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public int hie() {
            return this.jq;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public float hm() {
            return this.kg;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public int jq() {
            return this.tw;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public int kg() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public float mvp() {
            return this.rb;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public float rb() {
            return this.gff;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public int rlu() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public int sg() {
            return this.bh;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public int tw() {
            return this.f19939sg;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.fxn);
            parcel.writeFloat(this.kg);
            parcel.writeFloat(this.gff);
            parcel.writeInt(this.hm);
            parcel.writeFloat(this.rb);
            parcel.writeInt(this.bh);
            parcel.writeInt(this.f19939sg);
            parcel.writeInt(this.tw);
            parcel.writeInt(this.jq);
            parcel.writeByte(this.hie ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public int xdg() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public int zu() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        public void fxn(float f) {
            this.kg = f;
        }

        public void gff(int i) {
            this.fxn = i;
        }

        public void hm(int i) {
            this.hm = i;
        }

        public void kg(float f) {
            this.gff = f;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public void fxn(int i) {
            this.bh = i;
        }

        public void gff(float f) {
            this.rb = f;
        }

        @Override // com.bytedance.adsdk.ugeno.rb.kg
        public void kg(int i) {
            this.f19939sg = i;
        }

        public fxn(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.fxn = 1;
            this.kg = 0.0f;
            this.gff = 0.0f;
            this.hm = -1;
            this.rb = -1.0f;
            this.bh = -1;
            this.f19939sg = -1;
            this.tw = ViewCompat.MEASURED_SIZE_MASK;
            this.jq = ViewCompat.MEASURED_SIZE_MASK;
        }

        public fxn(int i, int i2) {
            super(new ViewGroup.LayoutParams(i, i2));
            this.fxn = 1;
            this.kg = 0.0f;
            this.gff = 0.0f;
            this.hm = -1;
            this.rb = -1.0f;
            this.bh = -1;
            this.f19939sg = -1;
            this.tw = ViewCompat.MEASURED_SIZE_MASK;
            this.jq = ViewCompat.MEASURED_SIZE_MASK;
        }

        public fxn(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.fxn = 1;
            this.kg = 0.0f;
            this.gff = 0.0f;
            this.hm = -1;
            this.rb = -1.0f;
            this.bh = -1;
            this.f19939sg = -1;
            this.tw = ViewCompat.MEASURED_SIZE_MASK;
            this.jq = ViewCompat.MEASURED_SIZE_MASK;
        }

        public fxn(Parcel parcel) {
            super(0, 0);
            this.fxn = 1;
            this.kg = 0.0f;
            this.gff = 0.0f;
            this.hm = -1;
            this.rb = -1.0f;
            this.bh = -1;
            this.f19939sg = -1;
            this.tw = ViewCompat.MEASURED_SIZE_MASK;
            this.jq = ViewCompat.MEASURED_SIZE_MASK;
            this.fxn = parcel.readInt();
            this.kg = parcel.readFloat();
            this.gff = parcel.readFloat();
            this.hm = parcel.readInt();
            this.rb = parcel.readFloat();
            this.bh = parcel.readInt();
            this.f19939sg = parcel.readInt();
            this.tw = parcel.readInt();
            this.jq = parcel.readInt();
            this.hie = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public rb(Context context) {
        super(context, null);
        this.bh = -1;
        this.ckl = new hm(this);
        this.xdg = new ArrayList();
        this.je = new hm.fxn();
    }

    private boolean bh(int i) {
        if (i >= 0 && i < this.xdg.size()) {
            for (int i2 = i + 1; i2 < this.xdg.size(); i2++) {
                if (this.xdg.get(i2).kg() > 0) {
                    return false;
                }
            }
            if (fxn()) {
                return (this.jq & 4) != 0;
            }
            if ((this.hie & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean hm(int i, int i2) {
        return rb(i, i2) ? fxn() ? (this.hie & 1) != 0 : (this.jq & 1) != 0 : fxn() ? (this.hie & 2) != 0 : (this.jq & 2) != 0;
    }

    private boolean rb(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View viewGff = gff(i - i3);
            if (viewGff != null && viewGff.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.zu == null) {
            this.zu = new SparseIntArray(getChildCount());
        }
        this.rlu = this.ckl.fxn(view, i, layoutParams, this.zu);
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof fxn;
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public int fxn(View view) {
        return 0;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof fxn ? new fxn((fxn) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new fxn((ViewGroup.MarginLayoutParams) layoutParams) : new fxn(layoutParams);
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public int getAlignContent() {
        return this.rb;
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public int getAlignItems() {
        return this.hm;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f19938sg;
    }

    public Drawable getDividerDrawableVertical() {
        return this.tw;
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public int getFlexDirection() {
        return this.fxn;
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<gff> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.xdg.size());
        for (gff gffVar : this.xdg) {
            if (gffVar.kg() != 0) {
                arrayList.add(gffVar);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public List<gff> getFlexLinesInternal() {
        return this.xdg;
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public int getFlexWrap() {
        return this.kg;
    }

    public int getJustifyContent() {
        return this.gff;
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public int getLargestMainSize() {
        Iterator<gff> it = this.xdg.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().rb);
        }
        return iMax;
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public int getMaxLine() {
        return this.bh;
    }

    public int getShowDividerHorizontal() {
        return this.jq;
    }

    public int getShowDividerVertical() {
        return this.hie;
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public int getSumOfCrossSize() {
        int size = this.xdg.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            gff gffVar = this.xdg.get(i2);
            if (hm(i2)) {
                i += fxn() ? this.dgx : this.mvp;
            }
            if (bh(i2)) {
                i += fxn() ? this.dgx : this.mvp;
            }
            i += gffVar.f19937sg;
        }
        return i;
    }

    public View gff(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.rlu;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public View kg(int i) {
        return gff(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.hm hmVar = this.rmu;
        if (hmVar != null) {
            hmVar.sg();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.hm hmVar = this.rmu;
        if (hmVar != null) {
            hmVar.tw();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.tw == null && this.f19938sg == null) {
            return;
        }
        if (this.jq == 0 && this.hie == 0) {
            return;
        }
        int iFxn = sg.fxn(this);
        int i = this.fxn;
        if (i == 0) {
            fxn(canvas, iFxn == 1, this.kg == 2);
            return;
        }
        if (i == 1) {
            fxn(canvas, iFxn != 1, this.kg == 2);
            return;
        }
        if (i == 2) {
            boolean z = iFxn == 1;
            if (this.kg == 2) {
                z = !z;
            }
            kg(canvas, z, false);
            return;
        }
        if (i != 3) {
            return;
        }
        boolean z2 = iFxn == 1;
        if (this.kg == 2) {
            z2 = !z2;
        }
        kg(canvas, z2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        rb rbVar;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        rb rbVar2;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z4;
        com.bytedance.adsdk.ugeno.hm hmVar = this.rmu;
        if (hmVar != null) {
            hmVar.bh();
        }
        int iFxn = sg.fxn(this);
        int i13 = this.fxn;
        if (i13 == 0) {
            if (iFxn == 1) {
                z2 = true;
                rbVar = this;
                i5 = i;
                i8 = i2;
                i7 = i4;
                i6 = i3;
            } else {
                z2 = false;
                rbVar = this;
                i5 = i;
                i6 = i3;
                i7 = i4;
                i8 = i2;
            }
            rbVar.fxn(z2, i5, i8, i6, i7);
        } else if (i13 == 1) {
            if (iFxn != 1) {
                z3 = true;
                rbVar2 = this;
                i9 = i;
                i12 = i2;
                i11 = i4;
                i10 = i3;
            } else {
                z3 = false;
                rbVar2 = this;
                i9 = i;
                i10 = i3;
                i11 = i4;
                i12 = i2;
            }
            rbVar2.fxn(z3, i9, i12, i10, i11);
        } else if (i13 == 2) {
            z4 = iFxn == 1;
            if (this.kg == 2) {
                z4 = !z4;
            }
            fxn(z4, false, i, i2, i3, i4);
        } else {
            if (i13 != 3) {
                throw new IllegalStateException("Invalid flex direction is set: " + this.fxn);
            }
            z4 = iFxn == 1;
            if (this.kg == 2) {
                z4 = !z4;
            }
            fxn(z4, true, i, i2, i3, i4);
        }
        com.bytedance.adsdk.ugeno.hm hmVar2 = this.rmu;
        if (hmVar2 != null) {
            hmVar2.fxn(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.hm hmVar = this.rmu;
        if (hmVar != null) {
            int[] iArrFxn = hmVar.fxn(i, i2);
            fxn(iArrFxn[0], iArrFxn[1]);
        } else {
            fxn(i, i2);
        }
        com.bytedance.adsdk.ugeno.hm hmVar2 = this.rmu;
        if (hmVar2 != null) {
            hmVar2.rb();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.hm hmVar = this.rmu;
        if (hmVar != null) {
            hmVar.kg(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setAlignContent(int i) {
        if (this.rb != i) {
            this.rb = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.hm != i) {
            this.hm = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f19938sg) {
            return;
        }
        this.f19938sg = drawable;
        if (drawable != null) {
            this.dgx = drawable.getIntrinsicHeight();
        } else {
            this.dgx = 0;
        }
        kg();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.tw) {
            return;
        }
        this.tw = drawable;
        if (drawable != null) {
            this.mvp = drawable.getIntrinsicWidth();
        } else {
            this.mvp = 0;
        }
        kg();
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.fxn != i) {
            this.fxn = i;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public void setFlexLines(List<gff> list) {
        this.xdg = list;
    }

    public void setFlexWrap(int i) {
        if (this.kg != i) {
            this.kg = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.gff != i) {
            this.gff = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.bh != i) {
            this.bh = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.jq) {
            this.jq = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.hie) {
            this.hie = i;
            requestLayout();
        }
    }

    private void fxn(int i, int i2) {
        if (this.zu == null) {
            this.zu = new SparseIntArray(getChildCount());
        }
        if (this.ckl.kg(this.zu)) {
            this.rlu = this.ckl.fxn(this.zu);
        }
        int i3 = this.fxn;
        if (i3 == 0 || i3 == 1) {
            kg(i, i2);
        } else if (i3 == 2 || i3 == 3) {
            gff(i, i2);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.fxn);
        }
    }

    private void kg(int i, int i2) {
        this.xdg.clear();
        this.je.fxn();
        this.ckl.fxn(this.je, i, i2);
        this.xdg = this.je.fxn;
        this.ckl.fxn(i, i2);
        if (this.hm == 3) {
            for (gff gffVar : this.xdg) {
                int iMax = Integer.MIN_VALUE;
                for (int i3 = 0; i3 < gffVar.tw; i3++) {
                    View viewGff = gff(gffVar.ckl + i3);
                    if (viewGff != null && viewGff.getVisibility() != 8) {
                        fxn fxnVar = (fxn) viewGff.getLayoutParams();
                        iMax = this.kg != 2 ? Math.max(iMax, viewGff.getMeasuredHeight() + Math.max(gffVar.mvp - viewGff.getBaseline(), ((ViewGroup.MarginLayoutParams) fxnVar).topMargin) + ((ViewGroup.MarginLayoutParams) fxnVar).bottomMargin) : Math.max(iMax, viewGff.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fxnVar).topMargin + Math.max((gffVar.mvp - viewGff.getMeasuredHeight()) + viewGff.getBaseline(), ((ViewGroup.MarginLayoutParams) fxnVar).bottomMargin));
                    }
                }
                gffVar.f19937sg = iMax;
            }
        }
        this.ckl.kg(i, i2, getPaddingTop() + getPaddingBottom());
        this.ckl.fxn();
        fxn(this.fxn, i, i2, this.je.kg);
    }

    private void gff(int i, int i2) {
        this.xdg.clear();
        this.je.fxn();
        this.ckl.kg(this.je, i, i2);
        this.xdg = this.je.fxn;
        this.ckl.fxn(i, i2);
        this.ckl.kg(i, i2, getPaddingLeft() + getPaddingRight());
        this.ckl.fxn();
        fxn(this.fxn, i, i2, this.je.kg);
    }

    private boolean rb(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.xdg.get(i2).kg() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean hm(int i) {
        if (i >= 0 && i < this.xdg.size()) {
            if (rb(i)) {
                return fxn() ? (this.jq & 1) != 0 : (this.hie & 1) != 0;
            }
            if (fxn()) {
                return (this.jq & 2) != 0;
            }
            if ((this.hie & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public View fxn(int i) {
        return getChildAt(i);
    }

    private void fxn(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i != 2 && i != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(i)));
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else if (mode == 1073741824) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else {
            throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(mode)));
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i3, i4);
        } else if (mode2 == 1073741824) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else {
            throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(mode2)));
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    private void kg(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int bottom;
        int top2;
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.xdg.size();
        for (int i3 = 0; i3 < size; i3++) {
            gff gffVar = this.xdg.get(i3);
            for (int i4 = 0; i4 < gffVar.tw; i4++) {
                int i5 = gffVar.ckl + i4;
                View viewGff = gff(i5);
                if (viewGff != null && viewGff.getVisibility() != 8) {
                    fxn fxnVar = (fxn) viewGff.getLayoutParams();
                    if (hm(i5, i4)) {
                        if (z2) {
                            top2 = viewGff.getBottom() + ((ViewGroup.MarginLayoutParams) fxnVar).bottomMargin;
                        } else {
                            top2 = (viewGff.getTop() - ((ViewGroup.MarginLayoutParams) fxnVar).topMargin) - this.dgx;
                        }
                        kg(canvas, gffVar.fxn, top2, gffVar.f19937sg);
                    }
                    if (i4 == gffVar.tw - 1 && (this.jq & 4) > 0) {
                        if (z2) {
                            bottom = (viewGff.getTop() - ((ViewGroup.MarginLayoutParams) fxnVar).topMargin) - this.dgx;
                        } else {
                            bottom = viewGff.getBottom() + ((ViewGroup.MarginLayoutParams) fxnVar).bottomMargin;
                        }
                        kg(canvas, gffVar.fxn, bottom, gffVar.f19937sg);
                    }
                }
            }
            if (hm(i3)) {
                if (z) {
                    i2 = gffVar.gff;
                } else {
                    i2 = gffVar.fxn - this.mvp;
                }
                fxn(canvas, i2, paddingTop, iMax);
            }
            if (bh(i3) && (this.hie & 4) > 0) {
                if (z) {
                    i = gffVar.fxn - this.mvp;
                } else {
                    i = gffVar.gff;
                }
                fxn(canvas, i, paddingTop, iMax);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public boolean fxn() {
        int i = this.fxn;
        return i == 0 || i == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fxn(boolean r25, int r26, int r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.rb.rb.fxn(boolean, int, int, int, int):void");
    }

    private void kg(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f19938sg;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.dgx + i2);
        this.f19938sg.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public int kg(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    private void kg() {
        if (this.f19938sg == null && this.tw == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fxn(boolean r25, boolean r26, int r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.rb.rb.fxn(boolean, boolean, int, int, int, int):void");
    }

    private void fxn(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.xdg.size();
        for (int i3 = 0; i3 < size; i3++) {
            gff gffVar = this.xdg.get(i3);
            for (int i4 = 0; i4 < gffVar.tw; i4++) {
                int i5 = gffVar.ckl + i4;
                View viewGff = gff(i5);
                if (viewGff != null && viewGff.getVisibility() != 8) {
                    fxn fxnVar = (fxn) viewGff.getLayoutParams();
                    if (hm(i5, i4)) {
                        if (z) {
                            left = viewGff.getRight() + ((ViewGroup.MarginLayoutParams) fxnVar).rightMargin;
                        } else {
                            left = (viewGff.getLeft() - ((ViewGroup.MarginLayoutParams) fxnVar).leftMargin) - this.mvp;
                        }
                        fxn(canvas, left, gffVar.kg, gffVar.f19937sg);
                    }
                    if (i4 == gffVar.tw - 1 && (this.hie & 4) > 0) {
                        if (z) {
                            right = (viewGff.getLeft() - ((ViewGroup.MarginLayoutParams) fxnVar).leftMargin) - this.mvp;
                        } else {
                            right = viewGff.getRight() + ((ViewGroup.MarginLayoutParams) fxnVar).rightMargin;
                        }
                        fxn(canvas, right, gffVar.kg, gffVar.f19937sg);
                    }
                }
            }
            if (hm(i3)) {
                if (z2) {
                    i2 = gffVar.hm;
                } else {
                    i2 = gffVar.kg - this.dgx;
                }
                kg(canvas, paddingLeft, i2, iMax);
            }
            if (bh(i3) && (this.jq & 4) > 0) {
                if (z2) {
                    i = gffVar.kg - this.dgx;
                } else {
                    i = gffVar.hm;
                }
                kg(canvas, paddingLeft, i, iMax);
            }
        }
    }

    private void fxn(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.tw;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.mvp + i, i3 + i2);
        this.tw.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public int fxn(View view, int i, int i2) {
        int i3;
        int i4;
        if (fxn()) {
            i3 = hm(i, i2) ? this.mvp : 0;
            if ((this.hie & 4) <= 0) {
                return i3;
            }
            i4 = this.mvp;
        } else {
            i3 = hm(i, i2) ? this.dgx : 0;
            if ((this.jq & 4) <= 0) {
                return i3;
            }
            i4 = this.dgx;
        }
        return i3 + i4;
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public void fxn(gff gffVar) {
        if (fxn()) {
            if ((this.hie & 4) > 0) {
                int i = gffVar.rb;
                int i2 = this.mvp;
                gffVar.rb = i + i2;
                gffVar.bh += i2;
                return;
            }
            return;
        }
        if ((this.jq & 4) > 0) {
            int i3 = gffVar.rb;
            int i4 = this.dgx;
            gffVar.rb = i3 + i4;
            gffVar.bh += i4;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public int fxn(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.bytedance.adsdk.ugeno.rb.fxn
    public void fxn(View view, int i, int i2, gff gffVar) {
        if (hm(i, i2)) {
            if (fxn()) {
                int i3 = gffVar.rb;
                int i4 = this.mvp;
                gffVar.rb = i3 + i4;
                gffVar.bh += i4;
                return;
            }
            int i5 = gffVar.rb;
            int i6 = this.dgx;
            gffVar.rb = i5 + i6;
            gffVar.bh += i6;
        }
    }

    public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        this.rmu = gffVar;
    }
}
