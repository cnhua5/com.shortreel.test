package com.facebook.imageutils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.Build;
import androidx.core.util.Pools;
import com.facebook.common.memory.DecodeBufferHelper;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010\u001eR!\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001c0$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010+R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010+¨\u0006."}, d2 = {"Lcom/facebook/imageutils/BitmapUtil;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "O0Oo0ũO0Oo0ಒũ", "(Landroid/graphics/Bitmap;)I", "Ljava/io/InputStream;", "inputStream", "Lcom/facebook/imageutils/ImageMetaData;", "oOOooşoOOooವş", "(Ljava/io/InputStream;)Lcom/facebook/imageutils/ImageMetaData;", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "O0O0oŦO0O0oࢼŦ", "(Landroid/graphics/Bitmap$Config;)I", "width", "height", "O0OOoŨO0OOoચŨ", "(IILandroid/graphics/Bitmap$Config;)I", "Landroid/graphics/Rect;", "outPadding", "Landroid/graphics/BitmapFactory$Options;", "options", "O000oŠO000o͗Š", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;", "Ljava/nio/ByteBuffer;", "oOoOŞoOoO๓Ş", "()Ljava/nio/ByteBuffer;", "byteBuffer", "", "O0o00ŬO0o00̹Ŭ", "(Ljava/nio/ByteBuffer;)V", "O0OooūO0Oooېū", "Landroidx/core/util/Pools$SynchronizedPool;", "oOoooĚoOoooюĚ", "Lkotlin/Lazy;", "O00ooťO00ooӂť", "()Landroidx/core/util/Pools$SynchronizedPool;", "DECODE_BUFFERS", "", "Z", "useDecodeBufferHelper", "fixDecodeDrmImageCrash", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBitmapUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapUtil.kt\ncom/facebook/imageutils/BitmapUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
/* loaded from: classes4.dex */
public final class BitmapUtil {

    /* renamed from: oOOooşoOOooವş, reason: from kotlin metadata */
    public static boolean fixDecodeDrmImageCrash;

    /* renamed from: oOoOŞoOoO๓Ş, reason: from kotlin metadata */
    public static boolean useDecodeBufferHelper;

    /* renamed from: oOooOęoOooOၑę */
    public static final BitmapUtil f9310oOooOoOooO = new BitmapUtil();

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public static final Lazy DECODE_BUFFERS = LazyKt.lazy(new Function0() { // from class: com.facebook.imageutils.oOooOęoOooOၑę
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BitmapUtil.m7862oOooooOooo();
        }
    });

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Bitmap.Config.RGB_565.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Bitmap.Config.RGBA_F16.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Bitmap.Config.RGBA_1010102.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Bitmap.Config.HARDWARE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private BitmapUtil() {
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static final int m7857O0O0oO0O0o(Bitmap.Config bitmapConfig) {
        switch (bitmapConfig == null ? -1 : WhenMappings.$EnumSwitchMapping$0[bitmapConfig.ordinal()]) {
            case 1:
                return 4;
            case 2:
                return 1;
            case 3:
            case 4:
                return 2;
            case 5:
                return 8;
            case 6:
            case 7:
                return 4;
            default:
                throw new UnsupportedOperationException("The provided Bitmap.Config is not supported");
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final int m7858O0OOoO0OOo(int width, int height, Bitmap.Config bitmapConfig) {
        if (width <= 0) {
            throw new IllegalArgumentException(("width must be > 0, width is: " + width).toString());
        }
        if (height <= 0) {
            throw new IllegalArgumentException(("height must be > 0, height is: " + height).toString());
        }
        int iM7857O0O0oO0O0o = m7857O0O0oO0O0o(bitmapConfig);
        int i = width * height * iM7857O0O0oO0O0o;
        if (i > 0) {
            return i;
        }
        throw new IllegalStateException(("size must be > 0: size: " + i + ", width: " + width + ", height: " + height + ", pixelSize: " + iM7857O0O0oO0O0o).toString());
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final int m7859O0Oo0O0Oo0(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        try {
            return bitmap.getAllocationByteCount();
        } catch (NullPointerException unused) {
            return bitmap.getByteCount();
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public static final ImageMetaData m7860oOOoooOOoo(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalStateException("Required value was null.");
        }
        BitmapUtil bitmapUtil = f9310oOooOoOooO;
        ByteBuffer byteBufferM7865O0OooO0Ooo = bitmapUtil.m7865O0OooO0Ooo();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            options.inTempStorage = byteBufferM7865O0OooO0Ooo.array();
            bitmapUtil.m7863O000oO000o(inputStream, null, options);
            ImageMetaData imageMetaData = new ImageMetaData(options.outWidth, options.outHeight, Build.VERSION.SDK_INT >= 26 ? options.outColorSpace : null);
            bitmapUtil.m7866O0o00O0o00(byteBufferM7865O0OooO0Ooo);
            return imageMetaData;
        } catch (Throwable th) {
            f9310oOooOoOooO.m7866O0o00O0o00(byteBufferM7865O0OooO0Ooo);
            throw th;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static final Pools.SynchronizedPool m7862oOooooOooo() {
        return new Pools.SynchronizedPool(12);
    }

    /* renamed from: O000oŠO000o͗Š */
    public final Bitmap m7863O000oO000o(InputStream inputStream, Rect outPadding, BitmapFactory.Options options) {
        if (!fixDecodeDrmImageCrash) {
            return BitmapFactory.decodeStream(inputStream, outPadding, options);
        }
        try {
            return BitmapFactory.decodeStream(inputStream, outPadding, options);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public final Pools.SynchronizedPool m7864O00ooO00oo() {
        return (Pools.SynchronizedPool) DECODE_BUFFERS.getValue();
    }

    /* renamed from: O0OooūO0Oooېū */
    public final ByteBuffer m7865O0OooO0Ooo() {
        ByteBuffer byteBufferM7867oOoOoOoO = m7867oOoOoOoO();
        if (byteBufferM7867oOoOoOoO != null) {
            return byteBufferM7867oOoOoOoO;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(DecodeBufferHelper.m7181oOoOoOoO());
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "allocate(...)");
        return byteBufferAllocate;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final void m7866O0o00O0o00(ByteBuffer byteBuffer) {
        if (useDecodeBufferHelper) {
            return;
        }
        m7864O00ooO00oo().release(byteBuffer);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final ByteBuffer m7867oOoOoOoO() {
        return useDecodeBufferHelper ? DecodeBufferHelper.f8524oOooOoOooO.acquire() : (ByteBuffer) m7864O00ooO00oo().acquire();
    }
}
