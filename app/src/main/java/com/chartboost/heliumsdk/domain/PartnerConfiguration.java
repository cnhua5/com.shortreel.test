package com.chartboost.heliumsdk.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/chartboost/heliumsdk/domain/PartnerConfiguration;", "", "credentials", "Lkotlinx/serialization/json/JsonObject;", "(Lkotlinx/serialization/json/JsonObject;)V", "getCredentials", "()Lkotlinx/serialization/json/JsonObject;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPartnerConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerConfiguration.kt\ncom/chartboost/heliumsdk/domain/PartnerConfiguration\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,14:1\n28#2,4:15\n*S KotlinDebug\n*F\n+ 1 PartnerConfiguration.kt\ncom/chartboost/heliumsdk/domain/PartnerConfiguration\n*L\n13#1:15,4\n*E\n"})
/* loaded from: classes4.dex */
public final /* data */ class PartnerConfiguration {

    @NotNull
    private final JsonObject credentials;

    public PartnerConfiguration() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PartnerConfiguration copy$default(PartnerConfiguration partnerConfiguration, JsonObject jsonObject, int i, Object obj) {
        if ((i & 1) != 0) {
            jsonObject = partnerConfiguration.credentials;
        }
        return partnerConfiguration.copy(jsonObject);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final JsonObject getCredentials() {
        return this.credentials;
    }

    @NotNull
    public final PartnerConfiguration copy(@NotNull JsonObject credentials) {
        Intrinsics.checkNotNullParameter(credentials, "credentials");
        return new PartnerConfiguration(credentials);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PartnerConfiguration) && Intrinsics.areEqual(this.credentials, ((PartnerConfiguration) other).credentials);
    }

    @NotNull
    public final JsonObject getCredentials() {
        return this.credentials;
    }

    public int hashCode() {
        return this.credentials.hashCode();
    }

    @NotNull
    public String toString() {
        return "PartnerConfiguration(credentials=" + this.credentials + ')';
    }

    public PartnerConfiguration(@NotNull JsonObject credentials) {
        Intrinsics.checkNotNullParameter(credentials, "credentials");
        this.credentials = credentials;
    }

    public /* synthetic */ PartnerConfiguration(JsonObject jsonObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new JsonObjectBuilder().build() : jsonObject);
    }
}
