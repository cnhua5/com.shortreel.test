package com.google.common.base;

/* renamed from: com.google.common.base.O0oOOŲO0oOOࢲŲ */
/* loaded from: classes5.dex */
public abstract class AbstractC5159O0oOOO0oOO {
    /* renamed from: O000oŠO000o͗Š */
    public static void m10686O000oO000o(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(AbstractC5157O0oO0O0oO0.m10681O00ooO00oo(obj));
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public static void m10687O00ooO00oo(boolean z, String str, int i, int i2) {
        if (!z) {
            throw new IllegalArgumentException(OOo0OOo0.m10722oOoOoOoO(str, Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static void m10688O0O0oO0O0o(boolean z, String str, long j) {
        if (!z) {
            throw new IllegalArgumentException(OOo0OOo0.m10722oOoOoOoO(str, Long.valueOf(j)));
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static int m10689O0OOoO0OOo(int i, int i2) {
        return m10690O0Oo0O0Oo0(i, i2, "index");
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static int m10690O0Oo0O0Oo0(int i, int i2, String str) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(m10701oOooOoOooO(i, i2, str));
        }
        return i;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static Object m10691O0OooO0Ooo(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static Object m10692O0o00O0o00(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(AbstractC5157O0oO0O0oO0.m10681O00ooO00oo(obj2));
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static int m10693O0o0OO0o0O(int i, int i2) {
        return m10694O0o0oO0o0o(i, i2, "index");
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static int m10694O0o0oO0o0o(int i, int i2, String str) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(m10702oOooooOooo(i, i2, str));
        }
        return i;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static void m10695O0oO0O0oO0(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException(m10700oOoOoOoO(i, i2, i3));
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static void m10696O0oOOO0oOO(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static void m10697O0oOoO0oOo(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(AbstractC5157O0oO0O0oO0.m10681O00ooO00oo(obj));
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static void m10698O0oo0O0oo0(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalStateException(AbstractC5157O0oO0O0oO0.m10685oOooooOooo(str, obj));
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public static void m10699oOOoooOOoo(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static String m10700oOoOoOoO(int i, int i2, int i3) {
        return (i < 0 || i > i3) ? m10702oOooooOooo(i, i3, "start index") : (i2 < 0 || i2 > i3) ? m10702oOooooOooo(i2, i3, "end index") : OOo0OOo0.m10722oOoOoOoO("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
    }

    /* renamed from: oOooOęoOooOၑę */
    public static String m10701oOooOoOooO(int i, int i2, String str) {
        if (i < 0) {
            return OOo0OOo0.m10722oOoOoOoO("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return OOo0OOo0.m10722oOoOoOoO("%s (%s) must be less than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static String m10702oOooooOooo(int i, int i2, String str) {
        if (i < 0) {
            return OOo0OOo0.m10722oOoOoOoO("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return OOo0OOo0.m10722oOoOoOoO("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }
}
