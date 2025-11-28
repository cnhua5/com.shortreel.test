package com.chartboost.heliumsdk.network.model;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.chartboost.heliumsdk.ad.HeliumBannerAd;
import com.chartboost.heliumsdk.utils.Environment;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.thinkup.expressad.foundation.on.on.o.m;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u0019\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006BM\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\u0005\u0012\b\b\u0001\u0010\n\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010B1\b\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u0011J!\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eHÇ\u0001R\u0016\u0010\f\u001a\u00020\r8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0014\u0010\u0013R\u0016\u0010\n\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0015\u0010\u0013R\u0016\u0010\u000b\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0016\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0017\u0010\u0013¨\u0006!"}, d2 = {"Lcom/chartboost/heliumsdk/network/model/BidRequestImpressionBanner;", "", "size", "Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerSize;", "adType", "", "(Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerSize;I)V", "seen1", "width", "height", m.nom, "topFrame", "ext", "Lcom/chartboost/heliumsdk/network/model/BidRequestImpressionExt;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIIIILcom/chartboost/heliumsdk/network/model/BidRequestImpressionExt;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(IIIILcom/chartboost/heliumsdk/network/model/BidRequestImpressionExt;)V", "getExt$annotations", "()V", "getHeight$annotations", "getPosition$annotations", "getTopFrame$annotations", "getWidth$annotations", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final class BidRequestImpressionBanner {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final BidRequestImpressionExt ext;
    private final int height;
    private final int position;
    private final int topFrame;
    private final int width;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/chartboost/heliumsdk/network/model/BidRequestImpressionBanner$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/chartboost/heliumsdk/network/model/BidRequestImpressionBanner;", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<BidRequestImpressionBanner> serializer() {
            return BidRequestImpressionBanner$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ BidRequestImpressionBanner(int i, @SerialName(SRStrategy.MEDIAINFO_KEY_WIDTH) int i2, @SerialName(CmcdData.STREAMING_FORMAT_HLS) int i3, @SerialName("pos") int i4, @SerialName("topframe") int i5, @SerialName("ext") BidRequestImpressionExt bidRequestImpressionExt, SerializationConstructorMarker serializationConstructorMarker) {
        if (23 != (i & 23)) {
            PluginExceptionsKt.throwMissingFieldException(i, 23, BidRequestImpressionBanner$$serializer.INSTANCE.getDescriptor());
        }
        this.width = i2;
        this.height = i3;
        this.position = i4;
        if ((i & 8) == 0) {
            this.topFrame = 1;
        } else {
            this.topFrame = i5;
        }
        this.ext = bidRequestImpressionExt;
    }

    @SerialName("ext")
    private static /* synthetic */ void getExt$annotations() {
    }

    @SerialName(CmcdData.STREAMING_FORMAT_HLS)
    private static /* synthetic */ void getHeight$annotations() {
    }

    @SerialName("pos")
    private static /* synthetic */ void getPosition$annotations() {
    }

    @SerialName("topframe")
    private static /* synthetic */ void getTopFrame$annotations() {
    }

    @SerialName(SRStrategy.MEDIAINFO_KEY_WIDTH)
    private static /* synthetic */ void getWidth$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull BidRequestImpressionBanner self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeIntElement(serialDesc, 0, self.width);
        output.encodeIntElement(serialDesc, 1, self.height);
        output.encodeIntElement(serialDesc, 2, self.position);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.topFrame != 1) {
            output.encodeIntElement(serialDesc, 3, self.topFrame);
        }
        output.encodeSerializableElement(serialDesc, 4, BidRequestImpressionExt$$serializer.INSTANCE, self.ext);
    }

    private BidRequestImpressionBanner(int i, int i2, int i3, int i4, BidRequestImpressionExt bidRequestImpressionExt) {
        this.width = i;
        this.height = i2;
        this.position = i3;
        this.topFrame = i4;
        this.ext = bidRequestImpressionExt;
    }

    public /* synthetic */ BidRequestImpressionBanner(int i, int i2, int i3, int i4, BidRequestImpressionExt bidRequestImpressionExt, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, (i5 & 8) != 0 ? 1 : i4, bidRequestImpressionExt);
    }

    public BidRequestImpressionBanner(@Nullable HeliumBannerAd.HeliumBannerSize heliumBannerSize, int i) {
        this(heliumBannerSize != null ? heliumBannerSize.getWidth() : Environment.INSTANCE.getDisplayWidth(), heliumBannerSize != null ? heliumBannerSize.getHeight() : Environment.INSTANCE.getDisplayHeight(), (i == 2 || i == 4) ? 1 : 7, 0, new BidRequestImpressionExt(i), 8, (DefaultConstructorMarker) null);
    }
}
