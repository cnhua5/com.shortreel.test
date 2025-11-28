package p147Ooo0OOoo0O;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p126OoO0OOoO0O.oOOoooOOoo;
import p127OoO0oOoO0o.OOo0OOo0;
import p154OooOoOooOo.O0O0oO0O0o;

/* renamed from: Ooo0OƗOoo0OઘƗ.OoOoƒOoOoतƒ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1358OoOoOoOo implements InterfaceC1193O0OooO0Ooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O0O0oO0O0o f4321oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOOoooOOoo f4322oOooooOooo;

    public C1358OoOoOoOo(O0O0oO0O0o o0O0oO0O0o, oOOoooOOoo oooooooooo) {
        this.f4321oOooOoOooO = o0O0oO0O0o;
        this.f4322oOooooOooo = oooooooooo;
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo2634oOooooOooo(Uri uri, O0OOoO0OOo o0OOoO0OOo) {
        return "android.resource".equals(uri.getScheme());
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public OOo0OOo0 mo2633oOooOoOooO(Uri uri, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        OOo0OOo0 oOo0OOo0Mo2633oOooOoOooO = this.f4321oOooOoOooO.mo2633oOooOoOooO(uri, i, i2, o0OOoO0OOo);
        if (oOo0OOo0Mo2633oOooOoOooO == null) {
            return null;
        }
        return AbstractC1348O0oooO0ooo.m3549oOooOoOooO(this.f4322oOooooOooo, (Drawable) oOo0OOo0Mo2633oOooOoOooO.get(), i, i2);
    }
}
