package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import p062OO0oOO0o.EnumC1054oOooooOooo;

@tw({EnumC1054oOooooOooo.MAX, EnumC1054oOooooOooo.SAFE})
/* loaded from: classes6.dex */
public class ox extends bx {
    @Override // com.kwai.network.a.bx
    public int a() {
        return 1002004;
    }

    @Override // com.kwai.network.a.bx
    public String b() {
        return "NetInitTask";
    }

    @Override // com.kwai.network.a.bx
    public String a(@Nullable Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("网络库始化失败。t = ");
        sb.append(th != null ? th.toString() : "");
        return sb.toString();
    }

    @Override // com.kwai.network.a.bx
    public void a(@NonNull Context context) {
        x6 x6Var = x6.i;
        Intrinsics.checkNotNullParameter(context, "context");
        nd.a("NetIdcManager", "initNetIdcConfig initializeCompleted = " + x6.a + " isInitializing = " + x6.b);
        if (!x6.a && !x6.b) {
            x6.b = true;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            x6.g = applicationContext;
            try {
                ConcurrentHashMap<String, String> concurrentHashMapC = x6Var.c();
                a7 a7Var = a7.c;
                concurrentHashMapC.putAll(a7Var.a());
                x6Var.d().putAll(a7Var.b());
                Set<String> setKeySet = x6Var.d().keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "hostConfigMap.keys");
                for (String hostType : setKeySet) {
                    x6 x6Var2 = x6.i;
                    if (!x6Var2.c().containsKey(hostType)) {
                        Intrinsics.checkNotNullExpressionValue(hostType, "hostType");
                        String strB = x6Var2.b(hostType);
                        if (strB.length() > 0) {
                            x6Var2.c().put(hostType, strB);
                            nd.a("NetIdcManager", "initNetIdcConfig " + hostType + " = " + x6Var2.c());
                        }
                    }
                    ConcurrentHashMap<String, Integer> concurrentHashMapB = x6Var2.b();
                    Intrinsics.checkNotNullExpressionValue(hostType, "hostType");
                    concurrentHashMapB.put(hostType, Integer.valueOf(x6Var2.a(hostType)));
                    x6Var2.c(hostType);
                }
                m7.c.a(context);
                x6.b = false;
                x6.a = true;
                nd.a("NetIdcManager", "initNetIdcConfig success + ConfigSize = " + x6Var.d().size());
            } catch (Exception e) {
                nd.b("NetIdcManager", "initNetIdcConfig error", e);
                x6.b = false;
            }
        }
        ServiceManager.register(e0.class, new lw());
    }
}
