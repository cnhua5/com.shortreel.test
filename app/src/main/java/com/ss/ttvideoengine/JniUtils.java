package com.ss.ttvideoengine;

import android.text.TextUtils;
import android.util.Base64;
import com.ss.ttm.ttvideodecode.Native;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* loaded from: classes7.dex */
public class JniUtils {
    private static final String TAG = "JniUtils";
    public static volatile String exception = "";
    public static volatile boolean isLibraryLoaded = false;
    public static volatile LibraryLoaderProxy mProxy;

    static {
        if (EngineGlobalConfig.getInstance().getLazyLoadVideodec() == 1) {
            TTVideoEngineLog.d(TAG, "JniUtils.loadLibrary in static block");
            loadLibrary();
        }
    }

    private static byte[] encryptAesCbc128(byte[] bArr, byte[] bArr2) {
        return Native.encryptAesCbc128(bArr, bArr2);
    }

    public static String encryptTimestamp(String str, String str2) {
        if (isLibraryLoaded) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return "";
            }
            byte[] bArrEncryptAesCbc128 = encryptAesCbc128(str.getBytes(), str2.getBytes());
            return bArrEncryptAesCbc128.length <= 0 ? "" : new String(Base64.encode(bArrEncryptAesCbc128, 0));
        }
        TTVideoEngineLog.d(TAG, "library not load exception:" + exception);
        return "";
    }

    public static int getDecodeMethod() throws Exception {
        if (!isLibraryLoaded) {
            StringBuilder sb = new StringBuilder();
            sb.append("library not load suc exception:");
            sb.append(exception != null ? exception : "exception is null");
            throw new Exception(sb.toString());
        }
        try {
            return getSupportedMethod();
        } catch (Throwable th) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getDecodedStr exception:");
            sb2.append(th.toString() != null ? th.toString() : "exception is null");
            throw new Exception(sb2.toString());
        }
    }

    public static String getDecodedStr(byte[] bArr, byte[] bArr2) {
        return Native.getDecodedStr(bArr, bArr2);
    }

    public static String getDecodedStrWithKey(byte[] bArr, byte[] bArr2) throws Exception {
        if (!isLibraryLoaded) {
            StringBuilder sb = new StringBuilder();
            sb.append("library not load suc exception:");
            sb.append(exception != null ? exception : "exception is null");
            throw new Exception(sb.toString());
        }
        try {
            return getDecodedStr(bArr, bArr2);
        } catch (Throwable th) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getDecodedStr exception:");
            sb2.append(th.toString() != null ? th.toString() : "exception is null");
            throw new Exception(sb2.toString());
        }
    }

    public static byte[] getSettingSignature(String str) {
        if (!isLibraryLoaded) {
            TTVideoEngineLog.d(TAG, "library not load exception:" + exception);
            return null;
        }
        if (str == null) {
            TTVideoEngineLog.d(TAG, "getSettingSignature content is null");
            return null;
        }
        try {
            return getSignature(str);
        } catch (Throwable th) {
            TTVideoEngineLog.d(TAG, "getSettingSignature throwable:" + th);
            return null;
        }
    }

    public static byte[] getSignature(String str) {
        return Native.getSignature(str);
    }

    public static int getSupportedMethod() {
        return Native.getSupportedMethod();
    }

    public static synchronized void loadLibrary() {
        try {
            if (!isLibraryLoaded) {
                TTVideoEngineLog.d(TAG, "JniUtils.loadLibrary");
                if (mProxy != null) {
                    mProxy.loadLibrary("videodec");
                } else {
                    System.loadLibrary("videodec");
                }
                isLibraryLoaded = true;
            }
        } finally {
        }
    }

    public static void setLoadProxy(LibraryLoaderProxy libraryLoaderProxy) {
        if (libraryLoaderProxy != null) {
            mProxy = libraryLoaderProxy;
        }
    }

    public static byte[] transformEncodeV2(byte[] bArr) throws Exception {
        if (!isLibraryLoaded) {
            StringBuilder sb = new StringBuilder();
            sb.append("library not load suc exception:");
            sb.append(exception != null ? exception : "exception is null");
            throw new Exception(sb.toString());
        }
        try {
            return Native.transformEncodeV2(bArr);
        } catch (Throwable th) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getDecodedStr exception:");
            sb2.append(th.toString() != null ? th.toString() : "exception is null");
            throw new Exception(sb2.toString());
        }
    }
}
