package p217o0o0o0o0;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: o0o0ƽo0o0Ȋƽ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractRunnableC6397oOooooOooo implements Runnable {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AtomicInteger f17364oOOoooOOoo = new AtomicInteger(0);

    /* renamed from: O000oŠO000o͗Š */
    public abstract void mo7755O000oO000o(Exception exc);

    /* renamed from: O00ooťO00ooӂť */
    public abstract void mo7756O00ooO00oo(Object obj);

    /* renamed from: oOOooşoOOooವş */
    public abstract void mo7760oOOoooOOoo();

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract Object mo7743oOoOoOoO();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m17073oOooOoOooO() {
        if (this.f17364oOOoooOOoo.compareAndSet(0, 2)) {
            mo7760oOOoooOOoo();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract void mo7744oOooooOooo(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f17364oOOoooOOoo.compareAndSet(0, 1)) {
            try {
                Object objMo7743oOoOoOoO = mo7743oOoOoOoO();
                this.f17364oOOoooOOoo.set(3);
                try {
                    mo7756O00ooO00oo(objMo7743oOoOoOoO);
                } finally {
                    mo7744oOooooOooo(objMo7743oOoOoOoO);
                }
            } catch (Exception e) {
                this.f17364oOOoooOOoo.set(4);
                mo7755O000oO000o(e);
            }
        }
    }
}
