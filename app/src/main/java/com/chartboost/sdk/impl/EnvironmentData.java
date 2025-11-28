package com.chartboost.sdk.impl;

import android.os.SystemClock;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b;\n\u0002\u0010\t\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BÇ\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001f\u001a\u00020\t\u0012\b\b\u0002\u0010 \u001a\u00020\u0002\u0012\b\b\u0002\u0010\"\u001a\u00020\u0002\u0012\b\b\u0002\u0010$\u001a\u00020\u0002\u0012\b\b\u0002\u0010&\u001a\u00020\u0002\u0012\b\b\u0002\u0010)\u001a\u00020\u0002\u0012\b\b\u0002\u0010,\u001a\u00020\u0002\u0012\b\b\u0002\u0010.\u001a\u00020\u0002\u0012\b\b\u0002\u00101\u001a\u00020\u0002\u0012\b\b\u0002\u00104\u001a\u00020\u0002\u0012\b\b\u0002\u00105\u001a\u00020\u0002\u0012\b\b\u0002\u00106\u001a\u00020\u0002\u0012\b\b\u0002\u00109\u001a\u00020\u0002\u0012\b\b\u0002\u0010;\u001a\u00020\u0002\u0012\b\b\u0002\u0010<\u001a\u00020\u0002\u0012\b\b\u0002\u0010=\u001a\u00020\u0005\u0012\b\b\u0002\u0010?\u001a\u00020\t\u0012\b\b\u0002\u0010A\u001a\u00020\u0005\u0012\b\b\u0002\u0010C\u001a\u00020\t\u0012\b\b\u0002\u0010D\u001a\u00020\u0005\u0012\b\b\u0002\u0010H\u001a\u00020E\u0012\b\b\u0002\u0010J\u001a\u00020E\u0012\b\b\u0002\u0010L\u001a\u00020\u0005\u0012\b\b\u0002\u0010O\u001a\u00020\u0005\u0012\b\b\u0002\u0010P\u001a\u00020\u0005\u0012\b\b\u0002\u0010Q\u001a\u00020E\u0012\b\b\u0002\u0010S\u001a\u00020E¢\u0006\u0004\bT\u0010UJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\f\u0010\u0004R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0004R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0017\u0010\u001f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0010\u0010\u001eR\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u0019\u0010\u0004R\u0017\u0010\"\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b\u001c\u0010\u0004R\u0017\u0010)\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\r\u001a\u0004\b(\u0010\u0004R\u0017\u0010,\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\r\u001a\u0004\b+\u0010\u0004R\u0017\u0010.\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\r\u001a\u0004\b-\u0010\u0004R\u0017\u00101\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\r\u001a\u0004\b0\u0010\u0004R\u0017\u00104\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\r\u001a\u0004\b3\u0010\u0004R\u0017\u00105\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\r\u001a\u0004\b*\u0010\u0004R\u0017\u00106\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\r\u001a\u0004\b/\u0010\u0004R\u0017\u00109\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010\r\u001a\u0004\b8\u0010\u0004R\u0017\u0010;\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010\r\u001a\u0004\b'\u0010\u0004R\u0017\u0010<\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\r\u001a\u0004\b:\u0010\u0004R\u0017\u0010=\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b3\u0010\u0011\u001a\u0004\b#\u0010\u0007R\u0017\u0010?\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b>\u0010\u001d\u001a\u0004\b%\u0010\u001eR\u0017\u0010A\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b8\u0010\u0011\u001a\u0004\b@\u0010\u0007R\u0017\u0010C\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bB\u0010\u001d\u001a\u0004\b7\u0010\u001eR\u0017\u0010D\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b@\u0010\u0011\u001a\u0004\b!\u0010\u0007R\u0017\u0010H\u001a\u00020E8\u0006¢\u0006\f\n\u0004\b\u0012\u0010F\u001a\u0004\b>\u0010GR\u0017\u0010J\u001a\u00020E8\u0006¢\u0006\f\n\u0004\bI\u0010F\u001a\u0004\b2\u0010GR\u0017\u0010L\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\bK\u0010\u0007R\u0017\u0010O\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bM\u0010\u0011\u001a\u0004\bN\u0010\u0007R\u0017\u0010P\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bK\u0010\u0011\u001a\u0004\bM\u0010\u0007R\u0017\u0010Q\u001a\u00020E8\u0006¢\u0006\f\n\u0004\bN\u0010F\u001a\u0004\bI\u0010GR\u0017\u0010S\u001a\u00020E8\u0006¢\u0006\f\n\u0004\bR\u0010F\u001a\u0004\bB\u0010G¨\u0006V"}, d2 = {"Lcom/chartboost/sdk/impl/i4;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "B", JsonStorageKeyNames.SESSION_ID_KEY, "b", "I", "z", "sessionCount", "c", com.thinkup.expressad.videocommon.oo.m.ooo, "d", "getAppVersion", "appVersion", "e", "g", "chartboostSdkVersion", "f", "Z", "()Z", "chartboostSdkAutocacheEnabled", "chartboostSdkGdpr", CmcdData.STREAMING_FORMAT_HLS, "chartboostSdkCcpa", "i", "chartboostSdkCoppa", "j", "chartboostSdkLgpd", "k", "m", "deviceId", "l", "p", "deviceMake", "q", "deviceModel", "n", IVideoEventLogger.LOG_CALLBACK_TIME, "deviceOsVersion", "o", com.kuaishou.weapon.p0.t.i, "devicePlatform", "deviceCountry", "deviceLanguage", "r", SRStrategy.MEDIAINFO_KEY_WIDTH, "deviceTimezone", "s", "deviceConnectionType", "deviceOrientation", "deviceBatteryLevel", "v", "deviceChargingStatus", TextureRenderKeys.KEY_IS_Y, "deviceVolume", TextureRenderKeys.KEY_IS_X, "deviceMute", "deviceAudioOutput", "", "J", "()J", "deviceStorage", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "deviceLowMemoryWarning", "D", "sessionImpressionInterstitialCount", "C", ExifInterface.LONGITUDE_EAST, "sessionImpressionRewardedCount", "sessionImpressionBannerCount", "sessionDuration", "F", "deviceUpTime", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZIZIJJIIIJJ)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.i4, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class EnvironmentData {

    /* renamed from: A, reason: from kotlin metadata and from toString */
    public final long deviceLowMemoryWarning;

    /* renamed from: B, reason: from kotlin metadata and from toString */
    public final int sessionImpressionInterstitialCount;

    /* renamed from: C, reason: from kotlin metadata and from toString */
    public final int sessionImpressionRewardedCount;

    /* renamed from: D, reason: from kotlin metadata and from toString */
    public final int sessionImpressionBannerCount;

    /* renamed from: E, reason: from kotlin metadata and from toString */
    public final long sessionDuration;

    /* renamed from: F, reason: from kotlin metadata and from toString */
    public final long deviceUpTime;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int sessionCount;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String appId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String appVersion;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String chartboostSdkVersion;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean chartboostSdkAutocacheEnabled;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String chartboostSdkGdpr;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String chartboostSdkCcpa;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String chartboostSdkCoppa;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String chartboostSdkLgpd;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceId;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceMake;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceModel;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceOsVersion;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final String devicePlatform;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceCountry;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceLanguage;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceTimezone;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceConnectionType;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceOrientation;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final int deviceBatteryLevel;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final boolean deviceChargingStatus;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    public final int deviceVolume;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    public final boolean deviceMute;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    public final int deviceAudioOutput;

    /* renamed from: z, reason: from kotlin metadata and from toString */
    public final long deviceStorage;

    public EnvironmentData() {
        this(null, 0, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 0, false, 0, 0L, 0L, 0, 0, 0, 0L, 0L, -1, null);
    }

    /* renamed from: A, reason: from getter */
    public final long getSessionDuration() {
        return this.sessionDuration;
    }

    @NotNull
    /* renamed from: B, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* renamed from: C, reason: from getter */
    public final int getSessionImpressionBannerCount() {
        return this.sessionImpressionBannerCount;
    }

    /* renamed from: D, reason: from getter */
    public final int getSessionImpressionInterstitialCount() {
        return this.sessionImpressionInterstitialCount;
    }

    /* renamed from: E, reason: from getter */
    public final int getSessionImpressionRewardedCount() {
        return this.sessionImpressionRewardedCount;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getChartboostSdkAutocacheEnabled() {
        return this.chartboostSdkAutocacheEnabled;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getChartboostSdkCcpa() {
        return this.chartboostSdkCcpa;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getChartboostSdkCoppa() {
        return this.chartboostSdkCoppa;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getChartboostSdkGdpr() {
        return this.chartboostSdkGdpr;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnvironmentData)) {
            return false;
        }
        EnvironmentData environmentData = (EnvironmentData) other;
        return Intrinsics.areEqual(this.sessionId, environmentData.sessionId) && this.sessionCount == environmentData.sessionCount && Intrinsics.areEqual(this.appId, environmentData.appId) && Intrinsics.areEqual(this.appVersion, environmentData.appVersion) && Intrinsics.areEqual(this.chartboostSdkVersion, environmentData.chartboostSdkVersion) && this.chartboostSdkAutocacheEnabled == environmentData.chartboostSdkAutocacheEnabled && Intrinsics.areEqual(this.chartboostSdkGdpr, environmentData.chartboostSdkGdpr) && Intrinsics.areEqual(this.chartboostSdkCcpa, environmentData.chartboostSdkCcpa) && Intrinsics.areEqual(this.chartboostSdkCoppa, environmentData.chartboostSdkCoppa) && Intrinsics.areEqual(this.chartboostSdkLgpd, environmentData.chartboostSdkLgpd) && Intrinsics.areEqual(this.deviceId, environmentData.deviceId) && Intrinsics.areEqual(this.deviceMake, environmentData.deviceMake) && Intrinsics.areEqual(this.deviceModel, environmentData.deviceModel) && Intrinsics.areEqual(this.deviceOsVersion, environmentData.deviceOsVersion) && Intrinsics.areEqual(this.devicePlatform, environmentData.devicePlatform) && Intrinsics.areEqual(this.deviceCountry, environmentData.deviceCountry) && Intrinsics.areEqual(this.deviceLanguage, environmentData.deviceLanguage) && Intrinsics.areEqual(this.deviceTimezone, environmentData.deviceTimezone) && Intrinsics.areEqual(this.deviceConnectionType, environmentData.deviceConnectionType) && Intrinsics.areEqual(this.deviceOrientation, environmentData.deviceOrientation) && this.deviceBatteryLevel == environmentData.deviceBatteryLevel && this.deviceChargingStatus == environmentData.deviceChargingStatus && this.deviceVolume == environmentData.deviceVolume && this.deviceMute == environmentData.deviceMute && this.deviceAudioOutput == environmentData.deviceAudioOutput && this.deviceStorage == environmentData.deviceStorage && this.deviceLowMemoryWarning == environmentData.deviceLowMemoryWarning && this.sessionImpressionInterstitialCount == environmentData.sessionImpressionInterstitialCount && this.sessionImpressionRewardedCount == environmentData.sessionImpressionRewardedCount && this.sessionImpressionBannerCount == environmentData.sessionImpressionBannerCount && this.sessionDuration == environmentData.sessionDuration && this.deviceUpTime == environmentData.deviceUpTime;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getChartboostSdkLgpd() {
        return this.chartboostSdkLgpd;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getChartboostSdkVersion() {
        return this.chartboostSdkVersion;
    }

    /* renamed from: h, reason: from getter */
    public final int getDeviceAudioOutput() {
        return this.deviceAudioOutput;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((((this.sessionId.hashCode() * 31) + Integer.hashCode(this.sessionCount)) * 31) + this.appId.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.chartboostSdkVersion.hashCode()) * 31;
        boolean z = this.chartboostSdkAutocacheEnabled;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iHashCode2 = (((((((((((((((((((((((((((((((iHashCode + i) * 31) + this.chartboostSdkGdpr.hashCode()) * 31) + this.chartboostSdkCcpa.hashCode()) * 31) + this.chartboostSdkCoppa.hashCode()) * 31) + this.chartboostSdkLgpd.hashCode()) * 31) + this.deviceId.hashCode()) * 31) + this.deviceMake.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + this.deviceOsVersion.hashCode()) * 31) + this.devicePlatform.hashCode()) * 31) + this.deviceCountry.hashCode()) * 31) + this.deviceLanguage.hashCode()) * 31) + this.deviceTimezone.hashCode()) * 31) + this.deviceConnectionType.hashCode()) * 31) + this.deviceOrientation.hashCode()) * 31) + Integer.hashCode(this.deviceBatteryLevel)) * 31;
        boolean z2 = this.deviceChargingStatus;
        int i2 = z2;
        if (z2 != 0) {
            i2 = 1;
        }
        int iHashCode3 = (((iHashCode2 + i2) * 31) + Integer.hashCode(this.deviceVolume)) * 31;
        boolean z3 = this.deviceMute;
        return ((((((((((((((((iHashCode3 + (z3 ? 1 : z3 ? 1 : 0)) * 31) + Integer.hashCode(this.deviceAudioOutput)) * 31) + Long.hashCode(this.deviceStorage)) * 31) + Long.hashCode(this.deviceLowMemoryWarning)) * 31) + Integer.hashCode(this.sessionImpressionInterstitialCount)) * 31) + Integer.hashCode(this.sessionImpressionRewardedCount)) * 31) + Integer.hashCode(this.sessionImpressionBannerCount)) * 31) + Long.hashCode(this.sessionDuration)) * 31) + Long.hashCode(this.deviceUpTime);
    }

    /* renamed from: i, reason: from getter */
    public final int getDeviceBatteryLevel() {
        return this.deviceBatteryLevel;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getDeviceChargingStatus() {
        return this.deviceChargingStatus;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getDeviceConnectionType() {
        return this.deviceConnectionType;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getDeviceCountry() {
        return this.deviceCountry;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getDeviceLanguage() {
        return this.deviceLanguage;
    }

    /* renamed from: o, reason: from getter */
    public final long getDeviceLowMemoryWarning() {
        return this.deviceLowMemoryWarning;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final String getDeviceMake() {
        return this.deviceMake;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getDeviceMute() {
        return this.deviceMute;
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final String getDeviceOrientation() {
        return this.deviceOrientation;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final String getDeviceOsVersion() {
        return this.deviceOsVersion;
    }

    @NotNull
    public String toString() {
        return "EnvironmentData(sessionId=" + this.sessionId + ", sessionCount=" + this.sessionCount + ", appId=" + this.appId + ", appVersion=" + this.appVersion + ", chartboostSdkVersion=" + this.chartboostSdkVersion + ", chartboostSdkAutocacheEnabled=" + this.chartboostSdkAutocacheEnabled + ", chartboostSdkGdpr=" + this.chartboostSdkGdpr + ", chartboostSdkCcpa=" + this.chartboostSdkCcpa + ", chartboostSdkCoppa=" + this.chartboostSdkCoppa + ", chartboostSdkLgpd=" + this.chartboostSdkLgpd + ", deviceId=" + this.deviceId + ", deviceMake=" + this.deviceMake + ", deviceModel=" + this.deviceModel + ", deviceOsVersion=" + this.deviceOsVersion + ", devicePlatform=" + this.devicePlatform + ", deviceCountry=" + this.deviceCountry + ", deviceLanguage=" + this.deviceLanguage + ", deviceTimezone=" + this.deviceTimezone + ", deviceConnectionType=" + this.deviceConnectionType + ", deviceOrientation=" + this.deviceOrientation + ", deviceBatteryLevel=" + this.deviceBatteryLevel + ", deviceChargingStatus=" + this.deviceChargingStatus + ", deviceVolume=" + this.deviceVolume + ", deviceMute=" + this.deviceMute + ", deviceAudioOutput=" + this.deviceAudioOutput + ", deviceStorage=" + this.deviceStorage + ", deviceLowMemoryWarning=" + this.deviceLowMemoryWarning + ", sessionImpressionInterstitialCount=" + this.sessionImpressionInterstitialCount + ", sessionImpressionRewardedCount=" + this.sessionImpressionRewardedCount + ", sessionImpressionBannerCount=" + this.sessionImpressionBannerCount + ", sessionDuration=" + this.sessionDuration + ", deviceUpTime=" + this.deviceUpTime + ')';
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final String getDevicePlatform() {
        return this.devicePlatform;
    }

    /* renamed from: v, reason: from getter */
    public final long getDeviceStorage() {
        return this.deviceStorage;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final String getDeviceTimezone() {
        return this.deviceTimezone;
    }

    /* renamed from: x, reason: from getter */
    public final long getDeviceUpTime() {
        return this.deviceUpTime;
    }

    /* renamed from: y, reason: from getter */
    public final int getDeviceVolume() {
        return this.deviceVolume;
    }

    /* renamed from: z, reason: from getter */
    public final int getSessionCount() {
        return this.sessionCount;
    }

    public EnvironmentData(@NotNull String sessionId, int i, @NotNull String appId, @NotNull String appVersion, @NotNull String chartboostSdkVersion, boolean z, @NotNull String chartboostSdkGdpr, @NotNull String chartboostSdkCcpa, @NotNull String chartboostSdkCoppa, @NotNull String chartboostSdkLgpd, @NotNull String deviceId, @NotNull String deviceMake, @NotNull String deviceModel, @NotNull String deviceOsVersion, @NotNull String devicePlatform, @NotNull String deviceCountry, @NotNull String deviceLanguage, @NotNull String deviceTimezone, @NotNull String deviceConnectionType, @NotNull String deviceOrientation, int i2, boolean z2, int i3, boolean z3, int i4, long j, long j2, int i5, int i6, int i7, long j3, long j4) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(chartboostSdkVersion, "chartboostSdkVersion");
        Intrinsics.checkNotNullParameter(chartboostSdkGdpr, "chartboostSdkGdpr");
        Intrinsics.checkNotNullParameter(chartboostSdkCcpa, "chartboostSdkCcpa");
        Intrinsics.checkNotNullParameter(chartboostSdkCoppa, "chartboostSdkCoppa");
        Intrinsics.checkNotNullParameter(chartboostSdkLgpd, "chartboostSdkLgpd");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(deviceMake, "deviceMake");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceOsVersion, "deviceOsVersion");
        Intrinsics.checkNotNullParameter(devicePlatform, "devicePlatform");
        Intrinsics.checkNotNullParameter(deviceCountry, "deviceCountry");
        Intrinsics.checkNotNullParameter(deviceLanguage, "deviceLanguage");
        Intrinsics.checkNotNullParameter(deviceTimezone, "deviceTimezone");
        Intrinsics.checkNotNullParameter(deviceConnectionType, "deviceConnectionType");
        Intrinsics.checkNotNullParameter(deviceOrientation, "deviceOrientation");
        this.sessionId = sessionId;
        this.sessionCount = i;
        this.appId = appId;
        this.appVersion = appVersion;
        this.chartboostSdkVersion = chartboostSdkVersion;
        this.chartboostSdkAutocacheEnabled = z;
        this.chartboostSdkGdpr = chartboostSdkGdpr;
        this.chartboostSdkCcpa = chartboostSdkCcpa;
        this.chartboostSdkCoppa = chartboostSdkCoppa;
        this.chartboostSdkLgpd = chartboostSdkLgpd;
        this.deviceId = deviceId;
        this.deviceMake = deviceMake;
        this.deviceModel = deviceModel;
        this.deviceOsVersion = deviceOsVersion;
        this.devicePlatform = devicePlatform;
        this.deviceCountry = deviceCountry;
        this.deviceLanguage = deviceLanguage;
        this.deviceTimezone = deviceTimezone;
        this.deviceConnectionType = deviceConnectionType;
        this.deviceOrientation = deviceOrientation;
        this.deviceBatteryLevel = i2;
        this.deviceChargingStatus = z2;
        this.deviceVolume = i3;
        this.deviceMute = z3;
        this.deviceAudioOutput = i4;
        this.deviceStorage = j;
        this.deviceLowMemoryWarning = j2;
        this.sessionImpressionInterstitialCount = i5;
        this.sessionImpressionRewardedCount = i6;
        this.sessionImpressionBannerCount = i7;
        this.sessionDuration = j3;
        this.deviceUpTime = j4;
    }

    public /* synthetic */ EnvironmentData(String str, int i, String str2, String str3, String str4, boolean z, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, int i2, boolean z2, int i3, boolean z3, int i4, long j, long j2, int i5, int i6, int i7, long j3, long j4, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? "not available" : str, (i8 & 2) != 0 ? 0 : i, (i8 & 4) != 0 ? "not available" : str2, (i8 & 8) != 0 ? "not available" : str3, (i8 & 16) != 0 ? "not available" : str4, (i8 & 32) != 0 ? false : z, (i8 & 64) != 0 ? "not available" : str5, (i8 & 128) != 0 ? "not available" : str6, (i8 & 256) != 0 ? "not available" : str7, (i8 & 512) != 0 ? "not available" : str8, (i8 & 1024) != 0 ? "not available" : str9, (i8 & 2048) != 0 ? "not available" : str10, (i8 & 4096) != 0 ? "not available" : str11, (i8 & 8192) != 0 ? "not available" : str12, (i8 & 16384) != 0 ? "not available" : str13, (i8 & 32768) != 0 ? "not available" : str14, (i8 & 65536) != 0 ? "not available" : str15, (i8 & 131072) != 0 ? "not available" : str16, (i8 & 262144) != 0 ? "not available" : str17, (i8 & 524288) == 0 ? str18 : "not available", (i8 & 1048576) != 0 ? 0 : i2, (i8 & 2097152) != 0 ? false : z2, (i8 & 4194304) != 0 ? 0 : i3, (i8 & 8388608) != 0 ? false : z3, (i8 & 16777216) != 0 ? 0 : i4, (i8 & 33554432) != 0 ? 0L : j, (i8 & 67108864) != 0 ? 0L : j2, (i8 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? 0 : i5, (i8 & 268435456) != 0 ? 0 : i6, (i8 & 536870912) != 0 ? 0 : i7, (i8 & 1073741824) == 0 ? j3 : 0L, (i8 & Integer.MIN_VALUE) != 0 ? SystemClock.uptimeMillis() : j4);
    }
}
