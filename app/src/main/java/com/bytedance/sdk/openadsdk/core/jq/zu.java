package com.bytedance.sdk.openadsdk.core.jq;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.rz;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.kuaishou.weapon.p0.bg;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public class zu {
    /* JADX INFO: Access modifiers changed from: private */
    public static void gff(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                String strFxn = com.bytedance.sdk.openadsdk.core.dgx.gff.fxn(strOptString, str);
                File fileFxn = fxn(strFxn);
                if (fileFxn != null && fileFxn.exists() && fileFxn.length() > 0) {
                    return;
                } else {
                    gff(strFxn);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void hm(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                String strFxn = com.bytedance.sdk.openadsdk.core.dgx.gff.fxn(strOptString, str);
                File fileFxn = fxn(strFxn);
                if (fileFxn != null && fileFxn.exists() && fileFxn.length() > 0) {
                    return;
                } else {
                    gff(strFxn);
                }
            }
        }
    }

    public static void fxn(final com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        yws.kg(new com.bytedance.sdk.component.tw.tw("preloadStaticRes") { // from class: com.bytedance.sdk.openadsdk.core.jq.zu.1
            @Override // java.lang.Runnable
            public void run() throws IOException {
                rz rzVarJt;
                rz.fxn fxnVarBh;
                com.bytedance.sdk.openadsdk.core.model.jz jzVar2 = jzVar;
                if (jzVar2 == null || (rzVarJt = jzVar2.jt()) == null || (fxnVarBh = rzVarJt.bh()) == null) {
                    return;
                }
                String strAfz = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().afz();
                zu.fxn(jzVar, fxnVarBh.fxn(), strAfz);
                zu.gff(fxnVarBh.kg(), strAfz);
                zu.hm(fxnVarBh.gff(), strAfz);
            }
        });
    }

    public static boolean kg(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        rz rzVarJt;
        return (jzVar == null || (rzVarJt = jzVar.jt()) == null || rzVarJt.bh() == null) ? false : true;
    }

    public static void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, JSONArray jSONArray, String str) throws IOException {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                String strFxn = com.bytedance.sdk.openadsdk.core.dgx.gff.fxn(strOptString, str);
                String strFxn2 = com.bytedance.sdk.component.utils.rb.fxn(strFxn);
                InputStream inputStreamFxn = com.bytedance.sdk.openadsdk.jq.hm.fxn(strFxn, strFxn2);
                if (inputStreamFxn != null) {
                    try {
                        inputStreamFxn.close();
                    } catch (IOException unused) {
                    }
                } else {
                    com.bytedance.sdk.openadsdk.jq.hm.fxn(strFxn).gff(1).fxn(strFxn2).fxn(new com.bytedance.sdk.openadsdk.jq.kg(jzVar, strFxn, new com.bytedance.sdk.component.rb.xdg() { // from class: com.bytedance.sdk.openadsdk.core.jq.zu.2
                        @Override // com.bytedance.sdk.component.rb.xdg
                        public void fxn(int i2, String str2, @Nullable Throwable th) {
                        }

                        @Override // com.bytedance.sdk.component.rb.xdg
                        public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
                            dgxVar.fxn();
                        }
                    }), 4);
                }
            }
        }
    }

    public static InputStream kg(String str) {
        File fileFxn = fxn(str);
        if (fileFxn == null || !fileFxn.exists() || fileFxn.length() <= 0) {
            return null;
        }
        try {
            return new FileInputStream(fileFxn);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("ExpressStaticResPreload", th.getMessage());
            return null;
        }
    }

    private static void gff(String str) {
        File fileFxn = fxn(str);
        if (fileFxn == null) {
            return;
        }
        File file = new File(fileFxn + bg.k);
        com.bytedance.sdk.component.sg.kg.fxn fxnVarHm = com.bytedance.sdk.openadsdk.je.kg.kg().gff().hm();
        fxnVarHm.fxn(8);
        fxnVarHm.fxn("preloadStaticRes");
        fxnVarHm.kg(str);
        fxnVarHm.fxn(fileFxn.getParent(), fileFxn.getName());
        com.bytedance.sdk.component.sg.kg kgVarFxn = fxnVarHm.fxn();
        if (kgVarFxn != null && kgVarFxn.bh() && kgVarFxn.rb() != null && kgVarFxn.rb().exists()) {
            com.bytedance.sdk.component.utils.dx.fxn("ExpressStaticResPreload", "downloadFile: success url=".concat(String.valueOf(str)));
            return;
        }
        if (fileFxn.exists()) {
            try {
                fileFxn.delete();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.gff("ExpressStaticResPreload", th.getMessage());
            }
        }
        if (file.exists()) {
            try {
                file.delete();
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.dx.gff("ExpressStaticResPreload", th2.getMessage());
            }
        }
    }

    public static File fxn(String str) {
        String str2;
        String strFxn = com.bytedance.sdk.component.utils.rb.fxn(str);
        if (strFxn == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            str2 = name + "/express_static_res/";
        } else {
            str2 = name + "/express_static_res/";
        }
        return com.bytedance.sdk.component.utils.sg.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), com.bytedance.sdk.openadsdk.multipro.kg.gff(), str2, strFxn);
    }
}
