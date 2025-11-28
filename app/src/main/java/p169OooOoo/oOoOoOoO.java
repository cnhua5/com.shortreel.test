package p169OooOoo;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: OooɯOooఉɯ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOoOoOoO implements InterfaceC1453oOooooOooo, InterfaceC1452oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public CountDownLatch f4790O000oO000o;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final TimeUnit f4793oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O000oO000o f4794oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f4795oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Object f4792oOOoooOOoo = new Object();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f4791O00ooO00oo = false;

    public oOoOoOoO(O000oO000o o000oO000o, int i, TimeUnit timeUnit) {
        this.f4794oOooOoOooO = o000oO000o;
        this.f4795oOooooOooo = i;
        this.f4793oOoOoOoO = timeUnit;
    }

    @Override // p169OooOoo.InterfaceC1452oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public void mo4203oOooOoOooO(String str, Bundle bundle) {
        synchronized (this.f4792oOOoooOOoo) {
            try {
                O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.f4790O000oO000o = new CountDownLatch(1);
                this.f4791O00ooO00oo = false;
                this.f4794oOooOoOooO.mo4203oOooOoOooO(str, bundle);
                O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f4790O000oO000o.await(this.f4795oOooooOooo, this.f4793oOoOoOoO)) {
                        this.f4791O00ooO00oo = true;
                        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("App exception callback received from Analytics listener.");
                    } else {
                        O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    O00ooO00oo.m18593O00ooO00oo().m18601oOOoooOOoo("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.f4790O000oO000o = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p169OooOoo.InterfaceC1453oOooooOooo
    public void onEvent(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f4790O000oO000o;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
