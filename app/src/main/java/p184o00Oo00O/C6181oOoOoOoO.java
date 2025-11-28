package p184o00Oo00O;

import android.os.Bundle;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: o00Oɝo00Oඉɝ.oOoOŞoOoO๓Ş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6181oOoOoOoO implements InterfaceC4777O0OooO0Ooo {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final C6181oOoOoOoO f16365O0Oo0O0Oo0 = new C6181oOoOoOoO(1, 2, 3, null);

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final String f16366O0OooO0Ooo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final String f16367O0o00O0o00 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final String f16368O0o0OO0o0O = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(2);

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final String f16369O0o0oO0o0o = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(3);

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f16370O0oO0O0oO0 = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: o00Oɝo00Oඉɝ.oOoooĚoOoooюĚ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return C6181oOoOoOoO.m16284oOooOoOooO(bundle);
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f16371O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f16372O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final byte[] f16373O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f16374O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f16375oOOoooOOoo;

    public C6181oOoOoOoO(int i, int i2, int i3, byte[] bArr) {
        this.f16375oOOoooOOoo = i;
        this.f16371O000oO000o = i2;
        this.f16372O00ooO00oo = i3;
        this.f16373O0O0oO0O0o = bArr;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m16283oOoOoOoO(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 16) {
            return 6;
        }
        if (i != 18) {
            return (i == 6 || i == 7) ? 3 : -1;
        }
        return 7;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ C6181oOoOoOoO m16284oOooOoOooO(Bundle bundle) {
        return new C6181oOoOoOoO(bundle.getInt(f16366O0OooO0Ooo, -1), bundle.getInt(f16367O0o00O0o00, -1), bundle.getInt(f16368O0o0OO0o0O, -1), bundle.getByteArray(f16369O0o0oO0o0o));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m16285oOooooOooo(int i) {
        if (i == 1) {
            return 1;
        }
        if (i != 9) {
            return (i == 4 || i == 5 || i == 6 || i == 7) ? 2 : -1;
        }
        return 6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6181oOoOoOoO.class == obj.getClass()) {
            C6181oOoOoOoO c6181oOoOoOoO = (C6181oOoOoOoO) obj;
            if (this.f16375oOOoooOOoo == c6181oOoOoOoO.f16375oOOoooOOoo && this.f16371O000oO000o == c6181oOoOoOoO.f16371O000oO000o && this.f16372O00ooO00oo == c6181oOoOoOoO.f16372O00ooO00oo && Arrays.equals(this.f16373O0O0oO0O0o, c6181oOoOoOoO.f16373O0O0oO0O0o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f16374O0OOoO0OOo == 0) {
            this.f16374O0OOoO0OOo = ((((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f16375oOOoooOOoo) * 31) + this.f16371O000oO000o) * 31) + this.f16372O00ooO00oo) * 31) + Arrays.hashCode(this.f16373O0O0oO0O0o);
        }
        return this.f16374O0OOoO0OOo;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f16366O0OooO0Ooo, this.f16375oOOoooOOoo);
        bundle.putInt(f16367O0o00O0o00, this.f16371O000oO000o);
        bundle.putInt(f16368O0o0OO0o0O, this.f16372O00ooO00oo);
        bundle.putByteArray(f16369O0o0oO0o0o, this.f16373O0O0oO0O0o);
        return bundle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(this.f16375oOOoooOOoo);
        sb.append(", ");
        sb.append(this.f16371O000oO000o);
        sb.append(", ");
        sb.append(this.f16372O00ooO00oo);
        sb.append(", ");
        sb.append(this.f16373O0O0oO0O0o != null);
        sb.append(")");
        return sb.toString();
    }
}
