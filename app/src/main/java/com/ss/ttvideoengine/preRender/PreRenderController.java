package com.ss.ttvideoengine.preRender;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.source.Source;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* loaded from: classes7.dex */
public class PreRenderController implements PreRenderTriggerListener, VideoEngineCallback {
    private static final int STATE_CHECK = 1;
    private static final int STATE_ERROR = 4;
    private static final int STATE_FINISH = 3;
    private static final int STATE_PRERENDER = 2;
    private static final int STATE_STOP = 0;
    private static final String TAG = "PreRender_Controller";
    private final PreRenderAlgorithm mAlgorithm;
    private final EngineFactory mEngineFactory;
    private PreRenderListener mListener;
    private TTVideoEngine mPreRenderEngine;
    private Source mPreRenderSource;
    private int mState;
    private final String mTraceId;

    public PreRenderController(@NonNull EngineFactory engineFactory) {
        this(engineFactory, new PreRenderAlgorithmDefault());
    }

    private void callbackError(final int i, final Error error) {
        TTVideoEngineLog.d(TAG, this.mTraceId + " prerender error errorType:" + i + "， error:" + error);
        this.mAlgorithm.stop();
        this.mState = 4;
        runOnMainThread(new Runnable() { // from class: com.ss.ttvideoengine.preRender.oOOooşoOOooವş
            @Override // java.lang.Runnable
            public final void run() {
                PreRenderController.m13217oOooOoOooO(this.f14977oOOoooOOoo, i, error);
            }
        });
    }

    private void callbackPreRenderStart() {
        runOnMainThread(new Runnable() { // from class: com.ss.ttvideoengine.preRender.oOoooĚoOoooюĚ
            @Override // java.lang.Runnable
            public final void run() {
                PreRenderController.m13218oOooooOooo(this.f14981oOOoooOOoo);
            }
        });
    }

    private void callbackSuccess(final TTVideoEngine tTVideoEngine) {
        TTVideoEngineLog.d(TAG, this.mTraceId + " prerender success engine:" + tTVideoEngine);
        this.mAlgorithm.stop();
        this.mState = 3;
        runOnMainThread(new Runnable() { // from class: com.ss.ttvideoengine.preRender.oOoOŞoOoO๓Ş
            @Override // java.lang.Runnable
            public final void run() {
                PreRenderController.m13216oOoOoOoO(this.f14979oOOoooOOoo, tTVideoEngine);
            }
        });
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ void m13216oOoOoOoO(PreRenderController preRenderController, TTVideoEngine tTVideoEngine) {
        PreRenderListener preRenderListener = preRenderController.mListener;
        if (preRenderListener != null) {
            preRenderListener.onPreRenderSuccess(tTVideoEngine, preRenderController.mPreRenderSource);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m13217oOooOoOooO(PreRenderController preRenderController, int i, Error error) {
        PreRenderListener preRenderListener = preRenderController.mListener;
        if (preRenderListener != null) {
            preRenderListener.onPreRenderError(preRenderController.mPreRenderEngine, preRenderController.mPreRenderSource, i, error);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ void m13218oOooooOooo(PreRenderController preRenderController) {
        PreRenderListener preRenderListener = preRenderController.mListener;
        if (preRenderListener != null) {
            preRenderListener.onPreRenderStart(preRenderController.mPreRenderEngine, preRenderController.mPreRenderSource);
        }
    }

    private void runOnMainThread(Runnable runnable) {
        Looper mainLooper = Looper.getMainLooper();
        if (Looper.myLooper() == mainLooper) {
            runnable.run();
        } else {
            new Handler(mainLooper).post(runnable);
        }
    }

    private void startPreRender() {
        TTVideoEngineLog.d(TAG, this.mTraceId + " startPreRender");
        TTVideoEngine tTVideoEngine = this.mPreRenderEngine;
        if (tTVideoEngine != null && tTVideoEngine.isPrepared()) {
            callbackSuccess(this.mPreRenderEngine);
            return;
        }
        if (this.mPreRenderEngine == null) {
            this.mPreRenderEngine = this.mEngineFactory.createEngine(this.mPreRenderSource);
        }
        TTVideoEngine tTVideoEngine2 = this.mPreRenderEngine;
        if (tTVideoEngine2 == null) {
            callbackError(2, null);
            return;
        }
        tTVideoEngine2.setAutoRangeRead(2, this.mAlgorithm.getAutoRange());
        this.mPreRenderEngine.addVideoEngineCallback(this);
        this.mPreRenderEngine.prepare();
        callbackPreRenderStart();
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public void onError(Error error) {
        TTVideoEngine tTVideoEngine = this.mPreRenderEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.removeVideoEngineCallback(this);
        }
        callbackError(3, error);
    }

    @Override // com.ss.ttvideoengine.preRender.PreRenderTriggerListener
    public synchronized void onPausePreRender() {
        TTVideoEngine tTVideoEngine = this.mPreRenderEngine;
        if (tTVideoEngine != null && !tTVideoEngine.isPrepared()) {
            TTVideoEngineLog.d(TAG, this.mTraceId + " pausePreRender");
            PreRenderListener preRenderListener = this.mListener;
            if (preRenderListener == null) {
                return;
            }
            if (preRenderListener.onPreRenderPause(this.mPreRenderEngine, this.mPreRenderSource)) {
                this.mState = 1;
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public void onPrepared(TTVideoEngine tTVideoEngine) {
        tTVideoEngine.removeVideoEngineCallback(this);
        callbackSuccess(tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.preRender.PreRenderTriggerListener
    public synchronized void onTriggerPreRender() {
        if (this.mState != 1) {
            return;
        }
        this.mState = 2;
        startPreRender();
    }

    public void setListener(PreRenderListener preRenderListener) {
        this.mListener = preRenderListener;
    }

    public void setSource(Source source) {
        this.mPreRenderSource = source;
    }

    public synchronized boolean start() {
        TTVideoEngineLog.d(TAG, this.mTraceId + " start");
        int i = this.mState;
        if (i != 1 && i != 2) {
            Source source = this.mPreRenderSource;
            if (source == null) {
                callbackError(1, null);
                return false;
            }
            this.mState = 1;
            this.mAlgorithm.shouldStartPreRender(source, this);
            return true;
        }
        callbackError(0, null);
        return false;
    }

    public synchronized void stop() {
        try {
            TTVideoEngineLog.d(TAG, this.mTraceId + " stop");
            this.mState = 0;
            this.mPreRenderSource = null;
            TTVideoEngine tTVideoEngine = this.mPreRenderEngine;
            if (tTVideoEngine != null) {
                tTVideoEngine.removeVideoEngineCallback(this);
            }
            this.mPreRenderEngine = null;
            this.mAlgorithm.stop();
        } catch (Throwable th) {
            throw th;
        }
    }

    public PreRenderController(@NonNull EngineFactory engineFactory, @NonNull PreRenderAlgorithm preRenderAlgorithm) {
        this.mTraceId = "@" + hashCode();
        this.mState = 0;
        this.mEngineFactory = engineFactory;
        this.mAlgorithm = preRenderAlgorithm;
    }
}
