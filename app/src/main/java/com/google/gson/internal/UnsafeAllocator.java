package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes5.dex */
public abstract class UnsafeAllocator {
    public static final UnsafeAllocator INSTANCE = create();

    /* renamed from: com.google.gson.internal.UnsafeAllocator$oOOooşoOOooವş, reason: invalid class name */
    public class oOOoooOOoo extends UnsafeAllocator {
        @Override // com.google.gson.internal.UnsafeAllocator
        public Object newInstance(Class cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* renamed from: com.google.gson.internal.UnsafeAllocator$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO extends UnsafeAllocator {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ Method f13065oOooOoOooO;

        public oOoOoOoO(Method method) {
            this.f13065oOooOoOooO = method;
        }

        @Override // com.google.gson.internal.UnsafeAllocator
        public Object newInstance(Class cls) {
            UnsafeAllocator.assertInstantiable(cls);
            return this.f13065oOooOoOooO.invoke(null, cls, Object.class);
        }
    }

    /* renamed from: com.google.gson.internal.UnsafeAllocator$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C5316oOooOoOooO extends UnsafeAllocator {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ Method f13066oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ Object f13067oOooooOooo;

        public C5316oOooOoOooO(Method method, Object obj) {
            this.f13066oOooOoOooO = method;
            this.f13067oOooooOooo = obj;
        }

        @Override // com.google.gson.internal.UnsafeAllocator
        public Object newInstance(Class cls) {
            UnsafeAllocator.assertInstantiable(cls);
            return this.f13066oOooOoOooO.invoke(this.f13067oOooooOooo, cls);
        }
    }

    /* renamed from: com.google.gson.internal.UnsafeAllocator$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5317oOooooOooo extends UnsafeAllocator {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ Method f13068oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ int f13069oOooooOooo;

        public C5317oOooooOooo(Method method, int i) {
            this.f13068oOooOoOooO = method;
            this.f13069oOooooOooo = i;
        }

        @Override // com.google.gson.internal.UnsafeAllocator
        public Object newInstance(Class cls) {
            UnsafeAllocator.assertInstantiable(cls);
            return this.f13068oOooOoOooO.invoke(null, cls, Integer.valueOf(this.f13069oOooooOooo));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void assertInstantiable(Class<?> cls) {
        String strM11728OOoOOOoO = ConstructorConstructor.m11728OOoOOOoO(cls);
        if (strM11728OOoOOOoO == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + strM11728OOoOOOoO);
    }

    private static UnsafeAllocator create() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new C5316oOooOoOooO(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new C5317oOooooOooo(declaredMethod2, iIntValue);
                }
            } catch (Exception unused2) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                return new oOoOoOoO(declaredMethod3);
            }
        } catch (Exception unused3) {
            return new oOOoooOOoo();
        }
    }

    public abstract <T> T newInstance(Class<T> cls) throws Exception;
}
