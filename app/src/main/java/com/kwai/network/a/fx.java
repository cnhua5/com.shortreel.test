package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import p062OO0oOO0o.EnumC1054oOooooOooo;

@tw({EnumC1054oOooooOooo.MAX})
/* loaded from: classes6.dex */
public class fx extends bx {
    @Override // com.kwai.network.a.bx
    public int a() {
        return 1002004;
    }

    @Override // com.kwai.network.a.bx
    public String b() {
        return "DownloadInitTask";
    }

    @Override // com.kwai.network.a.bx
    public String a(@Nullable Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("网络库下载服务始化失败。t = ");
        sb.append(th != null ? th.toString() : "");
        return sb.toString();
    }

    @Override // com.kwai.network.a.bx
    public void a(@NonNull Context context) {
        ServiceManager.register(z.class, new bw());
    }
}
