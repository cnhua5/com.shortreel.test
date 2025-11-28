package com.thinkup.core.common.ooo;

/* loaded from: classes7.dex */
final class om0 {
    private static final char[] o = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final char[] m = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private om0() {
    }

    private static char[] m(byte[] bArr) {
        return o(bArr, false);
    }

    private static char[] o(byte[] bArr, boolean z) {
        return o(bArr, z ? m : o);
    }

    private static char[] o(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b & 240) >>> 4];
            i += 2;
            cArr2[i2] = cArr[b & 15];
        }
        return cArr2;
    }

    public static String o(byte[] bArr) {
        return new String(o(bArr, true));
    }
}
