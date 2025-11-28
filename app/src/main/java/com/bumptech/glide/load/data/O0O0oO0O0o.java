package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;

/* renamed from: com.bumptech.glide.load.data.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O0O0oO0O0o extends FilterInputStream {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final byte[] f8048O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final int f8049O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final int f8050O0OOoO0OOo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f8051O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final byte f8052oOOoooOOoo;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f8048O00ooO00oo = bArr;
        int length = bArr.length;
        f8049O0O0oO0O0o = length;
        f8050O0OOoO0OOo = length + 2;
    }

    public O0O0oO0O0o(InputStream inputStream, int i) {
        super(inputStream);
        if (i >= -1 && i <= 8) {
            this.f8052oOOoooOOoo = (byte) i;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int i;
        int i2 = this.f8051O000oO000o;
        int i3 = (i2 < 2 || i2 > (i = f8050O0OOoO0OOo)) ? super.read() : i2 == i ? this.f8052oOOoooOOoo : f8048O00ooO00oo[i2 - 2] & UByte.MAX_VALUE;
        if (i3 != -1) {
            this.f8051O000oO000o++;
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long jSkip = super.skip(j);
        if (jSkip > 0) {
            this.f8051O000oO000o = (int) (this.f8051O000oO000o + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4 = this.f8051O000oO000o;
        int i5 = f8050O0OOoO0OOo;
        if (i4 > i5) {
            i3 = super.read(bArr, i, i2);
        } else if (i4 == i5) {
            bArr[i] = this.f8052oOOoooOOoo;
            i3 = 1;
        } else if (i4 < 2) {
            i3 = super.read(bArr, i, 2 - i4);
        } else {
            int iMin = Math.min(i5 - i4, i2);
            System.arraycopy(f8048O00ooO00oo, this.f8051O000oO000o - 2, bArr, i, iMin);
            i3 = iMin;
        }
        if (i3 > 0) {
            this.f8051O000oO000o += i3;
        }
        return i3;
    }
}
