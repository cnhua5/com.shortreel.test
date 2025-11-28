package com.pandora.ttlicense2;

import com.pandora.ttlicense2.utils.L;
import com.ss.ttvideoengine.InfoWrapper;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes6.dex */
class LicenseManagerNative {
    static {
        System.loadLibrary("ttlicense2");
    }

    private LicenseManagerNative() {
    }

    public static synchronized String addLicense(LicenseFile licenseFile) {
        String strNativeAddLicense;
        long jNanoTime = System.nanoTime();
        strNativeAddLicense = nativeAddLicense(licenseFile.getContent(), licenseFile.getSignature());
        L.v("LicenseManagerNative", "addLicense", Long.valueOf(System.nanoTime() - jNanoTime));
        return strNativeAddLicense;
    }

    public static synchronized int checkFeatureAuth(String str, String str2) {
        return nativeCheckFeatureAuth(str, str2);
    }

    public static synchronized int checkSDKAuth(String str) {
        return nativeCheckSDKAuth(str);
    }

    public static synchronized int getIntValue(int i, int i2) {
        return nativeGetIntValue(i, i2);
    }

    public static synchronized License getLicense(String str) {
        return nativeGetLicenseInfo(str);
    }

    public static synchronized String getSDKEdition(String str) {
        return nativeGetSDKEdition(str);
    }

    public static synchronized void init(String str) {
        nativeInit(str);
    }

    private static native String nativeAddLicense(String str, String str2);

    private static native int nativeCheckFeatureAuth(String str, String str2);

    private static native int nativeCheckSDKAuth(String str);

    private static native int nativeGetIntValue(int i, int i2);

    private static native License nativeGetLicenseInfo(String str);

    private static native String nativeGetSDKEdition(String str);

    private static native int nativeInit(String str);

    private static native int nativeSetIntValue(int i, int i2);

    public static native void openLog(boolean z);

    public static synchronized void setAuthParams() {
        try {
            try {
                Method method = InfoWrapper.class.getMethod("getExpiredDegradeEnabled", null);
                method.setAccessible(true);
                nativeSetIntValue(0, ((Integer) method.invoke(null, null)).intValue());
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        } catch (ClassNotFoundException e3) {
            e3.printStackTrace();
        } catch (IllegalAccessException e4) {
            e4.printStackTrace();
        }
    }

    public static synchronized int setIntValue(int i, int i2) {
        return nativeSetIntValue(i, i2);
    }
}
