package p108Oo0OoOo0Oo;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* renamed from: Oo0OoƃOo0Oo෦ƃ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1161oOooooOooo implements Closeable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Charset f2830O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public byte[] f2831O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f2832O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f2833O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InputStream f2834oOOoooOOoo;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends ByteArrayOutputStream {
        public oOooOoOooO(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, C1161oOooooOooo.this.f2830O000oO000o.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public C1161oOooooOooo(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean m2272O0Oo0O0Oo0() {
        return this.f2833O0OOoO0OOo == -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m2273O0OooO0Ooo() {
        /*
            r7 = this;
            java.io.InputStream r0 = r7.f2834oOOoooOOoo
            monitor-enter(r0)
            byte[] r1 = r7.f2831O00ooO00oo     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L83
            int r1 = r7.f2832O0O0oO0O0o     // Catch: java.lang.Throwable -> L11
            int r2 = r7.f2833O0OOoO0OOo     // Catch: java.lang.Throwable -> L11
            if (r1 < r2) goto L14
            r7.m2274oOOoooOOoo()     // Catch: java.lang.Throwable -> L11
            goto L14
        L11:
            r1 = move-exception
            goto L8b
        L14:
            int r1 = r7.f2832O0O0oO0O0o     // Catch: java.lang.Throwable -> L11
        L16:
            int r2 = r7.f2833O0OOoO0OOo     // Catch: java.lang.Throwable -> L11
            r3 = 10
            if (r1 == r2) goto L45
            byte[] r2 = r7.f2831O00ooO00oo     // Catch: java.lang.Throwable -> L11
            r4 = r2[r1]     // Catch: java.lang.Throwable -> L11
            if (r4 != r3) goto L42
            int r3 = r7.f2832O0O0oO0O0o     // Catch: java.lang.Throwable -> L11
            if (r1 == r3) goto L2f
            int r4 = r1 + (-1)
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L11
            r6 = 13
            if (r5 != r6) goto L2f
            goto L30
        L2f:
            r4 = r1
        L30:
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L11
            int r4 = r4 - r3
            java.nio.charset.Charset r6 = r7.f2830O000oO000o     // Catch: java.lang.Throwable -> L11
            java.lang.String r6 = r6.name()     // Catch: java.lang.Throwable -> L11
            r5.<init>(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L11
            int r1 = r1 + 1
            r7.f2832O0O0oO0O0o = r1     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r5
        L42:
            int r1 = r1 + 1
            goto L16
        L45:
            Oo0OoƃOo0Oo෦ƃ.oOoooĚoOoooюĚ$oOooOęoOooOၑę r1 = new Oo0OoƃOo0Oo෦ƃ.oOoooĚoOoooюĚ$oOooOęoOooOၑę     // Catch: java.lang.Throwable -> L11
            int r2 = r7.f2833O0OOoO0OOo     // Catch: java.lang.Throwable -> L11
            int r4 = r7.f2832O0O0oO0O0o     // Catch: java.lang.Throwable -> L11
            int r2 = r2 - r4
            int r2 = r2 + 80
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L11
        L51:
            byte[] r2 = r7.f2831O00ooO00oo     // Catch: java.lang.Throwable -> L11
            int r4 = r7.f2832O0O0oO0O0o     // Catch: java.lang.Throwable -> L11
            int r5 = r7.f2833O0OOoO0OOo     // Catch: java.lang.Throwable -> L11
            int r5 = r5 - r4
            r1.write(r2, r4, r5)     // Catch: java.lang.Throwable -> L11
            r2 = -1
            r7.f2833O0OOoO0OOo = r2     // Catch: java.lang.Throwable -> L11
            r7.m2274oOOoooOOoo()     // Catch: java.lang.Throwable -> L11
            int r2 = r7.f2832O0O0oO0O0o     // Catch: java.lang.Throwable -> L11
        L63:
            int r4 = r7.f2833O0OOoO0OOo     // Catch: java.lang.Throwable -> L11
            if (r2 == r4) goto L51
            byte[] r4 = r7.f2831O00ooO00oo     // Catch: java.lang.Throwable -> L11
            r5 = r4[r2]     // Catch: java.lang.Throwable -> L11
            if (r5 != r3) goto L80
            int r3 = r7.f2832O0O0oO0O0o     // Catch: java.lang.Throwable -> L11
            if (r2 == r3) goto L76
            int r5 = r2 - r3
            r1.write(r4, r3, r5)     // Catch: java.lang.Throwable -> L11
        L76:
            int r2 = r2 + 1
            r7.f2832O0O0oO0O0o = r2     // Catch: java.lang.Throwable -> L11
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r1
        L80:
            int r2 = r2 + 1
            goto L63
        L83:
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L11
            java.lang.String r2 = "LineReader is closed"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L11
            throw r1     // Catch: java.lang.Throwable -> L11
        L8b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p108Oo0OoOo0Oo.C1161oOooooOooo.m2273O0OooO0Ooo():java.lang.String");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f2834oOOoooOOoo) {
            try {
                if (this.f2831O00ooO00oo != null) {
                    this.f2831O00ooO00oo = null;
                    this.f2834oOOoooOOoo.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m2274oOOoooOOoo() throws IOException {
        InputStream inputStream = this.f2834oOOoooOOoo;
        byte[] bArr = this.f2831O00ooO00oo;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.f2832O0O0oO0O0o = 0;
        this.f2833O0OOoO0OOo = i;
    }

    public C1161oOooooOooo(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(oOoOoOoO.f2796oOooOoOooO)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f2834oOOoooOOoo = inputStream;
        this.f2830O000oO000o = charset;
        this.f2831O00ooO00oo = new byte[i];
    }
}
