package com.ss.ttvideoengine.fetcher;

import android.os.Build;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.ss.ttvideoengine.AppInfo;
import com.ss.ttvideoengine.BaseAppInfo;
import com.ss.ttvideoengine.InfoWrapper;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.net.ChannelSelect;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class FetcherApiHelper {
    private static final String TAG = "FetcherApiHelper";
    private int mApiVersion;
    private String mAuthorization;
    private final String mCodecType;
    private final boolean mDashEnable;
    private final boolean mEncryptEnable;
    private final boolean mHlsEnable;
    private HashMap<String, String> mParams;

    public FetcherApiHelper(String str, boolean z, boolean z2, boolean z3, String str2) {
        this(str, null, 1, z, z2, z3, str2);
    }

    private String addHostToUrl() {
        String host = getHost();
        TTVideoEngineLog.d(TAG, "getHost " + host);
        if (TextUtils.isEmpty(host)) {
            return this.mAuthorization;
        }
        if (this.mAuthorization.startsWith(ProxyConfig.MATCH_HTTP)) {
            String strReplaceHostInURL = TTHelper.replaceHostInURL(this.mAuthorization, host);
            return !TextUtils.isEmpty(strReplaceHostInURL) ? strReplaceHostInURL : this.mAuthorization;
        }
        StringBuilder sb = new StringBuilder();
        if (host.startsWith(ProxyConfig.MATCH_HTTP)) {
            sb.append(host);
            sb.append("?");
            sb.append(this.mAuthorization);
            return sb.toString();
        }
        sb.append("https://");
        sb.append(host);
        sb.append("?");
        sb.append(this.mAuthorization);
        return sb.toString();
    }

    private String addParam(String str, String str2) {
        HashMap<String, String> map = this.mParams;
        HashMap<String, String> map2 = (map == null || map.isEmpty()) ? new HashMap<>() : this.mParams;
        int i = this.mApiVersion;
        if (i == 2) {
            if (this.mHlsEnable) {
                map2.put("format_type", TTVideoEngineInterface.FORMAT_TYPE_HLS);
            }
            if (this.mDashEnable) {
                map2.put("format_type", "dash");
            }
            if (TextUtils.equals(this.mCodecType, "h265") && !str2.contains(TTVideoEngineInterface.PLAY_API_KEY_CODEC)) {
                map2.put(TTVideoEngineInterface.PLAY_API_KEY_CODEC, "1");
            }
            if (this.mEncryptEnable) {
                map2.put("stream_type", "evideo");
            }
        } else if (i == 4 && !str2.contains("Codec")) {
            if (TextUtils.equals(this.mCodecType, "h265")) {
                map2.put("Codec", "h265");
            } else if (TextUtils.equals(this.mCodecType, "h266")) {
                map2.put("Codec", "h266");
            }
        }
        map2.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, Build.MODEL);
        map2.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, "android");
        map2.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, InfoWrapper.getAppID());
        String deviceID = InfoWrapper.getDeviceID();
        if (!TextUtils.isEmpty(deviceID)) {
            map2.put("device_id", deviceID);
        }
        if (!TextUtils.isEmpty(BaseAppInfo.mAppVersion)) {
            map2.put(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, BaseAppInfo.mAppVersion);
        }
        StringBuilder sb = new StringBuilder(str);
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            sb.append(String.format("&%s=%s", entry.getKey(), entry.getValue()));
        }
        return sb.toString();
    }

    private String getHost() {
        if (!TextUtils.isEmpty(BaseAppInfo.mOpenApiHostName)) {
            return BaseAppInfo.mOpenApiHostName;
        }
        if (InfoWrapper.getUseHostSelect()) {
            if (this.mApiVersion == 2) {
                ChannelSelect.getInstance().setHostList(2, InfoWrapper.getTopHostArray());
            } else {
                ChannelSelect.getInstance().setHostList(4, InfoWrapper.getTopHostArrayV2());
            }
            String strSelectNext = ChannelSelect.getInstance().selectNext(this.mApiVersion, null);
            if (!TextUtils.isEmpty(strSelectNext)) {
                return strSelectNext;
            }
        }
        if (this.mApiVersion == 2) {
            JSONArray topHostArray = InfoWrapper.getTopHostArray();
            if (!TTHelper.isEmpty(topHostArray)) {
                Object objOpt = topHostArray.opt(0);
                if (objOpt instanceof String) {
                    return (String) objOpt;
                }
            }
            return AppInfo.getDefaultVodTopHost();
        }
        JSONArray topHostArrayV2 = InfoWrapper.getTopHostArrayV2();
        if (!TTHelper.isEmpty(topHostArrayV2)) {
            Object objOpt2 = topHostArrayV2.opt(0);
            if (objOpt2 instanceof String) {
                return (String) objOpt2;
            }
        }
        return AppInfo.getDefaultVodTopHostV2();
    }

    public String getAPIString() {
        if (TextUtils.isEmpty(this.mAuthorization)) {
            TTVideoEngineLog.d(TAG, "getAPIString null");
            return null;
        }
        String strAddParam = addParam(addHostToUrl(), this.mAuthorization);
        TTVideoEngineLog.d(TAG, "getAPIString " + strAddParam);
        return strAddParam;
    }

    public int getApiVersion() {
        return this.mApiVersion;
    }

    public String getAuthorization() {
        return this.mAuthorization;
    }

    public void setParams(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        HashMap<String, String> map2 = new HashMap<>();
        this.mParams = map2;
        map2.putAll(map);
    }

    public FetcherApiHelper(String str, int i, boolean z, boolean z2, boolean z3, String str2) {
        this(null, str, i, z, z2, z3, str2);
    }

    private String getAuthorization(String str) {
        TTVideoEngineLog.d(TAG, "getAuthorization " + str);
        String strBase64Decode = TTHelper.base64Decode(str);
        if (TextUtils.isEmpty(strBase64Decode)) {
            TTVideoEngineLog.d(TAG, "getAuthorization result null");
            return null;
        }
        String strOptString = "";
        try {
            JSONObject jSONObject = new JSONObject(strBase64Decode);
            String strOptString2 = jSONObject.optString("GetPlayInfoToken");
            if (!TextUtils.isEmpty(strOptString2)) {
                strBase64Decode = strOptString2;
            }
            strOptString = jSONObject.optString("TokenVersion");
            if (TextUtils.isEmpty(strOptString) || !strOptString.equals("V2")) {
                this.mApiVersion = 2;
            } else {
                this.mApiVersion = 4;
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        TTVideoEngineLog.d(TAG, "getAuthorization result:" + strBase64Decode + ", version:" + strOptString);
        return strBase64Decode;
    }

    public FetcherApiHelper(String str, String str2) {
        this(str, null, 1, false, false, false, str2);
    }

    public FetcherApiHelper(String str, String str2, int i, boolean z, boolean z2, boolean z3, String str3) {
        this.mDashEnable = z;
        this.mHlsEnable = z2;
        this.mEncryptEnable = z3;
        this.mCodecType = str3;
        this.mAuthorization = str2;
        this.mApiVersion = i;
        if (TextUtils.isEmpty(str2)) {
            this.mAuthorization = getAuthorization(str);
        }
        TTVideoEngineLog.d(TAG, "new FetcherApiHelper authorization " + this.mAuthorization + "， apiVersion " + this.mApiVersion + "， mCodecType " + str3);
    }
}
