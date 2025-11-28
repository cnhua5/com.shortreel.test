package com.lxj.xpopup.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import p305oo0oo0.EnumC6602oOooOoOooO;

/* loaded from: classes6.dex */
public class PositionPopupContainer extends FrameLayout {
    private static final String TAG = "PositionPopupContainer";
    boolean canIntercept;
    ViewDragHelper.Callback cb;
    public View child;
    private ViewDragHelper dragHelper;
    public EnumC6602oOooOoOooO dragOrientation;
    public float dragRatio;
    public boolean enableDrag;
    private OnPositionDragListener positionDragListener;
    int touchSlop;
    private float touchX;
    private float touchY;

    public interface OnPositionDragListener {
        void onDismiss();
    }

    public PositionPopupContainer(@NonNull Context context) {
        this(context, null);
    }

    private void init() {
        this.dragHelper = ViewDragHelper.create(this, this.cb);
        this.touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.dragHelper.continueSettling(false)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052 A[Catch: Exception -> 0x0064, TryCatch #0 {Exception -> 0x0064, blocks: (B:7:0x000c, B:15:0x001b, B:19:0x0043, B:20:0x0052, B:21:0x0058), top: B:28:0x000c }] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            int r0 = r10.getPointerCount()
            r1 = 1
            if (r0 > r1) goto L69
            boolean r0 = r9.enableDrag
            if (r0 != 0) goto Lc
            goto L69
        Lc:
            int r0 = r10.getAction()     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto L58
            if (r0 == r1) goto L52
            r2 = 2
            if (r0 == r2) goto L1b
            r1 = 3
            if (r0 == r1) goto L52
            goto L64
        L1b:
            float r0 = r10.getX()     // Catch: java.lang.Exception -> L64
            float r2 = r9.touchX     // Catch: java.lang.Exception -> L64
            float r0 = r0 - r2
            float r2 = r10.getY()     // Catch: java.lang.Exception -> L64
            float r3 = r9.touchY     // Catch: java.lang.Exception -> L64
            float r2 = r2 - r3
            double r3 = (double) r0     // Catch: java.lang.Exception -> L64
            r5 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r3 = java.lang.Math.pow(r3, r5)     // Catch: java.lang.Exception -> L64
            double r7 = (double) r2     // Catch: java.lang.Exception -> L64
            double r5 = java.lang.Math.pow(r7, r5)     // Catch: java.lang.Exception -> L64
            double r3 = r3 + r5
            double r2 = java.lang.Math.sqrt(r3)     // Catch: java.lang.Exception -> L64
            int r0 = r9.touchSlop     // Catch: java.lang.Exception -> L64
            double r4 = (double) r0     // Catch: java.lang.Exception -> L64
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L42
            goto L43
        L42:
            r1 = 0
        L43:
            r9.canIntercept = r1     // Catch: java.lang.Exception -> L64
            float r0 = r10.getX()     // Catch: java.lang.Exception -> L64
            r9.touchX = r0     // Catch: java.lang.Exception -> L64
            float r0 = r10.getY()     // Catch: java.lang.Exception -> L64
            r9.touchY = r0     // Catch: java.lang.Exception -> L64
            goto L64
        L52:
            r0 = 0
            r9.touchX = r0     // Catch: java.lang.Exception -> L64
            r9.touchY = r0     // Catch: java.lang.Exception -> L64
            goto L64
        L58:
            float r0 = r10.getX()     // Catch: java.lang.Exception -> L64
            r9.touchX = r0     // Catch: java.lang.Exception -> L64
            float r0 = r10.getY()     // Catch: java.lang.Exception -> L64
            r9.touchY = r0     // Catch: java.lang.Exception -> L64
        L64:
            boolean r10 = super.dispatchTouchEvent(r10)
            return r10
        L69:
            boolean r10 = super.dispatchTouchEvent(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.PositionPopupContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.enableDrag) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.dragHelper.shouldInterceptTouchEvent(motionEvent);
        return this.dragHelper.shouldInterceptTouchEvent(motionEvent) || this.canIntercept;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.child = getChildAt(0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1 || !this.enableDrag) {
            return false;
        }
        try {
            this.dragHelper.processTouchEvent(motionEvent);
        } catch (Exception unused) {
        }
        return true;
    }

    public void setOnPositionDragChangeListener(OnPositionDragListener onPositionDragListener) {
        this.positionDragListener = onPositionDragListener;
    }

    public PositionPopupContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PositionPopupContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.dragRatio = 0.2f;
        this.enableDrag = false;
        this.dragOrientation = EnumC6602oOooOoOooO.DragToUp;
        this.canIntercept = false;
        this.cb = new ViewDragHelper.Callback() { // from class: com.lxj.xpopup.widget.PositionPopupContainer.1
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionHorizontal(@NonNull View view, int i2, int i3) {
                EnumC6602oOooOoOooO enumC6602oOooOoOooO = PositionPopupContainer.this.dragOrientation;
                if (enumC6602oOooOoOooO == EnumC6602oOooOoOooO.DragToLeft) {
                    if (i3 >= 0) {
                        return 0;
                    }
                } else if (enumC6602oOooOoOooO != EnumC6602oOooOoOooO.DragToRight || i3 <= 0) {
                    return 0;
                }
                return i2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionVertical(@NonNull View view, int i2, int i3) {
                EnumC6602oOooOoOooO enumC6602oOooOoOooO = PositionPopupContainer.this.dragOrientation;
                if (enumC6602oOooOoOooO == EnumC6602oOooOoOooO.DragToUp) {
                    if (i3 >= 0) {
                        return 0;
                    }
                } else if (enumC6602oOooOoOooO != EnumC6602oOooOoOooO.DragToBottom || i3 <= 0) {
                    return 0;
                }
                return i2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int getViewHorizontalDragRange(@NonNull View view) {
                EnumC6602oOooOoOooO enumC6602oOooOoOooO = PositionPopupContainer.this.dragOrientation;
                return (enumC6602oOooOoOooO == EnumC6602oOooOoOooO.DragToLeft || enumC6602oOooOoOooO == EnumC6602oOooOoOooO.DragToRight) ? 1 : 0;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int getViewVerticalDragRange(@NonNull View view) {
                EnumC6602oOooOoOooO enumC6602oOooOoOooO = PositionPopupContainer.this.dragOrientation;
                return (enumC6602oOooOoOooO == EnumC6602oOooOoOooO.DragToUp || enumC6602oOooOoOooO == EnumC6602oOooOoOooO.DragToBottom) ? 1 : 0;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public void onViewPositionChanged(@NonNull View view, int i2, int i3, int i4, int i5) {
                super.onViewPositionChanged(view, i2, i3, i4, i5);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public void onViewReleased(@NonNull View view, float f, float f2) {
                super.onViewReleased(view, f, f2);
                float measuredWidth = view.getMeasuredWidth() * PositionPopupContainer.this.dragRatio;
                float measuredHeight = view.getMeasuredHeight();
                PositionPopupContainer positionPopupContainer = PositionPopupContainer.this;
                float f3 = measuredHeight * positionPopupContainer.dragRatio;
                if ((positionPopupContainer.dragOrientation == EnumC6602oOooOoOooO.DragToLeft && view.getLeft() < (-measuredWidth)) || ((PositionPopupContainer.this.dragOrientation == EnumC6602oOooOoOooO.DragToRight && view.getRight() > view.getMeasuredWidth() + measuredWidth) || ((PositionPopupContainer.this.dragOrientation == EnumC6602oOooOoOooO.DragToUp && view.getTop() < (-f3)) || (PositionPopupContainer.this.dragOrientation == EnumC6602oOooOoOooO.DragToBottom && view.getBottom() > view.getMeasuredHeight() + f3)))) {
                    PositionPopupContainer.this.positionDragListener.onDismiss();
                } else {
                    PositionPopupContainer.this.dragHelper.smoothSlideViewTo(view, 0, 0);
                    ViewCompat.postInvalidateOnAnimation(PositionPopupContainer.this);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public boolean tryCaptureView(@NonNull View view, int i2) {
                PositionPopupContainer positionPopupContainer = PositionPopupContainer.this;
                return view == positionPopupContainer.child && positionPopupContainer.enableDrag;
            }
        };
        init();
    }
}
