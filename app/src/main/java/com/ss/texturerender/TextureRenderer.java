package com.ss.texturerender;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.hardware.HardwareBuffer;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLUtils;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.ss.texturerender.base.EGLRuntime;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.EffectTextureManager;
import com.ss.texturerender.effect.GLDefaultFilter;
import com.ss.texturerender.effect.HardwareBuffer2GLCopyFilter;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

@TargetApi(18)
/* loaded from: classes3.dex */
public abstract class TextureRenderer implements Handler.Callback {
    public static final int ERROR_FATAl = 0;
    public static final int ERROR_WARN = 1;
    private static final long EXPIRE_TIME = 120000;
    protected static final String KEY_SURFACE_OBJ = "surface";
    protected static final int MSG_AUTO_RELEASE = 11;
    protected static final int MSG_CHECK_FRAME_CALLBACK = 37;
    protected static final int MSG_CLEAR_SURFACE = 13;
    protected static final int MSG_DEINIT = 3;
    protected static final int MSG_ERROR = 6;
    protected static final int MSG_GEN_TEXTURE = 9;
    protected static final int MSG_INIT = 1;
    protected static final int MSG_RELEASE_TEX_IMG = 43;
    public static final int MSG_RENDER = 2;
    protected static final int MSG_RESET_CROP_PARAMS = 40;
    protected static final int MSG_RESET_ROTATION_MIRROR_PARAMS = 42;
    protected static final int MSG_RESET_SURFACE = 44;
    protected static final int MSG_SAVE_FRAME = 14;
    protected static final int MSG_SET_ACTIVE_TEXTURE = 10;
    public static final int MSG_SET_EFFECT = 36;
    protected static final int MSG_SET_EXTRA_SURFACE = 25;
    public static final int MSG_SET_FLOAT_OPTION = 35;
    public static final int MSG_SET_INT_OPTION = 34;
    protected static final int MSG_SET_MAIN_SURFACE = 33;
    protected static final int MSG_SET_OBJECT_OPTION = 41;
    protected static final int MSG_SET_OVERLAY_RATIO = 27;
    protected static final int MSG_SET_OVERLAY_SYNC = 31;
    protected static final int MSG_SET_SURFACE = 4;
    public static final int MSG_SR_INIT_CONFIG = 12;
    protected static final int MSG_START_RENDER_CHECK = 38;
    protected static final int MSG_STATE_CHANGED = 7;
    protected static final int MSG_STOP_RENDER_CHECK = 39;
    protected static final int MSG_TEXTURE_RENDERED = 8;
    protected static final int MSG_UPDATE_FRAME_TIME = 32;
    public static final int MSG_UPDATE_VIDEO_STATUS = 26;
    public static final int STATE_ERROR = -1;
    public static final int STATE_EXECUTING = 2;
    public static final int STATE_IDLE = 0;
    public static final int STATE_INITED = 1;
    private static final String VERSION = "3.218.100-tob";
    protected String LOG_TAG;
    private ExecutorService es;
    protected RenderCheckDispatcher mCheckDispatcher;
    protected EGLRuntime mEGLRuntime;
    protected EffectConfig mEffectConfig;
    protected EffectConfig mEffectConfigWant;
    protected EffectTextureManager mEffectTextureManager;
    private OnEglErrorListener mErrorListener;
    private String mErrorReason;
    protected volatile Handler mHandler;
    private final Object mHandlerObject;
    private HandlerThread mHandlerThread;
    protected Handler mNotifyHandler;
    private int mRenderDirectly;
    private Object mSetupFence;
    protected volatile int mState;
    private OnStateChangeListener mStateChangeListener;
    protected int mTexType;
    protected TextureFactory mTextureFactory;
    protected List<VideoSurfaceTexture> mTextureList;
    private ThreadLocal<ThreadRuntime> mThreadRuntime;
    protected int mUpdateSurfaceCount;
    private ReentrantLock mUpdateSurfaceCountLock;

