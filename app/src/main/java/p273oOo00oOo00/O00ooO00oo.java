package p273oOo00oOo00;

import p222o0oO0o0oO0.oOooOoOooO;

/* renamed from: oOo00ǦoOo00ႎǦ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O00ooO00oo extends AbstractC6529oOooOoOooO {
    public void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        oOooOoOooO.m17241O0oooO0ooo("CloseableImage", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
