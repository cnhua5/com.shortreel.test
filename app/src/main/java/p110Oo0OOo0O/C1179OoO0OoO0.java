package p110Oo0OOo0O;

import com.google.android.exoplayer2.C4921ooOOooOO;
import com.google.android.exoplayer2.O0oO0o;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: Oo0OɗOo0Oકɗ.OoO0ƊOoO0јƊ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1179OoO0OoO0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Object f3077O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O0oO0o f3078oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O0ooO0oo[] f3079oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f3080oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C4921ooOOooOO[] f3081oOooooOooo;

    public C1179OoO0OoO0(C4921ooOOooOO[] c4921ooOOooOOArr, O0ooO0oo[] o0ooO0ooArr, O0oO0o o0oO0o, Object obj) {
        this.f3081oOooooOooo = c4921ooOOooOOArr;
        this.f3079oOoOoOoO = (O0ooO0oo[]) o0ooO0ooArr.clone();
        this.f3078oOOoooOOoo = o0oO0o;
        this.f3077O000oO000o = obj;
        this.f3080oOooOoOooO = c4921ooOOooOOArr.length;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m2508oOoOoOoO(int i) {
        return this.f3081oOooooOooo[i] != null;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean m2509oOooOoOooO(C1179OoO0OoO0 c1179OoO0OoO0) {
        if (c1179OoO0OoO0 == null || c1179OoO0OoO0.f3079oOoOoOoO.length != this.f3079oOoOoOoO.length) {
            return false;
        }
        for (int i = 0; i < this.f3079oOoOoOoO.length; i++) {
            if (!m2510oOooooOooo(c1179OoO0OoO0, i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m2510oOooooOooo(C1179OoO0OoO0 c1179OoO0OoO0, int i) {
        return c1179OoO0OoO0 != null && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f3081oOooooOooo[i], c1179OoO0OoO0.f3081oOooooOooo[i]) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f3079oOoOoOoO[i], c1179OoO0OoO0.f3079oOoOoOoO[i]);
    }
}
