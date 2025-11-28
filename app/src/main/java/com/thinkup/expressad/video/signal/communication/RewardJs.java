package com.thinkup.expressad.video.signal.communication;

import android.os.Handler;
import android.os.Looper;
import com.thinkup.expressad.foundation.m0.oom;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class RewardJs extends BaseRewardJs implements IRewardBridge {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final /* synthetic */ int f15106oOooOoOooO = 0;
    private Handler mm = new Handler(Looper.getMainLooper());

    @Override // com.thinkup.expressad.video.signal.communication.BaseRewardJs, com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void cai(final Object obj, final String str) throws JSONException {
        if (oom.m()) {
            super.cai(obj, str);
        } else {
            this.mm.post(new Runnable() { // from class: com.thinkup.expressad.video.signal.communication.RewardJs.9
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    RewardJs.super.cai(obj, str);
                }
            });
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5
    public void feedbackLayoutOperate(Object obj, String str) {
        super.feedbackLayoutOperate(obj, str);
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5
    public void feedbackOperate(Object obj, String str) {
        super.feedbackOperate(obj, str);
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5
    public void feedbackPopupOperate(Object obj, String str) {
        super.feedbackPopupOperate(obj, str);
    }

    @Override // com.thinkup.expressad.video.signal.communication.BaseRewardJs, com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void getEndScreenInfo(final Object obj, final String str) {
        if (oom.m()) {
            super.getEndScreenInfo(obj, str);
        } else {
            this.mm.post(new Runnable() { // from class: com.thinkup.expressad.video.signal.communication.RewardJs.1
                @Override // java.lang.Runnable
                public void run() {
                    RewardJs.super.getEndScreenInfo(obj, str);
                }
            });
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.BaseRewardJs, com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void gial(final Object obj, final String str) throws JSONException {
        if (oom.m()) {
            super.gial(obj, str);
        } else {
            this.mm.post(new Runnable() { // from class: com.thinkup.expressad.video.signal.communication.RewardJs.10
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    RewardJs.super.gial(obj, str);
                }
            });
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.BaseRewardJs, com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void handlerPlayableException(final Object obj, final String str) {
        if (oom.m()) {
            super.handlerPlayableException(obj, str);
        } else {
            this.mm.post(new Runnable() { // from class: com.thinkup.expressad.video.signal.communication.RewardJs.7
                @Override // java.lang.Runnable
                public void run() {
                    RewardJs.super.handlerPlayableException(obj, str);
                }
            });
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.BaseRewardJs, com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void install(final Object obj, final String str) {
        if (oom.m()) {
            super.install(obj, str);
        } else {
            this.mm.post(new Runnable() { // from class: com.thinkup.expressad.video.signal.communication.RewardJs.2
                @Override // java.lang.Runnable
                public void run() {
                    RewardJs.super.install(obj, str);
                }
            });
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.BaseRewardJs, com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void notifyCloseBtn(final Object obj, final String str) {
        if (oom.m()) {
            super.notifyCloseBtn(obj, str);
        } else {
            this.mm.post(new Runnable() { // from class: com.thinkup.expressad.video.signal.communication.RewardJs.3
                @Override // java.lang.Runnable
                public void run() {
                    RewardJs.super.notifyCloseBtn(obj, str);
                }
            });
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.BaseRewardJs, com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void openURL(final Object obj, final String str) throws JSONException {
        if (oom.m()) {
            super.openURL(obj, str);
        } else {
            this.mm.post(new Runnable() { // from class: com.thinkup.expressad.video.signal.communication.RewardJs.8
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    RewardJs.super.openURL(obj, str);
                }
            });
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.BaseRewardJs, com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void setOrientation(final Object obj, final String str) {
        if (oom.m()) {
            super.setOrientation(obj, str);
        } else {
            this.mm.post(new Runnable() { // from class: com.thinkup.expressad.video.signal.communication.RewardJs.6
                @Override // java.lang.Runnable
                public void run() {
                    RewardJs.super.setOrientation(obj, str);
                }
            });
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.BaseRewardJs, com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void toggleCloseBtn(final Object obj, final String str) {
        if (oom.m()) {
            super.toggleCloseBtn(obj, str);
        } else {
            this.mm.post(new Runnable() { // from class: com.thinkup.expressad.video.signal.communication.RewardJs.4
                @Override // java.lang.Runnable
                public void run() {
                    RewardJs.super.toggleCloseBtn(obj, str);
                }
            });
        }
    }

    @Override // com.thinkup.expressad.video.signal.communication.BaseRewardJs, com.thinkup.expressad.video.signal.communication.IRewardBridge
    public void triggerCloseBtn(final Object obj, final String str) {
        if (oom.m()) {
            super.triggerCloseBtn(obj, str);
        } else {
            this.mm.post(new Runnable() { // from class: com.thinkup.expressad.video.signal.communication.RewardJs.5
                @Override // java.lang.Runnable
                public void run() {
                    RewardJs.super.getEndScreenInfo(obj, str);
                }
            });
        }
    }
}
