package p070OOOOoOOOOo;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: OOOOoΊOOOOoඋΊ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class O000oO000o extends AtomicReference implements oOoOoOoO {
    private static final long serialVersionUID = 6537757548749041217L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O000oO000o(Object obj) {
        super(obj);
        Objects.requireNonNull(obj, "value is null");
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public final void dispose() {
        Object andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        mo1516oOooOoOooO(andSet);
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public final boolean isDisposed() {
        return get() == null;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public abstract void mo1516oOooOoOooO(Object obj);
}
