package p147Ooo0OOoo0O;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;

/* renamed from: Ooo0OƗOoo0OઘƗ.OoOO0ƏOoOO0ҞƏ, reason: invalid class name */
/* loaded from: classes3.dex */
public class OoOO0OoOO0 extends FilterInputStream {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f4309O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f4310O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f4311O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f4312O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final InterfaceC1233oOooooOooo f4313O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public volatile byte[] f4314oOOoooOOoo;

    /* renamed from: Ooo0OƗOoo0OઘƗ.OoOO0ƏOoOO0ҞƏ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        public oOooOoOooO(String str) {
            super(str);
        }
    }

    public OoOO0OoOO0(InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        this(inputStream, interfaceC1233oOooooOooo, 65536);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static IOException m3621O0Oo0O0Oo0() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f4314oOOoooOOoo == null || inputStream == null) {
            throw m3621O0Oo0O0Oo0();
        }
        return (this.f4309O000oO000o - this.f4312O0OOoO0OOo) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f4314oOOoooOOoo != null) {
            this.f4313O0Oo0O0Oo0.put(this.f4314oOOoooOOoo);
            this.f4314oOOoooOOoo = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f4310O00ooO00oo = Math.max(this.f4310O00ooO00oo, i);
        this.f4311O0O0oO0O0o = this.f4312O0OOoO0OOo;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public synchronized void m3622oOOoooOOoo() {
        this.f4310O00ooO00oo = this.f4314oOOoooOOoo.length;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int m3623oOooooOooo(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.f4311O0O0oO0O0o;
        if (i != -1) {
            int i2 = this.f4312O0OOoO0OOo - i;
            int i3 = this.f4310O00ooO00oo;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f4309O000oO000o == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f4313O0Oo0O0Oo0.mo2864oOoOoOoO(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f4314oOOoooOOoo = bArr2;
                    this.f4313O0Oo0O0Oo0.put(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.f4312O0OOoO0OOo - this.f4311O0O0oO0O0o;
                this.f4312O0OOoO0OOo = i4;
                this.f4311O0O0oO0O0o = 0;
                this.f4309O000oO000o = 0;
                int i5 = inputStream.read(bArr, i4, bArr.length - i4);
                int i6 = this.f4312O0OOoO0OOo;
                if (i5 > 0) {
                    i6 += i5;
                }
                this.f4309O000oO000o = i6;
                return i5;
            }
        }
        int i7 = inputStream.read(bArr);
        if (i7 > 0) {
            this.f4311O0O0oO0O0o = -1;
            this.f4312O0OOoO0OOo = 0;
            this.f4309O000oO000o = i7;
        }
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f4314oOOoooOOoo;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw m3621O0Oo0O0Oo0();
        }
        if (this.f4312O0OOoO0OOo >= this.f4309O000oO000o && m3623oOooooOooo(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f4314oOOoooOOoo && (bArr = this.f4314oOOoooOOoo) == null) {
            throw m3621O0Oo0O0Oo0();
        }
        int i = this.f4309O000oO000o;
        int i2 = this.f4312O0OOoO0OOo;
        if (i - i2 <= 0) {
            return -1;
        }
        this.f4312O0OOoO0OOo = i2 + 1;
        return bArr[i2] & UByte.MAX_VALUE;
    }

    public synchronized void release() {
        if (this.f4314oOOoooOOoo != null) {
            this.f4313O0Oo0O0Oo0.put(this.f4314oOOoooOOoo);
            this.f4314oOOoooOOoo = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f4314oOOoooOOoo == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.f4311O0O0oO0O0o;
        if (-1 == i) {
            throw new oOooOoOooO("Mark has been invalidated, pos: " + this.f4312O0OOoO0OOo + " markLimit: " + this.f4310O00ooO00oo);
        }
        this.f4312O0OOoO0OOo = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f4314oOOoooOOoo;
        if (bArr == null) {
            throw m3621O0Oo0O0Oo0();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw m3621O0Oo0O0Oo0();
        }
        int i = this.f4309O000oO000o;
        int i2 = this.f4312O0OOoO0OOo;
        if (i - i2 >= j) {
            this.f4312O0OOoO0OOo = (int) (i2 + j);
            return j;
        }
        long j2 = i - i2;
        this.f4312O0OOoO0OOo = i;
        if (this.f4311O0O0oO0O0o == -1 || j > this.f4310O00ooO00oo) {
            long jSkip = inputStream.skip(j - j2);
            if (jSkip > 0) {
                this.f4311O0O0oO0O0o = -1;
            }
            return j2 + jSkip;
        }
        if (m3623oOooooOooo(inputStream, bArr) == -1) {
            return j2;
        }
        int i3 = this.f4309O000oO000o;
        int i4 = this.f4312O0OOoO0OOo;
        if (i3 - i4 >= j - j2) {
            this.f4312O0OOoO0OOo = (int) ((i4 + j) - j2);
            return j;
        }
        long j3 = (j2 + i3) - i4;
        this.f4312O0OOoO0OOo = i3;
        return j3;
    }

    public OoOO0OoOO0(InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo, int i) {
        super(inputStream);
        this.f4311O0O0oO0O0o = -1;
        this.f4313O0Oo0O0Oo0 = interfaceC1233oOooooOooo;
        this.f4314oOOoooOOoo = (byte[]) interfaceC1233oOooooOooo.mo2864oOoOoOoO(i, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        byte[] bArr2 = this.f4314oOOoooOOoo;
        if (bArr2 == null) {
            throw m3621O0Oo0O0Oo0();
        }
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i5 = this.f4312O0OOoO0OOo;
            int i6 = this.f4309O000oO000o;
            if (i5 < i6) {
                int i7 = i6 - i5 >= i2 ? i2 : i6 - i5;
                System.arraycopy(bArr2, i5, bArr, i, i7);
                this.f4312O0OOoO0OOo += i7;
                if (i7 == i2 || inputStream.available() == 0) {
                    return i7;
                }
                i += i7;
                i3 = i2 - i7;
            } else {
                i3 = i2;
            }
            while (true) {
                if (this.f4311O0O0oO0O0o == -1 && i3 >= bArr2.length) {
                    i4 = inputStream.read(bArr, i, i3);
                    if (i4 == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                } else {
                    if (m3623oOooooOooo(inputStream, bArr2) == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                    if (bArr2 != this.f4314oOOoooOOoo && (bArr2 = this.f4314oOOoooOOoo) == null) {
                        throw m3621O0Oo0O0Oo0();
                    }
                    int i8 = this.f4309O000oO000o;
                    int i9 = this.f4312O0OOoO0OOo;
                    i4 = i8 - i9 >= i3 ? i3 : i8 - i9;
                    System.arraycopy(bArr2, i9, bArr, i, i4);
                    this.f4312O0OOoO0OOo += i4;
                }
                i3 -= i4;
                if (i3 == 0) {
                    return i2;
                }
                if (inputStream.available() == 0) {
                    return i2 - i3;
                }
                i += i4;
            }
        } else {
            throw m3621O0Oo0O0Oo0();
        }
    }
}
