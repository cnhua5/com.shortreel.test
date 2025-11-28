package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.webkit.ProxyConfig;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.component.jq.bh;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.kuaishou.security.kste.logic.util.RomUtils;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class qhf {
    private static String ckl;
    private static final HashSet<String> dgx;
    public static Integer fxn;
    private static final byte[] mvp;
    private static final byte[] rlu;
    private static String zu;
    private static final ExecutorService kg = Executors.newSingleThreadExecutor();
    private static volatile boolean gff = false;
    private static final AtomicInteger hm = new AtomicInteger(0);
    private static volatile String rb = "";
    private static final ReentrantLock bh = new ReentrantLock();

    /* renamed from: sg */
    private static String f20213sg = null;
    private static String tw = null;
    private static String jq = null;
    private static final HashSet<String> hie = new HashSet<>(Arrays.asList("Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"));

    /* renamed from: com.bytedance.sdk.openadsdk.utils.qhf$1 */
    public static class AnonymousClass1 implements com.bytedance.sdk.openadsdk.ckl.kg {
        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method_exist", qhf.ax());
            return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("recycle_version_not_valid").kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.qhf$2 */
    public static class AnonymousClass2 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TextUtils.isEmpty(qhf.rb)) {
                    com.bytedance.sdk.component.jq.bh bhVar = new com.bytedance.sdk.component.jq.bh(com.bytedance.sdk.openadsdk.core.rmu.fxn());
                    bhVar.setWebViewClient(new bh.fxn());
                    String unused = qhf.rb = bhVar.getUserAgentString();
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.dx.fxn("TTAD.ToolUtils", "", e);
            } catch (NoClassDefFoundError e2) {
                com.bytedance.sdk.component.utils.dx.fxn("TTAD.ToolUtils", "", e2);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.qhf$3 */
    public static class AnonymousClass3 implements com.bytedance.sdk.openadsdk.ckl.kg {
        final /* synthetic */ String fxn;

        public AnonymousClass3(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            if (qhf.gff || !com.bytedance.sdk.openadsdk.core.rmu.hm().deg()) {
                return null;
            }
            boolean unused = qhf.gff = true;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error", str);
            return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("reportMultiLog").kg(jSONObject.toString());
        }
    }

    public static class fxn implements Callable<String> {
        private final int fxn;

        /* renamed from: com.bytedance.sdk.openadsdk.utils.qhf$fxn$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ String[] fxn;
            final /* synthetic */ CountDownLatch kg;

            public AnonymousClass1(String[] strArr, CountDownLatch countDownLatch) {
                strArr = strArr;
                countDownLatch = countDownLatch;
            }

            @Override // java.lang.Runnable
            public void run() {
                strArr[0] = qhf.ij();
                String str = strArr[0];
                countDownLatch.countDown();
            }
        }

        public fxn(int i) {
            this.fxn = i;
        }

        private synchronized String gff() {
            String[] strArr;
            strArr = new String[]{"unKnow"};
            CountDownLatch countDownLatch = new CountDownLatch(1);
            yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.qhf.fxn.1
                final /* synthetic */ String[] fxn;
                final /* synthetic */ CountDownLatch kg;

                public AnonymousClass1(String[] strArr2, CountDownLatch countDownLatch2) {
                    strArr = strArr2;
                    countDownLatch = countDownLatch2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    strArr[0] = qhf.ij();
                    String str = strArr[0];
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch2.await(2L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                com.bytedance.sdk.component.utils.dx.gff("TTAD.ToolUtils", e.getMessage());
            }
            return strArr2[0];
        }

        private String kg() {
            String property;
            Throwable th;
            try {
                property = System.getProperty("http.agent");
                if (property != null) {
                    try {
                        if (!"unKnow".equals(property)) {
                            if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                                com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_ua_data", "android_system_ua", property);
                                return property;
                            }
                            com.bytedance.sdk.openadsdk.core.gff.fxn().fxn("android_system_ua", property);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        com.bytedance.sdk.component.utils.dx.gff("getUA", "e:" + th.getMessage());
                        return property;
                    }
                }
                return property;
            } catch (Throwable th3) {
                property = "unKnow";
                th = th3;
            }
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: fxn */
        public synchronized String call() throws Exception {
            String strKg;
            try {
                strKg = "unKnow";
                int i = this.fxn;
                if (i == 1) {
                    strKg = gff();
                } else if (i == 2) {
                    strKg = kg();
                }
            } catch (Throwable th) {
                throw th;
            }
            return strKg;
        }
    }

    public static class gff {
        private static final int fxn;

        static {
            com.bytedance.sdk.component.utils.dx.fxn("TTAD.ToolUtils", "init hasBindingAdapterPositionMethod start status = 0");
            int i = 2;
            try {
                int i2 = RecyclerView.ViewHolder.f6734oOOoooOOoo;
                if (RecyclerView.ViewHolder.class.getDeclaredMethod("getBindingAdapterPosition", null) != null) {
                    i = 0;
                }
            } catch (ClassNotFoundException unused) {
                i = 1;
            } catch (NoSuchMethodException unused2) {
            }
            fxn = i;
            com.bytedance.sdk.component.utils.dx.fxn("TTAD.ToolUtils", "init hasBindingAdapterPositionMethod end status = ".concat(String.valueOf(i)));
        }
    }

    public static class kg {
        public final ComponentName fxn;
        public final int kg;

        public kg(ComponentName componentName, int i) {
            this.fxn = componentName;
            this.kg = i;
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        dgx = hashSet;
        hashSet.addAll(Arrays.asList("America/Eirunepe", "America/Rio_Branco", "America/Boa_Vista", "America/Campo_Grande", "America/Cuiaba", "America/Manaus", "America/Porto_Velho", "America/Araguaina", "America/Bahia", "America/Belem", "America/Fortaleza", "America/Maceio", "America/Recife", "America/Santarem", "America/Sao_Paulo", "America/Noronha"));
        fxn = null;
        mvp = new byte[]{108, 111, 97, 100, 105, 110, 103};
        rlu = new byte[]{97, 114, 98, 105, 116, 114, 97, 103, 101};
    }

    public static int ax() {
        return gff.fxn;
    }

    public static boolean bh(int i) {
        return i == 6;
    }

    public static int bx() {
        try {
            String id = TimeZone.getDefault().getID();
            if (hie.contains(id)) {
                return 2;
            }
            if (id != null && id.startsWith("Asia/")) {
                return 2;
            }
            if (id != null && id.startsWith("Europe/")) {
                return 4;
            }
            if (id == null || !id.startsWith("America/")) {
                return 3;
            }
            return !dgx.contains(id) ? 5 : 3;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.ToolUtils", th.toString());
            return 0;
        }
    }

    public static long ckl() {
        try {
            if (!yws()) {
                return 0L;
            }
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.ToolUtils", th.getMessage());
            return 0L;
        }
    }

    public static String dx() {
        String strJch = com.bytedance.sdk.openadsdk.core.settings.rlu.jch();
        if (!TextUtils.isEmpty(strJch)) {
            return strJch;
        }
        String strZn = com.bytedance.sdk.openadsdk.core.rmu.hm().zn();
        return TextUtils.isEmpty(strZn) ? ums.fxn() : strZn;
    }

    public static void fxn(@NonNull com.bytedance.sdk.openadsdk.core.model.jz jzVar, @NonNull View view) {
    }

    public static String gff(int i) {
        return i != 1 ? i != 2 ? (i == 3 || i == 4) ? "open_ad" : i != 7 ? i != 8 ? "embeded_ad" : "fullscreen_interstitial_ad" : "rewarded_video" : "interaction" : "banner_ad";
    }

    public static String ggo() {
        String str = ckl;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = new String(rlu);
        ckl = str2;
        return str2;
    }

    public static String hie() {
        return com.bytedance.sdk.openadsdk.core.gff.fxn().kg("total_memory", "0");
    }

    public static boolean hm(int i) {
        return i == 4;
    }

    public static String ij() {
        try {
            WebView webView = new WebView(com.bytedance.sdk.openadsdk.core.rmu.fxn());
            webView.setWebViewClient(new bh.fxn());
            String userAgentString = webView.getSettings().getUserAgentString();
            if (userAgentString != null && !"unKnow".equals(userAgentString)) {
                if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_ua_data", "webview_ua", userAgentString);
                    return userAgentString;
                }
                com.bytedance.sdk.openadsdk.core.gff.fxn().fxn("webview_ua", userAgentString);
            }
            return userAgentString;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("getUA", "e:" + th.getMessage());
            return "unKnow";
        }
    }

    public static String iwp() {
        return "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/renderer/package_tx.json";
    }

    public static String je() {
        String strMve = com.bytedance.sdk.openadsdk.core.rmu.hm().mve();
        return TextUtils.isEmpty(strMve) ? ums.fxn() : strMve;
    }

    public static String jq() {
        try {
            ActivityManager activityManager = (ActivityManager) com.bytedance.sdk.openadsdk.core.rmu.fxn().getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            long j = memoryInfo.totalMem;
            if (j > 0) {
                return String.valueOf(j / 1024);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String jz() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.ToolUtils", e.toString());
            return "";
        }
    }

    public static String ke() {
        int i = -uhw();
        return i >= 0 ? "Etc/GMT+".concat(String.valueOf(i)) : "Etc/GMT".concat(String.valueOf(i));
    }

    public static boolean kg(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str)));
                if (!(context instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                com.bytedance.sdk.component.utils.kg.fxn(context, intent, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean mve() {
        return hm.get() == 1;
    }

    public static long mvp() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static boolean rb(int i) {
        return i == 5;
    }

    public static long rlu() {
        return com.bytedance.sdk.openadsdk.core.gff.fxn().kg("free_internal_storage", 0L).longValue();
    }

    public static boolean rmu() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int sg(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 4) {
            return 1;
        }
        if (i == 5) {
            return 4;
        }
        if (i != 6) {
            return i;
        }
        return 5;
    }

    public static synchronized String tw() {
        try {
            if (TextUtils.isEmpty(jq) && com.bytedance.sdk.openadsdk.core.rmu.fxn() != null) {
                try {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.rmu.fxn().getPackageManager().getPackageInfo(bh(), 0);
                    tw = String.valueOf(packageInfo.versionCode);
                    jq = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.dx.fxn("TTAD.ToolUtils", "ToolUtils getVersionName throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return jq;
    }

    public static String ud() {
        String strBfa = com.bytedance.sdk.openadsdk.core.rmu.hm().bfa();
        if (!TextUtils.isEmpty(strBfa)) {
            return strBfa;
        }
        String strFxn = ums.fxn();
        if (TextUtils.isEmpty(strFxn)) {
            return strBfa;
        }
        return "https://" + strFxn + "/service/2/dual_events/";
    }

    public static int uhw() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / Constants.ONE_HOUR;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static String ums() {
        return String.format(Constants.BASE_URL_NO_SUB_DOMAIN_FORMAT, "log.byteoversea.com/service/2/app_log_test/");
    }

    public static int xdg() {
        return com.bytedance.sdk.openadsdk.core.gff.fxn().kg("is_root", -1);
    }

    private static boolean yws() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String zn() {
        String str = zu;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = new String(mvp);
        zu = str2;
        return str2;
    }

    public static long zu() {
        return com.bytedance.sdk.openadsdk.core.gff.fxn().kg("total_sdcard_storage", 0L).longValue();
    }

    public static synchronized String bh() {
        Context contextFxn;
        try {
            if (TextUtils.isEmpty(f20213sg) && (contextFxn = com.bytedance.sdk.openadsdk.core.rmu.fxn()) != null) {
                try {
                    f20213sg = contextFxn.getPackageName();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.dx.fxn("TTAD.ToolUtils", "ToolUtils getPackageName throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f20213sg;
    }

    public static String dgx() {
        return gff("MemTotal");
    }

    public static void hie(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        com.bytedance.sdk.component.utils.dx.gff("You should use method '" + str + "' on the asynchronous thread,it may cause anr, please check.", new Object[0]);
    }

    public static boolean hm(Context context) {
        return false;
    }

    public static String rb() {
        return uhw.fxn();
    }

    public static synchronized String sg() {
        try {
            if (TextUtils.isEmpty(tw) && com.bytedance.sdk.openadsdk.core.rmu.fxn() != null) {
                try {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.rmu.fxn().getPackageManager().getPackageInfo(bh(), 0);
                    tw = String.valueOf(packageInfo.versionCode);
                    jq = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.dx.fxn("TTAD.ToolUtils", "ToolUtils getVersionCode throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return tw;
    }

    public static Intent fxn(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static String hm() {
        if (!TextUtils.isEmpty(rb)) {
            return rb;
        }
        com.bytedance.sdk.openadsdk.multipro.gff.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn());
        String strFxn = com.bytedance.sdk.openadsdk.core.jq.fxn("sdk_local_web_ua", 86400000L);
        rb = strFxn;
        if (TextUtils.isEmpty(strFxn)) {
            ReentrantLock reentrantLock = bh;
            try {
                if (reentrantLock.tryLock()) {
                    try {
                        if (TextUtils.isEmpty(rb)) {
                            rb = WebSettings.getDefaultUserAgent(com.bytedance.sdk.openadsdk.core.rmu.fxn());
                        }
                        com.bytedance.sdk.openadsdk.core.jq.fxn("sdk_local_web_ua", rb);
                        reentrantLock.unlock();
                    } catch (Exception e) {
                        com.bytedance.sdk.component.utils.dx.fxn("TTAD.ToolUtils", "", e);
                        return rb;
                    } catch (NoClassDefFoundError e2) {
                        com.bytedance.sdk.component.utils.dx.fxn("TTAD.ToolUtils", "", e2);
                        return rb;
                    }
                }
            } finally {
                bh.unlock();
            }
        }
        return rb;
    }

    public static String rb(String str) {
        if (TextUtils.isEmpty(str)) {
            str = com.bytedance.sdk.openadsdk.core.rmu.hm().ggo();
        }
        if (TextUtils.isEmpty(str)) {
            return "https://api16-access-ttp.tiktokpangle.us/service/2/app_log/";
        }
        return !str.startsWith(ProxyConfig.MATCH_HTTP) ? "https://".concat(str) : str;
    }

    public static int hie(Context context) {
        List<ResolveInfo> listQueryIntentActivities;
        Integer num = fxn;
        if (num != null) {
            return num.intValue();
        }
        if (context == null || (listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("https://www.example.com")), 0)) == null) {
            return 0;
        }
        int size = listQueryIntentActivities.size();
        fxn = Integer.valueOf(size);
        return size;
    }

    private static String mvp(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter(TTVideoEngineInterface.PLAY_API_KEY_APPID, "1371").appendQueryParameter(TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, "android").appendQueryParameter(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, sg()).toString();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.ToolUtils", e.getMessage());
            return str;
        }
    }

    public static boolean bh(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void gff() {
        com.bytedance.sdk.openadsdk.ckl.gff.fxn("recycle_version_not_valid", false, (com.bytedance.sdk.openadsdk.ckl.kg) new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.utils.qhf.1
            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("method_exist", qhf.ax());
                return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("recycle_version_not_valid").kg(jSONObject.toString());
            }
        });
    }

    public static boolean jq(String str) {
        if (com.bytedance.sdk.openadsdk.core.zu.rb()) {
            return true;
        }
        com.bytedance.sdk.component.utils.dx.gff("You must use method '" + str + "' after initialization, please check.", new Object[0]);
        return false;
    }

    public static String kg(int i) {
        if (i == 1) {
            return "embeded_ad_landingpage";
        }
        if (i == 2) {
            return "banner_ad_landingpage";
        }
        if (i == 3) {
            return "interaction_landingpage";
        }
        if (i == 4) {
            return "splash_ad_landingpage";
        }
        if (i == 5) {
            return "fullscreen_interstitial_ad";
        }
        if (i != 7) {
            return "unknow";
        }
        return "rewarded_video_landingpage";
    }

    public static String gff(String str) throws IOException {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String line;
        try {
            fileReader = new FileReader(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO);
            try {
                bufferedReader = new BufferedReader(fileReader, 4096);
                do {
                    try {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            com.bytedance.sdk.component.utils.dx.gff("TTAD.ToolUtils", th.getMessage());
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        } finally {
                        }
                    }
                } while (!line.contains(str));
                if (line == null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                    try {
                        fileReader.close();
                    } catch (Exception unused4) {
                    }
                    return null;
                }
                String str2 = line.split("\\s+")[1];
                try {
                    bufferedReader.close();
                } catch (Exception unused5) {
                }
                try {
                    fileReader.close();
                } catch (Exception unused6) {
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
            bufferedReader = null;
        }
    }

    public static boolean rb(Context context) {
        if (context == null) {
            return false;
        }
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    @NonNull
    public static kg fxn(Context context, Intent intent) {
        return new kg(null, 0);
    }

    public static void jq(Context context) {
        try {
            AtomicInteger atomicInteger = hm;
            if (atomicInteger.get() != 0) {
                return;
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            boolean zIsEnabled = accessibilityManager.isEnabled();
            boolean zIsTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
            if (zIsEnabled && zIsTouchExplorationEnabled) {
                atomicInteger.set(1);
                com.bytedance.sdk.openadsdk.ckl.gff.fxn().gff();
            } else {
                atomicInteger.set(2);
            }
        } catch (Exception unused) {
            hm.set(2);
        }
    }

    public static int bh(Context context) {
        try {
            return context.getApplicationInfo().targetSdkVersion;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.ToolUtils", th.getMessage());
            return -1;
        }
    }

    public static boolean fxn() {
        return (com.bytedance.sdk.openadsdk.core.ckl.fxn() == null || com.bytedance.sdk.openadsdk.core.ckl.fxn().hm()) ? false : true;
    }

    public static void tw(String str) {
        com.bytedance.sdk.openadsdk.ckl.gff.fxn();
        com.bytedance.sdk.openadsdk.ckl.gff.fxn("reportMultiLog", false, (com.bytedance.sdk.openadsdk.ckl.kg) new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.utils.qhf.3
            final /* synthetic */ String fxn;

            public AnonymousClass3(String str2) {
                str = str2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                if (qhf.gff || !com.bytedance.sdk.openadsdk.core.rmu.hm().deg()) {
                    return null;
                }
                boolean unused = qhf.gff = true;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error", str);
                return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("reportMultiLog").kg(jSONObject.toString());
            }
        });
    }

    public static String fxn(int i) {
        if (i == 1) {
            return "embeded_ad";
        }
        if (i == 2) {
            return "banner_ad";
        }
        if (i == 3) {
            return "interaction";
        }
        if (i == 4) {
            return "open_ad";
        }
        if (i == 5) {
            return "fullscreen_interstitial_ad";
        }
        if (i != 7) {
            return null;
        }
        return "rewarded_video";
    }

    public static String sg(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", RomUtils.ROM_OPPO);
        }
        return str.contains("kllk") ? str.replace("kllk", "oppo") : "";
    }

    public static int tw(Context context) {
        return sg(com.bytedance.sdk.component.utils.ke.fxn(context, 0L));
    }

    public static boolean tw(int i) {
        if (i <= 0) {
            return false;
        }
        return i >= 100 || new Random(System.currentTimeMillis()).nextInt(100) + 1 <= i;
    }

    public static int kg(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (jzVar == null) {
            return -1;
        }
        int iMd = jzVar.md();
        int i = 1;
        if (iMd == 1) {
            return 2;
        }
        if (iMd == 3) {
            return 4;
        }
        if (iMd != 5) {
            i = 7;
            if (iMd != 7) {
                return iMd != 8 ? -1 : 5;
            }
        }
        return i;
    }

    public static String kg() {
        String strKg;
        String str = "unKnow";
        com.bytedance.sdk.openadsdk.multipro.gff.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn());
        try {
            strKg = com.bytedance.sdk.openadsdk.multipro.kg.gff() ? com.bytedance.sdk.openadsdk.multipro.hm.fxn.kg("sp_multi_ua_data", "android_system_ua", "unKnow") : com.bytedance.sdk.openadsdk.core.gff.fxn().kg("android_system_ua", "unKnow");
        } catch (Exception unused) {
        }
        if (strKg != null && !"unKnow".equals(strKg)) {
            return strKg;
        }
        FutureTask futureTask = new FutureTask(new fxn(2));
        kg.execute(futureTask);
        str = (String) futureTask.get(500L, TimeUnit.MILLISECONDS);
        com.bytedance.sdk.component.utils.dx.gff("getUA", " getAndroidSystemUA userAgent".concat(String.valueOf(str)));
        return str;
    }

    public static long sg(Context context) {
        int i;
        try {
            i = context.getApplicationInfo().minSdkVersion;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.ToolUtils", th.getMessage());
            i = -1;
        }
        return i;
    }

    public static String fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (jzVar == null) {
            return null;
        }
        try {
            return gff(jzVar.md());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String hm(String str) {
        return fxn(str, false, false);
    }

    public static int fxn(String str) {
        str.getClass();
        switch (str) {
            case "banner_ad":
                return 2;
            case "rewarded_video":
                return 7;
            case "open_ad":
            case "cache_splash_ad":
                return 4;
            case "fullscreen_interstitial_ad":
                return 5;
            case "interaction":
                return 3;
            default:
                return 1;
        }
    }

    public static boolean hm(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        return jzVar != null && jzVar.lu() == 3 && jzVar.on() && (jzVar.iqs() == 4 || jzVar.iqs() == 5);
    }

    public static String fxn(Context context) throws IOException {
        String strKg = com.bytedance.sdk.openadsdk.core.gff.fxn().kg("total_memory", (String) null);
        if (strKg != null && kg(strKg) > 0) {
            return strKg;
        }
        String strGff = gff("MemTotal");
        if (kg(strGff) <= 0) {
            strGff = jq();
        }
        com.bytedance.sdk.openadsdk.core.gff.fxn().fxn("total_memory", strGff);
        return strGff;
    }

    public static String gff(@NonNull Context context) {
        try {
            return context.getResources().getConfiguration().getLocales().get(0).getLanguage();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.ToolUtils", e.toString());
            return "";
        }
    }

    public static long kg(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static String fxn(@NonNull String str, boolean z, boolean z2) {
        String strJe;
        if (str != null && !str.startsWith("/")) {
            str = "/".concat(str);
        }
        if (z2) {
            strJe = dx();
        } else {
            strJe = je();
        }
        if (TextUtils.isEmpty(strJe)) {
            strJe = "api16-access-ttp.tiktokpangle.us";
        }
        String strFxn = "https://" + strJe + str;
        if (ij.fxn() && !z) {
            strFxn = ij.fxn(strFxn);
        }
        return z ? mvp(strFxn) : strFxn;
    }

    public static long kg(Context context) {
        return com.bytedance.sdk.openadsdk.core.gff.fxn().kg("total_internal_storage", 0L).longValue();
    }

    public static boolean gff(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (jzVar == null) {
            return true;
        }
        int iKg = com.bytedance.sdk.openadsdk.core.rmu.hm().kg(jzVar.xs());
        int iGff = com.bytedance.sdk.component.utils.je.gff(com.bytedance.sdk.openadsdk.core.rmu.fxn());
        if (iKg == 1) {
            return hm(iGff);
        }
        if (iKg == 2) {
            return rb(iGff) || hm(iGff) || bh(iGff);
        }
        if (iKg != 3) {
            return iKg != 5 || hm(iGff) || bh(iGff);
        }
        return false;
    }

    public static JSONObject fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, long j, com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar) throws JSONException {
        if (jzVar == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("creative_id", jzVar.gq());
            jSONObject.put("buffers_time", j);
            com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarZc = jzVar.zc();
            if (kgVarZc != null) {
                jSONObject.put("video_size", kgVarZc.rb());
                jSONObject.put("video_resolution", kgVarZc.jq());
            }
            fxn(jSONObject, fxnVar);
            return jSONObject;
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.dx.fxn("TTAD.ToolUtils", "getVideoAction json error", e);
            return jSONObject;
        }
    }

    private static void fxn(JSONObject jSONObject, com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar) {
        if (jSONObject.has("video_resolution") || fxnVar == null) {
            return;
        }
        try {
            jSONObject.put("video_resolution", String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(fxnVar.hm()), Integer.valueOf(fxnVar.rb())));
        } catch (Throwable unused) {
        }
    }

    public static void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str) {
        if (jzVar != null) {
            try {
                String strRhk = jzVar.rhk();
                if (TextUtils.isEmpty(strRhk) && jzVar.vd() != null && jzVar.vd().gff() == 1 && !TextUtils.isEmpty(jzVar.vd().kg())) {
                    strRhk = jzVar.vd().kg();
                }
                String str2 = strRhk;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.yws.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), str2, jzVar, fxn(str), str, false);
            } catch (Throwable unused) {
            }
        }
    }

    public static void fxn(String str, String str2, Context context) {
        int i;
        if (TextUtils.isEmpty(str2) || !rb(context)) {
            return;
        }
        int length = str2.length();
        int i2 = 1;
        if (length % 3572 == 0) {
            i = length / 3572;
        } else {
            i = (length / 3572) + 1;
        }
        int i3 = 3572;
        int i4 = 0;
        while (i2 <= i) {
            if (i3 < length) {
                Log.d(str, i + "-" + i2 + ":" + str2.substring(i4, i3));
                i2++;
                i4 = i3;
                i3 += 3572;
            } else {
                Log.d(str, i + "-" + i2 + ":" + str2.substring(i4));
                return;
            }
        }
    }

    public static void fxn(StringBuilder sb, String str, String str2) {
        int iIndexOf;
        if (sb == null || TextUtils.isEmpty(str) || (iIndexOf = sb.indexOf(str)) <= 0) {
            return;
        }
        sb.replace(iIndexOf, str.length() + iIndexOf, str2);
    }

    public static com.bytedance.sdk.openadsdk.common.hm fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, com.bytedance.sdk.component.jq.bh bhVar, Context context, String str) {
        int iIqs = jzVar.iqs();
        if (!jzVar.on()) {
            return null;
        }
        if (iIqs != 1 && iIqs != 3) {
            return null;
        }
        bhVar.fxn(true, (View) new com.bytedance.sdk.openadsdk.common.gff(context));
        return new com.bytedance.sdk.openadsdk.common.hm(jzVar, bhVar, str, false);
    }

    public static void fxn(JSONObject jSONObject) {
        int iIntValue;
        try {
            Pair<String, Long> pairHm = com.bytedance.sdk.openadsdk.core.jq.hm("oem_store");
            int i = -1;
            if (pairHm != null && ((iIntValue = Integer.valueOf((String) pairHm.first).intValue()) != -2 || System.currentTimeMillis() - ((Long) pairHm.second).longValue() < com.bytedance.sdk.openadsdk.ums.fxn.fxn("oem_store_state_time", 259200000))) {
                i = iIntValue;
            }
            jSONObject.put("oem_store", i);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.ToolUtils", th.getMessage());
        }
    }

    public static void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, com.bytedance.sdk.component.jq.bh bhVar) {
        fxn(jzVar, bhVar, false);
    }

    public static void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, com.bytedance.sdk.component.jq.bh bhVar, boolean z) {
        com.bytedance.sdk.component.jq.bh bhVar2;
        com.bytedance.sdk.openadsdk.core.model.tw twVarUms;
        List<Integer> list;
        if (jzVar == null || bhVar == null) {
            return;
        }
        int iIqs = jzVar.iqs();
        if (!jzVar.on() || (!(iIqs == 2 || iIqs == 3 || iIqs == 5) || (twVarUms = jzVar.ums()) == null)) {
            bhVar2 = bhVar;
        } else {
            List<Integer> listBh = twVarUms.bh();
            ArrayList arrayList = new ArrayList();
            if (z) {
                for (int i = 0; i < listBh.size(); i++) {
                    arrayList.add(Integer.valueOf(listBh.get(i).intValue() - 1));
                }
                list = arrayList;
            } else {
                list = listBh;
            }
            bhVar2 = bhVar;
            bhVar2.fxn(true, twVarUms.hm(), twVarUms.rb(), list, twVarUms.sg(), twVarUms.gff());
        }
        int iFy = jzVar.fy();
        long jEvf = jzVar.evf();
        if ((iFy == 1 || iFy == 2) && jEvf > 0) {
            bhVar2.fxn(iFy, jEvf);
        }
    }

    public static int fxn(WebView webView) {
        if (webView == null) {
            return -1;
        }
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
            int size = webBackForwardListCopyBackForwardList.getSize();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < size; i++) {
                WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(i);
                if (itemAtIndex != null) {
                    String url = itemAtIndex.getUrl();
                    if (!arrayList.contains(url)) {
                        arrayList.add(url);
                    }
                }
            }
            return arrayList.indexOf(webView.getUrl()) + 1;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.ToolUtils", th.toString());
            return -1;
        }
    }

    public static JSONObject fxn(AdSlot adSlot) {
        JSONObject jSONObject = new JSONObject();
        if (adSlot != null) {
            try {
                jSONObject.put("is_sb", !TextUtils.isEmpty(adSlot.getBidAdm()));
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }
}
