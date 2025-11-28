package p184o00Oo00O;

import android.os.Bundle;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: o00Oɝo00Oඉɝ.Oo0OOƂOo0OOஐƂ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Oo0OOOo0OO implements InterfaceC4777O0OooO0Ooo {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final Oo0OOOo0OO f16352O0OOoO0OOo = new Oo0OOOo0OO(0, 0);

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final String f16353O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final String f16354O0OooO0Ooo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final String f16355O0o00O0o00 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(2);

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final String f16356O0o0OO0o0O = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(3);

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f16357O0o0oO0o0o = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: o00Oɝo00Oඉɝ.Oo00oƀOo00oરƀ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return Oo0OOOo0OO.m16281oOooOoOooO(bundle);
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f16358O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f16359O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final float f16360O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f16361oOOoooOOoo;

    public Oo0OOOo0OO(int i, int i2) {
        this(i, i2, 0, 1.0f);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ Oo0OOOo0OO m16281oOooOoOooO(Bundle bundle) {
        return new Oo0OOOo0OO(bundle.getInt(f16353O0Oo0O0Oo0, 0), bundle.getInt(f16354O0OooO0Ooo, 0), bundle.getInt(f16355O0o00O0o00, 0), bundle.getFloat(f16356O0o0OO0o0O, 1.0f));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Oo0OOOo0OO) {
            Oo0OOOo0OO oo0OOOo0OO = (Oo0OOOo0OO) obj;
            if (this.f16361oOOoooOOoo == oo0OOOo0OO.f16361oOOoooOOoo && this.f16358O000oO000o == oo0OOOo0OO.f16358O000oO000o && this.f16359O00ooO00oo == oo0OOOo0OO.f16359O00ooO00oo && this.f16360O0O0oO0O0o == oo0OOOo0OO.f16360O0O0oO0O0o) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((217 + this.f16361oOOoooOOoo) * 31) + this.f16358O000oO000o) * 31) + this.f16359O00ooO00oo) * 31) + Float.floatToRawIntBits(this.f16360O0O0oO0O0o);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f16353O0Oo0O0Oo0, this.f16361oOOoooOOoo);
        bundle.putInt(f16354O0OooO0Ooo, this.f16358O000oO000o);
        bundle.putInt(f16355O0o00O0o00, this.f16359O00ooO00oo);
        bundle.putFloat(f16356O0o0OO0o0O, this.f16360O0O0oO0O0o);
        return bundle;
    }

    public Oo0OOOo0OO(int i, int i2, int i3, float f) {
        this.f16361oOOoooOOoo = i;
        this.f16358O000oO000o = i2;
        this.f16359O00ooO00oo = i3;
        this.f16360O0O0oO0O0o = f;
    }
}
