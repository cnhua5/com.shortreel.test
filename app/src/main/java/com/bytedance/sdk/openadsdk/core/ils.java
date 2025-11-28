package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.iwp;
import com.bytedance.sdk.openadsdk.core.model.xdg;
import com.bytedance.sdk.openadsdk.hm.fxn;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ils implements com.bytedance.sdk.component.adexpress.rb.kg, mve.fxn, com.bytedance.sdk.openadsdk.hie.kg {
    private static final Map<String, Boolean> tw;
    private HashMap<String, hie> ax;
    private String bh;
    private com.bytedance.sdk.openadsdk.mvp.rb bx;
    private int ckl;
    private com.bytedance.sdk.openadsdk.core.rlu.hm.kg deg;
    private WeakReference<View> dgx;
    private com.bytedance.sdk.openadsdk.core.jq.ckl dx;
    private boolean ei;
    protected Map<String, Object> fxn;
    private String hie;
    private WeakReference<com.bytedance.sdk.component.jq.bh> hm;
    private com.bytedance.sdk.component.fxn.ckl ij;
    private com.bytedance.sdk.openadsdk.hm.hm.rb ils;
    private com.bytedance.sdk.openadsdk.hie.hm iwp;
    private JSONObject je;
    private com.bytedance.sdk.openadsdk.hie.gff jq;
    private com.bytedance.sdk.openadsdk.mvp.fxn jz;
    private com.bytedance.sdk.openadsdk.core.gff.hm ke;
    private boolean kee;
    private com.bytedance.sdk.openadsdk.mvp.gff mve;
    private String mvp;
    private ke np;
    private fxn pjf;
    private Context ps;
    private int rlu;
    private com.bytedance.sdk.openadsdk.core.model.jz rmu;

    /* renamed from: sg */
    private com.bytedance.sdk.openadsdk.core.widget.rb f20118sg;
    private String swx;
    private com.bytedance.sdk.component.adexpress.kg.dgx ud;
    private JSONObject uhw;
    private JSONObject ums;
    private com.bytedance.sdk.openadsdk.core.widget.fxn.fxn wc;
    private gff xtn;
    private com.bytedance.sdk.openadsdk.mvp.kg yws;
    private com.bytedance.sdk.openadsdk.mvp.sg zk;
    private com.bytedance.sdk.openadsdk.mvp.hie zn;
    private String zu;
    private boolean xdg = true;
    private boolean ggo = true;
    private boolean ci = false;
    private boolean rz = false;
    boolean kg = false;
    boolean gff = false;
    private boolean qhf = false;
    private final com.bytedance.sdk.component.utils.mve rb = new com.bytedance.sdk.component.utils.mve(Looper.getMainLooper(), this);

    /* renamed from: com.bytedance.sdk.openadsdk.core.ils$1 */
    public class AnonymousClass1 implements com.bytedance.sdk.component.fxn.hie {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.component.fxn.hie
        @NonNull
        public <T> T fxn(@NonNull String str, @NonNull Type type) {
            return null;
        }

        @Override // com.bytedance.sdk.component.fxn.hie
        @NonNull
        public <T> String fxn(@NonNull T t) {
            return null;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.ils$10 */
    public class AnonymousClass10 extends ums {
        final /* synthetic */ com.bytedance.sdk.openadsdk.mvp.hm fxn;

        public AnonymousClass10(com.bytedance.sdk.openadsdk.mvp.hm hmVar) {
            hmVar = hmVar;
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(int i, String str) {
            hmVar.fxn(false, null);
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
            ils.this.fxn(fxnVar, gffVar, hmVar);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.ils$11 */
    public class AnonymousClass11 implements iwp.fxn {
        final /* synthetic */ com.bytedance.sdk.openadsdk.mvp.hm fxn;

        public AnonymousClass11(com.bytedance.sdk.openadsdk.mvp.hm hmVar) {
            hmVar = hmVar;
        }

        @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(int i, String str) {
            hmVar.fxn(false, null);
        }

        @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
            ils.this.fxn(fxnVar, gffVar, hmVar);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.ils$2 */
    public class AnonymousClass2 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ Uri fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Uri uri) {
            super(str);
            uri = uri;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException, NumberFormatException {
            long j;
            String strFxn;
            String queryParameter = uri.getQueryParameter("category");
            String queryParameter2 = uri.getQueryParameter(ITTVideoEngineEventSource.KEY_TAG);
            ils.this.swx = queryParameter2;
            String queryParameter3 = uri.getQueryParameter("label");
            if (ils.this.tw(queryParameter3)) {
                long j2 = 0;
                try {
                    j = Long.parseLong(uri.getQueryParameter("value"));
                } catch (Exception unused) {
                    j = 0;
                }
                try {
                    j2 = Long.parseLong(uri.getQueryParameter("ext_value"));
                } catch (Exception unused2) {
                }
                long j3 = j2;
                JSONObject jSONObject = null;
                try {
                    String queryParameter4 = uri.getQueryParameter("extra");
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        JSONObject jSONObject2 = new JSONObject(queryParameter4);
                        try {
                            jSONObject2.putOpt("ua_policy", Integer.valueOf(ils.this.ckl));
                        } catch (Throwable unused3) {
                        }
                        jSONObject = jSONObject2;
                    }
                } catch (Throwable unused4) {
                }
                if ("click".equals(queryParameter3)) {
                    jSONObject = ils.this.bx(jSONObject);
                }
                if ("landing_perf_error".equals(queryParameter3) || "landing_perf_stats".equals(queryParameter3)) {
                    try {
                        jSONObject = new JSONObject();
                        for (String str : uri.getQueryParameterNames()) {
                            try {
                                if ("extra".equals(str)) {
                                    jSONObject.put("ad_extra_data", new JSONObject(uri.getQueryParameter(str)).optString("ad_extra_data"));
                                } else {
                                    jSONObject.put(str, uri.getQueryParameter(str));
                                }
                            } catch (Exception unused5) {
                            }
                        }
                        strFxn = ils.this.bh;
                    } catch (Exception unused6) {
                        return;
                    }
                } else {
                    strFxn = ils.this.fxn(queryParameter2, queryParameter3);
                }
                com.bytedance.sdk.openadsdk.hm.gff.fxn(ils.this.rmu, queryParameter, strFxn, queryParameter3, j, j3, jSONObject, com.bytedance.sdk.openadsdk.core.model.dx.sg(ils.this.rmu));
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.ils$3 */
    public class AnonymousClass3 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ JSONObject fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, JSONObject jSONObject) {
            super(str);
            jSONObject = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extJson");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("category") && jSONObjectOptJSONObject.has(ITTVideoEngineEventSource.KEY_TAG) && jSONObjectOptJSONObject.has("label")) {
                String strOptString = jSONObjectOptJSONObject.optString("category");
                String strOptString2 = jSONObjectOptJSONObject.optString(ITTVideoEngineEventSource.KEY_TAG);
                String strOptString3 = jSONObjectOptJSONObject.optString("label");
                long jOptLong = jSONObject.optLong("value");
                long jOptLong2 = jSONObject.optLong("extValue");
                try {
                    jSONObjectOptJSONObject.put("ua_policy", ils.this.ckl);
                } catch (Exception unused) {
                }
                new fxn.C0214fxn(System.currentTimeMillis(), ils.this.rmu).hm(strOptString).kg(strOptString2).gff(strOptString3).rb(String.valueOf(jOptLong)).bh(String.valueOf(jOptLong2)).fxn(jSONObjectOptJSONObject).fxn((com.bytedance.sdk.openadsdk.hm.kg.fxn) null);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.ils$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass4(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            ils.this.rmu(jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.ils$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass5(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            ils.this.rb(jSONObject);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.ils$6 */
    public class AnonymousClass6 implements Runnable {
        public AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ils.this.ke();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.ils$7 */
    public class AnonymousClass7 implements Runnable {
        public AnonymousClass7() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ils.this.wc != null) {
                ils.this.wc.fxn();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.ils$8 */
    public class AnonymousClass8 implements com.bytedance.sdk.openadsdk.mvp.hm {
        final /* synthetic */ JSONObject fxn;
        final /* synthetic */ kg kg;

        public AnonymousClass8(JSONObject jSONObject, kg kgVar) {
            jSONObject = jSONObject;
            kgVar = kgVar;
        }

        @Override // com.bytedance.sdk.openadsdk.mvp.hm
        public void fxn(boolean z, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) throws JSONException {
            if (!z) {
                ils.this.kg(kgVar.kg, jSONObject);
                return;
            }
            try {
                jSONObject.put("creatives", ils.fxn(fxnVar));
                ils.this.kg(kgVar.kg, jSONObject);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.ils$9 */
    public class AnonymousClass9 implements com.bytedance.sdk.openadsdk.mvp.hm {
        final /* synthetic */ com.bytedance.sdk.openadsdk.mvp.hm fxn;

        /* renamed from: com.bytedance.sdk.openadsdk.core.ils$9$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ boolean fxn;
            final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn kg;

            public AnonymousClass1(boolean z, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
                z = z;
                fxnVar = fxnVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                hmVar.fxn(z, fxnVar);
            }
        }

        public AnonymousClass9(com.bytedance.sdk.openadsdk.mvp.hm hmVar) {
            hmVar = hmVar;
        }

        @Override // com.bytedance.sdk.openadsdk.mvp.hm
        public void fxn(boolean z, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
            com.bytedance.sdk.openadsdk.utils.yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ils.9.1
                final /* synthetic */ boolean fxn;
                final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn kg;

                public AnonymousClass1(boolean z2, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2) {
                    z = z2;
                    fxnVar = fxnVar2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    hmVar.fxn(z, fxnVar);
                }
            });
        }
    }

    public interface fxn {
        void fxn();
    }

    public static class gff implements Runnable {
        private final com.bytedance.sdk.openadsdk.core.jq.ckl fxn;
        private final JSONObject kg;

        public gff(com.bytedance.sdk.openadsdk.core.jq.ckl cklVar, JSONObject jSONObject) {
            this.fxn = cklVar;
            this.kg = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            ils.kg(this.fxn, this.kg);
        }
    }

    public static class kg {
        public String fxn;
        public String gff;
        public JSONObject hm;
        public String kg;
        public int rb;
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        tw = concurrentHashMap;
        Boolean bool = Boolean.TRUE;
        concurrentHashMap.put("log_event", bool);
        concurrentHashMap.put("private", bool);
        concurrentHashMap.put("dispatch_message", bool);
        concurrentHashMap.put("custom_event", bool);
        concurrentHashMap.put("log_event_v3", bool);
    }

    public ils(Context context) {
        this.ps = context;
    }

    private void ax() {
        if (this.jq == null) {
            this.jq = com.bytedance.sdk.openadsdk.hie.fxn.fxn(this, this.rmu);
        }
    }

    private void bx() {
        com.bytedance.sdk.openadsdk.mvp.hie hieVar = this.zn;
        if (hieVar == null) {
            return;
        }
        hieVar.fxn();
    }

    private void ckl(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar;
        if (jSONObject == null || (rbVar = this.ils) == null) {
            return;
        }
        rbVar.kg(jSONObject);
    }

    private WebView dx() {
        com.bytedance.sdk.component.jq.bh bhVar;
        WeakReference<com.bytedance.sdk.component.jq.bh> weakReference = this.hm;
        if (weakReference == null || (bhVar = weakReference.get()) == null) {
            return null;
        }
        return bhVar.getWebView();
    }

    private boolean ggo() {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.rmu;
        if (jzVar == null || jzVar.pbp() == null || com.bytedance.sdk.openadsdk.core.model.ggo.kg(this.rmu) || this.ci || this.rmu.pbp().optInt("parent_type") != 2) {
            return false;
        }
        int iMd = this.rmu.md();
        if (iMd != 8 && iMd != 7) {
            return false;
        }
        this.ci = true;
        return true;
    }

    private static List<String> iwp() {
        return Arrays.asList("appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds");
    }

    private boolean je(JSONObject jSONObject) throws JSONException {
        com.bytedance.sdk.openadsdk.core.jq.ckl cklVar = this.dx;
        if (cklVar != null && jSONObject != null) {
            double dGff = cklVar.gff();
            double dHm = this.dx.hm();
            int iRb = this.dx.rb();
            com.bytedance.sdk.component.utils.dx.fxn("TTAD.TopLayoutHelper", "current:", Double.valueOf(dGff), "state", Integer.valueOf(iRb), "countdownTime", Double.valueOf(dHm));
            try {
                jSONObject.put("currentTime", dGff / 1000.0d);
                if (dHm > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    jSONObject.put("countDownTime", dHm / 1000.0d);
                }
                jSONObject.put("state", iRb);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private Context jz() {
        WeakReference<com.bytedance.sdk.component.jq.bh> weakReference = this.hm;
        Activity activityFxn = (weakReference == null || weakReference.get() == null) ? null : com.bytedance.sdk.component.utils.kg.fxn(this.hm.get());
        return activityFxn == null ? this.ps : activityFxn;
    }

    public void ke() {
        com.bytedance.sdk.openadsdk.core.jq.ckl cklVar = this.dx;
        if (cklVar != null) {
            cklVar.fxn();
        }
    }

    private void mve() {
        if (this.ps == null || TextUtils.isEmpty(rmu.hm().ax())) {
            return;
        }
        TTWebsiteActivity.fxn(this.ps, this.rmu, this.swx);
    }

    private void rlu(JSONObject jSONObject) throws Exception {
        fxn(jSONObject, this.rmu);
    }

    public void rmu(JSONObject jSONObject) {
        if (this.dx == null || jSONObject == null) {
            return;
        }
        try {
            this.dx.fxn(jSONObject.optInt("stateType", -1));
        } catch (Exception unused) {
        }
    }

    private void ud(JSONObject jSONObject) {
        int i;
        double dOptDouble;
        double dOptDouble2;
        double dOptDouble3;
        double dOptDouble4;
        boolean z;
        int i2;
        double d;
        ils ilsVar = this;
        if (ilsVar.ud == null || jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = ilsVar.ils;
        if (rbVar != null) {
            rbVar.xdg();
        }
        com.bytedance.sdk.component.adexpress.kg.zu zuVar = new com.bytedance.sdk.component.adexpress.kg.zu();
        zuVar.fxn(1);
        try {
            boolean zOptBoolean = jSONObject.optBoolean("isRenderSuc");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("AdSize");
            if (jSONObjectOptJSONObject != null) {
                dOptDouble = jSONObjectOptJSONObject.optDouble("width");
                dOptDouble2 = jSONObjectOptJSONObject.optDouble("height");
            } else {
                dOptDouble = AudioStats.AUDIO_AMPLITUDE_NONE;
                dOptDouble2 = 0.0d;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("videoInfo");
            if (jSONObjectOptJSONObject2 != null) {
                try {
                    dOptDouble3 = jSONObjectOptJSONObject2.optDouble(TextureRenderKeys.KEY_IS_X);
                    dOptDouble4 = jSONObjectOptJSONObject2.optDouble(TextureRenderKeys.KEY_IS_Y);
                    z = zOptBoolean;
                    i2 = 101;
                } catch (Exception unused) {
                    i = 101;
                    ilsVar = this;
                    zuVar.kg(i);
                    zuVar.fxn(tw.fxn(i));
                    ilsVar.ud.fxn(zuVar);
                }
                try {
                    double dOptDouble5 = jSONObjectOptJSONObject2.optDouble("width");
                    double dOptDouble6 = jSONObjectOptJSONObject2.optDouble("height");
                    if (ilsVar.dx(jSONObjectOptJSONObject2)) {
                        d = dOptDouble2;
                        zuVar.fxn((float) jSONObjectOptJSONObject2.optDouble("borderRadiusTopLeft"));
                        zuVar.kg((float) jSONObjectOptJSONObject2.optDouble("borderRadiusTopRight"));
                        zuVar.gff((float) jSONObjectOptJSONObject2.optDouble("borderRadiusBottomLeft"));
                        zuVar.hm((float) jSONObjectOptJSONObject2.optDouble("borderRadiusBottomRight"));
                    } else {
                        d = dOptDouble2;
                    }
                    zuVar.gff(dOptDouble3);
                    zuVar.hm(dOptDouble4);
                    zuVar.rb(dOptDouble5);
                    zuVar.bh(dOptDouble6);
                } catch (Exception unused2) {
                    ilsVar = this;
                    i = 101;
                    zuVar.kg(i);
                    zuVar.fxn(tw.fxn(i));
                    ilsVar.ud.fxn(zuVar);
                }
            } else {
                z = zOptBoolean;
                d = dOptDouble2;
                i2 = 101;
            }
        } catch (Exception unused3) {
        }
        try {
            String strOptString = jSONObject.optString("msg", tw.fxn(i2));
            i = i2;
            try {
                int iOptInt = jSONObject.optInt("code", i);
                zuVar.fxn(z);
                zuVar.fxn(dOptDouble);
                zuVar.kg(d);
                zuVar.fxn(strOptString);
                zuVar.kg(iOptInt);
                ilsVar = this;
                ilsVar.ud.fxn(zuVar);
            } catch (Exception unused4) {
                ilsVar = this;
                zuVar.kg(i);
                zuVar.fxn(tw.fxn(i));
                ilsVar.ud.fxn(zuVar);
            }
        } catch (Exception unused5) {
            ilsVar = this;
            i = 101;
            zuVar.kg(i);
            zuVar.fxn(tw.fxn(i));
            ilsVar.ud.fxn(zuVar);
        }
    }

    private void uhw() {
        com.bytedance.sdk.openadsdk.mvp.hie hieVar = this.zn;
        if (hieVar == null) {
            return;
        }
        hieVar.kg();
    }

    private JSONObject ums() {
        try {
            View view = this.dgx.get();
            com.bytedance.sdk.component.jq.bh bhVar = this.hm.get();
            if (view != null && bhVar != null) {
                int[] iArrKg = wc.kg(view);
                int[] iArrKg2 = wc.kg((View) bhVar);
                if (iArrKg != null && iArrKg2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(TextureRenderKeys.KEY_IS_X, wc.gff(rmu.fxn(), iArrKg[0] - iArrKg2[0]));
                    jSONObject.put(TextureRenderKeys.KEY_IS_Y, wc.gff(rmu.fxn(), iArrKg[1] - iArrKg2[1]));
                    jSONObject.put(SRStrategy.MEDIAINFO_KEY_WIDTH, wc.gff(rmu.fxn(), view.getWidth()));
                    jSONObject.put(CmcdData.STREAMING_FORMAT_HLS, wc.gff(rmu.fxn(), view.getHeight()));
                    jSONObject.put("isExist", true);
                    return jSONObject;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private void xdg(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.mvp.gff gffVar = this.mve;
        if (gffVar == null || jSONObject == null) {
            return;
        }
        gffVar.fxn(jSONObject.optBoolean("isRenderSuc", false), jSONObject.optInt("code", -1), jSONObject.optString("msg", ""));
    }

    private JSONObject zn() {
        return kg(this.rmu);
    }

    private void zu(JSONObject jSONObject) throws Exception {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.ggo.jq(this.rmu))) {
            return;
        }
        jSONObject.put("playable_style", com.bytedance.sdk.openadsdk.core.model.ggo.jq(this.rmu));
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            rlu(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            kg(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    public boolean bh() {
        return this.kg;
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    @JavascriptInterface
    public void changeVideoState(String str) {
        try {
            com.bytedance.sdk.openadsdk.utils.yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ils.4
                final /* synthetic */ JSONObject fxn;

                public AnonymousClass4(JSONObject jSONObject) {
                    jSONObject = jSONObject;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ils.this.rmu(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    @JavascriptInterface
    public void clickEvent(String str) {
        try {
            com.bytedance.sdk.openadsdk.utils.yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ils.5
                final /* synthetic */ JSONObject fxn;

                public AnonymousClass5(JSONObject jSONObject) {
                    jSONObject = jSONObject;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ils.this.rb(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    public void dgx() {
        ggo();
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    @JavascriptInterface
    public void dynamicTrack(String str) {
        try {
            ums(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    @JavascriptInterface
    public String getCurrentVideoState() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        je(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    @JavascriptInterface
    public String getData(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.ums.toString();
        }
        try {
            JSONObject jSONObjectFxn = com.bytedance.sdk.openadsdk.core.jq.fxn.kg.fxn(this.ums, new JSONObject(str));
            return jSONObjectFxn == null ? this.ums.toString() : jSONObjectFxn.toString();
        } catch (Exception unused) {
            return this.ums.toString();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    @JavascriptInterface
    public String getTemplateInfo() throws JSONException {
        fxn("getTemplateInfo", true);
        try {
            JSONObject jSONObject = this.ums;
            if (jSONObject != null) {
                jSONObject.put("setting", zn());
                com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.rmu;
                if (jzVar != null && jzVar.kz() != null) {
                    this.ums.put("dynamic_configs", this.rmu.kz());
                }
                com.bytedance.sdk.openadsdk.core.model.jz jzVar2 = this.rmu;
                if (jzVar2 != null) {
                    this.ums.put("extension", jzVar2.dsy());
                }
            }
            fxn("getTemplateInfo", false);
            return this.ums.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public boolean hie() {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.rmu;
        return jzVar != null && jzVar.op() == 1;
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    @JavascriptInterface
    public void initRenderFinish() {
        com.bytedance.sdk.openadsdk.utils.yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ils.7
            public AnonymousClass7() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (ils.this.wc != null) {
                    ils.this.wc.fxn();
                }
            }
        });
    }

    public boolean jq() {
        return this.qhf;
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    @JavascriptInterface
    public void muteVideo(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            gff gffVar = this.xtn;
            if (gffVar != null) {
                com.bytedance.sdk.openadsdk.utils.yws.kg(gffVar);
            }
            gff gffVar2 = new gff(this.dx, jSONObject);
            this.xtn = gffVar2;
            com.bytedance.sdk.openadsdk.utils.yws.fxn(gffVar2);
        } catch (Exception unused) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.AndroidObject", "");
        }
    }

    public void mvp() {
        com.bytedance.sdk.openadsdk.hie.gff gffVar = this.jq;
        if (gffVar != null) {
            gffVar.fxn();
        }
        gff gffVar2 = this.xtn;
        if (gffVar2 != null) {
            com.bytedance.sdk.openadsdk.utils.yws.kg(gffVar2);
            this.xtn = null;
        }
        this.ps = null;
        this.deg = null;
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    @JavascriptInterface
    public void renderDidFinish(String str) {
        try {
            ud(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    public void sg() {
        com.bytedance.sdk.openadsdk.mvp.gff gffVar;
        if (this.kee && (gffVar = this.mve) != null) {
            gffVar.fxn();
            return;
        }
        Context context = this.ps;
        if ((context instanceof Activity) && com.bytedance.sdk.openadsdk.utils.iwp.fxn((Activity) context)) {
            ((Activity) this.ps).finish();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    @JavascriptInterface
    public void skipVideo() {
        com.bytedance.sdk.openadsdk.utils.yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ils.6
            public AnonymousClass6() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ils.this.ke();
            }
        });
    }

    public void tw() {
        com.bytedance.sdk.openadsdk.core.jq.ckl cklVar = this.dx;
        if (cklVar != null) {
            cklVar.kg();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    @JavascriptInterface
    public void videoFrameChanged(String str) {
        if (this.zk == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            com.bytedance.sdk.component.adexpress.kg.zu zuVar = new com.bytedance.sdk.component.adexpress.kg.zu();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("videoInfo");
            if (jSONObjectOptJSONObject != null) {
                double dOptDouble = jSONObjectOptJSONObject.optDouble(TextureRenderKeys.KEY_IS_X);
                double dOptDouble2 = jSONObjectOptJSONObject.optDouble(TextureRenderKeys.KEY_IS_Y);
                double dOptDouble3 = jSONObjectOptJSONObject.optDouble("width");
                double dOptDouble4 = jSONObjectOptJSONObject.optDouble("height");
                if (dx(jSONObjectOptJSONObject)) {
                    zuVar.fxn((float) jSONObjectOptJSONObject.optDouble("borderRadiusTopLeft"));
                    zuVar.kg((float) jSONObjectOptJSONObject.optDouble("borderRadiusTopRight"));
                    zuVar.gff((float) jSONObjectOptJSONObject.optDouble("borderRadiusBottomLeft"));
                    zuVar.hm((float) jSONObjectOptJSONObject.optDouble("borderRadiusBottomRight"));
                }
                zuVar.gff(dOptDouble);
                zuVar.hm(dOptDouble2);
                zuVar.rb(dOptDouble3);
                zuVar.bh(dOptDouble4);
            }
            com.bytedance.sdk.openadsdk.mvp.sg sgVar = this.zk;
            if (sgVar != null) {
                sgVar.fxn(zuVar);
            }
        } catch (Throwable unused) {
        }
    }

    private void iwp(JSONObject jSONObject) {
        if (jSONObject == null || this.iwp == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("temaiProductIds");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                this.iwp.fxn(false, null);
            } else {
                this.iwp.fxn(true, jSONArrayOptJSONArray);
            }
        } catch (Exception unused) {
            this.iwp.fxn(false, null);
        }
    }

    private void jq(String str) {
        int iIndexOf;
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    WebView webViewDx = dx();
                    if (webViewDx != null) {
                        com.bytedance.sdk.component.utils.zu.fxn(webViewDx, "javascript:ToutiaoJSBridge._fetchQueue()");
                        return;
                    }
                    return;
                }
                if (str.startsWith("bytedance://private/setresult/") && (iIndexOf = str.indexOf(38, 30)) > 0) {
                    String strSubstring = str.substring(30, iIndexOf);
                    String strSubstring2 = str.substring(iIndexOf + 1);
                    if (!strSubstring.equals("SCENE_FETCHQUEUE") || strSubstring2.length() <= 0) {
                        return;
                    }
                    sg(strSubstring2);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void bh(String str) {
        this.swx = str;
    }

    public void dgx(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("status");
        ke keVar = this.np;
        if (keVar != null) {
            if (iOptInt == 1) {
                keVar.n_();
            } else if (iOptInt == 2) {
                keVar.o_();
            }
        }
    }

    public ils gff(String str) {
        this.hie = str;
        return this;
    }

    public com.bytedance.sdk.openadsdk.core.model.jz hm() {
        return this.rmu;
    }

    public boolean rb() {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.rmu;
        return jzVar != null && jzVar.rns();
    }

    public void rlu() {
        fxn fxnVar = this.pjf;
        if (fxnVar != null) {
            fxnVar.fxn();
        }
    }

    public JSONObject bx(JSONObject jSONObject) throws JSONException {
        if (this.fxn != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String strOptString = jSONObject.optString("ad_extra_data", null);
                if (strOptString != null) {
                    jSONObject2 = new JSONObject(strOptString);
                }
                for (Map.Entry<String, Object> entry : this.fxn.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.dx.gff(e.toString(), new Object[0]);
            }
        }
        return jSONObject;
    }

    public boolean tw(String str) {
        if (!TextUtils.isEmpty(str) && "click_other".equals(str)) {
            return hie();
        }
        return true;
    }

    public void bh(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.jz jzVarFxn = com.bytedance.sdk.openadsdk.core.kg.fxn(jSONObject);
        if (jzVarFxn != null) {
            boolean zSg = com.bytedance.sdk.openadsdk.core.model.dx.sg(this.rmu);
            fxn(jzVarFxn, zSg ? com.bytedance.sdk.openadsdk.utils.qhf.kg(this.rlu) : this.swx, !zSg);
        }
    }

    public void ckl() {
        ke keVar = this.np;
        if (keVar != null) {
            keVar.k_();
        }
    }

    public void gff() {
        com.bytedance.sdk.component.fxn.ckl cklVar = this.ij;
        if (cklVar == null) {
            return;
        }
        cklVar.fxn();
        this.ij = null;
    }

    public void hie(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVarHm;
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("index");
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.rmu;
        if (jzVar == null || (fxnVarHm = jzVar.hm()) == null) {
            return;
        }
        List<com.bytedance.sdk.openadsdk.core.model.jz> listHm = fxnVarHm.hm();
        if (iOptInt < 0 || iOptInt >= listHm.size()) {
            return;
        }
        fxn(listHm.get(iOptInt), this.swx, false);
        com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar = this.deg;
        if (kgVar != null) {
            kgVar.zz();
        }
    }

    public ils hm(String str) {
        this.mvp = str;
        return this;
    }

    public ils rb(String str) {
        this.zu = str;
        return this;
    }

    public void xdg() {
        ke keVar = this.np;
        if (keVar != null) {
            keVar.l_();
        }
    }

    public com.bytedance.sdk.openadsdk.core.rlu.hm.kg zu() {
        return this.deg;
    }

    private boolean dx(@NonNull JSONObject jSONObject) {
        return jSONObject.has("borderRadiusTopLeft") && jSONObject.has("borderRadiusBottomLeft") && jSONObject.has("borderRadiusTopRight") && jSONObject.has("borderRadiusBottomRight");
    }

    private void jz(JSONObject jSONObject) {
        WebView webViewDx;
        if (jSONObject == null || (webViewDx = dx()) == null) {
            return;
        }
        com.bytedance.sdk.component.utils.zu.fxn(webViewDx, "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + jSONObject + ")");
    }

    public void hm(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("zoom_type", 1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("videoInfo");
        com.bytedance.sdk.component.adexpress.kg.zu zuVar = new com.bytedance.sdk.component.adexpress.kg.zu();
        if (jSONObjectOptJSONObject != null) {
            double dOptDouble = jSONObjectOptJSONObject.optDouble(TextureRenderKeys.KEY_IS_X);
            double dOptDouble2 = jSONObjectOptJSONObject.optDouble(TextureRenderKeys.KEY_IS_Y);
            double dOptDouble3 = jSONObjectOptJSONObject.optDouble("width");
            double dOptDouble4 = jSONObjectOptJSONObject.optDouble("height");
            zuVar.gff(dOptDouble);
            zuVar.hm(dOptDouble2);
            zuVar.rb(dOptDouble3);
            zuVar.bh(dOptDouble4);
        }
        com.bytedance.sdk.openadsdk.core.jq.ckl cklVar = this.dx;
        if (cklVar != null) {
            cklVar.fxn(iOptInt, zuVar);
        }
    }

    public ils kg(String str) {
        this.bh = str;
        return this;
    }

    public void rb(JSONObject jSONObject) {
        String str;
        double d;
        double d2;
        double dOptDouble;
        double d3;
        double d4;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.component.utils.dx.fxn("TTAD.AndroidObject", "trigger Class1 method1");
        try {
            String strOptString = jSONObject.optString("adId");
            int iOptInt = jSONObject.optInt("areaType", 1);
            String strOptString2 = jSONObject.optString("clickAreaType");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("clickInfo");
            double d5 = AudioStats.AUDIO_AMPLITUDE_NONE;
            if (jSONObjectOptJSONObject2 != null) {
                double dOptDouble2 = jSONObjectOptJSONObject2.optDouble("down_x", AudioStats.AUDIO_AMPLITUDE_NONE);
                dOptDouble = jSONObjectOptJSONObject2.optDouble("down_y", AudioStats.AUDIO_AMPLITUDE_NONE);
                double dOptDouble3 = jSONObjectOptJSONObject2.optDouble("up_x", AudioStats.AUDIO_AMPLITUDE_NONE);
                double dOptDouble4 = jSONObjectOptJSONObject2.optDouble("up_y", AudioStats.AUDIO_AMPLITUDE_NONE);
                double dOptDouble5 = jSONObjectOptJSONObject2.optDouble("down_time", AudioStats.AUDIO_AMPLITUDE_NONE);
                double dOptDouble6 = jSONObjectOptJSONObject2.optDouble("up_time", AudioStats.AUDIO_AMPLITUDE_NONE);
                jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("rectInfo");
                d4 = dOptDouble6;
                d5 = dOptDouble2;
                d2 = dOptDouble3;
                d3 = dOptDouble5;
                str = strOptString;
                d = dOptDouble4;
            } else {
                str = strOptString;
                d = 0.0d;
                d2 = 0.0d;
                dOptDouble = 0.0d;
                d3 = 0.0d;
                d4 = 0.0d;
                jSONObjectOptJSONObject = null;
            }
            com.bytedance.sdk.openadsdk.core.model.xdg xdgVarFxn = new xdg.fxn().hm((float) d5).gff((float) dOptDouble).kg((float) d2).fxn((float) d).kg((long) d3).fxn((long) d4).fxn(strOptString2).fxn((SparseArray<gff.fxn>) null).fxn(true).kg(iOptInt).fxn(jSONObjectOptJSONObject).fxn(jSONObject.optInt("clickAreaCategory", -1)).kg(jSONObjectOptJSONObject2).fxn();
            com.bytedance.sdk.component.adexpress.kg.dgx dgxVar = this.ud;
            if (dgxVar != null) {
                dgxVar.fxn(null, iOptInt, xdgVarFxn);
            }
            fxn(str, iOptInt, xdgVarFxn);
        } catch (Exception unused) {
            com.bytedance.sdk.component.adexpress.kg.dgx dgxVar2 = this.ud;
            if (dgxVar2 != null) {
                dgxVar2.fxn(null, -1, null);
            }
        }
    }

    public JSONObject rmu() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            ke keVar = this.np;
            if (keVar != null) {
                jSONObject.put("leftTime", keVar.m_());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private void sg(String str) {
        try {
            JSONArray jSONArray = new JSONArray(new String(Base64.decode(str, 2)));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                kg kgVar = new kg();
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        kgVar.fxn = jSONObjectOptJSONObject.optString("__msg_type", null);
                        kgVar.kg = jSONObjectOptJSONObject.optString("__callback_id", null);
                        kgVar.gff = jSONObjectOptJSONObject.optString("func");
                        kgVar.hm = jSONObjectOptJSONObject.optJSONObject("params");
                        kgVar.rb = jSONObjectOptJSONObject.optInt("JSSDK");
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(kgVar.fxn) && !TextUtils.isEmpty(kgVar.gff)) {
                    Message messageObtainMessage = this.rb.obtainMessage(11);
                    messageObtainMessage.obj = kgVar;
                    this.rb.sendMessage(messageObtainMessage);
                }
            }
        } catch (Exception unused2) {
        }
    }

    public com.bytedance.sdk.component.fxn.ckl kg() {
        return this.ij;
    }

    public void gff(JSONObject jSONObject) {
        je.fxn(jz(), this.ps instanceof Activity, jSONObject, this.rmu, this.swx, this.rlu, dx(), this.f20118sg);
    }

    public ils kg(com.bytedance.sdk.component.jq.bh bhVar) {
        this.hm = new WeakReference<>(bhVar);
        return this;
    }

    public JSONObject tw(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.sdk.openadsdk.core.jq.ckl cklVar = this.dx;
        if (cklVar != null) {
            try {
                jSONObject2.put("state", cklVar.fxn(jSONObject) ? 1 : 0);
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    public ils kg(int i) {
        this.rlu = i;
        return this;
    }

    public static void kg(JSONObject jSONObject) throws Exception {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = iwp().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("appName", com.bytedance.sdk.openadsdk.common.kg.fxn());
        jSONObject.put("innerAppName", com.bytedance.sdk.openadsdk.common.kg.rb());
        jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, com.bytedance.sdk.openadsdk.common.kg.kg());
        jSONObject.put("sdkEdition", com.bytedance.sdk.openadsdk.common.kg.gff());
        jSONObject.put("appVersion", com.bytedance.sdk.openadsdk.common.kg.hm());
        jSONObject.put("netType", com.bytedance.sdk.openadsdk.common.kg.bh());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", com.bytedance.sdk.openadsdk.common.kg.fxn(rmu.fxn()));
        if (DeviceUtils.kg(rmu.fxn())) {
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, "Android_Pad");
        } else {
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, "Android");
        }
        jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, Build.VERSION.RELEASE);
    }

    public ils fxn(com.bytedance.sdk.openadsdk.core.widget.fxn.fxn fxnVar) {
        this.wc = fxnVar;
        return this;
    }

    public void mvp(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(new com.bytedance.sdk.component.tw.tw("sendLogV3") { // from class: com.bytedance.sdk.openadsdk.core.ils.3
            final /* synthetic */ JSONObject fxn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(String str, JSONObject jSONObject2) {
                super(str);
                jSONObject = jSONObject2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extJson");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("category") && jSONObjectOptJSONObject.has(ITTVideoEngineEventSource.KEY_TAG) && jSONObjectOptJSONObject.has("label")) {
                    String strOptString = jSONObjectOptJSONObject.optString("category");
                    String strOptString2 = jSONObjectOptJSONObject.optString(ITTVideoEngineEventSource.KEY_TAG);
                    String strOptString3 = jSONObjectOptJSONObject.optString("label");
                    long jOptLong = jSONObject.optLong("value");
                    long jOptLong2 = jSONObject.optLong("extValue");
                    try {
                        jSONObjectOptJSONObject.put("ua_policy", ils.this.ckl);
                    } catch (Exception unused) {
                    }
                    new fxn.C0214fxn(System.currentTimeMillis(), ils.this.rmu).hm(strOptString).kg(strOptString2).gff(strOptString3).rb(String.valueOf(jOptLong)).bh(String.valueOf(jOptLong2)).fxn(jSONObjectOptJSONObject).fxn((com.bytedance.sdk.openadsdk.hm.kg.fxn) null);
                }
            }
        });
    }

    public ils fxn(com.bytedance.sdk.openadsdk.core.widget.rb rbVar) {
        this.f20118sg = rbVar;
        return this;
    }

    public void je() {
        ke keVar = this.np;
        if (keVar != null) {
            keVar.p_();
        }
    }

    public com.bytedance.sdk.openadsdk.mvp.kg fxn() {
        return this.yws;
    }

    private void gff(String str, JSONObject jSONObject) throws JSONException {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "event");
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            jz(jSONObject2);
        } catch (Exception unused) {
        }
    }

    private void ums(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Uri uri = Uri.parse(jSONObject.optString("trackData"));
            if ("bytedance".equals(uri.getScheme().toLowerCase())) {
                com.bytedance.sdk.openadsdk.utils.ud.fxn(uri, this);
            }
        } catch (Exception unused) {
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.mvp.kg kgVar) {
        this.yws = kgVar;
    }

    public ils fxn(com.bytedance.sdk.component.jq.bh bhVar) {
        WebView webView;
        if (bhVar != null && (webView = bhVar.getWebView()) != null) {
            try {
                this.ij = com.bytedance.sdk.component.fxn.ckl.fxn(webView).fxn(new com.bytedance.sdk.openadsdk.dgx.fxn()).fxn("ToutiaoJSBridge").fxn(new com.bytedance.sdk.component.fxn.hie() { // from class: com.bytedance.sdk.openadsdk.core.ils.1
                    public AnonymousClass1() {
                    }

                    @Override // com.bytedance.sdk.component.fxn.hie
                    @NonNull
                    public <T> T fxn(@NonNull String str, @NonNull Type type) {
                        return null;
                    }

                    @Override // com.bytedance.sdk.component.fxn.hie
                    @NonNull
                    public <T> String fxn(@NonNull T t) {
                        return null;
                    }
                }).fxn(jq.kg().rmu()).kg(true).fxn();
                if (com.bytedance.sdk.openadsdk.ums.fxn.sg()) {
                    com.bytedance.sdk.openadsdk.dgx.fxn.tw.fxn(this.ij, this);
                    com.bytedance.sdk.openadsdk.dgx.fxn.hie.fxn(this.ij, this);
                    com.bytedance.sdk.openadsdk.dgx.fxn.dx.fxn(this.ij, bhVar, this, this.rmu);
                } else {
                    com.bytedance.sdk.openadsdk.dgx.fxn.sg.fxn(this.ij, this);
                    com.bytedance.sdk.openadsdk.dgx.fxn.jq.fxn(this.ij, this);
                    com.bytedance.sdk.openadsdk.dgx.fxn.ud.fxn(this.ij, bhVar, this, this.rmu);
                }
                com.bytedance.sdk.openadsdk.dgx.fxn.fxn.fxn(this.ij, this);
                com.bytedance.sdk.openadsdk.dgx.fxn.kg.fxn(this.ij, this);
                com.bytedance.sdk.openadsdk.dgx.fxn.gff.fxn(this.ij, this);
                com.bytedance.sdk.openadsdk.dgx.fxn.bh.fxn(this.ij, this);
                com.bytedance.sdk.openadsdk.dgx.fxn.dgx.fxn(this.ij, this);
                com.bytedance.sdk.openadsdk.dgx.fxn.ckl.fxn(this.ij, this);
                com.bytedance.sdk.openadsdk.dgx.fxn.rlu.fxn(this.ij, bhVar);
                com.bytedance.sdk.openadsdk.dgx.fxn.rb.fxn(this.ij, this.ums);
                com.bytedance.sdk.openadsdk.dgx.fxn.hm.fxn(this.ij, this);
                com.bytedance.sdk.openadsdk.dgx.fxn.zu.fxn(this.ij, this, this.rmu);
                com.bytedance.sdk.openadsdk.dgx.fxn.xdg.fxn(this.ij, this);
                com.bytedance.sdk.openadsdk.dgx.fxn.rmu.fxn(this.ij, this);
                com.bytedance.sdk.openadsdk.dgx.fxn.mvp.fxn(this.ij, this);
                com.bytedance.sdk.openadsdk.dgx.fxn.je.fxn(this.ij, this.rmu);
            } catch (Exception unused) {
            }
        }
        return this;
    }

    public JSONObject jq(JSONObject jSONObject) throws JSONException {
        List<com.bytedance.sdk.openadsdk.core.model.jz> listKwn;
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar = this.deg;
            if (kgVar != null && (listKwn = kgVar.kwn()) != null) {
                for (int i = 0; i < listKwn.size(); i++) {
                    jSONArray.put(gff(listKwn.get(i)));
                }
            }
            jSONObject2.put("creatives", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public void gff(int i) {
        com.bytedance.sdk.openadsdk.core.jq.ckl cklVar = this.dx;
        if (cklVar != null) {
            cklVar.kg(i);
        }
    }

    public void hm(boolean z) {
        this.kee = z;
    }

    public void gff(boolean z) {
        this.ei = z;
    }

    public JSONObject sg(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.sdk.openadsdk.core.jq.ckl cklVar = this.dx;
        if (cklVar != null) {
            try {
                jSONObject2.put("state", cklVar.kg(jSONObject) ? 1 : 0);
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    private JSONObject gff(com.bytedance.sdk.openadsdk.core.model.jz jzVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_ad_event", "1");
        jSONObject2.put("cid", jzVar.ei());
        jSONObject2.put("req_id", jzVar.etc());
        jSONObject2.put("ad_id", jzVar.gq());
        jSONObject2.put("log_extra", jzVar.yup());
        jSONObject2.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.rlu.jt().fe());
        jSONObject.put("ad_info", jSONObject2);
        jSONObject.put("endcard_creative", jzVar.kee());
        jSONObject.put("dynamic_creative", jzVar.oox());
        jSONObject.put("title", jzVar.ta());
        com.bytedance.sdk.openadsdk.core.model.jz.fxn(jzVar, jSONObject);
        com.bytedance.sdk.openadsdk.core.model.jz.kg(jzVar, jSONObject);
        jSONObject.put("source", jzVar.qx());
        jSONObject.put("button_text", jzVar.asy());
        com.bytedance.sdk.openadsdk.core.model.rlu rluVarVd = jzVar.vd();
        if (rluVarVd != null) {
            jSONObject.put("deeplink_url", rluVarVd.fxn());
        }
        jSONObject.put("app_name", jzVar.jch());
        jSONObject.put("has_show", jzVar.qhf() ? 1 : 0);
        jSONObject.put("has_click", jzVar.mr() ? 1 : 0);
        return jSONObject;
    }

    public static void kg(com.bytedance.sdk.openadsdk.core.jq.ckl cklVar, JSONObject jSONObject) {
        if (cklVar == null || jSONObject == null) {
            return;
        }
        try {
            cklVar.fxn(jSONObject.optBoolean("mute", false), !jSONObject.has("mute") ? "jsb_def" : "jsb_web");
        } catch (Exception unused) {
        }
    }

    public static JSONObject kg(com.bytedance.sdk.openadsdk.core.model.jz jzVar) throws JSONException {
        int iXs;
        boolean zXdg;
        JSONObject jSONObject = new JSONObject();
        if (rmu.hm() != null) {
            if (jzVar != null) {
                try {
                    iXs = jzVar.xs();
                } catch (Exception unused) {
                }
            } else {
                iXs = 0;
            }
            int iMd = jzVar != null ? jzVar.md() : 0;
            int iRqh = jzVar != null ? jzVar.rqh() : 0;
            int iGjo = jzVar != null ? jzVar.gjo() : 0;
            boolean zRb = rmu.hm().rb(String.valueOf(iXs));
            boolean z = rmu.hm().mvp(String.valueOf(iXs)) == 1;
            if (iMd != 7 && iMd != 8) {
                zXdg = rmu.hm().kg(String.valueOf(iXs));
            } else {
                zXdg = rmu.hm().xdg(String.valueOf(iXs));
            }
            jSONObject.put("voice_control", zXdg);
            jSONObject.put("rv_skip_time", iRqh);
            jSONObject.put("fv_skip_show", zRb);
            jSONObject.put("iv_skip_time", iGjo);
            jSONObject.put("show_dislike", jzVar != null && jzVar.ly());
            jSONObject.put("video_adaptation", jzVar != null ? jzVar.mcr() : 0);
            if (jzVar != null && jzVar.kz() != null) {
                jSONObject.put("dynamic_configs", jzVar.kz());
            }
            if (com.bytedance.sdk.openadsdk.core.model.dx.gff(jzVar)) {
                jSONObject.put("skip_change_to_close", true);
            } else {
                jSONObject.put("skip_change_to_close", z);
            }
            jSONObject.put("bar_render_platform", jzVar.wc() ? 1 : 0);
        }
        return jSONObject;
    }

    public void ud() {
        com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar = this.deg;
        if (kgVar != null) {
            kgVar.ils();
        }
    }

    public ils fxn(com.bytedance.sdk.openadsdk.hm.hm.rb rbVar) {
        this.ils = rbVar;
        return this;
    }

    public ils fxn(boolean z) {
        this.rz = z;
        return this;
    }

    public ils fxn(View view) {
        this.dgx = new WeakReference<>(view);
        return this;
    }

    public ils fxn(int i) {
        this.ckl = i;
        return this;
    }

    public ils fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        this.rmu = jzVar;
        if (jzVar != null) {
            this.je = jzVar.pbp();
        }
        return this;
    }

    public ils fxn(com.bytedance.sdk.openadsdk.mvp.gff gffVar) {
        this.mve = gffVar;
        return this;
    }

    public ils fxn(com.bytedance.sdk.openadsdk.mvp.hie hieVar) {
        this.zn = hieVar;
        return this;
    }

    public ils fxn(Map<String, Object> map) {
        this.fxn = map;
        return this;
    }

    public ils fxn(com.bytedance.sdk.component.adexpress.kg.dgx dgxVar) {
        this.ud = dgxVar;
        return this;
    }

    public void kg(boolean z) {
        this.kg = z;
    }

    public void kg(String str, JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", TextureRenderKeys.KEY_IS_CALLBACK);
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            jz(jSONObject2);
        } catch (Exception unused) {
        }
    }

    public ils fxn(com.bytedance.sdk.openadsdk.core.jq.ckl cklVar) {
        this.dx = cklVar;
        return this;
    }

    public ils fxn(JSONObject jSONObject) {
        this.ums = jSONObject;
        return this;
    }

    public ils fxn(com.bytedance.sdk.openadsdk.mvp.fxn fxnVar) {
        this.jz = fxnVar;
        return this;
    }

    public ils fxn(com.bytedance.sdk.openadsdk.mvp.rb rbVar) {
        this.bx = rbVar;
        return this;
    }

    public ils fxn(com.bytedance.sdk.openadsdk.mvp.sg sgVar) {
        this.zk = sgVar;
        return this;
    }

    public static void fxn(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.jz jzVar) throws Exception {
        String strGq = jzVar.gq();
        if (!TextUtils.isEmpty(strGq)) {
            jSONObject.put("cid", strGq);
        }
        String strYup = jzVar.yup();
        if (!TextUtils.isEmpty(strYup)) {
            jSONObject.put("log_extra", strYup);
        }
        String strMvk = jzVar.mvk();
        if (!TextUtils.isEmpty(strMvk)) {
            jSONObject.put(DownloadModel.DOWNLOAD_URL, strMvk);
        }
        jSONObject.put("dc", TextUtils.isEmpty(rmu.hm().ils()) ? rmu.hm().ils() : "TX");
        jSONObject.put("language", mvp.kg());
        jSONObject.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.rlu.jt().fe());
    }

    public void kg(@NonNull Uri uri) {
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host) && !"log_event_v3".equals(host)) {
                if ("private".equals(host) || "dispatch_message".equals(host)) {
                    jq(uri.toString());
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.hm.gff.fxn(new com.bytedance.sdk.component.tw.tw("log_event_handleUri") { // from class: com.bytedance.sdk.openadsdk.core.ils.2
                final /* synthetic */ Uri fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(String str, Uri uri2) {
                    super(str);
                    uri = uri2;
                }

                @Override // java.lang.Runnable
                public void run() throws JSONException, NumberFormatException {
                    long j;
                    String strFxn;
                    String queryParameter = uri.getQueryParameter("category");
                    String queryParameter2 = uri.getQueryParameter(ITTVideoEngineEventSource.KEY_TAG);
                    ils.this.swx = queryParameter2;
                    String queryParameter3 = uri.getQueryParameter("label");
                    if (ils.this.tw(queryParameter3)) {
                        long j2 = 0;
                        try {
                            j = Long.parseLong(uri.getQueryParameter("value"));
                        } catch (Exception unused) {
                            j = 0;
                        }
                        try {
                            j2 = Long.parseLong(uri.getQueryParameter("ext_value"));
                        } catch (Exception unused2) {
                        }
                        long j3 = j2;
                        JSONObject jSONObject = null;
                        try {
                            String queryParameter4 = uri.getQueryParameter("extra");
                            if (!TextUtils.isEmpty(queryParameter4)) {
                                JSONObject jSONObject2 = new JSONObject(queryParameter4);
                                try {
                                    jSONObject2.putOpt("ua_policy", Integer.valueOf(ils.this.ckl));
                                } catch (Throwable unused3) {
                                }
                                jSONObject = jSONObject2;
                            }
                        } catch (Throwable unused4) {
                        }
                        if ("click".equals(queryParameter3)) {
                            jSONObject = ils.this.bx(jSONObject);
                        }
                        if ("landing_perf_error".equals(queryParameter3) || "landing_perf_stats".equals(queryParameter3)) {
                            try {
                                jSONObject = new JSONObject();
                                for (String str : uri.getQueryParameterNames()) {
                                    try {
                                        if ("extra".equals(str)) {
                                            jSONObject.put("ad_extra_data", new JSONObject(uri.getQueryParameter(str)).optString("ad_extra_data"));
                                        } else {
                                            jSONObject.put(str, uri.getQueryParameter(str));
                                        }
                                    } catch (Exception unused5) {
                                    }
                                }
                                strFxn = ils.this.bh;
                            } catch (Exception unused6) {
                                return;
                            }
                        } else {
                            strFxn = ils.this.fxn(queryParameter2, queryParameter3);
                        }
                        com.bytedance.sdk.openadsdk.hm.gff.fxn(ils.this.rmu, queryParameter, strFxn, queryParameter3, j, j3, jSONObject, com.bytedance.sdk.openadsdk.core.model.dx.sg(ils.this.rmu));
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:265:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0358 A[PHI: r4
  0x0358: PHI (r4v19 org.json.JSONObject) = (r4v14 org.json.JSONObject), (r4v20 org.json.JSONObject) binds: [B:480:0x03a3, B:462:0x0356] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject fxn(com.bytedance.sdk.openadsdk.core.ils.kg r23, int r24) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ils.fxn(com.bytedance.sdk.openadsdk.core.ils$kg, int):org.json.JSONObject");
    }

    private void fxn(JSONObject jSONObject, boolean z, String str) {
        com.bytedance.sdk.openadsdk.core.widget.rb rbVar;
        if (z) {
            try {
                String strOptString = jSONObject.optString("ad_extra_data");
                if (TextUtils.isEmpty(strOptString) || new JSONObject(strOptString).optInt("agg_request_type", -1) != 1 || !"click".equals(str) || (rbVar = this.f20118sg) == null) {
                    return;
                }
                rbVar.fxn();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.fxn("TTAD.AndroidObject", "callAggClickListener faile", th);
            }
        }
    }

    private boolean fxn(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String strOptString;
        int iOptInt;
        String strOptString2;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("landingStyle");
            strOptString = jSONObject.optString("url");
            strOptString2 = jSONObject.optString("fallback_url");
        } else {
            strOptString = null;
            iOptInt = -1;
            strOptString2 = null;
        }
        if (iOptInt == 1) {
            if (!com.bytedance.sdk.component.utils.je.fxn(strOptString)) {
                try {
                    jSONObject2.put("invalid_url", 1);
                } catch (JSONException e) {
                    com.bytedance.sdk.component.utils.dx.fxn("TTAD.AndroidObject", "handleUrl, EX1->: ", e);
                }
                return false;
            }
            return true;
        }
        if (iOptInt == 2) {
            try {
                if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) {
                    jSONObject2.put("empty_url", 1);
                    return false;
                }
                if (!com.bytedance.sdk.component.utils.je.fxn(strOptString2)) {
                    jSONObject2.put("invalid_url", 1);
                    return false;
                }
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.dx.fxn("TTAD.AndroidObject", "handleUrl, EX2->: ", e2);
            }
        }
        return true;
    }

    private void fxn(String str, boolean z) {
        if (this.ils == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            this.ils.fxn(str);
        } else {
            this.ils.kg(str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.rb.kg
    public void fxn(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("time");
            String strOptString = jSONObject.optString("flag");
            com.bytedance.sdk.openadsdk.core.jq.ckl cklVar = this.dx;
            if (cklVar != null) {
                cklVar.fxn(iOptInt, strOptString);
            }
        } catch (JSONException unused) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.AndroidObject", "requestPauseVideo json exception");
        }
    }

    public void fxn(kg kgVar, JSONObject jSONObject) {
        if (kgVar == null) {
            return;
        }
        try {
            fxn(kgVar.hm, new com.bytedance.sdk.openadsdk.mvp.hm() { // from class: com.bytedance.sdk.openadsdk.core.ils.8
                final /* synthetic */ JSONObject fxn;
                final /* synthetic */ kg kg;

                public AnonymousClass8(JSONObject jSONObject2, kg kgVar2) {
                    jSONObject = jSONObject2;
                    kgVar = kgVar2;
                }

                @Override // com.bytedance.sdk.openadsdk.mvp.hm
                public void fxn(boolean z, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) throws JSONException {
                    if (!z) {
                        ils.this.kg(kgVar.kg, jSONObject);
                        return;
                    }
                    try {
                        jSONObject.put("creatives", ils.fxn(fxnVar));
                        ils.this.kg(kgVar.kg, jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    private boolean fxn(String str, int i, com.bytedance.sdk.openadsdk.core.model.xdg xdgVar) {
        HashMap<String, hie> map;
        if (TextUtils.isEmpty(str) || (map = this.ax) == null || map.get(str) == null) {
            return false;
        }
        throw null;
    }

    public void fxn(JSONObject jSONObject, com.bytedance.sdk.openadsdk.mvp.hm hmVar) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        if (hmVar == null) {
            return;
        }
        try {
            AnonymousClass9 anonymousClass9 = new com.bytedance.sdk.openadsdk.mvp.hm() { // from class: com.bytedance.sdk.openadsdk.core.ils.9
                final /* synthetic */ com.bytedance.sdk.openadsdk.mvp.hm fxn;

                /* renamed from: com.bytedance.sdk.openadsdk.core.ils$9$1 */
                public class AnonymousClass1 implements Runnable {
                    final /* synthetic */ boolean fxn;
                    final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn kg;

                    public AnonymousClass1(boolean z2, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2) {
                        z = z2;
                        fxnVar = fxnVar2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        hmVar.fxn(z, fxnVar);
                    }
                }

                public AnonymousClass9(com.bytedance.sdk.openadsdk.mvp.hm hmVar2) {
                    hmVar = hmVar2;
                }

                @Override // com.bytedance.sdk.openadsdk.mvp.hm
                public void fxn(boolean z2, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2) {
                    com.bytedance.sdk.openadsdk.utils.yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ils.9.1
                        final /* synthetic */ boolean fxn;
                        final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn kg;

                        public AnonymousClass1(boolean z22, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar22) {
                            z = z22;
                            fxnVar = fxnVar22;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            hmVar.fxn(z, fxnVar);
                        }
                    });
                }
            };
            if (this.rmu != null && !TextUtils.isEmpty(this.mvp)) {
                int iMd = this.rmu.md();
                AdSlot adSlotRrd = this.rmu.rrd();
                com.bytedance.sdk.openadsdk.core.model.mve mveVar = new com.bytedance.sdk.openadsdk.core.model.mve();
                mveVar.bh = true;
                if (this.rmu.hx() != null || this.rmu.jt() != null) {
                    mveVar.jq = 2;
                }
                JSONObject jSONObject2 = this.je;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                if (jSONObject != null && jSONObject.has("session_params") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("session_params")) != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObjectOptJSONObject.opt(next));
                    }
                }
                mveVar.f20141sg = jSONObject2;
                if (jSONObject != null && jSONObject.has("common_params")) {
                    if (mveVar.tw == null) {
                        mveVar.tw = new JSONObject();
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("common_params");
                    if (jSONObjectOptJSONObject2 != null) {
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            mveVar.tw.put(next2, jSONObjectOptJSONObject2.opt(next2));
                        }
                    }
                }
                if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
                    rmu.gff().fxn(adSlotRrd, mveVar, iMd, (dx) new ums() { // from class: com.bytedance.sdk.openadsdk.core.ils.10
                        final /* synthetic */ com.bytedance.sdk.openadsdk.mvp.hm fxn;

                        public AnonymousClass10(com.bytedance.sdk.openadsdk.mvp.hm anonymousClass92) {
                            hmVar = anonymousClass92;
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
                        public void fxn(int i, String str) {
                            hmVar.fxn(false, null);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
                        public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
                            ils.this.fxn(fxnVar, gffVar, hmVar);
                        }
                    });
                    return;
                } else {
                    rmu.gff().fxn(adSlotRrd, mveVar, iMd, new iwp.fxn() { // from class: com.bytedance.sdk.openadsdk.core.ils.11
                        final /* synthetic */ com.bytedance.sdk.openadsdk.mvp.hm fxn;

                        public AnonymousClass11(com.bytedance.sdk.openadsdk.mvp.hm anonymousClass92) {
                            hmVar = anonymousClass92;
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
                        public void fxn(int i, String str) {
                            hmVar.fxn(false, null);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
                        public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
                            ils.this.fxn(fxnVar, gffVar, hmVar);
                        }
                    });
                    return;
                }
            }
            anonymousClass92.fxn(false, null);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.dx.fxn("TTAD.AndroidObject", "get ads error", e);
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar, com.bytedance.sdk.openadsdk.mvp.hm hmVar) {
        if (fxnVar.hm() != null && !fxnVar.hm().isEmpty()) {
            com.bytedance.sdk.openadsdk.core.model.jz jzVar = fxnVar.hm().get(0);
            if (jzVar != null) {
                this.je = jzVar.pbp();
            }
            hmVar.fxn(true, fxnVar);
            return;
        }
        hmVar.fxn(false, null);
        gffVar.fxn(-3);
        gffVar.gff(7);
        com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
    }

    public static JSONArray fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        com.bytedance.sdk.openadsdk.core.model.jz jzVarBh;
        if (fxnVar == null || !fxnVar.rb() || (jzVarBh = fxnVar.bh()) == null || TextUtils.isEmpty(jzVarBh.kut())) {
            return null;
        }
        try {
            return new JSONObject(jzVarBh.kut()).optJSONArray("creatives");
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean fxn(Uri uri) {
        if (uri == null) {
            return false;
        }
        if ("bytedance".equals(uri.getScheme())) {
            return tw.containsKey(uri.getHost());
        }
        return false;
    }

    public String fxn(String str, String str2) {
        if (com.bytedance.sdk.openadsdk.core.model.dx.sg(this.rmu)) {
            if ("show".equals(str2)) {
                return com.bytedance.sdk.openadsdk.utils.qhf.fxn(this.rlu);
            }
            return "aggregate_page";
        }
        if (com.bytedance.sdk.openadsdk.core.model.ggo.rb(this.rmu)) {
            return this.bh;
        }
        if (this.mve != null) {
            return com.bytedance.sdk.openadsdk.utils.qhf.fxn(this.rlu);
        }
        return this.ud == null ? com.bytedance.sdk.openadsdk.utils.qhf.kg(this.rlu) : str;
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) {
        if (message != null && message.what == 11) {
            Object obj = message.obj;
            if (obj instanceof kg) {
                try {
                    fxn((kg) obj, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.hie.kg
    public void fxn(String str, JSONObject jSONObject) {
        gff(str, jSONObject);
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.gff.fxn(rmu.fxn(), jzVar, str, this.rlu);
        fxnVar.fxn(com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(rmu.fxn(), str));
        if (!z) {
            fxnVar.fxn(false);
        }
        fxnVar.onClick(null);
    }

    public void fxn(JSONObject jSONObject, String str) {
        com.bytedance.sdk.openadsdk.core.jq.ckl cklVar = this.dx;
        if (cklVar != null) {
            cklVar.fxn(str, jSONObject);
            return;
        }
        com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar = this.deg;
        if (kgVar != null) {
            kgVar.fxn(str, jSONObject);
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar) {
        this.deg = kgVar;
    }

    public void fxn(ke keVar) {
        this.np = keVar;
    }

    public void fxn(fxn fxnVar) {
        this.pjf = fxnVar;
    }
}
