package com.ss.ttvideoengine.fetcher;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.InfoWrapper;
import com.ss.ttvideoengine.model.SubInfo;
import com.ss.ttvideoengine.net.ChannelSelect;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.subtitle.SubtitleDiskCache;
import com.ss.ttvideoengine.subtitle.SubtitleMemoryCache;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class SubInfoFetcher {
    private static final String KEY_CODE = "code";
    private static final String KEY_LOGID = "trace_id";
    private static final String KEY_MESSAGE = "message";
    private static final int MSG_IS_ERROR = 1;
    private static final int MSG_IS_SUCCESS = 2;
    private static final String TAG = "SubInfoFetcher";
    private Context mContext;
    private String mHost;
    private FetcherListener mListener;
    private int mMaxRetryCount;
    private TTVNetClient mNetworkSession;
    private ArrayList<String> mTriedHost;
    private boolean mUseCacheEnabled;
    private boolean mCancelled = false;
    private String mSubApiString = "";
    private int mErrorCode = -1;
    private int mRetryIndex = 0;
    private Handler mHandler = new MyHandler(this, TTHelper.getLooper());

    /* renamed from: com.ss.ttvideoengine.fetcher.SubInfoFetcher$1 */
    public class AnonymousClass1 implements TTVNetClient.CompletionListener {
        final /* synthetic */ String val$url;

        public AnonymousClass1(String str) {
            str = str;
        }

        @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
        public void onCompletion(JSONObject jSONObject, Error error) {
            if (error != null) {
                SubInfoFetcher.this.mErrorCode = error.internalCode;
            }
            if (jSONObject != null || error == null) {
                SubInfoFetcher.this._getInfoSuccess(str, jSONObject);
            } else {
                SubInfoFetcher.this._retryIfNeeded(error);
            }
        }
    }

    public interface FetcherListener {
        void onCompletion(SubResult subResult, Error error);

        void onLog(String str);
    }

    public static class MyHandler extends Handler {
        private final WeakReference<SubInfoFetcher> mFetcherRef;

        public MyHandler(SubInfoFetcher subInfoFetcher, Looper looper) {
            super(looper);
            this.mFetcherRef = new WeakReference<>(subInfoFetcher);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            FetcherListener fetcherListener;
            SubInfoFetcher subInfoFetcher = this.mFetcherRef.get();
            if (subInfoFetcher == null || (fetcherListener = subInfoFetcher.mListener) == null) {
                return;
            }
            if (subInfoFetcher.mCancelled) {
                fetcherListener.onLog("fetcher is cancelled");
                return;
            }
            int i = message.what;
            if (i == 1) {
                fetcherListener.onCompletion(null, (Error) message.obj);
            } else {
                if (i != 2) {
                    return;
                }
                fetcherListener.onCompletion((SubResult) message.obj, null);
            }
        }
    }

    public static class SubResult {

        @NonNull
        public final JSONObject jsonObject;
        public final String jsonString;

        public SubResult(@NonNull JSONObject jSONObject) {
            this.jsonObject = jSONObject;
            this.jsonString = jSONObject.toString();
        }

        @NonNull
        public String toString() {
            return "SubResult@" + Integer.toHexString(hashCode());
        }
    }

    public SubInfoFetcher(Context context, TTVNetClient tTVNetClient) {
        this.mMaxRetryCount = 1;
        this.mContext = context;
        if (tTVNetClient == null) {
            this.mNetworkSession = new TTHTTPNetwork();
        } else {
            this.mNetworkSession = tTVNetClient;
        }
        this.mMaxRetryCount = InfoWrapper.getApiRetryCount();
        this.mTriedHost = new ArrayList<>();
    }

    private void _beginToFetch(String str) {
        this.mNetworkSession.startTask(str, new TTVNetClient.CompletionListener() { // from class: com.ss.ttvideoengine.fetcher.SubInfoFetcher.1
            final /* synthetic */ String val$url;

            public AnonymousClass1(String str2) {
                str = str2;
            }

            @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
            public void onCompletion(JSONObject jSONObject, Error error) {
                if (error != null) {
                    SubInfoFetcher.this.mErrorCode = error.internalCode;
                }
                if (jSONObject != null || error == null) {
                    SubInfoFetcher.this._getInfoSuccess(str, jSONObject);
                } else {
                    SubInfoFetcher.this._retryIfNeeded(error);
                }
            }
        });
    }

    @Nullable
    public static JSONObject _extractFields(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("FileSubtitleInfoList");
        if (jSONArray.length() <= 0) {
            return null;
        }
        JSONObject jSONObject2 = jSONArray.getJSONObject(0);
        if (jSONObject2 == null) {
            return null;
        }
        JSONArray jSONArray2 = jSONObject2.getJSONArray("SubtitleInfoList");
        if (jSONArray2.length() <= 0) {
            return null;
        }
        JSONArray jSONArray3 = new JSONArray();
        for (int i = 0; i < jSONArray2.length(); i++) {
            JSONObject jSONObject3 = jSONArray2.getJSONObject(i);
            if (jSONObject3 != null) {
                try {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("url", jSONObject3.getString("SubtitleUrl"));
                    jSONObject4.put("language", jSONObject3.optString("Language"));
                    jSONObject4.put("sub_id", jSONObject3.optInt(SubInfo.KEY_SUB_ID));
                    jSONObject4.put("language_id", jSONObject3.optInt(SubInfo.KEY_LANGUAGE_ID));
                    jSONObject4.put("format", jSONObject3.optString(SubInfo.KEY_FORMAT));
                    jSONObject4.put("source", jSONObject3.optString("Source"));
                    jSONObject4.put("id", i);
                    jSONArray3.put(jSONObject4);
                } catch (JSONException e) {
                    TTVideoEngineLog.d(e);
                }
            }
        }
        if (jSONArray3.length() <= 0) {
            return null;
        }
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("list", jSONArray3);
        return jSONObject5;
    }

    private void _fetchInCache(final String str) {
        SubtitleMemoryCache.MemoryCacheItem memoryCacheItem = SubtitleMemoryCache.memoryCache().get(str);
        if (memoryCacheItem != null) {
            _notifySuccess("memory", memoryCacheItem.result);
        } else {
            EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.fetcher.oOooOęoOooOၑę
                @Override // java.lang.Runnable
                public final void run() {
                    SubInfoFetcher.m13202oOooOoOooO(this.f14954oOOoooOOoo, str);
                }
            });
        }
    }

    private void _fetchInfoInternal() {
        TTVideoEngineLog.d(TAG, "_fetchInfoInternal " + this.mSubApiString);
        if (TextUtils.isEmpty(this.mSubApiString)) {
            _notifyError(new Error(Error.SubFetchingInfo, Error.SubParameterNull, "sub ApiString empty"));
            return;
        }
        if (!this.mTriedHost.contains(this.mHost)) {
            this.mTriedHost.add(this.mHost);
        }
        if (this.mUseCacheEnabled) {
            _fetchInCache(this.mSubApiString);
        } else {
            _beginToFetch(this.mSubApiString);
        }
    }

    public void _getInfoSuccess(String str, JSONObject jSONObject) {
        JSONObject jSONObject_extractFields;
        synchronized (this) {
            try {
                if (!this.mCancelled && jSONObject != null) {
                    if (jSONObject.has("ResponseMetadata")) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ResponseMetadata");
                        if (jSONObjectOptJSONObject == null) {
                            TTVideoEngineLog.i(TAG, "_getSubInfoSuccess metadata is null");
                            _notifyError(new Error(Error.SubFetchingInfo, Error.SubResultEmpty, "fetched info ResponseMetadata is empty"));
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("Error");
                        if (jSONObjectOptJSONObject2 != null) {
                            Error error = new Error(Error.SubFetchingInfo, Error.SubAuthFail, jSONObjectOptJSONObject2.has("CodeN") ? jSONObjectOptJSONObject2.optInt("CodeN") : this.mErrorCode, jSONObjectOptJSONObject2.toString() + " RequestId:" + jSONObjectOptJSONObject.optString("RequestId"));
                            error.parameters.put("log_id", jSONObjectOptJSONObject.optString("RequestId"));
                            _notifyError(error);
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("Result");
                        if (jSONObjectOptJSONObject3 == null) {
                            _notifyError(new Error(Error.SubFetchingInfo, Error.SubResultEmpty, "fetched info Result is empty"));
                            return;
                        }
                        try {
                            jSONObject_extractFields = _extractFields(jSONObjectOptJSONObject3);
                        } catch (JSONException e) {
                            TTVideoEngineLog.d(e);
                            jSONObject_extractFields = null;
                        }
                        if (jSONObject_extractFields == null) {
                            _notifyError(new Error(Error.SubFetchingInfo, Error.SubResultEmpty, "parse error!" + jSONObjectOptJSONObject3));
                            return;
                        }
                        SubResult subResult = new SubResult(jSONObject_extractFields);
                        _notifySuccess("network", subResult);
                        if (this.mUseCacheEnabled) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            SubtitleMemoryCache.memoryCache().put(str, new SubtitleMemoryCache.MemoryCacheItem(subResult, jCurrentTimeMillis));
                            SubtitleDiskCache.diskCache(this.mContext).put(str, new SubtitleDiskCache.DiskCacheItem(subResult.jsonString, jCurrentTimeMillis));
                        }
                    } else {
                        _notifyError(new Error(Error.SubFetchingInfo, Error.SubResultEmpty, "fetched info ResponseMetadata and Result is empty"));
                    }
                }
            } finally {
            }
        }
    }

    private boolean _isTriedAllHost() {
        List<ChannelSelect.Channel> listGroupByApiVersionLocked;
        return (this.mTriedHost == null || (listGroupByApiVersionLocked = ChannelSelect.getInstance().groupByApiVersionLocked(4)) == null || listGroupByApiVersionLocked.size() != this.mTriedHost.size()) ? false : true;
    }

    private void _notifyError(Error error) {
        if (TTVideoEngineLog.d()) {
            TTVideoEngineLog.d(TAG, "_notifyError " + error);
        }
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, error));
    }

    private void _notifySuccess(String str, SubResult subResult) {
        if (TTVideoEngineLog.d()) {
            TTVideoEngineLog.d(TAG, "_notifySuccess " + str + " " + subResult.jsonString);
        }
        this.mHandler.sendMessage(this.mHandler.obtainMessage(2, subResult));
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
                if (error.internalCode == 502 && this.mRetryIndex >= this.mMaxRetryCount && (str = this.mSubApiString) != null && (str2 = this.mHost) != null) {
                    int iIndexOf = str.indexOf(str2);
                    String strSubstring = this.mSubApiString.substring(this.mHost.length() + iIndexOf);
                    if (!_isTriedAllHost()) {
                        String strSelectNext = ChannelSelect.getInstance().selectNext(4, this.mHost);
                        this.mSubApiString = this.mSubApiString.substring(0, iIndexOf) + strSelectNext + strSubstring;
                        this.mHost = strSelectNext;
                        this.mRetryIndex = -1;
                    }
                }
                int i = this.mRetryIndex;
                if (i < this.mMaxRetryCount) {
                    this.mRetryIndex = i + 1;
                    _fetchInfoInternal();
                } else {
                    error.description += ("<apiStr:" + this.mSubApiString + ">");
                    _notifyError(error);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ void m13202oOooOoOooO(SubInfoFetcher subInfoFetcher, String str) {
        SubResult subResult;
        SubtitleDiskCache.DiskCacheItem diskCacheItem = SubtitleDiskCache.diskCache(subInfoFetcher.mContext).get(str);
        if (diskCacheItem == null || TextUtils.isEmpty(diskCacheItem.result)) {
            subResult = null;
        } else {
            try {
                subResult = new SubResult(new JSONObject(diskCacheItem.result));
            } catch (JSONException e) {
                TTVideoEngineLog.d(e);
            }
        }
        if (subResult == null) {
            subInfoFetcher._beginToFetch(str);
        } else {
            subInfoFetcher._notifySuccess("disk", subResult);
            SubtitleMemoryCache.memoryCache().put(str, new SubtitleMemoryCache.MemoryCacheItem(subResult, diskCacheItem.time));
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
                this.mNetworkSession.cancel();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void fetchInfo(String str) {
        this.mSubApiString = str;
        try {
            this.mHost = new URL(str).getHost();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        _fetchInfoInternal();
    }

    public void setListener(FetcherListener fetcherListener) {
        this.mListener = fetcherListener;
    }

    public void setUseCacheEnabled(boolean z) {
        this.mUseCacheEnabled = z;
    }
}
