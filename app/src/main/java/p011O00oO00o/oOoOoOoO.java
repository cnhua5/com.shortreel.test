package p011O00oO00o;

import java.util.Iterator;
import java.util.Set;
import p286oOoooOoo.C6553O0oo0O0oo0;
import p286oOoooOoo.C6559oOoOoOoO;
import p286oOoooOoo.O0O0oO0O0o;
import p286oOoooOoo.oOOoooOOoo;

/* renamed from: O00oʣO00oखʣ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOoOoOoO implements O0Oo0O0Oo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f80oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOOoooOOoo f81oOooooOooo;

    public oOoOoOoO(Set set, oOOoooOOoo oooooooooo) {
        this.f80oOooOoOooO = m92oOoOoOoO(set);
        this.f81oOooooOooo = oooooooooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String m92oOoOoOoO(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            O00ooO00oo o00ooO00oo = (O00ooO00oo) it.next();
            sb.append(o00ooO00oo.mo84oOooooOooo());
            sb.append('/');
            sb.append(o00ooO00oo.mo83oOoOoOoO());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ O0Oo0O0Oo0 m93oOooOoOooO(oOOoooOOoo oooooooooo) {
        return new oOoOoOoO(oooooooooo.m18296oOooooOooo(O00ooO00oo.class), oOOoooOOoo.m90oOooOoOooO());
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C6559oOoOoOoO m94oOooooOooo() {
        return C6559oOoOoOoO.m18303oOoOoOoO(O0Oo0O0Oo0.class).m18323oOooooOooo(C6553O0oo0O0oo0.m18263O0o0oO0o0o(O00ooO00oo.class)).m18316O000oO000o(new O0O0oO0O0o() { // from class: O00oʣO00oखʣ.oOoooĚoOoooюĚ
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOooOęoOooOၑę */
            public final Object mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                return oOoOoOoO.m93oOooOoOooO(oooooooooo);
            }
        }).m18322oOoOoOoO();
    }

    @Override // p011O00oO00o.O0Oo0O0Oo0
    public String getUserAgent() {
        if (this.f81oOooooOooo.m91oOooooOooo().isEmpty()) {
            return this.f80oOooOoOooO;
        }
        return this.f80oOooOoOooO + ' ' + m92oOoOoOoO(this.f81oOooooOooo.m91oOooooOooo());
    }
}
