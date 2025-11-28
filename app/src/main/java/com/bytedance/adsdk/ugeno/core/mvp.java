package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.sg;
import com.bytedance.adsdk.ugeno.kg.fxn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class mvp {
    private je bh;
    private boolean ckl;
    private dgx dgx;
    private jq dx;
    private Context fxn;
    private com.bytedance.adsdk.ugeno.kg.gff<View> gff;
    private String hie;
    private tw hm;
    private float je;
    private sg jq;
    private JSONObject kg;
    private ckl rb;
    private rb rmu;

    /* renamed from: sg */
    private xdg f19916sg;
    private com.bytedance.adsdk.ugeno.hm.rlu tw;
    private float ud;
    private List<String> xdg;
    private com.bytedance.adsdk.ugeno.hm.fxn.fxn zu;
    private boolean mvp = true;
    private boolean rlu = false;

    /* renamed from: com.bytedance.adsdk.ugeno.core.mvp$1 */
    public class AnonymousClass1 implements Comparator<sg.fxn> {
        public AnonymousClass1() {
        }

        @Override // java.util.Comparator
        /* renamed from: fxn */
        public int compare(sg.fxn fxnVar, sg.fxn fxnVar2) {
            return fxnVar.hm().optInt("order", 0) - fxnVar2.hm().optInt("order", 0);
        }
    }

    public mvp(Context context) {
        this.fxn = context;
    }

    public void fxn(String str, dgx dgxVar) {
        this.dgx = dgxVar;
        this.hie = str;
        if (dgxVar != null) {
            this.kg = dgxVar.fxn();
        }
    }

    public com.bytedance.adsdk.ugeno.kg.gff<View> kg(sg.fxn fxnVar, com.bytedance.adsdk.ugeno.kg.gff<View> gffVar) {
        List<sg.fxn> listGff;
        fxn.C0140fxn c0140fxnHie = null;
        if (!sg.hm(fxnVar)) {
            return null;
        }
        String strGff = fxnVar.gff();
        kg kgVarFxn = hm.fxn(strGff);
        if (kgVarFxn == null) {
            Log.d("UGTemplateEngine", "not found component ".concat(String.valueOf(strGff)));
            this.ckl = true;
            if (this.xdg == null) {
                this.xdg = new ArrayList();
            }
            this.xdg.add(strGff);
            return null;
        }
        com.bytedance.adsdk.ugeno.kg.gff gffVarFxn = kgVarFxn.fxn(this.fxn);
        if (gffVarFxn == null) {
            return null;
        }
        gffVarFxn.sg(com.bytedance.adsdk.ugeno.gff.kg.fxn(fxnVar.fxn(), this.kg));
        gffVarFxn.tw(strGff);
        gffVarFxn.gff(fxnVar.hm());
        gffVarFxn.fxn(fxnVar);
        gffVarFxn.fxn(this.dgx);
        if (gffVar instanceof com.bytedance.adsdk.ugeno.kg.fxn) {
            com.bytedance.adsdk.ugeno.kg.fxn fxnVar2 = (com.bytedance.adsdk.ugeno.kg.fxn) gffVar;
            gffVarFxn.fxn(fxnVar2);
            c0140fxnHie = fxnVar2.hie();
        }
        Iterator<String> itKeys = fxnVar.hm().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strFxn = com.bytedance.adsdk.ugeno.gff.kg.fxn(fxnVar.hm().optString(next), this.kg);
            gffVarFxn.fxn(next, strFxn);
            if (c0140fxnHie != null) {
                c0140fxnHie.fxn(this.fxn, next, strFxn);
            }
        }
        if (gffVarFxn instanceof com.bytedance.adsdk.ugeno.kg.fxn) {
            List<sg.fxn> listRb = fxnVar.rb();
            if (listRb == null || listRb.size() <= 0) {
                if (TextUtils.equals(gffVarFxn.ij(), "RecyclerLayout") && (listGff = this.jq.gff()) != null && listGff.size() > 0) {
                    Iterator<sg.fxn> it = listGff.iterator();
                    while (it.hasNext()) {
                        com.bytedance.adsdk.ugeno.kg.gff<View> gffVarKg = kg(it.next(), (com.bytedance.adsdk.ugeno.kg.gff<View>) gffVarFxn);
                        if (gffVarKg != null && gffVarKg.qhf()) {
                            ((com.bytedance.adsdk.ugeno.kg.fxn) gffVarFxn).fxn(gffVarKg);
                        }
                    }
                }
                return gffVarFxn;
            }
            if (TextUtils.equals(gffVarFxn.ij(), "Swiper") && listRb.size() != 1) {
                Log.e("UGTemplateEngine", "Swiper must be only one widget");
            }
            Iterator<sg.fxn> it2 = listRb.iterator();
            while (it2.hasNext()) {
                com.bytedance.adsdk.ugeno.kg.gff<View> gffVarKg2 = kg(it2.next(), (com.bytedance.adsdk.ugeno.kg.gff<View>) gffVarFxn);
                if (gffVarKg2 != null && gffVarKg2.qhf()) {
                    ((com.bytedance.adsdk.ugeno.kg.fxn) gffVarFxn).fxn(gffVarKg2);
                }
            }
        }
        if (c0140fxnHie != null) {
            gffVarFxn.fxn(c0140fxnHie.fxn());
        }
        this.gff = gffVarFxn;
        return gffVarFxn;
    }

    public com.bytedance.adsdk.ugeno.kg.gff<View> fxn(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        this.kg = jSONObject2;
        je jeVar = this.bh;
        if (jeVar != null) {
            jeVar.fxn();
        }
        sg sgVar = new sg(jSONObject, jSONObject2, jSONObject3);
        this.jq = sgVar;
        sgVar.fxn(this.je, this.ud);
        this.zu = new com.bytedance.adsdk.ugeno.hm.fxn.fxn();
        if (!(this.rb instanceof com.bytedance.adsdk.ugeno.core.fxn.kg)) {
            this.gff = fxn(this.jq.fxn(), (com.bytedance.adsdk.ugeno.kg.gff<View>) null);
            if (this.dx == null) {
                je jeVar2 = this.bh;
                if (jeVar2 != null) {
                    jeVar2.kg();
                    this.gff.fxn(this.bh);
                    this.bh.gff();
                }
                fxn(this.gff);
                if (this.bh != null) {
                    rmu rmuVar = new rmu();
                    rmuVar.fxn(0);
                    rmuVar.fxn(this.gff);
                    this.bh.fxn(rmuVar);
                }
                return this.gff;
            }
            throw null;
        }
        this.jq.kg();
        throw null;
    }

    public com.bytedance.adsdk.ugeno.kg.gff<View> fxn(sg.fxn fxnVar, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        this.kg = jSONObject;
        je jeVar = this.bh;
        if (jeVar != null) {
            jeVar.fxn();
        }
        this.zu = new com.bytedance.adsdk.ugeno.hm.fxn.fxn();
        if (!(this.rb instanceof com.bytedance.adsdk.ugeno.core.fxn.kg)) {
            this.gff = fxn(fxnVar, (com.bytedance.adsdk.ugeno.kg.gff<View>) null);
            je jeVar2 = this.bh;
            if (jeVar2 != null) {
                jeVar2.kg();
                this.gff.fxn(this.bh);
            }
            fxn(this.gff);
            return this.gff;
        }
        throw null;
    }

    public com.bytedance.adsdk.ugeno.kg.gff<View> fxn(sg.fxn fxnVar, com.bytedance.adsdk.ugeno.kg.gff<View> gffVar) {
        fxn.C0140fxn c0140fxnHie;
        List<sg.fxn> listGff;
        if (!sg.hm(fxnVar)) {
            return null;
        }
        String strGff = fxnVar.gff();
        kg kgVarFxn = hm.fxn(strGff);
        kg kgVar = kgVarFxn;
        if (kgVarFxn == null) {
            this.ckl = true;
            if (this.xdg == null) {
                this.xdg = new ArrayList();
            }
            this.xdg.add(strGff);
            strGff = "View";
            fxnVar.fxn("View");
            kg kgVarFxn2 = hm.fxn("View");
            Log.d("UGTemplateEngine", "unknown component; use view widget");
            kgVar = kgVarFxn2;
            if (kgVarFxn2 == null) {
                Log.d("UGTemplateEngine", "not found component ".concat("View"));
                return null;
            }
        }
        com.bytedance.adsdk.ugeno.kg.gff gffVarFxn = kgVar.fxn(this.fxn);
        if (gffVarFxn == null) {
            return null;
        }
        JSONObject jSONObjectHm = fxnVar.hm();
        gffVarFxn.sg(com.bytedance.adsdk.ugeno.gff.kg.fxn(fxnVar.fxn(), this.kg));
        gffVarFxn.tw(strGff);
        gffVarFxn.gff(jSONObjectHm);
        gffVarFxn.fxn(fxnVar);
        gffVarFxn.kg(this.kg);
        sg sgVar = this.jq;
        if (sgVar == null) {
            gffVarFxn.fxn(true);
        } else {
            gffVarFxn.fxn(sgVar.hm());
        }
        gffVarFxn.fxn(this.dgx);
        gffVarFxn.fxn(this.zu);
        Iterator<String> itKeys = jSONObjectHm.keys();
        if (gffVar instanceof com.bytedance.adsdk.ugeno.kg.fxn) {
            com.bytedance.adsdk.ugeno.kg.fxn fxnVar2 = (com.bytedance.adsdk.ugeno.kg.fxn) gffVar;
            c0140fxnHie = fxnVar2.hie();
            gffVarFxn.fxn(fxnVar2);
        } else {
            c0140fxnHie = null;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strFxn = com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObjectHm.optString(next), this.kg);
            gffVarFxn.fxn(next, strFxn);
            if (this.dx != null) {
                throw null;
            }
            if (c0140fxnHie != null) {
                c0140fxnHie.fxn(this.fxn, next, strFxn);
            }
        }
        if (c0140fxnHie != null) {
            gffVarFxn.fxn(c0140fxnHie.fxn());
        }
        if (gffVarFxn instanceof com.bytedance.adsdk.ugeno.kg.fxn) {
            List<sg.fxn> listRb = fxnVar.rb();
            if (listRb != null && listRb.size() > 0) {
                if (TextUtils.equals(gffVarFxn.ij(), "Swiper") && listRb.size() != 1) {
                    Log.e("UGTemplateEngine", "Swiper must be only one widget");
                }
                try {
                    Collections.sort(listRb, new Comparator<sg.fxn>() { // from class: com.bytedance.adsdk.ugeno.core.mvp.1
                        public AnonymousClass1() {
                        }

                        @Override // java.util.Comparator
                        /* renamed from: fxn */
                        public int compare(sg.fxn fxnVar3, sg.fxn fxnVar22) {
                            return fxnVar3.hm().optInt("order", 0) - fxnVar22.hm().optInt("order", 0);
                        }
                    });
                } catch (Throwable unused) {
                }
                Iterator<sg.fxn> it = listRb.iterator();
                while (it.hasNext()) {
                    com.bytedance.adsdk.ugeno.kg.gff<View> gffVarFxn2 = fxn(it.next(), (com.bytedance.adsdk.ugeno.kg.gff<View>) gffVarFxn);
                    if (gffVarFxn2 != null && !gffVarFxn2.fsb()) {
                        ((com.bytedance.adsdk.ugeno.kg.fxn) gffVarFxn).fxn(gffVarFxn2, gffVarFxn2.ggo());
                    }
                }
            } else {
                if (TextUtils.equals(gffVarFxn.ij(), "RecyclerLayout") && (listGff = this.jq.gff()) != null && listGff.size() > 0) {
                    Iterator<sg.fxn> it2 = listGff.iterator();
                    while (it2.hasNext()) {
                        com.bytedance.adsdk.ugeno.kg.gff<View> gffVarFxn3 = fxn(it2.next(), (com.bytedance.adsdk.ugeno.kg.gff<View>) gffVarFxn);
                        if (gffVarFxn3 != null && gffVarFxn3.qhf()) {
                            ((com.bytedance.adsdk.ugeno.kg.fxn) gffVarFxn).fxn(gffVarFxn3);
                        }
                    }
                }
                return gffVarFxn;
            }
        }
        this.gff = gffVarFxn;
        return gffVarFxn;
    }

    public void kg(JSONObject jSONObject) throws JSONException {
        je jeVar = this.bh;
        if (jeVar != null) {
            jeVar.gff();
        }
        this.kg = jSONObject;
        fxn(this.gff, jSONObject);
        fxn(this.gff);
        if (this.bh != null) {
            rmu rmuVar = new rmu();
            rmuVar.fxn(0);
            rmuVar.fxn(this.gff);
            this.bh.fxn(rmuVar);
        }
    }

    private void kg(com.bytedance.adsdk.ugeno.kg.gff gffVar) throws JSONException {
        try {
            if (!gffVar.ci() || gffVar.ax() == null || gffVar.ax().bh() == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("i18n", gffVar.ax().bh());
            this.kg.put("xNode", jSONObject);
        } catch (Exception unused) {
        }
    }

    public List<String> kg() {
        return this.xdg;
    }

    private void kg(JSONObject jSONObject, com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        List<com.bytedance.adsdk.ugeno.kg.gff<View>> listJq;
        if (gffVar == null) {
            return;
        }
        this.kg = jSONObject;
        gffVar.kg(jSONObject);
        gffVar.fxn(this.dgx);
        fxn.C0140fxn c0140fxnHie = gffVar.rz() != null ? gffVar.rz().hie() : null;
        Iterator<String> itKeys = gffVar.ke().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strFxn = com.bytedance.adsdk.ugeno.gff.kg.fxn(gffVar.ke().optString(next), jSONObject);
            gffVar.fxn(next, strFxn);
            if (c0140fxnHie != null) {
                c0140fxnHie.fxn(this.fxn, next, strFxn);
            }
        }
        if ((gffVar instanceof com.bytedance.adsdk.ugeno.kg.fxn) && (listJq = ((com.bytedance.adsdk.ugeno.kg.fxn) gffVar).jq()) != null && !listJq.isEmpty()) {
            Iterator<com.bytedance.adsdk.ugeno.kg.gff<View>> it = listJq.iterator();
            while (it.hasNext()) {
                kg(jSONObject, it.next());
            }
        }
        if (c0140fxnHie != null) {
            gffVar.fxn(c0140fxnHie.fxn());
        }
    }

    public com.bytedance.adsdk.ugeno.kg.gff<View> fxn(JSONObject jSONObject) {
        je jeVar = this.bh;
        if (jeVar != null) {
            jeVar.fxn();
        }
        sg sgVar = new sg(jSONObject, this.kg);
        this.jq = sgVar;
        if (!(this.rb instanceof com.bytedance.adsdk.ugeno.core.fxn.kg)) {
            this.gff = kg(sgVar.fxn(), (com.bytedance.adsdk.ugeno.kg.gff<View>) null);
            je jeVar2 = this.bh;
            if (jeVar2 != null) {
                jeVar2.kg();
                this.gff.fxn(this.bh);
            }
            return this.gff;
        }
        sgVar.kg();
        throw null;
    }

    public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, JSONObject jSONObject) throws JSONException {
        if (gffVar == null) {
            return;
        }
        if (gffVar instanceof com.bytedance.adsdk.ugeno.kg.fxn) {
            gffVar.fxn(jSONObject);
            List<com.bytedance.adsdk.ugeno.kg.gff<View>> listJq = ((com.bytedance.adsdk.ugeno.kg.fxn) gffVar).jq();
            if (listJq == null || listJq.size() <= 0) {
                return;
            }
            Iterator<com.bytedance.adsdk.ugeno.kg.gff<View>> it = listJq.iterator();
            while (it.hasNext()) {
                fxn(it.next(), jSONObject);
            }
            return;
        }
        gffVar.fxn(jSONObject);
    }

    private void fxn(com.bytedance.adsdk.ugeno.kg.gff<View> gffVar) throws JSONException {
        List<com.bytedance.adsdk.ugeno.kg.gff<View>> listJq;
        if (gffVar == null) {
            return;
        }
        JSONObject jSONObjectKe = gffVar.ke();
        Iterator<String> itKeys = jSONObjectKe.keys();
        com.bytedance.adsdk.ugeno.kg.fxn fxnVarRz = gffVar.rz();
        fxn.C0140fxn c0140fxnHie = fxnVarRz != null ? fxnVarRz.hie() : null;
        kg(gffVar);
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strFxn = com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObjectKe.optString(next), this.kg);
            gffVar.fxn(next, strFxn);
            if (c0140fxnHie != null) {
                c0140fxnHie.fxn(this.fxn, next, strFxn);
            }
        }
        gffVar.fxn(this.hm);
        gffVar.fxn(this.rb);
        gffVar.fxn(this.f19916sg);
        jq jqVar = this.dx;
        if (jqVar != null) {
            gffVar.fxn(jqVar);
        }
        rb rbVar = this.rmu;
        if (rbVar != null) {
            gffVar.fxn(rbVar);
        }
        com.bytedance.adsdk.ugeno.hm.rlu rluVar = this.tw;
        if (rluVar != null) {
            gffVar.fxn(rluVar);
        }
        if ((gffVar instanceof com.bytedance.adsdk.ugeno.kg.fxn) && (listJq = ((com.bytedance.adsdk.ugeno.kg.fxn) gffVar).jq()) != null && listJq.size() > 0) {
            Iterator<com.bytedance.adsdk.ugeno.kg.gff<View>> it = listJq.iterator();
            while (it.hasNext()) {
                fxn(it.next());
            }
        }
        if (c0140fxnHie != null) {
            gffVar.fxn(c0140fxnHie.fxn());
        }
        gffVar.kg();
    }

    public void fxn(ckl cklVar) {
        com.bytedance.adsdk.ugeno.core.fxn.fxn fxnVarRb = com.bytedance.adsdk.ugeno.rb.fxn().rb();
        if (fxnVarRb == null) {
            this.rb = cklVar;
        } else {
            if (fxnVarRb.fxn(cklVar) == null) {
                this.rb = cklVar;
                return;
            }
            throw null;
        }
    }

    public void fxn(xdg xdgVar) {
        this.f19916sg = xdgVar;
    }

    public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, Object... objArr) {
        List<com.bytedance.adsdk.ugeno.kg.gff<View>> listJq;
        if (gffVar == null) {
            return;
        }
        gffVar.fxn(str, objArr);
        if (!(gffVar instanceof com.bytedance.adsdk.ugeno.kg.fxn) || (listJq = ((com.bytedance.adsdk.ugeno.kg.fxn) gffVar).jq()) == null || listJq.isEmpty()) {
            return;
        }
        Iterator<com.bytedance.adsdk.ugeno.kg.gff<View>> it = listJq.iterator();
        while (it.hasNext()) {
            fxn(it.next(), str, objArr);
        }
    }

    public boolean fxn() {
        return this.ckl;
    }

    public void fxn(rb rbVar) {
        this.rmu = rbVar;
    }

    public void fxn(JSONObject jSONObject, com.bytedance.adsdk.ugeno.kg.gff gffVar) throws JSONException {
        kg(jSONObject, gffVar);
        fxn((com.bytedance.adsdk.ugeno.kg.gff<View>) gffVar);
    }

    public void fxn(com.bytedance.adsdk.ugeno.hm.rlu rluVar) {
        this.tw = rluVar;
    }
}
