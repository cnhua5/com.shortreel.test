package com.kwai.network.a;

import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.kwai.network.sdk.event.AllianceConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import p287oOoooOoo.oOOoooOOoo;

/* loaded from: classes6.dex */
public final class t3 implements oOOoooOOoo {
    public final k4 a;

    public t3(@NotNull k4 interstitialData) {
        Intrinsics.checkNotNullParameter(interstitialData, "interstitialData");
        this.a = interstitialData;
    }

    public final void a(int i, Map<String, String> map) throws JSONException {
        m4 m4Var = m4.a;
        k4 k4Var = this.a;
        m4Var.a(k4Var.c, Long.valueOf(k4Var.e.creativeId), i, this.a.e.adTrackInfo, map);
    }

    @Override // p287oOoooOoo.oOOoooOOoo
    public void sendBidLose(@Nullable String str, @Nullable String str2) throws JSONException {
        j4.a.b(this.a.c, "sendBidLose");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null || str.length() == 0) {
            str = PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
        linkedHashMap.put(AllianceConstants.Report.PARAM_KEY_AUCTION_LOSS, str);
        if (str2 == null || str2.length() == 0) {
            str2 = PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
        linkedHashMap.put(AllianceConstants.Report.PARAM_KEY_AUCTION_PRICE, str2);
        Unit unit = Unit.INSTANCE;
        a(1302, linkedHashMap);
    }

    @Override // p287oOoooOoo.oOOoooOOoo
    public void sendBidWin(@Nullable String str) throws JSONException {
        j4.a.b(this.a.c, "sendBidWin");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null || str.length() == 0) {
            str = PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
        linkedHashMap.put(AllianceConstants.Report.PARAM_KEY_AUCTION_MIN_TO_WIN, str);
        Unit unit = Unit.INSTANCE;
        a(1301, linkedHashMap);
    }
}
