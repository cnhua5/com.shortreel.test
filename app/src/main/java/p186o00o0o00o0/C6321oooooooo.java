package p186o00o0o00o0;

import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.bdtracker.C2762oOooOoOooO;
import org.json.JSONObject;
import p186o00o0o00o0.O0OOoO0OOo;

/* renamed from: o00o0Ʃo00o0శƩ.ooooȏoooo࣢ȏ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6321oooooooo implements O0OOoO0OOo.O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final /* synthetic */ o0000o0000 f16901oOooOoOooO;

    public C6321oooooooo(o0000o0000 o0000o0000Var) {
        this.f16901oOooOoOooO = o0000o0000Var;
    }

    @Override // p186o00o0o00o0.O0OOoO0OOo.O00ooO00oo
    public OO0OOO0O a() {
        o0000o0000 o0000o0000Var = (o0000o0000) this.f16901oOooOoOooO.clone();
        JSONObject jSONObjectOptJSONObject = o0000o0000Var.m16457O0oooO0ooo().optJSONObject("params");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        try {
            jSONObjectOptJSONObject.put("$page_duration", o0000o0000Var.f16653OOoOOOoO);
        } catch (Throwable th) {
            LoggerImpl.global().error("[Navigator] JSON handle failed", th, new Object[0]);
        }
        C2762oOooOoOooO c2762oOooOoOooO = new C2762oOooOoOooO("$bav2b_page_leave");
        c2762oOooOoOooO.m16452O00ooO00oo(0L);
        c2762oOooOoOooO.f16489O0ooO0oo = jSONObjectOptJSONObject;
        return c2762oOooOoOooO;
    }
}
