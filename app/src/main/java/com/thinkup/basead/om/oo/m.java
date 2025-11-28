package com.thinkup.basead.om.oo;

import com.adjust.sdk.Constants;
import com.thinkup.basead.n.m;
import com.thinkup.core.common.mn;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.o0.on;
import com.thinkup.core.common.on.nmn;
import com.thinkup.core.common.on.nnm;
import com.thinkup.core.common.on.nno;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.o0.n0;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m {
    public static final String o = "sdk_updatetime";

    public static final nmn o(oom oomVar, JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(mo.oo.oo);
            if (jSONObjectOptJSONObject == null) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONArray("offers").optJSONObject(0);
            nmn nmnVar = new nmn();
            nmnVar.o(oomVar.om);
            nmnVar.mn(jSONObjectOptJSONObject2.optString(mn.nn0));
            nmnVar.n0(jSONObjectOptJSONObject2.optString(n0.o.oo0n));
            nmnVar.om0(jSONObjectOptJSONObject2.optString(m.o.omn));
            nmnVar.no(jSONObjectOptJSONObject2.optString("title"));
            nmnVar.nm(jSONObjectOptJSONObject2.optString("desc"));
            nmnVar.mo(jSONObjectOptJSONObject2.optInt("rating"));
            nmnVar.nn(jSONObjectOptJSONObject2.optString("icon_u"));
            nmnVar.o0o(jSONObjectOptJSONObject2.optString("full_u"));
            nmnVar.on(jSONObjectOptJSONObject2.optInt("unit_type"));
            nmnVar.o0m(jSONObjectOptJSONObject2.optString("tp_logo_u"));
            nmnVar.o0n(jSONObjectOptJSONObject2.optString(m.o.mn));
            nmnVar.oo0(jSONObjectOptJSONObject2.optString("video_u"));
            nmnVar.oo(jSONObjectOptJSONObject2.optInt("video_l"));
            nmnVar.non(jSONObjectOptJSONObject2.optString("video_r"));
            nmnVar.nm0(jSONObjectOptJSONObject2.optString("ec_u"));
            nmnVar.ooo(jSONObjectOptJSONObject2.optString("store_u"));
            nmnVar.m0(jSONObjectOptJSONObject2.optInt("link_type"));
            nmnVar.oon(jSONObjectOptJSONObject2.optString("click_u"));
            nmnVar.oom(jSONObjectOptJSONObject2.optString(Constants.DEEPLINK));
            nmnVar.m(jSONObjectOptJSONObject2.optInt("r_target"));
            nmnVar.m(jSONObjectOptJSONObject2.optLong("expire"));
            nmnVar.omo(jSONObjectOptJSONObject2.optString("ad_logo_title"));
            nmnVar.oo0(jSONObjectOptJSONObject2.optInt("crt_type", 1));
            nmnVar.nmo(jSONObjectOptJSONObject2.optString("img_list"));
            nmnVar.nmm(jSONObjectOptJSONObject2.optString("banner_xhtml"));
            nmnVar.n(jSONObject.optLong(o));
            nmnVar.om(jSONObjectOptJSONObject2.optInt("offer_firm_id"));
            nmnVar.mm(jSONObjectOptJSONObject2.optString("jump_url"));
            nmnVar.nmn(jSONObjectOptJSONObject2.optString("app_name"));
            nmnVar.omm(jSONObjectOptJSONObject2.optString("publisher"));
            nmnVar.omn(jSONObjectOptJSONObject2.optString("app_version"));
            nmnVar.on0(jSONObjectOptJSONObject2.optString("privacy"));
            nmnVar.ono(jSONObjectOptJSONObject2.optString("permission"));
            nmnVar.n(jSONObjectOptJSONObject2.optString(on.o.mm0));
            nmnVar.m0m(jSONObjectOptJSONObject2.optString("wv_ctrl"));
            nmnVar.n(nno.ooo(jSONObjectOptJSONObject2.optString("ctrl")));
            nmnVar.o(nnm.o(jSONObjectOptJSONObject2.optString("tk")));
            nmnVar.oo(jSONObjectOptJSONObject2.optInt("adp_type"));
            nmnVar.om(jSONObjectOptJSONObject2.optString("offer_html"));
            nmnVar.on(jSONObjectOptJSONObject2.optString("offer_url"));
            nmnVar.o0(jSONObjectOptJSONObject2.optString("wx_username"));
            nmnVar.oo(jSONObjectOptJSONObject2.optString("wx_path"));
            nmnVar.n(jSONObjectOptJSONObject2.optInt("o_w"));
            nmnVar.o0(jSONObjectOptJSONObject2.optInt("o_h"));
            return nmnVar;
        } catch (Throwable unused) {
            return null;
        }
    }
}
