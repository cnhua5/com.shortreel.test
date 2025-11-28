package com.chartboost.heliumsdk.ad;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.VisibleForTesting;
import androidx.camera.video.AudioStats;
import com.chartboost.heliumsdk.R;
import com.chartboost.heliumsdk.controllers.banners.BannerController;
import com.chartboost.heliumsdk.domain.AdFormat;
import com.chartboost.heliumsdk.domain.AppConfigStorage;
import com.chartboost.heliumsdk.domain.Keywords;
import com.chartboost.heliumsdk.utils.Dips;
import com.chartboost.heliumsdk.utils.LogController;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002KLB\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\b\u0010/\u001a\u000200H\u0002J\u0006\u00101\u001a\u000200J\b\u00102\u001a\u000200H\u0016J\b\u00103\u001a\u00020\nH\u0016J\u0006\u00104\u001a\u000205J\b\u00106\u001a\u00020\nH\u0002J\b\u00107\u001a\u0004\u0018\u00010\u000fJ\b\u00108\u001a\u000200H\u0016J\u001e\u00108\u001a\u0002002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0018\u00109\u001a\u0002002\u0006\u0010:\u001a\u00020\n2\u0006\u0010;\u001a\u00020\nH\u0014J\u0012\u0010<\u001a\u0002002\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\u0018\u0010?\u001a\u0002002\u0006\u0010@\u001a\u00020>2\u0006\u0010A\u001a\u00020\nH\u0014J\u0010\u0010B\u001a\u0002002\u0006\u0010A\u001a\u00020\nH\u0014J\u001c\u0010C\u001a\u00020D2\n\u0010E\u001a\u00060FR\u00020G2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001c\u0010H\u001a\u00020\u000f*\u00020\n2\u0006\u0010I\u001a\u00020\n2\u0006\u0010J\u001a\u00020\nH\u0002R\u001e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0019\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00118FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020$X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R \u0010,\u001a\u00020+2\u0006\u0010\u0013\u001a\u00020+8F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/chartboost/heliumsdk/ad/HeliumBannerAd;", "Landroid/widget/FrameLayout;", "Lcom/chartboost/heliumsdk/ad/HeliumAd;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME, "", "size", "Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerSize;", "heliumBannerAdListener", "Lcom/chartboost/heliumsdk/ad/HeliumBannerAdListener;", "(Landroid/content/Context;Ljava/lang/String;Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerSize;Lcom/chartboost/heliumsdk/ad/HeliumBannerAdListener;)V", "<set-?>", "availableHeightDips", "getAvailableHeightDips", "()I", "availableWidthDips", "getAvailableWidthDips", "bannerController", "Lcom/chartboost/heliumsdk/controllers/banners/BannerController;", "getBannerController$annotations", "()V", "getBannerController", "()Lcom/chartboost/heliumsdk/controllers/banners/BannerController;", "getHeliumBannerAdListener", "()Lcom/chartboost/heliumsdk/ad/HeliumBannerAdListener;", "setHeliumBannerAdListener", "(Lcom/chartboost/heliumsdk/ad/HeliumBannerAdListener;)V", "keywords", "Lcom/chartboost/heliumsdk/domain/Keywords;", "getKeywords", "()Lcom/chartboost/heliumsdk/domain/Keywords;", "lastVisibility", "lastWindowVisibility", "getPlacementName", "()Ljava/lang/String;", "", "shouldFireListeners", "getShouldFireListeners", "()Z", "checkAllVisibility", "", "clearAd", "destroy", "getAdType", "getCreativeSizeDips", "Landroid/util/Size;", "getOverallVisibility", "getSize", "load", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onViewAdded", "child", "Landroid/view/View;", "onVisibilityChanged", "changedView", "visibility", "onWindowVisibilityChanged", "retrieveValuesFromAttributes", "Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerAttributes;", "theme", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "toBannerSize", "flexibleWidth", "flexibleHeight", "HeliumBannerAttributes", "HeliumBannerSize", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
/* loaded from: classes4.dex */
public final class HeliumBannerAd extends FrameLayout implements HeliumAd {
    private int availableHeightDips;
    private int availableWidthDips;

    @NotNull
    private final BannerController bannerController;

    @Nullable
    private HeliumBannerAdListener heliumBannerAdListener;

    @NotNull
    private final Keywords keywords;
    private int lastVisibility;
    private int lastWindowVisibility;

    @NotNull
    private String placementName;
    private boolean shouldFireListeners;

