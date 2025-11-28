package p092OOooOOoo;

import androidx.media3.container.Mp4Box;
import com.thinkup.core.common.n.mo;
import java.nio.ByteBuffer;
import java.util.UUID;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOooȹOOooપȹ.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1128O0o0OO0o0O {

    /* renamed from: OOooȹOOooપȹ.O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final byte[] f2533oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final UUID f2534oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f2535oOooooOooo;

        public oOooOoOooO(UUID uuid, int i, byte[] bArr) {
            this.f2534oOooOoOooO = uuid;
            this.f2535oOooooOooo = i;
            this.f2533oOoOoOoO = bArr;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static byte[] m1985O000oO000o(byte[] bArr, UUID uuid) {
        oOooOoOooO ooooooooooM1988oOOoooOOoo = m1988oOOoooOOoo(bArr);
        if (ooooooooooM1988oOOoooOOoo == null) {
            return null;
        }
        if (uuid.equals(ooooooooooM1988oOOoooOOoo.f2534oOooOoOooO)) {
            return ooooooooooM1988oOOoooOOoo.f2533oOoOoOoO;
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + ooooooooooM1988oOOoooOOoo.f2534oOooOoOooO + mo.on0);
        return null;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static UUID m1986O00ooO00oo(byte[] bArr) {
        oOooOoOooO ooooooooooM1988oOOoooOOoo = m1988oOOoooOOoo(bArr);
        if (ooooooooooM1988oOOoooOOoo == null) {
            return null;
        }
        return ooooooooooM1988oOOoooOOoo.f2534oOooOoOooO;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m1987O0O0oO0O0o(byte[] bArr) {
        oOooOoOooO ooooooooooM1988oOOoooOOoo = m1988oOOoooOOoo(bArr);
        if (ooooooooooM1988oOOoooOOoo == null) {
            return -1;
        }
        return ooooooooooM1988oOOoooOOoo.f2535oOooooOooo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOooOoOooO m1988oOOoooOOoo(byte[] bArr) {
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(bArr);
        if (c6454Oo0oOOo0oO.m17488O0O0oO0O0o() < 32) {
            return null;
        }
        c6454Oo0oOOo0oO.m17528o00O0o00O0(0);
        if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() != c6454Oo0oOOo0oO.m17533oOooOoOooO() + 4 || c6454Oo0oOOo0oO.m17498O0oo0O0oo0() != 1886614376) {
            return null;
        }
        int iM2018oOoOoOoO = AbstractC1135oOooOoOooO.m2018oOoOoOoO(c6454Oo0oOOo0oO.m17498O0oo0O0oo0());
        if (iM2018oOoOoOoO > 1) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("PsshAtomUtil", "Unsupported pssh version: " + iM2018oOoOoOoO);
            return null;
        }
        UUID uuid = new UUID(c6454Oo0oOOo0oO.m17508Oo0oOOo0oO(), c6454Oo0oOOo0oO.m17508Oo0oOOo0oO());
        if (iM2018oOoOoOoO == 1) {
            c6454Oo0oOOo0oO.m17530o00Oo00O(c6454Oo0oOOo0oO.m17519OooOoOooOo() * 16);
        }
        int iM17519OooOoOooOo = c6454Oo0oOOo0oO.m17519OooOoOooOo();
        if (iM17519OooOoOooOo != c6454Oo0oOOo0oO.m17533oOooOoOooO()) {
            return null;
        }
        byte[] bArr2 = new byte[iM17519OooOoOooOo];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr2, 0, iM17519OooOoOooOo);
        return new oOooOoOooO(uuid, iM2018oOoOoOoO, bArr2);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m1989oOoOoOoO(byte[] bArr) {
        return m1988oOOoooOOoo(bArr) != null;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static byte[] m1990oOooOoOooO(UUID uuid, byte[] bArr) {
        return m1991oOooooOooo(uuid, null, bArr);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static byte[] m1991oOooooOooo(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(Mp4Box.TYPE_pssh);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }
}
