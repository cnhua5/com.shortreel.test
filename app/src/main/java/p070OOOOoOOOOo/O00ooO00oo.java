package p070OOOOoOOOOo;

/* renamed from: OOOOoΊOOOOoඋΊ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O00ooO00oo extends O000oO000o {
    private static final long serialVersionUID = -8219729196779211169L;

    public O00ooO00oo(Runnable runnable) {
        super(runnable);
    }

    @Override // p070OOOOoOOOOo.O000oO000o
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo1516oOooOoOooO(Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + isDisposed() + ", " + get() + ")";
    }
}
