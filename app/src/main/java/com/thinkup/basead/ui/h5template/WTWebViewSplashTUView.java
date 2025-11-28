package com.thinkup.basead.ui.h5template;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.thinkup.basead.m.n.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.ui.BaseSdkSplashTUView;
import com.thinkup.basead.ui.BaseSplashTUView;
import com.thinkup.basead.ui.BaseTUView;
import com.thinkup.basead.ui.component.o;
import com.thinkup.basead.ui.improveclick.mn;
import com.thinkup.basead.webtemplet.WTWebContainerView;
import com.thinkup.basead.webtemplet.WTWebView;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class WTWebViewSplashTUView extends BaseSdkSplashTUView {
    final int m;
    private final String n;
    WTWebContainerView o;

    public WTWebViewSplashTUView(Context context) {
        super(context);
        this.n = WTWebViewBaseScreenTUView.class.getSimpleName();
        this.m = 1;
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView, com.thinkup.basead.ui.BaseSplashTUView, com.thinkup.basead.ui.BaseTUView
    public final void a_(int i) {
        super.a_(i);
        if (this.o != null) {
            mn mnVar = this.n0o;
            this.o.notifyInnerAdEvent(i, mnVar != null ? mnVar.m() : null);
        }
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView, com.thinkup.basead.ui.BaseTUView
    public void destroy() {
        super.destroy();
        WTWebContainerView wTWebContainerView = this.o;
        if (wTWebContainerView != null) {
            wTWebContainerView.release();
        }
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void m() {
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView
    public boolean needShowSplashEndCard() {
        return false;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final boolean nm0() {
        return false;
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void o0() {
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView, com.thinkup.basead.ui.BaseTUView
    public final int om() {
        return 100;
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void m0() {
        super.m0();
        WTWebContainerView wTWebContainerView = new WTWebContainerView(getContext(), this.moo, this.mo0, new WTWebContainerView.o() { // from class: com.thinkup.basead.ui.h5template.WTWebViewSplashTUView.1
            @Override // com.thinkup.basead.webtemplet.WTWebContainerView.o
            public final void m() {
                WTWebViewSplashTUView.this.a_(302);
                WTWebViewSplashTUView wTWebViewSplashTUView = WTWebViewSplashTUView.this;
                WTWebViewSplashTUView.super.o(((BaseTUView) wTWebViewSplashTUView).mo0.nn.no0() < 0 ? 100 : ((BaseTUView) WTWebViewSplashTUView.this).mo0.nn.no0(), new Runnable() { // from class: com.thinkup.basead.ui.h5template.WTWebViewSplashTUView.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (((BaseSplashTUView) WTWebViewSplashTUView.this).o0n == null) {
                            return;
                        }
                        WTWebViewSplashTUView.this.n0m();
                    }
                });
            }

            @Override // com.thinkup.basead.webtemplet.WTWebContainerView.o
            public final void o() {
            }

            @Override // com.thinkup.basead.webtemplet.WTWebContainerView.o
            public final void o(om omVar) {
                WTWebViewSplashTUView.this.o(on.o(on.mn, on.nmm + omVar.n()));
                WTWebViewSplashTUView.this.o(true, 10);
            }
        });
        this.o = wTWebContainerView;
        o oVar = this.n00;
        if (oVar != null) {
            oVar.o(wTWebContainerView);
        }
        Object oVar2 = null;
        try {
            if (o0.o(this.moo)) {
                WTWebView wTWebViewO0 = o0.o0(o0.o((oom) null, this.moo, 3));
                if (wTWebViewO0 != null) {
                    oVar2 = wTWebViewO0.getJsCommunicationObject();
                }
            } else {
                oVar2 = new com.thinkup.basead.webtemplet.adformat.splash.o();
            }
            if (oVar2 != null && (oVar2 instanceof com.thinkup.basead.webtemplet.adformat.splash.o)) {
                ((com.thinkup.basead.webtemplet.adformat.splash.o) oVar2).o(this.n00);
                ((com.thinkup.basead.webtemplet.adformat.splash.o) oVar2).o(new com.thinkup.basead.webtemplet.adformat.o() { // from class: com.thinkup.basead.ui.h5template.WTWebViewSplashTUView.2
                    @Override // com.thinkup.basead.webtemplet.adformat.o
                    public final void m(int i) {
                        if (i == 1) {
                            WTWebViewSplashTUView.this.a_(303);
                        } else {
                            WTWebViewSplashTUView.this.a_(304);
                        }
                    }

                    @Override // com.thinkup.basead.webtemplet.adformat.o
                    public final void o(int i, int i2) {
                        WTWebViewSplashTUView.this.o(i, i2);
                    }

                    @Override // com.thinkup.basead.webtemplet.adformat.o
                    public final void o(int i) {
                        WTWebViewSplashTUView.this.o(true, i);
                    }

                    @Override // com.thinkup.basead.webtemplet.adformat.o
                    public final void m() {
                        ((BaseTUView) WTWebViewSplashTUView.this).n00.n(0);
                        WTWebViewSplashTUView.this.n0();
                    }

                    @Override // com.thinkup.basead.webtemplet.adformat.o
                    public final void o(String str, String str2) {
                        WTWebViewSplashTUView.this.o(on.o(on.mn, on.nmm + str + "," + str2));
                        WTWebViewSplashTUView.this.o(true, 10);
                    }

                    @Override // com.thinkup.basead.webtemplet.adformat.o
                    public final void o() {
                        WTWebViewSplashTUView.this.no();
                    }
                });
            }
        } catch (Throwable unused) {
        }
        if (oVar2 == null || !(oVar2 instanceof com.thinkup.basead.webtemplet.adformat.splash.o)) {
            o(on.o(on.mn, "Adx template show fail without exception:empty jsCommunication"));
            o(true, 10);
        } else {
            this.o.init(oVar2);
            this.o.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            addView(this.o, 1);
        }
    }

    public WTWebViewSplashTUView(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.on.o oVar) {
        super(context, oomVar, oooVar, oVar);
        this.n = WTWebViewBaseScreenTUView.class.getSimpleName();
        this.m = 1;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o() {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_h5_template_splash", "layout"), this);
        m0();
    }
}