    @Nullable
    private HeliumBannerSize size;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerAttributes;", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME, "", "size", "", "flexibleWidth", "flexibleHeight", "(Ljava/lang/String;III)V", "getFlexibleHeight", "()I", "getFlexibleWidth", "getPlacementName", "()Ljava/lang/String;", "getSize", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class HeliumBannerAttributes {
        private final int flexibleHeight;
        private final int flexibleWidth;

        @Nullable
        private final String placementName;
        private final int size;

        public HeliumBannerAttributes(@Nullable String str, int i, int i2, int i3) {
            this.placementName = str;
            this.size = i;
            this.flexibleWidth = i2;
            this.flexibleHeight = i3;
        }

        public static /* synthetic */ HeliumBannerAttributes copy$default(HeliumBannerAttributes heliumBannerAttributes, String str, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = heliumBannerAttributes.placementName;
            }
            if ((i4 & 2) != 0) {
                i = heliumBannerAttributes.size;
            }
            if ((i4 & 4) != 0) {
                i2 = heliumBannerAttributes.flexibleWidth;
            }
            if ((i4 & 8) != 0) {
                i3 = heliumBannerAttributes.flexibleHeight;
            }
            return heliumBannerAttributes.copy(str, i, i2, i3);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getPlacementName() {
            return this.placementName;
        }

        /* renamed from: component2, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        /* renamed from: component3, reason: from getter */
        public final int getFlexibleWidth() {
            return this.flexibleWidth;
        }

        /* renamed from: component4, reason: from getter */
        public final int getFlexibleHeight() {
            return this.flexibleHeight;
        }

