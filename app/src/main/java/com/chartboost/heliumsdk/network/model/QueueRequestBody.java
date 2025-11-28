package com.chartboost.heliumsdk.network.model;

import com.chartboost.heliumsdk.HeliumSdk;
import com.thinkup.expressad.videocommon.oo.m;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B]\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rB;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÂ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010\u001b\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÂ\u0003JL\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001J!\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+HÇ\u0001R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\n\n\u0002\u0010\u0011\u0012\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0014\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0015\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0016\u0010\u0010¨\u0006."}, d2 = {"Lcom/chartboost/heliumsdk/network/model/QueueRequestBody;", "", "seen1", "", m.ooo, "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME, "actualMaxQueueSize", "queueCapacity", "currentQueueDepth", "queueId", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IILjava/lang/String;)V", "getActualMaxQueueSize$annotations", "()V", "Ljava/lang/Integer;", "getAppId$annotations", "getCurrentQueueDepth$annotations", "getPlacementName$annotations", "getQueueCapacity$annotations", "getQueueId$annotations", "component1", "component2", "component3", "()Ljava/lang/Integer;", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IILjava/lang/String;)Lcom/chartboost/heliumsdk/network/model/QueueRequestBody;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class QueueRequestBody {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final Integer actualMaxQueueSize;

    @NotNull
    private final String appId;
    private final int currentQueueDepth;

    @NotNull
    private final String placementName;
    private final int queueCapacity;

    @NotNull
    private final String queueId;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/chartboost/heliumsdk/network/model/QueueRequestBody$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/chartboost/heliumsdk/network/model/QueueRequestBody;", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<QueueRequestBody> serializer() {
            return QueueRequestBody$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ QueueRequestBody(int i, @SerialName("app_id") String str, @SerialName("placement_name") String str2, @SerialName("actual_max_queue_size") Integer num, @SerialName("queue_capacity") int i2, @SerialName("current_queue_depth") int i3, @SerialName("queue_id") String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (58 != (i & 58)) {
            PluginExceptionsKt.throwMissingFieldException(i, 58, QueueRequestBody$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0 && (str = HeliumSdk.INSTANCE.getAppId()) == null) {
            str = "";
        }
        this.appId = str;
        this.placementName = str2;
        if ((i & 4) == 0) {
            this.actualMaxQueueSize = null;
        } else {
            this.actualMaxQueueSize = num;
        }
        this.queueCapacity = i2;
        this.currentQueueDepth = i3;
        this.queueId = str3;
    }

    /* renamed from: component1, reason: from getter */
    private final String getAppId() {
        return this.appId;
    }

    /* renamed from: component2, reason: from getter */
    private final String getPlacementName() {
        return this.placementName;
    }

    /* renamed from: component3, reason: from getter */
    private final Integer getActualMaxQueueSize() {
        return this.actualMaxQueueSize;
    }

    /* renamed from: component4, reason: from getter */
    private final int getQueueCapacity() {
        return this.queueCapacity;
    }

    /* renamed from: component5, reason: from getter */
    private final int getCurrentQueueDepth() {
        return this.currentQueueDepth;
    }

    /* renamed from: component6, reason: from getter */
    private final String getQueueId() {
        return this.queueId;
    }

    public static /* synthetic */ QueueRequestBody copy$default(QueueRequestBody queueRequestBody, String str, String str2, Integer num, int i, int i2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = queueRequestBody.appId;
        }
        if ((i3 & 2) != 0) {
            str2 = queueRequestBody.placementName;
        }
        if ((i3 & 4) != 0) {
            num = queueRequestBody.actualMaxQueueSize;
        }
        if ((i3 & 8) != 0) {
            i = queueRequestBody.queueCapacity;
        }
        if ((i3 & 16) != 0) {
            i2 = queueRequestBody.currentQueueDepth;
        }
        if ((i3 & 32) != 0) {
            str3 = queueRequestBody.queueId;
        }
        int i4 = i2;
        String str4 = str3;
        return queueRequestBody.copy(str, str2, num, i, i4, str4);
    }

    @SerialName("actual_max_queue_size")
    private static /* synthetic */ void getActualMaxQueueSize$annotations() {
    }

    @SerialName("app_id")
    private static /* synthetic */ void getAppId$annotations() {
    }

    @SerialName("current_queue_depth")
    private static /* synthetic */ void getCurrentQueueDepth$annotations() {
    }

    @SerialName("placement_name")
    private static /* synthetic */ void getPlacementName$annotations() {
    }

    @SerialName("queue_capacity")
    private static /* synthetic */ void getQueueCapacity$annotations() {
    }

    @SerialName("queue_id")
    private static /* synthetic */ void getQueueId$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void write$Self(@org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.network.model.QueueRequestBody r3, @org.jetbrains.annotations.NotNull kotlinx.serialization.encoding.CompositeEncoder r4, @org.jetbrains.annotations.NotNull kotlinx.serialization.descriptors.SerialDescriptor r5) {
        /*
            java.lang.String r0 = "self"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "output"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "serialDesc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 0
            boolean r1 = r4.shouldEncodeElementDefault(r5, r0)
            if (r1 == 0) goto L17
            goto L29
        L17:
            java.lang.String r1 = r3.appId
            com.chartboost.heliumsdk.HeliumSdk$Companion r2 = com.chartboost.heliumsdk.HeliumSdk.INSTANCE
            java.lang.String r2 = r2.getAppId()
            if (r2 != 0) goto L23
            java.lang.String r2 = ""
        L23:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L2e
        L29:
            java.lang.String r1 = r3.appId
            r4.encodeStringElement(r5, r0, r1)
        L2e:
            r0 = 1
            java.lang.String r1 = r3.placementName
            r4.encodeStringElement(r5, r0, r1)
            r0 = 2
            boolean r1 = r4.shouldEncodeElementDefault(r5, r0)
            if (r1 == 0) goto L3c
            goto L40
        L3c:
            java.lang.Integer r1 = r3.actualMaxQueueSize
            if (r1 == 0) goto L47
        L40:
            kotlinx.serialization.internal.IntSerializer r1 = kotlinx.serialization.internal.IntSerializer.INSTANCE
            java.lang.Integer r2 = r3.actualMaxQueueSize
            r4.encodeNullableSerializableElement(r5, r0, r1, r2)
        L47:
            r0 = 3
            int r1 = r3.queueCapacity
            r4.encodeIntElement(r5, r0, r1)
            r0 = 4
            int r1 = r3.currentQueueDepth
            r4.encodeIntElement(r5, r0, r1)
            r0 = 5
            java.lang.String r3 = r3.queueId
            r4.encodeStringElement(r5, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.network.model.QueueRequestBody.write$Self(com.chartboost.heliumsdk.network.model.QueueRequestBody, kotlinx.serialization.encoding.CompositeEncoder, kotlinx.serialization.descriptors.SerialDescriptor):void");
    }

    @NotNull
    public final QueueRequestBody copy(@NotNull String appId, @NotNull String placementName, @Nullable Integer actualMaxQueueSize, int queueCapacity, int currentQueueDepth, @NotNull String queueId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(queueId, "queueId");
        return new QueueRequestBody(appId, placementName, actualMaxQueueSize, queueCapacity, currentQueueDepth, queueId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueueRequestBody)) {
            return false;
        }
        QueueRequestBody queueRequestBody = (QueueRequestBody) other;
        return Intrinsics.areEqual(this.appId, queueRequestBody.appId) && Intrinsics.areEqual(this.placementName, queueRequestBody.placementName) && Intrinsics.areEqual(this.actualMaxQueueSize, queueRequestBody.actualMaxQueueSize) && this.queueCapacity == queueRequestBody.queueCapacity && this.currentQueueDepth == queueRequestBody.currentQueueDepth && Intrinsics.areEqual(this.queueId, queueRequestBody.queueId);
    }

    public int hashCode() {
        int iHashCode = ((this.appId.hashCode() * 31) + this.placementName.hashCode()) * 31;
        Integer num = this.actualMaxQueueSize;
        return ((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.queueCapacity)) * 31) + Integer.hashCode(this.currentQueueDepth)) * 31) + this.queueId.hashCode();
    }

    @NotNull
    public String toString() {
        return "QueueRequestBody(appId=" + this.appId + ", placementName=" + this.placementName + ", actualMaxQueueSize=" + this.actualMaxQueueSize + ", queueCapacity=" + this.queueCapacity + ", currentQueueDepth=" + this.currentQueueDepth + ", queueId=" + this.queueId + ')';
    }

    public QueueRequestBody(@NotNull String appId, @NotNull String placementName, @Nullable Integer num, int i, int i2, @NotNull String queueId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(queueId, "queueId");
        this.appId = appId;
        this.placementName = placementName;
        this.actualMaxQueueSize = num;
        this.queueCapacity = i;
        this.currentQueueDepth = i2;
        this.queueId = queueId;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ QueueRequestBody(String str, String str2, Integer num, int i, int i2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != 0 && (str = HeliumSdk.INSTANCE.getAppId()) == null) {
            str = "";
        }
        this(str, str2, (i3 & 4) != 0 ? null : num, i, i2, str3);
    }
}
