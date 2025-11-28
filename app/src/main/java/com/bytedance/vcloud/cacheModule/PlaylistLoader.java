package com.bytedance.vcloud.cacheModule;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.vcloud.cacheModule.CacheFileManager;
import com.bytedance.vcloud.cacheModule.CacheSettings;
import com.bytedance.vcloud.cacheModule.PlaylistLoaderItem;
import com.bytedance.vcloud.cacheModule.info.MasterPlaylist;
import com.bytedance.vcloud.cacheModule.utils.CmLog;
import com.bytedance.vcloud.cacheModule.utils.UriUtils;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes4.dex */
public class PlaylistLoader {
    private static final String TAG;
    private static final int WHAT_PRELOAD_CMD_CANCEL = 10002;
    private static final int WHAT_PRELOAD_CMD_NEXT = 10001;
    private static final int WHAT_PRELOAD_CMD_START = 10000;
    private static final int WHAT_PRELOAD_STATUS_CANCEL = 11001;
    public static final int WHAT_PRELOAD_STATUS_CHANGED = 12000;
    private static final int WHAT_PRELOAD_STATUS_COMPLETED = 11002;
    private static final int WHAT_PRELOAD_STATUS_ERROR = 11003;
    private static final int WHAT_PRELOAD_STATUS_START = 11000;
    private String mCacheDir;
    private volatile boolean mCanceled;
    private String mCurrentFileKey;
    private Object mCurrentFileKeyLock;
    private String mCustomHeaderEncoded;
    private String mId;
    private ILoaderListener mListener;
    private LoadStatus mLoadStatus;
    private PlaylistLoaderItem mM3u8FileLoader;
    private PlaylistLoader mMasterUrlLoader;
    private Object mMasterUrlLoaderLock;
    private String mMdlProxyUrl;
    private OnMasterPlaylistListener mOnMasterPlaylistListener;
    private PlaylistLoader mParentLoader;
    private String mPlaylistFileKey;
    private String mPlaylistRawKey;
    private PlaylistLoaderItem.PlayListType mPlaylistType;
    private Handler mPreloadHandler;
    private HandlerThread mPreloadThread;
    private long mPreloadedSize;
    private Handler mStatusListenerHandler;
    private List<PreloadUrlInfoV2> mSubPreloadUrls;
    private long mTargetPreloadSize;

    public interface ILoaderListener {
        void onCancel(String str, String str2);

        void onCompleted(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo);

        void onError(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo);

        void onStart(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo);
    }

    public enum LoadStatus {
        Unknown,
        Start,
        Cancel,
        Completed,
        Error;

        public static LoadStatus covertCode(int i) {
            LoadStatus loadStatus = Start;
            if (i == loadStatus.ordinal()) {
                return loadStatus;
            }
            LoadStatus loadStatus2 = Cancel;
            if (i == loadStatus2.ordinal()) {
                return loadStatus2;
            }
            LoadStatus loadStatus3 = Completed;
            if (i == loadStatus3.ordinal()) {
                return loadStatus3;
            }
            LoadStatus loadStatus4 = Error;
            return i == loadStatus4.ordinal() ? loadStatus4 : Unknown;
        }
    }

    public static class OnMasterPlaylistListener {
        private Version mVer;

        public enum Version {
            v1,
            v2
        }

        @Deprecated
        public OnMasterPlaylistListener() {
            this(Version.v1);
        }

        @Deprecated
        public List<PreloadUrlInfo> onSelectPreloadUrls(MasterPlaylist masterPlaylist) {
            return null;
        }

        public List<PreloadUrlInfoV2> onSelectPreloadUrlsV2(MasterPlaylist masterPlaylist) {
            return null;
        }

        public OnMasterPlaylistListener(Version version) {
            Version version2 = Version.v1;
            this.mVer = version;
        }
    }

    public static class PreloadUrlInfo {
        public String mUrl = null;
        public Integer mPreloadSize = null;

