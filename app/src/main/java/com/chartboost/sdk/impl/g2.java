package com.chartboost.sdk.impl;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001c\u001a\u00020\b\u0012\u0006\u0010 \u001a\u00020\u001d¢\u0006\u0004\b&\u0010'J!\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\tR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0017\u0010%\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0006\u0010$¨\u0006("}, d2 = {"Lcom/chartboost/sdk/impl/g2;", "", "T", "Lcom/chartboost/sdk/impl/c2;", "request", "", "a", "(Lcom/chartboost/sdk/impl/c2;)V", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "backgroundExecutor", "Lcom/chartboost/sdk/impl/j7;", "b", "Lcom/chartboost/sdk/impl/j7;", "factory", "Lcom/chartboost/sdk/impl/h2;", "c", "Lcom/chartboost/sdk/impl/h2;", "reachability", "Lcom/chartboost/sdk/impl/ba;", "d", "Lcom/chartboost/sdk/impl/ba;", "timeSource", "Lcom/chartboost/sdk/impl/sa;", "e", "Lcom/chartboost/sdk/impl/sa;", "uiPoster", "f", "networkExecutor", "Lcom/chartboost/sdk/impl/l4;", "g", "Lcom/chartboost/sdk/impl/l4;", "eventTracker", "", CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/String;", "()Ljava/lang/String;", com.thinkup.expressad.videocommon.oo.m.ooo, "<init>", "(Ljava/util/concurrent/Executor;Lcom/chartboost/sdk/impl/j7;Lcom/chartboost/sdk/impl/h2;Lcom/chartboost/sdk/impl/ba;Lcom/chartboost/sdk/impl/sa;Ljava/util/concurrent/Executor;Lcom/chartboost/sdk/impl/l4;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class g2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Executor backgroundExecutor;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final j7 factory;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final h2 reachability;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ba timeSource;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final sa uiPoster;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Executor networkExecutor;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final l4 eventTracker;

    /* renamed from: h */
    @NotNull
    public final String appId;

    public g2(@NotNull Executor backgroundExecutor, @NotNull j7 factory, @NotNull h2 reachability, @NotNull ba timeSource, @NotNull sa uiPoster, @NotNull Executor networkExecutor, @NotNull l4 eventTracker) {
        Intrinsics.checkNotNullParameter(backgroundExecutor, "backgroundExecutor");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(reachability, "reachability");
        Intrinsics.checkNotNullParameter(timeSource, "timeSource");
        Intrinsics.checkNotNullParameter(uiPoster, "uiPoster");
        Intrinsics.checkNotNullParameter(networkExecutor, "networkExecutor");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        this.backgroundExecutor = backgroundExecutor;
        this.factory = factory;
        this.reachability = reachability;
        this.timeSource = timeSource;
        this.uiPoster = uiPoster;
        this.networkExecutor = networkExecutor;
        this.eventTracker = eventTracker;
        this.appId = y2.b.b();
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    public final <T> void a(@NotNull c2<T> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        b7.d("Execute request: " + request.getCom.ss.ttvideoengine.model.VideoThumbInfo.KEY_URI java.lang.String(), null);
        this.networkExecutor.execute(new i7(this.backgroundExecutor, this.factory, this.reachability, this.timeSource, this.uiPoster, request, this.eventTracker));
    }
}
