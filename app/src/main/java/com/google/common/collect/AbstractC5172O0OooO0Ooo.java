package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;

/* renamed from: com.google.common.collect.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5172O0OooO0Ooo {
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m10761oOoOoOoO(boolean z) {
        AbstractC5159O0oOOO0oOO.m10697O0oOoO0oOo(z, "no calls to next() since the last call to remove()");
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m10762oOooOoOooO(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m10763oOooooOooo(int i, String str) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }
}
