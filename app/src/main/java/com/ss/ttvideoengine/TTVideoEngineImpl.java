package com.ss.ttvideoengine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.ProxyConfig;
import com.bytedance.vcloud.abrmodule.ABRAudioStream;
import com.bytedance.vcloud.abrmodule.ABRBufferInfo;
import com.bytedance.vcloud.abrmodule.ABRConfig;
import com.bytedance.vcloud.abrmodule.ABRResult;
import com.bytedance.vcloud.abrmodule.ABRVideoStream;
import com.bytedance.vcloud.abrmodule.DefaultABRModule;
import com.bytedance.vcloud.abrmodule.IABRModule;
import com.bytedance.vcloud.abrmodule.IABRModuleSpeedRecord;
import com.bytedance.vcloud.abrmodule.IAudioStream;
import com.bytedance.vcloud.abrmodule.IBufferInfo;
import com.bytedance.vcloud.abrmodule.IPlayStateSupplier;
import com.bytedance.vcloud.abrmodule.ISegmentInfo;
import com.bytedance.vcloud.abrmodule.IVideoStream;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictor;
import com.bytedance.vodsetting.Module;
import com.google.android.gms.common.util.GmsVersion;
import com.kuaishou.weapon.p0.t;
import com.ss.texturerender.TextureRenderConfig;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.ttm.player.ABRStrategy;
import com.ss.ttm.player.AudioProcessor;
import com.ss.ttm.player.BufferProcessCallback;
import com.ss.ttm.player.BufferProcessProto;
import com.ss.ttm.player.FrameMetadataListener;
import com.ss.ttm.player.HLSChooseStreamInterface;
import com.ss.ttm.player.IMediaDataSource;
import com.ss.ttm.player.LoadControl;
import com.ss.ttm.player.MaskInfo;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.NativeAudioProcessor;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttm.player.SubInfo;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.ttm.player.TraitObject;
import com.ss.ttvideoengine.TTVideoEngineMonitor;
import com.ss.ttvideoengine.VideoInfoCollector;
import com.ss.ttvideoengine.VideoModelCache;
import com.ss.ttvideoengine.abr.SegmentInfo;
import com.ss.ttvideoengine.cache.SubMDLCacheKeyGenerator;
import com.ss.ttvideoengine.configcenter.ConfigItemFactory;
import com.ss.ttvideoengine.configcenter.EngineConfig;
import com.ss.ttvideoengine.configcenter.IEngineConfig;
import com.ss.ttvideoengine.configcenter.OptionHolder;
import com.ss.ttvideoengine.configcenter.PlayerConfigExecutor;
import com.ss.ttvideoengine.database.VideoModelDBManager;
import com.ss.ttvideoengine.drm.DrmUtils;
import com.ss.ttvideoengine.fetcher.FetcherApiHelper;
import com.ss.ttvideoengine.fetcher.FetcherDrmLicenseApiHelper;
import com.ss.ttvideoengine.fetcher.FetcherMaker;
import com.ss.ttvideoengine.fetcher.SubInfoFetcher;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.fetcher.mdlfethcer.FetcherMakerNew;
import com.ss.ttvideoengine.fetcher.mdlfethcer.MDLFetcherListener;
import com.ss.ttvideoengine.log.EngineInstanceHolder;
import com.ss.ttvideoengine.log.EventLoggerSource;
import com.ss.ttvideoengine.log.ExternVideoLoggerListener;
import com.ss.ttvideoengine.log.HeadsetStateMonitor;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.log.PortraitNetworkScore;
import com.ss.ttvideoengine.log.VideoEventBase;
import com.ss.ttvideoengine.log.VideoEventLoggerV2;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.log.VideoEventOneNoRender;
import com.ss.ttvideoengine.metrics.IMediaMetrics;
import com.ss.ttvideoengine.model.DubbedInfo;
import com.ss.ttvideoengine.model.IVideoInfo;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.IntertrustDrmHelper;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.net.DNSCompletionListener;
import com.ss.ttvideoengine.net.DNSParser;
import com.ss.ttvideoengine.net.NetUtils;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.playermetrcis.PlayerMetrics;
import com.ss.ttvideoengine.portrait.PortraitEngine;
import com.ss.ttvideoengine.preloader.TTAVPreloaderItem;
import com.ss.ttvideoengine.selector.gracie.GracieSelector;
import com.ss.ttvideoengine.selector.shift.SpeedShiftConfig;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConfig;
import com.ss.ttvideoengine.selector.strategy.GearStrategySC;
import com.ss.ttvideoengine.selector.strategy.IGearStrategyListener;
import com.ss.ttvideoengine.setting.SettingsHelper;
import com.ss.ttvideoengine.source.strategy.CodecStrategy;
import com.ss.ttvideoengine.source.strategy.CodecStrategyAdapter;
import com.ss.ttvideoengine.source.strategy.SmartUrlFetcher;
import com.ss.ttvideoengine.strategrycenter.StrategyCenter;
import com.ss.ttvideoengine.strategrycenter.StrategyHelper;
import com.ss.ttvideoengine.strategy.StrategyManager;
import com.ss.ttvideoengine.strategy.refresh.TTVideoEngineSourceRefreshStrategy;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import com.ss.ttvideoengine.subtitle.SubtitleApiHelper;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.ss.ttvideoengine.superresolution.SRStrategyConfig;
import com.ss.ttvideoengine.utils.DisplayMode;
import com.ss.ttvideoengine.utils.EngineException;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.FormatProvider;
import com.ss.ttvideoengine.utils.IPlayDurationManager;
import com.ss.ttvideoengine.utils.MDLExtraInfoHelper;
import com.ss.ttvideoengine.utils.PlayDurationManager;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineUtils;
import com.ss.ttvideoengine.utils.TimeService;
import com.thinkup.expressad.foundation.on.o;
import com.thinkup.expressad.foundation.on.on.o.m;
import com.vungle.ads.internal.model.AdPayload;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileReader;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p329oooOoooO.oOooOoOooO;

/* loaded from: classes7.dex */
public class TTVideoEngineImpl extends TTVideoEngineInternal implements TTVideoEngineInterface {
    private static final String BASH_PREFIX_NAME = "mem://bash";
    private static final String ERROR_MSG_ENCRYPT_VIDEO_NOT_SUPPORT = "Player can't decode encryted video";
    private static final String EXO_PLAYER_VERSION = "5.0";
    private static final String HEADER_ENGINE_ID = "Engine-ID";
    private static final String HEADER_IS_DEVICEID = "X-Tt-Deviceid";
    private static final String HEADER_IS_FALLBACK_API_RETRY = "X-Tt-Fapi";
    private static final String HEADER_IS_FILE_SIZE = "X-VideoModel-FSize";
    private static final String HEADER_IS_FIRST_FRAME_SEC = "X-PCDN-FRange-Sec";
    private static final String HEADER_IS_FIRST_RANGE_SIZE = "X-PCDN-FRange-Size";
    private static final String HEADER_IS_HOST = "Host";
    private static final String HEADER_IS_KEY_TOKEN = "X-Key-Token";
    private static final String HEADER_IS_MDL_GROUP_ID = "X-Tt-GroupId";
    private static final String HEADER_IS_SPEEDTEST = "X-SpeedTest-TimeInternal";
    private static final String HEADER_IS_SUBTAG = "X-Tt-SubTag";
    private static final String HEADER_IS_TAG = "X-Tt-Tag";
    private static final String HEADER_IS_TRACEID = "X-Tt-Traceid";
    private static final String HEADER_IS_VDPDISK = "X-Tt-VdpIo";
    private static final String HLS_MEM_PREFIX_NAME = "mem://hls";
    private static final int MAX_LOG_LINE_LENGTH = 3900;
    private static final String OWN_LITE_PLAYER_VERSION = "4.0";
    private static final String OWN_PLAYER_VERSION = "3.0";
    private static final String OWN_PLAYER_VERSION_BETA = "3.0-beta";
    private static final String OWN_PLAYER_VERSION_PLAYER3 = "3.3";
    private static final int PLAY_TYPE_LIVE = 1;
    private static final int PLAY_TYPE_VIDEO = 0;
    private static final int PLAY_URL_EXPIRE_TIME = 2400;
    private static final String SDK_VERSION = "1.10.218.103-standard";
    private static final String SERVER_LOG_VERSION = "5.6";
    private static final String SYS_PLAYER_VERSION = "1.0";
    private static final String TAG = "TTVideoEngine";
    private static String mAppPath = null;
    private static boolean mIsFirstOpenEngine = true;
    private static Context mSettingConfig;
    private static FetcherMaker sFetcherMaker;
    private String currentHost;
    private Resolution currentResolution;
    private VideoInfo currentVideoInfo;
    private Map<Integer, String> dashAudioUrlMap;
    private Map<Integer, String> dashUrlMap;
    private Map<Resolution, String> dashVideoUrlMap;
    private Set<Integer> effectTypeSet;
    private Resolution expectedResolution;
    private Resolution lastResolution;
    private int mABR4GMaxResolutionIndex;
    private int mABR4GMaxResolutionMode;
    private String mABR4GMaxResolutionQuality;
    private float mABRBandwidthParameter;
    private int mABRCurrentDownloadedAudioBitrate;
    private int mABREnableAggressivePortraitLowBit;
    private IABRModule mABRModule;
    private int mABRProbeMode;
    private int mABRSpeedPredictOutType;
    private float mABRStallPenaltyParameter;
    private float mABRStartupBandwidthParameter;
    private float mABRSwitchPenaltyParameter;
    private int mABRWithSR;
    private MaskInfo mAIBarrageInfoInterface;
    AIBarrageSimpleCallback mAIBarrageInfoListener;
    private String mAIBarrageUrl;
    private String mAPIString;
    private int mAVsyncRefined;
    private int mAnRenderRefreshSurface;
    private boolean mAsyncInitSR;
    private int mAsyncManageResource;
    private MediaPlayer mAsyncPlayer;
    private int mAsyncSetWindow;
    private int mAudioCodecProfile;
    private int mAudioDecoderGraphMerged;
    private int mAudioGraphRefactor;
    private int mAudioPtsCalibrationType;
    private int mAudioUseDirectBuffer;
    private int mAutoAddMedia;
    private int mAutoDisconnectedCpu;
    private int mAutoRangeOffset;
    private final SparseIntArray mAverageKeyBitrates;
    private int mBT601CloseCodecAsync;
    private String mBarrageMaskUrl;
    private HashMap<String, String> mBashDashDefaultMDLKeys;
    private boolean mBashRetryRestartPlayer;
    private int mBindCore;
    private long mBitrate;
    private BufferProcessCallback mBufferProcessCallback;
    CacheFilePathListener mCacheFilePathListener;
    private int mCalibrationAudioPts;
    private int mChangeRecBufferSpeed;
    private int mCheckSilenceInterval;
    private String mClassLoaderState;
    private int mClipHEAACV2FirstPtsPacket;
    private int mCloseCodecPool;
    private boolean mCloseRenderStartMsgOnSwitchResolutionDone;
    private int mCodecAndSurfaceReuse;
    private int mCodecHistoryLength;
    private int mCodecMaxUsedCount;
    private int mCodecPoolSupportDynamicExtend;
    private int mCodecPoolVersion;
    private CodecStrategyAdapter mCodecStrategyAdapter;
    private float mContainerFPS;
    private int mCreateAudioTrackEarly;
    private int mCurPosition;
    private int mCustomBitrate;
    private DNSParser mDNSParser;
    private int mDangerBufferThreshold;
    private DataSource mDataSource;
    private int mDecoderRenderClearSurface;
    private int mDecoderRenderClearTextureRenderRef;
    private int mDecoderRenderContinueRetry;
    private int mDecoderRenderVC2RenderLatencyGeneral;
    private int mDecoderRenderVC2RenderLatencySR;
    private int mDisablePlayerStayAwake;
    private int mDisableSpiltVoiceWrite;
    private int mDiscardCodecStrategy1;
    private int mDiscardCodecStrategy2;
    private DisplayMode mDisplayMode;
    private int mDowngradeResolutionIndex;
    private String mDowngradeResolutionQuality;
    private int mDummySurfaceForbid;
    private VideoInfo mDynamicAudioInfo;
    private boolean mDynamicControlSR;
    private int mDynamicExtendCodecNums;
    private int mDynamicThreadPriorityValue;
    private VideoInfo mDynamicVideoInfo;
    private int mEnableABROpt;
    private int mEnableAIBarrage;
    private int mEnableAIBarrageThread;
    private int mEnableAsyncDownload;
    private int mEnableAsyncProbe;
    private int mEnableAudioMemIntergration;
    private int mEnableAudioTrackSmoothClock;
    private int mEnableBarrageMask;
    private int mEnableBufferingLowerCapacity;
    private int mEnableCPPh265CodecOpt;
    private int mEnableCPPh266CodecOpt;
    private int mEnableCacheInfo;
    private int mEnableClearTextureRefAsync;
    private int mEnableClockResumeResetEof;
    private int mEnableCodecRecycle;
    private int mEnableDecoderRenderVC2RenderLatency;
    private int mEnableDemuxNonBlockRead;
    private int mEnableDowngradeAsyncCodec;
    private boolean mEnableExchangeUrlWhenRetry;
    private int mEnableFallbackInMaxInstanceErr;
    private int mEnableFastStop;
    private int mEnableHChipAdaptiveWorkAround;
    private int mEnableHEAACV2PtsMSCorrection;
    private boolean mEnableHeartBeat;
    private boolean mEnableLooperThread;
    private int mEnableMCRenderHandleSAR;
    private int mEnableMChipSkipAdaptiveWorkAround;
    private int mEnableMaskThread;
    private int mEnableMediaCodecDeathCheck;
    private int mEnableMediaCodecFairMutex;
    private int mEnableMediaCodecPipeline;
    private int mEnableMediaCodecRealtime;
    private int mEnableMediaCodecSyncClose;
    private int mEnableMp4Check;
    private int mEnableNativeYV12Render;
    private int mEnableNetLevel;
    private int mEnableOptInaccurateStart;
    private int mEnableOptSeekClk;
    private int mEnableOptSubSearch;
    private int mEnableOptimizeAsyncDownload;
    private int mEnableOptimizeDashSeek;
    private int mEnableOptimizeHWDec2SWDec;
    private int mEnableOptimizeIO;
    private int mEnableOptimizeMp4Abr;
    private int mEnableOptimizePrerender;
    private int mEnableOptimizeRadioMode;
    private boolean mEnableOutletDropLimit;
    private int mEnablePreRenderBufferingUpdate;
    private int mEnablePreloadGear;
    private int mEnableRangeOptimize;
    private int mEnableRecreateSubIfDetached;
    private int mEnableRefreshByTime;
    private int mEnableReportFirstAVSyncFrame;
    private boolean mEnableReportPreloadTraceId;
    private boolean mEnableSCABRStrategy;
    private int mEnableSeekBuffering;
    private boolean mEnableSetupMediaCodec;
    private boolean mEnableSourceRefreshStrategy;
    private boolean mEnableSpeedReport;
    private int mEnableStartPlaySync;
    private int mEnableSub;
    private int mEnableSubThread;
    private int mEnableTextureRenderNoRenderCheck;
    private int mEnableThreadPriority;
    private int mEnableTmpLog;
    private int mEnableVC1BlockList;
    private int mEnableVideoSecondFrame;
    private int mEnableVideoTimestampMonotonic;
    private int mEnableVodVideoRenderStall;
    private int mEnbalePreDemux;
    private String mEngineHash;
    private int mEngineRetryNotify;
    private TTVideoEngineMonitor mEngineStateMonitor;

    @NonNull
    private final TTVideoEngine mEngineWrapper;
    private boolean mErrorRetryOpt;
    private boolean mErrorThrowOptEnable;
    private String mExternLogKey;
    ExternVideoLoggerListener mExternVideoLoggerListener;
    private TTVideoEngineFFmpegProtocol mFFmpegProtocol;
    private String mFallbackAPI;
    private int mFeedPacketUntilEmpty;
    private boolean mFetchWithAbilityOption;
    private VideoInfoFetcher mFetcher;
    private Map<String, String> mFetcherHeaders;
    private List<String> mFileHashs;
    private int mFilePlayNoBuffering;
    private boolean mFixDashInitUrlLog;
    private boolean mFixSetDisplayModeSARBug;
    private int mFlushWhenSetSurface;
    private int mForbidBufferingNotFinished;
    private int mForbidFallbackNativeRender;
    private int mForceCloseCodec;
    private String mForceCodec;
    private int mForceShutDownOldSource;
    private String mFormat;
    private int mFrameCount;
    private int mFrameNumsInMediaCodec;
    private boolean mGetPositionSkipLooper;
    private int mGiveBackCodecEarly;
    private Handler mHandler;
    private int mHardwareCodecerFlushClose;
    private Map<String, String> mHeaders;
    private HeadsetStateMonitor mHeadsetMonitor;
    private int mHeartBeatInterval;
    private boolean mHeartBeatStarted;
    private int mHlsSubDemuxerProbeType;
    private int mIgnoreAudioRenderEOSDelayMs;
    private int mIgnoreDirectlyBuffering;
    private int mIgnoreSurfaceCreated;
    private String mInitialUrlBeforeMdlProxy;
    private IntertrustDrmHelper mIntertrustDrmHelper;
    private String mKeyseed;
    private int mLiveStartIndex;
    private LoadControl mLoadControlInterface;

    @NonNull
    private IVideoEventLogger mLogger;

    @NonNull
    private TTVideoEngineLooperThread2 mLooperThread;
    private int mMCMaxHeight;
    private int mMCMaxWidth;
    private MDLCacheKeyGenerator mMDLCacheKeyGenerator;
    private MDLFetcherListener mMDLFetcherListener;
    private String mMDLGroupId;
    private String mMaskFileHash;
    private long mMaskFileSize;
    private MaskInfo mMaskInfoInterface;
    MaskInfoListener mMaskInfoListener;
    private int mMaxCodecNumsInPool;
    private int mMdlEnableSeekReopen;
    private int mMdlUseOriginalUrlEncode;
    private int mMediaCodecAsyncModeEnable;
    private int mMediaCodecDeathCheckInterval;
    private int mMediaCodecDeathTimeout;
    private Map<String, Object> mMediaInfoMap;
    private int mMediacodecStopTimeout;
    private int mMetrcisAbility;
    private int mMetrcisInterVal;
    private int mNativeCallAbr;
    private int mNativeRenderRotationAdapt;
    private TTVNetClient mNetClient;
    private int mNetSpeedInterval;
    private float mNetworkSpeedReportSamplingRate;
    private int mNoBufferUpdate;
    private int mOnlyPlayAudioForBothStream;
    private int mOpenSubRetryTimes;
    private int mOptAudioRenderTimeReport;

    @NonNull
    private OptionHolder mOptionHolder;
    private int mOverlayMode;
    private final SparseIntArray mPeakKeyBitrates;
    private boolean mPlayBackUsedSR;
    private boolean mPlayDurationExcludePlayerMethod;
    private long mPlayStartTimestamp;
    PlayerEventListener mPlayerEventListener;
    private int mPlayerViewHeight;
    private int mPlayerViewWidth;
    private int mPosUpdateInterval;
    private int mPreRenderBufferingUpdatePercentage;
    private int mPreciseCache;
    private long mPrecisePausePts;
    private int mPreferNearestMaxPosOffset;
    private ArrayList<String> mPrivCodecName;
    private int mQueryAdaptivePlayback;
    private int mQueryWinEnable;
    private boolean mQuickGetFileCache;
    private int mReadCacheMode;
    private int mRecBufferThresh;
    private int mRecBufferType;
    private boolean mRefreshSurfaceDone;
    private boolean mRefreshSurfaceFlag;
    private boolean mRefreshTextureSurface;
    private int mRenderStallThreshold;
    private int mReportFirstFrameFrameBufferOnly;
    private int mRetryErrCnt;
    private boolean mSRIgnoreRes;
    private int mSRNotUseReason;
    private int mScreenHeight;
    private int mScreenWidth;
    private int mSecureBufferThreshold;
    private long mSendEngineMsgTimeout;
    private int mSetSurfaceDirectly;
    private int mSetSurfaceRetryCount;
    private int mSetSurfaceRetryInterval;
    private int mSettingCodecName;
    private boolean mSkipStartWhenPrepared;
    private TTVideoEngineSourceRefreshStrategy mSourceRefreshStrategy;
    private SpeedShiftConfig mSpeedShiftConfig;
    private int mStartupMaxBitRateIndex;
    private String mStartupMaxBitRateQuality;
    private SubInfoFetcher mSubFetcher;
    SubInfoSimpleCallBack mSubInfoCallBack;
    private SubInfo mSubInfoInterface;
    SubInfoListener mSubInfoListener;
    private String mSubPathInfo;
    private Surface mSurfaceRecord;
    private TTTestSpeedListener mTTSpeedListener;
    private Handler mTestNetSpeedHandler;
    private TestNetSpeedListener mTestNetSpeedListener;
    private Runnable mTestNetSpeedRunable;
    private int mTextureRenderError;
    private TextureRenderManager mTextureRenderer;
    private String mTextureSRBinPath;
    private String mTextureSRDspModuleName;
    private String mTextureSROclModuleName;
    private VideoSurface mTextureSurface;
    private int mThreadName2CharSuffix;
    private int mThreadPriorityValue;
    private int mThreadSafeRefSwitcher;
    private int mTlsLog;
    protected String mTraceId;
    private String[] mURLs;
    private int mUnsupportedSampleRatesInBinary;
    private boolean mUseEngineDisplayMode;
    private boolean mUseFallbackAPI;
    private boolean mUseSRTexture;
    private int mUseVdpDisk;
    private int mUserExitTimeMs;
    private int mVideoCodecProfile;
    private VideoEngineConfigResolutionListener mVideoEngineConfigResolutionListener;
    private String mVideoID;
    private IVideoModel mVideoModel;
    private VideoModelCache mVideoModelCache;
    private int mVideoModelVersion;
    private int mWaitingCodecMs;
    private int mWifiDefaultResolutionIndex;
    private String mWifiDefaultResolutionQuality;
    private int mh266NalsizeCheck;

    @NonNull
    private Map<String, IpInfo> urlIPMap;
    private Map<Resolution, Integer> urlIndexMap;
    private static Lock mCreatCacheFileLock = new ReentrantLock();
    private static TextureRenderLog.OnLogListenerExt mTextureLogListenerExt = null;
    private static boolean mHasRegisterMdlProto = false;
    private static boolean mHasRegisterMdlProtoForExo = false;
    private static final Map<Surface, Boolean> mSurfaceHashMap = new ConcurrentHashMap(15);
    private static String mChipBoardName = null;
    private Set<Integer> mSettedKeys = new HashSet();
    private int mTestNetSpeedDiff = 500;
    private int mTestNetSpeed = -1;
    private int mPlayerCache = 0;
    private boolean mHttpsEnabled = false;
    private String mCodecType = "h264";
    private boolean mDashEnabled = false;
    private boolean mBashEnabled = false;
    private boolean mHLSSeamlessSwitch = false;
    private int mHlsEnabled = 0;
    private int mEncryptEnabled = 0;
    private boolean mDirectUrlBashEnabled = false;
    private boolean mIsDashSource = false;
    private boolean mHasSetHardWare = false;
    private boolean mUseServerDecodingMode = false;
    private boolean mHasSetAESrcLoudness = false;
    private boolean mHasSetAESrcPeak = false;
    private boolean mVideoFetcherHandlerThread = false;
    private boolean mAEForbidCompressor = false;
    private int mSeekEndEnabled = 0;
    private int mAVSyncInterruptEnable = 0;
    private int mEnhancementType = 0;
    private int mEnableCheckUnbindAudioProcessor = 0;
    private int mEnableSetAudioProcessorAfterPlay = 0;
    private int mScaleType = 0;
    private int mLayoutType = 0;
    private int mBmfIgnoreFps = 0;
    private int mRenderType = 3;
    private int mRotation = 0;
    private int mReRenderWhenSizeChange = 0;
    private boolean mIsMirrorHorizontal = false;
    private boolean mIsMirrorVertical = false;
    private int mForbidh265SoftwareDecode = 1;
    private int mHardwareDropNonRef = 0;
    private int mP2PCDNType = 0;
    private int mForbidP2P = 0;
    private int mTestAction = 0;
    private int mDecoderType = 0;
    private int mOpenVoiceEarly = 0;
    private int mBufferDataMiliSeconds = 0;
    private int mNetworkTryCount = -1;
    private int mPlayAPIVersion = 0;
    private String mAuthorization = "";
    private String mSubAuthToken = "";
    private String mDrmLicenseAuthorization = "";
    private int mDisableAccurateStart = 0;
    private int mEnableSharp = 0;
    private int mEGLNeedWorkAround = 1;
    private int mOriginalRetry = 1;
    private int mStopCloseIO = 0;
    private int mAudioTrackContentType = -1;
    private int mMovPreferNearestSample = 0;
    private int mSkipFfmpegFindStreamInfo = 0;
    private int mMaxFps = 0;
    private int mEnableDynamicFrameDropping = 0;
    private int mFrameDroppingMultiple = 10;
    private int mFrameDroppingCheckPeriod = 300;
    private int mFrameDroppingCheckCount = 3;
    private int mHWMaxFps = 0;
    private int mHWEnableDynamicFrameDropping = 0;
    private int mHWFrameDroppingMultiple = 10;
    private int mHWFrameDroppingCheckPeriod = 300;
    private int mHWFrameDroppingCheckCount = 3;
    private int mEnableHWDropFrameWhenVOIsInDropState = 0;
    private int mEnableHWDropFrameWhenAVOutSyncing = 0;
    private int mCodecFramesDrop = -1;
    private int mFrameDropNum = 2;
    private int mKsyFrameWait = 1;
    private int mLoopReferVideo = 0;
    private int mSkipAudioGraph = 0;
    private int mMediaCodecRender = 1;
    private int mUseMediacodecAudio = 0;
    private int mNotifyBufferingDirectly = 0;
    private int mMediaCodecSkipNonRef = 0;
    private int mUseQcomLowLatency = 0;
    private int mUseQcomVpp = 0;
    private int mQcomVppLevel = -1;
    private int mEnableVolumeBalance = 0;
    private float mAEPreGain = 0.25f;
    private float mAEThreshold = -18.0f;
    private float mAERatio = 8.0f;
    private float mAEPredelay = 0.007f;
    private float mSrcLoudness = 0.0f;
    private float mSrcPeak = 0.0f;
    private float mTarLoudness = -16.0f;
    private float mReleaseTime = 200.0f;
    private float mLookAheadTime = 3.0f;
    private int mAEType = 0;
    private float mLuRange = 0.0f;
    private float mLuStart = 0.0f;
    private float mLuEnd = 0.0f;
    private float mMaxMomLu = 0.0f;
    private float mMaxShortermLu = 0.0f;
    private int mVolumInfoVer = 0;
    private int mDeviceAEPlayAbility = 0;
    private boolean mHasSetAEVolumeInfo = false;
    private String mAEConfigJson = "";
    private String mVolumeInfoJson = "";
    private String mAEGraphConfig = "";
    private boolean mClearShutDown = false;
    private int mAudioStreamType = -2;
    private int mAudioTrackSessionId = -1;
    private int mAudioChannelType = 0;
    private int mSeekMode = 0;
    private int mDisablePlayerTimeOut = 0;
    private int mEnableSeekInterrupt = 0;
    private int mMaxBufferDataMilliSeconds = 5000;
    private int mMediaCodecSyncMode = 0;
    private int mOutputLog = 0;
    private int mExposeSignal = 0;
    private int mBufferTimeout = 30;
    private int mFailTryAgain = 1;
    private int mNetworkTimeout = 5;
    private boolean mWaitForFetchInfoResult = true;
    private int mSpeedXDrop = 0;
    private float mSpeedXDropFPSLimit = 50.0f;
    private int mEnableLoadControlBufferingTimeout = 0;
    private int mEnableDebugUINotify = 0;
    private int mGetMasterClockByPts = 0;
    private int mAlwaysDoAVSync = 0;
    private int mEnableFallbackSWDec = 1;
    private int mAudioInfoId = -1;
    private int mEnableDeinterlace = 0;
    private int mTextureRenderForbidReuseVideoSurfaceTexture = 0;
    private int mTextureRenderForbidForbidReuseTexture = 0;
    private int mDecoderRenderVC2PreCreateRender = 0;
    private int mVC2LowerRenderCapacity = 0;
    private int mVC2LowerRenderCapacityNOSR = 0;
    private int mVC2DecodecLowLatency = 0;
    private int mVC2WppMode = 0;
    private int mVC2DynamicControl = 0;
    private int mAudioPtsMSCorrectionExtension = 0;
    private int mLowerAudioMemCapacity = 0;
    private int mVC2ThreadNum = 4;
    private int mSetPlayerSurfaceWithLock = 0;
    private int mEnableSurfaceHashmapJudgement = 0;
    private int mEnableTextureRenderNativeWindow = 0;
    private int mEnableFrameCallbackInRenderThread = 0;
    private int mEnableNotifyRenderException = 0;
    private boolean mHaveSetSpeedTest = false;
    private int mPlayType = 0;
    private SubDesInfoModelProvider mSubDesInfoModel = null;

    @NonNull
    final ListenerCompact mListenerCompact = new ListenerCompact();
    private VideoEngineGetInfoListener mVideoEngineGetInfoListener = null;
    private LinkedList<Pair<Surface, Integer>> mExtraSurfaceQueue = new LinkedList<>();
    private TTVideoEngineSurfaceCallback mSurfaceCallback = null;
    private long mPlayStartTime = -1;
    private long mRenderStartTime = -1;
    private long currentBitrate = -1;
    private int mStartupDowngradeType = 0;
    private Resolution mResolutionBeforeDowngrade = null;
    private String mQualityDescBeforeDowngrade = "";
    private long mLastSwitchResolutionTime = 0;
    private boolean mSeamSwitchingResolution = false;
    private boolean mResolutionSwitching = false;
    private long mResolutionSwitchingStartTime = 0;
    private boolean mHasFetchedSubtitle = false;
    private boolean mHasAudioFirstFrameShown = false;
    private int mStartTime = 0;
    private int mLoopStartTime = 0;
    private int mLoopEndTime = 0;
    private int mLoopCount = 0;
    private int mEnableOppoControl = 0;
    private int mReuseSocket = 0;
    private int mDrmType = 0;
    private int mDrmDowngrade = 0;
    private int mDrmCloseRootCheck = 0;
    private boolean mDrmRetry = true;
    private int mUpdateWidevineDrm = 0;
    private int mWidevineDrmSetEnableDecrypt = 0;
    private int mWidevineDrmUseNetClientEnable = 0;
    private String mFileKey = null;
    private String mDecryptionKey = "";
    private String mSpadea = "";
    private String mTokenUrlTemplate = "";
    private String mGroupID = "";
    private boolean mIsPreloaderItem = false;
    private TTAVPreloaderItem mPreloaderItem = null;
    private String mSubLanIds = "";
    private String mSubIds = "";
    private String mSubFormat = "";
    private String mSubHostName = "";
    private String mSubVersions = "";
    private String mFormatType = "";
    private String mBufferProcessProtoName = null;
    private String mBufferProcessCovertOrder = null;
    private boolean mIsFeedInfo = false;
    private boolean mIsPlayItem = false;
    private TTVideoEnginePlayItem mPlayItem = null;
    private boolean mFirstURL = true;
    private boolean mFirstHost = true;
    private boolean mFirstIP = true;
    private boolean mFirstQuality = true;
    private boolean mFirstQualityType = true;
    private boolean mFirstResolution = true;
    private boolean mCacheControlEnabled = false;
    private boolean mIsPreDecodeAutoPause = true;
    private boolean mIsPrepareDecodeOnly = false;
    private boolean mOSPlayerIgnoreHeaders = false;
    private long mBufferingStartT = 0;
    private long mPauseStartT = 0;
    private FileDescriptor mPlayFd = null;
    private long mPipeOffset = 0;
    private long mPipeLength = 0;
    private IMediaDataSource mMediaDataSource = null;
    private boolean mUseDNSCache = false;
    private int mDNSExpiredTime = 0;
    private boolean mUseVideoModelCache = false;
    private boolean mUseVideoModelCacheForce = false;
    private int mIsUsePlayerDNS = -1;
    private boolean mIsFetchingInfo = false;
    private int mDataLoaderEnable = 0;
    private int mHlsProxyVVEnable = 0;
    private HashMap<String, Resolution> mResolutionMap = null;
    private boolean mIsUseBoe = false;
    private int mLimitMDLCacheSize = 0;
    private boolean mIsSubtitleUsingMDL = false;
    private ArrayList<String> mUsingDataLoaderPlayTaskKeys = new ArrayList<>();
    private ArrayList<String> mUsingDataLoaderPlayFilePaths = new ArrayList<>();
    private String mUsingDataLoaderPlayRawKey = null;
    private boolean mAllowedExpiredModel = false;
    private int mIsDisableShortSeek = 0;
    private int mEnableStartTimeSkipAvSkipSerial = 0;
    private AudioProcessor mAudioProcessor = null;
    private int mAsyncSetAudioProcessor = 0;
    private TraitObjectManager mTraitObjManager = new TraitObjectManager();
    private TTVideoEnginePlayHLSChooseStreamCallback mHLSChooseStreamCb = null;
    private int mAsyncSetHLSChooseStream = 0;
    private int mUseTextureRender = 0;
    private int mCleanSurfaceWhenReset = 0;
    private int mSetHdrInfoToTextureRenderEnabled = 1;
    private int mFirstFrameOpenTexture = 0;
    private boolean mTextureFirstFrame = false;
    private boolean mPlayerFirstFrame = false;
    private String mTextureRenderErrorMsg = null;
    private boolean mDecodedVideoFirstFrame = false;
    private int mTextureSrOpen = 0;
    private TextureRenderStrategy mTRSrategy = new TextureRenderStrategy();
    private int mOldTextureAlgType = -1;
    private int mTextureAlgType = -1;
    private int mSrBackend = 0;
    private int mSrScaleType = 0;
    private int mSrPoolSize = 0;
    private String mProgramCacheDir = "";
    private int mUseBmfComponent = 0;
    private int mUseBmfDirectInvoke = 0;
    private Bundle mBmfInitConfigBundle = null;
    private Bundle mBmfSrProcessParam = null;
    private int mMaxTextureWidth = 0;
    private int mMaxTextureHeight = 0;
    private String mSRLibPath = "";
    private Bundle mLensBundle = null;
    private boolean mAsyncInitEffect = false;
    private boolean mEnableSRStrategy = false;
    private SRStrategy mSRStrategy = new SRStrategy();
    private int mEnableVideoFrameMetaCallback = 0;
    private int mNoAVSync = 0;
    private int mRenderHDR2SDR = 0;
    private int mSyncUpdateSurface = 0;
    private Queue<Bundle> mEffectBundle = new LinkedList();
    private Map<Integer, String> currentParams = null;
    private Map<Integer, String> expectedParams = null;
    private String mCurrentQuality = "";
    private String mCurrentQualityDesc = "";
    private int mCurrentQualityType = 0;
    private boolean mAsyncPlayHitVMCache = false;
    private boolean mIsUseServerDns = false;
    private int mUseAudioHWDec = 0;
    private int mDefaultRenderType = 3;
    private boolean mEnableHttps = false;
    private boolean mRetryEnableHttps = false;
    private boolean mCheckHijack = false;
    private boolean mHijackRetry = true;
    private int mHijackRetryCount = 0;
    private int mHijackRetryMainDNSType = 2;
    private int mHijackRetryBackupDNSType = 0;
    private String mCheckInfoString = null;
    private int mEnableFlushSeek = 0;
    private int mSoloPlayEnable = 1;
    private int mCurrentSubId = 0;
    private int mEnableOptSubLoadTime = 0;
    private int mEnableSubtitleSenseBuffering = 0;
    private int mEnableSubtitleLazyLoading = 0;
    private int mMaskDelayLoading = 0;
    private int mMaskEnableDataloader = 1;
    private int mMaskRangeOpt = 1;
    private int mMaskHeaderLen = 0;
    private int mEnablexHEAACSupport = 0;
    private int mDecodeAACThroughFDKAAC = 0;
    private int mEnableAudioSeekingNoAccurate = 0;
    private int mEnableSetPlayInfoToP2P = 1;
    private int mFirstRangeSize = 0;
    private int mNetSpeedLevel = -1;
    private int mSupportPlayWhenNoSurface = 0;
    private int mEnableGetPlayerReqOffset = 1;
    private boolean mShouldUseAudioRenderStart = false;
    private long mLastSetSurfaceNullTime = 0;
    private int mSetValidSurfaceTimeout = 0;
    private int mDelayBufferingUpdate = 0;
    private int mPostPrepare = 0;
    private int mStopSourceAsync = 0;
    private int mDisableHWDecSeamless = 0;
    private int mEnableVideoCodecPixelAlign = 0;
    private int mDisableMcReuse = 0;
    private int mCodecFrcLevel = 0;
    private int mPrepareCacheMs = 1000;
    private float mFirstFrameSecOffset = 0.0f;
    private int mEnableCacheTimeStamp = 0;
    private int mKeepFormatThreadAlive = 0;
    private int mSkipBufferTimeout = 0;
    private final long mSerial = System.currentTimeMillis();
    private int mCacheJFrameField = 0;
    private int mTimeBarPercentage = 0;
    private int mBestResolutionType = 0;
    private int mEnableIndexCache = 0;
    private int mEnableAsync = 0;
    private int mEnableFragRange = 0;
    private int mLazySeek = 1;
    private int mFFCodecerHeaacV2Compat = 0;
    private int mRangeMode = 0;
    private int mReadMode = 0;
    private int mUpdateTimestampMode = 1;
    private int mEnableOpenTimeout = 1;
    private int mSegmentFormatFlag = 2;
    private int mVideoRangeSize = 1048576;
    private int mAudioRangeSize = TTVideoEngineInterface.DEFAULT_AUDIO_RANGE_SIZE;
    private int mVideoRangeTime = 5000;
    private int mAudioRangeTime = 10000;
    private int mSeekExact = 0;
    private int mEnableDirectUrlCheck = 0;
    private int mFindStreamInfoProbeSize = GmsVersion.VERSION_LONGHORN;
    private int mFindStreamInfoProbDuration = 0;
    private int mNetworkReconnectCount = 0;
    private int mDummyAudioSleep = 1;
    private long mVVTime = 0;
    private long mVideoPreloadSize = 0;
    private URLInfo mURLInfo = new URLInfo();
    private int mIsTTHlsDrm = 0;
    private String mTTHlsDrmToken = "";
    private int mVoiceType = -1;
    private int mAccurateLayout = 0;
    private int mFallbackApiRetry = 0;
    private boolean mEnableForceDisableOESRender = false;
    private boolean mForceDisableOESRender = false;
    private int mResumeFileIOBlockThresMs = 0;
    private int mUseCodecPool = 0;
    private int mNeedAdaptiveWorkaround = 0;
    private int mEnableClearMDLCache = 0;
    private int mEglVersion = 2;
    private int mStartupSwitchCSModel = -1;
    private int mStartupModel = -1;
    private long mStartUpBitrate = -1;
    private long mPredictStartBitrate = -1;
    private long mUserExpectedBitrate = -1;
    private long mDowngradeBitrate = -1;
    private long mMaxCacheBitrate = -1;
    private long mAbrStartupBitrateBeforeFitScreen = -1;
    private float mAbrStartUpSpeed = -1.0f;
    private float mAbrStartUpPredictSpeed = -1.0f;
    private float mAbrStartUpAverageSpeed = -1.0f;
    private float mAbrUserQualitySensitivity = -1.0f;
    private int mAbrUserEnterFullScreen = -1;
    private String mAbrVer = null;
    private String mNetVer = null;
    String mStartUpResolution = "";
    private String mAbrSrInfo = "";
    private String mAbrStartupInfo = "";
    private int mEnableGearStrategyV2 = 0;
    private Map<String, Object> mGearStrategyExtraParams = null;
    private Map<String, String> mSelectBitrateResult = null;
    private int mGearStrategyEnabled = 0;
    private GearStrategyConfig mGearStrategyConfig = new GearStrategyConfig();
    private Map mGearStrategyEvent = new HashMap();
    private int mEnableABR = 0;
    private int mEnableHlsABR = 0;
    private int mEnableMasterM3u8ABR = 0;
    private boolean mABRUsed = false;
    private int mStandAlongAbrStartUp = 0;
    private int mABRTimerIntervalMilliseconds = 500;
    private int mABRSwitchMode = 0;
    private int mABRSwitchSensitivity = 0;
    private int mABRSwitchCSModel = 1;
    private int mABRStartupModel = 0;
    private int mABROnceType = 0;
    private int mABRFixedLevel = 2;
    private int mABRStartupSpeedType = 4;

    /* renamed from: com.ss.ttvideoengine.TTVideoEngineImpl$1 */
    public class AnonymousClass1 implements VideoSurface.OnDrawFrameListener {
        private int mUsingSr = 0;
        private int mUsingSharpe = 0;

        public AnonymousClass1() {
        }

        @Override // com.ss.texturerender.VideoSurface.OnDrawFrameListener
        public void onDraw(long j) {
            if (TTVideoEngineImpl.this.mDecodedVideoFirstFrame) {
                TTVideoEngineImpl.access$308(TTVideoEngineImpl.this);
                if (TTVideoEngineImpl.this.mTextureSurface != null) {
                    int intOption = TTVideoEngineImpl.this.mTextureSurface.getIntOption(6);
                    int intOption2 = TTVideoEngineImpl.this.mTextureSurface.getIntOption(15);
                    if (this.mUsingSr != intOption || this.mUsingSharpe != intOption2) {
                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                            TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "[SRLog]using sr:" + intOption + " frameCount:" + TTVideoEngineImpl.this.mFrameCount + "usingSharpe:" + intOption2);
                        }
                        this.mUsingSr = intOption;
                        this.mUsingSharpe = intOption2;
                        TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                        if (tTVideoEngineImpl.getConfigInt(4005, tTVideoEngineImpl.mEnableDecoderRenderVC2RenderLatency) > 0) {
                            if (this.mUsingSr > 0 || this.mUsingSharpe > 0) {
                                TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "sr latency mode");
                                TTVideoEngineImpl.this.setIntOption(4006, 0);
                            } else {
                                TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "non sr latency mode");
                                TTVideoEngineImpl.this.setIntOption(4006, 1);
                            }
                        }
                        TTVideoEngineImpl.this.mSRStrategy.onSRStatus(intOption, 0);
                    }
                }
                TTVideoEngineImpl tTVideoEngineImpl2 = TTVideoEngineImpl.this;
                ListenerCompact listenerCompact = tTVideoEngineImpl2.mListenerCompact;
                if (listenerCompact != null) {
                    listenerCompact.onFrameDraw(tTVideoEngineImpl2.mFrameCount, null);
                }
            }
            if (!TTVideoEngineImpl.this.mTextureFirstFrame && TTVideoEngineImpl.this.mDecodedVideoFirstFrame) {
                TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "recive first frame render from texture");
                TTVideoEngineImpl.this.mTextureFirstFrame = true;
            }
            if (TTVideoEngineImpl.this.mPlayerFirstFrame) {
                TTVideoEngineImpl tTVideoEngineImpl3 = TTVideoEngineImpl.this;
                if (tTVideoEngineImpl3.mTexNotifyFirstFrame || !tTVideoEngineImpl3.mShouldPlay || tTVideoEngineImpl3.getConfigInt(661, tTVideoEngineImpl3.mFirstFrameOpenTexture) == 1) {
                    return;
                }
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "render start by texture, state =" + TTVideoEngineImpl.this.mPlaybackState);
                }
                TTVideoEngineImpl.this._renderStart();
            }
        }
    }

    /* renamed from: com.ss.ttvideoengine.TTVideoEngineImpl$2 */
    public class AnonymousClass2 implements VideoSurface.OnNoRenderListener {
        public AnonymousClass2() {
        }

        @Override // com.ss.texturerender.VideoSurface.OnNoRenderListener
        public void onNoRenderEnd(int i) {
            if (TTVideoEngineImpl.this.mLogger != null) {
                TTVideoEngineImpl.this.mLogger.AVNoRenderEnd(0);
            }
        }

        @Override // com.ss.texturerender.VideoSurface.OnNoRenderListener
        public void onNoRenderStart(int i) {
            if (TTVideoEngineImpl.this.mLogger != null) {
                TTVideoEngineImpl.this.mLogger.AVNoRenderStart(0, VideoEventOneNoRender.unifyReason(i));
            }
        }
    }

    /* renamed from: com.ss.ttvideoengine.TTVideoEngineImpl$3 */
    public class AnonymousClass3 extends MaskInfo {
        public AnonymousClass3() {
        }

        @Override // com.ss.ttm.player.MaskInfo
        public void onMaskInfoCallback(int i, int i2, String str) {
            TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
            if (tTVideoEngineImpl.mMaskInfoListener == null || tTVideoEngineImpl.getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_OPEN_BARRAGE_MASK, tTVideoEngineImpl.mEnableBarrageMask) <= 0) {
                return;
            }
            TTVideoEngineImpl.this.mMaskInfoListener.onMaskInfoCallback(i, i2, str);
        }
    }

    /* renamed from: com.ss.ttvideoengine.TTVideoEngineImpl$4 */
    public class AnonymousClass4 extends MaskInfo {
        public AnonymousClass4() {
        }

        @Override // com.ss.ttm.player.MaskInfo
        public void onMaskInfoCallback(int i, int i2, String str) {
            TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
            if (tTVideoEngineImpl.mAIBarrageInfoListener == null || tTVideoEngineImpl.getConfigInt(512, tTVideoEngineImpl.mEnableAIBarrage) <= 0) {
                TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "AIBarrage listener is null or switcher is off");
            } else {
                TTVideoEngineImpl.this.mAIBarrageInfoListener.onBarrageInfoCallBack(i, i2, str);
            }
        }
    }

    /* renamed from: com.ss.ttvideoengine.TTVideoEngineImpl$5 */
    public class AnonymousClass5 extends SubInfo {
        public AnonymousClass5() {
        }

        @Override // com.ss.ttm.player.SubInfo
        public void onSubInfoCallback(int i, int i2, String str) {
            TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
            if (tTVideoEngineImpl.mSubInfoListener == null || tTVideoEngineImpl.mEnableSub <= 0) {
                TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoListener is null");
                return;
            }
            TTVideoEngineImpl.this.mSubInfoListener.onSubInfoCallback(i, i2, str);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "subtitle: listener: " + str);
            }
        }

        @Override // com.ss.ttm.player.SubInfo
        public void onSubInfoCallback2(int i, String str) {
            TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
            if (tTVideoEngineImpl.mSubInfoListener == null || tTVideoEngineImpl.mEnableSub <= 0) {
                TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoListener is null");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("info");
                TTVideoEngineImpl.this.mSubInfoListener.onSubInfoCallback(i, jSONObject.optInt("pts"), strOptString);
            } catch (JSONException unused) {
                TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "construct json failed");
            }
        }

        @Override // com.ss.ttm.player.SubInfo
        public void onSubLoadFinished(int i) {
        }

        @Override // com.ss.ttm.player.SubInfo
        public void onSubLoadFinished2(int i, String str) {
        }

        @Override // com.ss.ttm.player.SubInfo
        public void onSubSwitchCompleted(int i, int i2) {
        }
    }

    /* renamed from: com.ss.ttvideoengine.TTVideoEngineImpl$6 */
    public class AnonymousClass6 extends SubInfo {
        public AnonymousClass6() {
        }

        @Override // com.ss.ttm.player.SubInfo
        public void onSubInfoCallback(int i, int i2, String str) throws JSONException {
            TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
            SubInfoSimpleCallBack subInfoSimpleCallBack = tTVideoEngineImpl.mSubInfoCallBack;
            if (subInfoSimpleCallBack == null || tTVideoEngineImpl.mEnableSub <= 0) {
                TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null");
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("info", str);
                jSONObject.put("pts", i2);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "subtitle: callback: " + str);
                }
                subInfoSimpleCallBack.onSubInfoCallback(i, jSONObject.toString());
            } catch (JSONException unused) {
                TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "put content field failed");
            }
        }

        @Override // com.ss.ttm.player.SubInfo
        public void onSubInfoCallback2(int i, String str) {
            TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
            SubInfoSimpleCallBack subInfoSimpleCallBack = tTVideoEngineImpl.mSubInfoCallBack;
            if (subInfoSimpleCallBack == null || tTVideoEngineImpl.mEnableSub <= 0) {
                TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null or mEnableSub == 0");
                return;
            }
            subInfoSimpleCallBack.onSubInfoCallback(i, str);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "subtitle: callback2: " + str);
            }
        }

        @Override // com.ss.ttm.player.SubInfo
        public void onSubLoadFinished(int i) {
            TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
            SubInfoSimpleCallBack subInfoSimpleCallBack = tTVideoEngineImpl.mSubInfoCallBack;
            if (subInfoSimpleCallBack == null || tTVideoEngineImpl.mEnableSub <= 0) {
                TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null or mEnableSub == 0");
            } else {
                TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "subtitle call back: finished old did call back");
                subInfoSimpleCallBack.onSubLoadFinished(i >= 0 ? 1 : 0);
            }
        }

        @Override // com.ss.ttm.player.SubInfo
        public void onSubLoadFinished2(int i, String str) throws JSONException {
            TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
            SubInfoSimpleCallBack subInfoSimpleCallBack = tTVideoEngineImpl.mSubInfoCallBack;
            if (subInfoSimpleCallBack == null || tTVideoEngineImpl.mEnableSub <= 0) {
                TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null or mEnableSub == 0");
                return;
            }
            TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "subtitle: call back: finished did call back");
            int i2 = i >= 0 ? 1 : 0;
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (i2 == 1) {
                    i = 0;
                }
                jSONObject.put("code", i);
                str = jSONObject.toString();
                if (TTVideoEngineImpl.this.mLogger != null) {
                    TTVideoEngineImpl.this.mLogger.addSubLoadInfo(new SubLoadInfo(jSONObject));
                }
            } catch (JSONException unused) {
            }
            subInfoSimpleCallBack.onSubLoadFinished2(i2, str);
            subInfoSimpleCallBack.onSubLoadFinished(i2);
        }

        @Override // com.ss.ttm.player.SubInfo
        public void onSubSwitchCompleted(int i, int i2) {
            TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
            SubInfoSimpleCallBack subInfoSimpleCallBack = tTVideoEngineImpl.mSubInfoCallBack;
            if (subInfoSimpleCallBack == null || tTVideoEngineImpl.mEnableSub <= 0) {
                TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null");
            } else {
                subInfoSimpleCallBack.onSubSwitchCompleted(i, i2);
            }
        }
    }

    /* renamed from: com.ss.ttvideoengine.TTVideoEngineImpl$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ BufferProcessCallback val$callback;

        public AnonymousClass7(BufferProcessCallback bufferProcessCallback) {
            bufferProcessCallback = bufferProcessCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            TTVideoEngineImpl.this.mBufferProcessCallback = bufferProcessCallback;
            if (TTVideoEngineImpl.this.mBufferProcessCallback != null) {
                TTVideoEngineImpl.this.mBufferProcessCallback.setProtoName(TTVideoEngineImpl.this.mBufferProcessProtoName);
            }
            TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
            if (tTVideoEngineImpl.mMediaPlayer != null) {
                if (tTVideoEngineImpl.mBufferProcessCallback == null) {
                    TTVideoEngineImpl.this.mMediaPlayer.setTraitObject(8, null);
                } else {
                    TTVideoEngineImpl tTVideoEngineImpl2 = TTVideoEngineImpl.this;
                    tTVideoEngineImpl2.mMediaPlayer.setTraitObject(8, new BufferProcessProto(tTVideoEngineImpl2.mBufferProcessCallback));
                }
            }
        }
    }

    /* renamed from: com.ss.ttvideoengine.TTVideoEngineImpl$8 */
    public class AnonymousClass8 extends Handler {
        public AnonymousClass8(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 10) {
                String str = (String) message.obj;
                long j = message.arg1;
                int i = message.arg2;
                String str2 = (String) TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.get("video");
                String str3 = (String) TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.get("audio");
                if (TTVideoEngineImpl.this.mState == 5) {
                    return;
                }
                if (TextUtils.isEmpty(str3) || !str3.equals(str)) {
                    if (!TextUtils.isEmpty(str2) && str2.equals(str) && TTVideoEngineImpl.this.mLogger != null) {
                        TTVideoEngineImpl.this.mLogger.setDashVideoCacheSize(j);
                        TTVideoEngineImpl.this.mLogger.setIntOption(182, i);
                    }
                } else if (TTVideoEngineImpl.this.mLogger != null) {
                    TTVideoEngineImpl.this.mLogger.setDashAudioCacheSize(j);
                    TTVideoEngineImpl.this.mLogger.setIntOption(183, i);
                }
                if (TTVideoEngineImpl.this.mUsingDataLoaderPlayFilePaths != null && TTVideoEngineImpl.this.mUsingDataLoaderPlayFilePaths.contains(str)) {
                    TTVideoEngineImpl.this.mVideoPreloadSize += j;
                    if (TTVideoEngineImpl.this.mLogger != null) {
                        TTVideoEngineImpl.this.mLogger.setVideoCacheSize(TTVideoEngineImpl.this.mVideoPreloadSize);
                        TTVideoEngineImpl.this.mLogger.setIntOption(181, i);
                    }
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                        String strLogcatTag = TTVideoEngineImpl.this.logcatTag();
                        StringBuilder sb = new StringBuilder();
                        sb.append("using mdl cache, key :");
                        sb.append(str);
                        sb.append(" size = ");
                        sb.append(j);
                        sb.append(" vid = ");
                        sb.append(TextUtils.isEmpty(TTVideoEngineImpl.this.mVideoID) ? "" : TTVideoEngineImpl.this.mVideoID);
                        sb.append(" groupid = ");
                        sb.append(TextUtils.isEmpty(TTVideoEngineImpl.this.mMDLGroupId) ? "" : TTVideoEngineImpl.this.mMDLGroupId);
                        sb.append(" miss reason = ");
                        sb.append(i);
                        TTVideoEngineLog.i(strLogcatTag, sb.toString());
                    }
                    if ((TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.size() < 2 || TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.containsValue(str)) && TTVideoEngineImpl.this.mListenerCompact.getVideoEngineInfoListener() != null) {
                        VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
                        videoEngineInfos.setKey(VideoEngineInfos.USING_MDL_FILEPATH_HIT_CACHE_SIZE);
                        videoEngineInfos.mUsingMDLPlayFilePath = str;
                        videoEngineInfos.mHitCacheSize = j;
                        TTVideoEngineImpl.this.notifyEngineInfo(videoEngineInfos, true);
                        return;
                    }
                    return;
                }
                if (TTVideoEngineImpl.this.mUsingDataLoaderPlayTaskKeys == null || !TTVideoEngineImpl.this.mUsingDataLoaderPlayTaskKeys.contains(str)) {
                    return;
                }
                TTVideoEngineImpl.this.mVideoPreloadSize += j;
                if (TTVideoEngineImpl.this.mLogger != null) {
                    TTVideoEngineImpl.this.mLogger.setVideoCacheSize(TTVideoEngineImpl.this.mVideoPreloadSize);
                    TTVideoEngineImpl.this.mLogger.setIntOption(181, i);
                }
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    String strLogcatTag2 = TTVideoEngineImpl.this.logcatTag();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("using mdl cache, key :");
                    sb2.append(str);
                    sb2.append(" size = ");
                    sb2.append(j);
                    sb2.append(" vid = ");
                    sb2.append(TextUtils.isEmpty(TTVideoEngineImpl.this.mVideoID) ? "" : TTVideoEngineImpl.this.mVideoID);
                    sb2.append(" groupid = ");
                    sb2.append(TextUtils.isEmpty(TTVideoEngineImpl.this.mMDLGroupId) ? "" : TTVideoEngineImpl.this.mMDLGroupId);
                    sb2.append(" miss reason = ");
                    sb2.append(i);
                    TTVideoEngineLog.i(strLogcatTag2, sb2.toString());
                }
                if ((TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.size() < 2 || TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.containsValue(str)) && TTVideoEngineImpl.this.mListenerCompact.getVideoEngineInfoListener() != null) {
                    VideoEngineInfos videoEngineInfos2 = new VideoEngineInfos();
                    videoEngineInfos2.setKey(VideoEngineInfos.USING_MDL_HIT_CACHE_SIZE);
                    videoEngineInfos2.mUsingMDLPlayTaskKey = str;
                    videoEngineInfos2.mHitCacheSize = j;
                    TTVideoEngineImpl.this.notifyEngineInfo(videoEngineInfos2, true);
                }
            }
        }
    }

    public static class DeleteBeforeDirFileRunnable implements Runnable {
        private Context context;

        public DeleteBeforeDirFileRunnable(Context context) {
            this.context = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            TTHelper.deleteBeforeDirFiles(this.context);
        }
    }

    public class IpInfo {
        public String dns;
        public String ip;
        public int isDNSCacheOpen;
        public int isServerDNSOpen;
        public String urlDesc;

        public IpInfo(String str, String str2, int i, int i2, String str3) {
            this.ip = str;
            this.dns = str2;
            this.isDNSCacheOpen = i;
            this.isServerDNSOpen = i2;
            this.urlDesc = str3;
        }
    }

    public static class MDLCacheSizeRunnable implements Runnable {
        private WeakReference<TTVideoEngineImpl> mVideoEngineRef;
        private ArrayList<String> temFilePaths;
        private ArrayList<String> temKeys;

        public MDLCacheSizeRunnable(TTVideoEngineImpl tTVideoEngineImpl, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
            this.temKeys = arrayList;
            this.temFilePaths = arrayList2;
        }

        @Override // java.lang.Runnable
        public void run() {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || tTVideoEngineImpl.mState == 5) {
                return;
            }
            String str = tTVideoEngineImpl.mVideoID;
            String str2 = tTVideoEngineImpl.mMDLGroupId;
            ArrayList<String> arrayList = this.temKeys;
            if (arrayList == null || arrayList.size() <= 0) {
                return;
            }
            for (int i = 0; i < this.temKeys.size(); i++) {
                String str3 = this.temKeys.get(i);
                long cacheFileSize = TTVideoEngine.getCacheFileSize(str3);
                int missReason = cacheFileSize == 0 ? (int) TTVideoEngine.getMissReason(1, str3, str, str2) : 0;
                if (tTVideoEngineImpl.mHandler != null) {
                    tTVideoEngineImpl.mHandler.sendMessage(Message.obtain(tTVideoEngineImpl.mHandler, 10, (int) cacheFileSize, missReason, str3));
                }
            }
        }
    }

    public static class MDLSubtitleCacheSizeRunnable implements Runnable {
        private final WeakReference<TTVideoEngineImpl> mEngineRef;
        private final String mSubPathInfo;
        private final int mSubtitleId;

        /* renamed from: com.ss.ttvideoengine.TTVideoEngineImpl$MDLSubtitleCacheSizeRunnable$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ String val$cacheKey;
            final /* synthetic */ TTVideoEngineImpl val$engine;
            final /* synthetic */ String val$groupId;
            final /* synthetic */ int val$missReason;
            final /* synthetic */ long val$temCacheSize;
            final /* synthetic */ String val$vid;

            public AnonymousClass1(TTVideoEngineImpl tTVideoEngineImpl, String str, long j, String str2, String str3, int i) {
                tTVideoEngineImpl = tTVideoEngineImpl;
                str = str;
                j = j;
                str = str2;
                str = str3;
                i = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (tTVideoEngineImpl.isReleased()) {
                    return;
                }
                TTVideoEngineLog.i(tTVideoEngineImpl.logcatTag(), "using mdl cache subtitle, key :" + str + " size = " + j + " vid = " + str + " groupid = " + str + " miss reason = " + i);
                VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
                videoEngineInfos.setKey(VideoEngineInfos.USING_MDL_HIT_CACHE_SIZE_SUBTITLE);
                videoEngineInfos.mUsingMDLPlayTaskKey = str;
                videoEngineInfos.mHitCacheSize = j;
                tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos, true);
            }
        }

        public /* synthetic */ MDLSubtitleCacheSizeRunnable(TTVideoEngineImpl tTVideoEngineImpl, String str, int i, AnonymousClass1 anonymousClass1) {
            this(tTVideoEngineImpl, str, i);
        }

        @Override // java.lang.Runnable
        public void run() {
            TTVideoEngineImpl tTVideoEngineImpl = this.mEngineRef.get();
            if (tTVideoEngineImpl == null || tTVideoEngineImpl.isReleased() || TextUtils.isEmpty(this.mSubPathInfo)) {
                return;
            }
            try {
                SubDesInfoModel subDesInfoModel = new SubDesInfoModel(new JSONObject(this.mSubPathInfo));
                if (subDesInfoModel.subtitleCount() <= 0) {
                    return;
                }
                String str = tTVideoEngineImpl.mVideoID;
                String str2 = tTVideoEngineImpl.mMDLGroupId;
                SubModelProvider subModelProviderFindSubModel = subDesInfoModel.findSubModel(this.mSubtitleId);
                if (subModelProviderFindSubModel == null) {
                    List<SubModelProvider> subModelList = subDesInfoModel.getSubModelList();
                    subModelProviderFindSubModel = (subModelList == null || subModelList.isEmpty()) ? null : subModelList.get(0);
                }
                if (subModelProviderFindSubModel == null) {
                    return;
                }
                String cacheKey = subModelProviderFindSubModel.getCacheKey();
                if (TextUtils.isEmpty(cacheKey)) {
                    return;
                }
                long cacheFileSize = TTVideoEngine.getCacheFileSize(cacheKey);
                int missReason = cacheFileSize == 0 ? (int) TTVideoEngine.getMissReason(1, cacheKey, str, str2) : 0;
                tTVideoEngineImpl.mLogger.addSubCacheInfo(new SubCacheInfo(str, subModelProviderFindSubModel.getSubId(), TextUtils.isEmpty(subModelProviderFindSubModel.getOriginalUrl()) ? subModelProviderFindSubModel.getUrlString() : subModelProviderFindSubModel.getOriginalUrl(), subModelProviderFindSubModel.getUrlString(), subModelProviderFindSubModel.getCacheKey(), cacheFileSize));
                if (tTVideoEngineImpl.mHandler != null) {
                    tTVideoEngineImpl.mHandler.post(new Runnable() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.MDLSubtitleCacheSizeRunnable.1
                        final /* synthetic */ String val$cacheKey;
                        final /* synthetic */ TTVideoEngineImpl val$engine;
                        final /* synthetic */ String val$groupId;
                        final /* synthetic */ int val$missReason;
                        final /* synthetic */ long val$temCacheSize;
                        final /* synthetic */ String val$vid;

                        public AnonymousClass1(TTVideoEngineImpl tTVideoEngineImpl2, String cacheKey2, long cacheFileSize2, String str3, String str22, int missReason2) {
                            tTVideoEngineImpl = tTVideoEngineImpl2;
                            str = cacheKey2;
                            j = cacheFileSize2;
                            str = str3;
                            str = str22;
                            i = missReason2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if (tTVideoEngineImpl.isReleased()) {
                                return;
                            }
                            TTVideoEngineLog.i(tTVideoEngineImpl.logcatTag(), "using mdl cache subtitle, key :" + str + " size = " + j + " vid = " + str + " groupid = " + str + " miss reason = " + i);
                            VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
                            videoEngineInfos.setKey(VideoEngineInfos.USING_MDL_HIT_CACHE_SIZE_SUBTITLE);
                            videoEngineInfos.mUsingMDLPlayTaskKey = str;
                            videoEngineInfos.mHitCacheSize = j;
                            tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos, true);
                        }
                    });
                }
            } catch (JSONException e) {
                TTVideoEngineLog.d(e);
            }
        }

        private MDLSubtitleCacheSizeRunnable(TTVideoEngineImpl tTVideoEngineImpl, String str, int i) {
            this.mEngineRef = new WeakReference<>(tTVideoEngineImpl);
            this.mSubPathInfo = str;
            this.mSubtitleId = i;
        }
    }

    public static class MyABRStrategy extends ABRStrategy {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public /* synthetic */ MyABRStrategy(TTVideoEngineImpl tTVideoEngineImpl, AnonymousClass1 anonymousClass1) {
            this(tTVideoEngineImpl);
        }

        private String getNewBitrate(SparseIntArray sparseIntArray, String str, TTVideoEngineInternal tTVideoEngineInternal) throws JSONException {
            int i;
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("bitrate", 0);
                if (iOptInt <= 0 || (i = sparseIntArray.get(iOptInt)) <= 0) {
                    return str;
                }
                jSONObject.put("bitrate", i);
                str = jSONObject.toString();
                TTVideoEngineLog.d(TTVideoEngineInternal.logcatTag(tTVideoEngineInternal), "[ABR] getNewBitrate result:" + str);
                return str;
            } catch (JSONException e) {
                TTVideoEngineLog.d(TTVideoEngineInternal.logcatTag(tTVideoEngineInternal), "getNewBitrate " + e);
                return str;
            }
        }

        @Override // com.ss.ttm.player.ABRStrategy
        public int probeBitrate(int i) {
            ABRResult predict;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || tTVideoEngineImpl.mABRModule == null || (predict = tTVideoEngineImpl.mABRModule.getPredict()) == null || predict.size() <= 0) {
                return -1;
            }
            int bitrate = (int) predict.get(0).getBitrate();
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "[ABR] predict next segment bitrate:" + bitrate + "bps, this:" + tTVideoEngineImpl);
            }
            return bitrate;
        }

        private MyABRStrategy(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.ss.ttm.player.ABRStrategy
        public String probeBitrate(String str) throws JSONException {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || tTVideoEngineImpl.mABRModule == null) {
                return null;
            }
            TTVideoEngineLog.d(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "[ABR] predict next segment parmas:" + str);
            if (tTVideoEngineImpl.mPeakKeyBitrates.size() > 0) {
                str = getNewBitrate(tTVideoEngineImpl.mPeakKeyBitrates, str, tTVideoEngineImpl);
            }
            String predictByJsonParams = tTVideoEngineImpl.mABRModule.getPredictByJsonParams(str);
            if (!TextUtils.isEmpty(predictByJsonParams) && TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "[ABR] predict next segment result:" + predictByJsonParams + ", this:" + tTVideoEngineImpl);
            }
            return tTVideoEngineImpl.mAverageKeyBitrates.size() > 0 ? getNewBitrate(tTVideoEngineImpl.mAverageKeyBitrates, predictByJsonParams, tTVideoEngineImpl) : predictByJsonParams;
        }
    }

    public static class MyDNSCompletionListener implements DNSCompletionListener {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public MyDNSCompletionListener(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.ss.ttvideoengine.net.DNSCompletionListener
        public void onCancelled() {
            TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(this.mVideoEngineRef.get()), "dns cancelled");
        }

        @Override // com.ss.ttvideoengine.net.DNSCompletionListener
        public void onCompletion(JSONObject jSONObject, Error error) throws NumberFormatException {
            String strOptString;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return;
            }
            if (tTVideoEngineImpl.mShouldStop) {
                TTVideoEngineLog.w(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "MyDNSCompletionListener should stop");
                return;
            }
            if (error != null) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                    TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "dns failed:" + error.toString());
                }
                tTVideoEngineImpl.receivedError(error);
                return;
            }
            if (jSONObject != null) {
                strOptString = jSONObject.optString(DNSParser.DNS_RESULT_IP);
                long jOptLong = jSONObject.optLong("time");
                String strOptString2 = jSONObject.optString("dns_type");
                if (tTVideoEngineImpl.mLogger != null) {
                    tTVideoEngineImpl.mLogger.setDNSEndTime(jOptLong);
                    tTVideoEngineImpl.mLogger.setStringOption(86, strOptString2);
                }
            } else {
                strOptString = null;
            }
            if (!TextUtils.isEmpty(strOptString)) {
                tTVideoEngineImpl._parseDNSComplete(strOptString);
            } else {
                tTVideoEngineImpl.receivedError(new Error("", Error.ResultEmpty, "DNS result empty"));
                TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "dns parse empty");
            }
        }

        @Override // com.ss.ttvideoengine.net.DNSCompletionListener
        public void onRetry(Error error) {
            if (error != null) {
                return;
            }
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "fetcher should retry, error:" + error.toString());
            }
            if (tTVideoEngineImpl == null) {
                return;
            }
            tTVideoEngineImpl.mLogger.firstDNSFailed(error);
        }
    }

    public static class MyDrmTokenProcessedListener implements IntertrustDrmHelper.IntertrustDrmHelperListener {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public MyDrmTokenProcessedListener(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.ss.ttvideoengine.model.IntertrustDrmHelper.IntertrustDrmHelperListener
        public void onError(Error error) throws NumberFormatException {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || error == null) {
                return;
            }
            tTVideoEngineImpl.receivedError(error);
        }

        @Override // com.ss.ttvideoengine.model.IntertrustDrmHelper.IntertrustDrmHelperListener
        public void onTokenProcessed(Error error) throws NumberFormatException {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || tTVideoEngineImpl.mUserStopped) {
                return;
            }
            if (error != null) {
                tTVideoEngineImpl.receivedError(error);
            }
            int i = 2;
            if (tTVideoEngineImpl.mVideoModel != null) {
                String vType = tTVideoEngineImpl.mVideoModel.getVType();
                vType.getClass();
                switch (vType) {
                    case "hls":
                        i = 1;
                        break;
                    case "mpd":
                    case "dash":
                        break;
                    default:
                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(5)) {
                            TTVideoEngineLog.w(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "intertrust drm unsupported vtype:" + tTVideoEngineImpl.mVideoModel.getVType());
                            break;
                        }
                        break;
                }
            }
            IntertrustDrmHelper intertrustDrmHelper = tTVideoEngineImpl.mIntertrustDrmHelper;
            if (intertrustDrmHelper == null) {
                TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "mIntertrustDrmHelper is null, return.");
                return;
            }
            String strMakeUrl = intertrustDrmHelper.makeUrl(tTVideoEngineImpl.mURLInfo.hostURL, i);
            if (TextUtils.isEmpty(strMakeUrl)) {
                tTVideoEngineImpl.receivedError(new Error(Error.IntertrustDRM, Error.IntertrustDrmMakeUrlFail));
            } else {
                tTVideoEngineImpl._playInternal(strMakeUrl, tTVideoEngineImpl.mHeaders);
            }
        }
    }

    public static class MyFetcherListener implements VideoInfoFetcher.FetcherListener {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public MyFetcherListener(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onCompletion(VideoModel videoModel, Error error) throws NumberFormatException {
            boolean zOnFetchedVideoInfo;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return;
            }
            tTVideoEngineImpl.mIsFetchingInfo = false;
            if (videoModel == null || error != null) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                    TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "fetch info failed:" + error.toString());
                }
                if (error == null) {
                    tTVideoEngineImpl._logFetchedFailed(new Error(Error.FetchingInfo, Error.ResultEmpty, "fetch empty"));
                    tTVideoEngineImpl.receivedError(new Error(Error.FetchingInfo, Error.ResultEmpty, "fetch empty"));
                    return;
                } else {
                    if (error.parameters.containsKey("log_id")) {
                        tTVideoEngineImpl.mLogger.setStringOption(15, (String) error.parameters.get("log_id"));
                    }
                    tTVideoEngineImpl._logFetchedFailed(error);
                    tTVideoEngineImpl.receivedError(error);
                    return;
                }
            }
            tTVideoEngineImpl.mVideoModel = videoModel;
            TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "fetch info success");
            tTVideoEngineImpl._logFetchedVideoInfo(videoModel);
            if (tTVideoEngineImpl.mEnableTmpLog == 1) {
                tTVideoEngineImpl.showLongLog(tTVideoEngineImpl.mVideoModel.toMediaInfoJsonString());
            }
            tTVideoEngineImpl.mIsDashSource = videoModel.isDashSource();
            tTVideoEngineImpl.mDashEnabled = tTVideoEngineImpl.mIsDashSource;
            tTVideoEngineImpl.mEngineConfig.setIntOption(17, tTVideoEngineImpl.mIsDashSource ? 1 : 0);
            if (tTVideoEngineImpl.mCodecStrategyAdapter.isCodecStrategyValid()) {
                tTVideoEngineImpl.mCodecStrategyAdapter.correctStrategy(videoModel);
            }
            if (tTVideoEngineImpl.mIsPreloaderItem) {
                return;
            }
            tTVideoEngineImpl.fetchedVideoInfo(videoModel);
            if (tTVideoEngineImpl.mListenerCompact != null) {
                if (tTVideoEngineImpl.mLooperThread.checkSendMainLooper()) {
                    if (tTVideoEngineImpl.getConfigInt(558, tTVideoEngineImpl.mWaitForFetchInfoResult ? 1 : 0) != 0) {
                        tTVideoEngineImpl.mLooperThread.sendMainLooperMessage(411, 0, 0, tTVideoEngineImpl.mVideoModel);
                        if (tTVideoEngineImpl.mLooperThread.mMainMsgRetValue.readInt() == 1) {
                            zOnFetchedVideoInfo = true;
                        }
                    } else {
                        tTVideoEngineImpl.mLooperThread.postMainLooperMessage(411, 0, 0, tTVideoEngineImpl.mVideoModel);
                    }
                    zOnFetchedVideoInfo = false;
                } else {
                    zOnFetchedVideoInfo = tTVideoEngineImpl.mListenerCompact.onFetchedVideoInfo(videoModel);
                }
                if (zOnFetchedVideoInfo) {
                    tTVideoEngineImpl.mLogger.fetchedAndLeaveByUser(1);
                    return;
                }
                tTVideoEngineImpl.mLogger.fetchedAndLeaveByUser(0);
            }
            if (tTVideoEngineImpl.mCodecStrategyAdapter.isFetchSmartUrl()) {
                tTVideoEngineImpl.configResolution(CodecStrategy.SmartUrlVod.findTargetResolution(tTVideoEngineImpl.mVideoModel));
            }
            tTVideoEngineImpl._parseIPAddress(videoModel);
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onLog(String str) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "fetcher cancelled");
            if (tTVideoEngineImpl == null) {
                return;
            }
            tTVideoEngineImpl._logMessage(str);
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onRetry(Error error) {
            if (error == null) {
                return;
            }
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "fetcher should retry, error:" + error.toString());
            }
            if (tTVideoEngineImpl == null) {
                return;
            }
            tTVideoEngineImpl.mLogger.needRetryToFetch(error, tTVideoEngineImpl.mPlayAPIVersion);
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onStatusException(int i, String str) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return;
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "video status exception:" + i);
            }
            tTVideoEngineImpl.mIsFetchingInfo = false;
            if (tTVideoEngineImpl.mLogger != null) {
                tTVideoEngineImpl.mLogger.movieFinish(i, str);
            }
            if (tTVideoEngineImpl.mLooperThread.checkSendMainLooper()) {
                tTVideoEngineImpl.mLooperThread.postMainLooperMessage(410, i, 0, null);
            } else {
                tTVideoEngineImpl.mListenerCompact.onVideoStatusException(i);
            }
        }
    }

    public static class MyFrameMetadataListener implements FrameMetadataListener {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public /* synthetic */ MyFrameMetadataListener(TTVideoEngineImpl tTVideoEngineImpl, AnonymousClass1 anonymousClass1) {
            this(tTVideoEngineImpl);
        }

        @Override // com.ss.ttm.player.FrameMetadataListener
        public void frameDTSNotify(int i, long j, long j2) {
        }

        @Override // com.ss.ttm.player.FrameMetadataListener
        public void onFrameAboutToBeRendered(int i, long j, long j2, Map<Integer, String> map) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl != null && tTVideoEngineImpl.mTextureSurface != null) {
                tTVideoEngineImpl.mTextureSurface.frameMetaCallback(j, j2, map);
            }
            if (!tTVideoEngineImpl.mLooperThread.checkSendMainLooper()) {
                tTVideoEngineImpl.mListenerCompact.onFrameAboutToBeRendered(tTVideoEngineImpl.mEngineWrapper, i, j, j2, map);
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("type", Integer.valueOf(i));
            map2.put("pts", Long.valueOf(j));
            map2.put("wallClockTime", Long.valueOf(j2));
            map2.put("frameData", map);
            tTVideoEngineImpl.mLooperThread.postMainLooperMessage(421, 0, 0, map2);
        }

        @Override // com.ss.ttm.player.FrameMetadataListener
        public void receiveBinarySei(ByteBuffer byteBuffer) {
        }

        @Override // com.ss.ttm.player.FrameMetadataListener
        public void updateFrameTerminatedDTS(int i, long j, long j2) {
        }

        private MyFrameMetadataListener(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }
    }

    public static class MyHLSChooseStreamInterface extends HLSChooseStreamInterface {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public MyHLSChooseStreamInterface(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.ss.ttm.player.HLSChooseStreamInterface
        public int chooseRenditionInfoId(int i) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || tTVideoEngineImpl.mHLSChooseStreamCb == null) {
                return -1;
            }
            return tTVideoEngineImpl.mHLSChooseStreamCb.chooseRenditionInfoId(i);
        }

        @Override // com.ss.ttm.player.HLSChooseStreamInterface
        public int chooseVariantBandWidth() {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || tTVideoEngineImpl.mHLSChooseStreamCb == null) {
                return -1;
            }
            return tTVideoEngineImpl.mHLSChooseStreamCb.chooseVariantBandWidth();
        }

        @Override // com.ss.ttm.player.HLSChooseStreamInterface
        public void streamInfos(HLSChooseStreamInterface.Variant[] variantArr) {
            TTVideoEngineMasterPlaylist tTVideoEngineMasterPlaylistConvert = TTVideoEnginePlayHLSChooseStreamCallback.convert(variantArr);
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return;
            }
            TTVideoEngineLog.d(tTVideoEngineImpl.logcatTag(), "MyHLSChooseStreamInterface streamInfos");
            if (tTVideoEngineImpl.mHLSChooseStreamCb != null) {
                tTVideoEngineImpl.mHLSChooseStreamCb.streamInfos(tTVideoEngineMasterPlaylistConvert);
            }
            if (tTVideoEngineImpl.mEnableMasterM3u8ABR > 0) {
                tTVideoEngineImpl._startMasterM3u8ABRModule(tTVideoEngineMasterPlaylistConvert);
            }
        }
    }

    public static class MyLoggerDataSource implements EventLoggerSource {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public MyLoggerDataSource(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public Map<String, Long> bytesInfo() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("vds", Long.valueOf(mediaPlayer.getLongOption(45, 0L)));
            map.put("vps", Long.valueOf(mediaPlayer.getLongOption(46, 0L)));
            map.put("download_speed", Long.valueOf(mediaPlayer.getLongOption(63, -1L)));
            map.put("vlen", Long.valueOf(mediaPlayer.getLongOption(72, -1L)));
            map.put("alen", Long.valueOf(mediaPlayer.getLongOption(73, -1L)));
            map.put("vDecLen", Long.valueOf(mediaPlayer.getLongOption(602, -1L)));
            map.put("aDecLen", Long.valueOf(mediaPlayer.getLongOption(603, -1L)));
            map.put("vBaseLen", Long.valueOf(mediaPlayer.getLongOption(604, -1L)));
            map.put("aBaseLen", Long.valueOf(mediaPlayer.getLongOption(605, -1L)));
            map.put("avGap", Long.valueOf(mediaPlayer.getLongOption(606, -1L)));
            map.put("single_vds", Long.valueOf(mediaPlayer.getLongOption(145, 0L)));
            map.put("accu_vds", Long.valueOf(mediaPlayer.getLongOption(476, 0L)));
            return map;
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public ArrayList forebackSwitchList() {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl != null && tTVideoEngineImpl.mVideoEngineGetInfoListener != null) {
                Object info = tTVideoEngineImpl.mVideoEngineGetInfoListener.getInfo(2);
                if (info instanceof ArrayList) {
                    return (ArrayList) info;
                }
            }
            return null;
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public float getLogValueFloat(int i) {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1.0f;
            }
            if (i == 82) {
                return mediaPlayer.getFloatOption(151, -1.0f);
            }
            if (i != 83) {
                return -1.0f;
            }
            return mediaPlayer.getFloatOption(150, -1.0f);
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public int getLogValueInt(int i) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return -1;
            }
            switch (i) {
                case 21:
                    break;
                case 22:
                    break;
                case 23:
                    break;
                case 24:
                    MediaPlayer mediaPlayer = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer != null) {
                        if (tTVideoEngineImpl.mVideoCodecType < 0) {
                            tTVideoEngineImpl.mVideoCodecType = mediaPlayer.getIntOption(157, -1);
                        }
                        break;
                    }
                    break;
                case 25:
                    MediaPlayer mediaPlayer2 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer2 != null) {
                        if (tTVideoEngineImpl.mAudioCodecType < 0) {
                            tTVideoEngineImpl.mAudioCodecType = mediaPlayer2.getIntOption(158, -1);
                        }
                        break;
                    }
                    break;
                case 26:
                    break;
                case 27:
                    MediaPlayer mediaPlayer3 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer3 != null) {
                        if (mediaPlayer3.isMute()) {
                        }
                    }
                    break;
                case 30:
                    break;
                case 34:
                    break;
                case 35:
                    break;
                case 36:
                    break;
                case 42:
                    MediaPlayer mediaPlayer4 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer4 != null) {
                        break;
                    }
                    break;
                case 43:
                    MediaPlayer mediaPlayer5 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer5 != null) {
                        break;
                    }
                    break;
                case 44:
                    MediaPlayer mediaPlayer6 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer6 != null) {
                        break;
                    }
                    break;
                case 49:
                    MediaPlayer mediaPlayer7 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer7 != null) {
                        break;
                    }
                    break;
                case 61:
                    MediaPlayer mediaPlayer8 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer8 != null) {
                        break;
                    }
                    break;
                case 63:
                    if (tTVideoEngineImpl.mVideoCodecProfile == -1) {
                        MediaPlayer mediaPlayer9 = tTVideoEngineImpl.mMediaPlayer;
                        if (mediaPlayer9 != null) {
                            tTVideoEngineImpl.mVideoCodecProfile = mediaPlayer9.getIntOption(403, -1);
                        }
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (tTVideoEngineImpl.mAudioCodecProfile == -1) {
                        MediaPlayer mediaPlayer10 = tTVideoEngineImpl.mMediaPlayer;
                        if (mediaPlayer10 != null) {
                            tTVideoEngineImpl.mAudioCodecProfile = mediaPlayer10.getIntOption(402, -1);
                        }
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (tTVideoEngineImpl.mCurPosition <= 0) {
                        MediaPlayer mediaPlayer11 = tTVideoEngineImpl.mMediaPlayer;
                        if (mediaPlayer11 != null) {
                            break;
                        }
                    } else {
                        break;
                    }
                    break;
                case 69:
                    MediaPlayer mediaPlayer12 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer12 != null) {
                        break;
                    }
                    break;
                case 77:
                    MediaPlayer mediaPlayer13 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer13 != null) {
                        break;
                    }
                    break;
                case 79:
                    MediaPlayer mediaPlayer14 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer14 != null) {
                        break;
                    }
                    break;
                case 81:
                    MediaPlayer mediaPlayer15 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer15 != null) {
                        break;
                    }
                    break;
                case 84:
                    MediaPlayer mediaPlayer16 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer16 != null) {
                        break;
                    }
                    break;
                case 85:
                    break;
                case 87:
                    if (tTVideoEngineImpl.mSurface == null) {
                    }
                    break;
                case 88:
                    break;
                case 89:
                    HeadsetStateMonitor headsetStateMonitor = tTVideoEngineImpl.mHeadsetMonitor;
                    if (headsetStateMonitor != null) {
                        break;
                    }
                    break;
                case 90:
                    HeadsetStateMonitor headsetStateMonitor2 = tTVideoEngineImpl.mHeadsetMonitor;
                    if (headsetStateMonitor2 != null) {
                        break;
                    }
                    break;
                case 94:
                    if (tTVideoEngineImpl.mVideoEngineGetInfoListener != null) {
                        Object info = tTVideoEngineImpl.mVideoEngineGetInfoListener.getInfo(1);
                        if (info instanceof Integer) {
                            break;
                        }
                    }
                    break;
                case 97:
                    MediaPlayer mediaPlayer17 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer17 != null) {
                        break;
                    }
                    break;
                case 100:
                    break;
                case 101:
                    break;
                case 103:
                    MediaPlayer mediaPlayer18 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer18 != null) {
                        break;
                    }
                    break;
                case 109:
                    IABRModule iABRModule = tTVideoEngineImpl.mABRModule;
                    if (iABRModule != null) {
                        break;
                    }
                    break;
                case 113:
                    int i2 = tTVideoEngineImpl.mSetValidSurfaceTimeout;
                    tTVideoEngineImpl.mSetValidSurfaceTimeout = 0;
                    break;
                case 114:
                    MediaPlayer mediaPlayer19 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer19 != null) {
                        break;
                    }
                    break;
                case 121:
                    break;
                case 122:
                    break;
                case 142:
                    MediaPlayer mediaPlayer20 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer20 != null) {
                        break;
                    }
                    break;
                case 145:
                    MediaPlayer mediaPlayer21 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer21 != null) {
                        break;
                    }
                    break;
                case 147:
                    MediaPlayer mediaPlayer22 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer22 != null) {
                        break;
                    }
                    break;
                case 148:
                    break;
                case 154:
                    MediaPlayer mediaPlayer23 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer23 != null) {
                        break;
                    }
                    break;
                case 156:
                    MediaPlayer mediaPlayer24 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer24 != null) {
                        break;
                    }
                    break;
                case 160:
                    MediaPlayer mediaPlayer25 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer25 != null) {
                        break;
                    }
                    break;
            }
            return -1;
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public long getLogValueLong(int i) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return -1L;
            }
            if (i == 95) {
                if (tTVideoEngineImpl.mVideoEngineGetInfoListener == null) {
                    return -1L;
                }
                Object info = tTVideoEngineImpl.mVideoEngineGetInfoListener.getInfo(3);
                if (info instanceof Long) {
                    return ((Long) info).longValue();
                }
                return -1L;
            }
            MediaPlayer mediaPlayer = tTVideoEngineImpl.mMediaPlayer;
            if (mediaPlayer == null) {
                return -1L;
            }
            if (i == 91) {
                return tTVideoEngineImpl.mLastSwitchRadioModeTime;
            }
            if (i == 92) {
                return tTVideoEngineImpl.mLastSwitchResolutionTime;
            }
            if (i == 137) {
                return mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_MASK_DOWNLOAD_SIZE, -1L);
            }
            if (i == 138) {
                return mediaPlayer.getLongOption(856, -1L);
            }
            if (i == 140) {
                return mediaPlayer.getLongOption(752, -1L);
            }
            if (i == 141) {
                return mediaPlayer.getLongOption(753, -1L);
            }
            switch (i) {
                case 7:
                    break;
                case 10:
                    break;
                case 11:
                    break;
                case 12:
                    break;
                case 13:
                    break;
                case 14:
                    break;
                case 15:
                    break;
                case 16:
                    break;
                case 17:
                    break;
                case 18:
                    break;
                case 19:
                    break;
                case 45:
                    break;
                case 66:
                    break;
                case 68:
                    break;
                case 75:
                    break;
                case 96:
                    break;
                case 112:
                    break;
                case 144:
                    break;
                case 149:
                    break;
                case 150:
                    break;
                case 152:
                    break;
                case 153:
                    break;
                case 156:
                    break;
                case 157:
                    break;
                case 158:
                    break;
                case 159:
                    break;
                default:
                    switch (i) {
                        case 38:
                            break;
                        case 39:
                            break;
                        case 40:
                            break;
                        case 41:
                            break;
                        default:
                            switch (i) {
                                case 51:
                                    break;
                                case 52:
                                    break;
                                case 53:
                                    break;
                                case 54:
                                    break;
                                default:
                                    switch (i) {
                                        case 56:
                                            break;
                                        case 57:
                                            break;
                                        case 58:
                                            break;
                                        default:
                                            switch (i) {
                                                case 70:
                                                    break;
                                                case 71:
                                                    break;
                                                case 72:
                                                    break;
                                                case 73:
                                                    break;
                                                default:
                                                    switch (i) {
                                                        case 104:
                                                            break;
                                                        case 105:
                                                            break;
                                                        case 106:
                                                            break;
                                                        case 107:
                                                            break;
                                                        case 108:
                                                            break;
                                                        default:
                                                            switch (i) {
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
            }
            return -1L;
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public Map<String, Object> getLogValueMap(int i) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || i != 155 || tTVideoEngineImpl.mVideoEngineGetInfoListener == null) {
                return null;
            }
            return tTVideoEngineImpl.mVideoEngineGetInfoListener.getInfoMap(4);
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public String getLogValueStr(int i) throws IOException {
            String str;
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            String str2 = "";
            if (tTVideoEngineImpl == null) {
                return "";
            }
            if (i == 0) {
                MediaPlayer mediaPlayer2 = tTVideoEngineImpl.mMediaPlayer;
                if (mediaPlayer2 != null) {
                    String stringOption = mediaPlayer2.getStringOption(478);
                    int intOption = tTVideoEngineImpl.mMediaPlayer.getIntOption(141, -1);
                    if (intOption == 1) {
                        stringOption = "h265";
                    } else if (intOption == 33) {
                        stringOption = "h266";
                    }
                    if (!tTVideoEngineImpl.isInHousePlayer() && intOption == 0) {
                        stringOption = "h264";
                    }
                    str = TextUtils.isEmpty(stringOption) ? "unknown_codec" : stringOption;
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                        TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "video codec: " + str);
                    }
                    return str;
                }
            } else if (i == 1) {
                MediaPlayer mediaPlayer3 = tTVideoEngineImpl.mMediaPlayer;
                if (mediaPlayer3 != null) {
                    int intOption2 = mediaPlayer3.getIntOption(139, -1);
                    if (intOption2 == 0) {
                        return "opengl";
                    }
                    if (intOption2 == 1) {
                        return "nativewindow";
                    }
                }
            } else if (i == 2) {
                MediaPlayer mediaPlayer4 = tTVideoEngineImpl.mMediaPlayer;
                if (mediaPlayer4 != null) {
                    return mediaPlayer4.getStringOption(5002);
                }
            } else {
                if (i == 3) {
                    return tTVideoEngineImpl.mAPIString;
                }
                if (i == 4) {
                    return tTVideoEngineImpl.getNetClientSetByUser() == null ? "own" : "user";
                }
                if (i == 5) {
                    MediaPlayer mediaPlayer5 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer5 != null) {
                        return mediaPlayer5.getStringOption(71);
                    }
                } else if (i == 110) {
                    MediaPlayer mediaPlayer6 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer6 != null) {
                        return mediaPlayer6.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_ERR_NO_VIDEO);
                    }
                } else {
                    if (i == 111) {
                        if (TTVideoEngineImpl.mChipBoardName == null) {
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new FileReader("proc/cpuinfo"));
                                String line = bufferedReader.readLine();
                                while (true) {
                                    if (line == null) {
                                        break;
                                    }
                                    if (line.contains("Hardware")) {
                                        String[] strArrSplit = line.split(":");
                                        if (strArrSplit.length > 1) {
                                            str2 = strArrSplit[1];
                                        }
                                    } else {
                                        line = bufferedReader.readLine();
                                    }
                                }
                                String unused = TTVideoEngineImpl.mChipBoardName = str2.trim();
                            } catch (Exception e) {
                                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                                    TTVideoEngineLog.d(e);
                                }
                            }
                        }
                        return TTVideoEngineImpl.mChipBoardName;
                    }
                    switch (i) {
                        case 29:
                            return tTVideoEngineImpl.mAuthorization;
                        case 37:
                            return DataLoaderHelper.getDataLoader().getStringValue(6);
                        case 46:
                            return tTVideoEngineImpl.mLogger != null ? tTVideoEngineImpl.mLogger.getExtraInfo() : "";
                        case 55:
                            MediaPlayer mediaPlayer7 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer7 != null) {
                                return mediaPlayer7.getStringOption(609);
                            }
                        case 65:
                            MediaPlayer mediaPlayer8 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer8 != null) {
                                return mediaPlayer8.getStringOption(516);
                            }
                        case 76:
                            return tTVideoEngineImpl.currentVideoInfo != null ? tTVideoEngineImpl.currentVideoInfo.getValueStr(7) : "";
                        case 78:
                            MediaPlayer mediaPlayer9 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer9 != null) {
                                return mediaPlayer9.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST);
                            }
                        case 80:
                            MediaPlayer mediaPlayer10 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer10 != null) {
                                return mediaPlayer10.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OUTFPS_LIST);
                            }
                        case 102:
                            return tTVideoEngineImpl.mAbrVer;
                        case 139:
                            if (tTVideoEngineImpl.getConfigInt(1402, tTVideoEngineImpl.mEnableReportPreloadTraceId ? 1 : 0) != 1) {
                                return null;
                            }
                            String str3 = tTVideoEngineImpl.mVideoID;
                            String str4 = tTVideoEngineImpl.mMDLGroupId;
                            String preloadTraceId = DataLoaderHelper.getDataLoader().getPreloadTraceId(TextUtils.isEmpty(str4) ? str3 : str4);
                            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                                TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "get preloadTraceId = " + preloadTraceId + ", groupId = " + str4 + ", videoID = " + str3 + ", engine = " + tTVideoEngineImpl);
                            }
                            if (!TextUtils.isEmpty(preloadTraceId)) {
                                DataLoaderHelper.getDataLoader().resetPreloadTraceId(str3);
                                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                                    TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "reset preloadTraceId = " + preloadTraceId);
                                }
                            }
                            return preloadTraceId;
                        case 143:
                            return (tTVideoEngineImpl.getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_PRELOAD_GEAR, tTVideoEngineImpl.mEnablePreloadGear) != 1 || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) ? "" : mediaPlayer.getStringOption(755);
                        case 146:
                            MediaPlayer mediaPlayer11 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer11 != null) {
                                String stringOption2 = mediaPlayer11.getStringOption(479);
                                str = TextUtils.isEmpty(stringOption2) ? "unknown_codec" : stringOption2;
                                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                                    TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "audio codec: " + str);
                                }
                                return str;
                            }
                        case 151:
                            MediaPlayer mediaPlayer12 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer12 != null) {
                                return mediaPlayer12.getStringOption(481);
                            }
                        case 157:
                            MediaPlayer mediaPlayer13 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer13 != null) {
                                return mediaPlayer13.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_STALL_DIFF_LIST);
                            }
                        default:
                            switch (i) {
                                case 31:
                                    try {
                                        return Build.BOARD;
                                    } catch (Exception e2) {
                                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                                            TTVideoEngineLog.d(e2);
                                        }
                                        return "";
                                    }
                                case 32:
                                    try {
                                        return Build.HARDWARE;
                                    } catch (Exception e3) {
                                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                                            TTVideoEngineLog.d(e3);
                                        }
                                        return "";
                                    }
                                case 33:
                                    MediaPlayer mediaPlayer14 = tTVideoEngineImpl.mMediaPlayer;
                                    if (mediaPlayer14 != null) {
                                        return mediaPlayer14.getStringOption(200);
                                    }
                                default:
                                    return "";
                            }
                    }
                }
            }
            return "";
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public String getMediaLoaderInfo() {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl != null && tTVideoEngineImpl.getConfigInt(160, tTVideoEngineImpl.mDataLoaderEnable) != 0) {
                return DataLoaderHelper.getDataLoader().getPlayLog(tTVideoEngineImpl.mTraceId);
            }
            int configInt = tTVideoEngineImpl != null ? tTVideoEngineImpl.getConfigInt(160, tTVideoEngineImpl.mDataLoaderEnable) : 0;
            if (!TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                return null;
            }
            TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "videoEngine is:" + tTVideoEngineImpl + ", dataloader enable:" + configInt);
            return null;
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public void onInfo(int i, Map map) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            switch (i) {
                case 0:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mListenerCompact.getVideoEngineInfoListener() != null) {
                        VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
                        videoEngineInfos.setKey(VideoEngineInfos.USING_BUFFERING_START_INFOS);
                        videoEngineInfos.setObject(map);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos, false);
                        break;
                    }
                    break;
                case 1:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mListenerCompact.getVideoEngineInfoListener() != null) {
                        VideoEngineInfos videoEngineInfos2 = new VideoEngineInfos();
                        videoEngineInfos2.setKey(VideoEngineInfos.USING_BUFFERING_END_INFOS);
                        videoEngineInfos2.setObject(map);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos2, false);
                        break;
                    }
                    break;
                case 2:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mListenerCompact.getVideoEngineInfoListener() != null) {
                        JSONObject jSONObject = new JSONObject(map);
                        VideoEngineInfos videoEngineInfos3 = new VideoEngineInfos();
                        videoEngineInfos3.setKey(VideoEngineInfos.USING_FIRST_FRAME_SPLIT_INFOS);
                        videoEngineInfos3.setObject(jSONObject);
                        videoEngineInfos3.setGroupID(tTVideoEngineImpl.mGroupID);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos3, true);
                        break;
                    }
                    break;
                case 3:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mListenerCompact.getVideoEngineInfoListener() != null) {
                        VideoEngineInfos videoEngineInfos4 = new VideoEngineInfos();
                        videoEngineInfos4.setKey(VideoEngineInfos.USING_OUTSYNC_START_INFOS);
                        videoEngineInfos4.setObject(map);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos4, false);
                        break;
                    }
                    break;
                case 4:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mListenerCompact.getVideoEngineInfoListener() != null) {
                        VideoEngineInfos videoEngineInfos5 = new VideoEngineInfos();
                        videoEngineInfos5.setKey(VideoEngineInfos.USING_OUTSYNC_END_INFOS);
                        videoEngineInfos5.setObject(map);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos5, false);
                        break;
                    }
                    break;
                case 5:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mListenerCompact.getVideoEngineInfoListener() != null) {
                        VideoEngineInfos videoEngineInfos6 = new VideoEngineInfos();
                        videoEngineInfos6.setKey(VideoEngineInfos.USING_NO_RENDER_START_INFOS);
                        videoEngineInfos6.setObject(map);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos6, false);
                        break;
                    }
                    break;
                case 6:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mListenerCompact.getVideoEngineInfoListener() != null) {
                        VideoEngineInfos videoEngineInfos7 = new VideoEngineInfos();
                        videoEngineInfos7.setKey(VideoEngineInfos.USING_NO_RENDER_END_INFOS);
                        videoEngineInfos7.setObject(map);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos7, false);
                        break;
                    }
                    break;
            }
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public Map<String, String> versionInfo() {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return null;
            }
            HashMap map = new HashMap();
            String value = TTPlayerConfiger.getValue(14, "");
            int i = tTVideoEngineImpl.mPlayerType;
            if (i == 0 || i == 1) {
                map.put(o.nm0, TTVideoEngineImpl.SERVER_LOG_VERSION);
                MediaPlayer mediaPlayer = tTVideoEngineImpl.mMediaPlayer;
                if (mediaPlayer != null) {
                    String stringOption = mediaPlayer.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_PLAYER_LIB_NAME);
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                        TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "playerLibName:" + stringOption);
                    }
                    if ("ttmplayerbeta" == stringOption) {
                        map.put("pv", TTVideoEngineImpl.OWN_PLAYER_VERSION_BETA);
                    } else {
                        map.put("pv", TTVideoEngineImpl.OWN_PLAYER_VERSION);
                    }
                } else {
                    map.put("pv", TTVideoEngineImpl.OWN_PLAYER_VERSION);
                }
                map.put(t.x, value);
                map.put("sdk_version", "1.10.218.103-standard");
            } else if (i == 2) {
                map.put(o.nm0, TTVideoEngineImpl.SERVER_LOG_VERSION);
                map.put("pv", "1.0");
                map.put(t.x, "0");
                map.put("sdk_version", "1.10.218.103-standard");
            } else if (i == 5) {
                map.put(o.nm0, TTVideoEngineImpl.SERVER_LOG_VERSION);
                map.put("pv", TTVideoEngineImpl.EXO_PLAYER_VERSION);
                map.put(t.x, "5");
                map.put("sdk_version", "1.10.218.103-standard");
            } else {
                map.put(o.nm0, TTVideoEngineImpl.SERVER_LOG_VERSION);
                map.put("pv", TTVideoEngineImpl.OWN_LITE_PLAYER_VERSION);
                map.put(t.x, value);
                map.put("sdk_version", "1.10.218.103-standard");
            }
            map.put("trv", TextureRenderConfig.getValue(24));
            try {
                int i2 = oOooOoOooO.f19248oOooOoOooO;
                map.put("ffv", (String) oOooOoOooO.class.getMethod("getFFmpegVersion", null).invoke(null, null));
                return map;
            } catch (Throwable th) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(5)) {
                    TTVideoEngineLog.w(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "get ffmpeg version error: " + th.toString());
                }
                return map;
            }
        }
    }

    public static class MyPlayStateSupplier implements IPlayStateSupplier {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;
        private int mSidxVideoWindowSize = -1;
        private int mSidxAudioWindowSize = -1;

        public MyPlayStateSupplier(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public Map<String, IBufferInfo> getAudioBufferInfo() {
            List<VideoInfo> videoInfoList;
            HashMap map = new HashMap();
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl != null && tTVideoEngineImpl.mVideoModel != null && (videoInfoList = tTVideoEngineImpl.mVideoModel.getVideoInfoList()) != null && videoInfoList.size() != 0) {
                for (VideoInfo videoInfo : videoInfoList) {
                    if (videoInfo != null && videoInfo.getMediatype() == VideoRef.TYPE_AUDIO) {
                        ABRBufferInfo aBRBufferInfo = new ABRBufferInfo();
                        String valueStr = videoInfo.getValueStr(15);
                        aBRBufferInfo.setStreamId(valueStr);
                        aBRBufferInfo.setFileAvailSize(TTVideoEngine.getCacheFileSize(valueStr));
                        if (videoInfo.getBitrateFitterInfo() != null) {
                            aBRBufferInfo.setHeadSize(r4.getHeaderSize());
                        }
                        map.put("" + videoInfo.getValueInt(3), aBRBufferInfo);
                    }
                }
            }
            return map;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public float getAverageDownloadSpeed(int i, int i2, boolean z) {
            ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
            if (iSpeedPredictor != null) {
                return iSpeedPredictor.getAverageDownloadSpeed(i, i2, z);
            }
            return -1.0f;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getCurrentDownloadAudioBitrate() {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return -1;
            }
            return tTVideoEngineImpl.mABRCurrentDownloadedAudioBitrate;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getCurrentDownloadAudioSegmentIndex() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            return mediaPlayer.getIntOption(519, -1);
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getCurrentDownloadVideoBitrate() {
            MediaPlayer mediaPlayer;
            int i;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            int intOption = mediaPlayer.getIntOption(601, -1);
            return (tTVideoEngineImpl.mPeakKeyBitrates.size() <= 0 || (i = tTVideoEngineImpl.mPeakKeyBitrates.get(intOption)) <= 0) ? intOption : i;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getCurrentDownloadVideoSegmentIndex() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            return mediaPlayer.getIntOption(520, -1);
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getCurrentPlaybackTime() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            return mediaPlayer.getCurrentPosition();
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public float getDownloadSpeed() {
            Map<String, String> downloadSpeed;
            ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
            if (iSpeedPredictor == null || (downloadSpeed = iSpeedPredictor.getDownloadSpeed(VideoRef.TYPE_VIDEO)) == null || downloadSpeed.get("download_speed") == null) {
                return -1.0f;
            }
            return Float.parseFloat(downloadSpeed.get("download_speed"));
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getLoaderType() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            try {
                return Integer.parseInt(mediaPlayer.getStringOption(200));
            } catch (Exception e) {
                if (!TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    return -1;
                }
                TTVideoEngineLog.d(e);
                return -1;
            }
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getMaxCacheAudioTime() {
            MediaPlayer mediaPlayer;
            int intOption;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null || (intOption = mediaPlayer.getIntOption(24, -1)) <= 0) {
                return 30000;
            }
            return intOption * 1000;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getMaxCacheVideoTime() {
            MediaPlayer mediaPlayer;
            int intOption;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null || (intOption = mediaPlayer.getIntOption(24, -1)) <= 0) {
                return 30000;
            }
            return intOption * 1000;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public float getNetworkSpeed() {
            ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
            if (iSpeedPredictor == null) {
                return -1.0f;
            }
            float predictSpeed = iSpeedPredictor.getPredictSpeed(0);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TTVideoEngineInternal.logcatTag(this.mVideoEngineRef.get()), "[ABR] get network speed:" + predictSpeed);
            }
            return predictSpeed;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getNetworkState() {
            return TTNetWorkListener.getInstance().getCurrentAccessType();
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public float getPlaySpeed() {
            PlaybackParams playbackParams;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (playbackParams = tTVideoEngineImpl.mPlaybackParams) == null) {
                return 1.0f;
            }
            return playbackParams.getSpeed();
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getPlayerAudioCacheTime() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            return (int) mediaPlayer.getLongOption(73, -1L);
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getPlayerVideoCacheTime() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            return (int) mediaPlayer.getLongOption(72, -1L);
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public List<? extends ISegmentInfo> getSegmentInfoList(int i, int i2) {
            MediaPlayer mediaPlayer;
            Object objectOption;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            if (i != this.mSidxVideoWindowSize) {
                this.mSidxVideoWindowSize = i;
                mediaPlayer.setIntOption(522, i);
            }
            if (i2 != this.mSidxAudioWindowSize) {
                this.mSidxAudioWindowSize = i2;
                mediaPlayer.setIntOption(523, i2);
            }
            if ((mediaPlayer instanceof MediaPlayerWrapper) && (objectOption = ((MediaPlayerWrapper) mediaPlayer).getObjectOption(521)) != null) {
                for (Object obj : (Object[]) objectOption) {
                    arrayList.add(new SegmentInfo(obj));
                }
            }
            return arrayList;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public float getSpeedConfidence() {
            ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
            if (iSpeedPredictor == null) {
                return -1.0f;
            }
            float lastPredictConfidence = iSpeedPredictor.getLastPredictConfidence();
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TTVideoEngineInternal.logcatTag(this.mVideoEngineRef.get()), "[ABR] get network confidence:" + lastPredictConfidence);
            }
            return lastPredictConfidence;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public Queue<IABRModuleSpeedRecord> getTimelineNetworkSpeed() {
            return null;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public Map<String, IBufferInfo> getVideoBufferInfo() {
            List<VideoInfo> videoInfoList;
            HashMap map = new HashMap();
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl != null && tTVideoEngineImpl.mVideoModel != null && (videoInfoList = tTVideoEngineImpl.mVideoModel.getVideoInfoList()) != null && videoInfoList.size() != 0) {
                for (VideoInfo videoInfo : videoInfoList) {
                    if (videoInfo != null && videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                        ABRBufferInfo aBRBufferInfo = new ABRBufferInfo();
                        String valueStr = videoInfo.getValueStr(15);
                        aBRBufferInfo.setStreamId(valueStr);
                        aBRBufferInfo.setFileAvailSize(TTVideoEngine.getCacheFileSize(valueStr));
                        if (videoInfo.getBitrateFitterInfo() != null) {
                            aBRBufferInfo.setHeadSize(r4.getHeaderSize());
                        }
                        map.put("" + videoInfo.getValueInt(3), aBRBufferInfo);
                    }
                }
            }
            return map;
        }
    }

    public static class MyReleaseRunnable implements Runnable {
        private IABRModule mABRModule;
        private WeakReference<TTVideoEngineImpl> mEngineRef;
        private MediaPlayer mPlayer;

        public MyReleaseRunnable(TTVideoEngineImpl tTVideoEngineImpl, MediaPlayer mediaPlayer, IABRModule iABRModule) {
            this.mEngineRef = new WeakReference<>(tTVideoEngineImpl);
            this.mPlayer = mediaPlayer;
            this.mABRModule = iABRModule;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.mPlayer != null) {
                try {
                    TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(this.mEngineRef.get()), "MyReleaseRunnable release");
                    this.mPlayer.release();
                    this.mPlayer = null;
                    IABRModule iABRModule = this.mABRModule;
                    if (iABRModule != null) {
                        iABRModule.release();
                        this.mABRModule = null;
                    }
                } catch (Exception e) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                        TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(this.mEngineRef.get()), e.toString());
                    }
                }
            }
        }
    }

    public static class MySubFetcherListener implements SubInfoFetcher.FetcherListener {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public MySubFetcherListener(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.ss.ttvideoengine.fetcher.SubInfoFetcher.FetcherListener
        public void onCompletion(@Nullable SubInfoFetcher.SubResult subResult, @Nullable Error error) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return;
            }
            SubInfoListener subInfoListener = tTVideoEngineImpl.mSubInfoListener;
            SubInfoSimpleCallBack subInfoSimpleCallBack = tTVideoEngineImpl.mSubInfoCallBack;
            String str = subResult == null ? null : subResult.jsonString;
            if (subInfoListener != null && tTVideoEngineImpl.mEnableSub > 0) {
                subInfoListener.onSubPathInfo(str, error);
            } else if (subInfoSimpleCallBack == null || tTVideoEngineImpl.mEnableSub <= 0) {
                TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "mSubInfoListener is null");
            } else {
                subInfoSimpleCallBack.onSubPathInfo(str, error);
            }
            if (subResult != null && error == null) {
                if (tTVideoEngineImpl.mMediaPlayer != null) {
                    tTVideoEngineImpl._setSubInfoToMediaPlayer(tTVideoEngineImpl.mIsSubtitleUsingMDL ? SubDesInfoModel.generateMDLProxySubDesInfo(tTVideoEngineImpl.mVideoID, new SubDesInfoModel(subResult.jsonObject), tTVideoEngineImpl.mMDLCacheKeyGenerator) : subResult.jsonString);
                    return;
                }
                return;
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "sub fetch info failed:" + error);
            }
            if (error == null || tTVideoEngineImpl.mLogger == null) {
                return;
            }
            tTVideoEngineImpl.mLogger.setSubtitleError(error.toString());
        }

        @Override // com.ss.ttvideoengine.fetcher.SubInfoFetcher.FetcherListener
        public void onLog(String str) {
            TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(this.mVideoEngineRef.get()), "sub fetcher cancelled");
        }
    }

    public static class MyTextureLogListenerExt implements TextureRenderLog.OnLogListenerExt {
        private MyTextureLogListenerExt() {
        }

        @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
        public void d(String str, String str2) {
            TTVideoEngineLog.d(str, str2);
        }

        @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
        public void e(String str, String str2) {
            TTVideoEngineLog.e(str, str2);
        }

        @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
        public void i(String str, String str2) {
            TTVideoEngineLog.i(str, str2);
        }

        @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
        public void k(String str, String str2) {
            TTVideoEngineLog.k(str, str2);
        }

        @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
        public void t(String str, String str2) {
            TTVideoEngineLog.t(str, str2);
        }

        @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
        public void w(String str, String str2) {
            TTVideoEngineLog.w(str, str2);
        }

        public /* synthetic */ MyTextureLogListenerExt(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public static class RecursionDeleteFileRunnable implements Runnable {
        private File mNeedDeleteFile;

        public RecursionDeleteFileRunnable(File file) {
            this.mNeedDeleteFile = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            TTHelper.recursionDeleteFile(this.mNeedDeleteFile);
        }
    }

    public static class SmartUrlInfoCallback implements SmartUrlFetcher.Callback {
        private WeakReference<TTVideoEngineImpl> mEngineRef;
        private MyFetcherListener mListener;

        public SmartUrlInfoCallback(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mEngineRef = new WeakReference<>(tTVideoEngineImpl);
            this.mListener = new MyFetcherListener(tTVideoEngineImpl);
        }

        @Override // com.ss.ttvideoengine.source.strategy.SmartUrlFetcher.Callback
        public void onComplete(@NonNull SmartUrlFetcher.RequestParams requestParams, int i, @NonNull SmartUrlFetcher.Result result) throws NumberFormatException {
            TTVideoEngineImpl tTVideoEngineImpl = this.mEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return;
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "fetchSmartUrlInfo success " + result);
            }
            tTVideoEngineImpl.mLogger.setIsVideoModelCache(i != 1 ? 0 : 1);
            if (result.isEncodeStream()) {
                this.mListener.onCompletion((VideoModel) result.videoModel, null);
            } else if (tTVideoEngineImpl.mCodecStrategyAdapter != null) {
                tTVideoEngineImpl.mCodecStrategyAdapter.fallbackToDirectUrl();
            }
        }

        @Override // com.ss.ttvideoengine.source.strategy.SmartUrlFetcher.Callback
        public void onError(@NonNull SmartUrlFetcher.RequestParams requestParams, @NonNull Error error) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return;
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), String.format("fetchSmartUrlInfo failed:%s", error.toString()));
            }
            if (error.parameters.containsKey("log_id")) {
                tTVideoEngineImpl.mLogger.setStringOption(15, (String) error.parameters.get("log_id"));
            }
            tTVideoEngineImpl._logFetchedFailed(error);
            tTVideoEngineImpl.mCodecStrategyAdapter.fallbackToDirectUrl();
        }
    }

    public class TTVideoEngineLooperThread2 {
        public static final int INJECT_MSG_THREAD_NOTALLOW_DESTROY = 0;
        private static final String PARAM_COND = "msgCond";
        private static final String PARAM_OBJ = "paramObj";
        private static final String PARAM_OBJ1 = "paramObj1";
        private static final String PARAM_OBJ2 = "paramObj2";
        private static final String TAG = "TTVideoEngineLooperThread";
        static final long TIMEOUT_MSG_DEFAULT = 500;
        static final long TIMEOUT_MSG_NO_LIMIT = -1;
        private boolean isLastHandlerThreadNull;
        private List<Condition> mCondList;
        private TTVideoEngineImpl mEngine;
        private Lock mEngineMsgLock;
        Parcel mEngineMsgRetValue;
        private Lock mMainMsgLock;
        Parcel mMainMsgRetValue;
        private HandlerThread mMessageThread;
        private Handler mEngineMsgHandler = null;
        private Handler mMainLooperHandler = null;
        private boolean mIsHandlingMainMsg = false;
        boolean mInjectedMsgThread = false;
        boolean mInjectedMsgNotAllowDestroy = false;
        private String lastHandlerThreadStr = "";
        private String lastCallbackLooperStr = "";

        public class MyMainLooperHandler extends Handler {
            private WeakReference<TTVideoEngineImpl> mEngineRef;

            public MyMainLooperHandler(TTVideoEngineImpl tTVideoEngineImpl, @NonNull Looper looper) {
                super(looper);
                this.mEngineRef = null;
                this.mEngineRef = new WeakReference<>(tTVideoEngineImpl);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Map map;
                Condition condition;
                Object obj;
                TTVideoEngineImpl tTVideoEngineImpl = this.mEngineRef.get();
                if (tTVideoEngineImpl == null) {
                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "engine is null, return.");
                    return;
                }
                Object obj2 = message.obj;
                String str = null;
                if (obj2 != null) {
                    map = (Map) obj2;
                    condition = map.containsKey(TTVideoEngineLooperThread2.PARAM_COND) ? (Condition) map.get(TTVideoEngineLooperThread2.PARAM_COND) : null;
                    obj = map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ) ? map.get(TTVideoEngineLooperThread2.PARAM_OBJ) : null;
                } else {
                    map = null;
                    condition = null;
                    obj = null;
                }
                int i = message.what;
                if (i != 600) {
                    switch (i) {
                        case 400:
                            tTVideoEngineImpl.mListenerCompact.onPlaybackStateChanged(tTVideoEngineImpl.mEngineWrapper, message.arg1);
                            break;
                        case 401:
                            int i2 = message.arg1;
                            if (message.arg2 == 1 || i2 != 3) {
                                tTVideoEngineImpl.mListenerCompact.onLoadStateChanged(tTVideoEngineImpl.mEngineWrapper, i2);
                                break;
                            }
                            break;
                        case 402:
                            tTVideoEngineImpl.mListenerCompact.onVideoSizeChanged(tTVideoEngineImpl.mEngineWrapper, message.arg1, message.arg2);
                            break;
                        case 403:
                            tTVideoEngineImpl.mListenerCompact.onBufferingUpdate(tTVideoEngineImpl.mEngineWrapper, message.arg1);
                            break;
                        case 404:
                            tTVideoEngineImpl.mListenerCompact.onPrepare(tTVideoEngineImpl.mEngineWrapper);
                            break;
                        case 405:
                            tTVideoEngineImpl.mListenerCompact.onPrepared(tTVideoEngineImpl.mEngineWrapper);
                            break;
                        case 406:
                            if (obj instanceof String) {
                                String str2 = (String) obj;
                                if (!str2.equals(tTVideoEngineImpl.mTraceId)) {
                                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(5)) {
                                        TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "MSG_NOTIFY_RENDER_START engine:" + tTVideoEngineImpl + ", traceId not same, should be:" + str2 + ", now:" + tTVideoEngineImpl.mTraceId);
                                        break;
                                    }
                                } else {
                                    tTVideoEngineImpl.mListenerCompact.onRenderStart(tTVideoEngineImpl.mEngineWrapper);
                                    break;
                                }
                            }
                            break;
                        case 407:
                            tTVideoEngineImpl.mListenerCompact.onStreamChanged(tTVideoEngineImpl.mEngineWrapper, message.arg1);
                            break;
                        case 408:
                            tTVideoEngineImpl.mListenerCompact.onCompletion(tTVideoEngineImpl.mEngineWrapper);
                            break;
                        case 409:
                            Error error = (Error) obj;
                            if (TTVideoEngineImpl.this.mVideoEngineConfigResolutionListener != null && TTVideoEngineImpl.this.mResolutionSwitching) {
                                TTVideoEngineImpl.this.mVideoEngineConfigResolutionListener.onError(error);
                                TTVideoEngineImpl.this.mVideoEngineConfigResolutionListener = null;
                            }
                            tTVideoEngineImpl.mListenerCompact.onError(error);
                            break;
                        case 410:
                            tTVideoEngineImpl.mListenerCompact.onVideoStatusException(message.arg1);
                            break;
                        case 411:
                            VideoModel videoModel = (VideoModel) obj;
                            ListenerCompact listenerCompact = tTVideoEngineImpl.mListenerCompact;
                            if (listenerCompact != null) {
                                boolean zOnFetchedVideoInfo = listenerCompact.onFetchedVideoInfo(videoModel);
                                TTVideoEngineLooperThread2.this.mMainMsgRetValue.setDataPosition(0);
                                TTVideoEngineLooperThread2.this.mMainMsgRetValue.writeInt(zOnFetchedVideoInfo ? 1 : 0);
                                break;
                            }
                            break;
                        case 412:
                            tTVideoEngineImpl.mListenerCompact.onVideoEngineInfos((VideoEngineInfos) obj);
                            break;
                        case 413:
                            Error error2 = (Error) obj;
                            if (map != null && map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1)) {
                                str = (String) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1);
                            }
                            tTVideoEngineImpl.mListenerCompact.onVideoURLRouteFailed(error2, str);
                            break;
                        case 414:
                            boolean z = message.arg1 == 1;
                            SeekCompletionListener seekCompletionListener = tTVideoEngineImpl.mSeekCompletionListener;
                            if (seekCompletionListener != null) {
                                seekCompletionListener.onCompletion(z);
                                tTVideoEngineImpl.mSeekCompletionListener = null;
                                break;
                            }
                            break;
                        case 415:
                            if (obj instanceof Map) {
                                Map map2 = (Map) obj;
                                int iIntValue = ((Integer) map2.get("bufferStartAction")).intValue();
                                String str3 = (String) map2.get("traceid");
                                if (str3 == tTVideoEngineImpl.mTraceId) {
                                    tTVideoEngineImpl.mListenerCompact.onBufferStart(message.arg1, message.arg2, iIntValue);
                                    break;
                                } else if (TTVideoEngineLog.isPredicateLoglevelTurnOn(5)) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "MSG_NOTIFY_BUFFER_START engine:" + tTVideoEngineImpl + ", traceId not same, should be:" + str3 + ", now:" + tTVideoEngineImpl.mTraceId);
                                    break;
                                }
                            }
                            break;
                        case 416:
                            tTVideoEngineImpl.mListenerCompact.onBufferEnd(message.arg1);
                            break;
                        case 417:
                            tTVideoEngineImpl.mListenerCompact.onVideoStreamBitrateChanged((Resolution) obj, message.arg1);
                            break;
                        case 418:
                            tTVideoEngineImpl.mListenerCompact.onSARChanged(message.arg1, message.arg2);
                            break;
                        case 419:
                            tTVideoEngineImpl.mListenerCompact.onReadyForDisplay(tTVideoEngineImpl.mEngineWrapper);
                            break;
                        case 420:
                            tTVideoEngineImpl.mListenerCompact.onAVBadInterlaced((Map) obj);
                            break;
                        case 421:
                            Map map3 = (Map) obj;
                            tTVideoEngineImpl.mListenerCompact.onFrameAboutToBeRendered(tTVideoEngineImpl.mEngineWrapper, ((Integer) map3.get("type")).intValue(), ((Long) map3.get("pts")).longValue(), ((Long) map3.get("wallClockTime")).longValue(), (HashMap) map3.get("frameData"));
                            break;
                        case 422:
                            if (obj instanceof String) {
                                String str4 = (String) obj;
                                if (!str4.equals(tTVideoEngineImpl.mTraceId)) {
                                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(5)) {
                                        TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "MSG_NOTIFY_VIDEO_SECOND_FRAME engine:" + tTVideoEngineImpl + ", traceId not same, should be:" + str4 + ", now:" + tTVideoEngineImpl.mTraceId);
                                        break;
                                    }
                                } else {
                                    tTVideoEngineImpl.mListenerCompact.onVideoSecondFrame(tTVideoEngineImpl.mEngineWrapper);
                                    break;
                                }
                            }
                            break;
                        case 423:
                            tTVideoEngineImpl.mLogger.showedFirstAVSyncVideoFrame(((Long) obj).longValue());
                            tTVideoEngineImpl.mListenerCompact.onFirstAVSyncFrame(TTVideoEngineImpl.this.mEngineWrapper);
                            break;
                        case 424:
                            tTVideoEngineImpl.mListenerCompact.onRefreshSurface(TTVideoEngineImpl.this.mEngineWrapper);
                            break;
                        case 425:
                            ListenerCompact listenerCompact2 = tTVideoEngineImpl.mListenerCompact;
                            if (listenerCompact2 != null) {
                                listenerCompact2.onCurrentPlaybackTimeUpdate(TTVideoEngineImpl.this.mEngineWrapper, message.arg1);
                                break;
                            }
                            break;
                        default:
                            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(5)) {
                                TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "unknown message: " + message.what);
                                break;
                            }
                            break;
                    }
                } else {
                    tTVideoEngineImpl.mListenerCompact.onABRPredictBitrate(message.arg1, message.arg2);
                }
                TTVideoEngineLooperThread2 tTVideoEngineLooperThread2 = TTVideoEngineLooperThread2.this;
                tTVideoEngineLooperThread2.notifyMsgComplete(tTVideoEngineLooperThread2.mMainMsgLock, condition);
            }
        }

        public class RunnableMsgHandler implements Runnable {
            Message msg;
            WeakReference<Handler> msgHandler;

            public RunnableMsgHandler(Handler handler, Message message) {
                this.msgHandler = new WeakReference<>(handler);
                this.msg = message;
            }

            @Override // java.lang.Runnable
            public void run() {
                Handler handler;
                WeakReference<Handler> weakReference = this.msgHandler;
                if (weakReference == null || (handler = weakReference.get()) == null) {
                    return;
                }
                handler.handleMessage(this.msg);
            }
        }

        public TTVideoEngineLooperThread2(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mEngine = tTVideoEngineImpl;
        }

        public boolean checkEngineLooperThread(boolean z) {
            if (this.mIsHandlingMainMsg && z) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(TTVideoEngineImpl.this.logcatTag(), "mIsHandlingMainMsg return false, thread:" + Looper.myLooper().getThread());
                }
                return false;
            }
            Lock lock = this.mEngineMsgLock;
            if (lock != null) {
                lock.lock();
                if (this.mEngineMsgHandler != null && Looper.myLooper() != this.mEngineMsgHandler.getLooper()) {
                    this.mEngineMsgLock.unlock();
                    return true;
                }
                this.mEngineMsgLock.unlock();
            }
            return false;
        }

        public boolean checkSendMainLooper() {
            if (this.mEngineMsgHandler == null) {
                return false;
            }
            Handler handler = this.mMainLooperHandler;
            if (handler != null && handler.getLooper() != null && this.mMainLooperHandler.getLooper().getThread() != null && !this.mMainLooperHandler.getLooper().getThread().isAlive()) {
                TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "main looper thread is not alive, return false");
                return false;
            }
            Looper looperMyLooper = Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper();
            Handler handler2 = this.mMainLooperHandler;
            if (handler2 != null && handler2.getLooper() != looperMyLooper) {
                return true;
            }
            if (this.mMainLooperHandler != null && TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "mainHandler looper:" + this.mMainLooperHandler.getLooper());
            }
            return false;
        }

        public void closeEngineLooperThread() {
            Lock lock = this.mEngineMsgLock;
            if (lock != null) {
                lock.lock();
                List<Condition> list = this.mCondList;
                if (list != null && !list.isEmpty()) {
                    for (int i = 0; i < this.mCondList.size(); i++) {
                        this.mCondList.get(i).signalAll();
                    }
                    this.mCondList.clear();
                }
                Handler handler = this.mEngineMsgHandler;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                    Looper looper = this.mEngineMsgHandler.getLooper();
                    if (!this.mInjectedMsgThread || !this.mInjectedMsgNotAllowDestroy) {
                        looper.quit();
                    }
                    this.mEngineMsgHandler = null;
                }
                this.mEngineMsgLock.unlock();
            }
        }

        public boolean isStarted() {
            return this.mEngineMsgHandler != null;
        }

        public void notifyMsgComplete(Lock lock, Condition condition) {
            if (condition != null) {
                lock.lock();
                condition.signal();
                lock.unlock();
            }
        }

        public void postEngineMessage(int i) {
            postEngineMessage(i, 0, 0, null);
        }

        public void postEngineMessageDelay(int i, int i2) {
            postEngineMessageDelay(i, 0, 0, null, null, i2);
        }

        public void postMainLooperMessage(int i, int i2, int i3, Object obj) {
            postMainLooperMessage(i, i2, i3, obj, null);
        }

        public void runOnLooperThread(Runnable runnable) {
            Handler handler;
            if (!checkEngineLooperThread(false)) {
                runnable.run();
            } else {
                if (this.mEngine.mState == 5 || (handler = this.mEngineMsgHandler) == null) {
                    return;
                }
                handler.post(runnable);
            }
        }

        public boolean sendEngineMessage(int i, long j) {
            return sendEngineMessage(i, j, 0, 0, null);
        }

        public void sendMainLooperMessage(int i, int i2, int i3, Object obj) {
            if (this.mMainLooperHandler != null) {
                HashMap map = new HashMap();
                Condition conditionNewCondition = this.mMainMsgLock.newCondition();
                Message messageObtainMessage = this.mMainLooperHandler.obtainMessage(i, i2, i3);
                map.put(PARAM_OBJ, obj);
                map.put(PARAM_COND, conditionNewCondition);
                try {
                    try {
                        this.mMainMsgLock.lock();
                        this.mIsHandlingMainMsg = true;
                        messageObtainMessage.obj = map;
                        messageObtainMessage.sendToTarget();
                        conditionNewCondition.await();
                        this.mIsHandlingMainMsg = false;
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } finally {
                    this.mMainMsgLock.unlock();
                }
            }
        }

        public void setIntValue(int i, int i2) {
            if (i != 0) {
                return;
            }
            this.mInjectedMsgNotAllowDestroy = i2 != 0;
        }

        public void start(HandlerThread handlerThread, Looper looper) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(TTVideoEngineImpl.this.logcatTag(), "start, handlerThread:" + handlerThread);
            }
            this.lastHandlerThreadStr = handlerThread + "";
            this.lastCallbackLooperStr = looper + "";
            this.mEngineMsgLock = new ReentrantLock();
            this.mCondList = new ArrayList();
            this.mEngineMsgRetValue = Parcel.obtain();
            if (handlerThread != null) {
                this.mMessageThread = handlerThread;
                this.mInjectedMsgThread = true;
                this.isLastHandlerThreadNull = false;
            } else {
                this.mMessageThread = new HandlerThread("engineMsgLooper");
                this.isLastHandlerThreadNull = true;
            }
            if (this.mMessageThread.getLooper() == null) {
                this.mMessageThread.start();
            }
            this.mEngineMsgHandler = new MessageHandler(this.mEngine, this.mMessageThread.getLooper());
            this.mMainMsgLock = new ReentrantLock();
            this.mMainMsgRetValue = Parcel.obtain();
            if (looper == null) {
                looper = Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper();
            }
            this.mMainLooperHandler = new MyMainLooperHandler(this.mEngine, looper);
            TTVideoEngineLog.i(TTVideoEngineImpl.this.logcatTag(), "enable engine looper thread");
        }

        public void postEngineMessage(int i, int i2) {
            postEngineMessage(i, i2, 0, null);
        }

        public void postEngineMessageDelay(int i, int i2, int i3, Object obj, Object obj2, int i4) {
            Handler handler;
            if (this.mEngine.mState == 5 || (handler = this.mEngineMsgHandler) == null) {
                return;
            }
            HashMap map = new HashMap();
            map.put(PARAM_OBJ, obj);
            if (obj2 != null) {
                map.put(PARAM_OBJ1, obj2);
            }
            Message messageObtainMessage = handler.obtainMessage(i, i2, i3);
            messageObtainMessage.obj = map;
            handler.postDelayed(new RunnableMsgHandler(handler, messageObtainMessage), i4);
        }

        public void postMainLooperMessage(int i, int i2, int i3, Object obj, Object obj2) {
            if (this.mMainLooperHandler != null) {
                HashMap map = new HashMap();
                map.put(PARAM_OBJ, obj);
                if (obj2 != null) {
                    map.put(PARAM_OBJ1, obj2);
                }
                Message messageObtainMessage = this.mMainLooperHandler.obtainMessage(i, i2, i3);
                messageObtainMessage.obj = map;
                messageObtainMessage.sendToTarget();
            }
        }

        public boolean sendEngineMessage(int i, long j, int i2) {
            return sendEngineMessage(i, j, i2, 0, null);
        }

        public class MessageHandler extends Handler {
            private WeakReference<TTVideoEngineImpl> mEngineRef;

            public MessageHandler(TTVideoEngineImpl tTVideoEngineImpl) {
                this.mEngineRef = null;
                this.mEngineRef = new WeakReference<>(tTVideoEngineImpl);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) throws NumberFormatException {
                Map map;
                Object obj;
                Condition condition;
                String str;
                TTVideoEngineImpl tTVideoEngineImpl = this.mEngineRef.get();
                if (tTVideoEngineImpl == null) {
                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "engine is null, return.");
                    return;
                }
                Object obj2 = message.obj;
                str = null;
                String str2 = null;
                str = null;
                String str3 = null;
                String str4 = null;
                map = null;
                Map<Integer, String> map2 = null;
                if (obj2 != null) {
                    map = (Map) obj2;
                    Condition condition2 = map.containsKey(TTVideoEngineLooperThread2.PARAM_COND) ? (Condition) map.get(TTVideoEngineLooperThread2.PARAM_COND) : null;
                    obj = map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ) ? map.get(TTVideoEngineLooperThread2.PARAM_OBJ) : null;
                    condition = condition2;
                } else {
                    map = null;
                    obj = null;
                    condition = null;
                }
                int i = message.what;
                if (i == 111) {
                    TTVideoEngineImpl.this._doSetTraitObject(message.arg1, (TraitObject) obj);
                } else if (i == 601) {
                    tTVideoEngineImpl._startMasterM3u8ABRModule((TTVideoEngineMasterPlaylist) obj);
                } else if (i != 300) {
                    if (i != 301) {
                        switch (i) {
                            case 1:
                                tTVideoEngineImpl._doPlay();
                                break;
                            case 2:
                                tTVideoEngineImpl._doPause();
                                break;
                            case 3:
                                tTVideoEngineImpl._doStop();
                                break;
                            case 4:
                                tTVideoEngineImpl._doRelease();
                                break;
                            case 5:
                                tTVideoEngineImpl._doReleaseAsync();
                                break;
                            case 6:
                                tTVideoEngineImpl._doSetLooping(message.arg1 == 1);
                                break;
                            case 7:
                                tTVideoEngineImpl._seekTo(message.arg1, false);
                                break;
                            case 8:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_configResolution invalid param");
                                    break;
                                } else {
                                    Resolution resolution = (Resolution) obj;
                                    if (map != null && map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1)) {
                                        map2 = (Map) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1);
                                    }
                                    tTVideoEngineImpl._switchToResolution(resolution, map2);
                                    break;
                                }
                            case 9:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_setPlayerVolume invalid param");
                                    break;
                                } else {
                                    float fFloatValue = ((Float) obj).floatValue();
                                    if (map != null && map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1)) {
                                        tTVideoEngineImpl.setPlayerVolume(fFloatValue, ((Float) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1)).floatValue());
                                        break;
                                    } else {
                                        tTVideoEngineImpl.setPlayerVolume(fFloatValue, fFloatValue);
                                        break;
                                    }
                                }
                                break;
                            case 10:
                                tTVideoEngineImpl._setPlayerMute(message.arg1 == 1);
                                break;
                            case 11:
                                tTVideoEngineImpl._pauseByInterruption();
                                break;
                            case 12:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetDataSource invalid param");
                                    break;
                                } else {
                                    tTVideoEngineImpl._doSetDataSource((FileDescriptor) obj);
                                    break;
                                }
                            case 13:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetDataSource invalid param");
                                    break;
                                } else {
                                    tTVideoEngineImpl._doSetDataSource((IMediaDataSource) obj);
                                    break;
                                }
                            case 14:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetVideoID invalid param");
                                    break;
                                } else {
                                    tTVideoEngineImpl._doSetVideoID((String) obj);
                                    break;
                                }
                            case 15:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetVideoID invalid param");
                                    break;
                                } else {
                                    tTVideoEngineImpl._doSetPreloaderItem((TTAVPreloaderItem) obj);
                                    break;
                                }
                            case 16:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetVideoModel invalid param");
                                    break;
                                } else {
                                    tTVideoEngineImpl._doSetVideoModel((IVideoModel) obj);
                                    break;
                                }
                            case 17:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetPlayItem invalid param");
                                    break;
                                } else {
                                    tTVideoEngineImpl._doSetPlayItem((TTVideoEnginePlayItem) obj);
                                    break;
                                }
                            case 18:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetLocalURL invalid param");
                                    break;
                                } else {
                                    tTVideoEngineImpl._doSetLocalURL((String) obj);
                                    break;
                                }
                            case 19:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetDirectURL invalid param");
                                    break;
                                } else {
                                    String str5 = (String) obj;
                                    if (map != null && map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1)) {
                                        tTVideoEngineImpl._doSetDirectURL(str5, (String) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1));
                                        break;
                                    } else {
                                        tTVideoEngineImpl._doSetDirectURL(str5, new String[]{str5});
                                        break;
                                    }
                                }
                                break;
                            case 20:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "setDirectUrlUseDataLoader invalid param");
                                    break;
                                } else {
                                    String[] strArr = (String[]) obj;
                                    if (map != null) {
                                        String str6 = map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1) ? (String) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1) : null;
                                        str4 = map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ2) ? (String) map.get(TTVideoEngineLooperThread2.PARAM_OBJ2) : null;
                                        str = str6;
                                    } else {
                                        str = null;
                                    }
                                    tTVideoEngineImpl._doSetDirectUrlUseDataLoader(strArr, str, str4, 0L, null);
                                    break;
                                }
                            case 21:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "setDirectUrlUseDataLoader invalid param");
                                    break;
                                } else {
                                    String str7 = (String) obj;
                                    if (map != null && map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1)) {
                                        str3 = (String) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1);
                                    }
                                    tTVideoEngineImpl.setDirectUrlUseDataLoaderByFilePath(new String[]{str7}, str3);
                                    break;
                                }
                                break;
                            case 22:
                                tTVideoEngineImpl._doPrepare();
                                break;
                            case 23:
                                tTVideoEngineImpl._doStart();
                                break;
                            case 24:
                                tTVideoEngineImpl._doHeartBeatThings();
                                break;
                            default:
                                switch (i) {
                                    case 26:
                                        if (obj == null) {
                                            TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "setStrategySource invalid param");
                                            break;
                                        } else {
                                            TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "looper setStrategySource");
                                            tTVideoEngineImpl.doSetStrategySource((StrategySource) obj);
                                            break;
                                        }
                                    case 27:
                                        TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "looper forceDraw");
                                        tTVideoEngineImpl.doForceDraw();
                                        break;
                                    case 28:
                                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                                            TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "looper setRotation " + message.arg1);
                                        }
                                        tTVideoEngineImpl.doSetRotation(message.arg1);
                                        break;
                                    case 29:
                                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                                            TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "looper setMirrorHorizontal " + message.arg1);
                                        }
                                        tTVideoEngineImpl.doSetMirrorHorizontal(message.arg1 > 0);
                                        break;
                                    case 30:
                                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                                            TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "looper setMirrorVertical " + message.arg1);
                                        }
                                        tTVideoEngineImpl.doSetMirrorVertical(message.arg1 > 0);
                                        break;
                                    case 31:
                                        if (obj == null) {
                                            TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "doSetPlayAuthToken invalid param");
                                            break;
                                        } else {
                                            TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "looper setPlayAuthToken");
                                            tTVideoEngineImpl.doSetPlayAuthToken((String) obj);
                                            break;
                                        }
                                    case 32:
                                        if (obj == null) {
                                            TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "setDirectUrlUseDataLoader invalid param");
                                            break;
                                        } else {
                                            DirectUrlItem directUrlItem = (DirectUrlItem) obj;
                                            tTVideoEngineImpl._doSetDirectUrlUseDataLoader(directUrlItem.allUrls(), directUrlItem.fileKey(), directUrlItem.vid(), directUrlItem.cdnExpiredTime(), directUrlItem.urlExpireTimes());
                                            break;
                                        }
                                    default:
                                        switch (i) {
                                            case 34:
                                                tTVideoEngineImpl._createPlayerAsync();
                                                break;
                                            case 35:
                                                tTVideoEngineImpl._doClearTextureRef();
                                                break;
                                            case 36:
                                                if (obj == null) {
                                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "dosetDrmLincenseAuthToken invalid param");
                                                    break;
                                                } else {
                                                    TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "looper setDrmLincenseAuthToken");
                                                    tTVideoEngineImpl.doSetDrmLicenseAuthToken((String) obj);
                                                    break;
                                                }
                                            default:
                                                switch (i) {
                                                    case 50:
                                                        tTVideoEngineImpl._doSetAsyncInit(message.arg1 == 1, message.arg2);
                                                        break;
                                                    case 51:
                                                        if (obj == null) {
                                                            TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_setUnSupportSampleRates invalid param");
                                                            break;
                                                        } else {
                                                            tTVideoEngineImpl._setUnSupportSampleRates((int[]) obj);
                                                            break;
                                                        }
                                                    case 52:
                                                        tTVideoEngineImpl._doSetTestSpeedEnable(message.arg1);
                                                        break;
                                                    case 53:
                                                        if (obj == null) {
                                                            TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetPlaybackParams invalid param");
                                                            break;
                                                        } else {
                                                            tTVideoEngineImpl._doSetPlaybackParams((PlaybackParams) obj);
                                                            break;
                                                        }
                                                    case 54:
                                                        tTVideoEngineImpl._doSetSurface((Surface) obj);
                                                        break;
                                                    case 55:
                                                        tTVideoEngineImpl._doSetSurfaceHolder((SurfaceHolder) obj, message.arg1 == 1);
                                                        break;
                                                    case 56:
                                                        tTVideoEngineImpl._doSetPlayerSurface((Surface) obj, message.arg1);
                                                        break;
                                                    case 57:
                                                        String str8 = (String) obj;
                                                        if (map != null && map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1)) {
                                                            str2 = (String) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1);
                                                        }
                                                        tTVideoEngineImpl._doSetCustomHeader(str8, str2);
                                                        break;
                                                    default:
                                                        switch (i) {
                                                            case 101:
                                                                tTVideoEngineImpl._doSetIntOption(message.arg1, message.arg2);
                                                                break;
                                                            case 102:
                                                                if (obj == null) {
                                                                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(5)) {
                                                                        TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetLongOption invalid param for key:" + message.arg1);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    tTVideoEngineImpl._doSetLongOption(message.arg1, ((Long) obj).longValue());
                                                                    break;
                                                                }
                                                                break;
                                                            case 103:
                                                                int i_doGetIntOption = tTVideoEngineImpl._doGetIntOption(message.arg1);
                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(i_doGetIntOption);
                                                                break;
                                                            case 104:
                                                                long j_doGetLongOption = tTVideoEngineImpl._doGetLongOption(message.arg1);
                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeLong(j_doGetLongOption);
                                                                break;
                                                            default:
                                                                switch (i) {
                                                                    case 106:
                                                                        float f_doGetFloatOption = tTVideoEngineImpl._doGetFloatOption(message.arg1);
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeFloat(f_doGetFloatOption);
                                                                        break;
                                                                    case 107:
                                                                        String str_doGetStringOption = tTVideoEngineImpl._doGetStringOption(message.arg1);
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeString(str_doGetStringOption);
                                                                        break;
                                                                    case 108:
                                                                        if (obj == null) {
                                                                            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(5)) {
                                                                                TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetStrungOption invalid param for key:" + message.arg1);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            tTVideoEngineImpl._doSetStringOption(message.arg1, (String) obj);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 109:
                                                                        if (obj == null) {
                                                                            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(5)) {
                                                                                TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetObjectOption invalid param for key:" + message.arg1);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            tTVideoEngineImpl._doSetObjectOption(message.arg1, obj);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        switch (i) {
                                                                            case 150:
                                                                                boolean z_doIsSystemPlayer = tTVideoEngineImpl._doIsSystemPlayer();
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(z_doIsSystemPlayer ? 1 : 0);
                                                                                break;
                                                                            case 151:
                                                                                int i_doGetCurrentPlaybackTime = tTVideoEngineImpl._doGetCurrentPlaybackTime();
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(i_doGetCurrentPlaybackTime);
                                                                                break;
                                                                            case 152:
                                                                                int videoWidth = tTVideoEngineImpl.getVideoWidth();
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(videoWidth);
                                                                                break;
                                                                            case 153:
                                                                                int videoHeight = tTVideoEngineImpl.getVideoHeight();
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(videoHeight);
                                                                                break;
                                                                            case 154:
                                                                                JSONObject jSONObject_doGetPlayErrorInfo = tTVideoEngineImpl._doGetPlayErrorInfo();
                                                                                String string = jSONObject_doGetPlayErrorInfo != null ? jSONObject_doGetPlayErrorInfo.toString() : null;
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeValue(string);
                                                                                break;
                                                                            case 155:
                                                                                boolean z_doIsMute = tTVideoEngineImpl._doIsMute();
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(z_doIsMute ? 1 : 0);
                                                                                break;
                                                                            case 156:
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(tTVideoEngineImpl._doSupporth265Playback() ? 1 : 0);
                                                                                break;
                                                                            case 157:
                                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(tTVideoEngineImpl._doSupporth266Playback() ? 1 : 0);
                                                                                break;
                                                                            default:
                                                                                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(5)) {
                                                                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "unknown message: " + message.what);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                    } else if (obj != null) {
                        tTVideoEngineImpl._doParseIPAddress((IVideoModel) obj, map.get(TTVideoEngineLooperThread2.PARAM_OBJ1) != null ? (Error) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1) : null);
                    } else {
                        TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doParseDNSComplete no model");
                    }
                } else if (obj != null) {
                    tTVideoEngineImpl._doParseDNSComplete((String) obj);
                } else {
                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doParseDNSComplete invalid param");
                }
                TTVideoEngineLooperThread2 tTVideoEngineLooperThread2 = TTVideoEngineLooperThread2.this;
                tTVideoEngineLooperThread2.notifyMsgComplete(tTVideoEngineLooperThread2.mEngineMsgLock, condition);
            }

            public MessageHandler(TTVideoEngineImpl tTVideoEngineImpl, Looper looper) {
                super(looper);
                this.mEngineRef = null;
                this.mEngineRef = new WeakReference<>(tTVideoEngineImpl);
            }
        }

        public void postEngineMessage(int i, int i2, int i3) {
            postEngineMessage(i, i2, i3, null);
        }

        public boolean sendEngineMessage(int i, long j, int i2, int i3) {
            return sendEngineMessage(i, j, i2, i3, null);
        }

        public void postEngineMessage(int i, int i2, int i3, Object obj) {
            postEngineMessage(i, i2, i3, obj, null);
        }

        public boolean sendEngineMessage(int i, long j, int i2, int i3, Object obj) {
            return sendEngineMessage(i, j, i2, i3, obj, null);
        }

        public void postEngineMessage(int i, int i2, int i3, Object obj, Object obj2) {
            postEngineMessage(i, i2, i3, obj, obj2, null);
        }

        public boolean sendEngineMessage(int i, long j, int i2, int i3, Object obj, Object obj2) {
            return sendEngineMessage(i, j, i2, i3, obj, obj2, false);
        }

        public void postEngineMessage(int i, int i2, int i3, Object obj, Object obj2, Object obj3) {
            Handler handler;
            if (this.mEngine.mState == 5 || (handler = this.mEngineMsgHandler) == null) {
                return;
            }
            HashMap map = new HashMap();
            map.put(PARAM_OBJ, obj);
            if (obj2 != null) {
                map.put(PARAM_OBJ1, obj2);
            }
            if (obj3 != null) {
                map.put(PARAM_OBJ2, obj3);
            }
            Message messageObtainMessage = handler.obtainMessage(i, i2, i3);
            messageObtainMessage.obj = map;
            messageObtainMessage.sendToTarget();
        }

        /* JADX WARN: Removed duplicated region for block: B:97:0x00ad A[PHI: r10
  0x00ad: PHI (r10v5 boolean) = (r10v4 boolean), (r10v6 boolean) binds: [B:101:0x00c0, B:95:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean sendEngineMessage(int r6, long r7, int r9, int r10, java.lang.Object r11, java.lang.Object r12, boolean r13) {
            /*
                r5 = this;
                com.ss.ttvideoengine.TTVideoEngineImpl r0 = r5.mEngine
                int r0 = r0.mState
                r1 = 0
                r2 = 5
                if (r0 != r2) goto L9
                return r1
            L9:
                android.os.Handler r0 = r5.mEngineMsgHandler
                if (r0 == 0) goto Ld3
                java.util.concurrent.locks.Lock r3 = r5.mEngineMsgLock
                if (r3 == 0) goto Ld3
                java.util.HashMap r3 = new java.util.HashMap
                r3.<init>()
                java.util.concurrent.locks.Lock r4 = r5.mEngineMsgLock
                java.util.concurrent.locks.Condition r4 = r4.newCondition()
                android.os.Message r9 = r0.obtainMessage(r6, r9, r10)
                java.lang.String r10 = "paramObj"
                r3.put(r10, r11)
                java.lang.String r10 = "msgCond"
                r3.put(r10, r4)
                if (r12 == 0) goto L31
                java.lang.String r10 = "paramObj1"
                r3.put(r10, r12)
            L31:
                r10 = 1
                java.util.concurrent.locks.Lock r11 = r5.mEngineMsgLock     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L58
                r11.lock()     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L58
                com.ss.ttvideoengine.TTVideoEngineImpl r11 = r5.mEngine     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L58
                int r11 = r11.mState     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L58
                if (r11 != r2) goto L48
                java.util.List<java.util.concurrent.locks.Condition> r6 = r5.mCondList
                r6.remove(r4)
                java.util.concurrent.locks.Lock r6 = r5.mEngineMsgLock
                r6.unlock()
                return r1
            L48:
                java.util.List<java.util.concurrent.locks.Condition> r11 = r5.mCondList     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L58
                r11.add(r4)     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L58
                r9.obj = r3     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L58
                if (r13 == 0) goto L5a
                r0.sendMessageAtFrontOfQueue(r9)     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L58
                goto L5d
            L55:
                r6 = move-exception
                goto Lc4
            L58:
                r6 = move-exception
                goto Lb9
            L5a:
                r9.sendToTarget()     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L58
            L5d:
                r11 = 0
                int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                if (r9 <= 0) goto La3
                java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L58
                boolean r9 = r4.await(r7, r9)     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L58
                if (r9 != 0) goto La6
                boolean r11 = r0.hasMessages(r6)     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L9b
                if (r11 == 0) goto La6
                r10 = 2
                boolean r10 = com.ss.ttvideoengine.utils.TTVideoEngineLog.isPredicateLoglevelTurnOn(r10)     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L9b
                if (r10 == 0) goto L9e
                com.ss.ttvideoengine.TTVideoEngineImpl r10 = com.ss.ttvideoengine.TTVideoEngineImpl.this     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L9b
                java.lang.String r10 = r10.logcatTag()     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L9b
                java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L9b
                r11.<init>()     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L9b
                java.lang.String r12 = "handle message "
                r11.append(r12)     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L9b
                r11.append(r6)     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L9b
                java.lang.String r12 = " timeout "
                r11.append(r12)     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L9b
                r11.append(r7)     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L9b
                java.lang.String r7 = r11.toString()     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L9b
                com.ss.ttvideoengine.utils.TTVideoEngineLog.i(r10, r7)     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L9b
                goto L9e
            L9b:
                r6 = move-exception
                r10 = r9
                goto Lb9
            L9e:
                r0.removeMessages(r6)     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L9b
                r10 = r1
                goto La6
            La3:
                r4.await()     // Catch: java.lang.Throwable -> L55 java.lang.InterruptedException -> L58
            La6:
                com.ss.ttvideoengine.TTVideoEngineImpl r6 = r5.mEngine
                int r6 = r6.mState
                if (r6 != r2) goto Lad
                goto Lae
            Lad:
                r1 = r10
            Lae:
                java.util.List<java.util.concurrent.locks.Condition> r6 = r5.mCondList
                r6.remove(r4)
                java.util.concurrent.locks.Lock r6 = r5.mEngineMsgLock
                r6.unlock()
                goto Lc3
            Lb9:
                r6.printStackTrace()     // Catch: java.lang.Throwable -> L55
                com.ss.ttvideoengine.TTVideoEngineImpl r6 = r5.mEngine
                int r6 = r6.mState
                if (r6 != r2) goto Lad
                goto Lae
            Lc3:
                return r1
            Lc4:
                com.ss.ttvideoengine.TTVideoEngineImpl r7 = r5.mEngine
                int r7 = r7.mState
                java.util.List<java.util.concurrent.locks.Condition> r7 = r5.mCondList
                r7.remove(r4)
                java.util.concurrent.locks.Lock r7 = r5.mEngineMsgLock
                r7.unlock()
                throw r6
            Ld3:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.TTVideoEngineLooperThread2.sendEngineMessage(int, long, int, int, java.lang.Object, java.lang.Object, boolean):boolean");
        }
    }

    public TTVideoEngineImpl(Context context, int i, TTVideoEngine tTVideoEngine) {
        Resolution resolution = Resolution.Undefine;
        this.mABR4GMaxResolutionIndex = resolution.getIndex();
        Resolution resolution2 = Resolution.SuperHigh;
        this.mWifiDefaultResolutionIndex = resolution2.getIndex();
        this.mStartupMaxBitRateIndex = resolution2.getIndex();
        this.mABRWithSR = 1;
        this.mABR4GMaxResolutionQuality = null;
        this.mWifiDefaultResolutionQuality = null;
        this.mStartupMaxBitRateQuality = null;
        this.mClassLoaderState = null;
        this.mDowngradeResolutionIndex = resolution.getIndex();
        this.mDowngradeResolutionQuality = null;
        this.mNativeCallAbr = 0;
        this.mABR4GMaxResolutionMode = 0;
        this.mABRSpeedPredictOutType = 0;
        this.mABRStartupBandwidthParameter = 0.9f;
        this.mABRStallPenaltyParameter = 9.0f;
        this.mABRSwitchPenaltyParameter = 2.0f;
        this.mABRBandwidthParameter = 1.0f;
        this.mABRProbeMode = 0;
        this.mABREnableAggressivePortraitLowBit = 0;
        this.mScreenWidth = -1;
        this.mScreenHeight = -1;
        this.mPlayerViewWidth = -1;
        this.mPlayerViewHeight = -1;
        this.mDisablePlayerStayAwake = 0;
        this.mEnableSpeedReport = false;
        this.mNetworkSpeedReportSamplingRate = 0.0f;
        this.mEnableNativeYV12Render = 0;
        this.mForceCloseCodec = 0;
        this.mFilePlayNoBuffering = 0;
        this.mNoBufferUpdate = 0;
        this.mClipHEAACV2FirstPtsPacket = 0;
        this.mEnableVideoTimestampMonotonic = 0;
        this.mFeedPacketUntilEmpty = 0;
        this.mEnableDemuxNonBlockRead = 0;
        this.mEnableThreadPriority = 0;
        this.mThreadPriorityValue = 0;
        this.mEnableVodVideoRenderStall = 0;
        this.mRenderStallThreshold = 0;
        this.mEnableOptInaccurateStart = 0;
        this.mEnableOptSeekClk = 0;
        this.mEnableAudioTrackSmoothClock = 0;
        this.mDisableSpiltVoiceWrite = 0;
        this.mIgnoreDirectlyBuffering = 0;
        this.mDynamicThreadPriorityValue = 0;
        this.mEnableMediaCodecRealtime = 1;
        this.mEnablePreRenderBufferingUpdate = 0;
        this.mPreRenderBufferingUpdatePercentage = 0;
        this.mEnableHEAACV2PtsMSCorrection = 0;
        this.mEnableVC1BlockList = 1;
        this.mEnableHChipAdaptiveWorkAround = 0;
        this.mEnableMChipSkipAdaptiveWorkAround = 0;
        this.mEnableCPPh265CodecOpt = 0;
        this.mQuickGetFileCache = false;
        this.mReportFirstFrameFrameBufferOnly = 0;
        this.mEnbalePreDemux = 0;
        this.mEnableCPPh266CodecOpt = 0;
        this.mEnableAudioMemIntergration = 0;
        this.mEnableBufferingLowerCapacity = 0;
        this.mEnableDowngradeAsyncCodec = 0;
        this.mEnableMediaCodecSyncClose = 0;
        this.mEnableSeekBuffering = 0;
        this.mh266NalsizeCheck = 0;
        this.mHardwareCodecerFlushClose = 0;
        this.mOptAudioRenderTimeReport = 0;
        this.mBT601CloseCodecAsync = 0;
        this.mForbidFallbackNativeRender = 0;
        this.mDecoderRenderContinueRetry = 0;
        this.mDecoderRenderClearSurface = 0;
        this.mDecoderRenderClearTextureRenderRef = 0;
        this.mEnableDecoderRenderVC2RenderLatency = 0;
        this.mDecoderRenderVC2RenderLatencyGeneral = 0;
        this.mDecoderRenderVC2RenderLatencySR = 0;
        this.mTraceId = "";
        this.mEnableLooperThread = false;
        this.mBashDashDefaultMDLKeys = new HashMap<>();
        this.mSubPathInfo = null;
        this.mFileHashs = new ArrayList();
        this.mReadCacheMode = 0;
        this.mBindCore = 0;
        this.mCheckSilenceInterval = -1;
        this.mEnableBarrageMask = 0;
        this.mEnableMaskThread = 0;
        this.mEnableAIBarrageThread = 0;
        this.mEnableAIBarrage = 0;
        this.mLiveStartIndex = -3;
        this.mEnableRefreshByTime = 0;
        this.mEnableSub = 0;
        this.mEnableSubThread = 0;
        this.mOpenSubRetryTimes = -1;
        this.mEnableOptSubSearch = 0;
        this.mEnableRecreateSubIfDetached = 0;
        this.mCurPosition = -1;
        this.mPosUpdateInterval = 0;
        this.mAudioCodecProfile = -1;
        this.mVideoCodecProfile = -1;
        this.mBitrate = -1L;
        this.mContainerFPS = 0.0f;
        this.mThreadSafeRefSwitcher = 0;
        this.mEnableNetLevel = 0;
        this.mNetSpeedInterval = 0;
        this.mCloseRenderStartMsgOnSwitchResolutionDone = false;
        this.mEnableFastStop = 0;
        this.mEnableCodecRecycle = 0;
        this.mTlsLog = 0;
        this.mIntertrustDrmHelper = null;
        this.mFrameCount = 0;
        this.mHeartBeatStarted = false;
        this.mEnableHeartBeat = false;
        this.mGetPositionSkipLooper = false;
        this.mPlayDurationExcludePlayerMethod = false;
        this.mHeartBeatInterval = 300;
        this.mSRNotUseReason = 0;
        this.mSendEngineMsgTimeout = 0L;
        this.mMediacodecStopTimeout = 0;
        this.mQueryWinEnable = -1;
        this.mPreferNearestMaxPosOffset = -1;
        this.mMediaCodecAsyncModeEnable = -1;
        this.mSettingCodecName = -1;
        this.mPrivCodecName = new ArrayList<>();
        this.mAVsyncRefined = -1;
        this.mOnlyPlayAudioForBothStream = -1;
        this.mIgnoreSurfaceCreated = -1;
        this.mNativeRenderRotationAdapt = 0;
        this.mEnableOutletDropLimit = false;
        this.mPreciseCache = 0;
        this.mMediaInfoMap = new ConcurrentHashMap();
        this.mEnableClockResumeResetEof = 0;
        this.mMdlEnableSeekReopen = 0;
        this.mIgnoreAudioRenderEOSDelayMs = 0;
        this.mAutoAddMedia = 1;
        this.mEnableOptimizeMp4Abr = 0;
        this.mEnableMediaCodecFairMutex = 0;
        this.mEnableRangeOptimize = 0;
        this.mThreadName2CharSuffix = 0;
        this.mEnableOptimizePrerender = 0;
        this.mEnableAsyncDownload = 0;
        this.mEnablePreloadGear = 0;
        this.mEnableAsyncProbe = 0;
        this.mEnableOptimizeAsyncDownload = 0;
        this.mMetrcisAbility = 0;
        this.mMetrcisInterVal = 60;
        this.mEnableCacheInfo = 0;
        this.mEnableOptimizeRadioMode = 0;
        this.mEnableOptimizeIO = 0;
        this.mEnableOptimizeDashSeek = 0;
        this.mAnRenderRefreshSurface = 0;
        this.mSurfaceRecord = null;
        this.mFFmpegProtocol = null;
        this.mForceCodec = null;
        this.mSkipStartWhenPrepared = false;
        this.mEnableMp4Check = 0;
        this.mPrecisePausePts = 0L;
        this.mHlsSubDemuxerProbeType = -1;
        this.mEnableTmpLog = 0;
        this.mCodecAndSurfaceReuse = -1;
        this.mMCMaxWidth = -1;
        this.mMCMaxHeight = -1;
        this.mAsyncManageResource = -1;
        this.mAudioUseDirectBuffer = -1;
        this.mCloseCodecPool = -1;
        this.mMaxCodecNumsInPool = -1;
        this.mDummySurfaceForbid = -1;
        this.mCalibrationAudioPts = -1;
        this.mAudioPtsCalibrationType = -1;
        this.mSetSurfaceRetryCount = -1;
        this.mSetSurfaceRetryInterval = -1;
        this.mChangeRecBufferSpeed = -1;
        this.mEnableVideoSecondFrame = -1;
        this.mGiveBackCodecEarly = -1;
        this.mWaitingCodecMs = -1;
        this.mAsyncSetWindow = -1;
        this.mAutoDisconnectedCpu = -1;
        this.mRetryErrCnt = -1;
        this.mForbidBufferingNotFinished = -1;
        this.mUseVdpDisk = -1;
        this.mMdlUseOriginalUrlEncode = -1;
        this.mEnableReportFirstAVSyncFrame = 1;
        this.mQueryAdaptivePlayback = -1;
        this.mFlushWhenSetSurface = -1;
        this.mEnableMediaCodecDeathCheck = -1;
        this.mMediaCodecDeathCheckInterval = -1;
        this.mMediaCodecDeathTimeout = -1;
        this.mCodecPoolSupportDynamicExtend = -1;
        this.mDynamicExtendCodecNums = -1;
        this.mEnableOptimizeHWDec2SWDec = -1;
        this.mCreateAudioTrackEarly = -1;
        this.mEnableMediaCodecPipeline = -1;
        this.mFrameNumsInMediaCodec = -1;
        this.mEnableMCRenderHandleSAR = -1;
        this.mRecBufferThresh = -1;
        this.mRecBufferType = -1;
        this.mUserExitTimeMs = -1;
        this.mAudioGraphRefactor = -1;
        this.mAudioDecoderGraphMerged = -1;
        this.mCodecPoolVersion = -1;
        this.mDiscardCodecStrategy1 = -1;
        this.mDiscardCodecStrategy2 = -1;
        this.mCodecHistoryLength = -1;
        this.mCodecMaxUsedCount = -1;
        this.mEnableFallbackInMaxInstanceErr = -1;
        this.mSetSurfaceDirectly = -1;
        this.mEnableStartPlaySync = -1;
        this.mEnableClearTextureRefAsync = 0;
        this.mEnableSetupMediaCodec = false;
        this.mEnableSCABRStrategy = false;
        this.mFixDashInitUrlLog = false;
        this.mRefreshSurfaceFlag = false;
        this.mRefreshSurfaceDone = false;
        this.mRefreshTextureSurface = false;
        this.effectTypeSet = new CopyOnWriteArraySet();
        this.mEnableReportPreloadTraceId = false;
        this.mErrorThrowOptEnable = false;
        this.mErrorRetryOpt = false;
        this.mMDLGroupId = null;
        this.mInitialUrlBeforeMdlProxy = null;
        this.mBashRetryRestartPlayer = false;
        this.mForceShutDownOldSource = 0;
        this.mFormat = null;
        this.mCustomBitrate = -1;
        this.mEnableExchangeUrlWhenRetry = false;
        this.mMDLCacheKeyGenerator = new SubMDLCacheKeyGenerator();
        this.mAverageKeyBitrates = new SparseIntArray();
        this.mPeakKeyBitrates = new SparseIntArray();
        this.mBufferProcessCallback = null;
        this.mEngineWrapper = tTVideoEngine;
        if (EngineGlobalConfig.getInstance().getLazyLoadVideodec() != 1) {
            TTVideoEngineLog.d(logcatTag(), "JniUtils.loadLibrary in TTVideoEngineImpl new");
            JniUtils.loadLibrary();
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "init, type:" + i + ", this:" + this + ", version:1.10.218.103-standard");
        }
        initEngine(context, i, null);
    }

    /* renamed from: O000oŠO000o͗Š */
    public static /* synthetic */ void m13188O000oO000o(TTVideoEngineImpl tTVideoEngineImpl, int i) {
        TestNetSpeedListener testNetSpeedListener;
        MediaPlayer mediaPlayer = tTVideoEngineImpl.mMediaPlayer;
        if (mediaPlayer != null) {
            long longOption = mediaPlayer.getLongOption(63, 0L);
            if (longOption >= 0 && (testNetSpeedListener = tTVideoEngineImpl.mTestNetSpeedListener) != null) {
                testNetSpeedListener.onSpeedReceive(longOption);
            }
            int i2 = tTVideoEngineImpl.mTestNetSpeed;
            if ((i2 == 1 || (i2 == 0 && longOption < 0)) && i > 0) {
                tTVideoEngineImpl.mTestNetSpeedHandler.postDelayed(tTVideoEngineImpl.mTestNetSpeedRunable, i);
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public static /* synthetic */ int m13189O00ooO00oo(TTVideoEngineImpl tTVideoEngineImpl, VideoSurface videoSurface, Surface surface) {
        ListenerCompact listenerCompact = tTVideoEngineImpl.mListenerCompact;
        if (listenerCompact != null) {
            return listenerCompact.onSetSurface(tTVideoEngineImpl.mEngineWrapper, videoSurface, surface);
        }
        return 0;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static /* synthetic */ void m13190O0O0oO0O0o(TTVideoEngineImpl tTVideoEngineImpl) {
        int i = tTVideoEngineImpl.mState;
        if (i != 0 && i != 4 && i != 5) {
            tTVideoEngineImpl._updateLogger();
            tTVideoEngineImpl.mLogger.addWatchedDuration(tTVideoEngineImpl.mPlayDuration.getPlayedDuration());
            tTVideoEngineImpl.mLogger.saveEvent();
        } else if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
            TTVideoEngineLog.e(tTVideoEngineImpl.logcatTag(), "invalid state: " + tTVideoEngineImpl.mState);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static /* synthetic */ void m13191O0OOoO0OOo(TTVideoEngineImpl tTVideoEngineImpl, Looper looper) {
        tTVideoEngineImpl.setupTextureRender();
        VideoSurface videoSurface = tTVideoEngineImpl.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setLooper(looper);
        }
        TTVideoEngineLog.d(tTVideoEngineImpl.logcatTag(), "[SRLog]setupTextureRender in child thread");
    }

    /* renamed from: O0OooūO0Oooېū */
    public static /* synthetic */ void m13193O0OooO0Ooo(TTVideoEngineImpl tTVideoEngineImpl, boolean z) {
        tTVideoEngineImpl.mTRSrategy.setIsInitForEffect(1, z);
        VideoSurface videoSurfaceInitTextureRender = tTVideoEngineImpl.initTextureRender(true);
        if (videoSurfaceInitTextureRender != null) {
            videoSurfaceInitTextureRender.release();
        }
        tTVideoEngineImpl.mAsyncInitSR = false;
        tTVideoEngineImpl.mAsyncInitEffect = false;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static /* synthetic */ void m13195O0o0OO0o0O(TTVideoEngineImpl tTVideoEngineImpl, int i) {
        tTVideoEngineImpl.mTextureRenderError = i;
        if (tTVideoEngineImpl.getConfigInt(1504, tTVideoEngineImpl.mEnableNotifyRenderException) > 0) {
            Error error = new Error(Error.TextureRender, Error.RenderException, i);
            if (tTVideoEngineImpl.mLooperThread.checkSendMainLooper()) {
                tTVideoEngineImpl.mLooperThread.postMainLooperMessage(409, 0, 0, error);
            } else {
                tTVideoEngineImpl.mListenerCompact.onError(error);
            }
        }
        if (i == 1 || i == 2) {
            tTVideoEngineImpl.mSRStrategy.onSRStatus(2, i == 1 ? Error.InitFail : Error.ExecuteFail);
        }
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static /* synthetic */ void m13196O0o0oO0o0o(TTVideoEngineImpl tTVideoEngineImpl, Looper looper) {
        tTVideoEngineImpl.setupTextureRender();
        VideoSurface videoSurface = tTVideoEngineImpl.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setLooper(looper);
        }
        TTVideoEngineLog.d(tTVideoEngineImpl.logcatTag(), "[SRLog]setupTextureRender in child thread");
    }

    private void _ShutdownOldSource() {
        this.mIsLocal = false;
        this.mIsDirectURL = false;
        this.mIsPreloaderItem = false;
        this.mIsPlayItem = false;
        this.mIsFeedInfo = false;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null && mediaPlayer.getPlayerType() == 0) {
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
        }
        _reset();
        _resetUrlIndexMap();
        this.mTraitObjManager.removeAll();
        this.mMediaDataSource = null;
        mdlFetcherRemove();
        this.mState = 0;
        this.currentVideoInfo = null;
        this.mDynamicAudioInfo = null;
        this.mDynamicVideoInfo = null;
        this.mVideoModel = null;
        this.mOriginalUrls = null;
        this.mLocalURL = null;
        this.mVideoID = null;
        this.mPlayFd = null;
        this.mDirectURL = null;
        this.mTextureFirstFrame = false;
        this.mTexNotifyFirstFrame = false;
        this.mHasFirstFrameShown = false;
        this.mHasFetchedSubtitle = false;
        this.mHasAudioFirstFrameShown = false;
        this.mPlayDuration.reset();
        this.mIsPlayComplete = false;
        this.mDecodedVideoFirstFrame = false;
        this.mPlayStartTimestamp = 0L;
        this.mHasComplete = false;
        this.mPlayTime = 0L;
        this.mRetryingNotHandleError = false;
        this.dashAudioUrlMap.clear();
        this.dashUrlMap.clear();
        this.mCurPosition = -1;
        this.mVideoCodecType = -1;
        this.mAudioCodecType = -1;
        this.mVideoCodecID = -1;
        this.mAudioCodecID = -1;
        this.mAudioCodecProfile = -1;
        this.mVideoCodecProfile = -1;
        this.mBitrate = -1L;
        this.mContainerFPS = 0.0f;
        this.mAudioProcessor = null;
        this.mHasSetAESrcPeak = false;
        this.mHasSetAESrcLoudness = false;
        this.mHasSetAEVolumeInfo = false;
        this.mSubDesInfoModel = null;
        this.mSeeking = false;
        this.mPrecisePausePts = 0L;
        this.mEngineConfig.remove(TTVideoEngineInterface.PLAYER_OPTION_SET_PRECISE_PAUSE_PTS);
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setLoggerTimes(63);
        }
        this.mFileHashs.clear();
        this.urlIPMap.clear();
        this.mMDLGroupId = null;
        this.mFormat = null;
        this.mCustomBitrate = -1;
    }

    private void _abnormalOccured(int i) {
        int configInt;
        if (this.mLogger != null) {
            OptionHolder optionHolder = this.mOptionHolder;
            int configInt2 = -1;
            if (optionHolder != null) {
                configInt2 = getConfigInt(42303, optionHolder.getIntOption(42303, 0));
                configInt = getConfigInt(42302, this.mOptionHolder.getIntOption(42302, -1));
            } else {
                configInt = -1;
            }
            this.mLogger.setIntOption(178, i);
            this.mLogger.setIntOption(180, configInt2);
            this.mLogger.setIntOption(179, configInt);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(TAG, "abnormalOccured: " + i + " strategy: " + configInt2 + " interval: " + configInt);
            }
        }
    }

    private String _addThirdPartyProtocolHead(String str) {
        TTVideoEngineFFmpegProtocol tTVideoEngineFFmpegProtocol;
        if (str == null || (tTVideoEngineFFmpegProtocol = this.mFFmpegProtocol) == null) {
            return str;
        }
        return tTVideoEngineFFmpegProtocol.getProtocolName() + ":" + str;
    }

    private void _audioRenderStart() {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "_audioRenderStart,this:" + this);
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return;
        }
        PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (getConfigInt(664, this.mEnableDebugUINotify) != 0 && playerEventListener != null) {
            playerEventListener.onAudioRenderOpened(mediaPlayer.getIntOption(48, -1), mediaPlayer.getLongOption(156, -1L), mediaPlayer.getLongOption(163, -1L));
        }
        if (!this.mHasAudioFirstFrameShown) {
            this.mHasAudioFirstFrameShown = true;
            this.mLogger.setLongOption(77, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_REND_FIRST_FRAME_TIME, -1L));
            if (this.mSurface == null && this.mSurfaceHolder == null && this.mRadioModeEnable == 0 && mediaPlayer.getIntOption(62, -100) != 0) {
                this.mLogger.setIntOption(111, 1);
            }
        }
        if (!this.mHasFirstFrameShown || this.mSeamSwitchingResolution) {
            if (mediaPlayer.getIntOption(62, -100) == 0 || this.mRadioModeEnable != 0 || this.mShouldUseAudioRenderStart || (getConfigInt(707, this.mSupportPlayWhenNoSurface) == 1 && this.mSurface == null && this.mSurfaceHolder == null)) {
                _renderStart();
            }
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    private void _bufferEnd(int i) {
        IVideoEventLogger iVideoEventLogger;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "buffering end,this:" + this + ", code:" + i);
        }
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null && this.mPlaybackState == 1) {
            iPlayDurationManager.start();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.mBufferingStartT;
        if (j > 0 && jElapsedRealtime >= j) {
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (iVideoEventLogger2 != null) {
                iVideoEventLogger2.movieStallEnd(i);
            }
            if (i == 0) {
                setPlayInfo(4, 1L);
            }
            int configInt = getConfigInt(668, this.mResumeFileIOBlockThresMs);
            if (configInt > 0 && jElapsedRealtime - this.mBufferingStartT > configInt && TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(logcatTag(), "resume io thres:" + configInt + " cur block:" + (jElapsedRealtime - this.mBufferingStartT));
            }
            this.mBufferingStartT = 0L;
        } else if (this.mNotifyBufferingDirectly == 1 && (iVideoEventLogger = this.mLogger) != null) {
            iVideoEventLogger.playbackBufferEnd();
        }
        this.mBufferingType = -1;
        notifyBufferEnd(i);
        updateLoadState(1, i);
        _updateTextureState(1);
        if (shouldStartTextureRenderCheck()) {
            this.mTextureSurface.setIntOption(33, 1);
        }
    }

    private void _bufferStart(int i) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "buffering start,this:" + this + ", code:" + i);
        }
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null) {
            iPlayDurationManager.stop();
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
        boolean z = this.mTexNotifyFirstFrame;
        int bufferStartAction = getBufferStartAction();
        if (this.mNotifyBufferingDirectly == 1 && !this.mHasFirstFrameShown) {
            this.mLogger.playbackBufferStart();
        }
        if (this.mHasFirstFrameShown && !this.mSeeking && this.mLoadState != 3 && i == 0) {
            this.mLogger.reportBufferingMetrics();
        }
        notifyBufferStart(i, z ? 1 : 0, bufferStartAction);
        StrategyManager.instance().bufferStart(this.mEngineWrapper, i, z ? 1 : 0, bufferStartAction);
        updateLoadState(2, i);
        _updateTextureState(4);
    }

    private boolean _checkRefreshSurface() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        return mediaPlayer != null && mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DISCONNECTED_CPU_TRACK, 0) == 1;
    }

    private void _clearSurface() {
        if (getConfigInt(520, this.mClearShutDown ? 1 : 0) == 0) {
            return;
        }
        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
        clearSurface(surfaceHolder != null ? surfaceHolder.getSurface() : this.mSurface, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void _configHardwareDecode() {
        /*
            Method dump skipped, instructions count: 531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._configHardwareDecode():void");
    }

    private void _configNativeRenderRotationAdapt() {
        int vodInt = SettingsHelper.helper().getVodInt(Module.VodKey.NativeRenderRotationAdapt_Int, getConfigInt(566, this.mNativeRenderRotationAdapt));
        if (this.mConfigCenterVersion > 0) {
            this.mEngineConfig.setIntOption(566, vodInt);
        } else {
            this.mNativeRenderRotationAdapt = vodInt;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "native render rotation adapt: " + vodInt);
        }
    }

    private void _configNativeYV12Render() {
        int vodInt = SettingsHelper.helper().getVodInt(Module.VodKey.NativeYV12_Int, getConfigInt(543, this.mEnableNativeYV12Render));
        if (this.mConfigCenterVersion > 0) {
            this.mEngineConfig.setIntOption(543, vodInt);
        } else {
            this.mEnableNativeYV12Render = vodInt;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "enabled native YV12: " + vodInt);
        }
    }

    private void _configWithAppSettings() {
        if (!this.mSettedKeys.contains(11) && !this.mEngineConfig.isKeySet(11)) {
            this.mBufferTimeout = InfoWrapper.getBufferTimeOut();
            this.mEngineConfig.setIntOption(11, InfoWrapper.getBufferTimeOut());
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(logcatTag(), "==========mBufferTimeout:" + getConfigInt(11, this.mBufferTimeout));
            }
        }
        int i = InfoWrapper.geth265SoftwareCapabilityEnable();
        if (!this.mSettedKeys.contains(7)) {
            this.mHardwareDecodeEnablePlayer2 = InfoWrapper.getHardwareEnable();
            if (i == 0 && !this.mCodecStrategyAdapter.isCodecStrategyValid() && this.mErrorCount <= 0) {
                this.mHardwareDecodeEnablePlayer2 = 1;
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(logcatTag(), "==========mHardwareDecodeEnablePlayer2:" + this.mHardwareDecodeEnablePlayer2);
            }
        }
        this.mForbidh265SoftwareDecode = i != 0 ? 0 : 1;
    }

    public void _createPlayerAsync() {
        TTVideoEngineLog.i(TAG, "create player async");
        if (this.mAsyncPlayer == null) {
            this.mAsyncPlayer = createMediaPlayer();
        }
    }

    private void _dataLoaderAddEngineRef() {
        DataLoaderHelper.getDataLoader()._addEngine(this.mEngineWrapper, this.mUsingDataLoaderPlayRawKey);
    }

    private void _dataLoaderRemoveEngineRef() {
        DataLoaderHelper.getDataLoader()._removeEngine(this.mEngineWrapper, this.mUsingDataLoaderPlayRawKey);
        if (this.mUsingDataLoaderPlayTaskKeys != null) {
            for (int i = 0; i < this.mUsingDataLoaderPlayTaskKeys.size(); i++) {
                DataLoaderHelper.getDataLoader()._removePlayTask(this.mUsingDataLoaderPlayTaskKeys.get(i));
            }
            if (DataLoaderHelper.getDataLoader().getIntValue(DataLoaderHelper.DATALOADER_KEY_ENABLE_HLS_PROXY) == 1) {
                for (int i2 = 0; i2 < this.mUsingDataLoaderPlayTaskKeys.size(); i2++) {
                    String str = this.mUsingDataLoaderPlayTaskKeys.get(i2);
                    TTVideoEngineAdapter.removePlayTask(str);
                    TTVideoEngineAdapter.removePreConnectTask(str);
                }
            }
        }
        _resetUsingDataLoaderField();
        this.mBashDashDefaultMDLKeys.clear();
    }

    private void _decoderStart(int i) {
        PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (this.mMediaPlayer == null || getConfigInt(664, this.mEnableDebugUINotify) == 0 || playerEventListener == null) {
            return;
        }
        if (i == 0) {
            playerEventListener.onVideoDecoderOpened(this.mMediaPlayer.getIntOption(157, -1), this.mMediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME, -1L), this.mMediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OPENED_TIME, -1L));
            playerEventListener.onVideoDecodedFirstFrame(this.mMediaPlayer.getLongOption(77, -1L));
        } else if (i == 1) {
            playerEventListener.onAudioDecoderOpened(this.mMediaPlayer.getIntOption(158, -1), this.mMediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_START_TIME, -1L), this.mMediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME, -1L));
        }
    }

    @NonNull
    private IABRModule _doInitABRModule(IVideoModel iVideoModel) throws NumberFormatException {
        float averageDownloadSpeed;
        float predictSpeed;
        float lastPredictConfidence;
        float averageDownloadSpeed2;
        this.mABRUsed = this.mEnableABR == 1 || this.mABRUsed;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "[ABR] init ABR, algorithm type:" + TTVideoEngine.sABRAlgorithmType);
        }
        ABRConfig.setSwitchSensitivity(getConfigInt(501, this.mABRSwitchSensitivity));
        ABRConfig.setStallPenaltyParameter(getConfigFloat(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, this.mABRStallPenaltyParameter));
        ABRConfig.setSwitchPenaltyParameter(getConfigFloat(TTVideoEngineInterface.PLAYER_OPTION_ABR_SWITCH_PENALTY_PARAMETER, this.mABRSwitchPenaltyParameter));
        ABRConfig.setBandwidthParameter(getConfigFloat(TTVideoEngineInterface.PLAYER_OPTION_ABR_BANDWIDTH_PARAMETER, this.mABRBandwidthParameter));
        DefaultABRModule defaultABRModule = new DefaultABRModule();
        defaultABRModule.init(new MyPlayStateSupplier(this));
        defaultABRModule.setIntOptionForKey(34, getConfigInt(334, this.mScreenWidth));
        defaultABRModule.setIntOptionForKey(35, getConfigInt(335, this.mScreenHeight));
        defaultABRModule.setIntOptionForKey(6, this.mPlayerViewWidth);
        defaultABRModule.setIntOptionForKey(7, this.mPlayerViewHeight);
        defaultABRModule.setLongOptionForKey(26, this.mPlayStartTimestamp);
        ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
        float f = 0.0f;
        if (iSpeedPredictor != null) {
            Map<String, String> downloadSpeed = iSpeedPredictor.getDownloadSpeed(VideoRef.TYPE_VIDEO);
            if (downloadSpeed != null && downloadSpeed.get("download_speed") != null) {
                f = Float.parseFloat(downloadSpeed.get("download_speed"));
            }
            predictSpeed = StrategyCenter.sNetAbrSpeedPredictor.getPredictSpeed(0);
            lastPredictConfidence = StrategyCenter.sNetAbrSpeedPredictor.getLastPredictConfidence();
            averageDownloadSpeed = StrategyCenter.sNetAbrSpeedPredictor.getAverageDownloadSpeed(VideoRef.TYPE_VIDEO, 1, true);
            averageDownloadSpeed2 = StrategyCenter.sNetAbrSpeedPredictor.getAverageDownloadSpeed(VideoRef.TYPE_VIDEO, this.mABRStartupSpeedType, false);
        } else {
            averageDownloadSpeed = 0.0f;
            predictSpeed = 0.0f;
            lastPredictConfidence = 0.0f;
            averageDownloadSpeed2 = 0.0f;
        }
        defaultABRModule.setFloatOptionForKey(25, f);
        defaultABRModule.setFloatOptionForKey(23, predictSpeed);
        defaultABRModule.setFloatOptionForKey(24, lastPredictConfidence);
        defaultABRModule.setFloatOptionForKey(27, averageDownloadSpeed);
        defaultABRModule.setFloatOptionForKey(28, averageDownloadSpeed2);
        int currentAccessType = TTNetWorkListener.getInstance().getCurrentAccessType();
        defaultABRModule.setIntOptionForKey(21, (TTNetWorkListener.getInstance().isInitFinished() || currentAccessType != 1000) ? currentAccessType : 0);
        setMediaInfo2Abr(defaultABRModule, iVideoModel);
        return defaultABRModule;
    }

    private void _doRecordSurface() {
        if (this.mSurfaceRecord != null) {
            Map<Surface, Boolean> map = mSurfaceHashMap;
            if (map.size() >= 15) {
                map.clear();
            }
            if (getIntOption(1071) == 1) {
                map.put(this.mSurfaceRecord, Boolean.TRUE);
            } else {
                map.put(this.mSurfaceRecord, Boolean.FALSE);
            }
        }
    }

    private void _doSetABRStrategy() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer instanceof MediaPlayerWrapper) {
            ((MediaPlayerWrapper) mediaPlayer).setABRStrategy(new MyABRStrategy());
        }
    }

    private void _doStartMasterM3u8ABRModule(TTVideoEngineMasterPlaylist tTVideoEngineMasterPlaylist) {
        TTVideoEngineLog.d(logcatTag(), "_doStartMasterM3u8ABRModule " + this.mEnableMasterM3u8ABR);
        if (tTVideoEngineMasterPlaylist == null || this.mEnableMasterM3u8ABR <= 0) {
            return;
        }
        if (this.mABRModule == null) {
            this.mABRModule = _initABRModuleWithPlayList(tTVideoEngineMasterPlaylist);
        }
        _doSetABRStrategy();
        if (this.mABRModule == null || !this.mIsStartPlayAutomatically) {
            this.mLogger.setIsEnableABR(0);
            return;
        }
        TTVideoEngineLog.d(logcatTag(), "mABRModule start");
        this.mABRModule.start(TTVideoEngine.sABRAlgorithmType, getConfigInt(500, this.mABRTimerIntervalMilliseconds));
        this.mLogger.setIsEnableABR(1);
    }

    private void _doUnbindAudioProcessor() {
        if (this.mMediaPlayer != null) {
            TTVideoEngineLog.i(logcatTag(), "unbindAudioProcessor");
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_UNBIND_AUDIO_PROCESSOR_STATUS, 1);
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE, -1);
            this.mMediaPlayer.setIntOption(539, 1);
        }
    }

    private void _fetchSubInfo() {
        String strBuildHttpsApi = TTVideoEngineUtils.BuildHttpsApi(_getSubApiString());
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "start to fetch sub info:" + strBuildHttpsApi);
        }
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setSubtitleRequestUrl(strBuildHttpsApi);
        }
        SubInfoFetcher subInfoFetcher = new SubInfoFetcher(this.mContext, getNetClientSetByUser());
        this.mSubFetcher = subInfoFetcher;
        subInfoFetcher.setListener(new MySubFetcherListener(this));
        this.mSubFetcher.setUseCacheEnabled(true);
        this.mSubFetcher.fetchInfo(strBuildHttpsApi);
    }

    private void _fetchVideoInfo() throws NumberFormatException {
        VideoModelCache.VideoModelCacheInfo videoModelCacheInfo;
        Handler handler;
        this.mState = 1;
        _resetUrlIndexMap();
        this.mAPIString = TTVideoEngineUtils.BuildHttpsApi(getAPIString());
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "start to fetch video info:" + this.mAPIString);
        }
        boolean zOnFetchedVideoInfo = false;
        boolean z = getConfigInt(299, this.mUseVideoModelCacheForce ? 1 : 0) == 1;
        if (this.mVideoModelCache != null && !TextUtils.isEmpty(this.mVideoID) && this.mUseVideoModelCache) {
            boolean zIsNetAvailable = NetUtils.isNetAvailable(this.mContext);
            if ((this.mErrorCount <= 1 || !zIsNetAvailable) && (videoModelCacheInfo = this.mVideoModelCache.get(this.mVideoID, this.mAPIString)) != null && (!videoModelCacheInfo.isExpired || z || (!zIsNetAvailable && DataLoaderHelper.getDataLoader().isRunning() && getConfigInt(160, this.mDataLoaderEnable) > 0))) {
                TTVideoEngineLog.i(logcatTag(), "using videomodel cache");
                this.mLogger.setIsVideoModelCache(1);
                this.mVideoModel = videoModelCacheInfo.model;
                if (this.mCodecStrategyAdapter.isCodecStrategyValid()) {
                    this.mCodecStrategyAdapter.correctStrategy(this.mVideoModel);
                }
                _logFetchedVideoInfo(this.mVideoModel);
                fetchedVideoInfo(this.mVideoModel);
                if (this.mListenerCompact != null) {
                    if (!this.mLooperThread.checkSendMainLooper()) {
                        IVideoModel iVideoModel = this.mVideoModel;
                        if (iVideoModel instanceof VideoModel) {
                            zOnFetchedVideoInfo = this.mListenerCompact.onFetchedVideoInfo((VideoModel) iVideoModel);
                        }
                    } else if (getConfigInt(558, this.mWaitForFetchInfoResult ? 1 : 0) != 0) {
                        this.mLooperThread.sendMainLooperMessage(411, 0, 0, this.mVideoModel);
                        this.mLooperThread.mMainMsgRetValue.setDataPosition(0);
                        if (this.mLooperThread.mMainMsgRetValue.readInt() == 1) {
                            zOnFetchedVideoInfo = true;
                        }
                    } else {
                        this.mLooperThread.postMainLooperMessage(411, 0, 0, this.mVideoModel);
                    }
                    if (zOnFetchedVideoInfo) {
                        return;
                    }
                }
                if (getConfigInt(410, this.mAsyncPlayHitVMCache ? 1 : 0) != 1 || (handler = this.mHandler) == null) {
                    _parseIPAddress(this.mVideoModel);
                    return;
                }
                try {
                    handler.post(new Runnable() { // from class: com.ss.ttvideoengine.O0o0OŮO0o0OࢎŮ
                        @Override // java.lang.Runnable
                        public final void run() throws NumberFormatException {
                            TTVideoEngineImpl tTVideoEngineImpl = this.f14943oOOoooOOoo;
                            tTVideoEngineImpl._parseIPAddress(tTVideoEngineImpl.mVideoModel);
                        }
                    });
                    return;
                } catch (Exception e) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                        TTVideoEngineLog.e(logcatTag(), e.toString());
                    }
                    _parseIPAddress(this.mVideoModel);
                    return;
                }
            }
        }
        if (this.mUseVideoModelCache) {
            this.mLogger.setIsVideoModelCache(0);
        }
        this.mIsFetchingInfo = true;
        VideoInfoFetcher videoInfoFetcher = new VideoInfoFetcher(this.mContext, getNetClientSetByUser(), this.mTag);
        this.mFetcher = videoInfoFetcher;
        videoInfoFetcher.setVideoID(this.mVideoID);
        this.mFetcher.setUseVideoModelCache(this.mUseVideoModelCache);
        this.mFetcher.setUseVideoModelCacheForce(z);
        this.mFetcher.setPlayType(this.mPlayType);
        this.mFetcher.setHeader(this.mFetcherHeaders);
        if (getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_USE_FALLBACK_API, this.mUseFallbackAPI ? 1 : 0) > 0 && this.mFallbackAPI != null) {
            this.mFetcher.setUseFallbakApi(Boolean.TRUE);
        }
        this.mFetcher.setListener(new MyFetcherListener(this));
        VideoInfoFetcher videoInfoFetcher2 = this.mFetcher;
        String str = this.mAPIString;
        int i = this.mPlayAPIVersion;
        videoInfoFetcher2.fetchInfo(str, (i == 2 || i == 4) ? null : this.mAuthorization, i, this.mKeyseed);
        this.mFetcher.setResolutionMap(this.mResolutionMap);
    }

    private void _firstAVSyncFrame() {
        TTVideoEngineLog.i(logcatTag(), "player callback first av sync frame");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(423, 0, 0, Long.valueOf(jCurrentTimeMillis));
        } else {
            this.mLogger.showedFirstAVSyncVideoFrame(jCurrentTimeMillis);
            this.mListenerCompact.onFirstAVSyncFrame(this.mEngineWrapper);
        }
    }

    private void _formaterStart() {
        PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (getConfigInt(664, this.mEnableDebugUINotify) == 0 || playerEventListener == null || this.mMediaPlayer == null) {
            return;
        }
        playerEventListener.onMediaOpened(getVideoFormatInfo(), this.mMediaPlayer.getLongOption(621, 0L), this.mMediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, 0L));
    }

    private String _generatePlayUrl(String str, Map<String, String> map) {
        return _generatePlayUrl(str, map, null);
    }

    private Map _getCommentInfo() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return null;
        }
        String stringOption = mediaPlayer.getStringOption(47);
        HashMap map = new HashMap();
        if (stringOption != null) {
            for (String str : stringOption.replaceAll(" ", "").split(",")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length == 2) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return map;
    }

    @Nullable
    private HashMap<String, Integer> _getMdlErrorInfo() {
        String playLog;
        JSONObject jSONObject = null;
        if (getConfigInt(160, this.mDataLoaderEnable) == 0) {
            return null;
        }
        HashMap<String, Integer> map = new HashMap<>();
        synchronized (this) {
            playLog = DataLoaderHelper.getDataLoader().getPlayLog(this.mTraceId);
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "get mdl info: " + playLog);
        }
        if (playLog != null && !TextUtils.isEmpty(playLog)) {
            try {
                jSONObject = new JSONObject(playLog);
            } catch (JSONException e) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                    TTVideoEngineLog.e(logcatTag(), e.toString());
                }
            }
        }
        if (jSONObject != null) {
            try {
                if (!jSONObject.isNull("err_code")) {
                    map.put("mdl_err_code", Integer.valueOf(((Number) jSONObject.get("err_code")).intValue()));
                }
                if (!jSONObject.isNull("sub_err_code")) {
                    map.put("mdl_sub_err_code", Integer.valueOf(((Number) jSONObject.get("sub_err_code")).intValue()));
                }
            } catch (Exception e2) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(e2);
                }
            }
        }
        return map;
    }

    private int _getPlayerTime() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getCurrentPosition();
    }

    private String _getSubApiString() {
        VideoInfo videoInfo;
        if (this.mVideoModel == null || (videoInfo = this.currentVideoInfo) == null) {
            return null;
        }
        String valueStr = videoInfo.getValueStr(28);
        if (valueStr == null) {
            valueStr = "";
        }
        getConfigString(531, this.mSubHostName);
        String configString = getConfigString(546, this.mSubIds);
        getConfigString(547, this.mSubFormat);
        return SubtitleApiHelper.generateSubtitleAPIUrl(this.mPlayAPIVersion, this.mSubAuthToken, valueStr, configString);
    }

    private IABRModule _initABRModule(IVideoModel iVideoModel) {
        if (iVideoModel == null || (this.mEnableABR == 0 && this.mEnableHlsABR == 0 && this.mStandAlongAbrStartUp == 0)) {
            return null;
        }
        if (isSupportSeamlessSwitch(iVideoModel) || this.mStandAlongAbrStartUp > 0) {
            return _doInitABRModule(iVideoModel);
        }
        return null;
    }

    private IABRModule _initABRModuleWithPlayList(TTVideoEngineMasterPlaylist tTVideoEngineMasterPlaylist) throws NumberFormatException {
        float averageDownloadSpeed;
        float predictSpeed;
        float averageDownloadSpeed2;
        float lastPredictConfidence;
        if (tTVideoEngineMasterPlaylist == null) {
            TTVideoEngineLog.d(logcatTag(), "_initABRModuleWithPlayList playlist is null");
            return null;
        }
        this.mABRUsed = true;
        TTVideoEngineLog.d(logcatTag(), "[ABR] init ABR, algorithm type:" + TTVideoEngine.sABRAlgorithmType);
        ABRConfig.setSwitchSensitivity(getConfigInt(501, this.mABRSwitchSensitivity));
        ABRConfig.setStallPenaltyParameter(getConfigFloat(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, this.mABRStallPenaltyParameter));
        ABRConfig.setSwitchPenaltyParameter(getConfigFloat(TTVideoEngineInterface.PLAYER_OPTION_ABR_SWITCH_PENALTY_PARAMETER, this.mABRSwitchPenaltyParameter));
        ABRConfig.setBandwidthParameter(getConfigFloat(TTVideoEngineInterface.PLAYER_OPTION_ABR_BANDWIDTH_PARAMETER, this.mABRBandwidthParameter));
        DefaultABRModule defaultABRModule = new DefaultABRModule();
        defaultABRModule.init(new MyPlayStateSupplier(this));
        defaultABRModule.setIntOptionForKey(34, getConfigInt(334, this.mScreenWidth));
        defaultABRModule.setIntOptionForKey(35, getConfigInt(335, this.mScreenHeight));
        defaultABRModule.setIntOptionForKey(6, this.mPlayerViewWidth);
        defaultABRModule.setIntOptionForKey(7, this.mPlayerViewHeight);
        defaultABRModule.setLongOptionForKey(26, this.mPlayStartTimestamp);
        ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
        float f = 0.0f;
        if (iSpeedPredictor != null) {
            Map<String, String> downloadSpeed = iSpeedPredictor.getDownloadSpeed(VideoRef.TYPE_VIDEO);
            if (downloadSpeed != null && downloadSpeed.get("download_speed") != null) {
                f = Float.parseFloat(downloadSpeed.get("download_speed"));
            }
            predictSpeed = StrategyCenter.sNetAbrSpeedPredictor.getPredictSpeed(0);
            lastPredictConfidence = StrategyCenter.sNetAbrSpeedPredictor.getLastPredictConfidence();
            averageDownloadSpeed = StrategyCenter.sNetAbrSpeedPredictor.getAverageDownloadSpeed(VideoRef.TYPE_VIDEO, 1, true);
            averageDownloadSpeed2 = StrategyCenter.sNetAbrSpeedPredictor.getAverageDownloadSpeed(VideoRef.TYPE_VIDEO, this.mABRStartupSpeedType, false);
        } else {
            averageDownloadSpeed = 0.0f;
            predictSpeed = 0.0f;
            averageDownloadSpeed2 = 0.0f;
            lastPredictConfidence = 0.0f;
        }
        defaultABRModule.setFloatOptionForKey(25, f);
        defaultABRModule.setFloatOptionForKey(23, predictSpeed);
        defaultABRModule.setFloatOptionForKey(24, lastPredictConfidence);
        defaultABRModule.setFloatOptionForKey(27, averageDownloadSpeed);
        defaultABRModule.setFloatOptionForKey(28, averageDownloadSpeed2);
        defaultABRModule.setIntOptionForKey(21, TTNetWorkListener.getInstance().getCurrentAccessType());
        _setPlayList2Abr(defaultABRModule, tTVideoEngineMasterPlaylist);
        return defaultABRModule;
    }

    private boolean _initIntertrustDrm() throws NumberFormatException {
        IntertrustDrmHelper intertrustDrmHelper = this.mIntertrustDrmHelper;
        if (intertrustDrmHelper != null) {
            intertrustDrmHelper.stop();
        } else {
            this.mIntertrustDrmHelper = new IntertrustDrmHelper();
        }
        int iInit = this.mIntertrustDrmHelper.init(this.mContext, getConfigInt(38, this.mDrmCloseRootCheck));
        if (iInit == 0) {
            if (this.mIntertrustDrmHelper.start() == -1) {
                receivedError(new Error(Error.IntertrustDRM, Error.IntertrustDrmInitializeFail));
                return false;
            }
            this.mIntertrustDrmHelper.setListener(new MyDrmTokenProcessedListener(this));
            if (TextUtils.isEmpty(this.mTokenUrlTemplate)) {
                return true;
            }
            this.mIntertrustDrmHelper.setTokenUrlTemplate(this.mTokenUrlTemplate);
            return true;
        }
        if (iInit == -1000) {
            receivedError(new Error(Error.IntertrustDRM, Error.IntertrustDrmLibUnload));
            return false;
        }
        if (iInit == -1) {
            receivedError(new Error(Error.IntertrustDRM, Error.IntertrustDrmInitializeFail));
            return false;
        }
        if (iInit == -1002) {
            receivedError(new Error(Error.IntertrustDRM, Error.IntertrustDrmPluginUnload));
            return false;
        }
        receivedError(new Error(Error.IntertrustDRM, Error.IntertrustDrmInitializeFail, iInit));
        return false;
    }

    private void _initUsingHandle() {
        if (this.mHandler != null) {
            return;
        }
        this.mHandler = new Handler(TTHelper.getLooper()) { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.8
            public AnonymousClass8(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what == 10) {
                    String str = (String) message.obj;
                    long j = message.arg1;
                    int i = message.arg2;
                    String str2 = (String) TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.get("video");
                    String str3 = (String) TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.get("audio");
                    if (TTVideoEngineImpl.this.mState == 5) {
                        return;
                    }
                    if (TextUtils.isEmpty(str3) || !str3.equals(str)) {
                        if (!TextUtils.isEmpty(str2) && str2.equals(str) && TTVideoEngineImpl.this.mLogger != null) {
                            TTVideoEngineImpl.this.mLogger.setDashVideoCacheSize(j);
                            TTVideoEngineImpl.this.mLogger.setIntOption(182, i);
                        }
                    } else if (TTVideoEngineImpl.this.mLogger != null) {
                        TTVideoEngineImpl.this.mLogger.setDashAudioCacheSize(j);
                        TTVideoEngineImpl.this.mLogger.setIntOption(183, i);
                    }
                    if (TTVideoEngineImpl.this.mUsingDataLoaderPlayFilePaths != null && TTVideoEngineImpl.this.mUsingDataLoaderPlayFilePaths.contains(str)) {
                        TTVideoEngineImpl.this.mVideoPreloadSize += j;
                        if (TTVideoEngineImpl.this.mLogger != null) {
                            TTVideoEngineImpl.this.mLogger.setVideoCacheSize(TTVideoEngineImpl.this.mVideoPreloadSize);
                            TTVideoEngineImpl.this.mLogger.setIntOption(181, i);
                        }
                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                            String strLogcatTag = TTVideoEngineImpl.this.logcatTag();
                            StringBuilder sb = new StringBuilder();
                            sb.append("using mdl cache, key :");
                            sb.append(str);
                            sb.append(" size = ");
                            sb.append(j);
                            sb.append(" vid = ");
                            sb.append(TextUtils.isEmpty(TTVideoEngineImpl.this.mVideoID) ? "" : TTVideoEngineImpl.this.mVideoID);
                            sb.append(" groupid = ");
                            sb.append(TextUtils.isEmpty(TTVideoEngineImpl.this.mMDLGroupId) ? "" : TTVideoEngineImpl.this.mMDLGroupId);
                            sb.append(" miss reason = ");
                            sb.append(i);
                            TTVideoEngineLog.i(strLogcatTag, sb.toString());
                        }
                        if ((TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.size() < 2 || TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.containsValue(str)) && TTVideoEngineImpl.this.mListenerCompact.getVideoEngineInfoListener() != null) {
                            VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
                            videoEngineInfos.setKey(VideoEngineInfos.USING_MDL_FILEPATH_HIT_CACHE_SIZE);
                            videoEngineInfos.mUsingMDLPlayFilePath = str;
                            videoEngineInfos.mHitCacheSize = j;
                            TTVideoEngineImpl.this.notifyEngineInfo(videoEngineInfos, true);
                            return;
                        }
                        return;
                    }
                    if (TTVideoEngineImpl.this.mUsingDataLoaderPlayTaskKeys == null || !TTVideoEngineImpl.this.mUsingDataLoaderPlayTaskKeys.contains(str)) {
                        return;
                    }
                    TTVideoEngineImpl.this.mVideoPreloadSize += j;
                    if (TTVideoEngineImpl.this.mLogger != null) {
                        TTVideoEngineImpl.this.mLogger.setVideoCacheSize(TTVideoEngineImpl.this.mVideoPreloadSize);
                        TTVideoEngineImpl.this.mLogger.setIntOption(181, i);
                    }
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                        String strLogcatTag2 = TTVideoEngineImpl.this.logcatTag();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("using mdl cache, key :");
                        sb2.append(str);
                        sb2.append(" size = ");
                        sb2.append(j);
                        sb2.append(" vid = ");
                        sb2.append(TextUtils.isEmpty(TTVideoEngineImpl.this.mVideoID) ? "" : TTVideoEngineImpl.this.mVideoID);
                        sb2.append(" groupid = ");
                        sb2.append(TextUtils.isEmpty(TTVideoEngineImpl.this.mMDLGroupId) ? "" : TTVideoEngineImpl.this.mMDLGroupId);
                        sb2.append(" miss reason = ");
                        sb2.append(i);
                        TTVideoEngineLog.i(strLogcatTag2, sb2.toString());
                    }
                    if ((TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.size() < 2 || TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.containsValue(str)) && TTVideoEngineImpl.this.mListenerCompact.getVideoEngineInfoListener() != null) {
                        VideoEngineInfos videoEngineInfos2 = new VideoEngineInfos();
                        videoEngineInfos2.setKey(VideoEngineInfos.USING_MDL_HIT_CACHE_SIZE);
                        videoEngineInfos2.mUsingMDLPlayTaskKey = str;
                        videoEngineInfos2.mHitCacheSize = j;
                        TTVideoEngineImpl.this.notifyEngineInfo(videoEngineInfos2, true);
                    }
                }
            }
        };
    }

    private boolean _isDashSource(VideoInfo videoInfo) {
        String valueStr = videoInfo.getValueStr(6);
        if (TextUtils.isEmpty(valueStr)) {
            return false;
        }
        return valueStr.equals("dash") || valueStr.equals(TTVideoEngineInterface.FORMAT_TYPE_MPD);
    }

    private void _isEnableEffect(int i, int i2) {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(logcatTag(), "_isEnableEffect:" + i2 + ",type:" + i);
            }
            Bundle bundle = new Bundle();
            bundle.putInt("action", 19);
            bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, i);
            bundle.putInt(TextureRenderKeys.KEY_IS_INT_VALUE, i2);
            videoSurface.setEffect(bundle);
        }
    }

    private boolean _isNeedNotifyMdlErrorCode(Error error) {
        if (getConfigInt(160, this.mDataLoaderEnable) == 0 || DataLoaderHelper.getDataLoader().getIntValue(DataLoaderHelper.DATALOADER_KEY_ENABLE_NOTIFY_ERROR) == 0) {
            return false;
        }
        return DataLoaderHelper.getDataLoader().getIntValue(DataLoaderHelper.DATALOADER_KEY_STR_NOTIFY_NOT_ONLY_NETWORK_ERROR_CODES) != 0 || DataLoaderHelper.getDataLoader().isNotifyNetworkErrorCodes(error.code);
    }

    private boolean _isUrlExpired(VideoInfo videoInfo, IVideoModel iVideoModel) {
        if (videoInfo == null || iVideoModel == null || getConfigInt(450, this.mAllowedExpiredModel ? 1 : 0) > 0) {
            return false;
        }
        if (iVideoModel.getVideoRefLong(220) <= 0 || !TimeService.isUpdated() || TimeService.currentTimeMillis() - (iVideoModel.getVideoRefLong(220) * 1000) <= -30000) {
            return videoInfo.getValueLong(30) > 0 && TimeService.isUpdated() && TimeService.currentTimeMillis() - (videoInfo.getValueLong(30) * 1000) > -30000;
        }
        return true;
    }

    private void _judgeSurfaceHashMap(Surface surface) {
        if (surface != null) {
            Map<Surface, Boolean> map = mSurfaceHashMap;
            if (map.get(surface) == null || !map.get(surface).booleanValue()) {
                return;
            }
            TTVideoEngineLog.i(TAG, "remain native render from surface hashmap");
            this.mRenderType = 5;
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setIntOption(56, 5);
            }
        }
    }

    private void _logBeginToPlay(String str) {
        if (this.mLogger != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.mPlayTime = jCurrentTimeMillis;
            this.mLogger.setDnsMode(getConfigInt(110, this.mIsUsePlayerDNS));
            this.mLogger.beginToPlay(str, jCurrentTimeMillis, BaseAppInfo.mDeviceId);
            this.mTraceId = this.mLogger.getTraceID();
        }
    }

    public void _logFetchedFailed(Error error) {
        this.mLogger.fetchInfoComplete((VideoModel) null, error);
    }

    public void _logFetchedVideoInfo(IVideoModel iVideoModel) {
        this.mLogger.fetchInfoComplete(iVideoModel, (Error) null);
    }

    private void _logFirstFrame() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (!this.mHasFirstFrameShown) {
            _updateLogTime();
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.showedFirstFrame();
            }
            this.mHasFirstFrameShown = true;
        } else if (mediaPlayer != null) {
            this.mVideoCodecID = mediaPlayer.getIntOption(141, -1);
            this.mAudioCodecProfile = mediaPlayer.getIntOption(402, -1);
            this.mVideoCodecProfile = mediaPlayer.getIntOption(403, -1);
        }
        if (mediaPlayer != null) {
            this.mVideoCodecType = mediaPlayer.getIntOption(157, -1);
            this.mAudioCodecType = mediaPlayer.getIntOption(158, -1);
            this.mAudioCodecID = mediaPlayer.getIntOption(140, -1);
            this.mBitrate = mediaPlayer.getLongOption(171, -1L);
            this.mContainerFPS = mediaPlayer.getFloatOption(151, 0.0f);
        }
    }

    private void _logFirstHost(String str) {
        if (this.mFirstHost) {
            this.mFirstHost = false;
            this.mLogger.setInitialHost(str);
        }
        this.mLogger.setCurHost(str);
    }

    private void _logFirstIP(String str) {
        if (this.mFirstIP) {
            this.mFirstIP = false;
            this.mLogger.setInitialIP(str);
        }
        this.mLogger.setCurIP(str);
    }

    private void _logFirstQuality(String str) {
        if (this.mFirstQuality) {
            this.mFirstQuality = false;
            this.mLogger.setInitialQuality(str);
        }
        this.mLogger.setCurQuality(str);
    }

    private void _logFirstQualityType(int i) {
        if (this.mFirstQualityType) {
            this.mFirstQualityType = false;
            this.mLogger.setInitialQualityType(i);
        }
    }

    private void _logFirstResolution(Resolution resolution) {
        String str_resolutionToString = _resolutionToString(resolution);
        if (this.mFirstResolution) {
            this.mFirstResolution = resolution == Resolution.Auto;
            this.mLogger.setInitialResolution(str_resolutionToString);
        }
        this.mLogger.setCurResolution(str_resolutionToString);
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void _logFirstURL(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._logFirstURL(java.lang.String):void");
    }

    public void _logMessage(String str) {
        this.mLogger.logMessage(str);
    }

    private void _logRenderStartTime() {
        if (this.mHasFirstFrameShown || this.mLogger == null) {
            return;
        }
        this.mVVTime = System.currentTimeMillis();
        this.mRenderStartTime = SystemClock.elapsedRealtime();
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "mRenderStartTime:" + this.mRenderStartTime + ", curT:" + this.mVVTime);
        }
        this.mLogger.showedOneFrame();
    }

    @Nullable
    private String _mdlUrl(String str, String str2, long j, String[] strArr, Resolution resolution, String str3, VideoInfo videoInfo, String str4, String str5, long j2, String[] strArr2, int i) {
        boolean z;
        String str6;
        boolean zEquals = TTVideoEngineInterface.FORMAT_TYPE_HLS.equals(this.mFormatType);
        IVideoModel iVideoModel = this.mVideoModel;
        boolean z2 = (iVideoModel == null || !iVideoModel.hasFormat(IVideoModel.Format.HLS)) ? zEquals : true;
        if (this.mPlayerType == 0 || (getConfigInt(ITTVideoEngineInternal.PLAYER_OPTION_EXO_ENABLE_NATIVE_MDL, this.mExoEnableNativeMdl ? 1 : 0) != 0 && this.mPlayerType == 5)) {
            z = false;
        } else {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "force disable native mal because play type: " + this.mPlayerType);
            }
            z = true;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "cdn type is: " + this.mP2PCDNType);
        }
        String strAddPCDNFlag = MDLExtraInfoHelper.addPCDNFlag(this.mP2PCDNType, str5);
        boolean z_removeThirdPartyProtocolHead = _removeThirdPartyProtocolHead(strArr);
        String str_proxyUrl = DataLoaderHelper.getDataLoader()._proxyUrl(str, str2, j, strArr, resolution, str3, videoInfo, str4, strAddPCDNFlag, z, z2, this.mTTHlsDrmToken, j2, strArr2, i, this.mEngineHash, this.mEnableSourceRefreshStrategy && TTVideoEngineSourceRefreshStrategy.isEnableM3u8Opt(), this.mMdlUseOriginalUrlEncode, this.mHlsProxyVVEnable, this.mBufferProcessCallback != null ? this.mBufferProcessProtoName : null, this.mBufferProcessCovertOrder);
        int mdlInvalidCode = DataLoaderHelper.getDataLoader().getMdlInvalidCode();
        if (mdlInvalidCode > 0) {
            this.mLogger.setIntOption(174, mdlInvalidCode);
            if (mdlInvalidCode == IVideoEventLogger.MdlInvalidCode.StateError.ordinal()) {
                loggerSetMdlInitializeState();
            }
        }
        if (z_removeThirdPartyProtocolHead) {
            str_proxyUrl = _addThirdPartyProtocolHead(str_proxyUrl);
        }
        if (!TextUtils.isEmpty(str_proxyUrl)) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                String strLogcatTag = logcatTag();
                StringBuilder sb = new StringBuilder();
                sb.append("_mdlUrl get proxyUrl: key = ");
                sb.append(str);
                sb.append(", videoId = ");
                str6 = str2;
                sb.append(str6);
                TTVideoEngineLog.i(strLogcatTag, sb.toString());
            } else {
                str6 = str2;
            }
            if (this.mEnableTmpLog == 1) {
                showLongLog(str_proxyUrl);
            }
            if (str_proxyUrl.startsWith(DataLoaderHelper.MDL_PREFIX)) {
                this.mLogger.setEnableMDL(2);
                if (this.mFirstURL) {
                    this.mLogger.setIntOption(173, 2);
                }
            } else {
                this.mLogger.setEnableMDL(1);
                if (this.mFirstURL) {
                    this.mLogger.setIntOption(173, 1);
                }
            }
            this.mLogger.setProxyUrl(str_proxyUrl);
            if (!TextUtils.isEmpty(str)) {
                str6 = str;
            }
            this.mUsingDataLoaderPlayRawKey = str6;
            if (!TextUtils.isEmpty(str4)) {
                this.mUsingDataLoaderPlayFilePaths.add(str4);
            }
            if (!TextUtils.isEmpty(str)) {
                this.mUsingDataLoaderPlayTaskKeys.add(str);
            }
            _dataLoaderAddEngineRef();
        }
        return str_proxyUrl;
    }

    private void _notifyError(Error error) {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
            if (iPlayDurationManager != null) {
                iVideoEventLogger.addWatchedDuration(iPlayDurationManager.getPlayedDuration());
            }
            this.mSourceRefreshStrategy.recordLog();
            this.mLogger.movieFinish(error, this.mPlayAPIVersion);
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
        this.mStarted = false;
        this.mIsStartPlayAutomatically = true;
        if (_isNeedNotifyMdlErrorCode(error)) {
            error.parameters.putAll(_getMdlErrorInfo());
        }
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(409, 0, 0, error);
        } else {
            VideoEngineConfigResolutionListener videoEngineConfigResolutionListener = this.mVideoEngineConfigResolutionListener;
            if (videoEngineConfigResolutionListener != null && this.mResolutionSwitching) {
                videoEngineConfigResolutionListener.onError(error);
                this.mVideoEngineConfigResolutionListener = null;
            }
            this.mListenerCompact.onError(error);
        }
        this.mErrorCount = 0;
        this.mAccumulatedErrorCount = 0;
        this.mErrorEnd = true;
        releaseAsync();
    }

    private void _onABRGetPredictResult(int i) {
        IVideoInfo videoInfo;
        if (this.mABRModule == null || i < 0) {
            return;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            if (this.mEnableABROpt == 1) {
                IVideoModel iVideoModel = this.mVideoModel;
                Resolution resolution = (iVideoModel == null || (videoInfo = GearStrategy.getVideoInfo(iVideoModel, (long) i)) == null) ? null : videoInfo.getResolution();
                TTVideoEngineLog.d(logcatTag(), "[ABR] predict next segment bitrate:" + i + "bps, resolution:" + resolution);
            } else {
                TTVideoEngineLog.d(logcatTag(), "[ABR] predict next segment bitrate:" + i + "bps, this:" + this);
            }
        }
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(600, 0, i, null);
        } else {
            this.mListenerCompact.onABRPredictBitrate(0, i);
        }
        long j = this.currentBitrate;
        long j2 = i;
        if (j != j2) {
            this.mLogger.abrEventStart(j, j2);
            this.currentBitrate = j2;
        }
    }

    private void _parseDNS(String str) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "hostnameURL:" + str);
        }
        if (this.mShouldStop) {
            TTVideoEngineLog.w(logcatTag(), "_parseDNS should stop");
            return;
        }
        this.mState = 2;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setDNSStartTime(System.currentTimeMillis(), 0);
        }
        try {
            DNSParser dNSParser = new DNSParser(this.mContext, new URL(str).getHost(), getNetClientSetByUser());
            this.mDNSParser = dNSParser;
            dNSParser.setCompletionListener(new MyDNSCompletionListener(this));
            if (this.mErrorCount != 0) {
                this.mDNSParser.setForceReparse();
            }
            this.mDNSParser.setIsUseDNSCache(getConfigInt(18, this.mUseDNSCache ? 1 : 0) == 1);
            int configInt = getConfigInt(19, this.mDNSExpiredTime);
            if (configInt > 0) {
                this.mDNSParser.setDNSExpiredTimeInS(configInt);
            }
            boolean z = getConfigInt(403, this.mIsUseServerDns ? 1 : 0) == 1;
            if (z && this.mVideoModel != null) {
                this.mDNSParser.setIsUseServerDNS(z);
                this.mDNSParser.setDnsInfo(this.mVideoModel.getDnsInfo(), Long.valueOf(this.mVideoModel.getVideoRefLong(216)));
            }
            this.mDNSParser.start();
        } catch (Exception e) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(e);
            }
        }
    }

    public void _parseDNSComplete(String str) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(300, 0, 0, str);
        } else {
            _doParseDNSComplete(str);
        }
    }

    public void _parseIPAddress(IVideoModel iVideoModel) throws NumberFormatException {
        _parseIPAddress(iVideoModel, null);
    }

    private void _pause() {
        TTVideoEngineLog.i(logcatTag(), "_pause");
        if (!this.mPrepared) {
            this.mPausedBeforePrepared = true;
            updatePlaybackState(2);
            return;
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            TTVideoEngineLog.d(logcatTag(), "player will pause");
            mediaPlayer.pause();
            updatePlaybackState(2);
            _updateTextureState(2);
        }
        IABRModule iABRModule = this.mABRModule;
        if (iABRModule != null) {
            iABRModule.stop();
            this.mLogger.setIsEnableABR(0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1131:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:1149:0x07ec  */
    /* JADX WARN: Removed duplicated region for block: B:1207:0x08ea  */
    /* JADX WARN: Removed duplicated region for block: B:1210:0x08f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void _playInternal(java.lang.String r50, java.util.Map<java.lang.String, java.lang.String> r51) {
        /*
            Method dump skipped, instructions count: 4178
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._playInternal(java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1106:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:1124:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:1185:0x09f0  */
    /* JADX WARN: Removed duplicated region for block: B:1188:0x09f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void _playInternal2(java.lang.String r50, java.util.Map<java.lang.String, java.lang.String> r51) {
        /*
            Method dump skipped, instructions count: 4176
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._playInternal2(java.lang.String, java.util.Map):void");
    }

    private void _playVideo(String str, String str2) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "start to play video, host:" + str + ", ip:" + str2);
        }
        if (this.mShouldStop) {
            TTVideoEngineLog.w(logcatTag(), "_playVideo should stop");
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            _playInternal(this.mURLInfo.hostURL, this.mHeaders);
            return;
        }
        this.mURLInfo.setIpURL(str2);
        if (!TextUtils.isEmpty(str)) {
            this.currentHost = str;
            this.mHeaders.put(HEADER_IS_HOST, String.format(" %s", str));
        }
        _playInternal(this.mURLInfo.ipURL, this.mHeaders);
    }

    private void _preBuffering(int i) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "preBuffering start,this:" + this + ", code:" + i);
        }
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.moviePreStalled(i);
        }
    }

    private void _prepareToPlay() throws NumberFormatException {
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null) {
            iPlayDurationManager.clear();
        }
        this.mLogger.setTag(this.mTag);
        this.mLogger.setSubTag(this.mSubTag);
        if (this.mPlayStartTimestamp == 0) {
            this.mPlayStartTimestamp = System.currentTimeMillis();
        }
        if (this.mCodecStrategyAdapter.isFetchSmartUrl()) {
            fetchSmartUrlInfo();
            return;
        }
        if (this.mIsLocal || this.mIsDirectURL || this.mPlayFd != null || this.mMediaDataSource != null) {
            _logBeginToPlay(this.mVideoID);
            _logFirstURL(this.mIsLocal ? this.mLocalURL : this.mDirectURL);
            _singleURLParseAndPlay(this.mIsLocal ? this.mLocalURL : this.mDirectURL, this.mHeaders);
        } else if (this.mIsPreloaderItem) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long j = this.mPreloaderItem.mUrlTime;
            if (j > 0 && jCurrentTimeMillis - j > 2400) {
                _fetchVideoInfo();
            }
            _logFirstURL(this.mPreloaderItem.mUrl);
            _logBeginToPlay(this.mPreloaderItem.mVideoID);
            _singleURLParseAndPlay(this.mPreloaderItem.mUrl, this.mHeaders);
        } else if (this.mIsPlayItem) {
            _logBeginToPlay(this.mVideoID);
            _logFirstURL(this.mPlayItem.playURL);
            _singleURLParseAndPlay(this.mPlayItem.playURL, this.mHeaders);
        } else if (this.mIsFeedInfo) {
            _logBeginToPlay(this.mVideoID);
            _parseIPAddress(this.mVideoModel);
        } else {
            _logBeginToPlay(this.mVideoID);
            _fetchVideoInfo();
        }
        if (this.mMediaPlayer == null || !isPcdnNeedPlayInfo()) {
            return;
        }
        setPlayInfo(5, 0L);
    }

    private void _refreshSurface() {
        TTVideoEngineLog.i(logcatTag(), "refresh surface");
        if (this.mRefreshSurfaceDone) {
            return;
        }
        this.mRefreshSurfaceDone = true;
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            this.mRefreshTextureSurface = true;
            videoSurface.setIntOption(133, 1);
            return;
        }
        TTVideoEngineLooperThread2 tTVideoEngineLooperThread2 = this.mLooperThread;
        if (tTVideoEngineLooperThread2 != null && tTVideoEngineLooperThread2.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(424, 0, 0, null);
            return;
        }
        ListenerCompact listenerCompact = this.mListenerCompact;
        if (listenerCompact != null) {
            listenerCompact.onRefreshSurface(this.mEngineWrapper);
        }
    }

    private boolean _removeThirdPartyProtocolHead(String[] strArr) {
        TTVideoEngineFFmpegProtocol tTVideoEngineFFmpegProtocol;
        if (strArr == null || (tTVideoEngineFFmpegProtocol = this.mFFmpegProtocol) == null) {
            return false;
        }
        String protocolName = tTVideoEngineFFmpegProtocol.getProtocolName();
        boolean z = false;
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].substring(0, protocolName.length()).equals(protocolName)) {
                strArr[i] = strArr[i].substring(protocolName.length() + 1);
                z = true;
            }
        }
        return z;
    }

    private void _renderSeekComplete(int i) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "render seek complete:" + i);
        }
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.renderSeekCompleted(i);
            this.mLogger.showedOneFrame();
        }
        if (this.mSeeking) {
            this.mSeeking = false;
            this.mSeekingStartTime = 0L;
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (iVideoEventLogger2 != null) {
                iVideoEventLogger2.seekCompleted();
                this.mLogger.showedOneFrame();
            }
        }
        if (shouldStartTextureRenderCheck()) {
            this.mTextureSurface.setIntOption(33, 1);
        }
        if (this.mListenerCompact.getVideoEngineInfoListener() != null) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "render seek complete call back " + i);
            }
            VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
            videoEngineInfos.setKey(VideoEngineInfos.USING_RENDER_SEEK_COMPLETE);
            videoEngineInfos.setObject(Integer.valueOf(i));
            notifyEngineInfo(videoEngineInfos, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void _renderStart() {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._renderStart():void");
    }

    private void _replayOrResume() throws NumberFormatException {
        IpInfo ipInfo;
        if (shouldPrepare()) {
            if (this.mIsLocal || this.mIsDirectURL || this.mPlayFd != null || this.mMediaDataSource != null) {
                _logBeginToPlay(this.mVideoID);
                _singleURLParseAndPlay(this.mIsLocal ? this.mLocalURL : this.mDirectURL, this.mHeaders);
                return;
            }
            if (this.mIsPreloaderItem) {
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                long j = this.mPreloaderItem.mUrlTime;
                if (j > 0 && jCurrentTimeMillis - j > 2400) {
                    _fetchVideoInfo();
                }
                _logBeginToPlay(this.mPreloaderItem.mVideoID);
                _singleURLParseAndPlay(this.mPreloaderItem.mUrl, this.mHeaders);
                return;
            }
            if (this.mIsPlayItem) {
                _logBeginToPlay(this.mVideoID);
                _singleURLParseAndPlay(this.mPlayItem.playURL, this.mHeaders);
                return;
            }
            _logBeginToPlay(this.mVideoID);
            Map<String, IpInfo> map = this.urlIPMap;
            if (map != null && (ipInfo = map.get(this.mURLInfo.hostURL)) != null) {
                ipInfo.dns = "FromCache";
                this.urlIPMap.put(this.mURLInfo.hostURL, ipInfo);
                _updateVU();
            }
            _playInternal(this.mURLInfo.getCurrentURL(), this.mHeaders);
            return;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "_replayOrResume state:" + this.mPlaybackState + ", playtime:" + this.mPlayTime);
        }
        if (this.mIsPlayComplete || (this.mPlaybackState == 0 && this.mPlayTime == 0)) {
            _sendUrlInfoMsg();
            _sendMdlCacheMsg();
            _logBeginToPlay(this.mVideoID);
            Map<String, String> map2 = this.mHeaders;
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (map2 != null && mediaPlayer != null) {
                map2.put(HEADER_IS_TRACEID, this.mTraceId);
                map2.put(HEADER_IS_DEVICEID, AppInfo.getDeviceId());
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    sb.append(entry.getKey());
                    sb.append(": ");
                    sb.append(entry.getValue());
                    sb.append("\r\n");
                }
                this.mMediaPlayer.setStringOption(20, sb.toString());
            }
            IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
            if (iPlayDurationManager != null) {
                iPlayDurationManager.clear();
            }
        }
        _resumeVideo();
    }

    private void _reset() {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "reset, this:" + this);
        }
        this.mShouldPlay = false;
        this.mPrepared = false;
        this.mIsFetchingInfo = false;
        this.mABRUsed = false;
        TTTestSpeedListener tTTestSpeedListener = this.mTTSpeedListener;
        if (tTTestSpeedListener != null) {
            tTTestSpeedListener.mAverageDownloadSpeed = 0.0f;
            tTTestSpeedListener.mAveragePredictSpeed = 0.0f;
            tTTestSpeedListener.mSpeedAverageCount = 0;
        }
        this.mHeaders.clear();
        _stop(true, 6);
        if (this.mMediaPlayer != null) {
            if (this.mHardwareDecodeEnablePlayer2 == 1 && getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_CODEC_AND_SURFACE_REUSE, this.mCodecAndSurfaceReuse) == -1) {
                setSurfaceHook(null);
            }
            if (this.mTextureSrOpen == 1 && this.mPlayBackUsedSR && this.mTextureSurface != null) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(logcatTag(), "disable sr while _ShutdownOldSource = " + this.mTextureSrOpen);
                }
                doOpenSR(0, Error.SRReset);
            }
            this.mTRSrategy.reset(this.mTextureSurface, this.mHasFirstFrameShown);
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null) {
                videoSurface.pause(false);
            }
            this.mMediaPlayer.reset();
            _clearSurface();
        }
        this.mPlayerFirstFrame = false;
        this.mHasFirstFrameShown = false;
        this.mHasFetchedSubtitle = false;
        this.mHasAudioFirstFrameShown = false;
        this.mHttpsEnabled = false;
        this.mRetryEnableHttps = false;
        this.mKeyseed = null;
        this.mFallbackAPI = null;
        this.mHijackRetryCount = 0;
        this.mRetrying = false;
        this.mLogger.reset();
        this.mFirstResolution = true;
        this.mFirstGetWidthHeight = true;
        this.mSeamSwitchingResolution = false;
        this.mFrameCount = 0;
        this.mPlayStartTime = -1L;
        this.mRenderStartTime = -1L;
        this.mStartupSwitchCSModel = -1;
        this.mStartupModel = -1;
        this.mStartUpBitrate = -1L;
        this.mCheckInfoString = null;
        IABRModule iABRModule = this.mABRModule;
        if (iABRModule != null) {
            iABRModule.release();
            this.mABRModule = null;
        }
        this.mForceCodec = null;
        this.mShouldUseAudioRenderStart = false;
        this.mAudioInfoId = -1;
        this.mEngineConfig.remove(675);
        this.mLastSwitchRadioModeTime = 0L;
        this.mLastSwitchResolutionTime = 0L;
        this.mTextureRenderError = 0;
        this.mLastSetSurfaceNullTime = 0L;
        this.mMaskFileSize = 0L;
        this.effectTypeSet = new CopyOnWriteArraySet();
        if (!TTVideoEngineSourceRefreshStrategy.isEnable()) {
            this.mEnableSourceRefreshStrategy = false;
        }
        this.mSourceRefreshStrategy.reset();
    }

    private void _resetUrlIndexMap() {
        for (Resolution resolution : Resolution.getAllResolutions()) {
            this.urlIndexMap.put(resolution, 0);
            this.dashVideoUrlMap.put(resolution, "");
        }
    }

    private void _resetUsingDataLoaderField() {
        this.mUsingDataLoaderPlayTaskKeys.clear();
        this.mUsingDataLoaderPlayFilePaths.clear();
        this.mUsingDataLoaderPlayRawKey = null;
        this.mMediaInfoMap.clear();
    }

    private String _resolutionToString(Resolution resolution) {
        if (resolution == null) {
            return "nil";
        }
        IVideoModel iVideoModel = this.mVideoModel;
        return iVideoModel != null ? iVideoModel.resolutionToString(resolution) : resolution.toString(VideoRef.TYPE_VIDEO);
    }

    private void _resumeVideo() {
        IVideoModel iVideoModel;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "resumed video, shouldplay:" + this.mShouldPlay + ", mediaplayer:" + this.mMediaPlayer + ", prepared:" + this.mPrepared);
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null || !this.mShouldPlay) {
            return;
        }
        mediaPlayer.setScreenOnWhilePlaying(true);
        if (!this.mPrepared) {
            this.mPausedBeforePrepared = false;
            return;
        }
        if (this.mPlaybackState == 0 || this.mIsPlayComplete) {
            fetchedVideoInfo(this.mVideoModel);
            if (!TextUtils.isEmpty(this.mVideoID) && !this.mIsFeedInfo && (iVideoModel = this.mVideoModel) != null) {
                notifyFetchedVideoInfo(iVideoModel);
            }
        }
        if (getConfigInt(415, this.mSetTrackVolume) == 0) {
            float volume = getVolume();
            mediaPlayer.setVolume(volume, volume);
        }
        mediaPlayer.setIntOption(100, this.mStartTime);
        mediaPlayer.start();
        _dumpSurface("_renderVideo");
        _updateTextureState(1);
        if (this.mHasFirstFrameShown) {
            IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
            if (iPlayDurationManager != null) {
                iPlayDurationManager.start();
            }
            updatePlaybackState(1);
        }
        if (this.mABRModule != null && (this.mEnableMasterM3u8ABR > 0 || ((this.mEnableABR > 0 || this.mEnableHlsABR > 0) && isSupportSeamlessSwitch(this.mVideoModel)))) {
            this.mABRModule.start(TTVideoEngine.sABRAlgorithmType, getConfigInt(500, this.mABRTimerIntervalMilliseconds));
            this.mLogger.setIsEnableABR(1);
        }
        if (shouldStartTextureRenderCheck()) {
            this.mTextureSurface.setIntOption(33, 1);
        }
    }

    private void _retry(int i, Error error) throws NumberFormatException {
        if (i == 0) {
            _notifyError(error);
            return;
        }
        if (i == 1) {
            if (TextUtils.isEmpty(this.mAuthorization)) {
                _notifyError(error);
                return;
            }
            resetFallbackApi(error);
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null && mediaPlayer.getPlayerType() == 1 && getConfigInt(1130, this.mEngineRetryNotify) == 1) {
                this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENGINE_RETRY, 1);
            }
            _fetchVideoInfo();
            return;
        }
        if (i == 2) {
            MediaPlayer mediaPlayer2 = this.mMediaPlayer;
            if (mediaPlayer2 != null && mediaPlayer2.getPlayerType() == 1 && getConfigInt(1130, this.mEngineRetryNotify) == 1) {
                this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENGINE_RETRY, 1);
            }
            _tryNextURL(error);
            return;
        }
        if (i != 3) {
            if (i == 12 && !this.mCodecStrategyAdapter.interceptFallbackRetry(error)) {
                _notifyError(error);
                return;
            }
            return;
        }
        MediaPlayer mediaPlayer3 = this.mMediaPlayer;
        if (mediaPlayer3 != null && mediaPlayer3.getPlayerType() == 1 && getConfigInt(1130, this.mEngineRetryNotify) == 1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENGINE_RETRY, 1);
        }
        boolean z = this.mIsLocal;
        if (z || this.mIsDirectURL) {
            _singleURLParseAndPlay(z ? this.mLocalURL : this.mDirectURL, this.mHeaders);
            return;
        }
        boolean z2 = this.mIsPreloaderItem;
        if (z2 || this.mIsPlayItem) {
            _singleURLParseAndPlay(z2 ? this.mPreloaderItem.mUrl : this.mPlayItem.playURL, this.mHeaders);
        } else {
            _playInternal(this.mURLInfo.getCurrentURL(), this.mHeaders);
        }
    }

    private void _secondFrame() {
        TTVideoEngineLog.i(logcatTag(), "player callback the second frame");
        if (getConfigInt(661, this.mFirstFrameOpenTexture) == 0 && this.mTextureSurface == null) {
            if (this.mLooperThread.checkSendMainLooper()) {
                this.mLooperThread.postMainLooperMessage(422, 0, 0, this.mTraceId);
            } else {
                this.mListenerCompact.onVideoSecondFrame(this.mEngineWrapper);
            }
        }
    }

    private void _seekComplete(boolean z) {
        long jMax;
        IVideoEventLogger iVideoEventLogger;
        TTVideoEngineLog.i(logcatTag(), "seek complete");
        if (z && (iVideoEventLogger = this.mLogger) != null) {
            iVideoEventLogger.setLoggerTimes(169);
        }
        if (!isInHousePlayer()) {
            this.mSeeking = false;
            this.mSeekingStartTime = 0L;
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (iVideoEventLogger2 != null) {
                iVideoEventLogger2.seekCompleted();
                this.mLogger.showedOneFrame();
            }
        }
        if (this.mSeamSwitchingResolution) {
            this.mSeamSwitchingResolution = false;
            changeResolutionSwitchingState(false);
            IVideoEventLogger iVideoEventLogger3 = this.mLogger;
            if (iVideoEventLogger3 != null) {
                iVideoEventLogger3.switchResolutionEnd(true);
            }
        }
        if (shouldStartTextureRenderCheck()) {
            this.mTextureSurface.setIntOption(33, 1);
        }
        notifySeekCompletion(z);
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null || !isPcdnNeedPlayInfo()) {
            return;
        }
        long longOption = mediaPlayer.getLongOption(73, -1L);
        long longOption2 = mediaPlayer.getLongOption(72, -1L);
        int intOption = mediaPlayer.getIntOption(62, 0);
        int intOption2 = mediaPlayer.getIntOption(61, 0);
        if (intOption == 1 && intOption2 == 1) {
            jMax = Math.max(0L, Math.min(longOption, longOption2));
        } else if (intOption2 == 1) {
            jMax = Math.max(0L, longOption);
        } else if (intOption != 1) {
            return;
        } else {
            jMax = Math.max(0L, longOption2);
        }
        setPlayInfo(5, jMax);
    }

    private void _selectTrack(int i, int i2) {
        MediaPlayer.TrackInfo[] trackInfo;
        int integer;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null || (trackInfo = mediaPlayer.getTrackInfo()) == null) {
            return;
        }
        int i3 = i2 == VideoRef.TYPE_VIDEO ? 1 : 2;
        int length = trackInfo.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                integer = -1;
                break;
            }
            MediaPlayer.TrackInfo trackInfo2 = trackInfo[i4];
            if (trackInfo2.getTrackType() == i3) {
                MediaFormat format = trackInfo2.getFormat();
                if (format.getInteger("bitrate") == i) {
                    integer = format.getInteger(MediaFormat.KEY_TRACK_ID);
                    break;
                }
            }
            i4++;
        }
        if (integer != -1) {
            this.mMediaPlayer.selectTrack(integer);
        }
    }

    private void _sendMdlCacheMsg() {
        ArrayList arrayList;
        VideoInfo videoInfo;
        if (getConfigInt(160, this.mDataLoaderEnable) > 0) {
            ArrayList arrayList2 = new ArrayList(this.mUsingDataLoaderPlayFilePaths);
            this.mVideoPreloadSize = 0L;
            if (this.mBashDashDefaultMDLKeys.size() == 2) {
                arrayList = new ArrayList(this.mBashDashDefaultMDLKeys.values());
            } else if (this.mIsLocal || this.mIsPlayItem || this.mIsPreloaderItem || this.mIsDirectURL || (videoInfo = this.currentVideoInfo) == null || TextUtils.isEmpty(videoInfo.getValueStr(15))) {
                arrayList = new ArrayList(this.mUsingDataLoaderPlayTaskKeys);
            } else {
                arrayList = new ArrayList();
                arrayList.add(this.currentVideoInfo.getValueStr(15));
            }
            EngineThreadPool.addExecuteTask(new MDLCacheSizeRunnable(this, arrayList, arrayList2));
        }
    }

    private void _sendMdlSubtitleCacheMsg(int i) {
        if (!TextUtils.isEmpty(this.mSubPathInfo) && this.mEnableSubThread > 0 && getConfigInt(162, this.mIsSubtitleUsingMDL ? 1 : 0) == 1) {
            EngineThreadPool.addExecuteTask(new MDLSubtitleCacheSizeRunnable(this.mSubPathInfo, i));
        }
    }

    private void _sendUrlInfoMsg() {
        ArrayList arrayList = new ArrayList();
        IVideoModel iVideoModel = this.mVideoModel;
        String dynamicType = iVideoModel != null ? iVideoModel.getDynamicType() : "";
        VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
        if (!(this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(17) == 1 : this.mDashEnabled) || TextUtils.isEmpty(dynamicType) || !dynamicType.equals(TTVideoEngineInterface.DYNAMIC_TYPE_SEGMENTBASE)) {
            VideoInfo videoInfo = this.currentVideoInfo;
            if (videoInfo != null) {
                arrayList.add(videoInfo);
                videoEngineInfos.setKey(VideoEngineInfos.USING_URL_INFOS);
                videoEngineInfos.setUrlInfos(arrayList);
                notifyEngineInfo(videoEngineInfos, true);
                return;
            }
            return;
        }
        VideoInfo videoInfo_videoInfoForResolution = _videoInfoForResolution(this.currentResolution, VideoRef.TYPE_VIDEO, this.currentParams);
        Map<Integer, String> map = this.currentParams;
        if (map == null) {
            map = new HashMap<>();
        }
        int videoRefInt = this.mAudioInfoId;
        if (videoRefInt == -1) {
            videoRefInt = this.mVideoModel.getVideoRefInt(230);
        }
        if (videoRefInt >= 0) {
            map.put(42, "" + videoRefInt);
        }
        VideoInfo videoInfo_videoInfoForResolution2 = _videoInfoForResolution(this.currentResolution, VideoRef.TYPE_AUDIO, map);
        if (videoInfo_videoInfoForResolution != null) {
            arrayList.add(videoInfo_videoInfoForResolution);
            String valueStr = videoInfo_videoInfoForResolution.getValueStr(15);
            if (valueStr != null) {
                this.mBashDashDefaultMDLKeys.put("video", valueStr);
            }
            this.mDynamicVideoInfo = videoInfo_videoInfoForResolution;
        }
        if (videoInfo_videoInfoForResolution2 != null) {
            arrayList.add(videoInfo_videoInfoForResolution2);
            String valueStr2 = videoInfo_videoInfoForResolution2.getValueStr(15);
            if (valueStr2 != null) {
                this.mBashDashDefaultMDLKeys.put("audio", valueStr2);
            }
            this.mABRCurrentDownloadedAudioBitrate = videoInfo_videoInfoForResolution2.getValueInt(3);
            this.mDynamicAudioInfo = videoInfo_videoInfoForResolution2;
        }
        videoEngineInfos.setKey(VideoEngineInfos.USING_URL_INFOS);
        videoEngineInfos.setUrlInfos(arrayList);
        notifyEngineInfo(videoEngineInfos, true);
    }

    private void _setDataSource(String str, Map<String, String> map) throws IllegalStateException, SecurityException, IOException, IllegalArgumentException {
        if (this.mEnableTmpLog == 1) {
            showLongLog("setDatasource before url:" + str);
        }
        String str_generatePlayUrl = _generatePlayUrl(str, map);
        if (this.mRetryEnableHttps) {
            str_generatePlayUrl = TTHelper.buildHttpsUrl(str_generatePlayUrl);
        }
        if (this.mEnableTmpLog == 1) {
            showLongLog("setDatasource after url:" + str_generatePlayUrl);
        }
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setCustomP2PCDNType(this.mP2PCDNType);
        }
        if (!this.mPrepared) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (iVideoEventLogger2 != null) {
                this.mTraceId = iVideoEventLogger2.getTraceID();
            } else {
                this.mTraceId = TTHelper.genTrackID(BaseAppInfo.mDeviceId, jCurrentTimeMillis);
            }
            if (!TextUtils.isEmpty(this.mTraceId)) {
                map.put(HEADER_IS_TRACEID, this.mTraceId);
                this.mHeaders.put(HEADER_IS_TRACEID, this.mTraceId);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(logcatTag(), "X-Tt-Traceid:" + this.mTraceId);
                }
                String deviceId = AppInfo.getDeviceId();
                map.put(HEADER_IS_DEVICEID, deviceId);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(logcatTag(), "X-Tt-Deviceid:" + deviceId);
                }
            }
            if (!TextUtils.isEmpty(this.mMDLGroupId)) {
                map.put(HEADER_IS_MDL_GROUP_ID, this.mMDLGroupId);
                this.mLogger.setStringOption(156, this.mMDLGroupId);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(logcatTag(), "X-Tt-GroupId:" + this.mMDLGroupId);
                }
            }
            if (this.mEnableSourceRefreshStrategy) {
                this.mHeaders.put(HEADER_IS_FALLBACK_API_RETRY, String.valueOf(1));
                this.mHeaders.put(HEADER_ENGINE_ID, String.valueOf(this.mEngineHash));
            }
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_SOURCE_REFRESH, Integer.valueOf(this.mEnableSourceRefreshStrategy ? 1 : 0));
            int configInt = getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_NET_SPEED_UPDATE_INTERVAL, this.mNetSpeedInterval);
            int i = TTVideoEngine.sABRSpeedPredictInputType;
            if (i == 1) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(logcatTag(), "HEADER_IS_SPEEDTEST single data, interval:" + TTVideoEngine.sTestSpeedInterval);
                }
                this.mHeaders.put(HEADER_IS_SPEEDTEST, String.valueOf(TTVideoEngine.sTestSpeedInterval));
            } else if (i == 0 && this.mEnableNetLevel > 0 && configInt > 0) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(logcatTag(), "enableNetLevel, interval: " + configInt);
                }
                this.mHeaders.put(HEADER_IS_SPEEDTEST, String.valueOf(configInt));
            }
            this.mHeaders.put(HEADER_IS_TAG, TextUtils.isEmpty(this.mTag) ? "default" : this.mTag);
            int intOption = this.mUseVdpDisk;
            if (this.mConfigCenterVersion > 0) {
                intOption = this.mEngineConfig.getIntOption(801);
                if (intOption == 1) {
                    intOption = 0;
                } else if (intOption == 0) {
                    intOption = 1;
                }
            }
            if (intOption == 0 || intOption == 1) {
                this.mHeaders.put(HEADER_IS_VDPDISK, String.valueOf(intOption));
            }
            if (!TextUtils.isEmpty(this.mSubTag)) {
                this.mHeaders.put(HEADER_IS_SUBTAG, this.mSubTag);
            }
        }
        if (map != null && TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setDataSource X-Tt-Traceid:" + map.get(HEADER_IS_TRACEID));
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null && mediaPlayer.getPlayerType() == 0 && getConfigInt(4022, this.mOSPlayerIgnoreHeaders ? 1 : 0) != 0) {
            map.clear();
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setDataSource:" + str_generatePlayUrl);
        }
        this.mMediaPlayer.setDataSource(this.mContext, Uri.parse(str_generatePlayUrl), map);
    }

    private void _setExtraSurface() {
        if (this.mTextureSurface != null) {
            while (this.mExtraSurfaceQueue.peek() != null) {
                Pair<Surface, Integer> pairPoll = this.mExtraSurfaceQueue.poll();
                this.mTextureSurface.setExtraRenderSurface((Surface) pairPoll.first, ((Integer) pairPoll.second).intValue());
            }
        }
    }

    private void _setHDRInfoToTexturerender(MediaPlayer mediaPlayer) {
        VideoSurface videoSurface = this.mTextureSurface;
        if (mediaPlayer == null || videoSurface == null) {
            return;
        }
        int intOption = mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_TRC, -1);
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "colorTrc " + intOption);
        }
        int i = intOption == 16 ? 1 : intOption == 18 ? 2 : 0;
        this.mLogger.setIntOption(90, i);
        videoSurface.setIntOption(8, i);
        if (TTVideoEngineConfig.setEGLBitDepth > 8) {
            int intOption2 = mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_BIT_DEPTH, -1);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(logcatTag(), "bitDepth:" + intOption2);
            }
            videoSurface.setIntOption(130, intOption2);
        }
        if (getConfigInt(652, this.mRenderHDR2SDR) == 1) {
            boolean z = i == 1 || i == 2;
            Bundle bundle = new Bundle();
            bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 4);
            if (z) {
                bundle.putInt("action", 21);
                bundle.putInt(TextureRenderKeys.KEY_IS_HDR_TYPE, i);
                bundle.putInt(TextureRenderKeys.KEY_IS_USE_EFFECT, 1);
            } else {
                bundle.putInt("action", 19);
                bundle.putInt(TextureRenderKeys.KEY_IS_USE_EFFECT, 0);
            }
            videoSurface.setEffect(bundle);
        }
    }

    private void _setLoggerOptions() {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger == null) {
            return;
        }
        iVideoEventLogger.setIntOption(97, this.mEnableOutletDropLimit ? 1 : 0);
        this.mLogger.setIntOption(93, this.mEnableAudioTrackSmoothClock);
        this.mLogger.setIntOption(94, this.mDisableSpiltVoiceWrite);
        this.mLogger.setIntOption(55, this.mEnableNativeYV12Render);
        this.mLogger.setIntOption(96, StrategyHelper.helper().isRunning() ? 1 : 0);
        int enableCPPh265CodecOpt = EngineGlobalConfig.getInstance().getEnableCPPh265CodecOpt();
        int i = this.mEnableCPPh265CodecOpt;
        if (i > 0 || enableCPPh265CodecOpt > 0) {
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (i > 0) {
                enableCPPh265CodecOpt = i;
            }
            iVideoEventLogger2.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_h265_DECODER_OPTIMIZE, Integer.valueOf(enableCPPh265CodecOpt));
        }
        int i2 = this.mOpenVoiceEarly;
        if (i2 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_SET_OPEN_VOICE_EARLY, Integer.valueOf(i2));
        }
        int i3 = this.mMaskDelayLoading;
        if (i3 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MASK_DELAY_LOADING, Integer.valueOf(i3));
        }
        int i4 = this.mMaskRangeOpt;
        if (i4 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MASK_ENABLE_RANGE_REQUEST, Integer.valueOf(i4));
        }
        int i5 = this.mEnablePreloadGear;
        if (i5 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PRELOAD_GEAR, Integer.valueOf(i5));
        }
        if (this.mIsPrepareDecodeOnly) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PREPARE_DECODE_ONLY, 1);
        }
        int i6 = this.mAsyncManageResource;
        if (i6 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ASYNC_MANAGE_RESOURCE, Integer.valueOf(i6));
        }
        int i7 = this.mAudioUseDirectBuffer;
        if (i7 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_AUDIO_USE_DIRECTBUFFER, Integer.valueOf(i7));
        }
        int i8 = this.mAutoDisconnectedCpu;
        if (i8 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_AUTO_DISCONNECTED_CPU, Integer.valueOf(i8));
        }
        int i9 = this.mEnableVideoSecondFrame;
        if (i9 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_VIDEO_SECOND_FRAME, Integer.valueOf(i9));
        }
        int i10 = this.mGiveBackCodecEarly;
        if (i10 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_GIVEBACK_CODEC_EARLY, Integer.valueOf(i10));
        }
        int i11 = this.mQueryAdaptivePlayback;
        if (i11 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_QUERY_ADAPTIVE_PLAYBACK, Integer.valueOf(i11));
        }
        int i12 = this.mCodecPoolSupportDynamicExtend;
        if (i12 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_CODECPOOL_SUPPORT_DYNAMIC_EXTEND, Integer.valueOf(i12));
        }
        int i13 = this.mEnableOptimizeHWDec2SWDec;
        if (i13 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_OPTIMIZE_HWDEC2SWDEC, Integer.valueOf(i13));
        }
        int i14 = this.mCodecAndSurfaceReuse;
        if (i14 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_CODEC_AND_SURFACE_REUSE, Integer.valueOf(i14));
        }
        if (this.mEnableDynamicFrameDropping > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_DECODER_DROP, 2);
        } else if (this.mMaxFps > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_DECODER_DROP, 1);
        }
        if (1 == this.mHWEnableDynamicFrameDropping) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_HW_DECODER_DROP, 3);
        } else if (1 == this.mEnableHWDropFrameWhenVOIsInDropState) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_HW_DECODER_DROP, 1);
        } else if (1 == this.mEnableHWDropFrameWhenAVOutSyncing) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_HW_DECODER_DROP, 2);
        }
        int i15 = this.mSkipAudioGraph;
        if (i15 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_SKIP_AUDIO_OUT, Integer.valueOf(i15));
        }
        int i16 = this.mEnableAIBarrageThread;
        if (i16 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_AI_BARRAGE, Integer.valueOf(i16));
        }
        if (this.mPrecisePausePts > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PRECISE_PAUSE, 1);
        }
        if (this.mEnbalePreDemux > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PRE_DEMUX, 1);
        }
        int i17 = this.mEnableDemuxNonBlockRead;
        if (i17 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_DEMUX_NONBLOCK_READ, Integer.valueOf(i17));
        }
        int i18 = this.mEnableMp4Check;
        if (i18 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_AV_INTERLACED_CHECK, Integer.valueOf(i18));
        }
        int i19 = this.mEnableClearMDLCache;
        if (i19 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_CLEAR_MDL_CACHE, Integer.valueOf(i19));
        }
        int i20 = this.mEnablexHEAACSupport;
        if (i20 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_xHEAAC, Integer.valueOf(i20));
        }
        int i21 = this.mNoBufferUpdate;
        if (i21 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_NO_BUFFER_UPDATE, Integer.valueOf(i21));
        }
        int i22 = this.mQueryWinEnable;
        if (i22 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_QUERY_WIN, Integer.valueOf(i22));
        }
        int i23 = this.mMediaCodecAsyncModeEnable;
        if (i23 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MEDIACODEC_ASYNC, Integer.valueOf(i23));
        }
        if (this.mEnableForceDisableOESRender && this.mForceDisableOESRender) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_FORCE_DISABLE_OES_RENDER, 1);
        }
        if (this.mEnableCPPh266CodecOpt > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_CPPh266CODEC_OPT, 1);
        }
        if (this.mEnableAudioMemIntergration > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_AUDIOMEM_INTERGRATION, 1);
        }
        if (this.mEnableBufferingLowerCapacity > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_BUFFERING_LOWERCAPACITY, 1);
        }
        if (this.mEnableDowngradeAsyncCodec > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_DOWNGRADE_ASYNCCODEC, 1);
        }
        if (this.mEnableMediaCodecSyncClose > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_MEDIACODEC_SYNC_CLOSE, 1);
        }
        if (this.mEnableSeekBuffering > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_SEEK_BUFFERING, 1);
        }
        if (this.mAsyncSetWindow > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ASYNC_SET_SURFACE, 1);
        }
        int i24 = this.mPlayerCache;
        if (i24 > 0) {
            this.mLogger.addFeature("cache", Integer.valueOf(i24));
        }
        OptionHolder optionHolder = this.mOptionHolder;
        if (optionHolder != null && optionHolder.getIntOption(42027, 0) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_OUT_THREAD_OPTIMIZE, 1);
        }
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null && iVideoModel.getVideoRefBool(253)) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MULTI_BITRATE_REFACTOR, 1);
        }
        if (this.mEnableSourceRefreshStrategy) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_SOURCE_REFRESH, 1);
        }
    }

    private void _setLoggerOptions2() {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger == null) {
            return;
        }
        iVideoEventLogger.setIntOption(97, this.mEnableOutletDropLimit ? 1 : 0);
        this.mLogger.setIntOption(93, this.mEngineConfig.getIntOption(564));
        this.mLogger.setIntOption(94, this.mEngineConfig.getIntOption(565));
        this.mLogger.setIntOption(55, this.mEngineConfig.getIntOption(543));
        this.mLogger.setIntOption(96, StrategyHelper.helper().isRunning() ? 1 : 0);
        int enableCPPh265CodecOpt = EngineGlobalConfig.getInstance().getEnableCPPh265CodecOpt();
        int intOption = this.mEngineConfig.getIntOption(581);
        if (intOption > 0 || enableCPPh265CodecOpt > 0) {
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (intOption > 0) {
                enableCPPh265CodecOpt = intOption;
            }
            iVideoEventLogger2.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_h265_DECODER_OPTIMIZE, Integer.valueOf(enableCPPh265CodecOpt));
        }
        if (this.mEngineConfig.getIntOption(371) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_SET_OPEN_VOICE_EARLY, Integer.valueOf(this.mEngineConfig.getIntOption(371)));
        }
        if (this.mEngineConfig.getIntOption(1300) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MASK_DELAY_LOADING, Integer.valueOf(this.mEngineConfig.getIntOption(1300)));
        }
        if (this.mEngineConfig.getIntOption(1302) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MASK_ENABLE_RANGE_REQUEST, Integer.valueOf(this.mEngineConfig.getIntOption(1302)));
        }
        if (this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_PRELOAD_GEAR) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PRELOAD_GEAR, Integer.valueOf(this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_PRELOAD_GEAR)));
        }
        if (this.mEngineConfig.getIntOption(984) != 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PREPARE_DECODE_ONLY, 1);
        }
        if (this.mEngineConfig.getIntOption(981) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ASYNC_MANAGE_RESOURCE, Integer.valueOf(this.mEngineConfig.getIntOption(981)));
        }
        if (this.mEngineConfig.getIntOption(983) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_AUDIO_USE_DIRECTBUFFER, Integer.valueOf(this.mEngineConfig.getIntOption(983)));
        }
        if (this.mEngineConfig.getIntOption(991) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_AUTO_DISCONNECTED_CPU, Integer.valueOf(this.mEngineConfig.getIntOption(991)));
        }
        if (this.mEngineConfig.getIntOption(992) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_VIDEO_SECOND_FRAME, Integer.valueOf(this.mEngineConfig.getIntOption(992)));
        }
        if (this.mEngineConfig.getIntOption(993) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_GIVEBACK_CODEC_EARLY, Integer.valueOf(this.mEngineConfig.getIntOption(993)));
        }
        if (this.mEngineConfig.getIntOption(998) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_QUERY_ADAPTIVE_PLAYBACK, Integer.valueOf(this.mEngineConfig.getIntOption(998)));
        }
        if (this.mEngineConfig.getIntOption(1114) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_CODECPOOL_SUPPORT_DYNAMIC_EXTEND, Integer.valueOf(this.mEngineConfig.getIntOption(1114)));
        }
        if (this.mEngineConfig.getIntOption(1117) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_OPTIMIZE_HWDEC2SWDEC, Integer.valueOf(this.mEngineConfig.getIntOption(1117)));
        }
        if (this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_CODEC_AND_SURFACE_REUSE) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_CODEC_AND_SURFACE_REUSE, Integer.valueOf(this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_CODEC_AND_SURFACE_REUSE)));
        }
        if (this.mEngineConfig.getIntOption(850) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_DECODER_DROP, 2);
        } else if (this.mEngineConfig.getIntOption(205) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_DECODER_DROP, 1);
        }
        if (1 == this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_HW_ENABLE_DYNAMIC_FRAME_DROPPING)) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_HW_DECODER_DROP, 3);
        } else if (1 == this.mEngineConfig.getIntOption(854)) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_HW_DECODER_DROP, 1);
        } else if (1 == this.mEngineConfig.getIntOption(855)) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_HW_DECODER_DROP, 2);
        }
        if (this.mEngineConfig.getIntOption(214) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_SKIP_AUDIO_OUT, Integer.valueOf(this.mEngineConfig.getIntOption(214)));
        }
        if (this.mEngineConfig.getIntOption(511) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_AI_BARRAGE, Integer.valueOf(this.mEngineConfig.getIntOption(511)));
        }
        if (this.mEngineConfig.getLongOption(TTVideoEngineInterface.PLAYER_OPTION_SET_PRECISE_PAUSE_PTS) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PRECISE_PAUSE, 1);
        }
        if (this.mEngineConfig.getIntOption(586) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PRE_DEMUX, 1);
        }
        if (this.mEngineConfig.getIntOption(561) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_DEMUX_NONBLOCK_READ, Integer.valueOf(this.mEngineConfig.getIntOption(561)));
        }
        if (this.mEngineConfig.getIntOption(705) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_AV_INTERLACED_CHECK, Integer.valueOf(this.mEngineConfig.getIntOption(705)));
        }
        if (this.mEngineConfig.getIntOption(603) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_CLEAR_MDL_CACHE, Integer.valueOf(this.mEngineConfig.getIntOption(603)));
        }
        if (this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_XHEAAC_SUPPORT) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_xHEAAC, Integer.valueOf(this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_XHEAAC_SUPPORT)));
        }
        if (this.mEngineConfig.getIntOption(552) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_NO_BUFFER_UPDATE, Integer.valueOf(this.mEngineConfig.getIntOption(552)));
        }
        if (this.mEngineConfig.getIntOption(953) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_QUERY_WIN, Integer.valueOf(this.mEngineConfig.getIntOption(953)));
        }
        if (this.mEngineConfig.getIntOption(955) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MEDIACODEC_ASYNC, Integer.valueOf(this.mEngineConfig.getIntOption(955)));
        }
        if (this.mEngineConfig.getIntOption(587) == 1 && this.mEngineConfig.getIntOption(588) == 1) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_FORCE_DISABLE_OES_RENDER, 1);
        }
        if (this.mEngineConfig.getIntOption(591) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_CPPh266CODEC_OPT, 1);
        }
        if (this.mEngineConfig.getIntOption(683) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_AUDIOMEM_INTERGRATION, 1);
        }
        if (this.mEngineConfig.getIntOption(685) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_BUFFERING_LOWERCAPACITY, 1);
        }
        if (this.mEngineConfig.getIntOption(686) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_DOWNGRADE_ASYNCCODEC, 1);
        }
        if (this.mEngineConfig.getIntOption(687) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_MEDIACODEC_SYNC_CLOSE, 1);
        }
        if (this.mEngineConfig.getIntOption(688) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_SEEK_BUFFERING, 1);
        }
        if (this.mEngineConfig.getIntOption(1100) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ASYNC_SET_SURFACE, 1);
        }
        if (this.mEngineConfig.getIntOption(0) > 0) {
            this.mLogger.addFeature("cache", Integer.valueOf(this.mEngineConfig.getIntOption(0)));
        }
        if (getConfigInt(42027, 0) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_OUT_THREAD_OPTIMIZE, 1);
        }
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel == null || !iVideoModel.getVideoRefBool(253)) {
            return;
        }
        this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MULTI_BITRATE_REFACTOR, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void _setPlayList2Abr(com.bytedance.vcloud.abrmodule.IABRModule r18, com.ss.ttvideoengine.TTVideoEngineMasterPlaylist r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            com.ss.ttvideoengine.TTVideoEngineMasterPlaylist$TTVideoEngineVariantStream[] r2 = r2.variantStreams
            if (r2 == 0) goto Ld3
            int r3 = r2.length
            if (r3 != 0) goto Lf
            goto Ld3
        Lf:
            android.util.SparseIntArray r3 = r0.mAverageKeyBitrates
            r3.clear()
            android.util.SparseIntArray r3 = r0.mPeakKeyBitrates
            r3.clear()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r2.length
            r7 = 0
            r8 = 0
        L27:
            if (r7 >= r5) goto Lb5
            r10 = r2[r7]
            if (r10 != 0) goto L31
        L2d:
            r15 = 0
            goto Lb1
        L31:
            com.bytedance.vcloud.abrmodule.ABRVideoStream r11 = new com.bytedance.vcloud.abrmodule.ABRVideoStream
            r11.<init>()
            int r12 = r10.averageBandwidth
            if (r12 <= 0) goto L2d
            int r13 = r10.bandwidth
            if (r13 > 0) goto L3f
            goto L2d
        L3f:
            android.util.SparseIntArray r14 = r0.mAverageKeyBitrates
            r14.put(r12, r13)
            android.util.SparseIntArray r12 = r0.mPeakKeyBitrates
            int r13 = r10.bandwidth
            int r14 = r10.averageBandwidth
            r12.put(r13, r14)
            int r12 = r10.averageBandwidth
            long r13 = (long) r12
            int r13 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r13 >= 0) goto L55
            long r8 = (long) r12
        L55:
            r11.setBandWidth(r12)
            java.lang.String r12 = r10.codecs
            r11.setCodec(r12)
            int r12 = r10.averageBandwidth
            r11.setRealBitrate(r12)
            java.lang.String r12 = r10.resolution
            int r12 = com.ss.ttvideoengine.utils.Utils.getWidthFormResolution(r12)
            java.lang.String r13 = r10.resolution
            int r13 = com.ss.ttvideoengine.utils.Utils.getHeightFormResolution(r13)
            if (r12 <= 0) goto L78
            if (r13 <= 0) goto L78
            r11.setWidth(r12)
            r11.setHeight(r13)
        L78:
            r3.add(r11)
            java.lang.String r11 = r0.logcatTag()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r15 = 0
            java.lang.String r6 = "[ABR] _setPlayList2Abr stream averageBandWidth:"
            r14.append(r6)
            int r6 = r10.averageBandwidth
            r14.append(r6)
            java.lang.String r6 = ", bandWidth:"
            r14.append(r6)
            int r6 = r10.bandwidth
            r14.append(r6)
            java.lang.String r6 = ", width:"
            r14.append(r6)
            r14.append(r12)
            java.lang.String r6 = ", height:"
            r14.append(r6)
            r14.append(r13)
            java.lang.String r6 = r14.toString()
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r11, r6)
        Lb1:
            int r7 = r7 + 1
            goto L27
        Lb5:
            r15 = 0
            r1.setMediaInfo(r3, r4)
            int r2 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r2 <= 0) goto Lcc
            r2 = 2
            r1.setLongOptionForKey(r2, r8)
            r2 = 12
            r1.setLongOptionForKey(r2, r8)
            r2 = 13
            r1.setLongOptionForKey(r2, r8)
        Lcc:
            r2 = 82
            int r3 = r0.mABREnableAggressivePortraitLowBit
            r1.setIntOptionForKey(r2, r3)
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._setPlayList2Abr(com.bytedance.vcloud.abrmodule.IABRModule, com.ss.ttvideoengine.TTVideoEngineMasterPlaylist):void");
    }

    public void _setSubInfoToMediaPlayer(String str) {
        this.mSubPathInfo = str;
        if (!TextUtils.isEmpty(str) && this.mEnableSubThread > 0) {
            _sendMdlSubtitleCacheMsg(this.mCurrentSubId);
            this.mMediaPlayer.setIntOption(618, this.mEnableSub);
            this.mMediaPlayer.setStringOption(617, this.mSubPathInfo);
            this.mLogger.setLongOption(83, System.currentTimeMillis());
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "sub option: " + this.mEnableSub + "sub thread: " + this.mEnableSubThread + " url:" + this.mSubPathInfo);
        }
    }

    private void _setSurfaceSync(final Surface surface, long j, boolean z) {
        if (surface == null) {
            this.mLastSetSurfaceNullTime = System.currentTimeMillis();
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            if (this.mLooperThread.sendEngineMessage(54, j, 0, 0, surface) || surface == null) {
                return;
            }
            this.mSetValidSurfaceTimeout = 1;
            return;
        }
        if (z) {
            EngineThreadPool.addExecuteTaskSync(new Runnable() { // from class: com.ss.ttvideoengine.O0oOOŲO0oOOࢲŲ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14947oOOoooOOoo._doSetSurface(surface);
                }
            }, j);
        } else {
            _doSetSurface(surface);
        }
    }

    private void _settingBufferProcessProto() {
        if (isInHousePlayer()) {
            BufferProcessCallback bufferProcessCallback = this.mBufferProcessCallback;
            if (bufferProcessCallback == null) {
                this.mMediaPlayer.setTraitObject(8, null);
            } else {
                bufferProcessCallback.setProtoName(this.mBufferProcessProtoName);
                this.mMediaPlayer.setTraitObject(8, new BufferProcessProto(this.mBufferProcessCallback));
            }
        }
    }

    private void _settingThirdPartyProtocol() {
        if (this.mFFmpegProtocol == null || !isInHousePlayer()) {
            return;
        }
        String stringOption = this.mMediaPlayer.getStringOption(1027);
        String protocolName = this.mFFmpegProtocol.getProtocolName();
        if (stringOption != null && !stringOption.equals(protocolName)) {
            this.mMediaPlayer.setLongOption(1026, this.mFFmpegProtocol.getURLProtocol());
        }
        this.mMediaPlayer.setLongOption(1028, this.mFFmpegProtocol.getAVDictionary());
    }

    private void _setupMediaCodec(MediaPlayer mediaPlayer) {
        TTVideoEngineLog.i(TAG, "start to setup mediacodec");
        if (!this.mEnableSetupMediaCodec) {
            TTVideoEngineLog.d(TAG, "disable setup mediacodec");
            return;
        }
        if (mediaPlayer == null) {
            TTVideoEngineLog.i(TAG, "async player is null");
            return;
        }
        if (this.mHardwareDecodeEnablePlayer2 <= 0) {
            TTVideoEngineLog.d(TAG, "not be hardware decoder");
            return;
        }
        if (getConfigInt(332, this.mUseCodecPool) <= 0) {
            TTVideoEngineLog.d(TAG, "codec pool is not used");
            return;
        }
        if (getConfigInt(1125, this.mCodecPoolVersion) != 2) {
            TTVideoEngineLog.d(TAG, "codec pool version is not 2.0");
            return;
        }
        mediaPlayer.setIntOption(59, 1);
        mediaPlayer.setIntOption(400, 1);
        mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODECPOOL_VERSION, 2);
        mediaPlayer.setIntOption(181, 1);
        mediaPlayer.setIntOption(182, this.mCodecId);
        mediaPlayer.setIntOption(88, getConfigInt(215, this.mMediaCodecRender));
        mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_FRC_LEVEL, this.mCodecFrcLevel));
        mediaPlayer.setIntOption(574, getConfigInt(578, this.mEnableVC1BlockList));
        mediaPlayer.setIntOption(575, getConfigInt(579, this.mEnableHChipAdaptiveWorkAround));
        mediaPlayer.setIntOption(576, getConfigInt(580, this.mEnableMChipSkipAdaptiveWorkAround));
        mediaPlayer.setIntOption(164, getConfigInt(572, this.mEnableMediaCodecRealtime));
        mediaPlayer.setIntOption(254, getConfigInt(333, this.mNeedAdaptiveWorkaround));
        mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_HWDROPFRAME_WHENVOISINDROPSTATE, getConfigInt(854, this.mEnableHWDropFrameWhenVOIsInDropState));
        mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_HWDROPFRAME_WHENAVOUTSYNCING, getConfigInt(855, this.mEnableHWDropFrameWhenAVOutSyncing));
        mediaPlayer.setIntOption(1072, getConfigInt(1210, this.mEnableMediaCodecFairMutex));
        if (getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_MC_MAX_HEIGHT, this.mMCMaxHeight) <= 0 || getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_MC_MAX_WIDTH, this.mMCMaxWidth) <= 0) {
            this.mEngineConfig.setIntOption(TTVideoEngineInterface.PLAYER_OPTION_MC_MAX_HEIGHT, MediaPlayer.MEDIA_PLAYER_OPTION_CERT_VERIFY_DETAIL);
            this.mEngineConfig.setIntOption(TTVideoEngineInterface.PLAYER_OPTION_MC_MAX_WIDTH, 1920);
        }
        mediaPlayer.setIntOption(1009, getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_MC_MAX_HEIGHT, this.mMCMaxHeight));
        mediaPlayer.setIntOption(1008, getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_MC_MAX_WIDTH, this.mMCMaxWidth));
        if (this.mMaxCodecNumsInPool != -1 || this.mEngineConfig.isKeySet(986)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MAX_CODEC_NUMS_IN_POOL, getConfigInt(986, this.mMaxCodecNumsInPool));
        }
        if (this.mDiscardCodecStrategy1 != -1 || this.mEngineConfig.isKeySet(1126)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DISCARD_CODEC_STRATEGY1, getConfigInt(1126, this.mDiscardCodecStrategy1));
        }
        if (this.mDiscardCodecStrategy2 != -1 || this.mEngineConfig.isKeySet(1127)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DISCARD_CODEC_STRATEGY2, getConfigInt(1127, this.mDiscardCodecStrategy2));
        }
        if (this.mCodecHistoryLength != -1 || this.mEngineConfig.isKeySet(1128)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODEC_HISTORY_LENGTH, getConfigInt(1128, this.mCodecHistoryLength));
        }
        if (this.mCodecMaxUsedCount != -1 || this.mEngineConfig.isKeySet(1129)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODEC_MAX_USED_COUNT, getConfigInt(1129, this.mCodecMaxUsedCount));
        }
        if (this.mDummySurfaceForbid != -1 || this.mEngineConfig.isKeySet(TTVideoEngineInterface.PLAYER_OPTION_DUMMYSURFACE_FORBID)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DUMMYSURFACE_FORBID, getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_DUMMYSURFACE_FORBID, this.mDummySurfaceForbid));
        }
        if (this.mSettingCodecName != -1 || this.mEngineConfig.isKeySet(956)) {
            mediaPlayer.setIntOption(1003, getConfigInt(956, this.mSettingCodecName));
            for (int i = 0; i < this.mPrivCodecName.size(); i++) {
                try {
                    mediaPlayer.setStringOption(1002, this.mPrivCodecName.get(i));
                } catch (IndexOutOfBoundsException unused) {
                    TTVideoEngineLog.w(TAG, "failed to set codec name");
                    mediaPlayer.setIntOption(1003, 0);
                }
            }
        }
        if (this.mMediaCodecAsyncModeEnable != -1 || this.mEngineConfig.isKeySet(955)) {
            mediaPlayer.setIntOption(1000, getConfigInt(955, this.mMediaCodecAsyncModeEnable));
        }
        if (this.mCodecFramesDrop != -1 || this.mEngineConfig.isKeySet(856)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_CODECFRAMESDROP, getConfigInt(856, this.mCodecFramesDrop));
        }
        if (this.mEnableMediaCodecDeathCheck != -1 || this.mEngineConfig.isKeySet(1111)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_MEDIA_CODEC_DEATH_CHECK, getConfigInt(1111, this.mEnableMediaCodecDeathCheck));
        }
        if (this.mMediaCodecDeathCheckInterval != -1 || this.mEngineConfig.isKeySet(1112)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_DEATH_CHECK_INTERVAL_MS, getConfigInt(1112, this.mMediaCodecDeathCheckInterval));
        }
        if (this.mMediaCodecDeathTimeout != -1 || this.mEngineConfig.isKeySet(1113)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_DEATH_TIMEOUT_MS, getConfigInt(1113, this.mMediaCodecDeathTimeout));
        }
        if (this.mEnableMediaCodecPipeline != -1 || this.mEngineConfig.isKeySet(1118)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_MEDIACODEC_PIPELINE_CTL, getConfigInt(1118, this.mEnableMediaCodecPipeline));
        }
        if (this.mFrameNumsInMediaCodec != -1 || this.mEngineConfig.isKeySet(1119)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FRAME_NUMS_IN_MEDIACODEC, getConfigInt(1119, this.mFrameNumsInMediaCodec));
        }
        if (this.mQueryAdaptivePlayback != -1 || this.mEngineConfig.isKeySet(998)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUERY_ADAPTIVE_PLAYBACK, getConfigInt(998, this.mQueryAdaptivePlayback));
        }
        int i2 = this.mUseQcomVpp;
        if (i2 == 1) {
            mediaPlayer.setIntOption(212, i2);
            mediaPlayer.setIntOption(213, this.mQcomVppLevel);
        }
        if (this.mEnableVideoCodecPixelAlign == 1 || this.mEngineConfig.isKeySet(339)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, getConfigInt(339, this.mEnableVideoCodecPixelAlign));
        }
        OptionHolder optionHolder = this.mOptionHolder;
        if (optionHolder != null) {
            mediaPlayer.setIntOption(TTVideoEngineInterface.PLAYER_OPTION_INT_ENABLE_MC_MONITOR, getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_INT_ENABLE_MC_MONITOR, optionHolder.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_INT_ENABLE_MC_MONITOR, 0)));
        }
        ((MediaPlayerWrapper) mediaPlayer).setupMediaCodec();
        this.mEnableSetupMediaCodec = false;
        TTVideoEngineLog.i(logcatTag(), "success to setup mediacodec");
    }

    private void _setupSubtitleInfo() {
        SubDesInfoModelProvider subDesInfoModelProvider;
        IVideoModel iVideoModel = this.mVideoModel;
        int i = 0;
        if (iVideoModel != null && iVideoModel.getSubInfoList() != null && this.mEnableSubThread > 0) {
            int size = this.mVideoModel.getSubInfoList().size();
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(logcatTag(), "subtitle num: " + size);
            }
            if (!TextUtils.isEmpty(getConfigString(546, this.mSubIds))) {
                String[] strArrSplit = getConfigString(546, this.mSubIds).split(",");
                if (TextUtils.isEmpty(this.mSubLanIds) || TextUtils.isEmpty(this.mSubVersions)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (com.ss.ttvideoengine.model.SubInfo subInfo : this.mVideoModel.getSubInfoList()) {
                        if (subInfo != null) {
                            for (String str : strArrSplit) {
                                if (!TextUtils.isEmpty(str) && str.equals(Integer.toString(subInfo.getValueInt(0)))) {
                                    arrayList.add(Integer.toString(subInfo.getValueInt(1)));
                                    arrayList2.add(subInfo.getValueStr(3));
                                }
                            }
                        }
                    }
                    this.mSubLanIds = TextUtils.join(",", arrayList);
                    this.mSubVersions = TextUtils.join(",", arrayList2);
                }
            }
            i = size;
        }
        TTVideoEngineLog.d(logcatTag(), "_setup subtitle info in");
        int i2 = this.mEnableSubThread;
        if (i2 <= 0 || (subDesInfoModelProvider = this.mSubDesInfoModel) == null) {
            if (i2 <= 0 || this.mHasFetchedSubtitle || i <= 0) {
                return;
            }
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.setSubEnableMdl(this.mIsSubtitleUsingMDL ? 1 : 0);
                this.mLogger.setSubType(1);
                this.mLogger.clearSubLoadInfos();
                this.mLogger.setSubtitleIdsCount(i);
                this.mLogger.setLongOption(200, System.currentTimeMillis());
            }
            TTVideoEngineLog.d(logcatTag(), "start fetch subtitle info");
            _fetchSubInfo();
            this.mHasFetchedSubtitle = true;
            return;
        }
        int iSubtitleCount = subDesInfoModelProvider.subtitleCount();
        if (iSubtitleCount <= 0) {
            return;
        }
        String strGenerateMDLProxySubDesInfo = this.mIsSubtitleUsingMDL ? SubDesInfoModel.generateMDLProxySubDesInfo(this.mVideoID, this.mSubDesInfoModel, this.mMDLCacheKeyGenerator) : this.mSubDesInfoModel.toString();
        if (TextUtils.isEmpty(strGenerateMDLProxySubDesInfo)) {
            return;
        }
        IVideoEventLogger iVideoEventLogger2 = this.mLogger;
        if (iVideoEventLogger2 != null) {
            iVideoEventLogger2.setSubEnableMdl(this.mIsSubtitleUsingMDL ? 1 : 0);
            this.mLogger.setSubType(2);
            this.mLogger.clearSubLoadInfos();
            this.mLogger.setSubtitleIdsCount(iSubtitleCount);
            this.mLogger.setLongOption(200, System.currentTimeMillis());
        }
        TTVideoEngineLog.d(logcatTag(), "using subtitle description info for setup subtitle");
        _setSubInfoToMediaPlayer(strGenerateMDLProxySubDesInfo);
    }

    private void _singleURLParseAndPlay(String str, Map<String, String> map) {
        this.mURLInfo.setHostURL(str);
        boolean z_isDashSource = _isDashSource(str);
        this.mIsDashSource = z_isDashSource;
        this.mDashEnabled = z_isDashSource;
        this.mEngineConfig.setIntOption(17, z_isDashSource ? 1 : 0);
        if (_usePlayerDNS(true) || this.mIsLocal) {
            _playInternal(str, map);
            return;
        }
        if (TTHelper.isIP(str)) {
            _playInternal(str, map);
            return;
        }
        if (str.indexOf(ProxyConfig.MATCH_HTTP) != 0) {
            _playInternal(str, map);
            return;
        }
        this.urlIPMap.put(this.mURLInfo.hostURL, new IpInfo("", "", getConfigInt(18, this.mUseDNSCache ? 1 : 0), getConfigInt(403, this.mIsUseServerDns ? 1 : 0), "single"));
        this.mURLs = new String[]{str};
        _updateVU();
        _parseDNS(str);
    }

    public void _startMasterM3u8ABRModule(TTVideoEngineMasterPlaylist tTVideoEngineMasterPlaylist) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(601, 0, 0, tTVideoEngineMasterPlaylist);
        } else {
            _doStartMasterM3u8ABRModule(tTVideoEngineMasterPlaylist);
        }
    }

    private void _stop(boolean z, int i) {
        IPlayDurationManager iPlayDurationManager;
        IPlayDurationManager iPlayDurationManager2;
        IPlayDurationManager iPlayDurationManager3;
        if (getConfigInt(982, this.mPlayDurationExcludePlayerMethod ? 1 : 0) == 1 && (iPlayDurationManager3 = this.mPlayDuration) != null) {
            iPlayDurationManager3.stop();
        }
        resetTexture();
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer == null) {
            mediaPlayer = this.mMediaPlayer;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "_stop, mState:" + this.mState + ", this:" + this);
        }
        int i2 = this.mState;
        if (i2 == 0) {
            this.mUserStopped = true;
        } else if (i2 == 1) {
            this.mUserStopped = true;
            VideoInfoFetcher videoInfoFetcher = this.mFetcher;
            if (videoInfoFetcher != null) {
                videoInfoFetcher.cancel();
            }
        } else if (i2 == 2) {
            this.mUserStopped = true;
            DNSParser dNSParser = this.mDNSParser;
            if (dNSParser != null) {
                dNSParser.cancel();
            }
        } else if (i2 == 3) {
            this.mUserStopped = true;
        } else if (i2 == 4) {
            this.mUserStopped = true;
            VideoInfoFetcher videoInfoFetcher2 = this.mFetcher;
            if (videoInfoFetcher2 != null) {
                videoInfoFetcher2.cancel();
            }
            DNSParser dNSParser2 = this.mDNSParser;
            if (dNSParser2 != null) {
                dNSParser2.cancel();
            }
        }
        _updateLogger();
        if (mediaPlayer != null && z && (mediaPlayer.getPlayerType() != 0 || (mediaPlayer.getPlayerType() == 0 && this.mPrepared))) {
            mediaPlayer.stop();
        }
        if (getConfigInt(982, this.mPlayDurationExcludePlayerMethod ? 1 : 0) != 1 && (iPlayDurationManager2 = this.mPlayDuration) != null) {
            iPlayDurationManager2.stop();
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
        IntertrustDrmHelper intertrustDrmHelper = this.mIntertrustDrmHelper;
        if (intertrustDrmHelper != null) {
            intertrustDrmHelper.stop();
        }
        if (this.mLogger != null) {
            if (mediaPlayer != null) {
                int currentPosition = mediaPlayer.getCurrentPosition();
                _updateCurrentPlaybackPosition(currentPosition, false);
                this.mLogger.curPlayBackTime(currentPosition);
                if (this.mState == 3) {
                    this.mLogger.setHijackCode(mediaPlayer.getIntOption(204, -1));
                }
            }
            if (this.mPlaybackState != 0 && (iPlayDurationManager = this.mPlayDuration) != null) {
                this.mLogger.addWatchedDuration(iPlayDurationManager.getPlayedDuration());
            }
            this.mLogger.stop(i);
        }
        updatePlaybackState(0);
        this.mHasFirstFrameShown = false;
        this.mHasFetchedSubtitle = false;
        this.mRenderStartTime = -1L;
        this.mPlayStartTime = -1L;
        this.mHasAudioFirstFrameShown = false;
        this.mPlayTime = 0L;
        this.mDecodedVideoFirstFrame = false;
        this.mPlayerFirstFrame = false;
        this.mTextureFirstFrame = false;
        this.mSeeking = false;
        if (i != 6) {
            TTVideoEngineSurfaceCallback tTVideoEngineSurfaceCallback = this.mSurfaceCallback;
            if (tTVideoEngineSurfaceCallback != null) {
                SurfaceHolder surfaceHolder = this.mSurfaceHolder;
                if (surfaceHolder != null) {
                    surfaceHolder.removeCallback(tTVideoEngineSurfaceCallback);
                }
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(logcatTag(), "remove surface callback:" + this.mSurfaceCallback);
                }
                this.mSurfaceCallback.reset();
                this.mSurfaceCallback = null;
            }
            this.mSkipStartWhenPrepared = false;
            this.mEngineConfig.remove(681);
            _updateTextureState(3);
            _isEnableEffect(8, 0);
            this.mEnableTextureRenderNativeWindow = 0;
            this.mEnableFrameCallbackInRenderThread = 0;
        }
        this.mAverageKeyBitrates.clear();
        this.mPeakKeyBitrates.clear();
    }

    private void _streamChanged(int i) {
        int intOption;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "stream " + i + " changed, state:" + this.mPlaybackState + ", mPrepared:" + (this.mPrepared ? 1 : 0) + ", mLoadState:" + this.mLoadState);
        }
        if (this.mSeeking) {
            this.mSeeking = false;
            this.mSeekingStartTime = 0L;
        }
        PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (getConfigInt(664, this.mEnableDebugUINotify) != 0 && playerEventListener != null && this.mMediaPlayer != null) {
            if (i == 0) {
                playerEventListener.onVideoInputFormatChanged(getVideoFormatInfo());
            } else if (i == 1) {
                playerEventListener.onAudioInputFormatChanged(getVideoFormatInfo());
            }
        }
        if (i == 0 && !this.mDecodedVideoFirstFrame) {
            this.mDecodedVideoFirstFrame = true;
        }
        if (!this.mPrepared || this.mPlaybackState == 0 || this.mLoadState == 0) {
            return;
        }
        notifyStreamChanged(i);
        if (i != 0 || this.mMediaPlayer == null || this.mTextureSurface == null) {
            return;
        }
        if ((getConfigInt(4009, this.mTextureRenderForbidReuseVideoSurfaceTexture) > 0 || getConfigInt(4010, this.mTextureRenderForbidForbidReuseTexture) > 0) && (intOption = this.mMediaPlayer.getIntOption(157, -1)) > 0) {
            if (getConfigInt(4009, this.mTextureRenderForbidReuseVideoSurfaceTexture) > 0) {
                this.mTextureSurface.setIntOption(116, intOption != 2 ? 1 : 0);
            }
            if (getConfigInt(4010, this.mTextureRenderForbidForbidReuseTexture) > 0) {
                this.mTextureSurface.setIntOption(117, intOption != 2 ? 1 : 0);
            }
        }
    }

    private void _syncPlayInfoToMdl() {
        long jMax;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            if (isPcdnNeedPlayInfo() || DataLoaderHelper.getDataLoader().isNeedPlayInfo()) {
                if (this.mIsPlayComplete || this.mErrorEnd) {
                    TTVideoEngineLog.d(logcatTag(), "_syncPlayInfoToMdl complete");
                    return;
                }
                long longOption = mediaPlayer.getLongOption(73, -1L);
                long longOption2 = mediaPlayer.getLongOption(72, -1L);
                int intOption = mediaPlayer.getIntOption(62, 0);
                int intOption2 = mediaPlayer.getIntOption(61, 0);
                if (intOption == 1 && intOption2 == 1) {
                    jMax = Math.max(0L, Math.min(longOption, longOption2));
                } else if (intOption2 == 1) {
                    jMax = Math.max(0L, longOption);
                } else if (intOption != 1) {
                    return;
                } else {
                    jMax = Math.max(0L, longOption2);
                }
                setPlayInfo(5, jMax);
            }
        }
    }

    private void _tryNextURL(Error error) throws NumberFormatException {
        Integer num;
        Map<Resolution, Integer> map = this.urlIndexMap;
        if (map == null || (num = map.get(this.currentResolution)) == null) {
            return;
        }
        this.urlIndexMap.put(this.currentResolution, Integer.valueOf(num.intValue() + 1));
        _parseIPAddress(this.mVideoModel, error);
    }

    private void _tryRegisterMdlHandle(MediaPlayer mediaPlayer) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "_tryRegisterMdlHandle, player type:" + mediaPlayer.getPlayerType());
        }
        if ((mHasRegisterMdlProto || mediaPlayer.getPlayerType() != 1) && (getConfigInt(ITTVideoEngineInternal.PLAYER_OPTION_EXO_ENABLE_NATIVE_MDL, this.mExoEnableNativeMdl ? 1 : 0) == 0 || mHasRegisterMdlProtoForExo || mediaPlayer.getPlayerType() != 5)) {
            return;
        }
        long longValue = DataLoaderHelper.getDataLoader().getLongValue(1003);
        if (longValue != -1) {
            DataLoaderHelper.getDataLoader().setIntValue(1004, (int) mediaPlayer.setLongOption(500, longValue));
            mHasRegisterMdlProto = mediaPlayer.getPlayerType() == 1;
            mHasRegisterMdlProtoForExo = mediaPlayer.getPlayerType() == 5;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "get handle: " + longValue);
        }
    }

    private void _updateCurrentPlaybackPosition(int i, boolean z) {
        if (getConfigInt(602, this.mPosUpdateInterval) <= 0 || this.mCurPosition == i || i < 0) {
            return;
        }
        this.mCurPosition = i;
        ListenerCompact listenerCompact = this.mListenerCompact;
        if (!z || listenerCompact == null) {
            return;
        }
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(425, i, 0, null);
        } else {
            listenerCompact.onCurrentPlaybackTimeUpdate(this.mEngineWrapper, i);
        }
    }

    private void _updateEffectLog() {
        if (this.mTextureSurface != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Integer num : this.effectTypeSet) {
                float floatOption = this.mTextureSurface.getFloatOption(124, num.intValue());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("type", num);
                linkedHashMap.put("avrtime", Float.valueOf(floatOption));
                arrayList.add(linkedHashMap.toString());
                int intOption = this.mTextureSurface.getIntOption(126, num.intValue());
                if (intOption > 0) {
                    String stringOption = this.mTextureSurface.getStringOption(127, num.intValue());
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("type", num);
                    linkedHashMap2.put("errc", Integer.valueOf(intOption));
                    linkedHashMap2.put("errmsg", stringOption);
                    arrayList2.add(linkedHashMap2.toString());
                }
            }
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.setFloatOption(162, this.mTextureSurface.getFloatOption(120));
                this.mLogger.setStringOption(163, arrayList.toString());
                this.mLogger.setFloatOption(164, this.mTextureSurface.getFloatOption(125));
                if (!arrayList2.isEmpty()) {
                    this.mLogger.setStringOption(165, arrayList2.toString());
                }
                float floatOption2 = this.mTextureSurface.getFloatOption(131);
                float floatOption3 = this.mTextureSurface.getFloatOption(132);
                this.mLogger.setFloatOption(167, floatOption2);
                this.mLogger.setFloatOption(166, floatOption3);
            }
        }
    }

    private void _updateLogTime() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (this.mLogger == null || mediaPlayer == null || this.mHasFirstFrameShown) {
            return;
        }
        if (getConfigInt(1301, this.mMaskEnableDataloader) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MASK_ENABLE_DATALOADER, Integer.valueOf(getConfigInt(1301, this.mMaskEnableDataloader)));
        }
        this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_CHANGE_REC_BUFFER_SPEED, Integer.valueOf(getConfigInt(990, this.mChangeRecBufferSpeed)));
        this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_REUSE_CODEC_FROM_POOL, Integer.valueOf(mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODEC_FROM_POOL, -1)));
        this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MC_MONITOR, Integer.valueOf(getConfigInt(1111, this.mEnableMediaCodecDeathCheck)));
        this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_CREATE_AUDIO_TRACK_EARLY, Integer.valueOf(getConfigInt(1110, this.mCreateAudioTrackEarly)));
        long longOption = mediaPlayer.getLongOption(68, -1L);
        this.mLogger.setDNSParseTime(longOption, 1);
        this.mLogger.setTranConnectTime(mediaPlayer.getLongOption(69, -1L));
        this.mLogger.setTranFirstPacketTime(mediaPlayer.getLongOption(70, -1L));
        this.mLogger.setAudioDNSParseTime(mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, -1L), 1);
        this.mLogger.setAudioTranConnectTime(mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TRAN_CONNECT_TIME, -1L));
        this.mLogger.setAudioTranFirstPacketTime(mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_PACKET_TIME, -1L));
        this.mLogger.setReceiveFirstVideoFrameTime(mediaPlayer.getLongOption(75, -1L));
        this.mLogger.setReceiveFirstAudioFrameTime(mediaPlayer.getLongOption(76, -1L));
        this.mLogger.setDecodeFirstVideoFrameTime(mediaPlayer.getLongOption(77, -1L));
        this.mLogger.setDecodeFirstAudioFrameTime(mediaPlayer.getLongOption(78, -1L));
        this.mLogger.setPlayerHostAddr(mediaPlayer.getStringOption(71));
        this.mLogger.deviceStartTime(1, mediaPlayer.getLongOption(156, -1L));
        this.mLogger.deviceStartTime(0, mediaPlayer.getLongOption(155, -1L));
        this.mLogger.devicedOpenedTime(1, mediaPlayer.getLongOption(163, -1L));
        this.mLogger.devicedOpenedTime(0, mediaPlayer.getLongOption(162, -1L));
        long longOption2 = mediaPlayer.getLongOption(210, -1L);
        this.mLogger.setFirstPlayerFirstFrameTime(longOption2);
        if (longOption > 0) {
            this.mLogger.setDNSEndTime(longOption);
        }
        long longOption3 = mediaPlayer.getLongOption(622, -1L);
        if (longOption3 > 0) {
            this.mLogger.setDNSStartTime(longOption3, 1);
        }
        long longOption4 = mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DNS_START_TIME, -1L);
        if (longOption4 > 0) {
            this.mLogger.setLongOption(66, longOption4);
        }
        this.mLogger.setLongOption(67, mediaPlayer.getLongOption(620, -1L));
        this.mLogger.setLongOption(68, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AVFORMAT_OPEN_TIME, -1L));
        this.mLogger.setLongOption(78, mediaPlayer.getLongOption(621, -1L));
        this.mLogger.setLongOption(69, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, -1L));
        this.mLogger.setLongOption(70, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_DEC_CREATE_TIME, -1L));
        this.mLogger.setLongOption(71, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_OUTLET_CREATE_TIME, -1L));
        this.mLogger.setLongOption(72, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME, -1L));
        this.mLogger.setLongOption(73, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_START_TIME, -1L));
        this.mLogger.setLongOption(74, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OPENED_TIME, -1L));
        this.mLogger.setLongOption(75, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME, -1L));
        this.mLogger.setLongOption(76, longOption2);
        this.mLogger.setLongOption(77, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_REND_FIRST_FRAME_TIME, -1L));
        this.mLogger.setLongOption(87, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_RES_FINSIH_TIME, -1L));
        this.mLogger.setLongOption(88, mediaPlayer.getLongOption(307, -1L));
        this.mLogger.setWidevineDrmOpenTime(mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_WIDEVINEDRM_OPEN_TIME, 0L));
        this.mLogger.setWidevineDrmOpenedTime(mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_WIDEVINEDRM_OPENED_TIME, 0L));
        this.mLogger.setWidevineDrmGetLicenseStartTime(mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_WIDEVINEDRM_GETLICENSE_START_TIME, 0L));
        this.mLogger.setWidevineDrmGetLicenseEndTime(mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_WIDEVINEDRM_GETLICENSE_END_TIME, 0L));
        this.mLogger.setLongOption(120, mediaPlayer.getLongOption(583, -1L));
        this.mLogger.setLongOption(121, mediaPlayer.getLongOption(588, -1L));
        this.mLogger.setLongOption(122, mediaPlayer.getLongOption(584, -1L));
        this.mLogger.setLongOption(123, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TRANS_OPEN_START_TIME, -1L));
        this.mLogger.setLongOption(124, mediaPlayer.getLongOption(585, -1L));
        this.mLogger.setLongOption(125, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SOCKET_CREATE_SUCCESS_TIME, -1L));
    }

    private void _updateLogger() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            if (mediaPlayer != null) {
                iVideoEventLogger.curVideoOutputFps(mediaPlayer.getFloatOption(150, -1.0f));
                this.mLogger.containerFps(mediaPlayer.getFloatOption(151, -1.0f));
                this.mLogger.curVideoDecoderFps(mediaPlayer.getIntOption(186, -1));
                this.mLogger.clockDiff(mediaPlayer.getLongOption(152, -1L));
                this.mLogger.dropCount(mediaPlayer.getIntOption(153, -1));
                this.mLogger.enableSharp(mediaPlayer.getIntOption(189, -1));
                this.mLogger.curVideoDecodeError(mediaPlayer.getIntOption(221, -1));
                this.mLogger.curAudioDecodeError(mediaPlayer.getIntOption(222, -1));
                this.mLogger.curVideoRenderError(mediaPlayer.getIntOption(245, -1));
                this.mLogger.setWidevineDrmError(mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_WIDEVINE_DRM_ERROR, -1));
                if (this.mHardwareDecodeEnablePlayer2 > 0) {
                    this.mLogger.hwCodecName(mediaPlayer.getStringOption(187));
                    this.mLogger.hwCodecException(mediaPlayer.getIntOption(188, -1));
                }
                if (this.mPlaybackState != 0) {
                    this.mLogger.setAudioBufferLength(mediaPlayer.getLongOption(73, -1L));
                    this.mLogger.setVideoBufferLength(mediaPlayer.getLongOption(72, -1L));
                }
                this.mLogger.setTextureRenderError(this.mTextureRenderErrorMsg);
                this.mLogger.setLongOption(21, mediaPlayer.getLongOption(171, -1L));
                this.mLogger.setLongOption(56, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RATE, -1L));
                this.mLogger.setLongOption(82, mediaPlayer.getLongOption(850, -1L));
                this.mLogger.setLongOption(84, mediaPlayer.getLongOption(851, -1L));
                this.mLogger.setLongOption(85, mediaPlayer.getLongOption(852, -1L));
                int intOption = mediaPlayer.getIntOption(62, -1);
                int intOption2 = mediaPlayer.getIntOption(61, -1);
                if (intOption == 0) {
                    this.mLogger.setIntOption(12, 1);
                } else {
                    this.mLogger.setIntOption(12, 0);
                }
                if (intOption2 == 0) {
                    this.mLogger.setIntOption(13, 1);
                } else {
                    this.mLogger.setIntOption(13, 0);
                }
                this.mLogger.setIntOption(89, mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_TRC, -1));
                _updateLogTime();
                HashMap map = new HashMap();
                map.put("abrv", this.mAbrVer);
                ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
                if (iSpeedPredictor != null) {
                    this.mNetVer = iSpeedPredictor.getVersion();
                }
                map.put("netv", this.mNetVer);
                map.put("used", Integer.valueOf(this.mABRUsed ? 1 : 0));
                map.put("pcnt", Integer.valueOf(mediaPlayer.getIntOption(179, 0)));
                map.put("scnt", Integer.valueOf(mediaPlayer.getIntOption(173, 0)));
                map.put("apbr", Integer.valueOf(mediaPlayer.getIntOption(174, 0)));
                map.put("apsp", Float.valueOf(mediaPlayer.getFloatOption(175, 0.0f)));
                map.put("adbr", Integer.valueOf(mediaPlayer.getIntOption(610, 0)));
                TTTestSpeedListener tTTestSpeedListener = this.mTTSpeedListener;
                map.put("npad", Float.valueOf(tTTestSpeedListener == null ? 0.0f : tTTestSpeedListener.mAverageDownloadSpeed));
                TTTestSpeedListener tTTestSpeedListener2 = this.mTTSpeedListener;
                map.put("npap", Float.valueOf(tTTestSpeedListener2 == null ? 0.0f : tTTestSpeedListener2.mAveragePredictSpeed));
                map.put("adob", Integer.valueOf(mediaPlayer.getIntOption(615, 0)));
                map.put("aplb", Integer.valueOf(mediaPlayer.getIntOption(614, 0)));
                map.put("avbl", Float.valueOf(mediaPlayer.getFloatOption(616, 0.0f)));
                map.put("iast", Integer.valueOf(this.mStandAlongAbrStartUp));
                map.put("acsm", Integer.valueOf(this.mStartupSwitchCSModel));
                map.put("stbr", Long.valueOf(this.mStartUpBitrate));
                map.put("uebr", Long.valueOf(this.mUserExpectedBitrate));
                map.put("stre", this.mStartUpResolution);
                map.put("dgbt", Long.valueOf(this.mDowngradeBitrate));
                if (TTVideoEngine.sBuryDataOptimizeV2 == 0 || this.mABRUsed || this.mStandAlongAbrStartUp > 0) {
                    this.mLogger.setAbrInfo(map);
                }
                if (this.mABRUsed || this.mStandAlongAbrStartUp > 0 || getConfigInt(583, this.mGearStrategyEnabled) > 0) {
                    HashMap map2 = new HashMap();
                    map2.put(m.oo, Integer.valueOf(TTVideoEngine.sABRAlgorithmType));
                    map2.put("sptp", Integer.valueOf(TTVideoEngine.sNetSpeedAbrPredictType));
                    map2.put("astp", Integer.valueOf(this.mStartupModel));
                    map2.put("mcbr", Long.valueOf(this.mMaxCacheBitrate));
                    map2.put("stsp", Float.valueOf(this.mAbrStartUpSpeed));
                    map2.put("spsp", Float.valueOf(this.mAbrStartUpPredictSpeed));
                    map2.put("sasp", Float.valueOf(this.mAbrStartUpAverageSpeed));
                    map2.put("stfs", Long.valueOf(this.mAbrStartupBitrateBeforeFitScreen));
                    map2.put("suqs", Float.valueOf(this.mAbrUserQualitySensitivity));
                    map2.put("suef", Integer.valueOf(this.mAbrUserEnterFullScreen));
                    map2.put("srif", this.mAbrSrInfo);
                    map2.put("stif", this.mAbrStartupInfo);
                    IABRModule iABRModule = this.mABRModule;
                    if (iABRModule != null) {
                        map2.put("abif", iABRModule.getStringOption(81, ""));
                    }
                    ArrayList arrayList = new ArrayList();
                    IVideoModel iVideoModel = this.mVideoModel;
                    if (iVideoModel != null) {
                        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
                        if (videoInfoList == null) {
                            videoInfoList = Collections.EMPTY_LIST;
                        }
                        for (VideoInfo videoInfo : videoInfoList) {
                            if (videoInfo != null) {
                                HashMap map3 = new HashMap();
                                map3.put("br", Integer.valueOf(videoInfo.getValueInt(3)));
                                String valueStr = videoInfo.getValueStr(32);
                                if (TextUtils.isEmpty(valueStr)) {
                                    map3.put("def", _resolutionToString(videoInfo.getResolution()));
                                } else {
                                    map3.put("def", valueStr);
                                }
                                arrayList.add(map3);
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        map2.put("brs", arrayList.toArray());
                    }
                    this.mLogger.setAbrGeneralInfo(map2);
                }
            }
            Map<String, String> map4 = this.mSelectBitrateResult;
            if (map4 != null && TTVideoEngine.sEnableSelectResultReport == 1) {
                this.mLogger.setSelectResult(map4);
            }
            this.mLogger.setIntOption(11, this.mRadioModeEnable);
            this.mLogger.setIntOption(79, isplaybackUsedSR() ? 1 : 0);
            this.mLogger.setIntOption(80, this.mReadCacheMode);
            this.mLogger.setIntOption(81, this.mAutoRangeOffset);
            this.mLogger.setIntOption(133, this.mEnableSRStrategy ? 1 : 0);
            SRStrategy sRStrategy = this.mSRStrategy;
            sRStrategy.setStrategyInfo("ss", Integer.valueOf(sRStrategy.getSRStatus()));
            this.mSRStrategy.setStrategyInfo(SRStrategy.KEY_ENABLE_SR_STRATEGY, Integer.valueOf(this.mEnableSRStrategy ? 1 : 0));
            this.mSRStrategy.setStrategyInfo(SRStrategy.KEY_ENABLE_ABR_SR, Integer.valueOf(getConfigInt(571, this.mABRWithSR)));
            SRStrategy sRStrategy2 = this.mSRStrategy;
            Resolution resolution = this.currentResolution;
            sRStrategy2.setStrategyInfo(SRStrategy.KEY_CURRENT_RESOLUTION, Integer.valueOf(resolution != null ? resolution.getIndex() : -1));
            SRStrategy sRStrategy3 = this.mSRStrategy;
            String str = this.mCurrentQualityDesc;
            if (str == null) {
                str = "";
            }
            sRStrategy3.setStrategyInfo(SRStrategy.KEY_CURRENT_QUALITY_DESC, str);
            SRStrategy sRStrategy4 = this.mSRStrategy;
            Resolution resolution2 = this.mResolutionBeforeDowngrade;
            sRStrategy4.setStrategyInfo(SRStrategy.KEY_ORIGIN_RESOLUTION, Integer.valueOf(resolution2 != null ? resolution2.getIndex() : -1));
            SRStrategy sRStrategy5 = this.mSRStrategy;
            String str2 = this.mQualityDescBeforeDowngrade;
            sRStrategy5.setStrategyInfo(SRStrategy.KEY_ORIGIN_QUALITY_DESC, str2 != null ? str2 : "");
            if (TTVideoEngine.sBuryDataOptimizeV2 == 0) {
                this.mLogger.setSRStrategyInfo(this.mSRStrategy);
                this.mLogger.setGearStrategyEvent(this.mGearStrategyEvent);
            } else {
                if (this.mEnableSRStrategy) {
                    this.mLogger.setSRStrategyInfo(this.mSRStrategy);
                }
                int configInt = getConfigInt(583, this.mGearStrategyEnabled);
                if ((this.mEnableABR == 0 && configInt == 0 && this.mStandAlongAbrStartUp > 0) || configInt > 0) {
                    this.mLogger.setGearStrategyEvent(this.mGearStrategyEvent);
                }
            }
            this.mSourceRefreshStrategy.recordLog();
        }
        _updateEffectLog();
    }

    private void _updateTextureState(int i) {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(1, i);
        }
    }

    private void _updateVU() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, IpInfo> entry : this.urlIPMap.entrySet()) {
            String key = entry.getKey();
            IpInfo value = entry.getValue();
            if (key != null && value != null) {
                HashMap map = new HashMap();
                map.put("url", key);
                map.put(DNSParser.DNS_RESULT_IP, value.ip);
                map.put("dns", value.dns);
                map.put("dns_cache_open", Integer.valueOf(value.isDNSCacheOpen));
                map.put("server_dns_open", Integer.valueOf(value.isServerDNSOpen));
                map.put("url_desc", value.urlDesc);
                if (this.mIsDirectURL && !TextUtils.isEmpty(this.mGroupID)) {
                    map.put("gid", this.mGroupID);
                }
                arrayList.add(map);
            }
        }
        if (this.mIsDirectURL) {
            return;
        }
        this.mLogger.setVUArray(arrayList);
    }

    private boolean _usePlayerDNS(boolean z) {
        IVideoEventLogger iVideoEventLogger;
        int configInt = getConfigInt(110, this.mIsUsePlayerDNS);
        if ((configInt == 1 || z) && (iVideoEventLogger = this.mLogger) != null) {
            iVideoEventLogger.setStringOption(86, IVideoEventLogger.LOGGER_DNS_TYPE_LOCAL);
        }
        if (configInt == 1) {
            return true;
        }
        if (configInt == 0) {
            return false;
        }
        return z;
    }

    private boolean _validateVideo() {
        if (this.mPlayAPIVersion >= 2) {
            return true;
        }
        try {
            String videoRefStr = this.mVideoModel.getVideoRefStr(105);
            if ((TextUtils.isEmpty(videoRefStr) || "0".equals(videoRefStr) || isOSPlayer()) ? false : !this.mVideoID.equals(_getCommentInfo().get("vid"))) {
                this.mLogger.validateVideoMetaInfoFail(new Error(Error.VideoOwnPlayer, Error.VideoValiateFail, "header meta validate failed"));
            }
            return true;
        } catch (NullPointerException unused) {
            TTVideoEngineLog.e(logcatTag(), "fetcher video model null");
            return true;
        }
    }

    private void _videoBitrateChanged(int i) {
        Resolution resolution = Resolution.Undefine;
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null && iVideoModel.hasData()) {
            Resolution[] allResolutions = Resolution.getAllResolutions();
            int i2 = 0;
            while (true) {
                if (i2 < allResolutions.length) {
                    VideoInfo videoInfo = this.mVideoModel.getVideoInfo(allResolutions[i2], VideoRef.TYPE_VIDEO, (Map<Integer, String>) null);
                    if (videoInfo != null && videoInfo.getValueInt(3) == i) {
                        resolution = allResolutions[i2];
                        this.lastResolution = this.currentResolution;
                        this.currentBitrate = i;
                        this.currentResolution = resolution;
                        this.mCurrentQualityDesc = videoInfo.getValueStr(32);
                        _logFirstResolution(this.currentResolution);
                        this.mLogger.configResolution(_resolutionToString(this.currentResolution), _resolutionToString(this.lastResolution));
                        this.mLogger.setCurrentQualityDesc(this.mCurrentQualityDesc);
                        break;
                    }
                    i2++;
                } else {
                    break;
                }
            }
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "video bitrate changed:" + i + ", resoluton:" + resolution.toString(VideoRef.TYPE_VIDEO));
        }
        if (this.mPlaybackState == 2 && this.mSeamSwitchingResolution) {
            this.mSeamSwitchingResolution = false;
            changeResolutionSwitchingState(false);
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.switchResolutionEnd(true);
            }
        } else {
            if (this.mResolutionSwitching) {
                this.mLogger.switchResolutionEnd(false);
            }
            changeResolutionSwitchingState(false);
        }
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(417, i, 0, resolution);
        } else {
            this.mListenerCompact.onVideoStreamBitrateChanged(resolution, i);
        }
        if (this.mEnableABR == 1 || this.mEnableHlsABR == 1) {
            this.mLogger.abrEventEnd(i);
        }
    }

    private VideoInfo _videoInfoForResolution(Resolution resolution, int i, Map<Integer, String> map) {
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel == null || !iVideoModel.hasData()) {
            return null;
        }
        VideoInfo videoInfo = this.mVideoModel.getVideoInfo(resolution, i, map, true);
        if (videoInfo != null) {
            int videoRefInt = this.mVideoModel.getVideoRefInt(7);
            if (videoRefInt == VideoRef.TYPE_AUDIO && videoInfo.getMediatype() == VideoRef.TYPE_AUDIO) {
                this.currentResolution = videoInfo.getResolution();
                this.mCurrentQualityDesc = videoInfo.getValueStr(32);
            } else if (videoRefInt == VideoRef.TYPE_VIDEO && videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                this.currentResolution = videoInfo.getResolution();
                this.mCurrentQualityDesc = videoInfo.getValueStr(32);
            }
            this.mLogger.setCurrentQualityDesc(this.mCurrentQualityDesc);
            this.mLogger.configResolution(_resolutionToString(this.currentResolution), "");
        }
        return videoInfo;
    }

    private void _videoRenderStartNotify() {
        MediaPlayer mediaPlayer;
        PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (getConfigInt(664, this.mEnableDebugUINotify) == 0 || (mediaPlayer = this.mMediaPlayer) == null || playerEventListener == null) {
            return;
        }
        playerEventListener.onVideoRenderOpened(mediaPlayer.getIntOption(139, -1), this.mMediaPlayer.getLongOption(155, -1L), this.mMediaPlayer.getLongOption(162, -1L));
    }

    public static /* synthetic */ int access$308(TTVideoEngineImpl tTVideoEngineImpl) {
        int i = tTVideoEngineImpl.mFrameCount;
        tTVideoEngineImpl.mFrameCount = i + 1;
        return i;
    }

    private void addCDNTuningHeader(Map<String, String> map) {
        if (map == null) {
            return;
        }
        CDNTuningParamManger cDNTuningParamManger = new CDNTuningParamManger();
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            VideoInfo videoInfo = iVideoModel.getVideoInfo(this.currentResolution);
            if (videoInfo != null) {
                cDNTuningParamManger.setBitrate(videoInfo.mBitrate);
                cDNTuningParamManger.setFormat(videoInfo.mVType);
            }
        } else {
            cDNTuningParamManger.setBitrate(this.mCustomBitrate);
            cDNTuningParamManger.setFormat(this.mFormat);
        }
        if (cDNTuningParamManger.isCdnTuningEnable()) {
            String param = cDNTuningParamManger.getParam();
            map.put(CDNTuningParamManger.CDN_PRAMS_HEADER_KEY, param);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(logcatTag(), "addCDNTuningHeader param=" + param);
            }
            this.mLogger.setCDNTuningParam(param);
        }
    }

    private String[] addMdlFlag(String[] strArr, String str) {
        if (getConfigInt(302, this.mForbidP2P) == 0) {
            return strArr;
        }
        for (int i = 0; i < strArr.length; i++) {
            if (!TextUtils.isEmpty(strArr[i])) {
                strArr[i] = TTHelper.appendQueryString(strArr[i], "p2p=0");
            }
        }
        return strArr;
    }

    private void changeResolutionSwitchingState(boolean z) {
        if (z) {
            this.mResolutionSwitching = true;
            this.mResolutionSwitchingStartTime = SystemClock.currentThreadTimeMillis();
        } else {
            this.mResolutionSwitching = false;
            this.mResolutionSwitchingStartTime = 0L;
        }
    }

    private int clearByErrcode(Error error, boolean z) {
        switch (error.code) {
            case Error.AVErrorInvalidData /* -1094995529 */:
            case MediaPlayer.MEDIA_PLAYER_INVALID_INPUT_DATA_ERROR /* -499985 */:
            case MediaPlayer.MEDIA_PLAYER_AUDIO_DECODER_WRITE_ERROR /* -499978 */:
            case MediaPlayer.MEDIA_PLAYER_VIDEO_DECODER_WRITE_ERROR /* -499977 */:
                if (getConfigInt(603, this.mEnableClearMDLCache) > 0) {
                    clearMdlCache();
                }
                return 11;
            case MediaPlayer.MEDIA_PLAYER_HIJACK_VID_ERROR /* -499972 */:
            case MediaPlayer.MEDIA_PLAYER_HIJACK_MEDIA_TYPE_ERROR /* -499970 */:
                return clearHijackIpCacheByErrcode(error, z);
            default:
                return 11;
        }
    }

    private int clearHijackIpCacheByErrcode(Error error, boolean z) {
        IVideoModel iVideoModel;
        if (getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_HIJACK_RETRY, this.mHijackRetry ? 1 : 0) != 1) {
            _notifyError(error);
            return 10;
        }
        this.mLogger.setHijackCode(error.code);
        int configInt = getConfigInt(424, this.mHijackRetryMainDNSType);
        int configInt2 = getConfigInt(425, this.mHijackRetryBackupDNSType);
        TTVideoEngine.setDNSType(configInt, configInt2);
        TTVideoEngine.removeCacheFile(this.mVideoModel);
        DataLoaderHelper.getDataLoader().clearNetinfoCache();
        DataLoaderHelper.getDataLoader().setIntValue(90, configInt);
        DataLoaderHelper.getDataLoader().setIntValue(91, configInt2);
        if (this.mHijackRetryCount != 0 || z || (iVideoModel = this.mVideoModel) == null || !iVideoModel.getVideoRefBool(106)) {
            this.mHijackRetryCount = 0;
            _notifyError(error);
            return 10;
        }
        this.mHijackRetryCount++;
        this.mRetryEnableHttps = true;
        return 2;
    }

    private int clearMdlCache() {
        for (String str : this.mFileHashs) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "clear mdl cache by filekey: " + str);
            }
            TTVideoEngine.forceRemoveCacheFile(str);
        }
        return 0;
    }

    private void createDefaultCacheFileDirectory() {
        if (mCreatCacheFileLock.tryLock()) {
            try {
                if (mIsFirstOpenEngine) {
                    mIsFirstOpenEngine = false;
                    String defaultCacheFileDirPath = getDefaultCacheFileDirPath();
                    File file = new File(defaultCacheFileDirPath);
                    if (!file.exists()) {
                        file.mkdirs();
                    } else if (file.list() != null) {
                        File file2 = new File(defaultCacheFileDirPath + "tem");
                        file.renameTo(file2);
                        file.mkdirs();
                        EngineThreadPool.addExecuteTask(new RecursionDeleteFileRunnable(file2));
                    }
                    EngineThreadPool.addExecuteTask(new DeleteBeforeDirFileRunnable(this.mContext.getApplicationContext()));
                }
            } catch (Throwable unused) {
            }
            mCreatCacheFileLock.unlock();
        }
    }

    private boolean deleteCacheFile() {
        String filePath = getFilePath();
        if (filePath == null || filePath.length() == 0) {
            return true;
        }
        File file = new File(filePath);
        try {
            if (file.isFile()) {
                return file.delete();
            }
            return false;
        } catch (Throwable th) {
            if (!TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                return false;
            }
            TTVideoEngineLog.d(th);
            return false;
        }
    }

    public void doForceDraw() {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "forceDraw " + this.mTextureSurface);
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(25, 1);
        }
    }

    private boolean doOpenSR(int i, int i2) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "[SRLog]doOpenSR open=" + i + " reason=" + i2 + " mTextureSurface=" + this.mTextureSurface + " mHasFirstFrameShown=" + this.mHasFirstFrameShown);
        }
        this.mTextureSrOpen = i;
        if (i == 0) {
            this.mSRNotUseReason = i2;
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface == null) {
            return false;
        }
        try {
            if (1 != i) {
                videoSurface.setSuperResolutionMode(i);
                return true;
            }
            if (!this.mHasFirstFrameShown) {
                return false;
            }
            videoSurface.setSuperResolutionMode(i);
            return true;
        } catch (Exception e) {
            if (!TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                return false;
            }
            TTVideoEngineLog.i(logcatTag(), "[SRLog]doOpenSR catch exception e=" + e);
            return false;
        }
    }

    public void doSetDisplayMode(View view, int i) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "setDisplayMode " + i);
        }
        _doSetIntOption(4, this.mUseEngineDisplayMode ? 1 : i);
        DisplayMode displayMode = this.mDisplayMode;
        if (displayMode != null) {
            displayMode.setDisplayView(view);
            displayMode.setDisplayMode(i);
            if (this.mFixSetDisplayModeSARBug && isPrepared()) {
                setDisplayVideoSize(getVideoWidth(), getVideoHeight());
            }
        }
    }

    public void doSetDrmLicenseAuthToken(String str) {
        String strBase64Decode = TTHelper.base64Decode(str);
        if (!TextUtils.isEmpty(strBase64Decode)) {
            try {
                this.mDrmLicenseAuthorization = new JSONObject(strBase64Decode).optString("GetThirdPartyDrmAuthToken");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        TTVideoEngineLog.d(logcatTag(), "setDrmLicenseAuthToken " + strBase64Decode);
    }

    public void doSetMirrorHorizontal(boolean z) {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface == null) {
            return;
        }
        this.mIsMirrorHorizontal = z;
        videoSurface.setIntOption(30, z ? 1 : 0);
    }

    public void doSetMirrorVertical(boolean z) {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface == null) {
            return;
        }
        this.mIsMirrorVertical = z;
        videoSurface.setIntOption(31, z ? 1 : 0);
    }

    public void doSetPlayAuthToken(String str) {
        String strOptString;
        String strBase64Decode = TTHelper.base64Decode(str);
        if (TextUtils.isEmpty(strBase64Decode)) {
            strOptString = "";
        } else {
            try {
                JSONObject jSONObject = new JSONObject(strBase64Decode);
                String strOptString2 = jSONObject.optString("GetPlayInfoToken");
                this.mAuthorization = strOptString2;
                if (TextUtils.isEmpty(strOptString2)) {
                    this.mAuthorization = strBase64Decode;
                }
                strOptString = jSONObject.optString("TokenVersion");
            } catch (JSONException e) {
                e.printStackTrace();
                this.mAuthorization = strBase64Decode;
            }
        }
        if (TextUtils.isEmpty(strOptString) || !strOptString.equals("V2")) {
            this.mPlayAPIVersion = 2;
        } else {
            this.mPlayAPIVersion = 4;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "setPlayAuthToken " + str + " version = " + this.mPlayAPIVersion);
        }
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setPlayAPIVersion(this.mPlayAPIVersion, str);
        }
    }

    public void doSetRotation(int i) {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface == null) {
            return;
        }
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            i = 0;
        }
        this.mRotation = i;
        videoSurface.setIntOption(29, i);
    }

    public void doSetStrategySource(StrategySource strategySource) {
        _ShutdownOldSource();
        try {
            this.mCodecStrategyAdapter.setStrategySource(strategySource);
        } catch (EngineException e) {
            e.printStackTrace();
        }
    }

    public void doSetUseEngineDisplayMode(boolean z) {
        this.mUseEngineDisplayMode = z;
        if (z) {
            if (this.mLayoutType != 1) {
                _doSetIntOption(4, 1);
            }
            DisplayMode displayMode = this.mDisplayMode;
            if (displayMode != null) {
                displayMode.setEnable(true);
            }
        }
    }

    private void fallbackOSPlayer() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null && mediaPlayer.getPlayerType() != 0) {
            this.mMediaPlayer.releaseAsync();
            this.mMediaPlayer = null;
        }
        MediaPlayer mediaPlayer2 = this.mAsyncPlayer;
        if (mediaPlayer2 != null && mediaPlayer2.getPlayerType() != 0) {
            this.mAsyncPlayer.releaseAsync();
            this.mAsyncPlayer = null;
        }
        TTVideoEngineLog.d(logcatTag(), "license invalid fallback to os player");
        this.mPlayerType = 2;
    }

    private void fetchSmartUrlInfo() {
        this.mState = 1;
        this.mIsFetchingInfo = true;
        TTVideoEngineLog.d(logcatTag(), "start to fetch smart url info.");
        _resetUrlIndexMap();
        CodecStrategyAdapter codecStrategyAdapter = this.mCodecStrategyAdapter;
        if (codecStrategyAdapter != null) {
            codecStrategyAdapter.fetchSmartUrlInfo(new SmartUrlInfoCallback(this));
        }
    }

    public void fetchedVideoInfo(IVideoModel iVideoModel) {
        VideoInfo videoInfo;
        if (iVideoModel == null || (videoInfo = iVideoModel.getVideoInfo(this.currentResolution, (Map<Integer, String>) null)) == null) {
            return;
        }
        setDisplayVideoSize(videoInfo.getValueInt(1), videoInfo.getValueInt(2));
    }

    private static HashMap<String, Object> generateCrosstalkMap(String str, String str2, int i, String str3) {
        HashMap<String, Object> map = new HashMap<>();
        if (!TextUtils.isEmpty(str)) {
            map.put(ITTVideoEngineEventSource.KEY_TAG, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put(ITTVideoEngineEventSource.KEY_SUBTAG, str2);
        }
        map.put("islive", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str3)) {
            map.put("enginehash", str3);
        }
        return map;
    }

    private static String generateCrosstalkStr(Map map) {
        try {
            return new JSONObject(map).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private int getBufferStartAction() {
        boolean z = this.mSeeking;
        if (z && this.mResolutionSwitching) {
            return this.mSeekingStartTime > this.mResolutionSwitchingStartTime ? 1 : 2;
        }
        if (z) {
            return 1;
        }
        return this.mResolutionSwitching ? 2 : 0;
    }

    private String getDefaultCacheFileDirPath() {
        String appFilesPath = TTHelper.getAppFilesPath(this.mContext);
        if (appFilesPath == null) {
            return null;
        }
        return appFilesPath + File.separator + "mediattmp";
    }

    private String getFilePath() {
        if (this.mIsLocal || this.mIsPlayItem || this.mIsPreloaderItem || !this.mIsDirectURL) {
            return null;
        }
        return this.mFileKey;
    }

    private String getMediaFileKey() {
        String valueStr;
        String valueStr2;
        String valueStr3;
        long valueLong;
        if (!this.mIsLocal && !this.mIsPlayItem && !this.mIsPreloaderItem) {
            if (this.mIsDirectURL) {
                return this.mFileKey;
            }
            if (this.mVideoModel == null) {
                return null;
            }
            VideoInfo videoInfo = this.currentVideoInfo;
            if (videoInfo != null) {
                valueStr = videoInfo.getValueStr(26);
                valueLong = this.currentVideoInfo.getValueLong(12);
                valueStr2 = this.currentVideoInfo.getValueStr(5);
                valueStr3 = this.currentVideoInfo.getValueStr(15);
            } else {
                valueStr = null;
                valueStr2 = null;
                valueStr3 = null;
                valueLong = 0;
            }
            if (!TextUtils.isEmpty(valueStr) && !TextUtils.isEmpty(valueStr2) && !TextUtils.isEmpty(valueStr3) && valueLong != 0) {
                return !TextUtils.isEmpty(valueStr2) ? String.format("%s_%s_%s_%d_%s", this.mVideoID, valueStr, valueStr3, Long.valueOf(valueLong), TTHelper.customBase64Encode(valueStr2)) : String.format("%s_%s_%s_%d", this.mVideoID, valueStr, valueStr3, Long.valueOf(valueLong));
            }
        }
        return null;
    }

    private void initEngine(Context context, int i, Map map) {
        super.initEngine(context, i);
        this.mOutputLog = TTVideoEngine.getPlayerOutputLog();
        this.mFirstURL = true;
        this.mFirstIP = true;
        this.mFirstHost = true;
        this.mUseFallbackAPI = true;
        this.currentResolution = Resolution.Standard;
        this.expectedResolution = Resolution.Auto;
        this.urlIndexMap = new HashMap();
        this.dashVideoUrlMap = new HashMap();
        this.dashAudioUrlMap = new HashMap();
        this.dashUrlMap = new HashMap();
        _resetUrlIndexMap();
        this.urlIPMap = new HashMap();
        this.mHeaders = new ConcurrentHashMap();
        this.mTextureFirstFrame = false;
        this.mPlayerFirstFrame = false;
        this.mSendEngineMsgTimeout = 500L;
        int i2 = TTVideoEngine.sUseConfigCenter;
        this.mConfigCenterVersion = i2;
        if (i2 > 0) {
            this.mEngineConfig = new EngineConfig(TTVideoEngine.sConfigCenterCheckDiff > 0, new ConcurrentHashMap());
            this.mPlayerConfigExecutor = new PlayerConfigExecutor(this.mConfigCenterVersion > 1);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "ConfigCenter is used, cc Version:" + this.mConfigCenterVersion);
            }
        } else {
            this.mEngineConfig = IEngineConfig.EMPTY;
            this.mPlayerConfigExecutor = PlayerConfigExecutor.EMPTY;
        }
        this.mDataLoaderEnable = EngineGlobalConfig.getInstance().isOnlyUseMediaLoader() ? 1 : 0;
        this.mEngineConfig.setIntOption(160, EngineGlobalConfig.getInstance().isOnlyUseMediaLoader() ? 1 : 0);
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "DataLoaderEnable is: " + getConfigInt(160, this.mDataLoaderEnable));
        }
        if (i == 3) {
            TTVideoEngine.setForceUseLitePlayer(true);
        }
        this.mHeadsetMonitor = HeadsetStateMonitor.getInstance(context);
        this.mLogger = new VideoEventLoggerV2(context, new MyLoggerDataSource(this), this.mHeadsetMonitor);
        TTVideoEngineMonitor tTVideoEngineMonitor = TTVideoEngineMonitor.getInstance(context);
        this.mEngineStateMonitor = tTVideoEngineMonitor;
        if (tTVideoEngineMonitor != null) {
            tTVideoEngineMonitor.startObserve(hashCode(), this.mEngineWrapper);
        }
        this.mLogger.setUploadLogEnabled(true);
        this.mLogger.configResolution(_resolutionToString(this.currentResolution), "");
        this.mLogger.setIntOption(132, hashCode());
        if (!EngineGlobalConfig.getInstance().isOnlyUseMediaLoader()) {
            createDefaultCacheFileDirectory();
        }
        this.mPlayDuration = new PlayDurationManager(this.mHeadsetMonitor);
        if (!TimeService.isUpdated()) {
            TimeService.updateTimeFromNTP(this.mContext);
        }
        EngineThreadPool.addExecuteTask(new VideoInfoCollector.myVideoCollectorRegister(this.mEngineWrapper, this.mSerial));
        this.mLooperThread = new TTVideoEngineLooperThread2(this);
        this.mEnableLooperThread = SettingsHelper.helper().getVodInt(Module.VodKey.EngineEnableLooper_Int, 0) != 0;
        HandlerThread handlerThread = null;
        Looper mainLooper = (map == null || !map.containsKey(TTVideoEngineInterface.ENGINE_PARAM_KEY_CALLBACK_LOOPER)) ? null : (Looper) map.get(TTVideoEngineInterface.ENGINE_PARAM_KEY_CALLBACK_LOOPER);
        if (StrategyManager.instance().enableEngineLooper()) {
            this.mEnableLooperThread = true;
        }
        if (map != null && map.containsKey(TTVideoEngineInterface.ENGINE_PARAM_KEY_ENABLE_LOOPER)) {
            this.mEnableLooperThread = ((Boolean) map.get(TTVideoEngineInterface.ENGINE_PARAM_KEY_ENABLE_LOOPER)).booleanValue();
        }
        if (StrategyManager.instance().version() == 2) {
            this.mEnableLooperThread = true;
            Handler handler = StrategyManager.instance().handler();
            if (handler != null && Looper.myLooper() == handler.getLooper() && mainLooper == null) {
                mainLooper = Looper.getMainLooper();
            }
        }
        this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENGINE_STRATEGY_VERSION, Integer.valueOf(StrategyManager.instance().version()));
        if (this.mEnableLooperThread) {
            if (map != null && map.containsKey(TTVideoEngineInterface.ENGINE_PARAM_KEY_HANDLER_THREAD)) {
                handlerThread = (HandlerThread) map.get(TTVideoEngineInterface.ENGINE_PARAM_KEY_HANDLER_THREAD);
            }
            if (map != null && map.containsKey(TTVideoEngineInterface.ENGINE_PARAM_KEY_HANDLER_THREAD_NOT_ALLOW_DESTROY)) {
                this.mLooperThread.setIntValue(0, ((Integer) map.get(TTVideoEngineInterface.ENGINE_PARAM_KEY_HANDLER_THREAD_NOT_ALLOW_DESTROY)).intValue());
            }
            this.mLooperThread.start(handlerThread, mainLooper);
        }
        this.mDisplayMode = new DisplayMode();
        VideoEventManager.instance.setContext(context);
        initMDLFetcher(context);
        this.mEngineHash = String.valueOf(hashCode());
        this.mCodecStrategyAdapter = new CodecStrategyAdapter(this);
        this.mSourceRefreshStrategy = new TTVideoEngineSourceRefreshStrategy(this.mEngineHash, this.mEngineWrapper);
        this.mOptionHolder = new OptionHolder();
        EngineInstanceHolder.getInstance().add(this.mEngineWrapper);
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "initEngine, engine hash:" + this.mEngineHash);
        }
    }

    private void initMDLFetcher(Context context) {
    }

    private void initSr(VideoSurface videoSurface) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "initSr,mTextureAlgType:" + this.mTextureAlgType);
        }
        if (this.mTextureAlgType == -1 || videoSurface == null) {
            return;
        }
        Bundle bundle = this.mLensBundle != null ? new Bundle(this.mLensBundle) : new Bundle();
        bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 5);
        bundle.putInt("action", 21);
        bundle.putInt(TextureRenderKeys.KEY_SR_ALG_TYPE, this.mTextureAlgType);
        bundle.putInt(TextureRenderKeys.KEY_SR_ALG_MAX_SIZE_WIDTH, this.mMaxTextureWidth);
        bundle.putInt(TextureRenderKeys.KEY_SR_ALG_MAX_SIZE_HEIGHT, this.mMaxTextureHeight);
        bundle.putInt(TextureRenderKeys.KEY_IS_ENABLE_BMF, EngineGlobalConfig.getInstance().getEnableBmf());
        bundle.putInt(TextureRenderKeys.KEY_SR_BMF_BACKEND, this.mSrBackend);
        bundle.putInt(TextureRenderKeys.KEY_BMF_SCALE_TYPE, this.mSrScaleType);
        bundle.putInt("pool_size", this.mSrPoolSize);
        bundle.putString(TextureRenderKeys.KEY_KERNEL_BIN_PATH, this.mTextureSRBinPath);
        bundle.putString(TextureRenderKeys.KEY_OCL_MODLE_NAME, this.mTextureSROclModuleName);
        bundle.putString(TextureRenderKeys.KEY_DSP_MODLE_NAME, this.mTextureSRDspModuleName);
        bundle.putString(TextureRenderKeys.KEY_MODULE_NAME, FeatureManager.getModuleName());
        bundle.putString(TextureRenderKeys.KEY_BMF_PROGRAM_CACHE_DIR, this.mProgramCacheDir);
        bundle.putInt(TextureRenderKeys.KEY_IS_USE_BMF_COMPONENT, this.mUseBmfComponent);
        bundle.putString(TextureRenderKeys.KEY_SR_LIB_PATH, this.mSRLibPath);
        bundle.putInt(TextureRenderKeys.KEY_IS_USE_BMF_DIRECTINVOKE, this.mUseBmfDirectInvoke);
        bundle.putBundle(TextureRenderKeys.KEY_IS_EFFECT_INIT_CONFIG_BUNDLE, this.mBmfInitConfigBundle);
        bundle.putBundle(TextureRenderKeys.KEY_IS_PROCESS_CONFIG_BUNDLE, this.mBmfSrProcessParam);
        videoSurface.setEffect(bundle);
    }

    private VideoSurface initTextureRender(boolean z) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "use sr tex = " + z);
        }
        TextureRenderManager textureRenderManager = this.mTextureRenderer;
        if (textureRenderManager == null) {
            return null;
        }
        int i = getConfigInt(650, this.mOverlayMode) != 0 ? 4 : 0;
        EffectConfig effectConfig = new EffectConfig();
        effectConfig.setEffectOpen(5, z ? 1 : 0);
        if (this.mTRSrategy.isInitForEffect(1)) {
            effectConfig.setEffectOpen(1, 1);
        }
        effectConfig.setEGLBitDepth(TTVideoEngineConfig.setEGLBitDepth);
        VideoSurface videoSurfaceGenAvaiableSurface = textureRenderManager.genAvaiableSurface(effectConfig, i);
        if (videoSurfaceGenAvaiableSurface != null) {
            if (z) {
                initSr(videoSurfaceGenAvaiableSurface);
            }
            this.mTRSrategy.didInitTextureRender(videoSurfaceGenAvaiableSurface);
            videoSurfaceGenAvaiableSurface.setIntOption(26, this.mLayoutType);
        }
        return videoSurfaceGenAvaiableSurface;
    }

    private boolean isPcdnNeedPlayInfo() {
        return EngineGlobalConfig.getInstance().getPcdnAuto() == 1 ? this.mEnableSetPlayInfoToP2P == 1 : this.mP2PCDNType > 0;
    }

    private boolean isPlayerSupportSeekMode() {
        return isPlayerType(0) || isPlayerType(1) || isPlayerType(3) || isPlayerType(4);
    }

    private boolean isSupportBash(int i) {
        return ((getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_SEGMENT_FORMAT_FLAG, this.mSegmentFormatFlag) >> i) & 1) == 1;
    }

    private boolean isSupportFileCache(String str, IVideoModel iVideoModel) {
        if (iVideoModel != null && (iVideoModel.hasFormat(IVideoModel.Format.DASH) || iVideoModel.getSource() == IVideoModel.Source.LIVE)) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return (FormatProvider.FormatProviderHolder.isM3u8(str) || FormatProvider.FormatProviderHolder.isMpd(str)) ? false : true;
    }

    private boolean isSupportHLSSeamlessSwitch(IVideoModel iVideoModel) {
        if (iVideoModel != null && iVideoModel.hasFormat(IVideoModel.Format.HLS)) {
            return iVideoModel.isSupportHLSSeamlessSwitch();
        }
        return false;
    }

    private static boolean isSupportSeamlessSwitch(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.startsWith(BASH_PREFIX_NAME) || lowerCase.startsWith(HLS_MEM_PREFIX_NAME) || FormatProvider.FormatProviderHolder.isM3u8(str) || FormatProvider.FormatProviderHolder.isMpd(str);
    }

    private boolean isVideoModelSupportSeamlessSwitch(IVideoModel iVideoModel) {
        if (iVideoModel == null) {
            return false;
        }
        if (iVideoModel.hasFormat(IVideoModel.Format.DASH)) {
            return true;
        }
        if (iVideoModel.hasFormat(IVideoModel.Format.MP4)) {
            return isSupportBash(iVideoModel);
        }
        if (iVideoModel.hasFormat(IVideoModel.Format.HLS)) {
            return isSupportHLSSeamlessSwitch(iVideoModel);
        }
        return false;
    }

    private void loggerSetMdlInitializeState() {
        int mdlInitializeState = DataLoaderHelper.getDataLoader().getMdlInitializeState();
        if (mdlInitializeState == IVideoEventLogger.MdlInitializeState.InitializeError.ordinal()) {
            this.mLogger.setStringOption(176, DataLoaderHelper.getDataLoader().getMdlInitializeErrorString());
        }
        this.mLogger.setIntOption(175, mdlInitializeState);
    }

    private void mdlFetcherRemove() {
        FetcherMaker.remove(this.mVideoID);
        try {
            FetcherMakerNew.removeListener(this.mMDLFetcherListener);
        } catch (Throwable th) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "fetcherMakerNew exception " + th);
            }
        }
        this.mMDLFetcherListener = null;
    }

    private void mdlFetcherStore() {
        FetcherMaker.store(this.mVideoID, this.mKeyseed, this.mFallbackAPI, this.mVideoModelVersion);
        if (this.mMDLFetcherListener == null) {
            this.mMDLFetcherListener = new EngineMDLFetcherListener(this.mEngineWrapper);
        }
        try {
            FetcherMakerNew.storeListener(this.mMDLFetcherListener);
        } catch (Throwable th) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "fetcherMakerNew exception " + th);
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static /* synthetic */ int m13200oOooooOooo(SnapshotListener snapshotListener, ByteBuffer byteBuffer, int i, int i2) {
        if (byteBuffer == null) {
            snapshotListener.onSnapShot(null, 0, 0);
            return 0;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBuffer);
        snapshotListener.onSnapShot(bitmapCreateBitmap, i, i2);
        return 0;
    }

    private String produceUserAgentString() {
        int i = BaseAppInfo.mAppID;
        String traceID = this.mLogger.getTraceID();
        if (TextUtils.isEmpty(traceID)) {
            traceID = AbstractJsonLexerKt.NULL;
        }
        return String.format("appId:%d,os:Android,traceId:%s,appSessionId:%s,tag:%s", Integer.valueOf(i), traceID, VideoEventBase.appSessionId, TextUtils.isEmpty(this.mTag) ? "default" : this.mTag);
    }

    private void releaseTextureRenderRef() {
        if (this.mTextureRenderer == null) {
            return;
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "release video surface : " + videoSurface);
            }
            doOpenSR(0, Error.SRReset);
            videoSurface.release();
            this.mTextureSurface = null;
        }
        this.mTextureRenderer = null;
        this.mRenderHDR2SDR = 0;
        this.mEngineConfig.remove(652);
        this.mSyncUpdateSurface = 0;
        this.mTextureRenderError = 0;
        TTVideoEngineLog.i(logcatTag(), "mTextureRenderer become to null");
    }

    private void resetFallbackApi(Error error) {
        String str = this.mFallbackAPI;
        if (str != null && "dash".equals(TTHelper.getParam(str, "format_type")) && (-9993 == error.code || !isInHousePlayer())) {
            this.mFallbackAPI = TTHelper.overrideUrlParam(this.mFallbackAPI, "format_type", TTVideoEngineInterface.FORMAT_TYPE_MP4);
        }
        if (this.mFallbackAPI != null) {
            if (-9993 == error.code || !isInHousePlayer()) {
                this.mFallbackAPI = TTHelper.overrideUrlParam(this.mFallbackAPI, TTVideoEngineInterface.PLAY_API_KEY_CODEC, "0");
            }
        }
    }

    private void resetMediaPlayerOptions2() {
        super.resetMediaPlayerOptions();
        this.mPlayerConfigExecutor.execute(this.mEngineConfig.getItemMap(), 1);
        this.mMediaPlayer.setIntOption(59, this.mHardwareDecodeEnablePlayer2);
        if (this.mEngineConfig.getIntOption(329) == 1) {
            this.mMediaPlayer.setFloatOption(303, this.mEngineConfig.getFloatOption(325));
            this.mMediaPlayer.setFloatOption(304, this.mEngineConfig.getFloatOption(326));
            this.mMediaPlayer.setFloatOption(306, this.mEngineConfig.getFloatOption(328));
            this.mMediaPlayer.setFloatOption(305, this.mEngineConfig.getFloatOption(327));
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_TYPE, this.mEngineConfig.getIntOption(343));
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_LUFS, this.mEngineConfig.getFloatOption(345));
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS, this.mEngineConfig.getFloatOption(344));
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, this.mEngineConfig.getFloatOption(346));
            this.mMediaPlayer.setFloatOption(1151, this.mEngineConfig.getFloatOption(348));
            this.mMediaPlayer.setFloatOption(1152, this.mEngineConfig.getFloatOption(349));
            this.mMediaPlayer.setFloatOption(1153, this.mEngineConfig.getFloatOption(TTVideoEngineInterface.PLAYER_OPTION_AE_LU_RANG));
            this.mMediaPlayer.setFloatOption(1154, this.mEngineConfig.getFloatOption(351));
            this.mMediaPlayer.setFloatOption(1155, this.mEngineConfig.getFloatOption(352));
            this.mMediaPlayer.setFloatOption(1156, this.mEngineConfig.getFloatOption(353));
            this.mMediaPlayer.setFloatOption(1157, this.mEngineConfig.getFloatOption(354));
            this.mMediaPlayer.setIntOption(1159, this.mEngineConfig.getIntOption(356));
            this.mMediaPlayer.setIntOption(1160, this.mEngineConfig.getIntOption(357));
            this.mMediaPlayer.setStringOption(1158, this.mEngineConfig.getStringOption(355));
            this.mMediaPlayer.setStringOption(1161, this.mEngineConfig.getStringOption(360));
            this.mMediaPlayer.setStringOption(1162, this.mEngineConfig.getStringOption(361));
        }
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, (this.mIsStartPlayAutomatically && this.mIsPreDecodeAutoPause) ? 0 : 1);
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "pre decode auto pause : " + this.mIsPreDecodeAutoPause);
            TTVideoEngineLog.i(logcatTag(), "read cache mode : " + this.mIsStartPlayAutomatically + "start time skip: " + this.mEnableStartTimeSkipAvSkipSerial);
        }
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_READ_CACHE_MODE, this.mIsStartPlayAutomatically ? 0 : this.mReadCacheMode);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_AUTO_RANGE_OFFSET, this.mAutoRangeOffset);
        this.mMediaPlayer.setIntOption(1013, this.mEnableStartTimeSkipAvSkipSerial);
        if (this.mDangerBufferThreshold > 0) {
            TTVideoEngineLog.i(logcatTag(), "buffer threshold enable");
            this.mMediaPlayer.setIntOption(296, 1);
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, this.mDangerBufferThreshold);
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD, this.mSecureBufferThreshold);
        }
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_BYTEVC1_SW_FORBIDDEN, this.mForbidh265SoftwareDecode);
        this.mMediaPlayer.setStringOption(462, DrmUtils.getEngineUniqueId(this.mContext));
        long drmExpireTime = DrmUtils.getDrmExpireTime(this.mAuthorization);
        if (drmExpireTime > 0) {
            this.mMediaPlayer.setLongOption(471, drmExpireTime);
        }
        ListenerCompact listenerCompact = this.mListenerCompact;
        if (listenerCompact != null) {
            String encryptedLocalTime = listenerCompact.getEncryptedLocalTime();
            if (TextUtils.isEmpty(encryptedLocalTime)) {
                return;
            }
            this.mMediaPlayer.setStringOption(472, encryptedLocalTime);
        }
    }

    private void resetTexture() {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface == null) {
            return;
        }
        videoSurface.setIntOption(29, 0);
        this.mTextureSurface.setIntOption(31, 0);
        this.mTextureSurface.setIntOption(30, 0);
        setTextureLayoutMode(this.mLayoutType);
        if (this.mRotation != 0 || this.mIsMirrorVertical || this.mIsMirrorHorizontal) {
            this.mTextureSurface.setIntOption(25, 1);
        }
    }

    private void setAbrModuleResolutionIndex(int i, int i2) {
        Resolution resolutionValueOf;
        VideoInfo videoInfo;
        IABRModule iABRModule = this.mABRModule;
        IVideoModel iVideoModel = this.mVideoModel;
        if (iABRModule == null || iVideoModel == null || (resolutionValueOf = Resolution.valueOf(i2)) == null || (videoInfo = iVideoModel.getVideoInfo(resolutionValueOf, (Map<Integer, String>) null, true)) == null) {
            return;
        }
        iABRModule.setLongOptionForKey(i, videoInfo.getValueInt(3));
    }

    private void setDisplayVideoSize(int i, int i2) {
        DisplayMode displayMode = this.mDisplayMode;
        if (displayMode == null || i <= 0 || i2 <= 0) {
            return;
        }
        displayMode.setVideoSize(i, i2);
    }

    private void setDrmInfo() {
        IVideoModel iVideoModel;
        IVideoModel iVideoModel2;
        int i = this.mDrmType;
        if (i == 3 || i == 5) {
            VideoInfo videoInfo = this.currentVideoInfo;
            String valueStr = videoInfo != null ? videoInfo.getValueStr(36) : null;
            if (TextUtils.isEmpty(valueStr) && (iVideoModel2 = this.mVideoModel) != null) {
                valueStr = iVideoModel2.getKid();
            }
            if (!TextUtils.isEmpty(valueStr)) {
                this.mMediaPlayer.setStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_KID, valueStr);
            }
            VideoInfo videoInfo2 = this.currentVideoInfo;
            String valueStr2 = videoInfo2 != null ? videoInfo2.getValueStr(55) : null;
            if (TextUtils.isEmpty(valueStr2) && (iVideoModel = this.mVideoModel) != null) {
                valueStr2 = iVideoModel.getWideVinePssh();
            }
            if (!TextUtils.isEmpty(valueStr2)) {
                this.mMediaPlayer.setStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_PSSH, valueStr2);
            }
            FetcherDrmLicenseApiHelper fetcherDrmLicenseApiHelper = new FetcherDrmLicenseApiHelper(this.mDrmLicenseAuthorization);
            fetcherDrmLicenseApiHelper.setKid(valueStr);
            String aPIString = fetcherDrmLicenseApiHelper.getAPIString();
            StringBuilder sb = new StringBuilder();
            sb.append("FetcherDrmLicenseApiHelper licensurl = ");
            sb.append(TextUtils.isEmpty(aPIString) ? "fail" : " OK");
            TTVideoEngineLog.i(TAG, sb.toString());
            this.mMediaPlayer.setStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_DRM_LICENSE_URL, aPIString);
        }
    }

    private void setFloatOption2(int i, float f) {
        if (i == 359) {
            this.mSpeedXDropFPSLimit = f;
        } else if (i == 526) {
            this.mABRStartupBandwidthParameter = f;
        } else if (i == 535) {
            this.mNetworkSpeedReportSamplingRate = f;
            this.mLogger.setFloatOption(20, f);
        } else if (i == 651) {
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null) {
                videoSurface.setFloatOption(4, f);
            }
        } else if (i == 722) {
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.setVrDisplayDistance(f);
            }
        } else if (i != 723) {
            super.setFloatOption(i, f);
        } else {
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (iVideoEventLogger2 != null) {
                iVideoEventLogger2.setVrDisplayFrameRate(f);
            }
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "set float option key:" + i + ",value:" + f);
        }
    }

    private void setMediaBuffer2Abr(IABRModule iABRModule, IVideoModel iVideoModel) {
        List<VideoInfo> videoInfoList;
        if (iVideoModel != null) {
            if ((this.mStandAlongAbrStartUp == 0 && this.mEnableABR == 0 && this.mEnableHlsABR == 0) || (videoInfoList = iVideoModel.getVideoInfoList()) == null || videoInfoList.size() == 0) {
                return;
            }
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null) {
                    String valueStr = videoInfo.getValueStr(15);
                    iABRModule.addBufferInfo(videoInfo.getMediatype(), valueStr, videoInfo.getValueInt(3), getConfigInt(584, this.mQuickGetFileCache ? 1 : 0) == 1 ? TTVideoEngine.quickGetCacheFileSize(valueStr) : TTVideoEngine.getCacheFileSize(valueStr), videoInfo.getValueInt(38));
                }
            }
            iABRModule.setIntOptionForKey(34, getConfigInt(334, this.mScreenWidth));
            iABRModule.setIntOptionForKey(35, getConfigInt(335, this.mScreenHeight));
            iABRModule.setIntOptionForKey(6, this.mPlayerViewWidth);
            iABRModule.setIntOptionForKey(7, this.mPlayerViewHeight);
            iABRModule.setStringOptionForKey(75, this.mTag);
            iABRModule.setStringOptionForKey(76, this.mSubTag);
            JSONObject vodJsonObject = SettingsHelper.helper().getVodJsonObject("abr_params");
            if (vodJsonObject != null) {
                this.mAbrUserQualitySensitivity = (float) vodJsonObject.optDouble(PortraitEngine.LABEL_USER_QUALITY_SENSITIVITY);
                this.mAbrUserEnterFullScreen = vodJsonObject.optInt("user_enter_full_screen");
                iABRModule.setFloatOptionForKey(72, this.mAbrUserQualitySensitivity);
                iABRModule.setIntOptionForKey(73, this.mAbrUserEnterFullScreen);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(logcatTag(), "standalong abr start up set mAbrUserQualitySensitivity=" + this.mAbrUserQualitySensitivity + " mAbrUserEnterFullScreen=" + this.mAbrUserEnterFullScreen);
                }
            }
        }
    }

    private void setMediaInfo2Abr(IABRModule iABRModule, IVideoModel iVideoModel) {
        HashMap map;
        HashMap map2;
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (videoInfoList == null || videoInfoList.size() == 0) {
            return;
        }
        List<IVideoStream> arrayList = new ArrayList<>();
        List<IAudioStream> arrayList2 = new ArrayList<>();
        for (VideoInfo videoInfo : videoInfoList) {
            if (videoInfo != null) {
                if (videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                    ABRVideoStream aBRVideoStream = new ABRVideoStream();
                    String valueStr = videoInfo.getValueStr(15);
                    aBRVideoStream.setStreamId(valueStr);
                    aBRVideoStream.setBandWidth(videoInfo.getValueInt(3));
                    aBRVideoStream.setCodec(videoInfo.getValueStr(8));
                    aBRVideoStream.setRealBitrate(videoInfo.getValueInt(44));
                    int valueInt = videoInfo.getValueInt(1);
                    int valueInt2 = videoInfo.getValueInt(2);
                    aBRVideoStream.setWidth(valueInt);
                    aBRVideoStream.setHeight(valueInt2);
                    aBRVideoStream.setFrameRate(-1);
                    aBRVideoStream.setSegmentDuration(5000);
                    if (!TextUtils.isEmpty(valueStr)) {
                        arrayList.add(aBRVideoStream);
                    }
                    boolean zBooleanValue = this.mSRStrategy.videoInfoSupportSR(videoInfo, videoInfoList).booleanValue();
                    int resolutionIndex = SRStrategy.getResolutionIndex(videoInfo);
                    aBRVideoStream.setSupportSR(zBooleanValue ? 1 : 0);
                    aBRVideoStream.setResolution(resolutionIndex);
                } else {
                    ABRAudioStream aBRAudioStream = new ABRAudioStream();
                    String valueStr2 = videoInfo.getValueStr(15);
                    aBRAudioStream.setStreamId(valueStr2);
                    aBRAudioStream.setBandWidth(videoInfo.getValueInt(3));
                    aBRAudioStream.setCodec(videoInfo.getValueStr(8));
                    aBRAudioStream.setRealBitrate(videoInfo.getValueInt(44));
                    aBRAudioStream.setSampleRate(-1);
                    aBRAudioStream.setSegmentDuration(5000);
                    if (!TextUtils.isEmpty(valueStr2)) {
                        arrayList2.add(aBRAudioStream);
                    }
                }
            }
        }
        iABRModule.setMediaInfo(arrayList, arrayList2);
        String configString = getConfigString(538, this.mABR4GMaxResolutionQuality);
        Resolution resolutionValueOf = Resolution.valueOf(getConfigInt(502, this.mABR4GMaxResolutionIndex));
        HashMap map3 = null;
        if (resolutionValueOf != null || !TextUtils.isEmpty(configString)) {
            if (TextUtils.isEmpty(configString)) {
                map = null;
            } else {
                map = new HashMap();
                map.put(32, configString);
            }
            if (iVideoModel.getVideoInfo(resolutionValueOf, (Map<Integer, String>) map, true) != null) {
                iABRModule.setLongOptionForKey(2, r4.getValueInt(3));
            }
        }
        Resolution resolutionValueOf2 = Resolution.valueOf(getConfigInt(536, this.mWifiDefaultResolutionIndex));
        String configString2 = getConfigString(539, this.mWifiDefaultResolutionQuality);
        if (resolutionValueOf2 != null || !TextUtils.isEmpty(configString2)) {
            if (TextUtils.isEmpty(configString2)) {
                map2 = null;
            } else {
                map2 = new HashMap();
                map2.put(32, configString2);
            }
            if (iVideoModel.getVideoInfo(resolutionValueOf2, (Map<Integer, String>) map2, true) != null) {
                iABRModule.setLongOptionForKey(12, r4.getValueInt(3));
            }
        }
        Resolution resolutionValueOf3 = Resolution.valueOf(getConfigInt(537, this.mStartupMaxBitRateIndex));
        String configString3 = getConfigString(540, this.mStartupMaxBitRateQuality);
        if (resolutionValueOf3 != null || !TextUtils.isEmpty(configString3)) {
            if (!TextUtils.isEmpty(configString3)) {
                map3 = new HashMap();
                map3.put(32, configString3);
            }
            if (iVideoModel.getVideoInfo(resolutionValueOf3, (Map<Integer, String>) map3, true) != null) {
                iABRModule.setLongOptionForKey(13, r3.getValueInt(3));
            }
        }
        iABRModule.setIntOptionForKey(66, iVideoModel.getVideoRefInt(3));
        String videoRefStr = iVideoModel.getVideoRefStr(VideoRef.VALUE_VIDEO_REF_PALLAS_VID_LABELS);
        if (!TextUtils.isEmpty(videoRefStr)) {
            iABRModule.setStringOptionForKey(69, videoRefStr);
        }
        iABRModule.setIntOptionForKey(82, this.mABREnableAggressivePortraitLowBit);
    }

    private void setMediaPlayerOptions2() {
        super.setMediaPlayerOptions();
        _configNativeRenderRotationAdapt();
        _configNativeYV12Render();
        this.mPlayerConfigExecutor.execute(this.mEngineConfig.getItemMap(), 0);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_SUBID, this.mCurrentSubId);
        this.mMediaPlayer.setIntOption(82, this.mFailTryAgain);
        this.mMediaPlayer.setIntOption(81, this.mEngineConfig.getIntOption(11));
        this.mMediaPlayer.setIntOption(110, this.mEngineConfig.getIntOption(202));
        this.mMediaPlayer.setIntOption(36, this.mLayoutType);
        this.mMediaPlayer.setIntOption(9, this.mNetworkTimeout * 1000000);
        this.mMediaPlayer.setIntOption(111, this.mUnsupportedSampleRatesInBinary);
        this.mMediaPlayer.setIntOption(79, this.mTestNetSpeed);
        this.mMediaPlayer.setIntOption(66, this.mTestNetSpeedDiff);
        this.mMediaPlayer.setIntOption(133, this.mDisableAccurateStart);
        int intOption = this.mEngineConfig.getIntOption(0);
        if (intOption != 0 && this.mCacheControlEnabled) {
            this.mMediaPlayer.setIntOption(24, intOption);
        }
        int renderType = EngineGlobalConfig.getInstance().getRenderType();
        if (renderType != -1) {
            this.mMediaPlayer.setIntOption(56, renderType);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "set renderType from static context, renderType:" + renderType);
            }
        } else {
            this.mMediaPlayer.setIntOption(56, this.mRenderType);
        }
        this.mMediaPlayer.setIntOption(211, this.mNotifyBufferingDirectly);
        if (EngineGlobalConfig.getInstance().getALogWriteAddr() > 0) {
            this.mMediaPlayer.setLongOption(231, EngineGlobalConfig.getInstance().getALogWriteAddr());
        }
        this.mMediaPlayer.setIntOption(223, this.mOutputLog);
        if (EngineGlobalConfig.getInstance().getOutputLogLevelPercise() >= 0) {
            this.mMediaPlayer.setIntOption(1501, EngineGlobalConfig.getInstance().getOutputLogLevelPercise());
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(logcatTag(), "set media Player percise loglever:" + EngineGlobalConfig.getInstance().getOutputLogLevelPercise());
            }
        } else {
            this.mMediaPlayer.setIntOption(984, EngineGlobalConfig.getInstance().getOutputLogLevel());
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(logcatTag(), "set media Player loglever:" + EngineGlobalConfig.getInstance().getOutputLogLevel());
            }
        }
        AudioProcessor audioProcessor = this.mAudioProcessor;
        if (audioProcessor != null) {
            ((MediaPlayerWrapper) this.mMediaPlayer).setAudioProcessor(audioProcessor);
        }
        if (this.mHLSChooseStreamCb != null || this.mEnableMasterM3u8ABR > 0) {
            this.mMediaPlayer.setTraitObject(7, new MyHLSChooseStreamInterface(this));
        }
        for (Map.Entry<Integer, TraitObject> entry : this.mTraitObjManager.getAll().entrySet()) {
            ((MediaPlayerWrapper) this.mMediaPlayer).setTraitObject(entry.getKey().intValue(), entry.getValue());
        }
        this.mMediaPlayer.setIntOption(48, this.mVoiceType);
        int i = this.mHardwareDropNonRef;
        if (i > 0) {
            this.mMediaPlayer.setIntOption(252, i);
        }
        this.mMediaPlayer.setIntOption(149, this.mEnableOutletDropLimit ? 1 : 0);
        int enableCPPh265CodecOpt = EngineGlobalConfig.getInstance().getEnableCPPh265CodecOpt();
        if (enableCPPh265CodecOpt > 0) {
            this.mMediaPlayer.setIntOption(580, enableCPPh265CodecOpt);
        } else {
            this.mMediaPlayer.setIntOption(580, this.mEngineConfig.getIntOption(581));
        }
        if (this.mHardwareDecodeEnablePlayer2 == 1) {
            this.mMediaPlayer.setIntOption(254, this.mEngineConfig.getIntOption(333));
            this.mMediaPlayer.setIntOption(400, this.mEngineConfig.getIntOption(332));
            this.mMediaPlayer.setIntOption(90, this.mEngineConfig.getIntOption(120));
            this.mMediaPlayer.setIntOption(215, this.mEngineConfig.getIntOption(324));
            this.mMediaPlayer.setIntOption(216, this.mEngineConfig.getIntOption(323));
            int i2 = this.mUseQcomVpp;
            if (i2 == 1) {
                this.mMediaPlayer.setIntOption(212, i2);
                this.mMediaPlayer.setIntOption(213, this.mQcomVppLevel);
            }
            if (this.mEngineConfig.getIntOption(401) == 1) {
                this.mMediaPlayer.setIntOption(184, 1);
            }
            this.mMediaPlayer.setIntOption(279, this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_DISABLE_HWDEC_SEAMLESS));
            if (this.mEngineConfig.getIntOption(339) == 1) {
                this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, this.mEngineConfig.getIntOption(339));
            }
            this.mMediaPlayer.setIntOption(401, this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_DISABLE_MC_REUSE));
        }
        if (this.mHardwareDecodeEnablePlayer2 <= 0) {
            this.mMediaPlayer.setIntOption(4007, this.mEngineConfig.getIntOption(120));
        }
        int intOption2 = this.mEngineConfig.getIntOption(675);
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (intOption2 == -1) {
                intOption2 = iVideoModel.getVideoRefInt(230);
            }
            mediaPlayer.setIntOption(662, intOption2);
        } else {
            this.mMediaPlayer.setIntOption(662, intOption2);
        }
        if (this.mEngineConfig.getIntOption(956) != -1) {
            this.mMediaPlayer.setIntOption(1003, this.mEngineConfig.getIntOption(956));
            for (int i3 = 0; i3 < this.mPrivCodecName.size(); i3++) {
                this.mMediaPlayer.setStringOption(1002, this.mPrivCodecName.get(i3));
            }
        }
        int intOption3 = this.mEngineConfig.getIntOption(650);
        if ((intOption3 == 2 || intOption3 == 4) && this.mTextureSurface != null) {
            this.mEngineConfig.setIntOption(620, 1);
            this.mEngineConfig.setIntOption(613, 1);
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 1);
            this.mMediaPlayer.setIntOption(333, 1);
            if (intOption3 == 4) {
                this.mIsMute = true;
            }
        }
        this.mMediaPlayer.setIntOption(333, this.mEngineConfig.getIntOption(613));
        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
        if (mediaPlayer2 instanceof MediaPlayerWrapper) {
            ((MediaPlayerWrapper) mediaPlayer2).setFrameMetadataListener(new MyFrameMetadataListener());
        }
        _setLoggerOptions2();
    }

    public static void setNativeMDLRegister() {
        mHasRegisterMdlProto = true;
    }

    private void setSRInitConfigWithBundle(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int i = bundle.getInt(TextureRenderKeys.KEY_SR_ALG_TYPE);
        String string = bundle.getString(TextureRenderKeys.KEY_KERNEL_BIN_PATH);
        String string2 = bundle.getString(TextureRenderKeys.KEY_OCL_MODLE_NAME);
        String string3 = bundle.getString(TextureRenderKeys.KEY_DSP_MODLE_NAME);
        int i2 = bundle.getInt(TextureRenderKeys.KEY_SR_BMF_BACKEND);
        int i3 = bundle.getInt(TextureRenderKeys.KEY_BMF_SCALE_TYPE);
        int i4 = bundle.getInt("pool_size");
        String string4 = bundle.getString(TextureRenderKeys.KEY_BMF_PROGRAM_CACHE_DIR);
        int i5 = bundle.getInt(TextureRenderKeys.KEY_IS_USE_BMF_COMPONENT);
        String string5 = bundle.getString(TextureRenderKeys.KEY_SR_LIB_PATH);
        int i6 = bundle.getInt(TextureRenderKeys.KEY_IS_USE_BMF_DIRECTINVOKE);
        Bundle bundle2 = bundle.getBundle(TextureRenderKeys.KEY_IS_EFFECT_INIT_CONFIG_BUNDLE);
        Bundle bundle3 = bundle.getBundle(TextureRenderKeys.KEY_IS_PROCESS_CONFIG_BUNDLE);
        this.mOldTextureAlgType = this.mTextureAlgType;
        this.mTextureAlgType = i;
        this.mTextureSRBinPath = string;
        this.mTextureSROclModuleName = string2;
        this.mTextureSRDspModuleName = string3;
        this.mSrBackend = i2;
        this.mSrScaleType = i3;
        this.mSrPoolSize = i4;
        this.mProgramCacheDir = string4;
        this.mUseBmfComponent = i5;
        this.mSRLibPath = string5;
        this.mUseBmfDirectInvoke = i6;
        this.mBmfInitConfigBundle = bundle2;
        this.mBmfSrProcessParam = bundle3;
        this.mSRStrategy.updateConfig(new SRStrategyConfig().setSrBackend(Integer.valueOf(this.mSrBackend)));
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setSrAlgorithm(this.mTextureAlgType);
            this.mLogger.setSrScaleType(i3);
            this.mLogger.setEnableBmfSr(EngineGlobalConfig.getInstance().getEnableBmf());
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "[SRLog]sr init config = " + this.mTextureAlgType + "," + this.mTextureSRBinPath + "," + this.mTextureSROclModuleName + ", " + this.mTextureSRDspModuleName);
        }
    }

    private void setSpeedTest() {
        if (this.mHaveSetSpeedTest) {
            return;
        }
        this.mTTSpeedListener = new TTTestSpeedListener(this.mEngineWrapper, StrategyCenter.sNetSpeedPredictor, StrategyCenter.sNetAbrSpeedPredictor);
        DataLoaderHelper.getDataLoader().setTestSpeedListener(this.mTTSpeedListener);
        this.mHaveSetSpeedTest = true;
        this.mLogger.setIntOption(17, TTVideoEngine.sTestSpeedSampleInterval);
        this.mLogger.setIntOption(18, TTVideoEngine.sIsReportTestSpeedInfo);
        this.mLogger.setIntOption(19, TTVideoEngine.sReportSpeedInfoMaxWindowSize);
        this.mLogger.setSpeedPredictorAlgoType(TTVideoEngine.sNetSpeedAbrPredictType);
    }

    private void setSurfaceDimensionsToTextureRender() {
        VideoSurface videoSurface = this.mTextureSurface;
        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
        if (surfaceHolder == null || videoSurface == null) {
            return;
        }
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        if (surfaceFrame != null && TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(TAG, "setSurfaceDimensionsToTextureRender vs:" + videoSurface);
        }
        videoSurface.setSurfaceDimensions(surfaceFrame.right - surfaceFrame.left, surfaceFrame.bottom - surfaceFrame.top);
    }

    private void setSurfaceHook(Surface surface) {
        setSurfaceHookTimeOut(surface, 0);
    }

    private void setSurfaceHookTimeOut(Surface surface, int i) {
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer == null) {
            mediaPlayer = this.mMediaPlayer;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setSurfaceHook, player:" + mediaPlayer + ", surface:" + surface + ", texturesurface:" + this.mTextureSurface + ", this:" + this + ", timeoutMs:" + i);
        }
        if (this.mEnableSurfaceHashmapJudgement > 0) {
            _judgeSurfaceHashMap(surface);
        }
        if (mediaPlayer != null) {
            this.mLogger.setSurfaceSourceType(IVideoEventLogger.SET_SURFACE_TYPE_EXTERNAL);
            this.mLogger.setSurfaceBegin();
            if ((getConfigInt(661, this.mFirstFrameOpenTexture) == 1 && this.mSurfaceHolder == null && !this.mPlayerFirstFrame) || (getConfigInt(587, this.mEnableForceDisableOESRender ? 1 : 0) == 1 && getConfigInt(588, this.mForceDisableOESRender ? 1 : 0) == 1)) {
                _doSetPlayerSurfaceTimeOut(surface, 1, i);
            } else {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    String strLogcatTag = logcatTag();
                    StringBuilder sb = new StringBuilder();
                    sb.append("set surface to player = ");
                    Surface surface2 = this.mTextureSurface;
                    if (surface2 == null) {
                        surface2 = surface;
                    }
                    sb.append(surface2);
                    TTVideoEngineLog.i(strLogcatTag, sb.toString());
                }
                Surface surface3 = this.mTextureSurface;
                if (surface3 == null) {
                    surface3 = surface;
                }
                _doSetPlayerSurfaceTimeOut(surface3, 0, i);
                VideoSurface videoSurface = this.mTextureSurface;
                if (videoSurface != null && this.mTextureRenderer != null) {
                    videoSurface.updateRenderSurface(surface);
                    this.mLogger.useTextureRender(1);
                }
            }
            if (this.mEnableSurfaceHashmapJudgement > 0 && surface != null) {
                this.mSurfaceRecord = surface;
            }
            this.mLogger.setSurfaceEnd();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x000f A[PHI: r2
  0x000f: PHI (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:23:0x0009, B:25:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void setTextureLayoutMode(int r4) {
        /*
            r3 = this;
            com.ss.texturerender.VideoSurface r0 = r3.mTextureSurface
            if (r0 != 0) goto L5
            return
        L5:
            r1 = 0
            if (r4 == 0) goto L10
            r2 = 1
            if (r4 == r2) goto Lf
            r2 = 2
            if (r4 == r2) goto Lf
            goto L10
        Lf:
            r1 = r2
        L10:
            r4 = 26
            r0.setIntOption(r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.setTextureLayoutMode(int):void");
    }

    private void setupTextureRender() {
        TTVideoEngineLog.i(logcatTag(), "[SRLog]setupTextureRender");
        this.mTextureRenderError = 0;
        this.mTextureRenderer = TextureRenderManager.getManager();
        TTVideoEngineLog.i(logcatTag(), "get texture renderer start");
        TextureRenderManager textureRenderManager = this.mTextureRenderer;
        if (textureRenderManager == null) {
            this.mUseTextureRender = 0;
            TTVideoEngineLog.e(logcatTag(), "couldn't get rendererManager");
            return;
        }
        textureRenderManager.setContext(this.mContext);
        if (mTextureLogListenerExt == null) {
            MyTextureLogListenerExt myTextureLogListenerExt = new MyTextureLogListenerExt();
            mTextureLogListenerExt = myTextureLogListenerExt;
            TextureRenderLog.setOnLogListenerExt(0, myTextureLogListenerExt);
        }
        boolean z = this.mUseSRTexture;
        this.mPlayBackUsedSR = z;
        EffectConfig effectConfig = new EffectConfig();
        TextureRenderStrategy textureRenderStrategy = this.mTRSrategy;
        if (textureRenderStrategy != null) {
            this.mAsyncInitEffect = textureRenderStrategy.getAsyncEffect(effectConfig);
        }
        if (this.mEffectBundle.isEmpty() && this.mAsyncInitEffect) {
            if (z && this.mAsyncInitSR) {
                effectConfig.setEffectOpen(5, 1);
            }
            if (!this.mTextureRenderer.isEffectAvailable(effectConfig, 0)) {
                if (z) {
                    this.mUseSRTexture = false;
                    return;
                }
                return;
            }
        } else if (this.mEffectBundle.isEmpty() && z && this.mAsyncInitSR && !this.mTextureRenderer.isSRRenderAvaiable(0)) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(TAG, "sr instance not exist, useSR:" + z + ", asyncInitSR:" + this.mAsyncInitSR);
            }
            this.mUseSRTexture = false;
            this.mSRStrategy.onSRStatus(2, Error.SRInstanceNotExist);
            return;
        }
        this.mAsyncInitSR = false;
        this.mAsyncInitEffect = false;
        if (this.mTextureRenderer.isSRRenderAvaiable(0) && (this.mUseSRTexture || this.mPlayBackUsedSR)) {
            this.mPlayBackUsedSR = true;
            z = true;
        }
        VideoSurface videoSurfaceInitTextureRender = initTextureRender(z);
        if (videoSurfaceInitTextureRender == null) {
            this.mUseTextureRender = 0;
            this.mTextureRenderErrorMsg = this.mTextureRenderer.getTextureError();
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                TTVideoEngineLog.e(logcatTag(), "genOffscreenSurface failed = " + this.mTextureRenderErrorMsg);
                return;
            }
            return;
        }
        videoSurfaceInitTextureRender.ignoreSRResolutionCheck(this.mSRIgnoreRes);
        videoSurfaceInitTextureRender.setIntOption(200, this.mReRenderWhenSizeChange);
        videoSurfaceInitTextureRender.setOnDrawFrameListener(new VideoSurface.OnDrawFrameListener() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.1
            private int mUsingSr = 0;
            private int mUsingSharpe = 0;

            public AnonymousClass1() {
            }

            @Override // com.ss.texturerender.VideoSurface.OnDrawFrameListener
            public void onDraw(long j) {
                if (TTVideoEngineImpl.this.mDecodedVideoFirstFrame) {
                    TTVideoEngineImpl.access$308(TTVideoEngineImpl.this);
                    if (TTVideoEngineImpl.this.mTextureSurface != null) {
                        int intOption = TTVideoEngineImpl.this.mTextureSurface.getIntOption(6);
                        int intOption2 = TTVideoEngineImpl.this.mTextureSurface.getIntOption(15);
                        if (this.mUsingSr != intOption || this.mUsingSharpe != intOption2) {
                            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                                TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "[SRLog]using sr:" + intOption + " frameCount:" + TTVideoEngineImpl.this.mFrameCount + "usingSharpe:" + intOption2);
                            }
                            this.mUsingSr = intOption;
                            this.mUsingSharpe = intOption2;
                            TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                            if (tTVideoEngineImpl.getConfigInt(4005, tTVideoEngineImpl.mEnableDecoderRenderVC2RenderLatency) > 0) {
                                if (this.mUsingSr > 0 || this.mUsingSharpe > 0) {
                                    TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "sr latency mode");
                                    TTVideoEngineImpl.this.setIntOption(4006, 0);
                                } else {
                                    TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "non sr latency mode");
                                    TTVideoEngineImpl.this.setIntOption(4006, 1);
                                }
                            }
                            TTVideoEngineImpl.this.mSRStrategy.onSRStatus(intOption, 0);
                        }
                    }
                    TTVideoEngineImpl tTVideoEngineImpl2 = TTVideoEngineImpl.this;
                    ListenerCompact listenerCompact = tTVideoEngineImpl2.mListenerCompact;
                    if (listenerCompact != null) {
                        listenerCompact.onFrameDraw(tTVideoEngineImpl2.mFrameCount, null);
                    }
                }
                if (!TTVideoEngineImpl.this.mTextureFirstFrame && TTVideoEngineImpl.this.mDecodedVideoFirstFrame) {
                    TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "recive first frame render from texture");
                    TTVideoEngineImpl.this.mTextureFirstFrame = true;
                }
                if (TTVideoEngineImpl.this.mPlayerFirstFrame) {
                    TTVideoEngineImpl tTVideoEngineImpl3 = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl3.mTexNotifyFirstFrame || !tTVideoEngineImpl3.mShouldPlay || tTVideoEngineImpl3.getConfigInt(661, tTVideoEngineImpl3.mFirstFrameOpenTexture) == 1) {
                        return;
                    }
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                        TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "render start by texture, state =" + TTVideoEngineImpl.this.mPlaybackState);
                    }
                    TTVideoEngineImpl.this._renderStart();
                }
            }
        });
        videoSurfaceInitTextureRender.setOnErrorListener(new VideoSurface.OnErrorListener() { // from class: com.ss.ttvideoengine.O0o0oůO0o0oͻů
            @Override // com.ss.texturerender.VideoSurface.OnErrorListener
            public final void onError(int i) {
                TTVideoEngineImpl.m13195O0o0OO0o0O(this.f14944oOooOoOooO, i);
            }
        });
        videoSurfaceInitTextureRender.setIntOption(34, this.mEnableTextureRenderNoRenderCheck);
        if (getConfigInt(4009, this.mTextureRenderForbidReuseVideoSurfaceTexture) > 0) {
            videoSurfaceInitTextureRender.setIntOption(116, this.mHardwareDecodeEnablePlayer2 <= 0 ? 1 : 0);
        }
        if (getConfigInt(4010, this.mTextureRenderForbidForbidReuseTexture) > 0) {
            videoSurfaceInitTextureRender.setIntOption(117, this.mHardwareDecodeEnablePlayer2 <= 0 ? 1 : 0);
        }
        videoSurfaceInitTextureRender.setNoRenderListener(new VideoSurface.OnNoRenderListener() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.2
            public AnonymousClass2() {
            }

            @Override // com.ss.texturerender.VideoSurface.OnNoRenderListener
            public void onNoRenderEnd(int i) {
                if (TTVideoEngineImpl.this.mLogger != null) {
                    TTVideoEngineImpl.this.mLogger.AVNoRenderEnd(0);
                }
            }

            @Override // com.ss.texturerender.VideoSurface.OnNoRenderListener
            public void onNoRenderStart(int i) {
                if (TTVideoEngineImpl.this.mLogger != null) {
                    TTVideoEngineImpl.this.mLogger.AVNoRenderStart(0, VideoEventOneNoRender.unifyReason(i));
                }
            }
        });
        videoSurfaceInitTextureRender.setOnSetSurfaceListener(new VideoSurface.OnSetSurfaceListener() { // from class: com.ss.ttvideoengine.O0oO0űO0oO0ƙű
            @Override // com.ss.texturerender.VideoSurface.OnSetSurfaceListener
            public final int onSetSurface(VideoSurface videoSurface, Surface surface) {
                return TTVideoEngineImpl.m13189O00ooO00oo(this.f14945oOooOoOooO, videoSurface, surface);
            }
        });
        videoSurfaceInitTextureRender.setIntOption(3, 1);
        videoSurfaceInitTextureRender.setIntOption(2, getConfigInt(650, this.mOverlayMode) == 2 ? 1 : 0);
        videoSurfaceInitTextureRender.setIntOption(150, this.mEnableTextureRenderNativeWindow);
        videoSurfaceInitTextureRender.setIntOption(149, this.mEnableFrameCallbackInRenderThread);
        while (!this.mEffectBundle.isEmpty()) {
            videoSurfaceInitTextureRender.setEffect(this.mEffectBundle.poll());
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "get a surface = " + videoSurfaceInitTextureRender);
        }
        this.mTextureSurface = videoSurfaceInitTextureRender;
        String stringOption = videoSurfaceInitTextureRender.getStringOption(119);
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setStringOption(161, stringOption);
        }
        if (shouldStartTextureRenderCheck()) {
            videoSurfaceInitTextureRender.setIntOption(33, 1);
        }
        setSurfaceDimensionsToTextureRender();
        resetTexture();
    }

    private boolean shouldStartTextureRenderCheck() {
        return (this.mTextureSurface == null || this.mRadioModeEnable == 1 || this.mEnableTextureRenderNoRenderCheck != 1 || this.mSeeking || this.mSeamSwitchingResolution || this.mLoadState != 1 || this.mPlaybackState != 1) ? false : true;
    }

    public void showLongLog(String str) {
        if (this.mEnableTmpLog != 1) {
            return;
        }
        if (str != null) {
            int length = str.length();
            int iMin = MAX_LOG_LINE_LENGTH;
            if (length > MAX_LOG_LINE_LENGTH) {
                int length2 = str.length();
                int i = 0;
                while (iMin < length2) {
                    TTVideoEngineLog.d(logcatTag(), str.substring(i, iMin));
                    i += MAX_LOG_LINE_LENGTH;
                    iMin = Math.min(iMin + MAX_LOG_LINE_LENGTH, length2);
                }
                TTVideoEngineLog.i(logcatTag(), str.substring(i, iMin));
                return;
            }
        }
        TTVideoEngineLog.i(logcatTag(), str);
    }

    public void _configResolution(Resolution resolution, Map<Integer, String> map) throws NumberFormatException {
        Resolution resolution2;
        IVideoModel iVideoModel;
        IVideoInfo iVideoInfoSelectBitrate;
        Map<Integer, String> map2;
        Resolution resolution3 = Resolution.Auto;
        if (resolution != resolution3 || FeatureManager.hasPermission("abr")) {
            if (this.mSRStrategy.getSRStrategyMode() == 0 && this.mHasFirstFrameShown) {
                VideoSurface videoSurface = this.mTextureSurface;
                int intOption = videoSurface != null ? videoSurface.getIntOption(6) : 0;
                if (this.currentResolution != resolution || ((((map2 = this.currentParams) != null || map != null) && (map2 == null || !map2.equals(map))) || 1 == intOption)) {
                    this.mSRStrategy.updateConfig(SRStrategyConfig.newConfig().resolutionChanged(true));
                    this.mTextureSrOpen = 0;
                    this.mSRNotUseReason = Error.ResolutionChanged;
                    doOpenSR(0, Error.ResolutionChanged);
                }
            }
            if (this.mEnableABROpt == 1) {
                if (getConfigInt(503, this.mABRSwitchMode) == 0) {
                    int i = resolution == resolution3 ? 1 : 0;
                    TTVideoEngineLog.d(logcatTag(), "enableAbr:" + i + ", engineState:" + this.mState);
                    int i2 = this.mState;
                    if (i2 == 0 || i2 == 1) {
                        if (FeatureManager.hasPermission("abr")) {
                            this.mEnableABR = i;
                            this.mEnableHlsABR = i;
                        }
                    } else if (i2 == 3) {
                        setIntOption(1001, i);
                        setIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR, i);
                    }
                }
            } else if (getConfigInt(503, this.mABRSwitchMode) == 0 && this.mState == 3) {
                setIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR, resolution == resolution3 ? 1 : 0);
            }
            if (resolution != resolution3 || this.mEnableGearStrategyV2 != 1 || (iVideoModel = this.mVideoModel) == null || (iVideoInfoSelectBitrate = GearStrategySC.selectBitrate(iVideoModel, 1, this.mGearStrategyExtraParams, null)) == null) {
                resolution2 = resolution;
            } else {
                resolution2 = iVideoInfoSelectBitrate.getResolution();
                this.currentResolution = resolution2;
                this.currentParams = TTVideoEngineHelper.paramsFromVideoInfo(iVideoInfoSelectBitrate);
            }
            if (resolution2 != resolution3) {
                int i3 = this.mState;
                if (i3 != 0 && i3 != 1 && !this.mIsPlayComplete) {
                    if (i3 == 3) {
                        if (this.mLooperThread.checkEngineLooperThread(false)) {
                            this.mLooperThread.postEngineMessage(8, 0, 0, resolution2, map);
                            return;
                        } else {
                            _switchToResolution(resolution2, map);
                            return;
                        }
                    }
                    return;
                }
                Resolution resolution4 = resolution2;
                this.lastResolution = resolution4;
                this.currentResolution = resolution4;
                this.currentParams = map;
                if (TextUtils.isEmpty(this.mDirectURL) && TextUtils.isEmpty(this.mLocalURL)) {
                    this.mLogger.configResolution(_resolutionToString(resolution4), _resolutionToString(resolution4));
                }
            }
        }
    }

    public void _doClearTextureRef() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setSurface(null);
        }
        releaseTextureRenderRef();
    }

    public void _doEnableABR() {
        if (this.mEnableABR != 1 && this.mEnableHlsABR != 1) {
            IABRModule iABRModule = this.mABRModule;
            if (iABRModule != null) {
                iABRModule.stop();
                IVideoEventLogger iVideoEventLogger = this.mLogger;
                if (iVideoEventLogger != null) {
                    iVideoEventLogger.setIsEnableABR(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this.mABRModule == null) {
            this.mABRModule = _initABRModule(this.mVideoModel);
        }
        if (this.mABRModule == null || !isSupportSeamlessSwitch(this.mVideoModel)) {
            return;
        }
        this.mABRModule.start(TTVideoEngine.sABRAlgorithmType, this.mABRTimerIntervalMilliseconds);
        IVideoEventLogger iVideoEventLogger2 = this.mLogger;
        if (iVideoEventLogger2 != null) {
            iVideoEventLogger2.setIsEnableABR(1);
        }
    }

    public int _doGetCurrentPlaybackTime() {
        int i_getPlayerTime = (this.mSeamSwitchingResolution || (this.mSeekMode == 0 && this.mSeeking)) ? this.mLastPlaybackTime : _getPlayerTime();
        _updateCurrentInfoToMDL(i_getPlayerTime);
        return i_getPlayerTime;
    }

    public float _doGetFloatOption(int i) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        try {
        } catch (Throwable th) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(th);
            }
        }
        if (i == 70) {
            if (this.mContainerFPS <= 0.0f && mediaPlayer != null) {
                this.mContainerFPS = mediaPlayer.getFloatOption(151, 0.0f);
            }
            return this.mContainerFPS;
        }
        if (i == 71) {
            if (mediaPlayer != null) {
                return mediaPlayer.getFloatOption(150, 0.0f);
            }
            return 0.0f;
        }
        if (i != 474) {
            return super.getFloatOption(i);
        }
        TTTestSpeedListener tTTestSpeedListener = this.mTTSpeedListener;
        if (tTTestSpeedListener == null) {
            return 0.0f;
        }
        return tTTestSpeedListener.mAverageDownloadSpeed;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int _doGetIntOption(int i) {
        VideoInfo videoInfo;
        if (this.mConfigCenterVersion > 0) {
            return _doGetIntOption2(i);
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        int i2 = 1;
        try {
            if (i != 0) {
                if (i != 4) {
                    if (i == 58) {
                        if (this.mVideoCodecProfile == -1 && mediaPlayer != null) {
                            this.mVideoCodecProfile = mediaPlayer.getIntOption(403, -1);
                        }
                        return this.mVideoCodecProfile;
                    }
                    if (i == 59) {
                        if (this.mAudioCodecProfile == -1 && mediaPlayer != null) {
                            this.mAudioCodecProfile = mediaPlayer.getIntOption(402, -1);
                        }
                        return this.mAudioCodecProfile;
                    }
                    if (i == 83) {
                        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
                        if (iPlayDurationManager != null) {
                            return (int) iPlayDurationManager.getWiredPlayedDuration();
                        }
                    } else if (i == 84) {
                        IPlayDurationManager iPlayDurationManager2 = this.mPlayDuration;
                        if (iPlayDurationManager2 != null) {
                            return (int) iPlayDurationManager2.getWirelessPlayedDuration(this.mContext);
                        }
                    } else {
                        if (i == 301) {
                            return this.mP2PCDNType;
                        }
                        if (i == 302) {
                            return this.mForbidP2P;
                        }
                        if (i == 424) {
                            return this.mHijackRetryMainDNSType;
                        }
                        if (i == 425) {
                            return this.mHijackRetryBackupDNSType;
                        }
                        if (i != 700) {
                            if (i != 701) {
                                if (i == 1416) {
                                    return this.mBindCore;
                                }
                                if (i == 1417) {
                                    return this.mCheckSilenceInterval;
                                }
                                if (i == 5034) {
                                    if (mediaPlayer == null) {
                                        return 0;
                                    }
                                    int intOption = mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_TRC, -1);
                                    if (intOption != 16 && intOption != 18) {
                                        i2 = 0;
                                    }
                                    return i2;
                                }
                                if (i == 5035) {
                                    if (getIntOption(TTVideoEngineInterface.PLAYER_OPTION_IS_HDR_SOURCE) == 0) {
                                        return 0;
                                    }
                                    return ((getIntOption(43) == 2) == true && (getIntOption(1071) == 4) == true) ? 1 : 0;
                                }
                                switch (i) {
                                    case 4:
                                        break;
                                    case 26:
                                        return this.mReuseSocket;
                                    case 29:
                                    case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR /* 494 */:
                                        return this.mEnableABR;
                                    case 33:
                                        return this.mBashEnabled ? 1 : 0;
                                    case 52:
                                        return this.mSeamSwitchingResolution ? this.mLastPlaybackTime : _getPlayerTime();
                                    case 160:
                                        return this.mDataLoaderEnable;
                                    case 199:
                                        return this.mUseTextureRender;
                                    case 313:
                                        return this.mCheckHijack ? 1 : 0;
                                    case 343:
                                        if (mediaPlayer != null) {
                                            return mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_TYPE, 0);
                                        }
                                        break;
                                    case 371:
                                        if (mediaPlayer != null) {
                                            return mediaPlayer.getIntOption(540, -1);
                                        }
                                        break;
                                    case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_OPEN_BARRAGE_MASK /* 499 */:
                                        return this.mEnableBarrageMask;
                                    case 512:
                                        return this.mEnableAIBarrage;
                                    case 525:
                                        return this.mABRSpeedPredictOutType;
                                    case 530:
                                        return this.mCurrentSubId;
                                    case 533:
                                        return this.mEnableSub;
                                    case 596:
                                        return this.mSeekMode;
                                    case 650:
                                        return this.mOverlayMode;
                                    case 655:
                                        if (mediaPlayer != null) {
                                            return mediaPlayer.getIntOption(541, 0);
                                        }
                                        break;
                                    case 660:
                                        int i3 = this.mSRNotUseReason;
                                        if (i3 < 0) {
                                            return i3;
                                        }
                                        VideoSurface videoSurface = this.mTextureSurface;
                                        if (videoSurface == null) {
                                            return this.mStarted ? Error.TextureRenderNotInit : Error.PlayNotCall;
                                        }
                                        if (videoSurface.getIntOption(10) != 1) {
                                            TextureRenderManager textureRenderManager = this.mTextureRenderer;
                                            return (textureRenderManager == null || !textureRenderManager.isSRRenderAvaiable(0)) ? Error.NotInit : Error.InitedUseOtherRender;
                                        }
                                        if (this.mTextureSurface.getIntOption(6) == 1) {
                                            return 0;
                                        }
                                        return Error.UserNotCallOpen;
                                    case 667:
                                        IVideoModel iVideoModel = this.mVideoModel;
                                        if (iVideoModel == null || (videoInfo = iVideoModel.getVideoInfo(this.currentResolution, 0, (Map<Integer, String>) null)) == null) {
                                            return 0;
                                        }
                                        return videoInfo.getValueInt(41);
                                    case 1001:
                                        return this.mEnableHlsABR;
                                    case 1071:
                                        if (this.mTextureSurface != null) {
                                            return 0;
                                        }
                                        if (mediaPlayer != null) {
                                            return mediaPlayer.getIntOption(139, -1);
                                        }
                                        return -1;
                                    case TTVideoEngineInterface.PLAYER_OPTION_GET_FORMAT_TYPE /* 1403 */:
                                        IVideoEventLogger iVideoEventLogger = this.mLogger;
                                        if (iVideoEventLogger != null) {
                                            return iVideoEventLogger.getIntOption(49);
                                        }
                                        break;
                                    case TTVideoEngineInterface.PLAYER_OPTION_INT_ALLOW_ALL_EXTENSIONS /* 1405 */:
                                        return this.mAllowAllExtensions;
                                    case TTVideoEngineInterface.PLAYER_OPTION_INT_ENABLE_SOURCE_REFRESH_STRATEGY /* 1420 */:
                                        return this.mEnableSourceRefreshStrategy ? 1 : 0;
                                    case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_HLSPROXY_VV /* 5022 */:
                                        return this.mHlsProxyVVEnable;
                                    default:
                                        switch (i) {
                                            case 40:
                                                IVideoEventLogger iVideoEventLogger2 = this.mLogger;
                                                if (iVideoEventLogger2 != null) {
                                                    return iVideoEventLogger2.getCurDecoderBufferCount();
                                                }
                                                break;
                                            case 41:
                                                IVideoEventLogger iVideoEventLogger3 = this.mLogger;
                                                if (iVideoEventLogger3 != null) {
                                                    return (int) iVideoEventLogger3.getCurDecoderBufferAccuT();
                                                }
                                                break;
                                            case 42:
                                                if (mediaPlayer != null) {
                                                    return mediaPlayer.getIntOption(153, -1);
                                                }
                                                break;
                                            case 43:
                                                if (this.mVideoCodecType < 0 && mediaPlayer != null) {
                                                    this.mVideoCodecType = mediaPlayer.getIntOption(157, -1);
                                                }
                                                return this.mVideoCodecType;
                                            case 44:
                                                if (this.mAudioCodecType < 0 && mediaPlayer != null) {
                                                    this.mAudioCodecType = mediaPlayer.getIntOption(158, -1);
                                                }
                                                return this.mAudioCodecType;
                                            case 45:
                                                if (this.mVideoCodecID < 0 && mediaPlayer != null) {
                                                    this.mVideoCodecID = mediaPlayer.getIntOption(141, -1);
                                                }
                                                return this.mVideoCodecID;
                                            case 46:
                                                if (this.mAudioCodecID < 0 && mediaPlayer != null) {
                                                    this.mAudioCodecID = mediaPlayer.getIntOption(140, -1);
                                                }
                                                return this.mAudioCodecID;
                                            default:
                                                switch (i) {
                                                    case 256:
                                                        if (mediaPlayer != null) {
                                                            return mediaPlayer.getIntOption(989, 0);
                                                        }
                                                        break;
                                                    case 257:
                                                        return this.mEnablePlaySpeedExtend;
                                                    case 258:
                                                        return this.mEnableMasterM3u8Optimize;
                                                    default:
                                                        return super.getIntOption(i);
                                                }
                                        }
                                }
                            } else if (mediaPlayer != null) {
                                return mediaPlayer.getIntOption(569, -1);
                            }
                        } else if (mediaPlayer != null) {
                            return mediaPlayer.getIntOption(961, -1);
                        }
                    }
                }
                return this.mLayoutType;
            }
            if (mediaPlayer != null) {
                return mediaPlayer.getIntOption(24, -1);
            }
        } catch (Throwable th) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(th);
            }
        }
        return -1;
    }

    public int _doGetIntOption2(int i) {
        VideoInfo videoInfo;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        int i2 = 1;
        try {
            if (i != 0) {
                if (i != 4) {
                    if (i == 58) {
                        if (this.mVideoCodecProfile == -1 && mediaPlayer != null) {
                            this.mVideoCodecProfile = mediaPlayer.getIntOption(403, -1);
                        }
                        return this.mVideoCodecProfile;
                    }
                    if (i == 59) {
                        if (this.mAudioCodecProfile == -1 && mediaPlayer != null) {
                            this.mAudioCodecProfile = mediaPlayer.getIntOption(402, -1);
                        }
                        return this.mAudioCodecProfile;
                    }
                    if (i == 83) {
                        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
                        if (iPlayDurationManager != null) {
                            return (int) iPlayDurationManager.getWiredPlayedDuration();
                        }
                    } else if (i == 84) {
                        IPlayDurationManager iPlayDurationManager2 = this.mPlayDuration;
                        if (iPlayDurationManager2 != null) {
                            return (int) iPlayDurationManager2.getWirelessPlayedDuration(this.mContext);
                        }
                    } else if (i != 700) {
                        if (i != 701) {
                            if (i == 5034) {
                                if (mediaPlayer == null) {
                                    return 0;
                                }
                                int intOption = mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_TRC, -1);
                                if (intOption != 16 && intOption != 18) {
                                    i2 = 0;
                                }
                                return i2;
                            }
                            if (i == 5035) {
                                if (getIntOption(TTVideoEngineInterface.PLAYER_OPTION_IS_HDR_SOURCE) == 0) {
                                    return 0;
                                }
                                return ((getIntOption(43) == 2) && (getIntOption(1071) == 4)) ? 1 : 0;
                            }
                            switch (i) {
                                case 4:
                                    break;
                                case 29:
                                case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR /* 494 */:
                                    return this.mEnableABR;
                                case 52:
                                    return this.mSeamSwitchingResolution ? this.mLastPlaybackTime : _getPlayerTime();
                                case 199:
                                    return this.mUseTextureRender;
                                case 256:
                                    if (mediaPlayer != null) {
                                        return mediaPlayer.getIntOption(989, 0);
                                    }
                                    break;
                                case 301:
                                    return this.mP2PCDNType;
                                case 343:
                                    if (mediaPlayer != null) {
                                        return mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_TYPE, 0);
                                    }
                                    break;
                                case 371:
                                    if (mediaPlayer != null) {
                                        return mediaPlayer.getIntOption(540, -1);
                                    }
                                    break;
                                case 530:
                                    return this.mCurrentSubId;
                                case 533:
                                    return this.mEnableSub;
                                case 596:
                                    return this.mSeekMode;
                                case 655:
                                    if (mediaPlayer != null) {
                                        return mediaPlayer.getIntOption(541, 0);
                                    }
                                    break;
                                case 660:
                                    int i3 = this.mSRNotUseReason;
                                    if (i3 < 0) {
                                        return i3;
                                    }
                                    VideoSurface videoSurface = this.mTextureSurface;
                                    if (videoSurface == null) {
                                        return this.mStarted ? Error.TextureRenderNotInit : Error.PlayNotCall;
                                    }
                                    if (videoSurface.getIntOption(10) != 1) {
                                        TextureRenderManager textureRenderManager = this.mTextureRenderer;
                                        return (textureRenderManager == null || !textureRenderManager.isSRRenderAvaiable(0)) ? Error.NotInit : Error.InitedUseOtherRender;
                                    }
                                    if (this.mTextureSurface.getIntOption(6) == 1) {
                                        return 0;
                                    }
                                    return Error.UserNotCallOpen;
                                case 667:
                                    IVideoModel iVideoModel = this.mVideoModel;
                                    if (iVideoModel == null || (videoInfo = iVideoModel.getVideoInfo(this.currentResolution, 0, (Map<Integer, String>) null)) == null) {
                                        return 0;
                                    }
                                    return videoInfo.getValueInt(41);
                                case 1001:
                                    return this.mEnableHlsABR;
                                case 1071:
                                    if (this.mTextureSurface != null) {
                                        return 0;
                                    }
                                    if (mediaPlayer != null) {
                                        return mediaPlayer.getIntOption(139, -1);
                                    }
                                    return -1;
                                case TTVideoEngineInterface.PLAYER_OPTION_GET_FORMAT_TYPE /* 1403 */:
                                    IVideoEventLogger iVideoEventLogger = this.mLogger;
                                    if (iVideoEventLogger != null) {
                                        return iVideoEventLogger.getIntOption(49);
                                    }
                                    break;
                                default:
                                    switch (i) {
                                        case 40:
                                            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
                                            if (iVideoEventLogger2 != null) {
                                                return iVideoEventLogger2.getCurDecoderBufferCount();
                                            }
                                            break;
                                        case 41:
                                            IVideoEventLogger iVideoEventLogger3 = this.mLogger;
                                            if (iVideoEventLogger3 != null) {
                                                return (int) iVideoEventLogger3.getCurDecoderBufferAccuT();
                                            }
                                            break;
                                        case 42:
                                            if (mediaPlayer != null) {
                                                return mediaPlayer.getIntOption(153, -1);
                                            }
                                            break;
                                        case 43:
                                            if (this.mVideoCodecType < 0 && mediaPlayer != null) {
                                                this.mVideoCodecType = mediaPlayer.getIntOption(157, -1);
                                            }
                                            return this.mVideoCodecType;
                                        case 44:
                                            if (this.mAudioCodecType < 0 && mediaPlayer != null) {
                                                this.mAudioCodecType = mediaPlayer.getIntOption(158, -1);
                                            }
                                            return this.mAudioCodecType;
                                        case 45:
                                            if (this.mVideoCodecID < 0 && mediaPlayer != null) {
                                                this.mVideoCodecID = mediaPlayer.getIntOption(141, -1);
                                            }
                                            return this.mVideoCodecID;
                                        case 46:
                                            if (this.mAudioCodecID < 0 && mediaPlayer != null) {
                                                this.mAudioCodecID = mediaPlayer.getIntOption(140, -1);
                                            }
                                            return this.mAudioCodecID;
                                        default:
                                            return super.getIntOption(i);
                                    }
                            }
                        } else if (mediaPlayer != null) {
                            return mediaPlayer.getIntOption(569, -1);
                        }
                    } else if (mediaPlayer != null) {
                        return mediaPlayer.getIntOption(961, -1);
                    }
                }
                return this.mLayoutType;
            }
            if (mediaPlayer != null) {
                return mediaPlayer.getIntOption(24, -1);
            }
        } catch (Throwable th) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(th);
            }
        }
        return -1;
    }

    public long _doGetLongOption(int i) {
        if (this.mConfigCenterVersion > 0) {
            return _doGetLongOption2(i);
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        try {
            if (i != 81) {
                if (i != 315) {
                    if (i == 461) {
                        return this.mVideoPreloadSize;
                    }
                    if (i == 950) {
                        return this.mSendEngineMsgTimeout;
                    }
                    if (i == 614) {
                        long j = this.mPlayStartTime;
                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                            TTVideoEngineLog.i(logcatTag(), "get mPlayStartTime:" + j);
                        }
                        return j;
                    }
                    if (i == 615) {
                        long j2 = this.mRenderStartTime;
                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                            TTVideoEngineLog.i(logcatTag(), "get mRenderStartTime:" + j2);
                        }
                        return j2;
                    }
                    switch (i) {
                        case 60:
                            if (this.mBitrate < 0 && mediaPlayer != null) {
                                this.mBitrate = mediaPlayer.getLongOption(171, 0L);
                            }
                            return this.mBitrate;
                        case 61:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getLongOption(73, 0L);
                            }
                            break;
                        case 62:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getLongOption(72, 0L);
                            }
                            break;
                        case 63:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getLongOption(63, -1L);
                            }
                            break;
                        case 64:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RATE, -1L);
                            }
                            break;
                        default:
                            return super.getLongOption(i);
                    }
                } else if (mediaPlayer != null) {
                    return mediaPlayer.getLongOption(46, 0L);
                }
            } else if (mediaPlayer != null) {
                long longOption = mediaPlayer.getLongOption(240, 0L);
                TTVideoEngineLog.i(logcatTag(), "get value of KeyIsLastBufferSizeU64: " + longOption);
                return longOption;
            }
        } catch (Throwable th) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(th);
            }
        }
        return -1L;
    }

    public long _doGetLongOption2(int i) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        try {
            if (i != 81) {
                if (i != 315) {
                    if (i == 461) {
                        return this.mVideoPreloadSize;
                    }
                    if (i == 614) {
                        long j = this.mPlayStartTime;
                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                            TTVideoEngineLog.i(logcatTag(), "get mPlayStartTime:" + j);
                        }
                        return j;
                    }
                    if (i == 615) {
                        long j2 = this.mRenderStartTime;
                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                            TTVideoEngineLog.i(logcatTag(), "get mRenderStartTime:" + j2);
                        }
                        return j2;
                    }
                    switch (i) {
                        case 60:
                            if (this.mBitrate < 0 && mediaPlayer != null) {
                                this.mBitrate = mediaPlayer.getLongOption(171, 0L);
                            }
                            return this.mBitrate;
                        case 61:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getLongOption(73, 0L);
                            }
                            break;
                        case 62:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getLongOption(72, 0L);
                            }
                            break;
                        case 63:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getLongOption(63, -1L);
                            }
                            break;
                        case 64:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RATE, -1L);
                            }
                            break;
                        default:
                            return super.getLongOption(i);
                    }
                } else if (mediaPlayer != null) {
                    return mediaPlayer.getLongOption(46, 0L);
                }
            } else if (mediaPlayer != null) {
                long longOption = mediaPlayer.getLongOption(240, 0L);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(logcatTag(), "get value of KeyIsLastBufferSizeU64: " + longOption);
                }
                return longOption;
            }
        } catch (Throwable th) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(th);
            }
        }
        return -1L;
    }

    public JSONObject _doGetPlayErrorInfo() {
        try {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null && mediaPlayer.getIntOption(5000, 0) != 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(this.mMediaPlayer.getIntOption(26, 1) == 1 ? "breakpad crash" : "simple crash", this.mMediaPlayer.getStringOption(5001));
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public String _doGetStringOption(int i) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        String string = "";
        try {
            if (i != 80) {
                if (i == 82) {
                    return TTVideoEngine.isForceUsePluginPlayer() ? MediaPlayerWrapper.getPluginVersion() : TTPlayerConfiger.getValue(14, "");
                }
                if (i == 462) {
                    Map<String, IpInfo> map = this.urlIPMap;
                    if (map != null) {
                        for (Map.Entry<String, IpInfo> entry : map.entrySet()) {
                            String key = entry.getKey();
                            IpInfo value = entry.getValue();
                            if (key != null && value != null) {
                                HashMap map2 = new HashMap();
                                map2.put(DNSParser.DNS_RESULT_IP, value.ip);
                                map2.put("dns", value.dns);
                                map2.put("dns_cache_open", Integer.valueOf(value.isDNSCacheOpen));
                                map2.put("server_dns_open", Integer.valueOf(value.isServerDNSOpen));
                                map2.put("url_desc", value.urlDesc);
                                string = map2.toString();
                            }
                        }
                        return string;
                    }
                } else if (i == 477) {
                    IVideoEventLogger iVideoEventLogger = this.mLogger;
                    if (iVideoEventLogger != null) {
                        return iVideoEventLogger.getStringOption(47);
                    }
                } else if (i != 716) {
                    if (i != 957) {
                        return super.getStringOption(i);
                    }
                    if (mediaPlayer != null) {
                        return mediaPlayer.getStringOption(1002);
                    }
                } else if (mediaPlayer != null) {
                    return mediaPlayer.getStringOption(473);
                }
            } else if (mediaPlayer != null) {
                return mediaPlayer.getStringOption(142);
            }
        } catch (Throwable th) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(th);
            }
        }
        return "";
    }

    public void _doHeartBeatThings() {
        _syncPlayInfoToMdl();
        if (getConfigInt(160, this.mDataLoaderEnable) > 0) {
            DataLoaderHelper.getDataLoader().updateCurrentNetStatus();
        }
        this.mLooperThread.postEngineMessageDelay(24, getConfigInt(657, this.mHeartBeatInterval));
    }

    public boolean _doIsMute() {
        return super.isMute();
    }

    public boolean _doIsSystemPlayer() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.isOSPlayer() || mediaPlayer.getPlayerType() == 5;
        }
        int i = this.mPlayerType;
        return i == 2 || i == 5;
    }

    public void _doMetrics() {
        int configInt;
        if (!(TTVideoEngine.sColdStartOptimize && this.mIsColdStart == 1) && (configInt = getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_METRICS_ABILITY, this.mMetrcisAbility)) > 0) {
            PlayerMetrics playerMetrics = PlayerMetrics.getInstance();
            playerMetrics.setMetricsAbilityOption(configInt);
            playerMetrics.setMetricsIntervalOption(getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_METRICS_INTERVAL, this.mMetrcisInterVal));
            playerMetrics.startMetric(this.mContext);
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.addFeature("metrics", 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void _doParseDNSComplete(java.lang.String r12) {
        /*
            r11 = this;
            boolean r0 = r11.mShouldStop
            if (r0 == 0) goto Le
            java.lang.String r12 = r11.logcatTag()
            java.lang.String r0 = "_doParseDNSComplete should stop"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.w(r12, r0)
            return
        Le:
            com.ss.ttvideoengine.log.IVideoEventLogger r0 = r11.mLogger
            if (r0 == 0) goto L1a
            long r1 = java.lang.System.currentTimeMillis()
            r3 = 0
            r0.setDNSParseTime(r1, r3)
        L1a:
            com.ss.ttvideoengine.TTVideoEngineImpl$URLInfo r0 = r11.mURLInfo
            java.lang.String r0 = r0.hostURL
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r1 = r0.getHost()
            r0 = 2
            boolean r0 = com.ss.ttvideoengine.utils.TTVideoEngineLog.isPredicateLoglevelTurnOn(r0)
            if (r0 == 0) goto L4d
            java.lang.String r0 = r11.logcatTag()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "dns success, host:"
            r2.append(r3)
            r2.append(r1)
            java.lang.String r3 = ", ip:"
            r2.append(r3)
            r2.append(r12)
            java.lang.String r2 = r2.toString()
            com.ss.ttvideoengine.utils.TTVideoEngineLog.i(r0, r2)
        L4d:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r2 = ""
            if (r0 != 0) goto L73
            com.ss.ttvideoengine.TTVideoEngineImpl$URLInfo r0 = r11.mURLInfo     // Catch: java.lang.Exception -> L60
            java.lang.String r0 = r0.hostURL     // Catch: java.lang.Exception -> L60
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.replaceFirst(r1, r12)     // Catch: java.lang.Exception -> L60
            goto L74
        L60:
            r0 = move-exception
            r3 = 6
            boolean r3 = com.ss.ttvideoengine.utils.TTVideoEngineLog.isPredicateLoglevelTurnOn(r3)
            if (r3 == 0) goto L73
            java.lang.String r3 = r11.logcatTag()
            java.lang.String r0 = r0.toString()
            com.ss.ttvideoengine.utils.TTVideoEngineLog.e(r3, r0)
        L73:
            r0 = r2
        L74:
            com.ss.ttvideoengine.net.DNSParser r3 = r11.mDNSParser
            if (r3 == 0) goto L7c
            java.lang.String r2 = r3.getTypeStr()
        L7c:
            r6 = r2
            java.util.Map<java.lang.String, com.ss.ttvideoengine.TTVideoEngineImpl$IpInfo> r2 = r11.urlIPMap
            com.ss.ttvideoengine.TTVideoEngineImpl$URLInfo r3 = r11.mURLInfo
            java.lang.String r3 = r3.hostURL
            java.lang.Object r2 = r2.get(r3)
            com.ss.ttvideoengine.TTVideoEngineImpl$IpInfo r2 = (com.ss.ttvideoengine.TTVideoEngineImpl.IpInfo) r2
            if (r2 == 0) goto L92
            r2.ip = r12
            r2.dns = r6
            r4 = r11
            r5 = r12
            goto Lb0
        L92:
            java.util.Map<java.lang.String, com.ss.ttvideoengine.TTVideoEngineImpl$IpInfo> r2 = r11.urlIPMap
            com.ss.ttvideoengine.TTVideoEngineImpl$URLInfo r3 = r11.mURLInfo
            java.lang.String r10 = r3.hostURL
            com.ss.ttvideoengine.TTVideoEngineImpl$IpInfo r3 = new com.ss.ttvideoengine.TTVideoEngineImpl$IpInfo
            com.ss.ttvideoengine.net.DNSParser r4 = r11.mDNSParser
            boolean r7 = r4.getIsUseDNSCache()
            com.ss.ttvideoengine.net.DNSParser r4 = r11.mDNSParser
            boolean r8 = r4.getIsUseServerDNS()
            java.lang.String r9 = ""
            r4 = r11
            r5 = r12
            r3.<init>(r5, r6, r7, r8, r9)
            r2.put(r10, r3)
        Lb0:
            r11._updateVU()
            com.ss.ttvideoengine.TTVideoEngineImpl$URLInfo r12 = r4.mURLInfo
            java.lang.String r12 = r12.hostURL
            r11._logFirstURL(r12)
            r11._logFirstHost(r1)
            r11._logFirstIP(r5)
            r11._playVideo(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._doParseDNSComplete(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:1316:0x1253  */
    /* JADX WARN: Removed duplicated region for block: B:1319:0x1257 A[LOOP:6: B:1317:0x1254->B:1319:0x1257, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1322:0x1268  */
    /* JADX WARN: Removed duplicated region for block: B:1330:0x12cb  */
    /* JADX WARN: Removed duplicated region for block: B:1332:0x12da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void _doParseIPAddress(com.ss.ttvideoengine.model.IVideoModel r52, com.ss.ttvideoengine.utils.Error r53) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 4957
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._doParseIPAddress(com.ss.ttvideoengine.model.IVideoModel, com.ss.ttvideoengine.utils.Error):void");
    }

    public void _doPause() {
        this.mShouldPlay = false;
        this.mLogger.pause();
        _pause();
        this.mPauseStartT = SystemClock.elapsedRealtime();
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null) {
            iPlayDurationManager.stop();
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
    }

    public void _doPlay() throws NumberFormatException {
        _initUsingHandle();
        boolean z = true;
        this.mShouldPlay = true;
        this.mShouldStop = false;
        this.mUserStopped = false;
        this.mAccumulatedErrorCount = 0;
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            iVideoModel.setUpResolution(this.mResolutionMap);
        }
        if (this.mHasComplete) {
            this.mLogger.setIntOption(14, 1);
            this.mHasComplete = false;
        }
        EngineInstanceHolder.getInstance().add(this.mEngineWrapper);
        if (!this.mIsStartPlayAutomatically && this.mPlayTime <= 0 && !this.mPrepared) {
            z = false;
        }
        _play(z);
        this.mIsPlayComplete = false;
    }

    public void _doPrepare() throws NumberFormatException {
        this.mIsStartPlayAutomatically = false;
        this.mShouldPlay = false;
        this.mShouldStop = false;
        this.mUserStopped = false;
        this.mAccumulatedErrorCount = 0;
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            iVideoModel.setUpResolution(this.mResolutionMap);
        }
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setLoggerTimes(65);
        }
        _play(false);
        this.mIsPlayComplete = false;
    }

    public void _doRefreshCpu() {
        if (!(TTVideoEngine.sColdStartOptimize && this.mIsColdStart == 1) && getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_METRICS_ABILITY, this.mMetrcisAbility) > 0) {
            PlayerMetrics playerMetrics = PlayerMetrics.getInstance();
            playerMetrics.setMetricsAbilityOption(getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_METRICS_ABILITY, this.mMetrcisAbility));
            playerMetrics.setMetricsIntervalOption(getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_METRICS_INTERVAL, this.mMetrcisInterVal));
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                playerMetrics.beginCpuRefresh(mediaPlayer.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_THREAD_TIDS));
                playerMetrics.refreshWhenBegin();
            }
        }
    }

    public void _doRelease() {
        EngineThreadPool.addExecuteTask(new VideoInfoCollector.myVideoCollectorUnregister(this.mSerial));
        this.mShouldPlay = false;
        _stop(false, 1);
        releaseTextureRenderRef();
        this.mSourceRefreshStrategy.release();
        this.mCodecStrategyAdapter.release();
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.release();
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.mMediaPlayer = null;
                throw th;
            }
            this.mMediaPlayer = null;
            _clearSurface();
        }
        IABRModule iABRModule = this.mABRModule;
        if (iABRModule != null) {
            iABRModule.release();
            this.mABRModule = null;
        }
        _doReleaseCommon();
    }

    public void _doReleaseAsync() {
        if (!isInHousePlayer()) {
            release();
            return;
        }
        EngineThreadPool.addExecuteTask(new VideoInfoCollector.myVideoCollectorUnregister(this.mSerial));
        this.mShouldPlay = false;
        _stop(false, 2);
        if (this.mMediaPlayer != null) {
            if (getConfigInt(951, this.mSurfaceHolderByKernel) != 0) {
                if (this.mSurfaceHolder != null) {
                    this.mMediaPlayer.setDisplay(null);
                }
                if (this.mSurface != null) {
                    setSurfaceHook(null);
                }
            } else if (this.mSurfaceHolder != null || this.mSurface != null) {
                setSurfaceHook(null);
            }
            releaseTextureRenderRef();
        }
        this.mSourceRefreshStrategy.release();
        this.mCodecStrategyAdapter.release();
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.mAsyncPlayer = null;
        }
        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
        IABRModule iABRModule = this.mABRModule;
        this.mMediaPlayer = null;
        this.mABRModule = null;
        if (mediaPlayer2 != null) {
            EngineThreadPool.addExecuteTask(new MyReleaseRunnable(this, mediaPlayer2, iABRModule));
        }
        _doReleaseCommon();
    }

    public void _doReleaseCommon() {
        TTVideoEngineMonitor tTVideoEngineMonitor = this.mEngineStateMonitor;
        if (tTVideoEngineMonitor != null) {
            tTVideoEngineMonitor.stopObserve(hashCode());
        }
        EngineInstanceHolder.getInstance().remove(this.mEngineWrapper);
        NetUtils.release(this.mContext);
        mdlFetcherRemove();
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null) {
            iPlayDurationManager.release();
        }
        this.mTraitObjManager.removeAll();
        this.mAudioProcessor = null;
        this.mPreloaderItem = null;
        this.mIsPreloaderItem = false;
        this.mFileKey = null;
        this.mMaskInfoInterface = null;
        this.mAIBarrageInfoInterface = null;
        this.mSubInfoInterface = null;
        this.mSubPathInfo = null;
        this.mHasSetAESrcPeak = false;
        this.mHasSetAESrcLoudness = false;
        this.mHasSetAEVolumeInfo = false;
        this.mSRNotUseReason = 0;
        this.mDisplayMode = null;
        _dataLoaderRemoveEngineRef();
        IntertrustDrmHelper intertrustDrmHelper = this.mIntertrustDrmHelper;
        if (intertrustDrmHelper != null) {
            intertrustDrmHelper.release();
            this.mIntertrustDrmHelper = null;
        }
        this.mState = 5;
        this.mLooperThread.closeEngineLooperThread();
    }

    public void _doSetAsyncInit(boolean z, int i) {
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer == null) {
            mediaPlayer = this.mMediaPlayer;
        }
        this.mAsyncInitEnable = z ? 1 : 0;
        if (this.mVideoModel != null) {
            i = -1;
        }
        this.mCodecId = i;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setAsyncInit enable:" + this.mAsyncInitEnable + " codecid:" + this.mCodecId);
        }
        if (mediaPlayer == null || this.mHardwareDecodeEnablePlayer2 != 1) {
            return;
        }
        mediaPlayer.setIntOption(181, this.mAsyncInitEnable);
        mediaPlayer.setIntOption(182, this.mCodecId);
        this.mLogger.useAsyncInit(this.mAsyncInitEnable, this.mCodecId);
    }

    public void _doSetCustomHeader(String str, String str2) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || (map = this.mHeaders) == null) {
            return;
        }
        map.put(str.substring(0, 1).toUpperCase() + str.substring(1), str2);
        if (TTVideoEngine.sDetectPrivateField) {
            this.mLogger.setPrivateFieldFlag(this.mHeaders);
        }
    }

    public void _doSetDataSource(FileDescriptor fileDescriptor) {
        _ShutdownOldSource();
        this.mPlayFd = fileDescriptor;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setSourceType(6, null);
        }
    }

    public void _doSetDirectURL(String str, String[] strArr) {
        if ((!Arrays.equals(this.mOriginalUrls, strArr) && (!TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 1L) || this.mEngineHasUsed)) || this.mForceShutDownOldSource == 1) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "set direct url:" + str);
            }
            _ShutdownOldSource();
            this.mState = 0;
            this.mFirstURL = true;
            this.mFirstIP = true;
            this.mFirstHost = true;
            this.mUserStopped = false;
            this.mLastPlaybackTime = 0;
            this.mAPIString = null;
        }
        this.mEngineHasUsed = true;
        this.mStarted = false;
        this.mIsDirectURL = true;
        this.mDirectURL = str;
        this.mDirectUrlSrc = str;
        this.mOriginalUrls = strArr;
        this.mBufferingStartT = 0L;
        this.mFileKey = null;
        Resolution resolution = Resolution.Undefine;
        this.currentResolution = resolution;
        this.mLogger.configResolution(_resolutionToString(resolution), "");
        this.mLogger.setSourceType(1, "");
    }

    public void _doSetDirectUrlUseDataLoader(String[] strArr, String str, @Nullable String str2, long j, String[] strArr2) throws NumberFormatException {
        if (strArr != null && strArr.length != 0) {
            if (!TextUtils.isEmpty(strArr[0])) {
                this.mInitialUrlBeforeMdlProxy = strArr[0];
                if (TextUtils.isEmpty(str)) {
                    _doSetDirectURL(strArr[0], strArr);
                    this.mLogger.setIntOption(174, IVideoEventLogger.MdlInvalidCode.EmptyKey.ordinal());
                } else if (getConfigInt(160, this.mDataLoaderEnable) == 0) {
                    _doSetDirectURL(strArr[0], strArr);
                    this.mLogger.setIntOption(174, IVideoEventLogger.MdlInvalidCode.OptionNotSet.ordinal());
                } else {
                    _resetUsingDataLoaderField();
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                        TTVideoEngineLog.i(logcatTag(), "setDirectUrlUseDataLoader key = " + str + ", videoId = " + str2);
                    }
                    String str_mdlUrl = _mdlUrl(str, str2, getConfigInt(161, this.mLimitMDLCacheSize), strArr, Resolution.Undefine, this.mDecryptionKey, null, null, null, j, strArr2, this.mRetryErrCnt);
                    if (!this.mFileHashs.contains(str)) {
                        this.mFileHashs.add(str);
                    }
                    if (TextUtils.isEmpty(str_mdlUrl)) {
                        _doSetDirectURL(strArr[0], strArr);
                    } else {
                        this.mVideoID = str2;
                        if (getConfigInt(606, this.mEnableDirectUrlCheck) == 1) {
                            for (String str3 : strArr) {
                                if (!URLUtil.isValidUrl(str3)) {
                                }
                            }
                            TTVideoEngineLog.e(logcatTag(), "invalid urls list, all url invalid");
                            receivedError(new Error(Error.VideoOwnPlayer, Error.InvalidUrl, "Direct url is invalid url."));
                            return;
                        }
                        _doSetDirectURL(str_mdlUrl, strArr);
                        StrategyHelper.buildMediaInfo(this.mMediaInfoMap, str2, str, strArr);
                    }
                    IVideoEventLogger iVideoEventLogger = this.mLogger;
                    if (iVideoEventLogger != null) {
                        iVideoEventLogger.setProxyUrl(str_mdlUrl);
                    }
                }
                this.mVideoID = str2;
                return;
            }
        }
        TTVideoEngineLog.e(logcatTag(), "invalid urls list, it is empty");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:2289:0x0eb0  */
    /* JADX WARN: Removed duplicated region for block: B:2515:0x1238  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void _doSetIntOption(int r20, int r21) {
        /*
            Method dump skipped, instructions count: 7128
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._doSetIntOption(int, int):void");
    }

    public void _doSetIntOption2(int i, int i2) {
        int i3 = i2;
        switch (i) {
            case 4:
                this.mLayoutType = i3;
                if (this.mTextureSurface == null) {
                    MediaPlayer mediaPlayer = this.mMediaPlayer;
                    if (mediaPlayer != null) {
                        mediaPlayer.setIntOption(36, i3);
                        break;
                    }
                } else {
                    setTextureLayoutMode(i3);
                    break;
                }
                break;
            case 5:
                if ((i3 != 1 && i3 != 2) || FeatureManager.hasPermission("vr_panorama")) {
                    this.mRenderType = i3;
                    MediaPlayer mediaPlayer2 = this.mMediaPlayer;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.setIntOption(56, i3);
                        break;
                    }
                } else {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                        TTVideoEngineLog.e(logcatTag(), "set int option failed key:" + i + " value:" + i3);
                        return;
                    }
                    return;
                }
                break;
            case 6:
                if (i3 != 0) {
                    _doSetStringOption2(1000, "h265");
                    break;
                }
                break;
            case 7:
                this.mHasSetHardWare = true;
                MediaPlayer mediaPlayer3 = this.mAsyncPlayer;
                if (mediaPlayer3 == null) {
                    mediaPlayer3 = this.mMediaPlayer;
                }
                this.mHardwareDecodeEnablePlayer2 = i3;
                this.mSettedKeys.add(Integer.valueOf(i));
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(logcatTag(), "hardware enable = " + this.mHardwareDecodeEnablePlayer2);
                }
                if (mediaPlayer3 != null) {
                    mediaPlayer3.setIntOption(59, i3);
                    break;
                }
                break;
            case 12:
                if (DataLoaderHelper.getDataLoader().getIntValue(12) == 200) {
                    i3 = 0;
                }
                this.mNetworkTimeout = i3;
                MediaPlayer mediaPlayer4 = this.mMediaPlayer;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.setIntOption(9, 1000000 * i3);
                }
                this.mLogger.setIntOption(25, i3);
                break;
            case 20:
                this.mDisableAccurateStart = i3;
                this.mLogger.setDisableAccurateStart(i3);
                MediaPlayer mediaPlayer5 = this.mMediaPlayer;
                if (mediaPlayer5 != null) {
                    mediaPlayer5.setIntOption(133, i3);
                    break;
                }
                break;
            case 21:
                if (i3 != 1) {
                    this.mUseVideoModelCache = false;
                    break;
                } else {
                    this.mUseVideoModelCache = true;
                    this.mVideoModelCache = VideoModelCache.getInstance();
                    VideoModelDBManager.getInstance(this.mContext);
                    break;
                }
            case 22:
                VideoModelCache videoModelCache = this.mVideoModelCache;
                if (videoModelCache != null) {
                    videoModelCache.setTimeOutInSec(i3);
                    break;
                }
                break;
            case 23:
                VideoModelCache videoModelCache2 = this.mVideoModelCache;
                if (videoModelCache2 != null) {
                    videoModelCache2.setCacheNb(i3);
                    break;
                }
                break;
            case 29:
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR /* 494 */:
                if (!FeatureManager.hasPermission("abr")) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                        TTVideoEngineLog.e(logcatTag(), "set int option failed key:" + i + " value:" + i3);
                        return;
                    }
                    return;
                }
                this.mEnableABR = i3;
                _doEnableABR();
                MediaPlayer mediaPlayer6 = this.mMediaPlayer;
                if (mediaPlayer6 != null) {
                    mediaPlayer6.setIntOption(172, this.mEnableABR);
                    break;
                }
                break;
            case 31:
                MediaPlayer mediaPlayer7 = this.mMediaPlayer;
                if (mediaPlayer7 != null) {
                    mediaPlayer7.setIntOption(59, i3);
                    break;
                }
                break;
            case 199:
                this.mUseTextureRender = i3;
                DisplayMode displayMode = this.mDisplayMode;
                if (displayMode != null) {
                    displayMode.setEnable(i3 == 0 || this.mUseEngineDisplayMode);
                }
                if (i3 != 1) {
                    this.mTextureSurface = null;
                    break;
                } else {
                    MediaPlayer mediaPlayer8 = this.mAsyncPlayer;
                    if (mediaPlayer8 == null) {
                        mediaPlayer8 = this.mMediaPlayer;
                    }
                    if (mediaPlayer8 != null && this.mTextureSurface == null && (this.mEngineConfig.getIntOption(4014) <= 0 || this.mHardwareDecodeEnablePlayer2 != 0 || this.mRenderType != 5)) {
                        setupTextureRender();
                        VideoSurface videoSurface = this.mTextureSurface;
                        if (videoSurface != null) {
                            videoSurface.updateTexDimension(getVideoWidth(), getVideoHeight());
                        }
                        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
                        if (surfaceHolder == null) {
                            Surface surface = this.mSurface;
                            if (surface != null) {
                                setSurfaceHook(surface);
                                break;
                            }
                        } else {
                            setSurfaceHook(surfaceHolder.getSurface());
                            break;
                        }
                    }
                }
                break;
            case 201:
                this.mTestNetSpeedDiff = i3;
                if (i3 < 500) {
                    this.mTestNetSpeedDiff = 500;
                    TTVideoEngineLog.e(TAG, "setIntOption: netspeed diff is less than 500ms,set it to 500ms");
                }
                MediaPlayer mediaPlayer9 = this.mMediaPlayer;
                if (mediaPlayer9 != null) {
                    mediaPlayer9.setIntOption(66, this.mTestNetSpeedDiff);
                    break;
                }
                break;
            case 206:
                IVideoEventLogger iVideoEventLogger = this.mLogger;
                if (iVideoEventLogger != null) {
                    iVideoEventLogger.didSentEvent(i3);
                    break;
                }
                break;
            case 301:
                if (!FeatureManager.hasPermission("pcdn")) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                        TTVideoEngineLog.e(logcatTag(), "set int option failed key:" + i + " value:" + i3);
                        return;
                    }
                    return;
                }
                this.mP2PCDNType = i3;
                break;
            case 320:
            case 472:
                this.mOutputLog = i3;
                MediaPlayer mediaPlayer10 = this.mMediaPlayer;
                if (mediaPlayer10 != null) {
                    mediaPlayer10.setIntOption(223, i3);
                }
                DataLoaderHelper.getDataLoader().setIntValue(512, i3);
                break;
            case 322:
                this.mNotifyBufferingDirectly = i3;
                MediaPlayer mediaPlayer11 = this.mMediaPlayer;
                if (mediaPlayer11 != null) {
                    mediaPlayer11.setIntOption(211, i3);
                }
                this.mLogger.setIntOption(26, i3);
                break;
            case 341:
                this.mPlayerViewWidth = i3;
                IABRModule iABRModule = this.mABRModule;
                if (iABRModule != null) {
                    iABRModule.setIntOptionForKey(6, i3);
                }
                IVideoEventLogger iVideoEventLogger2 = this.mLogger;
                if (iVideoEventLogger2 != null) {
                    iVideoEventLogger2.setPlayerViewSize(i3, 0);
                    break;
                }
                break;
            case 342:
                this.mPlayerViewHeight = i3;
                IABRModule iABRModule2 = this.mABRModule;
                if (iABRModule2 != null) {
                    iABRModule2.setIntOptionForKey(7, i3);
                }
                IVideoEventLogger iVideoEventLogger3 = this.mLogger;
                if (iVideoEventLogger3 != null) {
                    iVideoEventLogger3.setPlayerViewSize(0, i3);
                    break;
                }
                break;
            case 372:
                this.mCloseRenderStartMsgOnSwitchResolutionDone = i3 != 0;
                break;
            case 411:
                TTPlayerConfiger.setValue(24, i3);
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_SET_VOICE /* 430 */:
                this.mVoiceType = i3;
                MediaPlayer mediaPlayer12 = this.mMediaPlayer;
                if (mediaPlayer12 != null) {
                    mediaPlayer12.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE, i3);
                    break;
                }
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_h266 /* 432 */:
                if (i3 != 0) {
                    _doSetStringOption2(1000, "h266");
                    break;
                }
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_AUDIO_PROCESSOR_ASYNC /* 442 */:
                this.mAsyncSetAudioProcessor = i3;
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_HLS_CHOOSE_STREAM_ASYNC /* 444 */:
                this.mAsyncSetHLSChooseStream = i3;
                break;
            case 460:
                this.mHardwareDropNonRef = i3;
                MediaPlayer mediaPlayer13 = this.mMediaPlayer;
                if (mediaPlayer13 != null) {
                    mediaPlayer13.setIntOption(252, i3);
                }
                this.mLogger.setIntOption(32, this.mHardwareDropNonRef);
                break;
            case 470:
                TTVideoEngineConfig.openPerformanceUtils = i3 == 1;
                break;
            case 471:
                return;
            case 480:
                if (!FeatureManager.hasPermission(FeatureManager.AUDIO_ONLY)) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                        TTVideoEngineLog.e(logcatTag(), "set int option failed key:" + i + " value:" + i3);
                        return;
                    }
                    return;
                }
                this.mRadioModeEnable = i3;
                this.mLastSwitchRadioModeTime = System.currentTimeMillis();
                MediaPlayer mediaPlayer14 = this.mMediaPlayer;
                if (mediaPlayer14 != null) {
                    mediaPlayer14.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE, i3);
                }
                this.mLogger.setIntOption(45, i3);
                this.mLogger.setIntOption(11, i3);
                if (!shouldStartTextureRenderCheck()) {
                    VideoSurface videoSurface2 = this.mTextureSurface;
                    if (videoSurface2 != null && i3 == 1) {
                        videoSurface2.setIntOption(33, 0);
                        break;
                    }
                } else {
                    this.mTextureSurface.setIntOption(33, 1);
                    break;
                }
                break;
            case 504:
                this.mABRSwitchCSModel = i3;
                ABRConfig.setSwitchModel(i3);
                break;
            case 505:
                this.mABRStartupModel = i3;
                ABRConfig.setStartupModel(i3);
                break;
            case 506:
                this.mABRFixedLevel = i3;
                ABRConfig.setFixedLevel(i3);
                break;
            case 510:
                if (!FeatureManager.hasPermission(FeatureManager.SUBTITLE_MASK)) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                        TTVideoEngineLog.e(logcatTag(), "set int option failed key:" + i + " value:" + i3);
                        return;
                    }
                    return;
                }
                this.mEnableMaskThread = i3;
                IVideoEventLogger iVideoEventLogger4 = this.mLogger;
                if (iVideoEventLogger4 != null) {
                    iVideoEventLogger4.setIntOption(46, i3);
                    break;
                }
                break;
            case 521:
                this.mStandAlongAbrStartUp = i3;
                if (i3 > 0 && this.mEnableABR == 0 && this.mEnableHlsABR == 0) {
                    TTVideoEngine.sABRAlgorithmType = 4;
                    break;
                }
                break;
            case 522:
                this.mEnableSpeedReport = i3 != 0;
                this.mLogger.setIntOption(18, i3);
                break;
            case 523:
                TTVideoEngine.sReportSpeedInfoMaxWindowSize = i3;
                this.mLogger.setIntOption(19, i3);
                break;
            case 530:
                this.mCurrentSubId = i3;
                if (this.mMediaPlayer != null && this.mLogger != null) {
                    _sendMdlSubtitleCacheMsg(i3);
                    this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_SUBID, i3);
                    this.mLogger.addSubtitleSwitchTime();
                    break;
                }
                break;
            case 533:
                this.mEnableSub = i3;
                MediaPlayer mediaPlayer15 = this.mMediaPlayer;
                if (mediaPlayer15 != null) {
                    mediaPlayer15.setIntOption(618, i3);
                }
                IVideoEventLogger iVideoEventLogger5 = this.mLogger;
                if (iVideoEventLogger5 != null) {
                    iVideoEventLogger5.setIntOption(49, i3);
                    break;
                }
                break;
            case 534:
                if (!FeatureManager.hasPermission(FeatureManager.SUBTITLE_MASK)) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                        TTVideoEngineLog.e(logcatTag(), "set int option failed key:" + i + " value:" + i3);
                        return;
                    }
                    return;
                }
                this.mEnableSubThread = i3;
                IVideoEventLogger iVideoEventLogger6 = this.mLogger;
                if (iVideoEventLogger6 != null) {
                    iVideoEventLogger6.setIntOption(47, i3);
                    break;
                }
                break;
            case 574:
                this.mABRStartupSpeedType = i3;
                GracieSelector.setSpeedType(i3);
                break;
            case 596:
                if (isPlayerSupportSeekMode()) {
                    this.mSeekMode = i3;
                    break;
                }
                break;
            case 604:
                this.mEnableNetLevel = i3 <= 0 ? 0 : 1;
                IVideoEventLogger iVideoEventLogger7 = this.mLogger;
                if (iVideoEventLogger7 != null) {
                    iVideoEventLogger7.setIntOption(22, i3);
                    break;
                }
                break;
            case 605:
                IVideoEventLogger iVideoEventLogger8 = this.mLogger;
                if (iVideoEventLogger8 != null) {
                    iVideoEventLogger8.setIntOption(23, i3);
                    break;
                }
                break;
            case 612:
                this.mIsPreDecodeAutoPause = i3 != 0;
                break;
            case 617:
                IVideoEventLogger iVideoEventLogger9 = this.mLogger;
                if (iVideoEventLogger9 != null) {
                    iVideoEventLogger9.setIntOption(52, i3);
                    break;
                }
                break;
            case 618:
                IVideoEventLogger iVideoEventLogger10 = this.mLogger;
                if (iVideoEventLogger10 != null) {
                    iVideoEventLogger10.setIntOption(126, i3);
                    break;
                }
                break;
            case 621:
                this.mLogger.setIntOption(177, i3);
                break;
            case 654:
                this.mSyncUpdateSurface = i3;
                VideoSurface videoSurface3 = this.mTextureSurface;
                if (videoSurface3 != null) {
                    videoSurface3.setIntOption(9, i3);
                    break;
                }
                break;
            case 673:
                this.mEnableOutletDropLimit = i3 == 1;
                MediaPlayer mediaPlayer16 = this.mMediaPlayer;
                if (mediaPlayer16 != null) {
                    mediaPlayer16.setIntOption(149, i3);
                }
                this.mLogger.setIntOption(97, this.mEnableOutletDropLimit ? 1 : 0);
                break;
            case 704:
                this.mLogger.setIntOption(100, i3);
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_TEXTURE_RENDER_NO_RENDER_CHECK /* 708 */:
                this.mEnableTextureRenderNoRenderCheck = i3;
                VideoSurface videoSurface4 = this.mTextureSurface;
                if (videoSurface4 != null) {
                    videoSurface4.setIntOption(34, i3);
                    break;
                }
                break;
            case 710:
                this.mEnableTmpLog = i3;
                this.mLogger.setIntOption(112, i3);
                break;
            case 724:
                IVideoEventLogger iVideoEventLogger11 = this.mLogger;
                if (iVideoEventLogger11 != null) {
                    iVideoEventLogger11.setVrScreenRefreshRate(i3);
                    break;
                }
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_SETSURFACE_TIMEOUT_CREATED /* 740 */:
                TTVideoEngineConfig.setSurfaceTimeoutForCreated = i3;
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_SETSURFACE_TIMEOUT_DESTROY /* 741 */:
                TTVideoEngineConfig.setSurfaceTimeoutForDestroy = i3;
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_FETCH_WITH_ABILITY_OPTION /* 743 */:
                this.mFetchWithAbilityOption = i3 == 1;
                break;
            case 753:
                this.mEnableGearStrategyV2 = i3;
                break;
            case 802:
                if (i3 > 0) {
                    this.mRetryErrCnt = i3;
                    break;
                }
                break;
            case 803:
                this.mMdlUseOriginalUrlEncode = i3;
                break;
            case 1001:
                if (!FeatureManager.hasPermission("abr")) {
                    TTVideoEngineLog.e(TAG, "set int option failed key:" + i + " value:" + i3);
                    return;
                }
                this.mEnableHlsABR = i3;
                _doEnableABR();
                MediaPlayer mediaPlayer17 = this.mMediaPlayer;
                if (mediaPlayer17 != null) {
                    mediaPlayer17.setIntOption(180, this.mEnableHlsABR);
                    break;
                }
                break;
            case 1072:
                TTVideoEngineConfig.setEGLBitDepth = i3;
                break;
            case 1074:
                this.mLogger.setDuration(i3);
                break;
            case 1133:
                this.mEnableSetupMediaCodec = i3 > 0;
                break;
            case 1135:
                this.mSetSurfaceDirectly = i3;
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_BASH_RETRY_RESTART_PLAYER /* 1225 */:
                this.mBashRetryRestartPlayer = i3 == 1;
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR_AGGRESSIVE_PORTRIT_LOW_BIT /* 1413 */:
                this.mABREnableAggressivePortraitLowBit = i3;
                break;
            case 1502:
                this.mOutputLog = i3;
                MediaPlayer mediaPlayer18 = this.mMediaPlayer;
                if (mediaPlayer18 != null) {
                    mediaPlayer18.setIntOption(223, i3);
                    break;
                }
                break;
            case 1503:
                this.mEnableTextureRenderNativeWindow = i3;
                VideoSurface videoSurface5 = this.mTextureSurface;
                if (videoSurface5 != null) {
                    videoSurface5.setIntOption(150, i3);
                    break;
                }
                break;
            case 1600:
                this.mEnableFrameCallbackInRenderThread = i3;
                VideoSurface videoSurface6 = this.mTextureSurface;
                if (videoSurface6 != null) {
                    videoSurface6.setIntOption(149, i3);
                    break;
                }
                break;
            case 4006:
                MediaPlayer mediaPlayer19 = this.mMediaPlayer;
                if (mediaPlayer19 != null) {
                    if (i3 != 0) {
                        mediaPlayer19.setIntOption(4006, this.mEngineConfig.getIntOption(4007));
                        break;
                    } else {
                        mediaPlayer19.setIntOption(4006, this.mEngineConfig.getIntOption(4008));
                        break;
                    }
                }
                break;
            case 4011:
                this.mDecoderRenderVC2PreCreateRender = i3;
                break;
            case 4012:
                TTPlayerConfiger.setValue(34, i3);
                break;
            case 4013:
                TTPlayerConfiger.setValue(35, i3);
                break;
            case 4015:
                TTPlayerConfiger.setValue(36, i3);
                break;
            case 4019:
                this.mVC2DynamicControl = i3;
                if (((i3 & 8) == 8 && this.mHardwareDecodeEnablePlayer2 <= 0) || (i3 & 8) != 8) {
                    if ((i3 & 2) == 2) {
                        this.mEngineConfig.setIntOption(685, 1);
                    }
                    if ((this.mVC2DynamicControl & 4) == 4) {
                        TTPlayerConfiger.setValue(34, 1);
                        break;
                    }
                }
                break;
            case 4020:
                TTPlayerConfiger.setValue(39, i3);
                break;
            case 4021:
                TTPlayerConfiger.setValue(40, i3);
                break;
            case 4025:
                this.mEnableSurfaceHashmapJudgement = i3;
                break;
            case 4100:
                TTPlayerConfiger.setValue(41, i3);
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_GET_VC2_DEC_POOL_SIZE /* 4101 */:
                TTPlayerConfiger.setValue(42, i3);
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_DISABLE_THREAD_POOL_USING /* 4200 */:
                this.mDisableThreadPoolUsing = i3;
                break;
            case 5001:
                MediaPlayer mediaPlayer20 = this.mMediaPlayer;
                if (mediaPlayer20 != null && mediaPlayer20.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(5001, i3);
                }
                this.mExoRenderReadyMs = i3;
                break;
            case 5002:
                MediaPlayer mediaPlayer21 = this.mMediaPlayer;
                if (mediaPlayer21 != null && mediaPlayer21.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(5002, i3);
                }
                this.mExoConsecutiveFailNum = i3;
                break;
            case 5003:
                MediaPlayer mediaPlayer22 = this.mMediaPlayer;
                if (mediaPlayer22 != null && mediaPlayer22.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(5003, i3);
                }
                this.mExoCodecReusable = i3;
                break;
            case 5004:
                MediaPlayer mediaPlayer23 = this.mMediaPlayer;
                if (mediaPlayer23 != null && mediaPlayer23.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(5004, i3);
                }
                this.mExoCodecAsyncInitEnable = i3;
                break;
            case ITTVideoEngineInternal.PLAYER_OPTION_EXO_ALLOW_MEDIACODECHELPER /* 5005 */:
                MediaPlayer mediaPlayer24 = this.mMediaPlayer;
                if (mediaPlayer24 != null && mediaPlayer24.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(ITTVideoEngineInternal.PLAYER_OPTION_EXO_ALLOW_MEDIACODECHELPER, i3);
                }
                this.mExoAllowMediaCodecHelper = i3;
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_SET_HDRINFO_TO_TEXTURERENDER /* 5033 */:
                this.mSetHdrInfoToTextureRenderEnabled = i3;
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_IS_RENDER_WHEN_SIZE_CHANGE /* 5036 */:
                this.mReRenderWhenSizeChange = i3;
                VideoSurface videoSurface7 = this.mTextureSurface;
                if (videoSurface7 != null) {
                    videoSurface7.setIntOption(200, i3);
                    break;
                }
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_MASTER_M3U8_ABR /* 5037 */:
                if (!FeatureManager.hasPermission("abr")) {
                    TTVideoEngineLog.e(TAG, "set int option failed key:" + i + " value:" + i3);
                    return;
                }
                this.mEnableMasterM3u8ABR = i3;
                break;
            default:
                super.setIntOption(i, i2);
                break;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "set int op key:" + i + " value:" + i3);
        }
    }

    public void _doSetLocalURL(String str) {
        if ((str != null && !str.equals(this.mLocalURL) && (!TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 1L) || this.mEngineHasUsed)) || this.mForceShutDownOldSource == 1) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "set local url:" + str);
            }
            _ShutdownOldSource();
            this.mState = 0;
            this.mUserStopped = false;
            this.mLastPlaybackTime = 0;
            this.mFirstURL = true;
            this.mAPIString = null;
        }
        this.mEngineHasUsed = true;
        this.mStarted = false;
        this.mIsLocal = true;
        this.mLocalURL = str;
        this.mBufferingStartT = 0L;
        this.mLogger.setSourceType(0, "");
        this.mFileKey = null;
        Resolution resolution = Resolution.Undefine;
        this.currentResolution = resolution;
        this.mLogger.configResolution(_resolutionToString(resolution), "");
    }

    public void _doSetLongOption(int i, long j) {
        if (this.mConfigCenterVersion > 0) {
            _doSetLongOption2(i, j);
            return;
        }
        if (ConfigItemFactory.isCommonPlayerOption(i)) {
            this.mOptionHolder.setLongOption(i, j);
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setLongOption(i, j);
            }
        }
        if (i != 440) {
            if (i == 709) {
                this.mPrecisePausePts = j;
                MediaPlayer mediaPlayer2 = this.mMediaPlayer;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setLongOption(668, j);
                }
            } else if (i != 725) {
                super.setLongOption(i, j);
            } else {
                IVideoEventLogger iVideoEventLogger = this.mLogger;
                if (iVideoEventLogger != null) {
                    iVideoEventLogger.setVrHeadMovementDelay(j);
                }
            }
        } else if (j > 0) {
            NativeAudioProcessor nativeAudioProcessor = new NativeAudioProcessor();
            this.mAudioProcessor = nativeAudioProcessor;
            nativeAudioProcessor.setNativeWrapper(j);
            MediaPlayer mediaPlayer3 = this.mMediaPlayer;
            if (mediaPlayer3 != null) {
                ((MediaPlayerWrapper) mediaPlayer3).setAudioProcessor(this.mAudioProcessor);
            }
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "set long option key:" + i + ",value:" + j);
        }
    }

    public void _doSetLongOption2(int i, long j) {
        if (i != 440) {
            if (i != 725) {
                super.setLongOption(i, j);
            } else {
                IVideoEventLogger iVideoEventLogger = this.mLogger;
                if (iVideoEventLogger != null) {
                    iVideoEventLogger.setVrHeadMovementDelay(j);
                }
            }
        } else if (j > 0) {
            NativeAudioProcessor nativeAudioProcessor = new NativeAudioProcessor();
            this.mAudioProcessor = nativeAudioProcessor;
            nativeAudioProcessor.setNativeWrapper(j);
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                ((MediaPlayerWrapper) mediaPlayer).setAudioProcessor(this.mAudioProcessor);
            }
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "set long option key:" + i + ",value:" + j);
        }
    }

    public void _doSetLooping(boolean z) {
        super.setLooping(z);
        this.mLogger.setLooping(z);
    }

    public void _doSetObjectOption(int i, Object obj) {
        if (i != 441) {
            if (i == 443 && obj != null && (obj instanceof TTVideoEnginePlayHLSChooseStreamCallback)) {
                this.mHLSChooseStreamCb = (TTVideoEnginePlayHLSChooseStreamCallback) obj;
                MediaPlayer mediaPlayer = this.mMediaPlayer;
                if (mediaPlayer != null) {
                    mediaPlayer.setTraitObject(7, new MyHLSChooseStreamInterface(this));
                    return;
                }
                return;
            }
            return;
        }
        if (obj == null || !(obj instanceof AudioProcessor)) {
            return;
        }
        AudioProcessor audioProcessor = (AudioProcessor) obj;
        this.mAudioProcessor = audioProcessor;
        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
        if (mediaPlayer2 != null) {
            ((MediaPlayerWrapper) mediaPlayer2).setAudioProcessor(audioProcessor);
            if (this.mAudioProcessor != null || this.mEnableCheckUnbindAudioProcessor <= 0) {
                return;
            }
            _doUnbindAudioProcessor();
        }
    }

    public void _doSetPlayItem(TTVideoEnginePlayItem tTVideoEnginePlayItem) {
        boolean zIsExpired = tTVideoEnginePlayItem.isExpired();
        if (TextUtils.isEmpty(tTVideoEnginePlayItem.playURL) || zIsExpired) {
            setVideoID(tTVideoEnginePlayItem.vid);
            return;
        }
        _ShutdownOldSource();
        if (!tTVideoEnginePlayItem.equals(this.mPlayItem)) {
            if (this.mPlayItem != null) {
                _reset();
            }
            this.mIsPlayItem = true;
            this.mFirstURL = true;
            this.mFirstIP = true;
            this.mFirstHost = true;
            this.mState = 0;
            this.mUserStopped = false;
            this.mLastPlaybackTime = 0;
            this.mAPIString = null;
        }
        this.mStarted = false;
        this.mPlayItem = tTVideoEnginePlayItem;
        this.mBufferingStartT = 0L;
        Resolution resolution = tTVideoEnginePlayItem.resolution;
        if (resolution != null) {
            this.currentResolution = resolution;
        }
        String str = tTVideoEnginePlayItem.vid;
        this.mVideoID = str;
        this.mLogger.setSourceType(2, str);
        this.mFileKey = null;
    }

    public void _doSetPlaybackParams(PlaybackParams playbackParams) {
        super.setPlaybackParams(playbackParams);
        if (playbackParams != null && playbackParams.getSpeed() != -1.0f) {
            this.mSRStrategy.updateConfig(SRStrategyConfig.newConfig().setIsSpeed(((int) (playbackParams.getSpeed() * 100.0f)) != 100));
        }
        if (this.mMediaPlayer != null && this.mSRStrategy.getSRStrategyMode() == 0 && this.mHasFirstFrameShown) {
            this.mTextureSrOpen = this.mSRStrategy.isSRSatisfied() ? 1 : 0;
            int sRNotUseReason = this.mSRStrategy.getSRNotUseReason();
            this.mSRNotUseReason = sRNotUseReason;
            doOpenSR(this.mTextureSrOpen, sRNotUseReason);
        }
        if (playbackParams != null) {
            this.mLogger.setPlaybackParams(playbackParams);
        }
    }

    public void _doSetPlayerSurface(Surface surface, int i) {
        _doSetPlayerSurfaceTimeOut(surface, i, 0);
    }

    public void _doSetPlayerSurfaceTimeOut(Surface surface, int i, int i2) {
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer == null) {
            mediaPlayer = this.mMediaPlayer;
        }
        if (mediaPlayer != null) {
            if (surface == null) {
                ((MediaPlayerWrapper) mediaPlayer).setSurfaceTimeOut(null, i2);
                return;
            }
            if (i == 1) {
                ((MediaPlayerWrapper) mediaPlayer).setSurfaceTimeOut(surface, i2);
                this.mLogger.setPlayerSurface(surface.toString());
                return;
            }
            MediaPlayerWrapper mediaPlayerWrapper = (MediaPlayerWrapper) mediaPlayer;
            Surface surface2 = this.mTextureSurface;
            if (surface2 == null) {
                surface2 = surface;
            }
            mediaPlayerWrapper.setSurfaceTimeOut(surface2, i2);
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null) {
                surface = videoSurface;
            }
            iVideoEventLogger.setPlayerSurface(surface.toString());
        }
    }

    public void _doSetPreloaderItem(TTAVPreloaderItem tTAVPreloaderItem) {
        int i = tTAVPreloaderItem.mResolution;
        if (i == 0) {
            this.currentResolution = Resolution.Standard;
        } else if (i == 1) {
            this.currentResolution = Resolution.High;
        } else if (i == 2) {
            this.currentResolution = Resolution.SuperHigh;
        } else if (i == 3) {
            this.currentResolution = Resolution.ExtremelyHigh;
        } else {
            if (i != 4) {
                setVideoID(tTAVPreloaderItem.mVideoID);
                return;
            }
            this.currentResolution = Resolution.FourK;
        }
        _ShutdownOldSource();
        TTAVPreloaderItem tTAVPreloaderItem2 = this.mPreloaderItem;
        if (tTAVPreloaderItem2 != null && !tTAVPreloaderItem2.equals(tTAVPreloaderItem)) {
            _reset();
            this.mIsLocal = false;
            this.mFirstURL = true;
            this.mFirstIP = true;
            this.mFirstHost = true;
            this.mState = 0;
            this.mUserStopped = false;
            this.mLastPlaybackTime = 0;
            this.mFetcher = null;
            this.mAPIString = null;
        }
        this.mStarted = false;
        this.mIsPreloaderItem = true;
        this.mPreloaderItem = tTAVPreloaderItem;
        this.mBufferingStartT = 0L;
        String str = tTAVPreloaderItem.mVideoID;
        this.mVideoID = str;
        this.mLogger.setSourceType(3, str);
        this.mFileKey = null;
        TTVideoEngineLog.i(logcatTag(), "set preloaderitem");
    }

    public void _doSetStringOption(int i, String str) {
        if (this.mConfigCenterVersion > 0) {
            _doSetStringOption2(i, str);
            return;
        }
        if (ConfigItemFactory.isCommonPlayerOption(i)) {
            this.mOptionHolder.setStringOption(i, str);
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setStringOption(i, str);
            }
        }
        if (i == 355) {
            this.mAEConfigJson = str;
            MediaPlayer mediaPlayer2 = this.mMediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setStringOption(1158, str);
            }
        } else if (i == 549) {
            this.mSubVersions = str;
        } else if (i == 659) {
            this.mClassLoaderState = str;
        } else if (i == 662) {
            this.mCheckInfoString = str;
        } else if (i == 715) {
            this.mLogger.setStringOption(113, str);
        } else if (i != 957) {
            if (i == 1000) {
                this.mSettedKeys.add(Integer.valueOf(i));
                this.mCodecType = str;
            } else if (i == 1415) {
                this.mFormatType = str;
            } else if (i == 360) {
                this.mVolumeInfoJson = str;
            } else if (i == 361) {
                this.mAEGraphConfig = str;
            } else if (i == 531) {
                this.mSubHostName = str;
            } else if (i == 532) {
                this.mSubLanIds = str;
            } else if (i == 1421) {
                this.mBufferProcessProtoName = str;
            } else if (i != 1422) {
                switch (i) {
                    case 538:
                        this.mABR4GMaxResolutionQuality = str;
                        break;
                    case 539:
                        this.mWifiDefaultResolutionQuality = str;
                        break;
                    case 540:
                        this.mStartupMaxBitRateQuality = str;
                        break;
                    default:
                        switch (i) {
                            case 545:
                                this.mDowngradeResolutionQuality = str;
                                break;
                            case 546:
                                this.mSubIds = str;
                                break;
                            case 547:
                                this.mSubFormat = str;
                                break;
                            default:
                                switch (i) {
                                    case TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_LOAD_CONFIG /* 1410 */:
                                        this.mPlayLoadConfig = str;
                                        break;
                                    case TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_RANGE_CONFIG /* 1411 */:
                                        this.mPlayRangeConfig = str;
                                        break;
                                    case TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_BUFFER_CONFIG /* 1412 */:
                                        this.mPlayBufferConfig = str;
                                        break;
                                    default:
                                        super.setStringOption(i, str);
                                        break;
                                }
                        }
                }
            } else {
                this.mBufferProcessCovertOrder = str;
            }
        } else if (!this.mPrivCodecName.contains(str)) {
            this.mPrivCodecName.add(str);
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "set string option key:" + i + " value:" + str);
        }
    }

    public void _doSetStringOption2(int i, String str) {
        if (i == 532) {
            this.mSubLanIds = str;
        } else if (i == 549) {
            this.mSubVersions = str;
        } else if (i == 659) {
            this.mClassLoaderState = str;
        } else if (i == 715) {
            this.mLogger.setStringOption(113, str);
        } else if (i != 957) {
            if (i == 1415) {
                this.mFormatType = str;
            } else if (i == 1421) {
                this.mBufferProcessProtoName = str;
            } else if (i != 1422) {
                super.setStringOption(i, str);
            } else {
                this.mBufferProcessCovertOrder = str;
            }
        } else if (!this.mPrivCodecName.contains(str)) {
            this.mPrivCodecName.add(str);
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "set string option key:" + i + " value:" + str);
        }
    }

    public void _doSetSurface(Surface surface) {
        IVideoEventLogger iVideoEventLogger;
        this.mSurface = surface;
        if (surface != null && (iVideoEventLogger = this.mLogger) != null && !this.mHasFirstFrameShown) {
            iVideoEventLogger.setSurface(surface.toString());
        }
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer == null) {
            mediaPlayer = this.mMediaPlayer;
        }
        if (mediaPlayer != null) {
            setSurfaceHook(this.mSurface);
        }
    }

    public void _doSetSurfaceHolder(SurfaceHolder surfaceHolder, boolean z) {
        IPlayDurationManager iPlayDurationManager;
        if (z && (iPlayDurationManager = this.mPlayDuration) != null) {
            iPlayDurationManager.stop();
        }
        SurfaceHolder surfaceHolder2 = this.mSurfaceHolder;
        TTVideoEngineSurfaceCallback tTVideoEngineSurfaceCallback = this.mSurfaceCallback;
        if (tTVideoEngineSurfaceCallback != null && surfaceHolder2 != null) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(logcatTag(), "remove callback:" + this.mSurfaceCallback + ", surfaceholder:" + surfaceHolder + ", mSurface:" + this.mSurface + ", mSurfaceHolder:" + this.mSurfaceHolder);
            }
            tTVideoEngineSurfaceCallback.reset();
            surfaceHolder2.removeCallback(tTVideoEngineSurfaceCallback);
            this.mSurfaceCallback = null;
        }
        this.mSurfaceHolder = surfaceHolder;
        if (getConfigInt(951, this.mSurfaceHolderByKernel) != 0) {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                this.mLogger.setSurfaceSourceType(IVideoEventLogger.SET_SURFACE_TYPE_EXTERNAL);
                this.mLogger.setSurfaceBegin();
                mediaPlayer.setDisplay(surfaceHolder);
                this.mLogger.setSurfaceEnd();
                if (surfaceHolder != null) {
                    this.mLogger.setSurface(surfaceHolder.toString());
                    return;
                }
                return;
            }
            return;
        }
        if (surfaceHolder == null) {
            setSurfaceHook(null);
            return;
        }
        Surface surface = surfaceHolder.getSurface();
        addSurfaceCallback(surfaceHolder);
        setSurfaceHook(surface);
        if (surface != null) {
            this.mLogger.setSurface("SurfaceHolderWithSurface@" + surface.toString());
        }
        setSurfaceDimensionsToTextureRender();
    }

    public void _doSetSurfaceTimeOut(Surface surface, int i) {
        IVideoEventLogger iVideoEventLogger;
        this.mSurface = surface;
        if (surface != null && (iVideoEventLogger = this.mLogger) != null && !this.mHasFirstFrameShown) {
            iVideoEventLogger.setSurface(surface.toString());
        }
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer == null) {
            mediaPlayer = this.mMediaPlayer;
        }
        if (mediaPlayer != null) {
            setSurfaceHookTimeOut(this.mSurface, i);
        }
    }

    public void _doSetTestSpeedEnable(int i) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setIntOption(79, i);
        }
    }

    public void _doSetTraitObject(int i, TraitObject traitObject) {
        this.mTraitObjManager.put(i, traitObject);
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            ((MediaPlayerWrapper) mediaPlayer).setTraitObject(i, traitObject);
        }
    }

    public void _doSetVideoID(String str) {
        if ((str != null && !str.equals(this.mVideoID) && (!TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 1L) || this.mEngineHasUsed)) || this.mForceShutDownOldSource == 1) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "set video id:" + str);
            }
            _ShutdownOldSource();
            this.mIsLocal = false;
            this.mFirstURL = true;
            this.mFirstIP = true;
            this.mFirstHost = true;
            this.mState = 0;
            this.mUserStopped = false;
            this.mLastPlaybackTime = 0;
            this.mAPIString = null;
        }
        this.mEngineHasUsed = true;
        this.mStarted = false;
        this.mVideoID = str;
        this.mBufferingStartT = 0L;
        this.mLogger.setSourceType(5, str);
        this.mFileKey = null;
    }

    public void _doSetVideoModel(IVideoModel iVideoModel) {
        String videoRefStr = iVideoModel.getVideoRefStr(2);
        if (TextUtils.isEmpty(videoRefStr)) {
            TTVideoEngineLog.i(logcatTag(), "_doSetVideoModel vid is empty");
            return;
        }
        if ((!iVideoModel.equals(this.mVideoModel) && (!TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 1L) || this.mEngineHasUsed)) || this.mForceShutDownOldSource == 1) {
            TTVideoEngineLog.i(logcatTag(), "_doSetVideoModel VideoModel is new");
            _ShutdownOldSource();
            this.mIsLocal = false;
            this.mFirstURL = true;
            this.mFirstIP = true;
            this.mFirstHost = true;
            this.mState = 0;
            this.mUserStopped = false;
            this.mLastPlaybackTime = 0;
            this.mFetcher = null;
            this.mAPIString = null;
        }
        this.mEngineHasUsed = true;
        this.mStarted = false;
        this.mVideoModel = iVideoModel;
        this.mKeyseed = iVideoModel.getVideoRefStr(218);
        String videoRefStr2 = this.mVideoModel.getVideoRefStr(217);
        this.mFallbackAPI = videoRefStr2;
        if (!TextUtils.isEmpty(videoRefStr2)) {
            this.mLogger.setIntOption(172, 1);
        }
        this.mVideoModelVersion = this.mVideoModel.getVideoRefInt(9);
        this.mVideoModel.setUpResolution(this.mResolutionMap);
        this.mVideoID = videoRefStr;
        boolean zHasFormat = this.mVideoModel.hasFormat(IVideoModel.Format.DASH);
        this.mIsDashSource = zHasFormat;
        this.mDashEnabled = zHasFormat;
        this.mEngineConfig.setIntOption(17, zHasFormat ? 1 : 0);
        mdlFetcherStore();
        this.mIsFeedInfo = true;
        this.mBufferingStartT = 0L;
        this.mLogger.setSourceType(4, this.mVideoID);
        this.mLogger.setFeed(iVideoModel);
        this.mFileKey = null;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "set video model, fallback api:" + this.mFallbackAPI + ",keyseed:" + this.mKeyseed);
        }
        if (this.mEnableTmpLog == 1) {
            showLongLog(this.mVideoModel.toMediaInfoJsonString());
        }
    }

    public void _doStart() throws NumberFormatException {
        this.mShouldPlay = true;
        this.mShouldStop = false;
        this.mUserStopped = false;
        this.mAccumulatedErrorCount = 0;
        _play(true);
        this.mIsPlayComplete = false;
    }

    public void _doStop() {
        int i;
        _stop(true, 0);
        int configInt = getConfigInt(991, this.mAutoDisconnectedCpu);
        if (configInt == 1) {
            boolean z_checkRefreshSurface = _checkRefreshSurface();
            this.mRefreshSurfaceFlag = z_checkRefreshSurface;
            if (z_checkRefreshSurface) {
                _refreshSurface();
            } else {
                this.mRefreshSurfaceDone = false;
            }
        }
        if (getConfigInt(27, this.mCleanWhenStop) > 0) {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.reset();
                this.mPrepared = false;
            }
            int configInt2 = getConfigInt(542, this.mCleanSurfaceWhenReset);
            MediaPlayer mediaPlayer2 = this.mMediaPlayer;
            if (mediaPlayer2 != null && this.mTextureSurface != null && (configInt2 > 0 || (configInt == 1 && this.mRefreshTextureSurface))) {
                mediaPlayer2.setSurface(null);
            }
            if (getConfigInt(4004, this.mDecoderRenderClearTextureRenderRef) > 0 && (i = this.mVideoCodecType) > 0 && i != 2) {
                releaseTextureRenderRef();
            }
            if (configInt == 1 && this.mRefreshTextureSurface) {
                releaseTextureRenderRef();
                this.mRefreshTextureSurface = false;
            }
            MediaPlayer mediaPlayer3 = this.mMediaPlayer;
            if (mediaPlayer3 != null && mediaPlayer3.getPlayerType() == 0) {
                this.mMediaPlayer.release();
                this.mMediaPlayer = null;
            }
            MediaPlayer mediaPlayer4 = this.mAsyncPlayer;
            if (mediaPlayer4 != null) {
                mediaPlayer4.release();
                this.mAsyncPlayer = null;
            }
            this.mState = 0;
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null && videoSurface.getIntOption(133) == 1) {
            MediaPlayer mediaPlayer5 = this.mAsyncPlayer;
            if (mediaPlayer5 == null) {
                mediaPlayer5 = this.mMediaPlayer;
            }
            if (mediaPlayer5 != null) {
                mediaPlayer5.setSurface(null);
            }
            releaseTextureRenderRef();
            TTVideoEngineLog.i(logcatTag(), "texturerender connected cpu,reset");
        }
        Handler handler = this.mTestNetSpeedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mTestNetSpeedRunable);
        }
        _dataLoaderRemoveEngineRef();
        this.mSRStrategy.resetAll();
        this.mSRNotUseReason = 0;
        this.mGearStrategyEnabled = 0;
        this.mGearStrategyConfig = new GearStrategyConfig();
        this.mEngineConfig.remove(583);
        this.mEnableGearStrategyV2 = 0;
        this.mGearStrategyExtraParams = null;
    }

    public boolean _doSupporth265Playback() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return true;
        }
        try {
            int currentPosition = mediaPlayer.getCurrentPosition();
            int duration = this.mMediaPlayer.getDuration();
            long longOption = this.mMediaPlayer.getLongOption(72, -1L);
            if (this.mMediaPlayer.getIntOption(157, -1) == 5 && this.mPlaybackState == 1 && this.mLoadState == 1 && currentPosition >= 1000 && duration - currentPosition >= 1000 && longOption >= 500) {
                int intOption = this.mMediaPlayer.getIntOption(160, 100);
                long longOption2 = this.mMediaPlayer.getLongOption(152, -1L);
                int intOption2 = this.mMediaPlayer.getIntOption(153, -1);
                float floatOption = this.mMediaPlayer.getFloatOption(151, 0.0f);
                if (floatOption > getConfigInt(205, this.mMaxFps)) {
                    floatOption /= 2.0f;
                }
                int configInt = getConfigInt(207, this.mFrameDropNum);
                int i = (((int) floatOption) * configInt) / (configInt + 1);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(logcatTag(), "cd = " + longOption2 + ", dc = " + intOption2 + ", mdps = " + i + ", vs =" + intOption);
                }
                if (longOption2 <= -350) {
                    if (intOption2 >= (i * 2) / 3 && intOption > 2) {
                        return false;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return true;
    }

    public boolean _doSupporth266Playback() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return true;
        }
        try {
            int currentPosition = mediaPlayer.getCurrentPosition();
            int duration = this.mMediaPlayer.getDuration();
            long longOption = this.mMediaPlayer.getLongOption(72, -1L);
            if (this.mMediaPlayer.getIntOption(157, -1) == 7 && this.mPlaybackState == 1 && this.mLoadState == 1 && currentPosition >= 1000 && duration - currentPosition >= 1000 && longOption >= 500) {
                int intOption = this.mMediaPlayer.getIntOption(160, 100);
                long longOption2 = this.mMediaPlayer.getLongOption(152, -1L);
                int intOption2 = this.mMediaPlayer.getIntOption(153, -1);
                float floatOption = this.mMediaPlayer.getFloatOption(151, 0.0f);
                if (floatOption > getConfigInt(205, this.mMaxFps)) {
                    floatOption /= 2.0f;
                }
                int configInt = getConfigInt(207, this.mFrameDropNum);
                int i = (((int) floatOption) * configInt) / (configInt + 1);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(logcatTag(), "cd = " + longOption2 + ", dc = " + intOption2 + ", mdps = " + i + ", vs =" + intOption);
                }
                if (longOption2 <= -350) {
                    if (intOption2 >= (i * 2) / 3 && intOption > 2) {
                        return false;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return true;
    }

    public void _dumpSurface(String str) {
        if (TTVideoEngineLog.d()) {
            Surface surface = this.mSurface;
            SurfaceHolder surfaceHolder = this.mSurfaceHolder;
            StringBuilder sb = new StringBuilder();
            sb.append(this);
            sb.append(" -> ");
            sb.append(str);
            sb.append(" dumpSurface: ");
            sb.append("mSurface = ");
            sb.append(surface);
            if (surface != null) {
                sb.append(" isValid = ");
                sb.append(surface.isValid());
            }
            sb.append(", mSurfaceHolder = ");
            sb.append(surfaceHolder);
            if (surfaceHolder != null) {
                Surface surface2 = surfaceHolder.getSurface();
                sb.append(" surface = ");
                sb.append(surface2);
                if (surface2 != null) {
                    sb.append(" isValid = ");
                    sb.append(surface2.isValid());
                }
            }
            VideoSurface videoSurface = this.mTextureSurface;
            sb.append(", mTextureSurface = ");
            sb.append(videoSurface);
            if (videoSurface != null) {
                sb.append(" isValid = ");
                sb.append(videoSurface.isValid());
            }
            TTVideoEngineLog.d(logcatTag(), sb.toString());
        }
    }

    public void _pauseByInterruption() {
        TTVideoEngineLog.i(logcatTag(), "_pause ");
        if (!this.mPrepared) {
            this.mPausedBeforePrepared = true;
            return;
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            TTVideoEngineLog.i(logcatTag(), "player will pause by interruption");
            mediaPlayer.pause();
            this.mPlaybackState = 2;
        }
    }

    public void _play(boolean z) throws NumberFormatException {
        TTAVPreloaderItem tTAVPreloaderItem;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "_play, mState:" + this.mState + ", byPlay:" + z + ", this:" + this);
        }
        this.mStarted = true;
        this.mPausedBeforePrepared = false;
        if (z) {
            this.mIsStartPlayAutomatically = true;
            StrategyManager.instance().enginePlay(this.mEngineWrapper);
            setSpeedTest();
        }
        _initUsingHandle();
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            if (z) {
                iVideoEventLogger.setLoggerTimes(64);
                if (this.mPlayStartTime < 0) {
                    this.mPlayStartTime = SystemClock.elapsedRealtime();
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                        TTVideoEngineLog.i(logcatTag(), "mPlayStartTime:" + this.mPlayStartTime + ", curT:" + System.currentTimeMillis());
                    }
                }
            } else {
                iVideoEventLogger.setIntOption(31, 1);
                this.mLogger.setLoggerTimes(65);
            }
            this.mLogger.play(z);
        }
        _configWithAppSettings();
        int i = this.mState;
        if (i != 0) {
            if (i == 1) {
                if (this.mVideoModel == null) {
                    if (this.mIsFetchingInfo) {
                        return;
                    }
                    _prepareToPlay();
                    return;
                } else {
                    if (!this.mIsPreloaderItem || (tTAVPreloaderItem = this.mPreloaderItem) == null) {
                        _logBeginToPlay(this.mVideoID);
                    } else {
                        _logBeginToPlay(tTAVPreloaderItem.mVideoID);
                    }
                    _parseIPAddress(this.mVideoModel);
                    return;
                }
            }
            if (i == 3) {
                _replayOrResume();
                return;
            } else if (i != 4) {
                return;
            }
        }
        _prepareToPlay();
    }

    public void _seekTo(int i, boolean z) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "_seekTo:" + i);
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null || !this.mStarted) {
            _seekComplete(false);
            return;
        }
        int i_getPlayerTime = z ? this.mLastPlaybackTime : _getPlayerTime();
        this.mSeeking = true;
        this.mSeekingStartTime = SystemClock.currentThreadTimeMillis();
        this.mLastPlaybackTime = i;
        setPlayInfo(6, 1L);
        if (this.mSeekMode == 0 || !isPlayerSupportSeekMode()) {
            mediaPlayer.seekTo(i);
        } else if (mediaPlayer instanceof MediaPlayerWrapper) {
            ((MediaPlayerWrapper) mediaPlayer).seekTo(i, this.mSeekMode);
        }
        setPlayInfo(1, i);
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
        this.mLogger.seekTo(i_getPlayerTime, i, z);
    }

    public void _setPlayerMute(boolean z) {
        super.setIsMute(z);
    }

    public void _setUnSupportSampleRates(int[] iArr) {
        if (iArr.length <= 0) {
            return;
        }
        int length = MediaPlayer.MEDIA_PLAYER_SUPPORT_SAMPLERATES.length;
        this.mUnsupportedSampleRatesInBinary = 0;
        for (int i : iArr) {
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (MediaPlayer.MEDIA_PLAYER_SUPPORT_SAMPLERATES[i2] == i) {
                    this.mUnsupportedSampleRatesInBinary = (1 << i2) | this.mUnsupportedSampleRatesInBinary;
                    break;
                }
                i2++;
            }
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setIntOption(111, this.mUnsupportedSampleRatesInBinary);
        }
    }

    public void _switchToResolution(Resolution resolution, Map<Integer, String> map) throws NumberFormatException {
        int i_switchToResolutionInternal = _switchToResolutionInternal(resolution, map);
        VideoEngineConfigResolutionListener videoEngineConfigResolutionListener = this.mVideoEngineConfigResolutionListener;
        if (videoEngineConfigResolutionListener != null) {
            if (i_switchToResolutionInternal >= 0) {
                videoEngineConfigResolutionListener.onFinished();
                return;
            }
            this.mVideoEngineConfigResolutionListener.onError(new Error(Error.VideoOwnPlayer, i_switchToResolutionInternal));
            this.mVideoEngineConfigResolutionListener = null;
        }
    }

    public int _switchToResolutionInternal(Resolution resolution, Map<Integer, String> map) throws NumberFormatException {
        IPlayDurationManager iPlayDurationManager;
        int mediatype;
        int valueInt;
        Map<Integer, String> map2;
        if (this.currentResolution == resolution && (((map2 = this.currentParams) == null && map == null) || (map2 != null && map2.equals(map)))) {
            if (!TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                return Error.ConfigResolutionSameParameter;
            }
            TTVideoEngineLog.e(logcatTag(), "switch to the same resolution:" + _resolutionToString(resolution) + ", drop");
            return Error.ConfigResolutionSameParameter;
        }
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel == null) {
            TTVideoEngineLog.e(logcatTag(), "switch  resolution VideoModel NULL");
            return Error.ConfigResolutionNoVideoModel;
        }
        if (this.currentResolution != resolution && this.mListenerCompact != null) {
            VideoInfo videoInfo = iVideoModel.getVideoInfo(resolution, iVideoModel.getVideoRefInt(7), map, false);
            IVideoModel iVideoModel2 = this.mVideoModel;
            VideoInfo videoInfo2 = iVideoModel2.getVideoInfo(this.currentResolution, iVideoModel2.getVideoRefInt(7), this.currentParams, false);
            if (videoInfo2 != null && videoInfo != null) {
                if (videoInfo.getValueInt(3) == videoInfo2.getValueInt(3)) {
                    notifyStreamChanged(this.mVideoModel.getVideoRefInt(7));
                }
            }
        }
        this.lastResolution = this.currentResolution;
        this.mLastSwitchResolutionTime = System.currentTimeMillis();
        this.currentResolution = resolution;
        this.currentParams = map;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "will switch to resolution:" + _resolutionToString(this.currentResolution) + ", from resolution:" + _resolutionToString(this.lastResolution));
        }
        if (map != null) {
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(logcatTag(), "will switch to params, Key = " + entry.getKey() + ",Value = " + entry.getValue());
                }
            }
        }
        boolean zIsSupportSeamlessSwitch = isSupportSeamlessSwitch(this.mVideoModel);
        if (zIsSupportSeamlessSwitch && this.mPlaybackState != 2) {
            int i = VideoRef.TYPE_VIDEO;
            if (this.mVideoModel.hasData()) {
                if (map == null) {
                    map = new HashMap<>();
                }
                String stringOption = this.mConfigCenterVersion > 0 ? this.mEngineConfig.getStringOption(1000) : this.mCodecType;
                if (stringOption.equals("h266") && this.mVideoModel.getVideoRefBool(VideoRef.VALUE_VIDEO_REF_CODEC_HAS_h266)) {
                    map.put(8, "h266");
                } else if (stringOption.equals("h265") && this.mVideoModel.getVideoRefBool(204)) {
                    map.put(8, "h265");
                } else if (this.mVideoModel.getVideoRefBool(203)) {
                    map.put(8, "h264");
                }
                VideoInfo videoInfo_videoInfoForResolution = _videoInfoForResolution(this.currentResolution, this.mVideoModel.getVideoRefInt(7), map);
                if (videoInfo_videoInfoForResolution != null) {
                    valueInt = videoInfo_videoInfoForResolution.getValueInt(3);
                    mediatype = videoInfo_videoInfoForResolution.getMediatype();
                } else {
                    mediatype = i;
                    valueInt = 0;
                }
                if (this.mListenerCompact.getVideoEngineInfoListener() != null) {
                    ArrayList arrayList = new ArrayList();
                    if (this.mVideoModel.hasFormat(IVideoModel.Format.DASH)) {
                        String dynamicType = this.mVideoModel.getDynamicType();
                        if (!TextUtils.isEmpty(dynamicType) && dynamicType.equals(TTVideoEngineInterface.DYNAMIC_TYPE_SEGMENTBASE)) {
                            VideoInfo videoInfo_videoInfoForResolution2 = _videoInfoForResolution(this.currentResolution, VideoRef.TYPE_VIDEO, map);
                            VideoInfo videoInfo_videoInfoForResolution3 = _videoInfoForResolution(this.currentResolution, VideoRef.TYPE_AUDIO, map);
                            if (videoInfo_videoInfoForResolution2 != null) {
                                arrayList.add(videoInfo_videoInfoForResolution2);
                            }
                            if (videoInfo_videoInfoForResolution3 != null) {
                                arrayList.add(videoInfo_videoInfoForResolution3);
                            }
                        }
                    } else if (videoInfo_videoInfoForResolution != null) {
                        arrayList.add(videoInfo_videoInfoForResolution);
                    }
                    if (arrayList.size() > 0) {
                        VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
                        videoEngineInfos.setKey(VideoEngineInfos.USING_URL_INFOS);
                        videoEngineInfos.setUrlInfos(arrayList);
                        notifyEngineInfo(videoEngineInfos, true);
                    }
                }
            } else {
                mediatype = i;
                valueInt = 0;
            }
            if (this.mMediaPlayer != null && isInHousePlayer()) {
                this.mLogger.switchResolution(_resolutionToString(this.currentResolution), _resolutionToString(this.lastResolution), false);
                changeResolutionSwitchingState(true);
                this.mMediaPlayer.switchStream(valueInt, mediatype);
                return 0;
            }
        }
        if (!this.mSeamSwitchingResolution) {
            this.mSeamSwitchingResolution = true;
            this.mLogger.switchResolution(_resolutionToString(this.currentResolution), _resolutionToString(this.lastResolution), true);
            changeResolutionSwitchingState(true);
            if (!zIsSupportSeamlessSwitch && (iPlayDurationManager = this.mPlayDuration) != null) {
                iPlayDurationManager.stop();
            }
            this.mLastPlaybackTime = _getPlayerTime();
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        _parseIPAddress(this.mVideoModel);
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
        return 0;
    }

    public void _updateCurrentInfoToMDL(int i) {
        setPlayInfo(1, i);
        if (getConfigInt(656, this.mEnableHeartBeat ? 1 : 0) != 1) {
            _syncPlayInfoToMdl();
            if (getConfigInt(160, this.mDataLoaderEnable) > 0) {
                DataLoaderHelper.getDataLoader().updateCurrentNetStatus();
            }
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void addAdditionSubModel(SubModelProvider subModelProvider) {
        TTVideoEngineLog.d(logcatTag(), "subtitle: add addition sub model: " + subModelProvider.toString());
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_TO_ADDITION_SUBTITLE, 0);
            this.mMediaPlayer.setStringOption(1600, subModelProvider.toString());
            this.mLogger.addSubtitleIdsCount(1);
        }
    }

    public synchronized void addSurfaceCallback(SurfaceHolder surfaceHolder) {
        if (this.mSurfaceCallback == null) {
            TTVideoEngineSurfaceCallback tTVideoEngineSurfaceCallback = new TTVideoEngineSurfaceCallback(this.mEngineWrapper);
            this.mSurfaceCallback = tTVideoEngineSurfaceCallback;
            surfaceHolder.addCallback(tTVideoEngineSurfaceCallback);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void addVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        this.mListenerCompact.addVideoEngineCallback(videoEngineCallback);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void asyncInitSR(boolean z) {
        this.mAsyncInitSR = z;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "[SRLog]asyncInitSR = " + z);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean clearSurface(Surface surface, boolean z) {
        try {
            return TextureRenderManager.getManager().clearSurface(surface, z);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void clearTextureRef() {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "clearTextureRef," + this);
        }
        if (getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_CLEAR_TEXTUREREF_ASYNC, this.mEnableClearTextureRefAsync) == 1 && this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(35);
        } else {
            _doClearTextureRef();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void configParams(Resolution resolution, Map<Integer, String> map, VideoEngineConfigResolutionListener videoEngineConfigResolutionListener) throws NumberFormatException {
        this.mVideoEngineConfigResolutionListener = videoEngineConfigResolutionListener;
        configParams(resolution, map);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void configResolution(Resolution resolution, VideoEngineConfigResolutionListener videoEngineConfigResolutionListener) throws NumberFormatException {
        this.mVideoEngineConfigResolutionListener = videoEngineConfigResolutionListener;
        configResolution(resolution);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public MediaPlayer createMediaPlayer() {
        updateConfigParams(this.mConfigParams);
        MediaPlayer mediaPlayerCreate = MediaPlayerWrapper.create(this.mContext, this.mPlayerDegradeMode, this.mConfigParams);
        if (mediaPlayerCreate == null) {
            return null;
        }
        MediaPlayerWrapper mediaPlayerWrapper = (MediaPlayerWrapper) mediaPlayerCreate;
        if (mediaPlayerWrapper.hasException() && this.mLogger != null) {
            this.mLogger.logPluginException(mediaPlayerWrapper.getExceptionStr() + ",customState:" + this.mClassLoaderState);
        }
        if (mediaPlayerWrapper.getPlayerClient() == null) {
            return null;
        }
        _setupMediaCodec(mediaPlayerCreate);
        _tryRegisterMdlHandle(mediaPlayerCreate);
        if (DataLoaderHelper.getDataLoader().getIntValue(DataLoaderHelper.DATALOADER_KEY_ENABLE_HLS_PROXY) == 1) {
            TTVideoEngineAdapter.tryRegisterHlsProxyHandle(mediaPlayerCreate);
        }
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setPlayerCreatedT(System.currentTimeMillis());
        }
        this.mPlayerConfigExecutor.setMediaPlayer(mediaPlayerCreate);
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "_playInternal MediaPlayerWrapper.create done videoId = " + this.mVideoID);
        }
        return mediaPlayerCreate;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public synchronized void createPlayer() {
        if (this.mAsyncPlayer == null) {
            this.mAsyncPlayer = createMediaPlayer();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void createPlayerAsync() {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(34);
        } else {
            _createPlayerAsync();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public ArrayList<HashMap<String, Object>> crosstalkHappen(ArrayList<TTVideoEngine> arrayList, HashMap<String, TTVideoEngineMonitor.TTVideoEngineLivePlayerInfo> map) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList<HashMap<String, Object>> arrayList3 = new ArrayList<>();
        HashMap<String, Object> mapGenerateCrosstalkMap = generateCrosstalkMap(this.mTag, this.mSubTag, 0, null);
        arrayList3.add(mapGenerateCrosstalkMap);
        String strGenerateCrosstalkStr = generateCrosstalkStr(mapGenerateCrosstalkMap);
        if (!TextUtils.isEmpty(strGenerateCrosstalkStr)) {
            arrayList2.add(strGenerateCrosstalkStr);
        }
        Iterator<TTVideoEngine> it = arrayList.iterator();
        while (it.hasNext()) {
            TTVideoEngine next = it.next();
            if (!next.equals(this.mEngineWrapper)) {
                HashMap<String, Object> mapGenerateCrosstalkMap2 = generateCrosstalkMap(next.getTag(), next.getSubTag(), 0, null);
                arrayList3.add(mapGenerateCrosstalkMap2);
                String strGenerateCrosstalkStr2 = generateCrosstalkStr(mapGenerateCrosstalkMap2);
                if (!TextUtils.isEmpty(strGenerateCrosstalkStr2)) {
                    arrayList2.add(strGenerateCrosstalkStr2);
                }
            }
        }
        if (map != null && map.size() > 0) {
            for (String str : map.keySet()) {
                TTVideoEngineMonitor.TTVideoEngineLivePlayerInfo tTVideoEngineLivePlayerInfo = map.get(str);
                if (tTVideoEngineLivePlayerInfo != null) {
                    String strGenerateCrosstalkStr3 = generateCrosstalkStr(generateCrosstalkMap(tTVideoEngineLivePlayerInfo.mTag, tTVideoEngineLivePlayerInfo.mSubTag, 1, str));
                    if (!TextUtils.isEmpty(strGenerateCrosstalkStr3)) {
                        arrayList2.add(strGenerateCrosstalkStr3);
                    }
                }
            }
        } else if (arrayList2.size() >= 2) {
            this.mLogger.crosstalkHappen(arrayList2.size(), arrayList2);
        }
        return arrayList3;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void dynamicControlSR(boolean z) {
        this.mDynamicControlSR = z;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "[SRLog]dynamicControlSR = " + z);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void forceDraw() {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(27);
        } else {
            doForceDraw();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getAPIString() {
        int decodeMethod = 0;
        if (!TextUtils.isEmpty(this.mFallbackAPI)) {
            try {
                decodeMethod = JniUtils.getDecodeMethod();
            } catch (Exception unused) {
            }
            StringBuilder sb = new StringBuilder(this.mFallbackAPI);
            sb.append(String.format("&method=%d", Integer.valueOf(decodeMethod)));
            if (!TextUtils.isEmpty(this.mForceCodec)) {
                sb.append(String.format("&%s=%s", TTVideoEngineInterface.PLAY_API_KEY_FORCE_CODEC, this.mForceCodec));
            }
            String string = sb.toString();
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "api string from fallback api:" + string);
            }
            return string;
        }
        HashMap map = new HashMap();
        boolean zTryLoadPlayerPlugin = MediaPlayerWrapper.tryLoadPlayerPlugin();
        String value = TTPlayerConfiger.getValue(14, "");
        boolean z = this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(17) == 1 : this.mDashEnabled;
        if (!zTryLoadPlayerPlugin) {
            this.mHardwareDecodeEnablePlayer2 = 0;
        }
        if (this.mPlayerType == 2 && getConfigInt(34, this.mDrmType) == 2) {
            map.put("format_type", TTVideoEngineInterface.FORMAT_TYPE_MPD);
        }
        if (getConfigInt(312, this.mEnableHttps ? 1 : 0) == 1 || this.mRetryEnableHttps) {
            this.mHttpsEnabled = true;
            map.put(TTVideoEngineInterface.PLAY_API_KEY_SSL, "1");
        } else {
            this.mHttpsEnabled = false;
        }
        map.put(TTVideoEngineInterface.PLAY_API_KEY_PLAYERVERSION, value);
        if (this.mEnableMaskThread > 1) {
            map.put(TTVideoEngineInterface.PLAY_API_KEY_BARRAGEMASK, "1");
        }
        int lastPortraitResult = PortraitNetworkScore.getInstance().getLastPortraitResult();
        if (lastPortraitResult != -1) {
            map.put(TTVideoEngineInterface.PLAY_API_KEY_NETWORKCORE, String.valueOf(lastPortraitResult));
        }
        if (!TextUtils.isEmpty(this.mForceCodec)) {
            map.put(TTVideoEngineInterface.PLAY_API_KEY_FORCE_CODEC, this.mForceCodec);
        }
        Map<String, String> playerAbility = TTVideoEngine.getPlayerAbility(this.mPlayerType);
        if (this.mFetchWithAbilityOption && !playerAbility.isEmpty()) {
            try {
                map.put(TTVideoEngineInterface.PLAY_API_KEY_SDK_OPTIONS, new JSONObject(playerAbility).toString());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), map.toString());
        }
        FetcherApiHelper fetcherApiHelper = new FetcherApiHelper(this.mAuthorization, this.mPlayAPIVersion, z, (this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(600) : this.mHlsEnabled) > 0, (this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(601) : this.mEncryptEnabled) > 0, this.mConfigCenterVersion > 0 ? this.mEngineConfig.getStringOption(1000) : this.mCodecType);
        fetcherApiHelper.setParams(map);
        return fetcherApiHelper.getAPIString();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public int getAudioLatencyTime() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.getIntOption(567, 0);
        }
        return 0;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public int getAudioLatencytime() {
        return getAudioLatencyTime();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean getCacheControlEnabled() {
        return this.mCacheControlEnabled;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public List<String> getCacheKeys() {
        return new ArrayList(this.mUsingDataLoaderPlayTaskKeys);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getCurrentPlayPath() {
        return this.mIsLocal ? this.mLocalURL : this.mURLInfo.hostURL;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getCurrentPlayUrl() {
        return this.mCurrentUrl;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getCurrentPlaybackTime() {
        int i = this.mState;
        if (i != 3) {
            int i2 = (this.mSeamSwitchingResolution || i == 4) ? this.mLastPlaybackTime : -1;
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "state not correct return:" + this.mState);
            }
            return i2;
        }
        int i3 = this.mPlaybackState;
        if ((i3 == 1 || i3 == 2 || this.mPrepared) && !this.mShouldStop) {
            if (this.mHasComplete) {
                int i4 = this.mDuration;
                if (i4 > 0) {
                    return i4;
                }
            } else {
                if (getConfigInt(663, this.mGetPositionSkipLooper ? 1 : 0) == 1 || !this.mLooperThread.checkEngineLooperThread(true)) {
                    return _doGetCurrentPlaybackTime();
                }
                if (this.mLooperThread.sendEngineMessage(151, getConfigInt(950, (int) this.mSendEngineMsgTimeout))) {
                    this.mLooperThread.mEngineMsgRetValue.setDataPosition(0);
                    return this.mLooperThread.mEngineMsgRetValue.readInt();
                }
            }
        } else if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "playbackstate not correct return:" + this.mPlaybackState);
            return -1;
        }
        return -1;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getCurrentPlaybackTimeAsync() {
        int i = this.mPlayerType;
        return (i == 2 || i == 5 || getConfigInt(602, this.mPosUpdateInterval) <= 0) ? getCurrentPlaybackTime() : this.mCurPosition;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getCurrentQualityDesc() {
        return this.mCurrentQualityDesc;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public Resolution getCurrentResolution() {
        return this.currentResolution;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getDirectUrl() {
        return this.mDirectURL;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getDubbedMemUrl(List<DubbedInfo> list) throws JSONException {
        JSONObject jSONObject;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        DubbedInfo dubbedInfo;
        JSONArray jSONArray3;
        JSONArray jSONArray4;
        TTVideoEngineImpl tTVideoEngineImpl = this;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONArray jSONArray5 = new JSONArray();
                    JSONArray jSONArray6 = new JSONArray();
                    for (DubbedInfo dubbedInfo2 : list) {
                        if (dubbedInfo2 != null) {
                            if (TextUtils.isEmpty(dubbedInfo2.mFileKey)) {
                                jSONObject = jSONObject2;
                                jSONArray = jSONArray5;
                                jSONArray2 = jSONArray6;
                                dubbedInfo = dubbedInfo2;
                            } else {
                                jSONArray = jSONArray5;
                                jSONObject = jSONObject2;
                                dubbedInfo = dubbedInfo2;
                                jSONArray2 = jSONArray6;
                                String str_mdlUrl = tTVideoEngineImpl._mdlUrl(dubbedInfo2.mFileKey, null, tTVideoEngineImpl.getConfigInt(161, tTVideoEngineImpl.mLimitMDLCacheSize), dubbedInfo2.getUrls(), Resolution.Undefine, null, null, null, null, 0L, null, -1);
                                if (!TextUtils.isEmpty(str_mdlUrl)) {
                                    dubbedInfo.mMainUrl = str_mdlUrl;
                                    dubbedInfo.mBackupUrl1 = str_mdlUrl;
                                }
                            }
                            JSONObject bashJsonObject = dubbedInfo.toBashJsonObject();
                            if (bashJsonObject == null) {
                                tTVideoEngineImpl = this;
                                jSONArray5 = jSONArray;
                                jSONObject2 = jSONObject;
                                jSONArray6 = jSONArray2;
                            } else {
                                int i = dubbedInfo.mMediaType;
                                if (i == 0) {
                                    jSONArray3 = jSONArray;
                                    jSONArray3.put(bashJsonObject);
                                } else {
                                    jSONArray3 = jSONArray;
                                    if (i == 1) {
                                        jSONArray4 = jSONArray2;
                                        jSONArray4.put(bashJsonObject);
                                    }
                                    tTVideoEngineImpl = this;
                                    jSONArray5 = jSONArray3;
                                    jSONArray6 = jSONArray4;
                                    jSONObject2 = jSONObject;
                                }
                                jSONArray4 = jSONArray2;
                                tTVideoEngineImpl = this;
                                jSONArray5 = jSONArray3;
                                jSONArray6 = jSONArray4;
                                jSONObject2 = jSONObject;
                            }
                        }
                    }
                    JSONObject jSONObject3 = jSONObject2;
                    jSONObject3.put("dynamic_video_list", jSONArray5);
                    jSONObject3.put("dynamic_audio_list", jSONArray6);
                    return "mem://bash/url_index:0/segment_format:1/" + jSONObject3.toString();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public float getFloatOption(int i) {
        if (i != 474) {
            return _doGetFloatOption(i);
        }
        TTTestSpeedListener tTTestSpeedListener = this.mTTSpeedListener;
        if (tTTestSpeedListener == null) {
            return 0.0f;
        }
        return tTTestSpeedListener.mAverageDownloadSpeed;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public GearStrategyConfig getGearStrategyEngineConfig() {
        return this.mGearStrategyConfig;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getHash() {
        return this.mEngineHash;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public IVideoModel getIVideoModel() {
        return this.mVideoModel;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getIntOption(int i) {
        return _doGetIntOption(i);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public IVideoEventLogger getLogger() {
        return this.mLogger;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public long getLongOption(int i) {
        return _doGetLongOption(i);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public boolean getLooping(boolean z) {
        return this.mLooping;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public float getMaxVolume() {
        Context context = this.mContext;
        if (context == null) {
            return 0.0f;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        return (audioManager != null ? audioManager.getStreamMaxVolume(3) : 0) >= 0 ? r0 : 0;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public MediaPlayer getMediaPlayer() {
        return this.mMediaPlayer;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public MediaTrackInfoModel[] getMediaTrackInfos() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            String stringOption = mediaPlayer.getStringOption(473);
            if (!TextUtils.isEmpty(stringOption)) {
                ArrayList arrayList = new ArrayList();
                MediaTrackInfoModel[] mediaTrackInfoModelArr = null;
                try {
                    try {
                        JSONArray jSONArray = new JSONArray(stringOption);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            JSONObject jSONObject = new JSONObject(jSONObjectOptJSONObject.getString("media_track_info"));
                            jSONObject.put("index", jSONObjectOptJSONObject.getInt("index"));
                            jSONObject.put("type", Integer.parseInt(jSONObject.getString("type")));
                            arrayList.add(new MediaTrackInfoModel(jSONObject));
                        }
                        mediaTrackInfoModelArr = new MediaTrackInfoModel[arrayList.size()];
                        arrayList.toArray(mediaTrackInfoModelArr);
                        return mediaTrackInfoModelArr;
                    } catch (JSONException e) {
                        e.printStackTrace();
                        return mediaTrackInfoModelArr;
                    }
                } catch (Throwable unused) {
                    return mediaTrackInfoModelArr;
                }
            }
        }
        return new MediaTrackInfoModel[0];
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public IMediaMetrics getMetrics(int i) {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger == null) {
            return null;
        }
        return iVideoEventLogger.buildMetrics(i);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean getMirrorHorizontal() {
        return this.mIsMirrorHorizontal;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean getMirrorVertical() {
        return this.mIsMirrorVertical;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public TTVNetClient getNetClientSetByUser() {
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

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public int getPlayAPIVersion() {
        return this.mPlayAPIVersion;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public JSONObject getPlayErrorInfo() {
        if (!this.mLooperThread.checkEngineLooperThread(true)) {
            return _doGetPlayErrorInfo();
        }
        this.mLooperThread.sendEngineMessage(154, -1L);
        this.mLooperThread.mEngineMsgRetValue.setDataPosition(0);
        String str = (String) this.mLooperThread.mEngineMsgRetValue.readValue(getClass().getClassLoader());
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getPlayerSessionId() {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            return iVideoEventLogger.getStringOption(86);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getQualityDescBeforeDowngrade() {
        return this.mQualityDescBeforeDowngrade;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public Resolution getResolutionBeforeDowngrade() {
        return this.mResolutionBeforeDowngrade;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public int getRotation() {
        return this.mRotation;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public int getStartTime() {
        return this.mStartTime;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Nullable
    public Map<String, Object> getStrategyLogData(String str) {
        return StrategyHelper.helper().getLogData(this.mVideoID, str);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public StrategySource getStrategySource() {
        return this.mCodecStrategyAdapter.getStrategySource();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public String getStringOption(int i) {
        return _doGetStringOption(i);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getSubTag() {
        return this.mSubTag;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Nullable
    public String getSubtitleContentInfo(int i) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null && (mediaPlayer instanceof MediaPlayerWrapper)) {
            return ((MediaPlayerWrapper) mediaPlayer).getSubtitleContent(i);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public Surface getSurface() {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "getSurface:" + this.mSurface + ", this:" + this);
        }
        return this.mSurface;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getTag() {
        return this.mTag;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public VideoSurface getTextureSurface() {
        return this.mTextureSurface;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getTraceId() {
        return this.mTraceId;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public MediaPlayer.TrackInfo[] getTrackInfo() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return null;
        }
        return mediaPlayer.getTrackInfo();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public EventLoggerSource getVideoEngineDataSource() {
        return new MyLoggerDataSource(this);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public VideoFormatInfo getVideoFormatInfo() {
        VideoFormatInfo videoFormatInfo = new VideoFormatInfo();
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            String stringOption = mediaPlayer.getStringOption(516);
            if (!TextUtils.isEmpty(stringOption)) {
                if (stringOption.indexOf(TTVideoEngineInterface.FORMAT_TYPE_MP4) > 0) {
                    videoFormatInfo.fileFormat = TTVideoEngineInterface.FORMAT_TYPE_MP4;
                } else {
                    int iIndexOf = stringOption.indexOf(",");
                    if (iIndexOf < 0) {
                        videoFormatInfo.fileFormat = stringOption;
                    } else {
                        videoFormatInfo.fileFormat = stringOption.substring(0, iIndexOf);
                    }
                }
            }
            videoFormatInfo.bitrate = this.mMediaPlayer.getLongOption(171, 0L);
            videoFormatInfo.videoCodecName = this.mMediaPlayer.getIntOption(157, -1);
            videoFormatInfo.videoProfile = this.mMediaPlayer.getIntOption(403, -1);
            videoFormatInfo.width = this.mMediaPlayer.getVideoWidth();
            videoFormatInfo.height = this.mMediaPlayer.getVideoHeight();
            videoFormatInfo.rotation = this.mMediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ROTATION, -1);
            videoFormatInfo.containerFps = this.mMediaPlayer.getFloatOption(151, 0.0f);
            videoFormatInfo.audioCodecName = this.mMediaPlayer.getIntOption(158, -1);
            videoFormatInfo.audioProfile = this.mMediaPlayer.getIntOption(402, -1);
            videoFormatInfo.channels = this.mMediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CHANNELS, -1);
            videoFormatInfo.sampleRate = this.mMediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SAMPLE_RATE, -1);
        }
        return videoFormatInfo;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getVideoID() {
        return this.mVideoID;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public VideoModel getVideoModel() {
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel instanceof VideoModel) {
            return (VideoModel) iVideoModel;
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void ignoreSRResolutionLimit(boolean z) {
        this.mSRIgnoreRes = z;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "[SRLog]ignoreSRResolutionLimit ignore=" + z);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void initSRStrategyConfig(SRStrategyConfig sRStrategyConfig) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "[SRLog]initSRStrategyConfig mSRStrategy=" + this.mSRStrategy + " config=" + sRStrategyConfig);
        }
        if (sRStrategyConfig == null) {
            return;
        }
        this.mEnableSRStrategy = true;
        sRStrategyConfig.setStrategyType(1);
        this.mSRStrategy.setSRStrategyMode(0);
        this.mSRStrategy.updateConfig(sRStrategyConfig);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isDashSource() {
        return this.mIsDashSource;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public boolean isMute() {
        boolean z = this.mIsMute;
        if (this.mState != 3) {
            return z;
        }
        if (!this.mShouldPlay && this.mPlaybackState != 2) {
            return z;
        }
        if (!this.mLooperThread.checkEngineLooperThread(true)) {
            return _doIsMute();
        }
        this.mLooperThread.sendEngineMessage(155, -1L);
        this.mLooperThread.mEngineMsgRetValue.setDataPosition(0);
        return this.mLooperThread.mEngineMsgRetValue.readInt() == 1;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isPlayerLogOpen() {
        return this.mOutputLog > 0;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isPrepared() {
        return this.mPrepared;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isReleased() {
        return this.mReleased;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isReportLogEnable() {
        return this.mLogger.isUploadLogEnabled();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isSupportHDR() {
        return InfoWrapper.isHDREnable();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public boolean isSupportSR() {
        return InfoWrapper.isSREnable();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public boolean isSystemPlayer() {
        return _doIsSystemPlayer();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isplaybackUsedSR() {
        VideoSurface videoSurface = this.mTextureSurface;
        boolean z = false;
        if (videoSurface != null && videoSurface.getIntOption(6) == 1) {
            z = true;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "isplaybackUsedSR ,mPlayBackUsedSR = " + this.mPlayBackUsedSR + ", mTextureSrOpen = " + this.mTextureSrOpen + ", ret = " + z);
        }
        return z;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.TTVideoEngineInterface
    public String logcatTag() {
        return this.mEngineWrapper.logcatTag();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyBufferEnd(int i) {
        TTVideoEngineLooperThread2 tTVideoEngineLooperThread2 = this.mLooperThread;
        if (tTVideoEngineLooperThread2 != null && tTVideoEngineLooperThread2.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(416, i, 0, null);
            return;
        }
        ListenerCompact listenerCompact = this.mListenerCompact;
        if (listenerCompact != null) {
            listenerCompact.onBufferEnd(i);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyBufferStart(int i, int i2, int i3) {
        if (!this.mLooperThread.checkSendMainLooper()) {
            this.mListenerCompact.onBufferStart(i, i2, i3);
            return;
        }
        HashMap map = new HashMap();
        map.put("bufferStartAction", Integer.valueOf(i3));
        map.put("traceid", this.mTraceId);
        this.mLooperThread.postMainLooperMessage(415, i, i2, map);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyBufferingUpdate(int i) {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(403, i, 0, null);
        } else {
            this.mListenerCompact.onBufferingUpdate(this.mEngineWrapper, i);
        }
        _doMetrics();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void notifyCacheEnd() {
        if (this.mListenerCompact.getVideoEngineInfoListener() != null) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "notify cache end. source id: " + this.mUsingDataLoaderPlayRawKey);
            }
            VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
            videoEngineInfos.setKey(VideoEngineInfos.USING_MDL_CACHE_END);
            notifyEngineInfo(videoEngineInfos, true);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyCompletion() {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(408, 0, 0, null);
        } else {
            this.mListenerCompact.onCompletion(this.mEngineWrapper);
        }
    }

    public void notifyEngineInfo(VideoEngineInfos videoEngineInfos, boolean z) {
        if (this.mListenerCompact.getVideoEngineInfoListener() == null) {
            return;
        }
        if (!this.mLooperThread.checkSendMainLooper()) {
            this.mListenerCompact.onVideoEngineInfos(videoEngineInfos);
        } else if (z) {
            this.mLooperThread.postMainLooperMessage(412, 0, 0, videoEngineInfos);
        } else {
            this.mLooperThread.postEngineMessage(412, 0, 0, videoEngineInfos);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyError(Error error) {
        _notifyError(error);
    }

    public void notifyFetchedVideoInfo(IVideoModel iVideoModel) {
        if (this.mListenerCompact == null) {
            return;
        }
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(411, 0, 0, iVideoModel);
        } else {
            this.mListenerCompact.onFetchedVideoInfo((VideoModel) iVideoModel);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyInfoIdChanged(int i) {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.onVideoInfoIdChanged(i);
        }
        this.mListenerCompact.onInfoIdChanged(i);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyLoadStateChanged(int i) {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(401, i, this.mShouldPlay ? 1 : 0, null);
        } else if (this.mShouldPlay || i != 3) {
            this.mListenerCompact.onLoadStateChanged(this.mEngineWrapper, i);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyPlaybackStateChanged(int i) {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(400, this.mPlaybackState, 0, null);
        } else {
            this.mListenerCompact.onPlaybackStateChanged(this.mEngineWrapper, this.mPlaybackState);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyPrepare() {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(404, 0, 0, null);
        } else {
            this.mListenerCompact.onPrepare(this.mEngineWrapper);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyPrepared() {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(405, 0, 0, null);
        } else {
            this.mListenerCompact.onPrepared(this.mEngineWrapper);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyReadyForDisplay() {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(419, 0, 0, null);
        } else {
            this.mListenerCompact.onReadyForDisplay(this.mEngineWrapper);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyRenderStart() {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(406, 0, 0, this.mTraceId);
        } else {
            this.mListenerCompact.onRenderStart(this.mEngineWrapper);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifySARChanged(int i, int i2) {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(418, i, i2, null);
        } else {
            this.mListenerCompact.onSARChanged(i, i2);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifySeekCompletion(boolean z) {
        if (this.mSeekCompletionListener == null) {
            return;
        }
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(414, z ? 1 : 0, 0, null);
        } else {
            this.mSeekCompletionListener.onCompletion(z);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyStreamChanged(int i) {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(407, i, 0, null);
        } else {
            this.mListenerCompact.onStreamChanged(this.mEngineWrapper, i);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyVideoSizeChanged(int i, int i2) {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(402, i, i2, null);
        } else {
            this.mListenerCompact.onVideoSizeChanged(this.mEngineWrapper, i, i2);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void onMediaPlayerBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        if (this.mIsLocal) {
            i = 100;
        }
        this.mLoadedProgress = i;
        setPlayInfo(2, i);
        notifyBufferingUpdate(i);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void onMediaPlayerCompletion(MediaPlayer mediaPlayer) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "receive onCompletion,this:" + this);
        }
        this.mLogger.watchFinish();
        if (this.mLooping) {
            this.mLogger.loopAgain();
        } else {
            this.mIsPlayComplete = true;
            updatePlaybackState(0);
            IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
            if (iPlayDurationManager != null) {
                iPlayDurationManager.stop();
                this.mLogger.addWatchedDuration(this.mPlayDuration.getPlayedDuration());
            }
            _updateCurrentPlaybackPosition(this.mDuration, true);
            this.mLogger.curPlayBackTime(this.mDuration);
            _updateLogger();
            this.mLogger.movieFinish(3);
            this.mHasFirstFrameShown = false;
            this.mHasFetchedSubtitle = false;
            this.mPlayStartTime = -1L;
            this.mRenderStartTime = -1L;
            this.mHasAudioFirstFrameShown = false;
            this.mSeamSwitchingResolution = false;
            changeResolutionSwitchingState(false);
            this.mLastPlaybackTime = 0;
            this.mRetrying = false;
            this.mStarted = false;
            this.mHasComplete = true;
            this.mSeeking = false;
            _updateTextureState(3);
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null) {
                videoSurface.setIntOption(33, 0);
            }
        }
        notifyCompletion();
        if (mediaPlayer.isOSPlayer()) {
            this.mPrepared = false;
        }
        this.mStartTime = 0;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public boolean onMediaPlayerError(MediaPlayer mediaPlayer, int i, int i2) throws NumberFormatException {
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null) {
            iPlayDurationManager.stop();
        }
        updatePlaybackState(3);
        updateLoadState(3, -1);
        if (this.mState == 0) {
            TTVideoEngineLog.i(logcatTag(), "invalid state,return directly");
            return true;
        }
        String stringOption = mediaPlayer.getStringOption(5002);
        String domainForPlayer = Error.getDomainForPlayer(mediaPlayer);
        if (!domainForPlayer.equals(Error.VideoOwnPlayer) || !this.mRetryingNotHandleError) {
            Error error = new Error(domainForPlayer, i, i2, stringOption);
            this.mError = error;
            receivedError(error);
            return true;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "retrying, not handle error: " + i + ", i1:" + i2);
        }
        return true;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void onMediaPlayerExternInfo(MediaPlayer mediaPlayer, int i, String str) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public boolean onMediaPlayerInfo(MediaPlayer mediaPlayer, int i, int i2) {
        if (i == 3) {
            TTVideoEngineLog.i(logcatTag(), "player callback render start");
            _videoRenderStartNotify();
            if (getConfigInt(661, this.mFirstFrameOpenTexture) == 1) {
                this.mPlayerFirstFrame = true;
                _renderStart();
                if (this.mTextureSurface != null && this.mSurface != null && this.mSurfaceHolder == null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    mediaPlayer.setSurface(this.mTextureSurface);
                    this.mTextureSurface.updateRenderSurface(this.mSurface);
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                        TTVideoEngineLog.i(logcatTag(), "renderstart change to texturesurface,time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                    }
                }
            } else if (this.mTextureSurface == null || (getConfigInt(587, this.mEnableForceDisableOESRender ? 1 : 0) == 1 && getConfigInt(588, this.mForceDisableOESRender ? 1 : 0) == 1)) {
                TTVideoEngineLog.i(logcatTag(), "render start by player");
                _renderStart();
            } else {
                this.mPlayerFirstFrame = true;
                if (this.mTextureFirstFrame) {
                    TTVideoEngineLog.i(logcatTag(), "render start by player after texture");
                    _renderStart();
                }
            }
            if (!isInHousePlayer()) {
                _streamChanged(0);
            }
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null && mediaPlayer != null) {
                videoSurface.setIntOption(133, mediaPlayer.getIntOption(139, -1));
            }
        } else if (i != 4) {
            if (i == 701) {
                _bufferStart(i2);
            } else if (i != 702) {
                switch (i) {
                    case MediaPlayer.MEDIA_INFO_POSITION_UPDATE /* -268435438 */:
                        _updateCurrentPlaybackPosition(i2, true);
                        _updateCurrentInfoToMDL(i2);
                        break;
                    case MediaPlayer.MEDIA_INFO_BARRAGE_MASK_INFO /* -268435392 */:
                        IVideoEventLogger iVideoEventLogger = this.mLogger;
                        if (iVideoEventLogger != null) {
                            iVideoEventLogger.setMaskErrorCode(i2);
                            break;
                        }
                        break;
                    case MediaPlayer.MEDIA_INFO_VIDEO_READY_FOR_DISPLAY /* -268435390 */:
                        notifyReadyForDisplay();
                        break;
                    case MediaPlayer.MEDIA_INFO_VIDEO_SECOND_FRAME /* -268435388 */:
                        _secondFrame();
                        break;
                    case 801:
                        _seekComplete(false);
                        break;
                    case MediaPlayer.MEDIA_INFO_STREAM_CHANGED /* 251658244 */:
                        _streamChanged(i2);
                        break;
                    case MediaPlayer.MEDIA_INFO_AUDIO_RENDER_START /* 251658252 */:
                        _audioRenderStart();
                        break;
                    default:
                        switch (i) {
                            case MediaPlayer.MEDIA_INFO_INFO_ID_CHANGED /* -268435436 */:
                                notifyInfoIdChanged(i2);
                                break;
                            case MediaPlayer.MEDIA_INFO_PRECISE_PAUSED /* -268435435 */:
                                updatePlaybackState(2);
                                break;
                            case MediaPlayer.MEDIA_INFO_ABR_GET_PREDICT /* -268435434 */:
                                _onABRGetPredictResult(i2);
                                break;
                            default:
                                switch (i) {
                                    case MediaPlayer.MEDIA_INFO_PREBUFFERING_START /* -268435408 */:
                                        _preBuffering(i2);
                                        break;
                                    case MediaPlayer.MEDIA_INFO_AVOUTSYNC_START /* -268435407 */:
                                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                                            TTVideoEngineLog.i(logcatTag(), "av outsync start:" + i2);
                                        }
                                        this.mLogger.AVOutSyncStart(i2);
                                        break;
                                    case MediaPlayer.MEDIA_INFO_AVOUTSYNC_END /* -268435406 */:
                                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                                            TTVideoEngineLog.i(logcatTag(), "av outsync end:" + i2);
                                        }
                                        this.mLogger.AVOutSyncEnd(i2);
                                        break;
                                    case MediaPlayer.MEDIA_INFO_FORMATER_START /* -268435405 */:
                                        _formaterStart();
                                        break;
                                    case MediaPlayer.MEDIA_INFO_DECODER_START /* -268435404 */:
                                        _decoderStart(i2);
                                        break;
                                    case MediaPlayer.MEDIA_NO_AVRENDER_START /* -268435403 */:
                                        this.mLogger.AVNoRenderStart(i2, 0);
                                        break;
                                    case MediaPlayer.MEDIA_NO_AVRENDER_END /* -268435402 */:
                                        this.mLogger.AVNoRenderEnd(i2);
                                        break;
                                    case MediaPlayer.MEDIA_STARTTIME_NO_VIDEO_FRAME /* -268435401 */:
                                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                                            TTVideoEngineLog.i(logcatTag(), "starttime is bigger than video duration:" + i2);
                                        }
                                        this.mShouldUseAudioRenderStart = true;
                                        break;
                                    default:
                                        switch (i) {
                                            case MediaPlayer.MEDIA_INFO_FIRST_AVSYNC_FRAME /* -268435386 */:
                                                _firstAVSyncFrame();
                                                break;
                                            case MediaPlayer.MEDIA_INFO_REFRESH_SURFACE /* -268435385 */:
                                                _refreshSurface();
                                                break;
                                            case MediaPlayer.MEDIA_INFO_VIDEO_ABNORMAL_OCCURED /* -268435384 */:
                                                _abnormalOccured(i2);
                                                break;
                                            case MediaPlayer.MEDIA_INFO_RENDER_EXCEPTION /* -268435383 */:
                                                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                                                    TTVideoEngineLog.d(TAG, "MEDIA_INFO_RENDER_EXCEPTION:" + i2);
                                                }
                                                if (this.mTextureSurface == null && getConfigInt(1504, this.mEnableNotifyRenderException) > 0) {
                                                    Error error = new Error(Error.VideoOwnPlayer, Error.RenderException, i2);
                                                    if (!this.mLooperThread.checkSendMainLooper()) {
                                                        this.mListenerCompact.onError(error);
                                                        break;
                                                    } else {
                                                        this.mLooperThread.postMainLooperMessage(409, 0, 0, error);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                switch (i) {
                                                    case MediaPlayer.MEDIA_INFO_FIRST_FRAME_AFTER_SEEK /* 251658248 */:
                                                        _renderSeekComplete(i2);
                                                        break;
                                                    case MediaPlayer.MEDIA_INFO_VIDEO_STREAM_BITRATE_CHANGED /* 251658249 */:
                                                        _videoBitrateChanged(i2);
                                                        break;
                                                }
                                        }
                                }
                        }
                }
            } else {
                _bufferEnd(i2);
            }
        } else if (this.mPlaybackState != 0) {
            _logFirstFrame();
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void onMediaPlayerPrepared(MediaPlayer mediaPlayer) throws NumberFormatException {
        MediaPlayer mediaPlayer2;
        VideoSurface videoSurface;
        if (this.mShouldStop || (mediaPlayer2 = this.mMediaPlayer) == null) {
            return;
        }
        TTVideoEngineLog.i(logcatTag(), "receive onPrepared");
        int intOption = mediaPlayer2.getIntOption(141, -1);
        if (intOption == 33 && !FeatureManager.hasPermission("h266")) {
            receivedError(new Error(Error.LicenseCheck, Error.LicenceFailed, Error.h266CheckFailed));
            return;
        }
        int intOption2 = mediaPlayer2.getIntOption(44, -1);
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "onPrepared mediaFormat " + intOption2 + ", videoCodecID " + intOption);
        }
        if (intOption2 == 5 && !FeatureManager.hasPermission("dash")) {
            receivedError(new Error(Error.LicenseCheck, Error.LicenceFailed, Error.DashCheckFailed));
            return;
        }
        if (intOption2 == 6 && !FeatureManager.hasPermission("bash")) {
            receivedError(new Error(Error.LicenseCheck, Error.LicenceFailed, Error.BashCheckFailed));
            return;
        }
        if (!this.mErrorRetryOpt) {
            this.mErrorCount = 0;
        }
        this.mError = null;
        this.mDuration = mediaPlayer.getDuration();
        this.mPrepared = true;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.prepareEnd();
            this.mLogger.setDuration(this.mDuration);
        }
        setDisplayVideoSize(getVideoWidth(), getVideoHeight());
        StrategyManager.instance().onPrepared(this.mEngineWrapper);
        notifyPrepared();
        _dumpSurface("onPrepared");
        boolean z = getConfigInt(681, this.mSkipStartWhenPrepared ? 1 : 0) == 1;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "mPausedBeforePrepared:" + this.mPausedBeforePrepared + ", mShouldPlay:" + this.mShouldPlay + ", mIsStartPlayAutomatically:" + this.mIsStartPlayAutomatically + ", mIsPreDecodeAutoPause:" + this.mIsPreDecodeAutoPause + ", skip start:" + z + ", isOsPlayer:" + isOSPlayer());
        }
        if (!z && ((!this.mPausedBeforePrepared && this.mShouldPlay) || (!isOSPlayer() && !this.mIsStartPlayAutomatically && this.mIsPreDecodeAutoPause))) {
            mediaPlayer.start();
        }
        if (this.mSeamSwitchingResolution && !this.mShouldPlay) {
            mediaPlayer.start();
            mediaPlayer.pause();
            _updateTextureState(2);
        }
        mediaPlayer2.setIntOption(618, this.mEnableSub);
        if (!TextUtils.isEmpty(this.mSubPathInfo) && this.mSeamSwitchingResolution && this.mEnableSubThread > 0) {
            mediaPlayer2.setStringOption(617, this.mSubPathInfo);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(logcatTag(), "sub option: " + this.mEnableSub + " url:" + this.mSubPathInfo);
            }
        }
        if (this.mPlaybackParams != null && isOSPlayer()) {
            mediaPlayer.setPlaybackParams(this.mPlaybackParams);
            this.mLogger.setPlaybackParams(this.mPlaybackParams);
        }
        int intOption3 = mediaPlayer.getIntOption(62, -100);
        int intOption4 = mediaPlayer.getIntOption(61, -100);
        if (intOption3 == 0) {
            this.mLogger.setIntOption(12, 1);
        } else {
            this.mLogger.setIntOption(12, 0);
        }
        if (intOption4 == 0) {
            this.mLogger.setIntOption(13, 1);
        } else {
            this.mLogger.setIntOption(13, 0);
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "videoEnabled:" + intOption3 + ",audioEnabled:" + intOption4);
        }
        if (intOption3 == 0 && this.mEnableTextureRenderNoRenderCheck == 1 && (videoSurface = this.mTextureSurface) != null) {
            this.mEnableTextureRenderNoRenderCheck = 0;
            videoSurface.setIntOption(34, 0);
        }
        long longOption = mediaPlayer2.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_STREAM_DURATION, -1L);
        long longOption2 = mediaPlayer2.getLongOption(525, -1L);
        this.mLogger.setLongOption(98, longOption);
        this.mLogger.setLongOption(99, longOption2);
        if (getConfigInt(656, this.mEnableHeartBeat ? 1 : 0) == 1 && !this.mHeartBeatStarted) {
            this.mLooperThread.postEngineMessage(24);
            this.mHeartBeatStarted = true;
        }
        if (mediaPlayer.isOSPlayer() && this.mRadioModeEnable == 1 && !this.mHasFirstFrameShown) {
            TTVideoEngineLog.i(logcatTag(), "OSPlayer in radioMode enter renderStart");
            _renderStart();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void onMediaPlayerSARChanged(MediaPlayer mediaPlayer, int i, int i2) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "onSARChanged = " + i + ", " + i2);
        }
        notifySARChanged(i, i2);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void onMediaPlayerSeekComplete(MediaPlayer mediaPlayer, boolean z) {
        _seekComplete(z);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void onMediaPlayerVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        TTVideoEngineLog.i(logcatTag(), "video size changed = " + i + ", " + i2);
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.updateTexDimension(i, i2);
            if (this.mPlayBackUsedSR && !this.mSRIgnoreRes && !videoSurface.supportProcessResolution(i, i2)) {
                TTVideoEngineLog.i(logcatTag(), "VideoSurface resolution not support for sr");
                doOpenSR(0, Error.ResolutionNotSupport);
            }
            if (mediaPlayer != null) {
                videoSurface.setIntOption(133, mediaPlayer.getIntOption(139, -1));
                videoSurface.setIntOption(169, mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DATASPACE, -1));
            }
        }
        if (this.mSetHdrInfoToTextureRenderEnabled != 0) {
            _setHDRInfoToTexturerender(mediaPlayer);
        }
        if (!this.mFixSetDisplayModeSARBug) {
            setDisplayVideoSize(i, i2);
        }
        notifyVideoSizeChanged(i, i2);
        if (this.mSeamSwitchingResolution || !this.mFirstGetWidthHeight) {
            return;
        }
        TTVideoEngineLog.d(logcatTag(), "changed video size set");
        this.mFirstGetWidthHeight = false;
        this.mLogger.setStartPlayWidth(i);
        this.mLogger.setStartPlayHeight(i2);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void openTextureSR(boolean z, boolean z2) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "[SRLog]openTextureSR =  sr = " + z + ", open =" + z2 + " srStrategyMode=" + this.mSRStrategy.getSRStrategyMode());
        }
        if (FeatureManager.hasPermission("super_resolution")) {
            if (!TTVideoEngine.isSupportSR(this.mSrBackend)) {
                TTVideoEngineLog.d(logcatTag(), "[SRLog]openTextureSR disabled by VodSettings backend:" + this.mSrBackend);
                return;
            }
            if (this.mSRStrategy.getSRStrategyMode() == 0) {
                return;
            }
            this.mSRStrategy.setSRStrategyMode(1);
            this.mUseSRTexture = z;
            this.mTextureSrOpen = z2 ? 1 : 0;
            int i = (z && z2) ? 0 : Error.UserClose;
            if (this.mDynamicControlSR) {
                doOpenSR(z2 ? 1 : 0, i);
            }
        }
    }

    public int parseP2PCDNType(String str) {
        int iIndexOf;
        int i;
        if (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf("cdn_type=")) == -1 || (i = iIndexOf + 9) >= str.length()) {
            return 0;
        }
        char cCharAt = str.charAt(i);
        if (Character.isDigit(cCharAt)) {
            return Character.getNumericValue(cCharAt);
        }
        return 0;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void pause() {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "pause," + this);
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(2);
        } else {
            _doPause();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void pauseByInterruption() {
        TTVideoEngineLog.i(logcatTag(), "pause by interruption");
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(11);
        } else {
            _pauseByInterruption();
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void play() throws NumberFormatException {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "play:" + this);
        }
        if (this.mState == 5) {
            TTVideoEngineLog.e(logcatTag(), "already released, return");
            return;
        }
        Iterator<VideoEngineStateListener> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().onEnginePlay(this.mEngineWrapper);
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(1);
        } else {
            _doPlay();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void playUrlChanged(int i, String str, String str2) {
        if (this.mCurrentUrlIndex == i) {
            return;
        }
        this.mCurrentUrlIndex = i;
        this.mCurrentUrl = str;
        if (i != 0) {
            this.mListenerCompact.onPlayUrlChanged(i, str, str2);
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void prepare() throws NumberFormatException {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "prepare," + this);
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(22);
        } else {
            _doPrepare();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void receivedError(Error error) throws NumberFormatException {
        int i;
        IVideoModel iVideoModel;
        int i2;
        IntertrustDrmHelper intertrustDrmHelper;
        this.mAllowedExpiredModel = false;
        _updateLogTime();
        if (this.mUserStopped) {
            this.mState = 0;
            return;
        }
        int i3 = this.mPlayAPIVersion;
        int i_getPlayerTime = _getPlayerTime();
        if (!this.mRetrying) {
            int i4 = this.mStartTime;
            if (i4 != 0) {
                this.mLastPlaybackTime = i4;
                this.mStartTime = 0;
            } else if (isInHousePlayer() || (!isInHousePlayer() && this.mPrepared && !this.mSeamSwitchingResolution)) {
                int i5 = this.mDuration;
                if (i5 <= 0 || i_getPlayerTime - i5 <= -1000) {
                    this.mLastPlaybackTime = i_getPlayerTime;
                } else {
                    this.mLastPlaybackTime = 0;
                }
            }
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        int i6 = 3;
        boolean z = mediaPlayer != null && (mediaPlayer.isOSPlayer() || this.mMediaPlayer.getPlayerType() == 3 || this.mMediaPlayer.getPlayerType() == 4 || this.mMediaPlayer.getPlayerType() == 5);
        if (!isInHousePlayer() && getConfigInt(34, this.mDrmType) == 2) {
            z = false;
        }
        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
        if (mediaPlayer2 != null && (mediaPlayer2.getPlayerType() == 0 || this.mMediaPlayer.getPlayerType() == 2)) {
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
            this.mIsStartPlayAutomatically = true;
        }
        this.mErrorCount++;
        this.mAccumulatedErrorCount++;
        this.mState = 4;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            switch (FeatureManager.getSDKAuthStatus()) {
                case 401:
                    error.internalCode = 401;
                    break;
                case 402:
                    error.internalCode = 402;
                    break;
                case 403:
                    error.internalCode = 403;
                    break;
            }
            TTVideoEngineLog.i(logcatTag(), "videoEngine failed:" + error.toString());
        }
        if (this.mShouldStop) {
            return;
        }
        if (error.code == -30001) {
            TTVideoEngineLog.d(logcatTag(), "auth failed");
            int i7 = error.internalCode;
            if (i7 == -310000 || i7 == -310003 || i7 == -310001 || i7 == -310002) {
                this.mMediaPlayer.release();
                this.mMediaPlayer = null;
                _notifyError(error);
                return;
            } else if (!FeatureManager.isLicenseExpired()) {
                _notifyError(error);
                return;
            }
        }
        if (error.code == -1094995529 && !InfoWrapper.isEnableInvalidDataErrorRetry()) {
            TTVideoEngineLog.e(logcatTag(), "Invalid data found when processing input, not need to retry");
            _notifyError(error);
            return;
        }
        int i8 = error.code;
        if (i8 == -499697 || i8 == -499696) {
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
            _notifyError(error);
            return;
        }
        if (i8 == -499981 && !this.mCodecStrategyAdapter.isCodecStrategyValid()) {
            TTVideoEngineLog.e(logcatTag(), "Start codec failed, not need to retry");
            _notifyError(error);
            return;
        }
        int i9 = error.code;
        if (i9 == -9965) {
            TTVideoEngineLog.e(logcatTag(), "Data source is not set or invalid, not need to retry");
            _notifyError(error);
            return;
        }
        if (i9 == -499897) {
            TTVideoEngineLog.e(logcatTag(), "http forbidden 403");
            this.mLogger.setIntOption(142, 1);
            _notifyError(error);
            return;
        }
        if (error.domain.equals(Error.IntertrustDRM) && (intertrustDrmHelper = this.mIntertrustDrmHelper) != null) {
            intertrustDrmHelper.stop();
        }
        int i10 = error.code;
        if (i10 == -9939) {
            _notifyError(error);
            return;
        }
        if (i10 == -9987) {
            TTVideoEngineLog.e(logcatTag(), "can't decrypt video");
            _notifyError(error);
            return;
        }
        if (i10 == -9988) {
            TTVideoEngineLog.e(logcatTag(), "decode encryptionkey error, not need to retry");
            _notifyError(error);
            return;
        }
        if (i10 == -9990) {
            TTVideoEngineLog.e(logcatTag(), "invalid request, no need to retry");
            _notifyError(error);
            return;
        }
        if (this.mErrorCount >= 3) {
            TTVideoEngineLog.e(logcatTag(), "videoEngine retry failed");
            _notifyError(error);
            return;
        }
        if (this.mAccumulatedErrorCount >= getConfigInt(28, this.mMaxAccumulatedCountSetByUser)) {
            TTVideoEngineLog.e(logcatTag(), "videoEngine retry failed:reach maxAccumulatedErrorCount");
            _notifyError(error);
            return;
        }
        int i11 = error.code;
        if (i11 == -9966) {
            TTVideoEngineLog.e(logcatTag(), "invalid url");
            _notifyError(error);
            return;
        }
        if (i11 == -499897) {
            if (this.mIsDirectURL) {
                TTVideoEngineLog.e(logcatTag(), "directUrl 403");
                this.mLogger.setIntOption(142, 1);
                _notifyError(error);
                return;
            } else {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                    TTVideoEngineLog.e(logcatTag(), String.format(Locale.getDefault(), "-499897 happen, enable MDL:%d, MDL running:%d, mdlFallbackApiRetry option:%d", Integer.valueOf(getConfigInt(160, this.mDataLoaderEnable)), Integer.valueOf(DataLoaderHelper.getDataLoader().isRunning() ? 1 : 0), Integer.valueOf(this.mFallbackApiRetry)));
                }
                this.mLogger.setIntOption(142, 2);
            }
        }
        String currentURL = this.mURLInfo.getCurrentURL();
        if ((error.domain.equals(Error.VideoOSPlayer) || error.equals(Error.VideoExoPlayer) || error.code == -499975) && !TextUtils.isEmpty(currentURL) && currentURL.startsWith(Module.MDL)) {
            i = 2;
            if (this.mIsDirectURL && this.mDirectURL.startsWith(Module.MDL)) {
                DataLoaderHelper.getDataLoader().setIntValue(1004, -1);
                this.mDirectURL = DataLoaderHelper.getDataLoader()._getProxyUrl(this.mDirectURL);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(logcatTag(), "mdl failed: mIsDirectURL: " + this.mIsDirectURL + ", mDirectUrlSrc: " + this.mDirectUrlSrc);
                }
            } else if (!TextUtils.isEmpty(currentURL) && currentURL.startsWith(Module.MDL)) {
                DataLoaderHelper.getDataLoader().setIntValue(1004, -1);
                this.mURLInfo.setHostURL(DataLoaderHelper.getDataLoader()._getProxyUrl(currentURL));
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(logcatTag(), "mdl failed: urlInfo: " + currentURL);
                }
            } else if (error.domain.equals(Error.VideoOSPlayer) || error.domain.equals(Error.VideoExoPlayer)) {
                DataLoaderHelper.getDataLoader().setIntValue(1004, -1);
            }
        } else {
            i = 2;
        }
        this.mRetrying = true;
        if (error.domain.equals(Error.VideoOwnPlayer)) {
            this.mRetryingNotHandleError = true;
        }
        int retryStrategy = error.getRetryStrategy();
        String stringOption = this.mConfigCenterVersion > 0 ? this.mEngineConfig.getStringOption(1000) : this.mCodecType;
        boolean z2 = this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(17) == 1 : this.mDashEnabled;
        boolean z3 = this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(33) == 1 : this.mBashEnabled;
        if ((stringOption.equals("h265") || stringOption.equals("h266") || z2 || z3 || this.mHttpsEnabled) && z) {
            if (this.mConfigCenterVersion > 0) {
                this.mEngineConfig.setStringOption(1000, "h264");
            } else {
                this.mCodecType = "h264";
            }
            this.mDashEnabled = false;
            this.mEngineConfig.setIntOption(17, 0);
            this.mBashEnabled = false;
            this.mEngineConfig.setIntOption(33, 0);
            this.mEnableHttps = false;
            this.mEngineConfig.setIntOption(312, 0);
            this.mRetryEnableHttps = false;
            this.mForceCodec = "h264";
            retryStrategy = 1;
        }
        int iClearByErrcode = clearByErrcode(error, z);
        if (iClearByErrcode == 10) {
            return;
        }
        if (iClearByErrcode != 11) {
            retryStrategy = iClearByErrcode;
        }
        int i12 = error.code;
        if (i12 == -499977 || i12 == -499978 || i12 == -499699 || i12 == -499698 || (i12 == -499981 && ((i2 = this.mDrmType) == 3 || i2 == 5))) {
            if (getConfigInt(37, this.mDrmRetry ? 1 : 0) != 1) {
                _notifyError(error);
                return;
            } else {
                this.mDrmType = 0;
                this.mEngineConfig.setIntOption(34, 0);
                retryStrategy = 3;
            }
        }
        int i13 = this.mErrorCount == i ? 1 : retryStrategy;
        if (this.mIsLocal || this.mIsDirectURL || ((z3 && this.mBashRetryRestartPlayer) || ((iVideoModel = this.mVideoModel) != null && iVideoModel.getVideoRefBool(253)))) {
            i13 = 3;
        }
        if (this.mIsPlayItem) {
            this.mIsPlayItem = false;
            i13 = 1;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "retry strategy:" + i13);
        }
        if (i3 != this.mPlayAPIVersion && TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "APIVersion rollback from PLAY_API_VERSION_" + i3 + " to PLAY_API_VERSION_" + this.mPlayAPIVersion + " errorCount:" + this.mErrorCount);
        }
        if (i13 == 3 && !this.mIsLocal && error.code == -2139062143) {
            this.mMediaPlayer = null;
        }
        if (this.mIsPreloaderItem) {
            if (this.mVideoModel != null) {
                i13 = 2;
            } else {
                VideoInfoFetcher videoInfoFetcher = this.mFetcher;
                if (videoInfoFetcher != null) {
                    videoInfoFetcher.cancel();
                }
                i13 = 1;
            }
            this.mIsPreloaderItem = false;
        }
        if (error.code == -499981 && this.mCodecStrategyAdapter.isCodecStrategyValid()) {
            i13 = 12;
        }
        if (error.code == -30001 && FeatureManager.isLicenseExpired()) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                error.internalCode = 2;
                TTVideoEngineLog.i(logcatTag(), "videoEngine really failed:" + error.toString());
            }
            fallbackOSPlayer();
        } else {
            i6 = i13;
        }
        if (i6 != 0) {
            this.mLogger.movieShouldRetry(error, i6, i3);
        }
        if (i6 == 1) {
            if (this.mLooperThread.checkSendMainLooper()) {
                this.mLooperThread.postMainLooperMessage(413, 0, 0, error, this.mAPIString);
            } else {
                this.mListenerCompact.onVideoURLRouteFailed(error, this.mAPIString);
            }
        }
        _retry(i6, error);
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void release() {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "release," + this);
        }
        Iterator<VideoEngineStateListener> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().onEngineStop(this.mEngineWrapper);
        }
        this.mShouldStop = true;
        this.mPrepared = false;
        this.mReleased = true;
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(4);
        } else {
            _doRelease();
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void releaseAsync() {
        PlayerMetrics.getInstance().refreshWhenEnd();
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "releaseAsync," + this);
        }
        Iterator<VideoEngineStateListener> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().onEngineStop(this.mEngineWrapper);
        }
        this.mShouldStop = true;
        this.mPrepared = false;
        this.mReleased = true;
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(5);
        } else {
            _doReleaseAsync();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void removeVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        this.mListenerCompact.removeVideoEngineCallback(videoEngineCallback);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void resetMediaPlayerOptions() {
        super.resetMediaPlayerOptions();
        if (this.mEnableVolumeBalance == 1) {
            this.mMediaPlayer.setFloatOption(303, this.mAEPreGain);
            this.mMediaPlayer.setFloatOption(304, this.mAEThreshold);
            this.mMediaPlayer.setFloatOption(306, this.mAEPredelay);
            this.mMediaPlayer.setFloatOption(305, this.mAERatio);
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_TYPE, this.mAEType);
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_LUFS, this.mSrcLoudness);
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS, this.mTarLoudness);
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, this.mSrcPeak);
            this.mMediaPlayer.setFloatOption(1151, this.mReleaseTime);
            this.mMediaPlayer.setFloatOption(1152, this.mLookAheadTime);
            this.mMediaPlayer.setFloatOption(1153, this.mLuRange);
            this.mMediaPlayer.setFloatOption(1154, this.mLuStart);
            this.mMediaPlayer.setFloatOption(1155, this.mLuEnd);
            this.mMediaPlayer.setFloatOption(1156, this.mMaxMomLu);
            this.mMediaPlayer.setFloatOption(1157, this.mMaxShortermLu);
            this.mMediaPlayer.setIntOption(1159, this.mVolumInfoVer);
            this.mMediaPlayer.setIntOption(1160, this.mDeviceAEPlayAbility);
            this.mMediaPlayer.setStringOption(1158, this.mAEConfigJson);
            this.mMediaPlayer.setStringOption(1161, this.mVolumeInfoJson);
            this.mMediaPlayer.setStringOption(1162, this.mAEGraphConfig);
        }
        this.mMediaPlayer.setIntOption(224, this.mEnableClockResumeResetEof);
        this.mMediaPlayer.setIntOption(302, this.mEnableVolumeBalance);
        this.mMediaPlayer.setIntOption(370, this.mEnableLoadControlBufferingTimeout);
        this.mMediaPlayer.setIntOption(570, this.mMdlEnableSeekReopen);
        this.mMediaPlayer.setIntOption(855, this.mAVSyncInterruptEnable);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, (this.mIsStartPlayAutomatically && this.mIsPreDecodeAutoPause) ? 0 : 1);
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "pre decode auto pause : " + this.mIsPreDecodeAutoPause);
            TTVideoEngineLog.i(logcatTag(), "read cache mode : " + this.mIsStartPlayAutomatically + "start time skip: " + this.mEnableStartTimeSkipAvSkipSerial);
        }
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_READ_CACHE_MODE, this.mIsStartPlayAutomatically ? 0 : this.mReadCacheMode);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_AUTO_RANGE_OFFSET, this.mAutoRangeOffset);
        this.mMediaPlayer.setIntOption(1013, this.mEnableStartTimeSkipAvSkipSerial);
        if (this.mDangerBufferThreshold > 0) {
            TTVideoEngineLog.i(logcatTag(), "buffer threshold enable");
            this.mMediaPlayer.setIntOption(296, 1);
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, this.mDangerBufferThreshold);
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD, this.mSecureBufferThreshold);
        }
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_BYTEVC1_SW_FORBIDDEN, this.mForbidh265SoftwareDecode);
        this.mMediaPlayer.setStringOption(462, DrmUtils.getEngineUniqueId(this.mContext));
        long drmExpireTime = DrmUtils.getDrmExpireTime(this.mAuthorization);
        if (drmExpireTime > 0) {
            this.mMediaPlayer.setLongOption(471, drmExpireTime);
        }
        ListenerCompact listenerCompact = this.mListenerCompact;
        if (listenerCompact != null) {
            String encryptedLocalTime = listenerCompact.getEncryptedLocalTime();
            if (TextUtils.isEmpty(encryptedLocalTime)) {
                return;
            }
            this.mMediaPlayer.setStringOption(472, encryptedLocalTime);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void saveEvent() {
        this.mLooperThread.runOnLooperThread(new Runnable() { // from class: com.ss.ttvideoengine.oOOooşoOOooವş
            @Override // java.lang.Runnable
            public final void run() {
                TTVideoEngineImpl.m13190O0O0oO0O0o(this.f14969oOOoooOOoo);
            }
        });
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public Bitmap saveFrame() {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface == null) {
            return null;
        }
        try {
            return videoSurface.saveFrame();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void seekTo(int i, SeekCompletionListener seekCompletionListener) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "seek to time:" + i);
        }
        this.mSeekCompletionListener = seekCompletionListener;
        if (this.mMediaPlayer != null && this.mStarted) {
            _updateCurrentPlaybackPosition(i, false);
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(7, i);
        } else {
            _seekTo(i, false);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setABRListener(ABRListener aBRListener) {
        this.mListenerCompact.setABRListener(aBRListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setAIBarrageInfoListener(AIBarrageSimpleCallback aIBarrageSimpleCallback) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            String strLogcatTag = logcatTag();
            StringBuilder sb = new StringBuilder();
            sb.append("AIBarrage: set listen exist: ");
            sb.append(aIBarrageSimpleCallback != null ? 1 : 0);
            TTVideoEngineLog.i(strLogcatTag, sb.toString());
        }
        this.mAIBarrageInfoListener = aIBarrageSimpleCallback;
        if (this.mAIBarrageInfoInterface == null) {
            this.mAIBarrageInfoInterface = new MaskInfo() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.4
                public AnonymousClass4() {
                }

                @Override // com.ss.ttm.player.MaskInfo
                public void onMaskInfoCallback(int i, int i2, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl.mAIBarrageInfoListener == null || tTVideoEngineImpl.getConfigInt(512, tTVideoEngineImpl.mEnableAIBarrage) <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "AIBarrage listener is null or switcher is off");
                    } else {
                        TTVideoEngineImpl.this.mAIBarrageInfoListener.onBarrageInfoCallBack(i, i2, str);
                    }
                }
            };
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setAIBarrageUrl(String str) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "AIBarrage: setUrl " + str);
        }
        this.mAIBarrageUrl = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setAdditionSubModel(SubModelProvider subModelProvider) {
        switchAdditionSubModel(subModelProvider);
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setAsyncInit(boolean z, int i) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(50, z ? 1 : 0, i);
        } else {
            _doSetAsyncInit(z, i);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setAudioProcessor(AudioProcessor audioProcessor) {
        if (this.mAsyncSetAudioProcessor == 1 && this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(109, TTVideoEngineInterface.PLAYER_OPTION_AUDIO_PROCESSOR_OBJECT, 0, audioProcessor);
            return;
        }
        this.mAudioProcessor = audioProcessor;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            ((MediaPlayerWrapper) mediaPlayer).setAudioProcessor(audioProcessor);
            if (audioProcessor != null || this.mEnableCheckUnbindAudioProcessor <= 0) {
                return;
            }
            _doUnbindAudioProcessor();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setAutoRangeRead(int i, int i2) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "set auto range read = " + i + ", " + i2);
        }
        this.mReadCacheMode = i;
        this.mAutoRangeOffset = i2;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setBarrageMaskHeadLen(int i) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setBarrageMaskHeadLen " + i);
        }
        this.mMaskHeaderLen = i;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setBarrageMaskUrl(String str) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setBarrageMaskUrl " + str);
        }
        this.mBarrageMaskUrl = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setBarrageMaskUrlUseDataLoader(String str, String str2) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setBarrageMaskUrl " + str);
        }
        this.mBarrageMaskUrl = str;
        this.mMaskFileHash = str2;
        StrategyHelper.buildMaskInfo(this.mMediaInfoMap, str, str2);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setBufferProcessCallback(BufferProcessCallback bufferProcessCallback) {
        this.mLooperThread.runOnLooperThread(new Runnable() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.7
            final /* synthetic */ BufferProcessCallback val$callback;

            public AnonymousClass7(BufferProcessCallback bufferProcessCallback2) {
                bufferProcessCallback = bufferProcessCallback2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TTVideoEngineImpl.this.mBufferProcessCallback = bufferProcessCallback;
                if (TTVideoEngineImpl.this.mBufferProcessCallback != null) {
                    TTVideoEngineImpl.this.mBufferProcessCallback.setProtoName(TTVideoEngineImpl.this.mBufferProcessProtoName);
                }
                TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                if (tTVideoEngineImpl.mMediaPlayer != null) {
                    if (tTVideoEngineImpl.mBufferProcessCallback == null) {
                        TTVideoEngineImpl.this.mMediaPlayer.setTraitObject(8, null);
                    } else {
                        TTVideoEngineImpl tTVideoEngineImpl2 = TTVideoEngineImpl.this;
                        tTVideoEngineImpl2.mMediaPlayer.setTraitObject(8, new BufferProcessProto(tTVideoEngineImpl2.mBufferProcessCallback));
                    }
                }
            }
        });
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setBufferThresholdControl(int i, int i2) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setBufferThresholdControl= " + i + ", " + i2);
        }
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if (DataLoaderHelper.getDataLoader().getIntValue(1150) == 1) {
            i = 0;
            i2 = 0;
        }
        this.mDangerBufferThreshold = i;
        this.mSecureBufferThreshold = i2;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCacheControlEnabled(boolean z) {
        this.mCacheControlEnabled = z;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCacheFilePathListener(CacheFilePathListener cacheFilePathListener) {
        this.mCacheFilePathListener = cacheFilePathListener;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCacheInfoLists(String[] strArr, long[] jArr) {
        DataLoaderHelper.getDataLoader().setCacheInfoLists(strArr, jArr);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCustomHeader(String str, String str2) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(57, 0, 0, str, str2);
        } else {
            _doSetCustomHeader(str, str2);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCustomHeaderSync(String str, String str2) {
        _doSetCustomHeader(str, str2);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCustomInfo(IVideoEventLogger.VideoEventCustomInfo videoEventCustomInfo, Object obj) {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setCustomInfo(videoEventCustomInfo, obj);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCustomStr(String str) {
        if (this.mLogger == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (str.length() > 512) {
            str = str.substring(0, 512);
            TTVideoEngineLog.i(logcatTag(), "customStr too long to be truncated!");
        }
        this.mLogger.setCustomStr(str);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDataSource(DataSource dataSource) {
        this.mDataSource = dataSource;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDecryptionKey(String str) {
        TTVideoEngineLog.i(logcatTag(), "setDecryptionKey");
        this.mDecryptionKey = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDefaultFileCacheDir(String str) {
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setDirectURL(String str) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(19, 0, 0, str);
        } else {
            _doSetDirectURL(str, new String[]{str});
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoader(String str, String str2) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setDirectUrlUseDataLoader(str, str2, this.mVideoID);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoaderByFilePath(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(21, 0, 0, str, str2);
        } else {
            setDirectUrlUseDataLoaderByFilePath(new String[]{str}, str2);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDisplayMode(final View view, final int i) {
        this.mLooperThread.runOnLooperThread(new Runnable() { // from class: com.ss.ttvideoengine.O0oOoųO0oOoৈų
            @Override // java.lang.Runnable
            public final void run() {
                this.f14950oOOoooOOoo.doSetDisplayMode(view, i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDrmLicenseAuthToken(String str) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(36, 0, 0, str);
        } else {
            doSetDrmLicenseAuthToken(str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setEffect(Bundle bundle) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "setEffect:" + bundle.toString() + " TextureSurface:" + this.mTextureSurface);
        }
        if (bundle != null && bundle.getInt("action") == 21 && bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE) == 5) {
            setSRInitConfigWithBundle(bundle);
        } else if (bundle == null || bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE) != 1) {
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null) {
                videoSurface.setEffect(bundle);
            } else {
                this.mEffectBundle.offer(bundle);
            }
        } else {
            bundle.putBoolean(TextureRenderStrategyInterface.KEY_STRATEGY_HAS_FIRST_FRAME_SHOW, this.mHasFirstFrameShown);
            this.mTRSrategy.setEffect(bundle, this.mTextureSurface);
        }
        this.mLogger.setEffect(bundle);
        if (bundle != null) {
            try {
                if (bundle.containsKey(TextureRenderKeys.KEY_IS_EFFECT_TYPE)) {
                    this.effectTypeSet.add(Integer.valueOf(bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE)));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setEncodedKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TTVideoEngineLog.i(logcatTag(), "setEncodedKey");
        this.mSpadea = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setExpectedParams(@NonNull Resolution resolution, @Nullable Map<Integer, String> map) {
        this.expectedResolution = resolution;
        this.expectedParams = map;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setExternLogListener(ExternVideoLoggerListener externVideoLoggerListener, String str) {
        this.mExternVideoLoggerListener = externVideoLoggerListener;
        this.mExternLogKey = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setExtraSurface(Surface surface, int i) {
        synchronized (this.mExtraSurfaceQueue) {
            this.mExtraSurfaceQueue.offer(new Pair<>(surface, Integer.valueOf(i)));
            _setExtraSurface();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setFFmpegProtocolObject(TTVideoEngineFFmpegProtocol tTVideoEngineFFmpegProtocol) {
        if (tTVideoEngineFFmpegProtocol == null) {
            return;
        }
        this.mFFmpegProtocol = tTVideoEngineFFmpegProtocol;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setFetchHeaders(Map<String, String> map) {
        this.mFetcherHeaders = map;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setFileCacheDir(String str) {
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setFloatOption(int i, float f) {
        if (this.mConfigCenterVersion > 0) {
            setFloatOption2(i, f);
            return;
        }
        if (ConfigItemFactory.isCommonPlayerOption(i)) {
            this.mOptionHolder.setFloatOption(i, f);
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setFloatOption(i, f);
            }
        }
        if (i == 359) {
            this.mSpeedXDropFPSLimit = f;
        } else if (i == 535) {
            this.mNetworkSpeedReportSamplingRate = f;
            this.mLogger.setFloatOption(20, f);
        } else if (i == 651) {
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null) {
                videoSurface.setFloatOption(4, f);
            }
        } else if (i == 722) {
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.setVrDisplayDistance(f);
            }
        } else if (i != 723) {
            switch (i) {
                case 325:
                    this.mAEPreGain = f;
                    break;
                case 326:
                    this.mAEThreshold = f;
                    break;
                case 327:
                    this.mAERatio = f;
                    break;
                case 328:
                    this.mAEPredelay = f;
                    break;
                default:
                    switch (i) {
                        case 344:
                            this.mTarLoudness = f;
                            MediaPlayer mediaPlayer2 = this.mMediaPlayer;
                            if (mediaPlayer2 != null) {
                                mediaPlayer2.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS, f);
                                break;
                            }
                            break;
                        case 345:
                            this.mHasSetAESrcLoudness = true;
                            this.mSrcLoudness = f;
                            MediaPlayer mediaPlayer3 = this.mMediaPlayer;
                            if (mediaPlayer3 != null) {
                                mediaPlayer3.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_LUFS, f);
                                break;
                            }
                            break;
                        case 346:
                            this.mHasSetAESrcPeak = true;
                            this.mSrcPeak = f;
                            MediaPlayer mediaPlayer4 = this.mMediaPlayer;
                            if (mediaPlayer4 != null) {
                                mediaPlayer4.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, f);
                                break;
                            }
                            break;
                        case 347:
                            this.mAEForbidCompressor = f > 0.0f;
                            break;
                        case 348:
                            this.mReleaseTime = f;
                            break;
                        case 349:
                            this.mLookAheadTime = f;
                            break;
                        case TTVideoEngineInterface.PLAYER_OPTION_AE_LU_RANG /* 350 */:
                            this.mLuRange = f;
                            MediaPlayer mediaPlayer5 = this.mMediaPlayer;
                            if (mediaPlayer5 != null) {
                                mediaPlayer5.setFloatOption(1153, f);
                                break;
                            }
                            break;
                        case 351:
                            this.mLuStart = f;
                            MediaPlayer mediaPlayer6 = this.mMediaPlayer;
                            if (mediaPlayer6 != null) {
                                mediaPlayer6.setFloatOption(1154, f);
                                break;
                            }
                            break;
                        case 352:
                            this.mLuEnd = f;
                            MediaPlayer mediaPlayer7 = this.mMediaPlayer;
                            if (mediaPlayer7 != null) {
                                mediaPlayer7.setFloatOption(1155, f);
                                break;
                            }
                            break;
                        case 353:
                            this.mMaxMomLu = f;
                            MediaPlayer mediaPlayer8 = this.mMediaPlayer;
                            if (mediaPlayer8 != null) {
                                mediaPlayer8.setFloatOption(1156, f);
                                break;
                            }
                            break;
                        case 354:
                            this.mMaxShortermLu = f;
                            MediaPlayer mediaPlayer9 = this.mMediaPlayer;
                            if (mediaPlayer9 != null) {
                                mediaPlayer9.setFloatOption(1157, f);
                                break;
                            }
                            break;
                        default:
                            switch (i) {
                                case 526:
                                    this.mABRStartupBandwidthParameter = f;
                                    break;
                                case TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER /* 527 */:
                                    this.mABRStallPenaltyParameter = f;
                                    break;
                                case TTVideoEngineInterface.PLAYER_OPTION_ABR_SWITCH_PENALTY_PARAMETER /* 528 */:
                                    this.mABRSwitchPenaltyParameter = f;
                                    break;
                                case TTVideoEngineInterface.PLAYER_OPTION_ABR_BANDWIDTH_PARAMETER /* 529 */:
                                    this.mABRBandwidthParameter = f;
                                    break;
                                default:
                                    super.setFloatOption(i, f);
                                    break;
                            }
                    }
            }
        } else {
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (iVideoEventLogger2 != null) {
                iVideoEventLogger2.setVrDisplayFrameRate(f);
            }
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "set float option key:" + i + ",value:" + f);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setGearStrategyEngineConfig(GearStrategyConfig gearStrategyConfig) {
        if (gearStrategyConfig == null) {
            return;
        }
        this.mGearStrategyConfig = gearStrategyConfig;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setGearStrategyExtraParams(Map<String, Object> map) {
        this.mGearStrategyExtraParams = map;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setGearStrategyListener(IGearStrategyListener iGearStrategyListener, Object obj) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "[GearStrategy]setGearStrategyListener listener=" + iGearStrategyListener + " userData=" + obj);
        }
        this.mGearStrategyConfig.setGearStrategyListener(iGearStrategyListener).setUserData(obj);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setGroupID(String str) {
        this.mGroupID = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setGroupIdUseDataLoader(String str) {
        this.mMDLGroupId = str;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "set groupID: " + this.mMDLGroupId);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setIntOption(int i, int i2) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(101, i, i2);
        } else {
            _doSetIntOption(i, i2);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setIsMute(boolean z) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setIsMute:" + z);
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(10, z ? 1 : 0);
        } else {
            _setPlayerMute(z);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setLensParams(Bundle bundle) {
        this.mLensBundle = bundle;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setListener(VideoEngineListener videoEngineListener) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "setListener " + videoEngineListener);
        }
        this.mListenerCompact.setVideoEngineListener(videoEngineListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setLiveID(String str) {
        setVideoID(str);
        this.mLogger.setPlayType(1);
        this.mPlayType = 1;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setLoadControl(LoadControl loadControl) {
        this.mLoadControlInterface = loadControl;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setLocalURL(String str) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(18, 0, 0, str);
        } else {
            _doSetLocalURL(str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setLoggerIntOption(int i, int i2) {
        this.mLogger.setIntOption(i, i2);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setLoggerLongOption(int i, long j) {
        this.mLogger.setLongOption(i, j);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setLongOption(int i, long j) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(102, i, 0, Long.valueOf(j));
        } else {
            _doSetLongOption(i, j);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setLooping(boolean z) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setLooping:" + z);
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(6, z ? 1 : 0);
        } else {
            _doSetLooping(z);
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "set looping value:" + (z ? 1 : 0));
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setMDLCacheKeyGeneratorForSubModel(MDLCacheKeyGenerator mDLCacheKeyGenerator) {
        this.mMDLCacheKeyGenerator = mDLCacheKeyGenerator;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setMaskInfoListener(MaskInfoListener maskInfoListener) {
        this.mMaskInfoListener = maskInfoListener;
        if (this.mMaskInfoInterface == null) {
            this.mMaskInfoInterface = new MaskInfo() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.3
                public AnonymousClass3() {
                }

                @Override // com.ss.ttm.player.MaskInfo
                public void onMaskInfoCallback(int i, int i2, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl.mMaskInfoListener == null || tTVideoEngineImpl.getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_OPEN_BARRAGE_MASK, tTVideoEngineImpl.mEnableBarrageMask) <= 0) {
                        return;
                    }
                    TTVideoEngineImpl.this.mMaskInfoListener.onMaskInfoCallback(i, i2, str);
                }
            };
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void setMediaPlayerOptions() {
        super.setMediaPlayerOptions();
        this.mMediaPlayer.setIntOption(1073, this.mEnableSetAudioProcessorAfterPlay);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CHECK_UNBIND_AUDIOPROCESSOR, this.mEnableCheckUnbindAudioProcessor);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLUSH_SEEK, this.mEnableFlushSeek);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_SUBID, this.mCurrentSubId);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_OPT_SUB_FIRST_LOAD_TIME, this.mEnableOptSubLoadTime);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SUBTITLE_SENSE_BUFFERING, this.mEnableSubtitleSenseBuffering);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SUBTITLE_LAZY_LOADING, this.mEnableSubtitleLazyLoading);
        this.mMediaPlayer.setIntOption(1800, this.mMaskDelayLoading);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_XHEAAC_SUPPORT, this.mEnablexHEAACSupport);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DECODE_AAC_THROUGH_FDKAAC, this.mDecodeAACThroughFDKAAC);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_AUDIO_SEEKING_NO_ACCURATE, this.mEnableAudioSeekingNoAccurate);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_THREAD_SAFE_REF, this.mThreadSafeRefSwitcher);
        this.mMediaPlayer.setIntOption(853, this.mOpenSubRetryTimes);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPT_SUB_SEARCH, this.mEnableOptSubSearch);
        this.mMediaPlayer.setIntOption(854, this.mEnableRecreateSubIfDetached);
        this.mMediaPlayer.setIntOption(185, this.mSoloPlayEnable);
        this.mMediaPlayer.setIntOption(201, this.mIsDisableShortSeek);
        this.mMediaPlayer.setIntOption(95, this.mMovPreferNearestSample);
        this.mMediaPlayer.setIntOption(96, this.mSkipFfmpegFindStreamInfo);
        this.mMediaPlayer.setIntOption(133, this.mDisableAccurateStart);
        this.mMediaPlayer.setIntOption(82, this.mFailTryAgain);
        this.mMediaPlayer.setIntOption(81, this.mBufferTimeout);
        this.mMediaPlayer.setIntOption(9, this.mNetworkTimeout * 1000000);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, this.mOriginalRetry);
        this.mMediaPlayer.setIntOption(253, this.mAccurateLayout);
        int i = this.mEGLNeedWorkAround;
        if (i == 0) {
            this.mMediaPlayer.setIntOption(183, i);
        }
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_VOICE_IN_PREPARE, this.mOpenVoiceEarly);
        this.mMediaPlayer.setIntOption(67, this.mDecoderType);
        this.mMediaPlayer.setIntOption(86, this.mBufferDataMiliSeconds);
        this.mMediaPlayer.setIntOption(110, this.mMaxBufferDataMilliSeconds);
        this.mMediaPlayer.setIntOption(111, this.mUnsupportedSampleRatesInBinary);
        this.mMediaPlayer.setIntOption(159, this.mFrameDropNum);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO, this.mLoopReferVideo);
        this.mMediaPlayer.setIntOption(79, this.mTestNetSpeed);
        this.mMediaPlayer.setIntOption(66, this.mTestNetSpeedDiff);
        int i2 = this.mPlayerCache;
        if (i2 != 0 && this.mCacheControlEnabled) {
            this.mMediaPlayer.setIntOption(24, i2);
        }
        this.mMediaPlayer.setIntOption(83, this.mTestAction);
        this.mMediaPlayer.setIntOption(37, this.mEnhancementType);
        this.mMediaPlayer.setIntOption(38, this.mScaleType);
        this.mMediaPlayer.setIntOption(36, this.mLayoutType);
        int renderType = EngineGlobalConfig.getInstance().getRenderType();
        if (renderType != -1) {
            this.mMediaPlayer.setIntOption(56, renderType);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "set renderType from static context, renderType:" + renderType);
            }
        } else {
            this.mMediaPlayer.setIntOption(56, this.mRenderType);
        }
        this.mMediaPlayer.setIntOption(301, this.mExposeSignal);
        this.mMediaPlayer.setIntOption(211, this.mNotifyBufferingDirectly);
        this.mMediaPlayer.setIntOption(247, this.mDisablePlayerTimeOut);
        this.mMediaPlayer.setIntOption(248, this.mEnableSeekInterrupt);
        this.mMediaPlayer.setIntOption(134, this.mMaxFps);
        this.mMediaPlayer.setIntOption(1010, this.mEnableDynamicFrameDropping);
        this.mMediaPlayer.setIntOption(1011, this.mFrameDroppingMultiple);
        this.mMediaPlayer.setIntOption(1012, this.mFrameDroppingCheckPeriod);
        this.mMediaPlayer.setIntOption(1014, this.mFrameDroppingCheckCount);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HW_SETMAXFPS, this.mHWMaxFps);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HW_ENABLE_DYNAMICFRAMEDROPPING, this.mHWEnableDynamicFrameDropping);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HW_DYNAMICFRAMEDROPPING_MULTIPLE, this.mHWFrameDroppingMultiple);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HW_DYNAMICFRAMEDROPPING_CHECKPERIOD, this.mHWFrameDroppingCheckPeriod);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HW_DYNAMICDROPPING_CHECKCOUNT, this.mHWFrameDroppingCheckCount);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_HWDROPFRAME_WHENVOISINDROPSTATE, this.mEnableHWDropFrameWhenVOIsInDropState);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_HWDROPFRAME_WHENAVOUTSYNCING, this.mEnableHWDropFrameWhenAVOutSyncing);
        int i3 = this.mCodecFramesDrop;
        if (i3 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_CODECFRAMESDROP, i3);
        }
        this.mMediaPlayer.setIntOption(192, this.mKsyFrameWait);
        this.mMediaPlayer.setIntOption(358, this.mSpeedXDrop);
        this.mMediaPlayer.setIntOption(278, this.mStopSourceAsync);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_POST_PREPARE, this.mPostPrepare);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DELAY_BUFFERING_UPDATE, this.mDelayBufferingUpdate);
        this.mMediaPlayer.setIntOption(199, this.mSkipAudioGraph);
        this.mMediaPlayer.setIntOption(256, this.mEglVersion);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, this.mCodecFrcLevel);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS, this.mPrepareCacheMs);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP, this.mEnableCacheTimeStamp);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_KEEP_FORMAT_THREAD_ALIVE, this.mKeepFormatThreadAlive);
        this.mMediaPlayer.setIntOption(297, this.mSkipBufferTimeout);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_POSITION_UPDATE_INTERVAL, this.mPosUpdateInterval);
        _configNativeRenderRotationAdapt();
        this.mMediaPlayer.setIntOption(565, this.mNativeRenderRotationAdapt);
        this.mMediaPlayer.setIntOption(664, this.mIgnoreAudioRenderEOSDelayMs);
        this.mMediaPlayer.setIntOption(666, this.mEnableMp4Check);
        this.mMediaPlayer.setIntOption(1004, this.mEnableDeinterlace);
        this.mMediaPlayer.setLongOption(668, this.mPrecisePausePts);
        int i4 = this.mMaxCodecNumsInPool;
        if (i4 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MAX_CODEC_NUMS_IN_POOL, i4);
        }
        this.mMediaPlayer.setIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BIND_CORE, this.mOptionHolder.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BIND_CORE, 0));
        this.mMediaPlayer.setIntOption(10001, this.mBindCore);
        this.mMediaPlayer.setIntOption(339, this.mCheckSilenceInterval);
        if (this.mHardwareDecodeEnablePlayer2 == 1) {
            this.mMediaPlayer.setIntOption(254, this.mNeedAdaptiveWorkaround);
            this.mMediaPlayer.setIntOption(400, this.mUseCodecPool);
            this.mMediaPlayer.setIntOption(90, this.mMediaCodecSyncMode);
            this.mMediaPlayer.setIntOption(215, this.mUseQcomLowLatency);
            this.mMediaPlayer.setIntOption(216, this.mMediaCodecSkipNonRef);
            int i5 = this.mUseQcomVpp;
            if (i5 == 1) {
                this.mMediaPlayer.setIntOption(212, i5);
                this.mMediaPlayer.setIntOption(213, this.mQcomVppLevel);
            }
            if (this.mEnableOppoControl == 1) {
                this.mMediaPlayer.setIntOption(184, 1);
            }
            this.mMediaPlayer.setIntOption(279, this.mDisableHWDecSeamless);
            int i6 = this.mEnableVideoCodecPixelAlign;
            if (i6 == 1) {
                this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, i6);
            }
            this.mMediaPlayer.setIntOption(401, this.mDisableMcReuse);
        }
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIOTRACK_CONTENTTYPE, this.mAudioTrackContentType);
        if (this.mEnableSharp == 1) {
            this.mMediaPlayer.setIntOption(189, 1);
        }
        if (this.mTimeBarPercentage == 1) {
            this.mMediaPlayer.setIntOption(312, 1);
        }
        if (EngineGlobalConfig.getInstance().getALogWriteAddr() > 0) {
            this.mMediaPlayer.setLongOption(231, EngineGlobalConfig.getInstance().getALogWriteAddr());
        }
        this.mMediaPlayer.setIntOption(223, this.mOutputLog);
        if (EngineGlobalConfig.getInstance().getOutputLogLevelPercise() >= 0) {
            this.mMediaPlayer.setIntOption(1501, EngineGlobalConfig.getInstance().getOutputLogLevelPercise());
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(logcatTag(), "set media Player percise loglever:" + EngineGlobalConfig.getInstance().getOutputLogLevelPercise());
            }
        } else {
            this.mMediaPlayer.setIntOption(984, EngineGlobalConfig.getInstance().getOutputLogLevel());
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(logcatTag(), "set media Player loglever:" + EngineGlobalConfig.getInstance().getOutputLogLevel());
            }
        }
        AudioProcessor audioProcessor = this.mAudioProcessor;
        if (audioProcessor != null) {
            ((MediaPlayerWrapper) this.mMediaPlayer).setAudioProcessor(audioProcessor);
        }
        if (this.mHLSChooseStreamCb != null || this.mEnableMasterM3u8ABR > 0) {
            this.mMediaPlayer.setTraitObject(7, new MyHLSChooseStreamInterface(this));
        }
        for (Map.Entry<Integer, TraitObject> entry : this.mTraitObjManager.getAll().entrySet()) {
            ((MediaPlayerWrapper) this.mMediaPlayer).setTraitObject(entry.getKey().intValue(), entry.getValue());
        }
        this.mMediaPlayer.setIntOption(48, this.mVoiceType);
        int i7 = this.mHardwareDropNonRef;
        if (i7 > 0) {
            this.mMediaPlayer.setIntOption(252, i7);
        }
        this.mMediaPlayer.setIntOption(88, this.mMediaCodecRender);
        this.mMediaPlayer.setIntOption(97, this.mUseMediacodecAudio);
        this.mMediaPlayer.setIntOption(536, this.mFindStreamInfoProbeSize);
        this.mMediaPlayer.setIntOption(537, this.mFindStreamInfoProbDuration);
        this.mMediaPlayer.setIntOption(538, this.mNetworkReconnectCount);
        this.mMediaPlayer.setIntOption(539, this.mDummyAudioSleep);
        this.mMediaPlayer.setIntOption(5003, this.mDisablePlayerStayAwake);
        _configNativeYV12Render();
        this.mMediaPlayer.setIntOption(542, this.mEnableNativeYV12Render);
        this.mMediaPlayer.setIntOption(550, this.mForceCloseCodec);
        this.mMediaPlayer.setIntOption(551, this.mFilePlayNoBuffering);
        this.mMediaPlayer.setIntOption(552, this.mNoBufferUpdate);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEBUG_UI_NOTIFY, this.mEnableDebugUINotify);
        this.mMediaPlayer.setIntOption(654, this.mGetMasterClockByPts);
        this.mMediaPlayer.setIntOption(348, this.mAlwaysDoAVSync);
        this.mMediaPlayer.setIntOption(557, this.mClipHEAACV2FirstPtsPacket);
        this.mMediaPlayer.setIntOption(558, this.mEnableVideoTimestampMonotonic);
        this.mMediaPlayer.setIntOption(559, this.mFeedPacketUntilEmpty);
        this.mMediaPlayer.setIntOption(257, this.mEnableFallbackSWDec);
        this.mMediaPlayer.setIntOption(560, this.mEnableDemuxNonBlockRead);
        this.mMediaPlayer.setIntOption(952, this.mMediacodecStopTimeout);
        this.mMediaPlayer.setIntOption(561, this.mEnableThreadPriority);
        this.mMediaPlayer.setIntOption(562, this.mThreadPriorityValue);
        this.mMediaPlayer.setIntOption(322, this.mRenderStallThreshold);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_INACCURATE_START, this.mEnableOptInaccurateStart);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_SEEK_CLK, this.mEnableOptSeekClk);
        this.mMediaPlayer.setIntOption(563, this.mEnableAudioTrackSmoothClock);
        this.mMediaPlayer.setIntOption(564, this.mDisableSpiltVoiceWrite);
        this.mMediaPlayer.setIntOption(566, this.mIgnoreDirectlyBuffering);
        this.mMediaPlayer.setIntOption(149, this.mEnableOutletDropLimit ? 1 : 0);
        this.mMediaPlayer.setIntOption(164, this.mEnableMediaCodecRealtime);
        this.mMediaPlayer.setIntOption(571, this.mEnablePreRenderBufferingUpdate);
        this.mMediaPlayer.setIntOption(572, this.mPreRenderBufferingUpdatePercentage);
        this.mMediaPlayer.setIntOption(573, this.mEnableHEAACV2PtsMSCorrection);
        this.mMediaPlayer.setIntOption(574, this.mEnableVC1BlockList);
        this.mMediaPlayer.setIntOption(575, this.mEnableHChipAdaptiveWorkAround);
        this.mMediaPlayer.setIntOption(576, this.mEnableMChipSkipAdaptiveWorkAround);
        int enableCPPh265CodecOpt = EngineGlobalConfig.getInstance().getEnableCPPh265CodecOpt();
        if (enableCPPh265CodecOpt > 0) {
            this.mMediaPlayer.setIntOption(580, enableCPPh265CodecOpt);
        } else {
            this.mMediaPlayer.setIntOption(580, this.mEnableCPPh265CodecOpt);
        }
        this.mMediaPlayer.setIntOption(582, this.mReportFirstFrameFrameBufferOnly);
        this.mMediaPlayer.setIntOption(587, this.mEnbalePreDemux);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FAST_STOP, this.mEnableFastStop);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CODEC_RECYCLE, this.mEnableCodecRecycle);
        this.mMediaPlayer.setIntOption(480, this.mTlsLog);
        this.mMediaPlayer.setIntOption(672, this.mStopCloseIO);
        this.mMediaPlayer.setIntOption(591, this.mEnableCPPh266CodecOpt);
        this.mMediaPlayer.setIntOption(673, this.mEnableAudioMemIntergration);
        this.mMediaPlayer.setIntOption(674, this.mEnableBufferingLowerCapacity);
        this.mMediaPlayer.setIntOption(675, this.mEnableDowngradeAsyncCodec);
        this.mMediaPlayer.setIntOption(676, this.mEnableMediaCodecSyncClose);
        this.mMediaPlayer.setIntOption(677, this.mEnableSeekBuffering);
        this.mMediaPlayer.setIntOption(592, this.mh266NalsizeCheck);
        this.mMediaPlayer.setIntOption(593, this.mHardwareCodecerFlushClose);
        this.mMediaPlayer.setIntOption(594, this.mOptAudioRenderTimeReport);
        this.mMediaPlayer.setIntOption(595, this.mBT601CloseCodecAsync);
        this.mMediaPlayer.setIntOption(4001, this.mForbidFallbackNativeRender);
        this.mMediaPlayer.setIntOption(4002, this.mDecoderRenderContinueRetry);
        this.mMediaPlayer.setIntOption(4003, this.mDecoderRenderClearSurface);
        this.mMediaPlayer.setIntOption(4005, this.mEnableDecoderRenderVC2RenderLatency);
        this.mMediaPlayer.setIntOption(1071, this.mEnableOptimizeMp4Abr);
        this.mMediaPlayer.setIntOption(1072, this.mEnableMediaCodecFairMutex);
        this.mMediaPlayer.setIntOption(1074, this.mEnableRangeOptimize);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_THREADNAME_TWO_CHAR_PAD, this.mThreadName2CharSuffix);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_PRERENDER, this.mEnableOptimizePrerender);
        this.mMediaPlayer.setIntOption(581, this.mVC2DecodecLowLatency);
        this.mMediaPlayer.setIntOption(4008, this.mVC2WppMode);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC_DOWNLOAD, this.mEnableAsyncDownload);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PRELOAD_GEAR, this.mEnablePreloadGear);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC_PROBE, this.mEnableAsyncProbe);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_ASYNC_DOWNLOAD, this.mEnableOptimizeAsyncDownload);
        this.mMediaPlayer.setIntOption(598, this.mAudioPtsMSCorrectionExtension);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CACHE_INFO, this.mEnableCacheInfo);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_RADIO_MODE, this.mEnableOptimizeRadioMode);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_IO, this.mEnableOptimizeIO);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_DASH_SEEK, this.mEnableOptimizeDashSeek);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ANRENDER_REFRESH_SURFACE, this.mAnRenderRefreshSurface);
        this.mMediaPlayer.setIntOption(4009, this.mLowerAudioMemCapacity);
        this.mMediaPlayer.setIntOption(4010, this.mVC2ThreadNum);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_USE_TARGET_WINDOW, this.mSetPlayerSurfaceWithLock);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_NOTIFY_RENDER_EXCEPTION, this.mEnableNotifyRenderException);
        this.mMediaPlayer.setIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BIND_CORE, this.mOptionHolder.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BIND_CORE, 0));
        this.mMediaPlayer.setIntOption(10001, this.mBindCore);
        this.mMediaPlayer.setIntOption(339, this.mCheckSilenceInterval);
        if (this.mHardwareDecodeEnablePlayer2 <= 0) {
            this.mMediaPlayer.setIntOption(4007, this.mDecoderRenderVC2PreCreateRender);
        }
        int i8 = this.mQueryWinEnable;
        if (i8 != -1) {
            this.mMediaPlayer.setIntOption(982, i8);
        }
        int i9 = this.mPreferNearestMaxPosOffset;
        if (i9 != -1) {
            this.mMediaPlayer.setIntOption(985, i9);
        }
        int i10 = this.mMediaCodecAsyncModeEnable;
        if (i10 != -1) {
            this.mMediaPlayer.setIntOption(1000, i10);
        }
        int i11 = this.mHlsSubDemuxerProbeType;
        if (i11 != -1) {
            this.mMediaPlayer.setIntOption(1070, i11);
        }
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            int videoRefInt = this.mAudioInfoId;
            if (videoRefInt == -1) {
                videoRefInt = iVideoModel.getVideoRefInt(230);
            }
            mediaPlayer.setIntOption(662, videoRefInt);
        } else {
            this.mMediaPlayer.setIntOption(662, this.mAudioInfoId);
        }
        _setLoggerOptions();
        int i12 = this.mSettingCodecName;
        if (i12 != -1) {
            this.mMediaPlayer.setIntOption(1003, i12);
            for (int i13 = 0; i13 < this.mPrivCodecName.size(); i13++) {
                this.mMediaPlayer.setStringOption(1002, this.mPrivCodecName.get(i13));
            }
        }
        int i14 = this.mAVsyncRefined;
        if (i14 != -1) {
            this.mMediaPlayer.setIntOption(1005, i14);
        }
        int i15 = this.mOnlyPlayAudioForBothStream;
        if (i15 != -1) {
            this.mMediaPlayer.setIntOption(1020, i15);
        }
        int i16 = this.mCodecAndSurfaceReuse;
        if (i16 != -1) {
            this.mMediaPlayer.setIntOption(1007, i16);
        }
        int i17 = this.mMCMaxWidth;
        if (i17 != -1) {
            this.mMediaPlayer.setIntOption(1008, i17);
        }
        int i18 = this.mMCMaxHeight;
        if (i18 != -1) {
            this.mMediaPlayer.setIntOption(1009, i18);
        }
        int i19 = this.mIgnoreSurfaceCreated;
        if (i19 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_IGNORE_SURFACE_CREATED, i19);
        }
        int i20 = this.mForbidBufferingNotFinished;
        if (i20 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FORBID_BUFFERING_VDEC_NOT_FINISHED, i20);
        }
        if (this.mIsPrepareDecodeOnly) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_DECODE_ONLY, 1);
        }
        int i21 = this.mAsyncManageResource;
        if (i21 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ASYNC_MANAGE_RESOURCE, i21);
        }
        int i22 = this.mAudioUseDirectBuffer;
        if (i22 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_USE_DIRECT_BUFFER, i22);
        }
        int i23 = this.mCloseCodecPool;
        if (i23 != -1) {
            this.mMediaPlayer.setIntOption(1040, i23);
        }
        int i24 = this.mDummySurfaceForbid;
        if (i24 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DUMMYSURFACE_FORBID, i24);
        }
        int i25 = this.mCalibrationAudioPts;
        if (i25 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CALIBRATION_AUDIO_PTS, i25);
        }
        int i26 = this.mAudioPtsCalibrationType;
        if (i26 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CALIBRATION_AUDIO_TYPE, i26);
        }
        int i27 = this.mSetSurfaceRetryCount;
        if (i27 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_SURFACE_RETRY_COUNT, i27);
        }
        int i28 = this.mSetSurfaceRetryInterval;
        if (i28 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_SURFACE_RETRY_INTERVAL, i28);
        }
        int i29 = this.mChangeRecBufferSpeed;
        if (i29 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CHANGE_REC_BUFFER_SPEED, i29);
        }
        int i30 = this.mEnableVideoSecondFrame;
        if (i30 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SECOND_FRAME, i30);
        }
        int i31 = this.mGiveBackCodecEarly;
        if (i31 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_GIVEBACK_CODEC_EARLY, i31);
        }
        int i32 = this.mWaitingCodecMs;
        if (i32 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_WAITING_CODEC, i32);
        }
        int i33 = this.mAsyncSetWindow;
        if (i33 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ASYNC_SET_WINDOW, i33);
        }
        int i34 = this.mAutoDisconnectedCpu;
        if (i34 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUTO_DISCONNECTED_CPU, i34);
        }
        int i35 = this.mEnableReportFirstAVSyncFrame;
        if (i35 == 1) {
            this.mMediaPlayer.setIntOption(475, i35);
        }
        int i36 = this.mQueryAdaptivePlayback;
        if (i36 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUERY_ADAPTIVE_PLAYBACK, i36);
        }
        int i37 = this.mFlushWhenSetSurface;
        if (i37 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FLUSH_WHEN_SETSURFACE, i37);
        }
        int i38 = this.mEnableMediaCodecDeathCheck;
        if (i38 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_MEDIA_CODEC_DEATH_CHECK, i38);
        }
        int i39 = this.mMediaCodecDeathCheckInterval;
        if (i39 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_DEATH_CHECK_INTERVAL_MS, i39);
        }
        int i40 = this.mMediaCodecDeathTimeout;
        if (i40 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_DEATH_TIMEOUT_MS, i40);
        }
        int i41 = this.mCodecPoolSupportDynamicExtend;
        if (i41 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODECPOOL_SUPPORT_DYNAMIC_EXTEND, i41);
        }
        int i42 = this.mDynamicExtendCodecNums;
        if (i42 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_EXTEND_CODEC_NUMS, i42);
        }
        int i43 = this.mEnableOptimizeHWDec2SWDec;
        if (i43 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_HWDEC2SWDEC, i43);
        }
        int i44 = this.mCreateAudioTrackEarly;
        if (i44 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CREATE_AUDIOTRACK_EARLY, i44);
        }
        int i45 = this.mEnableMediaCodecPipeline;
        if (i45 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_MEDIACODEC_PIPELINE_CTL, i45);
        }
        int i46 = this.mFrameNumsInMediaCodec;
        if (i46 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FRAME_NUMS_IN_MEDIACODEC, i46);
        }
        int i47 = this.mEnableMCRenderHandleSAR;
        if (i47 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MC_RENDER_HANDLE_SAR, i47);
        }
        int i48 = this.mRecBufferThresh;
        if (i48 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_REC_BUFFER_THRESH, i48);
        }
        int i49 = this.mRecBufferType;
        if (i49 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_REC_BUFFER_TYPE, i49);
        }
        int i50 = this.mUserExitTimeMs;
        if (i50 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_USER_EXIT_TIME, i50);
        }
        int i51 = this.mAudioGraphRefactor;
        if (i51 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_GRAPH_REFACTOR, i51);
        }
        int i52 = this.mAudioDecoderGraphMerged;
        if (i52 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_AND_GRAPH_MERGE, i52);
        }
        int i53 = this.mCodecPoolVersion;
        if (i53 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODECPOOL_VERSION, i53);
        }
        int i54 = this.mDiscardCodecStrategy1;
        if (i54 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DISCARD_CODEC_STRATEGY1, i54);
        }
        int i55 = this.mDiscardCodecStrategy2;
        if (i55 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DISCARD_CODEC_STRATEGY2, i55);
        }
        int i56 = this.mCodecHistoryLength;
        if (i56 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODEC_HISTORY_LENGTH, i56);
        }
        int i57 = this.mCodecMaxUsedCount;
        if (i57 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODEC_MAX_USED_COUNT, i57);
        }
        int i58 = this.mEnableFallbackInMaxInstanceErr;
        if (i58 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FALLBACK_IN_MAX_INSTANCE_ERR, i58);
        }
        int i59 = this.mEnableStartPlaySync;
        if (i59 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_START_PLAY_SYNC, i59);
        }
        int i60 = this.mOverlayMode;
        if ((i60 == 2 || i60 == 4) && this.mTextureSurface != null) {
            this.mNoAVSync = 1;
            this.mEnableVideoFrameMetaCallback = 1;
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 1);
            if (this.mOverlayMode == 4) {
                this.mIsMute = true;
            }
        }
        this.mMediaPlayer.setIntOption(333, this.mEnableVideoFrameMetaCallback);
        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
        if (mediaPlayer2 instanceof MediaPlayerWrapper) {
            ((MediaPlayerWrapper) mediaPlayer2).setFrameMetadataListener(new MyFrameMetadataListener());
        }
        this.mOptionHolder.apply(this.mMediaPlayer);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setMirrorHorizontal(boolean z) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(29, z ? 1 : 0);
        } else {
            doSetMirrorHorizontal(z);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setMirrorVertical(boolean z) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(30, z ? 1 : 0);
        } else {
            doSetMirrorVertical(z);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setNetworkClient(TTVNetClient tTVNetClient) {
        this.mNetClient = tTVNetClient;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setObjectOption(int i, Object obj) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(109, i, 0, obj);
        } else {
            _doSetObjectOption(i, obj);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayAPIVersion(int i, String str) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setPlayAPIVersion:" + i);
        }
        this.mPlayAPIVersion = i;
        this.mAuthorization = str;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setPlayAPIVersion(i, str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayAuthToken(String str) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(31, 0, 0, str);
        } else {
            doSetPlayAuthToken(str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayInfo(int i, long j) {
        int i2;
        if (getConfigInt(160, this.mDataLoaderEnable) > 0) {
            if (TextUtils.isEmpty(this.mTraceId)) {
                TTVideoEngineLog.t(logcatTag(), "trace id null, not allow setplayinfo");
                return;
            }
            switch (i) {
                case 0:
                    i2 = 22;
                    break;
                case 1:
                    i2 = 23;
                    break;
                case 2:
                    i2 = 24;
                    break;
                case 3:
                    i2 = 25;
                    break;
                case 4:
                    i2 = 26;
                    break;
                case 5:
                    MediaPlayer mediaPlayer = this.mMediaPlayer;
                    if (mediaPlayer != null) {
                        if (j == -1) {
                            j = mediaPlayer.getLongOption(73, -1L);
                            long longOption = mediaPlayer.getLongOption(72, -1L);
                            if (j >= 0 && longOption >= 0) {
                                j = Math.min(j, longOption);
                            } else if (longOption >= 0) {
                                j = longOption;
                            }
                        }
                        i2 = 27;
                        break;
                    } else {
                        TTVideoEngineLog.t("MDL-SETPLAYINFO", "mediaplayer is null not allow set PLAY_INFO_CURRENT_BUFFER");
                        return;
                    }
                    break;
                case 6:
                    i2 = 28;
                    break;
                default:
                    i2 = -1;
                    break;
            }
            int i3 = i2;
            long j2 = j;
            if (this.mEnableSetPlayInfoToP2P == 0 || getConfigInt(302, this.mForbidP2P) == 1) {
                DataLoaderHelper.getDataLoader().setPlayInfoOnlyForPreload(i3, this.mTraceId, this.mVideoID, j2);
            } else {
                DataLoaderHelper.getDataLoader().setPlayInfo(i3, this.mTraceId, this.mVideoID, j2);
            }
            if (TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 8L) || !TTVideoEngineLog.isPredicateLoglevelTurnOn(3)) {
                return;
            }
            TTVideoEngineLog.t("MDL-SETPLAYINFO", "set play info into mdl key:" + i3 + "value:" + j2 + "traceid:" + this.mTraceId);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayItem(TTVideoEnginePlayItem tTVideoEnginePlayItem) {
        if (tTVideoEnginePlayItem == null) {
            return;
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(17, 0, 0, tTVideoEnginePlayItem);
        } else {
            _doSetPlayItem(tTVideoEnginePlayItem);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setPlaybackParams(PlaybackParams playbackParams) {
        if (playbackParams != null && TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "setPlaybackParams:" + playbackParams + ", speed:" + playbackParams.getSpeed() + ", pitch:" + playbackParams.getPitch());
        }
        this.mPlaybackParams = playbackParams;
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(53, 0, 0, playbackParams);
        } else {
            _doSetPlaybackParams(playbackParams);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayerEventListener(PlayerEventSimpleListener playerEventSimpleListener) {
        this.mPlayerEventListener = playerEventSimpleListener;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayerHLSChooseStreamCallback(TTVideoEnginePlayHLSChooseStreamCallback tTVideoEnginePlayHLSChooseStreamCallback) {
        if (this.mAsyncSetHLSChooseStream == 1 && this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(109, 443, 0, tTVideoEnginePlayHLSChooseStreamCallback);
            return;
        }
        this.mHLSChooseStreamCb = tTVideoEnginePlayHLSChooseStreamCallback;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setTraitObject(7, new MyHLSChooseStreamInterface(this));
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayerSurface(Surface surface, int i, int i2) {
        if (!this.mLooperThread.checkEngineLooperThread(false)) {
            _doSetPlayerSurface(surface, i);
        } else if (i2 == 1) {
            this.mLooperThread.sendEngineMessage(56, getConfigInt(950, (int) this.mSendEngineMsgTimeout), i, 0, surface);
        } else {
            this.mLooperThread.postEngineMessage(56, i, 0, surface);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPreloaderItem(TTAVPreloaderItem tTAVPreloaderItem) {
        if (tTAVPreloaderItem == null) {
            this.mIsPreloaderItem = false;
            return;
        }
        if (TextUtils.isEmpty(tTAVPreloaderItem.mUrl)) {
            setVideoID(tTAVPreloaderItem.mVideoID);
        } else if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(15, 0, 0, tTAVPreloaderItem);
        } else {
            _doSetPreloaderItem(tTAVPreloaderItem);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setQcomVpp(boolean z, int i) {
        this.mUseQcomVpp = z ? 1 : 0;
        this.mQcomVppLevel = i;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setRadioMode(boolean z) {
        setIntOption(480, z ? 1 : 0);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setReportLogEnable(boolean z) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "setReportLogEnable " + z);
        }
        this.mLogger.setUploadLogEnabled(z);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setResolutionMap(HashMap<String, Resolution> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.mResolutionMap = map;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setRotation(int i) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(28, i);
        } else {
            doSetRotation(i);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setSARChangeListener(SARChangeListener sARChangeListener) {
        this.mListenerCompact.setSARChangeListener(sARChangeListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSRInitConfig(int i, String str, String str2, String str3, int i2, int i3, int i4) {
        this.mOldTextureAlgType = this.mTextureAlgType;
        this.mTextureAlgType = i;
        this.mTextureSRBinPath = str;
        this.mTextureSROclModuleName = str2;
        this.mTextureSRDspModuleName = str3;
        this.mSrBackend = i2;
        this.mSrScaleType = i3;
        this.mSrPoolSize = i4;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setSrAlgorithm(i);
            this.mLogger.setSrScaleType(i3);
            this.mLogger.setEnableBmfSr(EngineGlobalConfig.getInstance().getEnableBmf());
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "[SRLog]sr init config = " + this.mTextureAlgType + "," + this.mTextureSRBinPath + "," + this.mTextureSROclModuleName + ", " + this.mTextureSRDspModuleName);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSpeedShiftConfig(SpeedShiftConfig speedShiftConfig) {
        this.mSpeedShiftConfig = speedShiftConfig;
        this.mBestResolutionType = 3;
        this.mEngineConfig.setIntOption(419, 3);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSrMaxTextureSize(int i, int i2) {
        this.mMaxTextureWidth = i;
        this.mMaxTextureHeight = i2;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "[SRLog]setSrMaxTextureSize:" + this.mMaxTextureWidth + "," + this.mMaxTextureHeight);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setSrMaxTexureSize(int i, int i2) {
        setSrMaxTextureSize(i, i2);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setStartTime(int i) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setStartTime:" + i);
        }
        this.mStartTime = i;
        this.mLogger.setStartTime(i);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setStrategySource(StrategySource strategySource) {
        if (strategySource == null) {
            return;
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(26, 0, 0, strategySource);
        } else {
            doSetStrategySource(strategySource);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setStreamInfoListener(StreamInfoListener streamInfoListener) {
        this.mListenerCompact.setStreamInfoListener(streamInfoListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setStringOption(int i, String str) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(108, i, 0, str);
        } else {
            _doSetStringOption(i, str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSubAuthToken(String str) {
        String strBase64Decode = TTHelper.base64Decode(str);
        if (!TextUtils.isEmpty(strBase64Decode)) {
            try {
                String strOptString = new JSONObject(strBase64Decode).optString("GetSubtitleAuthToken");
                this.mSubAuthToken = strOptString;
                if (TextUtils.isEmpty(strOptString)) {
                    this.mSubAuthToken = strBase64Decode;
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "setSubAuthToken " + str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSubDesInfoModel(final SubDesInfoModelProvider subDesInfoModelProvider) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "subtitle: set subtitle description info: " + subDesInfoModelProvider.toString());
        }
        this.mLooperThread.runOnLooperThread(new Runnable() { // from class: com.ss.ttvideoengine.O0Oo0ũO0Oo0ಒũ
            @Override // java.lang.Runnable
            public final void run() {
                this.f14939oOOoooOOoo.mSubDesInfoModel = subDesInfoModelProvider;
            }
        });
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSubInfoCallBack(SubInfoSimpleCallBack subInfoSimpleCallBack) {
        this.mSubInfoCallBack = subInfoSimpleCallBack;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            String strLogcatTag = logcatTag();
            StringBuilder sb = new StringBuilder();
            sb.append("subtitle: set callback, null: %d");
            sb.append(subInfoSimpleCallBack != null ? 0 : 1);
            TTVideoEngineLog.d(strLogcatTag, sb.toString());
        }
        if (this.mSubInfoInterface == null) {
            this.mSubInfoInterface = new SubInfo() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.6
                public AnonymousClass6() {
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubInfoCallback(int i, int i2, String str) throws JSONException {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    SubInfoSimpleCallBack subInfoSimpleCallBack2 = tTVideoEngineImpl.mSubInfoCallBack;
                    if (subInfoSimpleCallBack2 == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null");
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("info", str);
                        jSONObject.put("pts", i2);
                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                            TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "subtitle: callback: " + str);
                        }
                        subInfoSimpleCallBack2.onSubInfoCallback(i, jSONObject.toString());
                    } catch (JSONException unused) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "put content field failed");
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubInfoCallback2(int i, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    SubInfoSimpleCallBack subInfoSimpleCallBack2 = tTVideoEngineImpl.mSubInfoCallBack;
                    if (subInfoSimpleCallBack2 == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null or mEnableSub == 0");
                        return;
                    }
                    subInfoSimpleCallBack2.onSubInfoCallback(i, str);
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                        TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "subtitle: callback2: " + str);
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubLoadFinished(int i) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    SubInfoSimpleCallBack subInfoSimpleCallBack2 = tTVideoEngineImpl.mSubInfoCallBack;
                    if (subInfoSimpleCallBack2 == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null or mEnableSub == 0");
                    } else {
                        TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "subtitle call back: finished old did call back");
                        subInfoSimpleCallBack2.onSubLoadFinished(i >= 0 ? 1 : 0);
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubLoadFinished2(int i, String str) throws JSONException {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    SubInfoSimpleCallBack subInfoSimpleCallBack2 = tTVideoEngineImpl.mSubInfoCallBack;
                    if (subInfoSimpleCallBack2 == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null or mEnableSub == 0");
                        return;
                    }
                    TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "subtitle: call back: finished did call back");
                    int i2 = i >= 0 ? 1 : 0;
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (i2 == 1) {
                            i = 0;
                        }
                        jSONObject.put("code", i);
                        str = jSONObject.toString();
                        if (TTVideoEngineImpl.this.mLogger != null) {
                            TTVideoEngineImpl.this.mLogger.addSubLoadInfo(new SubLoadInfo(jSONObject));
                        }
                    } catch (JSONException unused) {
                    }
                    subInfoSimpleCallBack2.onSubLoadFinished2(i2, str);
                    subInfoSimpleCallBack2.onSubLoadFinished(i2);
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubSwitchCompleted(int i, int i2) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    SubInfoSimpleCallBack subInfoSimpleCallBack2 = tTVideoEngineImpl.mSubInfoCallBack;
                    if (subInfoSimpleCallBack2 == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null");
                    } else {
                        subInfoSimpleCallBack2.onSubSwitchCompleted(i, i2);
                    }
                }
            };
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSubInfoListener(SubInfoListener subInfoListener) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            String strLogcatTag = logcatTag();
            StringBuilder sb = new StringBuilder();
            sb.append("subtitle: set info listener, null: %d");
            sb.append(subInfoListener != null ? 0 : 1);
            TTVideoEngineLog.d(strLogcatTag, sb.toString());
        }
        this.mSubInfoListener = subInfoListener;
        if (this.mSubInfoInterface == null) {
            this.mSubInfoInterface = new SubInfo() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.5
                public AnonymousClass5() {
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubInfoCallback(int i, int i2, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl.mSubInfoListener == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoListener is null");
                        return;
                    }
                    TTVideoEngineImpl.this.mSubInfoListener.onSubInfoCallback(i, i2, str);
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                        TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "subtitle: listener: " + str);
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubInfoCallback2(int i, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl.mSubInfoListener == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoListener is null");
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("info");
                        TTVideoEngineImpl.this.mSubInfoListener.onSubInfoCallback(i, jSONObject.optInt("pts"), strOptString);
                    } catch (JSONException unused) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "construct json failed");
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubLoadFinished(int i) {
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubLoadFinished2(int i, String str) {
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubSwitchCompleted(int i, int i2) {
                }
            };
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setSurface(Surface surface) {
        TTVideoEngineLog.i(logcatTag(), "setsurface = " + surface + ", pre-surface:" + this.mSurface + ",this:" + this);
        if (surface == null) {
            this.mLastSetSurfaceNullTime = System.currentTimeMillis();
        }
        if (this.mDrmType == 3 || !this.mLooperThread.checkEngineLooperThread(false)) {
            _doSetSurface(surface);
        } else {
            this.mLooperThread.postEngineMessage(54, 0, 0, surface);
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        setSurfaceHolder(surfaceHolder, false);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSurfaceHolderSync(SurfaceHolder surfaceHolder) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setSurfaceHolderSync = " + surfaceHolder + ", this:" + this);
        }
        if (surfaceHolder == null) {
            this.mLastSetSurfaceNullTime = System.currentTimeMillis();
        }
        if (!this.mLooperThread.checkEngineLooperThread(false)) {
            _doSetSurfaceHolder(surfaceHolder, false);
        } else {
            if (this.mLooperThread.sendEngineMessage(55, getConfigInt(950, (int) this.mSendEngineMsgTimeout), 0, 0, surfaceHolder) || surfaceHolder == null) {
                return;
            }
            this.mSetValidSurfaceTimeout = 1;
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSurfaceSync(Surface surface) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setSurfaceSync = " + surface + ",this:" + this);
        }
        _setSurfaceSync(surface, getConfigInt(950, (int) this.mSendEngineMsgTimeout), false);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setTTHlsDrmToken(String str) {
        this.mTTHlsDrmToken = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setTestSpeedEnable(int i, TestNetSpeedListener testNetSpeedListener) {
        if (FeatureManager.hasPermission(FeatureManager.NET_SPEED)) {
            this.mTestNetSpeed = i;
            this.mTestNetSpeedListener = testNetSpeedListener;
            if (this.mLooperThread.checkEngineLooperThread(false)) {
                this.mLooperThread.postEngineMessage(52, i);
            } else {
                _doSetTestSpeedEnable(i);
            }
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setTokenUrlTemplate(String str) {
        this.mTokenUrlTemplate = str;
        IntertrustDrmHelper intertrustDrmHelper = this.mIntertrustDrmHelper;
        if (intertrustDrmHelper != null) {
            intertrustDrmHelper.setTokenUrlTemplate(str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setTraitObject(int i, TraitObject traitObject) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(111, i, 0, traitObject);
        } else {
            _doSetTraitObject(i, traitObject);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setUnSupportSampleRates(int[] iArr) {
        if (isInHousePlayer()) {
            if (this.mLooperThread.checkEngineLooperThread(false)) {
                this.mLooperThread.postEngineMessage(51, 0, 0, iArr);
            } else {
                _setUnSupportSampleRates(iArr);
            }
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setUseEngineDisplayMode(final boolean z) {
        TTVideoEngineLog.d(TAG, "setUseEngineDisplayMode " + z);
        this.mLooperThread.runOnLooperThread(new Runnable() { // from class: com.ss.ttvideoengine.O0OOoŨO0OOoચŨ
            @Override // java.lang.Runnable
            public final void run() {
                this.f14937oOOoooOOoo.doSetUseEngineDisplayMode(z);
            }
        });
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setVideoBufferDetailListener(VideoBufferDetailListener videoBufferDetailListener) {
        this.mListenerCompact.setVideoBufferDetailListener(videoBufferDetailListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setVideoBufferListener(VideoBufferListener videoBufferListener) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "setVideoBufferListener " + videoBufferListener);
        }
        this.mListenerCompact.setVideoBufferListener(videoBufferListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "setVideoEngineSimpleCallback " + videoEngineCallback);
        }
        this.mListenerCompact.setVideoEngineCallback(videoEngineCallback);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setVideoEngineGetInfoListener(VideoEngineGetInfoListener videoEngineGetInfoListener) {
        this.mVideoEngineGetInfoListener = videoEngineGetInfoListener;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setVideoEngineInfoListener(VideoEngineInfoListener videoEngineInfoListener) {
        this.mListenerCompact.setVideoEngineInfoListener(videoEngineInfoListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setVideoEngineSimpleCallback(VideoEngineSimpleCallback videoEngineSimpleCallback) {
        setVideoEngineCallback(videoEngineSimpleCallback);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setVideoID(String str) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(14, 0, 0, str);
        } else {
            _doSetVideoID(str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setVideoInfoListener(VideoInfoListener videoInfoListener) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "setVideoInfoListener " + videoInfoListener);
        }
        this.mListenerCompact.setVideoInfoListener(videoInfoListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setVideoModel(VideoModel videoModel) {
        setVideoModel((IVideoModel) videoModel);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setVideoURLRouteListener(VideoURLRouteListener videoURLRouteListener) {
        this.mListenerCompact.setVideoURLRouteListener(videoURLRouteListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setVolume(float f, float f2) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setVolume left:" + f + " right:" + f2);
        }
        this.mLeftVolume = f;
        this.mRightVolume = f2;
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(9, 0, 0, Float.valueOf(f), Float.valueOf(f2));
        } else {
            setPlayerVolume(f, f2);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void snapshot(SnapshotListener snapshotListener) {
        if (snapshotListener == null) {
            TTVideoEngineLog.d(logcatTag(), "snapshotListener is null");
            return;
        }
        if (this.mTextureSurface == null) {
            TTVideoEngineLog.d(logcatTag(), "TextureSurface is null");
            snapshotListener.onSnapShot(null, 0, 0);
        } else {
            Bundle bundle = new Bundle();
            bundle.putBoolean(TextureRenderKeys.KEY_IS_ORIGIN_VIDEO, true);
            this.mTextureSurface.saveFrame(bundle, new C5636O0OooO0Ooo(snapshotListener));
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void start() throws NumberFormatException {
        TTVideoEngineLog.i(logcatTag(), "start");
        Iterator<VideoEngineStateListener> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().onEnginePlay(this.mEngineWrapper);
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(23);
        } else {
            _doStart();
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void stop() {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "stop:" + this);
        }
        Iterator<VideoEngineStateListener> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().onEngineStop(this.mEngineWrapper);
        }
        this.mShouldPlay = false;
        this.mIsFetchingInfo = false;
        this.mTextureFirstFrame = false;
        this.mTexNotifyFirstFrame = false;
        this.mShouldStop = true;
        this.mRenderHDR2SDR = 0;
        this.mEngineConfig.remove(652);
        this.mSyncUpdateSurface = 0;
        this.mLoopStartTime = 0;
        this.mEngineConfig.remove(24);
        this.mLoopEndTime = 0;
        this.mEngineConfig.remove(25);
        this.mIsPrepareDecodeOnly = false;
        this.mEngineConfig.remove(984);
        this.mOSPlayerIgnoreHeaders = false;
        this.mEngineConfig.remove(4022);
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(3);
        } else {
            _doStop();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String[] supportedQualityInfos() {
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            return iVideoModel.getSupportQualityInfos();
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public Resolution[] supportedResolutionTypes() {
        TTAVPreloaderItem tTAVPreloaderItem;
        if (this.mIsPreloaderItem && (tTAVPreloaderItem = this.mPreloaderItem) != null) {
            return tTAVPreloaderItem.supportResolutions();
        }
        IVideoModel iVideoModel = this.mVideoModel;
        return iVideoModel != null ? iVideoModel.getSupportResolutions() : new Resolution[0];
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public List<com.ss.ttvideoengine.model.SubInfo> supportedSubInfoList() {
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            return iVideoModel.getSubInfoList();
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public int[] supportedSubtitleLangs() {
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            return iVideoModel.getSupportSubtitleLangs();
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean supporth265Playback() {
        if (!this.mLooperThread.checkEngineLooperThread(true)) {
            return _doSupporth265Playback();
        }
        this.mLooperThread.sendEngineMessage(156, -1L);
        this.mLooperThread.mEngineMsgRetValue.setDataPosition(0);
        return this.mLooperThread.mEngineMsgRetValue.readInt() == 1;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean supporth266Playback() {
        if (!this.mLooperThread.checkEngineLooperThread(true)) {
            return _doSupporth266Playback();
        }
        this.mLooperThread.sendEngineMessage(157, -1L);
        this.mLooperThread.mEngineMsgRetValue.setDataPosition(0);
        return this.mLooperThread.mEngineMsgRetValue.readInt() == 1;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void switchAdditionSubModel(SubModelProvider subModelProvider) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "subtitle: set addition sub model: " + subModelProvider.toString());
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_TO_ADDITION_SUBTITLE, 1);
            this.mMediaPlayer.setStringOption(1600, subModelProvider.toString());
            this.mLogger.addSubtitleSwitchTime();
            this.mLogger.addSubtitleIdsCount(1);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void updateLoadState(int i, int i2) {
        MediaPlayer mediaPlayer;
        IVideoEventLogger iVideoEventLogger;
        IVideoEventLogger iVideoEventLogger2;
        int movieStalledType;
        if (this.mLoadState != i) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "load state changed, prev:" + this.mLoadState + ", current:" + i);
            }
            if (i == 2) {
                if (this.mHasFirstFrameShown && !this.mSeeking && this.mLoadState != 3) {
                    int i_getPlayerTime = _getPlayerTime();
                    this.mBufferingType = i2;
                    IVideoEventLogger iVideoEventLogger3 = this.mLogger;
                    if (iVideoEventLogger3 != null) {
                        iVideoEventLogger3.movieStalled(i2, i_getPlayerTime);
                        movieStalledType = this.mLogger.getMovieStalledType();
                    } else {
                        movieStalledType = -1;
                    }
                    if (i2 == 0) {
                        setPlayInfo(3, movieStalledType);
                    }
                    this.mBufferingStartT = SystemClock.elapsedRealtime();
                }
                if (this.mHasFirstFrameShown && this.mSeeking && (iVideoEventLogger2 = this.mLogger) != null) {
                    iVideoEventLogger2.setIntOption(155, i2 + 1);
                    this.mLogger.setLoggerTimes(170);
                }
            }
            if (i == 1 && this.mHasFirstFrameShown && this.mSeeking && (iVideoEventLogger = this.mLogger) != null) {
                iVideoEventLogger.setLoggerTimes(171);
            }
            this.mLoadState = i;
            notifyLoadStateChanged(i);
            if (i != 2 || (mediaPlayer = this.mMediaPlayer) == null) {
                return;
            }
            long longOption = mediaPlayer.getLongOption(665, 0L);
            if (longOption > 0) {
                HashMap map = new HashMap();
                map.put("diff", Long.valueOf(longOption));
                this.mLogger.onAVBadInterlaced(longOption);
                if (this.mLooperThread.checkSendMainLooper()) {
                    this.mLooperThread.postMainLooperMessage(420, 0, 0, map);
                } else {
                    this.mListenerCompact.onAVBadInterlaced(map);
                }
            }
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void updatePlaybackState(int i) {
        if (this.mPlaybackState != i) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(logcatTag(), "playback state changed, prev:" + this.mPlaybackState + ", current:" + i);
            }
            this.mPlaybackState = i;
            notifyPlaybackStateChanged(i);
            TTVideoEngineMonitor tTVideoEngineMonitor = this.mEngineStateMonitor;
            if (tTVideoEngineMonitor != null) {
                if (i == 1) {
                    tTVideoEngineMonitor.engineStateChange(hashCode(), true);
                } else {
                    tTVideoEngineMonitor.engineStateChange(hashCode(), false);
                }
            }
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void updateSRStrategyConfig(SRStrategyConfig sRStrategyConfig) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "[SRLog]updateSRStrategyConfig mSRStrategy=" + this.mSRStrategy + " config=" + sRStrategyConfig);
        }
        this.mSRStrategy.updateConfig(sRStrategyConfig);
    }

    public class URLInfo {
        public String hostURL;
        public String ipURL;
        public boolean isIp;

        private URLInfo() {
            this.isIp = false;
        }

        public String getCurrentURL() {
            return this.isIp ? this.ipURL : this.hostURL;
        }

        public void reset() {
            this.hostURL = null;
            this.ipURL = null;
            this.isIp = false;
        }

        public void setHostURL(String str) {
            this.hostURL = str;
            this.isIp = false;
        }

        public void setIpURL(String str) {
            this.ipURL = str;
            this.isIp = true;
        }

        public /* synthetic */ URLInfo(TTVideoEngineImpl tTVideoEngineImpl, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String _generatePlayUrl(java.lang.String r17, java.util.Map<java.lang.String, java.lang.String> r18, java.util.List<com.ss.ttvideoengine.model.VideoInfo> r19) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._generatePlayUrl(java.lang.String, java.util.Map, java.util.List):java.lang.String");
    }

    private void _parseIPAddress(IVideoModel iVideoModel, Error error) throws NumberFormatException {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(301, 0, 0, iVideoModel, error);
        } else {
            _doParseIPAddress(iVideoModel, error);
        }
    }

    private boolean isSupportBash(IVideoModel iVideoModel) {
        if (iVideoModel == null) {
            return false;
        }
        if ((iVideoModel.hasFormat(IVideoModel.Format.DASH) && isSupportBash(1)) || (iVideoModel.hasFormat(IVideoModel.Format.MP4) && isSupportBash(2))) {
            return iVideoModel.isSupportBash();
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDataSource(FileDescriptor fileDescriptor, long j, long j2) {
        this.mPipeOffset = j;
        this.mPipeLength = j2;
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(12, 0, 0, fileDescriptor);
        } else {
            _doSetDataSource(fileDescriptor);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSurfaceHolder(SurfaceHolder surfaceHolder, boolean z) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setSurfaceHolder = " + surfaceHolder + ", this:" + this);
        }
        if (surfaceHolder == null) {
            this.mLastSetSurfaceNullTime = System.currentTimeMillis();
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(55, z ? 1 : 0, 0, surfaceHolder);
        } else {
            _doSetSurfaceHolder(surfaceHolder, z);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setVideoModel(IVideoModel iVideoModel) {
        if (iVideoModel == null) {
            return;
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(16, 0, 0, iVideoModel);
        } else {
            _doSetVideoModel(iVideoModel);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void configParams(Resolution resolution, Map<Integer, String> map) throws NumberFormatException {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "configParams res:" + resolution + ", params:" + map);
        }
        if (resolution == null) {
            return;
        }
        _configResolution(resolution, map);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void configResolution(Resolution resolution) throws NumberFormatException {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "configResolution " + resolution);
        }
        if (resolution == null) {
            return;
        }
        _configResolution(resolution, null);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoader(String str, String str2, @Nullable String str3) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setDirectUrlUseDataLoader(new String[]{str}, str2, str3);
    }

    private boolean _isDashSource(String str) {
        return FormatProvider.FormatProviderHolder.isMpd(str);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectURL(String str, String str2) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(19, 0, 0, str, str2);
        } else {
            _doSetDirectURL(str, str2);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setPlayAuthToken(String str, int i) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(logcatTag(), "setPlayAPIVersion:" + i);
        }
        this.mPlayAPIVersion = i;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setPlayAPIVersion(i, str);
        }
        String strBase64Decode = TTHelper.base64Decode(str);
        if (TextUtils.isEmpty(strBase64Decode)) {
            return;
        }
        try {
            String strOptString = new JSONObject(strBase64Decode).optString("GetPlayInfoToken");
            this.mAuthorization = strOptString;
            if (TextUtils.isEmpty(strOptString)) {
                this.mAuthorization = strBase64Decode;
            }
        } catch (JSONException e) {
            e.printStackTrace();
            this.mAuthorization = strBase64Decode;
        }
    }

    private boolean isSupportBash(String str) {
        if (!TextUtils.isEmpty(str) && isSupportBash(2)) {
            String lowerCase = str.toLowerCase();
            if (!lowerCase.startsWith(AdPayload.FILE_SCHEME) && !lowerCase.startsWith("/") && !FormatProvider.FormatProviderHolder.isM3u8(str) && !FormatProvider.FormatProviderHolder.isMpd(str)) {
                return true;
            }
        }
        return false;
    }

    public void _doSetDataSource(IMediaDataSource iMediaDataSource) {
        _ShutdownOldSource();
        this.mMediaDataSource = iMediaDataSource;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setSourceType(7, null);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoader(String[] strArr, String str) throws NumberFormatException {
        setDirectUrlUseDataLoader(strArr, str, this.mVideoID);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoaderByFilePath(String[] strArr, String str) {
        if (strArr != null && strArr.length != 0 && !TextUtils.isEmpty(strArr[0])) {
            this.mInitialUrlBeforeMdlProxy = strArr[0];
            if (TextUtils.isEmpty(str)) {
                setDirectURL(strArr[0]);
                this.mLogger.setIntOption(174, IVideoEventLogger.MdlInvalidCode.EmptyFilepath.ordinal());
                return;
            }
            if (getConfigInt(160, this.mDataLoaderEnable) == 0) {
                setDirectURL(strArr[0]);
                this.mLogger.setIntOption(174, IVideoEventLogger.MdlInvalidCode.OptionNotSet.ordinal());
                return;
            }
            _resetUsingDataLoaderField();
            String strKeyFromFilePath = TTHelper.keyFromFilePath(this.mContext, str);
            String str_mdlUrl = _mdlUrl(strKeyFromFilePath, this.mVideoID, getConfigInt(161, this.mLimitMDLCacheSize), strArr, Resolution.Undefine, this.mDecryptionKey, null, str, null, 0L, null, -1);
            if (!this.mFileHashs.contains(strKeyFromFilePath)) {
                this.mFileHashs.add(strKeyFromFilePath);
            }
            if (TextUtils.isEmpty(str_mdlUrl)) {
                setDirectURL(strArr[0]);
                return;
            } else {
                setDirectURL(str_mdlUrl);
                return;
            }
        }
        TTVideoEngineLog.e(logcatTag(), "invalid urls list, it is empty");
    }

    private boolean isSupportSeamlessSwitch(IVideoModel iVideoModel) {
        boolean z;
        boolean z2;
        if (iVideoModel == null) {
            return false;
        }
        if (this.mConfigCenterVersion > 0) {
            z = this.mEngineConfig.getIntOption(33) == 1;
        } else {
            z = this.mBashEnabled;
        }
        if (this.mConfigCenterVersion > 0) {
            z2 = this.mEngineConfig.getIntOption(671) == 1;
        } else {
            z2 = this.mHLSSeamlessSwitch;
        }
        if (iVideoModel.hasFormat(IVideoModel.Format.DASH)) {
            return true;
        }
        return iVideoModel.hasFormat(IVideoModel.Format.MP4) ? z && isSupportBash(iVideoModel) : iVideoModel.hasFormat(IVideoModel.Format.HLS) && z2 && isSupportHLSSeamlessSwitch(iVideoModel);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoader(String[] strArr, String str, @Nullable String str2) throws NumberFormatException {
        setDirectUrlUseDataLoader(strArr, str, str2, null, -1);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSurfaceSync(Surface surface, long j) {
        if (j < 0) {
            j = 0;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "setSurfaceSync = " + surface + ",timeout:" + j + "this:" + this + ",setSurfaceDirectly:" + this.mSetSurfaceDirectly);
        }
        if (this.mSetSurfaceDirectly > 0) {
            MediaPlayer mediaPlayer = this.mAsyncPlayer;
            if (mediaPlayer == null) {
                mediaPlayer = this.mMediaPlayer;
            }
            if (mediaPlayer != null && mediaPlayer.getPlayerType() == 1) {
                if (surface == null) {
                    this.mLastSetSurfaceNullTime = System.currentTimeMillis();
                }
                _doSetSurfaceTimeOut(surface, (int) j);
                return;
            }
        }
        _setSurfaceSync(surface, j, true);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDataSource(IMediaDataSource iMediaDataSource) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(13, 0, 0, iMediaDataSource);
        } else {
            _doSetDataSource(iMediaDataSource);
        }
    }

    public void setDirectUrlUseDataLoader(String[] strArr, String str, @Nullable String str2, String str3, int i) throws NumberFormatException {
        this.mFormat = str3;
        this.mCustomBitrate = i;
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(20, 0, 0, strArr, str, str2);
        } else {
            _doSetDirectUrlUseDataLoader(strArr, str, str2, 0L, null);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoader(DirectUrlItem directUrlItem) throws NumberFormatException {
        if (directUrlItem != null) {
            this.mFormat = directUrlItem.getFormat();
            this.mCustomBitrate = directUrlItem.getBitrate();
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(32, 0, 0, directUrlItem);
        } else {
            _doSetDirectUrlUseDataLoader(directUrlItem.allUrls(), directUrlItem.fileKey(), directUrlItem.vid(), directUrlItem.cdnExpiredTime(), directUrlItem.urlExpireTimes());
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSRInitConfig(int i, String str, String str2, String str3) {
        this.mOldTextureAlgType = this.mTextureAlgType;
        this.mTextureAlgType = i;
        this.mTextureSRBinPath = str;
        this.mTextureSROclModuleName = str2;
        this.mTextureSRDspModuleName = str3;
        this.mLogger.setSrAlgorithm(i);
        this.mLogger.setEnableBmfSr(EngineGlobalConfig.getInstance().getEnableBmf());
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "[SRLog]sr init config = " + this.mTextureAlgType + "," + this.mTextureSRBinPath + "," + this.mTextureSROclModuleName + ", " + this.mTextureSRDspModuleName);
        }
    }

    public void _doSetDirectURL(String str, String str2) {
        _doSetDirectURL(str, new String[]{str});
        this.mFileKey = str2;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoaderByFilePath(String[] strArr, String str, String str2) throws NumberFormatException {
        if (strArr != null && strArr.length != 0 && !TextUtils.isEmpty(strArr[0])) {
            this.mInitialUrlBeforeMdlProxy = strArr[0];
            if (TextUtils.isEmpty(str2)) {
                setDirectUrlUseDataLoader(strArr, str);
                return;
            }
            _resetUsingDataLoaderField();
            String str_mdlUrl = _mdlUrl(str, this.mVideoID, getConfigInt(161, this.mLimitMDLCacheSize), strArr, Resolution.Undefine, this.mDecryptionKey, null, str2, null, 0L, null, -1);
            if (!this.mFileHashs.contains(str)) {
                this.mFileHashs.add(str);
            }
            if (TextUtils.isEmpty(str_mdlUrl)) {
                setDirectURL(strArr[0]);
                return;
            } else {
                setDirectURL(str_mdlUrl);
                return;
            }
        }
        TTVideoEngineLog.e(logcatTag(), "invalid urls list, it is empty");
    }

    public TTVideoEngineImpl(Context context, int i, Map map, TTVideoEngine tTVideoEngine) {
        Resolution resolution = Resolution.Undefine;
        this.mABR4GMaxResolutionIndex = resolution.getIndex();
        Resolution resolution2 = Resolution.SuperHigh;
        this.mWifiDefaultResolutionIndex = resolution2.getIndex();
        this.mStartupMaxBitRateIndex = resolution2.getIndex();
        this.mABRWithSR = 1;
        this.mABR4GMaxResolutionQuality = null;
        this.mWifiDefaultResolutionQuality = null;
        this.mStartupMaxBitRateQuality = null;
        this.mClassLoaderState = null;
        this.mDowngradeResolutionIndex = resolution.getIndex();
        this.mDowngradeResolutionQuality = null;
        this.mNativeCallAbr = 0;
        this.mABR4GMaxResolutionMode = 0;
        this.mABRSpeedPredictOutType = 0;
        this.mABRStartupBandwidthParameter = 0.9f;
        this.mABRStallPenaltyParameter = 9.0f;
        this.mABRSwitchPenaltyParameter = 2.0f;
        this.mABRBandwidthParameter = 1.0f;
        this.mABRProbeMode = 0;
        this.mABREnableAggressivePortraitLowBit = 0;
        this.mScreenWidth = -1;
        this.mScreenHeight = -1;
        this.mPlayerViewWidth = -1;
        this.mPlayerViewHeight = -1;
        this.mDisablePlayerStayAwake = 0;
        this.mEnableSpeedReport = false;
        this.mNetworkSpeedReportSamplingRate = 0.0f;
        this.mEnableNativeYV12Render = 0;
        this.mForceCloseCodec = 0;
        this.mFilePlayNoBuffering = 0;
        this.mNoBufferUpdate = 0;
        this.mClipHEAACV2FirstPtsPacket = 0;
        this.mEnableVideoTimestampMonotonic = 0;
        this.mFeedPacketUntilEmpty = 0;
        this.mEnableDemuxNonBlockRead = 0;
        this.mEnableThreadPriority = 0;
        this.mThreadPriorityValue = 0;
        this.mEnableVodVideoRenderStall = 0;
        this.mRenderStallThreshold = 0;
        this.mEnableOptInaccurateStart = 0;
        this.mEnableOptSeekClk = 0;
        this.mEnableAudioTrackSmoothClock = 0;
        this.mDisableSpiltVoiceWrite = 0;
        this.mIgnoreDirectlyBuffering = 0;
        this.mDynamicThreadPriorityValue = 0;
        this.mEnableMediaCodecRealtime = 1;
        this.mEnablePreRenderBufferingUpdate = 0;
        this.mPreRenderBufferingUpdatePercentage = 0;
        this.mEnableHEAACV2PtsMSCorrection = 0;
        this.mEnableVC1BlockList = 1;
        this.mEnableHChipAdaptiveWorkAround = 0;
        this.mEnableMChipSkipAdaptiveWorkAround = 0;
        this.mEnableCPPh265CodecOpt = 0;
        this.mQuickGetFileCache = false;
        this.mReportFirstFrameFrameBufferOnly = 0;
        this.mEnbalePreDemux = 0;
        this.mEnableCPPh266CodecOpt = 0;
        this.mEnableAudioMemIntergration = 0;
        this.mEnableBufferingLowerCapacity = 0;
        this.mEnableDowngradeAsyncCodec = 0;
        this.mEnableMediaCodecSyncClose = 0;
        this.mEnableSeekBuffering = 0;
        this.mh266NalsizeCheck = 0;
        this.mHardwareCodecerFlushClose = 0;
        this.mOptAudioRenderTimeReport = 0;
        this.mBT601CloseCodecAsync = 0;
        this.mForbidFallbackNativeRender = 0;
        this.mDecoderRenderContinueRetry = 0;
        this.mDecoderRenderClearSurface = 0;
        this.mDecoderRenderClearTextureRenderRef = 0;
        this.mEnableDecoderRenderVC2RenderLatency = 0;
        this.mDecoderRenderVC2RenderLatencyGeneral = 0;
        this.mDecoderRenderVC2RenderLatencySR = 0;
        this.mTraceId = "";
        this.mEnableLooperThread = false;
        this.mBashDashDefaultMDLKeys = new HashMap<>();
        this.mSubPathInfo = null;
        this.mFileHashs = new ArrayList();
        this.mReadCacheMode = 0;
        this.mBindCore = 0;
        this.mCheckSilenceInterval = -1;
        this.mEnableBarrageMask = 0;
        this.mEnableMaskThread = 0;
        this.mEnableAIBarrageThread = 0;
        this.mEnableAIBarrage = 0;
        this.mLiveStartIndex = -3;
        this.mEnableRefreshByTime = 0;
        this.mEnableSub = 0;
        this.mEnableSubThread = 0;
        this.mOpenSubRetryTimes = -1;
        this.mEnableOptSubSearch = 0;
        this.mEnableRecreateSubIfDetached = 0;
        this.mCurPosition = -1;
        this.mPosUpdateInterval = 0;
        this.mAudioCodecProfile = -1;
        this.mVideoCodecProfile = -1;
        this.mBitrate = -1L;
        this.mContainerFPS = 0.0f;
        this.mThreadSafeRefSwitcher = 0;
        this.mEnableNetLevel = 0;
        this.mNetSpeedInterval = 0;
        this.mCloseRenderStartMsgOnSwitchResolutionDone = false;
        this.mEnableFastStop = 0;
        this.mEnableCodecRecycle = 0;
        this.mTlsLog = 0;
        this.mIntertrustDrmHelper = null;
        this.mFrameCount = 0;
        this.mHeartBeatStarted = false;
        this.mEnableHeartBeat = false;
        this.mGetPositionSkipLooper = false;
        this.mPlayDurationExcludePlayerMethod = false;
        this.mHeartBeatInterval = 300;
        this.mSRNotUseReason = 0;
        this.mSendEngineMsgTimeout = 0L;
        this.mMediacodecStopTimeout = 0;
        this.mQueryWinEnable = -1;
        this.mPreferNearestMaxPosOffset = -1;
        this.mMediaCodecAsyncModeEnable = -1;
        this.mSettingCodecName = -1;
        this.mPrivCodecName = new ArrayList<>();
        this.mAVsyncRefined = -1;
        this.mOnlyPlayAudioForBothStream = -1;
        this.mIgnoreSurfaceCreated = -1;
        this.mNativeRenderRotationAdapt = 0;
        this.mEnableOutletDropLimit = false;
        this.mPreciseCache = 0;
        this.mMediaInfoMap = new ConcurrentHashMap();
        this.mEnableClockResumeResetEof = 0;
        this.mMdlEnableSeekReopen = 0;
        this.mIgnoreAudioRenderEOSDelayMs = 0;
        this.mAutoAddMedia = 1;
        this.mEnableOptimizeMp4Abr = 0;
        this.mEnableMediaCodecFairMutex = 0;
        this.mEnableRangeOptimize = 0;
        this.mThreadName2CharSuffix = 0;
        this.mEnableOptimizePrerender = 0;
        this.mEnableAsyncDownload = 0;
        this.mEnablePreloadGear = 0;
        this.mEnableAsyncProbe = 0;
        this.mEnableOptimizeAsyncDownload = 0;
        this.mMetrcisAbility = 0;
        this.mMetrcisInterVal = 60;
        this.mEnableCacheInfo = 0;
        this.mEnableOptimizeRadioMode = 0;
        this.mEnableOptimizeIO = 0;
        this.mEnableOptimizeDashSeek = 0;
        this.mAnRenderRefreshSurface = 0;
        this.mSurfaceRecord = null;
        this.mFFmpegProtocol = null;
        this.mForceCodec = null;
        this.mSkipStartWhenPrepared = false;
        this.mEnableMp4Check = 0;
        this.mPrecisePausePts = 0L;
        this.mHlsSubDemuxerProbeType = -1;
        this.mEnableTmpLog = 0;
        this.mCodecAndSurfaceReuse = -1;
        this.mMCMaxWidth = -1;
        this.mMCMaxHeight = -1;
        this.mAsyncManageResource = -1;
        this.mAudioUseDirectBuffer = -1;
        this.mCloseCodecPool = -1;
        this.mMaxCodecNumsInPool = -1;
        this.mDummySurfaceForbid = -1;
        this.mCalibrationAudioPts = -1;
        this.mAudioPtsCalibrationType = -1;
        this.mSetSurfaceRetryCount = -1;
        this.mSetSurfaceRetryInterval = -1;
        this.mChangeRecBufferSpeed = -1;
        this.mEnableVideoSecondFrame = -1;
        this.mGiveBackCodecEarly = -1;
        this.mWaitingCodecMs = -1;
        this.mAsyncSetWindow = -1;
        this.mAutoDisconnectedCpu = -1;
        this.mRetryErrCnt = -1;
        this.mForbidBufferingNotFinished = -1;
        this.mUseVdpDisk = -1;
        this.mMdlUseOriginalUrlEncode = -1;
        this.mEnableReportFirstAVSyncFrame = 1;
        this.mQueryAdaptivePlayback = -1;
        this.mFlushWhenSetSurface = -1;
        this.mEnableMediaCodecDeathCheck = -1;
        this.mMediaCodecDeathCheckInterval = -1;
        this.mMediaCodecDeathTimeout = -1;
        this.mCodecPoolSupportDynamicExtend = -1;
        this.mDynamicExtendCodecNums = -1;
        this.mEnableOptimizeHWDec2SWDec = -1;
        this.mCreateAudioTrackEarly = -1;
        this.mEnableMediaCodecPipeline = -1;
        this.mFrameNumsInMediaCodec = -1;
        this.mEnableMCRenderHandleSAR = -1;
        this.mRecBufferThresh = -1;
        this.mRecBufferType = -1;
        this.mUserExitTimeMs = -1;
        this.mAudioGraphRefactor = -1;
        this.mAudioDecoderGraphMerged = -1;
        this.mCodecPoolVersion = -1;
        this.mDiscardCodecStrategy1 = -1;
        this.mDiscardCodecStrategy2 = -1;
        this.mCodecHistoryLength = -1;
        this.mCodecMaxUsedCount = -1;
        this.mEnableFallbackInMaxInstanceErr = -1;
        this.mSetSurfaceDirectly = -1;
        this.mEnableStartPlaySync = -1;
        this.mEnableClearTextureRefAsync = 0;
        this.mEnableSetupMediaCodec = false;
        this.mEnableSCABRStrategy = false;
        this.mFixDashInitUrlLog = false;
        this.mRefreshSurfaceFlag = false;
        this.mRefreshSurfaceDone = false;
        this.mRefreshTextureSurface = false;
        this.effectTypeSet = new CopyOnWriteArraySet();
        this.mEnableReportPreloadTraceId = false;
        this.mErrorThrowOptEnable = false;
        this.mErrorRetryOpt = false;
        this.mMDLGroupId = null;
        this.mInitialUrlBeforeMdlProxy = null;
        this.mBashRetryRestartPlayer = false;
        this.mForceShutDownOldSource = 0;
        this.mFormat = null;
        this.mCustomBitrate = -1;
        this.mEnableExchangeUrlWhenRetry = false;
        this.mMDLCacheKeyGenerator = new SubMDLCacheKeyGenerator();
        this.mAverageKeyBitrates = new SparseIntArray();
        this.mPeakKeyBitrates = new SparseIntArray();
        this.mBufferProcessCallback = null;
        this.mEngineWrapper = tTVideoEngine;
        if (EngineGlobalConfig.getInstance().getLazyLoadVideodec() != 1) {
            TTVideoEngineLog.d(logcatTag(), "JniUtils.loadLibrary in TTVideoEngineImpl new");
            JniUtils.loadLibrary();
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(logcatTag(), "init2, type:" + i + ", this:" + this + ", version:1.10.218.103-standard");
        }
        initEngine(context, i, map);
    }
}
