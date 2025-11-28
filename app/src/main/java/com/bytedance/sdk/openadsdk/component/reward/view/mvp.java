package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.fxn.zu;
import com.bytedance.sdk.openadsdk.core.model.ckl;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class mvp {
    FrameLayout bh;
    public dx ckl;
    RelativeLayout dgx;
    private int dx;
    protected final com.bytedance.sdk.openadsdk.component.reward.fxn.fxn gff;
    ImageView hie;
    final jz hm;
    private rb iwp;
    private final boolean je;
    PAGLogoView jq;

    @Nullable
    private com.bytedance.sdk.openadsdk.core.widget.dgx jz;
    final Activity kg;
    zu mvp;
    ImageView rb;

    /* renamed from: sg, reason: collision with root package name */
    View f20100sg;
    View tw;
    private final String ud;
    private boolean ums;
    com.bytedance.sdk.openadsdk.core.bh.bh xdg;
    int fxn = 3;
    protected int rlu = 0;
    protected final AtomicBoolean zu = new AtomicBoolean(false);
    Runnable rmu = new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.mvp.2
        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView;
            try {
                jz jzVar = mvp.this.hm;
                if ((jzVar == null || !jzVar.obr()) && (imageView = mvp.this.rb) != null) {
                    int[] iArr = new int[2];
                    imageView.getLocationOnScreen(iArr);
                    mvp.this.gff.yws.fxn(iArr[0]);
                }
            } catch (Exception unused) {
            }
        }
    };

    public mvp(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        this.gff = fxnVar;
        this.kg = fxnVar.zk;
        this.hm = fxnVar.kg;
        this.ud = fxnVar.rb;
        this.je = fxnVar.hm;
    }

    private void je() {
        RelativeLayout relativeLayout;
        rb rbVar = (rb) this.gff.wc.findViewById(xdg.mvp);
        this.iwp = rbVar;
        rbVar.fxn(this.gff);
        com.bytedance.sdk.openadsdk.core.widget.dgx dgxVar = (com.bytedance.sdk.openadsdk.core.widget.dgx) this.gff.wc.findViewById(xdg.dpn);
        this.jz = dgxVar;
        if (dgxVar != null) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.gff;
            dgxVar.fxn(fxnVar.kg, fxnVar.rb, null);
        }
        this.jq = (PAGLogoView) this.gff.wc.findViewById(520093757);
        this.hie = (ImageView) this.gff.wc.findViewById(xdg.wh);
        this.rb = (ImageView) this.gff.wc.findViewById(520093708);
        this.bh = (FrameLayout) this.gff.wc.findViewById(xdg.dgx);
        this.f20100sg = this.gff.wc.findViewById(xdg.xdg);
        this.tw = this.gff.wc.findViewById(xdg.lz);
        this.dgx = (RelativeLayout) this.gff.wc.findViewById(xdg.au);
        zu zuVar = this.mvp;
        if (zuVar == null || zuVar.hm() == null || (relativeLayout = this.dgx) == null) {
            return;
        }
        relativeLayout.addView(this.mvp.hm(), new LinearLayout.LayoutParams(-1, -1));
        this.mvp.kg();
    }

    public FrameLayout bh() {
        return this.bh;
    }

    public void ckl() {
        dx dxVar = this.ckl;
        if (dxVar != null) {
            dxVar.sg();
        }
    }

    public View dgx() {
        return this.iwp;
    }

    public boolean fxn() {
        return true;
    }

    public void gff() {
        this.bh.removeAllViews();
    }

    public View hie() {
        return this.rb;
    }

    public void hm() {
        if (this.gff.kg.itd() && ggo.gff(this.gff.kg)) {
            return;
        }
        wc.fxn((View) this.bh, 8);
        wc.fxn((View) this.jz, 8);
        wc.fxn(this.f20100sg, 8);
        wc.fxn(this.tw, 8);
        kg(8);
        wc.fxn((View) this.rb, 8);
        wc.fxn((View) this.jq, 8);
        wc.fxn((View) this.dgx, 8);
        wc.fxn((View) this.hie, 8);
    }

    public boolean jq() {
        ImageView imageView = this.rb;
        return imageView != null && imageView.getVisibility() == 0;
    }

    public void kg() {
        if (this.ums) {
            return;
        }
        this.ums = true;
        this.dx = this.gff.fqt;
        if (fxn()) {
            zu zuVar = new zu(this.gff);
            this.mvp = zuVar;
            zuVar.fxn();
        }
        je();
        Activity activity = this.kg;
        jz jzVar = this.hm;
        String str = this.ud;
        FrameLayout frameLayout = this.bh;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.gff;
        dx dxVar = new dx(activity, jzVar, str, frameLayout, fxnVar.ei, fxnVar.wc);
        this.ckl = dxVar;
        dxVar.fxn();
    }

    public void mvp() {
        try {
            zu zuVar = this.mvp;
            if (zuVar != null) {
                zuVar.gff();
            }
            RelativeLayout relativeLayout = this.dgx;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
        } catch (Throwable unused) {
            RelativeLayout relativeLayout2 = this.dgx;
            if (relativeLayout2 != null) {
                relativeLayout2.setAlpha(0.0f);
            }
        }
    }

    public void rb() {
        int iLz = this.hm.lz();
        this.fxn = iLz;
        if (iLz == -200) {
            this.fxn = rmu.hm().zu(String.valueOf(this.hm.xs()));
        }
        if (this.fxn != -1 || fxn()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff.afz;
        if ((kgVar instanceof com.bytedance.sdk.openadsdk.component.reward.kg.hm) || (kgVar instanceof com.bytedance.sdk.openadsdk.component.reward.kg.gff)) {
            return;
        }
        kg(0);
    }

    public void rlu() {
        try {
            Activity activity = this.gff.zk;
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(activity, com.bytedance.sdk.component.utils.jz.jq(activity, "tt_fade_out"));
            if (animationLoadAnimation == null) {
                this.gff.qhf.mvp();
            } else {
                animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.mvp.3
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        mvp.this.gff.qhf.mvp();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                this.gff.qhf.fxn(animationLoadAnimation);
            }
        } catch (Throwable unused) {
            this.gff.qhf.mvp();
        }
    }

    public void rmu() {
        com.bytedance.sdk.openadsdk.core.gff.rb rbVarRb = this.gff.ggo.rb();
        View view = this.iwp;
        if (view == null) {
            view = this.gff.wc;
        }
        rbVarRb.onClick(view);
    }

    public void sg() {
        if (this.hie.getVisibility() == 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.hie.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, 11, 16);
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(11);
            this.hie.setLayoutParams(marginLayoutParams);
        }
    }

    public void tw() {
        rb rbVar = this.iwp;
        if (rbVar == null) {
            return;
        }
        rbVar.fxn();
    }

    public void xdg() {
        dx dxVar = this.ckl;
        if (dxVar != null) {
            dxVar.tw();
        }
    }

    public void zu() {
        dx dxVar = this.ckl;
        if (dxVar != null) {
            dxVar.bh();
        }
        ImageView imageView = this.rb;
        if (imageView != null) {
            imageView.removeCallbacks(this.rmu);
        }
    }

    public void bh(int i) {
        wc.fxn((View) this.rb, i);
    }

    public void gff(int i) {
        jz jzVar = this.hm;
        if (jzVar != null && jzVar.itd() && ggo.gff(this.hm)) {
            wc.fxn((View) this.jz, i);
        }
    }

    public void fxn(boolean z) {
        wc.fxn((View) this.jq, ggo.gff(this.hm) ? 8 : 0);
        wc.fxn((View) this.hie, (this.hm.ew() && this.hm.ud()) ? 0 : 8);
        kg(z);
        if (this.je) {
            rb();
        }
    }

    public void rb(int i) {
        int i2 = this.fxn;
        if (i2 == -1 || i != i2 || this.zu.get()) {
            return;
        }
        kg(0);
        this.zu.set(true);
        tw();
    }

    public void fxn(int i) {
        if (this.xdg == null) {
            this.xdg = new com.bytedance.sdk.openadsdk.core.bh.bh(this.gff.zk);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.xdg.setLayoutParams(layoutParams);
            this.xdg.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.dgx.fxn(this.gff.zk, "tt_video_loading_progress_bar"));
            this.gff.qhf.bh().addView(this.xdg);
        }
        this.xdg.setVisibility(i);
    }

    public void kg(boolean z) {
        ImageView imageView;
        int iFxn;
        if (this.dx != 1 && (imageView = this.rb) != null && z) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (iFxn = fxn("navigation_bar_height")) > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (iFxn > marginLayoutParams.rightMargin) {
                    marginLayoutParams.rightMargin = iFxn;
                }
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff.afz;
        if ((kgVar instanceof com.bytedance.sdk.openadsdk.component.reward.kg.hm) || (kgVar instanceof com.bytedance.sdk.openadsdk.component.reward.kg.gff)) {
            return;
        }
        kg(0);
    }

    public void hm(int i) {
        wc.fxn((View) this.jq, i);
    }

    public void fxn(int i, int i2) {
        FrameLayout frameLayout;
        if (this.hm.fa() == 1 && (frameLayout = this.bh) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            int iGff = wc.gff((Context) this.kg);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.bh.getLayoutParams();
            layoutParams.width = iGff;
            int i3 = (iGff * 9) / 16;
            layoutParams.height = i3;
            this.bh.setLayoutParams(layoutParams);
            this.rlu = (wc.rb(this.kg) - i3) / 2;
        }
    }

    public void kg(int i) {
        jz jzVar = this.hm;
        if (jzVar != null && jzVar.ew() && ckl.fxn(this.hm)) {
            wc.fxn((View) this.iwp, 8);
        } else {
            wc.fxn((View) this.iwp, i);
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.gff.gff gffVar, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        View view;
        View view2;
        jz jzVar;
        if (this.bh != null && (jzVar = this.hm) != null && jzVar.ibh() != null) {
            if (this.hm.ibh().bh && !dx.kg(this.hm)) {
                fxn((View.OnClickListener) gffVar);
                fxn(gffVar);
            } else {
                fxn(onClickListener);
            }
        }
        jz jzVar2 = this.hm;
        if (jzVar2 != null && jzVar2.fa() == 1) {
            if (this.hm.ibh() != null && (view2 = this.f20100sg) != null) {
                wc.fxn(view2, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f20100sg.getLayoutParams();
                layoutParams.height = this.rlu;
                this.f20100sg.setLayoutParams(layoutParams);
                if (this.hm.ibh().kg) {
                    this.f20100sg.setOnClickListener(gffVar);
                    this.f20100sg.setOnTouchListener(onTouchListener);
                } else {
                    this.f20100sg.setOnClickListener(onClickListener);
                }
            }
            if (this.hm.ibh() != null && (view = this.tw) != null) {
                wc.fxn(view, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.tw.getLayoutParams();
                layoutParams2.height = this.rlu;
                this.tw.setLayoutParams(layoutParams2);
                if (this.hm.ibh().hm) {
                    this.tw.setOnClickListener(gffVar);
                    this.tw.setOnTouchListener(onTouchListener);
                } else {
                    this.tw.setOnClickListener(onClickListener);
                }
            }
        }
        PAGLogoView pAGLogoView = this.jq;
        if (pAGLogoView != null) {
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.mvp.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    try {
                        mvp mvpVar = mvp.this;
                        TTWebsiteActivity.fxn(mvpVar.kg, mvpVar.hm, mvpVar.ud);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.dx.gff("TTAD.RFullVideoLayout", th.getMessage());
                    }
                }
            });
        }
        ImageView imageView = this.hie;
        if (imageView != null) {
            imageView.setClickable(true);
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn((int) wc.fxn(rmu.fxn(), 14.0f, true), this.hie, this.gff.kg);
        }
    }

    private int fxn(String str) {
        Resources resources = this.kg.getResources();
        if (resources != null) {
            return resources.getDimensionPixelSize(resources.getIdentifier(str, "dimen", "android"));
        }
        return 0;
    }

    public void fxn(View.OnClickListener onClickListener) {
        wc.fxn(this.bh, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.gff.gff gffVar) {
        wc.fxn((View) this.bh, (View.OnTouchListener) gffVar, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public void fxn(float f) {
        wc.fxn(this.rb, f);
    }

    public void fxn(Animation animation) {
        RelativeLayout relativeLayout = this.dgx;
        if (relativeLayout != null) {
            relativeLayout.startAnimation(animation);
        }
    }

    public void fxn(int i, com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
        dx dxVar = this.ckl;
        if (dxVar != null) {
            dxVar.fxn(i, zuVar);
        }
    }
}
