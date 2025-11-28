package com.kwai.network.a;

import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class l4 implements kr {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Long c;

    public l4(String str, int i, Ref.BooleanRef booleanRef, Map map, Long l) {
        this.a = str;
        this.b = i;
        this.c = l;
    }

    @Override // com.kwai.network.a.kr
    public void a(int i, int i2, @NotNull nr trackModel, @NotNull Exception e) throws JSONException {
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        Intrinsics.checkNotNullParameter(e, "e");
        String str = this.a;
        Long l = this.c;
        int i3 = this.b;
        String url = trackModel.a();
        Intrinsics.checkNotNullExpressionValue(url, "trackModel.url");
        String message = e.getMessage();
        Intrinsics.checkNotNullParameter(url, "url");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("track_id", str);
        jSONObject.put("creative_id", l);
        jSONObject.put("msg", String.valueOf(i3));
        jSONObject.put("url", url);
        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i2);
        jSONObject.put("error_message", message);
        jSONObject.put("error_times", i);
        jSONObject.put("original_host", f.f(url));
        ((ja) ia.c).a("alliance_adLog_failed", jSONObject);
    }

    @Override // com.kwai.network.a.kr
    public void a(int i, int i2, @NotNull nr trackModel) throws JSONException {
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        String str = this.a;
        Long l = this.c;
        int i3 = this.b;
        String url = trackModel.a();
        Intrinsics.checkNotNullExpressionValue(url, "trackModel.url");
        Intrinsics.checkNotNullParameter(url, "url");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("track_id", str);
        jSONObject.put("creative_id", l);
        jSONObject.put("msg", String.valueOf(i3));
        jSONObject.put("url", url);
        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i2);
        jSONObject.put("error_times", i);
        jSONObject.put("original_host", f.f(url));
        ((ja) ia.c).a("alliance_adLog_success", jSONObject);
    }
}