        public String toString() {
            return "PreloadUrlInfo{mUrl='" + this.mUrl + "', mPreloadSize=" + this.mPreloadSize + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static class PreloadUrlInfoV2 {
        public String mUrl = null;
        public Long mPreloadSize = null;

        public String toString() {
            return "PreloadUrlInfoV2{mUrl='" + this.mUrl + "', mPreloadSize=" + this.mPreloadSize + AbstractJsonLexerKt.END_OBJ;
        }
    }

    static {
        CacheModuleLoader.loadLibrary();
        TAG = PlaylistLoader.class.getSimpleName();
    }

    public PlaylistLoader(String str, long j) {
        this(str, j, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callCancelListener(String str, String str2) {
        this.mListener.onCancel(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callCompleteListener(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        this.mListener.onCompleted(str, aVMDLDataLoaderNotifyInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callErrorListener(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        this.mListener.onError(str, aVMDLDataLoaderNotifyInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callStartListener(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        this.mListener.onStart(str, aVMDLDataLoaderNotifyInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void cancelPreload() {
        try {
            if (this.mCurrentFileKey != null) {
                CmLog.d(TAG, "cancel ts.. mCurrentFileKey:" + this.mCurrentFileKey);
                AVMDLDataLoader.getInstance().cancel(this.mCurrentFileKey);
            }
            PlaylistLoaderItem playlistLoaderItem = this.mM3u8FileLoader;
            if (playlistLoaderItem != null) {
                playlistLoaderItem.release();
                this.mM3u8FileLoader = null;
            }
            synchronized (this.mMasterUrlLoaderLock) {
                try {
                    PlaylistLoader playlistLoader = this.mMasterUrlLoader;
                    if (playlistLoader != null) {
                        playlistLoader.release();
                        this.mMasterUrlLoader = null;
                    }
                } finally {
                }
            }
            changeStatusToCancel();
        } catch (Throwable th) {
            throw th;
        }
    }

    private void changeStatusToCancel() {
        this.mLoadStatus = LoadStatus.Cancel;
        Handler handler = this.mStatusListenerHandler;
        if (handler != null) {
            this.mStatusListenerHandler.sendMessage(handler.obtainMessage(11001));
        }
    }

    @SuppressLint({"DefaultLocale"})
    private synchronized void changeStatusToCompleted() {
        try {
            this.mLoadStatus = LoadStatus.Completed;
            AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
            aVMDLDataLoaderNotifyInfo.what = 4;
            aVMDLDataLoaderNotifyInfo.parameter = 2L;
            aVMDLDataLoaderNotifyInfo.logInfo = String.format("%d,%d,%s,%s", Long.valueOf(CacheFileManager.getCacheSize(this.mPlaylistFileKey, CacheFileManager.CacheFileType.Preload)), -1, this.mPlaylistFileKey, getCacheDir() + "/" + this.mPlaylistFileKey + ".plc");
            PlaylistLoaderItem playlistLoaderItem = this.mM3u8FileLoader;
            if (playlistLoaderItem != null) {
                playlistLoaderItem.release();
                this.mM3u8FileLoader = null;
            }
            synchronized (this.mMasterUrlLoaderLock) {
                try {
                    PlaylistLoader playlistLoader = this.mMasterUrlLoader;
                    if (playlistLoader != null) {
                        playlistLoader.release();
                        this.mMasterUrlLoader = null;
                    }
                } finally {
                }
            }
            Handler handler = this.mStatusListenerHandler;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(11002);
                messageObtainMessage.obj = aVMDLDataLoaderNotifyInfo;
                this.mStatusListenerHandler.sendMessage(messageObtainMessage);
            } else {
                callCompleteListener(this.mMdlProxyUrl, aVMDLDataLoaderNotifyInfo);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void changeStatusToError(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        try {
            this.mLoadStatus = LoadStatus.Error;
            aVMDLDataLoaderNotifyInfo.parameter = 2L;
            aVMDLDataLoaderNotifyInfo.logInfo = TextUtils.isEmpty(this.mPlaylistFileKey) ? this.mMdlProxyUrl : this.mPlaylistFileKey;
            PlaylistLoaderItem playlistLoaderItem = this.mM3u8FileLoader;
            if (playlistLoaderItem != null) {
                playlistLoaderItem.release();
                this.mM3u8FileLoader = null;
            }
            synchronized (this.mMasterUrlLoaderLock) {
                try {
                    PlaylistLoader playlistLoader = this.mMasterUrlLoader;
                    if (playlistLoader != null) {
                        playlistLoader.release();
                        this.mMasterUrlLoader = null;
                    }
                } finally {
                }
            }
            Handler handler = this.mStatusListenerHandler;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(11003);
                messageObtainMessage.obj = aVMDLDataLoaderNotifyInfo;
                this.mStatusListenerHandler.sendMessage(messageObtainMessage);
            } else {
                callErrorListener(this.mMdlProxyUrl, aVMDLDataLoaderNotifyInfo);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void changeStatusToStart() {
        this.mLoadStatus = LoadStatus.Start;
        Handler handler = this.mStatusListenerHandler;
        if (handler == null) {
            callStartListener(this.mMdlProxyUrl, null);
            return;
        }
        Message messageObtainMessage = handler.obtainMessage(11000);
        messageObtainMessage.obj = null;
        this.mStatusListenerHandler.sendMessage(messageObtainMessage);
    }

    private String getCacheDir() {
        if (TextUtils.isEmpty(this.mCacheDir)) {
            this.mCacheDir = CacheSettings.getInstance().getStringOption(CacheSettings.OptionKey.CACHE_DIR);
        }
        return this.mCacheDir;
    }

    private void initPreloadCmdHandler() {
        HandlerThread handlerThread = new HandlerThread("playlistPreloader");
        this.mPreloadThread = handlerThread;
        handlerThread.start();
        this.mPreloadHandler = new Handler(this.mPreloadThread.getLooper()) { // from class: com.bytedance.vcloud.cacheModule.PlaylistLoader.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 10000) {
                    PlaylistLoader playlistLoader = PlaylistLoader.this;
                    playlistLoader.preloadM3u8File(playlistLoader.mMdlProxyUrl);
                } else if (i == 10001) {
                    PlaylistLoader.this.preLoadNextUrl();
                } else if (i == 10002) {
                    PlaylistLoader.this.cancelPreload();
                } else if (i == 12000) {
                    Bundle data = message.getData();
                    PlaylistLoader.this.processStatusChangeInner(data.getString("fileKey", null), LoadStatus.covertCode(data.getInt("status", 0)), (AVMDLDataLoaderNotifyInfo) message.obj);
                }
                super.handleMessage(message);
            }
        };
    }

    private void initStatusListenerHandler() {
        this.mStatusListenerHandler = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.vcloud.cacheModule.PlaylistLoader.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                CmLog.d(PlaylistLoader.TAG, "msg.what = " + message.what);
                if (PlaylistLoader.this.mListener != null) {
                    switch (message.what) {
                        case 11000:
                            PlaylistLoader playlistLoader = PlaylistLoader.this;
                            playlistLoader.callStartListener(playlistLoader.mMdlProxyUrl, (AVMDLDataLoaderNotifyInfo) message.obj);
                            break;
                        case 11001:
                            PlaylistLoader playlistLoader2 = PlaylistLoader.this;
                            playlistLoader2.callCancelListener(playlistLoader2.mPlaylistFileKey, PlaylistLoader.this.mMdlProxyUrl);
                            break;
                        case 11002:
                            PlaylistLoader playlistLoader3 = PlaylistLoader.this;
                            playlistLoader3.callCompleteListener(playlistLoader3.mMdlProxyUrl, (AVMDLDataLoaderNotifyInfo) message.obj);
                            break;
                        case 11003:
                            PlaylistLoader playlistLoader4 = PlaylistLoader.this;
                            playlistLoader4.callErrorListener(playlistLoader4.mMdlProxyUrl, (AVMDLDataLoaderNotifyInfo) message.obj);
                            break;
                    }
                }
                super.handleMessage(message);
            }
        };
    }

    private boolean isPlaylistFileKey(String str) {
        String str2 = this.mPlaylistFileKey;
        return str2 != null && str2.equals(str);
    }

    private boolean isTsFileKey(String str) {
        boolean z;
        synchronized (this.mCurrentFileKeyLock) {
            try {
                String str2 = this.mCurrentFileKey;
                z = str2 != null && str2.equals(str);
            } finally {
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8 A[Catch: all -> 0x005d, TryCatch #2 {, blocks: (B:3:0x0001, B:7:0x0022, B:14:0x003b, B:16:0x004b, B:21:0x0060, B:23:0x0092, B:24:0x0094, B:30:0x00a3, B:31:0x00a4, B:33:0x00a8, B:35:0x00ba, B:37:0x00bf, B:36:0x00bd, B:38:0x00c4, B:40:0x00cd, B:42:0x00d7, B:43:0x00dd, B:45:0x00e3, B:46:0x00e5, B:54:0x00f8, B:57:0x0135, B:58:0x0136, B:61:0x016d, B:62:0x0193, B:66:0x0198, B:71:0x019f, B:25:0x0095, B:26:0x009f, B:64:0x0195, B:65:0x0197, B:47:0x00e6, B:49:0x00ea, B:52:0x00f0, B:53:0x00f7), top: B:78:0x0001, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e3 A[Catch: all -> 0x005d, TryCatch #2 {, blocks: (B:3:0x0001, B:7:0x0022, B:14:0x003b, B:16:0x004b, B:21:0x0060, B:23:0x0092, B:24:0x0094, B:30:0x00a3, B:31:0x00a4, B:33:0x00a8, B:35:0x00ba, B:37:0x00bf, B:36:0x00bd, B:38:0x00c4, B:40:0x00cd, B:42:0x00d7, B:43:0x00dd, B:45:0x00e3, B:46:0x00e5, B:54:0x00f8, B:57:0x0135, B:58:0x0136, B:61:0x016d, B:62:0x0193, B:66:0x0198, B:71:0x019f, B:25:0x0095, B:26:0x009f, B:64:0x0195, B:65:0x0197, B:47:0x00e6, B:49:0x00ea, B:52:0x00f0, B:53:0x00f7), top: B:78:0x0001, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0136 A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:7:0x0022, B:14:0x003b, B:16:0x004b, B:21:0x0060, B:23:0x0092, B:24:0x0094, B:30:0x00a3, B:31:0x00a4, B:33:0x00a8, B:35:0x00ba, B:37:0x00bf, B:36:0x00bd, B:38:0x00c4, B:40:0x00cd, B:42:0x00d7, B:43:0x00dd, B:45:0x00e3, B:46:0x00e5, B:54:0x00f8, B:57:0x0135, B:58:0x0136, B:61:0x016d, B:62:0x0193, B:66:0x0198, B:71:0x019f, B:25:0x0095, B:26:0x009f, B:64:0x0195, B:65:0x0197, B:47:0x00e6, B:49:0x00ea, B:52:0x00f0, B:53:0x00f7), top: B:78:0x0001, inners: #0, #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void preLoadNextUrl() {
        /*
            Method dump skipped, instructions count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.vcloud.cacheModule.PlaylistLoader.preLoadNextUrl():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void preloadM3u8File(String str) {
        String str2 = TAG;
        CmLog.d(str2, "<" + this + "> preloadM3u8File : " + str);
        if (TextUtils.isEmpty(str)) {
            CmLog.e(str2, "<" + this + "> main url is empty. ");
            AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
            aVMDLDataLoaderNotifyInfo.what = 8;
            aVMDLDataLoaderNotifyInfo.code = -4000L;
            changeStatusToError(aVMDLDataLoaderNotifyInfo);
            return;
        }
        PlaylistLoaderItem playlistLoaderItem = new PlaylistLoaderItem(str);
        this.mM3u8FileLoader = playlistLoaderItem;
        int iPreload = playlistLoaderItem.preload();
        if (iPreload < 0 && !this.mCanceled) {
            CmLog.e(str2, "<" + this + ">open main m3u8 url fail : " + iPreload);
            AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2 = new AVMDLDataLoaderNotifyInfo();
            aVMDLDataLoaderNotifyInfo2.what = 8;
            aVMDLDataLoaderNotifyInfo2.code = (long) Defines.getErrorCode(iPreload);
            changeStatusToError(aVMDLDataLoaderNotifyInfo2);
            return;
        }
        long hlsCacheSizeWithoutTs = CacheFileManager.getHlsCacheSizeWithoutTs(this.mPlaylistFileKey, CacheFileManager.CacheFileType.Preload);
        this.mPreloadedSize += hlsCacheSizeWithoutTs;
        CmLog.v(str2, "<" + this + ">preload main m3u8 url cost size : " + hlsCacheSizeWithoutTs);
        CacheFileManager.HlsCacheNodeInfo hlsCacheNodeInfo = new CacheFileManager.HlsCacheNodeInfo();
        hlsCacheNodeInfo.version = 3;
        hlsCacheNodeInfo.fileKey = this.mPlaylistFileKey;
        hlsCacheNodeInfo.cacheStatus = CacheFileManager.NodeStatus.Cached.ordinal();
        hlsCacheNodeInfo.expireTime = this.mM3u8FileLoader.getExpireTime();
        this.mM3u8FileLoader.writeHlsNodeInfo(hlsCacheNodeInfo);
        PlaylistLoaderItem.PlayListType type = this.mM3u8FileLoader.getType();
        this.mPlaylistType = type;
        if (type == PlaylistLoaderItem.PlayListType.MasterPlaylist) {
            CmLog.i(str2, "<" + this + "> main url is Master ");
            this.mSubPreloadUrls = selectMasterPreloadUrls(this.mM3u8FileLoader.getMasterPlaylist());
        } else {
            List<String> subUrls = this.mM3u8FileLoader.getSubUrls(this.mCustomHeaderEncoded);
            this.mSubPreloadUrls = new LinkedList();
            if (subUrls != null) {
                for (String str3 : subUrls) {
                    PreloadUrlInfoV2 preloadUrlInfoV2 = new PreloadUrlInfoV2();
                    preloadUrlInfoV2.mUrl = str3;
                    preloadUrlInfoV2.mPreloadSize = null;
                    this.mSubPreloadUrls.add(preloadUrlInfoV2);
                    CmLog.d(TAG, "target preload url : " + str3);
                }
            }
        }
        preLoadNextUrl();
    }

    private void processM3u8PreloadStatus(String str, LoadStatus loadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        CmLog.i(TAG, "processM3u8PreloadStatus = " + str + ", mCurrentFileKey = " + this.mCurrentFileKey + ", mUrlFileKey = " + this.mPlaylistFileKey + ", status = " + loadStatus.name());
    }

    private void processTsPreloadStatus(String str, LoadStatus loadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        String str2 = TAG;
        CmLog.i(str2, "processSubPreloadStatus = " + str + ", mCurrentFileKey = " + this.mCurrentFileKey + ", mUrlFileKey = " + this.mPlaylistFileKey + ", status = " + loadStatus.name());
        if (loadStatus != LoadStatus.Completed) {
            if (loadStatus == LoadStatus.Cancel) {
                CmLog.d(str2, "<" + this + ">mdl canceled... " + this.mCurrentFileKey);
                return;
            }
            if (loadStatus == LoadStatus.Error) {
                CmLog.d(str2, "<" + this + ">mdl Error ... code : " + aVMDLDataLoaderNotifyInfo.code);
                AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2 = new AVMDLDataLoaderNotifyInfo();
                aVMDLDataLoaderNotifyInfo2.what = 8;
                aVMDLDataLoaderNotifyInfo2.code = aVMDLDataLoaderNotifyInfo.code;
                changeStatusToError(aVMDLDataLoaderNotifyInfo2);
                return;
            }
            return;
        }
        if (this.mCanceled) {
            return;
        }
        long cacheSize = AVMDLDataLoader.getInstance().getCacheSize(this.mCurrentFileKey);
        this.mPreloadedSize += cacheSize;
        CmLog.d(str2, "<" + this + ">sub preload completd size = " + cacheSize + " , key = " + this.mCurrentFileKey + ", cacheSize = " + cacheSize + " , mPreloadedSize = " + this.mPreloadedSize + " , mTargetPreloadSize = " + this.mTargetPreloadSize);
        synchronized (this.mCurrentFileKeyLock) {
            this.mCurrentFileKey = null;
        }
        preLoadNextUrl();
    }

    private List<PreloadUrlInfoV2> selectMasterPreloadUrls(MasterPlaylist masterPlaylist) {
        int i;
        int i2;
        if (masterPlaylist == null) {
            return new LinkedList();
        }
        List<PreloadUrlInfoV2> listSelectPreloadUrlsCb = selectPreloadUrlsCb(this.mOnMasterPlaylistListener, masterPlaylist);
        if (listSelectPreloadUrlsCb == null || listSelectPreloadUrlsCb.isEmpty()) {
            CmLog.w(TAG, "<" + this + "> select url is empty. try preload first VariantStream");
            listSelectPreloadUrlsCb = new LinkedList<>();
            MasterPlaylist.BestStream bestStreamIndex = this.mM3u8FileLoader.getBestStreamIndex();
            if (bestStreamIndex != null) {
                MasterPlaylist.VariantStream[] variantStreamArr = masterPlaylist.mVariantStreams;
                boolean z = false;
                boolean z2 = variantStreamArr != null && (i2 = bestStreamIndex.varIndex) >= 0 && i2 < variantStreamArr.length;
                MasterPlaylist.Rendition[] renditionArr = masterPlaylist.mRenditions;
                if (renditionArr != null && (i = bestStreamIndex.rendIndex) >= 0 && i < renditionArr.length) {
                    z = true;
                }
                if (z2) {
                    PreloadUrlInfoV2 preloadUrlInfoV2 = new PreloadUrlInfoV2();
                    preloadUrlInfoV2.mUrl = masterPlaylist.mVariantStreams[bestStreamIndex.varIndex].mUri;
                    preloadUrlInfoV2.mPreloadSize = Long.valueOf((long) (this.mTargetPreloadSize * (z ? 0.8f : 1.0f)));
                    listSelectPreloadUrlsCb.add(preloadUrlInfoV2);
                }
                if (z) {
                    PreloadUrlInfoV2 preloadUrlInfoV22 = new PreloadUrlInfoV2();
                    preloadUrlInfoV22.mUrl = masterPlaylist.mRenditions[bestStreamIndex.rendIndex].mUri;
                    preloadUrlInfoV22.mPreloadSize = Long.valueOf((long) (this.mTargetPreloadSize * (z2 ? 0.2f : 1.0f)));
                    listSelectPreloadUrlsCb.add(preloadUrlInfoV22);
                }
            }
        }
        CmLog.d(TAG, "<" + this + "> select urls are :" + listSelectPreloadUrlsCb);
        if (!listSelectPreloadUrlsCb.isEmpty()) {
            for (PreloadUrlInfoV2 preloadUrlInfoV23 : listSelectPreloadUrlsCb) {
                preloadUrlInfoV23.mUrl = CacheModule.generateProxyUrl(this.mPlaylistRawKey, this.mPlaylistFileKey, preloadUrlInfoV23.mUrl, this.mId, this.mCustomHeaderEncoded, true);
            }
        }
        return listSelectPreloadUrlsCb;
    }

    public static List<PreloadUrlInfoV2> selectPreloadUrlsCb(OnMasterPlaylistListener onMasterPlaylistListener, MasterPlaylist masterPlaylist) {
        if (onMasterPlaylistListener == null) {
            return null;
        }
        if (onMasterPlaylistListener.mVer != OnMasterPlaylistListener.Version.v1) {
            if (onMasterPlaylistListener.mVer == OnMasterPlaylistListener.Version.v2) {
                return onMasterPlaylistListener.onSelectPreloadUrlsV2(masterPlaylist);
            }
            return null;
        }
        List<PreloadUrlInfo> listOnSelectPreloadUrls = onMasterPlaylistListener.onSelectPreloadUrls(masterPlaylist);
        if (listOnSelectPreloadUrls == null || listOnSelectPreloadUrls.isEmpty()) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (PreloadUrlInfo preloadUrlInfo : listOnSelectPreloadUrls) {
            PreloadUrlInfoV2 preloadUrlInfoV2 = new PreloadUrlInfoV2();
            preloadUrlInfoV2.mUrl = preloadUrlInfo.mUrl;
            preloadUrlInfoV2.mPreloadSize = Long.valueOf(preloadUrlInfo.mPreloadSize.intValue());
            linkedList.add(preloadUrlInfoV2);
        }
        return linkedList;
    }

    public synchronized void cancel() {
        try {
            if (this.mCanceled) {
                return;
            }
            this.mCanceled = true;
            PlaylistLoaderItem playlistLoaderItem = this.mM3u8FileLoader;
            if (playlistLoaderItem != null) {
                playlistLoaderItem.cancel();
            }
            PlaylistLoader playlistLoader = this.mMasterUrlLoader;
            if (playlistLoader != null) {
                playlistLoader.cancel();
            }
            Handler handler = this.mPreloadHandler;
            if (handler != null) {
                this.mPreloadHandler.sendMessage(handler.obtainMessage(10002));
            } else {
                cancelPreload();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean checkIfIntercept(String str, LoadStatus loadStatus) {
        if (isPlaylistFileKey(str)) {
            if (loadStatus == this.mLoadStatus) {
                return true;
            }
            return loadStatus != LoadStatus.Error;
        }
        if (isTsFileKey(str)) {
            return false;
        }
        PlaylistLoader playlistLoader = this.mMasterUrlLoader;
        if (playlistLoader != null) {
            return playlistLoader.checkIfIntercept(str, loadStatus);
        }
        return false;
    }

    public boolean isMyKey(String str) {
        if (isPlaylistFileKey(str) || isTsFileKey(str)) {
            return true;
        }
        synchronized (this.mMasterUrlLoaderLock) {
            try {
                PlaylistLoader playlistLoader = this.mMasterUrlLoader;
                if (playlistLoader == null) {
                    return false;
                }
                return playlistLoader.isMyKey(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int preload() {
        if (!this.mCanceled) {
            Handler handler = this.mPreloadHandler;
            if (handler != null) {
                this.mPreloadHandler.sendMessage(handler.obtainMessage(10000));
            } else {
                preloadM3u8File(this.mMdlProxyUrl);
            }
            return 0;
        }
        CmLog.w(TAG, "<" + this + ">preload has been canceled");
        return 0;
    }

    public boolean processStatusChange(String str, LoadStatus loadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        boolean zCheckIfIntercept = checkIfIntercept(str, loadStatus);
        Handler handler = this.mPreloadHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(12000);
            Bundle bundle = new Bundle();
            bundle.putInt("status", loadStatus.ordinal());
            bundle.putString("fileKey", str);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.obj = aVMDLDataLoaderNotifyInfo;
            this.mPreloadHandler.sendMessage(messageObtainMessage);
        }
        return zCheckIfIntercept;
    }

    public synchronized void processStatusChangeInner(String str, LoadStatus loadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        try {
            if (isPlaylistFileKey(str)) {
                processM3u8PreloadStatus(str, loadStatus, aVMDLDataLoaderNotifyInfo);
            } else if (isTsFileKey(str)) {
                processTsPreloadStatus(str, loadStatus, aVMDLDataLoaderNotifyInfo);
            } else {
                PlaylistLoader playlistLoader = this.mMasterUrlLoader;
                if (playlistLoader != null) {
                    playlistLoader.processStatusChangeInner(str, loadStatus, aVMDLDataLoaderNotifyInfo);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void release() {
        try {
            HandlerThread handlerThread = this.mPreloadThread;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            PlaylistLoaderItem playlistLoaderItem = this.mM3u8FileLoader;
            if (playlistLoaderItem != null) {
                playlistLoaderItem.release();
                this.mM3u8FileLoader = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setLoaderListener(ILoaderListener iLoaderListener) {
        this.mListener = iLoaderListener;
    }

    public void setOnMasterPlaylistListener(OnMasterPlaylistListener onMasterPlaylistListener) {
        this.mOnMasterPlaylistListener = onMasterPlaylistListener;
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode());
    }

    public PlaylistLoader(String str, long j, PlaylistLoader playlistLoader) {
        this.mId = null;
        this.mMdlProxyUrl = null;
        this.mPlaylistRawKey = null;
        this.mPlaylistFileKey = null;
        this.mCustomHeaderEncoded = null;
        this.mTargetPreloadSize = 0L;
        this.mCacheDir = null;
        this.mLoadStatus = LoadStatus.Unknown;
        this.mM3u8FileLoader = null;
        this.mPlaylistType = PlaylistLoaderItem.PlayListType.Unknown;
        this.mSubPreloadUrls = null;
        this.mPreloadedSize = 0L;
        this.mPreloadThread = null;
        this.mPreloadHandler = null;
        this.mStatusListenerHandler = null;
        this.mCanceled = false;
        this.mCurrentFileKeyLock = new Object();
        this.mCurrentFileKey = null;
        this.mParentLoader = null;
        this.mMasterUrlLoader = null;
        this.mMasterUrlLoaderLock = new Object();
        this.mListener = null;
        this.mOnMasterPlaylistListener = null;
        CmLog.d(TAG, "<" + this + ">PlaylistLoader() parent = " + playlistLoader + ". size = " + j + ", mdlproxyurl = " + str);
        getCacheDir();
        this.mParentLoader = playlistLoader;
        this.mMdlProxyUrl = str;
        this.mTargetPreloadSize = j;
        Map<String, String> uRLParam = UriUtils.parseURLParam(str);
        if (uRLParam.containsKey("k")) {
            this.mPlaylistFileKey = uRLParam.get("k");
        }
        if (uRLParam.containsKey("rk")) {
            this.mPlaylistRawKey = uRLParam.get("rk");
        } else {
            this.mPlaylistRawKey = this.mPlaylistFileKey;
        }
        if (uRLParam.containsKey(CmcdData.STREAMING_FORMAT_HLS)) {
            this.mCustomHeaderEncoded = uRLParam.get(CmcdData.STREAMING_FORMAT_HLS);
        }
        if (uRLParam.containsKey("hlsproxyQuery")) {
            Map<String, String> uRLParam2 = UriUtils.parseURLParam(Uri.decode(uRLParam.get("hlsproxyQuery")));
            if (this.mId == null && uRLParam2.containsKey("id")) {
                this.mId = uRLParam2.get("id");
            }
        }
        PlaylistLoader playlistLoader2 = this.mParentLoader;
        if (playlistLoader2 != null) {
            this.mId = playlistLoader2.mId;
        }
        if (playlistLoader2 == null) {
            initStatusListenerHandler();
            initPreloadCmdHandler();
        }
    }
}
