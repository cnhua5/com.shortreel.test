package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;

/* loaded from: classes3.dex */
public class GLLut3DFilter extends GLDefaultFilter {
    private final String fragmentShader;
    private int mLutTextureHandle;
    private int mLutTextureId;
    private float mStrength;
    private int mStrengthHandle;
    private final String vertexShader;

    public GLLut3DFilter(int i) {
        super(i, 2);
        this.vertexShader = "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position =  aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}\n";
        this.fragmentShader = "#version 300 es\nprecision mediump float;\nuniform sampler2D sTexture;\nuniform mediump sampler3D lutTexture;\nin vec2 vTextureCoord;\nuniform float strength;\nout vec4 fragColor;\nvoid main() {\n    vec4 inputTexColor = texture(sTexture, vTextureCoord);\n    highp vec3 coord = 0.96969696969f * inputTexColor.rgb + 0.01515151515f;\n    vec4 newColor = texture(lutTexture, coord);\n    fragColor = mix(inputTexColor, vec4(newColor.rgb, inputTexColor.w), strength);\n}";
        this.mStrength = 1.0f;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new GLLut3DFilter");
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        return i != 11000 ? i != 11001 ? super.getStringOption(i) : "#version 300 es\nprecision mediump float;\nuniform sampler2D sTexture;\nuniform mediump sampler3D lutTexture;\nin vec2 vTextureCoord;\nuniform float strength;\nout vec4 fragColor;\nvoid main() {\n    vec4 inputTexColor = texture(sTexture, vTextureCoord);\n    highp vec3 coord = 0.96969696969f * inputTexColor.rgb + 0.01515151515f;\n    vec4 newColor = texture(lutTexture, coord);\n    fragColor = mix(inputTexColor, vec4(newColor.rgb, inputTexColor.w), strength);\n}" : "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position =  aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}\n";
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        if (super.init(bundle) != 0) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture == null) {
                return -1;
            }
            videoSurfaceTexture.notifyInitError(10, this.mEffectType, "super.init(bundle) != TR_OK");
            return -1;
        }
        this.mStrengthHandle = GLES20.glGetUniformLocation(this.mProgram, TextureRenderKeys.KEY_IS_STRENGTH_FLOAT);
        this.mLutTextureHandle = GLES20.glGetUniformLocation(this.mProgram, "lutTexture");
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init = " + bundle);
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(32879, this.mLutTextureId);
        GLES20.glUniform1i(this.mLutTextureHandle, 1);
        GLES20.glUniform1f(this.mStrengthHandle, this.mStrength);
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.currentEffectProcessBegin(this.mEffectType);
        }
        if (this.mLutTextureId > 0) {
            effectTexture = super.process(effectTexture, frameBuffer);
        } else {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "process failed, invalid lutTexture");
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                videoSurfaceTexture2.notifyError(7, this.mEffectType, "invalid lutTexture");
            }
        }
        VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
        if (videoSurfaceTexture3 != null) {
            videoSurfaceTexture3.currentEffectProcessEnd(this.mEffectType);
        }
        return effectTexture;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release");
        return super.release();
    }

    public void setLutTexture(int i) {
        if (this.mLutTextureId != i) {
            this.mLutTextureId = i;
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "set lutTexture = " + this.mLutTextureId);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float f) {
        if (i != 20) {
            super.setOption(i, f);
            return;
        }
        if (f < 0.0f || f > 1.0f) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "invalid strength = " + f);
            return;
        }
        if (this.mStrength != f) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "set strength = " + f);
            this.mStrength = f;
        }
    }
}
