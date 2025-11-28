package com.chartboost.heliumsdk.domain;

import com.thinkup.core.express.m.o;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/chartboost/heliumsdk/domain/AdIdentifier;", "", "adType", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME, "", "(ILjava/lang/String;)V", "getAdType", "()I", "getPlacementName", "()Ljava/lang/String;", o.o, "getPlacementType", "equals", "", "other", "hashCode", "toString", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AdIdentifier {
    private final int adType;

    @NotNull
    private final String placementName;

    public AdIdentifier(int i, @NotNull String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        this.adType = i;
        this.placementName = placementName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.areEqual(AdIdentifier.class, other.getClass())) {
            return false;
        }
        AdIdentifier adIdentifier = (AdIdentifier) other;
        return adIdentifier.adType == this.adType && Intrinsics.areEqual(adIdentifier.placementName, this.placementName);
    }

    public final int getAdType() {
        return this.adType;
    }

    @NotNull
    public final String getPlacementName() {
        return this.placementName;
    }

    @NotNull
    public final String getPlacementType() {
        int i = this.adType;
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "unknown" : "adaptive_banner" : "rewarded_interstitial" : "banner" : Constants.PLACEMENT_TYPE_REWARDED : "interstitial";
    }

    public int hashCode() {
        return (this.adType + AbstractJsonLexerKt.COLON + this.placementName).hashCode();
    }

    @NotNull
    public String toString() {
        int i = this.adType;
        if (i == 0) {
            return this.placementName + " (Interstitial)";
        }
        if (i == 1) {
            return this.placementName + " (Rewarded)";
        }
        if (i == 2) {
            return this.placementName + " (Banner)";
        }
        if (i == 3) {
            return this.placementName + " (Rewarded Interstitial)";
        }
        if (i != 4) {
            return "";
        }
        return this.placementName + " (Adaptive Banner)";
    }
}
