package p186o00o0o00o0;

import android.content.Context;
import com.bytedance.applog.util.HardwareUtils;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.o0OO0ƴo0OO0आƴ */
/* loaded from: classes3.dex */
public class C6249o0OO0o0OO0 extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š */
    public final Context f16697O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final C6322oooooooo f16698O00ooO00oo;

    public C6249o0OO0o0OO0(C6322oooooooo c6322oooooooo, Context context) {
        super(true, false);
        this.f16697O000oO000o = context;
        this.f16698O00ooO00oo = c6322oooooooo;
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "SimCountry";
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) {
        if (!this.f16698O00ooO00oo.m16703O0oo0O0oo0()) {
            return true;
        }
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "sim_region", HardwareUtils.getSimCountryIso(this.f16697O000oO000o));
        return true;
    }
}
