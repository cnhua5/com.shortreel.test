package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.Map;

/* loaded from: classes6.dex */
public class uq extends tq<y0> {

    @NonNull
    public final y0 e;

    public uq(@NonNull bo boVar, @NonNull Map<Integer, sp> map, @NonNull y0 y0Var) {
        super(boVar, map, y0Var);
        this.e = y0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // com.kwai.network.a.zq
    public boolean a() {
        w0[] w0VarArr;
        boolean z;
        boolean z2;
        Boolean boolValueOf;
        i1[] i1VarArr;
        String str;
        nd.a("ADBrowserLogger", "触发器将要执行了execute 触发器类型：ADConditionTrigger 触发器key: " + e());
        w0[] w0VarArr2 = this.e.b;
        boolean z3 = false;
        if (w0VarArr2 == null) {
            return false;
        }
        bo boVar = this.d;
        fp fpVar = boVar.f;
        rp rpVar = boVar.g;
        Map<String, String> map = fpVar.a;
        Map<Integer, k2> map2 = rpVar.a;
        int length = w0VarArr2.length;
        int i = 0;
        while (i < length) {
            w0 w0Var = w0VarArr2[i];
            boolean z4 = true;
            if (w0Var.c == null || (i1VarArr = w0Var.b) == null) {
                w0VarArr = w0VarArr2;
                z = z3;
                z2 = true;
                nd.f("ADBrowserLogger", "LogicOperator 逻辑单元组或执行Action为空");
                boolValueOf = null;
            } else {
                int i2 = w0Var.a;
                boolean zA = i2 != 1 ? true : z3;
                int length2 = i1VarArr.length;
                z = z3;
                for (?? r3 = z3; r3 < length2; r3++) {
                    boolean z5 = z4;
                    i1 i1Var = i1VarArr[r3];
                    w0[] w0VarArr3 = w0VarArr2;
                    x0 x0Var = i1Var.a;
                    k2 k2Var = i1Var.c;
                    if (x0Var == null && k2Var == null) {
                        str = "LogicOperator 条件和变量都为空";
                    } else if (x0Var == null || k2Var == null) {
                        if (x0Var != null) {
                            zA = fpVar.a(map, i2, zA, i1Var);
                        }
                        if (k2Var != null) {
                            zA = rpVar.a(map2, i2, zA, i1Var);
                        }
                        z4 = z5;
                        w0VarArr2 = w0VarArr3;
                    } else {
                        str = "LogicOperator 条件和变量都不为空，两者只能有一个不为空";
                    }
                    nd.f("ADBrowserLogger", str);
                    z4 = z5;
                    w0VarArr2 = w0VarArr3;
                }
                w0VarArr = w0VarArr2;
                z2 = z4;
                if (i2 == 3) {
                    zA = !zA;
                }
                boolValueOf = Boolean.valueOf(zA);
            }
            if (boolValueOf != null && boolValueOf.booleanValue()) {
                a(w0Var.c);
                d();
                return z2;
            }
            i++;
            z3 = z;
            w0VarArr2 = w0VarArr;
        }
        return z3;
    }

    @Override // com.kwai.network.a.zq
    public void b() {
        c();
    }
}
