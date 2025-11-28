package com.chartboost.sdk.impl;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.chartboost.sdk.ChartboostDSP;
import com.chartboost.sdk.impl.c2;
import com.chartboost.sdk.impl.e2;
import com.chartboost.sdk.impl.ma;
import com.chartboost.sdk.impl.z1;
import com.chartboost.sdk.internal.Model.CBError;
import com.chartboost.sdk.internal.Networking.NetworkHelper;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.di.ServiceProvider;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 Y2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002\b\"BS\u0012\b\b\u0002\u0010Q\u001a\u00020P\u0012\u0006\u0010R\u001a\u00020\u0003\u0012\u0006\u0010+\u001a\u00020\u0003\u0012\b\u00101\u001a\u0004\u0018\u00010,\u0012\u0006\u0010T\u001a\u00020S\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000105\u0012\u0006\u0010>\u001a\u00020;¢\u0006\u0004\bU\u0010VB=\b\u0016\u0012\u0006\u0010R\u001a\u00020\u0003\u0012\u0006\u0010+\u001a\u00020\u0003\u0012\b\u00101\u001a\u0004\u0018\u00010,\u0012\u0006\u0010T\u001a\u00020S\u0012\b\u0010:\u001a\u0004\u0018\u000105\u0012\u0006\u0010>\u001a\u00020;¢\u0006\u0004\bU\u0010WBE\b\u0016\u0012\u0006\u0010R\u001a\u00020\u0003\u0012\u0006\u0010+\u001a\u00020\u0003\u0012\b\u00101\u001a\u0004\u0018\u00010,\u0012\u0006\u0010T\u001a\u00020S\u0012\u0006\u00104\u001a\u00020\u0003\u0012\b\u0010:\u001a\u0004\u0018\u000105\u0012\u0006\u0010>\u001a\u00020;¢\u0006\u0004\bU\u0010XJ!\u0010\b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\b\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\b\u0010\u0010J#\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\b\u0010\u0014J#\u0010\b\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\b\u0010\u0016J#\u0010\b\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\b\u0010\u0019J#\u0010\b\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\b\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\rJ\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u001dJ'\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010 J\u001f\u0010\"\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00132\n\u0010&\u001a\u00060$j\u0002`%H\u0002¢\u0006\u0004\b\b\u0010'J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010(R\u0017\u0010+\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010\rR\u001c\u00101\u001a\u0004\u0018\u00010,8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u00104\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b2\u0010)\u001a\u0004\b3\u0010\rR\u0019\u0010:\u001a\u0004\u0018\u0001058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\"\u0010D\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\b\b\u0010CR$\u0010K\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\b\b\u0010JR\u0016\u0010O\u001a\u00020L8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006Z"}, d2 = {"Lcom/chartboost/sdk/impl/i2;", "Lcom/chartboost/sdk/impl/c2;", "Lorg/json/JSONObject;", "", "key", "", "value", "", "a", "(Ljava/lang/String;Ljava/lang/Object;)V", "f", "()V", "k", "()Ljava/lang/String;", "i", "Lcom/chartboost/sdk/impl/d2;", "()Lcom/chartboost/sdk/impl/d2;", "Lcom/chartboost/sdk/impl/f2;", "serverResponse", "Lcom/chartboost/sdk/impl/e2;", "(Lcom/chartboost/sdk/impl/f2;)Lcom/chartboost/sdk/impl/e2;", "response", "(Lorg/json/JSONObject;Lcom/chartboost/sdk/impl/f2;)V", "Lcom/chartboost/sdk/internal/Model/CBError;", "error", "(Lcom/chartboost/sdk/internal/Model/CBError;Lcom/chartboost/sdk/impl/f2;)V", "(Lcom/chartboost/sdk/impl/f2;Lcom/chartboost/sdk/internal/Model/CBError;)V", "g", "errorMessage", "(Ljava/lang/String;)Lcom/chartboost/sdk/impl/e2;", "", "status", "(ILjava/lang/String;)Lcom/chartboost/sdk/impl/e2;", PglCryptUtils.KEY_MESSAGE, "b", "(ILjava/lang/String;)Lorg/json/JSONObject;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "(Ljava/lang/Exception;)Lcom/chartboost/sdk/impl/e2;", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getPath", "path", "Lcom/chartboost/sdk/impl/f9;", "l", "Lcom/chartboost/sdk/impl/f9;", "j", "()Lcom/chartboost/sdk/impl/f9;", "requestBodyFields", "m", "getEventType", "eventType", "Lcom/chartboost/sdk/impl/i2$a;", "n", "Lcom/chartboost/sdk/impl/i2$a;", "getCallback", "()Lcom/chartboost/sdk/impl/i2$a;", TextureRenderKeys.KEY_IS_CALLBACK, "Lcom/chartboost/sdk/impl/l4;", "o", "Lcom/chartboost/sdk/impl/l4;", "eventTracker", "p", "Lorg/json/JSONObject;", "getBody", "()Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "body", "Lorg/json/JSONArray;", "q", "Lorg/json/JSONArray;", CmcdData.STREAMING_FORMAT_HLS, "()Lorg/json/JSONArray;", "(Lorg/json/JSONArray;)V", "bodyArray", "", "r", "Z", "checkStatusInResponseBody", "Lcom/chartboost/sdk/impl/c2$c;", "method", "endpoint", "Lcom/chartboost/sdk/impl/k8;", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "<init>", "(Lcom/chartboost/sdk/impl/c2$c;Ljava/lang/String;Ljava/lang/String;Lcom/chartboost/sdk/impl/f9;Lcom/chartboost/sdk/impl/k8;Ljava/lang/String;Lcom/chartboost/sdk/impl/i2$a;Lcom/chartboost/sdk/impl/l4;)V", "(Ljava/lang/String;Ljava/lang/String;Lcom/chartboost/sdk/impl/f9;Lcom/chartboost/sdk/impl/k8;Lcom/chartboost/sdk/impl/i2$a;Lcom/chartboost/sdk/impl/l4;)V", "(Ljava/lang/String;Ljava/lang/String;Lcom/chartboost/sdk/impl/f9;Lcom/chartboost/sdk/impl/k8;Ljava/lang/String;Lcom/chartboost/sdk/impl/i2$a;Lcom/chartboost/sdk/impl/l4;)V", "s", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nCBRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBRequest.kt\ncom/chartboost/sdk/internal/Networking/requests/CBRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,540:1\n1#2:541\n*E\n"})
/* loaded from: classes4.dex */
public class i2 extends c2<JSONObject> {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String path;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public final f9 requestBodyFields;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public final String eventType;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public final a callback;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final l4 eventTracker;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public JSONObject body;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public JSONArray bodyArray;

