package com.thinkup.basead.mixad.m;

import android.view.View;
import com.thinkup.basead.ui.thirdparty.ThirdPartyNativeTemplateView;
import com.thinkup.core.api.TUNativeAdInfo;

/* loaded from: classes7.dex */
public final class oo extends o implements com.thinkup.core.common.mn.n.o.o0 {
    View m;
    TUNativeAdInfo.AdPrepareInfo n;

    @Override // com.thinkup.core.common.mn.n.o.o0
    public final TUNativeAdInfo.AdPrepareInfo m() {
        return this.n;
    }

    @Override // com.thinkup.core.common.mn.n.o.o0
    public final View o() {
        com.thinkup.core.common.mn.oo.o.o oVar = this.o;
        if (oVar != null && this.m == null) {
            View view = (View) oVar.o();
            this.m = view;
            if (view instanceof ThirdPartyNativeTemplateView) {
                this.n = ((ThirdPartyNativeTemplateView) view).getAdPrepareInfo();
            }
        }
        return this.m;
    }
}
