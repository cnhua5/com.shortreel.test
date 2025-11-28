package com.ss.ttvideoengine.strategy;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.debug.DebugManager;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.strategy.common.StrategyCommon;
import com.ss.ttvideoengine.strategy.common.StrategyStatic;
import com.ss.ttvideoengine.strategy.gear.StrategyGearABR;
import com.ss.ttvideoengine.strategy.pcdn.PCDNConfig;
import com.ss.ttvideoengine.strategy.preload.PreloadListener2;
import com.ss.ttvideoengine.strategy.preload.PreloadTaskFactory;
import com.ss.ttvideoengine.strategy.preload.PreloadVideoItem;
import com.ss.ttvideoengine.strategy.preload.StrategyPreload2;
import com.ss.ttvideoengine.strategy.preload.StrategyPreloadConfig;
import com.ss.ttvideoengine.strategy.prerender.PreRenderEngineFactory;
import com.ss.ttvideoengine.strategy.prerender.PreRenderSurfaceHolder;
import com.ss.ttvideoengine.strategy.prerender.StrategyPreRender2;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2;
import com.ss.ttvideoengine.superresolution.SRStrategyConfig;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@SuppressLint({"DefaultLocale"})
/* loaded from: classes7.dex */
public final class StrategyManager2 implements IStrategyManager {
    private static final String TAG = "Strategy Manager2";
    private static Handler sHandler;

    @Deprecated
    private boolean mControlEngineRelease;
    private StrategyPreloadConfig mCustomPreloadConfig;

    @Deprecated
    private boolean mEnableOptPreRenderOnSourceUpdate;
    private boolean mEnablePreRenderSurfaceHolder;
    private boolean mEnableReleasePreRenderEngineInstanceByLRU;
    private boolean mEnableStartPreRenderWithPreloadedCheck;
    private EngineStrategyListener mListener;
    private WeakReference<TTVideoEngine> mPlayEngine;
    private int mPlayIndex;
    private final List<Runnable> mPreRenderPendingRunnables;
    private PreloadTaskFactory mPreloadTaskFactory;
    private final List<StrategySource> mSources;
    private final StrategyCommon mStrategyCommon;
    private StrategyPreRender2 mStrategyPreRender;
    private StrategyPreload2 mStrategyPreload;
    private StrategyStatic mStrategyStatic;

    /* renamed from: com.ss.ttvideoengine.strategy.StrategyManager2$1 */
    class AnonymousClass1 implements PreloadListener2 {
        public AnonymousClass1() {
        }

        @Override // com.ss.ttvideoengine.strategy.preload.PreloadListener2
        public void onPreloadDone() {
        }

        @Override // com.ss.ttvideoengine.strategy.preload.PreloadListener2
        public void onPreloadItemResult(PreloadVideoItem preloadVideoItem, int i) {
            StrategyManager2.checkThread();
            if (i != 2 || StrategyManager2.this.mStrategyPreRender == null) {
                return;
            }
            StrategyManager2.this.mStrategyPreRender.onPreloadItemSuccess(preloadVideoItem);
        }
    }

    /* renamed from: com.ss.ttvideoengine.strategy.StrategyManager2$2 */
    class AnonymousClass2 implements PreRenderEngineFactory {
        public AnonymousClass2() {
        }

        @Override // com.ss.ttvideoengine.strategy.prerender.PreRenderEngineFactory
        public TTVideoEngine createPreRenderEngine(StrategySource strategySource) {
            StrategyManager2.checkThread();
            if (StrategyManager2.this.mListener == null) {
                return null;
            }
            return StrategyManager2.this.mListener.createPreRenderEngine(strategySource);
        }

        @Override // com.ss.ttvideoengine.strategy.prerender.PreRenderEngineFactory
        public void onPreRenderEngineCreated(TTVideoEngine tTVideoEngine, StrategySource strategySource) {
            StrategyManager2.checkThread();
            if (StrategyManager2.this.mListener != null) {
                StrategyManager2.this.mListener.onPreRenderEngineCreated(tTVideoEngine, strategySource);
            }
        }
    }

