package p066OOO0OOO0;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import java.util.Arrays;
import java.util.Collections;
import kotlin.UByte;
import p066OOO0OOO0.Ooo00Ooo00;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6449OOoOOOoO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Oo0o0Oo0o0;

/* renamed from: OOO0ȻOOO0ůȻ.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1061O0oOOO0oOO implements InterfaceC1059O0o0oO0o0o {

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final float[] f1801O0o0OO0o0O = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final OOo0OOo0 f1802O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public C1062oOooooOooo f1803O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long f1804O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public String f1805O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public InterfaceC1325OoO0OoO0 f1806O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f1807O0OooO0Ooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C1079Ooo0oOoo0o f1811oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f1812oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean[] f1810oOoOoOoO = new boolean[4];

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOooOoOooO f1809oOOoooOOoo = new oOooOoOooO(128);

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long f1808O0o00O0o00 = -9223372036854775807L;

    /* renamed from: OOO0ȻOOO0ůȻ.O0oOOŲO0oOOࢲŲ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static final byte[] f1813O00ooO00oo = {0, 0, 1};

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public byte[] f1814O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f1815oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int f1816oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean f1817oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f1818oOooooOooo;

        public oOooOoOooO(int i) {
            this.f1814O000oO000o = new byte[i];
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m1375oOoOoOoO() {
            this.f1817oOooOoOooO = false;
            this.f1816oOoOoOoO = 0;
            this.f1818oOooooOooo = 0;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m1376oOooOoOooO(byte[] bArr, int i, int i2) {
            if (this.f1817oOooOoOooO) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f1814O000oO000o;
                int length = bArr2.length;
                int i4 = this.f1816oOoOoOoO;
                if (length < i4 + i3) {
                    this.f1814O000oO000o = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f1814O000oO000o, this.f1816oOoOoOoO, i3);
                this.f1816oOoOoOoO += i3;
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean m1377oOooooOooo(int i, int i2) {
            int i3 = this.f1818oOooooOooo;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i == 179 || i == 181) {
                                this.f1816oOoOoOoO -= i2;
                                this.f1817oOooOoOooO = false;
                                return true;
                            }
                        } else if ((i & 240) != 32) {
                            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("H263Reader", "Unexpected start code value");
                            m1375oOoOoOoO();
                        } else {
                            this.f1815oOOoooOOoo = this.f1816oOoOoOoO;
                            this.f1818oOooooOooo = 4;
                        }
                    } else if (i > 31) {
                        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("H263Reader", "Unexpected start code value");
                        m1375oOoOoOoO();
                    } else {
                        this.f1818oOooooOooo = 3;
                    }
                } else if (i != 181) {
                    AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("H263Reader", "Unexpected start code value");
                    m1375oOoOoOoO();
                } else {
                    this.f1818oOooooOooo = 2;
                }
            } else if (i == 176) {
                this.f1818oOooooOooo = 1;
                this.f1817oOooOoOooO = true;
            }
            byte[] bArr = f1813O00ooO00oo;
            m1376oOooOoOooO(bArr, 0, bArr.length);
            return false;
        }
    }

    /* renamed from: OOO0ȻOOO0ůȻ.O0oOOŲO0oOOࢲŲ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1062oOooooOooo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f1819O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public int f1820O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public long f1821O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public long f1822O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean f1823oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public boolean f1824oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final InterfaceC1325OoO0OoO0 f1825oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean f1826oOooooOooo;

        public C1062oOooooOooo(InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0) {
            this.f1825oOooOoOooO = interfaceC1325OoO0OoO0;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public void m1378oOOoooOOoo() {
            this.f1826oOooooOooo = false;
            this.f1824oOoOoOoO = false;
            this.f1823oOOoooOOoo = false;
            this.f1819O000oO000o = -1;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m1379oOoOoOoO(int i, long j) {
            this.f1819O000oO000o = i;
            this.f1823oOOoooOOoo = false;
            this.f1826oOooooOooo = i == 182 || i == 179;
            this.f1824oOoOoOoO = i == 182;
            this.f1820O00ooO00oo = 0;
            this.f1822O0OOoO0OOo = j;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m1380oOooOoOooO(byte[] bArr, int i, int i2) {
            if (this.f1824oOoOoOoO) {
                int i3 = this.f1820O00ooO00oo;
                int i4 = (i + 1) - i3;
                if (i4 >= i2) {
                    this.f1820O00ooO00oo = i3 + (i2 - i);
                } else {
                    this.f1823oOOoooOOoo = ((bArr[i4] & 192) >> 6) == 0;
                    this.f1824oOoOoOoO = false;
                }
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m1381oOooooOooo(long j, int i, boolean z) {
            if (this.f1819O000oO000o == 182 && z && this.f1826oOooooOooo) {
                long j2 = this.f1822O0OOoO0OOo;
                if (j2 != -9223372036854775807L) {
                    this.f1825oOooOoOooO.mo3390oOOoooOOoo(j2, this.f1823oOOoooOOoo ? 1 : 0, (int) (j - this.f1821O0O0oO0O0o), i, null);
                }
            }
            if (this.f1819O000oO000o != 179) {
                this.f1821O0O0oO0O0o = j;
            }
        }
    }

    public C1061O0oOOO0oOO(C1079Ooo0oOoo0o c1079Ooo0oOoo0o) {
        this.f1811oOooOoOooO = c1079Ooo0oOoo0o;
        if (c1079Ooo0oOoo0o != null) {
            this.f1802O000oO000o = new OOo0OOo0(178, 128);
            this.f1812oOooooOooo = new C6454Oo0oOOo0oO();
        } else {
            this.f1802O000oO000o = null;
            this.f1812oOooooOooo = null;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C4857o0o0o0o0 m1374oOooOoOooO(oOooOoOooO oooooooooo, int i, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(oooooooooo.f1814O000oO000o, oooooooooo.f1816oOoOoOoO);
        Oo0o0Oo0o0 oo0o0Oo0o0 = new Oo0o0Oo0o0(bArrCopyOf);
        oo0o0Oo0o0.m17480O0oooO0ooo(i);
        oo0o0Oo0o0.m17480O0oooO0ooo(4);
        oo0o0Oo0o0.m17479O0oo0O0oo0();
        oo0o0Oo0o0.m17481O0ooO0oo(8);
        if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
            oo0o0Oo0o0.m17481O0ooO0oo(4);
            oo0o0Oo0o0.m17481O0ooO0oo(3);
        }
        int iM17470O0OOoO0OOo = oo0o0Oo0o0.m17470O0OOoO0OOo(4);
        float f = 1.0f;
        if (iM17470O0OOoO0OOo == 15) {
            int iM17470O0OOoO0OOo2 = oo0o0Oo0o0.m17470O0OOoO0OOo(8);
            int iM17470O0OOoO0OOo3 = oo0o0Oo0o0.m17470O0OOoO0OOo(8);
            if (iM17470O0OOoO0OOo3 == 0) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("H263Reader", "Invalid aspect ratio");
            } else {
                f = iM17470O0OOoO0OOo2 / iM17470O0OOoO0OOo3;
            }
        } else {
            float[] fArr = f1801O0o0OO0o0O;
            if (iM17470O0OOoO0OOo < fArr.length) {
                f = fArr[iM17470O0OOoO0OOo];
            } else {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("H263Reader", "Invalid aspect ratio");
            }
        }
        if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
            oo0o0Oo0o0.m17481O0ooO0oo(2);
            oo0o0Oo0o0.m17481O0ooO0oo(1);
            if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                oo0o0Oo0o0.m17481O0ooO0oo(15);
                oo0o0Oo0o0.m17479O0oo0O0oo0();
                oo0o0Oo0o0.m17481O0ooO0oo(15);
                oo0o0Oo0o0.m17479O0oo0O0oo0();
                oo0o0Oo0o0.m17481O0ooO0oo(15);
                oo0o0Oo0o0.m17479O0oo0O0oo0();
                oo0o0Oo0o0.m17481O0ooO0oo(3);
                oo0o0Oo0o0.m17481O0ooO0oo(11);
                oo0o0Oo0o0.m17479O0oo0O0oo0();
                oo0o0Oo0o0.m17481O0ooO0oo(15);
                oo0o0Oo0o0.m17479O0oo0O0oo0();
            }
        }
        if (oo0o0Oo0o0.m17470O0OOoO0OOo(2) != 0) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("H263Reader", "Unhandled video object layer shape");
        }
        oo0o0Oo0o0.m17479O0oo0O0oo0();
        int iM17470O0OOoO0OOo4 = oo0o0Oo0o0.m17470O0OOoO0OOo(16);
        oo0o0Oo0o0.m17479O0oo0O0oo0();
        if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
            if (iM17470O0OOoO0OOo4 == 0) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i2 = 0;
                for (int i3 = iM17470O0OOoO0OOo4 - 1; i3 > 0; i3 >>= 1) {
                    i2++;
                }
                oo0o0Oo0o0.m17481O0ooO0oo(i2);
            }
        }
        oo0o0Oo0o0.m17479O0oo0O0oo0();
        int iM17470O0OOoO0OOo5 = oo0o0Oo0o0.m17470O0OOoO0OOo(13);
        oo0o0Oo0o0.m17479O0oo0O0oo0();
        int iM17470O0OOoO0OOo6 = oo0o0Oo0o0.m17470O0OOoO0OOo(13);
        oo0o0Oo0o0.m17479O0oo0O0oo0();
        oo0o0Oo0o0.m17479O0oo0O0oo0();
        return new C4857o0o0o0o0.C4858oOooooOooo().m9256o00O0o00O0(str).m9266o0OOoo0OOo("video/mp4v-es").m9273o0o0Oo0o0O(iM17470O0OOoO0OOo5).m9253o000Oo000O(iM17470O0OOoO0OOo6).m9263o0O0oo0O0o(f).m9259o00Oo00O(Collections.singletonList(bArrCopyOf)).m9242OoOoOOoOoO();
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo1335oOoOoOoO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, Ooo00Ooo00.oOOoooOOoo oooooooooo) {
        oooooooooo.m1496oOooOoOooO();
        this.f1805O0OOoO0OOo = oooooooooo.m1497oOooooOooo();
        InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0Track = interfaceC1314O0o0oO0o0o.track(oooooooooo.m1495oOoOoOoO(), 2);
        this.f1806O0Oo0O0Oo0 = interfaceC1325OoO0OoO0Track;
        this.f1803O00ooO00oo = new C1062oOooooOooo(interfaceC1325OoO0OoO0Track);
        C1079Ooo0oOoo0o c1079Ooo0oOoo0o = this.f1811oOooOoOooO;
        if (c1079Ooo0oOoo0o != null) {
            c1079Ooo0oOoo0o.m1503oOooooOooo(interfaceC1314O0o0oO0o0o, oooooooooo);
        }
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo1336oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f1803O00ooO00oo);
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f1806O0Oo0O0Oo0);
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        int iM17488O0O0oO0O0o = c6454Oo0oOOo0oO.m17488O0O0oO0O0o();
        byte[] bArrM17486O000oO000o = c6454Oo0oOOo0oO.m17486O000oO000o();
        this.f1804O0O0oO0O0o += c6454Oo0oOOo0oO.m17533oOooOoOooO();
        this.f1806O0Oo0O0Oo0.m3445oOooOoOooO(c6454Oo0oOOo0oO, c6454Oo0oOOo0oO.m17533oOooOoOooO());
        while (true) {
            int iM17452oOoOoOoO = AbstractC6449OOoOOOoO.m17452oOoOoOoO(bArrM17486O000oO000o, iM17487O00ooO00oo, iM17488O0O0oO0O0o, this.f1810oOoOoOoO);
            if (iM17452oOoOoOoO == iM17488O0O0oO0O0o) {
                break;
            }
            int i = iM17452oOoOoOoO + 3;
            int i2 = c6454Oo0oOOo0oO.m17486O000oO000o()[i] & UByte.MAX_VALUE;
            int i3 = iM17452oOoOoOoO - iM17487O00ooO00oo;
            int i4 = 0;
            if (!this.f1807O0OooO0Ooo) {
                if (i3 > 0) {
                    this.f1809oOOoooOOoo.m1376oOooOoOooO(bArrM17486O000oO000o, iM17487O00ooO00oo, iM17452oOoOoOoO);
                }
                if (this.f1809oOOoooOOoo.m1377oOooooOooo(i2, i3 < 0 ? -i3 : 0)) {
                    InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0 = this.f1806O0Oo0O0Oo0;
                    oOooOoOooO oooooooooo = this.f1809oOOoooOOoo;
                    interfaceC1325OoO0OoO0.mo3391oOoOoOoO(m1374oOooOoOooO(oooooooooo, oooooooooo.f1815oOOoooOOoo, (String) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f1805O0OOoO0OOo)));
                    this.f1807O0OooO0Ooo = true;
                }
            }
            this.f1803O00ooO00oo.m1380oOooOoOooO(bArrM17486O000oO000o, iM17487O00ooO00oo, iM17452oOoOoOoO);
            OOo0OOo0 oOo0OOo0 = this.f1802O000oO000o;
            if (oOo0OOo0 != null) {
                if (i3 > 0) {
                    oOo0OOo0.m1426oOooOoOooO(bArrM17486O000oO000o, iM17487O00ooO00oo, iM17452oOoOoOoO);
                } else {
                    i4 = -i3;
                }
                if (this.f1802O000oO000o.m1427oOooooOooo(i4)) {
                    OOo0OOo0 oOo0OOo02 = this.f1802O000oO000o;
                    ((C6454Oo0oOOo0oO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1812oOooooOooo)).m17525o000Oo000O(this.f1802O000oO000o.f1943oOOoooOOoo, AbstractC6449OOoOOOoO.m17450O0oo0O0oo0(oOo0OOo02.f1943oOOoooOOoo, oOo0OOo02.f1942O000oO000o));
                    ((C1079Ooo0oOoo0o) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1811oOooOoOooO)).m1502oOooOoOooO(this.f1808O0o00O0o00, this.f1812oOooooOooo);
                }
                if (i2 == 178 && c6454Oo0oOOo0oO.m17486O000oO000o()[iM17452oOoOoOoO + 2] == 1) {
                    this.f1802O000oO000o.m1423O000oO000o(i2);
                }
            }
            int i5 = iM17488O0O0oO0O0o - iM17452oOoOoOoO;
            this.f1803O00ooO00oo.m1381oOooooOooo(this.f1804O0O0oO0O0o - i5, i5, this.f1807O0OooO0Ooo);
            this.f1803O00ooO00oo.m1379oOoOoOoO(i2, this.f1808O0o00O0o00);
            iM17487O00ooO00oo = i;
        }
        if (!this.f1807O0OooO0Ooo) {
            this.f1809oOOoooOOoo.m1376oOooOoOooO(bArrM17486O000oO000o, iM17487O00ooO00oo, iM17488O0O0oO0O0o);
        }
        this.f1803O00ooO00oo.m1380oOooOoOooO(bArrM17486O000oO000o, iM17487O00ooO00oo, iM17488O0O0oO0O0o);
        OOo0OOo0 oOo0OOo03 = this.f1802O000oO000o;
        if (oOo0OOo03 != null) {
            oOo0OOo03.m1426oOooOoOooO(bArrM17486O000oO000o, iM17487O00ooO00oo, iM17488O0O0oO0O0o);
        }
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void packetStarted(long j, int i) {
        if (j != -9223372036854775807L) {
            this.f1808O0o00O0o00 = j;
        }
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void seek() {
        AbstractC6449OOoOOOoO.m17453oOooOoOooO(this.f1810oOoOoOoO);
        this.f1809oOOoooOOoo.m1375oOoOoOoO();
        C1062oOooooOooo c1062oOooooOooo = this.f1803O00ooO00oo;
        if (c1062oOooooOooo != null) {
            c1062oOooooOooo.m1378oOOoooOOoo();
        }
        OOo0OOo0 oOo0OOo0 = this.f1802O000oO000o;
        if (oOo0OOo0 != null) {
            oOo0OOo0.m1424oOOoooOOoo();
        }
        this.f1804O0O0oO0O0o = 0L;
        this.f1808O0o00O0o00 = -9223372036854775807L;
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void packetFinished() {
    }
}
