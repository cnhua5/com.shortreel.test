package com.chartboost.heliumsdk.domain;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/chartboost/heliumsdk/domain/AdapterInfo;", "", HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, "", "adapterVersion", "partnerId", "partnerDisplayName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdapterVersion", "()Ljava/lang/String;", "getPartnerDisplayName", "getPartnerId", "getPartnerVersion", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AdapterInfo {

    @NotNull
    private final String adapterVersion;

    @NotNull
    private final String partnerDisplayName;

    @NotNull
    private final String partnerId;

    @NotNull
    private final String partnerVersion;

    public AdapterInfo(@NotNull String partnerVersion, @NotNull String adapterVersion, @NotNull String partnerId, @NotNull String partnerDisplayName) {
        Intrinsics.checkNotNullParameter(partnerVersion, "partnerVersion");
        Intrinsics.checkNotNullParameter(adapterVersion, "adapterVersion");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        Intrinsics.checkNotNullParameter(partnerDisplayName, "partnerDisplayName");
        this.partnerVersion = partnerVersion;
        this.adapterVersion = adapterVersion;
        this.partnerId = partnerId;
        this.partnerDisplayName = partnerDisplayName;
    }

    public static /* synthetic */ AdapterInfo copy$default(AdapterInfo adapterInfo, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = adapterInfo.partnerVersion;
        }
        if ((i & 2) != 0) {
            str2 = adapterInfo.adapterVersion;
        }
        if ((i & 4) != 0) {
            str3 = adapterInfo.partnerId;
        }
        if ((i & 8) != 0) {
            str4 = adapterInfo.partnerDisplayName;
        }
        return adapterInfo.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPartnerVersion() {
        return this.partnerVersion;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getAdapterVersion() {
        return this.adapterVersion;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPartnerId() {
        return this.partnerId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getPartnerDisplayName() {
        return this.partnerDisplayName;
    }

    @NotNull
    public final AdapterInfo copy(@NotNull String partnerVersion, @NotNull String adapterVersion, @NotNull String partnerId, @NotNull String partnerDisplayName) {
        Intrinsics.checkNotNullParameter(partnerVersion, "partnerVersion");
        Intrinsics.checkNotNullParameter(adapterVersion, "adapterVersion");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        Intrinsics.checkNotNullParameter(partnerDisplayName, "partnerDisplayName");
        return new AdapterInfo(partnerVersion, adapterVersion, partnerId, partnerDisplayName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdapterInfo)) {
            return false;
        }
        AdapterInfo adapterInfo = (AdapterInfo) other;
        return Intrinsics.areEqual(this.partnerVersion, adapterInfo.partnerVersion) && Intrinsics.areEqual(this.adapterVersion, adapterInfo.adapterVersion) && Intrinsics.areEqual(this.partnerId, adapterInfo.partnerId) && Intrinsics.areEqual(this.partnerDisplayName, adapterInfo.partnerDisplayName);
    }

    @NotNull
    public final String getAdapterVersion() {
        return this.adapterVersion;
    }

    @NotNull
    public final String getPartnerDisplayName() {
        return this.partnerDisplayName;
    }

    @NotNull
    public final String getPartnerId() {
        return this.partnerId;
    }

    @NotNull
    public final String getPartnerVersion() {
        return this.partnerVersion;
    }

    public int hashCode() {
        return (((((this.partnerVersion.hashCode() * 31) + this.adapterVersion.hashCode()) * 31) + this.partnerId.hashCode()) * 31) + this.partnerDisplayName.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdapterInfo(partnerVersion=" + this.partnerVersion + ", adapterVersion=" + this.adapterVersion + ", partnerId=" + this.partnerId + ", partnerDisplayName=" + this.partnerDisplayName + ')';
    }
}
