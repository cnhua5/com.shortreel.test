package p147Ooo0OOoo0O;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Gainmap;
import android.graphics.Paint;
import android.os.Build;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import p147Ooo0OOoo0O.Oo0OOOo0OO;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;
import p180o00OOo00OO.O000oO000o;

/* renamed from: Ooo0OƗOoo0OઘƗ.Oo0OOƂOo0OOஐƂ */
/* loaded from: classes3.dex */
public abstract class Oo0OOOo0OO {

    /* renamed from: Ooo0OƗOoo0OઘƗ.Oo0OOƂOo0OOஐƂ$oOooOęoOooOၑę */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public static final ColorMatrixColorFilter f4286oOooOoOooO = new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f});

        /* renamed from: oOooOęoOooOၑę */
        public static Gainmap m3594oOooOoOooO(Gainmap gainmap) {
            Bitmap gainmapContents = gainmap.getGainmapContents();
            if (gainmapContents.getConfig() != Bitmap.Config.ALPHA_8) {
                return gainmap;
            }
            Gainmap gainmapM3587oOooOoOooO = Oo00oOo00o.m3587oOooOoOooO(m3595oOooooOooo(gainmapContents));
            float[] ratioMin = gainmap.getRatioMin();
            gainmapM3587oOooOoOooO.setRatioMin(ratioMin[0], ratioMin[1], ratioMin[2]);
            float[] ratioMax = gainmap.getRatioMax();
            gainmapM3587oOooOoOooO.setRatioMax(ratioMax[0], ratioMax[1], ratioMax[2]);
            float[] gamma = gainmap.getGamma();
            gainmapM3587oOooOoOooO.setGamma(gamma[0], gamma[1], gamma[2]);
            float[] epsilonSdr = gainmap.getEpsilonSdr();
            gainmapM3587oOooOoOooO.setEpsilonSdr(epsilonSdr[0], epsilonSdr[1], epsilonSdr[2]);
            float[] epsilonHdr = gainmap.getEpsilonHdr();
            gainmapM3587oOooOoOooO.setEpsilonHdr(epsilonHdr[0], epsilonHdr[1], epsilonHdr[2]);
            gainmapM3587oOooOoOooO.setDisplayRatioForFullHdr(gainmap.getDisplayRatioForFullHdr());
            gainmapM3587oOooOoOooO.setMinDisplayRatioForHdrTransition(gainmap.getMinDisplayRatioForHdrTransition());
            return gainmapM3587oOooOoOooO;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public static Bitmap m3595oOooooOooo(Bitmap bitmap) {
            AbstractC6160O0OooO0Ooo.m16104oOooOoOooO(bitmap.getConfig() == Bitmap.Config.ALPHA_8);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            paint.setColorFilter(f4286oOooOoOooO);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            canvas.setBitmap(null);
            return bitmapCreateBitmap;
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.Oo0OOƂOo0OOஐƂ$oOoooĚoOoooюĚ */
    public static final class C1351oOooooOooo {

        /* renamed from: oOooOęoOooOၑę */
        public static final O000oO000o.InterfaceC6159oOooooOooo f4287oOooOoOooO = O000oO000o.m16087oOooOoOooO(new O000oO000o.InterfaceC6159oOooooOooo() { // from class: Ooo0OƗOoo0OઘƗ.Oo0OoƃOo0Oo෦ƃ
            @Override // p180o00OOo00OO.O000oO000o.InterfaceC6159oOooooOooo
            public final Object get() {
                return Boolean.valueOf(Oo0OOOo0OO.C1351oOooooOooo.m3597oOoOoOoO());
            }
        });

        /* renamed from: oOOooşoOOooವş */
        public static boolean m3596oOOoooOOoo(BitmapFactory.Options options) {
            if (Build.VERSION.SDK_INT == 34 && options.inPreferredConfig == Bitmap.Config.HARDWARE) {
                return ((Boolean) f4287oOooOoOooO.get()).booleanValue();
            }
            return false;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public static boolean m3597oOoOoOoO() {
            if (Build.VERSION.SDK_INT != 34) {
                return false;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
            Bitmap bitmapCopy = bitmapCreateBitmap.copy(Bitmap.Config.HARDWARE, false);
            bitmapCreateBitmap.recycle();
            boolean z = bitmapCopy == null;
            if (Log.isLoggable("GainmapWorkaroundCalc", 2)) {
                Log.v("GainmapWorkaroundCalc", "calculateNeedsGainmapDecodeWorkaround=" + z);
            }
            if (bitmapCopy != null) {
                bitmapCopy.recycle();
            }
            return z;
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static Bitmap m3588O000oO000o(InputStream inputStream, BitmapFactory.Options options) throws Throwable {
        Throwable th;
        Bitmap bitmapDecodeStream;
        Bitmap.Config config = options.inPreferredConfig;
        Bitmap.Config config2 = Bitmap.Config.HARDWARE;
        AbstractC6160O0OooO0Ooo.m16104oOooOoOooO(config == config2);
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        try {
            bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
            if (bitmapDecodeStream == null) {
                if (bitmapDecodeStream != null) {
                    bitmapDecodeStream.recycle();
                }
                options.inPreferredConfig = config2;
                return null;
            }
            try {
                Bitmap bitmapM3589O00ooO00oo = m3589O00ooO00oo(bitmapDecodeStream);
                bitmapDecodeStream.recycle();
                options.inPreferredConfig = config2;
                return bitmapM3589O00ooO00oo;
            } catch (Throwable th2) {
                th = th2;
                if (bitmapDecodeStream != null) {
                    bitmapDecodeStream.recycle();
                }
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            bitmapDecodeStream = null;
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public static Bitmap m3589O00ooO00oo(Bitmap bitmap) {
        Gainmap gainmap = bitmap.getGainmap();
        if (gainmap != null && gainmap.getGainmapContents().getConfig() == Bitmap.Config.ALPHA_8) {
            bitmap.setGainmap(oOooOoOooO.m3594oOooOoOooO(gainmap));
        }
        return bitmap.copy(Bitmap.Config.HARDWARE, false);
    }

    /* renamed from: oOOooşoOOooವş */
    public static Bitmap m3590oOOoooOOoo(FileDescriptor fileDescriptor, BitmapFactory.Options options) throws Throwable {
        Throwable th;
        Bitmap bitmapDecodeFileDescriptor;
        Bitmap.Config config = options.inPreferredConfig;
        Bitmap.Config config2 = Bitmap.Config.HARDWARE;
        AbstractC6160O0OooO0Ooo.m16104oOooOoOooO(config == config2);
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        try {
            bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
            if (bitmapDecodeFileDescriptor == null) {
                if (bitmapDecodeFileDescriptor != null) {
                    bitmapDecodeFileDescriptor.recycle();
                }
                options.inPreferredConfig = config2;
                return null;
            }
            try {
                Bitmap bitmapM3589O00ooO00oo = m3589O00ooO00oo(bitmapDecodeFileDescriptor);
                bitmapDecodeFileDescriptor.recycle();
                options.inPreferredConfig = config2;
                return bitmapM3589O00ooO00oo;
            } catch (Throwable th2) {
                th = th2;
                if (bitmapDecodeFileDescriptor != null) {
                    bitmapDecodeFileDescriptor.recycle();
                }
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            bitmapDecodeFileDescriptor = null;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static boolean m3591oOoOoOoO(InterfaceC1353Oo0oOOo0oO interfaceC1353Oo0oOOo0oO) {
        try {
            boolean zMo3611oOooOoOooO = interfaceC1353Oo0oOOo0oO.mo3611oOooOoOooO();
            if (!Log.isLoggable("GlideBitmapFactory", 2)) {
                return zMo3611oOooOoOooO;
            }
            Log.v("GlideBitmapFactory", "isLikelyToContainGainmap=" + zMo3611oOooOoOooO);
            return zMo3611oOooOoOooO;
        } catch (IOException e) {
            if (!Log.isLoggable("GlideBitmapFactory", 2)) {
                return false;
            }
            Log.v("GlideBitmapFactory", "isLikelyToContainGainmap failed", e);
            return false;
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static Bitmap m3592oOooOoOooO(FileDescriptor fileDescriptor, BitmapFactory.Options options, InterfaceC1353Oo0oOOo0oO interfaceC1353Oo0oOOo0oO) {
        return (Build.VERSION.SDK_INT == 34 && C1351oOooooOooo.m3596oOOoooOOoo(options) && m3591oOoOoOoO(interfaceC1353Oo0oOOo0oO)) ? m3590oOOoooOOoo(fileDescriptor, options) : BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static Bitmap m3593oOooooOooo(InputStream inputStream, BitmapFactory.Options options, InterfaceC1353Oo0oOOo0oO interfaceC1353Oo0oOOo0oO) {
        return (Build.VERSION.SDK_INT == 34 && C1351oOooooOooo.m3596oOOoooOOoo(options) && m3591oOoOoOoO(interfaceC1353Oo0oOOo0oO)) ? m3588O000oO000o(inputStream, options) : BitmapFactory.decodeStream(inputStream, null, options);
    }
}
