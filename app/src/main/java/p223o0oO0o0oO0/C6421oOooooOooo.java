package p223o0oO0o0oO0;

import java.io.OutputStream;

/* renamed from: o0oO0ʗo0oO0ȩʗ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6421oOooooOooo extends OutputStream {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long f17500oOOoooOOoo = 0;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long m17287oOooooOooo() {
        return this.f17500oOOoooOOoo;
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.f17500oOOoooOOoo++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f17500oOOoooOOoo += bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) <= bArr.length && i3 >= 0) {
            this.f17500oOOoooOOoo += i2;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
