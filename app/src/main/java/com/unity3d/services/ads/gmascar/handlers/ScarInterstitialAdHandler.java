package com.unity3d.services.ads.gmascar.handlers;

import com.unity3d.scar.adapter.common.O0OOoO0OOo;
import com.unity3d.services.ads.gmascar.utils.GMAEventSender;
import com.unity3d.services.core.misc.EventSubject;
import p006O00o0O00o0.oOoOoOoO;

/* loaded from: classes7.dex */
public class ScarInterstitialAdHandler extends ScarAdHandlerBase implements O0OOoO0OOo {
    public ScarInterstitialAdHandler(oOoOoOoO oooooooo, EventSubject<com.unity3d.scar.adapter.common.oOoOoOoO> eventSubject, GMAEventSender gMAEventSender) {
        super(oooooooo, eventSubject, gMAEventSender);
    }

    @Override // com.unity3d.services.ads.gmascar.handlers.ScarAdHandlerBase, com.unity3d.scar.adapter.common.O000oO000o
    public void onAdClosed() {
        if (!this._eventSubject.eventQueueIsEmpty()) {
            onAdSkipped();
        }
        super.onAdClosed();
    }

    @Override // com.unity3d.scar.adapter.common.O0OOoO0OOo
    public void onAdFailedToShow(int i, String str) {
        this._gmaEventSender.send(com.unity3d.scar.adapter.common.oOoOoOoO.INTERSTITIAL_SHOW_ERROR, this._scarAdMetadata.m60oOoOoOoO(), this._scarAdMetadata.m59oOOoooOOoo(), str, Integer.valueOf(i));
    }

    @Override // com.unity3d.scar.adapter.common.O0OOoO0OOo
    public void onAdImpression() {
        this._gmaEventSender.send(com.unity3d.scar.adapter.common.oOoOoOoO.INTERSTITIAL_IMPRESSION_RECORDED, new Object[0]);
    }

    public void onAdLeftApplication() {
        this._gmaEventSender.send(com.unity3d.scar.adapter.common.oOoOoOoO.AD_LEFT_APPLICATION, new Object[0]);
    }

    public void onAdSkipped() {
        this._gmaEventSender.send(com.unity3d.scar.adapter.common.oOoOoOoO.AD_SKIPPED, new Object[0]);
    }
}
