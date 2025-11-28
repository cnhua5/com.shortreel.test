package p147Ooo0OOoo0O;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.Log;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p126OoO0OOoO0O.oOOoooOOoo;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: Ooo0OƗOoo0OઘƗ.Ooo00ƕOoo00ชƕ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class Ooo00Ooo00 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final Lock f4323O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Set f4324oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final Paint f4325oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Paint f4326oOooOoOooO = new Paint(6);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Paint f4327oOooooOooo = new Paint(7);

    /* renamed from: Ooo0OƗOoo0OઘƗ.Ooo00ƕOoo00ชƕ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements Lock {
        @Override // java.util.concurrent.locks.Lock
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long j, TimeUnit timeUnit) {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.Ooo00ƕOoo00ชƕ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements InterfaceC1359oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ int f4328oOooOoOooO;

        public oOooOoOooO(int i) {
            this.f4328oOooOoOooO = i;
        }

        @Override // p147Ooo0OOoo0O.Ooo00Ooo00.InterfaceC1359oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo3644oOooOoOooO(Canvas canvas, Paint paint, RectF rectF) {
            int i = this.f4328oOooOoOooO;
            canvas.drawRoundRect(rectF, i, i, paint);
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.Ooo00ƕOoo00ชƕ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC1359oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        void mo3644oOooOoOooO(Canvas canvas, Paint paint, RectF rectF);
    }

    static {
        HashSet hashSet = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));
        f4324oOOoooOOoo = hashSet;
        f4323O000oO000o = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new oOoOoOoO();
        Paint paint = new Paint(7);
        f4325oOoOoOoO = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Bitmap m3628O000oO000o(oOOoooOOoo oooooooooo, Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() != i || bitmap.getHeight() != i2) {
            float fMin = Math.min(i / bitmap.getWidth(), i2 / bitmap.getHeight());
            int iRound = Math.round(bitmap.getWidth() * fMin);
            int iRound2 = Math.round(bitmap.getHeight() * fMin);
            if (bitmap.getWidth() != iRound || bitmap.getHeight() != iRound2) {
                Bitmap bitmapMo2832oOOoooOOoo = oooooooooo.mo2832oOOoooOOoo((int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), m3633O0OooO0Ooo(bitmap));
                m3639O0oOoO0oOo(bitmap, bitmapMo2832oOOoooOOoo);
                if (Log.isLoggable("TransformationUtils", 2)) {
                    Log.v("TransformationUtils", "request: " + i + TextureRenderKeys.KEY_IS_X + i2);
                    Log.v("TransformationUtils", "toFit:   " + bitmap.getWidth() + TextureRenderKeys.KEY_IS_X + bitmap.getHeight());
                    Log.v("TransformationUtils", "toReuse: " + bitmapMo2832oOOoooOOoo.getWidth() + TextureRenderKeys.KEY_IS_X + bitmapMo2832oOOoooOOoo.getHeight());
                    StringBuilder sb = new StringBuilder();
                    sb.append("minPct:   ");
                    sb.append(fMin);
                    Log.v("TransformationUtils", sb.toString());
                }
                Matrix matrix = new Matrix();
                matrix.setScale(fMin, fMin);
                m3642oOooOoOooO(bitmap, bitmapMo2832oOOoooOOoo, matrix);
                return bitmapMo2832oOOoooOOoo;
            }
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "adjusted target size matches input, returning input");
            }
        } else if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size matches input, returning input");
            return bitmap;
        }
        return bitmap;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static Bitmap m3629O00ooO00oo(oOOoooOOoo oooooooooo, Bitmap bitmap) {
        Bitmap.Config configM3630O0O0oO0O0o = m3630O0O0oO0O0o(bitmap);
        if (configM3630O0O0oO0O0o.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap bitmapMo2832oOOoooOOoo = oooooooooo.mo2832oOOoooOOoo(bitmap.getWidth(), bitmap.getHeight(), configM3630O0O0oO0O0o);
        new Canvas(bitmapMo2832oOOoooOOoo).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapMo2832oOOoooOOoo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static Bitmap.Config m3630O0O0oO0O0o(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 26) {
            Bitmap.Config config = Bitmap.Config.RGBA_F16;
            if (config.equals(bitmap.getConfig())) {
                return config;
            }
        }
        return Bitmap.Config.ARGB_8888;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static Lock m3631O0OOoO0OOo() {
        return f4323O000oO000o;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static int m3632O0Oo0O0Oo0(int i) {
        switch (i) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static Bitmap.Config m3633O0OooO0Ooo(Bitmap bitmap) {
        return bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static void m3634O0o00O0o00(int i, Matrix matrix) {
        switch (i) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static boolean m3635O0o0OO0o0O(int i) {
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static Bitmap m3636O0o0oO0o0o(oOOoooOOoo oooooooooo, Bitmap bitmap, int i) {
        if (!m3635O0o0OO0o0O(i)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        m3634O0o00O0o00(i, matrix);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static Bitmap m3637O0oO0O0oO0(oOOoooOOoo oooooooooo, Bitmap bitmap, int i) {
        AbstractC6160O0OooO0Ooo.m16105oOooooOooo(i > 0, "roundingRadius must be greater than 0.");
        return m3638O0oOOO0oOO(oooooooooo, bitmap, new oOooOoOooO(i));
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static Bitmap m3638O0oOOO0oOO(oOOoooOOoo oooooooooo, Bitmap bitmap, InterfaceC1359oOooooOooo interfaceC1359oOooooOooo) {
        Bitmap.Config configM3630O0O0oO0O0o = m3630O0O0oO0O0o(bitmap);
        Bitmap bitmapM3629O00ooO00oo = m3629O00ooO00oo(oooooooooo, bitmap);
        Bitmap bitmapMo2832oOOoooOOoo = oooooooooo.mo2832oOOoooOOoo(bitmapM3629O00ooO00oo.getWidth(), bitmapM3629O00ooO00oo.getHeight(), configM3630O0O0oO0O0o);
        bitmapMo2832oOOoooOOoo.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapM3629O00ooO00oo, tileMode, tileMode);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapMo2832oOOoooOOoo.getWidth(), bitmapMo2832oOOoooOOoo.getHeight());
        Lock lock = f4323O000oO000o;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo2832oOOoooOOoo);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            interfaceC1359oOooooOooo.mo3644oOooOoOooO(canvas, paint, rectF);
            m3640oOOoooOOoo(canvas);
            lock.unlock();
            if (!bitmapM3629O00ooO00oo.equals(bitmap)) {
                oooooooooo.mo2833oOoOoOoO(bitmapM3629O00ooO00oo);
            }
            return bitmapMo2832oOOoooOOoo;
        } catch (Throwable th) {
            f4323O000oO000o.unlock();
            throw th;
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static void m3639O0oOoO0oOo(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m3640oOOoooOOoo(Canvas canvas) {
        canvas.setBitmap(null);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Bitmap m3641oOoOoOoO(oOOoooOOoo oooooooooo, Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return m3628O000oO000o(oooooooooo, bitmap, i, i2);
        }
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m3642oOooOoOooO(Bitmap bitmap, Bitmap bitmap2, Matrix matrix) {
        Lock lock = f4323O000oO000o;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f4326oOooOoOooO);
            m3640oOOoooOOoo(canvas);
            lock.unlock();
        } catch (Throwable th) {
            f4323O000oO000o.unlock();
            throw th;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Bitmap m3643oOooooOooo(oOOoooOOoo oooooooooo, Bitmap bitmap, int i, int i2) {
        float width;
        float height;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            width = i2 / bitmap.getHeight();
            width2 = (i - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i / bitmap.getWidth();
            height = (i2 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapMo2832oOOoooOOoo = oooooooooo.mo2832oOOoooOOoo(i, i2, m3633O0OooO0Ooo(bitmap));
        m3639O0oOoO0oOo(bitmap, bitmapMo2832oOOoooOOoo);
        m3642oOooOoOooO(bitmap, bitmapMo2832oOOoooOOoo, matrix);
        return bitmapMo2832oOOoooOOoo;
    }
}
