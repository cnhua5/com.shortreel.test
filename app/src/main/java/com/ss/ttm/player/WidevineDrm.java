package com.ss.ttm.player;

import android.media.MediaCrypto;
import androidx.annotation.RequiresApi;
import com.ss.ttm.utils.AVLogger;
import java.lang.reflect.InvocationTargetException;

@JNINamespace("PLAYER")
/* loaded from: classes7.dex */
public class WidevineDrm extends NativeObject {
    private static final int DRM_KEY_FAILED_AJMEDIADRM_NULL = -1200;
    private static final String TAG = "WidevineDrm";
    private static final String mWidevinePssh = "EiA1ZjU3NmQ2OWZlMzgyMzhiMzgyNWNlM2MwMDAzMDQzYiIBMA==";
    private AJMediaDrm mAJMediaDrm;
    private MediaCrypto mMediaCrypto;

    @CalledByNative
    public WidevineDrm() {
    }

    @CalledByNative
    @RequiresApi(api = 18)
    public int doKeyRequest(String str) {
        return doKeyRequestv2(str, mWidevinePssh);
    }

    @CalledByNative
    @RequiresApi(api = 18)
    public int doKeyRequestv2(String str, String str2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int[] iArr = {1};
        if (this.mAJMediaDrm == null) {
            AVLogger.Error(TAG, this, "WidevineDrm mAJMediaDrm is null!");
            return DRM_KEY_FAILED_AJMEDIADRM_NULL;
        }
        if (AJMediaDrmManager.getInstance().doKeyRequest(this.mAJMediaDrm, str, str2, iArr)) {
            return 0;
        }
        AVLogger.Error(TAG, this, "WidevineDrm doKeyRequest failed!");
        AJMediaDrmManager.getInstance().closeDrm(this.mAJMediaDrm);
        int i = iArr[0];
        if (i >= 0) {
            i = -1;
        }
        iArr[0] = i;
        return i;
    }

    @CalledByNative
    @RequiresApi(api = 18)
    public int openDrm(boolean z, boolean z2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int[] iArr = {1};
        AJMediaDrmManager.getInstance().setUseNetClientEnable(Boolean.valueOf(z2));
        AJMediaDrm aJMediaDrmOpenDrm = AJMediaDrmManager.getInstance().OpenDrm(z, iArr);
        this.mAJMediaDrm = aJMediaDrmOpenDrm;
        if (aJMediaDrmOpenDrm == null) {
            AVLogger.Error(TAG, this, "AJMediaDrmManager openDrmV2 failed!");
            int i = iArr[0];
            if (i >= 0) {
                i = -1;
            }
            iArr[0] = i;
            return i;
        }
        MediaCrypto mediaCryptoGenerateMediaCrypto = aJMediaDrmOpenDrm.generateMediaCrypto();
        this.mMediaCrypto = mediaCryptoGenerateMediaCrypto;
        if (mediaCryptoGenerateMediaCrypto == null) {
            AVLogger.Error(TAG, this, "openDrmV2 generate MediaCrypto failed!");
            AJMediaDrmManager.getInstance().closeDrm(this.mAJMediaDrm);
            return -2;
        }
        AJMediaDrmManager.getInstance().setAJMediaDrm(this.mAJMediaDrm);
        this.mAJMediaDrm.setMediaCrypto(this.mMediaCrypto);
        return 0;
    }
}
