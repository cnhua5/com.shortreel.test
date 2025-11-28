package com.thinkup.core.common.no.n;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.UByte;
import kotlin.text.Typography;

/* loaded from: classes7.dex */
public final class n implements o0, oo, Cloneable, ByteChannel {
    static final int o = 65533;
    private static final byte[] o0 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    o0n m;
    long n;

    /* renamed from: com.thinkup.core.common.no.n.n$1 */
    public class AnonymousClass1 extends OutputStream {
        public AnonymousClass1() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() {
        }

        public final String toString() {
            return n.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public final void write(int i) {
            n.this.n0((int) ((byte) i));
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) {
            n.this.n(bArr, i, i2);
        }
    }

    /* renamed from: com.thinkup.core.common.no.n.n$2 */
    public class AnonymousClass2 extends InputStream {
        public AnonymousClass2() {
        }

        @Override // java.io.InputStream
        public final int available() {
            return (int) Math.min(n.this.n, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // java.io.InputStream
        public final int read() {
            n nVar = n.this;
            if (nVar.n > 0) {
                return nVar.mn() & UByte.MAX_VALUE;
            }
            return -1;
        }

        public final String toString() {
            return n.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) {
            return n.this.o(bArr, i, i2);
        }
    }

    private om m00() {
        return n("SHA-256");
    }

    private n m0m() {
        n nVar = new n();
        if (this.n == 0) {
            return nVar;
        }
        o0n o0nVarO = this.m.o();
        nVar.m = o0nVarO;
        o0nVarO.mo = o0nVarO;
        o0nVarO.m0 = o0nVarO;
        o0n o0nVar = this.m;
        while (true) {
            o0nVar = o0nVar.m0;
            if (o0nVar == this.m) {
                nVar.n = this.n;
                return nVar;
            }
            nVar.m.mo.o(o0nVar.o());
        }
    }

    private om m0n() {
        long j = this.n;
        if (j <= 2147483647L) {
            int i = (int) j;
            return i == 0 ? om.m : new ooo(this, i);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.n);
    }

    private om m0o() {
        return n("SHA-512");
    }

    private o mo0() {
        o oVar = new o();
        if (oVar.o != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        oVar.o = this;
        oVar.m = false;
        return oVar;
    }

    private o moo() {
        return o(new o());
    }

    private n on0() {
        return this;
    }

    private om onm() {
        return n("MD5");
    }

    private om onn() {
        return n(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
    }

    private List<Integer> ono() {
        if (this.m == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        o0n o0nVar = this.m;
        arrayList.add(Integer.valueOf(o0nVar.oo - o0nVar.o0));
        o0n o0nVar2 = this.m;
        while (true) {
            o0nVar2 = o0nVar2.m0;
            if (o0nVar2 == this.m) {
                return arrayList;
            }
            arrayList.add(Integer.valueOf(o0nVar2.oo - o0nVar2.o0));
        }
    }

    @Override // com.thinkup.core.common.no.n.oon
    public final long a_(n nVar, long j) {
        if (nVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        long j2 = this.n;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        nVar.o(this, j);
        return j;
    }

    public final /* synthetic */ Object clone() {
        n nVar = new n();
        if (this.n == 0) {
            return nVar;
        }
        o0n o0nVarO = this.m.o();
        nVar.m = o0nVarO;
        o0nVarO.mo = o0nVarO;
        o0nVarO.m0 = o0nVarO;
        o0n o0nVar = this.m;
        while (true) {
            o0nVar = o0nVar.m0;
            if (o0nVar == this.m) {
                nVar.n = this.n;
                return nVar;
            }
            nVar.m.mo.o(o0nVar.o());
        }
    }

    @Override // com.thinkup.core.common.no.n.oom, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        long j = this.n;
        if (j != nVar.n) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        o0n o0nVar = this.m;
        o0n o0nVar2 = nVar.m;
        int i = o0nVar.o0;
        int i2 = o0nVar2.o0;
        while (j2 < this.n) {
            long jMin = Math.min(o0nVar.oo - i, o0nVar2.oo - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (o0nVar.n[i] != o0nVar2.n[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == o0nVar.oo) {
                o0nVar = o0nVar.m0;
                i = o0nVar.o0;
            }
            if (i2 == o0nVar2.oo) {
                o0nVar2 = o0nVar2.m0;
                i2 = o0nVar2.o0;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // com.thinkup.core.common.no.n.o0, com.thinkup.core.common.no.n.oom, java.io.Flushable
    public final void flush() {
    }

    public final int hashCode() {
        o0n o0nVar = this.m;
        if (o0nVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = o0nVar.oo;
            for (int i3 = o0nVar.o0; i3 < i2; i3++) {
                i = (i * 31) + o0nVar.n[i3];
            }
            o0nVar = o0nVar.m0;
        } while (o0nVar != this.m);
        return i;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // com.thinkup.core.common.no.n.o0, com.thinkup.core.common.no.n.oo
    public final n n() {
        return this;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final void o(long j) throws EOFException {
        if (this.n < j) {
            throw new EOFException();
        }
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final n o0() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00a6 A[EDGE_INSN: B:104:0x00a6->B:94:0x00a6 BREAK  A[LOOP:0: B:61:0x000f->B:106:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00a2  */
    @Override // com.thinkup.core.common.no.n.oo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long o0m() {
        /*
            r15 = this;
            long r0 = r15.n
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb1
            r0 = 0
            r4 = -7
            r1 = r0
            r5 = r4
            r3 = r2
            r2 = r1
        Lf:
            com.thinkup.core.common.no.n.o0n r7 = r15.m
            byte[] r8 = r7.n
            int r9 = r7.o0
            int r10 = r7.oo
        L17:
            if (r9 >= r10) goto L92
            r11 = r8[r9]
            r12 = 48
            if (r11 < r12) goto L66
            r12 = 57
            if (r11 > r12) goto L66
            int r12 = 48 - r11
            r13 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r13 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r13 < 0) goto L3c
            if (r13 != 0) goto L36
            long r13 = (long) r12
            int r13 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r13 >= 0) goto L36
            goto L3c
        L36:
            r13 = 10
            long r3 = r3 * r13
            long r11 = (long) r12
            long r3 = r3 + r11
            goto L71
        L3c:
            com.thinkup.core.common.no.n.n r0 = new com.thinkup.core.common.no.n.n
            r0.<init>()
            com.thinkup.core.common.no.n.n r0 = r0.nn(r3)
            com.thinkup.core.common.no.n.n r0 = r0.n0(r11)
            if (r1 != 0) goto L4e
            r0.mn()
        L4e:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Number too large: "
            r2.<init>(r3)
            java.lang.String r0 = r0.ooo()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L66:
            r12 = 45
            r13 = 1
            if (r11 != r12) goto L76
            if (r0 != 0) goto L76
            r11 = 1
            long r5 = r5 - r11
            r1 = r13
        L71:
            int r9 = r9 + 1
            int r0 = r0 + 1
            goto L17
        L76:
            if (r0 == 0) goto L7a
            r2 = r13
            goto L92
        L7a:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected leading [0-9] or '-' character but was 0x"
            r1.<init>(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r11)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L92:
            if (r9 != r10) goto L9e
            com.thinkup.core.common.no.n.o0n r8 = r7.n()
            r15.m = r8
            com.thinkup.core.common.no.n.oo0.o(r7)
            goto La0
        L9e:
            r7.o0 = r9
        La0:
            if (r2 != 0) goto La6
            com.thinkup.core.common.no.n.o0n r7 = r15.m
            if (r7 != 0) goto Lf
        La6:
            long r5 = r15.n
            long r7 = (long) r0
            long r5 = r5 - r7
            r15.n = r5
            if (r1 == 0) goto Laf
            return r3
        Laf:
            long r0 = -r3
            return r0
        Lb1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.n.n.o0m():long");
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x009c A[EDGE_INSN: B:92:0x009c->B:86:0x009c BREAK  A[LOOP:0: B:54:0x000b->B:94:?], SYNTHETIC] */
    @Override // com.thinkup.core.common.no.n.oo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long o0n() {
        /*
            r14 = this;
            long r0 = r14.n
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La3
            r0 = 0
            r1 = r0
            r4 = r2
        Lb:
            com.thinkup.core.common.no.n.o0n r6 = r14.m
            byte[] r7 = r6.n
            int r8 = r6.o0
            int r9 = r6.oo
        L13:
            if (r8 >= r9) goto L88
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L37
        L22:
            r11 = 97
            if (r10 < r11) goto L2d
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2d
            int r11 = r10 + (-87)
            goto L37
        L2d:
            r11 = 65
            if (r10 < r11) goto L6c
            r11 = 70
            if (r10 > r11) goto L6c
            int r11 = r10 + (-55)
        L37:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L47
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L47:
            com.thinkup.core.common.no.n.n r0 = new com.thinkup.core.common.no.n.n
            r0.<init>()
            com.thinkup.core.common.no.n.n r0 = r0.nm(r4)
            com.thinkup.core.common.no.n.n r0 = r0.n0(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Number too large: "
            r2.<init>(r3)
            java.lang.String r0 = r0.ooo()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L6c:
            if (r0 == 0) goto L70
            r1 = 1
            goto L88
        L70:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.<init>(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L88:
            if (r8 != r9) goto L94
            com.thinkup.core.common.no.n.o0n r7 = r6.n()
            r14.m = r7
            com.thinkup.core.common.no.n.oo0.o(r6)
            goto L96
        L94:
            r6.o0 = r8
        L96:
            if (r1 != 0) goto L9c
            com.thinkup.core.common.no.n.o0n r6 = r14.m
            if (r6 != 0) goto Lb
        L9c:
            long r1 = r14.n
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.n = r1
            return r4
        La3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.n.n.o0n():long");
    }

    @Override // com.thinkup.core.common.no.n.o0
    public final o0 om() {
        return this;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final int om0() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.n == 0) {
            throw new EOFException();
        }
        byte bN = n(0L);
        if ((bN & 128) == 0) {
            i = bN & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bN & 224) == 192) {
            i = bN & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bN & 240) == 224) {
            i = bN & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bN & 248) != 240) {
                mo(1L);
                return 65533;
            }
            i = bN & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (this.n < j) {
            throw new EOFException("size < " + i2 + ": " + this.n + " (to read code point prefixed 0x" + Integer.toHexString(bN) + ")");
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bN2 = n(j2);
            if ((bN2 & 192) != 128) {
                mo(j2);
                return 65533;
            }
            i = (i << 6) | (bN2 & 63);
        }
        mo(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((i < 55296 || i > 57343) && i >= i3) {
            return i;
        }
        return 65533;
    }

    public final void omm() {
        try {
            mo(this.n);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.thinkup.core.common.no.n.o0
    public final /* bridge */ /* synthetic */ o0 omn() {
        return this;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final byte[] omo() {
        try {
            return m0(this.n);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final boolean on() {
        return this.n == 0;
    }

    @Override // com.thinkup.core.common.no.n.o0
    public final OutputStream oo() {
        return new OutputStream() { // from class: com.thinkup.core.common.no.n.n.1
            public AnonymousClass1() {
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public final void flush() {
            }

            public final String toString() {
                return n.this + ".outputStream()";
            }

            @Override // java.io.OutputStream
            public final void write(int i) {
                n.this.n0((int) ((byte) i));
            }

            @Override // java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) {
                n.this.n(bArr, i, i2);
            }
        };
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final om oo0() {
        return new om(omo());
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final String oom() {
        long jO = o((byte) 10);
        if (jO != -1) {
            return on(jO);
        }
        long j = this.n;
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
        try {
            return o(this.n, omo.o);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        o0n o0nVar = this.m;
        if (o0nVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), o0nVar.oo - o0nVar.o0);
        byteBuffer.put(o0nVar.n, o0nVar.o0, iMin);
        int i = o0nVar.o0 + iMin;
        o0nVar.o0 = i;
        this.n -= iMin;
        if (i == o0nVar.oo) {
            this.m = o0nVar.n();
            oo0.o(o0nVar);
        }
        return iMin;
    }

    public final String toString() {
        long j = this.n;
        if (j <= 2147483647L) {
            int i = (int) j;
            return (i == 0 ? om.m : new ooo(this, i)).toString();
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.n);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            o0n o0nVarOn = on(1);
            int iMin = Math.min(i, 8192 - o0nVarOn.oo);
            byteBuffer.get(o0nVarOn.n, o0nVarOn.oo, iMin);
            i -= iMin;
            o0nVarOn.oo += iMin;
        }
        this.n += iRemaining;
        return iRemaining;
    }

    private n o(OutputStream outputStream) throws IOException {
        long j = this.n;
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        omo.o(j, 0L, j);
        if (j != 0) {
            o0n o0nVar = this.m;
            long j2 = 0;
            while (true) {
                int i = o0nVar.oo;
                int i2 = o0nVar.o0;
                if (j2 < i - i2) {
                    break;
                }
                j2 -= i - i2;
                o0nVar = o0nVar.m0;
            }
            while (j > 0) {
                int iMin = (int) Math.min(o0nVar.oo - r5, j);
                outputStream.write(o0nVar.n, (int) (o0nVar.o0 + j2), iMin);
                j -= iMin;
                o0nVar = o0nVar.m0;
                j2 = 0;
            }
        }
        return this;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final oo m0() {
        return nm.o(new o00(this));
    }

    public final long mm() {
        long j = this.n;
        if (j == 0) {
            return 0L;
        }
        o0n o0nVar = this.m.mo;
        return (o0nVar.oo >= 8192 || !o0nVar.on) ? j : j - (r3 - o0nVar.o0);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final byte mn() {
        long j = this.n;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        o0n o0nVar = this.m;
        int i = o0nVar.o0;
        int i2 = o0nVar.oo;
        int i3 = i + 1;
        byte b = o0nVar.n[i];
        this.n = j - 1;
        if (i3 != i2) {
            o0nVar.o0 = i3;
            return b;
        }
        this.m = o0nVar.n();
        oo0.o(o0nVar);
        return b;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final InputStream mo() {
        return new InputStream() { // from class: com.thinkup.core.common.no.n.n.2
            public AnonymousClass2() {
            }

            @Override // java.io.InputStream
            public final int available() {
                return (int) Math.min(n.this.n, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }

            @Override // java.io.InputStream
            public final int read() {
                n nVar = n.this;
                if (nVar.n > 0) {
                    return nVar.mn() & UByte.MAX_VALUE;
                }
                return -1;
            }

            public final String toString() {
                return n.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) {
                return n.this.o(bArr, i, i2);
            }
        };
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final short n0() {
        long j = this.n;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.n);
        }
        o0n o0nVar = this.m;
        int i = o0nVar.o0;
        int i2 = o0nVar.oo;
        if (i2 - i < 2) {
            return (short) (((mn() & UByte.MAX_VALUE) << 8) | (mn() & UByte.MAX_VALUE));
        }
        byte[] bArr = o0nVar.n;
        int i3 = i + 1;
        int i4 = (bArr[i] & UByte.MAX_VALUE) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & UByte.MAX_VALUE) | i4;
        this.n = j - 2;
        if (i5 == i2) {
            this.m = o0nVar.n();
            oo0.o(o0nVar);
        } else {
            o0nVar.o0 = i5;
        }
        return (short) i6;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long nm() {
        long j = this.n;
        if (j < 8) {
            throw new IllegalStateException("size < 8: " + this.n);
        }
        o0n o0nVar = this.m;
        int i = o0nVar.o0;
        int i2 = o0nVar.oo;
        if (i2 - i < 8) {
            return ((no() & 4294967295L) << 32) | (4294967295L & no());
        }
        byte[] bArr = o0nVar.n;
        int i3 = i + 7;
        long j2 = ((bArr[i + 1] & 255) << 48) | ((bArr[i] & 255) << 56) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
        int i4 = i + 8;
        long j3 = j2 | (bArr[i3] & 255);
        this.n = j - 8;
        if (i4 != i2) {
            o0nVar.o0 = i4;
            return j3;
        }
        this.m = o0nVar.n();
        oo0.o(o0nVar);
        return j3;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final short nn() {
        return omo.o(n0());
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final int no() {
        long j = this.n;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.n);
        }
        o0n o0nVar = this.m;
        int i = o0nVar.o0;
        int i2 = o0nVar.oo;
        if (i2 - i < 4) {
            return ((mn() & UByte.MAX_VALUE) << 24) | ((mn() & UByte.MAX_VALUE) << 16) | ((mn() & UByte.MAX_VALUE) << 8) | (mn() & UByte.MAX_VALUE);
        }
        byte[] bArr = o0nVar.n;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i] & UByte.MAX_VALUE) << 24) | ((bArr[i + 2] & UByte.MAX_VALUE) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & UByte.MAX_VALUE) | i4;
        this.n = j - 4;
        if (i5 != i2) {
            o0nVar.o0 = i5;
            return i6;
        }
        this.m = o0nVar.n();
        oo0.o(o0nVar);
        return i6;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final int o00() {
        return omo.o(no());
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long o0o() {
        return omo.o(nm());
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final String om(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: ".concat(String.valueOf(j)));
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jO = o((byte) 10, 0L, j2);
        if (jO != -1) {
            return on(jO);
        }
        if (j2 < this.n && n(j2 - 1) == 13 && n(j2) == 10) {
            return on(j2);
        }
        n nVar = new n();
        o(nVar, 0L, Math.min(32L, this.n));
        throw new EOFException("\\n not found: limit=" + Math.min(this.n, j) + " content=" + nVar.oo0().on() + Typography.ellipsis);
    }

    public final String on(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (n(j2) == 13) {
                String strOo = oo(j2);
                mo(2L);
                return strOo;
            }
        }
        String strOo2 = oo(j);
        mo(1L);
        return strOo2;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final String oo(long j) {
        return o(j, omo.o);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final byte[] m0(long j) throws EOFException {
        omo.o(this.n, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            m(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final void mo(long j) throws EOFException {
        while (j > 0) {
            if (this.m != null) {
                int iMin = (int) Math.min(j, r0.oo - r0.o0);
                long j2 = iMin;
                this.n -= j2;
                j -= j2;
                o0n o0nVar = this.m;
                int i = o0nVar.o0 + iMin;
                o0nVar.o0 = i;
                if (i == o0nVar.oo) {
                    this.m = o0nVar.n();
                    oo0.o(o0nVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public final byte n(long j) {
        int i;
        long j2 = j;
        omo.o(this.n, j2, 1L);
        long j3 = this.n;
        if (j3 - j2 > j2) {
            o0n o0nVar = this.m;
            while (true) {
                int i2 = o0nVar.oo;
                int i3 = o0nVar.o0;
                long j4 = i2 - i3;
                if (j2 < j4) {
                    return o0nVar.n[i3 + ((int) j2)];
                }
                j2 -= j4;
                o0nVar = o0nVar.m0;
            }
        } else {
            long j5 = j2 - j3;
            o0n o0nVar2 = this.m;
            do {
                o0nVar2 = o0nVar2.mo;
                int i4 = o0nVar2.oo;
                i = o0nVar2.o0;
                j5 += i4 - i;
            } while (j5 < 0);
            return o0nVar2.n[i + ((int) j5)];
        }
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: oo */
    public final n mo(int i) {
        o0n o0nVarOn = on(4);
        byte[] bArr = o0nVarOn.n;
        int i2 = o0nVarOn.oo;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        o0nVarOn.oo = i2 + 4;
        this.n += 4;
        return this;
    }

    public static final class o implements Closeable {
        public boolean m;
        public n o;
        public byte[] o0;
        private o0n on;
        public long n = -1;
        public int oo = -1;
        public int om = -1;

        private long m(long j) {
            n nVar = this.o;
            if (nVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.m) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long j2 = nVar.n;
            if (j <= j2) {
                if (j < 0) {
                    throw new IllegalArgumentException("newSize < 0: ".concat(String.valueOf(j)));
                }
                long j3 = j2 - j;
                while (true) {
                    if (j3 <= 0) {
                        break;
                    }
                    n nVar2 = this.o;
                    o0n o0nVar = nVar2.m.mo;
                    int i = o0nVar.oo;
                    long j4 = i - o0nVar.o0;
                    if (j4 > j3) {
                        o0nVar.oo = (int) (i - j3);
                        break;
                    }
                    nVar2.m = o0nVar.n();
                    oo0.o(o0nVar);
                    j3 -= j4;
                }
                this.on = null;
                this.n = j;
                this.o0 = null;
                this.oo = -1;
                this.om = -1;
            } else if (j > j2) {
                long j5 = j - j2;
                boolean z = true;
                while (j5 > 0) {
                    o0n o0nVarOn = this.o.on(1);
                    int iMin = (int) Math.min(j5, 8192 - o0nVarOn.oo);
                    int i2 = o0nVarOn.oo + iMin;
                    o0nVarOn.oo = i2;
                    j5 -= iMin;
                    if (z) {
                        this.on = o0nVarOn;
                        this.n = j2;
                        this.o0 = o0nVarOn.n;
                        this.oo = i2 - iMin;
                        this.om = i2;
                        z = false;
                    }
                }
            }
            this.o.n = j;
            return j2;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.o == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.o = null;
            this.on = null;
            this.n = -1L;
            this.o0 = null;
            this.oo = -1;
            this.om = -1;
        }

        public final int o() {
            long j = this.n;
            if (j != this.o.n) {
                return j == -1 ? o(0L) : o(j + (this.om - this.oo));
            }
            throw new IllegalStateException();
        }

        public final int o(long j) {
            if (j >= -1) {
                n nVar = this.o;
                long j2 = nVar.n;
                if (j <= j2) {
                    if (j != -1 && j != j2) {
                        o0n o0nVar = nVar.m;
                        o0n o0nVarO = this.on;
                        long j3 = 0;
                        if (o0nVarO != null) {
                            long j4 = this.n - (this.oo - o0nVarO.o0);
                            if (j4 > j) {
                                o0nVarO = o0nVar;
                                o0nVar = o0nVarO;
                                j2 = j4;
                            } else {
                                j3 = j4;
                            }
                        } else {
                            o0nVarO = o0nVar;
                        }
                        if (j2 - j > j - j3) {
                            while (true) {
                                int i = o0nVarO.oo;
                                int i2 = o0nVarO.o0;
                                if (j < (i - i2) + j3) {
                                    break;
                                }
                                j3 += i - i2;
                                o0nVarO = o0nVarO.m0;
                            }
                        } else {
                            while (j2 > j) {
                                o0nVar = o0nVar.mo;
                                j2 -= o0nVar.oo - o0nVar.o0;
                            }
                            o0nVarO = o0nVar;
                            j3 = j2;
                        }
                        if (this.m && o0nVarO.om) {
                            o0n o0nVarM = o0nVarO.m();
                            n nVar2 = this.o;
                            if (nVar2.m == o0nVarO) {
                                nVar2.m = o0nVarM;
                            }
                            o0nVarO = o0nVarO.o(o0nVarM);
                            o0nVarO.mo.n();
                        }
                        this.on = o0nVarO;
                        this.n = j;
                        this.o0 = o0nVarO.n;
                        int i3 = o0nVarO.o0 + ((int) (j - j3));
                        this.oo = i3;
                        int i4 = o0nVarO.oo;
                        this.om = i4;
                        return i4 - i3;
                    }
                    this.on = null;
                    this.n = j;
                    this.o0 = null;
                    this.oo = -1;
                    this.om = -1;
                    return -1;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.o.n)));
        }

        private long o(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("minByteCount <= 0: ".concat(String.valueOf(i)));
            }
            if (i <= 8192) {
                n nVar = this.o;
                if (nVar != null) {
                    if (this.m) {
                        long j = nVar.n;
                        o0n o0nVarOn = nVar.on(i);
                        int i2 = 8192 - o0nVarOn.oo;
                        o0nVarOn.oo = 8192;
                        long j2 = i2;
                        this.o.n = j + j2;
                        this.on = o0nVarOn;
                        this.n = j;
                        this.o0 = o0nVarOn.n;
                        this.oo = 8192 - i2;
                        this.om = 8192;
                        return j2;
                    }
                    throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
                }
                throw new IllegalStateException("not attached to a buffer");
            }
            throw new IllegalArgumentException("minByteCount > Segment.SIZE: ".concat(String.valueOf(i)));
        }
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final om o0(long j) {
        return new om(m0(j));
    }

    public final long m() {
        return this.n;
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: o0 */
    public final n mm(int i) {
        return mn((int) omo.o((short) i));
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final boolean m(long j) {
        return this.n >= j;
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: mm */
    public final n o0o(long j) {
        o0n o0nVarOn = on(8);
        byte[] bArr = o0nVarOn.n;
        int i = o0nVarOn.oo;
        bArr[i] = (byte) ((j >>> 56) & 255);
        bArr[i + 1] = (byte) ((j >>> 48) & 255);
        bArr[i + 2] = (byte) ((j >>> 40) & 255);
        bArr[i + 3] = (byte) ((j >>> 32) & 255);
        bArr[i + 4] = (byte) ((j >>> 24) & 255);
        bArr[i + 5] = (byte) ((j >>> 16) & 255);
        bArr[i + 6] = (byte) ((j >>> 8) & 255);
        bArr[i + 7] = (byte) (j & 255);
        o0nVarOn.oo = i + 8;
        this.n += 8;
        return this;
    }

    private n m(OutputStream outputStream) throws IOException {
        long j = this.n;
        if (outputStream != null) {
            omo.o(j, 0L, j);
            o0n o0nVar = this.m;
            while (j > 0) {
                int iMin = (int) Math.min(j, o0nVar.oo - o0nVar.o0);
                outputStream.write(o0nVar.n, o0nVar.o0, iMin);
                int i = o0nVar.o0 + iMin;
                o0nVar.o0 = i;
                long j2 = iMin;
                this.n -= j2;
                j -= j2;
                if (i == o0nVar.oo) {
                    o0n o0nVarN = o0nVar.n();
                    this.m = o0nVarN;
                    oo0.o(o0nVar);
                    o0nVar = o0nVarN;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    public final o0n on(int i) {
        if (i > 0 && i <= 8192) {
            o0n o0nVar = this.m;
            if (o0nVar == null) {
                o0n o0nVarO = oo0.o();
                this.m = o0nVarO;
                o0nVarO.mo = o0nVarO;
                o0nVarO.m0 = o0nVarO;
                return o0nVarO;
            }
            o0n o0nVar2 = o0nVar.mo;
            return (o0nVar2.oo + i > 8192 || !o0nVar2.on) ? o0nVar2.o(oo0.o()) : o0nVar2;
        }
        throw new IllegalArgumentException();
    }

    private n o(OutputStream outputStream, long j, long j2) throws IOException {
        if (outputStream != null) {
            long j3 = j2;
            omo.o(this.n, 0L, j3);
            if (j3 != 0) {
                o0n o0nVar = this.m;
                while (true) {
                    int i = o0nVar.oo;
                    int i2 = o0nVar.o0;
                    if (j < i - i2) {
                        break;
                    }
                    j -= i - i2;
                    o0nVar = o0nVar.m0;
                }
                while (j3 > 0) {
                    int iMin = (int) Math.min(o0nVar.oo - r10, j3);
                    outputStream.write(o0nVar.n, (int) (o0nVar.o0 + j), iMin);
                    j3 -= iMin;
                    o0nVar = o0nVar.m0;
                    j = 0;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    private om oo(om omVar) {
        return o("HmacSHA1", omVar);
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: n */
    public final n o0(byte[] bArr) {
        if (bArr != null) {
            return n(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: mn */
    public final n o00(long j) {
        return o0o(omo.o(j));
    }

    private om on(om omVar) {
        return o("HmacSHA512", omVar);
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: n */
    public final n mn(int i) {
        o0n o0nVarOn = on(2);
        byte[] bArr = o0nVarOn.n;
        int i2 = o0nVarOn.oo;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        o0nVarOn.oo = i2 + 2;
        this.n += 2;
        return this;
    }

    private om nm(int i) {
        if (i == 0) {
            return om.m;
        }
        return new ooo(this, i);
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: n0 */
    public final n nn(long j) {
        boolean z;
        if (j == 0) {
            return n0(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return m("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (j >= 100000000) {
            i = j < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US ? j < 10000000000L ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i = j < 1000000 ? j < SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        o0n o0nVarOn = on(i);
        byte[] bArr = o0nVarOn.n;
        int i2 = o0nVarOn.oo + i;
        while (j != 0) {
            i2--;
            bArr[i2] = o0[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        o0nVarOn.oo += i;
        this.n += i;
        return this;
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: om */
    public final n m0(int i) {
        return mo(omo.o(i));
    }

    private om om(om omVar) {
        return o("HmacSHA256", omVar);
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: no */
    public final n nm(long j) {
        if (j == 0) {
            return n0(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        o0n o0nVarOn = on(iNumberOfTrailingZeros);
        byte[] bArr = o0nVarOn.n;
        int i = o0nVarOn.oo;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = o0[(int) (15 & j)];
            j >>>= 4;
        }
        o0nVarOn.oo += iNumberOfTrailingZeros;
        this.n += iNumberOfTrailingZeros;
        return this;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final void m(n nVar, long j) throws EOFException {
        long j2 = this.n;
        if (j2 >= j) {
            nVar.o(this, j);
        } else {
            nVar.o(this, j2);
            throw new EOFException();
        }
    }

    public final n o(n nVar, long j, long j2) {
        if (nVar != null) {
            long j3 = j;
            omo.o(this.n, j3, j2);
            if (j2 != 0) {
                nVar.n += j2;
                o0n o0nVar = this.m;
                while (true) {
                    int i = o0nVar.oo;
                    int i2 = o0nVar.o0;
                    if (j3 < i - i2) {
                        break;
                    }
                    j3 -= i - i2;
                    o0nVar = o0nVar.m0;
                }
                o0n o0nVar2 = o0nVar;
                long j4 = j2;
                while (j4 > 0) {
                    o0n o0nVarO = o0nVar2.o();
                    int i3 = (int) (o0nVarO.o0 + j3);
                    o0nVarO.o0 = i3;
                    o0nVarO.oo = Math.min(i3 + ((int) j4), o0nVarO.oo);
                    o0n o0nVar3 = nVar.m;
                    if (o0nVar3 == null) {
                        o0nVarO.mo = o0nVarO;
                        o0nVarO.m0 = o0nVarO;
                        nVar.m = o0nVarO;
                    } else {
                        o0nVar3.mo.o(o0nVarO);
                    }
                    j4 -= o0nVarO.oo - o0nVarO.o0;
                    o0nVar2 = o0nVar2.m0;
                    j3 = 0;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long n(om omVar) {
        return m(omVar, 0L);
    }

    private om n(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            o0n o0nVar = this.m;
            if (o0nVar != null) {
                byte[] bArr = o0nVar.n;
                int i = o0nVar.o0;
                messageDigest.update(bArr, i, o0nVar.oo - i);
                o0n o0nVar2 = this.m;
                while (true) {
                    o0nVar2 = o0nVar2.m0;
                    if (o0nVar2 == this.m) {
                        break;
                    }
                    byte[] bArr2 = o0nVar2.n;
                    int i2 = o0nVar2.o0;
                    messageDigest.update(bArr2, i2, o0nVar2.oo - i2);
                }
            }
            return om.o(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final void m(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iO = o(bArr, i, bArr.length - i);
            if (iO == -1) {
                throw new EOFException();
            }
            i += iO;
        }
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: m */
    public final n n(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            omo.o(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                o0n o0nVarOn = on(1);
                int iMin = Math.min(i3 - i, 8192 - o0nVarOn.oo);
                System.arraycopy(bArr, i, o0nVarOn.n, o0nVarOn.oo, iMin);
                i += iMin;
                o0nVarOn.oo += iMin;
            }
            this.n += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    private n o(OutputStream outputStream, long j) throws IOException {
        if (outputStream != null) {
            omo.o(this.n, 0L, j);
            o0n o0nVar = this.m;
            long j2 = j;
            while (j2 > 0) {
                int iMin = (int) Math.min(j2, o0nVar.oo - o0nVar.o0);
                outputStream.write(o0nVar.n, o0nVar.o0, iMin);
                int i = o0nVar.o0 + iMin;
                o0nVar.o0 = i;
                long j3 = iMin;
                this.n -= j3;
                j2 -= j3;
                if (i == o0nVar.oo) {
                    o0n o0nVarN = o0nVar.n();
                    this.m = o0nVarN;
                    oo0.o(o0nVar);
                    o0nVar = o0nVarN;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: m */
    public final n n0(int i) {
        o0n o0nVarOn = on(1);
        byte[] bArr = o0nVarOn.n;
        int i2 = o0nVarOn.oo;
        o0nVarOn.oo = i2 + 1;
        bArr[i2] = (byte) i;
        this.n++;
        return this;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long m(om omVar) {
        return o(omVar, 0L);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long m(om omVar, long j) {
        int i;
        int i2;
        long j2 = 0;
        if (j >= 0) {
            o0n o0nVar = this.m;
            if (o0nVar == null) {
                return -1L;
            }
            long j3 = this.n;
            if (j3 - j < j) {
                while (j3 > j) {
                    o0nVar = o0nVar.mo;
                    j3 -= o0nVar.oo - o0nVar.o0;
                }
            } else {
                while (true) {
                    long j4 = (o0nVar.oo - o0nVar.o0) + j2;
                    if (j4 >= j) {
                        break;
                    }
                    o0nVar = o0nVar.m0;
                    j2 = j4;
                }
                j3 = j2;
            }
            if (omVar.mm() == 2) {
                byte bM = omVar.m(0);
                byte bM2 = omVar.m(1);
                while (j3 < this.n) {
                    byte[] bArr = o0nVar.n;
                    i = (int) ((o0nVar.o0 + j) - j3);
                    int i3 = o0nVar.oo;
                    while (i < i3) {
                        byte b = bArr[i];
                        if (b == bM || b == bM2) {
                            i2 = o0nVar.o0;
                            return (i - i2) + j3;
                        }
                        i++;
                    }
                    j3 += o0nVar.oo - o0nVar.o0;
                    o0nVar = o0nVar.m0;
                    j = j3;
                }
                return -1L;
            }
            byte[] bArrN0 = omVar.n0();
            while (j3 < this.n) {
                byte[] bArr2 = o0nVar.n;
                i = (int) ((o0nVar.o0 + j) - j3);
                int i4 = o0nVar.oo;
                while (i < i4) {
                    byte b2 = bArr2[i];
                    for (byte b3 : bArrN0) {
                        if (b2 == b3) {
                            i2 = o0nVar.o0;
                            return (i - i2) + j3;
                        }
                    }
                    i++;
                }
                j3 += o0nVar.oo - o0nVar.o0;
                o0nVar = o0nVar.m0;
                j = j3;
            }
            return -1L;
        }
        throw new IllegalArgumentException("fromIndex < 0");
    }

    private n o(InputStream inputStream) throws IOException {
        o(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    private n o(InputStream inputStream, long j) throws IOException {
        if (j >= 0) {
            o(inputStream, j, false);
            return this;
        }
        throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
    }

    private void o(InputStream inputStream, long j, boolean z) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        while (true) {
            if (j <= 0 && !z) {
                return;
            }
            o0n o0nVarOn = on(1);
            int i = inputStream.read(o0nVarOn.n, o0nVarOn.oo, (int) Math.min(j, 8192 - o0nVarOn.oo));
            if (i == -1) {
                if (!z) {
                    throw new EOFException();
                }
                return;
            } else {
                o0nVarOn.oo += i;
                long j2 = i;
                this.n += j2;
                j -= j2;
            }
        }
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final int o(nn nnVar) {
        int iO = o(nnVar, false);
        if (iO == -1) {
            return -1;
        }
        try {
            mo(nnVar.o[iO].mm());
            return iO;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x00a4, code lost:
    
        if (r20 == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x00a6, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x00a7, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0058, code lost:
    
        r16 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x009a A[LOOP:0: B:67:0x0020->B:104:0x009a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0099 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int o(com.thinkup.core.common.no.n.nn r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 168
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.n.n.o(com.thinkup.core.common.no.n.nn, boolean):int");
    }

    private o m(o oVar) {
        if (oVar.o == null) {
            oVar.o = this;
            oVar.m = false;
            return oVar;
        }
        throw new IllegalStateException("already attached to a buffer");
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long o(oom oomVar) {
        long j = this.n;
        if (j > 0) {
            oomVar.o(this, j);
        }
        return j;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final String o(Charset charset) {
        try {
            return o(this.n, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final String o(long j, Charset charset) {
        omo.o(this.n, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        o0n o0nVar = this.m;
        int i = o0nVar.o0;
        if (i + j > o0nVar.oo) {
            return new String(m0(j), charset);
        }
        String str = new String(o0nVar.n, i, (int) j, charset);
        int i2 = (int) (o0nVar.o0 + j);
        o0nVar.o0 = i2;
        this.n -= j;
        if (i2 == o0nVar.oo) {
            this.m = o0nVar.n();
            oo0.o(o0nVar);
        }
        return str;
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final int o(byte[] bArr) {
        return o(bArr, 0, bArr.length);
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final int o(byte[] bArr, int i, int i2) {
        omo.o(bArr.length, i, i2);
        o0n o0nVar = this.m;
        if (o0nVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, o0nVar.oo - o0nVar.o0);
        System.arraycopy(o0nVar.n, o0nVar.o0, bArr, i, iMin);
        int i3 = o0nVar.o0 + iMin;
        o0nVar.o0 = i3;
        this.n -= iMin;
        if (i3 == o0nVar.oo) {
            this.m = o0nVar.n();
            oo0.o(o0nVar);
        }
        return iMin;
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: o */
    public final n o0(om omVar) {
        if (omVar != null) {
            omVar.o(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: o */
    public final n m(String str) {
        return m(str, 0, str.length());
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: o */
    public final n m(String str, int i, int i2) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            while (i < i2) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 < 128) {
                    o0n o0nVarOn = on(1);
                    byte[] bArr = o0nVarOn.n;
                    int i3 = o0nVarOn.oo - i;
                    int iMin = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt2;
                    while (true) {
                        i = i4;
                        if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                            break;
                        }
                        i4 = i + 1;
                        bArr[i + i3] = (byte) cCharAt;
                    }
                    int i5 = o0nVarOn.oo;
                    int i6 = (i3 + i) - i5;
                    o0nVarOn.oo = i5 + i6;
                    this.n += i6;
                } else {
                    if (cCharAt2 < 2048) {
                        n0((cCharAt2 >> 6) | 192);
                        n0((cCharAt2 & '?') | 128);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i7 = i + 1;
                        char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (cCharAt2 <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                            n0((i8 >> 18) | 240);
                            n0(((i8 >> 12) & 63) | 128);
                            n0(((i8 >> 6) & 63) | 128);
                            n0((i8 & 63) | 128);
                            i += 2;
                        } else {
                            n0(63);
                            i = i7;
                        }
                    } else {
                        n0((cCharAt2 >> '\f') | 224);
                        n0(((cCharAt2 >> 6) & 63) | 128);
                        n0((cCharAt2 & '?') | 128);
                    }
                    i++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: o */
    public final n no(int i) {
        if (i < 128) {
            n0(i);
            return this;
        }
        if (i < 2048) {
            n0((i >> 6) | 192);
            n0((i & 63) | 128);
            return this;
        }
        if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                n0(63);
                return this;
            }
            n0((i >> 12) | 224);
            n0(((i >> 6) & 63) | 128);
            n0((i & 63) | 128);
            return this;
        }
        if (i <= 1114111) {
            n0((i >> 18) | 240);
            n0(((i >> 12) & 63) | 128);
            n0(((i >> 6) & 63) | 128);
            n0((i & 63) | 128);
            return this;
        }
        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: o */
    public final n m(String str, Charset charset) {
        return m(str, 0, str.length(), charset);
    }

    @Override // com.thinkup.core.common.no.n.o0
    /* renamed from: o */
    public final n m(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            if (charset != null) {
                if (charset.equals(omo.o)) {
                    return m(str, i, i2);
                }
                byte[] bytes = str.substring(i, i2).getBytes(charset);
                return n(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException("charset == null");
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    @Override // com.thinkup.core.common.no.n.o0
    public final long o(oon oonVar) {
        if (oonVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jA_ = oonVar.a_(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jA_ == -1) {
                return j;
            }
            j += jA_;
        }
    }

    @Override // com.thinkup.core.common.no.n.o0
    public final o0 o(oon oonVar, long j) throws EOFException {
        while (j > 0) {
            long jA_ = oonVar.a_(this, j);
            if (jA_ == -1) {
                throw new EOFException();
            }
            j -= jA_;
        }
        return this;
    }

    @Override // com.thinkup.core.common.no.n.oom
    public final void o(n nVar, long j) {
        if (nVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (nVar != this) {
            omo.o(nVar.n, 0L, j);
            while (j > 0) {
                o0n o0nVar = nVar.m;
                if (j < o0nVar.oo - o0nVar.o0) {
                    o0n o0nVar2 = this.m;
                    o0n o0nVar3 = o0nVar2 != null ? o0nVar2.mo : null;
                    if (o0nVar3 != null && o0nVar3.on) {
                        if ((o0nVar3.oo + j) - (o0nVar3.om ? 0 : o0nVar3.o0) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                            o0nVar.o(o0nVar3, (int) j);
                            nVar.n -= j;
                            this.n += j;
                            return;
                        }
                    }
                    nVar.m = o0nVar.o((int) j);
                }
                o0n o0nVar4 = nVar.m;
                long j2 = o0nVar4.oo - o0nVar4.o0;
                nVar.m = o0nVar4.n();
                o0n o0nVar5 = this.m;
                if (o0nVar5 == null) {
                    this.m = o0nVar4;
                    o0nVar4.mo = o0nVar4;
                    o0nVar4.m0 = o0nVar4;
                } else {
                    o0nVar5.mo.o(o0nVar4).o0();
                }
                nVar.n -= j2;
                this.n += j2;
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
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
        o0n o0nVar;
        long j3 = 0;
        if (j >= 0 && j2 >= j) {
            long j4 = this.n;
            long j5 = j2 > j4 ? j4 : j2;
            if (j == j5 || (o0nVar = this.m) == null) {
                return -1L;
            }
            if (j4 - j < j) {
                while (j4 > j) {
                    o0nVar = o0nVar.mo;
                    j4 -= o0nVar.oo - o0nVar.o0;
                }
            } else {
                while (true) {
                    long j6 = (o0nVar.oo - o0nVar.o0) + j3;
                    if (j6 >= j) {
                        break;
                    }
                    o0nVar = o0nVar.m0;
                    j3 = j6;
                }
                j4 = j3;
            }
            long j7 = j;
            while (j4 < j5) {
                byte[] bArr = o0nVar.n;
                int iMin = (int) Math.min(o0nVar.oo, (o0nVar.o0 + j5) - j4);
                for (int i = (int) ((o0nVar.o0 + j7) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return (i - o0nVar.o0) + j4;
                    }
                }
                j4 += o0nVar.oo - o0nVar.o0;
                o0nVar = o0nVar.m0;
                j7 = j4;
            }
            return -1L;
        }
        throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.n), Long.valueOf(j), Long.valueOf(j2)));
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final long o(om omVar, long j) {
        if (omVar.mm() == 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long j2 = 0;
        if (j >= 0) {
            o0n o0nVar = this.m;
            long j3 = -1;
            if (o0nVar == null) {
                return -1L;
            }
            long j4 = this.n;
            if (j4 - j < j) {
                while (j4 > j) {
                    o0nVar = o0nVar.mo;
                    j4 -= o0nVar.oo - o0nVar.o0;
                }
            } else {
                while (true) {
                    long j5 = (o0nVar.oo - o0nVar.o0) + j2;
                    if (j5 >= j) {
                        break;
                    }
                    o0nVar = o0nVar.m0;
                    j2 = j5;
                }
                j4 = j2;
            }
            byte bM = omVar.m(0);
            int iMm = omVar.mm();
            long j6 = (this.n - iMm) + 1;
            long j7 = j4;
            long j8 = j;
            while (j7 < j6) {
                byte[] bArr = o0nVar.n;
                long j9 = j3;
                int iMin = (int) Math.min(o0nVar.oo, (o0nVar.o0 + j6) - j7);
                for (int i = (int) ((o0nVar.o0 + j8) - j7); i < iMin; i++) {
                    if (bArr[i] == bM && o(o0nVar, i + 1, omVar, iMm)) {
                        return (i - o0nVar.o0) + j7;
                    }
                }
                j7 += o0nVar.oo - o0nVar.o0;
                o0nVar = o0nVar.m0;
                j8 = j7;
                j3 = j9;
            }
            return j3;
        }
        throw new IllegalArgumentException("fromIndex < 0");
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final boolean o(long j, om omVar) {
        return o(j, omVar, omVar.mm());
    }

    @Override // com.thinkup.core.common.no.n.oo
    public final boolean o(long j, om omVar, int i) {
        if (j < 0 || i < 0 || this.n - j < i || omVar.mm() < i) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (n(i2 + j) != omVar.m(i2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(o0n o0nVar, int i, om omVar, int i2) {
        int i3 = o0nVar.oo;
        byte[] bArr = o0nVar.n;
        for (int i4 = 1; i4 < i2; i4++) {
            if (i == i3) {
                o0nVar = o0nVar.m0;
                bArr = o0nVar.n;
                i = o0nVar.o0;
                i3 = o0nVar.oo;
            }
            if (bArr[i] != omVar.m(i4)) {
                return false;
            }
            i++;
        }
        return true;
    }

    @Override // com.thinkup.core.common.no.n.oom
    public final om0 o() {
        return om0.n;
    }

    private om o(String str, om omVar) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(omVar.mn(), str));
            o0n o0nVar = this.m;
            if (o0nVar != null) {
                byte[] bArr = o0nVar.n;
                int i = o0nVar.o0;
                mac.update(bArr, i, o0nVar.oo - i);
                o0n o0nVar2 = this.m;
                while (true) {
                    o0nVar2 = o0nVar2.m0;
                    if (o0nVar2 == this.m) {
                        break;
                    }
                    byte[] bArr2 = o0nVar2.n;
                    int i2 = o0nVar2.o0;
                    mac.update(bArr2, i2, o0nVar2.oo - i2);
                }
            }
            return om.o(mac.doFinal());
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public final o o(o oVar) {
        if (oVar.o == null) {
            oVar.o = this;
            oVar.m = true;
            return oVar;
        }
        throw new IllegalStateException("already attached to a buffer");
    }
}
