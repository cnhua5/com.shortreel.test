package com.bytedance.adsdk.ugeno.hm;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.hm.bh;
import com.bytedance.adsdk.ugeno.hm.hm.gff;
import com.bytedance.adsdk.ugeno.hm.kg.fxn;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class jq implements dgx {
    private boolean bh;
    private fxn fxn;
    private com.bytedance.adsdk.ugeno.kg.gff gff;
    private com.bytedance.adsdk.ugeno.core.rb hm;
    private Map<String, List<com.bytedance.adsdk.ugeno.hm.hm.gff>> kg;
    private rlu rb;

    /* renamed from: sg */
    private boolean f19928sg;

    public static class fxn {
        public Map<String, List<com.bytedance.adsdk.ugeno.hm.hm.gff>> fxn;
        public Map<String, com.bytedance.adsdk.ugeno.hm.hm.gff> kg;

        public fxn(Map<String, List<com.bytedance.adsdk.ugeno.hm.hm.gff>> map, Map<String, com.bytedance.adsdk.ugeno.hm.hm.gff> map2) {
            this.fxn = map;
            this.kg = map2;
        }
    }

    public jq(com.bytedance.adsdk.ugeno.kg.gff gffVar, fxn fxnVar) {
        this.gff = gffVar;
        this.fxn = fxnVar;
        if (fxnVar != null) {
            this.kg = fxnVar.fxn;
        }
    }

    public void fxn(com.bytedance.adsdk.ugeno.core.rb rbVar) {
        this.hm = rbVar;
    }

    public void gff() {
        List<com.bytedance.adsdk.ugeno.hm.hm.gff> value;
        fxn fxnVar = this.fxn;
        if (fxnVar == null) {
            return;
        }
        for (Map.Entry<String, List<com.bytedance.adsdk.ugeno.hm.hm.gff>> entry : fxnVar.fxn.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null && !value.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.hm.hm.gff gffVar : value) {
                    if (gffVar instanceof com.bytedance.adsdk.ugeno.hm.hm.hm) {
                        gffVar.fxn(this);
                        gffVar.fxn(new Object[0]);
                    }
                }
            }
        }
    }

    public void hm() {
        List<com.bytedance.adsdk.ugeno.hm.hm.gff> listFxn = fxn("animateState");
        if (listFxn == null || listFxn.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.hm.hm.gff gffVar : listFxn) {
            if (gffVar != null) {
                gffVar.fxn(this);
                gffVar.fxn(new Object[0]);
            }
        }
    }

    public void kg() {
        List<com.bytedance.adsdk.ugeno.hm.hm.gff> listFxn = fxn("twist");
        if (listFxn == null || listFxn.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.hm.hm.gff gffVar : listFxn) {
            if (gffVar != null) {
                gffVar.fxn(this);
                gffVar.fxn(new Object[0]);
            }
        }
    }

    public void rb() {
        List<com.bytedance.adsdk.ugeno.hm.hm.gff> listFxn = fxn("timer");
        if (listFxn == null || listFxn.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.hm.hm.gff gffVar : listFxn) {
            if (gffVar != null) {
                gffVar.fxn(this);
                gffVar.fxn(new Object[0]);
            }
        }
    }

    public void fxn(rlu rluVar) {
        this.rb = rluVar;
    }

    public void fxn() {
        List<com.bytedance.adsdk.ugeno.hm.hm.gff> listFxn = fxn("shake");
        if (listFxn == null || listFxn.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.hm.hm.gff gffVar : listFxn) {
            if (gffVar != null) {
                gffVar.fxn(this);
                gffVar.fxn(new Object[0]);
            }
        }
    }

    public com.bytedance.adsdk.ugeno.hm.hm.gff kg(String str) {
        Map<String, com.bytedance.adsdk.ugeno.hm.hm.gff> map;
        if (this.fxn == null || TextUtils.isEmpty(str) || (map = this.fxn.kg) == null) {
            return null;
        }
        return map.get(str);
    }

    public boolean fxn(MotionEvent motionEvent) {
        List<com.bytedance.adsdk.ugeno.hm.hm.gff> listFxn = fxn("touchStart");
        if (listFxn != null && !listFxn.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.hm.hm.gff gffVar : listFxn) {
                if (gffVar instanceof com.bytedance.adsdk.ugeno.hm.hm.mvp) {
                    gffVar.fxn(this);
                    gffVar.fxn(motionEvent);
                }
            }
        }
        List<com.bytedance.adsdk.ugeno.hm.hm.gff> listFxn2 = fxn("touchEnd");
        List<com.bytedance.adsdk.ugeno.hm.hm.gff> listFxn3 = fxn("tap");
        List<com.bytedance.adsdk.ugeno.hm.hm.gff> listFxn4 = fxn("slide");
        if (listFxn != null && !listFxn.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.hm.hm.gff gffVar2 : listFxn2) {
                if (gffVar2 instanceof com.bytedance.adsdk.ugeno.hm.hm.dgx) {
                    gffVar2.fxn(this);
                    this.f19928sg = gffVar2.fxn(motionEvent);
                }
            }
        }
        if ((listFxn3 != null && !listFxn3.isEmpty()) || (listFxn4 != null && !listFxn4.isEmpty())) {
            if (this.f19928sg && motionEvent.getAction() == 1) {
                return true;
            }
            if (listFxn3 != null && !listFxn3.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.hm.hm.gff gffVar3 : listFxn3) {
                    if (gffVar3 instanceof com.bytedance.adsdk.ugeno.hm.hm.jq) {
                        ((com.bytedance.adsdk.ugeno.hm.hm.jq) gffVar3).fxn(this.rb);
                        gffVar3.fxn(this);
                        this.bh = gffVar3.fxn(motionEvent);
                    }
                }
            }
            if (this.bh) {
                return true;
            }
            if (listFxn4 != null && !listFxn4.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.hm.hm.gff gffVar4 : listFxn4) {
                    if (gffVar4 instanceof com.bytedance.adsdk.ugeno.hm.hm.rb) {
                        gffVar4.fxn(this);
                        return gffVar4.fxn(motionEvent);
                    }
                }
            }
            return this.bh;
        }
        return this.f19928sg;
    }

    private void fxn(String str, List<bh.fxn> list) {
        com.bytedance.adsdk.ugeno.hm.kg.fxn fxnVarFxn;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (bh.fxn fxnVar : list) {
            if (fxnVar != null && (fxnVarFxn = fxn.C0137fxn.fxn(this.gff, str, fxnVar)) != null) {
                fxnVarFxn.fxn();
                fxnVarFxn.kg();
            }
        }
    }

    public List<com.bytedance.adsdk.ugeno.hm.hm.gff> fxn(String str) {
        Map<String, List<com.bytedance.adsdk.ugeno.hm.hm.gff>> map = this.kg;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.kg.get(str);
    }

    public void fxn(String str, Object... objArr) {
        com.bytedance.adsdk.ugeno.hm.hm.gff gffVarKg = kg(str);
        if (gffVarKg != null) {
            gffVarKg.fxn(this);
            gffVarKg.fxn(objArr);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.hm.dgx
    public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, List<bh.fxn> list) {
        com.bytedance.adsdk.ugeno.core.rb rbVar = this.hm;
        if (rbVar != null) {
            rbVar.fxn(gffVar, str, list);
        }
        fxn(str, list);
    }

    public static jq fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str) {
        com.bytedance.adsdk.ugeno.hm.hm.gff gffVarFxn;
        if (gffVar != null && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() <= 0) {
                    return null;
                }
                fxn fxnVar = new fxn(new HashMap(), new HashMap());
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && (gffVarFxn = gff.fxn.fxn(gffVar.dgx().getContext(), gffVar, jSONObjectOptJSONObject, gffVar.mvp())) != null) {
                        if (fxnVar.fxn.containsKey(gffVarFxn.hm())) {
                            List<com.bytedance.adsdk.ugeno.hm.hm.gff> list = fxnVar.fxn.get(gffVarFxn.hm());
                            if (list == null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(gffVarFxn);
                                fxnVar.fxn.put(gffVarFxn.hm(), arrayList);
                            } else {
                                list.add(gffVarFxn);
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(gffVarFxn);
                            fxnVar.fxn.put(gffVarFxn.hm(), arrayList2);
                        }
                        fxnVar.kg.put(gffVarFxn.rb(), gffVarFxn);
                    }
                }
                return new jq(gffVar, fxnVar);
            } catch (JSONException unused) {
            }
        }
        return null;
    }
}
