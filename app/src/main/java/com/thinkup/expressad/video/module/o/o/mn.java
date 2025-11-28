package com.thinkup.expressad.video.module.o.o;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.foundation.o0.oo0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class mn extends om {
    public static final int n0m = 2;
    private static final String nno = "camp_position";
    public static final int o = 1;
    protected boolean n0n;
    protected com.thinkup.expressad.videocommon.n.n nm0;
    protected String nmm;
    protected com.thinkup.expressad.video.module.o.o nmn;
    protected String nmo;
    protected int nn0;
    protected com.thinkup.expressad.foundation.o0.o0 no0;
    protected boolean nom;
    protected com.thinkup.expressad.videocommon.m.o non;
    protected List<com.thinkup.expressad.foundation.o0.o0> noo;
    private boolean nnm = false;
    private boolean nnn = false;
    private boolean o000 = false;

    public mn(com.thinkup.expressad.foundation.o0.o0 o0Var, com.thinkup.expressad.videocommon.m.o oVar, com.thinkup.expressad.videocommon.n.n nVar, String str, String str2, com.thinkup.expressad.video.module.o.o oVar2, int i, boolean z) {
        this.nom = false;
        this.nmn = new om();
        this.nn0 = 1;
        if (!z && o0Var != null && omo.m(str2) && oVar != null && oVar2 != null) {
            this.no0 = o0Var;
            this.nmm = str;
            this.nmo = str2;
            this.non = oVar;
            this.nm0 = nVar;
            this.nmn = oVar2;
            this.n0n = true;
            this.nn0 = i;
            this.nom = false;
            return;
        }
        if (!z || o0Var == null || !omo.m(str2) || oVar2 == null) {
            return;
        }
        this.no0 = o0Var;
        this.nmm = str;
        this.nmo = str2;
        this.non = oVar;
        this.nm0 = nVar;
        this.nmn = oVar2;
        this.n0n = true;
        this.nn0 = i;
        this.nom = true;
    }

    private static void m0() {
    }

    private static void mm() {
    }

    private void mn() {
        if (!this.n0n || com.thinkup.expressad.foundation.on.o.om.mn == null || TextUtils.isEmpty(this.no0.on00())) {
            return;
        }
        com.thinkup.expressad.foundation.on.o.om.o(this.nmo, this.no0, "reward");
    }

    private static void mo() {
        com.thinkup.expressad.videocommon.m.n.o().o(false);
    }

    private static void n0() {
    }

    private static void nm() {
    }

    private static void no() {
    }

    private static void on() {
    }

    public final void m(int i) {
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.no0;
        if (o0Var != null) {
            String strNnm = o0Var.nnm();
            if (TextUtils.isEmpty(strNnm)) {
                return;
            }
            if (i == 1 || i == 2) {
                if (!strNnm.contains("endscreen_type")) {
                    StringBuilder sb = new StringBuilder(strNnm);
                    if (strNnm.contains("?")) {
                        sb.append("&endscreen_type=");
                        sb.append(i);
                    } else {
                        sb.append("?endscreen_type=");
                        sb.append(i);
                    }
                    strNnm = sb.toString();
                } else if (i == 2) {
                    if (strNnm.contains("endscreen_type=1")) {
                        strNnm = strNnm.replace("endscreen_type=1", "endscreen_type=2");
                    }
                } else if (strNnm.contains("endscreen_type=2")) {
                    strNnm = strNnm.replace("endscreen_type=2", "endscreen_type=1");
                }
                this.no0.o0m(strNnm);
            }
        }
    }

    public final void n() {
        Map<String, Long> map;
        String str;
        try {
            com.thinkup.expressad.foundation.o0.o0 o0Var = this.no0;
            if (o0Var != null && o0Var.mm() && this.nom && !this.no0.n0()) {
                this.nnn = true;
                return;
            }
            if (!this.n0n || TextUtils.isEmpty(this.no0.nnn()) || (map = com.thinkup.expressad.foundation.on.o.om.m0) == null || map.containsKey(this.no0.nnn()) || this.nnn) {
                return;
            }
            com.thinkup.expressad.foundation.on.o.om.m0.put(this.no0.nnn(), Long.valueOf(System.currentTimeMillis()));
            String strNnn = this.no0.nnn();
            if (this.no0.nm() == 1) {
                str = strNnn + "&to=1&cbt=" + this.no0.oo00() + "&tmorl=" + this.nn0;
            } else {
                str = strNnn + "&to=0&cbt=" + this.no0.oo00() + "&tmorl=" + this.nn0;
            }
            String str2 = str;
            if (!this.nom) {
                com.thinkup.expressad.m.o.o(o0n.m().on(), this.no0, this.nmo, str2, true);
            } else if (this.no0.n0()) {
                com.thinkup.expressad.m.o.o(o0n.m().on(), this.no0, this.nmo, str2, false, true, com.thinkup.expressad.m.m.o.mm);
            }
            this.nnn = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.no0 = o0Var;
    }

    public final void o0() {
        String str;
        try {
            if (!this.n0n || this.nnm || TextUtils.isEmpty(this.no0.nno())) {
                return;
            }
            this.nnm = true;
            this.no0.on0();
            String strNno = this.no0.nno();
            if (this.no0.nm() == 1) {
                str = strNno + "&to=1&cbt=" + this.no0.oo00() + "&tmorl=" + this.nn0;
            } else {
                str = strNno + "&to=0&cbt=" + this.no0.oo00() + "&tmorl=" + this.nn0;
            }
            com.thinkup.expressad.m.o.o(o0n.m().on(), this.no0, this.nmo, str, false, true, com.thinkup.expressad.m.m.o.mo);
            com.thinkup.expressad.video.module.m.o.o(o0n.m().on(), this.no0);
            if (!this.n0n || com.thinkup.expressad.foundation.on.o.om.mn == null || TextUtils.isEmpty(this.no0.on00())) {
                return;
            }
            com.thinkup.expressad.foundation.on.o.om.o(this.nmo, this.no0, "reward");
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void om() {
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.no0;
        if (o0Var == null || TextUtils.isEmpty(o0Var.mom()) || this.no0.mon() == null || this.no0.mon().nm() == null) {
            return;
        }
        Context contextOn = o0n.m().on();
        com.thinkup.expressad.foundation.o0.o0 o0Var2 = this.no0;
        com.thinkup.expressad.m.o.o(contextOn, o0Var2, o0Var2.mom(), this.no0.mon().nm(), false);
    }

    public final void oo() {
        com.thinkup.expressad.foundation.o0.o0 o0Var;
        List<String> listO0;
        try {
            if (!this.n0n || this.o000 || (o0Var = this.no0) == null) {
                return;
            }
            this.o000 = true;
            if ((o0Var.mm() && this.nom && !this.no0.n0()) || this.nom || (listO0 = this.no0.o0()) == null || listO0.size() <= 0) {
                return;
            }
            Iterator<String> it = listO0.iterator();
            while (it.hasNext()) {
                com.thinkup.expressad.m.o.o(o0n.m().on(), this.no0, this.nmo, it.next(), true);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void o(List<com.thinkup.expressad.foundation.o0.o0> list) {
        this.noo = list;
    }

    @Override // com.thinkup.expressad.video.module.o.o.om, com.thinkup.expressad.video.module.o.o
    public void o(int i, Object obj) {
        super.o(i, obj);
        this.nmn.o(i, obj);
    }

    public final void o(int i) {
        if (this.no0 != null) {
            if (i == 1 || i == 2) {
                com.thinkup.expressad.video.module.m.o.o(o0n.m().on(), this.no0, i, this.nn0);
            }
        }
    }

    public final void o() {
        if (!this.n0n || this.no0 == null) {
            return;
        }
        o0n.m().on();
        new oo0(oo0.o0o, this.no0.on00(), this.no0.noo(), this.no0.non(), this.nmo, com.thinkup.expressad.foundation.m0.nm.m()).o(this.no0.m0n() ? oo0.oonn : oo0.om00);
    }

    public final void o(int i, String str) {
        if (this.no0 != null) {
            o0n.m().on();
            new oo0(oo0.o0m, this.no0.on00(), this.no0.noo(), this.no0.non(), this.nmo, com.thinkup.expressad.foundation.m0.nm.m(), i, str);
        }
    }

    public final void m() {
        com.thinkup.expressad.videocommon.m.o oVar = this.non;
        if (oVar != null) {
            oVar.m(true);
        }
    }

    public final void o(String str) {
        List<com.thinkup.expressad.foundation.o0.o0> list;
        if (this.no0 == null || (list = this.noo) == null || list.size() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(nno)) {
                this.no0 = this.noo.get(jSONObject.getInt(nno));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
