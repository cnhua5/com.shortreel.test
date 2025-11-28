package com.chartboost.sdk.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import com.chartboost.sdk.impl.v2;
import com.google.android.exoplayer2.C4780O0o0oO0o0o;
import com.google.android.exoplayer2.InterfaceC4862o0oo0o0oo0;
import com.google.android.exoplayer2.offline.C4901oOooooOooo;
import com.google.android.exoplayer2.scheduler.PlatformScheduler;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import com.google.android.exoplayer2.upstream.O000oO000o;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.InterfaceC4961oOooooOooo;
import com.google.android.exoplayer2.upstream.cache.oOoOoOoO;
import com.google.android.exoplayer2.upstream.cache.oOooOoOooO;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.File;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p034O0oOO0oO.C0963oOooooOooo;
import p034O0oOO0oO.oOooOoOooO;
import p109Oo0OOo0O.oOOoooOOoo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a9\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0010\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0010\u0010\u0016\u001aK\u0010\u0010\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u0010\u0010\u001e\u001a\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u001f\u001a\u000f\u0010\u0010\u001a\u00020 H\u0000¢\u0006\u0004\b\u0010\u0010!\u001a#\u0010\u0010\u001a\u00020$2\b\b\u0002\u0010\"\u001a\u00020\u001a2\b\b\u0002\u0010#\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u0010\u0010%\u001a\u0013\u0010\u0010\u001a\u00020'*\u00020&H\u0000¢\u0006\u0004\b\u0010\u0010(\u001a#\u0010\u0010\u001a\u0004\u0018\u00010*2\u0006\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010)\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u0010\u0010+¨\u0006,"}, d2 = {"Landroid/content/Context;", "Ljava/io/File;", "b", "(Landroid/content/Context;)Ljava/io/File;", "c", "Lcom/chartboost/sdk/impl/w4;", "fileCaching", "LO0oOȧO0oOɼȧ/oOooOęoOooOၑę;", "databaseProvider", "Lcom/chartboost/sdk/impl/kb;", "cachePolicy", "Lcom/chartboost/sdk/impl/v2$b;", "evictorCallback", "Lcom/google/android/exoplayer2/upstream/cache/oOoooĚoOoooюĚ;", "evictor", "Lcom/google/android/exoplayer2/upstream/cache/Cache;", "a", "(Lcom/chartboost/sdk/impl/w4;LO0oOȧO0oOɼȧ/oOooOęoOooOၑę;Lcom/chartboost/sdk/impl/kb;Lcom/chartboost/sdk/impl/v2$b;Lcom/google/android/exoplayer2/upstream/cache/oOoooĚoOoooюĚ;)Lcom/google/android/exoplayer2/upstream/cache/Cache;", "cache", "Lcom/google/android/exoplayer2/upstream/O000oŠO000o͗Š;", "httpDataSourceFactory", "Lcom/google/android/exoplayer2/upstream/cache/oOooOęoOooOၑę$oOoOŞoOoO๓Ş;", "(Lcom/google/android/exoplayer2/upstream/cache/Cache;Lcom/google/android/exoplayer2/upstream/O000oŠO000o͗Š;)Lcom/google/android/exoplayer2/upstream/cache/oOooOęoOooOၑę$oOoOŞoOoO๓Ş;", "context", "Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ$oOOooşoOOooವş;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "threadPoolSize", "maxParallelDownloads", "Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;", "(Landroid/content/Context;LO0oOȧO0oOɼȧ/oOooOęoOooOၑę;Lcom/google/android/exoplayer2/upstream/cache/Cache;Lcom/google/android/exoplayer2/upstream/O000oŠO000o͗Š;Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ$oOOooşoOOooವş;II)Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;", "(Landroid/content/Context;)LO0oOȧO0oOɼȧ/oOooOęoOooOၑę;", "", "()V", "minBufferMs", "maxBufferMs", "Lcom/google/android/exoplayer2/o0oo0ǅo0oo0࣪ǅ;", "(II)Lcom/google/android/exoplayer2/o0oo0ǅo0oo0࣪ǅ;", "Lcom/google/android/exoplayer2/upstream/oOooOęoOooOၑę$oOooOęoOooOၑę;", "Lcom/google/android/exoplayer2/source/O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę;", "(Lcom/google/android/exoplayer2/upstream/oOooOęoOooOၑę$oOooOęoOooOၑę;)Lcom/google/android/exoplayer2/source/O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę;", "jobId", "LOo0OɇOo0Oঔɇ/oOOooşoOOooವş;", "(Landroid/content/Context;I)LOo0OɇOo0Oঔɇ/oOOooşoOOooವş;", "ChartboostMonetization-9.8.3_productionRelease"}, k = 2, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDependencyFactories.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DependencyFactories.kt\ncom/chartboost/sdk/internal/video/repository/exoplayer/DependencyFactoriesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
/* loaded from: classes4.dex */
public final class v3 {
    @NotNull
    public static final Cache a(@NotNull w4 fileCaching, @NotNull oOooOoOooO databaseProvider, @NotNull kb cachePolicy, @NotNull v2.b evictorCallback, @NotNull InterfaceC4961oOooooOooo evictor) {
        Intrinsics.checkNotNullParameter(fileCaching, "fileCaching");
        Intrinsics.checkNotNullParameter(databaseProvider, "databaseProvider");
        Intrinsics.checkNotNullParameter(cachePolicy, "cachePolicy");
        Intrinsics.checkNotNullParameter(evictorCallback, "evictorCallback");
        Intrinsics.checkNotNullParameter(evictor, "evictor");
        return new oOoOoOoO(fileCaching.b(), evictor, databaseProvider);
    }

