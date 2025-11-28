package com.thinkup.core.m.o0;

import androidx.camera.video.AudioStats;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0om;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m {
    public static void o(JSONObject jSONObject, String str, o0mm o0mmVar, o0om o0omVar) {
        if (jSONObject != null) {
            try {
                if (o0mmVar.nnm() == -1) {
                    jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, str);
                } else {
                    jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, String.valueOf(o0mmVar.nnm()));
                }
                jSONObject.put("ad_source_id", o0mmVar.onn());
                jSONObject.put("nw_firm_id", o0mmVar.n0());
                jSONObject.put("bidfloor", o(o0omVar, o0mmVar));
                if (o0n.m().omo()) {
                    jSONObject.put("test", 1);
                }
                jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.P_BIDFLOOR, o0mmVar.o0o0());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static double o(o0om o0omVar, o0mm o0mmVar) {
        int i = o0omVar.oo0;
        double dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (i == 8) {
            Map<String, Double> map = o0omVar.ooo;
            Double d = map != null ? map.get(o0mmVar.onn()) : null;
            if (d != null) {
                dDoubleValue = d.doubleValue();
                o0mmVar.o0(dDoubleValue);
            }
            o0mmVar.onn();
            return dDoubleValue;
        }
        double dO0mn = o0mmVar.o0mn();
        if (o0omVar.ono > AudioStats.AUDIO_AMPLITUDE_NONE && o0mmVar.omom() == 1) {
            double dMax = Math.max(dO0mn, o0omVar.ono);
            o0mmVar.o0(dMax);
            o0mmVar.toString();
            return dMax;
        }
        o0mmVar.toString();
        return dO0mn;
    }
}
