package com.bytedance.sdk.component.utils;

import java.io.UnsupportedEncodingException;

/* loaded from: classes3.dex */
public class dgx {
    private static final byte[] fxn = fxn("VP8X");

    private static byte[] fxn(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new byte[1];
        }
    }

    public static boolean fxn(byte[] bArr, int i) {
        boolean zFxn;
        int i2;
        try {
            zFxn = fxn(bArr, i + 12, fxn);
            i2 = i + 20;
        } catch (Throwable unused) {
        }
        if (bArr.length <= i2) {
            return false;
        }
        return zFxn && ((bArr[i2] & 2) == 2);
    }

    private static boolean fxn(byte[] bArr, int i, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i2 + i] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }
}
