package com.bytedance.sdk.component.fxn;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class sg {
    private hie fxn;

    private sg(hie hieVar) {
        this.fxn = hieVar;
    }

    public static sg fxn(hie hieVar) {
        return new sg(hieVar);
    }

    public <T> T fxn(String str, Type type) throws JSONException {
        fxn(str);
        return (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) ? (T) new JSONObject(str) : (T) this.fxn.fxn(str, type);
    }

    public <T> String fxn(T t) {
        String string;
        if (t == null) {
            return JsonUtils.EMPTY_JSON;
        }
        if (!(t instanceof JSONObject) && !(t instanceof JSONArray)) {
            string = this.fxn.fxn(t);
        } else {
            string = t.toString();
        }
        fxn(string);
        return string;
    }

    private static void fxn(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        tw.fxn(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(str)));
    }
}
