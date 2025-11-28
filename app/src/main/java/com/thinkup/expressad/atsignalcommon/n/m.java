package com.thinkup.expressad.atsignalcommon.n;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: classes7.dex */
public class m {

    /* renamed from: com.thinkup.expressad.atsignalcommon.n.m$m, reason: collision with other inner class name */
    public static abstract class AbstractC0565m<T> implements InvocationHandler {
        private T o;

        private T o() {
            return this.o;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return method.invoke(this.o, objArr);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return null;
            } catch (IllegalArgumentException e2) {
                e2.printStackTrace();
                return null;
            } catch (InvocationTargetException e3) {
                throw e3.getTargetException();
            }
        }

        public final void o(T t) {
            this.o = t;
        }
    }

    public interface o {
    }

    private m() {
    }

    private static <T> T o(Object obj, Class<T> cls, AbstractC0565m<T> abstractC0565m) {
        abstractC0565m.o(obj);
        return (T) Proxy.newProxyInstance(m.class.getClassLoader(), new Class[]{cls, o.class}, abstractC0565m);
    }

    public static <T> T o(Object obj, AbstractC0565m<T> abstractC0565m, Class<?>... clsArr) {
        abstractC0565m.o(obj);
        return (T) Proxy.newProxyInstance(m.class.getClassLoader(), clsArr, abstractC0565m);
    }
}
