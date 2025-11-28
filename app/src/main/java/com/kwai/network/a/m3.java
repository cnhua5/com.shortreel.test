package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes6.dex */
public class m3 extends f8 {
    public final /* synthetic */ n3 a;

    public m3(n3 n3Var) {
        this.a = n3Var;
    }

    @Override // com.kwai.network.a.f8
    public void a() {
        n3 n3Var = this.a;
        if (n3Var.b == null) {
            return;
        }
        ConcurrentLinkedQueue<p3> concurrentLinkedQueue = n3Var.a;
        while (true) {
            p3 p3VarPoll = concurrentLinkedQueue.poll();
            if (p3VarPoll == null) {
                return;
            }
            ua uaVar = this.a.b;
            String str = p3VarPoll.a;
            String string = p3VarPoll.toString();
            uaVar.getClass();
            f0 f0Var = (f0) ServiceManager.get(f0.class);
            if (f0Var != null) {
                f0Var.a(str, string);
            }
            concurrentLinkedQueue = this.a.a;
        }
    }
}
