package com.chartboost.sdk.impl;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.chartboost.sdk.Mediation;
import com.chartboost.sdk.impl.ma;
import com.chartboost.sdk.internal.Model.CBError;
import com.google.android.gms.ads.OutOfContextTestingActivity;
import com.ss.texturerender.TextureRenderKeys;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BQ\u0012\u0006\u0010K\u001a\u00020I\u0012\u0006\u0010N\u001a\u00020L\u0012\u0006\u0010Q\u001a\u00020O\u0012\u0006\u0010T\u001a\u00020R\u0012\u0006\u0010W\u001a\u00020U\u0012\u0006\u0010Z\u001a\u00020X\u0012\u0006\u0010]\u001a\u00020[\u0012\b\u0010`\u001a\u0004\u0018\u00010^\u0012\u0006\u0010c\u001a\u00020\u0003¢\u0006\u0004\bo\u0010pJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u0006*\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0010J\u001b\u0010\f\u001a\u00020\u0006*\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0010J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\bJ!\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u000e\u0010\u0016J\u0019\u0010\u000e\u001a\u00020\u00172\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u000e\u0010\u0018J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u000e\u0010\u0019J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\f\u0010\u0019J#\u0010\u000e\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u000e\u0010 J\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u000e\u0010#J\u001b\u0010\u000e\u001a\u00020\u0006*\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u000e\u0010$J#\u0010\u000e\u001a\u00020\u0006*\u00020\u00142\u0006\u0010%\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u000e\u0010&J \u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001aH\u0096\u0001¢\u0006\u0004\b(\u0010)J\u0018\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0096\u0001¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0096\u0001¢\u0006\u0004\b.\u0010-J\u0018\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\b1\u00102J\u0018\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u000203H\u0096\u0001¢\u0006\u0004\b5\u00106J\u0018\u00107\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0096\u0001¢\u0006\u0004\b7\u0010-J\u0014\u0010,\u001a\u00020**\u00020*H\u0096\u0001¢\u0006\u0004\b,\u00108J\u0014\u0010.\u001a\u00020**\u00020*H\u0096\u0001¢\u0006\u0004\b.\u00108J\u0014\u00101\u001a\u00020/*\u00020/H\u0096\u0001¢\u0006\u0004\b1\u00109J\u0014\u00105\u001a\u000203*\u000203H\u0096\u0001¢\u0006\u0004\b5\u0010:J\u0014\u00107\u001a\u00020**\u00020*H\u0096\u0001¢\u0006\u0004\b7\u00108J\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010;J5\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020<2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\b\u000e\u0010AJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010BJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00042\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\b\u000e\u0010FJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010G\u001a\u00020!H\u0016¢\u0006\u0004\b\u000e\u0010HR\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010MR\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010PR\u0014\u0010T\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010SR\u0014\u0010W\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010VR\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010YR\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\\R\u0016\u0010`\u001a\u0004\u0018\u00010^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010_R\u0014\u0010c\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006q"}, d2 = {"Lcom/chartboost/sdk/impl/y;", "Lcom/chartboost/sdk/impl/a0;", "Lcom/chartboost/sdk/impl/f1;", "Lcom/chartboost/sdk/impl/m4;", "Lcom/chartboost/sdk/impl/y0;", "appRequest", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/chartboost/sdk/impl/y0;)V", "g", "Lcom/chartboost/sdk/impl/z6;", "params", "b", "(Lcom/chartboost/sdk/impl/y0;Lcom/chartboost/sdk/impl/z6;)V", "a", "Lcom/chartboost/sdk/impl/a7;", "(Lcom/chartboost/sdk/impl/a7;Lcom/chartboost/sdk/impl/y0;)V", "d", "e", "f", "Lcom/chartboost/sdk/internal/Model/CBError;", "error", "(Lcom/chartboost/sdk/impl/y0;Lcom/chartboost/sdk/internal/Model/CBError;)V", "Lcom/chartboost/sdk/internal/Model/CBError$b;", "(Lcom/chartboost/sdk/internal/Model/CBError;)Lcom/chartboost/sdk/internal/Model/CBError$b;", "(Lcom/chartboost/sdk/impl/y0;Lcom/chartboost/sdk/internal/Model/CBError$b;)V", "", "c", "(Lcom/chartboost/sdk/impl/y0;)Ljava/lang/String;", "location", "Lcom/chartboost/sdk/impl/v;", OutOfContextTestingActivity.AD_UNIT_KEY, "(Ljava/lang/String;Lcom/chartboost/sdk/impl/v;)V", "Lcom/chartboost/sdk/impl/ma;", "eventName", "(Lcom/chartboost/sdk/impl/ma;Ljava/lang/String;)V", "(Lcom/chartboost/sdk/internal/Model/CBError;Ljava/lang/String;)V", "name", "(Lcom/chartboost/sdk/internal/Model/CBError;Lcom/chartboost/sdk/impl/ma;Ljava/lang/String;)V", "type", "clear", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/chartboost/sdk/impl/ka;", "event", "clearFromStorage", "(Lcom/chartboost/sdk/impl/ka;)V", "persist", "Lcom/chartboost/sdk/impl/ia;", com.thinkup.expressad.foundation.on.on.o.m.nno, "refresh", "(Lcom/chartboost/sdk/impl/ia;)V", "Lcom/chartboost/sdk/impl/da;", "ad", "store", "(Lcom/chartboost/sdk/impl/da;)V", "track", "(Lcom/chartboost/sdk/impl/ka;)Lcom/chartboost/sdk/impl/ka;", "(Lcom/chartboost/sdk/impl/ia;)Lcom/chartboost/sdk/impl/ia;", "(Lcom/chartboost/sdk/impl/da;)Lcom/chartboost/sdk/impl/da;", "()Lcom/chartboost/sdk/impl/y0;", "Lcom/chartboost/sdk/impl/z;", TextureRenderKeys.KEY_IS_CALLBACK, "bidResponse", "Lcom/chartboost/sdk/impl/w;", "bannerData", "(Ljava/lang/String;Lcom/chartboost/sdk/impl/z;Ljava/lang/String;Lcom/chartboost/sdk/impl/w;)V", "()V", "request", "Lcom/chartboost/sdk/impl/g1;", "resultAsset", "(Lcom/chartboost/sdk/impl/y0;Lcom/chartboost/sdk/impl/g1;)V", "trackingEventName", "(Lcom/chartboost/sdk/impl/y0;Lcom/chartboost/sdk/impl/ma;)V", "Lcom/chartboost/sdk/impl/u;", "Lcom/chartboost/sdk/impl/u;", "adType", "Lcom/chartboost/sdk/impl/f5;", "Lcom/chartboost/sdk/impl/f5;", "fileCache", "Lcom/chartboost/sdk/impl/h2;", "Lcom/chartboost/sdk/impl/h2;", "reachability", "Lcom/chartboost/sdk/impl/qb;", "Lcom/chartboost/sdk/impl/qb;", "videoRepository", "Lcom/chartboost/sdk/impl/j1;", "Lcom/chartboost/sdk/impl/j1;", "assetsDownloader", "Lcom/chartboost/sdk/impl/l;", "Lcom/chartboost/sdk/impl/l;", "adLoader", "Lcom/chartboost/sdk/impl/c8;", "Lcom/chartboost/sdk/impl/c8;", "ortbLoader", "Lcom/chartboost/sdk/Mediation;", "Lcom/chartboost/sdk/Mediation;", "mediation", "i", "Lcom/chartboost/sdk/impl/m4;", "eventTracker", "j", "Lcom/chartboost/sdk/impl/y0;", "appRequestStored", "k", "Lcom/chartboost/sdk/impl/z;", "l", "Lcom/chartboost/sdk/impl/w;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "m", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isLoading", "<init>", "(Lcom/chartboost/sdk/impl/u;Lcom/chartboost/sdk/impl/f5;Lcom/chartboost/sdk/impl/h2;Lcom/chartboost/sdk/impl/qb;Lcom/chartboost/sdk/impl/j1;Lcom/chartboost/sdk/impl/l;Lcom/chartboost/sdk/impl/c8;Lcom/chartboost/sdk/Mediation;Lcom/chartboost/sdk/impl/m4;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class y implements a0, f1, m4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final u adType;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final f5 fileCache;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final h2 reachability;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final qb videoRepository;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final j1 assetsDownloader;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final l adLoader;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final c8 ortbLoader;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final Mediation mediation;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final m4 eventTracker;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public AppRequest appRequestStored;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public z callback;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public AdUnitBannerData bannerData;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isLoading;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g1.values().length];
            try {
                iArr[g1.FAILURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g1.READY_TO_SHOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g1.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/chartboost/sdk/impl/a7;", "", "a", "(Lcom/chartboost/sdk/impl/a7;)V"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<LoadResult, Unit> {
        public final /* synthetic */ AppRequest c;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/chartboost/sdk/impl/a7;", "", "a", "(Lcom/chartboost/sdk/impl/a7;)V"}, k = 3, mv = {1, 8, 0})
        public static final class a extends Lambda implements Function1<LoadResult, Unit> {
            public final /* synthetic */ y b;
            public final /* synthetic */ AppRequest c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(y yVar, AppRequest appRequest) {
                super(1);
                this.b = yVar;
                this.c = appRequest;
            }

            public final void a(@NotNull LoadResult fold) {
                Intrinsics.checkNotNullParameter(fold, "$this$fold");
                this.b.b(fold, this.c);
                this.b.b(this.c);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoadResult loadResult) {
                a(loadResult);
                return Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/chartboost/sdk/impl/a7;", "Lcom/chartboost/sdk/internal/Model/CBError;", "error", "", "a", "(Lcom/chartboost/sdk/impl/a7;Lcom/chartboost/sdk/internal/Model/CBError;)V"}, k = 3, mv = {1, 8, 0})
        /* renamed from: com.chartboost.sdk.impl.y$b$b, reason: collision with other inner class name */
        public static final class C0251b extends Lambda implements Function2<LoadResult, CBError, Unit> {
            public final /* synthetic */ y b;
            public final /* synthetic */ AppRequest c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0251b(y yVar, AppRequest appRequest) {
                super(2);
                this.b = yVar;
                this.c = appRequest;
            }

            public final void a(@NotNull LoadResult fold, @NotNull CBError error) {
                Intrinsics.checkNotNullParameter(fold, "$this$fold");
                Intrinsics.checkNotNullParameter(error, "error");
                this.b.a(error, this.c.getLocation());
                this.b.a(fold, this.c);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(LoadResult loadResult, CBError cBError) {
                a(loadResult, cBError);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AppRequest appRequest) {
            super(1);
            this.c = appRequest;
        }

        public final void a(@NotNull LoadResult loadAd) {
            Intrinsics.checkNotNullParameter(loadAd, "$this$loadAd");
            n.a(loadAd, new a(y.this, this.c), new C0251b(y.this, this.c));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LoadResult loadResult) {
            a(loadResult);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/chartboost/sdk/impl/a7;", "", "a", "(Lcom/chartboost/sdk/impl/a7;)V"}, k = 3, mv = {1, 8, 0})
    public static final class c extends Lambda implements Function1<LoadResult, Unit> {
        public final /* synthetic */ AppRequest b;
        public final /* synthetic */ y c;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/chartboost/sdk/impl/a7;", "", "a", "(Lcom/chartboost/sdk/impl/a7;)V"}, k = 3, mv = {1, 8, 0})
        public static final class a extends Lambda implements Function1<LoadResult, Unit> {
            public final /* synthetic */ AppRequest b;
            public final /* synthetic */ y c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppRequest appRequest, y yVar) {
                super(1);
                this.b = appRequest;
                this.c = yVar;
            }

            public final void a(@NotNull LoadResult fold) {
                Intrinsics.checkNotNullParameter(fold, "$this$fold");
                this.b.a(fold.getAdUnit());
                this.c.e(this.b);
                this.c.b(fold, this.b);
                this.c.a(this.b, ma.a.FINISH_SUCCESS);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoadResult loadResult) {
                a(loadResult);
                return Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/chartboost/sdk/impl/a7;", "Lcom/chartboost/sdk/internal/Model/CBError;", "it", "", "a", "(Lcom/chartboost/sdk/impl/a7;Lcom/chartboost/sdk/internal/Model/CBError;)V"}, k = 3, mv = {1, 8, 0})
        public static final class b extends Lambda implements Function2<LoadResult, CBError, Unit> {
            public final /* synthetic */ y b;
            public final /* synthetic */ AppRequest c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(y yVar, AppRequest appRequest) {
                super(2);
                this.b = yVar;
                this.c = appRequest;
            }

            public final void a(@NotNull LoadResult fold, @NotNull CBError it) {
                Intrinsics.checkNotNullParameter(fold, "$this$fold");
                Intrinsics.checkNotNullParameter(it, "it");
                this.b.a(fold, this.c);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(LoadResult loadResult, CBError cBError) {
                a(loadResult, cBError);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AppRequest appRequest, y yVar) {
            super(1);
            this.b = appRequest;
            this.c = yVar;
        }

        public final void a(@NotNull LoadResult loadAd) {
            Intrinsics.checkNotNullParameter(loadAd, "$this$loadAd");
            n.a(loadAd, new a(this.b, this.c), new b(this.c, this.b));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LoadResult loadResult) {
            a(loadResult);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function2<AppRequest, LoadParams, Unit> {
        public d(Object obj) {
            super(2, obj, y.class, "loadOpenRTBAd", "loadOpenRTBAd(Lcom/chartboost/sdk/internal/AdUnitManager/data/AppRequest;Lcom/chartboost/sdk/internal/AdUnitManager/loaders/LoadParams;)V", 0);
        }

        public final void a(@NotNull AppRequest p0, @NotNull LoadParams p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            ((y) this.receiver).b(p0, p1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(AppRequest appRequest, LoadParams loadParams) {
            a(appRequest, loadParams);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function2<AppRequest, LoadParams, Unit> {
        public e(Object obj) {
            super(2, obj, y.class, "loadAdGet", "loadAdGet(Lcom/chartboost/sdk/internal/AdUnitManager/data/AppRequest;Lcom/chartboost/sdk/internal/AdUnitManager/loaders/LoadParams;)V", 0);
        }

        public final void a(@NotNull AppRequest p0, @NotNull LoadParams p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            ((y) this.receiver).a(p0, p1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(AppRequest appRequest, LoadParams loadParams) {
            a(appRequest, loadParams);
            return Unit.INSTANCE;
        }
    }

    public y(@NotNull u adType, @NotNull f5 fileCache, @NotNull h2 reachability, @NotNull qb videoRepository, @NotNull j1 assetsDownloader, @NotNull l adLoader, @NotNull c8 ortbLoader, @Nullable Mediation mediation, @NotNull m4 eventTracker) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(fileCache, "fileCache");
        Intrinsics.checkNotNullParameter(reachability, "reachability");
        Intrinsics.checkNotNullParameter(videoRepository, "videoRepository");
        Intrinsics.checkNotNullParameter(assetsDownloader, "assetsDownloader");
        Intrinsics.checkNotNullParameter(adLoader, "adLoader");
        Intrinsics.checkNotNullParameter(ortbLoader, "ortbLoader");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        this.adType = adType;
        this.fileCache = fileCache;
        this.reachability = reachability;
        this.videoRepository = videoRepository;
        this.assetsDownloader = assetsDownloader;
        this.adLoader = adLoader;
        this.ortbLoader = ortbLoader;
        this.mediation = mediation;
        this.eventTracker = eventTracker;
        this.isLoading = new AtomicBoolean(false);
    }

    public final String c(AppRequest appRequest) {
        AdUnit adUnit = appRequest.getAdUnit();
        if (adUnit != null) {
            return adUnit.getImpressionId();
        }
        return null;
    }

    @Override // com.chartboost.sdk.impl.l4
    public void clear(@NotNull String type, @NotNull String location) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(location, "location");
        this.eventTracker.clear(type, location);
    }

    @Override // com.chartboost.sdk.impl.m4
    @NotNull
    public TrackingEvent clearFromStorage(@NotNull TrackingEvent trackingEvent) {
        Intrinsics.checkNotNullParameter(trackingEvent, "<this>");
        return this.eventTracker.clearFromStorage(trackingEvent);
    }

    public final void d(AppRequest appRequest) {
        b(appRequest, CBError.b.ASSETS_DOWNLOAD_FAILURE);
        f(appRequest);
    }

    public final void e(AppRequest appRequest) {
        String videoUrl;
        String videoFilename;
        AdUnit adUnit = appRequest.getAdUnit();
        if (adUnit == null || !adUnit.getIsPrecacheVideoAd()) {
            return;
        }
        qb qbVar = this.videoRepository;
        AdUnit adUnit2 = appRequest.getAdUnit();
        String str = "";
        if (adUnit2 == null || (videoUrl = adUnit2.getVideoUrl()) == null) {
            videoUrl = "";
        }
        AdUnit adUnit3 = appRequest.getAdUnit();
        if (adUnit3 != null && (videoFilename = adUnit3.getVideoFilename()) != null) {
            str = videoFilename;
        }
        qbVar.a(videoUrl, str, false, null);
    }

    public final void f(AppRequest appRequest) {
        a(appRequest);
        appRequest.a((AdUnit) null);
        this.isLoading.set(false);
    }

    public final void g(AppRequest appRequest) {
        AdUnitBannerData adUnitBannerData = this.bannerData;
        Integer numValueOf = adUnitBannerData != null ? Integer.valueOf(adUnitBannerData.getBannerHeight()) : null;
        AdUnitBannerData adUnitBannerData2 = this.bannerData;
        Pair<Function2<AppRequest, LoadParams, Unit>, LoadParams> pairA = c0.a.a(appRequest, new LoadParams(appRequest, true, numValueOf, adUnitBannerData2 != null ? Integer.valueOf(adUnitBannerData2.getBannerWidth()) : null), new d(this), new e(this));
        pairA.component1().invoke(appRequest, pairA.component2());
    }

    public final void h(AppRequest appRequest) {
        try {
            g(appRequest);
        } catch (Exception e2) {
            b7.b("sendAdGetRequest", e2);
            a(appRequest, new CBError(CBError.c.MISCELLANEOUS, "error sending ad-get request"));
        }
    }

    @Override // com.chartboost.sdk.impl.m4
    @NotNull
    public TrackingEvent persist(@NotNull TrackingEvent trackingEvent) {
        Intrinsics.checkNotNullParameter(trackingEvent, "<this>");
        return this.eventTracker.persist(trackingEvent);
    }

    @Override // com.chartboost.sdk.impl.m4
    @NotNull
    public TrackingConfig refresh(@NotNull TrackingConfig trackingConfig) {
        Intrinsics.checkNotNullParameter(trackingConfig, "<this>");
        return this.eventTracker.refresh(trackingConfig);
    }

    @Override // com.chartboost.sdk.impl.m4
    @NotNull
    public da store(@NotNull da daVar) {
        Intrinsics.checkNotNullParameter(daVar, "<this>");
        return this.eventTracker.store(daVar);
    }

    @Override // com.chartboost.sdk.impl.m4
    @NotNull
    public TrackingEvent track(@NotNull TrackingEvent trackingEvent) {
        Intrinsics.checkNotNullParameter(trackingEvent, "<this>");
        return this.eventTracker.track(trackingEvent);
    }

    @Override // com.chartboost.sdk.impl.l4
    /* renamed from: clearFromStorage */
    public void mo7156clearFromStorage(@NotNull TrackingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.eventTracker.mo7156clearFromStorage(event);
    }

    @Override // com.chartboost.sdk.impl.l4
    /* renamed from: persist */
    public void mo7157persist(@NotNull TrackingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.eventTracker.mo7157persist(event);
    }

    @Override // com.chartboost.sdk.impl.l4
    /* renamed from: refresh */
    public void mo7158refresh(@NotNull TrackingConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.eventTracker.mo7158refresh(config);
    }

    @Override // com.chartboost.sdk.impl.l4
    /* renamed from: store */
    public void mo7159store(@NotNull da ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        this.eventTracker.mo7159store(ad);
    }

    @Override // com.chartboost.sdk.impl.l4
    /* renamed from: track */
    public void mo7160track(@NotNull TrackingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.eventTracker.mo7160track(event);
    }

    public final void b(AppRequest appRequest) {
        this.assetsDownloader.a(appRequest, this.adType.getName(), this, this);
    }

    public final void a(AppRequest appRequest) {
        String name;
        m4 m4Var = this.eventTracker;
        AdUnit adUnit = appRequest.getAdUnit();
        if (adUnit == null || (name = adUnit.getName()) == null) {
            name = "";
        }
        m4Var.clear(name, appRequest.getLocation());
    }

    public final void b(AppRequest appRequest, LoadParams params) {
        this.ortbLoader.a(params, new c(appRequest, this));
    }

    public final void b() {
        if (this.isLoading.get()) {
            return;
        }
        AppRequest appRequest = this.appRequestStored;
        if (appRequest != null) {
            a(appRequest);
            appRequest.a((AdUnit) null);
        }
        this.appRequestStored = null;
    }

    public final void a(LoadResult loadResult, AppRequest appRequest) {
        a(appRequest.getLocation(), (AdUnit) null);
        a(appRequest, loadResult.getError());
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final AppRequest getAppRequestStored() {
        return this.appRequestStored;
    }

    public final CBError.b a(CBError error) {
        return (error != null ? error.getImpressionError() : null) != null ? error.getImpressionError() : CBError.b.INTERNAL;
    }

    public final void b(AppRequest appRequest, CBError.b error) {
        this.isLoading.set(false);
        a(appRequest, error);
        if (error == CBError.b.NO_AD_FOUND) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("reportError: adTypeTraits: ");
        sb.append(this.adType.getName());
        sb.append(" reason: cache  format: web error: ");
        sb.append(error);
        sb.append(" adId: ");
        AdUnit adUnit = appRequest.getAdUnit();
        sb.append(adUnit != null ? adUnit.getAdId() : null);
        sb.append(" appRequest.location: ");
        sb.append(appRequest.getLocation());
        b7.b(sb.toString(), null, 2, null);
    }

    public final void a(@NotNull String location, @NotNull z callback, @Nullable String bidResponse, @Nullable AdUnitBannerData bannerData) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.isLoading.getAndSet(true)) {
            a(ma.a.IGNORED, location);
            return;
        }
        AppRequest appRequest = this.appRequestStored;
        if (appRequest != null && (adUnit = appRequest.getAdUnit()) != null && !this.fileCache.a(adUnit).booleanValue()) {
            a(appRequest);
            this.appRequestStored = null;
        }
        AppRequest appRequest2 = this.appRequestStored;
        if (appRequest2 != null) {
            appRequest2.a(bidResponse);
        }
        AppRequest appRequest3 = this.appRequestStored;
        if (appRequest3 == null) {
            AppRequest appRequest4 = new AppRequest((int) System.currentTimeMillis(), location, bidResponse, null, null, false, false, 120, null);
            this.callback = callback;
            this.bannerData = bannerData;
            appRequest4.a(bannerData);
            this.appRequestStored = appRequest4;
            appRequest3 = appRequest4;
        }
        if (!this.reachability.e()) {
            b(appRequest3, CBError.b.INTERNET_UNAVAILABLE_AT_CACHE);
            return;
        }
        appRequest3.a(true);
        if (appRequest3.getAdUnit() == null) {
            a(ma.a.START, appRequest3.getLocation());
            h(appRequest3);
        } else {
            a(appRequest3, ma.a.IGNORED);
        }
    }

    public final void b(LoadResult loadResult, AppRequest appRequest) {
        a(appRequest.getLocation(), loadResult.getAdUnit());
        appRequest.a(loadResult.getAdUnit());
    }

    public static /* synthetic */ void a(y yVar, String str, z zVar, String str2, AdUnitBannerData adUnitBannerData, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            adUnitBannerData = null;
        }
        yVar.a(str, zVar, str2, adUnitBannerData);
    }

    public final void a(AppRequest appRequest, LoadParams params) {
        this.adLoader.a(params, new b(appRequest));
    }

    public final void a(AppRequest appRequest, CBError error) {
        b(appRequest, a(error));
        f(appRequest);
    }

    @Override // com.chartboost.sdk.impl.a0
    public void a(@NotNull AppRequest appRequest, @NotNull ma trackingEventName) {
        Intrinsics.checkNotNullParameter(appRequest, "appRequest");
        Intrinsics.checkNotNullParameter(trackingEventName, "trackingEventName");
        z zVar = this.callback;
        if (zVar != null) {
            zVar.a(c(appRequest), trackingEventName);
        }
        this.isLoading.set(false);
    }

    @Override // com.chartboost.sdk.impl.f1
    public void a(@NotNull AppRequest request, @NotNull g1 resultAsset) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(resultAsset, "resultAsset");
        int i = a.a[resultAsset.ordinal()];
        if (i == 1) {
            d(request);
        } else if (i == 2) {
            b7.a("onAssetDownloaded: Ready to show", (Throwable) null, 2, (Object) null);
        } else {
            if (i != 3) {
                return;
            }
            b7.a("onAssetDownloaded: Success", (Throwable) null, 2, (Object) null);
        }
    }

    public final void a(AppRequest appRequest, CBError.b error) {
        z zVar = this.callback;
        if (zVar != null) {
            zVar.a(c(appRequest), error);
        }
    }

    public final void a(String location, AdUnit adUnit) {
        String impressionId;
        String creative;
        String mediaType;
        String strB;
        String template;
        if (location == null) {
            location = "no location";
        }
        String str = location;
        String name = this.adType.getName();
        if (adUnit == null || (impressionId = adUnit.getImpressionId()) == null) {
            impressionId = "";
        }
        if (adUnit == null || (creative = adUnit.getCreative()) == null) {
            creative = "";
        }
        if (adUnit == null || (mediaType = adUnit.getMediaType()) == null) {
            mediaType = "";
        }
        if (adUnit == null || (strB = adUnit.b()) == null) {
            strB = "";
        }
        store(new da(str, name, impressionId, creative, mediaType, strB, (adUnit == null || (template = adUnit.getTemplate()) == null) ? "" : template, x.a(this.bannerData)));
    }

    public final void a(CBError cBError, String str) {
        CBError.d type = cBError.getType();
        if (type == CBError.c.HTTP_NOT_FOUND || type == CBError.c.HTTP_NOT_OK) {
            a(cBError, ma.a.SERVER_ERROR, str);
        } else if (type == CBError.c.UNSUPPORTED_OS_VERSION) {
            a(cBError, ma.f.UNSUPPORTED_OS_VERSION, str);
        } else {
            a(cBError, ma.a.REQUEST_ERROR, str);
        }
    }

    public final void a(CBError cBError, ma maVar, String str) {
        String message = cBError.getMessage();
        if (message == null) {
            message = "";
        }
        track((TrackingEvent) new j4(maVar, message, this.adType.getName(), str, this.mediation));
    }

    public final void a(ma eventName, String location) {
        track((TrackingEvent) new r6(eventName, "", this.adType.getName(), location, this.mediation, null, 32, null));
    }
}
