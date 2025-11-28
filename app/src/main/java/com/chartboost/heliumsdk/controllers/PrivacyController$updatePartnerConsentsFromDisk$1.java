package com.chartboost.heliumsdk.controllers;

import com.chartboost.heliumsdk.utils.LogController;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.chartboost.heliumsdk.controllers.PrivacyController$updatePartnerConsentsFromDisk$1", f = "PrivacyController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPrivacyController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyController.kt\ncom/chartboost/heliumsdk/controllers/PrivacyController$updatePartnerConsentsFromDisk$1\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,196:1\n32#2,2:197\n*S KotlinDebug\n*F\n+ 1 PrivacyController.kt\ncom/chartboost/heliumsdk/controllers/PrivacyController$updatePartnerConsentsFromDisk$1\n*L\n169#1:197,2\n*E\n"})
/* loaded from: classes4.dex */
public final class PrivacyController$updatePartnerConsentsFromDisk$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PrivacyController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyController$updatePartnerConsentsFromDisk$1(PrivacyController privacyController, Continuation<? super PrivacyController$updatePartnerConsentsFromDisk$1> continuation) {
        super(2, continuation);
        this.this$0 = privacyController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PrivacyController$updatePartnerConsentsFromDisk$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String string = this.this$0.sharedPreferences.getString("helium_partner_consents_map", "");
        if (string == null || string.length() == 0) {
            LogController.INSTANCE.d("No partner consents map saved.");
        } else {
            try {
                JSONObject jSONObject = new JSONObject(string);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "jsonObject.keys()");
                while (itKeys.hasNext()) {
                    String it = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    linkedHashMap.put(it, Boxing.boxBoolean(jSONObject.getBoolean(it)));
                }
                this.this$0.partnerConsents.mergePartnerConsentsFromDisk$Helium_release(linkedHashMap);
                this.this$0.savePartnerConsentsToDisk();
            } catch (JSONException unused) {
                LogController.INSTANCE.d("Unable to recreate partner consents map.");
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PrivacyController$updatePartnerConsentsFromDisk$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
