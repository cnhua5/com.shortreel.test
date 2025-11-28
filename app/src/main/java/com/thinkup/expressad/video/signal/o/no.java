package com.thinkup.expressad.video.signal.o;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.expressad.foundation.m0.om0;
import com.thinkup.expressad.video.module.TUContainerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class no extends om {
    private Activity m;
    private TUContainerView n;

    public no(Activity activity, TUContainerView tUContainerView) {
        this.m = activity;
        this.n = tUContainerView;
    }

    private static com.thinkup.expressad.videocommon.oo.o0 n(String str) {
        if (com.thinkup.expressad.videocommon.oo.n.o() == null) {
            return null;
        }
        return com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), str);
    }

    @Override // com.thinkup.expressad.video.signal.o.om, com.thinkup.expressad.video.signal.mo, com.thinkup.expressad.video.signal.m0, com.thinkup.expressad.video.signal.oo
    public final void handlerPlayableException(String str) {
        TUContainerView tUContainerView;
        super.handlerPlayableException(str);
        try {
            if (this.m == null || TextUtils.isEmpty(str) || (tUContainerView = this.n) == null) {
                return;
            }
            tUContainerView.handlerPlayableException(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.om, com.thinkup.expressad.video.signal.m0
    public final void install(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        super.install(o0Var);
        TUContainerView tUContainerView = this.n;
        if (tUContainerView != null) {
            tUContainerView.install(o0Var);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.om, com.thinkup.expressad.video.signal.mo
    public final void m(String str) {
        super.m(str);
        try {
            if (this.m == null || TextUtils.isEmpty(str)) {
                return;
            }
            if (str.equals("landscape")) {
                this.m.setRequestedOrientation(0);
            } else if (str.equals("portrait")) {
                this.m.setRequestedOrientation(1);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.om, com.thinkup.expressad.video.signal.m0
    public final void notifyCloseBtn(int i) {
        super.notifyCloseBtn(i);
        TUContainerView tUContainerView = this.n;
        if (tUContainerView != null) {
            tUContainerView.notifyCloseBtn(i);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.om, com.thinkup.expressad.video.signal.mo
    public final String o() {
        if (this.n == null) {
            super.o();
        } else {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.n.getCampaign());
                String unitID = this.n.getUnitID();
                String str = com.thinkup.expressad.out.nn.o + ",3.0.1";
                com.thinkup.expressad.videocommon.oo.o0 o0VarO = com.thinkup.expressad.videocommon.oo.n.o() == null ? null : com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), unitID);
                JSONObject jSONObject = new JSONObject();
                if (o0VarO != null) {
                    jSONObject = o0VarO.mn0();
                }
                Objects.toString(this.n.getCampaign());
                return o(arrayList, unitID, str, jSONObject);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return super.o();
    }

    @Override // com.thinkup.expressad.video.signal.o.om, com.thinkup.expressad.video.signal.m0
    public final void orientation(Configuration configuration) {
        super.orientation(configuration);
        try {
            TUContainerView tUContainerView = this.n;
            if (tUContainerView != null) {
                tUContainerView.orientation(configuration);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.om, com.thinkup.expressad.video.signal.m0
    public final void toggleCloseBtn(int i) {
        super.toggleCloseBtn(i);
        TUContainerView tUContainerView = this.n;
        if (tUContainerView != null) {
            tUContainerView.toggleCloseBtn(i);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.om, com.thinkup.expressad.video.signal.m0
    public final void webviewshow() {
        super.webviewshow();
        try {
            TUContainerView tUContainerView = this.n;
            if (tUContainerView != null) {
                tUContainerView.webviewshow();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.om, com.thinkup.expressad.video.signal.mo
    public final void o(String str) {
        TUContainerView tUContainerView;
        super.o(str);
        try {
            if (this.m == null || TextUtils.isEmpty(str) || !str.equals("click") || (tUContainerView = this.n) == null) {
                return;
            }
            tUContainerView.triggerCloseBtn(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static String o(List<com.thinkup.expressad.foundation.o0.o0> list, String str, String str2, JSONObject jSONObject) throws JSONException {
        try {
            if (list.size() <= 0) {
                return null;
            }
            com.thinkup.expressad.foundation.m0.m mVar = new com.thinkup.expressad.foundation.m0.m(com.thinkup.expressad.foundation.m.m.n().oo());
            Object objM = com.thinkup.expressad.foundation.o0.o0.m(list);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("campaignList", objM);
            jSONObject2.put("device", mVar.o());
            jSONObject2.put("unit_id", str);
            jSONObject2.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.SDK_INFO, str2);
            jSONObject2.put("unitSetting", jSONObject);
            if (com.thinkup.expressad.om.m.o() != null) {
                com.thinkup.expressad.om.m.o();
                String strO = com.thinkup.expressad.om.m.o(com.thinkup.expressad.foundation.m.m.n().om());
                if (!TextUtils.isEmpty(strO)) {
                    JSONObject jSONObject3 = new JSONObject(strO);
                    try {
                        Context contextOo = com.thinkup.expressad.foundation.m.m.n().oo();
                        String string = om0.m(contextOo, "TU_ConfirmTitle".concat(String.valueOf(str)), "").toString();
                        String string2 = om0.m(contextOo, "TU_ConfirmContent".concat(String.valueOf(str)), "").toString();
                        String string3 = om0.m(contextOo, "TU_CancelText".concat(String.valueOf(str)), "").toString();
                        String string4 = om0.m(contextOo, "TU_ConfirmText".concat(String.valueOf(str)), "").toString();
                        if (!TextUtils.isEmpty(string)) {
                            jSONObject3.put(com.thinkup.expressad.om.o.m.mn0o, string);
                        }
                        if (!TextUtils.isEmpty(string2)) {
                            jSONObject3.put(com.thinkup.expressad.om.o.m.mn0m, string2);
                        }
                        if (!TextUtils.isEmpty(string3)) {
                            jSONObject3.put(com.thinkup.expressad.om.o.m.mn0n, string3);
                        }
                        if (!TextUtils.isEmpty(string4)) {
                            jSONObject3.put(com.thinkup.expressad.om.o.m.mnoo, string4);
                        }
                        if (!TextUtils.isEmpty(string4)) {
                            jSONObject3.put(com.thinkup.expressad.om.o.m.mno0, string4);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    com.thinkup.expressad.om.m.o();
                    String strM = com.thinkup.expressad.om.m.m(str);
                    if (!TextUtils.isEmpty(strM)) {
                        jSONObject3.put("ivreward", new JSONObject(strM));
                    }
                    jSONObject2.put("appSetting", jSONObject3);
                }
            }
            return jSONObject2.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static void o(JSONObject jSONObject, String str) throws JSONException {
        try {
            Context contextOo = com.thinkup.expressad.foundation.m.m.n().oo();
            String string = om0.m(contextOo, "TU_ConfirmTitle".concat(String.valueOf(str)), "").toString();
            String string2 = om0.m(contextOo, "TU_ConfirmContent".concat(String.valueOf(str)), "").toString();
            String string3 = om0.m(contextOo, "TU_CancelText".concat(String.valueOf(str)), "").toString();
            String string4 = om0.m(contextOo, "TU_ConfirmText".concat(String.valueOf(str)), "").toString();
            if (!TextUtils.isEmpty(string)) {
                jSONObject.put(com.thinkup.expressad.om.o.m.mn0o, string);
            }
            if (!TextUtils.isEmpty(string2)) {
                jSONObject.put(com.thinkup.expressad.om.o.m.mn0m, string2);
            }
            if (!TextUtils.isEmpty(string3)) {
                jSONObject.put(com.thinkup.expressad.om.o.m.mn0n, string3);
            }
            if (!TextUtils.isEmpty(string4)) {
                jSONObject.put(com.thinkup.expressad.om.o.m.mnoo, string4);
            }
            if (TextUtils.isEmpty(string4)) {
                return;
            }
            jSONObject.put(com.thinkup.expressad.om.o.m.mno0, string4);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
