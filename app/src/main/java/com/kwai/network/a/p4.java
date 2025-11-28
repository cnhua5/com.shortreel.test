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
public final class p4 implements oOOoooOOoo {
    public final i5 a;

    public p4(@NotNull i5 rewardData) {
        Intrinsics.checkNotNullParameter(rewardData, "rewardData");
        this.a = rewardData;
    }

    public final void a(int i, Map<String, String> map) throws JSONException {
        l5 l5Var = l5.a;
        i5 i5Var = this.a;
        l5Var.a(i5Var.c, Long.valueOf(i5Var.e.creativeId), i, this.a.e.adTrackInfo, map);
    }

    @Override // p287oOoooOoo.oOOoooOOoo
    public void sendBidLose(@Nullable String str, @Nullable String str2) throws JSONException {
        h5.a.b(this.a.c, "sendBidLose");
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
        h5.a.b(this.a.c, "sendBidWin");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null || str.length() == 0) {
            str = PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
        linkedHashMap.put(AllianceConstants.Report.PARAM_KEY_AUCTION_MIN_TO_WIN, str);
        Unit unit = Unit.INSTANCE;
        a(1301, linkedHashMap);
    }
}
