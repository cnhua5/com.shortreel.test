package com.bytedance.sdk.component.fxn;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.fxn.bh;
import com.ss.texturerender.TextureRenderKeys;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class fxn {
    protected Context fxn;
    protected sg gff;
    protected dgx kg;
    protected String rb;

    /* renamed from: sg */
    bh f20002sg;
    protected Handler hm = new Handler(Looper.getMainLooper());
    protected volatile boolean bh = false;
    private final Map<String, bh> tw = new HashMap();

    /* renamed from: com.bytedance.sdk.component.fxn.fxn$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ String fxn;

        public AnonymousClass1(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            zu zuVarFxn;
            if (fxn.this.bh) {
                return;
            }
            try {
                zuVarFxn = fxn.this.fxn(new JSONObject(str));
            } catch (Exception unused) {
                zuVarFxn = null;
            }
            if (!zu.fxn(zuVarFxn)) {
                fxn.this.fxn(zuVarFxn);
                return;
            }
            Objects.toString(zuVarFxn);
            if (zuVarFxn != null) {
                fxn.this.kg(ud.fxn(new xdg(zuVarFxn.fxn, "Failed to parse invocation.")), zuVarFxn);
            }
        }
    }

    public abstract Context fxn(jq jqVar);

    public abstract String fxn();

    public abstract void fxn(String str);

    public final void gff(jq jqVar) {
        this.fxn = fxn(jqVar);
        this.gff = jqVar.hm;
        this.kg = jqVar.tw;
        this.f20002sg = new bh(jqVar, this);
        this.rb = jqVar.hie;
        kg(jqVar);
    }

    public void invokeMethod(String str) {
        if (this.bh) {
            return;
        }
        this.hm.post(new Runnable() { // from class: com.bytedance.sdk.component.fxn.fxn.1
            final /* synthetic */ String fxn;

            public AnonymousClass1(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                zu zuVarFxn;
                if (fxn.this.bh) {
                    return;
                }
                try {
                    zuVarFxn = fxn.this.fxn(new JSONObject(str));
                } catch (Exception unused) {
                    zuVarFxn = null;
                }
                if (!zu.fxn(zuVarFxn)) {
                    fxn.this.fxn(zuVarFxn);
                    return;
                }
                Objects.toString(zuVarFxn);
                if (zuVarFxn != null) {
                    fxn.this.kg(ud.fxn(new xdg(zuVarFxn.fxn, "Failed to parse invocation.")), zuVarFxn);
                }
            }
        });
    }

    public void kg() {
        this.f20002sg.fxn();
        Iterator<bh> it = this.tw.values().iterator();
        while (it.hasNext()) {
            it.next().fxn();
        }
        this.hm.removeCallbacksAndMessages(null);
        this.bh = true;
    }

    public abstract void kg(jq jqVar);

    public void fxn(String str, zu zuVar) {
        fxn(str);
    }

    public final void fxn(zu zuVar) {
        String strFxn;
        if (this.bh || (strFxn = fxn()) == null) {
            return;
        }
        bh bhVarKg = kg(zuVar.f20004sg);
        if (bhVarKg == null) {
            zuVar.toString();
            if (this.kg != null) {
                fxn();
            }
            kg(ud.fxn(new xdg(-4, "Namespace " + zuVar.f20004sg + " unknown.")), zuVar);
            return;
        }
        rb rbVar = new rb();
        rbVar.kg = strFxn;
        rbVar.fxn = this.fxn;
        rbVar.gff = bhVarKg;
        try {
            bh.fxn fxnVarFxn = bhVarKg.fxn(zuVar, rbVar);
            if (fxnVarFxn == null) {
                zuVar.toString();
                if (this.kg != null) {
                    fxn();
                }
                kg(ud.fxn(new xdg(-2, "Function " + zuVar.hm + " is not registered.")), zuVar);
                return;
            }
            if (fxnVarFxn.fxn) {
                kg(fxnVarFxn.kg, zuVar);
            }
            if (this.kg != null) {
                fxn();
            }
        } catch (Exception e) {
            zuVar.toString();
            kg(ud.fxn(e), zuVar);
        }
    }

    public final void kg(String str, zu zuVar) {
        JSONObject jSONObject;
        if (this.bh || TextUtils.isEmpty(zuVar.bh)) {
            return;
        }
        if (!str.startsWith("{") || !str.endsWith("}")) {
            tw.fxn(new IllegalArgumentException("Illegal callback data: ".concat(str)));
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        fxn(rlu.fxn().fxn("__msg_type", TextureRenderKeys.KEY_IS_CALLBACK).fxn("__callback_id", zuVar.bh).fxn("__params", jSONObject).kg(), zuVar);
    }

    private bh kg(String str) {
        if (!TextUtils.equals(str, this.rb) && !TextUtils.isEmpty(str)) {
            return this.tw.get(str);
        }
        return this.f20002sg;
    }

    public zu fxn(JSONObject jSONObject) throws JSONException {
        String strOptString;
        if (this.bh) {
            return null;
        }
        String strOptString2 = jSONObject.optString("__callback_id");
        String strOptString3 = jSONObject.optString("func");
        if (fxn() == null) {
            return null;
        }
        try {
            String string = jSONObject.getString("__msg_type");
            String strValueOf = "";
            try {
                Object objOpt = jSONObject.opt("params");
                if (objOpt == null) {
                    strOptString = strValueOf;
                } else if (objOpt instanceof JSONObject) {
                    strOptString = String.valueOf((JSONObject) objOpt);
                } else {
                    if (objOpt instanceof String) {
                        strValueOf = (String) objOpt;
                    } else {
                        strValueOf = String.valueOf(objOpt);
                    }
                    strOptString = strValueOf;
                }
            } catch (Throwable unused) {
                strOptString = jSONObject.optString("params");
            }
            String string2 = jSONObject.getString("JSSDK");
            String strOptString4 = jSONObject.optString("namespace");
            return zu.fxn().fxn(string2).kg(string).gff(strOptString3).hm(strOptString).rb(strOptString2).bh(strOptString4).sg(jSONObject.optString("__iframe_url")).fxn();
        } catch (JSONException unused2) {
            return zu.fxn(strOptString2, -1);
        }
    }
}
