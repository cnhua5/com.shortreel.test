package p153OooOOOooOO;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: OooOOɲOooOOҍɲ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes5.dex */
public class O0OOoO0OOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f4434oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final String f4433oOooooOooo = O0Oo0O0Oo0.m3754Oo0oOOo0oO(UUID.randomUUID().toString() + System.currentTimeMillis());

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final AtomicLong f4432oOoOoOoO = new AtomicLong(0);

    public O0OOoO0OOo() {
        byte[] bArr = new byte[10];
        m3729O00ooO00oo(bArr);
        m3728O000oO000o(bArr);
        m3730oOOoooOOoo(bArr);
        String strM3748OOo0OOo0 = O0Oo0O0Oo0.m3748OOo0OOo0(bArr);
        Locale locale = Locale.US;
        this.f4434oOooOoOooO = String.format(locale, "%s%s%s%s", strM3748OOo0OOo0.substring(0, 12), strM3748OOo0OOo0.substring(12, 16), strM3748OOo0OOo0.subSequence(16, 20), f4433oOooooOooo.substring(0, 12)).toUpperCase(locale);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static byte[] m3726oOooOoOooO(long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt((int) j);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static byte[] m3727oOooooOooo(long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.putShort((short) j);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m3728O000oO000o(byte[] bArr) {
        byte[] bArrM3727oOooooOooo = m3727oOooooOooo(f4432oOoOoOoO.incrementAndGet());
        bArr[6] = bArrM3727oOooooOooo[0];
        bArr[7] = bArrM3727oOooooOooo[1];
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m3729O00ooO00oo(byte[] bArr) {
        long time = new Date().getTime();
        byte[] bArrM3726oOooOoOooO = m3726oOooOoOooO(time / 1000);
        bArr[0] = bArrM3726oOooOoOooO[0];
        bArr[1] = bArrM3726oOooOoOooO[1];
        bArr[2] = bArrM3726oOooOoOooO[2];
        bArr[3] = bArrM3726oOooOoOooO[3];
        byte[] bArrM3727oOooooOooo = m3727oOooooOooo(time % 1000);
        bArr[4] = bArrM3727oOooooOooo[0];
        bArr[5] = bArrM3727oOooooOooo[1];
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m3730oOOoooOOoo(byte[] bArr) {
        byte[] bArrM3727oOooooOooo = m3727oOooooOooo(Integer.valueOf(Process.myPid()).shortValue());
        bArr[8] = bArrM3727oOooooOooo[0];
        bArr[9] = bArrM3727oOooooOooo[1];
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String m3731oOoOoOoO() {
        return this.f4434oOooOoOooO;
    }

    public String toString() {
        return this.f4434oOooOoOooO;
    }
}
