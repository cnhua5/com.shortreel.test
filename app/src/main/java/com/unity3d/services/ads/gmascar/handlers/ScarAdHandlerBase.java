package com.unity3d.services.ads.gmascar.handlers;

import com.unity3d.scar.adapter.common.O000oO000o;
import com.unity3d.scar.adapter.common.oOoOoOoO;
import com.unity3d.services.ads.gmascar.utils.GMAEventSender;
import com.unity3d.services.core.misc.EventSubject;
import com.unity3d.services.core.misc.IEventListener;

/* loaded from: classes7.dex */
public abstract class ScarAdHandlerBase implements O000oO000o {
    protected final EventSubject<oOoOoOoO> _eventSubject;
    protected final GMAEventSender _gmaEventSender;
    protected final p006O00o0O00o0.oOoOoOoO _scarAdMetadata;

    public ScarAdHandlerBase(p006O00o0O00o0.oOoOoOoO oooooooo, EventSubject<oOoOoOoO> eventSubject, GMAEventSender gMAEventSender) {
        this._scarAdMetadata = oooooooo;
        this._eventSubject = eventSubject;
        this._gmaEventSender = gMAEventSender;
    }

    @Override // com.unity3d.scar.adapter.common.O000oO000o
    public void onAdClicked() {
        this._gmaEventSender.send(oOoOoOoO.AD_CLICKED, new Object[0]);
    }

    @Override // com.unity3d.scar.adapter.common.O000oO000o
    public void onAdClosed() {
        this._gmaEventSender.send(oOoOoOoO.AD_CLOSED, new Object[0]);
        this._eventSubject.unsubscribe();
    }

    @Override // com.unity3d.scar.adapter.common.O000oO000o
    public void onAdFailedToLoad(int i, String str) {
        this._gmaEventSender.send(oOoOoOoO.LOAD_ERROR, this._scarAdMetadata.m60oOoOoOoO(), this._scarAdMetadata.m59oOOoooOOoo(), str, Integer.valueOf(i));
    }

    @Override // com.unity3d.scar.adapter.common.O000oO000o
    public void onAdLoaded() {
        this._gmaEventSender.send(oOoOoOoO.AD_LOADED, this._scarAdMetadata.m60oOoOoOoO(), this._scarAdMetadata.m59oOOoooOOoo());
    }

    @Override // com.unity3d.scar.adapter.common.O000oO000o
    public void onAdOpened() {
        this._gmaEventSender.send(oOoOoOoO.AD_STARTED, new Object[0]);
        this._eventSubject.subscribe(new IEventListener<oOoOoOoO>() { // from class: com.unity3d.services.ads.gmascar.handlers.ScarAdHandlerBase.1
            @Override // com.unity3d.services.core.misc.IEventListener
            public void onNextEvent(oOoOoOoO oooooooo) {
                ScarAdHandlerBase.this._gmaEventSender.send(oooooooo, new Object[0]);
            }
        });
    }
}
