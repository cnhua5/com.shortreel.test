package p186o00o0o00o0;

import com.bytedance.applog.log.EventBus;
import com.thinkup.expressad.videocommon.oo.m;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.O0oȥO0oࡐȥ */
/* loaded from: classes3.dex */
public class O0oO0o implements EventBus.DataFetcher {

    /* renamed from: oOooOęoOooOၑę */
    public final /* synthetic */ JSONObject f16453oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final /* synthetic */ C6322oooooooo f16454oOooooOooo;

    public O0oO0o(C6322oooooooo c6322oooooooo, JSONObject jSONObject) {
        this.f16454oOooooOooo = c6322oooooooo;
        this.f16453oOooOoOooO = jSONObject;
    }

    @Override // com.bytedance.applog.log.EventBus.DataFetcher
    public Object fetch() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        AbstractC6307ooO0OooO0O.m16667OoOO0OoOO0(this.f16453oOooOoOooO, jSONObject2);
        try {
            jSONObject.put(m.ooo, this.f16454oOooooOooo.f16920oOooooOooo.f16547O0o0oO0o0o);
            jSONObject.put(com.thinkup.expressad.foundation.on.on.o.m.nno, jSONObject2);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
