package com.chartboost.heliumsdk.domain;

import androidx.camera.video.AudioStats;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002IJB\u008f\u0001\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013Bm\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0014J\u0011\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0000H\u0096\u0002J\t\u00101\u001a\u00020\u0005HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\bHÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018Jz\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020>2\b\u00100\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020\u0003HÖ\u0001J\t\u0010A\u001a\u00020\u0005HÖ\u0001J!\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00002\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020HHÇ\u0001R \u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0019\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0019\u0012\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u001eR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010#R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\u001eR\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\u001eR\u001c\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010\u001eR\u001c\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u0016\u001a\u0004\b+\u0010\u001eR\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u0016\u001a\u0004\b-\u0010.¨\u0006K"}, d2 = {"Lcom/chartboost/heliumsdk/domain/BidInfo;", "", "seen1", "", "id", "", "impressionId", "price", "", BidInfo.LURL_KEY, BidInfo.NURL_KEY, BidInfo.ADM_KEY, BidInfo.BURL_KEY, BidInfo.EXT_KEY, "Lcom/chartboost/heliumsdk/domain/BidInfoExt;", "adaptiveBannerWidth", "adaptiveBannerHeight", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/chartboost/heliumsdk/domain/BidInfoExt;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/chartboost/heliumsdk/domain/BidInfoExt;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAdaptiveBannerHeight$annotations", "()V", "getAdaptiveBannerHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAdaptiveBannerWidth$annotations", "getAdaptiveBannerWidth", "getAdm$annotations", "getAdm", "()Ljava/lang/String;", "getBurl$annotations", "getBurl", "getExt$annotations", "getExt", "()Lcom/chartboost/heliumsdk/domain/BidInfoExt;", "getId$annotations", "getId", "getImpressionId$annotations", "getImpressionId", "getLurl$annotations", "getLurl", "getNurl$annotations", "getNurl", "getPrice$annotations", "getPrice", "()D", "compareTo", "other", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/chartboost/heliumsdk/domain/BidInfoExt;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/chartboost/heliumsdk/domain/BidInfo;", "equals", "", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class BidInfo implements Comparable<BidInfo> {

    @NotNull
    private static final String ADM_KEY = "adm";

    @NotNull
    private static final String BURL_KEY = "burl";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXT_KEY = "ext";

    @NotNull
    private static final String HEIGHT_KEY = "h";

    @NotNull
    private static final String ID_KEY = "id";

    @NotNull
    private static final String IMP_ID = "impid";

    @NotNull
    private static final String LURL_KEY = "lurl";

    @NotNull
    private static final String NURL_KEY = "nurl";

    @NotNull
    private static final String PRICE_KEY = "price";

    @NotNull
    private static final String WIDTH_KEY = "w";

    @Nullable
    private final Integer adaptiveBannerHeight;

    @Nullable
    private final Integer adaptiveBannerWidth;

    @Nullable
    private final String adm;

    @NotNull
    private final String burl;

    @Nullable
    private final BidInfoExt ext;

    @NotNull
    private final String id;

    @NotNull
    private final String impressionId;

    @NotNull
    private final String lurl;

    @NotNull
    private final String nurl;
    private final double price;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/chartboost/heliumsdk/domain/BidInfo$Companion;", "", "()V", "ADM_KEY", "", "BURL_KEY", "EXT_KEY", "HEIGHT_KEY", "ID_KEY", "IMP_ID", "LURL_KEY", "NURL_KEY", "PRICE_KEY", "WIDTH_KEY", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/chartboost/heliumsdk/domain/BidInfo;", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<BidInfo> serializer() {
            return BidInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ BidInfo(int i, @SerialName("id") String str, @SerialName(IMP_ID) String str2, @SerialName("price") double d, @SerialName(LURL_KEY) String str3, @SerialName(NURL_KEY) String str4, @SerialName(ADM_KEY) String str5, @SerialName(BURL_KEY) String str6, @SerialName(EXT_KEY) BidInfoExt bidInfoExt, @SerialName("w") Integer num, @SerialName("h") Integer num2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, BidInfo$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.impressionId = str2;
        if ((i & 4) == 0) {
            this.price = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.price = d;
        }
        if ((i & 8) == 0) {
            this.lurl = "";
        } else {
            this.lurl = str3;
        }
        if ((i & 16) == 0) {
            this.nurl = "";
        } else {
            this.nurl = str4;
        }
        if ((i & 32) == 0) {
            this.adm = null;
        } else {
            this.adm = str5;
        }
        if ((i & 64) == 0) {
            this.burl = "";
        } else {
            this.burl = str6;
        }
        if ((i & 128) == 0) {
            this.ext = null;
        } else {
            this.ext = bidInfoExt;
        }
        if ((i & 256) == 0) {
            this.adaptiveBannerWidth = null;
        } else {
            this.adaptiveBannerWidth = num;
        }
        if ((i & 512) == 0) {
            this.adaptiveBannerHeight = null;
        } else {
            this.adaptiveBannerHeight = num2;
        }
    }

    public static /* synthetic */ BidInfo copy$default(BidInfo bidInfo, String str, String str2, double d, String str3, String str4, String str5, String str6, BidInfoExt bidInfoExt, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bidInfo.id;
        }
        if ((i & 2) != 0) {
            str2 = bidInfo.impressionId;
        }
        if ((i & 4) != 0) {
            d = bidInfo.price;
        }
        if ((i & 8) != 0) {
            str3 = bidInfo.lurl;
        }
        if ((i & 16) != 0) {
            str4 = bidInfo.nurl;
        }
        if ((i & 32) != 0) {
            str5 = bidInfo.adm;
        }
        if ((i & 64) != 0) {
            str6 = bidInfo.burl;
        }
        if ((i & 128) != 0) {
            bidInfoExt = bidInfo.ext;
        }
        if ((i & 256) != 0) {
            num = bidInfo.adaptiveBannerWidth;
        }
        if ((i & 512) != 0) {
            num2 = bidInfo.adaptiveBannerHeight;
        }
        Integer num3 = num;
        Integer num4 = num2;
        BidInfoExt bidInfoExt2 = bidInfoExt;
        String str7 = str5;
        String str8 = str3;
        double d2 = d;
        return bidInfo.copy(str, str2, d2, str8, str4, str7, str6, bidInfoExt2, num3, num4);
    }

    @SerialName("h")
    public static /* synthetic */ void getAdaptiveBannerHeight$annotations() {
    }

    @SerialName("w")
    public static /* synthetic */ void getAdaptiveBannerWidth$annotations() {
    }

    @SerialName(ADM_KEY)
    public static /* synthetic */ void getAdm$annotations() {
    }

    @SerialName(BURL_KEY)
    public static /* synthetic */ void getBurl$annotations() {
    }

    @SerialName(EXT_KEY)
    public static /* synthetic */ void getExt$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName(IMP_ID)
    public static /* synthetic */ void getImpressionId$annotations() {
    }

    @SerialName(LURL_KEY)
    public static /* synthetic */ void getLurl$annotations() {
    }

    @SerialName(NURL_KEY)
    public static /* synthetic */ void getNurl$annotations() {
    }

    @SerialName("price")
    public static /* synthetic */ void getPrice$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull BidInfo self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.impressionId);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || Double.compare(self.price, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 2, self.price);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.lurl, "")) {
            output.encodeStringElement(serialDesc, 3, self.lurl);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.nurl, "")) {
            output.encodeStringElement(serialDesc, 4, self.nurl);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.adm != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.adm);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.burl, "")) {
            output.encodeStringElement(serialDesc, 6, self.burl);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.ext != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, BidInfoExt$$serializer.INSTANCE, self.ext);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.adaptiveBannerWidth != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, IntSerializer.INSTANCE, self.adaptiveBannerWidth);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 9) && self.adaptiveBannerHeight == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 9, IntSerializer.INSTANCE, self.adaptiveBannerHeight);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getAdaptiveBannerHeight() {
        return this.adaptiveBannerHeight;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getImpressionId() {
        return this.impressionId;
    }

    /* renamed from: component3, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getLurl() {
        return this.lurl;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getNurl() {
        return this.nurl;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getAdm() {
        return this.adm;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getBurl() {
        return this.burl;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final BidInfoExt getExt() {
        return this.ext;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Integer getAdaptiveBannerWidth() {
        return this.adaptiveBannerWidth;
    }

    @NotNull
    public final BidInfo copy(@NotNull String id, @NotNull String impressionId, double price, @NotNull String lurl, @NotNull String nurl, @Nullable String adm, @NotNull String burl, @Nullable BidInfoExt ext, @Nullable Integer adaptiveBannerWidth, @Nullable Integer adaptiveBannerHeight) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(impressionId, "impressionId");
        Intrinsics.checkNotNullParameter(lurl, "lurl");
        Intrinsics.checkNotNullParameter(nurl, "nurl");
        Intrinsics.checkNotNullParameter(burl, "burl");
        return new BidInfo(id, impressionId, price, lurl, nurl, adm, burl, ext, adaptiveBannerWidth, adaptiveBannerHeight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BidInfo)) {
            return false;
        }
        BidInfo bidInfo = (BidInfo) other;
        return Intrinsics.areEqual(this.id, bidInfo.id) && Intrinsics.areEqual(this.impressionId, bidInfo.impressionId) && Double.compare(this.price, bidInfo.price) == 0 && Intrinsics.areEqual(this.lurl, bidInfo.lurl) && Intrinsics.areEqual(this.nurl, bidInfo.nurl) && Intrinsics.areEqual(this.adm, bidInfo.adm) && Intrinsics.areEqual(this.burl, bidInfo.burl) && Intrinsics.areEqual(this.ext, bidInfo.ext) && Intrinsics.areEqual(this.adaptiveBannerWidth, bidInfo.adaptiveBannerWidth) && Intrinsics.areEqual(this.adaptiveBannerHeight, bidInfo.adaptiveBannerHeight);
    }

    @Nullable
    public final Integer getAdaptiveBannerHeight() {
        return this.adaptiveBannerHeight;
    }

    @Nullable
    public final Integer getAdaptiveBannerWidth() {
        return this.adaptiveBannerWidth;
    }

    @Nullable
    public final String getAdm() {
        return this.adm;
    }

    @NotNull
    public final String getBurl() {
        return this.burl;
    }

    @Nullable
    public final BidInfoExt getExt() {
        return this.ext;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImpressionId() {
        return this.impressionId;
    }

    @NotNull
    public final String getLurl() {
        return this.lurl;
    }

    @NotNull
    public final String getNurl() {
        return this.nurl;
    }

    public final double getPrice() {
        return this.price;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.impressionId.hashCode()) * 31) + Double.hashCode(this.price)) * 31) + this.lurl.hashCode()) * 31) + this.nurl.hashCode()) * 31;
        String str = this.adm;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.burl.hashCode()) * 31;
        BidInfoExt bidInfoExt = this.ext;
        int iHashCode3 = (iHashCode2 + (bidInfoExt == null ? 0 : bidInfoExt.hashCode())) * 31;
        Integer num = this.adaptiveBannerWidth;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.adaptiveBannerHeight;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BidInfo(id=" + this.id + ", impressionId=" + this.impressionId + ", price=" + this.price + ", lurl=" + this.lurl + ", nurl=" + this.nurl + ", adm=" + this.adm + ", burl=" + this.burl + ", ext=" + this.ext + ", adaptiveBannerWidth=" + this.adaptiveBannerWidth + ", adaptiveBannerHeight=" + this.adaptiveBannerHeight + ')';
    }

    public BidInfo(@NotNull String id, @NotNull String impressionId, double d, @NotNull String lurl, @NotNull String nurl, @Nullable String str, @NotNull String burl, @Nullable BidInfoExt bidInfoExt, @Nullable Integer num, @Nullable Integer num2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(impressionId, "impressionId");
        Intrinsics.checkNotNullParameter(lurl, "lurl");
        Intrinsics.checkNotNullParameter(nurl, "nurl");
        Intrinsics.checkNotNullParameter(burl, "burl");
        this.id = id;
        this.impressionId = impressionId;
        this.price = d;
        this.lurl = lurl;
        this.nurl = nurl;
        this.adm = str;
        this.burl = burl;
        this.ext = bidInfoExt;
        this.adaptiveBannerWidth = num;
        this.adaptiveBannerHeight = num2;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull BidInfo other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Double.compare(this.price, other.price);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ BidInfo(java.lang.String r16, java.lang.String r17, double r18, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, com.chartboost.heliumsdk.domain.BidInfoExt r24, java.lang.Integer r25, java.lang.Integer r26, int r27, kotlin.jvm.internal.DefaultConstructorMarker r28) {
        /*
            r15 = this;
            r0 = r27
            r1 = r0 & 4
            if (r1 == 0) goto La
            r1 = 0
            r6 = r1
            goto Lc
        La:
            r6 = r18
        Lc:
            r1 = r0 & 8
            java.lang.String r2 = ""
            if (r1 == 0) goto L14
            r8 = r2
            goto L16
        L14:
            r8 = r20
        L16:
            r1 = r0 & 16
            if (r1 == 0) goto L1c
            r9 = r2
            goto L1e
        L1c:
            r9 = r21
        L1e:
            r1 = r0 & 32
            r3 = 0
            if (r1 == 0) goto L25
            r10 = r3
            goto L27
        L25:
            r10 = r22
        L27:
            r1 = r0 & 64
            if (r1 == 0) goto L2d
            r11 = r2
            goto L2f
        L2d:
            r11 = r23
        L2f:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L35
            r12 = r3
            goto L37
        L35:
            r12 = r24
        L37:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L3d
            r13 = r3
            goto L3f
        L3d:
            r13 = r25
        L3f:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L4a
            r14 = r3
            r4 = r16
            r5 = r17
            r3 = r15
            goto L51
        L4a:
            r14 = r26
            r3 = r15
            r4 = r16
            r5 = r17
        L51:
            r3.<init>(r4, r5, r6, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.domain.BidInfo.<init>(java.lang.String, java.lang.String, double, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.chartboost.heliumsdk.domain.BidInfoExt, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
