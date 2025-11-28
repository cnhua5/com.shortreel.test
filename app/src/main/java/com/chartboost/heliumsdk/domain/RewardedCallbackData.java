package com.chartboost.heliumsdk.domain;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*BG\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bB'\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001J!\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(HÇ\u0001R\u001c\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010¨\u0006+"}, d2 = {"Lcom/chartboost/heliumsdk/domain/RewardedCallbackData;", "", "seen1", "", "url", "", RewardedCallbackData.REWARDED_CALLBACK_METHOD_FIELD_NAME, "maxRetries", "body", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getBody$annotations", "()V", "getBody", "()Ljava/lang/String;", "getMaxRetries$annotations", "getMaxRetries", "()I", "getMethod$annotations", "getMethod", "getUrl$annotations", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class RewardedCallbackData {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int DEFAULT_MAX_RETRIES = 2;

    @NotNull
    private static final String REWARDED_CALLBACK_BODY_FIELD_NAME = "body";

    @NotNull
    private static final String REWARDED_CALLBACK_MAX_RETRIES_FIELD_NAME = "max_retries";

    @NotNull
    private static final String REWARDED_CALLBACK_METHOD_FIELD_NAME = "method";

    @NotNull
    private static final String REWARDED_CALLBACK_URL_FIELD_NAME = "url";

    @NotNull
    private final String body;
    private final int maxRetries;

    @NotNull
    private final String method;

    @NotNull
    private final String url;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/chartboost/heliumsdk/domain/RewardedCallbackData$Companion;", "", "()V", "DEFAULT_MAX_RETRIES", "", "REWARDED_CALLBACK_BODY_FIELD_NAME", "", "REWARDED_CALLBACK_MAX_RETRIES_FIELD_NAME", "REWARDED_CALLBACK_METHOD_FIELD_NAME", "REWARDED_CALLBACK_URL_FIELD_NAME", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/chartboost/heliumsdk/domain/RewardedCallbackData;", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<RewardedCallbackData> serializer() {
            return RewardedCallbackData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ RewardedCallbackData(int i, @SerialName("url") String str, @SerialName(REWARDED_CALLBACK_METHOD_FIELD_NAME) String str2, @SerialName(REWARDED_CALLBACK_MAX_RETRIES_FIELD_NAME) int i2, @SerialName("body") String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (11 != (i & 11)) {
            PluginExceptionsKt.throwMissingFieldException(i, 11, RewardedCallbackData$$serializer.INSTANCE.getDescriptor());
        }
        this.url = str;
        this.method = str2;
        if ((i & 4) == 0) {
            this.maxRetries = 2;
        } else {
            this.maxRetries = i2;
        }
        this.body = str3;
    }

    public static /* synthetic */ RewardedCallbackData copy$default(RewardedCallbackData rewardedCallbackData, String str, String str2, int i, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rewardedCallbackData.url;
        }
        if ((i2 & 2) != 0) {
            str2 = rewardedCallbackData.method;
        }
        if ((i2 & 4) != 0) {
            i = rewardedCallbackData.maxRetries;
        }
        if ((i2 & 8) != 0) {
            str3 = rewardedCallbackData.body;
        }
        return rewardedCallbackData.copy(str, str2, i, str3);
    }

    @SerialName("body")
    public static /* synthetic */ void getBody$annotations() {
    }

    @SerialName(REWARDED_CALLBACK_MAX_RETRIES_FIELD_NAME)
    public static /* synthetic */ void getMaxRetries$annotations() {
    }

    @SerialName(REWARDED_CALLBACK_METHOD_FIELD_NAME)
    public static /* synthetic */ void getMethod$annotations() {
    }

    @SerialName("url")
    public static /* synthetic */ void getUrl$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull RewardedCallbackData self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeStringElement(serialDesc, 0, self.url);
        output.encodeStringElement(serialDesc, 1, self.method);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.maxRetries != 2) {
            output.encodeIntElement(serialDesc, 2, self.maxRetries);
        }
        output.encodeStringElement(serialDesc, 3, self.body);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* renamed from: component3, reason: from getter */
    public final int getMaxRetries() {
        return this.maxRetries;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    public final RewardedCallbackData copy(@NotNull String url, @NotNull String str, int maxRetries, @NotNull String body) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(str, "method");
        Intrinsics.checkNotNullParameter(body, "body");
        return new RewardedCallbackData(url, str, maxRetries, body);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardedCallbackData)) {
            return false;
        }
        RewardedCallbackData rewardedCallbackData = (RewardedCallbackData) other;
        return Intrinsics.areEqual(this.url, rewardedCallbackData.url) && Intrinsics.areEqual(this.method, rewardedCallbackData.method) && this.maxRetries == rewardedCallbackData.maxRetries && Intrinsics.areEqual(this.body, rewardedCallbackData.body);
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((this.url.hashCode() * 31) + this.method.hashCode()) * 31) + Integer.hashCode(this.maxRetries)) * 31) + this.body.hashCode();
    }

    @NotNull
    public String toString() {
        return "RewardedCallbackData(url=" + this.url + ", method=" + this.method + ", maxRetries=" + this.maxRetries + ", body=" + this.body + ')';
    }

    public RewardedCallbackData(@NotNull String url, @NotNull String method, int i, @NotNull String body) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(body, "body");
        this.url = url;
        this.method = method;
        this.maxRetries = i;
        this.body = body;
    }

    public /* synthetic */ RewardedCallbackData(String str, String str2, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? 2 : i, str3);
    }
}
