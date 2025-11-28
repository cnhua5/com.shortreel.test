package com.ss.ttvideoengine.keystore.impl.aes;

import android.security.keystore.KeyGenParameterSpec;
import androidx.annotation.RequiresApi;
import com.ss.ttvideoengine.keystore.impl.Transformation;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

@RequiresApi(api = 23)
/* loaded from: classes7.dex */
public class AESKeyLoaderSystem implements AESKeyLoader {
    private static final String KEYSTORE_PROVIDER = "AndroidKeyStore";
    private String mAlias;
    private SecretKey mKey = null;
    private Transformation mTransformation;

    public AESKeyLoaderSystem(String str, Transformation transformation) {
        this.mAlias = str;
        this.mTransformation = transformation;
    }

    @Override // com.ss.ttvideoengine.keystore.impl.aes.AESKeyLoader
    public void clearKey() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance(KEYSTORE_PROVIDER);
            if (keyStore != null) {
                keyStore.load(null);
                keyStore.deleteEntry(this.mAlias);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.ttvideoengine.keystore.impl.aes.AESKeyLoader
    public Key getKey() {
        return this.mKey;
    }

    @Override // com.ss.ttvideoengine.keystore.impl.aes.AESKeyLoader
    public boolean loadKey() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        try {
            KeyStore keyStore = KeyStore.getInstance(KEYSTORE_PROVIDER);
            if (keyStore == null) {
                return false;
            }
            keyStore.load(null);
            KeyStore.SecretKeyEntry secretKeyEntry = (KeyStore.SecretKeyEntry) keyStore.getEntry(this.mAlias, null);
            if (secretKeyEntry != null) {
                this.mKey = secretKeyEntry.getSecretKey();
            }
            if (this.mKey != null) {
                return true;
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance(this.mTransformation.algorithm, KEYSTORE_PROVIDER);
            keyGenerator.init(new KeyGenParameterSpec.Builder(this.mAlias, 3).setBlockModes(this.mTransformation.blockMode).setEncryptionPaddings(this.mTransformation.padding).setUserAuthenticationRequired(false).setKeySize(128).build());
            SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
            this.mKey = secretKeyGenerateKey;
            return secretKeyGenerateKey != null;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
