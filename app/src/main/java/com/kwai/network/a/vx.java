package com.kwai.network.a;

import com.kuaishou.security.kste.export.IKSTECallback;
import com.kuaishou.security.kste.logic.event.KSTEException;

/* loaded from: classes6.dex */
public class vx implements IKSTECallback {
    public final /* synthetic */ ux a;

    public vx(ux uxVar) {
        this.a = uxVar;
    }

    @Override // com.kuaishou.security.kste.export.IKSTECallback
    public void onError(KSTEException kSTEException) {
        this.a.b = false;
        kSTEException.getMessage();
    }

    @Override // com.kuaishou.security.kste.export.IKSTECallback
    public void onSuccess() {
        this.a.b = false;
        this.a.d.open();
    }

    @Override // com.kuaishou.security.kste.export.IKSTECallback
    public void report(String str, String str2) {
    }
}
