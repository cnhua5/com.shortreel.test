package com.thinkup.basead.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.ui.MraidContainerView;
import com.thinkup.basead.ui.om.o0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class MraidSplashTUView extends BaseSplashTUView {
    boolean m;
    MraidContainerView o;

    /* renamed from: com.thinkup.basead.ui.MraidSplashTUView$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MraidSplashTUView mraidSplashTUView = MraidSplashTUView.this;
            if (mraidSplashTUView.o0n == null) {
                return;
            }
            MraidSplashTUView.super.n0m();
        }
    }

    public MraidSplashTUView(Context context) {
        super(context);
    }

    private void m0() {
        if (this.moo.nm() && this.o == null) {
            return;
        }
        super.o(this.mo0.nn.no0() < 0 ? 100 : this.mo0.nn.no0(), new AnonymousClass3());
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView, com.thinkup.basead.ui.BaseTUView
    public void destroy() {
        super.destroy();
        MraidContainerView mraidContainerView = this.o;
        if (mraidContainerView != null) {
            mraidContainerView.release();
        }
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView
    public final void mm() {
        int size = this.mn0.size();
        for (int i = 0; i < size; i++) {
            View view = this.mn0.get(i);
            if (view != null) {
                view.setOnClickListener(this.oon);
            }
        }
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        MraidContainerView mraidContainerView = this.o;
        if (mraidContainerView != null) {
            mraidContainerView.fireMraidIsViewable(z);
        }
    }

    /* renamed from: com.thinkup.basead.ui.MraidSplashTUView$2, reason: invalid class name */
    public class AnonymousClass2 implements MraidContainerView.o {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.ui.MraidContainerView.o
        public final void m() {
            MraidSplashTUView.this.a_(106);
            MraidSplashTUView.this.mm();
        }

        @Override // com.thinkup.basead.ui.MraidContainerView.o
        public final void n() {
            MraidSplashTUView.this.o(on.o(on.mn, on.n00));
            MraidSplashTUView.this.o(true, 5);
        }

        @Override // com.thinkup.basead.ui.MraidContainerView.o
        public final void o(String str) {
            MraidSplashTUView.this.moo.oon(str);
            MraidSplashTUView.this.o(1, 13);
        }

        @Override // com.thinkup.basead.ui.MraidContainerView.o
        public final void o() {
            try {
                MraidSplashTUView.o(MraidSplashTUView.this);
            } catch (Throwable unused) {
            }
        }
    }

    public MraidSplashTUView(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.on.o oVar) {
        super(context, oomVar, oooVar, oVar);
    }

    private void m() {
        if (this.nm0 != null) {
            o((View) this);
            this.nm0.o(findViewById(o0o.o(getContext(), "myoffer_splash_skip_area", "id")));
        }
        MraidContainerView mraidContainerView = new MraidContainerView(getContext(), this.moo, this.mo0, this.nm0, new AnonymousClass2());
        this.o = mraidContainerView;
        mraidContainerView.setNeedRegisterVolumeChangeReceiver(true);
        this.o.init();
        FrameLayout frameLayout = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_splash_web", "id"));
        if (frameLayout != null) {
            this.o.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(this.o);
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o() {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_web_splash_ad_layout", "layout"), this);
        o0 o0Var = this.om0;
        if (o0Var != null) {
            o0Var.o(-102).o(new com.thinkup.basead.ui.o0.o() { // from class: com.thinkup.basead.ui.MraidSplashTUView.1
                @Override // com.thinkup.basead.ui.o0.o
                public final void o(int i, int i2) {
                    MraidSplashTUView.this.o(i, i2);
                }
            }).o(getContext(), this);
        }
        if (this.nm0 != null) {
            o((View) this);
            this.nm0.o(findViewById(o0o.o(getContext(), "myoffer_splash_skip_area", "id")));
        }
        MraidContainerView mraidContainerView = new MraidContainerView(getContext(), this.moo, this.mo0, this.nm0, new AnonymousClass2());
        this.o = mraidContainerView;
        mraidContainerView.setNeedRegisterVolumeChangeReceiver(true);
        this.o.init();
        FrameLayout frameLayout = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_splash_web", "id"));
        if (frameLayout != null) {
            this.o.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(this.o);
        }
    }

    public static /* synthetic */ void o(MraidSplashTUView mraidSplashTUView) {
        if (mraidSplashTUView.moo.nm() && mraidSplashTUView.o == null) {
            return;
        }
        super.o(mraidSplashTUView.mo0.nn.no0() < 0 ? 100 : mraidSplashTUView.mo0.nn.no0(), mraidSplashTUView.new AnonymousClass3());
    }
}
