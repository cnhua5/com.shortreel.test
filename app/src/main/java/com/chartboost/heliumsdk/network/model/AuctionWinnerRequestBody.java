package com.chartboost.heliumsdk.network.model;

import com.thinkup.core.express.m.o;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 92\u00020\u0001:\u000289B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u008b\u0001\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0010\b\u0001\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017Bu\b\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0018J!\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207HÇ\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001cR\u001e\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001cR\u001e\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u001cR\u001c\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u001cR \u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010+\u0012\u0004\b(\u0010\u001a\u001a\u0004\b)\u0010*R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u001a\u001a\u0004\b-\u0010.R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b/\u0010\u001a\u001a\u0004\b0\u0010\u001c¨\u0006:"}, d2 = {"Lcom/chartboost/heliumsdk/network/model/AuctionWinnerRequestBody;", "", "bids", "Lcom/chartboost/heliumsdk/domain/Bids;", "(Lcom/chartboost/heliumsdk/domain/Bids;)V", "seen1", "", "auctionId", "", o.o, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, "type", "lineItemId", "partnerPlacement", "price", "", "bidders", "", "Lcom/chartboost/heliumsdk/network/model/AuctionWinnerRequestBidder;", "size", "Lcom/chartboost/heliumsdk/network/model/BannerAdDimensions;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;Lcom/chartboost/heliumsdk/network/model/BannerAdDimensions;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;Lcom/chartboost/heliumsdk/network/model/BannerAdDimensions;)V", "getAuctionId$annotations", "()V", "getAuctionId", "()Ljava/lang/String;", "getBidders$annotations", "getBidders", "()Ljava/util/List;", "getLineItemId$annotations", "getLineItemId", "getPartnerName$annotations", "getPartnerName", "getPartnerPlacement$annotations", "getPartnerPlacement", "getPlacementType$annotations", "getPlacementType", "getPrice$annotations", "getPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getSize$annotations", "getSize", "()Lcom/chartboost/heliumsdk/network/model/BannerAdDimensions;", "getType$annotations", "getType", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
@SourceDebugExtension({"SMAP\nAuctionWinnerRequestBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuctionWinnerRequestBody.kt\ncom/chartboost/heliumsdk/network/model/AuctionWinnerRequestBody\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1#2:95\n1549#3:96\n1620#3,3:97\n*S KotlinDebug\n*F\n+ 1 AuctionWinnerRequestBody.kt\ncom/chartboost/heliumsdk/network/model/AuctionWinnerRequestBody\n*L\n58#1:96\n58#1:97,3\n*E\n"})
/* loaded from: classes4.dex */
public final class AuctionWinnerRequestBody {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String auctionId;

    @Nullable
    private final List<AuctionWinnerRequestBidder> bidders;

    @Nullable
    private final String lineItemId;

    @Nullable
    private final String partnerName;

    @Nullable
    private final String partnerPlacement;

    @NotNull
    private final String placementType;

    @Nullable
    private final Double price;

    @Nullable
    private final BannerAdDimensions size;

    @Nullable
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/chartboost/heliumsdk/network/model/AuctionWinnerRequestBody$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/chartboost/heliumsdk/network/model/AuctionWinnerRequestBody;", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<AuctionWinnerRequestBody> serializer() {
            return AuctionWinnerRequestBody$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ AuctionWinnerRequestBody(int i, @SerialName("auction_id") String str, @SerialName("placement_type") String str2, @SerialName("winner") String str3, @SerialName("type") String str4, @SerialName("line_item_id") String str5, @SerialName("partner_placement") String str6, @SerialName("price") Double d, @SerialName("bidders") List list, @SerialName("size") BannerAdDimensions bannerAdDimensions, SerializationConstructorMarker serializationConstructorMarker) {
        if (2 != (i & 2)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2, AuctionWinnerRequestBody$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.auctionId = null;
        } else {
            this.auctionId = str;
        }
        this.placementType = str2;
        if ((i & 4) == 0) {
            this.partnerName = null;
        } else {
            this.partnerName = str3;
        }
        if ((i & 8) == 0) {
            this.type = null;
        } else {
            this.type = str4;
        }
        if ((i & 16) == 0) {
            this.lineItemId = null;
        } else {
            this.lineItemId = str5;
        }
        if ((i & 32) == 0) {
            this.partnerPlacement = null;
        } else {
            this.partnerPlacement = str6;
        }
        if ((i & 64) == 0) {
            this.price = null;
        } else {
            this.price = d;
        }
        if ((i & 128) == 0) {
            this.bidders = null;
        } else {
            this.bidders = list;
        }
        if ((i & 256) == 0) {
            this.size = null;
        } else {
            this.size = bannerAdDimensions;
        }
    }

