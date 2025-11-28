package com.chartboost.sdk.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0015\u001a\u00020\t\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b \u0010!J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001a\u0010\u001e¨\u0006\""}, d2 = {"Lcom/chartboost/sdk/impl/z6;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/chartboost/sdk/impl/y0;", "a", "Lcom/chartboost/sdk/impl/y0;", "()Lcom/chartboost/sdk/impl/y0;", "appRequest", "b", "Z", "e", "()Z", "isCacheRequest", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "bannerHeight", "d", "bannerWidth", "Lcom/chartboost/sdk/impl/b0;", "Lcom/chartboost/sdk/impl/b0;", "()Lcom/chartboost/sdk/impl/b0;", "interceptor", "<init>", "(Lcom/chartboost/sdk/impl/y0;ZLjava/lang/Integer;Ljava/lang/Integer;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.z6, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class LoadParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AppRequest appRequest;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isCacheRequest;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer bannerHeight;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer bannerWidth;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final b0 interceptor;

    public LoadParams(@NotNull AppRequest appRequest, boolean z, @Nullable Integer num, @Nullable Integer num2) {
        Intrinsics.checkNotNullParameter(appRequest, "appRequest");
        this.appRequest = appRequest;
        this.isCacheRequest = z;
        this.bannerHeight = num;
        this.bannerWidth = num2;
        this.interceptor = new b0();
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AppRequest getAppRequest() {
        return this.appRequest;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getBannerHeight() {
        return this.bannerHeight;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Integer getBannerWidth() {
        return this.bannerWidth;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final b0 getInterceptor() {
        return this.interceptor;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsCacheRequest() {
        return this.isCacheRequest;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadParams)) {
            return false;
        }
        LoadParams loadParams = (LoadParams) other;
        return Intrinsics.areEqual(this.appRequest, loadParams.appRequest) && this.isCacheRequest == loadParams.isCacheRequest && Intrinsics.areEqual(this.bannerHeight, loadParams.bannerHeight) && Intrinsics.areEqual(this.bannerWidth, loadParams.bannerWidth);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = this.appRequest.hashCode() * 31;
        boolean z = this.isCacheRequest;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        Integer num = this.bannerHeight;
        int iHashCode2 = (i2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.bannerWidth;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoadParams(appRequest=" + this.appRequest + ", isCacheRequest=" + this.isCacheRequest + ", bannerHeight=" + this.bannerHeight + ", bannerWidth=" + this.bannerWidth + ')';
    }
}
