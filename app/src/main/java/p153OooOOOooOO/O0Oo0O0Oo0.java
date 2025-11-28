package p153OooOOOooOO;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.g;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.core.di.ServiceProvider;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import kotlin.UByte;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: OooOOɲOooOOҍɲ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class O0Oo0O0Oo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final char[] f4435oOooOoOooO = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 OooOOɲOooOOҍɲ.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę, still in use, count: 1, list:
  (r0v0 OooOOɲOooOOҍɲ.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę) from 0x0084: INVOKE (r5v5 java.util.HashMap), ("x86"), (r0v0 OooOOɲOooOOҍɲ.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:133)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* renamed from: OooOOɲOooOOҍɲ.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {
        X86_32,
        X86_64,
        ARM_UNKNOWN,
        PPC,
        PPC64,
        ARMV6,
        ARMV7,
        UNKNOWN,
        ARMV7S,
        ARM64;


        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
        public static final Map f4445O0oO0O0oO0;

        static {
            HashMap map = new HashMap(4);
            f4445O0oO0O0oO0 = map;
            map.put("armeabi-v7a", new oOooOoOooO());
            map.put("armeabi", new oOooOoOooO());
            map.put("arm64-v8a", new oOooOoOooO());
            map.put("x86", new oOooOoOooO());
        }

        public oOooOoOooO() {
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static oOooOoOooO m3761oOooooOooo() {
            String str = Build.CPU_ABI;
            if (TextUtils.isEmpty(str)) {
                O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Architecture#getValue()::Build.CPU_ABI returned null or empty");
                return UNKNOWN;
            }
            oOooOoOooO oooooooooo = (oOooOoOooO) f4445O0oO0O0oO0.get(str.toLowerCase(Locale.US));
            return oooooooooo == null ? UNKNOWN : oooooooooo;
        }

        public static oOooOoOooO valueOf(String str) {
            return (oOooOoOooO) Enum.valueOf(oOooOoOooO.class, str);
        }

        public static oOooOoOooO[] values() {
            return (oOooOoOooO[]) f4446O0oOOO0oOO.clone();
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m3732O000oO000o(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m3733O00ooO00oo(Closeable closeable, String str) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o(str, e);
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static void m3734O0O0oO0O0o(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static String m3735O0OOoO0OOo(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (str != null) {
                    arrayList.add(str.replace("-", "").toLowerCase(Locale.US));
                }
            }
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            String string = sb.toString();
            if (string.length() > 0) {
                return m3754Oo0oOOo0oO(string);
            }
        }
        return null;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean m3736O0Oo0O0Oo0(Context context, String str, boolean z) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            int iM3743O0oOoO0oOo = m3743O0oOoO0oOo(context, str, "bool");
            if (iM3743O0oOoO0oOo > 0) {
                return resources.getBoolean(iM3743O0oOoO0oOo);
            }
            int iM3743O0oOoO0oOo2 = m3743O0oOoO0oOo(context, str, "string");
            if (iM3743O0oOoO0oOo2 > 0) {
                return Boolean.parseBoolean(context.getString(iM3743O0oOoO0oOo2));
            }
        }
        return z;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static List m3737O0OooO0Ooo(Context context) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        int iM3743O0oOoO0oOo = m3743O0oOoO0oOo(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iM3743O0oOoO0oOo2 = m3743O0oOoO0oOo(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iM3743O0oOoO0oOo3 = m3743O0oOoO0oOo(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (iM3743O0oOoO0oOo == 0 || iM3743O0oOoO0oOo2 == 0 || iM3743O0oOoO0oOo3 == 0) {
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo(String.format("Could not find resources: %d %d %d", Integer.valueOf(iM3743O0oOoO0oOo), Integer.valueOf(iM3743O0oOoO0oOo2), Integer.valueOf(iM3743O0oOoO0oOo3)));
            return arrayList;
        }
        String[] stringArray = context.getResources().getStringArray(iM3743O0oOoO0oOo);
        String[] stringArray2 = context.getResources().getStringArray(iM3743O0oOoO0oOo2);
        String[] stringArray3 = context.getResources().getStringArray(iM3743O0oOoO0oOo3);
        if (stringArray.length != stringArray3.length || stringArray2.length != stringArray3.length) {
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo(String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length)));
            return arrayList;
        }
        for (int i = 0; i < stringArray3.length; i++) {
            arrayList.add(new O00ooO00oo(stringArray[i], stringArray2[i], stringArray3[i]));
        }
        return arrayList;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static int m3738O0o00O0o00() {
        return oOooOoOooO.m3761oOooooOooo().ordinal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static int m3739O0o0OO0o0O() {
        boolean zM3751Oo0OOOo0OO = m3751Oo0OOOo0OO();
        ?? r0 = zM3751Oo0OOOo0OO;
        if (m3752Oo0OoOo0Oo()) {
            r0 = (zM3751Oo0OOOo0OO ? 1 : 0) | 2;
        }
        return m3750Oo00oOo00o() ? r0 | 4 : r0;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static String m3740O0o0oO0o0o(Context context) {
        int iM3743O0oOoO0oOo = m3743O0oOoO0oOo(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iM3743O0oOoO0oOo == 0) {
            iM3743O0oOoO0oOo = m3743O0oOoO0oOo(context, "com.crashlytics.android.build_id", "string");
        }
        if (iM3743O0oOoO0oOo != 0) {
            return context.getResources().getString(iM3743O0oOoO0oOo);
        }
        return null;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static boolean m3741O0oO0O0oO0(Context context) {
        return (m3751Oo0OOOo0OO() || ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) == null) ? false : true;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static String m3742O0oOOO0oOO(Context context) throws Resources.NotFoundException {
        int i = context.getApplicationContext().getApplicationInfo().icon;
        if (i <= 0) {
            return context.getPackageName();
        }
        try {
            String resourcePackageName = context.getResources().getResourcePackageName(i);
            return "android".equals(resourcePackageName) ? context.getPackageName() : resourcePackageName;
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static int m3743O0oOoO0oOo(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, m3742O0oOOO0oOO(context));
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static SharedPreferences m3744O0oo0O0oo0(Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static String m3745O0oooO0ooo(String str, String str2) {
        return m3747OOOoOOOo(str.getBytes(), str2);
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static String m3746O0ooO0oo(Context context) {
        int iM3743O0oOoO0oOo = m3743O0oOoO0oOo(context, "com.google.firebase.crashlytics.version_control_info", "string");
        if (iM3743O0oOoO0oOo == 0) {
            return null;
        }
        return context.getResources().getString(iM3743O0oOoO0oOo);
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static String m3747OOOoOOOo(byte[] bArr, String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return m3748OOo0OOo0(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Could not create hashing algorithm: " + str + ", returning empty string.", e);
            return "";
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static String m3748OOo0OOo0(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = b & UByte.MAX_VALUE;
            int i3 = i * 2;
            char[] cArr2 = f4435oOooOoOooO;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static boolean m3749OOoOOOoO(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static boolean m3750Oo00oOo00o() {
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static boolean m3751Oo0OOOo0OO() {
        if (Build.PRODUCT.contains(ServiceProvider.NAMED_SDK)) {
            return true;
        }
        String str = Build.HARDWARE;
        return str.contains("goldfish") || str.contains("ranchu");
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static boolean m3752Oo0OoOo0Oo() {
        boolean zM3751Oo0OOOo0OO = m3751Oo0OOOo0OO();
        String str = Build.TAGS;
        if ((zM3751Oo0OOOo0OO || str == null || !str.contains("test-keys")) && !new File("/system/app/Superuser.apk").exists()) {
            return !zM3751Oo0OOOo0OO && new File("/system/xbin/su").exists();
        }
        return true;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public static boolean m3753Oo0o0Oo0o0(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static String m3754Oo0oOOo0oO(String str) {
        return m3745O0oooO0ooo(str, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public static String m3755OoO0OoO0(InputStream inputStream) {
        Scanner scannerUseDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        try {
            String next = scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
            scannerUseDelimiter.close();
            return next;
        } catch (Throwable th) {
            if (scannerUseDelimiter != null) {
                try {
                    scannerUseDelimiter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m3756oOOoooOOoo(Context context) {
        if (!m3732O000oO000o(context, g.b)) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static long m3757oOoOoOoO(String str) {
        long blockSize = new StatFs(str).getBlockSize();
        return (r0.getBlockCount() * blockSize) - (blockSize * r0.getAvailableBlocks());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static long m3758oOooOoOooO(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static synchronized long m3759oOooooOooo(Context context) {
        ActivityManager.MemoryInfo memoryInfo;
        memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }
}
