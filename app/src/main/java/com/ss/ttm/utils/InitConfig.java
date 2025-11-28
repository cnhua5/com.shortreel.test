package com.ss.ttm.utils;

import java.lang.reflect.Method;

/* loaded from: classes7.dex */
public class InitConfig {
    static final int Chain = 0;
    static final int Copy = 1;
    static ConfigFactory gFactory = null;
    private static volatile boolean mHasTriedGetMethod = false;
    static Method sMethodCreate;
    private boolean committed = false;
    private ConfigAPI mNative;

    public InitConfig(long j, @Type int i) throws SecurityException {
        this.mNative = null;
        ConfigFactory configFactory = gFactory;
        if (configFactory != null) {
            this.mNative = configFactory.createConfig(j, i);
            return;
        }
        if (!mHasTriedGetMethod) {
            synchronized (InitConfig.class) {
                if (!mHasTriedGetMethod) {
                    mHasTriedGetMethod = true;
                    try {
                        int i2 = ConfigImpl.f14929oOooOoOooO;
                        sMethodCreate = ConfigImpl.class.getDeclaredMethod("create", Long.TYPE, Integer.TYPE);
                    } catch (Exception unused) {
                        sMethodCreate = null;
                    }
                }
            }
        }
        Method method = sMethodCreate;
        if (method == null) {
            return;
        }
        try {
            method.setAccessible(true);
            this.mNative = (ConfigAPI) sMethodCreate.invoke(null, Long.valueOf(j), Integer.valueOf(i));
        } catch (Exception unused2) {
        }
    }

    public static void setFactory(ConfigFactory configFactory) {
        gFactory = configFactory;
    }

    public void commit() {
        this.committed = true;
    }

    public void finalize() throws Throwable {
        super.finalize();
        release();
    }

    public int getIntValue(int i, int i2) {
        ConfigAPI configAPI = this.mNative;
        return configAPI != null ? configAPI.getIntValue(i, i2) : i2;
    }

    public long nativeHandle() {
        ConfigAPI configAPI = this.mNative;
        if (configAPI == null) {
            return 0L;
        }
        return configAPI.nativeHandle();
    }

    public void release() {
        ConfigAPI configAPI = this.mNative;
        this.mNative = null;
        if (configAPI != null) {
            configAPI.release();
        }
    }

    public void setIntValue(int i, int i2) {
        ConfigAPI configAPI = this.mNative;
        if (configAPI == null || this.committed) {
            return;
        }
        configAPI.setIntValue(i, i2);
    }
}
