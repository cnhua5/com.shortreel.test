package com.chartboost.heliumsdk;

import com.chartboost.heliumsdk.domain.AppConfigStorage;
import com.chartboost.heliumsdk.domain.ChartboostMediationError;
import com.chartboost.heliumsdk.utils.Environment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002JD\u0010\r\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\u000f0\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0005J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J\u001c\u0010 \u001a\u00020\u001a*\u00020\u000e2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/chartboost/heliumsdk/PartnerInitializationResults;", "", "()V", "observers", "", "Lcom/chartboost/heliumsdk/PartnerInitializationResultsObserver;", "createCommonJson", "Lorg/json/JSONObject;", "partnerData", "createFailureJson", "heliumErrorCode", "", "createInProgressJson", "createJsonArray", "Lorg/json/JSONArray;", "T", "groupedMetrics", "", "", "key", "transform", "Lkotlin/Function1;", "createSuccessJson", "getPublicPayload", "payload", "onResultsReceived", "", "results", "Lcom/chartboost/heliumsdk/PartnerInitializationResultsData;", "subscribe", "observer", "unsubscribe", "putAll", "collection", "", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPartnerInitializationResults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerInitializationResults.kt\ncom/chartboost/heliumsdk/PartnerInitializationResults\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,211:1\n1549#2:212\n1620#2,3:213\n1477#2:216\n1502#2,3:217\n1505#2,3:227\n1549#2:230\n1620#2,3:231\n1855#2,2:234\n361#3,7:220\n*S KotlinDebug\n*F\n+ 1 PartnerInitializationResults.kt\ncom/chartboost/heliumsdk/PartnerInitializationResults\n*L\n102#1:212\n102#1:213,3\n103#1:216\n103#1:217,3\n103#1:227,3\n152#1:230\n152#1:231,3\n157#1:234,2\n103#1:220,7\n*E\n"})
/* loaded from: classes4.dex */
public final class PartnerInitializationResults {

    @NotNull
    private static final String DURATION_KEY = "duration";

    @NotNull
    private static final String END_KEY = "end";

    @NotNull
    private static final String FAILURE_GROUP_KEY = "failure";

    @NotNull
    private static final String HELIUM_ERROR_CODE_KEY = "helium_error_code";

    @NotNull
    private static final String HELIUM_ERROR_KEY = "helium_error";

    @NotNull
    private static final String HELIUM_ERROR_MESSAGE_KEY = "helium_error_message";

    @NotNull
    private static final String IN_PROGRESS_GROUP_KEY = "in_progress";

    @NotNull
    private static final String IS_SUCCESS_KEY = "is_success";

    @NotNull
    private static final String METRICS_NODE_KEY = "metrics";

    @NotNull
    private static final String PARTNER_ADAPTER_VERSION_KEY = "partner_adapter_version";

    @NotNull
    private static final String PARTNER_KEY = "partner";

    @NotNull
    private static final String PARTNER_SDK_VERSION_KEY = "partner_sdk_version";

    @NotNull
    private static final String SESSION_ID_KEY = "session_id";

    @NotNull
    private static final String SKIPPED_GROUP_KEY = "skipped";

    @NotNull
    private static final String START_KEY = "start";

    @NotNull
    private static final String SUCCESS_GROUP_KEY = "success";

    @NotNull
    private static final String TIMEOUT_SECONDS_KEY = "timeout_seconds";

