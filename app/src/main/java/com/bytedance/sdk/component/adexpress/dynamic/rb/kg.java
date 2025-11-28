package com.bytedance.sdk.component.adexpress.dynamic.rb;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.kg.rlu;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class kg {
    private int bh;
    private rlu jq;
    private double rb;

    /* renamed from: sg, reason: collision with root package name */
    private double f19976sg;
    private String tw;
    public Map<String, gff> fxn = new HashMap();
    public Map<String, gff> kg = new HashMap();
    public Map<String, gff> gff = new HashMap();
    private double hm = Math.random();

    public static class fxn implements Cloneable {
        float fxn;
        float gff;
        boolean kg;

        public Object clone() {
            try {
                return (fxn) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }
    }

    public static class gff {
        float fxn;
        float kg;

        public gff() {
        }

        public String toString() {
            return "UnitSize{width=" + this.fxn + ", height=" + this.kg + AbstractJsonLexerKt.END_OBJ;
        }

        public gff(float f, float f2) {
            this.fxn = f;
            this.kg = f2;
        }
    }

    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.rb.kg$kg, reason: collision with other inner class name */
    public static class C0152kg {
        float fxn;
        int gff;
        double hm;
        int kg;
        float rb;

        public static JSONObject fxn(C0152kg c0152kg) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("fontSize", c0152kg.fxn);
                jSONObject.put("letterSpacing", c0152kg.kg);
                jSONObject.put("lineHeight", c0152kg.hm);
                jSONObject.put("maxWidth", c0152kg.rb);
                jSONObject.put("fontWeight", c0152kg.gff);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    public kg(double d, int i, double d2, String str, rlu rluVar) {
        this.rb = d;
        this.bh = i;
        this.f19976sg = d2;
        this.tw = str;
        this.jq = rluVar;
    }

    private gff bh(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar, float f, float f2) {
        new gff();
        com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVarRb = twVar.hie().rb();
        twVar.hie().gff();
        bhVarRb.fqt();
        float fJe = bhVarRb.je();
        int iKwc = bhVarRb.kwc();
        double dFsb = bhVarRb.fsb();
        int iFe = bhVarRb.fe();
        boolean zKee = bhVarRb.kee();
        boolean zLn = bhVarRb.ln();
        int iPs = bhVarRb.ps();
        C0152kg c0152kg = new C0152kg();
        c0152kg.fxn = fJe;
        c0152kg.kg = iKwc;
        c0152kg.gff = iFe;
        c0152kg.hm = dFsb;
        c0152kg.rb = f;
        return fxn(twVar.hie().gff(), c0152kg, zKee, zLn, iPs, twVar);
    }

    private gff rb(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar, float f, float f2) {
        String str = twVar.gff() + "_" + f + "_" + f2;
        if (this.gff.containsKey(str)) {
            return this.gff.get(str);
        }
        gff gffVarBh = bh(twVar, f, f2);
        this.gff.put(str, gffVarBh);
        return gffVarBh;
    }

    public gff fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar, float f, float f2) {
        float f3;
        if (TextUtils.isEmpty(twVar.hie().gff()) && twVar.hie().rb().vts() == null) {
            return new gff(0.0f, 0.0f);
        }
        if (TextUtils.equals(twVar.hie().kg(), "creative-playable-bait")) {
            return new gff(0.0f, 0.0f);
        }
        float fTw = twVar.tw();
        float fJq = twVar.jq();
        com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVarRb = twVar.hie().rb();
        String strZn = bhVarRb.zn();
        String strMve = bhVarRb.mve();
        float fRlu = twVar.rlu();
        float fZu = twVar.zu();
        float fCkl = twVar.ckl();
        float fXdg = twVar.xdg();
        if (TextUtils.equals(strZn, "fixed")) {
            f = Math.min(fTw, f);
            if (TextUtils.equals(strMve, "auto")) {
                f3 = kg(twVar, f - fCkl, f2 - fXdg).kg;
                fJq = f3 + fXdg;
            }
        } else if (TextUtils.equals(strZn, "auto")) {
            gff gffVarKg = kg(twVar, f - fCkl, f2 - fXdg);
            f = gffVarKg.fxn + fCkl;
            if (TextUtils.equals(strMve, "auto")) {
                f3 = gffVarKg.kg;
                fJq = f3 + fXdg;
            }
        } else if (!TextUtils.equals(strZn, "flex")) {
            f = fTw;
        } else if (TextUtils.equals(strMve, "auto")) {
            f3 = kg(twVar, f - fCkl, f2 - fXdg).kg;
            fJq = f3 + fXdg;
        }
        if (TextUtils.equals(strMve, TextureRenderKeys.KEY_IS_SCALE)) {
            float fRound = Math.round((f - fRlu) / fJq) + fZu;
            if (fRound > f2) {
                f = Math.round((f2 - fZu) * fJq) + fRlu;
            } else {
                f2 = fRound;
            }
        } else if (TextUtils.equals(strMve, "fixed")) {
            f2 = Math.min(fJq + fZu, f2);
        } else if (!TextUtils.equals(strMve, "flex")) {
            f2 = fJq;
        }
        gff gffVar = new gff();
        gffVar.fxn = f;
        gffVar.kg = f2;
        return gffVar;
    }

    public gff gff(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar, float f, float f2) {
        if (twVar == null) {
            return null;
        }
        gff gffVarFxn = fxn(twVar);
        if (gffVarFxn != null && (gffVarFxn.fxn != 0.0f || gffVarFxn.kg != 0.0f)) {
            return gffVarFxn;
        }
        gff gffVarHm = hm(twVar, f, f2);
        fxn(twVar, gffVarHm);
        return gffVarHm;
    }

    public gff hm(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar, float f, float f2) {
        float fMin;
        float f3;
        float f4;
        gff gffVar = new gff();
        float f5 = 0.0f;
        if (f2 <= 0.0f || f <= 0.0f) {
            gffVar.fxn = 0.0f;
            gffVar.kg = 0.0f;
            return gffVar;
        }
        if (twVar.je()) {
            return fxn(twVar, f, f2);
        }
        float fTw = twVar.tw();
        float fJq = twVar.jq();
        float fCkl = twVar.ckl();
        float fXdg = twVar.xdg();
        com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVarRb = twVar.hie().rb();
        String strZn = bhVarRb.zn();
        String strMve = bhVarRb.mve();
        float fMin2 = ((TextUtils.equals(strZn, "flex") || TextUtils.equals(strZn, "auto")) ? f : Math.min(fTw, f)) - fCkl;
        if (TextUtils.equals(strMve, TextureRenderKeys.KEY_IS_SCALE)) {
            fMin = Math.round(fMin2 / fJq) + fXdg;
            if (fMin > f2) {
                fMin2 = Math.round((f2 - fXdg) * fJq);
            }
        } else {
            fMin = (TextUtils.equals(strMve, "auto") || TextUtils.equals(strMve, "flex")) ? f2 : Math.min(fJq, f2);
        }
        float f6 = fMin - fXdg;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw>> listRmu = twVar.rmu();
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        for (List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list : listRmu) {
            float f7 = f5;
            float f8 = fCkl;
            gff gffVarKg = kg(list, fMin2, f6);
            if (kg(list)) {
                f4 = f7 + 1.0f;
            } else {
                fMax = Math.max(fMax, gffVarKg.fxn);
                f4 = f7;
            }
            float f9 = f4;
            float f10 = fMin2;
            fMax2 = twVar.hie().kg().equals("carousel") ? Math.max(twVar.jq(), gffVarKg.kg) : fMax2 + gffVarKg.kg;
            fCkl = f8;
            f5 = f9;
            fMin2 = f10;
        }
        float f11 = f5;
        float f12 = fMin2;
        float f13 = fCkl;
        if (!TextUtils.equals(strZn, "auto")) {
            f3 = f12;
        } else if (f11 == listRmu.size()) {
            f3 = f;
        } else {
            for (List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list2 : listRmu) {
                gff(list2);
                kg(list2, fMax, f6);
            }
            f3 = fMax;
        }
        if (TextUtils.equals(strMve, "auto")) {
            if (fMax2 <= f2) {
                f6 = fMax2;
            } else {
                fxn(listRmu, f3, f6);
            }
        } else if ((TextUtils.equals(strMve, "fixed") || TextUtils.equals(strMve, "flex")) && f6 < fMax2) {
            fxn(listRmu, f3, f6);
        }
        gffVar.fxn = Math.min(f3 + f13, f);
        gffVar.kg = Math.min(f6 + fXdg, f2);
        return gffVar;
    }

    public gff kg(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar, float f, float f2) {
        gff gffVar = new gff();
        if (twVar.hie().rb() == null) {
            return gffVar;
        }
        gff gffVarRb = rb(twVar, f, f2);
        float f3 = gffVarRb.fxn;
        float f4 = gffVarRb.kg;
        gffVar.fxn = Math.min(f3, f);
        gffVar.kg = Math.min(f4, f2);
        return gffVar;
    }

    private gff gff(List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list, float f, float f2) {
        float fMax;
        hm(list);
        gff gffVar = new gff();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar : list) {
            com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVarRb = twVar.hie().rb();
            if (bhVarRb.kwn() == 1 || bhVarRb.kwn() == 2) {
                arrayList.add(twVar);
            }
            if (bhVarRb.kwn() != 1 && bhVarRb.kwn() != 2) {
                arrayList2.add(twVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            gff((com.bytedance.sdk.component.adexpress.dynamic.hm.tw) it.next(), f, f2);
        }
        if (arrayList2.size() <= 0) {
            return gffVar;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Float.valueOf(gff(it2.next(), f, f2).fxn));
        }
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        while (true) {
            if (i >= arrayList2.size()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar2 = arrayList2.get(i);
            String strZn = twVar2.hie().rb().zn();
            float fTw = twVar2.tw();
            boolean zEquals = TextUtils.equals(strZn, "flex");
            if (TextUtils.equals(strZn, "auto")) {
                List<List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw>> listRmu = twVar2.rmu();
                if (listRmu == null || listRmu.size() <= 0) {
                    zEquals = false;
                } else {
                    Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw>> it3 = listRmu.iterator();
                    while (it3.hasNext()) {
                        if (kg(it3.next())) {
                            zEquals = true;
                            break;
                        }
                    }
                    zEquals = false;
                }
            }
            fxn fxnVar = new fxn();
            if (!zEquals) {
                fTw = ((Float) arrayList3.get(i)).floatValue();
            }
            fxnVar.fxn = fTw;
            fxnVar.kg = !zEquals;
            if (zEquals) {
                fMax = ((Float) arrayList3.get(i)).floatValue();
            }
            fxnVar.gff = fMax;
            arrayList4.add(fxnVar);
            i++;
        }
        fxn(arrayList4, f, arrayList2);
        List<fxn> listFxn = hie.fxn(f, arrayList4);
        float f3 = 0.0f;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            f3 += listFxn.get(i2).fxn;
            if (((Float) arrayList3.get(i2)).floatValue() != listFxn.get(i2).fxn) {
                hm(arrayList2.get(i2));
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> it4 = arrayList2.iterator();
        int i3 = 0;
        boolean z = false;
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            i3++;
            if (!kg(it4.next())) {
                z = false;
                break;
            }
            if (i3 == arrayList2.size()) {
                z = true;
            }
        }
        fMax = z ? f2 : 0.0f;
        ArrayList arrayList5 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar3 = arrayList2.get(i4);
            gff gffVarGff = gff(twVar3, listFxn.get(i4).fxn, f2);
            if (!kg(twVar3)) {
                fMax = Math.max(fMax, gffVarGff.kg);
            }
            arrayList5.add(gffVarGff);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            arrayList6.add(Float.valueOf(((gff) it5.next()).kg));
        }
        if (!z) {
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar4 = arrayList2.get(i5);
                if (kg(twVar4) && ((Float) arrayList6.get(i5)).floatValue() != fMax) {
                    hm(twVar4);
                    gff(twVar4, listFxn.get(i5).fxn, fMax);
                }
            }
        }
        gffVar.fxn = f3;
        gffVar.kg = fMax;
        return gffVar;
    }

    private boolean kg(List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw>> listRmu;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().hie().rb().zn(), "flex")) {
                return true;
            }
        }
        while (true) {
            boolean z = false;
            for (com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar : list) {
                if (TextUtils.equals(twVar.hie().rb().zn(), "auto") && (listRmu = twVar.rmu()) != null) {
                    int i = 0;
                    for (List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list2 : listRmu) {
                        i++;
                        if (!kg(list2)) {
                            break;
                        }
                        if (i == list2.size()) {
                            z = true;
                        }
                    }
                }
            }
            return z;
        }
    }

    private String rb(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        return twVar.gff();
    }

    private gff kg(List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list, float f, float f2) {
        gff gffVarFxn = fxn(list);
        if (gffVarFxn != null && (gffVarFxn.fxn != 0.0f || gffVarFxn.kg != 0.0f)) {
            return gffVarFxn;
        }
        gff gffVarGff = gff(list, f, f2);
        fxn(list, gffVarGff);
        return gffVarGff;
    }

    private boolean kg(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        if (twVar == null) {
            return false;
        }
        if (TextUtils.equals(twVar.hie().rb().mve(), "flex")) {
            return true;
        }
        return gff(twVar);
    }

    private gff fxn(String str, C0152kg c0152kg, boolean z, boolean z2, int i, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) throws JSONException {
        return dgx.fxn(str, twVar.hie().kg(), C0152kg.fxn(c0152kg).toString(), z, z2, i, twVar, this.rb, this.bh, this.f19976sg, this.tw, this.jq);
    }

    private void fxn(List<List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw>> list, float f, float f2) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw>> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (fxn(it.next(), false)) {
                z = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list2 : list) {
            fxn fxnVar = new fxn();
            boolean zFxn = fxn(list2, !z);
            fxnVar.fxn = zFxn ? 1.0f : kg(list2, f, f2).kg;
            fxnVar.kg = !zFxn;
            arrayList.add(fxnVar);
        }
        List<fxn> listFxn = hie.fxn(f2, arrayList);
        for (int i = 0; i < list.size(); i++) {
            if (((fxn) arrayList.get(i)).fxn != listFxn.get(i).fxn) {
                List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list3 = list.get(i);
                gff(list3);
                kg(list3, f, listFxn.get(i).fxn);
            }
        }
    }

    private void hm(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        this.fxn.remove(rb(twVar));
        List<List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw>> listRmu = twVar.rmu();
        if (listRmu == null || listRmu.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw>> it = listRmu.iterator();
        while (it.hasNext()) {
            gff(it.next());
        }
    }

    private String hm(List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            String strGff = list.get(i).gff();
            if (i < list.size() - 1) {
                sb.append(strGff);
                sb.append("-");
            } else {
                sb.append(strGff);
            }
        }
        return sb.toString();
    }

    private boolean fxn(List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list, boolean z) {
        for (com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar : list) {
            com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVarRb = twVar.hie().rb();
            String strMve = bhVarRb.mve();
            if (TextUtils.equals(strMve, "flex") || (z && ((TextUtils.equals(bhVarRb.zn(), "flex") && TextUtils.equals(bhVarRb.mve(), TextureRenderKeys.KEY_IS_SCALE) && com.bytedance.sdk.component.adexpress.dynamic.hm.rb.fxn.get(twVar.hie().kg()).intValue() == 7) || TextUtils.equals(strMve, "flex")))) {
                return true;
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> it = list.iterator();
        while (it.hasNext()) {
            if (gff(it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean gff(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw>> listRmu;
        if (!twVar.je() && TextUtils.equals(twVar.hie().rb().mve(), "auto") && (listRmu = twVar.rmu()) != null && listRmu.size() > 0) {
            if (listRmu.size() == 1) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> it = listRmu.get(0).iterator();
                while (it.hasNext()) {
                    if (!kg(it.next())) {
                        return false;
                    }
                }
                return true;
            }
            Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw>> it2 = listRmu.iterator();
            while (it2.hasNext()) {
                if (fxn(it2.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void fxn(List<fxn> list, float f, List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list2) {
        float f2 = 0.0f;
        for (fxn fxnVar : list) {
            if (fxnVar.kg) {
                f2 += fxnVar.fxn;
            }
        }
        if (f2 > f) {
            int i = 0;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (list.get(i2).kg && list2.get(i2).iwp()) {
                    i++;
                }
            }
            if (i > 0) {
                float fCeil = (float) (Math.ceil(((f2 - f) / i) * 1000.0f) / 1000.0d);
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    fxn fxnVar2 = list.get(i3);
                    if (fxnVar2.kg && list2.get(i3).iwp()) {
                        fxnVar2.fxn -= fCeil;
                    }
                }
            }
        }
    }

    private void gff(List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.kg.remove(hm(list));
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> it = list.iterator();
        while (it.hasNext()) {
            hm(it.next());
        }
    }

    public void fxn() {
        this.gff.clear();
        this.fxn.clear();
        this.kg.clear();
    }

    public gff fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        return this.fxn.get(rb(twVar));
    }

    public gff fxn(List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list) {
        return this.kg.get(hm(list));
    }

    private void fxn(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar, gff gffVar) {
        this.fxn.put(rb(twVar), gffVar);
    }

    private void fxn(List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> list, gff gffVar) {
        this.kg.put(hm(list), gffVar);
    }
}
