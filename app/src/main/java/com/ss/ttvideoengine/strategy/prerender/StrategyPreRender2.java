package com.ss.ttvideoengine.strategy.prerender;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.strategy.Constants;
import com.ss.ttvideoengine.strategy.StrategyManager;
import com.ss.ttvideoengine.strategy.StrategyManager2;
import com.ss.ttvideoengine.strategy.StrategySettings;
import com.ss.ttvideoengine.strategy.preload.PreloadVideoItem;
import com.ss.ttvideoengine.strategy.prerender.PreRenderSurfaceHolder;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@SuppressLint({"DefaultLocale"})
/* loaded from: classes7.dex */
public class StrategyPreRender2 implements BufferCheckUtil2.BufferCheckListener {
    private static final String COUNT = "count";
    private static final String START_BUFFER_LIMIT = "start_buffer_limit";
    private static final String STOP_BUFFER_LIMIT = "stop_buffer_limit";
    private static final String TAG = "Strategy PreRender2";
    private static final ConcurrentHashMap<String, WeakReference<PreRenderSurfaceHolder>> sSurfaceHolders = new ConcurrentHashMap<>();
    private TTVideoEngine mCacheReadyEngine;
    private boolean mEnable;
    private boolean mEnableReleasePreRenderEngineInstanceByLRU;
    private final PreRenderEngineFactory mFactory;
    private final int mScene;
    private int mStartBufferLimitInS = 14;
    private final ConcurrentHashMap<String, TTVideoEngine> mPreRenderEngines = new ConcurrentHashMap<>();
    private final List<String> mWaitPreloads = new ArrayList();
    private final List<String> mWaitSurfaceHolders = new ArrayList();

    @Deprecated
    private boolean mControlEngineRelease = true;
    private boolean mEnableStartPreRenderWithPreloadedCheck = true;

    @Deprecated
    private boolean mEnableOptPreRenderOnSourceUpdate = false;
    private boolean mEnablePreRenderSurfaceHolder = false;

    /* renamed from: com.ss.ttvideoengine.strategy.prerender.StrategyPreRender2$1, reason: invalid class name */
    public class AnonymousClass1 implements PreRenderSurfaceHolder.SurfaceListener {
        final /* synthetic */ TTVideoEngine val$engine;

        public AnonymousClass1(TTVideoEngine tTVideoEngine) {
            this.val$engine = tTVideoEngine;
        }

