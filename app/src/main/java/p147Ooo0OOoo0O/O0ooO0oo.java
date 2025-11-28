package p147Ooo0OOoo0O;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.ss.texturerender.TextureRenderKeys;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import p118Oo0oOOo0oO.EnumC1196oOooooOooo;
import p118Oo0oOOo0oO.O0O0oO0O0o;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p118Oo0oOOo0oO.O0Oo0O0Oo0;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p126OoO0OOoO0O.oOOoooOOoo;
import p127OoO0oOoO0o.OOo0OOo0;
import p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O;
import p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;
import p180o00OOo00OO.O00ooO00oo;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: Ooo0OƗOoo0OઘƗ.O0ooŵO0ooॷŵ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O0ooO0oo {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final O0O0oO0O0o f4269O00ooO00oo = O0O0oO0O0o.m2621O00ooO00oo("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", EnumC1196oOooooOooo.f3227O00ooO00oo);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final O0O0oO0O0o f4270O0O0oO0O0o = O0O0oO0O0o.m2620O000oO000o("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final O0O0oO0O0o f4271O0OOoO0OOo = AbstractC1340O0o0OO0o0O.f4259O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final O0O0oO0O0o f4272O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final O0O0oO0O0o f4273O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final Set f4274O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final InterfaceC1349oOooooOooo f4275O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final Set f4276O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final Queue f4277O0oO0O0oO0;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Oo0o0Oo0o0 f4278O000oO000o = Oo0o0Oo0o0.m3601oOooooOooo();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final List f4279oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC1233oOooooOooo f4280oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOOoooOOoo f4281oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final DisplayMetrics f4282oOooooOooo;

    /* renamed from: Ooo0OƗOoo0OઘƗ.O0ooŵO0ooॷŵ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC1349oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        void mo3577oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ */
        void mo3578oOooooOooo(oOOoooOOoo oooooooooo, Bitmap bitmap);
    }

    static {
        Boolean bool = Boolean.FALSE;
        f4272O0Oo0O0Oo0 = O0O0oO0O0o.m2621O00ooO00oo("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f4273O0OooO0Ooo = O0O0oO0O0o.m2621O00ooO00oo("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f4274O0o00O0o00 = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f4275O0o0OO0o0O = new oOooOoOooO();
        f4276O0o0oO0o0o = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f4277O0oO0O0oO0 = O0o00O0o00.m16107O00ooO00oo(0);
    }

    public O0ooO0oo(List list, DisplayMetrics displayMetrics, oOOoooOOoo oooooooooo, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        this.f4279oOOoooOOoo = list;
        this.f4282oOooooOooo = (DisplayMetrics) AbstractC6160O0OooO0Ooo.m16100O000oO000o(displayMetrics);
        this.f4281oOooOoOooO = (oOOoooOOoo) AbstractC6160O0OooO0Ooo.m16100O000oO000o(oooooooooo);
        this.f4280oOoOoOoO = (InterfaceC1233oOooooOooo) AbstractC6160O0OooO0Ooo.m16100O000oO000o(interfaceC1233oOooooOooo);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r1;
     */
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap m3551O0Oo0O0Oo0(p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO r5, android.graphics.BitmapFactory.Options r6, p147Ooo0OOoo0O.O0ooO0oo.InterfaceC1349oOooooOooo r7, p126OoO0OOoO0O.oOOoooOOoo r8) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto Lc
            r7.mo3577oOooOoOooO()
            r5.mo3612oOooooOooo()
        Lc:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = p147Ooo0OOoo0O.Ooo00Ooo00.m3631O0OOoO0OOo()
            r4.lock()
            android.graphics.Bitmap r5 = r5.mo3609oOOoooOOoo(r6)     // Catch: java.lang.IllegalArgumentException -> L25 java.lang.Throwable -> L47
        L1d:
            java.util.concurrent.locks.Lock r6 = p147Ooo0OOoo0O.Ooo00Ooo00.m3631O0OOoO0OOo()
            r6.unlock()
            return r5
        L25:
            r4 = move-exception
            java.io.IOException r1 = m3560OOo0OOo0(r4, r1, r2, r3, r6)     // Catch: java.lang.Throwable -> L47
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto L36
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L47
        L36:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L46
            r8.mo2833oOoOoOoO(r0)     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            r0 = 0
            r6.inBitmap = r0     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            android.graphics.Bitmap r5 = m3551O0Oo0O0Oo0(r5, r6, r7, r8)     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            goto L1d
        L45:
            throw r1     // Catch: java.lang.Throwable -> L47
        L46:
            throw r1     // Catch: java.lang.Throwable -> L47
        L47:
            r5 = move-exception
            java.util.concurrent.locks.Lock r6 = p147Ooo0OOoo0O.Ooo00Ooo00.m3631O0OOoO0OOo()
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p147Ooo0OOoo0O.O0ooO0oo.m3551O0Oo0O0Oo0(Ooo0OƗOoo0OઘƗ.Oo0oOƆOo0oOࡂƆ, android.graphics.BitmapFactory$Options, Ooo0OƗOoo0OઘƗ.O0ooŵO0ooॷŵ$oOoooĚoOoooюĚ, OoO0OƌOoO0Oҏƌ.oOOooşoOOooವş):android.graphics.Bitmap");
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static String m3552O0OooO0Ooo(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + TextureRenderKeys.KEY_IS_X + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static synchronized BitmapFactory.Options m3553O0o00O0o00() {
        BitmapFactory.Options options;
        Queue queue = f4277O0oO0O0oO0;
        synchronized (queue) {
            options = (BitmapFactory.Options) queue.poll();
        }
        if (options == null) {
            options = new BitmapFactory.Options();
            m3562Oo00oOo00o(options);
        }
        return options;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static int m3554O0o0OO0o0O(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static int[] m3555O0o0oO0o0o(InterfaceC1353Oo0oOOo0oO interfaceC1353Oo0oOOo0oO, BitmapFactory.Options options, InterfaceC1349oOooooOooo interfaceC1349oOooooOooo, oOOoooOOoo oooooooooo) {
        options.inJustDecodeBounds = true;
        m3551O0Oo0O0Oo0(interfaceC1353Oo0oOOo0oO, options, interfaceC1349oOooooOooo, oooooooooo);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static String m3556O0oO0O0oO0(BitmapFactory.Options options) {
        return m3552O0OooO0Ooo(options.inBitmap);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static boolean m3557O0oooO0ooo(BitmapFactory.Options options) {
        int i;
        int i2 = options.inTargetDensity;
        return i2 > 0 && (i = options.inDensity) > 0 && i2 != i;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static boolean m3558O0ooO0oo(int i) {
        return i == 90 || i == 270;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static void m3559OOOoOOOo(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        Log.v("Downsampler", "Decoded " + m3552O0OooO0Ooo(bitmap) + " from [" + i + TextureRenderKeys.KEY_IS_X + i2 + "] " + str + " with inBitmap " + m3556O0oO0O0oO0(options) + " for [" + i3 + TextureRenderKeys.KEY_IS_X + i4 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + O00ooO00oo.m16088oOooOoOooO(j));
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static IOException m3560OOo0OOo0(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m3556O0oO0O0oO0(options), illegalArgumentException);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static void m3561OOoOOOoO(BitmapFactory.Options options) {
        m3562Oo00oOo00o(options);
        Queue queue = f4277O0oO0O0oO0;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static void m3562Oo00oOo00o(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static int m3563Oo0OOOo0OO(double d) {
        return (int) (d + 0.5d);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static void m3564Oo0OoOo0Oo(BitmapFactory.Options options, oOOoooOOoo oooooooooo, int i, int i2) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = oooooooooo.mo2831O000oO000o(i, i2, config);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m3565oOoOoOoO(ImageHeaderParser.ImageType imageType, InterfaceC1353Oo0oOOo0oO interfaceC1353Oo0oOOo0oO, InterfaceC1349oOooooOooo interfaceC1349oOooooOooo, oOOoooOOoo oooooooooo, AbstractC1340O0o0OO0o0O abstractC1340O0o0OO0o0O, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) {
        int i6;
        int i7;
        int i8;
        int iFloor;
        int iFloor2;
        if (i2 <= 0 || i3 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i4 + TextureRenderKeys.KEY_IS_X + i5 + "]");
                return;
            }
            return;
        }
        if (m3558O0ooO0oo(i)) {
            i7 = i2;
            i6 = i3;
        } else {
            i6 = i2;
            i7 = i3;
        }
        float fMo3542oOooooOooo = abstractC1340O0o0OO0o0O.mo3542oOooooOooo(i6, i7, i4, i5);
        if (fMo3542oOooooOooo <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fMo3542oOooooOooo + " from: " + abstractC1340O0o0OO0o0O + ", source: [" + i2 + TextureRenderKeys.KEY_IS_X + i3 + "], target: [" + i4 + TextureRenderKeys.KEY_IS_X + i5 + "]");
        }
        AbstractC1340O0o0OO0o0O.O0O0oO0O0o o0O0oO0O0oMo3541oOooOoOooO = abstractC1340O0o0OO0o0O.mo3541oOooOoOooO(i6, i7, i4, i5);
        if (o0O0oO0O0oMo3541oOooOoOooO == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f = i6;
        float f2 = i7;
        int i9 = i6;
        int i10 = i7;
        int iM3563Oo0OOOo0OO = i9 / m3563Oo0OOOo0OO(fMo3542oOooooOooo * f);
        int iM3563Oo0OOOo0OO2 = i10 / m3563Oo0OOOo0OO(fMo3542oOooooOooo * f2);
        AbstractC1340O0o0OO0o0O.O0O0oO0O0o o0O0oO0O0o = AbstractC1340O0o0OO0o0O.O0O0oO0O0o.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(o0O0oO0O0oMo3541oOooOoOooO == o0O0oO0O0o ? Math.max(iM3563Oo0OOOo0OO, iM3563Oo0OOOo0OO2) : Math.min(iM3563Oo0OOOo0OO, iM3563Oo0OOOo0OO2)));
        if (o0O0oO0O0oMo3541oOooOoOooO == o0O0oO0O0o && iMax < 1.0f / fMo3542oOooooOooo) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            i8 = 0;
            iFloor = (int) Math.ceil(f / fMin);
            iFloor2 = (int) Math.ceil(f2 / fMin);
            int i11 = iMax / 8;
            if (i11 > 0) {
                iFloor /= i11;
                iFloor2 /= i11;
            }
        } else {
            i8 = 0;
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f3 = iMax;
                iFloor = (int) Math.floor(f / f3);
                iFloor2 = (int) Math.floor(f2 / f3);
            } else if (imageType.isWebp()) {
                float f4 = iMax;
                iFloor = Math.round(f / f4);
                iFloor2 = Math.round(f2 / f4);
            } else if (i9 % iMax == 0 && i10 % iMax == 0) {
                iFloor = i9 / iMax;
                iFloor2 = i10 / iMax;
            } else {
                int[] iArrM3555O0o0oO0o0o = m3555O0o0oO0o0o(interfaceC1353Oo0oOOo0oO, options, interfaceC1349oOooooOooo, oooooooooo);
                iFloor = iArrM3555O0o0oO0o0o[0];
                iFloor2 = iArrM3555O0o0oO0o0o[1];
            }
        }
        double dMo3542oOooooOooo = abstractC1340O0o0OO0o0O.mo3542oOooooOooo(iFloor, iFloor2, i4, i5);
        options.inTargetDensity = m3566oOooOoOooO(dMo3542oOooooOooo);
        options.inDensity = m3554O0o0OO0o0O(dMo3542oOooooOooo);
        if (m3557O0oooO0ooo(options)) {
            options.inScaled = true;
        } else {
            int i12 = i8;
            options.inTargetDensity = i12;
            options.inDensity = i12;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i2 + TextureRenderKeys.KEY_IS_X + i3 + "], degreesToRotate: " + i + ", target: [" + i4 + TextureRenderKeys.KEY_IS_X + i5 + "], power of two scaled: [" + iFloor + TextureRenderKeys.KEY_IS_X + iFloor2 + "], exact scale factor: " + fMo3542oOooooOooo + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + dMo3542oOooooOooo + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m3566oOooOoOooO(double d) {
        return m3563Oo0OOOo0OO((d / (r1 / r0)) * m3563Oo0OOOo0OO(m3554O0o0OO0o0O(d) * d));
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public OOo0OOo0 m3567O000oO000o(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        return m3575oOOoooOOoo(new InterfaceC1353Oo0oOOo0oO.oOoOoOoO(parcelFileDescriptor, this.f4279oOOoooOOoo, this.f4280oOoOoOoO), i, i2, o0OOoO0OOo, f4275O0o0OO0o0O);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public OOo0OOo0 m3568O00ooO00oo(InputStream inputStream, int i, int i2, O0OOoO0OOo o0OOoO0OOo, InterfaceC1349oOooooOooo interfaceC1349oOooooOooo) {
        return m3575oOOoooOOoo(new InterfaceC1353Oo0oOOo0oO.C1354oOooooOooo(inputStream, this.f4279oOOoooOOoo, this.f4280oOoOoOoO), i, i2, o0OOoO0OOo, interfaceC1349oOooooOooo);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public OOo0OOo0 m3569O0O0oO0O0o(ByteBuffer byteBuffer, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        return m3575oOOoooOOoo(new InterfaceC1353Oo0oOOo0oO.oOooOoOooO(byteBuffer, this.f4279oOOoooOOoo, this.f4280oOoOoOoO), i, i2, o0OOoO0OOo, f4275O0o0OO0o0O);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final Bitmap m3570O0OOoO0OOo(InterfaceC1353Oo0oOOo0oO interfaceC1353Oo0oOOo0oO, BitmapFactory.Options options, AbstractC1340O0o0OO0o0O abstractC1340O0o0OO0o0O, EnumC1196oOooooOooo enumC1196oOooooOooo, O0Oo0O0Oo0 o0Oo0O0Oo0, boolean z, int i, int i2, boolean z2, InterfaceC1349oOooooOooo interfaceC1349oOooooOooo) {
        int i3;
        String str;
        ColorSpace colorSpace;
        int i4;
        long jM16089oOooooOooo = O00ooO00oo.m16089oOooooOooo();
        int[] iArrM3555O0o0oO0o0o = m3555O0o0oO0o0o(interfaceC1353Oo0oOOo0oO, options, interfaceC1349oOooooOooo, this.f4281oOooOoOooO);
        int i5 = iArrM3555O0o0oO0o0o[0];
        int i6 = iArrM3555O0o0oO0o0o[1];
        String str2 = options.outMimeType;
        boolean z3 = (i5 == -1 || i6 == -1) ? false : z;
        int iMo3610oOoOoOoO = interfaceC1353Oo0oOOo0oO.mo3610oOoOoOoO();
        int iM3632O0Oo0O0Oo0 = Ooo00Ooo00.m3632O0Oo0O0Oo0(iMo3610oOoOoOoO);
        boolean zM3635O0o0OO0o0O = Ooo00Ooo00.m3635O0o0OO0o0O(iMo3610oOoOoOoO);
        int i7 = i;
        if (i7 != Integer.MIN_VALUE) {
            i3 = i2;
        } else if (m3558O0ooO0oo(iM3632O0Oo0O0Oo0)) {
            i3 = i2;
            i7 = i6;
        } else {
            i3 = i2;
            i7 = i5;
        }
        if (i3 == Integer.MIN_VALUE) {
            i3 = m3558O0ooO0oo(iM3632O0Oo0O0Oo0) ? i5 : i6;
        }
        ImageHeaderParser.ImageType imageTypeMo3608O000oO000o = interfaceC1353Oo0oOOo0oO.mo3608O000oO000o();
        m3565oOoOoOoO(imageTypeMo3608O000oO000o, interfaceC1353Oo0oOOo0oO, interfaceC1349oOooooOooo, this.f4281oOooOoOooO, abstractC1340O0o0OO0o0O, iM3632O0Oo0O0Oo0, i5, i6, i7, i3, options);
        int i8 = i7;
        int i9 = i3;
        m3576oOooooOooo(interfaceC1353Oo0oOOo0oO, enumC1196oOooooOooo, z3, zM3635O0o0OO0o0O, options, i8, i9);
        int i10 = Build.VERSION.SDK_INT;
        if (m3574Oo0o0Oo0o0(imageTypeMo3608O000oO000o)) {
            if (i5 < 0 || i6 < 0 || !z2) {
                float f = m3557O0oooO0ooo(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i11 = options.inSampleSize;
                float f2 = i11;
                int iCeil = (int) Math.ceil(i5 / f2);
                int iCeil2 = (int) Math.ceil(i6 / f2);
                int iRound = Math.round(iCeil * f);
                int iRound2 = Math.round(iCeil2 * f);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Calculated target [");
                    sb.append(iRound);
                    sb.append(TextureRenderKeys.KEY_IS_X);
                    sb.append(iRound2);
                    i4 = iRound;
                    sb.append("] for source [");
                    sb.append(i5);
                    sb.append(TextureRenderKeys.KEY_IS_X);
                    sb.append(i6);
                    sb.append("], sampleSize: ");
                    sb.append(i11);
                    sb.append(", targetDensity: ");
                    sb.append(options.inTargetDensity);
                    sb.append(", density: ");
                    sb.append(options.inDensity);
                    sb.append(", density multiplier: ");
                    sb.append(f);
                    Log.v(str, sb.toString());
                } else {
                    i4 = iRound;
                }
                i8 = i4;
                i9 = iRound2;
            } else {
                str = "Downsampler";
            }
            if (i8 > 0 && i9 > 0) {
                m3564Oo0OoOo0Oo(options, this.f4281oOooOoOooO, i8, i9);
            }
        } else {
            str = "Downsampler";
        }
        if (o0Oo0O0Oo0 != null) {
            if (i10 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((o0Oo0O0Oo0 == O0Oo0O0Oo0.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i10 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapM3551O0Oo0O0Oo0 = m3551O0Oo0O0Oo0(interfaceC1353Oo0oOOo0oO, options, interfaceC1349oOooooOooo, this.f4281oOooOoOooO);
        interfaceC1349oOooooOooo.mo3578oOooooOooo(this.f4281oOooOoOooO, bitmapM3551O0Oo0O0Oo0);
        if (Log.isLoggable(str, 2)) {
            m3559OOOoOOOo(i5, i6, str2, options, bitmapM3551O0Oo0O0Oo0, i, i2, jM16089oOooooOooo);
        }
        if (bitmapM3551O0Oo0O0Oo0 == null) {
            return null;
        }
        bitmapM3551O0Oo0O0Oo0.setDensity(this.f4282oOooooOooo.densityDpi);
        Bitmap bitmapM3636O0o0oO0o0o = Ooo00Ooo00.m3636O0o0oO0o0o(this.f4281oOooOoOooO, bitmapM3551O0Oo0O0Oo0, iMo3610oOoOoOoO);
        if (!bitmapM3551O0Oo0O0Oo0.equals(bitmapM3636O0o0oO0o0o)) {
            this.f4281oOooOoOooO.mo2833oOoOoOoO(bitmapM3551O0Oo0O0Oo0);
        }
        return bitmapM3636O0o0oO0o0o;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public boolean m3571O0oOOO0oOO(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m6791oOoOoOoO();
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean m3572O0oOoO0oOo(InputStream inputStream) {
        return true;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public boolean m3573O0oo0O0oo0(ByteBuffer byteBuffer) {
        return true;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final boolean m3574Oo0o0Oo0o0(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final OOo0OOo0 m3575oOOoooOOoo(InterfaceC1353Oo0oOOo0oO interfaceC1353Oo0oOOo0oO, int i, int i2, O0OOoO0OOo o0OOoO0OOo, InterfaceC1349oOooooOooo interfaceC1349oOooooOooo) {
        byte[] bArr = (byte[]) this.f4280oOoOoOoO.mo2864oOoOoOoO(65536, byte[].class);
        BitmapFactory.Options optionsM3553O0o00O0o00 = m3553O0o00O0o00();
        optionsM3553O0o00O0o00.inTempStorage = bArr;
        EnumC1196oOooooOooo enumC1196oOooooOooo = (EnumC1196oOooooOooo) o0OOoO0OOo.m2631oOoOoOoO(f4269O00ooO00oo);
        O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) o0OOoO0OOo.m2631oOoOoOoO(f4270O0O0oO0O0o);
        AbstractC1340O0o0OO0o0O abstractC1340O0o0OO0o0O = (AbstractC1340O0o0OO0o0O) o0OOoO0OOo.m2631oOoOoOoO(AbstractC1340O0o0OO0o0O.f4259O0OOoO0OOo);
        boolean zBooleanValue = ((Boolean) o0OOoO0OOo.m2631oOoOoOoO(f4272O0Oo0O0Oo0)).booleanValue();
        O0O0oO0O0o o0O0oO0O0o = f4273O0OooO0Ooo;
        try {
            return O00ooO00oo.m3534oOoOoOoO(m3570O0OOoO0OOo(interfaceC1353Oo0oOOo0oO, optionsM3553O0o00O0o00, abstractC1340O0o0OO0o0O, enumC1196oOooooOooo, o0Oo0O0Oo0, o0OOoO0OOo.m2631oOoOoOoO(o0O0oO0O0o) != null && ((Boolean) o0OOoO0OOo.m2631oOoOoOoO(o0O0oO0O0o)).booleanValue(), i, i2, zBooleanValue, interfaceC1349oOooooOooo), this.f4281oOooOoOooO);
        } finally {
            m3561OOoOOOoO(optionsM3553O0o00O0o00);
            this.f4280oOoOoOoO.put(bArr);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m3576oOooooOooo(InterfaceC1353Oo0oOOo0oO interfaceC1353Oo0oOOo0oO, EnumC1196oOooooOooo enumC1196oOooooOooo, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) {
        boolean zHasAlpha;
        if (this.f4278O000oO000o.m3603O0O0oO0O0o(i, i2, options, z, z2)) {
            return;
        }
        if (enumC1196oOooooOooo == EnumC1196oOooooOooo.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = interfaceC1353Oo0oOOo0oO.mo3608O000oO000o().hasAlpha();
        } catch (IOException e) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + enumC1196oOooooOooo, e);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.O0ooŵO0ooॷŵ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements InterfaceC1349oOooooOooo {
        @Override // p147Ooo0OOoo0O.O0ooO0oo.InterfaceC1349oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo3577oOooOoOooO() {
        }

        @Override // p147Ooo0OOoo0O.O0ooO0oo.InterfaceC1349oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void mo3578oOooooOooo(oOOoooOOoo oooooooooo, Bitmap bitmap) {
        }
    }
}
