package com.thinkup.basead.mixad.om;

import android.view.MotionEvent;
import android.view.View;
import java.util.List;

/* loaded from: classes7.dex */
public class m {
    public static int m = 1;
    public static int n = 2;
    public static int o = 0;
    public static int o0 = 3;
    public static int om = 5;
    private static final String on = "m";
    public static int oo = 4;
    private List<View> m0;
    private View mm;
    private View mn;
    private View mo;
    private float n0;
    private float nm;
    private float nn;
    private float no;
    private int o00;

    public static class o {
        private View m;
        private View n;
        private List<View> o;
        private View o0;

        public final o m(View view) {
            this.n = view;
            return this;
        }

        public final o n(View view) {
            this.o0 = view;
            return this;
        }

        public final o o(List<View> list) {
            this.o = list;
            return this;
        }

        public final o o(View view) {
            this.m = view;
            return this;
        }

        public final m o() {
            m mVar = new m((byte) 0);
            mVar.m0 = this.o;
            mVar.mo = this.m;
            mVar.mm = this.n;
            mVar.mn = this.o0;
            return mVar;
        }
    }

    public /* synthetic */ m(byte b) {
        this();
    }

    private m() {
        this.o00 = o;
    }

    public final void o(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.o00 = om;
            this.no = (int) motionEvent.getRawX();
            this.nn = (int) motionEvent.getRawY();
            this.n0 = (int) motionEvent.getX();
            this.nm = (int) motionEvent.getY();
            return;
        }
        if (action == 1 || action == 3) {
            try {
                float f = this.no;
                float f2 = this.nn;
                if (o(f, f2, this.mo)) {
                    this.o00 = n;
                    return;
                }
                if (o(f, f2, this.mm)) {
                    this.o00 = o0;
                    return;
                }
                if (o(f, f2, this.mn)) {
                    this.o00 = oo;
                    return;
                }
                List<View> list = this.m0;
                if (list == null || list.size() <= 0) {
                    return;
                }
                for (int i = 0; i < this.m0.size(); i++) {
                    if (o(f, f2, this.m0.get(i))) {
                        this.o00 = m;
                        return;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void o(float f, float f2) {
        if (o(f, f2, this.mo)) {
            this.o00 = n;
            return;
        }
        if (o(f, f2, this.mm)) {
            this.o00 = o0;
            return;
        }
        if (o(f, f2, this.mn)) {
            this.o00 = oo;
            return;
        }
        List<View> list = this.m0;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i = 0; i < this.m0.size(); i++) {
            if (o(f, f2, this.m0.get(i))) {
                this.o00 = m;
                return;
            }
        }
    }

    public final int o() {
        return this.o00;
    }

    private static boolean o(float f, float f2, View view) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float f3 = iArr[0];
        float f4 = iArr[1];
        return f >= f3 && f <= ((float) view.getWidth()) + f3 && f2 >= f4 && f2 <= ((float) view.getHeight()) + f4;
    }
}
