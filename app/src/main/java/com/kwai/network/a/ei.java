package com.kwai.network.a;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* loaded from: classes6.dex */
public final class ei {
    public static final PathMeasure a = new PathMeasure();
    public static final Path b = new Path();
    public static final Path c = new Path();
    public static final float[] d = new float[4];
    public static final float e = (float) Math.sqrt(2.0d);
    public static float f = -1.0f;

    public static float a() {
        if (f == -1.0f) {
            f = Resources.getSystem().getDisplayMetrics().density;
        }
        return f;
    }

    public static float a(Matrix matrix) {
        float[] fArr = d;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f2 = e;
        fArr[2] = f2;
        fArr[3] = f2;
        matrix.mapPoints(fArr);
        return ((float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1])) / 2.0f;
    }

    public static int a(float f2, float f3, float f4, float f5) {
        int i = f2 != 0.0f ? (int) (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER * f2) : 17;
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        if (f4 != 0.0f) {
            i = (int) (i * 31 * f4);
        }
        return f5 != 0.0f ? (int) (i * 31 * f5) : i;
    }

    public static Path a(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
            return path;
        }
        float f2 = pointF.x + pointF3.x;
        float f3 = pointF.y + pointF3.y;
        float f4 = pointF2.x;
        float f5 = f4 + pointF4.x;
        float f6 = pointF2.y;
        path.cubicTo(f2, f3, f5, f6 + pointF4.y, f4, f6);
        return path;
    }

    public static void a(Path path, float f2, float f3, float f4) {
        rd.a("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = a;
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f2 == 1.0f && f3 == 0.0f) {
            rd.c("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f3 - f2) - 1.0f) < 0.01d) {
            rd.c("applyTrimPathIfNeeded");
            return;
        }
        float f5 = f2 * length;
        float f6 = f3 * length;
        float f7 = f4 * length;
        float fMin = Math.min(f5, f6) + f7;
        float fMax = Math.max(f5, f6) + f7;
        if (fMin >= length && fMax >= length) {
            fMin = aa.a(fMin, length);
            fMax = aa.a(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = aa.a(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = aa.a(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
        } else {
            if (fMin >= fMax) {
                fMin -= length;
            }
            Path path2 = b;
            path2.reset();
            pathMeasure.getSegment(fMin, fMax, path2, true);
            if (fMax > length) {
                Path path3 = c;
                path3.reset();
                pathMeasure.getSegment(0.0f, fMax % length, path3, true);
                path2.addPath(path3);
            } else if (fMin < 0.0f) {
                Path path4 = c;
                path4.reset();
                pathMeasure.getSegment(fMin + length, length, path4, true);
                path2.addPath(path4);
            }
            path.set(path2);
        }
        rd.c("applyTrimPathIfNeeded");
    }

    public static void a(Path path, @Nullable we weVar) {
        if (weVar == null) {
            return;
        }
        a(path, weVar.d.f().floatValue() / 100.0f, weVar.e.f().floatValue() / 100.0f, weVar.f.f().floatValue() / 360.0f);
    }
}
