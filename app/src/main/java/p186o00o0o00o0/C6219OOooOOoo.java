package p186o00o0o00o0;

import com.bytedance.applog.monitor.MonitorSampling;
import com.bytedance.bdtracker.t2;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.OOooȹOOooપȹ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6219OOooOOoo implements t2 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f16595oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f16596oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f16597oOooOoOooO = -1;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f16598oOooooOooo;

    public C6219OOooOOoo(long j, String str, long j2) {
        this.f16598oOooooOooo = j;
        this.f16596oOoOoOoO = str;
        this.f16595oOOoooOOoo = j2;
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public List a() {
        return this.f16597oOooOoOooO == -1 ? CollectionsKt.listOf((Object[]) new String[]{"metrics_category", "metrics_name", "dims_0", "launch_id", "process_id"}) : CollectionsKt.listOf((Object[]) new String[]{"metrics_category", "metrics_name", "dims_0", "launch_id", "process_id", "err_code"});
    }

    @Override // com.bytedance.bdtracker.t2
    public String b() {
        return "event_process";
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
        return "event";
    }

    @Override // p186o00o0o00o0.InterfaceC6311ooOOooOO
    public List f() {
        return AbstractC6307ooO0OooO0O.m16668OoOoOOoOoO();
    }

    @Override // com.bytedance.bdtracker.t2
    public Object g() {
        return Long.valueOf(this.f16595oOOoooOOoo);
    }

    @Override // com.bytedance.bdtracker.t2
    public void a(JSONObject jSONObject) throws JSONException {
        jSONObject.put("dims_0", this.f16598oOooooOooo);
        jSONObject.put("process_id", this.f16596oOoOoOoO);
        jSONObject.put("launch_id", MonitorSampling.INSTANCE.getGlobalColdLaunchId$agent_liteGlobalRelease());
        if (this.f16598oOooooOooo == 13) {
            jSONObject.put("err_code", this.f16597oOooOoOooO);
        }
    }
}
