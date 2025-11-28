package sg.bigo.ads.common.r;

import android.util.Log;
import androidx.annotation.Nullable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import sg.bigo.ads.common.utils.k;

/* loaded from: classes8.dex */
public final class a {
    public static Object a(Object obj, String str) throws NoSuchFieldException, SecurityException {
        Field field;
        try {
            try {
                field = obj.getClass().getDeclaredField(str);
            } catch (IllegalAccessException | NoSuchFieldException e) {
                sg.bigo.ads.common.t.a.a(0, "ReflectionHelper", Log.getStackTraceString(e));
                return null;
            }
        } catch (Exception unused) {
            field = obj.getClass().getField(str);
        }
        field.setAccessible(true);
        return field.get(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0069 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object a(java.lang.Object r10, java.lang.String r11, java.lang.Class r12) throws java.lang.SecurityException {
        /*
            r0 = 0
            if (r10 != 0) goto L4
            return r0
        L4:
            java.lang.Class r1 = r10.getClass()
            java.lang.reflect.Method[] r1 = r1.getMethods()
            int r2 = r1.length
            r3 = 0
            r4 = r3
        Lf:
            if (r4 >= r2) goto L6c
            r5 = r1[r4]
            java.lang.String r6 = r5.getName()
            boolean r6 = android.text.TextUtils.equals(r11, r6)
            if (r6 == 0) goto L69
            java.lang.Class[] r6 = r5.getParameterTypes()
            boolean r7 = sg.bigo.ads.common.utils.k.a(r0)
            if (r7 == 0) goto L68
            boolean r7 = sg.bigo.ads.common.utils.k.a(r6)
            if (r7 == 0) goto L2f
            r7 = r3
            goto L30
        L2f:
            int r7 = r6.length
        L30:
            r8 = 1
            if (r7 == 0) goto L35
        L33:
            r6 = r3
            goto L41
        L35:
            r7 = r3
        L36:
            if (r7 >= 0) goto L40
            r9 = r6[r7]
            if (r9 == 0) goto L3d
            goto L33
        L3d:
            int r7 = r7 + 1
            goto L36
        L40:
            r6 = r8
        L41:
            if (r6 == 0) goto L69
            java.lang.Class r6 = r5.getReturnType()
            boolean r7 = a(r12)
            if (r7 == 0) goto L53
            boolean r7 = a(r6)
            if (r7 != 0) goto L55
        L53:
            if (r6 != r12) goto L69
        L55:
            r5.setAccessible(r8)     // Catch: java.lang.Exception -> L5d
            java.lang.Object r10 = r5.invoke(r10, r0)     // Catch: java.lang.Exception -> L5d
            return r10
        L5d:
            r10 = move-exception
            java.lang.String r11 = "ReflectionHelper"
            java.lang.String r10 = android.util.Log.getStackTraceString(r10)
            sg.bigo.ads.common.t.a.a(r3, r11, r10)
            goto L6c
        L68:
            throw r0
        L69:
            int r4 = r4 + 1
            goto Lf
        L6c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.r.a.a(java.lang.Object, java.lang.String, java.lang.Class):java.lang.Object");
    }

    @Nullable
    public static <T> T a(String str, Class<T> cls) throws NoSuchMethodException, SecurityException {
        try {
            Constructor declaredConstructor = Class.forName(str).asSubclass(cls).getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            return (T) declaredConstructor.newInstance(null);
        } catch (Exception unused) {
            sg.bigo.ads.common.t.a.a(0, 5, "ReflectionHelper", "Cannot find class: ".concat(String.valueOf(str)));
            return null;
        }
    }

    private static boolean a(Class cls) {
        return cls == null || Void.class == cls;
    }

    public static boolean a(Class<?> cls, String... strArr) throws ClassNotFoundException {
        Class<?> cls2;
        if (k.a(strArr)) {
            return false;
        }
        for (int i = 0; i < 2; i++) {
            try {
                cls2 = Class.forName(strArr[i]);
            } catch (Exception unused) {
                cls2 = null;
            }
            if (cls2 != null && cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }
}
