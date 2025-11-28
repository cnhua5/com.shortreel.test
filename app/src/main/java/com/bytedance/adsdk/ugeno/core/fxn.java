package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class fxn {
    private String bh;
    private String fxn;
    private List<C0133fxn> gff;
    private long hm;
    private float kg;
    private long rb;

    /* renamed from: com.bytedance.adsdk.ugeno.core.fxn$fxn, reason: collision with other inner class name */
    public static class C0133fxn {
        private float bh;
        private long fxn;
        private String gff;
        private String hie;
        private long hm;
        private String jq;
        private float kg;
        private String rb;

        /* renamed from: sg, reason: collision with root package name */
        private float f19912sg;
        private float[] tw;

        public float bh() {
            return this.bh;
        }

        public long fxn() {
            return this.fxn;
        }

        public String gff() {
            return this.gff;
        }

        public String hie() {
            return this.hie;
        }

        public long hm() {
            return this.hm;
        }

        public String jq() {
            return this.jq;
        }

        public float kg() {
            return this.kg;
        }

        public String rb() {
            return this.rb;
        }

        public float sg() {
            return this.f19912sg;
        }

        public float[] tw() {
            return this.tw;
        }

        public void fxn(long j) {
            this.fxn = j;
        }

        public void gff(float f) {
            this.f19912sg = f;
        }

        public void hm(String str) {
            this.jq = str;
        }

        public void kg(long j) {
            this.hm = j;
        }

        public void fxn(float f) {
            this.kg = f;
        }

        public void gff(String str) {
            this.hie = str;
        }

        public void kg(String str) {
            this.rb = str;
        }

        public void fxn(String str) {
            this.gff = str;
        }

        public void kg(float f) {
            this.bh = f;
        }

        public void fxn(float[] fArr) {
            this.tw = fArr;
        }

        public static C0133fxn fxn(JSONObject jSONObject, com.bytedance.adsdk.ugeno.kg.gff gffVar) {
            if (jSONObject == null) {
                return null;
            }
            C0133fxn c0133fxn = new C0133fxn();
            c0133fxn.fxn(jSONObject.optLong("duration"));
            String strOptString = jSONObject.optString("loop");
            if (TextUtils.equals("infinite", strOptString)) {
                c0133fxn.fxn(-1.0f);
            } else {
                try {
                    c0133fxn.fxn(Float.parseFloat(strOptString));
                } catch (NumberFormatException unused) {
                    c0133fxn.fxn(0.0f);
                }
            }
            c0133fxn.fxn(jSONObject.optString("loopMode"));
            c0133fxn.kg(jSONObject.optString("type"));
            if (TextUtils.equals(c0133fxn.rb(), "ripple")) {
                c0133fxn.gff(jSONObject.optString("rippleColor"));
            }
            View viewDgx = gffVar.dgx();
            Context context = viewDgx != null ? viewDgx.getContext() : null;
            if (TextUtils.equals(c0133fxn.rb(), "backgroundColor")) {
                String strFxn = com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObject.optString("valueTo"), gffVar.mvp());
                int iFxn = com.bytedance.adsdk.ugeno.sg.fxn.fxn(jSONObject.optString("valueFrom"));
                int iFxn2 = com.bytedance.adsdk.ugeno.sg.fxn.fxn(strFxn);
                c0133fxn.kg(iFxn);
                c0133fxn.gff(iFxn2);
            } else if ((TextUtils.equals(c0133fxn.rb(), "translateX") || TextUtils.equals(c0133fxn.rb(), "translateY")) && context != null) {
                try {
                    float fFxn = com.bytedance.adsdk.ugeno.sg.tw.fxn(context, (float) jSONObject.optDouble("valueFrom"));
                    float fFxn2 = com.bytedance.adsdk.ugeno.sg.tw.fxn(context, (float) jSONObject.optDouble("valueTo"));
                    c0133fxn.kg(fFxn);
                    c0133fxn.gff(fFxn2);
                } catch (Exception unused2) {
                    Log.e("animation", "animation ");
                }
            } else {
                c0133fxn.kg((float) jSONObject.optDouble("valueFrom"));
                c0133fxn.gff((float) jSONObject.optDouble("valueTo"));
            }
            c0133fxn.hm(jSONObject.optString("interpolator"));
            String strFxn2 = com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObject.optString("startDelay"), gffVar.mvp());
            Log.d("TAG", "createAnimationModel: ");
            c0133fxn.kg(com.bytedance.adsdk.ugeno.sg.gff.fxn(strFxn2, 0L));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("values");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                float[] fArr = new float[jSONArrayOptJSONArray.length()];
                int i = 0;
                if ((TextUtils.equals(c0133fxn.rb(), "translateX") || TextUtils.equals(c0133fxn.rb(), "translateY")) && context != null) {
                    while (i < jSONArrayOptJSONArray.length()) {
                        fArr[i] = com.bytedance.adsdk.ugeno.sg.tw.fxn(context, (float) fxn.fxn(jSONArrayOptJSONArray.optString(i), gffVar.mvp()));
                        i++;
                    }
                } else {
                    while (i < jSONArrayOptJSONArray.length()) {
                        fArr[i] = (float) fxn.fxn(jSONArrayOptJSONArray.optString(i), gffVar.mvp());
                        i++;
                    }
                }
                c0133fxn.fxn(fArr);
            }
            return c0133fxn;
        }
    }

    public String bh() {
        return this.bh;
    }

    public String fxn() {
        return this.fxn;
    }

    public List<C0133fxn> gff() {
        return this.gff;
    }

    public long hm() {
        return this.hm;
    }

    public float kg() {
        return this.kg;
    }

    public long rb() {
        return this.rb;
    }

    public void fxn(String str) {
        this.fxn = str;
    }

    public void kg(long j) {
        this.rb = j;
    }

    public void fxn(float f) {
        this.kg = f;
    }

    public void kg(String str) {
        this.bh = str;
    }

    public void fxn(List<C0133fxn> list) {
        this.gff = list;
    }

    public void fxn(long j) {
        this.hm = j;
    }

    public static fxn fxn(String str, com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return fxn(new JSONObject(str), gffVar);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static fxn fxn(JSONObject jSONObject, com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        return fxn(jSONObject, null, gffVar);
    }

    public static fxn fxn(JSONObject jSONObject, JSONObject jSONObject2, com.bytedance.adsdk.ugeno.kg.gff gffVar) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        fxn fxnVar = new fxn();
        fxnVar.fxn(jSONObject.optString("ordering"));
        String strOptString = jSONObject.optString("loop");
        if (TextUtils.equals("infinite", strOptString)) {
            fxnVar.fxn(-1.0f);
        } else {
            try {
                fxnVar.fxn(Float.parseFloat(strOptString));
            } catch (NumberFormatException unused) {
                fxnVar.fxn(0.0f);
            }
        }
        fxnVar.fxn(jSONObject.optLong("duration", 0L));
        fxnVar.kg(com.bytedance.adsdk.ugeno.sg.gff.fxn(com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObject.optString("startDelay"), gffVar.mvp()), 0L));
        fxnVar.kg(jSONObject.optString("loopMode"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animators");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObject2 != null) {
                    com.bytedance.adsdk.ugeno.sg.kg.fxn(jSONObject2, jSONObjectOptJSONObject);
                }
                arrayList.add(C0133fxn.fxn(jSONObjectOptJSONObject, gffVar));
            }
            fxnVar.fxn(arrayList);
        }
        return fxnVar;
    }

    public static double fxn(Object obj, JSONObject jSONObject) {
        if (obj instanceof String) {
            return com.bytedance.adsdk.ugeno.sg.gff.fxn(com.bytedance.adsdk.ugeno.gff.kg.fxn((String) obj, jSONObject), AudioStats.AUDIO_AMPLITUDE_NONE);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Long) {
            return ((Double) obj).doubleValue();
        }
        return obj instanceof Integer ? ((Double) obj).doubleValue() : AudioStats.AUDIO_AMPLITUDE_NONE;
    }
}
