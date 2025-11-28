package com.ss.ttvideoengine.strategy.preload;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.PreloaderVidSubtitleItem;
import com.ss.ttvideoengine.PreloaderVideoModelItem;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SubDesInfoModelProvider;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.source.DirectUrlSource;
import com.ss.ttvideoengine.source.Source;
import com.ss.ttvideoengine.source.VidPlayAuthTokenSource;
import com.ss.ttvideoengine.source.VideoModelSource;
import com.ss.ttvideoengine.strategy.StrategyManager2;
import com.ss.ttvideoengine.strategy.preload.PreloadSync2;
import com.ss.ttvideoengine.strategy.preload.PreloadTaskFactory;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class PreloadSync2 {
    private static final PreloadTaskFactory DEFAULT_FACTORY = new PreloadTaskFactory.Default();
    public static final int STATE_IDLE = 0;
    public static final int STATE_RESULT_CANCELED = 4;
    public static final int STATE_RESULT_ERROR = 3;
    public static final int STATE_RESULT_SUCCESS = 2;
    public static final int STATE_STARTED = 1;
    private static final String TAG = "Strategy Preload2";
    private boolean mAllSuccess;
    private boolean mDone;
    private final PreloadTaskFactory mFactory;
    private PreloadListener2 mListener;
    private final List<PreloadItem> mPendingList = new ArrayList();
    private final int mPreloadSizeInByte;
    private final Map<PreloadItem, Integer> mPreloadStateMap;
    private final List<PreloadItem> mPreloadingList;
    private final String mReason;
    private boolean mStopped;

    /* renamed from: com.ss.ttvideoengine.strategy.preload.PreloadSync2$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$ss$ttvideoengine$source$Source$Type;

        static {
            int[] iArr = new int[Source.Type.values().length];
            $SwitchMap$com$ss$ttvideoengine$source$Source$Type = iArr;
            try {
                iArr[Source.Type.DIRECT_URL_SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$source$Source$Type[Source.Type.VID_PLAY_AUTH_TOKEN_SOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$source$Source$Type[Source.Type.VIDEO_MODEL_SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class PreloadCallback implements IPreLoaderItemCallBackListener {
        private final PreloadItem mItem;
        private final InnerPreloadListener mPreloadListener;
        private final PreloaderVidItem mPreloaderVidItem;
        private final Resolution mResolution;

        public interface InnerPreloadListener {
            void onPreloadItemResult(PreloadItem preloadItem, int i);
        }

        public PreloadCallback(PreloadItem preloadItem, InnerPreloadListener innerPreloadListener) {
            this(preloadItem, innerPreloadListener, null, null);
        }

        @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
        public void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
            VideoModel videoModel;
            if (preLoaderItemCallBackInfo == null) {
                return;
            }
            int key = preLoaderItemCallBackInfo.getKey();
            if (key == 2) {
                StrategyManager2.instance().handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.preload.oOoooĚoOoooюĚ
                    @Override // java.lang.Runnable
                    public final void run() {
                        PreloadSync2.PreloadCallback preloadCallback = this.f15062oOOoooOOoo;
                        preloadCallback.mPreloadListener.onPreloadItemResult(preloadCallback.mItem, 2);
                    }
                });
                return;
            }
            if (key == 3) {
                StrategyManager2.instance().handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.preload.oOoOŞoOoO๓Ş
                    @Override // java.lang.Runnable
                    public final void run() {
                        PreloadSync2.PreloadCallback preloadCallback = this.f15058oOOoooOOoo;
                        preloadCallback.mPreloadListener.onPreloadItemResult(preloadCallback.mItem, 3);
                    }
                });
                return;
            }
            if (key != 4) {
                if (key != 5) {
                    return;
                }
                StrategyManager2.instance().handler().post(new Runnable() { // from class: com.ss.ttvideoengine.strategy.preload.oOOooşoOOooವş
                    @Override // java.lang.Runnable
                    public final void run() {
                        PreloadSync2.PreloadCallback preloadCallback = this.f15057oOOoooOOoo;
                        preloadCallback.mPreloadListener.onPreloadItemResult(preloadCallback.mItem, 4);
                    }
                });
            } else {
                PreloaderVidItem preloaderVidItem = this.mPreloaderVidItem;
                if (preloaderVidItem == null || (videoModel = preLoaderItemCallBackInfo.fetchVideoModel) == null) {
                    return;
                }
                preloaderVidItem.mResolution = TTVideoEngine.findDefaultResolution(videoModel, this.mResolution);
            }
        }

        public PreloadCallback(PreloadItem preloadItem, InnerPreloadListener innerPreloadListener, PreloaderVidItem preloaderVidItem, Resolution resolution) {
            this.mItem = preloadItem;
            this.mPreloadListener = innerPreloadListener;
            this.mPreloaderVidItem = preloaderVidItem;
            this.mResolution = resolution;
        }
    }

    public PreloadSync2(List<PreloadVideoItem> list, PreloadTaskFactory preloadTaskFactory, int i, String str) {
        ArrayList arrayList = new ArrayList();
        this.mPreloadingList = arrayList;
        this.mPreloadStateMap = new LinkedHashMap();
        initPendingList(list);
        this.mFactory = preloadTaskFactory == null ? DEFAULT_FACTORY : preloadTaskFactory;
        this.mPreloadSizeInByte = i * 1024;
        this.mReason = str;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.mPreloadStateMap.put((PreloadItem) it.next(), 0);
        }
    }

    private void cancel(String str) {
        VidPlayAuthTokenSource vidPlayAuthTokenSource;
        for (PreloadItem preloadItem : this.mPreloadingList) {
            TTVideoEngineLog.d(TAG, "preload cancel " + preloadItem + " " + str);
            this.mPreloadStateMap.put(preloadItem, 4);
            if (preloadItem instanceof PreloadVideoItem) {
                TTVideoEngine.cancelPreloadTaskByVideoId(((PreloadVideoItem) preloadItem).source.vid());
            } else if (preloadItem instanceof PreloadSubtitleItem) {
                DirectUrlSource directUrlSource = ((PreloadSubtitleItem) preloadItem).directUrlSource;
                if (directUrlSource != null) {
                    TTVideoEngine.cancelPreloadTaskByVideoId(directUrlSource.vid());
                }
            } else if ((preloadItem instanceof PreloadSubtitleVidItem) && (vidPlayAuthTokenSource = ((PreloadSubtitleVidItem) preloadItem).vidSource) != null) {
                TTVideoEngine.cancelPreloadTaskByVideoId(vidPlayAuthTokenSource.vid());
            }
        }
        this.mPendingList.clear();
    }

    private void initPendingList(List<PreloadVideoItem> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (PreloadVideoItem preloadVideoItem : list) {
            this.mPendingList.add(preloadVideoItem);
            StrategySource strategySource = preloadVideoItem.source;
            if (strategySource instanceof DirectUrlSource) {
                DirectUrlSource directUrlSource = (DirectUrlSource) strategySource;
                SubDesInfoModelProvider subDesInfoModelProviderSubtitleModel = directUrlSource.subtitleModel();
                if (subDesInfoModelProviderSubtitleModel != null && subDesInfoModelProviderSubtitleModel.subtitleCount() > 0) {
                    this.mPendingList.add(new PreloadSubtitleItem(preloadVideoItem, directUrlSource));
                }
            } else if (strategySource instanceof VidPlayAuthTokenSource) {
                VidPlayAuthTokenSource vidPlayAuthTokenSource = (VidPlayAuthTokenSource) strategySource;
                if (!TextUtils.isEmpty(vidPlayAuthTokenSource.subtitleAuthToken())) {
                    this.mPendingList.add(new PreloadSubtitleVidItem(preloadVideoItem, vidPlayAuthTokenSource));
                }
            }
        }
    }

    private boolean isAllInState(int i) {
        StrategyManager2.checkThread();
        Iterator<Map.Entry<PreloadItem, Integer>> it = this.mPreloadStateMap.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().intValue() != i) {
                return false;
            }
        }
        return true;
    }

    public static String mapState(int i) {
        if (i == 0) {
            return "idle";
        }
        if (i == 1) {
            return "started";
        }
        if (i == 2) {
            return "success";
        }
        if (i == 3) {
            return "error";
        }
        if (i != 4) {
            return null;
        }
        return "canceled";
    }

    private static void preload(PreloadItem preloadItem, long j, PreloadTaskFactory preloadTaskFactory, PreloadCallback.InnerPreloadListener innerPreloadListener) throws Throwable {
        if (!(preloadItem instanceof PreloadVideoItem)) {
            if (preloadItem instanceof PreloadSubtitleItem) {
                PreloaderURLItem preloaderURLItemCreateSubtitleUrlItem = preloadTaskFactory.createSubtitleUrlItem(((PreloadSubtitleItem) preloadItem).directUrlSource, Long.MAX_VALUE);
                if (preloaderURLItemCreateSubtitleUrlItem == null) {
                    innerPreloadListener.onPreloadItemResult(preloadItem, 3);
                    return;
                } else {
                    preloaderURLItemCreateSubtitleUrlItem.setCallBackListener(new PreloadCallback(preloadItem, innerPreloadListener));
                    TTVideoEngine.addTask(preloaderURLItemCreateSubtitleUrlItem);
                    return;
                }
            }
            if (preloadItem instanceof PreloadSubtitleVidItem) {
                PreloaderVidSubtitleItem preloaderVidSubtitleItemCreateSubtitleVidItem = preloadTaskFactory.createSubtitleVidItem(((PreloadSubtitleVidItem) preloadItem).vidSource, Long.MAX_VALUE);
                if (preloaderVidSubtitleItemCreateSubtitleVidItem == null) {
                    innerPreloadListener.onPreloadItemResult(preloadItem, 3);
                    return;
                } else {
                    preloaderVidSubtitleItemCreateSubtitleVidItem.setCallBackListener(new PreloadCallback(preloadItem, innerPreloadListener));
                    TTVideoEngine.addTask(preloaderVidSubtitleItemCreateSubtitleVidItem);
                    return;
                }
            }
            return;
        }
        PreloadVideoItem preloadVideoItem = (PreloadVideoItem) preloadItem;
        int i = AnonymousClass2.$SwitchMap$com$ss$ttvideoengine$source$Source$Type[preloadVideoItem.source.type().ordinal()];
        if (i == 1) {
            PreloaderURLItem preloaderURLItemCreateUrlItem = preloadTaskFactory.createUrlItem((DirectUrlSource) preloadVideoItem.source, j);
            preloaderURLItemCreateUrlItem.setCallBackListener(new PreloadCallback(preloadItem, innerPreloadListener));
            TTVideoEngine.addTask(preloaderURLItemCreateUrlItem);
        } else {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                PreloaderVideoModelItem preloaderVideoModelItemCreateVideoModelItem = preloadTaskFactory.createVideoModelItem((VideoModelSource) preloadVideoItem.source, j);
                preloaderVideoModelItemCreateVideoModelItem.setCallBackListener(new PreloadCallback(preloadItem, innerPreloadListener));
                TTVideoEngine.addTask(preloaderVideoModelItemCreateVideoModelItem);
                return;
            }
            VidPlayAuthTokenSource vidPlayAuthTokenSource = (VidPlayAuthTokenSource) preloadVideoItem.source;
            Resolution resolution = vidPlayAuthTokenSource.resolution();
            PreloaderVidItem preloaderVidItemCreateVidItem = preloadTaskFactory.createVidItem(vidPlayAuthTokenSource, j);
            preloaderVidItemCreateVidItem.setCallBackListener(new PreloadCallback(preloadItem, innerPreloadListener, preloaderVidItemCreateVidItem, resolution));
            TTVideoEngine.addTask(preloaderVidItemCreateVidItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void process() throws Throwable {
        if (this.mPendingList.isEmpty()) {
            if (!this.mPreloadingList.isEmpty() || this.mDone) {
                return;
            }
            this.mDone = true;
            this.mAllSuccess = isAllInState(2);
            TTVideoEngineLog.d(TAG, "preload done");
            PreloadListener2 preloadListener2 = this.mListener;
            if (preloadListener2 != null) {
                preloadListener2.onPreloadDone();
                return;
            }
            return;
        }
        PreloadItem preloadItemRemove = this.mPendingList.remove(0);
        if (preloadItemRemove == null) {
            process();
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        TTVideoEngineLog.d(TAG, "preload start " + preloadItemRemove + " " + this.mReason);
        this.mPreloadStateMap.put(preloadItemRemove, 1);
        this.mPreloadingList.add(preloadItemRemove);
        preload(preloadItemRemove, (long) this.mPreloadSizeInByte, this.mFactory, new PreloadCallback.InnerPreloadListener() { // from class: com.ss.ttvideoengine.strategy.preload.PreloadSync2.1
            @Override // com.ss.ttvideoengine.strategy.preload.PreloadSync2.PreloadCallback.InnerPreloadListener
            public void onPreloadItemResult(PreloadItem preloadItem, int i) throws Throwable {
                StrategyManager2.checkThread();
                TTVideoEngineLog.d(PreloadSync2.TAG, "preload result " + preloadItem + " " + PreloadSync2.mapState(i) + " time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                if (PreloadSync2.this.mPreloadingList.remove(preloadItem)) {
                    PreloadSync2.this.mPreloadStateMap.put(preloadItem, Integer.valueOf(i));
                    if (PreloadSync2.this.mListener != null && (preloadItem instanceof PreloadVideoItem)) {
                        PreloadSync2.this.mListener.onPreloadItemResult((PreloadVideoItem) preloadItem, i);
                    }
                }
                PreloadSync2.this.process();
            }
        });
    }

    public boolean isAllSuccess() {
        StrategyManager2.checkThread();
        return this.mAllSuccess;
    }

    public boolean isDone() {
        StrategyManager2.checkThread();
        return this.mDone;
    }

    public void setListener(PreloadListener2 preloadListener2) {
        StrategyManager2.checkThread();
        this.mListener = preloadListener2;
    }

    public void start() throws Throwable {
        StrategyManager2.checkThread();
        process();
    }

    public void stop(String str) throws Throwable {
        StrategyManager2.checkThread();
        if (this.mStopped) {
            return;
        }
        this.mStopped = true;
        cancel(str);
        process();
    }
}