    /* renamed from: com.ss.texturerender.TextureRenderer$1 */
    public class AnonymousClass1 extends Handler {
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            TextureRenderer.this.handleTextureRenderMsg(message);
        }
    }

    /* renamed from: com.ss.texturerender.TextureRenderer$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ CountDownLatch val$latch;
        final /* synthetic */ Message val$message;

        public AnonymousClass2(Message message, CountDownLatch countDownLatch) {
            message = message;
            countDownLatch = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) message.obj;
                    if (videoSurfaceTexture != null && videoSurfaceTexture.getState() != 3) {
                        TextureRenderer.this.handleFrameAvailable(message);
                    }
                } catch (Exception e) {
                    TextureRenderer textureRenderer = TextureRenderer.this;
                    TextureRenderLog.e(textureRenderer.mTexType, textureRenderer.LOG_TAG, "handleFrameAvailable exp = " + e);
                }
            } finally {
                message.recycle();
                countDownLatch.countDown();
            }
        }
    }

    /* renamed from: com.ss.texturerender.TextureRenderer$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ VideoSurfaceTexture val$surfaceTexturetmp;

        public AnonymousClass3(VideoSurfaceTexture videoSurfaceTexture) {
            videoSurfaceTexture = videoSurfaceTexture;
        }

        @Override // java.lang.Runnable
        public void run() {
            videoSurfaceTexture.release(false);
        }
    }

    public class MyEGLErrorCallback implements EGLRuntime.ErrorCallback {
        private MyEGLErrorCallback() {
        }

        @Override // com.ss.texturerender.base.EGLRuntime.ErrorCallback
        public void onError(EGLRuntime eGLRuntime, int i, String str) {
            TextureRenderer.this.notifyEGLError(i, str);
        }

        public /* synthetic */ MyEGLErrorCallback(TextureRenderer textureRenderer, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public interface OnEglErrorListener {
        void onError(int i, String str);
    }

    public interface OnStateChangeListener {
        void onStateChanged(int i);
    }

    public interface OnTextureFocusLossListener {
        void onFocusLoss();
    }

    public TextureRenderer(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig, boolean z) {
        this.mHandlerObject = new Object();
        this.mSetupFence = new Object();
        this.mUpdateSurfaceCount = 0;
        this.es = Executors.newCachedThreadPool();
        this.mRenderDirectly = 0;
        this.mThreadRuntime = new ThreadLocal<>();
        String logTag = TextureRenderLog.getLogTag(this);
        this.LOG_TAG = logTag;
        TextureRenderLog.i(this.mTexType, logTag, "version :3.218.100-tob config:" + effectConfig + " type:" + i + ", useGL3: " + z);
        EGLRuntime eGLRuntime = new EGLRuntime(i, new MyEGLErrorCallback(), eGLContext, eGLConfig);
        this.mEGLRuntime = eGLRuntime;
        eGLRuntime.setUseGL3(z);
        this.mEGLRuntime.setBitDepth(effectConfig != null ? effectConfig.getEGLBitDepth() : 8);
        this.mState = 0;
        this.mErrorReason = null;
        this.mEffectConfig = new EffectConfig(i);
        this.mEffectConfigWant = effectConfig;
        this.mTexType = i;
        this.mTextureFactory = new TextureFactory(this);
        this.mTextureList = new ArrayList();
        init(i);
        this.mUpdateSurfaceCountLock = new ReentrantLock();
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "construct done");
    }

    private void checkExpired() {
        if (this.mHandler != null) {
            if ((this.mEffectConfig.isOpenSR() || this.mEffectConfig.isOpenSharpen() || this.mEffectConfig.getEffectOpen(14)) && (this.mTexType & 4) == 0) {
                return;
            }
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "check expired");
            synchronized (this.mTextureList) {
                try {
                    if (!this.mHandler.hasMessages(8) && !this.mHandler.hasMessages(9)) {
                        if (this.mTextureList.size() == 0) {
                            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "renderer is expired");
                            release();
                            return;
                        }
                        for (VideoSurfaceTexture videoSurfaceTexture : this.mTextureList) {
                            if (!videoSurfaceTexture.isRelease() && (videoSurfaceTexture.isAlive() || !videoSurfaceTexture.couldForceRelease())) {
                                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "a texture is still working " + videoSurfaceTexture);
                                this.mHandler.sendEmptyMessageDelayed(11, 120000L);
                                return;
                            }
                        }
                        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "non live texture , renderer is expired");
                        release();
                        return;
                    }
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "renderer is excuting");
                    this.mHandler.sendEmptyMessageDelayed(11, 120000L);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private VideoSurfaceTexture getSurfaceTexture() {
        int i;
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null && manager.isAsyncRelaseSurfaceTexture() && (i = this.mTexType) == 0) {
            TextureRenderLog.i(i, this.LOG_TAG, "getSurfaceTexture new");
            return getSurfaceTextureNew();
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "getSurfaceTexture old");
        return getSurfaceTextureOld();
    }

    private VideoSurfaceTexture getSurfaceTextureNew() {
        synchronized (this.mTextureList) {
            try {
                Iterator<VideoSurfaceTexture> it = this.mTextureList.iterator();
                int i = 0;
                VideoSurfaceTexture videoSurfaceTexture = null;
                VideoSurfaceTexture videoSurfaceTextureGenNewVideoSurfaceTexture = null;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    videoSurfaceTextureGenNewVideoSurfaceTexture = it.next();
                    if (videoSurfaceTextureGenNewVideoSurfaceTexture.isRelease() || videoSurfaceTextureGenNewVideoSurfaceTexture.isAlive()) {
                        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "still living relese:" + videoSurfaceTextureGenNewVideoSurfaceTexture.isRelease() + "alive:" + videoSurfaceTextureGenNewVideoSurfaceTexture.isAlive());
                    } else {
                        i++;
                        if (videoSurfaceTexture == null) {
                            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "get surfacetexture new reuse texture");
                            videoSurfaceTextureGenNewVideoSurfaceTexture.pause(false, false);
                            videoSurfaceTextureGenNewVideoSurfaceTexture.getOffScreenSurface();
                            videoSurfaceTextureGenNewVideoSurfaceTexture.setFrameRenderChecker(this.mCheckDispatcher);
                            videoSurfaceTexture = videoSurfaceTextureGenNewVideoSurfaceTexture;
                        } else if (i > 3) {
                            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "reused count of supply too max,can't reuse, delete = " + videoSurfaceTextureGenNewVideoSurfaceTexture);
                            this.es.execute(new Runnable() { // from class: com.ss.texturerender.TextureRenderer.3
                                final /* synthetic */ VideoSurfaceTexture val$surfaceTexturetmp;

                                public AnonymousClass3(VideoSurfaceTexture videoSurfaceTextureGenNewVideoSurfaceTexture2) {
                                    videoSurfaceTexture = videoSurfaceTextureGenNewVideoSurfaceTexture2;
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    videoSurfaceTexture.release(false);
                                }
                            });
                            it.remove();
                            videoSurfaceTextureGenNewVideoSurfaceTexture2 = null;
                            break;
                        }
                    }
                }
                if (videoSurfaceTexture != null) {
                    videoSurfaceTexture.mReleaseOffScreenSurfaceFinish = false;
                    videoSurfaceTexture.getEventLogger().setSurfaceTextureReuse(1);
                    videoSurfaceTexture.getEventLogger().setEffectConfigSetting(this.mEffectConfigWant);
                    videoSurfaceTexture.getEventLogger().setEffectConfigUsing(this.mEffectConfig);
                    return videoSurfaceTexture;
                }
                ITexture texture = getTexture();
                if (texture == null) {
                    if (videoSurfaceTextureGenNewVideoSurfaceTexture2 != null) {
                        if (!videoSurfaceTextureGenNewVideoSurfaceTexture2.isRelease()) {
                            if (videoSurfaceTextureGenNewVideoSurfaceTexture2.isAlive()) {
                            }
                        }
                    }
                    return null;
                }
                videoSurfaceTextureGenNewVideoSurfaceTexture2 = genNewVideoSurfaceTexture(texture);
                videoSurfaceTextureGenNewVideoSurfaceTexture2.setOption(5, this.mTexType);
                videoSurfaceTextureGenNewVideoSurfaceTexture2.bindEGLEnv(this.mEGLRuntime);
                texture.decRef();
                videoSurfaceTextureGenNewVideoSurfaceTexture2.getOffScreenSurface();
                videoSurfaceTextureGenNewVideoSurfaceTexture2.setFrameRenderChecker(this.mCheckDispatcher);
                videoSurfaceTextureGenNewVideoSurfaceTexture2.mReleaseOffScreenSurfaceFinish = false;
                videoSurfaceTextureGenNewVideoSurfaceTexture2.getEventLogger().setSurfaceTextureReuse(0);
                videoSurfaceTextureGenNewVideoSurfaceTexture2.getEventLogger().setEffectConfigSetting(this.mEffectConfigWant);
                videoSurfaceTextureGenNewVideoSurfaceTexture2.getEventLogger().setEffectConfigUsing(this.mEffectConfig);
                this.mTextureList.add(videoSurfaceTextureGenNewVideoSurfaceTexture2);
                return videoSurfaceTextureGenNewVideoSurfaceTexture2;
            } finally {
            }
        }
    }

    private VideoSurfaceTexture getSurfaceTextureOld() {
        synchronized (this.mTextureList) {
            try {
                Iterator<VideoSurfaceTexture> it = this.mTextureList.iterator();
                while (true) {
                    VideoSurfaceTexture videoSurfaceTextureGenNewVideoSurfaceTexture = null;
                    while (it.hasNext()) {
                        videoSurfaceTextureGenNewVideoSurfaceTexture = it.next();
                        if (videoSurfaceTextureGenNewVideoSurfaceTexture.isRelease() || videoSurfaceTextureGenNewVideoSurfaceTexture.isAlive()) {
                            if (!this.mEffectConfig.isOpenSR() && !this.mEffectConfig.isOpenSharpen() && !this.mEffectConfig.getEffectOpen(14) && !this.mEffectConfig.getEffectOpen(16)) {
                                int i = this.mTexType;
                                if ((i & 4) == 0) {
                                    TextureRenderLog.i(i, this.LOG_TAG, "still living");
                                    return null;
                                }
                            }
                        } else {
                            if (videoSurfaceTextureGenNewVideoSurfaceTexture.canReuse(Looper.myLooper())) {
                                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "same looper reuse texture");
                                videoSurfaceTextureGenNewVideoSurfaceTexture.pause(false, false);
                                videoSurfaceTextureGenNewVideoSurfaceTexture.getOffScreenSurface();
                                videoSurfaceTextureGenNewVideoSurfaceTexture.setFrameRenderChecker(this.mCheckDispatcher);
                                videoSurfaceTextureGenNewVideoSurfaceTexture.getEventLogger().setSurfaceTextureReuse(1);
                                videoSurfaceTextureGenNewVideoSurfaceTexture.getEventLogger().setEffectConfigSetting(this.mEffectConfigWant);
                                videoSurfaceTextureGenNewVideoSurfaceTexture.getEventLogger().setEffectConfigUsing(this.mEffectConfig);
                                return videoSurfaceTextureGenNewVideoSurfaceTexture;
                            }
                            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "can't reuse, delete = " + videoSurfaceTextureGenNewVideoSurfaceTexture);
                            videoSurfaceTextureGenNewVideoSurfaceTexture.release(false);
                            it.remove();
                        }
                    }
                    ITexture texture = getTexture();
                    if (texture == null) {
                        if (videoSurfaceTextureGenNewVideoSurfaceTexture != null) {
                            if (!videoSurfaceTextureGenNewVideoSurfaceTexture.isRelease()) {
                                if (videoSurfaceTextureGenNewVideoSurfaceTexture.isAlive()) {
                                }
                            }
                        }
                        return null;
                    }
                    videoSurfaceTextureGenNewVideoSurfaceTexture = genNewVideoSurfaceTexture(texture);
                    videoSurfaceTextureGenNewVideoSurfaceTexture.setOption(5, this.mTexType);
                    videoSurfaceTextureGenNewVideoSurfaceTexture.bindEGLEnv(this.mEGLRuntime);
                    texture.decRef();
                    videoSurfaceTextureGenNewVideoSurfaceTexture.getOffScreenSurface();
                    videoSurfaceTextureGenNewVideoSurfaceTexture.setFrameRenderChecker(this.mCheckDispatcher);
                    videoSurfaceTextureGenNewVideoSurfaceTexture.getEventLogger().setSurfaceTextureReuse(0);
                    videoSurfaceTextureGenNewVideoSurfaceTexture.getEventLogger().setEffectConfigSetting(this.mEffectConfigWant);
                    videoSurfaceTextureGenNewVideoSurfaceTexture.getEventLogger().setEffectConfigUsing(this.mEffectConfig);
                    this.mTextureList.add(videoSurfaceTextureGenNewVideoSurfaceTexture);
                    return videoSurfaceTextureGenNewVideoSurfaceTexture;
                }
            } finally {
            }
        }
    }

    private void handleChangeActiveTexture(VideoSurfaceTexture videoSurfaceTexture) {
        if (videoSurfaceTexture == null) {
            return;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "resume texture =" + videoSurfaceTexture);
        if (videoSurfaceTexture.isCurrentObject()) {
            return;
        }
        videoSurfaceTexture.makeCurrent();
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "change active drawing id");
    }

    private void handleClearSurface(Message message) {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "handle clear surface");
        Message message2 = (Message) message.obj;
        if (this.mState >= 1) {
            if (this.mEGLRuntime != null) {
                this.mEGLRuntime.clearSurface((Surface) message.getData().getParcelable("surface"));
            }
            msgNotify(message2);
            return;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "state is invalid : " + this.mState);
        msgNotify(message2);
    }

    private void handleGenTexture(Message message) {
        ITexture iTextureCreateTexture = this.mTextureFactory.createTexture(36197, this.mTexType);
        if (iTextureCreateTexture == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "Create Texture failed.");
        }
        message.obj = iTextureCreateTexture;
        synchronized (message) {
            message.notify();
        }
    }

    private void handleSaveFrame(Message message) {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "handle save frame");
        Bundle data = message.getData();
        if (data == null) {
            throw new RuntimeException("update surface but missing bundle?");
        }
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) data.getSerializable(VideoSurfaceTexture.KEY_TEXTURE);
        if (videoSurfaceTexture == null) {
            throw new RuntimeException("update surface but missing texture");
        }
        Message message2 = (Message) message.obj;
        if (this.mState < 1) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "state is invalid : " + this.mState);
            msgNotify(message2);
            return;
        }
        try {
            int viewportWidth = videoSurfaceTexture.getViewportWidth();
            int viewportHeight = videoSurfaceTexture.getViewportHeight();
            if (viewportWidth == 0 || viewportHeight == 0) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "texture size is invalid = " + viewportWidth + ", height =" + viewportHeight);
            }
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "savexx frame = " + viewportWidth + ", " + viewportHeight);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(viewportWidth * viewportHeight * 4);
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            GLES20.glFinish();
            GLES20.glReadPixels(0, 0, viewportWidth, viewportHeight, 6408, 5121, byteBufferAllocateDirect);
            int iCheckGLError = TexGLUtils.checkGLError(this.mTexType, "handleSaveFrame");
            if (iCheckGLError != 0) {
                videoSurfaceTexture.notifyError(iCheckGLError, 0, "handleSaveFrame");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(viewportWidth, viewportHeight, Bitmap.Config.ARGB_8888);
            byteBufferAllocateDirect.rewind();
            bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
            Matrix matrix = new Matrix();
            matrix.postScale(1.0f, -1.0f);
            message2.obj = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, viewportWidth, viewportHeight, matrix, true);
            bitmapCreateBitmap.recycle();
        } catch (Exception e) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "save frame failed " + e.getMessage());
        }
        msgNotify(message2);
    }

    private void handleStartRenderCheck() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "handleStartRenderCheck");
        if (this.mHandler != null) {
            this.mHandler.sendEmptyMessage(37);
        }
    }

    private void handleStopRenderCheck() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "handleStopRenderCheck");
        if (this.mHandler != null) {
            this.mHandler.removeMessages(37);
        }
    }

    private boolean isSupportGL3() {
        ActivityManager activityManager;
        ConfigurationInfo deviceConfigurationInfo;
        try {
            Context context = TextureRenderManager.getManager().getContext();
            if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || (deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo()) == null) {
                return false;
            }
            z = deviceConfigurationInfo.reqGlEsVersion >= 196608;
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "gles version: " + deviceConfigurationInfo.reqGlEsVersion + ", isSupportGL3: " + z);
            return z;
        } catch (Exception e) {
            e.printStackTrace();
            return z;
        }
    }

    private final void msgNotify(Message message) {
        if (message != null) {
            synchronized (message) {
                message.arg1 = this.mState;
                message.notify();
            }
        }
    }

    public void addUpdateSurfaceCount() {
        this.mUpdateSurfaceCountLock.lock();
        this.mUpdateSurfaceCount++;
        this.mUpdateSurfaceCountLock.unlock();
    }

    public void changeState(int i, boolean z) {
        Handler handler;
        if (this.mState == i) {
            return;
        }
        if (this.mState != -1 || i == 0) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "state change from " + this.mState + " to " + i);
            this.mState = i;
            if (z) {
                synchronized (this.mHandlerObject) {
                    try {
                        if (this.mStateChangeListener != null && (handler = this.mNotifyHandler) != null) {
                            Message messageObtainMessage = handler.obtainMessage(7);
                            messageObtainMessage.arg1 = i;
                            messageObtainMessage.sendToTarget();
                        }
                    } finally {
                    }
                }
            }
        }
    }

    public boolean clearSurface(Surface surface, boolean z) {
        Message messageObtainMessage = this.mHandler.obtainMessage(13);
        Bundle bundle = new Bundle();
        bundle.putParcelable("surface", surface);
        messageObtainMessage.setData(bundle);
        if (z) {
            this.mHandler.sendMessage(messageObtainMessage);
        } else {
            Message message = new Message();
            messageObtainMessage.obj = message;
            try {
                synchronized (message) {
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "clear surface start");
                    this.mHandler.sendMessage(messageObtainMessage);
                    message.wait(1000L);
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "clear surface end : ret = " + message.arg1);
                }
                if (message.arg1 < 1) {
                    return false;
                }
            } catch (InterruptedException unused) {
                return false;
            }
        }
        return true;
    }

    public void decUpdateSurfaceCount() {
        this.mUpdateSurfaceCountLock.lock();
        this.mUpdateSurfaceCount--;
        this.mUpdateSurfaceCountLock.unlock();
    }

    public abstract void deinitEffectComponents();

    public abstract void deinitGLComponents();

    public void deleteTextures() {
        synchronized (this.mTextureList) {
            try {
                if (this.mTextureList.size() > 0) {
                    Iterator<VideoSurfaceTexture> it = this.mTextureList.iterator();
                    while (it.hasNext()) {
                        it.next().release(true);
                        it.remove();
                    }
                }
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "delete textures : " + this.mTextureList.size());
                this.mTextureFactory.release();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public VideoSurfaceTexture genNewVideoSurfaceTexture(ITexture iTexture) {
        return new VideoSurfaceTexture(iTexture, this.mHandler, this);
    }

    public VideoSurface genOffscreenSurface() {
        VideoSurfaceTexture surfaceTexture;
        if (this.mState >= 1 && (surfaceTexture = getSurfaceTexture()) != null) {
            return surfaceTexture.getOffScreenSurface();
        }
        return null;
    }

    public EffectConfig getEffectConfig() {
        return this.mEffectConfig;
    }

    public EffectTextureManager getEffectTextureManager() {
        return this.mEffectTextureManager;
    }

    public String getErrorReason() {
        return this.mErrorReason;
    }

    public VideoSurfaceTexture getExtraVideoSurfaceTexture() {
        return null;
    }

    public Object getOption(Bundle bundle) {
        return null;
    }

    public int getState() {
        return this.mState;
    }

    public ITexture getTexture() {
        try {
            Message messageObtainMessage = this.mHandler.obtainMessage(9);
            Message message = new Message();
            messageObtainMessage.obj = message;
            try {
                synchronized (message) {
                    this.mHandler.sendMessageAtFrontOfQueue(messageObtainMessage);
                    message.wait(1000L);
                }
                if (message.obj == null) {
                    if (this.mHandler.hasMessages(9)) {
                        this.mErrorReason = "The handler is busy for other operation timeout";
                    } else {
                        this.mErrorReason = "Try modify the wait timeOut";
                    }
                }
                return (ITexture) message.obj;
            } catch (Exception e) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "texture render may exit, error:" + e.toString());
                return null;
            }
        } catch (Exception unused) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "texture render already exit");
            return null;
        }
    }

    @TargetApi(29)
    public int handleAttachGLContext() {
        EGLRuntime eGLRuntime;
        HardwareBuffer2GLCopyFilter hardwareBuffer2GLCopyFilter;
        if (this.mRenderDirectly == 0) {
            return -1;
        }
        if (this.mThreadRuntime.get() != null) {
            return 0;
        }
        if (this.mRenderDirectly == 1) {
            int i = this.mTexType;
            EGLRuntime eGLRuntime2 = this.mEGLRuntime;
            eGLRuntime = new EGLRuntime(i, null, eGLRuntime2.eglContext, eGLRuntime2.eglConfig);
            if (eGLRuntime.initEGL() != 0) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "init eglRuntime failed");
                eGLRuntime.deinitEGL();
                return -1;
            }
            hardwareBuffer2GLCopyFilter = new HardwareBuffer2GLCopyFilter(this.mTexType);
            if (hardwareBuffer2GLCopyFilter.init(null) != 0) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "init glCopyFilter failed");
                hardwareBuffer2GLCopyFilter.release();
                eGLRuntime.deinitEGL();
                return -1;
            }
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "attach eglRuntime = " + eGLRuntime + " glCopyFilter = " + hardwareBuffer2GLCopyFilter);
        } else {
            eGLRuntime = null;
            hardwareBuffer2GLCopyFilter = null;
        }
        ThreadRuntime threadRuntime = new ThreadRuntime();
        threadRuntime.eglRuntime = eGLRuntime;
        threadRuntime.hardwareBuffer2GLCopyFilter = hardwareBuffer2GLCopyFilter;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "attach runtime = " + threadRuntime);
        this.mThreadRuntime.set(threadRuntime);
        return 0;
    }

    public void handleCheckFrameCallback() {
        if (!this.mCheckDispatcher.isEnabled() || !this.mCheckDispatcher.isStarted()) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "handleCheckFrameCallback invalid state");
            return;
        }
        this.mHandler.removeMessages(37);
        this.mCheckDispatcher.checkSurfaceTextureCallbackTime();
        this.mHandler.sendEmptyMessageDelayed(37, 500L);
    }

    public void handleDeinit() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "deinit");
        changeState(0, true);
        deinitEffectComponents();
        deleteTextures();
        deinitGLComponents();
        EGLRuntime eGLRuntime = this.mEGLRuntime;
        if (eGLRuntime != null) {
            eGLRuntime.deinitEGL();
        }
        this.mHandler = null;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "deinit done");
    }

    @TargetApi(29)
    public void handleDetachGLContext() {
        if (this.mRenderDirectly == 0) {
            return;
        }
        ThreadRuntime threadRuntime = this.mThreadRuntime.get();
        if (threadRuntime != null) {
            Semaphore semaphore = threadRuntime.semaphore;
            try {
                try {
                    semaphore.acquire();
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "detach eglRuntime = " + threadRuntime.eglRuntime + " glCopyFilter = " + threadRuntime.hardwareBuffer2GLCopyFilter);
                    HardwareBuffer2GLCopyFilter hardwareBuffer2GLCopyFilter = threadRuntime.hardwareBuffer2GLCopyFilter;
                    if (hardwareBuffer2GLCopyFilter != null) {
                        hardwareBuffer2GLCopyFilter.release();
                    }
                    EGLRuntime eGLRuntime = threadRuntime.eglRuntime;
                    if (eGLRuntime != null) {
                        eGLRuntime.deinitEGL();
                    }
                } catch (Exception e) {
                    TextureRenderLog.e(this.mTexType, this.LOG_TAG, "handleDetachGLContext exp = " + e);
                }
                semaphore.release();
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "detach runtime = " + threadRuntime);
            } catch (Throwable th) {
                semaphore.release();
                throw th;
            }
        }
        this.mThreadRuntime.remove();
    }

    public abstract void handleFrameAvailable(Message message);

    public abstract void handleGLThreadMessage(Message message);

    public int handleHardwareBufferAvailable(VideoSurfaceTexture videoSurfaceTexture) throws InterruptedException {
        if (this.mState < 1) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "handleHardwareBufferAvailable failed, state is invalid = " + this.mState);
            return -1;
        }
        try {
            Message messageObtainMessage = this.mHandler.obtainMessage(2);
            messageObtainMessage.obj = videoSurfaceTexture;
            messageObtainMessage.arg1 = 1;
            messageObtainMessage.arg2 = 0;
            Bundle saveFrameBundle = videoSurfaceTexture.getSaveFrameBundle();
            if (saveFrameBundle != null) {
                messageObtainMessage.setData(saveFrameBundle);
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.mHandler.post(new Runnable() { // from class: com.ss.texturerender.TextureRenderer.2
                final /* synthetic */ CountDownLatch val$latch;
                final /* synthetic */ Message val$message;

                public AnonymousClass2(Message messageObtainMessage2, CountDownLatch countDownLatch2) {
                    message = messageObtainMessage2;
                    countDownLatch = countDownLatch2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            VideoSurfaceTexture videoSurfaceTexture2 = (VideoSurfaceTexture) message.obj;
                            if (videoSurfaceTexture2 != null && videoSurfaceTexture2.getState() != 3) {
                                TextureRenderer.this.handleFrameAvailable(message);
                            }
                        } catch (Exception e) {
                            TextureRenderer textureRenderer = TextureRenderer.this;
                            TextureRenderLog.e(textureRenderer.mTexType, textureRenderer.LOG_TAG, "handleFrameAvailable exp = " + e);
                        }
                    } finally {
                        message.recycle();
                        countDownLatch.countDown();
                    }
                }
            });
            countDownLatch2.await();
            return 0;
        } catch (Exception e) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "handleHardwareBufferAvailable exp = " + e);
            return -1;
        }
    }

    @TargetApi(29)
    public int handleHardwareBufferDirectly(VideoSurfaceTexture videoSurfaceTexture, HardwareBuffer hardwareBuffer, int[] iArr) throws InterruptedException {
        if (this.mRenderDirectly == 0) {
            return -1;
        }
        if (this.mState < 1) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "handleHardwareBufferDirectly failed, state is invalid = " + this.mState);
            return -1;
        }
        ThreadRuntime threadRuntime = this.mThreadRuntime.get();
        if (threadRuntime == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "handleHardwareBufferDirectly failed, runtime is invalid");
            return -1;
        }
        Semaphore semaphore = threadRuntime.semaphore;
        try {
            semaphore.acquire();
            if (this.mRenderDirectly == 1) {
                HardwareBuffer2GLCopyFilter hardwareBuffer2GLCopyFilter = threadRuntime.hardwareBuffer2GLCopyFilter;
                hardwareBuffer2GLCopyFilter.setSurfaceTexture(videoSurfaceTexture);
                hardwareBuffer2GLCopyFilter.setOption(GLDefaultFilter.OPTION_FILTER_CALL_GLFINISH, 0);
                EffectTexture effectTextureProcess = hardwareBuffer2GLCopyFilter.process(hardwareBuffer, iArr);
                if (effectTextureProcess == null) {
                    semaphore.release();
                    return -1;
                }
                videoSurfaceTexture.updateHardwareBufferTexture(effectTextureProcess);
            }
            Message messageObtainMessage = this.mHandler.obtainMessage(2);
            messageObtainMessage.obj = videoSurfaceTexture;
            messageObtainMessage.arg1 = 1;
            messageObtainMessage.arg2 = 0;
            Bundle saveFrameBundle = videoSurfaceTexture.getSaveFrameBundle();
            if (saveFrameBundle != null) {
                messageObtainMessage.setData(saveFrameBundle);
            }
            if (threadRuntime.renderTask == null) {
                threadRuntime.renderTask = new ThreadRuntime.MyRenderTask(this);
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "create renderTask = " + threadRuntime.renderTask);
            }
            threadRuntime.renderTask.setMessage(messageObtainMessage);
            threadRuntime.renderTask.setSemaphore(semaphore);
            int i = this.mRenderDirectly;
            if (i == 1) {
                if (threadRuntime.eglRuntime.getGLMajorVersion() >= 3) {
                    long jGlFenceSync = GLES30.glFenceSync(37143, 0);
                    if (TexGLUtils.checkGLError(this.mTexType, "glFenceSync") != 0) {
                        GLES20.glFinish();
                    } else {
                        threadRuntime.renderTask.setSyncObject(jGlFenceSync);
                        GLES20.glFlush();
                    }
                } else {
                    GLES20.glFinish();
                }
            } else {
                if (i != 2) {
                    TextureRenderLog.e(this.mTexType, this.LOG_TAG, "handleHardwareBufferDirectly = " + this.mRenderDirectly + " failed");
                    semaphore.release();
                    return -1;
                }
                threadRuntime.renderTask.setHardwareBuffer(hardwareBuffer, iArr);
            }
            this.mHandler.post(threadRuntime.renderTask);
            return 0;
        } catch (Exception e) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "handleHardwareBufferDirectly exp = " + e);
            semaphore.release();
            return -1;
        }
    }

    public void handleInit(Object obj) {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init start");
        EGLRuntime eGLRuntime = this.mEGLRuntime;
        if (eGLRuntime != null) {
            eGLRuntime.initEGL();
        }
        if (this.mState == -1) {
            return;
        }
        initGLComponents();
        if (this.mState == -1) {
            return;
        }
        changeState(1, true);
        synchronized (obj) {
            obj.notify();
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init done");
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 6) {
            OnEglErrorListener onEglErrorListener = this.mErrorListener;
            if (onEglErrorListener == null) {
                return true;
            }
            onEglErrorListener.onError(message.arg1, message.obj.toString());
            return true;
        }
        if (i != 7) {
            if (i != 8) {
                return true;
            }
            int i2 = message.arg1;
            VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) message.obj;
            if (videoSurfaceTexture == null) {
                return true;
            }
            videoSurfaceTexture.notifyRenderFrame(i2);
            return true;
        }
        OnStateChangeListener onStateChangeListener = this.mStateChangeListener;
        if (onStateChangeListener == null) {
            return true;
        }
        onStateChangeListener.onStateChanged(message.arg1);
        if (message.arg1 != 0) {
            return true;
        }
        this.mNotifyHandler.removeCallbacksAndMessages(null);
        this.mNotifyHandler = null;
        return true;
    }

    public abstract void handleSetSurface(Message message);

    public void handleTextureRenderMsg(Message message) {
        int i = message.what;
        if (i == 1) {
            handleInit(message.obj);
            return;
        }
        if (i == 2) {
            handleFrameAvailable(message);
            return;
        }
        if (i == 3) {
            handleDeinit();
            return;
        }
        if (i == 4) {
            handleSetSurface(message);
            return;
        }
        if (i == 13) {
            handleClearSurface(message);
            return;
        }
        if (i == 14) {
            handleSaveFrame(message);
            return;
        }
        switch (i) {
            case 9:
                handleGenTexture((Message) message.obj);
                break;
            case 10:
                handleChangeActiveTexture((VideoSurfaceTexture) message.obj);
                break;
            case 11:
                checkExpired();
                break;
            default:
                switch (i) {
                    case 37:
                        handleCheckFrameCallback();
                        break;
                    case 38:
                        handleStartRenderCheck();
                        break;
                    case 39:
                        handleStopRenderCheck();
                        break;
                    default:
                        handleGLThreadMessage(message);
                        break;
                }
        }
    }

    public void init(int i) {
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null && manager.getEnableSetTRThreadPriority() && this.mTexType == 0) {
            EffectConfig effectConfig = this.mEffectConfigWant;
            if (effectConfig == null || !effectConfig.getEffectOpen(8)) {
                this.mHandlerThread = new HandlerThread("TRThread_" + i, manager.getTrThreadPriority());
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "enable set tr thread priority:" + manager.getTrThreadPriority());
            } else {
                this.mHandlerThread = new HandlerThread("TRThread_" + i);
            }
        } else {
            this.mHandlerThread = new HandlerThread("TRThread_" + i);
        }
        this.mHandlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.ss.texturerender.TextureRenderer.1
            public AnonymousClass1(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                TextureRenderer.this.handleTextureRenderMsg(message);
            }
        };
        this.mRenderDirectly = this.mEffectConfigWant.isOpenRenderDirectly();
        this.mCheckDispatcher = new RenderCheckDispatcher(this.mHandler, this.mTexType);
        Message messageObtainMessage = this.mHandler.obtainMessage(1);
        Object obj = this.mSetupFence;
        messageObtainMessage.obj = obj;
        synchronized (obj) {
            messageObtainMessage.sendToTarget();
            try {
                this.mSetupFence.wait(1000L);
            } catch (InterruptedException unused) {
                throw new RuntimeException("EGL initial timeout");
            }
        }
        this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(11), 120000L);
    }

    public abstract void initGLComponents();

    public void notifyEGLError(int i, String str) {
        synchronized (this.mHandlerObject) {
            try {
                this.mErrorReason = str + ", reason = " + GLUtils.getEGLErrorString(EGL14.eglGetError());
                changeState(-1, false);
                if (this.mErrorListener != null) {
                    Message messageObtainMessage = this.mNotifyHandler.obtainMessage(6);
                    messageObtainMessage.arg1 = i;
                    messageObtainMessage.obj = "EGL fail = " + str + ", reason = " + GLUtils.getEGLErrorString(EGL14.eglGetError());
                    messageObtainMessage.sendToTarget();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void onInternalStateChanged(int i);

    public void onTextureReleased(VideoSurfaceTexture videoSurfaceTexture) {
    }

    public void release() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "call release");
        synchronized (this) {
            if (this.mState != 0 && this.mHandler != null) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "send deinit");
                this.mHandler.sendEmptyMessage(3);
                try {
                    this.mHandlerThread.quitSafely();
                } catch (Exception unused) {
                }
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "call release end");
                return;
            }
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release return");
        }
    }

    public void sendMessage(int i, Bundle bundle) {
        if (this.mHandler != null) {
            try {
                Message messageObtainMessage = this.mHandler.obtainMessage(i);
                messageObtainMessage.setData(bundle);
                this.mHandler.sendMessage(messageObtainMessage);
            } catch (Exception unused) {
            }
        }
    }

    public void setOnErrorListener(OnEglErrorListener onEglErrorListener) {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "setOnErrorListener =  " + onEglErrorListener);
        this.mErrorListener = onEglErrorListener;
    }

    public void setOnStateChangedListener(OnStateChangeListener onStateChangeListener) {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "setOnStateChangedListener =  " + onStateChangeListener);
        this.mStateChangeListener = onStateChangeListener;
    }

    public void setVQSCoreInitResult(boolean z) {
        EffectConfig effectConfig;
        if (!z || (effectConfig = this.mEffectConfig) == null) {
            return;
        }
        effectConfig.setEffectOpen(16, 1);
    }

    public int texType() {
        return this.mTexType;
    }

    public String toString() {
        return this.LOG_TAG;
    }

    public abstract void updateDisplaySize(int i, int i2);

    @TargetApi(29)
    public static class ThreadRuntime {
        EGLRuntime eglRuntime;
        HardwareBuffer2GLCopyFilter hardwareBuffer2GLCopyFilter;
        MyRenderTask renderTask;
        final Semaphore semaphore;

        public static class MyRenderTask implements Runnable {
            final String TAG = TextureRenderLog.getLogTag(this);
            HardwareBuffer hardwareBuffer;
            int[] hardwareBufferRect;
            Message message;
            Semaphore semaphore;
            long syncObject;
            final int texType;
            WeakReference<TextureRenderer> textureRenderRef;

            public MyRenderTask(TextureRenderer textureRenderer) {
                this.texType = textureRenderer.mTexType;
                this.textureRenderRef = new WeakReference<>(textureRenderer);
            }

            /* JADX WARN: Removed duplicated region for block: B:100:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:107:0x0068 A[Catch: all -> 0x0063, Exception -> 0x0066, TRY_ENTER, TryCatch #1 {Exception -> 0x0066, blocks: (B:82:0x0003, B:84:0x000d, B:86:0x0015, B:89:0x001e, B:91:0x0024, B:107:0x0068, B:109:0x006c, B:119:0x008a), top: B:156:0x0003, outer: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:131:0x00ac  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 276
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.TextureRenderer.ThreadRuntime.MyRenderTask.run():void");
            }

            public void setHardwareBuffer(HardwareBuffer hardwareBuffer, int[] iArr) {
                this.hardwareBuffer = hardwareBuffer;
                this.hardwareBufferRect = iArr;
            }

            public void setMessage(Message message) {
                this.message = message;
            }

            public void setSemaphore(Semaphore semaphore) {
                this.semaphore = semaphore;
            }

            public void setSyncObject(long j) {
                this.syncObject = j;
            }

            public String toString() {
                return this.TAG;
            }
        }

        private ThreadRuntime() {
            this.semaphore = new Semaphore(1, true);
        }

        public /* synthetic */ ThreadRuntime(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public TextureRenderer(EffectConfig effectConfig, int i) {
        this(effectConfig, i, null, null, false);
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "version :3.218.100-tob config:" + effectConfig + " type:" + i);
    }
}
