package com.chartboost.sdk.impl;

import android.net.Uri;
import com.chartboost.sdk.impl.tb;
import com.chartboost.sdk.impl.v2;
import com.chartboost.sdk.internal.Model.CBError;
import com.chartboost.sdk.internal.video.repository.exoplayer.VideoRepositoryDownloadService;
import com.google.android.exoplayer2.offline.C4901oOooooOooo;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.offline.DownloadService;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p034O0oOO0oO.oOooOoOooO;
import p100Oo00Oo00.C1147oOooooOooo;

@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J@\u0010\u0013\u001a\u00020\u00102\n\u0010\n\u001a\u00060\bj\u0002`\t2\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015*\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0013\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0010*\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0010*\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00162\u000e\u0010\u001f\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001eH\u0002¢\u0006\u0004\b\u0013\u0010 J\u001b\u0010\u0013\u001a\u00020!*\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001eH\u0002¢\u0006\u0004\b\u0013\u0010\"J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010#J\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010#J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010#J\u001b\u0010\u0013\u001a\u00020\u0010*\u00020\u00162\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b\u0013\u0010'J\u001d\u0010\u0019\u001a\u00020\u0010*\u00020\u00182\b\b\u0002\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b\u0019\u0010(J\u0019\u0010\u0019\u001a\u00020\u0010*\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0019\u0010)J\u0013\u0010*\u001a\u00020\u0010*\u00020\u0016H\u0002¢\u0006\u0004\b*\u0010#J\u0013\u0010\u0013\u001a\u00020+*\u00020\u0016H\u0002¢\u0006\u0004\b\u0013\u0010,J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010.J\u000f\u0010$\u001a\u00020/H\u0016¢\u0006\u0004\b$\u00100J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u00101J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u00101J\u0017\u0010\u0013\u001a\u00020+2\u0006\u00102\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u00103J\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u00182\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b\u0013\u0010(J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0013\u0010\u001aJ\u001b\u0010$\u001a\u000605j\u0002`62\u0006\u00102\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u00107J\u000f\u0010\u001b\u001a\u000208H\u0016¢\u0006\u0004\b\u001b\u00109J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00162\u0006\u00102\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010:J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010;\u001a\u00020%H\u0016¢\u0006\u0004\b\u0013\u0010<J/\u0010@\u001a\u00020\u00102\u0006\u0010=\u001a\u00020/2\u0006\u0010\u001c\u001a\u00020>2\u000e\u0010?\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001eH\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010BR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010CR\u0016\u0010=\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010DR\u0016\u0010F\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010ER\u0016\u0010I\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010HR\u0016\u0010L\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010KR\u001c\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR*\u0010S\u001a\u0016\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\b\u0012\u00060\bj\u0002`\t0P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006T"}, d2 = {"Lcom/chartboost/sdk/impl/u4;", "Lcom/chartboost/sdk/impl/s4;", "Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ$oOOooşoOOooವş;", "Lcom/chartboost/sdk/impl/v2$b;", "Lcom/chartboost/sdk/impl/t4;", "dependencies", "<init>", "(Lcom/chartboost/sdk/impl/t4;)V", "", "Lcom/chartboost/sdk/internal/video/repository/exoplayer/ExoPlayerDownloadState;", "state", "", "Lcom/chartboost/sdk/internal/video/repository/exoplayer/Url;", "url", "Lkotlin/Function1;", "Lcom/chartboost/sdk/impl/tb$a;", "", "Lkotlin/ExtensionFunctionType;", "block", "a", "(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "Lcom/chartboost/sdk/impl/e4;", "(Ljava/util/List;)Ljava/util/List;", "Lcom/chartboost/sdk/impl/gb;", "b", "(Lcom/chartboost/sdk/impl/gb;)V", "c", NativeAdPresenter.DOWNLOAD, "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "(Lcom/chartboost/sdk/impl/e4;Ljava/lang/Exception;)V", "Lcom/chartboost/sdk/internal/Model/CBError;", "(Ljava/lang/Exception;)Lcom/chartboost/sdk/internal/Model/CBError;", "(Lcom/chartboost/sdk/impl/e4;)V", "d", "Lcom/chartboost/sdk/impl/d4;", "stopReason", "(Lcom/chartboost/sdk/impl/e4;Lcom/chartboost/sdk/impl/d4;)V", "(Lcom/chartboost/sdk/impl/gb;Lcom/chartboost/sdk/impl/d4;)V", "(Ljava/util/List;)V", "e", "", "(Lcom/chartboost/sdk/impl/e4;)Z", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "(Lcom/chartboost/sdk/impl/tb$a;)V", "Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;", "()Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;", "()V", "id", "(Ljava/lang/String;)Z", "asset", "", "Lcom/chartboost/sdk/internal/video/repository/exoplayer/Percentage;", "(Ljava/lang/String;)F", "Lcom/google/android/exoplayer2/upstream/oOooOęoOooOၑę$oOooOęoOooOၑę;", "()Lcom/google/android/exoplayer2/upstream/oOooOęoOooOၑę$oOooOęoOooOၑę;", "(Ljava/lang/String;)Lcom/chartboost/sdk/impl/e4;", "currentDownloadStopReason", "(Lcom/chartboost/sdk/impl/d4;)V", "downloadManager", "LOo00ɆOo00θɆ/oOoooĚoOoooюĚ;", "finalException", "onDownloadChanged", "(Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;LOo00ɆOo00θɆ/oOoooĚoOoooюĚ;Ljava/lang/Exception;)V", "(Ljava/lang/String;)V", "Lcom/chartboost/sdk/impl/t4;", "Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;", "Lcom/google/android/exoplayer2/upstream/oOooOęoOooOၑę$oOooOęoOooOၑę;", "cacheDataSourceFactory", "Lcom/chartboost/sdk/impl/w4;", "Lcom/chartboost/sdk/impl/w4;", "fileCaching", "Lcom/chartboost/sdk/impl/e5;", "Lcom/chartboost/sdk/impl/e5;", "fakePrecacheFilesManager", "f", "Ljava/util/List;", "listeners", "", "g", "Ljava/util/Map;", "latestDownloadStateSent", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nExoPlayerDownloadManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExoPlayerDownloadManagerImpl.kt\ncom/chartboost/sdk/internal/video/repository/exoplayer/ExoPlayerDownloadManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n1855#2,2:309\n766#2:311\n857#2,2:312\n1855#2,2:315\n1855#2,2:317\n1#3:314\n*S KotlinDebug\n*F\n+ 1 ExoPlayerDownloadManagerImpl.kt\ncom/chartboost/sdk/internal/video/repository/exoplayer/ExoPlayerDownloadManagerImpl\n*L\n52#1:309,2\n111#1:311\n111#1:312,2\n141#1:315,2\n288#1:317,2\n*E\n"})
/* loaded from: classes4.dex */
public final class u4 implements s4, C4901oOooooOooo.oOOoooOOoo, v2.b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ExoPlayerDownloadManagerDependencies dependencies;

    /* renamed from: b, reason: from kotlin metadata */
    public C4901oOooooOooo downloadManager;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO cacheDataSourceFactory;

    /* renamed from: d, reason: from kotlin metadata */
    public w4 fileCaching;

    /* renamed from: e, reason: from kotlin metadata */
    public e5 fakePrecacheFilesManager;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public volatile List<? extends tb.a> listeners;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public volatile Map<String, Integer> latestDownloadStateSent;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/chartboost/sdk/impl/tb$a;", "", "a", "(Lcom/chartboost/sdk/impl/tb$a;)V"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function1<tb.a, Unit> {
        public final /* synthetic */ DownloadWrapper b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DownloadWrapper downloadWrapper) {
            super(1);
            this.b = downloadWrapper;
        }

        public final void a(@NotNull tb.a forEachListener) {
            Intrinsics.checkNotNullParameter(forEachListener, "$this$forEachListener");
            forEachListener.a(this.b.f(), this.b.b());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tb.a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/chartboost/sdk/impl/tb$a;", "", "a", "(Lcom/chartboost/sdk/impl/tb$a;)V"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<tb.a, Unit> {
        public final /* synthetic */ DownloadWrapper b;
        public final /* synthetic */ CBError c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DownloadWrapper downloadWrapper, CBError cBError) {
            super(1);
            this.b = downloadWrapper;
            this.c = cBError;
        }

        public final void a(@NotNull tb.a forEachListener) {
            Intrinsics.checkNotNullParameter(forEachListener, "$this$forEachListener");
            forEachListener.a(this.b.f(), this.b.b(), this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tb.a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/chartboost/sdk/impl/tb$a;", "", "a", "(Lcom/chartboost/sdk/impl/tb$a;)V"}, k = 3, mv = {1, 8, 0})
    public static final class c extends Lambda implements Function1<tb.a, Unit> {
        public final /* synthetic */ DownloadWrapper b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(DownloadWrapper downloadWrapper) {
            super(1);
            this.b = downloadWrapper;
        }

        public final void a(@NotNull tb.a forEachListener) {
            Intrinsics.checkNotNullParameter(forEachListener, "$this$forEachListener");
            forEachListener.a(this.b.f(), this.b.b(), 0L, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tb.a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    public u4(@NotNull ExoPlayerDownloadManagerDependencies dependencies) {
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        this.dependencies = dependencies;
        this.listeners = CollectionsKt.emptyList();
        this.latestDownloadStateSent = MapsKt.emptyMap();
    }

    @Override // com.chartboost.sdk.impl.s4
    public void a(@NotNull VideoAsset asset, @NotNull d4 stopReason) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(stopReason, "stopReason");
        b7.a("addDownload() - asset: " + asset + ", stopReason " + stopReason, (Throwable) null, 2, (Object) null);
        b(asset, stopReason);
    }

    @Override // com.chartboost.sdk.impl.s4
    public void b() {
        a(bb.a(d()));
    }

    @Override // com.chartboost.sdk.impl.s4
    @NotNull
    public InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO c() {
        InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO interfaceC0276oOooOoOooO = this.cacheDataSourceFactory;
        if (interfaceC0276oOooOoOooO != null) {
            return interfaceC0276oOooOoOooO;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cacheDataSourceFactory");
        return null;
    }

    @Override // com.chartboost.sdk.impl.s4
    public float d(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        DownloadWrapper downloadWrapperB = b(id);
        return (downloadWrapperB != null ? downloadWrapperB.c() : 0.0f) / 100.0f;
    }

    public final void e(DownloadWrapper downloadWrapper) {
        try {
            DownloadService.sendRemoveDownload(this.dependencies.getContext(), VideoRepositoryDownloadService.class, downloadWrapper.b(), false);
            e5 e5Var = this.fakePrecacheFilesManager;
            if (e5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fakePrecacheFilesManager");
                e5Var = null;
            }
            e5Var.d(downloadWrapper);
        } catch (Exception e) {
            b7.b("Error sending remove download", e);
        }
    }

    @Override // com.google.android.exoplayer2.offline.C4901oOooooOooo.oOOoooOOoo
    public void onDownloadChanged(@NotNull C4901oOooooOooo downloadManager, @NotNull C1147oOooooOooo c1147oOooooOooo, @Nullable Exception finalException) throws IOException {
        Intrinsics.checkNotNullParameter(downloadManager, "downloadManager");
        Intrinsics.checkNotNullParameter(c1147oOooooOooo, "download");
        e5 e5Var = null;
        b7.a("onDownloadChanged() - state " + f4.a(c1147oOooooOooo.f2729oOooooOooo) + ", finalException " + finalException, (Throwable) null, 2, (Object) null);
        int i = c1147oOooooOooo.f2729oOooooOooo;
        if (i == 0 || i == 1) {
            e5 e5Var2 = this.fakePrecacheFilesManager;
            if (e5Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fakePrecacheFilesManager");
            } else {
                e5Var = e5Var2;
            }
            e5Var.c(f4.a(c1147oOooooOooo));
            return;
        }
        if (i == 2) {
            c(f4.a(c1147oOooooOooo));
            return;
        }
        if (i == 3) {
            b(f4.a(c1147oOooooOooo));
        } else if (i == 4) {
            a(f4.a(c1147oOooooOooo), finalException);
        } else {
            if (i != 5) {
                return;
            }
            d(f4.a(c1147oOooooOooo));
        }
    }

    @Override // com.google.android.exoplayer2.offline.C4901oOooooOooo.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onDownloadRemoved(C4901oOooooOooo c4901oOooooOooo, C1147oOooooOooo c1147oOooooOooo) {
        super.onDownloadRemoved(c4901oOooooOooo, c1147oOooooOooo);
    }

    @Override // com.google.android.exoplayer2.offline.C4901oOooooOooo.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onDownloadsPausedChanged(C4901oOooooOooo c4901oOooooOooo, boolean z) {
        super.onDownloadsPausedChanged(c4901oOooooOooo, z);
    }

    @Override // com.google.android.exoplayer2.offline.C4901oOooooOooo.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onIdle(C4901oOooooOooo c4901oOooooOooo) {
        super.onIdle(c4901oOooooOooo);
    }

    @Override // com.google.android.exoplayer2.offline.C4901oOooooOooo.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onInitialized(C4901oOooooOooo c4901oOooooOooo) {
        super.onInitialized(c4901oOooooOooo);
    }

    @Override // com.google.android.exoplayer2.offline.C4901oOooooOooo.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onRequirementsStateChanged(C4901oOooooOooo c4901oOooooOooo, Requirements requirements, int i) {
        super.onRequirementsStateChanged(c4901oOooooOooo, requirements, i);
    }

    @Override // com.google.android.exoplayer2.offline.C4901oOooooOooo.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onWaitingForRequirementsChanged(C4901oOooooOooo c4901oOooooOooo, boolean z) {
        super.onWaitingForRequirementsChanged(c4901oOooooOooo, z);
    }

    public final void c(DownloadWrapper downloadWrapper) throws IOException {
        e5 e5Var = null;
        b7.a("notifyTempFileIsReady() - download " + downloadWrapper + ", listeners: " + this.listeners, (Throwable) null, 2, (Object) null);
        StringBuilder sb = new StringBuilder();
        sb.append("Start downloading ");
        sb.append(downloadWrapper.f());
        k9.a(sb.toString());
        e5 e5Var2 = this.fakePrecacheFilesManager;
        if (e5Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fakePrecacheFilesManager");
        } else {
            e5Var = e5Var2;
        }
        e5Var.e(downloadWrapper);
        a(2, downloadWrapper.f(), new c(downloadWrapper));
    }

    @Override // com.chartboost.sdk.impl.s4
    @NotNull
    public C4901oOooooOooo d() {
        u4 u4Var;
        if (this.downloadManager == null) {
            oOooOoOooO ooooooooooInvoke = this.dependencies.d().invoke(this.dependencies.getContext());
            this.fileCaching = this.dependencies.g().invoke(this.dependencies.getContext());
            Function4<w4, kb, oOooOoOooO, v2.b, Cache> function4B = this.dependencies.b();
            w4 w4Var = this.fileCaching;
            if (w4Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileCaching");
                w4Var = null;
            }
            Cache cacheInvoke = function4B.invoke(w4Var, this.dependencies.getVideoCachePolicy(), ooooooooooInvoke, this);
            this.cacheDataSourceFactory = this.dependencies.a().invoke(cacheInvoke, this.dependencies.getHttpDataSourceFactory());
            Function1<w4, e5> function1F = this.dependencies.f();
            w4 w4Var2 = this.fileCaching;
            if (w4Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileCaching");
                w4Var2 = null;
            }
            this.fakePrecacheFilesManager = function1F.invoke(w4Var2);
            u4Var = this;
            u4Var.downloadManager = this.dependencies.e().invoke(this.dependencies.getContext(), ooooooooooInvoke, cacheInvoke, this.dependencies.getHttpDataSourceFactory(), u4Var);
        } else {
            u4Var = this;
        }
        C4901oOooooOooo c4901oOooooOooo = u4Var.downloadManager;
        if (c4901oOooooOooo != null) {
            return c4901oOooooOooo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("downloadManager");
        return null;
    }

    @Override // com.chartboost.sdk.impl.s4
    public void a(@NotNull tb.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.listeners = CollectionsKt.plus((Collection<? extends tb.a>) this.listeners, aVar);
    }

    public final void b(VideoAsset videoAsset) {
        this.latestDownloadStateSent = MapsKt.minus(this.latestDownloadStateSent, videoAsset.getUrl());
    }

    @Override // com.chartboost.sdk.impl.s4
    @Nullable
    public DownloadWrapper b(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return bb.a(d(), id);
    }

    public /* synthetic */ u4(ExoPlayerDownloadManagerDependencies exoPlayerDownloadManagerDependencies, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ExoPlayerDownloadManagerDependencies(null, null, null, null, null, null, null, null, null, null, 1023, null) : exoPlayerDownloadManagerDependencies);
    }

    public final List<DownloadWrapper> a(List<DownloadWrapper> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (a((DownloadWrapper) obj)) {
                arrayList.add(obj);
            }
        }
        b(arrayList);
        return list;
    }

    @Override // com.chartboost.sdk.impl.v2.b
    public void c(@NotNull String url) {
        Object next;
        Intrinsics.checkNotNullParameter(url, "url");
        Iterator<T> it = bb.a(d()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((DownloadWrapper) next).f(), url)) {
                    break;
                }
            }
        }
        DownloadWrapper downloadWrapper = (DownloadWrapper) next;
        if (downloadWrapper != null) {
            e(downloadWrapper);
        }
    }

    public final void b(DownloadWrapper downloadWrapper) {
        b7.a("notifyDownloadCompleted() - download " + downloadWrapper + ", listeners: " + this.listeners, (Throwable) null, 2, (Object) null);
        StringBuilder sb = new StringBuilder();
        sb.append("Video downloaded success ");
        sb.append(downloadWrapper.f());
        k9.a(sb.toString());
        a(3, downloadWrapper.f(), new a(downloadWrapper));
    }

    public final void c(VideoAsset videoAsset) {
        for (DownloadWrapper downloadWrapper : bb.a(d())) {
            if (!Intrinsics.areEqual(downloadWrapper.b(), videoAsset.getFilename())) {
                a(downloadWrapper, d4.FORCED_OUT);
            }
        }
    }

    public final void b(List<DownloadWrapper> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            e((DownloadWrapper) it.next());
        }
    }

    public final void a(int state, String url, Function1<? super tb.a, Unit> block) {
        for (tb.a aVar : this.listeners) {
            Integer num = this.latestDownloadStateSent.get(url);
            if (num == null || num.intValue() != state) {
                this.latestDownloadStateSent = MapsKt.plus(this.latestDownloadStateSent, TuplesKt.to(url, Integer.valueOf(state)));
                block.invoke(aVar);
            }
        }
    }

    public final void b(VideoAsset videoAsset, d4 d4Var) {
        b7.a("VideoAsset.addDownload() - videoAsset " + videoAsset + ", stopReason " + d4Var, (Throwable) null, 2, (Object) null);
        if (StringsKt.isBlank(videoAsset.getUrl())) {
            return;
        }
        try {
            DownloadService.sendAddDownload(this.dependencies.getContext(), VideoRepositoryDownloadService.class, new DownloadRequest.C4898oOooooOooo(videoAsset.getFilename(), Uri.parse(videoAsset.getUrl())).m9520oOooOoOooO(), d4Var.getValue(), false);
        } catch (Exception e) {
            b7.b("Error sending add download", e);
        }
    }

    @Override // com.chartboost.sdk.impl.s4
    public synchronized void a() {
        b7.a("initialize()", (Throwable) null, 2, (Object) null);
        this.dependencies.i().invoke();
        d();
    }

    @Override // com.chartboost.sdk.impl.s4
    public boolean a(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        DownloadWrapper downloadWrapperB = b(id);
        if (downloadWrapperB != null) {
            return downloadWrapperB.d() == 3 || downloadWrapperB.d() == 2;
        }
        return false;
    }

    public final void d(DownloadWrapper downloadWrapper) {
        e5 e5Var = null;
        b7.a("downloadRemoved() - download " + downloadWrapper + ", listeners: " + this.listeners, (Throwable) null, 2, (Object) null);
        e5 e5Var2 = this.fakePrecacheFilesManager;
        if (e5Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fakePrecacheFilesManager");
        } else {
            e5Var = e5Var2;
        }
        e5Var.d(downloadWrapper);
        this.latestDownloadStateSent = MapsKt.minus(this.latestDownloadStateSent, downloadWrapper.f());
    }

    public final boolean a(DownloadWrapper downloadWrapper) {
        return this.dependencies.getVideoCachePolicy().a(downloadWrapper.e());
    }

    public final void a(DownloadWrapper downloadWrapper, Exception cause) {
        CBError cBErrorA = a(cause);
        k9.a("Video downloaded failed " + downloadWrapper.f() + " with error " + cBErrorA.getErrorDesc());
        a(4, downloadWrapper.f(), new b(downloadWrapper, cBErrorA));
    }

    public static /* synthetic */ void a(u4 u4Var, VideoAsset videoAsset, d4 d4Var, int i, Object obj) {
        if ((i & 1) != 0) {
            d4Var = d4.NONE;
        }
        u4Var.b(videoAsset, d4Var);
    }

    public final void a(DownloadWrapper downloadWrapper, d4 d4Var) {
        b7.a("Download.sendStopReason() - download " + downloadWrapper + ", stopReason " + d4Var, (Throwable) null, 2, (Object) null);
        try {
            DownloadService.sendSetStopReason(this.dependencies.getContext(), VideoRepositoryDownloadService.class, downloadWrapper.b(), d4Var.getValue(), false);
        } catch (Exception e) {
            b7.b("Error sending stop reason", e);
        }
    }

    @Override // com.chartboost.sdk.impl.s4
    public void a(@NotNull VideoAsset asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        b7.a("startDownload() - asset: " + asset, (Throwable) null, 2, (Object) null);
        b(asset);
        c(asset);
        a(this, asset, null, 1, null);
    }

    @Override // com.chartboost.sdk.impl.s4
    public void a(@NotNull d4 currentDownloadStopReason) {
        DownloadWrapper downloadWrapperA;
        Intrinsics.checkNotNullParameter(currentDownloadStopReason, "currentDownloadStopReason");
        List listM9570O000oO000o = d().m9570O000oO000o();
        Intrinsics.checkNotNullExpressionValue(listM9570O000oO000o, "getDownloadManager().currentDownloads");
        C1147oOooooOooo c1147oOooooOooo = (C1147oOooooOooo) CollectionsKt.firstOrNull(listM9570O000oO000o);
        if (c1147oOooooOooo == null || (downloadWrapperA = f4.a(c1147oOooooOooo)) == null) {
            return;
        }
        a(downloadWrapperA, currentDownloadStopReason);
    }

    public final CBError a(Exception exc) {
        if (exc instanceof IOException) {
            return new CBError(CBError.c.NETWORK_FAILURE, p4.a(exc));
        }
        return new CBError(CBError.c.MISCELLANEOUS, p4.a(exc));
    }
}
