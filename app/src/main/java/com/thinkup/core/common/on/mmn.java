package com.thinkup.core.common.on;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUSDKUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class mmn {
    private String m;
    private List<o> n;
    private final String o = mmn.class.getSimpleName();
    private boolean o0;
    private boolean oo;

    public final synchronized void o(String str, List<o> list) {
        boolean z;
        if (TextUtils.equals(this.m, str) && this.oo) {
            return;
        }
        this.m = str;
        if (list == null || list.size() <= 0) {
            z = false;
        } else {
            for (int i = 0; i < list.size(); i++) {
                o0mm unitGroupInfo = list.get(i).oo().getUnitGroupInfo();
                if (unitGroupInfo.n0() == 8 && unitGroupInfo.ommo() && unitGroupInfo.omn0() == 1) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        this.o0 = z;
        if (z) {
            this.n = list;
            this.oo = false;
        } else {
            this.n = null;
            this.oo = true;
        }
    }

    public final synchronized void o(String str, String str2, String str3) {
        List<o> list;
        double d;
        String str4;
        Map<String, Object> networkInfoMap;
        Object obj;
        try {
            List<o> list2 = this.n;
            if (list2 != null) {
                list2.size();
            }
            if (TextUtils.equals(this.m, str2) && this.o0 && !this.oo && (list = this.n) != null && list.size() > 0) {
                this.oo = true;
                try {
                    ArrayList arrayList = new ArrayList();
                    Collections.sort(this.n);
                    String strOon0 = "";
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    int i = 0;
                    int i2 = 0;
                    double dO = AudioStats.AUDIO_AMPLITUDE_NONE;
                    while (i < this.n.size()) {
                        o oVar = this.n.get(i);
                        if (oVar.oo() == null || oVar.oo().getUnitGroupInfo() == null) {
                            d = AudioStats.AUDIO_AMPLITUDE_NONE;
                        } else {
                            o0mm unitGroupInfo = oVar.oo().getUnitGroupInfo();
                            String strOnn = unitGroupInfo.onn();
                            d = AudioStats.AUDIO_AMPLITUDE_NONE;
                            if (TextUtils.equals(str3, strOnn)) {
                                strOon0 = oVar.mo().oon0();
                                jSONObject.put("nw_firm_id", unitGroupInfo.n0());
                                jSONObject.put("price", o(unitGroupInfo.m0n()));
                                BaseAd baseAdOm = oVar.om();
                                if (baseAdOm != null) {
                                    jSONObject.put("advertiser_name", baseAdOm.getAdvertiserName());
                                    jSONObject.put("title", baseAdOm.getTitle());
                                    jSONObject.put("image_url", baseAdOm.getMainImageUrl());
                                    jSONObject.put("desc", baseAdOm.getDescriptionText());
                                    jSONObject.put("video_url", baseAdOm.getVideoUrl());
                                }
                                i2 = i;
                            }
                        }
                        if (i < i2 || oVar.oo() == null || oVar.oo().getUnitGroupInfo() == null) {
                            str4 = strOon0;
                        } else {
                            o0mm unitGroupInfo2 = oVar.oo().getUnitGroupInfo();
                            if (oVar.om() != null) {
                                networkInfoMap = oVar.om().getNetworkInfoMap();
                            } else {
                                networkInfoMap = oVar.oo().getNetworkInfoMap();
                            }
                            String networkPlacementId = oVar.oo().getNetworkPlacementId();
                            str4 = strOon0;
                            if (unitGroupInfo2.n0() == 8) {
                                if (dO == d) {
                                    dO = o(unitGroupInfo2.m0n());
                                }
                                if (!TextUtils.isEmpty(networkPlacementId)) {
                                    String string = "";
                                    if (networkInfoMap != null && (obj = networkInfoMap.get("request_id")) != null) {
                                        string = obj.toString();
                                    }
                                    jSONObject2.put(networkPlacementId, string + "," + String.valueOf(oVar.o0() - oVar.mo().nom()) + "," + o(unitGroupInfo2.m0n()));
                                }
                            } else if (!arrayList.contains(Integer.valueOf(unitGroupInfo2.n0()))) {
                                arrayList.add(Integer.valueOf(unitGroupInfo2.n0()));
                                StringBuilder sb = new StringBuilder();
                                sb.append(unitGroupInfo2.n0());
                                jSONObject3.put(sb.toString(), o(unitGroupInfo2.m0n()));
                            }
                        }
                        i++;
                        strOon0 = str4;
                    }
                    com.thinkup.core.common.oo0.oo.o(str, str2, strOon0, dO, jSONObject2.toString(), jSONObject.toString(), jSONObject3.toString());
                    this.n = null;
                    jSONObject.toString();
                    jSONObject2.toString();
                    jSONObject3.toString();
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static double o(double d) {
        return TUSDKUtils.getUsdChangeToRmbRate() > AudioStats.AUDIO_AMPLITUDE_NONE ? d * TUSDKUtils.getUsdChangeToRmbRate() : d;
    }
}
