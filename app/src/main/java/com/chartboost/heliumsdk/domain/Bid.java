package com.chartboost.heliumsdk.domain;

import com.chartboost.heliumsdk.ad.HeliumBannerAd;
import com.thinkup.core.o0.n0;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0011\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u0000H\u0096\u0002J\u0018\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010!2\u0006\u0010D\u001a\u00020'R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R-\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0019j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012R\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\b&\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0015R\u0011\u0010-\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0015R\u0011\u0010/\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0015R\u0011\u00101\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0015R\u0011\u00103\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0015R\u001d\u00105\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t06¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u00109\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0010R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010;\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=¨\u0006E"}, d2 = {"Lcom/chartboost/heliumsdk/domain/Bid;", "", "requestedSize", "Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerSize;", "adIdentifier", "Lcom/chartboost/heliumsdk/domain/AdIdentifier;", "bidResponse", "Lcom/chartboost/heliumsdk/domain/BidResponse;", "loadRequestId", "", "(Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerSize;Lcom/chartboost/heliumsdk/domain/AdIdentifier;Lcom/chartboost/heliumsdk/domain/BidResponse;Ljava/lang/String;)V", "getAdIdentifier", "()Lcom/chartboost/heliumsdk/domain/AdIdentifier;", "adRevenue", "", "getAdRevenue", "()D", "setAdRevenue", "(D)V", "adm", "getAdm", "()Ljava/lang/String;", "setAdm", "(Ljava/lang/String;)V", "bidInfo", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getBidInfo", "()Ljava/util/HashMap;", "cpmPrice", "getCpmPrice", "setCpmPrice", n0.o.mo, "Lkotlinx/serialization/json/JsonObject;", "getIlrd", "()Lkotlinx/serialization/json/JsonObject;", "setIlrd", "(Lkotlinx/serialization/json/JsonObject;)V", "isMediation", "", "()Z", "lineItemId", "getLineItemId", "setLineItemId", "getLoadRequestId", "lurl", "getLurl", "nurl", "getNurl", HandleInvocationsFromAdViewer.KEY_OM_PARTNER, "getPartnerName", "partnerPlacementName", "getPartnerPlacementName", "partnerSettings", "", "getPartnerSettings", "()Ljava/util/Map;", "price", "getPrice", "size", "getSize", "()Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerSize;", "compareTo", "", "other", "updateIlrd", "", "updatedIlrdJson", "overwriteExisting", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Bid.kt\ncom/chartboost/heliumsdk/domain/Bid\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,89:1\n28#2,3:90\n31#2:97\n1855#3,2:93\n1855#3,2:95\n*S KotlinDebug\n*F\n+ 1 Bid.kt\ncom/chartboost/heliumsdk/domain/Bid\n*L\n75#1:90,3\n75#1:97\n76#1:93,2\n79#1:95,2\n*E\n"})
/* loaded from: classes4.dex */
public final class Bid implements Comparable<Bid> {

    @NotNull
    private final AdIdentifier adIdentifier;
    private double adRevenue;

    @Nullable
    private String adm;

    @NotNull
    private final HashMap<String, String> bidInfo;

    @NotNull
    private final BidResponse bidResponse;
    private double cpmPrice;

    @Nullable
    private JsonObject ilrd;
    private final boolean isMediation;

    @Nullable
    private String lineItemId;

    @NotNull
    private final String loadRequestId;

    @NotNull
    private final String lurl;

    @NotNull
    private final String nurl;

    @NotNull
    private final String partnerName;

    @NotNull
    private final String partnerPlacementName;

    @NotNull
    private final Map<String, String> partnerSettings;
    private final double price;

    @Nullable
    private final HeliumBannerAd.HeliumBannerSize requestedSize;

    @Nullable
    private final HeliumBannerAd.HeliumBannerSize size;

