package com.ss.ttvideoengine;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.VideoModelCache;
import com.ss.ttvideoengine.cache.SubMDLCacheKeyGenerator;
import com.ss.ttvideoengine.fetcher.FetcherApiHelper;
import com.ss.ttvideoengine.fetcher.SubInfoFetcher;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.source.VidPlayAuthTokenSource;
import com.ss.ttvideoengine.subtitle.SubtitleApiHelper;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.thinkup.expressad.om.o.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes7.dex */
public class PreloaderVidSubtitleItem {
    private final String key;
    private final Listener mCallBackListener;
    private PreloaderVidSubtitleItemFetchListener mFetchEndListener;
    private final Logger mLogger;
    private TTVNetClient mNetClient;
    private int mPlayIndexGap;
    private VideoInfoFetcher mPlayInfoApi;
    private int mPriorityLevel;
    private Resolution mResolution;
    private String mSubTag;
    private int mSubtitleId;
    public String mSubtitleIds;
    private SubInfoFetcher mSubtitleInfoApi;
    private String mTag;
    private final long preloadSize;
    private final VidPlayAuthTokenSource vidSource;
    private MDLCacheKeyGenerator mKeyGenerator = new SubMDLCacheKeyGenerator();
    private final String TAG = "PreloaderVidSubtitleItem@" + Integer.toHexString(hashCode());

    public static class Listener implements IPreLoaderItemCallBackListener {
        private IPreLoaderItemCallBackListener mListener;
        private final WeakReference<PreloaderVidSubtitleItem> mRef;

        private static void notifyEnd(PreloaderVidSubtitleItem preloaderVidSubtitleItem, String str) {
            if (preloaderVidSubtitleItem.mLogger.mdlPreloadStartT > 0) {
                preloaderVidSubtitleItem.mLogger.mdlPreloadEndT = System.currentTimeMillis();
                preloaderVidSubtitleItem.log("mdlPreload", str + " time:" + preloaderVidSubtitleItem.mLogger.mdlPreloadTime());
            }
            preloaderVidSubtitleItem.mLogger.endT = System.currentTimeMillis();
            preloaderVidSubtitleItem.log("end", str + " time:" + preloaderVidSubtitleItem.mLogger.time());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setListener(IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener) {
            this.mListener = iPreLoaderItemCallBackListener;
        }

        @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
        public void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
            PreloaderVidSubtitleItem preloaderVidSubtitleItem = this.mRef.get();
            if (preloaderVidSubtitleItem == null) {
                return;
            }
            int key = preLoaderItemCallBackInfo.getKey();
            if (key == 2) {
                notifyEnd(preloaderVidSubtitleItem, "success");
            } else if (key == 3) {
                notifyEnd(preloaderVidSubtitleItem, "failed");
            } else if (key == 5) {
                notifyEnd(preloaderVidSubtitleItem, m.nnmm);
            }
            IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener = this.mListener;
            if (iPreLoaderItemCallBackListener != null) {
                iPreLoaderItemCallBackListener.preloadItemInfo(preLoaderItemCallBackInfo);
            }
        }

        private Listener(PreloaderVidSubtitleItem preloaderVidSubtitleItem) {
            this.mRef = new WeakReference<>(preloaderVidSubtitleItem);
        }
    }

    public static class Logger {
        long cancelT;
        long endT;
        long mdlPreloadEndT;
        long mdlPreloadStartT;
        long playInfoEndT;
        long playInfoStartT;
        long startT;
        long subInfoEndT;
        long subInfoStartT;

        private Logger() {
        }

        public long fetchPlayInfoTime() {
            return this.playInfoEndT - this.playInfoStartT;
        }

        public long fetchSubInfoTime() {
            return this.subInfoEndT - this.subInfoStartT;
        }

        public long mdlPreloadTime() {
            return this.mdlPreloadEndT - this.mdlPreloadStartT;
        }

        public long time() {
            return this.endT - this.startT;
        }
    }

