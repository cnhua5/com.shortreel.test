package com.bytedance.sdk.openadsdk.fxn.kg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.jq.jq;
import com.bytedance.sdk.openadsdk.core.jq.ud;
import com.bytedance.sdk.openadsdk.core.model.je;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.rlu;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes4.dex */
public class fxn {
    private kg bh;
    private com.bytedance.sdk.openadsdk.core.gff.fxn dgx;
    protected final jz fxn;
    private final String gff;
    private PAGMediaView hie;
    private boolean hm;
    private dx jq;
    private final Context kg;
    private com.bytedance.sdk.openadsdk.core.gff.kg mvp;
    private WeakReference<com.bytedance.sdk.openadsdk.core.rlu.kg.bh> rb;
    private boolean rlu = false;

    /* renamed from: sg, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.fxn.kg.fxn.gff f20186sg;
    private PAGMediaView tw;
    private WeakReference<com.bytedance.sdk.openadsdk.core.mvp.bh> zu;

    public fxn(Context context, jz jzVar, String str) {
        this.kg = context;
        this.fxn = jzVar;
        this.gff = str;
    }

    private PAGMediaView zu() {
        if (!jz.rb(this.fxn)) {
            com.bytedance.sdk.openadsdk.fxn.kg.fxn.gff gffVar = this.f20186sg;
            if (gffVar == null) {
                return null;
            }
            dx dxVarHm = gffVar.hm();
            dxVarHm.setTag(520093762, Boolean.TRUE);
            if (!this.rlu) {
                this.f20186sg.rb();
            }
            this.rlu = true;
            return fxn(dxVarHm);
        }
        com.bytedance.sdk.openadsdk.fxn.kg.fxn.gff gffVar2 = this.f20186sg;
        if (gffVar2 == null || !(gffVar2 instanceof com.bytedance.sdk.openadsdk.fxn.kg.fxn.kg)) {
            return null;
        }
        ud udVar = (ud) gffVar2.hm();
        udVar.setTag(520093762, Boolean.TRUE);
        if (!this.rlu) {
            this.f20186sg.rb();
        }
        this.rlu = true;
        return fxn(udVar);
    }

    public String bh() {
        jz jzVar = this.fxn;
        if (jzVar != null) {
            return jzVar.rp();
        }
        return null;
    }

    public View dgx() {
        jz jzVar;
        if (rmu.fxn() == null || (jzVar = this.fxn) == null || !jzVar.ew() || !this.fxn.ud()) {
            return null;
        }
        ImageView imageView = new ImageView(rmu.fxn());
        com.bytedance.sdk.openadsdk.je.kg.kg().fxn((int) wc.fxn(rmu.fxn(), 14.0f, true), imageView, this.fxn);
        return imageView;
    }

    public void fxn(kg kgVar) {
        this.bh = kgVar;
    }

    public PAGImageItem gff() {
        jz jzVar = this.fxn;
        if (jzVar == null || jzVar.ib() == null) {
            return null;
        }
        return new PAGImageItem(this.fxn.ib().gff(), this.fxn.ib().kg(), this.fxn.ib().fxn(), (float) this.fxn.ib().hm());
    }

    public View hie() {
        if (rmu.fxn() == null) {
            return null;
        }
        PAGLogoView pAGLogoView = new PAGLogoView(rmu.fxn()) { // from class: com.bytedance.sdk.openadsdk.fxn.kg.fxn.4
            int fxn = 0;
            int kg = 0;

            @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
            public void onLayout(boolean z, int i, int i2, int i3, int i4) {
                super.onLayout(z, i, i2, i3, i4);
                try {
                    Object parent = getParent();
                    if (parent == null || this.fxn == 0 || this.kg == 0) {
                        return;
                    }
                    int width = ((View) parent).getWidth();
                    int height = ((View) parent).getHeight();
                    int i5 = this.fxn;
                    if (width < i5 || height < this.kg) {
                        float fMin = Math.min(height / this.kg, width / i5);
                        int i6 = (width - this.fxn) / 2;
                        if (fMin != 1.0f) {
                            setScaleX(fMin);
                            setScaleY(fMin);
                            setTranslationX(i6);
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.PAGLogoView, android.widget.LinearLayout, android.view.View
            public void onMeasure(int i, int i2) {
                if (this.fxn == 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(LockFreeTaskQueueCore.MAX_CAPACITY_MASK, Integer.MIN_VALUE), i2);
                    this.fxn = getMeasuredWidth();
                    this.kg = this.containerHeight;
                }
                setMeasuredDimension(this.fxn, this.kg);
            }
        };
        pAGLogoView.initData(this.fxn);
        pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.fxn.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fxn.this.mvp();
            }
        });
        return pAGLogoView;
    }

    public String hm() {
        jz jzVar = this.fxn;
        if (jzVar != null) {
            return fxn(jzVar);
        }
        return null;
    }

    public PAGMediaView jq() {
        if (!jz.rb(this.fxn)) {
            List<je> listMq = this.fxn.mq();
            if (listMq == null || listMq.isEmpty()) {
                ApmHelper.reportCustomError("images empty", "getMediaView return null", new RuntimeException());
                return null;
            }
            ImageView imageView = new ImageView(this.kg);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            je jeVar = listMq.get(0);
            if (jeVar != null) {
                com.bytedance.sdk.openadsdk.jq.hm.fxn(jeVar).gff(1).fxn(com.bytedance.sdk.openadsdk.jq.gff.fxn(this.fxn, jeVar.fxn(), imageView));
            }
            PAGMediaView pAGMediaViewFxn = fxn(imageView);
            if (this.dgx == null || !rlu.jt().gff(String.valueOf(this.fxn.xs()))) {
                pAGMediaViewFxn.setOnClickListener(null);
                pAGMediaViewFxn.setOnTouchListener(null);
            } else {
                pAGMediaViewFxn.setOnClickListener(this.dgx);
                pAGMediaViewFxn.setOnTouchListener(this.dgx);
            }
            pAGMediaViewFxn.setTag(520093762, Boolean.TRUE);
            PAGMediaView pAGMediaView = this.tw;
            if (pAGMediaView != null) {
                pAGMediaView.setOnClickListener(null);
                this.tw.setOnTouchListener(null);
            }
            this.tw = pAGMediaViewFxn;
            return pAGMediaViewFxn;
        }
        kg kgVar = this.bh;
        if (kgVar == null) {
            ApmHelper.reportCustomError("mPAGFeedVideoAdImpl null", "getMediaView return null", new RuntimeException());
            return null;
        }
        View viewRb = kgVar.rb();
        if (viewRb == null) {
            ApmHelper.reportCustomError("adVideoView null", "getMediaView return null", new RuntimeException());
            return null;
        }
        if (viewRb.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewRb.getParent()).removeView(viewRb);
        }
        PAGMediaView pAGMediaView2 = this.tw;
        if (pAGMediaView2 != null) {
            pAGMediaView2.setOnClickListener(null);
            this.tw.setOnTouchListener(null);
        }
        PAGVideoMediaView pAGVideoMediaView = new PAGVideoMediaView(this.kg, viewRb, this);
        pAGVideoMediaView.setTag(520093762, Boolean.TRUE);
        if (this.dgx == null || !rlu.jt().gff(String.valueOf(this.fxn.xs()))) {
            com.bytedance.sdk.openadsdk.core.gff.gff gffVar = new com.bytedance.sdk.openadsdk.core.gff.gff() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.fxn.2
                @Override // com.bytedance.sdk.openadsdk.core.gff.gff
                public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) {
                    try {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    } catch (Exception unused) {
                    }
                }
            };
            pAGVideoMediaView.setOnClickListener(gffVar);
            pAGVideoMediaView.setOnTouchListener(gffVar);
        } else {
            pAGVideoMediaView.setOnClickListener(this.dgx);
            pAGVideoMediaView.setOnTouchListener(this.dgx);
        }
        this.tw = pAGVideoMediaView;
        pAGVideoMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return pAGVideoMediaView;
    }

    public dx kg() {
        return this.jq;
    }

    public void mvp() {
        Context context = this.kg;
        if (context != null) {
            TTWebsiteActivity.fxn(context, this.fxn, this.gff);
        }
    }

    public String rb() {
        jz jzVar = this.fxn;
        if (jzVar != null) {
            return kg(jzVar);
        }
        return null;
    }

    public void rlu() {
        com.bytedance.sdk.openadsdk.core.mvp.bh bhVar;
        WeakReference<com.bytedance.sdk.openadsdk.core.mvp.bh> weakReference = this.zu;
        if (weakReference == null || (bhVar = weakReference.get()) == null) {
            return;
        }
        bhVar.fxn(13);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public PAGMediaView sg() {
        PAGMediaView pAGMediaViewJq;
        com.bytedance.sdk.openadsdk.utils.kg.fxn(this.fxn);
        if (this.fxn.qn() == 2) {
            pAGMediaViewJq = zu();
            fxn(pAGMediaViewJq);
        } else {
            pAGMediaViewJq = jq();
        }
        if (pAGMediaViewJq != null) {
            pAGMediaViewJq.setMrcTrackerKey(com.bytedance.sdk.openadsdk.bx.kg.rb.kg(this.fxn));
        } else {
            pAGMediaViewJq = new PAGMediaView(this.kg) { // from class: com.bytedance.sdk.openadsdk.fxn.kg.fxn.1
                @Override // android.view.ViewGroup, android.view.View
                public void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    com.bytedance.sdk.openadsdk.utils.hm.fxn(this, fxn.this.fxn);
                }
            };
        }
        if (pAGMediaViewJq instanceof PAGVideoMediaView) {
            ((PAGVideoMediaView) pAGMediaViewJq).setMaterialMeta(this.fxn);
        }
        this.hie = pAGMediaViewJq;
        return pAGMediaViewJq;
    }

    public PAGMediaView tw() {
        return this.hie;
    }

    private String kg(jz jzVar) {
        return !TextUtils.isEmpty(jzVar.ta()) ? jzVar.ta() : !TextUtils.isEmpty(jzVar.ctw()) ? jzVar.ctw() : "";
    }

    public void fxn(com.bytedance.sdk.openadsdk.fxn.kg.fxn.gff gffVar) {
        this.f20186sg = gffVar;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar) {
        this.rb = new WeakReference<>(bhVar);
    }

    public void fxn(boolean z) {
        this.hm = z;
    }

    public PAGMediaView fxn() {
        return this.tw;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar) {
        this.dgx = fxnVar;
    }

    private String fxn(jz jzVar) {
        if (jzVar.bz() != null && !TextUtils.isEmpty(jzVar.bz().kg())) {
            return jzVar.bz().kg();
        }
        if (!TextUtils.isEmpty(jzVar.qx())) {
            return jzVar.qx();
        }
        if (!TextUtils.isEmpty(jzVar.ta())) {
            return jzVar.ta();
        }
        return "";
    }

    private gff kg(final PAGVideoAdListener pAGVideoAdListener) {
        return new gff() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.fxn.6
            @Override // com.bytedance.sdk.openadsdk.fxn.kg.gff
            public void fxn(int i, int i2) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.fxn.kg.gff
            public void gff(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.fxn.kg.gff
            public void kg(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.fxn.kg.gff
            public void fxn(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }
        };
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.gff.kg kgVar) {
        this.mvp = kgVar;
    }

    private void fxn(PAGMediaView pAGMediaView) {
        if (pAGMediaView == null) {
            return;
        }
        try {
            pAGMediaView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        } catch (Exception unused) {
        }
    }

    private PAGMediaView fxn(final View view) {
        int i;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        dx dxVar = this.jq;
        if (dxVar != null) {
            dxVar.setClickListener(null);
            this.jq.setClickCreativeListener(null);
        }
        com.bytedance.sdk.openadsdk.core.gff.kg kgVar = this.mvp;
        if (kgVar != null && (kgVar instanceof jq) && (view instanceof dx)) {
            ((dx) view).setClickListener((jq) kgVar);
        }
        com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar = this.dgx;
        if (fxnVar != null && (fxnVar instanceof com.bytedance.sdk.openadsdk.core.jq.tw) && (view instanceof dx)) {
            ((dx) view).setClickCreativeListener((com.bytedance.sdk.openadsdk.core.jq.tw) fxnVar);
        }
        PAGMediaView pAGMediaView = new PAGMediaView(this.kg) { // from class: com.bytedance.sdk.openadsdk.fxn.kg.fxn.3
            private void fxn(boolean z) {
                Integer num = this.fxn;
                if (num != null) {
                    com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(num), z ? 4 : 8);
                }
                jz jzVar = fxn.this.fxn;
                if (jzVar != null) {
                    com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(jzVar, z);
                }
            }

            @Override // android.view.ViewGroup, android.view.View
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                com.bytedance.sdk.openadsdk.utils.hm.fxn(this, fxn.this.fxn);
            }

            @Override // android.view.View
            public void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                if (view instanceof dx) {
                    return;
                }
                fxn(z);
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
            public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
                super.setVideoAdListener(pAGVideoAdListener);
                fxn.this.fxn(pAGVideoAdListener);
            }
        };
        int i2 = -1;
        pAGMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i2 = layoutParams.width;
            i = layoutParams.height;
        } else {
            i = -1;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i);
        layoutParams2.gravity = 17;
        pAGMediaView.addView(view, layoutParams2);
        if (view instanceof dx) {
            this.jq = (dx) view;
        }
        return pAGMediaView;
    }

    public void fxn(PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.fxn.kg.fxn.gff gffVar;
        if (this.fxn.qn() == 2 && jz.rb(this.fxn) && (gffVar = this.f20186sg) != null && (gffVar instanceof com.bytedance.sdk.openadsdk.fxn.kg.fxn.kg)) {
            ud udVar = (ud) gffVar.hm();
            if (udVar != null) {
                udVar.setVideoAdListener(kg(pAGVideoAdListener));
                return;
            }
            return;
        }
        kg kgVar = this.bh;
        if (kgVar != null) {
            kgVar.fxn(kg(pAGVideoAdListener));
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.mvp.bh bhVar) {
        this.zu = new WeakReference<>(bhVar);
    }
}
