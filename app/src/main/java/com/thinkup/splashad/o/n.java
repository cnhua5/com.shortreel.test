package com.thinkup.splashad.o;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.ITUBaseAdAdapter;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdMultipleLoadedListener;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUAdStatusInfo;
import com.thinkup.core.api.TUEventInterface;
import com.thinkup.core.api.TUNativeAdCustomRender;
import com.thinkup.core.api.TUNetworkConfirmInfo;
import com.thinkup.core.api.TUShowConfig;
import com.thinkup.core.common.mn.o0.o;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on;
import com.thinkup.core.common.on.mmm;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.ono;
import com.thinkup.core.common.ooo.mo0;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.core.common.ooo.o0m;
import com.thinkup.splashad.api.TUSplashSkipAdListener;
import com.thinkup.splashad.api.TUSplashSkipInfo;
import com.thinkup.splashad.unitgroup.api.CustomSplashAdapter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class n {
    private static Map<String, n> o0 = new ConcurrentHashMap(3);
    private String m;
    private com.thinkup.core.common.om n;
    private Context o;

    /* renamed from: com.thinkup.splashad.o.n$2, reason: invalid class name */
    public class AnonymousClass2 extends com.thinkup.core.common.mn.oo.o {
        final /* synthetic */ boolean[] m;
        final /* synthetic */ om o;

        public AnonymousClass2(om omVar, boolean[] zArr) {
            this.o = omVar;
            this.m = zArr;
        }

        @Override // com.thinkup.core.common.mn.oo.o, com.thinkup.core.common.mn.oo.o.m
        public final void onAdClicked(View view) {
            om omVar = this.o;
            if (omVar != null) {
                omVar.onSplashAdClicked();
            }
        }

        @Override // com.thinkup.core.common.mn.oo.o, com.thinkup.core.common.mn.oo.o.m
        public final void onAdImpressed() {
            boolean[] zArr = this.m;
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            om omVar = this.o;
            if (omVar != null) {
                omVar.onSplashAdShow();
            }
        }

        @Override // com.thinkup.core.common.mn.oo.o, com.thinkup.core.common.mn.oo.o.m
        public final void onAdVideoEnd() {
        }

        @Override // com.thinkup.core.common.mn.oo.o, com.thinkup.core.common.mn.oo.o.m
        public final void onAdVideoStart() {
        }

        @Override // com.thinkup.core.common.mn.oo.o, com.thinkup.core.common.mn.oo.o.m
        public final void onClose() {
            om omVar = this.o;
            if (omVar != null) {
                omVar.onSplashAdDismiss();
            }
        }

        @Override // com.thinkup.core.common.mn.oo.o, com.thinkup.core.common.mn.oo.o.m
        public final void onDeeplinkCallback(boolean z) {
            om omVar = this.o;
            if (omVar != null) {
                omVar.onDeeplinkCallback(z);
            }
        }

        @Override // com.thinkup.core.common.mn.oo.o, com.thinkup.core.common.mn.oo.o.m
        public final void onDownloadConfirmCallback(Context context, View view, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
            om omVar = this.o;
            if (omVar != null) {
                omVar.onDownloadConfirm(context, tUNetworkConfirmInfo);
            }
        }

        @Override // com.thinkup.core.common.mn.oo.o, com.thinkup.core.common.mn.oo.o.m
        public final void onVideoError(String str, String str2) {
            om omVar = this.o;
            if (omVar != null) {
                omVar.o(99);
                this.o.onSplashAdShowFail(ErrorCode.getErrorCode("", str, str2));
                this.o.onSplashAdDismiss();
            }
        }
    }

    /* renamed from: com.thinkup.splashad.o.n$3, reason: invalid class name */
    public class AnonymousClass3 implements com.thinkup.core.common.mn.m.o.m {
        final /* synthetic */ oo o;

        public AnonymousClass3(oo ooVar) {
            this.o = ooVar;
        }

        @Override // com.thinkup.core.common.mn.m.o.m
        public final void o(int i) {
            this.o.o(i);
            this.o.onAdDismiss();
        }
    }

    /* renamed from: com.thinkup.splashad.o.n$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ oo o;

        public AnonymousClass4(oo ooVar) {
            this.o = ooVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.o.onAdImpression();
        }
    }

    private n(Context context, String str) {
        this.o = context.getApplicationContext();
        this.m = str;
        com.thinkup.core.common.om omVarO = com.thinkup.core.common.om.o(context, str, "4");
        this.n = omVarO;
        omVarO.o(new o0());
    }

    public static n o(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        n nVar = o0.get(str);
        if (nVar != null) {
            return nVar;
        }
        synchronized (n.class) {
            if (nVar == null) {
                try {
                    nVar = new n(context, str);
                    o0.put(str, nVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return nVar;
    }

    public final void o(Context context, m mVar, TUAdMultipleLoadedListener tUAdMultipleLoadedListener, int i, boolean z, int i2, com.thinkup.core.common.n.n nVar, Map<String, Object> map, TUAdRequest tUAdRequest, long j, long j2) {
        mmm mmmVar = new mmm();
        mmmVar.o(context);
        mmmVar.o(tUAdRequest);
        mmmVar.nm = j;
        mmmVar.nn = j2;
        mmmVar.m0 = i;
        mmmVar.mm = z;
        mmmVar.n = i2;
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
        com.thinkup.core.common.om omVar = this.n;
        if (omVar != null) {
            omVar.m(this.o, "4", this.m, mmmVar, mVar);
        }
    }

    public final void o() {
        com.thinkup.core.common.om omVar = this.n;
        if (omVar != null) {
            omVar.mm();
        }
    }

    public final synchronized void o(final Activity activity, final ViewGroup viewGroup, final o oVar, final TUEventInterface tUEventInterface, final TUSplashSkipInfo tUSplashSkipInfo, final TUShowConfig tUShowConfig, final Map<String, Object> map, final TUNativeAdCustomRender tUNativeAdCustomRender) {
        try {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            ono onoVar = new ono();
            onoVar.o(map);
            if (tUShowConfig != null) {
                onoVar.o(tUShowConfig.getTUAdInfo());
            }
            com.thinkup.core.common.om omVar = this.n;
            if (omVar != null) {
                onoVar.o(omVar.mo());
            }
            final com.thinkup.core.common.on.o oVarM = this.n.m((Context) activity, false, true, onoVar);
            if (oVarM == null) {
                Log.e(mo.o0n, "Splash No Cache.");
                return;
            }
            if (oVarM.oo() instanceof CustomSplashAdapter) {
                this.n.o(oVarM);
                oVarM.o(oVarM.n() + 1);
                com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.splashad.o.n.1
                    @Override // java.lang.Runnable
                    public final void run() throws NumberFormatException {
                        String scenarioId;
                        String showCustomExt;
                        final CustomSplashAdapter customSplashAdapter = (CustomSplashAdapter) oVarM.oo();
                        Activity activity2 = activity;
                        if (activity2 != null) {
                            customSplashAdapter.refreshActivityContext(activity2);
                        }
                        final n0 trackingInfo = oVarM.oo().getTrackingInfo();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        TUShowConfig tUShowConfig2 = tUShowConfig;
                        if (tUShowConfig2 != null) {
                            scenarioId = tUShowConfig2.getScenarioId();
                            showCustomExt = tUShowConfig.getShowCustomExt();
                            o0m.o(tUShowConfig.getTUCustomContentResult(), trackingInfo);
                        } else {
                            scenarioId = "";
                            showCustomExt = "";
                        }
                        if (trackingInfo != null) {
                            trackingInfo.omo = n.this.n.m0();
                            trackingInfo.m0o = scenarioId;
                            trackingInfo.omm(showCustomExt);
                            trackingInfo.nm(o00.o(trackingInfo.oomn(), trackingInfo.mon(), jCurrentTimeMillis));
                            mo0.o(n.this.o, trackingInfo);
                            mo0.o((Map<String, Object>) map, trackingInfo);
                            mo0.o(n.this.m, trackingInfo);
                        }
                        com.thinkup.core.common.o.o().o(n.this.o, oVarM);
                        com.thinkup.core.common.oo0.n.o(n.this.o).o(13, trackingInfo, customSplashAdapter.getUnitGroupInfo(), jCurrentTimeMillis);
                        com.thinkup.core.common.ooo.o0.o().o(trackingInfo, customSplashAdapter.getUnitGroupInfo(), com.thinkup.core.common.ooo.o0.m);
                        o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.o.n.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.thinkup.core.common.n.o0m o0mVarN = o0n.m().n();
                                if (o0mVarN != null) {
                                    CustomSplashAdapter customSplashAdapter2 = customSplashAdapter;
                                    customSplashAdapter2.setAdDownloadListener(o0mVarN.createDataFetchListener(customSplashAdapter2, null, tUEventInterface));
                                }
                                TUSplashSkipInfo tUSplashSkipInfo2 = tUSplashSkipInfo;
                                boolean z = tUSplashSkipInfo2 != null && tUSplashSkipInfo2.canUseCustomSkipView();
                                boolean zIsSupportCustomSkipView = customSplashAdapter.isSupportCustomSkipView();
                                if (z && zIsSupportCustomSkipView) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    tUSplashSkipInfo.setContainer(viewGroup);
                                    customSplashAdapter.setSplashSkipInfo(tUSplashSkipInfo);
                                }
                                final om omVar2 = new om(customSplashAdapter, oVar);
                                if (customSplashAdapter.isMixNative()) {
                                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                    n.o(n.this, customSplashAdapter, activity, viewGroup, omVar2, z, oVarM, trackingInfo, tUNativeAdCustomRender);
                                } else if (customSplashAdapter.isMixBanner()) {
                                    AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                                    n.o(n.this, customSplashAdapter, activity, viewGroup, omVar2, z, trackingInfo);
                                } else {
                                    CustomSplashAdapter customSplashAdapter3 = customSplashAdapter;
                                    AnonymousClass1 anonymousClass14 = AnonymousClass1.this;
                                    customSplashAdapter3.internalShow(activity, viewGroup, new oo(omVar2));
                                }
                                n0 trackingInfo2 = customSplashAdapter.getTrackingInfo();
                                com.thinkup.core.common.oo0.oo.o("4", trackingInfo2, trackingInfo2.oomn(), trackingInfo2.oomm(), trackingInfo2.mon(), trackingInfo2.n0n(), 4, SystemClock.elapsedRealtime() - jElapsedRealtime);
                                if (!z) {
                                    if (tUSplashSkipInfo != null) {
                                        Log.e(mo.o0n, "This AdSource does't support 'Custom SkipView' or 'SkipView' is null.");
                                    }
                                } else {
                                    TUSplashSkipAdListener tUSplashSkipAdListener = tUSplashSkipInfo.getTUSplashSkipAdListener();
                                    if (tUSplashSkipAdListener != null) {
                                        tUSplashSkipAdListener.isSupportCustomSkipView(zIsSupportCustomSkipView);
                                    }
                                    if (zIsSupportCustomSkipView) {
                                        tUSplashSkipInfo.getSkipView().setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.splashad.o.n.1.1.1
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                om omVar3 = omVar2;
                                                if (omVar3 != null) {
                                                    omVar3.o(2);
                                                    omVar2.onSplashAdDismiss();
                                                }
                                            }
                                        });
                                    }
                                }
                            }
                        });
                    }
                });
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
        com.thinkup.core.common.om omVar = this.n;
        if (omVar != null) {
            onoVar.o(omVar.mo());
        }
        return onoVar;
    }

    public final List<TUAdInfo> o(Context context) {
        return this.n.o(context);
    }

    public final TUAdStatusInfo o(Context context, Map<String, Object> map) {
        return this.n.o(context, map);
    }

    private boolean o(TUAdStatusInfo tUAdStatusInfo, int i) {
        return this.n.o(tUAdStatusInfo, i);
    }

    public final on o(String str) {
        return this.n.m(str);
    }

    public final com.thinkup.core.common.on.o o(Context context, ono onoVar) {
        return this.n.m(context, false, false, onoVar);
    }

    private void o(CustomSplashAdapter customSplashAdapter, Activity activity, ViewGroup viewGroup, om omVar, boolean z, com.thinkup.core.common.on.o oVar, n0 n0Var, TUNativeAdCustomRender tUNativeAdCustomRender) {
        BaseAd baseAdOm = oVar.om();
        if (baseAdOm == null) {
            if (omVar != null) {
                omVar.o(99);
                omVar.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", "showThirdPartyNativeSplash fail, no ad cache."));
                omVar.onSplashAdDismiss();
                return;
            }
            return;
        }
        try {
            com.thinkup.core.common.mn.n.o.o oVarO = com.thinkup.basead.mixad.m.m.o(customSplashAdapter, new o.C0528o().o(activity).o(n0Var).o(baseAdOm).o(z).o(tUNativeAdCustomRender).o(new AnonymousClass2(omVar, new boolean[]{false})).o());
            if (!(oVarO instanceof com.thinkup.core.common.mn.n.o.om)) {
                o(omVar, null, "", "Failed to show mixed native splash ad：create splash bridge with an unknown error.");
                return;
            }
            Object objO = ((com.thinkup.core.common.mn.n.o.om) oVarO).o();
            if (!(objO instanceof View)) {
                o(omVar, null, "", "Failed to show mixed native splash ad: failed to create splash view.");
                return;
            }
            View view = (View) objO;
            mon.o(view);
            ViewGroup customAdContainer = baseAdOm.getCustomAdContainer();
            if (customAdContainer != null) {
                mon.o((View) customAdContainer);
                customAdContainer.addView(view);
                view = customAdContainer;
            }
            viewGroup.addView(view);
            if (objO instanceof com.thinkup.core.common.mn.oo.o.om) {
                ((com.thinkup.core.common.mn.oo.o.om) objO).registerNativeAdContainer(viewGroup);
                ((com.thinkup.core.common.mn.oo.o.om) objO).handleFullScreenClick(customAdContainer);
            }
        } catch (Throwable th) {
            o(omVar, null, "", "Failed to show mixed native splash ad： ".concat(String.valueOf(th)));
        }
    }

    private void o(CustomSplashAdapter customSplashAdapter, Activity activity, ViewGroup viewGroup, om omVar, boolean z, n0 n0Var) {
        oo ooVar = new oo(omVar);
        try {
            customSplashAdapter.internalShow(activity, viewGroup, ooVar);
            com.thinkup.core.common.mn.o0.o oVarO = new o.C0528o().o(activity.getApplicationContext()).o(n0Var).o(z).o(new AnonymousClass3(ooVar)).o();
            com.thinkup.core.common.mn.n.o.o oVarO2 = com.thinkup.basead.mixad.m.m.o(customSplashAdapter, oVarO);
            if (!(oVarO2 instanceof com.thinkup.core.common.mn.n.o.om)) {
                o(null, ooVar, "", "Failed to show mixed banner splash ad: create splash bridge with unknow error.");
                return;
            }
            Object objM = ((com.thinkup.core.common.mn.n.o.om) oVarO2).m();
            if (!(objM instanceof View)) {
                o(null, ooVar, "", "Failed to show mixed banner splash ad: failed to get banner view.");
                return;
            }
            View view = (View) objM;
            mon.o(view);
            viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
            ITUBaseAdAdapter iTUBaseAdAdapterOm = oVarO.om();
            if (iTUBaseAdAdapterOm == null || iTUBaseAdAdapterOm.supportImpressionCallback()) {
                return;
            }
            view.post(new AnonymousClass4(ooVar));
        } catch (Throwable th) {
            o(null, ooVar, "", "Failed to show mixed banner splash ad: ".concat(String.valueOf(th)));
        }
    }

    private static void o(om omVar, oo ooVar, String str, String str2) {
        if (omVar != null) {
            omVar.o(99);
            omVar.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, str, str2));
            omVar.onSplashAdDismiss();
        }
        if (ooVar != null) {
            ooVar.o(99);
            ooVar.onAdShowFail(str, str2);
            ooVar.onAdDismiss();
        }
    }

    public static /* synthetic */ void o(n nVar, CustomSplashAdapter customSplashAdapter, Activity activity, ViewGroup viewGroup, om omVar, boolean z, com.thinkup.core.common.on.o oVar, n0 n0Var, TUNativeAdCustomRender tUNativeAdCustomRender) {
        BaseAd baseAdOm = oVar.om();
        if (baseAdOm == null) {
            omVar.o(99);
            omVar.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", "showThirdPartyNativeSplash fail, no ad cache."));
            omVar.onSplashAdDismiss();
            return;
        }
        try {
            com.thinkup.core.common.mn.n.o.o oVarO = com.thinkup.basead.mixad.m.m.o(customSplashAdapter, new o.C0528o().o(activity).o(n0Var).o(baseAdOm).o(z).o(tUNativeAdCustomRender).o(nVar.new AnonymousClass2(omVar, new boolean[]{false})).o());
            if (!(oVarO instanceof com.thinkup.core.common.mn.n.o.om)) {
                o(omVar, null, "", "Failed to show mixed native splash ad：create splash bridge with an unknown error.");
                return;
            }
            Object objO = ((com.thinkup.core.common.mn.n.o.om) oVarO).o();
            if (!(objO instanceof View)) {
                o(omVar, null, "", "Failed to show mixed native splash ad: failed to create splash view.");
                return;
            }
            View view = (View) objO;
            mon.o(view);
            ViewGroup customAdContainer = baseAdOm.getCustomAdContainer();
            if (customAdContainer != null) {
                mon.o((View) customAdContainer);
                customAdContainer.addView(view);
                view = customAdContainer;
            }
            viewGroup.addView(view);
            if (objO instanceof com.thinkup.core.common.mn.oo.o.om) {
                ((com.thinkup.core.common.mn.oo.o.om) objO).registerNativeAdContainer(viewGroup);
                ((com.thinkup.core.common.mn.oo.o.om) objO).handleFullScreenClick(customAdContainer);
            }
        } catch (Throwable th) {
            o(omVar, null, "", "Failed to show mixed native splash ad： ".concat(String.valueOf(th)));
        }
    }

    public static /* synthetic */ void o(n nVar, CustomSplashAdapter customSplashAdapter, Activity activity, ViewGroup viewGroup, om omVar, boolean z, n0 n0Var) {
        oo ooVar = new oo(omVar);
        try {
            customSplashAdapter.internalShow(activity, viewGroup, ooVar);
            com.thinkup.core.common.mn.o0.o oVarO = new o.C0528o().o(activity.getApplicationContext()).o(n0Var).o(z).o(nVar.new AnonymousClass3(ooVar)).o();
            com.thinkup.core.common.mn.n.o.o oVarO2 = com.thinkup.basead.mixad.m.m.o(customSplashAdapter, oVarO);
            if (!(oVarO2 instanceof com.thinkup.core.common.mn.n.o.om)) {
                o(null, ooVar, "", "Failed to show mixed banner splash ad: create splash bridge with unknow error.");
                return;
            }
            Object objM = ((com.thinkup.core.common.mn.n.o.om) oVarO2).m();
            if (!(objM instanceof View)) {
                o(null, ooVar, "", "Failed to show mixed banner splash ad: failed to get banner view.");
                return;
            }
            View view = (View) objM;
            mon.o(view);
            viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
            ITUBaseAdAdapter iTUBaseAdAdapterOm = oVarO.om();
            if (iTUBaseAdAdapterOm == null || iTUBaseAdAdapterOm.supportImpressionCallback()) {
                return;
            }
            view.post(nVar.new AnonymousClass4(ooVar));
        } catch (Throwable th) {
            o(null, ooVar, "", "Failed to show mixed banner splash ad: ".concat(String.valueOf(th)));
        }
    }
}
