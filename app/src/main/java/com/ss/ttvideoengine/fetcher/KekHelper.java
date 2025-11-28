package com.ss.ttvideoengine.fetcher;

import android.content.Context;
import android.util.Base64;
import com.ss.ttvideoengine.JniUtils;
import com.ss.ttvideoengine.keystore.TTVideoEngineCipher;
import com.ss.ttvideoengine.keystore.TTVideoEngineCipherFactory;

/* loaded from: classes7.dex */
public class KekHelper {
    private static final String TAG = "KekHelper";
    private static volatile KekHelper sInstance;
    private Context mContext;
    private TTVideoEngineCipher engineCipher = null;
    private String mKek = null;

    private KekHelper(Context context) {
        this.mContext = null;
        if (context == null) {
            return;
        }
        this.mContext = context.getApplicationContext();
        genCipher(false);
    }

    private void genCipher(boolean z) {
        TTVideoEngineCipher.CipherContext cipherContext = new TTVideoEngineCipher.CipherContext();
        cipherContext.context = this.mContext;
        cipherContext.id = "_drmkek";
        cipherContext.transformation = TTVideoEngineCipher.CipherTransformation.RSA_NONE_PKCS1;
        cipherContext.forceUpdate = z;
        this.engineCipher = TTVideoEngineCipherFactory.createEngineCipher(cipherContext);
    }

    public static KekHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (KekHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new KekHelper(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public String decryptPlayAuth(String str) {
        byte[] bArrDecrypt;
        TTVideoEngineCipher tTVideoEngineCipher = this.engineCipher;
        if (tTVideoEngineCipher == null || (bArrDecrypt = tTVideoEngineCipher.decrypt(Base64.decode(str, 0))) == null) {
            return null;
        }
        return new String(bArrDecrypt);
    }

    public String getKek(boolean z) {
        byte[] bArrTransformEncodeV2;
        if (this.engineCipher == null) {
            return null;
        }
        if (z) {
            this.mKek = null;
            genCipher(true);
        }
        String str = this.mKek;
        if (str != null) {
            return str;
        }
        byte[] bArr = this.engineCipher.getByte(TTVideoEngineCipher.ByteKey.publicKey);
        if (bArr == null) {
            return null;
        }
        try {
            bArrTransformEncodeV2 = JniUtils.transformEncodeV2(bArr);
        } catch (Exception unused) {
            bArrTransformEncodeV2 = null;
        }
        if (bArrTransformEncodeV2 == null) {
            return null;
        }
        String strEncodeToString = Base64.encodeToString(bArrTransformEncodeV2, 0);
        this.mKek = strEncodeToString;
        return strEncodeToString;
    }
}
