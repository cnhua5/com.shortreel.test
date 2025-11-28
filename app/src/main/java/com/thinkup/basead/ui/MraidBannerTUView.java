package com.thinkup.basead.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.thinkup.basead.ui.MraidContainerView;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.oo0.oo;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class MraidBannerTUView extends BaseBannerTUView {
    boolean m0;
    boolean om;
    boolean on;
    MraidContainerView oo;

    public MraidBannerTUView(Context context) {
        super(context);
    }

    private void mm() {
        int iO;
        int iO2;
        String strOn0 = this.mo0.nn.on0();
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_web_banner_ad_layout", "layout"), this);
        this.m = (CloseImageView) findViewById(o0o.o(getContext(), "myoffer_banner_close", "id"));
        iO = o0o.o(getContext(), 50.0f);
        iO2 = o0o.o(getContext(), 320.0f);
        strOn0.getClass();
        switch (strOn0) {
            case "300x250":
                iO2 = o0o.o(getContext(), 300.0f);
                iO = o0o.o(getContext(), 250.0f);
                break;
            case "320x90":
                iO2 = o0o.o(getContext(), 320.0f);
                iO = o0o.o(getContext(), 90.0f);
                break;
            case "728x90":
                iO2 = o0o.o(getContext(), 720.0f);
                iO = o0o.o(getContext(), 90.0f);
                break;
        }
        int iMin = Math.min(iO2, getResources().getDisplayMetrics().widthPixels);
        if (this.nm0 != null) {
            o(findViewById(o0o.o(getContext(), "myoffer_banner_root", "id")));
            this.nm0.o(this.m);
        }
        MraidContainerView mraidContainerView = new MraidContainerView(getContext(), this.moo, this.mo0, this.nm0, new AnonymousClass1());
        this.oo = mraidContainerView;
        mraidContainerView.init();
        FrameLayout frameLayout = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_banner_web", "id"));
        this.oo.setMinimumHeight(o0o.o(getContext(), 50.0f));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iMin, iO);
        layoutParams.gravity = 17;
        frameLayout.addView(this.oo, 0, layoutParams);
        setLayoutParams(new ViewGroup.LayoutParams(iMin, iO));
        if (this.mo0.nn.ono() != 0) {
            this.m.setVisibility(8);
        } else {
            this.m.setVisibility(0);
            o((m) this.m, false);
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public void destroy() {
        super.destroy();
        MraidContainerView mraidContainerView = this.oo;
        if (mraidContainerView != null) {
            mraidContainerView.release();
        }
    }

    @Override // com.thinkup.basead.ui.BaseBannerTUView
    public final void m() {
        if (this.oo == null) {
            return;
        }
        super.m();
    }

    public final synchronized void m0() {
        if (this.om && this.on && !this.m0) {
            this.m0 = true;
            oo.o(this.mo0, this.moo);
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o() {
        int iO;
        int iO2;
        String strOn0 = this.mo0.nn.on0();
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_web_banner_ad_layout", "layout"), this);
        this.m = (CloseImageView) findViewById(o0o.o(getContext(), "myoffer_banner_close", "id"));
        iO = o0o.o(getContext(), 50.0f);
        iO2 = o0o.o(getContext(), 320.0f);
        strOn0.getClass();
        switch (strOn0) {
            case "300x250":
                iO2 = o0o.o(getContext(), 300.0f);
                iO = o0o.o(getContext(), 250.0f);
                break;
            case "320x90":
                iO2 = o0o.o(getContext(), 320.0f);
                iO = o0o.o(getContext(), 90.0f);
                break;
            case "728x90":
                iO2 = o0o.o(getContext(), 720.0f);
                iO = o0o.o(getContext(), 90.0f);
                break;
        }
        int iMin = Math.min(iO2, getResources().getDisplayMetrics().widthPixels);
        if (this.nm0 != null) {
            o(findViewById(o0o.o(getContext(), "myoffer_banner_root", "id")));
            this.nm0.o(this.m);
        }
        MraidContainerView mraidContainerView = new MraidContainerView(getContext(), this.moo, this.mo0, this.nm0, new AnonymousClass1());
        this.oo = mraidContainerView;
        mraidContainerView.init();
        FrameLayout frameLayout = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_banner_web", "id"));
        this.oo.setMinimumHeight(o0o.o(getContext(), 50.0f));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iMin, iO);
        layoutParams.gravity = 17;
        frameLayout.addView(this.oo, 0, layoutParams);
        setLayoutParams(new ViewGroup.LayoutParams(iMin, iO));
        if (this.mo0.nn.ono() == 0) {
            this.m.setVisibility(0);
            o((m) this.m, false);
        } else {
            this.m.setVisibility(8);
        }
        com.thinkup.basead.ui.om.o oVar = new com.thinkup.basead.ui.om.o(this.moo, this.mo0);
        this.o0 = oVar;
        oVar.m(this);
    }

    @Override // com.thinkup.basead.ui.BaseBannerTUView, com.thinkup.basead.ui.BaseTUView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.on = true;
        m0();
    }

    @Override // com.thinkup.basead.ui.BaseTUView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.on = false;
    }

    /* renamed from: com.thinkup.basead.ui.MraidBannerTUView$1, reason: invalid class name */
    public class AnonymousClass1 implements MraidContainerView.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.ui.MraidContainerView.o
        public final void m() {
        }

        @Override // com.thinkup.basead.ui.MraidContainerView.o
        public final void n() {
        }

        @Override // com.thinkup.basead.ui.MraidContainerView.o
        public final void o(String str) {
            MraidBannerTUView.this.moo.oon(str);
            MraidBannerTUView.this.o(1, 13);
        }

        @Override // com.thinkup.basead.ui.MraidContainerView.o
        public final void o() {
            MraidBannerTUView mraidBannerTUView = MraidBannerTUView.this;
            mraidBannerTUView.om = true;
            mraidBannerTUView.m0();
            try {
                MraidBannerTUView.this.m();
            } catch (Throwable unused) {
            }
        }
    }

    public MraidBannerTUView(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.on.o oVar) {
        super(context, oomVar, oooVar, oVar);
        n();
    }
}
