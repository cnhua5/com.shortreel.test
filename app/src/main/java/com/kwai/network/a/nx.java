package com.kwai.network.a;

import android.content.Context;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.lang.reflect.InvocationTargetException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class nx extends bx {
    @Override // com.kwai.network.a.bx
    public int a() {
        return 1002013;
    }

    @Override // com.kwai.network.a.bx
    @NotNull
    public String b() {
        return "NeoDslInitTask";
    }

    @Override // com.kwai.network.a.bx
    @NotNull
    public String a(@Nullable Throwable th) {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append("Neo-Dsl始化异常。t = ");
        if (th == null || (string = th.toString()) == null) {
            string = "";
        }
        sb.append(string);
        return sb.toString();
    }

    @Override // com.kwai.network.a.bx
    public void a(@Nullable Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        gs.k().g();
        ServiceManager.register(w.class, new ew());
        w5.a();
    }
}
