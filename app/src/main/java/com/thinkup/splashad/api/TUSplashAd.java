package com.thinkup.splashad.api;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdMultipleLoadedListener;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUAdRevenueListener;
import com.thinkup.core.api.TUAdSourceStatusListener;
import com.thinkup.core.api.TUAdStatusInfo;
import com.thinkup.core.api.TUEventInterface;
import com.thinkup.core.api.TUNativeAdCustomRender;
import com.thinkup.core.api.TUNetworkConfirmInfo;
import com.thinkup.core.api.TURequestingInfo;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.api.TUShowConfig;
import com.thinkup.core.basead.adx.api.TUAdxBidFloorInfo;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.n;
import com.thinkup.core.common.on;
import com.thinkup.core.common.on.o;
import com.thinkup.core.common.on.ono;
import com.thinkup.core.common.oo0.oo;
import com.thinkup.core.common.ooo;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.core.common.ooo.on0;
import com.thinkup.core.o0.n0;
import com.thinkup.splashad.o.m;
import com.thinkup.splashad.o.n;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class TUSplashAd {
    public static final int DEFAULT_SPLASH_TIMEOUT_TIME = 10000;
    final String TAG;
    public TUAdMultipleLoadedListener adMultipleLoadedListener;
    private TUAdRequest adRequest;
    WeakReference<Activity> mActivityWeakRef;
    n mAdLoadManager;
    TUAdRevenueListener mAdRevenueListener;
    com.thinkup.core.common.n.n mAdSourceEventListener;
    Context mContext;
    TUAdSourceStatusListener mDeveloperStatusListener;
    TUEventInterface mDownloadListener;
    int mFetchAdTimeout;
    TUSplashAdListener mListener;
    TUAdMultipleLoadedListener mMultipleLoadedListener;
    private TUNativeAdCustomRender mNativeAdCustomRender;
    String mPlacementId;
    Map<String, Object> mTKExtraMap;

    /* renamed from: com.thinkup.splashad.api.TUSplashAd$1 */
    public class AnonymousClass1 implements TUAdMultipleLoadedListener {

        /* renamed from: com.thinkup.splashad.api.TUSplashAd$1$1 */
        public class RunnableC06291 implements Runnable {
            final /* synthetic */ TURequestingInfo val$requestingInfo;

            public RunnableC06291(TURequestingInfo tURequestingInfo) {
                tURequestingInfo = tURequestingInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUAdMultipleLoadedListener tUAdMultipleLoadedListener = TUSplashAd.this.mMultipleLoadedListener;
                if (tUAdMultipleLoadedListener != null) {
                    tUAdMultipleLoadedListener.onAdMultipleLoaded(tURequestingInfo);
                }
            }
        }

        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.api.TUAdMultipleLoadedListener
        public void onAdMultipleLoaded(TURequestingInfo tURequestingInfo) {
            o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.1.1
                final /* synthetic */ TURequestingInfo val$requestingInfo;

                public RunnableC06291(TURequestingInfo tURequestingInfo2) {
                    tURequestingInfo = tURequestingInfo2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUAdMultipleLoadedListener tUAdMultipleLoadedListener = TUSplashAd.this.mMultipleLoadedListener;
                    if (tUAdMultipleLoadedListener != null) {
                        tUAdMultipleLoadedListener.onAdMultipleLoaded(tURequestingInfo);
                    }
                }
            });
        }
    }

    /* renamed from: com.thinkup.splashad.api.TUSplashAd$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ TUAdRequest val$adRequest;
        final /* synthetic */ Map val$finalTkExtraMap;
        final /* synthetic */ int val$loadType;
        final /* synthetic */ long val$startLoadTime;

        /* renamed from: com.thinkup.splashad.api.TUSplashAd$2$1 */
        public class AnonymousClass1 extends m {
            boolean hasCacheWhenTimeout = false;
            final /* synthetic */ int val$finalTimeout;

            /* renamed from: com.thinkup.splashad.api.TUSplashAd$2$1$1 */
            public class RunnableC06301 implements Runnable {
                final /* synthetic */ boolean val$isTimeout;

                public RunnableC06301(boolean z) {
                    z = z;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                    if (tUSplashAdListener != null) {
                        tUSplashAdListener.onAdLoaded(!anonymousClass1.hasCacheWhenTimeout && z);
                    }
                }
            }

            /* renamed from: com.thinkup.splashad.api.TUSplashAd$2$1$2 */
            public class RunnableC06312 implements Runnable {
                final /* synthetic */ AdError val$adError;

                public RunnableC06312(AdError adError) {
                    adError = adError;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                    if (tUSplashAdListener != null) {
                        tUSplashAdListener.onNoAdError(adError);
                    }
                }
            }

            /* renamed from: com.thinkup.splashad.api.TUSplashAd$2$1$3 */
            public class AnonymousClass3 implements Runnable {
                final /* synthetic */ on val$mediationManager;
                final /* synthetic */ String val$requestId;

                public AnonymousClass3(String str, on onVar) {
                    str = str;
                    onVar = onVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String str = TUSplashAd.this.mPlacementId;
                    String str2 = str;
                    on onVar = onVar;
                    n0 n0VarMo = onVar != null ? onVar.mo() : null;
                    oo.o(str, str2, n0VarMo, "2", (o) null, r0.val$finalTimeout, AnonymousClass2.this.val$adRequest);
                    TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                    if (tUSplashAdListener != null) {
                        tUSplashAdListener.onAdLoadTimeout();
                    }
                }
            }

            public AnonymousClass1(int i) {
                this.val$finalTimeout = i;
            }

            @Override // com.thinkup.splashad.o.m
            public void onAdLoaded(String str, boolean z) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.2.1.1
                    final /* synthetic */ boolean val$isTimeout;

                    public RunnableC06301(boolean z2) {
                        z = z2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                        if (tUSplashAdListener != null) {
                            tUSplashAdListener.onAdLoaded(!anonymousClass1.hasCacheWhenTimeout && z);
                        }
                    }
                });
            }

            @Override // com.thinkup.splashad.o.m
            public void onNoAdError(String str, AdError adError) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.2.1.2
                    final /* synthetic */ AdError val$adError;

                    public RunnableC06312(AdError adError2) {
                        adError = adError2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                        if (tUSplashAdListener != null) {
                            tUSplashAdListener.onNoAdError(adError);
                        }
                    }
                });
            }

            @Override // com.thinkup.splashad.o.m
            public void onTimeout(String str) {
                n nVar = TUSplashAd.this.mAdLoadManager;
                if (nVar != null) {
                    on onVarO = nVar.o(str);
                    n.o oVarM0 = onVarO != null ? onVarO.m0() : null;
                    if (oVarM0 != null) {
                        oVarM0.m();
                    }
                    ono onoVar = new ono();
                    onoVar.o(AnonymousClass2.this.val$finalTkExtraMap);
                    onoVar.o(AnonymousClass2.this.val$adRequest);
                    TUSplashAd tUSplashAd = TUSplashAd.this;
                    o oVarO = tUSplashAd.mAdLoadManager.o(tUSplashAd.mContext, onoVar);
                    if (oVarO != null) {
                        this.hasCacheWhenTimeout = true;
                        if (onVarO != null) {
                            if (oVarM0 == null || oVarM0.oo() != oVarO) {
                                String str2 = TUSplashAd.this.mPlacementId;
                                onVarO.o(9, oVarO.nn());
                            } else {
                                String str3 = TUSplashAd.this.mPlacementId;
                                onVarO.o(11, oVarO.nn());
                            }
                            oo.o(TUSplashAd.this.mPlacementId, str, onVarO.mo(), "1", oVarO, this.val$finalTimeout, AnonymousClass2.this.val$adRequest);
                            return;
                        }
                    }
                    o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.2.1.3
                        final /* synthetic */ on val$mediationManager;
                        final /* synthetic */ String val$requestId;

                        public AnonymousClass3(String str4, on onVarO2) {
                            str = str4;
                            onVar = onVarO2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str4 = TUSplashAd.this.mPlacementId;
                            String str22 = str;
                            on onVar = onVar;
                            n0 n0VarMo = onVar != null ? onVar.mo() : null;
                            oo.o(str4, str22, n0VarMo, "2", (o) null, r0.val$finalTimeout, AnonymousClass2.this.val$adRequest);
                            TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                            if (tUSplashAdListener != null) {
                                tUSplashAdListener.onAdLoadTimeout();
                            }
                        }
                    });
                }
            }
        }

        /* renamed from: com.thinkup.splashad.api.TUSplashAd$2$2 */
        public class RunnableC06322 implements Runnable {
            public RunnableC06322() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                if (tUSplashAdListener != null) {
                    tUSplashAdListener.onNoAdError(ErrorCode.getErrorCode(ErrorCode.exception, "", "adLoadManager is null"));
                }
            }
        }

        public AnonymousClass2(int i, Map map, TUAdRequest tUAdRequest, long j) {
            this.val$loadType = i;
            this.val$finalTkExtraMap = map;
            this.val$adRequest = tUAdRequest;
            this.val$startLoadTime = j;
        }

        /* JADX WARN: Removed duplicated region for block: B:57:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0098  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r18 = this;
                r0 = r18
                com.thinkup.splashad.api.TUSplashAd r1 = com.thinkup.splashad.api.TUSplashAd.this
                int r1 = r1.mFetchAdTimeout
                long r14 = android.os.SystemClock.elapsedRealtime()
                com.thinkup.splashad.api.TUSplashAd r2 = com.thinkup.splashad.api.TUSplashAd.this
                android.content.Context r2 = r2.mContext
                com.thinkup.core.o0.nm r2 = com.thinkup.core.o0.nm.o(r2)
                com.thinkup.splashad.api.TUSplashAd r3 = com.thinkup.splashad.api.TUSplashAd.this
                java.lang.String r3 = r3.mPlacementId
                com.thinkup.core.o0.n0 r2 = r2.o(r3)
                if (r2 != 0) goto L2c
                com.thinkup.splashad.api.TUSplashAd r2 = com.thinkup.splashad.api.TUSplashAd.this
                android.content.Context r2 = r2.mContext
                com.thinkup.core.o0.nm r2 = com.thinkup.core.o0.nm.o(r2)
                com.thinkup.splashad.api.TUSplashAd r3 = com.thinkup.splashad.api.TUSplashAd.this
                java.lang.String r3 = r3.mPlacementId
                com.thinkup.core.o0.n0 r2 = r2.om(r3)
            L2c:
                r16 = r2
                if (r16 == 0) goto L37
                int r2 = r16.onm0()
            L34:
                r17 = r2
                goto L39
            L37:
                r2 = -1
                goto L34
            L39:
                r2 = 0
                if (r1 > 0) goto L41
                if (r17 <= 0) goto L3f
                goto L43
            L3f:
                r3 = r2
                goto L46
            L41:
                if (r17 <= 0) goto L45
            L43:
                r1 = r17
            L45:
                r3 = 1
            L46:
                if (r1 > 0) goto L4d
                r1 = 10000(0x2710, float:1.4013E-41)
                r7 = r2
            L4b:
                r6 = r1
                goto L4f
            L4d:
                r7 = r3
                goto L4b
            L4f:
                com.thinkup.splashad.api.TUSplashAd r1 = com.thinkup.splashad.api.TUSplashAd.this
                java.lang.ref.WeakReference<android.app.Activity> r1 = r1.mActivityWeakRef
                r2 = 0
                if (r1 == 0) goto L5d
                java.lang.Object r1 = r1.get()
                android.app.Activity r1 = (android.app.Activity) r1
                goto L5e
            L5d:
                r1 = r2
            L5e:
                int r3 = r0.val$loadType
                if (r3 != 0) goto L6a
                com.thinkup.splashad.api.TUSplashAd$2$1 r2 = new com.thinkup.splashad.api.TUSplashAd$2$1
                r2.<init>(r6)
                r2.startCountDown(r6)
            L6a:
                r4 = r2
                com.thinkup.splashad.api.TUSplashAd r2 = com.thinkup.splashad.api.TUSplashAd.this
                com.thinkup.splashad.o.n r3 = r2.mAdLoadManager
                if (r3 == 0) goto L98
                if (r1 == 0) goto L74
                goto L76
            L74:
                android.content.Context r1 = r2.mContext
            L76:
                com.thinkup.core.api.TUAdMultipleLoadedListener r5 = r2.adMultipleLoadedListener
                int r8 = r0.val$loadType
                com.thinkup.core.common.n.n r9 = r2.mAdSourceEventListener
                java.util.Map r10 = r0.val$finalTkExtraMap
                com.thinkup.core.api.TUAdRequest r11 = r0.val$adRequest
                long r12 = r0.val$startLoadTime
                r2 = r3
                r3 = r1
                r2.o(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14)
                com.thinkup.splashad.api.TUSplashAd r1 = com.thinkup.splashad.api.TUSplashAd.this
                java.lang.String r3 = r1.mPlacementId
                int r5 = r1.mFetchAdTimeout
                com.thinkup.core.api.TUAdRequest r8 = r0.val$adRequest
                r7 = r6
                r4 = r16
                r6 = r17
                com.thinkup.core.common.oo0.oo.o(r3, r4, r5, r6, r7, r8)
                return
            L98:
                com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()
                com.thinkup.splashad.api.TUSplashAd$2$2 r2 = new com.thinkup.splashad.api.TUSplashAd$2$2
                r2.<init>()
                r1.m(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.splashad.api.TUSplashAd.AnonymousClass2.run():void");
        }
    }

    /* renamed from: com.thinkup.splashad.api.TUSplashAd$3 */
    public class AnonymousClass3 extends com.thinkup.splashad.o.o {

        /* renamed from: com.thinkup.splashad.api.TUSplashAd$3$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ TUAdInfo val$entity;
            final /* synthetic */ boolean val$isSuccess;

            public AnonymousClass1(TUAdInfo tUAdInfo, boolean z) {
                tUAdInfo = tUAdInfo;
                z = z;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                if (tUSplashAdListener == null || !(tUSplashAdListener instanceof TUSplashExListener)) {
                    return;
                }
                ((TUSplashExListener) tUSplashAdListener).onDeeplinkCallback(tUAdInfo, z);
            }
        }

        /* renamed from: com.thinkup.splashad.api.TUSplashAd$3$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ TUAdInfo val$adInfo;
            final /* synthetic */ Context val$context;
            final /* synthetic */ TUNetworkConfirmInfo val$networkConfirmInfo;

            public AnonymousClass2(Context context, TUAdInfo tUAdInfo, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
                context = context;
                tUAdInfo = tUAdInfo;
                tUNetworkConfirmInfo = tUNetworkConfirmInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUSplashAd tUSplashAd = TUSplashAd.this;
                TUSplashAdListener tUSplashAdListener = tUSplashAd.mListener;
                if (tUSplashAdListener == null || !(tUSplashAdListener instanceof TUSplashExListener)) {
                    return;
                }
                TUSplashExListener tUSplashExListener = (TUSplashExListener) tUSplashAdListener;
                Context context = context;
                if (context == null) {
                    context = tUSplashAd.mContext;
                }
                tUSplashExListener.onDownloadConfirm(context, tUAdInfo, tUNetworkConfirmInfo);
            }
        }

        /* renamed from: com.thinkup.splashad.api.TUSplashAd$3$3 */
        public class RunnableC06333 implements Runnable {
            final /* synthetic */ TUAdInfo val$entity;

            public RunnableC06333(TUAdInfo tUAdInfo) {
                tUAdInfo = tUAdInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUAdRevenueListener tUAdRevenueListener = TUSplashAd.this.mAdRevenueListener;
                if (tUAdRevenueListener != null) {
                    tUAdRevenueListener.onAdRevenuePaid(tUAdInfo);
                }
                TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                if (tUSplashAdListener != null) {
                    tUSplashAdListener.onAdShow(tUAdInfo);
                }
            }
        }

        /* renamed from: com.thinkup.splashad.api.TUSplashAd$3$4 */
        public class AnonymousClass4 implements Runnable {
            final /* synthetic */ TUAdInfo val$entity;

            public AnonymousClass4(TUAdInfo tUAdInfo) {
                tUAdInfo = tUAdInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                if (tUSplashAdListener != null) {
                    tUSplashAdListener.onAdClick(tUAdInfo);
                }
            }
        }

        /* renamed from: com.thinkup.splashad.api.TUSplashAd$3$5 */
        public class AnonymousClass5 implements Runnable {
            final /* synthetic */ TUAdInfo val$entity;
            final /* synthetic */ TUSplashAdExtraInfo val$splashAdExtraInfo;

            public AnonymousClass5(TUAdInfo tUAdInfo, TUSplashAdExtraInfo tUSplashAdExtraInfo) {
                tUAdInfo = tUAdInfo;
                tUSplashAdExtraInfo = tUSplashAdExtraInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                if (tUSplashAdListener != null) {
                    tUSplashAdListener.onAdDismiss(tUAdInfo, tUSplashAdExtraInfo);
                }
            }
        }

        public AnonymousClass3() {
        }

        @Override // com.thinkup.splashad.o.o
        public void onAdClick(TUAdInfo tUAdInfo) {
            o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.3.4
                final /* synthetic */ TUAdInfo val$entity;

                public AnonymousClass4(TUAdInfo tUAdInfo2) {
                    tUAdInfo = tUAdInfo2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                    if (tUSplashAdListener != null) {
                        tUSplashAdListener.onAdClick(tUAdInfo);
                    }
                }
            });
        }

        @Override // com.thinkup.splashad.o.o
        public void onAdDismiss(TUAdInfo tUAdInfo, TUSplashAdExtraInfo tUSplashAdExtraInfo) {
            o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.3.5
                final /* synthetic */ TUAdInfo val$entity;
                final /* synthetic */ TUSplashAdExtraInfo val$splashAdExtraInfo;

                public AnonymousClass5(TUAdInfo tUAdInfo2, TUSplashAdExtraInfo tUSplashAdExtraInfo2) {
                    tUAdInfo = tUAdInfo2;
                    tUSplashAdExtraInfo = tUSplashAdExtraInfo2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                    if (tUSplashAdListener != null) {
                        tUSplashAdListener.onAdDismiss(tUAdInfo, tUSplashAdExtraInfo);
                    }
                }
            });
        }

        @Override // com.thinkup.splashad.o.o
        public void onAdShow(TUAdInfo tUAdInfo) {
            o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.3.3
                final /* synthetic */ TUAdInfo val$entity;

                public RunnableC06333(TUAdInfo tUAdInfo2) {
                    tUAdInfo = tUAdInfo2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUAdRevenueListener tUAdRevenueListener = TUSplashAd.this.mAdRevenueListener;
                    if (tUAdRevenueListener != null) {
                        tUAdRevenueListener.onAdRevenuePaid(tUAdInfo);
                    }
                    TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                    if (tUSplashAdListener != null) {
                        tUSplashAdListener.onAdShow(tUAdInfo);
                    }
                }
            });
        }

        @Override // com.thinkup.splashad.o.o
        public void onDeeplinkCallback(TUAdInfo tUAdInfo, boolean z) {
            o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.3.1
                final /* synthetic */ TUAdInfo val$entity;
                final /* synthetic */ boolean val$isSuccess;

                public AnonymousClass1(TUAdInfo tUAdInfo2, boolean z2) {
                    tUAdInfo = tUAdInfo2;
                    z = z2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                    if (tUSplashAdListener == null || !(tUSplashAdListener instanceof TUSplashExListener)) {
                        return;
                    }
                    ((TUSplashExListener) tUSplashAdListener).onDeeplinkCallback(tUAdInfo, z);
                }
            });
        }

        @Override // com.thinkup.splashad.o.o
        public void onDownloadConfirm(Context context, TUAdInfo tUAdInfo, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
            o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.3.2
                final /* synthetic */ TUAdInfo val$adInfo;
                final /* synthetic */ Context val$context;
                final /* synthetic */ TUNetworkConfirmInfo val$networkConfirmInfo;

                public AnonymousClass2(Context context2, TUAdInfo tUAdInfo2, TUNetworkConfirmInfo tUNetworkConfirmInfo2) {
                    context = context2;
                    tUAdInfo = tUAdInfo2;
                    tUNetworkConfirmInfo = tUNetworkConfirmInfo2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUSplashAd tUSplashAd = TUSplashAd.this;
                    TUSplashAdListener tUSplashAdListener = tUSplashAd.mListener;
                    if (tUSplashAdListener == null || !(tUSplashAdListener instanceof TUSplashExListener)) {
                        return;
                    }
                    TUSplashExListener tUSplashExListener = (TUSplashExListener) tUSplashAdListener;
                    Context context2 = context;
                    if (context2 == null) {
                        context2 = tUSplashAd.mContext;
                    }
                    tUSplashExListener.onDownloadConfirm(context2, tUAdInfo, tUNetworkConfirmInfo);
                }
            });
        }
    }

    public TUSplashAd(Context context, String str, TUSplashAdListener tUSplashAdListener) {
        this(context, str, tUSplashAdListener, 0);
    }

    public static void entryAdScenario(String str, String str2) {
        o0n.m().o(str, str2, "4", (Map<String, Object>) null);
    }

    private TUAdStatusInfo getAdStatus() {
        if (o0n.m().on() == null || TextUtils.isEmpty(o0n.m().o00()) || TextUtils.isEmpty(o0n.m().o0o())) {
            Log.e(this.TAG, "SDK init error!");
            return null;
        }
        com.thinkup.splashad.o.n nVar = this.mAdLoadManager;
        if (nVar != null) {
            return nVar.o(this.mContext, this.mTKExtraMap);
        }
        Log.e(this.TAG, "PlacementId is empty!");
        return new TUAdStatusInfo(false, false, null);
    }

    public TUAdStatusInfo checkAdStatus() {
        TUAdStatusInfo adStatus = getAdStatus();
        if (adStatus == null) {
            return new TUAdStatusInfo(false, false, null);
        }
        on0.m(this.mPlacementId, mo.o0m.oo0, mo.o0m.ono, adStatus.toString(), "");
        return adStatus;
    }

    public List<TUAdInfo> checkValidAdCaches() {
        com.thinkup.splashad.o.n nVar = this.mAdLoadManager;
        if (nVar != null) {
            return nVar.o(this.mContext);
        }
        return null;
    }

    public boolean isAdReady() {
        TUAdStatusInfo adStatus = getAdStatus();
        if (adStatus == null) {
            return false;
        }
        boolean zIsReady = adStatus.isReady();
        on0.m(this.mPlacementId, mo.o0m.oo0, mo.o0m.on0, String.valueOf(zIsReady), "");
        return zIsReady;
    }

    public void loadAd() {
        loadAd((TUAdRequest) null);
    }

    @Deprecated
    public void onDestory() {
    }

    public void setAdDownloadListener(TUEventInterface tUEventInterface) {
        this.mDownloadListener = tUEventInterface;
    }

    public void setAdListener(TUSplashAdListener tUSplashAdListener) {
        this.mListener = tUSplashAdListener;
    }

    public void setAdMultipleLoadedListener(TUAdMultipleLoadedListener tUAdMultipleLoadedListener) {
        this.mMultipleLoadedListener = tUAdMultipleLoadedListener;
    }

    public void setAdRevenueListener(TUAdRevenueListener tUAdRevenueListener) {
        this.mAdRevenueListener = tUAdRevenueListener;
    }

    public void setAdSourceStatusListener(TUAdSourceStatusListener tUAdSourceStatusListener) {
        if (this.mAdSourceEventListener == null) {
            this.mAdSourceEventListener = new com.thinkup.core.common.n.n();
        }
        this.mDeveloperStatusListener = tUAdSourceStatusListener;
        this.mAdSourceEventListener.setAdSourceStatusListener(tUAdSourceStatusListener);
    }

    public void setLocalExtra(Map<String, Object> map) {
        if (TextUtils.isEmpty(this.mPlacementId)) {
            Log.e(this.TAG, "You must set unit Id first.");
        } else {
            ooo.o().o(this.mPlacementId, map);
        }
    }

    public void setNativeAdCustomRender(TUNativeAdCustomRender tUNativeAdCustomRender) {
        this.mNativeAdCustomRender = tUNativeAdCustomRender;
    }

    public void setTKExtra(Map<String, Object> map) {
        if (this.mTKExtraMap == null) {
            this.mTKExtraMap = new ConcurrentHashMap();
        }
        this.mTKExtraMap.clear();
        this.mTKExtraMap.putAll(map);
    }

    public void show(Activity activity, ViewGroup viewGroup) {
        show(activity, viewGroup, "");
    }

    @Deprecated
    public TUSplashAd(Context context, String str, TUSplashAdListener tUSplashAdListener, int i, String str2) {
        this(context, str, tUSplashAdListener, i);
    }

    public static void entryAdScenario(String str, String str2, Map<String, Object> map) {
        o0n.m().o(str, str2, "4", map);
    }

    @Deprecated
    public void loadAd(TUAdxBidFloorInfo tUAdxBidFloorInfo) {
        loadAd(tUAdxBidFloorInfo != null ? new TUAdRequest.Builder().setTUAdxBidFloorInfo(tUAdxBidFloorInfo).build() : null);
    }

    @Deprecated
    public void show(Activity activity, ViewGroup viewGroup, String str) {
        show(activity, viewGroup, (TUSplashSkipInfo) null, o00.oo(str));
    }

    public TUSplashAd(Context context, String str, TUSplashAdListener tUSplashAdListener, int i) {
        this.TAG = getClass().getSimpleName();
        this.adMultipleLoadedListener = new TUAdMultipleLoadedListener() { // from class: com.thinkup.splashad.api.TUSplashAd.1

            /* renamed from: com.thinkup.splashad.api.TUSplashAd$1$1 */
            public class RunnableC06291 implements Runnable {
                final /* synthetic */ TURequestingInfo val$requestingInfo;

                public RunnableC06291(TURequestingInfo tURequestingInfo2) {
                    tURequestingInfo = tURequestingInfo2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUAdMultipleLoadedListener tUAdMultipleLoadedListener = TUSplashAd.this.mMultipleLoadedListener;
                    if (tUAdMultipleLoadedListener != null) {
                        tUAdMultipleLoadedListener.onAdMultipleLoaded(tURequestingInfo);
                    }
                }
            }

            public AnonymousClass1() {
            }

            @Override // com.thinkup.core.api.TUAdMultipleLoadedListener
            public void onAdMultipleLoaded(TURequestingInfo tURequestingInfo2) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.1.1
                    final /* synthetic */ TURequestingInfo val$requestingInfo;

                    public RunnableC06291(TURequestingInfo tURequestingInfo22) {
                        tURequestingInfo = tURequestingInfo22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        TUAdMultipleLoadedListener tUAdMultipleLoadedListener = TUSplashAd.this.mMultipleLoadedListener;
                        if (tUAdMultipleLoadedListener != null) {
                            tUAdMultipleLoadedListener.onAdMultipleLoaded(tURequestingInfo);
                        }
                    }
                });
            }
        };
        this.mContext = context.getApplicationContext();
        this.mPlacementId = str;
        this.mListener = tUSplashAdListener;
        this.mFetchAdTimeout = i;
        if (context instanceof Activity) {
            this.mActivityWeakRef = new WeakReference<>((Activity) context);
        }
        this.mAdLoadManager = com.thinkup.splashad.o.n.o(context, str);
    }

    public void show(Activity activity, ViewGroup viewGroup, TUSplashSkipInfo tUSplashSkipInfo) {
        show(activity, viewGroup, tUSplashSkipInfo, (TUShowConfig) null);
    }

    public void loadAd(TUAdRequest tUAdRequest) {
        loadAd(tUAdRequest, 0);
    }

    @Deprecated
    public void show(Activity activity, ViewGroup viewGroup, TUSplashSkipInfo tUSplashSkipInfo, String str) {
        show(activity, viewGroup, tUSplashSkipInfo, o00.oo(str));
    }

    private void loadAd(TUAdRequest tUAdRequest, int i) {
        HashMap map;
        if (TextUtils.isEmpty(this.mPlacementId)) {
            TUSplashAdListener tUSplashAdListener = this.mListener;
            if (tUSplashAdListener != null) {
                tUSplashAdListener.onNoAdError(ErrorCode.getErrorCode(ErrorCode.exception, "", "placementId maybe is null"));
                return;
            }
            return;
        }
        on0.o(this.mPlacementId, mo.o0m.oo0, mo.o0m.omo, mo.o0m.nn, "", true);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.adRequest = tUAdRequest;
        if (this.mTKExtraMap != null) {
            map = new HashMap(this.mTKExtraMap);
        } else {
            map = new HashMap();
        }
        HashMap map2 = map;
        com.thinkup.splashad.o.n nVar = this.mAdLoadManager;
        if (nVar != null) {
            nVar.o();
        }
        com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass2(i, map2, tUAdRequest, jElapsedRealtime));
    }

    public void show(Activity activity, ViewGroup viewGroup, TUSplashSkipInfo tUSplashSkipInfo, TUShowConfig tUShowConfig) {
        on0.m(this.mPlacementId, mo.o0m.oo0, mo.o0m.omn, mo.o0m.nn, "");
        if (o0n.m().on() == null || TextUtils.isEmpty(o0n.m().o00()) || TextUtils.isEmpty(o0n.m().o0o())) {
            Log.e(this.TAG, "SDK init error!");
            return;
        }
        if (activity == null) {
            Log.e(this.TAG, "Splash Activity is null.");
        }
        if (viewGroup == null) {
            Log.e(this.TAG, "Splash Container is null.");
            return;
        }
        if (TUSDK.isNetworkLogDebug()) {
            mon.o(viewGroup);
        }
        AnonymousClass3 anonymousClass3 = new com.thinkup.splashad.o.o() { // from class: com.thinkup.splashad.api.TUSplashAd.3

            /* renamed from: com.thinkup.splashad.api.TUSplashAd$3$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ TUAdInfo val$entity;
                final /* synthetic */ boolean val$isSuccess;

                public AnonymousClass1(TUAdInfo tUAdInfo2, boolean z2) {
                    tUAdInfo = tUAdInfo2;
                    z = z2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                    if (tUSplashAdListener == null || !(tUSplashAdListener instanceof TUSplashExListener)) {
                        return;
                    }
                    ((TUSplashExListener) tUSplashAdListener).onDeeplinkCallback(tUAdInfo, z);
                }
            }

            /* renamed from: com.thinkup.splashad.api.TUSplashAd$3$2 */
            public class AnonymousClass2 implements Runnable {
                final /* synthetic */ TUAdInfo val$adInfo;
                final /* synthetic */ Context val$context;
                final /* synthetic */ TUNetworkConfirmInfo val$networkConfirmInfo;

                public AnonymousClass2(Context context2, TUAdInfo tUAdInfo2, TUNetworkConfirmInfo tUNetworkConfirmInfo2) {
                    context = context2;
                    tUAdInfo = tUAdInfo2;
                    tUNetworkConfirmInfo = tUNetworkConfirmInfo2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUSplashAd tUSplashAd = TUSplashAd.this;
                    TUSplashAdListener tUSplashAdListener = tUSplashAd.mListener;
                    if (tUSplashAdListener == null || !(tUSplashAdListener instanceof TUSplashExListener)) {
                        return;
                    }
                    TUSplashExListener tUSplashExListener = (TUSplashExListener) tUSplashAdListener;
                    Context context2 = context;
                    if (context2 == null) {
                        context2 = tUSplashAd.mContext;
                    }
                    tUSplashExListener.onDownloadConfirm(context2, tUAdInfo, tUNetworkConfirmInfo);
                }
            }

            /* renamed from: com.thinkup.splashad.api.TUSplashAd$3$3 */
            public class RunnableC06333 implements Runnable {
                final /* synthetic */ TUAdInfo val$entity;

                public RunnableC06333(TUAdInfo tUAdInfo2) {
                    tUAdInfo = tUAdInfo2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUAdRevenueListener tUAdRevenueListener = TUSplashAd.this.mAdRevenueListener;
                    if (tUAdRevenueListener != null) {
                        tUAdRevenueListener.onAdRevenuePaid(tUAdInfo);
                    }
                    TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                    if (tUSplashAdListener != null) {
                        tUSplashAdListener.onAdShow(tUAdInfo);
                    }
                }
            }

            /* renamed from: com.thinkup.splashad.api.TUSplashAd$3$4 */
            public class AnonymousClass4 implements Runnable {
                final /* synthetic */ TUAdInfo val$entity;

                public AnonymousClass4(TUAdInfo tUAdInfo2) {
                    tUAdInfo = tUAdInfo2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                    if (tUSplashAdListener != null) {
                        tUSplashAdListener.onAdClick(tUAdInfo);
                    }
                }
            }

            /* renamed from: com.thinkup.splashad.api.TUSplashAd$3$5 */
            public class AnonymousClass5 implements Runnable {
                final /* synthetic */ TUAdInfo val$entity;
                final /* synthetic */ TUSplashAdExtraInfo val$splashAdExtraInfo;

                public AnonymousClass5(TUAdInfo tUAdInfo2, TUSplashAdExtraInfo tUSplashAdExtraInfo2) {
                    tUAdInfo = tUAdInfo2;
                    tUSplashAdExtraInfo = tUSplashAdExtraInfo2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                    if (tUSplashAdListener != null) {
                        tUSplashAdListener.onAdDismiss(tUAdInfo, tUSplashAdExtraInfo);
                    }
                }
            }

            public AnonymousClass3() {
            }

            @Override // com.thinkup.splashad.o.o
            public void onAdClick(TUAdInfo tUAdInfo2) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.3.4
                    final /* synthetic */ TUAdInfo val$entity;

                    public AnonymousClass4(TUAdInfo tUAdInfo22) {
                        tUAdInfo = tUAdInfo22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                        if (tUSplashAdListener != null) {
                            tUSplashAdListener.onAdClick(tUAdInfo);
                        }
                    }
                });
            }

            @Override // com.thinkup.splashad.o.o
            public void onAdDismiss(TUAdInfo tUAdInfo2, TUSplashAdExtraInfo tUSplashAdExtraInfo2) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.3.5
                    final /* synthetic */ TUAdInfo val$entity;
                    final /* synthetic */ TUSplashAdExtraInfo val$splashAdExtraInfo;

                    public AnonymousClass5(TUAdInfo tUAdInfo22, TUSplashAdExtraInfo tUSplashAdExtraInfo22) {
                        tUAdInfo = tUAdInfo22;
                        tUSplashAdExtraInfo = tUSplashAdExtraInfo22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                        if (tUSplashAdListener != null) {
                            tUSplashAdListener.onAdDismiss(tUAdInfo, tUSplashAdExtraInfo);
                        }
                    }
                });
            }

            @Override // com.thinkup.splashad.o.o
            public void onAdShow(TUAdInfo tUAdInfo2) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.3.3
                    final /* synthetic */ TUAdInfo val$entity;

                    public RunnableC06333(TUAdInfo tUAdInfo22) {
                        tUAdInfo = tUAdInfo22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        TUAdRevenueListener tUAdRevenueListener = TUSplashAd.this.mAdRevenueListener;
                        if (tUAdRevenueListener != null) {
                            tUAdRevenueListener.onAdRevenuePaid(tUAdInfo);
                        }
                        TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                        if (tUSplashAdListener != null) {
                            tUSplashAdListener.onAdShow(tUAdInfo);
                        }
                    }
                });
            }

            @Override // com.thinkup.splashad.o.o
            public void onDeeplinkCallback(TUAdInfo tUAdInfo2, boolean z2) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.3.1
                    final /* synthetic */ TUAdInfo val$entity;
                    final /* synthetic */ boolean val$isSuccess;

                    public AnonymousClass1(TUAdInfo tUAdInfo22, boolean z22) {
                        tUAdInfo = tUAdInfo22;
                        z = z22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        TUSplashAdListener tUSplashAdListener = TUSplashAd.this.mListener;
                        if (tUSplashAdListener == null || !(tUSplashAdListener instanceof TUSplashExListener)) {
                            return;
                        }
                        ((TUSplashExListener) tUSplashAdListener).onDeeplinkCallback(tUAdInfo, z);
                    }
                });
            }

            @Override // com.thinkup.splashad.o.o
            public void onDownloadConfirm(Context context2, TUAdInfo tUAdInfo2, TUNetworkConfirmInfo tUNetworkConfirmInfo2) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.splashad.api.TUSplashAd.3.2
                    final /* synthetic */ TUAdInfo val$adInfo;
                    final /* synthetic */ Context val$context;
                    final /* synthetic */ TUNetworkConfirmInfo val$networkConfirmInfo;

                    public AnonymousClass2(Context context22, TUAdInfo tUAdInfo22, TUNetworkConfirmInfo tUNetworkConfirmInfo22) {
                        context = context22;
                        tUAdInfo = tUAdInfo22;
                        tUNetworkConfirmInfo = tUNetworkConfirmInfo22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        TUSplashAd tUSplashAd = TUSplashAd.this;
                        TUSplashAdListener tUSplashAdListener = tUSplashAd.mListener;
                        if (tUSplashAdListener == null || !(tUSplashAdListener instanceof TUSplashExListener)) {
                            return;
                        }
                        TUSplashExListener tUSplashExListener = (TUSplashExListener) tUSplashAdListener;
                        Context context22 = context;
                        if (context22 == null) {
                            context22 = tUSplashAd.mContext;
                        }
                        tUSplashExListener.onDownloadConfirm(context22, tUAdInfo, tUNetworkConfirmInfo);
                    }
                });
            }
        };
        com.thinkup.splashad.o.n nVar = this.mAdLoadManager;
        if (nVar != null) {
            nVar.o(activity, viewGroup, anonymousClass3, this.mDownloadListener, tUSplashSkipInfo, tUShowConfig, this.mTKExtraMap, this.mNativeAdCustomRender);
        }
    }
}
