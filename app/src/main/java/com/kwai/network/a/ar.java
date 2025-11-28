package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* loaded from: classes6.dex */
public class ar {

    @NonNull
    public final cr a;

    @NonNull
    public final bo b;

    @Nullable
    public Map<Integer, sp> c;

    public ar(@NonNull bo boVar, @NonNull e3 e3Var) {
        this.b = boVar;
        this.a = new cr(boVar, e3Var);
    }

    public boolean a(int i) {
        zq zqVarB = b(i);
        if (zqVarB != null) {
            return zqVarB.a();
        }
        return false;
    }

    @Nullable
    public zq b(int i) {
        cr crVar = this.a;
        if (crVar.c.containsKey(Integer.valueOf(i))) {
            return crVar.c.get(Integer.valueOf(i));
        }
        nd.c("ADBrowserLogger", "ADBaseTriggerOperator触发器中没有这个key: " + i);
        return null;
    }
}
