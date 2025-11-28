package com.chartboost.mediation.chartboostadapter;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Size;
import com.chartboost.heliumsdk.HeliumSdk;
import com.chartboost.heliumsdk.domain.AdFormat;
import com.chartboost.heliumsdk.domain.ChartboostMediationAdException;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.domain.GdprConsentStatus;
import com.chartboost.heliumsdk.domain.PartnerAd;
import com.chartboost.heliumsdk.domain.PartnerAdapter;
import com.chartboost.heliumsdk.domain.PreBidRequest;
import com.chartboost.heliumsdk.utils.PartnerLogController;
import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.Mediation;
import com.chartboost.sdk.ads.Banner;
import com.chartboost.sdk.events.CBError;
import com.chartboost.sdk.events.CacheError;
import com.chartboost.sdk.events.ShowError;
import com.chartboost.sdk.events.ShowEvent;
import com.chartboost.sdk.events.StartError;
import com.chartboost.sdk.privacy.model.CCPA;
import com.chartboost.sdk.privacy.model.COPPA;
import com.chartboost.sdk.privacy.model.GDPR;
import com.thinkup.core.api.TUAdConst;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 H2\u00020\u0001:\u0001HB\u0005¢\u0006\u0002\u0010\u0002J#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J$\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 J4\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0096@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b%\u0010&J4\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0082@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b(\u0010&J,\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0017\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0082@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b*\u0010+J,\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0017\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0082@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b-\u0010+J \u0010.\u001a\u00020/2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0004H\u0016J'\u00103\u001a\u00020/2\u0006\u0010\u0015\u001a\u00020\u00162\b\u00104\u001a\u0004\u0018\u0001012\u0006\u00105\u001a\u000206H\u0016¢\u0006\u0002\u00107J\b\u00108\u001a\u000209H\u0002J,\u0010:\u001a\b\u0012\u0004\u0012\u00020/0\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010;\u001a\u00020<H\u0096@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b=\u0010>J\u0018\u0010?\u001a\u00020/2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010@\u001a\u000201H\u0016J,\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bB\u0010CJ$\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bE\u0010 J$\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bG\u0010 R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006I"}, d2 = {"Lcom/chartboost/mediation/chartboostadapter/ChartboostAdapter;", "Lcom/chartboost/heliumsdk/domain/PartnerAdapter;", "()V", "adapterVersion", "", "getAdapterVersion", "()Ljava/lang/String;", "partnerDisplayName", "getPartnerDisplayName", "partnerId", "getPartnerId", "partnerSdkVersion", "getPartnerSdkVersion", "destroyBannerAd", "Lkotlin/Result;", "Lcom/chartboost/heliumsdk/domain/PartnerAd;", "partnerAd", "destroyBannerAd-IoAF18A", "(Lcom/chartboost/heliumsdk/domain/PartnerAd;)Ljava/lang/Object;", "fetchBidderInformation", "", "context", "Landroid/content/Context;", "request", "Lcom/chartboost/heliumsdk/domain/PreBidRequest;", "(Landroid/content/Context;Lcom/chartboost/heliumsdk/domain/PreBidRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChartboostAdSize", "Lcom/chartboost/sdk/ads/Banner$BannerSize;", "size", "Landroid/util/Size;", "invalidate", "invalidate-gIAlu-s", "(Lcom/chartboost/heliumsdk/domain/PartnerAd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "load", "Lcom/chartboost/heliumsdk/domain/PartnerAdLoadRequest;", "partnerAdListener", "Lcom/chartboost/heliumsdk/domain/PartnerAdListener;", "load-BWLJW6A", "(Landroid/content/Context;Lcom/chartboost/heliumsdk/domain/PartnerAdLoadRequest;Lcom/chartboost/heliumsdk/domain/PartnerAdListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadBannerAd", "loadBannerAd-BWLJW6A", "loadInterstitialAd", "loadInterstitialAd-0E7RQCE", "(Lcom/chartboost/heliumsdk/domain/PartnerAdLoadRequest;Lcom/chartboost/heliumsdk/domain/PartnerAdListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadRewardedAd", "loadRewardedAd-0E7RQCE", "setCcpaConsent", "", "hasGrantedCcpaConsent", "", "privacyString", "setGdpr", "applies", "gdprConsentStatus", "Lcom/chartboost/heliumsdk/domain/GdprConsentStatus;", "(Landroid/content/Context;Ljava/lang/Boolean;Lcom/chartboost/heliumsdk/domain/GdprConsentStatus;)V", "setMediation", "Lcom/chartboost/sdk/Mediation;", "setUp", "partnerConfiguration", "Lcom/chartboost/heliumsdk/domain/PartnerConfiguration;", "setUp-0E7RQCE", "(Landroid/content/Context;Lcom/chartboost/heliumsdk/domain/PartnerConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setUserSubjectToCoppa", "isSubjectToCoppa", "show", "show-0E7RQCE", "(Landroid/content/Context;Lcom/chartboost/heliumsdk/domain/PartnerAd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showInterstitialAd", "showInterstitialAd-gIAlu-s", "showRewardedAd", "showRewardedAd-gIAlu-s", "Companion", "ChartboostAdapter_remoteRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChartboostAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartboostAdapter.kt\ncom/chartboost/mediation/chartboostadapter/ChartboostAdapter\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,958:1\n310#2,11:959\n310#2,11:970\n310#2,11:981\n310#2,11:992\n310#2,11:1003\n*S KotlinDebug\n*F\n+ 1 ChartboostAdapter.kt\ncom/chartboost/mediation/chartboostadapter/ChartboostAdapter\n*L\n421#1:959,11\n538#1:970,11\n570#1:981,11\n600#1:992,11\n651#1:1003,11\n*E\n"})
/* loaded from: classes4.dex */
public final class ChartboostAdapter implements PartnerAdapter {

