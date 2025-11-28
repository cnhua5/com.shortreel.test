package com.kwai.network.a;

import android.content.Context;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p062OO0oOO0o.EnumC1054oOooooOooo;
import p269oOOooOOo.oOooOoOooO;

@tw({EnumC1054oOooooOooo.MAX, EnumC1054oOooooOooo.SAFE})
/* loaded from: classes6.dex */
public final class ix extends bx {
    @Override // com.kwai.network.a.bx
    public int a() {
        return 1003002;
    }

    @Override // com.kwai.network.a.bx
    @NotNull
    public String b() {
        return "InterstitialInitTask";
    }

    @Override // com.kwai.network.a.bx
    @NotNull
    public String a(@Nullable Throwable th) {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append("插屏广告始化失败。t = ");
        if (th == null || (string = th.toString()) == null) {
            string = "";
        }
        sb.append(string);
        return sb.toString();
    }

    @Override // com.kwai.network.a.bx
    public void a(@Nullable Context context) {
        ServiceManager.register(oOooOoOooO.class, new hw());
    }
}
