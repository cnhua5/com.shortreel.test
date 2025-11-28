package com.kwai.network.a;

import android.text.TextUtils;
import com.kwai.network.framework.adCommon.model.AdTrackInfo;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class l5 {

    @NotNull
    public static final l5 a = new l5();

    public final void a(@Nullable String str, @Nullable Long l, int i, @Nullable List<? extends AdTrackInfo> list, @NotNull Map<String, String> paramsMap) throws JSONException {
        String str2;
        Long l2;
        int i2;
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        if (i <= 0) {
            return;
        }
        boolean z = false;
        if (list != null) {
            for (AdTrackInfo adTrackInfo : list) {
                if (i == adTrackInfo.actionType) {
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    booleanRef.element = false;
                    List<AdTrackInfo.AdTrackUrl> list2 = adTrackInfo.adTrackUrl;
                    if (list2 != null) {
                        for (AdTrackInfo.AdTrackUrl adTrackUrl : list2) {
                            if (!TextUtils.isEmpty(adTrackUrl.url)) {
                                booleanRef.element = true;
                                h5.a.b(str, "start reportEvent,actionType = " + i);
                                aa.a(new nr(adTrackUrl.url), paramsMap, new k5(booleanRef, str, i, paramsMap, l));
                            }
                        }
                    }
                    str2 = str;
                    l2 = l;
                    i2 = i;
                    z = booleanRef.element;
                }
            }
            str2 = str;
            l2 = l;
            i2 = i;
        } else {
            str2 = str;
            l2 = l;
            i2 = i;
        }
        if (z) {
            return;
        }
        h5.a.a(str2, "reportEvent no url actionType = " + i2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg", String.valueOf(i2));
        if (str2 != null) {
            jSONObject.put("track_id", str2);
        }
        if (l2 != null) {
            jSONObject.put("creative_id", l2.longValue());
        }
        ((ja) ia.b).a("alliance_ad_log_failed", jSONObject);
    }
}
