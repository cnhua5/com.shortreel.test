package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class sr {
    @NonNull
    public static List<String> a(@Nullable String str) throws JSONException {
        JSONObject jSONObject;
        JSONArray jSONArray;
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            try {
                JSONArray jSONArray2 = new JSONObject(str).getJSONArray("adaptationSet");
                if (jSONArray2 != null && jSONArray2.length() != 0) {
                    loop0: for (int i = 0; i < jSONArray2.length() && (jSONObject = jSONArray2.getJSONObject(i)) != null && (jSONArray = jSONObject.getJSONArray("representation")) != null; i++) {
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                            if (jSONObject2 == null) {
                                break loop0;
                            }
                            String string = jSONObject2.getString("url");
                            if (!TextUtils.isEmpty(string)) {
                                arrayList.add(string);
                            }
                        }
                    }
                }
            } catch (JSONException e) {
                nd.d(e);
                a(rr.d.a, "manifest解析失败");
                return arrayList;
            }
        }
        return arrayList;
    }

    public static void a(int i, String str) {
        nd.c("ks_ad_video_log", "msg: " + str + ", code: " + i);
    }

    public static boolean a() {
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        boolean zA = g0Var == null ? false : g0Var.a((j0) v5.SWITCH_ENABLE_VIDEO_PLAY_DOWNLOAD, true);
        nd.a("ks_ad_video_log", "ExoMediaPlayerCache 是否开启播放器边下边播 " + zA);
        return zA;
    }
}
