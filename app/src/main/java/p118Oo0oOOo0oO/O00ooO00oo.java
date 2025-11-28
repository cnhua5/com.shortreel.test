package p118Oo0oOOo0oO;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p127OoO0oOoO0o.OOo0OOo0;

/* renamed from: Oo0oOƆOo0oOࡂƆ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes3.dex */
public class O00ooO00oo implements InterfaceC1194O0o0OO0o0O {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Collection f3206oOooooOooo;

    public O00ooO00oo(InterfaceC1194O0o0OO0o0O... interfaceC1194O0o0OO0o0OArr) {
        if (interfaceC1194O0o0OO0o0OArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f3206oOooooOooo = Arrays.asList(interfaceC1194O0o0OO0o0OArr);
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public boolean equals(Object obj) {
        if (obj instanceof O00ooO00oo) {
            return this.f3206oOooooOooo.equals(((O00ooO00oo) obj).f3206oOooooOooo);
        }
        return false;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public int hashCode() {
        return this.f3206oOooooOooo.hashCode();
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public void mo2618oOooOoOooO(MessageDigest messageDigest) {
        Iterator it = this.f3206oOooooOooo.iterator();
        while (it.hasNext()) {
            ((InterfaceC1194O0o0OO0o0O) it.next()).mo2618oOooOoOooO(messageDigest);
        }
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1194O0o0OO0o0O
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public OOo0OOo0 mo2619oOooooOooo(Context context, OOo0OOo0 oOo0OOo0, int i, int i2) {
        Iterator it = this.f3206oOooooOooo.iterator();
        OOo0OOo0 oOo0OOo02 = oOo0OOo0;
        while (it.hasNext()) {
            OOo0OOo0 oOo0OOo0Mo2619oOooooOooo = ((InterfaceC1194O0o0OO0o0O) it.next()).mo2619oOooooOooo(context, oOo0OOo02, i, i2);
            if (oOo0OOo02 != null && !oOo0OOo02.equals(oOo0OOo0) && !oOo0OOo02.equals(oOo0OOo0Mo2619oOooooOooo)) {
                oOo0OOo02.recycle();
            }
            oOo0OOo02 = oOo0OOo0Mo2619oOooooOooo;
        }
        return oOo0OOo02;
    }
}
