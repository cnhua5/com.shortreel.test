package com.kwai.network.a;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: classes6.dex */
public class ss extends mj {
    public static final nj g = new a();
    public static ClassLoader h;
    public final String b;
    public boolean c;
    public Class d;
    public Field e;
    public Method f;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 14;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (str.startsWith("java.")) {
                return new ss(str, str.substring(5));
            }
            return null;
        }
    }

    public ss(String str, String str2) {
        super(str);
        this.b = str2;
    }

    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        Method method;
        Field field;
        if (!this.c) {
            if (h == null) {
                h = ss.class.getClassLoader();
            }
            int iLastIndexOf = this.b.lastIndexOf(46);
            if (iLastIndexOf > 0) {
                String strSubstring = this.b.substring(0, iLastIndexOf);
                String strSubstring2 = this.b.substring(iLastIndexOf + 1);
                try {
                    this.d = h.loadClass(strSubstring);
                } catch (Exception unused) {
                }
                Class cls = this.d;
                if (cls != null) {
                    try {
                        Field declaredField = cls.getDeclaredField(strSubstring2);
                        if (Modifier.isStatic(declaredField.getModifiers())) {
                            declaredField.setAccessible(true);
                            this.e = declaredField;
                        }
                    } catch (Exception unused2) {
                    }
                }
                Class cls2 = this.d;
                if (cls2 != null && this.e == null) {
                    try {
                        Method declaredMethod = cls2.getDeclaredMethod(strSubstring2, null);
                        if (Modifier.isStatic(declaredMethod.getModifiers())) {
                            declaredMethod.setAccessible(true);
                            this.f = declaredMethod;
                        }
                    } catch (Exception unused3) {
                    }
                }
            }
            this.c = true;
        }
        if (this.d != null && (field = this.e) != null) {
            try {
                return field.get(null);
            } catch (Exception unused4) {
            }
        }
        if (this.d != null && (method = this.f) != null) {
            try {
                return method.invoke(null, null);
            } catch (Exception unused5) {
            }
        }
        return null;
    }
}
