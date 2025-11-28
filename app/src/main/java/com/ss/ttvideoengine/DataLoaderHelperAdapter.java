package com.ss.ttvideoengine;

import android.text.TextUtils;
import com.bytedance.vcloud.cacheModule.CacheFileManager;
import com.bytedance.vcloud.cacheModule.CacheModule;
import com.bytedance.vcloud.cacheModule.CacheSettings;
import com.bytedance.vcloud.cacheModule.PlayTaskKeyManager;
import com.bytedance.vcloud.cacheModule.PlaylistDownloader;
import com.bytedance.vcloud.cacheModule.PlaylistDownloaderManager;
import com.bytedance.vcloud.cacheModule.PlaylistLoader;
import com.bytedance.vcloud.cacheModule.PlaylistLoaderManager;
import com.bytedance.vcloud.cacheModule.PreConnectTaskManager;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class DataLoaderHelperAdapter {
    private static final String TAG = "DataLoaderHelperAdapter";
    private PlaylistLoaderManager mPlaylistLoaderManager = null;
    private PlaylistDownloaderManager mPlaylistDownloaderManager = null;
    private boolean hlsProxyValid = false;

    public static class HlsProxyQueryParam {
        public String convertUrlOrder;
        public boolean enableInfoCallback;
        public String id;
        public String privateFFmpegProto;
        public String[] urlExpires;

        public String buildQuery() {
            StringBuilder sb = new StringBuilder();
            String[] strArr = this.urlExpires;
            if (strArr != null && strArr.length > 0) {
                StringBuilder sb2 = new StringBuilder();
                int length = this.urlExpires.length;
                for (int i = 0; i < length; i++) {
                    sb2.append(this.urlExpires[i]);
                    if (i != length - 1) {
                        sb2.append(",");
                    }
                }
                sb.append("expireTime=");
                sb.append((CharSequence) sb2);
                sb.append("&");
            }
            if (!TextUtils.isEmpty(this.id)) {
                sb.append("id=");
                sb.append(this.id);
                sb.append("&");
            }
            if (this.enableInfoCallback) {
                sb.append("enableInfoCallback=");
                sb.append("1");
                sb.append("&");
            }
            if (!TextUtils.isEmpty(this.privateFFmpegProto)) {
                sb.append("privateFFmpegProto=");
                sb.append(this.privateFFmpegProto);
                sb.append("&");
            }
            if (!TextUtils.isEmpty(this.convertUrlOrder)) {
                sb.append("convertUrlOrder=");
                sb.append(this.convertUrlOrder);
                sb.append("&");
            }
            return sb.length() == 0 ? "" : URLEncoder.encode(sb.substring(0, sb.length() - 1));
        }
    }

    private void initHlsDownloadManager() {
        PlaylistDownloaderManager playlistDownloaderManager = PlaylistDownloaderManager.getInstance();
        this.mPlaylistDownloaderManager = playlistDownloaderManager;
        playlistDownloaderManager.addLoaderListener(new PlaylistDownloader.IDownloadListener() { // from class: com.ss.ttvideoengine.DataLoaderHelperAdapter.2
            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onCancel(String str, String str2) throws JSONException, NumberFormatException, UnsupportedEncodingException {
                TTVideoEngineLog.i(DataLoaderHelperAdapter.TAG, "download onCancel, fileKey = " + str);
                AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
                aVMDLDataLoaderNotifyInfo.what = 22;
                aVMDLDataLoaderNotifyInfo.logInfo = str;
                DataLoaderHelper.getDataLoader().onNotify(aVMDLDataLoaderNotifyInfo);
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onCompleted(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                TTVideoEngineLog.d(DataLoaderHelperAdapter.TAG, "download onCompleted, info: what = " + aVMDLDataLoaderNotifyInfo.what + ", param = " + aVMDLDataLoaderNotifyInfo.parameter + ", loginfo = " + aVMDLDataLoaderNotifyInfo.logInfo);
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onError(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) throws JSONException, NumberFormatException, UnsupportedEncodingException {
                TTVideoEngineLog.d(DataLoaderHelperAdapter.TAG, "download onError, info: what = " + aVMDLDataLoaderNotifyInfo.what + ", param = " + aVMDLDataLoaderNotifyInfo.parameter + ", loginfo = " + aVMDLDataLoaderNotifyInfo.logInfo);
                DataLoaderHelper.getDataLoader().onNotify(aVMDLDataLoaderNotifyInfo);
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onProgress(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) throws JSONException, NumberFormatException, UnsupportedEncodingException {
                TTVideoEngineLog.d(DataLoaderHelperAdapter.TAG, "download onProgress, info: what = " + aVMDLDataLoaderNotifyInfo.what + ", param = " + aVMDLDataLoaderNotifyInfo.parameter + ", loginfo = " + aVMDLDataLoaderNotifyInfo.logInfo);
                DataLoaderHelper.getDataLoader().onNotify(aVMDLDataLoaderNotifyInfo);
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
            public void onStart(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
                TTVideoEngineLog.d(DataLoaderHelperAdapter.TAG, "download onStart, info: what = " + aVMDLDataLoaderNotifyInfo.what + ", param = " + aVMDLDataLoaderNotifyInfo.parameter + ", loginfo = " + aVMDLDataLoaderNotifyInfo.logInfo);
            }
        });
    }

    private void initHlsPreloadManager() {
        TTVideoEngineLog.i(TAG, "initHLSCacheModule()");
        PlaylistLoaderManager playlistLoaderManager = PlaylistLoaderManager.getInstance();
        this.mPlaylistLoaderManager = playlistLoaderManager;
        playlistLoaderManager.addLoaderListener(new PlaylistLoader.ILoaderListener() { // from class: com.ss.ttvideoengine.DataLoaderHelperAdapter.1
            @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
            public void onCancel(String str, String str2) {
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
            public void onCompleted(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) throws JSONException, NumberFormatException, UnsupportedEncodingException {
                DataLoaderHelper.getDataLoader().onNotify(aVMDLDataLoaderNotifyInfo);
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
            public void onError(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) throws JSONException, NumberFormatException, UnsupportedEncodingException {
                DataLoaderHelper.getDataLoader().onNotify(aVMDLDataLoaderNotifyInfo);
            }

            @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
            public void onStart(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) throws JSONException, NumberFormatException, UnsupportedEncodingException {
                DataLoaderHelper.getDataLoader().onNotify(aVMDLDataLoaderNotifyInfo);
            }
        });
    }

    public void cancelAll() {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager != null) {
            playlistLoaderManager.cancelAll();
        }
    }

    public boolean cancelDownload(String str) {
        PlaylistDownloaderManager playlistDownloaderManager = this.mPlaylistDownloaderManager;
        if (playlistDownloaderManager == null || !playlistDownloaderManager.isHlsDownloadKey(str)) {
            return false;
        }
        this.mPlaylistDownloaderManager.cancel(str);
        return true;
    }

    public boolean cancelPreload(String str) {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager == null || !playlistLoaderManager.isCacheKey(str)) {
            return false;
        }
        this.mPlaylistLoaderManager.cancel(str);
        return true;
    }

    public boolean convertHLSProxyUrl(StringBuffer stringBuffer) {
        if (!this.hlsProxyValid || !TTVideoEngineAdapter.isHlsProxyEnabled() || this.mPlaylistLoaderManager == null) {
            return false;
        }
        stringBuffer.append("hlsproxy://");
        return true;
    }

    public boolean downloadHlsSource(String str) {
        PlaylistDownloaderManager playlistDownloaderManager;
        if (!InfoWrapper.isHlsProxyEnable() || (playlistDownloaderManager = this.mPlaylistDownloaderManager) == null) {
            return false;
        }
        playlistDownloaderManager.downloadSource(str);
        return true;
    }

    public long getAllCacheSize() {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager != null) {
            return playlistLoaderManager.getAllCacheSize();
        }
        return 0L;
    }

    public long getCacheSize(String str) {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager != null) {
            return playlistLoaderManager.getCacheSize(str);
        }
        return 0L;
    }

    public DataLoaderHelper.DataLoaderCacheInfo getHLSCacheInfo(String str) {
        CacheFileManager.HLSCacheInfo hLSCacheInfo = CacheFileManager.getHLSCacheInfo(str);
        if (hLSCacheInfo == null) {
            return null;
        }
        if (hLSCacheInfo.subUrlsCount != 0) {
            DataLoaderHelper.DataLoaderCacheInfo dataLoaderCacheInfo_processCacheInfo = DataLoaderHelper._processCacheInfo(CacheFileManager.formatCacheInfoString(hLSCacheInfo));
            dataLoaderCacheInfo_processCacheInfo.mIsSizeInfoTrusted = true;
            return dataLoaderCacheInfo_processCacheInfo;
        }
        DataLoaderHelper.DataLoaderCacheInfo dataLoaderCacheInfo = new DataLoaderHelper.DataLoaderCacheInfo();
        dataLoaderCacheInfo.mLocalFilePath = hLSCacheInfo.filePath;
        dataLoaderCacheInfo.mCacheSizeFromZero = 0L;
        dataLoaderCacheInfo.mMediaSize = 0L;
        dataLoaderCacheInfo.mIsSizeInfoTrusted = false;
        return dataLoaderCacheInfo;
    }

    public void initHLSCacheModule() {
        initHlsPreloadManager();
        initHlsDownloadManager();
    }

    public boolean isHlsProxyValid() {
        return this.hlsProxyValid;
    }

    public boolean onDownloadCompleted(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        PlaylistDownloader.DownloadLogInfo downloadLogInfo;
        if (aVMDLDataLoaderNotifyInfo == null || aVMDLDataLoaderNotifyInfo.logInfo == null) {
            return false;
        }
        TTVideoEngineLog.d(TAG, "onDownloadCompleted, logInfo:" + aVMDLDataLoaderNotifyInfo.logInfo);
        if (this.mPlaylistDownloaderManager == null || (downloadLogInfo = PlaylistDownloader.parseDownloadLogInfo(aVMDLDataLoaderNotifyInfo.logInfo)) == null) {
            return false;
        }
        return this.mPlaylistDownloaderManager.onDownloadStatusChanged(downloadLogInfo.key, PlaylistDownloader.DownloadStatus.Completed, aVMDLDataLoaderNotifyInfo);
    }

    public boolean onDownloadFail(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        if (aVMDLDataLoaderNotifyInfo == null || aVMDLDataLoaderNotifyInfo.logInfo == null) {
            return false;
        }
        TTVideoEngineLog.d(TAG, "onDownloadFail, logInfo:" + aVMDLDataLoaderNotifyInfo.logInfo);
        String str = aVMDLDataLoaderNotifyInfo.logInfo;
        PlaylistDownloaderManager playlistDownloaderManager = this.mPlaylistDownloaderManager;
        if (playlistDownloaderManager == null) {
            return false;
        }
        return playlistDownloaderManager.onDownloadStatusChanged(str, PlaylistDownloader.DownloadStatus.Error, aVMDLDataLoaderNotifyInfo);
    }

    public boolean onDownloadProgress(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        PlaylistDownloader.DownloadLogInfo downloadLogInfo;
        if (aVMDLDataLoaderNotifyInfo == null || aVMDLDataLoaderNotifyInfo.logInfo == null) {
            return false;
        }
        TTVideoEngineLog.d(TAG, "onDownloadProgress, logInfo:" + aVMDLDataLoaderNotifyInfo.logInfo);
        if (this.mPlaylistDownloaderManager == null || (downloadLogInfo = PlaylistDownloader.parseDownloadLogInfo(aVMDLDataLoaderNotifyInfo.logInfo)) == null) {
            return false;
        }
        return this.mPlaylistDownloaderManager.onDownloadStatusChanged(downloadLogInfo.key, PlaylistDownloader.DownloadStatus.Progress, aVMDLDataLoaderNotifyInfo);
    }

    public boolean onLoaderCancel(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        if (aVMDLDataLoaderNotifyInfo != null && aVMDLDataLoaderNotifyInfo.logInfo != null) {
            TTVideoEngineLog.d(TAG, "onLoaderCancel : parameter = " + aVMDLDataLoaderNotifyInfo.parameter + ", info.what" + aVMDLDataLoaderNotifyInfo.what + " , log info: " + aVMDLDataLoaderNotifyInfo.logInfo);
            if (this.mPlaylistLoaderManager != null) {
                return this.mPlaylistLoaderManager.onPreloadStatusChanged(aVMDLDataLoaderNotifyInfo.logInfo.split(",")[0], PlaylistLoader.LoadStatus.Cancel, aVMDLDataLoaderNotifyInfo);
            }
        }
        return false;
    }

    public boolean onLoaderFail(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        PlaylistLoaderManager playlistLoaderManager;
        if (aVMDLDataLoaderNotifyInfo != null && aVMDLDataLoaderNotifyInfo.logInfo != null) {
            TTVideoEngineLog.d(TAG, "onLoaderFail : parameter = " + aVMDLDataLoaderNotifyInfo.parameter + ", info.what" + aVMDLDataLoaderNotifyInfo.what + " , log info: " + aVMDLDataLoaderNotifyInfo.logInfo);
            String str = aVMDLDataLoaderNotifyInfo.logInfo.split(",")[0];
            long j = aVMDLDataLoaderNotifyInfo.parameter;
            if (j == 2 && (playlistLoaderManager = this.mPlaylistLoaderManager) != null) {
                return playlistLoaderManager.onPreloadStatusChanged(str, PlaylistLoader.LoadStatus.Error, aVMDLDataLoaderNotifyInfo);
            }
            if (j == 4) {
                TTVideoEngineLog.d(TAG, "onLoaderFail : AVMDLTaskTypePreconnectTask fail：" + str);
                PreConnectTaskManager.getInstance().changeCurPreConnectTsKey(str);
            }
        }
        return false;
    }

    public boolean onLoaderOpen(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        if (aVMDLDataLoaderNotifyInfo != null && aVMDLDataLoaderNotifyInfo.logInfo != null) {
            TTVideoEngineLog.d(TAG, "onLoaderOpen : parameter = " + aVMDLDataLoaderNotifyInfo.parameter + ", info.what" + aVMDLDataLoaderNotifyInfo.what + " , log info: " + aVMDLDataLoaderNotifyInfo.logInfo);
            long j = aVMDLDataLoaderNotifyInfo.parameter;
            if (j == 2 && this.mPlaylistLoaderManager != null) {
                return this.mPlaylistLoaderManager.onPreloadStatusChanged(aVMDLDataLoaderNotifyInfo.logInfo.split(",")[0], PlaylistLoader.LoadStatus.Start, aVMDLDataLoaderNotifyInfo);
            }
            if (j == 1) {
                String str = aVMDLDataLoaderNotifyInfo.logInfo.split(",")[0];
                PlayTaskKeyManager.getInstance().onPlayTaskOpen(str);
                PreConnectTaskManager.getInstance().changeCurPlayTsKey(str);
            }
        }
        return false;
    }

    public boolean onLoaderProgress(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) throws NumberFormatException {
        long j;
        if (aVMDLDataLoaderNotifyInfo != null && aVMDLDataLoaderNotifyInfo.logInfo != null) {
            TTVideoEngineLog.d(TAG, "onLoaderProgress : parameter = " + aVMDLDataLoaderNotifyInfo.parameter + ", info.what" + aVMDLDataLoaderNotifyInfo.what + " , log info: " + aVMDLDataLoaderNotifyInfo.logInfo);
            String[] strArrSplit = aVMDLDataLoaderNotifyInfo.logInfo.split(",");
            String str = strArrSplit[2];
            long j2 = -1;
            try {
                j = Long.parseLong(strArrSplit[0]);
                try {
                    j2 = Long.parseLong(strArrSplit[1]);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                j = -1;
            }
            if (aVMDLDataLoaderNotifyInfo.what == 4 || (j > 0 && j == j2)) {
                long j3 = aVMDLDataLoaderNotifyInfo.parameter;
                if (j3 == 2 && this.mPlaylistLoaderManager != null) {
                    TTVideoEngineLog.d(TAG, "onLoaderProgress : AVMDLTaskTypePreloadTask completed：" + str);
                    return this.mPlaylistLoaderManager.onPreloadStatusChanged(str, PlaylistLoader.LoadStatus.Completed, aVMDLDataLoaderNotifyInfo);
                }
                if (j3 == 4) {
                    TTVideoEngineLog.d(TAG, "onLoaderProgress : AVMDLTaskTypePreconnectTask completed：" + str);
                    PreConnectTaskManager.getInstance().changeCurPreConnectTsKey(str);
                }
            }
        }
        return false;
    }

    public void onMDLStartComplete() {
        long longValue = AVMDLDataLoader.getInstance().getLongValue(AVMDLDataLoader.KeyIsGetUrlGenerator);
        if (longValue == -1 || longValue == 0) {
            this.hlsProxyValid = false;
        } else {
            this.hlsProxyValid = true;
            CacheModule.setProxyUrlGenerator(longValue);
        }
        TTVideoEngineLog.i(TAG, "MediaDataLoader start complete , urlGeneratorMethod = " + longValue + " hlsProxyValid: " + this.hlsProxyValid);
    }

    public boolean preloadHLSSource(String str, long j) {
        PlaylistLoaderManager playlistLoaderManager;
        if (!InfoWrapper.isHlsProxyEnable() || !this.hlsProxyValid || (playlistLoaderManager = this.mPlaylistLoaderManager) == null) {
            return false;
        }
        playlistLoaderManager.preloadSource(str, j);
        return true;
    }

    public void removeAllHLSCache() {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager != null) {
            playlistLoaderManager.clearAllPlaylistCache();
        }
    }

    public boolean removeCache(String str) {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager != null) {
            return playlistLoaderManager.removeFileCache(str);
        }
        return false;
    }

    public boolean removeCacheFile(String str) {
        PlaylistLoaderManager playlistLoaderManager = this.mPlaylistLoaderManager;
        if (playlistLoaderManager == null || !playlistLoaderManager.isCacheKey(str)) {
            return false;
        }
        this.mPlaylistLoaderManager.removeFileCache(str);
        return true;
    }

    public boolean removeDownloadFile(String str) {
        PlaylistDownloaderManager playlistDownloaderManager = this.mPlaylistDownloaderManager;
        if (playlistDownloaderManager == null || !playlistDownloaderManager.isHlsDownloadKey(str)) {
            return false;
        }
        this.mPlaylistDownloaderManager.removeDownloadFile(str);
        return true;
    }

    public void setEnablePreloadAllTs(int i) {
        TTVideoEngineLog.i(TAG, "set setEnablePreloadAllTs:" + i);
        CacheSettings.getInstance().setStringOption(CacheSettings.OptionKey.ENABLE_PRELOAD_ALL_TS, i == 1 ? "1" : "0");
    }

    public void setEnablePreloadFirstTs(int i) {
        TTVideoEngineLog.i(TAG, "set setEnablePreloadFirstTs:" + i);
        CacheSettings.getInstance().setStringOption(CacheSettings.OptionKey.ENABLE_PRELOAD_FIRST_TS, i == 1 ? "1" : "0");
    }

    public void setHLSCacheDir(String str) {
        TTVideoEngineLog.i(TAG, "set CacheDir:" + str);
        CacheSettings.getInstance().setStringOption(CacheSettings.OptionKey.CACHE_DIR, str);
    }

    public void setHLSDownloadDir(String str) {
        TTVideoEngineLog.i(TAG, "set DownloadDir:" + str);
        CacheSettings.getInstance().setStringOption(CacheSettings.OptionKey.DOWNLOAD_DIR, str);
    }
}
