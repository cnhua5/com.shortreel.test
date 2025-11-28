package com.chartboost.sdk.impl;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.chartboost.sdk.R;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010!\u001a\u00020\u001f\u0012\u0006\u0010$\u001a\u00020\"\u0012\u0006\u0010'\u001a\u00020%\u0012\f\u0010+\u001a\b\u0012\u0004\u0012\u00020)0(\u0012\b\b\u0002\u0010.\u001a\u00020,¢\u0006\u0004\b/\u00100J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0007J\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u0007J\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u001cJ!\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0013\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u0015R\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010&R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-¨\u00061"}, d2 = {"Lcom/chartboost/sdk/impl/t7;", "", "", "e", "()V", "", "f", "()Z", "g", CmcdData.STREAMING_FORMAT_HLS, "", "Lcom/chartboost/sdk/impl/eb;", "d", "()Ljava/util/List;", "Lcom/chartboost/sdk/impl/n7;", "b", "()Lcom/chartboost/sdk/impl/n7;", "", "html", "a", "(Ljava/lang/String;)Ljava/lang/String;", "()Ljava/lang/String;", "Lcom/chartboost/sdk/impl/f8;", "c", "()Lcom/chartboost/sdk/impl/f8;", "", "resourceId", "sharedPrefsKey", "(ILjava/lang/String;)Ljava/lang/String;", "(Ljava/lang/String;I)Ljava/lang/String;", "i", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lcom/chartboost/sdk/impl/u9;", "Lcom/chartboost/sdk/impl/u9;", "sharedPrefsHelper", "Lcom/chartboost/sdk/impl/g9;", "Lcom/chartboost/sdk/impl/g9;", "resourcesLoader", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/chartboost/sdk/impl/o9;", "Ljava/util/concurrent/atomic/AtomicReference;", "sdkConfig", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "mainDispatcher", "<init>", "(Landroid/content/Context;Lcom/chartboost/sdk/impl/u9;Lcom/chartboost/sdk/impl/g9;Ljava/util/concurrent/atomic/AtomicReference;Lkotlinx/coroutines/CoroutineDispatcher;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class t7 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final u9 sharedPrefsHelper;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final g9 resourcesLoader;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<o9> sdkConfig;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CoroutineDispatcher mainDispatcher;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.sdk.internal.measurement.OpenMeasurementManager$initialize$1", f = "OpenMeasurementManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int b;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return t7.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                p7.a(t7.this.context);
                b7.a("OMSDK is initialized successfully!", (Throwable) null, 2, (Object) null);
            } catch (Exception e) {
                b7.b("OMSDK initialization exception", e);
            }
            return Unit.INSTANCE;
        }
    }

    public t7(@NotNull Context context, @NotNull u9 sharedPrefsHelper, @NotNull g9 resourcesLoader, @NotNull AtomicReference<o9> sdkConfig, @NotNull CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPrefsHelper, "sharedPrefsHelper");
        Intrinsics.checkNotNullParameter(resourcesLoader, "resourcesLoader");
        Intrinsics.checkNotNullParameter(sdkConfig, "sdkConfig");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.context = context;
        this.sharedPrefsHelper = sharedPrefsHelper;
        this.resourcesLoader = resourcesLoader;
        this.sdkConfig = sdkConfig;
        this.mainDispatcher = mainDispatcher;
    }

    @NotNull
    public final OmSdkModel b() {
        o9 o9Var = this.sdkConfig.get();
        OmSdkModel omSdkModelB = o9Var != null ? o9Var.b() : null;
        return omSdkModelB == null ? new OmSdkModel(false, false, 0, 0, 0L, 0, null, 127, null) : omSdkModelB;
    }

    @Nullable
    public final f8 c() {
        try {
            return f8.a(i(), "9.8.3");
        } catch (Exception e) {
            b7.b("Omid Partner exception", e);
            return null;
        }
    }

    @NotNull
    public final List<VerificationModel> d() {
        OmSdkModel omSdkModelB;
        List<VerificationModel> listE;
        o9 o9Var = this.sdkConfig.get();
        return (o9Var == null || (omSdkModelB = o9Var.b()) == null || (listE = omSdkModelB.e()) == null) ? CollectionsKt.emptyList() : listE;
    }

    public final void e() {
        if (!g()) {
            b7.a("OMSDK initialize is disabled by the cb config!", (Throwable) null, 2, (Object) null);
            return;
        }
        if (f()) {
            b7.a("OMSDK initialize is already active!", (Throwable) null, 2, (Object) null);
            return;
        }
        try {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.mainDispatcher), null, null, new a(null), 3, null);
        } catch (Exception e) {
            b7.b("Error launching om activate job", e);
        }
    }

    public final boolean f() {
        try {
            return p7.b();
        } catch (Exception e) {
            b7.a("OMSDK error when checking isActive", e);
            return false;
        }
    }

    public final boolean g() {
        OmSdkModel omSdkModelB;
        o9 o9Var = this.sdkConfig.get();
        if (o9Var == null || (omSdkModelB = o9Var.b()) == null) {
            return false;
        }
        return omSdkModelB.getIsEnabled();
    }

    public final boolean h() {
        OmSdkModel omSdkModelB;
        o9 o9Var = this.sdkConfig.get();
        if (o9Var == null || (omSdkModelB = o9Var.b()) == null) {
            return false;
        }
        return omSdkModelB.getVerificationEnabled();
    }

    public final String i() {
        return "Chartboost";
    }

    @Nullable
    public final String a() {
        return a(R.raw.omsdk_v1, "com.chartboost.sdk.omidjs");
    }

    public final String a(int resourceId, String sharedPrefsKey) {
        try {
            String strA = this.sharedPrefsHelper.a(sharedPrefsKey);
            return strA == null ? a(sharedPrefsKey, resourceId) : strA;
        } catch (Exception e) {
            b7.b("OmidJS exception", e);
            return null;
        }
    }

    @NotNull
    public final String a(@NotNull String html) {
        Intrinsics.checkNotNullParameter(html, "html");
        if (!g()) {
            b7.b("OMSDK injectOmidJsIntoHtml is disabled by the cb config!", null, 2, null);
            return html;
        }
        if (!p7.b()) {
            return html;
        }
        try {
            String strA = m9.a(a(), html);
            Intrinsics.checkNotNullExpressionValue(strA, "{\n            ScriptInje…kJsLib(), html)\n        }");
            return strA;
        } catch (Exception e) {
            b7.b("OmidJS injection exception", e);
            return html;
        }
    }

    public /* synthetic */ t7(Context context, u9 u9Var, g9 g9Var, AtomicReference atomicReference, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, u9Var, g9Var, atomicReference, (i & 16) != 0 ? Dispatchers.getMain() : coroutineDispatcher);
    }

    public final String a(String sharedPrefsKey, int resourceId) {
        try {
            String strA = this.resourcesLoader.a(resourceId);
            if (strA == null) {
                return null;
            }
            this.sharedPrefsHelper.a(sharedPrefsKey, strA);
            return strA;
        } catch (Exception e) {
            b7.b("OmidJS resource file exception", e);
            return null;
        }
    }
}
