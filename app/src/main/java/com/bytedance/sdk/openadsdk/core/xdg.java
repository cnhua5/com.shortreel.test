package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.gff.kg;
import com.bytedance.sdk.openadsdk.core.sg;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.zk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class xdg {
    private final String bh;
    private com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff dgx;
    private final com.bytedance.sdk.openadsdk.core.model.jz fxn;
    private final Context gff;
    private final com.bytedance.sdk.openadsdk.fxn.kg.fxn hie;
    private final PAGNativeAd hm;
    private com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh kg;
    private com.bytedance.sdk.openadsdk.core.gff.kg rlu;

    /* renamed from: sg, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.fxn.kg.bh f20177sg;
    private long tw;
    private com.bytedance.sdk.openadsdk.core.gff.fxn zu;
    private List<View> rb = new ArrayList();
    private final com.bytedance.sdk.openadsdk.hm.sg jq = new com.bytedance.sdk.openadsdk.hm.sg();
    private final AtomicBoolean mvp = new AtomicBoolean(false);

    public static class fxn implements View.OnLayoutChangeListener {
        private final com.bytedance.sdk.openadsdk.hm.sg fxn;
        private final ViewGroup kg;

        public fxn(com.bytedance.sdk.openadsdk.hm.sg sgVar, ViewGroup viewGroup) {
            this.fxn = sgVar;
            this.kg = viewGroup;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.fxn.fxn(System.currentTimeMillis(), ij.fxn(this.kg));
        }
    }

    public xdg(Context context, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str, com.bytedance.sdk.openadsdk.fxn.kg.fxn fxnVar) {
        this.hm = pAGNativeAd;
        this.fxn = jzVar;
        this.gff = context;
        this.bh = str;
        this.hie = fxnVar;
        if (jzVar.lu() == 4) {
            this.kg = com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(context, str);
        }
    }

    private sg rb(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof sg) {
                return (sg) childAt;
            }
        }
        return null;
    }

    private sg gff(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, com.bytedance.sdk.openadsdk.fxn.kg.bh bhVar) {
        this.f20177sg = bhVar;
        viewGroup.addOnLayoutChangeListener(new fxn(this.jq, viewGroup));
        this.rb = list;
        sg sgVarRb = rb(viewGroup);
        if (sgVarRb == null) {
            sgVarRb = new sg(this.gff, viewGroup, false);
            viewGroup.addView(sgVarRb);
        }
        sgVarRb.fxn();
        sgVarRb.setRefClickViews(list2);
        if (list != null) {
            for (View view : this.rb) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        sgVarRb.setRefCreativeViews(list3);
        return sgVarRb;
    }

    private void hm(ViewGroup viewGroup) throws JSONException {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.rb != null) {
                JSONArray jSONArray = new JSONArray();
                for (View view : this.rb) {
                    if (view != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("width", view.getWidth());
                            jSONObject2.put("height", view.getHeight());
                            jSONObject2.put("alpha", view.getAlpha());
                        } catch (Throwable unused) {
                        }
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("image_view", jSONArray.toString());
            }
            if (viewGroup != null) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("width", viewGroup.getWidth());
                    jSONObject3.put("height", viewGroup.getHeight());
                    jSONObject3.put("alpha", viewGroup.getAlpha());
                } catch (Throwable unused2) {
                }
                jSONObject.put("root_view", jSONObject3.toString());
            }
            if (this.hie.tw() != null) {
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("width", wc.gff(this.gff, r11.getWidth()) * 1.0f);
                    jSONObject4.put("height", wc.gff(this.gff, r11.getHeight()) * 1.0f);
                } catch (Throwable unused3) {
                }
                jSONObject.put("media_view", jSONObject4.toString());
            }
            com.bytedance.sdk.openadsdk.core.jq.dx dxVarKg = this.hie.kg();
            if (dxVarKg != null && (jzVar = this.fxn) != null) {
                jSONObject.put("dynamic_show_type", jzVar.bfa());
                dxVarKg.fxn(jSONObject, this.fxn);
            }
            com.bytedance.sdk.openadsdk.hm.gff.fxn(this.fxn, this.bh, jSONObject, (JSONObject) null);
            com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(this.fxn);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.dx.fxn("InteractionManager", "onShowFun json error", e);
        }
    }

    private void kg(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, com.bytedance.sdk.openadsdk.fxn.kg.bh bhVar) {
        this.f20177sg = bhVar;
        viewGroup.addOnLayoutChangeListener(new fxn(this.jq, viewGroup));
        this.rb = list;
        fxn(list2, (com.bytedance.sdk.openadsdk.core.gff.gff) null);
        if (list != null) {
            for (View view : this.rb) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        fxn(list3, (com.bytedance.sdk.openadsdk.core.gff.gff) null);
    }

    public com.bytedance.sdk.openadsdk.hm.sg fxn() {
        return this.jq;
    }

    public void fxn(View view, int i) {
        com.bytedance.sdk.openadsdk.fxn.kg.bh bhVar = this.f20177sg;
        if (bhVar != null) {
            bhVar.onAdClicked();
        }
    }

    public void fxn(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, com.bytedance.sdk.openadsdk.fxn.kg.bh bhVar) {
        kg(viewGroup, list, list2, list3, bhVar);
        fxn(viewGroup);
        fxn(viewGroup, list2, list3);
    }

    private void kg(com.bytedance.sdk.openadsdk.core.gff.kg kgVar, com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar) {
        com.bytedance.sdk.openadsdk.fxn.kg.fxn fxnVar2 = this.hie;
        if (fxnVar2 != null && fxnVar2.kg() != null) {
            com.bytedance.sdk.openadsdk.core.jq.dx dxVarKg = this.hie.kg();
            if ((kgVar instanceof com.bytedance.sdk.openadsdk.core.jq.jq) && (fxnVar instanceof com.bytedance.sdk.openadsdk.core.jq.tw)) {
                dxVarKg.setClickListener((com.bytedance.sdk.openadsdk.core.jq.jq) kgVar);
                dxVarKg.setClickCreativeListener((com.bytedance.sdk.openadsdk.core.jq.tw) fxnVar);
            }
            dxVarKg.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.rb() { // from class: com.bytedance.sdk.openadsdk.core.xdg.3
                @Override // com.bytedance.sdk.openadsdk.core.widget.rb
                public void fxn() {
                    if (xdg.this.f20177sg != null) {
                        xdg.this.f20177sg.onAdClicked();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.fxn.kg.fxn fxnVar3 = this.hie;
        if (fxnVar3 != null && fxnVar3.fxn() != null) {
            this.hie.fxn().setOnClickListener(fxnVar);
            this.hie.fxn().setOnTouchListener(fxnVar);
        }
        com.bytedance.sdk.openadsdk.fxn.kg.fxn fxnVar4 = this.hie;
        if (fxnVar4 != null) {
            fxnVar4.fxn(fxnVar);
            this.hie.fxn(kgVar);
        }
    }

    private void fxn(List<View> list, com.bytedance.sdk.openadsdk.core.gff.gff gffVar) {
        if (com.bytedance.sdk.component.utils.rlu.kg(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(gffVar);
                    view.setOnTouchListener(gffVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gff(ViewGroup viewGroup) {
        this.jq.fxn(System.currentTimeMillis(), ij.fxn(viewGroup));
    }

    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar) {
        this.dgx = gffVar;
        com.bytedance.sdk.openadsdk.core.gff.kg kgVar = this.rlu;
        if (kgVar != null) {
            kgVar.fxn(gffVar);
        }
        com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar = this.zu;
        if (fxnVar != null) {
            fxnVar.fxn(gffVar);
        }
    }

    private void fxn(@NonNull ViewGroup viewGroup) {
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        Context contextFxn = viewGroup != null ? com.bytedance.sdk.component.utils.kg.fxn(viewGroup) : null;
        if (contextFxn == null) {
            contextFxn = this.gff;
        }
        if (this.fxn.qn() == 2) {
            com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.fxn;
            String str = this.bh;
            this.rlu = new com.bytedance.sdk.openadsdk.core.jq.jq(contextFxn, jzVar, str, com.bytedance.sdk.openadsdk.utils.qhf.fxn(str));
        } else {
            com.bytedance.sdk.openadsdk.core.model.jz jzVar2 = this.fxn;
            String str2 = this.bh;
            this.rlu = new com.bytedance.sdk.openadsdk.core.gff.kg(contextFxn, jzVar2, str2, com.bytedance.sdk.openadsdk.utils.qhf.fxn(str2));
        }
        this.rlu.fxn(viewGroup);
        this.rlu.fxn(this.dgx);
        this.rlu.fxn(this.kg);
        this.rlu.fxn(this.hm);
        this.rlu.fxn(map);
        this.rlu.fxn(new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.core.xdg.1
            @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
            public void fxn(View view, int i) {
                if (xdg.this.f20177sg != null) {
                    xdg.this.f20177sg.onAdClicked();
                }
            }
        });
        if (this.fxn.qn() == 2) {
            Context context = this.gff;
            com.bytedance.sdk.openadsdk.core.model.jz jzVar3 = this.fxn;
            String str3 = this.bh;
            this.zu = new com.bytedance.sdk.openadsdk.core.jq.tw(context, jzVar3, str3, com.bytedance.sdk.openadsdk.utils.qhf.fxn(str3));
        } else {
            Context context2 = this.gff;
            com.bytedance.sdk.openadsdk.core.model.jz jzVar4 = this.fxn;
            String str4 = this.bh;
            this.zu = new com.bytedance.sdk.openadsdk.core.gff.fxn(context2, jzVar4, str4, com.bytedance.sdk.openadsdk.utils.qhf.fxn(str4));
        }
        this.zu.fxn(viewGroup);
        this.zu.fxn(this.dgx);
        this.zu.fxn(this.kg);
        this.zu.fxn(this.hm);
        this.zu.fxn(map);
        this.zu.fxn(new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.core.xdg.2
            @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
            public void fxn(View view, int i) {
                if (xdg.this.f20177sg != null) {
                    xdg.this.f20177sg.onAdClicked();
                }
                com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(xdg.this.fxn, 9);
                xdg.this.hie.rlu();
            }
        });
    }

    private void kg(final ViewGroup viewGroup) {
        zk.fxn(viewGroup, true, 5, false, new zk.kg() { // from class: com.bytedance.sdk.openadsdk.core.xdg.6
            @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
            public void fxn(boolean z) {
                xdg.this.fxn(z, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
            public void kg() {
                xdg.this.kg();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
            public void fxn() {
                xdg.this.gff(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.zk.kg
            public void fxn(View view, boolean z) throws JSONException {
                if (!z) {
                    com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(xdg.this.fxn, 8);
                } else {
                    com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(xdg.this.fxn, 4);
                    xdg.this.fxn(viewGroup, view);
                }
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg() {
        if (this.tw > 0) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(String.valueOf(SystemClock.elapsedRealtime() - this.tw), this.fxn, this.bh, this.jq);
            this.tw = 0L;
        }
    }

    private void fxn(@NonNull ViewGroup viewGroup, sg sgVar, List<View> list, @Nullable List<View> list2) {
        com.bytedance.sdk.openadsdk.core.gff.kg kgVar = this.rlu;
        if (kgVar == null || this.zu == null) {
            return;
        }
        sgVar.fxn(list, kgVar);
        sgVar.fxn(list2, this.zu);
        fxn(this.rlu, this.zu);
        fxn(sgVar, viewGroup);
    }

    private void fxn(@NonNull ViewGroup viewGroup, List<View> list, @Nullable List<View> list2) {
        com.bytedance.sdk.openadsdk.core.gff.kg kgVar = this.rlu;
        if (kgVar == null || this.zu == null) {
            return;
        }
        fxn(list, kgVar);
        fxn(list2, this.zu);
        fxn(this.rlu, this.zu);
        kg(viewGroup);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void fxn(com.bytedance.sdk.openadsdk.core.gff.kg kgVar, com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar) {
        if (this.fxn.qn() == 2) {
            kg(kgVar, fxnVar);
        } else {
            fxn(fxnVar);
        }
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar) {
        if (com.bytedance.sdk.openadsdk.core.settings.rlu.jt().gff(String.valueOf(this.fxn.xs()))) {
            com.bytedance.sdk.openadsdk.fxn.kg.fxn fxnVar2 = this.hie;
            if (fxnVar2 != null && fxnVar2.fxn() != null) {
                this.hie.fxn().setOnClickListener(fxnVar);
                this.hie.fxn().setOnTouchListener(fxnVar);
            }
            com.bytedance.sdk.openadsdk.fxn.kg.fxn fxnVar3 = this.hie;
            if (fxnVar3 != null) {
                fxnVar3.fxn(fxnVar);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.fxn.kg.fxn fxnVar4 = this.hie;
        if (fxnVar4 != null && fxnVar4.fxn() != null) {
            PAGMediaView pAGMediaViewFxn = this.hie.fxn();
            com.bytedance.sdk.openadsdk.core.gff.gff gffVar = new com.bytedance.sdk.openadsdk.core.gff.gff() { // from class: com.bytedance.sdk.openadsdk.core.xdg.4
                @Override // com.bytedance.sdk.openadsdk.core.gff.gff
                public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) {
                    if (view instanceof PAGVideoMediaView) {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    }
                }
            };
            pAGMediaViewFxn.setOnClickListener(gffVar);
            pAGMediaViewFxn.setOnTouchListener(gffVar);
        }
        com.bytedance.sdk.openadsdk.fxn.kg.fxn fxnVar5 = this.hie;
        if (fxnVar5 != null) {
            fxnVar5.fxn((com.bytedance.sdk.openadsdk.core.gff.fxn) null);
        }
    }

    private void fxn(sg sgVar, final ViewGroup viewGroup) {
        sgVar.setCallback(new sg.fxn() { // from class: com.bytedance.sdk.openadsdk.core.xdg.5
            @Override // com.bytedance.sdk.openadsdk.core.sg.fxn
            public void fxn(boolean z) {
                xdg.this.fxn(z, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.sg.fxn
            public void kg() {
                xdg.this.kg();
            }

            @Override // com.bytedance.sdk.openadsdk.core.sg.fxn
            public void fxn() {
                xdg.this.gff(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.sg.fxn
            public void fxn(View view) throws JSONException {
                xdg.this.fxn(viewGroup, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(boolean z, ViewGroup viewGroup) {
        if (z && this.fxn.mr() && !this.fxn.jz()) {
            this.fxn.bh(true);
            com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.fxn;
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, this.bh, jzVar.rt());
        }
        if (!z && this.tw > 0) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.tw);
            this.jq.fxn(System.currentTimeMillis(), ij.fxn(viewGroup));
            com.bytedance.sdk.openadsdk.hm.gff.fxn(strValueOf, this.fxn, this.bh, this.jq);
            this.tw = 0L;
            return;
        }
        this.jq.fxn(System.currentTimeMillis(), ij.fxn(viewGroup));
        this.tw = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(ViewGroup viewGroup, View view) throws JSONException {
        com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
        if (this.mvp.get()) {
            return;
        }
        this.mvp.set(true);
        if (this.hm instanceof com.bytedance.sdk.openadsdk.fxn.kg.fxn.gff) {
            com.bytedance.sdk.openadsdk.core.jq.dx dxVarKg = this.hie.kg();
            if (dxVarKg != null) {
                dxVarKg.je();
            }
            ((com.bytedance.sdk.openadsdk.fxn.kg.fxn.gff) this.hm).fxn(true);
        }
        this.jq.fxn(System.currentTimeMillis(), ij.fxn(viewGroup));
        this.tw = SystemClock.elapsedRealtime();
        hm(viewGroup);
        com.bytedance.sdk.openadsdk.fxn.kg.bh bhVar = this.f20177sg;
        if (bhVar != null) {
            bhVar.fxn(this.hm);
        }
        if (this.fxn.fco()) {
            com.bytedance.sdk.openadsdk.utils.qhf.fxn(this.fxn, view);
        }
        com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = this.fxn.tz();
        if (hmVarTz == null || (hmVarFxn = hmVarTz.fxn()) == null) {
            return;
        }
        hmVarFxn.fxn(0L);
    }
}
