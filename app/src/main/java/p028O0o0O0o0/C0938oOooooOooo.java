package p028O0o0O0o0;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import p286oOoooOoo.C6559oOoOoOoO;
import p286oOoooOoo.O0O0oO0O0o;
import p286oOoooOoo.O0Oo0O0Oo0;
import p286oOoooOoo.oOOoooOOoo;

/* renamed from: O0o0ʩO0o0ʎʩ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C0938oOooooOooo implements O0Oo0O0Oo0 {
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ Object m521oOooooOooo(String str, C6559oOoOoOoO c6559oOoOoOoO, oOOoooOOoo oooooooooo) {
        try {
            oOoOoOoO.m520oOooooOooo(str);
            return c6559oOoOoOoO.m18307O0OOoO0OOo().mo85oOooOoOooO(oooooooooo);
        } finally {
            oOoOoOoO.m519oOooOoOooO();
        }
    }

    @Override // p286oOoooOoo.O0Oo0O0Oo0
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public List mo522oOooOoOooO(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final C6559oOoOoOoO c6559oOoOoOoOM18314O0ooO0oo : componentRegistrar.getComponents()) {
            final String strM18308O0Oo0O0Oo0 = c6559oOoOoOoOM18314O0ooO0oo.m18308O0Oo0O0Oo0();
            if (strM18308O0Oo0O0Oo0 != null) {
                c6559oOoOoOoOM18314O0ooO0oo = c6559oOoOoOoOM18314O0ooO0oo.m18314O0ooO0oo(new O0O0oO0O0o() { // from class: O0o0ʩO0o0ʎʩ.oOooOęoOooOၑę
                    @Override // p286oOoooOoo.O0O0oO0O0o
                    /* renamed from: oOooOęoOooOၑę */
                    public final Object mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                        return C0938oOooooOooo.m521oOooooOooo(strM18308O0Oo0O0Oo0, c6559oOoOoOoOM18314O0ooO0oo, oooooooooo);
                    }
                });
            }
            arrayList.add(c6559oOoOoOoOM18314O0ooO0oo);
        }
        return arrayList;
    }
}
