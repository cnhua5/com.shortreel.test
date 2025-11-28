package com.bytedance.sdk.openadsdk.hie;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh;
import com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg;
import com.bytedance.sdk.openadsdk.utils.qhf;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn implements gff {
    private final jz fxn;
    private final Map<String, bh> gff = new HashMap();
    private final kg kg;

    private fxn(kg kgVar, jz jzVar) {
        this.kg = kgVar;
        this.fxn = jzVar;
    }

    public static fxn fxn(kg kgVar, jz jzVar) {
        return new fxn(kgVar, jzVar);
    }

    @Override // com.bytedance.sdk.openadsdk.hie.gff
    public void fxn() {
        this.gff.clear();
    }

    private jz fxn(JSONObject jSONObject, String str) throws JSONException {
        String strFxn;
        if (jSONObject == null) {
            return null;
        }
        jz jzVar = new jz();
        jzVar.rb(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            jzVar.ke(str);
        }
        if (this.fxn != null) {
            String strFxn2 = jzVar.bz() != null ? jzVar.bz().fxn() : null;
            if (TextUtils.isEmpty(strFxn2)) {
                return this.fxn;
            }
            com.bytedance.sdk.openadsdk.core.model.bh bhVarBz = this.fxn.bz();
            if (bhVarBz != null && strFxn2.equals(bhVarBz.fxn())) {
                return this.fxn;
            }
            JSONObject jSONObject2 = new JSONObject();
            if (bhVarBz != null) {
                try {
                    strFxn = bhVarBz.fxn();
                } catch (JSONException unused) {
                }
            } else {
                strFxn = AbstractJsonLexerKt.NULL;
            }
            jSONObject2.put("lu", strFxn);
            jSONObject2.put("ju", strFxn2);
            jz jzVar2 = this.fxn;
            com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar2, qhf.fxn(jzVar2), -5, jSONObject2);
            if (bhVarBz != null && strFxn2.contains("play.google.com/store") && !strFxn2.contains(Constants.REFERRER)) {
                jzVar.bz().fxn(bhVarBz.fxn());
            }
        }
        return jzVar;
    }

    @Override // com.bytedance.sdk.openadsdk.hie.gff
    public void fxn(Context context, JSONObject jSONObject, String str, int i, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        fxn(context, fxn(jSONObjectOptJSONObject, str), jSONObjectOptJSONObject, i, z);
    }

    private void fxn(Context context, jz jzVar, JSONObject jSONObject, int i, boolean z) {
        if (context == null || jzVar == null || jzVar.bz() == null || jSONObject == null || this.kg == null || this.gff.get(jzVar.bz().fxn()) != null) {
            return;
        }
        String strKg = qhf.kg(i);
        if (TextUtils.isEmpty(strKg)) {
            return;
        }
        this.gff.put(jzVar.bz().fxn(), fxn(context, strKg));
    }

    @Override // com.bytedance.sdk.openadsdk.hie.gff
    public void fxn(Context context, JSONObject jSONObject, String str) {
        if (context == null || this.fxn == null) {
            return;
        }
        sg.fxn(context, str).gff(this.fxn);
    }

    @Override // com.bytedance.sdk.openadsdk.hie.gff
    public void fxn(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        fxn(fxn(jSONObjectOptJSONObject, (String) null), jSONObjectOptJSONObject);
    }

    private void fxn(jz jzVar, JSONObject jSONObject) throws JSONException {
        if (this.kg == null || jzVar == null || jzVar.bz() == null) {
            return;
        }
        String strFxn = jzVar.bz().fxn();
        if (this.gff.containsKey(strFxn)) {
            this.gff.remove(strFxn);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "success");
                jSONObject2.put("status", "unsubscribed");
                jSONObject2.put("appad", jSONObject);
                this.kg.fxn("app_ad_event", jSONObject2);
            } catch (JSONException e) {
                dx.gff("JsAppAdDownloadManager", e.getMessage());
            }
        }
    }

    private bh fxn(@NonNull Context context, @NonNull String str) {
        bh bhVarFxn = sg.fxn(context, str);
        bhVarFxn.fxn(true);
        return bhVarFxn;
    }
}
