package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.Data;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import java.io.Serializable;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import kotlin.UByte;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class PureColorDetector extends GLDefaultFilter {
    private static final String RGBA2NV12Shader = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float uOffset;\nconst vec3 COEF_Y = vec3( 0.299,  0.587,  0.114);\nconst vec3 COEF_U = vec3(-0.147, -0.289,  0.436);\nconst vec3 COEF_V = vec3( 0.615, -0.515, -0.100);\nconst float UV_DIVIDE_LINE = 2.0 / 3.0;\nvoid main() {\n    vec2 texelOffset = vec2(uOffset, 0.0);\n    if(vTextureCoord.y <= UV_DIVIDE_LINE) {\n        vec2 texCoord = vec2(vTextureCoord.x, vTextureCoord.y * 3.0 / 2.0);\n        vec4 color0 = texture2D(sTexture, texCoord);\n        vec4 color1 = texture2D(sTexture, texCoord + texelOffset);\n        vec4 color2 = texture2D(sTexture, texCoord + texelOffset * 2.0);\n        vec4 color3 = texture2D(sTexture, texCoord + texelOffset * 3.0);\n\n        float y0 = dot(color0.rgb, COEF_Y);\n        float y1 = dot(color1.rgb, COEF_Y);\n        float y2 = dot(color2.rgb, COEF_Y);\n        float y3 = dot(color3.rgb, COEF_Y);\n        gl_FragColor = vec4(y0, y1, y2, y3);\n    } else {\n        vec2 texCoord = vec2(vTextureCoord.x, (vTextureCoord.y - UV_DIVIDE_LINE) * 3.0);\n        vec4 color0 = texture2D(sTexture, texCoord);\n        vec4 color1 = texture2D(sTexture, texCoord + texelOffset);\n        vec4 color2 = texture2D(sTexture, texCoord + texelOffset * 2.0);\n        vec4 color3 = texture2D(sTexture, texCoord + texelOffset * 3.0);\n\n        float v0 = dot(color0.rgb, COEF_V) + 0.5;\n        float u0 = dot(color1.rgb, COEF_U) + 0.5;\n        float v1 = dot(color2.rgb, COEF_V) + 0.5;\n        float u1 = dot(color3.rgb, COEF_U) + 0.5;\n        gl_FragColor = vec4(u0, v0, u1, v1);\n    }\n}";
    private int mFbTextureId;
    private FrameBuffer mFrameBuffer;
    ByteBuffer mImageBuffer;
    private final int mImageHeight;
    private final int mImageWidth;
    private long mLastDetectTime;

    @NonNull
    private Params mParams;
    private final int mTextureHeight;
    private final int mTextureWidth;
    int mUOffsetHandle;

    public interface Callback extends Serializable {
        void onDetectPureColor(DetectResult detectResult);
    }

    public class DetectResult {
        public boolean isPureColor;
        public long pts;

        public DetectResult(long j, boolean z) {
            this.pts = j;
            this.isPureColor = z;
        }
    }

    public PureColorDetector(int i) {
        super(i);
        this.mFrameBuffer = null;
        this.mFbTextureId = -1;
        this.mImageWidth = 160;
        this.mImageHeight = 160;
        this.mTextureWidth = 40;
        this.mTextureHeight = 240;
        this.mImageBuffer = ByteBuffer.allocate(38400);
        this.mParams = new Params();
        this.mLastDetectTime = -1L;
        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "PureColorDetector construct, tex type: " + this.mTexType);
    }

    private Pair<Double, Double> calMaxFrequencyAndColorRange(int[] iArr) {
        long j = 0;
        int iMax = 0;
        int i = 0;
        for (int i2 : iArr) {
            iMax = Math.max(iMax, i2);
            j += i2;
            this.mParams.getClass();
            if (i2 > 10) {
                i++;
            }
        }
        return new Pair<>(Double.valueOf(iMax / j), Double.valueOf(i / iArr.length));
    }

    private void detectPuleColor() {
        int i = 256 >> this.mParams.histogramStep;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        int[] iArr3 = new int[i];
        byte[] bArrArray = this.mImageBuffer.array();
        boolean z = false;
        for (int i2 = 0; i2 < 160; i2++) {
            for (int i3 = 0; i3 < 160; i3++) {
                int i4 = (bArrArray[(i2 * 160) + i3] & UByte.MAX_VALUE) >> this.mParams.histogramStep;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        for (int i5 = 160; i5 < 240.0d; i5++) {
            for (int i6 = 0; i6 < 160; i6 += 2) {
                int i7 = (i5 * 160) + i6;
                int i8 = bArrArray[i7] & UByte.MAX_VALUE;
                int i9 = this.mParams.histogramStep;
                int i10 = i8 >> i9;
                int i11 = (bArrArray[i7 + 1] & UByte.MAX_VALUE) >> i9;
                iArr2[i10] = iArr2[i10] + 1;
                iArr3[i11] = iArr3[i11] + 1;
            }
        }
        Pair<Double, Double> pairCalMaxFrequencyAndColorRange = calMaxFrequencyAndColorRange(iArr);
        Pair<Double, Double> pairCalMaxFrequencyAndColorRange2 = calMaxFrequencyAndColorRange(iArr2);
        Pair<Double, Double> pairCalMaxFrequencyAndColorRange3 = calMaxFrequencyAndColorRange(iArr3);
        int i12 = this.mParams.detectOperate;
        if (i12 != 0 ? !(i12 != 1 || ((((Double) pairCalMaxFrequencyAndColorRange.first).doubleValue() <= this.mParams.maxFreqColorRatioY && ((Double) pairCalMaxFrequencyAndColorRange.second).doubleValue() >= this.mParams.colorRangeRatioY) || ((((Double) pairCalMaxFrequencyAndColorRange2.first).doubleValue() <= this.mParams.maxFreqColorRatioUV && ((Double) pairCalMaxFrequencyAndColorRange2.second).doubleValue() >= this.mParams.colorRangeRatioUV) || (((Double) pairCalMaxFrequencyAndColorRange3.first).doubleValue() <= this.mParams.maxFreqColorRatioUV && ((Double) pairCalMaxFrequencyAndColorRange3.second).doubleValue() >= this.mParams.colorRangeRatioUV)))) : !(((Double) pairCalMaxFrequencyAndColorRange.first).doubleValue() <= this.mParams.maxFreqColorRatioY && ((Double) pairCalMaxFrequencyAndColorRange.second).doubleValue() >= this.mParams.colorRangeRatioY && ((Double) pairCalMaxFrequencyAndColorRange2.first).doubleValue() <= this.mParams.maxFreqColorRatioUV && ((Double) pairCalMaxFrequencyAndColorRange2.second).doubleValue() >= this.mParams.colorRangeRatioUV && ((Double) pairCalMaxFrequencyAndColorRange3.first).doubleValue() <= this.mParams.maxFreqColorRatioUV && ((Double) pairCalMaxFrequencyAndColorRange3.second).doubleValue() >= this.mParams.colorRangeRatioUV)) {
            z = true;
        }
        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "PureColorDetector detected: " + z + ", y max freq: " + pairCalMaxFrequencyAndColorRange.first + " color range: " + pairCalMaxFrequencyAndColorRange.second + ", u max freq: " + pairCalMaxFrequencyAndColorRange2.first + " color range: " + pairCalMaxFrequencyAndColorRange2.second + ", v max freq: " + pairCalMaxFrequencyAndColorRange3.first + " color range: " + pairCalMaxFrequencyAndColorRange3.second);
        Callback callback = this.mParams.callback;
        if (callback == null) {
            return;
        }
        callback.onDetectPureColor(new DetectResult(this.mSurfaceTexture.getTimestamp(), z));
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        return i != 11001 ? super.getStringOption(i) : RGBA2NV12Shader;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        super.init(bundle);
        if (this.mFrameBuffer == null) {
            this.mFrameBuffer = new FrameBuffer();
            this.mFbTextureId = TexGLUtils.genTexture(3553);
            GLES20.glTexImage2D(3553, 0, 6408, 40, 240, 0, 6408, 5121, null);
        }
        this.mUOffsetHandle = GLES20.glGetUniformLocation(this.mProgram, "uOffset");
        this.mInTextureTarget = 3553;
        this.mLastDetectTime = -1L;
        return 0;
    }

    public void process(EffectTexture effectTexture) {
        long jNanoTime = System.nanoTime();
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return;
        }
        Params pureColorDetectorParams = videoSurfaceTexture.getPureColorDetectorParams();
        this.mParams = pureColorDetectorParams;
        if (pureColorDetectorParams != null && pureColorDetectorParams.enable == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.mLastDetectTime;
            if (j == -1) {
                this.mLastDetectTime = jCurrentTimeMillis;
                return;
            }
            if (jCurrentTimeMillis - j < this.mParams.interval) {
                return;
            }
            this.mLastDetectTime = jCurrentTimeMillis;
            if (this.mSurfaceTexture.getIntOption(126, this.mEffectType) == -1) {
                this.mSurfaceTexture.setOption(126, this.mEffectType, 0);
            }
            if (effectTexture.getTexTarget() != this.mInTextureTarget) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "error, texture miss match, accept:" + this.mInTextureTarget + ",in:" + effectTexture.getTexTarget());
                this.mSurfaceTexture.notifyError(12, this.mEffectType, "error, texture miss match, accept:" + this.mInTextureTarget + ",in:" + effectTexture.getTexTarget());
                return;
            }
            if (this.mProgram == 0) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "program error,don't process,filter:" + this.mEffectType);
                this.mSurfaceTexture.notifyError(13, this.mEffectType, "program error,don't process,filter:" + this.mEffectType);
                return;
            }
            int iCheckGLError = TexGLUtils.checkGLError(this.mTexType, "filter process start,type:" + this.mEffectType);
            if (iCheckGLError != 0) {
                this.mGLError = -1;
                this.mSurfaceTexture.notifyError(iCheckGLError, this.mEffectType, "");
                return;
            }
            this.mViewPortWidth = 40;
            this.mViewPortHeight = 240;
            this.mViewPortX = 0;
            this.mViewPortY = 0;
            this.mFrameBuffer.bindTexture(this.mFbTextureId);
            GLES20.glUseProgram(this.mProgram);
            if (this.mNeedClear) {
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(16384);
            }
            GLES20.glViewport(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
            this.mTriangleVertices.position(this.TRIANGLE_VERTICES_DATA_POS_OFFSET);
            GLES20.glVertexAttribPointer(this.maPositionHandle, 3, 5126, false, this.TRIANGLE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTriangleVertices);
            GLES20.glEnableVertexAttribArray(this.maPositionHandle);
            this.mTextureVertices.position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
            GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, this.TEXTURE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTextureVertices);
            GLES20.glEnableVertexAttribArray(this.maTextureHandle);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(this.mInTextureTarget, effectTexture.getTexID());
            GLES20.glTexParameteri(this.mInTextureTarget, 10241, this.mTextureMinFilter);
            GLES20.glTexParameteri(this.mInTextureTarget, Data.MAX_DATA_BYTES, this.mTextureMagFilter);
            GLES20.glUniform1i(this.mInputTextureHandle, 0);
            GLES20.glUniform1f(this.mUOffsetHandle, 1.0f / effectTexture.getWidth());
            this.mFrameBuffer.bindTexture2D(this.mFbTextureId);
            int iCheckGLError2 = TexGLUtils.checkGLError(this.mTexType, "filter glDrawArrays before,type:" + this.mEffectType);
            if (iCheckGLError2 == 0) {
                GLES20.glDrawArrays(5, 0, 4);
                this.mGLError = 0;
            } else {
                this.mGLError = -1;
                this.mSurfaceTexture.notifyError(iCheckGLError2, this.mEffectType, "filter glDrawArrays before,type:" + this.mEffectType);
            }
            GLES20.glBindTexture(this.mInTextureTarget, 0);
            GLES20.glDisableVertexAttribArray(this.maPositionHandle);
            GLES20.glDisableVertexAttribArray(this.maTextureHandle);
            GLES20.glFinish();
            this.mImageBuffer.rewind();
            GLES20.glReadPixels(0, 0, 40, 240, 6408, 5121, this.mImageBuffer);
            detectPuleColor();
            this.mFrameBuffer.unbindTexture2D();
            int iCheckGLError3 = TexGLUtils.checkGLError(this.mTexType, "filter glDrawArrays after,type:" + this.mEffectType);
            if (this.mGLError == 0 && iCheckGLError3 == 0) {
                this.mSurfaceTexture.setOption(19, this.mEffectType, 1);
                effectTexture.giveBack();
            } else {
                this.mSurfaceTexture.notifyError(iCheckGLError3, this.mEffectType, "filter glDrawArrays after,type:" + this.mEffectType);
                this.mGLError = -1;
            }
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "pure color detect cost: " + (jNanoTime2 / 1000000.0f) + " ms");
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "PureColorDetector release, tex type: " + this.mTexType);
        if (this.mFrameBuffer != null) {
            TexGLUtils.deleteTexture(this.mFbTextureId);
            this.mFrameBuffer.release();
            this.mFrameBuffer = null;
        }
        return super.release();
    }

    public static class Params {
        public Callback callback;
        public double colorRangeRatioUV;
        public double colorRangeRatioY;
        public int detectOperate;
        public int enable;
        public int histogramStep;
        public int interval;
        public double maxFreqColorRatioUV;
        public double maxFreqColorRatioY;
        public final int minPixelCount;
        public int uploadAllInfo;

        public Params() {
            this.enable = 0;
            this.interval = 1000;
            this.detectOperate = 0;
            this.histogramStep = 2;
            this.maxFreqColorRatioUV = 0.9d;
            this.maxFreqColorRatioY = 0.3d;
            this.colorRangeRatioUV = 0.06d;
            this.colorRangeRatioY = 0.1d;
            this.uploadAllInfo = 0;
            this.minPixelCount = 10;
            this.callback = null;
        }

        public void setToBundle(@NonNull Bundle bundle) {
            bundle.putInt("Enable", this.enable);
            bundle.putInt("Interval", this.interval);
            bundle.putInt("DetectOperate", this.detectOperate);
            bundle.putInt("HistogramStep", this.histogramStep);
            bundle.putDouble("MaxFreqColorRatioUV", this.maxFreqColorRatioUV);
            bundle.putDouble("MaxFreqColorRatioY", this.maxFreqColorRatioY);
            bundle.putDouble("ColorRangeRatioUV", this.colorRangeRatioUV);
            bundle.putDouble("ColorRangeRatioY", this.colorRangeRatioY);
            bundle.putInt("UploadAllInfo", this.uploadAllInfo);
            bundle.putSerializable(TextureRenderKeys.KEY_IS_CALLBACK, this.callback);
        }

        public Params(@Nullable JSONObject jSONObject, @Nullable Callback callback) {
            this.enable = 0;
            this.interval = 1000;
            this.detectOperate = 0;
            this.histogramStep = 2;
            this.maxFreqColorRatioUV = 0.9d;
            this.maxFreqColorRatioY = 0.3d;
            this.colorRangeRatioUV = 0.06d;
            this.colorRangeRatioY = 0.1d;
            this.uploadAllInfo = 0;
            this.minPixelCount = 10;
            this.callback = null;
            if (jSONObject == null) {
                return;
            }
            this.callback = callback;
            this.enable = jSONObject.optInt("Enable", 0);
            this.interval = jSONObject.optInt("Interval", this.interval);
            this.detectOperate = jSONObject.optInt("DetectOperate", this.detectOperate);
            this.histogramStep = jSONObject.optInt("HistogramStep", this.histogramStep);
            this.maxFreqColorRatioUV = jSONObject.optDouble("MaxFreqColorRatioUV", this.maxFreqColorRatioUV);
            this.maxFreqColorRatioY = jSONObject.optDouble("MaxFreqColorRatioY", this.maxFreqColorRatioY);
            this.colorRangeRatioUV = jSONObject.optDouble("ColorRangeRatioUV", this.colorRangeRatioUV);
            this.colorRangeRatioY = jSONObject.optDouble("ColorRangeRatioY", this.colorRangeRatioY);
            this.uploadAllInfo = jSONObject.optInt("UploadAllInfo", this.uploadAllInfo);
        }

        public Params(@Nullable Bundle bundle) {
            this.enable = 0;
            this.interval = 1000;
            this.detectOperate = 0;
            this.histogramStep = 2;
            this.maxFreqColorRatioUV = 0.9d;
            this.maxFreqColorRatioY = 0.3d;
            this.colorRangeRatioUV = 0.06d;
            this.colorRangeRatioY = 0.1d;
            this.uploadAllInfo = 0;
            this.minPixelCount = 10;
            this.callback = null;
            if (bundle == null) {
                return;
            }
            this.enable = bundle.getInt("Enable", 0);
            this.interval = bundle.getInt("Interval", this.interval);
            this.detectOperate = bundle.getInt("DetectOperate", this.detectOperate);
            this.histogramStep = bundle.getInt("HistogramStep", this.histogramStep);
            this.maxFreqColorRatioUV = bundle.getDouble("MaxFreqColorRatioUV", this.maxFreqColorRatioUV);
            this.maxFreqColorRatioY = bundle.getDouble("MaxFreqColorRatioY", this.maxFreqColorRatioY);
            this.colorRangeRatioUV = bundle.getDouble("ColorRangeRatioUV", this.colorRangeRatioUV);
            this.colorRangeRatioY = bundle.getDouble("ColorRangeRatioY", this.colorRangeRatioY);
            this.uploadAllInfo = bundle.getInt("UploadAllInfo", this.uploadAllInfo);
            this.callback = (Callback) bundle.getSerializable(TextureRenderKeys.KEY_IS_CALLBACK);
        }
    }
}
