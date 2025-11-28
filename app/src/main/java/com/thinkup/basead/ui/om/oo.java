package com.thinkup.basead.ui.om;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;

/* loaded from: classes7.dex */
public final class oo {
    private static final int m = -1;
    private static final int n = 10;
    private static final String o = "TouchEventClickTrigger";
    private com.thinkup.basead.ui.o0.o m0;
    private boolean mo;
    private int om;
    private int oo;
    private int o0 = -1;
    private boolean on = false;

    public final oo o(boolean z) {
        this.mo = z;
        return this;
    }

    public final oo o(com.thinkup.basead.ui.o0.o oVar) {
        this.m0 = oVar;
        return this;
    }

    private void o(final View view) {
        if (this.mo) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.thinkup.basead.ui.om.oo.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    try {
                        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        View view2 = view;
                        while (view2.getParent() != null) {
                            Object parent = view2.getParent();
                            if (!(parent instanceof View)) {
                                break;
                            } else {
                                view2 = (View) parent;
                            }
                        }
                        View view3 = view;
                        if (view2 == view3) {
                            return;
                        }
                        final int[] iArr = new int[2];
                        view3.getLocationOnScreen(iArr);
                        final int width = view.getWidth();
                        final int height = view.getHeight();
                        final boolean[] zArr = {false};
                        view2.setOnTouchListener(new View.OnTouchListener() { // from class: com.thinkup.basead.ui.om.oo.1.1
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view4, MotionEvent motionEvent) {
                                int rawX = (int) motionEvent.getRawX();
                                int rawY = (int) motionEvent.getRawY();
                                int[] iArr2 = iArr;
                                int i = iArr2[0];
                                int i2 = iArr2[1];
                                int action = motionEvent.getAction();
                                if (action == 0) {
                                    zArr[0] = false;
                                } else if (action != 1) {
                                    if (action == 2 && rawX > i && rawX < i + width && rawY > i2 && rawY < i2 + height) {
                                        zArr[0] = true;
                                    }
                                } else if (zArr[0]) {
                                    oo.this.o(12);
                                }
                                return false;
                            }
                        });
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(int i) {
        com.thinkup.basead.ui.o0.o oVar = this.m0;
        if (oVar != null) {
            oVar.o(i, 13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean o(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getAction()
            r1 = 0
            if (r0 == 0) goto L60
            r2 = 1
            r3 = -1
            if (r0 == r2) goto L3e
            r4 = 2
            if (r0 == r4) goto L12
            r2 = 3
            if (r0 == r2) goto L3e
            goto L76
        L12:
            int r0 = r5.o0
            if (r0 == r3) goto L76
            int r0 = r6.findPointerIndex(r0)
            if (r0 != r3) goto L1d
            goto L76
        L1d:
            float r1 = r6.getY(r0)
            int r1 = (int) r1
            float r6 = r6.getX(r0)
            int r6 = (int) r6
            int r0 = r5.oo
            int r1 = r1 - r0
            int r0 = java.lang.Math.abs(r1)
            int r1 = r5.om
            int r6 = r6 - r1
            int r6 = java.lang.Math.abs(r6)
            r1 = 10
            if (r0 > r1) goto L3b
            if (r6 <= r1) goto L76
        L3b:
            r5.on = r2
            goto L76
        L3e:
            boolean r0 = r5.on
            if (r0 == 0) goto L47
            r0 = 13
            r5.o(r0)
        L47:
            int r0 = r5.o0
            int r0 = r6.findPointerIndex(r0)
            float r2 = r6.getX(r0)
            int r2 = (int) r2
            r5.om = r2
            float r6 = r6.getY(r0)
            int r6 = (int) r6
            r5.oo = r6
            r5.on = r1
            r5.o0 = r3
            goto L76
        L60:
            float r0 = r6.getY()
            int r0 = (int) r0
            r5.oo = r0
            float r0 = r6.getX()
            int r0 = (int) r0
            r5.om = r0
            int r6 = r6.getPointerId(r1)
            r5.o0 = r6
            r5.on = r1
        L76:
            boolean r6 = r5.on
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.om.oo.o(android.view.MotionEvent):boolean");
    }

    public final boolean o(View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.oo = (int) motionEvent.getY();
            this.om = (int) motionEvent.getX();
            this.o0 = motionEvent.getPointerId(0);
            this.on = false;
        } else if (action == 1) {
            if (this.on) {
                o(13);
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(this.o0);
            this.om = (int) motionEvent.getX(iFindPointerIndex2);
            this.oo = (int) motionEvent.getY(iFindPointerIndex2);
            this.on = false;
            this.o0 = -1;
        } else if (action == 2 && (iFindPointerIndex = motionEvent.findPointerIndex(this.o0)) != -1) {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int iAbs = Math.abs(x - this.om);
            if (Math.abs(y - this.oo) > 10 || iAbs > 10) {
                this.on = true;
                ViewParent parent = view.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
        }
        return true;
    }
}
