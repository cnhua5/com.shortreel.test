package p186o00o0o00o0;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.ooOo0ǾooOo0পǾ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6312ooOo0ooOo0 extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final C6322oooooooo f16866O000oO000o;

    public C6312ooOo0ooOo0(C6322oooooooo c6322oooooooo) {
        super(true, false);
        this.f16866O000oO000o = c6322oooooooo;
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "Cdid";
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) throws JSONException {
        String strM16571oOooOoOooO = AbstractC6271oO0OOoO0OO.m16571oOooOoOooO(this.f16866O000oO000o.f16903O00ooO00oo);
        if (TextUtils.isEmpty(strM16571oOooOoOooO)) {
            return false;
        }
        jSONObject.put("cdid", strM16571oOooOoOooO);
        return true;
    }
}
