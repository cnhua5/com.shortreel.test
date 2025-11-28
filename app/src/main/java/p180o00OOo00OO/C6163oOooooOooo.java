package p180o00OOo00OO;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: o00OOƧo00OOਹƧ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6163oOooooOooo extends FilterInputStream {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f16215O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f16216oOOoooOOoo;

    public C6163oOooooOooo(InputStream inputStream, long j) {
        super(inputStream);
        this.f16216oOOoooOOoo = j;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static InputStream m16143oOOoooOOoo(InputStream inputStream, long j) {
        return new C6163oOooooOooo(inputStream, j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f16216oOOoooOOoo - this.f16215O000oO000o, ((FilterInputStream) this).in.available());
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int m16144oOooooOooo(int i) throws IOException {
        if (i >= 0) {
            this.f16215O000oO000o += i;
            return i;
        }
        if (this.f16216oOOoooOOoo - this.f16215O000oO000o <= 0) {
            return i;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f16216oOOoooOOoo + ", but read: " + this.f16215O000oO000o);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int i;
        i = super.read();
        m16144oOooooOooo(i >= 0 ? 1 : -1);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        return m16144oOooooOooo(super.read(bArr, i, i2));
    }
}
