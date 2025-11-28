package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class eq implements gn {

    @NonNull
    public final bo a;

    public eq(@NonNull bo boVar) {
        this.a = boVar;
    }

    @Override // com.kwai.network.a.gn
    @NonNull
    public String a(@NonNull String str) {
        String strValueOf;
        String str2 = null;
        if (str == null ? false : Pattern.compile("^[+-]?[0-9]+$").matcher(str).find()) {
            try {
                k2 k2VarA = this.a.g.a(Integer.parseInt(str));
                if (!rp.b(k2VarA)) {
                    nd.a("ADBrowserLogger", "变量转换字符串为空，交给其他定义的变量替换");
                } else if (rp.b(k2VarA)) {
                    l2 l2Var = k2VarA.b;
                    int i = l2Var.a;
                    if (i == 1) {
                        strValueOf = String.valueOf(l2Var.b);
                    } else if (i == 2) {
                        strValueOf = String.valueOf(l2Var.c);
                    } else if (i == 3) {
                        strValueOf = String.valueOf(l2Var.d);
                    } else if (i == 4) {
                        strValueOf = l2Var.e;
                    }
                    str2 = strValueOf;
                }
            } catch (NumberFormatException unused) {
                nd.c("ADBrowserLogger", "VariableDataBindingServ dataHolder parseInt 解析失败 dataHolder：" + str);
            }
        }
        return str2 == null ? "" : str2;
    }
}
