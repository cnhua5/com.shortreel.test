package com.bytedance.sdk.openadsdk.bx.fxn;

import com.bytedance.sdk.openadsdk.core.model.jz;

/* loaded from: classes4.dex */
public class gff {
    public static boolean fxn = false;
    public static String gff = "engaged_view";
    public static int kg = 6;

    public static void fxn(jz jzVar) {
        kg kgVarGff = gff(jzVar);
        if (kgVarGff == null) {
            return;
        }
        kgVarGff.fxn();
    }

    private static kg gff(jz jzVar) {
        if (jzVar == null || !jzVar.rmf()) {
            return null;
        }
        return jzVar.hu();
    }

    public static void kg(jz jzVar) {
        kg kgVarGff = gff(jzVar);
        if (kgVarGff == null) {
            return;
        }
        kgVarGff.kg();
    }

    public static void fxn(jz jzVar, int i) {
        kg kgVarGff = gff(jzVar);
        if (kgVarGff == null || kgVarGff.gff()) {
            return;
        }
        kgVarGff.fxn(i);
    }

    public static void fxn(jz jzVar, boolean z) {
        kg kgVarGff = gff(jzVar);
        if (kgVarGff == null || kgVarGff.gff()) {
            return;
        }
        kgVarGff.fxn(z);
        kgVarGff.fxn(z ? 4 : 8);
    }
}
