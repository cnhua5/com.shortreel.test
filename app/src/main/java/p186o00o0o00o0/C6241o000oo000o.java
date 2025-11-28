package p186o00o0o00o0;

import com.bytedance.applog.Level;
import com.bytedance.applog.log.EventBus;
import com.bytedance.bdtracker.C2763oOooooOooo;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.thinkup.expressad.videocommon.oo.m;
import com.unity3d.services.UnityAdsConstants;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.o000oƣo000o০ƣ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6241o000oo000o extends AbstractC6194O0oOOO0oOO {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final long[] f16666O0O0oO0O0o = {60000, 60000, 60000, UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, 180000, 180000, 360000, 360000, 540000, 540000};

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final long[] f16667O0OOoO0OOo = {180000, 180000, 360000, 360000, 540000, 540000, 720000, 720000};

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final long[] f16668O0Oo0O0Oo0 = {2000, 10000, 10000, 20000, 20000, 60000, 60000, UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, 180000, 180000, 360000, 360000, 540000, 540000};

    /* renamed from: o00o0Ʃo00o0శƩ.o000oƣo000o০ƣ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements EventBus.DataFetcher {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ String f16669O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final /* synthetic */ String f16670O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ String f16672oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final /* synthetic */ String f16673oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ String f16674oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ String f16675oOooooOooo;

        public oOooOoOooO(String str, String str2, String str3, String str4, String str5, String str6) {
            this.f16674oOooOoOooO = str;
            this.f16675oOooooOooo = str2;
            this.f16673oOoOoOoO = str3;
            this.f16672oOOoooOOoo = str4;
            this.f16669O000oO000o = str5;
            this.f16670O00ooO00oo = str6;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(m.ooo, C6241o000oo000o.this.f16428O00ooO00oo.f16547O0o0oO0o0o);
                jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, this.f16674oOooOoOooO);
                jSONObject.put("installId", this.f16675oOooooOooo);
                jSONObject.put("ssid", this.f16673oOoOoOoO);
                jSONObject.put("bdDid", this.f16672oOOoooOOoo);
                jSONObject.put("uuid", this.f16669O000oO000o);
                jSONObject.put("uuidType", this.f16670O00ooO00oo);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public C6241o000oo000o(C2763oOooooOooo c2763oOooooOooo) {
        super(c2763oOooooOooo, c2763oOooooOooo.f8297O0o0OO0o0O.f16465oOOoooOOoo.optLong("register_time", 0L));
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: O000oŠO000o͗Š */
    public long[] mo16360O000oO000o() {
        int iM16433OoO0oOoO0o = this.f16427O000oO000o.f8297O0o0OO0o0O.m16433OoO0oOoO0o();
        if (iM16433OoO0oOoO0o == 0) {
            return f16668O0Oo0O0Oo0;
        }
        if (iM16433OoO0oOoO0o == 1) {
            return f16667O0OOoO0OOo;
        }
        if (iM16433OoO0oOoO0o == 2) {
            return f16666O0O0oO0O0o;
        }
        this.f16427O000oO000o.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(1, "Unknown register state", new Object[0]);
        return f16667O0OOoO0OOo;
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: O00ooťO00ooӂť */
    public boolean mo16361O00ooO00oo() {
        return true;
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public long mo16362O0O0oO0O0o() {
        if (this.f16427O000oO000o.f8302O0oo0O0oo0.f8270O0OooO0Ooo) {
            return com.thinkup.expressad.om.o.m.oo0m;
        }
        return 43200000L;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0142  */
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean m16512O0OOoO0OOo(org.json.JSONObject r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.C6241o000oo000o.m16512O0OOoO0OOo(org.json.JSONObject):boolean");
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public JSONObject m16513O0Oo0O0Oo0(JSONObject jSONObject) {
        this.f16427O000oO000o.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug(1, "Start to invokeRegister", new Object[0]);
        try {
            if (jSONObject.opt("oaid") instanceof String) {
                jSONObject.remove("oaid");
                OO00OOO00O oo00ooo00o = this.f16427O000oO000o.f8297O0o0OO0o0O;
                if (oo00ooo00o != null && oo00ooo00o.m16427Oo00oOo00o() != null) {
                    Object objOpt = this.f16427O000oO000o.f8297O0o0OO0o0O.m16427Oo00oOo00o().opt("oaid");
                    if (objOpt instanceof JSONObject) {
                        jSONObject.put("oaid", objOpt);
                    }
                }
            }
            JSONObject jSONObjectM16626O0oO0O0oO0 = C6302oo0o0oo0o0.m16626O0oO0O0oO0(jSONObject);
            return this.f16428O00ooO00oo.f16545O0o00O0o00.m16629O0O0oO0O0o(this.f16428O00ooO00oo.f16544O0OooO0Ooo.m16683oOooooOooo(jSONObject, this.f16427O000oO000o.m6964O0oooO0ooo().getRegisterUri(), true, Level.L1), jSONObjectM16626O0oO0O0oO0);
        } catch (Throwable th) {
            this.f16427O000oO000o.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(1, "Request to register server failed.", th, new Object[0]);
            return null;
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public JSONObject m16514O0OooO0Ooo(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectM16626O0oO0O0oO0 = C6302oo0o0oo0o0.m16626O0oO0O0oO0(jSONObject);
            return this.f16428O00ooO00oo.f16545O0o00O0o00.m16634O0o0oO0o0o(this.f16427O000oO000o.m6964O0oooO0ooo().getReportOaidUri(), jSONObjectM16626O0oO0O0oO0);
        } catch (Throwable th) {
            this.f16427O000oO000o.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(1, "Report oaid failed.", th, new Object[0]);
            return null;
        }
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: oOOooşoOOooವş */
    public String mo16363oOOoooOOoo() {
        return "register";
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean mo16364oOoOoOoO() {
        JSONObject jSONObject = new JSONObject();
        AbstractC6307ooO0OooO0O.m16643O0O0oO0O0o(jSONObject, this.f16427O000oO000o.f8297O0o0OO0o0O.m16427Oo00oOo00o());
        return m16512O0OOoO0OOo(jSONObject);
    }
}
