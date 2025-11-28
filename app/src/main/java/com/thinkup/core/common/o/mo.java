package com.thinkup.core.common.o;

import android.content.Context;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.ooo.m00;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class mo {
    private static mo m = null;
    private static String o = "mo";
    private Context n;
    private final String om = "rpr_";
    private final String on = "bid_";
    private final Map<String, o> o0 = new ConcurrentHashMap();
    private final Map<String, Long> oo = new ConcurrentHashMap(5);

    public static class o {
        public int m;
        public long n;
        public long o;
    }

    private mo(Context context) {
        this.n = context.getApplicationContext();
    }

    private static String n(String str) {
        return "rpr_".concat(String.valueOf(str));
    }

    public static mo o(Context context) {
        if (m == null) {
            synchronized (mo.class) {
                try {
                    if (m == null) {
                        m = new mo(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    private static String o0(String str) {
        return "bid_".concat(String.valueOf(str));
    }

    public final Boolean m(String str) {
        o oVar = this.o0.get(str);
        if (oVar == null) {
            String.format("isInBidFailInterval, no adx ctrl, return. adSourceId=%s", str);
            return null;
        }
        long j = oVar.n;
        if (j <= 0) {
            String.format("isInBidFailInterval, adxBidFailInterval <= 0, return. adSourceId=%s", str);
            return Boolean.FALSE;
        }
        long jO = com.thinkup.core.common.n.o().o(str);
        if (jO <= 0) {
            String.format("isInBidFailInterval, adx has not bid failed yet <= 0, return. adSourceId=%s", str);
            return Boolean.FALSE;
        }
        if (System.currentTimeMillis() - jO > j) {
            return Boolean.FALSE;
        }
        String.format("isInBidFailInterval, during the bid fail interval, no bid can be initiated. adSourceId=%s", str);
        return Boolean.TRUE;
    }

    public final void o(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            String.format("handleAdxCtrl, no adx ctrl, remove setting, adSourceId=%s", str);
            this.o0.remove(str);
            m00.o(this.n, oo0.m.o00, n(str));
            m00.o(this.n, oo0.m.o00, o0(str));
            return;
        }
        this.o0.put(str, o(jSONObject));
        String string = jSONObject.toString();
        String.format("handleAdxCtrl, save setting, adSourceId=%s, setting=%s", str, string);
        m00.m(this.n, oo0.m.o00, n(str), string);
    }

    private static o o(JSONObject jSONObject) {
        o oVar = new o();
        oVar.o = jSONObject.optLong("bid_inr", 0L);
        oVar.m = jSONObject.optInt(com.thinkup.core.common.mn.noo, 2);
        oVar.n = jSONObject.optLong(com.thinkup.core.common.mn.n00, 0L);
        return oVar;
    }

    public final void o() {
        try {
            Map<String, ?> mapM = m00.m(this.n, oo0.m.o00);
            if (mapM == null || mapM.size() <= 0) {
                return;
            }
            for (Map.Entry<String, ?> entry : mapM.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    if (key.startsWith("rpr_")) {
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            try {
                                o oVarO = o(new JSONObject((String) value));
                                this.o0.put(key.replace("rpr_", ""), oVarO);
                            } catch (Throwable unused) {
                            }
                        }
                    } else if (key.startsWith("bid_")) {
                        Object value2 = entry.getValue();
                        if (value2 instanceof Long) {
                            this.oo.put(key.replace("bid_", ""), (Long) value2);
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public final void o(String str, long j) {
        String.format("recordAdxStartBidTime, adSourceId=%s", str);
        this.oo.put(str, Long.valueOf(j));
        m00.o(this.n, oo0.m.o00, o0(str), j);
    }

    public final boolean o(String str) {
        o oVar = this.o0.get(str);
        if (oVar == null) {
            String.format("isInBidInterval, no adx ctrl, return. adSourceId=%s", str);
            return false;
        }
        long j = oVar.o;
        if (j <= 0) {
            String.format("isInBidInterval, adxBidInterval <= 0, return. adSourceId=%s", str);
            return false;
        }
        Long l = this.oo.get(str);
        if (l == null) {
            String.format("isInBidInterval, adx has not initiated a bid yet, return. adSourceId=%s", str);
            return false;
        }
        if (System.currentTimeMillis() - l.longValue() > j) {
            return false;
        }
        String.format("isInBidInterval, during the bid interval, no bid can be initiated. adSourceId=%s", str);
        return true;
    }

    public final Boolean o(o0mm o0mmVar) {
        String strOnn = o0mmVar.onn();
        o oVar = this.o0.get(strOnn);
        if (oVar == null) {
            String.format("isBidRealtimeSwitchOn, no adx ctrl, return. adSourceId=%s", strOnn);
            return null;
        }
        if (oVar.m == 2) {
            String.format("isBidRealtimeSwitchOn, need real time bid. adSourceId=%s", strOnn);
            return Boolean.TRUE;
        }
        String.format("isBidRealtimeSwitchOn, switch is off. adSourceId=%s", strOnn);
        return Boolean.FALSE;
    }
}
