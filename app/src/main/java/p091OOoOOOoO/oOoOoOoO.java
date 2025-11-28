package p091OOoOOOoO;

import io.reactivex.rxjava3.operators.InterfaceC5935oOooooOooo;

/* renamed from: OOoOΏOOoOဤΏ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes8.dex */
public enum oOoOoOoO implements InterfaceC5935oOooooOooo {
    INSTANCE,
    NEVER;

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public boolean isEmpty() {
        return true;
    }

    @Override // io.reactivex.rxjava3.operators.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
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

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public void clear() {
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public void dispose() {
    }
}
