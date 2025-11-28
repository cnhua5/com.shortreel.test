package com.thinkup.network.pangle;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBidRequestInfo;
import com.thinkup.core.api.TUSDKUtils;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class PangleBidRequestInfo extends TUBidRequestInfo {
    JSONObject m = new JSONObject();
    String o;

    public PangleBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, String str, boolean z) {
        try {
            String string = map.get("app_id").toString();
            String string2 = map.get("slot_id").toString();
            this.o = str;
            this.m.put("app_id", string);
            this.m.put("unit_id", string2);
            this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.BUYERUID, str);
            if (z) {
                PAGBannerSize bannerSize = PangleTUInitManager.getInstance().getBannerSize(context, map, map2);
                int width = bannerSize.getWidth();
                int height = bannerSize.getHeight();
                int iDip2px = TUSDKUtils.dip2px(context, width);
                int iDip2px2 = TUSDKUtils.dip2px(context, height);
                this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, iDip2px);
                this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, iDip2px2);
            }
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
