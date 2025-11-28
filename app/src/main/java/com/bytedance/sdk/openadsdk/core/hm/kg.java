package com.bytedance.sdk.openadsdk.core.hm;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.jq.je;
import com.bytedance.sdk.openadsdk.core.jq.ud;
import com.bytedance.sdk.openadsdk.core.rlu.kg.bh;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.mvp;
import com.bytedance.sdk.openadsdk.core.widget.rlu;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.core.widget.xdg;
import com.bytedance.sdk.openadsdk.utils.dgx;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.List;

/* loaded from: classes4.dex */
public class kg extends com.bytedance.sdk.openadsdk.core.jq.fxn {
    public static je[] fxn = {new je(1, 6.4f, 320, 50), new je(4, 1.2f, 300, 250)};
    private String ckl;
    private fxn rlu;
    private PAGBannerAdWrapperListener xdg;
    private dx zu;

    public kg(@NonNull Context context) {
        super(context);
        this.kg = context;
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.xdg = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.ckl = str;
    }

    private fxn bh() {
        int iKg = wc.kg(this.kg, 8.0f);
        rlu rluVar = new rlu(this.kg);
        rluVar.setId(520093736);
        rluVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(rluVar, layoutParams);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.kg, this.gff);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(iKg, iKg, 0, 0);
        layoutParams2.gravity = 8388659;
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams2);
        addView(viewCreatePAGLogoViewByMaterial);
        return new fxn(viewCreatePAGLogoViewByMaterial, rluVar);
    }

    private void gff() {
        wc.kg(this.kg, 50.0f);
        fxn fxnVarSg = sg();
        this.rlu = fxnVarSg;
        ImageView imageView = fxnVarSg.gff;
        TextView textView = fxnVarSg.kg;
        xdg xdgVar = fxnVarSg.hm;
        TextView textView2 = fxnVarSg.f20115sg;
        View view = fxnVarSg.bh;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.hm.kg.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.fxn(((com.bytedance.sdk.openadsdk.core.jq.fxn) kg.this).kg, ((com.bytedance.sdk.openadsdk.core.jq.fxn) kg.this).gff, ((com.bytedance.sdk.openadsdk.core.jq.fxn) kg.this).bh);
                }
            });
        }
        if (this.gff.ib() != null && !TextUtils.isEmpty(this.gff.ib().fxn())) {
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.gff.ib().fxn(), this.gff.ib().kg(), this.gff.ib().gff(), imageView, this.gff);
        }
        textView.setText(this.gff.ta());
        if (TextUtils.isEmpty(this.gff.rp())) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(this.gff.rp());
        }
        wc.fxn((TextView) null, xdgVar, this.gff);
        fxn((View) imageView, true);
        imageView.setTag(520093762, Boolean.TRUE);
        fxn((View) this, true);
        fxn((View) textView2, true);
    }

    private void hm() {
        fxn fxnVarBh = bh();
        this.rlu = fxnVarBh;
        View view = fxnVarBh.bh;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.hm.kg.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.fxn(((com.bytedance.sdk.openadsdk.core.jq.fxn) kg.this).kg, ((com.bytedance.sdk.openadsdk.core.jq.fxn) kg.this).gff, ((com.bytedance.sdk.openadsdk.core.jq.fxn) kg.this).bh);
                }
            });
        }
        rlu rluVar = this.rlu.fxn;
        if (rluVar != null) {
            List<com.bytedance.sdk.openadsdk.core.model.je> listMq = this.gff.mq();
            if (listMq != null && !listMq.isEmpty()) {
                com.bytedance.sdk.openadsdk.je.kg.kg().fxn(listMq.get(0), rluVar, this.gff);
            }
            fxn((View) rluVar, true);
            rluVar.setTag(520093762, Boolean.TRUE);
        }
    }

    private fxn jq() {
        int iKg = wc.kg(this.kg, 8.0f);
        int iKg2 = wc.kg(this.kg, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.kg);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(iKg, iKg, iKg, iKg2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.kg);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        rmu rmuVar = new rmu(this.kg);
        rmuVar.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(wc.kg(this.kg, 52.0f), wc.kg(this.kg, 52.0f));
        rmuVar.setScaleType(ImageView.ScaleType.FIT_XY);
        rmuVar.setLayoutParams(layoutParams3);
        linearLayout.addView(rmuVar);
        LinearLayout linearLayout2 = new LinearLayout(this.kg);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = iKg;
        layoutParams4.rightMargin = iKg;
        layoutParams4.setMarginStart(iKg);
        layoutParams4.setMarginEnd(iKg);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.kg);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(16.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        xdg xdgVar = new xdg(this.kg);
        xdgVar.setId(520093735);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = wc.kg(this.kg, 4.0f);
        linearLayout2.addView(xdgVar, layoutParams6);
        TextView textView2 = new TextView(this.kg);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(wc.kg(this.kg, 76.0f), wc.kg(this.kg, 36.0f));
        textView2.setBackground(dgx.fxn(this.kg, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(jz.fxn(this.kg, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams7);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.kg);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams8.addRule(2, linearLayout.getId());
        layoutParams8.bottomMargin = iKg2;
        frameLayout.setLayoutParams(layoutParams8);
        relativeLayout.addView(frameLayout);
        mvp mvpVar = new mvp(this.kg);
        mvpVar.setId(520093736);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams9.gravity = 17;
        mvpVar.setLayoutParams(layoutParams9);
        frameLayout.addView(mvpVar);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.kg, this.gff);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(10);
        layoutParams10.addRule(9);
        layoutParams10.setMargins(iKg, iKg, 0, 0);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams10);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        return new fxn(rmuVar, viewCreatePAGLogoViewByMaterial, textView2, textView, mvpVar, xdgVar, frameLayout);
    }

    private void kg() {
        je jeVarFxn = fxn(this.zu.getExpectExpressWidth(), this.zu.getExpectExpressHeight());
        if (this.zu.getExpectExpressWidth() <= 0 || this.zu.getExpectExpressHeight() <= 0) {
            int iGff = wc.gff(this.kg);
            this.f20122sg = iGff;
            this.tw = Float.valueOf(iGff / jeVarFxn.kg).intValue();
        } else {
            this.f20122sg = wc.kg(this.kg, this.zu.getExpectExpressWidth());
            this.tw = wc.kg(this.kg, this.zu.getExpectExpressHeight());
        }
        int i = this.f20122sg;
        if (i > 0 && i > wc.gff(this.kg)) {
            this.f20122sg = wc.gff(this.kg);
            this.tw = Float.valueOf(this.tw * (wc.gff(this.kg) / this.f20122sg)).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.f20122sg, this.tw);
        }
        layoutParams.width = this.f20122sg;
        layoutParams.height = this.tw;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.gff;
        if (jzVar != null) {
            int iPfi = jzVar.pfi();
            if (iPfi == 1010 || iPfi == 1011 || iPfi == 1012) {
                hm();
            } else {
                fxn(jeVarFxn);
            }
        }
    }

    private void rb() {
        TextView textView;
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.gff;
        if (jzVar != null) {
            int iPfi = jzVar.pfi();
            if (this.gff.zc() == null) {
                fxn fxnVarTw = tw();
                this.rlu = fxnVarTw;
                rlu rluVar = fxnVarTw.fxn;
                ImageView imageView = fxnVarTw.gff;
                TextView textView2 = fxnVarTw.kg;
                TextView textView3 = fxnVarTw.f20115sg;
                View view = fxnVarTw.bh;
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.hm.kg.3
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            TTWebsiteActivity.fxn(((com.bytedance.sdk.openadsdk.core.jq.fxn) kg.this).kg, ((com.bytedance.sdk.openadsdk.core.jq.fxn) kg.this).gff, ((com.bytedance.sdk.openadsdk.core.jq.fxn) kg.this).bh);
                        }
                    });
                }
                ViewGroup.LayoutParams layoutParams = rluVar.getLayoutParams();
                if (this.f20122sg - (wc.kg(this.kg, 8.0f) * 2) >= ((this.tw - wc.kg(this.kg, 8.0f)) - (wc.kg(this.kg, 21.0f) * 2)) - wc.kg(this.kg, 52.0f)) {
                    layoutParams.width = -2;
                    layoutParams.height = -1;
                } else {
                    layoutParams.width = -1;
                    layoutParams.height = -2;
                }
                rluVar.setLayoutParams(layoutParams);
                if (iPfi == 33) {
                    rluVar.setRatio(1.0f);
                } else {
                    rluVar.setRatio(1.91f);
                }
                List<com.bytedance.sdk.openadsdk.core.model.je> listMq = this.gff.mq();
                if (listMq != null && !listMq.isEmpty()) {
                    com.bytedance.sdk.openadsdk.je.kg.kg().fxn(listMq.get(0), rluVar, this.gff);
                    com.bytedance.sdk.openadsdk.je.kg.kg().fxn(listMq.get(0).fxn(), this.rlu.rb);
                }
                if (this.gff.ib() == null || TextUtils.isEmpty(this.gff.ib().fxn())) {
                    textView = textView2;
                } else {
                    textView = textView2;
                    com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.gff.ib().fxn(), this.gff.ib().kg(), this.gff.ib().gff(), imageView, this.gff);
                }
                textView.setText(this.gff.ta());
                if (TextUtils.isEmpty(this.gff.rp())) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(this.gff.rp());
                }
                wc.fxn((TextView) null, this.rlu.hm, this.gff);
                fxn((View) rluVar, true);
                rluVar.setTag(520093762, Boolean.TRUE);
                fxn((View) this, true);
                fxn((View) textView3, true);
                return;
            }
            fxn fxnVarJq = jq();
            this.rlu = fxnVarJq;
            TextView textView4 = fxnVarJq.kg;
            TextView textView5 = fxnVarJq.f20115sg;
            mvp mvpVar = fxnVarJq.tw;
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.gff.zc().hie(), this.rlu.rb);
            View view2 = this.rlu.bh;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.hm.kg.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        TTWebsiteActivity.fxn(((com.bytedance.sdk.openadsdk.core.jq.fxn) kg.this).kg, ((com.bytedance.sdk.openadsdk.core.jq.fxn) kg.this).gff, ((com.bytedance.sdk.openadsdk.core.jq.fxn) kg.this).bh);
                    }
                });
            }
            ViewGroup.LayoutParams layoutParams2 = mvpVar.getLayoutParams();
            if (iPfi == 15) {
                layoutParams2.width = -2;
                layoutParams2.height = -1;
                mvpVar.setLayoutParams(layoutParams2);
                mvpVar.setRatio(0.5625f);
            } else if (iPfi == 5) {
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                mvpVar.setLayoutParams(layoutParams2);
                mvpVar.setRatio(1.7777778f);
            } else {
                if (this.f20122sg - (wc.kg(this.kg, 8.0f) * 2) >= ((this.tw - wc.kg(this.kg, 8.0f)) - (wc.kg(this.kg, 21.0f) * 2)) - wc.kg(this.kg, 52.0f)) {
                    layoutParams2.width = -2;
                    layoutParams2.height = -1;
                } else {
                    layoutParams2.width = -1;
                    layoutParams2.height = -2;
                }
                mvpVar.setLayoutParams(layoutParams2);
                mvpVar.setRatio(1.0f);
            }
            mvpVar.removeAllViews();
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            com.bytedance.sdk.openadsdk.core.rlu.kg.bh videoView = getVideoView();
            if (videoView != null) {
                if (this.zu instanceof ud) {
                    videoView.setNeedSelfManagerVideo(!((ud) r7).rlu());
                    ((ud) this.zu).setBackupVideoView(videoView);
                    videoView.setVideoAdInteractionListener((ud) this.zu);
                }
                mvpVar.addView(videoView, layoutParams3);
                videoView.setAdCreativeClickListener(new bh.fxn() { // from class: com.bytedance.sdk.openadsdk.core.hm.kg.5
                    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh.fxn
                    public void fxn(View view3, int i) {
                        if (kg.this.xdg != null) {
                            kg.this.xdg.onAdClicked();
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.core.jq.tw clickCreativeListener = this.zu.getClickCreativeListener();
                if (clickCreativeListener != null) {
                    clickCreativeListener.fxn(videoView.getNativeVideoController());
                }
            }
            if (this.gff.ib() != null && !TextUtils.isEmpty(this.gff.ib().fxn())) {
                com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.gff.ib().fxn(), this.gff.ib().kg(), this.gff.ib().gff(), this.rlu.gff, this.gff);
            }
            textView4.setText(this.gff.ta());
            wc.fxn((TextView) null, this.rlu.hm, this.gff);
            if (TextUtils.isEmpty(this.gff.rp())) {
                textView5.setVisibility(8);
            } else {
                textView5.setText(this.gff.rp());
            }
            fxn((View) videoView, true);
            if (videoView != null) {
                videoView.setTag(520093762, Boolean.TRUE);
            }
            fxn((View) this, true);
            fxn((View) textView5, true);
            fxn(mvpVar);
        }
    }

    private fxn sg() {
        int iKg = wc.kg(this.kg, 38.0f);
        int iKg2 = (int) (wc.kg(this.kg, 25.0f) / 5.0d);
        int iKg3 = wc.kg(this.kg, 10.0f);
        int iKg4 = wc.kg(this.kg, 2.0f);
        int iKg5 = wc.kg(this.kg, 6.0f);
        int iKg6 = wc.kg(this.kg, 8.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.kg);
        addView(relativeLayout, -1, -1);
        rmu rmuVar = new rmu(this.kg);
        rmuVar.setId(520093738);
        TextView textView = new TextView(this.kg);
        textView.setId(520093730);
        xdg xdgVar = new xdg(this.kg);
        xdgVar.setId(520093735);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.kg, this.gff);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        TextView textView2 = new TextView(this.kg);
        textView2.setId(520093703);
        fxn fxnVar = new fxn(rmuVar, textView, xdgVar, viewCreatePAGLogoViewByMaterial, textView2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iKg, iKg);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        layoutParams.setMarginStart(iKg5);
        layoutParams.setMargins(iKg5, 0, 0, 0);
        rmuVar.setLayoutParams(layoutParams);
        rmuVar.setBackgroundColor(-1);
        rmuVar.setScaleType(ImageView.ScaleType.FIT_XY);
        relativeLayout.addView(rmuVar);
        LinearLayout linearLayout = new LinearLayout(this.kg);
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(16, textView2.getId());
        layoutParams2.addRule(17, rmuVar.getId());
        layoutParams2.setMarginStart(iKg6);
        layoutParams2.setMarginEnd(iKg6);
        layoutParams2.addRule(0, textView2.getId());
        layoutParams2.addRule(1, rmuVar.getId());
        layoutParams2.setMargins(iKg6, 0, iKg6, 0);
        relativeLayout.addView(linearLayout, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        textView.setTextDirection(5);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(80);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF333333"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams3);
        linearLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = iKg4;
        xdgVar.setLayoutParams(layoutParams4);
        linearLayout.addView(xdgVar);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(20);
        layoutParams5.addRule(9);
        layoutParams5.addRule(12);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams5);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(11);
        layoutParams6.addRule(15);
        layoutParams6.setMarginEnd(iKg5);
        layoutParams6.addRule(21);
        layoutParams6.rightMargin = iKg5;
        textView2.setBackground(dgx.fxn(this.kg, 12));
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setMaxLines(1);
        textView2.setPadding(iKg3, iKg2, iKg3, iKg2);
        textView2.setText(jz.fxn(this.kg, "tt_video_download_apk"));
        textView2.setTextColor(Color.parseColor("#f0f0f0"));
        textView2.setTextSize(10.0f);
        textView2.setLayoutParams(layoutParams6);
        relativeLayout.addView(textView2);
        return fxnVar;
    }

    private fxn tw() {
        int iKg = wc.kg(this.kg, 8.0f);
        int iKg2 = wc.kg(this.kg, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.kg);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(iKg, iKg, iKg, iKg2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.kg);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        rmu rmuVar = new rmu(this.kg);
        rmuVar.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(wc.kg(this.kg, 52.0f), wc.kg(this.kg, 52.0f));
        rmuVar.setScaleType(ImageView.ScaleType.FIT_XY);
        rmuVar.setLayoutParams(layoutParams3);
        linearLayout.addView(rmuVar);
        LinearLayout linearLayout2 = new LinearLayout(this.kg);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = iKg;
        layoutParams4.rightMargin = iKg;
        layoutParams4.setMarginStart(iKg);
        layoutParams4.setMarginEnd(iKg);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.kg);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(16.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        xdg xdgVar = new xdg(this.kg);
        xdgVar.setId(520093735);
        linearLayout2.addView(xdgVar, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(this.kg);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(wc.kg(this.kg, 76.0f), wc.kg(this.kg, 36.0f));
        textView2.setBackground(dgx.fxn(this.kg, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(jz.fxn(this.kg, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams6);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.kg);
        frameLayout.setLayoutDirection(3);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams7.addRule(2, linearLayout.getId());
        layoutParams7.bottomMargin = iKg2;
        frameLayout.setLayoutParams(layoutParams7);
        relativeLayout.addView(frameLayout);
        rlu rluVar = new rlu(this.kg);
        rluVar.setId(520093736);
        rluVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams8.gravity = 17;
        frameLayout.addView(rluVar, layoutParams8);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.kg, this.gff);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.addRule(10);
        layoutParams9.addRule(9);
        layoutParams9.setMargins(iKg, iKg, 0, 0);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams9);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        return new fxn(rmuVar, viewCreatePAGLogoViewByMaterial, textView2, textView, rluVar, xdgVar, frameLayout);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.fxn
    public void fxn(View view, int i, com.bytedance.sdk.openadsdk.core.model.xdg xdgVar) {
        dx dxVar = this.zu;
        if (dxVar != null) {
            dxVar.fxn(view, i, xdgVar);
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, dx dxVar, com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh bhVar) {
        setBackgroundColor(-1);
        this.gff = jzVar;
        this.zu = dxVar;
        this.bh = "banner_ad";
        dxVar.addView(this, new ViewGroup.LayoutParams(-2, -2));
        kg();
    }

    public static class fxn {
        View bh;
        public rlu fxn;
        ImageView gff;
        xdg hm;
        public TextView kg;
        FrameLayout rb;

        /* renamed from: sg, reason: collision with root package name */
        TextView f20115sg;
        private mvp tw;

        public fxn(ImageView imageView, TextView textView, xdg xdgVar, View view, TextView textView2) {
            this.gff = imageView;
            this.kg = textView;
            this.hm = xdgVar;
            this.bh = view;
            this.f20115sg = textView2;
        }

        public fxn(ImageView imageView, View view, TextView textView, TextView textView2, rlu rluVar, xdg xdgVar, FrameLayout frameLayout) {
            this.gff = imageView;
            this.bh = view;
            this.f20115sg = textView;
            this.kg = textView2;
            this.fxn = rluVar;
            this.hm = xdgVar;
            this.rb = frameLayout;
        }

        public fxn(ImageView imageView, View view, TextView textView, TextView textView2, mvp mvpVar, xdg xdgVar, FrameLayout frameLayout) {
            this.gff = imageView;
            this.bh = view;
            this.f20115sg = textView;
            this.kg = textView2;
            this.tw = mvpVar;
            this.hm = xdgVar;
            this.rb = frameLayout;
        }

        public fxn(View view, rlu rluVar) {
            this.bh = view;
            this.fxn = rluVar;
        }
    }

    private void fxn(je jeVar) {
        if (jeVar.fxn == 1) {
            gff();
        } else {
            rb();
        }
    }

    public static je fxn(int i, int i2) {
        try {
            return ((double) i2) >= Math.floor((((double) i) * 450.0d) / 600.0d) ? fxn[1] : fxn[0];
        } catch (Throwable unused) {
            return fxn[0];
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.fxn
    public void fxn() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.rb;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.gff.gff gffVar = this.hm;
        if (gffVar != null) {
            gffVar.fxn();
        } else {
            TTDelegateActivity.fxn(this.gff, this.ckl);
        }
    }
}
