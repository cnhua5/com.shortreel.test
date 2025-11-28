package com.chartboost.sdk.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u0004¨\u0006\u0015"}, d2 = {"Lcom/chartboost/sdk/impl/e7;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "mediationName", "b", "libraryVersion", "adapterVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.e7, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class MediationBodyFields {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mediationName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String libraryVersion;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String adapterVersion;

    public MediationBodyFields(@NotNull String mediationName, @NotNull String libraryVersion, @NotNull String adapterVersion) {
        Intrinsics.checkNotNullParameter(mediationName, "mediationName");
        Intrinsics.checkNotNullParameter(libraryVersion, "libraryVersion");
        Intrinsics.checkNotNullParameter(adapterVersion, "adapterVersion");
        this.mediationName = mediationName;
        this.libraryVersion = libraryVersion;
        this.adapterVersion = adapterVersion;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAdapterVersion() {
        return this.adapterVersion;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLibraryVersion() {
        return this.libraryVersion;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMediationName() {
        return this.mediationName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediationBodyFields)) {
            return false;
        }
        MediationBodyFields mediationBodyFields = (MediationBodyFields) other;
        return Intrinsics.areEqual(this.mediationName, mediationBodyFields.mediationName) && Intrinsics.areEqual(this.libraryVersion, mediationBodyFields.libraryVersion) && Intrinsics.areEqual(this.adapterVersion, mediationBodyFields.adapterVersion);
    }

    public int hashCode() {
        return (((this.mediationName.hashCode() * 31) + this.libraryVersion.hashCode()) * 31) + this.adapterVersion.hashCode();
    }

    @NotNull
    public String toString() {
        return "MediationBodyFields(mediationName=" + this.mediationName + ", libraryVersion=" + this.libraryVersion + ", adapterVersion=" + this.adapterVersion + ')';
    }
}
