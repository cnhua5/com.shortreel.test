package p186o00o0o00o0;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.store.kv.IKVStore;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.expressad.videocommon.oo.m;
import com.vungle.ads.internal.ConfigManager;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.OO00OȰOO00OࢠȰ, reason: invalid class name */
/* loaded from: classes3.dex */
public class OO00OOO00O {

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final String[] f16455O0oO0O0oO0 = {"channel", "package", "app_version"};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f16456O000oO000o;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final IKVStore f16458O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final C6319oooOOoooOO f16459O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final C6210OOo0OOo0 f16460O0Oo0O0Oo0;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean f16463O0o0OO0o0O;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C6322oooooooo f16466oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public volatile boolean f16467oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Context f16468oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public volatile JSONObject f16465oOOoooOOoo = new JSONObject();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Set f16457O00ooO00oo = new LinkedHashSet(32);

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f16461O0OooO0Ooo = 0;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final Set f16462O0o00O0o00 = new HashSet(4);

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final Set f16464O0o0oO0o0o = new HashSet();

    /* renamed from: o00o0Ʃo00o0శƩ.OO00OȰOO00OࢠȰ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements EventBus.DataFetcher {
        public oOooOoOooO() {
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(m.ooo, OO00OOO00O.this.f16460O0Oo0O0Oo0.f16547O0o0oO0o0o);
                jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, OO00OOO00O.this.f16465oOOoooOOoo.optString("device_id", ""));
                jSONObject.put("bdDid", OO00OOO00O.this.m16422O0oo0O0oo0());
                jSONObject.put("ssid", OO00OOO00O.this.m16435OoOO0OoOO0());
                jSONObject.put("installId", OO00OOO00O.this.m16429Oo0OoOo0Oo());
                jSONObject.put("uuid", OO00OOO00O.this.m16437OoOooOoOoo());
                jSONObject.put("uuidType", OO00OOO00O.this.m16439Ooo00Ooo00());
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.OO00OȰOO00OࢠȰ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C6202oOooooOooo implements EventBus.DataFetcher {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ JSONObject f16470oOooOoOooO;

        public C6202oOooooOooo(JSONObject jSONObject) {
            this.f16470oOooOoOooO = jSONObject;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            AbstractC6307ooO0OooO0O.m16667OoOO0OoOO0(this.f16470oOooOoOooO, jSONObject);
            try {
                jSONObject.put(m.ooo, OO00OOO00O.this.f16460O0Oo0O0Oo0.f16547O0o0oO0o0o);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public OO00OOO00O(C6210OOo0OOo0 c6210OOo0OOo0, Context context, C6322oooooooo c6322oooooooo) {
        this.f16463O0o0OO0o0O = false;
        this.f16460O0Oo0O0Oo0 = c6210OOo0OOo0;
        this.f16468oOooooOooo = context;
        this.f16466oOoOoOoO = c6322oooooooo;
        IKVStore iKVStore = c6322oooooooo.f16903O00ooO00oo;
        this.f16458O0O0oO0O0o = iKVStore;
        this.f16459O0OOoO0OOo = c6210OOo0OOo0.f16571oOOoooOOoo.m16461oOooOoOooO(c6210OOo0OOo0, context, c6322oooooooo);
        this.f16463O0o0OO0o0O = iKVStore.getBoolean("forbid_report_phone_detail_info", false);
        boolean z = c6322oooooooo.f16903O00ooO00oo.getBoolean("is_first_app_launch", true);
        String userUniqueId = c6322oooooooo.f16918oOoOoOoO.getUserUniqueId();
        String userUniqueIdType = c6322oooooooo.f16918oOoOoOoO.getUserUniqueIdType();
        if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(userUniqueId) && z) {
            m16432OoO0OOoO0O(userUniqueId);
        }
        if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(userUniqueIdType) && z) {
            m16438OoOoOoOo(userUniqueIdType);
        }
        if (z) {
            c6322oooooooo.f16903O00ooO00oo.putBoolean("is_first_app_launch", false);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static void m16409O0OOoO0OOo(JSONObject jSONObject, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static boolean m16410OOoOOOoO(JSONObject jSONObject) {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("device_id", "");
            String strOptString2 = jSONObject.optString("install_id", "");
            String strOptString3 = jSONObject.optString("bd_did", "");
            if ((AbstractC6307ooO0OooO0O.m16653O0oo0O0oo0(strOptString) || AbstractC6307ooO0OooO0O.m16653O0oo0O0oo0(strOptString3)) && AbstractC6307ooO0OooO0O.m16653O0oo0O0oo0(strOptString2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m16411O000oO000o(String str, String str2) {
        if (this.f16466oOoOoOoO.m16699O0o0oO0o0o() && this.f16466oOoOoOoO.f16918oOoOoOoO.isAbEnable()) {
            Set setM16420O0oOOO0oOO = m16420O0oOOO0oOO(str);
            setM16420O0oOOO0oOO.removeAll(m16420O0oOOO0oOO(str2));
            o00O0o00O0 o00o0o00o0 = this.f16460O0Oo0O0Oo0.f16559Oo0OoOo0Oo;
            if (o00o0o00o0 != null) {
                o00o0o00o0.onAbVidsChange(m16448oOooooOooo(setM16420O0oOOO0oOO), str2);
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m16412O00ooO00oo(HashMap map) {
        JSONObject jSONObject;
        if (map == null || map.isEmpty()) {
            jSONObject = null;
        } else {
            jSONObject = new JSONObject();
            JSONObject jSONObjectM16425OOOoOOOo = m16425OOOoOOOo();
            if (jSONObjectM16425OOOoOOOo != null) {
                AbstractC6307ooO0OooO0O.m16643O0O0oO0O0o(jSONObject, jSONObjectM16425OOOoOOOo);
            }
            try {
                for (Map.Entry entry : map.entrySet()) {
                    if (!TextUtils.isEmpty((CharSequence) entry.getKey())) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                }
            } catch (Throwable th) {
                this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.error(Collections.singletonList("DeviceManager"), "Set custom header failed", th, new Object[0]);
            }
        }
        m16421O0oOoO0oOo(jSONObject);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m16413O0O0oO0O0o(JSONObject jSONObject) {
        C6322oooooooo c6322oooooooo = this.f16466oOoOoOoO;
        c6322oooooooo.f16920oOooooOooo.f16562OoO0OOoO0O.debug(Collections.singletonList(ConfigManager.TAG), "setAbConfig:{}", jSONObject);
        c6322oooooooo.f16917oOOoooOOoo.putString("ab_configure", jSONObject == null ? "" : jSONObject.toString());
        c6322oooooooo.f16904O0O0oO0O0o = null;
        if (!LogUtils.isDisabled()) {
            LogUtils.sendJsonFetcher("set_abconfig", new O0oO0o(c6322oooooooo, jSONObject));
        }
        m16423O0oooO0ooo(jSONObject);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final boolean m16414O0Oo0O0Oo0(String str, Object obj) {
        Object objOpt = this.f16465oOOoooOOoo.opt(str);
        if (obj == objOpt || (obj != null && obj.equals(objOpt))) {
            if (this.f16467oOooOoOooO || obj != null || objOpt != null) {
                return false;
            }
            this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.debug(O0O0oO0O0o.m16347oOooOoOooO("未初始化时都为 null 无法做到赋值的: ", str), new Object[0]);
            return true;
        }
        synchronized (this) {
            try {
                try {
                    JSONObject jSONObject = this.f16465oOOoooOOoo;
                    JSONObject jSONObject2 = new JSONObject();
                    AbstractC6307ooO0OooO0O.m16643O0O0oO0O0o(jSONObject2, jSONObject);
                    jSONObject2.put(str, obj);
                    if (!this.f16467oOooOoOooO && obj == null) {
                        this.f16462O0o00O0o00.add(str);
                    }
                    m16418O0o0oO0o0o(jSONObject2);
                } catch (JSONException e) {
                    this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.error(Collections.singletonList("DeviceManager"), "Update header:{} to value:{} failed", e, str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.debug(Collections.singletonList("DeviceManager"), "Update header:{} from old:{} to new value:{}", str, objOpt, obj);
        return true;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public synchronized boolean m16415O0OooO0Ooo(JSONObject jSONObject, String str, String str2, String str3, String str4, String str5, String str6) {
        boolean z;
        boolean z2;
        this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.debug(Collections.singletonList("DeviceManager"), "saveRegisterInfo -> uuid:" + str + ", did:" + str2 + ", iid:" + str3 + ", ssid:" + str4 + ", did:" + str5 + ", cd:" + str6 + ", response:{}", jSONObject);
        if (!AbstractC6307ooO0OooO0O.m16655O0ooO0oo(m16437OoOooOoOoo(), str)) {
            this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.debug(1, "saveRegisterInfo interrupted for uuid is changed", new Object[0]);
            return true;
        }
        this.f16456O000oO000o = jSONObject.optInt("new_user", 0) > 0;
        String strOptString = jSONObject.optString("device_token", "");
        boolean zM16653O0oo0O0oo0 = AbstractC6307ooO0OooO0O.m16653O0oo0O0oo0(str2);
        boolean zM16653O0oo0O0oo02 = AbstractC6307ooO0OooO0O.m16653O0oo0O0oo0(str3);
        boolean zM16653O0oo0O0oo03 = AbstractC6307ooO0OooO0O.m16653O0oo0O0oo0(str5);
        boolean zM16653O0oo0O0oo04 = AbstractC6307ooO0OooO0O.m16653O0oo0O0oo0(str6);
        try {
            boolean zM16653O0oo0O0oo05 = AbstractC6307ooO0OooO0O.m16653O0oo0O0oo0(str4);
            int i = this.f16458O0O0oO0O0o.getInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, 0);
            int iOptInt = this.f16465oOOoooOOoo.optInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, 0);
            if (i != iOptInt) {
                this.f16458O0O0oO0O0o.putInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, iOptInt);
            }
            String string = this.f16458O0O0oO0O0o.getString("channel", "");
            String strOptString2 = this.f16465oOOoooOOoo.optString("channel", "");
            if (!TextUtils.equals(string, strOptString2)) {
                this.f16458O0O0oO0O0o.putString("channel", strOptString2);
            }
            this.f16458O0O0oO0O0o.putString("device_token", strOptString);
            if ((zM16653O0oo0O0oo0 || (zM16653O0oo0O0oo03 && zM16653O0oo0O0oo04)) && zM16653O0oo0O0oo02) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f16458O0O0oO0O0o.putLong("register_time", jCurrentTimeMillis);
                m16414O0Oo0O0Oo0("register_time", Long.valueOf(jCurrentTimeMillis));
            } else if (!zM16653O0oo0O0oo0 && (!zM16653O0oo0O0oo03 || !zM16653O0oo0O0oo04)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("response", jSONObject);
                this.f16460O0Oo0O0Oo0.onEventV3("tt_fetch_did_error", jSONObject2, 0);
            }
            String strM16684O000oO000o = this.f16459O0OOoO0OOo.m16684O000oO000o();
            String string2 = this.f16458O0O0oO0O0o.getString("bd_did", null);
            this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.debug(Collections.singletonList("DeviceManager"), "device: od=" + strM16684O000oO000o + " nd=" + str2 + " ck=" + zM16653O0oo0O0oo0, new Object[0]);
            if (zM16653O0oo0O0oo0) {
                if (str2.equals(this.f16465oOOoooOOoo.optString("device_id"))) {
                    z2 = false;
                } else {
                    JSONObject jSONObject3 = this.f16465oOOoooOOoo;
                    JSONObject jSONObject4 = new JSONObject();
                    AbstractC6307ooO0OooO0O.m16643O0O0oO0O0o(jSONObject4, jSONObject3);
                    jSONObject4.put("device_id", str2);
                    m16418O0o0oO0o0o(jSONObject4);
                    this.f16459O0OOoO0OOo.m16685O00ooO00oo(str2);
                    z2 = true;
                }
                if (!str2.equals(strM16684O000oO000o)) {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            if (zM16653O0oo0O0oo03 && m16414O0Oo0O0Oo0("bd_did", str5)) {
                this.f16458O0O0oO0O0o.putString("bd_did", str5);
                z2 = true;
            }
            String strOptString3 = this.f16465oOOoooOOoo.optString("install_id", "");
            if (zM16653O0oo0O0oo02 && m16414O0Oo0O0Oo0("install_id", str3)) {
                this.f16458O0O0oO0O0o.putString("install_id", str3);
                z2 = true;
            }
            String strOptString4 = this.f16465oOOoooOOoo.optString("ssid", "");
            boolean z3 = (zM16653O0oo0O0oo05 && m16434OoO0OoO0(str4)) ? true : z2;
            o00O0o00O0 o00o0o00o0 = this.f16460O0Oo0O0Oo0.f16559Oo0OoOo0Oo;
            if (o00o0o00o0 != null) {
                o00o0o00o0.onRemoteIdGet(z3, string2, str5, strOptString3, str3, strOptString4, str4);
            }
            z = false;
        } catch (Throwable th) {
            z = false;
            this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.error(Collections.singletonList("DeviceManager"), "JSON handle failed", th, new Object[0]);
        }
        return ((zM16653O0oo0O0oo0 || (zM16653O0oo0O0oo03 && zM16653O0oo0O0oo04)) && zM16653O0oo0O0oo02) ? true : z;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public String m16416O0o00O0o00() {
        if (this.f16467oOooOoOooO) {
            return this.f16465oOOoooOOoo.optString("ab_sdk_version", "");
        }
        C6322oooooooo c6322oooooooo = this.f16466oOoOoOoO;
        return c6322oooooooo != null ? c6322oooooooo.f16917oOOoooOOoo.getString("ab_sdk_version", "") : "";
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void m16417O0o0OO0o0O(String str) {
        C6319oooOOoooOO c6319oooOOoooOO = this.f16459O0OOoO0OOo;
        if (c6319oooOOoooOO != null) {
            c6319oooOOoooOO.f16888O000oO000o.f16562OoO0OOoO0O.debug(c6319oooOOoooOO.f16890O0O0oO0O0o, "DeviceParamsProvider#clearDidAndIid clearKey=" + str + " sDeviceId=" + C6319oooOOoooOO.f16887O0OooO0Ooo, new Object[0]);
            if (!TextUtils.isEmpty(str)) {
                C6319oooOOoooOO.f16887O0OooO0Ooo = null;
                String strM16347oOooOoOooO = O0O0oO0O0o.m16347oOooOoOooO("clear_key_prefix", str);
                InitConfig initConfig = c6319oooOOoooOO.f16889O00ooO00oo.f16918oOoOoOoO;
                IKVStore iKVStoreM16578oOooooOooo = AbstractC6276oO0ooO0o.m16578oOooooOooo(initConfig, c6319oooOOoooOO.f16893oOooOoOooO, initConfig.getSpName());
                if (iKVStoreM16578oOooooOooo.getBoolean(strM16347oOooOoOooO, false)) {
                    c6319oooOOoooOO.f16888O000oO000o.f16562OoO0OOoO0O.debug(c6319oooOOoooOO.f16890O0O0oO0O0o, "clearKey:{} is already cleared", str);
                } else {
                    iKVStoreM16578oOooooOooo.putBoolean(strM16347oOooOoOooO, true);
                    if (iKVStoreM16578oOooooOooo.contains("device_id")) {
                        iKVStoreM16578oOooooOooo.remove("device_id");
                    }
                    if (iKVStoreM16578oOooooOooo.contains("install_id")) {
                        iKVStoreM16578oOooooOooo.remove("install_id");
                    }
                    c6319oooOOoooOO.f16894oOooooOooo.mo16379oOoOoOoO("device_id");
                    c6319oooOOoooOO.f16888O000oO000o.f16562OoO0OOoO0O.debug(c6319oooOOoooOO.f16890O0O0oO0O0o, "clearKey:{} installId and deviceId finish", str);
                }
            }
        }
        this.f16466oOoOoOoO.f16903O00ooO00oo.remove("device_token");
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m16418O0o0oO0o0o(JSONObject jSONObject) {
        this.f16465oOOoooOOoo = jSONObject;
        if (LogUtils.isDisabled()) {
            return;
        }
        LogUtils.sendJsonFetcher("set_header", new C6202oOooooOooo(jSONObject));
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public String m16419O0oO0O0oO0() {
        return this.f16466oOoOoOoO.f16918oOoOoOoO.getAid();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final Set m16420O0oOOO0oOO(String str) {
        String[] strArrSplit;
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(",")) != null && strArrSplit.length > 0) {
            for (String str2 : strArrSplit) {
                if (!TextUtils.isEmpty(str2)) {
                    hashSet.add(str2);
                }
            }
        }
        return hashSet;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m16421O0oOoO0oOo(JSONObject jSONObject) {
        if (m16414O0Oo0O0Oo0("custom", jSONObject)) {
            this.f16466oOoOoOoO.f16917oOOoooOOoo.putString("header_custom_info", jSONObject != null ? jSONObject.toString() : "");
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public String m16422O0oo0O0oo0() {
        return this.f16465oOOoooOOoo.optString("bd_did", "");
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final synchronized void m16423O0oooO0ooo(JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.warn("null abconfig", new Object[0]);
            } catch (Throwable th) {
                throw th;
            }
        }
        String strOptString = this.f16465oOOoooOOoo.optString("ab_sdk_version");
        if (!TextUtils.isEmpty(strOptString)) {
            Set setM16420O0oOOO0oOO = m16420O0oOOO0oOO(strOptString);
            HashSet hashSet = new HashSet();
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next instanceof String) {
                        String str = next;
                        if (!TextUtils.isEmpty(str)) {
                            try {
                                hashSet.add(jSONObject.getJSONObject(str).optString("vid"));
                            } catch (JSONException e) {
                                this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.error(Collections.singletonList("DeviceManager"), "JSON handle failed", e, new Object[0]);
                            }
                        }
                    }
                }
            }
            String strM16694O0OOoO0OOo = this.f16466oOoOoOoO.m16694O0OOoO0OOo();
            hashSet.addAll(m16420O0oOOO0oOO(strM16694O0OOoO0OOo));
            setM16420O0oOOO0oOO.retainAll(hashSet);
            String strM16448oOooooOooo = m16448oOooooOooo(setM16420O0oOOO0oOO);
            m16428Oo0OOOo0OO(strM16448oOooooOooo);
            if (!TextUtils.equals(strOptString, strM16448oOooooOooo)) {
                m16411O000oO000o(strM16448oOooooOooo, strM16694O0OOoO0OOo);
            }
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public void m16424O0ooO0oo(String str) {
        JSONObject jSONObjectM16425OOOoOOOo;
        if (TextUtils.isEmpty(str) || (jSONObjectM16425OOOoOOOo = m16425OOOoOOOo()) == null || !jSONObjectM16425OOOoOOOo.has(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        AbstractC6307ooO0OooO0O.m16643O0O0oO0O0o(jSONObject, jSONObjectM16425OOOoOOOo);
        jSONObject.remove(str);
        m16421O0oOoO0oOo(jSONObject);
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final JSONObject m16425OOOoOOOo() {
        if (this.f16467oOooOoOooO) {
            return this.f16465oOOoooOOoo.optJSONObject("custom");
        }
        C6322oooooooo c6322oooooooo = this.f16466oOoOoOoO;
        if (c6322oooooooo != null) {
            try {
                return new JSONObject(c6322oooooooo.f16917oOOoooOOoo.getString("header_custom_info", null));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final void m16426OOo0OOo0(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ab_sdk_version", str);
            this.f16460O0Oo0O0Oo0.onEventV3("abtest_exposure", jSONObject, 0);
        } catch (Throwable th) {
            this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.error(Collections.singletonList("DeviceManager"), "JSON handle failed", th, new Object[0]);
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public JSONObject m16427Oo00oOo00o() {
        if (this.f16467oOooOoOooO) {
            return this.f16465oOOoooOOoo;
        }
        return null;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public void m16428Oo0OOOo0OO(String str) {
        if (m16414O0Oo0O0Oo0("ab_sdk_version", str)) {
            this.f16466oOoOoOoO.f16917oOOoooOOoo.putString("ab_sdk_version", str);
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public String m16429Oo0OoOo0Oo() {
        return this.f16465oOOoooOOoo.optString("install_id", "");
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public synchronized void m16430Oo0o0Oo0o0(String str) {
        Set setM16420O0oOOO0oOO = m16420O0oOOO0oOO(this.f16466oOoOoOoO.m16694O0OOoO0OOo());
        String strM16694O0OOoO0OOo = this.f16466oOoOoOoO.m16694O0OOoO0OOo();
        Set setM16420O0oOOO0oOO2 = m16420O0oOOO0oOO(this.f16465oOOoooOOoo.optString("ab_sdk_version"));
        setM16420O0oOOO0oOO2.removeAll(setM16420O0oOOO0oOO);
        setM16420O0oOOO0oOO2.addAll(m16420O0oOOO0oOO(str));
        C6322oooooooo c6322oooooooo = this.f16466oOoOoOoO;
        c6322oooooooo.f16920oOooooOooo.f16562OoO0OOoO0O.debug(Collections.singletonList(ConfigManager.TAG), "setExternalAbVersion:{}", str);
        c6322oooooooo.f16917oOOoooOOoo.putString("external_ab_version", str);
        c6322oooooooo.f16905O0OOoO0OOo = null;
        m16428Oo0OOOo0OO(m16448oOooooOooo(setM16420O0oOOO0oOO2));
        if (!AbstractC6307ooO0OooO0O.m16655O0ooO0oo(strM16694O0OOoO0OOo, this.f16466oOoOoOoO.m16694O0OOoO0OOo())) {
            m16411O000oO000o(m16416O0o00O0o00(), this.f16466oOoOoOoO.m16694O0OOoO0OOo());
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public String m16431Oo0oOOo0oO() {
        return this.f16465oOOoooOOoo.optString("openudid", "");
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public boolean m16432OoO0OOoO0O(String str) {
        if (!m16414O0Oo0O0Oo0("user_unique_id", str)) {
            return false;
        }
        this.f16466oOoOoOoO.f16917oOOoooOOoo.putString("user_unique_id", AbstractC6307ooO0OooO0O.m16675oOoOoOoO(str));
        return true;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public int m16433OoO0oOoO0o() {
        if (m16410OOoOOOoO(this.f16465oOOoooOOoo)) {
            return this.f16458O0O0oO0O0o.getInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, 0) == this.f16465oOOoooOOoo.optInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, -1) ? 1 : 2;
        }
        return 0;
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public boolean m16434OoO0OoO0(String str) {
        if (!m16414O0Oo0O0Oo0("ssid", str)) {
            return false;
        }
        this.f16458O0O0oO0O0o.putString(this.f16466oOoOoOoO.m16696O0OooO0Ooo(), str);
        return true;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public String m16435OoOO0OoOO0() {
        if (this.f16467oOooOoOooO) {
            return this.f16465oOOoooOOoo.optString("ssid", "");
        }
        C6322oooooooo c6322oooooooo = this.f16466oOoOoOoO;
        return c6322oooooooo != null ? c6322oooooooo.f16903O00ooO00oo.getString(c6322oooooooo.m16696O0OooO0Ooo(), "") : "";
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public String m16436OoOoOOoOoO() {
        return this.f16465oOOoooOOoo.optString("udid", "");
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public String m16437OoOooOoOoo() {
        if (this.f16467oOooOoOooO) {
            return this.f16465oOOoooOOoo.optString("user_unique_id", "");
        }
        C6322oooooooo c6322oooooooo = this.f16466oOoOoOoO;
        return c6322oooooooo != null ? c6322oooooooo.m16697O0o00O0o00() : "";
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public void m16438OoOoOoOo(String str) {
        if (m16414O0Oo0O0Oo0("user_unique_id_type", str)) {
            this.f16466oOoOoOoO.f16917oOOoooOOoo.putString("user_unique_id_type", str);
        }
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public String m16439Ooo00Ooo00() {
        return this.f16465oOOoooOOoo.optString("user_unique_id_type", this.f16466oOoOoOoO.m16698O0o0OO0o0O());
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public int m16440Ooo0OOoo0O() {
        int iOptInt = this.f16467oOooOoOooO ? this.f16465oOOoooOOoo.optInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, -1) : AbstractC6218OOoOOOoO.m16484oOooOoOooO(this.f16468oOooooOooo);
        for (int i = 0; i < 3 && iOptInt == -1; i++) {
            iOptInt = this.f16467oOooOoOooO ? this.f16465oOOoooOOoo.optInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, -1) : AbstractC6218OOoOOOoO.m16484oOooOoOooO(this.f16468oOooooOooo);
        }
        return iOptInt;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public String m16441Ooo0oOoo0o() {
        String strOptString = this.f16467oOooOoOooO ? this.f16465oOOoooOOoo.optString("app_version") : AbstractC6218OOoOOOoO.m16482oOOoooOOoo(this.f16468oOooooOooo);
        for (int i = 0; i < 3 && TextUtils.isEmpty(strOptString); i++) {
            strOptString = this.f16467oOooOoOooO ? this.f16465oOOoooOOoo.optString("app_version") : AbstractC6218OOoOOOoO.m16482oOOoooOOoo(this.f16468oOooooOooo);
        }
        return strOptString;
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public boolean m16442OooOoOooOo() {
        return m16410OOoOOOoO(this.f16465oOOoooOOoo);
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public boolean m16443Oooo0Oooo0() {
        o00O0o00O0 o00o0o00o0;
        this.f16457O00ooO00oo.add(new C6291oOoo0oOoo0(this.f16460O0Oo0O0Oo0, this.f16466oOoOoOoO));
        this.f16457O00ooO00oo.add(new C6316ooo0oooo0o(this.f16460O0Oo0O0Oo0, this.f16468oOooooOooo, this.f16466oOoOoOoO));
        this.f16457O00ooO00oo.add(new C6208OOOoOOOo(this.f16460O0Oo0O0Oo0, this.f16468oOooooOooo));
        this.f16457O00ooO00oo.add(new C6189O0OooO0Ooo(this.f16468oOooooOooo));
        Set set = this.f16457O00ooO00oo;
        if (this.f16460O0Oo0O0Oo0.getInitConfig() != null) {
            this.f16460O0Oo0O0Oo0.getInitConfig().getSensitiveInfoProvider();
        }
        set.add(new C6238OooooOoooo());
        this.f16457O00ooO00oo.add(new C6196O0oo0O0oo0(this.f16468oOooooOooo));
        this.f16457O00ooO00oo.add(new C6226Oo0oOOo0oO(this.f16460O0Oo0O0Oo0, this.f16468oOooooOooo, this.f16466oOoOoOoO));
        this.f16457O00ooO00oo.add(new C6230OoOooOoOoo());
        this.f16457O00ooO00oo.add(new C6244o00Oo00O(this.f16468oOooooOooo, this.f16466oOoOoOoO, this));
        this.f16457O00ooO00oo.add(new C6246o00ooo00oo(this.f16460O0Oo0O0Oo0, this.f16468oOooooOooo));
        this.f16457O00ooO00oo.add(new C6249o0OO0o0OO0(this.f16466oOoOoOoO, this.f16468oOooooOooo));
        this.f16457O00ooO00oo.add(new C6201O0ooO0oo(this.f16468oOooooOooo, this.f16466oOoOoOoO, this));
        this.f16457O00ooO00oo.add(new C6312ooOo0ooOo0(this.f16466oOoOoOoO));
        this.f16457O00ooO00oo.add(new C6270oO0O0oO0O0(this.f16468oOooooOooo));
        this.f16457O00ooO00oo.add(new C6299oo0OOoo0OO(this.f16460O0Oo0O0Oo0));
        this.f16457O00ooO00oo.add(new C6290oOoOoOoO(this.f16468oOooooOooo, this.f16466oOoOoOoO));
        this.f16457O00ooO00oo.add(new C6221Oo00oOo00o(this.f16468oOooooOooo, this.f16466oOoOoOoO));
        JSONObject jSONObject = this.f16465oOOoooOOoo;
        JSONObject jSONObject2 = new JSONObject();
        AbstractC6307ooO0OooO0O.m16643O0O0oO0O0o(jSONObject2, jSONObject);
        boolean z = true;
        int i = 0;
        int i2 = 0;
        for (AbstractC6282oOOOooOOOo abstractC6282oOOOooOOOo : this.f16457O00ooO00oo) {
            if (this.f16466oOoOoOoO.f16918oOoOoOoO.getLoaderFilters().contains(abstractC6282oOOOooOOOo.mo16365oOooOoOooO())) {
                IAppLogLogger iAppLogLogger = this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O;
                StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("Filter ");
                sbM16348oOooooOooo.append(abstractC6282oOOOooOOOo.mo16365oOooOoOooO());
                sbM16348oOooooOooo.append(" Loader");
                iAppLogLogger.debug(sbM16348oOooooOooo.toString(), new Object[0]);
            } else {
                if (!abstractC6282oOOOooOOOo.f16773oOooOoOooO || abstractC6282oOOOooOOOo.f16772oOoOoOoO || (!this.f16466oOoOoOoO.m16700O0oO0O0oO0() && abstractC6282oOOOooOOOo.f16771oOOoooOOoo)) {
                    try {
                        abstractC6282oOOOooOOOo.f16773oOooOoOooO = abstractC6282oOOOooOOOo.mo16366oOooooOooo(jSONObject2);
                    } catch (SecurityException e) {
                        if (!abstractC6282oOOOooOOOo.f16774oOooooOooo) {
                            i++;
                            IAppLogLogger iAppLogLogger2 = this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O;
                            List<String> listSingletonList = Collections.singletonList("DeviceManager");
                            StringBuilder sbM16348oOooooOooo2 = O0O0oO0O0o.m16348oOooooOooo("loadHeader mCountPermission: ");
                            sbM16348oOooooOooo2.append(this.f16461O0OooO0Ooo);
                            iAppLogLogger2.warn(listSingletonList, sbM16348oOooooOooo2.toString(), e);
                            if (!abstractC6282oOOOooOOOo.f16773oOooOoOooO && this.f16461O0OooO0Ooo > 10) {
                                abstractC6282oOOOooOOOo.f16773oOooOoOooO = true;
                            }
                        }
                    } catch (JSONException e2) {
                        this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.error("loader load error", e2, new Object[0]);
                    }
                    if (!abstractC6282oOOOooOOOo.f16773oOooOoOooO && !abstractC6282oOOOooOOOo.f16774oOooooOooo) {
                        i2++;
                    }
                }
                this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.debug(Collections.singletonList("DeviceManager"), "Loader:{} is ready:{}", abstractC6282oOOOooOOOo.mo16365oOooOoOooO(), Boolean.valueOf(abstractC6282oOOOooOOOo.f16773oOooOoOooO));
                z &= abstractC6282oOOOooOOOo.f16773oOooOoOooO || abstractC6282oOOOooOOOo.f16774oOooooOooo;
            }
        }
        if (z) {
            for (String str : f16455O0oO0O0oO0) {
                boolean zIsEmpty = TextUtils.isEmpty(jSONObject2.optString(str));
                z &= !zIsEmpty;
                if (zIsEmpty) {
                    this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.warn(Collections.singletonList("DeviceManager"), "Key " + str + " is empty!", new Object[0]);
                }
            }
        }
        synchronized (this) {
            try {
                JSONObject jSONObject3 = this.f16465oOOoooOOoo;
                for (String str2 : this.f16462O0o00O0o00) {
                    this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.debug("Loader newHeader remove " + str2, new Object[0]);
                    jSONObject2.remove(str2);
                }
                m16418O0o0oO0o0o(jSONObject2);
                Iterator<String> itKeys = jSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    m16414O0Oo0O0Oo0(next, jSONObject3.opt(next));
                }
                this.f16467oOooOoOooO = z;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.debug(Collections.singletonList("DeviceManager"), "Loader header ready:{}, permission count:{}, header:{}", Boolean.valueOf(this.f16467oOooOoOooO), Integer.valueOf(this.f16461O0OooO0Ooo), this.f16465oOOoooOOoo);
        if (i > 0 && i == i2) {
            this.f16461O0OooO0Ooo++;
            if (m16433OoO0oOoO0o() != 0) {
                this.f16461O0OooO0Ooo += 10;
            }
        }
        if (this.f16467oOooOoOooO && (o00o0o00o0 = this.f16460O0Oo0O0Oo0.f16559Oo0OoOo0Oo) != null) {
            o00o0o00o0.onIdLoaded(m16422O0oo0O0oo0(), m16429Oo0OoOo0Oo(), m16435OoOO0OoOO0());
        }
        if (!LogUtils.isDisabled() && AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(m16435OoOO0OoOO0())) {
            LogUtils.sendJsonFetcher("local_did_load", new oOooOoOooO());
        }
        return this.f16467oOooOoOooO;
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public boolean m16444OoooOooo() {
        return !this.f16463O0o0OO0o0O;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final synchronized void m16445oOOoooOOoo(String str) {
        String strOptString = this.f16465oOOoooOOoo.optString("ab_sdk_version");
        if (!TextUtils.isEmpty(strOptString)) {
            for (String str2 : strOptString.split(",")) {
                if (!TextUtils.isEmpty(str2) && str2.equals(str)) {
                    this.f16460O0Oo0O0Oo0.f16562OoO0OOoO0O.debug(Collections.singletonList("DeviceManager"), O0O0oO0O0o.m16347oOooOoOooO("addExposedVid ready added: ", strOptString), new Object[0]);
                    return;
                }
            }
            str = strOptString + "," + str;
        }
        m16428Oo0OOOo0OO(str);
        m16411O000oO000o(str, this.f16466oOoOoOoO.m16694O0OOoO0OOo());
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m16446oOoOoOoO() {
        m16428Oo0OOOo0OO(null);
        m16430Oo0o0Oo0o0("");
        m16413O0O0oO0O0o(null);
        this.f16464O0o0oO0o0o.clear();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Object m16447oOooOoOooO(String str, Object obj, Class cls) {
        return this.f16460O0Oo0O0Oo0.f16544O0OooO0Ooo.m16682oOooOoOooO(this.f16465oOOoooOOoo, str, obj, cls);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String m16448oOooooOooo(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            if (it.hasNext()) {
                sb.append(",");
            }
        }
        return sb.toString();
    }
}
