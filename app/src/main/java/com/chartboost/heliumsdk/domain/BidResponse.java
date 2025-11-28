package com.chartboost.heliumsdk.domain;

import com.chartboost.heliumsdk.utils.HeliumJsonKt;
import com.thinkup.core.o0.n0;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 Y2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002XYB³\u0001\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0001\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010\u001aBI\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0002\u0010\u001bJ\u0011\u0010A\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u0000H\u0096\u0002J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003JQ\u0010I\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010J\u001a\u00020\u000e2\b\u0010B\u001a\u0004\u0018\u00010KHÖ\u0003J\t\u0010L\u001a\u00020\u0003HÖ\u0001J\t\u0010M\u001a\u00020\u0005HÖ\u0001J\u0016\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u00152\u0006\u0010Q\u001a\u00020\u000eJ!\u0010R\u001a\u00020O2\u0006\u0010S\u001a\u00020\u00002\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020WHÇ\u0001R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010!\u001a\u0004\b\"\u0010#R-\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050%j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b)\u0010!\u001a\u0004\b*\u0010+R\u001a\u0010\u0013\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001d\"\u0004\b-\u0010\u001fR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010!\u001a\u0004\b/\u0010#R\u001c\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b0\u0010!\u001a\u0004\b1\u0010#R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b2\u0010!\u001a\u0004\b3\u0010#R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u00108R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010#\"\u0004\b:\u0010;R\u001c\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b<\u0010!\u001a\u0004\b=\u0010#R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b>\u0010#R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0017¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@¨\u0006Z"}, d2 = {"Lcom/chartboost/heliumsdk/domain/BidResponse;", "", "seen1", "", "id", "", "bidId", "currency", "bidInfoArray", "", "Lcom/chartboost/heliumsdk/domain/BidInfo;", HandleInvocationsFromAdViewer.KEY_OM_PARTNER, "heliumBidId", "isMediation", "", "partnerPlacementName", "lineItemId", "adRevenue", "", "cpmPrice", n0.o.mo, "Lkotlinx/serialization/json/JsonElement;", "partnerSettings", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;DDLkotlinx/serialization/json/JsonElement;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getAdRevenue", "()D", "setAdRevenue", "(D)V", "getBidId$annotations", "()V", "getBidId", "()Ljava/lang/String;", "bidInfo", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getBidInfo", "()Ljava/util/HashMap;", "getBidInfoArray$annotations", "getBidInfoArray", "()Ljava/util/List;", "getCpmPrice", "setCpmPrice", "getCurrency$annotations", "getCurrency", "getHeliumBidId$annotations", "getHeliumBidId", "getId$annotations", "getId", "getIlrd", "()Lkotlinx/serialization/json/JsonElement;", "setIlrd", "(Lkotlinx/serialization/json/JsonElement;)V", "()Z", "getLineItemId", "setLineItemId", "(Ljava/lang/String;)V", "getPartnerName$annotations", "getPartnerName", "getPartnerPlacementName", "getPartnerSettings", "()Ljava/util/Map;", "compareTo", "other", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "hashCode", "toString", "updateIlrd", "", "updatedIlrdJson", "overwriteExisting", "write$Self", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
@SourceDebugExtension({"SMAP\nBidResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BidResponse.kt\ncom/chartboost/heliumsdk/domain/BidResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Json.kt\nkotlinx/serialization/json/JsonKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,200:1\n1855#2:201\n1856#2:203\n222#3:202\n1#4:204\n*S KotlinDebug\n*F\n+ 1 BidResponse.kt\ncom/chartboost/heliumsdk/domain/BidResponse\n*L\n49#1:201\n49#1:203\n50#1:202\n*E\n"})
/* loaded from: classes4.dex */
public final /* data */ class BidResponse implements Comparable<BidResponse> {

    @NotNull
    private static final String BID_ARRAY_KEY = "bid";

    @NotNull
    private static final String BID_ID_KEY = "bidid";

    @NotNull
    private static final String CURRENCY_KEY = "cur";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String HELIUM_BID_ID_KEY = "helium_bid_id";

    @NotNull
    private static final String HELIUM_KEY = "helium";

    @NotNull
    private static final String ID_KEY = "id";

    @NotNull
    private static final String LINE_ITEM_ID_KEY = "line_item_id";

    @NotNull
    private static final String LINE_ITEM_NAME_KEY = "line_item_name";

    @NotNull
    private static final String MEDIATION_KEY = "MEDIATION";

    @NotNull
    private static final String PARTNER_ID_KEY = "partner_id";

    @NotNull
    private static final String PRICE_KEY = "price";

    @NotNull
    private static final String SEAT_KEY = "seat";
    private double adRevenue;

    @Nullable
    private final String bidId;

    @NotNull
    private final List<BidInfo> bidInfoArray;
    private double cpmPrice;

    @Nullable
    private final String currency;

    @NotNull
    private final String heliumBidId;

    @Nullable
    private final String id;

    @Nullable
    private JsonElement ilrd;
    private final boolean isMediation;

    @Nullable
    private String lineItemId;

    @NotNull
    private final String partnerName;

    @NotNull
    private final String partnerPlacementName;

    @NotNull
    private final Map<String, String> partnerSettings;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/chartboost/heliumsdk/domain/BidResponse$Companion;", "", "()V", "BID_ARRAY_KEY", "", "BID_ID_KEY", "CURRENCY_KEY", "HELIUM_BID_ID_KEY", "HELIUM_KEY", "ID_KEY", "LINE_ITEM_ID_KEY", "LINE_ITEM_NAME_KEY", "MEDIATION_KEY", "PARTNER_ID_KEY", "PRICE_KEY", "SEAT_KEY", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/chartboost/heliumsdk/domain/BidResponse;", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<BidResponse> serializer() {
            return BidResponse$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ BidResponse(int i, @SerialName("id") String str, @SerialName(BID_ID_KEY) String str2, @SerialName("cur") String str3, @SerialName("bid") List list, @SerialName(SEAT_KEY) String str4, @SerialName(HELIUM_BID_ID_KEY) String str5, boolean z, String str6, String str7, double d, double d2, JsonElement jsonElement, Map map, SerializationConstructorMarker serializationConstructorMarker) throws Throwable {
        JsonElement ilrd;
        Map linkedHashMap;
        BidInfoExt ext;
        BidInfoExt ext2;
        JsonElement bidderInfo;
        JsonObject jsonObject;
        JsonElement jsonElement2;
        JsonObject jsonObject2;
        BidInfoExt ext3;
        BidInfoExt ext4;
        Double cpmPrice;
        BidInfoExt ext5;
        Double adRevenue;
        BidInfoExt ext6;
        String partnerPlacementName;
        if (48 != (i & 48)) {
            PluginExceptionsKt.throwMissingFieldException(i, 48, BidResponse$$serializer.INSTANCE.getDescriptor());
        }
        Unit unit = null;
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i & 2) == 0) {
            this.bidId = null;
        } else {
            this.bidId = str2;
        }
        if ((i & 4) == 0) {
            this.currency = null;
        } else {
            this.currency = str3;
        }
        if ((i & 8) == 0) {
            this.bidInfoArray = CollectionsKt.emptyList();
        } else {
            this.bidInfoArray = list;
        }
        this.partnerName = str4;
        this.heliumBidId = str5;
        if ((i & 64) == 0) {
            BidInfo bidInfo = (BidInfo) CollectionsKt.firstOrNull((List) this.bidInfoArray);
            this.isMediation = StringsKt.equals(bidInfo != null ? bidInfo.getId() : null, MEDIATION_KEY, true);
        } else {
            this.isMediation = z;
        }
        if ((i & 128) == 0) {
            BidInfo bidInfo2 = (BidInfo) CollectionsKt.firstOrNull((List) this.bidInfoArray);
            this.partnerPlacementName = (bidInfo2 == null || (ext6 = bidInfo2.getExt()) == null || (partnerPlacementName = ext6.getPartnerPlacementName()) == null) ? "" : partnerPlacementName;
        } else {
            this.partnerPlacementName = str6;
        }
        if ((i & 256) == 0) {
            this.lineItemId = null;
        } else {
            this.lineItemId = str7;
        }
        double dDoubleValue = Double.NaN;
        if ((i & 512) == 0) {
            BidInfo bidInfo3 = (BidInfo) CollectionsKt.firstOrNull((List) this.bidInfoArray);
            this.adRevenue = (bidInfo3 == null || (ext5 = bidInfo3.getExt()) == null || (adRevenue = ext5.getAdRevenue()) == null) ? Double.NaN : adRevenue.doubleValue();
        } else {
            this.adRevenue = d;
        }
        if ((i & 1024) == 0) {
            BidInfo bidInfo4 = (BidInfo) CollectionsKt.firstOrNull((List) this.bidInfoArray);
            if (bidInfo4 != null && (ext4 = bidInfo4.getExt()) != null && (cpmPrice = ext4.getCpmPrice()) != null) {
                dDoubleValue = cpmPrice.doubleValue();
            }
            this.cpmPrice = dDoubleValue;
        } else {
            this.cpmPrice = d2;
        }
        if ((i & 2048) == 0) {
            BidInfo bidInfo5 = (BidInfo) CollectionsKt.firstOrNull((List) this.bidInfoArray);
            ilrd = (bidInfo5 == null || (ext3 = bidInfo5.getExt()) == null) ? null : ext3.getIlrd();
        } else {
            ilrd = jsonElement;
        }
        this.ilrd = ilrd;
        if ((i & 4096) == 0) {
            linkedHashMap = new LinkedHashMap();
            BidInfo bidInfo6 = (BidInfo) CollectionsKt.firstOrNull((List) this.bidInfoArray);
            if (bidInfo6 != null && (ext2 = bidInfo6.getExt()) != null && (bidderInfo = ext2.getBidderInfo()) != null && (jsonObject = JsonElementKt.getJsonObject(bidderInfo)) != null && (jsonElement2 = (JsonElement) MapsKt.getValue(jsonObject, HELIUM_KEY)) != null && (jsonObject2 = JsonElementKt.getJsonObject(jsonElement2)) != null) {
                for (String str8 : jsonObject2.keySet()) {
                    Json heliumJson = HeliumJsonKt.getHeliumJson();
                    JsonElement jsonElement3 = (JsonElement) MapsKt.getValue(jsonObject2, str8);
                    heliumJson.getSerializersModule();
                    linkedHashMap.put(str8, (String) heliumJson.decodeFromJsonElement(StringSerializer.INSTANCE, jsonElement3));
                }
            }
        } else {
            linkedHashMap = map;
        }
        this.partnerSettings = linkedHashMap;
        if (this.isMediation) {
            BidInfo bidInfo7 = (BidInfo) CollectionsKt.firstOrNull((List) this.bidInfoArray);
            if (bidInfo7 != null && (ext = bidInfo7.getExt()) != null) {
                this.lineItemId = ext.getLineItemId();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                throw new Throwable("ext cannot be null when mediating.");
            }
        }
    }

    public static /* synthetic */ BidResponse copy$default(BidResponse bidResponse, String str, String str2, String str3, List list, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bidResponse.id;
        }
        if ((i & 2) != 0) {
            str2 = bidResponse.bidId;
        }
        if ((i & 4) != 0) {
            str3 = bidResponse.currency;
        }
        if ((i & 8) != 0) {
            list = bidResponse.bidInfoArray;
        }
        if ((i & 16) != 0) {
            str4 = bidResponse.partnerName;
        }
        if ((i & 32) != 0) {
            str5 = bidResponse.heliumBidId;
        }
        String str6 = str4;
        String str7 = str5;
        return bidResponse.copy(str, str2, str3, list, str6, str7);
    }

    @SerialName(BID_ID_KEY)
    public static /* synthetic */ void getBidId$annotations() {
    }

    @SerialName("bid")
    public static /* synthetic */ void getBidInfoArray$annotations() {
    }

    @SerialName("cur")
    public static /* synthetic */ void getCurrency$annotations() {
    }

    @SerialName(HELIUM_BID_ID_KEY)
    public static /* synthetic */ void getHeliumBidId$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName(SEAT_KEY)
    public static /* synthetic */ void getPartnerName$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0166  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void write$Self(@org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.BidResponse r9, @org.jetbrains.annotations.NotNull kotlinx.serialization.encoding.CompositeEncoder r10, @org.jetbrains.annotations.NotNull kotlinx.serialization.descriptors.SerialDescriptor r11) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.domain.BidResponse.write$Self(com.chartboost.heliumsdk.domain.BidResponse, kotlinx.serialization.encoding.CompositeEncoder, kotlinx.serialization.descriptors.SerialDescriptor):void");
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getBidId() {
        return this.bidId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final List<BidInfo> component4() {
        return this.bidInfoArray;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getPartnerName() {
        return this.partnerName;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getHeliumBidId() {
        return this.heliumBidId;
    }

    @NotNull
    public final BidResponse copy(@Nullable String id, @Nullable String bidId, @Nullable String currency, @NotNull List<BidInfo> bidInfoArray, @NotNull String str, @NotNull String heliumBidId) {
        Intrinsics.checkNotNullParameter(bidInfoArray, "bidInfoArray");
        Intrinsics.checkNotNullParameter(str, "partnerName");
        Intrinsics.checkNotNullParameter(heliumBidId, "heliumBidId");
        return new BidResponse(id, bidId, currency, bidInfoArray, str, heliumBidId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BidResponse)) {
            return false;
        }
        BidResponse bidResponse = (BidResponse) other;
        return Intrinsics.areEqual(this.id, bidResponse.id) && Intrinsics.areEqual(this.bidId, bidResponse.bidId) && Intrinsics.areEqual(this.currency, bidResponse.currency) && Intrinsics.areEqual(this.bidInfoArray, bidResponse.bidInfoArray) && Intrinsics.areEqual(this.partnerName, bidResponse.partnerName) && Intrinsics.areEqual(this.heliumBidId, bidResponse.heliumBidId);
    }

    public final double getAdRevenue() {
        return this.adRevenue;
    }

    @Nullable
    public final String getBidId() {
        return this.bidId;
    }

    @NotNull
    public final HashMap<String, String> getBidInfo() {
        BidInfoExt ext;
        JsonElement ilrd;
        JsonObject jsonObject;
        JsonPrimitive jsonPrimitive;
        String content;
        HashMap<String, String> map = new HashMap<>();
        if (!Double.isNaN(this.cpmPrice)) {
            map.put("price", String.valueOf(this.cpmPrice));
        }
        map.put(PARTNER_ID_KEY, this.partnerName);
        String str = this.lineItemId;
        if (str != null) {
            map.put(LINE_ITEM_ID_KEY, str);
        }
        BidInfo bidInfo = (BidInfo) CollectionsKt.firstOrNull((List) this.bidInfoArray);
        if (bidInfo != null && (ext = bidInfo.getExt()) != null && (ilrd = ext.getIlrd()) != null && (jsonObject = JsonElementKt.getJsonObject(ilrd)) != null && jsonObject.containsKey((Object) LINE_ITEM_NAME_KEY) && (jsonPrimitive = (JsonPrimitive) ((JsonElement) jsonObject.get((Object) LINE_ITEM_NAME_KEY))) != null && (content = jsonPrimitive.getContent()) != null) {
            map.put(LINE_ITEM_NAME_KEY, content);
        }
        return map;
    }

    @NotNull
    public final List<BidInfo> getBidInfoArray() {
        return this.bidInfoArray;
    }

    public final double getCpmPrice() {
        return this.cpmPrice;
    }

    @Nullable
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final String getHeliumBidId() {
        return this.heliumBidId;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final JsonElement getIlrd() {
        return this.ilrd;
    }

    @Nullable
    public final String getLineItemId() {
        return this.lineItemId;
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

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bidId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.currency;
        return ((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.bidInfoArray.hashCode()) * 31) + this.partnerName.hashCode()) * 31) + this.heliumBidId.hashCode();
    }

    /* renamed from: isMediation, reason: from getter */
    public final boolean getIsMediation() {
        return this.isMediation;
    }

    public final void setAdRevenue(double d) {
        this.adRevenue = d;
    }

    public final void setCpmPrice(double d) {
        this.cpmPrice = d;
    }

    public final void setIlrd(@Nullable JsonElement jsonElement) {
        this.ilrd = jsonElement;
    }

    public final void setLineItemId(@Nullable String str) {
        this.lineItemId = str;
    }

    @NotNull
    public String toString() {
        return "BidResponse(id=" + this.id + ", bidId=" + this.bidId + ", currency=" + this.currency + ", bidInfoArray=" + this.bidInfoArray + ", partnerName=" + this.partnerName + ", heliumBidId=" + this.heliumBidId + ')';
    }

    public final void updateIlrd(@NotNull JsonElement updatedIlrdJson, boolean overwriteExisting) {
        Intrinsics.checkNotNullParameter(updatedIlrdJson, "updatedIlrdJson");
        JsonElement jsonElement = this.ilrd;
        if (jsonElement != null) {
            JsonObject jsonObject = JsonElementKt.getJsonObject(jsonElement);
            Intrinsics.checkNotNull(jsonObject, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlinx.serialization.json.JsonElement>");
            Map mutableMap = MapsKt.toMutableMap(jsonObject);
            JsonObject jsonObject2 = JsonElementKt.getJsonObject(updatedIlrdJson);
            Intrinsics.checkNotNull(jsonObject2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlinx.serialization.json.JsonElement>");
            for (String str : jsonObject2.keySet()) {
                if (overwriteExisting || !mutableMap.containsKey(str)) {
                    JsonElement jsonElement2 = jsonObject2.get((Object) str);
                    Intrinsics.checkNotNull(jsonElement2, "null cannot be cast to non-null type kotlinx.serialization.json.JsonElement");
                    mutableMap.put(str, jsonElement2);
                }
            }
            updatedIlrdJson = new JsonObject(mutableMap);
        }
        this.ilrd = updatedIlrdJson;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull BidResponse other) {
        Intrinsics.checkNotNullParameter(other, "other");
        BidInfo bidInfo = (BidInfo) CollectionsKt.firstOrNull((List) this.bidInfoArray);
        if (bidInfo != null) {
            return bidInfo.compareTo((BidInfo) CollectionsKt.first((List) other.bidInfoArray));
        }
        return -1;
    }

    public BidResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull List<BidInfo> bidInfoArray, @NotNull String partnerName, @NotNull String heliumBidId) throws Throwable {
        BidInfoExt ext;
        BidInfoExt ext2;
        JsonElement bidderInfo;
        JsonObject jsonObject;
        JsonElement jsonElement;
        JsonObject jsonObject2;
        BidInfoExt ext3;
        BidInfoExt ext4;
        Double cpmPrice;
        BidInfoExt ext5;
        Double adRevenue;
        BidInfoExt ext6;
        String partnerPlacementName;
        Intrinsics.checkNotNullParameter(bidInfoArray, "bidInfoArray");
        Intrinsics.checkNotNullParameter(partnerName, "partnerName");
        Intrinsics.checkNotNullParameter(heliumBidId, "heliumBidId");
        this.id = str;
        this.bidId = str2;
        this.currency = str3;
        this.bidInfoArray = bidInfoArray;
        this.partnerName = partnerName;
        this.heliumBidId = heliumBidId;
        BidInfo bidInfo = (BidInfo) CollectionsKt.firstOrNull((List) bidInfoArray);
        Unit unit = null;
        this.isMediation = StringsKt.equals(bidInfo != null ? bidInfo.getId() : null, MEDIATION_KEY, true);
        BidInfo bidInfo2 = (BidInfo) CollectionsKt.firstOrNull((List) bidInfoArray);
        this.partnerPlacementName = (bidInfo2 == null || (ext6 = bidInfo2.getExt()) == null || (partnerPlacementName = ext6.getPartnerPlacementName()) == null) ? "" : partnerPlacementName;
        BidInfo bidInfo3 = (BidInfo) CollectionsKt.firstOrNull((List) bidInfoArray);
        double dDoubleValue = Double.NaN;
        this.adRevenue = (bidInfo3 == null || (ext5 = bidInfo3.getExt()) == null || (adRevenue = ext5.getAdRevenue()) == null) ? Double.NaN : adRevenue.doubleValue();
        BidInfo bidInfo4 = (BidInfo) CollectionsKt.firstOrNull((List) bidInfoArray);
        if (bidInfo4 != null && (ext4 = bidInfo4.getExt()) != null && (cpmPrice = ext4.getCpmPrice()) != null) {
            dDoubleValue = cpmPrice.doubleValue();
        }
        this.cpmPrice = dDoubleValue;
        BidInfo bidInfo5 = (BidInfo) CollectionsKt.firstOrNull((List) bidInfoArray);
        this.ilrd = (bidInfo5 == null || (ext3 = bidInfo5.getExt()) == null) ? null : ext3.getIlrd();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        BidInfo bidInfo6 = (BidInfo) CollectionsKt.firstOrNull((List) bidInfoArray);
        if (bidInfo6 != null && (ext2 = bidInfo6.getExt()) != null && (bidderInfo = ext2.getBidderInfo()) != null && (jsonObject = JsonElementKt.getJsonObject(bidderInfo)) != null && (jsonElement = (JsonElement) MapsKt.getValue(jsonObject, HELIUM_KEY)) != null && (jsonObject2 = JsonElementKt.getJsonObject(jsonElement)) != null) {
            for (String str4 : jsonObject2.keySet()) {
                Json heliumJson = HeliumJsonKt.getHeliumJson();
                JsonElement jsonElement2 = (JsonElement) MapsKt.getValue(jsonObject2, str4);
                heliumJson.getSerializersModule();
                linkedHashMap.put(str4, (String) heliumJson.decodeFromJsonElement(StringSerializer.INSTANCE, jsonElement2));
            }
        }
        this.partnerSettings = linkedHashMap;
        if (this.isMediation) {
            BidInfo bidInfo7 = (BidInfo) CollectionsKt.firstOrNull((List) this.bidInfoArray);
            if (bidInfo7 != null && (ext = bidInfo7.getExt()) != null) {
                this.lineItemId = ext.getLineItemId();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                throw new Throwable("ext cannot be null when mediating.");
            }
        }
    }

    public /* synthetic */ BidResponse(String str, String str2, String str3, List list, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? CollectionsKt.emptyList() : list, str4, str5);
    }
}
