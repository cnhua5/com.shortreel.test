package com.chartboost.heliumsdk.controllers;

import android.content.Context;
import com.chartboost.heliumsdk.PartnerConsents;
import com.chartboost.heliumsdk.controllers.PrivacyController;
import com.chartboost.heliumsdk.domain.AdFormat;
import com.chartboost.heliumsdk.domain.AdInteractionListener;
import com.chartboost.heliumsdk.domain.AdapterInfo;
import com.chartboost.heliumsdk.domain.AppConfigStorage;
import com.chartboost.heliumsdk.domain.ChartboostMediationAdException;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.domain.EventResult;
import com.chartboost.heliumsdk.domain.GdprConsentStatus;
import com.chartboost.heliumsdk.domain.Metrics;
import com.chartboost.heliumsdk.domain.MetricsError;
import com.chartboost.heliumsdk.domain.MetricsManager;
import com.chartboost.heliumsdk.domain.PartnerAd;
import com.chartboost.heliumsdk.domain.PartnerAdListener;
import com.chartboost.heliumsdk.domain.PartnerAdapter;
import com.chartboost.heliumsdk.domain.PartnerConfiguration;
import com.chartboost.heliumsdk.network.Endpoints;
import com.chartboost.heliumsdk.utils.LogController;
import com.thinkup.core.express.m.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 d2\u00020\u0001:\u0003defB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0010\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#H\u0002J&\u0010$\u001a\u00020\u00192\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010(\u001a\u00020)H\u0002ø\u0001\u0000¢\u0006\u0002\u0010*J.\u0010+\u001a\u00020\u00192\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190&2\u0006\u0010,\u001a\u00020\u00062\u0006\u0010(\u001a\u00020)H\u0002ø\u0001\u0000¢\u0006\u0002\u0010-J&\u0010.\u001a\u00020\u00192\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010(\u001a\u00020)H\u0002ø\u0001\u0000¢\u0006\u0002\u0010*J%\u0010/\u001a\u0002002\u0016\u00101\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000102\"\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u00103J9\u00104\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000505052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010:J\u000e\u0010;\u001a\u00020\u00192\u0006\u0010<\u001a\u00020'Jd\u0010=\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u00106\u001a\u0002072\u0006\u0010 \u001a\u00020\u00052\b\u0010>\u001a\u0004\u0018\u00010\u00052\u0006\u0010?\u001a\u0002002\u0006\u00108\u001a\u00020@2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020)0B2\b\u0010C\u001a\u0004\u0018\u00010\u0005H\u0080@ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ3\u0010F\u001a\u00020G2\u0006\u00106\u001a\u0002072\b\u0010<\u001a\u0004\u0018\u00010'2\u0006\u0010H\u001a\u00020\u00052\u0006\u0010I\u001a\u00020\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010JJ-\u0010K\u001a\u00020\u00192\u0006\u00106\u001a\u0002072\b\u0010L\u001a\u0004\u0018\u0001002\u0006\u0010M\u001a\u00020\u00052\u0006\u0010N\u001a\u00020O¢\u0006\u0002\u0010PJ-\u0010Q\u001a\u00020\u00192\u0006\u00106\u001a\u0002072\b\u0010R\u001a\u0004\u0018\u0001002\u0006\u0010S\u001a\u00020T2\u0006\u0010N\u001a\u00020O¢\u0006\u0002\u0010UJ1\u0010V\u001a\u00020\u00192\u0006\u00106\u001a\u0002072\u0006\u0010,\u001a\u00020\u00062\u0006\u0010W\u001a\u00020X2\u0006\u0010(\u001a\u00020)H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010YJ\u0010\u0010Z\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u0006H\u0002JT\u0010[\u001a\u00020\u00192\u0006\u00106\u001a\u0002072\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020X052\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\u0014\u0010_\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010a\u0012\u0004\u0012\u00020\u00190`J\u0016\u0010b\u001a\u00020\u00192\u0006\u00106\u001a\u0002072\u0006\u0010c\u001a\u000200R&\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006g"}, d2 = {"Lcom/chartboost/heliumsdk/controllers/PartnerController;", "", "()V", "adapters", "", "", "Lcom/chartboost/heliumsdk/domain/PartnerAdapter;", "getAdapters", "()Ljava/util/Map;", "setAdapters", "(Ljava/util/Map;)V", "allAdapterInfo", "", "Lcom/chartboost/heliumsdk/domain/AdapterInfo;", "getAllAdapterInfo", "()Ljava/util/List;", "initStatuses", "Lcom/chartboost/heliumsdk/controllers/PartnerController$PartnerInitializationStatus;", "getInitStatuses", "setInitStatuses", "prebidFetchTimeoutMs", "", "getPrebidFetchTimeoutMs", "()J", "createAdapters", "", "classNames", "", "createPartnerAdListener", "Lcom/chartboost/heliumsdk/domain/PartnerAdListener;", "adInteractionListener", "Lcom/chartboost/heliumsdk/domain/AdInteractionListener;", "auctionId", "getLoadTimeoutMs", "format", "Lcom/chartboost/heliumsdk/domain/AdFormat;", "handleLoadResult", "result", "Lkotlin/Result;", "Lcom/chartboost/heliumsdk/domain/PartnerAd;", "metrics", "Lcom/chartboost/heliumsdk/domain/Metrics;", "(Ljava/lang/Object;Lcom/chartboost/heliumsdk/domain/Metrics;)V", "handleSetupResult", "adapter", "(Ljava/lang/Object;Lcom/chartboost/heliumsdk/domain/PartnerAdapter;Lcom/chartboost/heliumsdk/domain/Metrics;)V", "handleShowResult", "requiredDataIsValid", "", "data", "", "([Ljava/lang/Object;)Z", "routeGetBidderInformation", "", "context", "Landroid/content/Context;", "request", "Lcom/chartboost/heliumsdk/domain/PreBidRequest;", "(Landroid/content/Context;Lcom/chartboost/heliumsdk/domain/PreBidRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "routeInvalidate", "partnerAd", "routeLoad", "lineItemId", "isMediation", "Lcom/chartboost/heliumsdk/domain/PartnerAdLoadRequest;", "loadMetricsSet", "", o.o, "routeLoad-eH_QyT8$Helium_release", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZLcom/chartboost/heliumsdk/domain/PartnerAdLoadRequest;Ljava/util/Set;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "routeShow", "Lcom/chartboost/heliumsdk/controllers/PartnerController$PartnerShowResult;", "auctionIdentifier", "loadId", "(Landroid/content/Context;Lcom/chartboost/heliumsdk/domain/PartnerAd;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setCcpaConsent", "hasGrantedCcpaConsent", "privacyString", "partnerConsents", "Lcom/chartboost/heliumsdk/PartnerConsents;", "(Landroid/content/Context;Ljava/lang/Boolean;Ljava/lang/String;Lcom/chartboost/heliumsdk/PartnerConsents;)V", "setGdpr", "applies", "status", "Lcom/chartboost/heliumsdk/domain/GdprConsentStatus;", "(Landroid/content/Context;Ljava/lang/Boolean;Lcom/chartboost/heliumsdk/domain/GdprConsentStatus;Lcom/chartboost/heliumsdk/PartnerConsents;)V", "setUp", "partnerConfiguration", "Lcom/chartboost/heliumsdk/domain/PartnerConfiguration;", "(Landroid/content/Context;Lcom/chartboost/heliumsdk/domain/PartnerAdapter;Lcom/chartboost/heliumsdk/domain/PartnerConfiguration;Lcom/chartboost/heliumsdk/domain/Metrics;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setUpAdapterInfo", "setUpAdapters", "partnerConfigurationMap", "adapterClasses", "skippedPartnerIds", "onPartnerInitializationComplete", "Lkotlin/Function1;", "Lcom/chartboost/heliumsdk/domain/ChartboostMediationError;", "setUserSubjectToCoppa", "isSubjectToCoppa", "Companion", "PartnerInitializationStatus", "PartnerShowResult", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPartnerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,969:1\n49#2,4:970\n49#2,4:980\n49#2,4:985\n49#2,4:989\n49#2,4:993\n215#3,2:974\n215#3,2:976\n215#3,2:978\n1#4:984\n1855#5,2:997\n12541#6,2:999\n*S KotlinDebug\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController\n*L\n145#1:970,4\n351#1:980,4\n452#1:985,4\n620#1:989,4\n696#1:993,4\n250#1:974,2\n279#1:976,2\n315#1:978,2\n715#1:997,2\n952#1:999,2\n*E\n"})
/* loaded from: classes4.dex */
public final class PartnerController {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static Map<String, AdapterInfo> adapterInfo = new LinkedHashMap();

