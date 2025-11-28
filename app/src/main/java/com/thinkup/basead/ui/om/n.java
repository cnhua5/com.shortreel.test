package com.thinkup.basead.ui.om;

import android.view.View;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.no;
import java.util.Random;

/* loaded from: classes7.dex */
public class n {
    public static final int mm = -999;
    int m;
    int m0;
    private long mn;
    public com.thinkup.basead.o0.o mo;
    int n;
    private long n0;
    private ooo no;
    int o;
    int o0;
    int om;
    int on;
    int oo;

    public n(ooo oooVar) {
        this.no = oooVar;
    }

    private com.thinkup.basead.o0.o n(View view) {
        n nVar = new n(this.no);
        nVar.m(view);
        return nVar.o(0);
    }

    public static int o(int i, int i2) {
        if (i == 4) {
            return 2;
        }
        switch (i) {
            case 11:
                return (i2 == 15 || i2 == 16 || i2 == 21 || i2 == 48 || i2 == 45 || i2 == 46) ? 1 : 0;
            case 12:
            case 13:
                return 1;
            default:
                return 0;
        }
    }

    public final void m(int i, int i2, int i3, int i4) {
        this.n = i;
        this.o0 = i2;
        this.on = i3;
        this.m0 = i4;
        this.n0 = System.currentTimeMillis();
    }

    public final void o(int i, int i2, int i3, int i4) {
        this.o = i;
        this.m = i2;
        this.oo = i3;
        this.om = i4;
        this.mn = System.currentTimeMillis();
        if (this.n == 0 && this.o0 == 0 && this.on == 0 && this.m0 == 0 && this.n0 == 0) {
            this.n = i;
            this.o0 = i2;
            this.on = i3;
            this.m0 = i4;
            this.n0 = System.currentTimeMillis() + new Random().nextInt(10) + 5;
        }
    }

    private void m(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i = 0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int width = view.getWidth();
        int height = view.getHeight();
        if (width == 0) {
            width = no.mm(o0n.m().on());
            i2 = 0;
        }
        if (height == 0) {
            height = no.mn(o0n.m().on());
        } else {
            i = i3;
        }
        int iM = m(width);
        int iM2 = m(height);
        int i4 = i2 + iM;
        int i5 = i + iM2;
        int iRandom = ((int) (Math.random() * 15.0d)) + i4;
        int iRandom2 = ((int) (Math.random() * 15.0d)) + i5;
        o(i4, i5, iM, iM2);
        m(iRandom, iRandom2, iRandom - i2, iRandom2 - i);
    }

    public final com.thinkup.basead.o0.o o() {
        return o(0);
    }

    private com.thinkup.basead.o0.o o(int i) {
        com.thinkup.basead.o0.o oVar = new com.thinkup.basead.o0.o();
        oVar.o = this.o;
        oVar.m = this.m;
        oVar.n = this.n;
        oVar.o0 = this.o0;
        oVar.oo = this.oo;
        oVar.om = this.om;
        oVar.on = this.on;
        oVar.m0 = this.m0;
        oVar.mn = this.mn;
        oVar.n0 = this.n0;
        oVar.nm = i;
        if (i == 2) {
            oVar.no = com.thinkup.core.express.n.o.o().n();
        }
        oVar.nn = this.mo;
        return oVar;
    }

    private static int m(int i) {
        Random random = new Random();
        if (i <= 0) {
            return 0;
        }
        double d = i;
        int i2 = (int) (0.1d * d);
        return random.nextInt((((int) (d * 0.9d)) - i2) + 1) + i2;
    }

    public final com.thinkup.basead.o0.o o(View view, int i, int i2) {
        ooo oooVar;
        int iO = o(i, i2);
        if (i == 4 && (oooVar = this.no) != null && oooVar.nno() == 1) {
            n nVar = new n(this.no);
            nVar.m(view);
            this.mo = nVar.o(0);
        }
        if (i == 5 || i == 6 || i == 7) {
            m(view);
            iO = 0;
        }
        return o(iO);
    }

    public final void o(View view) {
        m(view);
    }
}
