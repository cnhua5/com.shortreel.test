package com.thinkup.basead;

import android.content.Context;
import com.thinkup.core.api.IExHandlerBaseAd;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public class m implements IExHandlerBaseAd {
    private static volatile m o;
    private IExHandlerBaseAd m;

    public static abstract class o implements IExHandlerBaseAd.DataFetchListener {
        private ooo o;

        public o(ooo oooVar) {
            this.o = oooVar;
        }

        @Override // com.thinkup.core.api.IExHandlerBaseAd.DataFetchListener
        public ooo getBaseAdContent() {
            return this.o;
        }
    }

    private m() {
        o0m o0mVarN = o0n.m().n();
        if (o0mVarN != null) {
            this.m = o0mVarN.getBaseAdHandler();
        }
    }

    public static m o() {
        if (o == null) {
            synchronized (m.class) {
                try {
                    if (o == null) {
                        o = new m();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    @Override // com.thinkup.core.api.IExHandlerBaseAd
    public void addDataFetchListener(IExHandlerBaseAd.DataFetchListener dataFetchListener) {
        IExHandlerBaseAd iExHandlerBaseAd = this.m;
        if (iExHandlerBaseAd == null || dataFetchListener == null) {
            return;
        }
        iExHandlerBaseAd.addDataFetchListener(dataFetchListener);
    }

    @Override // com.thinkup.core.api.IExHandlerBaseAd
    public void onAdxAdDestroy(Context context) {
        IExHandlerBaseAd iExHandlerBaseAd = this.m;
        if (iExHandlerBaseAd != null) {
            iExHandlerBaseAd.onAdxAdDestroy(context);
        }
    }

    @Override // com.thinkup.core.api.IExHandlerBaseAd
    public void pause(ooo oooVar) {
        IExHandlerBaseAd iExHandlerBaseAd = this.m;
        if (iExHandlerBaseAd == null || oooVar == null) {
            return;
        }
        iExHandlerBaseAd.pause(oooVar);
    }

    @Override // com.thinkup.core.api.IExHandlerBaseAd
    public void removeDataFetchListener(IExHandlerBaseAd.DataFetchListener dataFetchListener) {
        IExHandlerBaseAd iExHandlerBaseAd = this.m;
        if (iExHandlerBaseAd == null || dataFetchListener == null) {
            return;
        }
        iExHandlerBaseAd.removeDataFetchListener(dataFetchListener);
    }

    @Override // com.thinkup.core.api.IExHandlerBaseAd
    public void updateOfferInfoWithDataInfo(ooo oooVar) {
        IExHandlerBaseAd iExHandlerBaseAd = this.m;
        if (iExHandlerBaseAd == null || oooVar == null) {
            return;
        }
        iExHandlerBaseAd.updateOfferInfoWithDataInfo(oooVar);
    }
}
