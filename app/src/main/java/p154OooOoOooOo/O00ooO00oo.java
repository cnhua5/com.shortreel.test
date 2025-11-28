package p154OooOoOooOo;

import android.graphics.drawable.Drawable;
import p127OoO0oOoO0o.OOo0OOo0;

/* renamed from: OooOoƛOooOo߰ƛ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O00ooO00oo extends O000oO000o {
    public O00ooO00oo(Drawable drawable) {
        super(drawable);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static OOo0OOo0 m3967oOoOoOoO(Drawable drawable) {
        if (drawable != null) {
            return new O00ooO00oo(drawable);
        }
        return null;
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public int getSize() {
        return Math.max(1, this.f4605oOOoooOOoo.getIntrinsicWidth() * this.f4605oOOoooOOoo.getIntrinsicHeight() * 4);
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    /* renamed from: oOooOęoOooOၑę */
    public Class mo3026oOooOoOooO() {
        return this.f4605oOOoooOOoo.getClass();
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public void recycle() {
    }
}
