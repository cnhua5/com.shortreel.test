package com.chartboost.sdk.impl;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\fB[\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b#\u0010$J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\f\u0010\u0004R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u0004R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001b\u0010\u0004R\u0019\u0010!\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0013\u0010 R\u0016\u0010\"\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0004¨\u0006%"}, d2 = {"Lcom/chartboost/sdk/impl/da;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "location", "b", "d", "adType", "c", "adImpressionId", "adCreativeId", "getAdCreativeType", "adCreativeType", "f", "getAdMarkup", LegacyLoadUseCase.KEY_AD_MARKUP, "g", "templateUrl", "Lcom/chartboost/sdk/impl/da$a;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/chartboost/sdk/impl/da$a;", "()Lcom/chartboost/sdk/impl/da$a;", "adSize", "shortImpressionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/chartboost/sdk/impl/da$a;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final /* data */ class da {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String location;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String adType;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final String adImpressionId;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String adCreativeId;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String adCreativeType;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String com.unity3d.ads.core.domain.LegacyLoadUseCase.KEY_AD_MARKUP java.lang.String;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String templateUrl;

    /* renamed from: h */
    @Nullable
    public final AdSize adSize;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\u0010\u000f\u001a\u00060\u0005j\u0002`\f\u0012\n\u0010\u0011\u001a\u00060\u0005j\u0002`\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u000f\u001a\u00060\u0005j\u0002`\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u0007R\u001b\u0010\u0011\u001a\u00060\u0005j\u0002`\f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/chartboost/sdk/impl/da$a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/chartboost/sdk/tracking/Pixels;", "a", "I", "height", "b", "width", "<init>", "(II)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
    /* renamed from: com.chartboost.sdk.impl.da$a, reason: from toString */
    public static final /* data */ class AdSize {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int height;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int width;

        public AdSize(int i, int i2) {
            this.height = i;
            this.width = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* renamed from: b, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdSize)) {
                return false;
            }
            AdSize adSize = (AdSize) other;
            return this.height == adSize.height && this.width == adSize.width;
        }

        public int hashCode() {
            return (Integer.hashCode(this.height) * 31) + Integer.hashCode(this.width);
        }

        @NotNull
        public String toString() {
            return "AdSize(height=" + this.height + ", width=" + this.width + ')';
        }
    }

    public da() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAdCreativeId() {
        return this.adCreativeId;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getAdImpressionId() {
        return this.adImpressionId;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final AdSize getAdSize() {
        return this.adSize;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getAdType() {
        return this.adType;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof da)) {
            return false;
        }
        da daVar = (da) other;
        return Intrinsics.areEqual(this.location, daVar.location) && Intrinsics.areEqual(this.adType, daVar.adType) && Intrinsics.areEqual(this.adImpressionId, daVar.adImpressionId) && Intrinsics.areEqual(this.adCreativeId, daVar.adCreativeId) && Intrinsics.areEqual(this.adCreativeType, daVar.adCreativeType) && Intrinsics.areEqual(this.com.unity3d.ads.core.domain.LegacyLoadUseCase.KEY_AD_MARKUP java.lang.String, daVar.com.unity3d.ads.core.domain.LegacyLoadUseCase.KEY_AD_MARKUP java.lang.String) && Intrinsics.areEqual(this.templateUrl, daVar.templateUrl) && Intrinsics.areEqual(this.adSize, daVar.adSize);
    }

    public final String f() {
        String str = this.adImpressionId;
        if (str == null) {
            return null;
        }
        String strSubstring = str.substring(0, RangesKt.coerceAtMost(str.length(), 20));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public int hashCode() {
        int iHashCode = ((this.location.hashCode() * 31) + this.adType.hashCode()) * 31;
        String str = this.adImpressionId;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.adCreativeId.hashCode()) * 31) + this.adCreativeType.hashCode()) * 31) + this.com.unity3d.ads.core.domain.LegacyLoadUseCase.KEY_AD_MARKUP java.lang.String.hashCode()) * 31) + this.templateUrl.hashCode()) * 31;
        AdSize adSize = this.adSize;
        return iHashCode2 + (adSize != null ? adSize.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TrackAd: location: " + this.location + " adType: " + this.adType + " adImpressionId: " + f() + " adCreativeId: " + this.adCreativeId + " adCreativeType: " + this.adCreativeType + " adMarkup: " + this.com.unity3d.ads.core.domain.LegacyLoadUseCase.KEY_AD_MARKUP java.lang.String + " templateUrl: " + this.templateUrl;
    }

    public da(@NotNull String location, @NotNull String adType, @Nullable String str, @NotNull String adCreativeId, @NotNull String adCreativeType, @NotNull String adMarkup, @NotNull String templateUrl, @Nullable AdSize adSize) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(adCreativeId, "adCreativeId");
        Intrinsics.checkNotNullParameter(adCreativeType, "adCreativeType");
        Intrinsics.checkNotNullParameter(adMarkup, "adMarkup");
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        this.location = location;
        this.adType = adType;
        this.adImpressionId = str;
        this.adCreativeId = adCreativeId;
        this.adCreativeType = adCreativeType;
        this.com.unity3d.ads.core.domain.LegacyLoadUseCase.KEY_AD_MARKUP java.lang.String = adMarkup;
        this.templateUrl = templateUrl;
        this.adSize = adSize;
    }

    public /* synthetic */ da(String str, String str2, String str3, String str4, String str5, String str6, String str7, AdSize adSize, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? null : adSize);
    }
}
