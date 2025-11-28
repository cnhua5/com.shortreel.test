package com.tiktok.appevents;

import androidx.camera.video.AudioStats;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.math.BigDecimal;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
class TTInAppPurchaseManager {
    static final String TAG = "com.tiktok.appevents.TTInAppPurchaseManager";

    private static JSONObject getPurchaseProperties(String str, JSONObject jSONObject) throws JSONException {
        double dDoubleValue;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObjectPut = new JSONObject().put("content_id", str);
        if (jSONObject != null) {
            jSONObjectPut.put(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENT_TYPE, safeJsonGetString(jSONObject, "type"));
            jSONObject2.put("currency", safeJsonGetString(jSONObject, "price_currency_code"));
            jSONObjectPut.put("quantity", 1);
            try {
                dDoubleValue = new BigDecimal(jSONObject.optLong("price_amount_micros", 0L) / 1000000.0d).doubleValue();
            } catch (Exception unused) {
                dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
            }
            jSONObjectPut.put("price", dDoubleValue);
            jSONObject2.put("value", dDoubleValue);
        }
        jSONObject2.put(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENTS, new JSONArray().put(jSONObjectPut));
        return jSONObject2;
    }

    public static JSONObject getPurchaseProps(TTPurchaseInfo tTPurchaseInfo) throws JSONException {
        try {
            JSONObject purchaseProperties = getPurchaseProperties(tTPurchaseInfo.getPurchase().getString(InAppPurchaseMetaData.KEY_PRODUCT_ID), tTPurchaseInfo.getSkuDetails());
            if (tTPurchaseInfo.isAutoTrack() && purchaseProperties != null) {
                purchaseProperties.putOpt("type", "auto");
                purchaseProperties.putOpt(TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID, tTPurchaseInfo.getPurchase().optString("orderId"));
            }
            return purchaseProperties;
        } catch (JSONException e) {
            TTCrashHandler.handleCrash(TAG, e, 2);
            return null;
        }
    }

    private static String safeJsonGetString(JSONObject jSONObject, String str) {
        try {
            return jSONObject.get(str).toString();
        } catch (JSONException unused) {
            return "";
        }
    }
}
