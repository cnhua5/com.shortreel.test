package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import kotlin.UByte;

/* loaded from: classes5.dex */
public final class zzrj extends zzcg {
    private static final int zzd = Float.floatToIntBits(Float.NaN);

    private static void zzq(int i, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (i * 4.656612875245797E-10d));
        if (iFloatToIntBits == zzd) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // com.google.android.gms.internal.ads.zzcf
    public final void zzd(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferZzk;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        int i2 = this.zzb.zzd;
        if (i2 == 21) {
            byteBufferZzk = zzk((i / 3) * 4);
            while (iPosition < iLimit) {
                zzq(((byteBuffer.get(iPosition) & UByte.MAX_VALUE) << 8) | ((byteBuffer.get(iPosition + 1) & UByte.MAX_VALUE) << 16) | ((byteBuffer.get(iPosition + 2) & UByte.MAX_VALUE) << 24), byteBufferZzk);
                iPosition += 3;
            }
        } else if (i2 == 22) {
            byteBufferZzk = zzk(i);
            while (iPosition < iLimit) {
                int i3 = byteBuffer.get(iPosition) & UByte.MAX_VALUE;
                int i4 = (byteBuffer.get(iPosition + 1) & UByte.MAX_VALUE) << 8;
                zzq(i3 | i4 | ((byteBuffer.get(iPosition + 2) & UByte.MAX_VALUE) << 16) | ((byteBuffer.get(iPosition + 3) & UByte.MAX_VALUE) << 24), byteBufferZzk);
                iPosition += 4;
            }
        } else if (i2 == 1342177280) {
            byteBufferZzk = zzk((i / 3) * 4);
            while (iPosition < iLimit) {
                zzq(((byteBuffer.get(iPosition + 2) & UByte.MAX_VALUE) << 8) | ((byteBuffer.get(iPosition + 1) & UByte.MAX_VALUE) << 16) | ((byteBuffer.get(iPosition) & UByte.MAX_VALUE) << 24), byteBufferZzk);
                iPosition += 3;
            }
        } else {
            if (i2 != 1610612736) {
                throw new IllegalStateException();
            }
            byteBufferZzk = zzk(i);
            while (iPosition < iLimit) {
                int i5 = byteBuffer.get(iPosition + 3) & UByte.MAX_VALUE;
                int i6 = (byteBuffer.get(iPosition + 2) & UByte.MAX_VALUE) << 8;
                zzq(i5 | i6 | ((byteBuffer.get(iPosition + 1) & UByte.MAX_VALUE) << 16) | ((byteBuffer.get(iPosition) & UByte.MAX_VALUE) << 24), byteBufferZzk);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferZzk.flip();
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final zzcc zzm(zzcc zzccVar) throws zzce {
        int i = zzccVar.zzd;
        String str = zzeo.zza;
        if (i == 21 || i == 1342177280 || i == 22 || i == 1610612736) {
            return new zzcc(zzccVar.zzb, zzccVar.zzc, 4);
        }
        if (i == 4) {
            return zzcc.zza;
        }
        throw new zzce("Unhandled input format:", zzccVar);
    }
}
