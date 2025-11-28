package p081OOo0OOo0;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import p081OOo0OOo0.C1101O0o0OO0o0O;

/* renamed from: OOo0ŻOOo0૭Ż.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1107oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public float[] f2225O000oO000o = null;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f2226oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public float f2227oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public float f2228oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public float f2229oOooooOooo;

    public C1107oOooooOooo(float f, float f2, float f3, int i) {
        this.f2228oOooOoOooO = f;
        this.f2229oOooooOooo = f2;
        this.f2227oOoOoOoO = f3;
        this.f2226oOOoooOOoo = i;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int m1720O000oO000o() {
        return this.f2226oOOoooOOoo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float m1721O00ooO00oo() {
        return this.f2229oOooooOooo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float m1722O0O0oO0O0o() {
        return this.f2227oOoOoOoO;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public float m1723O0OOoO0OOo() {
        return this.f2228oOooOoOooO;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m1724O0Oo0O0Oo0(int i) {
        this.f2226oOOoooOOoo = Color.argb(Math.round((Color.alpha(this.f2226oOOoooOOoo) * AbstractC1100O0OooO0Ooo.m1666oOoOoOoO(i, 0, 255)) / 255.0f), Color.red(this.f2226oOOoooOOoo), Color.green(this.f2226oOOoooOOoo), Color.blue(this.f2226oOOoooOOoo));
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean m1725O0OooO0Ooo(C1107oOooooOooo c1107oOooooOooo) {
        return this.f2228oOooOoOooO == c1107oOooooOooo.f2228oOooOoOooO && this.f2229oOooooOooo == c1107oOooooOooo.f2229oOooooOooo && this.f2227oOoOoOoO == c1107oOooooOooo.f2227oOoOoOoO && this.f2226oOOoooOOoo == c1107oOooooOooo.f2226oOOoooOOoo;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m1726O0o00O0o00(Matrix matrix) {
        if (this.f2225O000oO000o == null) {
            this.f2225O000oO000o = new float[2];
        }
        float[] fArr = this.f2225O000oO000o;
        fArr[0] = this.f2229oOooooOooo;
        fArr[1] = this.f2227oOoOoOoO;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f2225O000oO000o;
        this.f2229oOooooOooo = fArr2[0];
        this.f2227oOoOoOoO = fArr2[1];
        this.f2228oOooOoOooO = matrix.mapRadius(this.f2228oOooOoOooO);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m1727oOOoooOOoo(int i, Paint paint) {
        int iM1694O0o0OO0o0O = AbstractC1103O0o0oO0o0o.m1694O0o0OO0o0O(Color.alpha(this.f2226oOOoooOOoo), AbstractC1100O0OooO0Ooo.m1666oOoOoOoO(i, 0, 255));
        if (iM1694O0o0OO0o0O <= 0) {
            paint.clearShadowLayer();
        } else {
            paint.setShadowLayer(Math.max(this.f2228oOooOoOooO, Float.MIN_VALUE), this.f2229oOooooOooo, this.f2227oOoOoOoO, Color.argb(iM1694O0o0OO0o0O, Color.red(this.f2226oOOoooOOoo), Color.green(this.f2226oOOoooOOoo), Color.blue(this.f2226oOOoooOOoo)));
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m1728oOoOoOoO(int i, C1101O0o0OO0o0O.oOooOoOooO oooooooooo) {
        C1107oOooooOooo c1107oOooooOooo = new C1107oOooooOooo(this);
        oooooooooo.f2206oOOoooOOoo = c1107oOooooOooo;
        c1107oOooooOooo.m1724O0Oo0O0Oo0(i);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m1729oOooOoOooO(C1101O0o0OO0o0O.oOooOoOooO oooooooooo) {
        if (Color.alpha(this.f2226oOOoooOOoo) > 0) {
            oooooooooo.f2206oOOoooOOoo = this;
        } else {
            oooooooooo.f2206oOOoooOOoo = null;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m1730oOooooOooo(Paint paint) {
        if (Color.alpha(this.f2226oOOoooOOoo) > 0) {
            paint.setShadowLayer(Math.max(this.f2228oOooOoOooO, Float.MIN_VALUE), this.f2229oOooooOooo, this.f2227oOoOoOoO, this.f2226oOOoooOOoo);
        } else {
            paint.clearShadowLayer();
        }
    }

    public C1107oOooooOooo(C1107oOooooOooo c1107oOooooOooo) {
        this.f2228oOooOoOooO = 0.0f;
        this.f2229oOooooOooo = 0.0f;
        this.f2227oOoOoOoO = 0.0f;
        this.f2226oOOoooOOoo = 0;
        this.f2228oOooOoOooO = c1107oOooooOooo.f2228oOooOoOooO;
        this.f2229oOooooOooo = c1107oOooooOooo.f2229oOooooOooo;
        this.f2227oOoOoOoO = c1107oOooooOooo.f2227oOoOoOoO;
        this.f2226oOOoooOOoo = c1107oOooooOooo.f2226oOOoooOOoo;
    }
}
