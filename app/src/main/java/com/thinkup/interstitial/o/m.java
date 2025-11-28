package com.thinkup.interstitial.o;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdMultipleLoadedListener;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUAdStatusInfo;
import com.thinkup.core.api.TUEventInterface;
import com.thinkup.core.api.TUNativeAdCustomRender;
import com.thinkup.core.api.TUShowConfig;
import com.thinkup.core.common.mn.o0.o;
import com.thinkup.core.common.mn.om.o.o;
import com.thinkup.core.common.mn.oo.o.o;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.mmm;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.ono;
import com.thinkup.core.common.ooo.mo0;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.m;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.interstitial.api.TUInterstitialListener;
import com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public class m {
    public static final String o = "m";
    private static Map<String, m> on = new ConcurrentHashMap(3);
    private View m;
    private o m0;
    private AtomicBoolean n = new AtomicBoolean(false);
    private Context o0;
    private final com.thinkup.core.common.om om;
    private String oo;

    /* renamed from: com.thinkup.interstitial.o.m$1 */
    public class AnonymousClass1 implements View.OnTouchListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* renamed from: com.thinkup.interstitial.o.m$2 */
    public class AnonymousClass2 implements m.o {
        final /* synthetic */ String m;
        final /* synthetic */ int n;
        final /* synthetic */ WeakReference o;

        public AnonymousClass2(WeakReference weakReference, String str, int i) {
            this.o = weakReference;
            this.m = str;
            this.n = i;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
            Log.e(m.o, "load: image load fail:".concat(String.valueOf(str2)));
            ImageView imageView = (ImageView) this.o.get();
            if (!TextUtils.equals(this.m, str) || imageView == null) {
                return;
            }
            imageView.setImageResource(this.n);
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            ImageView imageView = (ImageView) this.o.get();
            if (!TextUtils.equals(this.m, str) || imageView == null) {
                return;
            }
            imageView.setImageBitmap(bitmap);
        }
    }

    /* renamed from: com.thinkup.interstitial.o.m$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ Activity m;
        final /* synthetic */ TUNativeAdCustomRender m0;
        final /* synthetic */ long mo;
        final /* synthetic */ TUShowConfig n;
        final /* synthetic */ com.thinkup.core.common.on.o o;
        final /* synthetic */ Map o0;
        final /* synthetic */ TUEventInterface om;
        final /* synthetic */ TUInterstitialListener on;
        final /* synthetic */ int oo;

        /* renamed from: com.thinkup.interstitial.o.m$3$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                m.o(m.this, activity);
            }
        }

        /* renamed from: com.thinkup.interstitial.o.m$3$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ String m;
            final /* synthetic */ n0 n;
            final /* synthetic */ CustomInterstitialAdapter o;

            public AnonymousClass2(CustomInterstitialAdapter customInterstitialAdapter, String str, n0 n0Var) {
                customInterstitialAdapter = customInterstitialAdapter;
                str = str;
                n0Var = n0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                customInterstitialAdapter.setScenario(str);
                o0m o0mVarN = o0n.m().n();
                if (o0mVarN != null) {
                    CustomInterstitialAdapter customInterstitialAdapter = customInterstitialAdapter;
                    customInterstitialAdapter.setAdDownloadListener(o0mVarN.createDataFetchListener(customInterstitialAdapter, null, tUEventInterface));
                }
                CustomInterstitialAdapter customInterstitialAdapter2 = customInterstitialAdapter;
                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                om omVar = new om(customInterstitialAdapter2, tUInterstitialListener, m.this.m0);
                if (customInterstitialAdapter.isMixNative()) {
                    AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                    m.o(m.this, customInterstitialAdapter, activity, omVar, oVar, n0Var, str, tUNativeAdCustomRender);
                } else if (customInterstitialAdapter.isMixSplash()) {
                    AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                    m.o(m.this, activity, customInterstitialAdapter, omVar);
                } else {
                    customInterstitialAdapter.internalShow(activity, null, new n(omVar));
                }
                n0 trackingInfo = customInterstitialAdapter.getTrackingInfo();
                com.thinkup.core.common.oo0.oo.o("4", trackingInfo, trackingInfo.oomn(), trackingInfo.oomm(), trackingInfo.mon(), trackingInfo.n0n(), 4, SystemClock.elapsedRealtime() - j);
                AnonymousClass3 anonymousClass34 = AnonymousClass3.this;
                if (i <= 0 || !m.this.n.get()) {
                    return;
                }
                if (m.this.m != null) {
                    ((ViewGroup) m.this.m.getParent()).removeView(m.this.m);
                }
                m.this.n.set(false);
            }
        }

        public AnonymousClass3(com.thinkup.core.common.on.o oVar, Activity activity, TUShowConfig tUShowConfig, Map map, int i, TUEventInterface tUEventInterface, TUInterstitialListener tUInterstitialListener, TUNativeAdCustomRender tUNativeAdCustomRender, long j) {
            oVar = oVar;
            activity = activity;
            tUShowConfig = tUShowConfig;
            map = map;
            i = i;
            tUEventInterface = tUEventInterface;
            tUInterstitialListener = tUInterstitialListener;
            tUNativeAdCustomRender = tUNativeAdCustomRender;
            j = j;
        }

        @Override // java.lang.Runnable
        public final void run() throws NumberFormatException {
            String scenarioId;
            String showCustomExt;
            CustomInterstitialAdapter customInterstitialAdapter = (CustomInterstitialAdapter) oVar.oo();
            Activity activity = activity;
            if (activity != null) {
                customInterstitialAdapter.refreshActivityContext(activity);
            }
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
                trackingInfo.omo = m.this.om.m0();
                trackingInfo.m0o = scenarioId;
                trackingInfo.omm(showCustomExt);
                trackingInfo.nm(o00.o(trackingInfo.oomn(), trackingInfo.mon(), jCurrentTimeMillis));
                mo0.o(m.this.o0, trackingInfo);
                mo0.o((Map<String, Object>) map, trackingInfo);
                mo0.o(m.this.oo, trackingInfo);
            }
            com.thinkup.core.common.o.o().o(m.this.o0, oVar);
            com.thinkup.core.common.oo0.n.o(m.this.o0).o(13, trackingInfo, oVar.oo().getUnitGroupInfo(), jCurrentTimeMillis);
            com.thinkup.core.common.ooo.o0.o().o(trackingInfo, oVar.oo().getUnitGroupInfo(), com.thinkup.core.common.ooo.o0.m);
            if (i > 0) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.interstitial.o.m.3.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        m.o(m.this, activity);
                    }
                });
            }
            o0n.m().o(new Runnable() { // from class: com.thinkup.interstitial.o.m.3.2
                final /* synthetic */ String m;
                final /* synthetic */ n0 n;
                final /* synthetic */ CustomInterstitialAdapter o;

                public AnonymousClass2(CustomInterstitialAdapter customInterstitialAdapter2, String scenarioId2, n0 trackingInfo2) {
                    customInterstitialAdapter = customInterstitialAdapter2;
                    str = scenarioId2;
                    n0Var = trackingInfo2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    customInterstitialAdapter.setScenario(str);
                    o0m o0mVarN = o0n.m().n();
                    if (o0mVarN != null) {
                        CustomInterstitialAdapter customInterstitialAdapter2 = customInterstitialAdapter;
                        customInterstitialAdapter2.setAdDownloadListener(o0mVarN.createDataFetchListener(customInterstitialAdapter2, null, tUEventInterface));
                    }
                    CustomInterstitialAdapter customInterstitialAdapter22 = customInterstitialAdapter;
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    om omVar = new om(customInterstitialAdapter22, tUInterstitialListener, m.this.m0);
                    if (customInterstitialAdapter.isMixNative()) {
                        AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                        m.o(m.this, customInterstitialAdapter, activity, omVar, oVar, n0Var, str, tUNativeAdCustomRender);
                    } else if (customInterstitialAdapter.isMixSplash()) {
                        AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                        m.o(m.this, activity, customInterstitialAdapter, omVar);
                    } else {
                        customInterstitialAdapter.internalShow(activity, null, new n(omVar));
                    }
                    n0 trackingInfo2 = customInterstitialAdapter.getTrackingInfo();
                    com.thinkup.core.common.oo0.oo.o("4", trackingInfo2, trackingInfo2.oomn(), trackingInfo2.oomm(), trackingInfo2.mon(), trackingInfo2.n0n(), 4, SystemClock.elapsedRealtime() - j);
                    AnonymousClass3 anonymousClass34 = AnonymousClass3.this;
                    if (i <= 0 || !m.this.n.get()) {
                        return;
                    }
                    if (m.this.m != null) {
                        ((ViewGroup) m.this.m.getParent()).removeView(m.this.m);
                    }
                    m.this.n.set(false);
                }
            }, i);
        }
    }

    /* renamed from: com.thinkup.interstitial.o.m$4 */
    public class AnonymousClass4 extends com.thinkup.core.common.mn.oo.o {
        final /* synthetic */ om o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(com.thinkup.core.common.on.o oVar, om omVar) {
            super(oVar);
            this.o = omVar;
        }

        @Override // com.thinkup.core.common.mn.oo.o, com.thinkup.core.common.mn.oo.o.m
        public final void onAdClicked(View view) {
            super.onAdClicked(view);
            om omVar = this.o;
            if (omVar != null) {
                omVar.onInterstitialAdClicked();
            }
        }

        @Override // com.thinkup.core.common.mn.oo.o, com.thinkup.core.common.mn.oo.o.m
        public final void onAdImpressed() {
            om omVar = this.o;
            if (omVar != null) {
                omVar.onInterstitialAdShow();
            }
        }

        @Override // com.thinkup.core.common.mn.oo.o, com.thinkup.core.common.mn.oo.o.m
        public final void onAdVideoEnd() {
            om omVar = this.o;
            if (omVar != null) {
                omVar.onInterstitialAdVideoEnd();
            }
        }

        @Override // com.thinkup.core.common.mn.oo.o, com.thinkup.core.common.mn.oo.o.m
        public final void onAdVideoStart() {
            om omVar = this.o;
            if (omVar != null) {
                omVar.onInterstitialAdVideoStart();
            }
        }

        @Override // com.thinkup.core.common.mn.oo.o, com.thinkup.core.common.mn.oo.o.m
        public final void onClose() {
            om omVar = this.o;
            if (omVar != null) {
                omVar.onInterstitialAdClose();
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
        public final void onVideoError(String str, String str2) {
            om omVar = this.o;
            if (omVar != null) {
                omVar.onInterstitialAdVideoError(str, str2);
            }
        }
    }

    /* renamed from: com.thinkup.interstitial.o.m$5 */
    public class AnonymousClass5 implements o.InterfaceC0530o {
        final /* synthetic */ CustomInterstitialAdapter o;

        public AnonymousClass5(CustomInterstitialAdapter customInterstitialAdapter) {
            this.o = customInterstitialAdapter;
        }

        @Override // com.thinkup.core.common.mn.oo.o.o.InterfaceC0530o
        public final void o(Activity activity) {
            if (m.this.m0 != null) {
                m.this.m0.o(this.o, activity);
            }
        }
    }

    /* renamed from: com.thinkup.interstitial.o.m$6 */
    public class AnonymousClass6 implements o.InterfaceC0529o {
        final /* synthetic */ om m;
        final /* synthetic */ CustomInterstitialAdapter o;

        /* renamed from: com.thinkup.interstitial.o.m$6$1 */
        public class AnonymousClass1 extends n {
            final /* synthetic */ Activity o;

            /* renamed from: com.thinkup.interstitial.o.m$6$1$1 */
            public class RunnableC06031 implements Runnable {
                public RunnableC06031() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (activity.isFinishing()) {
                        return;
                    }
                    activity.finish();
                    activity.overridePendingTransition(0, 0);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(om omVar, Activity activity) {
                super(omVar);
                activity = activity;
            }

            @Override // com.thinkup.interstitial.o.n, com.thinkup.core.api.TUCommonImpressionListener
            public final void onAdDismiss() {
                o0n.m().m(new Runnable() { // from class: com.thinkup.interstitial.o.m.6.1.1
                    public RunnableC06031() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (activity.isFinishing()) {
                            return;
                        }
                        activity.finish();
                        activity.overridePendingTransition(0, 0);
                    }
                });
                super.onAdDismiss();
            }
        }

        public AnonymousClass6(CustomInterstitialAdapter customInterstitialAdapter, om omVar) {
            this.o = customInterstitialAdapter;
            this.m = omVar;
        }

        @Override // com.thinkup.core.common.mn.om.o.o.InterfaceC0529o
        public final void o(Activity activity, ViewGroup viewGroup) {
            if (m.this.m0 != null) {
                m.this.m0.o(this.o, activity);
            }
            this.o.internalShow(activity, viewGroup, new n(this.m) { // from class: com.thinkup.interstitial.o.m.6.1
                final /* synthetic */ Activity o;

                /* renamed from: com.thinkup.interstitial.o.m$6$1$1 */
                public class RunnableC06031 implements Runnable {
                    public RunnableC06031() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (activity.isFinishing()) {
                            return;
                        }
                        activity.finish();
                        activity.overridePendingTransition(0, 0);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(om omVar, Activity activity2) {
                    super(omVar);
                    activity = activity2;
                }

                @Override // com.thinkup.interstitial.o.n, com.thinkup.core.api.TUCommonImpressionListener
                public final void onAdDismiss() {
                    o0n.m().m(new Runnable() { // from class: com.thinkup.interstitial.o.m.6.1.1
                        public RunnableC06031() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (activity.isFinishing()) {
                                return;
                            }
                            activity.finish();
                            activity.overridePendingTransition(0, 0);
                        }
                    });
                    super.onAdDismiss();
                }
            });
        }
    }

    private m(Context context, String str) {
        this.o0 = context.getApplicationContext();
        this.oo = str;
        this.om = com.thinkup.core.common.om.o(context, str, "3");
    }

    private static void m() {
    }

    private static void n() {
    }

    private static void o0() {
    }

    public static m o(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        m mVar = on.get(str);
        if (mVar != null) {
            return mVar;
        }
        synchronized (m.class) {
            if (mVar == null) {
                try {
                    mVar = new m(context, str);
                    on.put(str, mVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mVar;
    }

    private void o(Activity activity) {
        if (activity == null) {
            return;
        }
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(this.o0).m(o0n.m().o00());
        String strOmm = mVarM.omm();
        String strOmo = mVarM.omo();
        if (this.m == null) {
            this.m = LayoutInflater.from(activity.getApplicationContext()).inflate(o0o.o(activity, "interstitial_loading_layout", "layout"), (ViewGroup) null);
        }
        this.m.setOnTouchListener(new AnonymousClass1());
        ImageView imageView = (ImageView) this.m.findViewById(o0o.o(activity, "interstitial_iv_loading", "id"));
        TextView textView = (TextView) this.m.findViewById(o0o.o(activity, "interstitial_tv_loading", "id"));
        int iO = o0o.o((Context) activity, 30.0f);
        imageView.setMinimumWidth(iO);
        imageView.setMinimumHeight(iO);
        int iO2 = o0o.o((Context) activity, 90.0f);
        imageView.setMaxWidth(iO2);
        imageView.setMaxHeight(iO2);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int iO3 = o0o.o(activity, "interstitial_loading_default", mn.n);
        if (TextUtils.isEmpty(strOmm)) {
            imageView.setImageResource(iO3);
        } else {
            com.thinkup.core.common.res.m.o(activity.getApplicationContext()).o(new com.thinkup.core.common.res.oo(3, strOmm), new AnonymousClass2(new WeakReference(imageView), strOmm, iO3));
        }
        if (!TextUtils.isEmpty(strOmo)) {
            textView.setText(strOmo);
        } else {
            textView.setText(o0o.o(activity, "interstitial_text_loading_default", "string"));
        }
        View view = this.m;
        if (view != null && view.getParent() != null) {
            ((ViewGroup) this.m.getParent()).removeView(this.m);
        }
        ((ViewGroup) activity.getWindow().getDecorView()).addView(this.m, new FrameLayout.LayoutParams(-1, -1));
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
        this.om.m(this.o0, "3", this.oo, mmmVar, oVar);
    }

    public final List<TUAdInfo> o(Context context) {
        return this.om.o(context);
    }

    public final TUAdStatusInfo o(Context context, Map<String, Object> map) {
        return this.om.o(context, map);
    }

    private com.thinkup.core.common.on.o o(Context context, ono onoVar) {
        return this.om.m(context, false, true, onoVar);
    }

    public final synchronized void o(Activity activity, TUShowConfig tUShowConfig, TUInterstitialListener tUInterstitialListener, TUEventInterface tUEventInterface, Map<String, Object> map, TUNativeAdCustomRender tUNativeAdCustomRender) {
        try {
            if (this.n.get()) {
                return;
            }
            o oVar = this.m0;
            if (oVar != null) {
                oVar.o();
                this.m0 = null;
            }
            this.m0 = new o(activity, tUShowConfig, tUInterstitialListener, tUEventInterface, map, tUNativeAdCustomRender, this.oo, this);
            ono onoVar = new ono();
            onoVar.o(map);
            com.thinkup.core.common.om omVar = this.om;
            if (omVar != null) {
                onoVar.o(omVar.mo());
            }
            if (tUShowConfig != null) {
                onoVar.o(tUShowConfig.getTUAdInfo());
            }
            o(activity, this.om.m((Context) activity, false, true, onoVar), tUShowConfig, tUInterstitialListener, tUEventInterface, map, tUNativeAdCustomRender);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final com.thinkup.core.common.om o() {
        return this.om;
    }

    public final void o(Activity activity, com.thinkup.core.common.on.o oVar, TUShowConfig tUShowConfig, TUInterstitialListener tUInterstitialListener, TUEventInterface tUEventInterface, Map<String, Object> map, TUNativeAdCustomRender tUNativeAdCustomRender) {
        if (oVar != null && (oVar.oo() instanceof CustomInterstitialAdapter)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.om.o(oVar);
            oVar.o(oVar.n() + 1);
            int iO0mm = oVar.oo().getUnitGroupInfo().o0mm();
            if (iO0mm > 0) {
                this.n.set(true);
            }
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.interstitial.o.m.3
                final /* synthetic */ Activity m;
                final /* synthetic */ TUNativeAdCustomRender m0;
                final /* synthetic */ long mo;
                final /* synthetic */ TUShowConfig n;
                final /* synthetic */ com.thinkup.core.common.on.o o;
                final /* synthetic */ Map o0;
                final /* synthetic */ TUEventInterface om;
                final /* synthetic */ TUInterstitialListener on;
                final /* synthetic */ int oo;

                /* renamed from: com.thinkup.interstitial.o.m$3$1 */
                public class AnonymousClass1 implements Runnable {
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        m.o(m.this, activity);
                    }
                }

                /* renamed from: com.thinkup.interstitial.o.m$3$2 */
                public class AnonymousClass2 implements Runnable {
                    final /* synthetic */ String m;
                    final /* synthetic */ n0 n;
                    final /* synthetic */ CustomInterstitialAdapter o;

                    public AnonymousClass2(CustomInterstitialAdapter customInterstitialAdapter2, String scenarioId2, n0 trackingInfo2) {
                        customInterstitialAdapter = customInterstitialAdapter2;
                        str = scenarioId2;
                        n0Var = trackingInfo2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        customInterstitialAdapter.setScenario(str);
                        o0m o0mVarN = o0n.m().n();
                        if (o0mVarN != null) {
                            CustomInterstitialAdapter customInterstitialAdapter2 = customInterstitialAdapter;
                            customInterstitialAdapter2.setAdDownloadListener(o0mVarN.createDataFetchListener(customInterstitialAdapter2, null, tUEventInterface));
                        }
                        CustomInterstitialAdapter customInterstitialAdapter22 = customInterstitialAdapter;
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        om omVar = new om(customInterstitialAdapter22, tUInterstitialListener, m.this.m0);
                        if (customInterstitialAdapter.isMixNative()) {
                            AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                            m.o(m.this, customInterstitialAdapter, activity, omVar, oVar, n0Var, str, tUNativeAdCustomRender);
                        } else if (customInterstitialAdapter.isMixSplash()) {
                            AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                            m.o(m.this, activity, customInterstitialAdapter, omVar);
                        } else {
                            customInterstitialAdapter.internalShow(activity, null, new n(omVar));
                        }
                        n0 trackingInfo2 = customInterstitialAdapter.getTrackingInfo();
                        com.thinkup.core.common.oo0.oo.o("4", trackingInfo2, trackingInfo2.oomn(), trackingInfo2.oomm(), trackingInfo2.mon(), trackingInfo2.n0n(), 4, SystemClock.elapsedRealtime() - j);
                        AnonymousClass3 anonymousClass34 = AnonymousClass3.this;
                        if (i <= 0 || !m.this.n.get()) {
                            return;
                        }
                        if (m.this.m != null) {
                            ((ViewGroup) m.this.m.getParent()).removeView(m.this.m);
                        }
                        m.this.n.set(false);
                    }
                }

                public AnonymousClass3(com.thinkup.core.common.on.o oVar2, Activity activity2, TUShowConfig tUShowConfig2, Map map2, int iO0mm2, TUEventInterface tUEventInterface2, TUInterstitialListener tUInterstitialListener2, TUNativeAdCustomRender tUNativeAdCustomRender2, long jElapsedRealtime2) {
                    oVar = oVar2;
                    activity = activity2;
                    tUShowConfig = tUShowConfig2;
                    map = map2;
                    i = iO0mm2;
                    tUEventInterface = tUEventInterface2;
                    tUInterstitialListener = tUInterstitialListener2;
                    tUNativeAdCustomRender = tUNativeAdCustomRender2;
                    j = jElapsedRealtime2;
                }

                @Override // java.lang.Runnable
                public final void run() throws NumberFormatException {
                    String scenarioId2;
                    String showCustomExt;
                    CustomInterstitialAdapter customInterstitialAdapter2 = (CustomInterstitialAdapter) oVar.oo();
                    Activity activity2 = activity;
                    if (activity2 != null) {
                        customInterstitialAdapter2.refreshActivityContext(activity2);
                    }
                    n0 trackingInfo2 = oVar.oo().getTrackingInfo();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    TUShowConfig tUShowConfig2 = tUShowConfig;
                    if (tUShowConfig2 != null) {
                        scenarioId2 = tUShowConfig2.getScenarioId();
                        showCustomExt = tUShowConfig.getShowCustomExt();
                        com.thinkup.core.common.ooo.o0m.o(tUShowConfig.getTUCustomContentResult(), trackingInfo2);
                    } else {
                        scenarioId2 = "";
                        showCustomExt = "";
                    }
                    if (trackingInfo2 != null) {
                        trackingInfo2.omo = m.this.om.m0();
                        trackingInfo2.m0o = scenarioId2;
                        trackingInfo2.omm(showCustomExt);
                        trackingInfo2.nm(o00.o(trackingInfo2.oomn(), trackingInfo2.mon(), jCurrentTimeMillis));
                        mo0.o(m.this.o0, trackingInfo2);
                        mo0.o((Map<String, Object>) map, trackingInfo2);
                        mo0.o(m.this.oo, trackingInfo2);
                    }
                    com.thinkup.core.common.o.o().o(m.this.o0, oVar);
                    com.thinkup.core.common.oo0.n.o(m.this.o0).o(13, trackingInfo2, oVar.oo().getUnitGroupInfo(), jCurrentTimeMillis);
                    com.thinkup.core.common.ooo.o0.o().o(trackingInfo2, oVar.oo().getUnitGroupInfo(), com.thinkup.core.common.ooo.o0.m);
                    if (i > 0) {
                        o0n.m().m(new Runnable() { // from class: com.thinkup.interstitial.o.m.3.1
                            public AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                m.o(m.this, activity);
                            }
                        });
                    }
                    o0n.m().o(new Runnable() { // from class: com.thinkup.interstitial.o.m.3.2
                        final /* synthetic */ String m;
                        final /* synthetic */ n0 n;
                        final /* synthetic */ CustomInterstitialAdapter o;

                        public AnonymousClass2(CustomInterstitialAdapter customInterstitialAdapter22, String scenarioId22, n0 trackingInfo22) {
                            customInterstitialAdapter = customInterstitialAdapter22;
                            str = scenarioId22;
                            n0Var = trackingInfo22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            customInterstitialAdapter.setScenario(str);
                            o0m o0mVarN = o0n.m().n();
                            if (o0mVarN != null) {
                                CustomInterstitialAdapter customInterstitialAdapter22 = customInterstitialAdapter;
                                customInterstitialAdapter22.setAdDownloadListener(o0mVarN.createDataFetchListener(customInterstitialAdapter22, null, tUEventInterface));
                            }
                            CustomInterstitialAdapter customInterstitialAdapter222 = customInterstitialAdapter;
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            om omVar = new om(customInterstitialAdapter222, tUInterstitialListener, m.this.m0);
                            if (customInterstitialAdapter.isMixNative()) {
                                AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                                m.o(m.this, customInterstitialAdapter, activity, omVar, oVar, n0Var, str, tUNativeAdCustomRender);
                            } else if (customInterstitialAdapter.isMixSplash()) {
                                AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                                m.o(m.this, activity, customInterstitialAdapter, omVar);
                            } else {
                                customInterstitialAdapter.internalShow(activity, null, new n(omVar));
                            }
                            n0 trackingInfo22 = customInterstitialAdapter.getTrackingInfo();
                            com.thinkup.core.common.oo0.oo.o("4", trackingInfo22, trackingInfo22.oomn(), trackingInfo22.oomm(), trackingInfo22.mon(), trackingInfo22.n0n(), 4, SystemClock.elapsedRealtime() - j);
                            AnonymousClass3 anonymousClass34 = AnonymousClass3.this;
                            if (i <= 0 || !m.this.n.get()) {
                                return;
                            }
                            if (m.this.m != null) {
                                ((ViewGroup) m.this.m.getParent()).removeView(m.this.m);
                            }
                            m.this.n.set(false);
                        }
                    }, i);
                }
            });
            return;
        }
        if (this.om.o((TUAdStatusInfo) null, 7)) {
            o(o0n.m().mon(), 7, (com.thinkup.core.common.n.o) null, (com.thinkup.core.common.n.n) null, (TUAdMultipleLoadedListener) null, map2, (TUAdRequest) null);
        }
    }

    private ono o(TUShowConfig tUShowConfig, Map<String, Object> map) {
        ono onoVar = new ono();
        onoVar.o(map);
        com.thinkup.core.common.om omVar = this.om;
        if (omVar != null) {
            onoVar.o(omVar.mo());
        }
        if (tUShowConfig != null) {
            onoVar.o(tUShowConfig.getTUAdInfo());
        }
        return onoVar;
    }

    private void o(CustomInterstitialAdapter customInterstitialAdapter, Activity activity, om omVar, com.thinkup.core.common.on.o oVar, n0 n0Var, String str, TUNativeAdCustomRender tUNativeAdCustomRender) {
        String strO;
        BaseAd baseAdOm = oVar.om();
        if (baseAdOm == null) {
            if (omVar != null) {
                omVar.onInterstitialAdVideoError("", "showThirdPartyNativeInterstitial fail, no ad cache.");
                return;
            }
            return;
        }
        com.thinkup.core.common.mn.n.o.o oVarO = com.thinkup.basead.mixad.m.m.o(customInterstitialAdapter, new o.C0528o().o(activity).o(baseAdOm).o(n0Var).o(tUNativeAdCustomRender).o(new AnonymousClass4(oVar, omVar)).o());
        if (!(oVarO instanceof com.thinkup.core.common.mn.n.o.n)) {
            if (omVar != null) {
                omVar.onInterstitialAdVideoError("", "create interstitial bridge with unknow error.");
                return;
            }
            return;
        }
        com.thinkup.core.basead.m.o oVar2 = new com.thinkup.core.basead.m.o();
        if (n0Var == null || this.om == null) {
            strO = "";
        } else {
            strO = com.thinkup.core.common.om.o(n0Var.oomm(), n0Var.mon(), String.valueOf(n0Var.n0n()));
        }
        if (TextUtils.isEmpty(strO)) {
            if (omVar != null) {
                omVar.onInterstitialAdVideoError("", "create interstitial bridge with error: eventId is empty.");
            }
        } else {
            oVar2.o0 = strO;
            oVar2.oo = no.om(activity);
            oVar2.m = str;
            oVar2.o = Integer.parseInt("3");
            ((com.thinkup.core.common.mn.n.o.n) oVarO).o(activity, oVar2, new AnonymousClass5(customInterstitialAdapter));
        }
    }

    private void o(Activity activity, CustomInterstitialAdapter customInterstitialAdapter, om omVar) {
        com.thinkup.core.basead.m.o oVar = new com.thinkup.core.basead.m.o();
        o0mm unitGroupInfo = customInterstitialAdapter.getUnitGroupInfo();
        if (unitGroupInfo == null) {
            return;
        }
        com.thinkup.core.common.mn.n.o.o oVarO = com.thinkup.basead.mixad.m.m.o(customInterstitialAdapter, null);
        if (oVarO instanceof com.thinkup.core.common.mn.n.o.n) {
            oVar.o0 = com.thinkup.core.common.om.o(this.oo, unitGroupInfo.onn(), String.valueOf(unitGroupInfo.n0()));
            ((com.thinkup.core.common.mn.n.o.n) oVarO).o(activity, oVar, new AnonymousClass6(customInterstitialAdapter, omVar));
        } else if (omVar != null) {
            omVar.onInterstitialAdVideoError("", "create interstitial bridge with unknow error.");
        }
    }

    public static /* synthetic */ void o(m mVar, Activity activity) {
        if (activity != null) {
            com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(mVar.o0).m(o0n.m().o00());
            String strOmm = mVarM.omm();
            String strOmo = mVarM.omo();
            if (mVar.m == null) {
                mVar.m = LayoutInflater.from(activity.getApplicationContext()).inflate(o0o.o(activity, "interstitial_loading_layout", "layout"), (ViewGroup) null);
            }
            mVar.m.setOnTouchListener(mVar.new AnonymousClass1());
            ImageView imageView = (ImageView) mVar.m.findViewById(o0o.o(activity, "interstitial_iv_loading", "id"));
            TextView textView = (TextView) mVar.m.findViewById(o0o.o(activity, "interstitial_tv_loading", "id"));
            int iO = o0o.o((Context) activity, 30.0f);
            imageView.setMinimumWidth(iO);
            imageView.setMinimumHeight(iO);
            int iO2 = o0o.o((Context) activity, 90.0f);
            imageView.setMaxWidth(iO2);
            imageView.setMaxHeight(iO2);
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int iO3 = o0o.o(activity, "interstitial_loading_default", mn.n);
            if (TextUtils.isEmpty(strOmm)) {
                imageView.setImageResource(iO3);
            } else {
                com.thinkup.core.common.res.m.o(activity.getApplicationContext()).o(new com.thinkup.core.common.res.oo(3, strOmm), mVar.new AnonymousClass2(new WeakReference(imageView), strOmm, iO3));
            }
            if (!TextUtils.isEmpty(strOmo)) {
                textView.setText(strOmo);
            } else {
                textView.setText(o0o.o(activity, "interstitial_text_loading_default", "string"));
            }
            View view = mVar.m;
            if (view != null && view.getParent() != null) {
                ((ViewGroup) mVar.m.getParent()).removeView(mVar.m);
            }
            ((ViewGroup) activity.getWindow().getDecorView()).addView(mVar.m, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public static /* synthetic */ void o(m mVar, CustomInterstitialAdapter customInterstitialAdapter, Activity activity, om omVar, com.thinkup.core.common.on.o oVar, n0 n0Var, String str, TUNativeAdCustomRender tUNativeAdCustomRender) {
        String strO;
        BaseAd baseAdOm = oVar.om();
        if (baseAdOm == null) {
            omVar.onInterstitialAdVideoError("", "showThirdPartyNativeInterstitial fail, no ad cache.");
            return;
        }
        com.thinkup.core.common.mn.n.o.o oVarO = com.thinkup.basead.mixad.m.m.o(customInterstitialAdapter, new o.C0528o().o(activity).o(baseAdOm).o(n0Var).o(tUNativeAdCustomRender).o(mVar.new AnonymousClass4(oVar, omVar)).o());
        if (!(oVarO instanceof com.thinkup.core.common.mn.n.o.n)) {
            omVar.onInterstitialAdVideoError("", "create interstitial bridge with unknow error.");
            return;
        }
        com.thinkup.core.basead.m.o oVar2 = new com.thinkup.core.basead.m.o();
        if (n0Var == null || mVar.om == null) {
            strO = "";
        } else {
            strO = com.thinkup.core.common.om.o(n0Var.oomm(), n0Var.mon(), String.valueOf(n0Var.n0n()));
        }
        if (TextUtils.isEmpty(strO)) {
            omVar.onInterstitialAdVideoError("", "create interstitial bridge with error: eventId is empty.");
            return;
        }
        oVar2.o0 = strO;
        oVar2.oo = no.om(activity);
        oVar2.m = str;
        oVar2.o = Integer.parseInt("3");
        ((com.thinkup.core.common.mn.n.o.n) oVarO).o(activity, oVar2, mVar.new AnonymousClass5(customInterstitialAdapter));
    }

    public static /* synthetic */ void o(m mVar, Activity activity, CustomInterstitialAdapter customInterstitialAdapter, om omVar) {
        com.thinkup.core.basead.m.o oVar = new com.thinkup.core.basead.m.o();
        o0mm unitGroupInfo = customInterstitialAdapter.getUnitGroupInfo();
        if (unitGroupInfo != null) {
            com.thinkup.core.common.mn.n.o.o oVarO = com.thinkup.basead.mixad.m.m.o(customInterstitialAdapter, null);
            if (!(oVarO instanceof com.thinkup.core.common.mn.n.o.n)) {
                omVar.onInterstitialAdVideoError("", "create interstitial bridge with unknow error.");
            } else {
                oVar.o0 = com.thinkup.core.common.om.o(mVar.oo, unitGroupInfo.onn(), String.valueOf(unitGroupInfo.n0()));
                ((com.thinkup.core.common.mn.n.o.n) oVarO).o(activity, oVar, mVar.new AnonymousClass6(customInterstitialAdapter, omVar));
            }
        }
    }
}
