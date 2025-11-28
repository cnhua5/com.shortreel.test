package com.bytedance.sdk.shortplay.a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebSettings;
import androidx.annotation.Nullable;
import com.adjust.sdk.Constants;
import com.apm.insight.MonitorCrash;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.UByte;

/* loaded from: classes4.dex */
public final class g {
    private static String b;
    private static String d;
    private static String e;
    private static volatile String f;
    private static volatile String g;
    private static File h;
    private static MessageDigest i;
    private static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static boolean c = false;

    @Nullable
    public static String a() {
        IAppLogInstance iAppLogInstance = d.a;
        if (iAppLogInstance != null) {
            String did = iAppLogInstance.getDid();
            if (!TextUtils.isEmpty(did)) {
                b = did;
                j.b(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, did);
            }
        }
        if (TextUtils.isEmpty(b)) {
            b = j.a(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, null);
        }
        return b;
    }

    public static String b() {
        StringBuilder sb;
        String str;
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        if (language.equalsIgnoreCase(com.thinkup.expressad.video.dynview.o.o.mno)) {
            String script = locale.getScript();
            if (TextUtils.isEmpty(script)) {
                String country = locale.getCountry();
                if (com.thinkup.expressad.video.dynview.o.o.noo.equalsIgnoreCase(country) || com.thinkup.expressad.video.dynview.o.o.nom.equalsIgnoreCase(country) || "MO".equalsIgnoreCase(country)) {
                    sb = new StringBuilder();
                    sb.append(language);
                    str = "_hant";
                } else {
                    sb = new StringBuilder();
                    sb.append(language);
                    str = "_hans";
                }
                sb.append(str);
            } else {
                sb = new StringBuilder();
                sb.append(language);
                sb.append("_");
                sb.append(script);
            }
            language = sb.toString();
        }
        return language.toLowerCase(Locale.US);
    }

    public static String c() {
        String strA = j.a("gaid", "");
        if (TextUtils.isEmpty(strA) && !c) {
            c = true;
            try {
                strA = AdvertisingIdClient.getAdvertisingIdInfo(l.a()).getId();
                if (!TextUtils.isEmpty(strA)) {
                    j.b("gaid", strA);
                }
            } catch (Throwable unused) {
            }
        }
        return strA;
    }

    public static String d() {
        if (TextUtils.isEmpty(d)) {
            try {
                d = WebSettings.getDefaultUserAgent(l.a());
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(d)) {
                try {
                    d = System.getProperty("http.agent");
                } catch (Throwable unused2) {
                    d = "unknow";
                }
            }
        }
        return d;
    }

    @Nullable
    public static String e() {
        if (TextUtils.isEmpty(e)) {
            try {
                Context contextA = l.a();
                byte[] byteArray = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 64).signatures[0].toByteArray();
                StringBuilder sb = new StringBuilder();
                for (byte b2 : MessageDigest.getInstance("SHA1").digest(byteArray)) {
                    sb.append(Integer.toHexString((b2 & UByte.MAX_VALUE) | 256).substring(1, 3));
                }
                e = sb.toString();
            } catch (Exception unused) {
            }
        }
        return e;
    }

    public static String f() {
        if (TextUtils.isEmpty(f)) {
            try {
                f = l.a().getResources().getConfiguration().locale.getCountry();
            } catch (Throwable th) {
                e.a("getCountry error", th);
            }
        }
        return f;
    }

    public static String g() {
        if (TextUtils.isEmpty(g)) {
            try {
                g = l.a().getPackageManager().getPackageInfo(l.a().getPackageName(), 0).versionName;
            } catch (Throwable th) {
                e.a("getVersionName error", th);
            }
        }
        return g;
    }

    public static String h() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String i() {
        String languageTag = Locale.getDefault().toLanguageTag();
        return !TextUtils.isEmpty(languageTag) ? languageTag : "";
    }

    public static String j() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / Constants.ONE_HOUR;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            rawOffset = 12;
        }
        int i2 = -rawOffset;
        return (i2 >= 0 ? "Etc/GMT+" : "Etc/GMT").concat(String.valueOf(i2));
    }

    public static String k() {
        PSSDK.Config configB = l.b();
        return (configB == null || TextUtils.isEmpty(configB.userId)) ? a() : configB.userId;
    }

    @Nullable
    public static File l() {
        File file = h;
        if (file != null) {
            return file;
        }
        Context contextA = l.a();
        if (contextA != null) {
            h = new File(contextA.getCacheDir(), "pssdk");
        }
        return h;
    }

    public static void a(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        try {
            if (file.isFile()) {
                file.delete();
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        a(file2);
                    } else {
                        try {
                            file2.delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
            file.delete();
        } catch (Throwable unused2) {
        }
    }

    public static void b(String str) {
        PSSDK.Config configB = l.b();
        if (TextUtils.isEmpty(str) || configB == null || !configB.debug) {
            return;
        }
        boolean zA = n.a();
        int length = str.length();
        int i2 = 1;
        int i3 = length % 3572 == 0 ? length / 3572 : (length / 3572) + 1;
        int i4 = 3572;
        int i5 = 0;
        while (i2 <= i3) {
            if (i4 >= length) {
                e.a(i3 + "-" + i2 + ":" + str.substring(i5));
                return;
            }
            e.a(i3 + "-" + i2 + ":" + str.substring(i5, i4));
            int i6 = i4 + 3572;
            if (!zA && i2 % 20 == 0) {
                SystemClock.sleep(1L);
            }
            i2++;
            i5 = i4;
            i4 = i6;
        }
    }

    public static String c(String str) throws UnsupportedEncodingException {
        try {
            MessageDigest messageDigest = i;
            if (messageDigest == null) {
                i = MessageDigest.getInstance("MD5");
            } else {
                messageDigest.reset();
            }
            i.update(str.getBytes("UTF-8"));
            byte[] bArrDigest = i.digest();
            char[] cArr = new char[bArrDigest.length * 2];
            int i2 = 0;
            for (byte b2 : bArrDigest) {
                int i3 = b2 & UByte.MAX_VALUE;
                int i4 = i2 + 1;
                char[] cArr2 = a;
                cArr[i2] = cArr2[i3 >> 4];
                i2 += 2;
                cArr[i4] = cArr2[b2 & 15];
            }
            return new String(cArr, 0, bArrDigest.length * 2);
        } catch (Exception unused) {
            return "";
        }
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str) || str.equals(b)) {
            return;
        }
        j.b(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, str);
        b = str;
        MonitorCrash monitorCrash = b.d;
        if (monitorCrash != null) {
            monitorCrash.config().setDeviceId(str);
            if (b.e || TextUtils.isEmpty(str)) {
                return;
            }
            b.a(str);
        }
    }
}
