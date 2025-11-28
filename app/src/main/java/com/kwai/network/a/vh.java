package com.kwai.network.a;

import android.graphics.PointF;
import android.util.JsonReader;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class vh {
    public static final Interpolator a = new LinearInterpolator();
    public static SparseArrayCompat<WeakReference<Interpolator>> b;

    public static void a(int i, WeakReference<Interpolator> weakReference) {
        synchronized (vh.class) {
            b.put(i, weakReference);
        }
    }

    @Nullable
    public static WeakReference<Interpolator> a(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (vh.class) {
            try {
                if (b == null) {
                    b = new SparseArrayCompat<>();
                }
                weakReference = b.get(i);
            } catch (Throwable th) {
                throw th;
            }
        }
        return weakReference;
    }

    public static <T> fi<T> a(JsonReader jsonReader, ud udVar, float f, ai<T> aiVar, boolean z) throws IOException {
        Interpolator interpolator;
        if (z) {
            jsonReader.beginObject();
            PointF pointFA = null;
            PointF pointFA2 = null;
            T tA = null;
            T tA2 = null;
            PointF pointFA3 = null;
            PointF pointFA4 = null;
            float fNextDouble = 0.0f;
            while (true) {
                boolean z2 = false;
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    switch (strNextName) {
                        case "e":
                            tA2 = aiVar.a(jsonReader, f);
                            break;
                        case "h":
                            if (jsonReader.nextInt() == 1) {
                                z2 = true;
                                break;
                            }
                            break;
                        case "i":
                            pointFA2 = aa.a(jsonReader, f);
                            break;
                        case "o":
                            pointFA = aa.a(jsonReader, f);
                            break;
                        case "s":
                            tA = aiVar.a(jsonReader, f);
                            break;
                        case "t":
                            fNextDouble = (float) jsonReader.nextDouble();
                            break;
                        case "ti":
                            pointFA4 = aa.a(jsonReader, f);
                            break;
                        case "to":
                            pointFA3 = aa.a(jsonReader, f);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                if (z2) {
                    interpolator = a;
                    tA2 = tA;
                } else if (pointFA == null || pointFA2 == null) {
                    interpolator = a;
                } else {
                    float f2 = -f;
                    pointFA.x = Math.max(f2, Math.min(f, pointFA.x));
                    pointFA.y = Math.max(-100.0f, Math.min(100.0f, pointFA.y));
                    pointFA2.x = Math.max(f2, Math.min(f, pointFA2.x));
                    float fMax = Math.max(-100.0f, Math.min(100.0f, pointFA2.y));
                    pointFA2.y = fMax;
                    int iA = ei.a(pointFA.x, pointFA.y, pointFA2.x, fMax);
                    WeakReference<Interpolator> weakReferenceA = a(iA);
                    Interpolator interpolator2 = weakReferenceA != null ? weakReferenceA.get() : null;
                    if (weakReferenceA == null || interpolator2 == null) {
                        Interpolator interpolatorCreate = PathInterpolatorCompat.create(pointFA.x / f, pointFA.y / f, pointFA2.x / f, pointFA2.y / f);
                        try {
                            a(iA, new WeakReference(interpolatorCreate));
                        } catch (ArrayIndexOutOfBoundsException unused) {
                        }
                        interpolator = interpolatorCreate;
                    } else {
                        interpolator = interpolator2;
                    }
                }
                fi<T> fiVar = new fi<>(udVar, tA, tA2, interpolator, fNextDouble, null);
                fiVar.i = pointFA3;
                fiVar.j = pointFA4;
                return fiVar;
            }
        }
        return new fi<>(aiVar.a(jsonReader, f));
    }
}
