package p224o0oOOo0oOO;

import com.facebook.common.memory.PooledByteBuffer;
import java.io.InputStream;
import kotlin.UByte;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;

/* renamed from: o0oOOǃo0oOO࣒ǃ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0O0oO0O0o extends InputStream {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f17507O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f17508O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final PooledByteBuffer f17509oOOoooOOoo;

    public O0O0oO0O0o(PooledByteBuffer pooledByteBuffer) {
        AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(!pooledByteBuffer.isClosed()));
        this.f17509oOOoooOOoo = (PooledByteBuffer) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(pooledByteBuffer);
        this.f17507O000oO000o = 0;
        this.f17508O00ooO00oo = 0;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f17509oOOoooOOoo.size() - this.f17507O000oO000o;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f17508O00ooO00oo = this.f17507O000oO000o;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (available() <= 0) {
            return -1;
        }
        PooledByteBuffer pooledByteBuffer = this.f17509oOOoooOOoo;
        int i = this.f17507O000oO000o;
        this.f17507O000oO000o = i + 1;
        return pooledByteBuffer.m7187OoO0oOoO0o(i) & UByte.MAX_VALUE;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.f17507O000oO000o = this.f17508O00ooO00oo;
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(j >= 0));
        int iMin = Math.min((int) j, available());
        this.f17507O000oO000o += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            int iAvailable = available();
            if (iAvailable <= 0) {
                return -1;
            }
            if (i2 <= 0) {
                return 0;
            }
            int iMin = Math.min(iAvailable, i2);
            this.f17509oOOoooOOoo.m7186OOo0OOo0(this.f17507O000oO000o, bArr, i, iMin);
            this.f17507O000oO000o += iMin;
            return iMin;
        }
        throw new ArrayIndexOutOfBoundsException("length=" + bArr.length + "; regionStart=" + i + "; regionLength=" + i2);
    }
}
