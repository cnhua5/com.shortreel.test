package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNAdInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class j6 extends Lambda implements Function1<JSONObject, Unit> {
    public final /* synthetic */ KNAdInfo a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(KNAdInfo kNAdInfo) {
        super(1);
        this.a = kNAdInfo;
    }

    @Override // kotlin.jvm.functions.Function1
    public Unit invoke(JSONObject jSONObject) throws JSONException {
        JSONObject it = jSONObject;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("campaignId", this.a.campaignId);
        it.put("unitId", this.a.unitId);
        it.put("creativeId", this.a.creativeId);
        it.put("sourceType", this.a.sourceType);
        return Unit.INSTANCE;
    }
}
