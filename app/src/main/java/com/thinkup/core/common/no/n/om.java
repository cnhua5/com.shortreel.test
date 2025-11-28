package com.thinkup.core.common.no.n;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.UByte;

/* loaded from: classes7.dex */
public class om implements Serializable, Comparable<om> {
    private static final long om = 1;
    final byte[] n;
    transient int o0;
    transient String oo;
    static final char[] o = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final om m = o(new byte[0]);

    public om(byte[] bArr) {
        this.n = bArr;
    }

    private om nm() {
        return o0("SHA-512");
    }

    public static om o(byte... bArr) {
        if (bArr != null) {
            return new om((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(om omVar) {
        om omVar2 = omVar;
        int iMm = mm();
        int iMm2 = omVar2.mm();
        int iMin = Math.min(iMm, iMm2);
        for (int i = 0; i < iMin; i++) {
            int iM = m(i) & UByte.MAX_VALUE;
            int iM2 = omVar2.m(i) & UByte.MAX_VALUE;
            if (iM != iM2) {
                return iM < iM2 ? -1 : 1;
            }
        }
        if (iMm == iMm2) {
            return 0;
        }
        return iMm < iMm2 ? -1 : 1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof om) {
            om omVar = (om) obj;
            int iMm = omVar.mm();
            byte[] bArr = this.n;
            if (iMm == bArr.length && omVar.o(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.o0;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.n);
        this.o0 = iHashCode;
        return iHashCode;
    }

    public String m() {
        return m.o(this.n);
    }

    public om m0() {
        int i = 0;
        while (true) {
            byte[] bArr = this.n;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new om(bArr2);
            }
            i++;
        }
    }

    public int mm() {
        return this.n.length;
    }

    public byte[] mn() {
        return (byte[]) this.n.clone();
    }

    public om mo() {
        int i = 0;
        while (true) {
            byte[] bArr = this.n;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 97 && b <= 122) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b - 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 97 && b2 <= 122) {
                        bArr2[i2] = (byte) (b2 - 32);
                    }
                }
                return new om(bArr2);
            }
            i++;
        }
    }

    public om n() {
        return o0("MD5");
    }

    public byte[] n0() {
        return this.n;
    }

    public ByteBuffer no() {
        return ByteBuffer.wrap(this.n).asReadOnlyBuffer();
    }

