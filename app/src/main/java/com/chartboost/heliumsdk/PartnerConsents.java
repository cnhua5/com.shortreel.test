package com.chartboost.heliumsdk;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010$\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001\u001eB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\f\u001a\u00020\r2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u000eJ\u0015\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0011J\u0006\u0010\u0012\u001a\u00020\rJ\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u000eJ!\u0010\u0014\u001a\u00020\r2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u000eH\u0000¢\u0006\u0002\b\u0016J\b\u0010\u0017\u001a\u00020\rH\u0002J\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0019\u001a\u00020\n¢\u0006\u0002\u0010\u001aJ\u001a\u0010\u001b\u001a\u00020\r2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u000eJ\u0016\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/chartboost/heliumsdk/PartnerConsents;", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "partnerConsentsObservers", "", "Lcom/chartboost/heliumsdk/PartnerConsents$PartnerConsentsObserver;", "partnerIdToConsentGivenMap", "", "", "", "addPartnerConsents", "", "", "addPartnerConsentsObserver", "observer", "addPartnerConsentsObserver$Helium_release", "clear", "getPartnerIdToConsentGivenMapCopy", "mergePartnerConsentsFromDisk", "consentsFromDisk", "mergePartnerConsentsFromDisk$Helium_release", "notifyPartnerConsentsUpdated", "removePartnerConsent", "partnerId", "(Ljava/lang/String;)Ljava/lang/Boolean;", "replacePartnerConsents", "setPartnerConsent", "consentGiven", "PartnerConsentsObserver", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PartnerConsents {

    @NotNull
    private final CoroutineScope coroutineScope;

    @NotNull
    private final Set<PartnerConsentsObserver> partnerConsentsObservers;

    @NotNull
    private final Map<String, Boolean> partnerIdToConsentGivenMap;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/chartboost/heliumsdk/PartnerConsents$PartnerConsentsObserver;", "", "onPartnerConsentsUpdated", "", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface PartnerConsentsObserver {
        void onPartnerConsentsUpdated();
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.PartnerConsents$notifyPartnerConsentsUpdated$1", f = "PartnerConsents.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPartnerConsents.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerConsents.kt\ncom/chartboost/heliumsdk/PartnerConsents$notifyPartnerConsentsUpdated$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1855#2,2:125\n*S KotlinDebug\n*F\n+ 1 PartnerConsents.kt\ncom/chartboost/heliumsdk/PartnerConsents$notifyPartnerConsentsUpdated$1\n*L\n118#1:125,2\n*E\n"})
    /* renamed from: com.chartboost.heliumsdk.PartnerConsents$notifyPartnerConsentsUpdated$1 */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PartnerConsents.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Iterator it = PartnerConsents.this.partnerConsentsObservers.iterator();
            while (it.hasNext()) {
                ((PartnerConsentsObserver) it.next()).onPartnerConsentsUpdated();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public PartnerConsents() {
        this(null, 1, null);
    }

    private final void notifyPartnerConsentsUpdated() {
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }

    public final void addPartnerConsents(@NotNull Map<String, Boolean> partnerIdToConsentGivenMap) {
        Intrinsics.checkNotNullParameter(partnerIdToConsentGivenMap, "partnerIdToConsentGivenMap");
        this.partnerIdToConsentGivenMap.putAll(partnerIdToConsentGivenMap);
        notifyPartnerConsentsUpdated();
    }

    public final void addPartnerConsentsObserver$Helium_release(@NotNull PartnerConsentsObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new PartnerConsents$addPartnerConsentsObserver$1(this, observer, null), 3, null);
    }

    public final void clear() {
        boolean zIsEmpty = this.partnerIdToConsentGivenMap.isEmpty();
        this.partnerIdToConsentGivenMap.clear();
        if (zIsEmpty) {
            return;
        }
        notifyPartnerConsentsUpdated();
    }

    @NotNull
    public final Map<String, Boolean> getPartnerIdToConsentGivenMapCopy() {
        return MapsKt.toMap(this.partnerIdToConsentGivenMap);
    }

    public final void mergePartnerConsentsFromDisk$Helium_release(@NotNull Map<String, Boolean> consentsFromDisk) {
        Intrinsics.checkNotNullParameter(consentsFromDisk, "consentsFromDisk");
        Map<? extends String, ? extends Boolean> map = MapsKt.toMap(this.partnerIdToConsentGivenMap);
        this.partnerIdToConsentGivenMap.putAll(consentsFromDisk);
        this.partnerIdToConsentGivenMap.putAll(map);
    }

    @Nullable
    public final Boolean removePartnerConsent(@NotNull String partnerId) {
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        Boolean boolRemove = this.partnerIdToConsentGivenMap.remove(partnerId);
        if (boolRemove != null) {
            notifyPartnerConsentsUpdated();
        }
        return boolRemove;
    }

    public final void replacePartnerConsents(@NotNull Map<String, Boolean> partnerIdToConsentGivenMap) {
        Intrinsics.checkNotNullParameter(partnerIdToConsentGivenMap, "partnerIdToConsentGivenMap");
        this.partnerIdToConsentGivenMap.clear();
        addPartnerConsents(partnerIdToConsentGivenMap);
    }

    public final void setPartnerConsent(@NotNull String partnerId, boolean consentGiven) {
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        this.partnerIdToConsentGivenMap.put(partnerId, Boolean.valueOf(consentGiven));
        notifyPartnerConsentsUpdated();
    }

    public PartnerConsents(@NotNull CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        this.partnerIdToConsentGivenMap = new LinkedHashMap();
        this.partnerConsentsObservers = new LinkedHashSet();
    }

    public /* synthetic */ PartnerConsents(CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate()) : coroutineScope);
    }
}
