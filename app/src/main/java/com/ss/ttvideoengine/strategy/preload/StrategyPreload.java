package com.ss.ttvideoengine.strategy.preload;

import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.strategy.StrategyManager;
import com.ss.ttvideoengine.strategy.StrategySettings;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public class StrategyPreload {
    private static final String TAG = "Strategy Preload";
    private boolean mEnable;
    private boolean mEnablePreload;
    private final PreloadListener mListener;
    private PreloadSync mPreloadSync;
    private PreloadTaskFactory mPreloadTaskFactory;
    private final int mScene;
    private final Set<String> mPreloadedList = new HashSet();
    private final PreloadConfigManager mConfigManager = new PreloadConfigManager();

    public StrategyPreload(int i, PreloadListener preloadListener) {
        this.mScene = i;
        this.mListener = preloadListener;
        updateConfig();
    }

    private TTVideoEngine getPlayingEngine() {
        return StrategyManager.instance().getPlayEngine();
    }

    private boolean isPlayingEngine(TTVideoEngine tTVideoEngine) {
        return tTVideoEngine == StrategyManager.instance().getPlayEngine();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m13261oOooOoOooO(StrategyPreload strategyPreload, int i, String str) {
        if (i == 2) {
            strategyPreload.mPreloadedList.add(str);
        }
        PreloadListener preloadListener = strategyPreload.mListener;
        if (preloadListener != null) {
            preloadListener.onResult(i, str);
        }
    }

    private void startPreload(TTVideoEngine tTVideoEngine) {
        if (this.mEnablePreload && this.mEnable && tTVideoEngine != null && isPlayingEngine(tTVideoEngine)) {
            startPreload(StrategyManager.instance().getPlayIndex() + 1);
        }
    }

    private void stopPreload() {
        if (this.mEnablePreload) {
            TTVideoEngineLog.d(TAG, "stopPreload");
            this.mEnablePreload = false;
            PreloadSync preloadSync = this.mPreloadSync;
            if (preloadSync != null) {
                preloadSync.stop();
                this.mPreloadSync = null;
            }
            TTVideoEngine.cancelAllPreloadTasks();
        }
    }

    public boolean isPreloaded(String str) {
        return this.mPreloadedList.contains(str);
    }

    public void onBufferStart(TTVideoEngine tTVideoEngine) {
        TTVideoEngineLog.d(TAG, "onBufferStart " + tTVideoEngine);
        if (isPlayingEngine(tTVideoEngine)) {
            stopPreload();
        }
    }

    public void onCacheEnd(TTVideoEngine tTVideoEngine) {
        if (isPlayingEngine(tTVideoEngine) && !this.mEnablePreload) {
            TTVideoEngineLog.d(TAG, "onCacheEnd start preload");
            this.mEnablePreload = true;
            startPreload(tTVideoEngine);
        }
    }

    public void onCacheSize(TTVideoEngine tTVideoEngine, long j) {
        if (isPlayingEngine(tTVideoEngine)) {
            int stopBufferLimit = this.mConfigManager.getStopBufferLimit();
            if (this.mEnablePreload && j < stopBufferLimit * 1000) {
                stopPreload();
                return;
            }
            int startBufferLimit = this.mConfigManager.getStartBufferLimit();
            if (this.mEnablePreload || j <= startBufferLimit * 1000) {
                return;
            }
            TTVideoEngineLog.d(TAG, "onCacheSize " + j + " start preload");
            this.mEnablePreload = true;
            startPreload(tTVideoEngine);
        }
    }

    public void setCustomConfig(StrategyPreloadConfig strategyPreloadConfig) {
        this.mConfigManager.setCustomConfig(strategyPreloadConfig);
    }

    public void setPreloadTaskFactory(PreloadTaskFactory preloadTaskFactory) {
        this.mPreloadTaskFactory = preloadTaskFactory;
    }

    public void start() {
        TTVideoEngineLog.d(TAG, "start");
        this.mEnable = true;
        startPreload(getPlayingEngine());
    }

    public void stop() {
        TTVideoEngineLog.d(TAG, "stop");
        this.mEnable = false;
        stopPreload();
    }

    public void updateConfig() {
        this.mConfigManager.setSettingsConfig(StrategySettings.getInstance().getPreload(this.mScene));
    }

    public void updateEngine() {
        stopPreload();
    }

    public void updateSource() {
        stopPreload();
        startPreload(getPlayingEngine());
    }

    public void startPreload(int i) {
        List<StrategySource> source = StrategyManager.instance().getSource();
        TTVideoEngineLog.d(TAG, "startPreload start index " + i);
        if (i < 0 || i > source.size() - 1) {
            return;
        }
        int iMin = Math.min(source.size() - 1, (this.mConfigManager.getCount() + i) - 1);
        ArrayList arrayList = new ArrayList();
        while (i <= iMin) {
            arrayList.add(source.get(i));
            i++;
        }
        PreloadSync preloadSync = new PreloadSync(new ArrayList(arrayList), this.mPreloadTaskFactory, this.mConfigManager.getSize());
        this.mPreloadSync = preloadSync;
        preloadSync.setListener(new PreloadListener() { // from class: com.ss.ttvideoengine.strategy.preload.O000oŠO000o͗Š
            @Override // com.ss.ttvideoengine.strategy.preload.PreloadListener
            public final void onResult(int i2, String str) {
                StrategyPreload.m13261oOooOoOooO(this.f15056oOooOoOooO, i2, str);
            }
        });
        this.mPreloadSync.start();
    }
}
