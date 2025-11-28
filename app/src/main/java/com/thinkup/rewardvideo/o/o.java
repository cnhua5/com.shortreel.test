package com.thinkup.rewardvideo.o;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdMultipleLoadedListener;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUAdStatusInfo;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUEventInterface;
import com.thinkup.core.api.TUShowConfig;
import com.thinkup.core.common.mn.om.o.o;
import com.thinkup.core.common.n.mn;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.mmm;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.ono;
import com.thinkup.core.common.ooo.mo0;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.rewardvideo.api.TURewardVideoListener;
import com.thinkup.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class o {
    public static final String o = "o";
    private static Map<String, o> oo = new ConcurrentHashMap(3);
    private Context m;
    private String n;
    private final com.thinkup.core.common.om o0;

    /* renamed from: com.thinkup.rewardvideo.o.o$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ TUShowConfig m;
        final /* synthetic */ Map n;
        final /* synthetic */ com.thinkup.core.common.on.o o;
        final /* synthetic */ Activity o0;
        final /* synthetic */ TURewardVideoListener om;
        final /* synthetic */ long on;
        final /* synthetic */ TUEventInterface oo;

        /* renamed from: com.thinkup.rewardvideo.o.o$1$1 */
        public class RunnableC06271 implements Runnable {
            final /* synthetic */ String m;
            final /* synthetic */ CustomRewardVideoAdapter o;

            public RunnableC06271(CustomRewardVideoAdapter customRewardVideoAdapter, String str) {
                customRewardVideoAdapter = customRewardVideoAdapter;
                str = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                customRewardVideoAdapter.setScenario(str);
                o0m o0mVarN = o0n.m().n();
                if (o0mVarN != null) {
                    CustomRewardVideoAdapter customRewardVideoAdapter = customRewardVideoAdapter;
                    customRewardVideoAdapter.setAdDownloadListener(o0mVarN.createDataFetchListener(customRewardVideoAdapter, null, tUEventInterface));
                }
                if (customRewardVideoAdapter.isMixSplash()) {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    o.o(o.this, activity, customRewardVideoAdapter, tURewardVideoListener);
                } else {
                    CustomRewardVideoAdapter customRewardVideoAdapter2 = customRewardVideoAdapter;
                    Activity activity = activity;
                    o0n.m();
                    customRewardVideoAdapter2.internalShow(activity, null, new oo(new om(customRewardVideoAdapter2, o0n.m0o(), tURewardVideoListener), customRewardVideoAdapter.isMixFormatAd(), customRewardVideoAdapter.getAdRewardCallbackType()));
                }
                n0 trackingInfo = customRewardVideoAdapter.getTrackingInfo();
                com.thinkup.core.common.oo0.oo.o("4", trackingInfo, trackingInfo.oomn(), trackingInfo.oomm(), trackingInfo.mon(), trackingInfo.n0n(), 4, SystemClock.elapsedRealtime() - j);
            }
        }

        public AnonymousClass1(com.thinkup.core.common.on.o oVar, TUShowConfig tUShowConfig, Map map, Activity activity, TUEventInterface tUEventInterface, TURewardVideoListener tURewardVideoListener, long j) {
            oVar = oVar;
            tUShowConfig = tUShowConfig;
            map = map;
            activity = activity;
            tUEventInterface = tUEventInterface;
            tURewardVideoListener = tURewardVideoListener;
            j = j;
        }

        @Override // java.lang.Runnable
        public final void run() throws NumberFormatException {
            String scenarioId;
            String showCustomExt;
            n0 trackingInfo = oVar.oo().getTrackingInfo();
            long jCurrentTimeMillis = System.currentTimeMillis();
            TUShowConfig tUShowConfig = tUShowConfig;
            if (tUShowConfig != null) {
                scenarioId = tUShowConfig.getScenarioId();
                showCustomExt = tUShowConfig.getShowCustomExt();
                com.thinkup.core.common.ooo.o0m.o(tUShowConfig.getTUCustomContentResult(), trackingInfo);
            } else {
                scenarioId = "";
                showCustomExt = "";
            }
            if (trackingInfo != null) {
                trackingInfo.omo = o.this.o0.m0();
                trackingInfo.m0o = scenarioId;
                trackingInfo.omm(showCustomExt);
                trackingInfo.nm(o00.o(trackingInfo.oomn(), trackingInfo.mon(), jCurrentTimeMillis));
                mo0.o(o.this.m, trackingInfo);
                mo0.o((Map<String, Object>) map, trackingInfo);
                mo0.o(o.this.n, trackingInfo);
            }
            com.thinkup.core.common.o.o().o(o.this.m, oVar);
            com.thinkup.core.common.oo0.n.o(o.this.m).o(13, trackingInfo, oVar.oo().getUnitGroupInfo(), jCurrentTimeMillis);
            com.thinkup.core.common.ooo.o0.o().o(trackingInfo, oVar.oo().getUnitGroupInfo(), com.thinkup.core.common.ooo.o0.m);
            CustomRewardVideoAdapter customRewardVideoAdapter = (CustomRewardVideoAdapter) oVar.oo();
            Activity activity = activity;
            if (activity != null) {
                customRewardVideoAdapter.refreshActivityContext(activity);
            }
            o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.o.1.1
                final /* synthetic */ String m;
                final /* synthetic */ CustomRewardVideoAdapter o;

                public RunnableC06271(CustomRewardVideoAdapter customRewardVideoAdapter2, String scenarioId2) {
                    customRewardVideoAdapter = customRewardVideoAdapter2;
                    str = scenarioId2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    customRewardVideoAdapter.setScenario(str);
                    o0m o0mVarN = o0n.m().n();
                    if (o0mVarN != null) {
                        CustomRewardVideoAdapter customRewardVideoAdapter2 = customRewardVideoAdapter;
                        customRewardVideoAdapter2.setAdDownloadListener(o0mVarN.createDataFetchListener(customRewardVideoAdapter2, null, tUEventInterface));
                    }
                    if (customRewardVideoAdapter.isMixSplash()) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        o.o(o.this, activity, customRewardVideoAdapter, tURewardVideoListener);
                    } else {
                        CustomRewardVideoAdapter customRewardVideoAdapter22 = customRewardVideoAdapter;
                        Activity activity2 = activity;
                        o0n.m();
                        customRewardVideoAdapter22.internalShow(activity2, null, new oo(new om(customRewardVideoAdapter22, o0n.m0o(), tURewardVideoListener), customRewardVideoAdapter.isMixFormatAd(), customRewardVideoAdapter.getAdRewardCallbackType()));
                    }
                    n0 trackingInfo2 = customRewardVideoAdapter.getTrackingInfo();
                    com.thinkup.core.common.oo0.oo.o("4", trackingInfo2, trackingInfo2.oomn(), trackingInfo2.oomm(), trackingInfo2.mon(), trackingInfo2.n0n(), 4, SystemClock.elapsedRealtime() - j);
                }
            });
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.o$2 */
    public class AnonymousClass2 implements o.InterfaceC0529o {
        final /* synthetic */ TURewardVideoListener m;
        final /* synthetic */ Activity n;
        final /* synthetic */ CustomRewardVideoAdapter o;

        /* renamed from: com.thinkup.rewardvideo.o.o$2$1 */
        public class AnonymousClass1 extends oo {
            final /* synthetic */ Activity o;

            /* renamed from: com.thinkup.rewardvideo.o.o$2$1$1 */
            public class RunnableC06281 implements Runnable {
                public RunnableC06281() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (AnonymousClass2.this.n.isFinishing()) {
                        return;
                    }
                    activity.finish();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(om omVar, boolean z, int i, Activity activity) {
                super(omVar, z, i);
                activity = activity;
            }

            @Override // com.thinkup.rewardvideo.o.o0, com.thinkup.core.api.TUCommonImpressionListener
            public final void onAdDismiss() {
                o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.o.2.1.1
                    public RunnableC06281() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (AnonymousClass2.this.n.isFinishing()) {
                            return;
                        }
                        activity.finish();
                    }
                });
                super.onAdDismiss();
            }
        }

        public AnonymousClass2(CustomRewardVideoAdapter customRewardVideoAdapter, TURewardVideoListener tURewardVideoListener, Activity activity) {
            this.o = customRewardVideoAdapter;
            this.m = tURewardVideoListener;
            this.n = activity;
        }

        @Override // com.thinkup.core.common.mn.om.o.o.InterfaceC0529o
        public final void o(Activity activity, ViewGroup viewGroup) {
            CustomRewardVideoAdapter customRewardVideoAdapter = this.o;
            o0n.m();
            customRewardVideoAdapter.internalShow(activity, viewGroup, new oo(new om(customRewardVideoAdapter, o0n.m0o(), this.m), this.o.isMixFormatAd(), this.o.getAdRewardCallbackType()) { // from class: com.thinkup.rewardvideo.o.o.2.1
                final /* synthetic */ Activity o;

                /* renamed from: com.thinkup.rewardvideo.o.o$2$1$1 */
                public class RunnableC06281 implements Runnable {
                    public RunnableC06281() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (AnonymousClass2.this.n.isFinishing()) {
                            return;
                        }
                        activity.finish();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(om omVar, boolean z, int i, Activity activity2) {
                    super(omVar, z, i);
                    activity = activity2;
                }

                @Override // com.thinkup.rewardvideo.o.o0, com.thinkup.core.api.TUCommonImpressionListener
                public final void onAdDismiss() {
                    o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.o.2.1.1
                        public RunnableC06281() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (AnonymousClass2.this.n.isFinishing()) {
                                return;
                            }
                            activity.finish();
                        }
                    });
                    super.onAdDismiss();
                }
            });
        }
    }

    private o(Context context, String str) {
        this.m = context.getApplicationContext();
        this.n = str;
        this.o0 = com.thinkup.core.common.om.o(context, str, "1");
    }

    public static o o(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        o oVar = oo.get(str);
        if (oVar != null) {
            return oVar;
        }
        synchronized (o.class) {
            if (oVar == null) {
                try {
                    oVar = new o(context, str);
                    oo.put(str, oVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oVar;
    }

    public final synchronized void o(Activity activity, TUShowConfig tUShowConfig, TURewardVideoListener tURewardVideoListener, TUEventInterface tUEventInterface, Map<String, Object> map) {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ono onoVar = new ono();
            onoVar.o(map);
            if (tUShowConfig != null) {
                onoVar.o(tUShowConfig.getTUAdInfo());
            }
            com.thinkup.core.common.om omVar = this.o0;
            if (omVar != null) {
                onoVar.o(omVar.mo());
            }
            com.thinkup.core.common.on.o oVarM = this.o0.m((Context) activity, false, true, onoVar);
            if (oVarM != null && (oVarM.oo() instanceof CustomRewardVideoAdapter)) {
                this.o0.o(oVarM);
                oVarM.o(oVarM.n() + 1);
                com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.rewardvideo.o.o.1
                    final /* synthetic */ TUShowConfig m;
                    final /* synthetic */ Map n;
                    final /* synthetic */ com.thinkup.core.common.on.o o;
                    final /* synthetic */ Activity o0;
                    final /* synthetic */ TURewardVideoListener om;
                    final /* synthetic */ long on;
                    final /* synthetic */ TUEventInterface oo;

                    /* renamed from: com.thinkup.rewardvideo.o.o$1$1 */
                    public class RunnableC06271 implements Runnable {
                        final /* synthetic */ String m;
                        final /* synthetic */ CustomRewardVideoAdapter o;

                        public RunnableC06271(CustomRewardVideoAdapter customRewardVideoAdapter2, String scenarioId2) {
                            customRewardVideoAdapter = customRewardVideoAdapter2;
                            str = scenarioId2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            customRewardVideoAdapter.setScenario(str);
                            o0m o0mVarN = o0n.m().n();
                            if (o0mVarN != null) {
                                CustomRewardVideoAdapter customRewardVideoAdapter2 = customRewardVideoAdapter;
                                customRewardVideoAdapter2.setAdDownloadListener(o0mVarN.createDataFetchListener(customRewardVideoAdapter2, null, tUEventInterface));
                            }
                            if (customRewardVideoAdapter.isMixSplash()) {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                o.o(o.this, activity, customRewardVideoAdapter, tURewardVideoListener);
                            } else {
                                CustomRewardVideoAdapter customRewardVideoAdapter22 = customRewardVideoAdapter;
                                Activity activity2 = activity;
                                o0n.m();
                                customRewardVideoAdapter22.internalShow(activity2, null, new oo(new om(customRewardVideoAdapter22, o0n.m0o(), tURewardVideoListener), customRewardVideoAdapter.isMixFormatAd(), customRewardVideoAdapter.getAdRewardCallbackType()));
                            }
                            n0 trackingInfo2 = customRewardVideoAdapter.getTrackingInfo();
                            com.thinkup.core.common.oo0.oo.o("4", trackingInfo2, trackingInfo2.oomn(), trackingInfo2.oomm(), trackingInfo2.mon(), trackingInfo2.n0n(), 4, SystemClock.elapsedRealtime() - j);
                        }
                    }

                    public AnonymousClass1(com.thinkup.core.common.on.o oVarM2, TUShowConfig tUShowConfig2, Map map2, Activity activity2, TUEventInterface tUEventInterface2, TURewardVideoListener tURewardVideoListener2, long jElapsedRealtime2) {
                        oVar = oVarM2;
                        tUShowConfig = tUShowConfig2;
                        map = map2;
                        activity = activity2;
                        tUEventInterface = tUEventInterface2;
                        tURewardVideoListener = tURewardVideoListener2;
                        j = jElapsedRealtime2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() throws NumberFormatException {
                        String scenarioId2;
                        String showCustomExt;
                        n0 trackingInfo = oVar.oo().getTrackingInfo();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        TUShowConfig tUShowConfig2 = tUShowConfig;
                        if (tUShowConfig2 != null) {
                            scenarioId2 = tUShowConfig2.getScenarioId();
                            showCustomExt = tUShowConfig.getShowCustomExt();
                            com.thinkup.core.common.ooo.o0m.o(tUShowConfig.getTUCustomContentResult(), trackingInfo);
                        } else {
                            scenarioId2 = "";
                            showCustomExt = "";
                        }
                        if (trackingInfo != null) {
                            trackingInfo.omo = o.this.o0.m0();
                            trackingInfo.m0o = scenarioId2;
                            trackingInfo.omm(showCustomExt);
                            trackingInfo.nm(o00.o(trackingInfo.oomn(), trackingInfo.mon(), jCurrentTimeMillis));
                            mo0.o(o.this.m, trackingInfo);
                            mo0.o((Map<String, Object>) map, trackingInfo);
                            mo0.o(o.this.n, trackingInfo);
                        }
                        com.thinkup.core.common.o.o().o(o.this.m, oVar);
                        com.thinkup.core.common.oo0.n.o(o.this.m).o(13, trackingInfo, oVar.oo().getUnitGroupInfo(), jCurrentTimeMillis);
                        com.thinkup.core.common.ooo.o0.o().o(trackingInfo, oVar.oo().getUnitGroupInfo(), com.thinkup.core.common.ooo.o0.m);
                        CustomRewardVideoAdapter customRewardVideoAdapter2 = (CustomRewardVideoAdapter) oVar.oo();
                        Activity activity2 = activity;
                        if (activity2 != null) {
                            customRewardVideoAdapter2.refreshActivityContext(activity2);
                        }
                        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.o.1.1
                            final /* synthetic */ String m;
                            final /* synthetic */ CustomRewardVideoAdapter o;

                            public RunnableC06271(CustomRewardVideoAdapter customRewardVideoAdapter22, String scenarioId22) {
                                customRewardVideoAdapter = customRewardVideoAdapter22;
                                str = scenarioId22;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                customRewardVideoAdapter.setScenario(str);
                                o0m o0mVarN = o0n.m().n();
                                if (o0mVarN != null) {
                                    CustomRewardVideoAdapter customRewardVideoAdapter22 = customRewardVideoAdapter;
                                    customRewardVideoAdapter22.setAdDownloadListener(o0mVarN.createDataFetchListener(customRewardVideoAdapter22, null, tUEventInterface));
                                }
                                if (customRewardVideoAdapter.isMixSplash()) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    o.o(o.this, activity, customRewardVideoAdapter, tURewardVideoListener);
                                } else {
                                    CustomRewardVideoAdapter customRewardVideoAdapter222 = customRewardVideoAdapter;
                                    Activity activity22 = activity;
                                    o0n.m();
                                    customRewardVideoAdapter222.internalShow(activity22, null, new oo(new om(customRewardVideoAdapter222, o0n.m0o(), tURewardVideoListener), customRewardVideoAdapter.isMixFormatAd(), customRewardVideoAdapter.getAdRewardCallbackType()));
                                }
                                n0 trackingInfo2 = customRewardVideoAdapter.getTrackingInfo();
                                com.thinkup.core.common.oo0.oo.o("4", trackingInfo2, trackingInfo2.oomn(), trackingInfo2.oomm(), trackingInfo2.mon(), trackingInfo2.n0n(), 4, SystemClock.elapsedRealtime() - j);
                            }
                        });
                    }
                });
            } else {
                if (this.o0.o((TUAdStatusInfo) null, 7)) {
                    o(o0n.m().mon(), 7, null, null, null, map2, null);
                }
                AdError errorCode = ErrorCode.getErrorCode(ErrorCode.noADError, "", "No Cache.");
                if (tURewardVideoListener2 != null) {
                    tURewardVideoListener2.onRewardedVideoAdPlayFailed(errorCode, mn.o((TUBaseAdAdapter) null));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private ono o(TUShowConfig tUShowConfig, Map<String, Object> map) {
        ono onoVar = new ono();
        onoVar.o(map);
        if (tUShowConfig != null) {
            onoVar.o(tUShowConfig.getTUAdInfo());
        }
        com.thinkup.core.common.om omVar = this.o0;
        if (omVar != null) {
            onoVar.o(omVar.mo());
        }
        return onoVar;
    }

    public final void o(Context context, int i, com.thinkup.core.common.n.o oVar, com.thinkup.core.common.n.n nVar, TUAdMultipleLoadedListener tUAdMultipleLoadedListener, Map<String, Object> map, TUAdRequest tUAdRequest) {
        mmm mmmVar = new mmm();
        mmmVar.o(context);
        mmmVar.o(tUAdRequest);
        mmmVar.n = i;
        mmmVar.o0 = nVar;
        mmmVar.om = tUAdMultipleLoadedListener;
        if (map != null) {
            try {
                mmmVar.on = new HashMap(map);
            } catch (Throwable unused) {
            }
        }
        if (tUAdRequest != null) {
            mmmVar.n0 = tUAdRequest.getTUAdxBidFloorInfo();
        }
        this.o0.m(this.m, "1", this.n, mmmVar, oVar);
    }

    public final List<TUAdInfo> o(Context context) {
        com.thinkup.core.common.om omVar = this.o0;
        if (omVar != null) {
            return omVar.o(context);
        }
        return null;
    }

    public final TUAdStatusInfo o(Context context, Map<String, Object> map) {
        com.thinkup.core.common.om omVar = this.o0;
        if (omVar != null) {
            return omVar.o(context, map);
        }
        return null;
    }

    private void o(Activity activity, CustomRewardVideoAdapter customRewardVideoAdapter, TURewardVideoListener tURewardVideoListener) {
        com.thinkup.core.basead.m.o oVar = new com.thinkup.core.basead.m.o();
        o0mm unitGroupInfo = customRewardVideoAdapter.getUnitGroupInfo();
        if (unitGroupInfo == null) {
            return;
        }
        com.thinkup.core.common.mn.n.o.o oVarO = com.thinkup.basead.mixad.m.m.o(customRewardVideoAdapter, null);
        if (!(oVarO instanceof com.thinkup.core.common.mn.n.o.oo)) {
            AdError errorCode = ErrorCode.getErrorCode(ErrorCode.noADError, "", "create reward video bridge with unknow error.");
            if (tURewardVideoListener != null) {
                tURewardVideoListener.onRewardedVideoAdPlayFailed(errorCode, mn.o((TUBaseAdAdapter) null));
                return;
            }
            return;
        }
        oVar.o0 = com.thinkup.core.common.om.o(this.n, unitGroupInfo.onn(), String.valueOf(unitGroupInfo.n0()));
        ((com.thinkup.core.common.mn.n.o.oo) oVarO).o(activity, oVar, new AnonymousClass2(customRewardVideoAdapter, tURewardVideoListener, activity));
    }

    public static /* synthetic */ void o(o oVar, Activity activity, CustomRewardVideoAdapter customRewardVideoAdapter, TURewardVideoListener tURewardVideoListener) {
        com.thinkup.core.basead.m.o oVar2 = new com.thinkup.core.basead.m.o();
        o0mm unitGroupInfo = customRewardVideoAdapter.getUnitGroupInfo();
        if (unitGroupInfo != null) {
            com.thinkup.core.common.mn.n.o.o oVarO = com.thinkup.basead.mixad.m.m.o(customRewardVideoAdapter, null);
            if (!(oVarO instanceof com.thinkup.core.common.mn.n.o.oo)) {
                AdError errorCode = ErrorCode.getErrorCode(ErrorCode.noADError, "", "create reward video bridge with unknow error.");
                if (tURewardVideoListener != null) {
                    tURewardVideoListener.onRewardedVideoAdPlayFailed(errorCode, mn.o((TUBaseAdAdapter) null));
                    return;
                }
                return;
            }
            oVar2.o0 = com.thinkup.core.common.om.o(oVar.n, unitGroupInfo.onn(), String.valueOf(unitGroupInfo.n0()));
            ((com.thinkup.core.common.mn.n.o.oo) oVarO).o(activity, oVar2, oVar.new AnonymousClass2(customRewardVideoAdapter, tURewardVideoListener, activity));
        }
    }
}
