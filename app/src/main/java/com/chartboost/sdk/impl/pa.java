package com.chartboost.sdk.impl;

import com.chartboost.sdk.impl.i2;
import com.chartboost.sdk.internal.Model.CBError;
import com.chartboost.sdk.internal.Networking.NetworkHelper;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/chartboost/sdk/impl/pa;", "Lcom/chartboost/sdk/impl/i2;", "Lcom/chartboost/sdk/impl/d2;", "a", "()Lcom/chartboost/sdk/impl/d2;", "", "", "l", "()Ljava/util/Map;", "Lcom/chartboost/sdk/impl/la;", IVideoEventLogger.LOG_CALLBACK_TIME, "Lcom/chartboost/sdk/impl/la;", "trackingEventCache", "url", "Lcom/chartboost/sdk/impl/i2$a;", TextureRenderKeys.KEY_IS_CALLBACK, "Lcom/chartboost/sdk/impl/l4;", "eventTracker", "<init>", "(Ljava/lang/String;Lcom/chartboost/sdk/impl/la;Lcom/chartboost/sdk/impl/i2$a;Lcom/chartboost/sdk/impl/l4;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class pa extends i2 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final la trackingEventCache;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0007\u0010\u000b¨\u0006\f"}, d2 = {"com/chartboost/sdk/impl/pa$a", "Lcom/chartboost/sdk/impl/i2$a;", "Lcom/chartboost/sdk/impl/i2;", "request", "Lorg/json/JSONObject;", "response", "", "a", "(Lcom/chartboost/sdk/impl/i2;Lorg/json/JSONObject;)V", "Lcom/chartboost/sdk/internal/Model/CBError;", "error", "(Lcom/chartboost/sdk/impl/i2;Lcom/chartboost/sdk/internal/Model/CBError;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nTrackingRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackingRequest.kt\ncom/chartboost/sdk/internal/Networking/requests/TrackingRequestExtension$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
    public static final class a implements i2.a {
        public final /* synthetic */ la a;

        public a(la laVar) {
            this.a = laVar;
        }

        @Override // com.chartboost.sdk.impl.i2.a
        public void a(@Nullable i2 request, @Nullable JSONObject response) {
        }

        @Override // com.chartboost.sdk.impl.i2.a
        public void a(@Nullable i2 request, @Nullable CBError error) {
            JSONArray bodyArray;
            StringBuilder sb = new StringBuilder();
            sb.append("Request ");
            sb.append(request != null ? request.getCom.ss.ttvideoengine.model.VideoThumbInfo.KEY_URI java.lang.String() : null);
            sb.append(" failed!");
            b7.a(sb.toString(), (Throwable) null, 2, (Object) null);
            if (request == null || (bodyArray = request.getBodyArray()) == null) {
                return;
            }
            this.a.a(bodyArray);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public pa(@NotNull String url, @NotNull la trackingEventCache, @NotNull i2.a callback, @NotNull l4 eventTracker) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(trackingEventCache, "trackingEventCache");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        NetworkHelper networkHelper = NetworkHelper.a;
        super(networkHelper.a(url), networkHelper.b(url), null, k8.NORMAL, callback, eventTracker);
        this.trackingEventCache = trackingEventCache;
        this.checkStatusInResponseBody = false;
    }

    @Override // com.chartboost.sdk.impl.i2, com.chartboost.sdk.impl.c2
    @NotNull
    public d2 a() {
        Map<String, String> mapL = l();
        JSONArray bodyArray = getBodyArray();
        return new d2(mapL, bodyArray != null ? a2.a(bodyArray) : null, com.thinkup.core.common.n0.o.o0o);
    }

    public final Map<String, String> l() {
        return MapsKt.mapOf(TuplesKt.to("Accept", com.thinkup.core.common.n0.o.o0o), TuplesKt.to("X-Chartboost-Client", n2.b()), TuplesKt.to("X-Chartboost-API", "9.8.3"));
    }

    public /* synthetic */ pa(String str, la laVar, i2.a aVar, l4 l4Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, laVar, (i & 4) != 0 ? new a(laVar) : aVar, l4Var);
    }
}
