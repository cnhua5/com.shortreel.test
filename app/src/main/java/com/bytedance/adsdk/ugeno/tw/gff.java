package com.bytedance.adsdk.ugeno.tw;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes3.dex */
public class gff extends ViewGroup {
    private final Runnable afz;
    private int ax;
    private boolean bx;
    private int ci;
    private bh ckl;
    private boolean deg;
    private Parcelable dgx;
    private float dx;
    private int ei;
    private List<hm> fe;
    private int fqt;
    private boolean fsb;
    private int fxn;
    private ArrayList<View> gaw;
    com.bytedance.adsdk.ugeno.tw.kg gff;
    private boolean ggo;
    private List<Object> hb;
    private int hie;
    int hm;
    private float ij;
    private float ils;
    private int iwp;
    private int je;
    private final Rect jq;
    private int jz;
    private boolean ke;
    private int kee;
    private boolean kwc;
    private hm kwn;
    private hm ln;
    private int mve;
    private ClassLoader mvp;
    private EdgeEffect np;
    private EdgeEffect pjf;
    private int ps;
    private int qhf;
    private int qn;
    private Scroller rlu;
    private Drawable rmu;
    private int rns;
    private int rz;

    /* renamed from: sg, reason: collision with root package name */
    private final ArrayList<kg> f19940sg;
    private float swx;
    private final kg tw;
    private int ud;
    private boolean uhw;
    private float ums;
    private int uws;
    private VelocityTracker wc;
    private int xdg;
    private boolean xtn;
    private float yws;
    private int zk;
    private boolean zn;
    private boolean zu;
    private rb zz;
    static final int[] kg = {R.attr.layout_gravity};
    private static final Comparator<kg> rb = new Comparator<kg>() { // from class: com.bytedance.adsdk.ugeno.tw.gff.1
        @Override // java.util.Comparator
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public int compare(kg kgVar, kg kgVar2) {
            return kgVar.kg - kgVar2.kg;
        }
    };
    private static final Interpolator bh = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.tw.gff.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private static final tw vts = new tw();

    public class bh extends DataSetObserver {
        public bh() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() throws Resources.NotFoundException {
            gff.this.kg();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() throws Resources.NotFoundException {
            gff.this.kg();
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface fxn {
    }

    public interface hm {
        void dgx(int i);

        void fxn(int i, float f, int i2);

        void mvp(int i);
    }

    public static class kg {
        Object fxn;
        boolean gff;
        float hm;
        int kg;
        float rb;
    }

    public interface rb {
        void fxn(View view, float f);
    }

    public static class sg extends com.bytedance.adsdk.ugeno.tw.fxn {
        public static final Parcelable.Creator<sg> CREATOR = new Parcelable.ClassLoaderCreator<sg>() { // from class: com.bytedance.adsdk.ugeno.tw.gff.sg.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public sg createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new sg(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public sg createFromParcel(Parcel parcel) {
                return new sg(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public sg[] newArray(int i) {
                return new sg[i];
            }
        };
        Parcelable gff;
        ClassLoader hm;
        int kg;

        public sg(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.kg + "}";
        }

        @Override // com.bytedance.adsdk.ugeno.tw.fxn, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.kg);
            parcel.writeParcelable(this.gff, i);
        }

        public sg(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.kg = parcel.readInt();
            this.gff = parcel.readParcelable(classLoader);
            this.hm = classLoader;
        }
    }

    public static class tw implements Comparator<View> {
        @Override // java.util.Comparator
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            C0142gff c0142gff = (C0142gff) view.getLayoutParams();
            C0142gff c0142gff2 = (C0142gff) view2.getLayoutParams();
            boolean z = c0142gff.fxn;
            return z != c0142gff2.fxn ? z ? 1 : -1 : c0142gff.rb - c0142gff2.rb;
        }
    }

    public gff(Context context) {
        super(context);
        this.f19940sg = new ArrayList<>();
        this.tw = new kg();
        this.jq = new Rect();
        this.hie = -1;
        this.dgx = null;
        this.mvp = null;
        this.dx = -3.4028235E38f;
        this.ums = Float.MAX_VALUE;
        this.mve = 1;
        this.qhf = -1;
        this.xtn = true;
        this.fsb = false;
        this.afz = new Runnable() { // from class: com.bytedance.adsdk.ugeno.tw.gff.3
            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                gff.this.setScrollState(0);
                gff.this.gff();
            }
        };
        this.rns = 0;
        fxn();
    }

