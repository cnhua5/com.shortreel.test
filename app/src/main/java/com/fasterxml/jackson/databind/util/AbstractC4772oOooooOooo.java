package com.fasterxml.jackson.databind.util;

import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: com.fasterxml.jackson.databind.util.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4772oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Class f9907oOooOoOooO = Object.class;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Annotation[] f9908oOooooOooo = new Annotation[0];

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final oOooOoOooO[] f9906oOoOoOoO = new oOooOoOooO[0];

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Iterator f9905oOOoooOOoo = Collections.emptyIterator();

    /* renamed from: com.fasterxml.jackson.databind.util.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Throwable m8230O000oO000o(Throwable th) {
        while (th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean m8231O00ooO00oo(Object obj, Class cls) {
        return obj != null && obj.getClass() == cls;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean m8232O0O0oO0O0o(Class cls) {
        String name = cls.getName();
        return name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("sun.");
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static String m8233O0OOoO0OOo(Class cls) {
        if (cls == null) {
            return "[null]";
        }
        int i = 0;
        while (cls.isArray()) {
            i++;
            cls = cls.getComponentType();
        }
        String simpleName = cls.isPrimitive() ? cls.getSimpleName() : cls.getName();
        if (i > 0) {
            StringBuilder sb = new StringBuilder(simpleName);
            do {
                sb.append("[]");
                i--;
            } while (i > 0);
            simpleName = sb.toString();
        }
        return m8241oOooOoOooO(simpleName);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static String m8234O0Oo0O0Oo0(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static void m8235O0OooO0Ooo(Throwable th, String str) {
        m8237O0o0OO0o0O(th);
        m8236O0o00O0o00(th);
        throw new IllegalArgumentException(str, th);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static Throwable m8236O0o00O0o00(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static Throwable m8237O0o0OO0o0O(Throwable th) {
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        return th;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static void m8238O0o0oO0o0o(Throwable th, String str) {
        m8235O0OooO0Ooo(m8230O000oO000o(th), str);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Constructor m8239oOOoooOOoo(Class cls, boolean z) throws NoSuchMethodException, SecurityException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (z) {
                m8242oOooooOooo(declaredConstructor, z);
                return declaredConstructor;
            }
            if (Modifier.isPublic(declaredConstructor.getModifiers())) {
                return declaredConstructor;
            }
            throw new IllegalArgumentException("Default constructor for " + cls.getName() + " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type");
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (Exception e) {
            m8238O0o0oO0o0o(e, "Failed to find default constructor of class " + cls.getName() + ", problem: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Object m8240oOoOoOoO(Class cls, boolean z) throws NoSuchMethodException, SecurityException {
        Constructor constructorM8239oOOoooOOoo = m8239oOOoooOOoo(cls, z);
        if (constructorM8239oOOoooOOoo == null) {
            throw new IllegalArgumentException("Class " + cls.getName() + " has no default (no arg) constructor");
        }
        try {
            return constructorM8239oOOoooOOoo.newInstance(null);
        } catch (Exception e) {
            m8238O0o0oO0o0o(e, "Failed to instantiate class " + cls.getName() + ", problem: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m8241oOooOoOooO(String str) {
        if (str == null) {
            return "[null]";
        }
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('`');
        sb.append(str);
        sb.append('`');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m8242oOooooOooo(Member member, boolean z) throws SecurityException {
        AccessibleObject accessibleObject = (AccessibleObject) member;
        try {
            Class<?> declaringClass = member.getDeclaringClass();
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(declaringClass.getModifiers()) && (!z || m8232O0O0oO0O0o(declaringClass))) {
                return;
            }
            accessibleObject.setAccessible(true);
        } catch (SecurityException e) {
            if (accessibleObject.isAccessible()) {
                return;
            }
            throw new IllegalArgumentException("Cannot access " + member + " (from class " + member.getDeclaringClass().getName() + "; failed to set access: " + e.getMessage());
        } catch (RuntimeException e2) {
            if (!"InaccessibleObjectException".equals(e2.getClass().getSimpleName())) {
                throw e2;
            }
            throw new IllegalArgumentException(String.format("Failed to call `setAccess()` on %s '%s' (of class %s) due to `%s`, problem: %s", member.getClass().getSimpleName(), member.getName(), m8233O0OOoO0OOo(member.getDeclaringClass()), e2.getClass().getName(), e2.getMessage()), e2);
        }
    }
}
