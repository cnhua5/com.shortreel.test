package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.camera.view.AbstractC1783O0oooO0ooo;
import com.thinkup.expressad.foundation.on.on.o.m;
import com.unity3d.services.core.fid.Constants;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class tw {
    private static final AtomicReference<Boolean> fxn = new AtomicReference<>(null);
    private static final AtomicReference<String> kg = new AtomicReference<>(null);

    public static PackageInfo bh(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                return WebView.getCurrentWebViewPackage();
            }
            PackageInfo packageInfo = (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
            return packageInfo != null ? packageInfo : dgx(context);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    private static PackageInfo dgx(Context context) {
        try {
            String str = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", null).invoke(null, null);
            if (str == null) {
                return null;
            }
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void fxn(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (kg()) {
                com.bytedance.sdk.openadsdk.core.gff gffVarFxn = com.bytedance.sdk.openadsdk.core.gff.fxn();
                gffVarFxn.fxn("w_ver", rb(context));
                gffVarFxn.fxn(m.nn0, kg(context));
                gffVarFxn.fxn("is_fold", sg(context) ? 1 : 0);
                gffVarFxn.fxn("abi", fxn());
                gffVarFxn.fxn("t_ver", gff(context));
                gffVarFxn.fxn("aab", hm(context));
            }
        } catch (Throwable unused) {
        }
    }

    public static String gff(Context context) {
        try {
            return String.valueOf(context.getApplicationInfo().targetSdkVersion);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean hie(Context context) throws ClassNotFoundException {
        try {
            Class.forName("com.facebook.react.ReactActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libreactnativejni.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    public static int hm(Context context) throws ClassNotFoundException {
        try {
            Class.forName("com.google.android.play.core.splitinstall.SplitInstallManager");
            return 1;
        } catch (ClassNotFoundException unused) {
            return 0;
        }
    }

    private static boolean jq(Context context) throws ClassNotFoundException {
        try {
            Class.forName("io.flutter.embedding.android.FlutterActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libflutter.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    public static int kg(Context context) {
        if (tw(context)) {
            return 1;
        }
        if (jq(context)) {
            return 2;
        }
        return hie(context) ? 3 : 4;
    }

    public static String rb(Context context) {
        try {
            AtomicReference<String> atomicReference = kg;
            String str = atomicReference.get();
            if (str != null) {
                return str;
            }
            PackageInfo packageInfoBh = bh(context);
            String str2 = packageInfoBh != null ? packageInfoBh.versionName : "";
            AbstractC1783O0oooO0ooo.m4742oOooOoOooO(atomicReference, null, str2);
            return str2;
        } catch (Throwable unused) {
            AbstractC1783O0oooO0ooo.m4742oOooOoOooO(kg, null, "");
            return "";
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:87:0x004d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean sg(android.content.Context r9) {
        /*
            r9 = 0
            r0 = 0
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r1 = com.bytedance.sdk.openadsdk.utils.tw.fxn     // Catch: java.lang.Throwable -> Lc9
            java.lang.Object r2 = r1.get()     // Catch: java.lang.Throwable -> Lc9
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> Lc9
            if (r2 == 0) goto L11
            boolean r9 = r2.booleanValue()     // Catch: java.lang.Throwable -> Lc9
            return r9
        L11:
            java.lang.String r2 = android.os.Build.BRAND     // Catch: java.lang.Throwable -> Lc9
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> Lc9
            if (r3 != 0) goto L1d
            java.lang.String r2 = r2.toLowerCase()     // Catch: java.lang.Throwable -> Lc9
        L1d:
            java.lang.String r3 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> Lc9
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> Lc9
            if (r4 != 0) goto L29
            java.lang.String r3 = r3.toLowerCase()     // Catch: java.lang.Throwable -> Lc9
        L29:
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> Lc9
            if (r4 == 0) goto L3b
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> Lc9
            if (r4 == 0) goto L3b
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> Lc9
            androidx.camera.view.AbstractC1783O0oooO0ooo.m4742oOooOoOooO(r1, r9, r2)     // Catch: java.lang.Throwable -> Lc9
            return r0
        L3b:
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r5 = "xiaomi"
            java.lang.String r6 = "oppo"
            java.lang.String r7 = "vivo"
            java.lang.String r8 = "samsung"
            if (r4 != 0) goto L82
            int r4 = r2.hashCode()     // Catch: java.lang.Throwable -> Lc9
            switch(r4) {
                case -759499589: goto L74;
                case 3418016: goto L69;
                case 3620012: goto L5e;
                case 1864941562: goto L51;
                default: goto L50;
            }     // Catch: java.lang.Throwable -> Lc9
        L50:
            goto L7f
        L51:
            boolean r2 = r2.equals(r8)     // Catch: java.lang.Throwable -> Lc9
            if (r2 == 0) goto L7f
            boolean r2 = hm()     // Catch: java.lang.Throwable -> Lc9
        L5b:
            r4 = r2
            r2 = r0
            goto L84
        L5e:
            boolean r2 = r2.equals(r7)     // Catch: java.lang.Throwable -> Lc9
            if (r2 == 0) goto L7f
            boolean r2 = bh()     // Catch: java.lang.Throwable -> Lc9
            goto L5b
        L69:
            boolean r2 = r2.equals(r6)     // Catch: java.lang.Throwable -> Lc9
            if (r2 == 0) goto L7f
            boolean r2 = jq()     // Catch: java.lang.Throwable -> Lc9
            goto L5b
        L74:
            boolean r2 = r2.equals(r5)     // Catch: java.lang.Throwable -> Lc9
            if (r2 == 0) goto L7f
            boolean r2 = rb()     // Catch: java.lang.Throwable -> Lc9
            goto L5b
        L7f:
            r2 = 1
            r4 = r0
            goto L84
        L82:
            r2 = r0
            r4 = r2
        L84:
            if (r2 == 0) goto Lc1
            boolean r2 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> Lc9
            if (r2 != 0) goto Lc1
            int r2 = r3.hashCode()     // Catch: java.lang.Throwable -> Lc9
            switch(r2) {
                case -759499589: goto Lb5;
                case 3418016: goto Laa;
                case 3620012: goto L9f;
                case 1864941562: goto L94;
                default: goto L93;
            }     // Catch: java.lang.Throwable -> Lc9
        L93:
            goto Lc0
        L94:
            boolean r2 = r3.equals(r8)     // Catch: java.lang.Throwable -> Lc9
            if (r2 == 0) goto Lc0
            boolean r4 = hm()     // Catch: java.lang.Throwable -> Lc9
            goto Lc1
        L9f:
            boolean r2 = r3.equals(r7)     // Catch: java.lang.Throwable -> Lc9
            if (r2 == 0) goto Lc0
            boolean r4 = bh()     // Catch: java.lang.Throwable -> Lc9
            goto Lc1
        Laa:
            boolean r2 = r3.equals(r6)     // Catch: java.lang.Throwable -> Lc9
            if (r2 == 0) goto Lc0
            boolean r4 = jq()     // Catch: java.lang.Throwable -> Lc9
            goto Lc1
        Lb5:
            boolean r2 = r3.equals(r5)     // Catch: java.lang.Throwable -> Lc9
            if (r2 == 0) goto Lc0
            boolean r4 = rb()     // Catch: java.lang.Throwable -> Lc9
            goto Lc1
        Lc0:
            r4 = r0
        Lc1:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> Lc9
            androidx.camera.view.AbstractC1783O0oooO0ooo.m4742oOooOoOooO(r1, r9, r2)     // Catch: java.lang.Throwable -> Lc9
            return r4
        Lc9:
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r1 = com.bytedance.sdk.openadsdk.utils.tw.fxn
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            androidx.camera.view.AbstractC1783O0oooO0ooo.m4742oOooOoOooO(r1, r9, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.tw.sg(android.content.Context):boolean");
    }

    private static boolean tw(Context context) throws ClassNotFoundException {
        try {
            Class.forName("com.unity3d.player.UnityPlayerActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libunity.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    private static boolean hm() {
        String lowerCase;
        if (dgx()) {
            return true;
        }
        String[] strArr = {"sm-f9000", "sm-f9160", "sm-f9260", "sm-f9360", "sm-f9460", "sm-f9560", "sm-f7000", "sm-f7070", "sm-f7110", "sm-f7210", "sm-f7310", "sm-f7410"};
        String[] strArr2 = {"winner", "f2q", "q2q", "q4q", "q5q", "q6q", "bloomq", "bloomxq", "b2q", "b4q", "b5q", "b6q"};
        try {
            String lowerCase2 = Build.DEVICE.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase2)) {
                for (int i = 0; i < 12; i++) {
                    if (lowerCase2.contains(strArr2[i])) {
                        return true;
                    }
                }
            }
            lowerCase = Build.MODEL.toLowerCase();
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(lowerCase)) {
            return false;
        }
        for (int i2 = 0; i2 < 12; i2++) {
            if (lowerCase.contains(strArr[i2])) {
                return true;
            }
        }
        if (kg()) {
            String strFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("fold_config", "fold_samung", "");
            if (TextUtils.isEmpty(strFxn)) {
                return false;
            }
            for (String str : strFxn.split(",")) {
                if (lowerCase.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String gff() {
        return com.bytedance.sdk.openadsdk.ums.fxn.fxn("fold_config", "fold_default", "");
    }

    private static boolean hie() {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Object objInvoke = cls.getDeclaredMethod("hasFeature", String.class).invoke(cls.getMethod(Constants.GET_INSTANCE, null).invoke(null, null), "oplus.hardware.type.fold");
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
            return false;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            com.bytedance.sdk.component.utils.dx.gff("BED", "get oppo fold properties error, msg: " + e.getMessage());
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean jq() {
        if (hie()) {
            return true;
        }
        String[] strArr = {"CPH2439", "CPH2437", "CPH2499", "CPH2519", "PEUM00", "PGU110", "PGT110", "PHN110", "PHT110"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 9; i++) {
                    if (lowerCase.contains(strArr[i].toLowerCase())) {
                        return true;
                    }
                }
                if (kg()) {
                    String strGff = gff();
                    if (TextUtils.isEmpty(strGff)) {
                        return false;
                    }
                    for (String str : strGff.split(",")) {
                        if (lowerCase.contains(str.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean kg() {
        return com.bytedance.sdk.openadsdk.ums.fxn.fxn("fold_config", "enable", 0) == 1;
    }

    private static boolean tw() {
        try {
            return ((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, "persist.sys.muiltdisplay_type", 0)).intValue() == 2;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("BED", "isXiaomiFold return false " + th.getMessage());
            return false;
        }
    }

    private static boolean rb() {
        if (tw()) {
            return true;
        }
        String[] strArr = {"M2011J18C", "22061218C", "2308CPXD0C", "24072PX77C", "2405CPX3DC", "2405CPX3DG"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 6; i++) {
                    if (lowerCase.contains(strArr[i])) {
                        return true;
                    }
                }
                if (kg()) {
                    String strGff = gff();
                    if (TextUtils.isEmpty(strGff)) {
                        return false;
                    }
                    for (String str : strGff.split(",")) {
                        if (lowerCase.contains(str)) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean dgx() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("com.samsung.android.feature.SemFloatingFeature");
            Object objInvoke = cls.getMethod(Constants.GET_INSTANCE, null).invoke(null, null);
            Method declaredMethod = cls.getDeclaredMethod("getString", String.class);
            if ("TRUE".equalsIgnoreCase((String) declaredMethod.invoke(objInvoke, "SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD"))) {
                return true;
            }
            return "TRUE".equalsIgnoreCase((String) declaredMethod.invoke(objInvoke, "SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FLIP"));
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            com.bytedance.sdk.component.utils.dx.gff("PAG_BANNER", "get ss fold device error: " + e.getMessage());
            return false;
        }
    }

    private static boolean bh() {
        if (sg()) {
            return true;
        }
        String[] strArr = {"V2330", "V2178A", "V2229A", "V2303A", "V2337A", "V2256A", "V2266A"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 7; i++) {
                    if (lowerCase.contains(strArr[i].toLowerCase())) {
                        return true;
                    }
                }
                if (kg()) {
                    String strGff = gff();
                    if (TextUtils.isEmpty(strGff)) {
                        return false;
                    }
                    for (String str : strGff.split(",")) {
                        if (lowerCase.contains(str.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String fxn() {
        try {
            return Build.SUPPORTED_ABIS[0];
        } catch (Exception unused) {
            return "";
        }
    }

    public static void fxn(JSONObject jSONObject, Context context) {
        if (context == null) {
            return;
        }
        try {
            if (kg()) {
                com.bytedance.sdk.openadsdk.core.gff gffVarFxn = com.bytedance.sdk.openadsdk.core.gff.fxn();
                String strKg = gffVarFxn.kg("md", com.bytedance.sdk.openadsdk.core.jq.kg().sg());
                if (!TextUtils.isEmpty(strKg)) {
                    jSONObject.put("md", strKg);
                }
                int iKg = gffVarFxn.kg(m.nn0, kg(context));
                if (iKg != 4) {
                    jSONObject.put(m.nn0, iKg);
                }
                String strKg2 = gffVarFxn.kg("t_ver", gff(context));
                if (!TextUtils.isEmpty(strKg2)) {
                    jSONObject.put("t_ver", strKg2);
                }
                jSONObject.put("is_fold", gffVarFxn.kg("is_fold", sg(context) ? 1 : 0));
                jSONObject.put("aab", gffVarFxn.kg("aab", hm(context)));
                String strKg3 = gffVarFxn.kg("w_ver", rb(context));
                if (!TextUtils.isEmpty(strKg3)) {
                    jSONObject.put("w_ver", strKg3);
                }
                String strKg4 = gffVarFxn.kg("abi", fxn());
                if (TextUtils.isEmpty(strKg4)) {
                    return;
                }
                jSONObject.put("abi", strKg4);
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean sg() {
        try {
            return "foldable".equals(Class.forName("android.util.FtDeviceInfo").getMethod("getDeviceType", null).invoke(null, null));
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("BED", "isVIVOFoldDevice return false " + th.getMessage());
            return false;
        }
    }
}
