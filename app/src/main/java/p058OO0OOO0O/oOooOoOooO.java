package p058OO0OOO0O;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import p013O00oO00o.InterfaceC0856oOooOoOooO;

/* renamed from: OO0O͡OO0Oϓ͡.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes7.dex */
public class oOooOoOooO extends QueryInfoGenerationCallback {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String f1455oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public InterfaceC0856oOooOoOooO f1456oOooooOooo;

    public oOooOoOooO(String str, InterfaceC0856oOooOoOooO interfaceC0856oOooOoOooO) {
        this.f1455oOooOoOooO = str;
        this.f1456oOooooOooo = interfaceC0856oOooOoOooO;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onFailure(String str) {
        this.f1456oOooooOooo.onFailure(str);
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onSuccess(QueryInfo queryInfo) {
        this.f1456oOooooOooo.mo109oOooOoOooO(this.f1455oOooOoOooO, queryInfo.getQuery(), queryInfo);
    }
}