    /* renamed from: r, reason: from kotlin metadata */
    @JvmField
    public boolean checkStatusInResponseBody;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u0007\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/chartboost/sdk/impl/i2$a;", "", "Lcom/chartboost/sdk/impl/i2;", "request", "Lorg/json/JSONObject;", "response", "", "a", "(Lcom/chartboost/sdk/impl/i2;Lorg/json/JSONObject;)V", "Lcom/chartboost/sdk/internal/Model/CBError;", "error", "(Lcom/chartboost/sdk/impl/i2;Lcom/chartboost/sdk/internal/Model/CBError;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
    public interface a {
        void a(@Nullable i2 request, @Nullable CBError error);

        void a(@Nullable i2 request, @Nullable JSONObject response);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(@NotNull c2.c method, @NotNull String endpoint, @NotNull String path, @Nullable f9 f9Var, @NotNull k8 priority, @Nullable String str, @Nullable a aVar, @NotNull l4 eventTracker) {
        super(method, NetworkHelper.a.a(endpoint, path), priority, null);
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        this.path = path;
        this.requestBodyFields = f9Var;
        this.eventType = str;
        this.callback = aVar;
        this.eventTracker = eventTracker;
        this.body = new JSONObject();
    }

    public final void a(@Nullable String key, @Nullable Object value) throws JSONException {
        z1.a(this.body, key, value);
    }

    public final void b(String errorMessage) {
        this.eventTracker.mo7160track(r3.INSTANCE.a(ma.h.RESPONSE_JSON_SERIALIZATION_ERROR, errorMessage));
    }

    public void f() throws JSONException {
        ConfigurationBodyFields configurationBodyFieldsA;
        DeviceBodyFields deviceBodyFieldsB;
        DeviceBodyFields deviceBodyFieldsB2;
        DeviceBodyFields deviceBodyFieldsB3;
        DeviceBodyFields deviceBodyFieldsB4;
        DeviceBodyFields deviceBodyFieldsB5;
        ReachabilityBodyFields reachabilityBodyFieldsG;
        m7 openRTBConnectionType;
        DeviceBodyFields deviceBodyFieldsB6;
        DeviceBodyFields deviceBodyFieldsB7;
        ReachabilityBodyFields reachabilityBodyFieldsG2;
        TimeSourceBodyFields timeSourceBodyFieldsJ;
        f9 f9Var = this.requestBodyFields;
        a("app", f9Var != null ? f9Var.h : null);
        f9 f9Var2 = this.requestBodyFields;
        a("model", f9Var2 != null ? f9Var2.a : null);
        f9 f9Var3 = this.requestBodyFields;
        a("make", f9Var3 != null ? f9Var3.k : null);
        f9 f9Var4 = this.requestBodyFields;
        a(TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, f9Var4 != null ? f9Var4.j : null);
        f9 f9Var5 = this.requestBodyFields;
        a("actual_device_type", f9Var5 != null ? f9Var5.l : null);
        f9 f9Var6 = this.requestBodyFields;
        a("os", f9Var6 != null ? f9Var6.b : null);
        f9 f9Var7 = this.requestBodyFields;
        a("country", f9Var7 != null ? f9Var7.c : null);
        f9 f9Var8 = this.requestBodyFields;
        a("language", f9Var8 != null ? f9Var8.d : null);
        f9 f9Var9 = this.requestBodyFields;
        a(ServiceProvider.NAMED_SDK, f9Var9 != null ? f9Var9.g : null);
        a("user_agent", ab.b.a());
        f9 f9Var10 = this.requestBodyFields;
        a("timestamp", (f9Var10 == null || (timeSourceBodyFieldsJ = f9Var10.j()) == null) ? null : String.valueOf(TimeUnit.MILLISECONDS.toSeconds(timeSourceBodyFieldsJ.getCurrentTimeMillis())));
        f9 f9Var11 = this.requestBodyFields;
        a("session", f9Var11 != null ? Integer.valueOf(f9Var11.i()) : null);
        f9 f9Var12 = this.requestBodyFields;
        a("reachability", (f9Var12 == null || (reachabilityBodyFieldsG2 = f9Var12.g()) == null) ? null : reachabilityBodyFieldsG2.getConnectionTypeFromActiveNetwork());
        f9 f9Var13 = this.requestBodyFields;
        a("is_portrait", (f9Var13 == null || (deviceBodyFieldsB7 = f9Var13.b()) == null) ? null : Boolean.valueOf(deviceBodyFieldsB7.getIsPortrait()));
        f9 f9Var14 = this.requestBodyFields;
        a(TextureRenderKeys.KEY_IS_SCALE, (f9Var14 == null || (deviceBodyFieldsB6 = f9Var14.b()) == null) ? null : Float.valueOf(deviceBodyFieldsB6.getScale()));
        f9 f9Var15 = this.requestBodyFields;
        a("bundle", f9Var15 != null ? f9Var15.e : null);
        f9 f9Var16 = this.requestBodyFields;
        a("bundle_id", f9Var16 != null ? f9Var16.f : null);
        f9 f9Var17 = this.requestBodyFields;
        a("carrier", f9Var17 != null ? f9Var17.m : null);
        f9 f9Var18 = this.requestBodyFields;
        MediationBodyFields mediationBodyFieldsD = f9Var18 != null ? f9Var18.d() : null;
        if (mediationBodyFieldsD != null) {
            a("mediation", mediationBodyFieldsD.getMediationName());
            a("mediation_version", mediationBodyFieldsD.getLibraryVersion());
            a("adapter_version", mediationBodyFieldsD.getAdapterVersion());
        }
        f9 f9Var19 = this.requestBodyFields;
        a("timezone", f9Var19 != null ? f9Var19.o : null);
        f9 f9Var20 = this.requestBodyFields;
        a("connectiontype", (f9Var20 == null || (reachabilityBodyFieldsG = f9Var20.g()) == null || (openRTBConnectionType = reachabilityBodyFieldsG.getOpenRTBConnectionType()) == null) ? null : Integer.valueOf(openRTBConnectionType.getValue()));
        f9 f9Var21 = this.requestBodyFields;
        a("dw", (f9Var21 == null || (deviceBodyFieldsB5 = f9Var21.b()) == null) ? null : Integer.valueOf(deviceBodyFieldsB5.getDeviceWidth()));
        f9 f9Var22 = this.requestBodyFields;
        a("dh", (f9Var22 == null || (deviceBodyFieldsB4 = f9Var22.b()) == null) ? null : Integer.valueOf(deviceBodyFieldsB4.getDeviceHeight()));
        f9 f9Var23 = this.requestBodyFields;
        a("dpi", (f9Var23 == null || (deviceBodyFieldsB3 = f9Var23.b()) == null) ? null : deviceBodyFieldsB3.getDpi());
        f9 f9Var24 = this.requestBodyFields;
        a(SRStrategy.MEDIAINFO_KEY_WIDTH, (f9Var24 == null || (deviceBodyFieldsB2 = f9Var24.b()) == null) ? null : Integer.valueOf(deviceBodyFieldsB2.getWidth()));
        f9 f9Var25 = this.requestBodyFields;
        a(CmcdData.STREAMING_FORMAT_HLS, (f9Var25 == null || (deviceBodyFieldsB = f9Var25.b()) == null) ? null : Integer.valueOf(deviceBodyFieldsB.getHeight()));
        a("commit_hash", "f26a21259cbb49878f66b4d3322adcd53d3eaf74");
        f9 f9Var26 = this.requestBodyFields;
        IdentityBodyFields identityBodyFieldsC = f9Var26 != null ? f9Var26.c() : null;
        a("identity", identityBodyFieldsC != null ? identityBodyFieldsC.getIdentifiers() : null);
        qa trackingState = identityBodyFieldsC != null ? identityBodyFieldsC.getTrackingState() : null;
        if (trackingState != qa.TRACKING_UNKNOWN) {
            a("limit_ad_tracking", Boolean.valueOf(trackingState == qa.TRACKING_LIMITED));
        }
        a("appsetidscope", identityBodyFieldsC != null ? identityBodyFieldsC.getSetIdScope() : null);
        f9 f9Var27 = this.requestBodyFields;
        PrivacyBodyFields privacyBodyFieldsF = f9Var27 != null ? f9Var27.f() : null;
        Object tcfString = privacyBodyFieldsF != null ? privacyBodyFieldsF.getTcfString() : null;
        if (tcfString != null) {
            a("consent", tcfString);
        }
        a("pidatauseconsent", privacyBodyFieldsF != null ? privacyBodyFieldsF.getPiDataUseConsent() : null);
        f9 f9Var28 = this.requestBodyFields;
        String configVariant = (f9Var28 == null || (configurationBodyFieldsA = f9Var28.a()) == null) ? null : configurationBodyFieldsA.getConfigVariant();
        if (!v0.b().a(configVariant)) {
            a("config_variant", configVariant);
        }
        JSONObject privacyListAsJson = privacyBodyFieldsF != null ? privacyBodyFieldsF.getPrivacyListAsJson() : null;
        String gppString = privacyBodyFieldsF != null ? privacyBodyFieldsF.getGppString() : null;
        String gppSid = privacyBodyFieldsF != null ? privacyBodyFieldsF.getGppSid() : null;
        if (privacyListAsJson != null) {
            try {
                privacyListAsJson.put("gpp", gppString);
                privacyListAsJson.put("gpp_sid", gppSid);
            } catch (JSONException e) {
                b7.b("Failed to add GPP and/or GPP SID to request body", e);
            }
        }
        a("privacy", privacyListAsJson);
    }

    public final String g() throws JSONException {
        x2 x2Var = x2.a;
        String strA = x2Var.a();
        int[] iArrB = x2Var.b();
        JSONObject jSONObject = new JSONObject();
        if (strA.length() > 0 && iArrB != null) {
            if (!(iArrB.length == 0)) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArrB) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("exchangeMode", 2);
                    jSONObject.put("bidFloor", 0.01d);
                    jSONObject.put("code", strA);
                    jSONObject.put("forceCreativeTypes", jSONArray);
                } catch (JSONException unused) {
                    return null;
                }
            }
        }
        return jSONObject.toString();
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final JSONArray getBodyArray() {
        return this.bodyArray;
    }

