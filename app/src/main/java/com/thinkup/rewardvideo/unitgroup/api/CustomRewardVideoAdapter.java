package com.thinkup.rewardvideo.unitgroup.api;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUCommonImpressionListener;
import com.thinkup.core.api.TUNetworkConfirmInfo;
import com.thinkup.core.common.mn.o0.m;

/* loaded from: classes7.dex */
public abstract class CustomRewardVideoAdapter extends TUBaseAdAdapter {
    protected CustomRewardedVideoEventListener mImpressionListener;

    /* renamed from: com.thinkup.rewardvideo.unitgroup.api.CustomRewardVideoAdapter$1 */
    public class AnonymousClass1 implements CustomRewardedVideoEventListener {
        final /* synthetic */ TUCommonImpressionListener val$atCommonImpressionListener;
        final /* synthetic */ CustomRewardedVideoEventListener val$rewardedVideoListener;

        public AnonymousClass1(CustomRewardedVideoEventListener customRewardedVideoEventListener, TUCommonImpressionListener tUCommonImpressionListener) {
            customRewardedVideoEventListener = customRewardedVideoEventListener;
            tUCommonImpressionListener = tUCommonImpressionListener;
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onAgainReward() {
            CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
            if (customRewardedVideoEventListener != null) {
                customRewardedVideoEventListener.onAgainReward();
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onAgainRewardFailed() {
            CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
            if (customRewardedVideoEventListener != null) {
                customRewardedVideoEventListener.onAgainRewardFailed();
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onDeeplinkCallback(boolean z) {
            TUCommonImpressionListener tUCommonImpressionListener = tUCommonImpressionListener;
            if (tUCommonImpressionListener != null) {
                tUCommonImpressionListener.onDeeplinkCallback(z);
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onDownloadConfirm(Context context, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
            TUCommonImpressionListener tUCommonImpressionListener = tUCommonImpressionListener;
            if (tUCommonImpressionListener != null) {
                tUCommonImpressionListener.onDownloadConfirm(context, tUNetworkConfirmInfo);
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onReward() {
            CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
            if (customRewardedVideoEventListener != null) {
                customRewardedVideoEventListener.onReward();
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onRewardFailed() {
            TUCommonImpressionListener tUCommonImpressionListener = tUCommonImpressionListener;
            if (tUCommonImpressionListener != null) {
                tUCommonImpressionListener.onAdRewardFailed();
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onRewardedVideoAdAgainPlayClicked() {
            CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
            if (customRewardedVideoEventListener != null) {
                customRewardedVideoEventListener.onRewardedVideoAdAgainPlayClicked();
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onRewardedVideoAdAgainPlayEnd() {
            CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
            if (customRewardedVideoEventListener != null) {
                customRewardedVideoEventListener.onRewardedVideoAdAgainPlayEnd();
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onRewardedVideoAdAgainPlayFailed(String str, String str2) {
            CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
            if (customRewardedVideoEventListener != null) {
                customRewardedVideoEventListener.onRewardedVideoAdAgainPlayFailed(str, str2);
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onRewardedVideoAdAgainPlayStart() {
            CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
            if (customRewardedVideoEventListener != null) {
                customRewardedVideoEventListener.onRewardedVideoAdAgainPlayStart();
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onRewardedVideoAdClosed() {
            CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
            if (customRewardedVideoEventListener != null) {
                customRewardedVideoEventListener.onRewardedVideoAdClosed();
                return;
            }
            TUCommonImpressionListener tUCommonImpressionListener = tUCommonImpressionListener;
            if (tUCommonImpressionListener != null) {
                tUCommonImpressionListener.onAdDismiss();
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onRewardedVideoAdPlayClicked() {
            CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
            if (customRewardedVideoEventListener != null) {
                customRewardedVideoEventListener.onRewardedVideoAdPlayClicked();
                return;
            }
            TUCommonImpressionListener tUCommonImpressionListener = tUCommonImpressionListener;
            if (tUCommonImpressionListener != null) {
                tUCommonImpressionListener.onAdClick();
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onRewardedVideoAdPlayEnd() {
            CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
            if (customRewardedVideoEventListener != null) {
                customRewardedVideoEventListener.onRewardedVideoAdPlayEnd();
                return;
            }
            TUCommonImpressionListener tUCommonImpressionListener = tUCommonImpressionListener;
            if (tUCommonImpressionListener != null) {
                tUCommonImpressionListener.onAdVideoPlayEnd();
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onRewardedVideoAdPlayFailed(String str, String str2) {
            CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
            if (customRewardedVideoEventListener != null) {
                customRewardedVideoEventListener.onRewardedVideoAdPlayFailed(str, str2);
                return;
            }
            TUCommonImpressionListener tUCommonImpressionListener = tUCommonImpressionListener;
            if (tUCommonImpressionListener != null) {
                tUCommonImpressionListener.onAdShowFail(str, str2);
            }
        }

        @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
        public final void onRewardedVideoAdPlayStart() {
            CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
            if (customRewardedVideoEventListener != null) {
                customRewardedVideoEventListener.onRewardedVideoAdPlayStart();
                return;
            }
            TUCommonImpressionListener tUCommonImpressionListener = tUCommonImpressionListener;
            if (tUCommonImpressionListener != null) {
                tUCommonImpressionListener.onAdVideoPlayStart();
                tUCommonImpressionListener.onAdImpression();
            }
        }
    }

    public void clearImpressionListener() {
        this.mImpressionListener = null;
    }

    public int getAdRewardCallbackType() {
        m mVar = this.serverExtraInfo;
        if (mVar != null) {
            return mVar.n();
        }
        return 1;
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void internalFormatShow(Activity activity, ViewGroup viewGroup, TUCommonImpressionListener tUCommonImpressionListener) {
        this.mImpressionListener = new CustomRewardedVideoEventListener() { // from class: com.thinkup.rewardvideo.unitgroup.api.CustomRewardVideoAdapter.1
            final /* synthetic */ TUCommonImpressionListener val$atCommonImpressionListener;
            final /* synthetic */ CustomRewardedVideoEventListener val$rewardedVideoListener;

            public AnonymousClass1(CustomRewardedVideoEventListener customRewardedVideoEventListener, TUCommonImpressionListener tUCommonImpressionListener2) {
                customRewardedVideoEventListener = customRewardedVideoEventListener;
                tUCommonImpressionListener = tUCommonImpressionListener2;
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onAgainReward() {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onAgainReward();
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onAgainRewardFailed() {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onAgainRewardFailed();
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onDeeplinkCallback(boolean z) {
                TUCommonImpressionListener tUCommonImpressionListener2 = tUCommonImpressionListener;
                if (tUCommonImpressionListener2 != null) {
                    tUCommonImpressionListener2.onDeeplinkCallback(z);
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onDownloadConfirm(Context context, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
                TUCommonImpressionListener tUCommonImpressionListener2 = tUCommonImpressionListener;
                if (tUCommonImpressionListener2 != null) {
                    tUCommonImpressionListener2.onDownloadConfirm(context, tUNetworkConfirmInfo);
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onReward() {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onReward();
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onRewardFailed() {
                TUCommonImpressionListener tUCommonImpressionListener2 = tUCommonImpressionListener;
                if (tUCommonImpressionListener2 != null) {
                    tUCommonImpressionListener2.onAdRewardFailed();
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onRewardedVideoAdAgainPlayClicked() {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onRewardedVideoAdAgainPlayClicked();
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onRewardedVideoAdAgainPlayEnd() {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onRewardedVideoAdAgainPlayEnd();
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onRewardedVideoAdAgainPlayFailed(String str, String str2) {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onRewardedVideoAdAgainPlayFailed(str, str2);
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onRewardedVideoAdAgainPlayStart() {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onRewardedVideoAdAgainPlayStart();
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onRewardedVideoAdClosed() {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onRewardedVideoAdClosed();
                    return;
                }
                TUCommonImpressionListener tUCommonImpressionListener2 = tUCommonImpressionListener;
                if (tUCommonImpressionListener2 != null) {
                    tUCommonImpressionListener2.onAdDismiss();
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onRewardedVideoAdPlayClicked() {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onRewardedVideoAdPlayClicked();
                    return;
                }
                TUCommonImpressionListener tUCommonImpressionListener2 = tUCommonImpressionListener;
                if (tUCommonImpressionListener2 != null) {
                    tUCommonImpressionListener2.onAdClick();
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onRewardedVideoAdPlayEnd() {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onRewardedVideoAdPlayEnd();
                    return;
                }
                TUCommonImpressionListener tUCommonImpressionListener2 = tUCommonImpressionListener;
                if (tUCommonImpressionListener2 != null) {
                    tUCommonImpressionListener2.onAdVideoPlayEnd();
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onRewardedVideoAdPlayFailed(String str, String str2) {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onRewardedVideoAdPlayFailed(str, str2);
                    return;
                }
                TUCommonImpressionListener tUCommonImpressionListener2 = tUCommonImpressionListener;
                if (tUCommonImpressionListener2 != null) {
                    tUCommonImpressionListener2.onAdShowFail(str, str2);
                }
            }

            @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
            public final void onRewardedVideoAdPlayStart() {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = customRewardedVideoEventListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onRewardedVideoAdPlayStart();
                    return;
                }
                TUCommonImpressionListener tUCommonImpressionListener2 = tUCommonImpressionListener;
                if (tUCommonImpressionListener2 != null) {
                    tUCommonImpressionListener2.onAdVideoPlayStart();
                    tUCommonImpressionListener.onAdImpression();
                }
            }
        };
        try {
            show(activity);
        } catch (Throwable th) {
            if (this.mImpressionListener != null) {
                this.mImpressionListener.onRewardedVideoAdPlayFailed("", "show failed: " + th.getMessage());
            }
        }
    }

    public abstract void show(Activity activity);
}
