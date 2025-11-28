package sg.bigo.ads.common.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.Log;
import android.webkit.ValueCallback;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.core.view.ViewCompat;

/* loaded from: classes8.dex */
public final class d {
    public static int a = 16908288;
    private static int b = 40;
    private static int c = 128;
    private static int d = 128;

    /* renamed from: sg.bigo.ads.common.utils.d$1 */
    public static class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ Bitmap b;
        final /* synthetic */ ValueCallback c;

        /* renamed from: sg.bigo.ads.common.utils.d$1$1 */
        public class RunnableC08161 implements Runnable {
            final /* synthetic */ Bitmap a;

            public RunnableC08161(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                valueCallback.onReceiveValue(bitmap);
            }
        }

        public AnonymousClass1(Context context, Bitmap bitmap, ValueCallback valueCallback) {
            context = context;
            bitmap = bitmap;
            valueCallback = valueCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Bitmap bitmapA = d.a(context, bitmap);
            if (valueCallback != null) {
                sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.common.utils.d.1.1
                    final /* synthetic */ Bitmap a;

                    public RunnableC08161(Bitmap bitmapA2) {
                        bitmap = bitmapA2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        valueCallback.onReceiveValue(bitmap);
                    }
                });
            }
        }
    }

    /* renamed from: sg.bigo.ads.common.utils.d$2 */
    public static class AnonymousClass2 implements Runnable {
        final /* synthetic */ ValueCallback a;
        final /* synthetic */ Bitmap b;

        public AnonymousClass2(ValueCallback valueCallback, Bitmap bitmap) {
            this.a = valueCallback;
            this.b = bitmap;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.onReceiveValue(this.b);
        }
    }

    /* renamed from: sg.bigo.ads.common.utils.d$3 */
    public static class AnonymousClass3 implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ Bitmap b;
        final /* synthetic */ ValueCallback c;

        /* renamed from: sg.bigo.ads.common.utils.d$3$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap a;

            public AnonymousClass1(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                valueCallback.onReceiveValue(bitmap);
            }
        }

        public AnonymousClass3(Context context, Bitmap bitmap, ValueCallback valueCallback) {
            context = context;
            bitmap = bitmap;
            valueCallback = valueCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.common.utils.d.3.1
                final /* synthetic */ Bitmap a;

                public AnonymousClass1(Bitmap bitmap) {
                    bitmap = bitmap;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    valueCallback.onReceiveValue(bitmap);
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.common.utils.d$4 */
    public static class AnonymousClass4 implements Runnable {
        final /* synthetic */ Bitmap a;
        final /* synthetic */ ValueCallback b;

        public AnonymousClass4(Bitmap bitmap, ValueCallback valueCallback) {
            bitmap = bitmap;
            valueCallback = valueCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Bitmap bitmapA = d.a(bitmap);
            ValueCallback valueCallback = valueCallback;
            if (valueCallback != null) {
                if (bitmapA == null) {
                    bitmapA = bitmap;
                }
                valueCallback.onReceiveValue(bitmapA);
            }
        }
    }

    public static Bitmap a(int i, int i2, Bitmap.Config config) {
        try {
            return Bitmap.createBitmap(i, i2, config);
        } catch (Throwable th) {
            sg.bigo.ads.common.t.a.a(0, "BitmapUtils", Log.getStackTraceString(th));
            return null;
        }
    }

    @RequiresApi(api = 17)
    @WorkerThread
    public static Bitmap b(Context context, Bitmap bitmap) {
        if (sg.bigo.ads.common.n.d.b()) {
            t.a(context, "BlurBitmap() should run on Worker Thread!!");
        }
        return a(context, bitmap);
    }

    public static Bitmap a(Context context, float f, @DrawableRes int i, @DrawableRes int i2, @DrawableRes int i3) {
        return a(context, f, i, i2, i3, false);
    }

    private static Bitmap b(Bitmap bitmap) {
        try {
            return Bitmap.createBitmap(bitmap);
        } catch (Throwable th) {
            sg.bigo.ads.common.t.a.a(0, "BitmapUtils", Log.getStackTraceString(th));
            return null;
        }
    }

    public static Bitmap a(Context context, float f, @DrawableRes int i, @DrawableRes int i2, @DrawableRes int i3, boolean z) {
        Drawable drawableA;
        Paint paint;
        Paint paint2;
        Context context2 = context;
        Paint paint3 = null;
        if (f <= 0.0f || (drawableA = a.a(context2, i)) == null) {
            return null;
        }
        Bitmap bitmap = ((BitmapDrawable) a.a(context2, i2)).getBitmap();
        Bitmap bitmapExtractAlpha = z ? bitmap.extractAlpha() : null;
        Bitmap bitmap2 = ((BitmapDrawable) drawableA).getBitmap();
        Bitmap bitmapExtractAlpha2 = z ? bitmap2.extractAlpha() : null;
        int width = bitmap2.getWidth() / 4;
        int i4 = 5;
        Bitmap bitmapA = a((bitmap2.getWidth() * 5) + (width * 4), bitmap2.getHeight(), Bitmap.Config.ARGB_8888);
        if (bitmapA == null) {
            return null;
        }
        bitmapA.setDensity(bitmap2.getDensity());
        if (z) {
            paint = new Paint();
            paint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.NORMAL));
        } else {
            paint = null;
        }
        Canvas canvas = new Canvas(bitmapA);
        int i5 = 1;
        int width2 = 0;
        while (i5 <= i4) {
            if (i5 <= f) {
                if (paint != null && bitmapExtractAlpha2 != null) {
                    paint.setColor(-12303292);
                    canvas.drawBitmap(bitmapExtractAlpha2, width2, 0.0f, paint);
                }
                canvas.drawBitmap(bitmap2, width2, 0.0f, paint3);
                width2 += bitmap2.getWidth() + width;
                paint2 = paint3;
            } else {
                if (paint != null && bitmapExtractAlpha != null) {
                    paint.setColor(sg.bigo.ads.common.w.b.a(-12303292, 0.15f));
                    canvas.drawBitmap(bitmapExtractAlpha, width2, 0.0f, paint);
                }
                float f2 = width2;
                canvas.drawBitmap(bitmap, f2, 0.0f, paint3);
                if (i5 == ((int) (f + 0.5f))) {
                    Bitmap bitmap3 = ((BitmapDrawable) a.a(context2, i3)).getBitmap();
                    if (paint != null) {
                        Bitmap bitmapExtractAlpha3 = bitmap3.extractAlpha();
                        paint.setColor(-12303292);
                        canvas.drawBitmap(bitmapExtractAlpha3, f2, 0.0f, paint);
                    }
                    paint2 = null;
                    canvas.drawBitmap(bitmap3, f2, 0.0f, (Paint) null);
                } else {
                    paint2 = paint3;
                }
                width2 += bitmap.getWidth() + width;
            }
            i5++;
            paint3 = paint2;
            i4 = 5;
            context2 = context;
        }
        return bitmapA;
    }

    @Nullable
    public static sg.bigo.ads.common.c b(String str) {
        Bitmap bitmapDecodeFile;
        BitmapFactory.Options optionsA = a(str, c, d);
        try {
            bitmapDecodeFile = BitmapFactory.decodeFile(str, optionsA);
        } catch (OutOfMemoryError unused) {
            sg.bigo.ads.common.t.a.a(0, "BitmapUtils", "decodeIcon OutOfMemoryError:size = " + optionsA.inSampleSize + ",filePath=" + str);
            bitmapDecodeFile = null;
        }
        if (bitmapDecodeFile != null) {
            return new sg.bigo.ads.common.c(bitmapDecodeFile, optionsA.outMimeType, str);
        }
        return null;
    }

    @RequiresApi(api = 17)
    @WorkerThread
    public static Bitmap a(Context context, Bitmap bitmap) {
        Bitmap bitmapA;
        if (bitmap != null && context != null) {
            int iRound = Math.round(bitmap.getWidth() * 0.25f);
            int iRound2 = Math.round(bitmap.getHeight() * 0.25f);
            if (iRound <= 0 || iRound2 <= 0 || (bitmapA = a(bitmap, iRound, iRound2)) == null) {
                return null;
            }
            Bitmap.Config config = bitmapA.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            if (config != config2) {
                bitmapA = bitmap.copy(config2, true);
            }
            Bitmap bitmapB = b(bitmapA);
            sg.bigo.ads.common.c.b bVar = new sg.bigo.ads.common.c.b(context);
            if (!bVar.a(10.0f)) {
                return null;
            }
            bVar.a(bitmapA, bitmapB);
            bitmapA.recycle();
            bVar.a();
            return bitmapB;
        }
        return null;
    }

    @Nullable
    public static sg.bigo.ads.common.c b(String str, Context context) {
        Bitmap bitmapDecodeFile;
        if (context == null) {
            return null;
        }
        BitmapFactory.Options optionsA = a(str, context.getResources().getDisplayMetrics().widthPixels, e.c(context));
        try {
            bitmapDecodeFile = BitmapFactory.decodeFile(str, optionsA);
        } catch (OutOfMemoryError unused) {
            sg.bigo.ads.common.t.a.a(0, "BitmapUtils", "decodeImage OutOfMemoryError:size = " + optionsA.inSampleSize + ",filePath=" + str);
            bitmapDecodeFile = null;
        }
        if (bitmapDecodeFile != null) {
            return new sg.bigo.ads.common.c(bitmapDecodeFile, optionsA.outMimeType, str);
        }
        return null;
    }

    public static Bitmap a(Resources resources, int i) {
        try {
            return BitmapFactory.decodeResource(resources, i);
        } catch (Throwable th) {
            sg.bigo.ads.common.t.a.a(0, "BitmapUtils", Log.getStackTraceString(th));
            return null;
        }
    }

    @RequiresApi(api = 17)
    public static void b(Context context, Bitmap bitmap, ValueCallback<Bitmap> valueCallback) {
        if (context == null || bitmap == null) {
            return;
        }
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.common.utils.d.3
            final /* synthetic */ Context a;
            final /* synthetic */ Bitmap b;
            final /* synthetic */ ValueCallback c;

            /* renamed from: sg.bigo.ads.common.utils.d$3$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ Bitmap a;

                public AnonymousClass1(Bitmap bitmap) {
                    bitmap = bitmap;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    valueCallback.onReceiveValue(bitmap);
                }
            }

            public AnonymousClass3(Context context2, Bitmap bitmap2, ValueCallback valueCallback2) {
                context = context2;
                bitmap = bitmap2;
                valueCallback = valueCallback2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.common.utils.d.3.1
                    final /* synthetic */ Bitmap a;

                    public AnonymousClass1(Bitmap bitmap2) {
                        bitmap = bitmap2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        valueCallback.onReceiveValue(bitmap);
                    }
                });
            }
        });
    }

    public static Bitmap a(@NonNull Bitmap bitmap) {
        Bitmap bitmapA;
        LinearGradient linearGradient;
        float f;
        float f2;
        float f3;
        float f4;
        if (bitmap.isRecycled()) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0 || (bitmapA = a(width, height, Bitmap.Config.ARGB_8888)) == null) {
            return bitmap;
        }
        Canvas canvas = new Canvas(bitmapA);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint();
        Paint paint2 = new Paint();
        int i = b;
        if (width >= height) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, i, ViewCompat.MEASURED_SIZE_MASK, -1, tileMode);
            paint.setShader(linearGradient);
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            f3 = width;
            f4 = 0.0f;
            canvas.drawRect(0.0f, 0.0f, f3, b, paint);
            f = height;
            paint2.setShader(new LinearGradient(0.0f, height - b, 0.0f, f, -1, ViewCompat.MEASURED_SIZE_MASK, tileMode));
            paint2.setXfermode(new PorterDuffXfermode(mode));
            f2 = height - b;
        } else {
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            linearGradient = new LinearGradient(0.0f, 0.0f, i, 0.0f, ViewCompat.MEASURED_SIZE_MASK, -1, tileMode2);
            paint.setShader(linearGradient);
            PorterDuff.Mode mode2 = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode2));
            f = height;
            f2 = 0.0f;
            canvas.drawRect(0.0f, 0.0f, b, f, paint);
            f3 = width;
            paint2.setShader(new LinearGradient(width - b, 0.0f, f3, 0.0f, -1, ViewCompat.MEASURED_SIZE_MASK, tileMode2));
            paint2.setXfermode(new PorterDuffXfermode(mode2));
            f4 = width - b;
        }
        canvas.drawRect(f4, f2, f3, f, paint2);
        return bitmapA;
    }

    public static Bitmap a(Bitmap bitmap, int i, int i2) {
        try {
            return Bitmap.createScaledBitmap(bitmap, i, i2, false);
        } catch (Throwable th) {
            sg.bigo.ads.common.t.a.a(0, "BitmapUtils", Log.getStackTraceString(th));
            return null;
        }
    }

    @Nullable
    public static Bitmap a(String str) {
        sg.bigo.ads.common.c cVarB = b(str);
        if (cVarB != null) {
            return cVarB.a;
        }
        return null;
    }

    @Nullable
    public static Bitmap a(String str, Context context) {
        sg.bigo.ads.common.c cVarB;
        if (context == null || (cVarB = b(str, context)) == null) {
            return null;
        }
        return cVarB.a;
    }

    private static BitmapFactory.Options a(String str, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return new BitmapFactory.Options();
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i3 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i4 = options.outWidth;
        int i5 = options.outHeight;
        if (i4 <= 0 || i5 <= 0) {
            return new BitmapFactory.Options();
        }
        if (i4 > i || i5 > i2) {
            int i6 = i4 / 2;
            int i7 = i5 / 2;
            while (true) {
                if (i6 / i3 < i && i7 / i3 < i2) {
                    break;
                }
                i3 *= 2;
            }
        }
        options.inJustDecodeBounds = false;
        options.inSampleSize = i3;
        return options;
    }

    @Nullable
    public static AnimationDrawable a(ImageView imageView, Bitmap bitmap) {
        if (imageView == null || bitmap == null) {
            return null;
        }
        AnimationDrawable animationDrawable = new AnimationDrawable();
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            animationDrawable.addFrame(drawable, 0);
        }
        animationDrawable.addFrame(new BitmapDrawable(imageView.getResources(), bitmap), 300);
        animationDrawable.setOneShot(true);
        animationDrawable.setEnterFadeDuration(300);
        animationDrawable.start();
        imageView.setImageDrawable(animationDrawable);
        return animationDrawable;
    }

    public static Drawable a(float f, float f2, float f3, float f4, int i, float f5, @Nullable boolean[] zArr) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f, f, f2, f2, f3, f3, f4, f4}, null, null));
        Paint paint = shapeDrawable.getPaint();
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(f5);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        if (k.a(zArr)) {
            return shapeDrawable;
        }
        float f6 = 0.0f;
        float f7 = (zArr.length <= 0 || !zArr[0]) ? 0.0f : -f5;
        float f8 = (zArr.length < 2 || !zArr[1]) ? 0.0f : -f5;
        float f9 = (zArr.length < 3 || !zArr[2]) ? 0.0f : -f5;
        if (zArr.length >= 4 && zArr[3]) {
            f6 = -f5;
        }
        return new InsetDrawable((Drawable) shapeDrawable, (int) f7, (int) f8, (int) f9, (int) f6);
    }

    public static Drawable a(float f, float f2, float f3, float f4, int i, int i2, float f5) {
        Drawable drawableA = a(f, f2, f3, f4, (Rect) null, i);
        if (i2 == 0 || f5 <= 0.0f) {
            return drawableA;
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawableA, a(f, f2, f3, f4, i2, f5, (boolean[]) null)});
        layerDrawable.setId(0, a);
        return layerDrawable;
    }

    public static Drawable a(float f, float f2, float f3, float f4, @Nullable Rect rect, int i) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f, f, f2, f2, f3, f3, f4, f4}, null, null));
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(i);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        return rect == null ? shapeDrawable : new InsetDrawable((Drawable) shapeDrawable, rect.left, rect.top, rect.right, rect.bottom);
    }

    public static void a(Context context, Bitmap bitmap, ValueCallback<Bitmap> valueCallback) {
        sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.common.utils.d.1
            final /* synthetic */ Context a;
            final /* synthetic */ Bitmap b;
            final /* synthetic */ ValueCallback c;

            /* renamed from: sg.bigo.ads.common.utils.d$1$1 */
            public class RunnableC08161 implements Runnable {
                final /* synthetic */ Bitmap a;

                public RunnableC08161(Bitmap bitmapA2) {
                    bitmap = bitmapA2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    valueCallback.onReceiveValue(bitmap);
                }
            }

            public AnonymousClass1(Context context2, Bitmap bitmap2, ValueCallback valueCallback2) {
                context = context2;
                bitmap = bitmap2;
                valueCallback = valueCallback2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmapA2 = d.a(context, bitmap);
                if (valueCallback != null) {
                    sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.common.utils.d.1.1
                        final /* synthetic */ Bitmap a;

                        public RunnableC08161(Bitmap bitmapA22) {
                            bitmap = bitmapA22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            valueCallback.onReceiveValue(bitmap);
                        }
                    });
                }
            }
        });
    }

    public static void a(@NonNull Bitmap bitmap, ValueCallback<Bitmap> valueCallback) {
        sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.common.utils.d.4
            final /* synthetic */ Bitmap a;
            final /* synthetic */ ValueCallback b;

            public AnonymousClass4(Bitmap bitmap2, ValueCallback valueCallback2) {
                bitmap = bitmap2;
                valueCallback = valueCallback2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmapA = d.a(bitmap);
                ValueCallback valueCallback2 = valueCallback;
                if (valueCallback2 != null) {
                    if (bitmapA == null) {
                        bitmapA = bitmap;
                    }
                    valueCallback2.onReceiveValue(bitmapA);
                }
            }
        });
    }
}
