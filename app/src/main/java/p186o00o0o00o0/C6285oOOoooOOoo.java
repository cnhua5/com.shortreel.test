package p186o00o0o00o0;

import com.adjust.sdk.Constants;
import com.bytedance.bdtracker.t2;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oOOooşoOOooವş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6285oOOoooOOoo implements InterfaceC6228OoO0OoO0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public long f16789oOooOoOooO;

    public C6285oOOoooOOoo(long j) {
        this.f16789oOooOoOooO = j;
    }

    @Override // com.bytedance.bdtracker.t2
    public void a(JSONObject jSONObject) {
        AbstractC6307ooO0OooO0O.m16648O0o0OO0o0O(this, jSONObject);
    }

    @Override // com.bytedance.bdtracker.t2
    public String b() {
        return "db_delay_interval";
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
        return "sdk_usage";
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public List f() {
        return CollectionsKt.listOf((Object[]) new Integer[]{0, 1000, 10000, 60000, 300000, 1200000, Integer.valueOf(Constants.ONE_HOUR), 21600000});
    }

    @Override // com.bytedance.bdtracker.t2
    public Object g() {
        return Long.valueOf(m16601oOooOoOooO());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public long m16601oOooOoOooO() {
        return this.f16789oOooOoOooO;
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public List a() {
        return AbstractC6307ooO0OooO0O.m16674oOOoooOOoo();
    }
}
