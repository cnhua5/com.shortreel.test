package com.kwai.network.a;

import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public class so extends eo<d2> {
    public so(@NonNull bo boVar, @NonNull d2 d2Var) {
        super(boVar, d2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.Cdo
    public boolean a() {
        rp rpVar = this.a.g;
        if (!rp.b(((d2) this.b).a)) {
            nd.c("ADBrowserLogger", "ADVariableChangeActionADVariableChangeActionModel 中的变量不合法 mADActionModel：" + aa.a((e) this.b));
            return false;
        }
        k2 k2Var = ((d2) this.b).a;
        rpVar.getClass();
        if (!rp.b(k2Var)) {
            return true;
        }
        rpVar.a(k2Var);
        return true;
    }
}
