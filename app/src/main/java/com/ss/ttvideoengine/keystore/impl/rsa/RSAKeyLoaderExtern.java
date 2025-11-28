package com.ss.ttvideoengine.keystore.impl.rsa;

import android.content.Context;
import com.ss.ttvideoengine.keystore.impl.DbKeyStore;
import com.ss.ttvideoengine.keystore.impl.Transformation;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* loaded from: classes7.dex */
public class RSAKeyLoaderExtern implements RSAKeyLoader {
    private String mAlias;
    private DbKeyStore mDbKeyStore;
    private Transformation mTransformation;
    private PublicKey mPublicKey = null;
    private PrivateKey mPrivateKey = null;

    public RSAKeyLoaderExtern(Context context, String str, Transformation transformation) {
        this.mDbKeyStore = null;
        this.mTransformation = null;
        this.mAlias = null;
        if (context != null) {
            this.mDbKeyStore = DbKeyStore.getInstance(context);
        }
        this.mTransformation = transformation;
        this.mAlias = str;
    }

    private boolean storeKeyPair(String str, String str2) {
        boolean zStoreKey;
        boolean zStoreKey2;
        PublicKey publicKey = this.mPublicKey;
        if (publicKey == null || this.mPrivateKey == null) {
            zStoreKey = false;
            zStoreKey2 = false;
        } else {
            zStoreKey2 = this.mDbKeyStore.storeKey(str2, publicKey.getEncoded());
            zStoreKey = this.mDbKeyStore.storeKey(str, this.mPrivateKey.getEncoded());
        }
        if (zStoreKey2 && zStoreKey) {
            return true;
        }
        clearKey();
        return false;
    }

    @Override // com.ss.ttvideoengine.keystore.impl.rsa.RSAKeyLoader
    public void clearKey() {
        if (this.mDbKeyStore == null) {
            return;
        }
        String str = this.mAlias + "_prk";
        String str2 = this.mAlias + "_puk";
        this.mDbKeyStore.load();
        this.mDbKeyStore.clearKey(str2);
        this.mDbKeyStore.clearKey(str);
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
    public boolean loadKey() throws NoSuchAlgorithmException {
        KeyPairGenerator keyPairGenerator;
        DbKeyStore dbKeyStore = this.mDbKeyStore;
        if (dbKeyStore != null) {
            dbKeyStore.load();
            String str = this.mAlias + "_prk";
            String str2 = this.mAlias + "_puk";
            byte[] key = this.mDbKeyStore.getKey(str);
            if (key != null) {
                try {
                    this.mPrivateKey = KeyFactory.getInstance(Transformation.ALGORITHM_RSA).generatePrivate(new PKCS8EncodedKeySpec(key));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            byte[] key2 = this.mDbKeyStore.getKey(str2);
            if (key2 != null) {
                try {
                    this.mPublicKey = KeyFactory.getInstance(Transformation.ALGORITHM_RSA).generatePublic(new X509EncodedKeySpec(key2));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            if (this.mPrivateKey == null || this.mPublicKey == null) {
                try {
                    keyPairGenerator = KeyPairGenerator.getInstance(Transformation.ALGORITHM_RSA);
                } catch (Exception e3) {
                    e3.printStackTrace();
                    keyPairGenerator = null;
                }
                if (keyPairGenerator != null) {
                    keyPairGenerator.initialize(2048);
                    KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                    this.mPrivateKey = keyPairGenerateKeyPair.getPrivate();
                    this.mPublicKey = keyPairGenerateKeyPair.getPublic();
                    if (!storeKeyPair(str, str2)) {
                        this.mPublicKey = null;
                        this.mPrivateKey = null;
                    }
                }
            }
        }
        return (this.mPublicKey == null || this.mPrivateKey == null) ? false : true;
    }
}
