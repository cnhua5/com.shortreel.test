package com.ss.texturerender;

import android.annotation.TargetApi;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.base.EGLRuntime;
import com.ss.texturerender.effect.AbsEffect;
import com.ss.texturerender.effect.BMFVQScoreWrapper;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.effect.EffectFactory;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.EffectTextureManager;
import com.ss.texturerender.effect.EmptyEffect;
import com.ss.texturerender.effect.FrameBuffer;
import com.ss.texturerender.effect.GLBlitFilter;
import com.ss.texturerender.effect.GLBlitOESFliter;
import com.ss.texturerender.effect.GLDefaultFilter;
import com.ss.texturerender.effect.GLLut3DFilter;
import com.ss.texturerender.effect.GLOesTo2DFilter;
import com.ss.texturerender.effect.PureColorDetector;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

@TargetApi(18)
/* loaded from: classes3.dex */
public class VideoTextureRenderer extends TextureRenderer {
    private static VideoTextureRenderer mRenderInstance;
    private Map<VideoSurfaceTexture, AesBoostWrapper> mAesBoostWrapperMap;
    private GLBlitFilter mBlitFilter;
    private GLBlitOESFliter mBlitOESFliter;
    private GLDefaultFilter mCurrentDrawer;
    private Queue<Integer> mErrorList;
    private FrameBuffer mFrameBuffer;
    private ByteBuffer mFrameCallbackBufffer;
    private AbsEffect mHardwareBuffer2GLFilter;
    private AbsEffect mHardwareBufferEGLPoolFilter;
    private AbsEffect mMultiRenderTargetFilter;
    private PureColorDetector mPureColorDetector;
    private ByteBuffer mSaveFrameBuffer;
    private GLDefaultFilter mTex2dDrawer;
    private GLOesTo2DFilter mTexOesDrawer;
    private VideoSurfaceTexture mTileVideoSurfaceTexture;
    private AbsEffect mTopEffect;
    private BMFVQScoreWrapper mVqscoreWrapper;

    public static class AesBoostWrapper {
        AbsEffect aesBoostFilter;
        GLLut3DFilter lut3DFilter;

        private AesBoostWrapper() {
        }
    }

    public VideoTextureRenderer(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig, boolean z) {
        super(effectConfig, i, eGLContext, eGLConfig, z);
        this.mErrorList = new LinkedList();
        this.mAesBoostWrapperMap = new HashMap();
        this.mSaveFrameBuffer = null;
        this.mFrameCallbackBufffer = null;
        this.mTileVideoSurfaceTexture = null;
        this.mVqscoreWrapper = null;
        if (effectConfig.isOpenTile()) {
            initTileVideoSurfaceTexture();
        }
        this.mTopEffect = new EmptyEffect(i);
    }

