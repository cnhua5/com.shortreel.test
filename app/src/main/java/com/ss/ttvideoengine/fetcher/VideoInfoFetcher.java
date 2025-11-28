package com.ss.ttvideoengine.fetcher;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.InfoWrapper;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngineConfig;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.VideoModelCache;
import com.ss.ttvideoengine.database.VideoModelDBManager;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.vmp.VMPHelper;
import com.ss.ttvideoengine.net.ChannelSelect;
import com.ss.ttvideoengine.net.NetUtils;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.thinkup.core.common.n.mo;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class VideoInfoFetcher {
    private static final String KEY_CODE = "code";
    private static final String KEY_LOGID = "tttrace_id";
    private static final String KEY_MESSAGE = "message";
    private static final int MSG_IS_ERROR = 1;
    private static final int MSG_IS_EXCEPTION = 3;
    private static final int MSG_IS_RETRY = 0;
    private static final int MSG_IS_SUCCESS = 2;
    private static final String TAG = "VideoInfoFetcher";
    private static HashMap<String, Integer> errorMapping;
    private String[] EnvParamsStrs;
    private String[] ParamsStrs;
    private Map<String, String> fetchHeaders;
    private boolean isExternNetClient;
    private String mApiString;
    private String mAuth;
    private boolean mCancelled;
    private Context mContext;
    private JSONObject mEnvParams;
    private int mErrorCode;
    private Future mFuture;
    private boolean mGetMethodEnable;
    private Handler mHandler;
    private String mHost;
    private String mKeyseed;
    private FetcherListener mListener;
    private int mMaxRetryCount;
    private TTVNetClient mNetworkSession;
    private JSONObject mParams;
    private int mPlayVersion;
    private String mProjectTag;
    private HashMap<String, Resolution> mResolutionMap;
    private int mRetryIndex;
    private long mStartFetchT;
    private ArrayList<String> mTriedHost;
    private int mType;
    private String mURLWithoutParams;
    private boolean mUseFallbakApi;
    private boolean mUseVideoModelCache;
    private boolean mUseVideoModelCacheForce;
    private String mVID;
    public VideoModel mVideoModel;
    private TreeMap<String, String> queryMap;
    private static final HandlerThread OWN_HANDLER_THREAD = new HandlerThread("VideoInforFetcher HandlerThread");
    private static volatile boolean handlerThreadisStarted = false;

    /* renamed from: com.ss.ttvideoengine.fetcher.VideoInfoFetcher$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() throws SecurityException {
            VideoModelDBManager.CacheInfo cacheInfoQuery = VideoModelDBManager.query(VideoInfoFetcher.this.mVID);
            if (cacheInfoQuery != null && !TextUtils.isEmpty(cacheInfoQuery.videoModelStr)) {
                try {
                    JSONObject jSONObject = new JSONObject(cacheInfoQuery.videoModelStr);
                    TTVideoEngineLog.i(VideoInfoFetcher.TAG, "using videomodel from DB");
                    VideoInfoFetcher.this._getInfoSuccess(jSONObject, cacheInfoQuery);
                    return;
                } catch (Exception e) {
                    TTVideoEngineLog.e(VideoInfoFetcher.TAG, e.toString());
                }
            }
            if (TextUtils.isEmpty(VideoInfoFetcher.this.mApiString)) {
                VideoInfoFetcher.this._notifyError(new Error(Error.FetchingInfo, -9999, "apistring empty and no cache"));
            } else {
                VideoInfoFetcher videoInfoFetcher = VideoInfoFetcher.this;
                videoInfoFetcher._beginToFetch(videoInfoFetcher.mApiString, null);
            }
        }
    }

    /* renamed from: com.ss.ttvideoengine.fetcher.VideoInfoFetcher$2 */
    public class AnonymousClass2 implements TTVNetClient.CompletionListener {
        public AnonymousClass2() {
        }

        @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
        public void onCompletion(JSONObject jSONObject, Error error) {
            if (jSONObject == null && error != null) {
                VideoInfoFetcher.this._retryIfNeeded(error);
                return;
            }
            if (error != null) {
                VideoInfoFetcher.this.mErrorCode = error.internalCode;
            }
            VideoInfoFetcher.this._getInfoSuccess(jSONObject, null);
        }
    }

    /* renamed from: com.ss.ttvideoengine.fetcher.VideoInfoFetcher$3 */
    public class AnonymousClass3 implements TTVNetClient.CompletionListener {
        public AnonymousClass3() {
        }

        @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
        public void onCompletion(JSONObject jSONObject, Error error) {
            if (jSONObject != null || error == null) {
                VideoInfoFetcher.this._getInfoSuccess(jSONObject, null);
            } else {
                VideoInfoFetcher.this._retryIfNeeded(error);
            }
        }
    }

    public interface FetcherListener {
        void onCompletion(VideoModel videoModel, Error error);

        void onLog(String str);

        void onRetry(Error error);

        void onStatusException(int i, String str);
    }

    public static class MyHandler extends Handler {
        private final WeakReference<VideoInfoFetcher> mFetcherRef;

        public MyHandler(VideoInfoFetcher videoInfoFetcher, Looper looper) {
            super(looper);
            this.mFetcherRef = new WeakReference<>(videoInfoFetcher);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            FetcherListener fetcherListener;
            VideoInfoFetcher videoInfoFetcher = this.mFetcherRef.get();
            if (videoInfoFetcher == null || (fetcherListener = videoInfoFetcher.mListener) == null) {
                return;
            }
            if (videoInfoFetcher.mCancelled) {
                fetcherListener.onLog("fetcher is cancelled");
                return;
            }
            int i = message.what;
            if (i == 0) {
                fetcherListener.onRetry((Error) message.obj);
                return;
            }
            if (i == 1) {
                fetcherListener.onCompletion(null, (Error) message.obj);
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                fetcherListener.onStatusException(message.arg1, (String) message.obj);
            } else {
                VideoModel videoModel = (VideoModel) message.obj;
                videoInfoFetcher.mVideoModel = videoModel;
                fetcherListener.onCompletion(videoModel, null);
            }
        }
    }

    public VideoInfoFetcher(Context context, TTVNetClient tTVNetClient, String str) {
        this.mCancelled = false;
        this.mRetryIndex = 0;
        this.mType = 0;
        this.mApiString = "";
        this.mResolutionMap = null;
        this.mFuture = null;
        this.mStartFetchT = 0L;
        this.mUseVideoModelCache = false;
        this.mUseVideoModelCacheForce = false;
        this.mGetMethodEnable = true;
        this.mErrorCode = -1;
        this.mMaxRetryCount = 1;
        this.fetchHeaders = null;
        this.EnvParamsStrs = new String[]{TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, "device_id", "ac", TTVideoEngineInterface.PLAY_API_KEY_APPID, TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, TTVideoEngineInterface.PLAY_API_KEY_ABVERSION, "app_name", TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, "os_version", TTVideoEngineInterface.PLAY_API_KEY_MENIFESTVERSIONCODE, TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, "user_id", TTVideoEngineInterface.PLAY_API_KEY_WEBID, TTVideoEngineInterface.PLAY_API_KEY_PLAYERVERSION, TTVideoEngineInterface.PLAY_API_KEY_BARRAGEMASK};
        this.ParamsStrs = new String[]{TTVideoEngineInterface.PLAY_API_KEY_ACTION, "Version", "video_id", TTVideoEngineInterface.PLAY_API_KEY_CODEC, TTVideoEngineInterface.PLAY_API_KEY_BASE64, TTVideoEngineInterface.PLAY_API_KEY_URLTYPE, "format_type", TTVideoEngineInterface.PLAY_API_KEY_PTOKEN, "preload", "cdn_type"};
        this.mContext = context;
        if (EngineGlobalConfig.getInstance().isUseVideoInfoFetcherHandlerThread() && TTHelper.getLooper() == Looper.getMainLooper()) {
            if (!handlerThreadisStarted) {
                synchronized (VideoInfoFetcher.class) {
                    try {
                        if (!handlerThreadisStarted) {
                            OWN_HANDLER_THREAD.start();
                            handlerThreadisStarted = true;
                        }
                    } finally {
                    }
                }
            }
            this.mHandler = new MyHandler(this, OWN_HANDLER_THREAD.getLooper());
        } else {
            this.mHandler = new MyHandler(this, TTHelper.getLooper());
        }
        TTVNetClient tTVNetClient2 = (tTVNetClient != null || (tTVNetClient2 = TTVideoEngineConfig.gNetClient) == null) ? tTVNetClient : tTVNetClient2;
        if (tTVNetClient2 == null) {
            this.isExternNetClient = false;
            this.mNetworkSession = new TTHTTPNetwork();
        } else {
            this.isExternNetClient = true;
            this.mNetworkSession = tTVNetClient2;
        }
        this.mProjectTag = str;
        this.mMaxRetryCount = InfoWrapper.getApiRetryCount();
        this.mTriedHost = new ArrayList<>();
    }

    public void _beginToFetch(String str, JSONObject jSONObject) throws SecurityException {
        HashMap map;
        TTVideoEngineLog.i(TAG, "_beginToFetch url " + str);
        this.mStartFetchT = SystemClock.elapsedRealtime();
        if (TextUtils.isEmpty(this.mAuth)) {
            map = null;
        } else {
            map = new HashMap();
            map.put("Authorization", this.mAuth);
        }
        Map<String, String> map2 = this.fetchHeaders;
        if (map2 != null && !map2.isEmpty()) {
            if (map == null) {
                map = new HashMap();
            }
            map.putAll(this.fetchHeaders);
        }
        HashMap map3 = map;
        Method[] declaredMethods = this.mNetworkSession.getClass().getDeclaredMethods();
        if (declaredMethods != null && declaredMethods.length > 0) {
            int length = declaredMethods.length;
            int i = 0;
            while (i < length) {
                Method method = declaredMethods[i];
                if (method != null && method.getName() != null && method.getName().equals("startTask") && method.getParameterTypes().length == 5) {
                    this.mNetworkSession.startTask(str, map3, (JSONObject) null, 0, new TTVNetClient.CompletionListener() { // from class: com.ss.ttvideoengine.fetcher.VideoInfoFetcher.2
                        public AnonymousClass2() {
                        }

                        @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
                        public void onCompletion(JSONObject jSONObject2, Error error) {
                            if (jSONObject2 == null && error != null) {
                                VideoInfoFetcher.this._retryIfNeeded(error);
                                return;
                            }
                            if (error != null) {
                                VideoInfoFetcher.this.mErrorCode = error.internalCode;
                            }
                            VideoInfoFetcher.this._getInfoSuccess(jSONObject2, null);
                        }
                    });
                    return;
                } else {
                    i++;
                    str = str;
                }
            }
        }
        this.mNetworkSession.startTask(str, map3, new TTVNetClient.CompletionListener() { // from class: com.ss.ttvideoengine.fetcher.VideoInfoFetcher.3
            public AnonymousClass3() {
            }

            @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
            public void onCompletion(JSONObject jSONObject2, Error error) {
                if (jSONObject2 != null || error == null) {
                    VideoInfoFetcher.this._getInfoSuccess(jSONObject2, null);
                } else {
                    VideoInfoFetcher.this._retryIfNeeded(error);
                }
            }
        });
    }

    private void _fetchInfoInternal() throws SecurityException {
        if (this.mUseVideoModelCache && (TextUtils.isEmpty(this.mApiString) || !NetUtils.isNetAvailable(this.mContext) || this.mUseVideoModelCacheForce)) {
            TTVideoEngineLog.i(TAG, "get videomodel from DB");
            EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.fetcher.VideoInfoFetcher.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() throws SecurityException {
                    VideoModelDBManager.CacheInfo cacheInfoQuery = VideoModelDBManager.query(VideoInfoFetcher.this.mVID);
                    if (cacheInfoQuery != null && !TextUtils.isEmpty(cacheInfoQuery.videoModelStr)) {
                        try {
                            JSONObject jSONObject = new JSONObject(cacheInfoQuery.videoModelStr);
                            TTVideoEngineLog.i(VideoInfoFetcher.TAG, "using videomodel from DB");
                            VideoInfoFetcher.this._getInfoSuccess(jSONObject, cacheInfoQuery);
                            return;
                        } catch (Exception e) {
                            TTVideoEngineLog.e(VideoInfoFetcher.TAG, e.toString());
                        }
                    }
                    if (TextUtils.isEmpty(VideoInfoFetcher.this.mApiString)) {
                        VideoInfoFetcher.this._notifyError(new Error(Error.FetchingInfo, -9999, "apistring empty and no cache"));
                    } else {
                        VideoInfoFetcher videoInfoFetcher = VideoInfoFetcher.this;
                        videoInfoFetcher._beginToFetch(videoInfoFetcher.mApiString, null);
                    }
                }
            });
        } else {
            if (TextUtils.isEmpty(this.mApiString)) {
                _notifyError(new Error(Error.FetchingInfo, -9999, "apistring empty"));
                return;
            }
            if (!this.mTriedHost.contains(this.mHost)) {
                this.mTriedHost.add(this.mHost);
            }
            _beginToFetch(this.mApiString, null);
        }
    }

    public void _getInfoSuccess(JSONObject jSONObject, VideoModelDBManager.CacheInfo cacheInfo) {
        TTVideoEngineLog.i(TAG, "_getInfoSuccess");
        synchronized (this) {
            try {
                ChannelSelect.getInstance().setChannelSelected(this.mPlayVersion, this.mHost);
                if (!this.mCancelled && jSONObject != null) {
                    VideoModel videoModel = new VideoModel();
                    if (jSONObject.has("ResponseMetadata") || jSONObject.has("Result")) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ResponseMetadata");
                        if (jSONObjectOptJSONObject == null) {
                            TTVideoEngineLog.i(TAG, "_getInfoSuccess metadata is null");
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("Error");
                        if (jSONObjectOptJSONObject2 != null) {
                            Error error = new Error(Error.FetchingInfo, Error.AuthFail, this.mPlayVersion == 2 ? parseErrorCode(jSONObjectOptJSONObject2) : this.mErrorCode, jSONObjectOptJSONObject2.toString() + " RequestId:" + jSONObjectOptJSONObject.optString("RequestId"));
                            error.parameters.put("log_id", jSONObjectOptJSONObject.optString("RequestId"));
                            _retryIfNeeded(error);
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("Result");
                        if (jSONObjectOptJSONObject3 == null) {
                            _retryIfNeeded(new Error(Error.FetchingInfo, Error.ResultEmpty, "fetched info Result is empty"));
                            return;
                        }
                        if (this.mPlayVersion == 2) {
                            try {
                                jSONObjectOptJSONObject3 = jSONObjectOptJSONObject3.optJSONObject("Data");
                            } catch (Throwable th) {
                                _retryIfNeeded(new Error(Error.FetchingInfo, Error.FetchDecryptError, th.toString()));
                                return;
                            }
                        }
                        if (jSONObjectOptJSONObject3 == null) {
                            _retryIfNeeded(new Error(Error.FetchingInfo, Error.ResultEmpty, "fetched info Data is empty"));
                            return;
                        }
                        JSONObject jSONObjectDecryptCacheInfo = VMPHelper.decryptCacheInfo(this.mContext, jSONObjectOptJSONObject3);
                        if (jSONObjectDecryptCacheInfo == null) {
                            VideoModelDBManager.delete(this.mVID);
                            VideoModelCache.getInstance().remove(this.mVID, this.mApiString);
                            _retryIfNeeded(new Error(Error.FetchingInfo, Error.VideoModelExtractError, "fetched info Result is empty after decrypt"));
                            return;
                        }
                        try {
                            videoModel.extractFields(jSONObjectDecryptCacheInfo);
                            if (videoModel.hasData() && videoModel.getVideoRefInt(4) != 10 && videoModel.getVideoRefInt(4) != 0 && this.mType == 0) {
                                _notifyException(videoModel.getVideoRefInt(4), "ver2 server side error,hh");
                                return;
                            }
                        } catch (Throwable unused) {
                            _retryIfNeeded(new Error(Error.FetchingInfo, Error.VideoModelExtractError, "fetched info Result is empty after decrypt"));
                            return;
                        }
                    }
                    videoModel.setUpResolution(this.mResolutionMap);
                    _notifySuccess(videoModel);
                    if (this.mUseVideoModelCache) {
                        if (cacheInfo == null) {
                            VideoModelDBManager.insert(this.mVID, VMPHelper.encryptFetchInfo(this.mContext, this.mPlayVersion, jSONObject).toString());
                            VideoModelCache.getInstance().put(this.mVID, this.mApiString, videoModel);
                        } else {
                            VideoModelCache.VideoModelCacheInfo videoModelCacheInfo = new VideoModelCache.VideoModelCacheInfo();
                            videoModelCacheInfo.model = videoModel;
                            videoModelCacheInfo.modelGotTime = cacheInfo.time;
                            VideoModelCache.getInstance().put(this.mVID, (String) null, videoModelCacheInfo);
                        }
                    }
                    return;
                }
                TTVideoEngineLog.i(TAG, "_getInfoSuccess mCancelled " + this.mCancelled + " or jsonObject is null " + jSONObject);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private boolean _isTriedAllHost() {
        List<ChannelSelect.Channel> listGroupByApiVersionLocked;
        return (this.mTriedHost == null || (listGroupByApiVersionLocked = ChannelSelect.getInstance().groupByApiVersionLocked(this.mPlayVersion)) == null || listGroupByApiVersionLocked.size() != this.mTriedHost.size()) ? false : true;
    }

    public void _notifyError(Error error) {
        TTVideoEngineLog.i(TAG, "_notifyError " + error);
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, error));
    }

    private void _notifyException(int i, String str) {
        TTVideoEngineLog.i(TAG, "_notifyException " + i + ", excMessage " + str);
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3, i, 0, str));
    }

    private void _notifyShouldRetry(Error error) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(0, error));
    }

    private void _notifySuccess(VideoModel videoModel) {
        TTVideoEngineLog.i(TAG, "_notifySuccess");
        this.mHandler.sendMessage(this.mHandler.obtainMessage(2, videoModel));
    }

    private String _parseAPIString(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return "_parseAPIString:apistring is empty";
        }
        try {
            this.mHost = new URL(str).getHost();
            String[] strArrSplit = str.split("[?]");
            if (strArrSplit.length < 2) {
                return "_parseAPIString:apistring param is empty";
            }
            String[] strArrSplit2 = strArrSplit[1].split("&");
            this.mURLWithoutParams = strArrSplit[0] + "?";
            this.mEnvParams = new JSONObject();
            this.mParams = new JSONObject();
            this.queryMap = new TreeMap<>();
            for (int i = 0; i < strArrSplit2.length; i++) {
                if (this.mGetMethodEnable) {
                    String[] strArrSplit3 = strArrSplit2[i].split("=");
                    this.queryMap.put(strArrSplit3[0], strArrSplit3[1]);
                } else if (strArrSplit2[i].indexOf(TTVideoEngineInterface.PLAY_API_KEY_ACTION) == 0 || strArrSplit2[i].indexOf("Version") == 0) {
                    this.mURLWithoutParams += strArrSplit2[i];
                    this.mURLWithoutParams += "&";
                    String[] strArrSplit4 = strArrSplit2[i].split("=");
                    this.queryMap.put(strArrSplit4[0], strArrSplit4[1]);
                } else {
                    String[] strArrSplit5 = strArrSplit2[i].split("=");
                    if (strArrSplit5.length >= 2) {
                        String str2 = strArrSplit5[0];
                        String str3 = strArrSplit5[1];
                        for (int i2 = 2; i2 < strArrSplit5.length; i2++) {
                            str3 = str3 + "=" + strArrSplit5[i2];
                        }
                        int i3 = 0;
                        while (true) {
                            try {
                                String[] strArr = this.EnvParamsStrs;
                                if (i3 >= strArr.length) {
                                    break;
                                }
                                if (strArr[i3].equals(str2)) {
                                    this.mEnvParams.put(str2, str3);
                                }
                                i3++;
                            } catch (JSONException unused) {
                                return "_parseAPIString:put params error";
                            }
                        }
                        int i4 = 0;
                        while (true) {
                            String[] strArr2 = this.ParamsStrs;
                            if (i4 < strArr2.length) {
                                if (strArr2[i4].equals(str2)) {
                                    this.mParams.put(str2, str3);
                                }
                                i4++;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            String str4 = this.mURLWithoutParams;
            this.mURLWithoutParams = str4.substring(0, str4.length() - 1);
            return null;
        } catch (Throwable unused2) {
            return "_parseAPIString:apistring to URL error";
        }
    }

    public void _retryIfNeeded(Error error) {
        String str;
        String str2;
        TTVideoEngineLog.i(TAG, "_retryIfNeeded error " + error);
        synchronized (this) {
            try {
                if (this.mCancelled) {
                    return;
                }
                if (error == null) {
                    error = new Error(Error.FetchingInfo, Error.HTTPNotOK);
                } else if ((TextUtils.isEmpty(error.domain) && error.code == -9979) || TextUtils.isEmpty(error.domain)) {
                    Error error2 = new Error(Error.FetchingInfo, Error.HTTPNotOK, error.internalCode, error.description);
                    error = error2;
                }
                if (error.code == -9969) {
                    int i = error.internalCode;
                    if (i / 10000 != 10 && i != -9970) {
                        error.code = Error.InvalidVideoInfoRequest;
                    }
                    error.description += ("<apiStr:" + this.mApiString + ">");
                    _notifyError(error);
                    return;
                }
                if (error.internalCode == 502 && this.mRetryIndex >= this.mMaxRetryCount && (str = this.mApiString) != null && (str2 = this.mHost) != null) {
                    int iIndexOf = str.indexOf(str2);
                    String strSubstring = this.mApiString.substring(this.mHost.length() + iIndexOf);
                    if (!_isTriedAllHost()) {
                        String strSelectNext = ChannelSelect.getInstance().selectNext(this.mPlayVersion, this.mHost);
                        this.mApiString = this.mApiString.substring(0, iIndexOf) + strSelectNext + strSubstring;
                        this.mHost = strSelectNext;
                        this.mRetryIndex = -1;
                    }
                }
                if (this.mRetryIndex < this.mMaxRetryCount) {
                    _notifyShouldRetry(error);
                    this.mRetryIndex++;
                    _fetchInfoInternal();
                } else {
                    error.description += ("<apiStr:" + this.mApiString + ">");
                    _notifyError(error);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private int parseErrorCode(JSONObject jSONObject) {
        if (jSONObject.has("CodeN")) {
            return jSONObject.optInt("CodeN");
        }
        if (!jSONObject.has("Code")) {
            return -1;
        }
        String strOptString = jSONObject.optString("Code");
        if (TextUtils.isEmpty(strOptString)) {
            return -1;
        }
        int iIndexOf = strOptString.indexOf(mo.on0);
        if (iIndexOf > 0) {
            strOptString = strOptString.substring(0, iIndexOf);
        }
        if (errorMapping == null) {
            HashMap<String, Integer> map = new HashMap<>();
            errorMapping = map;
            map.put("InvalidClientTokenId", Integer.valueOf(Error.TOPAUTHInvalidClientTokenId));
            errorMapping.put("SignatureDoesNotMatch", Integer.valueOf(Error.TOPAUTHSignatureDoesNotMatch));
            errorMapping.put("MissingSignature", Integer.valueOf(Error.TOPAUTHMissingSignature));
            errorMapping.put("InvalidTimestamp", Integer.valueOf(Error.TOPAUTHInvalidTimestamp));
            errorMapping.put("LackProjectPolicy", Integer.valueOf(Error.TOPAUTHLackPolicy));
            errorMapping.put("AccessDenied", Integer.valueOf(Error.TOPAUTHAccessDenied));
            errorMapping.put("InternalServiceError", Integer.valueOf(Error.TOPAUTHInternalError));
            errorMapping.put("InternalServiceTimeout", Integer.valueOf(Error.TOPAUTHInternalServiceTimeout));
            errorMapping.put("FlowLimitExceeded", Integer.valueOf(Error.TOPAUTHFlowLimitExceeded));
            errorMapping.put("ServiceUnavailableTemp", Integer.valueOf(Error.TOPAUTHServiceUnavailableTemp));
            errorMapping.put("MethodNotAllowed", Integer.valueOf(Error.TOPAUTHMethodNotAllowed));
        }
        if (!errorMapping.containsKey(strOptString)) {
            return -1;
        }
        try {
            return errorMapping.get(strOptString).intValue();
        } catch (NullPointerException e) {
            e.printStackTrace();
            return -1;
        }
    }

    public void cancel() {
        synchronized (this) {
            try {
                this.mHandler.removeCallbacksAndMessages(null);
                FetcherListener fetcherListener = this.mListener;
                if (fetcherListener == null) {
                    return;
                }
                fetcherListener.onLog("fetcher cancelled");
                if (this.mCancelled) {
                    return;
                }
                this.mCancelled = true;
                Future future = this.mFuture;
                if (future != null) {
                    future.cancel(true);
                }
                this.mNetworkSession.cancel();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void fetchInfo(String str, String str2, int i, String str3) {
        TTVideoEngineLog.i(TAG, "fetchInfo apiString " + str + ", auth " + str2 + ", playversion " + i + ", keyseed " + str3);
        this.mApiString = str;
        this.mAuth = str2;
        this.mRetryIndex = 0;
        this.mPlayVersion = i;
        this.mKeyseed = str3;
        try {
            this.mHost = new URL(str).getHost();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        _fetchInfoInternal();
    }

    public void setHeader(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        HashMap map2 = new HashMap();
        this.fetchHeaders = map2;
        map2.putAll(map);
    }

    public void setListener(FetcherListener fetcherListener) {
        this.mListener = fetcherListener;
    }

    public void setPlayType(int i) {
        this.mType = i;
    }

    public void setResolutionMap(HashMap<String, Resolution> map) {
        this.mResolutionMap = map;
    }

    public void setUseFallbakApi(Boolean bool) {
        this.mUseFallbakApi = bool.booleanValue();
    }

    public void setUseVideoModelCache(boolean z) {
        this.mUseVideoModelCache = z;
        if (z) {
            VideoModelDBManager.getInstance(this.mContext);
        }
    }

    public void setUseVideoModelCacheForce(boolean z) {
        this.mUseVideoModelCacheForce = z;
    }

    public void setVideoID(String str) {
        this.mVID = str;
    }

    public void fetchInfo(String str, String str2, int i) {
        fetchInfo(str, str2, i, null);
    }

    public void fetchInfo(String str, String str2) throws SecurityException {
        this.mApiString = str;
        this.mAuth = str2;
        this.mRetryIndex = 0;
        _fetchInfoInternal();
    }

    public VideoInfoFetcher(Context context, TTVNetClient tTVNetClient) {
        this(context, tTVNetClient, "");
    }
}
