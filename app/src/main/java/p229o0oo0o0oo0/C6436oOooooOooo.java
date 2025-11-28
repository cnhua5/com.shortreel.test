package p229o0oo0o0oo0;

import com.facebook.common.references.SharedReference;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p222o0oO0o0oO0.oOooOoOooO;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

/* renamed from: o0oo0ǅo0oo0࣪ǅ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6436oOooooOooo extends AbstractC6435oOooOoOooO {
    public C6436oOooooOooo(SharedReference sharedReference, AbstractC6435oOooOoOooO.oOoOoOoO oooooooo, Throwable th) {
        super(sharedReference, oooooooo, th);
    }

    public void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f17557oOOoooOOoo) {
                    super.finalize();
                    return;
                }
                Object objM7192O00ooO00oo = this.f17554O000oO000o.m7192O00ooO00oo();
                oOooOoOooO.m17241O0oooO0ooo("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f17554O000oO000o)), objM7192O00ooO00oo == null ? null : objM7192O00ooO00oo.getClass().getName());
                AbstractC6435oOooOoOooO.oOoOoOoO oooooooo = this.f17555O00ooO00oo;
                if (oooooooo != null) {
                    oooooooo.mo17346oOooooOooo(this.f17554O000oO000o, this.f17556O0O0oO0O0o);
                }
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    @Override // p229o0oo0o0oo0.AbstractC6435oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public AbstractC6435oOooOoOooO clone() {
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(mo17334O0ooO0oo());
        return new C6436oOooooOooo(this.f17554O000oO000o, this.f17555O00ooO00oo, this.f17556O0O0oO0O0o != null ? new Throwable() : null);
    }

    public C6436oOooooOooo(Object obj, O0O0oO0O0o o0O0oO0O0o, AbstractC6435oOooOoOooO.oOoOoOoO oooooooo, Throwable th) {
        super(obj, o0O0oO0O0o, oooooooo, th, true);
    }
}
