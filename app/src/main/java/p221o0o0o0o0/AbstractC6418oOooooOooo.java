package p221o0o0o0o0;

import java.lang.reflect.InvocationTargetException;
import org.greenrobot.eventbus.android.AndroidComponentsImpl;

/* renamed from: o0o0Φo0o0߂Φ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC6418oOooooOooo {
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m17221oOoOoOoO() {
        try {
            return Class.forName("android.os.Looper").getDeclaredMethod("getMainLooper", null).invoke(null, null) != null;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m17222oOooOoOooO() {
        try {
            int i = AndroidComponentsImpl.f19833oOOoooOOoo;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static AbstractC6417oOooOoOooO m17223oOooooOooo() {
        try {
            int i = AndroidComponentsImpl.f19833oOOoooOOoo;
            return (AbstractC6417oOooOoOooO) AndroidComponentsImpl.class.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }
}
