package com.google.common.primitives;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import kotlin.UByte;

/* renamed from: com.google.common.primitives.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5238oOooooOooo {
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static char m11200oOoOoOoO(byte b, byte b2) {
        return (char) ((b << 8) | (b2 & UByte.MAX_VALUE));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static char m11201oOooOoOooO(long j) {
        char c = (char) j;
        AbstractC5159O0oOOO0oOO.m10688O0O0oO0O0o(((long) c) == j, "Out of range: %s", j);
        return c;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m11202oOooooOooo(char[] cArr, char c) {
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }
}
