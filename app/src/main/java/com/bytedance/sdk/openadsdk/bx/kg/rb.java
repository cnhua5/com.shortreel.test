package com.bytedance.sdk.openadsdk.bx.kg;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.qhf;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class rb {
    private static final Map<Integer, kg> fxn = new ConcurrentHashMap();

    public static class fxn {
        public int fxn;
        public int kg = -1;

        public fxn(int i) {
            this.fxn = i;
        }
    }

    public static void fxn(View view, jz jzVar, fxn fxnVar) {
        if (view == null || jzVar == null || jzVar.yd()) {
            return;
        }
        boolean zGff = gff(jzVar);
        if (ggo.kg(jzVar) && fxnVar != null) {
            fxnVar.fxn = -1;
        }
        fxn(fxn(view, jzVar, zGff, fxnVar));
    }

    private static boolean gff(jz jzVar) {
        if (jzVar == null) {
            return false;
        }
        String strFxn = qhf.fxn(jzVar);
        return ((!"open_ad".equals(strFxn) && !"fullscreen_interstitial_ad".equals(strFxn) && !"rewarded_video".equals(strFxn)) || ggo.kg(jzVar) || jzVar.fe() == 5 || jzVar.fe() == 33 || !jz.rb(jzVar) || jzVar.zc() == null) ? false : true;
    }

    public static void kg(Integer num) {
        fxn.remove(num);
    }

    public static Integer kg(jz jzVar) {
        return Integer.valueOf((jzVar.etc() + jzVar.gq()).hashCode());
    }

    private static kg fxn(View view, jz jzVar, boolean z, fxn fxnVar) {
        if (view == null || jzVar == null || jzVar.gq() == null) {
            return null;
        }
        Integer numKg = kg(jzVar);
        Map<Integer, kg> map = fxn;
        if (map.containsKey(numKg)) {
            kg kgVar = map.get(numKg);
            if (kgVar != null) {
                kgVar.fxn(view);
            }
            return kgVar;
        }
        kg kgVarFxn = kg.fxn(z, numKg, view, jzVar, fxnVar);
        map.put(numKg, kgVarFxn);
        return kgVarFxn;
    }

    private static void fxn(kg kgVar) {
        if (kgVar == null) {
            return;
        }
        kgVar.fxn();
    }

    public static void fxn(jz jzVar, int i) {
        if (jzVar == null || jzVar.gq() == null) {
            return;
        }
        fxn(fxn.get(kg(jzVar)), i);
    }

    public static void fxn(kg kgVar, int i) {
        if (kgVar == null) {
            return;
        }
        kgVar.fxn(i);
    }

    public static void fxn(jz jzVar) {
        if (jzVar == null || jzVar.gq() == null) {
            return;
        }
        Integer numKg = kg(jzVar);
        Map<Integer, kg> map = fxn;
        kg kgVar = map.get(numKg);
        if (kgVar != null) {
            kgVar.hie();
        }
        kg(numKg);
        if (map.size() <= 0) {
            sg.fxn();
        }
    }

    public static kg fxn(Integer num) {
        return fxn.get(num);
    }
}
