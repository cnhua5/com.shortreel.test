package com.thinkup.core.common.no.m;

import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class o0 {
    public static final o0 m;
    public static final o0 o;
    private final boolean m0;
    private final boolean mm;
    private final int mn;
    private final boolean mo;
    String n;
    private final int n0;
    private final boolean nm;
    private final boolean nn;
    private final boolean no;
    private final boolean o0;
    private final int om;
    private final int on;
    private final boolean oo;

    public static final class o {
        boolean m;
        boolean m0;
        boolean o;
        boolean om;
        boolean on;
        int n = -1;
        int o0 = -1;
        int oo = -1;

        private o m() {
            this.o = true;
            return this;
        }

        private o n() {
            this.m = true;
            return this;
        }

        private o o(int i, TimeUnit timeUnit) {
            if (i < 0) {
                throw new IllegalArgumentException("maxAge < 0: ".concat(String.valueOf(i)));
            }
            long seconds = timeUnit.toSeconds(i);
            this.n = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }

        private o o0() {
            this.om = true;
            return this;
        }

        private o om() {
            this.m0 = true;
            return this;
        }

        private o oo() {
            this.on = true;
            return this;
        }

        private o m(int i, TimeUnit timeUnit) {
            if (i < 0) {
                throw new IllegalArgumentException("minFresh < 0: ".concat(String.valueOf(i)));
            }
            long seconds = timeUnit.toSeconds(i);
            this.oo = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }

        private o o(TimeUnit timeUnit) {
            long seconds = timeUnit.toSeconds(2147483647L);
            this.o0 = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }

        public final o0 o() {
            return new o0(this);
        }
    }

    static {
        o oVar = new o();
        oVar.o = true;
        o = oVar.o();
        o oVar2 = new o();
        oVar2.om = true;
        long seconds = TimeUnit.SECONDS.toSeconds(2147483647L);
        oVar2.o0 = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
        m = oVar2.o();
    }

    private o0(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.o0 = z;
        this.oo = z2;
        this.om = i;
        this.on = i2;
        this.m0 = z3;
        this.mo = z4;
        this.mm = z5;
        this.mn = i3;
        this.n0 = i4;
        this.no = z6;
        this.nm = z7;
        this.nn = z8;
        this.n = str;
    }

    private int mm() {
        return this.on;
    }

    private boolean mn() {
        return this.nm;
    }

    private boolean n0() {
        return this.nn;
    }

    private String no() {
        StringBuilder sb = new StringBuilder();
        if (this.o0) {
            sb.append("no-cache, ");
        }
        if (this.oo) {
            sb.append("no-store, ");
        }
        if (this.om != -1) {
            sb.append("max-age=");
            sb.append(this.om);
            sb.append(", ");
        }
        if (this.on != -1) {
            sb.append("s-maxage=");
            sb.append(this.on);
            sb.append(", ");
        }
        if (this.m0) {
            sb.append("private, ");
        }
        if (this.mo) {
            sb.append("public, ");
        }
        if (this.mm) {
            sb.append("must-revalidate, ");
        }
        if (this.mn != -1) {
            sb.append("max-stale=");
            sb.append(this.mn);
            sb.append(", ");
        }
        if (this.n0 != -1) {
            sb.append("min-fresh=");
            sb.append(this.n0);
            sb.append(", ");
        }
        if (this.no) {
            sb.append("only-if-cached, ");
        }
        if (this.nm) {
            sb.append("no-transform, ");
        }
        if (this.nn) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    public final boolean m() {
        return this.oo;
    }

    public final int m0() {
        return this.n0;
    }

    public final boolean mo() {
        return this.no;
    }

    public final int n() {
        return this.om;
    }

    public final boolean o() {
        return this.o0;
    }

    public final boolean o0() {
        return this.m0;
    }

    public final boolean om() {
        return this.mm;
    }

    public final int on() {
        return this.mn;
    }

    public final boolean oo() {
        return this.mo;
    }

    public final String toString() {
        String string;
        String str = this.n;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.o0) {
            sb.append("no-cache, ");
        }
        if (this.oo) {
            sb.append("no-store, ");
        }
        if (this.om != -1) {
            sb.append("max-age=");
            sb.append(this.om);
            sb.append(", ");
        }
        if (this.on != -1) {
            sb.append("s-maxage=");
            sb.append(this.on);
            sb.append(", ");
        }
        if (this.m0) {
            sb.append("private, ");
        }
        if (this.mo) {
            sb.append("public, ");
        }
        if (this.mm) {
            sb.append("must-revalidate, ");
        }
        if (this.mn != -1) {
            sb.append("max-stale=");
            sb.append(this.mn);
            sb.append(", ");
        }
        if (this.n0 != -1) {
            sb.append("min-fresh=");
            sb.append(this.n0);
            sb.append(", ");
        }
        if (this.no) {
            sb.append("only-if-cached, ");
        }
        if (this.nm) {
            sb.append("no-transform, ");
        }
        if (this.nn) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            string = "";
        } else {
            sb.delete(sb.length() - 2, sb.length());
            string = sb.toString();
        }
        this.n = string;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.thinkup.core.common.no.m.o0 o(com.thinkup.core.common.no.m.ooo r23) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o0.o(com.thinkup.core.common.no.m.ooo):com.thinkup.core.common.no.m.o0");
    }

    public o0(o oVar) {
        this.o0 = oVar.o;
        this.oo = oVar.m;
        this.om = oVar.n;
        this.on = -1;
        this.m0 = false;
        this.mo = false;
        this.mm = false;
        this.mn = oVar.o0;
        this.n0 = oVar.oo;
        this.no = oVar.om;
        this.nm = oVar.on;
        this.nn = oVar.m0;
    }
}