    @NotNull
    private static final String APPLICATION_ID_KEY = "app_id";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static Function0<Unit> onShowSuccess = new Function0<Unit>() { // from class: com.chartboost.mediation.chartboostadapter.ChartboostAdapter$Companion$onShowSuccess$1
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }
    };

    @NotNull
    private static Function2<? super ShowEvent, ? super ShowError, Unit> onShowError = new Function2<ShowEvent, ShowError, Unit>() { // from class: com.chartboost.mediation.chartboostadapter.ChartboostAdapter$Companion$onShowError$1
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull ShowEvent showEvent, @NotNull ShowError showError) {
            Intrinsics.checkNotNullParameter(showEvent, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(showError, "<anonymous parameter 1>");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(ShowEvent showEvent, ShowError showError) {
            invoke2(showEvent, showError);
            return Unit.INSTANCE;
        }
    };

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000RJ\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/chartboost/mediation/chartboostadapter/ChartboostAdapter$Companion;", "", "()V", "APPLICATION_ID_KEY", "", "onShowError", "Lkotlin/Function2;", "Lcom/chartboost/sdk/events/ShowEvent;", "Lkotlin/ParameterName;", "name", "event", "Lcom/chartboost/sdk/events/ShowError;", "error", "", "getOnShowError$ChartboostAdapter_remoteRelease", "()Lkotlin/jvm/functions/Function2;", "setOnShowError$ChartboostAdapter_remoteRelease", "(Lkotlin/jvm/functions/Function2;)V", "onShowSuccess", "Lkotlin/Function0;", "getOnShowSuccess$ChartboostAdapter_remoteRelease", "()Lkotlin/jvm/functions/Function0;", "setOnShowSuccess$ChartboostAdapter_remoteRelease", "(Lkotlin/jvm/functions/Function0;)V", "getChartboostMediationError", "Lcom/chartboost/heliumsdk/domain/ChartboostMediationError;", "Lcom/chartboost/sdk/events/CBError;", "getChartboostMediationError$ChartboostAdapter_remoteRelease", "ChartboostAdapter_remoteRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;
            public static final /* synthetic */ int[] $EnumSwitchMapping$2;

            static {
                int[] iArr = new int[StartError.Code.values().length];
                try {
                    iArr[StartError.Code.INVALID_CREDENTIALS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StartError.Code.NETWORK_FAILURE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[CacheError.Code.values().length];
                try {
                    iArr2[CacheError.Code.INTERNET_UNAVAILABLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[CacheError.Code.NO_AD_FOUND.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[CacheError.Code.SESSION_NOT_STARTED.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[CacheError.Code.NETWORK_FAILURE.ordinal()] = 4;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[CacheError.Code.SERVER_ERROR.ordinal()] = 5;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$1 = iArr2;
                int[] iArr3 = new int[ShowError.Code.values().length];
                try {
                    iArr3[ShowError.Code.INTERNET_UNAVAILABLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr3[ShowError.Code.NO_CACHED_AD.ordinal()] = 2;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr3[ShowError.Code.SESSION_NOT_STARTED.ordinal()] = 3;
                } catch (NoSuchFieldError unused10) {
                }
                $EnumSwitchMapping$2 = iArr3;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ChartboostMediationError getChartboostMediationError$ChartboostAdapter_remoteRelease(@NotNull CBError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            if (error instanceof StartError) {
                int i = WhenMappings.$EnumSwitchMapping$0[((StartError) error).getCode().ordinal()];
                return i != 1 ? i != 2 ? ChartboostMediationError.CM_INITIALIZATION_FAILURE_UNKNOWN : ChartboostMediationError.CM_AD_SERVER_ERROR : ChartboostMediationError.CM_INITIALIZATION_FAILURE_INVALID_CREDENTIALS;
            }
            if (error instanceof CacheError) {
                int i2 = WhenMappings.$EnumSwitchMapping$1[((CacheError) error).getCode().ordinal()];
                return i2 != 1 ? i2 != 2 ? i2 != 3 ? (i2 == 4 || i2 == 5) ? ChartboostMediationError.CM_AD_SERVER_ERROR : ChartboostMediationError.CM_PARTNER_ERROR : ChartboostMediationError.CM_INITIALIZATION_FAILURE_UNKNOWN : ChartboostMediationError.CM_LOAD_FAILURE_NO_FILL : ChartboostMediationError.CM_NO_CONNECTIVITY;
            }
            if (!(error instanceof ShowError)) {
                return ChartboostMediationError.CM_UNKNOWN_ERROR;
            }
            int i3 = WhenMappings.$EnumSwitchMapping$2[((ShowError) error).getCode().ordinal()];
            return i3 != 1 ? i3 != 2 ? i3 != 3 ? ChartboostMediationError.CM_PARTNER_ERROR : ChartboostMediationError.CM_SHOW_FAILURE_NOT_INITIALIZED : ChartboostMediationError.CM_SHOW_FAILURE_AD_NOT_READY : ChartboostMediationError.CM_NO_CONNECTIVITY;
        }

        @NotNull
        public final Function2<ShowEvent, ShowError, Unit> getOnShowError$ChartboostAdapter_remoteRelease() {
            return ChartboostAdapter.onShowError;
        }

        @NotNull
        public final Function0<Unit> getOnShowSuccess$ChartboostAdapter_remoteRelease() {
            return ChartboostAdapter.onShowSuccess;
        }

        public final void setOnShowError$ChartboostAdapter_remoteRelease(@NotNull Function2<? super ShowEvent, ? super ShowError, Unit> function2) {
            Intrinsics.checkNotNullParameter(function2, "<set-?>");
            ChartboostAdapter.onShowError = function2;
        }

        public final void setOnShowSuccess$ChartboostAdapter_remoteRelease(@NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(function0, "<set-?>");
            ChartboostAdapter.onShowSuccess = function0;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GdprConsentStatus.values().length];
            try {
                iArr[GdprConsentStatus.GDPR_CONSENT_UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GdprConsentStatus.GDPR_CONSENT_GRANTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GdprConsentStatus.GDPR_CONSENT_DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.mediation.chartboostadapter.ChartboostAdapter$fetchBidderInformation$2", f = "ChartboostAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.mediation.chartboostadapter.ChartboostAdapter$fetchBidderInformation$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends String>>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Map<String, String>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String bidderToken = Chartboost.getBidderToken();
            if (bidderToken == null) {
                bidderToken = "";
            }
            PartnerLogController.Companion.log$default(PartnerLogController.INSTANCE, bidderToken.length() == 0 ? PartnerLogController.PartnerAdapterEvents.BIDDER_INFO_FETCH_FAILED : PartnerLogController.PartnerAdapterEvents.BIDDER_INFO_FETCH_SUCCEEDED, null, 2, null);
            return MapsKt.mapOf(TuplesKt.to(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.BUYERUID, bidderToken));
        }

        @Nullable
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Map<String, String>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* renamed from: destroyBannerAd-IoAF18A, reason: not valid java name */
    private final Object m7150destroyBannerAdIoAF18A(PartnerAd partnerAd) {
        Object ad = partnerAd.getAd();
        if (ad == null) {
            PartnerLogController.INSTANCE.log(PartnerLogController.PartnerAdapterEvents.INVALIDATE_FAILED, "Ad is null.");
            Result.Companion companion = Result.INSTANCE;
            return Result.m14000constructorimpl(ResultKt.createFailure(new ChartboostMediationAdException(ChartboostMediationError.CM_INVALIDATE_FAILURE_AD_NOT_FOUND)));
        }
        if (ad instanceof Banner) {
            ((Banner) ad).detach();
            PartnerLogController.Companion.log$default(PartnerLogController.INSTANCE, PartnerLogController.PartnerAdapterEvents.INVALIDATE_SUCCEEDED, null, 2, null);
            return Result.m14000constructorimpl(partnerAd);
        }
        PartnerLogController.INSTANCE.log(PartnerLogController.PartnerAdapterEvents.INVALIDATE_FAILED, "Ad is not a Chartboost Banner.");
        Result.Companion companion2 = Result.INSTANCE;
        return Result.m14000constructorimpl(ResultKt.createFailure(new ChartboostMediationAdException(ChartboostMediationError.CM_INVALIDATE_FAILURE_WRONG_RESOURCE_TYPE)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Banner.BannerSize getChartboostAdSize(Size size) {
        Integer numValueOf = size != null ? Integer.valueOf(size.getHeight()) : null;
        IntRange intRangeUntil = RangesKt.until(50, 90);
        if (numValueOf != null && intRangeUntil.contains(numValueOf.intValue())) {
            return Banner.BannerSize.STANDARD;
        }
        IntRange intRangeUntil2 = RangesKt.until(90, 250);
        if (numValueOf == null || !intRangeUntil2.contains(numValueOf.intValue())) {
            return (numValueOf == null || !RangesKt.until(250, new DisplayMetrics().heightPixels).contains(numValueOf.intValue())) ? Banner.BannerSize.STANDARD : Banner.BannerSize.MEDIUM;
        }
        return Banner.BannerSize.LEADERBOARD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: loadBannerAd-BWLJW6A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m7151loadBannerAdBWLJW6A(android.content.Context r11, final com.chartboost.heliumsdk.domain.PartnerAdLoadRequest r12, final com.chartboost.heliumsdk.domain.PartnerAdListener r13, kotlin.coroutines.Continuation<? super kotlin.Result<com.chartboost.heliumsdk.domain.PartnerAd>> r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadBannerAd$1
            if (r0 == 0) goto L13
            r0 = r14
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadBannerAd$1 r0 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadBannerAd$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadBannerAd$1 r0 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadBannerAd$1
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r11 = r0.L$3
            com.chartboost.heliumsdk.domain.PartnerAdListener r11 = (com.chartboost.heliumsdk.domain.PartnerAdListener) r11
            java.lang.Object r11 = r0.L$2
            com.chartboost.heliumsdk.domain.PartnerAdLoadRequest r11 = (com.chartboost.heliumsdk.domain.PartnerAdLoadRequest) r11
            java.lang.Object r11 = r0.L$1
            android.content.Context r11 = (android.content.Context) r11
            java.lang.Object r11 = r0.L$0
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter r11 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter) r11
            kotlin.ResultKt.throwOnFailure(r14)
            goto L9d
        L39:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L41:
            kotlin.ResultKt.throwOnFailure(r14)
            r0.L$0 = r10
            r0.L$1 = r11
            r0.L$2 = r12
            r0.L$3 = r13
            r0.label = r3
            kotlinx.coroutines.CancellableContinuationImpl r14 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r14.<init>(r2, r3)
            r14.initCancellability()
            com.chartboost.sdk.ads.Banner r4 = new com.chartboost.sdk.ads.Banner
            java.lang.String r6 = r12.getPartnerPlacement()
            android.util.Size r2 = r12.getSize()
            com.chartboost.sdk.ads.Banner$BannerSize r7 = access$getChartboostAdSize(r10, r2)
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadBannerAd$2$chartboostBanner$1 r8 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadBannerAd$2$chartboostBanner$1
            r8.<init>()
            com.chartboost.sdk.Mediation r9 = access$setMediation(r10)
            r5 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.String r11 = r12.getAdm()
            if (r11 == 0) goto L8a
            int r11 = r11.length()
            if (r11 != 0) goto L82
            goto L8a
        L82:
            java.lang.String r11 = r12.getAdm()
            r4.cache(r11)
            goto L8d
        L8a:
            r4.cache()
        L8d:
            java.lang.Object r14 = r14.getResult()
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r14 != r11) goto L9a
            kotlin.coroutines.jvm.internal.DebugProbes.probeCoroutineSuspended(r0)
        L9a:
            if (r14 != r1) goto L9d
            return r1
        L9d:
            kotlin.Result r14 = (kotlin.Result) r14
            java.lang.Object r11 = r14.getValue()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.mediation.chartboostadapter.ChartboostAdapter.m7151loadBannerAdBWLJW6A(android.content.Context, com.chartboost.heliumsdk.domain.PartnerAdLoadRequest, com.chartboost.heliumsdk.domain.PartnerAdListener, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadBannerAd_BWLJW6A$lambda$0$resumeOnce(CancellableContinuation<? super Result<PartnerAd>> cancellableContinuation, Object obj) {
        if (cancellableContinuation.isActive()) {
            cancellableContinuation.resumeWith(Result.m14000constructorimpl(Result.m13999boximpl(obj)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: loadInterstitialAd-0E7RQCE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m7152loadInterstitialAd0E7RQCE(com.chartboost.heliumsdk.domain.PartnerAdLoadRequest r7, com.chartboost.heliumsdk.domain.PartnerAdListener r8, kotlin.coroutines.Continuation<? super kotlin.Result<com.chartboost.heliumsdk.domain.PartnerAd>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadInterstitialAd$1
            if (r0 == 0) goto L13
            r0 = r9
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadInterstitialAd$1 r0 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadInterstitialAd$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadInterstitialAd$1 r0 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadInterstitialAd$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r7 = r0.L$2
            com.chartboost.heliumsdk.domain.PartnerAdListener r7 = (com.chartboost.heliumsdk.domain.PartnerAdListener) r7
            java.lang.Object r7 = r0.L$1
            com.chartboost.heliumsdk.domain.PartnerAdLoadRequest r7 = (com.chartboost.heliumsdk.domain.PartnerAdLoadRequest) r7
            java.lang.Object r7 = r0.L$0
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter r7 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L93
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r3
            kotlinx.coroutines.CancellableContinuationImpl r9 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r9.<init>(r2, r3)
            r9.initCancellability()
            com.chartboost.sdk.ads.Interstitial r2 = new com.chartboost.sdk.ads.Interstitial
            java.lang.String r3 = r7.getPartnerPlacement()
            com.chartboost.mediation.chartboostadapter.InterstitialAdCallback r4 = new com.chartboost.mediation.chartboostadapter.InterstitialAdCallback
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
            r5.<init>(r9)
            r4.<init>(r7, r8, r5)
            com.chartboost.sdk.Mediation r8 = access$setMediation(r6)
            r2.<init>(r3, r4, r8)
            java.lang.String r8 = r7.getAdm()
            if (r8 == 0) goto L80
            int r8 = r8.length()
            if (r8 != 0) goto L78
            goto L80
        L78:
            java.lang.String r7 = r7.getAdm()
            r2.cache(r7)
            goto L83
        L80:
            r2.cache()
        L83:
            java.lang.Object r9 = r9.getResult()
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r7) goto L90
            kotlin.coroutines.jvm.internal.DebugProbes.probeCoroutineSuspended(r0)
        L90:
            if (r9 != r1) goto L93
            return r1
        L93:
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r7 = r9.getValue()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.mediation.chartboostadapter.ChartboostAdapter.m7152loadInterstitialAd0E7RQCE(com.chartboost.heliumsdk.domain.PartnerAdLoadRequest, com.chartboost.heliumsdk.domain.PartnerAdListener, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: loadRewardedAd-0E7RQCE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m7153loadRewardedAd0E7RQCE(com.chartboost.heliumsdk.domain.PartnerAdLoadRequest r7, com.chartboost.heliumsdk.domain.PartnerAdListener r8, kotlin.coroutines.Continuation<? super kotlin.Result<com.chartboost.heliumsdk.domain.PartnerAd>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadRewardedAd$1
            if (r0 == 0) goto L13
            r0 = r9
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadRewardedAd$1 r0 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadRewardedAd$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadRewardedAd$1 r0 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$loadRewardedAd$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r7 = r0.L$2
            com.chartboost.heliumsdk.domain.PartnerAdListener r7 = (com.chartboost.heliumsdk.domain.PartnerAdListener) r7
            java.lang.Object r7 = r0.L$1
            com.chartboost.heliumsdk.domain.PartnerAdLoadRequest r7 = (com.chartboost.heliumsdk.domain.PartnerAdLoadRequest) r7
            java.lang.Object r7 = r0.L$0
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter r7 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L93
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r3
            kotlinx.coroutines.CancellableContinuationImpl r9 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r9.<init>(r2, r3)
            r9.initCancellability()
            com.chartboost.sdk.ads.Rewarded r2 = new com.chartboost.sdk.ads.Rewarded
            java.lang.String r3 = r7.getPartnerPlacement()
            com.chartboost.mediation.chartboostadapter.RewardedAdCallback r4 = new com.chartboost.mediation.chartboostadapter.RewardedAdCallback
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
            r5.<init>(r9)
            r4.<init>(r7, r8, r5)
            com.chartboost.sdk.Mediation r8 = access$setMediation(r6)
            r2.<init>(r3, r4, r8)
            java.lang.String r8 = r7.getAdm()
            if (r8 == 0) goto L80
            int r8 = r8.length()
            if (r8 != 0) goto L78
            goto L80
        L78:
            java.lang.String r7 = r7.getAdm()
            r2.cache(r7)
            goto L83
        L80:
            r2.cache()
        L83:
            java.lang.Object r9 = r9.getResult()
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r7) goto L90
            kotlin.coroutines.jvm.internal.DebugProbes.probeCoroutineSuspended(r0)
        L90:
            if (r9 != r1) goto L93
            return r1
        L93:
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r7 = r9.getValue()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.mediation.chartboostadapter.ChartboostAdapter.m7153loadRewardedAd0E7RQCE(com.chartboost.heliumsdk.domain.PartnerAdLoadRequest, com.chartboost.heliumsdk.domain.PartnerAdListener, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Mediation setMediation() {
        return new Mediation("Chartboost", HeliumSdk.getVersion(), getAdapterVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: showInterstitialAd-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m7154showInterstitialAdgIAlus(final com.chartboost.heliumsdk.domain.PartnerAd r6, kotlin.coroutines.Continuation<? super kotlin.Result<com.chartboost.heliumsdk.domain.PartnerAd>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showInterstitialAd$1
            if (r0 == 0) goto L13
            r0 = r7
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showInterstitialAd$1 r0 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showInterstitialAd$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showInterstitialAd$1 r0 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showInterstitialAd$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r6 = r0.L$3
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showInterstitialAd$1 r6 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showInterstitialAd$1) r6
            java.lang.Object r6 = r0.L$2
            com.chartboost.sdk.ads.Interstitial r6 = (com.chartboost.sdk.ads.Interstitial) r6
            java.lang.Object r6 = r0.L$1
            com.chartboost.heliumsdk.domain.PartnerAd r6 = (com.chartboost.heliumsdk.domain.PartnerAd) r6
            java.lang.Object r6 = r0.L$0
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter r6 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L92
        L39:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.getAd()
            if (r7 == 0) goto Lb6
            boolean r2 = r7 instanceof com.chartboost.sdk.ads.Interstitial
            if (r2 == 0) goto L51
            com.chartboost.sdk.ads.Interstitial r7 = (com.chartboost.sdk.ads.Interstitial) r7
            goto L52
        L51:
            r7 = 0
        L52:
            if (r7 == 0) goto L9b
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.L$3 = r0
            r0.label = r3
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r2.<init>(r4, r3)
            r2.initCancellability()
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r2)
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showInterstitialAd$2$1$1$1 r4 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showInterstitialAd$2$1$1$1
            r4.<init>()
            access$setOnShowSuccess$cp(r4)
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showInterstitialAd$2$1$1$2 r6 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showInterstitialAd$2$1$1$2
            r6.<init>()
            access$setOnShowError$cp(r6)
            r7.show()
            java.lang.Object r7 = r2.getResult()
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r6) goto L8f
            kotlin.coroutines.jvm.internal.DebugProbes.probeCoroutineSuspended(r0)
        L8f:
            if (r7 != r1) goto L92
            return r1
        L92:
            kotlin.Result r7 = (kotlin.Result) r7
            if (r7 == 0) goto L9b
            java.lang.Object r6 = r7.getValue()
            return r6
        L9b:
            com.chartboost.heliumsdk.utils.PartnerLogController$Companion r6 = com.chartboost.heliumsdk.utils.PartnerLogController.INSTANCE
            com.chartboost.heliumsdk.utils.PartnerLogController$PartnerAdapterEvents r7 = com.chartboost.heliumsdk.utils.PartnerLogController.PartnerAdapterEvents.SHOW_FAILED
            java.lang.String r0 = "Ad is not Interstitial."
            r6.log(r7, r0)
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE
            com.chartboost.heliumsdk.domain.ChartboostMediationAdException r6 = new com.chartboost.heliumsdk.domain.ChartboostMediationAdException
            com.chartboost.heliumsdk.domain.ChartboostMediationError r7 = com.chartboost.heliumsdk.domain.ChartboostMediationError.CM_SHOW_FAILURE_WRONG_RESOURCE_TYPE
            r6.<init>(r7)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m14000constructorimpl(r6)
            return r6
        Lb6:
            com.chartboost.heliumsdk.utils.PartnerLogController$Companion r6 = com.chartboost.heliumsdk.utils.PartnerLogController.INSTANCE
            com.chartboost.heliumsdk.utils.PartnerLogController$PartnerAdapterEvents r7 = com.chartboost.heliumsdk.utils.PartnerLogController.PartnerAdapterEvents.SHOW_FAILED
            java.lang.String r0 = "Ad is null."
            r6.log(r7, r0)
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE
            com.chartboost.heliumsdk.domain.ChartboostMediationAdException r6 = new com.chartboost.heliumsdk.domain.ChartboostMediationAdException
            com.chartboost.heliumsdk.domain.ChartboostMediationError r7 = com.chartboost.heliumsdk.domain.ChartboostMediationError.CM_SHOW_FAILURE_AD_NOT_FOUND
            r6.<init>(r7)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m14000constructorimpl(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.mediation.chartboostadapter.ChartboostAdapter.m7154showInterstitialAdgIAlus(com.chartboost.heliumsdk.domain.PartnerAd, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showInterstitialAd_gIAlu_s$lambda$9$lambda$7$lambda$6$resumeOnce$5(WeakReference<CancellableContinuation<Result<PartnerAd>>> weakReference, ChartboostAdapter chartboostAdapter, Object obj) {
        Unit unit;
        CancellableContinuation<Result<PartnerAd>> cancellableContinuation = weakReference.get();
        if (cancellableContinuation != null) {
            if (cancellableContinuation.isActive()) {
                cancellableContinuation.resumeWith(Result.m14000constructorimpl(Result.m13999boximpl(obj)));
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            PartnerLogController.INSTANCE.log(PartnerLogController.PartnerAdapterEvents.SHOW_FAILED, "Unable to resume continuation for show. Continuation is null.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: showRewardedAd-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m7155showRewardedAdgIAlus(final com.chartboost.heliumsdk.domain.PartnerAd r6, kotlin.coroutines.Continuation<? super kotlin.Result<com.chartboost.heliumsdk.domain.PartnerAd>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showRewardedAd$1
            if (r0 == 0) goto L13
            r0 = r7
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showRewardedAd$1 r0 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showRewardedAd$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showRewardedAd$1 r0 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showRewardedAd$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r6 = r0.L$3
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showRewardedAd$1 r6 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showRewardedAd$1) r6
            java.lang.Object r6 = r0.L$2
            com.chartboost.sdk.ads.Rewarded r6 = (com.chartboost.sdk.ads.Rewarded) r6
            java.lang.Object r6 = r0.L$1
            com.chartboost.heliumsdk.domain.PartnerAd r6 = (com.chartboost.heliumsdk.domain.PartnerAd) r6
            java.lang.Object r6 = r0.L$0
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter r6 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L92
        L39:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.getAd()
            if (r7 == 0) goto Lb6
            boolean r2 = r7 instanceof com.chartboost.sdk.ads.Rewarded
            if (r2 == 0) goto L51
            com.chartboost.sdk.ads.Rewarded r7 = (com.chartboost.sdk.ads.Rewarded) r7
            goto L52
        L51:
            r7 = 0
        L52:
            if (r7 == 0) goto L9b
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.L$3 = r0
            r0.label = r3
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r2.<init>(r4, r3)
            r2.initCancellability()
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r2)
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showRewardedAd$2$1$1$1 r4 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showRewardedAd$2$1$1$1
            r4.<init>()
            access$setOnShowSuccess$cp(r4)
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showRewardedAd$2$1$1$2 r6 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$showRewardedAd$2$1$1$2
            r6.<init>()
            access$setOnShowError$cp(r6)
            r7.show()
            java.lang.Object r7 = r2.getResult()
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r6) goto L8f
            kotlin.coroutines.jvm.internal.DebugProbes.probeCoroutineSuspended(r0)
        L8f:
            if (r7 != r1) goto L92
            return r1
        L92:
            kotlin.Result r7 = (kotlin.Result) r7
            if (r7 == 0) goto L9b
            java.lang.Object r6 = r7.getValue()
            return r6
        L9b:
            com.chartboost.heliumsdk.utils.PartnerLogController$Companion r6 = com.chartboost.heliumsdk.utils.PartnerLogController.INSTANCE
            com.chartboost.heliumsdk.utils.PartnerLogController$PartnerAdapterEvents r7 = com.chartboost.heliumsdk.utils.PartnerLogController.PartnerAdapterEvents.SHOW_FAILED
            java.lang.String r0 = "Ad is not Rewarded."
            r6.log(r7, r0)
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE
            com.chartboost.heliumsdk.domain.ChartboostMediationAdException r6 = new com.chartboost.heliumsdk.domain.ChartboostMediationAdException
            com.chartboost.heliumsdk.domain.ChartboostMediationError r7 = com.chartboost.heliumsdk.domain.ChartboostMediationError.CM_SHOW_FAILURE_WRONG_RESOURCE_TYPE
            r6.<init>(r7)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m14000constructorimpl(r6)
            return r6
        Lb6:
            com.chartboost.heliumsdk.utils.PartnerLogController$Companion r6 = com.chartboost.heliumsdk.utils.PartnerLogController.INSTANCE
            com.chartboost.heliumsdk.utils.PartnerLogController$PartnerAdapterEvents r7 = com.chartboost.heliumsdk.utils.PartnerLogController.PartnerAdapterEvents.SHOW_FAILED
            java.lang.String r0 = "Ad is null."
            r6.log(r7, r0)
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE
            com.chartboost.heliumsdk.domain.ChartboostMediationAdException r6 = new com.chartboost.heliumsdk.domain.ChartboostMediationAdException
            com.chartboost.heliumsdk.domain.ChartboostMediationError r7 = com.chartboost.heliumsdk.domain.ChartboostMediationError.CM_SHOW_FAILURE_AD_NOT_FOUND
            r6.<init>(r7)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m14000constructorimpl(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.mediation.chartboostadapter.ChartboostAdapter.m7155showRewardedAdgIAlus(com.chartboost.heliumsdk.domain.PartnerAd, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRewardedAd_gIAlu_s$lambda$17$lambda$15$lambda$14$resumeOnce$13(WeakReference<CancellableContinuation<Result<PartnerAd>>> weakReference, ChartboostAdapter chartboostAdapter, Object obj) {
        Unit unit;
        CancellableContinuation<Result<PartnerAd>> cancellableContinuation = weakReference.get();
        if (cancellableContinuation != null) {
            if (cancellableContinuation.isActive()) {
                cancellableContinuation.resumeWith(Result.m14000constructorimpl(Result.m13999boximpl(obj)));
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            PartnerLogController.INSTANCE.log(PartnerLogController.PartnerAdapterEvents.SHOW_FAILED, "Unable to resume continuation for show. Continuation is null.");
        }
    }

    @Override // com.chartboost.heliumsdk.domain.PartnerAdapter
    @Nullable
    public Object fetchBidderInformation(@NotNull Context context, @NotNull PreBidRequest preBidRequest, @NotNull Continuation<? super Map<String, String>> continuation) {
        PartnerLogController.Companion.log$default(PartnerLogController.INSTANCE, PartnerLogController.PartnerAdapterEvents.BIDDER_INFO_FETCH_STARTED, null, 2, null);
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    @Override // com.chartboost.heliumsdk.domain.PartnerAdapter
    @NotNull
    public String getAdapterVersion() {
        return BuildConfig.CHARTBOOST_MEDIATION_CHARTBOOST_ADAPTER_VERSION;
    }

    @Override // com.chartboost.heliumsdk.domain.PartnerAdapter
    @NotNull
    public String getPartnerDisplayName() {
        return "Chartboost";
    }

    @Override // com.chartboost.heliumsdk.domain.PartnerAdapter
    @NotNull
    public String getPartnerId() {
        return "chartboost";
    }

    @Override // com.chartboost.heliumsdk.domain.PartnerAdapter
    @NotNull
    public String getPartnerSdkVersion() {
        return Chartboost.getSDKVersion();
    }

    @Override // com.chartboost.heliumsdk.domain.PartnerAdapter
    @Nullable
    /* renamed from: invalidate-gIAlu-s */
    public Object mo7140invalidategIAlus(@NotNull PartnerAd partnerAd, @NotNull Continuation<? super Result<PartnerAd>> continuation) {
        PartnerLogController.Companion companion = PartnerLogController.INSTANCE;
        PartnerLogController.Companion.log$default(companion, PartnerLogController.PartnerAdapterEvents.INVALIDATE_STARTED, null, 2, null);
        String key = partnerAd.getRequest().getFormat().getKey();
        if (Intrinsics.areEqual(key, AdFormat.BANNER.getKey()) ? true : Intrinsics.areEqual(key, "adaptive_banner")) {
            return m7150destroyBannerAdIoAF18A(partnerAd);
        }
        if (Intrinsics.areEqual(key, AdFormat.INTERSTITIAL.getKey()) ? true : Intrinsics.areEqual(key, AdFormat.REWARDED.getKey())) {
            PartnerLogController.Companion.log$default(companion, PartnerLogController.PartnerAdapterEvents.INVALIDATE_SUCCEEDED, null, 2, null);
            return Result.m14000constructorimpl(partnerAd);
        }
        PartnerLogController.Companion.log$default(companion, PartnerLogController.PartnerAdapterEvents.INVALIDATE_SUCCEEDED, null, 2, null);
        return Result.m14000constructorimpl(partnerAd);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.chartboost.heliumsdk.domain.PartnerAdapter
    @org.jetbrains.annotations.Nullable
    /* renamed from: load-BWLJW6A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo7141loadBWLJW6A(@org.jetbrains.annotations.NotNull android.content.Context r9, @org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.PartnerAdLoadRequest r10, @org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.PartnerAdListener r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<com.chartboost.heliumsdk.domain.PartnerAd>> r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.chartboost.mediation.chartboostadapter.ChartboostAdapter$load$1
            if (r0 == 0) goto L13
            r0 = r12
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$load$1 r0 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter$load$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$load$1 r0 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$load$1
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L51
            if (r2 == r4) goto L47
            if (r2 == r5) goto L3d
            if (r2 != r3) goto L35
            kotlin.ResultKt.throwOnFailure(r12)
            kotlin.Result r12 = (kotlin.Result) r12
            java.lang.Object r9 = r12.getValue()
            return r9
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlin.Result r12 = (kotlin.Result) r12
            java.lang.Object r9 = r12.getValue()
            return r9
        L47:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlin.Result r12 = (kotlin.Result) r12
            java.lang.Object r9 = r12.getValue()
            return r9
        L51:
            kotlin.ResultKt.throwOnFailure(r12)
            com.chartboost.heliumsdk.utils.PartnerLogController$Companion r12 = com.chartboost.heliumsdk.utils.PartnerLogController.INSTANCE
            com.chartboost.heliumsdk.utils.PartnerLogController$PartnerAdapterEvents r2 = com.chartboost.heliumsdk.utils.PartnerLogController.PartnerAdapterEvents.LOAD_STARTED
            r6 = 0
            com.chartboost.heliumsdk.utils.PartnerLogController.Companion.log$default(r12, r2, r6, r5, r6)
            com.chartboost.heliumsdk.domain.AdFormat r2 = r10.getFormat()
            java.lang.String r2 = r2.getKey()
            com.chartboost.heliumsdk.domain.AdFormat r7 = com.chartboost.heliumsdk.domain.AdFormat.BANNER
            java.lang.String r7 = r7.getKey()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
            if (r7 == 0) goto L72
            r7 = r4
            goto L78
        L72:
            java.lang.String r7 = "adaptive_banner"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
        L78:
            if (r7 == 0) goto L84
            r0.label = r4
            java.lang.Object r9 = r8.m7151loadBannerAdBWLJW6A(r9, r10, r11, r0)
            if (r9 != r1) goto L83
            goto Lae
        L83:
            return r9
        L84:
            com.chartboost.heliumsdk.domain.AdFormat r9 = com.chartboost.heliumsdk.domain.AdFormat.INTERSTITIAL
            java.lang.String r9 = r9.getKey()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r9)
            if (r9 == 0) goto L9a
            r0.label = r5
            java.lang.Object r9 = r8.m7152loadInterstitialAd0E7RQCE(r10, r11, r0)
            if (r9 != r1) goto L99
            goto Lae
        L99:
            return r9
        L9a:
            com.chartboost.heliumsdk.domain.AdFormat r9 = com.chartboost.heliumsdk.domain.AdFormat.REWARDED
            java.lang.String r9 = r9.getKey()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r9)
            if (r9 == 0) goto Lb0
            r0.label = r3
            java.lang.Object r9 = r8.m7153loadRewardedAd0E7RQCE(r10, r11, r0)
            if (r9 != r1) goto Laf
        Lae:
            return r1
        Laf:
            return r9
        Lb0:
            com.chartboost.heliumsdk.utils.PartnerLogController$PartnerAdapterEvents r9 = com.chartboost.heliumsdk.utils.PartnerLogController.PartnerAdapterEvents.LOAD_FAILED
            com.chartboost.heliumsdk.utils.PartnerLogController.Companion.log$default(r12, r9, r6, r5, r6)
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE
            com.chartboost.heliumsdk.domain.ChartboostMediationAdException r9 = new com.chartboost.heliumsdk.domain.ChartboostMediationAdException
            com.chartboost.heliumsdk.domain.ChartboostMediationError r10 = com.chartboost.heliumsdk.domain.ChartboostMediationError.CM_LOAD_FAILURE_UNSUPPORTED_AD_FORMAT
            r9.<init>(r10)
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m14000constructorimpl(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.mediation.chartboostadapter.ChartboostAdapter.mo7141loadBWLJW6A(android.content.Context, com.chartboost.heliumsdk.domain.PartnerAdLoadRequest, com.chartboost.heliumsdk.domain.PartnerAdListener, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.chartboost.heliumsdk.domain.PartnerAdapter
    public void setCcpaConsent(@NotNull Context context, boolean hasGrantedCcpaConsent, @NotNull String privacyString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(privacyString, "privacyString");
        if (hasGrantedCcpaConsent) {
            PartnerLogController.Companion.log$default(PartnerLogController.INSTANCE, PartnerLogController.PartnerAdapterEvents.CCPA_CONSENT_GRANTED, null, 2, null);
            Chartboost.addDataUseConsent(context, new CCPA(CCPA.CCPA_CONSENT.OPT_IN_SALE));
        } else {
            if (hasGrantedCcpaConsent) {
                return;
            }
            PartnerLogController.Companion.log$default(PartnerLogController.INSTANCE, PartnerLogController.PartnerAdapterEvents.CCPA_CONSENT_DENIED, null, 2, null);
            Chartboost.addDataUseConsent(context, new CCPA(CCPA.CCPA_CONSENT.OPT_OUT_SALE));
        }
    }

    @Override // com.chartboost.heliumsdk.domain.PartnerAdapter
    public void setGdpr(@NotNull Context context, @Nullable Boolean applies, @NotNull GdprConsentStatus gdprConsentStatus) {
        PartnerLogController.PartnerAdapterEvents partnerAdapterEvents;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gdprConsentStatus, "gdprConsentStatus");
        PartnerLogController.Companion companion = PartnerLogController.INSTANCE;
        Boolean bool = Boolean.TRUE;
        PartnerLogController.Companion.log$default(companion, Intrinsics.areEqual(applies, bool) ? PartnerLogController.PartnerAdapterEvents.GDPR_APPLICABLE : Intrinsics.areEqual(applies, Boolean.FALSE) ? PartnerLogController.PartnerAdapterEvents.GDPR_NOT_APPLICABLE : PartnerLogController.PartnerAdapterEvents.GDPR_UNKNOWN, null, 2, null);
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i = iArr[gdprConsentStatus.ordinal()];
        if (i == 1) {
            partnerAdapterEvents = PartnerLogController.PartnerAdapterEvents.GDPR_CONSENT_UNKNOWN;
        } else if (i == 2) {
            partnerAdapterEvents = PartnerLogController.PartnerAdapterEvents.GDPR_CONSENT_GRANTED;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            partnerAdapterEvents = PartnerLogController.PartnerAdapterEvents.GDPR_CONSENT_DENIED;
        }
        PartnerLogController.Companion.log$default(companion, partnerAdapterEvents, null, 2, null);
        if (!Intrinsics.areEqual(applies, bool)) {
            Chartboost.clearDataUseConsent(context, GDPR.GDPR_STANDARD);
            return;
        }
        int i2 = iArr[gdprConsentStatus.ordinal()];
        if (i2 == 2) {
            Chartboost.addDataUseConsent(context, new GDPR(GDPR.GDPR_CONSENT.BEHAVIORAL));
        } else if (i2 != 3) {
            Chartboost.clearDataUseConsent(context, GDPR.GDPR_STANDARD);
        } else {
            Chartboost.addDataUseConsent(context, new GDPR(GDPR.GDPR_CONSENT.NON_BEHAVIORAL));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.chartboost.heliumsdk.domain.PartnerAdapter
    @org.jetbrains.annotations.Nullable
    /* renamed from: setUp-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo7142setUp0E7RQCE(@org.jetbrains.annotations.NotNull android.content.Context r6, @org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.PartnerConfiguration r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.chartboost.mediation.chartboostadapter.ChartboostAdapter$setUp$1
            if (r0 == 0) goto L13
            r0 = r8
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$setUp$1 r0 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter$setUp$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$setUp$1 r0 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$setUp$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$setUp$2 r2 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$setUp$2
            r4 = 0
            r2.<init>(r7, r6, r4)
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L47
            return r1
        L47:
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r6 = r8.getValue()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.mediation.chartboostadapter.ChartboostAdapter.mo7142setUp0E7RQCE(android.content.Context, com.chartboost.heliumsdk.domain.PartnerConfiguration, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.chartboost.heliumsdk.domain.PartnerAdapter
    public void setUserSubjectToCoppa(@NotNull Context context, boolean isSubjectToCoppa) {
        Intrinsics.checkNotNullParameter(context, "context");
        PartnerLogController.Companion.log$default(PartnerLogController.INSTANCE, isSubjectToCoppa ? PartnerLogController.PartnerAdapterEvents.COPPA_SUBJECT : PartnerLogController.PartnerAdapterEvents.COPPA_NOT_SUBJECT, null, 2, null);
        Chartboost.addDataUseConsent(context, new COPPA(isSubjectToCoppa));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.chartboost.heliumsdk.domain.PartnerAdapter
    @org.jetbrains.annotations.Nullable
    /* renamed from: show-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo7143show0E7RQCE(@org.jetbrains.annotations.NotNull android.content.Context r7, @org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.domain.PartnerAd r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<com.chartboost.heliumsdk.domain.PartnerAd>> r9) {
        /*
            r6 = this;
            boolean r7 = r9 instanceof com.chartboost.mediation.chartboostadapter.ChartboostAdapter$show$1
            if (r7 == 0) goto L13
            r7 = r9
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$show$1 r7 = (com.chartboost.mediation.chartboostadapter.ChartboostAdapter$show$1) r7
            int r0 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r7.label = r0
            goto L18
        L13:
            com.chartboost.mediation.chartboostadapter.ChartboostAdapter$show$1 r7 = new com.chartboost.mediation.chartboostadapter.ChartboostAdapter$show$1
            r7.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L44
            if (r1 == r2) goto L3a
            if (r1 != r3) goto L32
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r7 = r9.getValue()
            return r7
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r7 = r9.getValue()
            return r7
        L44:
            kotlin.ResultKt.throwOnFailure(r9)
            com.chartboost.heliumsdk.utils.PartnerLogController$Companion r9 = com.chartboost.heliumsdk.utils.PartnerLogController.INSTANCE
            com.chartboost.heliumsdk.utils.PartnerLogController$PartnerAdapterEvents r1 = com.chartboost.heliumsdk.utils.PartnerLogController.PartnerAdapterEvents.SHOW_STARTED
            r4 = 0
            com.chartboost.heliumsdk.utils.PartnerLogController.Companion.log$default(r9, r1, r4, r3, r4)
            com.chartboost.heliumsdk.domain.PartnerAdLoadRequest r1 = r8.getRequest()
            com.chartboost.heliumsdk.domain.AdFormat r1 = r1.getFormat()
            java.lang.String r1 = r1.getKey()
            com.chartboost.heliumsdk.domain.AdFormat r5 = com.chartboost.heliumsdk.domain.AdFormat.BANNER
            java.lang.String r5 = r5.getKey()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 == 0) goto L69
            r5 = r2
            goto L6f
        L69:
            java.lang.String r5 = "adaptive_banner"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
        L6f:
            if (r5 == 0) goto L7b
            com.chartboost.heliumsdk.utils.PartnerLogController$PartnerAdapterEvents r7 = com.chartboost.heliumsdk.utils.PartnerLogController.PartnerAdapterEvents.SHOW_SUCCEEDED
            com.chartboost.heliumsdk.utils.PartnerLogController.Companion.log$default(r9, r7, r4, r3, r4)
            java.lang.Object r7 = kotlin.Result.m14000constructorimpl(r8)
            return r7
        L7b:
            com.chartboost.heliumsdk.domain.AdFormat r5 = com.chartboost.heliumsdk.domain.AdFormat.INTERSTITIAL
            java.lang.String r5 = r5.getKey()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 == 0) goto L91
            r7.label = r2
            java.lang.Object r7 = r6.m7154showInterstitialAdgIAlus(r8, r7)
            if (r7 != r0) goto L90
            goto La5
        L90:
            return r7
        L91:
            com.chartboost.heliumsdk.domain.AdFormat r2 = com.chartboost.heliumsdk.domain.AdFormat.REWARDED
            java.lang.String r2 = r2.getKey()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto La7
            r7.label = r3
            java.lang.Object r7 = r6.m7155showRewardedAdgIAlus(r8, r7)
            if (r7 != r0) goto La6
        La5:
            return r0
        La6:
            return r7
        La7:
            com.chartboost.heliumsdk.utils.PartnerLogController$PartnerAdapterEvents r7 = com.chartboost.heliumsdk.utils.PartnerLogController.PartnerAdapterEvents.SHOW_FAILED
            com.chartboost.heliumsdk.utils.PartnerLogController.Companion.log$default(r9, r7, r4, r3, r4)
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE
            com.chartboost.heliumsdk.domain.ChartboostMediationAdException r7 = new com.chartboost.heliumsdk.domain.ChartboostMediationAdException
            com.chartboost.heliumsdk.domain.ChartboostMediationError r8 = com.chartboost.heliumsdk.domain.ChartboostMediationError.CM_SHOW_FAILURE_UNSUPPORTED_AD_FORMAT
            r7.<init>(r8)
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m14000constructorimpl(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.mediation.chartboostadapter.ChartboostAdapter.mo7143show0E7RQCE(android.content.Context, com.chartboost.heliumsdk.domain.PartnerAd, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
