package com.ss.ttvideoengine.subtitle;

import android.text.TextUtils;
import com.ss.ttvideoengine.AppInfo;
import com.ss.ttvideoengine.BaseAppInfo;
import com.ss.ttvideoengine.net.ChannelSelect;
import com.ss.ttvideoengine.utils.TTHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class SubtitleApiHelper {
    public static String generateSubtitleAPIUrl(String str, String str2, String str3) {
        String strBase64Decode = TTHelper.base64Decode(str);
        String strOptString = null;
        if (!TextUtils.isEmpty(strBase64Decode)) {
            try {
                strOptString = new JSONObject(strBase64Decode).optString("GetSubtitleAuthToken");
                if (!TextUtils.isEmpty(strOptString)) {
                    strBase64Decode = strOptString;
                }
                strOptString = strBase64Decode;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return generateSubtitleAPIUrl(4, strOptString, str2, str3);
    }

    public static String generateSubtitleAPIUrl(int i, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(BaseAppInfo.mOpenApiHostName)) {
            if (!BaseAppInfo.mOpenApiHostName.startsWith("http://") && !BaseAppInfo.mOpenApiHostName.startsWith("https://")) {
                sb.append(String.format("https://%s?%s&FileIds=%s", BaseAppInfo.mOpenApiHostName, str, str2));
            } else {
                sb.append(String.format("%s?%s&FileIds=%s", BaseAppInfo.mOpenApiHostName, str, str2));
            }
        } else {
            String strSelectNext = ChannelSelect.getInstance().selectNext(i, null);
            if (strSelectNext == null) {
                strSelectNext = AppInfo.getDefaultVodTopHostV2();
            }
            sb.append(String.format("https://%s?%s&FileIds=%s", strSelectNext, str, str2));
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(String.format("&SubtitleIds=%s", str3));
        }
        return sb.toString();
    }
}
