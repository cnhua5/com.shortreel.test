package p286oOoooOoo;

import p233o0ooo0oo.InterfaceC6468oOooooOooo;

/* renamed from: oOooɪoOooӒɪ.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes5.dex */
public class OOOoOOOo implements InterfaceC6468oOooooOooo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final Object f18346oOoOoOoO = new Object();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public volatile Object f18347oOooOoOooO = f18346oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public volatile InterfaceC6468oOooooOooo f18348oOooooOooo;

    public OOOoOOOo(InterfaceC6468oOooooOooo interfaceC6468oOooooOooo) {
        this.f18348oOooooOooo = interfaceC6468oOooooOooo;
    }

    @Override // p233o0ooo0oo.InterfaceC6468oOooooOooo
    public Object get() {
        Object obj;
        Object obj2 = this.f18347oOooOoOooO;
        Object obj3 = f18346oOoOoOoO;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f18347oOooOoOooO;
                if (obj == obj3) {
                    obj = this.f18348oOooooOooo.get();
                    this.f18347oOooOoOooO = obj;
                    this.f18348oOooooOooo = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
