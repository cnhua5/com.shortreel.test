package p212o0Ooo0Oo;

import java.util.logging.Level;

/* renamed from: o0OoΥo0OoࢍΥ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC6386oOooooOooo implements Runnable, O0o00O0o00 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOoOoOoO f17327O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public volatile boolean f17328O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C6378O0OooO0Ooo f17329oOOoooOOoo = new C6378O0OooO0Ooo();

    public RunnableC6386oOooooOooo(oOoOoOoO oooooooo) {
        this.f17327O000oO000o = oooooooo;
    }

    @Override // p212o0Ooo0Oo.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę */
    public void mo16962oOooOoOooO(C6383O0oOoO0oOo c6383O0oOoO0oOo, Object obj) {
        O0Oo0O0Oo0 o0Oo0O0Oo0M16968oOooOoOooO = O0Oo0O0Oo0.m16968oOooOoOooO(c6383O0oOoO0oOo, obj);
        synchronized (this) {
            try {
                this.f17329oOOoooOOoo.m16971oOooOoOooO(o0Oo0O0Oo0M16968oOooOoOooO);
                if (!this.f17328O00ooO00oo) {
                    this.f17328O00ooO00oo = true;
                    this.f17327O000oO000o.m17008oOOoooOOoo().execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                try {
                    O0Oo0O0Oo0 o0Oo0O0Oo0M16970oOoOoOoO = this.f17329oOOoooOOoo.m16970oOoOoOoO(1000);
                    if (o0Oo0O0Oo0M16970oOoOoOoO == null) {
                        synchronized (this) {
                            o0Oo0O0Oo0M16970oOoOoOoO = this.f17329oOOoooOOoo.m16972oOooooOooo();
                            if (o0Oo0O0Oo0M16970oOoOoOoO == null) {
                                this.f17328O00ooO00oo = false;
                                this.f17328O00ooO00oo = false;
                                return;
                            }
                        }
                    }
                    this.f17327O000oO000o.m16993O0O0oO0O0o(o0Oo0O0Oo0M16970oOoOoOoO);
                } catch (InterruptedException e) {
                    this.f17327O000oO000o.m16991O000oO000o().mo16964oOooooOooo(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e);
                    this.f17328O00ooO00oo = false;
                    return;
                }
            } catch (Throwable th) {
                this.f17328O00ooO00oo = false;
                throw th;
            }
        }
    }
}
