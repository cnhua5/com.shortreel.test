package com.thinkup.basead.mixad.oo;

import com.thinkup.core.common.mn.on.o0;
import com.thinkup.core.common.on.oon;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class n extends oon implements Serializable {
    private final int nn;
    private final int o00;
    private boolean o0m;
    private final int o0o;

    public n(com.thinkup.core.common.mn.on.o oVar) {
        oon(oVar.o0());
        o00(oVar.n());
        m(oVar.m() * 1000);
        o0o(oVar.o());
        omo(oVar.oo());
        om0(oVar.om());
        oo(oVar.nm());
        this.o0o = oVar.mm();
        int iMn = oVar.mn();
        this.nn = iMn;
        this.o00 = oVar.no();
        if (oVar instanceof o0) {
            this.o0m = ((o0) oVar).o00();
        }
        om(String.valueOf(iMn));
        o00m(oVar.nn());
    }

    public final int m() {
        return this.nn;
    }

    public final int n() {
        return this.o00;
    }

    public final boolean o() {
        return this.o0o == 1;
    }

    public final boolean o0() {
        return this.o0m;
    }

    public final String toString() {
        return "ThirdPartyAdSetting{adSourceInterType=" + this.nn + ", adSourceShakeType=" + this.o00 + ", nativeRenderingType=" + this.o0o + ", isShowCloseButton=" + this.o0m + ", probabilityForDelayShowCloseButtonInEndCard=" + this.oo + ", MinDelayTimeWhenShowCloseButton=" + this.om + ", MaxDelayTimeWhenShowCloseButton=" + this.on + ", interstitialType='" + this.m0 + "', rewardTime=" + this.mo + ", isRewardForPlayFail=" + this.mm + ", closeClickType=" + this.mn + ", splashImageScaleType=" + this.n0 + ", impressionMonitorTime=" + this.no + AbstractJsonLexerKt.END_OBJ;
    }
}
