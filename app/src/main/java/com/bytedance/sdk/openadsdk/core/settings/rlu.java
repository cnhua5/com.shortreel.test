package com.bytedance.sdk.openadsdk.core.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.applovin.impl.AbstractC2617oO00ooO00o;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.je;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.TTSdkSettings;
import com.bytedance.sdk.openadsdk.core.settings.dgx;
import com.bytedance.sdk.openadsdk.core.settings.mvp;
import com.bytedance.sdk.openadsdk.core.settings.rb;
import com.bytedance.sdk.openadsdk.hm.fxn.zu;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.thinkup.expressad.foundation.on.m.m;
import com.thinkup.expressad.video.dynview.o.o;
import com.vungle.ads.internal.model.Cookie;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rlu implements bh, dgx.fxn {
    private static String zn;
    private final rb.kg<Map<String, Integer>> bx;
    private final AtomicBoolean ckl;
    private Set<String> hie;
    private final BroadcastReceiver iwp;
    private int je;
    private final Runnable jz;
    private final rb.kg<Set<String>> ke;
    private rb.kg<JSONObject> mve;
    private final com.bytedance.sdk.openadsdk.core.settings.fxn rlu;
    private int rmu;

    /* renamed from: sg */
    final rb.kg<ConcurrentHashMap<String, Integer>> f20165sg;
    rb.kg<zu> tw;
    private boolean ud;
    private final Set<String> uhw;
    private volatile boolean xdg;
    private final hie zu;
    public static final String fxn = AbstractC2617oO00ooO00o.m6333oOooOoOooO("_", new CharSequence[]{"bus_con_collect", qhf.ggo()});
    public static final String kg = AbstractC2617oO00ooO00o.m6333oOooOoOooO("_", new CharSequence[]{"bus_con", qhf.ggo(), qhf.zn(), "timeout"});
    public static final String gff = AbstractC2617oO00ooO00o.m6333oOooOoOooO("_", new CharSequence[]{"bus_con", qhf.ggo(), qhf.zn(), "alpha"});
    private static final String jq = qhf.iwp();
    private static final com.bytedance.sdk.component.tw.tw dgx = new com.bytedance.sdk.component.tw.tw("TemplateReInitTask") { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.1
        public AnonymousClass1(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.adexpress.fxn.kg.rb.kg().jq();
            com.bytedance.sdk.component.adexpress.fxn.kg.rb.kg().kg(false);
            com.bytedance.sdk.component.adexpress.fxn.kg.kg.kg();
            com.bytedance.sdk.component.adexpress.fxn.kg.rb.kg().gff();
        }
    };
    public static String hm = "";
    public static String rb = "IABTCF_TCString";
    private static boolean mvp = false;
    private static final ConcurrentLinkedQueue<mvp.fxn> dx = new ConcurrentLinkedQueue<>();
    private static final tw ums = new tw();
    static final ConcurrentHashMap<String, Integer> bh = new ConcurrentHashMap<>();

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$1 */
    public static class AnonymousClass1 extends com.bytedance.sdk.component.tw.tw {
        public AnonymousClass1(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.adexpress.fxn.kg.rb.kg().jq();
            com.bytedance.sdk.component.adexpress.fxn.kg.rb.kg().kg(false);
            com.bytedance.sdk.component.adexpress.fxn.kg.kg.kg();
            com.bytedance.sdk.component.adexpress.fxn.kg.rb.kg().gff();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$10 */
    public class AnonymousClass10 implements Runnable {
        public AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public void run() {
            rlu.this.hm(2);
            rlu.this.zc();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$11 */
    public class AnonymousClass11 implements rb.kg<ConcurrentHashMap<String, Integer>> {
        public AnonymousClass11() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.rb.kg
        /* renamed from: fxn */
        public ConcurrentHashMap<String, Integer> kg(String str) {
            if (TextUtils.isEmpty(str)) {
                return rlu.bh;
            }
            ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    int iOptInt = jSONObject.optInt(next, 100);
                    if (!TextUtils.isEmpty(next) && iOptInt >= 0 && iOptInt <= 100) {
                        concurrentHashMap.put(next, Integer.valueOf(iOptInt));
                    }
                }
                return concurrentHashMap;
            } catch (JSONException e) {
                Log.i("TTAD.SdkSettings", e.getMessage());
                return concurrentHashMap;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$12 */
    public class AnonymousClass12 implements rb.kg<Map<String, Integer>> {
        public AnonymousClass12() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.rb.kg
        /* renamed from: fxn */
        public Map<String, Integer> kg(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                HashMap map = new HashMap(jSONObject.length());
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.isEmpty(next)) {
                        int iOptInt = jSONObject.optInt(next, 100);
                        if (iOptInt < 0 || iOptInt > 100) {
                            map.put(next, 100);
                        } else {
                            map.put(next, Integer.valueOf(iOptInt));
                        }
                    }
                }
                return map;
            } catch (Exception e) {
                dx.gff("get applog rate from sp failed:" + e.getMessage(), new Object[0]);
                return null;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$2 */
    public class AnonymousClass2 implements rb.kg<Set<String>> {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.rb.kg
        /* renamed from: fxn */
        public Set<String> kg(String str) throws JSONException {
            HashSet hashSet = new HashSet();
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    int iOptInt = jSONObject.optInt("applog_count");
                    if (iOptInt >= 2 && iOptInt <= 100) {
                        rlu.this.je = iOptInt;
                    }
                    int iOptInt2 = jSONObject.optInt("applog_interval");
                    if (iOptInt2 >= 100 && iOptInt2 <= 30000) {
                        rlu.this.rmu = iOptInt2;
                    }
                    JSONArray jSONArray = jSONObject.getJSONArray("core_label_arr");
                    if (jSONArray != null) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            String string = jSONArray.getString(i);
                            if (!TextUtils.isEmpty(string)) {
                                hashSet.add(string);
                            }
                        }
                    }
                } catch (JSONException e) {
                    Log.i("TTAD.SdkSettings", e.getMessage());
                }
            }
            return hashSet.size() == 0 ? new HashSet(Arrays.asList("click", "show", "insight_log", "mrc_show")) : hashSet;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$3 */
    public class AnonymousClass3 implements rb.kg<JSONObject> {
        public AnonymousClass3() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.rb.kg
        /* renamed from: fxn */
        public JSONObject kg(String str) {
            JSONObject jSONObject;
            try {
                jSONObject = new JSONObject(str);
            } catch (Throwable th) {
                dx.gff("TTAD.SdkSettings", th.getMessage());
                jSONObject = null;
            }
            return jSONObject == null ? new JSONObject() : jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$5 */
    public class AnonymousClass5 implements mvp.fxn {
        public AnonymousClass5() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.mvp.fxn
        public void fxn() {
            mvp.fxn[] fxnVarArr;
            boolean unused = rlu.mvp = true;
            if (rlu.dx == null || rlu.dx.size() == 0 || (fxnVarArr = (mvp.fxn[]) rlu.dx.toArray()) == null) {
                return;
            }
            for (mvp.fxn fxnVar : fxnVarArr) {
                fxnVar.fxn();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.mvp.fxn
        public void kg() {
            if (rlu.dx == null || rlu.dx.isEmpty()) {
                return;
            }
            Iterator it = rlu.dx.iterator();
            while (it.hasNext()) {
                ((mvp.fxn) it.next()).kg();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$6 */
    public class AnonymousClass6 implements Runnable {
        public AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!dgx.fxn()) {
                com.bytedance.sdk.openadsdk.multipro.aidl.fxn.fxn().kg();
            } else {
                rlu.this.hm(1);
                rlu.this.zc();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ String fxn;

        public AnonymousClass7(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.equals(rlu.this.zu.fxn("dyn_draw_engine_url", rlu.jq), str)) {
                com.bytedance.sdk.component.adexpress.fxn.kg.rb.kg().gff();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$8 */
    public class AnonymousClass8 implements rb.kg<sg> {
        public AnonymousClass8() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.rb.kg
        /* renamed from: fxn */
        public sg kg(String str) {
            return new sg(str);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$9 */
    public class AnonymousClass9 extends BroadcastReceiver {
        private final Runnable kg = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.9.1

            /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$9$1$1 */
            public class C02071 extends com.bytedance.sdk.component.tw.tw {
                public C02071(String str) {
                    super(str);
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        rlu.this.kg();
                    } catch (Exception unused) {
                    }
                }
            }

            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                yws.kg((com.bytedance.sdk.component.tw.tw) new com.bytedance.sdk.component.tw.tw("LoadLocalData") { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.9.1.1
                    public C02071(String str) {
                        super(str);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            rlu.this.kg();
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        };

        /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$9$1 */
        public class AnonymousClass1 implements Runnable {

            /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$9$1$1 */
            public class C02071 extends com.bytedance.sdk.component.tw.tw {
                public C02071(String str) {
                    super(str);
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        rlu.this.kg();
                    } catch (Exception unused) {
                    }
                }
            }

            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                yws.kg((com.bytedance.sdk.component.tw.tw) new com.bytedance.sdk.component.tw.tw("LoadLocalData") { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.9.1.1
                    public C02071(String str) {
                        super(str);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            rlu.this.kg();
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$9$2 */
        public class AnonymousClass2 extends com.bytedance.sdk.component.tw.tw {
            final /* synthetic */ Intent fxn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(String str, Intent intent) {
                super(str);
                intent = intent;
            }

            @Override // java.lang.Runnable
            public void run() {
                String action = intent.getAction();
                if ("_tryFetRemoDat".equals(action)) {
                    rlu.this.fxn(intent.getIntExtra("_source", 0), intent.getBooleanExtra("_force", false));
                } else if ("_dataChanged".equals(action)) {
                    com.bytedance.sdk.component.utils.jq.fxn().removeCallbacks(AnonymousClass9.this.kg);
                    com.bytedance.sdk.component.utils.jq.fxn().postDelayed(AnonymousClass9.this.kg, 10000L);
                }
            }
        }

        public AnonymousClass9() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            yws.kg((com.bytedance.sdk.component.tw.tw) new com.bytedance.sdk.component.tw.tw("setting_receiver") { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.9.2
                final /* synthetic */ Intent fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(String str, Intent intent2) {
                    super(str);
                    intent = intent2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    String action = intent.getAction();
                    if ("_tryFetRemoDat".equals(action)) {
                        rlu.this.fxn(intent.getIntExtra("_source", 0), intent.getBooleanExtra("_force", false));
                    } else if ("_dataChanged".equals(action)) {
                        com.bytedance.sdk.component.utils.jq.fxn().removeCallbacks(AnonymousClass9.this.kg);
                        com.bytedance.sdk.component.utils.jq.fxn().postDelayed(AnonymousClass9.this.kg, 10000L);
                    }
                }
            });
        }
    }

    public static final class fxn {
        static final rlu fxn = new rlu();
    }

    public /* synthetic */ rlu(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static String gff(Context context) {
        SharedPreferences sharedPreferencesHm;
        return (context == null || (sharedPreferencesHm = hm(context)) == null) ? "" : sharedPreferencesHm.getString(rb, "");
    }

    @Nullable
    private static SharedPreferences hm(Context context) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String jch() {
        if (zn == null) {
            String strKg = com.bytedance.sdk.openadsdk.core.gff.fxn().kg("settings_host_from_meta", "");
            zn = strKg;
            if (strKg == null) {
                zn = "";
            }
        }
        return zn;
    }

    private String jg() {
        return this.zu.fxn("force_language", "");
    }

    public static bh jt() {
        if (rmu.fxn() != null) {
            return fxn.fxn;
        }
        IllegalStateException illegalStateException = new IllegalStateException(m.o);
        Log.e("TTAD.SdkSettings", m.o, illegalStateException);
        ApmHelper.reportCustomError(m.o, m.o, illegalStateException);
        return ums;
    }

    private Set<String> on() {
        return (Set) this.zu.fxn("perf_con_applog_send", this.uhw, this.ke);
    }

    public static void oox() {
        Context contextFxn;
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff() && (contextFxn = rmu.fxn()) != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(contextFxn.getPackageName());
                intent.setAction("_dataChanged");
                contextFxn.sendBroadcast(intent);
            } catch (Throwable th) {
                dx.fxn("TTAD.SdkSettings", "", th);
            }
        }
    }

    public static boolean qx() {
        return mvp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String afz() {
        return this.zu.fxn("bus_con_express_host", "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public Set<String> an() {
        return (Set) this.zu.fxn("perf_con_drop2rt_skip_label_list", Collections.EMPTY_SET, rb.kg);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String ax() {
        return this.zu.fxn("policy_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String bfa() {
        return this.zu.fxn("dual_event_url", (String) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int bgy() {
        int iFxn = this.zu.fxn("bus_con_auto_click_delay", 3000);
        if (iFxn <= 0) {
            return 3000;
        }
        return iFxn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public long bh() {
        return this.zu.fxn("data_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean bmc() {
        return this.zu.fxn("token_enable", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int bx() {
        int iFxn = this.zu.fxn("fetch_tpl_second", 0);
        if (iFxn <= 0) {
            return 0;
        }
        return iFxn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int ci() {
        return this.zu.fxn("ivrv_downward", 0);
    }

    public long cj() {
        long jFxn = this.zu.fxn("req_inter_min", TTAdConstant.AD_MAX_EVENT_TIME);
        return (jFxn < 0 || jFxn > 86400000) ? TTAdConstant.AD_MAX_EVENT_TIME : jFxn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean ckl() {
        return this.zu.fxn("support_gzip", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean deg() {
        return this.zu.fxn("global_rate", 1.0f) == 1.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public Set<String> dgx() {
        return on();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String dpn() {
        return this.zu.fxn("bus_con_check_clz", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public long dx() {
        return this.zu.fxn("duration", 10000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean ei() {
        return this.zu.fxn("bus_con_dislike_report_raw", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean fa() {
        return this.zu.fxn(fxn, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean fe() {
        if (com.bytedance.sdk.component.adexpress.hm.kg.fxn(rmu.fxn())) {
            return this.zu.fxn("support_rtl", false);
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public Set<String> fqm() {
        return (Set) this.zu.fxn("privacy_fields_allowed", Collections.EMPTY_SET, rb.kg);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public JSONObject fqt() {
        return (JSONObject) this.zu.fxn("video_cache_config", null, rb.fxn);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String[] fsb() {
        Set<String> set;
        try {
            set = this.hie;
        } catch (Throwable unused) {
        }
        if (set == null || set.size() == 0) {
            JSONArray jSONArray = new JSONArray(this.zu.fxn("gecko_hosts", (String) null));
            if (jSONArray.length() != 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.hie.add(jSONArray.getString(i));
                }
            }
            Set<String> setFxn = hie.fxn(this.hie);
            this.hie = setFxn;
            if (setFxn != null) {
                if (setFxn.size() == 0) {
                }
            }
            return null;
        }
        return (String[]) this.hie.toArray(new String[0]);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean gaw() {
        return this.zu.fxn("perf_con_adlog_turn_off_retry_stats", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String ggo() {
        return this.zu.fxn("app_log_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public JSONObject gs() {
        return (JSONObject) this.zu.fxn("perf_con_thread_pool_config", new JSONObject(), this.mve);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int hb() {
        return this.zu.fxn("perf_con_thread_stack_size", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int hie() {
        return this.zu.fxn("splash_video_load_strategy", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean hx() {
        return this.zu.fxn("privacy_app_reg", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int ibh() {
        return this.zu.fxn(kg, 10000);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public zu ig() {
        return (zu) this.zu.fxn("perf_con_track_url_strategy", zu.fxn, this.tw);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int ij() {
        return this.zu.fxn("isGdprUser", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String ils() {
        return this.zu.fxn("dc", "TX");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public sg iwp() {
        return (sg) this.zu.fxn("insert_js_config", sg.fxn, new rb.kg<sg>() { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.8
            public AnonymousClass8() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.rb.kg
            /* renamed from: fxn */
            public sg kg(String str) {
                return new sg(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String je() {
        return this.zu.fxn("ab_test_param", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String jq() {
        return this.zu.fxn("ab_test_version", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int jz() {
        int iFxn = this.zu.fxn("fetch_tpl_timeout_ctrl", 3000);
        if (iFxn <= 0) {
            return 3000;
        }
        return iFxn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean ke() {
        return this.zu.kg();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean kee() {
        return this.zu.fxn("privacy_debug_unlock", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int kwc() {
        return this.zu.fxn("blank_detect_rate", 30);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean kwn() {
        return this.zu.fxn("perf_con_apm_native", Integer.MAX_VALUE) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int ln() {
        return this.zu.fxn("bus_con_send_log_type", 1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean lz() {
        return this.zu.fxn("bus_con_url_check", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int mcr() {
        return this.zu.fxn("perf_con_drawable_code", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int mve(String str) {
        Integer num;
        Map map = (Map) this.zu.fxn("perf_con_applog_rate", null, this.bx);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int mvp() {
        on();
        return this.je;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean ncz() {
        return this.zu.fxn("perf_con_use_new_thread_pool", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean np() {
        return this.zu.fxn("read_video_from_cache", 1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean oot() {
        return this.zu.fxn("perf_con_is_new_net_thread", 0) == 1;
    }

    public long op() {
        return this.zu.fxn("last_req_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int pjf() {
        int iFxn = this.zu.fxn("perf_con_webview_cache_count", 0);
        if (iFxn < 0) {
            return 0;
        }
        return iFxn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean ps() {
        return this.xdg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int qhf() {
        int iFxn = this.zu.fxn("privacy_personalized_ad", Integer.MAX_VALUE);
        if (iFxn != Integer.MAX_VALUE) {
            return iFxn;
        }
        int iBx = qhf.bx();
        if (iBx == 1 || iBx == 2) {
            return 2;
        }
        return iBx != 3 ? 0 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean qn() {
        return this.zu.fxn("perf_con_adlog_turn_off_retry_ad", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public void qu() {
        rb.fxn fxnVarFxn = this.zu.fxn();
        fxnVarFxn.fxn("settings_url", "");
        fxnVarFxn.fxn();
        ggo("");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    @Nullable
    public JSONObject rb() {
        return (JSONObject) this.zu.fxn("digest", null, rb.fxn);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int rlu() {
        on();
        return this.rmu;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int rmu() {
        return this.zu.fxn("loadedCallbackOpportunity", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int rns() {
        return this.zu.fxn("bus_con_behavior_count", 300);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public float rrd() {
        return this.zu.fxn(gff, 1.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String rz() {
        return this.zu.fxn("dyn_draw_engine_url", jq);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public void sg() {
        this.zu.fxn().fxn("tt_sdk_settings").fxn("ab_test_param").fxn();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean swx() {
        int iFxn = this.zu.fxn("privacy_ad_enable", Integer.MAX_VALUE);
        if (iFxn == 1) {
            return true;
        }
        if (iFxn == 0) {
            return false;
        }
        int iBx = qhf.bx();
        return iBx == 1 || iBx == 2 || iBx == 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean tw() {
        return this.zu.fxn("if_both_open", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean ud() {
        return this.zu.fxn("landingpage_new_style", -1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public void uhw() {
        String strJg = jg();
        if (TextUtils.isEmpty(strJg)) {
            return;
        }
        if (strJg.equals("zh-Hant")) {
            com.bytedance.sdk.component.utils.mvp.fxn(rmu.fxn(), o.mno, "tw");
        } else {
            com.bytedance.sdk.component.utils.mvp.fxn(rmu.fxn(), strJg, null);
        }
        try {
            TTAdDislikeToast.onResourceUpdated();
        } catch (Throwable th) {
            dx.gff("TTAD.SdkSettings", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int ums() {
        return this.zu.fxn(AppLovinMediationProvider.MAX, 50);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public long uws() {
        return this.zu.fxn("perf_con_adlog_expire_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean uz() {
        return this.zu.fxn("bus_con_video_keep_screen_on", 1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String vkm() {
        return this.zu.fxn("target_region", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int vts() {
        int iFxn = this.zu.fxn("bus_con_token_thread_count", 4);
        if (iFxn <= 0 || iFxn > 30) {
            return 4;
        }
        return iFxn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean wc() {
        int iFxn = this.rlu.fxn("perf_con_apm", 100);
        if (iFxn == 0) {
            return false;
        }
        return iFxn < 0 || iFxn >= 100 || iFxn > ((int) (Math.random() * 100.0d));
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean xdg() {
        return this.zu.fxn("ad_revenue_enable", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int xtn() {
        int iFxn = this.zu.fxn("perf_con_webview_cache_count_v3", 0);
        if (iFxn < 0) {
            return 0;
        }
        return iFxn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int yws() {
        return this.zu.fxn("vbtt", 5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int yx() {
        return this.zu.fxn("perf_con_close_button_delay_check_time", -1);
    }

    public void zc() {
        if (dgx.fxn()) {
            com.bytedance.sdk.openadsdk.core.zu.kg().removeCallbacks(this.jz);
            com.bytedance.sdk.openadsdk.core.zu.kg().postDelayed(this.jz, cj());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean zk() {
        return this.zu.fxn("bus_con_sec_type", Integer.MAX_VALUE) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String zn() {
        return this.zu.fxn("settings_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean zu() {
        return this.zu.fxn("allow_blind_mode_request_ad", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean zz() {
        return this.zu.fxn("bus_con_adshow_check_enable", true);
    }

    private rlu() {
        this.hie = Collections.synchronizedSet(new HashSet());
        this.rlu = new com.bytedance.sdk.openadsdk.core.settings.fxn();
        this.zu = new hie(new mvp.fxn() { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.5
            public AnonymousClass5() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.mvp.fxn
            public void fxn() {
                mvp.fxn[] fxnVarArr;
                boolean unused = rlu.mvp = true;
                if (rlu.dx == null || rlu.dx.size() == 0 || (fxnVarArr = (mvp.fxn[]) rlu.dx.toArray()) == null) {
                    return;
                }
                for (mvp.fxn fxnVar : fxnVarArr) {
                    fxnVar.fxn();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.mvp.fxn
            public void kg() {
                if (rlu.dx == null || rlu.dx.isEmpty()) {
                    return;
                }
                Iterator it = rlu.dx.iterator();
                while (it.hasNext()) {
                    ((mvp.fxn) it.next()).kg();
                }
            }
        });
        this.ckl = new AtomicBoolean(false);
        this.xdg = false;
        this.rmu = 5000;
        this.je = 10;
        AnonymousClass9 anonymousClass9 = new AnonymousClass9();
        this.iwp = anonymousClass9;
        this.jz = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.10
            public AnonymousClass10() {
            }

            @Override // java.lang.Runnable
            public void run() {
                rlu.this.hm(2);
                rlu.this.zc();
            }
        };
        this.f20165sg = new rb.kg<ConcurrentHashMap<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.11
            public AnonymousClass11() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.rb.kg
            /* renamed from: fxn */
            public ConcurrentHashMap<String, Integer> kg(String str) {
                if (TextUtils.isEmpty(str)) {
                    return rlu.bh;
                }
                ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        int iOptInt = jSONObject.optInt(next, 100);
                        if (!TextUtils.isEmpty(next) && iOptInt >= 0 && iOptInt <= 100) {
                            concurrentHashMap.put(next, Integer.valueOf(iOptInt));
                        }
                    }
                    return concurrentHashMap;
                } catch (JSONException e) {
                    Log.i("TTAD.SdkSettings", e.getMessage());
                    return concurrentHashMap;
                }
            }
        };
        this.bx = new rb.kg<Map<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.12
            public AnonymousClass12() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.rb.kg
            /* renamed from: fxn */
            public Map<String, Integer> kg(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    HashMap map = new HashMap(jSONObject.length());
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next)) {
                            int iOptInt = jSONObject.optInt(next, 100);
                            if (iOptInt < 0 || iOptInt > 100) {
                                map.put(next, 100);
                            } else {
                                map.put(next, Integer.valueOf(iOptInt));
                            }
                        }
                    }
                    return map;
                } catch (Exception e) {
                    dx.gff("get applog rate from sp failed:" + e.getMessage(), new Object[0]);
                    return null;
                }
            }
        };
        this.uhw = new HashSet();
        this.ke = new rb.kg<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.2
            public AnonymousClass2() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.rb.kg
            /* renamed from: fxn */
            public Set<String> kg(String str) throws JSONException {
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int iOptInt = jSONObject.optInt("applog_count");
                        if (iOptInt >= 2 && iOptInt <= 100) {
                            rlu.this.je = iOptInt;
                        }
                        int iOptInt2 = jSONObject.optInt("applog_interval");
                        if (iOptInt2 >= 100 && iOptInt2 <= 30000) {
                            rlu.this.rmu = iOptInt2;
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("core_label_arr");
                        if (jSONArray != null) {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                String string = jSONArray.getString(i);
                                if (!TextUtils.isEmpty(string)) {
                                    hashSet.add(string);
                                }
                            }
                        }
                    } catch (JSONException e) {
                        Log.i("TTAD.SdkSettings", e.getMessage());
                    }
                }
                return hashSet.size() == 0 ? new HashSet(Arrays.asList("click", "show", "insight_log", "mrc_show")) : hashSet;
            }
        };
        this.mve = new rb.kg<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.3
            public AnonymousClass3() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.rb.kg
            /* renamed from: fxn */
            public JSONObject kg(String str) {
                JSONObject jSONObject;
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th) {
                    dx.gff("TTAD.SdkSettings", th.getMessage());
                    jSONObject = null;
                }
                return jSONObject == null ? new JSONObject() : jSONObject;
            }
        };
        this.tw = new rb.kg<zu>() { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.4
            public AnonymousClass4() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.rb.kg
            /* renamed from: fxn */
            public zu kg(String str) {
                zu zuVar = new zu();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    zuVar.fxn(jSONObject.optInt("enable_strategy", 0) == 1);
                    zuVar.fxn(fxn(jSONObject.optJSONObject("default")));
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("adid_configs");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            zuVar.fxn(next, fxn(jSONObjectOptJSONObject.getJSONObject(next)));
                        }
                    }
                } catch (Exception unused) {
                }
                return zuVar;
            }

            private zu.fxn fxn(JSONObject jSONObject) {
                if (jSONObject != null) {
                    return new zu.fxn(jSONObject.optInt("retry_times", -1), jSONObject.optInt("time_interval", -1));
                }
                return null;
            }
        };
        try {
            Context contextFxn = rmu.fxn();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("_dataChanged");
            if (Build.VERSION.SDK_INT >= 33) {
                contextFxn.registerReceiver(anonymousClass9, intentFilter, 4);
            } else {
                contextFxn.registerReceiver(anonymousClass9, intentFilter);
            }
        } catch (Exception e) {
            dx.fxn("TTAD.SdkSettings", "", e);
        }
    }

    public static void ggo(String str) {
        if (str == null) {
            str = "";
        }
        String strJch = jch();
        if (strJch == null || !strJch.equals(str)) {
            com.bytedance.sdk.openadsdk.core.gff.fxn().fxn("settings_host_from_meta", str);
            zn = str;
            jt().fxn(8, true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int bh(String str) {
        return uhw(str).je;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean bx(String str) {
        return rmu.hm().uhw(str).ckl == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean ckl(String str) {
        return uhw(str).iwp == 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean dgx(String str) {
        try {
            return uhw(str).jz != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int dx(String str) {
        return uhw(str).uhw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int hie(String str) {
        return uhw(str).mvp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int hm() {
        return this.zu.fxn("max_tpl_cnts", 100);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int iwp(String str) {
        return uhw(str).mve;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int je(String str) {
        return uhw(str).dx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int jq(String str) {
        return uhw(str).dgx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean jz(String str) {
        return uhw(str).ax;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean ke(@NonNull String str) {
        Set set = (Set) this.zu.fxn("privacy_fields_allowed", Collections.EMPTY_SET, rb.kg);
        if (!set.isEmpty()) {
            return set.contains(str);
        }
        int iBx = qhf.bx();
        if (iBx != 1) {
            if (iBx != 2 && iBx != 3) {
                return false;
            }
            if (!"mcc".equals(str) && !"mnc".equals(str)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean rb(String str) {
        return uhw(str).f20163sg == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public JSONObject rmu(String str) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject(this.zu.fxn("core_settings", ""));
        } catch (JSONException e) {
            e = e;
        }
        try {
            jSONObject.put("ad_slot_setting", uhw(str).rz);
            return jSONObject;
        } catch (JSONException e2) {
            e = e2;
            jSONObject2 = jSONObject;
            dx.gff("TTAD.SdkSettings", "getCoreSettingJsonObj", e.getMessage());
            return jSONObject2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean sg(String str) {
        return str == null || uhw(str).zu == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int tw(String str) {
        if (str == null) {
            return 1500;
        }
        return uhw(str).xdg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean ud(String str) {
        return uhw(str).ums;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int ums(String str) {
        return uhw(str).ke;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean xdg(String str) {
        return str == null || DeviceUtils.hie(rmu.fxn()) == 0 || uhw(str).rlu == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean zn(String str) {
        Set set;
        if (TextUtils.isEmpty(str) || (set = (Set) this.zu.fxn("token_adx_ids", Collections.EMPTY_SET, rb.kg)) == null || set.size() == 0) {
            return false;
        }
        return set.contains(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int zu(String str) {
        return uhw(str).hie;
    }

    private static void kg(int i, boolean z) {
        Context contextFxn = rmu.fxn();
        if (contextFxn != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(contextFxn.getPackageName());
                intent.setAction("_tryFetRemoDat");
                intent.putExtra("_force", z);
                intent.putExtra("_source", i);
                contextFxn.sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public void fxn() {
        try {
            gff.fxn();
            this.zu.gff();
            this.rlu.gff();
            Context contextFxn = rmu.fxn();
            File file = new File(new File(contextFxn.getDataDir(), "shared_prefs"), "tt_sdk_settings.xml");
            if (file.exists() && file.isFile()) {
                contextFxn.deleteSharedPreferences(file.getName().replace(".xml", ""));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean hm(String str) {
        int i = uhw(str).rb;
        if (i != 1) {
            return i == 2 && je.gff(rmu.fxn()) != 0;
        }
        return je.hm(rmu.fxn());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int mvp(String str) {
        return uhw(String.valueOf(str)).tw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean rlu(String str) {
        return mvp(str) != 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String gff() {
        return this.zu.fxn("aes_key", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean gff(String str) {
        return uhw(str).zn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public String mve() {
        return this.zu.fxn("ads_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int gff(int i) {
        return uhw(String.valueOf(i)).jq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public void hm(@TTSdkSettings.FETCH_REQUEST_SOURCE int i) {
        fxn(i, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    @NonNull
    public kg uhw(String str) {
        return gff.fxn(str);
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.rlu$4 */
    public class AnonymousClass4 implements rb.kg<zu> {
        public AnonymousClass4() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.rb.kg
        /* renamed from: fxn */
        public zu kg(String str) {
            zu zuVar = new zu();
            try {
                JSONObject jSONObject = new JSONObject(str);
                zuVar.fxn(jSONObject.optInt("enable_strategy", 0) == 1);
                zuVar.fxn(fxn(jSONObject.optJSONObject("default")));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("adid_configs");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        zuVar.fxn(next, fxn(jSONObjectOptJSONObject.getJSONObject(next)));
                    }
                }
            } catch (Exception unused) {
            }
            return zuVar;
        }

        private zu.fxn fxn(JSONObject jSONObject) {
            if (jSONObject != null) {
                return new zu.fxn(jSONObject.optInt("retry_times", -1), jSONObject.optInt("time_interval", -1));
            }
            return null;
        }
    }

    public static int kg(Context context) {
        SharedPreferences sharedPreferencesHm;
        if (context == null || (sharedPreferencesHm = hm(context)) == null) {
            return -2;
        }
        int i = sharedPreferencesHm.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE);
        int i2 = sharedPreferencesHm.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE);
        if (i == Integer.MIN_VALUE && i2 == Integer.MIN_VALUE) {
            return -2;
        }
        return sharedPreferencesHm.getInt(Cookie.IABTCF_GDPR_APPLIES, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public void fxn(JSONObject jSONObject, rb.fxn fxnVar) {
        if (jSONObject == null || !jSONObject.has("dyn_draw_engine_url")) {
            return;
        }
        hie hieVar = this.zu;
        String str = jq;
        String strFxn = hieVar.fxn("dyn_draw_engine_url", str);
        String strOptString = jSONObject.optString("dyn_draw_engine_url", str);
        if (!TextUtils.isEmpty(strFxn) && !TextUtils.isEmpty(strOptString) && !strOptString.equals(strFxn)) {
            com.bytedance.sdk.openadsdk.core.zu.kg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.7
                final /* synthetic */ String fxn;

                public AnonymousClass7(String strOptString2) {
                    str = strOptString2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.equals(rlu.this.zu.fxn("dyn_draw_engine_url", rlu.jq), str)) {
                        com.bytedance.sdk.component.adexpress.fxn.kg.rb.kg().gff();
                    }
                }
            }, 5000L);
        }
        fxnVar.fxn("dyn_draw_engine_url", strOptString2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    @WorkerThread
    public synchronized void kg() {
        SystemClock.elapsedRealtime();
        boolean z = this.xdg;
        this.rlu.fxn(this.xdg);
        this.zu.fxn(this.xdg);
        gff.fxn(!z);
        this.xdg = true;
        SystemClock.elapsedRealtime();
        if (!z) {
            com.bytedance.sdk.openadsdk.core.zu.kg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.rlu.6
                public AnonymousClass6() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (!dgx.fxn()) {
                        com.bytedance.sdk.openadsdk.multipro.aidl.fxn.fxn().kg();
                    } else {
                        rlu.this.hm(1);
                        rlu.this.zc();
                    }
                }
            }, 1000L);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int fxn(String str) {
        if (str == null) {
            return 0;
        }
        return rmu.hm().uhw(str).ud;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int fxn(String str, int i) {
        Integer num;
        Map map = (Map) this.zu.fxn("perf_con_stats_rate", bh, this.f20165sg);
        return (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) ? i : num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public void kg(JSONObject jSONObject, rb.fxn fxnVar) {
        if (jSONObject.has("is_gdpr_user")) {
            int iOptInt = jSONObject.optInt("is_gdpr_user", -1);
            fxnVar.fxn("isGdprUser", (iOptInt == -1 || iOptInt == 1 || iOptInt == 0) ? iOptInt : -1);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int fxn(int i) {
        return uhw(String.valueOf(i)).ci;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean kg(String str) {
        return uhw(str).gff == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public void fxn(long j) {
        this.zu.fxn().fxn("last_req_time", j).fxn();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public void fxn(@TTSdkSettings.FETCH_REQUEST_SOURCE int i, boolean z) {
        if (!com.bytedance.sdk.openadsdk.core.zu.rb() && i != 1 && i != 2) {
            if (z) {
                this.ud = true;
                return;
            }
            return;
        }
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.jq.kg().hm())) {
                return;
            }
            if (this.ud) {
                this.ud = false;
                if (!z) {
                    z = true;
                }
            }
            long jOp = op();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCj = cj();
            long j = jCurrentTimeMillis - jOp;
            if (z || j >= jCj) {
                if (!dgx.fxn()) {
                    kg(i, z);
                } else if (this.ckl.compareAndSet(false, true)) {
                    yws.kg((com.bytedance.sdk.component.tw.tw) new dgx(this, this.zu, this.rlu));
                    com.bytedance.sdk.openadsdk.core.zu.kg().removeCallbacks(this.jz);
                }
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("settings request error", "settings", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public int kg(int i) {
        return uhw(String.valueOf(i)).kg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.dgx.fxn
    public void fxn(boolean z) {
        this.ckl.set(false);
        zc();
        if (z) {
            HashMap map = new HashMap();
            Set<String> setFqm = fqm();
            if (setFqm != null && !setFqm.isEmpty()) {
                map.put(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS, setFqm);
            }
            String strJe = qhf.je();
            if (!TextUtils.isEmpty(strJe)) {
                map.put(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST, strJe);
            }
            map.put(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC, vkm());
            com.bytedance.sdk.openadsdk.core.hie.kg.kg().fxn(map);
            oox();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public void fxn(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("_tryFetRemoDat");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.iwp, intentFilter, 4);
            } else {
                context.registerReceiver(this.iwp, intentFilter);
            }
        } catch (Exception e) {
            dx.fxn("TTAD.SdkSettings", "", e);
        }
        if (ps()) {
            hm(1);
            zc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bh
    public boolean fxn(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        if (cryptDataScene != PangleEncryptConstant.CryptDataScene.GET_ADS && cryptDataScene != PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN) {
            if (cryptDataScene == PangleEncryptConstant.CryptDataScene.APP_LOG) {
                return this.zu.fxn("perf_con_crypt_V4_applog", false);
            }
            return this.zu.fxn("perf_con_crypt_V4", false);
        }
        return this.zu.fxn("perf_con_crypt_V4_get_ad", false);
    }

    public static void fxn(mvp.fxn fxnVar) {
        ConcurrentLinkedQueue<mvp.fxn> concurrentLinkedQueue = dx;
        if (concurrentLinkedQueue.contains(fxnVar)) {
            return;
        }
        concurrentLinkedQueue.add(fxnVar);
    }
}
