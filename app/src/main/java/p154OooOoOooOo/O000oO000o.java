package p154OooOoOooOo;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import p127OoO0oOoO0o.InterfaceC1248O0oo0O0oo0;
import p127OoO0oOoO0o.OOo0OOo0;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: OooOoƛOooOo߰ƛ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class O000oO000o implements OOo0OOo0, InterfaceC1248O0oo0O0oo0 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Drawable f4605oOOoooOOoo;

    public O000oO000o(Drawable drawable) {
        this.f4605oOOoooOOoo = (Drawable) AbstractC6160O0OooO0Ooo.m16100O000oO000o(drawable);
    }

    @Override // p127OoO0oOoO0o.InterfaceC1248O0oo0O0oo0
    public void initialize() {
        Drawable drawable = this.f4605oOOoooOOoo;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof GifDrawable) {
            ((GifDrawable) drawable).m6845O000oO000o().prepareToDraw();
        }
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Drawable get() {
        Drawable.ConstantState constantState = this.f4605oOOoooOOoo.getConstantState();
        return constantState == null ? this.f4605oOOoooOOoo : constantState.newDrawable();
    }
}
