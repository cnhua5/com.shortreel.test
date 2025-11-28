package p186o00o0o00o0;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.applog.log.LoggerImpl;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oO0O0ǊoO0O0ѰǊ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6270oO0O0oO0O0 extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Context f16743O000oO000o;

    public C6270oO0O0oO0O0(Context context) {
        super(true, false);
        this.f16743O000oO000o = context;
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "AppKey";
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) {
        try {
            Bundle bundle = this.f16743O000oO000o.getPackageManager().getApplicationInfo(this.f16743O000oO000o.getPackageName(), 128).metaData;
            if (bundle == null || TextUtils.isEmpty("")) {
                return true;
            }
            jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_APPKEY, bundle.getString(""));
            return true;
        } catch (Throwable th) {
            LoggerImpl.global().error("Load app key failed.", th, new Object[0]);
            return true;
        }
    }
}
