package com.thinkup.network.vungle;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBidRequestInfo;
import com.vungle.ads.VungleAds;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class VungleBidRequestInfo extends TUBidRequestInfo {
    JSONObject m = new JSONObject();
    String o;

    public VungleBidRequestInfo(Context context, Map<String, Object> map) {
        try {
            String string = map.get(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ACCOUNT_ID).toString();
            String string2 = map.get("app_id").toString();
            String string3 = map.get("placement_id").toString();
            this.o = VungleAds.getBiddingToken(context);
            this.m.put("app_id", string2);
            this.m.put("unit_id", string3);
            this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ACCOUNT_ID, string);
            this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.BID_TOKEN, this.o);
        } catch (Throwable unused) {
        }
    }

    public boolean isValid() {
        return !TextUtils.isEmpty(this.o);
    }

    @Override // com.thinkup.core.api.TUBidRequestInfo
    public JSONObject toRequestJSONObject() {
        return this.m;
    }
}
