package p220o0o0o0o0;

import android.text.TextUtils;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustAdRevenue;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.google.gson.Gson;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.common.mn;
import com.thinkup.core.common.o0.o;
import com.unity3d.services.core.di.ServiceProvider;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p228o0oOo0oO.AbstractC6434oOooooOooo;

/* renamed from: o0o0̻o0o0ޭ̻.Oo0oOƆOo0oOࡂƆ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC6413Oo0oOOo0oO {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m17210O000oO000o(TUAdInfo tUAdInfo) throws JSONException {
        if (tUAdInfo == null) {
            return;
        }
        float f = AbstractC6434oOooooOooo.m17322O0OooO0Ooo().adratio;
        if (f == 0.0f) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_ad_mediation_platform", "topon_sdk");
            jSONObject.put("value", (tUAdInfo.getEcpm() / 1000.0d) * f);
            jSONObject.put("currency", tUAdInfo.getCurrency());
            jSONObject.put("location_country", tUAdInfo.getCountry());
            jSONObject.put("ad_revenue_network", tUAdInfo.getNetworkName());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("adunit_format", tUAdInfo.getFormat());
            jSONObject2.put(mn.mnm, tUAdInfo.getEcpmPrecision());
            jSONObject.put("ad_revenue_payload", jSONObject2);
        } catch (JSONException unused) {
        }
        PAGSdk.setAdRevenue(jSONObject);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m17211oOOoooOOoo(TUAdInfo tUAdInfo) {
        if (TextUtils.isEmpty("zux0xblazri8") || AbstractC6434oOooooOooo.m17322O0OooO0Ooo().adjustAd == 2) {
            return;
        }
        AdjustAdRevenue adjustAdRevenue = new AdjustAdRevenue("topon_sdk");
        adjustAdRevenue.setRevenue(tUAdInfo.getPublisherRevenue(), tUAdInfo.getCurrency());
        adjustAdRevenue.setAdRevenueNetwork(String.valueOf(tUAdInfo.getNetworkFirmId()));
        adjustAdRevenue.setAdRevenueUnit(tUAdInfo.getAdsourceId());
        adjustAdRevenue.setAdRevenuePlacement(tUAdInfo.getPlacementId());
        Adjust.trackAdRevenue(adjustAdRevenue);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String m17212oOoOoOoO(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("adunit_id", str4);
        map.put("adunit_format", str3);
        map.put("errorCode", str);
        map.put("errorMsg", str2);
        return new Gson().toJson(map);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m17213oOooOoOooO(TUAdInfo tUAdInfo, String str, String str2) {
        HashMap map = new HashMap();
        if (tUAdInfo != null) {
            map.put("id", tUAdInfo.getRequestId());
            map.put(o.C0542o.m0, tUAdInfo.getNetworkPlacementId());
            map.put("network_firm_id", Integer.valueOf(tUAdInfo.getNetworkFirmId()));
            try {
                map.put("adsource_price", Double.valueOf(tUAdInfo.getEcpm()));
            } catch (NumberFormatException unused) {
            }
            map.put(mn.mno, tUAdInfo.getEcpmLevel() + "");
            map.put("cpm", Double.valueOf(tUAdInfo.getEcpm()));
            map.put("currency", tUAdInfo.getCurrency());
            map.put("ecpmPrecision", tUAdInfo.getEcpmPrecision());
            map.put(TUAdConst.NETWORK_CUSTOM_KEY.NETWORK_BIDDING_TYPE, tUAdInfo.isHeaderBiddingAdsource() + "");
            map.put(ServiceProvider.NAMED_SDK, tUAdInfo.getNetworkName());
            map.put("AdsourceId", tUAdInfo.getAdsourceId());
            map.put("AdsourceIndex", Integer.valueOf(tUAdInfo.getAdsourceIndex()));
            map.put("ShowId", tUAdInfo.getShowId());
            map.put("PublisherRevenue", tUAdInfo.getPublisherRevenue());
            map.put("Country", tUAdInfo.getCountry());
            map.put("PlacementId", tUAdInfo.getPlacementId());
            map.put("segment_id", Integer.valueOf(tUAdInfo.getSegmentId()));
            map.put("scenario_id", tUAdInfo.getScenarioId());
            map.put("Channel", tUAdInfo.getChannel());
            map.put("PlacementType", Integer.valueOf(tUAdInfo.getPlacementType()));
        }
        map.put("adunit_id", str2);
        map.put("adunit_format", str);
        return new Gson().toJson(map);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m17214oOooooOooo(String str, String str2, boolean z, boolean z2) {
        HashMap map = new HashMap();
        map.put("adunit_id", str2);
        map.put("adunit_format", str);
        map.put("isTimeout", z + "");
        map.put("isReady", z2 + "");
        return new Gson().toJson(map);
    }
}
