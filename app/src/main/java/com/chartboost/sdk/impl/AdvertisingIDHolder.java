package com.chartboost.sdk.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\r\u0010\u0004¨\u0006\u0016"}, d2 = {"Lcom/chartboost/sdk/impl/r0;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/chartboost/sdk/impl/qa;", "a", "Lcom/chartboost/sdk/impl/qa;", "b", "()Lcom/chartboost/sdk/impl/qa;", "advertisingIDState", "Ljava/lang/String;", "advertisingID", "<init>", "(Lcom/chartboost/sdk/impl/qa;Ljava/lang/String;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.r0, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class AdvertisingIDHolder {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final qa advertisingIDState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String advertisingID;

    public AdvertisingIDHolder(@NotNull qa advertisingIDState, @Nullable String str) {
        Intrinsics.checkNotNullParameter(advertisingIDState, "advertisingIDState");
        this.advertisingIDState = advertisingIDState;
        this.advertisingID = str;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getAdvertisingID() {
        return this.advertisingID;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final qa getAdvertisingIDState() {
        return this.advertisingIDState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvertisingIDHolder)) {
            return false;
        }
        AdvertisingIDHolder advertisingIDHolder = (AdvertisingIDHolder) other;
        return this.advertisingIDState == advertisingIDHolder.advertisingIDState && Intrinsics.areEqual(this.advertisingID, advertisingIDHolder.advertisingID);
    }

    public int hashCode() {
        int iHashCode = this.advertisingIDState.hashCode() * 31;
        String str = this.advertisingID;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "AdvertisingIDHolder(advertisingIDState=" + this.advertisingIDState + ", advertisingID=" + this.advertisingID + ')';
    }
}
