package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.sdk.api.SdkConfig;
import java.util.List;
import p062OO0oOO0o.EnumC1054oOooooOooo;

/* loaded from: classes6.dex */
public class yw extends uw {
    public boolean c = false;

    @Override // com.kwai.network.a.t
    @NonNull
    public String a() {
        return "InitRecoverProcess";
    }

    @Override // com.kwai.network.a.uw
    public int b() {
        return 1001004;
    }

    @Override // com.kwai.network.a.uw
    public void a(List<bx> list) {
        nd.a("InitRecoverProcess", "start");
        list.add(new px());
    }

    @Override // com.kwai.network.a.uw
    public void b(sw swVar, r rVar) {
        if (!this.c) {
            q7.a(swVar.a.a);
        }
        rVar.a();
    }

    @Override // com.kwai.network.a.uw
    public Boolean a(sw swVar) {
        return Boolean.valueOf(swVar.a.c == EnumC1054oOooooOooo.SAFE);
    }

    @Override // com.kwai.network.a.uw
    public void a(bx bxVar, int i, String str) {
        sw swVar = this.b;
        if (swVar != null) {
            rw rwVar = swVar.a;
            rwVar.d = false;
            SdkConfig sdkConfig = rwVar.b;
            if (sdkConfig != null) {
                sdkConfig.ksInitCallback.onFail(i, str);
            }
        }
        this.c = true;
    }
}
