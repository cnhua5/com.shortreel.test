package com.bumptech.glide.load;

import java.io.InputStream;
import java.nio.ByteBuffer;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;

/* loaded from: classes3.dex */
public interface ImageHeaderParser {

    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        ANIMATED_WEBP(true),
        AVIF(true),
        ANIMATED_AVIF(true),
        UNKNOWN(false);

        private final boolean hasAlpha;

        ImageType(boolean z) {
            this.hasAlpha = z;
        }

        public boolean hasAlpha() {
            return this.hasAlpha;
        }

        public boolean isWebp() {
            int i = oOooOoOooO.f8044oOooOoOooO[ordinal()];
            return i == 1 || i == 2 || i == 3;
        }
    }

    /* renamed from: com.bumptech.glide.load.ImageHeaderParser$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f8044oOooOoOooO;

        static {
            int[] iArr = new int[ImageType.values().length];
            f8044oOooOoOooO = iArr;
            try {
                iArr[ImageType.WEBP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8044oOooOoOooO[ImageType.WEBP_A.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8044oOooOoOooO[ImageType.ANIMATED_WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    ImageType mo3581O000oO000o(ByteBuffer byteBuffer);

    /* renamed from: O00ooťO00ooӂť */
    boolean mo3582O00ooO00oo(InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo);

    /* renamed from: oOOooşoOOooವş */
    boolean mo3583oOOoooOOoo(ByteBuffer byteBuffer, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo);

    /* renamed from: oOoOŞoOoO๓Ş */
    int mo3584oOoOoOoO(InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo);

    /* renamed from: oOooOęoOooOၑę */
    int mo3585oOooOoOooO(ByteBuffer byteBuffer, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo);

    /* renamed from: oOoooĚoOoooюĚ */
    ImageType mo3586oOooooOooo(InputStream inputStream);
}
