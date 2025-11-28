package com.thinkup.core.common.ooo;

import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.o0.m0;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m0n {
    public static JSONObject o(Map<String, Object> map) {
        Object obj = map.get(TUAdConst.KEY.M_S);
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).optJSONObject(m0.m.o);
        }
        return null;
    }
}
