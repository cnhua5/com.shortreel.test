package com.google.android.gms.internal.ads;

import kotlin.UByte;

/* loaded from: classes5.dex */
final class zzamy extends zzacg {
    public zzamy(zzel zzelVar, long j, long j2) {
        super(new zzacb(), new zzamx(zzelVar, null), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    public static /* synthetic */ int zzh(byte[] bArr, int i) {
        return (bArr[i + 3] & UByte.MAX_VALUE) | ((bArr[i] & UByte.MAX_VALUE) << 24) | ((bArr[i + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i + 2] & UByte.MAX_VALUE) << 8);
    }
}
