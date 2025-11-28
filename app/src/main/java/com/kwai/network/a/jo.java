package com.kwai.network.a;

import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public class jo extends eo<d1> {
    public jo(@NonNull bo boVar, @NonNull d1 d1Var) {
        super(boVar, d1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.Cdo
    public boolean a() {
        op opVar = this.a.i;
        if (opVar == null) {
            return false;
        }
        for (int i : ((d1) this.b).a) {
            opVar.a(i);
        }
        return true;
    }

    @Override // com.kwai.network.a.Cdo
    public void b() {
    }
}
