package com.chartboost.heliumsdk.domain;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.chartboost.heliumsdk.ChartboostMediationInternal;
import com.chartboost.heliumsdk.HeliumInitializationOptions;
import com.chartboost.heliumsdk.controllers.PartnerController;
import com.chartboost.heliumsdk.domain.EventResult;
import com.chartboost.heliumsdk.domain.MetricsError;
import com.chartboost.heliumsdk.network.Endpoints;
import com.chartboost.heliumsdk.utils.LogController;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002J\u0014\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002J\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0012JE\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/chartboost/heliumsdk/domain/ChartboostMediationAppConfigurationHandler;", "", "context", "Landroid/content/Context;", "chartboostMediationInitializationOptions", "Lcom/chartboost/heliumsdk/HeliumInitializationOptions;", "(Landroid/content/Context;Lcom/chartboost/heliumsdk/HeliumInitializationOptions;)V", "addReferenceAdapterIfNeeded", "", "partnerConfigMap", "", "", "Lcom/chartboost/heliumsdk/domain/PartnerConfiguration;", "buildPartnerConfigMap", "handleConfigurationChange", "Lcom/chartboost/heliumsdk/domain/ChartboostMediationError;", "partnerController", "Lcom/chartboost/heliumsdk/controllers/PartnerController;", "(Lcom/chartboost/heliumsdk/controllers/PartnerController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setUpPartnerAdapters", "skippedPartnerIds", "", "(Lcom/chartboost/heliumsdk/controllers/PartnerController;Landroid/content/Context;Ljava/util/Map;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateServerLogLevelOverride", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChartboostMediationAppConfigurationHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartboostMediationAppConfigurationHandler.kt\ncom/chartboost/heliumsdk/domain/ChartboostMediationAppConfigurationHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,143:1\n1179#2,2:144\n1253#2,4:146\n361#3,7:150\n314#4,11:157\n*S KotlinDebug\n*F\n+ 1 ChartboostMediationAppConfigurationHandler.kt\ncom/chartboost/heliumsdk/domain/ChartboostMediationAppConfigurationHandler\n*L\n77#1:144,2\n77#1:146,4\n88#1:150,7\n105#1:157,11\n*E\n"})
/* loaded from: classes4.dex */
public final class ChartboostMediationAppConfigurationHandler {

    @Nullable
    private final HeliumInitializationOptions chartboostMediationInitializationOptions;

    @Nullable
    private final Context context;

    public ChartboostMediationAppConfigurationHandler(@Nullable Context context, @Nullable HeliumInitializationOptions heliumInitializationOptions) {
        this.context = context;
        this.chartboostMediationInitializationOptions = heliumInitializationOptions;
    }

    private final void addReferenceAdapterIfNeeded(Map<String, PartnerConfiguration> partnerConfigMap) {
        if (partnerConfigMap.get(TypedValues.Custom.S_REFERENCE) == null) {
            partnerConfigMap.put(TypedValues.Custom.S_REFERENCE, new PartnerConfiguration(null, 1, null));
        }
    }

    private final Map<String, PartnerConfiguration> buildPartnerConfigMap() {
        Set<Partner> partners = AppConfigStorage.INSTANCE.getPartners();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(partners, 10)), 16));
        for (Partner partner : partners) {
            Pair pair = TuplesKt.to(partner.getPartnerId(), new PartnerConfiguration(partner.getCredentials()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return MapsKt.toMutableMap(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setUpPartnerAdapters(PartnerController partnerController, Context context, Map<String, PartnerConfiguration> map, Set<String> set, Continuation<? super ChartboostMediationError> continuation) throws IllegalAccessException, InstantiationException, IllegalArgumentException {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        partnerController.setUpAdapters(context, map, AppConfigStorage.INSTANCE.getAdapterClassPaths(), set, new Function1<ChartboostMediationError, Unit>() { // from class: com.chartboost.heliumsdk.domain.ChartboostMediationAppConfigurationHandler$setUpPartnerAdapters$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ChartboostMediationError chartboostMediationError) {
                invoke2(chartboostMediationError);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable ChartboostMediationError chartboostMediationError) {
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (booleanRef2.element) {
                    return;
                }
                booleanRef2.element = true;
                cancellableContinuationImpl.resumeWith(Result.m14000constructorimpl(chartboostMediationError));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    private final void updateServerLogLevelOverride(Context context) {
        Unit unit;
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(ChartboostMediationInternal.CHARTBOOST_MEDIATION_INTERNAL_SHARED_PREFS, 0).edit();
        LogController.LogLevel serverLogLevelOverride = AppConfigStorage.INSTANCE.getServerLogLevelOverride();
        if (serverLogLevelOverride != null) {
            LogController.INSTANCE.setServerLogLevelOverride$Helium_release(serverLogLevelOverride);
            editorEdit.putString(ChartboostMediationInternal.SERVER_LOG_LEVEL_OVERRIDE, serverLogLevelOverride.name()).apply();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            LogController.INSTANCE.setServerLogLevelOverride$Helium_release(null);
            editorEdit.remove(ChartboostMediationInternal.SERVER_LOG_LEVEL_OVERRIDE).apply();
        }
    }

    @Nullable
    public final Object handleConfigurationChange(@NotNull PartnerController partnerController, @NotNull Continuation<? super ChartboostMediationError> continuation) throws IllegalArgumentException {
        AppConfigStorage appConfigStorage = AppConfigStorage.INSTANCE;
        MetricsError.JsonParseError parsingError = appConfigStorage.getParsingError();
        boolean validCachedConfigExists = appConfigStorage.getValidCachedConfigExists();
        if (parsingError != null && !validCachedConfigExists) {
            EventResult.SdkInitializationResult.InitResult1B initResult1B = new EventResult.SdkInitializationResult.InitResult1B(parsingError);
            ChartboostMediationError chartboostMediationError = ChartboostMediationError.CM_INITIALIZATION_FAILURE_INVALID_APP_CONFIG;
            MetricsManager.INSTANCE.postMetricsDataForFailedEvent(null, Endpoints.Sdk.Event.INITIALIZATION, null, chartboostMediationError, chartboostMediationError.getMessage(), (14336 & 32) != 0 ? null : null, (14336 & 64) != 0 ? null : null, (14336 & 128) != 0 ? null : null, (14336 & 256) != 0 ? null : null, (14336 & 512) != 0 ? null : null, (14336 & 1024) != 0 ? null : initResult1B, (14336 & 2048) != 0 ? null : null, (14336 & 4096) != 0 ? null : null, (14336 & 8192) != 0 ? null : null);
            return chartboostMediationError;
        }
        Context context = this.context;
        if (context == null) {
            LogController.INSTANCE.e("Failed to initialize mediation partners. Context is null.");
            return ChartboostMediationError.CM_INITIALIZATION_FAILURE_ABORTED;
        }
        updateServerLogLevelOverride(context);
        HeliumInitializationOptions heliumInitializationOptions = this.chartboostMediationInitializationOptions;
        Set<String> skippedPartnerIds = heliumInitializationOptions != null ? heliumInitializationOptions.getSkippedPartnerIds() : null;
        if (skippedPartnerIds == null) {
            skippedPartnerIds = SetsKt.emptySet();
        }
        Map<String, PartnerConfiguration> mapBuildPartnerConfigMap = buildPartnerConfigMap();
        addReferenceAdapterIfNeeded(mapBuildPartnerConfigMap);
        return setUpPartnerAdapters(partnerController, context, mapBuildPartnerConfigMap, skippedPartnerIds, continuation);
    }
}
