package com.facebook.soloader;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: com.facebook.soloader.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0Oo0O0Oo0 implements O0O0oO0O0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final ZipEntry f9330O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final ZipFile f9331O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final long f9332O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f9333O0OOoO0OOo = true;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f9334O0Oo0O0Oo0 = 0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public InputStream f9335oOOoooOOoo;

    public O0Oo0O0Oo0(ZipFile zipFile, ZipEntry zipEntry) throws IOException {
        this.f9331O00ooO00oo = zipFile;
        this.f9330O000oO000o = zipEntry;
        this.f9332O0O0oO0O0o = zipEntry.getSize();
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        this.f9335oOOoooOOoo = inputStream;
        if (inputStream != null) {
            return;
        }
        throw new IOException(zipEntry.getName() + "'s InputStream is null");
    }

    @Override // com.facebook.soloader.O0O0oO0O0o
    /* renamed from: O00ooťO00ooӂť */
    public int mo7906O00ooO00oo(ByteBuffer byteBuffer, long j) throws IOException {
        if (this.f9335oOOoooOOoo == null) {
            throw new IOException("InputStream is null");
        }
        int iRemaining = byteBuffer.remaining();
        long j2 = this.f9332O0O0oO0O0o - j;
        if (j2 <= 0) {
            return -1;
        }
        int i = (int) j2;
        if (iRemaining > i) {
            iRemaining = i;
        }
        m7908oOooooOooo(j);
        if (byteBuffer.hasArray()) {
            this.f9335oOOoooOOoo.read(byteBuffer.array(), 0, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else {
            byte[] bArr = new byte[iRemaining];
            this.f9335oOOoooOOoo.read(bArr, 0, iRemaining);
            byteBuffer.put(bArr, 0, iRemaining);
        }
        this.f9334O0Oo0O0Oo0 += iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f9335oOOoooOOoo;
        if (inputStream != null) {
            inputStream.close();
            this.f9333O0OOoO0OOo = false;
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f9333O0OOoO0OOo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public O0O0oO0O0o m7908oOooooOooo(long j) throws IOException {
        InputStream inputStream = this.f9335oOOoooOOoo;
        if (inputStream == null) {
            throw new IOException(this.f9330O000oO000o.getName() + "'s InputStream is null");
        }
        long j2 = this.f9334O0Oo0O0Oo0;
        if (j == j2) {
            return this;
        }
        long j3 = this.f9332O0O0oO0O0o;
        if (j > j3) {
            j = j3;
        }
        if (j >= j2) {
            inputStream.skip(j - j2);
        } else {
            inputStream.close();
            InputStream inputStream2 = this.f9331O00ooO00oo.getInputStream(this.f9330O000oO000o);
            this.f9335oOOoooOOoo = inputStream2;
            if (inputStream2 == null) {
                throw new IOException(this.f9330O000oO000o.getName() + "'s InputStream is null");
            }
            inputStream2.skip(j);
        }
        this.f9334O0Oo0O0Oo0 = j;
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return mo7906O00ooO00oo(byteBuffer, this.f9334O0Oo0O0Oo0);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support write");
    }
}
