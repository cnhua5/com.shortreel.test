package com.thinkup.expressad.video.dynview.mm;

import android.content.Context;
import android.view.View;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.video.dynview.n;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class n {
    private static final String m = "template_";
    private static final String o = "ViewOptionWrapper";

    public static com.thinkup.expressad.video.dynview.n m(View view, o0 o0Var) {
        if (o0Var == null) {
            return null;
        }
        try {
            com.thinkup.expressad.videocommon.oo.o0 o0VarO = com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), o0Var.mom(), false);
            int iM0 = o0VarO != null ? o0VarO.m0() : 0;
            ArrayList arrayList = new ArrayList();
            arrayList.add(o0Var);
            return new n.o().o(com.thinkup.expressad.video.dynview.o.o.m0).o(3).o(arrayList).o(view.getContext()).o(view).n(iM0).m(nm.n(view.getContext())).o();
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    public static com.thinkup.expressad.video.dynview.n o(Context context, List<o0> list) {
        int iN;
        int iO0mo;
        if (list == null) {
            return null;
        }
        try {
            float fOm = oom.om(o0n.m().on());
            float fOo = oom.oo(o0n.m().on());
            ArrayList arrayList = new ArrayList();
            int iMn = 0;
            if (list.size() <= 0 || list.get(0) == null) {
                iN = 1;
                iO0mo = 0;
            } else {
                o0 o0Var = list.get(0);
                iN = (o0Var == null || o0Var.mm0() == null) ? 1 : o0Var.mm0().n();
                iO0mo = list.get(0).o0mo();
                list.get(0).o0on();
                iMn = list.get(0).mn();
            }
            String str = com.thinkup.expressad.video.dynview.o.o.mm;
            if (iN != 1) {
                if (iN == 2) {
                    str = com.thinkup.expressad.video.dynview.o.o.mo;
                } else if (com.thinkup.expressad.video.dynview.mo.n.o(context)) {
                    str = com.thinkup.expressad.video.dynview.o.o.mo;
                    iN = 2;
                } else {
                    iN = 1;
                }
            }
            return new n.o().o(context).o(str).o(1).o(fOo).m(fOm).o(list).m(iN).m(arrayList).oo(iMn).o0(iO0mo).o();
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    public static com.thinkup.expressad.video.dynview.n m(Context context, List<o0> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    float fOm = oom.om(o0n.m().on());
                    float fOo = oom.oo(o0n.m().on());
                    ArrayList arrayList = new ArrayList();
                    int iMn = list.get(0).mn();
                    int iO0mo = list.get(0).o0mo();
                    list.get(0).o0on();
                    int iN = nm.n(context);
                    return new n.o().o(iN == 1 ? com.thinkup.expressad.video.dynview.o.o.mn : com.thinkup.expressad.video.dynview.o.o.n0).o(5).o(context).o(fOo).m(fOm).o(list).m(iN).m(arrayList).oo(iMn).o0(iO0mo).o();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return null;
    }

    public static com.thinkup.expressad.video.dynview.n o(View view, o0 o0Var) {
        int iM;
        String strConcat;
        if (o0Var == null) {
            return null;
        }
        try {
            String strOo = "";
            ArrayList arrayList = new ArrayList();
            String strMom = o0Var.mom();
            if (o0Var.mm0() != null) {
                iM = o0Var.mm0().m();
                strOo = o0Var.mm0().oo();
            } else {
                iM = 0;
            }
            int iO = oom.o(strOo, "ia_tp", -5);
            String str = "thinkup_reward_layer_floor";
            if (iM == 0 || iM == 102 || iM == 202) {
                strConcat = "thinkup_reward_layer_floor";
            } else {
                strConcat = "thinkup_reward_layer_floor_".concat(String.valueOf(iM));
            }
            if (mn.o(view.getContext(), strConcat, "layout") > 0) {
                str = strConcat;
            }
            boolean zO = com.thinkup.expressad.video.dynview.mo.n.o(strOo);
            String strO = com.thinkup.expressad.video.dynview.mo.n.o(strOo, com.thinkup.expressad.video.dynview.o.o.o00n);
            com.thinkup.expressad.videocommon.oo.o0 o0VarO = com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), strMom, false);
            int iM0 = o0VarO != null ? o0VarO.m0() : 0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(o0Var);
            return new n.o().o(str).o(2).o(arrayList2).o(view.getContext()).o(view).n(iM0).om(iO).m(nm.n(view.getContext())).o0(iM).o(zO).n(strO).m(arrayList).oo(o0Var.mn()).o();
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    public static com.thinkup.expressad.video.dynview.n o(Context context, o0 o0Var, int i, String str) {
        String strConcat;
        if (o0Var == null) {
            return null;
        }
        try {
            long jO0n = o0Var.o0n();
            int iN = nm.n(context);
            int iO = oom.o(o0Var.mo0(), "n_logo", 1);
            if (jO0n == 1302) {
                strConcat = (iN == 1 ? "thinkup_reward_end_card_layout_portrait_" : "thinkup_reward_end_card_layout_landscape_").concat(String.valueOf(jO0n));
            } else {
                strConcat = iN == 1 ? com.thinkup.expressad.video.dynview.o.o.m : com.thinkup.expressad.video.dynview.o.o.o;
            }
            return new n.o().o(strConcat).o(4).o(context).m(nm.n(context)).m(new ArrayList()).oo(o0Var.mn()).o0(i).m(str).on(iO).o();
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }
}
