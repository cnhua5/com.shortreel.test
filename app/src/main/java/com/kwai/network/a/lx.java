package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import p062OO0oOO0o.EnumC1054oOooooOooo;

@tw({EnumC1054oOooooOooo.MAX})
/* loaded from: classes6.dex */
public class lx extends bx {
    @Override // com.kwai.network.a.bx
    public int a() {
        return 1003003;
    }

    @Override // com.kwai.network.a.bx
    public String b() {
        return "MediaCacheInitTask";
    }

    @Override // com.kwai.network.a.bx
    public String a(@Nullable Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("视频缓存服务始化失败。t = ");
        sb.append(th != null ? th.toString() : "");
        return sb.toString();
    }

    @Override // com.kwai.network.a.bx
    public void a(@NonNull Context context) {
        ServiceManager.register(c0.class, new kw());
    }
}
