package com.thinkup.network.bigo;

import android.text.TextUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBidRequestInfo;
import com.thinkup.core.api.TUInitMediation;
import java.util.Map;
import org.json.JSONObject;
import sg.bigo.ads.BigoAdSdk;

/* loaded from: classes7.dex */
public class BigoBidRequestInfo extends TUBidRequestInfo {
    JSONObject m = new JSONObject();
    String o;

    public BigoBidRequestInfo(Map<String, Object> map) {
        try {
            String stringFromMap = TUInitMediation.getStringFromMap(map, "app_id");
            String stringFromMap2 = TUInitMediation.getStringFromMap(map, "slot_id");
            this.o = BigoAdSdk.getBidderToken();
            this.m.put("app_id", stringFromMap);
            this.m.put("unit_id", stringFromMap2);
            this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.BID_TOKEN, this.o);
        } catch (Throwable unused) {
        }
    }

    public void fillBannerData(Map<String, Object> map) {
        int i;
        try {
            String stringFromMap = TUInitMediation.getStringFromMap(map, "size");
            if (TextUtils.isEmpty(stringFromMap)) {
                return;
            }
            String[] strArrSplit = stringFromMap.split(TextureRenderKeys.KEY_IS_X);
            if (strArrSplit.length == 2) {
                int i2 = 0;
                try {
                    i = Integer.parseInt(strArrSplit[0]);
                } catch (Throwable th) {
                    th.printStackTrace();
                    i = 0;
                }
                try {
                    i2 = Integer.parseInt(strArrSplit[1]);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, i);
                this.m.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, i2);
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
