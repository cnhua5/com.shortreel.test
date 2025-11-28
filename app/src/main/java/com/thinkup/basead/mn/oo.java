package com.thinkup.basead.mn;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.toponad.Omid;
import com.iab.omid.library.toponad.ScriptInjector;
import com.iab.omid.library.toponad.adsession.AdSession;
import com.iab.omid.library.toponad.adsession.AdSessionConfiguration;
import com.iab.omid.library.toponad.adsession.AdSessionContext;
import com.iab.omid.library.toponad.adsession.CreativeType;
import com.iab.omid.library.toponad.adsession.ImpressionType;
import com.iab.omid.library.toponad.adsession.Owner;
import com.iab.omid.library.toponad.adsession.Partner;
import com.iab.omid.library.toponad.adsession.VerificationScriptResource;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.nm;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.core.common.ooo.ono;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class oo {
    private static final String m = "topon-omid-v2";
    private static final String m0 = "jr";
    private static final String mo = "vp";
    private static final String n = "Toponad";
    private static final String o = "oo";
    private static final String o0 = "[AT H5 JS CONTENT]";
    private static final String om = "[AT VERIFICATION PARAMS]";
    private static final String on = "vk";
    private static final String oo = "[AT VERIFICATION URL]";

    public static String o(String str, ooo oooVar) {
        JSONArray jSONArrayO0mo;
        if (!TextUtils.isEmpty(str)) {
            String strM = ono.o().m();
            if (!TextUtils.isEmpty(strM)) {
                try {
                    String strInjectScriptContentIntoHtml = ScriptInjector.injectScriptContentIntoHtml(strM, str);
                    if (oooVar != null && (jSONArrayO0mo = oooVar.o0mo()) != null && jSONArrayO0mo.length() != 0) {
                        String strOptString = "";
                        String strOptString2 = strOptString;
                        for (int i = 0; i < jSONArrayO0mo.length(); i++) {
                            try {
                                JSONObject jSONObject = jSONArrayO0mo.getJSONObject(i);
                                if (TextUtils.equals(m, jSONObject.getString(on))) {
                                    strOptString = jSONObject.optString(m0, "");
                                    strOptString2 = jSONObject.optString(mo, "");
                                }
                            } catch (Throwable th) {
                                th.getMessage();
                            }
                        }
                        if (TextUtils.isEmpty(strOptString)) {
                            nm.o(o, "verificationUrl is empty,no need to inject");
                        } else {
                            String strN = ono.o().n();
                            if (!TextUtils.isEmpty(strN)) {
                                if (o0n.m().m00()) {
                                    nm.o(o, "Offer Html Contain MACRO_INSERT_WEBVIEW_CONTENT [AT H5 JS CONTENT]:" + strInjectScriptContentIntoHtml.contains(o0));
                                }
                                String strReplace = strInjectScriptContentIntoHtml.replace(o0, strN);
                                if (o0n.m().m00()) {
                                    nm.o(o, "Offer Html Contain MACRO_INSERT_VERIFICATION_URL [AT VERIFICATION URL]:" + strReplace.contains(oo));
                                }
                                if (!TextUtils.isEmpty(strOptString)) {
                                    strReplace = strReplace.replace(oo, strOptString);
                                }
                                if (o0n.m().m00()) {
                                    nm.o(o, "Offer Html Contain MACRO_INSERT_VERIFICATION_PARAMS [AT VERIFICATION PARAMS]:" + strReplace.contains(om));
                                }
                                return strReplace.replace(om, strOptString2);
                            }
                        }
                    }
                    return strInjectScriptContentIntoHtml;
                } catch (Throwable th2) {
                    th2.getMessage();
                    com.thinkup.core.common.oo0.oo.m("Omsdk Exception", "injectScriptContentIntoHtml fail with throwable:" + th2.getMessage(), o0n.m().o0m());
                    return str;
                }
            }
        }
        return str;
    }

    public static com.thinkup.basead.mm.m o(Context context, boolean z, ooo oooVar, oom oomVar) {
        String strOnn;
        JSONArray jSONArrayO0mo;
        m mVar;
        String strM = ono.o().m();
        m mVar2 = null;
        if (TextUtils.isEmpty(strM)) {
            com.thinkup.core.common.oo0.oo.o(oomVar, oooVar, o(), z ? "3" : "2", false, "3", "");
            return null;
        }
        String str = "";
        if (oooVar == null) {
            strOnn = "";
            jSONArrayO0mo = null;
        } else {
            jSONArrayO0mo = oooVar.o0mo();
            strOnn = oooVar.onn();
        }
        if (jSONArrayO0mo != null && jSONArrayO0mo.length() != 0) {
            try {
                o(context);
                Partner partnerCreatePartner = Partner.createPartner(n, o00.o());
                CreativeType creativeType = z ? CreativeType.VIDEO : CreativeType.NATIVE_DISPLAY;
                ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
                Owner owner = Owner.NATIVE;
                AdSessionConfiguration adSessionConfigurationCreateAdSessionConfiguration = AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, z ? owner : Owner.NONE, false);
                if (oomVar != null) {
                    str = oomVar.o0;
                }
                List<VerificationScriptResource> listO = o(jSONArrayO0mo);
                if (TextUtils.isEmpty(strOnn)) {
                    strOnn = null;
                }
                mVar = new m(AdSession.createAdSession(adSessionConfigurationCreateAdSessionConfiguration, AdSessionContext.createNativeAdSessionContext(partnerCreatePartner, strM, listO, strOnn, str)), z);
            } catch (Throwable th) {
                th = th;
            }
            try {
                com.thinkup.core.common.oo0.oo.o(oomVar, oooVar, o(), z ? "3" : "2");
                return mVar;
            } catch (Throwable th2) {
                th = th2;
                mVar2 = mVar;
                th.getMessage();
                com.thinkup.core.common.oo0.oo.o(oomVar, oooVar, o(), z ? "3" : "2", false, "4", th.getMessage());
                return mVar2;
            }
        }
        return mVar2;
    }

    public static com.thinkup.basead.mm.m o(Context context, WebView webView, ooo oooVar, oom oomVar) {
        ooo oooVar2;
        oom oomVar2;
        m mVar = null;
        if (TextUtils.isEmpty(ono.o().m())) {
            com.thinkup.core.common.oo0.oo.o(oomVar, oooVar, o(), "1", false, "3", "");
            return null;
        }
        try {
            o(context);
            m mVar2 = new m(AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false), AdSessionContext.createHtmlAdSessionContext(Partner.createPartner(n, o00.o()), webView, null, null)), false);
            try {
                oooVar2 = oooVar;
                oomVar2 = oomVar;
            } catch (Throwable th) {
                th = th;
                oooVar2 = oooVar;
                oomVar2 = oomVar;
            }
            try {
                com.thinkup.core.common.oo0.oo.o(oomVar2, oooVar2, o(), "1");
                return mVar2;
            } catch (Throwable th2) {
                th = th2;
                mVar = mVar2;
                th.getMessage();
                com.thinkup.core.common.oo0.oo.o(oomVar2, oooVar2, o(), "1", false, "4", th.getMessage());
                return mVar;
            }
        } catch (Throwable th3) {
            th = th3;
            oooVar2 = oooVar;
            oomVar2 = oomVar;
        }
    }

    private static void o(Context context) {
        if (Omid.isActive()) {
            return;
        }
        Omid.activate(context);
    }

    private static List<VerificationScriptResource> o(JSONArray jSONArray) {
        VerificationScriptResource verificationScriptResourceCreateVerificationScriptResourceWithParameters;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    try {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        String strOptString = jSONObjectOptJSONObject.optString(on, "");
                        String strOptString2 = jSONObjectOptJSONObject.optString(m0, "");
                        String strOptString3 = jSONObjectOptJSONObject.optString(mo, "");
                        if (!TextUtils.isEmpty(strOptString2)) {
                            URL url = new URL(strOptString2);
                            if (TextUtils.isEmpty(strOptString3)) {
                                verificationScriptResourceCreateVerificationScriptResourceWithParameters = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url);
                            } else {
                                verificationScriptResourceCreateVerificationScriptResourceWithParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(strOptString, url, strOptString3);
                            }
                            arrayList.add(verificationScriptResourceCreateVerificationScriptResourceWithParameters);
                        }
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th) {
                    th.getMessage();
                    com.thinkup.core.common.oo0.oo.m("Omsdk Exception", "getMeasureResource fail:" + th.getMessage(), o0n.m().o0m());
                }
            }
        }
        return arrayList;
    }

    private static String o() {
        try {
            return Omid.getVersion();
        } catch (Throwable unused) {
            return "";
        }
    }
}
