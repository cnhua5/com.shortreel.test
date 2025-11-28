package p186o00o0o00o0;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.applog.log.LoggerImpl;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* renamed from: o00o0Ʃo00o0శƩ.Oo0OoƃOo0Oo෦ƃ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6223Oo0OoOo0Oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final CharSequence f16605oOooOoOooO = "amigo";

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final CharSequence f16606oOooooOooo = "funtouch";

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final AbstractC6287oOo00oOo00 f16604oOoOoOoO = new oOooOoOooO();

    /* renamed from: o00o0Ʃo00o0శƩ.Oo0OoƃOo0Oo෦ƃ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO extends AbstractC6287oOo00oOo00 {
        @Override // p186o00o0o00o0.AbstractC6287oOo00oOo00
        /* renamed from: oOooOęoOooOၑę */
        public Object mo16373oOooOoOooO(Object[] objArr) {
            try {
                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                return Boolean.valueOf("harmony".equals(cls.getMethod("getOsBrand", null).invoke(cls, null)));
            } catch (Throwable unused) {
                return Boolean.FALSE;
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m16488O000oO000o() {
        return Class.forName("miui.os.Build").getName().length() > 0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m16489oOOoooOOoo() {
        String str = Build.MANUFACTURER;
        return (str == null ? "" : str.trim()).toUpperCase().contains("HUAWEI");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m16490oOoOoOoO() {
        String str = Build.DISPLAY;
        return (!TextUtils.isEmpty(str) && str.contains("Flyme")) || "flyme".equals(Build.USER);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m16491oOooOoOooO(String str) {
        BufferedReader bufferedReader;
        Process processExec;
        String strM16510oOooOoOooO = AbstractC6234Ooo0oOoo0o.m16510oOooOoOooO(str);
        if (!TextUtils.isEmpty(strM16510oOooOoOooO)) {
            return strM16510oOooOoOooO;
        }
        String line = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            processExec = Runtime.getRuntime().exec("getprop " + str);
            bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            line = bufferedReader.readLine();
            processExec.destroy();
        } catch (Throwable th2) {
            th = th2;
            try {
                LoggerImpl.global().error("getSysPropByExec error", th, new Object[0]);
                return line;
            } finally {
                AbstractC6307ooO0OooO0O.m16647O0o00O0o00(bufferedReader);
            }
        }
        return line;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m16492oOooooOooo() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().contains("oppo") || str.toLowerCase().contains("realme");
    }
}
