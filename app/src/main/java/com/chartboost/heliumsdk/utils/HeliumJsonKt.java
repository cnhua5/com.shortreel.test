package com.chartboost.heliumsdk.utils;

import android.util.Base64;
import com.chartboost.heliumsdk.domain.MetricsError;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.modules.SerializersModuleBuilder;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000b"}, d2 = {"HeliumJson", "Lkotlinx/serialization/json/Json;", "getHeliumJson$annotations", "()V", "getHeliumJson", "()Lkotlinx/serialization/json/Json;", "getMaxJsonPayload", "", "jsonString", "maxSize", "", "Helium_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class HeliumJsonKt {

    @NotNull
    private static final Json HeliumJson = JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.chartboost.heliumsdk.utils.HeliumJsonKt$HeliumJson$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
            invoke2(jsonBuilder);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setLenient(true);
            Json.setIgnoreUnknownKeys(true);
            Json.setEncodeDefaults(true);
            Json.setExplicitNulls(false);
            SerializersModuleBuilder serializersModuleBuilder = new SerializersModuleBuilder();
            serializersModuleBuilder.polymorphic(Reflection.getOrCreateKotlinClass(MetricsError.class), Reflection.getOrCreateKotlinClass(MetricsError.SimpleError.class), MetricsError.SimpleError.INSTANCE.serializer());
            serializersModuleBuilder.polymorphic(Reflection.getOrCreateKotlinClass(MetricsError.class), Reflection.getOrCreateKotlinClass(MetricsError.JsonParseError.class), MetricsError.JsonParseError.INSTANCE.serializer());
            Json.setSerializersModule(serializersModuleBuilder.build());
        }
    }, 1, null);

    @NotNull
    public static final Json getHeliumJson() {
        return HeliumJson;
    }

    @PublishedApi
    public static /* synthetic */ void getHeliumJson$annotations() {
    }

    @NotNull
    public static final String getMaxJsonPayload(@NotNull String jsonString, int i) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Charset charset = Charsets.UTF_8;
        byte[] bytes = jsonString.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        if (Base64.encode(bytes, 2).length <= i) {
            byte[] bytes2 = jsonString.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            String strEncodeToString = Base64.encodeToString(bytes2, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "{\n        Base64.encodeT…(), Base64.NO_WRAP)\n    }");
            return strEncodeToString;
        }
        byte[] bytes3 = ("The malformed JSON is too large to include. Partial JSON: " + jsonString).getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes3, "this as java.lang.String).getBytes(charset)");
        byte[] bArrEncode = Base64.encode(bytes3, 2);
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(\n            \"The…Base64.NO_WRAP,\n        )");
        return new String(ArraysKt.copyOfRange(bArrEncode, 0, i - (i % 4)), charset);
    }
}
