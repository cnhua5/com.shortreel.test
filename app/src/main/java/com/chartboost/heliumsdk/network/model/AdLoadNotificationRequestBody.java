package com.chartboost.heliumsdk.network.model;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'BU\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fB/\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\rJ\t\u0010\u0014\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÂ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÂ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J!\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%HÇ\u0001R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0013\u0010\u000f¨\u0006("}, d2 = {"Lcom/chartboost/heliumsdk/network/model/AdLoadNotificationRequestBody;", "", "seen1", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME, "", "adType", "loadId", "queueId", "status", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdType$annotations", "()V", "getLoadId$annotations", "getPlacementName$annotations", "getQueueId$annotations", "getStatus$annotations", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class AdLoadNotificationRequestBody {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String adType;

    @NotNull
    private final String loadId;

    @NotNull
    private final String placementName;

    @Nullable
    private final String queueId;

    @NotNull
    private final String status;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/chartboost/heliumsdk/network/model/AdLoadNotificationRequestBody$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/chartboost/heliumsdk/network/model/AdLoadNotificationRequestBody;", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<AdLoadNotificationRequestBody> serializer() {
            return AdLoadNotificationRequestBody$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ AdLoadNotificationRequestBody(int i, @SerialName("placement_name") String str, @SerialName("ad_type") String str2, @SerialName("load_id") String str3, @SerialName("queue_id") String str4, @SerialName("status") String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, AdLoadNotificationRequestBody$$serializer.INSTANCE.getDescriptor());
        }
        this.placementName = str;
        this.adType = str2;
        this.loadId = str3;
        this.queueId = str4;
        this.status = str5;
    }

    /* renamed from: component1, reason: from getter */
    private final String getPlacementName() {
        return this.placementName;
    }

    /* renamed from: component2, reason: from getter */
    private final String getAdType() {
        return this.adType;
    }

    /* renamed from: component3, reason: from getter */
    private final String getLoadId() {
        return this.loadId;
    }

    /* renamed from: component4, reason: from getter */
    private final String getQueueId() {
        return this.queueId;
    }

    /* renamed from: component5, reason: from getter */
    private final String getStatus() {
        return this.status;
    }

    public static /* synthetic */ AdLoadNotificationRequestBody copy$default(AdLoadNotificationRequestBody adLoadNotificationRequestBody, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = adLoadNotificationRequestBody.placementName;
        }
        if ((i & 2) != 0) {
            str2 = adLoadNotificationRequestBody.adType;
        }
        if ((i & 4) != 0) {
            str3 = adLoadNotificationRequestBody.loadId;
        }
        if ((i & 8) != 0) {
            str4 = adLoadNotificationRequestBody.queueId;
        }
        if ((i & 16) != 0) {
            str5 = adLoadNotificationRequestBody.status;
        }
        String str6 = str5;
        String str7 = str3;
        return adLoadNotificationRequestBody.copy(str, str2, str7, str4, str6);
    }

    @SerialName("ad_type")
    private static /* synthetic */ void getAdType$annotations() {
    }

    @SerialName("load_id")
    private static /* synthetic */ void getLoadId$annotations() {
    }

    @SerialName("placement_name")
    private static /* synthetic */ void getPlacementName$annotations() {
    }

    @SerialName("queue_id")
    private static /* synthetic */ void getQueueId$annotations() {
    }

    @SerialName("status")
    private static /* synthetic */ void getStatus$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull AdLoadNotificationRequestBody self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeStringElement(serialDesc, 0, self.placementName);
        output.encodeStringElement(serialDesc, 1, self.adType);
        output.encodeStringElement(serialDesc, 2, self.loadId);
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.queueId);
        output.encodeStringElement(serialDesc, 4, self.status);
    }

    @NotNull
    public final AdLoadNotificationRequestBody copy(@NotNull String placementName, @NotNull String adType, @NotNull String loadId, @Nullable String queueId, @NotNull String status) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(loadId, "loadId");
        Intrinsics.checkNotNullParameter(status, "status");
        return new AdLoadNotificationRequestBody(placementName, adType, loadId, queueId, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdLoadNotificationRequestBody)) {
            return false;
        }
        AdLoadNotificationRequestBody adLoadNotificationRequestBody = (AdLoadNotificationRequestBody) other;
        return Intrinsics.areEqual(this.placementName, adLoadNotificationRequestBody.placementName) && Intrinsics.areEqual(this.adType, adLoadNotificationRequestBody.adType) && Intrinsics.areEqual(this.loadId, adLoadNotificationRequestBody.loadId) && Intrinsics.areEqual(this.queueId, adLoadNotificationRequestBody.queueId) && Intrinsics.areEqual(this.status, adLoadNotificationRequestBody.status);
    }

    public int hashCode() {
        int iHashCode = ((((this.placementName.hashCode() * 31) + this.adType.hashCode()) * 31) + this.loadId.hashCode()) * 31;
        String str = this.queueId;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdLoadNotificationRequestBody(placementName=" + this.placementName + ", adType=" + this.adType + ", loadId=" + this.loadId + ", queueId=" + this.queueId + ", status=" + this.status + ')';
    }

    public AdLoadNotificationRequestBody(@NotNull String placementName, @NotNull String adType, @NotNull String loadId, @Nullable String str, @NotNull String status) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(loadId, "loadId");
        Intrinsics.checkNotNullParameter(status, "status");
        this.placementName = placementName;
        this.adType = adType;
        this.loadId = loadId;
        this.queueId = str;
        this.status = status;
    }
}
