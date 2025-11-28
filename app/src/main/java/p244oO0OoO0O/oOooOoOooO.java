package p244oO0OoO0O;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import p049O0oO0o.oOoOoOoO;

/* renamed from: oO0OɡoO0Oࣷɡ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final OutputStream f18018oOooOoOooO = new C0701oOooOoOooO();

    /* renamed from: oO0OɡoO0Oࣷɡ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public class C0701oOooOoOooO extends OutputStream {
        public String toString() {
            return "ByteStreams.nullOutputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(bArr);
            AbstractC5159O0oOOO0oOO.m10695O0oO0O0oO0(i, i2 + i, bArr.length);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static byte[] m17931oOoOoOoO(InputStream inputStream, Queue queue, int i) throws IOException {
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(i) * 2));
        while (i < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i);
            byte[] bArr = new byte[iMin2];
            queue.add(bArr);
            int i2 = 0;
            while (i2 < iMin2) {
                int i3 = inputStream.read(bArr, i2, iMin2 - i2);
                if (i3 == -1) {
                    return m17932oOooOoOooO(queue, i);
                }
                i2 += i3;
                i += i3;
            }
            iMin = oOoOoOoO.m1079oOOoooOOoo(iMin, iMin < 4096 ? 4 : 2);
        }
        if (inputStream.read() == -1) {
            return m17932oOooOoOooO(queue, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static byte[] m17932oOooOoOooO(Queue queue, int i) {
        if (queue.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) queue.remove();
        if (bArr.length == i) {
            return bArr;
        }
        int length = i - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        while (length > 0) {
            byte[] bArr2 = (byte[]) queue.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static byte[] m17933oOooooOooo(InputStream inputStream) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(inputStream);
        return m17931oOoOoOoO(inputStream, new ArrayDeque(20), 0);
    }
}
