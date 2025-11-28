package com.bytedance.bdtracker;

import android.content.Context;
import android.os.Looper;
import com.bytedance.applog.aggregation.IAggregation;
import com.bytedance.applog.aggregation.IAggregationFlushCallback;
import com.bytedance.applog.aggregation.IMetricsTracker;
import com.bytedance.applog.aggregation.MetricsSQLiteCache;
import com.ss.texturerender.TextureRenderKeys;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import p186o00o0o00o0.O0O0oO0O0o;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ \u0010\u0015\u001a\u00020\u00162\u0018\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0004\u0012\u00020\u00160\u0018J\u000e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dR\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR'\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/bytedance/applog/monitor/MetricsTrackerHelper;", "", "looper", "Landroid/os/Looper;", com.thinkup.expressad.videocommon.oo.m.ooo, "", "context", "Landroid/content/Context;", "(Landroid/os/Looper;Ljava/lang/String;Landroid/content/Context;)V", "aggregation", "Lcom/bytedance/applog/aggregation/IAggregation;", "getAggregation", "()Lcom/bytedance/applog/aggregation/IAggregation;", "aggregation$delegate", "Lkotlin/Lazy;", "trackMap", "", "Lcom/bytedance/applog/aggregation/IMetricsTracker;", "getTrackMap", "()Ljava/util/Map;", "trackMap$delegate", "flush", "", TextureRenderKeys.KEY_IS_CALLBACK, "Lkotlin/Function1;", "", "Lcom/bytedance/applog/aggregation/Metrics;", "metricsTracker", "data", "Lcom/bytedance/applog/monitor/model/BaseTrace;", "agent_liteGlobalRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes3.dex */
public final class m2 {

    /* renamed from: oOoOŞoOoO๓Ş */
    public static final /* synthetic */ KProperty[] f8223oOoOoOoO = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(m2.class), "aggregation", "getAggregation()Lcom/bytedance/applog/aggregation/IAggregation;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(m2.class), "trackMap", "getTrackMap()Ljava/util/Map;"))};

    /* renamed from: oOooOęoOooOၑę */
    public final Lazy f8224oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final Lazy f8225oOooooOooo = LazyKt.lazy(oOoOoOoO.f8226oOOoooOOoo);

    /* renamed from: com.bytedance.bdtracker.m2$oOoOŞoOoO๓Ş */
    public static final class oOoOoOoO extends Lambda implements Function0 {

        /* renamed from: oOOooşoOOooವş */
        public static final oOoOoOoO f8226oOOoooOOoo = new oOoOoOoO();

        public oOoOoOoO() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return new LinkedHashMap();
        }
    }

    /* renamed from: com.bytedance.bdtracker.m2$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends Lambda implements Function0 {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ Looper c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public oOooOoOooO(String str, Context context, Looper looper) {
            super(0);
            this.a = str;
            this.b = context;
            this.c = looper;
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("applog-aggregation-");
            sbM16348oOooooOooo.append(this.a);
            return IAggregation.INSTANCE.newInstance(new MetricsSQLiteCache(this.b, sbM16348oOooooOooo.toString()), this.c);
        }
    }

    /* renamed from: com.bytedance.bdtracker.m2$oOoooĚoOoooюĚ */
    public static final class C2760oOooooOooo implements IAggregationFlushCallback {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ Function1 f8227oOooOoOooO;

        public C2760oOooooOooo(Function1 function1) {
            this.f8227oOooOoOooO = function1;
        }

        @Override // com.bytedance.applog.aggregation.IAggregationFlushCallback
        public void onFinish(List list) {
            this.f8227oOooOoOooO.invoke(list);
        }
    }

    public m2(Looper looper, String str, Context context) {
        this.f8224oOooOoOooO = LazyKt.lazy(new oOooOoOooO(str, context, looper));
    }

    /* renamed from: oOooOęoOooOၑę */
    public final IMetricsTracker m6932oOooOoOooO(t2 t2Var) {
        Lazy lazy = this.f8225oOooooOooo;
        KProperty[] kPropertyArr = f8223oOoOoOoO;
        KProperty kProperty = kPropertyArr[1];
        IMetricsTracker iMetricsTracker = (IMetricsTracker) ((Map) lazy.getValue()).get(Intrinsics.stringPlus(Reflection.getOrCreateKotlinClass(t2Var.getClass()).getSimpleName(), t2Var.a()));
        if (iMetricsTracker != null) {
            return iMetricsTracker;
        }
        Lazy lazy2 = this.f8224oOooOoOooO;
        KProperty kProperty2 = kPropertyArr[0];
        IAggregation iAggregation = (IAggregation) lazy2.getValue();
        String simpleName = t2Var.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "data::class.java.simpleName");
        IMetricsTracker iMetricsTrackerNewMetricsTracker = iAggregation.newMetricsTracker(simpleName, t2Var.c(), t2Var.a(), t2Var.f());
        Lazy lazy3 = this.f8225oOooooOooo;
        KProperty kProperty3 = kPropertyArr[1];
        ((Map) lazy3.getValue()).put(Intrinsics.stringPlus(Reflection.getOrCreateKotlinClass(t2Var.getClass()).getSimpleName(), t2Var.a()), iMetricsTrackerNewMetricsTracker);
        return iMetricsTrackerNewMetricsTracker;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final void m6933oOooooOooo(Function1 function1) {
        Lazy lazy = this.f8224oOooOoOooO;
        KProperty kProperty = f8223oOoOoOoO[0];
        ((IAggregation) lazy.getValue()).flush(new C2760oOooooOooo(function1));
    }
}
