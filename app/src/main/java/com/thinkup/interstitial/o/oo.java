package com.thinkup.interstitial.o;

import android.content.Context;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdRevenueListener;
import com.thinkup.core.api.TUNetworkConfirmInfo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.interstitial.api.TUInterstitialAutoEventListener;
import com.thinkup.interstitial.api.TUInterstitialExListener;

/* loaded from: classes7.dex */
public final class oo implements TUInterstitialExListener {
    TUAdRevenueListener m;
    TUInterstitialAutoEventListener o;

    /* renamed from: com.thinkup.interstitial.o.oo$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ boolean m;
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass1(TUAdInfo tUAdInfo, boolean z) {
            tUAdInfo = tUAdInfo;
            z = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
            if (tUInterstitialAutoEventListener != null) {
                tUInterstitialAutoEventListener.onDeeplinkCallback(tUAdInfo, z);
            }
        }
    }

    /* renamed from: com.thinkup.interstitial.o.oo$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ TUAdInfo m;
        final /* synthetic */ TUNetworkConfirmInfo n;
        final /* synthetic */ Context o;

        public AnonymousClass2(Context context, TUAdInfo tUAdInfo, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
            context = context;
            tUAdInfo = tUAdInfo;
            tUNetworkConfirmInfo = tUNetworkConfirmInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
            if (tUInterstitialAutoEventListener != null) {
                Context contextMon = context;
                if (contextMon == null) {
                    contextMon = o0n.m().mon();
                }
                tUInterstitialAutoEventListener.onDownloadConfirm(contextMon, tUAdInfo, tUNetworkConfirmInfo);
            }
        }
    }

    /* renamed from: com.thinkup.interstitial.o.oo$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass3(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
            if (tUInterstitialAutoEventListener != null) {
                tUInterstitialAutoEventListener.onInterstitialAdVideoStart(tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.interstitial.o.oo$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass4(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
            if (tUInterstitialAutoEventListener != null) {
                tUInterstitialAutoEventListener.onInterstitialAdVideoEnd(tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.interstitial.o.oo$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ AdError o;

        public AnonymousClass5(AdError adError) {
            adError = adError;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
            if (tUInterstitialAutoEventListener != null) {
                tUInterstitialAutoEventListener.onInterstitialAdVideoError(adError);
            }
        }
    }

    /* renamed from: com.thinkup.interstitial.o.oo$6 */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass6(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
            if (tUInterstitialAutoEventListener != null) {
                tUInterstitialAutoEventListener.onInterstitialAdClose(tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.interstitial.o.oo$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass7(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
            if (tUInterstitialAutoEventListener != null) {
                tUInterstitialAutoEventListener.onInterstitialAdClicked(tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.interstitial.o.oo$8 */
    public class AnonymousClass8 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass8(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUAdRevenueListener tUAdRevenueListener = oo.this.m;
            if (tUAdRevenueListener != null) {
                tUAdRevenueListener.onAdRevenuePaid(tUAdInfo);
            }
            TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
            if (tUInterstitialAutoEventListener != null) {
                tUInterstitialAutoEventListener.onInterstitialAdShow(tUAdInfo);
            }
        }
    }

    public oo(TUInterstitialAutoEventListener tUInterstitialAutoEventListener, TUAdRevenueListener tUAdRevenueListener) {
        this.o = tUInterstitialAutoEventListener;
        this.m = tUAdRevenueListener;
    }

    @Override // com.thinkup.interstitial.api.TUInterstitialExListener
    public final void onDeeplinkCallback(TUAdInfo tUAdInfo, boolean z) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.interstitial.o.oo.1
            final /* synthetic */ boolean m;
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass1(TUAdInfo tUAdInfo2, boolean z2) {
                tUAdInfo = tUAdInfo2;
                z = z2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
                if (tUInterstitialAutoEventListener != null) {
                    tUInterstitialAutoEventListener.onDeeplinkCallback(tUAdInfo, z);
                }
            }
        });
    }

    @Override // com.thinkup.interstitial.api.TUInterstitialExListener
    public final void onDownloadConfirm(Context context, TUAdInfo tUAdInfo, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.interstitial.o.oo.2
            final /* synthetic */ TUAdInfo m;
            final /* synthetic */ TUNetworkConfirmInfo n;
            final /* synthetic */ Context o;

            public AnonymousClass2(Context context2, TUAdInfo tUAdInfo2, TUNetworkConfirmInfo tUNetworkConfirmInfo2) {
                context = context2;
                tUAdInfo = tUAdInfo2;
                tUNetworkConfirmInfo = tUNetworkConfirmInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
                if (tUInterstitialAutoEventListener != null) {
                    Context contextMon = context;
                    if (contextMon == null) {
                        contextMon = o0n.m().mon();
                    }
                    tUInterstitialAutoEventListener.onDownloadConfirm(contextMon, tUAdInfo, tUNetworkConfirmInfo);
                }
            }
        });
    }

    @Override // com.thinkup.interstitial.api.TUInterstitialListener
    public final void onInterstitialAdClicked(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.interstitial.o.oo.7
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass7(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
                if (tUInterstitialAutoEventListener != null) {
                    tUInterstitialAutoEventListener.onInterstitialAdClicked(tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.interstitial.api.TUInterstitialListener
    public final void onInterstitialAdClose(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.interstitial.o.oo.6
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass6(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
                if (tUInterstitialAutoEventListener != null) {
                    tUInterstitialAutoEventListener.onInterstitialAdClose(tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.interstitial.api.TUInterstitialListener
    public final void onInterstitialAdLoadFail(AdError adError) {
    }

    @Override // com.thinkup.interstitial.api.TUInterstitialListener
    public final void onInterstitialAdLoaded() {
    }

    @Override // com.thinkup.interstitial.api.TUInterstitialListener
    public final void onInterstitialAdShow(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.interstitial.o.oo.8
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass8(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUAdRevenueListener tUAdRevenueListener = oo.this.m;
                if (tUAdRevenueListener != null) {
                    tUAdRevenueListener.onAdRevenuePaid(tUAdInfo);
                }
                TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
                if (tUInterstitialAutoEventListener != null) {
                    tUInterstitialAutoEventListener.onInterstitialAdShow(tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.interstitial.api.TUInterstitialListener
    public final void onInterstitialAdVideoEnd(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.interstitial.o.oo.4
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass4(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
                if (tUInterstitialAutoEventListener != null) {
                    tUInterstitialAutoEventListener.onInterstitialAdVideoEnd(tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.interstitial.api.TUInterstitialListener
    public final void onInterstitialAdVideoError(AdError adError) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.interstitial.o.oo.5
            final /* synthetic */ AdError o;

            public AnonymousClass5(AdError adError2) {
                adError = adError2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
                if (tUInterstitialAutoEventListener != null) {
                    tUInterstitialAutoEventListener.onInterstitialAdVideoError(adError);
                }
            }
        });
    }

    @Override // com.thinkup.interstitial.api.TUInterstitialListener
    public final void onInterstitialAdVideoStart(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.interstitial.o.oo.3
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass3(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUInterstitialAutoEventListener tUInterstitialAutoEventListener = oo.this.o;
                if (tUInterstitialAutoEventListener != null) {
                    tUInterstitialAutoEventListener.onInterstitialAdVideoStart(tUAdInfo);
                }
            }
        });
    }
}
