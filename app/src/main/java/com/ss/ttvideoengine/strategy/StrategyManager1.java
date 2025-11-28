package com.ss.ttvideoengine.strategy;

import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.debug.DebugManager;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.strategy.StrategyManager1;
import com.ss.ttvideoengine.strategy.common.StrategyCommon;
import com.ss.ttvideoengine.strategy.common.StrategyStatic;
import com.ss.ttvideoengine.strategy.gear.StrategyGearABR;
import com.ss.ttvideoengine.strategy.pcdn.PCDNConfig;
import com.ss.ttvideoengine.strategy.preload.PreloadListener;
import com.ss.ttvideoengine.strategy.preload.PreloadTaskFactory;
import com.ss.ttvideoengine.strategy.preload.StrategyPreload;
import com.ss.ttvideoengine.strategy.preload.StrategyPreloadConfig;
import com.ss.ttvideoengine.strategy.prerender.PreRenderEngineFactory;
import com.ss.ttvideoengine.strategy.prerender.PreRenderSurfaceHolder;
import com.ss.ttvideoengine.strategy.prerender.StrategyPreRender;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import com.ss.ttvideoengine.strategy.utils.BufferCheckUtil;
import com.ss.ttvideoengine.superresolution.SRStrategyConfig;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes7.dex */
public class StrategyManager1 implements IStrategyManager {
    private static final String TAG = "Strategy Manager";
    private boolean mControlEngineRelease;
    private StrategyPreloadConfig mCustomPreloadConfig;
    private boolean mEnableOptPreRenderOnSourceUpdate;
    private boolean mEnableTrimEngineInstance;
    private ScheduledExecutorService mExecutor;
    private EngineStrategyListener mListener;
    private WeakReference<TTVideoEngine> mPlayEngine;
    private int mPlayIndex;
    private boolean mPreloadFirst;
    private PreloadTaskFactory mPreloadTaskFactory;
    private final StrategyCommon mStrategyCommon;
    private StrategyPreRender mStrategyPreRender;
    private StrategyPreload mStrategyPreload;
    private final List<StrategySource> mStrategySources;
    private StrategyStatic mStrategyStatic;

    /* renamed from: com.ss.ttvideoengine.strategy.StrategyManager1$1 */
    class AnonymousClass1 implements PreRenderEngineFactory {
        public AnonymousClass1() {
        }

        @Override // com.ss.ttvideoengine.strategy.prerender.PreRenderEngineFactory
        public TTVideoEngine createPreRenderEngine(StrategySource strategySource) {
            if (StrategyManager1.this.mListener == null) {
                return null;
            }
            return StrategyManager1.this.mListener.createPreRenderEngine(strategySource);
        }

        @Override // com.ss.ttvideoengine.strategy.prerender.PreRenderEngineFactory
        public void onPreRenderEngineCreated(TTVideoEngine tTVideoEngine, StrategySource strategySource) {
            if (StrategyManager1.this.mListener != null) {
                StrategyManager1.this.mListener.onPreRenderEngineCreated(tTVideoEngine, strategySource);
            }
        }
    }

    /* renamed from: com.ss.ttvideoengine.strategy.StrategyManager1$2 */
    public class AnonymousClass2 implements BufferCheckUtil.BufferCheckListener {
        public AnonymousClass2() {
        }

