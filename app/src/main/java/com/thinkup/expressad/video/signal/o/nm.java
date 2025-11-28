package com.thinkup.expressad.video.signal.o;

import com.thinkup.expressad.video.module.TUVideoView;

/* loaded from: classes7.dex */
public final class nm extends on {
    private TUVideoView ooo;

    public nm(TUVideoView tUVideoView) {
        this.ooo = tUVideoView;
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void alertWebViewShowed() {
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.alertWebViewShowed();
        } else {
            super.alertWebViewShowed();
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void closeVideoOperate(int i, int i2) {
        super.closeVideoOperate(i, i2);
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.closeVideoOperate(i, i2);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void dismissAllAlert() {
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.dismissAllAlert();
        } else {
            super.dismissAllAlert();
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final int getBorderViewHeight() {
        TUVideoView tUVideoView = this.ooo;
        return tUVideoView != null ? tUVideoView.getBorderViewHeight() : super.getBorderViewHeight();
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final int getBorderViewLeft() {
        TUVideoView tUVideoView = this.ooo;
        return tUVideoView != null ? tUVideoView.getBorderViewLeft() : super.getBorderViewLeft();
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final int getBorderViewRadius() {
        TUVideoView tUVideoView = this.ooo;
        return tUVideoView != null ? tUVideoView.getBorderViewRadius() : super.getBorderViewRadius();
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final int getBorderViewTop() {
        TUVideoView tUVideoView = this.ooo;
        return tUVideoView != null ? tUVideoView.getBorderViewTop() : super.getBorderViewTop();
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final int getBorderViewWidth() {
        TUVideoView tUVideoView = this.ooo;
        return tUVideoView != null ? tUVideoView.getBorderViewWidth() : super.getBorderViewWidth();
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final String getCurrentProgress() {
        TUVideoView tUVideoView = this.ooo;
        return tUVideoView != null ? tUVideoView.getCurrentProgress() : super.getCurrentProgress();
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void hideAlertView(int i) {
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.hideAlertView(i);
        } else {
            super.hideAlertView(i);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final boolean isH5Canvas() {
        TUVideoView tUVideoView = this.ooo;
        return tUVideoView != null ? tUVideoView.isH5Canvas() : super.isH5Canvas();
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void progressOperate(int i, int i2) {
        super.progressOperate(i, i2);
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.progressOperate(i, i2);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void setCover(boolean z) {
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.setCover(z);
        } else {
            super.setCover(z);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void setScaleFitXY(int i) {
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.setScaleFitXY(i);
        } else {
            super.setScaleFitXY(i);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void setVisible(int i) {
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.setVisible(i);
        } else {
            super.setVisible(i);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void showAlertView() {
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.showAlertView();
        } else {
            super.showAlertView();
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void showIVRewardAlertView(String str) {
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.showIVRewardAlertView(str);
        } else {
            super.showIVRewardAlertView(str);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void showVideoLocation(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        super.showVideoLocation(i, i2, i3, i4, i5, i6, i7, i8, i9);
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.showVideoLocation(i, i2, i3, i4, i5, i6, i7, i8, i9);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void soundOperate(int i, int i2) {
        super.soundOperate(i, i2);
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.soundOperate(i, i2);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void videoOperate(int i) {
        super.videoOperate(i);
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.videoOperate(i);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.on, com.thinkup.expressad.video.signal.mm
    public final void soundOperate(int i, int i2, String str) {
        super.soundOperate(i, i2, str);
        TUVideoView tUVideoView = this.ooo;
        if (tUVideoView != null) {
            tUVideoView.soundOperate(i, i2, str);
        }
    }
}
