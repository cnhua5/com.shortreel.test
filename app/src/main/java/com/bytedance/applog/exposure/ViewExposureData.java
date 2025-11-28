package com.bytedance.applog.exposure;

import com.bytedance.applog.exposure.IExposureConfig;
import com.thinkup.expressad.foundation.on.on.o.m;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p186o00o0o00o0.O0O0oO0O0o;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\tJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ8\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/bytedance/applog/exposure/ViewExposureData;", "Config", "Lcom/bytedance/applog/exposure/IExposureConfig;", "", "eventName", "", "properties", "Lorg/json/JSONObject;", m.nno, "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/bytedance/applog/exposure/IExposureConfig;)V", "getConfig", "()Lcom/bytedance/applog/exposure/IExposureConfig;", "setConfig", "(Lcom/bytedance/applog/exposure/IExposureConfig;)V", "Lcom/bytedance/applog/exposure/IExposureConfig;", "getEventName", "()Ljava/lang/String;", "getProperties", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/bytedance/applog/exposure/IExposureConfig;)Lcom/bytedance/applog/exposure/ViewExposureData;", "equals", "", "other", "hashCode", "", "toString", "agent_liteGlobalRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes3.dex */
public final /* data */ class ViewExposureData<Config extends IExposureConfig> {

    @Nullable
    public final String a;

    @Nullable
    public final JSONObject b;

    @Nullable
    public Config c;

    public ViewExposureData() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ViewExposureData copy$default(ViewExposureData viewExposureData, String str, JSONObject jSONObject, IExposureConfig iExposureConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            str = viewExposureData.a;
        }
        if ((i & 2) != 0) {
            jSONObject = viewExposureData.b;
        }
        if ((i & 4) != 0) {
            iExposureConfig = viewExposureData.c;
        }
        return viewExposureData.copy(str, jSONObject, iExposureConfig);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getA() {
        return this.a;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final JSONObject getB() {
        return this.b;
    }

    @Nullable
    public final Config component3() {
        return this.c;
    }

    @NotNull
    public final ViewExposureData<Config> copy(@Nullable String eventName, @Nullable JSONObject properties, @Nullable Config config) {
        return new ViewExposureData<>(eventName, properties, config);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewExposureData)) {
            return false;
        }
        ViewExposureData viewExposureData = (ViewExposureData) other;
        return Intrinsics.areEqual(this.a, viewExposureData.a) && Intrinsics.areEqual(this.b, viewExposureData.b) && Intrinsics.areEqual(this.c, viewExposureData.c);
    }

    @Nullable
    public final Config getConfig() {
        return this.c;
    }

    @Nullable
    public final String getEventName() {
        return this.a;
    }

    @Nullable
    public final JSONObject getProperties() {
        return this.b;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        JSONObject jSONObject = this.b;
        int iHashCode2 = (iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31;
        Config config = this.c;
        return iHashCode2 + (config != null ? config.hashCode() : 0);
    }

    public final void setConfig(@Nullable Config config) {
        this.c = config;
    }

    @NotNull
    public String toString() {
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("ViewExposureData(eventName=");
        sbM16348oOooooOooo.append(this.a);
        sbM16348oOooooOooo.append(", properties=");
        sbM16348oOooooOooo.append(this.b);
        sbM16348oOooooOooo.append(", config=");
        sbM16348oOooooOooo.append(this.c);
        sbM16348oOooooOooo.append(")");
        return sbM16348oOooooOooo.toString();
    }

    public ViewExposureData(@Nullable String str, @Nullable JSONObject jSONObject, @Nullable Config config) {
        this.a = str;
        this.b = jSONObject;
        this.c = config;
    }

    public /* synthetic */ ViewExposureData(String str, JSONObject jSONObject, IExposureConfig iExposureConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : jSONObject, (i & 4) != 0 ? null : iExposureConfig);
    }
}
