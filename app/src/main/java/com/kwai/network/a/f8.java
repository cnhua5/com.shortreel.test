package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;

/* loaded from: classes6.dex */
public abstract class f8 implements Runnable {
    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Throwable th) {
            a0 a0Var = (a0) ServiceManager.get(a0.class);
            if (a0Var != null) {
                a0Var.a(th);
            }
        }
    }
}
