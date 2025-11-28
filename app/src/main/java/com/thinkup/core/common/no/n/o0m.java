package com.thinkup.core.common.no.n;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.UByte;
import kotlin.text.Typography;

/* loaded from: classes7.dex */
final class o0m implements oo {
    public final oon m;
    boolean n;
    public final n o = new n();

    public o0m(oon oonVar) {
        if (oonVar == null) {
            throw new NullPointerException("source == null");
        }
        this.m = oonVar;
    }

    @Override // com.thinkup.core.common.no.n.oon
    public final long a_(n nVar, long j) {
        if (nVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.n) {
            throw new IllegalStateException("closed");
        }
        n nVar2 = this.o;
        if (nVar2.n == 0 && this.m.a_(nVar2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.o.a_(nVar, Math.min(j, this.o.n));
    }

    @Override // com.thinkup.core.common.no.n.oon, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.n) {
            return;
        }
        this.n = true;
        this.m.close();
        this.o.omm();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.n;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final boolean m(long j) {
        n nVar;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.n) {
            throw new IllegalStateException("closed");
        }
        do {
            nVar = this.o;
            if (nVar.n >= j) {
                return true;
            }
        } while (this.m.a_(nVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return false;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final byte[] m0(long j) throws EOFException {
        o(j);
        return this.o.m0(j);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final byte mn() throws EOFException {
        o(1L);
        return this.o.mn();
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final void mo(long j) throws EOFException {
        if (this.n) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            n nVar = this.o;
            if (nVar.n == 0 && this.m.a_(nVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.o.n);
            this.o.mo(jMin);
            j -= jMin;
        }
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final n n() {
        return this.o;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final short n0() throws EOFException {
        o(2L);
        return this.o.n0();
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long nm() throws EOFException {
        o(8L);
        return this.o.nm();
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final short nn() throws EOFException {
        o(2L);
        return omo.o(this.o.n0());
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final int no() throws EOFException {
        o(4L);
        return this.o.no();
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final void o(long j) throws EOFException {
        if (!m(j)) {
            throw new EOFException();
        }
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final n o0() {
        return this.o;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final int o00() throws EOFException {
        o(4L);
        return omo.o(this.o.no());
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0027, code lost:
    
        if (r0 == 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x003d, code lost:
    
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9] or '-' character but was %#x", java.lang.Byte.valueOf(r2)));
     */
    @Override // com.thinkup.core.common.no.n.oo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long o0m() throws java.io.EOFException {
        /*
            r5 = this;
            r0 = 1
            r5.o(r0)
            r0 = 0
        L6:
            int r1 = r0 + 1
            long r2 = (long) r1
            boolean r2 = r5.m(r2)
            if (r2 == 0) goto L3e
            com.thinkup.core.common.no.n.n r2 = r5.o
            long r3 = (long) r0
            byte r2 = r2.n(r3)
            r3 = 48
            if (r2 < r3) goto L1e
            r3 = 57
            if (r2 <= r3) goto L25
        L1e:
            if (r0 != 0) goto L27
            r3 = 45
            if (r2 == r3) goto L25
            goto L27
        L25:
            r0 = r1
            goto L6
        L27:
            if (r0 == 0) goto L2a
            goto L3e
        L2a:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.Byte r1 = java.lang.Byte.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "Expected leading [0-9] or '-' character but was %#x"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.<init>(r1)
            throw r0
        L3e:
            com.thinkup.core.common.no.n.n r0 = r5.o
            long r0 = r0.o0m()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.n.o0m.o0m():long");
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long o0n() throws EOFException {
        byte bN;
        o(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!m(i2)) {
                break;
            }
            bN = this.o.n(i);
            if ((bN < 48 || bN > 57) && ((bN < 97 || bN > 102) && (bN < 65 || bN > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bN)));
        }
        return this.o.o0n();
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long o0o() throws EOFException {
        o(8L);
        return omo.o(this.o.nm());
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final String om(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: ".concat(String.valueOf(j)));
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jO = o((byte) 10, 0L, j2);
        if (jO != -1) {
            return this.o.on(jO);
        }
        if (j2 < Long.MAX_VALUE && m(j2) && this.o.n(j2 - 1) == 13 && m(j2 + 1) && this.o.n(j2) == 10) {
            return this.o.on(j2);
        }
        n nVar = new n();
        n nVar2 = this.o;
        nVar2.o(nVar, 0L, Math.min(32L, nVar2.n));
        throw new EOFException("\\n not found: limit=" + Math.min(this.o.n, j) + " content=" + nVar.oo0().on() + Typography.ellipsis);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final int om0() throws EOFException {
        int i;
        int i2;
        int i3;
        o(1L);
        byte bN = this.o.n(0L);
        if ((bN & 224) == 192) {
            o(2L);
        } else if ((bN & 240) == 224) {
            o(3L);
        } else if ((bN & 248) == 240) {
            o(4L);
        }
        n nVar = this.o;
        if (nVar.n == 0) {
            throw new EOFException();
        }
        byte bN2 = nVar.n(0L);
        if ((bN2 & 128) == 0) {
            i = bN2 & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bN2 & 224) == 192) {
            i = bN2 & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bN2 & 240) == 224) {
            i = bN2 & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bN2 & 248) != 240) {
                nVar.mo(1L);
                return 65533;
            }
            i = bN2 & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (nVar.n < j) {
            throw new EOFException("size < " + i2 + ": " + nVar.n + " (to read code point prefixed 0x" + Integer.toHexString(bN2) + ")");
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bN3 = nVar.n(j2);
            if ((bN3 & 192) != 128) {
                nVar.mo(j2);
                return 65533;
            }
            i = (i << 6) | (bN3 & 63);
        }
        nVar.mo(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((i < 55296 || i > 57343) && i >= i3) {
            return i;
        }
        return 65533;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final byte[] omo() {
        this.o.o(this.m);
        return this.o.omo();
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final boolean on() {
        if (this.n) {
            throw new IllegalStateException("closed");
        }
        return this.o.on() && this.m.a_(this.o, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final String oo(long j) throws EOFException {
        o(j);
        return this.o.oo(j);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final om oo0() {
        this.o.o(this.m);
        return this.o.oo0();
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final String oom() {
        long jO = o((byte) 10);
        if (jO != -1) {
            return this.o.on(jO);
        }
        long j = this.o.n;
        if (j != 0) {
            return oo(j);
        }
        return null;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final String oon() {
        return om(Long.MAX_VALUE);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final String ooo() {
        this.o.o(this.m);
        return this.o.ooo();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        n nVar = this.o;
        if (nVar.n == 0 && this.m.a_(nVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.o.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.m + ")";
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long n(om omVar) {
        return m(omVar, 0L);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final int o(nn nnVar) throws EOFException {
        if (this.n) {
            throw new IllegalStateException("closed");
        }
        do {
            int iO = this.o.o(nnVar, true);
            if (iO == -1) {
                return -1;
            }
            if (iO != -2) {
                this.o.mo(nnVar.o[iO].mm());
                return iO;
            }
        } while (this.m.a_(this.o, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return -1;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final om o0(long j) throws EOFException {
        o(j);
        return this.o.o0(j);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final oo m0() {
        return nm.o(new o00(this));
    }

    /* renamed from: com.thinkup.core.common.no.n.o0m$1 */
    public class AnonymousClass1 extends InputStream {
        public AnonymousClass1() {
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            o0m o0mVar = o0m.this;
            if (o0mVar.n) {
                throw new IOException("closed");
            }
            return (int) Math.min(o0mVar.o.n, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            o0m.this.close();
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            o0m o0mVar = o0m.this;
            if (o0mVar.n) {
                throw new IOException("closed");
            }
            n nVar = o0mVar.o;
            if (nVar.n == 0 && o0mVar.m.a_(nVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1;
            }
            return o0m.this.o.mn() & UByte.MAX_VALUE;
        }

        public final String toString() {
            return o0m.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) throws IOException {
            if (!o0m.this.n) {
                omo.o(bArr.length, i, i2);
                o0m o0mVar = o0m.this;
                n nVar = o0mVar.o;
                if (nVar.n == 0 && o0mVar.m.a_(nVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
                return o0m.this.o.o(bArr, i, i2);
            }
            throw new IOException("closed");
        }
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final void m(byte[] bArr) throws EOFException {
        try {
            o(bArr.length);
            this.o.m(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                n nVar = this.o;
                long j = nVar.n;
                if (j > 0) {
                    int iO = nVar.o(bArr, i, (int) j);
                    if (iO == -1) {
                        throw new AssertionError();
                    }
                    i += iO;
                } else {
                    throw e;
                }
            }
        }
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final int o(byte[] bArr) {
        return o(bArr, 0, bArr.length);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final InputStream mo() {
        return new InputStream() { // from class: com.thinkup.core.common.no.n.o0m.1
            public AnonymousClass1() {
            }

            @Override // java.io.InputStream
            public final int available() throws IOException {
                o0m o0mVar = o0m.this;
                if (o0mVar.n) {
                    throw new IOException("closed");
                }
                return (int) Math.min(o0mVar.o.n, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                o0m.this.close();
            }

            @Override // java.io.InputStream
            public final int read() throws IOException {
                o0m o0mVar = o0m.this;
                if (o0mVar.n) {
                    throw new IOException("closed");
                }
                n nVar = o0mVar.o;
                if (nVar.n == 0 && o0mVar.m.a_(nVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
                return o0m.this.o.mn() & UByte.MAX_VALUE;
            }

            public final String toString() {
                return o0m.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) throws IOException {
                if (!o0m.this.n) {
                    omo.o(bArr.length, i, i2);
                    o0m o0mVar = o0m.this;
                    n nVar = o0mVar.o;
                    if (nVar.n == 0 && o0mVar.m.a_(nVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return -1;
                    }
                    return o0m.this.o.o(bArr, i, i2);
                }
                throw new IOException("closed");
            }
        };
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final int o(byte[] bArr, int i, int i2) {
        long j = i2;
        omo.o(bArr.length, i, j);
        n nVar = this.o;
        if (nVar.n == 0 && this.m.a_(nVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.o.o(bArr, i, (int) Math.min(j, this.o.n));
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final void m(n nVar, long j) throws EOFException {
        try {
            o(j);
            this.o.m(nVar, j);
        } catch (EOFException e) {
            nVar.o((oon) this.o);
            throw e;
        }
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long o(oom oomVar) {
        if (oomVar != null) {
            long j = 0;
            while (this.m.a_(this.o, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                long jMm = this.o.mm();
                if (jMm > 0) {
                    j += jMm;
                    oomVar.o(this.o, jMm);
                }
            }
            n nVar = this.o;
            long j2 = nVar.n;
            if (j2 <= 0) {
                return j;
            }
            long j3 = j + j2;
            oomVar.o(nVar, j2);
            return j3;
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long m(om omVar) {
        return o(omVar, 0L);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long m(om omVar, long j) {
        if (this.n) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jM = this.o.m(omVar, j);
            if (jM != -1) {
                return jM;
            }
            n nVar = this.o;
            long j2 = nVar.n;
            if (this.m.a_(nVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j = Math.max(j, j2);
        }
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final String o(Charset charset) {
        if (charset != null) {
            this.o.o(this.m);
            return this.o.o(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final String o(long j, Charset charset) throws EOFException {
        o(j);
        if (charset != null) {
            return this.o.o(j, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long o(byte b) {
        return o(b, 0L, Long.MAX_VALUE);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long o(byte b, long j) {
        return o(b, j, Long.MAX_VALUE);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long o(byte b, long j, long j2) {
        if (this.n) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        long jMax = j;
        while (jMax < j2) {
            byte b2 = b;
            long j3 = j2;
            long jO = this.o.o(b2, jMax, j3);
            if (jO != -1) {
                return jO;
            }
            n nVar = this.o;
            long j4 = nVar.n;
            if (j4 >= j3 || this.m.a_(nVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long o(om omVar, long j) {
        if (this.n) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jO = this.o.o(omVar, j);
            if (jO != -1) {
                return jO;
            }
            n nVar = this.o;
            long j2 = nVar.n;
            if (this.m.a_(nVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j = Math.max(j, (j2 - omVar.mm()) + 1);
        }
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final boolean o(long j, om omVar) {
        return o(j, omVar, omVar.mm());
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final boolean o(long j, om omVar, int i) {
        if (!this.n) {
            if (j < 0 || i < 0 || omVar.mm() < i) {
                return false;
            }
            for (int i2 = 0; i2 < i; i2++) {
                long j2 = i2 + j;
                if (!m(1 + j2) || this.o.n(j2) != omVar.m(i2)) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.thinkup.core.common.no.n.oon
    public final om0 o() {
        return this.m.o();
    }
}
