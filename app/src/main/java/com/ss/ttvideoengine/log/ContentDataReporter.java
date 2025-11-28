package com.ss.ttvideoengine.log;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.ss.ttvideoengine.BaseAppInfo;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ContentDataReporter {
    private static final int MAX_RETRY_COUNT = 3;
    private static final String TAG = "ContentDataReporter";
    private static volatile boolean mInit = false;
    private static String mRequestUrl;
    private boolean mCanceled;
    private Context mContext;
    private String mInitialUrl = null;
    private TTVNetClient mNetClient;

    public ContentDataReporter(Context context) {
        this.mNetClient = null;
        this.mNetClient = new TTHTTPNetwork();
        this.mContext = context;
        readRequestUrlFromAsserts();
    }

    public void cancel() {
        if (this.mCanceled) {
            return;
        }
        this.mCanceled = true;
        this.mInitialUrl = null;
        this.mNetClient.cancel();
    }

    public void readRequestUrlFromAsserts() {
        if (mInit) {
            return;
        }
        mRequestUrl = "https://stream.feedcoopapi.com/user/event/log/video/v1/";
        mInit = true;
    }

    public void setInitialUrl(String str) {
        this.mInitialUrl = str;
    }

    public void startTask(VideoEventOnePlay videoEventOnePlay, VideoEventBase videoEventBase) {
        if (this.mCanceled) {
            TTVideoEngineLog.i(TAG, "canceled, return");
            return;
        }
        if (TextUtils.isEmpty(mRequestUrl)) {
            TTVideoEngineLog.i(TAG, "mRequestUrl is empty, return");
            return;
        }
        if (TextUtils.isEmpty(this.mInitialUrl) || videoEventOnePlay == null || videoEventBase == null) {
            TTVideoEngineLog.i(TAG, "null parameter, return");
            return;
        }
        int iIndexOf = this.mInitialUrl.indexOf("?");
        if (iIndexOf == -1) {
            TTVideoEngineLog.i(TAG, "cant find ?, return");
            return;
        }
        final String str = mRequestUrl + this.mInitialUrl.substring(iIndexOf);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("start_event_time", videoEventOnePlay.pt);
            long j = videoEventOnePlay.et;
            if (j <= 0) {
                j = videoEventOnePlay.lt;
            }
            jSONObject.put("end_event_time", j);
            jSONObject.put("video_duration", videoEventBase.vd);
            jSONObject.put("end_position", videoEventOnePlay.curPlayBackTime);
            jSONObject.put("duration", videoEventOnePlay.watchduration);
            jSONObject.put("custom_id", BaseAppInfo.mAppID);
            this.mNetClient.startTask(str, (Map<String, String>) null, jSONObject, 1, new TTVNetClient.CompletionListener() { // from class: com.ss.ttvideoengine.log.ContentDataReporter.1
                @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
                @SuppressLint({"DefaultLocale"})
                public void onCompletion(JSONObject jSONObject2, Error error) {
                    if (ContentDataReporter.this.mCanceled) {
                        TTVideoEngineLog.i(ContentDataReporter.TAG, "canceled, return");
                        return;
                    }
                    if (jSONObject2 == null) {
                        if (error != null) {
                            TTVideoEngineLog.i(ContentDataReporter.TAG, String.format("network error:%s, requestUrl:%s", error.toString(), str));
                        }
                    } else {
                        int iOptInt = jSONObject2.optInt("ret");
                        if (iOptInt != 0) {
                            TTVideoEngineLog.i(ContentDataReporter.TAG, String.format("network error, code:%d, requestUrl:%s", Integer.valueOf(iOptInt), str));
                        } else {
                            TTVideoEngineLog.d(ContentDataReporter.TAG, String.format("translate vdata to content success, req_id:%s", jSONObject2.optString("req_id")));
                        }
                    }
                }
            });
        } catch (JSONException e) {
            TTVideoEngineLog.e(TAG, "JSONObject put error:%s" + e.toString());
        }
    }
}
