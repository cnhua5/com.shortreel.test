package com.kwai.network.a;

import com.kwai.network.library.datamonitor.bean.DataCheckRuleMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class wa {
    public final DataCheckRuleMap a;
    public final Object b;
    public final String c;
    public final Function1<JSONObject, Unit> d;

    /* JADX WARN: Multi-variable type inference failed */
    public wa(@Nullable Object obj, @NotNull String dataTypeKey, @Nullable Function1<? super JSONObject, Unit> function1) {
        Intrinsics.checkNotNullParameter(dataTypeKey, "dataTypeKey");
        this.b = obj;
        this.c = dataTypeKey;
        this.d = function1;
        this.a = lb.b.a();
    }

    public static final /* synthetic */ void a(wa waVar, String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        waVar.getClass();
        JSONObject jSONObject3 = new JSONObject();
        Function1<JSONObject, Unit> function1 = waVar.d;
        if (function1 != null) {
            function1.invoke(jSONObject3);
        }
        aa.a(jSONObject3, jSONObject);
        jSONObject3.put("data_type", waVar.c);
        jSONObject3.put("data_error", jSONObject2);
        nd.a("AdDataMonitor", "onErrorDetected eventId:" + str + ", message:" + jSONObject3);
        ((ja) ia.e).b(str, jSONObject3);
    }
}
