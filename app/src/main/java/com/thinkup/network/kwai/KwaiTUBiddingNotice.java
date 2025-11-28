package com.thinkup.network.kwai;

import android.util.Log;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBiddingNotice;
import com.thinkup.core.api.TUSDK;
import java.util.Map;
import p287oOoooOoo.oOOoooOOoo;

/* loaded from: classes7.dex */
public class KwaiTUBiddingNotice implements TUBiddingNotice {
    private oOOoooOOoo o;

    public KwaiTUBiddingNotice(oOOoooOOoo oooooooooo) {
        this.o = oooooooooo;
    }

    @Override // com.thinkup.core.api.TUBiddingNotice
    public TUAdConst.CURRENCY getNoticePriceCurrency() {
        return TUAdConst.CURRENCY.USD;
    }

    @Override // com.thinkup.core.api.TUBiddingNotice
    public void notifyBidDisplay(boolean z, double d) {
    }

    @Override // com.thinkup.core.api.TUBiddingNotice
    public void notifyBidLoss(String str, double d, Map<String, Object> map) {
        try {
            if (TUSDK.isNetworkLogDebug()) {
                Log.i("KwaiTUBiddingNotice", "notifyBidLoss : lossCode: " + str + ", winPrice:" + d);
            }
            oOOoooOOoo oooooooooo = this.o;
            if (oooooooooo != null) {
                oooooooooo.sendBidLose(str, String.valueOf(d));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.core.api.TUBiddingNotice
    public void notifyBidWin(double d, double d2, Map<String, Object> map) {
        try {
            if (TUSDK.isNetworkLogDebug()) {
                Log.i("KwaiTUBiddingNotice", "notifyBidWin : win price: " + d + ", second price:" + d2);
            }
            oOOoooOOoo oooooooooo = this.o;
            if (oooooooooo != null) {
                oooooooooo.sendBidWin(String.valueOf(d));
            }
        } catch (Throwable unused) {
        }
    }
}
