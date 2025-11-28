package p162OooooOoooo;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p126OoO0OOoO0O.oOOoooOOoo;
import p127OoO0oOoO0o.OOo0OOo0;
import p147Ooo0OOoo0O.O00ooO00oo;

/* renamed from: OooooƞOooooלƞ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public final class oOoOoOoO implements O000oO000o {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O000oO000o f4693oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOOoooOOoo f4694oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O000oO000o f4695oOooooOooo;

    public oOoOoOoO(oOOoooOOoo oooooooooo, O000oO000o o000oO000o, O000oO000o o000oO000o2) {
        this.f4694oOooOoOooO = oooooooooo;
        this.f4695oOooooOooo = o000oO000o;
        this.f4693oOoOoOoO = o000oO000o2;
    }

    @Override // p162OooooOoooo.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public OOo0OOo0 mo4072oOooOoOooO(OOo0OOo0 oOo0OOo0, O0OOoO0OOo o0OOoO0OOo) {
        Drawable drawable = (Drawable) oOo0OOo0.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f4695oOooooOooo.mo4072oOooOoOooO(O00ooO00oo.m3534oOoOoOoO(((BitmapDrawable) drawable).getBitmap(), this.f4694oOooOoOooO), o0OOoO0OOo);
        }
        if (drawable instanceof GifDrawable) {
            return this.f4693oOoOoOoO.mo4072oOooOoOooO(m4078oOooooOooo(oOo0OOo0), o0OOoO0OOo);
        }
        return null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static OOo0OOo0 m4078oOooooOooo(OOo0OOo0 oOo0OOo0) {
        return oOo0OOo0;
    }
}
