package com.chartboost.sdk.impl;

import com.google.android.exoplayer2.offline.C4901oOooooOooo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p100Oo00Oo00.C1147oOooooOooo;
import p100Oo00Oo00.oOoOoOoO;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0005H\u0000¢\u0006\u0004\b\u0003\u0010\u0006\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"LOo00ɆOo00θɆ/oOoOŞoOoO๓Ş;", "", "Lcom/chartboost/sdk/impl/e4;", "a", "(LOo00ɆOo00θɆ/oOoOŞoOoO๓Ş;)Ljava/util/List;", "Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;", "(Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;)Ljava/util/List;", "", "id", "(Lcom/google/android/exoplayer2/offline/oOoooĚoOoooюĚ;Ljava/lang/String;)Lcom/chartboost/sdk/impl/e4;", "ChartboostMonetization-9.8.3_productionRelease"}, k = 2, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class bb {
    @NotNull
    public static final List<DownloadWrapper> a(@NotNull oOoOoOoO oooooooo) {
        Intrinsics.checkNotNullParameter(oooooooo, "<this>");
        ArrayList arrayList = new ArrayList();
        while (oooooooo.moveToNext()) {
            C1147oOooooOooo download = oooooooo.getDownload();
            Intrinsics.checkNotNullExpressionValue(download, "download");
            arrayList.add(f4.a(download));
        }
        return arrayList;
    }

    @Nullable
    public static final DownloadWrapper a(@NotNull C4901oOooooOooo c4901oOooooOooo, @NotNull String id) {
        Intrinsics.checkNotNullParameter(c4901oOooooOooo, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        C1147oOooooOooo download = c4901oOooooOooo.m9571O00ooO00oo().getDownload(id);
        if (download != null) {
            return f4.a(download);
        }
        return null;
    }

    @NotNull
    public static final List<DownloadWrapper> a(@NotNull C4901oOooooOooo c4901oOooooOooo) {
        Intrinsics.checkNotNullParameter(c4901oOooooOooo, "<this>");
        oOoOoOoO downloads = c4901oOooooOooo.m9571O00ooO00oo().getDownloads(new int[0]);
        Intrinsics.checkNotNullExpressionValue(downloads, "downloadIndex.getDownloads()");
        return a(downloads);
    }
}
