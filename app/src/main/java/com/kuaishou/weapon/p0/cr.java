package com.kuaishou.weapon.p0;

import android.os.Build;
import com.kuaishou.weapon.p0.jni.Engine;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class cr {
    public static int a;
    public static boolean b;

    public cr() {
        b();
    }

    private void b() {
        if (!Engine.loadSuccess || b) {
            return;
        }
        boolean zB = cp.b();
        int i = Build.VERSION.SDK_INT;
        if (zB && i < 29) {
            a = Engine.off();
        }
        b = true;
    }

    private boolean c() {
        return b && a > 1;
    }

    public int a() {
        if (!c()) {
            return -1;
        }
        long jA = co.b.a();
        long jA2 = co.a.a();
        if (a == jA) {
            return (int) jA2;
        }
        return -1;
    }

    public int a(int i, Class cls, String str, Object... objArr) {
        Method methodA;
        try {
            if (!c() || (methodA = df.a(cls, str, objArr)) == null) {
                return 0;
            }
            return Engine.mqc(methodA, i);
        } catch (Exception unused) {
            return 0;
        }
    }

    public int a(Class cls, String str, Object... objArr) {
        try {
            if (c()) {
                return a(df.a(cls, str, objArr));
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    private int a(Method method) {
        try {
            int i = a;
            if (i <= 1 || method == null) {
                return 0;
            }
            return Engine.mmo(method, i, method.getModifiers());
        } catch (Exception unused) {
            return 0;
        }
    }
}
