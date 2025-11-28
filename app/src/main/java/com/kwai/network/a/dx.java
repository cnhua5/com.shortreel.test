package com.kwai.network.a;

import android.content.Context;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class dx extends bx {
    @Override // com.kwai.network.a.bx
    public int a() {
        return 1002011;
    }

    @Override // com.kwai.network.a.bx
    @NotNull
    public String b() {
        return "DataMonitorInitTask";
    }

    @Override // com.kwai.network.a.bx
    @NotNull
    public String a(@Nullable Throwable th) {
        return "DataMonitorInitTask init error";
    }

    @Override // com.kwai.network.a.bx
    public void a(@Nullable Context context) {
        ServiceManager.register(y.class, new aw());
    }
}
