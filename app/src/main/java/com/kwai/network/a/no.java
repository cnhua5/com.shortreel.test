package com.kwai.network.a;

import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public class no extends eo<s1> {
    public no(@NonNull bo boVar, @NonNull s1 s1Var) {
        super(boVar, s1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.Cdo
    public boolean a() {
        k2 k2VarA = this.a.g.a(((s1) this.b).d);
        if (!rp.b(k2VarA)) {
            nd.c("ADBrowserLogger", "ADStepActionADStepActionModel不合法 mADActionModel:" + aa.a((e) this.b));
            return false;
        }
        l2 l2Var = k2VarA.b;
        if (l2Var.a != 2) {
            nd.c("ADBrowserLogger", "ADStepActionADStepActionModel提供了不是INTEGER类型的变量 mADActionModel: " + aa.a((e) this.b));
            return false;
        }
        long j = l2Var.c;
        T t = this.b;
        s1 s1Var = (s1) t;
        long j2 = j + s1Var.c;
        if (j2 >= s1Var.b && j2 <= s1Var.a) {
            l2Var.c = j2;
        }
        int[] iArr = ((s1) t).e;
        if (iArr == null || iArr.length <= 0) {
            return true;
        }
        a2 a2Var = new a2();
        a2Var.a = ((s1) this.b).e;
        this.a.c.a(a2.class, a2Var);
        return true;
    }
}
