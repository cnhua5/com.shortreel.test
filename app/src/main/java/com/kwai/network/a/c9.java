package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import androidx.media3.database.ExoDatabaseProvider;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.CacheWriter;
import androidx.media3.datasource.cache.ContentMetadata;
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor;
import androidx.media3.datasource.cache.SimpleCache;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0004J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0004H\u0007J\u001a\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/kwai/network/library/cache/ExoMediaPlayerCache;", "", "()V", "TAG", "", "simpleCache", "Landroidx/media3/datasource/cache/SimpleCache;", "threadHashMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Thread;", "cacheVideo", "", "cacheDataSource", "Landroidx/media3/datasource/cache/CacheDataSource;", "dataSpec", "Landroidx/media3/datasource/DataSpec;", "cancelPreload", "", "url", "getSimpleCache", "context", "Landroid/content/Context;", "isDataCached", "preCacheVideo", "videoUrl", "adVideo_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class c9 {

    @SuppressLint({"UnsafeOptInUsageError"})
    public static volatile SimpleCache a;

    @NotNull
    public static final c9 c = new c9();
    public static final ConcurrentHashMap<String, Thread> b = new ConcurrentHashMap<>();

    public static final class a implements Runnable {
        public final /* synthetic */ CacheDataSource a;
        public final /* synthetic */ String b;
        public final /* synthetic */ DataSpec c;
        public final /* synthetic */ Context d;

        public a(CacheDataSource cacheDataSource, DefaultDataSource.Factory factory, String str, DataSpec dataSpec, Context context) {
            this.a = cacheDataSource;
            this.b = str;
            this.c = dataSpec;
            this.d = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            nd.d("ExoMediaPlayerCache", "执行预加载方法 " + this.b);
            c9 c9Var = c9.c;
            c9Var.a(this.a, this.c);
            nd.d("ExoMediaPlayerCache", "预加载方法执行结束 此次是否成功 " + c9Var.a(this.d, this.b) + ' ' + this.b + "  ");
        }
    }

    @JvmStatic
    @SuppressLint({"UnsafeOptInUsageError"})
    @Nullable
    public static final SimpleCache a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (a == null) {
            synchronized (c9.class) {
                try {
                    LeastRecentlyUsedCacheEvictor leastRecentlyUsedCacheEvictor = new LeastRecentlyUsedCacheEvictor(104857600);
                    if (a == null) {
                        a = new SimpleCache(f.b(context), leastRecentlyUsedCacheEvictor, new ExoDatabaseProvider(context.getApplicationContext()));
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    @SuppressLint({"UnsafeOptInUsageError"})
    public final void b(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!sr.a() || str == null || StringsKt.isBlank(str)) {
            return;
        }
        DataSpec dataSpec = new DataSpec(Uri.parse(str));
        DefaultHttpDataSource.Factory allowCrossProtocolRedirects = new DefaultHttpDataSource.Factory().setAllowCrossProtocolRedirects(true);
        Intrinsics.checkNotNullExpressionValue(allowCrossProtocolRedirects, "DefaultHttpDataSource.Fa…ssProtocolRedirects(true)");
        DefaultDataSource.Factory factory = new DefaultDataSource.Factory(context, allowCrossProtocolRedirects);
        SimpleCache simpleCacheA = a(context);
        if (simpleCacheA != null) {
            CacheDataSource cacheDataSourceCreateDataSource = new CacheDataSource.Factory().setCache(simpleCacheA).setUpstreamDataSourceFactory(factory).createDataSource();
            Intrinsics.checkNotNullExpressionValue(cacheDataSourceCreateDataSource, "CacheDataSource.Factory(…      .createDataSource()");
            Thread thread = new Thread(new a(cacheDataSourceCreateDataSource, factory, str, dataSpec, context));
            b.put(str, thread);
            thread.start();
        }
    }

    @SuppressLint({"UnsafeOptInUsageError"})
    public final void a(CacheDataSource cacheDataSource, DataSpec dataSpec) {
        Object objM14000constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            new CacheWriter(cacheDataSource, dataSpec, null, null).cache();
            objM14000constructorimpl = Result.m14000constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(objM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            nd.a("ExoMediaPlayerCache", "预加载有问题" + ExceptionsKt.stackTraceToString(thM14003exceptionOrNullimpl));
            thM14003exceptionOrNullimpl.printStackTrace();
        }
    }

    @SuppressLint({"UnsafeOptInUsageError"})
    public final boolean a(@NotNull Context context, @NotNull String url) {
        String str;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!sr.a()) {
            return false;
        }
        SimpleCache simpleCacheA = a(context);
        Intrinsics.checkNotNull(simpleCacheA);
        Set<String> keys = simpleCacheA.getKeys();
        Intrinsics.checkNotNullExpressionValue(keys, "getSimpleCache(context)!!.keys");
        if (keys.contains(url)) {
            SimpleCache simpleCacheA2 = a(context);
            if (simpleCacheA2 != null) {
                str = url;
                lValueOf = Long.valueOf(simpleCacheA2.getCachedBytes(str, 0L, -1L));
            } else {
                str = url;
                lValueOf = null;
            }
            SimpleCache simpleCacheA3 = a(context);
            long contentLength = simpleCacheA3 != null ? ContentMetadata.getContentLength(simpleCacheA3.getContentMetadata(str)) : -1L;
            if ((lValueOf == null || lValueOf.longValue() != 0) && ((lValueOf == null || lValueOf.longValue() != -1) && contentLength != 0 && contentLength != -1 && lValueOf != null && lValueOf.longValue() == contentLength)) {
                return true;
            }
        }
        return false;
    }
}