    @NotNull
    private Map<String, PartnerAdapter> adapters = new ConcurrentHashMap();

    @NotNull
    private Map<String, PartnerInitializationStatus> initStatuses = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R&\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/chartboost/heliumsdk/controllers/PartnerController$Companion;", "", "()V", "adapterInfo", "", "", "Lcom/chartboost/heliumsdk/domain/AdapterInfo;", "getAdapterInfo", "()Ljava/util/Map;", "setAdapterInfo", "(Ljava/util/Map;)V", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Map<String, AdapterInfo> getAdapterInfo() {
            return PartnerController.adapterInfo;
        }

        public final void setAdapterInfo(@NotNull Map<String, AdapterInfo> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            PartnerController.adapterInfo = map;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/chartboost/heliumsdk/controllers/PartnerController$PartnerInitializationStatus;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "IDLE", "INITIALIZING", "INITIALIZED", "FAILED", "SKIPPED", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum PartnerInitializationStatus {
        IDLE(0),
        INITIALIZING(1),
        INITIALIZED(2),
        FAILED(3),
        SKIPPED(4);

        private final int value;

        PartnerInitializationStatus(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/chartboost/heliumsdk/controllers/PartnerController$PartnerShowResult;", "", "partnerAd", "Lcom/chartboost/heliumsdk/domain/PartnerAd;", "metrics", "", "Lcom/chartboost/heliumsdk/domain/Metrics;", "(Lcom/chartboost/heliumsdk/domain/PartnerAd;Ljava/util/Set;)V", "getMetrics", "()Ljava/util/Set;", "getPartnerAd", "()Lcom/chartboost/heliumsdk/domain/PartnerAd;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class PartnerShowResult {

        @NotNull
        private final Set<Metrics> metrics;

        @Nullable
        private final PartnerAd partnerAd;

        public PartnerShowResult(@Nullable PartnerAd partnerAd, @NotNull Set<Metrics> metrics) {
            Intrinsics.checkNotNullParameter(metrics, "metrics");
            this.partnerAd = partnerAd;
            this.metrics = metrics;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PartnerShowResult copy$default(PartnerShowResult partnerShowResult, PartnerAd partnerAd, Set set, int i, Object obj) {
            if ((i & 1) != 0) {
                partnerAd = partnerShowResult.partnerAd;
            }
            if ((i & 2) != 0) {
                set = partnerShowResult.metrics;
            }
            return partnerShowResult.copy(partnerAd, set);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final PartnerAd getPartnerAd() {
            return this.partnerAd;
        }

        @NotNull
        public final Set<Metrics> component2() {
            return this.metrics;
        }

        @NotNull
        public final PartnerShowResult copy(@Nullable PartnerAd partnerAd, @NotNull Set<Metrics> metrics) {
            Intrinsics.checkNotNullParameter(metrics, "metrics");
            return new PartnerShowResult(partnerAd, metrics);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartnerShowResult)) {
                return false;
            }
            PartnerShowResult partnerShowResult = (PartnerShowResult) other;
            return Intrinsics.areEqual(this.partnerAd, partnerShowResult.partnerAd) && Intrinsics.areEqual(this.metrics, partnerShowResult.metrics);
        }

        @NotNull
        public final Set<Metrics> getMetrics() {
            return this.metrics;
        }

        @Nullable
        public final PartnerAd getPartnerAd() {
            return this.partnerAd;
        }

        public int hashCode() {
            PartnerAd partnerAd = this.partnerAd;
            return ((partnerAd == null ? 0 : partnerAd.hashCode()) * 31) + this.metrics.hashCode();
        }

        @NotNull
        public String toString() {
            return "PartnerShowResult(partnerAd=" + this.partnerAd + ", metrics=" + this.metrics + ')';
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdFormat.values().length];
            try {
                iArr[AdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdFormat.ADAPTIVE_BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdFormat.INTERSTITIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdFormat.REWARDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdFormat.REWARDED_INTERSTITIAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/chartboost/heliumsdk/controllers/PartnerController$createPartnerAdListener$1", "Lcom/chartboost/heliumsdk/domain/PartnerAdListener;", "onPartnerAdClicked", "", "partnerAd", "Lcom/chartboost/heliumsdk/domain/PartnerAd;", "onPartnerAdDismissed", "error", "Lcom/chartboost/heliumsdk/domain/ChartboostMediationAdException;", "onPartnerAdExpired", "onPartnerAdImpression", "onPartnerAdRewarded", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.chartboost.heliumsdk.controllers.PartnerController$createPartnerAdListener$1 */
    public static final class AnonymousClass1 implements PartnerAdListener {
        final /* synthetic */ String $auctionId;

        public AnonymousClass1(String str) {
            str = str;
        }

        @Override // com.chartboost.heliumsdk.domain.PartnerAdListener
        public void onPartnerAdClicked(@NotNull PartnerAd partnerAd) {
            Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
            adInteractionListener.onClicked(partnerAd);
        }

        @Override // com.chartboost.heliumsdk.domain.PartnerAdListener
        public void onPartnerAdDismissed(@NotNull PartnerAd partnerAd, @Nullable ChartboostMediationAdException error) {
            Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
            adInteractionListener.onDismissed(partnerAd, error);
        }

        @Override // com.chartboost.heliumsdk.domain.PartnerAdListener
        public void onPartnerAdExpired(@NotNull PartnerAd partnerAd) throws IllegalArgumentException {
            Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
            adInteractionListener.onExpired(partnerAd);
            MetricsManager metricsManager = MetricsManager.INSTANCE;
            Metrics metrics = new Metrics(partnerAd.getRequest().getPartnerId(), Endpoints.Sdk.Event.EXPIRATION);
            metrics.setAuctionId(str);
            MetricsManager.postMetricsData$default(metricsManager, SetsKt.setOf(metrics), null, null, null, null, null, 62, null);
        }

        @Override // com.chartboost.heliumsdk.domain.PartnerAdListener
        public void onPartnerAdImpression(@NotNull PartnerAd partnerAd) {
            Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
            adInteractionListener.onImpressionTracked(partnerAd);
        }

        @Override // com.chartboost.heliumsdk.domain.PartnerAdListener
        public void onPartnerAdRewarded(@NotNull PartnerAd partnerAd) {
            Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
            adInteractionListener.onRewarded(partnerAd);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController", f = "PartnerController.kt", i = {0}, l = {409}, m = "routeGetBidderInformation", n = {"bidTokens"}, s = {"L$0"})
    /* renamed from: com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$1 */
    public static final class C27791 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C27791(Continuation<? super C27791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PartnerController.this.routeGetBidderInformation(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController", f = "PartnerController.kt", i = {0}, l = {684}, m = "routeShow", n = {"internalAdShowResult"}, s = {"L$0"})
    /* renamed from: com.chartboost.heliumsdk.controllers.PartnerController$routeShow$1 */
    public static final class C27801 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C27801(Continuation<? super C27801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PartnerController.this.routeShow(null, null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController", f = "PartnerController.kt", i = {0, 0, 0}, l = {748}, m = "setUp", n = {"this", "adapter", "metrics"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.chartboost.heliumsdk.controllers.PartnerController$setUp$1 */
    public static final class C27811 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C27811(Continuation<? super C27811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PartnerController.this.setUp(null, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PartnerController$setUpAdapters$3", f = "PartnerController.kt", i = {0}, l = {221}, m = "invokeSuspend", n = {"timer"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nPartnerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController$setUpAdapters$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,969:1\n1855#2,2:970\n1549#2:972\n1620#2,3:973\n*S KotlinDebug\n*F\n+ 1 PartnerController.kt\ncom/chartboost/heliumsdk/controllers/PartnerController$setUpAdapters$3\n*L\n165#1:970,2\n202#1:972\n202#1:973,3\n*E\n"})
    /* renamed from: com.chartboost.heliumsdk.controllers.PartnerController$setUpAdapters$3 */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Ref.BooleanRef $initCompletionReported;
        final /* synthetic */ Function1<ChartboostMediationError, Unit> $onPartnerInitializationComplete;
        final /* synthetic */ Map<String, PartnerConfiguration> $partnerConfigurationMap;
        final /* synthetic */ Ref.ObjectRef<ChartboostMediationError> $setUpError;
        final /* synthetic */ Set<String> $skippedPartnerIds;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PartnerController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Set<String> set, PartnerController partnerController, Ref.BooleanRef booleanRef, Function1<? super ChartboostMediationError, Unit> function1, Ref.ObjectRef<ChartboostMediationError> objectRef, Map<String, PartnerConfiguration> map, Context context, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$skippedPartnerIds = set;
            this.this$0 = partnerController;
            this.$initCompletionReported = booleanRef;
            this.$onPartnerInitializationComplete = function1;
            this.$setUpError = objectRef;
            this.$partnerConfigurationMap = map;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$skippedPartnerIds, this.this$0, this.$initCompletionReported, this.$onPartnerInitializationComplete, this.$setUpError, this.$partnerConfigurationMap, this.$context, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            TimerTask timerTask;
            Long lBoxLong;
            String partnerSdkVersion;
            String adapterVersion;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                final Ref.BooleanRef booleanRef = this.$initCompletionReported;
                final Function1<ChartboostMediationError, Unit> function1 = this.$onPartnerInitializationComplete;
                final Ref.ObjectRef<ChartboostMediationError> objectRef = this.$setUpError;
                TimerTask timerTask2 = new TimerTask() { // from class: com.chartboost.heliumsdk.controllers.PartnerController$setUpAdapters$3$invokeSuspend$$inlined$schedule$1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        if (booleanRef.element) {
                            return;
                        }
                        cancel();
                        booleanRef.element = true;
                        function1.invoke(objectRef.element);
                    }
                };
                new Timer().schedule(timerTask2, AppConfigStorage.INSTANCE.getPartnerInitTimeoutSeconds() * 1000);
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                Set<String> set = this.$skippedPartnerIds;
                PartnerController partnerController = this.this$0;
                for (String str : set) {
                    Metrics metrics = new Metrics(str, Endpoints.Sdk.Event.INITIALIZATION);
                    linkedHashSet.add(metrics);
                    partnerController.getInitStatuses().put(str, PartnerInitializationStatus.SKIPPED);
                    metrics.setStart(Boxing.boxLong(System.currentTimeMillis()));
                    metrics.setEnd(Boxing.boxLong(System.currentTimeMillis()));
                    Long end = metrics.getEnd();
                    if (end != null) {
                        long jLongValue = end.longValue();
                        Long start = metrics.getStart();
                        lBoxLong = Boxing.boxLong(jLongValue - (start != null ? start.longValue() : 0L));
                    } else {
                        lBoxLong = Boxing.boxLong(0L);
                    }
                    metrics.setDuration(lBoxLong);
                    PartnerAdapter partnerAdapter = partnerController.getAdapters().get(str);
                    String str2 = "";
                    if (partnerAdapter == null || (partnerSdkVersion = partnerAdapter.getPartnerSdkVersion()) == null) {
                        partnerSdkVersion = "";
                    }
                    metrics.setPartnerSdkVersion(partnerSdkVersion);
                    PartnerAdapter partnerAdapter2 = partnerController.getAdapters().get(str);
                    if (partnerAdapter2 != null && (adapterVersion = partnerAdapter2.getAdapterVersion()) != null) {
                        str2 = adapterVersion;
                    }
                    metrics.setPartnerAdapterVersion(str2);
                    ChartboostMediationError chartboostMediationError = ChartboostMediationError.CM_INITIALIZATION_SKIPPED;
                    metrics.setChartboostMediationError(chartboostMediationError);
                    metrics.setChartboostMediationErrorMessage(chartboostMediationError.getMessage());
                    partnerController.getAdapters().remove(str);
                }
                new Timer().schedule(new TimerTask() { // from class: com.chartboost.heliumsdk.controllers.PartnerController$setUpAdapters$3$invokeSuspend$$inlined$schedule$2
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() throws IllegalArgumentException {
                        MetricsManager metricsManager = MetricsManager.INSTANCE;
                        Set set2 = linkedHashSet;
                        AppConfigStorage appConfigStorage = AppConfigStorage.INSTANCE;
                        MetricsError.JsonParseError parsingError = appConfigStorage.getParsingError();
                        MetricsManager.postMetricsData$default(metricsManager, set2, null, null, null, null, parsingError != null ? new EventResult.SdkInitializationResult.InitResult2B(parsingError) : appConfigStorage.getValidCachedConfigExists() ? EventResult.SdkInitializationResult.InitResult2A.INSTANCE : EventResult.SdkInitializationResult.InitResult1A.INSTANCE, 30, null);
                        cancel();
                    }
                }, AppConfigStorage.INSTANCE.getInitializationMetricsPostTimeout() * 1000);
                Set<String> setKeySet = this.this$0.getAdapters().keySet();
                PartnerController partnerController2 = this.this$0;
                Map<String, PartnerConfiguration> map = this.$partnerConfigurationMap;
                Context context = this.$context;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setKeySet, 10));
                for (String str3 : setKeySet) {
                    Metrics metrics2 = new Metrics(str3, Endpoints.Sdk.Event.INITIALIZATION);
                    linkedHashSet.add(metrics2);
                    Map<String, PartnerConfiguration> map2 = map;
                    Context context2 = context;
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new PartnerController$setUpAdapters$3$3$1(partnerController2, str3, map2, metrics2, context2, null), 3, null));
                    map = map2;
                    context = context2;
                }
                this.L$0 = timerTask2;
                this.label = 1;
                if (AwaitKt.awaitAll(arrayList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timerTask = timerTask2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                timerTask = (TimerTask) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (!this.$initCompletionReported.element) {
                timerTask.cancel();
                this.$initCompletionReported.element = true;
                this.$onPartnerInitializationComplete.invoke(this.$setUpError.element);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void createAdapters(Set<String> classNames) throws IllegalAccessException, InstantiationException {
        for (String str : classNames) {
            try {
                Object objNewInstance = Class.forName(str).newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.chartboost.heliumsdk.domain.PartnerAdapter");
                PartnerAdapter partnerAdapter = (PartnerAdapter) objNewInstance;
                this.adapters.put(partnerAdapter.getPartnerId(), partnerAdapter);
                this.initStatuses.put(partnerAdapter.getPartnerId(), PartnerInitializationStatus.IDLE);
            } catch (Exception e) {
                LogController.INSTANCE.e("Failed to create adapter " + str + ". Error: " + e.getMessage() + ".The associated network will not be initialized.");
            }
        }
    }

    public final PartnerAdListener createPartnerAdListener(AdInteractionListener adInteractionListener, String auctionId) {
        return new PartnerAdListener() { // from class: com.chartboost.heliumsdk.controllers.PartnerController.createPartnerAdListener.1
            final /* synthetic */ String $auctionId;

            public AnonymousClass1(String auctionId2) {
                str = auctionId2;
            }

            @Override // com.chartboost.heliumsdk.domain.PartnerAdListener
            public void onPartnerAdClicked(@NotNull PartnerAd partnerAd) {
                Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                adInteractionListener.onClicked(partnerAd);
            }

            @Override // com.chartboost.heliumsdk.domain.PartnerAdListener
            public void onPartnerAdDismissed(@NotNull PartnerAd partnerAd, @Nullable ChartboostMediationAdException error) {
                Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                adInteractionListener.onDismissed(partnerAd, error);
            }

            @Override // com.chartboost.heliumsdk.domain.PartnerAdListener
            public void onPartnerAdExpired(@NotNull PartnerAd partnerAd) throws IllegalArgumentException {
                Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                adInteractionListener.onExpired(partnerAd);
                MetricsManager metricsManager = MetricsManager.INSTANCE;
                Metrics metrics = new Metrics(partnerAd.getRequest().getPartnerId(), Endpoints.Sdk.Event.EXPIRATION);
                metrics.setAuctionId(str);
                MetricsManager.postMetricsData$default(metricsManager, SetsKt.setOf(metrics), null, null, null, null, null, 62, null);
            }

            @Override // com.chartboost.heliumsdk.domain.PartnerAdListener
            public void onPartnerAdImpression(@NotNull PartnerAd partnerAd) {
                Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                adInteractionListener.onImpressionTracked(partnerAd);
            }

            @Override // com.chartboost.heliumsdk.domain.PartnerAdListener
            public void onPartnerAdRewarded(@NotNull PartnerAd partnerAd) {
                Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
                adInteractionListener.onRewarded(partnerAd);
            }
        };
    }

    public final long getLoadTimeoutMs(AdFormat format) {
        int bannerLoadTimeoutSeconds;
        int i = WhenMappings.$EnumSwitchMapping$0[format.ordinal()];
        if (i == 1 || i == 2) {
            bannerLoadTimeoutSeconds = AppConfigStorage.INSTANCE.getBannerLoadTimeoutSeconds();
        } else if (i == 3 || i == 4 || i == 5) {
            bannerLoadTimeoutSeconds = AppConfigStorage.INSTANCE.getFullscreenLoadTimeoutSeconds();
        } else {
            LogController.INSTANCE.e("Unknown ad format: " + format + ". Using default timeout.");
            bannerLoadTimeoutSeconds = AppConfigStorage.INSTANCE.getFullscreenLoadTimeoutSeconds();
        }
        return bannerLoadTimeoutSeconds * 1000;
    }

    public final long getPrebidFetchTimeoutMs() {
        return AppConfigStorage.INSTANCE.getPrebidFetchTimeoutSeconds() * 1000;
    }

    public final void handleLoadResult(Object result, Metrics metrics) {
        ChartboostMediationError chartboostMediationError;
        metrics.setEnd(Long.valueOf(System.currentTimeMillis()));
        metrics.setSuccess(Result.m14007isSuccessimpl(result));
        if (Result.m14007isSuccessimpl(result)) {
            return;
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(result);
        ChartboostMediationAdException chartboostMediationAdException = thM14003exceptionOrNullimpl instanceof ChartboostMediationAdException ? (ChartboostMediationAdException) thM14003exceptionOrNullimpl : null;
        if (chartboostMediationAdException == null || (chartboostMediationError = chartboostMediationAdException.getChartboostMediationError()) == null) {
            chartboostMediationError = ChartboostMediationError.CM_LOAD_FAILURE_UNKNOWN;
        }
        metrics.setChartboostMediationError(chartboostMediationError);
        metrics.setChartboostMediationErrorMessage(chartboostMediationError.getMessage());
    }

    private final void handleSetupResult(Object result, PartnerAdapter adapter, Metrics metrics) {
        ChartboostMediationError chartboostMediationError;
        PartnerInitializationStatus partnerInitializationStatus;
        String partnerVersion;
        String adapterVersion;
        Map<String, PartnerInitializationStatus> map = this.initStatuses;
        String partnerId = adapter.getPartnerId();
        if (Result.m14007isSuccessimpl(result)) {
            setUpAdapterInfo(adapter);
            metrics.setSuccess(true);
            partnerInitializationStatus = PartnerInitializationStatus.INITIALIZED;
        } else {
            this.adapters.remove(adapter.getPartnerId());
            Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(result);
            ChartboostMediationAdException chartboostMediationAdException = thM14003exceptionOrNullimpl instanceof ChartboostMediationAdException ? (ChartboostMediationAdException) thM14003exceptionOrNullimpl : null;
            if (chartboostMediationAdException == null || (chartboostMediationError = chartboostMediationAdException.getChartboostMediationError()) == null) {
                chartboostMediationError = ChartboostMediationError.CM_INITIALIZATION_FAILURE_UNKNOWN;
            }
            metrics.setSuccess(false);
            metrics.setChartboostMediationError(chartboostMediationError);
            metrics.setChartboostMediationErrorMessage(chartboostMediationError.getMessage());
            partnerInitializationStatus = PartnerInitializationStatus.FAILED;
        }
        map.put(partnerId, partnerInitializationStatus);
        AdapterInfo adapterInfo2 = adapterInfo.get(adapter.getPartnerId());
        String str = "";
        if (adapterInfo2 == null || (partnerVersion = adapterInfo2.getPartnerVersion()) == null) {
            partnerVersion = "";
        }
        metrics.setPartnerSdkVersion(partnerVersion);
        AdapterInfo adapterInfo3 = adapterInfo.get(adapter.getPartnerId());
        if (adapterInfo3 != null && (adapterVersion = adapterInfo3.getAdapterVersion()) != null) {
            str = adapterVersion;
        }
        metrics.setPartnerAdapterVersion(str);
    }

    public final void handleShowResult(Object result, Metrics metrics) {
        metrics.setEnd(Long.valueOf(System.currentTimeMillis()));
        metrics.setSuccess(Result.m14007isSuccessimpl(result));
        if (Result.m14007isSuccessimpl(result)) {
            return;
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(result);
        ChartboostMediationAdException chartboostMediationAdException = thM14003exceptionOrNullimpl instanceof ChartboostMediationAdException ? (ChartboostMediationAdException) thM14003exceptionOrNullimpl : null;
        if (chartboostMediationAdException == null || chartboostMediationAdException.getChartboostMediationError() == null) {
            ChartboostMediationError chartboostMediationError = ChartboostMediationError.CM_SHOW_FAILURE_UNKNOWN;
            metrics.setChartboostMediationError(chartboostMediationError);
            metrics.setChartboostMediationErrorMessage(chartboostMediationError.getMessage());
        }
    }

    private final boolean requiredDataIsValid(Object... data) {
        for (Object obj : data) {
            if (obj instanceof Collection) {
                if (((Collection) obj).isEmpty()) {
                    return false;
                }
            } else if (obj instanceof String) {
                if (StringsKt.trim((CharSequence) obj).toString().length() <= 0) {
                    return false;
                }
            } else {
                if (obj == null) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object setUp(android.content.Context r8, com.chartboost.heliumsdk.domain.PartnerAdapter r9, com.chartboost.heliumsdk.domain.PartnerConfiguration r10, com.chartboost.heliumsdk.domain.Metrics r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.PartnerController.setUp(android.content.Context, com.chartboost.heliumsdk.domain.PartnerAdapter, com.chartboost.heliumsdk.domain.PartnerConfiguration, com.chartboost.heliumsdk.domain.Metrics, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void setUpAdapterInfo(PartnerAdapter adapter) {
        ChartboostMediationError chartboostMediationError;
        try {
            adapterInfo.put(adapter.getPartnerId(), new AdapterInfo(adapter.getPartnerSdkVersion(), adapter.getAdapterVersion(), adapter.getPartnerId(), adapter.getPartnerDisplayName()));
        } catch (Exception e) {
            LogController logController = LogController.INSTANCE;
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to make AdapterInfo for ");
            sb.append(adapter.getPartnerDisplayName());
            sb.append(". Its version data will not be available. Error: ");
            ChartboostMediationAdException chartboostMediationAdException = e instanceof ChartboostMediationAdException ? (ChartboostMediationAdException) e : null;
            if (chartboostMediationAdException == null || (chartboostMediationError = chartboostMediationAdException.getChartboostMediationError()) == null) {
                chartboostMediationError = ChartboostMediationError.CM_INITIALIZATION_FAILURE_EXCEPTION;
            }
            sb.append(chartboostMediationError);
            logController.e(sb.toString());
        }
    }

    @NotNull
    public final Map<String, PartnerAdapter> getAdapters() {
        return this.adapters;
    }

    @NotNull
    public final List<AdapterInfo> getAllAdapterInfo() {
        return CollectionsKt.toList(adapterInfo.values());
    }

    @NotNull
    public final Map<String, PartnerInitializationStatus> getInitStatuses() {
        return this.initStatuses;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0018  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object routeGetBidderInformation(@org.jetbrains.annotations.NotNull android.content.Context r27, @org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.PreBidRequest r28, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, java.lang.String>>> r29) throws java.lang.IllegalArgumentException {
        /*
            r26 = this;
            r2 = r26
            r0 = r29
            boolean r1 = r0 instanceof com.chartboost.heliumsdk.controllers.PartnerController.C27791
            if (r1 == 0) goto L18
            r1 = r0
            com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$1 r1 = (com.chartboost.heliumsdk.controllers.PartnerController.C27791) r1
            int r3 = r1.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r1.label = r3
        L16:
            r6 = r1
            goto L1e
        L18:
            com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$1 r1 = new com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$1
            r1.<init>(r0)
            goto L16
        L1e:
            java.lang.Object r0 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r8 = 1
            if (r1 == 0) goto L3b
            if (r1 != r8) goto L33
            java.lang.Object r1 = r6.L$0
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            kotlin.ResultKt.throwOnFailure(r0)
            return r1
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3b:
            kotlin.ResultKt.throwOnFailure(r0)
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
            java.lang.Object[] r0 = new java.lang.Object[]{r27, r28}
            boolean r0 = r2.requiredDataIsValid(r0)
            if (r0 != 0) goto L74
            com.chartboost.heliumsdk.domain.MetricsManager r9 = com.chartboost.heliumsdk.domain.MetricsManager.INSTANCE
            com.chartboost.heliumsdk.network.Endpoints$Sdk$Event r11 = com.chartboost.heliumsdk.network.Endpoints.Sdk.Event.PREBID
            com.chartboost.heliumsdk.domain.ChartboostMediationError r13 = com.chartboost.heliumsdk.domain.ChartboostMediationError.CM_INVALID_ARGUMENTS
            java.lang.String r14 = r13.getMessage()
            java.lang.String r19 = r28.getLoadId()
            r24 = 15840(0x3de0, float:2.2197E-41)
            r25 = 0
            r10 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            com.chartboost.heliumsdk.domain.MetricsManager.postMetricsDataForFailedEvent$default(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return r3
        L74:
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.CoroutineScope r9 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            kotlinx.coroutines.CoroutineExceptionHandler$Key r0 = kotlinx.coroutines.CoroutineExceptionHandler.INSTANCE
            com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$$inlined$CoroutineExceptionHandler$1 r10 = new com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$$inlined$CoroutineExceptionHandler$1
            r1 = r28
            r10.<init>(r0, r1)
            com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$bidJob$2 r12 = new com.chartboost.heliumsdk.controllers.PartnerController$routeGetBidderInformation$bidJob$2
            r5 = 0
            r4 = r27
            r0 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r13 = 2
            r14 = 0
            r11 = 0
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)
            r6.L$0 = r3
            r6.label = r8
            java.lang.Object r0 = r0.join(r6)
            if (r0 != r7) goto La0
            return r7
        La0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.PartnerController.routeGetBidderInformation(android.content.Context, com.chartboost.heliumsdk.domain.PreBidRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void routeInvalidate(@NotNull PartnerAd partnerAd) {
        Intrinsics.checkNotNullParameter(partnerAd, "partnerAd");
        PartnerAdapter partnerAdapter = this.adapters.get(partnerAd.getRequest().getPartnerId());
        if (partnerAdapter != null) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), new PartnerController$routeInvalidate$lambda$13$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE, partnerAd), null, new PartnerController$routeInvalidate$1$2(partnerAdapter, partnerAd, null), 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0018  */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Object] */
    @org.jetbrains.annotations.Nullable
    /* renamed from: routeLoad-eH_QyT8$Helium_release */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m7135routeLoadeH_QyT8$Helium_release(@org.jetbrains.annotations.NotNull android.content.Context r34, @org.jetbrains.annotations.NotNull java.lang.String r35, @org.jetbrains.annotations.Nullable java.lang.String r36, boolean r37, @org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.PartnerAdLoadRequest r38, @org.jetbrains.annotations.NotNull java.util.Set<com.chartboost.heliumsdk.domain.Metrics> r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<com.chartboost.heliumsdk.domain.PartnerAd>> r41) throws java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.PartnerController.m7135routeLoadeH_QyT8$Helium_release(android.content.Context, java.lang.String, java.lang.String, boolean, com.chartboost.heliumsdk.domain.PartnerAdLoadRequest, java.util.Set, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x001c  */
    /* JADX WARN: Type inference failed for: r6v6, types: [T, com.chartboost.heliumsdk.controllers.PartnerController$PartnerShowResult] */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object routeShow(@org.jetbrains.annotations.NotNull android.content.Context r19, @org.jetbrains.annotations.Nullable com.chartboost.heliumsdk.domain.PartnerAd r20, @org.jetbrains.annotations.NotNull java.lang.String r21, @org.jetbrains.annotations.NotNull java.lang.String r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.chartboost.heliumsdk.controllers.PartnerController.PartnerShowResult> r23) throws java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.controllers.PartnerController.routeShow(android.content.Context, com.chartboost.heliumsdk.domain.PartnerAd, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setAdapters(@NotNull Map<String, PartnerAdapter> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.adapters = map;
    }

    public final void setCcpaConsent(@NotNull Context context, @Nullable Boolean hasGrantedCcpaConsent, @NotNull String privacyString, @NotNull PartnerConsents partnerConsents) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(privacyString, "privacyString");
        Intrinsics.checkNotNullParameter(partnerConsents, "partnerConsents");
        Map<String, Boolean> partnerIdToConsentGivenMapCopy = partnerConsents.getPartnerIdToConsentGivenMapCopy();
        Iterator<Map.Entry<String, PartnerAdapter>> it = this.adapters.entrySet().iterator();
        while (it.hasNext()) {
            PartnerAdapter value = it.next().getValue();
            try {
                if (partnerIdToConsentGivenMapCopy.containsKey(value.getPartnerId())) {
                    if (Intrinsics.areEqual(partnerIdToConsentGivenMapCopy.get(value.getPartnerId()), Boolean.TRUE)) {
                        value.setCcpaConsent(context, true, PrivacyController.PrivacyString.GRANTED.getConsentString());
                    } else {
                        value.setCcpaConsent(context, false, PrivacyController.PrivacyString.DENIED.getConsentString());
                    }
                } else if (hasGrantedCcpaConsent != null) {
                    value.setCcpaConsent(context, hasGrantedCcpaConsent.booleanValue(), privacyString);
                }
            } catch (Exception unused) {
                LogController.INSTANCE.e("Failed to route setCcpaPrivacyString to adapter " + value.getPartnerDisplayName());
            }
        }
    }

    public final void setGdpr(@NotNull Context context, @Nullable Boolean applies, @NotNull GdprConsentStatus status, @NotNull PartnerConsents partnerConsents) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(partnerConsents, "partnerConsents");
        Map<String, Boolean> partnerIdToConsentGivenMapCopy = partnerConsents.getPartnerIdToConsentGivenMapCopy();
        Iterator<Map.Entry<String, PartnerAdapter>> it = this.adapters.entrySet().iterator();
        while (it.hasNext()) {
            PartnerAdapter value = it.next().getValue();
            try {
                Boolean bool = partnerIdToConsentGivenMapCopy.get(value.getPartnerId());
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    value.setGdpr(context, applies, GdprConsentStatus.GDPR_CONSENT_GRANTED);
                } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    value.setGdpr(context, applies, GdprConsentStatus.GDPR_CONSENT_DENIED);
                } else if (bool == null) {
                    value.setGdpr(context, applies, status);
                }
            } catch (Exception unused) {
                LogController.INSTANCE.e("Failed to route setGdpr to adapter " + value.getPartnerDisplayName() + '.');
            }
        }
    }

    public final void setInitStatuses(@NotNull Map<String, PartnerInitializationStatus> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.initStatuses = map;
    }

    public final void setUpAdapters(@NotNull Context context, @NotNull Map<String, PartnerConfiguration> partnerConfigurationMap, @NotNull Set<String> adapterClasses, @NotNull Set<String> skippedPartnerIds, @NotNull Function1<? super ChartboostMediationError, Unit> onPartnerInitializationComplete) throws IllegalAccessException, InstantiationException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(partnerConfigurationMap, "partnerConfigurationMap");
        Intrinsics.checkNotNullParameter(adapterClasses, "adapterClasses");
        Intrinsics.checkNotNullParameter(skippedPartnerIds, "skippedPartnerIds");
        Intrinsics.checkNotNullParameter(onPartnerInitializationComplete, "onPartnerInitializationComplete");
        if (requiredDataIsValid(context, adapterClasses)) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            createAdapters(adapterClasses);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), new PartnerController$setUpAdapters$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE, objectRef), null, new AnonymousClass3(skippedPartnerIds, this, booleanRef, onPartnerInitializationComplete, objectRef, partnerConfigurationMap, context, null), 2, null);
            return;
        }
        MetricsManager metricsManager = MetricsManager.INSTANCE;
        Endpoints.Sdk.Event event = Endpoints.Sdk.Event.INITIALIZATION;
        ChartboostMediationError chartboostMediationError = ChartboostMediationError.CM_INVALID_ARGUMENTS;
        String message = chartboostMediationError.getMessage();
        AppConfigStorage appConfigStorage = AppConfigStorage.INSTANCE;
        MetricsError.JsonParseError parsingError = appConfigStorage.getParsingError();
        metricsManager.postMetricsDataForFailedEvent(null, event, null, chartboostMediationError, message, (14336 & 32) != 0 ? null : null, (14336 & 64) != 0 ? null : null, (14336 & 128) != 0 ? null : null, (14336 & 256) != 0 ? null : null, (14336 & 512) != 0 ? null : null, (14336 & 1024) != 0 ? null : parsingError != null ? appConfigStorage.getValidCachedConfigExists() ? new EventResult.SdkInitializationResult.InitResult2B(parsingError) : new EventResult.SdkInitializationResult.InitResult1B(parsingError) : null, (14336 & 2048) != 0 ? null : null, (14336 & 4096) != 0 ? null : null, (14336 & 8192) != 0 ? null : null);
        onPartnerInitializationComplete.invoke(chartboostMediationError);
    }

    public final void setUserSubjectToCoppa(@NotNull Context context, boolean isSubjectToCoppa) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<Map.Entry<String, PartnerAdapter>> it = this.adapters.entrySet().iterator();
        while (it.hasNext()) {
            PartnerAdapter value = it.next().getValue();
            try {
                value.setUserSubjectToCoppa(context, isSubjectToCoppa);
            } catch (Exception unused) {
                LogController.INSTANCE.e("Failed to route setUserSubjectToCoppa to adapter " + value.getPartnerDisplayName());
            }
        }
    }
}
