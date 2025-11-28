package com.bytedance.sdk.component.adexpress.fxn.kg;

import com.thinkup.expressad.foundation.on.o;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class tw {
    private static com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxn;

    public static void fxn() throws IOException {
        FileInputStream fileInputStream = null;
        try {
            try {
                File file = new File(rb.tw(), "temp_pkg_info.json");
                long length = file.length();
                Long lValueOf = Long.valueOf(length);
                if (length > 0 && file.exists() && file.isFile()) {
                    byte[] bArr = new byte[lValueOf.intValue()];
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        fileInputStream2.read(bArr);
                        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVarFxn = com.bytedance.sdk.component.adexpress.fxn.gff.fxn.fxn(new JSONObject(new String(bArr, o.moo0)));
                        if (fxnVarFxn != null) {
                            fxn = fxnVarFxn;
                            fxn.gff();
                        }
                        fileInputStream = fileInputStream2;
                    } catch (Throwable unused) {
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                            return;
                        }
                        return;
                    }
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
            } catch (Throwable unused2) {
            }
        } catch (IOException unused3) {
        }
    }

    public static void gff() throws IOException {
        gff.fxn(rb.tw(), kg(), "temp_pkg_info.json");
    }

    public static void hm() {
        gff.kg(rb.tw(), kg(), "temp_pkg_info.json");
        fxn = null;
    }

    public static synchronized com.bytedance.sdk.component.adexpress.fxn.gff.fxn kg() {
        return fxn;
    }

    public static boolean kg(com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVar) {
        return gff.gff(kg(), fxnVar);
    }

    public static synchronized void fxn(com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVar) {
        if (fxnVar != null) {
            if (fxnVar.tw()) {
                fxn = fxnVar;
            }
        }
    }

    public static boolean fxn(String str) {
        return gff.fxn(kg(), str);
    }
}
