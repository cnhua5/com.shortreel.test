package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.je;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;
import java.util.List;

/* loaded from: classes4.dex */
public class gff extends com.bytedance.sdk.openadsdk.core.jq.fxn {
    private int ckl;
    private com.bytedance.sdk.openadsdk.core.gff.rb dx;
    private float fxn;
    private View je;
    private boolean rlu;
    private View rmu;
    private FrameLayout ud;
    private int xdg;
    private int zu;

    public gff(@NonNull Context context, String str) {
        super(context, str);
        this.xdg = 1;
        this.kg = context;
    }

    private void dgx() {
        View rbVar = new com.bytedance.sdk.openadsdk.zu.rb(this.kg);
        this.rmu = rbVar;
        kg(rbVar);
        this.ud = (FrameLayout) this.rmu.findViewById(xdg.oox);
        ImageView imageView = (ImageView) this.rmu.findViewById(xdg.jt);
        TextView textView = (TextView) this.rmu.findViewById(xdg.cj);
        View viewFindViewById = this.rmu.findViewById(520093739);
        fxn(this.ud, imageView);
        textView.setText(getDescription());
        gff(this.ud);
        gff(imageView);
        gff(textView);
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(this.gff);
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.gff.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.fxn(((com.bytedance.sdk.openadsdk.core.jq.fxn) gff.this).kg, ((com.bytedance.sdk.openadsdk.core.jq.fxn) gff.this).gff, ((com.bytedance.sdk.openadsdk.core.jq.fxn) gff.this).bh);
                } catch (Throwable th) {
                    dx.gff("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private float getHeightDp() {
        return wc.gff(this.kg, wc.mvp(this.kg));
    }

    private float getWidthDp() {
        return wc.gff(this.kg, wc.rlu(this.kg));
    }

    private void hie() {
        com.bytedance.sdk.openadsdk.zu.tw twVar = new com.bytedance.sdk.openadsdk.zu.tw(this.kg);
        this.rmu = twVar;
        kg(twVar);
        hm();
    }

    private void jq() {
        com.bytedance.sdk.openadsdk.zu.bh bhVar = new com.bytedance.sdk.openadsdk.zu.bh(this.kg);
        this.rmu = bhVar;
        kg(bhVar);
        hm();
        bh();
    }

    private void mvp() {
        com.bytedance.sdk.openadsdk.zu.sg sgVar = new com.bytedance.sdk.openadsdk.zu.sg(this.kg);
        this.rmu = sgVar;
        kg(sgVar);
        hm();
    }

    private void rlu() {
        com.bytedance.sdk.openadsdk.zu.jq jqVar = new com.bytedance.sdk.openadsdk.zu.jq(this.kg);
        this.rmu = jqVar;
        kg(jqVar);
        hm();
        bh();
    }

    private void sg() {
        com.bytedance.sdk.openadsdk.zu.kg kgVar = new com.bytedance.sdk.openadsdk.zu.kg(this.kg);
        this.rmu = kgVar;
        kg(kgVar);
        hm();
        bh();
    }

    private void tw() {
        com.bytedance.sdk.openadsdk.zu.hm hmVar = new com.bytedance.sdk.openadsdk.zu.hm(this.kg);
        this.rmu = hmVar;
        kg(hmVar);
        hm();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jq.fxn
    public void fxn(View view, int i, com.bytedance.sdk.openadsdk.core.model.xdg xdgVar) {
    }

    public View getInteractionStyleRootView() {
        return this;
    }

    public FrameLayout getVideoContainer() {
        return this.ud;
    }

    public void setDownloadListener(com.bytedance.sdk.openadsdk.core.gff.rb rbVar) {
        this.dx = rbVar;
    }

    public void setIsMute(boolean z) {
        this.rlu = z;
        View view = this.je;
        if (view != null && (view instanceof com.bytedance.sdk.openadsdk.core.rlu.kg.bh)) {
            ((com.bytedance.sdk.openadsdk.core.rlu.kg.bh) view).fxn(z, "interactionStyle");
        }
    }

    private void bh() {
        TextView textView = (TextView) this.rmu.findViewById(xdg.bmc);
        if (textView != null) {
            textView.setText(getDescription());
            gff(textView);
        }
    }

    private void gff() {
        com.bytedance.sdk.openadsdk.zu.fxn fxnVar = new com.bytedance.sdk.openadsdk.zu.fxn(this.kg);
        this.rmu = fxnVar;
        kg(fxnVar);
        hm();
        bh();
    }

    private void hm() {
        this.ud = (FrameLayout) this.rmu.findViewById(xdg.oox);
        ImageView imageView = (ImageView) this.rmu.findViewById(xdg.vkm);
        rmu rmuVar = (rmu) this.rmu.findViewById(xdg.oot);
        TextView textView = (TextView) this.rmu.findViewById(xdg.hx);
        TextView textView2 = (TextView) this.rmu.findViewById(xdg.uz);
        View viewFindViewById = this.rmu.findViewById(520093739);
        if (!TextUtils.isEmpty(this.gff.rp())) {
            textView2.setText(this.gff.rp());
        }
        fxn(this.ud, imageView);
        if (this.gff.ib() != null && !TextUtils.isEmpty(this.gff.ib().fxn())) {
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.gff.ib().fxn(), this.gff.ib().kg(), this.gff.ib().gff(), rmuVar, this.gff);
        }
        textView.setText(getTitle());
        gff(this.ud);
        gff(imageView);
        gff(rmuVar);
        gff(textView);
        gff(textView2);
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(this.gff);
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.gff.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.fxn(((com.bytedance.sdk.openadsdk.core.jq.fxn) gff.this).kg, ((com.bytedance.sdk.openadsdk.core.jq.fxn) gff.this).gff, ((com.bytedance.sdk.openadsdk.core.jq.fxn) gff.this).bh);
                } catch (Throwable th) {
                    dx.gff("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void kg() {
        this.f20122sg = wc.kg(this.kg, this.zu);
        this.tw = wc.kg(this.kg, this.ckl);
        int i = (int) (this.fxn * 1000.0f);
        if (this.xdg == 1) {
            if (i == 666) {
                rb();
                return;
            }
            if (i == 1000) {
                gff();
                return;
            }
            if (i == 1500) {
                dgx();
                return;
            } else if (i == 1777) {
                rlu();
                return;
            } else {
                fxn(0.562f);
                mvp();
                return;
            }
        }
        if (i == 562) {
            jq();
            return;
        }
        if (i == 666) {
            sg();
            return;
        }
        if (i == 1000) {
            gff();
        } else if (i == 1500) {
            tw();
        } else {
            fxn(1.777f);
            hie();
        }
    }

    private void rb() {
        com.bytedance.sdk.openadsdk.zu.gff gffVar = new com.bytedance.sdk.openadsdk.zu.gff(this.kg);
        this.rmu = gffVar;
        kg(gffVar);
        hm();
        bh();
    }

    public void fxn(jz jzVar, float f, int i, int i2, int i3) {
        this.fxn = f;
        this.xdg = i;
        this.gff = jzVar;
        this.bh = "fullscreen_interstitial_ad";
        this.zu = i2;
        this.ckl = i3;
        fxn(this.jq);
        kg();
    }

    private void gff(View view) {
        if (view == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar = this.dx;
        if (fxnVar == null) {
            Context context = this.kg;
            jz jzVar = this.gff;
            String str = this.bh;
            fxnVar = new com.bytedance.sdk.openadsdk.core.gff.fxn(context, jzVar, str, qhf.fxn(str));
            fxnVar.fxn(fxn(this.gff, this.kg));
        }
        view.setOnTouchListener(fxnVar);
        view.setOnClickListener(fxnVar);
    }

    private void fxn(FrameLayout frameLayout, ImageView imageView) {
        jz jzVar = this.gff;
        if (jzVar == null) {
            return;
        }
        boolean zRb = jz.rb(jzVar);
        if (this.gff.zc() != null && zRb) {
            wc.fxn((View) imageView, 8);
            wc.fxn((View) frameLayout, 0);
        } else {
            fxn(imageView);
            wc.fxn((View) imageView, 0);
            wc.fxn((View) frameLayout, 8);
        }
    }

    private void kg(View view) {
        if (view.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            view.setLayoutParams(layoutParams);
            layoutParams.gravity = 17;
            addView(view);
        }
    }

    private void fxn(ImageView imageView) {
        List<je> listMq;
        je jeVar;
        jz jzVar = this.gff;
        if (jzVar == null || (listMq = jzVar.mq()) == null || listMq.size() <= 0 || (jeVar = listMq.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.jq.hm.fxn(jeVar).gff(1).fxn(com.bytedance.sdk.openadsdk.jq.gff.fxn(this.gff, jeVar.fxn(), imageView));
    }

    private com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh fxn(jz jzVar, Context context) {
        if (jzVar != null && jzVar.lu() == 4) {
            return new com.bytedance.sdk.openadsdk.ud.fxn.fxn.hm(context, this.bh);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fxn(float r10) {
        /*
            r9 = this;
            float r0 = r9.getHeightDp()
            float r1 = r9.getWidthDp()
            int r2 = r9.xdg
            r3 = 2
            if (r2 != r3) goto L16
            float r2 = java.lang.Math.max(r0, r1)
            float r0 = java.lang.Math.min(r0, r1)
            goto L1e
        L16:
            float r2 = java.lang.Math.min(r0, r1)
            float r0 = java.lang.Math.max(r0, r1)
        L1e:
            int r1 = r9.xdg
            if (r1 == r3) goto L38
            android.content.Context r1 = r9.kg
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r1 = com.bytedance.sdk.openadsdk.utils.wc.gff(r1)
            if (r1 == 0) goto L38
            android.content.Context r1 = r9.kg
            float r4 = com.bytedance.sdk.openadsdk.utils.wc.fxn()
            int r1 = com.bytedance.sdk.openadsdk.utils.wc.gff(r1, r4)
            float r1 = (float) r1
            float r0 = r0 - r1
        L38:
            int r1 = r9.xdg
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1120403456(0x42c80000, float:100.0)
            r6 = 1101004800(0x41a00000, float:20.0)
            r7 = 20
            r8 = 0
            if (r1 == r3) goto L5b
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 == 0) goto L71
            int r1 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r1 == 0) goto L71
            float r2 = r2 - r6
            float r2 = r2 - r6
            float r2 = r2 / r10
            float r0 = r0 - r2
            float r0 = r0 / r4
            float r10 = java.lang.Math.max(r0, r8)
            int r10 = (int) r10
            r0 = r7
            r1 = r0
            r7 = r10
            goto L75
        L5b:
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 == 0) goto L71
            int r1 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r1 == 0) goto L71
            float r0 = r0 - r6
            float r0 = r0 - r6
            float r0 = r0 * r10
            float r2 = r2 - r0
            float r2 = r2 / r4
            float r10 = java.lang.Math.max(r2, r8)
            int r10 = (int) r10
            r0 = r10
            r1 = r0
            r10 = r7
            goto L75
        L71:
            r7 = 0
            r10 = r7
            r0 = r10
            r1 = r0
        L75:
            android.content.Context r2 = r9.kg
            float r3 = (float) r7
            int r2 = com.bytedance.sdk.openadsdk.utils.wc.kg(r2, r3)
            android.content.Context r3 = r9.kg
            float r10 = (float) r10
            int r10 = com.bytedance.sdk.openadsdk.utils.wc.kg(r3, r10)
            android.content.Context r3 = r9.kg
            float r0 = (float) r0
            int r0 = com.bytedance.sdk.openadsdk.utils.wc.kg(r3, r0)
            android.content.Context r3 = r9.kg
            float r1 = (float) r1
            int r1 = com.bytedance.sdk.openadsdk.utils.wc.kg(r3, r1)
            android.content.Context r3 = r9.kg
            android.app.Activity r3 = (android.app.Activity) r3
            android.view.Window r3 = r3.getWindow()
            android.view.View r3 = r3.getDecorView()
            r3.setPadding(r0, r2, r1, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.view.gff.fxn(float):void");
    }
}
