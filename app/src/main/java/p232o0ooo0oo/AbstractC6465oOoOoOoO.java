package p232o0ooo0oo;

import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: o0ooɜo0ooșɜ.oOoOŞoOoO๓Ş */
/* loaded from: classes4.dex */
public abstract class AbstractC6465oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę */
    public static Method f17704oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public static Method f17705oOooooOooo;

    /* renamed from: oOOooşoOOooವş */
    public static void m17689oOOoooOOoo(Bundle bundle, String str, IBinder iBinder) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method = f17705oOooooOooo;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                f17705oOooooOooo = method2;
                method2.setAccessible(true);
                method = f17705oOooooOooo;
            } catch (NoSuchMethodException e) {
                AbstractC6447O0oo0O0oo0.m17408O0O0oO0O0o("BundleUtil", "Failed to retrieve putIBinder method", e);
                return;
            }
        }
        try {
            method.invoke(bundle, str, iBinder);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
            AbstractC6447O0oo0O0oo0.m17408O0O0oO0O0o("BundleUtil", "Failed to invoke putIBinder via reflection", e2);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static void m17690oOoOoOoO(Bundle bundle, String str, IBinder iBinder) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 18) {
            bundle.putBinder(str, iBinder);
        } else {
            m17689oOOoooOOoo(bundle, str, iBinder);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static IBinder m17691oOooOoOooO(Bundle bundle, String str) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 18 ? bundle.getBinder(str) : m17692oOooooOooo(bundle, str);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static IBinder m17692oOooooOooo(Bundle bundle, String str) throws NoSuchMethodException, SecurityException {
        Method method = f17704oOooOoOooO;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("getIBinder", String.class);
                f17704oOooOoOooO = method2;
                method2.setAccessible(true);
                method = f17704oOooOoOooO;
            } catch (NoSuchMethodException e) {
                AbstractC6447O0oo0O0oo0.m17408O0O0oO0O0o("BundleUtil", "Failed to retrieve getIBinder method", e);
                return null;
            }
        }
        try {
            return (IBinder) method.invoke(bundle, str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
            AbstractC6447O0oo0O0oo0.m17408O0O0oO0O0o("BundleUtil", "Failed to invoke getIBinder via reflection", e2);
            return null;
        }
    }
}
