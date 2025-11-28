package p224o0oOOo0oOO;

import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p222o0oO0o0oO0.oOooOoOooO;
import p229o0oo0o0oo0.O0O0oO0O0o;

/* renamed from: o0oOOǃo0oOO࣒ǃ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public class O000oO000o extends InputStream {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final byte[] f17501O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final O0O0oO0O0o f17502O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f17503O0O0oO0O0o = 0;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f17504O0OOoO0OOo = 0;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f17505O0Oo0O0Oo0 = false;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InputStream f17506oOOoooOOoo;

    public O000oO000o(InputStream inputStream, byte[] bArr, O0O0oO0O0o o0O0oO0O0o) {
        this.f17506oOOoooOOoo = (InputStream) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(inputStream);
        this.f17501O000oO000o = (byte[]) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(bArr);
        this.f17502O00ooO00oo = (O0O0oO0O0o) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(o0O0oO0O0o);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(this.f17504O0OOoO0OOo <= this.f17503O0O0oO0O0o);
        m17288oOOoooOOoo();
        return (this.f17503O0O0oO0O0o - this.f17504O0OOoO0OOo) + this.f17506oOOoooOOoo.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f17505O0Oo0O0Oo0) {
            return;
        }
        this.f17505O0Oo0O0Oo0 = true;
        this.f17502O00ooO00oo.release(this.f17501O000oO000o);
        super.close();
    }

    public void finalize() throws Throwable {
        if (!this.f17505O0Oo0O0Oo0) {
            oOooOoOooO.m17229O00ooO00oo("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m17288oOOoooOOoo() throws IOException {
        if (this.f17505O0Oo0O0Oo0) {
            throw new IOException("stream already closed");
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final boolean m17289oOooooOooo() throws IOException {
        if (this.f17504O0OOoO0OOo < this.f17503O0O0oO0O0o) {
            return true;
        }
        int i = this.f17506oOOoooOOoo.read(this.f17501O000oO000o);
        if (i <= 0) {
            return false;
        }
        this.f17503O0O0oO0O0o = i;
        this.f17504O0OOoO0OOo = 0;
        return true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(this.f17504O0OOoO0OOo <= this.f17503O0O0oO0O0o);
        m17288oOOoooOOoo();
        if (!m17289oOooooOooo()) {
            return -1;
        }
        byte[] bArr = this.f17501O000oO000o;
        int i = this.f17504O0OOoO0OOo;
        this.f17504O0OOoO0OOo = i + 1;
        return bArr[i] & UByte.MAX_VALUE;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(this.f17504O0OOoO0OOo <= this.f17503O0O0oO0O0o);
        m17288oOOoooOOoo();
        int i = this.f17503O0O0oO0O0o;
        int i2 = this.f17504O0OOoO0OOo;
        long j2 = i - i2;
        if (j2 >= j) {
            this.f17504O0OOoO0OOo = (int) (i2 + j);
            return j;
        }
        this.f17504O0OOoO0OOo = i;
        return j2 + this.f17506oOOoooOOoo.skip(j - j2);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(this.f17504O0OOoO0OOo <= this.f17503O0O0oO0O0o);
        m17288oOOoooOOoo();
        if (!m17289oOooooOooo()) {
            return -1;
        }
        int iMin = Math.min(this.f17503O0O0oO0O0o - this.f17504O0OOoO0OOo, i2);
        System.arraycopy(this.f17501O000oO000o, this.f17504O0OOoO0OOo, bArr, i, iMin);
        this.f17504O0OOoO0OOo += iMin;
        return iMin;
    }
}
