package com.thinkup.network.adx;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.basead.n;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBidRequestInfo;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.core.common.mn;
import com.thinkup.core.common.o.mm;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class AdxBidRequestInfo extends TUBidRequestInfo {
    JSONObject o;

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2 A[Catch: all -> 0x00f4, TryCatch #1 {all -> 0x00f4, blocks: (B:28:0x0078, B:30:0x0088, B:31:0x00a2, B:33:0x00bf, B:36:0x00d0, B:38:0x00e3), top: B:50:0x0069 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AdxBidRequestInfo(android.content.Context r6, java.lang.String r7, java.util.Map<java.lang.String, java.lang.Object> r8, java.util.Map<java.lang.String, java.lang.Object> r9, int r10) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.adx.AdxBidRequestInfo.<init>(android.content.Context, java.lang.String, java.util.Map, java.util.Map, int):void");
    }

    private static JSONObject o(List<mm> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap map = new HashMap();
            for (mm mmVar : list) {
                List arrayList = (List) map.get(mmVar.o());
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(mmVar.o(), arrayList);
                }
                arrayList.add(mmVar.m());
            }
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), new JSONArray((Collection) entry.getValue()));
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public void fillAdAcceptType(int i, String str) {
        try {
            if (this.o != null) {
                JSONArray jSONArray = new JSONArray(TUAdConst.AD_SUPPORT_TYPE_ARRAY);
                if ((i == 1 || i == 3 || i == 4) && n.o().om()) {
                    jSONArray.put(4);
                }
                this.o.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_TYPE, jSONArray);
                this.o.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_VAST_VER, new JSONArray(TUAdConst.AD_SUPPORT_VAST_VERSION_ARRAY));
            }
        } catch (Throwable unused) {
        }
    }

    public void fillBannerData(Map<String, Object> map) {
        fillAdAcceptType(2, null);
    }

    public void fillInterstitial(Map<String, Object> map) {
        String stringFromMap;
        try {
            String stringFromMap2 = TUInitMediation.getStringFromMap(map, "unit_type");
            if (!TextUtils.isEmpty(stringFromMap2)) {
                this.o.put("unit_type", Integer.parseInt(stringFromMap2));
            }
            stringFromMap = TUInitMediation.getStringFromMap(map, mn.ooo0);
            try {
                if (!TextUtils.isEmpty(stringFromMap)) {
                    this.o.put("ir_type", stringFromMap);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            stringFromMap = null;
        }
        fillAdAcceptType(3, stringFromMap);
    }

    public void fillNative(Map<String, Object> map) {
        if (!TextUtils.equals("1", TUInitMediation.getStringFromMap(map, MBridgeConstans.PROPERTIES_LAYOUT_TYPE))) {
            try {
                this.o.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_TYPE, new JSONArray(TUAdConst.AD_SUPPORT_TYPE_ARRAY_ONLY_PMP_SELF_REDNER));
            } catch (Throwable unused) {
            }
        } else {
            fillAdAcceptType(0, null);
            AdxTUInitManager.getInstance();
            fillTemplateIds(AdxTUInitManager.o(map));
        }
    }

    public void fillRewardedVideo(Map<String, Object> map) {
        fillAdAcceptType(1, null);
    }

    public void fillSplashData() {
        try {
            this.o.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.GET_OFFER, 2);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(4);
            jSONArray.put(5);
            this.o.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_MTG_DSP_MIX_TYPE, jSONArray);
        } catch (Throwable unused) {
        }
        fillAdAcceptType(4, null);
    }

    public void fillTemplateIds(JSONArray jSONArray) {
        try {
            if (this.o == null || jSONArray == null) {
                return;
            }
            JSONArray jSONArray2 = new JSONArray();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                jSONArray2.put(jSONArray.getInt(i));
            }
            this.o.put("nv_unit_type", jSONArray2);
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.core.api.TUBidRequestInfo
    public JSONObject toRequestJSONObject() {
        return this.o;
    }

    private static void o(Context context, JSONObject jSONObject, Map<String, Object> map, Map<String, Object> map2, int i) {
        int intFromMap;
        int intFromMap2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (i == 0) {
                if (map2 != null) {
                    intFromMap = TUInitMediation.getIntFromMap(map2, TUAdConst.KEY.AD_WIDTH);
                    intFromMap2 = TUInitMediation.getIntFromMap(map2, TUAdConst.KEY.AD_HEIGHT);
                } else {
                    intFromMap = -1;
                    intFromMap2 = -1;
                }
                if (intFromMap > 0) {
                    jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, Math.min(context.getResources().getDisplayMetrics().widthPixels, intFromMap));
                }
                if (intFromMap2 > 0) {
                    jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, Math.min(context.getResources().getDisplayMetrics().heightPixels, intFromMap2));
                    return;
                }
                return;
            }
            if (i != 1) {
                if (i == 2) {
                    String string = map.get("size").toString();
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    String[] strArrSplit = string.split(TextureRenderKeys.KEY_IS_X);
                    int i2 = Integer.parseInt(strArrSplit[0]);
                    int i3 = Integer.parseInt(strArrSplit[1]);
                    jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, i2);
                    jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, i3);
                    return;
                }
                if (i != 3 && i != 4) {
                    return;
                }
            }
            jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, context.getResources().getDisplayMetrics().widthPixels);
            jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, context.getResources().getDisplayMetrics().heightPixels);
        } catch (Throwable unused) {
        }
    }
}
