package com.thinkup.basead.exoplayer.oo.o;

import android.util.Log;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.mn.o0n;
import java.nio.ByteBuffer;
import java.util.UUID;

/* loaded from: classes7.dex */
public final class m0 {
    private static final String o = "PsshAtomUtil";

    public static class o {
        private final int m;
        private final byte[] n;
        private final UUID o;

        public o(UUID uuid, int i, byte[] bArr) {
            this.o = uuid;
            this.m = i;
            this.n = bArr;
        }
    }

    private m0() {
    }

    public static int m(byte[] bArr) {
        o oVarN = n(bArr);
        if (oVarN == null) {
            return -1;
        }
        return oVarN.m;
    }

    @Nullable
    private static o n(byte[] bArr) {
        o0n o0nVar = new o0n(bArr);
        if (o0nVar.m() < 32) {
            return null;
        }
        o0nVar.n(0);
        if (o0nVar.mo() != o0nVar.o() + 4 || o0nVar.mo() != com.thinkup.basead.exoplayer.oo.o.o.no0) {
            return null;
        }
        int iO = com.thinkup.basead.exoplayer.oo.o.o.o(o0nVar.mo());
        if (iO > 1) {
            Log.w(o, "Unsupported pssh version: ".concat(String.valueOf(iO)));
            return null;
        }
        UUID uuid = new UUID(o0nVar.mm(), o0nVar.mm());
        if (iO == 1) {
            o0nVar.o0(o0nVar.no() * 16);
        }
        int iNo = o0nVar.no();
        if (iNo != o0nVar.o()) {
            return null;
        }
        byte[] bArr2 = new byte[iNo];
        o0nVar.o(bArr2, 0, iNo);
        return new o(uuid, iO, bArr2);
    }

    private static byte[] o(UUID uuid, @Nullable UUID[] uuidArr, @Nullable byte[] bArr) {
        boolean z = uuidArr != null;
        int length = bArr != null ? bArr.length : 0;
        int length2 = length + 32;
        if (z) {
            length2 += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
        byteBufferAllocate.putInt(length2);
        byteBufferAllocate.putInt(com.thinkup.basead.exoplayer.oo.o.o.no0);
        byteBufferAllocate.putInt(z ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (z) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    @Nullable
    public static UUID o(byte[] bArr) {
        o oVarN = n(bArr);
        if (oVarN == null) {
            return null;
        }
        return oVarN.o;
    }

    @Nullable
    public static byte[] o(byte[] bArr, UUID uuid) {
        o oVarN = n(bArr);
        if (oVarN == null) {
            return null;
        }
        if (uuid == null || uuid.equals(oVarN.o)) {
            return oVarN.n;
        }
        Log.w(o, "UUID mismatch. Expected: " + uuid + ", got: " + oVarN.o + com.thinkup.core.common.n.mo.on0);
        return null;
    }

    private static byte[] o(UUID uuid, @Nullable byte[] bArr) {
        int length = bArr != null ? bArr.length : 0;
        int i = length + 32;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.putInt(i);
        byteBufferAllocate.putInt(com.thinkup.basead.exoplayer.oo.o.o.no0);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }
}