    @NotNull
    public final String i() {
        if (StringsKt.startsWith$default(this.path, "/", false, 2, (Object) null)) {
            return this.path;
        }
        return '/' + this.path;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final f9 getRequestBodyFields() {
        return this.requestBodyFields;
    }

    @NotNull
    public final String k() {
        return i();
    }

    @Override // com.chartboost.sdk.impl.c2
    @Nullable
    public d2 a() throws JSONException {
        String strG;
        f();
        String string = this.body.toString();
        Intrinsics.checkNotNullExpressionValue(string, "body.toString()");
        f9 f9Var = this.requestBodyFields;
        String str = f9Var != null ? f9Var.h : null;
        if (str == null) {
            str = "";
        }
        String str2 = f9Var != null ? f9Var.i : null;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format(Locale.US, "%s %s\n%s\n%s", Arrays.copyOf(new Object[]{getMethod(), k(), str2, string}, 4));
        Intrinsics.checkNotNullExpressionValue(str3, "format(locale, format, *args)");
        String strA = s1.a(str3);
        HashMap map = new HashMap();
        map.put("Accept", com.thinkup.core.common.n0.o.o0o);
        map.put("X-Chartboost-Client", n2.b());
        map.put("X-Chartboost-API", "9.8.3");
        map.put("X-Chartboost-App", str);
        map.put("X-Chartboost-Signature", strA);
        if (k9.a.d()) {
            String strB = k9.b();
            String str4 = strB.length() > 0 ? strB : null;
            if (str4 != null) {
                map.put("X-Chartboost-Test", str4);
            }
            String strA2 = k9.a();
            if (strA2 != null) {
                map.put("X-Chartboost-Test", strA2);
            }
        }
        if (ChartboostDSP.INSTANCE.isDSP() && (strG = g()) != null && strG.length() != 0) {
            map.put("X-Chartboost-DspDemoApp", strG);
        }
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return new d2(map, bytes, com.thinkup.core.common.n0.o.o0o);
    }

    public final JSONObject b(int status, String message) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", status);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, message);
            return jSONObject;
        } catch (JSONException e) {
            b7.b("Error creating JSON", e);
            return jSONObject;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i2(@NotNull String endpoint, @NotNull String path, @Nullable f9 f9Var, @NotNull k8 priority, @Nullable a aVar, @NotNull l4 eventTracker) {
        this(c2.c.POST, endpoint, path, f9Var, priority, null, aVar, eventTracker);
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i2(@NotNull String endpoint, @NotNull String path, @Nullable f9 f9Var, @NotNull k8 priority, @NotNull String eventType, @Nullable a aVar, @NotNull l4 eventTracker) {
        this(c2.c.POST, endpoint, path, f9Var, priority, eventType, aVar, eventTracker);
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
    }

    @Override // com.chartboost.sdk.impl.c2
    public void a(@Nullable CBError error, @Nullable CBNetworkServerResponse serverResponse) throws JSONException {
        if (error == null) {
            return;
        }
        b7.d("Request failure: " + getCom.ss.ttvideoengine.model.VideoThumbInfo.KEY_URI java.lang.String() + " status: " + error.getErrorDesc(), null);
        a aVar = this.callback;
        if (aVar != null) {
            aVar.a(this, error);
        }
        a(serverResponse, error);
    }

    @Override // com.chartboost.sdk.impl.c2
    public void a(@Nullable JSONObject response, @Nullable CBNetworkServerResponse serverResponse) throws JSONException {
        b7.d("Request success: " + getCom.ss.ttvideoengine.model.VideoThumbInfo.KEY_URI java.lang.String() + " status: " + (serverResponse != null ? serverResponse.getStatusCode() : -1), null);
        a aVar = this.callback;
        if (aVar != null) {
            aVar.a(this, response);
        }
        a(serverResponse, (CBError) null);
    }

    public final e2<JSONObject> a(String errorMessage) throws JSONException {
        JSONObject jSONObjectB = b(404, errorMessage);
        e2.Companion companion = e2.INSTANCE;
        CBError.c cVar = CBError.c.HTTP_NOT_FOUND;
        String string = jSONObjectB.toString();
        Intrinsics.checkNotNullExpressionValue(string, "errorJson.toString()");
        return companion.a(new CBError(cVar, string));
    }

    public final e2<JSONObject> a(int status, String errorMessage) throws JSONException {
        JSONObject jSONObjectB = b(status, errorMessage);
        e2.Companion companion = e2.INSTANCE;
        CBError.c cVar = CBError.c.HTTP_NOT_OK;
        String string = jSONObjectB.toString();
        Intrinsics.checkNotNullExpressionValue(string, "errorJson.toString()");
        return companion.a(new CBError(cVar, string));
    }

    public final e2<JSONObject> a(Exception e) {
        e2.Companion companion = e2.INSTANCE;
        CBError.c cVar = CBError.c.MISCELLANEOUS;
        String localizedMessage = e.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = "";
        }
        return companion.a(new CBError(cVar, localizedMessage));
    }

    @Override // com.chartboost.sdk.impl.c2
    @Nullable
    public e2<JSONObject> a(@Nullable CBNetworkServerResponse serverResponse) {
        byte[] data;
        try {
            if (serverResponse == null || (data = serverResponse.getData()) == null) {
                data = new byte[0];
            }
            JSONObject jSONObject = new JSONObject(new String(data, Charsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            sb.append("Request ");
            sb.append(i());
            sb.append(" succeeded. Response code: ");
            sb.append(serverResponse != null ? Integer.valueOf(serverResponse.getStatusCode()) : null);
            sb.append(", body: ");
            sb.append(jSONObject.toString(4));
            b7.d(sb.toString(), null);
            if (this.checkStatusInResponseBody) {
                int iOptInt = jSONObject.optInt("status");
                String innerMessage = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
                if (iOptInt == 404) {
                    Intrinsics.checkNotNullExpressionValue(innerMessage, "innerMessage");
                    return a(innerMessage);
                }
                if (iOptInt < 200 || iOptInt > 299) {
                    b7.b("Request failed due to status code " + iOptInt + " in message", null);
                    Intrinsics.checkNotNullExpressionValue(innerMessage, "innerMessage");
                    return a(iOptInt, innerMessage);
                }
            }
            return e2.INSTANCE.a((e2.Companion) jSONObject);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            b(message);
            b7.b("parseServerResponse", e);
            return a(e);
        }
    }

    public final void a(CBNetworkServerResponse response, CBError error) throws JSONException {
        String string;
        String errorDesc;
        CBError.d type;
        z1.a aVarA = z1.a("endpoint", i());
        String str = "None";
        z1.a aVarA2 = z1.a("statuscode", response == null ? "None" : Integer.valueOf(response.getStatusCode()));
        if (error == null || (type = error.getType()) == null || (string = type.toString()) == null) {
            string = "None";
        }
        z1.a aVarA3 = z1.a("error", string);
        if (error != null && (errorDesc = error.getErrorDesc()) != null) {
            str = errorDesc;
        }
        JSONObject jSONObjectA = z1.a(aVarA, aVarA2, aVarA3, z1.a("errorDescription", str), z1.a("retryCount", (Object) 0));
        Intrinsics.checkNotNullExpressionValue(jSONObjectA, "jsonObject(\n            …Count\", 0),\n            )");
        b7.a("sendToSessionLogs: " + jSONObjectA, null);
    }

    public final void a(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.body = jSONObject;
    }

    public final void a(@Nullable JSONArray jSONArray) {
        this.bodyArray = jSONArray;
    }
}
