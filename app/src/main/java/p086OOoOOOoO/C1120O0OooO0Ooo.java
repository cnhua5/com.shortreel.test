package p086OOoOOOoO;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.Oo00oOo00o;
import java.util.ArrayList;
import java.util.Arrays;
import p086OOoOOOoO.O0Oo0O0Oo0;
import p140OoOoOoOo.OoOO0OoOO0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOoOȺOOoO̺Ⱥ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1120O0OooO0Ooo extends O0Oo0O0Oo0 {

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public oOooOoOooO f2405O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public int f2406O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean f2407O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public OoOO0OoOO0.oOOoooOOoo f2408O0oo0O0oo0;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public OoOO0OoOO0.C1327oOooooOooo f2409O0ooO0oo;

    /* renamed from: OOoOȺOOoO̺Ⱥ.O0OooūO0Oooېū$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final int f2410O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final OoOO0OoOO0.oOoOoOoO[] f2411oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final byte[] f2412oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final OoOO0OoOO0.oOOoooOOoo f2413oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final OoOO0OoOO0.C1327oOooooOooo f2414oOooooOooo;

        public oOooOoOooO(OoOO0OoOO0.oOOoooOOoo oooooooooo, OoOO0OoOO0.C1327oOooooOooo c1327oOooooOooo, byte[] bArr, OoOO0OoOO0.oOoOoOoO[] ooooooooArr, int i) {
            this.f2413oOooOoOooO = oooooooooo;
            this.f2414oOooooOooo = c1327oOooooOooo;
            this.f2412oOoOoOoO = bArr;
            this.f2411oOOoooOOoo = ooooooooArr;
            this.f2410O000oO000o = i;
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static void m1855O0oO0O0oO0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j) {
        if (c6454Oo0oOOo0oO.m17534oOooooOooo() < c6454Oo0oOOo0oO.m17488O0O0oO0O0o() + 4) {
            c6454Oo0oOOo0oO.m17527o000o000(Arrays.copyOf(c6454Oo0oOOo0oO.m17486O000oO000o(), c6454Oo0oOOo0oO.m17488O0O0oO0O0o() + 4));
        } else {
            c6454Oo0oOOo0oO.m17526o000oo000o(c6454Oo0oOOo0oO.m17488O0O0oO0O0o() + 4);
        }
        byte[] bArrM17486O000oO000o = c6454Oo0oOOo0oO.m17486O000oO000o();
        bArrM17486O000oO000o[c6454Oo0oOOo0oO.m17488O0O0oO0O0o() - 4] = (byte) (j & 255);
        bArrM17486O000oO000o[c6454Oo0oOOo0oO.m17488O0O0oO0O0o() - 3] = (byte) ((j >>> 8) & 255);
        bArrM17486O000oO000o[c6454Oo0oOOo0oO.m17488O0O0oO0O0o() - 2] = (byte) ((j >>> 16) & 255);
        bArrM17486O000oO000o[c6454Oo0oOOo0oO.m17488O0O0oO0O0o() - 1] = (byte) ((j >>> 24) & 255);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static int m1856O0oOOO0oOO(byte b, oOooOoOooO oooooooooo) {
        return !oooooooooo.f2411oOOoooOOoo[m1857O0oOoO0oOo(b, oooooooooo.f2410O000oO000o, 1)].f4130oOooOoOooO ? oooooooooo.f2413oOooOoOooO.f4120O0O0oO0O0o : oooooooooo.f2413oOooOoOooO.f4121O0OOoO0OOo;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static int m1857O0oOoO0oOo(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static boolean m1858O0ooO0oo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        try {
            return OoOO0OoOO0.m3454O0o0oO0o0o(1, c6454Oo0oOOo0oO, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // p086OOoOOOoO.O0Oo0O0Oo0
    /* renamed from: O000oŠO000o͗Š */
    public void mo1845O000oO000o(long j) {
        super.mo1845O000oO000o(j);
        this.f2407O0oOoO0oOo = j != 0;
        OoOO0OoOO0.oOOoooOOoo oooooooooo = this.f2408O0oo0O0oo0;
        this.f2406O0oOOO0oOO = oooooooooo != null ? oooooooooo.f4120O0O0oO0O0o : 0;
    }

    @Override // p086OOoOOOoO.O0Oo0O0Oo0
    /* renamed from: O00ooťO00ooӂť */
    public long mo1842O00ooO00oo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        if ((c6454Oo0oOOo0oO.m17486O000oO000o()[0] & 1) == 1) {
            return -1L;
        }
        int iM1856O0oOOO0oOO = m1856O0oOOO0oOO(c6454Oo0oOOo0oO.m17486O000oO000o()[0], (oOooOoOooO) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f2405O0oO0O0oO0));
        long j = this.f2407O0oOoO0oOo ? (this.f2406O0oOOO0oOO + iM1856O0oOOO0oOO) / 4 : 0;
        m1855O0oO0O0oO0(c6454Oo0oOOo0oO, j);
        this.f2407O0oOoO0oOo = true;
        this.f2406O0oOOO0oOO = iM1856O0oOOO0oOO;
        return j;
    }

    @Override // p086OOoOOOoO.O0Oo0O0Oo0
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public boolean mo1843O0Oo0O0Oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j, O0Oo0O0Oo0.C1119oOooooOooo c1119oOooooOooo) throws ParserException {
        if (this.f2405O0oO0O0oO0 != null) {
            AbstractC6466oOooOoOooO.m17693O000oO000o(c1119oOooooOooo.f2403oOooOoOooO);
            return false;
        }
        oOooOoOooO ooooooooooM1859O0oo0O0oo0 = m1859O0oo0O0oo0(c6454Oo0oOOo0oO);
        this.f2405O0oO0O0oO0 = ooooooooooM1859O0oo0O0oo0;
        if (ooooooooooM1859O0oo0O0oo0 == null) {
            return true;
        }
        OoOO0OoOO0.oOOoooOOoo oooooooooo = ooooooooooM1859O0oo0O0oo0.f2413oOooOoOooO;
        ArrayList arrayList = new ArrayList();
        arrayList.add(oooooooooo.f4123O0OooO0Ooo);
        arrayList.add(ooooooooooM1859O0oo0O0oo0.f2412oOoOoOoO);
        c1119oOooooOooo.f2403oOooOoOooO = new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo("audio/vorbis").m9244Ooo00Ooo00(oooooooooo.f4118O000oO000o).m9262o0O0Oo0O0O(oooooooooo.f4124oOOoooOOoo).m9245Ooo0OOoo0O(oooooooooo.f4127oOooooOooo).m9268o0Oo0o0Oo0(oooooooooo.f4125oOoOoOoO).m9259o00Oo00O(arrayList).m9261o00ooo00oo(OoOO0OoOO0.m3456oOoOoOoO(Oo00oOo00o.m10881O0oOoO0oOo(ooooooooooM1859O0oo0O0oo0.f2414oOooooOooo.f4139oOooooOooo))).m9242OoOoOOoOoO();
        return true;
    }

    @Override // p086OOoOOOoO.O0Oo0O0Oo0
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo1844O0o0OO0o0O(boolean z) {
        super.mo1844O0o0OO0o0O(z);
        if (z) {
            this.f2405O0oO0O0oO0 = null;
            this.f2408O0oo0O0oo0 = null;
            this.f2409O0ooO0oo = null;
        }
        this.f2406O0oOOO0oOO = 0;
        this.f2407O0oOoO0oOo = false;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public oOooOoOooO m1859O0oo0O0oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) throws ParserException {
        OoOO0OoOO0.oOOoooOOoo oooooooooo = this.f2408O0oo0O0oo0;
        if (oooooooooo == null) {
            this.f2408O0oo0O0oo0 = OoOO0OoOO0.m3452O0o00O0o00(c6454Oo0oOOo0oO);
            return null;
        }
        OoOO0OoOO0.C1327oOooooOooo c1327oOooooOooo = this.f2409O0ooO0oo;
        if (c1327oOooooOooo == null) {
            this.f2409O0ooO0oo = OoOO0OoOO0.m3450O0Oo0O0Oo0(c6454Oo0oOOo0oO);
            return null;
        }
        byte[] bArr = new byte[c6454Oo0oOOo0oO.m17488O0O0oO0O0o()];
        System.arraycopy(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, bArr, 0, c6454Oo0oOOo0oO.m17488O0O0oO0O0o());
        return new oOooOoOooO(oooooooooo, c1327oOooooOooo, bArr, OoOO0OoOO0.m3453O0o0OO0o0O(c6454Oo0oOOo0oO, oooooooooo.f4127oOooooOooo), OoOO0OoOO0.m3457oOooOoOooO(r4.length - 1));
    }
}
