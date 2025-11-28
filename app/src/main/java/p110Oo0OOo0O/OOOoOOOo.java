package p110Oo0OOo0O;

import android.util.Pair;
import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.C4921ooOOooOO;
import com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import java.util.Arrays;
import p120Oo0oOo0o.OoOoOOoOoO;
import p120Oo0oOo0o.Ooo00Ooo00;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: Oo0OɗOo0Oકɗ.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class OOOoOOOo extends AbstractC1178Oo0oOOo0oO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public oOooOoOooO f2981oOoOoOoO;

    /* renamed from: Oo0OɗOo0Oકɗ.OOOoźOOOoօź$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final int[] f2982O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final int[][][] f2983O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final Ooo00Ooo00 f2984O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Ooo00Ooo00[] f2985oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int[] f2986oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f2987oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final String[] f2988oOooooOooo;

        public oOooOoOooO(String[] strArr, int[] iArr, Ooo00Ooo00[] ooo00Ooo00Arr, int[] iArr2, int[][][] iArr3, Ooo00Ooo00 ooo00Ooo00) {
            this.f2988oOooooOooo = strArr;
            this.f2986oOoOoOoO = iArr;
            this.f2985oOOoooOOoo = ooo00Ooo00Arr;
            this.f2983O00ooO00oo = iArr3;
            this.f2982O000oO000o = iArr2;
            this.f2984O0O0oO0O0o = ooo00Ooo00;
            this.f2987oOooOoOooO = iArr.length;
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int m2436O000oO000o(int i) {
            return this.f2986oOoOoOoO[i];
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public Ooo00Ooo00 m2437O00ooO00oo(int i) {
            return this.f2985oOOoooOOoo[i];
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public int m2438O0O0oO0O0o(int i, int i2, int i3) {
            return InterfaceC4922ooOo0ooOo0.getFormatSupport(m2441oOoOoOoO(i, i2, i3));
        }

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public Ooo00Ooo00 m2439O0OOoO0OOo() {
            return this.f2984O0O0oO0O0o;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int m2440oOOoooOOoo() {
            return this.f2987oOooOoOooO;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int m2441oOoOoOoO(int i, int i2, int i3) {
            return this.f2983O00ooO00oo[i][i2][i3];
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int m2442oOooOoOooO(int i, int i2, boolean z) {
            int i3 = this.f2985oOOoooOOoo[i].m2675oOooooOooo(i2).f3316oOOoooOOoo;
            int[] iArr = new int[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int iM2438O0O0oO0O0o = m2438O0O0oO0O0o(i, i2, i5);
                if (iM2438O0O0oO0O0o == 4 || (z && iM2438O0O0oO0O0o == 3)) {
                    iArr[i4] = i5;
                    i4++;
                }
            }
            return m2443oOooooOooo(i, i2, Arrays.copyOf(iArr, i4));
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int m2443oOooooOooo(int i, int i2, int[] iArr) {
            int i3 = 0;
            int iMin = 16;
            String str = null;
            boolean z = false;
            int i4 = 0;
            while (i3 < iArr.length) {
                String str2 = this.f2985oOOoooOOoo[i].m2675oOooooOooo(i2).m2670oOoOoOoO(iArr[i3]).f10920O0oOOO0oOO;
                int i5 = i4 + 1;
                if (i4 == 0) {
                    str = str2;
                } else {
                    z |= !AbstractC6462OooOoOooOo.m17674oOoOoOoO(str, str2);
                }
                iMin = Math.min(iMin, InterfaceC4922ooOo0ooOo0.getAdaptiveSupport(this.f2983O00ooO00oo[i][i2][i3]));
                i3++;
                i4 = i5;
            }
            return z ? Math.min(iMin, this.f2982O000oO000o[i]) : iMin;
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static int m2431O0Oo0O0Oo0(InterfaceC4922ooOo0ooOo0[] interfaceC4922ooOo0ooOo0Arr, OoOoOOoOoO ooOoOOoOoO, int[] iArr, boolean z) {
        int length = interfaceC4922ooOo0ooOo0Arr.length;
        int i = 0;
        boolean z2 = true;
        for (int i2 = 0; i2 < interfaceC4922ooOo0ooOo0Arr.length; i2++) {
            InterfaceC4922ooOo0ooOo0 interfaceC4922ooOo0ooOo0 = interfaceC4922ooOo0ooOo0Arr[i2];
            int iMax = 0;
            for (int i3 = 0; i3 < ooOoOOoOoO.f3316oOOoooOOoo; i3++) {
                iMax = Math.max(iMax, InterfaceC4922ooOo0ooOo0.getFormatSupport(interfaceC4922ooOo0ooOo0.mo1781oOooOoOooO(ooOoOOoOoO.m2670oOoOoOoO(i3))));
            }
            boolean z3 = iArr[i2] == 0;
            if (iMax > i || (iMax == i && z && !z2 && z3)) {
                length = i2;
                z2 = z3;
                i = iMax;
            }
        }
        return length;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static int[] m2432O0OooO0Ooo(InterfaceC4922ooOo0ooOo0 interfaceC4922ooOo0ooOo0, OoOoOOoOoO ooOoOOoOoO) {
        int[] iArr = new int[ooOoOOoOoO.f3316oOOoooOOoo];
        for (int i = 0; i < ooOoOOoOoO.f3316oOOoooOOoo; i++) {
            iArr[i] = interfaceC4922ooOo0ooOo0.mo1781oOooOoOooO(ooOoOOoOoO.m2670oOoOoOoO(i));
        }
        return iArr;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static int[] m2433O0o00O0o00(InterfaceC4922ooOo0ooOo0[] interfaceC4922ooOo0ooOo0Arr) {
        int length = interfaceC4922ooOo0ooOo0Arr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = interfaceC4922ooOo0ooOo0Arr[i].supportsMixedMimeTypeAdaptation();
        }
        return iArr;
    }

    @Override // p110Oo0OOo0O.AbstractC1178Oo0oOOo0oO
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void mo2434O000oO000o(Object obj) {
        this.f2981oOoOoOoO = (oOooOoOooO) obj;
    }

    @Override // p110Oo0OOo0O.AbstractC1178Oo0oOOo0oO
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final C1179OoO0OoO0 mo2435O0O0oO0O0o(InterfaceC4922ooOo0ooOo0[] interfaceC4922ooOo0ooOo0Arr, Ooo00Ooo00 ooo00Ooo00, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, AbstractC4930oooooooooo abstractC4930oooooooooo) {
        int[] iArr = new int[interfaceC4922ooOo0ooOo0Arr.length + 1];
        int length = interfaceC4922ooOo0ooOo0Arr.length + 1;
        OoOoOOoOoO[][] ooOoOOoOoOArr = new OoOoOOoOoO[length][];
        int[][][] iArr2 = new int[interfaceC4922ooOo0ooOo0Arr.length + 1][][];
        for (int i = 0; i < length; i++) {
            int i2 = ooo00Ooo00.f3322oOOoooOOoo;
            ooOoOOoOoOArr[i] = new OoOoOOoOoO[i2];
            iArr2[i] = new int[i2][];
        }
        int[] iArrM2433O0o00O0o00 = m2433O0o00O0o00(interfaceC4922ooOo0ooOo0Arr);
        for (int i3 = 0; i3 < ooo00Ooo00.f3322oOOoooOOoo; i3++) {
            OoOoOOoOoO ooOoOOoOoOM2675oOooooOooo = ooo00Ooo00.m2675oOooooOooo(i3);
            int iM2431O0Oo0O0Oo0 = m2431O0Oo0O0Oo0(interfaceC4922ooOo0ooOo0Arr, ooOoOOoOoOM2675oOooooOooo, iArr, ooOoOOoOoOM2675oOooooOooo.f3313O00ooO00oo == 5);
            int[] iArrM2432O0OooO0Ooo = iM2431O0Oo0O0Oo0 == interfaceC4922ooOo0ooOo0Arr.length ? new int[ooOoOOoOoOM2675oOooooOooo.f3316oOOoooOOoo] : m2432O0OooO0Ooo(interfaceC4922ooOo0ooOo0Arr[iM2431O0Oo0O0Oo0], ooOoOOoOoOM2675oOooooOooo);
            int i4 = iArr[iM2431O0Oo0O0Oo0];
            ooOoOOoOoOArr[iM2431O0Oo0O0Oo0][i4] = ooOoOOoOoOM2675oOooooOooo;
            iArr2[iM2431O0Oo0O0Oo0][i4] = iArrM2432O0OooO0Ooo;
            iArr[iM2431O0Oo0O0Oo0] = i4 + 1;
        }
        Ooo00Ooo00[] ooo00Ooo00Arr = new Ooo00Ooo00[interfaceC4922ooOo0ooOo0Arr.length];
        String[] strArr = new String[interfaceC4922ooOo0ooOo0Arr.length];
        int[] iArr3 = new int[interfaceC4922ooOo0ooOo0Arr.length];
        for (int i5 = 0; i5 < interfaceC4922ooOo0ooOo0Arr.length; i5++) {
            int i6 = iArr[i5];
            ooo00Ooo00Arr[i5] = new Ooo00Ooo00((OoOoOOoOoO[]) AbstractC6462OooOoOooOo.m17655oO0OOoO0OO(ooOoOOoOoOArr[i5], i6));
            iArr2[i5] = (int[][]) AbstractC6462OooOoOooOo.m17655oO0OOoO0OO(iArr2[i5], i6);
            strArr[i5] = interfaceC4922ooOo0ooOo0Arr[i5].getName();
            iArr3[i5] = interfaceC4922ooOo0ooOo0Arr[i5].getTrackType();
        }
        oOooOoOooO oooooooooo = new oOooOoOooO(strArr, iArr3, ooo00Ooo00Arr, iArrM2433O0o00O0o00, iArr2, new Ooo00Ooo00((OoOoOOoOoO[]) AbstractC6462OooOoOooOo.m17655oO0OOoO0OO(ooOoOOoOoOArr[interfaceC4922ooOo0ooOo0Arr.length], iArr[interfaceC4922ooOo0ooOo0Arr.length])));
        Pair pairMo2320O0o0OO0o0O = mo2320O0o0OO0o0O(oooooooooo, iArr2, iArrM2433O0o00O0o00, c4936oOooooOooo, abstractC4930oooooooooo);
        return new C1179OoO0OoO0((C4921ooOOooOO[]) pairMo2320O0o0OO0o0O.first, (O0ooO0oo[]) pairMo2320O0o0OO0o0O.second, Oo0o0Oo0o0.m2503oOooOoOooO(oooooooooo, (OOo0OOo0[]) pairMo2320O0o0OO0o0O.second), oooooooooo);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public abstract Pair mo2320O0o0OO0o0O(oOooOoOooO oooooooooo, int[][][] iArr, int[] iArr2, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, AbstractC4930oooooooooo abstractC4930oooooooooo);
}
