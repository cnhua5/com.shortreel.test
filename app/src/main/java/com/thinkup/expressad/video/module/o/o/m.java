package com.thinkup.expressad.video.module.o.o;

import com.thinkup.expressad.video.module.TUContainerView;
import com.thinkup.expressad.video.module.TUVideoView;

/* loaded from: classes7.dex */
public final class m extends o0 {
    private TUContainerView nnm;
    private TUVideoView nno;

    public m(TUVideoView tUVideoView, TUContainerView tUContainerView, com.thinkup.expressad.foundation.o0.o0 o0Var, com.thinkup.expressad.videocommon.n.n nVar, com.thinkup.expressad.videocommon.m.o oVar, String str, String str2, com.thinkup.expressad.video.module.o.o oVar2, int i, boolean z) {
        super(o0Var, oVar, nVar, str, str2, oVar2, i, z);
        this.nno = tUVideoView;
        this.nnm = tUContainerView;
        if (tUVideoView == null || tUContainerView == null) {
            this.n0n = false;
        }
    }

    @Override // com.thinkup.expressad.video.module.o.o.o0, com.thinkup.expressad.video.module.o.o.mn, com.thinkup.expressad.video.module.o.o.om, com.thinkup.expressad.video.module.o.o
    public final void o(int i, Object obj) {
        if (this.n0n) {
            if (i == 8) {
                TUContainerView tUContainerView = this.nnm;
                if (tUContainerView == null) {
                    TUVideoView tUVideoView = this.nno;
                    if (tUVideoView != null) {
                        tUVideoView.showAlertView();
                    }
                } else if (tUContainerView.showAlertWebView()) {
                    TUVideoView tUVideoView2 = this.nno;
                    if (tUVideoView2 != null) {
                        tUVideoView2.alertWebViewShowed();
                    }
                } else {
                    TUVideoView tUVideoView3 = this.nno;
                    if (tUVideoView3 != null) {
                        tUVideoView3.showAlertView();
                    }
                }
            } else if (i == 107) {
                this.nnm.showVideoClickView(-1);
                this.nno.setCover(false);
                this.nno.videoOperate(1);
            } else if (i == 112) {
                this.nno.setCover(true);
                this.nno.videoOperate(2);
            } else if (i == 115) {
                this.nnm.resizeMiniCard(this.nno.getBorderViewWidth(), this.nno.getBorderViewHeight(), this.nno.getBorderViewRadius());
            }
        }
        super.o(i, obj);
    }
}