    /* renamed from: com.ss.ttvideoengine.strategy.StrategyManager2$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ PreRenderSurfaceHolder val$holder;
        final /* synthetic */ String val$vid;

        public AnonymousClass3(String str, PreRenderSurfaceHolder preRenderSurfaceHolder) {
            str = str;
            preRenderSurfaceHolder = preRenderSurfaceHolder;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (StrategyManager2.this.mStrategyPreRender != null) {
                StrategyManager2.this.mStrategyPreRender.setPreRenderSurfaceHolder(str, preRenderSurfaceHolder);
            } else {
                StrategyManager2.this.mPreRenderPendingRunnables.add(this);
            }
        }
    }

    /* renamed from: com.ss.ttvideoengine.strategy.StrategyManager2$4 */
    public class AnonymousClass4 implements BufferCheckUtil2.BufferCheckListener {
        public AnonymousClass4() {
        }

        @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2.BufferCheckListener
        public void onDiskCacheEnd(TTVideoEngine tTVideoEngine) {
            StrategyManager2.checkThread();
            if (StrategyManager2.this.mStrategyPreload != null) {
                StrategyManager2.this.mStrategyPreload.onDiskCacheEnd(tTVideoEngine);
            }
            if (StrategyManager2.this.mStrategyPreRender != null) {
                StrategyManager2.this.mStrategyPreRender.onDiskCacheEnd(tTVideoEngine);
            }
        }

        @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2.BufferCheckListener
        public void onPlayerCacheEnd(TTVideoEngine tTVideoEngine) {
            StrategyManager2.checkThread();
            if (StrategyManager2.this.mStrategyPreload != null) {
                StrategyManager2.this.mStrategyPreload.onPlayerCacheEnd(tTVideoEngine);
            }
            if (StrategyManager2.this.mStrategyPreRender != null) {
                StrategyManager2.this.mStrategyPreRender.onPlayerCacheEnd(tTVideoEngine);
            }
        }

        @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2.BufferCheckListener
        public void onPlayerCacheSizeUpdate(TTVideoEngine tTVideoEngine, long j) {
            StrategyManager2.checkThread();
            if (StrategyManager2.this.mStrategyPreload != null) {
                StrategyManager2.this.mStrategyPreload.onPlayerCacheSizeUpdate(tTVideoEngine, j);
            }
            if (StrategyManager2.this.mStrategyPreRender != null) {
                StrategyManager2.this.mStrategyPreRender.onPlayerCacheSizeUpdate(tTVideoEngine, j);
            }
        }
    }

    public static class Holder {
        private static final StrategyManager2 instance = new StrategyManager2();

        private Holder() {
        }
    }

    public /* synthetic */ StrategyManager2(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* renamed from: O000oŠO000o͗Š */
    public static /* synthetic */ void m13238O000oO000o(StrategyManager2 strategyManager2, TTVideoEngine tTVideoEngine) {
        strategyManager2.startBufferCheck(tTVideoEngine, Constants.REASON_PLAYER_RENDER_START);
        StrategyPreload2 strategyPreload2 = strategyManager2.mStrategyPreload;
        if (strategyPreload2 != null) {
            strategyPreload2.engineRenderStart(tTVideoEngine);
        }
        StrategyPreRender2 strategyPreRender2 = strategyManager2.mStrategyPreRender;
        if (strategyPreRender2 != null) {
            strategyPreRender2.engineRenderStart(tTVideoEngine);
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public static /* synthetic */ void m13239O00ooO00oo(StrategyManager2 strategyManager2) {
        StrategyPreload2 strategyPreload2 = strategyManager2.mStrategyPreload;
        if (strategyPreload2 != null) {
            strategyPreload2.mdlCleanCache();
        }
        StrategyPreRender2 strategyPreRender2 = strategyManager2.mStrategyPreRender;
        if (strategyPreRender2 != null) {
            strategyPreRender2.mdlCacheClean();
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static /* synthetic */ void m13240O0O0oO0O0o(StrategyManager2 strategyManager2, List list) {
        strategyManager2.getClass();
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = strategyManager2.mSources.size();
        boolean z = !strategyManager2.mSources.isEmpty();
        strategyManager2.mSources.addAll(list);
        TTVideoEngineLog.d(TAG, String.format("addStrategySources size %s -> %s", Integer.valueOf(size), Integer.valueOf(strategyManager2.mSources.size())));
        StrategyPreload2 strategyPreload2 = strategyManager2.mStrategyPreload;
        if (strategyPreload2 != null) {
            strategyPreload2.playlistUpdated(z);
        }
        StrategyPreRender2 strategyPreRender2 = strategyManager2.mStrategyPreRender;
        if (strategyPreRender2 != null) {
            strategyPreRender2.playlistUpdated(z);
        }
        BufferCheckUtil2.instance().playlistUpdated(z);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static /* synthetic */ void m13241O0OOoO0OOo(StrategyManager2 strategyManager2, int i, int i2) {
        strategyManager2.getClass();
        TTVideoEngineLog.d(TAG, "enable type:" + i + ", scene:" + i2);
        if (strategyManager2.mStrategyStatic == null) {
            strategyManager2.mStrategyStatic = new StrategyStatic(i2);
        }
        if (i == 1) {
            if (strategyManager2.mStrategyPreload == null) {
                StrategyPreload2 strategyPreload2 = new StrategyPreload2(i2, new PreloadListener2() { // from class: com.ss.ttvideoengine.strategy.StrategyManager2.1
                    public AnonymousClass1() {
                    }

                    @Override // com.ss.ttvideoengine.strategy.preload.PreloadListener2
                    public void onPreloadDone() {
                    }

                    @Override // com.ss.ttvideoengine.strategy.preload.PreloadListener2
                    public void onPreloadItemResult(PreloadVideoItem preloadVideoItem, int i3) {
                        StrategyManager2.checkThread();
                        if (i3 != 2 || StrategyManager2.this.mStrategyPreRender == null) {
                            return;
                        }
                        StrategyManager2.this.mStrategyPreRender.onPreloadItemSuccess(preloadVideoItem);
                    }
                });
                strategyManager2.mStrategyPreload = strategyPreload2;
                strategyPreload2.setPreloadTaskFactory(strategyManager2.mPreloadTaskFactory);
                StrategyPreloadConfig strategyPreloadConfig = strategyManager2.mCustomPreloadConfig;
                if (strategyPreloadConfig != null) {
                    strategyManager2.mStrategyPreload.setCustomConfig(strategyPreloadConfig);
                }
                strategyManager2.mStrategyPreload.start();
                strategyManager2.startBufferCheck(strategyManager2.getPlayEngine(), Constants.REASON_STRATEGY_START);
                return;
            }
            return;
        }
        if (i == 2 && strategyManager2.mStrategyPreRender == null) {
            StrategyPreRender2 strategyPreRender2 = new StrategyPreRender2(i2, new PreRenderEngineFactory() { // from class: com.ss.ttvideoengine.strategy.StrategyManager2.2
                public AnonymousClass2() {
                }

                @Override // com.ss.ttvideoengine.strategy.prerender.PreRenderEngineFactory
                public TTVideoEngine createPreRenderEngine(StrategySource strategySource) {
                    StrategyManager2.checkThread();
                    if (StrategyManager2.this.mListener == null) {
                        return null;
                    }
                    return StrategyManager2.this.mListener.createPreRenderEngine(strategySource);
                }

                @Override // com.ss.ttvideoengine.strategy.prerender.PreRenderEngineFactory
                public void onPreRenderEngineCreated(TTVideoEngine tTVideoEngine, StrategySource strategySource) {
                    StrategyManager2.checkThread();
                    if (StrategyManager2.this.mListener != null) {
                        StrategyManager2.this.mListener.onPreRenderEngineCreated(tTVideoEngine, strategySource);
                    }
                }
            });
            strategyManager2.mStrategyPreRender = strategyPreRender2;
            strategyPreRender2.controlEngineRelease(strategyManager2.mControlEngineRelease);
            strategyManager2.mStrategyPreRender.enableStartPreRenderWithPreloadedCheck(strategyManager2.mEnableStartPreRenderWithPreloadedCheck);
            strategyManager2.mStrategyPreRender.enableOptPreRenderOnSourceUpdate(strategyManager2.mEnableOptPreRenderOnSourceUpdate);
            strategyManager2.mStrategyPreRender.enableReleasePreRenderEngineInstanceByLRU(strategyManager2.mEnableReleasePreRenderEngineInstanceByLRU);
            strategyManager2.mStrategyPreRender.enablePreRenderSurfaceHolder(strategyManager2.mEnablePreRenderSurfaceHolder);
            strategyManager2.mStrategyPreRender.start();
            strategyManager2.startBufferCheck(strategyManager2.getPlayEngine(), Constants.REASON_STRATEGY_START);
            Iterator<Runnable> it = strategyManager2.mPreRenderPendingRunnables.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            strategyManager2.mPreRenderPendingRunnables.clear();
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static /* synthetic */ void m13242O0Oo0O0Oo0(StrategyManager2 strategyManager2, TTVideoEngine tTVideoEngine, int i, int i2, int i3) {
        StrategyPreload2 strategyPreload2 = strategyManager2.mStrategyPreload;
        if (strategyPreload2 != null) {
            strategyPreload2.onBufferStart(tTVideoEngine, i, i2, i3);
        }
    }

    /* renamed from: O0OooūO0Oooېū */
    public static /* synthetic */ void m13243O0OooO0Ooo(StrategyManager2 strategyManager2, StrategyPreloadConfig strategyPreloadConfig) {
        strategyManager2.mCustomPreloadConfig = strategyPreloadConfig;
        StrategyPreload2 strategyPreload2 = strategyManager2.mStrategyPreload;
        if (strategyPreload2 != null) {
            strategyPreload2.setCustomConfig(strategyPreloadConfig);
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static /* synthetic */ void m13244O0o00O0o00(StrategyManager2 strategyManager2, List list) {
        if (list == null) {
            strategyManager2.getClass();
            return;
        }
        int size = strategyManager2.mSources.size();
        int playIndex = strategyManager2.getPlayIndex();
        strategyManager2.mSources.clear();
        strategyManager2.mSources.addAll(list);
        strategyManager2.updateCurrentPlayIndex();
        TTVideoEngineLog.d(TAG, String.format("setStrategySources size %s -> %s index %s->%s", Integer.valueOf(size), Integer.valueOf(strategyManager2.mSources.size()), Integer.valueOf(playIndex), Integer.valueOf(strategyManager2.getPlayIndex())));
        StrategyPreload2 strategyPreload2 = strategyManager2.mStrategyPreload;
        if (strategyPreload2 != null) {
            strategyPreload2.playlistUpdated(false);
        }
        StrategyPreRender2 strategyPreRender2 = strategyManager2.mStrategyPreRender;
        if (strategyPreRender2 != null) {
            strategyPreRender2.playlistUpdated(false);
        }
        BufferCheckUtil2.instance().playlistUpdated(false);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static /* synthetic */ void m13246O0o0oO0o0o(StrategyManager2 strategyManager2, TTVideoEngine tTVideoEngine) {
        if (strategyManager2.mStrategyPreload == null && strategyManager2.mStrategyPreRender == null) {
            TTVideoEngineLog.d(TAG, "enginePlay return1 " + tTVideoEngine);
            return;
        }
        if (strategyManager2.getPlayEngine() == tTVideoEngine) {
            TTVideoEngineLog.d(TAG, "enginePlay return2 " + tTVideoEngine);
            return;
        }
        strategyManager2.mPlayEngine = new WeakReference<>(tTVideoEngine);
        strategyManager2.updateCurrentPlayIndex();
        StrategyPreload2 strategyPreload2 = strategyManager2.mStrategyPreload;
        if (strategyPreload2 != null) {
            strategyPreload2.enginePlay(tTVideoEngine);
        }
        StrategyPreRender2 strategyPreRender2 = strategyManager2.mStrategyPreRender;
        if (strategyPreRender2 != null) {
            strategyPreRender2.enginePlay(tTVideoEngine);
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static /* synthetic */ void m13247O0oO0O0oO0(StrategyManager2 strategyManager2, boolean z) {
        strategyManager2.mEnableOptPreRenderOnSourceUpdate = z;
        StrategyPreRender2 strategyPreRender2 = strategyManager2.mStrategyPreRender;
        if (strategyPreRender2 != null) {
            strategyPreRender2.enableOptPreRenderOnSourceUpdate(z);
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static /* synthetic */ void m13248O0oOOO0oOO(StrategyManager2 strategyManager2, boolean z) {
        strategyManager2.mEnableReleasePreRenderEngineInstanceByLRU = z;
        StrategyPreRender2 strategyPreRender2 = strategyManager2.mStrategyPreRender;
        if (strategyPreRender2 != null) {
            strategyPreRender2.enableReleasePreRenderEngineInstanceByLRU(z);
        }
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static /* synthetic */ void m13249O0oOoO0oOo(StrategyManager2 strategyManager2, TTVideoEngine tTVideoEngine) {
        strategyManager2.startBufferCheck(tTVideoEngine, Constants.REASON_PLAYER_PREPARED);
        StrategyStatic strategyStatic = strategyManager2.mStrategyStatic;
        if (strategyStatic != null) {
            strategyStatic.onPrepared(tTVideoEngine);
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static /* synthetic */ void m13250O0oo0O0oo0(StrategyManager2 strategyManager2, boolean z) {
        strategyManager2.mEnableStartPreRenderWithPreloadedCheck = z;
        StrategyPreRender2 strategyPreRender2 = strategyManager2.mStrategyPreRender;
        if (strategyPreRender2 != null) {
            strategyPreRender2.enableStartPreRenderWithPreloadedCheck(z);
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static /* synthetic */ void m13251O0oooO0ooo(StrategyManager2 strategyManager2, int i) {
        StrategyPreload2 strategyPreload2 = strategyManager2.mStrategyPreload;
        if (strategyPreload2 != null) {
            strategyPreload2.startPreload(i);
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static /* synthetic */ void m13252O0ooO0oo(StrategyManager2 strategyManager2, PreloadTaskFactory preloadTaskFactory) {
        strategyManager2.mPreloadTaskFactory = preloadTaskFactory;
        StrategyPreload2 strategyPreload2 = strategyManager2.mStrategyPreload;
        if (strategyPreload2 != null) {
            strategyPreload2.setPreloadTaskFactory(preloadTaskFactory);
        }
    }

    public static void checkThread() {
        if (TTVideoEngineLog.d()) {
            Looper looper = instance().handler().getLooper();
            if (Thread.currentThread() != looper.getThread()) {
                throw new IllegalThreadStateException(String.format("You must call this method in %s thread!", looper.getThread()));
            }
        }
    }

    public static StrategyManager2 instance() {
        return Holder.instance;
    }

    /* renamed from: oOOooşoOOooವş */
    public static /* synthetic */ void m13253oOOoooOOoo(StrategyManager2 strategyManager2) {
        strategyManager2.getClass();
        TTVideoEngineLog.d(TAG, "clearAll");
        StrategyPreload2 strategyPreload2 = strategyManager2.mStrategyPreload;
        if (strategyPreload2 != null) {
            strategyPreload2.stop();
            strategyManager2.mStrategyPreload = null;
        }
        StrategyPreRender2 strategyPreRender2 = strategyManager2.mStrategyPreRender;
        if (strategyPreRender2 != null) {
            strategyPreRender2.stop();
            strategyManager2.mStrategyPreRender = null;
        }
        strategyManager2.mPreRenderPendingRunnables.clear();
        strategyManager2.mStrategyStatic = null;
        strategyManager2.stopBufferCheck(Constants.REASON_STRATEGY_STOP);
        strategyManager2.mSources.clear();
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static /* synthetic */ void m13254oOoOoOoO(StrategyManager2 strategyManager2, boolean z) {
        strategyManager2.mControlEngineRelease = z;
        StrategyPreRender2 strategyPreRender2 = strategyManager2.mStrategyPreRender;
        if (strategyPreRender2 != null) {
            strategyPreRender2.controlEngineRelease(z);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ void m13255oOooOoOooO(StrategyManager2 strategyManager2) {
        strategyManager2.mStrategyCommon.updateConfig();
        StrategyPreload2 strategyPreload2 = strategyManager2.mStrategyPreload;
        if (strategyPreload2 != null) {
            strategyPreload2.updateConfig();
        }
        StrategyPreRender2 strategyPreRender2 = strategyManager2.mStrategyPreRender;
        if (strategyPreRender2 != null) {
            strategyPreRender2.updateConfig();
        }
        StrategyStatic strategyStatic = strategyManager2.mStrategyStatic;
        if (strategyStatic != null) {
            strategyStatic.updateConfig();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static /* synthetic */ void m13256oOooooOooo(StrategyManager2 strategyManager2, boolean z) {
        strategyManager2.mEnablePreRenderSurfaceHolder = z;
        StrategyPreRender2 strategyPreRender2 = strategyManager2.mStrategyPreRender;
        if (strategyPreRender2 != null) {
            strategyPreRender2.enablePreRenderSurfaceHolder(z);
        }
    }

    private void startBufferCheck(TTVideoEngine tTVideoEngine, String str) {
        if ((this.mStrategyPreload == null && this.mStrategyPreRender == null) || tTVideoEngine == null || tTVideoEngine != getPlayEngine()) {
            return;
        }
        BufferCheckUtil2.instance().start(tTVideoEngine, str, new BufferCheckUtil2.BufferCheckListener() { // from class: com.ss.ttvideoengine.strategy.StrategyManager2.4
            public AnonymousClass4() {
            }

            @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2.BufferCheckListener
            public void onDiskCacheEnd(TTVideoEngine tTVideoEngine2) {
                StrategyManager2.checkThread();
                if (StrategyManager2.this.mStrategyPreload != null) {
                    StrategyManager2.this.mStrategyPreload.onDiskCacheEnd(tTVideoEngine2);
                }
                if (StrategyManager2.this.mStrategyPreRender != null) {
                    StrategyManager2.this.mStrategyPreRender.onDiskCacheEnd(tTVideoEngine2);
                }
            }

            @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2.BufferCheckListener
            public void onPlayerCacheEnd(TTVideoEngine tTVideoEngine2) {
                StrategyManager2.checkThread();
                if (StrategyManager2.this.mStrategyPreload != null) {
                    StrategyManager2.this.mStrategyPreload.onPlayerCacheEnd(tTVideoEngine2);
                }
                if (StrategyManager2.this.mStrategyPreRender != null) {
                    StrategyManager2.this.mStrategyPreRender.onPlayerCacheEnd(tTVideoEngine2);
                }
            }

            @Override // com.ss.ttvideoengine.strategy.utils.BufferCheckUtil2.BufferCheckListener
            public void onPlayerCacheSizeUpdate(TTVideoEngine tTVideoEngine2, long j) {
                StrategyManager2.checkThread();
                if (StrategyManager2.this.mStrategyPreload != null) {
                    StrategyManager2.this.mStrategyPreload.onPlayerCacheSizeUpdate(tTVideoEngine2, j);
                }
                if (StrategyManager2.this.mStrategyPreRender != null) {
                    StrategyManager2.this.mStrategyPreRender.onPlayerCacheSizeUpdate(tTVideoEngine2, j);
                }
            }
        });
    }

    private void stopBufferCheck(String str) {
        BufferCheckUtil2.instance().stop(str);
    }

    private void updateCurrentPlayIndex() {
        TTVideoEngine playEngine = getPlayEngine();
        if (playEngine == null) {
            this.mPlayIndex = -1;
            return;
        }
        String videoID = playEngine.getVideoID();
        this.mPlayIndex = -1;
        for (StrategySource strategySource : this.mSources) {
            if (TextUtils.equals(videoID, strategySource.vid())) {
                this.mPlayIndex = this.mSources.indexOf(strategySource);
                return;
            }
        }
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void addStrategySources(final List<StrategySource> list) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.Ooo00ƕOoo00ชƕ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13240O0O0oO0O0o(this.f15044oOOoooOOoo, list);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void bufferStart(final TTVideoEngine tTVideoEngine, final int i, final int i2, final int i3) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.OoOoOƓOoOoOಢƓ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13242O0Oo0O0Oo0(this.f15039oOOoooOOoo, tTVideoEngine, i, i2, i3);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void clearAll() {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.OoO0oƋOoO0oǯƋ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13253oOOoooOOoo(this.f15030oOOoooOOoo);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void codecType(TTVideoEngine tTVideoEngine, String str) {
        this.mStrategyCommon.setCodecType(tTVideoEngine, str);
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void controlEngineRelease(final boolean z) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.OoO0ƊOoO0јƊ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13254oOoOoOoO(this.f15032oOOoooOOoo, z);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void enable(final int i, final int i2) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.Oo0OoƃOo0Oo෦ƃ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13241O0OOoO0OOo(this.f15023oOOoooOOoo, i, i2);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public boolean enableEngineLooper() {
        return this.mStrategyCommon.enableEngineLooper();
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void enableOptPreRenderOnSourceUpdate(final boolean z) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.Oo00oƀOo00oરƀ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13247O0oO0O0oO0(this.f15018oOOoooOOoo, z);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void enablePreRenderSurfaceHolder(final boolean z) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.OoOO0ƏOoOO0ҞƏ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13256oOooooOooo(this.f15034oOOoooOOoo, z);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void enableReleasePreRenderEngineInstanceByLRU(final boolean z) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.OOo0ŻOOo0૭Ż
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13248O0oOOO0oOO(this.f15015oOOoooOOoo, z);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void engineCreate(TTVideoEngine tTVideoEngine) {
        this.mStrategyCommon.engineCreate(tTVideoEngine);
        PCDNConfig.configEngine(tTVideoEngine);
        StrategyStatic strategyStatic = this.mStrategyStatic;
        if (strategyStatic != null) {
            strategyStatic.engineCreate(tTVideoEngine);
        }
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void enginePlay(final TTVideoEngine tTVideoEngine) {
        DebugManager.enginePlay(tTVideoEngine);
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.Ooo0oƘOoo0oฑƘ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13246O0o0oO0o0o(this.f15048oOOoooOOoo, tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void engineRenderStart(final TTVideoEngine tTVideoEngine) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.OoOoƒOoOoतƒ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13238O000oO000o(this.f15042oOOoooOOoo, tTVideoEngine);
            }
        });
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
        StrategyPreRender2 strategyPreRender2 = this.mStrategyPreRender;
        if (strategyPreRender2 == null || strategySource == null) {
            return null;
        }
        return strategyPreRender2.getPreRenderEngine(strategySource.vid());
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    @NonNull
    public List<StrategySource> getSource() {
        return this.mSources;
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public synchronized Handler handler() {
        try {
            if (sHandler == null) {
                HandlerThread handlerThread = new HandlerThread("EngineStrategy");
                handlerThread.start();
                sHandler = new Handler(handlerThread.getLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return sHandler;
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void initGearGlobalConfig() {
        StrategyGearABR.initGlobalConfig();
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public boolean isPreloaded(String str) {
        StrategyPreload2 strategyPreload2 = this.mStrategyPreload;
        if (strategyPreload2 == null) {
            return true;
        }
        return strategyPreload2.isPreloaded(str);
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void mdlCleanCache() {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.OOoOŽOOoOࣗŽ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13239O00ooO00oo(this.f15016oOOoooOOoo);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void mdlStart(AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure) {
        this.mStrategyCommon.mdlStart(aVMDLDataLoaderConfigure);
        PCDNConfig.configMDL(aVMDLDataLoaderConfigure);
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void onPrepared(final TTVideoEngine tTVideoEngine) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.Oo0o0ƄOo0o0కƄ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13249O0oOoO0oOo(this.f15025oOOoooOOoo, tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void preload(final int i) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.Oo0OOƂOo0OOஐƂ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13251O0oooO0ooo(this.f15020oOOoooOOoo, i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void preloadFirst(final boolean z) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.Oo0oOƆOo0oOࡂƆ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13250O0oo0O0oo0(this.f15027oOOoooOOoo, z);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    @Nullable
    public TTVideoEngine removePreRenderEngine(String str) {
        StrategyPreRender2 strategyPreRender2 = this.mStrategyPreRender;
        if (strategyPreRender2 == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return strategyPreRender2.removePreRenderEngine(str);
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void setCustomPreloadConfig(final StrategyPreloadConfig strategyPreloadConfig) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.OoO0OƌOoO0Oҏƌ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13243O0OooO0Ooo(this.f15029oOOoooOOoo, strategyPreloadConfig);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void setListener(final EngineStrategyListener engineStrategyListener) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.O0oooŷO0oooـŷ
            @Override // java.lang.Runnable
            public final void run() {
                this.f15008oOOoooOOoo.mListener = engineStrategyListener;
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void setPreRenderSurfaceHolder(String str, PreRenderSurfaceHolder preRenderSurfaceHolder) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.StrategyManager2.3
            final /* synthetic */ PreRenderSurfaceHolder val$holder;
            final /* synthetic */ String val$vid;

            public AnonymousClass3(String str2, PreRenderSurfaceHolder preRenderSurfaceHolder2) {
                str = str2;
                preRenderSurfaceHolder = preRenderSurfaceHolder2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (StrategyManager2.this.mStrategyPreRender != null) {
                    StrategyManager2.this.mStrategyPreRender.setPreRenderSurfaceHolder(str, preRenderSurfaceHolder);
                } else {
                    StrategyManager2.this.mPreRenderPendingRunnables.add(this);
                }
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void setPreloadTaskFactory(final PreloadTaskFactory preloadTaskFactory) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.Ooo0OƗOoo0OઘƗ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13252O0ooO0oo(this.f15046oOOoooOOoo, preloadTaskFactory);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public void setStrategySources(final List<StrategySource> list) {
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.OOOoźOOOoօź
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13244O0o00O0o00(this.f15013oOOoooOOoo, list);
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
        handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.OoOooƔOoOooғƔ
            @Override // java.lang.Runnable
            public final void run() {
                StrategyManager2.m13255oOooOoOooO(this.f15040oOOoooOOoo);
            }
        });
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    public int version() {
        return 2;
    }

    private StrategyManager2() {
        this.mStrategyCommon = new StrategyCommon();
        this.mSources = new ArrayList();
        this.mPlayIndex = -1;
        this.mEnableOptPreRenderOnSourceUpdate = false;
        this.mEnableReleasePreRenderEngineInstanceByLRU = false;
        this.mControlEngineRelease = true;
        this.mEnableStartPreRenderWithPreloadedCheck = true;
        this.mEnablePreRenderSurfaceHolder = false;
        this.mPreRenderPendingRunnables = new ArrayList();
    }

    @Override // com.ss.ttvideoengine.strategy.IStrategyManager
    @Nullable
    public TTVideoEngine getPreRenderEngine(String str) {
        StrategyPreRender2 strategyPreRender2 = this.mStrategyPreRender;
        if (strategyPreRender2 == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return strategyPreRender2.getPreRenderEngine(str);
    }
}
