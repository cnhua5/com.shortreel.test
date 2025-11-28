package com.lxj.xpopup.core;

import androidx.lifecycle.GeneratedAdapter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MethodCallsLogger;

/* loaded from: classes6.dex */
public class BasePopupView_LifecycleAdapter implements GeneratedAdapter {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final BasePopupView f13430oOooOoOooO;

    public BasePopupView_LifecycleAdapter(BasePopupView basePopupView) {
        this.f13430oOooOoOooO = basePopupView;
    }

    @Override // androidx.lifecycle.GeneratedAdapter
    public void callMethods(LifecycleOwner lifecycleOwner, Lifecycle.Event event, boolean z, MethodCallsLogger methodCallsLogger) {
        boolean z2 = methodCallsLogger != null;
        if (!z && event == Lifecycle.Event.ON_DESTROY) {
            if (!z2 || methodCallsLogger.approveCall("onDestroy", 1)) {
                this.f13430oOooOoOooO.onDestroy();
            }
        }
    }
}
