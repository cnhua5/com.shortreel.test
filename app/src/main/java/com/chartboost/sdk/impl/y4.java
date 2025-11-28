package com.chartboost.sdk.impl;

import com.google.android.exoplayer2.C4863o0ooOo0ooO;
import com.google.android.exoplayer2.offline.DownloadRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p100Oo00Oo00.C1147oOooooOooo;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/chartboost/sdk/impl/y4;", "", "Lcom/chartboost/sdk/impl/s4;", "downloadManager", "<init>", "(Lcom/chartboost/sdk/impl/s4;)V", "Lcom/chartboost/sdk/impl/gb;", "asset", "Lcom/google/android/exoplayer2/o0ooOǇo0ooO݁Ǉ;", "a", "(Lcom/chartboost/sdk/impl/gb;)Lcom/google/android/exoplayer2/o0ooOǇo0ooO݁Ǉ;", "Lcom/chartboost/sdk/impl/s4;", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class y4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final s4 downloadManager;

    public y4(@NotNull s4 downloadManager) {
        Intrinsics.checkNotNullParameter(downloadManager, "downloadManager");
        this.downloadManager = downloadManager;
    }

    @Nullable
    public final C4863o0ooOo0ooO a(@NotNull VideoAsset asset) {
        C1147oOooooOooo download;
        DownloadRequest downloadRequest;
        Intrinsics.checkNotNullParameter(asset, "asset");
        DownloadWrapper downloadWrapperB = this.downloadManager.b(asset.getFilename());
        if (downloadWrapperB == null || (download = downloadWrapperB.getDownload()) == null || (downloadRequest = download.f2728oOooOoOooO) == null) {
            return null;
        }
        return downloadRequest.m9512oOoOoOoO();
    }
}
