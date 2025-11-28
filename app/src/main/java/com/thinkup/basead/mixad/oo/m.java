package com.thinkup.basead.mixad.oo;

import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.oom;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class m extends oom implements Serializable {
    public m(com.thinkup.core.common.mn.on.o oVar, n0 n0Var, int i) {
        this.o = n0Var.om0();
        this.m = n0Var.oomm();
        this.n = n0Var.mon();
        this.o0 = n0Var.oomn();
        this.om = n0Var.n0n();
        this.on = n0Var.ooon();
        this.m0 = n0Var.oom0();
        this.mo = n0Var.no0();
        this.mm = i;
        this.mn = -1;
        this.n0 = n0Var.nn();
        this.nn = new n(oVar);
    }

    public final String toString() {
        return "ThirdPartyAdRequestInfo{bidId='" + this.o + "', placementId='" + this.m + "', adsourceId='" + this.n + "', requestId='" + this.o0 + "', requestAdNum=" + this.oo + ", networkFirmId=" + this.om + ", networkName='" + this.on + "', trafficGroupId=" + this.m0 + ", groupId=" + this.mo + ", format=" + this.mm + ", tpBidId='" + this.n0 + "', requestUrl='" + this.no + "', bidResultOutDateTime=" + this.nm + ", baseAdSetting=" + this.nn + ", isTemplate=" + this.o00 + ", isGetMainImageSizeSwitch=" + this.o0o + AbstractJsonLexerKt.END_OBJ;
    }
}
