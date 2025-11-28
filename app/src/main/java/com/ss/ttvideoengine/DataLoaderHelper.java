package com.ss.ttvideoengine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.vcloud.strategy.IPreloadTaskCallbackListener;
import com.bytedance.vcloud.strategy.ISelectBitrateListener;
import com.bytedance.vcloud.strategy.StrategyCenter;
import com.ss.mediakit.medialoader.AVMDLCopyOperation;
import com.ss.mediakit.medialoader.AVMDLCopyOperationListener;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.ss.mediakit.medialoader.AVMDLDataLoaderListener;
import com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo;
import com.ss.mediakit.medialoader.AVMDLFileInfo;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.medialoader.AVMDLStartCompleteListener;
import com.ss.mediakit.medialoader.AVMDLTaskEventListener;
import com.ss.mediakit.medialoader.IAVMDLLibraryLoader;
import com.ss.mediakit.medialoader.LoaderListener;
import com.ss.mediakit.net.AVMDLDNSParser;
import com.ss.mediakit.net.AVMDLMultiNetwork;
import com.ss.ttvideoengine.DataLoaderHelperAdapter;
import com.ss.ttvideoengine.VideoModelCache;
import com.ss.ttvideoengine.cache.CopyCacheItem;
import com.ss.ttvideoengine.cache.CopyCacheListener;
import com.ss.ttvideoengine.download.Downloader;
import com.ss.ttvideoengine.fetcher.FetcherApiHelper;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.log.IVideoEventUploader;
import com.ss.ttvideoengine.log.PortraitNetworkScore;
import com.ss.ttvideoengine.log.VideoEventBase;
import com.ss.ttvideoengine.log.VideoEventEngineUploader;
import com.ss.ttvideoengine.model.IVideoInfo;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.net.NetUtils;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.portrait.PortraitChangeListener;
import com.ss.ttvideoengine.preload.PreloadConfig;
import com.ss.ttvideoengine.preload.PreloadLoadProgressCenter;
import com.ss.ttvideoengine.preload.PreloadMedia;
import com.ss.ttvideoengine.preload.PreloadModelMedia;
import com.ss.ttvideoengine.preload.PreloadScene;
import com.ss.ttvideoengine.preload.PreloadTaskConfig;
import com.ss.ttvideoengine.preload.PreloadURLMedia;
import com.ss.ttvideoengine.preload.PreloadUtil;
import com.ss.ttvideoengine.selector.BestResolution;
import com.ss.ttvideoengine.selector.strategy.GearStrategySC;
import com.ss.ttvideoengine.setting.SettingsHelper;
import com.ss.ttvideoengine.source.strategy.CodecStrategy;
import com.ss.ttvideoengine.source.strategy.CodecStrategyAdapter;
import com.ss.ttvideoengine.source.strategy.SmartUrlFetcher;
import com.ss.ttvideoengine.strategrycenter.ISelectBitrateCallback;
import com.ss.ttvideoengine.strategrycenter.StrategyHelper;
import com.ss.ttvideoengine.strategy.StrategyManager;
import com.ss.ttvideoengine.subtitle.SubtitleDiskCache;
import com.ss.ttvideoengine.utils.ABLock;
import com.ss.ttvideoengine.utils.ABLockWrapper;
import com.ss.ttvideoengine.utils.DataLoaderCDNLog;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.FormatProvider;
import com.ss.ttvideoengine.utils.MDLExtraInfoHelper;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineUtils;
import com.ss.ttvideoengine.utils.ValueWeakReference;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class DataLoaderHelper implements AVMDLDataLoaderListener, AVMDLStartCompleteListener, PortraitChangeListener {
    public static final int DATALOADER_KEY_CHECK_CONTENT_TYPE_METHOD = 1168;
    public static final int DATALOADER_KEY_DEVICE_SCORE = 123;
    public static final int DATALOADER_KEY_DISABLE_THREAD_POOL = 1169;
    public static final int DATALOADER_KEY_ENABLE_ALOG = 512;
    public static final int DATALOADER_KEY_ENABLE_CENTER_PRELOAD_PROGRESS = 9017;
    public static final int DATALOADER_KEY_ENABLE_CUSTOMDIR_SEARCH_ALL_PATH = 2037;
    public static final int DATALOADER_KEY_ENABLE_ENGINE_PORTRAIT = 2036;
    public static final int DATALOADER_KEY_ENABLE_FILECACHE_V2 = 1007;
    public static final int DATALOADER_KEY_ENABLE_FILE_RING_BUFFER = 1009;
    public static final int DATALOADER_KEY_ENABLE_HLS_PROXY = 9016;
    public static final int DATALOADER_KEY_ENABLE_HLS_PROXY_VV_CONTROL_CHECK = 80001;
    public static final int DATALOADER_KEY_ENABLE_LOADER_LOG_EXTRACT_URLS = 1166;
    public static final int DATALOADER_KEY_ENABLE_LOAD_MDLV2_FULLLIB = 9030;
    public static final int DATALOADER_KEY_ENABLE_LOAD_P2P_ASYNC = 9015;
    public static final int DATALOADER_KEY_ENABLE_MUTLI_DOWNLOAD_PATH = 9014;
    public static final int DATALOADER_KEY_ENABLE_NOTIFY_ERROR = 9018;
    public static final int DATALOADER_KEY_ENABLE_NOTIFY_NOT_ONLY_NETWORK_ERROR = 9019;
    public static final int DATALOADER_KEY_ENABLE_PRELOAD_ALL_TS = 9023;
    public static final int DATALOADER_KEY_ENABLE_PRELOAD_FIRST_TS = 9021;
    public static final int DATALOADER_KEY_ENABLE_PRELOAD_REUSE = 60;
    public static final int DATALOADER_KEY_ENABLE_REPORT_HEADERS = 12004;
    public static final int DATALOADER_KEY_ENABLE_UPDATE_NET_STATUS = 1170;
    public static final int DATALOADER_KEY_ENABLE_USE_ORIGINAL_URL = 1164;
    public static final int DATALOADER_KEY_FILE_EXTEND_BUFFER = 1010;
    public static final int DATALOADER_KEY_GET_ACCESS_TYPE = 1008;
    public static final int DATALOADER_KEY_GET_MDL_PROTOCOL_HANDLE = 1003;
    public static final int DATALOADER_KEY_GLOBAL_OPTION_END = 59999;
    public static final int DATALOADER_KEY_GLOBAL_OPTION_START = 50000;
    public static final int DATALOADER_KEY_HEART_BEAT_INTERVAL = 61;
    public static final int DATALOADER_KEY_INT64_P2P_STRAGETY_VALUE = 1142;
    public static final int DATALOADER_KEY_INT_ACCESS_CHECK_LEVEL = 1102;
    public static final int DATALOADER_KEY_INT_ALLOW_TRY_THE_LAST_URL = 1133;
    public static final int DATALOADER_KEY_INT_AUDIO_PRELOAD_FIRST = 1113;
    public static final int DATALOADER_KEY_INT_BACKUP_DNS_TYPE = 91;
    public static final int DATALOADER_KEY_INT_BLOCK_HOST_ERR_IP_COUNT = 1148;
    public static final int DATALOADER_KEY_INT_CHECKSUM_LEVEL = 13;
    public static final int DATALOADER_KEY_INT_CHECK_CACHE_DIR = 2025;
    public static final int DATALOADER_KEY_INT_CHECK_PRELOAD_LEVEL = 1111;
    public static final int DATALOADER_KEY_INT_CONNECT_POOL_STRAGETY_VALUE = 1144;
    public static final int DATALOADER_KEY_INT_COOKIE_TOKEN_CHECK_LEVEL = 1514;
    public static final int DATALOADER_KEY_INT_CURRENT_ACCESS_TYPE = 1104;
    public static final int DATALOADER_KEY_INT_CUR_DISK_SIZE_MB = 2103;
    public static final int DATALOADER_KEY_INT_CUR_MEMORY_SIZE_MB = 2105;
    public static final int DATALOADER_KEY_INT_DASH_AUDIO_PRELOAD_RATIO = 1504;
    public static final int DATALOADER_KEY_INT_DASH_MIN_AUDIO_PRELOAD_SIZE = 1503;
    public static final int DATALOADER_KEY_INT_DEFAULT_DNS_EXPIRED_TIME = 1141;
    public static final int DATALOADER_KEY_INT_DEV_DISK_SIZE_MB = 2102;
    public static final int DATALOADER_KEY_INT_DEV_MEMORY_SIZE_MB = 2104;
    public static final int DATALOADER_KEY_INT_DISABLE_FILEPATH_CHECK = 9022;
    public static final int DATALOADER_KEY_INT_DISABLE_RECENT_CACHE = 2027;
    public static final int DATALOADER_KEY_INT_DNS_MAIN_DELAYED_USE_BACKUP_TIME = 92;
    public static final int DATALOADER_KEY_INT_DOMAIN_SPEED_TTL = 303;
    public static final int DATALOADER_KEY_INT_ENABLE_BACKUP_IP = 115;
    public static final int DATALOADER_KEY_INT_ENABLE_BENCHMARK_IO = 93;
    public static final int DATALOADER_KEY_INT_ENABLE_BUFFER_PRELOAD = 1163;
    public static final int DATALOADER_KEY_INT_ENABLE_BYTEMEDIANETLOADER = 1701;
    public static final int DATALOADER_KEY_INT_ENABLE_CACHE_REQRANGE = 1134;
    public static final int DATALOADER_KEY_INT_ENABLE_DNS_BACKUP_IP = 104;
    public static final int DATALOADER_KEY_INT_ENABLE_DNS_LOG = 106;
    public static final int DATALOADER_KEY_INT_ENABLE_DNS_PARALLEL_PARSE = 103;
    public static final int DATALOADER_KEY_INT_ENABLE_DNS_REFRESH = 105;
    public static final int DATALOADER_KEY_INT_ENABLE_DOMAIN_SPEED = 301;
    public static final int DATALOADER_KEY_INT_ENABLE_DOMAIN_SPEED_BY_RANGE = 302;
    public static final int DATALOADER_KEY_INT_ENABLE_DOWNLOADER_LOG = 21;
    public static final int DATALOADER_KEY_INT_ENABLE_DUMPLIBMD5 = 9000;
    public static final int DATALOADER_KEY_INT_ENABLE_DYNAMIC_SOCKET_TIMEOUT = 1137;
    public static final int DATALOADER_KEY_INT_ENABLE_EARLY_DATA = 1160;
    public static final int DATALOADER_KEY_INT_ENABLE_EVENTINFO = 200;
    public static final int DATALOADER_KEY_INT_ENABLE_EXTERN_DNS = 7;
    public static final int DATALOADER_KEY_INT_ENABLE_FILE_MUTEX_OPTIMIZE = 2017;
    public static final int DATALOADER_KEY_INT_ENABLE_FIRST_VIDEO_NATIVEMDL = 1012;
    public static final int DATALOADER_KEY_INT_ENABLE_HLS = 9008;
    public static final int DATALOADER_KEY_INT_ENABLE_IOMANAGER = 1150;
    public static final int DATALOADER_KEY_INT_ENABLE_IP_BUCKET = 64;
    public static final int DATALOADER_KEY_INT_ENABLE_LAZY_BUFFERPOOL = 1118;
    public static final int DATALOADER_KEY_INT_ENABLE_LIBMANAGER = 9013;
    public static final int DATALOADER_KEY_INT_ENABLE_LOADER_PREEMPT = 1101;
    public static final int DATALOADER_KEY_INT_ENABLE_LOADER_SEEK = 1135;
    public static final int DATALOADER_KEY_INT_ENABLE_LOG_OPTIMIZATION = 80002;
    public static final int DATALOADER_KEY_INT_ENABLE_MDLV2 = 1154;
    public static final int DATALOADER_KEY_INT_ENABLE_MISS_REASON = 2031;
    public static final int DATALOADER_KEY_INT_ENABLE_MULTI_NETWORK = 1501;
    public static final int DATALOADER_KEY_INT_ENABLE_NETSCHEDULER = 1128;
    public static final int DATALOADER_KEY_INT_ENABLE_NETWORK_CHANGED_LISTEN = 1011;
    public static final int DATALOADER_KEY_INT_ENABLE_NEW_BUFFERPOOL = 1120;
    public static final int DATALOADER_KEY_INT_ENABLE_OKHTTPLOADER = 31;
    public static final int DATALOADER_KEY_INT_ENABLE_OWN_VDP_PRELOAD_NOTIFY = 1151;

    @Deprecated
    public static final int DATALOADER_KEY_INT_ENABLE_P2P_STRAGETY_CONTROL = 95;
    public static final int DATALOADER_KEY_INT_ENABLE_P2P_UPLOAD = 2100;
    public static final int DATALOADER_KEY_INT_ENABLE_PLAYINFO_CACHE = 1124;
    public static final int DATALOADER_KEY_INT_ENABLE_PLAY_LOG = 1127;
    public static final int DATALOADER_KEY_INT_ENABLE_PRECONNECT = 1001;
    public static final int DATALOADER_KEY_INT_ENABLE_PREPARSE_HOST = 114;
    public static final int DATALOADER_KEY_INT_ENABLE_REPORT_SPEED = 1100;
    public static final int DATALOADER_KEY_INT_ENABLE_SESSION_REUSE = 101;
    public static final int DATALOADER_KEY_INT_ENABLE_SOCKET_IDLE_TIMEOUT = 9;
    public static final int DATALOADER_KEY_INT_ENABLE_SOCKET_REUSE = 8;
    public static final int DATALOADER_KEY_INT_ENABLE_SPEED_ENGINE = 1171;
    public static final int DATALOADER_KEY_INT_ENABLE_SPEED_PREDICT = 1162;
    public static final int DATALOADER_KEY_INT_ENABLE_SPEED_REPORT = 1172;
    public static final int DATALOADER_KEY_INT_ENABLE_SPLIT_PRELOAD_WITH_DATALOADER = 1155;
    public static final int DATALOADER_KEY_INT_ENABLE_STORAGE_MODULE = 2000;
    public static final int DATALOADER_KEY_INT_ENABLE_STRATEGY_CENTER_CANCEL_ALL = 1505;
    public static final int DATALOADER_KEY_INT_ENABLE_SYNDNS_P2P = 1108;
    public static final int DATALOADER_KEY_INT_ENABLE_THREADPOOL_CHECK_IDLE = 2010;
    public static final int DATALOADER_KEY_INT_ENABLE_TRACEID_PRELOAD_LOG = 2033;
    public static final int DATALOADER_KEY_INT_ENABLE_TTNETLOADER = 22;
    public static final int DATALOADER_KEY_INT_ENABLE_TTQUICHELOADER = 24;
    public static final int DATALOADER_KEY_INT_ENABLE_TTQUICHELOADER_CHECK_WITH_NETWORK_TYPE = 25;
    public static final int DATALOADER_KEY_INT_ENABLE_USE_GROUP_ID = 2026;
    public static final int DATALOADER_KEY_INT_ENABLE_VIDEOMDOEL_HIT_CACHE_CALLBACK = 12002;
    public static final int DATALOADER_KEY_INT_ENABLE_WAIT_NET_REACHABLE = 2016;
    public static final int DATALOADER_KEY_INT_ENCRYPT_VERSION = 30;
    public static final int DATALOADER_KEY_INT_ERROR_STATE_TRUST_TIME = 65;
    public static final int DATALOADER_KEY_INT_FILEMANAGER_INTERVAL = 2035;
    public static final int DATALOADER_KEY_INT_FILE_EXTEND_SIZE = 1146;
    public static final int DATALOADER_KEY_INT_FIRSTRANGE_LEFT_THRESHOLD = 1132;
    public static final int DATALOADER_KEY_INT_FORBID_BYPASS_COOKIE = 1117;
    public static final int DATALOADER_KEY_INT_FORBID_NATIVE_MDL_FOR_ORIGINAL_URL = 32;
    public static final int DATALOADER_KEY_INT_FORCE_DNS_EXPIRED_TIME = 1140;
    public static final int DATALOADER_KEY_INT_GLOBAL_SPEED_SAMPLE_INTERVAL = 113;
    public static final int DATALOADER_KEY_INT_HEADER_DATA_MEM_CACHE = 1114;
    public static final int DATALOADER_KEY_INT_HLS_TS_FILE_KEY_GENERATE_TYPE = 12001;
    public static final int DATALOADER_KEY_INT_IGNOREPLAYINFO = 9001;
    public static final int DATALOADER_KEY_INT_IGNORE_PLAYER_STALL = 18;
    public static final int DATALOADER_KEY_INT_IGNORE_TEXT_PLAIN_SPEED_TEST = 2022;
    public static final int DATALOADER_KEY_INT_INITIAL_SOCKET_TIMEOUT = 1138;
    public static final int DATALOADER_KEY_INT_IPV4_NUM = 1116;
    public static final int DATALOADER_KEY_INT_IPV6_NUM = 1115;
    public static final int DATALOADER_KEY_INT_IS_CLOSE_FILE_CACHE = 50;
    public static final int DATALOADER_KEY_INT_IS_ENABLE_MAX_CACHE_AGE_FOR_ALL_DIR = 56;
    public static final int DATALOADER_KEY_INT_LIMIT_IP_NUM = 2012;
    public static final int DATALOADER_KEY_INT_LOADER_TYPE = 5;
    public static final int DATALOADER_KEY_INT_MAIN_DNS_TYPE = 90;
    public static final int DATALOADER_KEY_INT_MAXCACHESIZE = 1;
    public static final int DATALOADER_KEY_INT_MAX_ALIVE_HOST_NUM = 1145;
    public static final int DATALOADER_KEY_INT_MAX_CACHE_AGE = 55;
    public static final int DATALOADER_KEY_INT_MAX_FILE_MEM_CACHE_NUM = 1159;
    public static final int DATALOADER_KEY_INT_MAX_FILE_MEM_CACHE_SIZE = 1158;
    public static final int DATALOADER_KEY_INT_MAX_IP_COUNT = 63;
    public static final int DATALOADER_KEY_INT_MAX_SOCKET_REUSE_NUM = 1139;
    public static final int DATALOADER_KEY_INT_MAX_TLS_VEERSION = 100;
    public static final int DATALOADER_KEY_INT_MDL_CLOSE_LOCAL_SERVER = 1013;
    public static final int DATALOADER_KEY_INT_MIN_ALLOW_SPEED = 1147;
    public static final int DATALOADER_KEY_INT_MULTI_SPEED_SAMPL_INTERVAL = 112;
    public static final int DATALOADER_KEY_INT_NEED_DL_LOAD_P2P_LIB = 15;
    public static final int DATALOADER_KEY_INT_NEED_MDL_LOAD_MDLV2_LIB = 33;
    public static final int DATALOADER_KEY_INT_NEED_SPEED_TEST_BY_TIMEINTERNAL = 1112;
    public static final int DATALOADER_KEY_INT_NETSCHEDULER_BLOCK_ALL_NETERR = 1129;
    public static final int DATALOADER_KEY_INT_NETSCHEDULER_BLOCK_DURATION_MS = 1131;
    public static final int DATALOADER_KEY_INT_NETSCHEDULER_BLOCK_ERR_COUNT = 1130;
    public static final int DATALOADER_KEY_INT_NETWORK_CHANGED = 1000;
    public static final int DATALOADER_KEY_INT_NET_LOG_MAX_SIZE = 2024;
    public static final int DATALOADER_KEY_INT_NET_UNREACHABLE_STOP_RETRY = 2015;
    public static final int DATALOADER_KEY_INT_NET_UNREACHABLE_TIMEOUT = 2019;
    public static final int DATALOADER_KEY_INT_NEW_BUFFERPOOL_BLOCK_SIZE = 1121;
    public static final int DATALOADER_KEY_INT_NEW_BUFFERPOOL_GROWCOUNT = 1123;
    public static final int DATALOADER_KEY_INT_NEW_BUFFERPOOL_RESIDENT_SIZE = 1122;
    public static final int DATALOADER_KEY_INT_NON_BLOCK_RANGE_MAX_KB = 2014;
    public static final int DATALOADER_KEY_INT_NON_BLOCK_RANGE_MODE = 2013;
    public static final int DATALOADER_KEY_INT_ONLY_USE_CDN = 66;
    public static final int DATALOADER_KEY_INT_OPENTIMEOUT = 3;
    public static final int DATALOADER_KEY_INT_OPTIMIZE_RANGE = 2023;
    public static final int DATALOADER_KEY_INT_P2P_COST_TAG_1 = 2020;
    public static final int DATALOADER_KEY_INT_P2P_COST_TAG_2 = 2021;
    public static final int DATALOADER_KEY_INT_P2P_FIRSTRANGE_LOADER_TYPE = 1143;
    public static final int DATALOADER_KEY_INT_P2P_FIRSTRANGE_TYPE = 1125;

    @Deprecated
    public static final int DATALOADER_KEY_INT_P2P_LEVEL = 16;
    public static final int DATALOADER_KEY_INT_P2P_PREDOWN = 1126;
    public static final int DATALOADER_KEY_INT_P2P_PREDOWN_PEER_COUNT = 1136;
    public static final int DATALOADER_KEY_INT_P2P_STRAGETY_EXPIRED_TIME = 99;
    public static final int DATALOADER_KEY_INT_P2P_STRAGETY_MAX_BUFFERING_TIME = 98;
    public static final int DATALOADER_KEY_INT_P2P_STRAGETY_MAX_LEAVE_WAIT_TIME = 97;
    public static final int DATALOADER_KEY_INT_P2P_STRAGETY_MIN_NET_NETWORK_LEVEL = 110;
    public static final int DATALOADER_KEY_INT_P2P_STRAGETY_MIN_NET_SPEED = 109;
    public static final int DATALOADER_KEY_INT_P2P_STRAGETY_MIN_PLAYNUM = 96;
    public static final int DATALOADER_KEY_INT_PARALLEL_NUM = 11;
    public static final int DATALOADER_KEY_INT_PCDN_AUTO = 34;
    public static final int DATALOADER_KEY_INT_PLAY_LOG = 10;
    public static final int DATALOADER_KEY_INT_PRECONNECT_NUM = 1002;
    public static final int DATALOADER_KEY_INT_PRELOAD_CHECK_URL = 1513;
    public static final int DATALOADER_KEY_INT_PRELOAD_FLOAT_SIZE = 19;
    public static final int DATALOADER_KEY_INT_PRELOAD_INFO_RECORD_MAX_COUNT = 2032;
    public static final int DATALOADER_KEY_INT_PRELOAD_LOWER_BOUND_BUFFER_MS = 1156;
    public static final int DATALOADER_KEY_INT_PRELOAD_PRE_CONNECT = 20;
    public static final int DATALOADER_KEY_INT_PRELOAD_STRAGETY = 12;
    public static final int DATALOADER_KEY_INT_PRELOAD_UPPER_BOUND_BUFFER_MS = 1157;
    public static final int DATALOADER_KEY_INT_PRELOAD_WAIT_LIST_TYPE = 80;
    public static final int DATALOADER_KEY_INT_RWTIMEOUT = 2;
    public static final int DATALOADER_KEY_INT_SESSION_CACHE_INTERVAL = 2034;
    public static final int DATALOADER_KEY_INT_SESSION_TIMEOUT = 1119;
    public static final int DATALOADER_KEY_INT_SETTINGS_ENABLE = 119;
    public static final int DATALOADER_KEY_INT_SET_BACKUP_LOADERTYPE = 1109;
    public static final int DATALOADER_KEY_INT_SKIP_CDN_BEFORE_EXPIRED_SEC = 2018;
    public static final int DATALOADER_KEY_INT_SOCKET_BUFF_KB = 1105;
    public static final int DATALOADER_KEY_INT_SOCKET_RECV_BUFF_BYTES = 1161;
    public static final int DATALOADER_KEY_INT_SPEED_COEFFICIENTVALUE = 94;
    public static final int DATALOADER_KEY_INT_START_NEXT_DOWNLOAD_THRESHOLD = 1103;
    public static final int DATALOADER_KEY_INT_STO_IO_WRITE_LIMIT_KB_TH1 = 2004;
    public static final int DATALOADER_KEY_INT_STO_IO_WRITE_LIMIT_KB_TH2 = 2005;
    public static final int DATALOADER_KEY_INT_STO_MAX_IDLE_TIME_SEC = 2006;
    public static final int DATALOADER_KEY_INT_STO_PLAY_DLD_WIN_SIZE_KB_LS = 2002;
    public static final int DATALOADER_KEY_INT_STO_PLAY_DLD_WIN_SIZE_KB_NM = 2001;
    public static final int DATALOADER_KEY_INT_STO_RING_BUFFER_SIZE_KB = 2003;
    public static final int DATALOADER_KEY_INT_TEST_SPEED_VERSION = 14;
    public static final int DATALOADER_KEY_INT_THREADPOOL_IDLE_TTL_SECOND = 2011;
    public static final int DATALOADER_KEY_INT_THREADPOOL_MIN_COUNT = 2009;
    public static final int DATALOADER_KEY_INT_THREAD_STACK_SIZE_LEVEL = 2008;
    public static final int DATALOADER_KEY_INT_TRACE_HOST = 122;
    public static final int DATALOADER_KEY_INT_TRYCOUNT = 4;
    public static final int DATALOADER_KEY_INT_TTNETLOADER_CRONET_BUF_SIZE_KB = 23;
    public static final int DATALOADER_KEY_INT_UPDATE_FILE_INTERNAL = 2028;
    public static final int DATALOADER_KEY_INT_USE_NEW_SPEED_TEST_SINGLE = 121;
    public static final int DATALOADER_KEY_INT_VERSION_INFO = 6;
    public static final int DATALOADER_KEY_INT_WRITEFILENOTIFY_INTERVALMS = 17;
    public static final int DATALOADER_KEY_INT_XY_LIB_VALUE = 1110;
    public static final int DATALOADER_KEY_IS_SUPPORT_HLS = 9009;
    public static final int DATALOADER_KEY_LIVE_CACHE_HTTP_TO_P2P = 506;
    public static final int DATALOADER_KEY_LIVE_CAHCE_P2P_TO_HTTP = 507;
    public static final int DATALOADER_KEY_LIVE_CONTAINER_STRING = 514;
    public static final int DATALOADER_KEY_LIVE_ENEBALE_P2P = 500;
    public static final int DATALOADER_KEY_LIVE_LOADER_ENABLE = 502;
    public static final int DATALOADER_KEY_LIVE_LOADER_TYPE = 501;
    public static final int DATALOADER_KEY_LIVE_MOBILE_DOWNLOAD_ALLOW = 511;
    public static final int DATALOADER_KEY_LIVE_MOBILE_UPLOAD_ALLOW = 510;
    public static final int DATALOADER_KEY_LIVE_RECV_DATA_TIMEOUT = 513;
    public static final int DATALOADER_KEY_LIVE_TRY_SWITCH_P2P_TIMES = 508;
    public static final int DATALOADER_KEY_LIVE_WAIT_P2P_THREDTHOLD = 509;
    public static final int DATALOADER_KEY_LIVE_WATCH_DURATION_THRESHOLD = 505;
    public static final int DATALOADER_KEY_LONG_DOWNLOAD_MONITOR_MIN_LOAD_SIZE = 1153;
    public static final int DATALOADER_KEY_LONG_DOWNLOAD_MONITOR_TIME_INTERNAL = 1152;
    public static final int DATALOADER_KEY_MAX_LOADER_LOG_NUM = 1167;
    public static final int DATALOADER_KEY_MDL_OPTION_END = 89999;
    public static final int DATALOADER_KEY_MDL_OPTION_START = 80000;
    public static final int DATALOADER_KEY_NOTIFY_DNSLOG = 6;
    public static final int DATALOADER_KEY_NOTIFY_DOWNLOADERLOG = 7;
    public static final int DATALOADER_KEY_NOTIFY_FILE_DELETE_SIZE_BY_USEDTIME = 31;
    public static final int DATALOADER_KEY_NOTIFY_HEARTBEATLOG = 3;
    public static final int DATALOADER_KEY_NOTIFY_HTTP_HEADERS = 33;
    public static final int DATALOADER_KEY_NOTIFY_INVALID = -1;
    public static final int DATALOADER_KEY_NOTIFY_IOSPEEDINFO = 20;
    public static final int DATALOADER_KEY_NOTIFY_MDL_STARTED = 11;
    public static final int DATALOADER_KEY_NOTIFY_NEWLOG = 10;
    public static final int DATALOADER_KEY_NOTIFY_OWNLIVEMDLLOG = 4;
    public static final int DATALOADER_KEY_NOTIFY_OWNLIVEMDLLOG_SAMPLE = 5;
    public static final int DATALOADER_KEY_NOTIFY_OWNVDPLOG = 1;
    public static final int DATALOADER_KEY_NOTIFY_PRELOADEND = 21;
    public static final int DATALOADER_KEY_NOTIFY_PRELOAD_CANCLLED = 8;
    public static final int DATALOADER_KEY_NOTIFY_SPEEDINFO = 2;
    public static final int DATALOADER_KEY_NOTIFY_SPEEDINFO_BY_TIMEINTERNAL = 32;
    public static final int DATALOADER_KEY_NOTIFY_TASKLOG = 0;
    public static final int DATALOADER_KEY_NOTIFY_TASKOPEN = 30;
    public static final int DATALOADER_KEY_NOTIFY_TRIGGER_PRELOAD = 9;
    public static final int DATALOADER_KEY_PLAY_INFO_BUFFERING_END = 26;
    public static final int DATALOADER_KEY_PLAY_INFO_BUFFERING_START = 25;
    public static final int DATALOADER_KEY_PLAY_INFO_CURRENT_BUFFER = 27;
    public static final int DATALOADER_KEY_PLAY_INFO_LOAD_PERCENT = 24;
    public static final int DATALOADER_KEY_PLAY_INFO_PLAYING_POS = 23;
    public static final int DATALOADER_KEY_PLAY_INFO_RENDER_START = 22;
    public static final int DATALOADER_KEY_PLAY_INFO_SEEK_ACTION = 28;
    public static final int DATALOADER_KEY_SET_ALOG_WRITE_PTR = 62;
    public static final int DATALOADER_KEY_SET_MDL_PROTOCOL_ENABLE = 1005;
    public static final int DATALOADER_KEY_SET_MDL_PROTOCOL_STATUS = 1004;
    public static final int DATALOADER_KEY_SET_RINGBUFFER_SIZE_KB = 1006;
    public static final int DATALOADER_KEY_STRING_CACHEDIR = 0;
    public static final int DATALOADER_KEY_STRING_DM_DOMAIN = 9003;
    public static final int DATALOADER_KEY_STRING_DOWNLOAD_DIR = 111;
    public static final int DATALOADER_KEY_STRING_DYNAMIC_PRECONNECT_CONFIG_STR = 1165;
    public static final int DATALOADER_KEY_STRING_FILE_RINGBUFFER_OPT_STR = 1510;
    public static final int DATALOADER_KEY_STRING_FORESIGHT_DOMAIN = 9004;
    public static final int DATALOADER_KEY_STRING_GET_CUSTON_UA = 1509;
    public static final int DATALOADER_KEY_STRING_GOOGLE_DNS_HOST = 108;
    public static final int DATALOADER_KEY_STRING_IS_CACHE_DIR_LIST_STR = 9011;
    public static final int DATALOADER_KEY_STRING_IS_P2P_CONFIG_STR = 9012;
    public static final int DATALOADER_KEY_STRING_IS_SOCKET_TRAIN_CENTER_CONFIG = 9010;
    public static final int DATALOADER_KEY_STRING_KEYSERVICE_DOMAINS = 9006;
    public static final int DATALOADER_KEY_STRING_KEY_TOKEN = 9007;
    public static final int DATALOADER_KEY_STRING_MDL_EXTENSION_OPTS = 1500;
    public static final int DATALOADER_KEY_STRING_MDL_TEMP_OPTS = 1502;
    public static final int DATALOADER_KEY_STRING_N80_OPTS = 1511;
    public static final int DATALOADER_KEY_STRING_NETSCHEDULER_CONFIG_STR = 1149;
    public static final int DATALOADER_KEY_STRING_NET_CACHE_DIR = 102;
    public static final int DATALOADER_KEY_STRING_OWN_DNS_HOST = 107;
    public static final int DATALOADER_KEY_STRING_P2P_DOMAINS = 9005;
    public static final int DATALOADER_KEY_STRING_PRECISE_PRELOAD_CONFIG = 2029;
    public static final int DATALOADER_KEY_STRING_SETTINGS_DOMAIN = 9002;
    public static final int DATALOADER_KEY_STRING_SETTINGS_REGION_CN_HOST = 116;
    public static final int DATALOADER_KEY_STRING_SETTINGS_REGION_SG_HOST = 117;
    public static final int DATALOADER_KEY_STRING_SETTINGS_REGION_US_HOST = 118;
    public static final int DATALOADER_KEY_STRING_SET_CUSTON_UA_1 = 1506;
    public static final int DATALOADER_KEY_STRING_SET_CUSTON_UA_2 = 1507;
    public static final int DATALOADER_KEY_STRING_SET_CUSTON_UA_3 = 1508;
    public static final int DATALOADER_KEY_STRING_STO_STRATEGY_CONFIG = 2007;
    public static final int DATALOADER_KEY_STRING_TTQUICHE_OPTS = 1512;
    public static final int DATALOADER_KEY_STRING_UPDATE_CACHE_DIR = 2030;
    public static final int DATALOADER_KEY_STRING_VDP_EXT_DYNAMIC_INFO = 2106;
    public static final int DATALOADER_KEY_STRING_VDP_EXT_GLOBAL_INFO = 2101;
    public static final int DATALOADER_KEY_STRING_VDP_FILE_KEY_REGULAR_EXPRESSION = 12003;
    public static final int DATALOADER_KEY_STR_NOTIFY_NOT_ONLY_NETWORK_ERROR_CODES = 9020;
    public static final int DATALOADER_KEY_STR_SPEED_ENGINE_SETTING = 1173;
    public static final int DATALOADER_KEY_STR_VDP_ABGROUP_ID = 1107;
    public static final int DATALOADER_KEY_STR_VDP_ABTEST_ID = 1106;
    public static final int DATALOADER_PRELOADER_PRIORITY_DEFAULT = 0;
    public static final int DATALOADER_PRELOADER_PRIORITY_HIGH = 100;
    public static final int DATALOADER_PRELOADER_PRIORITY_HIGHEST = 10000;
    public static final int DATALOADER_PRELOADER_PRIORITY_IDLE = 10;
    public static final int DATALOADER_PRELOAD_STRAGETY_ALLOW_PRELOAD_WHEN_PLAY = 0;
    public static final int DATALOADER_PRELOAD_STRAGETY_CENTER = 200;
    public static final int DATALOADER_PRELOAD_STRAGETY_NEW = 100;
    public static final int DATALOADER_PRELOAD_STRAGETY_NOT_ALLOW_PLAYING_KEY_PRELOAD = 1;
    public static final int DATALOADER_PRELOAD_STRAGETY_NOT_ALLOW_PRELOAD_WHEN_PLAY = 2;
    public static final int DATALOADER_PRELOAD_WAIT_LIST_IS_QUEUE = 1;
    public static final int DATALOADER_PRELOAD_WAIT_LIST_IS_STACK = 0;
    public static final int DATALOADER_SPEED_TEST_BY_TIMEINTERNAL_NOTIFY_BY_GENERAL_SPEEDINFO = 1;
    public static final int DATALOADER_SPEED_TEST_BY_TIMEINTERNAL_NOTIFY_BY_TIMEINTERNAL_SPEEDINFO = 2;
    public static final int ERROR_TYPE_FETCHDATA = 3;
    public static final int ERROR_TYPE_FETCHVIDEOMODEL = 1;
    public static final int ERROR_TYPE_FETCH_SUBTITLE_MODEL = 5;
    public static final int ERROR_TYPE_FILEOPERATION = 4;
    public static final int ERROR_TYPE_MODULESTART = 2;
    public static final int ERROR_TYPE_NONE = 0;
    public static final int IsClose = 1;
    public static final int IsPlayTask = 1;
    public static final int IsPreloadTask = 2;
    public static final int IsStart = 0;
    public static final int IsUnknown = 0;
    private static final int MAX_URL_LENGTH = 3096;
    public static final String MDL_PREFIX = "mdl://";
    private static final String PLAYER_CLASS_NAME = "com.ss.ttm.player.TTPlayer";
    public static final String PRELOAD_DEFAULT_SCENE = "default";
    public static final int PRELOAD_PROBETYPE_INTERVAL = 0;
    public static final int PRELOAD_PROBETYPE_PLAYTASKPROGRESS = 1;
    private static final int PRIVATE_MESSAGE_ADD_MEDIA_CENTER = 111;
    private static final int PRIVATE_MESSAGE_ADD_PRIORITY_PRELOAD_TASK = 115;
    private static final int PRIVATE_MESSAGE_FOCUS_MEDIA = 114;
    private static final int PRIVATE_MESSAGE_REMOVE_MEDIA_CENTER = 112;
    private static final int PRIVATE_MESSAGE_REMOVE_MEDIA_LIST_CENTER = 113;
    private static final int PRIVATE_MESSAGE_REMOVE_PRIORITY_PRELOAD_TASK = 116;
    public static final int STRATEGY_INTERACTION_BLOCK_DURATION_NON_PRELOADED = 121;
    public static final int STRATEGY_INTERACTION_BLOCK_DURATION_PRELOADED = 120;
    private static final String TAG = "DataLoaderHelper";
    public static final String monitorName = "videoplayer_mdl_sample";
    private volatile boolean isProxyLibraryLoaded;
    private DataLoaderTaskQueue mAllPlayTasks;
    private DataLoaderTaskQueue mAllPreloadTasks;
    private final HashMap<String, ArrayList<WeakReference<TTVideoEngine>>> mAllUsingEngies;
    private boolean mAudioPreloadFirst;
    private int mBackupLoaderType;
    private ClassLoader mClasssLoader;
    private boolean mCloseLocalServer;
    private AVMDLDataLoaderConfigure mConfigure;
    private Context mContext;
    private int mCurrentAccessType;
    private int mDashAudioPreloadMinSize;
    private int mDashAudioPreloadRatio;
    private DataLoaderHelperAdapter mDataLoaderHelperAdapter;
    private long mDemuxerHandle;
    private boolean mDidConfigMdlV2;
    private int mDisableFilePathCheck;
    private int mEnableBackupIP;
    private int mEnableBufferPreload;
    private int mEnableCenterPreloadProgressCallback;
    private int mEnableCheckHLSProxyVVCtrl;
    private int mEnableCheckPreloadUrls;
    private int mEnableDumpLibMd5;
    private int mEnableFirstNativeMDL;
    private int mEnableHLSProxy;
    private int mEnableHls;
    private int mEnableLibManager;
    private int mEnableLoadMdlv2Fulllib;
    private boolean mEnableMdlProtocol;
    private int mEnableMdlV2;
    private int mEnableNetworkChangedListen;
    private int mEnableNotOnlyNotifyNetError;
    private int mEnableNotifyError;
    private int mEnablePreParseHost;
    private int mEnablePreloadAllTs;
    private int mEnablePreloadFirstTs;
    private int mEnableReportSpeed;
    private int mEnableSetMDLNetStatus;
    private int mEnableSplitPreload;
    private int mEnableStrategyCenterCancelAll;
    private int mEnableVideoModelHitCacheCallback;
    private final ReentrantLock mEngineLock;
    private VideoEventEngineUploader mEngineUploader;
    private Exception mException;
    private DataLoaderTaskQueue mExecuteTasks;
    private int mFloatSize;
    private boolean mForbidNativeMDLForOriUrl;
    private boolean mHLSProxyValid;
    private DataLoaderHeartBeat mHeartBeat;
    private int mHeartBeatInterval;
    private String mInitializeErrorString;
    private int mInitializeState;
    private AVMDLDataLoader mInnerDataLoader;
    private volatile boolean mInnerDataloaderStartComplete;
    private int mInvalidCode;
    private boolean mInvalidMdlProcotol;
    private final DataLoaderListenerWrapper mListener;
    private final ABLockWrapper mLock;
    private int mMdlDataSourceId;
    private int mMdlOldPreloadStrategy;
    private int mMdlPreloadStrategy;
    private long mMdlProtocolHandle;
    private VideoModelCache mModelCache;
    private int mNeedDLLoadP2PLib;
    private boolean mNeedMDLLoadMDLV2Lib;
    private int mNeedSpeedTestByTimeInternal;
    private TTNetworkStateCallback mNetWorkChangeCb;
    private WeakReference<TTNetworkStateCallback> mNetWorkChangeCbr;
    private ArrayList<Integer> mNotifyNetErrors;
    private int mPreloadPreConnect;
    private int mPreloadTaskIgnorePlayerStall;
    private DataLoaderTaskQueue mPreloadTasks;
    private final PreloadUtil mPreloadUtil;
    private volatile LibraryLoaderProxy mProxy;
    private volatile boolean mReportLogEnable;
    private volatile int mState;
    private boolean mSupportHls;
    private TestSpeedListener mTestSpeedListener;
    private String mTtnetParams;
    private String mUpdatePlaySourceId;
    private IVideoEventUploader mUploader;
    private String mVersionInfo;
    private PreloadMediaThread mediaOperateThread;

    /* renamed from: com.ss.ttvideoengine.DataLoaderHelper$1 */
    public class AnonymousClass1 implements IAVMDLLibraryLoader {
        public AnonymousClass1() {
        }

        @Override // com.ss.mediakit.medialoader.IAVMDLLibraryLoader
        public boolean loadLibrary(String str) {
            if (DataLoaderHelper.this.mProxy != null) {
                return DataLoaderHelper.this.mProxy.loadLibrary(str);
            }
            if (DataLoaderHelper.this.mListener == null) {
                return false;
            }
            DataLoaderHelper.this.mListener.loadLibrary(str);
            return false;
        }
    }

    /* renamed from: com.ss.ttvideoengine.DataLoaderHelper$2 */
    public class AnonymousClass2 implements IAVMDLLibraryLoader {
        public AnonymousClass2() {
        }

        @Override // com.ss.mediakit.medialoader.IAVMDLLibraryLoader
        public boolean loadLibrary(String str) {
            return DataLoaderHelper.this.mListener.loadLibrary(str);
        }
    }

    /* renamed from: com.ss.ttvideoengine.DataLoaderHelper$3 */
    public class AnonymousClass3 implements TTNetworkStateCallback {
        public AnonymousClass3() {
        }

        @Override // com.ss.ttvideoengine.TTNetworkStateCallback
        public void onAccessChanged(int i, int i2, int i3) {
            if (i != 0) {
                return;
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(DataLoaderHelper.TAG, "access changed, from: " + i2 + " to: " + i3);
            }
            DataLoaderHelper.this.mCurrentAccessType = i3;
            DataLoaderHelper.this.setIntValue(1000, 1);
            DataLoaderHelper.this.setIntValue(1104, i3);
        }
    }

    /* renamed from: com.ss.ttvideoengine.DataLoaderHelper$4 */
    public class AnonymousClass4 implements AVMDLCopyOperationListener {
        final /* synthetic */ CopyCacheItem val$parameters;

        public AnonymousClass4(CopyCacheItem copyCacheItem) {
            copyCacheItem = copyCacheItem;
        }

        @Override // com.ss.mediakit.medialoader.AVMDLCopyOperationListener
        public void onCopyComplete(boolean z, int i, String str) {
            CopyCacheListener copyCacheListener = copyCacheItem.mListener;
            if (copyCacheListener != null) {
                copyCacheListener.onCopyComplete(z, i, str);
            }
        }

        @Override // com.ss.mediakit.medialoader.AVMDLCopyOperationListener
        public void onFileInfo(AVMDLFileInfo aVMDLFileInfo) {
            if (copyCacheItem.mListener != null) {
                DataLoaderCacheInfo dataLoaderCacheInfo = new DataLoaderCacheInfo();
                dataLoaderCacheInfo.mMediaSize = aVMDLFileInfo.mContentLenght;
                dataLoaderCacheInfo.mCacheSizeFromZero = aVMDLFileInfo.mCacheSize;
                copyCacheItem.mListener.onFileInfo(dataLoaderCacheInfo);
            }
        }
    }

    public class DataLoaderCacheFileInfo {
        public String mLocalFilePath = null;
        public long mMediaSize = 0;
        public long mCacheSizeFromZero = 0;

        public DataLoaderCacheFileInfo() {
        }
    }

    public static class DataLoaderCacheInfo {
        public long mMediaSize = 0;
        public long mCacheSizeFromZero = 0;
        public String mLocalFilePath = null;
        public boolean mIsSizeInfoTrusted = true;

        public String toString() {
            return "DataLoaderCacheInfo{mMediaSize=" + this.mMediaSize + ", mCacheSizeFromZero=" + this.mCacheSizeFromZero + ", mLocalFilePath='" + this.mLocalFilePath + '\'' + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static class DataLoaderTaskItem {
        public PreloaderVidSubtitleItem mVidSubtitleItem;
        public String subtitleCacheKey;
        public String[] subtitleUrls;
        public String mVideoId = null;
        public IVideoModel mResponseData = null;
        public Error mResponseError = null;
        public long mPreloadSize = 0;
        public long mDashVideoPreloadSize = -1;
        public long mDashAudioPreloadSize = -1;
        public long mPreloadMilliSecondOffset = 0;
        public float mPreloadSecond = 0.0f;
        public long mTimePreloadLowerLimitSize = 0;
        public long mTimePreloadUpperLimitSize = 0;
        public int mPriorityLevel = 0;
        public Resolution mSetResolution = Resolution.Undefine;
        public VideoInfoFetcher mFetcher = null;
        public TaskListener mListener = null;
        public PreloaderVidItem mVidItem = null;
        public String mApiString = null;
        public String mGroupId = "";
        public PreloaderVideoModelItem mVideoModelItem = null;
        public PreloaderURLItem mURLItem = null;
        public boolean mDidCanceled = false;
        public PreloadMedia mPreloadMedia = null;
        public String mTag = null;
        public String mSubTag = null;
        public int mPlayIndexGap = -1;
        public List<TrackItem> mTracks = new CopyOnWriteArrayList();
        public List<TrackItem> mPreloadEndTracks = new CopyOnWriteArrayList();

        public class MyFetcherListener implements VideoInfoFetcher.FetcherListener {
            private final WeakReference<DataLoaderTaskItem> mTaskItemRef;

            public MyFetcherListener(DataLoaderTaskItem dataLoaderTaskItem) {
                this.mTaskItemRef = new WeakReference<>(dataLoaderTaskItem);
            }

            @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
            public void onCompletion(VideoModel videoModel, Error error) {
                DataLoaderTaskItem dataLoaderTaskItem = this.mTaskItemRef.get();
                if (dataLoaderTaskItem == null) {
                    return;
                }
                dataLoaderTaskItem.mResponseData = videoModel;
                dataLoaderTaskItem.mResponseError = error;
                TaskListener taskListener = dataLoaderTaskItem.mListener;
                if (taskListener != null) {
                    taskListener.taskFinished(dataLoaderTaskItem);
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
                DataLoaderTaskItem dataLoaderTaskItem = this.mTaskItemRef.get();
                if (dataLoaderTaskItem == null) {
                    return;
                }
                if (i != 0 && i != 10) {
                    dataLoaderTaskItem.mResponseError = new Error(Error.FetchingInfo, Error.VideoInfoStatusInvalid);
                }
                TaskListener taskListener = dataLoaderTaskItem.mListener;
                if (taskListener != null) {
                    taskListener.taskFinished(dataLoaderTaskItem);
                }
            }
        }

        public static class MySmartUrlFetcherListener implements SmartUrlFetcher.Callback {
            private final WeakReference<DataLoaderTaskItem> mTaskItemRef;

            public MySmartUrlFetcherListener(DataLoaderTaskItem dataLoaderTaskItem) {
                this.mTaskItemRef = new WeakReference<>(dataLoaderTaskItem);
            }

            @Override // com.ss.ttvideoengine.source.strategy.SmartUrlFetcher.Callback
            public void onComplete(@NonNull SmartUrlFetcher.RequestParams requestParams, int i, @NonNull SmartUrlFetcher.Result result) {
                DataLoaderTaskItem dataLoaderTaskItem = this.mTaskItemRef.get();
                if (dataLoaderTaskItem == null) {
                    return;
                }
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(DataLoaderHelper.TAG, "fetchSmartUrlInfo success " + result);
                }
                dataLoaderTaskItem.mResponseData = result.videoModel;
                TaskListener taskListener = dataLoaderTaskItem.mListener;
                if (taskListener != null) {
                    taskListener.taskFinished(dataLoaderTaskItem);
                }
            }

            @Override // com.ss.ttvideoengine.source.strategy.SmartUrlFetcher.Callback
            public void onError(@NonNull SmartUrlFetcher.RequestParams requestParams, @NonNull Error error) {
                PreloaderURLItem preloaderURLItem;
                CodecStrategyAdapter codecStrategyAdapter;
                DataLoaderTaskItem dataLoaderTaskItem = this.mTaskItemRef.get();
                if (dataLoaderTaskItem == null || (preloaderURLItem = dataLoaderTaskItem.mURLItem) == null || (codecStrategyAdapter = preloaderURLItem.mAdapter) == null) {
                    return;
                }
                dataLoaderTaskItem.mResponseError = error;
                codecStrategyAdapter.fallbackToDirectUrl();
                TaskListener taskListener = dataLoaderTaskItem.mListener;
                if (taskListener != null) {
                    taskListener.taskFinished(dataLoaderTaskItem);
                }
            }
        }

        public class TrackItem {
            public String mTaskKey = null;
            public String mProxyUrl = null;
            public Resolution mUsingResolution = Resolution.Undefine;
            public String mDecryptionKey = null;
            public VideoInfo mVideoInfo = null;
            public String[] mUrls = null;
            public String[] mUrlExpireTimes = null;
            public String mExternalInfo = null;
            public long mPreloadHeaderSize = 0;
            public long mPreloadOffset = 0;
            public long mPreSize = 0;
            public long mMediaSize = 0;
            public long mCacheSize = 0;
            public String mLocalFilePath = null;
            public String mCustomHeader = null;
            public long mPreloadFooterSize = 0;
            public boolean mIsFooterPreloaded = false;

            public TrackItem() {
            }
        }

        public void _notifyError(int i) {
            if (getCallBackListener() != null) {
                PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(3);
                preLoaderItemCallBackInfo.preloadError = new Error(Error.DataLoaderPreload, i);
                getCallBackListener().preloadItemInfo(preLoaderItemCallBackInfo);
            }
        }

        public TrackItem addTrackItemByKey(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            TrackItem trackItem = getTrackItem(str);
            if (trackItem != null) {
                return trackItem;
            }
            TrackItem trackItem2 = new TrackItem();
            trackItem2.mTaskKey = str;
            this.mTracks.add(trackItem2);
            return trackItem2;
        }

        public IPreLoaderItemCallBackListener getCallBackListener() {
            PreloaderURLItem preloaderURLItem = this.mURLItem;
            if (preloaderURLItem != null && preloaderURLItem.getCallBackListener() != null) {
                return this.mURLItem.getCallBackListener();
            }
            PreloaderVidItem preloaderVidItem = this.mVidItem;
            if (preloaderVidItem != null) {
                return preloaderVidItem.getCallBackListener();
            }
            PreloaderVideoModelItem preloaderVideoModelItem = this.mVideoModelItem;
            if (preloaderVideoModelItem != null) {
                return preloaderVideoModelItem.getCallBackListener();
            }
            PreloadMedia preloadMedia = this.mPreloadMedia;
            if (preloadMedia != null) {
                return preloadMedia.getCallBackListener();
            }
            PreloaderVidSubtitleItem preloaderVidSubtitleItem = this.mVidSubtitleItem;
            if (preloaderVidSubtitleItem != null) {
                return preloaderVidSubtitleItem.getCallBackListener();
            }
            return null;
        }

        public int getNotEndTrackItemCount() {
            return this.mTracks.size() - this.mPreloadEndTracks.size();
        }

        public TrackItem getTrackItem(String str) {
            for (TrackItem trackItem : this.mTracks) {
                if (trackItem.mTaskKey.equals(str)) {
                    return trackItem;
                }
            }
            return null;
        }

        public void removeVidPlaceholderTrack() {
            if (this.mVidItem == null && this.mVidSubtitleItem == null) {
                return;
            }
            try {
                if (this.mTracks.size() == 1) {
                    this.mTracks.remove(0);
                }
            } catch (Exception e) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(e);
                }
            }
        }

        public void setFetchListener() {
            VideoInfoFetcher videoInfoFetcher = this.mFetcher;
            if (videoInfoFetcher != null) {
                videoInfoFetcher.setListener(new MyFetcherListener(this));
            }
        }

        public void setListener(TaskListener taskListener) {
            this.mListener = taskListener;
        }

        public void setUp(String str, Resolution resolution, long j) {
            if (this.mTracks.size() == 0) {
                TrackItem trackItem = new TrackItem();
                trackItem.mTaskKey = str;
                trackItem.mUsingResolution = resolution;
                trackItem.mPreSize = j;
                this.mTracks.add(trackItem);
            } else {
                TTVideoEngineLog.e(DataLoaderHelper.TAG, "[preload] DataLoaderTaskItem setup fail");
            }
            this.mSetResolution = resolution;
            this.mPreloadSize = j;
        }

        public void trackItemPreloadEnd(String str) {
            for (TrackItem trackItem : this.mTracks) {
                if (trackItem.mTaskKey.equals(str)) {
                    if (this.mPreloadEndTracks.contains(trackItem)) {
                        return;
                    }
                    this.mPreloadEndTracks.add(trackItem);
                    return;
                }
            }
        }
    }

    public class DataLoaderTaskLoadProgress {
        public String mVideoId = null;
        public int mTaskType = 0;
        public List<CacheInfo> mCacheInfos = null;
        protected boolean mSeparateAudioVideo = false;

        public class CacheInfo {
            public String mKey = null;
            public long mMediaSize = 0;
            public long mPreloadSize = 0;
            public Resolution mResolution = Resolution.Undefine;
            public List<CacheRange> mCacheRanges = null;
            public String mLocalFilePath = null;
            public Error mError = null;

            public class CacheRange {
                public long mOffset = 0;
                public long mSize = 0;

                public CacheRange() {
                }
            }

            public CacheInfo() {
            }

            public boolean finished() {
                long j = this.mPreloadSize;
                long jMin = j > 0 ? Math.min(j, this.mMediaSize) : this.mMediaSize;
                List<CacheRange> list = this.mCacheRanges;
                CacheRange cacheRange = list != null ? list.get(list.size() - 1) : null;
                return this.mError != null || (cacheRange != null && this.mMediaSize > 0 && cacheRange.mOffset + cacheRange.mSize >= jMin);
            }

            public long getCacheSize() {
                List<CacheRange> list = this.mCacheRanges;
                if (list == null || list.size() <= 0) {
                    return 0L;
                }
                return this.mCacheRanges.get(r0.size() - 1).mSize;
            }

            public void setCacheSize(long j) {
                if (this.mCacheRanges == null) {
                    this.mCacheRanges = new ArrayList();
                }
                if (this.mCacheRanges.size() == 0) {
                    this.mCacheRanges.add(new CacheRange());
                }
                this.mCacheRanges.get(0).mOffset = 0L;
                this.mCacheRanges.get(0).mSize = j;
            }
        }

        public DataLoaderTaskLoadProgress() {
        }

        private CacheInfo getCacheInfo(String str) {
            List<CacheInfo> list;
            if (TextUtils.isEmpty(str) || (list = this.mCacheInfos) == null) {
                return null;
            }
            for (CacheInfo cacheInfo : list) {
                if (cacheInfo.mKey.equals(str)) {
                    return cacheInfo;
                }
            }
            return null;
        }

        public long getTotalCacheSize() {
            long cacheSize = 0;
            if (this.mCacheInfos != null) {
                for (int i = 0; i < this.mCacheInfos.size(); i++) {
                    cacheSize += this.mCacheInfos.get(i).getCacheSize();
                }
            }
            return cacheSize;
        }

        public boolean isCacheEnd() {
            int i;
            boolean z = true;
            if (this.mCacheInfos != null) {
                i = 0;
                for (int i2 = 0; i2 < this.mCacheInfos.size(); i2++) {
                    CacheInfo cacheInfo = this.mCacheInfos.get(i2);
                    if (cacheInfo == null || cacheInfo.finished()) {
                        i++;
                    } else {
                        z = false;
                    }
                }
            } else {
                i = 0;
            }
            return !this.mSeparateAudioVideo ? z || (i >= 1 && this.mTaskType == 1) : z || (i >= 2 && this.mTaskType == 1);
        }

        public boolean isPreloadComplete() {
            if (this.mTaskType != 2) {
                TTVideoEngineLog.d(DataLoaderHelper.TAG, "task is not a preload task");
                return false;
            }
            if (this.mCacheInfos == null) {
                return true;
            }
            for (int i = 0; i < this.mCacheInfos.size(); i++) {
                CacheInfo cacheInfo = this.mCacheInfos.get(i);
                if (cacheInfo != null && !cacheInfo.finished()) {
                    return false;
                }
            }
            return true;
        }

        public void onError(String str, Error error) {
            CacheInfo cacheInfo = getCacheInfo(str);
            if (cacheInfo != null) {
                cacheInfo.mError = error;
            }
        }

        public void setUp(DataLoaderTaskItem dataLoaderTaskItem) {
            this.mVideoId = dataLoaderTaskItem.mVideoId;
            if (this.mCacheInfos == null) {
                this.mCacheInfos = new ArrayList();
            }
            Iterator<DataLoaderTaskItem.TrackItem> it = dataLoaderTaskItem.mTracks.iterator();
            int i = 0;
            int i2 = 0;
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                DataLoaderTaskItem.TrackItem next = it.next();
                CacheInfo cacheInfo = getCacheInfo(next.mTaskKey);
                if (cacheInfo == null) {
                    cacheInfo = new CacheInfo();
                    z = false;
                }
                cacheInfo.mKey = next.mTaskKey;
                cacheInfo.mMediaSize = next.mMediaSize;
                cacheInfo.mResolution = next.mUsingResolution;
                cacheInfo.setCacheSize(next.mCacheSize);
                cacheInfo.mLocalFilePath = next.mLocalFilePath;
                cacheInfo.mPreloadSize = next.mPreSize;
                VideoInfo videoInfo = next.mVideoInfo;
                if (videoInfo != null) {
                    if (videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                        i2++;
                    } else if (next.mVideoInfo.getMediatype() == VideoRef.TYPE_AUDIO) {
                        i++;
                    }
                }
                if (!z) {
                    this.mCacheInfos.add(cacheInfo);
                }
            }
            if (i <= 0 || i2 <= 0) {
                return;
            }
            this.mSeparateAudioVideo = true;
        }
    }

    public class DataLoaderTaskProgressInfo {
        public String mKey = null;
        public String mVideoId = null;
        public String mLocalFilePath = null;
        public long mMediaSize = 0;
        public long mCacheSizeFromZero = 0;
        public Resolution mResolution = Resolution.Undefine;
        public String mDecryptionKey = null;
        public VideoInfo mUsingVideoInfo = null;
        public int mTaskType = 0;

        public DataLoaderTaskProgressInfo() {
        }
    }

    public static class Holder {
        private static DataLoaderHelper instance = new DataLoaderHelper();

        private Holder() {
        }
    }

    public class MyPreloadTaskCallbackListener implements IPreloadTaskCallbackListener {
        private IPreLoaderItemCallBackListener mCallBackListener;

        public MyPreloadTaskCallbackListener(IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener) {
            this.mCallBackListener = iPreLoaderItemCallBackListener;
        }

        @Override // com.bytedance.vcloud.strategy.IPreloadTaskCallbackListener
        public void preloadItemInfo(int i, String str, String str2) {
            int i2;
            if (this.mCallBackListener != null) {
                if (i == 4) {
                    i2 = 3;
                } else {
                    i2 = 5;
                    if (i != 5) {
                        i2 = i == 2 ? 8 : i == 1 ? 7 : i == 6 ? 9 : 2;
                    }
                }
                PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(i2);
                if (!TextUtils.isEmpty(str) && str.contains(",")) {
                    String[] strArrSplit = str.split(",");
                    if (strArrSplit.length >= 3) {
                        long jLongValue = Long.valueOf(strArrSplit[0]).longValue();
                        long jLongValue2 = Long.valueOf(strArrSplit[1]).longValue();
                        String str3 = strArrSplit[2];
                        String str4 = strArrSplit.length >= 4 ? strArrSplit[3] : "";
                        DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = DataLoaderHelper.this.new DataLoaderTaskProgressInfo();
                        preLoaderItemCallBackInfo.preloadDataInfo = dataLoaderTaskProgressInfo;
                        dataLoaderTaskProgressInfo.mKey = str3;
                        dataLoaderTaskProgressInfo.mCacheSizeFromZero = jLongValue;
                        dataLoaderTaskProgressInfo.mMediaSize = jLongValue2;
                        dataLoaderTaskProgressInfo.mLocalFilePath = str4;
                    }
                } else if (i2 == 8) {
                    preLoaderItemCallBackInfo.fileHash = str;
                }
                preLoaderItemCallBackInfo.businessContext = str2;
                this.mCallBackListener.preloadItemInfo(preLoaderItemCallBackInfo);
            }
        }
    }

    public class MySelectBitrateListener implements ISelectBitrateListener {
        private ISelectBitrateCallback mCallback;

        public MySelectBitrateListener(ISelectBitrateCallback iSelectBitrateCallback) {
            this.mCallback = iSelectBitrateCallback;
        }

        @Override // com.bytedance.vcloud.strategy.ISelectBitrateListener
        public String selectBitrateJsonString(String str, int i) {
            Map<String, Integer> mapSelectBitrate;
            ISelectBitrateCallback iSelectBitrateCallback = this.mCallback;
            if (iSelectBitrateCallback == null || (mapSelectBitrate = iSelectBitrateCallback.selectBitrate(i)) == null) {
                return null;
            }
            return new JSONObject(mapSelectBitrate).toString();
        }
    }

    public class MyTaskListener implements TaskListener {
        private final WeakReference<DataLoaderHelper> mDataLoader;

        public MyTaskListener(DataLoaderHelper dataLoaderHelper) {
            this.mDataLoader = new WeakReference<>(dataLoaderHelper);
        }

        @Override // com.ss.ttvideoengine.DataLoaderHelper.TaskListener
        public void taskFinished(DataLoaderTaskItem dataLoaderTaskItem) {
            CodecStrategyAdapter codecStrategyAdapter;
            IVideoInfo iVideoInfoSelectBitrate;
            DataLoaderHelper dataLoaderHelper = this.mDataLoader.get();
            if (dataLoaderHelper == null || dataLoaderTaskItem == null) {
                return;
            }
            dataLoaderTaskItem.removeVidPlaceholderTrack();
            IVideoModel iVideoModel = dataLoaderTaskItem.mResponseData;
            if (iVideoModel != null) {
                PreloaderVidItem preloaderVidItem = dataLoaderTaskItem.mVidItem;
                if (preloaderVidItem.mGearStrategyEnabled == 3 && preloaderVidItem.mResolution == Resolution.Auto && (iVideoInfoSelectBitrate = GearStrategySC.selectBitrate(iVideoModel, 2, preloaderVidItem.mGearStrategyExtraParams, null)) != null) {
                    dataLoaderTaskItem.mVidItem.mResolution = iVideoInfoSelectBitrate.getResolution();
                    dataLoaderTaskItem.mSetResolution = dataLoaderTaskItem.mVidItem.mResolution;
                }
            }
            if (dataLoaderTaskItem.mResponseData != null && dataLoaderTaskItem.getCallBackListener() != null) {
                PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(4);
                preLoaderItemCallBackInfo.fetchVideoModel = (VideoModel) dataLoaderTaskItem.mResponseData;
                dataLoaderTaskItem.getCallBackListener().preloadItemInfo(preLoaderItemCallBackInfo);
                PreloaderVidItem preloaderVidItem2 = dataLoaderTaskItem.mVidItem;
                if (preloaderVidItem2 != null) {
                    dataLoaderTaskItem.mSetResolution = preloaderVidItem2.mResolution;
                }
            }
            PreloaderVidItem preloaderVidItem3 = dataLoaderTaskItem.mVidItem;
            if (preloaderVidItem3 != null && preloaderVidItem3.getFetchEndListener() != null) {
                dataLoaderTaskItem.mVidItem.getFetchEndListener().fetchEnd((VideoModel) dataLoaderTaskItem.mResponseData, dataLoaderTaskItem.mResponseError);
                dataLoaderTaskItem.mSetResolution = dataLoaderTaskItem.mVidItem.mResolution;
            }
            PreloaderURLItem preloaderURLItem = dataLoaderTaskItem.mURLItem;
            if (preloaderURLItem != null && (codecStrategyAdapter = preloaderURLItem.mAdapter) != null && codecStrategyAdapter.isFetchSmartUrl()) {
                dataLoaderTaskItem.mSetResolution = CodecStrategy.SmartUrlVod.findTargetResolution(dataLoaderTaskItem.mResponseData);
                dataLoaderHelper._exectTask(dataLoaderTaskItem);
            }
            PreloaderVidItem preloaderVidItem4 = dataLoaderTaskItem.mVidItem;
            if (preloaderVidItem4 != null) {
                dataLoaderTaskItem.mSetResolution = BestResolution.findDefaultResolution(dataLoaderTaskItem.mResponseData, preloaderVidItem4.mResolution);
            }
            PreloaderVidItem preloaderVidItem5 = dataLoaderTaskItem.mVidItem;
            if (preloaderVidItem5 != null && !preloaderVidItem5.getOnlyFetchVideoModel()) {
                dataLoaderHelper._exectTask(dataLoaderTaskItem);
            }
            if (dataLoaderTaskItem.mResponseError != null) {
                if (dataLoaderHelper.mListener != null) {
                    dataLoaderHelper.mListener.dataLoaderError(dataLoaderTaskItem.mVideoId, 1, dataLoaderTaskItem.mResponseError);
                }
                if (dataLoaderTaskItem.getCallBackListener() != null) {
                    PreLoaderItemCallBackInfo preLoaderItemCallBackInfo2 = new PreLoaderItemCallBackInfo(3);
                    preLoaderItemCallBackInfo2.preloadError = dataLoaderTaskItem.mResponseError;
                    dataLoaderTaskItem.getCallBackListener().preloadItemInfo(preLoaderItemCallBackInfo2);
                }
            }
        }
    }

    public static class PreloadMediaThread {
        private Handler mHandler;
        private HandlerThread mHandlerThread;

        /* renamed from: com.ss.ttvideoengine.DataLoaderHelper$PreloadMediaThread$1 */
        public class AnonymousClass1 extends Handler {
            public AnonymousClass1(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message == null) {
                    return;
                }
                try {
                    Object obj = message.obj;
                    if (!(obj instanceof ArrayList)) {
                        TTVideoEngineLog.d(DataLoaderHelper.TAG, "[preload] obj should instance of ArrayList");
                    }
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList == null) {
                        TTVideoEngineLog.d(DataLoaderHelper.TAG, "[preload] obj should instance of ArrayList");
                        return;
                    }
                    DataLoaderHelper dataLoaderHelper = (DataLoaderHelper) arrayList.get(0);
                    switch (message.what) {
                        case 111:
                            if (arrayList.size() == 3) {
                                PreloadModelMedia preloadModelMedia = (PreloadModelMedia) arrayList.get(1);
                                String str = (String) arrayList.get(2);
                                if (dataLoaderHelper != null) {
                                    dataLoaderHelper._doMl_addMedia(preloadModelMedia, str);
                                    break;
                                }
                            }
                            break;
                        case 112:
                            if (arrayList.size() == 3) {
                                String str2 = (String) arrayList.get(1);
                                String str3 = (String) arrayList.get(2);
                                if (dataLoaderHelper != null) {
                                    dataLoaderHelper._doMl_removeMedia(str2, str3);
                                    break;
                                }
                            }
                            break;
                        case 113:
                            if (arrayList.size() == 3) {
                                String str4 = (String) arrayList.get(1);
                                int iIntValue = ((Integer) arrayList.get(2)).intValue();
                                if (dataLoaderHelper != null) {
                                    dataLoaderHelper._doMl_removeAllMedias(str4, iIntValue);
                                    break;
                                }
                            }
                            break;
                        case 114:
                            if (arrayList.size() == 3) {
                                String str5 = (String) arrayList.get(1);
                                int iIntValue2 = ((Integer) arrayList.get(2)).intValue();
                                if (dataLoaderHelper != null) {
                                    StrategyHelper.helper().getCenter().focusMedia(str5, iIntValue2);
                                    break;
                                }
                            }
                            break;
                        case 115:
                            if (arrayList.size() == 2) {
                                PreloadModelMedia preloadModelMedia2 = (PreloadModelMedia) arrayList.get(1);
                                if (dataLoaderHelper != null) {
                                    dataLoaderHelper._doMl_addPriorityTask(preloadModelMedia2);
                                    break;
                                }
                            }
                            break;
                        case 116:
                            if (arrayList.size() == 2) {
                                String str6 = (String) arrayList.get(1);
                                if (dataLoaderHelper != null) {
                                    dataLoaderHelper._doMl_removePriorityTask(str6);
                                    break;
                                }
                            }
                            break;
                    }
                } catch (Throwable th) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                        TTVideoEngineLog.d(th);
                    }
                }
            }
        }

        public PreloadMediaThread() {
            try {
                HandlerThread handlerThread = new HandlerThread("vclould.engine.preload.media");
                this.mHandlerThread = handlerThread;
                handlerThread.start();
                this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.ss.ttvideoengine.DataLoaderHelper.PreloadMediaThread.1
                    public AnonymousClass1(Looper looper) {
                        super(looper);
                    }

                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        if (message == null) {
                            return;
                        }
                        try {
                            Object obj = message.obj;
                            if (!(obj instanceof ArrayList)) {
                                TTVideoEngineLog.d(DataLoaderHelper.TAG, "[preload] obj should instance of ArrayList");
                            }
                            ArrayList arrayList = (ArrayList) obj;
                            if (arrayList == null) {
                                TTVideoEngineLog.d(DataLoaderHelper.TAG, "[preload] obj should instance of ArrayList");
                                return;
                            }
                            DataLoaderHelper dataLoaderHelper = (DataLoaderHelper) arrayList.get(0);
                            switch (message.what) {
                                case 111:
                                    if (arrayList.size() == 3) {
                                        PreloadModelMedia preloadModelMedia = (PreloadModelMedia) arrayList.get(1);
                                        String str = (String) arrayList.get(2);
                                        if (dataLoaderHelper != null) {
                                            dataLoaderHelper._doMl_addMedia(preloadModelMedia, str);
                                            break;
                                        }
                                    }
                                    break;
                                case 112:
                                    if (arrayList.size() == 3) {
                                        String str2 = (String) arrayList.get(1);
                                        String str3 = (String) arrayList.get(2);
                                        if (dataLoaderHelper != null) {
                                            dataLoaderHelper._doMl_removeMedia(str2, str3);
                                            break;
                                        }
                                    }
                                    break;
                                case 113:
                                    if (arrayList.size() == 3) {
                                        String str4 = (String) arrayList.get(1);
                                        int iIntValue = ((Integer) arrayList.get(2)).intValue();
                                        if (dataLoaderHelper != null) {
                                            dataLoaderHelper._doMl_removeAllMedias(str4, iIntValue);
                                            break;
                                        }
                                    }
                                    break;
                                case 114:
                                    if (arrayList.size() == 3) {
                                        String str5 = (String) arrayList.get(1);
                                        int iIntValue2 = ((Integer) arrayList.get(2)).intValue();
                                        if (dataLoaderHelper != null) {
                                            StrategyHelper.helper().getCenter().focusMedia(str5, iIntValue2);
                                            break;
                                        }
                                    }
                                    break;
                                case 115:
                                    if (arrayList.size() == 2) {
                                        PreloadModelMedia preloadModelMedia2 = (PreloadModelMedia) arrayList.get(1);
                                        if (dataLoaderHelper != null) {
                                            dataLoaderHelper._doMl_addPriorityTask(preloadModelMedia2);
                                            break;
                                        }
                                    }
                                    break;
                                case 116:
                                    if (arrayList.size() == 2) {
                                        String str6 = (String) arrayList.get(1);
                                        if (dataLoaderHelper != null) {
                                            dataLoaderHelper._doMl_removePriorityTask(str6);
                                            break;
                                        }
                                    }
                                    break;
                            }
                        } catch (Throwable th) {
                            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                                TTVideoEngineLog.d(th);
                            }
                        }
                    }
                };
            } catch (Throwable th) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(th);
                }
                this.mHandlerThread = null;
                this.mHandler = null;
            }
        }

        public void postMessage(ArrayList<Object> arrayList, int i) {
            if (this.mHandler == null || this.mHandlerThread == null) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.obj = arrayList;
            this.mHandler.sendMessage(messageObtain);
        }
    }

    public interface TaskListener {
        void taskFinished(DataLoaderTaskItem dataLoaderTaskItem);
    }

    public static class VidSubtitleListener implements TaskListener {
        private VidSubtitleListener() {
        }

        @Override // com.ss.ttvideoengine.DataLoaderHelper.TaskListener
        public void taskFinished(DataLoaderTaskItem dataLoaderTaskItem) {
            DataLoaderHelper dataLoader;
            if (dataLoaderTaskItem == null || (dataLoader = DataLoaderHelper.getDataLoader()) == null) {
                return;
            }
            dataLoader._exectTask(dataLoaderTaskItem);
        }

        public /* synthetic */ VidSubtitleListener(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public /* synthetic */ DataLoaderHelper(AnonymousClass1 anonymousClass1) {
        this();
    }

    private String[] _addP2pFlag(boolean z, String[] strArr) {
        if (!z) {
            return strArr;
        }
        for (int i = 0; i < strArr.length; i++) {
            if (!TextUtils.isEmpty(strArr[i])) {
                strArr[i] = TTHelper.appendQueryString(strArr[i], "p2p=0");
            }
        }
        return strArr;
    }

    private void _addTask(String str, String str2, long j, PreloaderVidItem preloaderVidItem, PreloaderVideoModelItem preloaderVideoModelItem, PreloaderURLItem preloaderURLItem) {
        _addTask(str, str2, j, preloaderVidItem, preloaderVideoModelItem, preloaderURLItem, null);
    }

    private String _apiStringForVid(PreloaderVidItem preloaderVidItem) {
        if (preloaderVidItem == null) {
            return null;
        }
        return new FetcherApiHelper(preloaderVidItem.getAuthorization(), preloaderVidItem.mApiVersion, preloaderVidItem.mDashEnable, preloaderVidItem.mHlsEnable, preloaderVidItem.mEncryptEnable, preloaderVidItem.mCodecType).getAPIString();
    }

    private void _cacheEndNotifyEngine(DataLoaderTaskItem dataLoaderTaskItem, String str) {
        ArrayList<DataLoaderTaskItem> array = this.mAllPlayTasks.toArray();
        for (int i = 0; i < array.size(); i++) {
            DataLoaderTaskItem dataLoaderTaskItem2 = array.get(i);
            if (!TextUtils.isEmpty(dataLoaderTaskItem2.mVideoId) && !TextUtils.isEmpty(dataLoaderTaskItem.mVideoId) && dataLoaderTaskItem2.mVideoId.equals(dataLoaderTaskItem.mVideoId)) {
                return;
            }
        }
        this.mLock.lock(ABLock.TYPE_VOID);
        this.mPreloadUtil.notifyCacheEnd(dataLoaderTaskItem.mVideoId);
        this.mLock.unlock(ABLock.TYPE_VOID);
        ArrayList<WeakReference<TTVideoEngine>> arrayList_getEnginesByRawKey = _getEnginesByRawKey(str);
        if (arrayList_getEnginesByRawKey == null || arrayList_getEnginesByRawKey.size() == 0) {
            return;
        }
        for (int i2 = 0; i2 < arrayList_getEnginesByRawKey.size(); i2++) {
            WeakReference<TTVideoEngine> weakReference = arrayList_getEnginesByRawKey.get(i2);
            if (weakReference.get() != null) {
                weakReference.get().notifyCacheEnd();
            }
        }
    }

    private String _constructEnginePortaint(Map<String, Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enable_engineportaint", this.mConfigure.mEnableEnginePortrait);
            for (String str : map.keySet()) {
                jSONObject.put(str, map.get(str));
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            if (!TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                return "";
            }
            TTVideoEngineLog.d(e);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void _doMl_addMedia(com.ss.ttvideoengine.preload.PreloadModelMedia r11, java.lang.String r12) {
        /*
            r10 = this;
            if (r11 == 0) goto L88
            com.ss.ttvideoengine.strategrycenter.ISelectBitrateCallback r0 = r11.getSelectCallback()
            r1 = 0
            if (r0 == 0) goto L14
            com.ss.ttvideoengine.DataLoaderHelper$MySelectBitrateListener r0 = new com.ss.ttvideoengine.DataLoaderHelper$MySelectBitrateListener
            com.ss.ttvideoengine.strategrycenter.ISelectBitrateCallback r2 = r11.getSelectCallback()
            r0.<init>(r2)
            r5 = r0
            goto L15
        L14:
            r5 = r1
        L15:
            com.ss.ttvideoengine.IPreLoaderItemCallBackListener r0 = r11.getCallBackListener()
            if (r0 == 0) goto L24
            com.ss.ttvideoengine.DataLoaderHelper$MyPreloadTaskCallbackListener r1 = new com.ss.ttvideoengine.DataLoaderHelper$MyPreloadTaskCallbackListener
            com.ss.ttvideoengine.IPreLoaderItemCallBackListener r0 = r11.getCallBackListener()
            r1.<init>(r0)
        L24:
            r6 = r1
            com.ss.ttvideoengine.model.IVideoModel r0 = r11.mVideoModel
            java.lang.String r0 = r0.toMediaInfoJsonString()
            boolean r1 = r11.isNeedConvertStrategyInfo()
            if (r1 == 0) goto L3d
            java.lang.String r1 = r11.toStrategyInfo()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L3d
            r4 = r1
            goto L3e
        L3d:
            r4 = r0
        L3e:
            int r0 = r10.mEnableCheckPreloadUrls
            r1 = 1
            if (r0 != r1) goto L79
            com.ss.ttvideoengine.model.IVideoModel r0 = r11.mVideoModel
            if (r0 == 0) goto L79
            java.util.List r0 = r0.getVideoInfoList()
            if (r0 == 0) goto L79
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L79
            java.util.Iterator r0 = r0.iterator()
        L57:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L79
            java.lang.Object r1 = r0.next()
            com.ss.ttvideoengine.model.VideoInfo r1 = (com.ss.ttvideoengine.model.VideoInfo) r1
            r2 = 16
            java.lang.String[] r1 = r1.getValueStrArr(r2)
            int r2 = r1.length
            r3 = 0
        L6b:
            if (r3 >= r2) goto L57
            r7 = r1[r3]
            boolean r7 = r10._supportProxy(r7)
            if (r7 != 0) goto L76
            goto L88
        L76:
            int r3 = r3 + 1
            goto L6b
        L79:
            com.ss.ttvideoengine.strategrycenter.StrategyHelper r0 = com.ss.ttvideoengine.strategrycenter.StrategyHelper.helper()
            com.bytedance.vcloud.strategy.StrategyCenter r3 = r0.getCenter()
            boolean r8 = r11.isLast
            r9 = 0
            r7 = r12
            r3.addMedia(r4, r5, r6, r7, r8, r9)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper._doMl_addMedia(com.ss.ttvideoengine.preload.PreloadModelMedia, java.lang.String):void");
    }

    public void _doMl_addPriorityTask(PreloadModelMedia preloadModelMedia) {
        StrategyHelper.helper().getCenter().addPriorityTask(preloadModelMedia.toStrategyInfo(), preloadModelMedia.getSelectCallback() != null ? new MySelectBitrateListener(preloadModelMedia.getSelectCallback()) : null, preloadModelMedia.getCallBackListener() != null ? new MyPreloadTaskCallbackListener(preloadModelMedia.getCallBackListener()) : null);
    }

    public void _doMl_removeAllMedias(String str, int i) {
        StrategyHelper.helper().getCenter().removeAllMedia(str, i);
    }

    public void _doMl_removeMedia(String str, String str2) {
        StrategyHelper.helper().getCenter().removeMedia(str, str2);
    }

    public void _doMl_removePriorityTask(String str) {
        StrategyHelper.helper().getCenter().removePriorityTask(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.ss.ttvideoengine.utils.Error _errorWithCode(int r6, long r7, java.lang.String r9) {
        /*
            r5 = this;
            r0 = -5000(0xffffffffffffec78, float:NaN)
            if (r6 == r0) goto L42
            r0 = -4000(0xfffffffffffff060, float:NaN)
            if (r6 == r0) goto L3f
            r0 = -2000(0xfffffffffffff830, float:NaN)
            if (r6 == r0) goto L3c
            r0 = -3001(0xfffffffffffff447, float:NaN)
            if (r6 == r0) goto L37
            r0 = -3000(0xfffffffffffff448, float:NaN)
            if (r6 == r0) goto L24
            switch(r6) {
                case -1002: goto L21;
                case -1001: goto L1e;
                case -1000: goto L1b;
                default: goto L17;
            }
        L17:
            java.lang.String r0 = "task fail. reply task error."
        L19:
            r1 = r6
            goto L47
        L1b:
            java.lang.String r0 = "create preload task fail."
            goto L19
        L1e:
            java.lang.String r0 = "add the same key task."
            goto L19
        L21:
            java.lang.String r0 = "Waiting for too many tasks, > 20"
            goto L19
        L24:
            android.content.Context r0 = r5.mContext
            boolean r0 = com.ss.ttvideoengine.net.NetUtils.isNetAvailable(r0)
            if (r0 != 0) goto L2f
            r0 = -9960(0xffffffffffffd918, float:NaN)
            goto L31
        L2f:
            r0 = -9945(0xffffffffffffd927, float:NaN)
        L31:
            java.lang.String r1 = "url invalid. response status code >= 400"
        L33:
            r4 = r1
            r1 = r0
            r0 = r4
            goto L47
        L37:
            r0 = -9944(0xffffffffffffd928, float:NaN)
            java.lang.String r1 = "server invalid. response status code >= 500"
            goto L33
        L3c:
            java.lang.String r0 = "media data content length invalid"
            goto L19
        L3f:
            java.lang.String r0 = "request invalid."
            goto L19
        L42:
            r0 = -9948(0xffffffffffffd924, float:NaN)
            java.lang.String r1 = "write file fail."
            goto L33
        L47:
            r2 = 3
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 != 0) goto L50
            java.lang.String r7 = "kTTVideoErrorDomainDownload"
            goto L52
        L50:
            java.lang.String r7 = "kTTVideoErrorDomainDataLoaderPreload"
        L52:
            com.ss.ttvideoengine.utils.Error r8 = new com.ss.ttvideoengine.utils.Error
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "key = "
            r2.append(r3)
            r2.append(r9)
            java.lang.String r9 = ", reason = "
            r2.append(r9)
            r2.append(r0)
            java.lang.String r9 = r2.toString()
            r8.<init>(r7, r1, r6, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper._errorWithCode(int, long, java.lang.String):com.ss.ttvideoengine.utils.Error");
    }

    /* JADX WARN: Removed duplicated region for block: B:412:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x057f A[PHI: r3 r6 r11 r13
  0x057f: PHI (r3v8 com.ss.ttvideoengine.DataLoaderHelper) = 
  (r3v7 com.ss.ttvideoengine.DataLoaderHelper)
  (r3v7 com.ss.ttvideoengine.DataLoaderHelper)
  (r3v10 com.ss.ttvideoengine.DataLoaderHelper)
 binds: [B:588:0x0596, B:590:0x05a2, B:585:0x057b] A[DONT_GENERATE, DONT_INLINE]
  0x057f: PHI (r6v4 java.lang.String) = (r6v3 java.lang.String), (r6v3 java.lang.String), (r6v6 java.lang.String) binds: [B:588:0x0596, B:590:0x05a2, B:585:0x057b] A[DONT_GENERATE, DONT_INLINE]
  0x057f: PHI (r11v3 com.ss.ttvideoengine.DataLoaderHelper$DataLoaderTaskItem) = 
  (r11v2 com.ss.ttvideoengine.DataLoaderHelper$DataLoaderTaskItem)
  (r11v2 com.ss.ttvideoengine.DataLoaderHelper$DataLoaderTaskItem)
  (r11v5 com.ss.ttvideoengine.DataLoaderHelper$DataLoaderTaskItem)
 binds: [B:588:0x0596, B:590:0x05a2, B:585:0x057b] A[DONT_GENERATE, DONT_INLINE]
  0x057f: PHI (r13v2 java.util.ArrayList) = (r13v0 java.util.ArrayList), (r13v0 java.util.ArrayList), (r13v4 java.util.ArrayList) binds: [B:588:0x0596, B:590:0x05a2, B:585:0x057b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x06c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:658:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x073f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void _exectTask(com.ss.ttvideoengine.DataLoaderHelper.DataLoaderTaskItem r54) {
        /*
            Method dump skipped, instructions count: 2192
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper._exectTask(com.ss.ttvideoengine.DataLoaderHelper$DataLoaderTaskItem):void");
    }

    @Nullable
    private ArrayList<WeakReference<TTVideoEngine>> _getEnginesByRawKey(String str) {
        ArrayList<WeakReference<TTVideoEngine>> arrayList = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            this.mEngineLock.lock();
            ArrayList<WeakReference<TTVideoEngine>> arrayList2 = this.mAllUsingEngies.get(str);
            if (arrayList2 != null) {
                arrayList = new ArrayList<>();
                arrayList.addAll(arrayList2);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(TAG, "get engine ref,rawKey = " + str + " engine ref count: " + arrayList.size());
                }
            }
            return arrayList;
        } finally {
            this.mEngineLock.unlock();
        }
    }

    private void _ml_addMedia(PreloadModelMedia preloadModelMedia, String str) {
        if (preloadModelMedia != null) {
            if (this.mediaOperateThread == null) {
                _doMl_addMedia(preloadModelMedia, str);
                return;
            }
            ArrayList<Object> arrayList = new ArrayList<>();
            arrayList.add(this);
            arrayList.add(preloadModelMedia);
            arrayList.add(str);
            this.mediaOperateThread.postMessage(arrayList, 111);
        }
    }

    private void _ml_removeAllMedias(String str, int i) {
        if (this.mediaOperateThread == null) {
            _doMl_removeAllMedias(str, i);
            return;
        }
        ArrayList<Object> arrayList = new ArrayList<>();
        arrayList.add(this);
        arrayList.add(str);
        arrayList.add(Integer.valueOf(i));
        this.mediaOperateThread.postMessage(arrayList, 113);
    }

    private void _ml_removeMedia(String str, String str2) {
        if (this.mediaOperateThread == null) {
            _doMl_removeMedia(str, str2);
            return;
        }
        ArrayList<Object> arrayList = new ArrayList<>();
        arrayList.add(this);
        arrayList.add(str);
        arrayList.add(str2);
        this.mediaOperateThread.postMessage(arrayList, 112);
    }

    private void _notifyPreloadCancel(DataLoaderTaskItem dataLoaderTaskItem) {
        if (dataLoaderTaskItem == null || dataLoaderTaskItem.mDidCanceled) {
            return;
        }
        dataLoaderTaskItem.mDidCanceled = true;
        if (dataLoaderTaskItem.getCallBackListener() != null) {
            dataLoaderTaskItem.getCallBackListener().preloadItemInfo(new PreLoaderItemCallBackInfo(5));
        }
    }

    private JSONObject _onHeartBeatFire(JSONObject jSONObject) throws JSONException {
        try {
            long playWastDataSize = VideoInfoCollector.getInstance().getPlayWastDataSize();
            if (playWastDataSize > 0) {
                jSONObject.put("_play_waste_data", playWastDataSize);
            }
            long playConsumedSize = VideoInfoCollector.getInstance().getPlayConsumedSize();
            if (playConsumedSize > 0) {
                jSONObject.put("_play_consumed_data", playConsumedSize);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0078 A[PHI: r5
  0x0078: PHI (r5v14 java.lang.String) = (r5v12 java.lang.String), (r5v19 java.lang.String) binds: [B:110:0x0098, B:92:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void _prepareUrlInfo(com.ss.ttvideoengine.model.VideoInfo r10, com.ss.ttvideoengine.DataLoaderHelper.DataLoaderTaskItem r11) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper._prepareUrlInfo(com.ss.ttvideoengine.model.VideoInfo, com.ss.ttvideoengine.DataLoaderHelper$DataLoaderTaskItem):void");
    }

    public static DataLoaderCacheInfo _processCacheInfo(String str) {
        DataLoaderCacheInfo dataLoaderCacheInfo = null;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length >= 4) {
            dataLoaderCacheInfo = new DataLoaderCacheInfo();
            dataLoaderCacheInfo.mLocalFilePath = strArrSplit[3];
            if (!TextUtils.isEmpty(strArrSplit[0])) {
                dataLoaderCacheInfo.mCacheSizeFromZero = Long.valueOf(strArrSplit[0]).longValue();
            }
            if (!TextUtils.isEmpty(strArrSplit[1])) {
                dataLoaderCacheInfo.mMediaSize = Long.valueOf(strArrSplit[1]).longValue();
            }
        }
        return dataLoaderCacheInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:272:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x01b1 A[Catch: Exception -> 0x0172, TryCatch #1 {Exception -> 0x0172, blocks: (B:186:0x0020, B:197:0x0063, B:200:0x006e, B:238:0x0131, B:244:0x0145, B:246:0x014b, B:250:0x0153, B:252:0x0159, B:256:0x0178, B:270:0x01a7, B:274:0x01b3, B:276:0x01bd, B:277:0x01c2, B:281:0x01cc, B:284:0x01d7, B:286:0x01db, B:288:0x01e1, B:292:0x01fa, B:293:0x020c, B:295:0x0210, B:296:0x0213, B:299:0x0222, B:301:0x0228, B:304:0x022f, B:306:0x0235, B:308:0x023e, B:310:0x0253, B:312:0x025f, B:314:0x0265, B:315:0x0279, B:316:0x027c, B:319:0x02a9, B:321:0x02c1, B:322:0x02d9, B:324:0x02dd, B:326:0x02e8, B:273:0x01b1, B:259:0x0182, B:267:0x0196, B:262:0x0189, B:231:0x010a, B:237:0x012f), top: B:333:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x01bd A[Catch: Exception -> 0x0172, TryCatch #1 {Exception -> 0x0172, blocks: (B:186:0x0020, B:197:0x0063, B:200:0x006e, B:238:0x0131, B:244:0x0145, B:246:0x014b, B:250:0x0153, B:252:0x0159, B:256:0x0178, B:270:0x01a7, B:274:0x01b3, B:276:0x01bd, B:277:0x01c2, B:281:0x01cc, B:284:0x01d7, B:286:0x01db, B:288:0x01e1, B:292:0x01fa, B:293:0x020c, B:295:0x0210, B:296:0x0213, B:299:0x0222, B:301:0x0228, B:304:0x022f, B:306:0x0235, B:308:0x023e, B:310:0x0253, B:312:0x025f, B:314:0x0265, B:315:0x0279, B:316:0x027c, B:319:0x02a9, B:321:0x02c1, B:322:0x02d9, B:324:0x02dd, B:326:0x02e8, B:273:0x01b1, B:259:0x0182, B:267:0x0196, B:262:0x0189, B:231:0x010a, B:237:0x012f), top: B:333:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0210 A[Catch: Exception -> 0x0172, TryCatch #1 {Exception -> 0x0172, blocks: (B:186:0x0020, B:197:0x0063, B:200:0x006e, B:238:0x0131, B:244:0x0145, B:246:0x014b, B:250:0x0153, B:252:0x0159, B:256:0x0178, B:270:0x01a7, B:274:0x01b3, B:276:0x01bd, B:277:0x01c2, B:281:0x01cc, B:284:0x01d7, B:286:0x01db, B:288:0x01e1, B:292:0x01fa, B:293:0x020c, B:295:0x0210, B:296:0x0213, B:299:0x0222, B:301:0x0228, B:304:0x022f, B:306:0x0235, B:308:0x023e, B:310:0x0253, B:312:0x025f, B:314:0x0265, B:315:0x0279, B:316:0x027c, B:319:0x02a9, B:321:0x02c1, B:322:0x02d9, B:324:0x02dd, B:326:0x02e8, B:273:0x01b1, B:259:0x0182, B:267:0x0196, B:262:0x0189, B:231:0x010a, B:237:0x012f), top: B:333:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x023e A[Catch: Exception -> 0x0172, TryCatch #1 {Exception -> 0x0172, blocks: (B:186:0x0020, B:197:0x0063, B:200:0x006e, B:238:0x0131, B:244:0x0145, B:246:0x014b, B:250:0x0153, B:252:0x0159, B:256:0x0178, B:270:0x01a7, B:274:0x01b3, B:276:0x01bd, B:277:0x01c2, B:281:0x01cc, B:284:0x01d7, B:286:0x01db, B:288:0x01e1, B:292:0x01fa, B:293:0x020c, B:295:0x0210, B:296:0x0213, B:299:0x0222, B:301:0x0228, B:304:0x022f, B:306:0x0235, B:308:0x023e, B:310:0x0253, B:312:0x025f, B:314:0x0265, B:315:0x0279, B:316:0x027c, B:319:0x02a9, B:321:0x02c1, B:322:0x02d9, B:324:0x02dd, B:326:0x02e8, B:273:0x01b1, B:259:0x0182, B:267:0x0196, B:262:0x0189, B:231:0x010a, B:237:0x012f), top: B:333:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x025f A[Catch: Exception -> 0x0172, TryCatch #1 {Exception -> 0x0172, blocks: (B:186:0x0020, B:197:0x0063, B:200:0x006e, B:238:0x0131, B:244:0x0145, B:246:0x014b, B:250:0x0153, B:252:0x0159, B:256:0x0178, B:270:0x01a7, B:274:0x01b3, B:276:0x01bd, B:277:0x01c2, B:281:0x01cc, B:284:0x01d7, B:286:0x01db, B:288:0x01e1, B:292:0x01fa, B:293:0x020c, B:295:0x0210, B:296:0x0213, B:299:0x0222, B:301:0x0228, B:304:0x022f, B:306:0x0235, B:308:0x023e, B:310:0x0253, B:312:0x025f, B:314:0x0265, B:315:0x0279, B:316:0x027c, B:319:0x02a9, B:321:0x02c1, B:322:0x02d9, B:324:0x02dd, B:326:0x02e8, B:273:0x01b1, B:259:0x0182, B:267:0x0196, B:262:0x0189, B:231:0x010a, B:237:0x012f), top: B:333:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x02c1 A[Catch: Exception -> 0x0172, TryCatch #1 {Exception -> 0x0172, blocks: (B:186:0x0020, B:197:0x0063, B:200:0x006e, B:238:0x0131, B:244:0x0145, B:246:0x014b, B:250:0x0153, B:252:0x0159, B:256:0x0178, B:270:0x01a7, B:274:0x01b3, B:276:0x01bd, B:277:0x01c2, B:281:0x01cc, B:284:0x01d7, B:286:0x01db, B:288:0x01e1, B:292:0x01fa, B:293:0x020c, B:295:0x0210, B:296:0x0213, B:299:0x0222, B:301:0x0228, B:304:0x022f, B:306:0x0235, B:308:0x023e, B:310:0x0253, B:312:0x025f, B:314:0x0265, B:315:0x0279, B:316:0x027c, B:319:0x02a9, B:321:0x02c1, B:322:0x02d9, B:324:0x02dd, B:326:0x02e8, B:273:0x01b1, B:259:0x0182, B:267:0x0196, B:262:0x0189, B:231:0x010a, B:237:0x012f), top: B:333:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x02dd A[Catch: Exception -> 0x0172, TryCatch #1 {Exception -> 0x0172, blocks: (B:186:0x0020, B:197:0x0063, B:200:0x006e, B:238:0x0131, B:244:0x0145, B:246:0x014b, B:250:0x0153, B:252:0x0159, B:256:0x0178, B:270:0x01a7, B:274:0x01b3, B:276:0x01bd, B:277:0x01c2, B:281:0x01cc, B:284:0x01d7, B:286:0x01db, B:288:0x01e1, B:292:0x01fa, B:293:0x020c, B:295:0x0210, B:296:0x0213, B:299:0x0222, B:301:0x0228, B:304:0x022f, B:306:0x0235, B:308:0x023e, B:310:0x0253, B:312:0x025f, B:314:0x0265, B:315:0x0279, B:316:0x027c, B:319:0x02a9, B:321:0x02c1, B:322:0x02d9, B:324:0x02dd, B:326:0x02e8, B:273:0x01b1, B:259:0x0182, B:267:0x0196, B:262:0x0189, B:231:0x010a, B:237:0x012f), top: B:333:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:344:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void _progressInfoString(com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 781
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper._progressInfoString(com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo, boolean):void");
    }

    private String[] _removeRepeatUrls(String[] strArr) {
        if (strArr == null || strArr.length <= 1) {
            return strArr;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(strArr[0]);
        for (int i = 1; i < strArr.length; i++) {
            String str = strArr[i];
            Boolean bool = Boolean.TRUE;
            int size = arrayList.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                if (((String) arrayList.get(size)).equals(str)) {
                    bool = Boolean.FALSE;
                    break;
                }
                size--;
            }
            if (bool.booleanValue()) {
                arrayList.add(str);
            }
        }
        String[] strArr2 = new String[arrayList.size()];
        arrayList.toArray(strArr2);
        return strArr2;
    }

    private void _startExecuteTask() {
        CodecStrategyAdapter codecStrategyAdapter;
        if (this.mInnerDataLoader == null) {
            TTVideoEngineLog.e(TAG, "[preload] need load mdl first.");
            return;
        }
        DataLoaderTaskItem dataLoaderTaskItemBackItem = this.mPreloadTasks.backItem();
        if (dataLoaderTaskItemBackItem != null && this.mExecuteTasks.enqueueItem(dataLoaderTaskItemBackItem)) {
            this.mPreloadTasks.popBackItem();
            PreloaderURLItem preloaderURLItem = dataLoaderTaskItemBackItem.mURLItem;
            if (preloaderURLItem != null && (codecStrategyAdapter = preloaderURLItem.mAdapter) != null && codecStrategyAdapter.isFetchSmartUrl()) {
                _startFetchSmartUrlInfo(dataLoaderTaskItemBackItem);
                return;
            }
            if (dataLoaderTaskItemBackItem.mVidSubtitleItem != null) {
                _startFetchVidSubtitleInfo(dataLoaderTaskItemBackItem);
            } else if (dataLoaderTaskItemBackItem.mResponseData == null && dataLoaderTaskItemBackItem.mURLItem == null) {
                _startFetchVideoInfo(dataLoaderTaskItemBackItem);
            } else {
                _exectTask(dataLoaderTaskItemBackItem);
            }
        }
    }

    private void _startFetchSmartUrlInfo(DataLoaderTaskItem dataLoaderTaskItem) {
        CodecStrategyAdapter codecStrategyAdapter;
        PreloaderURLItem preloaderURLItem = dataLoaderTaskItem.mURLItem;
        if (preloaderURLItem == null || (codecStrategyAdapter = preloaderURLItem.mAdapter) == null) {
            return;
        }
        codecStrategyAdapter.fetchSmartUrlInfo(new DataLoaderTaskItem.MySmartUrlFetcherListener(dataLoaderTaskItem));
    }

    private void _startFetchVidSubtitleInfo(DataLoaderTaskItem dataLoaderTaskItem) {
        PreloaderVidSubtitleItem preloaderVidSubtitleItem = dataLoaderTaskItem.mVidSubtitleItem;
        if (preloaderVidSubtitleItem == null) {
            return;
        }
        preloaderVidSubtitleItem.start(dataLoaderTaskItem);
    }

    private void _startFetchVideoInfo(DataLoaderTaskItem dataLoaderTaskItem) {
        VideoModelCache.VideoModelCacheInfo videoModelCacheInfo;
        IVideoInfo iVideoInfoSelectBitrate;
        String str_apiStringForVid = _apiStringForVid(dataLoaderTaskItem.mVidItem);
        if (TextUtils.isEmpty(str_apiStringForVid)) {
            TTVideoEngineLog.d(TAG, "apiString is null");
            return;
        }
        dataLoaderTaskItem.mApiString = TTVideoEngineUtils.BuildHttpsApi(str_apiStringForVid);
        String authorization = dataLoaderTaskItem.mVidItem.getAuthorization();
        String strBuildHttpsApi = TTVideoEngineUtils.BuildHttpsApi(str_apiStringForVid);
        synchronized (PreloaderVidItem.class) {
            videoModelCacheInfo = this.mModelCache.get(dataLoaderTaskItem.mVideoId, strBuildHttpsApi);
        }
        if (videoModelCacheInfo == null || videoModelCacheInfo.isExpired) {
            if (dataLoaderTaskItem.mVidItem != null) {
                dataLoaderTaskItem.mFetcher = new VideoInfoFetcher(this.mContext, dataLoaderTaskItem.mVidItem.getNetClient());
                dataLoaderTaskItem.setFetchListener();
                dataLoaderTaskItem.mFetcher.setResolutionMap(dataLoaderTaskItem.mVidItem.mResolutionMap);
                dataLoaderTaskItem.mFetcher.setVideoID(dataLoaderTaskItem.mVidItem.mVideoId);
                dataLoaderTaskItem.mFetcher.setUseVideoModelCache(true);
                VideoInfoFetcher videoInfoFetcher = dataLoaderTaskItem.mFetcher;
                int i = dataLoaderTaskItem.mVidItem.mApiVersion;
                if (i == 2 || i == 4) {
                    authorization = null;
                }
                videoInfoFetcher.fetchInfo(strBuildHttpsApi, authorization, i);
                return;
            }
            return;
        }
        dataLoaderTaskItem.mResponseData = videoModelCacheInfo.model;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(TAG, String.format("[preload] get videoModel , videoId = %s", dataLoaderTaskItem.mVideoId));
        }
        PreloaderVidItem preloaderVidItem = dataLoaderTaskItem.mVidItem;
        if (preloaderVidItem != null && preloaderVidItem.mGearStrategyEnabled == 3 && preloaderVidItem.mResolution == Resolution.Auto && (iVideoInfoSelectBitrate = GearStrategySC.selectBitrate(videoModelCacheInfo.model, 2, preloaderVidItem.mGearStrategyExtraParams, null)) != null) {
            dataLoaderTaskItem.mVidItem.mResolution = iVideoInfoSelectBitrate.getResolution();
            dataLoaderTaskItem.mSetResolution = dataLoaderTaskItem.mVidItem.mResolution;
        }
        if (this.mEnableVideoModelHitCacheCallback == 1) {
            dataLoaderTaskItem.removeVidPlaceholderTrack();
            if (dataLoaderTaskItem.mResponseData != null && dataLoaderTaskItem.getCallBackListener() != null) {
                PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(4);
                preLoaderItemCallBackInfo.fetchVideoModel = (VideoModel) dataLoaderTaskItem.mResponseData;
                dataLoaderTaskItem.getCallBackListener().preloadItemInfo(preLoaderItemCallBackInfo);
                PreloaderVidItem preloaderVidItem2 = dataLoaderTaskItem.mVidItem;
                if (preloaderVidItem2 != null) {
                    dataLoaderTaskItem.mSetResolution = preloaderVidItem2.mResolution;
                }
            }
            PreloaderVidItem preloaderVidItem3 = dataLoaderTaskItem.mVidItem;
            if (preloaderVidItem3 != null && preloaderVidItem3.getFetchEndListener() != null) {
                dataLoaderTaskItem.mVidItem.getFetchEndListener().fetchEnd((VideoModel) dataLoaderTaskItem.mResponseData, dataLoaderTaskItem.mResponseError);
                dataLoaderTaskItem.mSetResolution = dataLoaderTaskItem.mVidItem.mResolution;
            }
        }
        _exectTask(dataLoaderTaskItem);
    }

    private void _startMDLPreloadTask(DataLoaderTaskItem dataLoaderTaskItem, DataLoaderTaskItem.TrackItem trackItem) {
        String formatType;
        int useOriginalUrlEncode;
        long startTimestamp;
        String str;
        int i;
        PreloaderURLItem preloaderURLItem;
        String str2;
        if (dataLoaderTaskItem == null || trackItem == null) {
            TTVideoEngineLog.e(TAG, "[preload] start mdl preload task fail. track is null");
            return;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(TAG, "[preload] start mdl preload task.  key = " + trackItem.mTaskKey);
        }
        String str3 = trackItem.mCustomHeader;
        String str4 = trackItem.mTaskKey;
        PreloaderURLItem preloaderURLItem2 = dataLoaderTaskItem.mURLItem;
        if (preloaderURLItem2 != null && preloaderURLItem2.getProvider() != null) {
            String strProxyQueryProvideMode = proxyQueryProvideMode(str4, dataLoaderTaskItem.mVideoId, dataLoaderTaskItem.mPriorityLevel, 1, dataLoaderTaskItem.mGroupId);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(strProxyQueryProvideMode);
            stringBuffer.append("&header_size=");
            stringBuffer.append(trackItem.mPreloadHeaderSize);
            stringBuffer.append("&timestamp=");
            stringBuffer.append(dataLoaderTaskItem.mURLItem.getStartTimestamp());
            if (dataLoaderTaskItem.mURLItem.getUseOriginalUrlEncode() > 0) {
                stringBuffer.append("&use_ori_en=1");
            }
            String string = stringBuffer.toString();
            trackItem.mProxyUrl = string;
            if (TextUtils.isEmpty(string)) {
                str2 = TAG;
                dataLoaderTaskItem._notifyError(Error.PreloadInvalidParameter);
            } else {
                this.mAllPreloadTasks.popItem(str4);
                this.mAllPreloadTasks.enqueueItem(dataLoaderTaskItem);
                long j = trackItem.mPreloadOffset;
                if (j > 0 && j < trackItem.mPreloadHeaderSize + 102400) {
                    trackItem.mPreSize += j;
                    trackItem.mPreloadOffset = 0L;
                }
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    String str5 = "[preload] preload offset " + trackItem.mPreloadOffset + " header size = " + trackItem.mPreloadHeaderSize + " preload size = " + trackItem.mPreSize;
                    str2 = TAG;
                    TTVideoEngineLog.i(str2, str5);
                } else {
                    str2 = TAG;
                }
                if (trackItem.mPreloadOffset > 0) {
                    long j2 = trackItem.mPreloadHeaderSize;
                    if (j2 > 0) {
                        this.mInnerDataLoader.preloadResource(trackItem.mProxyUrl, j2);
                    }
                    this.mInnerDataLoader.preloadResource(trackItem.mProxyUrl, trackItem.mPreloadOffset, trackItem.mPreSize);
                } else {
                    this.mInnerDataLoader.preloadResource(trackItem.mProxyUrl, trackItem.mPreSize);
                }
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(str2, String.format("[preload] exect preload task by provider mode, key is %s; videoId = %s proxyurl:%s", str4, dataLoaderTaskItem.mVideoId, trackItem.mProxyUrl));
                return;
            }
            return;
        }
        String[] strArr = trackItem.mUrls;
        if (strArr == null) {
            dataLoaderTaskItem._notifyError(Error.PreloadInvalidParameter);
            return;
        }
        PreloaderVidItem preloaderVidItem = dataLoaderTaskItem.mVidItem;
        if (preloaderVidItem != null) {
            formatType = preloaderVidItem.getFormatType();
        } else {
            PreloaderVideoModelItem preloaderVideoModelItem = dataLoaderTaskItem.mVideoModelItem;
            if (preloaderVideoModelItem != null) {
                formatType = preloaderVideoModelItem.getFormatType();
            } else {
                PreloaderURLItem preloaderURLItem3 = dataLoaderTaskItem.mURLItem;
                formatType = preloaderURLItem3 != null ? preloaderURLItem3.getFormatType() : null;
            }
        }
        boolean zEquals = TTVideoEngineInterface.FORMAT_TYPE_HLS.equals(formatType);
        IVideoModel iVideoModel = dataLoaderTaskItem.mResponseData;
        if (iVideoModel != null) {
            zEquals = iVideoModel.hasFormat(IVideoModel.Format.HLS);
        }
        boolean zPreloadHLSSource = false;
        if (strArr.length > 0 && !TextUtils.isEmpty(strArr[0]) && FormatProvider.FormatProviderHolder.isM3u8(strArr[0])) {
            zEquals = true;
        }
        MDLExtraInfoHelper.addPCDNFlag(dataLoaderTaskItem, trackItem);
        MDLExtraInfoHelper.addTags(dataLoaderTaskItem, trackItem);
        PreloaderURLItem preloaderURLItem4 = dataLoaderTaskItem.mURLItem;
        if (preloaderURLItem4 != null) {
            useOriginalUrlEncode = preloaderURLItem4.getUseOriginalUrlEncode();
        } else {
            PreloaderVideoModelItem preloaderVideoModelItem2 = dataLoaderTaskItem.mVideoModelItem;
            useOriginalUrlEncode = preloaderVideoModelItem2 != null ? preloaderVideoModelItem2.getUseOriginalUrlEncode() : -1;
        }
        boolean z = zEquals;
        String strPreloadProxyQuery = preloadProxyQuery(str4, dataLoaderTaskItem.mVideoId, trackItem.mPreloadOffset, 0L, strArr, trackItem.mLocalFilePath, trackItem.mExternalInfo, dataLoaderTaskItem.mPriorityLevel, str3, z, null, dataLoaderTaskItem.mGroupId, dataLoaderTaskItem.mPlayIndexGap, useOriginalUrlEncode);
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(strPreloadProxyQuery);
        stringBuffer2.append("&header_size=");
        stringBuffer2.append(trackItem.mPreloadHeaderSize);
        PreloaderVidItem preloaderVidItem2 = dataLoaderTaskItem.mVidItem;
        if (preloaderVidItem2 != null) {
            startTimestamp = preloaderVidItem2.getStartTimestamp();
        } else {
            PreloaderVideoModelItem preloaderVideoModelItem3 = dataLoaderTaskItem.mVideoModelItem;
            if (preloaderVideoModelItem3 != null) {
                startTimestamp = preloaderVideoModelItem3.getStartTimestamp();
            } else {
                PreloaderURLItem preloaderURLItem5 = dataLoaderTaskItem.mURLItem;
                startTimestamp = preloaderURLItem5 != null ? preloaderURLItem5.getStartTimestamp() : 0L;
            }
        }
        if (startTimestamp > 0) {
            stringBuffer2.append("&timestamp=");
            stringBuffer2.append(startTimestamp);
        }
        if (z) {
            DataLoaderHelperAdapter.HlsProxyQueryParam hlsProxyQueryParam = new DataLoaderHelperAdapter.HlsProxyQueryParam();
            VideoInfo videoInfo = trackItem.mVideoInfo;
            if (videoInfo != null) {
                hlsProxyQueryParam.urlExpires = videoInfo.mURLExpires;
            } else {
                String[] strArr2 = trackItem.mUrlExpireTimes;
                if (strArr2 != null) {
                    hlsProxyQueryParam.urlExpires = strArr2;
                }
            }
            PreloaderVidItem preloaderVidItem3 = dataLoaderTaskItem.mVidItem;
            if (preloaderVidItem3 != null) {
                hlsProxyQueryParam.id = preloaderVidItem3.getHash();
            } else {
                PreloaderVideoModelItem preloaderVideoModelItem4 = dataLoaderTaskItem.mVideoModelItem;
                if (preloaderVideoModelItem4 != null) {
                    hlsProxyQueryParam.id = preloaderVideoModelItem4.getHash();
                } else {
                    PreloaderURLItem preloaderURLItem6 = dataLoaderTaskItem.mURLItem;
                    if (preloaderURLItem6 != null) {
                        hlsProxyQueryParam.id = preloaderURLItem6.getHash();
                    }
                }
            }
            String strBuildQuery = hlsProxyQueryParam.buildQuery();
            if (!TextUtils.isEmpty(strBuildQuery)) {
                stringBuffer2.append("&hlsproxyQuery=");
                stringBuffer2.append(strBuildQuery);
            }
        }
        String string2 = stringBuffer2.toString();
        trackItem.mProxyUrl = string2;
        if (TextUtils.isEmpty(string2)) {
            dataLoaderTaskItem._notifyError(Error.PreloadInvalidParameter);
            return;
        }
        this.mAllPreloadTasks.popItem(str4);
        this.mAllPreloadTasks.enqueueItem(dataLoaderTaskItem);
        long j3 = trackItem.mPreloadOffset;
        if (j3 > 0 && j3 < trackItem.mPreloadHeaderSize + 102400) {
            trackItem.mPreSize += j3;
            trackItem.mPreloadOffset = 0L;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            String str6 = "[preload] preload offset " + trackItem.mPreloadOffset + " header size = " + trackItem.mPreloadHeaderSize + " preload size = " + trackItem.mPreSize;
            str = TAG;
            TTVideoEngineLog.i(str, str6);
        } else {
            str = TAG;
        }
        if (this.mEnableHLSProxy == 1 && z && ((i = this.mEnableCheckHLSProxyVVCtrl) == 0 || (i == 1 && (preloaderURLItem = dataLoaderTaskItem.mURLItem) != null && preloaderURLItem.getEnableHlsProxy()))) {
            zPreloadHLSSource = this.mDataLoaderHelperAdapter.preloadHLSSource(trackItem.mProxyUrl, trackItem.mPreSize);
        }
        if (!zPreloadHLSSource) {
            if (trackItem.mPreloadOffset > 0) {
                long j4 = trackItem.mPreloadHeaderSize;
                if (j4 > 0) {
                    this.mInnerDataLoader.preloadResource(trackItem.mProxyUrl, j4);
                }
                this.mInnerDataLoader.preloadResource(trackItem.mProxyUrl, trackItem.mPreloadOffset, trackItem.mPreSize);
            } else {
                this.mInnerDataLoader.preloadResource(trackItem.mProxyUrl, trackItem.mPreSize);
            }
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(str, String.format("[preload] exect preload task ,key is %s; videoId = %s", trackItem.mTaskKey, dataLoaderTaskItem.mVideoId));
        }
    }

    private boolean _supportProxy(String str) {
        return _supportProxy(str, 0);
    }

    private void _tryToSetDefaultCacheDir() {
        if (this.mContext != null && TextUtils.isEmpty(this.mConfigure.mCacheDir)) {
            String str = TTHelper.getAppFilesPath(this.mContext) + File.separator + "mdlcache";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdir();
            }
            this.mConfigure.mCacheDir = str;
        }
    }

    private void asyncCopyOperation(AVMDLCopyOperation aVMDLCopyOperation) {
        if (this.mState != 0) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
            if (aVMDLDataLoader != null) {
                aVMDLDataLoader.asyncCopyOperation(aVMDLCopyOperation);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    private void changeConfigWithPermission(AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure) {
        if (!FeatureManager.hasPermission(FeatureManager.HTTP_DNS)) {
            aVMDLDataLoaderConfigure.mEnableExternDNS = 0;
        }
        if (FeatureManager.hasPermission(FeatureManager.NATIVE_MDL) && InfoWrapper.getNativeMdlEnable() == 1) {
            this.mEnableMdlProtocol = true;
        }
        if (!FeatureManager.hasPermission(FeatureManager.DOMAIN_SPEED)) {
            aVMDLDataLoaderConfigure.mEnableDomainSpeed = 0;
            aVMDLDataLoaderConfigure.mEnableDomainSpeedByRange = 0;
        }
        StrategyManager.instance().mdlStart(aVMDLDataLoaderConfigure);
    }

    private String downloadProxyQuery(String str, String str2, long j, long j2, String[] strArr, String str3, String str4, boolean z, String str5, int i, long j3, int i2) {
        return preloadProxyQuery(str, str2, j, j2, strArr, str3, str4, 0, null, z, str5, i, j3, "", -1, -1, i2);
    }

    private void dumpLibMd5() {
        String str;
        if (this.mEnableDumpLibMd5 == 1 && this.mContext != null) {
            try {
                str = this.mContext.getApplicationInfo().dataDir + "/lib";
            } catch (Exception unused) {
                str = null;
            }
            if (str == null) {
                return;
            }
            String fileMd5 = TTHelper.getFileMd5(new File(str + File.separatorChar + "libavmdl.so"));
            if (fileMd5 == null || !TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                return;
            }
            TTVideoEngineLog.e(TAG, "libavmdl md5: " + fileMd5);
        }
    }

    public static final String encodeUrlByQuery(String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d("TTHelperEncode", "before encode:" + str);
        }
        try {
            String strQueryComponentEncode = AVMDLDataLoader.queryComponentEncode(str);
            if (TextUtils.isEmpty(strQueryComponentEncode)) {
                TTVideoEngineLog.d("TTHelperEncode", "call native encode fail,try java");
                strQueryComponentEncode = URLEncoder.encode(str, "UTF-8");
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d("TTHelperEncode", "after encode:" + strQueryComponentEncode);
            }
            return strQueryComponentEncode;
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static DataLoaderHelper getDataLoader() {
        return Holder.instance;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0135  */
    @android.annotation.SuppressLint({"CI_DefaultLocale"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean initInternal() {
        /*
            Method dump skipped, instructions count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper.initInternal():boolean");
    }

    private boolean isMDLPrecisePreloadEnable() {
        AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure = this.mConfigure;
        if (aVMDLDataLoaderConfigure != null && !TextUtils.isEmpty(aVMDLDataLoaderConfigure.mPrecisePreloadConfigStr)) {
            try {
                return new JSONObject(this.mConfigure.mPrecisePreloadConfigStr).getInt("enable") > 0;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    private boolean loadLibrary() {
        if (this.mProxy == null) {
            return true;
        }
        dumpLibMd5();
        if (this.mProxy != null && !this.isProxyLibraryLoaded) {
            if (this.mEnableMdlV2 == 1) {
                try {
                    this.mProxy.loadLibrary("avmdlbase");
                    this.isProxyLibraryLoaded = this.mProxy.loadLibrary("avmdlv2");
                } catch (Exception unused) {
                    this.isProxyLibraryLoaded = false;
                }
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TAG, "try to load avmdl: " + this.isProxyLibraryLoaded);
            }
            if (!this.isProxyLibraryLoaded) {
                this.isProxyLibraryLoaded = this.mProxy.loadLibrary("avmdl");
            }
        }
        return this.isProxyLibraryLoaded;
    }

    private void notifyUrlChange(String str) throws NumberFormatException, UnsupportedEncodingException {
        int i;
        TTVideoEngine tTVideoEngine;
        if (str == null) {
            return;
        }
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length >= 3) {
            String str2 = strArrSplit[0];
            try {
                i = Integer.parseInt(strArrSplit[1]);
            } catch (Exception e) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(TAG, "notifyUrlChange " + e);
                }
                i = -1;
            }
            String strDecode = strArrSplit[2];
            ArrayList<WeakReference<TTVideoEngine>> arrayList_getEnginesByRawKey = _getEnginesByRawKey(str2);
            if (arrayList_getEnginesByRawKey == null) {
                TTVideoEngineLog.d(TAG, "notifyUrlChange weakReferences is null");
                return;
            }
            try {
                strDecode = URLDecoder.decode(strDecode, "UTF-8");
            } catch (Exception e2) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                    TTVideoEngineLog.e(TAG, "notifyUrlChange " + e2);
                }
            }
            Iterator<WeakReference<TTVideoEngine>> it = arrayList_getEnginesByRawKey.iterator();
            while (it.hasNext()) {
                WeakReference<TTVideoEngine> next = it.next();
                if (next != null && (tTVideoEngine = next.get()) != null) {
                    tTVideoEngine.playUrlChanged(i, strDecode, str2);
                }
            }
        }
    }

    private String preloadProxyQuery(String str, String str2, long j, long j2, String[] strArr, String str3, String str4, int i, String str5, boolean z, String str6, String str7, int i2, int i3) {
        return preloadProxyQuery(str, str2, j, j2, strArr, str3, str4, i, str5, z, str6, 0, 0L, str7, i2, -1, i3);
    }

    private String proxyQuery(String str, String str2, long j, long j2, String[] strArr, String str3, String str4, boolean z, String str5, int i, int i2) {
        return preloadProxyQuery(str, str2, j, j2, strArr, str3, str4, 0, null, z, str5, 0, 0L, "", -1, i, i2);
    }

    private String proxyQueryProvideMode(String str, String str2, int i, int i2, String str3) {
        if (TextUtils.isEmpty(str) || i2 == 0) {
            return null;
        }
        String strEncodeUrl = TTHelper.encodeUrl(str);
        if (TextUtils.isEmpty(strEncodeUrl)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = str;
        }
        String strEncodeUrl2 = TTHelper.encodeUrl(str2);
        if (!TextUtils.isEmpty(strEncodeUrl2)) {
            str = strEncodeUrl2;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("?rk=");
        stringBuffer.append(str);
        stringBuffer.append("&k=");
        stringBuffer.append(strEncodeUrl);
        stringBuffer.append("&pv=");
        stringBuffer.append(1);
        if (!TextUtils.isEmpty(str3)) {
            stringBuffer.append("&gid=");
            stringBuffer.append(str3);
        }
        if (i > 0) {
            stringBuffer.append("&l=");
            stringBuffer.append(i);
        }
        return stringBuffer.toString();
    }

    private void reportSpeed(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        if (this.mEnableReportSpeed == 0) {
            return;
        }
        long j = aVMDLDataLoaderNotifyInfo.code;
    }

    public void _addEngine(TTVideoEngine tTVideoEngine, String str) {
        if (TextUtils.isEmpty(str) || tTVideoEngine == null) {
            return;
        }
        try {
            this.mEngineLock.lock();
            ArrayList<WeakReference<TTVideoEngine>> arrayList = this.mAllUsingEngies.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.mAllUsingEngies.put(str, arrayList);
            }
            ValueWeakReference valueWeakReference = new ValueWeakReference(tTVideoEngine);
            if (!arrayList.contains(valueWeakReference)) {
                arrayList.add(valueWeakReference);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(TAG, "add engine ref,rawKey = " + str + " engine ref count: " + arrayList.size());
                }
            }
            this.mEngineLock.unlock();
        } catch (Throwable th) {
            this.mEngineLock.unlock();
            throw th;
        }
    }

    public String _getProxyUrl(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith(MDL_PREFIX)) {
                return str;
            }
            int iIndexOf = str.indexOf("?");
            if (iIndexOf == -1) {
                return null;
            }
            String localAddr = this.mInnerDataLoader.getLocalAddr();
            if (TextUtils.isEmpty(localAddr)) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("http://");
            stringBuffer.append(localAddr);
            stringBuffer.append(str.substring(iIndexOf));
            String string = stringBuffer.toString();
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                TTVideoEngineLog.e(TAG, "_proxyUrl: " + string);
            }
            return string;
        } catch (Exception unused) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                TTVideoEngineLog.e(TAG, "get proxy url failed: " + str);
            }
            return str;
        }
    }

    @Nullable
    public String _headerString(HashMap<String, String> map) {
        if (map == null || map.size() < 1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : map.keySet()) {
            sb.append(str);
            sb.append(":");
            sb.append(" ");
            sb.append(map.get(str));
            sb.append("\r\n");
        }
        return sb.toString();
    }

    public String _proxyUrl(String str, String str2, long j, String[] strArr, Resolution resolution, String str3, VideoInfo videoInfo, String str4, String str5, boolean z, boolean z2, String str6, long j2, String[] strArr2, int i, String str7, boolean z3, int i2) {
        return _proxyUrl(str, str2, j, strArr, resolution, str3, videoInfo, str4, str5, z, z2, str6, j2, strArr2, i, str7, z3, i2, 0);
    }

    public void _removeEngine(TTVideoEngine tTVideoEngine, String str) {
        if (TextUtils.isEmpty(str) || tTVideoEngine == null) {
            return;
        }
        try {
            this.mEngineLock.lock();
            ArrayList<WeakReference<TTVideoEngine>> arrayList = this.mAllUsingEngies.get(str);
            if (arrayList != null) {
                arrayList.remove(new ValueWeakReference(tTVideoEngine));
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(TAG, "remove engine ref,rawKey = " + str + " engine ref count: " + arrayList.size());
                }
                if (arrayList.size() == 0) {
                    this.mAllUsingEngies.remove(str);
                    PreloadUtil preloadUtil = this.mPreloadUtil;
                    if (preloadUtil.mPlayBufferLowerBound > 0 && preloadUtil.mPlayBufferUpperBound > 0) {
                        preloadUtil.removePlayInfo(str);
                    }
                }
            }
            this.mEngineLock.unlock();
        } catch (Throwable th) {
            this.mEngineLock.unlock();
            throw th;
        }
    }

    public void _removePlayTask(String str) {
        this.mAllPlayTasks.popItem(str);
    }

    public void addListener(DataLoaderListener2 dataLoaderListener2) {
        this.mListener.addListener(dataLoaderListener2);
    }

    public void addPreloadMedias(List<PreloadMedia> list, String str) {
        if (FeatureManager.hasPermission("preload") && list != null) {
            if (str == null) {
                str = PreloadConfig.share().getCurrentSceneId();
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(TAG, "[preload] add preload  mediaList ,size = " + list.size() + "sceneId = " + str);
            }
            for (int i = 0; i < list.size(); i++) {
                PreloadMedia preloadMedia = list.get(i);
                preloadMedia.mSceneId = str;
                if (preloadMedia instanceof PreloadURLMedia) {
                    addPreloadUrlMedia((PreloadURLMedia) preloadMedia);
                } else if (preloadMedia instanceof PreloadModelMedia) {
                    if (i == list.size() - 1) {
                        ((PreloadModelMedia) preloadMedia).isLast = true;
                    }
                    addPreloadModelMedia((PreloadModelMedia) preloadMedia);
                }
            }
        }
    }

    public void addPreloadModelMedia(PreloadModelMedia preloadModelMedia) {
        IVideoModel iVideoModel;
        if (FeatureManager.hasPermission("preload")) {
            if (preloadModelMedia == null || (iVideoModel = preloadModelMedia.mVideoModel) == null || preloadModelMedia.mResolution == null) {
                TTVideoEngineLog.e(TAG, "[preload] addTask videoModel input invalid");
                if (preloadModelMedia == null || preloadModelMedia.getCallBackListener() == null) {
                    return;
                }
                PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(3);
                preLoaderItemCallBackInfo.preloadError = new Error(Error.DataLoaderPreload, Error.PreloadInvalidParameter);
                preloadModelMedia.getCallBackListener().preloadItemInfo(preLoaderItemCallBackInfo);
                return;
            }
            if (!TextUtils.isEmpty(iVideoModel.getVideoRefStr(2))) {
                _ml_addMedia(preloadModelMedia, preloadModelMedia.mSceneId);
                return;
            }
            TTVideoEngineLog.e(TAG, "[preload] videoId invalid.");
            if (preloadModelMedia.getCallBackListener() != null) {
                PreLoaderItemCallBackInfo preLoaderItemCallBackInfo2 = new PreLoaderItemCallBackInfo(3);
                preLoaderItemCallBackInfo2.preloadError = new Error(Error.DataLoaderPreload, Error.PreloadInvalidParameter);
                preloadModelMedia.getCallBackListener().preloadItemInfo(preLoaderItemCallBackInfo2);
            }
        }
    }

    public void addPreloadUrlMedia(PreloadURLMedia preloadURLMedia) {
    }

    public void addPriorityPreloadTask(PreloadModelMedia preloadModelMedia) {
        if (preloadModelMedia != null) {
            if (this.mediaOperateThread == null) {
                _doMl_addPriorityTask(preloadModelMedia);
                return;
            }
            ArrayList<Object> arrayList = new ArrayList<>();
            arrayList.add(this);
            arrayList.add(preloadModelMedia);
            this.mediaOperateThread.postMessage(arrayList, 115);
        }
    }

    public void addTask(String str, PreloaderVidItem preloaderVidItem) throws Throwable {
        DataLoaderHelper dataLoaderHelper;
        if (this.mState != 0) {
            return;
        }
        if (preloaderVidItem == null || TextUtils.isEmpty(preloaderVidItem.mVideoId)) {
            TTVideoEngineLog.e(TAG, "videoId invalid.");
            return;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(TAG, String.format("addTask key is %s; videoId = %s", str, preloaderVidItem.mVideoId));
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            dataLoaderHelper = this;
        } catch (Throwable th) {
            th = th;
            dataLoaderHelper = this;
        }
        try {
            dataLoaderHelper._addTask(str, preloaderVidItem.mVideoId, preloaderVidItem.mPreloadSize, preloaderVidItem, null, null);
            dataLoaderHelper.mLock.unlock(ABLock.TYPE_READ);
        } catch (Throwable th2) {
            th = th2;
            Throwable th3 = th;
            dataLoaderHelper.mLock.unlock(ABLock.TYPE_READ);
            throw th3;
        }
    }

    public DataLoaderCacheFileInfo cacheFileInfo(String str) {
        DataLoaderCacheInfo cacheInfo = getCacheInfo(str);
        if (cacheInfo == null) {
            return null;
        }
        DataLoaderCacheFileInfo dataLoaderCacheFileInfo = new DataLoaderCacheFileInfo();
        dataLoaderCacheFileInfo.mMediaSize = cacheInfo.mMediaSize;
        dataLoaderCacheFileInfo.mCacheSizeFromZero = cacheInfo.mCacheSizeFromZero;
        dataLoaderCacheFileInfo.mLocalFilePath = cacheInfo.mLocalFilePath;
        return dataLoaderCacheFileInfo;
    }

    public DataLoaderCacheFileInfo cacheFileInfoByTimeOut(String str, long j, TimeUnit timeUnit) {
        DataLoaderCacheInfo cacheInfoByTimeOut = getCacheInfoByTimeOut(str, j, timeUnit);
        if (cacheInfoByTimeOut == null) {
            return null;
        }
        DataLoaderCacheFileInfo dataLoaderCacheFileInfo = new DataLoaderCacheFileInfo();
        dataLoaderCacheFileInfo.mMediaSize = cacheInfoByTimeOut.mMediaSize;
        dataLoaderCacheFileInfo.mCacheSizeFromZero = cacheInfoByTimeOut.mCacheSizeFromZero;
        dataLoaderCacheFileInfo.mLocalFilePath = cacheInfoByTimeOut.mLocalFilePath;
        return dataLoaderCacheFileInfo;
    }

    public void cancelAllTasks() {
        if (this.mInnerDataLoader == null || this.mState != 0) {
            TTVideoEngineLog.e(TAG, "need start mdl first");
            return;
        }
        if (this.mEnableStrategyCenterCancelAll == 1 && StrategyHelper.helper().isRunning()) {
            StrategyHelper.helper().getCenter().businessEvent(StrategyCenter.APP_PRELOAD_CANCEL_ALL_EVENT, 1);
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            cancelAllTasksInternal();
        } catch (Throwable th) {
            try {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(th);
                }
            } finally {
                this.mLock.unlock(ABLock.TYPE_READ);
            }
        }
    }

    public void cancelAllTasksInternal() {
        ArrayList arrayList = new ArrayList();
        if (this.mExecuteTasks.count() > 0) {
            while (true) {
                DataLoaderTaskItem dataLoaderTaskItemPopBackItem = this.mExecuteTasks.popBackItem();
                if (dataLoaderTaskItemPopBackItem == null) {
                    break;
                }
                if (dataLoaderTaskItemPopBackItem.mPriorityLevel >= 10000) {
                    arrayList.add(dataLoaderTaskItemPopBackItem);
                } else {
                    VideoInfoFetcher videoInfoFetcher = dataLoaderTaskItemPopBackItem.mFetcher;
                    if (videoInfoFetcher != null) {
                        videoInfoFetcher.cancel();
                    }
                    PreloaderVidSubtitleItem preloaderVidSubtitleItem = dataLoaderTaskItemPopBackItem.mVidSubtitleItem;
                    if (preloaderVidSubtitleItem != null) {
                        preloaderVidSubtitleItem.cancel();
                    }
                    _notifyPreloadCancel(dataLoaderTaskItemPopBackItem);
                }
            }
            for (int i = 0; i < arrayList.size(); i++) {
                this.mExecuteTasks.enqueueItem((DataLoaderTaskItem) arrayList.get(i));
            }
            arrayList.clear();
        }
        if (this.mPreloadTasks.count() > 0) {
            while (true) {
                DataLoaderTaskItem dataLoaderTaskItemPopBackItem2 = this.mPreloadTasks.popBackItem();
                if (dataLoaderTaskItemPopBackItem2 == null) {
                    break;
                }
                if (dataLoaderTaskItemPopBackItem2.mPriorityLevel >= 10000) {
                    arrayList.add(dataLoaderTaskItemPopBackItem2);
                } else {
                    VideoInfoFetcher videoInfoFetcher2 = dataLoaderTaskItemPopBackItem2.mFetcher;
                    if (videoInfoFetcher2 != null) {
                        videoInfoFetcher2.cancel();
                    }
                    PreloaderVidSubtitleItem preloaderVidSubtitleItem2 = dataLoaderTaskItemPopBackItem2.mVidSubtitleItem;
                    if (preloaderVidSubtitleItem2 != null) {
                        preloaderVidSubtitleItem2.cancel();
                    }
                    _notifyPreloadCancel(dataLoaderTaskItemPopBackItem2);
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                this.mPreloadTasks.enqueueItem((DataLoaderTaskItem) arrayList.get(i2));
            }
            arrayList.clear();
        }
        if (this.mAllPreloadTasks.count() > 0) {
            boolean z = false;
            while (true) {
                DataLoaderTaskItem dataLoaderTaskItemPopBackItem3 = this.mAllPreloadTasks.popBackItem();
                if (dataLoaderTaskItemPopBackItem3 == null) {
                    break;
                }
                if (dataLoaderTaskItemPopBackItem3.mPriorityLevel >= 10000) {
                    arrayList.add(dataLoaderTaskItemPopBackItem3);
                } else {
                    _notifyPreloadCancel(dataLoaderTaskItemPopBackItem3);
                    z = true;
                }
            }
            if (z) {
                if (this.mEnableHLSProxy == 1) {
                    this.mDataLoaderHelperAdapter.cancelAll();
                }
                this.mInnerDataLoader.cancelAll();
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                this.mAllPreloadTasks.enqueueItem((DataLoaderTaskItem) arrayList.get(i3));
            }
            arrayList.clear();
        }
    }

    public void cancelAllWaitReqs() {
        TTVideoEngineLog.d(TAG, "start do cancel all wait reqs");
        if (this.mInnerDataLoader == null || this.mState != 0) {
            TTVideoEngineLog.e(TAG, "need start mdl first");
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            this.mInnerDataLoader.cancelAllPreloadWaitReqs();
        } catch (Throwable th) {
            try {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(TAG, "do cancel all wait reqs exception:" + th.toString());
                }
            } finally {
                this.mLock.unlock(ABLock.TYPE_READ);
            }
        }
    }

    public void cancelTask(String str) {
        CodecStrategyAdapter codecStrategyAdapter;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mInnerDataLoader == null || this.mState != 0) {
            TTVideoEngineLog.e(TAG, "need start mdl first");
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            DataLoaderTaskItem dataLoaderTaskItemPopItem = this.mPreloadTasks.popItem(str);
            if (dataLoaderTaskItemPopItem != null) {
                _notifyPreloadCancel(dataLoaderTaskItemPopItem);
            } else {
                DataLoaderTaskItem dataLoaderTaskItemPopItem2 = this.mExecuteTasks.popItem(str);
                if (dataLoaderTaskItemPopItem2 != null) {
                    VideoInfoFetcher videoInfoFetcher = dataLoaderTaskItemPopItem2.mFetcher;
                    if (videoInfoFetcher != null) {
                        videoInfoFetcher.cancel();
                    }
                    PreloaderURLItem preloaderURLItem = dataLoaderTaskItemPopItem2.mURLItem;
                    if (preloaderURLItem != null && (codecStrategyAdapter = preloaderURLItem.mAdapter) != null && codecStrategyAdapter.isFetchSmartUrl()) {
                        dataLoaderTaskItemPopItem2.mURLItem.mAdapter.cancelFetchSmartUrlInfo();
                    }
                    PreloaderVidSubtitleItem preloaderVidSubtitleItem = dataLoaderTaskItemPopItem2.mVidSubtitleItem;
                    if (preloaderVidSubtitleItem != null) {
                        preloaderVidSubtitleItem.cancel();
                    }
                    _notifyPreloadCancel(dataLoaderTaskItemPopItem2);
                } else {
                    DataLoaderTaskItem dataLoaderTaskItemPopItem3 = this.mAllPreloadTasks.popItem(str);
                    if (dataLoaderTaskItemPopItem3 != null) {
                        if (!(this.mEnableHLSProxy == 1 ? this.mDataLoaderHelperAdapter.cancelPreload(str) : false)) {
                            this.mInnerDataLoader.cancel(str);
                        }
                        _notifyPreloadCancel(dataLoaderTaskItemPopItem3);
                    }
                }
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(TAG, "[preload] cancel preload task. key = " + str);
            }
        } catch (Throwable th) {
            try {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(th);
                }
            } finally {
                this.mLock.unlock(ABLock.TYPE_READ);
            }
        }
    }

    public void cancelTaskByFilePath(String str) {
        cancelTask(TTHelper.keyFromFilePath(this.mContext, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x012f A[LOOP:6: B:183:0x012f->B:185:0x0135, LOOP_START, PHI: r1
  0x012f: PHI (r1v3 int) = (r1v1 int), (r1v4 int) binds: [B:182:0x012d, B:185:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0141 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void cancelTaskByVideoId(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper.cancelTaskByVideoId(java.lang.String):void");
    }

    public void checkLoaderType(int i) {
        int i2;
        this.mLock.lock(ABLock.TYPE_READ);
        if (this.mConfigure.mLoaderType == i || (i2 = this.mBackupLoaderType) == i) {
            return;
        }
        if (i2 > 0) {
            return;
        }
        try {
            this.mInnerDataLoader.setIntValue(AVMDLDataLoader.KeyIsSetBackupLoaderType, i);
        } catch (Exception unused) {
            TTVideoEngineLog.d(TAG, "set backup loader type failed");
        } finally {
            this.mLock.unlock(ABLock.TYPE_READ);
        }
    }

    public void cleanCacheDir(long j) {
        if (this.mState != 0) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
            if (aVMDLDataLoader != null) {
                aVMDLDataLoader.cleanCacheDir(j);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public void cleanSpecifiedCacheDir(String str, int i) {
        if (this.mState != 0) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
            if (aVMDLDataLoader == null) {
                TTVideoEngineLog.e(TAG, "mInnerDataLoader == null");
            } else {
                aVMDLDataLoader.cleanSpecifiedCacheDir(str, i);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public void clearAllCaches() {
        clearAllCaches(false);
    }

    public void clearNetinfoCache() {
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
            if (aVMDLDataLoader != null) {
                aVMDLDataLoader.clearNetinfoCache();
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public void close() {
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            if (this.mState == 1) {
                TTVideoEngineLog.e(TAG, "DataLoader not started, not need close");
            } else {
                this.mListener.clearListeners();
                this.mInnerDataLoader.close();
                cancelAllTasksInternal();
                removeAllPreloadMedia(null, 1);
                this.mState = 1;
                TTNetWorkListener.getInstance().stopListen(this.mNetWorkChangeCbr);
                TTNetWorkListener.getInstance().unregisterListener(this.mContext);
            }
        } finally {
            this.mLock.unlock(ABLock.TYPE_READ);
        }
    }

    public void copyCache(CopyCacheItem copyCacheItem) {
        if (copyCacheItem == null) {
            return;
        }
        AVMDLCopyOperation aVMDLCopyOperation = new AVMDLCopyOperation(copyCacheItem.mFileKey, copyCacheItem.mDestPath, copyCacheItem.mForceCopyUnfinished, copyCacheItem.mWaitIfCaching, new AVMDLCopyOperationListener() { // from class: com.ss.ttvideoengine.DataLoaderHelper.4
            final /* synthetic */ CopyCacheItem val$parameters;

            public AnonymousClass4(CopyCacheItem copyCacheItem2) {
                copyCacheItem = copyCacheItem2;
            }

            @Override // com.ss.mediakit.medialoader.AVMDLCopyOperationListener
            public void onCopyComplete(boolean z, int i, String str) {
                CopyCacheListener copyCacheListener = copyCacheItem.mListener;
                if (copyCacheListener != null) {
                    copyCacheListener.onCopyComplete(z, i, str);
                }
            }

            @Override // com.ss.mediakit.medialoader.AVMDLCopyOperationListener
            public void onFileInfo(AVMDLFileInfo aVMDLFileInfo) {
                if (copyCacheItem.mListener != null) {
                    DataLoaderCacheInfo dataLoaderCacheInfo = new DataLoaderCacheInfo();
                    dataLoaderCacheInfo.mMediaSize = aVMDLFileInfo.mContentLenght;
                    dataLoaderCacheInfo.mCacheSizeFromZero = aVMDLFileInfo.mCacheSize;
                    copyCacheItem.mListener.onFileInfo(dataLoaderCacheInfo);
                }
            }
        });
        aVMDLCopyOperation.mCustomDir = copyCacheItem2.mCustomDir;
        asyncCopyOperation(aVMDLCopyOperation);
    }

    public void createScene(PreloadScene preloadScene) {
        StrategyHelper.helper().getCenter().createScene(preloadScene.toJsonString());
    }

    public void destroyScene(String str) {
        StrategyHelper.helper().getCenter().destroyScene(str);
    }

    public void disableAutoTrim(String str) {
        if (TextUtils.isEmpty(str) || this.mInnerDataLoader == null) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            this.mInnerDataLoader.makeFileAutoDeleteFlag(str, 1);
        } finally {
            this.mLock.unlock(ABLock.TYPE_READ);
        }
    }

    public void doParseHosts(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        this.mEnablePreParseHost = 1;
        this.mInnerDataLoader.doParseHosts(strArr);
    }

    public String downloadUrl(String str, @Nullable String str2, String[] strArr) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length < 1) {
            return null;
        }
        return downloadProxyQuery(str, str2, 0L, 0L, strArr, null, null, false, null, -1, -1L, 0);
    }

    public void enableAutoTrim(String str) {
        if (TextUtils.isEmpty(str) || this.mInnerDataLoader == null) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            this.mInnerDataLoader.makeFileAutoDeleteFlag(str, 0);
        } finally {
            this.mLock.unlock(ABLock.TYPE_READ);
        }
    }

    public void focusMedia(String str, int i) {
        if (this.mediaOperateThread == null) {
            StrategyHelper.helper().getCenter().focusMedia(str, i);
            return;
        }
        ArrayList<Object> arrayList = new ArrayList<>();
        arrayList.add(this);
        arrayList.add(str);
        arrayList.add(Integer.valueOf(i));
        this.mediaOperateThread.postMessage(arrayList, 114);
    }

    public void forceRemoveCacheFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            if (this.mEnableHLSProxy != 1 || !this.mDataLoaderHelperAdapter.removeCacheFile(str)) {
                if (this.mInnerDataLoader == null) {
                    TTVideoEngineLog.e(TAG, "mInnerDataLoader == null");
                } else {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                        TTVideoEngineLog.i(TAG, " force remove mdl file. key " + str);
                    }
                    this.mInnerDataLoader.forceRemoveFileCache(str);
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public String generateSubUrlKey(String str, String str2) {
        return AVMDLDataLoader.makeTsFileKey(str, str2);
    }

    public long getAllCacheSize() {
        long allCacheSize = 0;
        if (this.mState != 0 || !this.mLock.tryLock(ABLock.TYPE_READ)) {
            return 0L;
        }
        try {
            if (this.mEnableHLSProxy == 1) {
                long allCacheSize2 = this.mDataLoaderHelperAdapter.getAllCacheSize();
                if (allCacheSize2 > 0) {
                    allCacheSize = allCacheSize2;
                }
            }
            if (this.mInnerDataLoader == null) {
                TTVideoEngineLog.e(TAG, "mInnerDataLoader == null");
            }
            allCacheSize += this.mInnerDataLoader.getAllCacheSize();
        } finally {
            try {
                return allCacheSize;
            } finally {
            }
        }
        return allCacheSize;
    }

    public JSONObject getCDNLog(String str) {
        String cDNLog;
        if (this.mState != 0 || TextUtils.isEmpty(str)) {
            return null;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            try {
                AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
                if (aVMDLDataLoader != null && (cDNLog = aVMDLDataLoader.getCDNLog(str)) != null) {
                    JSONObject jSONObject = new JSONObject(cDNLog);
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                        TTVideoEngineLog.d(TAG, "get cdn log suc" + jSONObject.toString());
                    }
                    return jSONObject;
                }
            } catch (Exception e) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(TAG, "get log exception" + e.toString());
                }
            }
            return null;
        } finally {
            this.mLock.unlock(ABLock.TYPE_READ);
        }
    }

    public long getCacheFileSize(String str) {
        return getCacheSize(str);
    }

    public DataLoaderCacheInfo getCacheInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            if (this.mInnerDataLoader != null && this.mState == 0) {
                DataLoaderCacheInfo hLSCacheInfo = this.mEnableHLSProxy == 1 ? this.mDataLoaderHelperAdapter.getHLSCacheInfo(str) : null;
                return hLSCacheInfo != null ? hLSCacheInfo : _processCacheInfo(this.mInnerDataLoader.getStringCacheInfo(str));
            }
        } finally {
            try {
                return null;
            } finally {
            }
        }
        return null;
    }

    @Deprecated
    public DataLoaderCacheInfo getCacheInfoByFilePath(String str) {
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            if (this.mInnerDataLoader != null) {
                return _processCacheInfo(this.mInnerDataLoader.getStringCacheInfo(TTHelper.keyFromFilePath(this.mContext, str), str));
            }
        } finally {
            try {
                return null;
            } finally {
            }
        }
        return null;
    }

    public DataLoaderCacheInfo getCacheInfoByTimeOut(String str, long j, TimeUnit timeUnit) {
        ABLockWrapper aBLockWrapper;
        DataLoaderCacheInfo dataLoaderCacheInfo_processCacheInfo = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TAG, "****try get cacheinfo lock timeout" + j);
            }
            if (this.mLock.tryLock(ABLock.TYPE_READ, j, timeUnit)) {
                TTVideoEngineLog.d(TAG, "####get cacheinfo lock suc");
                try {
                } catch (Throwable th) {
                    try {
                        TTVideoEngineLog.d(th);
                        aBLockWrapper = this.mLock;
                    } finally {
                        this.mLock.unlock(ABLock.TYPE_READ);
                    }
                }
                if (this.mInnerDataLoader != null && this.mState == 0) {
                    dataLoaderCacheInfo_processCacheInfo = _processCacheInfo(this.mInnerDataLoader.getStringCacheInfo(str));
                    TTVideoEngineLog.d(TAG, "get cacheinfo native end");
                    aBLockWrapper = this.mLock;
                    aBLockWrapper.unlock(ABLock.TYPE_READ);
                }
                TTVideoEngineLog.d(TAG, "get cacheinfo fail mdl not start");
                return null;
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TAG, "####not get cacheinfo lock timeout" + j);
            }
        } catch (InterruptedException e) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TAG, "get cacheinfo interrupt exception:" + e.getLocalizedMessage());
            }
        }
        TTVideoEngineLog.d(TAG, "get cacheinfo all end");
        return dataLoaderCacheInfo_processCacheInfo;
    }

    public long getCacheSize(String str) {
        long cacheSize;
        AVMDLDataLoader aVMDLDataLoader;
        long j = 0;
        if (this.mState != 0) {
            return 0L;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            cacheSize = this.mEnableHLSProxy == 1 ? this.mDataLoaderHelperAdapter.getCacheSize(str) : 0L;
        } finally {
            try {
                return j;
            } finally {
            }
        }
        if (cacheSize <= 0 && (aVMDLDataLoader = this.mInnerDataLoader) != null) {
            long cacheSize2 = aVMDLDataLoader.getCacheSize(str);
            if (cacheSize2 > 0) {
                j = cacheSize2;
            }
            return j;
        }
        return cacheSize;
    }

    @Deprecated
    public long getCacheSizeByFilePath(String str) {
        this.mLock.lock(ABLock.TYPE_READ);
        long j = 0;
        try {
            if (this.mInnerDataLoader != null) {
                long cacheSize = this.mInnerDataLoader.getCacheSize(TTHelper.keyFromFilePath(this.mContext, str), str);
                if (cacheSize > 0) {
                    j = cacheSize;
                }
            }
        } finally {
            try {
                return j;
            } finally {
            }
        }
        return j;
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public String getCheckSumInfo(String str) {
        try {
            if (this.mListener == null || TextUtils.isEmpty(str)) {
                return null;
            }
            return this.mListener.getCheckSumInfo(str);
        } catch (Exception e) {
            if (!TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                return null;
            }
            TTVideoEngineLog.d(e);
            return null;
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public long getContinueCacheSize(String str, int i, long j) {
        AVMDLDataLoader aVMDLDataLoader;
        long j2 = 0;
        if (this.mState != 0) {
            return 0L;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            if (this.mEnableHLSProxy != 1 && (aVMDLDataLoader = this.mInnerDataLoader) != null) {
                long continueCacheSize = aVMDLDataLoader.getContinueCacheSize(str, i, j);
                if (continueCacheSize > 0) {
                    j2 = continueCacheSize;
                }
            }
        } finally {
            try {
                return j2;
            } finally {
            }
        }
        return j2;
    }

    public String getDataLoaderUrl(String str, String str2, String[] strArr, Resolution resolution, String str3) {
        return _proxyUrl(str, str2, 0L, strArr, resolution, str3, null, null, null, false, false, null, 0L, null, -1, null, false, -1);
    }

    public long getDownloadCountByVid(String str) {
        long downloadCount = -1;
        if (this.mState != 0 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            try {
                AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
                if (aVMDLDataLoader != null) {
                    downloadCount = aVMDLDataLoader.getDownloadCount(str);
                }
            } catch (Exception e) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(TAG, "get download count failed:" + e.toString());
                }
            }
            return downloadCount;
        } finally {
            this.mLock.unlock(ABLock.TYPE_READ);
        }
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public long getInt64Value(int i, long j) {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getIntValue(int i) {
        int intValue;
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            switch (i) {
                case 1:
                    intValue = this.mConfigure.mMaxCacheSize;
                    break;
                case 7:
                    intValue = this.mConfigure.mEnableExternDNS;
                    break;
                case 8:
                    intValue = this.mConfigure.mEnableSocketReuse;
                    break;
                case 12:
                    intValue = this.mMdlPreloadStrategy;
                    break;
                case 90:
                    intValue = this.mConfigure.mDNSMainType;
                    break;
                case 100:
                    intValue = this.mConfigure.mMaxTlsVersion;
                    break;
                case 101:
                    intValue = this.mConfigure.mEnableSessionReuse;
                    break;
                case 103:
                    intValue = AVMDLDNSParser.getIntValue(4);
                    break;
                case 105:
                    intValue = AVMDLDNSParser.getIntValue(6);
                    break;
                case 114:
                    intValue = this.mEnablePreParseHost;
                    break;
                case 115:
                    intValue = this.mEnableBackupIP;
                    break;
                case 1001:
                    intValue = this.mConfigure.mEnablePreconnect;
                    break;
                case 1008:
                    intValue = this.mCurrentAccessType;
                    break;
                case 1150:
                    intValue = this.mConfigure.mEnableIOManager;
                    break;
                case DATALOADER_KEY_IS_SUPPORT_HLS /* 9009 */:
                    intValue = this.mSupportHls;
                    break;
                case DATALOADER_KEY_ENABLE_HLS_PROXY /* 9016 */:
                    intValue = this.mEnableHLSProxy;
                    break;
                case DATALOADER_KEY_ENABLE_NOTIFY_ERROR /* 9018 */:
                    intValue = this.mEnableNotifyError;
                    break;
                case DATALOADER_KEY_ENABLE_NOTIFY_NOT_ONLY_NETWORK_ERROR /* 9019 */:
                    intValue = this.mEnableNotOnlyNotifyNetError;
                    break;
                case DATALOADER_KEY_ENABLE_PRELOAD_FIRST_TS /* 9021 */:
                    intValue = this.mEnablePreloadFirstTs;
                    break;
                case DATALOADER_KEY_ENABLE_PRELOAD_ALL_TS /* 9023 */:
                    intValue = this.mEnablePreloadAllTs;
                    break;
                case DATALOADER_KEY_ENABLE_HLS_PROXY_VV_CONTROL_CHECK /* 80001 */:
                    intValue = this.mEnableCheckHLSProxyVVCtrl;
                    break;
                default:
                    intValue = -1;
                    this.mLock.unlock(ABLock.TYPE_READ);
                    return intValue;
            }
            this.mLock.unlock(ABLock.TYPE_READ);
            return intValue;
        } catch (Throwable th) {
            this.mLock.unlock(ABLock.TYPE_READ);
            throw th;
        }
    }

    public long getIoWriteError(String str) {
        if (TextUtils.isEmpty(str) || this.mState != 0) {
            return -1L;
        }
        this.mLock.lock();
        try {
            AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
            if (aVMDLDataLoader != null) {
                long longValueByStr = aVMDLDataLoader.getLongValueByStr(str, 1013);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(TAG, "get io write error code = " + longValueByStr);
                }
                return longValueByStr;
            }
        } finally {
            try {
                return -1L;
            } finally {
            }
        }
        return -1L;
    }

    public DataLoaderListener getListener() {
        return this.mListener;
    }

    public long getLongValue(int i) {
        long j;
        this.mLock.lock(ABLock.TYPE_READ);
        long j2 = -1;
        try {
            if (i != 1003) {
                if (i == 1152) {
                    j = this.mConfigure.mMonitorTimeInternal;
                } else if (i == 1153) {
                    j = this.mConfigure.mMonitorMinAllowLoadSize;
                }
                return j;
            }
            if (this.mEnableMdlProtocol) {
                j2 = this.mMdlProtocolHandle;
            }
            return j2;
        } finally {
            this.mLock.unlock(ABLock.TYPE_READ);
        }
    }

    @Nullable
    public String getMdlInitializeErrorString() {
        String str = this.mInitializeErrorString;
        if (str == null) {
            return null;
        }
        this.mInitializeErrorString = null;
        return str;
    }

    public int getMdlInitializeState() {
        return this.mInitializeState;
    }

    public int getMdlInvalidCode() {
        int i = this.mInvalidCode;
        this.mInvalidCode = IVideoEventLogger.MdlInvalidCode.None.ordinal();
        return i;
    }

    public long getMissReason(int i, String str, String str2, String str3) {
        AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure;
        this.mLock.lock(ABLock.TYPE_READ);
        long j = 0;
        try {
            if (this.mInnerDataLoader != null && ((aVMDLDataLoaderConfigure = this.mConfigure) == null || aVMDLDataLoaderConfigure.mEnableMissReason != 0)) {
                if (i == 0) {
                    str = TTHelper.keyFromFilePath(this.mContext, str);
                } else if (i != 1) {
                    str = null;
                }
                if (str != null) {
                    if (this.mConfigure.mEnableUseGroupId > 0 && !TextUtils.isEmpty(str3)) {
                        str2 = str3;
                    }
                    long missReason = this.mInnerDataLoader.getMissReason(str, str2);
                    if (missReason > 0) {
                        j = missReason;
                    }
                }
            }
        } finally {
            try {
                return j;
            } finally {
            }
        }
        return j;
    }

    public String getNetworkName(long j) {
        int i = (int) j;
        if (i == 0) {
            return "default";
        }
        if (i == 1) {
            return "cellular";
        }
        if (i != 2) {
            return null;
        }
        return "wifi";
    }

    public String getPlayLog(String str) {
        String stringValueByStr = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            try {
                AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
                if (aVMDLDataLoader != null) {
                    stringValueByStr = aVMDLDataLoader.getStringValueByStr(str, 1010);
                }
            } catch (Exception e) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(e);
                }
            }
            return stringValueByStr;
        } finally {
            this.mLock.unlock(ABLock.TYPE_READ);
        }
    }

    public long getPreloadTaskCount() {
        return this.mExecuteTasks.count() + this.mAllPreloadTasks.count() + this.mPreloadTasks.count();
    }

    @Nullable
    public String getPreloadTraceId(String str) {
        String stringValueByStr = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            try {
                AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
                if (aVMDLDataLoader != null) {
                    stringValueByStr = aVMDLDataLoader.getStringValueByStr(str, 1012);
                }
            } catch (Exception e) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(e);
                }
            }
            return stringValueByStr;
        } finally {
            this.mLock.unlock(ABLock.TYPE_READ);
        }
    }

    public int getProbeIntervalMS() {
        return -1;
    }

    public int getProbeType() {
        return 0;
    }

    public String getStringValue(int i) {
        String str;
        AVMDLDataLoader aVMDLDataLoader;
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            try {
            } catch (Exception e) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(e);
                }
            }
            if (i == 0) {
                str = this.mConfigure.mCacheDir;
            } else if (i == 6) {
                if (this.mVersionInfo == null && (aVMDLDataLoader = this.mInnerDataLoader) != null) {
                    this.mVersionInfo = aVMDLDataLoader.getStringValue(11);
                }
                str = this.mVersionInfo;
            } else {
                if (i != 1509) {
                    if (i == 9010) {
                        str = this.mConfigure.mSocketTraingCenterConfigStr;
                    }
                    return null;
                }
                str = this.mConfigure.mCustomUA;
            }
            return str;
        } finally {
            this.mLock.unlock(ABLock.TYPE_READ);
        }
    }

    public boolean isNeedPlayInfo() {
        if (this.mEnableBufferPreload <= 0) {
            return false;
        }
        PreloadUtil preloadUtil = this.mPreloadUtil;
        return preloadUtil.mPlayBufferLowerBound > 0 && preloadUtil.mPlayBufferUpperBound > 0;
    }

    public boolean isNotifyNetworkErrorCodes(int i) {
        return this.mNotifyNetErrors.contains(Integer.valueOf(i));
    }

    public boolean isReportLogEnable() {
        this.mLock.lock(ABLock.TYPE_VOID);
        try {
            return this.mReportLogEnable;
        } finally {
            this.mLock.unlock(ABLock.TYPE_VOID);
        }
    }

    public boolean isRunning() {
        this.mLock.lock(ABLock.TYPE_VOID);
        try {
            return this.mState == 0;
        } finally {
            this.mLock.unlock(ABLock.TYPE_VOID);
        }
    }

    public void moveToScene(String str) {
        StrategyHelper.helper().getCenter().switchToScene(str);
    }

    public void notifyPreloadCancelled(String str, String str2) {
        DataLoaderListenerWrapper dataLoaderListenerWrapper = this.mListener;
        if (dataLoaderListenerWrapper == null) {
            return;
        }
        dataLoaderListenerWrapper.onNotify(8, 0L, 0L, str);
    }

    public void notifyTriggerPreload(long j) {
        DataLoaderListenerWrapper dataLoaderListenerWrapper = this.mListener;
        if (dataLoaderListenerWrapper == null) {
            return;
        }
        dataLoaderListenerWrapper.onNotify(9, 0L, j, "");
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    @SuppressLint({"CI_DefaultLocale"})
    public void onNotify(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) throws JSONException, NumberFormatException, UnsupportedEncodingException {
        TestSpeedListener testSpeedListener;
        DataLoaderTaskItem dataLoaderTaskItemItemForKey;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (aVMDLDataLoaderNotifyInfo == null) {
            return;
        }
        JSONObject jSONObject3 = aVMDLDataLoaderNotifyInfo.jsonLog;
        if (jSONObject3 != null) {
            try {
                if (!jSONObject3.has("app_session_id")) {
                    aVMDLDataLoaderNotifyInfo.jsonLog.put("app_session_id", VideoEventBase.appSessionId);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        int i = aVMDLDataLoaderNotifyInfo.what;
        if (i == 10) {
            VideoEventEngineUploader videoEventEngineUploader = this.mEngineUploader;
            if (videoEventEngineUploader != null) {
                videoEventEngineUploader.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                return;
            }
            DataLoaderListenerWrapper dataLoaderListenerWrapper = this.mListener;
            if (dataLoaderListenerWrapper != null) {
                dataLoaderListenerWrapper.onLogInfo(4, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(TAG, "live loader log msg: " + aVMDLDataLoaderNotifyInfo.logInfo);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 11) {
            VideoEventEngineUploader videoEventEngineUploader2 = this.mEngineUploader;
            if (videoEventEngineUploader2 != null) {
                videoEventEngineUploader2.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                return;
            }
            DataLoaderListenerWrapper dataLoaderListenerWrapper2 = this.mListener;
            if (dataLoaderListenerWrapper2 != null) {
                dataLoaderListenerWrapper2.onLogInfo(5, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                TTVideoEngineLog.d(TAG, "live loader log sample msg: " + aVMDLDataLoaderNotifyInfo.logInfo);
                return;
            }
            return;
        }
        if (i == 24) {
            if (this.mEnableHLSProxy == 1 && this.mDataLoaderHelperAdapter.onLoaderOpen(aVMDLDataLoaderNotifyInfo)) {
                return;
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TAG, "KeyIsTaskOpen " + aVMDLDataLoaderNotifyInfo.logInfo);
            }
            notifyUrlChange(aVMDLDataLoaderNotifyInfo.logInfo);
            DataLoaderListenerWrapper dataLoaderListenerWrapper3 = this.mListener;
            if (dataLoaderListenerWrapper3 != null) {
                dataLoaderListenerWrapper3.onNotify(30, 0L, aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logInfo);
                return;
            }
            return;
        }
        if (i != 50) {
            if (i == 70) {
                JSONObject jSONObject_onHeartBeatFire = _onHeartBeatFire(aVMDLDataLoaderNotifyInfo.jsonLog);
                aVMDLDataLoaderNotifyInfo.jsonLog = jSONObject_onHeartBeatFire;
                VideoEventEngineUploader videoEventEngineUploader3 = this.mEngineUploader;
                if (videoEventEngineUploader3 != null) {
                    videoEventEngineUploader3.onEvent(aVMDLDataLoaderNotifyInfo.logType, jSONObject_onHeartBeatFire);
                    return;
                }
                DataLoaderListenerWrapper dataLoaderListenerWrapper4 = this.mListener;
                if (dataLoaderListenerWrapper4 != null) {
                    dataLoaderListenerWrapper4.onLogInfo(3, aVMDLDataLoaderNotifyInfo.logType, jSONObject_onHeartBeatFire);
                }
                if (this.mUploader != null && this.mReportLogEnable) {
                    this.mUploader.onUplaod(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                }
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(TAG, "heart beat msg: " + aVMDLDataLoaderNotifyInfo.logInfo);
                    return;
                }
                return;
            }
            if (i == 700) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(TAG, "KeyIsSpeedTestSampledByTime  mNeedSpeedTestByTimeInternal:" + this.mNeedSpeedTestByTimeInternal + " code:" + aVMDLDataLoaderNotifyInfo.code);
                }
                if (FeatureManager.hasPermission(FeatureManager.NET_SPEED)) {
                    TestSpeedListener testSpeedListener2 = this.mTestSpeedListener;
                    if (testSpeedListener2 != null) {
                        testSpeedListener2.onNotify(2, aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logInfo, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.logExtraJsonStr);
                    }
                    int i2 = this.mNeedSpeedTestByTimeInternal;
                    int i3 = i2 != 1 ? i2 != 2 ? -1 : 32 : 2;
                    if (this.mListener == null || i3 == -1) {
                        return;
                    }
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("KeyIsSpeedTestSampledByTimenotify by");
                        sb.append(i3 == 2 ? "general" : "timeinternal");
                        sb.append("speed info code:");
                        sb.append(aVMDLDataLoaderNotifyInfo.code);
                        sb.append(" parameter:");
                        sb.append(aVMDLDataLoaderNotifyInfo.parameter);
                        TTVideoEngineLog.d(TAG, sb.toString());
                    }
                    this.mListener.onNotify(i3, aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logInfo);
                    return;
                }
                return;
            }
            if (i == 2000) {
                DataLoaderListenerWrapper dataLoaderListenerWrapper5 = this.mListener;
                if (dataLoaderListenerWrapper5 != null) {
                    dataLoaderListenerWrapper5.onNotify(33, aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logInfo);
                    return;
                }
                return;
            }
            if (i == 702) {
                if (!FeatureManager.hasPermission(FeatureManager.NET_SPEED) || (testSpeedListener = this.mTestSpeedListener) == null || testSpeedListener == null) {
                    return;
                }
                testSpeedListener.onNotify(2, aVMDLDataLoaderNotifyInfo.logInfo);
                return;
            }
            if (i != 703) {
                if (i == 901) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                        TTVideoEngineLog.d("multinetwork", String.format("target network:%d current network:%d", Long.valueOf(aVMDLDataLoaderNotifyInfo.parameter), Long.valueOf(aVMDLDataLoaderNotifyInfo.code)));
                    }
                    String networkName = getNetworkName(aVMDLDataLoaderNotifyInfo.parameter);
                    String networkName2 = getNetworkName(aVMDLDataLoaderNotifyInfo.code);
                    if (TextUtils.isEmpty(networkName) || TextUtils.isEmpty(networkName2) || this.mListener == null) {
                        return;
                    }
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                        TTVideoEngineLog.d("multinetwork", "do callback target: " + networkName + " current: " + networkName2);
                    }
                    this.mListener.onMultiNetworkSwitch(networkName, networkName2);
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                        TTVideoEngineLog.d("multinetwork", "end do callback target: " + networkName + " current: " + networkName2);
                        return;
                    }
                    return;
                }
                if (i == 902) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                        TTVideoEngineLog.d(TAG, "KeyIsFileDeleteSizeByUsedTime size: " + aVMDLDataLoaderNotifyInfo.code);
                    }
                    DataLoaderListenerWrapper dataLoaderListenerWrapper6 = this.mListener;
                    if (dataLoaderListenerWrapper6 != null) {
                        dataLoaderListenerWrapper6.onNotify(31, 0L, aVMDLDataLoaderNotifyInfo.code, null);
                        return;
                    }
                    return;
                }
                switch (i) {
                    case 0:
                        VideoEventEngineUploader videoEventEngineUploader4 = this.mEngineUploader;
                        if (videoEventEngineUploader4 != null) {
                            videoEventEngineUploader4.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                            return;
                        }
                        DataLoaderListenerWrapper dataLoaderListenerWrapper7 = this.mListener;
                        if (dataLoaderListenerWrapper7 != null) {
                            dataLoaderListenerWrapper7.onLogInfo(0, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                        }
                        if (this.mUploader == null || !this.mReportLogEnable) {
                            return;
                        }
                        this.mUploader.onUplaod(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                        return;
                    case 1:
                        VideoEventEngineUploader videoEventEngineUploader5 = this.mEngineUploader;
                        if (videoEventEngineUploader5 != null) {
                            videoEventEngineUploader5.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                            return;
                        }
                        DataLoaderListenerWrapper dataLoaderListenerWrapper8 = this.mListener;
                        if (dataLoaderListenerWrapper8 != null) {
                            dataLoaderListenerWrapper8.onLogInfo(1, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                        }
                        if (this.mUploader == null || !this.mReportLogEnable) {
                            return;
                        }
                        this.mUploader.onUplaod(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                        return;
                    case 2:
                        StrategyHelper.helper().speedInfoUpdate();
                        if (FeatureManager.hasPermission(FeatureManager.NET_SPEED)) {
                            DataLoaderListenerWrapper dataLoaderListenerWrapper9 = this.mListener;
                            if (dataLoaderListenerWrapper9 != null) {
                                dataLoaderListenerWrapper9.onNotify(2, aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logInfo);
                            }
                            reportSpeed(aVMDLDataLoaderNotifyInfo);
                            return;
                        }
                        return;
                    case 3:
                    case 4:
                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                            TTVideoEngineLog.d(TAG, "KeyIsFileCacheProgress log = " + aVMDLDataLoaderNotifyInfo.logInfo + ", task type = " + aVMDLDataLoaderNotifyInfo.parameter + " code = " + ((int) aVMDLDataLoaderNotifyInfo.code));
                        }
                        if (aVMDLDataLoaderNotifyInfo.logInfo != null) {
                            long j = aVMDLDataLoaderNotifyInfo.parameter;
                            if (j != 3) {
                                _progressInfoString(aVMDLDataLoaderNotifyInfo, j == 2);
                                return;
                            }
                            if (this.mEnableHLSProxy == 1) {
                                int i4 = aVMDLDataLoaderNotifyInfo.what;
                                if (i4 == 4) {
                                    zOnDownloadProgress = this.mDataLoaderHelperAdapter.onDownloadCompleted(aVMDLDataLoaderNotifyInfo);
                                } else if (i4 == 3) {
                                    zOnDownloadProgress = this.mDataLoaderHelperAdapter.onDownloadProgress(aVMDLDataLoaderNotifyInfo);
                                }
                            }
                            if (zOnDownloadProgress) {
                                return;
                            }
                            Downloader.getInstance().progress(aVMDLDataLoaderNotifyInfo.logInfo);
                            return;
                        }
                        return;
                    case 5:
                        DataLoaderListenerWrapper dataLoaderListenerWrapper10 = this.mListener;
                        if (dataLoaderListenerWrapper10 != null) {
                            dataLoaderListenerWrapper10.onNotify(20, aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logInfo);
                            return;
                        }
                        return;
                    case 6:
                        try {
                            JSONObject jSONObjectProcess = DataLoaderCDNLog.process(aVMDLDataLoaderNotifyInfo.jsonLog);
                            if (jSONObjectProcess != null) {
                                DataLoaderListenerWrapper dataLoaderListenerWrapper11 = this.mListener;
                                if (dataLoaderListenerWrapper11 != null) {
                                    dataLoaderListenerWrapper11.onNotifyCDNLog(jSONObjectProcess);
                                }
                                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                                    TTVideoEngineLog.d("avmdlcdnlog", "receive log:" + jSONObjectProcess);
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            return;
                        }
                    case 7:
                        if (this.mEnableHLSProxy == 1) {
                            this.mDataLoaderHelperAdapter.onLoaderCancel(aVMDLDataLoaderNotifyInfo);
                            return;
                        }
                        return;
                    case 8:
                        break;
                    default:
                        switch (i) {
                            case 13:
                                DataLoaderListenerWrapper dataLoaderListenerWrapper12 = this.mListener;
                                if (dataLoaderListenerWrapper12 == null || (jSONObject = aVMDLDataLoaderNotifyInfo.jsonLog) == null) {
                                    return;
                                }
                                dataLoaderListenerWrapper12.onLogInfo(0, aVMDLDataLoaderNotifyInfo.logType, jSONObject);
                                return;
                            case 14:
                                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                                    TTVideoEngineLog.i(TAG, "MDL Alog: " + aVMDLDataLoaderNotifyInfo.logInfo);
                                    return;
                                }
                                return;
                            case 15:
                                VideoEventEngineUploader videoEventEngineUploader6 = this.mEngineUploader;
                                if (videoEventEngineUploader6 != null) {
                                    videoEventEngineUploader6.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                    return;
                                }
                                DataLoaderListenerWrapper dataLoaderListenerWrapper13 = this.mListener;
                                if (dataLoaderListenerWrapper13 == null || (jSONObject2 = aVMDLDataLoaderNotifyInfo.jsonLog) == null) {
                                    return;
                                }
                                dataLoaderListenerWrapper13.onLogInfoToMonitor(6, aVMDLDataLoaderNotifyInfo.logType, jSONObject2);
                                return;
                            case 16:
                                DataLoaderListenerWrapper dataLoaderListenerWrapper14 = this.mListener;
                                if (dataLoaderListenerWrapper14 != null) {
                                    dataLoaderListenerWrapper14.onLogInfo(0, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                    return;
                                }
                                return;
                            default:
                                switch (i) {
                                    case 19:
                                        VideoEventEngineUploader videoEventEngineUploader7 = this.mEngineUploader;
                                        if (videoEventEngineUploader7 == null) {
                                            DataLoaderListenerWrapper dataLoaderListenerWrapper15 = this.mListener;
                                            if (dataLoaderListenerWrapper15 != null) {
                                                dataLoaderListenerWrapper15.onLogInfo(7, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                                break;
                                            }
                                        } else {
                                            videoEventEngineUploader7.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                            break;
                                        }
                                        break;
                                    case 20:
                                        break;
                                    case 21:
                                        if (aVMDLDataLoaderNotifyInfo.logInfo != null) {
                                            if (!(this.mEnableHLSProxy == 1 ? this.mDataLoaderHelperAdapter.onDownloadCompleted(aVMDLDataLoaderNotifyInfo) : false)) {
                                                Downloader.getInstance().progress(aVMDLDataLoaderNotifyInfo.logInfo);
                                                break;
                                            }
                                        }
                                        break;
                                    case 22:
                                        String str = aVMDLDataLoaderNotifyInfo.logInfo;
                                        if (str != null) {
                                            Downloader.getInstance().downloadDidSuspened(str);
                                            break;
                                        }
                                        break;
                                    default:
                                        switch (i) {
                                            case 1000:
                                            case 1001:
                                            case 1002:
                                            case 1003:
                                            case 1005:
                                                VideoEventEngineUploader videoEventEngineUploader8 = this.mEngineUploader;
                                                if (videoEventEngineUploader8 == null) {
                                                    DataLoaderListenerWrapper dataLoaderListenerWrapper16 = this.mListener;
                                                    if (dataLoaderListenerWrapper16 != null) {
                                                        dataLoaderListenerWrapper16.onLogInfo(10, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                                    }
                                                    if (this.mUploader != null && this.mReportLogEnable) {
                                                        this.mUploader.onUplaod(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                                        break;
                                                    }
                                                } else {
                                                    videoEventEngineUploader8.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                                    break;
                                                }
                                                break;
                                            case 1004:
                                                VideoEventEngineUploader videoEventEngineUploader9 = this.mEngineUploader;
                                                if (videoEventEngineUploader9 != null) {
                                                    videoEventEngineUploader9.onEventV2(monitorName, aVMDLDataLoaderNotifyInfo.jsonLog);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                                                    TTVideoEngineLog.d(TAG, "NOT DEAL notify info what =  " + aVMDLDataLoaderNotifyInfo.what);
                                                    break;
                                                }
                                                break;
                                        }
                                }
                                return;
                        }
                }
                String str2 = aVMDLDataLoaderNotifyInfo.logInfo;
                if (str2 != null && aVMDLDataLoaderNotifyInfo.parameter == 3) {
                    if (this.mEnableHLSProxy == 1 ? this.mDataLoaderHelperAdapter.onDownloadFail(aVMDLDataLoaderNotifyInfo) : false) {
                        return;
                    }
                    String str3 = aVMDLDataLoaderNotifyInfo.logInfo;
                    Downloader.getInstance().downloadFail(str3, _errorWithCode((int) aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.parameter, str3));
                    return;
                }
                if (str2 != null) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                        TTVideoEngineLog.i(TAG, " task fail log = " + aVMDLDataLoaderNotifyInfo.logInfo + ", code = " + aVMDLDataLoaderNotifyInfo.code + ", task type = " + aVMDLDataLoaderNotifyInfo.parameter);
                    }
                    String[] strArrSplit = aVMDLDataLoaderNotifyInfo.logInfo.split(",");
                    if (strArrSplit.length < 1) {
                        return;
                    }
                    String str4 = strArrSplit[0];
                    if ((this.mEnableHLSProxy == 1 && this.mDataLoaderHelperAdapter.onLoaderFail(aVMDLDataLoaderNotifyInfo)) || (dataLoaderTaskItemItemForKey = this.mAllPreloadTasks.itemForKey(str4)) == null) {
                        return;
                    }
                    DataLoaderTaskQueue dataLoaderTaskQueue = this.mAllPreloadTasks;
                    Error error = new Error(Error.DataLoaderPreload, (int) aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.logInfo);
                    String str5 = TextUtils.isEmpty(dataLoaderTaskItemItemForKey.mVideoId) ? str4 : dataLoaderTaskItemItemForKey.mVideoId;
                    DataLoaderTaskLoadProgress loadProgressByRawKey = PreloadLoadProgressCenter.center().getLoadProgressByRawKey(str5);
                    if (loadProgressByRawKey == null) {
                        loadProgressByRawKey = new DataLoaderTaskLoadProgress();
                    }
                    loadProgressByRawKey.mVideoId = dataLoaderTaskItemItemForKey.mVideoId;
                    loadProgressByRawKey.mTaskType = (int) aVMDLDataLoaderNotifyInfo.parameter;
                    loadProgressByRawKey.setUp(dataLoaderTaskItemItemForKey);
                    loadProgressByRawKey.onError(str4, error);
                    DataLoaderListenerWrapper dataLoaderListenerWrapper17 = this.mListener;
                    if (dataLoaderListenerWrapper17 != null) {
                        dataLoaderListenerWrapper17.onLoadProgress(loadProgressByRawKey);
                    }
                    PreloadLoadProgressCenter.center().putByRawKey(str5, loadProgressByRawKey);
                    if (loadProgressByRawKey.isCacheEnd() || loadProgressByRawKey.isPreloadComplete()) {
                        dataLoaderTaskQueue.popItem(str4);
                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                            TTVideoEngineLog.i(TAG, "pop all task item. videoId = " + dataLoaderTaskItemItemForKey.mVideoId + " key = " + str4);
                        }
                        PreloadLoadProgressCenter.center().removeLoadProgressByRawKey(str5);
                        if (this.mListener != null) {
                            DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = new DataLoaderTaskProgressInfo();
                            dataLoaderTaskProgressInfo.mTaskType = (int) aVMDLDataLoaderNotifyInfo.parameter;
                            dataLoaderTaskProgressInfo.mVideoId = dataLoaderTaskItemItemForKey.mVideoId;
                            dataLoaderTaskProgressInfo.mKey = str4;
                            PreloaderURLItem preloaderURLItem = dataLoaderTaskItemItemForKey.mURLItem;
                            if (preloaderURLItem != null && preloaderURLItem.getFilePath() != null) {
                                dataLoaderTaskProgressInfo.mLocalFilePath = dataLoaderTaskItemItemForKey.mURLItem.getFilePath();
                                dataLoaderTaskProgressInfo.mKey = null;
                            }
                            this.mListener.onTaskProgress(dataLoaderTaskProgressInfo);
                        }
                        if (dataLoaderTaskItemItemForKey.getCallBackListener() == null || aVMDLDataLoaderNotifyInfo.parameter != 2) {
                            return;
                        }
                        PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(3);
                        preLoaderItemCallBackInfo.preloadError = error;
                        preLoaderItemCallBackInfo.loadProgress = loadProgressByRawKey;
                        preLoaderItemCallBackInfo.preloadDataInfo = null;
                        dataLoaderTaskItemItemForKey.getCallBackListener().preloadItemInfo(preLoaderItemCallBackInfo);
                    }
                }
            }
        }
    }

    @Override // com.ss.ttvideoengine.portrait.PortraitChangeListener
    public void onPortraitChange(String str, Object obj) throws JSONException {
        String string;
        if (this.mInnerDataLoader == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, obj);
            string = jSONObject.toString();
        } catch (JSONException e) {
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(e);
            }
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(TAG, "onPortraitChange enginePortait: " + string);
        }
        this.mInnerDataLoader.setStringValue(AVMDLDataLoader.KeyIsEnginePortraitUpdateStr, string);
    }

    @Override // com.ss.mediakit.medialoader.AVMDLStartCompleteListener
    public void onStartComplete() {
        this.mInnerDataloaderStartComplete = true;
        updateSettings();
        if (this.mInitializeState == IVideoEventLogger.MdlInitializeState.Initializing.ordinal()) {
            this.mInitializeState = IVideoEventLogger.MdlInitializeState.InitializeComplete.ordinal();
        }
        TTVideoEngineLog.d(TAG, "MediaDataLoader start complete");
        int currentAccessType = TTNetWorkListener.getInstance().getCurrentAccessType();
        this.mCurrentAccessType = currentAccessType;
        AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
        if (aVMDLDataLoader != null) {
            aVMDLDataLoader.setIntValue(AVMDLDataLoader.KeyIsNetworkAccessType, currentAccessType);
            if (!StrategyHelper.helper().isRunning()) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(TAG, "strategy center running failed, set mdl preload strategy back " + this.mMdlOldPreloadStrategy);
                }
                this.mInnerDataLoader.setIntValue(1030, this.mMdlOldPreloadStrategy);
            }
        }
        if (this.mEnableHLSProxy == 1) {
            this.mDataLoaderHelperAdapter.onMDLStartComplete();
            this.mHLSProxyValid = this.mDataLoaderHelperAdapter.isHlsProxyValid();
        }
        DataLoaderListenerWrapper dataLoaderListenerWrapper = this.mListener;
        if (dataLoaderListenerWrapper != null) {
            dataLoaderListenerWrapper.onNotify(11, 0L, 0L, "mdl start complete");
        }
        this.mListener.onStartComplete();
    }

    @Deprecated
    public void p2pPredown(String str) {
    }

    public float playTaskProgress() {
        return -1.0f;
    }

    public void preConnect(String str) {
        if (this.mState != 0 || TextUtils.isEmpty(str)) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            Uri uri = Uri.parse(str);
            int port = uri.getPort();
            if (port == -1) {
                port = str.startsWith("https") ? 443 : 80;
            }
            AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
            if (aVMDLDataLoader != null) {
                aVMDLDataLoader.preConnectByHost(uri.getHost(), port);
            }
            this.mLock.unlock(ABLock.TYPE_READ);
        } catch (Throwable th) {
            this.mLock.unlock(ABLock.TYPE_READ);
            throw th;
        }
    }

    public String proxyUrl(String str, String str2) {
        return proxyUrl(str, str, new String[]{str2}, null, null);
    }

    public long quickQueryCacheFileSize(String str) {
        long cacheSize;
        AVMDLDataLoader aVMDLDataLoader;
        long j = 0;
        if (this.mState != 0) {
            return 0L;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            cacheSize = this.mEnableHLSProxy == 1 ? this.mDataLoaderHelperAdapter.getCacheSize(str) : 0L;
        } finally {
            try {
                return j;
            } finally {
            }
        }
        if (cacheSize <= 0 && (aVMDLDataLoader = this.mInnerDataLoader) != null) {
            long jQuickQueryCacheSize = aVMDLDataLoader.quickQueryCacheSize(str);
            if (jQuickQueryCacheSize > 0) {
                j = jQuickQueryCacheSize;
            }
            return j;
        }
        return cacheSize;
    }

    public void removeAllPreloadMedia(String str, int i) {
        _ml_removeAllMedias(str, i);
    }

    public void removeCacheFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            if (this.mEnableHLSProxy != 1 || !this.mDataLoaderHelperAdapter.removeCacheFile(str)) {
                if (this.mInnerDataLoader == null) {
                    TTVideoEngineLog.e(TAG, "mInnerDataLoader == null");
                } else {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                        TTVideoEngineLog.i(TAG, "remove mdl file. key " + str);
                    }
                    this.mInnerDataLoader.removeFileCache(str);
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public void removeDownloadFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            if (this.mEnableHLSProxy != 1 || !this.mDataLoaderHelperAdapter.removeDownloadFile(str)) {
                if (this.mInnerDataLoader == null) {
                    TTVideoEngineLog.e(TAG, "mInnerDataLoader == null");
                } else {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                        TTVideoEngineLog.i(TAG, "remove mdl file, download key " + str);
                    }
                    this.mInnerDataLoader.removeFileCache(str);
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public void removeListener(DataLoaderListener2 dataLoaderListener2) {
        this.mListener.removeListener(dataLoaderListener2);
    }

    public void removeMedia(String str, String str2) {
        _ml_removeMedia(str, str2);
    }

    public void removePreloadMedia(PreloadMedia preloadMedia, String str) {
    }

    public void removePriorityPreloadTask(String str) {
        if (str != null) {
            if (this.mediaOperateThread == null) {
                _doMl_removePriorityTask(str);
                return;
            }
            ArrayList<Object> arrayList = new ArrayList<>();
            arrayList.add(this);
            arrayList.add(str);
            this.mediaOperateThread.postMessage(arrayList, 116);
        }
    }

    @Nullable
    public void resetPreloadTraceId(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            try {
                if (this.mInnerDataLoader != null && this.mState == 0) {
                    this.mInnerDataLoader.resetPreloadTraceId(str);
                }
            } catch (Exception e) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(e);
                }
            }
        } finally {
            this.mLock.unlock(ABLock.TYPE_READ);
        }
    }

    public void resumeFileWriteIO() {
        if (this.mState != 0) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
            if (aVMDLDataLoader != null) {
                aVMDLDataLoader.resumeFileWriteIO();
            }
        } finally {
            this.mLock.unlock(ABLock.TYPE_READ);
        }
    }

    public void resumePreconnect() {
        if (this.mInnerDataLoader == null) {
            TTVideoEngineLog.e(TAG, "need start mdl first");
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        this.mInnerDataLoader.resumePreConnect();
        this.mLock.unlock(ABLock.TYPE_READ);
    }

    public void setBackUpIP(String str, String str2) {
        AVMDLDNSParser.getInstance().setBackUpIP(str, str2);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.mEnableBackupIP = 1;
    }

    public void setCacheInfoLists(String[] strArr, long[] jArr) {
        TTVideoEngineLog.d(TAG, "setcustom paths and maxcaches ");
        this.mLock.lock(ABLock.TYPE_WRITE);
        try {
            this.mConfigure.setCacheInfoList(strArr, jArr);
        } finally {
            this.mLock.unlock(ABLock.TYPE_WRITE);
        }
    }

    public void setClassLoader(ClassLoader classLoader) {
        if (classLoader == null) {
            TTVideoEngineLog.d(TAG, "class loader null");
            return;
        }
        this.mLock.lock(ABLock.TYPE_WRITE);
        try {
            if (this.mClasssLoader == null) {
                this.mClasssLoader = classLoader;
            }
            this.mLock.unlock(ABLock.TYPE_WRITE);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TAG, "set class loader end" + classLoader);
            }
        } catch (Throwable th) {
            this.mLock.unlock(ABLock.TYPE_WRITE);
            throw th;
        }
    }

    public void setContext(Context context) {
        if (context == null) {
            TTVideoEngineLog.d(TAG, "set context null");
            return;
        }
        this.mLock.lock(ABLock.TYPE_WRITE);
        try {
            if (this.mContext == null) {
                SettingsHelper.helper().setContext(context);
                SettingsHelper.helper().loadMDLCache();
            }
            this.mContext = context;
            this.mLock.unlock(ABLock.TYPE_WRITE);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TAG, "set context end" + context);
            }
        } catch (Throwable th) {
            this.mLock.unlock(ABLock.TYPE_WRITE);
            throw th;
        }
    }

    public synchronized void setEngineUploader(VideoEventEngineUploader videoEventEngineUploader) {
        this.mEngineUploader = videoEventEngineUploader;
    }

    public void setIntValue(int i, int i2) {
        this.mLock.lock(ABLock.TYPE_READ);
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(TAG, "setIntValue key = " + i + ", value = " + i2);
        }
        try {
            try {
                if (i == 1) {
                    this.mConfigure.mMaxCacheSize = i2;
                } else if (i == 2) {
                    this.mConfigure.mRWTimeOut = i2;
                } else if (i == 3) {
                    this.mConfigure.mOpenTimeOut = i2;
                } else if (i == 4) {
                    this.mConfigure.mTryCount = i2;
                } else if (i == 5) {
                    this.mConfigure.mLoaderType = i2;
                    if (FeatureManager.hasPermission("pcdn") && i2 > 0) {
                        this.mNeedDLLoadP2PLib = 1;
                    }
                } else if (i == 7) {
                    this.mConfigure.mEnableExternDNS = i2;
                } else if (i == 8) {
                    this.mConfigure.mEnableSocketReuse = i2;
                } else if (i == 9) {
                    this.mConfigure.mSocketIdleTimeOut = i2;
                } else if (i == 55) {
                    this.mConfigure.mMaxCacheAge = i2;
                } else if (i == 56) {
                    this.mConfigure.mEnableMaxCacheAgeForAllDir = i2;
                } else if (i == 60) {
                    this.mConfigure.mEnablePreloadReUse = i2;
                } else if (i == 61) {
                    this.mHeartBeatInterval = i2;
                } else if (i == 100) {
                    this.mConfigure.mMaxTlsVersion = i2;
                } else if (i != 101) {
                    switch (i) {
                        case 11:
                            this.mConfigure.mPreloadParallelNum = i2;
                            AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
                            if (aVMDLDataLoader != null) {
                                aVMDLDataLoader.setIntValue(102, i2);
                                break;
                            }
                            break;
                        case 12:
                            if (i2 >= 100) {
                                AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure = this.mConfigure;
                                this.mMdlOldPreloadStrategy = aVMDLDataLoaderConfigure.mPreloadStrategy;
                                aVMDLDataLoaderConfigure.mPreloadStrategy = 100;
                            } else {
                                AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure2 = this.mConfigure;
                                this.mMdlOldPreloadStrategy = aVMDLDataLoaderConfigure2.mPreloadStrategy;
                                aVMDLDataLoaderConfigure2.mPreloadStrategy = i2;
                            }
                            this.mMdlPreloadStrategy = i2;
                            if (i2 == 200) {
                                this.mConfigure.mEnableIOManager = 1;
                                break;
                            }
                            break;
                        case 13:
                            this.mConfigure.mCheckSumLevel = i2;
                            break;
                        case 14:
                            this.mConfigure.mTestSpeedTypeVersion = i2;
                            break;
                        case 15:
                            this.mNeedDLLoadP2PLib = i2;
                            break;
                        default:
                            switch (i) {
                                case 17:
                                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                                        TTVideoEngineLog.i(TAG, "set write file notify intervalMS " + i2);
                                    }
                                    this.mConfigure.mWriteFileNotifyIntervalMS = i2;
                                    break;
                                case 18:
                                    this.mPreloadTaskIgnorePlayerStall = i2;
                                    break;
                                case 19:
                                    this.mFloatSize = i2;
                                    break;
                                case 20:
                                    this.mPreloadPreConnect = i2;
                                    break;
                                case 21:
                                    this.mConfigure.mEnableDownloaderLog = i2;
                                    break;
                                case 22:
                                    this.mConfigure.mEnableTTNetLoader = i2;
                                    break;
                                case 23:
                                    this.mConfigure.mTTNetLoaderCronetBufSizeKB = i2;
                                    break;
                                case 24:
                                    this.mConfigure.mEnableTTQuicHeLoader = i2;
                                    break;
                                case 25:
                                    this.mConfigure.mEnableTTQuicHeLoaderCheckWithNetworkType = i2;
                                    break;
                                case 50:
                                    this.mConfigure.mIsCloseFileCache = i2;
                                    break;
                                case 80:
                                    this.mConfigure.mPreloadWaitListType = i2;
                                    break;
                                case 103:
                                    AVMDLDNSParser.setIntValue(4, i2);
                                    break;
                                case 104:
                                    AVMDLDNSParser.setIntValue(5, i2);
                                    break;
                                case 105:
                                    AVMDLDNSParser.setIntValue(6, i2);
                                    break;
                                case 106:
                                    AVMDLDNSParser.setIntValue(7, i2);
                                    break;
                                case 112:
                                    this.mConfigure.mSpeedSampleInterval = i2;
                                    break;
                                case 113:
                                    this.mConfigure.mGlobalSpeedSampleInterval = i2;
                                    AVMDLDataLoader aVMDLDataLoader2 = this.mInnerDataLoader;
                                    if (aVMDLDataLoader2 != null) {
                                        aVMDLDataLoader2.setIntValue(AVMDLDataLoader.KeyIsSetGlobalSpeedSampleInterval, i2);
                                        break;
                                    }
                                    break;
                                case 119:
                                    SettingsHelper.helper().setEnable(i2);
                                    break;
                                case 121:
                                    this.mConfigure.mUseNewSpeedTestForSingle = i2;
                                    break;
                                case 123:
                                    if (i2 > 0) {
                                        this.mConfigure.mDeviceScoreEx = i2;
                                        break;
                                    }
                                    break;
                                case 200:
                                    this.mConfigure.mEnableEventInfo = i2;
                                    break;
                                case 301:
                                    this.mConfigure.mEnableDomainSpeed = i2;
                                    break;
                                case 302:
                                    this.mConfigure.mEnableDomainSpeedByRange = i2;
                                    break;
                                case 303:
                                    this.mConfigure.mDomainSpeedTtl = i2;
                                    break;
                                case 500:
                                    this.mConfigure.mLiveP2pAllow = i2;
                                    break;
                                case 501:
                                    this.mConfigure.mLiveLoaderType = i2;
                                    break;
                                case 502:
                                    this.mConfigure.mLiveLoaderEnable = i2;
                                    break;
                                case 505:
                                    this.mConfigure.mLiveWatchDurationThreshold = i2;
                                    break;
                                case 506:
                                    this.mConfigure.mLiveCacheThresholdHttpToP2p = i2;
                                    break;
                                case 507:
                                    this.mConfigure.mLiveCacheThresholdP2pToHttp = i2;
                                    break;
                                case 508:
                                    this.mConfigure.mLiveMaxTrySwitchP2pTimes = i2;
                                    break;
                                case 509:
                                    this.mConfigure.mLiveWaitP2pReadyThreshold = i2;
                                    break;
                                case 510:
                                    this.mConfigure.mLiveMobileUploadAllow = i2;
                                    break;
                                case 511:
                                    this.mConfigure.mLiveMobileDownloadAllow = i2;
                                    break;
                                case 512:
                                    this.mConfigure.mAlogEnable = i2;
                                    AVMDLDataLoader aVMDLDataLoader3 = this.mInnerDataLoader;
                                    if (aVMDLDataLoader3 != null) {
                                        aVMDLDataLoader3.setIntValue(AVMDLDataLoader.KeyIsAlogEnable, i2);
                                        break;
                                    }
                                    break;
                                case 513:
                                    this.mConfigure.mLiveRecvDataTimeout = i2;
                                    break;
                                case 1000:
                                    if (this.mEnableNetworkChangedListen == 1) {
                                        clearNetinfoCache();
                                        AVMDLDataLoader aVMDLDataLoader4 = this.mInnerDataLoader;
                                        if (aVMDLDataLoader4 != null) {
                                            aVMDLDataLoader4.setIntValue(AVMDLDataLoader.KeyIsNetworkChanged, 1);
                                            break;
                                        }
                                    }
                                    break;
                                case 1001:
                                    this.mConfigure.mEnablePreconnect = i2;
                                    break;
                                case 1002:
                                    this.mConfigure.mPreconnectNum = i2;
                                    break;
                                case 1004:
                                    if (i2 == 0) {
                                        z = false;
                                    }
                                    this.mInvalidMdlProcotol = z;
                                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                                        TTVideoEngineLog.i(TAG, "setIntValue: mInvalidMdlProcotol: " + this.mInvalidMdlProcotol);
                                        break;
                                    }
                                    break;
                                case 1005:
                                    if (!FeatureManager.hasPermission(FeatureManager.NATIVE_MDL)) {
                                        break;
                                    } else {
                                        if (i2 != 1) {
                                            z = false;
                                        }
                                        this.mEnableMdlProtocol = z;
                                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                                            TTVideoEngineLog.i(TAG, "config DATALOADER_KEY_SET_MDL_PROTOCOL_ENABLE: " + this.mEnableMdlProtocol);
                                            break;
                                        }
                                    }
                                    break;
                                case 1006:
                                    this.mConfigure.mRingBufferSizeKB = i2;
                                    break;
                                case 1007:
                                    this.mConfigure.mEnableFileCacheV2 = i2;
                                    break;
                                case 1009:
                                    this.mConfigure.mEnableFileRingBuffer = i2;
                                    break;
                                case 1010:
                                    this.mConfigure.mEnableUseFileExtendLoaderBuffer = i2;
                                    break;
                                case 1011:
                                    this.mEnableNetworkChangedListen = i2;
                                    break;
                                case 1012:
                                    this.mEnableFirstNativeMDL = i2;
                                    break;
                                case 1013:
                                    if (i2 != 1) {
                                        z = false;
                                    }
                                    this.mCloseLocalServer = z;
                                    break;
                                case 1100:
                                    this.mEnableReportSpeed = i2;
                                    break;
                                case 1101:
                                    this.mConfigure.mEnableLoaderPreempt = i2;
                                    break;
                                case 1102:
                                    this.mConfigure.mAccessCheckLevel = i2;
                                    break;
                                case 1103:
                                    this.mConfigure.mNextDownloadThreshold = i2;
                                    break;
                                case 1104:
                                    AVMDLDataLoader aVMDLDataLoader5 = this.mInnerDataLoader;
                                    if (aVMDLDataLoader5 != null) {
                                        aVMDLDataLoader5.setIntValue(AVMDLDataLoader.KeyIsNetworkAccessType, i2);
                                        break;
                                    }
                                    break;
                                case 1105:
                                    this.mConfigure.mSocketSendBufferKB = i2;
                                    break;
                                case 1108:
                                    this.mConfigure.mEnableSyncDnsForPcdn = i2;
                                    break;
                                case 1109:
                                    AVMDLDataLoader aVMDLDataLoader6 = this.mInnerDataLoader;
                                    if (aVMDLDataLoader6 != null) {
                                        aVMDLDataLoader6.setIntValue(AVMDLDataLoader.KeyIsSetBackupLoaderType, i2);
                                        break;
                                    }
                                    break;
                                case 1110:
                                    this.mConfigure.mXYLibValue = i2;
                                    break;
                                case 1111:
                                    this.mConfigure.mCheckPreloadLevel = i2;
                                    break;
                                case 1112:
                                    this.mNeedSpeedTestByTimeInternal = i2;
                                    break;
                                case 1113:
                                    if (i2 == 0) {
                                        z = false;
                                    }
                                    this.mAudioPreloadFirst = z;
                                    break;
                                case 1115:
                                    this.mConfigure.mMaxIPV6Num = i2;
                                    break;
                                case 1116:
                                    this.mConfigure.mMaxIPV4Num = i2;
                                    break;
                                case 1117:
                                    this.mConfigure.mForbidByPassCookie = i2;
                                    break;
                                case 1118:
                                    this.mConfigure.mEnableLazyBufferpool = i2;
                                    break;
                                case 1119:
                                    this.mConfigure.mSessionTimeout = i2;
                                    break;
                                case 1120:
                                    this.mConfigure.mEnableNewBufferpool = i2;
                                    break;
                                case 1121:
                                    this.mConfigure.mNewBufferPoolBlockSize = i2;
                                    break;
                                case 1122:
                                    this.mConfigure.mNewBufferPoolResidentSize = i2;
                                    break;
                                case 1123:
                                    this.mConfigure.mNewBufferPoolGrowBlockCount = i2;
                                    break;
                                case 1124:
                                    this.mConfigure.mEnablePlayInfoCache = i2;
                                    break;
                                case 1125:
                                    this.mConfigure.mControlCDNRangeType = i2;
                                    break;
                                case 1126:
                                    this.mConfigure.mEnableP2PPreDown = i2;
                                    break;
                                case 1127:
                                    this.mConfigure.mEnablePlayLog = i2;
                                    break;
                                case 1128:
                                    this.mConfigure.mEnableNetScheduler = i2;
                                    break;
                                case 1129:
                                    this.mConfigure.mNetSchedulerBlockAllNetErr = i2;
                                    break;
                                case 1130:
                                    this.mConfigure.mNetSchedulerBlockErrCount = i2;
                                    break;
                                case 1131:
                                    this.mConfigure.mNetSChedulerBlockDurationMs = i2;
                                    break;
                                case 1132:
                                    this.mConfigure.mFirstRangeLeftThreshold = i2;
                                    break;
                                case 1133:
                                    this.mConfigure.mIsAllowTryTheLastUrl = i2;
                                    break;
                                case 1134:
                                    this.mConfigure.mEnableCacheReqRange = i2;
                                    break;
                                case 1135:
                                    this.mConfigure.mEnableLoaderSeek = i2;
                                    break;
                                case 1136:
                                    this.mConfigure.mP2PPreDownPeerCount = i2;
                                    break;
                                case 1137:
                                    this.mConfigure.mEnableDynamicTimeout = i2;
                                    break;
                                case 1138:
                                    this.mConfigure.mSocketInitialTimeout = i2;
                                    break;
                                case 1139:
                                    this.mConfigure.mMaxSocketReuseCount = i2;
                                    break;
                                case 1140:
                                    AVMDLDNSParser.setIntValue(10, i2);
                                    break;
                                case 1141:
                                    AVMDLDNSParser.setIntValue(2, i2);
                                    this.mConfigure.mDefaultExpiredTime = i2;
                                    break;
                                case 1143:
                                    this.mConfigure.mP2PFirstRangeLoaderType = i2;
                                    break;
                                case DATALOADER_KEY_INT_MAX_ALIVE_HOST_NUM /* 1145 */:
                                    this.mConfigure.mMaxAliveHostNum = i2;
                                    break;
                                case DATALOADER_KEY_INT_FILE_EXTEND_SIZE /* 1146 */:
                                    this.mConfigure.mFileExtendSizeKB = i2;
                                    break;
                                case DATALOADER_KEY_INT_MIN_ALLOW_SPEED /* 1147 */:
                                    this.mConfigure.mMinAllowSpeed = i2;
                                    break;
                                case DATALOADER_KEY_INT_BLOCK_HOST_ERR_IP_COUNT /* 1148 */:
                                    this.mConfigure.mNetSchedulerBlockHostIpErrCount = i2;
                                    break;
                                case 1150:
                                    if (FeatureManager.hasPermission("strategy_center")) {
                                        this.mConfigure.mEnableIOManager = i2;
                                        break;
                                    }
                                    break;
                                case 1151:
                                    this.mConfigure.mEnableOwnVDPPreloadNotify = i2;
                                    break;
                                case 1154:
                                    this.mEnableMdlV2 = i2;
                                    this.mDidConfigMdlV2 = true;
                                    break;
                                case 1155:
                                    this.mEnableSplitPreload = i2;
                                    break;
                                case 1156:
                                    if (i2 > 0) {
                                        this.mPreloadUtil.mPlayBufferLowerBound = i2;
                                        break;
                                    }
                                    break;
                                case 1157:
                                    if (i2 > 0) {
                                        this.mPreloadUtil.mPlayBufferUpperBound = i2;
                                        break;
                                    }
                                    break;
                                case 1158:
                                    this.mConfigure.mMaxFileMemCacheSize = i2;
                                    break;
                                case 1159:
                                    this.mConfigure.mMaxFileMemCacheNum = i2;
                                    break;
                                case 1160:
                                    if (i2 >= 0) {
                                        this.mConfigure.mEnableEarlyData = i2;
                                        break;
                                    }
                                    break;
                                case 1161:
                                    if (i2 > 0) {
                                        this.mConfigure.mSocketRecvBufferSize = i2;
                                        break;
                                    }
                                    break;
                                case 1162:
                                    if (i2 > 0) {
                                        this.mConfigure.mEnableSpeedPredict = i2;
                                        break;
                                    }
                                    break;
                                case 1163:
                                    this.mEnableBufferPreload = i2;
                                    break;
                                case 1164:
                                    this.mConfigure.mEnableUseOriginalUrl = i2;
                                    break;
                                case 1166:
                                    this.mConfigure.mEnableLoaderLogExtractUrls = i2;
                                    break;
                                case 1167:
                                    this.mConfigure.mMaxLoaderLogNum = i2;
                                    break;
                                case 1168:
                                    this.mConfigure.mCheckContentTypeMethod = i2;
                                    break;
                                case 1169:
                                    this.mConfigure.mCloseThreadPool = i2;
                                    break;
                                case DATALOADER_KEY_ENABLE_UPDATE_NET_STATUS /* 1170 */:
                                    this.mEnableSetMDLNetStatus = i2;
                                    break;
                                case DATALOADER_KEY_INT_ENABLE_SPEED_ENGINE /* 1171 */:
                                    if (i2 > 0) {
                                        this.mConfigure.mEnableSpeedEngine = i2;
                                        break;
                                    }
                                    break;
                                case DATALOADER_KEY_INT_ENABLE_SPEED_REPORT /* 1172 */:
                                    if (i2 > 0) {
                                        this.mConfigure.mEnableSpeedReport = i2;
                                        break;
                                    }
                                    break;
                                case 1501:
                                    this.mConfigure.mEnableCellularUp = i2;
                                    break;
                                case 1503:
                                    this.mDashAudioPreloadMinSize = i2;
                                    break;
                                case 1504:
                                    this.mDashAudioPreloadRatio = i2;
                                    break;
                                case 1505:
                                    this.mEnableStrategyCenterCancelAll = i2;
                                    break;
                                case DATALOADER_KEY_INT_PRELOAD_CHECK_URL /* 1513 */:
                                    this.mEnableCheckPreloadUrls = i2;
                                    break;
                                case DATALOADER_KEY_INT_COOKIE_TOKEN_CHECK_LEVEL /* 1514 */:
                                    this.mConfigure.mGetCookieTokenLevel = i2;
                                    break;
                                case DATALOADER_KEY_INT_ENABLE_BYTEMEDIANETLOADER /* 1701 */:
                                    this.mConfigure.mEnableByteMediaNetLoader = i2;
                                    break;
                                case 2000:
                                    this.mConfigure.mEnableStorageModule = i2;
                                    break;
                                case 2001:
                                    this.mConfigure.mStoPlayDldWinSizeKBNM = i2;
                                    break;
                                case 2002:
                                    this.mConfigure.mStoPlayDldWinSizeKBLS = i2;
                                    break;
                                case 2003:
                                    this.mConfigure.mStoRingBufferSizeKB = i2;
                                    break;
                                case 2004:
                                    this.mConfigure.mStoIoWriteLimitKBTh1 = i2;
                                    break;
                                case 2005:
                                    this.mConfigure.mStoIoWriteLimitKBTh2 = i2;
                                    break;
                                case 2006:
                                    this.mConfigure.mStoMaxIdleTimeSec = i2;
                                    break;
                                case 2008:
                                    if (i2 >= 0) {
                                        this.mConfigure.mThreadStackSizeLevel = i2;
                                        break;
                                    }
                                    break;
                                case 2009:
                                    if (i2 > 0) {
                                        this.mConfigure.mThreadPoolMinCount = i2;
                                        break;
                                    }
                                    break;
                                case 2010:
                                    if (i2 > 0) {
                                        this.mConfigure.mEnableThreadPoolCheckIdle = i2;
                                        break;
                                    }
                                    break;
                                case 2011:
                                    if (i2 > 0) {
                                        this.mConfigure.mThreadPoolTTLSecond = i2;
                                        break;
                                    }
                                    break;
                                case 2012:
                                    if (i2 > 0) {
                                        this.mConfigure.mMaxIpNum = i2;
                                        break;
                                    }
                                    break;
                                case 2013:
                                    this.mConfigure.mNonBlockRangeMode = i2;
                                    break;
                                case 2014:
                                    this.mConfigure.mNonBlockRangeMaxSizeKB = i2;
                                    break;
                                case 2015:
                                    if (i2 >= 0) {
                                        this.mConfigure.mNetUnreachableStopRetry = i2;
                                        break;
                                    }
                                    break;
                                case 2016:
                                    if (i2 >= 0) {
                                        this.mConfigure.mEnableWaitNetReachable = i2;
                                        break;
                                    }
                                    break;
                                case 2017:
                                    this.mConfigure.mEnableFileMutexOptimize = i2;
                                    break;
                                case 2018:
                                    if (i2 > 0) {
                                        this.mConfigure.mSkipCDNBeforeExpiredSec = i2;
                                        break;
                                    }
                                    break;
                                case 2019:
                                    if (i2 > 0) {
                                        this.mConfigure.mNetUnreachableTimeout = i2;
                                        break;
                                    }
                                    break;
                                case 2020:
                                case 2021:
                                    if (i2 >= 1 && i2 <= 32) {
                                        if (TextUtils.isEmpty(this.mConfigure.mP2PCostTag)) {
                                            this.mConfigure.mP2PCostTag = Integer.toString(i2);
                                        } else {
                                            StringBuilder sb = new StringBuilder();
                                            AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure3 = this.mConfigure;
                                            sb.append(aVMDLDataLoaderConfigure3.mP2PCostTag);
                                            sb.append(AbstractJsonLexerKt.COMMA);
                                            sb.append(Integer.toString(i2));
                                            aVMDLDataLoaderConfigure3.mP2PCostTag = sb.toString();
                                        }
                                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                                            TTVideoEngineLog.d(TAG, "cur p2p cost tag is: " + this.mConfigure.mP2PCostTag);
                                            break;
                                        }
                                    }
                                    break;
                                case DATALOADER_KEY_INT_IGNORE_TEXT_PLAIN_SPEED_TEST /* 2022 */:
                                    if (i2 > 0) {
                                        this.mConfigure.mIgnoreTextSpeedTest = i2;
                                        break;
                                    }
                                    break;
                                case DATALOADER_KEY_INT_OPTIMIZE_RANGE /* 2023 */:
                                    if (i2 > 0) {
                                        this.mConfigure.mEnableOptimizeRange = i2;
                                        break;
                                    }
                                    break;
                                case DATALOADER_KEY_INT_NET_LOG_MAX_SIZE /* 2024 */:
                                    if (i2 > 0) {
                                        this.mConfigure.mDownLogMaxSize = i2;
                                        break;
                                    }
                                    break;
                                case DATALOADER_KEY_INT_CHECK_CACHE_DIR /* 2025 */:
                                    this.mConfigure.mCheckCacheDir = i2;
                                    break;
                                case DATALOADER_KEY_INT_ENABLE_USE_GROUP_ID /* 2026 */:
                                    this.mConfigure.mEnableUseGroupId = i2;
                                    break;
                                case DATALOADER_KEY_INT_DISABLE_RECENT_CACHE /* 2027 */:
                                    this.mConfigure.mDisableRecentCache = i2;
                                    break;
                                case DATALOADER_KEY_INT_UPDATE_FILE_INTERNAL /* 2028 */:
                                    this.mConfigure.mUpdateCacheFileInternal = i2;
                                    break;
                                case DATALOADER_KEY_INT_ENABLE_MISS_REASON /* 2031 */:
                                    this.mConfigure.mEnableMissReason = i2;
                                    break;
                                case DATALOADER_KEY_INT_PRELOAD_INFO_RECORD_MAX_COUNT /* 2032 */:
                                    this.mConfigure.mPreloadInfoRecordMaxCnt = i2;
                                    break;
                                case DATALOADER_KEY_INT_ENABLE_TRACEID_PRELOAD_LOG /* 2033 */:
                                    this.mConfigure.mEnableTraceIdPreloadLog = i2;
                                    break;
                                case DATALOADER_KEY_INT_SESSION_CACHE_INTERVAL /* 2034 */:
                                    this.mConfigure.mSessionCacheInterval = i2;
                                    break;
                                case DATALOADER_KEY_INT_FILEMANAGER_INTERVAL /* 2035 */:
                                    this.mConfigure.mFileManagerInterval = i2;
                                    break;
                                case DATALOADER_KEY_ENABLE_ENGINE_PORTRAIT /* 2036 */:
                                    this.mConfigure.mEnableEnginePortrait = i2;
                                    break;
                                case DATALOADER_KEY_ENABLE_CUSTOMDIR_SEARCH_ALL_PATH /* 2037 */:
                                    this.mConfigure.mEnableCustomDirSearchAllPath = i2;
                                    break;
                                case 2100:
                                    if (i2 >= 0) {
                                        this.mConfigure.mEnableP2pUpload = i2;
                                        break;
                                    }
                                    break;
                                case DATALOADER_KEY_INT_DEV_DISK_SIZE_MB /* 2102 */:
                                    if (i2 >= 0) {
                                        this.mConfigure.mDevDiskSizeMB = i2;
                                        break;
                                    }
                                    break;
                                case DATALOADER_KEY_INT_DEV_MEMORY_SIZE_MB /* 2104 */:
                                    if (i2 >= 0) {
                                        this.mConfigure.mDevMemorySizeMB = i2;
                                        break;
                                    }
                                    break;
                                case DATALOADER_KEY_INT_ENABLE_DUMPLIBMD5 /* 9000 */:
                                    this.mEnableDumpLibMd5 = i2;
                                    break;
                                case 9001:
                                    this.mConfigure.mIgnorePlayInfo = i2;
                                    break;
                                case DATALOADER_KEY_INT_ENABLE_HLS /* 9008 */:
                                    this.mEnableHls = i2;
                                    break;
                                case DATALOADER_KEY_INT_ENABLE_LIBMANAGER /* 9013 */:
                                    this.mEnableLibManager = i2;
                                    break;
                                case DATALOADER_KEY_ENABLE_MUTLI_DOWNLOAD_PATH /* 9014 */:
                                    if (i2 == 1 || i2 == 0) {
                                        this.mConfigure.mEnableMultiDownloadPath = i2;
                                        break;
                                    }
                                case DATALOADER_KEY_ENABLE_HLS_PROXY /* 9016 */:
                                    this.mEnableHLSProxy = i2;
                                    break;
                                case DATALOADER_KEY_ENABLE_CENTER_PRELOAD_PROGRESS /* 9017 */:
                                    this.mEnableCenterPreloadProgressCallback = i2;
                                    break;
                                case DATALOADER_KEY_ENABLE_NOTIFY_ERROR /* 9018 */:
                                    this.mEnableNotifyError = i2;
                                    break;
                                case DATALOADER_KEY_ENABLE_NOTIFY_NOT_ONLY_NETWORK_ERROR /* 9019 */:
                                    this.mEnableNotOnlyNotifyNetError = i2;
                                    break;
                                case DATALOADER_KEY_ENABLE_PRELOAD_FIRST_TS /* 9021 */:
                                    this.mEnablePreloadFirstTs = i2;
                                    break;
                                case DATALOADER_KEY_INT_DISABLE_FILEPATH_CHECK /* 9022 */:
                                    this.mDisableFilePathCheck = i2;
                                    break;
                                case DATALOADER_KEY_ENABLE_PRELOAD_ALL_TS /* 9023 */:
                                    this.mEnablePreloadAllTs = i2;
                                    break;
                                case DATALOADER_KEY_ENABLE_LOAD_MDLV2_FULLLIB /* 9030 */:
                                    this.mEnableLoadMdlv2Fulllib = i2;
                                    break;
                                case 12001:
                                    this.mConfigure.mHlsTsFileKeyGenerateType = i2;
                                    break;
                                case 12002:
                                    this.mEnableVideoModelHitCacheCallback = i2;
                                    break;
                                case 12004:
                                    this.mConfigure.mEnableReportHeaders = i2;
                                    break;
                                case DATALOADER_KEY_ENABLE_HLS_PROXY_VV_CONTROL_CHECK /* 80001 */:
                                    this.mEnableCheckHLSProxyVVCtrl = i2;
                                    break;
                                case DATALOADER_KEY_INT_ENABLE_LOG_OPTIMIZATION /* 80002 */:
                                    AVMDLLog.enableLogOptimization = i2;
                                    break;
                                default:
                                    switch (i) {
                                        case 30:
                                            this.mConfigure.mEncryptVersion = i2;
                                            break;
                                        case 31:
                                            this.mConfigure.mEnableOkHttpLoader = i2;
                                            break;
                                        case 32:
                                            if (i2 <= 0) {
                                                z = false;
                                            }
                                            this.mForbidNativeMDLForOriUrl = z;
                                            break;
                                        case 33:
                                            this.mNeedMDLLoadMDLV2Lib = i2 != 0;
                                            break;
                                        case 34:
                                            this.mConfigure.mEnablePcdnAuto = i2;
                                            break;
                                        default:
                                            switch (i) {
                                                case 63:
                                                    this.mConfigure.mMaxIpCountEachDomain = i2;
                                                    break;
                                                case 64:
                                                    this.mConfigure.mEnableIpBucket = i2;
                                                    break;
                                                case 65:
                                                    this.mConfigure.mErrorStateTrustTime = i2;
                                                    break;
                                                case 66:
                                                    this.mConfigure.mOnlyUseCdn = i2;
                                                    break;
                                                default:
                                                    switch (i) {
                                                        case 90:
                                                            this.mConfigure.mDNSMainType = i2;
                                                            AVMDLDNSParser.setIntValue(0, i2);
                                                            break;
                                                        case 91:
                                                            this.mConfigure.mDNSBackType = i2;
                                                            AVMDLDNSParser.setIntValue(1, i2);
                                                            break;
                                                        case 92:
                                                            this.mConfigure.mMainToBackUpDelayedTime = i2;
                                                            AVMDLDNSParser.setIntValue(3, i2);
                                                            break;
                                                        case 93:
                                                            this.mConfigure.mEnableBenchMarkIOSpeed = i2;
                                                            break;
                                                        case 94:
                                                            this.mConfigure.mSpeedCoefficientValue = i2;
                                                            break;
                                                    }
                                            }
                                    }
                            }
                            break;
                    }
                } else {
                    this.mConfigure.mEnableSessionReuse = i2;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.mLock.unlock(ABLock.TYPE_READ);
        }
    }

    public void setIntValueSync(int i, int i2) {
        this.mLock.lock(ABLock.TYPE_READ);
        if (this.mInnerDataLoader == null) {
            this.mLock.unlock(ABLock.TYPE_READ);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TAG, "setIntValueSync failed, key = " + i + ", value = " + i2);
                return;
            }
            return;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(TAG, "setIntValueSync key = " + i + ", value = " + i2);
        }
        try {
            try {
                if (i != 2103) {
                    if (i == 2105 && i2 >= 0) {
                        this.mInnerDataLoader.setIntValue(AVMDLDataLoader.KeyIsSetCurMemorySizeMB, i2);
                    }
                } else if (i2 >= 0) {
                    this.mInnerDataLoader.setIntValue(11003, i2);
                }
                this.mLock.unlock(ABLock.TYPE_READ);
            } catch (Exception e) {
                e.printStackTrace();
                this.mLock.unlock(ABLock.TYPE_READ);
            }
        } catch (Throwable th) {
            this.mLock.unlock(ABLock.TYPE_READ);
            throw th;
        }
    }

    public void setListener(DataLoaderListener dataLoaderListener) {
        this.mListener.setListener(dataLoaderListener);
    }

    public void setLoadProxy(LibraryLoaderProxy libraryLoaderProxy) {
        this.mLock.lock(ABLock.TYPE_WRITE);
        if (libraryLoaderProxy != null) {
            try {
                this.mProxy = libraryLoaderProxy;
            } finally {
                this.mLock.unlock(ABLock.TYPE_WRITE);
            }
        }
    }

    public void setLoaderEventListener(LoaderListener loaderListener) {
        this.mLock.lock(ABLock.TYPE_VOID);
        try {
            AVMDLDataLoader.getInstance().setEventListener(loaderListener);
        } finally {
            this.mLock.unlock(ABLock.TYPE_VOID);
        }
    }

    public void setLongValue(int i, long j) {
        int i2;
        this.mLock.lock(ABLock.TYPE_READ);
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(TAG, "setLongValue key = " + i + ", value = " + j);
        }
        try {
            try {
                if (i != 62) {
                    if (i == 1142) {
                        this.mConfigure.mP2PStragetyLevel = j;
                    } else if (i == 1144) {
                        this.mConfigure.mConnectPoolStragetyValue = j;
                    } else if (i == 1152) {
                        this.mConfigure.mMonitorTimeInternal = j;
                    } else if (i != 1153) {
                        switch (i) {
                            case 22:
                                i2 = AVMDLDataLoader.KeyIsPlayInfoRenderStart;
                                break;
                            case 23:
                                i2 = AVMDLDataLoader.KeyIsPlayInfoPlayingPos;
                                break;
                            case 24:
                                i2 = AVMDLDataLoader.KeyIsPlayInfoLoadPercent;
                                break;
                            case 25:
                                i2 = AVMDLDataLoader.KeyIsPlayInfoBufferingStart;
                                break;
                            case 26:
                                i2 = AVMDLDataLoader.KeyIsPlayInfoBufferingEnd;
                                break;
                            case 27:
                                i2 = AVMDLDataLoader.KeyIsPlayInfoCurrentBuffer;
                                break;
                            case 28:
                                i2 = AVMDLDataLoader.KeyIsSetPlayInfoSeekAction;
                                break;
                        }
                    } else {
                        this.mConfigure.mMonitorMinAllowLoadSize = j;
                    }
                    i2 = -1;
                } else {
                    i2 = 1100;
                }
                AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
                if (aVMDLDataLoader != null) {
                    aVMDLDataLoader.setLongValue(i2, j);
                }
            } catch (Exception unused) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                    TTVideoEngineLog.e(TAG, "setLongValue failed, key: " + i + ", value: " + j);
                }
            }
            this.mLock.unlock(ABLock.TYPE_READ);
        } catch (Throwable th) {
            this.mLock.unlock(ABLock.TYPE_READ);
            throw th;
        }
    }

    public void setNetworkClient(TTVNetClient tTVNetClient) {
    }

    public void setPlayInfo(int i, String str, String str2, long j) {
        int i2;
        if (this.mState != 0) {
            TTVideoEngineLog.d(TAG, "dataloader not started, not allow set play info");
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        setPlayInfoOnlyForPreload(i, str, str2, j);
        switch (i) {
            case 22:
                i2 = AVMDLDataLoader.KeyIsPlayInfoRenderStart;
                break;
            case 23:
                i2 = AVMDLDataLoader.KeyIsPlayInfoPlayingPos;
                break;
            case 24:
                i2 = AVMDLDataLoader.KeyIsPlayInfoLoadPercent;
                break;
            case 25:
                i2 = AVMDLDataLoader.KeyIsPlayInfoBufferingStart;
                break;
            case 26:
                i2 = AVMDLDataLoader.KeyIsPlayInfoBufferingEnd;
                break;
            case 27:
                i2 = AVMDLDataLoader.KeyIsPlayInfoCurrentBuffer;
                break;
            case 28:
                i2 = AVMDLDataLoader.KeyIsSetPlayInfoSeekAction;
                break;
            default:
                i2 = -1;
                break;
        }
        try {
            try {
                this.mInnerDataLoader.setInt64ValueByStrKey(i2, str, j);
                this.mLock.unlock(ABLock.TYPE_READ);
            } catch (Exception e) {
                e.printStackTrace();
                this.mLock.unlock(ABLock.TYPE_READ);
            }
        } catch (Throwable th) {
            this.mLock.unlock(ABLock.TYPE_READ);
            throw th;
        }
    }

    public void setPlayInfoOnlyForPreload(int i, String str, String str2, long j) {
        if (this.mState != 0) {
            TTVideoEngineLog.d(TAG, "dataloader not started, not allow set play info");
            return;
        }
        if (this.mEnableBufferPreload <= 0) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        PreloadUtil preloadUtil = this.mPreloadUtil;
        if (preloadUtil.mPlayBufferLowerBound > 0 && preloadUtil.mPlayBufferUpperBound > 0) {
            preloadUtil.updatePlayInfo(i, str, str2, j);
        }
        this.mLock.unlock(ABLock.TYPE_READ);
    }

    public void setPlayTaskProgress(float f) {
    }

    public void setPreloadLogLevel(int i) {
        if (i == 1) {
            i = 1;
        }
        if (i >= 4) {
            i = 5;
        }
        StrategyHelper.helper().setLogLevel(i);
    }

    public void setProbeIntervalMS(int i) {
    }

    public void setProbeType(int i) {
    }

    public void setProtectCacheDirsAvoidClear(String[] strArr) {
        TTVideoEngineLog.d(TAG, "set protect dirs avoid clear when use clear interface");
        this.mLock.lock(ABLock.TYPE_WRITE);
        try {
            this.mConfigure.setProtectCacheDirs(strArr);
        } finally {
            this.mLock.unlock(ABLock.TYPE_WRITE);
        }
    }

    public void setReportLogEnable(boolean z) {
        this.mLock.lock(ABLock.TYPE_VOID);
        try {
            this.mReportLogEnable = z;
        } finally {
            this.mLock.unlock(ABLock.TYPE_VOID);
        }
    }

    public void setStringValue(int i, String str) {
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(TAG, "setStringValue key = " + i + ", value = " + str);
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            try {
                switch (i) {
                    case 0:
                        this.mConfigure.mCacheDir = str;
                        break;
                    case 102:
                        this.mConfigure.mNetCacheDir = str;
                        break;
                    case 107:
                        AVMDLDNSParser.setStringValue(8, str);
                        break;
                    case 108:
                        AVMDLDNSParser.setStringValue(9, str);
                        break;
                    case 111:
                        this.mConfigure.mDownloadDir = str;
                        break;
                    case 514:
                        this.mConfigure.mLiveContainerString = str;
                        break;
                    case 1106:
                        this.mConfigure.mVdpABTestId = str;
                        break;
                    case 1107:
                        this.mConfigure.mVdpGroupId = str;
                        break;
                    case DATALOADER_KEY_STRING_NETSCHEDULER_CONFIG_STR /* 1149 */:
                        this.mConfigure.mNetSchedulerConfigStr = str;
                        break;
                    case 1165:
                        this.mConfigure.mDynamicPreconnectConfigStr = str;
                        break;
                    case DATALOADER_KEY_STR_SPEED_ENGINE_SETTING /* 1173 */:
                        this.mConfigure.mSpeedEngineSetting = str;
                        break;
                    case 1500:
                        this.mConfigure.mMdlExtensionOptsStr = str;
                        break;
                    case 1502:
                        this.mConfigure.mTemporaryOptStr = str;
                        break;
                    case 1506:
                    case 1507:
                    case 1508:
                        if (!TextUtils.isEmpty(str)) {
                            if (TextUtils.isEmpty(this.mConfigure.mCustomUA)) {
                                this.mConfigure.mCustomUA = str;
                            } else {
                                StringBuilder sb = new StringBuilder();
                                AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure = this.mConfigure;
                                sb.append(aVMDLDataLoaderConfigure.mCustomUA);
                                sb.append(",");
                                sb.append(str);
                                aVMDLDataLoaderConfigure.mCustomUA = sb.toString();
                            }
                        }
                        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                            TTVideoEngineLog.d(TAG, "cur custom UA" + this.mConfigure.mCustomUA);
                            break;
                        }
                        break;
                    case 1510:
                        this.mConfigure.mFileRingBufferOptStr = str;
                        break;
                    case DATALOADER_KEY_STRING_N80_OPTS /* 1511 */:
                        this.mConfigure.mN80OptsStr = str;
                        break;
                    case DATALOADER_KEY_STRING_TTQUICHE_OPTS /* 1512 */:
                        this.mConfigure.mMdlTTQuicHeOptsStr = str;
                        break;
                    case 2007:
                        this.mConfigure.mStoStrategyConfig = str;
                        break;
                    case DATALOADER_KEY_STRING_PRECISE_PRELOAD_CONFIG /* 2029 */:
                        this.mConfigure.mPrecisePreloadConfigStr = str;
                        break;
                    case DATALOADER_KEY_STRING_VDP_EXT_GLOBAL_INFO /* 2101 */:
                        this.mConfigure.mVdpExtGlobalInfo = str;
                        break;
                    case DATALOADER_KEY_STRING_SETTINGS_DOMAIN /* 9002 */:
                        this.mConfigure.mSettingsDomain = str;
                        break;
                    case DATALOADER_KEY_STRING_DM_DOMAIN /* 9003 */:
                        this.mConfigure.mDmDomain = str;
                        break;
                    case DATALOADER_KEY_STRING_FORESIGHT_DOMAIN /* 9004 */:
                        this.mConfigure.mForesightDomain = str;
                        break;
                    case DATALOADER_KEY_STRING_P2P_DOMAINS /* 9005 */:
                        this.mConfigure.mDomains = str;
                        break;
                    case DATALOADER_KEY_STRING_KEYSERVICE_DOMAINS /* 9006 */:
                        this.mConfigure.mKeyDomain = str;
                        break;
                    case DATALOADER_KEY_STRING_KEY_TOKEN /* 9007 */:
                        this.mConfigure.mKeyToken = str;
                        break;
                    case DATALOADER_KEY_STRING_IS_SOCKET_TRAIN_CENTER_CONFIG /* 9010 */:
                        this.mConfigure.mSocketTraingCenterConfigStr = str;
                        break;
                    case DATALOADER_KEY_STRING_IS_P2P_CONFIG_STR /* 9012 */:
                        this.mConfigure.mP2PConfigStr = str;
                        break;
                    case DATALOADER_KEY_STR_NOTIFY_NOT_ONLY_NETWORK_ERROR_CODES /* 9020 */:
                        for (String str2 : str.split(",")) {
                            if (!TextUtils.isEmpty(str2)) {
                                this.mNotifyNetErrors.add(Integer.valueOf(Integer.parseInt(str2)));
                            }
                        }
                        break;
                    case 12003:
                        this.mConfigure.mFileKeyRule = str;
                        break;
                }
            } catch (Exception e) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(e);
                }
            }
            this.mLock.unlock(ABLock.TYPE_READ);
        } catch (Throwable th) {
            this.mLock.unlock(ABLock.TYPE_READ);
            throw th;
        }
    }

    public void setStringValueSync(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        if (this.mInnerDataLoader == null) {
            this.mLock.unlock(ABLock.TYPE_READ);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TAG, "setStringValueSync failed, key = " + i + ", value = " + str);
                return;
            }
            return;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(TAG, "setStringValueSync key = " + i + ", value = " + str);
        }
        try {
            try {
                if (i != 2030) {
                    if (i == 2106) {
                        this.mInnerDataLoader.setStringValue(AVMDLDataLoader.KeyIsSetVdpExtDynamicInfo, str);
                    }
                    this.mLock.unlock(ABLock.TYPE_READ);
                }
                this.mInnerDataLoader.setStringValue(AVMDLDataLoader.KeyIsStoUpdateCacheDir, str);
                this.mLock.unlock(ABLock.TYPE_READ);
            } catch (Exception e) {
                e.printStackTrace();
                this.mLock.unlock(ABLock.TYPE_READ);
            }
        } catch (Throwable th) {
            this.mLock.unlock(ABLock.TYPE_READ);
            throw th;
        }
    }

    public void setTaskConfigs(List<PreloadTaskConfig> list) {
    }

    public void setTaskEventListener(AVMDLTaskEventListener aVMDLTaskEventListener) {
        if (this.mInnerDataLoader == null) {
            TTVideoEngineLog.e(TAG, "need start mdl first");
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        this.mInnerDataLoader.setTaskEventListener(aVMDLTaskEventListener);
        this.mLock.unlock(ABLock.TYPE_READ);
    }

    public void setTestSpeedListener(TestSpeedListener testSpeedListener) {
        this.mLock.lock(ABLock.TYPE_VOID);
        try {
            this.mTestSpeedListener = testSpeedListener;
        } finally {
            this.mLock.unlock(ABLock.TYPE_VOID);
        }
    }

    public void setUploader(IVideoEventUploader iVideoEventUploader) {
        this.mUploader = iVideoEventUploader;
    }

    public void start() throws Exception {
        Throwable targetException;
        int i;
        this.mLock.lock(ABLock.TYPE_WRITE);
        try {
            if (this.mState == 0) {
                TTVideoEngineLog.e(TAG, "DataLoader has started not need start");
                if (i > 0) {
                    return;
                } else {
                    return;
                }
            }
            if (!this.mDidConfigMdlV2 && InfoWrapper.isMDLV2Enable()) {
                this.mNeedMDLLoadMDLV2Lib = true;
                this.mEnableMdlV2 = 1;
                TTVideoEngineLog.i(TAG, "Enable MDLV2, config by vod settings mdlv2_enable");
            }
            this.mInitializeState = IVideoEventLogger.MdlInitializeState.Initializing.ordinal();
            if (!initInternal()) {
                String str = "initMdlFail:" + AVMDLDataLoader.getLoadFailMsg();
                this.mInitializeState = IVideoEventLogger.MdlInitializeState.InitializeError.ordinal();
                throw new Exception(str);
            }
            this.mExecuteTasks.setMaxCount(4L);
            this.mPreloadTasks.setMaxCount(20L);
            if (this.mConfigure == null) {
                this.mConfigure = AVMDLDataLoaderConfigure.getDefaultonfigure();
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(BaseAppInfo.mAppChannel)) {
                    jSONObject.put("app_channel", BaseAppInfo.mAppChannel);
                }
                if (!TextUtils.isEmpty(InfoWrapper.getAppName())) {
                    jSONObject.put("app_name", InfoWrapper.getAppName());
                }
                if (!TextUtils.isEmpty(InfoWrapper.getDeviceID())) {
                    jSONObject.put("device_id", InfoWrapper.getDeviceID());
                }
                if (!TextUtils.isEmpty(BaseAppInfo.mAppVersion)) {
                    jSONObject.put("app_version", BaseAppInfo.mAppVersion);
                }
                if (!TextUtils.isEmpty(InfoWrapper.getAppID())) {
                    jSONObject.put("app_id", Integer.parseInt(InfoWrapper.getAppID()));
                }
                if (jSONObject.has("app_id")) {
                    this.mConfigure.mAppInfo = jSONObject.toString();
                }
            } catch (JSONException e) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(e);
                }
            }
            if (this.mEngineUploader != null) {
                this.mConfigure.mEnableReportTaskLog = 1;
            }
            if (this.mCloseLocalServer) {
                this.mConfigure.mCloseLocalServer = 1;
            }
            changeConfigWithPermission(this.mConfigure);
            this.mInnerDataLoader.setConfigure(this.mConfigure);
            if (this.mEnableHLSProxy == 1) {
                this.mDataLoaderHelperAdapter.setHLSCacheDir(this.mConfigure.mCacheDir);
            }
            if (this.mInnerDataLoader.start() < 0) {
                this.mInitializeState = IVideoEventLogger.MdlInitializeState.InitializeError.ordinal();
                this.mInitializeErrorString = "start data loader fail";
                throw new Exception("start data loader fail");
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(TAG, "[preload] preload strategy " + this.mMdlPreloadStrategy);
            }
            tryStartStrategyCenter();
            long longValue = this.mInnerDataLoader.getLongValue(AVMDLDataLoader.KeyIsGetMdlProtocolHandle);
            this.mMdlProtocolHandle = longValue;
            if (longValue == -1) {
                this.mInvalidMdlProcotol = true;
            }
            if (this.mEnableFirstNativeMDL == 1 && this.mEnableMdlProtocol && longValue > 0) {
                try {
                    Class<?> clzUsingPluginLoader = TTHelper.getClzUsingPluginLoader(200, PLAYER_CLASS_NAME);
                    Method declaredMethod = clzUsingPluginLoader.getDeclaredMethod("registerNativeMdl", Long.TYPE);
                    declaredMethod.setAccessible(true);
                    if (((Integer) declaredMethod.invoke(clzUsingPluginLoader, Long.valueOf(this.mMdlProtocolHandle))).intValue() == 0) {
                        TTVideoEngineLog.i(TAG, "firstNativeMDL effect");
                        TTVideoEngineImpl.setNativeMDLRegister();
                        this.mInvalidMdlProcotol = false;
                    }
                } catch (Throwable th) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                        TTVideoEngineLog.e(TAG, th.toString());
                    }
                    if ((th instanceof InvocationTargetException) && (targetException = th.getTargetException()) != null && TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                        TTVideoEngineLog.e(TAG, targetException.toString());
                    }
                }
            }
            this.mSupportHls = this.mInnerDataLoader.getLongValue(AVMDLDataLoader.KeyIsGetEnableHls) == 1;
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(TAG, "start: get mdlprotocolHandle: " + this.mMdlProtocolHandle);
            }
            this.mHeartBeat.start(this.mInnerDataLoader, this.mHeartBeatInterval);
            this.mState = 0;
            if (this.mInnerDataloaderStartComplete && this.mInitializeState == IVideoEventLogger.MdlInitializeState.Initializing.ordinal()) {
                this.mInitializeState = IVideoEventLogger.MdlInitializeState.InitializeComplete.ordinal();
            }
            this.mNetWorkChangeCb = new TTNetworkStateCallback() { // from class: com.ss.ttvideoengine.DataLoaderHelper.3
                public AnonymousClass3() {
                }

                @Override // com.ss.ttvideoengine.TTNetworkStateCallback
                public void onAccessChanged(int i2, int i22, int i3) {
                    if (i2 != 0) {
                        return;
                    }
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                        TTVideoEngineLog.d(DataLoaderHelper.TAG, "access changed, from: " + i22 + " to: " + i3);
                    }
                    DataLoaderHelper.this.mCurrentAccessType = i3;
                    DataLoaderHelper.this.setIntValue(1000, 1);
                    DataLoaderHelper.this.setIntValue(1104, i3);
                }
            };
            this.mNetWorkChangeCbr = new WeakReference<>(this.mNetWorkChangeCb);
            TTNetWorkListener.getInstance().startListen(this.mNetWorkChangeCbr);
            int longValue2 = (int) this.mInnerDataLoader.getLongValue(AVMDLDataLoader.KeyIsGetDemuxerVersion);
            this.mDemuxerHandle = MediaPlayerWrapper.getDemuxerFactory(longValue2);
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TAG, "KeyIsGetDemuxerVersion: " + longValue2 + ", handle: " + this.mDemuxerHandle);
            }
            if (this.mDemuxerHandle != 0) {
                TTVideoEngineLog.d(TAG, "set KeyIsSetDemuxerHandle");
                this.mInnerDataLoader.setLongValue(AVMDLDataLoader.KeyIsSetDemuxerHandle, this.mDemuxerHandle);
            }
            TTVideoEngineLog.d(TAG, "DataLoader start.");
            this.mLock.unlock(ABLock.TYPE_WRITE);
            if (EngineGlobalConfig.getInstance().enableMdlLockOptimizeV2 > 0) {
                this.mLock.updateLockType(ABLock.LOCK_IMPL_VOID);
            }
        } finally {
            this.mLock.unlock(ABLock.TYPE_WRITE);
            if (EngineGlobalConfig.getInstance().enableMdlLockOptimizeV2 > 0) {
                this.mLock.updateLockType(ABLock.LOCK_IMPL_VOID);
            }
        }
    }

    public boolean startDownload(String str) {
        return startDownload(str, false);
    }

    public void suspendPreconnect() {
        if (this.mInnerDataLoader == null) {
            TTVideoEngineLog.e(TAG, "need start mdl first");
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        this.mInnerDataLoader.suspendPreconnect();
        this.mLock.unlock(ABLock.TYPE_READ);
    }

    public void suspendedDownload(String str) {
        AVMDLDataLoader aVMDLDataLoader;
        if (this.mState != 0) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            if ((this.mEnableHLSProxy != 1 || !this.mDataLoaderHelperAdapter.cancelDownload(str)) && (aVMDLDataLoader = this.mInnerDataLoader) != null) {
                aVMDLDataLoader.suspendDownload(str);
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(TAG, "[downloader] suspended download, key = " + str);
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public void switchToCellularNetwork() {
        TTVideoEngineLog.d("multinetwork", "start do switch to cellular");
        AVMDLMultiNetwork.switchToCellularNetwork();
        TTVideoEngineLog.d("multinetwork", "end do switch to cellular");
    }

    public void switchToDefaultNetwork() {
        TTVideoEngineLog.d("multinetwork", "start do switch to default");
        AVMDLMultiNetwork.switchToDefaultNetwork();
        TTVideoEngineLog.d("multinetwork", "end do switch to default");
    }

    public long tryQuickGetCacheFileSize(String str) {
        long cacheSize;
        AVMDLDataLoader aVMDLDataLoader;
        long j = 0;
        if (this.mState != 0) {
            return 0L;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            cacheSize = this.mEnableHLSProxy == 1 ? this.mDataLoaderHelperAdapter.getCacheSize(str) : 0L;
        } finally {
            try {
                return j;
            } finally {
            }
        }
        if (cacheSize <= 0 && (aVMDLDataLoader = this.mInnerDataLoader) != null) {
            long jTryQuickGetCacheSize = aVMDLDataLoader.tryQuickGetCacheSize(str);
            if (jTryQuickGetCacheSize > 0) {
                j = jTryQuickGetCacheSize;
            }
            return j;
        }
        return cacheSize;
    }

    public void tryStartStrategyCenter() {
        if (this.mConfigure.mEnableIOManager != 0) {
            long longValue = this.mInnerDataLoader.getLongValue(AVMDLDataLoader.KeyIsGetIOManagerHandle);
            long longValue2 = this.mInnerDataLoader.getLongValue(AVMDLDataLoader.KeyIsGetIOManagerInterfaceVersion);
            if (longValue == 0 || longValue == -1 || longValue == -998 || longValue2 < 0) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(TAG, "tryStartStrategyCenter iomanagerHandle or iomanagerVersion is not validiomanagerHandle=" + longValue + " iomanagerVersion=" + longValue2);
                    return;
                }
                return;
            }
            this.mediaOperateThread = new PreloadMediaThread();
            StrategyHelper.helper().setIOManager(longValue, longValue2);
            StrategyHelper.helper().setContext(this.mContext);
            StrategyHelper.helper().start(!(this.mProxy != null ? StrategyHelper.helper().loadPluginLibrary(this.mProxy) : false));
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                TTVideoEngineLog.d(TAG, "after start strategy center running=" + StrategyHelper.helper().isRunning());
            }
            StrategyHelper.helper().configAppInfo(BaseAppInfo.toJsonString(), null);
            StrategyHelper.helper().getCenter().businessEvent(StrategyCenter.APP_CONFIG_SESSION_ID, VideoEventBase.appSessionId);
            StrategyHelper.helper().getCenter().businessEvent(StrategyCenter.APP_CONFIG_CACHE_DIR, this.mConfigure.mCacheDir);
            if (this.mInnerDataLoader.isRunning()) {
                if (StrategyHelper.helper().isRunning()) {
                    this.mInnerDataLoader.setIntValue(1030, this.mMdlPreloadStrategy);
                    return;
                }
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(TAG, "strategy center start failed, set mdl preload strategy back " + this.mMdlOldPreloadStrategy);
                }
                this.mInnerDataLoader.setIntValue(1030, this.mMdlOldPreloadStrategy);
            }
        }
    }

    public long tryToClearAndGetCachesByUsedTime(long j, boolean z) {
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
            if (aVMDLDataLoader != null) {
                return aVMDLDataLoader.tryToClearAndGetCachesByUsedTime(j, z);
            }
            this.mLock.unlock(ABLock.TYPE_READ);
            return -1L;
        } catch (Throwable th) {
            try {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(th);
                }
                this.mLock.unlock(ABLock.TYPE_READ);
                return 0L;
            } finally {
                this.mLock.unlock(ABLock.TYPE_READ);
            }
        }
    }

    public void tryToClearCachesByUsedTime(long j) {
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
            if (aVMDLDataLoader != null) {
                aVMDLDataLoader.tryToClearCachesByUsedTime(j);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public void updateCurrentNetStatus() {
        if (this.mState != 0) {
            TTVideoEngineLog.d(TAG, "dataloader not started, not allow set play info");
            return;
        }
        if (this.mEnableSetMDLNetStatus <= 0) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        this.mInnerDataLoader.setIntValue(AVMDLDataLoader.KeyIsUpdateNetworkStrength, TTNetWorkListener.getInstance().getCurrentAccessStrength());
        this.mInnerDataLoader.setIntValue(AVMDLDataLoader.KeyIsUpdateNetworkScore, PortraitNetworkScore.getInstance().getPortraitResult());
        this.mLock.unlock(ABLock.TYPE_READ);
    }

    public void updateDnsInfo(JSONObject jSONObject, long j) {
        String next;
        if (jSONObject == null) {
            TTVideoEngineLog.e(TAG, "ip direct info invalid");
            return;
        }
        long j2 = NetUtils.netUpdateTimeMs;
        if (j2 != -1 && 1000 * j < j2) {
            TTVideoEngineLog.e(TAG, "network did change, dnsinfo is invalid");
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                do {
                    next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    String str = "";
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        str = str + jSONArrayOptJSONArray.optString(i);
                        if (i < jSONArrayOptJSONArray.length() - 1) {
                            str = str + ",";
                        }
                    }
                    AVMDLDNSParser.updateDNSInfo(next, str, j);
                    if (!itKeys.hasNext()) {
                        break;
                    }
                } while (!TextUtils.isEmpty(next));
                this.mLock.unlock(ABLock.TYPE_READ);
            } catch (Exception e) {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(6)) {
                    TTVideoEngineLog.e(TAG, e.toString());
                }
                this.mLock.unlock(ABLock.TYPE_READ);
            }
        } catch (Throwable th) {
            this.mLock.unlock(ABLock.TYPE_READ);
            throw th;
        }
    }

    public void updateLockType(int i) {
        this.mLock.updateLockType(i);
    }

    public synchronized void updateSettings() {
        if (this.mInnerDataLoader != null && this.mInnerDataloaderStartComplete) {
            JSONObject vodJsonObject = SettingsHelper.helper().getVodJsonObject("ttnet_param");
            if (vodJsonObject == null) {
                TTVideoEngineLog.d(TAG, "updateTTNetParam json is empty");
                return;
            }
            String string = vodJsonObject.toString();
            if (TextUtils.equals(this.mTtnetParams, string)) {
                TTVideoEngineLog.d(TAG, "updateTTNetParam same param");
                return;
            }
            this.mTtnetParams = string;
            TTVideoEngineLog.d(TAG, "updateTTNetParam success " + this.mTtnetParams);
            this.mInnerDataLoader.setStringValue(AVMDLDataLoader.KeyIsTemporaryOptStr, this.mTtnetParams);
            return;
        }
        TTVideoEngineLog.d(TAG, "updateTTNetParam mdl not started");
    }

    public int writeDataToFile(String str, long j, long j2, int i, byte[] bArr) {
        if (this.mState != 0) {
            TTVideoEngineLog.e(TAG, "not start");
            return -1;
        }
        int iWriteDataToFile = 0;
        if (this.mLock.tryLock(ABLock.TYPE_READ)) {
            if (this.mInnerDataLoader != null) {
                TTVideoEngineLog.d(TAG, "start write");
                iWriteDataToFile = this.mInnerDataLoader.writeDataToFile(str, j, j2, i, bArr);
                TTVideoEngineLog.d(TAG, "end write");
            }
            this.mLock.unlock(ABLock.TYPE_READ);
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
            TTVideoEngineLog.d(TAG, "write data to file ret:" + iWriteDataToFile);
        }
        return iWriteDataToFile;
    }

    private DataLoaderHelper() {
        this.isProxyLibraryLoaded = false;
        this.mProxy = null;
        this.mListener = new DataLoaderListenerWrapper();
        this.mTestSpeedListener = null;
        this.mState = 1;
        this.mPreloadTasks = new DataLoaderTaskQueue("PreloadTasks");
        this.mExecuteTasks = new DataLoaderTaskQueue("ExecuteTasks");
        this.mAllPreloadTasks = new DataLoaderTaskQueue("AllPreloadTasks");
        this.mAllPlayTasks = new DataLoaderTaskQueue("AllPlayTasks");
        this.mAllUsingEngies = new HashMap<>();
        this.mEngineLock = new ReentrantLock();
        this.mInnerDataLoader = null;
        this.mConfigure = null;
        this.mDataLoaderHelperAdapter = new DataLoaderHelperAdapter();
        this.mContext = null;
        this.mClasssLoader = null;
        this.mModelCache = null;
        this.mException = null;
        this.mVersionInfo = null;
        this.mHeartBeat = null;
        this.mUploader = null;
        this.mEngineUploader = null;
        this.mNeedDLLoadP2PLib = 0;
        this.mNeedMDLLoadMDLV2Lib = false;
        this.mMdlProtocolHandle = -1L;
        this.mDemuxerHandle = 0L;
        this.mInvalidMdlProcotol = true;
        this.mMdlDataSourceId = 0;
        this.mEnableMdlProtocol = false;
        this.mHeartBeatInterval = 0;
        this.mEnableReportSpeed = 0;
        this.mEnableNetworkChangedListen = 0;
        this.mNetWorkChangeCb = null;
        this.mNetWorkChangeCbr = null;
        this.mCurrentAccessType = -1;
        this.mEnableDumpLibMd5 = 0;
        this.mNeedSpeedTestByTimeInternal = 0;
        this.mAudioPreloadFirst = false;
        this.mPreloadTaskIgnorePlayerStall = 1;
        this.mUpdatePlaySourceId = null;
        this.mFloatSize = 0;
        this.mPreloadPreConnect = 0;
        this.mEnablePreParseHost = 0;
        this.mEnableBackupIP = 0;
        this.mEnableFirstNativeMDL = 0;
        this.mCloseLocalServer = false;
        this.mEnableHls = 0;
        this.mSupportHls = false;
        this.mediaOperateThread = null;
        this.mReportLogEnable = true;
        this.mBackupLoaderType = 0;
        this.mMdlPreloadStrategy = 0;
        this.mMdlOldPreloadStrategy = 0;
        this.mEnableMdlV2 = 0;
        this.mDidConfigMdlV2 = false;
        this.mEnableBufferPreload = 0;
        this.mEnableSetMDLNetStatus = 0;
        this.mEnableStrategyCenterCancelAll = 0;
        this.mEnableCheckPreloadUrls = 0;
        this.mEnableSplitPreload = 0;
        this.mDashAudioPreloadMinSize = 0;
        this.mDashAudioPreloadRatio = 0;
        this.mForbidNativeMDLForOriUrl = false;
        this.mPreloadUtil = new PreloadUtil();
        this.mEnableLibManager = 0;
        this.mEnableHLSProxy = 0;
        this.mEnableCheckHLSProxyVVCtrl = 0;
        this.mEnablePreloadFirstTs = 0;
        this.mEnablePreloadAllTs = 0;
        this.mEnableLoadMdlv2Fulllib = 0;
        this.mEnableVideoModelHitCacheCallback = 1;
        this.mHLSProxyValid = false;
        this.mEnableCenterPreloadProgressCallback = 0;
        this.mEnableNotifyError = 0;
        this.mEnableNotOnlyNotifyNetError = 0;
        this.mDisableFilePathCheck = 0;
        this.mNotifyNetErrors = new ArrayList<>();
        this.mInvalidCode = IVideoEventLogger.MdlInvalidCode.None.ordinal();
        this.mInitializeState = IVideoEventLogger.MdlInitializeState.Default.ordinal();
        this.mInnerDataloaderStartComplete = false;
        this.mInitializeErrorString = null;
        this.mModelCache = VideoModelCache.getInstance();
        this.mState = 1;
        this.mConfigure = AVMDLDataLoaderConfigure.getDefaultonfigure();
        this.mLock = new ABLockWrapper(EngineGlobalConfig.getInstance().dataLoaderHelperLockType);
        this.mEnableHls = 1;
        this.mEnableHLSProxy = 1;
        this.mConfigure.mDNSBackType = 0;
        AVMDLDNSParser.mGlobalBackType = 0;
    }

    private void _addTask(String str, String str2, long j, PreloaderVidItem preloaderVidItem, PreloaderVideoModelItem preloaderVideoModelItem, PreloaderURLItem preloaderURLItem, PreloaderVidSubtitleItem preloaderVidSubtitleItem) {
        Resolution resolution;
        String tag;
        String subTag;
        if (FeatureManager.hasPermission("preload")) {
            if (TextUtils.isEmpty(str)) {
                TTVideoEngineLog.e(TAG, "[preload] key invalid.");
                return;
            }
            if (this.mInnerDataLoader == null || this.mState != 0) {
                TTVideoEngineLog.e(TAG, "[preload] need load mdl first.");
                return;
            }
            if (this.mExecuteTasks.containItem(str) || this.mPreloadTasks.containItem(str)) {
                TTVideoEngineLog.d(TAG, "[preload] add the same key task.");
                return;
            }
            if (TTVideoEngineLog.d()) {
                TTVideoEngineLog.d(TAG, "[preload] _addTask key=" + str + ", videoId=" + str2 + ", preloadSize=" + j + ", vidItem=" + preloaderVidItem + ", videoModelItem=" + preloaderVideoModelItem + ", urlItem=" + preloaderURLItem);
            }
            Resolution resolution2 = Resolution.Undefine;
            if ((preloaderVidItem != null && (resolution = preloaderVidItem.mResolution) != null) || (preloaderVideoModelItem != null && (resolution = preloaderVideoModelItem.mResolution) != null)) {
                resolution2 = resolution;
            }
            int playIndexGap = -1;
            if (preloaderURLItem != null) {
                tag = TextUtils.isEmpty(preloaderURLItem.getTag()) ? "unknown" : preloaderURLItem.getTag();
                subTag = !TextUtils.isEmpty(preloaderURLItem.getSubTag()) ? preloaderURLItem.getSubTag() : null;
                if (preloaderURLItem.getPlayIndexGap() != -1) {
                    playIndexGap = preloaderURLItem.getPlayIndexGap();
                }
            } else if (preloaderVideoModelItem != null) {
                tag = TextUtils.isEmpty(preloaderVideoModelItem.getTag()) ? "unknown" : preloaderVideoModelItem.getTag();
                subTag = !TextUtils.isEmpty(preloaderVideoModelItem.getSubTag()) ? preloaderVideoModelItem.getSubTag() : null;
                if (preloaderVideoModelItem.getPlayIndexGap() != -1) {
                    playIndexGap = preloaderVideoModelItem.getPlayIndexGap();
                }
            } else if (preloaderVidItem != null) {
                tag = TextUtils.isEmpty(preloaderVidItem.getTag()) ? "unknown" : preloaderVidItem.getTag();
                subTag = !TextUtils.isEmpty(preloaderVidItem.getSubTag()) ? preloaderVidItem.getSubTag() : null;
                if (preloaderVidItem.getPlayIndexGap() != -1) {
                    playIndexGap = preloaderVidItem.getPlayIndexGap();
                }
            } else if (preloaderVidSubtitleItem != null) {
                tag = TextUtils.isEmpty(preloaderVidSubtitleItem.getTag()) ? "unknown" : preloaderVidSubtitleItem.getTag();
                subTag = !TextUtils.isEmpty(preloaderVidSubtitleItem.getSubTag()) ? preloaderVidSubtitleItem.getSubTag() : null;
                if (preloaderVidSubtitleItem.getPlayIndexGap() != -1) {
                    playIndexGap = preloaderVidSubtitleItem.getPlayIndexGap();
                }
            } else {
                tag = null;
                subTag = null;
            }
            DataLoaderTaskItem dataLoaderTaskItem = new DataLoaderTaskItem();
            dataLoaderTaskItem.setUp(str, resolution2, j);
            dataLoaderTaskItem.mVideoId = str2;
            dataLoaderTaskItem.mVidItem = preloaderVidItem;
            dataLoaderTaskItem.mVideoModelItem = preloaderVideoModelItem;
            dataLoaderTaskItem.mURLItem = preloaderURLItem;
            dataLoaderTaskItem.mVidSubtitleItem = preloaderVidSubtitleItem;
            dataLoaderTaskItem.mTag = tag;
            dataLoaderTaskItem.mSubTag = subTag;
            dataLoaderTaskItem.mPlayIndexGap = playIndexGap;
            if (preloaderURLItem != null) {
                dataLoaderTaskItem.mPriorityLevel = preloaderURLItem.getPriorityLevel();
                CodecStrategyAdapter codecStrategyAdapter = preloaderURLItem.mAdapter;
                if (codecStrategyAdapter != null && codecStrategyAdapter.isFetchSmartUrl()) {
                    dataLoaderTaskItem.setListener(new MyTaskListener(this));
                }
                dataLoaderTaskItem.mGroupId = preloaderURLItem.getGroupId();
            }
            if (preloaderVideoModelItem != null) {
                dataLoaderTaskItem.mResponseData = preloaderVideoModelItem.mVideoModel;
                dataLoaderTaskItem.mPriorityLevel = preloaderVideoModelItem.getPriorityLevel();
                dataLoaderTaskItem.mPreloadSecond = preloaderVideoModelItem.mPreloadMilliSecond / 1000.0f;
                dataLoaderTaskItem.mTimePreloadLowerLimitSize = preloaderVideoModelItem.mTimePreloadLowerLimitSize;
                dataLoaderTaskItem.mTimePreloadUpperLimitSize = preloaderVideoModelItem.mTimePreloadUpperLimitSize;
                dataLoaderTaskItem.mGroupId = preloaderVideoModelItem.getGroupId();
                dataLoaderTaskItem.mDashVideoPreloadSize = preloaderVideoModelItem.getDashVideoPreloadSize();
                dataLoaderTaskItem.mDashAudioPreloadSize = preloaderVideoModelItem.getDashAudioPreloadSize();
            }
            if (dataLoaderTaskItem.mVidItem != null) {
                dataLoaderTaskItem.setListener(new MyTaskListener(this));
                dataLoaderTaskItem.mPriorityLevel = dataLoaderTaskItem.mVidItem.getPriorityLevel();
            }
            if (dataLoaderTaskItem.mVidSubtitleItem != null) {
                dataLoaderTaskItem.setListener(new VidSubtitleListener());
                dataLoaderTaskItem.mPriorityLevel = dataLoaderTaskItem.mVidSubtitleItem.getPriorityLevel();
            }
            if (this.mPreloadTasks.enqueueItem(dataLoaderTaskItem)) {
                _startExecuteTask();
            } else {
                dataLoaderTaskItem._notifyError(-1002);
            }
        }
    }

    private boolean _supportProxy(String str, int i) {
        int i2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith(MDL_PREFIX)) {
            return false;
        }
        AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
        String localAddr = aVMDLDataLoader != null ? aVMDLDataLoader.getLocalAddr() : null;
        if (TextUtils.isEmpty(localAddr)) {
            if (!lowerCase.startsWith("http://127.0.0.1") && !lowerCase.startsWith("http://localhost")) {
            }
            return false;
        }
        if (lowerCase.startsWith("http://" + localAddr)) {
            return false;
        }
        if (lowerCase.startsWith(AdPayload.FILE_SCHEME) || lowerCase.startsWith("/") || FormatProvider.FormatProviderHolder.isMpd(str)) {
            return false;
        }
        return (this.mEnableHls == 1 && (this.mSupportHls || ((this.mEnableHLSProxy == 1 && ((i2 = this.mEnableCheckHLSProxyVVCtrl) == 0 || (i2 == 1 && i == 1))) && this.mHLSProxyValid))) || !FormatProvider.FormatProviderHolder.isM3u8(str);
    }

    private String preloadProxyQuery(String str, String str2, long j, long j2, String[] strArr, String str3, String str4, int i, String str5, boolean z, String str6, int i2, long j3, String str7, int i3, int i4, int i5) throws UnsupportedEncodingException {
        String str8;
        long j4;
        String str9;
        String str10;
        String strEncode;
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length < 1) {
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        long j5 = j2 > 0 ? j2 : 0L;
        for (String str11 : strArr2) {
            if (!_supportProxy(str11)) {
                return null;
            }
        }
        String[] strArr_removeRepeatUrls = _removeRepeatUrls(strArr2);
        String strEncodeUrl = TTHelper.encodeUrl(str);
        if (TextUtils.isEmpty(strEncodeUrl)) {
            return null;
        }
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            StringBuilder sb = new StringBuilder();
            str8 = null;
            sb.append("preloadProxyQuery: key = ");
            str9 = str;
            sb.append(str9);
            j4 = 0;
            sb.append(", rawKey = ");
            str10 = str2;
            sb.append(str10);
            TTVideoEngineLog.i(TAG, sb.toString());
        } else {
            str8 = null;
            j4 = 0;
            str9 = str;
            str10 = str2;
        }
        if (TextUtils.isEmpty(str10)) {
            str10 = str9;
        }
        String strEncodeUrl2 = TTHelper.encodeUrl(str10);
        if (TextUtils.isEmpty(strEncodeUrl2)) {
            strEncodeUrl2 = "videoId";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("?rk=");
        stringBuffer.append(strEncodeUrl2);
        stringBuffer.append("&k=");
        stringBuffer.append(strEncodeUrl);
        if (j5 > j4) {
            stringBuffer.append("&s=");
            stringBuffer.append(j + j5);
        }
        if (i > 0) {
            stringBuffer.append("&l=");
            stringBuffer.append(i);
        }
        if (!TextUtils.isEmpty(str3)) {
            String strEncodeUrl3 = TTHelper.encodeUrl(str3);
            if (!TextUtils.isEmpty(strEncodeUrl3)) {
                stringBuffer.append("&p=");
                stringBuffer.append(strEncodeUrl3);
            }
        }
        if (!TextUtils.isEmpty(str5)) {
            String strEncodeUrl4 = TTHelper.encodeUrl(str5);
            if (!TextUtils.isEmpty(strEncodeUrl4)) {
                stringBuffer.append("&h=");
                stringBuffer.append(strEncodeUrl4);
            }
        }
        if (!TextUtils.isEmpty(str7)) {
            stringBuffer.append("&gid=");
            stringBuffer.append(str7);
        }
        if (z || FormatProvider.FormatProviderHolder.isM3u8(strArr_removeRepeatUrls[0])) {
            stringBuffer.append("&ft=1");
        }
        if (i2 > 0) {
            stringBuffer.append("&ev=" + i2);
        }
        if (j3 > j4) {
            stringBuffer.append("&ue=" + j3);
        }
        if (!TextUtils.isEmpty(str6)) {
            String strEncodeUrl5 = TTHelper.encodeUrl(str6);
            if (!TextUtils.isEmpty(strEncodeUrl5)) {
                stringBuffer.append("&dtk=");
                stringBuffer.append(strEncodeUrl5);
            }
        }
        if (i3 > 0) {
            stringBuffer.append("&play_index_gap=" + i3);
        }
        if (i4 > 0) {
            stringBuffer.append("&retry_err_cnt=" + i4);
        }
        if (i5 > 0) {
            stringBuffer.append("&use_ori_en=1");
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i6 = 0; i6 < strArr_removeRepeatUrls.length; i6++) {
            if (this.mConfigure.mEnableUseOriginalUrl == 1 || i5 > 0) {
                try {
                    strEncode = URLEncoder.encode(strArr_removeRepeatUrls[i6], "UTF-8");
                } catch (UnsupportedEncodingException unused) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                        TTVideoEngineLog.d("TTHelperEncode", "encode failed:" + strArr_removeRepeatUrls[i6]);
                    }
                    strEncode = str8;
                }
            } else {
                strEncode = encodeUrlByQuery(strArr_removeRepeatUrls[i6]);
            }
            StringBuffer stringBuffer3 = new StringBuffer();
            if (!TextUtils.isEmpty(strEncode)) {
                stringBuffer3.append("&u");
                stringBuffer3.append(i6);
                stringBuffer3.append("=");
                stringBuffer3.append(strEncode);
            }
            if (stringBuffer.length() + stringBuffer2.length() + stringBuffer3.length() + 32 > MAX_URL_LENGTH) {
                break;
            }
            stringBuffer2.append(stringBuffer3);
        }
        if (stringBuffer2.length() < 1) {
            return str8;
        }
        stringBuffer.append(stringBuffer2);
        if (!TextUtils.isEmpty(str4) && stringBuffer.length() + str4.length() + 33 <= MAX_URL_LENGTH) {
            stringBuffer.append("&");
            stringBuffer.append(str4);
        }
        return stringBuffer.toString();
    }

    public String _proxyUrl(String str, String str2, long j, String[] strArr, Resolution resolution, String str3, VideoInfo videoInfo, String str4, String str5, boolean z, boolean z2, String str6, long j2, String[] strArr2, int i, String str7, boolean z3, int i2, int i3) {
        return _proxyUrl(str, str2, j, strArr, resolution, str3, videoInfo, str4, str5, z, z2, str6, j2, strArr2, i, str7, z3, i2, i3, null, null);
    }

    public void clearAllCaches(boolean z) {
        if (this.mState != 0) {
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            if (this.mEnableHLSProxy == 1) {
                this.mDataLoaderHelperAdapter.removeAllHLSCache();
            }
            StrategyManager.instance().mdlCleanCache();
            SubtitleDiskCache.diskCache(this.mContext).clear();
            AVMDLDataLoader aVMDLDataLoader = this.mInnerDataLoader;
            if (aVMDLDataLoader == null) {
                TTVideoEngineLog.e(TAG, "mInnerDataLoader == null");
            } else if (z) {
                aVMDLDataLoader.forceClearAllCaches();
            } else {
                aVMDLDataLoader.clearAllCaches();
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public String proxyUrl(String str, String str2, String str3) {
        return proxyUrl(str, str2, new String[]{str3}, null, null);
    }

    public boolean startDownload(String str, boolean z) {
        boolean z2 = false;
        if (!FeatureManager.hasPermission() || this.mState != 0) {
            return false;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            if (this.mInnerDataLoader != null && !TextUtils.isEmpty(str)) {
                if (!((this.mEnableHLSProxy == 1 && z) ? this.mDataLoaderHelperAdapter.downloadHlsSource(str) : false)) {
                    this.mInnerDataLoader.downloadResource(str);
                }
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(TAG, "[downloader] start download resource = " + str);
                }
                z2 = true;
            }
        } catch (Throwable th) {
            try {
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                    TTVideoEngineLog.d(th);
                }
            } catch (Throwable unused) {
            }
        }
        this.mLock.unlock(ABLock.TYPE_READ);
        return z2;
    }

    public class DataLoaderHeartBeat {
        private MyHeartBeatTask mHbTask;
        private Timer mHbTimer;

        public class MyHeartBeatTask extends TimerTask {
            private AVMDLDataLoader mDataLoader;

            public MyHeartBeatTask(AVMDLDataLoader aVMDLDataLoader) {
                this.mDataLoader = aVMDLDataLoader;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    AVMDLDataLoader aVMDLDataLoader = this.mDataLoader;
                    if (aVMDLDataLoader != null) {
                        aVMDLDataLoader.onLogInfo(70, 0, aVMDLDataLoader.getStringValue(1011));
                    }
                } catch (Exception e) {
                    if (TTVideoEngineLog.isPredicateLoglevelTurnOn(1)) {
                        TTVideoEngineLog.d(e);
                    }
                }
            }
        }

        private DataLoaderHeartBeat() {
            this.mHbTimer = null;
            this.mHbTask = null;
        }

        public void start(AVMDLDataLoader aVMDLDataLoader, int i) {
            if (this.mHbTask == null && this.mHbTimer == null && i > 0) {
                this.mHbTask = new MyHeartBeatTask(aVMDLDataLoader);
                Timer timer = new Timer();
                this.mHbTimer = timer;
                long j = i;
                timer.schedule(this.mHbTask, j, j);
            }
        }

        public void stop() {
            Timer timer = this.mHbTimer;
            if (timer != null) {
                timer.cancel();
            }
        }

        public /* synthetic */ DataLoaderHeartBeat(DataLoaderHelper dataLoaderHelper, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public String _proxyUrl(String str, String str2, long j, String[] strArr, Resolution resolution, String str3, VideoInfo videoInfo, String str4, String str5, boolean z, boolean z2, String str6, long j2, String[] strArr2, int i, String str7, boolean z3, int i2, int i3, String str8, String str9) {
        boolean z4;
        boolean z5;
        String str10;
        boolean zConvertHLSProxyUrl;
        String[] strArr3;
        int i4;
        if (this.mState != 0) {
            this.mInvalidCode = IVideoEventLogger.MdlInvalidCode.StateError.ordinal();
            return null;
        }
        if (!TextUtils.isEmpty(str) && strArr != null && strArr.length >= 1) {
            String[] strArr4 = (String[]) strArr.clone();
            for (int i5 = 0; i5 < strArr4.length; i5++) {
                if (!_supportProxy(strArr4[i5], i3)) {
                    this.mInvalidCode = IVideoEventLogger.MdlInvalidCode.ProxyNotSupport.ordinal();
                    TTVideoEngineLog.d(TAG, "not support");
                    return strArr4[i5];
                }
            }
            if (this.mInnerDataLoader == null) {
                TTVideoEngineLog.e(TAG, "start mdl first");
                this.mInvalidCode = IVideoEventLogger.MdlInvalidCode.StateError.ordinal();
                return null;
            }
            if (this.mEnableHls == 1) {
                boolean z6 = z2 || FormatProvider.FormatProviderHolder.isM3u8(strArr4[0]);
                if (!z6) {
                    z4 = z;
                } else if (this.mEnableHLSProxy == 1) {
                    z4 = !this.mHLSProxyValid;
                } else {
                    z5 = z6;
                    z4 = true;
                }
                z5 = z6;
            } else {
                z4 = z;
                z5 = false;
            }
            this.mInvalidCode = IVideoEventLogger.MdlInvalidCode.StateError.ordinal();
            this.mLock.lock(ABLock.TYPE_READ);
            try {
                String localAddr = "";
                if (this.mCloseLocalServer) {
                    if (!this.mInnerDataLoader.isRunning()) {
                        TTVideoEngineLog.e(TAG, "dataloader is not running");
                        return null;
                    }
                } else {
                    localAddr = this.mInnerDataLoader.getLocalAddr();
                    if (TextUtils.isEmpty(localAddr)) {
                        TTVideoEngineLog.e(TAG, "local host error");
                        return null;
                    }
                }
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(TAG, "proxy url, mInvalidMdlProcotol: " + this.mInvalidMdlProcotol);
                }
                boolean z7 = this.mEnableMdlProtocol;
                if (!this.mCloseLocalServer && this.mForbidNativeMDLForOriUrl && !TTHelper.isTranscodeUrlList(strArr4)) {
                    TTVideoEngineLog.i(TAG, "url not transcode, not use native mdl");
                    z7 = false;
                }
                boolean z8 = z4 || this.mInvalidMdlProcotol || !z7;
                if (this.mCloseLocalServer && z8) {
                    TTVideoEngineLog.e(TAG, "use local server but local server closed");
                    return null;
                }
                String str11 = localAddr;
                boolean z9 = true;
                String strProxyQuery = proxyQuery(str, str2, 0L, j, strArr4, str4, str5, z5, str6, i, i2);
                if (TextUtils.isEmpty(strProxyQuery)) {
                    return null;
                }
                StringBuffer stringBuffer = new StringBuffer();
                int i6 = this.mMdlDataSourceId;
                this.mMdlDataSourceId = i6 + 1;
                if (this.mEnableHLSProxy != 1 || ((i4 = this.mEnableCheckHLSProxyVVCtrl) != 0 && (i4 != 1 || i3 != 1))) {
                    z9 = false;
                }
                if (z5 && z9) {
                    zConvertHLSProxyUrl = this.mDataLoaderHelperAdapter.convertHLSProxyUrl(stringBuffer);
                    str10 = str8;
                } else {
                    if (TextUtils.isEmpty(str8)) {
                        str10 = str8;
                    } else {
                        str10 = str8;
                        stringBuffer.append(str10);
                        stringBuffer.append("://");
                    }
                    zConvertHLSProxyUrl = false;
                }
                if (z8) {
                    stringBuffer.append("http://");
                    stringBuffer.append(str11);
                    stringBuffer.append("/");
                    stringBuffer.append(i6);
                } else {
                    stringBuffer.append(MDL_PREFIX);
                    stringBuffer.append("id");
                    stringBuffer.append(i6);
                    stringBuffer.append("/");
                }
                stringBuffer.append(strProxyQuery);
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(strProxyQuery);
                String auth = this.mInnerDataLoader.getAuth(strProxyQuery);
                if (!TextUtils.isEmpty(auth)) {
                    stringBuffer.append("&ah=");
                    stringBuffer.append(auth);
                    stringBuffer2.append("&ah=");
                    stringBuffer2.append(auth);
                }
                if (zConvertHLSProxyUrl) {
                    DataLoaderHelperAdapter.HlsProxyQueryParam hlsProxyQueryParam = new DataLoaderHelperAdapter.HlsProxyQueryParam();
                    if (videoInfo != null) {
                        hlsProxyQueryParam.urlExpires = videoInfo.mURLExpires;
                        strArr3 = strArr2;
                    } else {
                        strArr3 = strArr2;
                        if (strArr3 != null) {
                            hlsProxyQueryParam.urlExpires = strArr3;
                        }
                    }
                    hlsProxyQueryParam.id = str7;
                    hlsProxyQueryParam.enableInfoCallback = z3;
                    hlsProxyQueryParam.privateFFmpegProto = str10;
                    hlsProxyQueryParam.convertUrlOrder = str9;
                    String strBuildQuery = hlsProxyQueryParam.buildQuery();
                    if (!TextUtils.isEmpty(strBuildQuery)) {
                        stringBuffer.append("&hlsproxyQuery=");
                        stringBuffer.append(strBuildQuery);
                    }
                } else {
                    strArr3 = strArr2;
                }
                String string = stringBuffer.toString();
                if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                    TTVideoEngineLog.i(TAG, "_proxyUrl: " + string);
                }
                this.mLock.unlock(ABLock.TYPE_READ);
                DataLoaderTaskItem dataLoaderTaskItemPopItemForVideoId = this.mAllPlayTasks.popItemForVideoId(str2);
                if (dataLoaderTaskItemPopItemForVideoId == null) {
                    dataLoaderTaskItemPopItemForVideoId = new DataLoaderTaskItem();
                }
                DataLoaderTaskItem.TrackItem trackItemAddTrackItemByKey = dataLoaderTaskItemPopItemForVideoId.addTrackItemByKey(str);
                if (trackItemAddTrackItemByKey != null) {
                    trackItemAddTrackItemByKey.mTaskKey = str;
                    dataLoaderTaskItemPopItemForVideoId.mVideoId = str2;
                    trackItemAddTrackItemByKey.mProxyUrl = string;
                    trackItemAddTrackItemByKey.mUsingResolution = resolution;
                    trackItemAddTrackItemByKey.mDecryptionKey = str3;
                    trackItemAddTrackItemByKey.mVideoInfo = videoInfo;
                    trackItemAddTrackItemByKey.mUrls = strArr4;
                    trackItemAddTrackItemByKey.mLocalFilePath = str4;
                    trackItemAddTrackItemByKey.mExternalInfo = str5;
                    trackItemAddTrackItemByKey.mUrlExpireTimes = strArr3;
                    this.mAllPlayTasks.enqueueItem(dataLoaderTaskItemPopItemForVideoId);
                }
                this.mInvalidCode = IVideoEventLogger.MdlInvalidCode.None.ordinal();
                return string;
            } finally {
                this.mLock.unlock(ABLock.TYPE_READ);
            }
        }
        this.mInvalidCode = IVideoEventLogger.MdlInvalidCode.ParamsWrong.ordinal();
        return null;
    }

    public String downloadUrl(String str, @Nullable String str2, String[] strArr, int i) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length < 1) {
            return null;
        }
        return downloadProxyQuery(str, str2, 0L, 0L, strArr, null, null, false, null, i, 0L, 0);
    }

    public String proxyUrl(String str, String str2, String[] strArr, Resolution resolution, String str3) {
        return _proxyUrl(str, str2, 0L, strArr, resolution, str3, null, null, null, false, false, null, 0L, null, -1, null, false, -1);
    }

    public String proxyUrl(String str, String str2, String[] strArr, Resolution resolution, String str3, String str4) {
        return _proxyUrl(str, str2, 0L, strArr, resolution, str3, null, str4, null, false, false, null, 0L, null, -1, null, false, -1);
    }

    public String downloadUrl(String str, @Nullable String str2, String[] strArr, int i, String str3, int i2) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length < 1) {
            return null;
        }
        return downloadProxyQuery(str, str2, 0L, 0L, strArr, str3, null, false, null, i, 0L, i2);
    }

    public class DataLoaderTaskQueue {
        final String name;
        private final ReentrantLock mLock = new ReentrantLock();
        private final ArrayList<DataLoaderTaskItem> mTaskItems = new ArrayList<>();
        private long mMaxCount = 0;

        public DataLoaderTaskQueue(String str) {
            this.name = str;
        }

        private Boolean _enoughItems() {
            if (this.mMaxCount >= 1) {
                return Boolean.valueOf(((long) this.mTaskItems.size()) >= this.mMaxCount);
            }
            return Boolean.FALSE;
        }

        public DataLoaderTaskItem backItem() {
            this.mLock.lock();
            if (this.mTaskItems.size() == 0) {
                this.mLock.unlock();
                return null;
            }
            DataLoaderTaskItem dataLoaderTaskItem = this.mTaskItems.get(r0.size() - 1);
            this.mLock.unlock();
            return dataLoaderTaskItem;
        }

        public boolean containItem(String str) {
            int i = 0;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Boolean bool = Boolean.FALSE;
            this.mLock.lock();
            while (true) {
                if (i >= this.mTaskItems.size()) {
                    break;
                }
                if (this.mTaskItems.get(i).getTrackItem(str) != null) {
                    bool = Boolean.TRUE;
                    break;
                }
                i++;
            }
            this.mLock.unlock();
            return bool.booleanValue();
        }

        public long count() {
            this.mLock.lock();
            long size = this.mTaskItems.size();
            this.mLock.unlock();
            return size;
        }

        public boolean enqueueItem(DataLoaderTaskItem dataLoaderTaskItem) {
            Boolean bool;
            if (dataLoaderTaskItem == null || dataLoaderTaskItem.mTracks.size() == 0) {
                return false;
            }
            this.mLock.lock();
            if (_enoughItems().booleanValue()) {
                bool = Boolean.FALSE;
            } else {
                this.mTaskItems.add(dataLoaderTaskItem);
                bool = Boolean.TRUE;
            }
            TTVideoEngineLog.d(DataLoaderHelper.TAG, "[Queue] " + this.name + " add item " + dataLoaderTaskItem.mVideoId + " " + bool);
            this.mLock.unlock();
            return bool.booleanValue();
        }

        public DataLoaderTaskItem frontItem() {
            this.mLock.lock();
            if (this.mTaskItems.size() == 0) {
                this.mLock.unlock();
                return null;
            }
            DataLoaderTaskItem dataLoaderTaskItem = this.mTaskItems.get(0);
            this.mLock.unlock();
            return dataLoaderTaskItem;
        }

        public DataLoaderTaskItem itemForKey(String str) {
            DataLoaderTaskItem dataLoaderTaskItem = null;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            this.mLock.lock();
            int i = 0;
            while (true) {
                if (i >= this.mTaskItems.size()) {
                    break;
                }
                DataLoaderTaskItem dataLoaderTaskItem2 = this.mTaskItems.get(i);
                if (dataLoaderTaskItem2.getTrackItem(str) != null) {
                    dataLoaderTaskItem = dataLoaderTaskItem2;
                    break;
                }
                i++;
            }
            this.mLock.unlock();
            return dataLoaderTaskItem;
        }

        public DataLoaderTaskItem itemForVideoId(String str) {
            DataLoaderTaskItem dataLoaderTaskItem = null;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            this.mLock.lock();
            int i = 0;
            while (true) {
                if (i >= this.mTaskItems.size()) {
                    break;
                }
                DataLoaderTaskItem dataLoaderTaskItem2 = this.mTaskItems.get(i);
                if (!TextUtils.isEmpty(dataLoaderTaskItem2.mVideoId) && dataLoaderTaskItem2.mVideoId.equals(str)) {
                    dataLoaderTaskItem = dataLoaderTaskItem2;
                    break;
                }
                i++;
            }
            this.mLock.unlock();
            return dataLoaderTaskItem;
        }

        public DataLoaderTaskItem popBackItem() {
            this.mLock.lock();
            if (this.mTaskItems.size() == 0) {
                this.mLock.unlock();
                return null;
            }
            DataLoaderTaskItem dataLoaderTaskItem = this.mTaskItems.get(r0.size() - 1);
            this.mTaskItems.remove(dataLoaderTaskItem);
            TTVideoEngineLog.d(DataLoaderHelper.TAG, "[Queue] " + this.name + " remove item " + dataLoaderTaskItem.mVideoId);
            this.mLock.unlock();
            return dataLoaderTaskItem;
        }

        public DataLoaderTaskItem popFrontItem() {
            this.mLock.lock();
            if (this.mTaskItems.size() == 0) {
                this.mLock.unlock();
                return null;
            }
            DataLoaderTaskItem dataLoaderTaskItem = this.mTaskItems.get(0);
            this.mTaskItems.remove(dataLoaderTaskItem);
            TTVideoEngineLog.d(DataLoaderHelper.TAG, "[Queue] " + this.name + " remove item " + dataLoaderTaskItem.mVideoId);
            this.mLock.unlock();
            return dataLoaderTaskItem;
        }

        public DataLoaderTaskItem popItem(String str) {
            DataLoaderTaskItem dataLoaderTaskItem = null;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            this.mLock.lock();
            int i = 0;
            while (true) {
                if (i >= this.mTaskItems.size()) {
                    break;
                }
                DataLoaderTaskItem dataLoaderTaskItem2 = this.mTaskItems.get(i);
                if (dataLoaderTaskItem2.getTrackItem(str) != null) {
                    dataLoaderTaskItem = dataLoaderTaskItem2;
                    break;
                }
                i++;
            }
            if (dataLoaderTaskItem != null) {
                this.mTaskItems.remove(dataLoaderTaskItem);
                TTVideoEngineLog.d(DataLoaderHelper.TAG, "[Queue] " + this.name + " remove item " + dataLoaderTaskItem.mVideoId);
            }
            this.mLock.unlock();
            return dataLoaderTaskItem;
        }

        public DataLoaderTaskItem popItemForVideoId(String str) {
            DataLoaderTaskItem dataLoaderTaskItem = null;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            this.mLock.lock();
            int i = 0;
            while (true) {
                if (i >= this.mTaskItems.size()) {
                    break;
                }
                DataLoaderTaskItem dataLoaderTaskItem2 = this.mTaskItems.get(i);
                if (!TextUtils.isEmpty(dataLoaderTaskItem2.mVideoId) && dataLoaderTaskItem2.mVideoId.equals(str)) {
                    dataLoaderTaskItem = dataLoaderTaskItem2;
                    break;
                }
                i++;
            }
            if (dataLoaderTaskItem != null) {
                this.mTaskItems.remove(dataLoaderTaskItem);
                TTVideoEngineLog.d(DataLoaderHelper.TAG, "[Queue] " + this.name + " remove item " + dataLoaderTaskItem.mVideoId);
            }
            this.mLock.unlock();
            return dataLoaderTaskItem;
        }

        public void removeAll() {
            try {
                this.mLock.lock();
                this.mTaskItems.clear();
            } finally {
                this.mLock.unlock();
            }
        }

        public void setMaxCount(long j) {
            this.mMaxCount = j;
        }

        public ArrayList<DataLoaderTaskItem> toArray() {
            try {
                this.mLock.lock();
                ArrayList<DataLoaderTaskItem> arrayList = new ArrayList<>();
                arrayList.addAll(this.mTaskItems);
                return arrayList;
            } finally {
                this.mLock.unlock();
            }
        }

        public DataLoaderTaskItem popItem(DataLoaderTaskItem dataLoaderTaskItem) {
            DataLoaderTaskItem dataLoaderTaskItemPopItem;
            if (TextUtils.isEmpty(dataLoaderTaskItem.mVideoId)) {
                dataLoaderTaskItemPopItem = null;
            } else {
                dataLoaderTaskItemPopItem = popItemForVideoId(dataLoaderTaskItem.mVideoId);
                if (dataLoaderTaskItemPopItem != null) {
                    return dataLoaderTaskItemPopItem;
                }
            }
            Iterator<DataLoaderTaskItem.TrackItem> it = dataLoaderTaskItem.mTracks.iterator();
            while (it.hasNext() && (dataLoaderTaskItemPopItem = popItem(it.next().mTaskKey)) == null) {
            }
            return dataLoaderTaskItemPopItem;
        }
    }

    public void addTask(PreloaderVidItem preloaderVidItem) throws Throwable {
        DataLoaderHelper dataLoaderHelper;
        if (preloaderVidItem != null && this.mState == 0) {
            if (TextUtils.isEmpty(preloaderVidItem.mVideoId)) {
                TTVideoEngineLog.e(TAG, "videoId invalid.");
                return;
            }
            String str = preloaderVidItem.mVideoId + "_" + preloaderVidItem.mResolution.toString(0) + preloaderVidItem.mCodecType + preloaderVidItem.mDashEnable + preloaderVidItem.mHlsEnable + preloaderVidItem.mEncryptEnable;
            this.mLock.lock(ABLock.TYPE_READ);
            try {
                dataLoaderHelper = this;
            } catch (Throwable th) {
                th = th;
                dataLoaderHelper = this;
            }
            try {
                dataLoaderHelper._addTask(str, preloaderVidItem.mVideoId, preloaderVidItem.mPreloadSize, preloaderVidItem, null, null);
                dataLoaderHelper.mLock.unlock(ABLock.TYPE_READ);
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                dataLoaderHelper.mLock.unlock(ABLock.TYPE_READ);
                throw th3;
            }
        }
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public String getStringValue(int i, long j, String str) {
        PreloaderURLItem preloaderURLItem;
        HashMap<String, String> customHttpHeaders;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(TAG, "[preload] getStringValue, key = " + str);
        }
        if (i != 1506) {
            if (i != 1509 || this.mListener == null || TextUtils.isEmpty(str) || (customHttpHeaders = this.mListener.getCustomHttpHeaders(str)) == null || customHttpHeaders.size() == 0) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            for (String str2 : customHttpHeaders.keySet()) {
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(customHttpHeaders.get(str2))) {
                    sb.append(str2);
                    sb.append(": ");
                    sb.append(customHttpHeaders.get(str2));
                    sb.append("\r\n");
                }
            }
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(TAG, String.format("[customheader] get custom header:%s url: %s", str, sb.toString()));
            }
            return sb.toString();
        }
        DataLoaderTaskQueue dataLoaderTaskQueue = this.mAllPreloadTasks;
        DataLoaderTaskItem dataLoaderTaskItemItemForKey = dataLoaderTaskQueue != null ? dataLoaderTaskQueue.itemForKey(str) : null;
        if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
            TTVideoEngineLog.i(TAG, "[preload] getStringValue, key = " + str);
        }
        if (dataLoaderTaskItemItemForKey != null && (preloaderURLItem = dataLoaderTaskItemItemForKey.mURLItem) != null && preloaderURLItem.getProvider() != null) {
            String key = dataLoaderTaskItemItemForKey.mURLItem.getProvider().getKey();
            String[] urls = dataLoaderTaskItemItemForKey.mURLItem.getProvider().getUrls();
            DataLoaderTaskItem.TrackItem trackItem = dataLoaderTaskItemItemForKey.getTrackItem(str);
            long j2 = trackItem.mPreSize;
            long preloadSize = dataLoaderTaskItemItemForKey.mURLItem.getProvider().getPreloadSize();
            String cacheDir = dataLoaderTaskItemItemForKey.mURLItem.getProvider().getCacheDir();
            String str3 = dataLoaderTaskItemItemForKey.mTag != null ? "tag=" + TTHelper.encodeUrl(dataLoaderTaskItemItemForKey.mTag) : null;
            String str4 = key;
            String strProxyQuery = proxyQuery(str4, key, trackItem.mPreloadOffset, preloadSize, urls, cacheDir, str3, false, null, -1, -1);
            if (TextUtils.isEmpty(str4)) {
                str4 = str;
            }
            trackItem.mTaskKey = str4;
            if (TTVideoEngineLog.isPredicateLoglevelTurnOn(2)) {
                TTVideoEngineLog.i(TAG, String.format("[preload] get proxxy url from url: %s", strProxyQuery));
            }
            return strProxyQuery;
        }
        return null;
    }

    public void addTask(PreloaderURLItem preloaderURLItem) throws Throwable {
        DataLoaderHelper dataLoaderHelper;
        if (preloaderURLItem == null) {
            TTVideoEngineLog.e(TAG, "[preload] url item invalid");
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            dataLoaderHelper = this;
        } catch (Throwable th) {
            th = th;
            dataLoaderHelper = this;
        }
        try {
            dataLoaderHelper._addTask(preloaderURLItem.getKey(), preloaderURLItem.getVideoId(), preloaderURLItem.getPreloadSize(), null, null, preloaderURLItem);
            dataLoaderHelper.mLock.unlock(ABLock.TYPE_READ);
        } catch (Throwable th2) {
            th = th2;
            Throwable th3 = th;
            dataLoaderHelper.mLock.unlock(ABLock.TYPE_READ);
            throw th3;
        }
    }

    public void addTask(PreloaderVidSubtitleItem preloaderVidSubtitleItem) throws Throwable {
        DataLoaderHelper dataLoaderHelper;
        if (preloaderVidSubtitleItem == null) {
            TTVideoEngineLog.e(TAG, "[preload] subtitle vid item invalid");
            return;
        }
        this.mLock.lock(ABLock.TYPE_READ);
        try {
            dataLoaderHelper = this;
            try {
                dataLoaderHelper._addTask(preloaderVidSubtitleItem.getKey(), preloaderVidSubtitleItem.getVideoId(), preloaderVidSubtitleItem.getPreloadSize(), null, null, null, preloaderVidSubtitleItem);
                dataLoaderHelper.mLock.unlock(ABLock.TYPE_READ);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                dataLoaderHelper.mLock.unlock(ABLock.TYPE_READ);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            dataLoaderHelper = this;
        }
    }

    public void addTask(String str, String str2, VideoModel videoModel, Resolution resolution, long j) {
        addTask(new PreloaderVideoModelItem(videoModel, resolution, j, (PreloaderFilePathListener) null));
    }

    public void addTask(VideoModel videoModel, Resolution resolution, long j) {
        addTask(videoModel, resolution, (Map<Integer, String>) null, j);
    }

    public void addTask(VideoModel videoModel, Resolution resolution, Map<Integer, String> map, long j) {
        PreloaderVideoModelItem preloaderVideoModelItem = new PreloaderVideoModelItem(videoModel, resolution, j, (PreloaderFilePathListener) null);
        preloaderVideoModelItem.mParams = map;
        addTask(preloaderVideoModelItem);
    }

    public void addTask(IVideoModel iVideoModel, Resolution resolution, long j) {
        addTask(iVideoModel, resolution, (Map<Integer, String>) null, j);
    }

    public void addTask(IVideoModel iVideoModel, Resolution resolution, Map<Integer, String> map, long j) {
        PreloaderVideoModelItem preloaderVideoModelItem = new PreloaderVideoModelItem(iVideoModel, resolution, j, (PreloaderFilePathListener) null);
        preloaderVideoModelItem.mParams = map;
        addTask(preloaderVideoModelItem);
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x021d A[EDGE_INSN: B:290:0x021d->B:253:0x021d BREAK  A[LOOP:2: B:232:0x01d3->B:291:0x01d3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x01d3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void addTask(com.ss.ttvideoengine.PreloaderVideoModelItem r18) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper.addTask(com.ss.ttvideoengine.PreloaderVideoModelItem):void");
    }

    public void addTask(String str, String str2, String str3, long j) throws Throwable {
        if (TextUtils.isEmpty(str3)) {
            TTVideoEngineLog.e(TAG, "[preload] url invalid.");
        } else {
            addTask(new PreloaderURLItem(str, str2, j, new String[]{str3}));
        }
    }

    public void addTask(String str, String str2, String[] strArr, long j) throws Throwable {
        if (strArr != null && strArr.length != 0) {
            addTask(new PreloaderURLItem(str, str2, j, strArr));
        } else {
            TTVideoEngineLog.e(TAG, "urls invalid.");
        }
    }

    public void addTask(String str, String str2, String[] strArr, long j, String str3) throws Throwable {
        if (strArr != null && strArr.length != 0) {
            addTask(new PreloaderURLItem(str, str2, j, strArr, str3));
        } else {
            TTVideoEngineLog.e(TAG, "urls invalid.");
        }
    }

    public void addTask(String str, String str2, long j, String str3) {
        if (TextUtils.isEmpty(str)) {
            TTVideoEngineLog.e(TAG, "url invalid.");
        } else {
            addTask(new String[]{str}, str2, j, str3);
        }
    }

    public void addTask(String[] strArr, String str, long j, String str2) {
        if (strArr != null && strArr.length != 0) {
            this.mLock.lock(ABLock.TYPE_READ);
            try {
                String strKeyFromFilePath = TTHelper.keyFromFilePath(this.mContext, str2);
                PreloaderURLItem preloaderURLItem = new PreloaderURLItem(str, j, strArr, str2);
                preloaderURLItem.setKey(strKeyFromFilePath);
                addTask(preloaderURLItem);
                return;
            } finally {
                this.mLock.unlock(ABLock.TYPE_READ);
            }
        }
        TTVideoEngineLog.e(TAG, "urls invalid.");
    }

    public void addTask(String str, String str2, long j, DataLoaderResourceProvider dataLoaderResourceProvider, String str3) throws Throwable {
        if (dataLoaderResourceProvider == null) {
            TTVideoEngineLog.e(TAG, "provider invalid.");
        } else {
            addTask(new PreloaderURLItem(str, str2, j, dataLoaderResourceProvider, str3));
        }
    }
}
