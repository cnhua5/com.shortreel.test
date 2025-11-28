package com.unity3d.services.ads.gmascar.handlers;

import com.unity3d.scar.adapter.common.O0Oo0O0Oo0;
import com.unity3d.services.ads.gmascar.utils.GMAEventSender;
import com.unity3d.services.core.misc.EventSubject;
import p006O00o0O00o0.oOoOoOoO;

/* loaded from: classes7.dex */
public class ScarRewardedAdHandler extends ScarAdHandlerBase implements O0Oo0O0Oo0 {
    private boolean _hasEarnedReward;

    public ScarRewardedAdHandler(oOoOoOoO oooooooo, EventSubject<com.unity3d.scar.adapter.common.oOoOoOoO> eventSubject, GMAEventSender gMAEventSender) {
        super(oooooooo, eventSubject, gMAEventSender);
        this._hasEarnedReward = false;
    }

    @Override // com.unity3d.services.ads.gmascar.handlers.ScarAdHandlerBase, com.unity3d.scar.adapter.common.O000oO000o
    public void onAdClosed() {
        if (!this._hasEarnedReward) {
            onAdSkipped();
        }
        super.onAdClosed();
    }

    @Override // com.unity3d.scar.adapter.common.O0Oo0O0Oo0
    public void onAdFailedToShow(int i, String str) {
        this._gmaEventSender.send(com.unity3d.scar.adapter.common.oOoOoOoO.REWARDED_SHOW_ERROR, this._scarAdMetadata.m60oOoOoOoO(), this._scarAdMetadata.m59oOOoooOOoo(), str, Integer.valueOf(i));
    }

    @Override // com.unity3d.scar.adapter.common.O0Oo0O0Oo0
    public void onAdImpression() {
        this._gmaEventSender.send(com.unity3d.scar.adapter.common.oOoOoOoO.REWARDED_IMPRESSION_RECORDED, new Object[0]);
    }

    public void onAdSkipped() {
        this._gmaEventSender.send(com.unity3d.scar.adapter.common.oOoOoOoO.AD_SKIPPED, new Object[0]);
    }

    @Override // com.unity3d.scar.adapter.common.O0Oo0O0Oo0
    public void onUserEarnedReward() {
        this._hasEarnedReward = true;
        this._gmaEventSender.send(com.unity3d.scar.adapter.common.oOoOoOoO.AD_EARNED_REWARD, new Object[0]);
    }
}
