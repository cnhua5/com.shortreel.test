package com.bytedance.sdk.openadsdk.core.dgx.bh;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.rlu;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.je;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.qhf;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rb {
    private boolean ckl;
    private JSONObject dgx;
    private com.bytedance.adsdk.ugeno.kg.gff gff;
    private com.bytedance.sdk.openadsdk.core.widget.rb hie;
    private com.bytedance.adsdk.ugeno.kg.gff hm;
    private final String jq;
    private final JSONObject mvp;
    private com.bytedance.adsdk.ugeno.kg.gff rb;
    private boolean rlu;

    /* renamed from: sg */
    private final Context f20105sg;
    private final jz tw;
    private JSONArray xdg;
    private boolean zu;
    private int fxn = -1;
    private int kg = -1;
    private final String bh = "UGenSwiperEvent";

    /* renamed from: com.bytedance.sdk.openadsdk.core.dgx.bh.rb$1 */
    public class AnonymousClass1 implements com.bytedance.adsdk.ugeno.bh.gff {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.adsdk.ugeno.bh.gff
        public void fxn(boolean z, int i) {
        }

        @Override // com.bytedance.adsdk.ugeno.bh.gff
        public void fxn(boolean z, int i, float f, int i2) {
        }

        @Override // com.bytedance.adsdk.ugeno.bh.gff
        public void fxn(boolean z, int i, int i2, boolean z2, boolean z3) {
            rb.this.kg = i;
            rb.this.fxn = i2;
            rb.this.rlu = z;
            rb.this.zu = z2;
            rb.this.ckl = z3;
            rb.this.fxn(z, z2, z3);
            rb.this.fxn(i);
        }
    }

    public rb(Context context, jz jzVar, String str, JSONObject jSONObject) {
        this.f20105sg = context;
        this.tw = jzVar;
        this.jq = str;
        this.mvp = jSONObject;
    }

    public JSONObject hm() {
        return this.dgx;
    }

    public void gff() {
        int i;
        com.bytedance.adsdk.ugeno.kg.gff gffVar = this.rb;
        if (!(gffVar instanceof com.bytedance.adsdk.ugeno.gff) || (i = this.fxn) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.gff) gffVar).fxn(i + 1);
    }

    public void kg() {
        int i;
        com.bytedance.adsdk.ugeno.kg.gff gffVar = this.rb;
        if (!(gffVar instanceof com.bytedance.adsdk.ugeno.gff) || (i = this.fxn) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.gff) gffVar).fxn(i - 1);
    }

    public void fxn(com.bytedance.adsdk.ugeno.kg.gff<View> gffVar) {
        com.bytedance.adsdk.ugeno.kg.gff<T> gffVarHm = gffVar.hm("swiperLayout");
        this.rb = gffVarHm;
        if (gffVarHm instanceof com.bytedance.adsdk.ugeno.gff) {
            this.xdg = this.mvp.optJSONArray("dpa_data");
            this.gff = gffVar.hm("swiperLeftArrow");
            this.hm = gffVar.hm("swiperRightArrow");
            ((com.bytedance.adsdk.ugeno.gff) this.rb).fxn(new com.bytedance.adsdk.ugeno.bh.gff() { // from class: com.bytedance.sdk.openadsdk.core.dgx.bh.rb.1
                public AnonymousClass1() {
                }

                @Override // com.bytedance.adsdk.ugeno.bh.gff
                public void fxn(boolean z, int i) {
                }

                @Override // com.bytedance.adsdk.ugeno.bh.gff
                public void fxn(boolean z, int i, float f, int i2) {
                }

                @Override // com.bytedance.adsdk.ugeno.bh.gff
                public void fxn(boolean z, int i, int i2, boolean z2, boolean z3) {
                    rb.this.kg = i;
                    rb.this.fxn = i2;
                    rb.this.rlu = z;
                    rb.this.zu = z2;
                    rb.this.ckl = z3;
                    rb.this.fxn(z, z2, z3);
                    rb.this.fxn(i);
                }
            });
        }
    }

    public void fxn() {
        fxn(this.rlu, this.zu, this.ckl);
    }

    public void fxn(boolean z, boolean z2, boolean z3) {
        com.bytedance.adsdk.ugeno.kg.gff gffVar = this.gff;
        if (gffVar == null || this.hm == null) {
            return;
        }
        View viewDgx = gffVar.dgx();
        View viewDgx2 = this.hm.dgx();
        JSONArray jSONArray = this.xdg;
        if (jSONArray != null && jSONArray.length() == 1) {
            viewDgx.setVisibility(8);
            viewDgx2.setVisibility(8);
            return;
        }
        if (z) {
            return;
        }
        if (z2) {
            if (viewDgx instanceof TextView) {
                fxn((TextView) viewDgx, 90);
            }
            if (viewDgx2 instanceof TextView) {
                fxn((TextView) viewDgx2, 255);
                return;
            }
            return;
        }
        if (z3) {
            if (viewDgx instanceof TextView) {
                fxn((TextView) viewDgx, 255);
            }
            if (viewDgx2 instanceof TextView) {
                fxn((TextView) viewDgx2, 90);
                return;
            }
            return;
        }
        if (viewDgx instanceof TextView) {
            fxn((TextView) viewDgx, 255);
        }
        if (viewDgx2 instanceof TextView) {
            fxn((TextView) viewDgx2, 255);
        }
    }

    public void fxn(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("index", i);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.hm.gff.kg(this.tw, this.jq, "carousel_show", jSONObject);
    }

    private void fxn(TextView textView, int i) {
        int currentTextColor = textView.getCurrentTextColor();
        textView.setTextColor(Color.argb(i, Color.red(currentTextColor), Color.green(currentTextColor), Color.blue(currentTextColor)));
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.widget.rb rbVar) {
        this.hie = rbVar;
    }

    public boolean fxn(rlu rluVar) {
        JSONObject jSONObjectOptJSONObject;
        this.dgx = null;
        int i = this.kg;
        if (i != -1 && i != 0) {
            try {
                JSONObject jSONObjectGff = rluVar.gff();
                if (jSONObjectGff != null && (jSONObjectOptJSONObject = jSONObjectGff.optJSONObject("related_dpa_click")) != null) {
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("enableOpenExternalUrl");
                    int iOptInt = jSONObjectOptJSONObject.optInt("landingStyle");
                    if (zOptBoolean && iOptInt != -1) {
                        if (this.xdg != null) {
                            String strFxn = com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObjectOptJSONObject.optString("url"), this.xdg.optJSONObject(this.kg));
                            String strFxn2 = com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObjectOptJSONObject.optString("fallback_url"), this.xdg.optJSONObject(this.kg));
                            jSONObjectOptJSONObject.put("url", strFxn);
                            jSONObjectOptJSONObject.put("fallback_url", strFxn2);
                            fxn(jSONObjectOptJSONObject, this.xdg.optJSONObject(this.kg));
                        }
                        fxn(jSONObjectOptJSONObject, rluVar.fxn().dgx());
                        return true;
                    }
                    return false;
                }
            } catch (Throwable th) {
                dx.gff("UGenSwiperEvent", th.getMessage());
            }
        }
        return false;
    }

    private void fxn(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clickInfo");
        this.dgx = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    this.dgx.putOpt(next, com.bytedance.adsdk.ugeno.gff.kg.fxn((String) this.dgx.opt(next), jSONObject2));
                } catch (Throwable unused) {
                }
            }
            try {
                jSONObject.putOpt("clickInfo", this.dgx);
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean fxn(int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L1f
            r2 = 2
            if (r4 == r2) goto Lb
            r6 = 3
            if (r4 == r6) goto L1f
            goto L26
        Lb:
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            if (r4 == 0) goto L18
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 == 0) goto L18
            return r0
        L18:
            boolean r4 = com.bytedance.sdk.component.utils.je.fxn(r6)
            if (r4 != 0) goto L26
            return r0
        L1f:
            boolean r4 = com.bytedance.sdk.component.utils.je.fxn(r5)
            if (r4 != 0) goto L26
            return r0
        L26:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.dgx.bh.rb.fxn(int, java.lang.String, java.lang.String):boolean");
    }

    private void fxn(JSONObject jSONObject, View view) {
        if (fxn(jSONObject.optInt("landingStyle"), jSONObject.optString("url"), jSONObject.optString("fallback_url"))) {
            je.fxn(fxn(view), this.f20105sg instanceof Activity, jSONObject, this.tw, this.jq, qhf.fxn(this.jq), null, this.hie);
        }
    }

    private Context fxn(View view) {
        Activity activityFxn = view != null ? com.bytedance.sdk.component.utils.kg.fxn(view) : null;
        return activityFxn == null ? this.f20105sg : activityFxn;
    }
}
