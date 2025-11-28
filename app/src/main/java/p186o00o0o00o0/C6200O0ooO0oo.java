package p186o00o0o00o0;

import android.text.TextUtils;
import com.bytedance.bdtracker.t2;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.O0ooŵO0ooॷŵ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6200O0ooO0oo implements t2 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Throwable f16449oOooOoOooO;

    public C6200O0ooO0oo(Throwable th) {
        this.f16449oOooOoOooO = th;
    }

    @Override // com.bytedance.bdtracker.t2
    public void a(JSONObject jSONObject) throws JSONException {
        StringWriter stringWriter = new StringWriter();
        this.f16449oOooOoOooO.printStackTrace(new PrintWriter(stringWriter));
        String message = this.f16449oOooOoOooO.getMessage();
        if (message == null) {
            message = "unknown";
        }
        jSONObject.put("err_underlying_code", message);
        jSONObject.put("err_message", stringWriter.toString());
    }

    @Override // com.bytedance.bdtracker.t2
    public String b() {
        return "sdk_exception";
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public int c() {
        return 7;
    }

    @Override // com.bytedance.bdtracker.t2
    public JSONObject d() {
        return t2.oOooOoOooO.m6978oOooOoOooO(this);
    }

    @Override // com.bytedance.bdtracker.t2
    public String e() {
        return "data_statistics";
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public List f() {
        return AbstractC6307ooO0OooO0O.m16668OoOoOOoOoO();
    }

    @Override // com.bytedance.bdtracker.t2
    public Object g() {
        return 1;
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public List a() {
        return TextUtils.isEmpty(this.f16449oOooOoOooO.getMessage()) ? AbstractC6307ooO0OooO0O.m16674oOOoooOOoo() : CollectionsKt.listOf((Object[]) new String[]{"metrics_category", "metrics_name", "err_underlying_code"});
    }
}
