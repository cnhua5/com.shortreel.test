package p163OoooOooo;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.security.MessageDigest;
import p118Oo0oOOo0oO.InterfaceC1194O0o0OO0o0O;
import p127OoO0oOoO0o.OOo0OOo0;
import p147Ooo0OOoo0O.O00ooO00oo;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: OoooƝOoooैƝ.O000oŠO000o͗Š */
/* loaded from: classes3.dex */
public class O000oO000o implements InterfaceC1194O0o0OO0o0O {

    /* renamed from: oOoooĚoOoooюĚ */
    public final InterfaceC1194O0o0OO0o0O f4699oOooooOooo;

    public O000oO000o(InterfaceC1194O0o0OO0o0O interfaceC1194O0o0OO0o0O) {
        this.f4699oOooooOooo = (InterfaceC1194O0o0OO0o0O) AbstractC6160O0OooO0Ooo.m16100O000oO000o(interfaceC1194O0o0OO0o0O);
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public boolean equals(Object obj) {
        if (obj instanceof O000oO000o) {
            return this.f4699oOooooOooo.equals(((O000oO000o) obj).f4699oOooooOooo);
        }
        return false;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public int hashCode() {
        return this.f4699oOooooOooo.hashCode();
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public void mo2618oOooOoOooO(MessageDigest messageDigest) {
        this.f4699oOooooOooo.mo2618oOooOoOooO(messageDigest);
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1194O0o0OO0o0O
    /* renamed from: oOoooĚoOoooюĚ */
    public OOo0OOo0 mo2619oOooooOooo(Context context, OOo0OOo0 oOo0OOo0, int i, int i2) {
        GifDrawable gifDrawable = (GifDrawable) oOo0OOo0.get();
        OOo0OOo0 o00ooO00oo = new O00ooO00oo(gifDrawable.m6845O000oO000o(), ComponentCallbacks2C2758oOooooOooo.m6901oOoOoOoO(context).m6904O00ooO00oo());
        OOo0OOo0 oOo0OOo0Mo2619oOooooOooo = this.f4699oOooooOooo.mo2619oOooooOooo(context, o00ooO00oo, i, i2);
        if (!o00ooO00oo.equals(oOo0OOo0Mo2619oOooooOooo)) {
            o00ooO00oo.recycle();
        }
        gifDrawable.m6852O0o0oO0o0o(this.f4699oOooooOooo, (Bitmap) oOo0OOo0Mo2619oOooooOooo.get());
        return oOo0OOo0;
    }
}
