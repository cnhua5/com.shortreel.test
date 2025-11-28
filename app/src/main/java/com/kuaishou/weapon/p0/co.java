package com.kuaishou.weapon.p0;

import android.os.Build;

/* loaded from: classes3.dex */
public class co {
    public static co a;
    public static co b;
    public static co c;
    public long d;
    public a e;

    public enum a {
        DWORD(4),
        QWORD(8);

        public int c;

        a(int i) {
            this.c = i;
        }
    }

    static {
        c();
    }

    public static void c() {
        long j;
        co coVar;
        a = new co();
        b = new co();
        c = new co();
        co coVar2 = b;
        a aVar = a.DWORD;
        coVar2.a(aVar);
        int i = Build.VERSION.SDK_INT;
        if (cp.a()) {
            co coVar3 = a;
            a aVar2 = a.QWORD;
            coVar3.a(aVar2);
            c.a(aVar2);
            j = 40;
            switch (i) {
                case 24:
                case 25:
                    a.a(48L);
                    coVar = c;
                    coVar.a(j);
                    break;
                case 26:
                case 27:
                    a.a(40L);
                    c.a(32L);
                    break;
                case 28:
                case 29:
                    a.a(32L);
                    c.a(24L);
                    break;
                default:
                    throw new RuntimeException("API LEVEL: " + i + " is not supported now : (");
            }
        } else {
            a.a(aVar);
            c.a(aVar);
            j = 28;
            switch (i) {
                case 24:
                case 25:
                    a.a(32L);
                    coVar = c;
                    coVar.a(j);
                    break;
                case 26:
                case 27:
                    a.a(28L);
                    c.a(24L);
                    break;
                case 28:
                case 29:
                    a.a(24L);
                    coVar = c;
                    j = 20;
                    coVar.a(j);
                    break;
                default:
                    throw new RuntimeException("API LEVEL: " + i + " is not supported now : (");
            }
        }
        b.a(4L);
    }

    public long a() {
        return this.d;
    }

    public a b() {
        return this.e;
    }

    public void a(long j) {
        this.d = j;
    }

    public void a(a aVar) {
        this.e = aVar;
    }
}
