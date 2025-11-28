package com.chartboost.sdk.impl;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.chartboost.sdk.impl.v2;
import com.google.android.exoplayer2.offline.C4901oOooooOooo;
import com.google.android.exoplayer2.upstream.O000oO000o;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.InterfaceC4961oOooooOooo;
import com.google.android.exoplayer2.upstream.cache.oOooOoOooO;
import com.google.android.exoplayer2.upstream.oOoOoOoO;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p034O0oOO0oO.oOooOoOooO;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0080\b\u0018\u00002\u00020\u0001Bý\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b\u0012*\b\u0002\u0010\u000f\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nj\u0002`\u000e\u0012\u001e\b\u0002\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u0002`\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u00120\b\u0002\u0010\u001b\u001a*\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017j\u0002`\u001a\u0012\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0018\b\u0002\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020 0\u0006j\u0002`!¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R'\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b8\u0006¢\u0006\f\n\u0004\b1\u00107\u001a\u0004\b8\u00109R9\u0010\u000f\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nj\u0002`\u000e8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b3\u0010<R-\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u0002`\u00138\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b/\u0010?R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR?\u0010\u001b\u001a*\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017j\u0002`\u001a8\u0006¢\u0006\f\n\u0004\b8\u0010D\u001a\u0004\b=\u0010ER#\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\bB\u00107\u001a\u0004\b:\u00109R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bF\u0010HR'\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020 0\u0006j\u0002`!8\u0006¢\u0006\f\n\u0004\b5\u00107\u001a\u0004\b@\u00109¨\u0006I"}, d2 = {"Lcom/chartboost/sdk/impl/t4;", "", "Landroid/content/Context;", "context", "Lcom/chartboost/sdk/impl/kb;", "videoCachePolicy", "Lkotlin/Function1;", "Lcom/chartboost/sdk/impl/w4;", "Lcom/chartboost/sdk/internal/video/repository/exoplayer/FileCachingFactory;", "fileCachingFactory", "Lkotlin/Function4;", "LO0oOȧO0oOɼȧ/oOooOęoOooOၑę;", "Lcom/chartboost/sdk/impl/v2$b;", "Lcom/google/android/exoplayer2/upstream/cache/Cache;", "Lcom/chartboost/sdk/internal/video/repository/exoplayer/CacheFactory;", "cacheFactory", "Lkotlin/Function2;", "Lcom/google/android/exoplayer2/upstream/O000oŠO000o͗Š;", "Lcom/google/android/exoplayer2/upstream/cache/oOooOęoOooOၑę$oOoOŞoOoO๓Ş;", "Lcom/chartboost/sdk/internal/video/repository/exoplayer/CacheDataSourceFactoryFactory;", "cacheDataSourceFactoryFactory", "Lcom/google/android/exoplayer2/upstream/oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ;", "httpDataSourceFactory", "Lkotlin/Function5;", "Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ$oOOooşoOOooವş;", "Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;", "Lcom/chartboost/sdk/internal/video/repository/exoplayer/DownloadManagerFactory;", "downloadManagerFactory", "databaseProviderFactory", "Lkotlin/Function0;", "", "setCookieHandler", "Lcom/chartboost/sdk/impl/e5;", "Lcom/chartboost/sdk/internal/video/repository/exoplayer/FakePrecacheFilesManagerFactory;", "fakePrecacheFilesManagerFactory", "<init>", "(Landroid/content/Context;Lcom/chartboost/sdk/impl/kb;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function2;Lcom/google/android/exoplayer2/upstream/oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "b", "Lcom/chartboost/sdk/impl/kb;", "j", "()Lcom/chartboost/sdk/impl/kb;", "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "d", "Lkotlin/jvm/functions/Function4;", "()Lkotlin/jvm/functions/Function4;", "e", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "f", "Lcom/google/android/exoplayer2/upstream/oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/google/android/exoplayer2/upstream/oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ;", "Lkotlin/jvm/functions/Function5;", "()Lkotlin/jvm/functions/Function5;", "i", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.t4, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class ExoPlayerDownloadManagerDependencies {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final kb videoCachePolicy;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Context, w4> fileCachingFactory;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function4<w4, kb, oOooOoOooO, v2.b, Cache> cacheFactory;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<Cache, O000oO000o, oOooOoOooO.oOoOoOoO> cacheDataSourceFactoryFactory;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final oOoOoOoO.C4962oOooooOooo httpDataSourceFactory;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function5<Context, p034O0oOO0oO.oOooOoOooO, Cache, O000oO000o, C4901oOooooOooo.oOOoooOOoo, C4901oOooooOooo> downloadManagerFactory;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Context, p034O0oOO0oO.oOooOoOooO> databaseProviderFactory;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> setCookieHandler;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<w4, e5> fakePrecacheFilesManagerFactory;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/Context;", "c", "Lcom/chartboost/sdk/impl/x4;", "a", "(Landroid/content/Context;)Lcom/chartboost/sdk/impl/x4;"}, k = 3, mv = {1, 8, 0})
    /* renamed from: com.chartboost.sdk.impl.t4$a */
    public static final class a extends Lambda implements Function1<Context, x4> {
        public static final a b = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x4 invoke(@NotNull Context c) {
            Intrinsics.checkNotNullParameter(c, "c");
            return new x4(c, null, null, null, 14, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lcom/chartboost/sdk/impl/w4;", "fc", "Lcom/chartboost/sdk/impl/kb;", "vcp", "LO0oOȧO0oOɼȧ/oOooOęoOooOၑę;", com.kuaishou.weapon.p0.t.q, "Lcom/chartboost/sdk/impl/v2$b;", "c", "Lcom/google/android/exoplayer2/upstream/cache/Cache;", "a", "(Lcom/chartboost/sdk/impl/w4;Lcom/chartboost/sdk/impl/kb;LO0oOȧO0oOɼȧ/oOooOęoOooOၑę;Lcom/chartboost/sdk/impl/v2$b;)Lcom/google/android/exoplayer2/upstream/cache/Cache;"}, k = 3, mv = {1, 8, 0})
    /* renamed from: com.chartboost.sdk.impl.t4$b */
    public static final class b extends Lambda implements Function4<w4, kb, p034O0oOO0oO.oOooOoOooO, v2.b, Cache> {
        public static final b b = new b();

        public b() {
            super(4);
        }

        @Override // kotlin.jvm.functions.Function4
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Cache invoke(@NotNull w4 fc, @NotNull kb vcp, @NotNull p034O0oOO0oO.oOooOoOooO dp, @NotNull v2.b c) {
            Intrinsics.checkNotNullParameter(fc, "fc");
            Intrinsics.checkNotNullParameter(vcp, "vcp");
            Intrinsics.checkNotNullParameter(dp, "dp");
            Intrinsics.checkNotNullParameter(c, "c");
            return v3.a(fc, dp, vcp, c, (InterfaceC4961oOooooOooo) null, 16, (Object) null);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.chartboost.sdk.impl.t4$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<Cache, O000oO000o, oOooOoOooO.oOoOoOoO> {
        public static final c b = new c();

        public c() {
            super(2, v3.class, "cacheDataSourceFactory", "cacheDataSourceFactory(Lcom/google/android/exoplayer2/upstream/cache/Cache;Lcom/google/android/exoplayer2/upstream/HttpDataSource$Factory;)Lcom/google/android/exoplayer2/upstream/cache/CacheDataSource$Factory;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final oOooOoOooO.oOoOoOoO invoke(@NotNull Cache p0, @NotNull O000oO000o p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            return v3.a(p0, p1);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\n¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroid/content/Context;", "c", "LO0oOȧO0oOɼȧ/oOooOęoOooOၑę;", com.kuaishou.weapon.p0.t.q, "Lcom/google/android/exoplayer2/upstream/cache/Cache;", DownloadCommon.DOWNLOAD_REPORT_CANCEL, "Lcom/google/android/exoplayer2/upstream/O000oŠO000o͗Š;", "hf", "Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ$oOOooşoOOooವş;", "l", "Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;", "a", "(Landroid/content/Context;LO0oOȧO0oOɼȧ/oOooOęoOooOၑę;Lcom/google/android/exoplayer2/upstream/cache/Cache;Lcom/google/android/exoplayer2/upstream/O000oŠO000o͗Š;Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ$oOOooşoOOooವş;)Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;"}, k = 3, mv = {1, 8, 0})
    /* renamed from: com.chartboost.sdk.impl.t4$d */
    public static final class d extends Lambda implements Function5<Context, p034O0oOO0oO.oOooOoOooO, Cache, O000oO000o, C4901oOooooOooo.oOOoooOOoo, C4901oOooooOooo> {
        public static final d b = new d();

        public d() {
            super(5);
        }

        @Override // kotlin.jvm.functions.Function5
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C4901oOooooOooo invoke(@NotNull Context c, @NotNull p034O0oOO0oO.oOooOoOooO dp, @NotNull Cache ca, @NotNull O000oO000o hf, @NotNull C4901oOooooOooo.oOOoooOOoo l) {
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(dp, "dp");
            Intrinsics.checkNotNullParameter(ca, "ca");
            Intrinsics.checkNotNullParameter(hf, "hf");
            Intrinsics.checkNotNullParameter(l, "l");
            return v3.a(c, dp, ca, hf, l, 0, 0, 96, null);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.chartboost.sdk.impl.t4$e */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<Context, p034O0oOO0oO.oOooOoOooO> {
        public static final e b = new e();

        public e() {
            super(1, v3.class, "databaseProvider", "databaseProvider(Landroid/content/Context;)Lcom/google/android/exoplayer2/database/DatabaseProvider;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p034O0oOO0oO.oOooOoOooO invoke(@NotNull Context p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return v3.a(p0);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.chartboost.sdk.impl.t4$f */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {
        public static final f b = new f();

        public f() {
            super(0, v3.class, "setCookieHandler", "setCookieHandler()V", 1);
        }

        public final void a() {
            v3.a();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/chartboost/sdk/impl/w4;", "fc", "Lcom/chartboost/sdk/impl/e5;", "a", "(Lcom/chartboost/sdk/impl/w4;)Lcom/chartboost/sdk/impl/e5;"}, k = 3, mv = {1, 8, 0})
    /* renamed from: com.chartboost.sdk.impl.t4$g */
    public static final class g extends Lambda implements Function1<w4, e5> {
        public static final g b = new g();

        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e5 invoke(@NotNull w4 fc) {
            Intrinsics.checkNotNullParameter(fc, "fc");
            return new e5(fc);
        }
    }

    public ExoPlayerDownloadManagerDependencies() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    @NotNull
    public final Function2<Cache, O000oO000o, oOooOoOooO.oOoOoOoO> a() {
        return this.cacheDataSourceFactoryFactory;
    }

    @NotNull
    public final Function4<w4, kb, p034O0oOO0oO.oOooOoOooO, v2.b, Cache> b() {
        return this.cacheFactory;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final Function1<Context, p034O0oOO0oO.oOooOoOooO> d() {
        return this.databaseProviderFactory;
    }

    @NotNull
    public final Function5<Context, p034O0oOO0oO.oOooOoOooO, Cache, O000oO000o, C4901oOooooOooo.oOOoooOOoo, C4901oOooooOooo> e() {
        return this.downloadManagerFactory;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExoPlayerDownloadManagerDependencies)) {
            return false;
        }
        ExoPlayerDownloadManagerDependencies exoPlayerDownloadManagerDependencies = (ExoPlayerDownloadManagerDependencies) other;
        return Intrinsics.areEqual(this.context, exoPlayerDownloadManagerDependencies.context) && Intrinsics.areEqual(this.videoCachePolicy, exoPlayerDownloadManagerDependencies.videoCachePolicy) && Intrinsics.areEqual(this.fileCachingFactory, exoPlayerDownloadManagerDependencies.fileCachingFactory) && Intrinsics.areEqual(this.cacheFactory, exoPlayerDownloadManagerDependencies.cacheFactory) && Intrinsics.areEqual(this.cacheDataSourceFactoryFactory, exoPlayerDownloadManagerDependencies.cacheDataSourceFactoryFactory) && Intrinsics.areEqual(this.httpDataSourceFactory, exoPlayerDownloadManagerDependencies.httpDataSourceFactory) && Intrinsics.areEqual(this.downloadManagerFactory, exoPlayerDownloadManagerDependencies.downloadManagerFactory) && Intrinsics.areEqual(this.databaseProviderFactory, exoPlayerDownloadManagerDependencies.databaseProviderFactory) && Intrinsics.areEqual(this.setCookieHandler, exoPlayerDownloadManagerDependencies.setCookieHandler) && Intrinsics.areEqual(this.fakePrecacheFilesManagerFactory, exoPlayerDownloadManagerDependencies.fakePrecacheFilesManagerFactory);
    }

    @NotNull
    public final Function1<w4, e5> f() {
        return this.fakePrecacheFilesManagerFactory;
    }

    @NotNull
    public final Function1<Context, w4> g() {
        return this.fileCachingFactory;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final oOoOoOoO.C4962oOooooOooo getHttpDataSourceFactory() {
        return this.httpDataSourceFactory;
    }

    public int hashCode() {
        return (((((((((((((((((this.context.hashCode() * 31) + this.videoCachePolicy.hashCode()) * 31) + this.fileCachingFactory.hashCode()) * 31) + this.cacheFactory.hashCode()) * 31) + this.cacheDataSourceFactoryFactory.hashCode()) * 31) + this.httpDataSourceFactory.hashCode()) * 31) + this.downloadManagerFactory.hashCode()) * 31) + this.databaseProviderFactory.hashCode()) * 31) + this.setCookieHandler.hashCode()) * 31) + this.fakePrecacheFilesManagerFactory.hashCode();
    }

    @NotNull
    public final Function0<Unit> i() {
        return this.setCookieHandler;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final kb getVideoCachePolicy() {
        return this.videoCachePolicy;
    }

    @NotNull
    public String toString() {
        return "ExoPlayerDownloadManagerDependencies(context=" + this.context + ", videoCachePolicy=" + this.videoCachePolicy + ", fileCachingFactory=" + this.fileCachingFactory + ", cacheFactory=" + this.cacheFactory + ", cacheDataSourceFactoryFactory=" + this.cacheDataSourceFactoryFactory + ", httpDataSourceFactory=" + this.httpDataSourceFactory + ", downloadManagerFactory=" + this.downloadManagerFactory + ", databaseProviderFactory=" + this.databaseProviderFactory + ", setCookieHandler=" + this.setCookieHandler + ", fakePrecacheFilesManagerFactory=" + this.fakePrecacheFilesManagerFactory + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExoPlayerDownloadManagerDependencies(@NotNull Context context, @NotNull kb videoCachePolicy, @NotNull Function1<? super Context, ? extends w4> fileCachingFactory, @NotNull Function4<? super w4, ? super kb, ? super p034O0oOO0oO.oOooOoOooO, ? super v2.b, ? extends Cache> cacheFactory, @NotNull Function2<? super Cache, ? super O000oO000o, oOooOoOooO.oOoOoOoO> cacheDataSourceFactoryFactory, @NotNull oOoOoOoO.C4962oOooooOooo httpDataSourceFactory, @NotNull Function5<? super Context, ? super p034O0oOO0oO.oOooOoOooO, ? super Cache, ? super O000oO000o, ? super C4901oOooooOooo.oOOoooOOoo, C4901oOooooOooo> downloadManagerFactory, @NotNull Function1<? super Context, ? extends p034O0oOO0oO.oOooOoOooO> databaseProviderFactory, @NotNull Function0<Unit> setCookieHandler, @NotNull Function1<? super w4, e5> fakePrecacheFilesManagerFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoCachePolicy, "videoCachePolicy");
        Intrinsics.checkNotNullParameter(fileCachingFactory, "fileCachingFactory");
        Intrinsics.checkNotNullParameter(cacheFactory, "cacheFactory");
        Intrinsics.checkNotNullParameter(cacheDataSourceFactoryFactory, "cacheDataSourceFactoryFactory");
        Intrinsics.checkNotNullParameter(httpDataSourceFactory, "httpDataSourceFactory");
        Intrinsics.checkNotNullParameter(downloadManagerFactory, "downloadManagerFactory");
        Intrinsics.checkNotNullParameter(databaseProviderFactory, "databaseProviderFactory");
        Intrinsics.checkNotNullParameter(setCookieHandler, "setCookieHandler");
        Intrinsics.checkNotNullParameter(fakePrecacheFilesManagerFactory, "fakePrecacheFilesManagerFactory");
        this.context = context;
        this.videoCachePolicy = videoCachePolicy;
        this.fileCachingFactory = fileCachingFactory;
        this.cacheFactory = cacheFactory;
        this.cacheDataSourceFactoryFactory = cacheDataSourceFactoryFactory;
        this.httpDataSourceFactory = httpDataSourceFactory;
        this.downloadManagerFactory = downloadManagerFactory;
        this.databaseProviderFactory = databaseProviderFactory;
        this.setCookieHandler = setCookieHandler;
        this.fakePrecacheFilesManagerFactory = fakePrecacheFilesManagerFactory;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ExoPlayerDownloadManagerDependencies(Context context, kb kbVar, Function1 function1, Function4 function4, Function2 function2, oOoOoOoO.C4962oOooooOooo c4962oOooooOooo, Function5 function5, Function1 function12, Function0 function0, Function1 function13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            context = y2.b.a().getContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(context, "ChartboostDependencyCont…ontext.applicationContext");
        }
        this(context, (i & 2) != 0 ? y2.b.d().l() : kbVar, (i & 4) != 0 ? a.b : function1, (i & 8) != 0 ? b.b : function4, (i & 16) != 0 ? c.b : function2, (i & 32) != 0 ? new oOoOoOoO.C4962oOooooOooo() : c4962oOooooOooo, (i & 64) != 0 ? d.b : function5, (i & 128) != 0 ? e.b : function12, (i & 256) != 0 ? f.b : function0, (i & 512) != 0 ? g.b : function13);
    }
}
