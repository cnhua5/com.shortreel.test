package p212o0Ooo0Oo;

import java.util.ArrayList;
import java.util.List;

/* renamed from: o0OoΥo0OoࢍΥ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O0Oo0O0Oo0 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final List f17252oOOoooOOoo = new ArrayList();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public O0Oo0O0Oo0 f17253oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Object f17254oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public C6383O0oOoO0oOo f17255oOooooOooo;

    public O0Oo0O0Oo0(Object obj, C6383O0oOoO0oOo c6383O0oOoO0oOo) {
        this.f17254oOooOoOooO = obj;
        this.f17255oOooooOooo = c6383O0oOoO0oOo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O0Oo0O0Oo0 m16968oOooOoOooO(C6383O0oOoO0oOo c6383O0oOoO0oOo, Object obj) {
        List list = f17252oOOoooOOoo;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new O0Oo0O0Oo0(obj, c6383O0oOoO0oOo);
                }
                O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) list.remove(size - 1);
                o0Oo0O0Oo0.f17254oOooOoOooO = obj;
                o0Oo0O0Oo0.f17255oOooooOooo = c6383O0oOoO0oOo;
                o0Oo0O0Oo0.f17253oOoOoOoO = null;
                return o0Oo0O0Oo0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m16969oOooooOooo(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        o0Oo0O0Oo0.f17254oOooOoOooO = null;
        o0Oo0O0Oo0.f17255oOooooOooo = null;
        o0Oo0O0Oo0.f17253oOoOoOoO = null;
        List list = f17252oOOoooOOoo;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(o0Oo0O0Oo0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