    @NotNull
    public static final File b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        File file = new g5(context.getCacheDir()).h;
        Intrinsics.checkNotNullExpressionValue(file, "FileCacheLocations(cacheDir).precacheDir");
        return file;
    }

    @NotNull
    public static final File c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        File file = new g5(context.getCacheDir()).i;
        Intrinsics.checkNotNullExpressionValue(file, "FileCacheLocations(cacheDir).precacheQueueDir");
        return file;
    }

    public static /* synthetic */ Cache a(w4 w4Var, oOooOoOooO oooooooooo, kb kbVar, v2.b bVar, InterfaceC4961oOooooOooo interfaceC4961oOooooOooo, int i, Object obj) {
        v2.b bVar2;
        if ((i & 16) != 0) {
            bVar2 = bVar;
            interfaceC4961oOooooOooo = new v2(kbVar.getMaxBytes(), bVar2, null, 4, null);
        } else {
            bVar2 = bVar;
        }
        return a(w4Var, oooooooooo, kbVar, bVar2, interfaceC4961oOooooOooo);
    }

    @NotNull
    public static final oOooOoOooO.oOoOoOoO a(@NotNull Cache cache, @NotNull O000oO000o httpDataSourceFactory) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(httpDataSourceFactory, "httpDataSourceFactory");
        oOooOoOooO.oOoOoOoO ooooooooM10098O00ooO00oo = new oOooOoOooO.oOoOoOoO().m10097O000oO000o(cache).m10099O0O0oO0O0o(httpDataSourceFactory).m10098O00ooO00oo(null);
        Intrinsics.checkNotNullExpressionValue(ooooooooM10098O00ooO00oo, "Factory()\n        .setCa…riteDataSinkFactory(null)");
        return ooooooooM10098O00ooO00oo;
    }

    @NotNull
    public static final p034O0oOO0oO.oOooOoOooO a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C0963oOooooOooo(new z4(context, null, null, 0, 14, null));
    }

    @NotNull
    public static final C4901oOooooOooo a(@NotNull Context context, @NotNull p034O0oOO0oO.oOooOoOooO databaseProvider, @NotNull Cache cache, @NotNull O000oO000o httpDataSourceFactory, @NotNull C4901oOooooOooo.oOOoooOOoo listener, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(databaseProvider, "databaseProvider");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(httpDataSourceFactory, "httpDataSourceFactory");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C4901oOooooOooo c4901oOooooOooo = new C4901oOooooOooo(context, databaseProvider, cache, httpDataSourceFactory, Executors.newFixedThreadPool(i));
        c4901oOooooOooo.m9589Oo0OoOo0Oo(i2);
        c4901oOooooOooo.m9593oOOoooOOoo(listener);
        return c4901oOooooOooo;
    }

    public static /* synthetic */ C4901oOooooOooo a(Context context, p034O0oOO0oO.oOooOoOooO oooooooooo, Cache cache, O000oO000o o000oO000o, C4901oOooooOooo.oOOoooOOoo oooooooooo2, int i, int i2, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            i = 2;
        }
        int i4 = i;
        if ((i3 & 64) != 0) {
            i2 = 1;
        }
        return a(context, oooooooooo, cache, o000oO000o, oooooooooo2, i4, i2);
    }

    public static /* synthetic */ InterfaceC4862o0oo0o0oo0 a(int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 500;
        }
        if ((i3 & 2) != 0) {
            i2 = 50000;
        }
        return a(i, i2);
    }

    @SuppressLint({"MissingPermission"})
    @Nullable
    public static final oOOoooOOoo a(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21) {
            return new PlatformScheduler(context, i);
        }
        return null;
    }

    public static /* synthetic */ oOOoooOOoo a(Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        return a(context, i);
    }

    @NotNull
    public static final O0Oo0O0Oo0.oOooOoOooO a(@NotNull InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO interfaceC0276oOooOoOooO) {
        Intrinsics.checkNotNullParameter(interfaceC0276oOooOoOooO, "<this>");
        return new com.google.android.exoplayer2.source.oOOoooOOoo(interfaceC0276oOooOoOooO);
    }

    public static final void a() {
        CookieManager cookieManager = new CookieManager();
        cookieManager.setCookiePolicy(CookiePolicy.ACCEPT_ORIGINAL_SERVER);
        CookieHandler.setDefault(cookieManager);
    }

    @NotNull
    public static final InterfaceC4862o0oo0o0oo0 a(int i, int i2) {
        C4780O0o0oO0o0o c4780O0o0oO0o0oM8308oOooOoOooO = new C4780O0o0oO0o0o.oOooOoOooO().m8309oOooooOooo(i, i2, i, i).m8308oOooOoOooO();
        Intrinsics.checkNotNullExpressionValue(c4780O0o0oO0o0oM8308oOooOoOooO, "Builder()\n        .setBu…fferMs,\n        ).build()");
        return c4780O0o0oO0o0oM8308oOooOoOooO;
    }
}
