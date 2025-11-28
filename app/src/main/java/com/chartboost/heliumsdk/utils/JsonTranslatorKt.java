package com.chartboost.heliumsdk.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0001¨\u0006\u0004"}, d2 = {"toJSONObject", "Lorg/json/JSONObject;", "Lkotlinx/serialization/json/JsonObject;", "toJsonObject", "Helium_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJsonTranslator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonTranslator.kt\ncom/chartboost/heliumsdk/utils/JsonTranslatorKt\n+ 2 Json.kt\nkotlinx/serialization/json/Json\n+ 3 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n*L\n1#1,38:1\n96#2:39\n113#3:40\n*S KotlinDebug\n*F\n+ 1 JsonTranslator.kt\ncom/chartboost/heliumsdk/utils/JsonTranslatorKt\n*L\n25#1:39\n33#1:40\n*E\n"})
/* loaded from: classes4.dex */
public final class JsonTranslatorKt {
    @NotNull
    public static final JSONObject toJSONObject(@NotNull JsonObject jsonObject) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        return new JSONObject(companion.encodeToString(JsonObject.INSTANCE.serializer(), jsonObject));
    }

    @NotNull
    public static final JsonObject toJsonObject(@NotNull JSONObject jSONObject) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "this.toString()");
        Json heliumJson = HeliumJsonKt.getHeliumJson();
        heliumJson.getSerializersModule();
        return (JsonObject) heliumJson.decodeFromString(JsonObject.INSTANCE.serializer(), string);
    }
}
