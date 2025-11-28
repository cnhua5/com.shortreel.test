package com.google.common.base;

import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.google.common.base.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class OOo0OOo0 {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static String m10720O000oO000o(String str) {
        return AbstractC5157O0oO0O0oO0.m10682oOOoooOOoo(str);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m10721oOOoooOOoo(Object obj) {
        if (obj == null) {
            return AbstractJsonLexerKt.NULL;
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String str = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
            Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str, (Throwable) e);
            return "<" + str + " threw " + e.getClass().getName() + ">";
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String m10722oOoOoOoO(String str, Object... objArr) {
        int iIndexOf;
        String strValueOf = String.valueOf(str);
        int i = 0;
        if (objArr == null) {
            objArr = new Object[]{"(Object[])null"};
        }
        StringBuilder sb = new StringBuilder(strValueOf.length() + (objArr.length * 16));
        int i2 = 0;
        while (i < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i2)) != -1) {
            sb.append((CharSequence) strValueOf, i2, iIndexOf);
            sb.append(m10721oOOoooOOoo(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) strValueOf, i2, strValueOf.length());
        if (i < objArr.length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(m10721oOOoooOOoo(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(AbstractJsonLexerKt.END_LIST);
        }
        return sb.toString();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m10723oOooOoOooO(String str) {
        return AbstractC5157O0oO0O0oO0.m10684oOooOoOooO(str);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m10724oOooooOooo(String str) {
        return AbstractC5157O0oO0O0oO0.m10680O000oO000o(str);
    }
}
