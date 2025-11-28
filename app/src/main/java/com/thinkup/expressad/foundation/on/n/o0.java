package com.thinkup.expressad.foundation.on.n;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class o0 extends m {
    public static final String m = "thinkup_template/other";
    private static final String m0 = "thinkup_template/res/img";
    private static final String mm = "thinkup_template/res/xml";
    private static final String mn = "thinkup_template/thinkup/config";
    private static final String mo = "thinkup_template/crashinfo";
    private static final String n = "thinkup_template/";
    private static final String n0 = "thinkup_template/res/res";
    private static final String no = "thinkup_template/res/html";
    private static final String o0 = "thinkup_template/res/Movies";
    private static final String om = "thinkup_template/res/.TU_VC";
    private static final String on = "thinkup_template/res/.thinkup700";
    private static final String oo = "thinkup_template/res";

    public o0(String str) {
        super(str);
    }

    @Override // com.thinkup.expressad.foundation.on.n.m
    public final List<o> m() {
        ArrayList arrayList = new ArrayList();
        m.o(arrayList, n.THINKUP_RES_MANAGER_DIR, oo);
        m.o(arrayList, n.AD_MOVIES, o0).o(n.THINKUP_VC, om);
        o oVarO = m.o(arrayList, n.AD_THINKUP_700, on);
        oVarO.o(n.THINKUP_700_IMG, m0);
        oVarO.o(n.THINKUP_700_XML, mm);
        oVarO.o(n.THINKUP_700_CONFIG, mn);
        oVarO.o(n.THINKUP_700_RES, n0);
        oVarO.o(n.THINKUP_700_HTML, no);
        n nVar = n.THINKUP_OTHER;
        m.o(arrayList, nVar, m);
        m.o(arrayList, n.THINKUP_CRASH_INFO, mo);
        m.o(arrayList, nVar, m);
        return arrayList;
    }
}
