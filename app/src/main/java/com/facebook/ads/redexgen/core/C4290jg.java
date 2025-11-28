package com.facebook.ads.redexgen.core;

import kotlin.UByte;

/* renamed from: com.facebook.ads.redexgen.X.jg, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C4290jg extends GQ {
    public C4290jg(C4R c4r, long j, long j2) {
        super(new C4389lU(), new C4291jh(c4r), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    public static int A00(byte[] bArr, int i) {
        return ((bArr[i] & UByte.MAX_VALUE) << 24) | ((bArr[i + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i + 2] & UByte.MAX_VALUE) << 8) | (bArr[i + 3] & UByte.MAX_VALUE);
    }
}
