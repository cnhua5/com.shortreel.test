package com.thinkup.expressad.atsignalcommon.windvane;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: classes7.dex */
public class oo {

    public static abstract class m<T> implements InvocationHandler {
        private T o;

        private T o() {
            return this.o;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            return method.invoke(this.o, objArr);
        }

        public final void o(T t) {
            this.o = t;
        }
    }

    public interface o {
    }

    private oo() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T o(Object obj, Class<T> cls, m<T> mVar) {
        if (obj instanceof o) {
            return obj;
        }
        mVar.o(obj);
        return (T) Proxy.newProxyInstance(oo.class.getClassLoader(), new Class[]{cls, o.class}, mVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T o(Object obj, m<T> mVar, Class<?>... clsArr) {
        if (Proxy.isProxyClass(obj.getClass())) {
            return obj;
        }
        mVar.o(obj);
        return (T) Proxy.newProxyInstance(oo.class.getClassLoader(), clsArr, mVar);
    }
}
