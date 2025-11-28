package p114Oo0OOo0O;

import io.reactivex.rxjava3.operators.oOOoooOOoo;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;

/* renamed from: Oo0OΒOo0O̝Β.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC1187oOooooOooo implements oOOoooOOoo {
    INSTANCE;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m2546oOoOoOoO(Throwable th, InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        interfaceC1197oOooooOooo.onSubscribe(INSTANCE);
        interfaceC1197oOooooOooo.onError(th);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m2547oOooooOooo(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        interfaceC1197oOooooOooo.onSubscribe(INSTANCE);
        interfaceC1197oOooooOooo.onComplete();
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public boolean isEmpty() {
        return true;
    }

    @Override // io.reactivex.rxjava3.operators.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public int mo1892oOooOoOooO(int i) {
        return i & 2;
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public Object poll() {
        return null;
    }

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void request(long j) {
        oOoOoOoO.m2540O00ooO00oo(j);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void cancel() {
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public void clear() {
    }
}
