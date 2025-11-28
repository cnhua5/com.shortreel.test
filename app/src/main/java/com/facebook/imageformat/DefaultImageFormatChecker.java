package com.facebook.imageformat;

import com.facebook.imageformat.ImageFormat;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p241oO0O0oO0O0.oOoOoOoO;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/facebook/imageformat/DefaultImageFormatChecker;", "Lcom/facebook/imageformat/ImageFormat$FormatChecker;", "<init>", "()V", "", "headerBytes", "", "headerSize", "Lcom/facebook/imageformat/ImageFormat;", "oOooOęoOooOၑę", "([BI)Lcom/facebook/imageformat/ImageFormat;", "I", "oOoooĚoOoooюĚ", "()I", "Companion", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DefaultImageFormatChecker implements ImageFormat.FormatChecker {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final int f8932O000oO000o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final byte[] f8935O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final int f8936O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final byte[] f8937O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final int f8938O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final byte[] f8939O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final byte[][] f8940O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final byte[] f8941O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static final byte[] f8942O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static final int f8943O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static final byte[] f8944O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static final byte[] f8945O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static final byte[] f8946O0ooO0oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final byte[] f8947oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int f8948oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final byte[] f8949oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final int headerSize;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final byte[] f8933O00ooO00oo = ImageFormatCheckerUtils.m7523oOooOoOooO("GIF87a");

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final byte[] f8934O0O0oO0O0o = ImageFormatCheckerUtils.m7523oOooOoOooO("GIF89a");

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0011\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001bR\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010#\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001eR\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001bR\u0014\u0010%\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001eR\u0014\u0010&\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001bR\u0014\u0010'\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001eR\u0014\u0010(\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001bR\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001eR\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\u001bR\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001eR\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u001eR\u0014\u00100\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\u001bR\u0014\u00101\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u001eR\u0014\u00102\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010\u001bR\u0014\u00103\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u001eR\u0014\u00104\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\u001eR\u0014\u00105\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u0010\u001b¨\u00066"}, d2 = {"Lcom/facebook/imageformat/DefaultImageFormatChecker$Companion;", "", "<init>", "()V", "", "imageHeaderBytes", "", "headerSize", "Lcom/facebook/imageformat/ImageFormat;", "O0o0OŮO0o0OࢎŮ", "([BI)Lcom/facebook/imageformat/ImageFormat;", "", "OOOoźOOOoօź", "([BI)Z", "OOo0ŻOOo0૭Ż", "O0oo0ŴO0oo0ဉŴ", "O0oOOŲO0oOOࢲŲ", "O0oooŷO0oooـŷ", "O0ooŵO0ooॷŵ", "O0oOoųO0oOoৈų", "headerBytes", "O0oO0űO0oO0ƙű", "O0o0oůO0o0oͻů", "bytes", "O0o00ŬO0o00̹Ŭ", "([B)I", "SIMPLE_WEBP_HEADER_LENGTH", "I", "EXTENDED_WEBP_HEADER_LENGTH", "JPEG_HEADER", "[B", "JPEG_HEADER_LENGTH", "PNG_HEADER", "PNG_HEADER_LENGTH", "GIF_HEADER_87A", "GIF_HEADER_89A", "GIF_HEADER_LENGTH", "BMP_HEADER", "BMP_HEADER_LENGTH", "ICO_HEADER", "ICO_HEADER_LENGTH", "HEIF_HEADER_PREFIX", "", "HEIF_HEADER_SUFFIXES", "[[B", "HEIF_HEADER_LENGTH", "DNG_HEADER_II", "DNG_HEADER_MM", "DNG_HEADER_LENGTH", "BINARY_XML_HEADER", "BINARY_XML_HEADER_LENGTH", "AVIF_HEADER_PREFIX", "AVIF_HEADER_SUFFIX", "AVIF_HEADER_LENGTH", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDefaultImageFormatChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultImageFormatChecker.kt\ncom/facebook/imageformat/DefaultImageFormatChecker$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,354:1\n12511#2,2:355\n*S KotlinDebug\n*F\n+ 1 DefaultImageFormatChecker.kt\ncom/facebook/imageformat/DefaultImageFormatChecker$Companion\n*L\n259#1:355,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public final int m7497O0o00O0o00(byte[] bytes) {
            if (bytes.length < 4) {
                return -1;
            }
            return (bytes[3] & UByte.MAX_VALUE) | ((bytes[0] & UByte.MAX_VALUE) << 24) | ((bytes[1] & UByte.MAX_VALUE) << 16) | ((bytes[2] & UByte.MAX_VALUE) << 8);
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public final ImageFormat m7498O0o0OO0o0O(byte[] imageHeaderBytes, int headerSize) {
            if (oOoOoOoO.m17873O0OOoO0OOo(imageHeaderBytes, 0, headerSize)) {
                return oOoOoOoO.m17872O0O0oO0O0o(imageHeaderBytes, 0) ? DefaultImageFormats.WEBP_SIMPLE : oOoOoOoO.m17871O00ooO00oo(imageHeaderBytes, 0) ? DefaultImageFormats.WEBP_LOSSLESS : oOoOoOoO.m17877oOoOoOoO(imageHeaderBytes, 0, headerSize) ? oOoOoOoO.m17879oOooooOooo(imageHeaderBytes, 0) ? DefaultImageFormats.WEBP_ANIMATED : oOoOoOoO.m17876oOOoooOOoo(imageHeaderBytes, 0) ? DefaultImageFormats.WEBP_EXTENDED_WITH_ALPHA : DefaultImageFormats.WEBP_EXTENDED : ImageFormat.f8967oOoOoOoO;
            }
            throw new IllegalStateException("Check failed.");
        }

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public final boolean m7499O0o0oO0o0o(byte[] imageHeaderBytes, int headerSize) {
            if (headerSize >= 12 && m7497O0o00O0o00(imageHeaderBytes) >= 8 && ImageFormatCheckerUtils.m7524oOooooOooo(imageHeaderBytes, DefaultImageFormatChecker.f8946O0ooO0oo, 4)) {
                return ImageFormatCheckerUtils.m7524oOooooOooo(imageHeaderBytes, DefaultImageFormatChecker.f8945O0oooO0ooo, 8);
            }
            return false;
        }

        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
        public final boolean m7500O0oO0O0oO0(byte[] headerBytes, int headerSize) {
            return headerSize >= 4 && ImageFormatCheckerUtils.m7522oOoOoOoO(headerBytes, DefaultImageFormatChecker.f8944O0oo0O0oo0);
        }

        /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
        public final boolean m7501O0oOOO0oOO(byte[] imageHeaderBytes, int headerSize) {
            if (headerSize < DefaultImageFormatChecker.f8935O0OOoO0OOo.length) {
                return false;
            }
            return ImageFormatCheckerUtils.m7522oOoOoOoO(imageHeaderBytes, DefaultImageFormatChecker.f8935O0OOoO0OOo);
        }

        /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
        public final boolean m7502O0oOoO0oOo(byte[] imageHeaderBytes, int headerSize) {
            if (headerSize >= DefaultImageFormatChecker.f8943O0oOoO0oOo) {
                return ImageFormatCheckerUtils.m7522oOoOoOoO(imageHeaderBytes, DefaultImageFormatChecker.f8941O0oO0O0oO0) || ImageFormatCheckerUtils.m7522oOoOoOoO(imageHeaderBytes, DefaultImageFormatChecker.f8942O0oOOO0oOO);
            }
            return false;
        }

        /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
        public final boolean m7503O0oo0O0oo0(byte[] imageHeaderBytes, int headerSize) {
            if (headerSize < 6) {
                return false;
            }
            return ImageFormatCheckerUtils.m7522oOoOoOoO(imageHeaderBytes, DefaultImageFormatChecker.f8933O00ooO00oo) || ImageFormatCheckerUtils.m7522oOoOoOoO(imageHeaderBytes, DefaultImageFormatChecker.f8934O0O0oO0O0o);
        }

        /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
        public final boolean m7504O0oooO0ooo(byte[] imageHeaderBytes, int headerSize) {
            if (headerSize < DefaultImageFormatChecker.f8937O0OooO0Ooo.length) {
                return false;
            }
            return ImageFormatCheckerUtils.m7522oOoOoOoO(imageHeaderBytes, DefaultImageFormatChecker.f8937O0OooO0Ooo);
        }

        /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
        public final boolean m7505O0ooO0oo(byte[] imageHeaderBytes, int headerSize) {
            if (headerSize < 12 || imageHeaderBytes[3] < 8 || !ImageFormatCheckerUtils.m7524oOooooOooo(imageHeaderBytes, DefaultImageFormatChecker.f8939O0o0OO0o0O, 4)) {
                return false;
            }
            for (byte[] bArr : DefaultImageFormatChecker.f8940O0o0oO0o0o) {
                if (ImageFormatCheckerUtils.m7524oOooooOooo(imageHeaderBytes, bArr, 8)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
        public final boolean m7506OOOoOOOo(byte[] imageHeaderBytes, int headerSize) {
            return headerSize >= DefaultImageFormatChecker.f8949oOooooOooo.length && ImageFormatCheckerUtils.m7522oOoOoOoO(imageHeaderBytes, DefaultImageFormatChecker.f8949oOooooOooo);
        }

        /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
        public final boolean m7507OOo0OOo0(byte[] imageHeaderBytes, int headerSize) {
            return headerSize >= DefaultImageFormatChecker.f8947oOOoooOOoo.length && ImageFormatCheckerUtils.m7522oOoOoOoO(imageHeaderBytes, DefaultImageFormatChecker.f8947oOOoooOOoo);
        }

        private Companion() {
        }
    }

    static {
        byte[] bArr = {-1, -40, -1};
        f8949oOooooOooo = bArr;
        f8948oOoOoOoO = bArr.length;
        byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
        f8947oOOoooOOoo = bArr2;
        f8932O000oO000o = bArr2.length;
        byte[] bArrM7523oOooOoOooO = ImageFormatCheckerUtils.m7523oOooOoOooO("BM");
        f8935O0OOoO0OOo = bArrM7523oOooOoOooO;
        f8936O0Oo0O0Oo0 = bArrM7523oOooOoOooO.length;
        byte[] bArr3 = {0, 0, 1, 0};
        f8937O0OooO0Ooo = bArr3;
        f8938O0o00O0o00 = bArr3.length;
        f8939O0o0OO0o0O = ImageFormatCheckerUtils.m7523oOooOoOooO("ftyp");
        f8940O0o0oO0o0o = new byte[][]{ImageFormatCheckerUtils.m7523oOooOoOooO("heic"), ImageFormatCheckerUtils.m7523oOooOoOooO("heix"), ImageFormatCheckerUtils.m7523oOooOoOooO("hevc"), ImageFormatCheckerUtils.m7523oOooOoOooO("hevx"), ImageFormatCheckerUtils.m7523oOooOoOooO("mif1"), ImageFormatCheckerUtils.m7523oOooOoOooO("msf1")};
        byte[] bArr4 = {73, 73, 42, 0};
        f8941O0oO0O0oO0 = bArr4;
        f8942O0oOOO0oOO = new byte[]{77, 77, 0, 42};
        f8943O0oOoO0oOo = bArr4.length;
        f8944O0oo0O0oo0 = new byte[]{3, 0, 8, 0};
        f8946O0ooO0oo = ImageFormatCheckerUtils.m7523oOooOoOooO("ftyp");
        f8945O0oooO0ooo = ImageFormatCheckerUtils.m7523oOooOoOooO("avif");
    }

    public DefaultImageFormatChecker() {
        Object objMaxOrNull = ArraysKt.maxOrNull(new Integer[]{21, 20, Integer.valueOf(f8948oOoOoOoO), Integer.valueOf(f8932O000oO000o), 6, Integer.valueOf(f8936O0Oo0O0Oo0), Integer.valueOf(f8938O0o00O0o00), 12, 4, 12});
        if (objMaxOrNull == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.headerSize = ((Number) objMaxOrNull).intValue();
    }

    @Override // com.facebook.imageformat.ImageFormat.FormatChecker
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public ImageFormat mo7485oOooOoOooO(byte[] headerBytes, int headerSize) {
        Intrinsics.checkNotNullParameter(headerBytes, "headerBytes");
        if (oOoOoOoO.m17873O0OOoO0OOo(headerBytes, 0, headerSize)) {
            return INSTANCE.m7498O0o0OO0o0O(headerBytes, headerSize);
        }
        Companion companion = INSTANCE;
        return companion.m7506OOOoOOOo(headerBytes, headerSize) ? DefaultImageFormats.JPEG : companion.m7507OOo0OOo0(headerBytes, headerSize) ? DefaultImageFormats.PNG : companion.m7503O0oo0O0oo0(headerBytes, headerSize) ? DefaultImageFormats.GIF : companion.m7501O0oOOO0oOO(headerBytes, headerSize) ? DefaultImageFormats.BMP : companion.m7504O0oooO0ooo(headerBytes, headerSize) ? DefaultImageFormats.ICO : companion.m7499O0o0oO0o0o(headerBytes, headerSize) ? DefaultImageFormats.AVIF : companion.m7505O0ooO0oo(headerBytes, headerSize) ? DefaultImageFormats.HEIF : companion.m7500O0oO0O0oO0(headerBytes, headerSize) ? DefaultImageFormats.BINARY_XML : companion.m7502O0oOoO0oOo(headerBytes, headerSize) ? DefaultImageFormats.DNG : ImageFormat.f8967oOoOoOoO;
    }

    @Override // com.facebook.imageformat.ImageFormat.FormatChecker
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from getter */
    public int getHeaderSize() {
        return this.headerSize;
    }
}