    @NotNull
    private final Set<PartnerInitializationResultsObserver> observers = new LinkedHashSet();

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.PartnerInitializationResults$onResultsReceived$1", f = "PartnerInitializationResults.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPartnerInitializationResults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerInitializationResults.kt\ncom/chartboost/heliumsdk/PartnerInitializationResults$onResultsReceived$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,211:1\n1855#2,2:212\n*S KotlinDebug\n*F\n+ 1 PartnerInitializationResults.kt\ncom/chartboost/heliumsdk/PartnerInitializationResults$onResultsReceived$1\n*L\n74#1:212,2\n*E\n"})
    /* renamed from: com.chartboost.heliumsdk.PartnerInitializationResults$onResultsReceived$1 */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PartnerInitializationResultsData $results;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PartnerInitializationResultsData partnerInitializationResultsData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$results = partnerInitializationResultsData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PartnerInitializationResults.this.new AnonymousClass1(this.$results, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Set<PartnerInitializationResultsObserver> set = PartnerInitializationResults.this.observers;
            PartnerInitializationResults partnerInitializationResults = PartnerInitializationResults.this;
            PartnerInitializationResultsData partnerInitializationResultsData = this.$results;
            for (PartnerInitializationResultsObserver partnerInitializationResultsObserver : set) {
                partnerInitializationResultsObserver.onPartnerInitializationResultsReady(new PartnerInitializationResultsData(partnerInitializationResults.getPublicPayload(partnerInitializationResultsData.getData())));
                partnerInitializationResults.unsubscribe(partnerInitializationResultsObserver);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.PartnerInitializationResults$subscribe$1", f = "PartnerInitializationResults.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.PartnerInitializationResults$subscribe$1 */
    public static final class C27721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PartnerInitializationResultsObserver $observer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27721(PartnerInitializationResultsObserver partnerInitializationResultsObserver, Continuation<? super C27721> continuation) {
            super(2, continuation);
            this.$observer = partnerInitializationResultsObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PartnerInitializationResults.this.new C27721(this.$observer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PartnerInitializationResults.this.observers.add(this.$observer);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C27721) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.chartboost.heliumsdk.PartnerInitializationResults$unsubscribe$1", f = "PartnerInitializationResults.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.chartboost.heliumsdk.PartnerInitializationResults$unsubscribe$1 */
    public static final class C27731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PartnerInitializationResultsObserver $observer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27731(PartnerInitializationResultsObserver partnerInitializationResultsObserver, Continuation<? super C27731> continuation) {
            super(2, continuation);
            this.$observer = partnerInitializationResultsObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PartnerInitializationResults.this.new C27731(this.$observer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PartnerInitializationResults.this.observers.remove(this.$observer);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C27731) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final JSONObject createCommonJson(JSONObject partnerData) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(PARTNER_KEY, partnerData.optString(PARTNER_KEY));
        jSONObject.put("start", partnerData.optLong("start"));
        jSONObject.put(PARTNER_SDK_VERSION_KEY, partnerData.optString(PARTNER_SDK_VERSION_KEY));
        jSONObject.put(PARTNER_ADAPTER_VERSION_KEY, partnerData.optString(PARTNER_ADAPTER_VERSION_KEY));
        return jSONObject;
    }

    public final JSONObject createFailureJson(JSONObject partnerData, String heliumErrorCode) throws JSONException {
        JSONObject jSONObjectCreateCommonJson = createCommonJson(partnerData);
        jSONObjectCreateCommonJson.put("end", partnerData.optLong("end"));
        jSONObjectCreateCommonJson.put("duration", partnerData.optInt("duration"));
        jSONObjectCreateCommonJson.put(HELIUM_ERROR_KEY, partnerData.opt(HELIUM_ERROR_KEY));
        jSONObjectCreateCommonJson.put(HELIUM_ERROR_CODE_KEY, heliumErrorCode);
        jSONObjectCreateCommonJson.put(HELIUM_ERROR_MESSAGE_KEY, partnerData.optString(HELIUM_ERROR_MESSAGE_KEY));
        return jSONObjectCreateCommonJson;
    }

    public final JSONObject createInProgressJson(JSONObject partnerData) throws JSONException {
        JSONObject jSONObjectCreateCommonJson = createCommonJson(partnerData);
        jSONObjectCreateCommonJson.put(TIMEOUT_SECONDS_KEY, AppConfigStorage.INSTANCE.getInitializationMetricsPostTimeout());
        return jSONObjectCreateCommonJson;
    }

    private final <T> JSONArray createJsonArray(Map<String, ? extends List<? extends JSONObject>> groupedMetrics, String key, Function1<? super JSONObject, ? extends T> transform) {
        List listEmptyList;
        JSONArray jSONArray = new JSONArray();
        List<? extends JSONObject> list = groupedMetrics.get(key);
        if (list != null) {
            List<? extends JSONObject> list2 = list;
            listEmptyList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                listEmptyList.add(transform.invoke(it.next()));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        putAll(jSONArray, listEmptyList);
        return jSONArray;
    }

    public final JSONObject createSuccessJson(JSONObject partnerData) throws JSONException {
        JSONObject jSONObjectCreateCommonJson = createCommonJson(partnerData);
        jSONObjectCreateCommonJson.put("end", partnerData.optLong("end"));
        jSONObjectCreateCommonJson.put("duration", partnerData.optInt("duration"));
        return jSONObjectCreateCommonJson;
    }

    public final JSONObject getPublicPayload(JSONObject payload) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("session_id", Environment.INSTANCE.getSessionId$Helium_release());
        JSONArray jSONArray = payload.getJSONArray("metrics");
        IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONArray.getJSONObject(((IntIterator) it).nextInt()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            String str = FAILURE_GROUP_KEY;
            if (!zHasNext) {
                jSONObject.put(SUCCESS_GROUP_KEY, createJsonArray(linkedHashMap, SUCCESS_GROUP_KEY, new Function1<JSONObject, JSONObject>() { // from class: com.chartboost.heliumsdk.PartnerInitializationResults$getPublicPayload$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final JSONObject invoke(@NotNull JSONObject it3) {
                        Intrinsics.checkNotNullParameter(it3, "it");
                        return this.this$0.createSuccessJson(it3);
                    }
                }));
                jSONObject.put(IN_PROGRESS_GROUP_KEY, createJsonArray(linkedHashMap, IN_PROGRESS_GROUP_KEY, new Function1<JSONObject, JSONObject>() { // from class: com.chartboost.heliumsdk.PartnerInitializationResults$getPublicPayload$1$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final JSONObject invoke(@NotNull JSONObject it3) {
                        Intrinsics.checkNotNullParameter(it3, "it");
                        return this.this$0.createInProgressJson(it3);
                    }
                }));
                jSONObject.put(SKIPPED_GROUP_KEY, createJsonArray(linkedHashMap, SKIPPED_GROUP_KEY, new Function1<JSONObject, String>() { // from class: com.chartboost.heliumsdk.PartnerInitializationResults$getPublicPayload$1$3
                    @Override // kotlin.jvm.functions.Function1
                    public final String invoke(@NotNull JSONObject it3) {
                        Intrinsics.checkNotNullParameter(it3, "it");
                        return it3.optString("partner");
                    }
                }));
                jSONObject.put(FAILURE_GROUP_KEY, createJsonArray(linkedHashMap, FAILURE_GROUP_KEY, new Function1<JSONObject, JSONObject>() { // from class: com.chartboost.heliumsdk.PartnerInitializationResults$getPublicPayload$1$4
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final JSONObject invoke(@NotNull JSONObject it3) {
                        Intrinsics.checkNotNullParameter(it3, "it");
                        PartnerInitializationResults partnerInitializationResults = this.this$0;
                        Object objOpt = it3.opt("helium_error_code");
                        Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type kotlin.String");
                        return partnerInitializationResults.createFailureJson(it3, (String) objOpt);
                    }
                }));
                return jSONObject;
            }
            Object next = it2.next();
            JSONObject jSONObject2 = (JSONObject) next;
            Object objOpt = jSONObject2.opt(IS_SUCCESS_KEY);
            Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) objOpt).booleanValue()) {
                str = SUCCESS_GROUP_KEY;
            } else if (Intrinsics.areEqual(jSONObject2.opt(HELIUM_ERROR_CODE_KEY), ChartboostMediationError.CM_INITIALIZATION_FAILURE_TIMEOUT.getCode())) {
                str = IN_PROGRESS_GROUP_KEY;
            } else if (Intrinsics.areEqual(jSONObject2.opt(HELIUM_ERROR_CODE_KEY), ChartboostMediationError.CM_INITIALIZATION_SKIPPED.getCode())) {
                str = SKIPPED_GROUP_KEY;
            }
            Object arrayList2 = linkedHashMap.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(str, arrayList2);
            }
            ((List) arrayList2).add(next);
        }
    }

    private final void putAll(JSONArray jSONArray, Collection<? extends Object> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
    }

    public final void unsubscribe(PartnerInitializationResultsObserver observer) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate()), null, null, new C27731(observer, null), 3, null);
    }

    public final void onResultsReceived(@NotNull PartnerInitializationResultsData results) {
        Intrinsics.checkNotNullParameter(results, "results");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate()), null, null, new AnonymousClass1(results, null), 3, null);
    }

    public final void subscribe(@NotNull PartnerInitializationResultsObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate()), null, null, new C27721(observer, null), 3, null);
    }
}
