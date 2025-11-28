package p163OoooOooo;

import com.bumptech.glide.load.resource.gif.GifDrawable;
import p127OoO0oOoO0o.InterfaceC1248O0oo0O0oo0;
import p154OooOoOooOo.O000oO000o;

/* renamed from: OoooƝOoooैƝ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOOoooOOoo extends O000oO000o implements InterfaceC1248O0oo0O0oo0 {
    public oOOoooOOoo(GifDrawable gifDrawable) {
        super(gifDrawable);
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public int getSize() {
        return ((GifDrawable) this.f4605oOOoooOOoo).m6848O0Oo0O0Oo0();
    }

    @Override // p154OooOoOooOo.O000oO000o, p127OoO0oOoO0o.InterfaceC1248O0oo0O0oo0
    public void initialize() {
        ((GifDrawable) this.f4605oOOoooOOoo).m6845O000oO000o().prepareToDraw();
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    /* renamed from: oOooOęoOooOၑę */
    public Class mo3026oOooOoOooO() {
        return GifDrawable.class;
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public void recycle() {
        ((GifDrawable) this.f4605oOOoooOOoo).stop();
        ((GifDrawable) this.f4605oOOoooOOoo).m6850O0o00O0o00();
    }
}
