package org.chromium.net;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes8.dex */
public final class UploadDataProviders {

    /* renamed from: org.chromium.net.UploadDataProviders$O000oŠO000o͗Š, reason: invalid class name */
    public static final class O000oO000o extends UploadDataProvider {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final oOOoooOOoo f19824O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final Object f19825O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public volatile FileChannel f19826oOOoooOOoo;

        public /* synthetic */ O000oO000o(oOOoooOOoo oooooooooo, C6808oOooOoOooO c6808oOooOoOooO) {
            this(oooooooooo);
        }

        @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            FileChannel fileChannel = this.f19826oOOoooOOoo;
            if (fileChannel != null) {
                fileChannel.close();
            }
        }

        @Override // org.chromium.net.UploadDataProvider
        public long getLength() {
            return m19712oOooooOooo().size();
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final FileChannel m19712oOooooOooo() {
            if (this.f19826oOOoooOOoo == null) {
                synchronized (this.f19825O00ooO00oo) {
                    try {
                        if (this.f19826oOOoooOOoo == null) {
                            this.f19826oOOoooOOoo = this.f19824O000oO000o.getChannel();
                        }
                    } finally {
                    }
                }
            }
            return this.f19826oOOoooOOoo;
        }

        @Override // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
            if (!byteBuffer.hasRemaining()) {
                throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
            }
            FileChannel fileChannelM19712oOooooOooo = m19712oOooooOooo();
            int i = 0;
            while (i == 0) {
                int i2 = fileChannelM19712oOooooOooo.read(byteBuffer);
                if (i2 == -1) {
                    break;
                } else {
                    i += i2;
                }
            }
            uploadDataSink.onReadSucceeded(false);
        }

        @Override // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink) throws IOException {
            m19712oOooooOooo().position(0L);
            uploadDataSink.onRewindSucceeded();
        }

        public O000oO000o(oOOoooOOoo oooooooooo) {
            this.f19825O00ooO00oo = new Object();
            this.f19824O000oO000o = oooooooooo;
        }
    }

    /* renamed from: org.chromium.net.UploadDataProviders$oOOooşoOOooವş, reason: invalid class name */
    public interface oOOoooOOoo {
        FileChannel getChannel();
    }

    /* renamed from: org.chromium.net.UploadDataProviders$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO extends UploadDataProvider {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final ByteBuffer f19827oOOoooOOoo;

        public /* synthetic */ oOoOoOoO(ByteBuffer byteBuffer, C6808oOooOoOooO c6808oOooOoOooO) {
            this(byteBuffer);
        }

        @Override // org.chromium.net.UploadDataProvider
        public long getLength() {
            return this.f19827oOOoooOOoo.limit();
        }

        @Override // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
            if (!byteBuffer.hasRemaining()) {
                throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
            }
            if (byteBuffer.remaining() >= this.f19827oOOoooOOoo.remaining()) {
                byteBuffer.put(this.f19827oOOoooOOoo);
            } else {
                int iLimit = this.f19827oOOoooOOoo.limit();
                ByteBuffer byteBuffer2 = this.f19827oOOoooOOoo;
                byteBuffer2.limit(byteBuffer2.position() + byteBuffer.remaining());
                byteBuffer.put(this.f19827oOOoooOOoo);
                this.f19827oOOoooOOoo.limit(iLimit);
            }
            uploadDataSink.onReadSucceeded(false);
        }

        @Override // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink) {
            this.f19827oOOoooOOoo.position(0);
            uploadDataSink.onRewindSucceeded();
        }

        public oOoOoOoO(ByteBuffer byteBuffer) {
            this.f19827oOOoooOOoo = byteBuffer;
        }
    }

    /* renamed from: org.chromium.net.UploadDataProviders$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public static class C6808oOooOoOooO implements oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ File f19828oOooOoOooO;

        public C6808oOooOoOooO(File file) {
            this.f19828oOooOoOooO = file;
        }

        @Override // org.chromium.net.UploadDataProviders.oOOoooOOoo
        public FileChannel getChannel() {
            return new FileInputStream(this.f19828oOooOoOooO).getChannel();
        }
    }

    /* renamed from: org.chromium.net.UploadDataProviders$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C6809oOooooOooo implements oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ ParcelFileDescriptor f19829oOooOoOooO;

        public C6809oOooooOooo(ParcelFileDescriptor parcelFileDescriptor) {
            this.f19829oOooOoOooO = parcelFileDescriptor;
        }

        @Override // org.chromium.net.UploadDataProviders.oOOoooOOoo
        public FileChannel getChannel() throws IOException {
            if (this.f19829oOooOoOooO.getStatSize() != -1) {
                return new ParcelFileDescriptor.AutoCloseInputStream(this.f19829oOooOoOooO).getChannel();
            }
            this.f19829oOooOoOooO.close();
            throw new IllegalArgumentException("Not a file: " + this.f19829oOooOoOooO);
        }
    }

    private UploadDataProviders() {
    }

    public static UploadDataProvider create(File file) {
        return new O000oO000o(new C6808oOooOoOooO(file), null);
    }

    public static UploadDataProvider create(ParcelFileDescriptor parcelFileDescriptor) {
        return new O000oO000o(new C6809oOooooOooo(parcelFileDescriptor), null);
    }

    public static UploadDataProvider create(ByteBuffer byteBuffer) {
        return new oOoOoOoO(byteBuffer.slice(), null);
    }

    public static UploadDataProvider create(byte[] bArr, int i, int i2) {
        return new oOoOoOoO(ByteBuffer.wrap(bArr, i, i2).slice(), null);
    }

    public static UploadDataProvider create(byte[] bArr) {
        return create(bArr, 0, bArr.length);
    }
}
