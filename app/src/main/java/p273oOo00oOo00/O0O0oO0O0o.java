package p273oOo00oOo00;

import p222o0oO0o0oO0.oOooOoOooO;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

/* renamed from: oOo00ǦoOo00ႎǦ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0O0oO0O0o extends C6530oOooooOooo {
    public O0O0oO0O0o(AbstractC6435oOooOoOooO abstractC6435oOooOoOooO, O0o00O0o00 o0o00O0o00, int i, int i2) {
        super(abstractC6435oOooOoOooO, o0o00O0o00, i, i2);
    }

    public void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        oOooOoOooO.m17241O0oooO0ooo("DefaultCloseableStaticBitmap", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
