package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;

/* loaded from: classes3.dex */
public class GLSelectiveGaussianBlurFilterOpt extends GLGaussianBlurFilter {
    private final String fragmentShaderEmptyFunc;
    private final String fragmentShaderGaussianFunc;
    private final String fragmentShaderMainFunc;
    private final String fragmentShaderParam;
    private float mDisplayHeight;
    private float mDisplayWidth;
    private float mDisplayX;
    private float mDisplayY;
    protected boolean mEnableSecondPass;
    private EffectTexture mFirstGauBlurTexture;
    private int mGauBlurLongTexLength;
    private int mGaussianBlurTexHeight;
    private int mGaussianBlurTexWidth;
    public int mHeightFit;
    private int mHeightFitLoc;
    private int mHeightFitLocV;
    protected int mInTexHeight;
    protected int mInTexWidth;
    protected float[] mLayoutCoord;
    private int mLayoutCoordLoc;
    private int mMiddleLoc;
    private int mProcessStageLoc;
    private int mProcessStageLocV;
    private EffectTexture mSecondGauBlurTexture;
    protected int mSurfaceHeight;
    protected int mSurfaceWidth;
    private final String vertexShaderParam;

    public GLSelectiveGaussianBlurFilterOpt(int i) {
        super(i);
        this.vertexShaderParam = "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec4 vTextureCoordGau;\nuniform vec4 layoutCoord;//x,y,w,h\nuniform int processStageV;//0:stage1;1:stage2\nuniform int heightFitV;//SurfaceRatio > TexRatio\nuniform float middle;\nvarying float middleF;\nvoid main() {\n \tgl_Position =  aPosition;\n\tvTextureCoord = aTextureCoord.xy;\n\tvec4 realCoord = vec4(aTextureCoord.xy,aTextureCoord.xy);\n\tif (processStageV == 0) {\n\t\tif (heightFitV == 1) {\n\t\t\tfloat ycoordb = -(((vTextureCoord.y / middle * layoutCoord.y) - layoutCoord.y) / layoutCoord.w);\n\t\t\tfloat ycoordt =  2.0 - ((((vTextureCoord.y - middle) / (1.0 - middle) * (1.0 - layoutCoord.y - layoutCoord.w) + (layoutCoord.y + layoutCoord.w)) -layoutCoord.y) / layoutCoord.w);\n\t\t\trealCoord.y = ycoordb;\n\t\t\trealCoord.w = ycoordt;\n\t\t}\n\t}\n\tmiddleF = middle;\n\tvTextureCoordGau = realCoord;\n}\n";
        this.fragmentShaderParam = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float gaussianAlpha;\nuniform int processStage;//0:stage1;1:stage2\nuniform int heightFit;//SurfaceRatio > TexRatio\nvarying vec4 vTextureCoordGau;\nvarying float middleF;";
        this.fragmentShaderMainFunc = " void main() {\n     vec2 resetCoord = vec2(vTextureCoord.x, vTextureCoord.y);\n    if (processStage == 0)\n    {\n        if (heightFit == 1) {\n            if (vTextureCoord.y <= middleF) {\n                resetCoord = vec2(vTextureCoordGau.x, vTextureCoordGau.y);\n            } else {\n                resetCoord = vec2(vTextureCoordGau.z, vTextureCoordGau.w);\n            }\n        } else {\n            resetCoord = vec2(vTextureCoord.x, vTextureCoord.y);\n        }\n    }\n    vec4 oriColor = texture2D(sTexture, resetCoord);\n    gl_FragColor = gaussianBlurKernel(oriColor, resetCoord);\n }";
        this.fragmentShaderGaussianFunc = "uniform float gaussianWeights[44];\nuniform int radius;\nuniform vec2 texelOffset;\nvec4 gaussianBlurKernel(vec4 oriColor, vec2 texCoord) {\n    int curRadius = radius;\n    vec4 sum = oriColor * gaussianWeights[0];\n    for (int i = 1; i <= curRadius; i++) {\n        vec2 stepOffset = vec2(texelOffset.x * float(i), texelOffset.y * float(i));\n        sum += texture2D(sTexture, texCoord + stepOffset) * gaussianWeights[i];\n        sum += texture2D(sTexture, texCoord - stepOffset) * gaussianWeights[i];\n    }\n    return sum;\n}\n";
        this.fragmentShaderEmptyFunc = "vec4 gaussianBlurKernel(vec4 oriColor, vec2 texCoord) {\n    return oriColor;\n}\n";
        this.mDisplayX = -1.0f;
        this.mLayoutCoord = null;
        this.mLayoutCoordLoc = -1;
        this.mProcessStageLoc = -1;
        this.mProcessStageLocV = -1;
        this.mEnableSecondPass = false;
        this.mInTexHeight = -1;
        this.mInTexWidth = -1;
        this.mSurfaceHeight = -1;
        this.mSurfaceWidth = -1;
        this.mFirstGauBlurTexture = null;
        this.mSecondGauBlurTexture = null;
        this.mGaussianBlurTexWidth = 0;
        this.mGaussianBlurTexHeight = 0;
        this.mGauBlurLongTexLength = 320;
        this.mHeightFit = 0;
        this.mHeightFitLoc = -1;
        this.mHeightFitLocV = -1;
        this.mMiddleLoc = -1;
        this.mEffectType = 15;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new GLSelectiveGaussianBlurFilter");
    }

