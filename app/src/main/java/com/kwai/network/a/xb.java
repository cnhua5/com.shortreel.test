package com.kwai.network.a;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes6.dex */
public class xb implements vb {
    @Override // com.kwai.network.a.vb
    public String a(String str) throws NoSuchAlgorithmException {
        byte[] bArrDigest;
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            bArrDigest = messageDigest.digest();
        } catch (NoSuchAlgorithmException e) {
            jd.a(e);
            bArrDigest = null;
        }
        return new BigInteger(bArrDigest).abs().toString(36);
    }
}