        @NotNull
        public final HeliumBannerAttributes copy(@Nullable String str, int size, int flexibleWidth, int flexibleHeight) {
            return new HeliumBannerAttributes(str, size, flexibleWidth, flexibleHeight);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeliumBannerAttributes)) {
                return false;
            }
            HeliumBannerAttributes heliumBannerAttributes = (HeliumBannerAttributes) other;
            return Intrinsics.areEqual(this.placementName, heliumBannerAttributes.placementName) && this.size == heliumBannerAttributes.size && this.flexibleWidth == heliumBannerAttributes.flexibleWidth && this.flexibleHeight == heliumBannerAttributes.flexibleHeight;
        }

        public final int getFlexibleHeight() {
            return this.flexibleHeight;
        }

        public final int getFlexibleWidth() {
            return this.flexibleWidth;
        }

        @Nullable
        public final String getPlacementName() {
            return this.placementName;
        }

        public final int getSize() {
            return this.size;
        }

        public int hashCode() {
            String str = this.placementName;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.size)) * 31) + Integer.hashCode(this.flexibleWidth)) * 31) + Integer.hashCode(this.flexibleHeight);
        }

        @NotNull
        public String toString() {
            return "HeliumBannerAttributes(placementName=" + this.placementName + ", size=" + this.size + ", flexibleWidth=" + this.flexibleWidth + ", flexibleHeight=" + this.flexibleHeight + ')';
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0013\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerSize;", "", "name", "", "width", "", "height", "isAdaptive", "", "(Ljava/lang/String;IIZ)V", "aspectRatio", "", "getAspectRatio", "()D", "getHeight", "()I", "()Z", "getName", "()Ljava/lang/String;", "getWidth", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class HeliumBannerSize {
        private final double aspectRatio;
        private final int height;
        private final boolean isAdaptive;

        @NotNull
        private final String name;
        private final int width;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        public static final HeliumBannerSize STANDARD = new HeliumBannerSize("STANDARD", 320, 50, false, 8, null);

        @JvmField
        @NotNull
        public static final HeliumBannerSize MEDIUM = new HeliumBannerSize("MEDIUM", 300, 250, false, 8, null);

        @JvmField
        @NotNull
        public static final HeliumBannerSize LEADERBOARD = new HeliumBannerSize("LEADERBOARD", 728, 90, false, 8, null);

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\tH\u0007J\n\u0010\u0015\u001a\u00020\u0016*\u00020\u0004R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerSize$Companion;", "", "()V", "LEADERBOARD", "Lcom/chartboost/heliumsdk/ad/HeliumBannerAd$HeliumBannerSize;", "MEDIUM", "STANDARD", "adaptive10x1", "width", "", "adaptive1x1", "adaptive1x2", "adaptive1x3", "adaptive1x4", "adaptive2x1", "adaptive4x1", "adaptive6x1", "adaptive8x1", "adaptive9x16", "bannerSize", "height", "asSize", "Landroid/util/Size;", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ HeliumBannerSize bannerSize$default(Companion companion, int i, int i2, int i3, Object obj) {
                if ((i3 & 2) != 0) {
                    i2 = 0;
                }
                return companion.bannerSize(i, i2);
            }

            @NotNull
            public final HeliumBannerSize adaptive10x1(int width) {
                return bannerSize(width, (int) (width / 10.0d));
            }

            @NotNull
            public final HeliumBannerSize adaptive1x1(int width) {
                return bannerSize(width, width);
            }

            @NotNull
            public final HeliumBannerSize adaptive1x2(int width) {
                return bannerSize(width, (int) (width * 2.0d));
            }

            @NotNull
            public final HeliumBannerSize adaptive1x3(int width) {
                return bannerSize(width, (int) (width * 3.0d));
            }

            @NotNull
            public final HeliumBannerSize adaptive1x4(int width) {
                return bannerSize(width, (int) (width * 4.0d));
            }

            @NotNull
            public final HeliumBannerSize adaptive2x1(int width) {
                return bannerSize(width, (int) (width / 2.0d));
            }

            @NotNull
            public final HeliumBannerSize adaptive4x1(int width) {
                return bannerSize(width, (int) (width / 4.0d));
            }

            @NotNull
            public final HeliumBannerSize adaptive6x1(int width) {
                return bannerSize(width, (int) (width / 6.0d));
            }

            @NotNull
            public final HeliumBannerSize adaptive8x1(int width) {
                return bannerSize(width, (int) (width / 8.0d));
            }

            @NotNull
            public final HeliumBannerSize adaptive9x16(int width) {
                return bannerSize(width, (int) ((width * 16.0d) / 9.0d));
            }

            @NotNull
            public final Size asSize(@NotNull HeliumBannerSize heliumBannerSize) {
                Intrinsics.checkNotNullParameter(heliumBannerSize, "<this>");
                return new Size(heliumBannerSize.getWidth(), heliumBannerSize.getHeight());
            }

            @JvmStatic
            @NotNull
            public final HeliumBannerSize bannerSize(int width, int height) {
                return new HeliumBannerSize("ADAPTIVE", width, height, true, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ HeliumBannerSize(String str, int i, int i2, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, i2, z);
        }

        @JvmStatic
        @NotNull
        public static final HeliumBannerSize bannerSize(int i, int i2) {
            return INSTANCE.bannerSize(i, i2);
        }

        public static /* synthetic */ HeliumBannerSize copy$default(HeliumBannerSize heliumBannerSize, String str, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = heliumBannerSize.name;
            }
            if ((i3 & 2) != 0) {
                i = heliumBannerSize.width;
            }
            if ((i3 & 4) != 0) {
                i2 = heliumBannerSize.height;
            }
            if ((i3 & 8) != 0) {
                z = heliumBannerSize.isAdaptive;
            }
            return heliumBannerSize.copy(str, i, i2, z);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component2, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* renamed from: component3, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getIsAdaptive() {
            return this.isAdaptive;
        }

        @NotNull
        public final HeliumBannerSize copy(@NotNull String name, int width, int height, boolean isAdaptive) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new HeliumBannerSize(name, width, height, isAdaptive);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeliumBannerSize)) {
                return false;
            }
            HeliumBannerSize heliumBannerSize = (HeliumBannerSize) other;
            return Intrinsics.areEqual(this.name, heliumBannerSize.name) && this.width == heliumBannerSize.width && this.height == heliumBannerSize.height && this.isAdaptive == heliumBannerSize.isAdaptive;
        }

        public final double getAspectRatio() {
            return this.aspectRatio;
        }

        public final int getHeight() {
            return this.height;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final int getWidth() {
            return this.width;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int iHashCode = ((((this.name.hashCode() * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31;
            boolean z = this.isAdaptive;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return iHashCode + i;
        }

        public final boolean isAdaptive() {
            return this.isAdaptive;
        }

        @NotNull
        public String toString() {
            return "HeliumBannerSize(name=" + this.name + ", width=" + this.width + ", height=" + this.height + ", isAdaptive=" + this.isAdaptive + ')';
        }

        private HeliumBannerSize(String str, int i, int i2, boolean z) {
            this.name = str;
            this.width = i;
            this.height = i2;
            this.isAdaptive = z;
            this.aspectRatio = (i2 == 0 || i == 0) ? AudioStats.AUDIO_AMPLITUDE_NONE : i / i2;
        }

        public /* synthetic */ HeliumBannerSize(String str, int i, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, i2, (i3 & 8) != 0 ? false : z);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeliumBannerAd(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void checkAllVisibility() {
        if (this.lastWindowVisibility == 0 && this.lastVisibility == 0) {
            this.bannerController.onHeliumBannerAdResumeRefresh();
        } else {
            this.bannerController.onHeliumBannerAdPauseRefresh();
        }
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getBannerController$annotations() {
    }

    private final int getOverallVisibility() {
        int visibility = getVisibility();
        int i = 0;
        for (ViewParent parent = getParent(); parent != null && i < 25; parent = parent.getParent()) {
            if (parent instanceof View) {
                View view = (View) parent;
                if (view.getVisibility() > visibility) {
                    visibility = view.getVisibility();
                }
            }
            if (visibility > 0) {
                return visibility;
            }
            i++;
        }
        return visibility;
    }

    public static /* synthetic */ void load$default(HeliumBannerAd heliumBannerAd, String str, HeliumBannerSize heliumBannerSize, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            heliumBannerSize = null;
        }
        heliumBannerAd.load(str, heliumBannerSize);
    }

    private final HeliumBannerAttributes retrieveValuesFromAttributes(Resources.Theme theme, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attrs, R.styleable.HeliumBannerAd, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "theme.obtainStyledAttrib…ble.HeliumBannerAd, 0, 0)");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.HeliumBannerAd_heliumPlacementName);
        int i = typedArrayObtainStyledAttributes.getInt(R.styleable.HeliumBannerAd_heliumBannerSize, -1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.HeliumBannerAd_heliumBannerFlexibleWidth, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.HeliumBannerAd_heliumBannerFlexibleHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        return new HeliumBannerAttributes(string, i, dimensionPixelSize, dimensionPixelSize2);
    }

    private final HeliumBannerSize toBannerSize(int i, int i2, int i3) {
        if (i == 0) {
            return HeliumBannerSize.STANDARD;
        }
        if (i == 1) {
            return HeliumBannerSize.MEDIUM;
        }
        if (i == 2) {
            return HeliumBannerSize.LEADERBOARD;
        }
        if (i == 4) {
            return HeliumBannerSize.INSTANCE.bannerSize(i2, i3);
        }
        LogController.INSTANCE.w("Size not defined, set to STANDARD by default");
        return HeliumBannerSize.STANDARD;
    }

    public final void clearAd() {
        this.bannerController.clearAd();
    }

    @Override // com.chartboost.heliumsdk.ad.HeliumAd
    public void destroy() {
        this.heliumBannerAdListener = null;
        this.bannerController.destroy();
    }

    @Override // com.chartboost.heliumsdk.ad.HeliumAd
    public int getAdType() {
        AdFormat.Companion companion = AdFormat.INSTANCE;
        Map<String, AdFormat> placementsToAdFormats = AppConfigStorage.INSTANCE.getPlacementsToAdFormats();
        return companion.toAdType(placementsToAdFormats != null ? placementsToAdFormats.get(getPlacementName()) : null);
    }

    public final int getAvailableHeightDips() {
        return this.availableHeightDips;
    }

    public final int getAvailableWidthDips() {
        return this.availableWidthDips;
    }

    @NotNull
    public final BannerController getBannerController() {
        return this.bannerController;
    }

    @NotNull
    public final Size getCreativeSizeDips() {
        return this.bannerController.getCreativeSizeDips$Helium_release(this.size);
    }

    @Nullable
    public final HeliumBannerAdListener getHeliumBannerAdListener() {
        if (this.heliumBannerAdListener == null) {
            LogController.INSTANCE.w("Banner listener is null on getHeliumBannerAdListener");
        }
        return this.heliumBannerAdListener;
    }

    @Override // com.chartboost.heliumsdk.ad.HeliumAd
    @NotNull
    public Keywords getKeywords() {
        return this.keywords;
    }

    @Override // com.chartboost.heliumsdk.ad.HeliumAd
    @NotNull
    public String getPlacementName() {
        return this.placementName;
    }

    public final boolean getShouldFireListeners() {
        return !this.bannerController.getShouldAutoRefresh();
    }

    @Nullable
    public final HeliumBannerSize getSize() {
        return this.size;
    }

    public final void load(@Nullable String str, @Nullable HeliumBannerSize size) {
        if (Intrinsics.areEqual(str, getPlacementName()) && Intrinsics.areEqual(this.size, size)) {
            load();
            return;
        }
        if (str == null) {
            str = getPlacementName();
        }
        this.placementName = str;
        if (size == null) {
            size = this.size;
        }
        this.size = size;
        this.bannerController.renewCachedAd$Helium_release();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iMax;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int i = 0;
        if (View.MeasureSpec.getSize(heightMeasureSpec) == 0 && size == 0) {
            this.availableWidthDips = 0;
            this.availableHeightDips = 0;
            return;
        }
        if (getParent() instanceof ViewGroup) {
            ViewParent parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            int childCount = viewGroup.getChildCount();
            int iMax2 = 0;
            iMax = 0;
            while (i < childCount) {
                View childAt = viewGroup.getChildAt(i);
                if (!Intrinsics.areEqual(childAt, this) && childAt.getVisibility() != 8) {
                    iMax2 = Math.max(iMax2, childAt.getMeasuredWidth());
                    iMax = Math.max(iMax, childAt.getMeasuredHeight());
                }
                i++;
            }
            i = iMax2;
        } else {
            iMax = 0;
        }
        float f = getContext().getResources().getDisplayMetrics().density;
        this.availableWidthDips = (int) Math.floor((((size - i) - getPaddingLeft()) - getPaddingRight()) / f);
        this.availableHeightDips = (int) Math.floor((((r10 - iMax) - getPaddingTop()) - getPaddingBottom()) / f);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(@Nullable View child) {
        super.onViewAdded(child);
        HeliumBannerAdListener heliumBannerAdListener = getHeliumBannerAdListener();
        if (heliumBannerAdListener != null) {
            heliumBannerAdListener.onAdViewAdded(getPlacementName(), child);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NotNull View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        int overallVisibility = getOverallVisibility();
        int i = this.lastVisibility;
        if (overallVisibility == i) {
            return;
        }
        if (overallVisibility == 8 && i == 4) {
            return;
        }
        if (overallVisibility == 4 && i == 8) {
            return;
        }
        this.lastVisibility = overallVisibility;
        checkAllVisibility();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        int i = this.lastWindowVisibility;
        if (visibility == i) {
            return;
        }
        if (visibility == 8 && i == 4) {
            return;
        }
        if (visibility == 4 && i == 8) {
            return;
        }
        this.lastWindowVisibility = visibility;
        checkAllVisibility();
    }

    public final void setHeliumBannerAdListener(@Nullable HeliumBannerAdListener heliumBannerAdListener) {
        this.heliumBannerAdListener = heliumBannerAdListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeliumBannerAd(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeliumBannerAd(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.keywords = new Keywords();
        this.placementName = "";
        this.bannerController = new BannerController(new WeakReference(this), null, null, 6, null);
        this.shouldFireListeners = true;
        this.lastWindowVisibility = getWindowVisibility();
        this.lastVisibility = getVisibility();
        if (!isInEditMode()) {
            setBackgroundColor(0);
        }
        if (attributeSet == null) {
            LogController.INSTANCE.e("Error creating HeliumBannerAd, make sure the attributes declared in the XML are correct");
            return;
        }
        Resources.Theme theme = context.getTheme();
        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
        HeliumBannerAttributes heliumBannerAttributesRetrieveValuesFromAttributes = retrieveValuesFromAttributes(theme, attributeSet);
        String placementName = heliumBannerAttributesRetrieveValuesFromAttributes.getPlacementName();
        String str = placementName != null ? placementName : "";
        int size = heliumBannerAttributesRetrieveValuesFromAttributes.getSize();
        if (size == -1) {
            LogController.INSTANCE.e("Error creating HeliumBannerAd, make sure the attributes declared in the XML are correct");
            return;
        }
        Dips dips = Dips.INSTANCE;
        this.size = toBannerSize(size, dips.pixelsToIntDips(heliumBannerAttributesRetrieveValuesFromAttributes.getFlexibleWidth(), context), dips.pixelsToIntDips(heliumBannerAttributesRetrieveValuesFromAttributes.getFlexibleHeight(), context));
        this.placementName = str;
    }

    @Override // com.chartboost.heliumsdk.ad.HeliumAd
    public void load() {
        this.bannerController.load();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeliumBannerAd(@NotNull Context context, @NotNull String placementName, @NotNull HeliumBannerSize size, @Nullable HeliumBannerAdListener heliumBannerAdListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(size, "size");
        this.keywords = new Keywords();
        this.placementName = "";
        this.bannerController = new BannerController(new WeakReference(this), null, null, 6, null);
        this.shouldFireListeners = true;
        this.lastWindowVisibility = getWindowVisibility();
        this.lastVisibility = getVisibility();
        if (!isInEditMode()) {
            setBackgroundColor(0);
        }
        this.placementName = placementName;
        this.size = size;
        this.heliumBannerAdListener = heliumBannerAdListener;
    }
}
