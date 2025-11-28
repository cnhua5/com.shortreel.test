package com.chartboost.heliumsdk.domain;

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

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000201BO\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eB3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J;\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0006HÖ\u0001J!\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/HÇ\u0001R\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0016¨\u00062"}, d2 = {"Lcom/chartboost/heliumsdk/domain/Placement;", "", "seen1", "", "autoRefreshRate", "chartboostPlacement", "", "format", "Lcom/chartboost/heliumsdk/domain/AdFormat;", "adQueueingEnabled", "", "queueSize", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Lcom/chartboost/heliumsdk/domain/AdFormat;ZILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(ILjava/lang/String;Lcom/chartboost/heliumsdk/domain/AdFormat;ZI)V", "getAdQueueingEnabled$annotations", "()V", "getAdQueueingEnabled", "()Z", "getAutoRefreshRate$annotations", "getAutoRefreshRate", "()I", "getChartboostPlacement$annotations", "getChartboostPlacement", "()Ljava/lang/String;", "getFormat$annotations", "getFormat", "()Lcom/chartboost/heliumsdk/domain/AdFormat;", "getQueueSize$annotations", "getQueueSize", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class Placement {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean adQueueingEnabled;
    private final int autoRefreshRate;

    @NotNull
    private final String chartboostPlacement;

    @NotNull
    private final AdFormat format;
    private final int queueSize;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/chartboost/heliumsdk/domain/Placement$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/chartboost/heliumsdk/domain/Placement;", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<Placement> serializer() {
            return Placement$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ Placement(int i, @SerialName("auto_refresh_rate") int i2, @SerialName("chartboost_placement") String str, @SerialName("format") @Serializable(with = AdFormatEnumSetSerializer.class) AdFormat adFormat, @SerialName("ad_queueing_enabled") boolean z, @SerialName("queue_size") int i3, SerializationConstructorMarker serializationConstructorMarker) {
        if (6 != (i & 6)) {
            PluginExceptionsKt.throwMissingFieldException(i, 6, Placement$$serializer.INSTANCE.getDescriptor());
        }
        this.autoRefreshRate = (i & 1) == 0 ? 0 : i2;
        this.chartboostPlacement = str;
        this.format = adFormat;
        if ((i & 8) == 0) {
            this.adQueueingEnabled = true;
        } else {
            this.adQueueingEnabled = z;
        }
        if ((i & 16) == 0) {
            this.queueSize = 2;
        } else {
            this.queueSize = i3;
        }
    }

    public static /* synthetic */ Placement copy$default(Placement placement, int i, String str, AdFormat adFormat, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = placement.autoRefreshRate;
        }
        if ((i3 & 2) != 0) {
            str = placement.chartboostPlacement;
        }
        if ((i3 & 4) != 0) {
            adFormat = placement.format;
        }
        if ((i3 & 8) != 0) {
            z = placement.adQueueingEnabled;
        }
        if ((i3 & 16) != 0) {
            i2 = placement.queueSize;
        }
        int i4 = i2;
        AdFormat adFormat2 = adFormat;
        return placement.copy(i, str, adFormat2, z, i4);
    }

    @SerialName("ad_queueing_enabled")
    public static /* synthetic */ void getAdQueueingEnabled$annotations() {
    }

    @SerialName("auto_refresh_rate")
    public static /* synthetic */ void getAutoRefreshRate$annotations() {
    }

    @SerialName("chartboost_placement")
    public static /* synthetic */ void getChartboostPlacement$annotations() {
    }

    @SerialName("format")
    @Serializable(with = AdFormatEnumSetSerializer.class)
    public static /* synthetic */ void getFormat$annotations() {
    }

    @SerialName("queue_size")
    public static /* synthetic */ void getQueueSize$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull Placement self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.autoRefreshRate != 0) {
            output.encodeIntElement(serialDesc, 0, self.autoRefreshRate);
        }
        output.encodeStringElement(serialDesc, 1, self.chartboostPlacement);
        output.encodeSerializableElement(serialDesc, 2, AdFormatEnumSetSerializer.INSTANCE, self.format);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !self.adQueueingEnabled) {
            output.encodeBooleanElement(serialDesc, 3, self.adQueueingEnabled);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.queueSize == 2) {
            return;
        }
        output.encodeIntElement(serialDesc, 4, self.queueSize);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAutoRefreshRate() {
        return this.autoRefreshRate;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getChartboostPlacement() {
        return this.chartboostPlacement;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final AdFormat getFormat() {
        return this.format;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getAdQueueingEnabled() {
        return this.adQueueingEnabled;
    }

    /* renamed from: component5, reason: from getter */
    public final int getQueueSize() {
        return this.queueSize;
    }

    @NotNull
    public final Placement copy(int autoRefreshRate, @NotNull String chartboostPlacement, @NotNull AdFormat format, boolean adQueueingEnabled, int queueSize) {
        Intrinsics.checkNotNullParameter(chartboostPlacement, "chartboostPlacement");
        Intrinsics.checkNotNullParameter(format, "format");
        return new Placement(autoRefreshRate, chartboostPlacement, format, adQueueingEnabled, queueSize);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Placement)) {
            return false;
        }
        Placement placement = (Placement) other;
        return this.autoRefreshRate == placement.autoRefreshRate && Intrinsics.areEqual(this.chartboostPlacement, placement.chartboostPlacement) && this.format == placement.format && this.adQueueingEnabled == placement.adQueueingEnabled && this.queueSize == placement.queueSize;
    }

    public final boolean getAdQueueingEnabled() {
        return this.adQueueingEnabled;
    }

    public final int getAutoRefreshRate() {
        return this.autoRefreshRate;
    }

    @NotNull
    public final String getChartboostPlacement() {
        return this.chartboostPlacement;
    }

    @NotNull
    public final AdFormat getFormat() {
        return this.format;
    }

    public final int getQueueSize() {
        return this.queueSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.autoRefreshRate) * 31) + this.chartboostPlacement.hashCode()) * 31) + this.format.hashCode()) * 31;
        boolean z = this.adQueueingEnabled;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((iHashCode + i) * 31) + Integer.hashCode(this.queueSize);
    }

    @NotNull
    public String toString() {
        return "Placement(autoRefreshRate=" + this.autoRefreshRate + ", chartboostPlacement=" + this.chartboostPlacement + ", format=" + this.format + ", adQueueingEnabled=" + this.adQueueingEnabled + ", queueSize=" + this.queueSize + ')';
    }

    public Placement(int i, @NotNull String chartboostPlacement, @NotNull AdFormat format, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(chartboostPlacement, "chartboostPlacement");
        Intrinsics.checkNotNullParameter(format, "format");
        this.autoRefreshRate = i;
        this.chartboostPlacement = chartboostPlacement;
        this.format = format;
        this.adQueueingEnabled = z;
        this.queueSize = i2;
    }

    public /* synthetic */ Placement(int i, String str, AdFormat adFormat, boolean z, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, str, adFormat, (i3 & 8) != 0 ? true : z, (i3 & 16) != 0 ? 2 : i2);
    }
}
