package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.Map;

/* loaded from: classes6.dex */
public class yq extends tq<u1> {
    public final gq e;
    public final u1 f;

    public yq(@NonNull bo boVar, @NonNull Map<Integer, sp> map, @NonNull u1 u1Var) {
        super(boVar, map, u1Var);
        this.e = new gq();
        this.f = u1Var;
    }

    @Override // com.kwai.network.a.zq
    public boolean a() {
        nd.a("ADBrowserLogger", "触发器将要执行了execute 触发器类型：ADTimeoutTrigger 触发器key: " + e());
        if (this.f.b <= 0) {
            return false;
        }
        this.e.a.postDelayed(new Runnable() { // from class: com.kwai.network.a.o0OO0ƴo0OO0आƴ
            @Override // java.lang.Runnable
            public final void run() {
                this.f13210oOOoooOOoo.d();
            }
        }, this.f.b);
        return true;
    }

    @Override // com.kwai.network.a.zq
    public void b() {
        c();
        this.e.a.removeCallbacksAndMessages(null);
    }
}
