package p186o00o0o00o0;

import android.content.Context;
import com.adjust.sdk.Constants;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.O0OooūO0Oooېū */
/* loaded from: classes3.dex */
public class C6189O0OooO0Ooo extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š */
    public final Context f16416O000oO000o;

    public C6189O0OooO0Ooo(Context context) {
        super(true, true);
        this.f16416O000oO000o = context;
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "Locale";
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) throws JSONException {
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "language", this.f16416O000oO000o.getResources().getConfiguration().locale.getLanguage());
        int rawOffset = TimeZone.getDefault().getRawOffset() / Constants.ONE_HOUR;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            rawOffset = 12;
        }
        jSONObject.put("timezone", rawOffset);
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "region", Locale.getDefault().getCountry());
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "tz_name", timeZone.getID());
        jSONObject.put("tz_offset", timeZone.getOffset(System.currentTimeMillis()) / 1000);
        return true;
    }
}
