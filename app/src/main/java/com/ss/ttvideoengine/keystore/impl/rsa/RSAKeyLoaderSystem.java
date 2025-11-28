package com.ss.ttvideoengine.keystore.impl.rsa;

import android.security.keystore.KeyGenParameterSpec;
import androidx.annotation.RequiresApi;
import com.ss.ttvideoengine.keystore.impl.Transformation;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;

@RequiresApi(api = 23)
/* loaded from: classes7.dex */
public class RSAKeyLoaderSystem implements RSAKeyLoader {
    private static final String KEYSTORE_PROVIDER = "AndroidKeyStore";
    private String mAlias;
    private Transformation mTransformation;
    private PublicKey mPublicKey = null;
    private PrivateKey mPrivateKey = null;

    public RSAKeyLoaderSystem(String str, Transformation transformation) {
        this.mTransformation = transformation;
        this.mAlias = str;
    }

    @Override // com.ss.ttvideoengine.keystore.impl.rsa.RSAKeyLoader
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

    @Override // com.ss.ttvideoengine.keystore.impl.rsa.RSAKeyLoader
    public PrivateKey getPrivateKey() {
        return this.mPrivateKey;
    }

    @Override // com.ss.ttvideoengine.keystore.impl.rsa.RSAKeyLoader
    public PublicKey getPublicKey() {
        return this.mPublicKey;
    }

    @Override // com.ss.ttvideoengine.keystore.impl.rsa.RSAKeyLoader
    public boolean loadKey() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        try {
            KeyStore keyStore = KeyStore.getInstance(KEYSTORE_PROVIDER);
            if (keyStore != null) {
                keyStore.load(null);
                this.mPrivateKey = (PrivateKey) keyStore.getKey(this.mAlias, null);
                Certificate certificate = keyStore.getCertificate(this.mAlias);
                if (certificate != null) {
                    this.mPublicKey = certificate.getPublicKey();
                }
                if (this.mPrivateKey == null || this.mPublicKey == null) {
                    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(Transformation.ALGORITHM_RSA, KEYSTORE_PROVIDER);
                    keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(this.mAlias, 3).setEncryptionPaddings(this.mTransformation.padding).setUserAuthenticationRequired(false).setKeySize(2048).build());
                    KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                    if (keyPairGenerateKeyPair != null) {
                        this.mPrivateKey = keyPairGenerateKeyPair.getPrivate();
                        this.mPublicKey = keyPairGenerateKeyPair.getPublic();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return (this.mPublicKey == null || this.mPrivateKey == null) ? false : true;
    }
}
