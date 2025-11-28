package com.chartboost.sdk.impl;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.OutOfContextTestingActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u0017\u001a\u00020\u0012\u0012\u0006\u0010\u001d\u001a\u00020\u0018\u0012\u0006\u0010#\u001a\u00020\u001e\u0012\u0006\u0010(\u001a\u00020$\u0012\u0006\u0010-\u001a\u00020)\u0012\u0006\u00102\u001a\u00020.\u0012\u0006\u00107\u001a\u000203\u0012\u0006\u0010<\u001a\u000208\u0012\u0006\u0010B\u001a\u00020=\u0012\u0006\u0010H\u001a\u00020C\u0012\u0006\u0010L\u001a\u00020I\u0012\u0006\u0010P\u001a\u00020M\u0012\u0006\u0010S\u001a\u00020\u0002\u0012\u0006\u0010W\u001a\u00020T\u0012\u0006\u0010[\u001a\u00020X\u0012\u0006\u0010_\u001a\u00020\\\u0012\u0006\u0010c\u001a\u00020`¢\u0006\u0004\bd\u0010eJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010(\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010-\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b!\u0010*\u001a\u0004\b+\u0010,R\u0017\u00102\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\b0\u00101R\u0017\u00107\u001a\u0002038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b\u001f\u00106R\u0017\u0010<\u001a\u0002088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b4\u0010;R\u0017\u0010B\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010H\u001a\u00020C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010L\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bF\u0010J\u001a\u0004\b\u0013\u0010KR\u0017\u0010P\u001a\u00020M8\u0006¢\u0006\f\n\u0004\b\u0015\u0010N\u001a\u0004\b\r\u0010OR\u0017\u0010S\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bQ\u0010\u0004R\u0017\u0010W\u001a\u00020T8\u0006¢\u0006\f\n\u0004\b+\u0010U\u001a\u0004\b>\u0010VR\u0017\u0010[\u001a\u00020X8\u0006¢\u0006\f\n\u0004\b0\u0010Y\u001a\u0004\bD\u0010ZR\u0017\u0010_\u001a\u00020\\8\u0006¢\u0006\f\n\u0004\b\u000f\u0010]\u001a\u0004\b\u0019\u0010^R\u0017\u0010c\u001a\u00020`8\u0006¢\u0006\f\n\u0004\b@\u0010a\u001a\u0004\b9\u0010b¨\u0006f"}, d2 = {"Lcom/chartboost/sdk/impl/e6;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/chartboost/sdk/impl/za;", "a", "Lcom/chartboost/sdk/impl/za;", "q", "()Lcom/chartboost/sdk/impl/za;", "urlResolver", "Lcom/chartboost/sdk/impl/w6;", "b", "Lcom/chartboost/sdk/impl/w6;", "m", "()Lcom/chartboost/sdk/impl/w6;", "intentResolver", "Lcom/chartboost/sdk/impl/c3;", "c", "Lcom/chartboost/sdk/impl/c3;", "e", "()Lcom/chartboost/sdk/impl/c3;", "clickRequest", "Lcom/chartboost/sdk/impl/f3;", "d", "Lcom/chartboost/sdk/impl/f3;", "f", "()Lcom/chartboost/sdk/impl/f3;", "clickTracking", "Lcom/chartboost/sdk/impl/k3;", "Lcom/chartboost/sdk/impl/k3;", "g", "()Lcom/chartboost/sdk/impl/k3;", "completeRequest", "Lcom/chartboost/sdk/impl/k6;", "Lcom/chartboost/sdk/impl/k6;", "o", "()Lcom/chartboost/sdk/impl/k6;", "mediaType", "Lcom/chartboost/sdk/impl/s7;", "Lcom/chartboost/sdk/impl/s7;", "p", "()Lcom/chartboost/sdk/impl/s7;", "openMeasurementImpressionCallback", "Lcom/chartboost/sdk/impl/y0;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/chartboost/sdk/impl/y0;", "()Lcom/chartboost/sdk/impl/y0;", "appRequest", "Lcom/chartboost/sdk/impl/g4;", "i", "Lcom/chartboost/sdk/impl/g4;", "()Lcom/chartboost/sdk/impl/g4;", "downloader", "Lcom/chartboost/sdk/impl/o2;", "j", "Lcom/chartboost/sdk/impl/o2;", "r", "()Lcom/chartboost/sdk/impl/o2;", "viewProtocol", "Lcom/chartboost/sdk/impl/d6;", "k", "Lcom/chartboost/sdk/impl/d6;", "l", "()Lcom/chartboost/sdk/impl/d6;", "impressionCounter", "Lcom/chartboost/sdk/impl/v;", "Lcom/chartboost/sdk/impl/v;", "()Lcom/chartboost/sdk/impl/v;", OutOfContextTestingActivity.AD_UNIT_KEY, "Lcom/chartboost/sdk/impl/u;", "Lcom/chartboost/sdk/impl/u;", "()Lcom/chartboost/sdk/impl/u;", "adTypeTraits", "n", "Ljava/lang/String;", "location", "Lcom/chartboost/sdk/impl/j6;", "Lcom/chartboost/sdk/impl/j6;", "()Lcom/chartboost/sdk/impl/j6;", "impressionCallback", "Lcom/chartboost/sdk/impl/x5;", "Lcom/chartboost/sdk/impl/x5;", "()Lcom/chartboost/sdk/impl/x5;", "impressionClickCallback", "Lcom/chartboost/sdk/impl/j0;", "Lcom/chartboost/sdk/impl/j0;", "()Lcom/chartboost/sdk/impl/j0;", "adUnitRendererImpressionCallback", "Lcom/chartboost/sdk/impl/m4;", "Lcom/chartboost/sdk/impl/m4;", "()Lcom/chartboost/sdk/impl/m4;", "eventTracker", "<init>", "(Lcom/chartboost/sdk/impl/za;Lcom/chartboost/sdk/impl/w6;Lcom/chartboost/sdk/impl/c3;Lcom/chartboost/sdk/impl/f3;Lcom/chartboost/sdk/impl/k3;Lcom/chartboost/sdk/impl/k6;Lcom/chartboost/sdk/impl/s7;Lcom/chartboost/sdk/impl/y0;Lcom/chartboost/sdk/impl/g4;Lcom/chartboost/sdk/impl/o2;Lcom/chartboost/sdk/impl/d6;Lcom/chartboost/sdk/impl/v;Lcom/chartboost/sdk/impl/u;Ljava/lang/String;Lcom/chartboost/sdk/impl/j6;Lcom/chartboost/sdk/impl/x5;Lcom/chartboost/sdk/impl/j0;Lcom/chartboost/sdk/impl/m4;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.e6, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class ImpressionDependency {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final za urlResolver;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final w6 intentResolver;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final c3 clickRequest;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final f3 clickTracking;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final k3 completeRequest;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final k6 mediaType;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final s7 openMeasurementImpressionCallback;

    /* renamed from: h, reason: from toString */
    @NotNull
    public final AppRequest appRequest;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final g4 downloader;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final o2 viewProtocol;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImpressionCounter impressionCounter;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AdUnit adUnit;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final u adTypeTraits;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String location;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final j6 impressionCallback;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final x5 impressionClickCallback;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final j0 adUnitRendererImpressionCallback;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final m4 eventTracker;

    public ImpressionDependency(@NotNull za urlResolver, @NotNull w6 intentResolver, @NotNull c3 clickRequest, @NotNull f3 clickTracking, @NotNull k3 completeRequest, @NotNull k6 mediaType, @NotNull s7 openMeasurementImpressionCallback, @NotNull AppRequest appRequest, @NotNull g4 downloader, @NotNull o2 viewProtocol, @NotNull ImpressionCounter impressionCounter, @NotNull AdUnit adUnit, @NotNull u adTypeTraits, @NotNull String location, @NotNull j6 impressionCallback, @NotNull x5 impressionClickCallback, @NotNull j0 adUnitRendererImpressionCallback, @NotNull m4 eventTracker) {
        Intrinsics.checkNotNullParameter(urlResolver, "urlResolver");
        Intrinsics.checkNotNullParameter(intentResolver, "intentResolver");
        Intrinsics.checkNotNullParameter(clickRequest, "clickRequest");
        Intrinsics.checkNotNullParameter(clickTracking, "clickTracking");
        Intrinsics.checkNotNullParameter(completeRequest, "completeRequest");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(openMeasurementImpressionCallback, "openMeasurementImpressionCallback");
        Intrinsics.checkNotNullParameter(appRequest, "appRequest");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        Intrinsics.checkNotNullParameter(viewProtocol, "viewProtocol");
        Intrinsics.checkNotNullParameter(impressionCounter, "impressionCounter");
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adTypeTraits, "adTypeTraits");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(impressionCallback, "impressionCallback");
        Intrinsics.checkNotNullParameter(impressionClickCallback, "impressionClickCallback");
        Intrinsics.checkNotNullParameter(adUnitRendererImpressionCallback, "adUnitRendererImpressionCallback");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        this.urlResolver = urlResolver;
        this.intentResolver = intentResolver;
        this.clickRequest = clickRequest;
        this.clickTracking = clickTracking;
        this.completeRequest = completeRequest;
        this.mediaType = mediaType;
        this.openMeasurementImpressionCallback = openMeasurementImpressionCallback;
        this.appRequest = appRequest;
        this.downloader = downloader;
        this.viewProtocol = viewProtocol;
        this.impressionCounter = impressionCounter;
        this.adUnit = adUnit;
        this.adTypeTraits = adTypeTraits;
        this.location = location;
        this.impressionCallback = impressionCallback;
        this.impressionClickCallback = impressionClickCallback;
        this.adUnitRendererImpressionCallback = adUnitRendererImpressionCallback;
        this.eventTracker = eventTracker;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final u getAdTypeTraits() {
        return this.adTypeTraits;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AdUnit getAdUnit() {
        return this.adUnit;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final j0 getAdUnitRendererImpressionCallback() {
        return this.adUnitRendererImpressionCallback;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final AppRequest getAppRequest() {
        return this.appRequest;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final c3 getClickRequest() {
        return this.clickRequest;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImpressionDependency)) {
            return false;
        }
        ImpressionDependency impressionDependency = (ImpressionDependency) other;
        return Intrinsics.areEqual(this.urlResolver, impressionDependency.urlResolver) && Intrinsics.areEqual(this.intentResolver, impressionDependency.intentResolver) && Intrinsics.areEqual(this.clickRequest, impressionDependency.clickRequest) && Intrinsics.areEqual(this.clickTracking, impressionDependency.clickTracking) && Intrinsics.areEqual(this.completeRequest, impressionDependency.completeRequest) && this.mediaType == impressionDependency.mediaType && Intrinsics.areEqual(this.openMeasurementImpressionCallback, impressionDependency.openMeasurementImpressionCallback) && Intrinsics.areEqual(this.appRequest, impressionDependency.appRequest) && Intrinsics.areEqual(this.downloader, impressionDependency.downloader) && Intrinsics.areEqual(this.viewProtocol, impressionDependency.viewProtocol) && Intrinsics.areEqual(this.impressionCounter, impressionDependency.impressionCounter) && Intrinsics.areEqual(this.adUnit, impressionDependency.adUnit) && Intrinsics.areEqual(this.adTypeTraits, impressionDependency.adTypeTraits) && Intrinsics.areEqual(this.location, impressionDependency.location) && Intrinsics.areEqual(this.impressionCallback, impressionDependency.impressionCallback) && Intrinsics.areEqual(this.impressionClickCallback, impressionDependency.impressionClickCallback) && Intrinsics.areEqual(this.adUnitRendererImpressionCallback, impressionDependency.adUnitRendererImpressionCallback) && Intrinsics.areEqual(this.eventTracker, impressionDependency.eventTracker);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final f3 getClickTracking() {
        return this.clickTracking;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final k3 getCompleteRequest() {
        return this.completeRequest;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final g4 getDownloader() {
        return this.downloader;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((this.urlResolver.hashCode() * 31) + this.intentResolver.hashCode()) * 31) + this.clickRequest.hashCode()) * 31) + this.clickTracking.hashCode()) * 31) + this.completeRequest.hashCode()) * 31) + this.mediaType.hashCode()) * 31) + this.openMeasurementImpressionCallback.hashCode()) * 31) + this.appRequest.hashCode()) * 31) + this.downloader.hashCode()) * 31) + this.viewProtocol.hashCode()) * 31) + this.impressionCounter.hashCode()) * 31) + this.adUnit.hashCode()) * 31) + this.adTypeTraits.hashCode()) * 31) + this.location.hashCode()) * 31) + this.impressionCallback.hashCode()) * 31) + this.impressionClickCallback.hashCode()) * 31) + this.adUnitRendererImpressionCallback.hashCode()) * 31) + this.eventTracker.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final m4 getEventTracker() {
        return this.eventTracker;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final j6 getImpressionCallback() {
        return this.impressionCallback;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final x5 getImpressionClickCallback() {
        return this.impressionClickCallback;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final ImpressionCounter getImpressionCounter() {
        return this.impressionCounter;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final w6 getIntentResolver() {
        return this.intentResolver;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final k6 getMediaType() {
        return this.mediaType;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final s7 getOpenMeasurementImpressionCallback() {
        return this.openMeasurementImpressionCallback;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final za getUrlResolver() {
        return this.urlResolver;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final o2 getViewProtocol() {
        return this.viewProtocol;
    }

    @NotNull
    public String toString() {
        return "ImpressionDependency(urlResolver=" + this.urlResolver + ", intentResolver=" + this.intentResolver + ", clickRequest=" + this.clickRequest + ", clickTracking=" + this.clickTracking + ", completeRequest=" + this.completeRequest + ", mediaType=" + this.mediaType + ", openMeasurementImpressionCallback=" + this.openMeasurementImpressionCallback + ", appRequest=" + this.appRequest + ", downloader=" + this.downloader + ", viewProtocol=" + this.viewProtocol + ", impressionCounter=" + this.impressionCounter + ", adUnit=" + this.adUnit + ", adTypeTraits=" + this.adTypeTraits + ", location=" + this.location + ", impressionCallback=" + this.impressionCallback + ", impressionClickCallback=" + this.impressionClickCallback + ", adUnitRendererImpressionCallback=" + this.adUnitRendererImpressionCallback + ", eventTracker=" + this.eventTracker + ')';
    }
}
