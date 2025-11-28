package com.chartboost.sdk.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0010\u0010\u000eR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0004R\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/chartboost/sdk/impl/v8;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "cellularConnectionType", "b", "connectionTypeFromActiveNetwork", "c", "Ljava/lang/String;", "detailedConnectionType", "Lcom/chartboost/sdk/impl/m7;", "d", "Lcom/chartboost/sdk/impl/m7;", "()Lcom/chartboost/sdk/impl/m7;", "openRTBConnectionType", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/chartboost/sdk/impl/m7;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.v8, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class ReachabilityBodyFields {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer cellularConnectionType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer connectionTypeFromActiveNetwork;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String detailedConnectionType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final m7 openRTBConnectionType;

    public ReachabilityBodyFields() {
        this(null, null, null, null, 15, null);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Integer getCellularConnectionType() {
        return this.cellularConnectionType;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getConnectionTypeFromActiveNetwork() {
        return this.connectionTypeFromActiveNetwork;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getDetailedConnectionType() {
        return this.detailedConnectionType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final m7 getOpenRTBConnectionType() {
        return this.openRTBConnectionType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReachabilityBodyFields)) {
            return false;
        }
        ReachabilityBodyFields reachabilityBodyFields = (ReachabilityBodyFields) other;
        return Intrinsics.areEqual(this.cellularConnectionType, reachabilityBodyFields.cellularConnectionType) && Intrinsics.areEqual(this.connectionTypeFromActiveNetwork, reachabilityBodyFields.connectionTypeFromActiveNetwork) && Intrinsics.areEqual(this.detailedConnectionType, reachabilityBodyFields.detailedConnectionType) && this.openRTBConnectionType == reachabilityBodyFields.openRTBConnectionType;
    }

    public int hashCode() {
        Integer num = this.cellularConnectionType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.connectionTypeFromActiveNetwork;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.detailedConnectionType;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.openRTBConnectionType.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReachabilityBodyFields(cellularConnectionType=" + this.cellularConnectionType + ", connectionTypeFromActiveNetwork=" + this.connectionTypeFromActiveNetwork + ", detailedConnectionType=" + this.detailedConnectionType + ", openRTBConnectionType=" + this.openRTBConnectionType + ')';
    }

    public ReachabilityBodyFields(@Nullable Integer num, @Nullable Integer num2, @Nullable String str, @NotNull m7 openRTBConnectionType) {
        Intrinsics.checkNotNullParameter(openRTBConnectionType, "openRTBConnectionType");
        this.cellularConnectionType = num;
        this.connectionTypeFromActiveNetwork = num2;
        this.detailedConnectionType = str;
        this.openRTBConnectionType = openRTBConnectionType;
    }

    public /* synthetic */ ReachabilityBodyFields(Integer num, Integer num2, String str, m7 m7Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? 0 : num2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? m7.UNKNOWN : m7Var);
    }
}
