package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import androidx.camera.core.processing.util.GLUtils;
import com.ss.texturerender.ShaderHelper;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;

/* loaded from: classes3.dex */
public class GLOesTo2DFilter extends GLDefaultFilter {
    private int mGLMajorVersion;
    private int mGLMinorVersion;
    private int mInTexHeight;
    private int mInTexWidth;
    private int mProgram300;
    private int[] mProgram300Handles;
    private int[] mProgramHandles;
    private float[] mSTMatrix;
    private boolean mUseProgram300;
    private int muSTMatrixHandle;
    private final String oesFragmentShader;
    private final String oesFragmentShader300;
    private final String oesVertexShader;
    private final String oesVertexShader300;

    public GLOesTo2DFilter(int i) {
        super(i, 3);
        this.oesVertexShader = "uniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
        this.oesFragmentShader = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        this.oesVertexShader300 = "#version 300 es\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
        this.oesFragmentShader300 = "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : enable\nprecision highp float;\nin vec2 vTextureCoord;\nuniform int uImageWidth;\nuniform int uImageHeight;\nuniform samplerExternalOES sTexture;\nout vec4 fragColor;\nvoid main() {\n  highp int x = int(vTextureCoord.x * float(uImageWidth));\n  highp int y = int(vTextureCoord.y * float(uImageHeight));\n  fragColor = texelFetch(sTexture, ivec2(x, y), 0);\n}\n";
        this.mGLMajorVersion = 2;
        this.mGLMinorVersion = 0;
        this.mSTMatrix = new float[16];
        this.mUseProgram300 = false;
        this.mProgram300 = 0;
        this.mProgram300Handles = null;
        this.mProgramHandles = null;
        this.mInTexWidth = -1;
        this.mInTexHeight = -1;
        this.mInTextureTarget = 36197;
        this.mOrder = 100;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new GLOesTo2DFilter");
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        return i != 11000 ? i != 11001 ? super.getStringOption(i) : "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n" : "uniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        if (bundle != null) {
            this.mGLMajorVersion = bundle.getInt(TextureRenderKeys.KEY_IS_GL_MAJOR_VERSION, 2);
            this.mGLMinorVersion = bundle.getInt(TextureRenderKeys.KEY_IS_GL_MINOR_VERSION, 0);
        }
        if (super.init(bundle) != 0) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.notifyInitError(10, this.mEffectType, "super.init(bundle) != TR_OK");
            }
            return -1;
        }
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        this.muSTMatrixHandle = iGlGetUniformLocation;
        this.mProgramHandles = new int[]{this.mProgram, iGlGetUniformLocation, this.maPositionHandle, this.maTextureHandle, this.mInputTextureHandle};
        if (this.mGLMajorVersion >= 3) {
            int iCompileShader = ShaderHelper.compileShader(35633, "#version 300 es\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n");
            int iCompileShader2 = ShaderHelper.compileShader(35632, "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : enable\nprecision highp float;\nin vec2 vTextureCoord;\nuniform int uImageWidth;\nuniform int uImageHeight;\nuniform samplerExternalOES sTexture;\nout vec4 fragColor;\nvoid main() {\n  highp int x = int(vTextureCoord.x * float(uImageWidth));\n  highp int y = int(vTextureCoord.y * float(uImageHeight));\n  fragColor = texelFetch(sTexture, ivec2(x, y), 0);\n}\n");
            if (iCompileShader == 0 || iCompileShader2 == 0) {
                this.mGLError = -1;
                VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
                if (videoSurfaceTexture2 != null) {
                    videoSurfaceTexture2.notifyInitError(8, this.mEffectType, "compile shader300 error");
                }
                return -1;
            }
            int iCreateAndLinkProgram = ShaderHelper.createAndLinkProgram(iCompileShader, iCompileShader2, null);
            this.mProgram300 = iCreateAndLinkProgram;
            if (iCreateAndLinkProgram == 0) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "create program300 error, filter:" + this.mEffectType);
                this.mGLError = -1;
                VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
                if (videoSurfaceTexture3 != null) {
                    videoSurfaceTexture3.notifyInitError(9, this.mEffectType, "create program300 error");
                }
                return -1;
            }
            this.mProgram300Handles = new int[]{this.mProgram300, GLES20.glGetUniformLocation(iCreateAndLinkProgram, "uSTMatrix"), GLES20.glGetAttribLocation(this.mProgram300, "aPosition"), GLES20.glGetAttribLocation(this.mProgram300, "aTextureCoord"), GLES20.glGetUniformLocation(this.mProgram300, GLUtils.VAR_TEXTURE), GLES20.glGetUniformLocation(this.mProgram300, "uImageWidth"), GLES20.glGetUniformLocation(this.mProgram300, "uImageHeight")};
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "create program300  success, filter:" + this.mEffectType);
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init");
        setOption(bundle);
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameAfter() {
        int[] iArr;
        if (this.mUseProgram300 && (iArr = this.mProgramHandles) != null) {
            this.mProgram = iArr[0];
            this.muSTMatrixHandle = iArr[1];
            this.maPositionHandle = iArr[2];
            this.maTextureHandle = iArr[3];
            this.mInputTextureHandle = iArr[4];
        }
        this.mUseProgram300 = false;
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        int[] iArr;
        this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
        GLES20.glUniformMatrix4fv(this.muSTMatrixHandle, 1, false, this.mSTMatrix, 0);
        if (this.mUseProgram300 && (iArr = this.mProgram300Handles) != null) {
            GLES20.glUniform1i(iArr[5], this.mInTexWidth);
            GLES20.glUniform1i(this.mProgram300Handles[6], this.mInTexHeight);
        }
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onPrepareDrawFrame(EffectTexture effectTexture) {
        int[] iArr = this.mProgramHandles;
        if (iArr == null) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "check program failed, filter:" + this.mEffectType);
            return -1;
        }
        this.mUseProgram300 = false;
        if (this.mDoClip && effectTexture.getRect() != null) {
            if (this.mProgram300 == 0 || (iArr = this.mProgram300Handles) == null) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "switch program300 failed, filter:" + this.mEffectType);
                this.mGLError = -1;
                return -1;
            }
            this.mUseProgram300 = true;
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.getEventLogger().setUseTexelFetch(1);
            }
        }
        this.mProgram = iArr[0];
        this.muSTMatrixHandle = iArr[1];
        this.maPositionHandle = iArr[2];
        this.maTextureHandle = iArr[3];
        this.mInputTextureHandle = iArr[4];
        this.mInTexWidth = effectTexture.getWidth();
        this.mInTexHeight = effectTexture.getHeight();
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        if (this.mProgram300 > 0) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "delete program300, filter:" + this.mEffectType);
            GLES20.glDeleteProgram(this.mProgram300);
        }
        this.mProgram300 = 0;
        return super.release();
    }
}
