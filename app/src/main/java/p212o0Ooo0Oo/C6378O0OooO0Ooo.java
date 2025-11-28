package p212o0Ooo0Oo;

/* renamed from: o0OoΥo0OoࢍΥ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C6378O0OooO0Ooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public O0Oo0O0Oo0 f17256oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public O0Oo0O0Oo0 f17257oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized O0Oo0O0Oo0 m16970oOoOoOoO(int i) {
        try {
            if (this.f17256oOooOoOooO == null) {
                wait(i);
            }
        } catch (Throwable th) {
            throw th;
        }
        return m16972oOooooOooo();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void m16971oOooOoOooO(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        try {
            if (o0Oo0O0Oo0 == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            O0Oo0O0Oo0 o0Oo0O0Oo02 = this.f17257oOooooOooo;
            if (o0Oo0O0Oo02 != null) {
                o0Oo0O0Oo02.f17253oOoOoOoO = o0Oo0O0Oo0;
                this.f17257oOooooOooo = o0Oo0O0Oo0;
            } else {
                if (this.f17256oOooOoOooO != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f17257oOooooOooo = o0Oo0O0Oo0;
                this.f17256oOooOoOooO = o0Oo0O0Oo0;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized O0Oo0O0Oo0 m16972oOooooOooo() {
        O0Oo0O0Oo0 o0Oo0O0Oo0;
        o0Oo0O0Oo0 = this.f17256oOooOoOooO;
        if (o0Oo0O0Oo0 != null) {
            O0Oo0O0Oo0 o0Oo0O0Oo02 = o0Oo0O0Oo0.f17253oOoOoOoO;
            this.f17256oOooOoOooO = o0Oo0O0Oo02;
            if (o0Oo0O0Oo02 == null) {
                this.f17257oOooooOooo = null;
            }
        }
        return o0Oo0O0Oo0;
    }
}
