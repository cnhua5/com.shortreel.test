package com.chartboost.sdk.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lorg/json/JSONObject;", com.thinkup.expressad.foundation.on.on.o.m.nno, "Lcom/chartboost/sdk/impl/n7;", "b", "(Lorg/json/JSONObject;)Lcom/chartboost/sdk/impl/n7;", "", "Lcom/chartboost/sdk/impl/eb;", "a", "(Lorg/json/JSONObject;)Ljava/util/List;", "ChartboostMonetization-9.8.3_productionRelease"}, k = 2, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nOmSdkModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OmSdkModel.kt\ncom/chartboost/sdk/internal/Model/OmSdkModelKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1603#2,9:81\n1855#2:90\n1856#2:92\n1612#2:93\n1#3:91\n*S KotlinDebug\n*F\n+ 1 OmSdkModel.kt\ncom/chartboost/sdk/internal/Model/OmSdkModelKt\n*L\n62#1:81,9\n62#1:90\n62#1:92\n62#1:93\n62#1:91\n*E\n"})
/* loaded from: classes4.dex */
public final class o7 {
    @NotNull
    public static final List<VerificationModel> a(@NotNull JSONObject jSONObject) throws JSONException {
        List<JSONObject> listAsListSkipNull;
        VerificationModel verificationModel;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("verification");
        if (jSONArrayOptJSONArray == null || (listAsListSkipNull = b5.asListSkipNull(jSONArrayOptJSONArray)) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JSONObject jSONObject2 : listAsListSkipNull) {
            try {
                String string = jSONObject2.getString("url");
                Intrinsics.checkNotNullExpressionValue(string, "it.getString(\"url\")");
                String string2 = jSONObject2.getString("vendor");
                Intrinsics.checkNotNullExpressionValue(string2, "it.getString(\"vendor\")");
                String string3 = jSONObject2.getString("params");
                Intrinsics.checkNotNullExpressionValue(string3, "it.getString(\"params\")");
                verificationModel = new VerificationModel(string, string2, string3);
            } catch (Exception unused) {
                verificationModel = null;
            }
            if (verificationModel != null) {
                arrayList.add(verificationModel);
            }
        }
        return arrayList;
    }

    @NotNull
    public static final OmSdkModel b(@NotNull JSONObject config) throws JSONException {
        Intrinsics.checkNotNullParameter(config, "config");
        List<VerificationModel> listA = a(config);
        JSONObject jSONObjectOptJSONObject = config.optJSONObject("viewabilitySettings");
        return jSONObjectOptJSONObject != null ? new OmSdkModel(config.optBoolean("enabled", false), config.optBoolean("verificationEnabled", false), jSONObjectOptJSONObject.optInt("minVisibleDips", 1), jSONObjectOptJSONObject.optInt("minVisibleDurationMs", 0), jSONObjectOptJSONObject.optLong("visibilityCheckIntervalMs", 100L), jSONObjectOptJSONObject.optInt("traversalLimit", 25), listA) : new OmSdkModel(config.optBoolean("enabled", false), config.optBoolean("verificationEnabled", false), 0, 0, 0L, 0, listA, 60, null);
    }
}
