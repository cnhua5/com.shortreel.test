package com.bytedance.sdk.openadsdk.core.jq;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.ggo;
import com.bytedance.sdk.openadsdk.core.jq.rb;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class gff {
    private int bh;
    com.bytedance.sdk.openadsdk.core.model.jz fxn;
    private fxn gff;
    private com.bytedance.sdk.component.adexpress.kg.ckl hm;
    private int jq;
    private final Context kg;
    private dx rb;

    /* renamed from: sg */
    private int f20123sg;
    private ScheduledFuture<?> tw;

    public static class fxn implements com.bytedance.sdk.component.adexpress.kg.hm<View>, rb.kg {
        private final int bh;
        private PAGExpressAdWrapperListener ckl;
        private String dgx;
        AtomicBoolean fxn = new AtomicBoolean(false);
        private TTDislikeDialogAbstract gff;
        private final int hie;
        private String hm;
        private com.bytedance.sdk.openadsdk.core.model.jz jq;
        private com.bytedance.sdk.openadsdk.gff.gff kg;
        private rb mvp;
        private final Context rb;
        private int rlu;

        /* renamed from: sg */
        private final int f20124sg;
        private FrameLayout tw;
        private com.bytedance.sdk.component.adexpress.kg.sg zu;

        /* renamed from: com.bytedance.sdk.openadsdk.core.jq.gff$fxn$1 */
        public class AnonymousClass1 implements View.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.fxn(fxn.this.rb, fxn.this.jq, fxn.this.dgx);
            }
        }

        public fxn(Context context, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i, int i2, String str, int i3) {
            this.dgx = str;
            if (jzVar != null && jzVar.obr()) {
                this.dgx = "fullscreen_interstitial_ad";
            }
            this.rb = context;
            this.bh = i;
            this.f20124sg = i2;
            this.jq = jzVar;
            this.hie = wc.kg(context, 3.0f);
            this.rlu = i3;
            bh();
        }

        private void bh() {
            FrameLayout frameLayout = new FrameLayout(this.rb);
            this.tw = frameLayout;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(this.bh, this.f20124sg);
            }
            layoutParams.width = this.bh;
            layoutParams.height = this.f20124sg;
            layoutParams.gravity = 17;
            this.tw.setLayoutParams(layoutParams);
            rb rbVarTw = tw();
            this.tw.addView(rbVarTw);
            View viewSg = sg();
            this.tw.addView(viewSg);
            com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.jq;
            if (jzVar != null && jzVar.obr()) {
                rbVarTw.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                rbVarTw.fxn(((Activity) this.rb).findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ly), FriendlyObstructionPurpose.OTHER);
            }
            FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
            rbVarTw.fxn(viewSg, friendlyObstructionPurpose);
            Context context = this.rb;
            if (context == null || !(context instanceof Activity)) {
                return;
            }
            View viewFindViewById = ((Activity) context).findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ew);
            if (viewFindViewById != null) {
                rbVarTw.fxn(viewFindViewById, friendlyObstructionPurpose);
            }
            View viewFindViewById2 = ((Activity) this.rb).findViewById(com.bytedance.sdk.openadsdk.utils.xdg.au);
            if (viewFindViewById2 != null) {
                rbVarTw.fxn(viewFindViewById2, friendlyObstructionPurpose);
            }
        }

        private View sg() {
            PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.rb, this.jq);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.jq;
            if (jzVar == null || !jzVar.obr()) {
                int i = this.hie;
                layoutParams.topMargin = i;
                layoutParams.leftMargin = i;
            } else {
                layoutParams.leftMargin = wc.kg(this.rb, 20.0f);
                layoutParams.bottomMargin = wc.kg(this.rb, 20.0f);
                layoutParams.gravity = 8388691;
            }
            pAGLogoViewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams);
            pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.jq.gff.fxn.1
                public AnonymousClass1() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebsiteActivity.fxn(fxn.this.rb, fxn.this.jq, fxn.this.dgx);
                }
            });
            return pAGLogoViewCreatePAGLogoViewByMaterial;
        }

        @SuppressLint({"ClickableViewAccessibility"})
        private rb tw() {
            rb rbVarKg = hm.fxn().kg();
            this.mvp = rbVarKg;
            if (rbVarKg == null) {
                this.mvp = new rb(this.rb);
            }
            hm.fxn().gff(this.mvp);
            this.mvp.fxn(this.jq, this, this.dgx);
            this.mvp.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return this.mvp;
        }

        @Override // com.bytedance.sdk.component.adexpress.kg.hm
        public int gff() {
            return 5;
        }

        @Override // com.bytedance.sdk.component.adexpress.kg.hm
        public View rb() {
            return this.tw;
        }

        @Override // com.bytedance.sdk.component.adexpress.kg.hm
        public void fxn(com.bytedance.sdk.component.adexpress.kg.sg sgVar) {
            com.bytedance.sdk.openadsdk.core.model.jz jzVar;
            if (this.fxn.get()) {
                return;
            }
            if (this.rb == null || (jzVar = this.jq) == null) {
                sgVar.fxn(106, "material null");
                return;
            }
            this.zu = sgVar;
            if (TextUtils.isEmpty(jzVar.vt())) {
                sgVar.fxn(106, "dsp data is null");
            } else {
                this.mvp.dx();
            }
        }

        public void hm() {
            this.tw = null;
            this.kg = null;
            this.gff = null;
            this.zu = null;
            this.jq = null;
            rb rbVar = this.mvp;
            if (rbVar != null) {
                rbVar.xdg();
                hm.fxn().fxn(this.mvp);
            }
            this.fxn.set(true);
        }

        @Override // com.bytedance.sdk.openadsdk.core.jq.rb.kg
        @SuppressLint({"ClickableViewAccessibility"})
        public void kg() {
            if (this.zu != null) {
                com.bytedance.sdk.component.adexpress.kg.zu zuVar = new com.bytedance.sdk.component.adexpress.kg.zu();
                zuVar.fxn(true);
                zuVar.fxn(wc.gff(this.rb, this.bh));
                zuVar.kg(wc.gff(this.rb, this.f20124sg));
                this.zu.fxn(this.tw, zuVar);
            }
        }

        public void fxn(ggo ggoVar) {
            if (ggoVar instanceof com.bytedance.sdk.openadsdk.gff.gff) {
                this.kg = (com.bytedance.sdk.openadsdk.gff.gff) ggoVar;
            }
        }

        public void fxn(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
            com.bytedance.sdk.openadsdk.core.model.jz jzVar;
            if (tTDislikeDialogAbstract != null && (jzVar = this.jq) != null) {
                tTDislikeDialogAbstract.setMaterialMeta(jzVar.yup(), this.jq.au());
            }
            this.gff = tTDislikeDialogAbstract;
        }

        public void fxn(String str) {
            this.hm = str;
        }

        @Override // com.bytedance.sdk.openadsdk.core.jq.rb.kg
        public View fxn() {
            FrameLayout frameLayout = this.tw;
            if (frameLayout == null) {
                return null;
            }
            return (View) frameLayout.getParent();
        }

        @Override // com.bytedance.sdk.openadsdk.core.jq.rb.kg
        public void fxn(View view, int i) {
            PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.ckl;
            if (pAGExpressAdWrapperListener != null) {
                pAGExpressAdWrapperListener.onAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.jq.rb.kg
        public void fxn(int i, int i2) {
            com.bytedance.sdk.component.adexpress.kg.sg sgVar = this.zu;
            if (sgVar != null) {
                sgVar.fxn(i, "render fail");
            }
        }

        public void fxn(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
            this.ckl = pAGExpressAdWrapperListener;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.gff$gff */
    public interface InterfaceC0192gff {
        void fxn();

        void fxn(int i, int i2);

        void fxn(String str);

        void kg(String str);
    }

    public static class kg implements Runnable {
        InterfaceC0192gff fxn;

        public kg(InterfaceC0192gff interfaceC0192gff) {
            this.fxn = interfaceC0192gff;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC0192gff interfaceC0192gff = this.fxn;
            if (interfaceC0192gff != null) {
                interfaceC0192gff.fxn(107, 107);
            }
        }
    }

    public gff(Context context, dx dxVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str) {
        this.fxn = jzVar;
        this.kg = context;
        this.rb = dxVar;
        fxn(dxVar);
        this.gff = new fxn(context, jzVar, this.bh, this.f20123sg, str, this.jq);
    }

    private void fxn(dx dxVar) {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.fxn;
        if (jzVar != null && jzVar.obr()) {
            this.bh = -1;
            this.f20123sg = -1;
            return;
        }
        je jeVarFxn = com.bytedance.sdk.openadsdk.core.hm.kg.fxn(dxVar.getExpectExpressWidth(), dxVar.getExpectExpressHeight());
        this.jq = jeVarFxn.fxn;
        if (dxVar.getExpectExpressWidth() <= 0 || dxVar.getExpectExpressHeight() <= 0) {
            int iGff = wc.gff(this.kg);
            this.bh = iGff;
            this.f20123sg = Float.valueOf(iGff / jeVarFxn.kg).intValue();
        } else {
            this.bh = wc.kg(this.kg, dxVar.getExpectExpressWidth());
            this.f20123sg = wc.kg(this.kg, dxVar.getExpectExpressHeight());
        }
        int i = this.bh;
        if (i <= 0 || i <= wc.gff(this.kg)) {
            return;
        }
        this.bh = wc.gff(this.kg);
        this.f20123sg = Float.valueOf(this.f20123sg * (wc.gff(this.kg) / this.bh)).intValue();
    }

    public void gff() {
        try {
            ScheduledFuture<?> scheduledFuture = this.tw;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.tw.cancel(false);
            this.tw = null;
        } catch (Throwable unused) {
        }
    }

    public void kg() {
        fxn fxnVar = this.gff;
        if (fxnVar != null) {
            fxnVar.hm();
            this.gff = null;
        }
        gff();
        this.hm = null;
        this.rb = null;
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.gff$1 */
    public class AnonymousClass1 implements com.bytedance.sdk.component.adexpress.kg.sg {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.component.adexpress.kg.sg
        public void fxn(View view, com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
            if (gff.this.rb == null || view == null) {
                if (gff.this.hm != null) {
                    gff.this.hm.a_(106);
                }
            } else if (gff.this.hm != null) {
                gff.this.hm.fxn(gff.this.gff, zuVar);
            }
            gff.this.gff();
        }

        @Override // com.bytedance.sdk.component.adexpress.kg.sg
        public void fxn(int i, String str) {
            if (gff.this.hm != null) {
                gff.this.hm.a_(106);
            }
            gff.this.gff();
        }
    }

    public void fxn(com.bytedance.sdk.component.adexpress.kg.ckl cklVar) {
        this.hm = cklVar;
    }

    public void fxn() {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.fxn;
        if (jzVar != null && jzVar.obr()) {
            this.tw = yws.fxn().schedule(new kg(this.gff.mvp), com.bytedance.sdk.openadsdk.core.rmu.hm().jz(), TimeUnit.MILLISECONDS);
        }
        fxn fxnVar = this.gff;
        if (fxnVar != null) {
            fxnVar.fxn(new com.bytedance.sdk.component.adexpress.kg.sg() { // from class: com.bytedance.sdk.openadsdk.core.jq.gff.1
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.component.adexpress.kg.sg
                public void fxn(View view, com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
                    if (gff.this.rb == null || view == null) {
                        if (gff.this.hm != null) {
                            gff.this.hm.a_(106);
                        }
                    } else if (gff.this.hm != null) {
                        gff.this.hm.fxn(gff.this.gff, zuVar);
                    }
                    gff.this.gff();
                }

                @Override // com.bytedance.sdk.component.adexpress.kg.sg
                public void fxn(int i, String str) {
                    if (gff.this.hm != null) {
                        gff.this.hm.a_(106);
                    }
                    gff.this.gff();
                }
            });
            View viewRb = this.gff.rb();
            this.rb.removeView(viewRb);
            if (viewRb.getParent() != null) {
                ((ViewGroup) viewRb.getParent()).removeView(viewRb);
            }
            this.rb.addView(viewRb, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        com.bytedance.sdk.component.adexpress.kg.ckl cklVar = this.hm;
        if (cklVar != null) {
            cklVar.a_(106);
        }
    }

    public void fxn(ggo ggoVar) {
        fxn fxnVar = this.gff;
        if (fxnVar != null) {
            fxnVar.fxn(ggoVar);
        }
    }

    public void fxn(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        fxn fxnVar = this.gff;
        if (fxnVar != null) {
            fxnVar.fxn(tTDislikeDialogAbstract);
        }
    }

    public void fxn(String str) {
        fxn fxnVar = this.gff;
        if (fxnVar != null) {
            fxnVar.fxn(str);
        }
    }

    public void fxn(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        fxn fxnVar = this.gff;
        if (fxnVar != null) {
            fxnVar.fxn(pAGExpressAdWrapperListener);
        }
    }
}
