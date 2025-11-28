package com.ss.ttvideoengine.keystore.impl.rsa;

import java.security.PrivateKey;
import java.security.PublicKey;

/* loaded from: classes7.dex */
public interface RSAKeyLoader {
    void clearKey();

    PrivateKey getPrivateKey();

    PublicKey getPublicKey();

    boolean loadKey();
}
