package com.thinkup.basead.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.thinkup.basead.m.oo;
import com.thinkup.basead.ui.FullScreenHeaderPanelView;
import com.thinkup.basead.ui.PanelView;
import com.thinkup.basead.ui.animplayerview.BasePlayerView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.basead.ui.om.o0;
import com.thinkup.core.api.IOfferClickHandler;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ui.component.RoundImageView;
import com.thinkup.expressad.foundation.m0.mn;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class FullScreenTUView extends BaseScreenTUView {
    public static final String TAG = "FullScreenTUView";
    TextView nmm;
    ImageView nmn;
    LinearLayout nmo;
    private CountDownCloseView nn0;
    private PanelView nnm;
    private o0 nnn;
    private CloseHeaderView nno;
    private FullScreenHeaderPanelView o000;
    private long o00m;
    private long o00o;

    public FullScreenTUView(Context context) {
        super(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void nmn() {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.FullScreenTUView.nmn():void");
    }

    private void nn0() {
        if (((BaseScreenTUView) this).o == 1 && this.nm) {
            RoundImageView roundImageView = new RoundImageView(getContext().getApplicationContext());
            roundImageView.setImageResource(o0o.o(getContext(), "myoffer_reward_icon", mn.n));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(o0o.o(getContext(), 60.0f), o0o.o(getContext(), 60.0f));
            int iIndexOfChild = 2;
            if (o(this.mo)) {
                int i = this.mo;
                if (i == 2 || i == 6) {
                    layoutParams.leftMargin = this.n - o0o.o(getContext(), 330.0f);
                    layoutParams.topMargin = o0o.o(getContext(), 22.0f);
                } else {
                    layoutParams.leftMargin = o0o.o(getContext(), 12.0f);
                    layoutParams.topMargin = o0o.o(getContext(), 12.0f);
                }
            } else {
                layoutParams.leftMargin = o0o.o(getContext(), 12.0f);
                layoutParams.topMargin = o0o.o(getContext(), 12.0f);
            }
            roundImageView.setLayoutParams(layoutParams);
            try {
                iIndexOfChild = this.o0o.indexOfChild(this.o0m) + 1;
            } catch (Throwable unused) {
            }
            this.o0o.addView(roundImageView, iIndexOfChild);
        }
        LinearLayout linearLayout = this.nmo;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    private boolean nnm() {
        if (((BaseScreenTUView) this).o != 1) {
            return false;
        }
        int i = this.mm;
        return i == 1 || i == 101;
    }

    private boolean nnn() {
        return mmm();
    }

    private boolean nno() {
        return ((BaseScreenTUView) this).o == 1 && this.mm != 100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o000() {
        if (mmm() || ((BaseScreenTUView) this).o != 1 || this.mo0.nn.on00() <= 0) {
            return;
        }
        long jMin = Math.min(this.n0, this.mn);
        this.o00o = Math.max(0L, jMin - this.mo0.nn.on00());
        this.o00m = Math.min(jMin, this.mo0.nn.on00());
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public void m0() {
        super.m0();
        this.nn0 = (CountDownCloseView) findViewById(o0o.o(getContext(), "myoffer_btn_countdown_close_id", "id"));
        this.nno = (CloseHeaderView) findViewById(o0o.o(getContext(), "myoffer_btn_close_header_view_id", "id"));
        this.nnm = (PanelView) findViewById(o0o.o(getContext(), "myoffer_banner_view_for_anim_player_id", "id"));
        FullScreenHeaderPanelView fullScreenHeaderPanelView = (FullScreenHeaderPanelView) findViewById(o0o.o(getContext(), "myoffer_header_panel_view_id", "id"));
        this.o000 = fullScreenHeaderPanelView;
        if (fullScreenHeaderPanelView != null && oo.o(this.moo)) {
            this.o000.initSetting(this.moo, this.mo0, new FullScreenHeaderPanelView.o() { // from class: com.thinkup.basead.ui.FullScreenTUView.2
                @Override // com.thinkup.basead.ui.FullScreenHeaderPanelView.o
                public final void o() {
                    FullScreenTUView.this.o(1, 23);
                }
            });
            this.om0 = this.o000;
        }
        this.nmo = (LinearLayout) findViewById(o0o.o(getContext(), "myoffer_tv_reward_tips_ll_id", "id"));
        this.nmm = (TextView) findViewById(o0o.o(getContext(), "myoffer_tv_reward_tips_id", "id"));
        this.nmn = (ImageView) findViewById(o0o.o(getContext(), "myoffer_tv_reward_tips_icon_id", "id"));
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void m00() {
        super.m00();
        if (this.mm != 100) {
            n(8);
        }
        o000();
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void m0m() {
        super.m0m();
        o0 o0Var = this.nnn;
        if (o0Var != null) {
            o0Var.m();
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public void m0o() {
        super.m0o();
        o0 o0Var = this.nnn;
        if (o0Var != null) {
            o0Var.o();
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void mm() {
        super.mm();
        if (this.n00 == null || !nno()) {
            return;
        }
        if (this.n0o != null) {
            HashMap map = new HashMap();
            map.put(om.o.mm, Integer.valueOf(this.mm));
            this.n0o.o(map);
        }
        a_(125);
        this.n00.oo(this.mm);
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final ViewGroup mmn() {
        CloseHeaderView closeHeaderView = this.nno;
        return (closeHeaderView == null || closeHeaderView.getVisibility() != 0 || this.nno.getFeedbackButton() == null) ? super.mmn() : this.nno.getFeedbackButton();
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final CloseImageView mmo() {
        if (nno()) {
            if (this.mm == 101) {
                CloseHeaderView closeHeaderView = this.nno;
                if (closeHeaderView != null && closeHeaderView.getCloseImageView() != null) {
                    return this.nno.getCloseImageView();
                }
            } else {
                CountDownCloseView countDownCloseView = this.nn0;
                if (countDownCloseView != null) {
                    return countDownCloseView;
                }
            }
        }
        return super.mmo();
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final PanelView mn0() {
        PanelView panelView;
        PanelView panelView2;
        return (oo.o(this.moo, this.mo0) || (panelView2 = this.nnm) == null) ? (this.no || this.mm == 1 || (panelView = this.nnm) == null) ? super.mn0() : panelView : panelView2;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void mnn() {
        super.mnn();
        TextView textView = this.nmm;
        if (textView != null) {
            textView.setText(getContext().getString(o0o.o(getContext(), "myoffer_reward_tips_rewarded", "string")));
        }
        ImageView imageView = this.nmn;
        if (imageView != null) {
            imageView.setImageResource(o0o.o(getContext(), "reward_tips_icon_check", mn.n));
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void mno() {
        PanelView panelView;
        if (mmm()) {
            return;
        }
        if (((BaseScreenTUView) this).o != 1 || this.mm == 100) {
            super.mno();
            if (!mm0() || (panelView = this.nnm) == null) {
                return;
            }
            panelView.setVisibility(8);
            return;
        }
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar == null || !oVar.o()) {
            return;
        }
        final BasePlayerView basePlayerViewN0 = this.n00.n0();
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -getMeasuredWidth(), 0.0f, 0.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.4f);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setFillAfter(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setDuration(300L);
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: com.thinkup.basead.ui.FullScreenTUView.5
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                View view = basePlayerViewN0;
                if (view != null) {
                    view.post(new Runnable() { // from class: com.thinkup.basead.ui.FullScreenTUView.5.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            FullScreenTUView.super.mno();
                            if (FullScreenTUView.this.nnm != null) {
                                FullScreenTUView.this.nnm.setVisibility(8);
                            }
                        }
                    });
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }
        });
        basePlayerViewN0.startAnimation(animationSet);
        PanelView panelView2 = this.nnm;
        if (panelView2 == null || panelView2.getVisibility() != 0) {
            return;
        }
        this.nnm.startAnimation(animationSet);
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public void mom() {
        super.mom();
        if (((BaseScreenTUView) this).o == 1 && this.nm) {
            RoundImageView roundImageView = new RoundImageView(getContext().getApplicationContext());
            roundImageView.setImageResource(o0o.o(getContext(), "myoffer_reward_icon", mn.n));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(o0o.o(getContext(), 60.0f), o0o.o(getContext(), 60.0f));
            int iIndexOfChild = 2;
            if (o(this.mo)) {
                int i = this.mo;
                if (i == 2 || i == 6) {
                    layoutParams.leftMargin = this.n - o0o.o(getContext(), 330.0f);
                    layoutParams.topMargin = o0o.o(getContext(), 22.0f);
                } else {
                    layoutParams.leftMargin = o0o.o(getContext(), 12.0f);
                    layoutParams.topMargin = o0o.o(getContext(), 12.0f);
                }
            } else {
                layoutParams.leftMargin = o0o.o(getContext(), 12.0f);
                layoutParams.topMargin = o0o.o(getContext(), 12.0f);
            }
            roundImageView.setLayoutParams(layoutParams);
            try {
                iIndexOfChild = this.o0o.indexOfChild(this.o0m) + 1;
            } catch (Throwable unused) {
            }
            this.o0o.addView(roundImageView, iIndexOfChild);
        }
        LinearLayout linearLayout = this.nmo;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        if (nom()) {
            PanelView panelView = this.o0m;
            if (panelView != null) {
                panelView.setVisibility(8);
            }
            PanelView panelView2 = this.nnm;
            if (panelView2 != null) {
                panelView2.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    @Override // com.thinkup.basead.ui.BaseScreenTUView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void moo() {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.FullScreenTUView.moo():void");
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void n0() {
        if (mmm()) {
            return;
        }
        super.n0();
    }

    public final void nmm() {
        this.o0n.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (nom()) {
            this.o0o.addView(this.o0n, 0);
        } else {
            mn0().setVisibility(0);
            this.o0o.addView(this.o0n, 0);
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public int no() {
        com.thinkup.basead.ui.om.o oVar;
        int i = this.mo;
        if (i == 8) {
            return i;
        }
        if (this.n < this.o0) {
            return this.m0o >= this.m0m ? 1 : 5;
        }
        if (oo.o(this.moo, this.mo0) && (oVar = this.omo) != null) {
            oVar.o();
        }
        return this.m0o < this.m0m ? 2 : 6;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final m.o non() {
        return new m.InterfaceC0512m() { // from class: com.thinkup.basead.ui.FullScreenTUView.6
            @Override // com.thinkup.basead.ui.improveclick.m.InterfaceC0512m
            public final void m() {
                FullScreenTUView.this.ooo();
            }

            @Override // com.thinkup.basead.ui.improveclick.m.InterfaceC0512m
            public final void o() {
                FullScreenTUView.this.o0n();
            }

            @Override // com.thinkup.basead.ui.improveclick.m.InterfaceC0512m
            public final void o(long j) {
                if (j <= 0) {
                    FullScreenTUView.this.mnn();
                    FullScreenTUView.this.m(1);
                    return;
                }
                FullScreenTUView fullScreenTUView = FullScreenTUView.this;
                fullScreenTUView.n0 = Math.max(0L, fullScreenTUView.n0 - j);
                FullScreenTUView fullScreenTUView2 = FullScreenTUView.this;
                if (fullScreenTUView2.nm) {
                    return;
                }
                fullScreenTUView2.o000();
                FullScreenTUView fullScreenTUView3 = FullScreenTUView.this;
                if (fullScreenTUView3.n0 <= 0) {
                    fullScreenTUView3.mnn();
                    return;
                }
                com.thinkup.basead.ui.component.o oVar = fullScreenTUView3.n00;
                if (oVar != null) {
                    long jMo = oVar.mo();
                    if (jMo > 0) {
                        FullScreenTUView fullScreenTUView4 = FullScreenTUView.this;
                        if (jMo >= fullScreenTUView4.n0) {
                            fullScreenTUView4.mnn();
                        } else {
                            fullScreenTUView4.m(fullScreenTUView4.n00.mo());
                        }
                    }
                }
            }

            @Override // com.thinkup.basead.ui.improveclick.m.o
            public final void o(int i, int i2) {
                FullScreenTUView.this.o(i, i2);
            }
        };
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void o0(int i) {
        if (!nno()) {
            super.o0(i);
            return;
        }
        this.ooo.setVisibility(8);
        com.thinkup.basead.ui.component.m mVar = this.omm;
        if (mVar != null) {
            mVar.o(8);
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final int om() {
        return 1;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void om0() {
        PanelView panelView = this.nnm;
        if (panelView != null) {
            panelView.setVisibility(4);
            this.nnm.init(this.moo, this.mo0, this.m, noo(), new PanelView.o() { // from class: com.thinkup.basead.ui.FullScreenTUView.3
                @Override // com.thinkup.basead.ui.PanelView.o
                public final void o(int i, int i2) {
                    FullScreenTUView.this.o(i, i2);
                }

                @Override // com.thinkup.basead.ui.PanelView.o
                public final boolean o() {
                    if (!FullScreenTUView.this.omm()) {
                        return false;
                    }
                    FullScreenTUView.this.o(4, 5);
                    return true;
                }
            });
        }
        super.om0();
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public void omo() {
        super.omo();
        if (oo.o(this.moo)) {
            this.mo = 0;
        } else {
            this.mo = 8;
        }
        PanelView panelView = this.o0m;
        if (panelView != null) {
            panelView.setLayoutType(this.mo);
            if (this.mo == 8 && this.mo0.nn.m0m() == 0) {
                this.o0m.getCTAButton().setVisibility(8);
            }
        }
        PanelView panelView2 = this.nnm;
        if (panelView2 != null) {
            panelView2.setLayoutType(this.mo);
            if (this.mo == 8 && this.mo0.nn.m0m() == 0) {
                this.nnm.getCTAButton().setVisibility(8);
            }
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void on0() {
        super.on0();
        if (nno()) {
            if (this.mm != 101) {
                CountDownCloseView countDownCloseView = this.nn0;
                if (countDownCloseView != null) {
                    countDownCloseView.setVisibility(0);
                    return;
                }
                return;
            }
            CloseHeaderView closeHeaderView = this.nno;
            if (closeHeaderView != null) {
                closeHeaderView.setVisibility(0);
                if (this.nno.getCloseImageView() != null) {
                    this.nno.getCloseImageView().setVisibility(0);
                }
            }
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void onn() {
        super.onn();
        if (nno()) {
            m0n();
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void ono() {
        int iO0nn = this.mo0.nn.o0nn();
        int i = ((BaseScreenTUView) this).o;
        if (i != 1) {
            if (i != 3) {
                m(1);
                return;
            }
            if (this.no) {
                m(1);
                return;
            }
            onm();
            if (iO0nn == 1 || iO0nn == 2) {
                m(1);
                return;
            }
            if (mm0()) {
                this.mnm = true;
            }
            n0();
            return;
        }
        if (this.mnm) {
            m(1);
            return;
        }
        if (this.nm) {
            if (iO0nn == 1 || iO0nn == 3) {
                onm();
                m(1);
                return;
            } else {
                onm();
                if (mm0()) {
                    this.mnm = true;
                }
                n0();
                return;
            }
        }
        if (iO0nn == 1 || iO0nn == 2) {
            try {
                Toast.makeText(getContext().getApplicationContext(), getContext().getString(o0o.o(getContext(), "myoffer_reward_exit_tips_msg", "string")), 0).show();
            } catch (Throwable unused) {
            }
            onm();
            m(1);
            return;
        }
        double dCeil = Math.ceil(this.n0 / 1000.0d);
        if (this.n00 != null) {
            double dCeil2 = Math.ceil(r2.m0() / 1000.0d);
            if (dCeil > dCeil2) {
                dCeil = dCeil2;
            }
        }
        RewardExitConfirmDialogActivity.o(getContext(), String.valueOf((int) dCeil), new Runnable() { // from class: com.thinkup.basead.ui.FullScreenTUView.4
            @Override // java.lang.Runnable
            public final void run() {
                FullScreenTUView.this.onm();
                FullScreenTUView.this.m(1);
            }
        }, nno() ? 2 : 1);
    }

    public FullScreenTUView(Context context, oom oomVar, ooo oooVar, String str, int i, int i2) {
        super(context, oomVar, oooVar, str, i, i2);
        setId(o0o.o(getContext(), "myoffer_full_screen_view_id", "id"));
        if (oomVar != null) {
            this.nnn = new o0(oooVar, oomVar.nn);
        }
        this.o00o = -1L;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public void m() {
        super.m();
        o0 o0Var = this.nnn;
        if (o0Var != null) {
            o0Var.o(this.mo == 8 ? o0.m : -100).o(new com.thinkup.basead.ui.o0.o() { // from class: com.thinkup.basead.ui.FullScreenTUView.1
                @Override // com.thinkup.basead.ui.o0.o
                public final void o(int i, int i2) {
                    FullScreenTUView.this.o(i, i2);
                }
            }).o(getContext(), this);
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void n(long j) {
        if (!nno()) {
            super.n(j);
            return;
        }
        CloseHeaderView closeHeaderView = this.nno;
        if (closeHeaderView != null && closeHeaderView.getVisibility() == 0) {
            this.nno.setDuration(j);
        }
        CountDownCloseView countDownCloseView = this.nn0;
        if (countDownCloseView == null || countDownCloseView.getVisibility() != 0) {
            return;
        }
        this.nn0.setDuration(j);
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public void o() {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_full_screen", "layout"), this);
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public boolean o(int i) {
        if (i == 0 || i == 1 || i == 2 || i == 5 || i == 6) {
            return oo.o(this.moo);
        }
        return i == 8;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final boolean o(String str, IOfferClickHandler iOfferClickHandler) {
        if (mmm()) {
            this.no = true;
            com.thinkup.basead.ui.component.o oVar = this.n00;
            boolean z = oVar != null && oVar.o(str, iOfferClickHandler);
            if (z) {
                a_(105);
                o0 o0Var = this.nnn;
                if (o0Var != null) {
                    o0Var.o();
                }
            }
            return z;
        }
        return super.o(str, iOfferClickHandler);
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void m(long j) {
        if (nno()) {
            CloseHeaderView closeHeaderView = this.nno;
            if (closeHeaderView != null && closeHeaderView.getVisibility() == 0) {
                this.nno.refresh(j);
            }
            CountDownCloseView countDownCloseView = this.nn0;
            if (countDownCloseView != null && countDownCloseView.getVisibility() == 0) {
                this.nn0.refresh(j);
            }
        } else {
            super.m(j);
        }
        long j2 = this.o00o;
        if (j2 < 0 || j < j2) {
            return;
        }
        LinearLayout linearLayout = this.nmo;
        if (linearLayout != null && linearLayout.getVisibility() != 0) {
            this.nmo.setVisibility(0);
        }
        TextView textView = this.nmm;
        if (textView == null || this.o00m <= j - this.o00o) {
            return;
        }
        textView.setText(String.format(getContext().getString(o0o.o(getContext(), "myoffer_reward_tips", "string")), Integer.valueOf((((int) (this.o00m - (j - this.o00o))) / 1000) + 1)));
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void o(long j) {
        int i;
        if (((BaseScreenTUView) this).o == 1 && ((i = this.mm) == 1 || i == 101)) {
            return;
        }
        super.o(j);
    }
}
