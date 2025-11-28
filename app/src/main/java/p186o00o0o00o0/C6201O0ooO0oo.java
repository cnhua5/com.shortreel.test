package p186o00o0o00o0;

import android.content.Context;
import com.bytedance.applog.util.HardwareUtils;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.O0ooȷO0ooऑȷ */
/* loaded from: classes3.dex */
public class C6201O0ooO0oo extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š */
    public final Context f16450O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final OO00OOO00O f16451O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final C6322oooooooo f16452O0O0oO0O0o;

    public C6201O0ooO0oo(Context context, C6322oooooooo c6322oooooooo, OO00OOO00O oo00ooo00o) {
        super(false, false);
        this.f16450O000oO000o = context;
        this.f16451O00ooO00oo = oo00ooo00o;
        this.f16452O0O0oO0O0o = c6322oooooooo;
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "DeviceParams";
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) {
        if (this.f16452O0O0oO0O0o.m16703O0oo0O0oo0()) {
            String operatorName = HardwareUtils.getOperatorName(this.f16450O000oO000o);
            if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(operatorName)) {
                OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "carrier", operatorName);
            }
        }
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "clientudid", this.f16451O00ooO00oo.f16459O0OOoO0OOo.m16689oOooOoOooO());
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "openudid", this.f16451O00ooO00oo.f16459O0OOoO0OOo.m16686O0O0oO0O0o());
        return true;
    }
}
