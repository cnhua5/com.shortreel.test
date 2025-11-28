package com.thinkup.basead.m.m;

import android.text.TextUtils;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.webkit.ProxyConfig;
import com.mbridge.msdk.foundation.download.Command;
import com.thinkup.basead.m.m.o;
import com.thinkup.core.basead.ui.web.WebLandPageActivity;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.common.on.nno;
import com.thinkup.core.common.on.o00;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes7.dex */
public class n extends com.thinkup.basead.m.m.o {
    int m0;
    o mm;
    com.thinkup.basead.o0.mm mn;
    boolean mo;
    o0 n0;
    private final int nm;
    private final String no;

    public static class o {
        long m;
        String n;
        long o;

        public final boolean o() {
            return System.currentTimeMillis() - this.o <= this.m;
        }
    }

    public n(o.C0484o c0484o) {
        super(c0484o);
        this.no = n.class.getSimpleName();
        this.nm = 10;
        this.mn = null;
        ooo oooVar = this.n;
        if (oooVar != null) {
            this.m0 = oooVar.moo();
            oom oomVar = this.o0;
            if (oomVar != null) {
                ooo oooVar2 = this.n;
                oon oonVar = oomVar.nn;
                boolean z = false;
                if (!(oooVar2 instanceof o00) ? !(!(oooVar2 instanceof n0o) || ((n0o) oooVar2).o0() != 1) : !(!(oonVar instanceof nno) || ((nno) oonVar).m() != 1)) {
                    z = true;
                }
                this.mo = z;
            }
        }
    }

    private String m(String str, com.thinkup.basead.o0.oo ooVar) throws Throwable {
        String strOo;
        com.thinkup.basead.o0.oo ooVarO;
        if (com.thinkup.basead.m.oo.n(this.n) && TextUtils.isEmpty(ooVar.o) && (ooVarO = com.thinkup.basead.om.oo.o.o.o(this.o0, this.n, str)) != null) {
            ooVar.o = ooVarO.o;
            ooVar.n = ooVarO.n;
        }
        o oVar = this.mm;
        if (oVar == null || !oVar.o()) {
            strOo = oo(ooVar.o);
            if (!TextUtils.isEmpty(strOo)) {
                this.mm = om(strOo);
            }
        } else {
            strOo = this.mm.n;
        }
        ooVar.m = strOo;
        o(ooVar);
        if (TextUtils.isEmpty(strOo)) {
            return ooVar.o;
        }
        this.mn.n0 = true;
        return strOo;
    }

    private nm n(String str, oo ooVar) {
        m mVar = this.om;
        if (mVar != null && !mVar.o(str, this.on)) {
            com.thinkup.core.basead.m.o oVar = new com.thinkup.core.basead.m.o();
            oVar.n = this.n;
            oVar.m0 = this.o0;
            oVar.om = str;
            oVar.on = this.on;
            oVar.mn = (ooVar == oo.HANDLE_SUCCESS_WITH_WEB_CLICK || ooVar == oo.HANDLE_DEEPLINK_REFUSE) ? false : true;
            WebLandPageActivity.o(this.m, oVar);
        }
        return nm.o(true, "ClickUrlClickAction execute success with INNER_BROWSER_TYPE");
    }

    private synchronized o om(String str) {
        o oVar;
        oVar = new o();
        oVar.n = str;
        oVar.m = this.o0.nn.n0m();
        oVar.o = System.currentTimeMillis();
        return oVar;
    }

