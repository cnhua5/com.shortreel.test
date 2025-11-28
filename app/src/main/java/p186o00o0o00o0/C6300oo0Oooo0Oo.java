package p186o00o0o00o0;

import android.text.TextUtils;
import com.bytedance.bdtracker.t2;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oo0Ooǵoo0Ooũǵ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6300oo0Oooo0Oo implements InterfaceC6228OoO0OoO0 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public long f16837oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long f16838oOooOoOooO = 1;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String f16839oOooooOooo;

    public C6300oo0Oooo0Oo(String str, long j) {
        this.f16839oOooooOooo = str;
        this.f16837oOoOoOoO = j;
    }

    @Override // com.bytedance.bdtracker.t2
    public void a(JSONObject jSONObject) throws JSONException {
        jSONObject.put("api_name", this.f16839oOooooOooo);
        jSONObject.put("api_time", this.f16837oOoOoOoO);
    }

    @Override // com.bytedance.bdtracker.t2
    public String b() {
        return "api_usage";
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
        return "sdk_usage";
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public List f() {
        return AbstractC6307ooO0OooO0O.m16668OoOoOOoOoO();
    }

    @Override // com.bytedance.bdtracker.t2
    public Object g() {
        return Long.valueOf(m16623oOooOoOooO());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public long m16623oOooOoOooO() {
        return this.f16838oOooOoOooO;
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public List a() {
        return TextUtils.isEmpty(this.f16839oOooooOooo) ? AbstractC6307ooO0OooO0O.m16674oOOoooOOoo() : CollectionsKt.listOf((Object[]) new String[]{"metrics_category", "metrics_name", "api_name"});
    }
}
