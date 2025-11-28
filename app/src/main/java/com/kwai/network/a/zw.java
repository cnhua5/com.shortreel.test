package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.Nullable;
import p062OO0oOO0o.EnumC1054oOooooOooo;

@tw({EnumC1054oOooooOooo.MAX, EnumC1054oOooooOooo.SAFE})
/* loaded from: classes6.dex */
public class zw extends bx {
    @Override // com.kwai.network.a.bx
    public int a() {
        return 1002009;
    }

    @Override // com.kwai.network.a.bx
    public String b() {
        return "AdLoggerInitTask";
    }

    @Override // com.kwai.network.a.bx
    public String a(@Nullable Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("日志库初始化异常。t = ");
        sb.append(th != null ? th.toString() : "");
        return sb.toString();
    }

    @Override // com.kwai.network.a.bx
    public void a(Context context) {
        nd.a(f.b.enableDebug);
    }
}
