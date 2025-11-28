package com.ss.texturerender.effect;

import android.annotation.TargetApi;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Bundle;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderer;
import com.ss.texturerender.VideoSurfaceTexture;

/* loaded from: classes3.dex */
public class GLBlitFilter extends GLDefaultFilter {
    protected int mFrameBufferTarget;
    protected int mGLError;
    protected int mIsCallGLfinish;
    protected int mLayoutMode;
    protected boolean mNeedClear;
    protected int mOutTexHeight;
    protected int mOutTexWidth;
    protected int mProcessSuccess;
    protected FrameBuffer mReadFrameBuffer;
    protected int mSrcx0;
    protected int mSrcx1;
    protected int mSrcy0;
    protected int mSrcy1;
    protected int mViewPortHeight;
    protected int mViewPortWidth;
    protected int mViewPortX;
    protected int mViewPortY;

    public GLBlitFilter(int i) {
        this(i, 25);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public EffectTexture genTexture() {
        TextureRenderer textureRenderer = this.mParentRender;
        if (textureRenderer == null || textureRenderer.getEffectTextureManager() == null) {
            return null;
        }
        return this.mSurfaceTexture != null ? this.mParentRender.getEffectTextureManager().genTexture(this.mOutTexWidth, this.mOutTexHeight, this.mSurfaceTexture.getIntOption(130), null) : this.mParentRender.getEffectTextureManager().genTexture(this.mOutTexWidth, this.mOutTexHeight, null);
    }

    @TargetApi(18)
    public int glBlitProcess(FrameBuffer frameBuffer, EffectTexture effectTexture) {
        if (frameBuffer != null) {
            GLES20.glBindFramebuffer(36009, frameBuffer.getFboId());
            GLES30.glDrawBuffers(1, new int[]{36064}, 0);
        } else {
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glBindFramebuffer(36009, 0);
            GLES30.glDrawBuffers(1, new int[]{1029}, 0);
        }
        GLES20.glBindFramebuffer(36008, this.mReadFrameBuffer.getFboId());
        GLES20.glFramebufferTexture2D(36008, 36064, 3553, effectTexture.getTexID(), 0);
        if (GLES20.glCheckFramebufferStatus(36008) != 36053) {
            return -1;
        }
        GLES30.glReadBuffer(36064);
        int i = this.mSrcx0;
        int i2 = this.mSrcy0;
        int i3 = this.mSrcx1;
        int i4 = this.mSrcy1;
        int i5 = this.mViewPortX;
        int i6 = this.mViewPortY;
        GLES30.glBlitFramebuffer(i, i2, i3, i4, i5, i6, i5 + this.mViewPortWidth, i6 + this.mViewPortHeight, 16384, 9729);
        if (this.mProcessSuccess != 0) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "gl blit success");
            this.mProcessSuccess = 0;
        }
        return 0;
    }

    @TargetApi(18)
    public void glblitAfter(FrameBuffer frameBuffer) {
        GLES20.glFramebufferTexture2D(36008, 36064, 3553, 0, 0);
        GLES20.glBindFramebuffer(36008, 0);
        GLES20.glBindFramebuffer(36009, 0);
        if (frameBuffer != null) {
            frameBuffer.unbindTexture();
        } else {
            GLES20.glBindFramebuffer(36160, 0);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(126, this.mEffectType) == -1) {
            this.mSurfaceTexture.setOption(126, this.mEffectType, 0);
        }
        if (this.mReadFrameBuffer == null) {
            this.mReadFrameBuffer = new FrameBuffer();
        }
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        EffectTexture effectTextureGenTexture;
        if (effectTexture != null && this.mReadFrameBuffer != null) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(126, this.mEffectType) == -1) {
                this.mSurfaceTexture.setOption(126, this.mEffectType, 0);
            }
            if (effectTexture.getTexTarget() != this.mInTextureTarget) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "error, texture miss match, accept:" + this.mInTextureTarget + ",in:" + effectTexture.getTexTarget());
                VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
                if (videoSurfaceTexture2 != null) {
                    videoSurfaceTexture2.notifyError(12, this.mEffectType, "error, texture miss match, accept:" + this.mInTextureTarget + ",in:" + effectTexture.getTexTarget());
                    return effectTexture;
                }
            } else {
                int iCheckGLError = TexGLUtils.checkGLError(this.mTexType, "filter process start,type:" + this.mEffectType);
                if (iCheckGLError != 0) {
                    this.mGLError = -1;
                    VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
                    if (videoSurfaceTexture3 != null) {
                        videoSurfaceTexture3.notifyError(iCheckGLError, this.mEffectType, "");
                        return effectTexture;
                    }
                } else {
                    VideoSurfaceTexture videoSurfaceTexture4 = this.mSurfaceTexture;
                    if (videoSurfaceTexture4 != null) {
                        videoSurfaceTexture4.currentEffectProcessBegin(this.mEffectType);
                    }
                    updateDefaultRenderParam(effectTexture, frameBuffer);
                    if (frameBuffer == null) {
                        effectTextureGenTexture = null;
                    } else if (frameBuffer.mFrameBufferTarget == this.mFrameBufferTarget) {
                        if (this.mOutTexWidth == 0 || this.mOutTexHeight == 0) {
                            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "error width or height, w:" + this.mOutTexWidth + " h:" + this.mOutTexHeight);
                            VideoSurfaceTexture videoSurfaceTexture5 = this.mSurfaceTexture;
                            if (videoSurfaceTexture5 != null) {
                                videoSurfaceTexture5.notifyError(14, this.mEffectType, "error width or height, w:" + this.mOutTexWidth + " h:" + this.mOutTexHeight);
                            }
                        }
                        effectTextureGenTexture = genTexture();
                        if (effectTextureGenTexture != null) {
                            frameBuffer.bindTexture(effectTextureGenTexture.getTexID());
                        }
                    }
                    Boolean boolValueOf = Boolean.valueOf(this.mNeedClear);
                    VideoSurfaceTexture videoSurfaceTexture6 = this.mSurfaceTexture;
                    if (videoSurfaceTexture6 != null && videoSurfaceTexture6.getIntOption(179) != 0) {
                        boolValueOf = Boolean.FALSE;
                    }
                    if (this.mNeedClear && boolValueOf.booleanValue()) {
                        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                        GLES20.glClear(16384);
                    }
                    if (glBlitProcess(frameBuffer, effectTexture) == 0) {
                        GLES20.glFinish();
                        glblitAfter(frameBuffer);
                        VideoSurfaceTexture videoSurfaceTexture7 = this.mSurfaceTexture;
                        if (videoSurfaceTexture7 != null) {
                            videoSurfaceTexture7.currentEffectProcessEnd(this.mEffectType);
                        }
                        int iCheckGLError2 = TexGLUtils.checkGLError(this.mTexType, "filter glDrawArrays after,type:" + this.mEffectType);
                        if (this.mGLError == 0 && iCheckGLError2 == 0) {
                            VideoSurfaceTexture videoSurfaceTexture8 = this.mSurfaceTexture;
                            if (videoSurfaceTexture8 != null) {
                                videoSurfaceTexture8.setOption(19, this.mEffectType, 1);
                                if (this.mTrackEvent) {
                                    this.mSurfaceTexture.getEventLogger().setViewPort(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
                                    this.mSurfaceTexture.getEventLogger().setTexSize(effectTexture.getWidth(), effectTexture.getHeight());
                                    this.mSurfaceTexture.getEventLogger().setUseGLBlit(1);
                                }
                            }
                            effectTexture.giveBack();
                            return effectTextureGenTexture;
                        }
                        VideoSurfaceTexture videoSurfaceTexture9 = this.mSurfaceTexture;
                        if (videoSurfaceTexture9 != null) {
                            videoSurfaceTexture9.notifyError(iCheckGLError2, this.mEffectType, "filter glDrawArrays after,type:" + this.mEffectType);
                        }
                        if (effectTextureGenTexture != null) {
                            effectTextureGenTexture.giveBack();
                        }
                        this.mGLError = -1;
                    }
                }
            }
            return effectTexture;
        }
        return effectTexture;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        FrameBuffer frameBuffer = this.mReadFrameBuffer;
        if (frameBuffer != null) {
            frameBuffer.release();
            this.mReadFrameBuffer = null;
        }
        return super.release();
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public void resetCropParams() {
        Bundle bundle = new Bundle();
        bundle.putInt("action", 21);
        bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 11);
        bundle.putFloat("width", 1.0f);
        bundle.putFloat("height", 1.0f);
        bundle.putFloat(TextureRenderKeys.KEY_IS_X, 0.0f);
        bundle.putFloat(TextureRenderKeys.KEY_IS_Y, 0.0f);
        setOption(bundle);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, int i2) {
        if (i == 26) {
            if (this.mLayoutMode != i2) {
                this.mLayoutMode = i2;
                return;
            }
            return;
        }
        if (i == 20006) {
            this.mIsCallGLfinish = i2;
            return;
        }
        switch (i) {
            case 10006:
                this.mViewPortWidth = i2;
                break;
            case 10007:
                this.mViewPortHeight = i2;
                break;
            case AbsEffect.OPTION_EFFECT_INT_VIEWPORT_X /* 10008 */:
                this.mViewPortX = i2;
                break;
            case AbsEffect.OPTION_EFFECT_INT_VIEWPORT_Y /* 10009 */:
                this.mViewPortY = i2;
                break;
            case AbsEffect.OPTION_EFFECT_INT_NEED_CLEAR_BEFORE_DRAW /* 10010 */:
                this.mNeedClear = i2 == 1;
                break;
            default:
                super.setOption(i, i2);
                break;
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int updateDefaultRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int iRound = Math.round(effectTexture.getWidth());
        int iRound2 = Math.round(effectTexture.getHeight());
        if (frameBuffer != null) {
            this.mOutTexWidth = iRound;
            this.mOutTexHeight = iRound2;
            this.mViewPortWidth = iRound;
            this.mViewPortHeight = iRound2;
            this.mViewPortY = 0;
            this.mViewPortX = 0;
        } else {
            int i = this.mViewPortWidth;
            int i2 = this.mViewPortHeight;
            float f = iRound2;
            float f2 = iRound;
            float f3 = (f * 1.0f) / f2;
            float f4 = i2 * 1.0f;
            float f5 = i;
            float f6 = f4 / f5;
            this.mViewPortY = 0;
            this.mViewPortX = 0;
            this.mSrcy0 = 0;
            this.mSrcx0 = 0;
            this.mSrcx1 = iRound;
            this.mSrcy1 = iRound2;
            int i3 = this.mLayoutMode;
            if (i3 == 0) {
                this.mSrcy0 = 0;
                this.mSrcx0 = 0;
                this.mSrcx1 = iRound;
                this.mSrcy1 = iRound2;
                float f7 = this.mCropXNormalize;
                if (f7 > 0.0f || this.mCropYNormalize > 0.0f || this.mCropWidthNormalize < 1.0f || this.mCropHeightNormalize < 1.0f) {
                    int i4 = (int) (f7 * f2);
                    this.mSrcx0 = i4;
                    this.mSrcy0 = (int) (this.mCropYNormalize * f);
                    int i5 = (int) (this.mCropWidthNormalize * f2);
                    int i6 = (int) (this.mCropHeightNormalize * f);
                    this.mSrcx1 = Math.min(i4 + i5, iRound);
                    this.mSrcy1 = Math.min(this.mSrcy0 + i6, iRound2);
                    f3 = ((r14 - this.mSrcy0) * 1.0f) / (this.mSrcx1 - this.mSrcx0);
                }
                if (f6 > f3) {
                    this.mViewPortWidth = i;
                    this.mViewPortHeight = (int) (f5 * 1.0f * f3);
                    this.mViewPortX = 0;
                    this.mViewPortY = (int) ((i2 - r14) * this.mLayoutAspectRatio);
                } else {
                    this.mViewPortWidth = (int) (f4 / f3);
                    this.mViewPortHeight = i2;
                    this.mViewPortX = (int) ((i - r14) * this.mLayoutAspectRatio);
                    this.mViewPortY = 0;
                }
            } else if (i3 == 2) {
                this.mViewPortWidth = i;
                this.mViewPortHeight = i2;
                this.mViewPortY = 0;
                this.mViewPortX = 0;
                float f8 = this.mCropXNormalize;
                if (f8 > 0.0f || this.mCropYNormalize > 0.0f || this.mCropWidthNormalize < 1.0f || this.mCropHeightNormalize < 1.0f) {
                    int i7 = (int) (f8 * f2);
                    this.mSrcx0 = i7;
                    this.mSrcy0 = (int) (this.mCropYNormalize * f);
                    int i8 = (int) (this.mCropWidthNormalize * f2);
                    int i9 = (int) (this.mCropHeightNormalize * f);
                    this.mSrcx1 = Math.min(i7 + i8, iRound);
                    int iMin = Math.min(this.mSrcy0 + i9, iRound2);
                    this.mSrcy1 = iMin;
                    iRound = this.mSrcx1 - this.mSrcx0;
                    iRound2 = iMin - this.mSrcy0;
                    f3 = (iRound2 * 1.0f) / iRound;
                }
                if (f6 > f3) {
                    int i10 = this.mSrcx0 + ((int) ((iRound - r14) * 1.0d * this.mLayoutAspectRatio));
                    this.mSrcx0 = i10;
                    this.mSrcx1 = i10 + ((int) ((iRound2 * 1.0f) / f6));
                } else {
                    int i11 = (int) (f6 * iRound);
                    int i12 = this.mSrcy0 + ((int) ((iRound2 - i11) * 1.0d * this.mLayoutAspectRatio));
                    this.mSrcy0 = i12;
                    this.mSrcy1 = i12 + i11;
                }
            } else {
                this.mViewPortWidth = i;
                this.mViewPortHeight = i2;
                this.mViewPortY = 0;
                this.mViewPortX = 0;
                this.mSrcy0 = 0;
                this.mSrcx0 = 0;
                this.mSrcx1 = iRound;
                this.mSrcy1 = iRound2;
                float f9 = this.mCropXNormalize;
                if (f9 > 0.0f || this.mCropYNormalize > 0.0f || this.mCropWidthNormalize < 1.0f || this.mCropHeightNormalize < 1.0f) {
                    int i13 = (int) (f9 * f2);
                    this.mSrcx0 = i13;
                    this.mSrcy0 = (int) (this.mCropYNormalize * f);
                    int i14 = (int) (this.mCropWidthNormalize * f2);
                    int i15 = (int) (this.mCropHeightNormalize * f);
                    this.mSrcx1 = Math.min(i13 + i14, iRound);
                    this.mSrcy1 = Math.min(this.mSrcy0 + i15, iRound2);
                }
            }
        }
        return 0;
    }

    public GLBlitFilter(int i, int i2) {
        super(i, i2);
        this.mReadFrameBuffer = null;
        this.mViewPortX = 0;
        this.mViewPortY = 0;
        this.mViewPortWidth = -1;
        this.mViewPortHeight = -1;
        this.mNeedClear = true;
        this.mIsCallGLfinish = 0;
        this.mGLError = 0;
        this.mLayoutMode = 1;
        this.mSrcx0 = 0;
        this.mSrcx1 = 0;
        this.mSrcy0 = 0;
        this.mSrcy1 = 0;
        this.mProcessSuccess = Integer.MIN_VALUE;
        this.mInTextureTarget = 3553;
        this.mOrder = -1;
        this.mFrameBufferTarget = 36160;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int i = bundle.getInt("action", -1);
        if (bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, -1) == 11) {
            if (i == 21 || i == 28 || i == 35) {
                float f = bundle.getFloat("width", 1.0f);
                float f2 = bundle.getFloat("height", 1.0f);
                float f3 = bundle.getFloat(TextureRenderKeys.KEY_IS_X, 0.0f);
                float f4 = bundle.getFloat(TextureRenderKeys.KEY_IS_Y, 0.0f);
                if (f3 > 1.0f || f3 < 0.0f || f4 > 1.0f || f4 < 0.0f || f <= 0.0f || f2 <= 0.0f) {
                    return;
                }
                if (f4 == this.mCropYNormalize && f3 == this.mCropXNormalize && f == this.mCropWidthNormalize && f2 == this.mCropHeightNormalize) {
                    return;
                }
                this.mCropWidthNormalize = f;
                this.mCropHeightNormalize = f2;
                this.mCropXNormalize = f3;
                this.mCropYNormalize = f4;
                if (f3 < 0.0f) {
                    f3 = 0.0f;
                }
                this.mCropXNormalize = f3;
                float f5 = f4 >= 0.0f ? f4 : 0.0f;
                this.mCropYNormalize = f5;
                if (f3 + f > 1.0f) {
                    f = 1.0f - f3;
                }
                this.mCropWidthNormalize = f;
                if (f5 + f2 > 1.0f) {
                    f2 = 1.0f - f5;
                }
                this.mCropHeightNormalize = f2;
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "param set success, bundle:" + bundle);
            }
        }
    }
}
