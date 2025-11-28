package com.applovin.impl.sdk;

import com.applovin.impl.d7;
import com.applovin.impl.s1;
import com.applovin.impl.sdk.a;
import com.applovin.impl.v4;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class b {
    private final k a;
    private final WeakReference b;
    private final WeakReference c;
    private d7 d;

    private b(s1 s1Var, a.InterfaceC0109a interfaceC0109a, k kVar) {
        this.b = new WeakReference(s1Var);
        this.c = new WeakReference(interfaceC0109a);
        this.a = kVar;
    }

    public static b a(s1 s1Var, a.InterfaceC0109a interfaceC0109a, k kVar) {
        b bVar = new b(s1Var, interfaceC0109a, kVar);
        bVar.a(s1Var.getTimeToLiveMillis());
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        d();
        this.a.f().a(this);
    }

    public s1 b() {
        return (s1) this.b.get();
    }

    public void d() {
        a();
        s1 s1VarB = b();
        if (s1VarB == null) {
            return;
        }
        s1VarB.setExpired();
        a.InterfaceC0109a interfaceC0109a = (a.InterfaceC0109a) this.c.get();
        if (interfaceC0109a == null) {
            return;
        }
        interfaceC0109a.onAdExpired(s1VarB);
    }

    public void a(long j) {
        a();
        if (((Boolean) this.a.a(v4.a1)).booleanValue() || !this.a.n0().isApplicationPaused()) {
            this.d = d7.a(j, this.a, new Runnable() { // from class: com.applovin.impl.sdk.O0Oo0ũO0Oo0ಒũ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7842oOOoooOOoo.c();
                }
            });
        }
    }

    public void a() {
        d7 d7Var = this.d;
        if (d7Var != null) {
            d7Var.a();
            this.d = null;
        }
    }
}