    private void _setValueToElement(int i, int i2) {
        this.mTopEffect.setOption(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    private boolean checkDirectRenderToScreen(AbsEffect absEffect, VideoSurfaceTexture videoSurfaceTexture) {
        if (absEffect == 0) {
            return false;
        }
        HashMap<Surface, EGLSurface> extraRealSurfaces = videoSurfaceTexture.getExtraRealSurfaces();
        boolean z = extraRealSurfaces == null || extraRealSurfaces.isEmpty();
        if (videoSurfaceTexture.mRotationType != 0 || videoSurfaceTexture.mIsMirrorHorizontal != 0 || videoSurfaceTexture.mIsMirrorVertical != 0 || videoSurfaceTexture.getCropParamsBundle(false, null) != null) {
            z = false;
        }
        ?? r0 = absEffect.getNextEffect() == null ? z : 0;
        absEffect.setOption(AbsEffect.OPTION_EFFECT_INT_RENDER_TO_SCREEN, (int) r0);
        return r0;
    }

    private boolean checkUseOesFormat(AbsEffect absEffect) {
        if (absEffect == null) {
            return false;
        }
        AbsEffect nextEffect = this.mMultiRenderTargetFilter;
        if (nextEffect == null) {
            nextEffect = this.mTopEffect.getNextEffect();
        }
        if (nextEffect == null || nextEffect == absEffect) {
            if (absEffect.getIntOption(AbsEffect.OPTION_EFFECT_INT_SUPPORT_OES) != 1 && !this.mEffectConfig.getEffectOpen(11)) {
                return true;
            }
        } else if (absEffect.getIntOption(10011) >= nextEffect.getIntOption(10011)) {
            if (nextEffect.getIntOption(10004) == 36197) {
                int intOption = nextEffect.getIntOption(10005);
                if (reInitIfNeed(intOption, 3553) != 0) {
                    if (intOption == 5) {
                        this.mErrorList.offer(1);
                    } else if (intOption == 1) {
                        this.mErrorList.offer(3);
                    } else {
                        this.mErrorList.offer(6);
                    }
                }
            }
            if (absEffect.getIntOption(AbsEffect.OPTION_EFFECT_INT_SUPPORT_OES) != 1) {
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01da A[PHI: r3
  0x01da: PHI (r3v4 com.ss.texturerender.effect.EffectTexture) = 
  (r3v3 com.ss.texturerender.effect.EffectTexture)
  (r3v3 com.ss.texturerender.effect.EffectTexture)
  (r3v17 com.ss.texturerender.effect.EffectTexture)
 binds: [B:78:0x019d, B:80:0x01a9, B:87:0x01d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean draw(com.ss.texturerender.VideoSurfaceTexture r15, int r16) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 731
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoTextureRenderer.draw(com.ss.texturerender.VideoSurfaceTexture, int):boolean");
    }

    private int drawToSurface(EffectTexture effectTexture, VideoSurfaceTexture videoSurfaceTexture, int i, int i2, boolean z, Surface surface) {
        EffectTexture effectTextureProcess;
        EGLRuntime eGLRuntime;
        if (effectTexture.getRect() == null) {
            effectTextureProcess = effectTexture;
        } else {
            if (effectTexture.getTexTarget() != 36197) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "unable to process clip before draw to surface");
                return -1;
            }
            if (this.mFrameBuffer == null) {
                initFbo();
            }
            this.mTexOesDrawer.setSurfaceTexture(videoSurfaceTexture);
            this.mTexOesDrawer.setOption(AbsEffect.OPTION_EFFECT_INT_DO_CLIP, 1);
            EffectTexture effectTextureProcess2 = this.mTexOesDrawer.process(effectTexture, this.mFrameBuffer);
            this.mTexOesDrawer.setOption(AbsEffect.OPTION_EFFECT_INT_DO_CLIP, 0);
            if (this.mTex2dDrawer == null) {
                setup2DGraphics();
            }
            effectTextureProcess = effectTextureProcess2;
        }
        GLDefaultFilter gLDefaultFilter = (videoSurfaceTexture.getIntOption(176) <= 0 || (eGLRuntime = this.mEGLRuntime) == null || eGLRuntime.getGLMajorVersion() < 3 || effectTextureProcess.getTexTarget() != 3553) ? null : effectTextureProcess.getTexTarget() == 3553 ? this.mBlitFilter : this.mBlitOESFliter;
        EffectConfig effectConfig = videoSurfaceTexture.getEffectConfig();
        if (gLDefaultFilter == null || videoSurfaceTexture.mRotationType != 0 || videoSurfaceTexture.mIsMirrorHorizontal != 0 || videoSurfaceTexture.mIsMirrorVertical != 0 || (effectConfig != null && effectConfig.getEffectOpen(11))) {
            gLDefaultFilter = effectTextureProcess.getTexTarget() == 3553 ? this.mTex2dDrawer : this.mTexOesDrawer;
        }
        if (effectTextureProcess.getWidth() != 0 && effectTextureProcess.getHeight() != 0 && this.mAesBoostWrapperMap.get(videoSurfaceTexture) != null && effectConfig != null && effectConfig.getEffectOpen(28) && !effectConfig.getEffectOpen(2)) {
            AesBoostWrapper aesBoostWrapper = this.mAesBoostWrapperMap.get(videoSurfaceTexture);
            AbsEffect absEffect = aesBoostWrapper.aesBoostFilter;
            absEffect.setSurfaceTexture(videoSurfaceTexture);
            EffectTexture effectTextureProcess3 = absEffect.process(effectTextureProcess, null);
            if (effectTextureProcess3.getUsage() == EffectTexture.TextureUsage.LUT_3D) {
                if (aesBoostWrapper.lut3DFilter == null) {
                    GLLut3DFilter gLLut3DFilter = new GLLut3DFilter(this.mTexType);
                    gLLut3DFilter.setSurfaceTexture(videoSurfaceTexture);
                    if (gLLut3DFilter.init(null) != 0) {
                        gLLut3DFilter.release();
                        gLLut3DFilter = null;
                    }
                    aesBoostWrapper.lut3DFilter = gLLut3DFilter;
                }
                GLLut3DFilter gLLut3DFilter2 = aesBoostWrapper.lut3DFilter;
                if (gLLut3DFilter2 != null) {
                    if (effectTextureProcess.getTexTarget() == 36197) {
                        if (this.mFrameBuffer == null) {
                            initFbo();
                        }
                        this.mTexOesDrawer.setSurfaceTexture(videoSurfaceTexture);
                        effectTextureProcess = this.mTexOesDrawer.process(effectTextureProcess, this.mFrameBuffer);
                    }
                    gLLut3DFilter2.setSurfaceTexture(videoSurfaceTexture);
                    gLLut3DFilter2.setLutTexture(effectTextureProcess3.getTexID());
                    gLLut3DFilter2.setOption(20, effectTextureProcess3.getAlpha());
                    gLDefaultFilter = gLLut3DFilter2;
                } else {
                    effectConfig.setEffectOpen(28, 0);
                }
            }
        }
        this.mCurrentDrawer = gLDefaultFilter;
        if (gLDefaultFilter == null) {
            return -1;
        }
        gLDefaultFilter.setSurfaceTexture(videoSurfaceTexture);
        gLDefaultFilter.setOption(26, videoSurfaceTexture.mLayoutMode);
        gLDefaultFilter.setOption(27, videoSurfaceTexture.mLayoutRatio);
        if (videoSurfaceTexture.getIntOption(146) == 1) {
            gLDefaultFilter.setOption(30, videoSurfaceTexture.mIsMirrorHorizontal);
            gLDefaultFilter.setOption(31, videoSurfaceTexture.mIsMirrorVertical);
            gLDefaultFilter.setOption(29, videoSurfaceTexture.mRotationType);
        } else {
            gLDefaultFilter.setOption(29, videoSurfaceTexture.mRotationType);
            gLDefaultFilter.setOption(30, videoSurfaceTexture.mIsMirrorHorizontal);
            gLDefaultFilter.setOption(31, videoSurfaceTexture.mIsMirrorVertical);
        }
        gLDefaultFilter.setOption(10006, i2);
        gLDefaultFilter.setOption(10007, i);
        if (this.mTexType == 1) {
            Bundle cropParamsBundle = videoSurfaceTexture.getCropParamsBundle(z, surface);
            if (cropParamsBundle != null) {
                gLDefaultFilter.setOption(cropParamsBundle);
            } else if (!z && videoSurfaceTexture.getIntOption(171) == 1) {
                gLDefaultFilter.resetCropParams();
            }
        }
        if (!z) {
            gLDefaultFilter.setOption(AbsEffect.OPTION_EFFECT_INT_TRACK_EVENT, 1);
        }
        gLDefaultFilter.process(effectTextureProcess, null);
        int intOption = gLDefaultFilter.getIntOption(GLDefaultFilter.OPTION_FILTER_INT_GL_ERROR);
        if (this.mTexType == 1) {
            resetRotationMirrorParams();
        }
        return intOption;
    }

    private void frameBufferCallback(VideoSurfaceTexture videoSurfaceTexture) {
        Bundle frameCallbackBundle;
        ByteBuffer byteBufferAllocateDirect;
        if (videoSurfaceTexture == null || (frameCallbackBundle = videoSurfaceTexture.getFrameCallbackBundle()) == null) {
            return;
        }
        EffectTexture effectTexture = videoSurfaceTexture.getEffectTexture();
        if (effectTexture == null || effectTexture.getTexTarget() == 3553) {
            TextureRenderLog.e(-1, this.LOG_TAG, "invalid effectTexture:" + effectTexture);
            return;
        }
        if (this.mFrameBuffer == null) {
            initFbo();
        }
        int i = frameCallbackBundle.getInt(TextureRenderKeys.KEY_IS_BUFFER_TYPE);
        this.mTexOesDrawer.setSurfaceTexture(videoSurfaceTexture);
        this.mTexOesDrawer.setOption(10006, videoSurfaceTexture.getViewportWidth());
        this.mTexOesDrawer.setOption(10007, videoSurfaceTexture.getViewportHeight());
        if (i == 2) {
            this.mTexOesDrawer.setOption(31, 1);
        }
        EffectTexture effectTextureProcess = this.mTexOesDrawer.process(effectTexture, this.mFrameBuffer);
        this.mTexOesDrawer.setOption(31, 0);
        int texID = effectTextureProcess.getTexID();
        if (texID == -1) {
            return;
        }
        VideoSurface.FrameRenderCallback frameRenderCallback = (VideoSurface.FrameRenderCallback) frameCallbackBundle.getSerializable(TextureRenderKeys.KEY_IS_CALLBACK);
        int width = effectTextureProcess.getWidth();
        int height = effectTextureProcess.getHeight();
        try {
            if (i != 2) {
                if (i == 1) {
                    try {
                        frameRenderCallback.onTextureCallback(6408, 2, texID, this.mEGLRuntime.eglContext, width, height, System.currentTimeMillis());
                        return;
                    } catch (Exception e) {
                        e = e;
                        frameRenderCallback = frameRenderCallback;
                        TextureRenderLog.e(this.mTexType, this.LOG_TAG, "frame callback failed " + e.getMessage());
                        if (i == 2) {
                            frameRenderCallback.onBytebufferCallbck(-1, null, -1, -1, System.currentTimeMillis());
                            return;
                        } else {
                            frameRenderCallback.onTextureCallback(-1, -1, -1, null, -1, -1, System.currentTimeMillis());
                            return;
                        }
                    }
                }
                return;
            }
            int i2 = width * height * 4;
            if (frameCallbackBundle.getBoolean(TextureRenderKeys.KEY_IS_REUSE_BUFFER)) {
                ByteBuffer byteBuffer = this.mFrameCallbackBufffer;
                if (byteBuffer == null || byteBuffer.capacity() < i2) {
                    this.mFrameCallbackBufffer = ByteBuffer.allocateDirect(i2);
                }
                byteBufferAllocateDirect = this.mFrameCallbackBufffer;
            } else {
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(i2);
            }
            byteBufferAllocateDirect.rewind();
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            FrameBuffer frameBuffer = this.mFrameBuffer;
            if (frameBuffer != null) {
                frameBuffer.bindTexture2D(texID);
            }
            ByteBuffer byteBuffer2 = byteBufferAllocateDirect;
            GLES20.glReadPixels(0, 0, width, height, 6408, 5121, byteBuffer2);
            FrameBuffer frameBuffer2 = this.mFrameBuffer;
            if (frameBuffer2 != null) {
                frameBuffer2.unbindTexture2D();
            }
            int iCheckGLError = TexGLUtils.checkGLError(this.mTexType, "handleFrameCallback");
            if (iCheckGLError != 0) {
                videoSurfaceTexture.notifyError(iCheckGLError, 0, "handleFrameCallback");
            }
            byteBuffer2.rewind();
            frameRenderCallback.onBytebufferCallbck(2, byteBuffer2, width, height, System.currentTimeMillis());
        } catch (Exception e2) {
            e = e2;
        }
    }

    private int getConsumerHeight(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEGLRuntime.eglDisplay, eGLSurface, 12374, iArr, 0);
        return iArr[0];
    }

    private int getConsumerWidth(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEGLRuntime.eglDisplay, eGLSurface, 12375, iArr, 0);
        return iArr[0];
    }

    private AbsEffect getEffect(int i) {
        AbsEffect absEffect = this.mMultiRenderTargetFilter;
        if (absEffect != null && i == absEffect.getIntOption(10005)) {
            return this.mMultiRenderTargetFilter;
        }
        for (AbsEffect nextEffect = this.mTopEffect.getNextEffect(); nextEffect != null; nextEffect = nextEffect.getNextEffect()) {
            if (nextEffect.getIntOption(10005) == i) {
                return nextEffect;
            }
        }
        return null;
    }

    public static synchronized VideoTextureRenderer getRenderer(EGLContext eGLContext, EGLConfig eGLConfig) {
        try {
            if (mRenderInstance == null) {
                mRenderInstance = new VideoTextureRenderer(new EffectConfig(0), 0, eGLContext, eGLConfig);
            }
            VideoTextureRenderer videoTextureRenderer = mRenderInstance;
            if (videoTextureRenderer != null && videoTextureRenderer.mState == -1) {
                return null;
            }
            return mRenderInstance;
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean hasEffectOpen(VideoSurfaceTexture videoSurfaceTexture) {
        ConcurrentHashMap<Integer, Integer> effectConfigMap = this.mEffectConfig.getEffectConfigMap();
        EffectConfig effectConfig = videoSurfaceTexture.getEffectConfig();
        for (Map.Entry<Integer, Integer> entry : effectConfigMap.entrySet()) {
            if (entry.getKey().intValue() != 11 && entry.getValue().intValue() == 1 && effectConfig.getEffectOpen(entry.getKey().intValue())) {
                return true;
            }
        }
        return false;
    }

    private int initEffect(Bundle bundle, VideoSurfaceTexture videoSurfaceTexture) throws NoSuchMethodException, SecurityException {
        int iInit;
        AbsEffect absEffectCreateEffect;
        int i = bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE);
        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "initeffect:" + i);
        AbsEffect effect = null;
        byte b = 0;
        if (i == 1 || i == 5) {
            AbsEffect effect2 = getEffect(i);
            if (effect2 == null && (effect2 = EffectFactory.createEffect(this.mTexType, i)) == null) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "create effect failed");
                return -1;
            }
            if (!checkUseOesFormat(effect2) || DeviceManager.isVRDevice()) {
                initFbo();
                bundle.putInt(TextureRenderKeys.KEY_IS_TEXTURE_TYPE, 3553);
            } else {
                bundle.putInt(TextureRenderKeys.KEY_IS_TEXTURE_TYPE, 36197);
            }
            effect2.setSurfaceTexture(videoSurfaceTexture);
            effect2.setShareEGLShareConfig(this.mEGLRuntime.eglConfig);
            effect2.setEGLShareContext(this.mEGLRuntime.eglContext);
            iInit = effect2.init(bundle);
            if (iInit < 0) {
                effect2.release();
                this.mErrorList.offer(Integer.valueOf(i == 5 ? 1 : 3));
            } else {
                effect = effect2;
            }
        } else {
            if (i == 11) {
                if (this.mTex2dDrawer == null) {
                    return -1;
                }
                this.mTexOesDrawer.setOption(bundle);
                initFbo();
                checkUseOesFormat(this.mTexOesDrawer);
                this.mEffectConfig.setEffectOpen(i, 1);
                if (videoSurfaceTexture != null && bundle.containsKey(TextureRenderKeys.KEY_IS_USE_EFFECT)) {
                    videoSurfaceTexture.setEffectOpen(i, bundle.getInt(TextureRenderKeys.KEY_IS_USE_EFFECT), bundle);
                }
                return 0;
            }
            if (i == 16) {
                if (this.mVqscoreWrapper == null) {
                    BMFVQScoreWrapper bMFVQScoreWrapper = (BMFVQScoreWrapper) EffectFactory.createEffect(this.mTexType, i);
                    this.mVqscoreWrapper = bMFVQScoreWrapper;
                    if (bMFVQScoreWrapper != null) {
                        bMFVQScoreWrapper.setSurfaceTexture(videoSurfaceTexture);
                        this.mVqscoreWrapper.setParentRender(this);
                        this.mVqscoreWrapper.downloadModel(bundle);
                    }
                }
                return 0;
            }
            if (i != 28) {
                effect = getEffect(i);
                if (effect == null) {
                    effect = EffectFactory.createEffect(this.mTexType, i);
                }
                if (effect == null) {
                    TextureRenderLog.d(this.mTexType, this.LOG_TAG, "create effect fail" + i);
                    return -1;
                }
                effect.setSurfaceTexture(videoSurfaceTexture);
                effect.setParentRender(this);
                bundle.putInt(TextureRenderKeys.KEY_IS_TEXTURE_TYPE, checkUseOesFormat(effect) ? 36197 : 3553);
                iInit = effect.init(bundle);
                if (i == 22) {
                    this.mMultiRenderTargetFilter = effect;
                }
            } else {
                EGLRuntime eGLRuntime = this.mEGLRuntime;
                int gLMajorVersion = eGLRuntime != null ? eGLRuntime.getGLMajorVersion() : 2;
                if (gLMajorVersion < 3) {
                    TextureRenderLog.e(this.mTexType, this.LOG_TAG, "unsupported " + i + " gl version = " + gLMajorVersion);
                    return -1;
                }
                if (videoSurfaceTexture == null) {
                    TextureRenderLog.e(this.mTexType, this.LOG_TAG, "invalid surface texture " + i);
                    return -1;
                }
                AesBoostWrapper aesBoostWrapper = this.mAesBoostWrapperMap.get(videoSurfaceTexture);
                if (aesBoostWrapper == null) {
                    absEffectCreateEffect = EffectFactory.createEffect(this.mTexType, i);
                    if (absEffectCreateEffect == null) {
                        TextureRenderLog.e(this.mTexType, this.LOG_TAG, "create effect failed " + i);
                        return -1;
                    }
                    AesBoostWrapper aesBoostWrapper2 = new AesBoostWrapper();
                    aesBoostWrapper2.aesBoostFilter = absEffectCreateEffect;
                    this.mAesBoostWrapperMap.put(videoSurfaceTexture, aesBoostWrapper2);
                } else {
                    absEffectCreateEffect = aesBoostWrapper.aesBoostFilter;
                }
                effect = absEffectCreateEffect;
                effect.setSurfaceTexture(videoSurfaceTexture);
                effect.setParentRender(this);
                iInit = effect.init(bundle);
                if (iInit != 0) {
                    TextureRenderLog.e(this.mTexType, this.LOG_TAG, "init effect failed " + i);
                    effect.release();
                    this.mAesBoostWrapperMap.remove(videoSurfaceTexture);
                    return -1;
                }
            }
        }
        if (effect != null) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "initeffect successful:" + i);
            this.mEffectConfig.setEffectOpen(i, 1);
            if (this.mTex2dDrawer == null) {
                setup2DGraphics();
            }
            if (bundle.containsKey(TextureRenderKeys.KEY_IS_EFFECT_ORDER)) {
                effect.setOption(10011, bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_ORDER));
            }
            if (getEffect(i) == null && i != 28) {
                this.mTopEffect.insertEffect(effect);
            }
            if (i != 1 && i != 5) {
                initFbo();
            }
            if (videoSurfaceTexture != null && bundle.containsKey(TextureRenderKeys.KEY_IS_USE_EFFECT)) {
                videoSurfaceTexture.setEffectOpen(i, bundle.getInt(TextureRenderKeys.KEY_IS_USE_EFFECT), bundle);
            }
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "initEffect chain:" + this.mTopEffect.toString());
        return iInit;
    }

    private void initFbo() {
        if (this.mFrameBuffer == null) {
            this.mFrameBuffer = new FrameBuffer();
        }
        if (this.mEffectTextureManager == null) {
            this.mEffectTextureManager = new EffectTextureManager(this.mTexType);
        }
    }

    private void initTileVideoSurfaceTexture() {
        ITexture texture = getTexture();
        if (texture == null) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "tile surface texture init failed");
            return;
        }
        VideoSurfaceTexture videoSurfaceTexture = new VideoSurfaceTexture(texture, this.mHandler, this);
        videoSurfaceTexture.setEffectOpen(18, 1, null);
        videoSurfaceTexture.setOption(5, this.mTexType);
        videoSurfaceTexture.bindEGLEnv(this.mEGLRuntime);
        texture.decRef();
        this.mTileVideoSurfaceTexture = videoSurfaceTexture;
    }

    private EffectTexture processEffectTexture(VideoSurfaceTexture videoSurfaceTexture, EffectTexture effectTexture) {
        boolean z;
        boolean z2 = true;
        videoSurfaceTexture.effectChainBegin();
        EffectConfig effectConfig = videoSurfaceTexture.getEffectConfig();
        AbsEffect nextEffect = this.mTopEffect.getNextEffect();
        EffectTexture effectTextureProcess = effectTexture;
        while (nextEffect != null) {
            int intOption = nextEffect.getIntOption(10005);
            if (effectConfig.getEffectOpen(intOption)) {
                if (effectTextureProcess.getTexTarget() == 36197 && nextEffect.getIntOption(10004) == 3553 && !effectConfig.getEffectOpen(18)) {
                    if (this.mTexType == 1) {
                        this.mTexOesDrawer.resetCropParams();
                    }
                    this.mTexOesDrawer.setSurfaceTexture(videoSurfaceTexture);
                    if (DeviceManager.isVRDevice()) {
                        EffectTexture.FilterType filterType = EffectTexture.FilterType.NEAREST;
                        effectTexture.switchFilterType(filterType, filterType);
                    }
                    if (this.mFrameBuffer == null) {
                        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init fbo before oesTo2d process");
                        initFbo();
                    }
                    if (effectTextureProcess.getRect() != null) {
                        this.mTexOesDrawer.setOption(AbsEffect.OPTION_EFFECT_INT_DO_CLIP, 1);
                    }
                    effectTextureProcess = this.mTexOesDrawer.process(effectTextureProcess, this.mFrameBuffer);
                    this.mTexOesDrawer.setOption(AbsEffect.OPTION_EFFECT_INT_DO_CLIP, 0);
                    if (DeviceManager.isVRDevice()) {
                        EffectTexture.FilterType filterType2 = EffectTexture.FilterType.LINEAR;
                        effectTexture.switchFilterType(filterType2, filterType2);
                    }
                }
                if (videoSurfaceTexture.getLastComeFrameType() == 4 && effectTextureProcess.getTexTarget() == 3553 && nextEffect.getIntOption(10004) == 36197 && reInitIfNeed(intOption, 3553) != 0) {
                    if (intOption == 5) {
                        this.mErrorList.offer(1);
                    } else if (intOption == 1) {
                        this.mErrorList.offer(3);
                    } else {
                        this.mErrorList.offer(6);
                    }
                }
                nextEffect.setSurfaceTexture(videoSurfaceTexture);
                if (effectTextureProcess.getRect() == null) {
                    z = true;
                    nextEffect.setOption(AbsEffect.OPTION_EFFECT_INT_DO_CLIP, 0);
                } else if (nextEffect.getIntOption(AbsEffect.OPTION_EFFECT_INT_SUPPORT_CLIP) == 1) {
                    nextEffect.setOption(AbsEffect.OPTION_EFFECT_INT_DO_CLIP, 1);
                    z = true;
                } else {
                    if (effectTextureProcess.getTexTarget() != 36197) {
                        TextureRenderLog.e(this.mTexType, this.LOG_TAG, "unable to process clip before effect process");
                        return effectTextureProcess;
                    }
                    if (this.mFrameBuffer == null) {
                        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init fbo before clip process, filter:" + intOption);
                        initFbo();
                    }
                    this.mTexOesDrawer.setSurfaceTexture(videoSurfaceTexture);
                    this.mTexOesDrawer.setOption(AbsEffect.OPTION_EFFECT_INT_DO_CLIP, 1);
                    effectTextureProcess = this.mTexOesDrawer.process(effectTextureProcess, this.mFrameBuffer);
                    this.mTexOesDrawer.setOption(AbsEffect.OPTION_EFFECT_INT_DO_CLIP, 0);
                    if (nextEffect.getIntOption(10004) != 36197 || reInitIfNeed(intOption, 3553) == 0) {
                        z = true;
                    } else if (intOption == 5) {
                        this.mErrorList.offer(1);
                        z = true;
                    } else {
                        z = true;
                        if (intOption == 1) {
                            this.mErrorList.offer(3);
                        } else {
                            this.mErrorList.offer(6);
                        }
                    }
                }
                if (nextEffect.getIntOption(10005) == 18) {
                    nextEffect.setOption(10006, videoSurfaceTexture.getViewportWidth());
                    nextEffect.setOption(10007, videoSurfaceTexture.getViewportHeight());
                }
                if (videoSurfaceTexture.getExtraVideoSurfaceTexture() != null) {
                    VideoSurfaceTexture extraVideoSurfaceTexture = videoSurfaceTexture.getExtraVideoSurfaceTexture();
                    effectTextureProcess.setExtraEffectTexture(new EffectTexture[]{new EffectTexture((EffectTextureManager) null, extraVideoSurfaceTexture.getTexId().lock(), extraVideoSurfaceTexture.getTexWidth(), extraVideoSurfaceTexture.getTexHeight(), 36197, (Bundle) null)});
                    extraVideoSurfaceTexture.getTexId().unlock();
                }
                if (!DeviceManager.isVRDevice() ? checkDirectRenderToScreen(nextEffect, videoSurfaceTexture) : false) {
                    switchContextToMainSurface(videoSurfaceTexture, Boolean.FALSE);
                }
                effectTextureProcess = nextEffect.process(effectTextureProcess, this.mFrameBuffer);
            } else {
                z = z2;
                videoSurfaceTexture.setOption(19, intOption, 0);
            }
            nextEffect = nextEffect.getNextEffect();
            z2 = z;
        }
        videoSurfaceTexture.effectChainEnd();
        return effectTextureProcess;
    }

    private int reInitIfNeed(int i, int i2) {
        AbsEffect effect = getEffect(i);
        if (effect == null || effect.getIntOption(10004) == i2) {
            return 0;
        }
        Bundle initBundle = effect.getInitBundle();
        if (initBundle != null) {
            initBundle.putInt(TextureRenderKeys.KEY_IS_TEXTURE_TYPE, i2);
            initBundle.putInt(TextureRenderKeys.KEY_IS_REINIT_EFFECT_FOR_TEXTARGET_CHANGED, 1);
        }
        int iInit = effect.init(initBundle);
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "reInit, effectType:" + i + ",texTarget:" + TexGLUtils.texTargetToString(i2));
        if (iInit == 0) {
            return 0;
        }
        effect.release();
        return iInit;
    }

    private void releaseEffect(Bundle bundle, VideoSurfaceTexture videoSurfaceTexture) {
        if (bundle == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "releaseEffect bundle null");
            return;
        }
        int i = bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE);
        if (i == 29) {
            if (videoSurfaceTexture != null) {
                for (AbsEffect nextEffect = this.mTopEffect.getNextEffect(); nextEffect != null; nextEffect = nextEffect.getNextEffect()) {
                    videoSurfaceTexture.setOption(19, nextEffect.getIntOption(10005), 0);
                }
            }
            deinitEffectComponents();
        } else {
            if (i == 28) {
                AesBoostWrapper aesBoostWrapper = this.mAesBoostWrapperMap.get(videoSurfaceTexture);
                if (aesBoostWrapper == null) {
                    return;
                }
                AbsEffect absEffect = aesBoostWrapper.aesBoostFilter;
                if (absEffect != null) {
                    absEffect.release();
                }
                GLLut3DFilter gLLut3DFilter = aesBoostWrapper.lut3DFilter;
                if (gLLut3DFilter != null) {
                    gLLut3DFilter.release();
                }
                this.mAesBoostWrapperMap.remove(videoSurfaceTexture);
            } else {
                AbsEffect effect = getEffect(i);
                if (effect != null) {
                    effect.release();
                }
            }
            this.mEffectConfig.setEffectOpen(i, 0);
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.setOption(19, i, 0);
            }
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "releaseEffect type:" + i + " chain:" + this.mTopEffect);
    }

    private void resetCropParams() {
        GLOesTo2DFilter gLOesTo2DFilter = this.mTexOesDrawer;
        if (gLOesTo2DFilter != null) {
            gLOesTo2DFilter.resetCropParams();
        }
        GLDefaultFilter gLDefaultFilter = this.mTex2dDrawer;
        if (gLDefaultFilter != null) {
            gLDefaultFilter.resetCropParams();
        }
    }

    private void resetRotationMirrorParams() {
        GLOesTo2DFilter gLOesTo2DFilter = this.mTexOesDrawer;
        if (gLOesTo2DFilter != null) {
            gLOesTo2DFilter.setOption(30, 0);
            this.mTexOesDrawer.setOption(31, 0);
            this.mTexOesDrawer.setOption(29, 0);
            this.mTexOesDrawer.setOption(26, 1);
        }
        GLDefaultFilter gLDefaultFilter = this.mTex2dDrawer;
        if (gLDefaultFilter != null) {
            gLDefaultFilter.setOption(30, 0);
            this.mTex2dDrawer.setOption(31, 0);
            this.mTex2dDrawer.setOption(29, 0);
            this.mTex2dDrawer.setOption(26, 1);
        }
    }

    private void saveImage(Message message) {
        int iRound;
        int intOption;
        int iRound2;
        int intOption2;
        ByteBuffer byteBufferAllocateDirect;
        GLDefaultFilter gLDefaultFilter;
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) message.obj;
        Bundle data = message.getData();
        VideoSurface.SaveFrameCallback saveFrameCallback = (VideoSurface.SaveFrameCallback) data.getSerializable(TextureRenderKeys.KEY_IS_CALLBACK);
        if (saveFrameCallback != null) {
            try {
                int viewportWidth = videoSurfaceTexture.getViewportWidth();
                int viewportHeight = videoSurfaceTexture.getViewportHeight();
                if (!data.getBoolean(TextureRenderKeys.KEY_IS_ORIGIN_VIDEO, false) || (gLDefaultFilter = this.mCurrentDrawer) == null) {
                    iRound = 0;
                    intOption = 0;
                    iRound2 = viewportWidth;
                    intOption2 = viewportHeight;
                } else {
                    iRound = gLDefaultFilter.getIntOption(GLDefaultFilter.OPTION_FILTER_INT_PORT_X);
                    intOption = this.mCurrentDrawer.getIntOption(GLDefaultFilter.OPTION_FILTER_INT_PORT_Y);
                    iRound2 = this.mCurrentDrawer.getIntOption(20001);
                    intOption2 = this.mCurrentDrawer.getIntOption(GLDefaultFilter.OPTION_FILTER_INT_PORT_HEIGHT);
                }
                float f = data.getFloat("width", -1.0f);
                if (f > 0.0f) {
                    float f2 = viewportWidth;
                    iRound2 = Math.round(f * f2);
                    float f3 = viewportHeight;
                    int iRound3 = Math.round(data.getFloat("height") * f3);
                    iRound = Math.round(data.getFloat(TextureRenderKeys.KEY_IS_X) * f2);
                    int iRound4 = Math.round(data.getFloat(TextureRenderKeys.KEY_IS_Y) * f3);
                    intOption2 = iRound3;
                    intOption = iRound4;
                }
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "async saveframe = " + iRound2 + ", " + intOption2 + " viewW:" + viewportWidth + " viewH:" + viewportHeight);
                int i = iRound2 * intOption2 * 4;
                if (data.getBoolean(TextureRenderKeys.KEY_IS_REUSE_BUFFER)) {
                    ByteBuffer byteBuffer = this.mSaveFrameBuffer;
                    if (byteBuffer == null || byteBuffer.capacity() < i) {
                        this.mSaveFrameBuffer = ByteBuffer.allocateDirect(i);
                    }
                    byteBufferAllocateDirect = this.mSaveFrameBuffer;
                } else {
                    byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
                }
                ByteBuffer byteBuffer2 = byteBufferAllocateDirect;
                byteBuffer2.rewind();
                byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
                GLES20.glFinish();
                int i2 = iRound;
                int i3 = iRound2;
                int i4 = intOption;
                int i5 = intOption2;
                GLES20.glReadPixels(i2, i4, i3, i5, 6408, 5121, byteBuffer2);
                int iCheckGLError = TexGLUtils.checkGLError(this.mTexType, "handleSaveFrame");
                if (iCheckGLError != 0) {
                    videoSurfaceTexture.notifyError(iCheckGLError, 0, "handleSaveFrame");
                }
                byteBuffer2.rewind();
                int i6 = i3 * 4;
                byte[] bArr = new byte[i6];
                for (int i7 = 0; i7 < i5 / 2; i7++) {
                    byteBuffer2.get(bArr);
                    System.arraycopy(byteBuffer2.array(), byteBuffer2.limit() - byteBuffer2.position(), byteBuffer2.array(), byteBuffer2.position() - i6, i6);
                    System.arraycopy(bArr, 0, byteBuffer2.array(), byteBuffer2.limit() - byteBuffer2.position(), i6);
                }
                byteBuffer2.rewind();
                saveFrameCallback.onFrame(byteBuffer2, i3, i5);
            } catch (Exception e) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "save frame failed " + e.getMessage());
                saveFrameCallback.onFrame(null, 0, 0);
            }
        }
    }

    private void setEffect(Bundle bundle, VideoSurfaceTexture videoSurfaceTexture) throws NoSuchMethodException, SecurityException {
        AbsEffect absEffect;
        if (bundle == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "set effect but missing bundle?");
            return;
        }
        int i = bundle.getInt("action");
        if (i == 21) {
            initEffect(bundle, videoSurfaceTexture);
            return;
        }
        if (i == 32) {
            releaseEffect(bundle, videoSurfaceTexture);
            return;
        }
        if (i == 151) {
            BMFVQScoreWrapper bMFVQScoreWrapper = this.mVqscoreWrapper;
            if (bMFVQScoreWrapper != null) {
                bMFVQScoreWrapper.init(bundle);
                return;
            }
            return;
        }
        if (i == 177) {
            if (this.mPureColorDetector == null) {
                this.mPureColorDetector = new PureColorDetector(this.mTexType);
            }
            this.mPureColorDetector.setParentRender(this);
            this.mPureColorDetector.init(bundle);
            return;
        }
        if (bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE) != 28) {
            AbsEffect effect = getEffect(bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE));
            if (effect != null) {
                effect.setOption(bundle);
                return;
            }
            return;
        }
        AesBoostWrapper aesBoostWrapper = this.mAesBoostWrapperMap.get(videoSurfaceTexture);
        if (aesBoostWrapper == null || (absEffect = aesBoostWrapper.aesBoostFilter) == null) {
            return;
        }
        absEffect.setOption(bundle);
    }

    private void setup2DGraphics() {
        try {
            GLDefaultFilter gLDefaultFilter = this.mTex2dDrawer;
            if (gLDefaultFilter != null) {
                gLDefaultFilter.release();
            }
            GLDefaultFilter gLDefaultFilter2 = (GLDefaultFilter) EffectFactory.createEffect(this.mTexType, 7);
            this.mTex2dDrawer = gLDefaultFilter2;
            if (gLDefaultFilter2 == null) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "create effect failed");
                return;
            }
            gLDefaultFilter2.init(null);
            this.mTex2dDrawer.setParentRender(this);
            GLBlitFilter gLBlitFilter = this.mBlitFilter;
            if (gLBlitFilter != null) {
                gLBlitFilter.release();
            }
            GLBlitFilter gLBlitFilter2 = (GLBlitFilter) EffectFactory.createEffect(this.mTexType, 25);
            this.mBlitFilter = gLBlitFilter2;
            if (gLBlitFilter2 == null) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "create effectblit failed");
            } else {
                gLBlitFilter2.init(null);
                this.mBlitFilter.setParentRender(this);
            }
        } catch (Exception e) {
            notifyEGLError(0, e.toString());
        }
    }

    private void setupGraphics() {
        Bundle bundle;
        try {
            GLOesTo2DFilter gLOesTo2DFilter = this.mTexOesDrawer;
            if (gLOesTo2DFilter != null) {
                gLOesTo2DFilter.release();
            }
            GLOesTo2DFilter gLOesTo2DFilter2 = (GLOesTo2DFilter) EffectFactory.createEffect(this.mTexType, 3);
            this.mTexOesDrawer = gLOesTo2DFilter2;
            if (gLOesTo2DFilter2 == null) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "create effect failed");
                return;
            }
            if (this.mTexType == 1 || this.mEGLRuntime == null) {
                bundle = null;
            } else {
                bundle = new Bundle();
                bundle.putInt(TextureRenderKeys.KEY_IS_GL_MAJOR_VERSION, this.mEGLRuntime.getGLMajorVersion());
                bundle.putInt(TextureRenderKeys.KEY_IS_GL_MINOR_VERSION, this.mEGLRuntime.getGLMinorVersion());
            }
            this.mTexOesDrawer.init(bundle);
            this.mTexOesDrawer.setParentRender(this);
            GLBlitOESFliter gLBlitOESFliter = this.mBlitOESFliter;
            if (gLBlitOESFliter != null) {
                gLBlitOESFliter.release();
            }
            GLBlitOESFliter gLBlitOESFliter2 = (GLBlitOESFliter) EffectFactory.createEffect(this.mTexType, 26);
            this.mBlitOESFliter = gLBlitOESFliter2;
            if (gLBlitOESFliter2 == null) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "create effectoesblitTo2d failed");
            } else {
                gLBlitOESFliter2.init(bundle);
                this.mBlitOESFliter.setParentRender(this);
            }
        } catch (Exception e) {
            notifyEGLError(0, e.toString());
        }
    }

    private boolean surfaceTextureUpdateImage(VideoSurfaceTexture videoSurfaceTexture) {
        try {
            if (videoSurfaceTexture == null) {
                TextureRenderLog.d(this.mTexType, this.LOG_TAG, "surface texture is null not draw");
                return false;
            }
            videoSurfaceTexture.lock();
            if (videoSurfaceTexture.isRelease()) {
                TextureRenderLog.d(this.mTexType, this.LOG_TAG, "surface texture is released not draw");
                return false;
            }
            videoSurfaceTexture.updateTexImage();
            videoSurfaceTexture.mFrameReady = false;
            videoSurfaceTexture.unlock();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "surface texture no draw" + e.toString());
            return false;
        } finally {
            videoSurfaceTexture.unlock();
        }
    }

    private boolean switchContextToMainSurface(VideoSurfaceTexture videoSurfaceTexture, Boolean bool) {
        if (videoSurfaceTexture.isCurrentObject()) {
            if (!bool.booleanValue()) {
                return true;
            }
            videoSurfaceTexture.makeCurrent();
            return true;
        }
        if (videoSurfaceTexture.isMakeCurrent()) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "not active texture but already make current : " + videoSurfaceTexture);
            videoSurfaceTexture.makeCurrent();
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "texture switch surface & playing ");
            return true;
        }
        TextureRenderLog.e(this.mTexType, this.LOG_TAG, "tex: " + videoSurfaceTexture + " not current object id " + videoSurfaceTexture.getOjbectId());
        videoSurfaceTexture.effectChainEnd();
        return false;
    }

    private boolean updateTexImage(VideoSurfaceTexture videoSurfaceTexture) {
        try {
            try {
                videoSurfaceTexture.lock();
                if (videoSurfaceTexture.isRelease()) {
                    TextureRenderLog.d(this.mTexType, this.LOG_TAG, "surface texture is released not draw");
                }
                videoSurfaceTexture.updateTexImage();
                videoSurfaceTexture.unlock();
                return !videoSurfaceTexture.needDrop();
            } catch (Exception e) {
                e.printStackTrace();
                videoSurfaceTexture.unlock();
                return false;
            }
        } catch (Throwable th) {
            videoSurfaceTexture.unlock();
            throw th;
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void deinitEffectComponents() {
        for (AbsEffect absEffectRelease = this.mTopEffect.release(); absEffectRelease != null; absEffectRelease = absEffectRelease.release()) {
            this.mEffectConfig.setEffectOpen(absEffectRelease.getIntOption(10005), 0);
        }
        EffectConfig effectConfig = this.mEffectConfig;
        if (effectConfig != null && this.mVqscoreWrapper != null) {
            effectConfig.setEffectOpen(16, 0);
            this.mVqscoreWrapper.release();
        }
        AbsEffect absEffect = this.mMultiRenderTargetFilter;
        if (absEffect != null) {
            absEffect.release();
            this.mMultiRenderTargetFilter = null;
        }
        Iterator<Map.Entry<VideoSurfaceTexture, AesBoostWrapper>> it = this.mAesBoostWrapperMap.entrySet().iterator();
        while (it.hasNext()) {
            AesBoostWrapper value = it.next().getValue();
            AbsEffect absEffect2 = value.aesBoostFilter;
            if (absEffect2 != null) {
                absEffect2.release();
            }
            GLLut3DFilter gLLut3DFilter = value.lut3DFilter;
            if (gLLut3DFilter != null) {
                gLLut3DFilter.release();
            }
        }
        this.mAesBoostWrapperMap.clear();
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void deinitGLComponents() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "delete program");
        this.mCurrentDrawer = null;
        PureColorDetector pureColorDetector = this.mPureColorDetector;
        if (pureColorDetector != null) {
            pureColorDetector.release();
            this.mPureColorDetector = null;
        }
        GLOesTo2DFilter gLOesTo2DFilter = this.mTexOesDrawer;
        if (gLOesTo2DFilter != null) {
            gLOesTo2DFilter.release();
            this.mTexOesDrawer = null;
        }
        GLDefaultFilter gLDefaultFilter = this.mTex2dDrawer;
        if (gLDefaultFilter != null) {
            gLDefaultFilter.release();
            this.mTex2dDrawer = null;
        }
        GLBlitFilter gLBlitFilter = this.mBlitFilter;
        if (gLBlitFilter != null) {
            gLBlitFilter.release();
            this.mBlitFilter = null;
        }
        GLBlitOESFliter gLBlitOESFliter = this.mBlitOESFliter;
        if (gLBlitOESFliter != null) {
            gLBlitOESFliter.release();
            this.mBlitOESFliter = null;
        }
        FrameBuffer frameBuffer = this.mFrameBuffer;
        if (frameBuffer != null) {
            frameBuffer.release();
            this.mFrameBuffer = null;
        }
        EffectTextureManager effectTextureManager = this.mEffectTextureManager;
        if (effectTextureManager != null) {
            effectTextureManager.release();
            this.mEffectTextureManager = null;
        }
        AbsEffect absEffect = this.mHardwareBuffer2GLFilter;
        if (absEffect != null) {
            absEffect.release();
            this.mHardwareBuffer2GLFilter = null;
        }
        AbsEffect absEffect2 = this.mHardwareBufferEGLPoolFilter;
        if (absEffect2 != null) {
            absEffect2.release();
            this.mHardwareBufferEGLPoolFilter = null;
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public VideoSurfaceTexture getExtraVideoSurfaceTexture() {
        return this.mTileVideoSurfaceTexture;
    }

    @Override // com.ss.texturerender.TextureRenderer
    public Object getOption(Bundle bundle) {
        GLDefaultFilter gLDefaultFilter;
        AbsEffect effect = getEffect(bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE));
        if (effect != null) {
            return effect.getOption(bundle);
        }
        if (bundle.getInt("action") == 174 && (gLDefaultFilter = this.mCurrentDrawer) != null) {
            return gLDefaultFilter.getStringOption(11003);
        }
        return null;
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleFrameAvailable(Message message) throws NoSuchMethodException, SecurityException {
        if (message == null) {
            return;
        }
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) message.obj;
        if (videoSurfaceTexture == this.mTileVideoSurfaceTexture) {
            updateTexImage(videoSurfaceTexture);
            return;
        }
        if (videoSurfaceTexture != null && this.mEGLRuntime != null) {
            videoSurfaceTexture.checkGeometry();
        }
        this.mCheckDispatcher.onSurfaceTextureCallbackCalled(videoSurfaceTexture);
        this.mCheckDispatcher.onFrameCome(videoSurfaceTexture);
        boolean zDraw = draw(videoSurfaceTexture, message.arg1);
        frameBufferCallback(videoSurfaceTexture);
        if (zDraw) {
            saveImage(message);
            zDraw = videoSurfaceTexture.render();
        }
        float fElapsedRealtime = SystemClock.elapsedRealtime();
        float floatOption = videoSurfaceTexture.getFloatOption(123);
        int intOption = videoSurfaceTexture.getIntOption(121);
        float floatOption2 = videoSurfaceTexture.getFloatOption(122);
        if (zDraw) {
            intOption++;
        }
        if (intOption > 1) {
            floatOption2 += fElapsedRealtime - floatOption;
        }
        videoSurfaceTexture.setOption(121, intOption);
        videoSurfaceTexture.setOption(122, floatOption2);
        videoSurfaceTexture.setOption(123, fElapsedRealtime);
        if (floatOption2 > 0.0f && intOption > 0) {
            videoSurfaceTexture.setOption(120, ((intOption - 1) * 1000.0f) / floatOption2);
        }
        if (zDraw) {
            this.mCheckDispatcher.onDrawSucceed(videoSurfaceTexture);
        }
        if (message.arg2 == 1) {
            synchronized (videoSurfaceTexture) {
                videoSurfaceTexture.notify();
            }
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleGLThreadMessage(Message message) throws NoSuchMethodException, SecurityException {
        Surface surface;
        int i = message.what;
        if (i != 12) {
            if (i == 25) {
                Bundle data = message.getData();
                Surface surface2 = (Surface) data.getParcelable("surface");
                VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) data.getSerializable(VideoSurfaceTexture.KEY_TEXTURE);
                int i2 = message.arg1;
                if (i2 == 1) {
                    videoSurfaceTexture.initExtraSurface(surface2);
                    return;
                } else if (i2 == 2) {
                    videoSurfaceTexture.releaseExtraSurface(surface2);
                    return;
                } else {
                    if (i2 == 3) {
                        videoSurfaceTexture.releaseAllExtraSurface();
                        return;
                    }
                    return;
                }
            }
            if (i == 26) {
                VideoSurfaceTexture videoSurfaceTexture2 = (VideoSurfaceTexture) message.obj;
                if (videoSurfaceTexture2 != null) {
                    videoSurfaceTexture2.handleUpdateVideoState(message.arg1);
                }
                this.mTopEffect.setOption(1, message.arg1);
                return;
            }
            switch (i) {
                case 34:
                    _setValueToElement(message.arg1, message.arg2);
                    break;
                case 35:
                    Bundle data2 = message.getData();
                    if (data2 != null) {
                        _setValueToElement(message.arg1, data2.getFloat(TextureRenderKeys.KEY_IS_FLOAT_VALUE));
                        break;
                    }
                    break;
                case 36:
                    break;
                default:
                    switch (i) {
                        case 40:
                            resetCropParams();
                            break;
                        case 41:
                            this.mTopEffect.setOption(message.arg1, message.obj);
                            break;
                        case 42:
                            resetRotationMirrorParams();
                            break;
                        case 43:
                            VideoSurfaceTexture videoSurfaceTexture3 = (VideoSurfaceTexture) message.obj;
                            EGLRuntime eGLRuntime = this.mEGLRuntime;
                            if (eGLRuntime != null && eGLRuntime.eglContext != EGL14.EGL_NO_CONTEXT && eGLRuntime.eglDisplay != EGL14.EGL_NO_DISPLAY && videoSurfaceTexture3 != null) {
                                try {
                                    try {
                                        videoSurfaceTexture3.releaseTexImage();
                                        break;
                                    } catch (Exception e) {
                                        TextureRenderLog.e(this.mTexType, this.LOG_TAG, "releseTexImage" + e.toString());
                                        return;
                                    }
                                } catch (Throwable unused) {
                                    return;
                                }
                            }
                            break;
                        case 44:
                            Bundle data3 = message.getData();
                            if (data3 != null && (surface = (Surface) data3.getParcelable("surface")) != null) {
                                VideoSurfaceTexture videoSurfaceTexture4 = (VideoSurfaceTexture) data3.getSerializable(VideoSurfaceTexture.KEY_TEXTURE);
                                videoSurfaceTexture4.releaseExtraSurface(surface);
                                videoSurfaceTexture4.updateSurface(surface);
                                break;
                            }
                            break;
                    }
            }
            return;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "setEffect bundle:" + message.getData() + " surfacetexture:" + message.obj);
        setEffect(message.getData(), (VideoSurfaceTexture) message.obj);
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleSetSurface(Message message) {
        Bundle data = message.getData();
        if (data == null) {
            throw new RuntimeException("update surface but missing bundle?");
        }
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) data.getSerializable(VideoSurfaceTexture.KEY_TEXTURE);
        if (videoSurfaceTexture == null) {
            throw new RuntimeException("update surface but missing texture");
        }
        if (videoSurfaceTexture.handleSurfaceChange(message)) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "texture switch surface & playing");
        }
        Object obj = message.obj;
        if (obj != null) {
            synchronized (obj) {
                obj.notify();
            }
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "set surface done");
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void initGLComponents() {
        if (this.mState == -1) {
            return;
        }
        setupGraphics();
        if (this.mEffectConfig.isOpenSR()) {
            setup2DGraphics();
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void onInternalStateChanged(int i) {
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void onTextureReleased(VideoSurfaceTexture videoSurfaceTexture) throws NoSuchMethodException, SecurityException {
        Bundle bundle = new Bundle();
        bundle.putInt("action", 32);
        bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 28);
        if (this.mHandler == null) {
            setEffect(bundle, videoSurfaceTexture);
            return;
        }
        Message messageObtainMessage = this.mHandler.obtainMessage(36);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.obj = videoSurfaceTexture;
        this.mHandler.sendMessageAtFrontOfQueue(messageObtainMessage);
    }

    @Override // com.ss.texturerender.TextureRenderer
    public synchronized void release() {
        super.release();
        mRenderInstance = null;
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void updateDisplaySize(int i, int i2) {
    }

    private void _setValueToElement(int i, float f) {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "_setValueToElement key:" + i + ", value:" + f);
        this.mTopEffect.setOption(i, f);
    }

    public static synchronized VideoTextureRenderer getRenderer() {
        return getRenderer(null, null);
    }

    public VideoTextureRenderer(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig) {
        super(effectConfig, i, eGLContext, eGLConfig, false);
        this.mErrorList = new LinkedList();
        this.mAesBoostWrapperMap = new HashMap();
        this.mSaveFrameBuffer = null;
        this.mFrameCallbackBufffer = null;
        this.mTileVideoSurfaceTexture = null;
        this.mVqscoreWrapper = null;
        if (effectConfig.isOpenTile()) {
            initTileVideoSurfaceTexture();
        }
        this.mTopEffect = new EmptyEffect(i);
    }

    public VideoTextureRenderer(EffectConfig effectConfig, int i) {
        super(effectConfig, i);
        this.mErrorList = new LinkedList();
        this.mAesBoostWrapperMap = new HashMap();
        this.mSaveFrameBuffer = null;
        this.mFrameCallbackBufffer = null;
        this.mTileVideoSurfaceTexture = null;
        this.mVqscoreWrapper = null;
        this.mTopEffect = new EmptyEffect(i);
    }
}
