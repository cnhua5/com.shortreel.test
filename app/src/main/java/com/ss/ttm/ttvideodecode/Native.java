package com.ss.ttm.ttvideodecode;

/* loaded from: classes7.dex */
public class Native {
    private static native byte[] _encryptAesCbc128(byte[] bArr, byte[] bArr2);

    private static native String _getDecodedStr(byte[] bArr, byte[] bArr2);

    private static native byte[] _getSignature(String str);

    private static native int _getSupportedMethod();

    private static native byte[] _transformEncodeV2(byte[] bArr);

    public static byte[] encryptAesCbc128(byte[] bArr, byte[] bArr2) {
        return _encryptAesCbc128(bArr, bArr2);
    }

    public static String getDecodedStr(byte[] bArr, byte[] bArr2) {
        return _getDecodedStr(bArr, bArr2);
    }

    public static byte[] getSignature(String str) {
        return _getSignature(str);
    }

    public static int getSupportedMethod() {
        return _getSupportedMethod();
    }

    public static byte[] transformEncodeV2(byte[] bArr) {
        return _transformEncodeV2(bArr);
    }
}
