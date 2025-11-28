package com.unity3d.services.ads.gmascar.handlers;

import com.unity3d.scar.adapter.common.AbstractC5811O0o0oO0o0o;
import com.unity3d.scar.adapter.common.oOOoooOOoo;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.IEventSender;
import com.unity3d.services.core.webview.bridge.SharedInstances;

/* loaded from: classes7.dex */
public class WebViewErrorHandler implements oOOoooOOoo {
    private final IEventSender _eventSender;

    public WebViewErrorHandler() {
        this(SharedInstances.INSTANCE.getWebViewEventSender());
    }

    public WebViewErrorHandler(IEventSender iEventSender) {
        this._eventSender = iEventSender;
    }

    @Override // com.unity3d.scar.adapter.common.oOOoooOOoo
    public void handleError(AbstractC5811O0o0oO0o0o abstractC5811O0o0oO0o0o) {
        this._eventSender.sendEvent(WebViewEventCategory.valueOf(abstractC5811O0o0oO0o0o.getDomain()), abstractC5811O0o0oO0o0o.getErrorCategory(), abstractC5811O0o0oO0o0o.getErrorArguments());
    }
}
