package p186o00o0o00o0;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.log.LoggerImpl;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oOoOŞoOoO๓Ş */
/* loaded from: classes3.dex */
public class C6290oOoOoOoO extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š */
    public final Context f16803O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final C6322oooooooo f16804O00ooO00oo;

    public C6290oOoOoOoO(Context context, C6322oooooooo c6322oooooooo) {
        super(false, false);
        this.f16803O000oO000o = context;
        this.f16804O00ooO00oo = c6322oooooooo;
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "Gaid";
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) {
        if (!this.f16804O00ooO00oo.f16918oOoOoOoO.isGaidEnabled()) {
            return true;
        }
        String googleAid = this.f16804O00ooO00oo.f16918oOoOoOoO.getGoogleAid();
        if (TextUtils.isEmpty(googleAid)) {
            try {
                googleAid = AbstractC6225Oo0o0Oo0o0.m16497oOooOoOooO(this.f16803O000oO000o, this.f16804O00ooO00oo);
            } catch (InterruptedException | ExecutionException | Exception unused) {
            } catch (TimeoutException e) {
                LoggerImpl.global().error("Query Gaid Timeout", e, new Object[0]);
            }
        }
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "google_aid", googleAid);
        return true;
    }
}
