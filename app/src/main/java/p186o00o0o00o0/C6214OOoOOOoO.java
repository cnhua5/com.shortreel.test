package p186o00o0o00o0;

import com.bytedance.applog.Level;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.bdtracker.C2763oOooooOooo;
import com.bytedance.vodsetting.Module;
import com.thinkup.expressad.videocommon.oo.m;
import com.vungle.ads.internal.ConfigManager;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6214OOoOOOoO extends AbstractC6194O0oOOO0oOO {

    /* renamed from: o00o0Ʃo00o0శƩ.OOoOŽOOoOࣗŽ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements EventBus.DataFetcher {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ JSONObject f16586oOooOoOooO;

        public oOooOoOooO(JSONObject jSONObject) {
            this.f16586oOooOoOooO = jSONObject;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            AbstractC6307ooO0OooO0O.m16667OoOO0OoOO0(this.f16586oOooOoOooO, jSONObject);
            try {
                jSONObject.put(m.ooo, C6214OOoOOOoO.this.f16428O00ooO00oo.f16547O0o0oO0o0o);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public C6214OOoOOOoO(C2763oOooooOooo c2763oOooooOooo) {
        super(c2763oOooooOooo, c2763oOooooOooo.f8293O0OOoO0OOo.f16903O00ooO00oo.getLong("app_log_last_config_time", 0L));
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: O000oŠO000o͗Š */
    public long[] mo16360O000oO000o() {
        return C6241o000oo000o.f16667O0OOoO0OOo;
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: O00ooťO00ooӂť */
    public boolean mo16361O00ooO00oo() {
        return true;
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public long mo16362O0O0oO0O0o() {
        return this.f16427O000oO000o.f8293O0OOoO0OOo.f16903O00ooO00oo.getLong(Module.CommonKey.FetchInterval, com.thinkup.expressad.om.o.m.oo0m);
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: oOOooşoOOooವş */
    public String mo16363oOOoooOOoo() {
        return "Configure";
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean mo16364oOoOoOoO() throws JSONException {
        String strM16636oOoOoOoO;
        OO00OOO00O oo00ooo00o = this.f16427O000oO000o.f8297O0o0OO0o0O;
        JSONObject jSONObjectM16427Oo00oOo00o = oo00ooo00o.m16427Oo00oOo00o();
        if (oo00ooo00o.m16433OoO0oOoO0o() != 0 && jSONObjectM16427Oo00oOo00o != null) {
            JSONObject jSONObjectM16626O0oO0O0oO0 = C6302oo0o0oo0o0.m16626O0oO0O0oO0(jSONObjectM16427Oo00oOo00o);
            if (this.f16427O000oO000o.f8293O0OOoO0OOo.f16918oOoOoOoO.isEventFilterEnable()) {
                jSONObjectM16626O0oO0O0oO0.put("event_filter", 1);
            }
            C6199O0oooO0ooo.m16404oOOoooOOoo(this.f16428O00ooO00oo, jSONObjectM16626O0oO0O0oO0);
            String strM16683oOooooOooo = this.f16428O00ooO00oo.f16544O0OooO0Ooo.m16683oOooooOooo(oo00ooo00o.m16427Oo00oOo00o(), this.f16427O000oO000o.m6964O0oooO0ooo().getSettingUri(), true, Level.L1);
            C6302oo0o0oo0o0 c6302oo0o0oo0o0 = this.f16428O00ooO00oo.f16545O0o00O0o00;
            String strM16627oOooooOooo = C6302oo0o0oo0o0.m16627oOooooOooo(strM16683oOooooOooo, C6199O0oooO0ooo.f16447oOooooOooo);
            c6302oo0o0oo0o0.f16844oOooooOooo.f16562OoO0OOoO0O.debug(11, "Start to get config to uri:{} with request:{}...", strM16627oOooooOooo, jSONObjectM16626O0oO0O0oO0);
            try {
                strM16636oOoOoOoO = c6302oo0o0oo0o0.m16636oOoOoOoO(jSONObjectM16626O0oO0O0oO0, strM16627oOooooOooo, c6302oo0o0oo0o0.m16635oOOoooOOoo(), 60000);
            } catch (Throwable th) {
                c6302oo0o0oo0o0.f16844oOooooOooo.f16562OoO0OOoO0O.error(11, "Config failed", th, new Object[0]);
                strM16636oOoOoOoO = null;
            }
            c6302oo0o0oo0o0.f16844oOooooOooo.f16562OoO0OOoO0O.debug(11, "Get config with response:{}", strM16636oOoOoOoO);
            JSONObject jSONObjectM16628O000oO000o = c6302oo0o0oo0o0.m16628O000oO000o(strM16636oOoOoOoO);
            JSONObject jSONObjectOptJSONObject = (jSONObjectM16628O000oO000o == null || !"ss_app_log".equals(jSONObjectM16628O000oO000o.optString("magic_tag", ""))) ? null : jSONObjectM16628O000oO000o.optJSONObject(com.thinkup.expressad.foundation.on.on.o.m.nno);
            C6322oooooooo c6322oooooooo = this.f16427O000oO000o.f8293O0OOoO0OOo;
            o00O0o00O0 o00o0o00o0 = this.f16428O00ooO00oo.f16559Oo0OoOo0Oo;
            if (o00o0o00o0 != null) {
                o00o0o00o0.onRemoteConfigGet(!AbstractC6307ooO0OooO0O.m16666OoO0OoO0(jSONObjectOptJSONObject, c6322oooooooo.f16906O0Oo0O0Oo0), jSONObjectOptJSONObject);
            }
            if (jSONObjectOptJSONObject != null) {
                c6322oooooooo.f16920oOooooOooo.f16562OoO0OOoO0O.debug(Collections.singletonList(ConfigManager.TAG), "Set config:{}", jSONObjectOptJSONObject);
                c6322oooooooo.f16906O0Oo0O0Oo0 = jSONObjectOptJSONObject;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jOptInt = jSONObjectOptJSONObject.optInt("session_interval", 0);
                if (jOptInt <= 0 || jOptInt > 604800) {
                    c6322oooooooo.f16903O00ooO00oo.remove("session_interval");
                } else {
                    c6322oooooooo.f16903O00ooO00oo.putLong("session_interval", jOptInt * 1000);
                }
                long jOptInt2 = jSONObjectOptJSONObject.optInt("batch_event_interval", 60) * 1000;
                if (jOptInt2 < 10000 || jOptInt2 > 300000) {
                    c6322oooooooo.f16903O00ooO00oo.remove("batch_event_interval");
                } else {
                    c6322oooooooo.f16903O00ooO00oo.putLong("batch_event_interval", jOptInt2);
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("batch_event_size", -1);
                if (c6322oooooooo.m16705oOOoooOOoo(iOptInt)) {
                    c6322oooooooo.f16903O00ooO00oo.putInt("batch_event_size", iOptInt);
                } else {
                    c6322oooooooo.f16903O00ooO00oo.remove("batch_event_size");
                }
                int iOptInt2 = jSONObjectOptJSONObject.optInt("send_launch_timely", 0);
                if (iOptInt2 <= 0 || iOptInt2 > 604800) {
                    c6322oooooooo.f16903O00ooO00oo.remove("send_launch_timely");
                } else {
                    c6322oooooooo.f16903O00ooO00oo.putInt("send_launch_timely", iOptInt2);
                }
                long jOptInt3 = jSONObjectOptJSONObject.optInt("abtest_fetch_interval", 0);
                if (jOptInt3 <= 20 || jOptInt3 > 604800) {
                    c6322oooooooo.f16903O00ooO00oo.remove("abtest_fetch_interval");
                } else {
                    c6322oooooooo.f16903O00ooO00oo.putLong("abtest_fetch_interval", jOptInt3 * 1000);
                }
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("bav_log_collect", c6322oooooooo.f16918oOoOoOoO.isAutoTrackEnabled());
                c6322oooooooo.f16903O00ooO00oo.putBoolean("bav_log_collect", zOptBoolean);
                c6322oooooooo.f16916O0ooO0oo = zOptBoolean ? 1 : 0;
                c6322oooooooo.f16903O00ooO00oo.putBoolean("bav_ab_config", jSONObjectOptJSONObject.optBoolean("bav_ab_config", c6322oooooooo.f16918oOoOoOoO.isAbEnable()));
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("real_time_events");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    c6322oooooooo.f16903O00ooO00oo.remove("real_time_events");
                } else {
                    c6322oooooooo.f16903O00ooO00oo.putString("real_time_events", jSONArrayOptJSONArray.toString());
                }
                c6322oooooooo.f16908O0o00O0o00 = null;
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("sensitive_fields");
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                    c6322oooooooo.f16903O00ooO00oo.remove("sensitive_fields");
                } else {
                    c6322oooooooo.f16903O00ooO00oo.putString("sensitive_fields", jSONArrayOptJSONArray2.toString());
                }
                c6322oooooooo.f16903O00ooO00oo.putLong("app_log_last_config_time", jCurrentTimeMillis);
                int iOptInt3 = jSONObjectOptJSONObject.optInt("forbid_report_phone_detail_info", -1);
                if (iOptInt3 >= 0) {
                    c6322oooooooo.f16903O00ooO00oo.putBoolean("forbid_report_phone_detail_info", iOptInt3 > 0);
                }
                long jOptLong = jSONObjectOptJSONObject.optLong(Module.CommonKey.FetchInterval, 21600L) * 1000;
                if (jOptLong < 1800000 || jOptLong > 172800000) {
                    jOptLong = com.thinkup.expressad.om.o.m.oo0m;
                }
                c6322oooooooo.f16903O00ooO00oo.putLong(Module.CommonKey.FetchInterval, jOptLong);
                if (jSONObjectOptJSONObject.has("applog_disable_monitor")) {
                    c6322oooooooo.f16903O00ooO00oo.putBoolean("monitor_enabled", jSONObjectOptJSONObject.optInt("applog_disable_monitor", 0) == 1);
                }
                if (jSONObjectOptJSONObject.has("enter_background_not_send")) {
                    c6322oooooooo.f16903O00ooO00oo.putBoolean("enter_background_not_send", jSONObjectOptJSONObject.optInt("enter_background_not_send") == 1);
                }
                c6322oooooooo.m16704O0ooO0oo();
                this.f16428O00ooO00oo.setForbidReportPhoneDetailInfo(c6322oooooooo.f16903O00ooO00oo.getBoolean("forbid_report_phone_detail_info", false));
                if (!c6322oooooooo.m16701O0oOOO0oOO()) {
                    this.f16427O000oO000o.f8305OOOoOOOo = null;
                }
                C2763oOooooOooo c2763oOooooOooo = this.f16427O000oO000o;
                c2763oOooooOooo.f8298O0o0oO0o0o.removeMessages(13);
                c2763oOooooOooo.f8298O0o0oO0o0o.sendEmptyMessage(13);
                if (this.f16427O000oO000o.f8293O0OOoO0OOo.f16918oOoOoOoO.isEventFilterEnable()) {
                    String strM16358oOooOoOooO = O0OOoO0OOo.m16358oOooOoOooO(this.f16428O00ooO00oo, "sp_filter_name");
                    C2763oOooooOooo c2763oOooooOooo2 = this.f16427O000oO000o;
                    c2763oOooooOooo2.f8315OoO0OoO0 = AbstractC6224Oo0o0Oo0o0.m16493oOooOoOooO(c2763oOooooOooo2.m6957O0o00O0o00(), strM16358oOooOoOooO, jSONObjectOptJSONObject);
                }
                if (!LogUtils.isDisabled()) {
                    LogUtils.sendJsonFetcher("fetch_log_settings_end", new oOooOoOooO(jSONObjectOptJSONObject));
                }
                return true;
            }
        }
        return false;
    }
}
