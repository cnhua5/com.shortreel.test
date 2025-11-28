package com.thinkup.basead.ui.h5template;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.thinkup.basead.m.n.o0;
import com.thinkup.basead.m.oo;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.ui.BaseScreenTUView;
import com.thinkup.basead.ui.BaseTUView;
import com.thinkup.basead.ui.CloseImageView;
import com.thinkup.basead.ui.component.o;
import com.thinkup.basead.ui.improveclick.mn;
import com.thinkup.basead.webtemplet.WTWebContainerView;
import com.thinkup.basead.webtemplet.WTWebView;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import java.util.List;

/* loaded from: classes7.dex */
public class WTWebViewBaseScreenTUView extends BaseScreenTUView {
    final int nmm;
    private final String nmn;
    WTWebContainerView nmo;

    public WTWebViewBaseScreenTUView(Context context) {
        super(context);
        this.nmn = WTWebViewBaseScreenTUView.class.getSimpleName();
        this.nmm = 1;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void a_(int i) {
        super.a_(i);
        if (this.nmo != null) {
            mn mnVar = this.n0o;
            this.nmo.notifyInnerAdEvent(i, mnVar != null ? mnVar.m() : null);
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void m0o() {
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final CloseImageView mmo() {
        return null;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void mnm() {
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void moo() {
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void n0() {
        mno();
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final boolean nm0() {
        return false;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final int no() {
        return 8;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final boolean o(int i) {
        return false;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final int om() {
        return 100;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void on0() {
        CloseImageView closeImageView = this.ooo;
        if (closeImageView != null) {
            closeImageView.setVisibility(0);
            this.ooo.setAlpha(0.2f);
            this.ooo.animate().alpha(1.0f).setDuration(1000L).start();
            this.ooo.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.h5template.WTWebViewBaseScreenTUView.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WTWebViewBaseScreenTUView.this.ono();
                }
            });
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void ono() {
        m(9);
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void m() {
        super.m();
        WTWebContainerView wTWebContainerView = new WTWebContainerView(getContext(), this.moo, this.mo0, new WTWebContainerView.o() { // from class: com.thinkup.basead.ui.h5template.WTWebViewBaseScreenTUView.1
            @Override // com.thinkup.basead.webtemplet.WTWebContainerView.o
            public final void m() {
                if (((BaseScreenTUView) WTWebViewBaseScreenTUView.this).ooo != null) {
                    ((BaseScreenTUView) WTWebViewBaseScreenTUView.this).ooo.setVisibility(8);
                }
                WTWebViewBaseScreenTUView.this.a_(302);
                if (3 != ((BaseScreenTUView) WTWebViewBaseScreenTUView.this).o || oo.o(((BaseTUView) WTWebViewBaseScreenTUView.this).moo, ((BaseTUView) WTWebViewBaseScreenTUView.this).mo0)) {
                    return;
                }
                WTWebViewBaseScreenTUView.this.n00();
            }

            @Override // com.thinkup.basead.webtemplet.WTWebContainerView.o
            public final void o() {
            }

            @Override // com.thinkup.basead.webtemplet.WTWebContainerView.o
            public final void o(om omVar) {
                WTWebViewBaseScreenTUView.this.o(on.o(on.mn, on.nmm + omVar.n()));
                WTWebViewBaseScreenTUView.this.m(10);
            }
        });
        this.nmo = wTWebContainerView;
        o oVar = this.n00;
        if (oVar != null) {
            oVar.o(wTWebContainerView);
            this.n00.m(true);
        }
        Object oVar2 = null;
        try {
            if (o0.o(this.moo)) {
                WTWebView wTWebViewO0 = o0.o0(o0.o((oom) null, this.moo, 3));
                if (wTWebViewO0 != null) {
                    oVar2 = wTWebViewO0.getJsCommunicationObject();
                }
            } else {
                oVar2 = new com.thinkup.basead.webtemplet.adformat.intestitial.o();
            }
            if (oVar2 != null && (oVar2 instanceof com.thinkup.basead.webtemplet.adformat.intestitial.o)) {
                ((com.thinkup.basead.webtemplet.adformat.intestitial.o) oVar2).o(this.n00);
                ((com.thinkup.basead.webtemplet.adformat.intestitial.o) oVar2).o(new com.thinkup.basead.webtemplet.adformat.o0() { // from class: com.thinkup.basead.ui.h5template.WTWebViewBaseScreenTUView.2
                    @Override // com.thinkup.basead.webtemplet.adformat.o
                    public final void m(int i) {
                        if (i == 1) {
                            WTWebViewBaseScreenTUView.this.a_(303);
                        } else {
                            WTWebViewBaseScreenTUView.this.a_(304);
                        }
                    }

                    @Override // com.thinkup.basead.webtemplet.adformat.o0
                    public final void n() {
                        WTWebViewBaseScreenTUView.this.mnn();
                    }

                    @Override // com.thinkup.basead.webtemplet.adformat.o
                    public final void o(int i, int i2) {
                        WTWebViewBaseScreenTUView.this.o(i, i2);
                    }

                    @Override // com.thinkup.basead.webtemplet.adformat.o
                    public final void o(int i) {
                        WTWebViewBaseScreenTUView.this.m(i);
                    }

                    @Override // com.thinkup.basead.webtemplet.adformat.o
                    public final void m() {
                        ((BaseTUView) WTWebViewBaseScreenTUView.this).n00.n(0);
                        WTWebViewBaseScreenTUView.this.o0n();
                    }

                    @Override // com.thinkup.basead.webtemplet.adformat.o
                    public final void o(String str, String str2) {
                        WTWebViewBaseScreenTUView.this.o(on.o(on.mn, on.nmm + str + "," + str2));
                        WTWebViewBaseScreenTUView.this.m(10);
                    }

                    @Override // com.thinkup.basead.webtemplet.adformat.o
                    public final void o() {
                        WTWebViewBaseScreenTUView.this.nm();
                    }
                });
            }
        } catch (Throwable unused) {
        }
        if (oVar2 != null && (oVar2 instanceof com.thinkup.basead.webtemplet.adformat.intestitial.o)) {
            this.nmo.init(oVar2);
            if (this.o0o != null) {
                this.nmo.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.o0o.addView(this.nmo, 1);
                return;
            }
            return;
        }
        o(on.o(on.mn, "Adx template show fail without exception:empty jsCommunication"));
        m(10);
    }

    public WTWebViewBaseScreenTUView(Context context, oom oomVar, ooo oooVar, String str, int i, int i2) {
        super(context, oomVar, oooVar, str, i, i2);
        this.nmn = WTWebViewBaseScreenTUView.class.getSimpleName();
        this.nmm = 1;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o() {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_h5_template_half_screen", "layout"), this);
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void o(List<Bitmap> list) {
        super.o(list);
        this.n00.n(4);
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void m(int i) {
        super.onm();
        WTWebContainerView wTWebContainerView = this.nmo;
        if (wTWebContainerView != null) {
            wTWebContainerView.release();
        }
        super.m(i);
    }
}
