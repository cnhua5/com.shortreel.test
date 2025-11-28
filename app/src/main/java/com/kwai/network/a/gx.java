package com.kwai.network.a;

import android.content.Context;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p062OO0oOO0o.EnumC1054oOooooOooo;

@tw({EnumC1054oOooooOooo.MAX, EnumC1054oOooooOooo.SAFE})
/* loaded from: classes6.dex */
public final class gx extends bx {
    @Override // com.kwai.network.a.bx
    public int a() {
        return com.thinkup.expressad.reward.m.o.on;
    }

    @Override // com.kwai.network.a.bx
    @NotNull
    public String b() {
        return "GaidInitTask";
    }

    @Override // com.kwai.network.a.bx
    @NotNull
    public String a(@Nullable Throwable th) {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append("gaid失败。t = ");
        if (th == null || (string = th.toString()) == null) {
            string = "";
        }
        sb.append(string);
        return sb.toString();
    }

    @Override // com.kwai.network.a.bx
    public void a(@Nullable Context context) {
        h8.c();
    }
}
