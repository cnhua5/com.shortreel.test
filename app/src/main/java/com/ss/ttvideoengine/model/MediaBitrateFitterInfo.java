package com.ss.ttvideoengine.model;

import androidx.camera.video.AudioStats;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class MediaBitrateFitterInfo {
    public static final String KEY_FITTER_DURATION = "duration";
    public static final String KEY_FITTER_FUNC_PARAMS = "func_params";
    public static final String KEY_FITTER_FUNC_TYPE = "func_method";
    public static final String KEY_FITTER_HEADER_SIZE = "header_size";
    private static final String TAG = "FitterInfo";
    private int mDuration;
    private float[] mFunctionParams = null;
    private int mFunctionType = 0;
    private int mHeaderSize;

    private int calculateSize(float f) {
        float[] functionParams = getFunctionParams();
        getHeaderSize();
        if (functionParams.length > 50) {
            TTVideoEngineLog.e(TAG, "bitrateFitterParams num: " + functionParams.length);
            return 0;
        }
        double d = AudioStats.AUDIO_AMPLITUDE_NONE;
        for (int i = 0; i < functionParams.length; i++) {
            double d2 = 1.0d;
            for (int i2 = 0; i2 < (functionParams.length - i) - 1; i2++) {
                d2 *= f;
            }
            d += d2 * functionParams[i];
        }
        return (int) (((d * f) * 1024.0d) / 8.0d);
    }

    private int calculateSizeByFun2(float f) {
        float[] functionParams = getFunctionParams();
        if (functionParams.length != 3) {
            return 0;
        }
        double d = f;
        return (int) (((((functionParams[0] / Math.pow(d, functionParams[2])) + functionParams[1]) * d) * 1024.0d) / 8.0d);
    }

    public int calculateSizeBySecond(float f) {
        if (this.mFunctionParams == null) {
            TTVideoEngineLog.e(TAG, "fitter params empty");
            return 0;
        }
        if (f > getDuration() || f <= 0.0f) {
            TTVideoEngineLog.e(TAG, String.format("preload second:%f, fitter duration:%d", Float.valueOf(f), Integer.valueOf(getDuration())));
            return 0;
        }
        int i = this.mFunctionType;
        return i == 0 ? calculateSize(f) : i == 1 ? calculateSizeByFun2(f) : calculateSize(f);
    }

    public void extractFields(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has(KEY_FITTER_FUNC_PARAMS)) {
                JSONArray jSONArray = jSONObject.getJSONArray(KEY_FITTER_FUNC_PARAMS);
                if (jSONArray.length() <= 0) {
                    return;
                }
                this.mFunctionParams = new float[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.mFunctionParams[i] = (float) jSONArray.optDouble(i);
                }
            }
            this.mHeaderSize = jSONObject.optInt(KEY_FITTER_HEADER_SIZE);
            this.mDuration = jSONObject.optInt("duration");
            this.mFunctionType = jSONObject.optInt(KEY_FITTER_FUNC_TYPE);
        } catch (Exception e) {
            TTVideoEngineLog.d(e);
        }
    }

    public int getDuration() {
        return this.mDuration;
    }

    public float[] getFunctionParams() {
        return this.mFunctionParams;
    }

    public int getFunctionType() {
        return this.mFunctionType;
    }

    public int getHeaderSize() {
        return this.mHeaderSize;
    }
}
