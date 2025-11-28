package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.fq;
import java.util.Map;

/* loaded from: classes6.dex */
public class xq extends tq<g1> {

    @NonNull
    public final fq e;

    @NonNull
    public final g1 f;

    public xq(@NonNull bo boVar, @NonNull Map<Integer, sp> map, @NonNull g1 g1Var) {
        super(boVar, map, g1Var);
        this.e = new fq();
        this.f = g1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, long j2, long j3) {
        d();
    }

    @Override // com.kwai.network.a.zq
    public void b() {
        c();
        this.e.a();
    }

    @Override // com.kwai.network.a.zq
    public boolean a() {
        nd.a("ADBrowserLogger", "触发器将要执行了execute 触发器类型：ADHeartBeatTrigger 触发器key: " + e());
        g1 g1Var = this.f;
        int i = g1Var.c;
        if (i <= 0) {
            return false;
        }
        long j = g1Var.b;
        if (j <= 0) {
            return false;
        }
        this.e.a(j, i, new fq.b() { // from class: com.kwai.network.a.o0O0oƲo0O0oၜƲ
            @Override // com.kwai.network.a.fq.b
            public final void a(long j2, long j3, long j4) {
                this.f13209oOooOoOooO.a(j2, j3, j4);
            }
        });
        return true;
    }
}
