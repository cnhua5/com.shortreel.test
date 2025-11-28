package com.chartboost.heliumsdk.domain;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\u0004R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\u0004R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006'"}, d2 = {"Lcom/chartboost/heliumsdk/domain/CachedAd;", "", "auctionId", "", "(Ljava/lang/String;)V", "getAuctionId", "()Ljava/lang/String;", "customData", "getCustomData", "setCustomData", "ilrdJson", "Lkotlinx/serialization/json/JsonObject;", "getIlrdJson", "()Lkotlinx/serialization/json/JsonObject;", "setIlrdJson", "(Lkotlinx/serialization/json/JsonObject;)V", "loadId", "getLoadId", "setLoadId", "partnerAd", "Lcom/chartboost/heliumsdk/domain/PartnerAd;", "getPartnerAd", "()Lcom/chartboost/heliumsdk/domain/PartnerAd;", "setPartnerAd", "(Lcom/chartboost/heliumsdk/domain/PartnerAd;)V", "winningBidInfo", "", "getWinningBidInfo", "()Ljava/util/Map;", "setWinningBidInfo", "(Ljava/util/Map;)V", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CachedAd {

    @NotNull
    private final String auctionId;

    @NotNull
    private String customData;

    @Nullable
    private JsonObject ilrdJson;

    @NotNull
    private String loadId;

    @Nullable
    private PartnerAd partnerAd;

    @NotNull
    private Map<String, String> winningBidInfo;

    public CachedAd(@NotNull String auctionId) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        this.auctionId = auctionId;
        this.loadId = "";
        this.customData = "";
        this.winningBidInfo = MapsKt.emptyMap();
    }

    public static /* synthetic */ CachedAd copy$default(CachedAd cachedAd, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cachedAd.auctionId;
        }
        return cachedAd.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    public final CachedAd copy(@NotNull String auctionId) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        return new CachedAd(auctionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CachedAd) && Intrinsics.areEqual(this.auctionId, ((CachedAd) other).auctionId);
    }

    @NotNull
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    public final String getCustomData() {
        return this.customData;
    }

    @Nullable
    public final JsonObject getIlrdJson() {
        return this.ilrdJson;
    }

    @NotNull
    public final String getLoadId() {
        return this.loadId;
    }

    @Nullable
    public final PartnerAd getPartnerAd() {
        return this.partnerAd;
    }

    @NotNull
    public final Map<String, String> getWinningBidInfo() {
        return this.winningBidInfo;
    }

    public int hashCode() {
        return this.auctionId.hashCode();
    }

    public final void setCustomData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.customData = str;
    }

    public final void setIlrdJson(@Nullable JsonObject jsonObject) {
        this.ilrdJson = jsonObject;
    }

    public final void setLoadId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadId = str;
    }

    public final void setPartnerAd(@Nullable PartnerAd partnerAd) {
        this.partnerAd = partnerAd;
    }

    public final void setWinningBidInfo(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.winningBidInfo = map;
    }

    @NotNull
    public String toString() {
        return "CachedAd(auctionId=" + this.auctionId + ')';
    }
}
