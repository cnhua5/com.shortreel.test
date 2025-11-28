package p180o00OOo00OO;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* renamed from: o00OOƧo00OOਹƧ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public final class oOoOoOoO extends InputStream {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final Queue f16206O00ooO00oo = O0o00O0o00.m16107O00ooO00oo(0);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public IOException f16207O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public InputStream f16208oOOoooOOoo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOoOoOoO m16133oOOoooOOoo(InputStream inputStream) {
        oOoOoOoO oooooooo;
        Queue queue = f16206O00ooO00oo;
        synchronized (queue) {
            oooooooo = (oOoOoOoO) queue.poll();
        }
        if (oooooooo == null) {
            oooooooo = new oOoOoOoO();
        }
        oooooooo.m16134O0Oo0O0Oo0(inputStream);
        return oooooooo;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m16134O0Oo0O0Oo0(InputStream inputStream) {
        this.f16208oOOoooOOoo = inputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f16208oOOoooOOoo.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f16208oOOoooOOoo.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f16208oOOoooOOoo.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f16208oOOoooOOoo.markSupported();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public IOException m16135oOooooOooo() {
        return this.f16207O000oO000o;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f16208oOOoooOOoo.read();
        } catch (IOException e) {
            this.f16207O000oO000o = e;
            throw e;
        }
    }

    public void release() {
        this.f16207O000oO000o = null;
        this.f16208oOOoooOOoo = null;
        Queue queue = f16206O00ooO00oo;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f16208oOOoooOOoo.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            return this.f16208oOOoooOOoo.skip(j);
        } catch (IOException e) {
            this.f16207O000oO000o = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f16208oOOoooOOoo.read(bArr);
        } catch (IOException e) {
            this.f16207O000oO000o = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.f16208oOOoooOOoo.read(bArr, i, i2);
        } catch (IOException e) {
            this.f16207O000oO000o = e;
            throw e;
        }
    }
}
