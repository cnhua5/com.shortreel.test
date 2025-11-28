package p030O0o0O0o0;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import p013O00oO00o.InterfaceC0856oOooOoOooO;

/* renamed from: O0o0ͬO0o0ࣗͬ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes7.dex */
public class oOooOoOooO extends QueryInfoGenerationCallback {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String f622oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public InterfaceC0856oOooOoOooO f623oOooooOooo;

    public oOooOoOooO(String str, InterfaceC0856oOooOoOooO interfaceC0856oOooOoOooO) {
        this.f622oOooOoOooO = str;
        this.f623oOooooOooo = interfaceC0856oOooOoOooO;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onFailure(String str) {
        this.f623oOooooOooo.onFailure(str);
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onSuccess(QueryInfo queryInfo) {
        this.f623oOooooOooo.mo109oOooOoOooO(this.f622oOooOoOooO, queryInfo.getQuery(), queryInfo);
    }
}
