package com.bykv.vk.openvk.fxn.fxn.fxn;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.kg.fxn.dgx;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class gff {
    private static int bh = 1;
    public static boolean fxn = false;
    private static String gff = null;
    private static boolean hm = false;
    private static Context kg;
    private static dgx rb;

    public static int bh() {
        return bh;
    }

    public static Context fxn() {
        return kg;
    }

    public static boolean gff() {
        return hm;
    }

    public static dgx hm() {
        if (rb == null) {
            dgx.fxn fxnVar = new dgx.fxn("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            rb = fxnVar.fxn(10000L, timeUnit).kg(10000L, timeUnit).gff(10000L, timeUnit).fxn();
        }
        return rb;
    }

    public static String kg() {
        if (TextUtils.isEmpty(gff)) {
            try {
                File file = new File(fxn().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                gff = file.getAbsolutePath();
            } catch (Throwable unused) {
            }
        }
        return gff;
    }

    public static boolean rb() {
        return fxn;
    }

    public static void fxn(Context context, String str) {
        kg = context;
        gff = str;
    }

    public static void fxn(boolean z) {
        hm = z;
    }

    public static void fxn(dgx dgxVar) {
        rb = dgxVar;
    }

    public static void fxn(int i) {
        bh = i;
    }
}
