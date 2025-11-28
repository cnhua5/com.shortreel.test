package p212o0Ooo0Oo;

import java.lang.reflect.InvocationTargetException;

/* renamed from: o0OoΥo0OoࢍΥ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class RunnableC6385oOooOoOooO implements Runnable, O0o00O0o00 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOoOoOoO f17325O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C6378O0OooO0Ooo f17326oOOoooOOoo = new C6378O0OooO0Ooo();

    public RunnableC6385oOooOoOooO(oOoOoOoO oooooooo) {
        this.f17325O000oO000o = oooooooo;
    }

    @Override // p212o0Ooo0Oo.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę */
    public void mo16962oOooOoOooO(C6383O0oOoO0oOo c6383O0oOoO0oOo, Object obj) {
        this.f17326oOOoooOOoo.m16971oOooOoOooO(O0Oo0O0Oo0.m16968oOooOoOooO(c6383O0oOoO0oOo, obj));
        this.f17325O000oO000o.m17008oOOoooOOoo().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        O0Oo0O0Oo0 o0Oo0O0Oo0M16972oOooooOooo = this.f17326oOOoooOOoo.m16972oOooooOooo();
        if (o0Oo0O0Oo0M16972oOooooOooo == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f17325O000oO000o.m16993O0O0oO0O0o(o0Oo0O0Oo0M16972oOooooOooo);
    }
}
