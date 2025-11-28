package com.chartboost.sdk.impl;

import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b+\u0010,JW\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0012\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0012\u0010\u0017JY\u0010\u0012\u001a\u0004\u0018\u00010\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u001aJI\u0010\u0012\u001a\u0004\u0018\u00010\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\nH\u0002¢\u0006\u0004\b\u0012\u0010\u001bJ%\u0010\u0012\u001a\u0004\u0018\u00010\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u001cJ9\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u001eJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\nH\u0002¢\u0006\u0004\b\u0012\u0010\u001fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\"J\u0019\u0010\u0012\u001a\u0004\u0018\u00010#2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/chartboost/sdk/impl/v7;", "", "Lcom/chartboost/sdk/impl/p2;", "webView", "Lcom/chartboost/sdk/impl/d7;", GearStrategyConsts.EV_MEDIA_TYPE, "Lcom/chartboost/sdk/impl/f8;", "omidPartner", "", "omidJsServiceContent", "", "Lcom/chartboost/sdk/impl/fb;", "verificationScriptResourcesList", "", "isValidationEnabled", "Lcom/chartboost/sdk/impl/eb;", "verificationListConfig", "Lcom/chartboost/sdk/impl/v7$a;", "a", "(Lcom/chartboost/sdk/impl/p2;Lcom/chartboost/sdk/impl/d7;Lcom/chartboost/sdk/impl/f8;Ljava/lang/String;Ljava/util/List;ZLjava/util/List;)Lcom/chartboost/sdk/impl/v7$a;", "Lcom/chartboost/sdk/impl/p;", "adSession", "Lcom/chartboost/sdk/impl/c7;", "(Lcom/chartboost/sdk/impl/d7;Lcom/chartboost/sdk/impl/p;)Lcom/chartboost/sdk/impl/c7;", "webview", "Lcom/chartboost/sdk/impl/r;", "(Lcom/chartboost/sdk/impl/f8;Ljava/lang/String;Ljava/util/List;ZLjava/util/List;Lcom/chartboost/sdk/impl/d7;Lcom/chartboost/sdk/impl/p2;)Lcom/chartboost/sdk/impl/r;", "(Lcom/chartboost/sdk/impl/f8;Ljava/lang/String;Ljava/util/List;ZLjava/util/List;)Lcom/chartboost/sdk/impl/r;", "(Lcom/chartboost/sdk/impl/f8;Lcom/chartboost/sdk/impl/p2;)Lcom/chartboost/sdk/impl/r;", "resources", "(Ljava/util/List;Ljava/util/List;Z)Ljava/util/List;", "(Ljava/util/List;)Ljava/util/List;", "url", "Ljava/net/URL;", "(Ljava/lang/String;)Ljava/net/URL;", "Lcom/chartboost/sdk/impl/q;", "(Lcom/chartboost/sdk/impl/d7;)Lcom/chartboost/sdk/impl/q;", "Lcom/chartboost/sdk/impl/q3;", "b", "(Lcom/chartboost/sdk/impl/d7;)Lcom/chartboost/sdk/impl/q3;", "Lcom/chartboost/sdk/impl/e8;", "c", "(Lcom/chartboost/sdk/impl/d7;)Lcom/chartboost/sdk/impl/e8;", "<init>", "()V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nOpenMeasurementSessionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenMeasurementSessionBuilder.kt\ncom/chartboost/sdk/internal/measurement/OpenMeasurementSessionBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,221:1\n1549#2:222\n1620#2,3:223\n*S KotlinDebug\n*F\n+ 1 OpenMeasurementSessionBuilder.kt\ncom/chartboost/sdk/internal/measurement/OpenMeasurementSessionBuilder\n*L\n157#1:222\n157#1:223,3\n*E\n"})
/* loaded from: classes4.dex */
public final class v7 {

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\r\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\r\u0010\u0017R$\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\r\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/chartboost/sdk/impl/v7$a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/chartboost/sdk/impl/p;", "a", "Lcom/chartboost/sdk/impl/p;", "c", "()Lcom/chartboost/sdk/impl/p;", "(Lcom/chartboost/sdk/impl/p;)V", "omSession", "Lcom/chartboost/sdk/impl/k;", "b", "Lcom/chartboost/sdk/impl/k;", "()Lcom/chartboost/sdk/impl/k;", "(Lcom/chartboost/sdk/impl/k;)V", "omAdEvents", "Lcom/chartboost/sdk/impl/c7;", "Lcom/chartboost/sdk/impl/c7;", "()Lcom/chartboost/sdk/impl/c7;", "setMediaEvents", "(Lcom/chartboost/sdk/impl/c7;)V", "mediaEvents", "<init>", "(Lcom/chartboost/sdk/impl/p;Lcom/chartboost/sdk/impl/k;Lcom/chartboost/sdk/impl/c7;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
    /* renamed from: com.chartboost.sdk.impl.v7$a, reason: from toString */
    public static final /* data */ class OMSessionHolder {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public p omSession;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public k omAdEvents;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public c7 mediaEvents;

        public OMSessionHolder(@Nullable p pVar, @Nullable k kVar, @Nullable c7 c7Var) {
            this.omSession = pVar;
            this.omAdEvents = kVar;
            this.mediaEvents = c7Var;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final c7 getMediaEvents() {
            return this.mediaEvents;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final k getOmAdEvents() {
            return this.omAdEvents;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final p getOmSession() {
            return this.omSession;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OMSessionHolder)) {
                return false;
            }
            OMSessionHolder oMSessionHolder = (OMSessionHolder) other;
            return Intrinsics.areEqual(this.omSession, oMSessionHolder.omSession) && Intrinsics.areEqual(this.omAdEvents, oMSessionHolder.omAdEvents) && Intrinsics.areEqual(this.mediaEvents, oMSessionHolder.mediaEvents);
        }

        public int hashCode() {
            p pVar = this.omSession;
            int iHashCode = (pVar == null ? 0 : pVar.hashCode()) * 31;
            k kVar = this.omAdEvents;
            int iHashCode2 = (iHashCode + (kVar == null ? 0 : kVar.hashCode())) * 31;
            c7 c7Var = this.mediaEvents;
            return iHashCode2 + (c7Var != null ? c7Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OMSessionHolder(omSession=" + this.omSession + ", omAdEvents=" + this.omAdEvents + ", mediaEvents=" + this.mediaEvents + ')';
        }

        public final void a(@Nullable k kVar) {
            this.omAdEvents = kVar;
        }

        public final void a(@Nullable p pVar) {
            this.omSession = pVar;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d7.values().length];
            try {
                iArr[d7.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d7.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d7.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d7.AUDIO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d7.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    public final List<fb> a(List<fb> resources, List<VerificationModel> verificationListConfig, boolean isValidationEnabled) {
        ArrayList arrayList = new ArrayList();
        if (isValidationEnabled) {
            arrayList.addAll(a(verificationListConfig));
        }
        arrayList.addAll(resources);
        return arrayList;
    }

    public final q3 b(d7 d7Var) {
        int i = b.a[d7Var.ordinal()];
        if (i == 1) {
            return q3.NATIVE_DISPLAY;
        }
        if (i == 2) {
            return q3.HTML_DISPLAY;
        }
        if (i == 3) {
            return q3.VIDEO;
        }
        if (i == 4) {
            return q3.AUDIO;
        }
        if (i == 5) {
            return q3.NATIVE_DISPLAY;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final e8 c(d7 d7Var) {
        int i = b.a[d7Var.ordinal()];
        if (i == 1) {
            return e8.NATIVE;
        }
        if (i == 2) {
            return e8.NONE;
        }
        if (i == 3) {
            return e8.NATIVE;
        }
        if (i == 4) {
            return e8.NATIVE;
        }
        if (i == 5) {
            return e8.NATIVE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final q a(d7 d7Var) {
        try {
            return q.a(b(d7Var), n6.BEGIN_TO_RENDER, e8.NATIVE, c(d7Var), false);
        } catch (IllegalArgumentException e) {
            b7.a("buildAdSessionVideoConfig error", e);
            return null;
        }
    }

    public final r a(f8 omidPartner, p2 webView) {
        try {
            return r.a(omidPartner, webView, null, null);
        } catch (IllegalArgumentException e) {
            b7.a("buildHtmlContext error", e);
            return null;
        }
    }

    public final r a(f8 omidPartner, String omidJsServiceContent, List<fb> verificationScriptResourcesList, boolean isValidationEnabled, List<VerificationModel> verificationListConfig) {
        try {
            return r.a(omidPartner, omidJsServiceContent, a(verificationScriptResourcesList, verificationListConfig, isValidationEnabled), null, null);
        } catch (IllegalArgumentException e) {
            b7.a("buildNativeContext error", e);
            return null;
        }
    }

    public final List<fb> a(List<VerificationModel> verificationListConfig) {
        try {
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(verificationListConfig, 10));
            for (VerificationModel verificationModel : verificationListConfig) {
                arrayList.add(fb.a(verificationModel.getVendor(), a(verificationModel.getUrl()), verificationModel.getParams()));
            }
            return arrayList;
        } catch (Exception e) {
            b7.a("buildVerificationResources error", e);
            return CollectionsKt.emptyList();
        }
    }

    public final c7 a(d7 d7Var, p adSession) {
        if (d7Var == d7.HTML) {
            return null;
        }
        return c7.a(adSession);
    }

    @Nullable
    public final OMSessionHolder a(@NotNull p2 webView, @NotNull d7 d7Var, @Nullable f8 omidPartner, @Nullable String omidJsServiceContent, @NotNull List<fb> verificationScriptResourcesList, boolean isValidationEnabled, @NotNull List<VerificationModel> verificationListConfig) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(d7Var, "mtype");
        Intrinsics.checkNotNullParameter(verificationScriptResourcesList, "verificationScriptResourcesList");
        Intrinsics.checkNotNullParameter(verificationListConfig, "verificationListConfig");
        try {
            p it = p.a(a(d7Var), a(omidPartner, omidJsServiceContent, verificationScriptResourcesList, isValidationEnabled, verificationListConfig, d7Var, webView));
            it.a(webView);
            k kVarA = k.a(it);
            Intrinsics.checkNotNullExpressionValue(it, "it");
            return new OMSessionHolder(it, kVarA, a(d7Var, it));
        } catch (Exception e) {
            b7.b("OMSDK create session exception", e);
            return null;
        }
    }

    public final r a(f8 omidPartner, String omidJsServiceContent, List<fb> verificationScriptResourcesList, boolean isValidationEnabled, List<VerificationModel> verificationListConfig, d7 d7Var, p2 webview) {
        if (d7Var == d7.HTML) {
            return a(omidPartner, webview);
        }
        return a(omidPartner, omidJsServiceContent, verificationScriptResourcesList, isValidationEnabled, verificationListConfig);
    }

    public final URL a(String url) {
        try {
            return new URL(url);
        } catch (Exception e) {
            b7.a("buildVerificationResources invalid url", e);
            return null;
        }
    }
}
