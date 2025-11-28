package com.thinkup.basead.exoplayer.mn;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* loaded from: classes7.dex */
public final class omo {
    private static final int n = -1;
    private static final int o0 = 0;
    private static final int om = 5;
    private static final int oo = 1;
    private int mn;
    private int n0;
    private int no;
    private final int on;
    private static final Comparator<o> o = new Comparator<o>() { // from class: com.thinkup.basead.exoplayer.mn.omo.1
        private static int o(o oVar, o oVar2) {
            return oVar.o - oVar2.o;
        }

        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(o oVar, o oVar2) {
            return oVar.o - oVar2.o;
        }
    };
    private static final Comparator<o> m = new Comparator<o>() { // from class: com.thinkup.basead.exoplayer.mn.omo.2
        private static int o(o oVar, o oVar2) {
            float f = oVar.n;
            float f2 = oVar2.n;
            if (f < f2) {
                return -1;
            }
            return f2 < f ? 1 : 0;
        }

        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(o oVar, o oVar2) {
            float f = oVar.n;
            float f2 = oVar2.n;
            if (f < f2) {
                return -1;
            }
            return f2 < f ? 1 : 0;
        }
    };
    private final o[] mo = new o[5];
    private final ArrayList<o> m0 = new ArrayList<>();
    private int mm = -1;

    public static class o {
        public int m;
        public float n;
        public int o;

        private o() {
        }

        public /* synthetic */ o(byte b) {
            this();
        }
    }

    public omo(int i) {
        this.on = i;
    }

    private void m() {
        if (this.mm != 1) {
            Collections.sort(this.m0, o);
            this.mm = 1;
        }
    }

    private void n() {
        if (this.mm != 0) {
            Collections.sort(this.m0, m);
            this.mm = 0;
        }
    }

    public final void o(int i, float f) {
        o oVar;
        if (this.mm != 1) {
            Collections.sort(this.m0, o);
            this.mm = 1;
        }
        int i2 = this.no;
        byte b = 0;
        if (i2 > 0) {
            o[] oVarArr = this.mo;
            int i3 = i2 - 1;
            this.no = i3;
            oVar = oVarArr[i3];
        } else {
            oVar = new o(b);
        }
        int i4 = this.mn;
        this.mn = i4 + 1;
        oVar.o = i4;
        oVar.m = i;
        oVar.n = f;
        this.m0.add(oVar);
        this.n0 += i;
        while (true) {
            int i5 = this.n0;
            int i6 = this.on;
            if (i5 <= i6) {
                return;
            }
            int i7 = i5 - i6;
            o oVar2 = this.m0.get(0);
            int i8 = oVar2.m;
            if (i8 <= i7) {
                this.n0 -= i8;
                this.m0.remove(0);
                int i9 = this.no;
                if (i9 < 5) {
                    o[] oVarArr2 = this.mo;
                    this.no = i9 + 1;
                    oVarArr2[i9] = oVar2;
                }
            } else {
                oVar2.m = i8 - i7;
                this.n0 -= i7;
            }
        }
    }

    public final float o() {
        if (this.mm != 0) {
            Collections.sort(this.m0, m);
            this.mm = 0;
        }
        float f = this.n0 * 0.5f;
        int i = 0;
        for (int i2 = 0; i2 < this.m0.size(); i2++) {
            o oVar = this.m0.get(i2);
            i += oVar.m;
            if (i >= f) {
                return oVar.n;
            }
        }
        if (this.m0.isEmpty()) {
            return Float.NaN;
        }
        return this.m0.get(r0.size() - 1).n;
    }
}
