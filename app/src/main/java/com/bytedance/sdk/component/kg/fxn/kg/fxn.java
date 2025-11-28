package com.bytedance.sdk.component.kg.fxn.kg;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public final class fxn implements gff, kg, Cloneable, ByteChannel {
    private static final byte[] gff = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    rb fxn;
    long kg;

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fxn)) {
            return false;
        }
        fxn fxnVar = (fxn) obj;
        long j = this.kg;
        if (j != fxnVar.kg) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        rb rbVar = this.fxn;
        rb rbVar2 = fxnVar.fxn;
        int i = rbVar.kg;
        int i2 = rbVar2.kg;
        while (j2 < this.kg) {
            long jMin = Math.min(rbVar.gff - i, rbVar2.gff - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (rbVar.fxn[i] != rbVar2.fxn[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == rbVar.gff) {
                rbVar = rbVar.bh;
                i = rbVar.kg;
            }
            if (i2 == rbVar2.gff) {
                rbVar2 = rbVar2.bh;
                i2 = rbVar2.kg;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public boolean fxn() {
        return this.kg == 0;
    }

    public String gff() {
        try {
            return fxn(this.kg, jq.fxn);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public int hashCode() {
        rb rbVar = this.fxn;
        if (rbVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = rbVar.gff;
            for (int i3 = rbVar.kg; i3 < i2; i3++) {
                i = (i * 31) + rbVar.fxn[i3];
            }
            rbVar = rbVar.bh;
        } while (rbVar != this.fxn);
        return i;
    }

    /* renamed from: hm */
    public fxn clone() {
        fxn fxnVar = new fxn();
        if (this.kg == 0) {
            return fxnVar;
        }
        rb rbVarFxn = this.fxn.fxn();
        fxnVar.fxn = rbVarFxn;
        rbVarFxn.f20013sg = rbVarFxn;
        rbVarFxn.bh = rbVarFxn;
        rb rbVar = this.fxn;
        while (true) {
            rbVar = rbVar.bh;
            if (rbVar == this.fxn) {
                fxnVar.kg = this.kg;
                return fxnVar;
            }
            fxnVar.fxn.f20013sg.fxn(rbVar.fxn());
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public byte kg() {
        long j = this.kg;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        rb rbVar = this.fxn;
        int i = rbVar.kg;
        int i2 = rbVar.gff;
        int i3 = i + 1;
        byte b = rbVar.fxn[i];
        this.kg = j - 1;
        if (i3 != i2) {
            rbVar.kg = i3;
            return b;
        }
        this.fxn = rbVar.kg();
        bh.fxn(rbVar);
        return b;
    }

    public final hm rb() {
        long j = this.kg;
        if (j <= 2147483647L) {
            return hm((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.kg);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        rb rbVar = this.fxn;
        if (rbVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), rbVar.gff - rbVar.kg);
        byteBuffer.put(rbVar.fxn, rbVar.kg, iMin);
        int i = rbVar.kg + iMin;
        rbVar.kg = i;
        this.kg -= iMin;
        if (i == rbVar.gff) {
            this.fxn = rbVar.kg();
            bh.fxn(rbVar);
        }
        return iMin;
    }

    public String toString() {
        return rb().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            rb rbVarGff = gff(1);
            int iMin = Math.min(i, 8192 - rbVarGff.gff);
            byteBuffer.get(rbVarGff.fxn, rbVarGff.gff, iMin);
            i -= iMin;
            rbVarGff.gff += iMin;
        }
        this.kg += iRemaining;
        return iRemaining;
    }

    public String fxn(long j, Charset charset) throws EOFException {
        jq.fxn(this.kg, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        rb rbVar = this.fxn;
        int i = rbVar.kg;
        if (i + j > rbVar.gff) {
            return new String(fxn(j), charset);
        }
        String str = new String(rbVar.fxn, i, (int) j, charset);
        int i2 = (int) (rbVar.kg + j);
        rbVar.kg = i2;
        this.kg -= j;
        if (i2 == rbVar.gff) {
            this.fxn = rbVar.kg();
            bh.fxn(rbVar);
        }
        return str;
    }

    public rb gff(int i) {
        if (i > 0 && i <= 8192) {
            rb rbVar = this.fxn;
            if (rbVar == null) {
                rb rbVarFxn = bh.fxn();
                this.fxn = rbVarFxn;
                rbVarFxn.f20013sg = rbVarFxn;
                rbVarFxn.bh = rbVarFxn;
                return rbVarFxn;
            }
            rb rbVar2 = rbVar.f20013sg;
            return (rbVar2.gff + i > 8192 || !rbVar2.rb) ? rbVar2.fxn(bh.fxn()) : rbVar2;
        }
        throw new IllegalArgumentException();
    }

    public final hm hm(int i) {
        if (i == 0) {
            return hm.gff;
        }
        return new sg(this, i);
    }

    public fxn kg(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            jq.fxn(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                rb rbVarGff = gff(1);
                int iMin = Math.min(i3 - i, 8192 - rbVarGff.gff);
                System.arraycopy(bArr, i, rbVarGff.fxn, rbVarGff.gff, iMin);
                i += iMin;
                rbVarGff.gff += iMin;
            }
            this.kg += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public byte[] fxn(long j) throws EOFException {
        jq.fxn(this.kg, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            fxn(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
    }

    public void fxn(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iFxn = fxn(bArr, i, bArr.length - i);
            if (iFxn == -1) {
                throw new EOFException();
            }
            i += iFxn;
        }
    }

    public fxn kg(int i) {
        rb rbVarGff = gff(1);
        byte[] bArr = rbVarGff.fxn;
        int i2 = rbVarGff.gff;
        rbVarGff.gff = i2 + 1;
        bArr[i2] = (byte) i;
        this.kg++;
        return this;
    }

    public int fxn(byte[] bArr, int i, int i2) {
        jq.fxn(bArr.length, i, i2);
        rb rbVar = this.fxn;
        if (rbVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, rbVar.gff - rbVar.kg);
        System.arraycopy(rbVar.fxn, rbVar.kg, bArr, i, iMin);
        int i3 = rbVar.kg + iMin;
        rbVar.kg = i3;
        this.kg -= iMin;
        if (i3 == rbVar.gff) {
            this.fxn = rbVar.kg();
            bh.fxn(rbVar);
        }
        return iMin;
    }

    public fxn kg(long j) {
        if (j == 0) {
            return kg(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        rb rbVarGff = gff(iNumberOfTrailingZeros);
        byte[] bArr = rbVarGff.fxn;
        int i = rbVarGff.gff;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = gff[(int) (15 & j)];
            j >>>= 4;
        }
        rbVarGff.gff += iNumberOfTrailingZeros;
        this.kg += iNumberOfTrailingZeros;
        return this;
    }

    public fxn fxn(String str) {
        return fxn(str, 0, str.length());
    }

    public fxn fxn(String str, int i, int i2) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            while (i < i2) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 < 128) {
                    rb rbVarGff = gff(1);
                    byte[] bArr = rbVarGff.fxn;
                    int i3 = rbVarGff.gff - i;
                    int iMin = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt2;
                    while (true) {
                        i = i4;
                        if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                            break;
                        }
                        i4 = i + 1;
                        bArr[i + i3] = (byte) cCharAt;
                    }
                    int i5 = rbVarGff.gff;
                    int i6 = (i3 + i) - i5;
                    rbVarGff.gff = i5 + i6;
                    this.kg += i6;
                } else {
                    if (cCharAt2 < 2048) {
                        kg((cCharAt2 >> 6) | 192);
                        kg((cCharAt2 & '?') | 128);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i7 = i + 1;
                        char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (cCharAt2 <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                            kg((i8 >> 18) | 240);
                            kg(((i8 >> 12) & 63) | 128);
                            kg(((i8 >> 6) & 63) | 128);
                            kg((i8 & 63) | 128);
                            i += 2;
                        } else {
                            kg(63);
                            i = i7;
                        }
                    } else {
                        kg((cCharAt2 >> '\f') | 224);
                        kg(((cCharAt2 >> 6) & 63) | 128);
                        kg((cCharAt2 & '?') | 128);
                    }
                    i++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    public fxn fxn(int i) {
        if (i < 128) {
            kg(i);
            return this;
        }
        if (i < 2048) {
            kg((i >> 6) | 192);
            kg((i & 63) | 128);
            return this;
        }
        if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                kg(63);
                return this;
            }
            kg((i >> 12) | 224);
            kg(((i >> 6) & 63) | 128);
            kg((i & 63) | 128);
            return this;
        }
        if (i <= 1114111) {
            kg((i >> 18) | 240);
            kg(((i >> 12) & 63) | 128);
            kg(((i >> 6) & 63) | 128);
            kg((i & 63) | 128);
            return this;
        }
        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
    }

    public fxn fxn(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            if (charset != null) {
                if (charset.equals(jq.fxn)) {
                    return fxn(str, i, i2);
                }
                byte[] bytes = str.substring(i, i2).getBytes(charset);
                return kg(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException("charset == null");
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }
}