        /* renamed from: oOooOęoOooOၑę */
        public static /* synthetic */ void m13236oOooOoOooO(AnonymousClass2 anonymousClass2, TTVideoEngine tTVideoEngine) {
            if (StrategyManager1.this.mStrategyPreload != null) {
                StrategyManager1.this.mStrategyPreload.onCacheEnd(tTVideoEngine);
            }
            if (StrategyManager1.this.mStrategyPreRender != null) {
                StrategyManager1.this.mStrategyPreRender.onCacheEnd(tTVideoEngine);
            }
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public static /* synthetic */ void m13237oOooooOooo(AnonymousClass2 anonymousClass2, TTVideoEngine tTVideoEngine, long j) {
            if (StrategyManager1.this.mStrategyPreload != null) {
                StrategyManager1.this.mStrategyPreload.onCacheSize(tTVideoEngine, j);
            }
            if (StrategyManager1.this.mStrategyPreRender != null) {
                StrategyManager1.this.mStrategyPreRender.onCacheSize(tTVideoEngine, j);
            }
        }

        @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil.BufferCheckListener
        public void onCacheEnd(final TTVideoEngine tTVideoEngine) {
            StrategyManager1.this.runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O0oo0ŴO0oo0ဉŴ
                @Override // java.lang.Runnable
                public final void run() {
                    StrategyManager1.AnonymousClass2.m13236oOooOoOooO(this.f15006oOOoooOOoo, tTVideoEngine);
                }
            });
        }

