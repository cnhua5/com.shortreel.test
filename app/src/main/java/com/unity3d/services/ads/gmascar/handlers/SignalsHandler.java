package com.unity3d.services.ads.gmascar.handlers;

import com.unity3d.scar.adapter.common.oOoOoOoO;
import com.unity3d.services.ads.gmascar.utils.GMAEventSender;
import p013O00oO00o.InterfaceC0857oOooooOooo;

/* loaded from: classes7.dex */
public class SignalsHandler implements InterfaceC0857oOooooOooo {
    private GMAEventSender _gmaEventSender;

    public SignalsHandler(GMAEventSender gMAEventSender) {
        this._gmaEventSender = gMAEventSender;
    }

    @Override // p013O00oO00o.InterfaceC0857oOooooOooo
    public void onSignalsCollected(String str) {
        this._gmaEventSender.send(oOoOoOoO.SIGNALS, str);
    }

    @Override // p013O00oO00o.InterfaceC0857oOooooOooo
    public void onSignalsCollectionFailed(String str) {
        this._gmaEventSender.send(oOoOoOoO.SIGNALS_ERROR, str);
    }
}