        @Override // com.ss.ttvideoengine.strategy.prerender.PreRenderSurfaceHolder.SurfaceListener
        public void onSurfaceAvailable(Surface surface, int i, int i2) {
            Handler handler = StrategyManager2.instance().handler();
            final TTVideoEngine tTVideoEngine = this.val$engine;
            handler.post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.prerender.oOooOęoOooOၑę
                @Override // java.lang.Runnable
                public final void run() {
                    StrategyPreRender2.this.tryPreRender(tTVideoEngine, Constants.REASON_SURFACE_READY);
                }
            });
        }
    }

    public StrategyPreRender2(int i, PreRenderEngineFactory preRenderEngineFactory) {
        this.mScene = i;
        this.mFactory = preRenderEngineFactory;
        updateConfig();
    }

    @NonNull
    private TTVideoEngine createEngine(Context context, PreloadVideoItem preloadVideoItem, String str) {
        TTVideoEngine tTVideoEngineCreatePreRenderEngine = this.mFactory.createPreRenderEngine(preloadVideoItem.source);
        if (tTVideoEngineCreatePreRenderEngine != null) {
            TTVideoEngineLog.d(TAG, String.format("createEngine outside %s %s", preloadVideoItem, tTVideoEngineCreatePreRenderEngine));
        } else {
            tTVideoEngineCreatePreRenderEngine = new TTVideoEngine(context, 0);
            TTVideoEngineLog.w(TAG, String.format("createEngine inner(deprecated) %s %s", preloadVideoItem, tTVideoEngineCreatePreRenderEngine));
            tTVideoEngineCreatePreRenderEngine.setStrategySource(preloadVideoItem.source);
            this.mFactory.onPreRenderEngineCreated(tTVideoEngineCreatePreRenderEngine, preloadVideoItem.source);
        }
        tTVideoEngineCreatePreRenderEngine.setIntOption(100, 0);
        tTVideoEngineCreatePreRenderEngine.setAutoRangeRead(2, 512000);
        tTVideoEngineCreatePreRenderEngine.getLogger().addFeature(IVideoEventLogger.FEATURE_KEY_PRERENDER_START_REASON, str);
        return tTVideoEngineCreatePreRenderEngine;
    }

    @Nullable
    private List<PreloadVideoItem> createItems(int i) {
        List<StrategySource> source = StrategyManager.instance().getSource();
        if (i < 0 || i >= source.size() - 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = i + 1;
        StrategySource strategySource = source.get(i2);
        if (strategySource != null) {
            arrayList.add(new PreloadVideoItem(i2, strategySource));
        }
        return arrayList;
    }

    private void releaseEngines(TTVideoEngine tTVideoEngine, String str) {
        if (this.mPreRenderEngines.isEmpty()) {
            return;
        }
        TTVideoEngine tTVideoEngine2 = null;
        for (TTVideoEngine tTVideoEngine3 : this.mPreRenderEngines.values()) {
            if (tTVideoEngine3 != null) {
                if (tTVideoEngine3 == tTVideoEngine) {
                    tTVideoEngine2 = tTVideoEngine3;
                } else {
                    TTVideoEngineLog.d(TAG, String.format("release %s %s %s", tTVideoEngine3.getVideoID(), tTVideoEngine3, str));
                    tTVideoEngine3.getLogger().addFeature(IVideoEventLogger.FEATURE_KEY_PRERENDER_STOP_REASON, str);
                    tTVideoEngine3.release();
                }
            }
        }
        this.mPreRenderEngines.clear();
        if (tTVideoEngine2 != null) {
            this.mPreRenderEngines.put(tTVideoEngine2.getVideoID(), tTVideoEngine2);
        }
    }

    private void startPreRender(Context context, final PreloadVideoItem preloadVideoItem, PreRenderSurfaceHolder preRenderSurfaceHolder, String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final TTVideoEngine tTVideoEngineCreateEngine = createEngine(context, preloadVideoItem, str);
        TTVideoEngineLog.d(TAG, String.format("startPreRender %s %s. trigger reason:%s", preloadVideoItem, tTVideoEngineCreateEngine, str));
        tTVideoEngineCreateEngine.addVideoEngineCallback(new VideoEngineCallback() { // from class: com.ss.ttvideoengine.strategy.prerender.StrategyPreRender2.2
            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public void onError(Error error) {
                tTVideoEngineCreateEngine.removeVideoEngineCallback(this);
                TTVideoEngineLog.d(StrategyPreRender2.TAG, String.format("onPlayerError %s %s. %s", preloadVideoItem, tTVideoEngineCreateEngine, error.toString()));
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                if (tTVideoEngineCreateEngine.isReleased()) {
                    tTVideoEngineCreateEngine.removeVideoEngineCallback(this);
                    TTVideoEngineLog.d(StrategyPreRender2.TAG, String.format("onPlayerReleased %s %s.", preloadVideoItem, tTVideoEngineCreateEngine));
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public void onPrepared(TTVideoEngine tTVideoEngine) {
                TTVideoEngineLog.d(StrategyPreRender2.TAG, String.format("onPlayerPrepared %s %s. time:%s", preloadVideoItem, tTVideoEngine, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                TTVideoEngineLog.d(StrategyPreRender2.TAG, String.format("onReadyForDisplay %s %s. time:%s", preloadVideoItem, tTVideoEngineCreateEngine, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public void onRenderStart(TTVideoEngine tTVideoEngine) {
                tTVideoEngineCreateEngine.removeVideoEngineCallback(this);
                TTVideoEngineLog.d(StrategyPreRender2.TAG, String.format("onPlayerRenderStart %s %s.", preloadVideoItem, tTVideoEngineCreateEngine));
            }
        });
        if (preRenderSurfaceHolder != null) {
            tTVideoEngineCreateEngine.setSurface(preRenderSurfaceHolder.getSurface());
            preRenderSurfaceHolder.bindVideoEngine(preloadVideoItem.source, tTVideoEngineCreateEngine);
        }
        tTVideoEngineCreateEngine.prepare();
        this.mPreRenderEngines.put(preloadVideoItem.source.vid(), tTVideoEngineCreateEngine);
    }

    private void stopPreRender(TTVideoEngine tTVideoEngine, String str) {
        if (this.mCacheReadyEngine == null && this.mWaitPreloads.isEmpty() && this.mWaitSurfaceHolders.isEmpty() && this.mPreRenderEngines.isEmpty()) {
            return;
        }
        TTVideoEngineLog.d(TAG, "stopPreRender trigger reason:" + str);
        this.mCacheReadyEngine = null;
        this.mWaitPreloads.clear();
        this.mWaitSurfaceHolders.clear();
        releaseEngines(tTVideoEngine, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryPreRender(TTVideoEngine tTVideoEngine, String str) {
        if (this.mEnable) {
            if (tTVideoEngine == null || tTVideoEngine != StrategyManager.instance().getPlayEngine()) {
                TTVideoEngineLog.d(TAG, "tryPreRender returned. engine changed!");
                return;
            }
            Context context = tTVideoEngine.getContext();
            Context applicationContext = context == null ? null : context.getApplicationContext();
            if (applicationContext == null) {
                TTVideoEngineLog.d(TAG, "tryPreRender returned. context is null");
                return;
            }
            if (this.mCacheReadyEngine == null) {
                TTVideoEngineLog.d(TAG, "tryPreRender returned. player cache is not ready!");
                return;
            }
            int playIndex = StrategyManager.instance().getPlayIndex();
            List<PreloadVideoItem> listCreateItems = createItems(playIndex);
            if (listCreateItems == null || listCreateItems.isEmpty()) {
                TTVideoEngineLog.d(TAG, "tryPreRender returned. playlist end");
                return;
            }
            for (PreloadVideoItem preloadVideoItem : listCreateItems) {
                TTVideoEngineLog.d(TAG, String.format("tryPreRender %s current play index %s %s", preloadVideoItem, Integer.valueOf(playIndex), str));
                String strVid = preloadVideoItem.source.vid();
                TTVideoEngine tTVideoEngine2 = this.mPreRenderEngines.get(strVid);
                if (tTVideoEngine2 == null || tTVideoEngine2.isReleased()) {
                    if (this.mEnableReleasePreRenderEngineInstanceByLRU) {
                        releaseEngines(tTVideoEngine, str);
                    }
                    if (!this.mEnableStartPreRenderWithPreloadedCheck || StrategyManager2.instance().isPreloaded(strVid)) {
                        this.mWaitPreloads.remove(strVid);
                        if (this.mEnablePreRenderSurfaceHolder) {
                            WeakReference<PreRenderSurfaceHolder> weakReference = sSurfaceHolders.get(strVid);
                            PreRenderSurfaceHolder preRenderSurfaceHolder = weakReference == null ? null : weakReference.get();
                            if (preRenderSurfaceHolder == null) {
                                TTVideoEngineLog.d(TAG, "tryPreRender " + preloadVideoItem + " returned. prerender surface holder is null!");
                                this.mWaitSurfaceHolders.add(strVid);
                            } else {
                                this.mWaitSurfaceHolders.remove(strVid);
                                if (preRenderSurfaceHolder.getSurface() == null) {
                                    TTVideoEngineLog.d(TAG, "tryPreRender " + preloadVideoItem + " returned. prerender surface is null!");
                                    preRenderSurfaceHolder.setSurfaceListener(new AnonymousClass1(tTVideoEngine));
                                } else {
                                    startPreRender(applicationContext, preloadVideoItem, preRenderSurfaceHolder, str);
                                }
                            }
                        } else {
                            startPreRender(applicationContext, preloadVideoItem, null, str);
                        }
                    } else {
                        TTVideoEngineLog.d(TAG, "tryPreRender " + preloadVideoItem + " returned. preload not ready");
                        this.mWaitPreloads.add(strVid);
                    }
                } else {
                    TTVideoEngineLog.d(TAG, String.format("tryPreRender %s returned. already exist %s", preloadVideoItem, tTVideoEngine2));
                }
            }
        }
    }

    public void controlEngineRelease(boolean z) {
        StrategyManager2.checkThread();
        this.mControlEngineRelease = z;
    }

    public void enableOptPreRenderOnSourceUpdate(boolean z) {
        StrategyManager2.checkThread();
        this.mEnableOptPreRenderOnSourceUpdate = z;
    }

    public void enablePreRenderSurfaceHolder(boolean z) {
        StrategyManager2.checkThread();
        this.mEnablePreRenderSurfaceHolder = z;
    }

    public void enableReleasePreRenderEngineInstanceByLRU(boolean z) {
        StrategyManager2.checkThread();
        this.mEnableReleasePreRenderEngineInstanceByLRU = z;
    }

    public void enableStartPreRenderWithPreloadedCheck(boolean z) {
        StrategyManager2.checkThread();
        this.mEnableStartPreRenderWithPreloadedCheck = z;
    }

    public void enginePlay(TTVideoEngine tTVideoEngine) {
        StrategyManager2.checkThread();
        if (this.mEnableReleasePreRenderEngineInstanceByLRU) {
            return;
        }
        TTVideoEngineLog.d(TAG, String.format("enginePlay %d %s %s", Integer.valueOf(StrategyManager.instance().getPlayIndex()), tTVideoEngine.getVideoID(), tTVideoEngine));
        stopPreRender(StrategyManager.instance().getPlayEngine(), Constants.REASON_PLAYER_PLAY);
    }

    public void engineRenderStart(TTVideoEngine tTVideoEngine) {
        StrategyManager2.checkThread();
        if (tTVideoEngine == StrategyManager.instance().getPlayEngine() && this.mCacheReadyEngine != tTVideoEngine) {
            this.mCacheReadyEngine = tTVideoEngine;
            tryPreRender(tTVideoEngine, Constants.REASON_PLAYER_RENDER_START);
        }
    }

    @Nullable
    @AnyThread
    public TTVideoEngine getPreRenderEngine(String str) {
        TTVideoEngine tTVideoEngine = this.mPreRenderEngines.get(str);
        if (tTVideoEngine == null || tTVideoEngine.isReleased()) {
            TTVideoEngineLog.d(TAG, String.format("getPreRenderEngine %s null", str));
            return null;
        }
        if (tTVideoEngine.isPrepared()) {
            TTVideoEngineLog.d(TAG, String.format("getPreRenderEngine %s %s", str, tTVideoEngine));
            if (!this.mControlEngineRelease) {
                this.mPreRenderEngines.remove(str);
            }
            return tTVideoEngine;
        }
        TTVideoEngineLog.d(TAG, String.format("getPreRenderEngine %s not prepared yet!", str));
        if (!this.mEnableReleasePreRenderEngineInstanceByLRU) {
            tTVideoEngine.releaseAsync();
            this.mPreRenderEngines.remove(str);
        }
        return null;
    }

    public void mdlCacheClean() {
    }

    @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2.BufferCheckListener
    public void onDiskCacheEnd(TTVideoEngine tTVideoEngine) {
        StrategyManager2.checkThread();
        if (tTVideoEngine == StrategyManager.instance().getPlayEngine() && this.mCacheReadyEngine != tTVideoEngine) {
            TTVideoEngineLog.d(TAG, String.format("onDiskCacheEnd %s %s %s", Integer.valueOf(StrategyManager.instance().getPlayIndex()), tTVideoEngine.getVideoID(), tTVideoEngine));
            this.mCacheReadyEngine = tTVideoEngine;
            tryPreRender(tTVideoEngine, Constants.REASON_DISK_CACHE_END);
        }
    }

    @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2.BufferCheckListener
    public void onPlayerCacheEnd(TTVideoEngine tTVideoEngine) {
        StrategyManager2.checkThread();
        if (tTVideoEngine == StrategyManager.instance().getPlayEngine() && this.mCacheReadyEngine != tTVideoEngine) {
            TTVideoEngineLog.d(TAG, String.format("onPlayerCacheEnd %s %s %s", Integer.valueOf(StrategyManager.instance().getPlayIndex()), tTVideoEngine.getVideoID(), tTVideoEngine));
            this.mCacheReadyEngine = tTVideoEngine;
            tryPreRender(tTVideoEngine, Constants.REASON_PLAYER_CACHE_END);
        }
    }

    @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2.BufferCheckListener
    public void onPlayerCacheSizeUpdate(TTVideoEngine tTVideoEngine, long j) {
        StrategyManager2.checkThread();
        if (tTVideoEngine == null || tTVideoEngine != StrategyManager.instance().getPlayEngine() || this.mCacheReadyEngine == tTVideoEngine || j <= this.mStartBufferLimitInS * 1000) {
            return;
        }
        TTVideoEngineLog.d(TAG, String.format("onPlayerCacheSizeUpdate %s %s %s %d", Integer.valueOf(StrategyManager.instance().getPlayIndex()), tTVideoEngine.getVideoID(), tTVideoEngine, Long.valueOf(j)));
        this.mCacheReadyEngine = tTVideoEngine;
        tryPreRender(tTVideoEngine, Constants.REASON_PLAYER_CACHE_SAFE);
    }

    public void onPreloadItemSuccess(PreloadVideoItem preloadVideoItem) {
        StrategyManager2.checkThread();
        if (this.mEnableStartPreRenderWithPreloadedCheck && this.mWaitPreloads.contains(preloadVideoItem.source.vid())) {
            TTVideoEngineLog.d(TAG, "onPreloadSuccess " + preloadVideoItem);
            tryPreRender(StrategyManager.instance().getPlayEngine(), Constants.REASON_PRELOAD_SUCCESS);
        }
    }

    public void playlistUpdated(boolean z) {
        StrategyManager2.checkThread();
        if (!this.mEnableReleasePreRenderEngineInstanceByLRU && (!this.mEnableOptPreRenderOnSourceUpdate || !z)) {
            stopPreRender(StrategyManager.instance().getPlayEngine(), Constants.REASON_PLAYLIST_UPDATED);
        }
        tryPreRender(StrategyManager.instance().getPlayEngine(), Constants.REASON_PLAYLIST_UPDATED);
    }

    @Nullable
    @AnyThread
    public TTVideoEngine removePreRenderEngine(String str) {
        TTVideoEngine tTVideoEngineRemove = this.mPreRenderEngines.remove(str);
        if (tTVideoEngineRemove == null || tTVideoEngineRemove.isReleased()) {
            TTVideoEngineLog.d(TAG, String.format("removePreRenderEngine %s null", str));
            return null;
        }
        if (tTVideoEngineRemove.isPrepared()) {
            TTVideoEngineLog.d(TAG, String.format("removePreRenderEngine %s %s ready", str, tTVideoEngineRemove));
            return tTVideoEngineRemove;
        }
        TTVideoEngineLog.d(TAG, String.format("removePreRenderEngine %s %s preparing", str, tTVideoEngineRemove));
        tTVideoEngineRemove.releaseAsync();
        return null;
    }

    public void setPreRenderSurfaceHolder(String str, PreRenderSurfaceHolder preRenderSurfaceHolder) {
        StrategyManager2.checkThread();
        if (this.mEnablePreRenderSurfaceHolder) {
            sSurfaceHolders.put(str, new WeakReference<>(preRenderSurfaceHolder));
            if (this.mWaitSurfaceHolders.contains(str)) {
                TTVideoEngineLog.d(TAG, "setPreRenderSurfaceHolder " + str);
                tryPreRender(StrategyManager.instance().getPlayEngine(), Constants.REASON_PRERENDER_SURFACE_HOLDER_READY);
            }
        }
    }

    public void start() {
        StrategyManager2.checkThread();
        if (this.mEnable) {
            return;
        }
        this.mEnable = true;
        TTVideoEngineLog.d(TAG, "start");
        tryPreRender(StrategyManager.instance().getPlayEngine(), Constants.REASON_STRATEGY_START);
    }

    public void stop() {
        StrategyManager2.checkThread();
        if (this.mEnable) {
            TTVideoEngineLog.d(TAG, "stop");
            this.mEnable = false;
            stopPreRender(null, Constants.REASON_STRATEGY_STOP);
        }
    }

    public void updateConfig() {
        StrategyManager2.checkThread();
        JSONObject preRender = StrategySettings.getInstance().getPreRender(this.mScene);
        TTVideoEngineLog.d(TAG, "updateConfig " + preRender);
        if (preRender == null) {
            return;
        }
        this.mStartBufferLimitInS = preRender.optInt(START_BUFFER_LIMIT, 14);
    }
}
