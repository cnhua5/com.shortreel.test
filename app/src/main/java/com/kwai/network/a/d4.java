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
import p077OOOoOOOo.oOooOoOooO;

/* loaded from: classes6.dex */
public final class d4 implements kp {
    public final z3 a;
    public final KNAdInfo b;
    public final String c;
    public final oOooOoOooO d;
    public final Function0<Long> e;

    public d4(@Nullable z3 z3Var, @Nullable KNAdInfo kNAdInfo, @Nullable String str, @Nullable oOooOoOooO oooooooooo, @NotNull Function0<Long> playTimeInvoke) {
        Intrinsics.checkNotNullParameter(playTimeInvoke, "playTimeInvoke");
        this.a = z3Var;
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
        m4 m4Var = m4.a;
        String str = this.c;
        KNAdInfo kNAdInfo = this.b;
        Long lValueOf = kNAdInfo != null ? Long.valueOf(kNAdInfo.creativeId) : null;
        KNAdInfo kNAdInfo2 = this.b;
        m4Var.a(str, lValueOf, iJ, kNAdInfo2 != null ? kNAdInfo2.adTrackInfo : null, linkedHashMap);
        if (iJ == 23 && (oooooooooo = this.d) != null) {
            oooooooooo.onAdPlayComplete();
        }
        if (iJ == 1) {
            z3 z3Var = this.a;
            if (z3Var != null) {
                z3Var.c();
            }
            oOooOoOooO oooooooooo2 = this.d;
            if (oooooooooo2 != null) {
                oooooooooo2.onAdShow();
            }
        }
    }
}
