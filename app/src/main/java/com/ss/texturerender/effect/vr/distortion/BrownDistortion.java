package com.ss.texturerender.effect.vr.distortion;

import com.ss.texturerender.TextureRenderLog;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class BrownDistortion {
    private final String LOG_TAG;
    private float[] mCoefficients;
    private int mTexType;

    public BrownDistortion(float[] fArr, int i) {
        this.mTexType = -1;
        String logTag = TextureRenderLog.getLogTag(this);
        this.LOG_TAG = logTag;
        this.mTexType = i;
        this.mCoefficients = Arrays.copyOf(fArr, fArr.length);
        TextureRenderLog.i(this.mTexType, logTag, "new BrownDistortion:" + Arrays.toString(this.mCoefficients));
    }

    private float distortionFactor(float f) {
        float f2 = 1.0f;
        float f3 = 1.0f;
        for (float f4 : this.mCoefficients) {
            f3 *= f;
            f2 += f4 * f3;
        }
        return f2;
    }

    public float[] distort(float f, float f2) {
        float fDistortionFactor = distortionFactor((f * f) + (f2 * f2));
        return new float[]{f * fDistortionFactor, fDistortionFactor * f2};
    }

    public float[] distortInverse(float f, float f2) {
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        if (fSqrt - 0.0f < Math.ulp(0.0f)) {
            return new float[]{f, f2};
        }
        float f3 = fSqrt / 2.0f;
        float fDistortionFactor = fSqrt - (distortionFactor(f3 * f3) * f3);
        float f4 = f3;
        float f5 = fSqrt / 3.0f;
        while (true) {
            float f6 = f5 - f4;
            if (Math.abs(f6) <= 1.0E-4f) {
                float f7 = f5 / fSqrt;
                return new float[]{f * f7, f7 * f2};
            }
            float fDistortionFactor2 = fSqrt - (distortionFactor(f5 * f5) * f5);
            float f8 = f5 - ((f6 / (fDistortionFactor2 - fDistortionFactor)) * fDistortionFactor2);
            f4 = f5;
            f5 = f8;
            fDistortionFactor = fDistortionFactor2;
        }
    }
}
