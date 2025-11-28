package com.chartboost.sdk.impl;

import com.chartboost.sdk.impl.v2;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.InterfaceC4961oOooooOooo;
import java.util.Comparator;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p121Oo0oOo0o.O000oO000o;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0000\u0018\u00002\u00020\u0001:\u0001&B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ'\u0010 \u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0002H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R!\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b#\u0010,R\u0016\u0010/\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010%¨\u00060"}, d2 = {"Lcom/chartboost/sdk/impl/v2;", "Lcom/google/android/exoplayer2/upstream/cache/oOoooĚoOoooюĚ;", "", "maxBytes", "Lcom/chartboost/sdk/impl/v2$b;", "evictUrlCallback", "Lkotlin/Function0;", "Ljava/util/TreeSet;", "LOo0oɚOo0oϨɚ/O000oŠO000o͗Š;", "treeSetFactory", "<init>", "(JLcom/chartboost/sdk/impl/v2$b;Lkotlin/jvm/functions/Function0;)V", "", "requiresCacheSpanTouches", "()Z", "", "onCacheInitialized", "()V", "Lcom/google/android/exoplayer2/upstream/cache/Cache;", "cache", "", "key", com.thinkup.expressad.foundation.on.on.o.m.nom, "length", "onStartFile", "(Lcom/google/android/exoplayer2/upstream/cache/Cache;Ljava/lang/String;JJ)V", "span", "onSpanAdded", "(Lcom/google/android/exoplayer2/upstream/cache/Cache;LOo0oɚOo0oϨɚ/O000oŠO000o͗Š;)V", "onSpanRemoved", "oldSpan", "newSpan", "onSpanTouched", "(Lcom/google/android/exoplayer2/upstream/cache/Cache;LOo0oɚOo0oϨɚ/O000oŠO000o͗Š;LOo0oɚOo0oϨɚ/O000oŠO000o͗Š;)V", "requiredSpace", "a", "(Lcom/google/android/exoplayer2/upstream/cache/Cache;J)V", "J", "b", "Lcom/chartboost/sdk/impl/v2$b;", "c", "Lkotlin/jvm/functions/Function0;", "d", "Lkotlin/Lazy;", "()Ljava/util/TreeSet;", "leastRecentlyUsed", "e", "currentSize", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class v2 implements InterfaceC4961oOooooOooo {

    /* renamed from: a, reason: from kotlin metadata */
    public final long maxBytes;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final b evictUrlCallback;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<TreeSet<O000oO000o>> treeSetFactory;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy leastRecentlyUsed;

    /* renamed from: e, reason: from kotlin metadata */
    public long currentSize;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/chartboost/sdk/impl/v2$b;", "", "", "url", "", "c", "(Ljava/lang/String;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
    public interface b {
        void c(@NotNull String url);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/TreeSet;", "LOo0oɚOo0oϨɚ/O000oŠO000o͗Š;", "a", "()Ljava/util/TreeSet;"}, k = 3, mv = {1, 8, 0})
    public static final class c extends Lambda implements Function0<TreeSet<O000oO000o>> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a */
        public final TreeSet<O000oO000o> invoke() {
            return (TreeSet) v2.this.treeSetFactory.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v2(long j, @NotNull b evictUrlCallback, @NotNull Function0<? extends TreeSet<O000oO000o>> treeSetFactory) {
        Intrinsics.checkNotNullParameter(evictUrlCallback, "evictUrlCallback");
        Intrinsics.checkNotNullParameter(treeSetFactory, "treeSetFactory");
        this.maxBytes = j;
        this.evictUrlCallback = evictUrlCallback;
        this.treeSetFactory = treeSetFactory;
        this.leastRecentlyUsed = LazyKt.lazy(new c());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.InterfaceC4961oOooooOooo
    public void onCacheInitialized() {
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.oOooOoOooO
    public void onSpanAdded(@NotNull Cache cache, @NotNull O000oO000o span) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(span, "span");
        a().add(span);
        this.currentSize += span.f3330O00ooO00oo;
        a(cache, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.oOooOoOooO
    public void onSpanRemoved(@NotNull Cache cache, @NotNull O000oO000o span) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(span, "span");
        a().remove(span);
        this.currentSize -= span.f3330O00ooO00oo;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.oOooOoOooO
    public void onSpanTouched(@NotNull Cache cache, @NotNull O000oO000o oldSpan, @NotNull O000oO000o newSpan) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(oldSpan, "oldSpan");
        Intrinsics.checkNotNullParameter(newSpan, "newSpan");
        onSpanRemoved(cache, oldSpan);
        onSpanAdded(cache, newSpan);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.InterfaceC4961oOooooOooo
    public void onStartFile(@NotNull Cache cache, @NotNull String key, long j, long length) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(key, "key");
        if (length != -1) {
            a(cache, length);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.InterfaceC4961oOooooOooo
    public boolean requiresCacheSpanTouches() {
        return true;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/TreeSet;", "LOo0oɚOo0oϨɚ/O000oŠO000o͗Š;", "a", "()Ljava/util/TreeSet;"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function0<TreeSet<O000oO000o>> {
        public static final a b = new a();

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* renamed from: com.chartboost.sdk.impl.v2$a$a */
        public /* synthetic */ class C0250a extends FunctionReferenceImpl implements Function2<O000oO000o, O000oO000o, Integer> {
            public static final C0250a b = new C0250a();

            public C0250a() {
                super(2, w2.class, "compare", "compare(Lcom/google/android/exoplayer2/upstream/cache/CacheSpan;Lcom/google/android/exoplayer2/upstream/cache/CacheSpan;)I", 1);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            /* renamed from: a */
            public final Integer invoke(@NotNull O000oO000o p0, @NotNull O000oO000o p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Integer.valueOf(w2.b(p0, p1));
            }
        }

        public a() {
            super(0);
        }

        public static final int a(Function2 tmp0, Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
            return ((Number) tmp0.invoke(obj, obj2)).intValue();
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a */
        public final TreeSet<O000oO000o> invoke() {
            final C0250a c0250a = C0250a.b;
            return new TreeSet<>(new Comparator() { // from class: o0OoOƺo0OoOပƺ.O0ooŵO0ooॷŵ
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return v2.a.a(c0250a, obj, obj2);
                }
            });
        }
    }

    public final void a(Cache cache, long requiredSpace) {
        while (this.currentSize + requiredSpace > this.maxBytes && !a().isEmpty()) {
            O000oO000o o000oO000oFirst = a().first();
            b7.a("evictCache() - " + o000oO000oFirst.f3334oOOoooOOoo, (Throwable) null, 2, (Object) null);
            cache.mo10059oOooooOooo(o000oO000oFirst);
            b bVar = this.evictUrlCallback;
            String str = o000oO000oFirst.f3334oOOoooOOoo;
            Intrinsics.checkNotNullExpressionValue(str, "cacheSpanToEvict.key");
            bVar.c(str);
        }
    }

    public /* synthetic */ v2(long j, b bVar, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, bVar, (i & 4) != 0 ? a.b : function0);
    }

    public final TreeSet<O000oO000o> a() {
        return (TreeSet) this.leastRecentlyUsed.getValue();
    }
}
