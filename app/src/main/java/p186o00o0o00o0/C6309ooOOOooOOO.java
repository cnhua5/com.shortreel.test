package p186o00o0o00o0;

import android.text.TextUtils;
import com.bytedance.applog.log.EventBus;
import com.thinkup.expressad.foundation.o0.on;
import com.thinkup.expressad.videocommon.oo.m;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.ooOOOȁooOOOԚȁ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6309ooOOOooOOO implements EventBus.DataFetcher {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final /* synthetic */ byte f16858O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final /* synthetic */ long f16859O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final /* synthetic */ C6302oo0o0oo0o0 f16860O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f16861oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final /* synthetic */ String f16862oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final /* synthetic */ HttpURLConnection f16863oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final /* synthetic */ String f16864oOooooOooo;

    public C6309ooOOOooOOO(C6302oo0o0oo0o0 c6302oo0o0oo0o0, HttpURLConnection httpURLConnection, String str, String str2, JSONObject jSONObject, byte b, long j) {
        this.f16860O0O0oO0O0o = c6302oo0o0oo0o0;
        this.f16863oOooOoOooO = httpURLConnection;
        this.f16864oOooooOooo = str;
        this.f16862oOoOoOoO = str2;
        this.f16861oOOoooOOoo = jSONObject;
        this.f16858O000oO000o = b;
        this.f16859O00ooO00oo = j;
    }

    @Override // com.bytedance.applog.log.EventBus.DataFetcher
    public Object fetch() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            Map<String, List<String>> requestProperties = this.f16863oOooOoOooO.getRequestProperties();
            if (!requestProperties.isEmpty()) {
                for (Map.Entry<String, List<String>> entry : requestProperties.entrySet()) {
                    jSONObject2.put(entry.getKey(), TextUtils.join(",", entry.getValue()));
                }
            }
            jSONObject.put(m.ooo, this.f16860O0O0oO0O0o.f16844oOooooOooo.f16547O0o0oO0o0o);
            jSONObject.put("nid", this.f16864oOooooOooo);
            jSONObject.put("url", this.f16862oOoOoOoO);
            jSONObject.put("data", this.f16861oOOoooOOoo);
            jSONObject.put(on.mm, jSONObject2);
            jSONObject.put("method", (int) this.f16858O000oO000o);
            jSONObject.put("time", this.f16859O00ooO00oo);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
