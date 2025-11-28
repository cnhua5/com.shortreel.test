package p147Ooo0OOoo0O;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import p118Oo0oOOo0oO.InterfaceC1194O0o0OO0o0O;
import p126OoO0OOoO0O.oOOoooOOoo;
import p127OoO0oOoO0o.OOo0OOo0;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: Ooo0OƗOoo0OઘƗ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class O0O0oO0O0o implements InterfaceC1194O0o0OO0o0O {
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public abstract Bitmap mo3536oOoOoOoO(oOOoooOOoo oooooooooo, Bitmap bitmap, int i, int i2);

    @Override // p118Oo0oOOo0oO.InterfaceC1194O0o0OO0o0O
    /* renamed from: oOoooĚoOoooюĚ */
    public final OOo0OOo0 mo2619oOooooOooo(Context context, OOo0OOo0 oOo0OOo0, int i, int i2) {
        if (!O0o00O0o00.m16122OOo0OOo0(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        oOOoooOOoo ooooooooooM6904O00ooO00oo = ComponentCallbacks2C2758oOooooOooo.m6901oOoOoOoO(context).m6904O00ooO00oo();
        Bitmap bitmap = (Bitmap) oOo0OOo0.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapMo3536oOoOoOoO = mo3536oOoOoOoO(ooooooooooM6904O00ooO00oo, bitmap, i, i2);
        return bitmap.equals(bitmapMo3536oOoOoOoO) ? oOo0OOo0 : O00ooO00oo.m3534oOoOoOoO(bitmapMo3536oOoOoOoO, ooooooooooM6904O00ooO00oo);
    }
}
