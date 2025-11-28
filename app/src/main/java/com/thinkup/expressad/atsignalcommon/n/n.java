package com.thinkup.expressad.atsignalcommon.n;

import com.thinkup.expressad.atsignalcommon.n.m;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes7.dex */
public final class n {
    private static o o;

    public static abstract class m {

        public static class o extends Throwable {
            private static final long o0 = 1;
            private String m;
            private String n;
            private Class<?> o;

            public o(String str) {
                super(str);
            }

            public final String m() {
                return this.n;
            }

            public final String n() {
                return this.m;
            }

            public final Class<?> o() {
                return this.o;
            }

            @Override // java.lang.Throwable
            public final String toString() {
                if (getCause() == null) {
                    return super.toString();
                }
                return o.class.getName() + ": " + getCause();
            }

            public o(Exception exc) {
                super(exc);
            }

            public final void m(String str) {
                this.m = str;
            }

            public final void o(Class<?> cls) {
                this.o = cls;
            }

            public final void o(String str) {
                this.n = str;
            }
        }
    }

    /* renamed from: com.thinkup.expressad.atsignalcommon.n.n$n, reason: collision with other inner class name */
    public static class C0566n<C> {
        protected Class<C> o;

        public C0566n(Class<C> cls) {
            this.o = cls;
        }

        private oo<C, Object> m(String str) {
            return new oo<>(this.o, str, 0);
        }

        private oo<C, Object> o(String str) {
            return new oo<>(this.o, str, 8);
        }

        private om m(String str, Class<?>... clsArr) {
            return new om(this.o, str, clsArr, 8);
        }

        public final om o(String str, Class<?>... clsArr) {
            return new om(this.o, str, clsArr, 0);
        }

        private o0 o(Class<?>... clsArr) {
            return new o0(this.o, clsArr);
        }

        private Class<C> o() {
            return this.o;
        }
    }

    public interface o {
        boolean o();
    }

    public static class o0 {
        protected Constructor<?> o;

        public o0(Class<?> cls, Class<?>[] clsArr) throws m.o {
            if (cls == null) {
                return;
            }
            try {
                this.o = cls.getDeclaredConstructor(clsArr);
            } catch (NoSuchMethodException e) {
                m.o oVar = new m.o(e);
                oVar.o(cls);
                n.m(oVar);
            }
        }

        private Object o(Object... objArr) throws SecurityException {
            this.o.setAccessible(true);
            try {
                return this.o.newInstance(objArr);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    private n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(m.o oVar) throws m.o {
        o oVar2 = o;
        if (oVar2 == null || !oVar2.o()) {
            throw oVar;
        }
    }

    public static class om {
        protected final Method o;

        public om(Class<?> cls, String str, Class<?>[] clsArr, int i) {
            Method declaredMethod = null;
            if (cls == null) {
                return;
            }
            while (cls != Object.class && cls != null) {
                try {
                    declaredMethod = cls.getDeclaredMethod(str, clsArr);
                    break;
                } catch (NoSuchMethodException e) {
                    if (com.thinkup.expressad.m.o && cls.getSuperclass() == Object.class) {
                        e.printStackTrace();
                    }
                    cls = cls.getSuperclass();
                } catch (SecurityException e2) {
                    try {
                        if (com.thinkup.expressad.m.o && cls.getSuperclass() == Object.class) {
                            e2.printStackTrace();
                        }
                        cls = cls.getSuperclass();
                    } catch (Exception e3) {
                        m.o oVar = new m.o(e3);
                        oVar.o(cls);
                        oVar.o(str);
                        n.m(oVar);
                        return;
                    } finally {
                        this.o = declaredMethod;
                    }
                }
            }
            if (declaredMethod != null) {
                if (i > 0 && (declaredMethod.getModifiers() & i) != i) {
                    n.m(new m.o(declaredMethod + " does not match modifiers: " + i));
                }
                declaredMethod.setAccessible(true);
            }
        }

        public final Object o(Object obj, Object... objArr) {
            Method method = this.o;
            if (method == null) {
                return null;
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Throwable unused) {
                return null;
            }
        }

        public final Method o() {
            return this.o;
        }
    }

    public static class oo<C, T> {
        private final Field m;
        private Object o;

        public oo(Class<C> cls, String str, int i) {
            Field declaredField = null;
            if (cls == null) {
                this.m = null;
                return;
            }
            try {
                try {
                    this.o = null;
                    declaredField = cls.getDeclaredField(str);
                    if (i > 0 && (declaredField.getModifiers() & i) != i) {
                        n.m(new m.o(declaredField + " does not match modifiers: " + i));
                    }
                    declaredField.setAccessible(true);
                    this.m = declaredField;
                } catch (NoSuchFieldException e) {
                    m.o oVar = new m.o(e);
                    oVar.o((Class<?>) cls);
                    oVar.m(str);
                    n.m(oVar);
                    this.m = declaredField;
                }
            } catch (Throwable th) {
                this.m = declaredField;
                throw th;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private <T2> oo<C, T2> m(Class<T2> cls) throws m.o {
            Field field = this.m;
            if (field != null && !cls.isAssignableFrom(field.getType())) {
                n.m(new m.o(new ClassCastException(this.m + " is not of type " + cls)));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private <T2> oo<C, T2> o(Class<?> cls) throws m.o {
            Field field = this.m;
            if (field != null && !cls.isAssignableFrom(field.getType())) {
                n.m(new m.o(new ClassCastException(this.m + " is not of type " + cls)));
            }
            return this;
        }

        private oo<C, T> m(C c) {
            this.o = c;
            return this;
        }

        private oo<C, T> o(String str) throws m.o, ClassNotFoundException {
            try {
                Class<?> cls = Class.forName(str);
                Field field = this.m;
                if (field == null || cls.isAssignableFrom(field.getType())) {
                    return this;
                }
                n.m(new m.o(new ClassCastException(this.m + " is not of type " + cls)));
                return this;
            } catch (ClassNotFoundException e) {
                n.m(new m.o(e));
                return this;
            }
        }

        private Field m() {
            return this.m;
        }

        private T o() {
            try {
                return (T) this.m.get(this.o);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return null;
            }
        }

        private void o(Object obj) throws IllegalAccessException, IllegalArgumentException {
            try {
                this.m.set(this.o, obj);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }

        private void o(m.AbstractC0565m<?> abstractC0565m) throws IllegalAccessException, IllegalArgumentException {
            T tO = o();
            if (tO != null) {
                try {
                    this.m.set(this.o, com.thinkup.expressad.atsignalcommon.n.m.o(tO, abstractC0565m, tO.getClass().getInterfaces()));
                    return;
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                    return;
                }
            }
            throw new IllegalStateException("Cannot mapping null");
        }
    }

    private static <T> C0566n<T> o(Class<T> cls) {
        return new C0566n<>(cls);
    }

    private static <T> C0566n<T> o(String str) throws m.o {
        try {
            return new C0566n<>(Class.forName(str));
        } catch (ClassNotFoundException e) {
            m(new m.o(e));
            return new C0566n<>(null);
        }
    }

    public static <T> C0566n<T> o(ClassLoader classLoader, String str) throws m.o {
        try {
            return new C0566n<>(classLoader.loadClass(str));
        } catch (Exception e) {
            m(new m.o(e));
            return new C0566n<>(null);
        }
    }

    private static void o(o oVar) {
        o = oVar;
    }
}
