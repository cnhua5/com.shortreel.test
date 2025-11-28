package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class zp implements gn {

    @NonNull
    public final bo a;

    public zp(@NonNull bo boVar) {
        this.a = boVar;
    }

    @Override // com.kwai.network.a.gn
    @NonNull
    public String a(@NonNull String str) {
        String strA;
        if (str == null ? false : Pattern.compile("^[+-]?[0-9]+$").matcher(str).find()) {
            op opVar = this.a.i;
            if (opVar != null) {
                try {
                    strA = opVar.a(Integer.parseInt(str));
                } catch (NumberFormatException unused) {
                    nd.c("ADBrowserLogger", "FunctionDataBindingServ dataHolder parseInt 解析失败 dataHolder：" + str);
                }
            } else {
                nd.a("ADBrowserLogger", "FunctionDataBindingServ解析失败，functionOperator 为空");
            }
            strA = null;
        } else {
            strA = null;
        }
        return strA == null ? "" : strA;
    }
}