    public om o0() {
        return o0(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
    }

    public String om() {
        return m.m(this.n);
    }

    public String on() {
        byte[] bArr = this.n;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = o;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public om oo() {
        return o0("SHA-256");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        r3 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r9 = this;
            byte[] r0 = r9.n
            int r0 = r0.length
            if (r0 != 0) goto L8
            java.lang.String r0 = "[size=0]"
            return r0
        L8:
            java.lang.String r0 = r9.o()
            int r1 = r0.length()
            r2 = 0
            r3 = r2
            r4 = r3
        L13:
            r5 = -1
            r6 = 64
            if (r3 >= r1) goto L3c
            if (r4 != r6) goto L1b
            goto L40
        L1b:
            int r7 = r0.codePointAt(r3)
            boolean r8 = java.lang.Character.isISOControl(r7)
            if (r8 == 0) goto L2d
            r8 = 10
            if (r7 == r8) goto L2d
            r8 = 13
            if (r7 != r8) goto L32
        L2d:
            r8 = 65533(0xfffd, float:9.1831E-41)
            if (r7 != r8) goto L34
        L32:
            r3 = r5
            goto L40
        L34:
            int r4 = r4 + 1
            int r5 = java.lang.Character.charCount(r7)
            int r3 = r3 + r5
            goto L13
        L3c:
            int r3 = r0.length()
        L40:
            java.lang.String r1 = "…]"
            java.lang.String r4 = "[size="
            java.lang.String r7 = "]"
            if (r3 != r5) goto L86
            byte[] r0 = r9.n
            int r0 = r0.length
            if (r0 > r6) goto L63
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[hex="
            r0.<init>(r1)
            java.lang.String r1 = r9.on()
            r0.append(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            return r0
        L63:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            byte[] r3 = r9.n
            int r3 = r3.length
            r0.append(r3)
            java.lang.String r3 = " hex="
            r0.append(r3)
            com.thinkup.core.common.no.n.om r2 = r9.o(r2, r6)
            java.lang.String r2 = r2.on()
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L86:
            java.lang.String r2 = r0.substring(r2, r3)
            java.lang.String r5 = "\\"
            java.lang.String r6 = "\\\\"
            java.lang.String r2 = r2.replace(r5, r6)
            java.lang.String r5 = "\n"
            java.lang.String r6 = "\\n"
            java.lang.String r2 = r2.replace(r5, r6)
            java.lang.String r5 = "\r"
            java.lang.String r6 = "\\r"
            java.lang.String r2 = r2.replace(r5, r6)
            int r0 = r0.length()
            if (r3 >= r0) goto Lc3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            byte[] r3 = r9.n
            int r3 = r3.length
            r0.append(r3)
            java.lang.String r3 = " text="
            r0.append(r3)
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        Lc3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[text="
            r0.<init>(r1)
            r0.append(r2)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.n.om.toString():java.lang.String");
    }

    public static om n(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str));
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((o(str.charAt(i2)) << 4) + o(str.charAt(i2 + 1)));
        }
        return o(bArr);
    }

    private om o0(String str) {
        try {
            return o(MessageDigest.getInstance(str).digest(this.n));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    private int om(om omVar) {
        return o(omVar.n0(), 0);
    }

    private boolean oo(om omVar) {
        return o(mm() - omVar.mm(), omVar, 0, omVar.mm());
    }

    public om m(om omVar) {
        return o("HmacSHA256", omVar);
    }

    public static om m(String str) {
        if (str != null) {
            byte[] bArrO = m.o(str);
            if (bArrO != null) {
                return new om(bArrO);
            }
            return null;
        }
        throw new IllegalArgumentException("base64 == null");
    }

    private static om o(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            omo.o(bArr.length, i, i2);
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return new om(bArr2);
        }
        throw new IllegalArgumentException("data == null");
    }

    private int oo(byte[] bArr) {
        return m(bArr, mm());
    }

    private om o0(om omVar) {
        return o("HmacSHA512", omVar);
    }

    private static int oo(String str) {
        int length = str.length();
        int iCharCount = 0;
        int i = 0;
        while (iCharCount < length) {
            if (i == 64) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }

    private int o0(byte[] bArr) {
        return o(bArr, 0);
    }

    private int on(om omVar) {
        return m(omVar.n0(), mm());
    }

    public byte m(int i) {
        return this.n[i];
    }

    private boolean m(byte[] bArr) {
        return o(0, bArr, 0, bArr.length);
    }

    private int m(om omVar, int i) {
        return m(omVar.n0(), i);
    }

    private static om o(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return new om(bArr);
        }
        throw new IllegalArgumentException("data == null");
    }

    private int m0(om omVar) {
        int iMm = mm();
        int iMm2 = omVar.mm();
        int iMin = Math.min(iMm, iMm2);
        for (int i = 0; i < iMin; i++) {
            int iM = m(i) & UByte.MAX_VALUE;
            int iM2 = omVar.m(i) & UByte.MAX_VALUE;
            if (iM != iM2) {
                return iM < iM2 ? -1 : 1;
            }
        }
        if (iMm == iMm2) {
            return 0;
        }
        return iMm < iMm2 ? -1 : 1;
    }

    public int m(byte[] bArr, int i) {
        for (int iMin = Math.min(i, this.n.length - bArr.length); iMin >= 0; iMin--) {
            if (omo.o(this.n, iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public final boolean n(om omVar) {
        return o(0, omVar, 0, omVar.mm());
    }

    private boolean n(byte[] bArr) {
        return o(mm() - bArr.length, bArr, 0, bArr.length);
    }

    public static om o(String str) {
        if (str != null) {
            om omVar = new om(str.getBytes(omo.o));
            omVar.oo = str;
            return omVar;
        }
        throw new IllegalArgumentException("s == null");
    }

    public static om o(String str, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        if (charset != null) {
            return new om(str.getBytes(charset));
        }
        throw new IllegalArgumentException("charset == null");
    }

    public String o() {
        String str = this.oo;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.n, omo.o);
        this.oo = str2;
        return str2;
    }

    public String o(Charset charset) {
        if (charset != null) {
            return new String(this.n, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    public om o(om omVar) {
        return o("HmacSHA1", omVar);
    }

    private om o(String str, om omVar) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(omVar.mn(), str));
            return o(mac.doFinal(this.n));
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    private static int o(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            throw new IllegalArgumentException("Unexpected hex digit: ".concat(String.valueOf(c)));
        }
        return c - '7';
    }

    private static om o(InputStream inputStream, int i) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (i >= 0) {
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = inputStream.read(bArr, i2, i - i2);
                if (i3 == -1) {
                    throw new EOFException();
                }
                i2 += i3;
            }
            return new om(bArr);
        }
        throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(i)));
    }

    public om o(int i) {
        return o(i, this.n.length);
    }

    public om o(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.n;
            if (i2 > bArr.length) {
                throw new IllegalArgumentException("endIndex > length(" + this.n.length + ")");
            }
            int i3 = i2 - i;
            if (i3 >= 0) {
                if (i == 0 && i2 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, i3);
                return new om(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public void o(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            outputStream.write(this.n);
            return;
        }
        throw new IllegalArgumentException("out == null");
    }

    public void o(n nVar) {
        byte[] bArr = this.n;
        nVar.n(bArr, 0, bArr.length);
    }

    public boolean o(int i, om omVar, int i2, int i3) {
        return omVar.o(0, this.n, i, i3);
    }

    public boolean o(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.n;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && omo.o(bArr2, i, bArr, i2, i3);
    }

    private int o(om omVar, int i) {
        return o(omVar.n0(), i);
    }

    public int o(byte[] bArr, int i) {
        int length = this.n.length - bArr.length;
        for (int iMax = Math.max(i, 0); iMax <= length; iMax++) {
            if (omo.o(this.n, iMax, bArr, 0, bArr.length)) {
                return iMax;
            }
        }
        return -1;
    }

    private void o(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException, SecurityException, IllegalArgumentException {
        int i = objectInputStream.readInt();
        if (i >= 0) {
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = objectInputStream.read(bArr, i2, i - i2);
                if (i3 == -1) {
                    throw new EOFException();
                }
                i2 += i3;
            }
            om omVar = new om(bArr);
            try {
                Field declaredField = om.class.getDeclaredField("n");
                declaredField.setAccessible(true);
                declaredField.set(this, omVar.n);
                return;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (NoSuchFieldException unused2) {
                throw new AssertionError();
            }
        }
        throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(i)));
    }

    private void o(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.n.length);
        objectOutputStream.write(this.n);
    }
}
