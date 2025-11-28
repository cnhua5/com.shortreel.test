package com.thinkup.expressad.video.module.o.o;

import com.thinkup.expressad.video.signal.factory.IJSFactory;

/* loaded from: classes7.dex */
public final class n extends o0 {
    private IJSFactory nno;

    public n(IJSFactory iJSFactory, com.thinkup.expressad.foundation.o0.o0 o0Var, com.thinkup.expressad.videocommon.n.n nVar, com.thinkup.expressad.videocommon.m.o oVar, String str, String str2, com.thinkup.expressad.video.module.o.o oVar2, int i, boolean z) {
        super(o0Var, oVar, nVar, str, str2, oVar2, i, z);
        this.nno = iJSFactory;
        if (iJSFactory == null) {
            this.n0n = false;
        }
    }

    @Override // com.thinkup.expressad.video.module.o.o.o0, com.thinkup.expressad.video.module.o.o.mn, com.thinkup.expressad.video.module.o.o.om, com.thinkup.expressad.video.module.o.o
    public final void o(int i, Object obj) {
        if (this.n0n) {
            if (i != 8) {
                if (i == 105) {
                    this.nno.getJSNotifyProxy().o(3, obj.toString());
                    i = -1;
                } else if (i == 107) {
                    this.nno.getJSContainerModule().showVideoClickView(-1);
                    this.nno.getJSVideoModule().setCover(false);
                    this.nno.getJSVideoModule().videoOperate(1);
                } else if (i == 112) {
                    this.nno.getJSVideoModule().setCover(true);
                    this.nno.getJSVideoModule().videoOperate(2);
                } else if (i == 115) {
                    com.thinkup.expressad.video.signal.mm jSVideoModule = this.nno.getJSVideoModule();
                    this.nno.getJSContainerModule().resizeMiniCard(jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
                }
            } else if (this.nno.getJSContainerModule().showAlertWebView()) {
                this.nno.getJSVideoModule().alertWebViewShowed();
            } else {
                this.nno.getJSVideoModule().showAlertView();
            }
        }
        super.o(i, obj);
    }
}
