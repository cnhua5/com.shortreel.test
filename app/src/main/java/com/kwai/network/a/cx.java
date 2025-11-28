package com.kwai.network.a;

import android.content.Context;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import p062OO0oOO0o.EnumC1054oOooooOooo;

@tw({EnumC1054oOooooOooo.MAX, EnumC1054oOooooOooo.SAFE})
/* loaded from: classes6.dex */
public class cx extends bx {
    @Override // com.kwai.network.a.bx
    public int a() {
        return 1002001;
    }

    @Override // com.kwai.network.a.bx
    public String b() {
        return "CrashInitTask";
    }

    @Override // com.kwai.network.a.bx
    public String a(Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("Crash收集器服务初始化失败。t = ");
        sb.append(th != null ? th.toString() : "");
        return sb.toString();
    }

    @Override // com.kwai.network.a.bx
    public void a(Context context) {
        ServiceManager.register(a0.class, new cw());
        yr.a(context);
    }
}
