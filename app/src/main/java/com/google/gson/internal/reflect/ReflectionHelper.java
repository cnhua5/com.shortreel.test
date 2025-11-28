package com.google.gson.internal.reflect;

import com.google.gson.JsonIOException;
import com.google.gson.internal.TroubleshootingGuide;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: classes5.dex */
public class ReflectionHelper {
    private static final AbstractC5347oOooooOooo RECORD_HELPER;

    /* renamed from: com.google.gson.internal.reflect.ReflectionHelper$oOOooşoOOooವş, reason: invalid class name */
    public static class oOOoooOOoo extends AbstractC5347oOooooOooo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Method f13131oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final Method f13132oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Method f13133oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Method f13134oOooooOooo;

        @Override // com.google.gson.internal.reflect.ReflectionHelper.AbstractC5347oOooooOooo
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean mo11813oOOoooOOoo(Class cls) {
            try {
                return ((Boolean) this.f13133oOooOoOooO.invoke(cls, null)).booleanValue();
            } catch (ReflectiveOperationException e) {
                throw ReflectionHelper.createExceptionForRecordReflectionException(e);
            }
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.AbstractC5347oOooooOooo
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public String[] mo11814oOoOoOoO(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f13134oOooooOooo.invoke(cls, null);
                String[] strArr = new String[objArr.length];
                for (int i = 0; i < objArr.length; i++) {
                    strArr[i] = (String) this.f13132oOoOoOoO.invoke(objArr[i], null);
                }
                return strArr;
            } catch (ReflectiveOperationException e) {
                throw ReflectionHelper.createExceptionForRecordReflectionException(e);
            }
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.AbstractC5347oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public Method mo11815oOooOoOooO(Class cls, Field field) {
            try {
                return cls.getMethod(field.getName(), null);
            } catch (ReflectiveOperationException e) {
                throw ReflectionHelper.createExceptionForRecordReflectionException(e);
            }
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.AbstractC5347oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public Constructor mo11816oOooooOooo(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f13134oOooooOooo.invoke(cls, null);
                Class<?>[] clsArr = new Class[objArr.length];
                for (int i = 0; i < objArr.length; i++) {
                    clsArr[i] = (Class) this.f13131oOOoooOOoo.invoke(objArr[i], null);
                }
                return cls.getDeclaredConstructor(clsArr);
            } catch (ReflectiveOperationException e) {
                throw ReflectionHelper.createExceptionForRecordReflectionException(e);
            }
        }

        public oOOoooOOoo() throws ClassNotFoundException {
            super();
            this.f13133oOooOoOooO = Class.class.getMethod("isRecord", null);
            this.f13134oOooooOooo = Class.class.getMethod("getRecordComponents", null);
            Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
            this.f13132oOoOoOoO = cls.getMethod("getName", null);
            this.f13131oOOoooOOoo = cls.getMethod("getType", null);
        }
    }

    /* renamed from: com.google.gson.internal.reflect.ReflectionHelper$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO extends AbstractC5347oOooooOooo {
        public oOoOoOoO() {
            super();
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.AbstractC5347oOooooOooo
        /* renamed from: oOOooşoOOooವş */
        public boolean mo11813oOOoooOOoo(Class cls) {
            return false;
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.AbstractC5347oOooooOooo
        /* renamed from: oOoOŞoOoO๓Ş */
        public String[] mo11814oOoOoOoO(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.AbstractC5347oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public Method mo11815oOooOoOooO(Class cls, Field field) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.AbstractC5347oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ */
        public Constructor mo11816oOooooOooo(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }
    }

    /* renamed from: com.google.gson.internal.reflect.ReflectionHelper$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static abstract class AbstractC5347oOooooOooo {
        public AbstractC5347oOooooOooo() {
        }

        /* renamed from: oOOooşoOOooವş */
        public abstract boolean mo11813oOOoooOOoo(Class cls);

        /* renamed from: oOoOŞoOoO๓Ş */
        public abstract String[] mo11814oOoOoOoO(Class cls);

        /* renamed from: oOooOęoOooOၑę */
        public abstract Method mo11815oOooOoOooO(Class cls, Field field);

        /* renamed from: oOoooĚoOoooюĚ */
        public abstract Constructor mo11816oOooooOooo(Class cls);
    }

    static {
        AbstractC5347oOooooOooo oooooooo;
        try {
            oooooooo = new oOOoooOOoo();
        } catch (ReflectiveOperationException unused) {
            oooooooo = new oOoOoOoO();
        }
        RECORD_HELPER = oooooooo;
    }

    private ReflectionHelper() {
    }

    private static void appendExecutableParameters(AccessibleObject accessibleObject, StringBuilder sb) {
        sb.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i = 0; i < parameterTypes.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(parameterTypes[i].getSimpleName());
        }
        sb.append(')');
    }

    public static String constructorToString(Constructor<?> constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        appendExecutableParameters(constructor, sb);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static RuntimeException createExceptionForRecordReflectionException(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.13.2). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }

    public static RuntimeException createExceptionForUnexpectedIllegalAccess(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.13.2). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    public static String fieldToString(Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }

    public static String getAccessibleObjectDescription(AccessibleObject accessibleObject, boolean z) {
        String str;
        if (accessibleObject instanceof Field) {
            str = "field '" + fieldToString((Field) accessibleObject) + "'";
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb = new StringBuilder(method.getName());
            appendExecutableParameters(method, sb);
            str = "method '" + method.getDeclaringClass().getName() + "#" + sb.toString() + "'";
        } else if (accessibleObject instanceof Constructor) {
            str = "constructor '" + constructorToString((Constructor) accessibleObject) + "'";
        } else {
            str = "<unknown AccessibleObject> " + accessibleObject.toString();
        }
        if (!z || !Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public static Method getAccessor(Class<?> cls, Field field) {
        return RECORD_HELPER.mo11815oOooOoOooO(cls, field);
    }

    public static <T> Constructor<T> getCanonicalRecordConstructor(Class<T> cls) {
        return RECORD_HELPER.mo11816oOooooOooo(cls);
    }

    private static String getInaccessibleTroubleshootingSuffix(Exception exc) {
        if (!exc.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
            return "";
        }
        String message = exc.getMessage();
        return "\nSee " + TroubleshootingGuide.createUrl((message == null || !message.contains("to module com.google.gson")) ? "reflection-inaccessible" : "reflection-inaccessible-to-module-gson");
    }

    public static String[] getRecordComponentNames(Class<?> cls) {
        return RECORD_HELPER.mo11814oOoOoOoO(cls);
    }

    public static boolean isAnonymousOrNonStaticLocal(Class<?> cls) {
        if (isStatic(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    public static boolean isRecord(Class<?> cls) {
        return RECORD_HELPER.mo11813oOOoooOOoo(cls);
    }

    public static boolean isStatic(Class<?> cls) {
        return Modifier.isStatic(cls.getModifiers());
    }

    public static void makeAccessible(AccessibleObject accessibleObject) throws JsonIOException, SecurityException {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e) {
            throw new JsonIOException("Failed making " + getAccessibleObjectDescription(accessibleObject, false) + " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type." + getInaccessibleTroubleshootingSuffix(e), e);
        }
    }

    public static String tryMakeAccessible(Constructor<?> constructor) throws SecurityException {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e) {
            return "Failed making constructor '" + constructorToString(constructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage() + getInaccessibleTroubleshootingSuffix(e);
        }
    }
}
