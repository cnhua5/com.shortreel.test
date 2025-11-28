package com.chartboost.heliumsdk.ad;

import android.content.Context;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000bJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0007R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueueManager;", "", "()V", "placementToFullscreenAdQueues", "", "", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueue;", "autoStartQueues", "", "isSdkInitialized", "", "autoStartQueues$Helium_release", "queue", "context", "Landroid/content/Context;", HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME, "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChartboostMediationFullscreenAdQueueManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartboostMediationFullscreenAdQueueManager.kt\ncom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueueManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,51:1\n766#2:52\n857#2,2:53\n1855#2,2:55\n361#3,7:57\n*S KotlinDebug\n*F\n+ 1 ChartboostMediationFullscreenAdQueueManager.kt\ncom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdQueueManager\n*L\n28#1:52\n28#1:53,2\n28#1:55,2\n47#1:57,7\n*E\n"})
/* loaded from: classes4.dex */
public final class ChartboostMediationFullscreenAdQueueManager {

    @NotNull
    public static final ChartboostMediationFullscreenAdQueueManager INSTANCE = new ChartboostMediationFullscreenAdQueueManager();

    @NotNull
    private static final Map<String, ChartboostMediationFullscreenAdQueue> placementToFullscreenAdQueues = new LinkedHashMap();

    private ChartboostMediationFullscreenAdQueueManager() {
    }

    @JvmStatic
    @NotNull
    public static final ChartboostMediationFullscreenAdQueue queue(@NotNull Context context, @NotNull String placementName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Map<String, ChartboostMediationFullscreenAdQueue> map = placementToFullscreenAdQueues;
        ChartboostMediationFullscreenAdQueue chartboostMediationFullscreenAdQueue = map.get(placementName);
        if (chartboostMediationFullscreenAdQueue == null) {
            chartboostMediationFullscreenAdQueue = new ChartboostMediationFullscreenAdQueue(context, placementName);
            map.put(placementName, chartboostMediationFullscreenAdQueue);
        }
        return chartboostMediationFullscreenAdQueue;
    }

    public final void autoStartQueues$Helium_release(boolean isSdkInitialized) {
        Collection<ChartboostMediationFullscreenAdQueue> collectionValues = placementToFullscreenAdQueues.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((ChartboostMediationFullscreenAdQueue) obj).getIsRunning()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ChartboostMediationFullscreenAdQueue) it.next()).getNotifyQueueToAutoStart().onSdkInitAutoQueue(isSdkInitialized);
        }
    }
}
