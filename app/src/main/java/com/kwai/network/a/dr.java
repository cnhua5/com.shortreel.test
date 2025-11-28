package com.kwai.network.a;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.kwai.network.a.fq;
import java.util.Map;

/* loaded from: classes6.dex */
public class dr extends tq<g2> {
    public final fq e;
    public final g2 f;

    public dr(@NonNull bo boVar, @NonNull Map<Integer, sp> map, @NonNull g2 g2Var) {
        super(boVar, map, g2Var);
        this.e = new fq();
        this.f = g2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(wl wlVar, long j, long j2, long j3) {
        if (aa.a(this.f.b, 1, (wl<?>) wlVar) >= this.f.c) {
            d();
            this.e.a();
        }
    }

    @Override // com.kwai.network.a.zq
    public void b() {
        c();
        this.e.a();
    }

    @Override // com.kwai.network.a.zq
    public boolean a() {
        g2 g2Var = this.f;
        if (g2Var.c <= 0) {
            return false;
        }
        Pair<sp, View> pairA = ao.a(this.a, g2Var.b);
        if (pairA != null && ((sp) pairA.first).j() != null && ((sp) pairA.first).j().b != null) {
            final wl<?> wlVar = ((sp) pairA.first).j().b;
            this.e.a(this.f.c / 10, new fq.b() { // from class: com.kwai.network.a.OOOoźOOOoօź
                @Override // com.kwai.network.a.fq.b
                public final void a(long j, long j2, long j3) {
                    this.f13161oOooOoOooO.a(wlVar, j, j2, j3);
                }
            });
            return true;
        }
        nd.c("ADBrowserLogger", "ADVideoDurationTimeoutT 查找view失败，viewKey: " + this.f.b);
        return false;
    }
}
