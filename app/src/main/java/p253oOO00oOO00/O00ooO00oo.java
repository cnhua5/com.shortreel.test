package p253oOO00oOO00;

import android.app.Application;
import android.widget.Toast;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* renamed from: oOO00ʮoOO00ࢣʮ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public class O00ooO00oo extends O0Oo0O0Oo0 {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean f18038oOooooOooo;

    public O00ooO00oo(Application application) {
        super(application);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m17949oOooooOooo() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (f18038oOooooOooo) {
            return;
        }
        f18038oOooooOooo = true;
        try {
            Method declaredMethod = Toast.class.getDeclaredMethod("getService", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            if (objInvoke == null) {
                return;
            }
            if (Proxy.isProxyClass(objInvoke.getClass()) && (Proxy.getInvocationHandler(objInvoke) instanceof O000oO000o)) {
                return;
            }
            Object objNewProxyInstance = Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{Class.forName("android.app.INotificationManager")}, new O000oO000o(objInvoke));
            Field declaredField = Toast.class.getDeclaredField("sService");
            declaredField.setAccessible(true);
            declaredField.set(null, objNewProxyInstance);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.Toast, p257oOO0oOO0.InterfaceC6518oOooOoOooO
    public void show() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m17949oOooooOooo();
        super.show();
    }
}
