package com.chartboost.sdk.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0012\u001a\u00020\t\u0012\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0018"}, d2 = {"Lcom/chartboost/sdk/impl/n3;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "configVariant", "b", "Z", "()Z", "webViewEnabled", "c", "getWebViewVersion", "webViewVersion", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.n3, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class ConfigurationBodyFields {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String configVariant;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean webViewEnabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String webViewVersion;

    public ConfigurationBodyFields(@Nullable String str, boolean z, @NotNull String webViewVersion) {
        Intrinsics.checkNotNullParameter(webViewVersion, "webViewVersion");
        this.configVariant = str;
        this.webViewEnabled = z;
        this.webViewVersion = webViewVersion;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getConfigVariant() {
        return this.configVariant;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getWebViewEnabled() {
        return this.webViewEnabled;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigurationBodyFields)) {
            return false;
        }
        ConfigurationBodyFields configurationBodyFields = (ConfigurationBodyFields) other;
        return Intrinsics.areEqual(this.configVariant, configurationBodyFields.configVariant) && this.webViewEnabled == configurationBodyFields.webViewEnabled && Intrinsics.areEqual(this.webViewVersion, configurationBodyFields.webViewVersion);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.configVariant;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.webViewEnabled;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((iHashCode + i) * 31) + this.webViewVersion.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConfigurationBodyFields(configVariant=" + this.configVariant + ", webViewEnabled=" + this.webViewEnabled + ", webViewVersion=" + this.webViewVersion + ')';
    }
}
