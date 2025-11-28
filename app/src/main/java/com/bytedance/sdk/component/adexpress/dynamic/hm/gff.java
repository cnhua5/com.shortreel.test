package com.bytedance.sdk.component.adexpress.dynamic.hm;

import android.text.TextUtils;
import com.thinkup.core.common.n.mo;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class gff {
    private HashMap<String, Object> fxn = new HashMap<>();
    private JSONObject kg;

    public gff(JSONObject jSONObject) {
        this.kg = jSONObject;
    }

    public Object fxn(String str) {
        if (this.fxn.containsKey(str)) {
            return this.fxn.get(str);
        }
        return null;
    }

    public boolean kg(String str) {
        return this.fxn.containsKey(str);
    }

    public void fxn() {
        Iterator<String> itKeys = this.kg.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = this.kg.opt(next);
            int i = 0;
            if (TextUtils.equals("image", next)) {
                if (objOpt instanceof JSONArray) {
                    while (true) {
                        JSONArray jSONArray = (JSONArray) objOpt;
                        if (i < jSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                                while (itKeys2.hasNext()) {
                                    String next2 = itKeys2.next();
                                    Object objOpt2 = jSONObjectOptJSONObject.opt(next2);
                                    this.fxn.put(next + mo.on0 + i + mo.on0 + next2, objOpt2);
                                }
                            }
                            i++;
                        }
                    }
                }
            } else if (TextUtils.equals("dynamic_creative", next)) {
                if (objOpt instanceof String) {
                    try {
                        JSONObject jSONObject = new JSONObject((String) objOpt);
                        Iterator<String> itKeys3 = jSONObject.keys();
                        while (itKeys3.hasNext()) {
                            String next3 = itKeys3.next();
                            Object objOpt3 = jSONObject.opt(next3);
                            if ((objOpt3 instanceof JSONArray) && !TextUtils.equals(next3, "short_phrase") && !TextUtils.equals(next3, "long_phrase")) {
                                for (int i2 = 0; i2 < ((JSONArray) objOpt3).length(); i2++) {
                                    this.fxn.put(next + mo.on0 + next3 + mo.on0 + i2, ((JSONArray) objOpt3).opt(i2));
                                }
                            } else if ((objOpt3 instanceof JSONObject) && TextUtils.equals(next3, "coupon")) {
                                Iterator<String> itKeys4 = ((JSONObject) objOpt3).keys();
                                while (itKeys4.hasNext()) {
                                    String next4 = itKeys4.next();
                                    Object objOpt4 = ((JSONObject) objOpt3).opt(next4);
                                    this.fxn.put(next + mo.on0 + next3 + mo.on0 + next4, objOpt4);
                                }
                            } else if ((objOpt3 instanceof JSONObject) && TextUtils.equals(next3, "live_room_data")) {
                                fxn(next, next3, objOpt3);
                            } else {
                                this.fxn.put(next + mo.on0 + next3, objOpt3);
                            }
                        }
                    } catch (JSONException unused) {
                    }
                }
            } else if (objOpt instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) objOpt;
                Iterator<String> itKeys5 = jSONObject2.keys();
                while (itKeys5.hasNext()) {
                    String next5 = itKeys5.next();
                    Object objOpt5 = jSONObject2.opt(next5);
                    this.fxn.put(next + mo.on0 + next5, objOpt5);
                }
            } else {
                this.fxn.put(next, objOpt);
                if (objOpt instanceof String) {
                    this.fxn.put(next, objOpt);
                }
            }
        }
    }

    private void fxn(String str, String str2, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if ((objOpt instanceof JSONArray) && TextUtils.equals(next, "product_infos")) {
                int i = 0;
                while (true) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    if (i < jSONArray.length()) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            Object objOpt2 = jSONObjectOptJSONObject.opt(next2);
                            this.fxn.put(str + mo.on0 + str2 + mo.on0 + next + mo.on0 + i + mo.on0 + next2, objOpt2);
                        }
                        i++;
                    }
                }
            } else {
                this.fxn.put(str + mo.on0 + str2 + mo.on0 + next, objOpt);
            }
        }
    }
}
