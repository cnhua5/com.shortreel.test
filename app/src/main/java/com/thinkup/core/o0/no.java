package com.thinkup.core.o0;

import android.util.Log;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.on.nnn;
import com.thinkup.core.common.ooo.m00;
import com.thinkup.core.o0.nm;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class no implements com.thinkup.core.common.n0.o0o {
    private static final String o = "no";
    private final nm m;
    private com.thinkup.core.common.o0n.m m0;
    private final nnn n;
    private final nm.m o0;
    private com.thinkup.core.common.o0n.o om;
    private boolean[] on;
    private final n0 oo;

    public no(nm nmVar, nnn nnnVar, nm.m mVar, n0 n0Var) {
        this.m = nmVar;
        this.n = nnnVar;
        this.o0 = mVar;
        this.oo = n0Var;
    }

    private void o() {
        com.thinkup.core.common.o0n.m mVar;
        com.thinkup.core.common.o0n.o oVar = this.om;
        if (oVar == null || (mVar = this.m0) == null) {
            return;
        }
        oVar.m(mVar);
    }

    @Override // com.thinkup.core.common.n0.o0o
    public void onLoadCanceled(int i) {
        o();
        nm.m mVar = this.o0;
        if (mVar == null) {
            return;
        }
        n0 n0Var = this.oo;
        if (n0Var == null) {
            mVar.o(ErrorCode.getErrorCode(ErrorCode.exception, "", "by canceled"));
        } else {
            mVar.o(n0Var);
        }
    }

    @Override // com.thinkup.core.common.n0.o0o
    public void onLoadError(int i, String str, AdError adError) {
        nm.m mVar;
        o();
        if (this.n != null) {
            if (ErrorCode.statuError.equals(adError.getCode()) && (ErrorCode.placementIdError.equals(adError.getPlatformCode()) || ErrorCode.appIdError.equals(adError.getPlatformCode()) || "10001".equals(adError.getPlatformCode()))) {
                String str2 = this.n.m() + this.n.o0() + this.n.n();
                adError.getPlatformCode();
                adError.getPlatformMSG();
                m00.o(com.thinkup.core.common.n.o0n.m().on(), oo0.m.mn, str2, System.currentTimeMillis());
                if (com.thinkup.core.common.n.o0n.m().m00()) {
                    Log.e(com.thinkup.core.common.n.mo.o0n, "Please check these params in your code (AppId: " + this.n.m() + ", AppKey: " + this.n.n() + ", PlacementId: " + this.n.o0() + ")");
                }
            }
            if ("699".equals(adError.getPlatformCode())) {
                this.m.o(this.n.m(), this.n.o0(), this.oo);
                nm.m mVar2 = this.o0;
                if (mVar2 != null) {
                    mVar2.o(adError);
                    return;
                }
                return;
            }
        }
        n0 n0Var = this.oo;
        if (n0Var == null && (mVar = this.o0) != null) {
            mVar.o(adError);
        } else if (this.o0 != null) {
            if (n0Var.ono0()) {
                this.o0.o(adError);
            } else {
                this.o0.o(this.oo);
            }
        }
    }

    @Override // com.thinkup.core.common.n0.o0o
    public void onLoadFinish(int i, Object obj) throws JSONException {
        o();
        nm.m mVar = this.o0;
        if (mVar != null) {
            mVar.m();
        }
        nm nmVar = this.m;
        if (nmVar != null) {
            nmVar.o(obj, this.n, this.o0, this.on, this.oo);
        }
    }

    @Override // com.thinkup.core.common.n0.o0o
    public void onLoadStart(int i) {
        nm.m mVar = this.o0;
        if (mVar != null) {
            mVar.o();
        }
    }

    public no(nm nmVar, nnn nnnVar, nm.m mVar, n0 n0Var, com.thinkup.core.common.o0n.o oVar, com.thinkup.core.common.o0n.m mVar2, boolean[] zArr) {
        this.m = nmVar;
        this.n = nnnVar;
        this.o0 = mVar;
        this.om = oVar;
        this.on = zArr;
        this.m0 = mVar2;
        this.oo = n0Var;
    }
}
