package com.thinkup.basead.webtemplet.m;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes7.dex */
public final class o {
    private static InterfaceC0523o o;

    public static abstract class m {

        /* renamed from: com.thinkup.basead.webtemplet.m.o$m$o, reason: collision with other inner class name */
        public static class C0522o extends Throwable {
            private static final long o0 = 1;
            private String m;
            private String n;
            private Class<?> o;

            public C0522o(String str) {
                super(str);
            }

            private String m() {
                return this.n;
            }

            private String n() {
                return this.m;
            }

            private Class<?> o() {
                return this.o;
            }

            @Override // java.lang.Throwable
            public final String toString() {
                if (getCause() == null) {
                    return super.toString();
                }
                return C0522o.class.getName() + ": " + getCause();
            }

            public C0522o(Exception exc) {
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

    public static class n<C> {
        protected Class<C> o;

        public n(Class<C> cls) {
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

    /* renamed from: com.thinkup.basead.webtemplet.m.o$o, reason: collision with other inner class name */
    public interface InterfaceC0523o {
        boolean o();
    }

    public static class o0 {
        protected Constructor<?> o;

        public o0(Class<?> cls, Class<?>[] clsArr) throws m.C0522o {
            if (cls == null) {
                return;
            }
            try {
                this.o = cls.getDeclaredConstructor(clsArr);
            } catch (NoSuchMethodException e) {
                m.C0522o c0522o = new m.C0522o(e);
                c0522o.o(cls);
                o.m(c0522o);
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

    private o() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(m.C0522o c0522o) throws m.C0522o {
        InterfaceC0523o interfaceC0523o = o;
        if (interfaceC0523o == null || !interfaceC0523o.o()) {
            throw c0522o;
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
                        o.m(new m.C0522o(declaredField + " does not match modifiers: " + i));
                    }
                    declaredField.setAccessible(true);
                    this.m = declaredField;
                } catch (NoSuchFieldException e) {
                    m.C0522o c0522o = new m.C0522o(e);
                    c0522o.o((Class<?>) cls);
                    c0522o.m(str);
                    o.m(c0522o);
                    this.m = declaredField;
                }
            } catch (Throwable th) {
                this.m = declaredField;
                throw th;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private <T2> oo<C, T2> m(Class<T2> cls) throws m.C0522o {
            Field field = this.m;
            if (field != null && !cls.isAssignableFrom(field.getType())) {
                o.m(new m.C0522o(new ClassCastException(this.m + " is not of type " + cls)));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private <T2> oo<C, T2> o(Class<?> cls) throws m.C0522o {
            Field field = this.m;
            if (field != null && !cls.isAssignableFrom(field.getType())) {
                o.m(new m.C0522o(new ClassCastException(this.m + " is not of type " + cls)));
            }
            return this;
        }

        private oo<C, T> m(C c) {
            this.o = c;
            return this;
        }

        private oo<C, T> o(String str) throws ClassNotFoundException, m.C0522o {
            try {
                Class<?> cls = Class.forName(str);
                Field field = this.m;
                if (field == null || cls.isAssignableFrom(field.getType())) {
                    return this;
                }
                o.m(new m.C0522o(new ClassCastException(this.m + " is not of type " + cls)));
                return this;
            } catch (ClassNotFoundException e) {
                o.m(new m.C0522o(e));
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
    }

    private static <T> n<T> o(Class<T> cls) {
        return new n<>(cls);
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
                    try {
                        declaredMethod = cls.getDeclaredMethod(str, clsArr);
                        break;
                    } catch (Exception e) {
                        m.C0522o c0522o = new m.C0522o(e);
                        c0522o.o(cls);
                        c0522o.o(str);
                        o.m(c0522o);
                        return;
                    } finally {
                        this.o = declaredMethod;
                    }
                } catch (NoSuchMethodException | SecurityException unused) {
                    cls = cls.getSuperclass();
                }
            }
            if (declaredMethod != null) {
                if (i > 0 && (declaredMethod.getModifiers() & i) != i) {
                    o.m(new m.C0522o(declaredMethod + " does not match modifiers: " + i));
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
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        public final Method o() {
            return this.o;
        }
    }

    private static <T> n<T> o(String str) throws m.C0522o {
        try {
            return new n<>(Class.forName(str));
        } catch (ClassNotFoundException e) {
            m(new m.C0522o(e));
            return new n<>(null);
        }
    }

    public static <T> n<T> o(ClassLoader classLoader, String str) throws m.C0522o {
        try {
            return new n<>(classLoader.loadClass(str));
        } catch (Exception e) {
            m(new m.C0522o(e));
            return new n<>(null);
        }
    }

    private static void o(InterfaceC0523o interfaceC0523o) {
        o = interfaceC0523o;
    }
}
