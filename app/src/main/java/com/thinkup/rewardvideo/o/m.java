package com.thinkup.rewardvideo.o;

import android.content.Context;
import android.util.Log;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdRevenueListener;
import com.thinkup.core.api.TUNetworkConfirmInfo;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.rewardvideo.api.TURewardVideoAutoEventListener;
import com.thinkup.rewardvideo.api.TURewardVideoExListener;

/* loaded from: classes7.dex */
public final class m implements TURewardVideoExListener {
    TUAdRevenueListener m;
    TURewardVideoAutoEventListener o;

    /* renamed from: com.thinkup.rewardvideo.o.m$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ boolean m;
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass1(TUAdInfo tUAdInfo, boolean z) {
            tUAdInfo = tUAdInfo;
            z = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
            if (tURewardVideoAutoEventListener != null) {
                tURewardVideoAutoEventListener.onDeeplinkCallback(tUAdInfo, z);
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$10 */
    public class AnonymousClass10 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass10(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
            if (tURewardVideoAutoEventListener != null) {
                tURewardVideoAutoEventListener.onRewardedVideoAdAgainPlayEnd(tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$11 */
    public class AnonymousClass11 implements Runnable {
        final /* synthetic */ TUAdInfo m;
        final /* synthetic */ AdError o;

        public AnonymousClass11(AdError adError, TUAdInfo tUAdInfo) {
            adError = adError;
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
            if (tURewardVideoAutoEventListener != null) {
                tURewardVideoAutoEventListener.onRewardedVideoAdAgainPlayFailed(adError, tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$12 */
    public class AnonymousClass12 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass12(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
            if (tURewardVideoAutoEventListener != null) {
                tURewardVideoAutoEventListener.onRewardedVideoAdAgainPlayClicked(tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$13 */
    public class AnonymousClass13 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass13(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
            if (tURewardVideoAutoEventListener != null) {
                tURewardVideoAutoEventListener.onAgainReward(tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$14 */
    public class AnonymousClass14 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass14(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onAgainRewardFailed(tUAdInfo);
                }
            } catch (Throwable th) {
                Log.w(mo.o0n, "onAgainRewardFailed: " + th.getMessage());
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$15 */
    public class AnonymousClass15 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass15(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onRewardFailed(tUAdInfo);
                }
            } catch (Throwable th) {
                Log.w(mo.o0n, "onRewardFailed: " + th.getMessage());
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass2(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUAdRevenueListener tUAdRevenueListener = m.this.m;
            if (tUAdRevenueListener != null) {
                tUAdRevenueListener.onAdRevenuePaid(tUAdInfo);
            }
            TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
            if (tURewardVideoAutoEventListener != null) {
                tURewardVideoAutoEventListener.onRewardedVideoAdPlayStart(tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass3(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
            if (tURewardVideoAutoEventListener != null) {
                tURewardVideoAutoEventListener.onRewardedVideoAdPlayEnd(tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ TUAdInfo m;
        final /* synthetic */ AdError o;

        public AnonymousClass4(AdError adError, TUAdInfo tUAdInfo) {
            adError = adError;
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
            if (tURewardVideoAutoEventListener != null) {
                tURewardVideoAutoEventListener.onRewardedVideoAdPlayFailed(adError, tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass5(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
            if (tURewardVideoAutoEventListener != null) {
                tURewardVideoAutoEventListener.onRewardedVideoAdClosed(tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$6 */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass6(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
            if (tURewardVideoAutoEventListener != null) {
                tURewardVideoAutoEventListener.onRewardedVideoAdPlayClicked(tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass7(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
            if (tURewardVideoAutoEventListener != null) {
                tURewardVideoAutoEventListener.onReward(tUAdInfo);
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$8 */
    public class AnonymousClass8 implements Runnable {
        final /* synthetic */ TUAdInfo m;
        final /* synthetic */ TUNetworkConfirmInfo n;
        final /* synthetic */ Context o;

        public AnonymousClass8(Context context, TUAdInfo tUAdInfo, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
            context = context;
            tUAdInfo = tUAdInfo;
            tUNetworkConfirmInfo = tUNetworkConfirmInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
            if (tURewardVideoAutoEventListener != null) {
                tURewardVideoAutoEventListener.onDownloadConfirm(context, tUAdInfo, tUNetworkConfirmInfo);
            }
        }
    }

    /* renamed from: com.thinkup.rewardvideo.o.m$9 */
    public class AnonymousClass9 implements Runnable {
        final /* synthetic */ TUAdInfo o;

        public AnonymousClass9(TUAdInfo tUAdInfo) {
            tUAdInfo = tUAdInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
            if (tURewardVideoAutoEventListener != null) {
                tURewardVideoAutoEventListener.onRewardedVideoAdAgainPlayStart(tUAdInfo);
            }
        }
    }

    public m(TURewardVideoAutoEventListener tURewardVideoAutoEventListener, TUAdRevenueListener tUAdRevenueListener) {
        this.o = tURewardVideoAutoEventListener;
        this.m = tUAdRevenueListener;
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoExListener
    public final void onAgainReward(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.13
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass13(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onAgainReward(tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoExListener
    public final void onAgainRewardFailed(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.14
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass14(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                    if (tURewardVideoAutoEventListener != null) {
                        tURewardVideoAutoEventListener.onAgainRewardFailed(tUAdInfo);
                    }
                } catch (Throwable th) {
                    Log.w(mo.o0n, "onAgainRewardFailed: " + th.getMessage());
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoExListener
    public final void onDeeplinkCallback(TUAdInfo tUAdInfo, boolean z) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.1
            final /* synthetic */ boolean m;
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass1(TUAdInfo tUAdInfo2, boolean z2) {
                tUAdInfo = tUAdInfo2;
                z = z2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onDeeplinkCallback(tUAdInfo, z);
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoExListener
    public final void onDownloadConfirm(Context context, TUAdInfo tUAdInfo, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.8
            final /* synthetic */ TUAdInfo m;
            final /* synthetic */ TUNetworkConfirmInfo n;
            final /* synthetic */ Context o;

            public AnonymousClass8(Context context2, TUAdInfo tUAdInfo2, TUNetworkConfirmInfo tUNetworkConfirmInfo2) {
                context = context2;
                tUAdInfo = tUAdInfo2;
                tUNetworkConfirmInfo = tUNetworkConfirmInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onDownloadConfirm(context, tUAdInfo, tUNetworkConfirmInfo);
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
    public final void onReward(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.7
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass7(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onReward(tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoExListener
    public final void onRewardFailed(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.15
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass15(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                    if (tURewardVideoAutoEventListener != null) {
                        tURewardVideoAutoEventListener.onRewardFailed(tUAdInfo);
                    }
                } catch (Throwable th) {
                    Log.w(mo.o0n, "onRewardFailed: " + th.getMessage());
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoExListener
    public final void onRewardedVideoAdAgainPlayClicked(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.12
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass12(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onRewardedVideoAdAgainPlayClicked(tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoExListener
    public final void onRewardedVideoAdAgainPlayEnd(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.10
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass10(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onRewardedVideoAdAgainPlayEnd(tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoExListener
    public final void onRewardedVideoAdAgainPlayFailed(AdError adError, TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.11
            final /* synthetic */ TUAdInfo m;
            final /* synthetic */ AdError o;

            public AnonymousClass11(AdError adError2, TUAdInfo tUAdInfo2) {
                adError = adError2;
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onRewardedVideoAdAgainPlayFailed(adError, tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoExListener
    public final void onRewardedVideoAdAgainPlayStart(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.9
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass9(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onRewardedVideoAdAgainPlayStart(tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
    public final void onRewardedVideoAdClosed(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.5
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass5(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onRewardedVideoAdClosed(tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
    public final void onRewardedVideoAdFailed(AdError adError) {
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
    public final void onRewardedVideoAdLoaded() {
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
    public final void onRewardedVideoAdPlayClicked(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.6
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass6(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onRewardedVideoAdPlayClicked(tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
    public final void onRewardedVideoAdPlayEnd(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.3
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass3(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onRewardedVideoAdPlayEnd(tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
    public final void onRewardedVideoAdPlayFailed(AdError adError, TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.4
            final /* synthetic */ TUAdInfo m;
            final /* synthetic */ AdError o;

            public AnonymousClass4(AdError adError2, TUAdInfo tUAdInfo2) {
                adError = adError2;
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onRewardedVideoAdPlayFailed(adError, tUAdInfo);
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
    public final void onRewardedVideoAdPlayStart(TUAdInfo tUAdInfo) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.rewardvideo.o.m.2
            final /* synthetic */ TUAdInfo o;

            public AnonymousClass2(TUAdInfo tUAdInfo2) {
                tUAdInfo = tUAdInfo2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUAdRevenueListener tUAdRevenueListener = m.this.m;
                if (tUAdRevenueListener != null) {
                    tUAdRevenueListener.onAdRevenuePaid(tUAdInfo);
                }
                TURewardVideoAutoEventListener tURewardVideoAutoEventListener = m.this.o;
                if (tURewardVideoAutoEventListener != null) {
                    tURewardVideoAutoEventListener.onRewardedVideoAdPlayStart(tUAdInfo);
                }
            }
        });
    }
}
