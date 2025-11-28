package p186o00o0o00o0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.o00ooƬo00ooญƬ */
/* loaded from: classes3.dex */
public class C6246o00ooo00oo extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š */
    public final Context f16691O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final C6210OOo0OOo0 f16692O00ooO00oo;

    public C6246o00ooo00oo(C6210OOo0OOo0 c6210OOo0OOo0, Context context) {
        super(true, false);
        this.f16692O00ooO00oo = c6210OOo0OOo0;
        this.f16691O000oO000o = context;
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "SigHash";
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) throws JSONException, NoSuchAlgorithmException {
        PackageInfo packageInfoM16485oOooooOooo;
        Signature[] signatureArr;
        Signature signature;
        String strM16351oOooooOooo = null;
        try {
            Context context = this.f16691O000oO000o;
            packageInfoM16485oOooooOooo = AbstractC6218OOoOOOoO.m16485oOooooOooo(context, context.getPackageName(), 64);
        } catch (Throwable th) {
            this.f16692O00ooO00oo.f16562OoO0OOoO0O.error("Get package info failed", th, new Object[0]);
            packageInfoM16485oOooooOooo = null;
        }
        if (packageInfoM16485oOooooOooo != null && (signatureArr = packageInfoM16485oOooooOooo.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
            strM16351oOooooOooo = AbstractC6186O0O0oO0O0o.m16351oOooooOooo(signature.toByteArray());
        }
        if (strM16351oOooooOooo == null) {
            return true;
        }
        jSONObject.put("sig_hash", strM16351oOooooOooo);
        return true;
    }
}
