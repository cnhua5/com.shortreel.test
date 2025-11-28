package com.chartboost.sdk.impl;

import com.google.android.gms.ads.OutOfContextTestingActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010$\u001a\u00020\t\u0012\b\b\u0002\u0010(\u001a\u00020\t¢\u0006\u0004\b)\u0010*J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0004R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0014\u0010\u0004\"\u0004\b\f\u0010\u0015R$\u0010\u001b\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0010\u0010\u0019\"\u0004\b\f\u0010\u001aR$\u0010!\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\f\u0010\u001f\"\u0004\b\f\u0010 R\"\u0010$\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b\f\u0010&R\"\u0010(\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010#\u001a\u0004\b\u001d\u0010%\"\u0004\b\u0010\u0010&¨\u0006+"}, d2 = {"Lcom/chartboost/sdk/impl/y0;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getId", "id", "b", "Ljava/lang/String;", "d", "location", "c", "(Ljava/lang/String;)V", "bidResponse", "Lcom/chartboost/sdk/impl/w;", "Lcom/chartboost/sdk/impl/w;", "()Lcom/chartboost/sdk/impl/w;", "(Lcom/chartboost/sdk/impl/w;)V", "bannerData", "Lcom/chartboost/sdk/impl/v;", "e", "Lcom/chartboost/sdk/impl/v;", "()Lcom/chartboost/sdk/impl/v;", "(Lcom/chartboost/sdk/impl/v;)V", OutOfContextTestingActivity.AD_UNIT_KEY, "f", "Z", "isTrackedCache", "()Z", "(Z)V", "g", "isTrackedShow", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/chartboost/sdk/impl/w;Lcom/chartboost/sdk/impl/v;ZZ)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.y0, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class AppRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String location;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public String bidResponse;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public AdUnitBannerData bannerData;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public AdUnit adUnit;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public boolean isTrackedCache;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public boolean isTrackedShow;

    public AppRequest(int i, @NotNull String location, @Nullable String str, @Nullable AdUnitBannerData adUnitBannerData, @Nullable AdUnit adUnit, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.id = i;
        this.location = location;
        this.bidResponse = str;
        this.bannerData = adUnitBannerData;
        this.adUnit = adUnit;
        this.isTrackedCache = z;
        this.isTrackedShow = z2;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final AdUnit getAdUnit() {
        return this.adUnit;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final AdUnitBannerData getBannerData() {
        return this.bannerData;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getBidResponse() {
        return this.bidResponse;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsTrackedShow() {
        return this.isTrackedShow;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppRequest)) {
            return false;
        }
        AppRequest appRequest = (AppRequest) other;
        return this.id == appRequest.id && Intrinsics.areEqual(this.location, appRequest.location) && Intrinsics.areEqual(this.bidResponse, appRequest.bidResponse) && Intrinsics.areEqual(this.bannerData, appRequest.bannerData) && Intrinsics.areEqual(this.adUnit, appRequest.adUnit) && this.isTrackedCache == appRequest.isTrackedCache && this.isTrackedShow == appRequest.isTrackedShow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.id) * 31) + this.location.hashCode()) * 31;
        String str = this.bidResponse;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AdUnitBannerData adUnitBannerData = this.bannerData;
        int iHashCode3 = (iHashCode2 + (adUnitBannerData == null ? 0 : adUnitBannerData.hashCode())) * 31;
        AdUnit adUnit = this.adUnit;
        int iHashCode4 = (iHashCode3 + (adUnit != null ? adUnit.hashCode() : 0)) * 31;
        boolean z = this.isTrackedCache;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode4 + i) * 31;
        boolean z2 = this.isTrackedShow;
        return i2 + (z2 ? 1 : z2 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "AppRequest(id=" + this.id + ", location=" + this.location + ", bidResponse=" + this.bidResponse + ", bannerData=" + this.bannerData + ", adUnit=" + this.adUnit + ", isTrackedCache=" + this.isTrackedCache + ", isTrackedShow=" + this.isTrackedShow + ')';
    }

    public final void a(@Nullable AdUnit adUnit) {
        this.adUnit = adUnit;
    }

    public final void b(boolean z) {
        this.isTrackedShow = z;
    }

    public final void a(@Nullable AdUnitBannerData adUnitBannerData) {
        this.bannerData = adUnitBannerData;
    }

    public final void a(@Nullable String str) {
        this.bidResponse = str;
    }

    public final void a(boolean z) {
        this.isTrackedCache = z;
    }

    public /* synthetic */ AppRequest(int i, String str, String str2, AdUnitBannerData adUnitBannerData, AdUnit adUnit, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, (i2 & 8) != 0 ? null : adUnitBannerData, (i2 & 16) != 0 ? null : adUnit, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? false : z2);
    }
}
