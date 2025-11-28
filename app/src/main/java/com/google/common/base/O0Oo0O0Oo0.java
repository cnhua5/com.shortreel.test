package com.google.common.base;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.google.common.base.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class O0Oo0O0Oo0 {

    /* renamed from: com.google.common.base.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5153oOooooOooo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public boolean f12355O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean f12356oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public oOooOoOooO f12357oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f12358oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final oOooOoOooO f12359oOooooOooo;

        /* renamed from: com.google.common.base.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
        public static class oOooOoOooO {

            /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
            public oOooOoOooO f12360oOoOoOoO;

            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public String f12361oOooOoOooO;

            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
            public Object f12362oOooooOooo;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static boolean m10669oOOoooOOoo(Object obj) {
            return obj instanceof CharSequence ? ((CharSequence) obj).length() == 0 : obj instanceof Collection ? ((Collection) obj).isEmpty() : obj instanceof Map ? ((Map) obj).isEmpty() : obj instanceof AbstractC5155O0o0OO0o0O ? !((AbstractC5155O0o0OO0o0O) obj).mo10678oOoOoOoO() : obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public C5153oOooooOooo m10670oOoOoOoO(Object obj) {
            return m10672oOooooOooo(obj);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final oOooOoOooO m10671oOooOoOooO() {
            oOooOoOooO oooooooooo = new oOooOoOooO();
            this.f12357oOoOoOoO.f12360oOoOoOoO = oooooooooo;
            this.f12357oOoOoOoO = oooooooooo;
            return oooooooooo;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final C5153oOooooOooo m10672oOooooOooo(Object obj) {
            m10671oOooOoOooO().f12362oOooooOooo = obj;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String toString() {
            /*
                r7 = this;
                boolean r0 = r7.f12356oOOoooOOoo
                boolean r1 = r7.f12355O000oO000o
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r3 = 32
                r2.<init>(r3)
                java.lang.String r3 = r7.f12358oOooOoOooO
                r2.append(r3)
                r3 = 123(0x7b, float:1.72E-43)
                r2.append(r3)
                com.google.common.base.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ$oOooOęoOooOၑę r3 = r7.f12359oOooooOooo
                com.google.common.base.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ$oOooOęoOooOၑę r3 = r3.f12360oOoOoOoO
                java.lang.String r4 = ""
            L1b:
                if (r3 == 0) goto L61
                java.lang.Object r5 = r3.f12362oOooooOooo
                if (r5 != 0) goto L24
                if (r0 != 0) goto L5e
                goto L2c
            L24:
                if (r1 == 0) goto L2c
                boolean r6 = m10669oOOoooOOoo(r5)
                if (r6 != 0) goto L5e
            L2c:
                r2.append(r4)
                java.lang.String r4 = r3.f12361oOooOoOooO
                if (r4 == 0) goto L3b
                r2.append(r4)
                r4 = 61
                r2.append(r4)
            L3b:
                if (r5 == 0) goto L59
                java.lang.Class r4 = r5.getClass()
                boolean r4 = r4.isArray()
                if (r4 == 0) goto L59
                java.lang.Object[] r4 = new java.lang.Object[]{r5}
                java.lang.String r4 = java.util.Arrays.deepToString(r4)
                int r5 = r4.length()
                r6 = 1
                int r5 = r5 - r6
                r2.append(r4, r6, r5)
                goto L5c
            L59:
                r2.append(r5)
            L5c:
                java.lang.String r4 = ", "
            L5e:
                com.google.common.base.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ$oOooOęoOooOၑę r3 = r3.f12360oOoOoOoO
                goto L1b
            L61:
                r0 = 125(0x7d, float:1.75E-43)
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.base.O0Oo0O0Oo0.C5153oOooooOooo.toString():java.lang.String");
        }

        public C5153oOooooOooo(String str) {
            oOooOoOooO oooooooooo = new oOooOoOooO();
            this.f12359oOooooOooo = oooooooooo;
            this.f12357oOoOoOoO = oooooooooo;
            this.f12356oOOoooOOoo = false;
            this.f12355O000oO000o = false;
            this.f12358oOooOoOooO = (String) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(str);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Object m10667oOooOoOooO(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C5153oOooooOooo m10668oOooooOooo(Object obj) {
        return new C5153oOooooOooo(obj.getClass().getSimpleName());
    }
}
