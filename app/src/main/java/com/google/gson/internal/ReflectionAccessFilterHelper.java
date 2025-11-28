package com.google.gson.internal;

import com.google.gson.ReflectionAccessFilter;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public class ReflectionAccessFilterHelper {

    /* renamed from: com.google.gson.internal.ReflectionAccessFilterHelper$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static abstract class AbstractC5314oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final AbstractC5314oOooooOooo f13059oOooOoOooO;

        /* renamed from: com.google.gson.internal.ReflectionAccessFilterHelper$oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO extends AbstractC5314oOooooOooo {

            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
            public final /* synthetic */ Method f13060oOooooOooo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public oOooOoOooO(Method method) {
                super();
                this.f13060oOooooOooo = method;
            }

            @Override // com.google.gson.internal.ReflectionAccessFilterHelper.AbstractC5314oOooooOooo
            /* renamed from: oOooOęoOooOၑę */
            public boolean mo11747oOooOoOooO(AccessibleObject accessibleObject, Object obj) {
                try {
                    return ((Boolean) this.f13060oOooooOooo.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e) {
                    throw new RuntimeException("Failed invoking canAccess", e);
                }
            }
        }

        /* renamed from: com.google.gson.internal.ReflectionAccessFilterHelper$oOoooĚoOoooюĚ$oOoooĚoOoooюĚ, reason: invalid class name and collision with other inner class name */
        public class C0304oOooooOooo extends AbstractC5314oOooooOooo {
            public C0304oOooooOooo() {
                super();
            }

            @Override // com.google.gson.internal.ReflectionAccessFilterHelper.AbstractC5314oOooooOooo
            /* renamed from: oOooOęoOooOၑę */
            public boolean mo11747oOooOoOooO(AccessibleObject accessibleObject, Object obj) {
                return true;
            }
        }

        static {
            AbstractC5314oOooooOooo oooooooooo;
            if (JavaVersion.isJava9OrLater()) {
                try {
                    oooooooooo = new oOooOoOooO(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
                } catch (NoSuchMethodException unused) {
                }
            } else {
                oooooooooo = null;
            }
            if (oooooooooo == null) {
                oooooooooo = new C0304oOooooOooo();
            }
            f13059oOooOoOooO = oooooooooo;
        }

        public AbstractC5314oOooooOooo() {
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public abstract boolean mo11747oOooOoOooO(AccessibleObject accessibleObject, Object obj);
    }

    private ReflectionAccessFilterHelper() {
    }

    public static boolean canAccess(AccessibleObject accessibleObject, Object obj) {
        return AbstractC5314oOooooOooo.f13059oOooOoOooO.mo11747oOooOoOooO(accessibleObject, obj);
    }

    public static ReflectionAccessFilter.FilterResult getFilterResult(List<ReflectionAccessFilter> list, Class<?> cls) {
        Iterator<ReflectionAccessFilter> it = list.iterator();
        while (it.hasNext()) {
            ReflectionAccessFilter.FilterResult filterResultCheck = it.next().check(cls);
            if (filterResultCheck != ReflectionAccessFilter.FilterResult.INDECISIVE) {
                return filterResultCheck;
            }
        }
        return ReflectionAccessFilter.FilterResult.ALLOW;
    }

    public static boolean isAndroidType(Class<?> cls) {
        return isAndroidType(cls.getName());
    }

    public static boolean isAnyPlatformType(Class<?> cls) {
        String name = cls.getName();
        return isAndroidType(name) || name.startsWith("kotlin.") || name.startsWith("kotlinx.") || name.startsWith("scala.");
    }

    public static boolean isJavaType(Class<?> cls) {
        return isJavaType(cls.getName());
    }

    private static boolean isAndroidType(String str) {
        return str.startsWith("android.") || str.startsWith("androidx.") || isJavaType(str);
    }

    private static boolean isJavaType(String str) {
        return str.startsWith("java.") || str.startsWith("javax.");
    }
}
