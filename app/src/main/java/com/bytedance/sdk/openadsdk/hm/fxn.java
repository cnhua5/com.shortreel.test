package com.bytedance.sdk.openadsdk.hm;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.uhw;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.thinkup.expressad.foundation.on.o;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn implements com.bytedance.sdk.component.bh.fxn.hm.fxn.kg {
    private final String bh;
    private String bx;
    private String ckl;
    private com.bytedance.sdk.openadsdk.hm.kg.fxn dx;
    public final String fxn;
    private boolean gff;
    private long hm;
    private String iwp;
    private String je;
    private int jq;
    private int jz;
    protected final JSONObject kg;
    private final AtomicBoolean mvp;
    private long rb;
    private JSONObject rlu;
    private String rmu;

    /* renamed from: sg, reason: collision with root package name */
    private int f20192sg;
    private int tw;
    private String ud;
    private String ums;
    private String xdg;
    private String zu;
    private static final Set<String> hie = new HashSet(Arrays.asList("insight_log"));
    private static final Map<String, String> dgx = new HashMap<String, String>() { // from class: com.bytedance.sdk.openadsdk.hm.fxn.1
        {
            put("id", "extra_id");
            put("source", "extra_source");
            put("url", "extra_url");
            put("toolType", "extra_tool_type");
            put("storeOpenType", "store_open_type");
            put("errorCode", GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE);
            put("md5", "extra_md5");
            put("areaType", "area_type");
            put("rectInfo", "rect_info");
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.hm.fxn$fxn, reason: collision with other inner class name */
    public static final class C0214fxn {
        private String bh;
        private com.bytedance.sdk.openadsdk.hm.kg.fxn ckl;
        private String dgx;
        private String dx;
        public int fxn;
        private String gff;
        private JSONObject hie;
        private String hm;
        private int je;
        private String jq;
        private String kg;
        private final int mvp;
        private String rb;
        private String rlu;
        private int rmu;

        /* renamed from: sg, reason: collision with root package name */
        private String f20194sg;
        private String tw;
        private boolean ud;
        private final long xdg;
        private com.bytedance.sdk.openadsdk.hm.kg.kg zu;

        public C0214fxn(long j, jz jzVar) {
            this.rmu = -1;
            this.je = -1;
            this.fxn = -1;
            if (jzVar != null) {
                this.ud = ggo.kg(jzVar);
                this.rmu = jzVar.ln();
                this.je = jzVar.fe();
                this.fxn = jzVar.pfi();
            }
            this.xdg = j;
            this.mvp = com.bytedance.sdk.component.utils.je.gff(com.bytedance.sdk.openadsdk.core.rmu.fxn());
        }

        public C0214fxn bh(String str) {
            this.jq = str;
            return this;
        }

        public C0214fxn gff(String str) {
            this.hm = str;
            return this;
        }

        public C0214fxn hm(String str) {
            this.rb = str;
            return this;
        }

        public C0214fxn kg(String str) {
            this.gff = str;
            return this;
        }

        public C0214fxn rb(String str) {
            this.tw = str;
            return this;
        }

        public C0214fxn sg(String str) {
            this.f20194sg = str;
            return this;
        }

        public C0214fxn tw(String str) {
            this.dx = str;
            return this;
        }

        public C0214fxn fxn(String str) {
            this.rlu = str;
            return this;
        }

        public C0214fxn fxn(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.hie = jSONObject;
            return this;
        }

        public void fxn(com.bytedance.sdk.openadsdk.hm.kg.fxn fxnVar) {
            com.bytedance.sdk.openadsdk.bh.kg.fxn().fxn(this.hm, this.dx, this.f20194sg, this.gff);
            this.ckl = fxnVar;
            final fxn fxnVar2 = new fxn(this);
            try {
                com.bytedance.sdk.openadsdk.hm.kg.kg kgVar = this.zu;
                if (kgVar != null) {
                    kgVar.fxn(fxnVar2.kg, this.xdg);
                } else {
                    new com.bytedance.sdk.openadsdk.hm.kg.gff().fxn(fxnVar2.kg, this.xdg);
                }
            } catch (Throwable unused) {
            }
            if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                yws.gff(new com.bytedance.sdk.component.tw.tw("dispatchEvent") { // from class: com.bytedance.sdk.openadsdk.hm.fxn.fxn.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(fxnVar2);
                    }
                });
            } else {
                com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(fxnVar2);
            }
        }
    }

    public fxn(String str, JSONObject jSONObject) {
        this.bh = "adiff";
        this.mvp = new AtomicBoolean(false);
        this.rlu = new JSONObject();
        this.fxn = str;
        this.kg = jSONObject;
    }

    private void bh() {
        JSONObject jSONObject = this.rlu;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("value");
            String strOptString2 = this.rlu.optString("category");
            String strOptString3 = this.rlu.optString("log_extra");
            if (fxn(this.rmu, this.xdg, this.iwp)) {
                if (!TextUtils.isEmpty(strOptString) && TextUtils.equals(strOptString, "0")) {
                    return;
                }
                if (!TextUtils.isEmpty(strOptString2) && !kg(strOptString2)) {
                    return;
                }
            } else {
                if ((TextUtils.isEmpty(strOptString) || TextUtils.equals(strOptString, "0")) && (TextUtils.isEmpty(this.rmu) || TextUtils.equals(this.rmu, "0"))) {
                    return;
                }
                if ((TextUtils.isEmpty(this.xdg) || !kg(this.xdg)) && (TextUtils.isEmpty(strOptString2) || !kg(strOptString2))) {
                    return;
                }
                if (TextUtils.isEmpty(this.iwp) && TextUtils.isEmpty(strOptString3)) {
                    return;
                }
            }
        } else if (!fxn(this.rmu, this.xdg, this.iwp)) {
            return;
        }
        this.hm = com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn.incrementAndGet();
    }

    private boolean fxn(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0") || TextUtils.isEmpty(str3)) {
            return false;
        }
        str2.getClass();
        switch (str2) {
        }
        return false;
    }

    private boolean kg(String str) {
        str.getClass();
        switch (str) {
            case "umeng":
            case "event_v1":
            case "event_v3":
            case "app_union":
                return true;
            default:
                return false;
        }
    }

    private void sg() throws JSONException {
        this.kg.putOpt("app_log_url", this.bx);
        this.kg.putOpt(ITTVideoEngineEventSource.KEY_TAG, this.zu);
        this.kg.putOpt("label", this.ckl);
        this.kg.putOpt("category", this.xdg);
        if (!TextUtils.isEmpty(this.rmu)) {
            try {
                this.kg.putOpt("value", Long.valueOf(Long.parseLong(this.rmu)));
            } catch (NumberFormatException unused) {
                this.kg.putOpt("value", 0L);
            }
        }
        if (!TextUtils.isEmpty(this.ud)) {
            try {
                this.kg.putOpt("ext_value", Long.valueOf(Long.parseLong(this.ud)));
            } catch (Exception unused2) {
            }
        }
        if (!TextUtils.isEmpty(this.iwp)) {
            this.kg.putOpt("log_extra", this.iwp);
        }
        if (!TextUtils.isEmpty(this.ums)) {
            try {
                this.kg.putOpt("ua_policy", Integer.valueOf(Integer.parseInt(this.ums)));
            } catch (NumberFormatException unused3) {
            }
        }
        fxn(this.kg, this.ckl);
        try {
            this.kg.putOpt(o.n0o, Integer.valueOf(this.jz));
        } catch (Exception unused4) {
        }
        Iterator<String> itKeys = this.rlu.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.kg.putOpt(next, this.rlu.opt(next));
        }
    }

    public JSONObject gff() {
        if (this.mvp.get()) {
            return this.kg;
        }
        try {
            sg();
            if (this.kg.has("ad_extra_data")) {
                Object objOpt = this.kg.opt("ad_extra_data");
                if (objOpt != null) {
                    try {
                        if (objOpt instanceof JSONObject) {
                            this.kg.put("ad_extra_data", fxn((JSONObject) objOpt).toString());
                        } else if (objOpt instanceof String) {
                            this.kg.put("ad_extra_data", fxn(new JSONObject((String) objOpt)).toString());
                        }
                    } catch (JSONException e) {
                        dx.gff("AdEvent", "json error", e.getMessage());
                    }
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("adiff", this.fxn);
                    if (this.gff) {
                        jSONObject.put("interaction_method", this.f20192sg);
                        jSONObject.put("real_interaction_method", this.tw);
                        jSONObject.put("image_mode", this.jq);
                    }
                    this.kg.put("ad_extra_data", jSONObject.toString());
                } catch (JSONException e2) {
                    dx.gff("AdEvent", "json error", e2.getMessage());
                }
            }
            this.mvp.set(true);
        } catch (Throwable unused) {
        }
        return this.kg;
    }

    public String hm() {
        return this.fxn;
    }

    public boolean rb() {
        Set<String> setDgx;
        if (this.kg == null || (setDgx = com.bytedance.sdk.openadsdk.core.rmu.hm().dgx()) == null) {
            return false;
        }
        String strOptString = this.kg.optString("label");
        if (!TextUtils.isEmpty(strOptString)) {
            return setDgx.contains(strOptString);
        }
        if (TextUtils.isEmpty(this.ckl)) {
            return false;
        }
        return setDgx.contains(this.ckl);
    }

    private void kg(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        for (String str : dgx.keySet()) {
            try {
                if (jSONObject.has(str)) {
                    Object objOpt = jSONObject.opt(str);
                    jSONObject.remove(str);
                    jSONObject.put(dgx.get(str), objOpt);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private JSONObject fxn(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("adiff")) {
                jSONObject.put("adiff", this.fxn);
            }
            if (this.gff) {
                if (!jSONObject.has("interaction_method")) {
                    jSONObject.put("interaction_method", this.f20192sg);
                }
                if (!jSONObject.has("real_interaction_method")) {
                    jSONObject.put("real_interaction_method", this.tw);
                }
                if (!jSONObject.has("image_mode")) {
                    jSONObject.put("image_mode", this.jq);
                }
            }
            if (com.bytedance.sdk.openadsdk.ums.fxn.fxn("replace_log_extra_key", false)) {
                kg(jSONObject);
            }
            jSONObject.put("pangle_client_unique_id", "pangle-" + this.fxn + "-" + System.currentTimeMillis());
            return jSONObject;
        } catch (Throwable th) {
            dx.gff("AdEvent", th.getMessage() == null ? "error " : th.getMessage());
            return jSONObject;
        }
    }

    public fxn(C0214fxn c0214fxn) throws JSONException {
        this.bh = "adiff";
        this.mvp = new AtomicBoolean(false);
        this.rlu = new JSONObject();
        if (!TextUtils.isEmpty(c0214fxn.kg)) {
            this.fxn = c0214fxn.kg;
        } else {
            this.fxn = uhw.fxn();
        }
        this.dx = c0214fxn.ckl;
        this.iwp = c0214fxn.bh;
        this.zu = c0214fxn.gff;
        this.ckl = c0214fxn.hm;
        if (!TextUtils.isEmpty(c0214fxn.rb)) {
            this.xdg = c0214fxn.rb;
        } else {
            this.xdg = "app_union";
        }
        this.ums = c0214fxn.dgx;
        this.rmu = c0214fxn.tw;
        this.ud = c0214fxn.jq;
        this.je = c0214fxn.f20194sg;
        this.jz = c0214fxn.mvp;
        this.bx = c0214fxn.rlu;
        this.rlu = c0214fxn.hie = c0214fxn.hie != null ? c0214fxn.hie : new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.kg = jSONObject;
        if (!TextUtils.isEmpty(c0214fxn.rlu)) {
            try {
                jSONObject.put("app_log_url", c0214fxn.rlu);
            } catch (JSONException e) {
                dx.gff("AdEvent", e.getMessage());
            }
        }
        this.f20192sg = c0214fxn.rmu;
        this.tw = c0214fxn.je;
        this.jq = c0214fxn.fxn;
        this.gff = c0214fxn.ud;
        this.rb = System.currentTimeMillis();
        bh();
    }

    @Override // com.bytedance.sdk.component.bh.fxn.hm.fxn.kg
    public long kg() {
        return this.hm;
    }

    public JSONObject fxn(boolean z) {
        JSONObject jSONObjectGff = gff();
        try {
            if (z) {
                JSONObject jSONObject = new JSONObject(jSONObjectGff.toString());
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                if (jSONObjectOptJSONObject == null) {
                    return jSONObject;
                }
                jSONObjectOptJSONObject.remove("app_log_url");
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(jSONObjectGff.toString());
            jSONObject2.remove("app_log_url");
            return jSONObject2;
        } catch (JSONException e) {
            dx.gff("AdEvent", e.getMessage());
            return jSONObjectGff;
        }
    }

    @Override // com.bytedance.sdk.component.bh.fxn.hm.fxn.kg
    public JSONObject fxn(String str) {
        return gff();
    }

    @Override // com.bytedance.sdk.component.bh.fxn.hm.fxn.kg
    public long fxn() {
        return this.rb;
    }

    private static void fxn(JSONObject jSONObject, String str) {
        try {
            Set<String> set = hie;
            if (!set.contains(str) && !set.contains(jSONObject.get("label"))) {
                jSONObject.putOpt("is_ad_event", "1");
            }
        } catch (Throwable th) {
            dx.gff("AdEvent", th);
        }
    }
}
