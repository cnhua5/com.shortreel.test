package com.ss.texturerender.effect;

import android.hardware.HardwareBuffer;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import androidx.work.Data;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.base.EGLExt;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RequiresApi(api = 29)
/* loaded from: classes3.dex */
public class HardwareBuffer2GLCopyFilter extends GLDefaultFilter {
    private static final int HARDWAREBUFFER_FORMAT_Y8Cb8Cr8_420 = 35;
    private static final int HARDWARE_EGL_POOL_SIZE = 20;
    private long mEGLImageHandle;
    int mFrameBufferId;
    private HardwareBuffer mHardwareBuffer;
    private long mHardwareBufferEglPoolHandle;
    private boolean mHasYUVTargetExt;
    private int mInTexHeight;
    private Bundle mInTexRect;
    private int mInTexWidth;
    private EffectTexture mOutEffectTexture;
    int mOutTexFormat;
    int mOutTexId;
    int mOutTexTarget;
    private float[] mSTMatrix;
    private int muImageHeightHandle;
    private int muImageWidthHandle;
    private int muSTMatrixHandle;
    private final String oesFragmentShader;
    private final String oesFragmentShaderYUV;
    private final String oesVertexShader;

    public HardwareBuffer2GLCopyFilter(int i) {
        super(i, 27);
        this.oesVertexShader = "#version 300 es\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
        this.oesFragmentShader = "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : enable\nprecision highp float;\nin vec2 vTextureCoord;\nuniform int uImageWidth;\nuniform int uImageHeight;\nuniform samplerExternalOES sTexture;\nout vec4 fragColor;\nvoid main() {\n  highp int x = int(vTextureCoord.x * float(uImageWidth));\n  highp int y = int(vTextureCoord.y * float(uImageHeight));\n  fragColor = texelFetch(sTexture, ivec2(x, y), 0);\n}\n";
        this.oesFragmentShaderYUV = "#version 300 es\n#extension GL_EXT_YUV_target : require\nprecision highp float;\nin vec2 vTextureCoord;\nuniform int uImageWidth;\nuniform int uImageHeight;\nuniform __samplerExternal2DY2YEXT sTexture;\nlayout(yuv) out vec4 fragColor;\nvoid main() {\n  highp int x = int(vTextureCoord.x * float(uImageWidth));\n  highp int y = int(vTextureCoord.y * float(uImageHeight));\n  fragColor = texelFetch(sTexture, ivec2(x, y), 0);\n}\n";
        this.mInTexRect = new Bundle();
        this.mSTMatrix = new float[16];
        this.mHasYUVTargetExt = isYUVTargetExtEnabled();
    }

    private boolean isYUVTargetExtEnabled() {
        boolean zContains = GLES20.glGetString(7939).contains("GL_EXT_YUV_target");
        if (!GLES20.glGetString(7937).contains("Mali")) {
            return zContains;
        }
        Matcher matcher = Pattern.compile("(r(\\d+)p)").matcher(GLES20.glGetString(7938));
        if (!matcher.find()) {
            return zContains;
        }
        String strReplace = matcher.group().replace("r", "").replace("p", "");
        if (Integer.parseInt(strReplace) >= 21) {
            return zContains;
        }
        TextureRenderLog.w(this.mTexType, this.LOG_TAG, "Mali driverVersion = " + strReplace);
        return false;
    }

