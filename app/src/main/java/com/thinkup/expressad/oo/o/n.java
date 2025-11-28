package com.thinkup.expressad.oo.o;

import android.net.Uri;
import android.text.TextUtils;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.omm;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.om.n0;
import com.thinkup.expressad.foundation.on.om.on.oo;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n implements Serializable {
    public static final int m = 1;
    private static final int m0 = 44993;
    private static final String mm = "install_callback";
    private static final String mn = "event_callback";
    private static final String mo = "UTF-8";
    private static String n = "AppletsModel";
    private static final String n0 = "wx_miniprogram";
    private static final String nm = "1";
    private static final String no = "0";
    public static final int o = 0;
    private volatile o0 nn;
    private final com.thinkup.expressad.foundation.o0.o0 o0;
    private final String om;
    private String on;
    private final String oo;
    private Map<String, String> oon;
    private boolean o00 = false;
    private volatile boolean o0o = false;
    private volatile boolean o0m = false;
    private int o0n = -1;
    private boolean oo0 = false;
    private boolean ooo = false;
    private String oom = "";

    public static final class m extends Exception {
        public m(String str) {
            super(str);
        }
    }

    public n(com.thinkup.expressad.foundation.o0.o0 o0Var, String str, String str2) {
        this.o0 = o0Var;
        this.oo = str;
        this.om = str2;
    }

    private void m(o0 o0Var) {
        this.nn = o0Var;
    }

    private String m0() {
        return this.oom;
    }

    private boolean mm() {
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.o0;
        if (o0Var == null) {
            return false;
        }
        int iMn0 = o0Var.mn0();
        return iMn0 == 8 || iMn0 == 9;
    }

    private boolean mn() {
        return this.o00;
    }

    private void mo() {
        if (this.nn == null) {
            return;
        }
        boolean z = com.thinkup.expressad.m.o;
        try {
            this.nn.n(1, "response or result is null", this.on);
        } catch (Exception unused) {
            boolean z2 = com.thinkup.expressad.m.o;
        }
    }

    private boolean n() {
        return this.o0o;
    }

    private boolean n0() {
        com.thinkup.expressad.foundation.o0.o0 o0Var;
        int iMn0;
        if (!this.oo0) {
            this.oo0 = n("1") && (o0Var = this.o0) != null && ((iMn0 = o0Var.mn0()) == 8 || iMn0 == 9);
        }
        return this.oo0;
    }

    private void o0() {
        this.o0o = false;
    }

    private String om() {
        return this.on;
    }

    private void on() {
        if (this.nn == null) {
            return;
        }
        try {
            this.nn.m();
        } catch (Exception unused) {
            boolean z = com.thinkup.expressad.m.o;
        }
    }

    private boolean oo() {
        return this.o0m;
    }

    private static String m(String str) {
        return oo.o().o + "?" + str;
    }

    private boolean n(String str) {
        try {
            com.thinkup.expressad.foundation.o0.o0 o0Var = this.o0;
            if (o0Var == null) {
                return false;
            }
            String strNmm = o0Var.nmm();
            if (TextUtils.isEmpty(strNmm)) {
                return false;
            }
            return TextUtils.equals(omm.o(strNmm, "wx_miniprogram"), str);
        } catch (Exception unused) {
            boolean z = com.thinkup.expressad.m.o;
            return false;
        }
    }

    private boolean o0(String str) {
        o0.n nVarMm0;
        try {
            com.thinkup.expressad.foundation.o0.o0 o0Var = this.o0;
            if (o0Var != null && (nVarMm0 = o0Var.mm0()) != null && !TextUtils.isEmpty(nVarMm0.oo())) {
                return TextUtils.equals(omm.o(nVarMm0.oo(), "reqwxurl"), str);
            }
            return false;
        } catch (Exception unused) {
            boolean z = com.thinkup.expressad.m.o;
            return false;
        }
    }

    public final void o(o0 o0Var) {
        if (this.o0 == null || TextUtils.isEmpty(this.oo)) {
            return;
        }
        boolean z = com.thinkup.expressad.m.o;
        this.o0o = true;
        this.nn = o0Var;
        if (this.nn != null) {
            try {
                this.nn.m();
            } catch (Exception unused) {
                boolean z2 = com.thinkup.expressad.m.o;
            }
        }
        com.thinkup.expressad.oo.m.o oVar = new com.thinkup.expressad.oo.m.o(o0n.m().on());
        if (this.oon == null) {
            this.oon = o(this.o0);
        }
        if (this.oon == null) {
            return;
        }
        if (this.o00) {
            o(m0, "get wxscheme failed : request times is max");
            return;
        }
        this.o0n = 0;
        oVar.o(1, oo.o().o, new com.thinkup.expressad.foundation.on.om.m0.m(this.oon), new com.thinkup.expressad.foundation.on.om.m((char) 0), new o(this));
    }

    public final void m() {
        this.o0m = false;
        this.o0o = false;
        this.nn = null;
    }

    private void m(boolean z) {
        this.o0o = z;
    }

    public static final class o extends com.thinkup.expressad.oo.n.o {
        private n o;

        public o(n nVar) {
            this.o = nVar;
        }

        @Override // com.thinkup.expressad.oo.n.o, com.thinkup.expressad.foundation.on.om.om, com.thinkup.expressad.foundation.on.om.oo
        public final void o(n0<JSONObject> n0Var) {
            super.o(n0Var);
            n nVar = this.o;
            if (nVar == null) {
                return;
            }
            nVar.o0o = false;
            if (n0Var == null || n0Var.o == null) {
                n.m(this.o);
                return;
            }
            try {
                n.o(this.o, n0Var);
            } catch (m e) {
                this.o.o(-2, e.getMessage());
            }
        }

        @Override // com.thinkup.expressad.oo.n.o, com.thinkup.expressad.foundation.on.om.om, com.thinkup.expressad.foundation.on.om.oo
        public final void o(com.thinkup.expressad.foundation.on.om.o.o oVar) {
            super.o(oVar);
            n nVar = this.o;
            if (nVar == null) {
                return;
            }
            nVar.o0o = false;
            n.o(this.o, oVar);
        }
    }

    public static /* synthetic */ void m(n nVar) {
        if (nVar.nn != null) {
            boolean z = com.thinkup.expressad.m.o;
            try {
                nVar.nn.n(1, "response or result is null", nVar.on);
            } catch (Exception unused) {
                boolean z2 = com.thinkup.expressad.m.o;
            }
        }
    }

    private void o(com.thinkup.expressad.foundation.on.om.o.o oVar) {
        int i;
        String message;
        if (this.nn == null) {
            return;
        }
        if (oVar != null) {
            i = oVar.o;
            message = oVar.getMessage();
            if (i == 10) {
                message = "request timeout";
            }
        } else {
            i = -1;
            message = "unKnown";
        }
        if (com.thinkup.expressad.m.o) {
            String.format("handlerSchemeRequestNetworkError network error by code %s and %s", String.valueOf(i), message);
        }
        try {
            this.nn.n(i, "network error: ".concat(String.valueOf(message)), this.on);
        } catch (Exception unused) {
            boolean z = com.thinkup.expressad.m.o;
        }
    }

    private void o(n0<JSONObject> n0Var) throws m {
        JSONObject jSONObject = n0Var.o;
        if (com.thinkup.expressad.m.o) {
            jSONObject.toString();
        }
        if (jSONObject.has("wx_scheme")) {
            String strOptString = jSONObject.optString("wx_scheme", "");
            if (!TextUtils.isEmpty(strOptString)) {
                this.o0m = true;
                if (this.nn != null) {
                    try {
                        this.oom = strOptString;
                        this.nn.m(strOptString);
                        return;
                    } catch (Exception unused) {
                        boolean z = com.thinkup.expressad.m.o;
                        return;
                    }
                }
                return;
            }
            throw new m("wx_scheme value is null");
        }
        int iOptInt = jSONObject.optInt(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, -1);
        String strOptString2 = jSONObject.optString("error_msg", "");
        if (iOptInt == m0) {
            this.o00 = true;
        }
        o(iOptInt, strOptString2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(int i, String str) {
        if (this.nn == null) {
            return;
        }
        if (com.thinkup.expressad.m.o) {
            String.format("handlerSchemeRequestFailed network error by code %s and %s", String.valueOf(i), str);
        }
        try {
            this.nn.m(i, str, this.on);
        } catch (Exception unused) {
            boolean z = com.thinkup.expressad.m.o;
        }
    }

    private void o(String str) {
        if (this.nn == null) {
            return;
        }
        boolean z = com.thinkup.expressad.m.o;
        try {
            this.oom = str;
            this.nn.m(str);
        } catch (Exception unused) {
            boolean z2 = com.thinkup.expressad.m.o;
        }
    }

    private Map<String, String> o(com.thinkup.expressad.foundation.o0.o0 o0Var) throws UnsupportedEncodingException {
        Uri uri;
        String strEncode;
        String queryParameter;
        String queryParameter2;
        HashMap map = new HashMap();
        if (o0Var != null) {
            try {
                uri = Uri.parse(o0Var.nmm());
            } catch (Exception unused) {
                boolean z = com.thinkup.expressad.m.o;
            }
            if (uri != null && uri.getQueryParameterNames() != null) {
                StringBuilder sb = new StringBuilder();
                Iterator<String> it = uri.getQueryParameterNames().iterator();
                int i = 0;
                while (true) {
                    strEncode = "";
                    if (it.hasNext()) {
                        String next = it.next();
                        if (!TextUtils.isEmpty(next) && !TextUtils.equals(next, "wx_miniprogram")) {
                            try {
                                strEncode = uri.getQueryParameter(next);
                            } catch (Exception unused2) {
                            }
                            if (TextUtils.equals(next, mn) || TextUtils.equals(next, mm)) {
                                try {
                                    strEncode = URLEncoder.encode(strEncode, "UTF-8");
                                } catch (Exception unused3) {
                                    boolean z2 = com.thinkup.expressad.m.o;
                                }
                            }
                            sb.append(next);
                            sb.append("=");
                            sb.append(strEncode);
                            if (i < uri.getQueryParameterNames().size()) {
                                sb.append("&");
                            }
                            i++;
                        }
                    } else {
                        try {
                            break;
                        } catch (Exception unused4) {
                            boolean z3 = com.thinkup.expressad.m.o;
                        }
                    }
                    boolean z4 = com.thinkup.expressad.m.o;
                }
                String queryParameter3 = uri.getQueryParameter("app");
                if (queryParameter3 == null) {
                    queryParameter3 = "";
                }
                map.put("app", queryParameter3);
                try {
                    queryParameter = uri.getQueryParameter("path");
                } catch (Exception unused5) {
                    boolean z5 = com.thinkup.expressad.m.o;
                }
                if (queryParameter == null) {
                    queryParameter = "";
                }
                map.put("path", queryParameter);
                try {
                    queryParameter2 = uri.getQueryParameter("clickid");
                } catch (Exception unused6) {
                    boolean z6 = com.thinkup.expressad.m.o;
                }
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                map.put("clickid", queryParameter2);
                try {
                    String strEncode2 = URLEncoder.encode(sb.toString(), "UTF-8");
                    if (strEncode2 != null) {
                        strEncode = strEncode2;
                    }
                } catch (UnsupportedEncodingException unused7) {
                    boolean z7 = com.thinkup.expressad.m.o;
                }
                map.put("query", strEncode);
                map.put("is_redirect", "0");
                boolean z8 = com.thinkup.expressad.m.o;
                this.on = oo.o().o + "?" + ("app=" + queryParameter3 + "&path=" + queryParameter + "&query=" + strEncode + "&clickid=" + queryParameter2 + "&is_redirect=1");
            }
        }
        return map;
    }

    public final void o(boolean z) {
        this.ooo = z;
    }

    private boolean o(int i) {
        com.thinkup.expressad.foundation.o0.o0 o0Var;
        int iMn0;
        if (!this.oo0) {
            this.oo0 = n("1") && (o0Var = this.o0) != null && ((iMn0 = o0Var.mn0()) == 8 || iMn0 == 9);
        }
        if (!this.oo0) {
            return false;
        }
        if (i != 0) {
            return i == 1;
        }
        return o0("2");
    }

    public final boolean o() {
        com.thinkup.expressad.foundation.o0.o0 o0Var;
        int iMn0;
        if (this.o0o) {
            return false;
        }
        if (!this.oo0) {
            this.oo0 = n("1") && (o0Var = this.o0) != null && ((iMn0 = o0Var.mn0()) == 8 || iMn0 == 9);
        }
        return (!this.oo0 ? false : o0("2")) && this.o0n == -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void o(n nVar, n0 n0Var) throws m {
        JSONObject jSONObject = (JSONObject) n0Var.o;
        if (com.thinkup.expressad.m.o) {
            jSONObject.toString();
        }
        if (jSONObject.has("wx_scheme")) {
            String strOptString = jSONObject.optString("wx_scheme", "");
            if (!TextUtils.isEmpty(strOptString)) {
                nVar.o0m = true;
                if (nVar.nn != null) {
                    try {
                        nVar.oom = strOptString;
                        nVar.nn.m(strOptString);
                        return;
                    } catch (Exception unused) {
                        boolean z = com.thinkup.expressad.m.o;
                        return;
                    }
                }
                return;
            }
            throw new m("wx_scheme value is null");
        }
        int iOptInt = jSONObject.optInt(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, -1);
        String strOptString2 = jSONObject.optString("error_msg", "");
        if (iOptInt == m0) {
            nVar.o00 = true;
        }
        nVar.o(iOptInt, strOptString2);
    }

    public static /* synthetic */ void o(n nVar, com.thinkup.expressad.foundation.on.om.o.o oVar) {
        int i;
        String message;
        if (nVar.nn != null) {
            if (oVar != null) {
                i = oVar.o;
                message = oVar.getMessage();
                if (i == 10) {
                    message = "request timeout";
                }
            } else {
                i = -1;
                message = "unKnown";
            }
            if (com.thinkup.expressad.m.o) {
                String.format("handlerSchemeRequestNetworkError network error by code %s and %s", String.valueOf(i), message);
            }
            try {
                nVar.nn.n(i, "network error: ".concat(String.valueOf(message)), nVar.on);
            } catch (Exception unused) {
                boolean z = com.thinkup.expressad.m.o;
            }
        }
    }
}
