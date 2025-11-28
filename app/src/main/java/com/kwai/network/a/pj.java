package com.kwai.network.a;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class pj {
    public static final HashMap<Class, HashMap<String, c>> a = new HashMap<>();
    public static final c b = new a();

    public static class a extends b {
        public a() {
            super(null);
        }

        @Override // com.kwai.network.a.pj.b, com.kwai.network.a.pj.c
        public Object get(Object obj) {
            if (obj == null) {
                return null;
            }
            return obj.getClass();
        }
    }

    public static class b implements c {
        public Field a;
        public Method b;

        public b() {
        }

        @Override // com.kwai.network.a.pj.c
        public Object get(Object obj) {
            Method method = this.b;
            if (method != null) {
                return method.invoke(obj, null);
            }
            Field field = this.a;
            if (field != null) {
                return field.get(obj);
            }
            return null;
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public interface c {
        Object get(Object obj);
    }

    public static void a(Class cls, String str, c cVar) {
        HashMap<Class, HashMap<String, c>> map = a;
        HashMap<String, c> map2 = map.get(cls);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(cls, map2);
        }
        map2.put(str, cVar);
    }

    public static c a(Class cls, String str) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        c cVar;
        Field declaredField;
        String strSubstring;
        char cCharAt;
        Method declaredMethod;
        char cCharAt2;
        HashMap<Class, HashMap<String, c>> map = a;
        HashMap<String, c> map2 = map.get(cls);
        Method method = null;
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(cls, map2);
            cVar = null;
        } else {
            cVar = map2.get(str);
        }
        if (cVar != null) {
            return cVar;
        }
        if ("class".equals(str)) {
            c cVar2 = b;
            map2.put(str, cVar2);
            return cVar2;
        }
        b bVar = new b();
        Class superclass = cls;
        while (true) {
            if (superclass == null) {
                declaredField = null;
                break;
            }
            try {
                declaredField = superclass.getDeclaredField(str);
                break;
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
            }
        }
        if (declaredField != null) {
            declaredField.setAccessible(true);
            bVar.a = declaredField;
        } else {
            if ((str.startsWith("is") && str.length() > 3 && (cCharAt2 = str.charAt(2)) >= 'A' && cCharAt2 <= 'Z') || (str.startsWith("has") && str.length() > 4 && (cCharAt = str.charAt(3)) >= 'A' && cCharAt <= 'Z')) {
                strSubstring = str;
            } else if (str.startsWith("__") && str.length() > 4 && str.endsWith("__")) {
                strSubstring = str.substring(2, str.length() - 2);
            } else {
                char cCharAt3 = str.charAt(0);
                if (cCharAt3 >= 'a' && cCharAt3 <= 'z') {
                    cCharAt3 = (char) (cCharAt3 - ' ');
                }
                strSubstring = "get" + cCharAt3 + str.substring(1);
            }
            if (strSubstring != null) {
                while (true) {
                    if (cls == null) {
                        break;
                    }
                    try {
                        declaredMethod = cls.getDeclaredMethod(strSubstring, null);
                    } catch (NoSuchMethodException unused2) {
                    }
                    if (declaredMethod.getParameterTypes().length == 0) {
                        method = declaredMethod;
                        break;
                    }
                    cls = cls.getSuperclass();
                }
                if (method != null) {
                    method.setAccessible(true);
                    bVar.b = method;
                }
            }
        }
        map2.put(str, bVar);
        return bVar;
    }
}
