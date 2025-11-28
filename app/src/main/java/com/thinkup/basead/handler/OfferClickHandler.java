package com.thinkup.basead.handler;

import android.content.Context;
import com.thinkup.basead.m.m;
import com.thinkup.basead.m.mo;
import com.thinkup.basead.m.o0;
import com.thinkup.basead.o0.oo;
import com.thinkup.core.api.IOfferClickHandler;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public class OfferClickHandler extends IOfferClickHandler {
    private static oo o(ooo oooVar) {
        return o0.o().o(oooVar.m(), oooVar.oom());
    }

    @Override // com.thinkup.core.api.IOfferClickHandler
    public boolean startDataFetchApp(Context context, ooo oooVar, oom oomVar, String str) {
        return m.o(context, oomVar, oooVar, o0.o().o(oooVar.m(), oooVar.oom()), str, new mo());
    }
}
