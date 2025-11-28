package sg.bigo.ads.ad.interstitial.e.a;

import androidx.annotation.NonNull;
import sg.bigo.ads.common.utils.r;

/* loaded from: classes8.dex */
public abstract class b {
    protected final int b;
    protected final int c;
    protected final int d;
    protected final int e;
    protected final int f;
    protected final int g;
    protected final int h;
    protected final int i;
    protected final int j;
    protected final a k = new a(this, 0);
    protected final int l;
    protected final int m;

    public static class a {
        public final boolean a;
        public int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final int k;
        public final int l;

        /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private a(@androidx.annotation.NonNull sg.bigo.ads.ad.interstitial.e.a.b r9) {
            /*
                r8 = this;
                r8.<init>()
                int r0 = sg.bigo.ads.ad.interstitial.d.b
                int r1 = r9.h()
                r2 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                r3 = 3
                r4 = 1041865114(0x3e19999a, float:0.15)
                r5 = 0
                r6 = -1
                r7 = 2
                if (r1 == r7) goto L3c
                if (r1 == r3) goto L25
                r8.a = r5
                r8.b = r6
                int r1 = sg.bigo.ads.common.w.b.a(r0, r4)
                r8.c = r1
                r8.d = r0
                r8.f = r0
                goto L41
            L25:
                r1 = 1
                r8.a = r1
                r1 = 1050253722(0x3e99999a, float:0.3)
                int r1 = sg.bigo.ads.common.w.b.a(r2, r1)
                r8.b = r1
            L31:
                int r1 = sg.bigo.ads.common.w.b.a(r6, r4)
                r8.c = r1
                r8.d = r6
                r8.f = r6
                goto L41
            L3c:
                r8.a = r5
                r8.b = r2
                goto L31
            L41:
                int r1 = r8.f
                r2 = 128(0x80, float:1.8E-43)
                int r1 = sg.bigo.ads.common.w.b.a(r1, r2)
                r8.e = r1
                int r1 = r9.e()
                if (r1 == r7) goto L5d
                r2 = 4
                if (r1 == r2) goto L5d
                int r1 = r8.b
                r8.g = r1
                int r1 = r8.c
                r8.h = r1
                goto L61
            L5d:
                r8.g = r5
                r8.h = r5
            L61:
                r8.i = r6
                int r0 = sg.bigo.ads.common.w.b.a(r0, r4)
                r8.j = r0
                int r9 = r9.g()
                if (r9 == r7) goto L81
                if (r9 == r3) goto L79
                r9 = -16736769(0xffffffffff009dff, float:-1.7096155E38)
                r8.k = r9
                r8.l = r5
                return
            L79:
                r9 = 872415231(0x33ffffff, float:1.1920928E-7)
                r8.k = r9
                r8.l = r6
                return
            L81:
                r9 = -14972829(0xffffffffff1b8863, float:-2.067385E38)
                r8.k = r9
                r8.l = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.e.a.b.a.<init>(sg.bigo.ads.ad.interstitial.e.a.b):void");
        }

        public /* synthetic */ a(b bVar, byte b) {
            this(bVar);
        }
    }

    public b(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.l = i10;
        this.m = i11;
    }

    public static int a(b bVar) {
        if (bVar == null) {
            return 0;
        }
        if (bVar.a()) {
            return 1;
        }
        int iE = bVar.e();
        int i = 3;
        if (iE == 3 || iE == 4) {
            return 2;
        }
        if (iE != 5) {
            i = 6;
            if (iE != 6) {
                return 4;
            }
        }
        return i;
    }

    public int b() {
        return 9;
    }

    @NonNull
    public final a c() {
        return this.k;
    }

    public final int d() {
        int i = this.b;
        if (i == 0 || i == 1 || i == 2 || i == 3) {
            return i;
        }
        return 0;
    }

    public int e() {
        int i = this.c;
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return i;
        }
        return 1;
    }

    public int f() {
        int i = this.c;
        if (i == 1 || i == 2 || i == 3 || i == 4 || i == 5) {
            return i;
        }
        return 1;
    }

    public final int g() {
        int i = this.d;
        if (i == 1 || i == 2 || i == 3) {
            return i;
        }
        return 1;
    }

    public final int h() {
        int i = this.e;
        if (i == 1 || i == 2 || i == 3) {
            return i;
        }
        return 1;
    }

    public final int i() {
        return Math.max(1, this.f);
    }

    public final long j() {
        return r.a.a(Math.min(99, Math.max(0, this.g)));
    }

    public final long k() {
        int i = this.h;
        return i < 0 ? r.a.a(0) : r.a.a(i);
    }

    public final int l() {
        int i = this.i;
        if (i == 1 || i == 2 || i == 3) {
            return i;
        }
        return 3;
    }

    public final int m() {
        int i = this.l;
        if (i < 0 || i > 4) {
            return 0;
        }
        return i;
    }

    public final int n() {
        return Math.max(1, this.m);
    }

    public final int o() {
        int i = this.j;
        if (i < 0) {
            return -1;
        }
        return i;
    }

    public static boolean b(b bVar) {
        return bVar == null || bVar.d() == 0;
    }

    public boolean a() {
        return false;
    }
}
