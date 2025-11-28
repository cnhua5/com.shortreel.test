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
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public class FetcherDrmLicenseApiHelper {
    private static final String TAG = "FetcherDrmLicenseApiHelper";
    private final int mApiVersion = 4;
    private String mAuthorization;
    private String mKid;
    private HashMap<String, String> mParams;

    public FetcherDrmLicenseApiHelper(String str) {
        this.mAuthorization = str;
        TTVideoEngineLog.d(TAG, "new FetcherDrmLicenseApiHelper authorization " + this.mAuthorization);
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
        map2.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, Build.MODEL);
        map2.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, "android");
        map2.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, InfoWrapper.getAppID());
        map2.put(TTVideoEngineInterface.PLAY_API_KEY_KID, str2);
        map2.put(TTVideoEngineInterface.PLAY_API_KEY_THIRD_PARTY_DRM_TYPE, "widevine");
        String deviceID = InfoWrapper.getDeviceID();
        if (!TextUtils.isEmpty(deviceID)) {
            map2.put("device_id", deviceID);
        }
        if (!TextUtils.isEmpty(BaseAppInfo.mAppVersion)) {
            map2.put(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, BaseAppInfo.mAppVersion);
        }
        StringBuilder sb = new StringBuilder(str);
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            sb.append(String.format("&%s=%s", entry.getKey(), URLEncoder.encode(entry.getValue())));
        }
        return sb.toString();
    }

    private String getHost() {
        if (!TextUtils.isEmpty(BaseAppInfo.mOpenApiHostName)) {
            return BaseAppInfo.mOpenApiHostName;
        }
        if (InfoWrapper.getUseHostSelect()) {
            ChannelSelect.getInstance().setHostList(4, InfoWrapper.getTopHostArrayV2());
            String strSelectNext = ChannelSelect.getInstance().selectNext(4, null);
            if (!TextUtils.isEmpty(strSelectNext)) {
                return strSelectNext;
            }
        }
        JSONArray topHostArrayV2 = InfoWrapper.getTopHostArrayV2();
        if (!TTHelper.isEmpty(topHostArrayV2)) {
            Object objOpt = topHostArrayV2.opt(0);
            if (objOpt instanceof String) {
                return (String) objOpt;
            }
        }
        return AppInfo.getDefaultVodTopHostV2();
    }

    public String getAPIString() {
        if (TextUtils.isEmpty(this.mAuthorization)) {
            TTVideoEngineLog.d(TAG, "getAPIString null");
            return null;
        }
        String strAddParam = addParam(addHostToUrl(), this.mKid);
        TTVideoEngineLog.d(TAG, "getAPIString " + strAddParam);
        return strAddParam;
    }

    public int getApiVersion() {
        return 4;
    }

    public String getAuthorization() {
        return this.mAuthorization;
    }

    public void setKid(String str) {
        this.mKid = str;
    }

    public void setParams(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        HashMap<String, String> map2 = new HashMap<>();
        this.mParams = map2;
        map2.putAll(map);
    }
}
