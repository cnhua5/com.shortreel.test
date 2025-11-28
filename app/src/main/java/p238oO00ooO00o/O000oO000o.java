package p238oO00ooO00o;

import java.util.Arrays;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;

/* renamed from: oO00oǏoO00oӊǏ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public class O000oO000o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public oOooOoOooO f17757oOooOoOooO = oOooOoOooO.BITMAP_ONLY;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean f17758oOooooOooo = false;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public float[] f17756oOoOoOoO = null;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f17755oOOoooOOoo = 0;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public float f17749O000oO000o = 0.0f;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f17750O00ooO00oo = 0;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f17751O0O0oO0O0o = 0.0f;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f17752O0OOoO0OOo = false;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f17753O0Oo0O0Oo0 = false;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f17754O0OooO0Ooo = false;

    /* renamed from: oO00oǏoO00oӊǏ.O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO {
        OVERLAY_COLOR,
        BITMAP_ONLY
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int m17719O000oO000o() {
        return this.f17755oOOoooOOoo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float m17720O00ooO00oo() {
        return this.f17751O0O0oO0O0o;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean m17721O0O0oO0O0o() {
        return this.f17753O0Oo0O0Oo0;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean m17722O0OOoO0OOo() {
        return this.f17754O0OooO0Ooo;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean m17723O0Oo0O0Oo0() {
        return this.f17758oOooooOooo;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public oOooOoOooO m17724O0OooO0Ooo() {
        return this.f17757oOooOoOooO;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean m17725O0o00O0o00() {
        return this.f17752O0OOoO0OOo;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public O000oO000o m17726O0o0OO0o0O(int i) {
        this.f17750O00ooO00oo = i;
        return this;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public O000oO000o m17727O0o0oO0o0o(float f) {
        AbstractC6389O0OooO0Ooo.m17032oOooooOooo(f >= 0.0f, "the border width cannot be < 0");
        this.f17749O000oO000o = f;
        return this;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public O000oO000o m17728O0oO0O0oO0(float f, float f2, float f3, float f4) {
        float[] fArrM17732oOOoooOOoo = m17732oOOoooOOoo();
        fArrM17732oOOoooOOoo[1] = f;
        fArrM17732oOOoooOOoo[0] = f;
        fArrM17732oOOoooOOoo[3] = f2;
        fArrM17732oOOoooOOoo[2] = f2;
        fArrM17732oOOoooOOoo[5] = f3;
        fArrM17732oOOoooOOoo[4] = f3;
        fArrM17732oOOoooOOoo[7] = f4;
        fArrM17732oOOoooOOoo[6] = f4;
        return this;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public O000oO000o m17729O0oOOO0oOO(int i) {
        this.f17755oOOoooOOoo = i;
        this.f17757oOooOoOooO = oOooOoOooO.OVERLAY_COLOR;
        return this;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public O000oO000o m17730O0oOoO0oOo(float f) {
        AbstractC6389O0OooO0Ooo.m17032oOooooOooo(f >= 0.0f, "the padding cannot be < 0");
        this.f17751O0O0oO0O0o = f;
        return this;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public O000oO000o m17731O0oo0O0oo0(boolean z) {
        this.f17758oOooooOooo = z;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        O000oO000o o000oO000o = (O000oO000o) obj;
        if (this.f17758oOooooOooo == o000oO000o.f17758oOooooOooo && this.f17755oOOoooOOoo == o000oO000o.f17755oOOoooOOoo && Float.compare(o000oO000o.f17749O000oO000o, this.f17749O000oO000o) == 0 && this.f17750O00ooO00oo == o000oO000o.f17750O00ooO00oo && Float.compare(o000oO000o.f17751O0O0oO0O0o, this.f17751O0O0oO0O0o) == 0 && this.f17757oOooOoOooO == o000oO000o.f17757oOooOoOooO && this.f17752O0OOoO0OOo == o000oO000o.f17752O0OOoO0OOo && this.f17753O0Oo0O0Oo0 == o000oO000o.f17753O0Oo0O0Oo0) {
            return Arrays.equals(this.f17756oOoOoOoO, o000oO000o.f17756oOoOoOoO);
        }
        return false;
    }

    public int hashCode() {
        oOooOoOooO oooooooooo = this.f17757oOooOoOooO;
        int iHashCode = (((oooooooooo != null ? oooooooooo.hashCode() : 0) * 31) + (this.f17758oOooooOooo ? 1 : 0)) * 31;
        float[] fArr = this.f17756oOoOoOoO;
        int iHashCode2 = (((iHashCode + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.f17755oOOoooOOoo) * 31;
        float f = this.f17749O000oO000o;
        int iFloatToIntBits = (((iHashCode2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.f17750O00ooO00oo) * 31;
        float f2 = this.f17751O0O0oO0O0o;
        return ((((iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31) + (this.f17752O0OOoO0OOo ? 1 : 0)) * 31) + (this.f17753O0Oo0O0Oo0 ? 1 : 0);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final float[] m17732oOOoooOOoo() {
        if (this.f17756oOoOoOoO == null) {
            this.f17756oOoOoOoO = new float[8];
        }
        return this.f17756oOoOoOoO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public float[] m17733oOoOoOoO() {
        return this.f17756oOoOoOoO;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int m17734oOooOoOooO() {
        return this.f17750O00ooO00oo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public float m17735oOooooOooo() {
        return this.f17749O000oO000o;
    }
}
