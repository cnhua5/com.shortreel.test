package p229o0oo0o0oo0;

import p222o0oO0o0oO0.oOooOoOooO;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

/* renamed from: o0oo0ǅo0oo0࣪ǅ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOoOoOoO extends AbstractC6435oOooOoOooO {
    public oOoOoOoO(Object obj, O0O0oO0O0o o0O0oO0O0o, AbstractC6435oOooOoOooO.oOoOoOoO oooooooo, Throwable th) {
        super(obj, o0O0oO0O0o, oooooooo, th, true);
    }

    public void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f17557oOOoooOOoo) {
                    return;
                }
                Object objM7192O00ooO00oo = this.f17554O000oO000o.m7192O00ooO00oo();
                oOooOoOooO.m17241O0oooO0ooo("FinalizerCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f17554O000oO000o)), objM7192O00ooO00oo == null ? null : objM7192O00ooO00oo.getClass().getName());
                this.f17554O000oO000o.m7194oOOoooOOoo();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // p229o0oo0o0oo0.AbstractC6435oOooOoOooO, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p229o0oo0o0oo0.AbstractC6435oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public AbstractC6435oOooOoOooO clone() {
        return this;
    }
}
