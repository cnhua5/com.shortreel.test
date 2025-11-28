package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import com.kuaishou.security.kste.logic.util.RomUtils;
import com.thinkup.core.o0.m0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class mve {
    private static int bh = Integer.MAX_VALUE;
    public static boolean fxn = false;
    public static boolean kg = false;
    private static String rb;
    private static final CharSequence gff = "amigo";
    private static final CharSequence hm = "funtouch";

    /* renamed from: sg */
    private static final ConcurrentHashMap<String, String> f20212sg = new ConcurrentHashMap<>();

    /* renamed from: com.bytedance.sdk.openadsdk.utils.mve$1 */
    public static class AnonymousClass1 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ com.bytedance.sdk.component.tw.sg fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, com.bytedance.sdk.component.tw.sg sgVar) {
            super(str);
            sgVar = sgVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            sgVar.run();
        }
    }

    public static class fxn implements Callable<String> {
        private final String fxn;

        public fxn(String str) {
            this.fxn = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: fxn */
        public String call() throws Exception {
            String str = (String) mve.f20212sg.get(this.fxn);
            if (str != null) {
                return str;
            }
            System.currentTimeMillis();
            String strGff = mve.gff(this.fxn);
            System.currentTimeMillis();
            if (strGff != null) {
                mve.f20212sg.put(this.fxn, strGff);
            }
            return strGff;
        }
    }

    public static String bh() {
        return hm("ro.vivo.os.build.display.id") + "_" + hm("ro.vivo.product.version");
    }

    public static boolean ckl() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    public static boolean dgx() {
        return !TextUtils.isEmpty(hm("ro.letv.release.version"));
    }

    public static boolean dx() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("huawei")) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String fxn() throws JSONException {
        if (!TextUtils.isEmpty(rb)) {
            return rb;
        }
        String strFxn = com.bytedance.sdk.openadsdk.core.jq.fxn("sdk_local_rom_info", m0.om);
        rb = strFxn;
        if (TextUtils.isEmpty(strFxn)) {
            String strIwp = iwp();
            rb = strIwp;
            com.bytedance.sdk.openadsdk.core.jq.fxn("sdk_local_rom_info", strIwp);
        }
        return rb;
    }

    public static String gff() {
        return hm("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static String hie() {
        if (!dgx()) {
            return "";
        }
        return "eui_" + hm("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    public static boolean hm() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains(RomUtils.ROM_360) || lowerCase.contains("qiku");
    }

    private static String iwp() {
        if (ckl()) {
            return xdg();
        }
        if (rb()) {
            return mvp();
        }
        if (kg()) {
            return rmu();
        }
        if (je()) {
            return ud();
        }
        String strRlu = rlu();
        if (!TextUtils.isEmpty(strRlu)) {
            return strRlu;
        }
        if (sg()) {
            return bh();
        }
        if (tw()) {
            return jq();
        }
        if (hm()) {
            return gff();
        }
        String strHie = hie();
        return !TextUtils.isEmpty(strHie) ? strHie : Build.DISPLAY;
    }

    public static boolean je() {
        if (bh == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String strSg = qhf.sg("kllk");
            if (TextUtils.isEmpty(str) || !str.toLowerCase().contains(strSg)) {
                bh = 0;
            } else {
                bh = 1;
            }
        }
        return bh == 1;
    }

    public static String jq() {
        return Build.DISPLAY + "_" + hm("ro.gn.sv.version");
    }

    public static String mvp() {
        if (!rb()) {
            return "";
        }
        return "miui_" + hm(RomUtils.KEY_VERSION_MIUI) + "_" + Build.VERSION.INCREMENTAL;
    }

    public static boolean rb() throws ClassNotFoundException {
        if (!kg) {
            try {
                Class.forName("miui.os.Build");
                fxn = true;
                kg = true;
                return true;
            } catch (Exception unused) {
                kg = true;
            }
        }
        return fxn;
    }

    public static String rlu() {
        String strZu = zu();
        if (strZu == null || !strZu.toLowerCase().contains("emotionui")) {
            return "";
        }
        return strZu + "_" + Build.DISPLAY;
    }

    public static String rmu() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    public static boolean sg() {
        String strHm = hm("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strHm) && strHm.toLowerCase().contains(hm);
    }

    public static boolean tw() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(gff);
    }

    public static String ud() {
        if (!je()) {
            return "";
        }
        return "coloros_" + hm(qhf.sg("ro.build.version.kllkrom")) + "_" + Build.DISPLAY;
    }

    public static String xdg() {
        if (ckl()) {
            try {
                return "smartisan_".concat(String.valueOf(hm(RomUtils.KEY_VERSION_SMARTISAN)));
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static String zu() {
        return hm(RomUtils.KEY_VERSION_EMUI);
    }

    public static String gff(String str) throws IOException {
        BufferedReader bufferedReader;
        Throwable th;
        String line = "";
        Process process = null;
        try {
            try {
                Process processExec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
                    try {
                        line = bufferedReader.readLine();
                        processExec.exitValue();
                    } catch (IllegalThreadStateException unused) {
                        process = processExec;
                        try {
                            process.destroy();
                        } catch (Throwable unused2) {
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return line;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            com.bytedance.sdk.component.utils.dx.fxn("ToolUtils", "Unable to read sysprop ".concat(String.valueOf(str)), th);
                            return line;
                        } finally {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e) {
                                    com.bytedance.sdk.component.utils.dx.fxn("ToolUtils", "Exception while closing InputStream", e);
                                }
                            }
                        }
                    }
                } catch (IllegalThreadStateException unused3) {
                    bufferedReader = null;
                }
            } catch (IllegalThreadStateException unused4) {
                bufferedReader = null;
            }
            try {
                bufferedReader.close();
            } catch (IOException e2) {
                com.bytedance.sdk.component.utils.dx.fxn("ToolUtils", "Exception while closing InputStream", e2);
            }
            return line;
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }

    public static boolean kg() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static String hm(String str) {
        String str2;
        String str3 = f20212sg.get(str);
        if (str3 != null) {
            return str3;
        }
        if (!TextUtils.isEmpty("")) {
            str2 = "";
        } else {
            com.bytedance.sdk.component.tw.sg sgVar = new com.bytedance.sdk.component.tw.sg(new fxn(str), 5, 2);
            yws.kg((com.bytedance.sdk.component.tw.tw) new com.bytedance.sdk.component.tw.tw("_getSystemPropertyTask") { // from class: com.bytedance.sdk.openadsdk.utils.mve.1
                final /* synthetic */ com.bytedance.sdk.component.tw.sg fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(String str4, com.bytedance.sdk.component.tw.sg sgVar2) {
                    super(str4);
                    sgVar = sgVar2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    sgVar.run();
                }
            });
            str2 = (String) sgVar2.get(1L, TimeUnit.SECONDS);
        }
        return str2 == null ? "" : str2;
    }

    public static boolean fxn(String str) {
        if (TextUtils.isEmpty(str)) {
            str = zu();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || dx();
    }
}
