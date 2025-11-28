package com.bytedance.sdk.component.adexpress.dynamic.fxn;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ij;
import com.bytedance.sdk.component.adexpress.dynamic.hm.bh;
import com.bytedance.sdk.component.adexpress.dynamic.rb.tw;
import com.bytedance.sdk.component.adexpress.gff;
import com.bytedance.sdk.component.adexpress.kg.dgx;
import com.bytedance.sdk.component.adexpress.kg.hm;
import com.bytedance.sdk.component.adexpress.kg.rlu;
import com.bytedance.sdk.component.adexpress.kg.sg;
import com.bytedance.sdk.component.adexpress.kg.zu;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.utils.jq;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class fxn implements dgx, hm<DynamicRootView> {
    private rlu bh;
    private DynamicRootView fxn;
    private Context gff;
    private sg hm;
    private tw kg;
    private com.bytedance.sdk.component.adexpress.kg.tw rb;

    /* renamed from: sg, reason: collision with root package name */
    private ScheduledFuture<?> f19962sg;
    private AtomicBoolean tw = new AtomicBoolean(false);

    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.fxn.fxn$fxn, reason: collision with other inner class name */
    public class RunnableC0151fxn implements Runnable {
        private int kg;

        public RunnableC0151fxn(int i) {
            this.kg = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.kg == 2) {
                fxn.this.fxn.callBackRenderFail(fxn.this.kg instanceof com.bytedance.sdk.component.adexpress.dynamic.rb.sg ? 127 : 117, null);
            }
        }
    }

    public fxn(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, tw twVar, rlu rluVar, com.bytedance.sdk.component.adexpress.dynamic.bh.fxn fxnVar) {
        this.gff = context;
        DynamicRootView dynamicRootView = new DynamicRootView(context, themeStatusBroadcastReceiver, z, rluVar, fxnVar);
        this.fxn = dynamicRootView;
        this.kg = twVar;
        this.bh = rluVar;
        dynamicRootView.setRenderListener(this);
        this.bh = rluVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bh() {
        this.bh.rb().kg(gff());
        JSONObject jSONObjectGff = this.bh.gff();
        if (com.bytedance.sdk.component.adexpress.fxn.kg.kg.fxn(jSONObjectGff)) {
            this.kg.fxn(new com.bytedance.sdk.component.adexpress.dynamic.bh.kg() { // from class: com.bytedance.sdk.component.adexpress.dynamic.fxn.fxn.2
                @Override // com.bytedance.sdk.component.adexpress.dynamic.bh.kg
                public void fxn(final com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
                    fxn.this.tw();
                    fxn.this.bh.rb().gff(fxn.this.gff());
                    fxn.this.fxn(twVar);
                    fxn.this.kg(twVar);
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        fxn.this.gff(twVar);
                    } else {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.fxn.fxn.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                fxn.this.gff(twVar);
                            }
                        });
                    }
                    if (fxn.this.fxn == null || twVar == null) {
                        return;
                    }
                    fxn.this.fxn.setBgColor(twVar.fxn());
                    fxn.this.fxn.setBgMaterialCenterCalcColor(twVar.kg());
                }
            });
            this.kg.fxn(this.bh);
            return;
        }
        int i = this.kg instanceof com.bytedance.sdk.component.adexpress.dynamic.rb.sg ? 123 : 113;
        DynamicRootView dynamicRootView = this.fxn;
        StringBuilder sb = new StringBuilder("data null is ");
        sb.append(jSONObjectGff == null);
        dynamicRootView.callBackRenderFail(i, sb.toString());
    }

    private boolean sg() {
        DynamicRootView dynamicRootView = this.fxn;
        return (dynamicRootView == null || dynamicRootView.getChildCount() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tw() {
        try {
            ScheduledFuture<?> scheduledFuture = this.f19962sg;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.f19962sg.cancel(false);
            this.f19962sg = null;
        } catch (Throwable unused) {
        }
    }

    public DynamicRootView hm() {
        return this.fxn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        float fSg;
        float fBh;
        List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> listDgx;
        if (twVar == null) {
            return;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> listDgx2 = twVar.dgx();
        if (listDgx2 == null || listDgx2.size() <= 0) {
            fSg = 0.0f;
        } else {
            fSg = 0.0f;
            for (com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar2 : listDgx2) {
                if (twVar2.sg() > twVar.sg() - twVar2.jq() || (listDgx = twVar2.dgx()) == null || listDgx.size() <= 0) {
                    fBh = 0.0f;
                } else {
                    fBh = 0.0f;
                    for (com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar3 : listDgx) {
                        if (twVar3.hie().kg().equals("logo-union")) {
                            fBh = twVar3.hie().bh();
                            fSg = (((-fBh) + twVar.sg()) - twVar2.sg()) + twVar2.hie().rb().cj();
                        }
                    }
                }
                kg(twVar2);
                if (fBh <= -15.0f) {
                    twVar2.bh(twVar2.jq() - fBh);
                    twVar2.hm(twVar2.sg() + fBh);
                    for (com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar4 : twVar2.dgx()) {
                        twVar4.hm(twVar4.sg() - fBh);
                    }
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVarMvp = twVar.mvp();
        if (twVarMvp == null) {
            return;
        }
        float fBh2 = twVar.bh() - twVarMvp.bh();
        float fSg2 = twVar.sg() - twVarMvp.sg();
        twVar.gff(fBh2);
        twVar.hm(fSg2);
        if (fSg > 0.0f) {
            twVar.hm(twVar.sg() - fSg);
            twVar.bh(twVar.jq() + fSg);
            for (com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar5 : twVar.dgx()) {
                twVar5.hm(twVar5.sg() + fSg);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hm
    public void fxn(sg sgVar) {
        this.hm = sgVar;
        int iBh = this.bh.bh();
        if (iBh < 0) {
            this.fxn.callBackRenderFail(this.kg instanceof com.bytedance.sdk.component.adexpress.dynamic.rb.sg ? 127 : 117, "time is ".concat(String.valueOf(iBh)));
            return;
        }
        this.f19962sg = com.bytedance.sdk.component.adexpress.hm.hm.fxn(new RunnableC0151fxn(2), iBh, TimeUnit.MILLISECONDS);
        if (Looper.getMainLooper() == Looper.myLooper() && this.bh.jq() <= 0) {
            bh();
        } else {
            jq.kg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.fxn.fxn.1
                @Override // java.lang.Runnable
                public void run() {
                    fxn.this.bh();
                }
            }, this.bh.jq());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hm
    public int gff() {
        return this.kg instanceof com.bytedance.sdk.component.adexpress.dynamic.rb.sg ? 3 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gff(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        if (twVar == null) {
            this.fxn.callBackRenderFail(this.kg instanceof com.bytedance.sdk.component.adexpress.dynamic.rb.sg ? 123 : 113, "layoutUnit is null");
            return;
        }
        this.bh.rb().hm(gff());
        try {
            this.fxn.render(twVar, gff());
        } catch (Exception e) {
            int i = this.kg instanceof com.bytedance.sdk.component.adexpress.dynamic.rb.sg ? 128 : 118;
            this.fxn.callBackRenderFail(i, "exception is " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> listDgx;
        if (twVar == null || (listDgx = twVar.dgx()) == null || listDgx.size() <= 0) {
            return;
        }
        Collections.sort(listDgx, new Comparator<com.bytedance.sdk.component.adexpress.dynamic.hm.tw>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.fxn.fxn.3
            @Override // java.util.Comparator
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public int compare(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar2, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar3) {
                bh bhVarRb = twVar2.hie().rb();
                bh bhVarRb2 = twVar3.hie().rb();
                if (bhVarRb == null || bhVarRb2 == null) {
                    return 0;
                }
                return bhVarRb.dpn() >= bhVarRb2.dpn() ? 1 : -1;
            }
        });
        for (com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar2 : listDgx) {
            if (twVar2 != null) {
                fxn(twVar2);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hm
    /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
    public DynamicRootView rb() {
        return hm();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void fxn(View view) {
        if (view == 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                fxn(viewGroup.getChildAt(i));
                i++;
            }
        }
        if (view instanceof ij) {
            ((ij) view).kg();
        }
    }

    public void fxn(com.bytedance.sdk.component.adexpress.kg.tw twVar) {
        this.rb = twVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.dgx
    public void fxn(zu zuVar) {
        if (this.tw.get()) {
            return;
        }
        this.tw.set(true);
        if (zuVar.kg() && sg()) {
            this.fxn.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.hm.fxn(rb(), zuVar);
            return;
        }
        this.hm.fxn(zuVar.hie(), zuVar.jq());
    }

    public void kg() {
        fxn(rb());
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.dgx
    public void fxn(View view, int i, gff gffVar) {
        com.bytedance.sdk.component.adexpress.kg.tw twVar = this.rb;
        if (twVar != null) {
            twVar.fxn(view, i, gffVar);
        }
    }
}
