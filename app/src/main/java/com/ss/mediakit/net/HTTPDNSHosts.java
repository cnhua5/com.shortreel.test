package com.ss.mediakit.net;

import android.os.Handler;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLNetClient;
import com.ss.texturerender.TextureRenderKeys;
import java.lang.reflect.Method;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class HTTPDNSHosts {
    private static final String TAG = "BatchParseHTTPDNSHosts";
    private static String mTTDNSServer = "/q?host=";
    protected boolean mCancelled = false;
    protected Handler mHandler;
    public String[] mHostnames;
    private int mHttpDNSType;
    public String mId;
    protected AVMDLNetClient mNetClient;

    public HTTPDNSHosts(String[] strArr, AVMDLNetClient aVMDLNetClient, int i, Handler handler) throws Exception {
        this.mHttpDNSType = 2;
        this.mNetClient = null;
        if (i != 2) {
            AVMDLLog.d(TAG, "create fail type is not own");
            throw new Exception("type is not own");
        }
        if (strArr == null || strArr.length == 0) {
            AVMDLLog.d(TAG, "host array is valid");
            throw new Exception("host array is valid");
        }
        this.mHttpDNSType = i;
        this.mHostnames = strArr;
        this.mNetClient = aVMDLNetClient;
        if (aVMDLNetClient == null) {
            this.mNetClient = new AVMDLHTTPNetwork();
        }
        this.mHttpDNSType = i;
        this.mHandler = handler;
    }

    private String _getURL() {
        StringBuilder sb = new StringBuilder();
        sb.append("https://" + AVMDLDNSParser.mGlobalOwnDNSParseHost + mTTDNSServer);
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.mHostnames;
            if (i >= strArr.length) {
                return sb.toString();
            }
            if (!TextUtils.isEmpty(strArr[i])) {
                if (i2 == 0) {
                    sb.append(this.mHostnames[i]);
                } else {
                    sb.append("," + this.mHostnames[i]);
                }
                i2++;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _handleResponse(JSONObject jSONObject, final Error error) {
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oo0Ooǵoo0Ooũǵ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return HTTPDNSHosts.m13157oOooooOooo(this.f14905oOooOoOooO);
            }
        });
        if (error != null) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oo0o0Ƕoo0o0ƙǶ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "handle response receive err:%s", error.errStr);
                }
            });
            return;
        }
        if (jSONObject == null || jSONObject.length() == 0) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oo0oǷoo0oӑǷ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "json null err", new Object[0]);
                }
            });
            return;
        }
        try {
            parseResult(jSONObject);
        } catch (Throwable th) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oo0ooǸoo0ooໆǸ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "handle response exception:%s", th.toString());
                }
            });
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.ooO0OǻooO0O९ǻ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "****parse end", new Object[0]);
            }
        });
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ String m13157oOooooOooo(HTTPDNSHosts hTTPDNSHosts) {
        hTTPDNSHosts.getClass();
        return String.format(Locale.US, "****http dns id:%s type:%d", hTTPDNSHosts.mId, Integer.valueOf(hTTPDNSHosts.mHttpDNSType));
    }

    private void parseResult(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("dns");
            for (int i = 0; i < jSONArray.length(); i++) {
                AVMDLDNSInfo aVMDLDNSInfo = parserResultForSingleHost(jSONArray.getJSONObject(i));
                if (aVMDLDNSInfo != null) {
                    IPCache.getInstance().put(aVMDLDNSInfo.mHost, aVMDLDNSInfo);
                }
            }
        } catch (Exception e) {
            AVMDLLog.d(TAG, "parse json exception" + e);
        }
    }

    private AVMDLDNSInfo parserResultForSingleHost(JSONObject jSONObject) throws JSONException {
        final String str;
        final long j;
        final String str2;
        String string;
        int i = this.mHttpDNSType;
        if (i == 2 || i == 1) {
            if (jSONObject != null && jSONObject.length() != 0) {
                int iOptInt = jSONObject.has("ttl") ? jSONObject.optInt("ttl") : 60;
                String strOptString = jSONObject.has(TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST) ? jSONObject.optString(TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST) : null;
                long jCurrentTimeMillis = System.currentTimeMillis() + (iOptInt * 1000);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                    String str3 = "";
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        try {
                            string = jSONArrayOptJSONArray.getString(i2);
                        } catch (Exception e) {
                            e.printStackTrace();
                            string = null;
                        }
                        if (!TextUtils.isEmpty(string)) {
                            str3 = TextUtils.isEmpty(str3) ? str3 + string : str3 + "," + string;
                        }
                    }
                    str = strOptString;
                    j = jCurrentTimeMillis;
                    str2 = str3;
                }
            }
            return null;
        }
        j = 0;
        str2 = "";
        str = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            AVMDLLog.d(TAG, "parse result is null");
            return null;
        }
        if (AVMDLLog.isLogLevelEnabled(1)) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.ooO0oǼooO0oοǼ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "parse result host:%s ips:%s expiredT:%d", str, str2, Long.valueOf(j));
                }
            });
        }
        return new AVMDLDNSInfo(this.mHttpDNSType, str, str2, j, this.mId, -1);
    }

    public void cancel() {
        if (this.mCancelled) {
            return;
        }
        this.mCancelled = true;
        this.mNetClient.cancel();
    }

    public void start() {
        String str_getURL = _getURL();
        AVMDLLog.d(TAG, "batch http dns  url:" + str_getURL);
        for (Method method : this.mNetClient.getClass().getDeclaredMethods()) {
            if (method.getName().equals("startTask") && method.getParameterTypes().length == 5) {
                this.mNetClient.startTask(str_getURL, null, null, 0, new AVMDLNetClient.CompletionListener() { // from class: com.ss.mediakit.net.HTTPDNSHosts.1
                    @Override // com.ss.mediakit.net.AVMDLNetClient.CompletionListener
                    public void onCompletion(JSONObject jSONObject, Error error) {
                        HTTPDNSHosts.this._handleResponse(jSONObject, error);
                    }
                });
                return;
            }
        }
        this.mNetClient.startTask(str_getURL, null, new AVMDLNetClient.CompletionListener() { // from class: com.ss.mediakit.net.HTTPDNSHosts.2
            @Override // com.ss.mediakit.net.AVMDLNetClient.CompletionListener
            public void onCompletion(JSONObject jSONObject, Error error) {
                HTTPDNSHosts.this._handleResponse(jSONObject, error);
            }
        });
    }
}
