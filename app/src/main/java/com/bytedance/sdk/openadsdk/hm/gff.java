package com.bytedance.sdk.openadsdk.hm;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.adjust.sdk.Constants;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.rz;
import com.bytedance.sdk.openadsdk.core.mve;
import com.bytedance.sdk.openadsdk.core.mvp.kg.gff;
import com.bytedance.sdk.openadsdk.hm.fxn;
import com.bytedance.sdk.openadsdk.hm.kg;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.swx;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.pgl.ssdk.ces.out.DungeonFlag;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.thinkup.expressad.foundation.o0.on;
import com.thinkup.expressad.videocommon.oo.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class gff {

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$1 */
    public static class AnonymousClass1 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ int fxn;

        public AnonymousClass1(int i) {
            i = i;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                jSONObject.putOpt("preload_status", Integer.valueOf(i));
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$10 */
    public static class AnonymousClass10 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ int fxn;
        final /* synthetic */ float gff;
        final /* synthetic */ String hm;
        final /* synthetic */ String kg;

        public AnonymousClass10(int i, String str, float f, String str2) {
            i = i;
            str = str;
            f = f;
            str = str2;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("index", i);
                jSONObject.put("arbi_current_url", str);
                jSONObject.put("arbi_load_duration", f);
            } catch (Throwable th) {
                dx.gff(th.toString(), new Object[0]);
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$11 */
    public static class AnonymousClass11 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ int fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ int hm;
        final /* synthetic */ String kg;
        final /* synthetic */ String rb;

        public AnonymousClass11(int i, String str, String str2, int i2, String str3) {
            i = i;
            str = str;
            str = str2;
            i = i2;
            str = str3;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("index", i);
                jSONObject.put("arbi_current_url", str);
                jSONObject.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_LOAD_URL, str);
                jSONObject.put("url_flag", i);
            } catch (Throwable th) {
                dx.gff(th.toString(), new Object[0]);
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$12 */
    public static class AnonymousClass12 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        public AnonymousClass12() {
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                if (jz.gff(jzVar)) {
                    if (jzVar.ggo() != null) {
                        jSONObject.putOpt("url", jzVar.ggo().gff());
                        jSONObject.putOpt("id", jzVar.ggo().fxn());
                        jSONObject.putOpt("md5", jzVar.ggo().kg());
                    }
                    if (jzVar.zc() != null) {
                        jSONObject.putOpt("render_type", 7);
                        return jSONObject;
                    }
                } else {
                    jSONObject.putOpt("url", jzVar.zc().mvp());
                    jSONObject.putOpt("style_id", jzVar.mve());
                    if (jzVar.zc() != null) {
                        jSONObject.putOpt("render_type", 0);
                    }
                }
                return jSONObject;
            } catch (Exception e) {
                dx.gff(e.getMessage(), new Object[0]);
                return jSONObject;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$13 */
    public static class AnonymousClass13 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ int fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ jz kg;

        public AnonymousClass13(int i, jz jzVar, String str) {
            i = i;
            jzVar = jzVar;
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("trigger_type", i);
                jSONObject.put("image_mode", jzVar.pfi());
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$14 */
    public static class AnonymousClass14 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        public AnonymousClass14() {
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ad_slot_type", jzVar.md());
                jSONObject.put("interaction_method", jzVar.ln());
                return jSONObject;
            } catch (Throwable th) {
                dx.gff(th.toString(), new Object[0]);
                return jSONObject;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$15 */
    public static class AnonymousClass15 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ boolean bh;
        final /* synthetic */ jz fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ String hm;
        final /* synthetic */ long kg;
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.mvp rb;

        /* renamed from: sg */
        final /* synthetic */ int f20196sg;
        final /* synthetic */ Map tw;

        /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$15$1 */
        public class AnonymousClass1 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    com.bytedance.sdk.openadsdk.core.model.mvp mvpVar = mvpVar;
                    if (mvpVar != null) {
                        JSONObject jSONObjectFxn = mvpVar.fxn();
                        jSONObjectFxn.put("is_valid", z);
                        int i = i;
                        if (i > 0 && i <= 2) {
                            jSONObjectFxn.put("user_behavior_type", i);
                        }
                        Map map = map;
                        if (map != null) {
                            if (map.containsKey("duration")) {
                                jSONObject.put("duration", map.get("duration"));
                            }
                            for (Map.Entry entry : map.entrySet()) {
                                if (!"duration".equals(entry.getKey())) {
                                    jSONObjectFxn.put((String) entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        jSONObjectFxn.put("interaction_method", jzVar.ln());
                        if (str.equals("open_ad")) {
                            jSONObjectFxn.put("is_icon_only", jzVar.ke() ? 1 : 0);
                        }
                        jSONObject.put("ad_extra_data", jSONObjectFxn.toString());
                    }
                    jSONObject.putOpt("log_extra", jzVar.yup());
                    float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - jzVar.rg()).floatValue();
                    if (fFloatValue <= 0.0f) {
                        fFloatValue = 0.0f;
                    }
                    jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
                    jSONObject.putOpt("ua_policy", Integer.valueOf(jzVar.fqm()));
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass15(String str, jz jzVar, long j, String str2, String str3, com.bytedance.sdk.openadsdk.core.model.mvp mvpVar, boolean z, int i, Map map) {
            super(str);
            jzVar = jzVar;
            j = j;
            str = str2;
            str = str3;
            mvpVar = mvpVar;
            z = z;
            i = i;
            map = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            jz jzVar = jzVar;
            if (jzVar == null) {
                return;
            }
            gff.fxn(j, jzVar, str, str, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.15.1
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject kg() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        com.bytedance.sdk.openadsdk.core.model.mvp mvpVar = mvpVar;
                        if (mvpVar != null) {
                            JSONObject jSONObjectFxn = mvpVar.fxn();
                            jSONObjectFxn.put("is_valid", z);
                            int i = i;
                            if (i > 0 && i <= 2) {
                                jSONObjectFxn.put("user_behavior_type", i);
                            }
                            Map map = map;
                            if (map != null) {
                                if (map.containsKey("duration")) {
                                    jSONObject.put("duration", map.get("duration"));
                                }
                                for (Map.Entry entry : map.entrySet()) {
                                    if (!"duration".equals(entry.getKey())) {
                                        jSONObjectFxn.put((String) entry.getKey(), entry.getValue());
                                    }
                                }
                            }
                            jSONObjectFxn.put("interaction_method", jzVar.ln());
                            if (str.equals("open_ad")) {
                                jSONObjectFxn.put("is_icon_only", jzVar.ke() ? 1 : 0);
                            }
                            jSONObject.put("ad_extra_data", jSONObjectFxn.toString());
                        }
                        jSONObject.putOpt("log_extra", jzVar.yup());
                        float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - jzVar.rg()).floatValue();
                        if (fFloatValue <= 0.0f) {
                            fFloatValue = 0.0f;
                        }
                        jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
                        jSONObject.putOpt("ua_policy", Integer.valueOf(jzVar.fqm()));
                    } catch (Exception unused) {
                    }
                    return jSONObject;
                }
            });
            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.mvp.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn())) && "click".equals(str)) {
                com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(com.bytedance.sdk.openadsdk.bx.fxn.fxn(jzVar.pek(), true), 2, jzVar.gq());
            }
            if ("click".equals(str)) {
                mve.gff(jzVar);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$16 */
    public static class AnonymousClass16 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass16(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            return jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() throws JSONException {
            if (jSONObject == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (!jSONObject.has("duration")) {
                    return jSONObject;
                }
                jSONObject.put("duration", jSONObject.get("duration"));
                return jSONObject;
            } catch (Exception e) {
                dx.gff("TTAD.AdEvent", e.getMessage());
                return jSONObject;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$17 */
    public static class AnonymousClass17 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ sg hm;
        final /* synthetic */ int kg;
        final /* synthetic */ JSONObject rb;

        public AnonymousClass17(long j, int i, String str, sg sgVar, JSONObject jSONObject) {
            j = j;
            i = i;
            str = str;
            sgVar = sgVar;
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            sg sgVar;
            try {
                if (("feed_break".equals(str) || "feed_over".equals(str)) && (sgVar = sgVar) != null) {
                    sgVar.fxn(jSONObject);
                }
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
                jSONObject.put("percent", i);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$18 */
    public static class AnonymousClass18 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass18(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$19 */
    public static class AnonymousClass19 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;
        final /* synthetic */ JSONObject kg;

        public AnonymousClass19(long j, JSONObject jSONObject) {
            j = j;
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            return jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$2 */
    public static class AnonymousClass2 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ jz hm;
        final /* synthetic */ swx kg;

        public AnonymousClass2(long j, swx swxVar, String str, jz jzVar) {
            j = j;
            swxVar = swxVar;
            str = str;
            jzVar = jzVar;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("click_stay_time", j);
                jSONObject.put(on.o0n, swxVar.fxn);
                if (str.equals("open_ad")) {
                    jSONObject.put("is_icon_only", jzVar.ke() ? 1 : 0);
                }
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$20 */
    public static class AnonymousClass20 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ Map fxn;
        final /* synthetic */ jz kg;

        public AnonymousClass20(Map map, jz jzVar) {
            map = map;
            jzVar = jzVar;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                Map map = map;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("dp_creative_type", jzVar.bc());
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                Map map = map;
                if (map != null) {
                    Object obj = map.get("duration");
                    if (obj instanceof Long) {
                        jSONObject.put("duration", obj);
                    }
                }
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$21 */
    public static class AnonymousClass21 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ com.bytedance.sdk.openadsdk.ckl.gff.kg fxn;
        final /* synthetic */ jz gff;
        final /* synthetic */ long hm;
        final /* synthetic */ String kg;
        final /* synthetic */ String rb;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass21(String str, com.bytedance.sdk.openadsdk.ckl.gff.kg kgVar, String str2, jz jzVar, long j, String str3) {
            super(str);
            kgVar = kgVar;
            str = str2;
            jzVar = jzVar;
            j = j;
            str = str3;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            JSONObject jSONObject;
            try {
                com.bytedance.sdk.openadsdk.ckl.gff.kg kgVar = kgVar;
                if (kgVar != null) {
                    jSONObject = kgVar.kg();
                    if (jSONObject == null) {
                        try {
                            jSONObject = new JSONObject();
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    jSONObject = new JSONObject();
                }
                com.bytedance.sdk.openadsdk.ckl.gff.kg kgVar2 = kgVar;
                if (kgVar2 != null) {
                    JSONObject jSONObjectFxn = kgVar2.fxn();
                    JSONObject jSONObjectGff = kgVar.gff();
                    if (jSONObjectFxn != null) {
                        if (jSONObjectGff == null) {
                            jSONObjectGff = new JSONObject();
                        }
                        jSONObjectGff.put("pag_json_data", jSONObjectFxn.toString());
                        jSONObject.put("ad_extra_data", jSONObjectGff.toString());
                    } else if (jSONObjectGff != null) {
                        jSONObject.put("ad_extra_data", jSONObjectGff.toString());
                    }
                }
                jSONObject.putOpt("log_extra", jzVar.yup());
                jSONObject.putOpt("ua_policy", Integer.valueOf(jzVar.fqm()));
            } catch (Exception unused2) {
                jSONObject = null;
            }
            new fxn.C0214fxn(j, jzVar).kg(str).gff(str).rb(jzVar.gq()).tw(jzVar.ei()).fxn(jzVar.xga()).fxn(jSONObject).sg(jzVar.etc()).fxn((com.bytedance.sdk.openadsdk.hm.kg.fxn) null);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$22 */
    public static class AnonymousClass22 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long kg;

        public AnonymousClass22(long j) {
            j = j;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                if (jz.gff(jzVar)) {
                    if (jzVar.ggo() != null) {
                        jSONObject.putOpt("url", jzVar.ggo().gff());
                        jSONObject.putOpt("id", jzVar.ggo().fxn());
                        jSONObject.putOpt("md5", jzVar.ggo().kg());
                    }
                    if (jzVar.zc() != null) {
                        jSONObject.putOpt("render_type", 7);
                        return jSONObject;
                    }
                } else {
                    jSONObject.putOpt("url", jzVar.zc().mvp());
                    jSONObject.putOpt("style_id", jzVar.mve());
                    if (jzVar.zc() != null) {
                        jSONObject.putOpt("render_type", 0);
                    }
                }
                return jSONObject;
            } catch (Exception e) {
                dx.gff(e.getMessage(), new Object[0]);
                return jSONObject;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$23 */
    public static class AnonymousClass23 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ String fxn;
        final /* synthetic */ int kg;

        public AnonymousClass23(String str, int i) {
            str = str;
            i = i;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("is_new_playable", 1);
                jSONObject.put("is_pre_render", i);
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_event", str);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$24 */
    public static class AnonymousClass24 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ jz kg;

        public AnonymousClass24(long j, jz jzVar, String str) {
            j = j;
            jzVar = jzVar;
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                if (jz.gff(jzVar)) {
                    if (jzVar.ggo() != null) {
                        jSONObject.putOpt("url", jzVar.ggo().gff());
                        jSONObject.putOpt("id", jzVar.ggo().fxn());
                        jSONObject.putOpt("md5", jzVar.ggo().kg());
                    }
                    jSONObject.putOpt("from", str);
                    if (jzVar.zc() != null) {
                        jSONObject.putOpt("render_type", 7);
                        return jSONObject;
                    }
                } else {
                    jSONObject.put("url", jzVar.zc().mvp());
                    jSONObject.put("style_id", jzVar.mve());
                    if (jzVar.zc() != null) {
                        jSONObject.putOpt("render_type", 0);
                    }
                }
                return jSONObject;
            } catch (Exception e) {
                dx.gff(e.getMessage(), new Object[0]);
                return jSONObject;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
                return jSONObject;
            } catch (Exception e) {
                dx.gff(e.getMessage(), new Object[0]);
                return jSONObject;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$25 */
    public static class AnonymousClass25 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        public AnonymousClass25() {
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("url", jzVar.ggo().gff());
                jSONObject.putOpt("id", jzVar.ggo().fxn());
                jSONObject.putOpt("md5", jzVar.ggo().kg());
                if (jzVar.zc() != null) {
                    jSONObject.putOpt("render_type", Integer.valueOf(jzVar.zc().hm()));
                }
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$26 */
    public static class AnonymousClass26 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ String kg;

        public AnonymousClass26(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("arbi_current_url", fxnVar.gff());
                jSONObject.put("keyword", fxnVar.rmu());
            } catch (Throwable th) {
                dx.gff("TTAD.AdEvent", "onWebBehaviorKeyword", th.getMessage());
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$27 */
    public static class AnonymousClass27 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ String kg;

        public AnonymousClass27(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("arbi_current_url", fxnVar.gff());
                jSONObject.put("current_url_index", fxnVar.hm());
                jSONObject.put("arbi_load_duration", fxnVar.je());
            } catch (Throwable th) {
                dx.gff("TTAD.AdEvent", "onWebBehaviorLoad", th.getMessage());
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$28 */
    public static class AnonymousClass28 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ String kg;

        public AnonymousClass28(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("arbi_current_url", fxnVar.gff());
                jSONObject.put("current_url_index", fxnVar.hm());
                jSONObject.put("arbi_stay_duration", fxnVar.zu());
                jSONObject.put("browsing_percentage", fxnVar.ckl());
                jSONObject.put("out_focus_scene", fxnVar.xdg());
            } catch (Throwable th) {
                dx.gff("TTAD.AdEvent", "onWebBehaviorStay", th.getMessage());
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$29 */
    public static class AnonymousClass29 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ String kg;

        public AnonymousClass29(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("arbi_current_url", fxnVar.gff());
                jSONObject.put("current_url_index", fxnVar.hm());
                jSONObject.put("trigger_scroll_x", fxnVar.jq());
                jSONObject.put("trigger_scroll_y", fxnVar.hie());
                jSONObject.put("arbi_offset_y", fxnVar.dgx());
                jSONObject.put("scroll_type", fxnVar.mvp());
                jSONObject.put("scroll_duration", fxnVar.rlu());
            } catch (Throwable th) {
                dx.gff("TTAD.AdEvent", "onWebBehaviorScroll", th.getMessage());
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$3 */
    public static class AnonymousClass3 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;

        public AnonymousClass3(long j) {
            j = j;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("video_click_duration_time", j);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$30 */
    public static class AnonymousClass30 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ String kg;

        public AnonymousClass30(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            try {
                com.bytedance.sdk.openadsdk.ckl.fxn.fxn fxnVar = fxnVar;
                if (fxnVar == null || fxnVar.fxn() == -1) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("hit_type", fxnVar.fxn());
                jSONObject.put("hit_extra", fxnVar.kg());
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("arbi_current_url", fxnVar.gff());
                jSONObject.put("current_url_index", fxnVar.hm());
                jSONObject.put("arbi_start_x", fxnVar.rb());
                jSONObject.put("arbi_start_y", fxnVar.bh());
                jSONObject.put("click_duration", fxnVar.sg());
                jSONObject.put("is_trigger_jump", fxnVar.tw());
                jSONObject.put("click_type", String.valueOf(fxnVar.ud()));
            } catch (Throwable th) {
                dx.gff("TTAD.AdEvent", "onWebBehaviorClick", th.getMessage());
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$31 */
    public static class AnonymousClass31 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;
        final /* synthetic */ jz kg;

        public AnonymousClass31(long j, jz jzVar) {
            j = j;
            jzVar = jzVar;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("url", jzVar.ggo().gff());
                jSONObject.putOpt("id", jzVar.ggo().fxn());
                jSONObject.putOpt("md5", jzVar.ggo().kg());
                if (jzVar.zc() == null) {
                    return jSONObject;
                }
                jSONObject.putOpt("render_type", Integer.valueOf(jzVar.zc().hm()));
                return jSONObject;
            } catch (Exception e) {
                dx.gff(e.getMessage(), new Object[0]);
                return jSONObject;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
                return jSONObject;
            } catch (Exception e) {
                dx.gff(e.getMessage(), new Object[0]);
                return jSONObject;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$32 */
    public static class AnonymousClass32 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ String fxn;

        public AnonymousClass32(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("error_msg", str);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$33 */
    public static class AnonymousClass33 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ int gff;
        final /* synthetic */ String hm;
        final /* synthetic */ String kg;
        final /* synthetic */ long rb;

        public AnonymousClass33(String str, int i, String str2, long j) {
            str = str;
            i = i;
            str = str2;
            j = j;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                if (jz.gff(jzVar)) {
                    if (jzVar.ggo() != null) {
                        jSONObject.putOpt("url", jzVar.ggo().gff());
                        jSONObject.putOpt("id", jzVar.ggo().fxn());
                        jSONObject.putOpt("md5", jzVar.ggo().kg());
                    }
                    if (jzVar.zc() != null) {
                        jSONObject.putOpt("render_type", 7);
                    }
                } else {
                    jSONObject.putOpt("url", jzVar.zc().mvp());
                    jSONObject.putOpt("style_id", jzVar.mve());
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.putOpt("error_url", str);
                    }
                    if (jzVar.zc() != null) {
                        jSONObject.putOpt("render_type", 0);
                    }
                }
                jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                jSONObject.put("error_msg", str);
                return jSONObject;
            } catch (Exception e) {
                dx.gff(e.getMessage(), new Object[0]);
                return jSONObject;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$34 */
    public static class AnonymousClass34 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;
        final /* synthetic */ JSONObject kg;

        public AnonymousClass34(long j, JSONObject jSONObject) {
            j = j;
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            return jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
                return jSONObject;
            } catch (Exception e) {
                dx.gff("TTAD.AdEvent", e.getMessage());
                return jSONObject;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$35 */
    public static class AnonymousClass35 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;
        final /* synthetic */ JSONObject kg;

        public AnonymousClass35(long j, JSONObject jSONObject) {
            j = j;
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            return jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$36 */
    public static class AnonymousClass36 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass36(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$37 */
    public static class AnonymousClass37 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass37(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$38 */
    public static class AnonymousClass38 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass38(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$39 */
    public static class AnonymousClass39 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ long bh;
        final /* synthetic */ jz fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ boolean hm;
        final /* synthetic */ long jq;
        final /* synthetic */ JSONObject kg;
        final /* synthetic */ String rb;

        /* renamed from: sg */
        final /* synthetic */ long f20197sg;
        final /* synthetic */ String tw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass39(String str, jz jzVar, JSONObject jSONObject, String str2, boolean z, String str3, long j, long j2, String str4, long j3) {
            super(str);
            jzVar = jzVar;
            jSONObject = jSONObject;
            str = str2;
            z = z;
            str = str3;
            j = j;
            j = j2;
            str = str4;
            j = j3;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            JSONArray jSONArrayOptJSONArray;
            String strXga = jzVar.xga();
            if (jSONObject != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    String strOptString = jSONObject.optString("ad_extra_data");
                    if (!TextUtils.isEmpty(strOptString)) {
                        jSONObject = new JSONObject(strOptString);
                    }
                    if (!"click".equals(str)) {
                        jSONObject.put("device", DeviceUtils.sg(com.bytedance.sdk.openadsdk.core.rmu.fxn()).toString());
                    }
                    if ("click".equals(str)) {
                        if (z) {
                            jSONObject.put("click_scence", 1);
                        } else if (ggo.kg(jzVar)) {
                            jSONObject.put("click_scence", 3);
                        }
                    }
                    if (jzVar.hz()) {
                        try {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pag_json_data");
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = new JSONObject();
                            }
                            jSONObjectOptJSONObject.put("is_new_playable", 1);
                            if (jzVar.sr()) {
                                jSONObjectOptJSONObject.put("is_pre_render", 1);
                            }
                            jSONObject.put("pag_json_data", jSONObjectOptJSONObject.toString());
                        } catch (Throwable unused) {
                        }
                    }
                    if (com.bytedance.sdk.openadsdk.rlu.fxn.gff(jzVar)) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("pag_json_data");
                        if (jSONObjectOptJSONObject2 == null) {
                            jSONObjectOptJSONObject2 = new JSONObject();
                        }
                        jSONObjectOptJSONObject2.put("is_lp_pre_render", jzVar.lte() ? 1 : 0);
                        jSONObject.put("pag_json_data", jSONObjectOptJSONObject2.toString());
                    }
                    jSONObject.put("ad_extra_data", jSONObject.toString());
                    jSONObject.put(ITTVideoEngineEventSource.KEY_TAG, str);
                    int iOptInt = jSONObject.optInt("agg_request_type", -1);
                    if (z && iOptInt == 2) {
                        strXga = jSONObject.optString("app_log_url");
                    }
                    int i = 0;
                    if ("click".equals(str)) {
                        mve.gff(jzVar);
                        float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - jz.kg(jSONObject.optString("log_extra"))).floatValue();
                        JSONObject jSONObject2 = jSONObject;
                        if (fFloatValue <= 0.0f) {
                            fFloatValue = 0.0f;
                        }
                        jSONObject2.putOpt("show_time", Float.valueOf(fFloatValue));
                        if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.mvp.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn()))) {
                            if (z && iOptInt == 2) {
                                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("click_tracking_url");
                                if (jSONArrayOptJSONArray2 != null) {
                                    ArrayList arrayList = new ArrayList();
                                    while (i < jSONArrayOptJSONArray2.length()) {
                                        arrayList.add(jSONArrayOptJSONArray2.optString(i));
                                        i++;
                                    }
                                    com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(com.bytedance.sdk.openadsdk.bx.fxn.fxn(arrayList, true), 2, String.valueOf(j));
                                }
                            } else {
                                jz jzVar = jzVar;
                                if (jzVar != null) {
                                    com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(com.bytedance.sdk.openadsdk.bx.fxn.fxn(jzVar.pek(), true), 2, jzVar.gq());
                                }
                            }
                        }
                    } else if ("show".equals(str) && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.mvp.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn())) && z && iOptInt == 2 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("show_tracking_url")) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        while (i < jSONArrayOptJSONArray.length()) {
                            arrayList2.add(jSONArrayOptJSONArray.optString(i));
                            i++;
                        }
                        com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(com.bytedance.sdk.openadsdk.bx.fxn.fxn(arrayList2, true), 1, String.valueOf(j));
                    }
                } catch (Exception unused2) {
                }
            }
            new fxn.C0214fxn(j, jzVar).hm(str).kg(str).gff(str).rb(String.valueOf(j)).bh(String.valueOf(j)).fxn(strXga).fxn(jSONObject).tw(jzVar.ei()).sg(jzVar.etc()).fxn((com.bytedance.sdk.openadsdk.hm.kg.fxn) null);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$4 */
    public static class AnonymousClass4 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long bh;
        final /* synthetic */ int fxn;
        final /* synthetic */ long gff;
        final /* synthetic */ boolean hm;
        final /* synthetic */ String kg;
        final /* synthetic */ int rb;

        /* renamed from: sg */
        final /* synthetic */ String f20198sg;

        public AnonymousClass4(int i, String str, long j, boolean z, int i2, long j2, String str2) {
            i = i;
            str = str;
            j = j;
            z = z;
            i = i2;
            j = j2;
            str = str2;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("invisible_scene", i);
                jSONObject.put("arbi_current_url", str);
                jSONObject.put("loading_visible_time", j);
                jSONObject.put("arbi_trigger_start", z);
                jSONObject.put("arbi_convert_count", i);
                jSONObject.put("loading_start_timestamp", j);
            } catch (Throwable th) {
                dx.gff(th.toString(), new Object[0]);
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$40 */
    public static class AnonymousClass40 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;
        final /* synthetic */ JSONObject kg;

        public AnonymousClass40(long j, JSONObject jSONObject) {
            j = j;
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            try {
                JSONObject jSONObject = jSONObject;
                return jSONObject != null ? jSONObject : new JSONObject();
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                long j = j;
                if (j == -1) {
                    return jSONObject;
                }
                jSONObject.put("duration", j);
                return jSONObject;
            } catch (Exception e) {
                dx.gff("TTAD.AdEvent", e.getMessage());
                return jSONObject;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$41 */
    public static class AnonymousClass41 implements Runnable {
        public AnonymousClass41() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yws.kg(twVar, 10);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$42 */
    public static class AnonymousClass42 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ jz gff;
        final /* synthetic */ int kg;

        public AnonymousClass42(int i, jz jzVar) {
            i = i;
            jzVar = jzVar;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONArray jSONArrayOptJSONArray;
            JSONObject jSONObject = new JSONObject();
            try {
                int iHm = kgVar.hm();
                jSONObject.put(MetricsSQLiteCacheKt.METRICS_COUNT, qhf.hie(com.bytedance.sdk.openadsdk.core.rmu.fxn()));
                jSONObject.put("interceptor", iHm);
                jSONObject.put("success", kgVar.rb());
                jSONObject.put("link", kgVar.fxn());
                jSONObject.put("interaction_type", i);
                jSONObject.put("real_interaction_type", kgVar.sg());
                if (kgVar.hm() == 9) {
                    jSONObject.put("is_act_signals_api_available", kgVar.tw());
                    jSONObject.put("is_act_signals_callback", kgVar.jq());
                }
                if (!TextUtils.isEmpty(kgVar.bh())) {
                    jSONObject.put("exception_msg", kgVar.bh());
                }
                if (iHm == 2 || iHm == 5) {
                    String strKut = jzVar.kut();
                    if (!TextUtils.isEmpty(strKut) && (jSONArrayOptJSONArray = new JSONObject(strKut).optJSONArray("creatives")) != null && jSONArrayOptJSONArray.length() > 0) {
                        jSONObject.put(Constants.REFERRER_API_META, jSONArrayOptJSONArray.optJSONObject(jzVar.gff()));
                    }
                }
                return jSONObject;
            } catch (Throwable th) {
                dx.gff("TTAD.AdEvent", th.getMessage());
                return jSONObject;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$43 */
    public static class AnonymousClass43 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ Map bh;
        final /* synthetic */ boolean fxn;
        final /* synthetic */ boolean gff;
        final /* synthetic */ boolean hm;
        final /* synthetic */ boolean kg;
        final /* synthetic */ int rb;

        public AnonymousClass43(boolean z, boolean z2, boolean z3, boolean z4, int i, Map map) {
            z = z;
            z = z2;
            z = z3;
            z = z4;
            i = i;
            map = map;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("isSkip", z);
                jSONObject.put("force", z);
                jSONObject.put("isFromLandingPage", z);
                jSONObject.put("finishing", z);
                jSONObject.put("from", i);
                Map map = map;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                }
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$44 */
    public static class AnonymousClass44 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;
        final /* synthetic */ int gff;
        final /* synthetic */ int hm;
        final /* synthetic */ jz kg;

        public AnonymousClass44(long j, jz jzVar, int i, int i2) {
            j = j;
            jzVar = jzVar;
            i = i;
            i = i2;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                jSONObject.putOpt("interaction_method", Integer.valueOf(jzVar.ln()));
                jSONObject.put("first_page", i);
                jSONObject.put("preload_h5_type", jzVar.ci());
                int i = i;
                if (i >= 0) {
                    jSONObject.putOpt("preload_status", Integer.valueOf(i));
                }
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", Math.min(j, TTAdConstant.AD_MAX_EVENT_TIME));
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$45 */
    public static class AnonymousClass45 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ String bh;
        final /* synthetic */ long fxn;
        final /* synthetic */ boolean gff;
        final /* synthetic */ jz hm;
        final /* synthetic */ String kg;
        final /* synthetic */ String rb;

        /* renamed from: sg */
        final /* synthetic */ int f20199sg;
        final /* synthetic */ String tw;

        public AnonymousClass45(long j, String str, boolean z, jz jzVar, String str2, String str3, int i, String str4) {
            j = j;
            str = str;
            z = z;
            jzVar = jzVar;
            str = str2;
            str = str3;
            i = i;
            str = str4;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            jz.fxn fxnVarHx;
            rz rzVarJt;
            JSONObject jSONObject = new JSONObject();
            try {
                String str = str;
                int iHashCode = str.hashCode();
                if (iHashCode != -1606803861) {
                    if (iHashCode != 3107) {
                        if (iHashCode == 2989536 && str.equals("adv3") && (rzVarJt = jzVar.jt()) != null) {
                            jSONObject.putOpt("url", rzVarJt.gff());
                            jSONObject.putOpt("id", rzVarJt.fxn());
                            jSONObject.putOpt("md5", rzVarJt.kg());
                        }
                    } else if (str.equals("ad") && (fxnVarHx = jzVar.hx()) != null) {
                        jSONObject.putOpt("url", fxnVarHx.rlu());
                        jSONObject.putOpt("id", fxnVarHx.hm());
                        jSONObject.putOpt("md5", fxnVarHx.zu());
                    }
                } else if (str.equals("endcard")) {
                    if (z) {
                        com.bytedance.sdk.openadsdk.core.dgx.tw.fxn fxnVarAx = jzVar.ax();
                        if (fxnVarAx != null) {
                            jSONObject.putOpt("url", fxnVarAx.gff());
                            jSONObject.putOpt("id", fxnVarAx.fxn());
                            jSONObject.putOpt("md5", fxnVarAx.kg());
                        }
                    } else {
                        com.bytedance.sdk.openadsdk.core.dgx.tw.fxn fxnVarGgo = jzVar.ggo();
                        if (fxnVarGgo != null) {
                            jSONObject.putOpt("url", fxnVarGgo.gff());
                            jSONObject.putOpt("id", fxnVarGgo.fxn());
                            jSONObject.putOpt("md5", fxnVarGgo.kg());
                        }
                    }
                }
                jSONObject.put("ugen_status", str);
                jSONObject.put("from", str);
                jSONObject.put("ugen_scene", str);
                if ("fail".equals(str)) {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                    jSONObject.put("error_msg", str);
                    return jSONObject;
                }
            } catch (Throwable th) {
                try {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, 133);
                    jSONObject.put("error_msg", "send template error " + th.getMessage());
                } catch (Throwable unused) {
                }
            }
            return jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$46 */
    public static class AnonymousClass46 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass46(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$47 */
    public static class AnonymousClass47 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass47(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$48 */
    public static class AnonymousClass48 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass48(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$49 */
    public static class AnonymousClass49 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ Map fxn;

        public AnonymousClass49(Map map) {
            map = map;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() throws JSONException {
            try {
                if (map == null) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                return jSONObject;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$5 */
    public static class AnonymousClass5 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ boolean fxn;
        final /* synthetic */ long kg;

        public AnonymousClass5(boolean z, long j) {
            z = z;
            j = j;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("if_lp_loading_success", z ? 1 : 2);
                return jSONObject;
            } catch (Throwable th) {
                dx.gff(th.toString(), new Object[0]);
                return jSONObject;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
                return jSONObject;
            } catch (Throwable th) {
                dx.gff(th.toString(), new Object[0]);
                return jSONObject;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$50 */
    public static class AnonymousClass50 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass50(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$51 */
    public static class AnonymousClass51 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ JSONObject bh;
        final /* synthetic */ jz fxn;
        final /* synthetic */ long gff;
        final /* synthetic */ String hm;
        final /* synthetic */ String kg;
        final /* synthetic */ JSONObject rb;

        /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$51$1 */
        public class AnonymousClass1 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
            final /* synthetic */ String fxn;

            public AnonymousClass1(String str) {
                str = str;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                JSONObject jSONObject = jSONObject;
                return jSONObject == null ? gff.kg(jzVar, new JSONObject()) : gff.kg(jzVar, jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                try {
                    AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                    JSONObject jSONObject = jSONObject;
                    if (jSONObject != null) {
                        jSONObject.put("interaction_method", jzVar.ln());
                        AnonymousClass51 anonymousClass512 = AnonymousClass51.this;
                        jSONObject.put("real_interaction_method", jzVar.fe());
                        jSONObject.put(m.mmn, com.bytedance.sdk.openadsdk.core.rmu.hm().mvp(String.valueOf(jzVar.xs())));
                        jSONObject.put("au_show", str);
                        return jSONObject;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("interaction_method", jzVar.ln());
                    jSONObject2.put("real_interaction_method", jzVar.fe());
                    jSONObject2.put(m.mmn, com.bytedance.sdk.openadsdk.core.rmu.hm().mvp(String.valueOf(jzVar.xs())));
                    jSONObject2.put("au_show", str);
                    return jSONObject2;
                } catch (Throwable unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() throws JSONException {
                Object obj;
                try {
                    mve.kg(jzVar);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("log_extra", jzVar.yup());
                        float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - jzVar.rg()).floatValue();
                        if (fFloatValue <= 0.0f) {
                            fFloatValue = 0.0f;
                        }
                        jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
                        jSONObject.putOpt("ua_policy", Integer.valueOf(jzVar.fqm()));
                        String strIg = jzVar.ig();
                        if (!TextUtils.isEmpty(strIg) && !TextUtils.isEmpty(strIg)) {
                            try {
                                jSONObject.put("ttdsp_price", Math.round(Float.parseFloat(strIg) * 100000.0f));
                            } catch (Throwable th) {
                                jSONObject.put("ttdsp_price", 0);
                                dx.gff("TTAD.AdEvent", th.getMessage());
                            }
                        }
                        if (jzVar.of() == null) {
                            return jSONObject;
                        }
                        try {
                            Object obj2 = jzVar.of().get(TTAdConstant.SDK_BIDDING_TYPE);
                            if (obj2 == null || Integer.parseInt(obj2.toString()) != 2 || (obj = jzVar.of().get("price")) == null) {
                                return jSONObject;
                            }
                            jSONObject.put("ttdsp_price", Math.round(Double.parseDouble(obj.toString()) * 100000.0d));
                            return jSONObject;
                        } catch (Throwable th2) {
                            dx.fxn("TTAD.AdEvent", "client bidding price error: ", th2);
                            return jSONObject;
                        }
                    } catch (Exception unused) {
                        return jSONObject;
                    }
                } catch (Exception unused2) {
                    return null;
                }
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$51$2 */
        public class AnonymousClass2 implements Runnable {
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("auto_click", true);
                    AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                    gff.kg(jzVar, str, "click", jSONObject);
                } catch (Exception unused) {
                    dx.gff("TTAD.AdEvent", "ugen click exception");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass51(String str, jz jzVar, String str2, long j, String str3, JSONObject jSONObject, JSONObject jSONObject2) {
            super(str);
            jzVar = jzVar;
            str = str2;
            j = j;
            str = str3;
            jSONObject = jSONObject;
            jSONObject = jSONObject2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strFxn;
            if (com.bytedance.sdk.openadsdk.core.rmu.hm().zz()) {
                strFxn = com.bytedance.sdk.openadsdk.core.hie.fxn.fxn.fxn((Application) com.bytedance.sdk.openadsdk.core.rmu.fxn()).fxn(str, DeviceUtils.fxn(), jzVar.xs());
            } else {
                strFxn = "none";
            }
            gff.fxn(j, jzVar, str, str, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.51.1
                final /* synthetic */ String fxn;

                public AnonymousClass1(String strFxn2) {
                    str = strFxn2;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject fxn() {
                    AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                    JSONObject jSONObject = jSONObject;
                    return jSONObject == null ? gff.kg(jzVar, new JSONObject()) : gff.kg(jzVar, jSONObject);
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject gff() {
                    try {
                        AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                        JSONObject jSONObject = jSONObject;
                        if (jSONObject != null) {
                            jSONObject.put("interaction_method", jzVar.ln());
                            AnonymousClass51 anonymousClass512 = AnonymousClass51.this;
                            jSONObject.put("real_interaction_method", jzVar.fe());
                            jSONObject.put(m.mmn, com.bytedance.sdk.openadsdk.core.rmu.hm().mvp(String.valueOf(jzVar.xs())));
                            jSONObject.put("au_show", str);
                            return jSONObject;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("interaction_method", jzVar.ln());
                        jSONObject2.put("real_interaction_method", jzVar.fe());
                        jSONObject2.put(m.mmn, com.bytedance.sdk.openadsdk.core.rmu.hm().mvp(String.valueOf(jzVar.xs())));
                        jSONObject2.put("au_show", str);
                        return jSONObject2;
                    } catch (Throwable unused) {
                        return null;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject kg() throws JSONException {
                    Object obj;
                    try {
                        mve.kg(jzVar);
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.putOpt("log_extra", jzVar.yup());
                            float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - jzVar.rg()).floatValue();
                            if (fFloatValue <= 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
                            jSONObject.putOpt("ua_policy", Integer.valueOf(jzVar.fqm()));
                            String strIg = jzVar.ig();
                            if (!TextUtils.isEmpty(strIg) && !TextUtils.isEmpty(strIg)) {
                                try {
                                    jSONObject.put("ttdsp_price", Math.round(Float.parseFloat(strIg) * 100000.0f));
                                } catch (Throwable th) {
                                    jSONObject.put("ttdsp_price", 0);
                                    dx.gff("TTAD.AdEvent", th.getMessage());
                                }
                            }
                            if (jzVar.of() == null) {
                                return jSONObject;
                            }
                            try {
                                Object obj2 = jzVar.of().get(TTAdConstant.SDK_BIDDING_TYPE);
                                if (obj2 == null || Integer.parseInt(obj2.toString()) != 2 || (obj = jzVar.of().get("price")) == null) {
                                    return jSONObject;
                                }
                                jSONObject.put("ttdsp_price", Math.round(Double.parseDouble(obj.toString()) * 100000.0d));
                                return jSONObject;
                            } catch (Throwable th2) {
                                dx.fxn("TTAD.AdEvent", "client bidding price error: ", th2);
                                return jSONObject;
                            }
                        } catch (Exception unused) {
                            return jSONObject;
                        }
                    } catch (Exception unused2) {
                        return null;
                    }
                }
            });
            if ("show".equals(str)) {
                if (!jzVar.cut()) {
                    if (jzVar.obr()) {
                        com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(jzVar.ul(), new gff.kg("show_urls", jzVar));
                    } else {
                        gff.fxn(jzVar);
                    }
                }
                JSONObject jSONObject = jSONObject;
                if (jSONObject != null) {
                    int iOptInt = jSONObject.optInt("dynamic_show_type");
                    if (jzVar.swx() == 1 && (iOptInt == 7 || iOptInt == 10)) {
                        com.bytedance.sdk.component.utils.jq.fxn().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.gff.51.2
                            public AnonymousClass2() {
                            }

                            @Override // java.lang.Runnable
                            public void run() throws JSONException {
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("auto_click", true);
                                    AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                                    gff.kg(jzVar, str, "click", jSONObject2);
                                } catch (Exception unused) {
                                    dx.gff("TTAD.AdEvent", "ugen click exception");
                                }
                            }
                        }, com.bytedance.sdk.openadsdk.core.settings.rlu.jt().bgy());
                    }
                }
                com.bytedance.sdk.openadsdk.core.hie.gff.fxn(jzVar, strFxn2);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$52 */
    public static class AnonymousClass52 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ String fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ jz hm;
        final /* synthetic */ sg kg;

        public AnonymousClass52(String str, sg sgVar, String str2, jz jzVar) {
            str = str;
            sgVar = sgVar;
            str = str2;
            jzVar = jzVar;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            try {
                sg sgVar = sgVar;
                if (sgVar == null || sgVar.kg() == null) {
                    return null;
                }
                JSONObject jSONObjectKg = sgVar.kg();
                if (str.equals("open_ad")) {
                    jSONObjectKg.put("is_icon_only", jzVar.ke() ? 1 : 0);
                }
                return jSONObjectKg;
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", str);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$6 */
    public static class AnonymousClass6 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;

        public AnonymousClass6(long j) {
            j = j;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
            } catch (Throwable th) {
                dx.gff("TTAD.AdEvent", th.getMessage());
            }
            jSONObject.toString();
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$7 */
    public static class AnonymousClass7 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ int fxn;

        public AnonymousClass7(int i) {
            i = i;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.rlu.jt().lz());
                return jSONObject;
            } catch (Throwable th) {
                dx.gff(th.toString(), new Object[0]);
                return jSONObject;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$8 */
    public static class AnonymousClass8 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ int fxn;

        public AnonymousClass8(int i) {
            i = i;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.rlu.jt().lz());
                return jSONObject;
            } catch (Throwable th) {
                dx.gff(th.toString(), new Object[0]);
                return jSONObject;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$9 */
    public static class AnonymousClass9 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ int fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ int kg;

        public AnonymousClass9(int i, int i2, String str) {
            i = i;
            i = i2;
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("new_index", i);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject gff() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("index", i);
                jSONObject.put("arbi_current_url", str);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public static void bh(jz jzVar, String str, JSONObject jSONObject) {
        fxn(System.currentTimeMillis(), jzVar, str, "click_playable_button", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.48
            final /* synthetic */ JSONObject fxn;

            public AnonymousClass48(JSONObject jSONObject2) {
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                return jSONObject;
            }
        });
    }

    public static void gff(jz jzVar, String str, long j) {
        fxn(System.currentTimeMillis(), jzVar, str, "load_feeling_duration", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.6
            final /* synthetic */ long fxn;

            public AnonymousClass6(long j2) {
                j = j2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable th) {
                    dx.gff("TTAD.AdEvent", th.getMessage());
                }
                jSONObject.toString();
                return jSONObject;
            }
        });
    }

    public static void hm(jz jzVar, String str, int i) {
        fxn(System.currentTimeMillis(), jzVar, str, "material_status", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.13
            final /* synthetic */ int fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ jz kg;

            public AnonymousClass13(int i2, jz jzVar2, String str2) {
                i = i2;
                jzVar = jzVar2;
                str = str2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("trigger_type", i);
                    jSONObject.put("image_mode", jzVar.pfi());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static JSONObject kg(jz jzVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (ggo.kg(jzVar) && jzVar.hz()) {
            try {
                jSONObject.put("is_new_playable", 1);
            } catch (Throwable th) {
                dx.gff(th.getMessage(), new Object[0]);
            }
        }
        fxn(jSONObject);
        return jSONObject;
    }

    public static void rb(jz jzVar, com.bytedance.sdk.openadsdk.ckl.fxn.fxn fxnVar, String str) {
        fxn(System.currentTimeMillis(), jzVar, str, "web_behavior_click", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.30
            final /* synthetic */ String kg;

            public AnonymousClass30(String str2) {
                str = str2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                try {
                    com.bytedance.sdk.openadsdk.ckl.fxn.fxn fxnVar2 = fxnVar;
                    if (fxnVar2 == null || fxnVar2.fxn() == -1) {
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("hit_type", fxnVar.fxn());
                    jSONObject.put("hit_extra", fxnVar.kg());
                    return jSONObject;
                } catch (Throwable unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("arbi_current_url", fxnVar.gff());
                    jSONObject.put("current_url_index", fxnVar.hm());
                    jSONObject.put("arbi_start_x", fxnVar.rb());
                    jSONObject.put("arbi_start_y", fxnVar.bh());
                    jSONObject.put("click_duration", fxnVar.sg());
                    jSONObject.put("is_trigger_jump", fxnVar.tw());
                    jSONObject.put("click_type", String.valueOf(fxnVar.ud()));
                } catch (Throwable th) {
                    dx.gff("TTAD.AdEvent", "onWebBehaviorClick", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    @WorkerThread
    public static void fxn() throws ClassNotFoundException {
        try {
            Class.forName(gff.class.getName());
        } catch (ClassNotFoundException unused) {
        }
    }

    public static void gff(jz jzVar, String str, int i) {
        fxn(System.currentTimeMillis(), jzVar, str, "check_meta_more", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.8
            final /* synthetic */ int fxn;

            public AnonymousClass8(int i2) {
                i = i2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.rlu.jt().lz());
                    return jSONObject;
                } catch (Throwable th) {
                    dx.gff(th.toString(), new Object[0]);
                    return jSONObject;
                }
            }
        });
    }

    public static void hm(jz jzVar, com.bytedance.sdk.openadsdk.ckl.fxn.fxn fxnVar, String str) {
        fxn(System.currentTimeMillis(), jzVar, str, "web_behavior_scroll", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.29
            final /* synthetic */ String kg;

            public AnonymousClass29(String str2) {
                str = str2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("arbi_current_url", fxnVar.gff());
                    jSONObject.put("current_url_index", fxnVar.hm());
                    jSONObject.put("trigger_scroll_x", fxnVar.jq());
                    jSONObject.put("trigger_scroll_y", fxnVar.hie());
                    jSONObject.put("arbi_offset_y", fxnVar.dgx());
                    jSONObject.put("scroll_type", fxnVar.mvp());
                    jSONObject.put("scroll_duration", fxnVar.rlu());
                } catch (Throwable th) {
                    dx.gff("TTAD.AdEvent", "onWebBehaviorScroll", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void rb(jz jzVar, String str, JSONObject jSONObject) {
        fxn(System.currentTimeMillis(), jzVar, str, "click_next_ad_button", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.47
            final /* synthetic */ JSONObject fxn;

            public AnonymousClass47(JSONObject jSONObject2) {
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                return jSONObject;
            }
        });
    }

    public static class fxn {

        /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$fxn$1 */
        public static class AnonymousClass1 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
            final /* synthetic */ JSONObject fxn;

            public AnonymousClass1(JSONObject jSONObject) {
                jSONObject = jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                return jSONObject;
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$fxn$2 */
        public static class AnonymousClass2 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
            final /* synthetic */ int fxn;
            final /* synthetic */ int kg;

            public AnonymousClass2(int i, int i2) {
                i = i;
                i = i2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("all_times", i);
                    jSONObject.put("hit_times", i);
                    return jSONObject;
                } catch (Throwable th) {
                    Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    return jSONObject;
                }
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$fxn$3 */
        public static class AnonymousClass3 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
            final /* synthetic */ long fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ jz hm;
            final /* synthetic */ ILoader kg;

            public AnonymousClass3(long j, ILoader iLoader, String str, jz jzVar) {
                j = j;
                iLoader = iLoader;
                str = str;
                jzVar = jzVar;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(jz.kg, jzVar.on() ? 1 : 0);
                    return jSONObject;
                } catch (Throwable unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    int iFxn = com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(iLoader, str);
                    jSONObject.put("url", jzVar.rhk());
                    jSONObject.put("channel_name", jzVar.wh());
                    jSONObject.put("interceptor_status", (TextUtils.isEmpty(jzVar.wh()) || iFxn <= 0) ? 0 : 1);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("resource_count", iFxn);
                    jSONObject.put("resource_info", jSONObject2);
                    return jSONObject;
                } catch (Throwable th) {
                    Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    return jSONObject;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                    return jSONObject;
                } catch (Throwable th) {
                    Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    return jSONObject;
                }
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$fxn$4 */
        public static class AnonymousClass4 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
            final /* synthetic */ int bh;
            final /* synthetic */ int gff;
            final /* synthetic */ int hm;
            final /* synthetic */ int kg;
            final /* synthetic */ int rb;

            public AnonymousClass4(int i, int i2, int i3, int i4, int i5) {
                i = i;
                i = i2;
                i = i3;
                i = i4;
                i = i5;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("next_url", jzVar.rhk());
                    jSONObject.put("channel_name", jzVar.wh());
                    jSONObject.put("preload_status", i <= 0 ? 0 : 2);
                    jSONObject.put("first_page", i);
                    jSONObject.put("preload_h5_type", jzVar.ci());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("channel_response", i);
                    jSONObject2.put("failResourceCount", i);
                    jSONObject2.put("successCount", i);
                    jSONObject2.put("failCount", i);
                    jSONObject.put("resource_info", jSONObject2);
                    return jSONObject;
                } catch (Throwable th) {
                    Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    return jSONObject;
                }
            }
        }

        public static void fxn(String str, JSONObject jSONObject, jz jzVar) {
            String strFxn = qhf.fxn(jzVar);
            if (strFxn == null) {
                return;
            }
            gff.fxn(System.currentTimeMillis(), jzVar, strFxn + "_landingpage", str, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.fxn.1
                final /* synthetic */ JSONObject fxn;

                public AnonymousClass1(JSONObject jSONObject2) {
                    jSONObject = jSONObject2;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject gff() {
                    return jSONObject;
                }
            });
        }

        public static void fxn(int i, int i2, jz jzVar) {
            String strFxn = qhf.fxn(jzVar);
            if (strFxn == null) {
                return;
            }
            gff.fxn(System.currentTimeMillis(), jzVar, strFxn + "_landingpage", "local_res_hit_rate", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.fxn.2
                final /* synthetic */ int fxn;
                final /* synthetic */ int kg;

                public AnonymousClass2(int i22, int i3) {
                    i = i22;
                    i = i3;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject gff() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("all_times", i);
                        jSONObject.put("hit_times", i);
                        return jSONObject;
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                        return jSONObject;
                    }
                }
            });
        }

        public static void fxn(long j, jz jzVar, String str, ILoader iLoader, String str2) {
            if (str == null) {
                return;
            }
            gff.fxn(System.currentTimeMillis(), jzVar, str, "landingpage_init", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.fxn.3
                final /* synthetic */ long fxn;
                final /* synthetic */ String gff;
                final /* synthetic */ jz hm;
                final /* synthetic */ ILoader kg;

                public AnonymousClass3(long j2, ILoader iLoader2, String str22, jz jzVar2) {
                    j = j2;
                    iLoader = iLoader2;
                    str = str22;
                    jzVar = jzVar2;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject fxn() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(jz.kg, jzVar.on() ? 1 : 0);
                        return jSONObject;
                    } catch (Throwable unused) {
                        return null;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject gff() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int iFxn = com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(iLoader, str);
                        jSONObject.put("url", jzVar.rhk());
                        jSONObject.put("channel_name", jzVar.wh());
                        jSONObject.put("interceptor_status", (TextUtils.isEmpty(jzVar.wh()) || iFxn <= 0) ? 0 : 1);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("resource_count", iFxn);
                        jSONObject.put("resource_info", jSONObject2);
                        return jSONObject;
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                        return jSONObject;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject kg() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("duration", j);
                        return jSONObject;
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                        return jSONObject;
                    }
                }
            });
        }

        public static void fxn(int i, int i2, int i3, int i4, jz jzVar, String str, int i5) {
            if (str == null || TextUtils.isEmpty(jzVar.wh())) {
                return;
            }
            gff.fxn(System.currentTimeMillis(), jzVar, str, "landing_page_resource_detail", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.fxn.4
                final /* synthetic */ int bh;
                final /* synthetic */ int gff;
                final /* synthetic */ int hm;
                final /* synthetic */ int kg;
                final /* synthetic */ int rb;

                public AnonymousClass4(int i6, int i52, int i22, int i32, int i42) {
                    i = i6;
                    i = i52;
                    i = i22;
                    i = i32;
                    i = i42;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject gff() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("next_url", jzVar.rhk());
                        jSONObject.put("channel_name", jzVar.wh());
                        jSONObject.put("preload_status", i <= 0 ? 0 : 2);
                        jSONObject.put("first_page", i);
                        jSONObject.put("preload_h5_type", jzVar.ci());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("channel_response", i);
                        jSONObject2.put("failResourceCount", i);
                        jSONObject2.put("successCount", i);
                        jSONObject2.put("failCount", i);
                        jSONObject.put("resource_info", jSONObject2);
                        return jSONObject;
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                        return jSONObject;
                    }
                }
            });
        }
    }

    public static void fxn(jz jzVar, String str, int i) {
        fxn(System.currentTimeMillis(), jzVar, str, "open_url_h5", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.1
            final /* synthetic */ int fxn;

            public AnonymousClass1(int i2) {
                i = i2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.putOpt("preload_status", Integer.valueOf(i));
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gff(jz jzVar, String str) {
        if (jzVar == null || !jz.gff(jzVar) || jzVar.ggo() == null) {
            return;
        }
        fxn(System.currentTimeMillis(), jzVar, str, "endcard_show", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.25
            public AnonymousClass25() {
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("url", jzVar.ggo().gff());
                    jSONObject.putOpt("id", jzVar.ggo().fxn());
                    jSONObject.putOpt("md5", jzVar.ggo().kg());
                    if (jzVar.zc() != null) {
                        jSONObject.putOpt("render_type", Integer.valueOf(jzVar.zc().hm()));
                    }
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void hm(jz jzVar, String str, JSONObject jSONObject) {
        fxn(System.currentTimeMillis(), jzVar, str, "show_next_ad_hint", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.46
            final /* synthetic */ JSONObject fxn;

            public AnonymousClass46(JSONObject jSONObject2) {
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                return jSONObject;
            }
        });
    }

    public static void fxn(jz jzVar, String str) {
        fxn(System.currentTimeMillis(), jzVar, str, "endcard_load_start", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.12
            public AnonymousClass12() {
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (jz.gff(jzVar)) {
                        if (jzVar.ggo() != null) {
                            jSONObject.putOpt("url", jzVar.ggo().gff());
                            jSONObject.putOpt("id", jzVar.ggo().fxn());
                            jSONObject.putOpt("md5", jzVar.ggo().kg());
                        }
                        if (jzVar.zc() != null) {
                            jSONObject.putOpt("render_type", 7);
                            return jSONObject;
                        }
                    } else {
                        jSONObject.putOpt("url", jzVar.zc().mvp());
                        jSONObject.putOpt("style_id", jzVar.mve());
                        if (jzVar.zc() != null) {
                            jSONObject.putOpt("render_type", 0);
                        }
                    }
                    return jSONObject;
                } catch (Exception e) {
                    dx.gff(e.getMessage(), new Object[0]);
                    return jSONObject;
                }
            }
        });
    }

    public static void fxn(jz jzVar, String str, long j) {
        fxn(System.currentTimeMillis(), jzVar, str, "endcard_load_finish", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.22
            final /* synthetic */ long kg;

            public AnonymousClass22(long j2) {
                j = j2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (jz.gff(jzVar)) {
                        if (jzVar.ggo() != null) {
                            jSONObject.putOpt("url", jzVar.ggo().gff());
                            jSONObject.putOpt("id", jzVar.ggo().fxn());
                            jSONObject.putOpt("md5", jzVar.ggo().kg());
                        }
                        if (jzVar.zc() != null) {
                            jSONObject.putOpt("render_type", 7);
                            return jSONObject;
                        }
                    } else {
                        jSONObject.putOpt("url", jzVar.zc().mvp());
                        jSONObject.putOpt("style_id", jzVar.mve());
                        if (jzVar.zc() != null) {
                            jSONObject.putOpt("render_type", 0);
                        }
                    }
                    return jSONObject;
                } catch (Exception e) {
                    dx.gff(e.getMessage(), new Object[0]);
                    return jSONObject;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gff(jz jzVar, com.bytedance.sdk.openadsdk.ckl.fxn.fxn fxnVar, String str) {
        fxn(System.currentTimeMillis(), jzVar, str, "web_behavior_stay", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.28
            final /* synthetic */ String kg;

            public AnonymousClass28(String str2) {
                str = str2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("arbi_current_url", fxnVar.gff());
                    jSONObject.put("current_url_index", fxnVar.hm());
                    jSONObject.put("arbi_stay_duration", fxnVar.zu());
                    jSONObject.put("browsing_percentage", fxnVar.ckl());
                    jSONObject.put("out_focus_scene", fxnVar.xdg());
                } catch (Throwable th) {
                    dx.gff("TTAD.AdEvent", "onWebBehaviorStay", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void fxn(jz jzVar, String str, long j, int i, String str2, String str3) {
        fxn(System.currentTimeMillis(), jzVar, str, "endcard_load_fail", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.33
            final /* synthetic */ int gff;
            final /* synthetic */ String hm;
            final /* synthetic */ String kg;
            final /* synthetic */ long rb;

            public AnonymousClass33(String str32, int i2, String str22, long j2) {
                str = str32;
                i = i2;
                str = str22;
                j = j2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (jz.gff(jzVar)) {
                        if (jzVar.ggo() != null) {
                            jSONObject.putOpt("url", jzVar.ggo().gff());
                            jSONObject.putOpt("id", jzVar.ggo().fxn());
                            jSONObject.putOpt("md5", jzVar.ggo().kg());
                        }
                        if (jzVar.zc() != null) {
                            jSONObject.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject.putOpt("url", jzVar.zc().mvp());
                        jSONObject.putOpt("style_id", jzVar.mve());
                        if (!TextUtils.isEmpty(str)) {
                            jSONObject.putOpt("error_url", str);
                        }
                        if (jzVar.zc() != null) {
                            jSONObject.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                    jSONObject.put("error_msg", str);
                    return jSONObject;
                } catch (Exception e) {
                    dx.gff(e.getMessage(), new Object[0]);
                    return jSONObject;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gff(jz jzVar, String str, String str2, JSONObject jSONObject) {
        if (jzVar == null || jSONObject == null) {
            return;
        }
        fxn(System.currentTimeMillis(), jzVar, str, str2, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.36
            final /* synthetic */ JSONObject fxn;

            public AnonymousClass36(JSONObject jSONObject2) {
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                return jSONObject;
            }
        });
    }

    public static void kg(jz jzVar, String str, long j) {
        if (jzVar != null && j > 0 && j < 200000) {
            fxn(System.currentTimeMillis(), jzVar, str, "video_click_duration", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.3
                final /* synthetic */ long fxn;

                public AnonymousClass3(long j2) {
                    j = j2;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject gff() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("video_click_duration_time", j);
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void fxn(jz jzVar, String str, long j, int i, int i2) {
        fxn(System.currentTimeMillis(), jzVar, str, "load", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.44
            final /* synthetic */ long fxn;
            final /* synthetic */ int gff;
            final /* synthetic */ int hm;
            final /* synthetic */ jz kg;

            public AnonymousClass44(long j2, jz jzVar2, int i22, int i3) {
                j = j2;
                jzVar = jzVar2;
                i = i22;
                i = i3;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.putOpt("interaction_method", Integer.valueOf(jzVar.ln()));
                    jSONObject.put("first_page", i);
                    jSONObject.put("preload_h5_type", jzVar.ci());
                    int i3 = i;
                    if (i3 >= 0) {
                        jSONObject.putOpt("preload_status", Integer.valueOf(i3));
                    }
                } catch (Exception unused) {
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", Math.min(j, TTAdConstant.AD_MAX_EVENT_TIME));
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gff(jz jzVar, String str, JSONObject jSONObject) {
        if (jzVar == null) {
            return;
        }
        fxn(jzVar, str, -1L, jSONObject);
    }

    public static void kg(jz jzVar, String str, int i) {
        fxn(System.currentTimeMillis(), jzVar, str, "check_meta", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.7
            final /* synthetic */ int fxn;

            public AnonymousClass7(int i2) {
                i = i2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.rlu.jt().lz());
                    return jSONObject;
                } catch (Throwable th) {
                    dx.gff(th.toString(), new Object[0]);
                    return jSONObject;
                }
            }
        });
    }

    public static void fxn(String str, jz jzVar, String str2, Map<String, Object> map) {
        fxn(System.currentTimeMillis(), jzVar, str2, str, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.49
            final /* synthetic */ Map fxn;

            public AnonymousClass49(Map map2) {
                map = map2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() throws JSONException {
                try {
                    if (map == null) {
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                    return jSONObject;
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void kg(jz jzVar, String str) {
        fxn(System.currentTimeMillis(), jzVar, str, "picture_click", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.14
            public AnonymousClass14() {
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("ad_slot_type", jzVar.md());
                    jSONObject.put("interaction_method", jzVar.ln());
                    return jSONObject;
                } catch (Throwable th) {
                    dx.gff(th.toString(), new Object[0]);
                    return jSONObject;
                }
            }
        });
    }

    public static void fxn(long j, jz jzVar, String str, String str2, JSONObject jSONObject) {
        fxn(j, jzVar, str, str2, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.50
            final /* synthetic */ JSONObject fxn;

            public AnonymousClass50(JSONObject jSONObject2) {
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                return jSONObject;
            }
        });
    }

    public static void kg(jz jzVar, String str, String str2, JSONObject jSONObject) {
        fxn(System.currentTimeMillis(), jzVar, str, str2, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.18
            final /* synthetic */ JSONObject fxn;

            public AnonymousClass18(JSONObject jSONObject2) {
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void fxn(jz jzVar, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        fxn(jzVar, "show", str, jSONObject, jSONObject2);
    }

    public static void kg(long j, jz jzVar, String str, String str2) {
        fxn(System.currentTimeMillis(), jzVar, str, "endcard_feeling_duraion", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.24
            final /* synthetic */ long fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ jz kg;

            public AnonymousClass24(long j2, jz jzVar2, String str22) {
                j = j2;
                jzVar = jzVar2;
                str = str22;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (jz.gff(jzVar)) {
                        if (jzVar.ggo() != null) {
                            jSONObject.putOpt("url", jzVar.ggo().gff());
                            jSONObject.putOpt("id", jzVar.ggo().fxn());
                            jSONObject.putOpt("md5", jzVar.ggo().kg());
                        }
                        jSONObject.putOpt("from", str);
                        if (jzVar.zc() != null) {
                            jSONObject.putOpt("render_type", 7);
                            return jSONObject;
                        }
                    } else {
                        jSONObject.put("url", jzVar.zc().mvp());
                        jSONObject.put("style_id", jzVar.mve());
                        if (jzVar.zc() != null) {
                            jSONObject.putOpt("render_type", 0);
                        }
                    }
                    return jSONObject;
                } catch (Exception e) {
                    dx.gff(e.getMessage(), new Object[0]);
                    return jSONObject;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                    return jSONObject;
                } catch (Exception e) {
                    dx.gff(e.getMessage(), new Object[0]);
                    return jSONObject;
                }
            }
        });
    }

    @DungeonFlag
    private static void fxn(jz jzVar, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) {
        if (jzVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (jzVar.qhf() && "show".equals(str)) {
            return;
        }
        if ("show".equals(str)) {
            jzVar.sg(true);
        }
        fxn(new com.bytedance.sdk.component.tw.tw("onShow") { // from class: com.bytedance.sdk.openadsdk.hm.gff.51
            final /* synthetic */ JSONObject bh;
            final /* synthetic */ jz fxn;
            final /* synthetic */ long gff;
            final /* synthetic */ String hm;
            final /* synthetic */ String kg;
            final /* synthetic */ JSONObject rb;

            /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$51$1 */
            public class AnonymousClass1 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
                final /* synthetic */ String fxn;

                public AnonymousClass1(String strFxn2) {
                    str = strFxn2;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject fxn() {
                    AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                    JSONObject jSONObject = jSONObject;
                    return jSONObject == null ? gff.kg(jzVar, new JSONObject()) : gff.kg(jzVar, jSONObject);
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject gff() {
                    try {
                        AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                        JSONObject jSONObject = jSONObject;
                        if (jSONObject != null) {
                            jSONObject.put("interaction_method", jzVar.ln());
                            AnonymousClass51 anonymousClass512 = AnonymousClass51.this;
                            jSONObject.put("real_interaction_method", jzVar.fe());
                            jSONObject.put(m.mmn, com.bytedance.sdk.openadsdk.core.rmu.hm().mvp(String.valueOf(jzVar.xs())));
                            jSONObject.put("au_show", str);
                            return jSONObject;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("interaction_method", jzVar.ln());
                        jSONObject2.put("real_interaction_method", jzVar.fe());
                        jSONObject2.put(m.mmn, com.bytedance.sdk.openadsdk.core.rmu.hm().mvp(String.valueOf(jzVar.xs())));
                        jSONObject2.put("au_show", str);
                        return jSONObject2;
                    } catch (Throwable unused) {
                        return null;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject kg() throws JSONException {
                    Object obj;
                    try {
                        mve.kg(jzVar);
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.putOpt("log_extra", jzVar.yup());
                            float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - jzVar.rg()).floatValue();
                            if (fFloatValue <= 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
                            jSONObject.putOpt("ua_policy", Integer.valueOf(jzVar.fqm()));
                            String strIg = jzVar.ig();
                            if (!TextUtils.isEmpty(strIg) && !TextUtils.isEmpty(strIg)) {
                                try {
                                    jSONObject.put("ttdsp_price", Math.round(Float.parseFloat(strIg) * 100000.0f));
                                } catch (Throwable th) {
                                    jSONObject.put("ttdsp_price", 0);
                                    dx.gff("TTAD.AdEvent", th.getMessage());
                                }
                            }
                            if (jzVar.of() == null) {
                                return jSONObject;
                            }
                            try {
                                Object obj2 = jzVar.of().get(TTAdConstant.SDK_BIDDING_TYPE);
                                if (obj2 == null || Integer.parseInt(obj2.toString()) != 2 || (obj = jzVar.of().get("price")) == null) {
                                    return jSONObject;
                                }
                                jSONObject.put("ttdsp_price", Math.round(Double.parseDouble(obj.toString()) * 100000.0d));
                                return jSONObject;
                            } catch (Throwable th2) {
                                dx.fxn("TTAD.AdEvent", "client bidding price error: ", th2);
                                return jSONObject;
                            }
                        } catch (Exception unused) {
                            return jSONObject;
                        }
                    } catch (Exception unused2) {
                        return null;
                    }
                }
            }

            /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$51$2 */
            public class AnonymousClass2 implements Runnable {
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("auto_click", true);
                        AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                        gff.kg(jzVar, str, "click", jSONObject2);
                    } catch (Exception unused) {
                        dx.gff("TTAD.AdEvent", "ugen click exception");
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass51(String str3, jz jzVar2, String str22, long j, String str4, JSONObject jSONObject3, JSONObject jSONObject22) {
                super(str3);
                jzVar = jzVar2;
                str = str22;
                j = j;
                str = str4;
                jSONObject = jSONObject3;
                jSONObject = jSONObject22;
            }

            @Override // java.lang.Runnable
            public void run() {
                String strFxn2;
                if (com.bytedance.sdk.openadsdk.core.rmu.hm().zz()) {
                    strFxn2 = com.bytedance.sdk.openadsdk.core.hie.fxn.fxn.fxn((Application) com.bytedance.sdk.openadsdk.core.rmu.fxn()).fxn(str, DeviceUtils.fxn(), jzVar.xs());
                } else {
                    strFxn2 = "none";
                }
                gff.fxn(j, jzVar, str, str, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.51.1
                    final /* synthetic */ String fxn;

                    public AnonymousClass1(String strFxn22) {
                        str = strFxn22;
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject fxn() {
                        AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                        JSONObject jSONObject3 = jSONObject;
                        return jSONObject3 == null ? gff.kg(jzVar, new JSONObject()) : gff.kg(jzVar, jSONObject3);
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject gff() {
                        try {
                            AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                            JSONObject jSONObject3 = jSONObject;
                            if (jSONObject3 != null) {
                                jSONObject3.put("interaction_method", jzVar.ln());
                                AnonymousClass51 anonymousClass512 = AnonymousClass51.this;
                                jSONObject.put("real_interaction_method", jzVar.fe());
                                jSONObject.put(m.mmn, com.bytedance.sdk.openadsdk.core.rmu.hm().mvp(String.valueOf(jzVar.xs())));
                                jSONObject.put("au_show", str);
                                return jSONObject;
                            }
                            JSONObject jSONObject22 = new JSONObject();
                            jSONObject22.put("interaction_method", jzVar.ln());
                            jSONObject22.put("real_interaction_method", jzVar.fe());
                            jSONObject22.put(m.mmn, com.bytedance.sdk.openadsdk.core.rmu.hm().mvp(String.valueOf(jzVar.xs())));
                            jSONObject22.put("au_show", str);
                            return jSONObject22;
                        } catch (Throwable unused) {
                            return null;
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject kg() throws JSONException {
                        Object obj;
                        try {
                            mve.kg(jzVar);
                            JSONObject jSONObject3 = new JSONObject();
                            try {
                                jSONObject3.putOpt("log_extra", jzVar.yup());
                                float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - jzVar.rg()).floatValue();
                                if (fFloatValue <= 0.0f) {
                                    fFloatValue = 0.0f;
                                }
                                jSONObject3.putOpt("show_time", Float.valueOf(fFloatValue));
                                jSONObject3.putOpt("ua_policy", Integer.valueOf(jzVar.fqm()));
                                String strIg = jzVar.ig();
                                if (!TextUtils.isEmpty(strIg) && !TextUtils.isEmpty(strIg)) {
                                    try {
                                        jSONObject3.put("ttdsp_price", Math.round(Float.parseFloat(strIg) * 100000.0f));
                                    } catch (Throwable th) {
                                        jSONObject3.put("ttdsp_price", 0);
                                        dx.gff("TTAD.AdEvent", th.getMessage());
                                    }
                                }
                                if (jzVar.of() == null) {
                                    return jSONObject3;
                                }
                                try {
                                    Object obj2 = jzVar.of().get(TTAdConstant.SDK_BIDDING_TYPE);
                                    if (obj2 == null || Integer.parseInt(obj2.toString()) != 2 || (obj = jzVar.of().get("price")) == null) {
                                        return jSONObject3;
                                    }
                                    jSONObject3.put("ttdsp_price", Math.round(Double.parseDouble(obj.toString()) * 100000.0d));
                                    return jSONObject3;
                                } catch (Throwable th2) {
                                    dx.fxn("TTAD.AdEvent", "client bidding price error: ", th2);
                                    return jSONObject3;
                                }
                            } catch (Exception unused) {
                                return jSONObject3;
                            }
                        } catch (Exception unused2) {
                            return null;
                        }
                    }
                });
                if ("show".equals(str)) {
                    if (!jzVar.cut()) {
                        if (jzVar.obr()) {
                            com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(jzVar.ul(), new gff.kg("show_urls", jzVar));
                        } else {
                            gff.fxn(jzVar);
                        }
                    }
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        int iOptInt = jSONObject3.optInt("dynamic_show_type");
                        if (jzVar.swx() == 1 && (iOptInt == 7 || iOptInt == 10)) {
                            com.bytedance.sdk.component.utils.jq.fxn().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.gff.51.2
                                public AnonymousClass2() {
                                }

                                @Override // java.lang.Runnable
                                public void run() throws JSONException {
                                    JSONObject jSONObject22 = new JSONObject();
                                    try {
                                        jSONObject22.put("auto_click", true);
                                        AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                                        gff.kg(jzVar, str, "click", jSONObject22);
                                    } catch (Exception unused) {
                                        dx.gff("TTAD.AdEvent", "ugen click exception");
                                    }
                                }
                            }, com.bytedance.sdk.openadsdk.core.settings.rlu.jt().bgy());
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.hie.gff.fxn(jzVar, strFxn22);
                }
            }
        });
    }

    public static void kg(jz jzVar, com.bytedance.sdk.openadsdk.ckl.fxn.fxn fxnVar, String str) {
        fxn(System.currentTimeMillis(), jzVar, str, "web_behavior_load", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.27
            final /* synthetic */ String kg;

            public AnonymousClass27(String str2) {
                str = str2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("arbi_current_url", fxnVar.gff());
                    jSONObject.put("current_url_index", fxnVar.hm());
                    jSONObject.put("arbi_load_duration", fxnVar.je());
                } catch (Throwable th) {
                    dx.gff("TTAD.AdEvent", "onWebBehaviorLoad", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void kg(jz jzVar, String str, String str2, JSONObject jSONObject, long j) {
        if (jzVar == null || jSONObject == null) {
            return;
        }
        fxn(System.currentTimeMillis(), jzVar, str, str2, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.35
            final /* synthetic */ long fxn;
            final /* synthetic */ JSONObject kg;

            public AnonymousClass35(long j2, JSONObject jSONObject2) {
                j = j2;
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void kg(jz jzVar, String str, JSONObject jSONObject) {
        fxn(System.currentTimeMillis(), jzVar, str, kg.bh, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.38
            final /* synthetic */ JSONObject fxn;

            public AnonymousClass38(JSONObject jSONObject2) {
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                return jSONObject;
            }
        });
    }

    public static void kg(jz jzVar, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        fxn(jzVar, "activity_recreate", str, jSONObject, jSONObject2);
    }

    public static void kg(jz jzVar, String str, int i, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        kg(jzVar, str, "download_app_ad_track", jSONObject);
    }

    private static void fxn(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectFxn = tw.fxn();
            if (jSONObjectFxn != null) {
                Iterator<String> itKeys = jSONObjectFxn.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectFxn.get(next));
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void fxn(jz jzVar) {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.mvp.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn()))) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(com.bytedance.sdk.openadsdk.bx.fxn.fxn(jzVar.ul(), true), 1, jzVar.gq());
    }

    @DungeonFlag
    public static void fxn(String str, jz jzVar, String str2, sg sgVar) {
        if (jzVar == null || sgVar == null || !sgVar.fxn()) {
            return;
        }
        fxn(System.currentTimeMillis(), jzVar, str2, "ad_show_time", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.52
            final /* synthetic */ String fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ jz hm;
            final /* synthetic */ sg kg;

            public AnonymousClass52(String str3, sg sgVar2, String str22, jz jzVar2) {
                str = str3;
                sgVar = sgVar2;
                str = str22;
                jzVar = jzVar2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                try {
                    sg sgVar2 = sgVar;
                    if (sgVar2 == null || sgVar2.kg() == null) {
                        return null;
                    }
                    JSONObject jSONObjectKg = sgVar.kg();
                    if (str.equals("open_ad")) {
                        jSONObjectKg.put("is_icon_only", jzVar.ke() ? 1 : 0);
                    }
                    return jSONObjectKg;
                } catch (Throwable unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", str);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void fxn(jz jzVar, String str, swx swxVar) {
        if (jzVar == null) {
            return;
        }
        fxn(System.currentTimeMillis(), jzVar, str, "stay_duration", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.2
            final /* synthetic */ long fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ jz hm;
            final /* synthetic */ swx kg;

            public AnonymousClass2(long j, swx swxVar2, String str2, jz jzVar2) {
                j = j;
                swxVar = swxVar2;
                str = str2;
                jzVar = jzVar2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("click_stay_time", j);
                    jSONObject.put(on.o0n, swxVar.fxn);
                    if (str.equals("open_ad")) {
                        jSONObject.put("is_icon_only", jzVar.ke() ? 1 : 0);
                    }
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void fxn(jz jzVar, String str, int i, String str2, long j, boolean z, int i2, long j2) {
        fxn(System.currentTimeMillis(), jzVar, str, kg.hm, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.4
            final /* synthetic */ long bh;
            final /* synthetic */ int fxn;
            final /* synthetic */ long gff;
            final /* synthetic */ boolean hm;
            final /* synthetic */ String kg;
            final /* synthetic */ int rb;

            /* renamed from: sg */
            final /* synthetic */ String f20198sg;

            public AnonymousClass4(int i3, String str22, long j3, boolean z2, int i22, long j22, String str3) {
                i = i3;
                str = str22;
                j = j3;
                z = z2;
                i = i22;
                j = j22;
                str = str3;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("invisible_scene", i);
                    jSONObject.put("arbi_current_url", str);
                    jSONObject.put("loading_visible_time", j);
                    jSONObject.put("arbi_trigger_start", z);
                    jSONObject.put("arbi_convert_count", i);
                    jSONObject.put("loading_start_timestamp", j);
                } catch (Throwable th) {
                    dx.gff(th.toString(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void fxn(jz jzVar, String str, long j, boolean z) {
        fxn(System.currentTimeMillis(), jzVar, str, "lp_loading", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.5
            final /* synthetic */ boolean fxn;
            final /* synthetic */ long kg;

            public AnonymousClass5(boolean z2, long j2) {
                z = z2;
                j = j2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("if_lp_loading_success", z ? 1 : 2);
                    return jSONObject;
                } catch (Throwable th) {
                    dx.gff(th.toString(), new Object[0]);
                    return jSONObject;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                    return jSONObject;
                } catch (Throwable th) {
                    dx.gff(th.toString(), new Object[0]);
                    return jSONObject;
                }
            }
        });
    }

    public static void fxn(jz jzVar, String str, int i, String str2, int i2) {
        fxn(System.currentTimeMillis(), jzVar, str, kg.fxn, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.9
            final /* synthetic */ int fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ int kg;

            public AnonymousClass9(int i22, int i3, String str22) {
                i = i22;
                i = i3;
                str = str22;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("new_index", i);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("index", i);
                    jSONObject.put("arbi_current_url", str);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void fxn(jz jzVar, String str, int i, String str2, float f) {
        fxn(System.currentTimeMillis(), jzVar, str, kg.kg, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.10
            final /* synthetic */ int fxn;
            final /* synthetic */ float gff;
            final /* synthetic */ String hm;
            final /* synthetic */ String kg;

            public AnonymousClass10(int i2, String str22, float f2, String str3) {
                i = i2;
                str = str22;
                f = f2;
                str = str3;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("index", i);
                    jSONObject.put("arbi_current_url", str);
                    jSONObject.put("arbi_load_duration", f);
                } catch (Throwable th) {
                    dx.gff(th.toString(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void fxn(jz jzVar, String str, int i, String str2, String str3, int i2) {
        fxn(System.currentTimeMillis(), jzVar, str, kg.gff, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.11
            final /* synthetic */ int fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ int hm;
            final /* synthetic */ String kg;
            final /* synthetic */ String rb;

            public AnonymousClass11(int i3, String str22, String str32, int i22, String str4) {
                i = i3;
                str = str22;
                str = str32;
                i = i22;
                str = str4;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("index", i);
                    jSONObject.put("arbi_current_url", str);
                    jSONObject.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_LOAD_URL, str);
                    jSONObject.put("url_flag", i);
                } catch (Throwable th) {
                    dx.gff(th.toString(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void fxn(String str, jz jzVar, com.bytedance.sdk.openadsdk.core.model.mvp mvpVar, String str2, boolean z, Map<String, Object> map, int i) {
        fxn(new com.bytedance.sdk.component.tw.tw("onClick") { // from class: com.bytedance.sdk.openadsdk.hm.gff.15
            final /* synthetic */ boolean bh;
            final /* synthetic */ jz fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ String hm;
            final /* synthetic */ long kg;
            final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.mvp rb;

            /* renamed from: sg */
            final /* synthetic */ int f20196sg;
            final /* synthetic */ Map tw;

            /* renamed from: com.bytedance.sdk.openadsdk.hm.gff$15$1 */
            public class AnonymousClass1 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject kg() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        com.bytedance.sdk.openadsdk.core.model.mvp mvpVar = mvpVar;
                        if (mvpVar != null) {
                            JSONObject jSONObjectFxn = mvpVar.fxn();
                            jSONObjectFxn.put("is_valid", z);
                            int i = i;
                            if (i > 0 && i <= 2) {
                                jSONObjectFxn.put("user_behavior_type", i);
                            }
                            Map map = map;
                            if (map != null) {
                                if (map.containsKey("duration")) {
                                    jSONObject.put("duration", map.get("duration"));
                                }
                                for (Map.Entry entry : map.entrySet()) {
                                    if (!"duration".equals(entry.getKey())) {
                                        jSONObjectFxn.put((String) entry.getKey(), entry.getValue());
                                    }
                                }
                            }
                            jSONObjectFxn.put("interaction_method", jzVar.ln());
                            if (str.equals("open_ad")) {
                                jSONObjectFxn.put("is_icon_only", jzVar.ke() ? 1 : 0);
                            }
                            jSONObject.put("ad_extra_data", jSONObjectFxn.toString());
                        }
                        jSONObject.putOpt("log_extra", jzVar.yup());
                        float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - jzVar.rg()).floatValue();
                        if (fFloatValue <= 0.0f) {
                            fFloatValue = 0.0f;
                        }
                        jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
                        jSONObject.putOpt("ua_policy", Integer.valueOf(jzVar.fqm()));
                    } catch (Exception unused) {
                    }
                    return jSONObject;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass15(String str3, jz jzVar2, long j, String str22, String str4, com.bytedance.sdk.openadsdk.core.model.mvp mvpVar2, boolean z2, int i2, Map map2) {
                super(str3);
                jzVar = jzVar2;
                j = j;
                str = str22;
                str = str4;
                mvpVar = mvpVar2;
                z = z2;
                i = i2;
                map = map2;
            }

            @Override // java.lang.Runnable
            public void run() {
                jz jzVar2 = jzVar;
                if (jzVar2 == null) {
                    return;
                }
                gff.fxn(j, jzVar2, str, str, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.15.1
                    public AnonymousClass1() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject kg() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            com.bytedance.sdk.openadsdk.core.model.mvp mvpVar2 = mvpVar;
                            if (mvpVar2 != null) {
                                JSONObject jSONObjectFxn = mvpVar2.fxn();
                                jSONObjectFxn.put("is_valid", z);
                                int i2 = i;
                                if (i2 > 0 && i2 <= 2) {
                                    jSONObjectFxn.put("user_behavior_type", i2);
                                }
                                Map map2 = map;
                                if (map2 != null) {
                                    if (map2.containsKey("duration")) {
                                        jSONObject.put("duration", map.get("duration"));
                                    }
                                    for (Map.Entry entry : map.entrySet()) {
                                        if (!"duration".equals(entry.getKey())) {
                                            jSONObjectFxn.put((String) entry.getKey(), entry.getValue());
                                        }
                                    }
                                }
                                jSONObjectFxn.put("interaction_method", jzVar.ln());
                                if (str.equals("open_ad")) {
                                    jSONObjectFxn.put("is_icon_only", jzVar.ke() ? 1 : 0);
                                }
                                jSONObject.put("ad_extra_data", jSONObjectFxn.toString());
                            }
                            jSONObject.putOpt("log_extra", jzVar.yup());
                            float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - jzVar.rg()).floatValue();
                            if (fFloatValue <= 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
                            jSONObject.putOpt("ua_policy", Integer.valueOf(jzVar.fqm()));
                        } catch (Exception unused) {
                        }
                        return jSONObject;
                    }
                });
                if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.mvp.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn())) && "click".equals(str)) {
                    com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(com.bytedance.sdk.openadsdk.bx.fxn.fxn(jzVar.pek(), true), 2, jzVar.gq());
                }
                if ("click".equals(str)) {
                    mve.gff(jzVar);
                }
            }
        });
    }

    public static void fxn(jz jzVar, String str, String str2, JSONObject jSONObject) {
        fxn(System.currentTimeMillis(), jzVar, str, str2, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.16
            final /* synthetic */ JSONObject fxn;

            public AnonymousClass16(JSONObject jSONObject2) {
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() throws JSONException {
                if (jSONObject == null) {
                    return null;
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (!jSONObject.has("duration")) {
                        return jSONObject2;
                    }
                    jSONObject2.put("duration", jSONObject.get("duration"));
                    return jSONObject2;
                } catch (Exception e) {
                    dx.gff("TTAD.AdEvent", e.getMessage());
                    return jSONObject2;
                }
            }
        });
        if ("click".equals(str2)) {
            mve.gff(jzVar);
        }
    }

    public static void fxn(jz jzVar, String str, String str2, long j, int i, JSONObject jSONObject, sg sgVar) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        fxn(System.currentTimeMillis(), jzVar, str, str2, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.17
            final /* synthetic */ long fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ sg hm;
            final /* synthetic */ int kg;
            final /* synthetic */ JSONObject rb;

            public AnonymousClass17(long j2, int i2, String str22, sg sgVar2, JSONObject jSONObject2) {
                j = j2;
                i = i2;
                str = str22;
                sgVar = sgVar2;
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                sg sgVar2;
                try {
                    if (("feed_break".equals(str) || "feed_over".equals(str)) && (sgVar2 = sgVar) != null) {
                        sgVar2.fxn(jSONObject);
                    }
                    return jSONObject;
                } catch (Throwable unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("duration", j);
                    jSONObject2.put("percent", i);
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void fxn(jz jzVar, String str, String str2, JSONObject jSONObject, long j) {
        fxn(System.currentTimeMillis(), jzVar, str, str2, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.19
            final /* synthetic */ long fxn;
            final /* synthetic */ JSONObject kg;

            public AnonymousClass19(long j2, JSONObject jSONObject2) {
                j = j2;
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("duration", j);
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void fxn(jz jzVar, String str, String str2, Map<String, Object> map) {
        fxn(System.currentTimeMillis(), jzVar, str, str2, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.20
            final /* synthetic */ Map fxn;
            final /* synthetic */ jz kg;

            public AnonymousClass20(Map map2, jz jzVar2) {
                map = map2;
                jzVar = jzVar2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject.put("dp_creative_type", jzVar.bc());
                } catch (Exception unused) {
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    Map map2 = map;
                    if (map2 != null) {
                        Object obj = map2.get("duration");
                        if (obj instanceof Long) {
                            jSONObject.put("duration", obj);
                        }
                    }
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void fxn(long j, jz jzVar, String str, String str2) {
        fxn(j, jzVar, str, str2, (com.bytedance.sdk.openadsdk.ckl.gff.kg) null);
    }

    @DungeonFlag
    public static void fxn(long j, jz jzVar, String str, String str2, com.bytedance.sdk.openadsdk.ckl.gff.kg kgVar) {
        if (jzVar == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || fxn(jzVar.ps(), str2)) {
            return;
        }
        fxn(new com.bytedance.sdk.component.tw.tw(str2) { // from class: com.bytedance.sdk.openadsdk.hm.gff.21
            final /* synthetic */ com.bytedance.sdk.openadsdk.ckl.gff.kg fxn;
            final /* synthetic */ jz gff;
            final /* synthetic */ long hm;
            final /* synthetic */ String kg;
            final /* synthetic */ String rb;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass21(String str22, com.bytedance.sdk.openadsdk.ckl.gff.kg kgVar2, String str222, jz jzVar2, long j2, String str3) {
                super(str222);
                kgVar = kgVar2;
                str = str222;
                jzVar = jzVar2;
                j = j2;
                str = str3;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObject;
                try {
                    com.bytedance.sdk.openadsdk.ckl.gff.kg kgVar2 = kgVar;
                    if (kgVar2 != null) {
                        jSONObject = kgVar2.kg();
                        if (jSONObject == null) {
                            try {
                                jSONObject = new JSONObject();
                            } catch (Exception unused) {
                            }
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    com.bytedance.sdk.openadsdk.ckl.gff.kg kgVar22 = kgVar;
                    if (kgVar22 != null) {
                        JSONObject jSONObjectFxn = kgVar22.fxn();
                        JSONObject jSONObjectGff = kgVar.gff();
                        if (jSONObjectFxn != null) {
                            if (jSONObjectGff == null) {
                                jSONObjectGff = new JSONObject();
                            }
                            jSONObjectGff.put("pag_json_data", jSONObjectFxn.toString());
                            jSONObject.put("ad_extra_data", jSONObjectGff.toString());
                        } else if (jSONObjectGff != null) {
                            jSONObject.put("ad_extra_data", jSONObjectGff.toString());
                        }
                    }
                    jSONObject.putOpt("log_extra", jzVar.yup());
                    jSONObject.putOpt("ua_policy", Integer.valueOf(jzVar.fqm()));
                } catch (Exception unused2) {
                    jSONObject = null;
                }
                new fxn.C0214fxn(j, jzVar).kg(str).gff(str).rb(jzVar.gq()).tw(jzVar.ei()).fxn(jzVar.xga()).fxn(jSONObject).sg(jzVar.etc()).fxn((com.bytedance.sdk.openadsdk.hm.kg.fxn) null);
            }
        });
    }

    public static void fxn(jz jzVar, String str, String str2, int i) {
        fxn(System.currentTimeMillis(), jzVar, str, "playable_track", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.23
            final /* synthetic */ String fxn;
            final /* synthetic */ int kg;

            public AnonymousClass23(String str22, int i2) {
                str = str22;
                i = i2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_new_playable", 1);
                    jSONObject.put("is_pre_render", i);
                } catch (Exception unused) {
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_event", str);
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void fxn(jz jzVar, com.bytedance.sdk.openadsdk.ckl.fxn.fxn fxnVar, String str) {
        fxn(System.currentTimeMillis(), jzVar, str, "web_behavior_keyword", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.26
            final /* synthetic */ String kg;

            public AnonymousClass26(String str2) {
                str = str2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("arbi_current_url", fxnVar.gff());
                    jSONObject.put("keyword", fxnVar.rmu());
                } catch (Throwable th) {
                    dx.gff("TTAD.AdEvent", "onWebBehaviorKeyword", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void fxn(long j, jz jzVar, String str) {
        if (jzVar == null || !jz.gff(jzVar) || jzVar.ggo() == null) {
            return;
        }
        fxn(System.currentTimeMillis(), jzVar, str, "endcard_close", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.31
            final /* synthetic */ long fxn;
            final /* synthetic */ jz kg;

            public AnonymousClass31(long j2, jz jzVar2) {
                j = j2;
                jzVar = jzVar2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("url", jzVar.ggo().gff());
                    jSONObject.putOpt("id", jzVar.ggo().fxn());
                    jSONObject.putOpt("md5", jzVar.ggo().kg());
                    if (jzVar.zc() == null) {
                        return jSONObject;
                    }
                    jSONObject.putOpt("render_type", Integer.valueOf(jzVar.zc().hm()));
                    return jSONObject;
                } catch (Exception e) {
                    dx.gff(e.getMessage(), new Object[0]);
                    return jSONObject;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                    return jSONObject;
                } catch (Exception e) {
                    dx.gff(e.getMessage(), new Object[0]);
                    return jSONObject;
                }
            }
        });
    }

    public static void fxn(jz jzVar, String str, String str2) {
        fxn(System.currentTimeMillis(), jzVar, str, "show_error", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.32
            final /* synthetic */ String fxn;

            public AnonymousClass32(String str22) {
                str = str22;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("error_msg", str);
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void fxn(jz jzVar, String str, String str2, long j, JSONObject jSONObject) {
        if (jzVar == null || jSONObject == null) {
            return;
        }
        fxn(System.currentTimeMillis(), jzVar, str, str2, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.34
            final /* synthetic */ long fxn;
            final /* synthetic */ JSONObject kg;

            public AnonymousClass34(long j2, JSONObject jSONObject2) {
                j = j2;
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("duration", j);
                    return jSONObject2;
                } catch (Exception e) {
                    dx.gff("TTAD.AdEvent", e.getMessage());
                    return jSONObject2;
                }
            }
        });
    }

    public static void fxn(jz jzVar, String str, JSONObject jSONObject) {
        fxn(System.currentTimeMillis(), jzVar, str, kg.rb, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.37
            final /* synthetic */ JSONObject fxn;

            public AnonymousClass37(JSONObject jSONObject2) {
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                return jSONObject;
            }
        });
    }

    public static void fxn(String str, long j) {
        com.bytedance.sdk.openadsdk.core.tw.gff.fxn(str, j);
    }

    @DungeonFlag
    public static void fxn(jz jzVar, String str, String str2, String str3, long j, long j2, JSONObject jSONObject, boolean z) {
        if (jzVar == null || fxn(jzVar.ps(), str3)) {
            return;
        }
        fxn(new com.bytedance.sdk.component.tw.tw("sendJsAdEvent") { // from class: com.bytedance.sdk.openadsdk.hm.gff.39
            final /* synthetic */ long bh;
            final /* synthetic */ jz fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ boolean hm;
            final /* synthetic */ long jq;
            final /* synthetic */ JSONObject kg;
            final /* synthetic */ String rb;

            /* renamed from: sg */
            final /* synthetic */ long f20197sg;
            final /* synthetic */ String tw;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass39(String str4, jz jzVar2, JSONObject jSONObject2, String str32, boolean z2, String str22, long j3, long j22, String str5, long j23) {
                super(str4);
                jzVar = jzVar2;
                jSONObject = jSONObject2;
                str = str32;
                z = z2;
                str = str22;
                j = j3;
                j = j22;
                str = str5;
                j = j23;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONArray jSONArrayOptJSONArray;
                String strXga = jzVar.xga();
                if (jSONObject != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        String strOptString = jSONObject.optString("ad_extra_data");
                        if (!TextUtils.isEmpty(strOptString)) {
                            jSONObject2 = new JSONObject(strOptString);
                        }
                        if (!"click".equals(str)) {
                            jSONObject2.put("device", DeviceUtils.sg(com.bytedance.sdk.openadsdk.core.rmu.fxn()).toString());
                        }
                        if ("click".equals(str)) {
                            if (z) {
                                jSONObject2.put("click_scence", 1);
                            } else if (ggo.kg(jzVar)) {
                                jSONObject2.put("click_scence", 3);
                            }
                        }
                        if (jzVar.hz()) {
                            try {
                                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("pag_json_data");
                                if (jSONObjectOptJSONObject == null) {
                                    jSONObjectOptJSONObject = new JSONObject();
                                }
                                jSONObjectOptJSONObject.put("is_new_playable", 1);
                                if (jzVar.sr()) {
                                    jSONObjectOptJSONObject.put("is_pre_render", 1);
                                }
                                jSONObject2.put("pag_json_data", jSONObjectOptJSONObject.toString());
                            } catch (Throwable unused) {
                            }
                        }
                        if (com.bytedance.sdk.openadsdk.rlu.fxn.gff(jzVar)) {
                            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("pag_json_data");
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = new JSONObject();
                            }
                            jSONObjectOptJSONObject2.put("is_lp_pre_render", jzVar.lte() ? 1 : 0);
                            jSONObject2.put("pag_json_data", jSONObjectOptJSONObject2.toString());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put(ITTVideoEngineEventSource.KEY_TAG, str);
                        int iOptInt = jSONObject2.optInt("agg_request_type", -1);
                        if (z && iOptInt == 2) {
                            strXga = jSONObject2.optString("app_log_url");
                        }
                        int i = 0;
                        if ("click".equals(str)) {
                            mve.gff(jzVar);
                            float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - jz.kg(jSONObject.optString("log_extra"))).floatValue();
                            JSONObject jSONObject22 = jSONObject;
                            if (fFloatValue <= 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            jSONObject22.putOpt("show_time", Float.valueOf(fFloatValue));
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.mvp.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn()))) {
                                if (z && iOptInt == 2) {
                                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("click_tracking_url");
                                    if (jSONArrayOptJSONArray2 != null) {
                                        ArrayList arrayList = new ArrayList();
                                        while (i < jSONArrayOptJSONArray2.length()) {
                                            arrayList.add(jSONArrayOptJSONArray2.optString(i));
                                            i++;
                                        }
                                        com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(com.bytedance.sdk.openadsdk.bx.fxn.fxn(arrayList, true), 2, String.valueOf(j));
                                    }
                                } else {
                                    jz jzVar2 = jzVar;
                                    if (jzVar2 != null) {
                                        com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(com.bytedance.sdk.openadsdk.bx.fxn.fxn(jzVar2.pek(), true), 2, jzVar.gq());
                                    }
                                }
                            }
                        } else if ("show".equals(str) && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.mvp.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn())) && z && iOptInt == 2 && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("show_tracking_url")) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            while (i < jSONArrayOptJSONArray.length()) {
                                arrayList2.add(jSONArrayOptJSONArray.optString(i));
                                i++;
                            }
                            com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(com.bytedance.sdk.openadsdk.bx.fxn.fxn(arrayList2, true), 1, String.valueOf(j));
                        }
                    } catch (Exception unused2) {
                    }
                }
                new fxn.C0214fxn(j, jzVar).hm(str).kg(str).gff(str).rb(String.valueOf(j)).bh(String.valueOf(j)).fxn(strXga).fxn(jSONObject).tw(jzVar.ei()).sg(jzVar.etc()).fxn((com.bytedance.sdk.openadsdk.hm.kg.fxn) null);
            }
        });
    }

    public static void fxn(jz jzVar, String str, long j, JSONObject jSONObject) {
        fxn(System.currentTimeMillis(), jzVar, "open_ad", str, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.40
            final /* synthetic */ long fxn;
            final /* synthetic */ JSONObject kg;

            public AnonymousClass40(long j2, JSONObject jSONObject2) {
                j = j2;
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                try {
                    JSONObject jSONObject2 = jSONObject;
                    return jSONObject2 != null ? jSONObject2 : new JSONObject();
                } catch (Exception unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    long j2 = j;
                    if (j2 == -1) {
                        return jSONObject2;
                    }
                    jSONObject2.put("duration", j2);
                    return jSONObject2;
                } catch (Exception e) {
                    dx.gff("TTAD.AdEvent", e.getMessage());
                    return jSONObject2;
                }
            }
        });
    }

    public static void fxn(com.bytedance.sdk.component.tw.tw twVar) {
        if (twVar == null) {
            return;
        }
        if (yws.bh()) {
            com.bytedance.sdk.component.utils.jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hm.gff.41
                public AnonymousClass41() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    yws.kg(twVar, 10);
                }
            });
        } else if (!yws.sg()) {
            yws.kg(twVar, 10);
        } else {
            twVar.run();
        }
    }

    public static void fxn(com.bytedance.sdk.openadsdk.ckl.fxn.kg kgVar) {
        if (kgVar == null || kgVar.kg() == null) {
            return;
        }
        jz jzVarKg = kgVar.kg();
        int iLu = jzVarKg.lu();
        if (iLu == 2 || iLu == 8 || (qhf.hm(jzVarKg) && kg.fxn.hm.equals(kgVar.fxn()))) {
            fxn(System.currentTimeMillis(), jzVarKg, kgVar.gff(), "open_browser", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.42
                final /* synthetic */ jz gff;
                final /* synthetic */ int kg;

                public AnonymousClass42(int iLu2, jz jzVarKg2) {
                    i = iLu2;
                    jzVar = jzVarKg2;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject gff() {
                    JSONArray jSONArrayOptJSONArray;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int iHm = kgVar.hm();
                        jSONObject.put(MetricsSQLiteCacheKt.METRICS_COUNT, qhf.hie(com.bytedance.sdk.openadsdk.core.rmu.fxn()));
                        jSONObject.put("interceptor", iHm);
                        jSONObject.put("success", kgVar.rb());
                        jSONObject.put("link", kgVar.fxn());
                        jSONObject.put("interaction_type", i);
                        jSONObject.put("real_interaction_type", kgVar.sg());
                        if (kgVar.hm() == 9) {
                            jSONObject.put("is_act_signals_api_available", kgVar.tw());
                            jSONObject.put("is_act_signals_callback", kgVar.jq());
                        }
                        if (!TextUtils.isEmpty(kgVar.bh())) {
                            jSONObject.put("exception_msg", kgVar.bh());
                        }
                        if (iHm == 2 || iHm == 5) {
                            String strKut = jzVar.kut();
                            if (!TextUtils.isEmpty(strKut) && (jSONArrayOptJSONArray = new JSONObject(strKut).optJSONArray("creatives")) != null && jSONArrayOptJSONArray.length() > 0) {
                                jSONObject.put(Constants.REFERRER_API_META, jSONArrayOptJSONArray.optJSONObject(jzVar.gff()));
                            }
                        }
                        return jSONObject;
                    } catch (Throwable th) {
                        dx.gff("TTAD.AdEvent", th.getMessage());
                        return jSONObject;
                    }
                }
            });
        }
    }

    public static void fxn(JSONObject jSONObject, int i, int i2) throws JSONException {
        try {
            jSONObject.put("skip_show_time", i);
            jSONObject.put("skip_time", i2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("skip_after_time", i2 - (i * 1000));
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (JSONException unused) {
        }
    }

    public static void fxn(jz jzVar, String str, int i, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        kg(jzVar, str, "open_ad_land_page_links", jSONObject);
    }

    public static void fxn(jz jzVar, String str, boolean z, boolean z2, boolean z3, boolean z4, int i, Map<String, Object> map) {
        fxn(System.currentTimeMillis(), jzVar, str, "start_show_plb", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.43
            final /* synthetic */ Map bh;
            final /* synthetic */ boolean fxn;
            final /* synthetic */ boolean gff;
            final /* synthetic */ boolean hm;
            final /* synthetic */ boolean kg;
            final /* synthetic */ int rb;

            public AnonymousClass43(boolean z5, boolean z22, boolean z32, boolean z42, int i2, Map map2) {
                z = z5;
                z = z22;
                z = z32;
                z = z42;
                i = i2;
                map = map2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("isSkip", z);
                    jSONObject.put("force", z);
                    jSONObject.put("isFromLandingPage", z);
                    jSONObject.put("finishing", z);
                    jSONObject.put("from", i);
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void fxn(jz jzVar, boolean z, String str, String str2, long j, String str3, String str4, int i, String str5) {
        fxn(System.currentTimeMillis(), jzVar, str, "load_ugen_template", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.gff.45
            final /* synthetic */ String bh;
            final /* synthetic */ long fxn;
            final /* synthetic */ boolean gff;
            final /* synthetic */ jz hm;
            final /* synthetic */ String kg;
            final /* synthetic */ String rb;

            /* renamed from: sg */
            final /* synthetic */ int f20199sg;
            final /* synthetic */ String tw;

            public AnonymousClass45(long j2, String str42, boolean z2, jz jzVar2, String str22, String str32, int i2, String str52) {
                j = j2;
                str = str42;
                z = z2;
                jzVar = jzVar2;
                str = str22;
                str = str32;
                i = i2;
                str = str52;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                jz.fxn fxnVarHx;
                rz rzVarJt;
                JSONObject jSONObject = new JSONObject();
                try {
                    String str6 = str;
                    int iHashCode = str6.hashCode();
                    if (iHashCode != -1606803861) {
                        if (iHashCode != 3107) {
                            if (iHashCode == 2989536 && str6.equals("adv3") && (rzVarJt = jzVar.jt()) != null) {
                                jSONObject.putOpt("url", rzVarJt.gff());
                                jSONObject.putOpt("id", rzVarJt.fxn());
                                jSONObject.putOpt("md5", rzVarJt.kg());
                            }
                        } else if (str6.equals("ad") && (fxnVarHx = jzVar.hx()) != null) {
                            jSONObject.putOpt("url", fxnVarHx.rlu());
                            jSONObject.putOpt("id", fxnVarHx.hm());
                            jSONObject.putOpt("md5", fxnVarHx.zu());
                        }
                    } else if (str6.equals("endcard")) {
                        if (z) {
                            com.bytedance.sdk.openadsdk.core.dgx.tw.fxn fxnVarAx = jzVar.ax();
                            if (fxnVarAx != null) {
                                jSONObject.putOpt("url", fxnVarAx.gff());
                                jSONObject.putOpt("id", fxnVarAx.fxn());
                                jSONObject.putOpt("md5", fxnVarAx.kg());
                            }
                        } else {
                            com.bytedance.sdk.openadsdk.core.dgx.tw.fxn fxnVarGgo = jzVar.ggo();
                            if (fxnVarGgo != null) {
                                jSONObject.putOpt("url", fxnVarGgo.gff());
                                jSONObject.putOpt("id", fxnVarGgo.fxn());
                                jSONObject.putOpt("md5", fxnVarGgo.kg());
                            }
                        }
                    }
                    jSONObject.put("ugen_status", str);
                    jSONObject.put("from", str);
                    jSONObject.put("ugen_scene", str);
                    if ("fail".equals(str)) {
                        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                        jSONObject.put("error_msg", str);
                        return jSONObject;
                    }
                } catch (Throwable th) {
                    try {
                        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, 133);
                        jSONObject.put("error_msg", "send template error " + th.getMessage());
                    } catch (Throwable unused) {
                    }
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    private static boolean fxn(int i, String str) {
        int iMve;
        try {
            Set<String> setAn = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().an();
            if ((i == 1 && setAn != null && setAn.contains(str)) || (iMve = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().mve(str)) == 0) {
                return true;
            }
            if (iMve != 100) {
                if (((int) ((Math.random() * 100.0d) + 1.0d)) > iMve) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            dx.gff("TTAD.AdEvent", th.getMessage());
            return false;
        }
    }

    public static JSONObject fxn(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad_show_order", i);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }
}
