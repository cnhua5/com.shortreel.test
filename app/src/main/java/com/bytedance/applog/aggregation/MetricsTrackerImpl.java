package com.bytedance.applog.aggregation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ$\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0002J$\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u0002J\u001c\u0010#\u001a\u00020$2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006%"}, d2 = {"Lcom/bytedance/applog/aggregation/MetricsTrackerImpl;", "Lcom/bytedance/applog/aggregation/IMetricsTracker;", "metricsName", "", "types", "", "dimensions", "", "interval", "", "cache", "Lcom/bytedance/applog/aggregation/IMetricsCache;", "worker", "Lcom/bytedance/applog/aggregation/IWorker;", "(Ljava/lang/String;ILjava/util/List;Ljava/util/List;Lcom/bytedance/applog/aggregation/IMetricsCache;Lcom/bytedance/applog/aggregation/IWorker;)V", "getCache", "()Lcom/bytedance/applog/aggregation/IMetricsCache;", "getDimensions", "()Ljava/util/List;", "getInterval", "getMetricsName", "()Ljava/lang/String;", "getTypes", "()I", "getWorker", "()Lcom/bytedance/applog/aggregation/IWorker;", "calculateMetricsInterval", "value", "", "getOrCreateMetrics", "Lcom/bytedance/applog/aggregation/Metrics;", "groupId", "params", "Lorg/json/JSONObject;", "metricsInterval", "track", "", "aggregation_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes3.dex */
public final class MetricsTrackerImpl implements IMetricsTracker {

    @NotNull
    private final IMetricsCache cache;

    @Nullable
    private final List<String> dimensions;

    @Nullable
    private final List<Number> interval;

    @NotNull
    private final String metricsName;
    private final int types;

    @NotNull
    private final IWorker worker;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.applog.aggregation.MetricsTrackerImpl$track$1 */
    public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        final /* synthetic */ JSONObject $params;
        final /* synthetic */ Object $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Object obj, JSONObject jSONObject) {
            super(0);
            obj = obj;
            jSONObject = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke */
        public final void invoke2() {
            String strJoinToString$default;
            MetricsTrackerImpl metricsTrackerImpl = MetricsTrackerImpl.this;
            String strCalculateMetricsInterval = metricsTrackerImpl.calculateMetricsInterval(obj, metricsTrackerImpl.getInterval());
            List<String> dimensions = MetricsTrackerImpl.this.getDimensions();
            if (dimensions != null) {
                List<String> list = dimensions;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (String str : list) {
                    JSONObject jSONObject = jSONObject;
                    arrayList.add(jSONObject != null ? jSONObject.opt(str) : null);
                }
                strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "-", null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            String str2 = MetricsTrackerImpl.this.getMetricsName() + '|' + MetricsTrackerImpl.this.getTypes() + '|' + strCalculateMetricsInterval + '|' + strJoinToString$default;
            Metrics metrics = MetricsTrackerImpl.this.getCache().get(str2);
            boolean z = metrics == null;
            if (metrics == null) {
                String metricsName = MetricsTrackerImpl.this.getMetricsName();
                int types = MetricsTrackerImpl.this.getTypes();
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject2 = jSONObject;
                metrics = new Metrics(metricsName, str2, types, jCurrentTimeMillis, jSONObject2 != null ? UtilsKt.copy(jSONObject2) : null, strCalculateMetricsInterval);
            }
            metrics.append(obj);
            if (z) {
                MetricsTrackerImpl.this.getCache().insert(str2, metrics);
            } else {
                MetricsTrackerImpl.this.getCache().update(str2, metrics);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MetricsTrackerImpl(@NotNull String str, int i, @Nullable List<String> list, @Nullable List<? extends Number> list2, @NotNull IMetricsCache iMetricsCache, @NotNull IWorker iWorker) {
        this.metricsName = str;
        this.types = i;
        this.dimensions = list;
        this.interval = list2;
        this.cache = iMetricsCache;
        this.worker = iWorker;
    }

    public final String calculateMetricsInterval(Object value, List<? extends Number> interval) {
        String str;
        if ((this.types & 16) <= 0 || interval == null || !(!interval.isEmpty()) || !(value instanceof Number)) {
            return null;
        }
        double dDoubleValue = ((Number) value).doubleValue();
        Iterator<? extends Number> it = interval.iterator();
        String str2 = "";
        while (true) {
            if (!it.hasNext()) {
                str = "+";
                break;
            }
            double dDoubleValue2 = it.next().doubleValue();
            if (dDoubleValue < dDoubleValue2) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                str = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue2)}, 1));
                Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
                break;
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str2 = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue2)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
        }
        return '(' + str2 + AbstractJsonLexerKt.COMMA + str + ')';
    }

    private final Metrics getOrCreateMetrics(String groupId, JSONObject params, String metricsInterval) {
        Metrics metrics = this.cache.get(groupId);
        if (metrics == null) {
            return new Metrics(this.metricsName, groupId, this.types, System.currentTimeMillis(), params != null ? UtilsKt.copy(params) : null, metricsInterval);
        }
        return metrics;
    }

    @NotNull
    public final IMetricsCache getCache() {
        return this.cache;
    }

    @Nullable
    public final List<String> getDimensions() {
        return this.dimensions;
    }

    @Nullable
    public final List<Number> getInterval() {
        return this.interval;
    }

    @NotNull
    public final String getMetricsName() {
        return this.metricsName;
    }

    public final int getTypes() {
        return this.types;
    }

    @NotNull
    public final IWorker getWorker() {
        return this.worker;
    }

    @Override // com.bytedance.applog.aggregation.IMetricsTracker
    public void track(@Nullable Object value, @Nullable JSONObject params) {
        this.worker.post(new Function0<Unit>() { // from class: com.bytedance.applog.aggregation.MetricsTrackerImpl.track.1
            final /* synthetic */ JSONObject $params;
            final /* synthetic */ Object $value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Object value2, JSONObject params2) {
                super(0);
                obj = value2;
                jSONObject = params2;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke */
            public final void invoke2() {
                String strJoinToString$default;
                MetricsTrackerImpl metricsTrackerImpl = MetricsTrackerImpl.this;
                String strCalculateMetricsInterval = metricsTrackerImpl.calculateMetricsInterval(obj, metricsTrackerImpl.getInterval());
                List<String> dimensions = MetricsTrackerImpl.this.getDimensions();
                if (dimensions != null) {
                    List<String> list = dimensions;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (String str : list) {
                        JSONObject jSONObject = jSONObject;
                        arrayList.add(jSONObject != null ? jSONObject.opt(str) : null);
                    }
                    strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "-", null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default = null;
                }
                String str2 = MetricsTrackerImpl.this.getMetricsName() + '|' + MetricsTrackerImpl.this.getTypes() + '|' + strCalculateMetricsInterval + '|' + strJoinToString$default;
                Metrics metrics = MetricsTrackerImpl.this.getCache().get(str2);
                boolean z = metrics == null;
                if (metrics == null) {
                    String metricsName = MetricsTrackerImpl.this.getMetricsName();
                    int types = MetricsTrackerImpl.this.getTypes();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject2 = jSONObject;
                    metrics = new Metrics(metricsName, str2, types, jCurrentTimeMillis, jSONObject2 != null ? UtilsKt.copy(jSONObject2) : null, strCalculateMetricsInterval);
                }
                metrics.append(obj);
                if (z) {
                    MetricsTrackerImpl.this.getCache().insert(str2, metrics);
                } else {
                    MetricsTrackerImpl.this.getCache().update(str2, metrics);
                }
            }
        });
    }
}