    private String oo(String str) throws Throwable {
        String str2;
        boolean z = false;
        String headerField = str;
        for (int i = 0; i < 10; i++) {
            HttpURLConnection httpURLConnection = null;
            try {
                try {
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(headerField).openConnection();
                    try {
                        try {
                            httpURLConnection2.setRequestMethod(ShareTarget.METHOD_GET);
                            httpURLConnection2.setInstanceFollowRedirects(false);
                            oon oonVar = this.o0.nn;
                            if (oonVar != null && com.thinkup.basead.m.m.o(9, oonVar)) {
                                String strM0 = com.thinkup.core.common.ooo.no.m0();
                                if (!TextUtils.isEmpty(strM0)) {
                                    httpURLConnection2.addRequestProperty(Command.HTTP_HEADER_USER_AGENT, strM0);
                                }
                            }
                            httpURLConnection2.setConnectTimeout(30000);
                            httpURLConnection2.connect();
                            int responseCode = httpURLConnection2.getResponseCode();
                            if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                                headerField = httpURLConnection2.getHeaderField("Location");
                                if (!com.thinkup.core.basead.o.n.n(headerField) && !headerField.contains(".apk") && headerField.startsWith(ProxyConfig.MATCH_HTTP)) {
                                    httpURLConnection2.disconnect();
                                    httpURLConnection2.disconnect();
                                }
                                z = true;
                            }
                            String str3 = headerField;
                            if (z || responseCode == 200) {
                                httpURLConnection2.disconnect();
                                return str3;
                            }
                            try {
                                com.thinkup.core.common.oo0.oo.o(this.o0, this.n, str, str3, String.valueOf(responseCode), "");
                                httpURLConnection2.disconnect();
                                return "";
                            } catch (Exception e) {
                                e = e;
                                httpURLConnection = httpURLConnection2;
                                str2 = str3;
                                com.thinkup.core.common.oo0.oo.o(this.o0, this.n, str, str2, "", e.getMessage());
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                return "";
                            }
                        } catch (Throwable th) {
                            th = th;
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str2 = headerField;
                        httpURLConnection = httpURLConnection2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
                str2 = headerField;
            }
        }
        return "";
    }

    public final void o(o0 o0Var) {
        this.n0 = o0Var;
    }

    public final String o0() {
        String strOo;
        com.thinkup.basead.o0.oo ooVarO;
        m mVar = this.om;
        if (mVar != null) {
            mVar.m();
            this.om.o();
        }
        mn mnVar = this.oo;
        if (mnVar != null) {
            this.mn = mnVar.o();
        }
        String strM00 = "";
        String strM0m = this.n.m0m() != null ? this.n.m0m() : "";
        String str = this.o0.o0;
        if (str == null) {
            str = "";
        }
        String strO = com.thinkup.basead.m.mm.o(strM0m.replaceAll("\\{req_id\\}", str), this.mn, System.currentTimeMillis(), this.n, true);
        com.thinkup.basead.o0.oo ooVar = (com.thinkup.basead.m.oo.n(this.n) && this.n.moo() == 4) ? new com.thinkup.basead.o0.oo("", "", "") : new com.thinkup.basead.o0.oo(strO, "", "");
        o(ooVar);
        int iMoo = this.n.moo();
        if (iMoo != 1) {
            if (iMoo == 2 || iMoo == 3) {
                if (com.thinkup.basead.m.oo.n(this.n) && !TextUtils.isEmpty(this.n.m0o())) {
                    strM00 = oo(strO);
                    String strO2 = com.thinkup.basead.om.oo.o.o.o(strM00);
                    ooVar.m = strM00;
                    ooVar.n = strO2;
                    o(ooVar);
                }
                return TextUtils.isEmpty(strM00) ? ooVar.o : strM00;
            }
            if (iMoo == 4) {
                if (com.thinkup.basead.m.oo.n(this.n) && TextUtils.isEmpty(ooVar.o) && (ooVarO = com.thinkup.basead.om.oo.o.o.o(this.o0, this.n, strO)) != null) {
                    ooVar.o = ooVarO.o;
                    ooVar.n = ooVarO.n;
                }
                o oVar = this.mm;
                if (oVar == null || !oVar.o()) {
                    strOo = oo(ooVar.o);
                    if (!TextUtils.isEmpty(strOo)) {
                        this.mm = om(strOo);
                    }
                } else {
                    strOo = this.mm.n;
                }
                ooVar.m = strOo;
                o(ooVar);
                if (TextUtils.isEmpty(strOo)) {
                    return ooVar.o;
                }
                this.mn.n0 = true;
                return strOo;
            }
        } else {
            if (!strO.startsWith(ProxyConfig.MATCH_HTTP)) {
                return strO;
            }
            o oVar2 = this.mm;
            boolean z = oVar2 != null && oVar2.o();
            if (this.mo) {
                strM00 = this.n.m00();
                if (z) {
                    strM00 = this.mm.n;
                }
            }
            if (!z) {
                String strOo2 = oo(strO);
                if (TextUtils.isEmpty(strM00)) {
                    strM00 = strOo2;
                }
                if (!TextUtils.isEmpty(strOo2)) {
                    this.mm = om(strOo2);
                }
            } else if (TextUtils.isEmpty(strM00)) {
                strM00 = this.mm.n;
            }
            if (!TextUtils.isEmpty(strM00)) {
                return strM00;
            }
        }
        return ooVar.o;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01b2  */
    @Override // com.thinkup.basead.m.m.o, com.thinkup.basead.m.m.no
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.basead.m.m.nm o(java.lang.String r12, com.thinkup.basead.m.m.oo r13) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.m.m.n.o(java.lang.String, com.thinkup.basead.m.m.oo):com.thinkup.basead.m.m.nm");
    }

    private nm n(String str) {
        return o0(str);
    }

    private nm m(String str, oo ooVar) {
        String str2;
        String str3;
        int iMoo = this.n.moo();
        boolean z = false;
        if (iMoo != 1) {
            if (iMoo == 2) {
                str2 = str;
                if (ooVar != oo.HANDLE_SUCCESS_WITH_WEB_CLICK) {
                    com.thinkup.core.basead.o.n.m(str2);
                    return nm.o(true, "ClickUrlClickAction execute success with BROWSER_TYPE");
                }
            } else {
                if (iMoo != 3) {
                    if (iMoo != 4) {
                        if (iMoo != 6) {
                            return o0(str);
                        }
                        return o0(str);
                    }
                    com.thinkup.basead.o0.mm mmVar = this.mn;
                    if (mmVar != null && mmVar.n0) {
                        if (!TextUtils.isEmpty(str)) {
                            str3 = str;
                            if (!com.thinkup.basead.m.m.o(this.m, this.o0, this.n, m(), str3, new com.thinkup.basead.m.mo())) {
                            }
                        } else {
                            com.thinkup.core.basead.o.n.m(str);
                        }
                        return nm.o(true, "ClickUrlClickAction execute success with APK_TYPE");
                    }
                    str3 = str;
                    com.thinkup.core.basead.o.n.m(str3);
                    return nm.o(true, "ClickUrlClickAction execute success with APK_TYPE");
                }
                str2 = str;
            }
            m mVar = this.om;
            if (mVar != null && !mVar.o(str2, this.on)) {
                com.thinkup.core.basead.m.o oVar = new com.thinkup.core.basead.m.o();
                oVar.n = this.n;
                oVar.m0 = this.o0;
                oVar.om = str2;
                oVar.on = this.on;
                if (ooVar != oo.HANDLE_SUCCESS_WITH_WEB_CLICK && ooVar != oo.HANDLE_DEEPLINK_REFUSE) {
                    z = true;
                }
                oVar.mn = z;
                WebLandPageActivity.o(this.m, oVar);
            }
            return nm.o(true, "ClickUrlClickAction execute success with INNER_BROWSER_TYPE");
        }
        nm nmVarO = nm.o(true, "ClickUrlClickAction execute success with MARKET_TYPE");
        if (str != null && !str.startsWith(ProxyConfig.MATCH_HTTP)) {
            z = true;
        }
        if (!com.thinkup.core.basead.o.n.o(this.m, str, this.n, this.o0) && !z) {
            if (this.o0.nn.ooo() == 2) {
                com.thinkup.core.basead.m.o oVar2 = new com.thinkup.core.basead.m.o();
                oVar2.n = this.n;
                oVar2.m0 = this.o0;
                oVar2.om = str;
                oVar2.on = this.on;
                WebLandPageActivity.o(this.m, oVar2);
                return nmVarO;
            }
            com.thinkup.core.basead.o.n.m(str);
        }
        return nmVarO;
    }

    private nm m(String str) {
        String str2;
        com.thinkup.basead.o0.mm mmVar = this.mn;
        if (mmVar != null && mmVar.n0) {
            if (!TextUtils.isEmpty(str)) {
                str2 = str;
                if (!com.thinkup.basead.m.m.o(this.m, this.o0, this.n, m(), str2, new com.thinkup.basead.m.mo())) {
                }
            } else {
                com.thinkup.core.basead.o.n.m(str);
            }
            return nm.o(true, "ClickUrlClickAction execute success with APK_TYPE");
        }
        str2 = str;
        com.thinkup.core.basead.o.n.m(str2);
        return nm.o(true, "ClickUrlClickAction execute success with APK_TYPE");
    }

    private nm o0(String str) {
        if (this.o0.nn.ooo() == 2) {
            com.thinkup.core.basead.m.o oVar = new com.thinkup.core.basead.m.o();
            oVar.n = this.n;
            oVar.m0 = this.o0;
            oVar.om = str;
            oVar.on = this.on;
            WebLandPageActivity.o(this.m, oVar);
        } else {
            com.thinkup.core.basead.o.n.m(str);
        }
        return nm.o(true, "ClickUrlClickAction execute success with DEFAULT");
    }

    private String o(String str, com.thinkup.basead.o0.oo ooVar) throws Throwable {
        String strOo;
        if (com.thinkup.basead.m.oo.n(this.n) && !TextUtils.isEmpty(this.n.m0o())) {
            strOo = oo(str);
            String strO = com.thinkup.basead.om.oo.o.o.o(strOo);
            ooVar.m = strOo;
            ooVar.n = strO;
            o(ooVar);
        } else {
            strOo = "";
        }
        return TextUtils.isEmpty(strOo) ? ooVar.o : strOo;
    }

    private nm o(String str) {
        nm nmVarO = nm.o(true, "ClickUrlClickAction execute success with MARKET_TYPE");
        boolean z = (str == null || str.startsWith(ProxyConfig.MATCH_HTTP)) ? false : true;
        if (!com.thinkup.core.basead.o.n.o(this.m, str, this.n, this.o0) && !z) {
            if (this.o0.nn.ooo() == 2) {
                com.thinkup.core.basead.m.o oVar = new com.thinkup.core.basead.m.o();
                oVar.n = this.n;
                oVar.m0 = this.o0;
                oVar.om = str;
                oVar.on = this.on;
                WebLandPageActivity.o(this.m, oVar);
                return nmVarO;
            }
            com.thinkup.core.basead.o.n.m(str);
        }
        return nmVarO;
    }

    private void o(com.thinkup.basead.o0.oo ooVar) {
        com.thinkup.basead.m.o0.o().o(this.n.m(), this.n.oom(), ooVar);
    }
}
