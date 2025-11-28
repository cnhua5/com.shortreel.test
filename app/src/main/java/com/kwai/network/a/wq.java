package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.Map;

/* loaded from: classes6.dex */
public class wq extends tq<f1> {
    public wq(@NonNull bo boVar, @NonNull Map<Integer, sp> map, @NonNull f1 f1Var) {
        super(boVar, map, f1Var);
    }

    @Override // com.kwai.network.a.zq
    public boolean a() {
        nd.a("ADBrowserLogger", "触发器将要执行了execute 触发器类型：ADGeneralTrigger 触发器key: " + e());
        d();
        return true;
    }

    @Override // com.kwai.network.a.zq
    public void b() {
        c();
    }
}
