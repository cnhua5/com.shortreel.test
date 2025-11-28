package com.kwai.network.a;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Point;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.URLUtil;
import android.widget.LinearLayout;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.collection.ScatterMapKt;
import androidx.core.view.ViewCompat;
import androidx.webkit.ProxyConfig;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kuaishou.security.kste.logic.util.RomUtils;
import com.kwai.network.a.h9;
import com.kwai.network.framework.adRequest.info.DeviceInfo;
import com.kwai.network.framework.adRequest.info.GeoInfo;
import com.kwai.network.library.crash.model.message.CaughtExceptionMessage;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.kwai.network.library.crash.report.ReportEvent;
import com.kwai.network.sdk.api.SdkConfig;
import com.kwai.network.sdk.core.KwaiCustomController;
import com.kwai.network.sdk.impl.R$id;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLConnection;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f {
    public static n3 a;
    public static SdkConfig b;
    public static boolean c;
    public static Location d;
    public static g8 e;
    public static String f;
    public static String g;
    public static String h;
    public static File i;
    public static Class<?> j;
    public static Context k;
    public static String l;

    public static final long a(@Nullable String str, long j2, int i2) {
        if (str != null) {
            try {
                return Long.parseLong(str, CharsKt.checkRadix(i2));
            } catch (Exception unused) {
            }
        }
        return j2;
    }

    public static final int b(String str, String str2) {
        if (str.length() == 0 || str2.length() == 0) {
            return 1;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{com.thinkup.core.common.n.mo.on0}, false, 0, 6, (Object) null);
        List listSplit$default2 = StringsKt.split$default((CharSequence) str2, new String[]{com.thinkup.core.common.n.mo.on0}, false, 0, 6, (Object) null);
        int iMax = Math.max(listSplit$default.size(), listSplit$default2.size());
        int i2 = 0;
        while (i2 < iMax) {
            int iJ = i2 < listSplit$default.size() ? j((String) listSplit$default.get(i2)) : 0;
            int iJ2 = i2 < listSplit$default2.size() ? j((String) listSplit$default2.get(i2)) : 0;
            if (iJ != iJ2) {
                return iJ > iJ2 ? 1 : -1;
            }
            i2++;
        }
        return 0;
    }

    public static String c(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (i2 == 0) {
                cCharAt = Character.toLowerCase(cCharAt);
            } else if (Character.isUpperCase(cCharAt)) {
                stringBuffer.append('_');
                cCharAt = Character.toLowerCase(cCharAt);
            }
            stringBuffer.append(cCharAt);
        }
        return stringBuffer.toString();
    }

    public static int d(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point.y;
    }

    public static int e(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point.x;
    }

    public static int f(@NonNull Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static final boolean g(@NotNull String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        boolean z = b(versionName, "1.2.21") == 0;
        nd.a("SDKVersion", "isEqualLocalVersion " + z + AbstractJsonLexerKt.COLON + versionName + ",1.2.21");
        return z;
    }

    public static final boolean h(@NotNull String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        boolean z = b(versionName, "1.2.21") <= 0;
        nd.a("SDKVersion", "isLowThanLocalVersion " + z + AbstractJsonLexerKt.COLON + versionName + ",1.2.21");
        return z;
    }

    public static e3 i(@androidx.annotation.Nullable String str) throws c {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrD = d(str);
            if (bArrD == null) {
                return null;
            }
            e3 e3Var = new e3();
            try {
                a aVar = new a(bArrD, 0, bArrD.length);
                e3Var.a(aVar);
                aVar.a(0);
                return e3Var;
            } catch (c e2) {
                throw e2;
            } catch (IOException unused) {
                throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static final int j(@Nullable String str) throws NumberFormatException {
        if (str == null) {
            return 0;
        }
        try {
            Integer numValueOf = Integer.valueOf(str);
            Intrinsics.checkNotNullExpressionValue(numValueOf, "Integer.valueOf(this)");
            return numValueOf.intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static Intent a(@NonNull Context context, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null && uri.getScheme() != null) {
                Intent intent = new Intent("android.intent.action.VIEW", uri);
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                if (!z) {
                    PackageManager packageManager = context.getPackageManager();
                    if (packageManager == null) {
                        nd.f("LandPageUtil", "PackageManager is null");
                        return null;
                    }
                    List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
                    if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
                        nd.d("LandPageUtil", " matched intent list size <= 0");
                        return null;
                    }
                }
                return intent;
            }
            nd.f("LandPageUtil", "Invalid URL format: " + str);
            return null;
        } catch (Throwable th) {
            nd.b("LandPageUtil", "bulidUrlIntent failed :", th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File b(android.content.Context r2) {
        /*
            java.io.File r0 = com.kwai.network.a.f.i
            if (r0 == 0) goto L5
            return r0
        L5:
            boolean r0 = e()
            if (r0 == 0) goto L1a
            java.io.File r0 = r2.getExternalCacheDir()     // Catch: java.lang.Exception -> L16
            if (r0 == 0) goto L1a
            java.lang.String r0 = r0.getPath()     // Catch: java.lang.Exception -> L16
            goto L1b
        L16:
            r0 = move-exception
            com.kwai.network.a.nd.b(r0)
        L1a:
            r0 = 0
        L1b:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L29
            java.io.File r2 = r2.getCacheDir()
            java.lang.String r0 = r2.getPath()
        L29:
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = java.io.File.separator
            r1.append(r0)
            java.lang.String r0 = "kwaiadsdk"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r2.<init>(r0)
            com.kwai.network.a.f.i = r2
            boolean r2 = r2.exists()
            if (r2 != 0) goto L51
            java.io.File r2 = com.kwai.network.a.f.i
            r2.mkdirs()
        L51:
            java.io.File r2 = com.kwai.network.a.f.i
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.f.b(android.content.Context):java.io.File");
    }

    public static File c() {
        File file;
        File dataDir;
        if (TextUtils.isEmpty(l)) {
            Context context = k;
            if (Build.VERSION.SDK_INT >= 29) {
                dataDir = new File(context.getExternalFilesDir(null).getAbsolutePath());
            } else {
                dataDir = context.getDataDir();
                if (dataDir == null) {
                    dataDir = new File(Environment.getDataDirectory().getPath() + "/data/" + context.getPackageName());
                    if (!dataDir.exists()) {
                        dataDir = new File("/data/data/" + context.getPackageName());
                    }
                }
            }
            file = new File(dataDir, "kwad_ex");
        } else {
            file = new File(l);
        }
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public static final boolean d() {
        return f();
    }

    public static boolean e() {
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                return true;
            }
            return !Environment.isExternalStorageRemovable();
        } catch (Throwable th) {
            nd.d(th);
            return false;
        }
    }

    public static String f(String str) {
        if (!TextUtils.isEmpty(str) && URLUtil.isNetworkUrl(str)) {
            try {
                return new URI(str).getHost();
            } catch (URISyntaxException e2) {
                e2.printStackTrace();
            }
        }
        return "";
    }

    public static boolean g(Context context) {
        g8 g8Var = e;
        if (g8Var == null) {
            g8Var = Process.is64Bit() ? g8.ARM64_V8A : g8.ARMEABI_V7A;
            e = g8Var;
        }
        return g8Var == g8.ARM64_V8A;
    }

    public static View a(Activity activity, int i2, int i3) {
        View view = new View(activity);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, f(activity)));
        view.setBackgroundColor(Color.argb(i3, Color.red(i2), Color.green(i2), Color.blue(i2)));
        view.setId(R$id.kwai_network_status_bar_translucent_view);
        return view;
    }

    public static String b(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return "UNKNOWN";
        }
        try {
            int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            return rotation != 0 ? rotation != 1 ? rotation != 2 ? rotation != 3 ? "UNKNOWN" : "ROTATION_270" : "ROTATION_180" : "ROTATION_90" : "ROTATION_0";
        } catch (Exception e2) {
            nd.b("DisplayUtil", "getRotationStr error", e2);
            return "UNKNOWN";
        }
    }

    public static byte[] d(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    public static String e(String str) {
        Object objB;
        Object[] objArr = {str};
        try {
            if (j == null) {
                j = Class.forName("android.os.SystemProperties");
            }
            objB = n8.b(j, "get", objArr);
        } catch (Throwable th) {
            nd.b(th);
            objB = null;
        }
        if (objB instanceof String) {
            return (String) objB;
        }
        try {
            return m8.a(Runtime.getRuntime().exec("getprop " + str).getInputStream());
        } catch (IOException e2) {
            nd.b(e2);
            return null;
        }
    }

    public static final boolean f() {
        return StringsKt.endsWith$default("1.2.21", "888", false, 2, (Object) null);
    }

    public static Boolean a(@NonNull Context context, Intent intent, t7 t7Var, boolean z) {
        if (intent == null) {
            return Boolean.FALSE;
        }
        try {
            context.startActivity(intent);
            if (t7Var != null) {
                t7Var.a(z, intent.getDataString());
            }
            return Boolean.TRUE;
        } catch (Throwable th) {
            if (t7Var != null) {
                t7Var.a(z, intent.getDataString(), th.getMessage());
            }
            return Boolean.FALSE;
        }
    }

    @NotNull
    public static final JSONObject b(@NotNull Map<String, ? extends JSONObject> toJSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(toJSONObject, "$this$toJSONObject");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ? extends JSONObject> entry : toJSONObject.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public static int c(@NonNull Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier != 0 ? resources.getBoolean(identifier) : false) {
            return f(context);
        }
        return 0;
    }

    public static boolean g() {
        KwaiCustomController kwaiCustomController;
        try {
            SdkConfig sdkConfig = b;
            if (sdkConfig == null || (kwaiCustomController = sdkConfig.mKwaiCustomController) == null) {
                return false;
            }
            return !kwaiCustomController.canUsePhoneState();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String a(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return "UNKNOWN";
        }
        try {
            int i2 = activity.getResources().getConfiguration().orientation;
            return i2 != 0 ? i2 != 1 ? i2 != 2 ? "UNKNOWN" : "LANDSCAPE" : "PORTRAIT" : "UNDEFINED";
        } catch (Exception e2) {
            nd.b("DisplayUtil", "getOrientationStr error", e2);
            return "UNKNOWN";
        }
    }

    public static boolean b(String str) {
        String upperCase;
        String str2 = f;
        if (str2 != null) {
            return str2.contains(str);
        }
        String strE = e(RomUtils.KEY_VERSION_OPPO);
        g = strE;
        if (TextUtils.isEmpty(strE)) {
            String strE2 = e(RomUtils.KEY_VERSION_VIVO);
            g = strE2;
            if (TextUtils.isEmpty(strE2)) {
                String strE3 = e(RomUtils.KEY_VERSION_EMUI);
                g = strE3;
                if (TextUtils.isEmpty(strE3)) {
                    String strE4 = e(RomUtils.KEY_VERSION_MIUI);
                    g = strE4;
                    if (TextUtils.isEmpty(strE4)) {
                        String strE5 = e(RomUtils.KEY_VERSION_ONEPLUS);
                        g = strE5;
                        if (TextUtils.isEmpty(strE5)) {
                            String strE6 = e(RomUtils.KEY_VERSION_SMARTISAN);
                            g = strE6;
                            if (TextUtils.isEmpty(strE6)) {
                                String upperCase2 = e(RomUtils.KEY_VERSION_SAMSUNG).toUpperCase();
                                String str3 = RomUtils.ROM_SAMSUNG;
                                if (!upperCase2.contains(RomUtils.ROM_SAMSUNG)) {
                                    String str4 = Build.DISPLAY;
                                    g = str4;
                                    String upperCase3 = str4.toUpperCase();
                                    str3 = RomUtils.ROM_FLYME;
                                    if (!upperCase3.contains(RomUtils.ROM_FLYME)) {
                                        g = "unknown";
                                        upperCase = Build.MANUFACTURER.toUpperCase();
                                    }
                                }
                                f = str3;
                                return f.contains(str);
                            }
                            upperCase = RomUtils.ROM_SMARTISAN;
                        } else {
                            upperCase = RomUtils.ROM_ONEPLUS;
                        }
                    } else {
                        upperCase = RomUtils.ROM_MIUI;
                    }
                } else {
                    upperCase = RomUtils.ROM_EMUI;
                }
            } else {
                upperCase = RomUtils.ROM_VIVO;
            }
        } else {
            upperCase = RomUtils.ROM_OPPO;
        }
        f = upperCase;
        return f.contains(str);
    }

    public static String a(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getApplicationContext().getPackageManager().getPackageInfo(context.getPackageName(), 64);
            return packageInfo != null ? packageInfo.versionName : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static ReportEvent b() {
        ReportEvent reportEvent = new ReportEvent();
        reportEvent.a = System.currentTimeMillis();
        reportEvent.c = UUID.randomUUID() + "";
        reportEvent.d = a();
        ReportEvent.StatPackage statPackage = new ReportEvent.StatPackage();
        ReportEvent.LaunchEvent launchEvent = new ReportEvent.LaunchEvent();
        statPackage.a = launchEvent;
        launchEvent.a = 0;
        launchEvent.b = true;
        launchEvent.c = 0;
        reportEvent.e = statPackage;
        return reportEvent;
    }

    @NotNull
    public static final String a(@NotNull String adProcessTagPrefix) {
        Intrinsics.checkNotNullParameter(adProcessTagPrefix, "$this$adProcessTagPrefix");
        return "AdProcess-" + adProcessTagPrefix;
    }

    public static String a(JSONObject jSONObject, String str, String str2) {
        try {
            return jSONObject.has(str) ? jSONObject.getString(str) : str2;
        } catch (Exception e2) {
            nd.d(e2);
            return str2;
        }
    }

    public static void b(@NonNull Throwable th) {
        CaughtExceptionMessage caughtExceptionMessage = new CaughtExceptionMessage();
        caughtExceptionMessage.i = UUID.randomUUID().toString();
        caughtExceptionMessage.a = th.toString();
        caughtExceptionMessage.F = 1;
        fa.a(th, caughtExceptionMessage, h9.a.a.b.i);
        fa.a(caughtExceptionMessage, 2);
        nd.a("AdExceptionCollector", "upload msg=" + caughtExceptionMessage);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(a(caughtExceptionMessage));
        a(arrayList, (CountDownLatch) null);
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static final void a(@NotNull Runnable runnable) {
        ExecutorService executorServiceE;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        h0 h0Var = (h0) ServiceManager.get(h0.class);
        if (h0Var == null || (executorServiceE = h0Var.e()) == null) {
            return;
        }
        executorServiceE.execute(runnable);
    }

    public static void a(String str, Object obj, StringBuffer stringBuffer, StringBuffer stringBuffer2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (obj == null) {
            return;
        }
        int i2 = 0;
        if (obj instanceof e) {
            int length = stringBuffer.length();
            if (str != null) {
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(c(str));
                stringBuffer2.append(" <\n");
                stringBuffer.append("  ");
            }
            Class<?> cls = obj.getClass();
            for (Field field : cls.getFields()) {
                int modifiers = field.getModifiers();
                String name = field.getName();
                if (!"cachedSize".equals(name) && (modifiers & 1) == 1 && (modifiers & 8) != 8 && !name.startsWith("_") && !name.endsWith("_")) {
                    Class<?> type = field.getType();
                    Object obj2 = field.get(obj);
                    if (!type.isArray() || type.getComponentType() == Byte.TYPE) {
                        a(name, obj2, stringBuffer, stringBuffer2);
                    } else {
                        int length2 = obj2 == null ? 0 : Array.getLength(obj2);
                        for (int i3 = 0; i3 < length2; i3++) {
                            a(name, Array.get(obj2, i3), stringBuffer, stringBuffer2);
                        }
                    }
                }
            }
            Method[] methods = cls.getMethods();
            int length3 = methods.length;
            while (i2 < length3) {
                String name2 = methods[i2].getName();
                if (name2.startsWith("set")) {
                    String strSubstring = name2.substring(3);
                    try {
                        if (((Boolean) cls.getMethod("has" + strSubstring, null).invoke(obj, null)).booleanValue()) {
                            a(strSubstring, cls.getMethod("get" + strSubstring, null).invoke(obj, null), stringBuffer, stringBuffer2);
                        }
                    } catch (NoSuchMethodException unused) {
                    }
                }
                i2++;
            }
            if (str != null) {
                stringBuffer.setLength(length);
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(">\n");
                return;
            }
            return;
        }
        if (obj instanceof Map) {
            String strC = c(str);
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(strC);
                stringBuffer2.append(" <\n");
                int length4 = stringBuffer.length();
                stringBuffer.append("  ");
                a("key", entry.getKey(), stringBuffer, stringBuffer2);
                a("value", entry.getValue(), stringBuffer, stringBuffer2);
                stringBuffer.setLength(length4);
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(">\n");
            }
            return;
        }
        String strC2 = c(str);
        stringBuffer2.append(stringBuffer);
        stringBuffer2.append(strC2);
        stringBuffer2.append(": ");
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (!str2.startsWith(ProxyConfig.MATCH_HTTP) && str2.length() > 200) {
                str2 = str2.substring(0, 200) + "[...]";
            }
            int length5 = str2.length();
            StringBuilder sb = new StringBuilder(length5);
            while (i2 < length5) {
                char cCharAt = str2.charAt(i2);
                if (cCharAt < ' ' || cCharAt > '~' || cCharAt == '\"' || cCharAt == '\'') {
                    sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                } else {
                    sb.append(cCharAt);
                }
                i2++;
            }
            String string = sb.toString();
            stringBuffer2.append("\"");
            stringBuffer2.append(string);
            stringBuffer2.append("\"");
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            stringBuffer2.append('\"');
            while (i2 < bArr.length) {
                int i4 = bArr[i2] & UByte.MAX_VALUE;
                if (i4 == 92 || i4 == 34) {
                    stringBuffer2.append(AbstractJsonLexerKt.STRING_ESC);
                } else {
                    if (i4 < 32 || i4 >= 127) {
                        stringBuffer2.append(String.format("\\%03o", Integer.valueOf(i4)));
                    }
                    i2++;
                }
                stringBuffer2.append((char) i4);
                i2++;
            }
            stringBuffer2.append('\"');
        } else {
            stringBuffer2.append(obj);
        }
        stringBuffer2.append("\n");
    }

    public static void b(JSONObject jSONObject, String str, String str2) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, str2);
        } catch (Throwable unused) {
        }
    }

    public static void b(URLConnection uRLConnection) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        X509TrustManager x509TrustManager;
        TrustManager[] trustManagers;
        if (uRLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnection;
            SSLSocketFactory socketFactory = null;
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                trustManagers = trustManagerFactory.getTrustManagers();
            } catch (GeneralSecurityException unused) {
                x509TrustManager = null;
            }
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    x509TrustManager = (X509TrustManager) trustManager;
                    if (x509TrustManager != null) {
                        try {
                            SSLContext sSLContext = SSLContext.getInstance("TLS");
                            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
                            socketFactory = sSLContext.getSocketFactory();
                        } catch (GeneralSecurityException unused2) {
                        }
                    }
                    if (socketFactory != null) {
                        httpsURLConnection.setSSLSocketFactory(socketFactory);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        }
    }

    public static void a(HttpURLConnection httpURLConnection, Map<String, String> map) {
        if (map == null || httpURLConnection == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public static void a(URLConnection uRLConnection) {
        if (uRLConnection instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnection).disconnect();
        }
    }

    public static void a(JSONObject jSONObject, String str, a9 a9Var) throws JSONException {
        if (jSONObject == null || a9Var == null) {
            return;
        }
        try {
            jSONObject.put(str, a9Var.toJson());
        } catch (JSONException unused) {
        }
    }

    public static <T> void a(JSONObject jSONObject, String str, Map<String, T> map) throws JSONException {
        if (jSONObject == null || map == null) {
            return;
        }
        try {
            jSONObject.put(str, a(map));
        } catch (JSONException unused) {
        }
    }

    public static boolean a(String str, @androidx.annotation.Nullable e3 e3Var) {
        String str2;
        if (e3Var == null) {
            str2 = "riaidModelValid riaidModelModel is null";
        } else if (TextUtils.isEmpty(e3Var.i)) {
            str2 = "riaidModelValid riaidModelModel.key is empty";
        } else {
            if (e3Var.i.startsWith(str)) {
                nd.d("AllianceRiaidUtil", "riaidModelValid is valid");
                return true;
            }
            str2 = "riaidModelValid riaidModelModel.key not start with " + str;
        }
        nd.c("AllianceRiaidUtil", str2);
        return false;
    }

    public static boolean a(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static void a(Activity activity, @IntRange(from = 0, to = ScatterMapKt.Sentinel) int i2) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        View viewFindViewById = viewGroup.findViewById(R$id.kwai_network_status_bar_translucent_view);
        if (viewFindViewById == null) {
            viewGroup.addView(a(activity, ViewCompat.MEASURED_STATE_MASK, i2));
            return;
        }
        if (viewFindViewById.getVisibility() == 8) {
            viewFindViewById.setVisibility(0);
        }
        viewFindViewById.setBackgroundColor(Color.argb(i2, 0, 0, 0));
    }

    public static ReportEvent.CommonPackage a() {
        DeviceInfo deviceInfoM11888oOooOoOooO = DeviceInfo.m11888oOooOoOooO();
        ReportEvent.CommonPackage commonPackage = new ReportEvent.CommonPackage();
        ReportEvent.IdentityPackage identityPackage = new ReportEvent.IdentityPackage();
        identityPackage.a = TextUtils.isEmpty(deviceInfoM11888oOooOoOooO.f13272OoOO0OoOO0) ? "" : deviceInfoM11888oOooOoOooO.f13272OoOO0OoOO0;
        ReportEvent.AppPackage appPackage = new ReportEvent.AppPackage();
        appPackage.a = 1;
        appPackage.b = TextUtils.isEmpty(deviceInfoM11888oOooOoOooO.f13248O0O0oO0O0o) ? "" : deviceInfoM11888oOooOoOooO.f13248O0O0oO0O0o;
        appPackage.c = "nomal";
        appPackage.d = "1.2.21";
        appPackage.e = 10221;
        appPackage.f = "com.kwai.network";
        appPackage.g = "KwaiAdSDK";
        ReportEvent.DevicePackage devicePackage = new ReportEvent.DevicePackage();
        devicePackage.a = TextUtils.isEmpty(deviceInfoM11888oOooOoOooO.f13259O0oooO0ooo) ? "" : deviceInfoM11888oOooOoOooO.f13259O0oooO0ooo;
        devicePackage.b = TextUtils.isEmpty(deviceInfoM11888oOooOoOooO.f13249O0OOoO0OOo) ? "" : deviceInfoM11888oOooOoOooO.f13249O0OOoO0OOo;
        devicePackage.c = TextUtils.isEmpty(deviceInfoM11888oOooOoOooO.f13261OOOoOOOo) ? "" : deviceInfoM11888oOooOoOooO.f13261OOOoOOOo;
        ReportEvent.NetworkPackage networkPackage = new ReportEvent.NetworkPackage();
        int i2 = deviceInfoM11888oOooOoOooO.f13247O00ooO00oo;
        int i3 = 2;
        if (i2 != 100) {
            if (i2 != 2) {
                i3 = 4;
                if (i2 != 3) {
                    i3 = i2 != 4 ? i2 != 5 ? 0 : 7 : 3;
                }
            } else {
                i3 = 5;
            }
        }
        networkPackage.a = i3;
        networkPackage.b = TextUtils.isEmpty(deviceInfoM11888oOooOoOooO.f13262OOo0OOo0) ? "" : deviceInfoM11888oOooOoOooO.f13262OOo0OOo0;
        ReportEvent.LocationPackage locationPackage = new ReportEvent.LocationPackage();
        GeoInfo geoInfo = deviceInfoM11888oOooOoOooO.f13282oOOoooOOoo;
        if (geoInfo != null) {
            locationPackage.a = TextUtils.isEmpty(geoInfo.f13289O00ooO00oo) ? "" : deviceInfoM11888oOooOoOooO.f13282oOOoooOOoo.f13289O00ooO00oo;
            GeoInfo geoInfo2 = deviceInfoM11888oOooOoOooO.f13282oOOoooOOoo;
            locationPackage.b = geoInfo2.f13290oOOoooOOoo;
            locationPackage.c = geoInfo2.f13288O000oO000o;
        }
        commonPackage.a = identityPackage;
        commonPackage.b = appPackage;
        commonPackage.c = devicePackage;
        commonPackage.d = networkPackage;
        commonPackage.e = locationPackage;
        commonPackage.f = new ArrayList<>();
        commonPackage.g = "1.2.21";
        commonPackage.h = "";
        return commonPackage;
    }

    public static boolean a(@NonNull Throwable th) {
        ArrayList arrayList = new ArrayList(5);
        for (int i2 = 0; i2 < 5; i2++) {
            arrayList.add(th.getStackTrace());
            th = th.getCause();
            if (th == null) {
                break;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (a((StackTraceElement[]) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static <T> T a(T t, @androidx.annotation.Nullable String str) {
        if (t == null) {
            nd.b(new NullPointerException("Argument cannot be null " + str));
        }
        return t;
    }

    public static String a(String str, @androidx.annotation.Nullable String str2) {
        if (TextUtils.isEmpty(str)) {
            nd.b(new NullPointerException("Argument cannot be null " + str2));
        }
        return str;
    }

    public static ReportEvent a(@NonNull ExceptionMessage exceptionMessage) {
        SharedPreferences sharedPreferences;
        ReportEvent reportEvent = new ReportEvent();
        reportEvent.a = exceptionMessage.p;
        Context context = aa.a;
        long j2 = (context == null || (sharedPreferences = context.getSharedPreferences("ksadsdk_crashseq", 0)) == null) ? 0L : sharedPreferences.getLong("crashseq", 1L);
        Context context2 = aa.a;
        long j3 = 1 + j2;
        if (context2 != null) {
            SharedPreferences.Editor editorEdit = context2.getSharedPreferences("ksadsdk_crashseq", 0).edit();
            editorEdit.putLong("crashseq", j3);
            editorEdit.commit();
        }
        reportEvent.b = j2;
        String str = exceptionMessage.k;
        String str2 = "Unknown";
        if (!TextUtils.isEmpty(str) && !"Unknown".equals(str)) {
            try {
                String strOptString = new JSONObject(str).optString(g9.g);
                if (!TextUtils.isEmpty(strOptString)) {
                    str2 = strOptString;
                }
            } catch (Exception e2) {
                nd.d(e2);
            }
        }
        reportEvent.c = str2;
        reportEvent.d = a();
        ReportEvent.StatPackage statPackage = new ReportEvent.StatPackage();
        ReportEvent.ExceptionEvent exceptionEvent = new ReportEvent.ExceptionEvent();
        statPackage.b = exceptionEvent;
        exceptionEvent.a = exceptionMessage.e;
        exceptionEvent.b = exceptionMessage.toJson().toString();
        exceptionEvent.c = new ReportEvent.UrlPackage();
        reportEvent.e = statPackage;
        return reportEvent;
    }

    public static boolean a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return false;
        }
        String[] strArrB = h9.a.a.a.b();
        if (strArrB == null || strArrB.length == 0) {
            return true;
        }
        boolean z = false;
        for (String str : strArrB) {
            int length = stackTraceElementArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = false;
                    break;
                }
                String className = stackTraceElementArr[i2].getClassName();
                if (!TextUtils.isEmpty(className) && className.contains(str)) {
                    nd.a("AdExceptionCollector", "CrashFilter filterTags element className=" + className + " filter tag=" + str);
                    z = true;
                    break;
                }
                i2++;
            }
            if (z) {
                break;
            }
        }
        if (z) {
            for (String str2 : h9.a.a.a.a()) {
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    String className2 = stackTraceElement.getClassName();
                    if (!TextUtils.isEmpty(className2) && className2.contains(str2)) {
                        nd.a("AdExceptionCollector", "CrashFilter excludeTags element className=" + className2 + " exclude tag=" + str2);
                        return false;
                    }
                }
            }
        }
        return z;
    }

    public static boolean a(@androidx.annotation.Nullable Context context, @NonNull u7 u7Var) {
        nd.d("LandPageUtil", "openLandPage url:" + u7Var.a + " deepLink:" + u7Var.b);
        if (context == null) {
            nd.c("LandPageUtil", "openLandPage failed context is null");
            t7 t7Var = u7Var.c;
            if (t7Var != null) {
                t7Var.a(false, null, com.thinkup.expressad.foundation.on.m.m.o);
            }
            return false;
        }
        Intent intentA = a(context, u7Var.b, false);
        if (intentA == null) {
            intentA = a(context, u7Var.a, false);
        }
        if (intentA != null) {
            return a(context, intentA, u7Var.c, false).booleanValue();
        }
        nd.f("LandPageUtil", "openLandPage failed url and deepLink is invalid");
        return (a(context, a(context, u7Var.b, true), u7Var.c, true).booleanValue() ? Boolean.TRUE : a(context, a(context, u7Var.a, true), u7Var.c, true)).booleanValue();
    }

    public static <T> JSONObject a(Map<String, T> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            try {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.lang.String> a(java.lang.String[] r8, int r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.f.a(java.lang.String[], int):java.util.List");
    }

    public static void a(JSONObject jSONObject, String str, double d2) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, d2);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject, String str, int i2) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, i2);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject, String str, long j2) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, j2);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, obj);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject, String str, List<?> list) throws JSONException {
        if (jSONObject == null || list == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        boolean z = false;
        for (Object obj : list) {
            if (obj instanceof a9) {
                jSONArray.put(((a9) obj).toJson());
            } else if ((obj instanceof String) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof JSONObject) || (obj instanceof JSONArray) || (obj instanceof Double) || (obj instanceof Boolean)) {
                jSONArray.put(obj);
            } else if (!(obj instanceof Float)) {
                break;
            } else {
                try {
                    jSONArray.put(((Float) obj).floatValue());
                } catch (JSONException unused) {
                }
            }
            z = true;
        }
        if (z) {
            a(jSONObject, str, jSONArray);
        }
    }

    public static void a(JSONObject jSONObject, String str, JSONArray jSONArray) {
        if (jSONObject == null || jSONArray == null || jSONArray.length() == 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.put(str, jSONArray);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.put(str, jSONObject2);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.put(str, z);
        } catch (Throwable unused) {
        }
    }

    public static void a(List<ReportEvent> list, @androidx.annotation.Nullable CountDownLatch countDownLatch) {
        e0 e0Var;
        nd.a("AdExceptionCollector", "CrashReportRequestManager request");
        if (list == null || list.size() <= 0 || (e0Var = (e0) ServiceManager.get(e0.class)) == null) {
            return;
        }
        e0Var.a(new y9(list), new z9(String.class, new y9(list), list, countDownLatch));
    }
}