        @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil.BufferCheckListener
        public void onCacheSize(final TTVideoEngine tTVideoEngine, final long j) {
            StrategyManager1.this.runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O0ooŵO0ooॷŵ
                @Override // java.lang.Runnable
                public final void run() {
                    StrategyManager1.AnonymousClass2.m13237oOooooOooo(this.f15011oOOoooOOoo, tTVideoEngine, j);
                }
            });
        }
    }

    public static class Holder {
        private static final StrategyManager1 instance = new StrategyManager1();

        private Holder() {
        }
    }

    public /* synthetic */ StrategyManager1(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* renamed from: O000oŠO000o͗Š */
    public static /* synthetic */ void m13220O000oO000o(StrategyManager1 strategyManager1) {
        strategyManager1.mStrategyCommon.updateConfig();
        StrategyPreload strategyPreload = strategyManager1.mStrategyPreload;
        if (strategyPreload != null) {
            strategyPreload.updateConfig();
        }
        StrategyPreRender strategyPreRender = strategyManager1.mStrategyPreRender;
        if (strategyPreRender != null) {
            strategyPreRender.updateConfig();
        }
        StrategyStatic strategyStatic = strategyManager1.mStrategyStatic;
        if (strategyStatic != null) {
            strategyStatic.updateConfig();
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public static /* synthetic */ void m13221O00ooO00oo(StrategyManager1 strategyManager1, List list) {
        strategyManager1.getClass();
        TTVideoEngineLog.d(TAG, "addStrategySources");
        if (list == null) {
            return;
        }
        boolean z = !strategyManager1.mStrategySources.isEmpty();
        strategyManager1.mStrategySources.addAll(list);
        StrategyPreload strategyPreload = strategyManager1.mStrategyPreload;
        if (strategyPreload != null) {
            strategyPreload.updateSource();
        }
        StrategyPreRender strategyPreRender = strategyManager1.mStrategyPreRender;
        if (strategyPreRender != null) {
            strategyPreRender.updateSource(z);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static /* synthetic */ void m13222O0O0oO0O0o(StrategyManager1 strategyManager1) {
        strategyManager1.getClass();
        TTVideoEngineLog.d(TAG, "clearAll");
        StrategyPreload strategyPreload = strategyManager1.mStrategyPreload;
        if (strategyPreload != null) {
            strategyPreload.stop();
            strategyManager1.mStrategyPreload = null;
        }
        StrategyPreRender strategyPreRender = strategyManager1.mStrategyPreRender;
        if (strategyPreRender != null) {
            strategyPreRender.stop();
            strategyManager1.mStrategyPreRender = null;
        }
        strategyManager1.mStrategyStatic = null;
        strategyManager1.stopBufferCheck();
        strategyManager1.mStrategySources.clear();
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static /* synthetic */ void m13223O0OOoO0OOo(StrategyManager1 strategyManager1, int i) {
        StrategyPreload strategyPreload = strategyManager1.mStrategyPreload;
        if (strategyPreload != null) {
            strategyPreload.startPreload(i);
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static /* synthetic */ void m13224O0Oo0O0Oo0(StrategyManager1 strategyManager1, boolean z) {
        strategyManager1.mEnableTrimEngineInstance = z;
        StrategyPreRender strategyPreRender = strategyManager1.mStrategyPreRender;
        if (strategyPreRender != null) {
            strategyPreRender.enableReleasePreRenderEngineInstanceByLRU(z);
        }
    }

    /* renamed from: O0OooūO0Oooېū */
    public static /* synthetic */ void m13225O0OooO0Ooo(StrategyManager1 strategyManager1, boolean z) {
        strategyManager1.mPreloadFirst = z;
        StrategyPreRender strategyPreRender = strategyManager1.mStrategyPreRender;
        if (strategyPreRender != null) {
            strategyPreRender.preloadFirst(z);
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static /* synthetic */ void m13226O0o00O0o00(StrategyManager1 strategyManager1, TTVideoEngine tTVideoEngine) {
        StrategyPreload strategyPreload = strategyManager1.mStrategyPreload;
        if (strategyPreload != null) {
            strategyPreload.onBufferStart(tTVideoEngine);
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static /* synthetic */ void m13227O0o0OO0o0O(StrategyManager1 strategyManager1, boolean z) {
        strategyManager1.mEnableOptPreRenderOnSourceUpdate = z;
        StrategyPreRender strategyPreRender = strategyManager1.mStrategyPreRender;
        if (strategyPreRender != null) {
            strategyPreRender.enableOptPreRenderOnSourceUpdate(z);
        }
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static /* synthetic */ void m13228O0o0oO0o0o(final StrategyManager1 strategyManager1, int i, int i2) {
        strategyManager1.getClass();
        TTVideoEngineLog.d(TAG, "enable type:" + i + ", scene:" + i2);
        if (strategyManager1.mStrategyStatic == null) {
            strategyManager1.mStrategyStatic = new StrategyStatic(i2);
        }
        if (i == 1) {
            if (strategyManager1.mStrategyPreload == null) {
                StrategyPreload strategyPreload = new StrategyPreload(i2, new PreloadListener() { // from class: com.ss.ttvideoengine.strategy.O0O0oŦO0O0oࢼŦ
                    @Override // com.ss.ttvideoengine.strategy.preload.PreloadListener
                    public final void onResult(int i3, String str) {
                        StrategyManager1.m13234oOooOoOooO(this.f14986oOooOoOooO, i3, str);
                    }
                });
                strategyManager1.mStrategyPreload = strategyPreload;
                strategyPreload.setPreloadTaskFactory(strategyManager1.mPreloadTaskFactory);
                StrategyPreloadConfig strategyPreloadConfig = strategyManager1.mCustomPreloadConfig;
                if (strategyPreloadConfig != null) {
                    strategyManager1.mStrategyPreload.setCustomConfig(strategyPreloadConfig);
                }
                strategyManager1.mStrategyPreload.start();
                strategyManager1.startBufferCheck();
                return;
            }
            return;
        }
        if (i == 2 && strategyManager1.mStrategyPreRender == null) {
            StrategyPreRender strategyPreRender = new StrategyPreRender(i2, new PreRenderEngineFactory() { // from class: com.ss.ttvideoengine.strategy.StrategyManager1.1
                public AnonymousClass1() {
                }

                @Override // com.ss.ttvideoengine.strategy.prerender.PreRenderEngineFactory
                public TTVideoEngine createPreRenderEngine(StrategySource strategySource) {
                    if (StrategyManager1.this.mListener == null) {
                        return null;
                    }
                    return StrategyManager1.this.mListener.createPreRenderEngine(strategySource);
                }

                @Override // com.ss.ttvideoengine.strategy.prerender.PreRenderEngineFactory
                public void onPreRenderEngineCreated(TTVideoEngine tTVideoEngine, StrategySource strategySource) {
                    if (StrategyManager1.this.mListener != null) {
                        StrategyManager1.this.mListener.onPreRenderEngineCreated(tTVideoEngine, strategySource);
                    }
                }
            });
            strategyManager1.mStrategyPreRender = strategyPreRender;
            strategyPreRender.controlEngineRelease(strategyManager1.mControlEngineRelease);
            strategyManager1.mStrategyPreRender.preloadFirst(strategyManager1.mPreloadFirst);
            strategyManager1.mStrategyPreRender.enableOptPreRenderOnSourceUpdate(strategyManager1.mEnableOptPreRenderOnSourceUpdate);
            strategyManager1.mStrategyPreRender.enableReleasePreRenderEngineInstanceByLRU(strategyManager1.mEnableTrimEngineInstance);
            strategyManager1.mStrategyPreRender.start();
            strategyManager1.startBufferCheck();
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static /* synthetic */ void m13229O0oO0O0oO0(StrategyManager1 strategyManager1, TTVideoEngine tTVideoEngine) {
        StrategyStatic strategyStatic = strategyManager1.mStrategyStatic;
        if (strategyStatic != null) {
            strategyStatic.onPrepared(tTVideoEngine);
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static /* synthetic */ void m13230O0oOOO0oOO(StrategyManager1 strategyManager1, StrategyPreloadConfig strategyPreloadConfig) {
        strategyManager1.mCustomPreloadConfig = strategyPreloadConfig;
        StrategyPreload strategyPreload = strategyManager1.mStrategyPreload;
        if (strategyPreload != null) {
            strategyPreload.setCustomConfig(strategyPreloadConfig);
        }
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static /* synthetic */ void m13231O0oOoO0oOo(StrategyManager1 strategyManager1, boolean z) {
        strategyManager1.mControlEngineRelease = z;
        StrategyPreRender strategyPreRender = strategyManager1.mStrategyPreRender;
        if (strategyPreRender != null) {
            strategyPreRender.controlEngineRelease(z);
        }
    }

    public static StrategyManager1 instance() {
        return Holder.instance;
    }

    /* renamed from: oOOooşoOOooವş */
    public static /* synthetic */ void m13232oOOoooOOoo(StrategyManager1 strategyManager1, PreloadTaskFactory preloadTaskFactory) {
        strategyManager1.mPreloadTaskFactory = preloadTaskFactory;
        StrategyPreload strategyPreload = strategyManager1.mStrategyPreload;
        if (strategyPreload != null) {
            strategyPreload.setPreloadTaskFactory(preloadTaskFactory);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static /* synthetic */ void m13233oOoOoOoO(StrategyManager1 strategyManager1, List list) {
        strategyManager1.getClass();
        TTVideoEngineLog.d(TAG, "setStrategySources");
        if (list == null) {
            return;
        }
        strategyManager1.mStrategySources.clear();
        strategyManager1.mStrategySources.addAll(list);
        strategyManager1.updateEngineIndex();
        StrategyPreload strategyPreload = strategyManager1.mStrategyPreload;
        if (strategyPreload != null) {
            strategyPreload.updateSource();
        }
        StrategyPreRender strategyPreRender = strategyManager1.mStrategyPreRender;
        if (strategyPreRender != null) {
            strategyPreRender.updateSource(false);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ void m13234oOooOoOooO(StrategyManager1 strategyManager1, int i, String str) {
        if (i != 2) {
            strategyManager1.getClass();
            return;
        }
        StrategyPreRender strategyPreRender = strategyManager1.mStrategyPreRender;
        if (strategyPreRender != null) {
            strategyPreRender.onPreloadSuccess(str);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static /* synthetic */ void m13235oOooooOooo(StrategyManager1 strategyManager1, TTVideoEngine tTVideoEngine) {
        if (strategyManager1.mStrategyPreload == null && strategyManager1.mStrategyPreRender == null) {
            return;
        }
        TTVideoEngineLog.d(TAG, "enginePlay " + tTVideoEngine);
        if (strategyManager1.getPlayEngine() == tTVideoEngine) {
            return;
        }
        strategyManager1.mPlayEngine = new WeakReference<>(tTVideoEngine);
        strategyManager1.updateEngineIndex();
        StrategyPreload strategyPreload = strategyManager1.mStrategyPreload;
        if (strategyPreload != null) {
            strategyPreload.updateEngine();
        }
        StrategyPreRender strategyPreRender = strategyManager1.mStrategyPreRender;
        if (strategyPreRender != null) {
            strategyPreRender.updateEngine();
        }
        strategyManager1.startBufferCheck();
    }

    private void startBufferCheck() {
        if (this.mStrategyPreload == null && this.mStrategyPreRender == null) {
            return;
        }
        BufferCheckUtil.instance().start(getPlayEngine(), new AnonymousClass2());
    }

    private void stopBufferCheck() {
        BufferCheckUtil.instance().stop();
    }

    private void updateEngineIndex() {
        TTVideoEngine playEngine = getPlayEngine();
        if (playEngine == null) {
            this.mPlayIndex = -1;
            return;
        }
        String videoID = playEngine.getVideoID();
        this.mPlayIndex = -1;
        for (StrategySource strategySource : this.mStrategySources) {
            if (TextUtils.equals(videoID, strategySource.vid())) {
                this.mPlayIndex = this.mStrategySources.indexOf(strategySource);
                return;
            }
        }
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void addStrategySources(final List<StrategySource> list) {
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O0oO0űO0oO0ƙű
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13221O00ooO00oo(this.f15001oOOoooOOoo, list);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void bufferStart(final TTVideoEngine tTVideoEngine, int i, int i2, int i3) {
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O00ooťO00ooӂť
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13226O0o00O0o00(this.f14985oOOoooOOoo, tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void clearAll() {
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.oOOooşoOOooವş
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13222O0O0oO0O0o(this.f15049oOOoooOOoo);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void codecType(TTVideoEngine tTVideoEngine, String str) {
        StrategyCommon strategyCommon = this.mStrategyCommon;
        if (strategyCommon != null) {
            strategyCommon.setCodecType(tTVideoEngine, str);
        }
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    @Deprecated
    public void controlEngineRelease(final boolean z) {
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O0OOoŨO0OOoચŨ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13231O0oOoO0oOo(this.f14988oOOoooOOoo, z);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void enable(final int i, final int i2) {
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O0o00ŬO0o00̹Ŭ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13228O0o0oO0o0o(this.f14995oOOoooOOoo, i, i2);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public boolean enableEngineLooper() {
        return this.mStrategyCommon.enableEngineLooper();
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    @Deprecated
    public void enableOptPreRenderOnSourceUpdate(final boolean z) {
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.oOoooĚoOoooюĚ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13227O0o0OO0o0O(this.f15055oOOoooOOoo, z);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void enablePreRenderSurfaceHolder(boolean z) {
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void enableReleasePreRenderEngineInstanceByLRU(final boolean z) {
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.oOoOŞoOoO๓Ş
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13224O0Oo0O0Oo0(this.f15051oOOoooOOoo, z);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void engineCreate(TTVideoEngine tTVideoEngine) {
        StrategyCommon strategyCommon = this.mStrategyCommon;
        if (strategyCommon != null) {
            strategyCommon.engineCreate(tTVideoEngine);
        }
        PCDNConfig.configEngine(tTVideoEngine);
        StrategyStatic strategyStatic = this.mStrategyStatic;
        if (strategyStatic != null) {
            strategyStatic.engineCreate(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void enginePlay(final TTVideoEngine tTVideoEngine) {
        DebugManager.enginePlay(tTVideoEngine);
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O000oŠO000o͗Š
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13235oOooooOooo(this.f14983oOOoooOOoo, tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void engineRenderStart(TTVideoEngine tTVideoEngine) {
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public TTVideoEngine getPlayEngine() {
        WeakReference<TTVideoEngine> weakReference = this.mPlayEngine;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public int getPlayIndex() {
        return this.mPlayIndex;
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    @Nullable
    public TTVideoEngine getPreRenderEngine(StrategySource strategySource) {
        StrategyPreRender strategyPreRender = this.mStrategyPreRender;
        if (strategyPreRender == null || strategySource == null) {
            return null;
        }
        return strategyPreRender.getPreRenderEngine(strategySource.vid());
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public List<StrategySource> getSource() {
        return this.mStrategySources;
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    @Nullable
    public Handler handler() {
        return null;
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void initGearGlobalConfig() {
        StrategyGearABR.initGlobalConfig();
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public boolean isPreloaded(String str) {
        StrategyPreload strategyPreload = this.mStrategyPreload;
        if (strategyPreload == null) {
            return true;
        }
        return strategyPreload.isPreloaded(str);
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void mdlCleanCache() {
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void mdlStart(AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure) {
        StrategyCommon strategyCommon = this.mStrategyCommon;
        if (strategyCommon != null) {
            strategyCommon.mdlStart(aVMDLDataLoaderConfigure);
        }
        PCDNConfig.configMDL(aVMDLDataLoaderConfigure);
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void onPrepared(final TTVideoEngine tTVideoEngine) {
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O0o0OŮO0o0OࢎŮ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13229O0oO0O0oO0(this.f14997oOOoooOOoo, tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void preload(final int i) {
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O0o0oůO0o0oͻů
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13223O0OOoO0OOo(this.f14999oOOoooOOoo, i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void preloadFirst(final boolean z) {
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O0oOoųO0oOoৈų
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13225O0OooO0Ooo(this.f15004oOOoooOOoo, z);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    @Nullable
    public TTVideoEngine removePreRenderEngine(String str) {
        if (this.mStrategyPreRender == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.mStrategyPreRender.removePreRenderEngine(str);
    }

    public synchronized void runOnWorkThread(Runnable runnable) {
        try {
            if (this.mExecutor == null) {
                this.mExecutor = Executors.newSingleThreadScheduledExecutor();
            }
            this.mExecutor.execute(runnable);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void setCustomPreloadConfig(final StrategyPreloadConfig strategyPreloadConfig) {
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O0OooūO0Oooېū
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13230O0oOOO0oOO(this.f14992oOOoooOOoo, strategyPreloadConfig);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void setListener(EngineStrategyListener engineStrategyListener) {
        this.mListener = engineStrategyListener;
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void setPreRenderSurfaceHolder(String str, PreRenderSurfaceHolder preRenderSurfaceHolder) {
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void setPreloadTaskFactory(final PreloadTaskFactory preloadTaskFactory) {
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O0Oo0ũO0Oo0ಒũ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13232oOOoooOOoo(this.f14990oOOoooOOoo, preloadTaskFactory);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void setStrategySources(final List<StrategySource> list) {
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.oOooOęoOooOၑę
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13233oOoOoOoO(this.f15053oOOoooOOoo, list);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void setVideoInfo(TTVideoEngine tTVideoEngine, VideoInfo videoInfo) {
        this.mStrategyCommon.setVideoInfo(tTVideoEngine, videoInfo);
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void startSpeedPredictor() {
        StrategyGearABR.startSpeedPredictor();
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void updateSRStrategyConfig(SRStrategyConfig sRStrategyConfig) {
        if (sRStrategyConfig == null) {
            return;
        }
        StrategyGearABR.updateSRStrategyConfig(sRStrategyConfig);
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void updateSettings() {
        StrategySettings.getInstance().update();
        runOnWorkThread(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O0oOOŲO0oOOࢲŲ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager1.m13220O000oO000o(this.f15002oOOoooOOoo);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public int version() {
        return 1;
    }

    private StrategyManager1() {
        this.mStrategyCommon = new StrategyCommon();
        this.mStrategySources = new ArrayList();
        this.mPlayIndex = -1;
        this.mEnableOptPreRenderOnSourceUpdate = false;
        this.mEnableTrimEngineInstance = false;
        this.mControlEngineRelease = true;
        this.mPreloadFirst = true;
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    @Nullable
    public TTVideoEngine getPreRenderEngine(String str) {
        if (this.mStrategyPreRender == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.mStrategyPreRender.getPreRenderEngine(str);
    }
}
