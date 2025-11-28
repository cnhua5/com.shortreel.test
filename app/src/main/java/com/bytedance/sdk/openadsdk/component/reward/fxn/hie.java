package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.bx.kg.rb;
import com.bytedance.sdk.openadsdk.component.reward.fxn.hm;
import com.bytedance.sdk.openadsdk.core.gff.fxn;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.mvp;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hie {
    private final fxn fxn;
    private final com.bytedance.sdk.openadsdk.core.gff.rb gff;
    private final com.bytedance.sdk.openadsdk.core.gff.kg kg;

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.hie$1 */
    public class AnonymousClass1 extends com.bytedance.sdk.openadsdk.core.gff.kg {
        public AnonymousClass1(Context context, jz jzVar, String str, int i) {
            super(context, jzVar, str, i);
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.kg, com.bytedance.sdk.openadsdk.core.gff.gff
        public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) {
            try {
                hie.this.fxn(view, f, f2, f3, f4, sparseArray, this.zn, this.ke, this.mve);
            } catch (Exception e) {
                dx.gff("TTAD.RFReportManager", "onClickReport error :" + e.getMessage());
            }
            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(hie.this.fxn.kg, 9);
            hie.this.fxn.bx.zk();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.hie$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Map fxn;
        final /* synthetic */ View kg;

        public AnonymousClass2(Map map, View view) {
            map = map;
            view = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            Map map;
            jz jzVar = hie.this.fxn.kg;
            JSONObject jSONObject = null;
            try {
                jSONObject = map != null ? new JSONObject(map) : new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("width", view.getWidth());
                jSONObject2.put("height", view.getHeight());
                jSONObject2.put("alpha", view.getAlpha());
                jSONObject.put("root_view", jSONObject2.toString());
            } catch (Throwable th) {
                dx.fxn("TTAD.RFReportManager", "run: ", th);
            }
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, hie.this.fxn.rb, jSONObject, hie.this.tw());
            hie.this.fxn.ei.dgx();
            rb.fxn fxnVar = new rb.fxn(hie.this.fxn.mve != null && (map = map) != null && map.containsKey("dynamic_show_type") ? hie.this.fxn.mve.dgx() : -1);
            hie.this.fxn(fxnVar);
            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(hie.this.fxn.zk.findViewById(R.id.content), jzVar, fxnVar);
            com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(jzVar);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.hie$3 */
    public class AnonymousClass3 implements fxn.InterfaceC0189fxn {
        public AnonymousClass3() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.fxn.InterfaceC0189fxn
        public long getVideoProgress() {
            return hie.this.fxn.bx.mvp();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.hie$4 */
    public class AnonymousClass4 extends com.bytedance.sdk.openadsdk.core.gff.rb {
        final /* synthetic */ jz fxn;
        final /* synthetic */ fxn kg;

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.hie$4$1 */
        public class AnonymousClass1 implements hm.fxn {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.hm.fxn
            public void fxn(String str, JSONObject jSONObject) {
                hie.this.fxn(str, jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.hm.fxn
            public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, int i, int i2, int i3) {
                hie.this.fxn(view, f, f2, f3, f4, sparseArray, i, i2, i3);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Context context, jz jzVar, String str, int i, jz jzVar2, fxn fxnVar) {
            super(context, jzVar, str, i);
            jzVar = jzVar2;
            fxnVar = fxnVar;
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.rb
        public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, int i, int i2, int i3, boolean z) {
            if (jzVar.ew() && view != null) {
                Object tag = view.getTag(570425345);
                if (tag instanceof String) {
                    fxn((String) tag);
                }
            }
            HashMap map = new HashMap();
            map.put("duration", Long.valueOf(fxnVar.bx.mvp()));
            if (fxnVar.hie.get()) {
                map.put("click_scence", 2);
            } else {
                map.put("click_scence", 1);
            }
            com.bytedance.sdk.openadsdk.activity.tw twVar = fxnVar.gs;
            if (twVar != null) {
                twVar.fxn(map, f, f2);
            }
            fxn(map);
            fxnVar.ei.swx();
            fxnVar.uhw.fxn(view, f, f2, f3, f4, sparseArray, i, i2, i3, new hm.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.hie.4.1
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.hm.fxn
                public void fxn(String str, JSONObject jSONObject) {
                    hie.this.fxn(str, jSONObject);
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.hm.fxn
                public void fxn(View view2, float f5, float f22, float f32, float f42, SparseArray<gff.fxn> sparseArray2, int i4, int i22, int i32) {
                    hie.this.fxn(view2, f5, f22, f32, f42, sparseArray2, i4, i22, i32);
                }
            });
            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(jzVar, 9);
            fxnVar.bx.zk();
        }
    }

    public hie(fxn fxnVar) {
        this.fxn = fxnVar;
        this.gff = fxn(fxnVar, fxnVar.kg);
        this.kg = new com.bytedance.sdk.openadsdk.core.gff.kg(fxnVar.zk, fxnVar.kg, fxnVar.rb, fxnVar.hm ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.hie.1
            public AnonymousClass1(Context context, jz jzVar, String str, int i) {
                super(context, jzVar, str, i);
            }

            @Override // com.bytedance.sdk.openadsdk.core.gff.kg, com.bytedance.sdk.openadsdk.core.gff.gff
            public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) {
                try {
                    hie.this.fxn(view, f, f2, f3, f4, sparseArray, this.zn, this.ke, this.mve);
                } catch (Exception e) {
                    dx.gff("TTAD.RFReportManager", "onClickReport error :" + e.getMessage());
                }
                com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(hie.this.fxn.kg, 9);
                hie.this.fxn.bx.zk();
            }
        };
    }

    private JSONObject hie() {
        try {
            long jIwp = this.fxn.bx.iwp();
            int iJz = this.fxn.bx.jz();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", jIwp);
                jSONObject.put("percent", iJz);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    private boolean jq() {
        jz jzVar = this.fxn.kg;
        return jzVar != null && jzVar.op() == 1;
    }

    public JSONObject tw() {
        com.bytedance.sdk.openadsdk.activity.tw twVar;
        fxn fxnVar = this.fxn;
        if (!fxnVar.bfa || (twVar = fxnVar.gs) == null) {
            return null;
        }
        try {
            return com.bytedance.sdk.openadsdk.hm.gff.fxn(twVar.dgx + 1);
        } catch (Throwable unused) {
            return null;
        }
    }

    public void bh() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.fxn.hie.get()) {
                jSONObject.put("endcard_content", this.fxn.ils.gff() ? 1 : this.fxn.ij.hm() ? 3 : this.fxn.ils.hm() ? 2 : 0);
            } else {
                jSONObject.put("endCardNotShow", 1);
            }
        } catch (JSONException unused) {
        }
        fxn fxnVar = this.fxn;
        com.bytedance.sdk.openadsdk.hm.gff.kg(fxnVar.kg, fxnVar.rb, "click_close", jSONObject);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public com.bytedance.sdk.openadsdk.core.gff.rb gff() {
        this.gff.fxn(this.fxn.zk.findViewById(R.id.content));
        if (this.fxn.uhw.gff() != null) {
            this.gff.fxn(this.fxn.uhw.gff());
        }
        this.fxn.ke.fxn(this.gff);
        this.gff.fxn(new fxn.InterfaceC0189fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.hie.3
            public AnonymousClass3() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.gff.fxn.InterfaceC0189fxn
            public long getVideoProgress() {
                return hie.this.fxn.bx.mvp();
            }
        });
        com.bytedance.sdk.openadsdk.component.reward.view.mvp mvpVar = this.fxn.qhf;
        com.bytedance.sdk.openadsdk.core.gff.rb rbVar = this.gff;
        mvpVar.fxn(rbVar, rbVar, this.kg);
        this.fxn.swx.fxn(this.gff);
        return this.gff;
    }

    public com.bytedance.sdk.openadsdk.core.gff.kg hm() {
        return this.kg;
    }

    public com.bytedance.sdk.openadsdk.core.gff.rb rb() {
        return this.gff;
    }

    public void sg() {
        fxn fxnVar = this.fxn;
        com.bytedance.sdk.openadsdk.hm.gff.kg(fxnVar.kg, fxnVar.rb, (JSONObject) null, tw());
    }

    public void kg() throws JSONException {
        boolean z;
        com.bytedance.sdk.openadsdk.component.reward.view.hie hieVar;
        if (this.fxn.rlu.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.activity.tw twVar = this.fxn.gs;
        if (twVar != null && twVar.ps().ums()) {
            fxn fxnVar = this.fxn;
            if (!fxnVar.xtn && !fxnVar.gs.ln()) {
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.fxn.kg.bh() || (hieVar = this.fxn.mve) == null) {
                z = false;
            } else {
                jSONObject.put("dynamic_show_type", hieVar.dgx());
                this.fxn.mve.fxn(jSONObject);
                z = true;
            }
            jz jzVar = this.fxn.kg;
            JSONObject jSONObjectTw = tw();
            View viewFindViewById = this.fxn.zk.findViewById(R.id.content);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("width", viewFindViewById.getWidth());
                jSONObject2.put("height", viewFindViewById.getHeight());
                jSONObject2.put("alpha", viewFindViewById.getAlpha());
            } catch (Throwable unused) {
            }
            jSONObject.put("root_view", jSONObject2.toString());
            if (this.fxn.rlu.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, this.fxn.rb, jSONObject, jSONObjectTw);
                this.fxn.ei.dgx();
                rb.fxn fxnVar2 = new rb.fxn(z ? this.fxn.mve.dgx() : -1);
                fxn(fxnVar2);
                com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(this.fxn.zk.findViewById(R.id.content), jzVar, fxnVar2);
                com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(jzVar);
            }
        } catch (JSONException e) {
            dx.fxn("TTAD.RFReportManager", "reportShowWhenBindVideoAd error", e);
        }
    }

    public void fxn() {
        com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
        if (this.fxn.rlu.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.activity.tw twVar = this.fxn.gs;
        if (twVar != null && twVar.ps().ums()) {
            fxn fxnVar = this.fxn;
            if (!fxnVar.xtn && !fxnVar.gs.ln()) {
                return;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jz jzVar = this.fxn.kg;
        JSONObject jSONObjectTw = tw();
        if (this.fxn.rlu.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, this.fxn.rb, jSONObject, jSONObjectTw);
            this.fxn.ei.dgx();
            rb.fxn fxnVar2 = new rb.fxn(-1);
            fxn(fxnVar2);
            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(this.fxn.zk.findViewById(R.id.content), jzVar, fxnVar2);
            com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(jzVar);
            com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = jzVar.tz();
            if (hmVarTz == null || (hmVarFxn = hmVarTz.fxn()) == null) {
                return;
            }
            hmVarFxn.fxn(0L);
        }
    }

    public void gff(boolean z) {
        fxn fxnVar = this.fxn;
        if (fxnVar != null && z && fxnVar.kg.mr() && !this.fxn.kg.jz()) {
            this.fxn.kg.bh(true);
            fxn fxnVar2 = this.fxn;
            jz jzVar = fxnVar2.kg;
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, fxnVar2.rb, jzVar.rt());
        }
    }

    public void fxn(Map<String, Object> map) {
        if (this.fxn.rlu.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.activity.tw twVar = this.fxn.gs;
        if (twVar != null && twVar.ps().ums()) {
            fxn fxnVar = this.fxn;
            if (!fxnVar.xtn && !fxnVar.gs.ln()) {
                return;
            }
        }
        this.fxn.rlu.set(true);
        View viewFindViewById = this.fxn.zk.findViewById(R.id.content);
        if (viewFindViewById == null) {
            viewFindViewById = this.fxn.zk.getWindow().getDecorView();
        }
        viewFindViewById.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.hie.2
            final /* synthetic */ Map fxn;
            final /* synthetic */ View kg;

            public AnonymousClass2(Map map2, View viewFindViewById2) {
                map = map2;
                view = viewFindViewById2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Map map2;
                jz jzVar = hie.this.fxn.kg;
                JSONObject jSONObject = null;
                try {
                    jSONObject = map != null ? new JSONObject(map) : new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("width", view.getWidth());
                    jSONObject2.put("height", view.getHeight());
                    jSONObject2.put("alpha", view.getAlpha());
                    jSONObject.put("root_view", jSONObject2.toString());
                } catch (Throwable th) {
                    dx.fxn("TTAD.RFReportManager", "run: ", th);
                }
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, hie.this.fxn.rb, jSONObject, hie.this.tw());
                hie.this.fxn.ei.dgx();
                rb.fxn fxnVar2 = new rb.fxn(hie.this.fxn.mve != null && (map2 = map) != null && map2.containsKey("dynamic_show_type") ? hie.this.fxn.mve.dgx() : -1);
                hie.this.fxn(fxnVar2);
                com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(hie.this.fxn.zk.findViewById(R.id.content), jzVar, fxnVar2);
                com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(jzVar);
            }
        });
    }

    public void kg(boolean z) {
        fxn fxnVar = this.fxn;
        if (fxnVar == null) {
            return;
        }
        if (!z && fxnVar.rlu.get() && this.fxn.qn > 0) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.fxn.qn);
            fxn fxnVar2 = this.fxn;
            com.bytedance.sdk.openadsdk.hm.gff.fxn(strValueOf, fxnVar2.kg, fxnVar2.rb, fxnVar2.bx.rb());
            this.fxn.qn = 0L;
        } else {
            this.fxn.qn = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(this.fxn.kg, z ? 4 : 8);
        com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(this.fxn.kg, z ? 4 : 8);
    }

    public void fxn(rb.fxn fxnVar) {
        com.bytedance.sdk.openadsdk.activity.tw twVar;
        fxn fxnVar2 = this.fxn;
        if (!fxnVar2.bfa || (twVar = fxnVar2.gs) == null) {
            return;
        }
        fxnVar.kg = twVar.dgx;
    }

    public void fxn(boolean z) {
        jz jzVar = this.fxn.kg;
        if (jzVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.ckl.fxn.hm hmVarRb = com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn(z ? 7 : 8).gff(String.valueOf(jzVar.xs())).rb(this.fxn.kg.etc());
        hmVarRb.kg(this.fxn.ils.je()).bh(this.fxn.ils.ud());
        hmVarRb.sg(this.fxn.kg.yup()).hm(this.fxn.kg.gq());
        com.bytedance.sdk.openadsdk.ckl.gff.fxn().kg(hmVarRb);
    }

    private void kg(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, int i, int i2, int i3) {
        if (!jq() || this.fxn.kg == null || view == null) {
            return;
        }
        int id = view.getId();
        if (id == com.bytedance.sdk.openadsdk.utils.xdg.rb || id == com.bytedance.sdk.openadsdk.utils.xdg.hm || id == com.bytedance.sdk.openadsdk.utils.xdg.gff || id == com.bytedance.sdk.openadsdk.utils.xdg.kg || id == com.bytedance.sdk.openadsdk.utils.xdg.mvp || id == com.bytedance.sdk.openadsdk.utils.xdg.lz || id == com.bytedance.sdk.openadsdk.utils.xdg.xdg || id == 520093705 || id == com.bytedance.sdk.openadsdk.utils.xdg.dgx || id == 520093707 || id == com.bytedance.sdk.openadsdk.utils.xdg.f20215sg) {
            int iHie = wc.hie(com.bytedance.sdk.openadsdk.core.rmu.fxn());
            com.bytedance.sdk.openadsdk.core.model.mvp mvpVarFxn = new mvp.fxn().bh(f).rb(f2).hm(f3).gff(f4).kg(System.currentTimeMillis()).fxn(0L).fxn(wc.fxn(this.fxn.qhf.dgx())).kg(wc.gff(this.fxn.qhf.dgx())).hm(i2).rb(i3).bh(i).fxn(sparseArray).kg(com.bytedance.sdk.openadsdk.core.jq.kg().fxn() ? 1 : 2).gff(iHie).fxn(wc.tw(com.bytedance.sdk.openadsdk.core.rmu.fxn())).kg(wc.jq(com.bytedance.sdk.openadsdk.core.rmu.fxn())).fxn();
            HashMap map = new HashMap();
            map.put("duration", Long.valueOf(this.fxn.bx.mvp()));
            fxn fxnVar = this.fxn;
            com.bytedance.sdk.openadsdk.hm.gff.fxn("click_other", fxnVar.kg, mvpVarFxn, fxnVar.rb, true, (Map<String, Object>) map, -1);
        }
    }

    public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, int i, int i2, int i3) {
        if (view == null) {
            return;
        }
        if (view.getId() == com.bytedance.sdk.openadsdk.utils.xdg.rb) {
            fxn("click_play_star_level", (JSONObject) null);
        } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.xdg.hm && view.getId() != com.bytedance.sdk.openadsdk.utils.xdg.f20215sg) {
            if (view.getId() == com.bytedance.sdk.openadsdk.utils.xdg.gff) {
                fxn("click_play_source", (JSONObject) null);
            } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.xdg.kg) {
                fxn("click_play_logo", (JSONObject) null);
            } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.xdg.mvp && view.getId() != com.bytedance.sdk.openadsdk.utils.xdg.lz && view.getId() != com.bytedance.sdk.openadsdk.utils.xdg.xdg) {
                if (view.getId() == 520093705) {
                    fxn("click_start_play", hie());
                } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.xdg.dgx) {
                    fxn("click_video", hie());
                } else if (view.getId() == 520093707 || view.getId() == com.bytedance.sdk.openadsdk.utils.xdg.tw) {
                    fxn("fallback_endcard_click", hie());
                }
            } else {
                fxn("click_start_play_bar", hie());
            }
        } else {
            fxn("click_play_star_nums", (JSONObject) null);
        }
        kg(view, f, f2, f3, f4, sparseArray, i, i2, i3);
    }

    public void fxn(String str, JSONObject jSONObject) {
        fxn fxnVar = this.fxn;
        jz jzVar = fxnVar.kg;
        String str2 = fxnVar.rb;
        if (!fxnVar.hm) {
            jSONObject = null;
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str2, str, jSONObject);
    }

    public com.bytedance.sdk.openadsdk.core.gff.rb fxn(fxn fxnVar, jz jzVar) {
        return new com.bytedance.sdk.openadsdk.core.gff.rb(fxnVar.zk, jzVar, fxnVar.rb, fxnVar.hm ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.hie.4
            final /* synthetic */ jz fxn;
            final /* synthetic */ fxn kg;

            /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.hie$4$1 */
            public class AnonymousClass1 implements hm.fxn {
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.hm.fxn
                public void fxn(String str, JSONObject jSONObject) {
                    hie.this.fxn(str, jSONObject);
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.hm.fxn
                public void fxn(View view2, float f5, float f22, float f32, float f42, SparseArray<gff.fxn> sparseArray2, int i4, int i22, int i32) {
                    hie.this.fxn(view2, f5, f22, f32, f42, sparseArray2, i4, i22, i32);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(Context context, jz jzVar2, String str, int i, jz jzVar22, fxn fxnVar2) {
                super(context, jzVar22, str, i);
                jzVar = jzVar22;
                fxnVar = fxnVar2;
            }

            @Override // com.bytedance.sdk.openadsdk.core.gff.rb
            public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, int i, int i2, int i3, boolean z) {
                if (jzVar.ew() && view != null) {
                    Object tag = view.getTag(570425345);
                    if (tag instanceof String) {
                        fxn((String) tag);
                    }
                }
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(fxnVar.bx.mvp()));
                if (fxnVar.hie.get()) {
                    map.put("click_scence", 2);
                } else {
                    map.put("click_scence", 1);
                }
                com.bytedance.sdk.openadsdk.activity.tw twVar = fxnVar.gs;
                if (twVar != null) {
                    twVar.fxn(map, f, f2);
                }
                fxn(map);
                fxnVar.ei.swx();
                fxnVar.uhw.fxn(view, f, f2, f3, f4, sparseArray, i, i2, i3, new hm.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.hie.4.1
                    public AnonymousClass1() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.hm.fxn
                    public void fxn(String str, JSONObject jSONObject) {
                        hie.this.fxn(str, jSONObject);
                    }

                    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.hm.fxn
                    public void fxn(View view2, float f5, float f22, float f32, float f42, SparseArray<gff.fxn> sparseArray2, int i4, int i22, int i32) {
                        hie.this.fxn(view2, f5, f22, f32, f42, sparseArray2, i4, i22, i32);
                    }
                });
                com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(jzVar, 9);
                fxnVar.bx.zk();
            }
        };
    }
}
