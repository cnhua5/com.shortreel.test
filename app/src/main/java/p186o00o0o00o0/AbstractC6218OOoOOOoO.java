package p186o00o0o00o0;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: o00o0Ʃo00o0శƩ.OOoOɄOOoOаɄ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6218OOoOOOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Map f16593oOooOoOooO = new ConcurrentHashMap();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Map f16594oOooooOooo = new ConcurrentHashMap();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m16482oOOoooOOoo(Context context) {
        PackageInfo packageInfoM16485oOooooOooo = m16485oOooooOooo(context, context.getPackageName(), 0);
        return packageInfoM16485oOooooOooo != null ? packageInfoM16485oOooooOooo.versionName : "";
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m16483oOoOoOoO(Context context, String str) {
        boolean zEquals;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        String str2 = context.hashCode() + "@" + str;
        Map map = f16593oOooOoOooO;
        synchronized (map) {
            try {
                if (!map.containsKey(str2)) {
                    try {
                        map.put(str2, Boolean.valueOf(context.getPackageManager().getPackageInfo(str, 16384) != null));
                    } catch (Throwable unused) {
                        f16593oOooOoOooO.put(str2, Boolean.FALSE);
                    }
                }
                zEquals = Boolean.TRUE.equals(f16593oOooOoOooO.get(str2));
            } catch (Throwable th) {
                throw th;
            }
        }
        return zEquals;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m16484oOooOoOooO(Context context) {
        PackageInfo packageInfoM16485oOooooOooo = m16485oOooooOooo(context, context.getPackageName(), 0);
        if (packageInfoM16485oOooooOooo != null) {
            return packageInfoM16485oOooooOooo.versionCode;
        }
        return 0;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static PackageInfo m16485oOooooOooo(Context context, String str, int i) {
        PackageInfo packageInfo;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        String str2 = i + ":" + context.hashCode() + "@" + str;
        Map map = f16594oOooooOooo;
        synchronized (map) {
            if (!map.containsKey(str2)) {
                try {
                    map.put(str2, context.getPackageManager().getPackageInfo(str, i));
                } catch (Throwable unused) {
                }
            }
            packageInfo = (PackageInfo) f16594oOooooOooo.get(str2);
        }
        return packageInfo;
    }
}
