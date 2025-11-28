package p180o00OOo00OO;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.UByte;

/* renamed from: o00OOƧo00OOਹƧ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6162oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final AtomicReference f16209oOooOoOooO = new AtomicReference();

    /* renamed from: o00OOƧo00OOਹƧ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static final class oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final byte[] f16212oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f16213oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f16214oOooooOooo;

        public oOooooOooo(byte[] bArr, int i, int i2) {
            this.f16212oOoOoOoO = bArr;
            this.f16213oOooOoOooO = i;
            this.f16214oOooooOooo = i2;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static byte[] m16136O000oO000o(ByteBuffer byteBuffer) {
        oOooooOooo ooooooooooM16140oOoOoOoO = m16140oOoOoOoO(byteBuffer);
        if (ooooooooooM16140oOoOoOoO != null && ooooooooooM16140oOoOoOoO.f16213oOooOoOooO == 0 && ooooooooooM16140oOoOoOoO.f16214oOooooOooo == ooooooooooM16140oOoOoOoO.f16212oOoOoOoO.length) {
            return byteBuffer.array();
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[byteBufferAsReadOnlyBuffer.limit()];
        m16139oOOoooOOoo(byteBufferAsReadOnlyBuffer);
        byteBufferAsReadOnlyBuffer.get(bArr);
        return bArr;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m16137O00ooO00oo(ByteBuffer byteBuffer, File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        m16139oOOoooOOoo(byteBuffer);
        FileChannel channel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (Throwable th) {
            th = th;
            randomAccessFile = null;
        }
        try {
            channel = randomAccessFile.getChannel();
            channel.write(byteBuffer);
            channel.force(false);
            channel.close();
            randomAccessFile.close();
            try {
                channel.close();
            } catch (IOException unused) {
            }
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
        } catch (Throwable th2) {
            th = th2;
            if (channel != null) {
                try {
                    channel.close();
                } catch (IOException unused3) {
                }
            }
            if (randomAccessFile == null) {
                throw th;
            }
            try {
                randomAccessFile.close();
                throw th;
            } catch (IOException unused4) {
                throw th;
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static InputStream m16138O0O0oO0O0o(ByteBuffer byteBuffer) {
        return new C0682oOooOoOooO(byteBuffer);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static ByteBuffer m16139oOOoooOOoo(ByteBuffer byteBuffer) {
        return (ByteBuffer) byteBuffer.position(0);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static oOooooOooo m16140oOoOoOoO(ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new oOooooOooo(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ByteBuffer m16141oOooOoOooO(File file) throws Throwable {
        Throwable th;
        RandomAccessFile randomAccessFile;
        FileChannel channel;
        FileChannel fileChannel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            }
            if (length == 0) {
                throw new IOException("File unsuitable for memory mapping");
            }
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                channel = randomAccessFile.getChannel();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                MappedByteBuffer mappedByteBufferLoad = channel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
                return mappedByteBufferLoad;
            } catch (Throwable th3) {
                th = th3;
                fileChannel = channel;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            randomAccessFile = null;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static ByteBuffer m16142oOooooOooo(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] bArr = (byte[]) f16209oOooOoOooO.getAndSet(null);
        if (bArr == null) {
            bArr = new byte[16384];
        }
        while (true) {
            int i = inputStream.read(bArr);
            if (i < 0) {
                f16209oOooOoOooO.set(bArr);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return m16139oOOoooOOoo(ByteBuffer.allocateDirect(byteArray.length).put(byteArray));
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    /* renamed from: o00OOƧo00OOਹƧ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static class C0682oOooOoOooO extends InputStream {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f16210O000oO000o = -1;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final ByteBuffer f16211oOOoooOOoo;

        public C0682oOooOoOooO(ByteBuffer byteBuffer) {
            this.f16211oOOoooOOoo = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f16211oOOoooOOoo.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i) {
            this.f16210O000oO000o = this.f16211oOOoooOOoo.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f16211oOOoooOOoo.hasRemaining()) {
                return this.f16211oOOoooOOoo.get() & UByte.MAX_VALUE;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            int i = this.f16210O000oO000o;
            if (i == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.f16211oOOoooOOoo.position(i);
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            if (!this.f16211oOOoooOOoo.hasRemaining()) {
                return -1L;
            }
            long jMin = Math.min(j, available());
            this.f16211oOOoooOOoo.position((int) (r0.position() + jMin));
            return jMin;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (!this.f16211oOOoooOOoo.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i2, available());
            this.f16211oOOoooOOoo.get(bArr, i, iMin);
            return iMin;
        }
    }
}
