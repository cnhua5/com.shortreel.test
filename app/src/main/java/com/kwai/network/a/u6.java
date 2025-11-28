package com.kwai.network.a;

import com.kwai.network.library.adnet.service.net.OkHttpNetWorkService;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class u6 {
    public static volatile e0 a;

    @NotNull
    public static final u6 b = new u6();

    @Nullable
    public final e0 a() {
        e0 f7Var;
        if (a == null) {
            synchronized (u6.class) {
                try {
                    if (a == null) {
                        try {
                            f7Var = new OkHttpNetWorkService();
                        } catch (Throwable throwable) {
                            String message = throwable.getMessage();
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            nd.b("AdNetLogger", message, throwable);
                            f7Var = new f7();
                        }
                        a = f7Var;
                        StringBuilder sb = new StringBuilder();
                        sb.append("get: ");
                        e0 e0Var = a;
                        sb.append(e0Var != null ? e0Var.getClass().getSimpleName() : null);
                        nd.d("NetWorkServiceEntrance", sb.toString());
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }
}
