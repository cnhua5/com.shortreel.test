package com.chartboost.sdk.impl;

import com.chartboost.sdk.Mediation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u000f\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/chartboost/sdk/impl/v9;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "adId", "b", "c", "location", "", "I", "e", "()I", "videoCached", "d", "adTypeName", "Lcom/chartboost/sdk/Mediation;", "Lcom/chartboost/sdk/Mediation;", "()Lcom/chartboost/sdk/Mediation;", "mediation", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/chartboost/sdk/Mediation;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class v9 {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final String adId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String location;

    /* renamed from: c, reason: from kotlin metadata */
    public final int videoCached;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String adTypeName;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final Mediation mediation;

    public v9(@Nullable String str, @NotNull String location, int i, @NotNull String adTypeName, @Nullable Mediation mediation) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(adTypeName, "adTypeName");
        this.adId = str;
        this.location = location;
        this.videoCached = i;
        this.adTypeName = adTypeName;
        this.mediation = mediation;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getAdId() {
        return this.adId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getAdTypeName() {
        return this.adTypeName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Mediation getMediation() {
        return this.mediation;
    }

    /* renamed from: e, reason: from getter */
    public final int getVideoCached() {
        return this.videoCached;
    }
}