    @SerialName("auction_id")
    public static /* synthetic */ void getAuctionId$annotations() {
    }

    @SerialName("bidders")
    public static /* synthetic */ void getBidders$annotations() {
    }

    @SerialName("line_item_id")
    public static /* synthetic */ void getLineItemId$annotations() {
    }

    @SerialName("winner")
    public static /* synthetic */ void getPartnerName$annotations() {
    }

    @SerialName("partner_placement")
    public static /* synthetic */ void getPartnerPlacement$annotations() {
    }

    @SerialName("placement_type")
    public static /* synthetic */ void getPlacementType$annotations() {
    }

    @SerialName("price")
    public static /* synthetic */ void getPrice$annotations() {
    }

    @SerialName("size")
    public static /* synthetic */ void getSize$annotations() {
    }

    @SerialName("type")
    public static /* synthetic */ void getType$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull AuctionWinnerRequestBody self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.auctionId != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.auctionId);
        }
        output.encodeStringElement(serialDesc, 1, self.placementType);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.partnerName != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.partnerName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.type != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.type);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.lineItemId != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.lineItemId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.partnerPlacement != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.partnerPlacement);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.price != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, DoubleSerializer.INSTANCE, self.price);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.bidders != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, new ArrayListSerializer(AuctionWinnerRequestBidder$$serializer.INSTANCE), self.bidders);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.size == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, BannerAdDimensions$$serializer.INSTANCE, self.size);
    }

    @Nullable
    public final String getAuctionId() {
        return this.auctionId;
    }

    @Nullable
    public final List<AuctionWinnerRequestBidder> getBidders() {
        return this.bidders;
    }

    @Nullable
    public final String getLineItemId() {
        return this.lineItemId;
    }

    @Nullable
    public final String getPartnerName() {
        return this.partnerName;
    }

    @Nullable
    public final String getPartnerPlacement() {
        return this.partnerPlacement;
    }

    @NotNull
    public final String getPlacementType() {
        return this.placementType;
    }

    @Nullable
    public final Double getPrice() {
        return this.price;
    }

    @Nullable
    public final BannerAdDimensions getSize() {
        return this.size;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    private AuctionWinnerRequestBody(String str, String str2, String str3, String str4, String str5, String str6, Double d, List<AuctionWinnerRequestBidder> list, BannerAdDimensions bannerAdDimensions) {
        this.auctionId = str;
        this.placementType = str2;
        this.partnerName = str3;
        this.type = str4;
        this.lineItemId = str5;
        this.partnerPlacement = str6;
        this.price = d;
        this.bidders = list;
        this.size = bannerAdDimensions;
    }

    public /* synthetic */ AuctionWinnerRequestBody(String str, String str2, String str3, String str4, String str5, String str6, Double d, List list, BannerAdDimensions bannerAdDimensions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : d, (i & 128) != 0 ? null : list, (i & 256) != 0 ? null : bannerAdDimensions);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a8 A[LOOP:0: B:48:0x00a2->B:50:0x00a8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AuctionWinnerRequestBody(@org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.Bids r13) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.network.model.AuctionWinnerRequestBody.<init>(com.chartboost.heliumsdk.domain.Bids):void");
    }
}