    public Bid(@Nullable HeliumBannerAd.HeliumBannerSize heliumBannerSize, @NotNull AdIdentifier adIdentifier, @NotNull BidResponse bidResponse, @NotNull String loadRequestId) {
        BidInfoExt ext;
        JsonElement ilrd;
        String lurl;
        String nurl;
        Intrinsics.checkNotNullParameter(adIdentifier, "adIdentifier");
        Intrinsics.checkNotNullParameter(bidResponse, "bidResponse");
        Intrinsics.checkNotNullParameter(loadRequestId, "loadRequestId");
        this.requestedSize = heliumBannerSize;
        this.adIdentifier = adIdentifier;
        this.bidResponse = bidResponse;
        this.loadRequestId = loadRequestId;
        this.partnerName = bidResponse.getPartnerName();
        BidInfo bidInfo = (BidInfo) CollectionsKt.firstOrNull((List) bidResponse.getBidInfoArray());
        String str = "";
        this.nurl = (bidInfo == null || (nurl = bidInfo.getNurl()) == null) ? "" : nurl;
        BidInfo bidInfo2 = (BidInfo) CollectionsKt.firstOrNull((List) bidResponse.getBidInfoArray());
        if (bidInfo2 != null && (lurl = bidInfo2.getLurl()) != null) {
            str = lurl;
        }
        this.lurl = str;
        BidInfo bidInfo3 = (BidInfo) CollectionsKt.firstOrNull((List) bidResponse.getBidInfoArray());
        this.price = bidInfo3 != null ? bidInfo3.getPrice() : Double.NaN;
        this.partnerPlacementName = bidResponse.getPartnerPlacementName();
        this.isMediation = bidResponse.getIsMediation();
        this.partnerSettings = bidResponse.getPartnerSettings();
        this.bidInfo = bidResponse.getBidInfo();
        this.lineItemId = bidResponse.getLineItemId();
        BidInfo bidInfo4 = (BidInfo) CollectionsKt.firstOrNull((List) bidResponse.getBidInfoArray());
        this.ilrd = (bidInfo4 == null || (ext = bidInfo4.getExt()) == null || (ilrd = ext.getIlrd()) == null) ? null : JsonElementKt.getJsonObject(ilrd);
        this.adRevenue = bidResponse.getAdRevenue();
        this.cpmPrice = bidResponse.getCpmPrice();
        BidInfo bidInfo5 = (BidInfo) CollectionsKt.firstOrNull((List) bidResponse.getBidInfoArray());
        this.adm = bidInfo5 != null ? bidInfo5.getAdm() : null;
        BidInfo bidInfo6 = (BidInfo) CollectionsKt.firstOrNull((List) bidResponse.getBidInfoArray());
        Integer adaptiveBannerWidth = bidInfo6 != null ? bidInfo6.getAdaptiveBannerWidth() : null;
        BidInfo bidInfo7 = (BidInfo) CollectionsKt.firstOrNull((List) bidResponse.getBidInfoArray());
        Integer adaptiveBannerHeight = bidInfo7 != null ? bidInfo7.getAdaptiveBannerHeight() : null;
        if (heliumBannerSize != null && heliumBannerSize.isAdaptive() && adaptiveBannerWidth != null && adaptiveBannerHeight != null) {
            heliumBannerSize = HeliumBannerAd.HeliumBannerSize.INSTANCE.bannerSize(adaptiveBannerWidth.intValue(), adaptiveBannerHeight.intValue());
        }
        this.size = heliumBannerSize;
    }

    @NotNull
    public final AdIdentifier getAdIdentifier() {
        return this.adIdentifier;
    }

    public final double getAdRevenue() {
        return this.adRevenue;
    }

    @Nullable
    public final String getAdm() {
        return this.adm;
    }

    @NotNull
    public final HashMap<String, String> getBidInfo() {
        return this.bidInfo;
    }

    public final double getCpmPrice() {
        return this.cpmPrice;
    }

    @Nullable
    public final JsonObject getIlrd() {
        return this.ilrd;
    }

    @Nullable
    public final String getLineItemId() {
        return this.lineItemId;
    }

    @NotNull
    public final String getLoadRequestId() {
        return this.loadRequestId;
    }

    @NotNull
    public final String getLurl() {
        return this.lurl;
    }

    @NotNull
    public final String getNurl() {
        return this.nurl;
    }

    @NotNull
    public final String getPartnerName() {
        return this.partnerName;
    }

    @NotNull
    public final String getPartnerPlacementName() {
        return this.partnerPlacementName;
    }

    @NotNull
    public final Map<String, String> getPartnerSettings() {
        return this.partnerSettings;
    }

    public final double getPrice() {
        return this.price;
    }

    @Nullable
    public final HeliumBannerAd.HeliumBannerSize getSize() {
        return this.size;
    }

    /* renamed from: isMediation, reason: from getter */
    public final boolean getIsMediation() {
        return this.isMediation;
    }

    public final void setAdRevenue(double d) {
        this.adRevenue = d;
    }

    public final void setAdm(@Nullable String str) {
        this.adm = str;
    }

    public final void setCpmPrice(double d) {
        this.cpmPrice = d;
    }

    public final void setIlrd(@Nullable JsonObject jsonObject) {
        this.ilrd = jsonObject;
    }

    public final void setLineItemId(@Nullable String str) {
        this.lineItemId = str;
    }

    public final void updateIlrd(@Nullable JsonObject updatedIlrdJson, boolean overwriteExisting) {
        if (updatedIlrdJson != null) {
            JsonObject jsonObject = this.ilrd;
            if (jsonObject != null) {
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                Intrinsics.checkNotNull(jsonObject, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlinx.serialization.json.JsonElement>");
                for (Map.Entry entry : jsonObject.entrySet()) {
                    jsonObjectBuilder.put((String) entry.getKey(), (JsonElement) entry.getValue());
                }
                for (String str : updatedIlrdJson.keySet()) {
                    if (overwriteExisting || !jsonObject.containsKey((Object) str)) {
                        jsonObjectBuilder.put(str, (JsonElement) MapsKt.getValue(updatedIlrdJson, str));
                    }
                }
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                if (jsonObjectBuild != null) {
                    updatedIlrdJson = jsonObjectBuild;
                }
            }
            this.ilrd = updatedIlrdJson;
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Bid other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Double.compare(this.price, other.price);
    }
}
