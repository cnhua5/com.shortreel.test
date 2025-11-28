package com.google.common.base;

/* renamed from: com.google.common.base.oOoOŞoOoO๓Ş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5168oOoOoOoO {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static String m10735O000oO000o(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (m10737oOOoooOOoo(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (m10737oOOoooOOoo(c)) {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static String m10736O00ooO00oo(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (m10738oOoOoOoO(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (m10738oOoOoOoO(c)) {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m10737oOOoooOOoo(char c) {
        return c >= 'A' && c <= 'Z';
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m10738oOoOoOoO(char c) {
        return c >= 'a' && c <= 'z';
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m10739oOooOoOooO(CharSequence charSequence, CharSequence charSequence2) {
        int iM10740oOooooOooo;
        int length = charSequence.length();
        if (charSequence == charSequence2) {
            return true;
        }
        if (length != charSequence2.length()) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = charSequence.charAt(i);
            char cCharAt2 = charSequence2.charAt(i);
            if (cCharAt != cCharAt2 && ((iM10740oOooooOooo = m10740oOooooOooo(cCharAt)) >= 26 || iM10740oOooooOooo != m10740oOooooOooo(cCharAt2))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m10740oOooooOooo(char c) {
        return (char) ((c | ' ') - 97);
    }
}
