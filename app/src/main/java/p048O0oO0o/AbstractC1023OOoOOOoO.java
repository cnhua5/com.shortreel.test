package p048O0oO0o;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlin.UByte;

/* renamed from: O0oȥO0oࡐȥ.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1023OOoOOOoO {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static long m1017O000oO000o(byte[] bArr) {
        return m1021oOOoooOOoo(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m1018O00ooO00oo(byte[] bArr) {
        return (bArr[10] & UByte.MAX_VALUE) | ((bArr[11] & UByte.MAX_VALUE) << 8);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m1019O0O0oO0O0o(ByteBuffer byteBuffer) {
        return (int) ((m1021oOOoooOOoo(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : (byte) 0) * 48000) / 1000000);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static long m1020O0OOoO0OOo(long j) {
        return (j * 1000000000) / 48000;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static long m1021oOOoooOOoo(byte b, byte b2) {
        int i;
        int i2 = b & UByte.MAX_VALUE;
        int i3 = b & 3;
        if (i3 != 0) {
            i = 2;
            if (i3 != 1 && i3 != 2) {
                i = b2 & 63;
            }
        } else {
            i = 1;
        }
        int i4 = i2 >> 3;
        return i * (i4 >= 16 ? 2500 << r6 : i4 >= 12 ? 10000 << (i4 & 1) : (i4 & 3) == 3 ? 60000 : 10000 << r6);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m1022oOoOoOoO(byte[] bArr) {
        return bArr[9] & UByte.MAX_VALUE;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static List m1023oOooOoOooO(byte[] bArr) {
        long jM1020O0OOoO0OOo = m1020O0OOoO0OOo(m1018O00ooO00oo(bArr));
        long jM1020O0OOoO0OOo2 = m1020O0OOoO0OOo(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m1024oOooooOooo(jM1020O0OOoO0OOo));
        arrayList.add(m1024oOooooOooo(jM1020O0OOoO0OOo2));
        return arrayList;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static byte[] m1024oOooooOooo(long j) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j).array();
    }
}
