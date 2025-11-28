package p091OOoOOOoO;

import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.oOoOoOoO;
import p322ooOoooOo.oOooOoOooO;

/* renamed from: OOoOΏOOoOဤΏ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C1124oOooOoOooO extends AtomicReference implements oOoOoOoO {
    private static final long serialVersionUID = 5718521705281392066L;

    public C1124oOooOoOooO(p079OOOoOOOo.oOoOoOoO oooooooo) {
        super(oooooooo);
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public void dispose() {
        p079OOOoOOOo.oOoOoOoO oooooooo;
        if (get() == null || (oooooooo = (p079OOOoOOOo.oOoOoOoO) getAndSet(null)) == null) {
            return;
        }
        try {
            oooooooo.cancel();
        } catch (Throwable th) {
            oOooOoOooO.m19025oOooooOooo(th);
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
        }
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public boolean isDisposed() {
        return get() == null;
    }
}
