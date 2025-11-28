package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import androidx.core.view.InputDeviceCompat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.ss.ttvideoengine.model.VideoRef;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import kotlin.UByte;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* loaded from: classes3.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final byte[] f8096oOooOoOooO = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final byte[] f8097oOooooOooo = "MPF".getBytes(Charset.forName("UTF-8"));

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int[] f8095oOoOoOoO = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public interface Reader {

        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            public EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        int getUInt16();

        short getUInt8();

        int read(byte[] bArr, int i);

        long skip(long j);
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements Reader {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final InputStream f8098oOooOoOooO;

        public oOoOoOoO(InputStream inputStream) {
            this.f8098oOooOoOooO = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int getUInt16() {
            return (getUInt8() << 8) | getUInt8();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short getUInt8() throws IOException {
            int i = this.f8098oOooOoOooO.read();
            if (i != -1) {
                return (short) i;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int read(byte[] bArr, int i) throws Reader.EndOfFileException {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f8098oOooOoOooO.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 == 0 && i3 == -1) {
                throw new Reader.EndOfFileException();
            }
            return i2;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long jSkip = this.f8098oOooOoOooO.skip(j2);
                if (jSkip <= 0) {
                    if (this.f8098oOooOoOooO.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j2 -= jSkip;
            }
            return j - j2;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements Reader {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final ByteBuffer f8099oOooOoOooO;

        public oOooOoOooO(ByteBuffer byteBuffer) {
            this.f8099oOooOoOooO = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int getUInt16() {
            return (getUInt8() << 8) | getUInt8();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short getUInt8() throws Reader.EndOfFileException {
            if (this.f8099oOooOoOooO.remaining() >= 1) {
                return (short) (this.f8099oOooOoOooO.get() & UByte.MAX_VALUE);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int read(byte[] bArr, int i) {
            int iMin = Math.min(i, this.f8099oOooOoOooO.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.f8099oOooOoOooO.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j) {
            int iMin = (int) Math.min(this.f8099oOooOoOooO.remaining(), j);
            ByteBuffer byteBuffer = this.f8099oOooOoOooO;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C2754oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final ByteBuffer f8100oOooOoOooO;

        public C2754oOooooOooo(byte[] bArr, int i) {
            this.f8100oOooOoOooO = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public void m6839O000oO000o(ByteOrder byteOrder) {
            this.f8100oOooOoOooO.order(byteOrder);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int m6840oOOoooOOoo() {
            return this.f8100oOooOoOooO.remaining();
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final boolean m6841oOoOoOoO(int i, int i2) {
            return this.f8100oOooOoOooO.remaining() - i >= i2;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public short m6842oOooOoOooO(int i) {
            if (m6841oOoOoOoO(i, 2)) {
                return this.f8100oOooOoOooO.getShort(i);
            }
            return (short) -1;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int m6843oOooooOooo(int i) {
            if (m6841oOoOoOoO(i, 4)) {
                return this.f8100oOooOoOooO.getInt(i);
            }
            return -1;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m6825O0O0oO0O0o(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static boolean m6826O0OooO0Ooo(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static int m6827O0ooO0oo(C2754oOooooOooo c2754oOooooOooo) {
        ByteOrder byteOrder;
        short sM6842oOooOoOooO = c2754oOooooOooo.m6842oOooOoOooO(6);
        if (sM6842oOooOoOooO != 18761) {
            if (sM6842oOooOoOooO != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) sM6842oOooOoOooO));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        c2754oOooooOooo.m6839O000oO000o(byteOrder);
        int iM6843oOooooOooo = c2754oOooooOooo.m6843oOooooOooo(10) + 6;
        short sM6842oOooOoOooO2 = c2754oOooooOooo.m6842oOooOoOooO(iM6843oOooooOooo);
        for (int i = 0; i < sM6842oOooOoOooO2; i++) {
            int iM6825O0O0oO0O0o = m6825O0O0oO0O0o(iM6843oOooooOooo, i);
            short sM6842oOooOoOooO3 = c2754oOooooOooo.m6842oOooOoOooO(iM6825O0O0oO0O0o);
            if (sM6842oOooOoOooO3 == 274) {
                short sM6842oOooOoOooO4 = c2754oOooooOooo.m6842oOooOoOooO(iM6825O0O0oO0O0o + 2);
                if (sM6842oOooOoOooO4 >= 1 && sM6842oOooOoOooO4 <= 12) {
                    int iM6843oOooooOooo2 = c2754oOooooOooo.m6843oOooooOooo(iM6825O0O0oO0O0o + 4);
                    if (iM6843oOooooOooo2 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i + " tagType=" + ((int) sM6842oOooOoOooO3) + " formatCode=" + ((int) sM6842oOooOoOooO4) + " componentCount=" + iM6843oOooooOooo2);
                        }
                        int i2 = iM6843oOooooOooo2 + f8095oOoOoOoO[sM6842oOooOoOooO4];
                        if (i2 <= 4) {
                            int i3 = iM6825O0O0oO0O0o + 8;
                            if (i3 >= 0 && i3 <= c2754oOooooOooo.m6840oOOoooOOoo()) {
                                if (i2 >= 0 && i2 + i3 <= c2754oOooooOooo.m6840oOOoooOOoo()) {
                                    return c2754oOooooOooo.m6842oOooOoOooO(i3);
                                }
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) sM6842oOooOoOooO3));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) sM6842oOooOoOooO3));
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) sM6842oOooOoOooO4));
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Negative tiff component count");
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) sM6842oOooOoOooO4));
                }
            }
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: O000oŠO000o͗Š */
    public ImageHeaderParser.ImageType mo3581O000oO000o(ByteBuffer byteBuffer) {
        return m6829O0Oo0O0Oo0(new oOooOoOooO((ByteBuffer) AbstractC6160O0OooO0Ooo.m16100O000oO000o(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: O00ooťO00ooӂť */
    public boolean mo3582O00ooO00oo(InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        return m6831O0o0OO0o0O(new oOoOoOoO((InputStream) AbstractC6160O0OooO0Ooo.m16100O000oO000o(inputStream)), (InterfaceC1233oOooooOooo) AbstractC6160O0OooO0Ooo.m16100O000oO000o(interfaceC1233oOooooOooo));
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int m6828O0OOoO0OOo(Reader reader, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        try {
            int uInt16 = reader.getUInt16();
            if (!m6826O0OooO0Ooo(uInt16)) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + uInt16);
                }
                return -1;
            }
            int iM6835O0oOoO0oOo = m6835O0oOoO0oOo(reader);
            if (iM6835O0oOoO0oOo == -1) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) interfaceC1233oOooooOooo.mo2864oOoOoOoO(iM6835O0oOoO0oOo, byte[].class);
            try {
                return m6837O0oooO0ooo(reader, bArr, iM6835O0oOoO0oOo);
            } finally {
                interfaceC1233oOooooOooo.put(bArr);
            }
        } catch (Reader.EndOfFileException unused) {
            return -1;
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final ImageHeaderParser.ImageType m6829O0Oo0O0Oo0(Reader reader) {
        try {
            int uInt16 = reader.getUInt16();
            if (uInt16 == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int uInt8 = (uInt16 << 8) | reader.getUInt8();
            if (uInt8 == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int uInt82 = (uInt8 << 8) | reader.getUInt8();
            if (uInt82 == -1991225785) {
                reader.skip(21L);
                try {
                    return reader.getUInt8() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (uInt82 != 1380533830) {
                return m6838OOOoOOOo(reader, uInt82);
            }
            reader.skip(4L);
            if (((reader.getUInt16() << 16) | reader.getUInt16()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int uInt162 = (reader.getUInt16() << 16) | reader.getUInt16();
            if ((uInt162 & InputDeviceCompat.SOURCE_ANY) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i = uInt162 & 255;
            if (i == 88) {
                reader.skip(4L);
                short uInt83 = reader.getUInt8();
                return (uInt83 & 2) != 0 ? ImageHeaderParser.ImageType.ANIMATED_WEBP : (uInt83 & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            if (i != 76) {
                return ImageHeaderParser.ImageType.WEBP;
            }
            reader.skip(4L);
            return (reader.getUInt8() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final boolean m6830O0o00O0o00(byte[] bArr, int i) {
        return m6833O0oO0O0oO0(bArr, i, f8096oOooOoOooO);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final boolean m6831O0o0OO0o0O(Reader reader, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        if (m6829O0Oo0O0Oo0(reader) != ImageHeaderParser.ImageType.JPEG) {
            return false;
        }
        int iM6834O0oOOO0oOO = m6834O0oOOO0oOO(reader);
        while (iM6834O0oOOO0oOO > 0) {
            byte[] bArr = (byte[]) interfaceC1233oOooooOooo.mo2864oOoOoOoO(iM6834O0oOOO0oOO, byte[].class);
            try {
                if (m6832O0o0oO0o0o(reader, bArr, iM6834O0oOOO0oOO)) {
                    interfaceC1233oOooooOooo.put(bArr);
                    return true;
                }
                interfaceC1233oOooooOooo.put(bArr);
                iM6834O0oOOO0oOO = m6834O0oOOO0oOO(reader);
            } catch (Throwable th) {
                interfaceC1233oOooooOooo.put(bArr);
                throw th;
            }
        }
        if (Log.isLoggable("DfltImageHeaderParser", 2)) {
            Log.v("DfltImageHeaderParser", "hasMpf: Failed to parse APP2 segment length, or no APP2 segment with MPF metadata not found");
        }
        return false;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final boolean m6832O0o0oO0o0o(Reader reader, byte[] bArr, int i) {
        int i2 = reader.read(bArr, i);
        if (i2 == i) {
            return m6833O0oO0O0oO0(bArr, i, f8097oOooooOooo);
        }
        if (!Log.isLoggable("DfltImageHeaderParser", 3)) {
            return false;
        }
        Log.d("DfltImageHeaderParser", "Unable to read APP2 segment data, length: " + i + ", actually read: " + i2);
        return false;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final boolean m6833O0oO0O0oO0(byte[] bArr, int i, byte[] bArr2) {
        boolean z = (bArr == null || bArr2 == null || i <= bArr2.length) ? false : true;
        if (z) {
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
            }
        }
        return z;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final int m6834O0oOOO0oOO(Reader reader) {
        return m6836O0oo0O0oo0(reader, VideoRef.VALUE_VIDEO_REF_FULL_SCREEN_STRATEGY);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final int m6835O0oOoO0oOo(Reader reader) {
        return m6836O0oo0O0oo0(reader, VideoRef.VALUE_VIDEO_REF_PEAK);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final int m6836O0oo0O0oo0(Reader reader, int i) {
        short uInt8;
        int uInt16;
        long j;
        long jSkip;
        do {
            short uInt82 = reader.getUInt8();
            if (uInt82 != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) uInt82));
                }
                return -1;
            }
            uInt8 = reader.getUInt8();
            if (uInt8 == 218) {
                return -1;
            }
            if (uInt8 == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in " + i + " segment");
                }
                return -1;
            }
            uInt16 = reader.getUInt16() - 2;
            if (uInt8 == i) {
                return uInt16;
            }
            j = uInt16;
            jSkip = reader.skip(j);
        } while (jSkip == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) uInt8) + ", wanted to skip: " + uInt16 + ", but actually skipped: " + jSkip);
        }
        return -1;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final int m6837O0oooO0ooo(Reader reader, byte[] bArr, int i) {
        int i2 = reader.read(bArr, i);
        if (i2 == i) {
            if (m6830O0o00O0o00(bArr, i)) {
                return m6827O0ooO0oo(new C2754oOooooOooo(bArr, i));
            }
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + i2);
        }
        return -1;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final ImageHeaderParser.ImageType m6838OOOoOOOo(Reader reader, int i) {
        if (((reader.getUInt16() << 16) | reader.getUInt16()) != 1718909296) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int uInt16 = (reader.getUInt16() << 16) | reader.getUInt16();
        if (uInt16 == 1635150195) {
            return ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        int i2 = 0;
        boolean z = uInt16 == 1635150182;
        reader.skip(4L);
        int i3 = i - 16;
        if (i3 % 4 == 0) {
            while (i2 < 5 && i3 > 0) {
                int uInt162 = (reader.getUInt16() << 16) | reader.getUInt16();
                if (uInt162 == 1635150195) {
                    return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                if (uInt162 == 1635150182) {
                    z = true;
                }
                i2++;
                i3 -= 4;
            }
        }
        return z ? ImageHeaderParser.ImageType.AVIF : ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: oOOooşoOOooವş */
    public boolean mo3583oOOoooOOoo(ByteBuffer byteBuffer, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        return m6831O0o0OO0o0O(new oOooOoOooO((ByteBuffer) AbstractC6160O0OooO0Ooo.m16100O000oO000o(byteBuffer)), (InterfaceC1233oOooooOooo) AbstractC6160O0OooO0Ooo.m16100O000oO000o(interfaceC1233oOooooOooo));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: oOoOŞoOoO๓Ş */
    public int mo3584oOoOoOoO(InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        return m6828O0OOoO0OOo(new oOoOoOoO((InputStream) AbstractC6160O0OooO0Ooo.m16100O000oO000o(inputStream)), (InterfaceC1233oOooooOooo) AbstractC6160O0OooO0Ooo.m16100O000oO000o(interfaceC1233oOooooOooo));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: oOooOęoOooOၑę */
    public int mo3585oOooOoOooO(ByteBuffer byteBuffer, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        return m6828O0OOoO0OOo(new oOooOoOooO((ByteBuffer) AbstractC6160O0OooO0Ooo.m16100O000oO000o(byteBuffer)), (InterfaceC1233oOooooOooo) AbstractC6160O0OooO0Ooo.m16100O000oO000o(interfaceC1233oOooooOooo));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: oOoooĚoOoooюĚ */
    public ImageHeaderParser.ImageType mo3586oOooooOooo(InputStream inputStream) {
        return m6829O0Oo0O0Oo0(new oOoOoOoO((InputStream) AbstractC6160O0OooO0Ooo.m16100O000oO000o(inputStream)));
    }
}
