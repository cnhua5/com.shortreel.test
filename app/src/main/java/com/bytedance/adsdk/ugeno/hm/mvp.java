package com.bytedance.adsdk.ugeno.hm;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.hm.bh;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class mvp {
    public static bh.fxn fxn(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        bh.fxn fxnVar = new bh.fxn();
        String strFxn = com.bytedance.adsdk.ugeno.gff.kg.fxn(str, jSONObject);
        Uri uri = Uri.parse(strFxn);
        if (uri == null) {
            return null;
        }
        fxnVar.gff(strFxn);
        if (!TextUtils.isEmpty(uri.getScheme())) {
            fxnVar.fxn(uri.getScheme());
        }
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            authority = uri.getPath();
        }
        fxnVar.kg(authority);
        fxnVar.hm(fxnVar.fxn() + "://" + fxnVar.kg());
        HashMap map = new HashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() > 0) {
            for (String str2 : queryParameterNames) {
                map.put(str2, com.bytedance.adsdk.ugeno.gff.kg.fxn(uri.getQueryParameter(str2), jSONObject));
            }
        }
        fxnVar.fxn(map);
        return fxnVar;
    }
}
