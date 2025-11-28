package p186o00o0o00o0;

import com.bytedance.bdtracker.t2;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O0o00O0o00 implements t2 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public long f16417O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String f16418oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String f16419oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f16420oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Integer f16421oOooooOooo;

    @Override // com.bytedance.bdtracker.t2
    public void a(JSONObject jSONObject) throws JSONException {
        if (this.f16419oOoOoOoO != null) {
            jSONObject.put("err_code", 2003);
            jSONObject.put("err_message", this.f16419oOoOoOoO);
            jSONObject.put("err_underlying_code", this.f16421oOooooOooo);
        }
        jSONObject.put("dim_success", this.f16420oOooOoOooO);
    }

    @Override // com.bytedance.bdtracker.t2
    public String b() {
        String strSubstring = this.f16418oOOoooOOoo;
        if (strSubstring == null) {
            return "";
        }
        if (StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "?", false, 2, (Object) null)) {
            strSubstring = strSubstring.substring(0, StringsKt.indexOf$default((CharSequence) strSubstring, "?", 0, false, 6, (Object) null));
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        return strSubstring != null ? strSubstring : "";
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public int c() {
        return 23;
    }

    @Override // com.bytedance.bdtracker.t2
    public JSONObject d() {
        return t2.oOooOoOooO.m6978oOooOoOooO(this);
    }

    @Override // com.bytedance.bdtracker.t2
    public String e() {
        return "network_service";
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public List f() {
        return CollectionsKt.listOf((Object[]) new Integer[]{0, 500, 1000, 1500, 2000, 2500, 5000});
    }

    @Override // com.bytedance.bdtracker.t2
    public Object g() {
        return Long.valueOf(this.f16417O000oO000o);
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public List a() {
        return this.f16421oOooooOooo == null ? AbstractC6307ooO0OooO0O.m16674oOOoooOOoo() : CollectionsKt.listOf((Object[]) new String[]{"metrics_category", "metrics_name", "err_underlying_code"});
    }
}
