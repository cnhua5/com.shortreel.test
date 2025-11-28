package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.thinkup.expressad.foundation.on.o;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rmu {
    private fxn fxn;
    private fxn kg;

    public rmu(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("easy_playable");
        if (jSONObjectOptJSONObject != null) {
            this.fxn = new fxn(jSONObjectOptJSONObject.optJSONObject("components"));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("popup");
        if (jSONObjectOptJSONObject2 != null) {
            this.kg = new fxn(jSONObjectOptJSONObject2.optJSONObject("components"));
        }
    }

    public static boolean fxn(jz jzVar) {
        return fxn(jzVar, false);
    }

    public static fxn gff(jz jzVar) {
        rmu rmuVarQgl;
        if (jzVar == null || (rmuVarQgl = jzVar.qgl()) == null) {
            return null;
        }
        return rmuVarQgl.fxn;
    }

    public static fxn kg(jz jzVar) {
        rmu rmuVarQgl;
        if (jzVar == null || (rmuVarQgl = jzVar.qgl()) == null) {
            return null;
        }
        return rmuVarQgl.kg;
    }

    public static class fxn {
        C0196fxn fxn;
        C0196fxn kg;

        /* renamed from: com.bytedance.sdk.openadsdk.core.model.rmu$fxn$fxn, reason: collision with other inner class name */
        public static class C0196fxn {
            String fxn;

            public C0196fxn(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                this.fxn = jSONObject.optString(o.o00m);
            }

            public boolean fxn() {
                return !TextUtils.isEmpty(this.fxn);
            }
        }

        public fxn(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            if (jSONObject.has("vertical")) {
                this.fxn = new C0196fxn(jSONObject.optJSONObject("vertical"));
            }
            if (jSONObject.has("horizontal")) {
                this.kg = new C0196fxn(jSONObject.optJSONObject("horizontal"));
            }
        }

        public boolean fxn() {
            C0196fxn c0196fxn = this.kg;
            if (c0196fxn != null && c0196fxn.fxn()) {
                return true;
            }
            C0196fxn c0196fxn2 = this.fxn;
            return c0196fxn2 != null && c0196fxn2.fxn();
        }

        public String fxn(boolean z) {
            if (z) {
                C0196fxn c0196fxn = this.fxn;
                if (c0196fxn != null) {
                    return c0196fxn.fxn;
                }
                return "";
            }
            C0196fxn c0196fxn2 = this.kg;
            if (c0196fxn2 != null) {
                return c0196fxn2.fxn;
            }
            return "";
        }
    }

    public static boolean fxn(jz jzVar, boolean z) {
        rmu rmuVarQgl;
        if (jzVar == null || (rmuVarQgl = jzVar.qgl()) == null) {
            return false;
        }
        if (z) {
            fxn fxnVar = rmuVarQgl.kg;
            return fxnVar != null && fxnVar.fxn();
        }
        fxn fxnVar2 = rmuVarQgl.fxn;
        return fxnVar2 != null && fxnVar2.fxn();
    }
}
