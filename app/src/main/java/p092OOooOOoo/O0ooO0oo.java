package p092OOooOOoo;

import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OOooȹOOooપȹ.O0ooŵO0ooॷŵ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0ooO0oo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f2579O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long[] f2580O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int[] f2581O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final long f2582O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int[] f2583oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long[] f2584oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C1131O0oOOO0oOO f2585oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f2586oOooooOooo;

    public O0ooO0oo(C1131O0oOOO0oOO c1131O0oOOO0oOO, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(iArr.length == jArr2.length);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(jArr.length == jArr2.length);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(iArr2.length == jArr2.length);
        this.f2585oOooOoOooO = c1131O0oOOO0oOO;
        this.f2584oOoOoOoO = jArr;
        this.f2583oOOoooOOoo = iArr;
        this.f2579O000oO000o = i;
        this.f2580O00ooO00oo = jArr2;
        this.f2581O0O0oO0O0o = iArr2;
        this.f2582O0OOoO0OOo = j;
        this.f2586oOooooOooo = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int m2015oOooOoOooO(long j) {
        for (int iM17588O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17588O0Oo0O0Oo0(this.f2580O00ooO00oo, j, true, false); iM17588O0Oo0O0Oo0 >= 0; iM17588O0Oo0O0Oo0--) {
            if ((this.f2581O0O0oO0O0o[iM17588O0Oo0O0Oo0] & 1) != 0) {
                return iM17588O0Oo0O0Oo0;
            }
        }
        return -1;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m2016oOooooOooo(long j) {
        for (int iM17584O000oO000o = AbstractC6462OooOoOooOo.m17584O000oO000o(this.f2580O00ooO00oo, j, true, false); iM17584O000oO000o < this.f2580O00ooO00oo.length; iM17584O000oO000o++) {
            if ((this.f2581O0O0oO0O0o[iM17584O000oO000o] & 1) != 0) {
                return iM17584O000oO000o;
            }
        }
        return -1;
    }
}
