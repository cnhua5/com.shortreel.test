package com.chartboost.heliumsdk.network.model;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.alex.AlexMaxConst;
import com.chartboost.heliumsdk.ad.HeliumBannerAd;
import com.chartboost.heliumsdk.utils.Environment;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0019\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006Bq\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0010\b\u0001\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\f\u001a\u00020\u0005\u0012\b\b\u0001\u0010\r\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0005\u0012\u0010\b\u0001\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014BM\b\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0015J!\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$HÇ\u0001R\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0010\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0018\u0010\u0017R\u0016\u0010\f\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0019\u0010\u0017R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001a\u0010\u0017R\u0016\u0010\r\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001b\u0010\u0017R\u0016\u0010\u000e\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001c\u0010\u0017R\u0016\u0010\u000b\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001d\u0010\u0017¨\u0006'"}, d2 = {"Lcom/chartboost/heliumsdk/network/model/BidRequestImpressionVideo;", "", "size", "Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerSize;", "adType", "", "(Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerSize;I)V", "seen1", "mimes", "", "", "width", "height", AlexMaxConst.KEY_PLACEMENT, m.nom, "companionType", "ext", "Lcom/chartboost/heliumsdk/network/model/BidRequestImpressionExt;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;IIIILjava/util/List;Lcom/chartboost/heliumsdk/network/model/BidRequestImpressionExt;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/util/List;IIIILjava/util/List;Lcom/chartboost/heliumsdk/network/model/BidRequestImpressionExt;)V", "getCompanionType$annotations", "()V", "getExt$annotations", "getHeight$annotations", "getMimes$annotations", "getPlacement$annotations", "getPosition$annotations", "getWidth$annotations", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final class BidRequestImpressionVideo {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final List<Integer> companionType;

    @NotNull
    private final BidRequestImpressionExt ext;
    private final int height;

    @NotNull
    private final List<String> mimes;
    private final int placement;
    private final int position;
    private final int width;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/chartboost/heliumsdk/network/model/BidRequestImpressionVideo$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/chartboost/heliumsdk/network/model/BidRequestImpressionVideo;", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<BidRequestImpressionVideo> serializer() {
            return BidRequestImpressionVideo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ BidRequestImpressionVideo(int i, @SerialName("mimes") List list, @SerialName(SRStrategy.MEDIAINFO_KEY_WIDTH) int i2, @SerialName(CmcdData.STREAMING_FORMAT_HLS) int i3, @SerialName(AlexMaxConst.KEY_PLACEMENT) int i4, @SerialName("pos") int i5, @SerialName("companiontype") List list2, @SerialName("ext") BidRequestImpressionExt bidRequestImpressionExt, SerializationConstructorMarker serializationConstructorMarker) {
        if (126 != (i & 126)) {
            PluginExceptionsKt.throwMissingFieldException(i, 126, BidRequestImpressionVideo$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.mimes = CollectionsKt.listOf("video/mp4");
        } else {
            this.mimes = list;
        }
        this.width = i2;
        this.height = i3;
        this.placement = i4;
        this.position = i5;
        this.companionType = list2;
        this.ext = bidRequestImpressionExt;
    }

    @SerialName("companiontype")
    private static /* synthetic */ void getCompanionType$annotations() {
    }

    @SerialName("ext")
    private static /* synthetic */ void getExt$annotations() {
    }

    @SerialName(CmcdData.STREAMING_FORMAT_HLS)
    private static /* synthetic */ void getHeight$annotations() {
    }

    @SerialName("mimes")
    private static /* synthetic */ void getMimes$annotations() {
    }

    @SerialName(AlexMaxConst.KEY_PLACEMENT)
    private static /* synthetic */ void getPlacement$annotations() {
    }

    @SerialName("pos")
    private static /* synthetic */ void getPosition$annotations() {
    }

    @SerialName(SRStrategy.MEDIAINFO_KEY_WIDTH)
    private static /* synthetic */ void getWidth$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull BidRequestImpressionVideo self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.mimes, CollectionsKt.listOf("video/mp4"))) {
            output.encodeSerializableElement(serialDesc, 0, new ArrayListSerializer(StringSerializer.INSTANCE), self.mimes);
        }
        output.encodeIntElement(serialDesc, 1, self.width);
        output.encodeIntElement(serialDesc, 2, self.height);
        output.encodeIntElement(serialDesc, 3, self.placement);
        output.encodeIntElement(serialDesc, 4, self.position);
        output.encodeSerializableElement(serialDesc, 5, new ArrayListSerializer(IntSerializer.INSTANCE), self.companionType);
        output.encodeSerializableElement(serialDesc, 6, BidRequestImpressionExt$$serializer.INSTANCE, self.ext);
    }

    private BidRequestImpressionVideo(List<String> list, int i, int i2, int i3, int i4, List<Integer> list2, BidRequestImpressionExt bidRequestImpressionExt) {
        this.mimes = list;
        this.width = i;
        this.height = i2;
        this.placement = i3;
        this.position = i4;
        this.companionType = list2;
        this.ext = bidRequestImpressionExt;
    }

    public /* synthetic */ BidRequestImpressionVideo(List list, int i, int i2, int i3, int i4, List list2, BidRequestImpressionExt bidRequestImpressionExt, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? CollectionsKt.listOf("video/mp4") : list, i, i2, i3, i4, list2, bidRequestImpressionExt);
    }

    public BidRequestImpressionVideo(@Nullable HeliumBannerAd.HeliumBannerSize heliumBannerSize, int i) {
        this((List) null, heliumBannerSize != null ? heliumBannerSize.getWidth() : Environment.INSTANCE.getDisplayWidth(), heliumBannerSize != null ? heliumBannerSize.getHeight() : Environment.INSTANCE.getDisplayHeight(), (i == 2 || i == 4) ? 2 : 5, (i == 2 || i == 4) ? 1 : 7, CollectionsKt.listOf((Object[]) new Integer[]{1, 2}), new BidRequestImpressionExt(i), 1, (DefaultConstructorMarker) null);
    }
}