    private void bh() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((C0142gff) getChildAt(i).getLayoutParams()).fxn) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void hie() {
        this.zn = false;
        this.ggo = false;
        VelocityTracker velocityTracker = this.wc;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.wc = null;
        }
    }

    private boolean hm(int i) {
        if (this.f19940sg.size() == 0) {
            if (this.xtn) {
                return false;
            }
            this.kwc = false;
            fxn(0, 0.0f, 0);
            if (this.kwc) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        kg kgVarJq = jq();
        int clientWidth = getClientWidth();
        int i2 = this.xdg;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = kgVarJq.kg;
        float f2 = ((i / f) - kgVarJq.rb) / (kgVarJq.hm + (i2 / f));
        this.kwc = false;
        fxn(i4, f2, (int) (i3 * f2));
        if (this.kwc) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private kg jq() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.xdg / clientWidth : 0.0f;
        int i2 = 0;
        boolean z = true;
        kg kgVar = null;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.f19940sg.size()) {
            kg kgVar2 = this.f19940sg.get(i2);
            if (!z && kgVar2.kg != (i = i3 + 1)) {
                kgVar2 = this.tw;
                kgVar2.rb = f + f3 + f2;
                kgVar2.kg = i;
                kgVar2.hm = this.gff.fxn(i);
                i2--;
            }
            kg kgVar3 = kgVar2;
            f = kgVar3.rb;
            float f4 = kgVar3.hm + f + f2;
            if (!z && scrollX < f) {
                break;
            }
            if (scrollX < f4 || i2 == this.f19940sg.size() - 1) {
                return kgVar3;
            }
            int i4 = kgVar3.kg;
            float f5 = kgVar3.hm;
            i2++;
            i3 = i4;
            f3 = f5;
            kgVar = kgVar3;
            z = false;
        }
        return kgVar;
    }

    private void rb(int i) {
        hm hmVar = this.ln;
        if (hmVar != null) {
            hmVar.dgx(i);
        }
        List<hm> list = this.fe;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                hm hmVar2 = this.fe.get(i2);
                if (hmVar2 != null) {
                    hmVar2.dgx(i);
                }
            }
        }
        hm hmVar3 = this.kwn;
        if (hmVar3 != null) {
            hmVar3.dgx(i);
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.uhw != z) {
            this.uhw = z;
        }
    }

    private void sg() {
        if (this.qn != 0) {
            ArrayList<View> arrayList = this.gaw;
            if (arrayList == null) {
                this.gaw = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.gaw.add(getChildAt(i));
            }
            Collections.sort(this.gaw, vts);
        }
    }

    private boolean tw() {
        this.qhf = -1;
        hie();
        this.np.onRelease();
        this.pjf.onRelease();
        return this.np.isFinished() || this.pjf.isFinished();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        kg kgVarFxn;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (kgVarFxn = fxn(childAt)) != null && kgVarFxn.kg == this.hm) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        kg kgVarFxn;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (kgVarFxn = fxn(childAt)) != null && kgVarFxn.kg == this.hm) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C0142gff c0142gff = (C0142gff) layoutParams;
        boolean zGff = c0142gff.fxn | gff(view);
        c0142gff.fxn = zGff;
        if (!this.bx) {
            super.addView(view, i, layoutParams);
        } else {
            if (zGff) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            c0142gff.hm = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.gff == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.dx)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.ums));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0142gff) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.zu = true;
        if (this.rlu.isFinished() || !this.rlu.computeScrollOffset()) {
            fxn(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.rlu.getCurrX();
        int currY = this.rlu.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!hm(currX)) {
                this.rlu.abortAnimation();
                scrollTo(0, currY);
            }
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || fxn(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        kg kgVarFxn;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (kgVarFxn = fxn(childAt)) != null && kgVarFxn.kg == this.hm && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        com.bytedance.adsdk.ugeno.tw.kg kgVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (kgVar = this.gff) != null && kgVar.fxn() > 1)) {
            if (!this.np.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.dx * width);
                this.np.setSize(height, width);
                zDraw = this.np.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.pjf.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.ums + 1.0f)) * width2);
                this.pjf.setSize(height2, width2);
                zDraw |= this.pjf.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.np.finish();
            this.pjf.finish();
        }
        if (zDraw) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.rmu;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public void fxn() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.rlu = new Scroller(context, bh);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.rz = viewConfiguration.getScaledPagingTouchSlop();
        this.zk = (int) (400.0f * f);
        this.ei = viewConfiguration.getScaledMaximumFlingVelocity();
        this.np = new EdgeEffect(context);
        this.pjf = new EdgeEffect(context);
        this.kee = (int) (25.0f * f);
        this.ps = (int) (2.0f * f);
        this.ax = (int) (f * 16.0f);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0142gff();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public com.bytedance.adsdk.ugeno.tw.kg getAdapter() {
        return this.gff;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.qn == 2) {
            i2 = (i - 1) - i2;
        }
        return ((C0142gff) this.gaw.get(i2).getLayoutParams()).bh;
    }

    public int getCurrentItem() {
        return this.hm;
    }

    public int getOffscreenPageLimit() {
        return this.mve;
    }

    public int getPageMargin() {
        return this.xdg;
    }

    public void gff() throws Resources.NotFoundException {
        fxn(this.hm);
    }

    public void kg(hm hmVar) {
        List<hm> list = this.fe;
        if (list != null) {
            list.remove(hmVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.xtn = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.afz);
        Scroller scroller = this.rlu;
        if (scroller != null && !scroller.isFinished()) {
            this.rlu.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        super.onDraw(canvas);
        if (this.xdg <= 0 || this.rmu == null || this.f19940sg.size() <= 0 || this.gff == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f2 = this.xdg / width;
        int i3 = 0;
        kg kgVar = this.f19940sg.get(0);
        float f3 = kgVar.rb;
        int size = this.f19940sg.size();
        int i4 = kgVar.kg;
        int i5 = this.f19940sg.get(size - 1).kg;
        while (i4 < i5) {
            while (true) {
                i = kgVar.kg;
                if (i4 <= i || i3 >= size) {
                    break;
                }
                i3++;
                kgVar = this.f19940sg.get(i3);
            }
            if (i4 == i) {
                float f4 = kgVar.rb;
                float f5 = kgVar.hm;
                f = (f4 + f5) * width;
                f3 = f4 + f5 + f2;
            } else {
                float fFxn = this.gff.fxn(i4);
                f = (f3 + fFxn) * width;
                f3 += fFxn + f2;
            }
            if (this.xdg + f > scrollX) {
                i2 = scrollX;
                this.rmu.setBounds(Math.round(f), this.je, Math.round(this.xdg + f), this.ud);
                this.rmu.draw(canvas);
            } else {
                i2 = scrollX;
            }
            if (f > i2 + r2) {
                return;
            }
            i4++;
            scrollX = i2;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int iFindPointerIndex;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            tw();
            return false;
        }
        if (action != 0) {
            if (this.zn) {
                return true;
            }
            if (this.ggo) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.yws = x;
            this.ils = x;
            float y = motionEvent.getY();
            this.swx = y;
            this.ij = y;
            this.qhf = motionEvent.getPointerId(0);
            this.ggo = false;
            this.zu = true;
            this.rlu.computeScrollOffset();
            if (this.rns != 2 || Math.abs(this.rlu.getFinalX() - this.rlu.getCurrX()) <= this.ps) {
                fxn(false);
                this.zn = false;
            } else {
                this.rlu.abortAnimation();
                this.ke = false;
                gff();
                this.zn = true;
                gff(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.qhf;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f = x2 - this.ils;
                float fAbs = Math.abs(f);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.swx);
                if (f != 0.0f && !fxn(this.ils, f) && fxn(this, false, (int) f, (int) x2, (int) y2)) {
                    this.ils = x2;
                    this.ij = y2;
                    this.ggo = true;
                    return false;
                }
                int i2 = this.rz;
                if (fAbs > i2 && fAbs * 0.5f > fAbs2) {
                    this.zn = true;
                    gff(true);
                    setScrollState(1);
                    this.ils = f > 0.0f ? this.yws + this.rz : this.yws - this.rz;
                    this.ij = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i2) {
                    this.ggo = true;
                }
                if (this.zn && kg(x2)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            fxn(motionEvent);
        }
        if (this.wc == null) {
            this.wc = VelocityTracker.obtain();
        }
        this.wc.addMovement(motionEvent);
        return this.zn;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.tw.gff.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        C0142gff c0142gff;
        C0142gff c0142gff2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.ci = Math.min(measuredWidth / 10, this.ax);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (c0142gff2 = (C0142gff) childAt.getLayoutParams()) != null && c0142gff2.fxn) {
                int i6 = c0142gff2.kg;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                boolean z2 = i8 == 48 || i8 == 80;
                if (i7 != 3 && i7 != 5) {
                    z = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) c0142gff2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) c0142gff2).height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.iwp = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.jz = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.bx = true;
        gff();
        this.bx = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c0142gff = (C0142gff) childAt2.getLayoutParams()) == null || !c0142gff.fxn)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c0142gff.gff), 1073741824), this.jz);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        kg kgVarFxn;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (kgVarFxn = fxn(childAt)) != null && kgVarFxn.kg == this.hm && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof sg)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        sg sgVar = (sg) parcelable;
        super.onRestoreInstanceState(sgVar.fxn());
        if (this.gff != null) {
            fxn(sgVar.kg, false, true);
            return;
        }
        this.hie = sgVar.kg;
        this.dgx = sgVar.gff;
        this.mvp = sgVar.hm;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        sg sgVar = new sg(super.onSaveInstanceState());
        sgVar.kg = this.hm;
        com.bytedance.adsdk.ugeno.tw.kg kgVar = this.gff;
        if (kgVar != null) {
            sgVar.gff = kgVar.kg();
        }
        return sgVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.xdg;
            fxn(i, i3, i5, i5);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        com.bytedance.adsdk.ugeno.tw.kg kgVar;
        int iFindPointerIndex;
        if (this.deg) {
            return true;
        }
        boolean zTw = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (kgVar = this.gff) == null || kgVar.fxn() == 0) {
            return false;
        }
        if (this.wc == null) {
            this.wc = VelocityTracker.obtain();
        }
        this.wc.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.rlu.abortAnimation();
            this.ke = false;
            gff();
            float x = motionEvent.getX();
            this.yws = x;
            this.ils = x;
            float y = motionEvent.getY();
            this.swx = y;
            this.ij = y;
            this.qhf = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (actionIndex != -1) {
                            this.ils = motionEvent.getX(actionIndex);
                            this.qhf = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (action == 6) {
                        fxn(motionEvent);
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.qhf);
                        if (iFindPointerIndex2 != -1) {
                            this.ils = motionEvent.getX(iFindPointerIndex2);
                        }
                    }
                } else if (this.zn) {
                    fxn(this.hm, true, 0, false);
                    zTw = tw();
                }
            } else if (!this.zn) {
                int iFindPointerIndex3 = motionEvent.findPointerIndex(this.qhf);
                if (iFindPointerIndex3 == -1) {
                    zTw = tw();
                } else {
                    float x2 = motionEvent.getX(iFindPointerIndex3);
                    float fAbs = Math.abs(x2 - this.ils);
                    float y2 = motionEvent.getY(iFindPointerIndex3);
                    float fAbs2 = Math.abs(y2 - this.ij);
                    if (fAbs > this.rz && fAbs > fAbs2) {
                        this.zn = true;
                        gff(true);
                        float f = this.yws;
                        this.ils = x2 - f > 0.0f ? f + this.rz : f - this.rz;
                        this.ij = y2;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.zn) {
                        zTw = kg(motionEvent.getX(iFindPointerIndex));
                    }
                }
            } else if (this.zn && (iFindPointerIndex = motionEvent.findPointerIndex(this.qhf)) != -1) {
                zTw = kg(motionEvent.getX(iFindPointerIndex));
            }
        } else if (this.zn) {
            VelocityTracker velocityTracker = this.wc;
            velocityTracker.computeCurrentVelocity(1000, this.ei);
            int xVelocity = (int) velocityTracker.getXVelocity(this.qhf);
            this.ke = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            kg kgVarJq = jq();
            float f2 = clientWidth;
            int i = kgVarJq.kg;
            float f3 = ((scrollX / f2) - kgVarJq.rb) / (kgVarJq.hm + (this.xdg / f2));
            int iFindPointerIndex4 = motionEvent.findPointerIndex(this.qhf);
            if (iFindPointerIndex4 != -1) {
                fxn(fxn(i, f3, xVelocity, (int) (motionEvent.getX(iFindPointerIndex4) - this.yws)), true, true, xVelocity);
                zTw = tw();
            }
        }
        if (zTw) {
            postInvalidateOnAnimation();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.bx) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(com.bytedance.adsdk.ugeno.tw.kg kgVar) throws Resources.NotFoundException {
        com.bytedance.adsdk.ugeno.tw.kg kgVar2 = this.gff;
        if (kgVar2 != null) {
            kgVar2.fxn((DataSetObserver) null);
            for (int i = 0; i < this.f19940sg.size(); i++) {
                kg kgVar3 = this.f19940sg.get(i);
                this.gff.fxn((ViewGroup) this, kgVar3.kg, kgVar3.fxn);
            }
            this.f19940sg.clear();
            bh();
            this.hm = 0;
            scrollTo(0, 0);
        }
        this.gff = kgVar;
        this.fxn = 0;
        if (kgVar != null) {
            if (this.ckl == null) {
                this.ckl = new bh();
            }
            this.gff.fxn((DataSetObserver) this.ckl);
            this.ke = false;
            boolean z = this.xtn;
            this.xtn = true;
            this.fxn = this.gff.fxn();
            int i2 = this.hie;
            if (i2 >= 0) {
                fxn(i2, false, true);
                this.hie = -1;
                this.dgx = null;
                this.mvp = null;
            } else if (z) {
                requestLayout();
            } else {
                gff();
            }
        }
        List<Object> list = this.hb;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.hb.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.hb.get(i3);
        }
    }

    public void setCurrentItem(int i) throws Resources.NotFoundException {
        this.ke = false;
        fxn(i, !this.xtn, false);
    }

    public void setOffscreenPageLimit(int i) throws Resources.NotFoundException {
        if (i <= 0) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.mve) {
            this.mve = i;
            gff();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(hm hmVar) {
        this.ln = hmVar;
    }

    public void setPageMargin(int i) {
        int i2 = this.xdg;
        this.xdg = i;
        int width = getWidth();
        fxn(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.rmu = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.rns == i) {
            return;
        }
        this.rns = i;
        if (this.zz != null) {
            kg(i != 0);
        }
        bh(i);
    }

    public void setScroller(Scroller scroller) {
        this.rlu = scroller;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.rmu;
    }

    /* renamed from: com.bytedance.adsdk.ugeno.tw.gff$gff, reason: collision with other inner class name */
    public static class C0142gff extends ViewGroup.LayoutParams {
        int bh;
        public boolean fxn;
        float gff;
        boolean hm;
        public int kg;
        int rb;

        public C0142gff() {
            super(-1, -1);
            this.gff = 0.0f;
        }

        public C0142gff(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.gff = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, gff.kg);
            this.kg = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private static boolean gff(View view) {
        return view.getClass().getAnnotation(fxn.class) != null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0142gff(getContext(), attributeSet);
    }

    public void kg() throws Resources.NotFoundException {
        int iFxn = this.gff.fxn();
        this.fxn = iFxn;
        boolean z = this.f19940sg.size() < (this.mve * 2) + 1 && this.f19940sg.size() < iFxn;
        int iMax = this.hm;
        int i = 0;
        while (i < this.f19940sg.size()) {
            kg kgVar = this.f19940sg.get(i);
            int iFxn2 = this.gff.fxn(kgVar.fxn);
            if (iFxn2 != -1) {
                if (iFxn2 == -2) {
                    this.f19940sg.remove(i);
                    i--;
                    this.gff.fxn((ViewGroup) this, kgVar.kg, kgVar.fxn);
                    int i2 = this.hm;
                    if (i2 == kgVar.kg) {
                        iMax = Math.max(0, Math.min(i2, iFxn - 1));
                    }
                } else {
                    int i3 = kgVar.kg;
                    if (i3 != iFxn2) {
                        if (i3 == this.hm) {
                            iMax = iFxn2;
                        }
                        kgVar.kg = iFxn2;
                    }
                }
                z = true;
            }
            i++;
        }
        Collections.sort(this.f19940sg, rb);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C0142gff c0142gff = (C0142gff) getChildAt(i4).getLayoutParams();
                if (!c0142gff.fxn) {
                    c0142gff.gff = 0.0f;
                }
            }
            fxn(iMax, false, true);
            requestLayout();
        }
    }

    private void gff(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    private void bh(int i) {
        hm hmVar = this.ln;
        if (hmVar != null) {
            hmVar.mvp(i);
        }
        List<hm> list = this.fe;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                hm hmVar2 = this.fe.get(i2);
                if (hmVar2 != null) {
                    hmVar2.mvp(i);
                }
            }
        }
        hm hmVar3 = this.kwn;
        if (hmVar3 != null) {
            hmVar3.mvp(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean gff(int r5) throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            android.view.View r0 = r4.findFocus()
            r1 = 0
            if (r0 != r4) goto L9
        L7:
            r0 = r1
            goto L60
        L9:
            if (r0 == 0) goto L60
            android.view.ViewParent r2 = r0.getParent()
        Lf:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1b
            if (r2 != r4) goto L16
            goto L60
        L16:
            android.view.ViewParent r2 = r2.getParent()
            goto Lf
        L1b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
        L2f:
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L48
            java.lang.String r3 = " => "
            r2.append(r3)
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
            goto L2f
        L48:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.<init>(r3)
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ViewPager"
            android.util.Log.e(r2, r0)
            goto L7
        L60:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r4, r0, r5)
            r2 = 66
            r3 = 17
            if (r1 == 0) goto Lab
            if (r1 == r0) goto Lab
            if (r5 != r3) goto L90
            android.graphics.Rect r2 = r4.jq
            android.graphics.Rect r2 = r4.fxn(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.jq
            android.graphics.Rect r3 = r4.fxn(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto L8b
            if (r2 < r3) goto L8b
            boolean r0 = r4.hm()
            goto Lc2
        L8b:
            boolean r0 = r1.requestFocus()
            goto Lc2
        L90:
            if (r5 != r2) goto Lb7
            android.graphics.Rect r2 = r4.jq
            android.graphics.Rect r2 = r4.fxn(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.jq
            android.graphics.Rect r3 = r4.fxn(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto La6
            if (r2 <= r3) goto Lb9
        La6:
            boolean r0 = r1.requestFocus()
            goto Lc2
        Lab:
            if (r5 == r3) goto Lbe
            r0 = 1
            if (r5 != r0) goto Lb1
            goto Lbe
        Lb1:
            if (r5 == r2) goto Lb9
            r0 = 2
            if (r5 != r0) goto Lb7
            goto Lb9
        Lb7:
            r0 = 0
            goto Lc2
        Lb9:
            boolean r0 = r4.rb()
            goto Lc2
        Lbe:
            boolean r0 = r4.hm()
        Lc2:
            if (r0 == 0) goto Lcb
            int r5 = android.view.SoundEffectConstants.getContantForFocusDirection(r5)
            r4.playSoundEffect(r5)
        Lcb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.tw.gff.gff(int):boolean");
    }

    public boolean rb() throws Resources.NotFoundException {
        com.bytedance.adsdk.ugeno.tw.kg kgVar = this.gff;
        if (kgVar == null || this.hm >= kgVar.fxn() - 1) {
            return false;
        }
        fxn(this.hm + 1, true);
        return true;
    }

    public void fxn(int i, boolean z) throws Resources.NotFoundException {
        this.ke = false;
        fxn(i, z, false);
    }

    public boolean hm() throws Resources.NotFoundException {
        int i = this.hm;
        if (i <= 0) {
            return false;
        }
        fxn(i - 1, true);
        return true;
    }

    public void fxn(int i, boolean z, boolean z2) throws Resources.NotFoundException {
        fxn(i, z, z2, 0);
    }

    public void fxn(int i, boolean z, boolean z2, int i2) throws Resources.NotFoundException {
        com.bytedance.adsdk.ugeno.tw.kg kgVar = this.gff;
        if (kgVar != null && kgVar.fxn() > 0) {
            if (!z2 && this.hm == i && this.f19940sg.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.gff.fxn()) {
                i = this.gff.fxn() - 1;
            }
            int i3 = this.mve;
            int i4 = this.hm;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f19940sg.size(); i5++) {
                    this.f19940sg.get(i5).gff = true;
                }
            }
            boolean z3 = this.hm != i;
            if (this.xtn) {
                this.hm = i;
                if (z3) {
                    rb(i);
                }
                requestLayout();
                return;
            }
            fxn(i);
            fxn(i, z, i2, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public kg kg(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return fxn(view);
            }
        }
    }

    public kg kg(int i) {
        for (int i2 = 0; i2 < this.f19940sg.size(); i2++) {
            kg kgVar = this.f19940sg.get(i2);
            if (kgVar.kg == i) {
                return kgVar;
            }
        }
        return null;
    }

    private void kg(int i, float f, int i2) {
        hm hmVar = this.ln;
        if (hmVar != null) {
            hmVar.fxn(i, f, i2);
        }
        List<hm> list = this.fe;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                hm hmVar2 = this.fe.get(i3);
                if (hmVar2 != null) {
                    hmVar2.fxn(i, f, i2);
                }
            }
        }
        hm hmVar3 = this.kwn;
        if (hmVar3 != null) {
            hmVar3.fxn(i, f, i2);
        }
    }

    private void fxn(int i, boolean z, int i2, boolean z2) throws Resources.NotFoundException {
        kg kgVarKg = kg(i);
        int clientWidth = kgVarKg != null ? (int) (getClientWidth() * Math.max(this.dx, Math.min(kgVarKg.rb, this.ums))) : 0;
        if (z) {
            fxn(clientWidth, 0, i2);
            if (z2) {
                rb(i);
                return;
            }
            return;
        }
        if (z2) {
            rb(i);
        }
        fxn(false);
        scrollTo(clientWidth, 0);
        hm(clientWidth);
    }

    private void kg(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.uws : 0, null);
        }
    }

    private boolean kg(float f) {
        boolean z;
        boolean z2;
        float f2 = this.ils - f;
        this.ils = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.dx * clientWidth;
        float f4 = this.ums * clientWidth;
        boolean z3 = false;
        kg kgVar = this.f19940sg.get(0);
        ArrayList<kg> arrayList = this.f19940sg;
        kg kgVar2 = arrayList.get(arrayList.size() - 1);
        if (kgVar.kg != 0) {
            f3 = kgVar.rb * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (kgVar2.kg != this.gff.fxn() - 1) {
            f4 = kgVar2.rb * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.np.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.pjf.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.ils += scrollX - i;
        scrollTo(i, getScrollY());
        hm(i);
        return z3;
    }

    public void fxn(hm hmVar) {
        if (this.fe == null) {
            this.fe = new ArrayList();
        }
        this.fe.add(hmVar);
    }

    public void fxn(boolean z, rb rbVar) throws Resources.NotFoundException {
        fxn(z, rbVar, 2);
    }

    public void fxn(boolean z, rb rbVar, int i) throws Resources.NotFoundException {
        boolean z2 = rbVar != null;
        boolean z3 = z2 != (this.zz != null);
        this.zz = rbVar;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            this.qn = z ? 2 : 1;
            this.uws = i;
        } else {
            this.qn = 0;
        }
        if (z3) {
            gff();
        }
    }

    public float fxn(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    public void fxn(int i, int i2, int i3) throws Resources.NotFoundException {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.rlu;
        if (scroller != null && !scroller.isFinished()) {
            scrollX = this.zu ? this.rlu.getCurrX() : this.rlu.getStartX();
            this.rlu.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            fxn(false);
            gff();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float fFxn = f2 + (fxn(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int iAbs2 = Math.abs(i3);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fFxn / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i5) / ((f * this.gff.fxn(this.hm)) + this.xdg)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.zu = false;
        this.rlu.startScroll(i4, scrollY, i5, i6, iMin);
        postInvalidateOnAnimation();
    }

    public kg fxn(int i, int i2) {
        kg kgVar = new kg();
        kgVar.kg = i;
        kgVar.fxn = this.gff.fxn((ViewGroup) this, i);
        kgVar.hm = this.gff.fxn(i);
        if (i2 >= 0 && i2 < this.f19940sg.size()) {
            this.f19940sg.add(i2, kgVar);
            return kgVar;
        }
        this.f19940sg.add(kgVar);
        return kgVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c6 A[PHI: r7 r10 r15
  0x00c6: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:63:0x00ea, B:60:0x00d4, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]
  0x00c6: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:63:0x00ea, B:60:0x00d4, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]
  0x00c6: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:63:0x00ea, B:60:0x00d4, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 591
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.tw.gff.fxn(int):void");
    }

    private void fxn(kg kgVar, int i, kg kgVar2) {
        int i2;
        int i3;
        kg kgVar3;
        kg kgVar4;
        int iFxn = this.gff.fxn();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.xdg / clientWidth : 0.0f;
        if (kgVar2 != null) {
            int i4 = kgVar2.kg;
            int i5 = kgVar.kg;
            if (i4 < i5) {
                float fFxn = kgVar2.rb + kgVar2.hm + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= kgVar.kg && i7 < this.f19940sg.size()) {
                    kg kgVar5 = this.f19940sg.get(i7);
                    while (true) {
                        kgVar4 = kgVar5;
                        if (i6 <= kgVar4.kg || i7 >= this.f19940sg.size() - 1) {
                            break;
                        }
                        i7++;
                        kgVar5 = this.f19940sg.get(i7);
                    }
                    while (i6 < kgVar4.kg) {
                        fFxn += this.gff.fxn(i6) + f;
                        i6++;
                    }
                    kgVar4.rb = fFxn;
                    fFxn += kgVar4.hm + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.f19940sg.size() - 1;
                float fFxn2 = kgVar2.rb;
                while (true) {
                    i4--;
                    if (i4 < kgVar.kg || size < 0) {
                        break;
                    }
                    kg kgVar6 = this.f19940sg.get(size);
                    while (true) {
                        kgVar3 = kgVar6;
                        if (i4 >= kgVar3.kg || size <= 0) {
                            break;
                        }
                        size--;
                        kgVar6 = this.f19940sg.get(size);
                    }
                    while (i4 > kgVar3.kg) {
                        fFxn2 -= this.gff.fxn(i4) + f;
                        i4--;
                    }
                    fFxn2 -= kgVar3.hm + f;
                    kgVar3.rb = fFxn2;
                }
            }
        }
        int size2 = this.f19940sg.size();
        float fFxn3 = kgVar.rb;
        int i8 = kgVar.kg;
        int i9 = i8 - 1;
        this.dx = i8 == 0 ? fFxn3 : -3.4028235E38f;
        int i10 = iFxn - 1;
        this.ums = i8 == i10 ? (kgVar.hm + fFxn3) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            kg kgVar7 = this.f19940sg.get(i11);
            while (true) {
                i3 = kgVar7.kg;
                if (i9 <= i3) {
                    break;
                }
                fFxn3 -= this.gff.fxn(i9) + f;
                i9--;
            }
            fFxn3 -= kgVar7.hm + f;
            kgVar7.rb = fFxn3;
            if (i3 == 0) {
                this.dx = fFxn3;
            }
            i11--;
            i9--;
        }
        float fFxn4 = kgVar.rb + kgVar.hm + f;
        int i12 = kgVar.kg + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            kg kgVar8 = this.f19940sg.get(i13);
            while (true) {
                i2 = kgVar8.kg;
                if (i12 >= i2) {
                    break;
                }
                fFxn4 += this.gff.fxn(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.ums = (kgVar8.hm + fFxn4) - 1.0f;
            }
            kgVar8.rb = fFxn4;
            fFxn4 += kgVar8.hm + f;
            i13++;
            i12++;
        }
        this.fsb = false;
    }

    public kg fxn(View view) {
        for (int i = 0; i < this.f19940sg.size(); i++) {
            kg kgVar = this.f19940sg.get(i);
            if (this.gff.fxn(view, kgVar.fxn)) {
                return kgVar;
            }
        }
        return null;
    }

    private void fxn(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.f19940sg.isEmpty()) {
            if (!this.rlu.isFinished()) {
                this.rlu.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        kg kgVarKg = kg(this.hm);
        int iMin = (int) ((kgVarKg != null ? Math.min(kgVarKg.rb, this.ums) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            fxn(false);
            scrollTo(iMin, getScrollY());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.fqt
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6b
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L1b:
            if (r7 >= r6) goto L6b
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            com.bytedance.adsdk.ugeno.tw.gff$gff r9 = (com.bytedance.adsdk.ugeno.tw.gff.C0142gff) r9
            boolean r10 = r9.fxn
            if (r10 == 0) goto L68
            int r9 = r9.kg
            r9 = r9 & 7
            if (r9 == r2) goto L4f
            r10 = 3
            if (r9 == r10) goto L49
            r10 = 5
            if (r9 == r10) goto L39
            r9 = r3
            goto L5c
        L39:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
        L45:
            r11 = r9
            r9 = r3
            r3 = r11
            goto L5c
        L49:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5c
        L4f:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
            goto L45
        L5c:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L67
            r8.offsetLeftAndRight(r3)
        L67:
            r3 = r9
        L68:
            int r7 = r7 + 1
            goto L1b
        L6b:
            r12.kg(r13, r14, r15)
            com.bytedance.adsdk.ugeno.tw.gff$rb r13 = r12.zz
            if (r13 == 0) goto L9e
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L7a:
            if (r1 >= r14) goto L9e
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            com.bytedance.adsdk.ugeno.tw.gff$gff r0 = (com.bytedance.adsdk.ugeno.tw.gff.C0142gff) r0
            boolean r0 = r0.fxn
            if (r0 != 0) goto L9b
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            com.bytedance.adsdk.ugeno.tw.gff$rb r3 = r12.zz
            r3.fxn(r15, r0)
        L9b:
            int r1 = r1 + 1
            goto L7a
        L9e:
            r12.kwc = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.tw.gff.fxn(int, float, int):void");
    }

    private void fxn(boolean z) {
        boolean z2 = this.rns == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.rlu.isFinished()) {
                this.rlu.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.rlu.getCurrX();
                int currY = this.rlu.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        hm(currX);
                    }
                }
            }
        }
        this.ke = false;
        for (int i = 0; i < this.f19940sg.size(); i++) {
            kg kgVar = this.f19940sg.get(i);
            if (kgVar.gff) {
                kgVar.gff = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                postOnAnimation(this.afz);
            } else {
                this.afz.run();
            }
        }
    }

    private boolean fxn(float f, float f2) {
        if (f >= this.ci || f2 <= 0.0f) {
            return f > ((float) (getWidth() - this.ci)) && f2 < 0.0f;
        }
        return true;
    }

    private int fxn(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.kee || Math.abs(i2) <= this.zk) {
            i += (int) (f + (i >= this.hm ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f19940sg.size() <= 0) {
            return i;
        }
        return Math.max(this.f19940sg.get(0).kg, Math.min(i, this.f19940sg.get(r4.size() - 1).kg));
    }

    private void fxn(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.qhf) {
            int i = actionIndex == 0 ? 1 : 0;
            this.ils = motionEvent.getX(i);
            this.qhf = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.wc;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean fxn(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && fxn(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    public boolean fxn(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 21) {
            if (keyEvent.hasModifiers(2)) {
                return hm();
            }
            return gff(17);
        }
        if (keyCode == 22) {
            if (keyEvent.hasModifiers(2)) {
                return rb();
            }
            return gff(66);
        }
        if (keyCode != 61) {
            return false;
        }
        if (keyEvent.hasNoModifiers()) {
            return gff(2);
        }
        if (keyEvent.hasModifiers(1)) {
            return gff(1);
        }
        return false;
    }

    private Rect fxn(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }
}
