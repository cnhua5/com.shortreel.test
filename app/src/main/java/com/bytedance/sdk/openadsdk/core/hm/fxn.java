package com.bytedance.sdk.openadsdk.core.hm;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.gff.kg;
import com.bytedance.sdk.openadsdk.core.hm.sg;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.jq.ud;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.sg;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.uhw;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.bytedance.sdk.openadsdk.utils.zk;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn {
    private final Context bh;
    private dx dgx;
    protected hm fxn;
    private com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh hie;
    private jz hm;
    private boolean jq;
    protected AdSlot kg;
    private sg mvp;
    private PAGBannerAdWrapperListener rb;
    private final boolean tw;
    private long ud;
    private boolean zu;
    private String gff = "banner_ad";

    /* renamed from: sg */
    private long f20113sg = 0;
    private final AtomicBoolean rlu = new AtomicBoolean(false);
    private final int ckl = 1;
    private final int xdg = 0;
    private int rmu = -1;
    private final View.OnAttachStateChangeListener je = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.hm.fxn.1
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (fxn.this.rmu == 0 || fxn.this.jq) {
                return;
            }
            fxn fxnVar = fxn.this;
            fxnVar.fxn(fxnVar.fxn.getCurView(), fxn.this.hm);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (fxn.this.zu) {
                fxn.this.rmu = 0;
            } else {
                fxn.this.bh();
            }
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.fxn$1 */
    public class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (fxn.this.rmu == 0 || fxn.this.jq) {
                return;
            }
            fxn fxnVar = fxn.this;
            fxnVar.fxn(fxnVar.fxn.getCurView(), fxn.this.hm);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (fxn.this.zu) {
                fxn.this.rmu = 0;
            } else {
                fxn.this.bh();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.fxn$2 */
    public class AnonymousClass2 implements com.bytedance.sdk.component.adexpress.kg.gff {
        final /* synthetic */ dx fxn;
        final /* synthetic */ String kg;

        public AnonymousClass2(dx dxVar, String str) {
            dxVar = dxVar;
            str = str;
        }

        @Override // com.bytedance.sdk.component.adexpress.kg.gff
        public boolean fxn(ViewGroup viewGroup, int i) {
            try {
                dxVar.dx();
                if (!fxn.this.hm.ew()) {
                    kg kgVar = new kg(dxVar.getContext());
                    kgVar.setClosedListenerKey(str);
                    kgVar.fxn(fxn.this.hm, dxVar, fxn.this.hie);
                    kgVar.setAdInteractionListener(fxn.this.rb);
                    return true;
                }
                jq jqVar = new jq(dxVar.getContext());
                jqVar.setClosedListenerKey(str);
                jqVar.fxn(fxn.this.hm, dxVar, fxn.this.hie);
                jqVar.setAdInteractionListener(fxn.this.rb);
                dxVar.setVastVideoHelper(jqVar);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.fxn$3 */
    public class AnonymousClass3 implements sg.fxn {
        final /* synthetic */ jz fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ sg.fxn hm;
        final /* synthetic */ dx kg;

        public AnonymousClass3(jz jzVar, dx dxVar, String str, sg.fxn fxnVar) {
            jzVar = jzVar;
            dxVar = dxVar;
            str = str;
            fxnVar = fxnVar;
        }

        @Override // com.bytedance.sdk.openadsdk.core.sg.fxn
        public void fxn(boolean z) {
            fxn.this.fxn(z, jzVar);
        }

        @Override // com.bytedance.sdk.openadsdk.core.sg.fxn
        public void kg() {
            fxn fxnVar = fxn.this;
            fxnVar.kg(fxnVar.hm);
        }

        @Override // com.bytedance.sdk.openadsdk.core.sg.fxn
        public void fxn() {
            if (fxn.this.rmu != 0) {
                fxn.this.hie();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.sg.fxn
        public void fxn(View view) throws JSONException {
            if (fxn.this.rlu.compareAndSet(false, true)) {
                fxn.this.fxn(view, dxVar, jzVar, str, fxnVar);
            }
            hm hmVar = fxn.this.fxn;
            if (hmVar == null || hmVar.getCurView() == null) {
                return;
            }
            fxn.this.fxn.getCurView().hie();
            fxn.this.fxn.getCurView().je();
            fxn.this.fxn.setIsShow(true);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.fxn$4 */
    public class AnonymousClass4 implements zk.kg {
        final /* synthetic */ jz fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ sg.fxn hm;
        final /* synthetic */ dx kg;

        public AnonymousClass4(jz jzVar, dx dxVar, String str, sg.fxn fxnVar) {
            jzVar = jzVar;
            dxVar = dxVar;
            str = str;
            fxnVar = fxnVar;
        }

        @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
        public void fxn(boolean z) {
            fxn.this.fxn(z, jzVar);
        }

        @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
        public void kg() {
            fxn fxnVar = fxn.this;
            fxnVar.kg(fxnVar.hm);
        }

        @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
        public void fxn() {
            if (fxn.this.rmu != 0) {
                fxn.this.hie();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
        public void fxn(View view, boolean z) throws JSONException {
            if (!z) {
                com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(fxn.this.hm, 8);
                return;
            }
            com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(fxn.this.hm, 4);
            if (fxn.this.rlu.compareAndSet(false, true)) {
                fxn.this.fxn(view, dxVar, jzVar, str, fxnVar);
            }
            hm hmVar = fxn.this.fxn;
            if (hmVar == null || hmVar.getCurView() == null) {
                return;
            }
            fxn.this.fxn.getCurView().hie();
            fxn.this.fxn.getCurView().je();
            fxn.this.fxn.setIsShow(true);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.fxn$5 */
    public class AnonymousClass5 implements kg.fxn {
        public AnonymousClass5() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
        public void fxn(View view, int i) {
            if (fxn.this.rb != null) {
                fxn.this.rb.onAdClicked();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.fxn$6 */
    public class AnonymousClass6 implements kg.fxn {
        public AnonymousClass6() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
        public void fxn(View view, int i) {
            if (fxn.this.rb != null) {
                fxn.this.rb.onAdClicked();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.fxn$8 */
    public class AnonymousClass8 implements Runnable {
        final /* synthetic */ com.bytedance.sdk.openadsdk.fxn.fxn.kg fxn;

        public AnonymousClass8(com.bytedance.sdk.openadsdk.fxn.fxn.kg kgVar) {
            kgVar = kgVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((gff) fxn.this.fxn).fxn(kgVar);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.fxn$fxn */
    public static class C0191fxn extends com.bytedance.sdk.component.tw.tw {
        boolean fxn;
        WeakReference<fxn> gff;
        jz kg;

        public C0191fxn(boolean z, jz jzVar, fxn fxnVar) {
            super("ReportWindowFocusChangedAdShow");
            this.fxn = z;
            this.kg = jzVar;
            this.gff = new WeakReference<>(fxnVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<fxn> weakReference = this.gff;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.gff.get().kg(this.fxn, this.kg);
        }
    }

    public fxn(Context context, jz jzVar, AdSlot adSlot, sg sgVar, boolean z) {
        this.zu = false;
        this.bh = context;
        this.hm = jzVar;
        this.kg = adSlot;
        this.mvp = sgVar;
        this.zu = z;
        fxn(context, jzVar, adSlot);
        this.tw = false;
        this.jq = false;
    }

    private void mvp() {
        this.hm.fxn(SystemClock.elapsedRealtime());
        this.fxn.rb();
    }

    private sg.fxn dgx() {
        return new sg.fxn() { // from class: com.bytedance.sdk.openadsdk.core.hm.fxn.7

            /* renamed from: com.bytedance.sdk.openadsdk.core.hm.fxn$7$1 */
            public class AnonymousClass1 implements View.OnClickListener {
                public AnonymousClass1() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebsiteActivity.fxn(fxn.this.bh, fxn.this.hm, fxn.this.gff);
                }
            }

            public AnonymousClass7() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.hm.sg.fxn
            public void fxn() {
                int width = fxn.this.dgx.getWidth();
                int height = fxn.this.dgx.getHeight();
                View viewFxn = fxn(((double) height) >= Math.floor((((double) width) * 450.0d) / 600.0d));
                fxn.this.dgx.iwp();
                fxn.this.dgx.removeAllViews();
                fxn.this.dgx.addView(viewFxn, new ViewGroup.LayoutParams(width, height));
                fxn.this.dgx.setClickCreativeListener(null);
                fxn.this.dgx.setClickListener(null);
                if (fxn.this.rb != null) {
                    fxn.this.rb.onAdDismissed();
                }
                fxn.this.jq = true;
            }

            private View fxn(boolean z) {
                com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(fxn.this.bh);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                gffVar.setBackgroundColor(-1);
                gffVar.setLayoutParams(layoutParams);
                View view = new View(fxn.this.bh);
                ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                view.setAlpha(0.3f);
                view.setBackgroundColor(Color.parseColor("#F3F7F8"));
                gffVar.addView(view, layoutParams2);
                com.bytedance.sdk.openadsdk.core.bh.gff gffVar2 = new com.bytedance.sdk.openadsdk.core.bh.gff(fxn.this.bh);
                ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                if (z) {
                    gffVar2.setBackground(com.bytedance.sdk.component.utils.jz.gff(fxn.this.bh, "tt_ad_closed_background_300_250"));
                } else {
                    gffVar2.setBackground(com.bytedance.sdk.component.utils.jz.gff(fxn.this.bh, "tt_ad_closed_background_320_50"));
                }
                gffVar.addView(gffVar2, layoutParams3);
                PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(fxn.this.bh, fxn.this.hm);
                pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093739);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                if (z) {
                    int iKg = wc.kg(fxn.this.bh, 16.0f);
                    layoutParams4.width = wc.kg(fxn.this.bh, 77.0f);
                    layoutParams4.height = wc.kg(fxn.this.bh, 14.0f);
                    layoutParams4.leftMargin = iKg;
                    layoutParams4.topMargin = iKg;
                } else {
                    int iKg2 = wc.kg(fxn.this.bh, 8.0f);
                    layoutParams4.width = wc.kg(fxn.this.bh, 45.0f);
                    layoutParams4.height = wc.kg(fxn.this.bh, 8.18f);
                    layoutParams4.leftMargin = iKg2;
                    layoutParams4.topMargin = iKg2;
                }
                gffVar2.addView(pAGLogoViewCreatePAGLogoViewByMaterial, layoutParams4);
                com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(fxn.this.bh);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams5.gravity = 17;
                twVar.setAlpha(0.5f);
                twVar.setLines(1);
                twVar.setText(com.bytedance.sdk.component.utils.jz.fxn(fxn.this.bh, "tt_ad_is_closed"));
                if (z) {
                    twVar.setTextSize(18.0f);
                } else {
                    twVar.setTextSize(12.0f);
                }
                gffVar2.addView(twVar, layoutParams5);
                AnonymousClass1 anonymousClass1 = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.hm.fxn.7.1
                    public AnonymousClass1() {
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.fxn(fxn.this.bh, fxn.this.hm, fxn.this.gff);
                    }
                };
                pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(anonymousClass1);
                twVar.setOnClickListener(anonymousClass1);
                return gffVar;
            }
        };
    }

    public void hie() {
        mvp();
    }

    public void bh() {
        this.rmu = 1;
        this.fxn.hm();
    }

    public com.bytedance.sdk.openadsdk.multipro.kg.fxn gff() {
        hm hmVar = this.fxn;
        if (hmVar instanceof gff) {
            return ((gff) hmVar).getVideoModel();
        }
        return null;
    }

    public void hm() {
        kg(this.hm);
        this.f20113sg = 0L;
    }

    public void jq() {
        hm hmVar = this.fxn;
        if (hmVar instanceof gff) {
            ((gff) hmVar).fxn();
        }
    }

    public void rb() {
        this.f20113sg = System.currentTimeMillis();
    }

    public void sg() {
        if (this.fxn != null) {
            try {
                bh();
                this.fxn.removeOnAttachStateChangeListener(this.je);
            } catch (Throwable unused) {
            }
        }
    }

    public void tw() {
        hm hmVar = this.fxn;
        if (hmVar instanceof gff) {
            ((gff) hmVar).kg();
        }
    }

    public boolean kg() {
        return this.fxn instanceof gff;
    }

    public void kg(boolean z, jz jzVar) {
        try {
            if (z) {
                this.f20113sg = System.currentTimeMillis();
            } else {
                if (this.f20113sg <= 0 || this.dgx == null) {
                    return;
                }
                String strValueOf = String.valueOf(System.currentTimeMillis() - this.f20113sg);
                this.f20113sg = 0L;
                com.bytedance.sdk.openadsdk.hm.gff.fxn(strValueOf, jzVar, this.gff, this.dgx.getAdShowTime());
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.dx.gff("PAGBannerAdImpl", e.getMessage());
        }
    }

    public void fxn(int i) {
        hm hmVar = this.fxn;
        if (hmVar != null) {
            hmVar.setCurrentIndex(i);
        }
    }

    public void kg(jz jzVar) {
        if (this.f20113sg <= 0 || jzVar == null) {
            return;
        }
        try {
            if (this.dgx != null) {
                String strValueOf = String.valueOf(System.currentTimeMillis() - this.f20113sg);
                this.f20113sg = 0L;
                com.bytedance.sdk.openadsdk.hm.gff.fxn(strValueOf, jzVar, this.gff, this.dgx.getAdShowTime());
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.dx.gff("PAGBannerAdImpl", e.getMessage());
        }
    }

    public void fxn(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        tw twVar = new tw(pAGBannerAdInteractionCallback);
        this.rb = twVar;
        this.fxn.setExpressInteractionListener(twVar);
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.fxn$7 */
    public class AnonymousClass7 implements sg.fxn {

        /* renamed from: com.bytedance.sdk.openadsdk.core.hm.fxn$7$1 */
        public class AnonymousClass1 implements View.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                TTWebsiteActivity.fxn(fxn.this.bh, fxn.this.hm, fxn.this.gff);
            }
        }

        public AnonymousClass7() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.hm.sg.fxn
        public void fxn() {
            int width = fxn.this.dgx.getWidth();
            int height = fxn.this.dgx.getHeight();
            View viewFxn = fxn(((double) height) >= Math.floor((((double) width) * 450.0d) / 600.0d));
            fxn.this.dgx.iwp();
            fxn.this.dgx.removeAllViews();
            fxn.this.dgx.addView(viewFxn, new ViewGroup.LayoutParams(width, height));
            fxn.this.dgx.setClickCreativeListener(null);
            fxn.this.dgx.setClickListener(null);
            if (fxn.this.rb != null) {
                fxn.this.rb.onAdDismissed();
            }
            fxn.this.jq = true;
        }

        private View fxn(boolean z) {
            com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(fxn.this.bh);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            gffVar.setBackgroundColor(-1);
            gffVar.setLayoutParams(layoutParams);
            View view = new View(fxn.this.bh);
            ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            view.setAlpha(0.3f);
            view.setBackgroundColor(Color.parseColor("#F3F7F8"));
            gffVar.addView(view, layoutParams2);
            com.bytedance.sdk.openadsdk.core.bh.gff gffVar2 = new com.bytedance.sdk.openadsdk.core.bh.gff(fxn.this.bh);
            ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            if (z) {
                gffVar2.setBackground(com.bytedance.sdk.component.utils.jz.gff(fxn.this.bh, "tt_ad_closed_background_300_250"));
            } else {
                gffVar2.setBackground(com.bytedance.sdk.component.utils.jz.gff(fxn.this.bh, "tt_ad_closed_background_320_50"));
            }
            gffVar.addView(gffVar2, layoutParams3);
            PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(fxn.this.bh, fxn.this.hm);
            pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093739);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
            if (z) {
                int iKg = wc.kg(fxn.this.bh, 16.0f);
                layoutParams4.width = wc.kg(fxn.this.bh, 77.0f);
                layoutParams4.height = wc.kg(fxn.this.bh, 14.0f);
                layoutParams4.leftMargin = iKg;
                layoutParams4.topMargin = iKg;
            } else {
                int iKg2 = wc.kg(fxn.this.bh, 8.0f);
                layoutParams4.width = wc.kg(fxn.this.bh, 45.0f);
                layoutParams4.height = wc.kg(fxn.this.bh, 8.18f);
                layoutParams4.leftMargin = iKg2;
                layoutParams4.topMargin = iKg2;
            }
            gffVar2.addView(pAGLogoViewCreatePAGLogoViewByMaterial, layoutParams4);
            com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(fxn.this.bh);
            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams5.gravity = 17;
            twVar.setAlpha(0.5f);
            twVar.setLines(1);
            twVar.setText(com.bytedance.sdk.component.utils.jz.fxn(fxn.this.bh, "tt_ad_is_closed"));
            if (z) {
                twVar.setTextSize(18.0f);
            } else {
                twVar.setTextSize(12.0f);
            }
            gffVar2.addView(twVar, layoutParams5);
            AnonymousClass1 anonymousClass1 = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.hm.fxn.7.1
                public AnonymousClass1() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.fxn(fxn.this.bh, fxn.this.hm, fxn.this.gff);
                }
            };
            pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(anonymousClass1);
            twVar.setOnClickListener(anonymousClass1);
            return gffVar;
        }
    }

    public void fxn(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        tw twVar = new tw(pAGBannerAdInteractionListener);
        this.rb = twVar;
        this.fxn.setExpressInteractionListener(twVar);
    }

    public View fxn() {
        com.bytedance.sdk.openadsdk.utils.kg.fxn(this.hm);
        IPMiBroadcastReceiver.fxn(this.bh, this.hm);
        return this.fxn;
    }

    private void fxn(Context context, jz jzVar, AdSlot adSlot) {
        if (jzVar.zc() != null) {
            gff gffVar = new gff(context, jzVar, adSlot, this.zu);
            this.fxn = gffVar;
            gffVar.addOnAttachStateChangeListener(this.je);
        } else {
            hm hmVar = new hm(context, jzVar, adSlot, this.zu);
            this.fxn = hmVar;
            hmVar.addOnAttachStateChangeListener(this.je);
        }
    }

    public void fxn(boolean z, jz jzVar) {
        if (z && this.hm.mr() && !this.hm.jz()) {
            this.hm.bh(true);
            jz jzVar2 = this.hm;
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar2, this.gff, jzVar2.rt());
        }
        yws.kg(new C0191fxn(z, jzVar, this), 10);
    }

    public void fxn(View view, dx dxVar, jz jzVar, String str, sg.fxn fxnVar) throws JSONException {
        com.bytedance.sdk.openadsdk.core.jq.kg().fxn(str, fxnVar);
        this.f20113sg = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            if (dxVar != null) {
                jSONObject.put("dynamic_show_type", dxVar.getDynamicShowType());
                dxVar.fxn(jSONObject, jzVar);
            }
            if (view != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("width", view.getWidth());
                    jSONObject2.put("height", view.getHeight());
                    jSONObject2.put("alpha", view.getAlpha());
                } catch (Throwable unused) {
                }
                jSONObject.put("root_view", jSONObject2.toString());
            }
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, this.gff, jSONObject, (JSONObject) null);
            com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(jzVar);
        } catch (JSONException unused2) {
            com.bytedance.sdk.component.utils.dx.gff("PAGBannerAdImpl", "onShowFun json error");
        }
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.rb;
        if (pAGBannerAdWrapperListener != null) {
            pAGBannerAdWrapperListener.onAdShow(view, jzVar.lu());
        }
        if (jzVar.fco()) {
            qhf.fxn(jzVar, view);
        }
    }

    private com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh fxn(jz jzVar) {
        if (jzVar.lu() == 4) {
            return com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(this.bh, this.gff);
        }
        return null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void fxn(@NonNull dx dxVar, @NonNull jz jzVar) {
        fxn fxnVar;
        jz jzVar2;
        dx dxVar2;
        com.bytedance.sdk.openadsdk.core.sg sgVar;
        if (dxVar == null || jzVar == null) {
            return;
        }
        this.hm = jzVar;
        this.hie = fxn(jzVar);
        this.dgx = dxVar;
        String strFxn = uhw.fxn();
        sg.fxn fxnVarDgx = dgx();
        dxVar.setClosedListenerKey(strFxn);
        dxVar.setBannerClickClosedListener(fxnVarDgx);
        dxVar.setBackupListener(new com.bytedance.sdk.component.adexpress.kg.gff() { // from class: com.bytedance.sdk.openadsdk.core.hm.fxn.2
            final /* synthetic */ dx fxn;
            final /* synthetic */ String kg;

            public AnonymousClass2(dx dxVar3, String strFxn2) {
                dxVar = dxVar3;
                str = strFxn2;
            }

            @Override // com.bytedance.sdk.component.adexpress.kg.gff
            public boolean fxn(ViewGroup viewGroup, int i) {
                try {
                    dxVar.dx();
                    if (!fxn.this.hm.ew()) {
                        kg kgVar = new kg(dxVar.getContext());
                        kgVar.setClosedListenerKey(str);
                        kgVar.fxn(fxn.this.hm, dxVar, fxn.this.hie);
                        kgVar.setAdInteractionListener(fxn.this.rb);
                        return true;
                    }
                    jq jqVar = new jq(dxVar.getContext());
                    jqVar.setClosedListenerKey(str);
                    jqVar.fxn(fxn.this.hm, dxVar, fxn.this.hie);
                    jqVar.setAdInteractionListener(fxn.this.rb);
                    dxVar.setVastVideoHelper(jqVar);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        if (!this.tw) {
            com.bytedance.sdk.openadsdk.core.sg sgVarFxn = fxn(dxVar3);
            if (sgVarFxn == null) {
                sgVarFxn = new com.bytedance.sdk.openadsdk.core.sg(this.bh, dxVar3, this.mvp.fxn());
                dxVar3.addView(sgVarFxn);
            }
            sgVarFxn.setAdType(1);
            dxVar2 = dxVar3;
            sgVarFxn.setCallback(new sg.fxn() { // from class: com.bytedance.sdk.openadsdk.core.hm.fxn.3
                final /* synthetic */ jz fxn;
                final /* synthetic */ String gff;
                final /* synthetic */ sg.fxn hm;
                final /* synthetic */ dx kg;

                public AnonymousClass3(jz jzVar3, dx dxVar22, String strFxn2, sg.fxn fxnVarDgx2) {
                    jzVar = jzVar3;
                    dxVar = dxVar22;
                    str = strFxn2;
                    fxnVar = fxnVarDgx2;
                }

                @Override // com.bytedance.sdk.openadsdk.core.sg.fxn
                public void fxn(boolean z) {
                    fxn.this.fxn(z, jzVar);
                }

                @Override // com.bytedance.sdk.openadsdk.core.sg.fxn
                public void kg() {
                    fxn fxnVar2 = fxn.this;
                    fxnVar2.kg(fxnVar2.hm);
                }

                @Override // com.bytedance.sdk.openadsdk.core.sg.fxn
                public void fxn() {
                    if (fxn.this.rmu != 0) {
                        fxn.this.hie();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.sg.fxn
                public void fxn(View view) throws JSONException {
                    if (fxn.this.rlu.compareAndSet(false, true)) {
                        fxn.this.fxn(view, dxVar, jzVar, str, fxnVar);
                    }
                    hm hmVar = fxn.this.fxn;
                    if (hmVar == null || hmVar.getCurView() == null) {
                        return;
                    }
                    fxn.this.fxn.getCurView().hie();
                    fxn.this.fxn.getCurView().je();
                    fxn.this.fxn.setIsShow(true);
                }
            });
            sgVar = sgVarFxn;
            fxnVar = this;
            jzVar2 = jzVar3;
        } else {
            boolean zFxn = this.mvp.fxn();
            AnonymousClass4 anonymousClass4 = new zk.kg() { // from class: com.bytedance.sdk.openadsdk.core.hm.fxn.4
                final /* synthetic */ jz fxn;
                final /* synthetic */ String gff;
                final /* synthetic */ sg.fxn hm;
                final /* synthetic */ dx kg;

                public AnonymousClass4(jz jzVar3, dx dxVar3, String strFxn2, sg.fxn fxnVarDgx2) {
                    jzVar = jzVar3;
                    dxVar = dxVar3;
                    str = strFxn2;
                    fxnVar = fxnVarDgx2;
                }

                @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
                public void fxn(boolean z) {
                    fxn.this.fxn(z, jzVar);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
                public void kg() {
                    fxn fxnVar2 = fxn.this;
                    fxnVar2.kg(fxnVar2.hm);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
                public void fxn() {
                    if (fxn.this.rmu != 0) {
                        fxn.this.hie();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
                public void fxn(View view, boolean z) throws JSONException {
                    if (!z) {
                        com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(fxn.this.hm, 8);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(fxn.this.hm, 4);
                    if (fxn.this.rlu.compareAndSet(false, true)) {
                        fxn.this.fxn(view, dxVar, jzVar, str, fxnVar);
                    }
                    hm hmVar = fxn.this.fxn;
                    if (hmVar == null || hmVar.getCurView() == null) {
                        return;
                    }
                    fxn.this.fxn.getCurView().hie();
                    fxn.this.fxn.getCurView().je();
                    fxn.this.fxn.setIsShow(true);
                }
            };
            fxnVar = this;
            jzVar2 = jzVar3;
            zk.fxn(dxVar3, true, 1, zFxn, anonymousClass4, null);
            dxVar22 = dxVar3;
            sgVar = null;
        }
        Context contextFxn = com.bytedance.sdk.component.utils.kg.fxn(dxVar22);
        if (contextFxn == null) {
            contextFxn = fxnVar.bh;
        }
        com.bytedance.sdk.openadsdk.core.jq.jq jqVar = new com.bytedance.sdk.openadsdk.core.jq.jq(contextFxn, jzVar2, fxnVar.gff, 2);
        jqVar.fxn(dxVar22);
        jqVar.fxn(this);
        jqVar.fxn(fxnVar.hie);
        jqVar.fxn(new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.core.hm.fxn.5
            public AnonymousClass5() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
            public void fxn(View view, int i) {
                if (fxn.this.rb != null) {
                    fxn.this.rb.onAdClicked();
                }
            }
        });
        dxVar22.setClickListener(jqVar);
        com.bytedance.sdk.openadsdk.core.jq.tw twVar = new com.bytedance.sdk.openadsdk.core.jq.tw(fxnVar.bh, jzVar2, fxnVar.gff, 2);
        twVar.fxn((View) dxVar22);
        twVar.fxn(this);
        twVar.fxn(new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.core.hm.fxn.6
            public AnonymousClass6() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
            public void fxn(View view, int i) {
                if (fxn.this.rb != null) {
                    fxn.this.rb.onAdClicked();
                }
            }
        });
        dx dxVar3 = fxnVar.dgx;
        if (dxVar3 instanceof ud) {
            twVar.fxn(((ud) dxVar3).getVideoController());
        }
        twVar.fxn(fxnVar.hie);
        dxVar22.setClickCreativeListener(twVar);
        if (fxnVar.tw) {
            return;
        }
        sgVar.setNeedCheckingShow(true);
    }

    private com.bytedance.sdk.openadsdk.core.sg fxn(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            try {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof com.bytedance.sdk.openadsdk.core.sg) {
                    return (com.bytedance.sdk.openadsdk.core.sg) childAt;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void fxn(com.bytedance.sdk.openadsdk.fxn.fxn.kg kgVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.ud > 500) {
            this.ud = jCurrentTimeMillis;
            hm hmVar = this.fxn;
            if (hmVar instanceof gff) {
                hmVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.hm.fxn.8
                    final /* synthetic */ com.bytedance.sdk.openadsdk.fxn.fxn.kg fxn;

                    public AnonymousClass8(com.bytedance.sdk.openadsdk.fxn.fxn.kg kgVar2) {
                        kgVar = kgVar2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ((gff) fxn.this.fxn).fxn(kgVar);
                    }
                }, 500L);
            }
        }
    }
}
