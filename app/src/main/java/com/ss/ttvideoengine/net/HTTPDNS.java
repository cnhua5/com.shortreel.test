package com.ss.ttvideoengine.net;

import android.text.TextUtils;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.reflect.Method;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class HTTPDNS extends BaseDNS {
    private static final String TAG = "HTTPDNS";
    private static String mTTDNSServerHost = "";
    private int mHttpDNSType;

    public HTTPDNS(String str, TTVNetClient tTVNetClient, int i) {
        super(str, tTVNetClient);
        this.mHttpDNSType = i;
        StringBuilder sb = new StringBuilder();
        sb.append("DNS use HTTPDNS");
        sb.append(i == 2 ? "_TT" : "_ALI");
        TTVideoEngineLog.i(TAG, sb.toString());
    }

    private String _getURL() {
        StringBuilder sb = new StringBuilder();
        getTTDNSServerHost();
        sb.append("https://" + mTTDNSServerHost + "/q?host=");
        sb.append(this.mHostname);
        String string = sb.toString();
        TTVideoEngineLog.d(TAG, "http dns parse url is" + string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _handleResponse(JSONObject jSONObject, Error error) throws JSONException {
        Error error2;
        if (error != null) {
            error.domain = Error.HTTPDNS;
        } else {
            if (jSONObject == null || jSONObject.length() == 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.mHttpDNSType == 2 ? "TT_" : "ALI_");
                sb.append("HTTP dns empty");
                error2 = new Error(Error.HTTPDNS, Error.ResultEmpty, sb.toString());
            } else {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                    try {
                        jSONObject.put("time", System.currentTimeMillis());
                        jSONObject.put("dns_type", IVideoEventLogger.LOGGER_DNS_TYPE_HTTP);
                    } catch (JSONException e) {
                        TTVideoEngineLog.d(e);
                    }
                    notifySuccess(jSONObject);
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.mHttpDNSType == 2 ? "TT_" : "ALI_");
                sb2.append("HTTP dns empty");
                error2 = new Error(Error.HTTPDNS, Error.ResultEmpty, sb2.toString());
            }
            error = error2;
        }
        notifyError(error);
    }

    private static String getTTDNSServerHost() {
        String str;
        synchronized (LocalDNS.class) {
            str = mTTDNSServerHost;
        }
        return str;
    }

    public static void setTTDNSServerHost(String str) {
        synchronized (LocalDNS.class) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    mTTDNSServerHost = str;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ss.ttvideoengine.net.BaseDNS
    public void cancel() {
        if (this.mCancelled) {
            return;
        }
        this.mCancelled = true;
        this.mNetClient.cancel();
    }

    @Override // com.ss.ttvideoengine.net.BaseDNS
    public void start() throws SecurityException {
        String str_getURL = _getURL();
        for (Method method : this.mNetClient.getClass().getDeclaredMethods()) {
            if (method.getName().equals("startTask") && method.getParameterTypes().length == 5) {
                this.mNetClient.startTask(str_getURL, (Map<String, String>) null, (JSONObject) null, 0, new TTVNetClient.CompletionListener() { // from class: com.ss.ttvideoengine.net.HTTPDNS.1
                    @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
                    public void onCompletion(JSONObject jSONObject, Error error) throws JSONException {
                        HTTPDNS.this._handleResponse(jSONObject, error);
                    }
                });
                return;
            }
        }
        this.mNetClient.startTask(str_getURL, null, new TTVNetClient.CompletionListener() { // from class: com.ss.ttvideoengine.net.HTTPDNS.2
            @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
            public void onCompletion(JSONObject jSONObject, Error error) throws JSONException {
                HTTPDNS.this._handleResponse(jSONObject, error);
            }
        });
    }
}
