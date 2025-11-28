package com.ss.ttvideoengine.strategy.preload;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.strategy.Constants;
import com.ss.ttvideoengine.strategy.StrategyManager;
import com.ss.ttvideoengine.strategy.StrategyManager2;
import com.ss.ttvideoengine.strategy.StrategySettings;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SuppressLint({"DefaultLocale"})
/* loaded from: classes7.dex */
public class StrategyPreload2 implements BufferCheckUtil2.BufferCheckListener {
    private static final String TAG = "Strategy Preload2";
    private boolean mEnable;
    private final PreloadListener2 mListener;
    private PreloadSync2 mPreloadSync;
    private PreloadTaskFactory mPreloadTaskFactory;
    private final int mScene;
    private final Set<String> mPreloadedList = new HashSet();
    private final Map<String, Integer> mPreloadErrorRetryCount = new HashMap();
    private final PreloadConfigManager mConfigManager = new PreloadConfigManager();

    public StrategyPreload2(int i, PreloadListener2 preloadListener2) {
        this.mScene = i;
        this.mListener = preloadListener2;
        updateConfig();
    }

    private List<PreloadVideoItem> createItems(int i) {
        List<StrategySource> source = StrategyManager.instance().getSource();
        ArrayList arrayList = null;
        if (source.isEmpty()) {
            return null;
        }
        if (i >= 0 && i <= source.size() - 1) {
            int count = this.mConfigManager.getCount();
            int iMin = Math.min(source.size() - 1, (i + count) - 1);
            while (i <= iMin) {
                StrategySource strategySource = source.get(i);
                if (strategySource != null && !isPreloaded(strategySource.vid()) && !isPreloadReachMaxErrorRetryCount(strategySource.vid())) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(count);
                    }
                    arrayList.add(new PreloadVideoItem(i, strategySource));
                }
                i++;
            }
        }
        return arrayList;
    }

    private TTVideoEngine getPlayingEngine() {
        return StrategyManager.instance().getPlayEngine();
    }

    private boolean isPlayingEngine(TTVideoEngine tTVideoEngine) {
        return tTVideoEngine == StrategyManager.instance().getPlayEngine();
    }

    private boolean isPreloadReachMaxErrorRetryCount(String str) {
        StrategyManager2.checkThread();
        int maxErrorRetryCount = this.mConfigManager.getMaxErrorRetryCount();
        Integer num = this.mPreloadErrorRetryCount.get(str);
        return num != null && num.intValue() >= maxErrorRetryCount;
    }

    private boolean isPreloading() {
        PreloadSync2 preloadSync2 = this.mPreloadSync;
        return (preloadSync2 == null || preloadSync2.isDone()) ? false : true;
    }

    private void stopPreload(String str) throws Throwable {
        if (isPreloading() && this.mPreloadSync != null) {
            TTVideoEngineLog.d(TAG, "stopPreload trigger reason:" + str);
            this.mPreloadSync.stop(str);
            this.mPreloadSync = null;
        }
    }

    private void tryPreload(TTVideoEngine tTVideoEngine, String str) throws Throwable {
        if (tTVideoEngine == null || !isPlayingEngine(tTVideoEngine)) {
            return;
        }
        tryPreload(StrategyManager.instance().getPlayIndex() + 1, str);
    }

    public void enginePlay(TTVideoEngine tTVideoEngine) {
        StrategyManager2.checkThread();
        if (isPreloaded(tTVideoEngine.getVideoID())) {
            return;
        }
        TTVideoEngineLog.d(TAG, String.format("enginePlay %d %s %s", Integer.valueOf(StrategyManager.instance().getPlayIndex()), tTVideoEngine.getVideoID(), tTVideoEngine));
        stopPreload(Constants.REASON_PLAYER_PLAY);
    }

    public void engineRenderStart(TTVideoEngine tTVideoEngine) {
    }

    public boolean isPreloaded(String str) {
        StrategyManager2.checkThread();
        return this.mPreloadedList.contains(str);
    }

    public void mdlCleanCache() {
        StrategyManager2.checkThread();
        this.mPreloadedList.clear();
        this.mPreloadErrorRetryCount.clear();
        stopPreload(Constants.REASON_DISK_CACHE_CLEAN);
    }

    public void onBufferStart(TTVideoEngine tTVideoEngine, int i, int i2, int i3) {
        StrategyManager2.checkThread();
        if (this.mEnable && i2 != 0 && i == 0 && isPlayingEngine(tTVideoEngine) && tTVideoEngine.getPlaybackState() != 0) {
            TTVideoEngineLog.d(TAG, String.format("onBufferStart %d %s %s", Integer.valueOf(StrategyManager.instance().getPlayIndex()), tTVideoEngine.getVideoID(), tTVideoEngine));
            stopPreload(Constants.REASON_PLAYER_BUFFER_START);
        }
    }

    @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2.BufferCheckListener
    public void onDiskCacheEnd(TTVideoEngine tTVideoEngine) {
        StrategyManager2.checkThread();
        if (this.mEnable && isPlayingEngine(tTVideoEngine)) {
            tryPreload(tTVideoEngine, Constants.REASON_DISK_CACHE_END);
        }
    }

    @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2.BufferCheckListener
    public void onPlayerCacheEnd(TTVideoEngine tTVideoEngine) {
        StrategyManager2.checkThread();
        if (this.mEnable && isPlayingEngine(tTVideoEngine)) {
            tryPreload(tTVideoEngine, Constants.REASON_PLAYER_CACHE_END);
        }
    }

    @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2.BufferCheckListener
    public void onPlayerCacheSizeUpdate(TTVideoEngine tTVideoEngine, long j) {
        List<PreloadVideoItem> listCreateItems;
        StrategyManager2.checkThread();
        if (this.mEnable && isPlayingEngine(tTVideoEngine)) {
            int stopBufferLimit = this.mConfigManager.getStopBufferLimit();
            if (isPreloading() && j < stopBufferLimit * 1000) {
                TTVideoEngineLog.d(TAG, String.format("onPlayerCacheSizeUpdate %s %s %s %d", Integer.valueOf(StrategyManager.instance().getPlayIndex()), tTVideoEngine.getVideoID(), tTVideoEngine, Long.valueOf(j)));
                stopPreload(Constants.REASON_PLAYER_CACHE_DANGEROUS);
                return;
            }
            int startBufferLimit = this.mConfigManager.getStartBufferLimit();
            if (isPreloading() || j <= startBufferLimit * 1000 || (listCreateItems = createItems(StrategyManager.instance().getPlayIndex() + 1)) == null || listCreateItems.isEmpty()) {
                return;
            }
            TTVideoEngineLog.d(TAG, String.format("onPlayerCacheSizeUpdate %s %s %s %d", Integer.valueOf(StrategyManager.instance().getPlayIndex()), tTVideoEngine.getVideoID(), tTVideoEngine, Long.valueOf(j)));
            startPreload(listCreateItems, Constants.REASON_PLAYER_CACHE_SAFE);
        }
    }

    public void playlistUpdated(boolean z) {
        StrategyManager2.checkThread();
        if (z) {
            return;
        }
        stopPreload(Constants.REASON_PLAYLIST_UPDATED);
    }

    public void setCustomConfig(StrategyPreloadConfig strategyPreloadConfig) {
        StrategyManager2.checkThread();
        this.mConfigManager.setCustomConfig(strategyPreloadConfig);
    }

    public void setPreloadTaskFactory(PreloadTaskFactory preloadTaskFactory) {
        StrategyManager2.checkThread();
        this.mPreloadTaskFactory = preloadTaskFactory;
    }

    public void start() {
        StrategyManager2.checkThread();
        if (this.mEnable) {
            return;
        }
        this.mEnable = true;
        TTVideoEngineLog.d(TAG, "start");
        tryPreload(getPlayingEngine(), Constants.REASON_STRATEGY_START);
    }

    public void startPreload(int i) {
        StrategyManager2.checkThread();
        tryPreload(i, Constants.REASON_USER_INVOKE_DIRECTLY);
    }

    public void stop() {
        StrategyManager2.checkThread();
        if (this.mEnable) {
            this.mEnable = false;
            TTVideoEngineLog.d(TAG, "stop");
            stopPreload(Constants.REASON_STRATEGY_STOP);
        }
    }

    public void updateConfig() {
        StrategyManager2.checkThread();
        this.mConfigManager.setSettingsConfig(StrategySettings.getInstance().getPreload(this.mScene));
    }

    private void startPreload(final List<PreloadVideoItem> list, final String str) throws Throwable {
        if (isPreloading()) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        TTVideoEngineLog.d(TAG, "startPreload " + PreloadVideoItem.indexes(list) + " trigger reason:" + str);
        PreloadSync2 preloadSync2 = new PreloadSync2(list, this.mPreloadTaskFactory, this.mConfigManager.getSize(), str);
        this.mPreloadSync = preloadSync2;
        preloadSync2.setListener(new PreloadListener2() { // from class: com.ss.ttvideoengine.strategy.preload.StrategyPreload2.1
            @Override // com.ss.ttvideoengine.strategy.preload.PreloadListener2
            public void onPreloadDone() {
                StrategyManager2.checkThread();
                TTVideoEngineLog.d(StrategyPreload2.TAG, "onPreloadDone " + PreloadVideoItem.indexes(list) + " " + str + " time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                if (StrategyPreload2.this.mListener != null) {
                    StrategyPreload2.this.mListener.onPreloadDone();
                }
            }

            @Override // com.ss.ttvideoengine.strategy.preload.PreloadListener2
            public void onPreloadItemResult(PreloadVideoItem preloadVideoItem, int i) {
                StrategyManager2.checkThread();
                if (i == 2) {
                    StrategyPreload2.this.mPreloadedList.add(preloadVideoItem.source.vid());
                } else if (i == 3) {
                    Integer num = (Integer) StrategyPreload2.this.mPreloadErrorRetryCount.get(preloadVideoItem.source.vid());
                    StrategyPreload2.this.mPreloadErrorRetryCount.put(preloadVideoItem.source.vid(), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
                }
                if (StrategyPreload2.this.mListener != null) {
                    StrategyPreload2.this.mListener.onPreloadItemResult(preloadVideoItem, i);
                }
            }
        });
        this.mPreloadSync.start();
    }

    private void tryPreload(int i, String str) throws Throwable {
        List<PreloadVideoItem> listCreateItems;
        if (!this.mEnable || isPreloading() || (listCreateItems = createItems(i)) == null || listCreateItems.isEmpty()) {
            return;
        }
        startPreload(listCreateItems, str);
    }
}
