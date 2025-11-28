package p205o0OOo0OO;

import android.os.Build;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;

/* renamed from: o0OOΤo0OOිΤ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class oOooOoOooO {

    /* renamed from: o0OOΤo0OOිΤ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static class C0688oOooOoOooO implements InvocationHandler {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Object f17096oOooOoOooO;

        public C0688oOooOoOooO(Object obj) {
            this.f17096oOooOoOooO = obj;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return oOooOoOooO.m16876oOOoooOOoo(method, this.f17096oOooOoOooO.getClass().getClassLoader()).invoke(this.f17096oOooOoOooO, objArr);
            } catch (InvocationTargetException e) {
                throw e.getTargetException();
            } catch (ReflectiveOperationException e2) {
                throw new RuntimeException("Reflection failed for method " + method, e2);
            }
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public Object m16880oOooOoOooO() {
            return this.f17096oOooOoOooO;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Object m16874O000oO000o(InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return ((C0688oOooOoOooO) invocationHandler).m16880oOooOoOooO();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean m16875O00ooO00oo() {
        String str = Build.TYPE;
        return "eng".equals(str) || "userdebug".equals(str);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Method m16876oOOoooOOoo(Method method, ClassLoader classLoader) throws ClassNotFoundException {
        return Class.forName(method.getDeclaringClass().getName(), true, classLoader).getDeclaredMethod(method.getName(), method.getParameterTypes());
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static InvocationHandler m16877oOoOoOoO(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C0688oOooOoOooO(obj);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Object m16878oOooOoOooO(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(oOooOoOooO.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m16879oOooooOooo(Collection collection, String str) {
        if (collection.contains(str)) {
            return true;
        }
        if (!m16875O00ooO00oo()) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(":dev");
        return collection.contains(sb.toString());
    }
}