    public static class PlayInfoListener implements VideoInfoFetcher.FetcherListener {
        private final DataLoaderHelper.DataLoaderTaskItem mItem;

        public PlayInfoListener(DataLoaderHelper.DataLoaderTaskItem dataLoaderTaskItem) {
            this.mItem = dataLoaderTaskItem;
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onCompletion(VideoModel videoModel, Error error) {
            PreloaderVidSubtitleItem preloaderVidSubtitleItem = this.mItem.mVidSubtitleItem;
            if (preloaderVidSubtitleItem == null) {
                return;
            }
            if (videoModel != null) {
                preloaderVidSubtitleItem.notifyFetchPlayInfoSuccess(videoModel);
                VideoInfo videoInfoFindVideoInfo = preloaderVidSubtitleItem.findVideoInfo(videoModel);
                preloaderVidSubtitleItem.fetchSubInfo(videoInfoFindVideoInfo == null ? null : videoInfoFindVideoInfo.getValueStr(28), preloaderVidSubtitleItem.mSubtitleIds, this.mItem);
            } else {
                if (error == null) {
                    error = new Error(Error.DataLoaderPreload, Error.VideoModelExtractError, "videoModel == null && error == null");
                }
                preloaderVidSubtitleItem.notifyFetchPlayInfoError(this.mItem, error);
            }
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onLog(String str) {
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onRetry(Error error) {
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onStatusException(int i, String str) {
            PreloaderVidSubtitleItem preloaderVidSubtitleItem = this.mItem.mVidSubtitleItem;
            if (preloaderVidSubtitleItem == null) {
                return;
            }
            preloaderVidSubtitleItem.notifyFetchPlayInfoError(this.mItem, new Error(Error.DataLoaderPreload, Error.VideoInfoStatusInvalid, i, str));
        }
    }

    public static class SubtitleInfoListener implements SubInfoFetcher.FetcherListener {
        private final DataLoaderHelper.DataLoaderTaskItem mItem;

        public SubtitleInfoListener(DataLoaderHelper.DataLoaderTaskItem dataLoaderTaskItem) {
            this.mItem = dataLoaderTaskItem;
        }

        @Override // com.ss.ttvideoengine.fetcher.SubInfoFetcher.FetcherListener
        public void onCompletion(SubInfoFetcher.SubResult subResult, Error error) {
            PreloaderVidSubtitleItem preloaderVidSubtitleItem = this.mItem.mVidSubtitleItem;
            if (preloaderVidSubtitleItem == null) {
                return;
            }
            if (subResult == null) {
                if (error == null) {
                    error = new Error(Error.DataLoaderPreload, Error.SubResultEmpty, "subJsonModel == null && error == null");
                }
                preloaderVidSubtitleItem.notifyFetchSubtitleInfoError(this.mItem, error);
                return;
            }
            SubDesInfoModel subDesInfoModel = new SubDesInfoModel(subResult.jsonObject);
            preloaderVidSubtitleItem.notifyFetchSubtitleSuccess(subResult, subDesInfoModel);
            SubModelProvider subModelProviderFindSubInfo = preloaderVidSubtitleItem.findSubInfo(subDesInfoModel);
            if (subModelProviderFindSubInfo == null) {
                preloaderVidSubtitleItem.notifyPreloadError(this.mItem, 5, new Error(Error.DataLoaderPreload, Error.SubResultEmpty, "can't find subtitle in subtitleModel."));
            } else {
                preloaderVidSubtitleItem.mdlPreload(this.mItem, subModelProviderFindSubInfo);
            }
        }

        @Override // com.ss.ttvideoengine.fetcher.SubInfoFetcher.FetcherListener
        public void onLog(String str) {
        }
    }

    public PreloaderVidSubtitleItem(VidPlayAuthTokenSource vidPlayAuthTokenSource, long j) {
        this.vidSource = vidPlayAuthTokenSource;
        this.preloadSize = j;
        this.key = vidPlayAuthTokenSource.vid() + "_vid_subtitle";
        this.mCallBackListener = new Listener();
        this.mLogger = new Logger();
    }

    private void fetchPlayInfo(DataLoaderHelper.DataLoaderTaskItem dataLoaderTaskItem) {
        log("fetchPlayInfo", "start");
        this.mLogger.playInfoStartT = System.currentTimeMillis();
        String strVid = this.vidSource.vid();
        String strPlayAuthToken = this.vidSource.playAuthToken();
        String strEncodeType = this.vidSource.encodeType();
        PlayInfoListener playInfoListener = new PlayInfoListener(dataLoaderTaskItem);
        FetcherApiHelper fetcherApiHelper = new FetcherApiHelper(strPlayAuthToken, strEncodeType);
        String aPIString = fetcherApiHelper.getAPIString();
        VideoModelCache.VideoModelCacheInfo videoModelCacheInfo = VideoModelCache.getInstance().get(strVid, aPIString);
        if (videoModelCacheInfo != null && videoModelCacheInfo.model != null && !videoModelCacheInfo.isExpired) {
            log("fetchPlayInfo", "hintCache " + videoModelCacheInfo.model);
            playInfoListener.onCompletion(videoModelCacheInfo.model, null);
            return;
        }
        VideoInfoFetcher videoInfoFetcher = new VideoInfoFetcher(DataLoaderHelper.getDataLoader().getContext(), getNetClient());
        videoInfoFetcher.setUseVideoModelCache(true);
        videoInfoFetcher.setListener(playInfoListener);
        videoInfoFetcher.setVideoID(strVid);
        videoInfoFetcher.fetchInfo(aPIString, null, fetcherApiHelper.getApiVersion());
        synchronized (this) {
            this.mPlayInfoApi = videoInfoFetcher;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchSubInfo(String str, String str2, DataLoaderHelper.DataLoaderTaskItem dataLoaderTaskItem) {
        log("fetchSubInfo", "start fileId:" + str + " subIds:" + str2);
        this.mLogger.subInfoStartT = System.currentTimeMillis();
        String strGenerateSubtitleAPIUrl = SubtitleApiHelper.generateSubtitleAPIUrl(this.vidSource.subtitleAuthToken(), str, str2);
        SubInfoFetcher subInfoFetcher = new SubInfoFetcher(DataLoaderHelper.getDataLoader().getContext(), getNetClient());
        subInfoFetcher.setUseCacheEnabled(true);
        subInfoFetcher.setListener(new SubtitleInfoListener(dataLoaderTaskItem));
        subInfoFetcher.fetchInfo(strGenerateSubtitleAPIUrl);
        synchronized (this) {
            this.mSubtitleInfoApi = subInfoFetcher;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public SubModelProvider findSubInfo(@NonNull SubDesInfoModel subDesInfoModel) {
        ArrayList<SubModelProvider> subModelList = subDesInfoModel.getSubModelList();
        for (SubModelProvider subModelProvider : subModelList) {
            if (subModelProvider.getSubId() == this.mSubtitleId) {
                return subModelProvider;
            }
        }
        if (subModelList.isEmpty()) {
            return null;
        }
        return subModelList.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public VideoInfo findVideoInfo(@NonNull VideoModel videoModel) {
        Resolution resolution = this.mResolution;
        if (resolution == null) {
            resolution = this.vidSource.resolution();
        }
        Resolution resolutionFindDefaultResolution = TTVideoEngine.findDefaultResolution(videoModel, resolution);
        VideoInfo videoInfo = videoModel.getVideoInfo(resolutionFindDefaultResolution, false);
        log("findVideoInfo", this.vidSource.resolution() + " -> " + resolutionFindDefaultResolution + " " + videoInfo);
        return videoInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(String str, String str2) {
        TTVideoEngineLog.d(this.TAG, "[" + this.vidSource.vid() + "] -> " + str + " -> " + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mdlPreload(DataLoaderHelper.DataLoaderTaskItem dataLoaderTaskItem, SubModelProvider subModelProvider) {
        this.mLogger.mdlPreloadStartT = System.currentTimeMillis();
        dataLoaderTaskItem.subtitleUrls = new String[]{subModelProvider.getUrlString()};
        if (TextUtils.isEmpty(subModelProvider.getCacheKey())) {
            dataLoaderTaskItem.subtitleCacheKey = this.mKeyGenerator.generateCacheKey(subModelProvider.getUrlString());
        } else {
            dataLoaderTaskItem.subtitleCacheKey = subModelProvider.getCacheKey();
        }
        log("mdlPreload", "start cacheKey:" + dataLoaderTaskItem.subtitleCacheKey + " urls:" + Arrays.toString(dataLoaderTaskItem.subtitleUrls));
        dataLoaderTaskItem.removeVidPlaceholderTrack();
        dataLoaderTaskItem.mListener.taskFinished(dataLoaderTaskItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFetchPlayInfoError(DataLoaderHelper.DataLoaderTaskItem dataLoaderTaskItem, Error error) {
        this.mLogger.playInfoEndT = System.currentTimeMillis();
        log("fetchPlayInfo", "error " + error + " time " + this.mLogger.fetchPlayInfoTime());
        PreloaderVidSubtitleItemFetchListener preloaderVidSubtitleItemFetchListener = this.mFetchEndListener;
        if (preloaderVidSubtitleItemFetchListener != null) {
            preloaderVidSubtitleItemFetchListener.onGetPlayInfoResult(null, error);
        }
        notifyPreloadError(dataLoaderTaskItem, 1, error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFetchPlayInfoSuccess(VideoModel videoModel) {
        this.mLogger.playInfoEndT = System.currentTimeMillis();
        log("fetchPlayInfo", "success " + videoModel + " time " + this.mLogger.fetchPlayInfoTime());
        if (this.mCallBackListener != null) {
            PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(4);
            preLoaderItemCallBackInfo.fetchVideoModel = videoModel;
            this.mCallBackListener.preloadItemInfo(preLoaderItemCallBackInfo);
        }
        PreloaderVidSubtitleItemFetchListener preloaderVidSubtitleItemFetchListener = this.mFetchEndListener;
        if (preloaderVidSubtitleItemFetchListener != null) {
            preloaderVidSubtitleItemFetchListener.onGetPlayInfoResult(videoModel, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFetchSubtitleInfoError(DataLoaderHelper.DataLoaderTaskItem dataLoaderTaskItem, Error error) {
        this.mLogger.subInfoEndT = System.currentTimeMillis();
        log("fetchSubInfo", "error " + error + " costTime " + this.mLogger.fetchSubInfoTime());
        PreloaderVidSubtitleItemFetchListener preloaderVidSubtitleItemFetchListener = this.mFetchEndListener;
        if (preloaderVidSubtitleItemFetchListener != null) {
            preloaderVidSubtitleItemFetchListener.onGetSubtitleInfoResult(null, error);
        }
        notifyPreloadError(dataLoaderTaskItem, 5, error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFetchSubtitleSuccess(SubInfoFetcher.SubResult subResult, SubDesInfoModel subDesInfoModel) {
        this.mLogger.subInfoEndT = System.currentTimeMillis();
        log("fetchSubInfo", "success " + subResult + " costTime " + this.mLogger.fetchSubInfoTime());
        if (this.mCallBackListener != null) {
            PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(10);
            preLoaderItemCallBackInfo.fetchSubtitleModel = subDesInfoModel;
            this.mCallBackListener.preloadItemInfo(preLoaderItemCallBackInfo);
        }
        PreloaderVidSubtitleItemFetchListener preloaderVidSubtitleItemFetchListener = this.mFetchEndListener;
        if (preloaderVidSubtitleItemFetchListener != null) {
            preloaderVidSubtitleItemFetchListener.onGetSubtitleInfoResult(subDesInfoModel, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyPreloadError(DataLoaderHelper.DataLoaderTaskItem dataLoaderTaskItem, int i, Error error) {
        log("preload", "error " + error);
        dataLoaderTaskItem.mResponseError = error;
        DataLoaderHelper dataLoader = DataLoaderHelper.getDataLoader();
        dataLoaderTaskItem.mListener.taskFinished(dataLoaderTaskItem);
        if (dataLoader != null) {
            dataLoader.getListener().dataLoaderError(dataLoaderTaskItem.mVideoId, i, error);
        }
        if (dataLoaderTaskItem.getCallBackListener() != null) {
            PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(3);
            preLoaderItemCallBackInfo.preloadError = error;
            dataLoaderTaskItem.getCallBackListener().preloadItemInfo(preLoaderItemCallBackInfo);
        }
    }

    public void cancel() {
        log(m.nnmm, "");
        Logger logger = this.mLogger;
        if (logger.cancelT < 0) {
            logger.cancelT = System.currentTimeMillis();
        }
        synchronized (this) {
            try {
                VideoInfoFetcher videoInfoFetcher = this.mPlayInfoApi;
                if (videoInfoFetcher != null) {
                    videoInfoFetcher.cancel();
                    this.mPlayInfoApi = null;
                }
                SubInfoFetcher subInfoFetcher = this.mSubtitleInfoApi;
                if (subInfoFetcher != null) {
                    subInfoFetcher.cancel();
                    this.mSubtitleInfoApi = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public IPreLoaderItemCallBackListener getCallBackListener() {
        return this.mCallBackListener;
    }

    public PreloaderVidSubtitleItemFetchListener getFetchEndListener() {
        return this.mFetchEndListener;
    }

    public String getKey() {
        return this.key;
    }

    public TTVNetClient getNetClient() {
        TTVNetClient tTVNetClient = this.mNetClient;
        if (tTVNetClient != null) {
            return tTVNetClient;
        }
        TTVNetClient tTVNetClient2 = TTVideoEngineConfig.gNetClient;
        if (tTVNetClient2 != null) {
            return tTVNetClient2;
        }
        return null;
    }

    public int getPlayIndexGap() {
        return this.mPlayIndexGap;
    }

    public long getPreloadSize() {
        return this.preloadSize;
    }

    public int getPriorityLevel() {
        return this.mPriorityLevel;
    }

    public Resolution getResolution() {
        return this.mResolution;
    }

    public String getSubTag() {
        return this.mSubTag;
    }

    public int getSubtitleId() {
        return this.mSubtitleId;
    }

    public String getSubtitleIds() {
        return this.mSubtitleIds;
    }

    public String getTag() {
        return this.mTag;
    }

    public String getVideoId() {
        return this.vidSource.vid();
    }

    public void setCallBackListener(IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener) {
        this.mCallBackListener.setListener(iPreLoaderItemCallBackListener);
    }

    public void setFetchEndListener(PreloaderVidSubtitleItemFetchListener preloaderVidSubtitleItemFetchListener) {
        this.mFetchEndListener = preloaderVidSubtitleItemFetchListener;
    }

    public void setMDLCacheKeyGeneratorForSubModel(MDLCacheKeyGenerator mDLCacheKeyGenerator) {
        this.mKeyGenerator = mDLCacheKeyGenerator;
    }

    public void setNetworkClient(TTVNetClient tTVNetClient) {
        this.mNetClient = tTVNetClient;
    }

    public void setPlayIndexGap(int i) {
        this.mPlayIndexGap = i;
    }

    public void setPriorityLevel(int i) {
        this.mPriorityLevel = i;
    }

    public void setResolution(Resolution resolution) {
        this.mResolution = resolution;
    }

    public void setSubTag(String str) {
        this.mSubTag = str;
    }

    public void setSubtitleId(int i) {
        this.mSubtitleId = i;
    }

    public void setSubtitleIds(String str) {
        this.mSubtitleIds = str;
    }

    public void setTag(String str) {
        this.mTag = str;
    }

    public void start(DataLoaderHelper.DataLoaderTaskItem dataLoaderTaskItem) {
        log("start", "");
        this.mLogger.startT = System.currentTimeMillis();
        fetchPlayInfo(dataLoaderTaskItem);
    }
}
