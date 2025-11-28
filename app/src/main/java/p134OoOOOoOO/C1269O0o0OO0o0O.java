package p134OoOOOoOO;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* renamed from: OoOOʝOoOOǹʝ.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C1269O0o0OO0o0O {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final byte f3843oOooOoOooO = Byte.parseByte("01110000", 2);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final byte f3844oOooooOooo = Byte.parseByte("00001111", 2);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static byte[] m3218oOoOoOoO(UUID uuid, byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        return byteBufferWrap.array();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m3219oOooooOooo(byte[] bArr) {
        return new String(Base64.encode(bArr, 11), Charset.defaultCharset()).substring(0, 22);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String m3220oOooOoOooO() {
        byte[] bArrM3218oOoOoOoO = m3218oOoOoOoO(UUID.randomUUID(), new byte[17]);
        byte b = bArrM3218oOoOoOoO[0];
        bArrM3218oOoOoOoO[16] = b;
        bArrM3218oOoOoOoO[0] = (byte) ((b & f3844oOooooOooo) | f3843oOooOoOooO);
        return m3219oOooooOooo(bArrM3218oOoOoOoO);
    }
}
