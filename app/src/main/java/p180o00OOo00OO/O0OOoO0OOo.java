package p180o00OOo00OO;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: o00OOƧo00OOਹƧ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0OOoO0OOo extends FilterInputStream {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f16195oOOoooOOoo;

    public O0OOoO0OOo(InputStream inputStream) {
        super(inputStream);
        this.f16195oOOoooOOoo = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i = this.f16195oOOoooOOoo;
        return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        super.mark(i);
        this.f16195oOOoooOOoo = i;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m16097oOOoooOOoo(long j) {
        int i = this.f16195oOOoooOOoo;
        if (i == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.f16195oOOoooOOoo = (int) (i - j);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long m16098oOooooOooo(long j) {
        int i = this.f16195oOOoooOOoo;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (m16098oOooooOooo(1L) == -1) {
            return -1;
        }
        int i = super.read();
        m16097oOOoooOOoo(1L);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f16195oOOoooOOoo = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long jM16098oOooooOooo = m16098oOooooOooo(j);
        if (jM16098oOooooOooo == -1) {
            return 0L;
        }
        long jSkip = super.skip(jM16098oOooooOooo);
        m16097oOOoooOOoo(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int iM16098oOooooOooo = (int) m16098oOooooOooo(i2);
        if (iM16098oOooooOooo == -1) {
            return -1;
        }
        int i3 = super.read(bArr, i, iM16098oOooooOooo);
        m16097oOOoooOOoo(i3);
        return i3;
    }
}
