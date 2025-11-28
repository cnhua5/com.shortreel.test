package p186o00o0o00o0;

import com.bytedance.bdtracker.t2;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.OOo0ɂOOo0८ɂ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6213OOo0OOo0 implements t2 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f16583oOoOoOoO = 1;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String f16584oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long f16585oOooooOooo;

    @Override // com.bytedance.bdtracker.t2
    public void a(JSONObject jSONObject) throws JSONException {
        jSONObject.put("api_name", this.f16584oOooOoOooO);
        jSONObject.put("api_time", this.f16585oOooooOooo);
    }

    @Override // com.bytedance.bdtracker.t2
    public String b() {
        return "api_call";
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public int c() {
        return 7;
    }

    @Override // com.bytedance.bdtracker.t2
    public JSONObject d() {
        return t2.oOooOoOooO.m6978oOooOoOooO(this);
    }

    @Override // com.bytedance.bdtracker.t2
    public String e() {
        return "data_statistics";
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public List f() {
        return AbstractC6307ooO0OooO0O.m16668OoOoOOoOoO();
    }

    @Override // com.bytedance.bdtracker.t2
    public Object g() {
        return Integer.valueOf(this.f16583oOoOoOoO);
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public List a() {
        return AbstractC6307ooO0OooO0O.m16674oOOoooOOoo();
    }
}
