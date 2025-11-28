package p081OOo0OOo0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import com.airbnb.lottie.O000oO000o;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
import p020O0OooO0Ooo.OOo0OOo0;

/* renamed from: OOo0ŻOOo0૭Ż.O0o0oůO0o0oͻů */
/* loaded from: classes3.dex */
public abstract class AbstractC1103O0o0oO0o0o {

    /* renamed from: oOooOęoOooOၑę */
    public static final Matrix f2219oOooOoOooO = new Matrix();

    /* renamed from: oOoooĚoOoooюĚ */
    public static final ThreadLocal f2220oOooooOooo = new C1104oOooOoOooO();

    /* renamed from: oOoOŞoOoO๓Ş */
    public static final ThreadLocal f2218oOoOoOoO = new C1105oOooooOooo();

    /* renamed from: oOOooşoOOooವş */
    public static final ThreadLocal f2217oOOoooOOoo = new oOoOoOoO();

    /* renamed from: O000oŠO000o͗Š */
    public static final ThreadLocal f2215O000oO000o = new oOOoooOOoo();

    /* renamed from: O00ooťO00ooӂť */
    public static final float f2216O00ooO00oo = (float) (Math.sqrt(2.0d) / 2.0d);

    /* renamed from: OOo0ŻOOo0૭Ż.O0o0oůO0o0oͻů$oOOooşoOOooವş */
    public class oOOoooOOoo extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: oOooOęoOooOၑę */
        public float[] initialValue() {
            return new float[4];
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż.O0o0oůO0o0oͻů$oOoOŞoOoO๓Ş */
    public class oOoOoOoO extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: oOooOęoOooOၑę */
        public Path initialValue() {
            return new Path();
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż.O0o0oůO0o0oͻů$oOooOęoOooOၑę */
    public class C1104oOooOoOooO extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: oOooOęoOooOၑę */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż.O0o0oůO0o0oͻů$oOoooĚoOoooюĚ */
    public class C1105oOooooOooo extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: oOooOęoOooOၑę */
        public Path initialValue() {
            return new Path();
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static float m1687O000oO000o() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: O00ooťO00ooӂť */
    public static float m1688O00ooO00oo(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static float m1689O0O0oO0O0o(Matrix matrix) {
        float[] fArr = (float[]) f2215O000oO000o.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = f2216O00ooO00oo;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static boolean m1690O0OOoO0OOo(Matrix matrix) {
        float[] fArr = (float[]) f2215O000oO000o.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static int m1691O0Oo0O0Oo0(float f, float f2, float f3, float f4) {
        int i = f != 0.0f ? (int) (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER * f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        return f4 != 0.0f ? (int) (i * 31 * f4) : i;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static boolean m1692O0OooO0Ooo(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i < i4) {
            return false;
        }
        if (i > i4) {
            return true;
        }
        if (i2 < i5) {
            return false;
        }
        return i2 > i5 || i3 >= i6;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static boolean m1693O0o00O0o00(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static int m1694O0o0OO0o0O(int i, int i2) {
        return (int) ((((i / 255.0f) * i2) / 255.0f) * 255.0f);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static Bitmap m1695O0o0oO0o0o(Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static void m1696O0oO0O0oO0(Canvas canvas, RectF rectF, Paint paint) {
        m1697O0oOOO0oOO(canvas, rectF, paint, 31);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static void m1697O0oOOO0oOO(Canvas canvas, RectF rectF, Paint paint, int i) {
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5944oOooooOooo("Utils#saveLayer");
        }
        canvas.saveLayer(rectF, paint);
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5942oOoOoOoO("Utils#saveLayer");
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public static Path m1698oOOoooOOoo(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
            return path;
        }
        float f = pointF.x + pointF3.x;
        float f2 = pointF.y + pointF3.y;
        float f3 = pointF2.x;
        float f4 = f3 + pointF4.x;
        float f5 = pointF2.y;
        path.cubicTo(f, f2, f4, f5 + pointF4.y, f3, f5);
        return path;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static void m1699oOoOoOoO(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static void m1700oOooOoOooO(Path path, float f, float f2, float f3) {
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5944oOooooOooo("applyTrimPathIfNeeded");
        }
        PathMeasure pathMeasure = (PathMeasure) f2220oOooooOooo.get();
        Path path2 = (Path) f2218oOoOoOoO.get();
        Path path3 = (Path) f2217oOOoooOOoo.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            if (O000oO000o.m5938O0OOoO0OOo()) {
                O000oO000o.m5942oOoOoOoO("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (length < 1.0f || Math.abs((f2 - f) - 1.0f) < 0.01d) {
            if (O000oO000o.m5938O0OOoO0OOo()) {
                O000oO000o.m5942oOoOoOoO("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        float f4 = f * length;
        float f5 = f2 * length;
        float f6 = f3 * length;
        float fMin = Math.min(f4, f5) + f6;
        float fMax = Math.max(f4, f5) + f6;
        if (fMin >= length && fMax >= length) {
            fMin = AbstractC1100O0OooO0Ooo.m1659O00ooO00oo(fMin, length);
            fMax = AbstractC1100O0OooO0Ooo.m1659O00ooO00oo(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = AbstractC1100O0OooO0Ooo.m1659O00ooO00oo(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = AbstractC1100O0OooO0Ooo.m1659O00ooO00oo(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            if (O000oO000o.m5938O0OOoO0OOo()) {
                O000oO000o.m5942oOoOoOoO("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5942oOoOoOoO("applyTrimPathIfNeeded");
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static void m1701oOooooOooo(Path path, OOo0OOo0 oOo0OOo0) {
        if (oOo0OOo0 == null || oOo0OOo0.m166O0o0OO0o0O()) {
            return;
        }
        m1700oOooOoOooO(path, ((p024O0o00O0o00.oOOoooOOoo) oOo0OOo0.m164O0OooO0Ooo()).m250O0ooO0oo() / 100.0f, ((p024O0o00O0o00.oOOoooOOoo) oOo0OOo0.m167oOoOoOoO()).m250O0ooO0oo() / 100.0f, ((p024O0o00O0o00.oOOoooOOoo) oOo0OOo0.m163O00ooO00oo()).m250O0ooO0oo() / 360.0f);
    }
}
