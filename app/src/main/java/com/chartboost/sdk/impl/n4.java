package com.chartboost.sdk.impl;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.chartboost.sdk.impl.TrackingEvent;
import com.chartboost.sdk.impl.ma;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002Bi\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130*\u0012\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0*\u0012\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0*\u0012\f\u00101\u001a\b\u0012\u0004\u0012\u0002000*\u0012\f\u00104\u001a\b\u0012\u0004\u0012\u0002020*\u0012\f\u00106\u001a\b\u0012\u0004\u0012\u0002050*\u0012\f\u00108\u001a\b\u0012\u0004\u0012\u0002070*¢\u0006\u0004\bH\u0010IJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0017J\u0013\u0010\u0011\u001a\u00020\u000f*\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0018J\u0013\u0010\u0015\u001a\u00020\u0013*\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0019J\u0013\u0010\b\u001a\u00020\u0003*\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\u0017J\u0013\u0010\t\u001a\u00020\u0003*\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001c\u0010\u0007J\u0013\u0010\u001d\u001a\u00020\u0005*\u00020\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u0007J\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u0003H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\u001a\u001a\u00020!*\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\"J\u0019\u0010#\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b#\u0010\u0007J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010\u0007J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b%\u0010\u0007J\u001d\u0010\u001a\u001a\u00020\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b\u001a\u0010)R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010+R\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020,0*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010+R\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020.0*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010+R\u001c\u00101\u001a\b\u0012\u0004\u0012\u0002000*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010+R\u001c\u00104\u001a\b\u0012\u0004\u0012\u0002020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010+R\u001c\u00106\u001a\b\u0012\u0004\u0012\u0002050*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010+R\u001c\u00108\u001a\b\u0012\u0004\u0012\u0002070*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010+R \u0010;\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010:R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0003098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010:R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00030>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010C\u001a\u00020\n*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010BR\u0018\u0010C\u001a\u00020\n*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u0010DR\u0014\u0010G\u001a\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010F¨\u0006J"}, d2 = {"Lcom/chartboost/sdk/impl/n4;", "Lcom/chartboost/sdk/impl/m4;", "Lcom/chartboost/sdk/impl/l4;", "Lcom/chartboost/sdk/impl/ka;", "event", "", "track", "(Lcom/chartboost/sdk/impl/ka;)V", "persist", "clearFromStorage", "", "type", "location", "clear", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/chartboost/sdk/impl/da;", "ad", "store", "(Lcom/chartboost/sdk/impl/da;)V", "Lcom/chartboost/sdk/impl/ia;", com.thinkup.expressad.foundation.on.on.o.m.nno, "refresh", "(Lcom/chartboost/sdk/impl/ia;)V", "(Lcom/chartboost/sdk/impl/ka;)Lcom/chartboost/sdk/impl/ka;", "(Lcom/chartboost/sdk/impl/da;)Lcom/chartboost/sdk/impl/da;", "(Lcom/chartboost/sdk/impl/ia;)Lcom/chartboost/sdk/impl/ia;", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "g", CmcdData.STREAMING_FORMAT_HLS, "", "f", "(Lcom/chartboost/sdk/impl/ka;)Z", "", "(Lcom/chartboost/sdk/impl/ka;)F", "b", "c", "d", "", "Lorg/json/JSONObject;", "requestBody", "(Ljava/util/List;)V", "Lkotlin/Lazy;", "Lkotlin/Lazy;", "Lcom/chartboost/sdk/impl/k4;", "throttler", "Lcom/chartboost/sdk/impl/d9;", "requestBodyBuilder", "Lcom/chartboost/sdk/impl/l8;", "privacyApi", "Lcom/chartboost/sdk/impl/h4;", "e", "environment", "Lcom/chartboost/sdk/impl/oa;", "trackingRequest", "Lcom/chartboost/sdk/impl/la;", "trackingEventCache", "", "Ljava/util/Map;", "adsReference", "i", "references", "", "j", "Ljava/util/List;", "events", "(Lcom/chartboost/sdk/impl/da;)Ljava/lang/String;", "referenceKey", "(Lcom/chartboost/sdk/impl/ka;)Ljava/lang/String;", "Lcom/chartboost/sdk/impl/i4;", "()Lcom/chartboost/sdk/impl/i4;", "environmentData", "<init>", "(Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nEventTrackerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventTrackerImpl.kt\ncom/chartboost/sdk/tracking/EventTrackerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n1#2:208\n*E\n"})
/* loaded from: classes4.dex */
public final class n4 implements m4, l4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Lazy<TrackingConfig> config;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Lazy<? extends k4> throttler;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public Lazy<? extends d9> requestBodyBuilder;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Lazy<? extends l8> privacyApi;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Lazy<h4> environment;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Lazy<oa> trackingRequest;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Lazy<la> trackingEventCache;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Map<String, da> adsReference;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Map<String, TrackingEvent> references;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<TrackingEvent> events;

    public n4(@NotNull Lazy<TrackingConfig> config, @NotNull Lazy<? extends k4> throttler, @NotNull Lazy<? extends d9> requestBodyBuilder, @NotNull Lazy<? extends l8> privacyApi, @NotNull Lazy<h4> environment, @NotNull Lazy<oa> trackingRequest, @NotNull Lazy<la> trackingEventCache) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(throttler, "throttler");
        Intrinsics.checkNotNullParameter(requestBodyBuilder, "requestBodyBuilder");
        Intrinsics.checkNotNullParameter(privacyApi, "privacyApi");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(trackingRequest, "trackingRequest");
        Intrinsics.checkNotNullParameter(trackingEventCache, "trackingEventCache");
        this.config = config;
        this.throttler = throttler;
        this.requestBodyBuilder = requestBodyBuilder;
        this.privacyApi = privacyApi;
        this.environment = environment;
        this.trackingRequest = trackingRequest;
        this.trackingEventCache = trackingEventCache;
        this.adsReference = new LinkedHashMap();
        this.references = new LinkedHashMap();
        this.events = new ArrayList();
    }

    public final float a(TrackingEvent trackingEvent) {
        if (!trackingEvent.getShouldCalculateLatency()) {
            return trackingEvent.getLatency();
        }
        if (!trackingEvent.getIsLatencyEvent()) {
            return 0.0f;
        }
        try {
            if (this.references.remove(e(trackingEvent)) != null) {
                return (trackingEvent.getTimestamp() - r1.getTimestamp()) / 1000.0f;
            }
            return -1.0f;
        } catch (Exception e) {
            b7.a("Cannot calculate latency", e);
            return -1.0f;
        }
    }

    public final void b(TrackingEvent event) {
        Unit unit;
        if (event != null) {
            try {
                if (this.config.getValue().getPersistenceEnabled()) {
                    c(event);
                } else {
                    d(event);
                }
                unit = Unit.INSTANCE;
            } catch (Exception e) {
                b7.a("Cannot send tracking event", e);
                return;
            }
        } else {
            unit = null;
        }
        if (unit == null) {
            b7.a("Cannot save empty event", (Throwable) null, 2, (Object) null);
        }
    }

    public final void c(TrackingEvent event) {
        this.trackingEventCache.getValue().a(event, a(), this.config.getValue().getPersistenceMaxEvents());
        if (event.getPriority() == TrackingEvent.a.HIGH) {
            a(this.trackingEventCache.getValue().a());
        }
    }

    @Override // com.chartboost.sdk.impl.l4
    public void clear(@NotNull String type, @NotNull String location) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(location, "location");
        this.references.remove(a(location, type));
    }

    @Override // com.chartboost.sdk.impl.m4
    @NotNull
    public TrackingEvent clearFromStorage(@NotNull TrackingEvent trackingEvent) {
        Intrinsics.checkNotNullParameter(trackingEvent, "<this>");
        mo7156clearFromStorage(trackingEvent);
        return trackingEvent;
    }

    public final void d(TrackingEvent event) {
        this.events.add(event);
        if (event.getPriority() == TrackingEvent.a.HIGH) {
            a(this.trackingEventCache.getValue().a(this.events, a()));
        }
    }

    public final String e(TrackingEvent trackingEvent) {
        return a(trackingEvent.getLocation(), trackingEvent.getImpressionAdType());
    }

    public final boolean f(TrackingEvent trackingEvent) {
        ma name = trackingEvent.getName();
        return name == ma.a.START || name == ma.i.START;
    }

    public final void g(TrackingEvent event) {
        event.a(this.adsReference.get(e(event)));
        event.a(a(event));
        b(event);
        b7.a("Event: " + event, (Throwable) null, 2, (Object) null);
        h(event);
    }

    public final void h(TrackingEvent trackingEvent) {
        if (f(trackingEvent)) {
            this.references.put(e(trackingEvent), trackingEvent);
        }
    }

    @Override // com.chartboost.sdk.impl.m4
    @NotNull
    public TrackingEvent persist(@NotNull TrackingEvent trackingEvent) {
        Intrinsics.checkNotNullParameter(trackingEvent, "<this>");
        mo7157persist(trackingEvent);
        return trackingEvent;
    }

    @Override // com.chartboost.sdk.impl.m4
    @NotNull
    public TrackingConfig refresh(@NotNull TrackingConfig trackingConfig) {
        Intrinsics.checkNotNullParameter(trackingConfig, "<this>");
        mo7158refresh(trackingConfig);
        return trackingConfig;
    }

    @Override // com.chartboost.sdk.impl.m4
    @NotNull
    public da store(@NotNull da daVar) {
        Intrinsics.checkNotNullParameter(daVar, "<this>");
        mo7159store(daVar);
        return daVar;
    }

    @Override // com.chartboost.sdk.impl.m4
    @NotNull
    public TrackingEvent track(@NotNull TrackingEvent trackingEvent) {
        Intrinsics.checkNotNullParameter(trackingEvent, "<this>");
        mo7160track(trackingEvent);
        return trackingEvent;
    }

    @Override // com.chartboost.sdk.impl.l4
    /* renamed from: clearFromStorage */
    public void mo7156clearFromStorage(@NotNull TrackingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.trackingEventCache.getValue().a(event);
    }

    @Override // com.chartboost.sdk.impl.l4
    /* renamed from: persist */
    public void mo7157persist(@NotNull TrackingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.a(this.adsReference.get(e(event)));
        event.a(a(event));
        b7.a("Persist event: " + event, (Throwable) null, 2, (Object) null);
        this.trackingEventCache.getValue().a(event, a());
    }

    @Override // com.chartboost.sdk.impl.l4
    /* renamed from: refresh */
    public void mo7158refresh(@NotNull TrackingConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = LazyKt.lazyOf(config);
    }

    @Override // com.chartboost.sdk.impl.l4
    /* renamed from: store */
    public void mo7159store(@NotNull da ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        this.adsReference.put(a(ad), ad);
    }

    @Override // com.chartboost.sdk.impl.l4
    /* renamed from: track */
    public void mo7160track(@NotNull TrackingEvent event) {
        Unit unit;
        Intrinsics.checkNotNullParameter(event, "event");
        TrackingConfig value = this.config.getValue();
        if (!value.getIsEnabled()) {
            b7.a("Tracking is disabled", (Throwable) null, 2, (Object) null);
            return;
        }
        if (value.a().contains(event.getName())) {
            b7.a("Event name " + event.getName() + " is black-listed", (Throwable) null, 2, (Object) null);
            return;
        }
        TrackingEvent trackingEventE = this.throttler.getValue().e(event);
        if (trackingEventE != null) {
            g(trackingEventE);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            b7.a("Event is throttled " + event, (Throwable) null, 2, (Object) null);
        }
    }

    public final void a(List<? extends JSONObject> requestBody) {
        this.trackingRequest.getValue().a(this.config.getValue().getEndpoint(), requestBody);
    }

    public final EnvironmentData a() {
        try {
            f9 f9VarA = this.requestBodyBuilder.getValue().a();
            return this.environment.getValue().a(f9VarA.c(), f9VarA.h(), f9VarA.g().getDetailedConnectionType(), this.privacyApi.getValue(), f9VarA.h);
        } catch (Exception e) {
            b7.a("Cannot create environment data for tracking", e);
            return new EnvironmentData(null, 0, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 0, false, 0, 0L, 0L, 0, 0, 0, 0L, 0L, -1, null);
        }
    }

    public final String a(da daVar) {
        return daVar.getLocation() + daVar.getAdType();
    }

    public final String a(String location, String type) {
        return location + type;
    }
}
