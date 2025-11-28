package com.chartboost.sdk.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u0004R\u0017\u0010\u001c\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u001f"}, d2 = {"Lcom/chartboost/sdk/impl/o;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/chartboost/sdk/impl/u;", "a", "Lcom/chartboost/sdk/impl/u;", "()Lcom/chartboost/sdk/impl/u;", "adType", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "height", "c", "e", "width", "d", "Ljava/lang/String;", "location", "I", "impDepth", "<init>", "(Lcom/chartboost/sdk/impl/u;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;I)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.o, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class AdParameters {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final u adType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer height;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer width;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String location;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int impDepth;

    public AdParameters(@NotNull u adType, @Nullable Integer num, @Nullable Integer num2, @Nullable String str, int i) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        this.adType = adType;
        this.height = num;
        this.width = num2;
        this.location = str;
        this.impDepth = i;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final u getAdType() {
        return this.adType;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    /* renamed from: c, reason: from getter */
    public final int getImpDepth() {
        return this.impDepth;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdParameters)) {
            return false;
        }
        AdParameters adParameters = (AdParameters) other;
        return Intrinsics.areEqual(this.adType, adParameters.adType) && Intrinsics.areEqual(this.height, adParameters.height) && Intrinsics.areEqual(this.width, adParameters.width) && Intrinsics.areEqual(this.location, adParameters.location) && this.impDepth == adParameters.impDepth;
    }

    public int hashCode() {
        int iHashCode = this.adType.hashCode() * 31;
        Integer num = this.height;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.width;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.location;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + Integer.hashCode(this.impDepth);
    }

    @NotNull
    public String toString() {
        return "AdParameters(adType=" + this.adType + ", height=" + this.height + ", width=" + this.width + ", location=" + this.location + ", impDepth=" + this.impDepth + ')';
    }
}
