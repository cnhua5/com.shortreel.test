package p066OOO0OOO0;

import java.util.Arrays;
import p066OOO0OOO0.Ooo00Ooo00;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p232o0ooo0oo.AbstractC6449OOoOOOoO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOO0ȻOOO0ůȻ.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1060O0oO0O0oO0 implements InterfaceC1059O0o0oO0o0o {

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static final double[] f1779O0oo0O0oo0 = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final OOo0OOo0 f1780O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final boolean[] f1781O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final oOooOoOooO f1782O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f1783O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f1784O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f1785O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long f1786O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public long f1787O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public long f1788O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public long f1789O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public boolean f1790O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean f1791O0oOoO0oOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f1792oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C1079Ooo0oOoo0o f1793oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String f1794oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public InterfaceC1325OoO0OoO0 f1795oOooooOooo;

    /* renamed from: OOO0ȻOOO0ůȻ.O0oO0űO0oO0ƙű$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final byte[] f1796O000oO000o = {0, 0, 1};

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public byte[] f1797oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int f1798oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean f1799oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f1800oOooooOooo;

        public oOooOoOooO(int i) {
            this.f1797oOOoooOOoo = new byte[i];
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m1371oOoOoOoO() {
            this.f1799oOooOoOooO = false;
            this.f1800oOooooOooo = 0;
            this.f1798oOoOoOoO = 0;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m1372oOooOoOooO(byte[] bArr, int i, int i2) {
            if (this.f1799oOooOoOooO) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f1797oOOoooOOoo;
                int length = bArr2.length;
                int i4 = this.f1800oOooooOooo;
                if (length < i4 + i3) {
                    this.f1797oOOoooOOoo = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f1797oOOoooOOoo, this.f1800oOooooOooo, i3);
                this.f1800oOooooOooo += i3;
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean m1373oOooooOooo(int i, int i2) {
            if (this.f1799oOooOoOooO) {
                int i3 = this.f1800oOooooOooo - i2;
                this.f1800oOooooOooo = i3;
                if (this.f1798oOoOoOoO != 0 || i != 181) {
                    this.f1799oOooOoOooO = false;
                    return true;
                }
                this.f1798oOoOoOoO = i3;
            } else if (i == 179) {
                this.f1799oOooOoOooO = true;
            }
            byte[] bArr = f1796O000oO000o;
            m1372oOooOoOooO(bArr, 0, bArr.length);
            return false;
        }
    }

    public C1060O0oO0O0oO0() {
        this(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0098  */
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair m1370oOooOoOooO(p066OOO0OOO0.C1060O0oO0O0oO0.oOooOoOooO r8, java.lang.String r9) {
        /*
            byte[] r0 = r8.f1797oOOoooOOoo
            int r1 = r8.f1800oOooooOooo
            byte[] r0 = java.util.Arrays.copyOf(r0, r1)
            r1 = 4
            r2 = r0[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 5
            r4 = r0[r3]
            r5 = r4 & 255(0xff, float:3.57E-43)
            r6 = 6
            r6 = r0[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r1
            int r5 = r5 >> r1
            r2 = r2 | r5
            r4 = r4 & 15
            int r4 = r4 << 8
            r4 = r4 | r6
            r5 = 7
            r6 = r0[r5]
            r6 = r6 & 240(0xf0, float:3.36E-43)
            int r6 = r6 >> r1
            r7 = 2
            if (r6 == r7) goto L3e
            r7 = 3
            if (r6 == r7) goto L38
            if (r6 == r1) goto L30
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L44
        L30:
            int r1 = r4 * 121
            float r1 = (float) r1
            int r6 = r2 * 100
        L35:
            float r6 = (float) r6
            float r1 = r1 / r6
            goto L44
        L38:
            int r1 = r4 * 16
            float r1 = (float) r1
            int r6 = r2 * 9
            goto L35
        L3e:
            int r1 = r4 * 4
            float r1 = (float) r1
            int r6 = r2 * 3
            goto L35
        L44:
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r6 = new com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ
            r6.<init>()
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r9 = r6.m9256o00O0o00O0(r9)
            java.lang.String r6 = "video/mpeg2"
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r9 = r9.m9266o0OOoo0OOo(r6)
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r9 = r9.m9273o0o0Oo0o0O(r2)
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r9 = r9.m9253o000Oo000O(r4)
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r9 = r9.m9263o0O0oo0O0o(r1)
            java.util.List r1 = java.util.Collections.singletonList(r0)
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r9 = r9.m9259o00Oo00O(r1)
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ r9 = r9.m9242OoOoOOoOoO()
            r1 = r0[r5]
            r1 = r1 & 15
            int r1 = r1 + (-1)
            if (r1 < 0) goto L98
            double[] r2 = p066OOO0OOO0.C1060O0oO0O0oO0.f1779O0oo0O0oo0
            int r4 = r2.length
            if (r1 >= r4) goto L98
            r1 = r2[r1]
            int r8 = r8.f1798oOoOoOoO
            int r8 = r8 + 9
            r8 = r0[r8]
            r0 = r8 & 96
            int r0 = r0 >> r3
            r8 = r8 & 31
            if (r0 == r8) goto L90
            double r3 = (double) r0
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r5
            int r8 = r8 + 1
            double r5 = (double) r8
            double r3 = r3 / r5
            double r1 = r1 * r3
        L90:
            r3 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r3 = r3 / r1
            long r0 = (long) r3
            goto L9a
        L98:
            r0 = 0
        L9a:
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            android.util.Pair r8 = android.util.Pair.create(r9, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p066OOO0OOO0.C1060O0oO0O0oO0.m1370oOooOoOooO(OOO0ȻOOO0ůȻ.O0oO0űO0oO0ƙű$oOooOęoOooOၑę, java.lang.String):android.util.Pair");
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo1335oOoOoOoO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, Ooo00Ooo00.oOOoooOOoo oooooooooo) {
        oooooooooo.m1496oOooOoOooO();
        this.f1794oOooOoOooO = oooooooooo.m1497oOooooOooo();
        this.f1795oOooooOooo = interfaceC1314O0o0oO0o0o.track(oooooooooo.m1495oOoOoOoO(), 2);
        C1079Ooo0oOoo0o c1079Ooo0oOoo0o = this.f1793oOoOoOoO;
        if (c1079Ooo0oOoo0o != null) {
            c1079Ooo0oOoo0o.m1503oOooooOooo(interfaceC1314O0o0oO0o0o, oooooooooo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0142  */
    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    /* renamed from: oOoooĚoOoooюĚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1336oOooooOooo(p232o0ooo0oo.C6454Oo0oOOo0oO r20) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p066OOO0OOO0.C1060O0oO0O0oO0.mo1336oOooooOooo(o0ooɜo0ooșɜ.Oo0oOƆOo0oOࡂƆ):void");
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void packetStarted(long j, int i) {
        this.f1787O0o0OO0o0O = j;
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void seek() {
        AbstractC6449OOoOOOoO.m17453oOooOoOooO(this.f1781O00ooO00oo);
        this.f1782O0O0oO0O0o.m1371oOoOoOoO();
        OOo0OOo0 oOo0OOo0 = this.f1780O000oO000o;
        if (oOo0OOo0 != null) {
            oOo0OOo0.m1424oOOoooOOoo();
        }
        this.f1783O0OOoO0OOo = 0L;
        this.f1784O0Oo0O0Oo0 = false;
        this.f1787O0o0OO0o0O = -9223372036854775807L;
        this.f1789O0oO0O0oO0 = -9223372036854775807L;
    }

    public C1060O0oO0O0oO0(C1079Ooo0oOoo0o c1079Ooo0oOoo0o) {
        this.f1793oOoOoOoO = c1079Ooo0oOoo0o;
        this.f1781O00ooO00oo = new boolean[4];
        this.f1782O0O0oO0O0o = new oOooOoOooO(128);
        if (c1079Ooo0oOoo0o != null) {
            this.f1780O000oO000o = new OOo0OOo0(178, 128);
            this.f1792oOOoooOOoo = new C6454Oo0oOOo0oO();
        } else {
            this.f1780O000oO000o = null;
            this.f1792oOOoooOOoo = null;
        }
        this.f1787O0o0OO0o0O = -9223372036854775807L;
        this.f1789O0oO0O0oO0 = -9223372036854775807L;
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void packetFinished() {
    }
}
