package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.OutputStream;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;

/* renamed from: com.bumptech.glide.load.data.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public final class oOoOoOoO extends OutputStream {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public byte[] f8069O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public InterfaceC1233oOooooOooo f8070O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f8071O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final OutputStream f8072oOOoooOOoo;

    public oOoOoOoO(OutputStream outputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        this(outputStream, interfaceC1233oOooooOooo, 65536);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f8072oOOoooOOoo.close();
            release();
        } catch (Throwable th) {
            this.f8072oOOoooOOoo.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m6795oOooooOooo();
        this.f8072oOOoooOOoo.flush();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m6794oOOoooOOoo() throws IOException {
        if (this.f8071O0O0oO0O0o == this.f8069O000oO000o.length) {
            m6795oOooooOooo();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m6795oOooooOooo() throws IOException {
        int i = this.f8071O0O0oO0O0o;
        if (i > 0) {
            this.f8072oOOoooOOoo.write(this.f8069O000oO000o, 0, i);
            this.f8071O0O0oO0O0o = 0;
        }
    }

    public final void release() {
        byte[] bArr = this.f8069O000oO000o;
        if (bArr != null) {
            this.f8070O00ooO00oo.put(bArr);
            this.f8069O000oO000o = null;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.f8069O000oO000o;
        int i2 = this.f8071O0O0oO0O0o;
        this.f8071O0O0oO0O0o = i2 + 1;
        bArr[i2] = (byte) i;
        m6794oOOoooOOoo();
    }

    public oOoOoOoO(OutputStream outputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo, int i) {
        this.f8072oOOoooOOoo = outputStream;
        this.f8070O00ooO00oo = interfaceC1233oOooooOooo;
        this.f8069O000oO000o = (byte[]) interfaceC1233oOooooOooo.mo2864oOoOoOoO(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.f8071O0O0oO0O0o;
            if (i6 == 0 && i4 >= this.f8069O000oO000o.length) {
                this.f8072oOOoooOOoo.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.f8069O000oO000o.length - i6);
            System.arraycopy(bArr, i5, this.f8069O000oO000o, this.f8071O0O0oO0O0o, iMin);
            this.f8071O0O0oO0O0o += iMin;
            i3 += iMin;
            m6794oOOoooOOoo();
        } while (i3 < i2);
    }
}
