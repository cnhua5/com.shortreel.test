package com.ss.ttm.utils;

import com.ss.ttm.player.Keep;
import com.ss.ttm.player.TTPlayer;
import com.ss.ttm.utils.InitConfig;

@Keep
/* loaded from: classes7.dex */
public class ConfigImpl extends ConfigAPI {

    /* renamed from: oOooOęoOooOၑę */
    public static final /* synthetic */ int f14929oOooOoOooO = 0;
    private long mHandle;

    static {
        TTPlayer.getAppPath();
    }

    public ConfigImpl(long j, @InitConfig.Type int i) {
        this.mHandle = 0L;
        if (i == 0) {
            this.mHandle = _nativeCreate(j);
        } else if (i == 1) {
            this.mHandle = _nativeCopy(j);
        }
    }

    private static native long _nativeCopy(long j);

    private static native long _nativeCreate(long j);

    private static native int _nativeGetInt(long j, int i, int i2);

    private static native void _nativeRelease(long j);

    private static native void _nativeSetInt(long j, int i, int i2);

    @Keep
    public static ConfigAPI create(long j, @InitConfig.Type int i) {
        return new ConfigImpl(j, i);
    }

    @Override // com.ss.ttm.utils.ConfigAPI
    public int getIntValue(int i, int i2) {
        long j = this.mHandle;
        return j != 0 ? _nativeGetInt(j, i, i2) : i2;
    }

    @Override // com.ss.ttm.utils.ConfigAPI
    public long nativeHandle() {
        return this.mHandle;
    }

    @Override // com.ss.ttm.utils.ConfigAPI
    public void release() {
        long j = this.mHandle;
        if (j != 0) {
            this.mHandle = 0L;
            _nativeRelease(j);
        }
    }

    @Override // com.ss.ttm.utils.ConfigAPI
    public void setIntValue(int i, int i2) {
        long j = this.mHandle;
        if (j != 0) {
            _nativeSetInt(j, i, i2);
        }
    }
}
