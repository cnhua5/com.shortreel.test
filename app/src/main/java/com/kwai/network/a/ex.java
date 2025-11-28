package com.kwai.network.a;

import android.content.Context;
import java.io.IOException;
import java.net.ServerSocket;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class ex extends bx {
    @Override // com.kwai.network.a.bx
    public int a() {
        return 1002010;
    }

    @Override // com.kwai.network.a.bx
    @NotNull
    public String b() {
        return "DebugInitTask";
    }

    @Override // com.kwai.network.a.bx
    @NotNull
    public String a(@Nullable Throwable th) {
        return "Debug Task Error enableInitCrash:false enableInitTaskError:false";
    }

    @Override // com.kwai.network.a.bx
    public void a(@Nullable Context context) {
        et etVar = dt.a;
        nd.a("NeoDebuggerService", "start");
        if (dt.a == null) {
            dt.a = new et(gs.k(), 6666);
        }
        if (dt.b) {
            return;
        }
        nd.a("NeoDebuggerService", "real started");
        et etVar2 = dt.a;
        Intrinsics.checkNotNull(etVar2);
        etVar2.getClass();
        try {
            if (etVar2.b == null) {
                etVar2.b = new ServerSocket(etVar2.a);
                new Thread(etVar2, "embed-http-server").start();
            }
            gs gsVar = etVar2.c;
            gsVar.m = etVar2;
            gsVar.l.a(etVar2.g);
        } catch (IOException e) {
            e.printStackTrace();
        }
        dt.b = true;
    }
}
