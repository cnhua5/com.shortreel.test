package com.thinkup.network.gtm;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.mbbid.out.BidManager;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBidRequestInfo;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class GTMBidRequestInfo extends TUBidRequestInfo {
    JSONObject m = new JSONObject();
    String o;

    public GTMBidRequestInfo(Context context, Map<String, Object> map, String str) {
        try {
            String string = map.get("appid").toString();
            String string2 = map.get("unitid").toString();
            this.o = BidManager.getBuyerUid(context);
            this.m.put("app_id", string);
            this.m.put("unit_id", string2);
            this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.BUYERUID, this.o);
            this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.NETWORK_SDK_VERSION, str);
        } catch (Throwable unused) {
        }
    }

    public void fillBannerData(Map<String, Object> map) {
        try {
            String string = map.get("size").toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            String[] strArrSplit = string.split(TextureRenderKeys.KEY_IS_X);
            if (strArrSplit.length == 2) {
                this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, Integer.parseInt(strArrSplit[0]));
                this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, Integer.parseInt(strArrSplit[1]));
            }
        } catch (Throwable unused) {
        }
    }

    public void fillNativeExpressData(Map<String, Object> map, Map<String, Object> map2) {
        int i;
        try {
            if (TextUtils.equals(map.containsKey("unit_type") ? map.get("unit_type").toString() : "", "1")) {
                int i2 = 0;
                try {
                    i = Integer.parseInt(map2.get(TUAdConst.KEY.AD_WIDTH).toString());
                } catch (Throwable th) {
                    th = th;
                    i = 0;
                }
                try {
                    i2 = Integer.parseInt(map2.get(TUAdConst.KEY.AD_HEIGHT).toString());
                } catch (Throwable th2) {
                    th = th2;
                    th.printStackTrace();
                    if (i > 0) {
                        return;
                    } else {
                        return;
                    }
                }
                if (i > 0 || i2 <= 0) {
                    return;
                }
                this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, i);
                this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, i2);
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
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
