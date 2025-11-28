package com.kwai.network.a;

import android.text.TextUtils;
import android.util.Log;
import com.kwai.network.feature.interstitial.kwai.KwaiInterstitialFragment;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b4 implements kp {
    public final String a;
    public final String b;
    public final String c;
    public final Long d;
    public final y3 e;

    public b4(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Long l, @Nullable y3 y3Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = l;
        this.e = y3Var;
    }

    @Override // com.kwai.network.a.kp
    public void a(@NotNull a1 action) throws JSONException {
        y3 y3Var;
        y3 y3Var2;
        Intrinsics.checkNotNullParameter(action, "action");
        Map<String, String> map = action.a;
        if (map != null) {
            Intrinsics.checkNotNullExpressionValue(map, "action.parameters");
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                if (key != null) {
                    int iHashCode = key.hashCode();
                    if (iHashCode != -869293886) {
                        if (iHashCode != 1033160996) {
                            if (iHashCode == 1489958313 && key.equals("reportUserClick")) {
                                String str = this.a;
                                String str2 = this.b;
                                String str3 = this.c;
                                Long l = this.d;
                                Map<String, String> map2 = action.a;
                                JSONObject jSONObject = new JSONObject();
                                if (map2 != null) {
                                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                                        if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                                            jSONObject.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                }
                                if (str != null) {
                                    jSONObject.put("track_id", str);
                                }
                                if (str2 != null) {
                                    jSONObject.put("tag_pos_id", str2);
                                }
                                if (str3 != null) {
                                    jSONObject.put("riaid_id", str3);
                                }
                                if (l != null) {
                                    jSONObject.put("creative_id", l.longValue());
                                }
                                Log.i("InterstitialLogger", "reportUserClick:  " + jSONObject);
                                ((ja) ia.c).a("alliance_ad_click", jSONObject);
                            }
                        } else if (key.equals("firstFrameStarted") && (y3Var = this.e) != null) {
                            ((KwaiInterstitialFragment) y3Var).f13221oOOoooOOoo = true;
                        }
                    } else if (key.equals("finishActivity") && (y3Var2 = this.e) != null) {
                        y3Var2.d();
                    }
                }
            }
        }
    }
}
