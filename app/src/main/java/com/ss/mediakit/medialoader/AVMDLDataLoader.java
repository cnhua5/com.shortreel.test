package com.ss.mediakit.medialoader;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.bytedance.boringssl.so.BoringsslLoaderWrapper;
import com.ss.mediakit.downloader.AVMDLHttpExcutor;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLDNSInfo;
import com.ss.mediakit.net.AVMDLDNSParser;
import com.ss.mediakit.net.AVMDLMultiNetwork;
import com.ss.mediakit.net.IPCache;
import com.ss.mediakit.utils.AVMDLDeviceUtil;
import com.ss.mediakit.vcnlib.VcnlibloadWrapper;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.io.File;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlinx.coroutines.DebugKt;
import okhttp3.OkHttpClient;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class AVMDLDataLoader implements Handler.Callback {
    public static final int AVMDLCopyErrorFileCopyFailed = -5;
    public static final int AVMDLCopyErrorFileHaveHole = -6;
    public static final int AVMDLCopyErrorFileKeyNotCaching = -4;
    public static final int AVMDLCopyErrorInvalidParameter = -1;
    public static final int AVMDLCopyErrorMdlNotRunning = -2;
    public static final int AVMDLCopyErrorNotCached = -3;
    public static final int AVMDLErrorIsCreateTask = -1000;
    public static final int AVMDLErrorIsInvalidContentLenth = -2000;
    public static final int AVMDLErrorIsInvalidFileWrite = -5000;
    public static final int AVMDLErrorIsInvalidRequestInfo = -4000;
    public static final int AVMDLErrorIsStatusCodeMoreThan400 = -3000;
    public static final int AVMDLErrorIsStatusCodeMoreThan500 = -3001;
    public static final int AVMDLErrorIsTheSameKeyTask = -1001;
    public static final int AVMDLErrorIsTooManyTask = -1002;
    public static final int AVMDLLoaderTypeNone = 10000;
    public static final int AVMDLTaskStateStart = 1;
    public static final int AVMDLTaskStateStop = 2;
    public static final int AVMDLTaskTypeDownloadTask = 3;
    public static final int AVMDLTaskTypePlayTask = 1;
    public static final int AVMDLTaskTypePreconnectTask = 4;
    public static final int AVMDLTaskTypePreloadTask = 2;
    public static final int AVMDLoaderTypeAliP2P = 5;
    public static final int AVMDLoaderTypeHttp = 0;
    public static final int AVMDLoaderTypeKsyP2P = 3;
    public static final int AVMDLoaderTypeOwnLiveVDP = 7;
    public static final int AVMDLoaderTypeOwnVDP = 2;
    public static final int AVMDLoaderTypeWsuP2P = 6;
    public static final int AVMDLoaderTypeXYVod = 1;
    public static final int AVMDLoaderTypeYFP2P = 4;
    public static final int IsCellular = 1;
    public static final int IsClose = 5;
    public static final int IsComplete = 3;
    public static final int IsDefault = 0;
    public static final int IsFail = 2;
    public static final int IsInit = 0;
    public static final int IsStart = 1;
    public static final int IsStop = 4;
    public static final int IsWifi = 2;
    public static final int KeyIsAccessCheckLevel = 3511;
    public static final int KeyIsAllowTryTheLastUrl = 7357;
    public static final int KeyIsAlogEnable = 7225;
    public static final int KeyIsAlogInfo = 14;
    public static final int KeyIsBusinessDirControlConfig = 7448;
    public static final int KeyIsByteMediaNetLoaderCronetBufSizeKB = 7351;
    public static final int KeyIsCDNLog = 6;
    public static final int KeyIsCacheDirListsStr = 7399;
    public static final int KeyIsCheckCacheDir = 7430;
    public static final int KeyIsCheckContentTypeMethod = 7407;
    public static final int KeyIsCloseFileCache = 800;
    public static final int KeyIsCloseLocalServer = 7441;
    public static final int KeyIsCloseThreadPool = 7408;
    public static final int KeyIsConnectPoolStragetyValue = 7363;
    public static final int KeyIsControlCDNRangeType = 703;
    public static final int KeyIsCopyOperation = 23;
    public static final int KeyIsCustomUA = 8222;
    public static final int KeyIsDNSLog = 15;
    public static final int KeyIsDeviceScoreEx = 7426;
    public static final int KeyIsDisableRecentCache = 7435;
    public static final int KeyIsDomainSpeedTtl = 12005;
    public static final int KeyIsDownloadDir = 7300;
    public static final int KeyIsDownloadEnd = 21;
    public static final int KeyIsDownloadSuspend = 22;
    public static final int KeyIsDownloaderLog = 19;
    public static final int KeyIsDownloaderLogTTNet = 16;
    public static final int KeyIsDynamicPreconnectConfigStr = 7501;
    public static final int KeyIsEnableByteMediaNetLoader = 7350;
    public static final int KeyIsEnableCacheReqRange = 7358;
    public static final int KeyIsEnableCellularUp = 8215;
    public static final int KeyIsEnableCustomDirSearchAllPath = 7447;
    public static final int KeyIsEnableDomainSpeed = 12003;
    public static final int KeyIsEnableDomainSpeedByRange = 12004;
    public static final int KeyIsEnableDynamicSocketTimeout = 7362;
    public static final int KeyIsEnableEarlyData = 8219;
    public static final int KeyIsEnableEventInfo = 9999;
    public static final int KeyIsEnableExternDNS = 700;
    public static final int KeyIsEnableFileCacheV2 = 7222;
    public static final int KeyIsEnableFileMutexOptimize = 7420;
    public static final int KeyIsEnableFileRingBuffer = 7228;
    public static final int KeyIsEnableIOManager = 7391;
    public static final int KeyIsEnableIpBucket = 901;
    public static final int KeyIsEnableLazyBufferpool = 7332;
    public static final int KeyIsEnableLoaderLogExtractUrls = 7405;
    public static final int KeyIsEnableLoaderPreempt = 2510;
    public static final int KeyIsEnableLoaderSeek = 7369;
    public static final int KeyIsEnableMissReasonRecord = 7438;
    public static final int KeyIsEnableMultiDownloadPath = 7411;
    public static final int KeyIsEnableNetScheduler = 7342;
    public static final int KeyIsEnableNewBufferpool = 7334;
    public static final int KeyIsEnableOkHttpLoader = 9300;
    public static final int KeyIsEnableOptimizeRange = 7428;
    public static final int KeyIsEnableP2PPreDown = 7340;
    public static final int KeyIsEnableP2PUpload = 11000;
    public static final int KeyIsEnablePlayInfoCache = 7339;
    public static final int KeyIsEnablePlayLog = 7341;
    public static final int KeyIsEnablePreconnect = 2508;
    public static final int KeyIsEnablePreloadReUse = 105;
    public static final int KeyIsEnableReportHeaders = 12002;
    public static final int KeyIsEnableSessionReuse = 5511;
    public static final int KeyIsEnableSocketReuse = 701;
    public static final int KeyIsEnableSpeedEngine = 8224;
    public static final int KeyIsEnableSpeedPredict = 8220;
    public static final int KeyIsEnableSpeedReport = 8225;
    public static final int KeyIsEnableStorageModule = 10000;
    public static final int KeyIsEnableSyncDnsForPcdn = 7226;
    public static final int KeyIsEnableTTQuicHeLoaderCheckWithNetworkTypeI32 = 7353;
    public static final int KeyIsEnableThreadPoolCheckIdle = 7413;
    public static final int KeyIsEnableTraceidPreloadLog = 7440;
    public static final int KeyIsEnableUseFileExtendLoaderBuffer = 7229;
    public static final int KeyIsEnableUseGroupId = 7431;
    public static final int KeyIsEnableUseOriginalUrl = 7404;
    public static final int KeyIsEnableWaitNetReachable = 7419;
    public static final int KeyIsEnginePortraitStr = 7445;
    public static final int KeyIsEnginePortraitUpdateStr = 7446;
    public static final int KeyIsErrorStateTrustTime = 902;
    public static final int KeyIsFileCacheProgress = 3;
    public static final int KeyIsFileDeleteSizeByUsedTime = 902;
    public static final int KeyIsFileKeyRule = 12000;
    public static final int KeyIsFileManagerInterval = 7443;
    public static final int KeyIsFileRingBufferOptStr = 8302;
    public static final int KeyIsFirstRangeLeftThreshold = 7346;
    public static final int KeyIsForbidByPassCookie = 1510;
    public static final int KeyIsGetAllCacheSize = 100;
    public static final int KeyIsGetBatteryPct = 11009;
    public static final int KeyIsGetCacheInfo = 101;
    public static final int KeyIsGetCacheSize = 103;
    public static final int KeyIsGetCookieTokenLevel = 8303;
    public static final int KeyIsGetCostLog = 1011;
    public static final int KeyIsGetCustomHttpHeader = 1509;
    public static final int KeyIsGetDemuxerVersion = 7433;
    public static final int KeyIsGetDevModel = 11012;
    public static final int KeyIsGetDownloadCountByVid = 9217;
    public static final int KeyIsGetEnableHls = 9407;
    public static final int KeyIsGetFreeStorageKB = 11008;
    public static final int KeyIsGetFsV4Domain = 6401;
    public static final int KeyIsGetFsV6Domain = 6402;
    public static final int KeyIsGetIOManagerHandle = 7390;
    public static final int KeyIsGetIOManagerInterfaceVersion = 7402;
    public static final int KeyIsGetIoDiskEmptyHoleInfo = 1014;
    public static final int KeyIsGetIoWriteError = 1013;
    public static final int KeyIsGetIsOverHeat = 11011;
    public static final int KeyIsGetIsPowerSaveMode = 11010;
    public static final int KeyIsGetLoaderVersion = 11;
    public static final int KeyIsGetLocalAddr = 4;
    public static final int KeyIsGetMdlProtocolHandle = 7218;
    public static final int KeyIsGetMissReason = 112;
    public static final int KeyIsGetPlayLog = 1010;
    public static final int KeyIsGetPreloadTraceId = 1012;
    public static final int KeyIsGetProxyUrl = 3512;
    public static final int KeyIsGetResStatus = 7231;
    public static final int KeyIsGetSpeedStatus = 7230;
    public static final int KeyIsGetTotalStorageKB = 11007;
    public static final int KeyIsGetUrlGenerator = 7425;
    public static final int KeyIsGetVersionInfo = 830;
    public static final int KeyIsGlobalSpeedSample = 703;
    public static final int KeyIsHeartBeatLog = 70;
    public static final int KeyIsHiJackError = 701;
    public static final int KeyIsHlsTsFileKeyGenerateType = 12001;
    public static final int KeyIsIOSpeedInfo = 5;
    public static final int KeyIsIgnorePlayInfo = 9400;
    public static final int KeyIsIgnoreTextSpeedTest = 7427;
    public static final int KeyIsInitialSocketTimeout = 7360;
    public static final int KeyIsIsCheckPreloadLevel = 6512;
    public static final int KeyIsIsChecksumLevel = 1504;
    public static final int KeyIsIsDownloadSource = 1506;
    public static final int KeyIsIsEnableDownloaderLog = 7347;
    public static final int KeyIsIsEnableTTNetLoader = 7348;
    public static final int KeyIsIsEnableTTQuicHeLoader = 7352;
    public static final int KeyIsIsEncryptVersion = 1505;
    public static final int KeyIsIsGetChecksumInfo = 1503;
    public static final int KeyIsIsMaxTlsVersion = 5512;
    public static final int KeyIsIsPreloadCancel = 7;
    public static final int KeyIsIsTestSpeedVersion = 1502;
    public static final int KeyIsLiveCacheThresholdHttpToP2p = 8006;
    public static final int KeyIsLiveCacheThresholdP2pToHttp = 8007;
    public static final int KeyIsLiveContainerString = 8021;
    public static final int KeyIsLiveEnableMdlProto = 8102;
    public static final int KeyIsLiveGetCurrentBitRate = 8004;
    public static final int KeyIsLiveGetLoaderType = 8103;
    public static final int KeyIsLiveGetP2pState = 8002;
    public static final int KeyIsLiveGetPlayCacheSec = 8003;
    public static final int KeyIsLiveLoaderEnable = 8100;
    public static final int KeyIsLiveLoaderP2pEnable = 8101;
    public static final int KeyIsLiveMaxTrySwitchP2pTimes = 8008;
    public static final int KeyIsLiveMobileDownloadAllow = 8011;
    public static final int KeyIsLiveMobileUploadAllow = 8010;
    public static final int KeyIsLivePlayInfoAudioMixingEnd = 8014;
    public static final int KeyIsLivePlayInfoAudioMixingStart = 8013;
    public static final int KeyIsLivePlayInfoIsPreview = 8016;
    public static final int KeyIsLivePlayInfoIsStreamReceived = 8015;
    public static final int KeyIsLiveRecvDataTimeout = 8012;
    public static final int KeyIsLiveSetLoaderType = 8000;
    public static final int KeyIsLiveSetP2pAllow = 8001;
    public static final int KeyIsLiveSetPrepareTask = 8017;
    public static final int KeyIsLiveSetTaskFinish = 8018;
    public static final int KeyIsLiveWaitP2pReadyThreshold = 8009;
    public static final int KeyIsLiveWatchDurationThreshold = 8005;
    public static final int KeyIsLoadMonitorMinAllowLoadSize = 7397;
    public static final int KeyIsLoadMonitorTimeInternal = 7396;
    public static final int KeyIsLoaderCacheSize = 9216;
    public static final int KeyIsLoaderEventCancel = 72;
    public static final int KeyIsLoaderEventCompleted = 73;
    public static final int KeyIsLoaderEventStart = 71;
    public static final int KeyIsLoaderEventUnKnown = 74;

    @Deprecated
    public static final int KeyIsLoaderFactoryP2PLevel = 8216;
    public static final int KeyIsLoaderFactoryP2PStragetyLevel = 8218;
    public static final int KeyIsLoaderFactoryXYLibValue = 8217;
    public static final int KeyIsLoaderTypeSwitch = 12;
    public static final int KeyIsMAXIPV4Num = 7331;
    public static final int KeyIsMAXIPV6Num = 7330;
    public static final int KeyIsMarkedFileIOSpeed = 1508;
    public static final int KeyIsMaxFileMemCacheNum = 5515;
    public static final int KeyIsMaxFileMemCacheSize = 5513;
    public static final int KeyIsMaxIpCountEachDomain = 900;
    public static final int KeyIsMaxIpNum = 8301;
    public static final int KeyIsMaxKeepAliveHostNum = 7364;
    public static final int KeyIsMaxLoaderLogNum = 7406;
    public static final int KeyIsMaxSocketReuseNum = 7361;
    public static final int KeyIsN80OptsStr = 7503;
    public static final int KeyIsNeedNetworkSwitch = 901;
    public static final int KeyIsNetCacheDir = 5510;
    public static final int KeyIsNetSchedulerBlockAllNetErr = 7343;
    public static final int KeyIsNetSchedulerBlockDurationMs = 7345;
    public static final int KeyIsNetSchedulerBlockErrCount = 7344;
    public static final int KeyIsNetSchedulerConfigStr = 7403;
    public static final int KeyIsNetUnreachableStopRetry = 7418;
    public static final int KeyIsNetUnreachableTimeout = 7422;
    public static final int KeyIsNetworkAccessType = 7219;
    public static final int KeyIsNetworkChanged = 7217;
    public static final int KeyIsNewBufferPoolGrowBlockCount = 7337;
    public static final int KeyIsNewBufferpoolBlockSize = 7335;
    public static final int KeyIsNewBufferpoolResidentSize = 7336;
    public static final int KeyIsNewPreloadLog = 1002;
    public static final int KeyIsNewProtocolLog = 1001;
    public static final int KeyIsNewProxyLog = 1000;
    public static final int KeyIsNewSampleLog = 1004;
    public static final int KeyIsNewTaskLog = 1003;
    public static final int KeyIsNextDownloadThreshold = 2511;
    public static final int KeyIsNonBlockRangeMaxSizeKB = 7417;
    public static final int KeyIsNonBlockRangeMode = 7416;
    public static final int KeyIsOnLiveLoaderError = 9;
    public static final int KeyIsOwnLiveLoaderLog = 10;
    public static final int KeyIsOwnLiveLoaderLogSample = 11;
    public static final int KeyIsOwnVdpLog = 1;
    public static final int KeyIsP2PConfigStr = 8221;
    public static final int KeyIsP2PCostTag = 7423;
    public static final int KeyIsP2PFirstRangeLoaderType = 7372;
    public static final int KeyIsP2PPredownPeerCount = 7359;
    public static final int KeyIsPlayInfoBufferingEnd = 7214;
    public static final int KeyIsPlayInfoBufferingStart = 7213;
    public static final int KeyIsPlayInfoCurrentBuffer = 7215;
    public static final int KeyIsPlayInfoLoadPercent = 7212;
    public static final int KeyIsPlayInfoPlayingPos = 7211;
    public static final int KeyIsPlayInfoRenderStart = 7210;
    public static final int KeyIsPlayTaskCacheEnd = 52;
    public static final int KeyIsPlayTaskEnd = 51;
    public static final int KeyIsPlayTaskState = 50;
    public static final int KeyIsPrecisePreloadConfig = 7434;
    public static final int KeyIsPreconnectNum = 2509;
    public static final int KeyIsPreloadEnd = 4;
    public static final int KeyIsPreloadFail = 8;
    public static final int KeyIsPreloadInfoRecordMaxCnt = 7439;
    public static final int KeyIsPreloadStragetyWhenPlay = 1030;
    public static final int KeyIsPreloadTraceIdRecordMaxCntI32 = 7424;
    public static final int KeyIsPreloadWaitListType = 1040;
    public static final int KeyIsProtectCacheDirAvoidClear = 7444;
    public static final int KeyIsQuickGetCacheSize = 106;
    public static final int KeyIsQuickQueryCacheSize = 113;
    public static final int KeyIsReportHttpRespHeaders = 2000;
    public static final int KeyIsRingBufferSizeKB = 7221;
    public static final int KeyIsSessionCacheInterval = 7442;
    public static final int KeyIsSessionTimeout = 7333;
    public static final int KeyIsSetAlogFuncPtr = 1100;
    public static final int KeyIsSetBackupLoaderType = 7227;
    public static final int KeyIsSetCacheDir = 0;
    public static final int KeyIsSetCurDiskSizeMB = 11003;
    public static final int KeyIsSetCurMemorySizeMB = 11005;
    public static final int KeyIsSetDMDomain = 9402;
    public static final int KeyIsSetDemuxerHandle = 7432;
    public static final int KeyIsSetDevDiskSizeMB = 11002;
    public static final int KeyIsSetDevMemorySizeMB = 11004;
    public static final int KeyIsSetDomains = 9404;
    public static final int KeyIsSetDownLogMaxSize = 7429;
    public static final int KeyIsSetEnableMaxCacheAgeForAllDir = 111;
    public static final int KeyIsSetEnableOwnVdpPreloadNotify = 7395;
    public static final int KeyIsSetEnableReportTaskLog = 7371;
    public static final int KeyIsSetFileExtendSize = 7392;
    public static final int KeyIsSetForesightDomain = 9403;
    public static final int KeyIsSetGlobalSpeedSampleInterval = 7370;
    public static final int KeyIsSetKeyDomain = 9405;
    public static final int KeyIsSetKeyToken = 9406;
    public static final int KeyIsSetLiveListener = 107;
    public static final int KeyIsSetLoaderFactoryAppInfo = 10;
    public static final int KeyIsSetLoaderFactoryCacheDir = 9;
    public static final int KeyIsSetLoaderFactoryMaxCacheSize = 7;
    public static final int KeyIsSetLoaderFactoryMaxMemorySize = 8;
    public static final int KeyIsSetLoaderType = 6;
    public static final int KeyIsSetMaxCacheAge = 104;
    public static final int KeyIsSetMaxCacheSize = 1;
    public static final int KeyIsSetMdlExtensionOpts = 7500;
    public static final int KeyIsSetMdlTTQuicHeOpts = 7504;
    public static final int KeyIsSetMinAllowSpeed = 7393;
    public static final int KeyIsSetNetSchedulerBlockHostErrIpCount = 7394;
    public static final int KeyIsSetOnlyUseCdn = 7216;
    public static final int KeyIsSetOpenTimeOut = 3;
    public static final int KeyIsSetPcdnAuto = 12;
    public static final int KeyIsSetPlayInfoSeekAction = 7338;
    public static final int KeyIsSetPreconnectState = 8223;
    public static final int KeyIsSetPreloadParallelNum = 102;
    public static final int KeyIsSetRWTimeOut = 2;
    public static final int KeyIsSetSettingsDomain = 9401;
    public static final int KeyIsSetSocketRecvBuffer = 7401;
    public static final int KeyIsSetSpeedSampleInterval = 7368;
    public static final int KeyIsSetTryCount = 5;
    public static final int KeyIsSetUseNewSingSpeedTest = 7400;
    public static final int KeyIsSetVdpExtDynamicInfo = 11006;
    public static final int KeyIsSetVdpExtGlobalInfo = 11001;
    public static final int KeyIsSkipCDNBeforeExpiredSec = 7421;
    public static final int KeyIsSocketIdleTimeout = 702;
    public static final int KeyIsSocketSendBufferKB = 7220;
    public static final int KeyIsSocketTrainingCenterConfigStr = 7398;
    public static final int KeyIsSpeedCoefficientValue = 1507;
    public static final int KeyIsSpeedEngineSetting = 8226;
    public static final int KeyIsSpeedInfo = 2;
    public static final int KeyIsSpeedTestSampledByTime = 700;
    public static final int KeyIsSpeedTestSampledByTimeV2 = 702;
    public static final int KeyIsStoIoWriteLimitKBTh1 = 10004;
    public static final int KeyIsStoIoWriteLimitKBTh2 = 10005;
    public static final int KeyIsStoMaxIdleTimeSec = 10006;
    public static final int KeyIsStoPlayDldWinSizeKBLS = 10002;
    public static final int KeyIsStoPlayDldWinSizeKBNM = 10001;
    public static final int KeyIsStoRingBufferSizeKB = 10003;
    public static final int KeyIsStoStrategyConfig = 10007;
    public static final int KeyIsStoUpdateCacheDir = 7437;
    public static final int KeyIsStorageLog = 1005;
    public static final int KeyIsTTNetLoaderCronetBufSizeKB = 7349;
    public static final int KeyIsTTQuicHeCacheDir = 6513;
    public static final int KeyIsTaskFail = 20;
    public static final int KeyIsTaskLog = 0;
    public static final int KeyIsTaskOpen = 24;
    public static final int KeyIsTemporaryOptStr = 7502;
    public static final int KeyIsThreadPoolIdleTTLSecond = 7414;
    public static final int KeyIsThreadPoolMinCount = 7415;
    public static final int KeyIsThreadStackSizeLevel = 7412;
    public static final int KeyIsUpdateCacheFileInternal = 7436;
    public static final int KeyIsUpdateNetworkScore = 7409;
    public static final int KeyIsUpdateNetworkStrength = 7410;
    public static final int KeyIsVdpABTestId = 7223;
    public static final int KeyIsVdpGroupId = 7224;
    public static final int KeyIsWriteFileNotifyIntervalMS = 110;
    public static final int LogInfoKeyIsPcdnTaskLog = 13;
    public static final long LongValueViaConfigNotReady = -998;
    public static final long LongValueViaUnknownKey = -1;
    public static final int S_FAIL = -1;
    public static final int S_OK = 0;
    private static final String TAG = "AVMDLDataLoader";
    private static boolean isSupportQueryEncode = true;
    private static Context mGlobalApplicationContext = null;
    private static volatile AVMDLDataLoader mInstance = null;
    public static Boolean mIsByteMediaNetInit = Boolean.FALSE;
    private static volatile boolean mIsLibraryLoaded = false;
    private static volatile boolean mIsMdlByteMediaNetPluginLoaded = false;
    private static volatile boolean mIsMdlTtnetPluginLoaded = false;
    private static String mLoadFailMsg = "";
    private boolean isSupportGetAuth;
    private AVMDLDataLoaderConfigure mConfigure;
    private MDLDownloaderCallback mDownloaderCallback;
    private long mEndTime;
    private LoaderListener mEventListener;
    private long mHandle;
    private AVMDLDataLoaderListener mLiveListener;
    private Map<Integer, MDLDownloader> mMDLDownloaderMap;
    private Thread mMsgThread;
    private final ReentrantReadWriteLock.ReadLock mReadLock;
    private final ReentrantReadWriteLock mReadWritedLock;
    private long mSartTime;
    private AVMDLStartCompleteListener mStartCompleteListener;
    private volatile int mState;
    private AVMDLTaskEventListener mTaskListener;
    private AVMDLDataLoaderListener mVodListener;
    private Map<String, AVMDLCopyOperation> mWaitingCopyItem;
    private final ReentrantReadWriteLock.WriteLock mWriteLock;
    private Handler mHandler = null;
    private Handler mLogHandler = null;
    private IAVMDLLibraryLoader mPluginLibraryLoader = null;

    /* renamed from: com.ss.mediakit.medialoader.AVMDLDataLoader$1 */
    public class AnonymousClass1 extends Thread {
        final /* synthetic */ Handler.Callback val$_cb;

        public AnonymousClass1(Handler.Callback callback) {
            callback = callback;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (Looper.myLooper() == null) {
                Looper.prepare();
            }
            AVMDLDataLoader.this.mLogHandler = new Handler(callback);
            Looper.loop();
        }
    }

    /* renamed from: com.ss.mediakit.medialoader.AVMDLDataLoader$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AVMDLDataLoader aVMDLDataLoader = AVMDLDataLoader.this;
            aVMDLDataLoader.getDownloader(-1, aVMDLDataLoader.mDownloaderCallback);
            AVMDLDataLoader.this.startInternal();
        }
    }

    public class MDLDownloader {
        private static final String TAG = "MDLDownloader";
        private MDLDownloadConfig mConfig;

        /* renamed from: com.ss.mediakit.medialoader.AVMDLDataLoader$MDLDownloader$1 */
        public class AnonymousClass1 extends MDLDownloadTask {
            private int mBid;
            private long mDlHandler;
            private long mMdlMgr;
            final /* synthetic */ long val$dlHandler;
            final /* synthetic */ int val$taskBid;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(int i, long j) {
                super();
                this.val$taskBid = i;
                this.val$dlHandler = j;
                this.mBid = i;
                this.mMdlMgr = AVMDLDataLoader.this.mHandle;
                this.mDlHandler = j;
            }

            @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
            public int asyncStart(MDLTaskCallback mDLTaskCallback) {
                return AVMDLDataLoader._dhAsyncStart(this.mMdlMgr, this.mDlHandler, mDLTaskCallback);
            }

            @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
            public String getValue(String str) {
                return AVMDLDataLoader._dhGetValue(this.mMdlMgr, this.mDlHandler, str);
            }

            @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
            public int read(long j, int i, byte[] bArr, int i2) {
                return AVMDLDataLoader._dhRead(this.mMdlMgr, this.mDlHandler, j, i, bArr, i2);
            }

            @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
            public int setValue(String str, String str2) {
                return AVMDLDataLoader._dhSetValue(this.mMdlMgr, this.mDlHandler, str, str2);
            }

            @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
            public int stop(int i) {
                long j = this.mDlHandler;
                if (j <= 0) {
                    return -1;
                }
                int i_dhStop = AVMDLDataLoader._dhStop(this.mMdlMgr, j, i);
                AVMDLDataLoader._dmDeleteHandler(this.mMdlMgr, this.mBid, this.mDlHandler);
                this.mDlHandler = 0L;
                return i_dhStop;
            }
        }

        public class MDLDownloadConfig {
            public long mBid;
            public Map<String, String> mOptions;

            public MDLDownloadConfig(long j, String str) {
                this.mBid = j;
                AVMDLLog.d(MDLDownloader.TAG, "MDLDownloadConfig mBid: " + this.mBid);
            }
        }

        public class MDLDownloadTask {
            public MDLDownloadTask() {
            }

            public int asyncStart(MDLTaskCallback mDLTaskCallback) {
                return -1;
            }

            public String getValue(String str) {
                return null;
            }

            public int read(long j, int i, byte[] bArr, int i2) {
                return -1;
            }

            public int setValue(String str, String str2) {
                return -1;
            }

            public int stop(int i) {
                return -1;
            }
        }

        public class MDLTaskCallback {
            public MDLTaskCallback() {
            }

            public int onData(int i, long j, long j2, byte[] bArr) {
                return 0;
            }

            public int onError(int i, int i2, String str) {
                return 0;
            }

            public int onInfos(int i, String str, String str2) {
                return 0;
            }

            public int onResponse(int i, int i2, long j, String str) {
                return 0;
            }
        }

        public MDLDownloader() {
        }

        public int Init(int i, String str, MDLDownloaderCallback mDLDownloaderCallback) {
            this.mConfig = new MDLDownloadConfig(i, str);
            return AVMDLDataLoader._dmBussinessInit(AVMDLDataLoader.this.mHandle, i, str, mDLDownloaderCallback);
        }

        public MDLDownloadTask createTask(int i, String str, Map<String, String> map, Map<String, String> map2, String str2) {
            long j_dmCreateHandler = AVMDLDataLoader._dmCreateHandler(AVMDLDataLoader.this.mHandle, i, str, map, map2, str2);
            AVMDLLog.d(TAG, "createHandler dlHandler: " + j_dmCreateHandler);
            if (j_dmCreateHandler == 0) {
                AVMDLLog.d(TAG, "createHandler dlHandler = 0 ");
                return null;
            }
            AnonymousClass1 anonymousClass1 = new MDLDownloadTask(i, j_dmCreateHandler) { // from class: com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.1
                private int mBid;
                private long mDlHandler;
                private long mMdlMgr;
                final /* synthetic */ long val$dlHandler;
                final /* synthetic */ int val$taskBid;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(int i2, long j_dmCreateHandler2) {
                    super();
                    this.val$taskBid = i2;
                    this.val$dlHandler = j_dmCreateHandler2;
                    this.mBid = i2;
                    this.mMdlMgr = AVMDLDataLoader.this.mHandle;
                    this.mDlHandler = j_dmCreateHandler2;
                }

                @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
                public int asyncStart(MDLTaskCallback mDLTaskCallback) {
                    return AVMDLDataLoader._dhAsyncStart(this.mMdlMgr, this.mDlHandler, mDLTaskCallback);
                }

                @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
                public String getValue(String str3) {
                    return AVMDLDataLoader._dhGetValue(this.mMdlMgr, this.mDlHandler, str3);
                }

                @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
                public int read(long j, int i2, byte[] bArr, int i22) {
                    return AVMDLDataLoader._dhRead(this.mMdlMgr, this.mDlHandler, j, i2, bArr, i22);
                }

                @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
                public int setValue(String str3, String str22) {
                    return AVMDLDataLoader._dhSetValue(this.mMdlMgr, this.mDlHandler, str3, str22);
                }

                @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
                public int stop(int i2) {
                    long j = this.mDlHandler;
                    if (j <= 0) {
                        return -1;
                    }
                    int i_dhStop = AVMDLDataLoader._dhStop(this.mMdlMgr, j, i2);
                    AVMDLDataLoader._dmDeleteHandler(this.mMdlMgr, this.mBid, this.mDlHandler);
                    this.mDlHandler = 0L;
                    return i_dhStop;
                }
            };
            AVMDLLog.d(TAG, "new MDLDownloadTask");
            AVMDLLog.d(TAG, "task != null");
            return anonymousClass1;
        }

        public String getValue(int i, String str) {
            return AVMDLDataLoader._dmGetValue(AVMDLDataLoader.this.mHandle, i, str);
        }

        public int setValue(int i, String str, String str2) {
            return AVMDLDataLoader._dmSetValue(AVMDLDataLoader.this.mHandle, i, str, str2);
        }
    }

    public class MDLDownloaderCallback {
        public MDLDownloaderCallback() {
        }

        public int onInfos(int i, int i2, long j, String str) {
            return 0;
        }
    }

    private AVMDLDataLoader(AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure) throws Exception {
        this.mState = -1;
        this.mConfigure = null;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWritedLock = reentrantReadWriteLock;
        this.mMsgThread = null;
        this.isSupportGetAuth = true;
        this.mStartCompleteListener = null;
        this.mWaitingCopyItem = new HashMap();
        this.mTaskListener = null;
        this.mMDLDownloaderMap = new HashMap();
        initNativeHandle();
        this.mReadLock = reentrantReadWriteLock.readLock();
        this.mWriteLock = reentrantReadWriteLock.writeLock();
        if (this.mHandle == 0) {
            throw new Exception("create native mdl fail");
        }
        initLogThread(this);
        this.mConfigure = aVMDLDataLoaderConfigure;
        this.mState = 0;
        this.isSupportGetAuth = true;
    }

    private static native void _addDataSource(long j, int i, String str);

    private static native void _cancel(long j, String str);

    private static native void _cancelAll(long j);

    private static native void _cancelAllPreloadWaitReqs(long j);

    private static native void _cleanCacheDir(long j, long j2);

    private static native void _cleanSpecifiedCacheDir(long j, String str, int i);

    private static native void _clearAllCaches(long j);

    private static native long _clearAndGetCachesByUsedTime(long j, long j2, int i);

    private static native void _clearCachesByUsedTime(long j, long j2);

    private static native void _clearNetinfoCache(long j);

    private static native void _close(long j);

    private static native int _copyFile(long j, String str, String str2);

    private static native long _copyFile64(long j, String str, String str2);

    private static native int _copyFileWithCustomDir(long j, String str, String str2, String str3);

    private static native long _copyFileWithCustomDir64(long j, String str, String str2, String str3);

    private static native int _copyFileWithForceFlag(long j, String str, String str2, int i);

    private static native long _copyFileWithForceFlag64(long j, String str, String str2, int i);

    private void _copyInternal(AVMDLCopyOperation aVMDLCopyOperation) {
        long jCopyFile = TextUtils.isEmpty(aVMDLCopyOperation.mCustomDir) ? copyFile(aVMDLCopyOperation.mFileKey, aVMDLCopyOperation.mDestPath, aVMDLCopyOperation.mForceCopyUnfinished) : copyFile(aVMDLCopyOperation.mFileKey, aVMDLCopyOperation.mCustomDir, aVMDLCopyOperation.mDestPath);
        AVMDLFileInfo cacheInfo = getCacheInfo(aVMDLCopyOperation.mFileKey);
        if (cacheInfo == null) {
            AVMDLCopyOperationListener aVMDLCopyOperationListener = aVMDLCopyOperation.mListener;
            if (aVMDLCopyOperationListener != null) {
                aVMDLCopyOperationListener.onCopyComplete(false, -5, "copy failed. file info null " + jCopyFile);
                return;
            }
            return;
        }
        AVMDLCopyOperationListener aVMDLCopyOperationListener2 = aVMDLCopyOperation.mListener;
        if (aVMDLCopyOperationListener2 != null) {
            aVMDLCopyOperationListener2.onFileInfo(cacheInfo);
        }
        AVMDLLog.d(TAG, "copy file result: " + jCopyFile);
        AVMDLCopyOperationListener aVMDLCopyOperationListener3 = aVMDLCopyOperation.mListener;
        if (aVMDLCopyOperationListener3 != null) {
            if (jCopyFile == cacheInfo.mCacheSize || jCopyFile == cacheInfo.mContentLenght || jCopyFile == 0) {
                aVMDLCopyOperationListener3.onCopyComplete(true, 0, "copy success.");
                return;
            }
            aVMDLCopyOperationListener3.onCopyComplete(false, -5, "copy failed.copy error code " + jCopyFile);
        }
    }

    private final native long _create();

    public static native int _dhAsyncStart(long j, long j2, MDLDownloader.MDLTaskCallback mDLTaskCallback);

    public static native String _dhGetValue(long j, long j2, String str);

    public static native int _dhRead(long j, long j2, long j3, int i, byte[] bArr, int i2);

    public static native int _dhSetValue(long j, long j2, String str, String str2);

    public static native int _dhStop(long j, long j2, int i);

    public static native int _dmBussinessInit(long j, int i, String str, MDLDownloaderCallback mDLDownloaderCallback);

    public static native long _dmCreateHandler(long j, int i, String str, Map<String, String> map, Map<String, String> map2, String str2);

    public static native int _dmDeleteHandler(long j, int i, long j2);

    public static native String _dmGetValue(long j, int i, String str);

    public static native int _dmSetValue(long j, int i, String str, String str2);

    private static native void _downloadResource(long j, String str);

    private static native String _encodeUrl(String str, int i);

    private static native void _forceClearAllCaches(long j);

    private static native void _forceRemoveCacheFile(long j, String str);

    private static native String _getAuth(long j, String str);

    private static native String _getCDNLog(long j, String str);

    private static native long _getContinueCacheSize(long j, String str, int i, long j2);

    private static native int _getIsFileCacheComplete(long j, String str);

    private static native long _getLongValue(long j, int i);

    private static native long _getLongValueByStr(long j, String str, int i);

    private static native long _getLongValueByStrStr(long j, String str, String str2, int i);

    private static native String _getStringValue(long j, int i);

    private static native String _getStringValueByStr(long j, String str, int i);

    private static native String _getStringValueByStrStr(long j, String str, String str2, int i);

    private static native int _haveRunningPlayTask(long j, String str);

    private static native void _makeFileAutoDeleteFlag(long j, String str, int i);

    private static native String _makeTsFileKey(String str, String str2);

    private static native int _onCellularAlwaysUp(long j, long j2, int i);

    private static native int _onInitMultiNetworkEnv(long j, int i);

    @Deprecated
    private static native void _p2pPredown(long j, String str);

    private static native void _preConnectByHost(long j, String str, int i);

    private static native void _preloadGroupResource(long j, String str, String str2, long j2, long j3);

    private static native void _preloadResource(long j, String str, long j2);

    private static native void _preloadResourceWithOffset(long j, String str, long j2, long j3);

    private static native void _removeCacheFile(long j, String str);

    private static native void _resetPreloadTraceId(long j, String str);

    private static native void _resumeFileWriteIO(long j);

    private static native void _setInt64Value(long j, int i, long j2);

    private static native void _setInt64ValueByStrKey(long j, int i, String str, long j2);

    private static native void _setIntValue(long j, int i, int i2);

    private static native void _setStringValue(long j, int i, String str);

    private static native int _start(long j);

    private static native void _stop(long j);

    private static native void _suspendedDownload(long j, String str);

    private static native int _tryDownloadPlayReqByKey(long j, String str);

    private static native void _updateDNSInfo(long j, String str, String str2, long j2, String str3, int i);

    private static native int _writeDataToFile(long j, String str, long j2, long j3, int i, byte[] bArr);

    private void copyInternal(AVMDLCopyOperation aVMDLCopyOperation) {
        AVMDLCopyOperationListener aVMDLCopyOperationListener;
        if (aVMDLCopyOperation == null || TextUtils.isEmpty(aVMDLCopyOperation.mFileKey) || TextUtils.isEmpty(aVMDLCopyOperation.mDestPath)) {
            AVMDLLog.d(TAG, "copy file invalid filekey or destpath is null");
            if (aVMDLCopyOperation == null || (aVMDLCopyOperationListener = aVMDLCopyOperation.mListener) == null) {
                return;
            }
            aVMDLCopyOperationListener.onCopyComplete(false, -1, "invalid parameter");
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    int i_getIsFileCacheComplete = _getIsFileCacheComplete(j, aVMDLCopyOperation.mFileKey);
                    if (i_getIsFileCacheComplete == 1) {
                        _copyInternal(aVMDLCopyOperation);
                    } else if (i_getIsFileCacheComplete == -1) {
                        AVMDLCopyOperationListener aVMDLCopyOperationListener2 = aVMDLCopyOperation.mListener;
                        if (aVMDLCopyOperationListener2 != null) {
                            aVMDLCopyOperationListener2.onCopyComplete(false, -6, "cache file read writer failed.");
                        }
                    } else if (aVMDLCopyOperation.mForceCopyUnfinished) {
                        _copyInternal(aVMDLCopyOperation);
                    } else if (aVMDLCopyOperation.mWaitIfCaching) {
                        int i_haveRunningPlayTask = _haveRunningPlayTask(this.mHandle, aVMDLCopyOperation.mFileKey);
                        AVMDLLog.d(TAG, "try download play " + aVMDLCopyOperation.mFileKey + " result: " + i_haveRunningPlayTask);
                        if (i_haveRunningPlayTask > 0) {
                            this.mWaitingCopyItem.put(aVMDLCopyOperation.mFileKey, aVMDLCopyOperation);
                        } else {
                            AVMDLCopyOperationListener aVMDLCopyOperationListener3 = aVMDLCopyOperation.mListener;
                            if (aVMDLCopyOperationListener3 != null) {
                                aVMDLCopyOperationListener3.onCopyComplete(false, -4, "file key not playing.");
                            }
                        }
                    } else {
                        AVMDLCopyOperationListener aVMDLCopyOperationListener4 = aVMDLCopyOperation.mListener;
                        if (aVMDLCopyOperationListener4 != null) {
                            aVMDLCopyOperationListener4.onCopyComplete(false, -3, "cache not finish.");
                        }
                    }
                }
                this.mWriteLock.unlock();
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
                AVMDLCopyOperationListener aVMDLCopyOperationListener5 = aVMDLCopyOperation.mListener;
                if (aVMDLCopyOperationListener5 != null) {
                    aVMDLCopyOperationListener5.onCopyComplete(false, -2, "medialoader not running");
                }
                this.mWriteLock.unlock();
            }
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
    }

    private String createFilePathBaseDir(String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        if (str.charAt(str.length() - 1) == '/') {
            str3 = str + str2;
        } else {
            str3 = str + "/" + str2;
        }
        if (!TextUtils.isEmpty(str3)) {
            File file = new File(str3);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return str3;
    }

    private String encodeUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static Context getApplicationContext() {
        Context context;
        synchronized (AVMDLDataLoader.class) {
            context = mGlobalApplicationContext;
        }
        return context;
    }

    public static AVMDLDataLoader getInstance() {
        if (mInstance == null) {
            synchronized (AVMDLDataLoader.class) {
                if (mInstance == null) {
                    try {
                        mInstance = new AVMDLDataLoader(null);
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.e("ttmdljava", "create native exception" + e);
                        mInstance = null;
                    }
                }
            }
        }
        return mInstance;
    }

    public static synchronized String getLoadFailMsg() {
        return mLoadFailMsg;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String getProxyUrl() {
        /*
            r5 = this;
            java.lang.String r0 = "----try get proxyaddr"
            java.lang.String r1 = "AVMDLProxy"
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r0)
            java.lang.String r0 = "http.proxyHost"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "proxy host:"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r2)
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L66
            java.lang.String r2 = "http.proxyPort"
            java.lang.String r2 = java.lang.System.getProperty(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "proxy port:"
            r3.append(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r3)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L66
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "http://"
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = ":"
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = "/"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            goto L67
        L66:
            r0 = 0
        L67:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "****end get proxyaddr, result:"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.medialoader.AVMDLDataLoader.getProxyUrl():java.lang.String");
    }

    private void handleCopyMsg(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        if (aVMDLDataLoaderNotifyInfo == null || TextUtils.isEmpty(aVMDLDataLoaderNotifyInfo.logInfo)) {
            return;
        }
        int i = aVMDLDataLoaderNotifyInfo.what;
        if (i == 3 || i == 51) {
            String[] strArrSplit = aVMDLDataLoaderNotifyInfo.logInfo.split(",");
            if (strArrSplit.length < 4) {
                return;
            }
            long jLongValue = Long.valueOf(strArrSplit[0]).longValue();
            long jLongValue2 = Long.valueOf(strArrSplit[1]).longValue();
            if (jLongValue2 > 0 || aVMDLDataLoaderNotifyInfo.what == 4) {
                String str = strArrSplit[2];
                if (this.mWaitingCopyItem.containsKey(str)) {
                    final AVMDLCopyOperation aVMDLCopyOperation = this.mWaitingCopyItem.get(str);
                    if (jLongValue != jLongValue2) {
                        if (aVMDLDataLoaderNotifyInfo.what == 51) {
                            if (_haveRunningPlayTask(this.mHandle, aVMDLCopyOperation.mFileKey) > 0) {
                                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.medialoader.oOooOęoOooOၑę
                                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                    public final String get() {
                                        return String.format(Locale.US, "have running playtask skip, %s", aVMDLCopyOperation.mFileKey);
                                    }
                                });
                                return;
                            }
                            AVMDLCopyOperationListener aVMDLCopyOperationListener = aVMDLCopyOperation.mListener;
                            if (aVMDLCopyOperationListener != null) {
                                aVMDLCopyOperationListener.onCopyComplete(false, -3, "copy failed.");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (aVMDLCopyOperation == null || TextUtils.isEmpty(aVMDLCopyOperation.mFileKey)) {
                        return;
                    }
                    long jCopyFile = copyFile(aVMDLCopyOperation.mFileKey, aVMDLCopyOperation.mDestPath, aVMDLCopyOperation.mForceCopyUnfinished);
                    AVMDLCopyOperationListener aVMDLCopyOperationListener2 = aVMDLCopyOperation.mListener;
                    if (aVMDLCopyOperationListener2 != null) {
                        if (jCopyFile == 0) {
                            aVMDLCopyOperationListener2.onCopyComplete(true, 0, "copy success.");
                        } else {
                            aVMDLCopyOperationListener2.onCopyComplete(false, -5, "copy failed.");
                        }
                    }
                }
            }
        }
    }

    private void hijack() {
        AVMDLLog.d("ttmdljava", "----hijack start");
        AVMDLDNSParser.processHijack();
        AVMDLLog.d("ttmdljava", "hijack clear net cache: ");
        clearNetinfoCache();
        AVMDLLog.d("ttmdljava", "****hijack end");
    }

    public static synchronized int init(boolean z) {
        try {
            if (mIsLibraryLoaded) {
                return 0;
            }
            mIsLibraryLoaded = z;
            if (!mIsLibraryLoaded) {
                if (!BoringsslLoaderWrapper.loadBoringssl()) {
                    Log.e("ttmn", "load boringssl fail!");
                }
                if (!VcnlibloadWrapper.tryLoadVcnlib()) {
                    Log.e("ttmn", "Can't load vcn ");
                }
                loadAVMDLBaseLibrary();
                try {
                    System.loadLibrary("avmdl");
                    mIsLibraryLoaded = true;
                } catch (UnsatisfiedLinkError e) {
                    mLoadFailMsg = "Can't load avmdl library: " + e;
                    Log.e("ttmn", "Can't load avmdl library: " + e);
                } catch (Throwable th) {
                    mLoadFailMsg = "other exception when loading avmdl library: " + th;
                    Log.e("ttmn", "other exception when loading avmdl library: " + th);
                }
                if (!VcnlibloadWrapper.tryLoadVcnverifylib()) {
                    Log.e("ttmn", "Can't load vcnverify lib ");
                }
                tryLoadTTNetLoaderPlugin();
                tryLoadByteMediaNetLoaderPlugin();
            }
            return !mIsLibraryLoaded ? -1 : 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void initApplicationContext(Context context) {
        synchronized (AVMDLDataLoader.class) {
            try {
                if (mGlobalApplicationContext == null) {
                    mGlobalApplicationContext = context;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void initByteMediaNetEnv(Context context, ClassLoader classLoader) {
        synchronized (AVMDLDataLoader.class) {
            if (mIsByteMediaNetInit.booleanValue()) {
                Log.e("bytemedianetinit", "has init, not need again");
                return;
            }
            try {
                Method method = Class.forName("com.ss.avframework.transport.ContextUtils").getMethod("initApplicationContext", Context.class);
                method.setAccessible(true);
                method.invoke(null, context);
                Log.e("bytemedianetinit", "init application context");
                Method method2 = Class.forName("com.ss.avframework.transport.JNIUtils").getMethod("setClassLoader", ClassLoader.class);
                method2.setAccessible(true);
                method2.invoke(null, classLoader);
                Log.e("bytemedianetinit", "init classloader");
                mIsByteMediaNetInit = Boolean.TRUE;
                Log.e("bytemedianetinit", "init bytemedianet suc");
            } catch (Throwable th) {
                Log.e("bytemedianetinit", "init bytemedianet exception, " + th.toString());
                Log.e("bytemedianetinit", "init bytemedianet exception,msg: " + th.getLocalizedMessage());
            }
        }
    }

    public static synchronized int initDependency() {
        try {
            if (!BoringsslLoaderWrapper.loadBoringssl()) {
                Log.e("ttmn", "load boringssl fail!");
            }
            if (!VcnlibloadWrapper.tryLoadVcnlib()) {
                Log.e("ttmn", "Can't load vcn ");
            }
            if (!VcnlibloadWrapper.tryLoadVcnverifylib()) {
                Log.e("ttmn", "Can't load vcnverify lib ");
            }
        } catch (Throwable th) {
            throw th;
        }
        return 0;
    }

    private void initLogThread(Handler.Callback callback) {
        if (this.mMsgThread == null) {
            AnonymousClass1 anonymousClass1 = new Thread() { // from class: com.ss.mediakit.medialoader.AVMDLDataLoader.1
                final /* synthetic */ Handler.Callback val$_cb;

                public AnonymousClass1(Handler.Callback callback2) {
                    callback = callback2;
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (Looper.myLooper() == null) {
                        Looper.prepare();
                    }
                    AVMDLDataLoader.this.mLogHandler = new Handler(callback);
                    Looper.loop();
                }
            };
            this.mMsgThread = anonymousClass1;
            anonymousClass1.setName("mdl_log_handler");
            this.mMsgThread.start();
        }
    }

    private void initNativeHandle() {
        if (this.mHandle != 0) {
            return;
        }
        try {
            this.mHandle = _create();
        } catch (Throwable th) {
            this.mHandle = 0L;
            th.printStackTrace();
        }
        if (this.mHandle == 0 || this.mHandler != null) {
            return;
        }
        if (Looper.myLooper() != null) {
            this.mHandler = new Handler(this);
        } else {
            this.mHandler = new Handler(Looper.getMainLooper(), this);
        }
    }

    public static synchronized int initWithLibraryManager() {
        try {
            if (mIsLibraryLoaded) {
                return 0;
            }
            if (AVMDLLibraryManager.loadLibraries()) {
                mIsLibraryLoaded = true;
            }
            return mIsLibraryLoaded ? 0 : -1;
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean isNotifyInfo(int i) {
        return i == 4 || i == 20 || i == 50 || i == 8 || i == 3 || i == 21 || i == 51 || i == 7 || i == 22 || i == 52 || i == 901 || i == 24 || i == 902;
    }

    public static boolean isVCBasekitStaticLinked() {
        return false;
    }

    public static synchronized void loadAVMDLBaseLibrary() {
        try {
            initDependency();
            try {
                try {
                    System.loadLibrary("avmdlbase");
                } catch (Throwable th) {
                    Log.e("ttmn", "other exception when loading avmdlbase library: " + th);
                }
            } catch (UnsatisfiedLinkError e) {
                Log.e("ttmn", "Can't load avmdlbase library: " + e);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static String makeTsFileKey(String str, String str2) {
        try {
            return _makeTsFileKey(str, str2);
        } catch (Exception e) {
            AVMDLLog.e(TAG, "makeTsFileKey failed, other reason:  " + e.getMessage());
            return null;
        } catch (UnsatisfiedLinkError e2) {
            AVMDLLog.e(TAG, "makeTsFileKey failed, native not support: " + e2.getMessage());
            return null;
        }
    }

    private boolean postMessage(AVMDLDataLoaderListener aVMDLDataLoaderListener, Message message) {
        Object obj;
        AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo;
        if (message.what == 701) {
            AVMDLLog.d("ttmdljava", "receive hijack err: ");
            hijack();
            return true;
        }
        if (aVMDLDataLoaderListener != null && (obj = message.obj) != null && (aVMDLDataLoaderNotifyInfo = (AVMDLDataLoaderNotifyInfo) obj) != null) {
            aVMDLDataLoaderListener.onNotify(aVMDLDataLoaderNotifyInfo);
        }
        return true;
    }

    public static String queryComponentEncode(String str) {
        if (isSupportQueryEncode && !TextUtils.isEmpty(str)) {
            AVMDLLog.d(TAG, "before encode, src: " + str);
            try {
                return _encodeUrl(str, 4);
            } catch (Exception e) {
                AVMDLLog.d(TAG, "query ComponentEncode:err " + e.getMessage());
                AVMDLLog.d(TAG, "query ComponentEncode:stacktrace " + e.getStackTrace());
            } catch (UnsatisfiedLinkError e2) {
                isSupportQueryEncode = false;
                AVMDLLog.d(TAG, "query ComponentEncode:err " + e2.getMessage());
                AVMDLLog.d(TAG, "query ComponentEncode:stacktrace " + e2.getStackTrace());
            }
        }
        return null;
    }

    private void setConfigureInternal(AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure) {
        if (this.mHandle == 0 || aVMDLDataLoaderConfigure == null) {
            return;
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mCacheDir)) {
            String strCreateFilePathBaseDir = createFilePathBaseDir(aVMDLDataLoaderConfigure.mCacheDir, "loaderFactory");
            if (!TextUtils.isEmpty(strCreateFilePathBaseDir)) {
                _setStringValue(this.mHandle, 9, strCreateFilePathBaseDir);
            }
            if (TextUtils.isEmpty(this.mConfigure.mNetCacheDir)) {
                aVMDLDataLoaderConfigure.mNetCacheDir = createFilePathBaseDir(aVMDLDataLoaderConfigure.mCacheDir, "netCache");
            }
            _setStringValue(this.mHandle, 0, aVMDLDataLoaderConfigure.mCacheDir);
        }
        if (!TextUtils.isEmpty(this.mConfigure.mNetCacheDir)) {
            _setStringValue(this.mHandle, KeyIsNetCacheDir, aVMDLDataLoaderConfigure.mNetCacheDir);
            String strCreateFilePathBaseDir2 = createFilePathBaseDir(aVMDLDataLoaderConfigure.mNetCacheDir, "ttquiche");
            aVMDLDataLoaderConfigure.mTTquicheCacheDir = strCreateFilePathBaseDir2;
            _setStringValue(this.mHandle, KeyIsTTQuicHeCacheDir, strCreateFilePathBaseDir2);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mAppInfo)) {
            _setStringValue(this.mHandle, 10, aVMDLDataLoaderConfigure.mAppInfo);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mDownloadDir)) {
            _setStringValue(this.mHandle, KeyIsDownloadDir, aVMDLDataLoaderConfigure.mDownloadDir);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mMdlExtensionOptsStr)) {
            _setStringValue(this.mHandle, KeyIsSetMdlExtensionOpts, aVMDLDataLoaderConfigure.mMdlExtensionOptsStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mMdlTTQuicHeOptsStr)) {
            _setStringValue(this.mHandle, KeyIsSetMdlTTQuicHeOpts, aVMDLDataLoaderConfigure.mMdlTTQuicHeOptsStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mTemporaryOptStr)) {
            _setStringValue(this.mHandle, KeyIsTemporaryOptStr, aVMDLDataLoaderConfigure.mTemporaryOptStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mN80OptsStr)) {
            _setStringValue(this.mHandle, KeyIsN80OptsStr, aVMDLDataLoaderConfigure.mN80OptsStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mSpeedEngineSetting)) {
            _setStringValue(this.mHandle, KeyIsSpeedEngineSetting, aVMDLDataLoaderConfigure.mSpeedEngineSetting);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mPrecisePreloadConfigStr)) {
            _setStringValue(this.mHandle, KeyIsPrecisePreloadConfig, aVMDLDataLoaderConfigure.mPrecisePreloadConfigStr);
        }
        _setIntValue(this.mHandle, KeyIsLiveSetP2pAllow, aVMDLDataLoaderConfigure.mLiveP2pAllow);
        _setIntValue(this.mHandle, 8000, aVMDLDataLoaderConfigure.mLiveLoaderType);
        _setIntValue(this.mHandle, KeyIsLiveWatchDurationThreshold, aVMDLDataLoaderConfigure.mLiveWatchDurationThreshold);
        _setIntValue(this.mHandle, KeyIsLiveCacheThresholdHttpToP2p, aVMDLDataLoaderConfigure.mLiveCacheThresholdHttpToP2p);
        _setIntValue(this.mHandle, KeyIsLiveCacheThresholdP2pToHttp, aVMDLDataLoaderConfigure.mLiveCacheThresholdP2pToHttp);
        _setIntValue(this.mHandle, KeyIsLiveMaxTrySwitchP2pTimes, aVMDLDataLoaderConfigure.mLiveMaxTrySwitchP2pTimes);
        _setIntValue(this.mHandle, KeyIsLiveWaitP2pReadyThreshold, aVMDLDataLoaderConfigure.mLiveWaitP2pReadyThreshold);
        _setIntValue(this.mHandle, KeyIsLiveMobileUploadAllow, aVMDLDataLoaderConfigure.mLiveMobileUploadAllow);
        _setIntValue(this.mHandle, KeyIsLiveMobileDownloadAllow, aVMDLDataLoaderConfigure.mLiveMobileDownloadAllow);
        _setIntValue(this.mHandle, KeyIsLiveRecvDataTimeout, aVMDLDataLoaderConfigure.mLiveRecvDataTimeout);
        _setStringValue(this.mHandle, KeyIsLiveContainerString, aVMDLDataLoaderConfigure.mLiveContainerString);
        _setIntValue(this.mHandle, 1, aVMDLDataLoaderConfigure.mMaxCacheSize);
        _setIntValue(this.mHandle, 2, aVMDLDataLoaderConfigure.mRWTimeOut);
        _setIntValue(this.mHandle, 3, aVMDLDataLoaderConfigure.mOpenTimeOut);
        _setIntValue(this.mHandle, 5, aVMDLDataLoaderConfigure.mTryCount);
        _setIntValue(this.mHandle, 7, aVMDLDataLoaderConfigure.mMaxCacheSize);
        _setIntValue(this.mHandle, 8, aVMDLDataLoaderConfigure.mLoaderFactoryMaxMemorySize);
        int i = aVMDLDataLoaderConfigure.mEnablePcdnAuto;
        if (i == 1) {
            _setIntValue(this.mHandle, 12, i);
        } else {
            _setIntValue(this.mHandle, 6, aVMDLDataLoaderConfigure.mLoaderType);
        }
        _setIntValue(this.mHandle, 102, aVMDLDataLoaderConfigure.mPreloadParallelNum);
        _setIntValue(this.mHandle, 800, aVMDLDataLoaderConfigure.mIsCloseFileCache);
        int i2 = aVMDLDataLoaderConfigure.mMaxCacheAge;
        if (i2 > 0) {
            _setIntValue(this.mHandle, 104, i2);
        }
        _setIntValue(this.mHandle, 111, aVMDLDataLoaderConfigure.mEnableMaxCacheAgeForAllDir);
        _setIntValue(this.mHandle, 1030, aVMDLDataLoaderConfigure.mPreloadStrategy);
        _setIntValue(this.mHandle, 1040, aVMDLDataLoaderConfigure.mPreloadWaitListType);
        _setIntValue(this.mHandle, 105, aVMDLDataLoaderConfigure.mEnablePreloadReUse);
        _setIntValue(this.mHandle, 700, aVMDLDataLoaderConfigure.mEnableExternDNS);
        _setIntValue(this.mHandle, 701, aVMDLDataLoaderConfigure.mEnableSocketReuse);
        _setIntValue(this.mHandle, 703, aVMDLDataLoaderConfigure.mControlCDNRangeType);
        _setIntValue(this.mHandle, 702, aVMDLDataLoaderConfigure.mSocketIdleTimeOut);
        _setIntValue(this.mHandle, 800, aVMDLDataLoaderConfigure.mIsCloseFileCache);
        _setIntValue(this.mHandle, 1502, aVMDLDataLoaderConfigure.mTestSpeedTypeVersion);
        _setIntValue(this.mHandle, 1504, aVMDLDataLoaderConfigure.mCheckSumLevel);
        _setIntValue(this.mHandle, 1505, aVMDLDataLoaderConfigure.mEncryptVersion);
        _setIntValue(this.mHandle, 1507, aVMDLDataLoaderConfigure.mSpeedCoefficientValue);
        _setIntValue(this.mHandle, 900, aVMDLDataLoaderConfigure.mMaxIpCountEachDomain);
        _setIntValue(this.mHandle, 901, aVMDLDataLoaderConfigure.mEnableIpBucket);
        _setIntValue(this.mHandle, 902, aVMDLDataLoaderConfigure.mErrorStateTrustTime);
        _setIntValue(this.mHandle, KeyIsEnablePreconnect, aVMDLDataLoaderConfigure.mEnablePreconnect);
        _setIntValue(this.mHandle, KeyIsPreconnectNum, aVMDLDataLoaderConfigure.mPreconnectNum);
        _setIntValue(this.mHandle, KeyIsEnableLoaderPreempt, aVMDLDataLoaderConfigure.mEnableLoaderPreempt);
        _setIntValue(this.mHandle, KeyIsNextDownloadThreshold, aVMDLDataLoaderConfigure.mNextDownloadThreshold);
        _setIntValue(this.mHandle, KeyIsSetOnlyUseCdn, aVMDLDataLoaderConfigure.mOnlyUseCdn);
        _setIntValue(this.mHandle, KeyIsAccessCheckLevel, aVMDLDataLoaderConfigure.mAccessCheckLevel);
        _setIntValue(this.mHandle, KeyIsEnableSessionReuse, aVMDLDataLoaderConfigure.mEnableSessionReuse);
        _setIntValue(this.mHandle, KeyIsIsMaxTlsVersion, aVMDLDataLoaderConfigure.mMaxTlsVersion);
        _setIntValue(this.mHandle, KeyIsIsCheckPreloadLevel, aVMDLDataLoaderConfigure.mCheckPreloadLevel);
        _setIntValue(this.mHandle, KeyIsLoaderFactoryXYLibValue, aVMDLDataLoaderConfigure.mXYLibValue);
        _setIntValue(this.mHandle, KeyIsEnableP2PPreDown, aVMDLDataLoaderConfigure.mEnableP2PPreDown);
        _setIntValue(this.mHandle, KeyIsEnablePlayLog, aVMDLDataLoaderConfigure.mEnablePlayLog);
        _setIntValue(this.mHandle, KeyIsEnableNetScheduler, aVMDLDataLoaderConfigure.mEnableNetScheduler);
        _setIntValue(this.mHandle, KeyIsEnableCacheReqRange, aVMDLDataLoaderConfigure.mEnableCacheReqRange);
        _setIntValue(this.mHandle, KeyIsNetSchedulerBlockAllNetErr, aVMDLDataLoaderConfigure.mNetSchedulerBlockAllNetErr);
        _setIntValue(this.mHandle, KeyIsNetSchedulerBlockErrCount, aVMDLDataLoaderConfigure.mNetSchedulerBlockErrCount);
        _setIntValue(this.mHandle, KeyIsNetSchedulerBlockDurationMs, aVMDLDataLoaderConfigure.mNetSChedulerBlockDurationMs);
        _setIntValue(this.mHandle, KeyIsFirstRangeLeftThreshold, aVMDLDataLoaderConfigure.mFirstRangeLeftThreshold);
        _setIntValue(this.mHandle, KeyIsSetNetSchedulerBlockHostErrIpCount, aVMDLDataLoaderConfigure.mNetSchedulerBlockHostIpErrCount);
        _setIntValue(this.mHandle, KeyIsMaxFileMemCacheSize, aVMDLDataLoaderConfigure.mMaxFileMemCacheSize);
        _setIntValue(this.mHandle, KeyIsMaxFileMemCacheNum, aVMDLDataLoaderConfigure.mMaxFileMemCacheNum);
        _setIntValue(this.mHandle, 110, aVMDLDataLoaderConfigure.mWriteFileNotifyIntervalMS);
        _setIntValue(this.mHandle, KeyIsP2PPredownPeerCount, aVMDLDataLoaderConfigure.mP2PPreDownPeerCount);
        _setIntValue(this.mHandle, KeyIsP2PFirstRangeLoaderType, aVMDLDataLoaderConfigure.mP2PFirstRangeLoaderType);
        int i3 = aVMDLDataLoaderConfigure.mSocketSendBufferKB;
        if (i3 > 0) {
            _setIntValue(this.mHandle, KeyIsSocketSendBufferKB, i3);
        }
        int i4 = aVMDLDataLoaderConfigure.mRingBufferSizeKB;
        if (i4 > 0) {
            _setIntValue(this.mHandle, KeyIsRingBufferSizeKB, i4);
        }
        _setIntValue(this.mHandle, KeyIsEnableFileCacheV2, aVMDLDataLoaderConfigure.mEnableFileCacheV2);
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mVdpABTestId)) {
            _setStringValue(this.mHandle, KeyIsVdpABTestId, aVMDLDataLoaderConfigure.mVdpABTestId);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mVdpGroupId)) {
            _setStringValue(this.mHandle, KeyIsVdpGroupId, aVMDLDataLoaderConfigure.mVdpGroupId);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mNetSchedulerConfigStr)) {
            _setStringValue(this.mHandle, KeyIsNetSchedulerConfigStr, aVMDLDataLoaderConfigure.mNetSchedulerConfigStr);
        }
        _setIntValue(this.mHandle, KeyIsAlogEnable, aVMDLDataLoaderConfigure.mAlogEnable);
        _setIntValue(this.mHandle, KeyIsEnableSyncDnsForPcdn, aVMDLDataLoaderConfigure.mEnableSyncDnsForPcdn);
        _setIntValue(this.mHandle, KeyIsEnableFileRingBuffer, aVMDLDataLoaderConfigure.mEnableFileRingBuffer);
        _setIntValue(this.mHandle, KeyIsEnableLazyBufferpool, aVMDLDataLoaderConfigure.mEnableLazyBufferpool);
        _setIntValue(this.mHandle, KeyIsEnableNewBufferpool, aVMDLDataLoaderConfigure.mEnableNewBufferpool);
        _setIntValue(this.mHandle, KeyIsNewBufferpoolBlockSize, aVMDLDataLoaderConfigure.mNewBufferPoolBlockSize);
        _setIntValue(this.mHandle, KeyIsNewBufferpoolResidentSize, aVMDLDataLoaderConfigure.mNewBufferPoolResidentSize);
        _setIntValue(this.mHandle, KeyIsNewBufferPoolGrowBlockCount, aVMDLDataLoaderConfigure.mNewBufferPoolGrowBlockCount);
        _setIntValue(this.mHandle, KeyIsEnableUseFileExtendLoaderBuffer, aVMDLDataLoaderConfigure.mEnableUseFileExtendLoaderBuffer);
        _setIntValue(this.mHandle, KeyIsMAXIPV6Num, aVMDLDataLoaderConfigure.mMaxIPV6Num);
        _setIntValue(this.mHandle, KeyIsMAXIPV4Num, aVMDLDataLoaderConfigure.mMaxIPV4Num);
        _setIntValue(this.mHandle, 1510, aVMDLDataLoaderConfigure.mForbidByPassCookie);
        _setIntValue(this.mHandle, KeyIsSessionTimeout, aVMDLDataLoaderConfigure.mSessionTimeout);
        _setIntValue(this.mHandle, KeyIsEnablePlayInfoCache, aVMDLDataLoaderConfigure.mEnablePlayInfoCache);
        _setIntValue(this.mHandle, KeyIsIsEnableDownloaderLog, aVMDLDataLoaderConfigure.mEnableDownloaderLog);
        _setIntValue(this.mHandle, KeyIsIsEnableTTNetLoader, aVMDLDataLoaderConfigure.mEnableTTNetLoader);
        _setIntValue(this.mHandle, KeyIsTTNetLoaderCronetBufSizeKB, aVMDLDataLoaderConfigure.mTTNetLoaderCronetBufSizeKB);
        _setIntValue(this.mHandle, KeyIsAllowTryTheLastUrl, aVMDLDataLoaderConfigure.mIsAllowTryTheLastUrl);
        _setIntValue(this.mHandle, KeyIsSetSpeedSampleInterval, aVMDLDataLoaderConfigure.mSpeedSampleInterval);
        _setIntValue(this.mHandle, KeyIsSetUseNewSingSpeedTest, aVMDLDataLoaderConfigure.mUseNewSpeedTestForSingle);
        _setIntValue(this.mHandle, KeyIsIsEnableTTQuicHeLoader, aVMDLDataLoaderConfigure.mEnableTTQuicHeLoader);
        _setIntValue(this.mHandle, KeyIsEnableTTQuicHeLoaderCheckWithNetworkTypeI32, aVMDLDataLoaderConfigure.mEnableTTQuicHeLoaderCheckWithNetworkType);
        _setIntValue(this.mHandle, KeyIsEnableIOManager, aVMDLDataLoaderConfigure.mEnableIOManager);
        _setIntValue(this.mHandle, KeyIsEnableLoaderSeek, aVMDLDataLoaderConfigure.mEnableLoaderSeek);
        _setIntValue(this.mHandle, KeyIsSetGlobalSpeedSampleInterval, aVMDLDataLoaderConfigure.mGlobalSpeedSampleInterval);
        _setIntValue(this.mHandle, KeyIsEnableDynamicSocketTimeout, aVMDLDataLoaderConfigure.mEnableDynamicTimeout);
        _setIntValue(this.mHandle, KeyIsInitialSocketTimeout, aVMDLDataLoaderConfigure.mSocketInitialTimeout);
        _setIntValue(this.mHandle, KeyIsMaxSocketReuseNum, aVMDLDataLoaderConfigure.mMaxSocketReuseCount);
        _setIntValue(this.mHandle, KeyIsSetEnableReportTaskLog, aVMDLDataLoaderConfigure.mEnableReportTaskLog);
        _setInt64Value(this.mHandle, KeyIsLoaderFactoryP2PStragetyLevel, aVMDLDataLoaderConfigure.mP2PStragetyLevel);
        _setInt64Value(this.mHandle, KeyIsConnectPoolStragetyValue, aVMDLDataLoaderConfigure.mConnectPoolStragetyValue);
        _setIntValue(this.mHandle, KeyIsMaxKeepAliveHostNum, aVMDLDataLoaderConfigure.mMaxAliveHostNum);
        _setIntValue(this.mHandle, KeyIsSetFileExtendSize, aVMDLDataLoaderConfigure.mFileExtendSizeKB);
        _setIntValue(this.mHandle, KeyIsSetMinAllowSpeed, aVMDLDataLoaderConfigure.mMinAllowSpeed);
        _setIntValue(this.mHandle, KeyIsSetEnableOwnVdpPreloadNotify, aVMDLDataLoaderConfigure.mEnableOwnVDPPreloadNotify);
        _setIntValue(this.mHandle, KeyIsEnableEarlyData, aVMDLDataLoaderConfigure.mEnableEarlyData);
        _setIntValue(this.mHandle, KeyIsEnableSpeedPredict, aVMDLDataLoaderConfigure.mEnableSpeedPredict);
        _setIntValue(this.mHandle, KeyIsEnableSpeedEngine, aVMDLDataLoaderConfigure.mEnableSpeedEngine);
        _setIntValue(this.mHandle, KeyIsEnableSpeedReport, aVMDLDataLoaderConfigure.mEnableSpeedReport);
        _setIntValue(this.mHandle, KeyIsEnableUseOriginalUrl, aVMDLDataLoaderConfigure.mEnableUseOriginalUrl);
        _setIntValue(this.mHandle, KeyIsEnableLoaderLogExtractUrls, aVMDLDataLoaderConfigure.mEnableLoaderLogExtractUrls);
        _setIntValue(this.mHandle, KeyIsMaxLoaderLogNum, aVMDLDataLoaderConfigure.mMaxLoaderLogNum);
        _setIntValue(this.mHandle, KeyIsCheckContentTypeMethod, aVMDLDataLoaderConfigure.mCheckContentTypeMethod);
        _setIntValue(this.mHandle, KeyIsThreadStackSizeLevel, aVMDLDataLoaderConfigure.mThreadStackSizeLevel);
        _setIntValue(this.mHandle, KeyIsEnableThreadPoolCheckIdle, aVMDLDataLoaderConfigure.mEnableThreadPoolCheckIdle);
        _setIntValue(this.mHandle, KeyIsThreadPoolIdleTTLSecond, aVMDLDataLoaderConfigure.mThreadPoolTTLSecond);
        _setIntValue(this.mHandle, KeyIsThreadPoolMinCount, aVMDLDataLoaderConfigure.mThreadPoolMinCount);
        _setIntValue(this.mHandle, KeyIsNonBlockRangeMode, aVMDLDataLoaderConfigure.mNonBlockRangeMode);
        int i5 = aVMDLDataLoaderConfigure.mNonBlockRangeMaxSizeKB;
        if (i5 > 0) {
            _setIntValue(this.mHandle, KeyIsNonBlockRangeMaxSizeKB, i5);
        }
        _setIntValue(this.mHandle, KeyIsNetUnreachableStopRetry, aVMDLDataLoaderConfigure.mNetUnreachableStopRetry);
        _setIntValue(this.mHandle, KeyIsEnableWaitNetReachable, aVMDLDataLoaderConfigure.mEnableWaitNetReachable);
        _setInt64Value(this.mHandle, KeyIsLoadMonitorMinAllowLoadSize, aVMDLDataLoaderConfigure.mMonitorMinAllowLoadSize);
        _setInt64Value(this.mHandle, KeyIsLoadMonitorTimeInternal, aVMDLDataLoaderConfigure.mMonitorTimeInternal);
        _setStringValue(this.mHandle, KeyIsSocketTrainingCenterConfigStr, aVMDLDataLoaderConfigure.mSocketTraingCenterConfigStr);
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mEnginePortraitStr)) {
            _setStringValue(this.mHandle, KeyIsEnginePortraitStr, aVMDLDataLoaderConfigure.mEnginePortraitStr);
        }
        _setStringValue(this.mHandle, KeyIsCacheDirListsStr, aVMDLDataLoaderConfigure.mCacheDirListsStr);
        _setStringValue(this.mHandle, KeyIsP2PConfigStr, aVMDLDataLoaderConfigure.mP2PConfigStr);
        _setIntValue(this.mHandle, KeyIsSetSocketRecvBuffer, aVMDLDataLoaderConfigure.mSocketRecvBufferSize);
        _setIntValue(this.mHandle, KeyIsEnableByteMediaNetLoader, aVMDLDataLoaderConfigure.mEnableByteMediaNetLoader);
        _setIntValue(this.mHandle, KeyIsByteMediaNetLoaderCronetBufSizeKB, aVMDLDataLoaderConfigure.mByteMediaNetLoaderCronetBufSizeKB);
        _setIntValue(this.mHandle, KeyIsEnableCellularUp, aVMDLDataLoaderConfigure.mEnableCellularUp);
        _setIntValue(this.mHandle, KeyIsCloseThreadPool, aVMDLDataLoaderConfigure.mCloseThreadPool);
        _setIntValue(this.mHandle, KeyIsMaxIpNum, aVMDLDataLoaderConfigure.mMaxIpNum);
        _setIntValue(this.mHandle, KeyIsIgnoreTextSpeedTest, aVMDLDataLoaderConfigure.mIgnoreTextSpeedTest);
        _setIntValue(this.mHandle, KeyIsEnableOptimizeRange, aVMDLDataLoaderConfigure.mEnableOptimizeRange);
        _setIntValue(this.mHandle, KeyIsCheckCacheDir, aVMDLDataLoaderConfigure.mCheckCacheDir);
        _setIntValue(this.mHandle, KeyIsEnableUseGroupId, aVMDLDataLoaderConfigure.mEnableUseGroupId);
        _setIntValue(this.mHandle, KeyIsEnableMissReasonRecord, aVMDLDataLoaderConfigure.mEnableMissReason);
        _setIntValue(this.mHandle, KeyIsPreloadInfoRecordMaxCnt, aVMDLDataLoaderConfigure.mPreloadInfoRecordMaxCnt);
        _setIntValue(this.mHandle, KeyIsEnableTraceidPreloadLog, aVMDLDataLoaderConfigure.mEnableTraceIdPreloadLog);
        int i6 = aVMDLDataLoaderConfigure.mCloseLocalServer;
        if (i6 > 0) {
            _setIntValue(this.mHandle, KeyIsCloseLocalServer, i6);
        }
        int i7 = aVMDLDataLoaderConfigure.mGetCookieTokenLevel;
        if (i7 > 0) {
            _setIntValue(this.mHandle, KeyIsGetCookieTokenLevel, i7);
        }
        _setIntValue(this.mHandle, KeyIsDisableRecentCache, aVMDLDataLoaderConfigure.mDisableRecentCache);
        _setIntValue(this.mHandle, KeyIsUpdateCacheFileInternal, aVMDLDataLoaderConfigure.mUpdateCacheFileInternal);
        _setIntValue(this.mHandle, KeyIsEnableCustomDirSearchAllPath, aVMDLDataLoaderConfigure.mEnableCustomDirSearchAllPath);
        _setIntValue(this.mHandle, 12001, aVMDLDataLoaderConfigure.mHlsTsFileKeyGenerateType);
        _setIntValue(this.mHandle, 12002, aVMDLDataLoaderConfigure.mEnableReportHeaders);
        _setIntValue(this.mHandle, 12003, aVMDLDataLoaderConfigure.mEnableDomainSpeed);
        _setIntValue(this.mHandle, 12004, aVMDLDataLoaderConfigure.mEnableDomainSpeedByRange);
        int i8 = aVMDLDataLoaderConfigure.mDomainSpeedTtl;
        if (i8 > 0) {
            _setIntValue(this.mHandle, KeyIsDomainSpeedTtl, i8);
        }
        _setStringValue(this.mHandle, KeyIsProtectCacheDirAvoidClear, aVMDLDataLoaderConfigure.mProtectCacheDirsStr);
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mBusinessDirControlConfigStr)) {
            _setStringValue(this.mHandle, KeyIsBusinessDirControlConfig, aVMDLDataLoaderConfigure.mBusinessDirControlConfigStr);
        }
        int i9 = aVMDLDataLoaderConfigure.mEnableEventInfo;
        if (i9 > 0) {
            _setIntValue(this.mHandle, KeyIsEnableEventInfo, i9);
        }
        int i10 = aVMDLDataLoaderConfigure.mDownLogMaxSize;
        if (i10 > 0) {
            _setIntValue(this.mHandle, KeyIsSetDownLogMaxSize, i10);
        }
        int i11 = aVMDLDataLoaderConfigure.mEnableStorageModule;
        if (i11 > 0) {
            _setIntValue(this.mHandle, 10000, i11);
            int i12 = aVMDLDataLoaderConfigure.mStoPlayDldWinSizeKBNM;
            if (i12 > 0) {
                _setIntValue(this.mHandle, 10001, i12);
            }
            int i13 = aVMDLDataLoaderConfigure.mStoPlayDldWinSizeKBLS;
            if (i13 > 0) {
                _setIntValue(this.mHandle, 10002, i13);
            }
            int i14 = aVMDLDataLoaderConfigure.mStoRingBufferSizeKB;
            if (i14 > 0) {
                _setIntValue(this.mHandle, 10003, i14);
            }
            int i15 = aVMDLDataLoaderConfigure.mStoIoWriteLimitKBTh1;
            if (i15 > 0) {
                _setIntValue(this.mHandle, 10004, i15);
            }
            int i16 = aVMDLDataLoaderConfigure.mStoMaxIdleTimeSec;
            if (i16 > 0) {
                _setIntValue(this.mHandle, 10006, i16);
            }
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mStoStrategyConfig)) {
            _setStringValue(this.mHandle, 10007, aVMDLDataLoaderConfigure.mStoStrategyConfig);
        }
        int i17 = aVMDLDataLoaderConfigure.mStoIoWriteLimitKBTh2;
        if (i17 > 0) {
            _setIntValue(this.mHandle, 10005, i17);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mP2PCostTag)) {
            _setStringValue(this.mHandle, KeyIsP2PCostTag, aVMDLDataLoaderConfigure.mP2PCostTag);
        }
        _setIntValue(this.mHandle, KeyIsIgnorePlayInfo, aVMDLDataLoaderConfigure.mIgnorePlayInfo);
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mSettingsDomain)) {
            _setStringValue(this.mHandle, KeyIsSetSettingsDomain, aVMDLDataLoaderConfigure.mSettingsDomain);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mDmDomain)) {
            _setStringValue(this.mHandle, KeyIsSetDMDomain, aVMDLDataLoaderConfigure.mDmDomain);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mForesightDomain)) {
            _setStringValue(this.mHandle, KeyIsSetForesightDomain, aVMDLDataLoaderConfigure.mForesightDomain);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mDomains)) {
            _setStringValue(this.mHandle, KeyIsSetDomains, aVMDLDataLoaderConfigure.mDomains);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mKeyDomain)) {
            _setStringValue(this.mHandle, KeyIsSetKeyDomain, aVMDLDataLoaderConfigure.mKeyDomain);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mKeyToken)) {
            _setStringValue(this.mHandle, KeyIsSetKeyToken, aVMDLDataLoaderConfigure.mKeyToken);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mDynamicPreconnectConfigStr)) {
            _setStringValue(this.mHandle, KeyIsDynamicPreconnectConfigStr, aVMDLDataLoaderConfigure.mDynamicPreconnectConfigStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mCustomUA)) {
            _setStringValue(this.mHandle, KeyIsCustomUA, aVMDLDataLoaderConfigure.mCustomUA);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mFileRingBufferOptStr)) {
            _setStringValue(this.mHandle, KeyIsFileRingBufferOptStr, aVMDLDataLoaderConfigure.mFileRingBufferOptStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mFileKeyRule)) {
            _setStringValue(this.mHandle, 12000, aVMDLDataLoaderConfigure.mFileKeyRule);
        }
        _setIntValue(this.mHandle, KeyIsEnableOkHttpLoader, aVMDLDataLoaderConfigure.mEnableOkHttpLoader);
        _setIntValue(this.mHandle, 11000, aVMDLDataLoaderConfigure.mEnableP2pUpload);
        _setIntValue(this.mHandle, 11002, aVMDLDataLoaderConfigure.mDevDiskSizeMB);
        _setIntValue(this.mHandle, 11004, aVMDLDataLoaderConfigure.mDevMemorySizeMB);
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mVdpExtGlobalInfo)) {
            _setStringValue(this.mHandle, 11001, aVMDLDataLoaderConfigure.mVdpExtGlobalInfo);
        }
        _setIntValue(this.mHandle, KeyIsEnableMultiDownloadPath, aVMDLDataLoaderConfigure.mEnableMultiDownloadPath);
        _setIntValue(this.mHandle, KeyIsEnableFileMutexOptimize, aVMDLDataLoaderConfigure.mEnableFileMutexOptimize);
        _setIntValue(this.mHandle, KeyIsSkipCDNBeforeExpiredSec, aVMDLDataLoaderConfigure.mSkipCDNBeforeExpiredSec);
        _setIntValue(this.mHandle, KeyIsNetUnreachableTimeout, aVMDLDataLoaderConfigure.mNetUnreachableTimeout);
        int i18 = aVMDLDataLoaderConfigure.mDeviceScoreEx;
        if (i18 > 0) {
            _setIntValue(this.mHandle, KeyIsDeviceScoreEx, i18);
        }
        int i19 = aVMDLDataLoaderConfigure.mSessionCacheInterval;
        if (i19 > 0) {
            _setIntValue(this.mHandle, KeyIsSessionCacheInterval, i19);
        }
        int i20 = aVMDLDataLoaderConfigure.mFileManagerInterval;
        if (i20 > 0) {
            _setIntValue(this.mHandle, KeyIsFileManagerInterval, i20);
        }
        AVMDLDNSParser.setIntValue(0, this.mConfigure.mDNSMainType);
        AVMDLDNSParser.setIntValue(1, this.mConfigure.mDNSBackType);
        AVMDLDNSParser.setIntValue(2, this.mConfigure.mDefaultExpiredTime);
        AVMDLDNSParser.setIntValue(3, this.mConfigure.mMainToBackUpDelayedTime);
    }

    public static void setOkhttpClient(OkHttpClient okHttpClient) {
        AVMDLHttpExcutor.setOkHttpClient(okHttpClient);
    }

    public void startInternal() {
        this.mWriteLock.lock();
        try {
            if (this.mState != 1) {
                initLogThread(this);
                if (this.mHandle != 0) {
                    tryLoadP2pPluginInternal();
                    tryLoadQuicPluginInternal();
                    setConfigureInternal(this.mConfigure);
                    if (_start(this.mHandle) >= 0) {
                        this.mState = 1;
                    }
                }
            }
            this.mWriteLock.unlock();
            if (this.mConfigure.mEnableBenchMarkIOSpeed > 0) {
                int iTestFileIOSpeed = testFileIOSpeed();
                AVMDLLog.d("BENCHMARKIO", String.format(Locale.US, "test io average speed:%d", Integer.valueOf(iTestFileIOSpeed)));
                if (iTestFileIOSpeed > 0) {
                    setIntValue(1508, iTestFileIOSpeed);
                }
            }
            AVMDLStartCompleteListener aVMDLStartCompleteListener = this.mStartCompleteListener;
            if (aVMDLStartCompleteListener != null) {
                aVMDLStartCompleteListener.onStartComplete();
            }
            if (this.mState == 1 && this.mConfigure.mEnableCellularUp > 0) {
                AVMDLLog.d(TAG, "start try up cellular");
                AVMDLMultiNetwork.alwayUpCellular(getApplicationContext());
                AVMDLLog.d(TAG, "end try up cellular");
            }
            AVMDLMultiNetwork.registerNetworkChangeCallback(getApplicationContext());
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
    }

    private double testFileIO(String str, int i, RandomAccessFile randomAccessFile) throws Exception {
        if (TextUtils.isEmpty(str)) {
            return -1.0d;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        randomAccessFile.seek(i);
        byte[] bArr = new byte[4096];
        for (int i2 = 0; i2 < 200; i2++) {
            Thread.sleep(5);
            randomAccessFile.write(bArr, 0, 1024);
        }
        long jCurrentTimeMillis2 = (System.currentTimeMillis() - jCurrentTimeMillis) - 1000;
        if (jCurrentTimeMillis2 <= 0) {
            return -1.0d;
        }
        AVMDLLog.d("BENCHMARKIO", String.format(Locale.US, "size:%d costtime:%d", 819200, Long.valueOf(jCurrentTimeMillis2)));
        return 819200 / jCurrentTimeMillis2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private int testFileIOSpeed() {
        int i;
        double d;
        double dTestFileIO;
        if (TextUtils.isEmpty(this.mConfigure.mCacheDir)) {
            return -1;
        }
        String str = this.mConfigure.mCacheDir;
        String str2 = str.charAt(str.length() + (-1)) == '/' ? String.format(Locale.US, "%siospeed", this.mConfigure.mCacheDir) : String.format(Locale.US, "%s/iospeed", this.mConfigure.mCacheDir);
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str2, "iospeed.cach");
        if (file2.exists()) {
            file2.delete();
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            double d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
            double d3 = AudioStats.AUDIO_AMPLITUDE_NONE;
            for (int i2 = 0; i2 < 30; i2++) {
                try {
                    dTestFileIO = testFileIO(str2, i2, randomAccessFile);
                    try {
                        Locale locale = Locale.US;
                        i = 0;
                        d = AudioStats.AUDIO_AMPLITUDE_NONE;
                        try {
                            AVMDLLog.d("BENCHMARKIO", String.format(locale, "num:%d result:%f", Integer.valueOf(i2), Double.valueOf(dTestFileIO)));
                        } catch (Exception e) {
                            e = e;
                            AVMDLLog.d("BENCHMARKIO", "test fileio exception:" + e);
                            e.printStackTrace();
                            if (dTestFileIO <= d) {
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        i = 0;
                        d = AudioStats.AUDIO_AMPLITUDE_NONE;
                    }
                } catch (Exception e3) {
                    e = e3;
                    i = 0;
                    d = AudioStats.AUDIO_AMPLITUDE_NONE;
                    dTestFileIO = 0.0d;
                }
                if (dTestFileIO <= d && i2 >= 20) {
                    try {
                        d3 += dTestFileIO;
                        d2 += 1.0d;
                    } catch (Exception unused) {
                    }
                }
            }
            i = 0;
            d = AudioStats.AUDIO_AMPLITUDE_NONE;
            randomAccessFile.close();
            file2.delete();
            return d2 > d ? (int) (d3 / d2) : i;
        } catch (Exception e4) {
            AVMDLLog.d("BENCHMARKIO", "create accefile exception:" + e4);
            return -1;
        }
    }

    public static synchronized boolean tryLoadByteMediaNetLoaderPlugin() {
        Log.e("ttmdljava", "do load bytemedianet");
        Log.e("ttmdljava", "end do load bytemedianet");
        return mIsMdlByteMediaNetPluginLoaded;
    }

    private void tryLoadP2pPluginInternal() {
        if (this.mPluginLibraryLoader != null) {
            try {
                AVMDLLog.e(TAG, "try to load p2p lib by mdl");
                AVMDLLog.e(TAG, String.format(Locale.US, "load p2p lib by mdl result:%d", Integer.valueOf(this.mPluginLibraryLoader.loadLibrary("avmdlp2p") ? 1 : 0)));
            } catch (UnsatisfiedLinkError e) {
                Log.e(TAG, "Can't load p2p library: " + e);
            } catch (Throwable th) {
                Log.e(TAG, "Can't load p2p library: " + th);
            }
        }
    }

    private void tryLoadQuicPluginInternal() {
    }

    public static synchronized boolean tryLoadTTNetLoaderPlugin() {
        return mIsMdlTtnetPluginLoaded;
    }

    public static boolean tryLoadVcnverifylib() {
        if (VcnlibloadWrapper.tryLoadVcnlib()) {
            AVMDLLog.d("vcn", "load vcnverify suc");
            return true;
        }
        Log.e("ttmn", "Can't load vcn ");
        AVMDLLog.d("vcn", "load vcnverify fail");
        return false;
    }

    public void addDataSource(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AVMDLLog.d(TAG, "addDataSource: id: " + i + ", queyr: " + str);
        this.mWriteLock.lock();
        try {
            _addDataSource(this.mHandle, i, str);
        } catch (Exception | UnsatisfiedLinkError unused) {
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public int asyncCopyOperation(AVMDLCopyOperation aVMDLCopyOperation) {
        Handler handler;
        if (this.mState != 1 || (handler = this.mLogHandler) == null) {
            return -1;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = 23;
        messageObtainMessage.obj = aVMDLCopyOperation;
        messageObtainMessage.sendToTarget();
        return 0;
    }

    public void cancel(String str) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _cancel(j, str);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void cancelAll() {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _cancelAll(j);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void cancelAllPreloadWaitReqs() {
        if (this.mState != 1) {
            return;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _cancelAllPreloadWaitReqs(j);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void cleanCacheDir(long j) {
        if (this.mState != 1) {
            return;
        }
        this.mReadLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    _cleanCacheDir(j2, j);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void cleanSpecifiedCacheDir(String str, int i) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _cleanSpecifiedCacheDir(j, str, i);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void clearAllCaches() {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _clearAllCaches(j);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void clearNetinfoCache() {
        if (this.mState != 1) {
            return;
        }
        IPCache.getInstance().clear();
        this.mWriteLock.lock();
        try {
            try {
                _clearNetinfoCache(this.mHandle);
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void close() {
        this.mWriteLock.lock();
        try {
            if (this.mState != 1) {
                return;
            }
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _close(j);
                    this.mHandle = 0L;
                    this.mState = 5;
                    Handler handler = this.mHandler;
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                        this.mHandler = null;
                    }
                    Handler handler2 = this.mLogHandler;
                    if (handler2 != null) {
                        handler2.removeCallbacksAndMessages(null);
                        this.mLogHandler.getLooper().quit();
                        this.mLogHandler = null;
                        this.mMsgThread = null;
                    }
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            this.mWriteLock.unlock();
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
    }

    public long copyFile(String str, String str2) {
        long j_copyFile = -1;
        if (this.mState != 1) {
            return -1L;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_copyFile = _copyFile64(j, str, str2);
                }
            } catch (UnsatisfiedLinkError e) {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    try {
                        j_copyFile = _copyFile(j2, str, str2);
                    } catch (UnsatisfiedLinkError e2) {
                        e2.printStackTrace();
                    }
                }
                e.printStackTrace();
            }
            return j_copyFile;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void doParseHosts(String[] strArr) {
        AVMDLDNSParser.getInstance().doParseHosts(strArr);
    }

    public void downloadResource(String str) {
        if (this.mState == 1 && !TextUtils.isEmpty(str)) {
            this.mWriteLock.lock();
            try {
                try {
                    long j = this.mHandle;
                    if (j != 0) {
                        _downloadResource(j, str);
                    }
                } catch (UnsatisfiedLinkError e) {
                    e.printStackTrace();
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public void forceClearAllCaches() {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _forceClearAllCaches(j);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void forceRemoveFileCache(String str) {
        if (this.mState == 1 && !TextUtils.isEmpty(str)) {
            this.mWriteLock.lock();
            try {
                try {
                    long j = this.mHandle;
                    if (j != 0) {
                        _forceRemoveCacheFile(j, str);
                    }
                } catch (UnsatisfiedLinkError e) {
                    e.printStackTrace();
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public long getAllCacheSize() {
        long j_getLongValue = -1;
        if (this.mState != 1) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValue = _getLongValue(j, 100);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            return j_getLongValue;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getAuth(String str) {
        if (this.mState != 1 || !this.isSupportGetAuth) {
            return null;
        }
        this.mReadLock.lock();
        try {
            return _getAuth(this.mHandle, str);
        } catch (UnsatisfiedLinkError e) {
            e.printStackTrace();
            this.isSupportGetAuth = false;
            return null;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getCDNLog(String str) {
        if (this.mState != 1) {
            return null;
        }
        this.mReadLock.lock();
        try {
            return _getCDNLog(this.mHandle, str);
        } catch (UnsatisfiedLinkError e) {
            AVMDLLog.d(TAG, "not support get cdnlog," + e.toString());
            return null;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public AVMDLFileInfo getCacheInfo(String str) {
        AVMDLFileInfo aVMDLFileInfo = null;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    String str_getStringValueByStr = _getStringValueByStr(j, str, 101);
                    if (!TextUtils.isEmpty(str_getStringValueByStr)) {
                        String[] strArrSplit = str_getStringValueByStr.split(",");
                        if (strArrSplit.length >= 3) {
                            AVMDLFileInfo aVMDLFileInfo2 = new AVMDLFileInfo();
                            try {
                                aVMDLFileInfo2.mFilePath = strArrSplit[2];
                                if (!TextUtils.isEmpty(strArrSplit[0])) {
                                    aVMDLFileInfo2.mCacheSize = Long.valueOf(strArrSplit[0]).longValue();
                                }
                                if (!TextUtils.isEmpty(strArrSplit[1])) {
                                    aVMDLFileInfo2.mContentLenght = Long.valueOf(strArrSplit[1]).longValue();
                                }
                                aVMDLFileInfo = aVMDLFileInfo2;
                            } catch (UnsatisfiedLinkError e) {
                                e = e;
                                aVMDLFileInfo = aVMDLFileInfo2;
                                e.printStackTrace();
                                this.mReadLock.unlock();
                                return aVMDLFileInfo;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                this.mReadLock.unlock();
                throw th;
            }
        } catch (UnsatisfiedLinkError e2) {
            e = e2;
        }
        this.mReadLock.unlock();
        return aVMDLFileInfo;
    }

    public long getCacheSize(String str, String str2) {
        long j_getLongValueByStrStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStrStr = _getLongValueByStrStr(j, str, str2, 103);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            return j_getLongValueByStrStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Nullable
    public AVMDLDataLoaderConfigure getConfig() {
        if (this.mState != 1) {
            return null;
        }
        return this.mConfigure;
    }

    public long getContinueCacheSize(String str, int i, long j) {
        long j_getContinueCacheSize = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    j_getContinueCacheSize = _getContinueCacheSize(j2, str, i, j);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            this.mReadLock.unlock();
            return j_getContinueCacheSize;
        } catch (Throwable th) {
            this.mReadLock.unlock();
            throw th;
        }
    }

    public long getDownloadCount(String str) {
        long j_getLongValueByStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStr = _getLongValueByStr(j, str, KeyIsGetDownloadCountByVid);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            return j_getLongValueByStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public MDLDownloader getDownloader(int i, MDLDownloaderCallback mDLDownloaderCallback) {
        AVMDLLog.d(TAG, "getDownloader bid: " + i);
        if (this.mMDLDownloaderMap.containsKey(Integer.valueOf(i))) {
            AVMDLLog.d(TAG, "mMDLDownloaderMap.get(bid) but no init");
            return this.mMDLDownloaderMap.get(Integer.valueOf(i));
        }
        MDLDownloader mDLDownloader = new MDLDownloader();
        AVMDLLog.d(TAG, "InitDownloader downloader: " + mDLDownloader);
        mDLDownloader.Init(i, "", mDLDownloaderCallback);
        this.mMDLDownloaderMap.put(Integer.valueOf(i), mDLDownloader);
        return mDLDownloader;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long getInt64Value(int r7, long r8) {
        /*
            r6 = this;
            r0 = 8003(0x1f43, float:1.1215E-41)
            java.lang.String r1 = "ttmdljava"
            if (r7 == r0) goto La
            r0 = 8004(0x1f44, float:1.1216E-41)
            if (r7 != r0) goto L27
        La:
            com.ss.mediakit.medialoader.AVMDLDataLoaderListener r0 = r6.mLiveListener
            if (r0 == 0) goto L13
            long r7 = r0.getInt64Value(r7, r8)
            return r7
        L13:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "getInt64Value mLiveListener is nullptr, code: "
            r0.append(r2)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            com.ss.mediakit.medialoader.AVMDLLog.e(r1, r0)
        L27:
            r2 = 0
            r4 = 1
            switch(r7) {
                case 11007: goto L57;
                case 11008: goto L52;
                case 11009: goto L48;
                case 11010: goto L3d;
                case 11011: goto L2f;
                default: goto L2e;
            }
        L2e:
            goto L5b
        L2f:
            android.content.Context r8 = getApplicationContext()
            boolean r8 = com.ss.mediakit.utils.AVMDLDeviceUtil.isOverHeat(r8)
            if (r8 == 0) goto L3b
        L39:
            r8 = r4
            goto L5b
        L3b:
            r8 = r2
            goto L5b
        L3d:
            android.content.Context r8 = getApplicationContext()
            boolean r8 = com.ss.mediakit.utils.AVMDLDeviceUtil.isPowerSaveMode(r8)
            if (r8 == 0) goto L3b
            goto L39
        L48:
            android.content.Context r8 = getApplicationContext()
            int r8 = com.ss.mediakit.utils.AVMDLDeviceUtil.getBatteryPercentage(r8)
            long r8 = (long) r8
            goto L5b
        L52:
            long r8 = com.ss.mediakit.utils.AVMDLDeviceUtil.getTotalFreeStorageKB()
            goto L5b
        L57:
            long r8 = com.ss.mediakit.utils.AVMDLDeviceUtil.getTotalStorageSpaceKB()
        L5b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "getInt64Value code: "
            r0.append(r2)
            r0.append(r7)
            java.lang.String r7 = " defaultValue: "
            r0.append(r7)
            r0.append(r8)
            java.lang.String r7 = r0.toString()
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.medialoader.AVMDLDataLoader.getInt64Value(int, long):long");
    }

    public String getLocalAddr() {
        String str_getStringValue = null;
        if (this.mState != 1) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str_getStringValue = _getStringValue(j, 4);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            return str_getStringValue;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public long getLongValue(int i) {
        int i2;
        long j_getLongValue = -1;
        if (i == 7218 || i == 7390 || i == 9407 || i == 7402 || i == 7433) {
            long j = this.mHandle;
            if (j != 0) {
                return _getLongValue(j, i);
            }
            return -1L;
        }
        if (this.mState != 1) {
            AVMDLLog.d("ttmdljava", "getLongValue key: " + i + " result: -1");
            return -1L;
        }
        if (this.mConfigure == null) {
            AVMDLLog.d("ttmdljava", "getLongValue key: " + i + " result: -998");
            return -998L;
        }
        this.mReadLock.lock();
        try {
            try {
                switch (i) {
                    case KeyIsLiveLoaderEnable /* 8100 */:
                        i2 = this.mConfigure.mLiveLoaderEnable;
                        j_getLongValue = i2;
                        break;
                    case KeyIsLiveLoaderP2pEnable /* 8101 */:
                        i2 = this.mConfigure.mLiveP2pAllow;
                        j_getLongValue = i2;
                        break;
                    case KeyIsLiveEnableMdlProto /* 8102 */:
                        i2 = this.mConfigure.mLiveEnableMdlProto;
                        j_getLongValue = i2;
                        break;
                    case KeyIsLiveGetLoaderType /* 8103 */:
                        i2 = this.mConfigure.mLiveLoaderType;
                        j_getLongValue = i2;
                        break;
                    default:
                        long j2 = this.mHandle;
                        if (j2 != 0) {
                            j_getLongValue = _getLongValue(j2, i);
                            break;
                        }
                        break;
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            this.mReadLock.unlock();
            AVMDLLog.d("ttmdljava", "getLongValue key: " + i + " result: " + j_getLongValue);
            return j_getLongValue;
        } catch (Throwable th) {
            this.mReadLock.unlock();
            throw th;
        }
    }

    public long getLongValueByStr(String str, int i) {
        long j_getLongValueByStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStr = _getLongValueByStr(j, str, i);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            return j_getLongValueByStr;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public long getMissReason(String str, String str2) {
        long j_getLongValueByStrStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStrStr = _getLongValueByStrStr(j, str, str2, 112);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            return j_getLongValueByStrStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getStringCacheInfo(String str) {
        String str_getStringValueByStr = null;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str_getStringValueByStr = _getStringValueByStr(j, str, 101);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            return str_getStringValueByStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getStringValue(int i) {
        String str_getStringValue = null;
        if (this.mState != 1) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str_getStringValue = _getStringValue(j, i);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            return str_getStringValue;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getStringValueByStr(String str, int i) {
        String str_getStringValueByStr = null;
        if (this.mState != 1) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str_getStringValueByStr = _getStringValueByStr(j, str, i);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            return str_getStringValueByStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getStringValueByStrkey(int i, long j, String str) {
        if (this.mState != 1) {
            return null;
        }
        if (i != 1503) {
            if (i == 1506 || i == 1509) {
                if (this.mVodListener != null && !TextUtils.isEmpty(str)) {
                    return this.mVodListener.getStringValue(i, j, str);
                }
            } else {
                if (i == 3512) {
                    return getProxyUrl();
                }
                if (i == 11012) {
                    return AVMDLDeviceUtil.getDeviceModel();
                }
                if ((i == 6401 || i == 6402) && this.mVodListener != null && !TextUtils.isEmpty(str)) {
                    String stringValue = this.mVodListener.getStringValue(i, j, str);
                    AVMDLLog.d("ttmdljava", "what:" + i + ", code:" + j + ", key3" + str + ", result:" + stringValue);
                    return stringValue;
                }
            }
        } else if (this.mVodListener != null && !TextUtils.isEmpty(str)) {
            return this.mVodListener.getCheckSumInfo(str);
        }
        return null;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 23) {
            AVMDLCopyOperation aVMDLCopyOperation = (AVMDLCopyOperation) message.obj;
            if (aVMDLCopyOperation == null) {
                return true;
            }
            copyInternal(aVMDLCopyOperation);
            return true;
        }
        if (i == 3 || i == 51) {
            AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = (AVMDLDataLoaderNotifyInfo) message.obj;
            if (this.mWaitingCopyItem.size() > 0 && aVMDLDataLoaderNotifyInfo != null) {
                handleCopyMsg(aVMDLDataLoaderNotifyInfo);
            }
        }
        return (i == 12 || i == 9) ? postMessage(this.mLiveListener, message) : (i == 71 || i == 72 || i == 73 || i == 74) ? postMessage(this.mEventListener, message) : postMessage(this.mVodListener, message);
    }

    public boolean isRunning() {
        return this.mState == 1;
    }

    public void makeFileAutoDeleteFlag(String str, int i) {
        if (this.mState == 1 && !TextUtils.isEmpty(str)) {
            this.mWriteLock.lock();
            try {
                try {
                    long j = this.mHandle;
                    if (j != 0) {
                        _makeFileAutoDeleteFlag(j, str, i);
                    }
                } catch (UnsatisfiedLinkError e) {
                    e.printStackTrace();
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public int onCellularAlwaysUp(long j) {
        AVMDLLog.d(TAG, "start on cellular netId: " + j);
        this.mWriteLock.lock();
        int i_onCellularAlwaysUp = -1;
        try {
            long j2 = this.mHandle;
            if (j2 != 0) {
                i_onCellularAlwaysUp = _onCellularAlwaysUp(j2, j, Build.VERSION.SDK_INT);
            }
        } catch (Exception | UnsatisfiedLinkError unused) {
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
        this.mWriteLock.unlock();
        AVMDLLog.d(TAG, "end on cellular netId: " + j + " ret: " + i_onCellularAlwaysUp);
        return i_onCellularAlwaysUp;
    }

    public void onEventInfo(Object obj) {
        String strValueOf;
        if (this.mState != 1 || this.mLogHandler == null) {
            return;
        }
        LoaderEventInfo loaderEventInfo = new LoaderEventInfo();
        loaderEventInfo.what = 74;
        try {
            HashMap map = (HashMap) obj;
            if (map.containsKey("what")) {
                loaderEventInfo.what = ((Integer) map.get("what")).intValue();
                AVMDLLog.d(TAG, "[debugUI] eventMap contains What" + loaderEventInfo.what);
            }
            if (map.containsKey("taskType")) {
                loaderEventInfo.taskType = ((Integer) map.get("taskType")).intValue();
                AVMDLLog.d(TAG, "[debugUI] eventMap contains taskType" + loaderEventInfo.taskType);
            }
            if (map.containsKey(DebugKt.DEBUG_PROPERTY_VALUE_OFF)) {
                loaderEventInfo.off = ((Long) map.get(DebugKt.DEBUG_PROPERTY_VALUE_OFF)).longValue();
                AVMDLLog.d(TAG, "[debugUI] eventMap contains off" + loaderEventInfo.off);
            }
            if (map.containsKey("endOff")) {
                loaderEventInfo.endOff = ((Long) map.get("endOff")).longValue();
                AVMDLLog.d(TAG, "[debugUI] eventMap contains endOff" + loaderEventInfo.endOff);
            }
            if (map.containsKey("fileHash")) {
                loaderEventInfo.fileHash = String.valueOf(map.get("fileHash"));
                AVMDLLog.d(TAG, "[debugUI] eventMap contains fileHash" + loaderEventInfo.fileHash);
            }
            if (map.containsKey("bytesLoaded")) {
                loaderEventInfo.bytesLoaded = ((Long) map.get("bytesLoaded")).longValue();
                AVMDLLog.d(TAG, "[debugUI] eventMap contains bytesLoaded" + loaderEventInfo.bytesLoaded);
            }
            if (map.containsKey(IVideoEventLogger.GEAR_STRATEGY_KEY_HEADERS)) {
                strValueOf = String.valueOf(map.get(IVideoEventLogger.GEAR_STRATEGY_KEY_HEADERS));
                AVMDLLog.d(TAG, "[debugUI] eventMap contains headers" + strValueOf);
            } else {
                strValueOf = "";
            }
            if (strValueOf != "") {
                for (String str : strValueOf.split("\r\n")) {
                    String[] strArrSplit = str.split(":");
                    loaderEventInfo.mHeaders.put(strArrSplit[0], strArrSplit[1]);
                }
            } else {
                AVMDLLog.d(TAG, "[debugUI] what" + loaderEventInfo.what);
                AVMDLLog.d(TAG, "[debugUI]no headers");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Message messageObtainMessage = this.mLogHandler.obtainMessage();
        messageObtainMessage.what = loaderEventInfo.what;
        messageObtainMessage.obj = loaderEventInfo;
        messageObtainMessage.sendToTarget();
    }

    public int onInitMultiNetworkEnv() {
        AVMDLLog.d(TAG, "start on init multinetwork env");
        this.mWriteLock.lock();
        int i_onInitMultiNetworkEnv = -1;
        try {
            long j = this.mHandle;
            if (j != 0) {
                i_onInitMultiNetworkEnv = _onInitMultiNetworkEnv(j, Build.VERSION.SDK_INT);
            }
        } catch (Exception | UnsatisfiedLinkError unused) {
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
        this.mWriteLock.unlock();
        AVMDLLog.d(TAG, "end on init multinetwork env");
        return i_onInitMultiNetworkEnv;
    }

    public void onLogInfo(int i, int i2, String str) {
        onLogInfo(i, i2, -1, str);
    }

    public void onNotify(int i, long j, int i2) {
        if (this.mState != 1 || this.mHandler == null) {
            return;
        }
        AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
        aVMDLDataLoaderNotifyInfo.what = i;
        aVMDLDataLoaderNotifyInfo.parameter = j;
        aVMDLDataLoaderNotifyInfo.code = i2;
        Message messageObtainMessage = this.mHandler.obtainMessage();
        messageObtainMessage.obj = aVMDLDataLoaderNotifyInfo;
        messageObtainMessage.what = i;
        messageObtainMessage.sendToTarget();
    }

    public synchronized void onTaskEvent(int i, String str, int i2, int i3, String str2) {
        JSONObject jSONObject;
        if (this.mTaskListener == null) {
            return;
        }
        if (AVMDLTaskEventID.taskTypeIsValid(i2)) {
            if (AVMDLTaskEventID.eventTypeIsValid(i3)) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (TextUtils.isEmpty(str2)) {
                    jSONObject = null;
                    this.mTaskListener.onTaskEventNotify(i, str, i2, i3, jSONObject);
                    return;
                } else {
                    try {
                        jSONObject = new JSONObject(str2);
                    } catch (Exception unused) {
                    }
                    this.mTaskListener.onTaskEventNotify(i, str, i2, i3, jSONObject);
                    return;
                }
            }
        }
    }

    public void preConnectByHost(String str, int i) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                _preConnectByHost(this.mHandle, str, i);
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void preloadGroupResource(String str, String str2, long j, long j2) {
        if (this.mState != 1 || TextUtils.isEmpty(str2) || j2 == 0) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j3 = this.mHandle;
                if (j3 != 0) {
                    _preloadGroupResource(j3, str, str2, j, j2);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            this.mWriteLock.unlock();
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
    }

    public void preloadResource(String str, int i) {
        if (this.mState != 1 || TextUtils.isEmpty(str) || i == 0) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _preloadResource(j, str, i);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public long quickQueryCacheSize(String str) {
        long j_getLongValueByStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStr = _getLongValueByStr(j, str, 113);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            return j_getLongValueByStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void removeFileCache(String str) {
        if (this.mState == 1 && !TextUtils.isEmpty(str)) {
            this.mWriteLock.lock();
            try {
                try {
                    long j = this.mHandle;
                    if (j != 0) {
                        _removeCacheFile(j, str);
                    }
                } catch (UnsatisfiedLinkError e) {
                    e.printStackTrace();
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public void resetPreloadTraceId(String str) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _resetPreloadTraceId(j, str);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void resumeFileWriteIO() {
        if (this.mState != 1) {
            return;
        }
        AVMDLLog.d(TAG, "resume file write io: ");
        this.mWriteLock.lock();
        try {
            if (this.mConfigure.mMaxFileMemCacheSize > 0) {
                _resumeFileWriteIO(this.mHandle);
                this.mConfigure.mMaxFileMemCacheSize = 0;
            }
        } catch (Exception | UnsatisfiedLinkError unused) {
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void resumePreConnect() {
        setIntValue(KeyIsSetPreconnectState, 0);
    }

    public void setBackUpIp(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        IPCache.getInstance().putBackUpIp(str, new AVMDLDNSInfo(11, str, str2, 0L, (String) null, -1));
    }

    public void setConfigure(AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure) {
        this.mWriteLock.lock();
        try {
            if (this.mState != 1) {
                this.mConfigure = aVMDLDataLoaderConfigure;
                aVMDLDataLoaderConfigure.ParseJsonConfig();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setDownloaderCallback(MDLDownloaderCallback mDLDownloaderCallback) {
        this.mDownloaderCallback = mDLDownloaderCallback;
    }

    public void setEventListener(LoaderListener loaderListener) {
        this.mWriteLock.lock();
        try {
            this.mEventListener = loaderListener;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setInt64ValueByStrKey(int i, String str, long j) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    _setInt64ValueByStrKey(j2, i, str, j);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            this.mWriteLock.unlock();
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
    }

    public void setIntValue(int i, int i2) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _setIntValue(j, i, i2);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setListener(AVMDLDataLoaderListener aVMDLDataLoaderListener) {
        this.mWriteLock.lock();
        try {
            this.mVodListener = aVMDLDataLoaderListener;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setLongValue(int i, long j) {
        if (i == 7432) {
            long j2 = this.mHandle;
            if (j2 != 0) {
                _setInt64Value(j2, i, j);
                return;
            }
            return;
        }
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j3 = this.mHandle;
                if (j3 != 0) {
                    _setInt64Value(j3, i, j);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setPluginLibraryLoader(IAVMDLLibraryLoader iAVMDLLibraryLoader) {
        this.mWriteLock.lock();
        try {
            this.mPluginLibraryLoader = iAVMDLLibraryLoader;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setStartCompleteListener(AVMDLStartCompleteListener aVMDLStartCompleteListener) {
        this.mStartCompleteListener = aVMDLStartCompleteListener;
    }

    public void setStringValue(int i, String str) {
        if (!TextUtils.isEmpty(str) && this.mState == 1) {
            this.mWriteLock.lock();
            try {
                try {
                    long j = this.mHandle;
                    if (j != 0) {
                        _setStringValue(j, i, str);
                    }
                } catch (UnsatisfiedLinkError e) {
                    e.printStackTrace();
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public synchronized void setTaskEventListener(AVMDLTaskEventListener aVMDLTaskEventListener) {
        this.mTaskListener = aVMDLTaskEventListener;
    }

    public int start() {
        if (this.mState == 1) {
            return 0;
        }
        initNativeHandle();
        new Thread(new Runnable() { // from class: com.ss.mediakit.medialoader.AVMDLDataLoader.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AVMDLDataLoader aVMDLDataLoader = AVMDLDataLoader.this;
                aVMDLDataLoader.getDownloader(-1, aVMDLDataLoader.mDownloaderCallback);
                AVMDLDataLoader.this.startInternal();
            }
        }).start();
        return 0;
    }

    public void stop() {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _stop(j);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void suspendDownload(String str) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _suspendedDownload(j, str);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void suspendPreconnect() {
        setIntValue(KeyIsSetPreconnectState, 1);
    }

    public long tryQuickGetCacheSize(String str) {
        long j_getLongValueByStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStr = _getLongValueByStr(j, str, 106);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            return j_getLongValueByStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public long tryToClearAndGetCachesByUsedTime(long j, boolean z) {
        long j_clearAndGetCachesByUsedTime = 0;
        if (this.mState != 1) {
            return 0L;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    j_clearAndGetCachesByUsedTime = _clearAndGetCachesByUsedTime(j2, j, z ? 1 : 0);
                }
            } catch (UnsatisfiedLinkError e) {
                Log.e("testcacheinterface", "call exception" + e.getMessage());
            }
            return j_clearAndGetCachesByUsedTime;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void tryToClearCachesByUsedTime(long j) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            long j2 = this.mHandle;
            if (j2 != 0) {
                _clearCachesByUsedTime(j2, j);
            }
        } catch (UnsatisfiedLinkError unused) {
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
        this.mWriteLock.unlock();
    }

    public void updateDNSInfo(String str, String str2, long j, String str3, int i) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                _updateDNSInfo(this.mHandle, str, str2, j, str3, i);
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            this.mWriteLock.unlock();
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
    }

    public int writeDataToFile(String str, long j, long j2, int i, byte[] bArr) {
        int i_writeDataToFile;
        if (this.mState != 1) {
            return -1;
        }
        AVMDLLog.d(TAG, "start write data to file filekey:" + str + " off:" + j2 + " length:" + i);
        this.mWriteLock.lock();
        try {
            i_writeDataToFile = _writeDataToFile(this.mHandle, str, j, j2, i, bArr);
            this.mWriteLock.unlock();
        } catch (Exception unused) {
            this.mWriteLock.unlock();
            i_writeDataToFile = -3;
        } catch (UnsatisfiedLinkError unused2) {
            this.mWriteLock.unlock();
            i_writeDataToFile = -2;
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
        AVMDLLog.d(TAG, "end write data to file filekey:" + str + " off:" + j2 + " length:" + i);
        return i_writeDataToFile;
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLogInfo(int r10, int r11, int r12, java.lang.String r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.medialoader.AVMDLDataLoader.onLogInfo(int, int, int, java.lang.String):void");
    }

    public void setListener(int i, AVMDLDataLoaderListener aVMDLDataLoaderListener) {
        this.mWriteLock.lock();
        if (i == 107) {
            try {
                this.mLiveListener = aVMDLDataLoaderListener;
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    private boolean postMessage(LoaderListener loaderListener, Message message) {
        Object obj;
        LoaderEventInfo loaderEventInfo;
        if (loaderListener != null && (obj = message.obj) != null && (loaderEventInfo = (LoaderEventInfo) obj) != null) {
            int i = message.what;
            if (i == 71) {
                loaderListener.onLoaderTaskStart(loaderEventInfo);
                AVMDLLog.d("ttmdljava", "receive eventLog KeyIsLoaderEventStart");
            } else if (i == 72) {
                loaderListener.onLoaderTaskCancel(loaderEventInfo);
                AVMDLLog.d("ttmdljava", "receive eventLog KeyIsLoaderEventCancel");
            } else if (i == 73) {
                loaderListener.onLoaderTaskCompleted(loaderEventInfo);
                AVMDLLog.d("ttmdljava", "receive eventLog KeyIsLoaderEventCompleted");
            } else {
                AVMDLLog.d("ttmdljava", "receive eventLog fail");
            }
        }
        return true;
    }

    public String getStringCacheInfo(String str, String str2) {
        String str_getStringValueByStrStr = null;
        if (this.mState != 1 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str_getStringValueByStrStr = _getStringValueByStrStr(j, str, str2, 101);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            return str_getStringValueByStrStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void preloadResource(String str, long j) {
        if (this.mState != 1 || TextUtils.isEmpty(str) || j == 0) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    _preloadResource(j2, str, j);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public long getCacheSize(String str) {
        long j_getLongValueByStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStr = _getLongValueByStr(j, str, 103);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            return j_getLongValueByStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public long copyFile(String str, String str2, boolean z) {
        boolean z2;
        long jCopyFile = -1;
        if (this.mState != 1) {
            return -1L;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    jCopyFile = _copyFileWithForceFlag64(j, str, str2, z ? 1 : 0);
                }
            } catch (UnsatisfiedLinkError e) {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    try {
                        jCopyFile = _copyFileWithForceFlag(j2, str, str2, z ? 1 : 0);
                        z2 = false;
                    } catch (UnsatisfiedLinkError e2) {
                        e2.printStackTrace();
                        z2 = true;
                    }
                    if (z2 && !z) {
                        jCopyFile = copyFile(str, str2);
                    }
                }
                e.printStackTrace();
            }
            return jCopyFile;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void preloadResource(String str, long j, long j2) {
        if (this.mState != 1 || TextUtils.isEmpty(str) || j2 == 0) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j3 = this.mHandle;
                if (j3 != 0) {
                    _preloadResourceWithOffset(j3, str, j, j2);
                }
            } catch (UnsatisfiedLinkError e) {
                e.printStackTrace();
            }
            this.mWriteLock.unlock();
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
    }

    public long copyFile(String str, String str2, String str3) {
        long j_copyFileWithCustomDir = -1;
        if (this.mState != 1) {
            return -1L;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_copyFileWithCustomDir = _copyFileWithCustomDir64(j, str, str2, str3);
                }
            } catch (UnsatisfiedLinkError e) {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    try {
                        j_copyFileWithCustomDir = _copyFileWithCustomDir(j2, str, str2, str3);
                    } catch (UnsatisfiedLinkError e2) {
                        e2.printStackTrace();
                    }
                }
                e.printStackTrace();
            }
            return j_copyFileWithCustomDir;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public static synchronized int init(boolean z, boolean z2) {
        try {
            if (mIsLibraryLoaded) {
                return 0;
            }
            mIsLibraryLoaded = z;
            if (!mIsLibraryLoaded) {
                if (!BoringsslLoaderWrapper.loadBoringssl()) {
                    Log.e("ttmn", "load boringssl fail!");
                }
                if (!VcnlibloadWrapper.tryLoadVcnlib()) {
                    Log.e("ttmn", "Can't load vcn ");
                }
                loadAVMDLBaseLibrary();
                try {
                    System.loadLibrary("avmdl");
                    mIsLibraryLoaded = true;
                } catch (UnsatisfiedLinkError e) {
                    mLoadFailMsg = "Can't load avmdl library: " + e;
                    Log.e("ttmn", "Can't load avmdl library: " + e);
                } catch (Throwable th) {
                    mLoadFailMsg = "other exception when loading avmdl library: " + th;
                    Log.e("ttmn", "other exception when loading avmdl library: " + th);
                }
                if (!VcnlibloadWrapper.tryLoadVcnverifylib()) {
                    Log.e("ttmn", "Can't load vcnverify lib ");
                }
                if (z2) {
                    Log.e("ttmn", "try to load pcdn lib");
                    try {
                        System.loadLibrary("avmdlp2p");
                    } catch (UnsatisfiedLinkError e2) {
                        Log.e("ttmn", "Can't load avmdlp2p library: " + e2);
                    } catch (Throwable th2) {
                        Log.e("ttmn", "other exception when loading avmdl library: " + th2);
                    }
                }
                tryLoadTTNetLoaderPlugin();
                tryLoadByteMediaNetLoaderPlugin();
            }
            return !mIsLibraryLoaded ? -1 : 0;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public static synchronized int init(boolean z, boolean z2, boolean z3) {
        try {
            if (mIsLibraryLoaded) {
                return 0;
            }
            AVMDLLog.e(TAG, String.format(Locale.US, "init loadLibrary:%d, needLoadP2PLib:%d, useV2:%d", Integer.valueOf(z ? 1 : 0), Integer.valueOf(z2 ? 1 : 0), 1));
            mIsLibraryLoaded = z;
            if (!mIsLibraryLoaded) {
                if (!BoringsslLoaderWrapper.loadBoringssl()) {
                    Log.e("ttmn", "load boringssl fail!");
                }
                if (!VcnlibloadWrapper.tryLoadVcnlib()) {
                    Log.e("ttmn", "Can't load vcn ");
                }
                loadAVMDLBaseLibrary();
                Log.e("ttmn", "try load avmdlv2");
                try {
                    System.loadLibrary("avmdlv2");
                    mIsLibraryLoaded = true;
                    Log.e("ttmn", "load avmdlv2 suc");
                    if (z2) {
                        Log.e("ttmn", "try to load pcdn lib");
                    }
                } catch (UnsatisfiedLinkError e) {
                    Log.e("ttmn", "load avmdlv2 failed: " + e);
                    Log.e("ttmn", "load avmdlv2 failed msg:" + e.getMessage());
                }
                try {
                    Log.e("ttmn", "try load ttnetloader");
                    System.loadLibrary("mdlttnetloader");
                    Log.e("ttmn", "load ttnetloader suc");
                } catch (UnsatisfiedLinkError e2) {
                    Log.e("ttmn", "Can't load ttnetloader library: " + e2);
                } catch (Throwable th) {
                    Log.e("ttmn", "other exception when loading ttnetloader library: " + th);
                }
                if (!mIsLibraryLoaded) {
                    try {
                        System.loadLibrary("avmdl");
                        mIsLibraryLoaded = true;
                    } catch (UnsatisfiedLinkError e3) {
                        mLoadFailMsg = "Can't load avmdl library: " + e3;
                        Log.e("ttmn", "Can't load avmdl library: " + e3);
                    } catch (Throwable th2) {
                        mLoadFailMsg = "other exception when loading avmdl library: " + th2;
                        Log.e("ttmn", "other exception when loading avmdl library: " + th2);
                    }
                    if (!VcnlibloadWrapper.tryLoadVcnverifylib()) {
                        Log.e("ttmn", "Can't load vcnverify lib ");
                    }
                    if (z2) {
                        Log.e("ttmn", "try to load pcdn lib");
                        try {
                            System.loadLibrary("avmdlp2p");
                        } catch (UnsatisfiedLinkError e4) {
                            Log.e("ttmn", "Can't load avmdlp2p library: " + e4);
                        } catch (Throwable th3) {
                            Log.e("ttmn", "other exception when loading avmdl library: " + th3);
                        }
                    }
                    tryLoadTTNetLoaderPlugin();
                    tryLoadByteMediaNetLoaderPlugin();
                }
            }
            return !mIsLibraryLoaded ? -1 : 0;
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
