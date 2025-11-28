package p215o0o0Oo0o0O;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: o0o0Oƾo0o0Oĉƾ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6389O0OooO0Ooo {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Object m17025O000oO000o(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m17026O00ooO00oo(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static void m17027O0O0oO0O0o(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static String m17028O0OOoO0OOo(String str, Object... objArr) {
        int iIndexOf;
        String strValueOf = String.valueOf(str);
        StringBuilder sb = new StringBuilder(strValueOf.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (i < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i2)) != -1) {
            sb.append(strValueOf.substring(i2, iIndexOf));
            sb.append(objArr[i]);
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append(strValueOf.substring(i2));
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i3 = i + 1; i3 < objArr.length; i3++) {
                sb.append(", ");
                sb.append(objArr[i3]);
            }
            sb.append(AbstractJsonLexerKt.END_LIST);
        }
        return sb.toString();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Object m17029oOOoooOOoo(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m17030oOoOoOoO(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(m17028O0OOoO0OOo(str, objArr));
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m17031oOooOoOooO(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m17032oOooooOooo(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }
}
