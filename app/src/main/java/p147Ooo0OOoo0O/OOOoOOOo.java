package p147Ooo0OOoo0O;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import java.security.MessageDigest;
import p118Oo0oOOo0oO.InterfaceC1194O0o0OO0o0O;
import p126OoO0OOoO0O.oOOoooOOoo;
import p127OoO0oOoO0o.OOo0OOo0;

/* renamed from: Ooo0OƗOoo0OઘƗ.OOOoźOOOoօź */
/* loaded from: classes3.dex */
public class OOOoOOOo implements InterfaceC1194O0o0OO0o0O {

    /* renamed from: oOoOŞoOoO๓Ş */
    public final boolean f4283oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final InterfaceC1194O0o0OO0o0O f4284oOooooOooo;

    public OOOoOOOo(InterfaceC1194O0o0OO0o0O interfaceC1194O0o0OO0o0O, boolean z) {
        this.f4284oOooooOooo = interfaceC1194O0o0OO0o0O;
        this.f4283oOoOoOoO = z;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public boolean equals(Object obj) {
        if (obj instanceof OOOoOOOo) {
            return this.f4284oOooooOooo.equals(((OOOoOOOo) obj).f4284oOooooOooo);
        }
        return false;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public int hashCode() {
        return this.f4284oOooooOooo.hashCode();
    }

    /* renamed from: oOOooşoOOooವş */
    public final OOo0OOo0 m3579oOOoooOOoo(Context context, OOo0OOo0 oOo0OOo0) {
        return C1355OoO0oOoO0o.m3617oOoOoOoO(context.getResources(), oOo0OOo0);
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public void mo2618oOooOoOooO(MessageDigest messageDigest) {
        this.f4284oOooooOooo.mo2618oOooOoOooO(messageDigest);
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1194O0o0OO0o0O
    /* renamed from: oOoooĚoOoooюĚ */
    public OOo0OOo0 mo2619oOooooOooo(Context context, OOo0OOo0 oOo0OOo0, int i, int i2) {
        oOOoooOOoo ooooooooooM6904O00ooO00oo = ComponentCallbacks2C2758oOooooOooo.m6901oOoOoOoO(context).m6904O00ooO00oo();
        Drawable drawable = (Drawable) oOo0OOo0.get();
        OOo0OOo0 oOo0OOo0M3549oOooOoOooO = AbstractC1348O0oooO0ooo.m3549oOooOoOooO(ooooooooooM6904O00ooO00oo, drawable, i, i2);
        if (oOo0OOo0M3549oOooOoOooO != null) {
            OOo0OOo0 oOo0OOo0Mo2619oOooooOooo = this.f4284oOooooOooo.mo2619oOooooOooo(context, oOo0OOo0M3549oOooOoOooO, i, i2);
            if (!oOo0OOo0Mo2619oOooooOooo.equals(oOo0OOo0M3549oOooOoOooO)) {
                return m3579oOOoooOOoo(context, oOo0OOo0Mo2619oOooooOooo);
            }
            oOo0OOo0Mo2619oOooooOooo.recycle();
            return oOo0OOo0;
        }
        if (!this.f4283oOoOoOoO) {
            return oOo0OOo0;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public InterfaceC1194O0o0OO0o0O m3580oOoOoOoO() {
        return this;
    }
}
