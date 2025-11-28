package com.chartboost.heliumsdk.domain;

import android.util.Size;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0011HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0015\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003J}\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010-\u001a\u00020\u00112\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00062"}, d2 = {"Lcom/chartboost/heliumsdk/domain/PartnerAdLoadRequest;", "", "partnerId", "", "chartboostPlacement", "partnerPlacement", "size", "Landroid/util/Size;", "format", "Lcom/chartboost/heliumsdk/domain/AdFormat;", "adm", "identifier", "partnerSettings", "", "adInteractionListener", "Lcom/chartboost/heliumsdk/domain/AdInteractionListener;", "isAdaptiveBanner", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/util/Size;Lcom/chartboost/heliumsdk/domain/AdFormat;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/chartboost/heliumsdk/domain/AdInteractionListener;Z)V", "getAdInteractionListener", "()Lcom/chartboost/heliumsdk/domain/AdInteractionListener;", "getAdm", "()Ljava/lang/String;", "getChartboostPlacement", "getFormat", "()Lcom/chartboost/heliumsdk/domain/AdFormat;", "getIdentifier", "()Z", "getPartnerId", "getPartnerPlacement", "getPartnerSettings", "()Ljava/util/Map;", "getSize", "()Landroid/util/Size;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PartnerAdLoadRequest {

    @NotNull
    private final AdInteractionListener adInteractionListener;

    @Nullable
    private final String adm;

    @NotNull
    private final String chartboostPlacement;

    @NotNull
    private final AdFormat format;

    @NotNull
    private final String identifier;
    private final boolean isAdaptiveBanner;

    @NotNull
    private final String partnerId;

    @NotNull
    private final String partnerPlacement;

    @NotNull
    private final Map<String, String> partnerSettings;

    @Nullable
    private final Size size;

    public PartnerAdLoadRequest(@NotNull String partnerId, @NotNull String chartboostPlacement, @NotNull String partnerPlacement, @Nullable Size size, @NotNull AdFormat format, @Nullable String str, @NotNull String identifier, @NotNull Map<String, String> partnerSettings, @NotNull AdInteractionListener adInteractionListener, boolean z) {
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        Intrinsics.checkNotNullParameter(chartboostPlacement, "chartboostPlacement");
        Intrinsics.checkNotNullParameter(partnerPlacement, "partnerPlacement");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(partnerSettings, "partnerSettings");
        Intrinsics.checkNotNullParameter(adInteractionListener, "adInteractionListener");
        this.partnerId = partnerId;
        this.chartboostPlacement = chartboostPlacement;
        this.partnerPlacement = partnerPlacement;
        this.size = size;
        this.format = format;
        this.adm = str;
        this.identifier = identifier;
        this.partnerSettings = partnerSettings;
        this.adInteractionListener = adInteractionListener;
        this.isAdaptiveBanner = z;
    }

    public static /* synthetic */ PartnerAdLoadRequest copy$default(PartnerAdLoadRequest partnerAdLoadRequest, String str, String str2, String str3, Size size, AdFormat adFormat, String str4, String str5, Map map, AdInteractionListener adInteractionListener, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = partnerAdLoadRequest.partnerId;
        }
        if ((i & 2) != 0) {
            str2 = partnerAdLoadRequest.chartboostPlacement;
        }
        if ((i & 4) != 0) {
            str3 = partnerAdLoadRequest.partnerPlacement;
        }
        if ((i & 8) != 0) {
            size = partnerAdLoadRequest.size;
        }
        if ((i & 16) != 0) {
            adFormat = partnerAdLoadRequest.format;
        }
        if ((i & 32) != 0) {
            str4 = partnerAdLoadRequest.adm;
        }
        if ((i & 64) != 0) {
            str5 = partnerAdLoadRequest.identifier;
        }
        if ((i & 128) != 0) {
            map = partnerAdLoadRequest.partnerSettings;
        }
        if ((i & 256) != 0) {
            adInteractionListener = partnerAdLoadRequest.adInteractionListener;
        }
        if ((i & 512) != 0) {
            z = partnerAdLoadRequest.isAdaptiveBanner;
        }
        AdInteractionListener adInteractionListener2 = adInteractionListener;
        boolean z2 = z;
        String str6 = str5;
        Map map2 = map;
        AdFormat adFormat2 = adFormat;
        String str7 = str4;
        return partnerAdLoadRequest.copy(str, str2, str3, size, adFormat2, str7, str6, map2, adInteractionListener2, z2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPartnerId() {
        return this.partnerId;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsAdaptiveBanner() {
        return this.isAdaptiveBanner;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getChartboostPlacement() {
        return this.chartboostPlacement;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPartnerPlacement() {
        return this.partnerPlacement;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Size getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final AdFormat getFormat() {
        return this.format;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getAdm() {
        return this.adm;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    @NotNull
    public final Map<String, String> component8() {
        return this.partnerSettings;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final AdInteractionListener getAdInteractionListener() {
        return this.adInteractionListener;
    }

    @NotNull
    public final PartnerAdLoadRequest copy(@NotNull String partnerId, @NotNull String chartboostPlacement, @NotNull String partnerPlacement, @Nullable Size size, @NotNull AdFormat format, @Nullable String adm, @NotNull String identifier, @NotNull Map<String, String> partnerSettings, @NotNull AdInteractionListener adInteractionListener, boolean isAdaptiveBanner) {
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        Intrinsics.checkNotNullParameter(chartboostPlacement, "chartboostPlacement");
        Intrinsics.checkNotNullParameter(partnerPlacement, "partnerPlacement");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(partnerSettings, "partnerSettings");
        Intrinsics.checkNotNullParameter(adInteractionListener, "adInteractionListener");
        return new PartnerAdLoadRequest(partnerId, chartboostPlacement, partnerPlacement, size, format, adm, identifier, partnerSettings, adInteractionListener, isAdaptiveBanner);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerAdLoadRequest)) {
            return false;
        }
        PartnerAdLoadRequest partnerAdLoadRequest = (PartnerAdLoadRequest) other;
        return Intrinsics.areEqual(this.partnerId, partnerAdLoadRequest.partnerId) && Intrinsics.areEqual(this.chartboostPlacement, partnerAdLoadRequest.chartboostPlacement) && Intrinsics.areEqual(this.partnerPlacement, partnerAdLoadRequest.partnerPlacement) && Intrinsics.areEqual(this.size, partnerAdLoadRequest.size) && this.format == partnerAdLoadRequest.format && Intrinsics.areEqual(this.adm, partnerAdLoadRequest.adm) && Intrinsics.areEqual(this.identifier, partnerAdLoadRequest.identifier) && Intrinsics.areEqual(this.partnerSettings, partnerAdLoadRequest.partnerSettings) && Intrinsics.areEqual(this.adInteractionListener, partnerAdLoadRequest.adInteractionListener) && this.isAdaptiveBanner == partnerAdLoadRequest.isAdaptiveBanner;
    }

    @NotNull
    public final AdInteractionListener getAdInteractionListener() {
        return this.adInteractionListener;
    }

    @Nullable
    public final String getAdm() {
        return this.adm;
    }

    @NotNull
    public final String getChartboostPlacement() {
        return this.chartboostPlacement;
    }

    @NotNull
    public final AdFormat getFormat() {
        return this.format;
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }

    @NotNull
    public final String getPartnerId() {
        return this.partnerId;
    }

    @NotNull
    public final String getPartnerPlacement() {
        return this.partnerPlacement;
    }

    @NotNull
    public final Map<String, String> getPartnerSettings() {
        return this.partnerSettings;
    }

    @Nullable
    public final Size getSize() {
        return this.size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((this.partnerId.hashCode() * 31) + this.chartboostPlacement.hashCode()) * 31) + this.partnerPlacement.hashCode()) * 31;
        Size size = this.size;
        int iHashCode2 = (((iHashCode + (size == null ? 0 : size.hashCode())) * 31) + this.format.hashCode()) * 31;
        String str = this.adm;
        int iHashCode3 = (((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.identifier.hashCode()) * 31) + this.partnerSettings.hashCode()) * 31) + this.adInteractionListener.hashCode()) * 31;
        boolean z = this.isAdaptiveBanner;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode3 + i;
    }

    public final boolean isAdaptiveBanner() {
        return this.isAdaptiveBanner;
    }

    @NotNull
    public String toString() {
        return "PartnerAdLoadRequest(partnerId=" + this.partnerId + ", chartboostPlacement=" + this.chartboostPlacement + ", partnerPlacement=" + this.partnerPlacement + ", size=" + this.size + ", format=" + this.format + ", adm=" + this.adm + ", identifier=" + this.identifier + ", partnerSettings=" + this.partnerSettings + ", adInteractionListener=" + this.adInteractionListener + ", isAdaptiveBanner=" + this.isAdaptiveBanner + ')';
    }

    public /* synthetic */ PartnerAdLoadRequest(String str, String str2, String str3, Size size, AdFormat adFormat, String str4, String str5, Map map, AdInteractionListener adInteractionListener, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, size, adFormat, str4, str5, map, adInteractionListener, (i & 512) != 0 ? false : z);
    }
}