    private EffectTexture _genTexture(int i, int i2, Bundle bundle) {
        return _genTexture(i, i2, 6408, 6408, 5121, bundle);
    }

    private void _releaseEffectTex(EffectTexture effectTexture) {
        if (effectTexture != null) {
            TexGLUtils.deleteTexture(effectTexture.getTexID());
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "onTextureReturn delTex:" + effectTexture);
        }
    }

    private void cacluGauBlurTexSize(float f, float f2, int i) {
        if (i != 0 || f < f2) {
            return;
        }
        float f3 = this.mSurfaceHeight;
        int i2 = this.mSurfaceWidth;
        float f4 = f3 - (i2 * f2);
        if (f4 > i2) {
            int i3 = this.mGauBlurLongTexLength;
            this.mGaussianBlurTexHeight = i3;
            this.mGaussianBlurTexWidth = (int) (i3 * (i2 / f4));
        } else {
            int i4 = this.mGauBlurLongTexLength;
            this.mGaussianBlurTexWidth = i4;
            this.mGaussianBlurTexHeight = (int) (i4 * (f4 / i2));
        }
    }

    private void updateLayoutCoord(float f, float f2, int i, float f3, float[] fArr) {
        if (i == 0) {
            if (f >= f2) {
                float f4 = f2 / f;
                fArr[0] = 0.0f;
                fArr[1] = (1.0f - f4) * f3;
                fArr[2] = 1.0f;
                fArr[3] = f4;
                return;
            }
            float f5 = f / f2;
            fArr[0] = (1.0f - f5) * f3;
            fArr[1] = 0.0f;
            fArr[2] = f5;
            fArr[3] = 1.0f;
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    @Nullable
    public EffectTexture genTexture() {
        if (this.mGaussianBlurTexWidth == 0 || this.mGaussianBlurTexHeight == 0) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "gaussianBlur size invaild");
        }
        int i = this.mProcessStage;
        if (i == 0) {
            EffectTexture effectTexture = this.mFirstGauBlurTexture;
            if (effectTexture == null || effectTexture.getWidth() != this.mGaussianBlurTexWidth || this.mFirstGauBlurTexture.getHeight() != this.mGaussianBlurTexHeight) {
                EffectTexture effectTexture2 = this.mFirstGauBlurTexture;
                if (effectTexture2 != null) {
                    _releaseEffectTex(effectTexture2);
                    this.mFirstGauBlurTexture = null;
                }
                VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                if (videoSurfaceTexture != null) {
                    this.mFirstGauBlurTexture = _genTexture(this.mGaussianBlurTexWidth, this.mGaussianBlurTexHeight, videoSurfaceTexture.getIntOption(130), this.mOutTexRect);
                } else {
                    this.mFirstGauBlurTexture = _genTexture(this.mGaussianBlurTexWidth, this.mGaussianBlurTexHeight, this.mOutTexRect);
                }
            }
            return this.mFirstGauBlurTexture;
        }
        if (i != 1) {
            return null;
        }
        EffectTexture effectTexture3 = this.mSecondGauBlurTexture;
        if (effectTexture3 == null || effectTexture3.getWidth() != this.mGaussianBlurTexWidth || this.mSecondGauBlurTexture.getHeight() != this.mGaussianBlurTexHeight) {
            EffectTexture effectTexture4 = this.mSecondGauBlurTexture;
            if (effectTexture4 != null) {
                _releaseEffectTex(effectTexture4);
                this.mSecondGauBlurTexture = null;
            }
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                this.mSecondGauBlurTexture = _genTexture(this.mGaussianBlurTexWidth, this.mGaussianBlurTexHeight, videoSurfaceTexture2.getIntOption(130), this.mOutTexRect);
            } else {
                this.mSecondGauBlurTexture = _genTexture(this.mGaussianBlurTexWidth, this.mGaussianBlurTexHeight, this.mOutTexRect);
            }
        }
        return this.mSecondGauBlurTexture;
    }

    public EffectTexture getSecondGauBlurTexture() {
        return this.mSecondGauBlurTexture;
    }

    @Override // com.ss.texturerender.effect.GLGaussianBlurFilter, com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i == 11000) {
            return "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec4 vTextureCoordGau;\nuniform vec4 layoutCoord;//x,y,w,h\nuniform int processStageV;//0:stage1;1:stage2\nuniform int heightFitV;//SurfaceRatio > TexRatio\nuniform float middle;\nvarying float middleF;\nvoid main() {\n \tgl_Position =  aPosition;\n\tvTextureCoord = aTextureCoord.xy;\n\tvec4 realCoord = vec4(aTextureCoord.xy,aTextureCoord.xy);\n\tif (processStageV == 0) {\n\t\tif (heightFitV == 1) {\n\t\t\tfloat ycoordb = -(((vTextureCoord.y / middle * layoutCoord.y) - layoutCoord.y) / layoutCoord.w);\n\t\t\tfloat ycoordt =  2.0 - ((((vTextureCoord.y - middle) / (1.0 - middle) * (1.0 - layoutCoord.y - layoutCoord.w) + (layoutCoord.y + layoutCoord.w)) -layoutCoord.y) / layoutCoord.w);\n\t\t\trealCoord.y = ycoordb;\n\t\t\trealCoord.w = ycoordt;\n\t\t}\n\t}\n\tmiddleF = middle;\n\tvTextureCoordGau = realCoord;\n}\n";
        }
        if (i != 11001) {
            return super.getStringOption(i);
        }
        if (this.mSigma == 1.0f) {
            return "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float gaussianAlpha;\nuniform int processStage;//0:stage1;1:stage2\nuniform int heightFit;//SurfaceRatio > TexRatio\nvarying vec4 vTextureCoordGau;\nvarying float middleF;vec4 gaussianBlurKernel(vec4 oriColor, vec2 texCoord) {\n    return oriColor;\n}\n void main() {\n     vec2 resetCoord = vec2(vTextureCoord.x, vTextureCoord.y);\n    if (processStage == 0)\n    {\n        if (heightFit == 1) {\n            if (vTextureCoord.y <= middleF) {\n                resetCoord = vec2(vTextureCoordGau.x, vTextureCoordGau.y);\n            } else {\n                resetCoord = vec2(vTextureCoordGau.z, vTextureCoordGau.w);\n            }\n        } else {\n            resetCoord = vec2(vTextureCoord.x, vTextureCoord.y);\n        }\n    }\n    vec4 oriColor = texture2D(sTexture, resetCoord);\n    gl_FragColor = gaussianBlurKernel(oriColor, resetCoord);\n }";
        }
        return "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float gaussianAlpha;\nuniform int processStage;//0:stage1;1:stage2\nuniform int heightFit;//SurfaceRatio > TexRatio\nvarying vec4 vTextureCoordGau;\nvarying float middleF;uniform float gaussianWeights[44];\nuniform int radius;\nuniform vec2 texelOffset;\nvec4 gaussianBlurKernel(vec4 oriColor, vec2 texCoord) {\n    int curRadius = radius;\n    vec4 sum = oriColor * gaussianWeights[0];\n    for (int i = 1; i <= curRadius; i++) {\n        vec2 stepOffset = vec2(texelOffset.x * float(i), texelOffset.y * float(i));\n        sum += texture2D(sTexture, texCoord + stepOffset) * gaussianWeights[i];\n        sum += texture2D(sTexture, texCoord - stepOffset) * gaussianWeights[i];\n    }\n    return sum;\n}\n void main() {\n     vec2 resetCoord = vec2(vTextureCoord.x, vTextureCoord.y);\n    if (processStage == 0)\n    {\n        if (heightFit == 1) {\n            if (vTextureCoord.y <= middleF) {\n                resetCoord = vec2(vTextureCoordGau.x, vTextureCoordGau.y);\n            } else {\n                resetCoord = vec2(vTextureCoordGau.z, vTextureCoordGau.w);\n            }\n        } else {\n            resetCoord = vec2(vTextureCoord.x, vTextureCoord.y);\n        }\n    }\n    vec4 oriColor = texture2D(sTexture, resetCoord);\n    gl_FragColor = gaussianBlurKernel(oriColor, resetCoord);\n }";
    }

    @Override // com.ss.texturerender.effect.GLGaussianBlurFilter, com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        this.mInTextureTarget = 3553;
        this.mSigma = bundle.getFloat(TextureRenderKeys.KEY_IS_STRENGTH_FLOAT, -1.0f);
        if (this.mLayoutCoord == null) {
            this.mLayoutCoord = new float[4];
        }
        if (bundle.containsKey(TextureRenderKeys.KEY_IS_X)) {
            this.mDisplayX = bundle.getFloat(TextureRenderKeys.KEY_IS_X, 0.0f);
            this.mDisplayY = bundle.getFloat(TextureRenderKeys.KEY_IS_Y, 0.0f);
            this.mDisplayWidth = bundle.getFloat("width", 1.0f);
            this.mDisplayHeight = bundle.getFloat("height", 1.0f);
        } else {
            this.mLayoutAspectRatio = bundle.getFloat(TextureRenderKeys.KEY_IS_ASPECT_RATIO, 0.5f);
        }
        this.mGauBlurLongTexLength = bundle.getInt(TextureRenderKeys.KEY_IS_SELECT_GAUSSBLUR_TEX_LENGTH, 320);
        int iInit = super.init(bundle);
        if (iInit == 0) {
            this.mLayoutCoordLoc = GLES20.glGetUniformLocation(this.mProgram, "layoutCoord");
            this.mProcessStageLoc = GLES20.glGetUniformLocation(this.mProgram, "processStage");
            this.mHeightFitLoc = GLES20.glGetUniformLocation(this.mProgram, "heightFit");
            this.mProcessStageLocV = GLES20.glGetUniformLocation(this.mProgram, "processStageV");
            this.mHeightFitLocV = GLES20.glGetUniformLocation(this.mProgram, "heightFitV");
            this.mMiddleLoc = GLES20.glGetUniformLocation(this.mProgram, "middle");
        }
        GLES20.glUseProgram(this.mProgram);
        return iInit;
    }

    @Override // com.ss.texturerender.effect.GLGaussianBlurFilter, com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        GLSelectiveGaussianBlurFilterOpt gLSelectiveGaussianBlurFilterOpt;
        if (this.mProcessStage == 0) {
            float f = this.mDisplayX;
            if (f < 0.0f) {
                gLSelectiveGaussianBlurFilterOpt = this;
                gLSelectiveGaussianBlurFilterOpt.updateLayoutCoord((this.mSurfaceHeight * 1.0f) / this.mSurfaceWidth, (this.mInTexHeight * 1.0f) / this.mInTexWidth, 0, this.mLayoutAspectRatio, this.mLayoutCoord);
            } else {
                gLSelectiveGaussianBlurFilterOpt = this;
                float[] fArr = gLSelectiveGaussianBlurFilterOpt.mLayoutCoord;
                fArr[0] = f;
                fArr[1] = gLSelectiveGaussianBlurFilterOpt.mDisplayY;
                fArr[2] = gLSelectiveGaussianBlurFilterOpt.mDisplayWidth;
                fArr[3] = gLSelectiveGaussianBlurFilterOpt.mDisplayHeight;
            }
        } else {
            gLSelectiveGaussianBlurFilterOpt = this;
        }
        int i = gLSelectiveGaussianBlurFilterOpt.mLayoutCoordLoc;
        float[] fArr2 = gLSelectiveGaussianBlurFilterOpt.mLayoutCoord;
        GLES20.glUniform4f(i, fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
        int i2 = gLSelectiveGaussianBlurFilterOpt.mProcessStageLoc;
        if (i2 >= 0) {
            GLES20.glUniform1i(i2, gLSelectiveGaussianBlurFilterOpt.mProcessStage);
            GLES20.glUniform1i(gLSelectiveGaussianBlurFilterOpt.mProcessStageLocV, gLSelectiveGaussianBlurFilterOpt.mProcessStage);
        }
        GLES20.glUniform1i(gLSelectiveGaussianBlurFilterOpt.mHeightFitLoc, gLSelectiveGaussianBlurFilterOpt.mHeightFit);
        GLES20.glUniform1i(gLSelectiveGaussianBlurFilterOpt.mHeightFitLocV, gLSelectiveGaussianBlurFilterOpt.mHeightFit);
        float[] fArr3 = gLSelectiveGaussianBlurFilterOpt.mLayoutCoord;
        float f2 = fArr3[3];
        GLES20.glUniform1f(gLSelectiveGaussianBlurFilterOpt.mMiddleLoc, 1.0f - f2 > 0.0f ? fArr3[1] / (1.0f - f2) : 0.0f);
        TexGLUtils.checkGLError(gLSelectiveGaussianBlurFilterOpt.mTexType, "filter glDrawArrays before,type:" + gLSelectiveGaussianBlurFilterOpt.mEffectType);
        return super.onDrawFrameBefore();
    }

    @Override // com.ss.texturerender.effect.GLGaussianBlurFilter, com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        this.mInTexWidth = effectTexture.getWidth();
        this.mInTexHeight = effectTexture.getHeight();
        this.mSurfaceWidth = this.mSurfaceTexture.getViewportWidth();
        int viewportHeight = this.mSurfaceTexture.getViewportHeight();
        this.mSurfaceHeight = viewportHeight;
        if ((viewportHeight * 1.0f) / this.mSurfaceWidth >= (this.mInTexHeight * 1.0f) / this.mInTexWidth) {
            this.mHeightFit = 1;
        } else {
            this.mHeightFit = 0;
        }
        return processWithTwoPass(effectTexture, frameBuffer, false, false, false, true);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        EffectTexture effectTexture = this.mFirstGauBlurTexture;
        if (effectTexture != null) {
            _releaseEffectTex(effectTexture);
            this.mFirstGauBlurTexture = null;
        }
        EffectTexture effectTexture2 = this.mSecondGauBlurTexture;
        if (effectTexture2 != null) {
            _releaseEffectTex(effectTexture2);
            this.mSecondGauBlurTexture = null;
        }
        return super.release();
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int updateRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        if (this.mProcessStage == 0) {
            cacluGauBlurTexSize((this.mSurfaceHeight * 1.0f) / this.mSurfaceWidth, (this.mInTexHeight * 1.0f) / this.mInTexWidth, 0);
        }
        int i = this.mGaussianBlurTexWidth;
        this.mViewPortWidth = i;
        int i2 = this.mGaussianBlurTexHeight;
        this.mViewPortHeight = i2;
        this.mViewPortX = 0;
        this.mViewPortY = 0;
        this.mOutTexWidth = i;
        this.mOutTexHeight = i2;
        return 0;
    }

    private EffectTexture _genTexture(int i, int i2, int i3, Bundle bundle) {
        return i3 >= 10 ? _genTexture(i, i2, 32857, 6408, 33640, bundle) : _genTexture(i, i2, bundle);
    }

    private EffectTexture _genTexture(int i, int i2, int i3, int i4, int i5, Bundle bundle) {
        int iGenTexture = TexGLUtils.genTexture(3553);
        GLES20.glBindTexture(3553, iGenTexture);
        GLES20.glTexImage2D(3553, 0, i3, i, i2, 0, i4, i5, null);
        EffectTexture effectTexture = new EffectTexture(null, iGenTexture, i, i2, 3553, i3, i4, i5, bundle);
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "genTexture:" + effectTexture.toString());
        return effectTexture;
    }
}
