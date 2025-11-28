package com.ss.ttvideoengine;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class SubDesInfoModel implements SubDesInfoModelProvider {
    private static final String TAG = "SubDesInfoModel";
    private final ArrayList<SubModelProvider> mSubModelList = new ArrayList<>();

    public SubDesInfoModel(@NonNull JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (!jSONObject.has("list") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("list")) == null) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("language_id") && jSONObjectOptJSONObject.has("format") && jSONObjectOptJSONObject.has("url") && jSONObjectOptJSONObject.has("sub_id")) {
                this.mSubModelList.add(new SubModel(jSONObjectOptJSONObject));
            }
        }
    }

    @Nullable
    public static String generateMDLProxySubDesInfo(String str, SubDesInfoModelProvider subDesInfoModelProvider, MDLCacheKeyGenerator mDLCacheKeyGenerator) throws JSONException {
        List<SubModelProvider> subModelList;
        if (subDesInfoModelProvider != null && (subModelList = subDesInfoModelProvider.getSubModelList()) != null && !subModelList.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<SubModelProvider> it = subModelList.iterator();
            while (it.hasNext()) {
                JSONObject json = it.next().toJson();
                if (json != null) {
                    String strOptString = json.optString("url");
                    if (!TextUtils.isEmpty(strOptString)) {
                        String strOptString2 = json.optString("cache_key");
                        if (TextUtils.isEmpty(strOptString2)) {
                            strOptString2 = mDLCacheKeyGenerator == null ? null : mDLCacheKeyGenerator.generateCacheKey(strOptString);
                        }
                        if (!TextUtils.isEmpty(strOptString2)) {
                            String strProxyUrl = DataLoaderHelper.getDataLoader().proxyUrl(strOptString2, str, strOptString);
                            try {
                                if (TextUtils.isEmpty(strProxyUrl)) {
                                    json.put("url", strOptString);
                                } else {
                                    json.put("cache_key", strOptString2);
                                    json.put("url", strProxyUrl);
                                    json.put("original_url", strOptString);
                                }
                            } catch (JSONException e) {
                                TTVideoEngineLog.d(e);
                            }
                        }
                        jSONArray.put(json);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("list", jSONArray);
                    return jSONObject.toString();
                } catch (JSONException e2) {
                    TTVideoEngineLog.d(e2);
                }
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.SubDesInfoModelProvider
    public void addSubModel(@NonNull SubModelProvider subModelProvider) {
        JSONObject json = subModelProvider.toJson();
        if (json != null && json.has("url") && json.has("language_id") && json.has("format") && json.has("sub_id")) {
            this.mSubModelList.add(subModelProvider);
        }
    }

    @Override // com.ss.ttvideoengine.SubDesInfoModelProvider
    public SubModelProvider findSubModel(int i) {
        Iterator<SubModelProvider> it = this.mSubModelList.iterator();
        while (it.hasNext()) {
            SubModelProvider next = it.next();
            if (next.getSubId() == i) {
                return next;
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.SubDesInfoModelProvider
    public int subtitleCount() {
        return this.mSubModelList.size();
    }

    @Override // com.ss.ttvideoengine.SubDesInfoModelProvider
    public String toString() throws JSONException {
        if (this.mSubModelList.size() <= 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < this.mSubModelList.size(); i++) {
            JSONObject json = this.mSubModelList.get(i).toJson();
            if (json != null && json.has("url") && json.has("language_id") && json.has("format") && json.has("sub_id")) {
                jSONArray.put(json);
            }
        }
        try {
            jSONObject.putOpt("list", jSONArray);
            return jSONObject.toString();
        } catch (JSONException e) {
            TTVideoEngineLog.d(e);
            return null;
        }
    }

    @Override // com.ss.ttvideoengine.SubDesInfoModelProvider
    public ArrayList<SubModelProvider> getSubModelList() {
        return this.mSubModelList;
    }

    public SubDesInfoModel(@NonNull ArrayList<SubModelProvider> arrayList) {
        SubModelProvider subModelProvider;
        JSONObject json;
        if (arrayList.size() <= 0) {
            return;
        }
        for (int i = 0; i < arrayList.size() && (json = (subModelProvider = arrayList.get(i)).toJson()) != null; i++) {
            if (json.has("url") && json.has("language_id") && json.has("format") && json.has("sub_id")) {
                this.mSubModelList.add(subModelProvider);
            }
        }
    }
}
