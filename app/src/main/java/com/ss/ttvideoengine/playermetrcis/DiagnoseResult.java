package com.ss.ttvideoengine.playermetrcis;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class DiagnoseResult implements IMetricsInfo {
    public int maxValue = 0;
    public int avgValue = 0;
    public int overCount = 0;

    @Override // com.ss.ttvideoengine.playermetrcis.IMetricsInfo
    public Map<String, Object> getMetricsInfo(String str) {
        HashMap map = new HashMap();
        if (str.equals("pow")) {
            map.put("avg_pow", Integer.valueOf(this.avgValue));
            map.put("max_pow", Integer.valueOf(this.maxValue));
            int i = this.overCount;
            if (i > 0) {
                map.put("over_pow", Integer.valueOf(i));
                return map;
            }
        } else if (str.equals("mem")) {
            map.put("avg_mem", Integer.valueOf(this.avgValue));
            map.put("max_mem", Integer.valueOf(this.maxValue));
            int i2 = this.overCount;
            if (i2 > 0) {
                map.put("over_mem", Integer.valueOf(i2));
                return map;
            }
        } else if (str.equals("cpu")) {
            map.put("avg_cpu", Integer.valueOf(this.avgValue));
            map.put("max_cpu", Integer.valueOf(this.maxValue));
            int i3 = this.overCount;
            if (i3 > 0) {
                map.put("over_cpu", Integer.valueOf(i3));
            }
        }
        return map;
    }

    public void reset() {
        this.maxValue = 0;
        this.avgValue = 0;
        this.overCount = 0;
    }
}
