package com.chartboost.sdk.impl;

import com.ss.ttvideoengine.model.VideoThumbInfo;
import com.thinkup.core.o0.n0;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p100Oo00Oo00.C1147oOooooOooo;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\bR\u0011\u0010\u0016\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\bR\u0011\u0010\u0018\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000bR\u0011\u0010\u001c\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010 \u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/chartboost/sdk/impl/e4;", "", "LOo00ɆOo00θɆ/oOoooĚoOoooюĚ;", NativeAdPresenter.DOWNLOAD, "<init>", "(LOo00ɆOo00θɆ/oOoooĚoOoooюĚ;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LOo00ɆOo00θɆ/oOoooĚoOoooюĚ;", "()LOo00ɆOo00θɆ/oOoooĚoOoooюĚ;", "f", VideoThumbInfo.KEY_URI, "b", "id", "d", "state", "", "e", "()J", n0.o.non, "", "c", "()F", "percentDownloaded", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.e4, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class DownloadWrapper {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final C1147oOooooOooo download;

    public DownloadWrapper(@NotNull C1147oOooooOooo download) {
        Intrinsics.checkNotNullParameter(download, "download");
        this.download = download;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final C1147oOooooOooo getDownload() {
        return this.download;
    }

    @NotNull
    public final String b() {
        String str = this.download.f2728oOooOoOooO.f11291oOOoooOOoo;
        Intrinsics.checkNotNullExpressionValue(str, "download.request.id");
        return str;
    }

    public final float c() {
        return this.download.m2144oOooooOooo();
    }

    public final int d() {
        return this.download.f2729oOooooOooo;
    }

    public final long e() {
        return this.download.f2726oOOoooOOoo;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DownloadWrapper) && Intrinsics.areEqual(this.download, ((DownloadWrapper) other).download);
    }

    @NotNull
    public final String f() {
        String string = this.download.f2728oOooOoOooO.f11285O000oO000o.toString();
        Intrinsics.checkNotNullExpressionValue(string, "download.request.uri.toString()");
        return string;
    }

    public int hashCode() {
        return this.download.hashCode();
    }

    @NotNull
    public String toString() {
        return "DownloadWrapper(download=" + this.download + ')';
    }
}
