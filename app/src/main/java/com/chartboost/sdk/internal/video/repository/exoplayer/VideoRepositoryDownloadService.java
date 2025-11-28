package com.chartboost.sdk.internal.video.repository.exoplayer;

import android.app.Notification;
import com.chartboost.sdk.impl.s4;
import com.chartboost.sdk.impl.v3;
import com.chartboost.sdk.impl.y2;
import com.google.android.exoplayer2.offline.C4901oOooooOooo;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p100Oo00Oo00.C1147oOooooOooo;
import p109Oo0OOo0O.oOOoooOOoo;
import p203o0OOo0OO.oOooOoOooO;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0012\u001a\u00020\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/chartboost/sdk/internal/video/repository/exoplayer/VideoRepositoryDownloadService;", "Lcom/google/android/exoplayer2/offline/DownloadService;", "<init>", "()V", "", "onCreate", "Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;", "getDownloadManager", "()Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;", "LOo0OɇOo0Oঔɇ/oOOooşoOOooವş;", "getScheduler", "()LOo0OɇOo0Oঔɇ/oOOooşoOOooವş;", "", "LOo00ɆOo00θɆ/oOoooĚoOoooюĚ;", "downloads", "", "notMetRequirements", "Landroid/app/Notification;", "getForegroundNotification", "(Ljava/util/List;I)Landroid/app/Notification;", "Lcom/chartboost/sdk/impl/s4;", "a", "Lkotlin/Lazy;", "()Lcom/chartboost/sdk/impl/s4;", "exoPlayerDownloadManager", "Lo0OOɘo0OOެɘ/oOooOęoOooOၑę;", "b", "Lo0OOɘo0OOެɘ/oOooOęoOooOၑę;", "downloadNotificationHelper", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class VideoRepositoryDownloadService extends DownloadService {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy exoPlayerDownloadManager;

    /* renamed from: b, reason: from kotlin metadata */
    public oOooOoOooO downloadNotificationHelper;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/chartboost/sdk/impl/s4;", "a", "()Lcom/chartboost/sdk/impl/s4;"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function0<s4> {
        public static final a b = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s4 invoke() {
            return y2.b.d().e();
        }
    }

    public VideoRepositoryDownloadService() {
        super(0);
        this.exoPlayerDownloadManager = LazyKt.lazy(a.b);
    }

    public final s4 a() {
        return (s4) this.exoPlayerDownloadManager.getValue();
    }

    @Override // com.google.android.exoplayer2.offline.DownloadService
    @NotNull
    public C4901oOooooOooo getDownloadManager() {
        s4 s4VarA = a();
        s4VarA.a();
        return s4VarA.d();
    }

    @Override // com.google.android.exoplayer2.offline.DownloadService
    @NotNull
    public Notification getForegroundNotification(@NotNull List<C1147oOooooOooo> downloads, int notMetRequirements) {
        Intrinsics.checkNotNullParameter(downloads, "downloads");
        oOooOoOooO oooooooooo = this.downloadNotificationHelper;
        if (oooooooooo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadNotificationHelper");
            oooooooooo = null;
        }
        Notification notificationM16872oOooooOooo = oooooooooo.m16872oOooooOooo(this, 0, null, null, CollectionsKt.emptyList(), 0);
        Intrinsics.checkNotNullExpressionValue(notificationM16872oOooooOooo, "downloadNotificationHelp…         0,\n            )");
        return notificationM16872oOooooOooo;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadService
    @Nullable
    public oOOoooOOoo getScheduler() {
        return v3.a(this, 0, 2, (Object) null);
    }

    @Override // com.google.android.exoplayer2.offline.DownloadService, android.app.Service
    public void onCreate() {
        y2.b.a(this);
        super.onCreate();
        this.downloadNotificationHelper = new oOooOoOooO(this, "chartboost");
    }
}
