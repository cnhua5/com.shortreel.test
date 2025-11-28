package com.ss.ttvideoengine.keystore.impl.aes;

import java.security.Key;

/* loaded from: classes7.dex */
public interface AESKeyLoader {
    void clearKey();

    Key getKey();

    boolean loadKey();
}