    private void logError(int i, String str) {
        TextureRenderLog.e(this.mTexType, this.LOG_TAG, str + "," + i);
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.notifyError(i, this.mEffectType, str);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        return i != 11000 ? i != 11001 ? super.getStringOption(i) : this.mHasYUVTargetExt ? "#version 300 es\n#extension GL_EXT_YUV_target : require\nprecision highp float;\nin vec2 vTextureCoord;\nuniform int uImageWidth;\nuniform int uImageHeight;\nuniform __samplerExternal2DY2YEXT sTexture;\nlayout(yuv) out vec4 fragColor;\nvoid main() {\n  highp int x = int(vTextureCoord.x * float(uImageWidth));\n  highp int y = int(vTextureCoord.y * float(uImageHeight));\n  fragColor = texelFetch(sTexture, ivec2(x, y), 0);\n}\n" : "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : enable\nprecision highp float;\nin vec2 vTextureCoord;\nuniform int uImageWidth;\nuniform int uImageHeight;\nuniform samplerExternalOES sTexture;\nout vec4 fragColor;\nvoid main() {\n  highp int x = int(vTextureCoord.x * float(uImageWidth));\n  highp int y = int(vTextureCoord.y * float(uImageHeight));\n  fragColor = texelFetch(sTexture, ivec2(x, y), 0);\n}\n" : "#version 300 es\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        int iInit = super.init(null);
        if (iInit != 0) {
            logError(iInit, "init failed");
            return iInit;
        }
        this.muSTMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        this.muImageWidthHandle = GLES20.glGetUniformLocation(this.mProgram, "uImageWidth");
        this.muImageHeightHandle = GLES20.glGetUniformLocation(this.mProgram, "uImageHeight");
        this.mFrameBufferId = TexGLUtils.createFbo();
        long jCreateHardwareBufferEglPool = EGLExt.createHardwareBufferEglPool(20);
        this.mHardwareBufferEglPoolHandle = jCreateHardwareBufferEglPool;
        if (jCreateHardwareBufferEglPool == 0) {
            logError(6, "create HardwareBufferEglPool failed");
            return -1;
        }
        this.mInTextureTarget = 36197;
        this.mTextureMagFilter = 9728;
        this.mTextureMinFilter = 9728;
        if (this.mHasYUVTargetExt) {
            this.mOutTexTarget = 36197;
            Matrix.setIdentityM(this.mSTMatrix, 0);
        } else {
            this.mOutTexTarget = 3553;
            Matrix.setIdentityM(this.mSTMatrix, 0);
            float[] fArr = this.mSTMatrix;
            fArr[5] = -1.0f;
            fArr[13] = 1.0f;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init success, hasYUVTargetExt = " + this.mHasYUVTargetExt);
        return iInit;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        GLES20.glUniformMatrix4fv(this.muSTMatrixHandle, 1, false, this.mSTMatrix, 0);
        GLES20.glUniform1i(this.muImageWidthHandle, this.mInTexWidth);
        GLES20.glUniform1i(this.muImageHeightHandle, this.mInTexHeight);
        return 0;
    }

    public EffectTexture process(HardwareBuffer hardwareBuffer, int[] iArr) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (hardwareBuffer == null || hardwareBuffer.isClosed()) {
            logError(7, "invalid HardwareBuffer = " + hardwareBuffer);
            return null;
        }
        int width = hardwareBuffer.getWidth();
        int height = hardwareBuffer.getHeight();
        int orCreateTextureByHardwareBuffer = EGLExt.getOrCreateTextureByHardwareBuffer(this.mHardwareBufferEglPoolHandle, hardwareBuffer, width, height, this.mInTextureTarget);
        if (orCreateTextureByHardwareBuffer <= 0) {
            logError(7, "getOrCreateTextureByHardwareBuffer failed");
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.getEventLogger().setHardwareBufferProcessError(TexGLUtils.checkGLError(this.mTexType, "HardwareBuffer process failed"));
            }
            return null;
        }
        this.mInTexWidth = width;
        this.mInTexHeight = height;
        if (iArr == null || iArr.length != 4) {
            i = 0;
            i2 = 0;
            i3 = width;
            i4 = height;
        } else {
            i = iArr[0];
            i2 = iArr[1];
            int i7 = iArr[2];
            i4 = iArr[3];
            this.mDoClip = true;
            i3 = i7;
        }
        if (!this.mDoClip) {
            this.mInTexRect = null;
        } else if (this.mOutTexTarget == 36197) {
            float f = width;
            this.mInTexRect.putFloat(TextureRenderKeys.KEY_IS_X, (i * 1.0f) / f);
            float f2 = height;
            this.mInTexRect.putFloat(TextureRenderKeys.KEY_IS_Y, (i2 * 1.0f) / f2);
            this.mInTexRect.putFloat("width", (i3 * 1.0f) / f);
            this.mInTexRect.putFloat("height", (i4 * 1.0f) / f2);
        } else {
            float f3 = width;
            this.mInTexRect.putFloat(TextureRenderKeys.KEY_IS_X, (i * 1.0f) / f3);
            float f4 = ((height - i4) - i2) * 1.0f;
            float f5 = height;
            this.mInTexRect.putFloat(TextureRenderKeys.KEY_IS_Y, f4 / f5);
            this.mInTexRect.putFloat("width", (i3 * 1.0f) / f3);
            this.mInTexRect.putFloat("height", (i4 * 1.0f) / f5);
        }
        EffectTexture effectTexture = new EffectTexture((EffectTextureManager) null, orCreateTextureByHardwareBuffer, this.mInTexWidth, this.mInTexHeight, this.mInTextureTarget, this.mInTexRect);
        if (this.mOutTexWidth != i3 || this.mOutTexHeight != i4) {
            if (this.mOutTexId > 0) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "deleteTexture[" + this.mOutTexId + "," + this.mOutTexWidth + "," + this.mOutTexHeight + "," + this.mOutTexTarget + "," + this.mOutTexFormat + "]");
                TexGLUtils.deleteTexture(this.mOutTexId);
            }
            this.mOutTexId = 0;
        }
        if (this.mOutTexId == 0) {
            int i8 = this.mOutTexTarget;
            if (i8 == 36197) {
                int i9 = i3;
                int i10 = i4;
                HardwareBuffer hardwareBufferCreateHardwareBuffer = EGLExt.createHardwareBuffer(i9, i10, 35, 1, 768L);
                i5 = i9;
                i6 = i10;
                this.mHardwareBuffer = hardwareBufferCreateHardwareBuffer;
                if (hardwareBufferCreateHardwareBuffer == null) {
                    logError(7, "create HardwareBuffer failed");
                    return null;
                }
                long jCreateEGLImage = EGLExt.createEGLImage(hardwareBufferCreateHardwareBuffer);
                this.mEGLImageHandle = jCreateEGLImage;
                if (jCreateEGLImage == 0) {
                    logError(7, "create EGLImage failed");
                    return null;
                }
                int iGenTexture = TexGLUtils.genTexture(this.mOutTexTarget);
                this.mOutTexId = iGenTexture;
                GLES20.glBindTexture(this.mOutTexTarget, iGenTexture);
                int iGlEGLImageTargetTexture2DOES = EGLExt.glEGLImageTargetTexture2DOES(this.mOutTexTarget, this.mEGLImageHandle);
                if (iGlEGLImageTargetTexture2DOES != 0) {
                    logError(iGlEGLImageTargetTexture2DOES, "eglImageTargetTexture2DOES failed");
                    return null;
                }
                this.mOutTexFormat = 35;
            } else {
                i5 = i3;
                i6 = i4;
                int iGenTexture2 = TexGLUtils.genTexture(i8);
                this.mOutTexId = iGenTexture2;
                GLES20.glBindTexture(this.mOutTexTarget, iGenTexture2);
                GLES20.glTexImage2D(this.mOutTexTarget, 0, 6408, i5, i6, 0, 6408, 5121, null);
            }
            int i11 = i5;
            int i12 = i6;
            this.mOutTexWidth = i11;
            this.mOutTexHeight = i12;
            int i13 = this.mOutTexTarget;
            if (i13 == 36197) {
                this.mOutEffectTexture = new EffectTexture(null, this.mOutTexId, i11, i12, i13, 0, this.mOutTexFormat, 0, null);
            } else {
                this.mOutEffectTexture = new EffectTexture((EffectTextureManager) null, this.mOutTexId, i11, i12, i13, (Bundle) null);
            }
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "genTexture[" + this.mOutTexId + "," + this.mOutTexWidth + "," + this.mOutTexHeight + "," + this.mOutTexTarget + "," + this.mOutTexFormat + "]");
        }
        GLES20.glBindFramebuffer(36160, this.mFrameBufferId);
        GLES20.glBindTexture(this.mOutTexTarget, this.mOutTexId);
        GLES20.glTexParameteri(this.mOutTexTarget, 10241, 9728);
        GLES20.glTexParameteri(this.mOutTexTarget, Data.MAX_DATA_BYTES, 9728);
        GLES20.glFramebufferTexture2D(36160, 36064, this.mOutTexTarget, this.mOutTexId, 0);
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (iGlCheckFramebufferStatus != 36053) {
            logError(iGlCheckFramebufferStatus, "glCheckFramebufferStatus failed");
            return null;
        }
        this.mViewPortX = 0;
        this.mViewPortY = 0;
        this.mViewPortWidth = this.mOutTexWidth;
        this.mViewPortHeight = this.mOutTexHeight;
        process(effectTexture, (FrameBuffer) null);
        GLES20.glBindTexture(this.mOutTexTarget, 0);
        GLES20.glFramebufferTexture2D(36160, 36064, this.mOutTexTarget, 0, 0);
        GLES20.glBindFramebuffer(36160, 0);
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return this.mOutEffectTexture;
        }
        logError(iGlGetError, "process failed");
        return null;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release");
        if (this.mFrameBufferId != 0) {
            int i = this.mOutTexId;
            if (i != 0) {
                TexGLUtils.deleteTexture(i);
                this.mOutTexId = 0;
            }
            if (this.mHasYUVTargetExt) {
                long j = this.mEGLImageHandle;
                if (j != 0) {
                    EGLExt.destroyEGLImage(j);
                    this.mEGLImageHandle = 0L;
                }
                HardwareBuffer hardwareBuffer = this.mHardwareBuffer;
                if (hardwareBuffer != null) {
                    EGLExt.destroyHardwareBuffer(hardwareBuffer);
                    this.mHardwareBuffer = null;
                }
            }
            TexGLUtils.deleteFbo(this.mFrameBufferId);
            this.mFrameBufferId = 0;
        }
        long j2 = this.mHardwareBufferEglPoolHandle;
        if (j2 != 0) {
            EGLExt.destroyHardwareBufferEglPool(j2);
            this.mHardwareBufferEglPoolHandle = 0L;
        }
        return super.release();
    }
}
