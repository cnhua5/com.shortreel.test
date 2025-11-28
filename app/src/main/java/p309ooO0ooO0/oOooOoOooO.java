package p309ooO0ooO0;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.IAppLogInstance;
import com.pandora.common.applog.AppLogWrapper;

/* renamed from: ooO0ˬooO0ၱˬ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Class f18644oOooOoOooO;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m18624oOoOoOoO() {
        try {
            return m18625oOooOoOooO() != null;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Class m18625oOooOoOooO() {
        Class cls;
        synchronized (oOooOoOooO.class) {
            try {
                if (f18644oOooOoOooO == null) {
                    IAppLogInstance iAppLogInstance = AppLog.a;
                    f18644oOooOoOooO = AppLog.class;
                }
                cls = f18644oOooOoOooO;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cls;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m18626oOooooOooo(Context context, String str, String str2, String str3, boolean z, boolean z2) {
        if (context == null) {
            return;
        }
        AbstractC6606oOooooOooo.m18630oOooOoOooO("AppLogUtils", "init appid:" + str + ", channel:" + str3);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AppLogWrapper.init(context, str, str2, str3, z, z2);
    }
}
