package com.chartboost.heliumsdk;

import android.content.Context;
import com.chartboost.heliumsdk.controllers.PrivacyController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class ChartboostMediationInternal$setUserHasGivenConsent$1 extends FunctionReferenceImpl implements Function2<Context, PrivacyController, Unit> {
    public ChartboostMediationInternal$setUserHasGivenConsent$1(Object obj) {
        super(2, obj, ChartboostMediationInternal.class, "runGdprConsentTask", "runGdprConsentTask(Landroid/content/Context;Lcom/chartboost/heliumsdk/controllers/PrivacyController;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Context context, PrivacyController privacyController) {
        invoke2(context, privacyController);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Context p0, @NotNull PrivacyController p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((ChartboostMediationInternal) this.receiver).runGdprConsentTask(p0, p1);
    }
}
