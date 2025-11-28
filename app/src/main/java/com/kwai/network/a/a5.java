package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.sdk.event.AllianceConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p275oOo0oOo0.oOooOoOooO;

/* loaded from: classes6.dex */
public final class a5 implements kp {
    public final w4 a;
    public final KNAdInfo b;
    public final String c;
    public final oOooOoOooO d;
    public final Function0<Long> e;

    public a5(@Nullable w4 w4Var, @Nullable KNAdInfo kNAdInfo, @Nullable String str, @Nullable oOooOoOooO oooooooooo, @NotNull Function0<Long> playTimeInvoke) {
        Intrinsics.checkNotNullParameter(playTimeInvoke, "playTimeInvoke");
        this.a = w4Var;
        this.b = kNAdInfo;
        this.c = str;
        this.d = oooooooooo;
        this.e = playTimeInvoke;
    }

    @Override // com.kwai.network.a.kp
    public void a(@NotNull w1 action) throws JSONException, NumberFormatException {
        oOooOoOooO oooooooooo;
        Intrinsics.checkNotNullParameter(action, "action");
        Map<String, String> map = action.a;
        int iJ = f.j(map != null ? map.get(AllianceConstants.Report.PARAM_KEY_ACTION_TYPE) : null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(AllianceConstants.Report.PARAM_KEY_PLAY_TIME, String.valueOf(this.e.invoke().longValue()));
        Map<String, String> map2 = action.a;
        if (map2 != null) {
            linkedHashMap.putAll(map2);
        }
        l5 l5Var = l5.a;
        String str = this.c;
        KNAdInfo kNAdInfo = this.b;
        Long lValueOf = kNAdInfo != null ? Long.valueOf(kNAdInfo.creativeId) : null;
        KNAdInfo kNAdInfo2 = this.b;
        l5Var.a(str, lValueOf, iJ, kNAdInfo2 != null ? kNAdInfo2.adTrackInfo : null, linkedHashMap);
        if (iJ == 400) {
            oOooOoOooO oooooooooo2 = this.d;
            if (oooooooooo2 != null) {
                oooooooooo2.onRewardEarned();
            }
            String str2 = this.c;
            KNAdInfo kNAdInfo3 = this.b;
            Long lValueOf2 = kNAdInfo3 != null ? Long.valueOf(kNAdInfo3.creativeId) : null;
            JSONObject jSONObject = new JSONObject();
            if (str2 != null) {
                jSONObject.put("track_id", str2);
            }
            if (lValueOf2 != null) {
                jSONObject.put("creative_id", lValueOf2.longValue());
            }
            ((ja) ia.b).a("alliance_ad_earned", jSONObject);
        }
        if (iJ == 23 && (oooooooooo = this.d) != null) {
            oooooooooo.onAdPlayComplete();
        }
        if (iJ == 1) {
            w4 w4Var = this.a;
            if (w4Var != null) {
                w4Var.c();
            }
            oOooOoOooO oooooooooo3 = this.d;
            if (oooooooooo3 != null) {
                oooooooooo3.onAdShow();
            }
        }
    }
}
