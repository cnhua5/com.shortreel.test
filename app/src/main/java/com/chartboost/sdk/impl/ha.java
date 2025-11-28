package com.chartboost.sdk.impl;

import com.chartboost.sdk.Mediation;
import com.chartboost.sdk.impl.da;
import com.chartboost.sdk.impl.u;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.core.api.TUAdConst;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\t*\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\n\u001a\u00020\t*\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\fJ\u001b\u0010\r\u001a\u00020\t*\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u001b\u0010\r\u001a\u00020\t*\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u0007\u001a\u00020\t*\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\fJ\u001b\u0010\u0007\u001a\u00020\t*\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u000bJ#\u0010\u0007\u001a\u00020\t*\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u000fJ\u001f\u0010\u0007\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0010J\u001f\u0010\n\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/chartboost/sdk/impl/ha;", "", "Lcom/chartboost/sdk/impl/ka;", "event", "Lcom/chartboost/sdk/impl/i4;", "environment", "", "a", "(Lcom/chartboost/sdk/impl/ka;Lcom/chartboost/sdk/impl/i4;)Ljava/lang/String;", "Lorg/json/JSONObject;", "b", "(Lorg/json/JSONObject;Lcom/chartboost/sdk/impl/i4;)Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lcom/chartboost/sdk/impl/ka;)Lorg/json/JSONObject;", "c", "impressionAdType", "(Lorg/json/JSONObject;Lcom/chartboost/sdk/impl/i4;Ljava/lang/String;)Lorg/json/JSONObject;", "(Lcom/chartboost/sdk/impl/i4;Ljava/lang/String;)Lorg/json/JSONObject;", "impressionType", "", "(Lcom/chartboost/sdk/impl/i4;Ljava/lang/String;)I", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "jsonFactory", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nTrackingBodyBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackingBodyBuilder.kt\ncom/chartboost/sdk/internal/Networking/requests/TrackingBodyBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n28#1,5:136\n28#1,5:142\n28#1,5:148\n28#1,5:154\n28#1,5:160\n28#1,5:166\n28#1,5:172\n28#1,5:178\n1#2:135\n1#2:141\n1#2:147\n1#2:153\n1#2:159\n1#2:165\n1#2:171\n1#2:177\n1#2:183\n*S KotlinDebug\n*F\n+ 1 TrackingBodyBuilder.kt\ncom/chartboost/sdk/internal/Networking/requests/TrackingBodyBuilder\n*L\n35#1:136,5\n41#1:142,5\n50#1:148,5\n56#1:154,5\n65#1:160,5\n78#1:166,5\n93#1:172,5\n101#1:178,5\n35#1:141\n41#1:147\n50#1:153\n56#1:159\n65#1:165\n78#1:171\n93#1:177\n101#1:183\n*E\n"})
/* loaded from: classes4.dex */
public final class ha {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<JSONObject> jsonFactory;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lorg/json/JSONObject;", "a", "()Lorg/json/JSONObject;"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function0<JSONObject> {
        public static final a b = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JSONObject invoke() {
            return new JSONObject();
        }
    }

    public ha() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONObject a(JSONObject jSONObject, TrackingEvent trackingEvent) {
        JSONObject jSONObjectM14000constructorimpl;
        String adImpressionId;
        String adCreativeId;
        String templateUrl;
        JSONObject jSONObjectPut;
        da.AdSize adSize;
        try {
            Result.Companion companion = Result.INSTANCE;
            String lowerCase = trackingEvent.getImpressionAdType().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            jSONObject.put("ad_type", lowerCase);
            da trackAd = trackingEvent.getTrackAd();
            if (trackAd == null || (adImpressionId = trackAd.getAdImpressionId()) == null) {
                adImpressionId = "missing impression id";
            }
            jSONObject.put("ad_impression_id", adImpressionId);
            da trackAd2 = trackingEvent.getTrackAd();
            if (trackAd2 == null || (adCreativeId = trackAd2.getAdCreativeId()) == null) {
                adCreativeId = "missing creative id";
            }
            jSONObject.put("ad_creative_id", adCreativeId);
            jSONObject.put("ad_location_id", trackingEvent.getLocation());
            da trackAd3 = trackingEvent.getTrackAd();
            if (trackAd3 == null || (templateUrl = trackAd3.getTemplateUrl()) == null) {
                templateUrl = "";
            }
            jSONObject.put("template_url", templateUrl);
            da trackAd4 = trackingEvent.getTrackAd();
            if (trackAd4 == null || (adSize = trackAd4.getAdSize()) == null) {
                jSONObjectPut = null;
            } else {
                jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, adSize.getHeight());
                jSONObjectPut = jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, adSize.getWidth());
            }
            if (jSONObjectPut == null) {
                jSONObjectPut = jSONObject;
            }
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            b7.b("Cannot generate tracking body data: ", thM14003exceptionOrNullimpl);
        }
        if (Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl) == null) {
            jSONObject = jSONObjectM14000constructorimpl;
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONObject b(JSONObject jSONObject, TrackingEvent trackingEvent) {
        JSONObject jSONObjectM14000constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            jSONObject.put(com.thinkup.expressad.foundation.on.on.o.m.om0o, trackingEvent.getName().getValue());
            jSONObject.put("event_message", trackingEvent.getMessage());
            jSONObject.put("event_type", trackingEvent.getType().name());
            jSONObject.put("event_timestamp", trackingEvent.j());
            JSONObject jSONObjectPut = jSONObject.put("event_latency", trackingEvent.getLatency());
            if (jSONObjectPut == null) {
                jSONObjectPut = jSONObject;
            }
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            b7.b("Cannot generate tracking body data: ", thM14003exceptionOrNullimpl);
        }
        if (Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl) == null) {
            jSONObject = jSONObjectM14000constructorimpl;
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONObject c(JSONObject jSONObject, TrackingEvent trackingEvent) {
        JSONObject jSONObjectM14000constructorimpl;
        JSONObject jSONObjectPut;
        try {
            Result.Companion companion = Result.INSTANCE;
            Mediation mediation = trackingEvent.getMediation();
            if (mediation != null) {
                jSONObject.put("mediation_sdk", mediation.mediationType);
                jSONObject.put("mediation_sdk_version", mediation.libraryVersion);
                jSONObjectPut = jSONObject.put("mediation_sdk_adapter_version", mediation.adapterVersion);
            } else {
                jSONObjectPut = null;
            }
            if (jSONObjectPut == null) {
                jSONObjectPut = jSONObject;
            }
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            b7.b("Cannot generate tracking body data: ", thM14003exceptionOrNullimpl);
        }
        if (Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl) == null) {
            jSONObject = jSONObjectM14000constructorimpl;
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ha(@NotNull Function0<? extends JSONObject> jsonFactory) {
        Intrinsics.checkNotNullParameter(jsonFactory, "jsonFactory");
        this.jsonFactory = jsonFactory;
    }

    public /* synthetic */ ha(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? a.b : function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONObject c(JSONObject jSONObject, EnvironmentData environmentData) {
        JSONObject jSONObjectM14000constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            jSONObject.put("session_id", environmentData.getSessionId());
            JSONObject jSONObjectPut = jSONObject.put("session_count", environmentData.getSessionCount());
            if (jSONObjectPut == null) {
                jSONObjectPut = jSONObject;
            }
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            b7.b("Cannot generate tracking body data: ", thM14003exceptionOrNullimpl);
        }
        if (Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl) == null) {
            jSONObject = jSONObjectM14000constructorimpl;
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONObject b(JSONObject jSONObject, EnvironmentData environmentData) {
        JSONObject jSONObjectM14000constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            jSONObject.put("app_id", environmentData.getAppId());
            JSONObject jSONObjectPut = jSONObject.put("chartboost_sdk_version", environmentData.getChartboostSdkVersion());
            if (jSONObjectPut == null) {
                jSONObjectPut = jSONObject;
            }
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            b7.b("Cannot generate tracking body data: ", thM14003exceptionOrNullimpl);
        }
        if (Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl) == null) {
            jSONObject = jSONObjectM14000constructorimpl;
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONObject a(JSONObject jSONObject, EnvironmentData environmentData) {
        JSONObject jSONObjectM14000constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            jSONObject.put("device_id", environmentData.getDeviceId());
            jSONObject.put("device_make", environmentData.getDeviceMake());
            jSONObject.put("device_model", environmentData.getDeviceModel());
            jSONObject.put("device_os_version", environmentData.getDeviceOsVersion());
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, environmentData.getDevicePlatform());
            jSONObject.put("device_country", environmentData.getDeviceCountry());
            jSONObject.put("device_connection_type", environmentData.getDeviceConnectionType());
            JSONObject jSONObjectPut = jSONObject.put("device_orientation", environmentData.getDeviceOrientation());
            if (jSONObjectPut == null) {
                jSONObjectPut = jSONObject;
            }
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            b7.b("Cannot generate tracking body data: ", thM14003exceptionOrNullimpl);
        }
        if (Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl) == null) {
            jSONObject = jSONObjectM14000constructorimpl;
        }
        return jSONObject;
    }

    public final int b(EnvironmentData environment, String impressionType) {
        if (Intrinsics.areEqual(impressionType, u.b.g.getName())) {
            return environment.getSessionImpressionInterstitialCount();
        }
        if (Intrinsics.areEqual(impressionType, u.c.g.getName())) {
            return environment.getSessionImpressionRewardedCount();
        }
        if (Intrinsics.areEqual(impressionType, u.a.g.getName())) {
            return environment.getSessionImpressionBannerCount();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONObject a(JSONObject jSONObject, EnvironmentData environmentData, String str) {
        JSONObject jSONObjectM14000constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObjectPut = jSONObject.put("payload", a(environmentData, str));
            if (jSONObjectPut == null) {
                jSONObjectPut = jSONObject;
            }
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            b7.b("Cannot generate tracking body data: ", thM14003exceptionOrNullimpl);
        }
        if (Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl) == null) {
            jSONObject = jSONObjectM14000constructorimpl;
        }
        return jSONObject;
    }

    @NotNull
    public final String a(@NotNull TrackingEvent event, @NotNull EnvironmentData environment) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(environment, "environment");
        String string = a(a(a(c(c(b(b(this.jsonFactory.invoke(), environment), event), environment), event), event), environment), environment, event.getImpressionAdType()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonFactory()\n          …)\n            .toString()");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONObject a(EnvironmentData environment, String impressionAdType) {
        JSONObject jSONObjectM14000constructorimpl;
        JSONObject jSONObjectInvoke = this.jsonFactory.invoke();
        try {
            Result.Companion companion = Result.INSTANCE;
            jSONObjectInvoke.put("device_battery_level", environment.getDeviceBatteryLevel());
            jSONObjectInvoke.put("device_charging_status", environment.getDeviceChargingStatus());
            jSONObjectInvoke.put("device_language", environment.getDeviceLanguage());
            jSONObjectInvoke.put("device_timezone", environment.getDeviceTimezone());
            jSONObjectInvoke.put("device_volume", environment.getDeviceVolume());
            jSONObjectInvoke.put("device_mute", environment.getDeviceMute());
            jSONObjectInvoke.put("device_audio_output", environment.getDeviceAudioOutput());
            jSONObjectInvoke.put("device_storage", environment.getDeviceStorage());
            jSONObjectInvoke.put("device_low_memory_warning", environment.getDeviceLowMemoryWarning());
            jSONObjectInvoke.put("device_up_time", environment.getDeviceUpTime());
            jSONObjectInvoke.put("chartboost_sdk_autocache_enabled", environment.getChartboostSdkAutocacheEnabled());
            jSONObjectInvoke.put("chartboost_sdk_gdpr", environment.getChartboostSdkGdpr());
            jSONObjectInvoke.put("chartboost_sdk_ccpa", environment.getChartboostSdkCcpa());
            jSONObjectInvoke.put("chartboost_sdk_coppa", environment.getChartboostSdkCoppa());
            jSONObjectInvoke.put("chartboost_sdk_lgpd", environment.getChartboostSdkLgpd());
            jSONObjectInvoke.put("session_duration", environment.getSessionDuration());
            JSONObject jSONObjectPut = jSONObjectInvoke.put("session_impression_count", b(environment, impressionAdType));
            if (jSONObjectPut == null) {
                jSONObjectPut = jSONObjectInvoke;
            }
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            jSONObjectM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            b7.b("Cannot generate tracking body data: ", thM14003exceptionOrNullimpl);
        }
        if (Result.m14003exceptionOrNullimpl(jSONObjectM14000constructorimpl) == null) {
            jSONObjectInvoke = jSONObjectM14000constructorimpl;
        }
        return jSONObjectInvoke;
    }
}
