package p186o00o0o00o0;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.store.kv.IKVStore;
import com.bytedance.bdtracker.C2762oOooOoOooO;
import com.bytedance.vodsetting.Module;
import com.thinkup.expressad.videocommon.oo.m;
import com.vungle.ads.internal.ConfigManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.ooooȑooooސȑ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6322oooooooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final IKVStore f16902O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final IKVStore f16903O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public volatile JSONObject f16904O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public volatile String f16905O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public volatile JSONObject f16906O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final Set f16907O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public volatile HashSet f16908O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f16909O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f16910O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public long f16911O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public int f16912O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public long f16913O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public boolean f16914O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final C6277oOO00oOO00 f16915O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f16916O0ooO0oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final IKVStore f16917oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InitConfig f16918oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f16919oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C6210OOo0OOo0 f16920oOooooOooo;

    /* renamed from: o00o0Ʃo00o0శƩ.ooooȑooooސȑ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements EventBus.DataFetcher {
        public oOooOoOooO() {
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            String str;
            String str2;
            String str3;
            String str4;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put(m.ooo, C6322oooooooo.this.f16920oOooooOooo.f16547O0o0oO0o0o);
                long j = C6322oooooooo.this.f16903O00ooO00oo.getLong("session_interval", 0L);
                if (j > 0) {
                    str = j + "ms";
                } else {
                    str = "--";
                }
                jSONObject2.put("后台会话时长", str);
                long j2 = C6322oooooooo.this.f16903O00ooO00oo.getLong("batch_event_interval", 0L);
                if (j2 > 0) {
                    str2 = j2 + "ms";
                } else {
                    str2 = "--";
                }
                jSONObject2.put("事件上报周期", str2);
                long j3 = C6322oooooooo.this.f16903O00ooO00oo.getLong("abtest_fetch_interval", 0L);
                if (j3 > 0) {
                    str3 = j3 + "ms";
                } else {
                    str3 = "--";
                }
                jSONObject2.put("AB实验更新周期", str3);
                jSONObject2.put("全埋点开关", C6322oooooooo.this.f16903O00ooO00oo.getBoolean("bav_log_collect", false));
                jSONObject2.put("AB实验开关", C6322oooooooo.this.f16903O00ooO00oo.getBoolean("bav_ab_config", false));
                jSONObject2.put("实时埋点事件", C6322oooooooo.this.f16903O00ooO00oo.getString("real_time_events", "[]"));
                jSONObject2.put("禁止采集手机详情", C6322oooooooo.this.f16903O00ooO00oo.getBoolean("forbid_report_phone_detail_info", false));
                long j4 = C6322oooooooo.this.f16903O00ooO00oo.getLong(Module.CommonKey.FetchInterval, 0L);
                if (j4 > 0) {
                    str4 = j4 + "ms";
                } else {
                    str4 = "--";
                }
                jSONObject2.put("服务端配置更新周期", str4);
                jSONObject2.put("禁止内部监控开关", C6322oooooooo.this.f16903O00ooO00oo.getBoolean("applog_disable_monitor", false));
                int i = C6322oooooooo.this.f16903O00ooO00oo.getInt("batch_event_size", -1);
                StringBuilder sb = new StringBuilder();
                sb.append(i >= 0 ? Integer.valueOf(i) : "--");
                sb.append("条");
                jSONObject2.put("事件累计上报数量", sb.toString());
                jSONObject2.put("禁止采集的敏感字段", C6322oooooooo.this.f16903O00ooO00oo.getString("sensitive_fields", "--"));
                jSONObject2.put("服务端黑名单事件", C6322oooooooo.this.f16907O0OooO0Ooo);
                jSONObject.put(com.thinkup.expressad.foundation.on.on.o.m.nno, jSONObject2);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public C6322oooooooo(C6210OOo0OOo0 c6210OOo0OOo0, Context context, InitConfig initConfig) {
        new HashSet();
        this.f16907O0OooO0Ooo = new HashSet();
        this.f16909O0o0OO0o0O = 0;
        this.f16910O0o0oO0o0o = 27;
        this.f16911O0oO0O0oO0 = 0L;
        this.f16912O0oOOO0oOO = 0;
        this.f16913O0oOoO0oOo = 0L;
        this.f16914O0oo0O0oo0 = false;
        this.f16916O0ooO0oo = 1;
        this.f16920oOooooOooo = c6210OOo0OOo0;
        this.f16919oOooOoOooO = context;
        this.f16918oOoOoOoO = initConfig;
        IKVStore iKVStoreM16578oOooooOooo = AbstractC6276oO0ooO0o.m16578oOooooOooo(initConfig, context, initConfig.getSpName());
        this.f16903O00ooO00oo = iKVStoreM16578oOooooOooo;
        this.f16917oOOoooOOoo = AbstractC6276oO0ooO0o.m16578oOooooOooo(initConfig, context, O0OOoO0OOo.m16358oOooOoOooO(c6210OOo0OOo0, "header_custom"));
        this.f16902O000oO000o = AbstractC6276oO0ooO0o.m16578oOooooOooo(initConfig, context, O0OOoO0OOo.m16358oOooOoOooO(c6210OOo0OOo0, "last_sp_session"));
        this.f16915O0oooO0ooo = new C6277oOO00oOO00(iKVStoreM16578oOooooOooo, c6210OOo0OOo0.f16562OoO0OOoO0O);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean m16691O000oO000o(long j) {
        return j >= 10000 && j <= 300000;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final boolean m16692O00ooO00oo(String str) {
        String string = this.f16903O00ooO00oo.getString("sensitive_fields", "");
        return !TextUtils.isEmpty(string) && string.contains(str);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public String m16693O0O0oO0O0o() {
        String channel = this.f16918oOoOoOoO.getChannel();
        if (TextUtils.isEmpty(channel)) {
            channel = this.f16918oOoOoOoO.getTweakedChannel();
        }
        if (TextUtils.isEmpty(channel)) {
            try {
                return this.f16919oOooOoOooO.getPackageManager().getApplicationInfo(this.f16919oOooOoOooO.getPackageName(), 128).metaData.getString("UMENG_CHANNEL");
            } catch (Throwable th) {
                this.f16920oOooooOooo.f16562OoO0OOoO0O.error(Collections.singletonList(ConfigManager.TAG), "getChannel failed", th, new Object[0]);
            }
        }
        return channel;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public String m16694O0OOoO0OOo() {
        String string;
        String str = this.f16905O0OOoO0OOo;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        synchronized (this) {
            string = this.f16917oOOoooOOoo.getString("external_ab_version", "");
            this.f16905O0OOoO0OOo = string;
        }
        return string;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long m16695O0Oo0O0Oo0() {
        return this.f16903O00ooO00oo.getLong("session_interval", WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public String m16696O0OooO0Ooo() {
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("ssid_");
        sbM16348oOooooOooo.append(this.f16918oOoOoOoO.getAid());
        return sbM16348oOooooOooo.toString();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public String m16697O0o00O0o00() {
        return this.f16917oOOoooOOoo.getString("user_unique_id", "");
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public String m16698O0o0OO0o0O() {
        return this.f16917oOOoooOOoo.getString("user_unique_id_type", null);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean m16699O0o0oO0o0o() {
        return this.f16918oOoOoOoO.isAbEnable() && this.f16903O00ooO00oo.getBoolean("bav_ab_config", this.f16918oOoOoOoO.isAbEnable());
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean m16700O0oO0O0oO0() {
        if (this.f16918oOoOoOoO.getProcess() == 0) {
            String strM16660Oo0OOOo0OO = AbstractC6307ooO0OooO0O.m16660Oo0OOOo0OO();
            if (TextUtils.isEmpty(strM16660Oo0OOOo0OO)) {
                this.f16918oOoOoOoO.setProcess(0);
            } else {
                this.f16918oOoOoOoO.setProcess(strM16660Oo0OOOo0OO.contains(":") ? 2 : 1);
            }
        }
        return this.f16918oOoOoOoO.getProcess() == 1;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public boolean m16701O0oOOO0oOO() {
        return this.f16903O00ooO00oo.getBoolean("monitor_enabled", this.f16918oOoOoOoO.isMonitorEnabled());
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean m16702O0oOoO0oOo() {
        return this.f16918oOoOoOoO.isOaidEnabled() && !m16692O00ooO00oo("oaid");
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public boolean m16703O0oo0O0oo0() {
        return this.f16918oOoOoOoO.isOperatorInfoEnabled() && !m16692O00ooO00oo("carrier");
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public void m16704O0ooO0oo() {
        if (LogUtils.isDisabled() || this.f16903O00ooO00oo.getLong("app_log_last_config_time", 0L) <= 0) {
            return;
        }
        LogUtils.sendJsonFetcher("remote_settings", new oOooOoOooO());
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m16705oOOoooOOoo(int i) {
        long j = i;
        return j >= 50 && j <= 9999;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m16706oOoOoOoO(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("backoff_ratio", 0);
        this.f16909O0o0OO0o0O = iOptInt;
        if (iOptInt < 0 || iOptInt > 10000) {
            this.f16909O0o0OO0o0O = 0;
        }
        int i = this.f16909O0o0OO0o0O > 0 ? 1 : 27;
        int iOptInt2 = jSONObject.optInt("max_request_frequency", i);
        this.f16910O0o0oO0o0o = iOptInt2;
        if (iOptInt2 < 1 || iOptInt2 > 27) {
            this.f16910O0o0oO0o0o = i;
        }
        int i2 = this.f16909O0o0OO0o0O;
        if (i2 > 0 && this.f16911O0oO0O0oO0 == 0) {
            this.f16911O0oO0O0oO0 = System.currentTimeMillis();
            this.f16912O0oOOO0oOO = 1;
        } else if (i2 == 0) {
            this.f16911O0oO0O0oO0 = 0L;
            this.f16912O0oOOO0oOO = 0;
        }
        this.f16913O0oOoO0oOo = jSONObject.optLong("batch_event_interval", 0L) * 1000;
        this.f16914O0oo0O0oo0 = jSONObject.optInt("enter_background_not_send") == 1;
        IAppLogLogger iAppLogLogger = this.f16920oOooooOooo.f16562OoO0OOoO0O;
        List<String> listSingletonList = Collections.singletonList(ConfigManager.TAG);
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("updateLogRespConfig mBackoffRatio: ");
        sbM16348oOooooOooo.append(this.f16909O0o0OO0o0O);
        sbM16348oOooooOooo.append(", mMaxRequestFrequency: ");
        sbM16348oOooooOooo.append(this.f16910O0o0oO0o0o);
        sbM16348oOooooOooo.append(", mBackoffWindowStartTime: ");
        sbM16348oOooooOooo.append(this.f16911O0oO0O0oO0);
        sbM16348oOooooOooo.append(", mBackoffWindowSendCount: ");
        sbM16348oOooooOooo.append(this.f16912O0oOOO0oOO);
        sbM16348oOooooOooo.append(", mEventIntervalFromLogResp: ");
        sbM16348oOooooOooo.append(this.f16913O0oOoO0oOo);
        iAppLogLogger.debug(listSingletonList, sbM16348oOooooOooo.toString(), new Object[0]);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public List m16707oOooOoOooO(List list) {
        Iterator it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            OO0OOO0O oo0ooo0o = (OO0OOO0O) it.next();
            if (oo0ooo0o instanceof C2762oOooOoOooO) {
                C2762oOooOoOooO c2762oOooOoOooO = (C2762oOooOoOooO) oo0ooo0o;
                HashSet hashSet = this.f16908O0o00O0o00;
                if (hashSet == null) {
                    hashSet = new HashSet();
                    try {
                        JSONArray jSONArray = new JSONArray(this.f16903O00ooO00oo.getString("real_time_events", "[]"));
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String string = jSONArray.getString(i);
                            if (!TextUtils.isEmpty(string)) {
                                hashSet.add(string);
                            }
                        }
                    } catch (Throwable th) {
                        this.f16920oOooooOooo.f16562OoO0OOoO0O.error(Collections.singletonList(ConfigManager.TAG), "getRealTimeEvents failed", th, new Object[0]);
                    }
                }
                this.f16908O0o00O0o00 = hashSet;
                if (hashSet.contains(c2762oOooOoOooO.f8289Oo0OOOo0OO)) {
                    it.remove();
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(oo0ooo0o);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public JSONObject m16708oOooooOooo() {
        JSONObject jSONObject = this.f16904O0O0oO0O0o;
        if (jSONObject != null) {
            return jSONObject;
        }
        synchronized (this) {
            try {
                jSONObject = new JSONObject(this.f16917oOOoooOOoo.getString("ab_configure", ""));
            } catch (Throwable unused) {
            }
            if (jSONObject == null) {
                try {
                    jSONObject = new JSONObject();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f16904O0O0oO0O0o = jSONObject;
        }
        return jSONObject;
    }
}
