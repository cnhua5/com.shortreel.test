package com.bytedance.applog.log;

import com.bytedance.applog.log.EventBus;
import com.bytedance.bdtracker.C2762oOooOoOooO;
import com.bytedance.bdtracker.O000oO000o;
import com.bytedance.bdtracker.oOoOoOoO;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import p186o00o0o00o0.AbstractC6307ooO0OooO0O;
import p186o00o0o00o0.C6209OOOoOOOo;
import p186o00o0o00o0.C6227OoO0oOoO0o;
import p186o00o0o00o0.C6252o0OOo0OO;
import p186o00o0o00o0.O0O0oO0O0o;
import p186o00o0o00o0.OO0OOO0O;
import p186o00o0o00o0.o0000o0000;

/* loaded from: classes3.dex */
public class LogUtils {
    public static final String EVENT_TYPE_EVENT_V3 = "EVENT_V3";
    public static final String EVENT_TYPE_LAUNCH = "LAUNCH";
    public static final String EVENT_TYPE_PROFILE = "PROFILE";
    public static final String EVENT_TYPE_TERMINATE = "TERMINATE";
    public static final String EVENT_TYPE_TRACE = "TRACE";
    public static volatile boolean a = false;

    public static class a implements EventBus.DataFetcher {
        public final /* synthetic */ Object a;

        public a(Object obj) {
            this.a = obj;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() throws JSONException {
            OO0OOO0O oo0ooo0o;
            String upperCase;
            JSONObject jSONObjectM16457O0oooO0ooo = ((OO0OOO0O) this.a).m16457O0oooO0ooo();
            JSONObject jSONObject = new JSONObject();
            AbstractC6307ooO0OooO0O.m16667OoOO0OoOO0(jSONObjectM16457O0oooO0ooo, jSONObject);
            try {
                jSONObject.put("$$APP_ID", ((OO0OOO0O) this.a).f16486O0oOoO0oOo);
                oo0ooo0o = (OO0OOO0O) this.a;
            } catch (JSONException unused) {
            }
            if (oo0ooo0o != null) {
                if ((oo0ooo0o instanceof C2762oOooOoOooO) || (oo0ooo0o instanceof o0000o0000)) {
                    upperCase = LogUtils.EVENT_TYPE_EVENT_V3;
                } else if (oo0ooo0o instanceof C6209OOOoOOOo) {
                    upperCase = ((C6209OOOoOOOo) oo0ooo0o).f16535OOoOOOoO.toUpperCase(Locale.ROOT);
                } else if (oo0ooo0o instanceof C6227OoO0oOoO0o) {
                    upperCase = LogUtils.EVENT_TYPE_LAUNCH;
                } else if (oo0ooo0o instanceof C6252o0OOo0OO) {
                    upperCase = LogUtils.EVENT_TYPE_TERMINATE;
                } else if (oo0ooo0o instanceof oOoOoOoO) {
                    upperCase = LogUtils.EVENT_TYPE_PROFILE;
                } else if (oo0ooo0o instanceof O000oO000o) {
                    upperCase = LogUtils.EVENT_TYPE_TRACE;
                }
                jSONObject.put("$$EVENT_TYPE", upperCase);
                jSONObject.put("$$EVENT_LOCAL_ID", ((OO0OOO0O) this.a).f16488O0oooO0ooo);
                return jSONObject;
            }
            upperCase = "";
            jSONObject.put("$$EVENT_TYPE", upperCase);
            jSONObject.put("$$EVENT_LOCAL_ID", ((OO0OOO0O) this.a).f16488O0oooO0ooo);
            return jSONObject;
        }
    }

    public static String a(String str) {
        return O0O0oO0O0o.m16347oOooOoOooO("applog_", str);
    }

    public static boolean isDisabled() {
        return !a;
    }

    public static void sendJson(String str, JSONObject jSONObject) {
        if (isDisabled() || AbstractC6307ooO0OooO0O.m16670OoOoOoOo(str)) {
            return;
        }
        EventBus.global.get(new Object[0]).emit(a(str), jSONObject);
    }

    public static void sendJsonFetcher(String str, EventBus.DataFetcher dataFetcher) {
        if (isDisabled() || AbstractC6307ooO0OooO0O.m16670OoOoOoOo(str)) {
            return;
        }
        EventBus.global.get(new Object[0]).emit(a(str), dataFetcher);
    }

    public static void sendObject(String str, Object obj) {
        if (isDisabled() || AbstractC6307ooO0OooO0O.m16670OoOoOoOo(str)) {
            return;
        }
        if (obj instanceof OO0OOO0O) {
            EventBus.global.get(new Object[0]).emit(a(str), (EventBus.DataFetcher) new a(obj));
        } else {
            EventBus.global.get(new Object[0]).emit(a(str), obj);
        }
    }

    public static void sendString(String str, String str2) {
        if (isDisabled() || AbstractC6307ooO0OooO0O.m16670OoOoOoOo(str)) {
            return;
        }
        EventBus.global.get(new Object[0]).emit(a(str), str2);
    }

    public static void setEnable(boolean z) {
        a = z;
    }
}
