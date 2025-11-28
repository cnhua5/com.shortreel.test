package com.tramini.plugin.o;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.tramini.plugin.api.TraminiConfig;
import com.tramini.plugin.api.TraminiInfoListener;
import com.tramini.plugin.o.m0.m0;
import com.tramini.plugin.o.m0.o;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class m extends BroadcastReceiver {
    public static final String m = "tramini";
    public static final String o = "m";

    /* renamed from: com.tramini.plugin.o.m$1, reason: invalid class name */
    public class AnonymousClass1 implements o.InterfaceC0641o {
        final /* synthetic */ String m;
        final /* synthetic */ com.tramini.plugin.m.m n;
        final /* synthetic */ int o;
        final /* synthetic */ String o0;
        final /* synthetic */ String om;
        final /* synthetic */ String oo;

        public AnonymousClass1(int i, String str, com.tramini.plugin.m.m mVar, String str2, String str3, String str4) {
            this.o = i;
            this.m = str;
            this.n = mVar;
            this.o0 = str2;
            this.oo = str3;
            this.om = str4;
        }

        @Override // com.tramini.plugin.o.m0.o.InterfaceC0641o
        public final void o(final com.tramini.plugin.o.o0.o oVar) {
            int i;
            if (oVar != null || (i = this.o) == 18 || i == 19 || i == 20) {
                com.tramini.plugin.o.m.n.o();
                com.tramini.plugin.o.m.n.o(new Runnable() { // from class: com.tramini.plugin.o.m.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        JSONObject jSONObject;
                        try {
                            JSONObject jSONObject2 = new JSONObject(AnonymousClass1.this.m);
                            com.tramini.plugin.o.o0.o oVar2 = oVar;
                            if (oVar2 != null && (jSONObject = oVar2.o) != null) {
                                Iterator<String> itKeys = jSONObject.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    jSONObject2.put(next, jSONObject.optString(next));
                                }
                                jSONObject2.put("setting_id", AnonymousClass1.this.n.n());
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                m.o(anonymousClass1.o, anonymousClass1.o0, jSONObject);
                            } else if (oVar2 == null || oVar2.m == null) {
                                int i2 = AnonymousClass1.this.o;
                                if (i2 != 18 && i2 != 19 && i2 != 20) {
                                    return;
                                }
                            } else {
                                AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                m.o(anonymousClass12.o, anonymousClass12.o0, null);
                                jSONObject2.put("type", 10001);
                                jSONObject2.put("i_t", oVar.m.o);
                                if (!TextUtils.isEmpty(oVar.m.m)) {
                                    jSONObject2.put("i_al", com.tramini.plugin.o.m0.n.o(oVar.m.m.getBytes()));
                                }
                            }
                            com.tramini.plugin.o.on.o.o().o(AnonymousClass1.this.oo, new JSONObject(AnonymousClass1.this.om), jSONObject2);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            }
        }
    }

    private static void m(int i, String str, JSONObject jSONObject) {
        TraminiInfoListener traminiInfoListener = TraminiConfig.getTraminiInfoListener();
        if (traminiInfoListener == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("info_string", str);
            jSONObject2.put("info_result", jSONObject != null);
            if (jSONObject != null) {
                String strOptString = jSONObject.optString("i_t", "");
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = jSONObject.optString("i_lt", "");
                }
                jSONObject2.put("ad_title", strOptString);
                jSONObject2.put("ad_desc", jSONObject.optString("i_s", ""));
                jSONObject2.put("ad_image_url", jSONObject.optString("i_iml", ""));
                jSONObject2.put("ad_video_url", jSONObject.optString("i_vdl", ""));
                jSONObject2.put("ad_click_url", jSONObject.optString("i_lr", ""));
                jSONObject2.put("ad_package_name", jSONObject.optString("i_nm", ""));
            }
            if (i == 4) {
                traminiInfoListener.traminiInfoOnShow(jSONObject2.toString());
            } else {
                traminiInfoListener.traminiInfoOnClick(jSONObject2.toString());
            }
        } catch (Throwable unused) {
        }
    }

    private void o(Intent intent, com.tramini.plugin.m.m mVar) {
        String stringExtra = intent.getStringExtra(mVar.on());
        String stringExtra2 = intent.getStringExtra(mVar.m0());
        intent.getStringExtra(mVar.mo());
        String stringExtra3 = intent.getStringExtra(mVar.mm());
        String stringExtra4 = intent.getStringExtra(mVar.mn());
        String stringExtra5 = intent.getStringExtra(mVar.n0());
        int intExtra = intent.getIntExtra(mVar.no(), 0);
        String stringExtra6 = intent.getStringExtra("extra_info");
        String stringExtra7 = intent.getStringExtra("adx_extra_info");
        if (TextUtils.isEmpty(stringExtra7)) {
            com.tramini.plugin.o.m0.o.o(mVar, stringExtra3, stringExtra5, stringExtra4, new AnonymousClass1(intExtra, stringExtra2, mVar, stringExtra6, stringExtra3, stringExtra));
            return;
        }
        TraminiInfoListener traminiInfoListener = TraminiConfig.getTraminiInfoListener();
        if (traminiInfoListener != null) {
            if (intExtra == 4) {
                traminiInfoListener.traminiInfoOnShow(stringExtra7);
            } else {
                traminiInfoListener.traminiInfoOnClick(stringExtra7);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        intent.getAction();
        com.tramini.plugin.m.m mVarM = com.tramini.plugin.m.n.o(context).m();
        if (mVarM == null) {
            return;
        }
        com.tramini.plugin.o.m0.m.o().o(mVarM);
        if (m0.o(context) && mVarM.nm() == 0) {
            Log.d("Tramini", "onReceive: intercept");
            return;
        }
        if (com.tramini.plugin.m.n.o(com.tramini.plugin.o.m.n.o().m()).o()) {
            com.tramini.plugin.o.m.n.o().m(com.tramini.plugin.o.m.n.o().m());
            return;
        }
        List<String> listOo = mVarM.oo();
        if (listOo == null || listOo.size() <= 0 || !listOo.contains(intent.getAction())) {
            return;
        }
        try {
            String stringExtra = intent.getStringExtra(mVarM.on());
            String stringExtra2 = intent.getStringExtra(mVarM.m0());
            intent.getStringExtra(mVarM.mo());
            String stringExtra3 = intent.getStringExtra(mVarM.mm());
            String stringExtra4 = intent.getStringExtra(mVarM.mn());
            String stringExtra5 = intent.getStringExtra(mVarM.n0());
            int intExtra = intent.getIntExtra(mVarM.no(), 0);
            String stringExtra6 = intent.getStringExtra("extra_info");
            String stringExtra7 = intent.getStringExtra("adx_extra_info");
            if (TextUtils.isEmpty(stringExtra7)) {
                com.tramini.plugin.o.m0.o.o(mVarM, stringExtra3, stringExtra5, stringExtra4, new AnonymousClass1(intExtra, stringExtra2, mVarM, stringExtra6, stringExtra3, stringExtra));
                return;
            }
            TraminiInfoListener traminiInfoListener = TraminiConfig.getTraminiInfoListener();
            if (traminiInfoListener != null) {
                if (intExtra == 4) {
                    traminiInfoListener.traminiInfoOnShow(stringExtra7);
                } else {
                    traminiInfoListener.traminiInfoOnClick(stringExtra7);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void o(int i, String str) {
        TraminiInfoListener traminiInfoListener = TraminiConfig.getTraminiInfoListener();
        if (traminiInfoListener == null) {
            return;
        }
        if (i == 4) {
            traminiInfoListener.traminiInfoOnShow(str);
        } else {
            traminiInfoListener.traminiInfoOnClick(str);
        }
    }

    public static /* synthetic */ void o(int i, String str, JSONObject jSONObject) {
        TraminiInfoListener traminiInfoListener = TraminiConfig.getTraminiInfoListener();
        if (traminiInfoListener != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("info_string", str);
                jSONObject2.put("info_result", jSONObject != null);
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("i_t", "");
                    if (TextUtils.isEmpty(strOptString)) {
                        strOptString = jSONObject.optString("i_lt", "");
                    }
                    jSONObject2.put("ad_title", strOptString);
                    jSONObject2.put("ad_desc", jSONObject.optString("i_s", ""));
                    jSONObject2.put("ad_image_url", jSONObject.optString("i_iml", ""));
                    jSONObject2.put("ad_video_url", jSONObject.optString("i_vdl", ""));
                    jSONObject2.put("ad_click_url", jSONObject.optString("i_lr", ""));
                    jSONObject2.put("ad_package_name", jSONObject.optString("i_nm", ""));
                }
                if (i == 4) {
                    traminiInfoListener.traminiInfoOnShow(jSONObject2.toString());
                } else {
                    traminiInfoListener.traminiInfoOnClick(jSONObject2.toString());
                }
            } catch (Throwable unused) {
            }
        }
    }
}
