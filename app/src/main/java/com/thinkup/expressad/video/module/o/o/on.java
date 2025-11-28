package com.thinkup.expressad.video.module.o.o;

import com.thinkup.expressad.video.module.TUClickMiniCardView;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class on extends mo {
    private TUClickMiniCardView o;

    public on(TUClickMiniCardView tUClickMiniCardView, com.thinkup.expressad.video.module.o.o oVar) {
        super(oVar);
        this.o = tUClickMiniCardView;
    }

    @Override // com.thinkup.expressad.video.module.o.o.mo, com.thinkup.expressad.video.module.o.o.om, com.thinkup.expressad.video.module.o.o
    public final void o(int i, Object obj) throws JSONException {
        boolean z = false;
        switch (i) {
            case 100:
                TUClickMiniCardView tUClickMiniCardView = this.o;
                if (tUClickMiniCardView != null) {
                    tUClickMiniCardView.webviewshow();
                    TUClickMiniCardView tUClickMiniCardView2 = this.o;
                    tUClickMiniCardView2.onSelfConfigurationChanged(tUClickMiniCardView2.getResources().getConfiguration());
                    break;
                }
                break;
            case 101:
            case 102:
                z = true;
                break;
            case 103:
                i = 107;
                break;
        }
        if (z) {
            return;
        }
        super.o(i, obj);
    }
}
