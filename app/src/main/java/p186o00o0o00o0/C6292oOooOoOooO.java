package p186o00o0o00o0;

import com.bytedance.bdtracker.C2763oOooooOooo;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oOooOęoOooOၑę */
/* loaded from: classes3.dex */
public class C6292oOooOoOooO extends AbstractC6194O0oOOO0oOO {

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public long f16807O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public JSONObject f16808O0OOoO0OOo;

    public C6292oOooOoOooO(C2763oOooooOooo c2763oOooooOooo) {
        super(c2763oOooooOooo);
        this.f16807O0O0oO0O0o = 0L;
        this.f16808O0OOoO0OOo = null;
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
        long j = this.f16427O000oO000o.f8293O0OOoO0OOo.f16903O00ooO00oo.getLong("abtest_fetch_interval", 0L);
        return j < TTAdConstant.AD_MAX_EVENT_TIME ? TTAdConstant.AD_MAX_EVENT_TIME : j;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00d4 A[Catch: all -> 0x002a, TryCatch #2 {, blocks: (B:53:0x0001, B:55:0x000e, B:57:0x0014, B:59:0x001c, B:66:0x002d, B:72:0x005d, B:74:0x0097, B:76:0x00aa, B:78:0x00ba, B:84:0x00d4, B:86:0x00f9, B:80:0x00c2, B:89:0x00fe, B:90:0x0100, B:71:0x0052, B:73:0x0093, B:68:0x0038), top: B:99:0x0001, inners: #0, #1 }] */
    /* renamed from: O0OOoŨO0OOoચŨ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized org.json.JSONObject m16606O0OOoO0OOo(int r14) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.C6292oOooOoOooO.m16606O0OOoO0OOo(int):org.json.JSONObject");
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: oOOooşoOOooವş */
    public String mo16363oOOoooOOoo() {
        return "AbConfigure";
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean mo16364oOoOoOoO() {
        try {
            return m16606O0OOoO0OOo(60000) != null;
        } catch (Throwable th) {
            this.f16428O00ooO00oo.f16562OoO0OOoO0O.error(2, "Do fetch config failed", th, new Object[0]);
            return false;
        }
    }
}
