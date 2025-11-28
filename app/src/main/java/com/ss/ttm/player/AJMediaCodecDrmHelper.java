package com.ss.ttm.player;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import androidx.annotation.RequiresApi;
import com.ss.ttm.utils.AVLogger;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public class AJMediaCodecDrmHelper {
    private static final String TAG = "JAJMediaCodecDrmHelper";
    private AJMediaDrm mAJMediaDrm;
    private MediaCodec.CryptoInfo mCryptoInfo;
    private MediaCrypto mMediaCrypto;

    @TargetApi(21)
    public void closeDrm() {
        MediaCrypto mediaCrypto = this.mMediaCrypto;
        if (mediaCrypto != null) {
            mediaCrypto.release();
            this.mMediaCrypto = null;
        }
        if (this.mAJMediaDrm != null) {
            AJMediaDrmManager.getInstance().closeDrm(this.mAJMediaDrm);
            this.mAJMediaDrm = null;
        }
    }

    public boolean drmNeedSecureDecoder(String str) {
        AJMediaDrm aJMediaDrm = this.mAJMediaDrm;
        boolean zNeedSecureDecoder = aJMediaDrm != null ? aJMediaDrm.needSecureDecoder() : false;
        MediaCrypto mediaCrypto = this.mMediaCrypto;
        AVLogger.Debug(TAG, this, "drmNeedSecureDecoder : " + zNeedSecureDecoder + " , cryptoRequireSecureDecoder : " + (mediaCrypto != null ? mediaCrypto.requiresSecureDecoderComponent(str) : false));
        return zNeedSecureDecoder;
    }

    public boolean drmSupportSecureDecoder() {
        if (this.mAJMediaDrm != null) {
            return !"L3".equals(r0.getSecurityLevel());
        }
        return false;
    }

    @RequiresApi(24)
    public void fillMediaCodecCryptoInfo(byte[] bArr, byte[] bArr2, int i, int i2, int[] iArr, int[] iArr2, int i3, int i4) {
        if (this.mCryptoInfo == null) {
            this.mCryptoInfo = new MediaCodec.CryptoInfo();
        }
        MediaCodec.CryptoInfo cryptoInfo = this.mCryptoInfo;
        cryptoInfo.mode = i4;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.numSubSamples = i3;
        int[] iArr3 = cryptoInfo.numBytesOfClearData;
        if (iArr3 == null || iArr3.length < i3) {
            cryptoInfo.numBytesOfClearData = new int[i3];
        }
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr4 == null || iArr4.length < i3) {
            cryptoInfo.numBytesOfEncryptedData = new int[i3];
        }
        for (int i5 = 0; i5 < i3; i5++) {
            MediaCodec.CryptoInfo cryptoInfo2 = this.mCryptoInfo;
            cryptoInfo2.numBytesOfClearData[i5] = iArr[i5];
            cryptoInfo2.numBytesOfEncryptedData[i5] = iArr2[i5];
        }
        this.mCryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(i, i2));
    }

    public MediaCodec.CryptoInfo getCryptoInfo() {
        return this.mCryptoInfo;
    }

    public MediaCrypto getMediaCrypto() {
        return this.mMediaCrypto;
    }

    @RequiresApi(api = 18)
    public int openDrm(String str, String str2, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i;
        int[] iArr = {1};
        AJMediaDrm aJMediaDrmOpenDrm = AJMediaDrmManager.getInstance().OpenDrm(z, iArr);
        this.mAJMediaDrm = aJMediaDrmOpenDrm;
        if (aJMediaDrmOpenDrm == null) {
            AVLogger.Error(TAG, this, "AJMediaDrmManager OpenDrm failed!");
            int i2 = iArr[0];
            i = i2 < 0 ? i2 : -1;
            iArr[0] = i;
            return i;
        }
        if (!AJMediaDrmManager.getInstance().doKeyRequest(this.mAJMediaDrm, str, str2, iArr)) {
            AVLogger.Error(TAG, this, "AJMediaDrmManager postKeyRequest failed!");
            AJMediaDrmManager.getInstance().closeDrm(this.mAJMediaDrm);
            int i3 = iArr[0];
            i = i3 < 0 ? i3 : -1;
            iArr[0] = i;
            return i;
        }
        MediaCrypto mediaCryptoGenerateMediaCrypto = this.mAJMediaDrm.generateMediaCrypto();
        this.mMediaCrypto = mediaCryptoGenerateMediaCrypto;
        if (mediaCryptoGenerateMediaCrypto != null) {
            return 0;
        }
        AVLogger.Error(TAG, this, "generate MediaCrypto failed!");
        AJMediaDrmManager.getInstance().closeDrm(this.mAJMediaDrm);
        return -2;
    }

    @RequiresApi(api = 18)
    public int openDrmV2(boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AJMediaDrm ajMediaDrm = AJMediaDrmManager.getInstance().getAjMediaDrm();
        this.mAJMediaDrm = ajMediaDrm;
        if (ajMediaDrm == null) {
            AVLogger.Error(TAG, this, "AJMediaDrmManager getAjMediaDrm failed!");
            return -1;
        }
        MediaCrypto mediaCrypto = ajMediaDrm.getMediaCrypto();
        this.mMediaCrypto = mediaCrypto;
        if (mediaCrypto != null) {
            return 0;
        }
        AVLogger.Error(TAG, this, "openDrmV2 generate MediaCrypto failed!");
        AJMediaDrmManager.getInstance().closeDrm(this.mAJMediaDrm);
        return -2;
    }
}
