package com.thinkup.basead.mn;

import android.view.View;
import com.iab.omid.library.toponad.adsession.AdEvents;
import com.iab.omid.library.toponad.adsession.AdSession;
import com.iab.omid.library.toponad.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.toponad.adsession.media.MediaEvents;
import java.util.List;

/* loaded from: classes7.dex */
public class m implements com.thinkup.basead.mm.m {
    private AdSession m;
    private AdEvents n;
    private final String o = m.class.getSimpleName();
    private MediaEvents o0;

    public m(AdSession adSession, boolean z) {
        this.m = adSession;
        this.n = AdEvents.createAdEvents(adSession);
        if (z) {
            this.o0 = MediaEvents.createMediaEvents(this.m);
        }
    }

    @Override // com.thinkup.basead.mm.m
    public final void m() {
        AdSession adSession = this.m;
        if (adSession != null) {
            adSession.finish();
        }
    }

    @Override // com.thinkup.basead.mm.m
    public final com.thinkup.basead.mm.o n() {
        AdEvents adEvents;
        if (this.m == null || (adEvents = this.n) == null) {
            return null;
        }
        return new o(adEvents);
    }

    @Override // com.thinkup.basead.mm.m
    public final void o(View view) {
        AdSession adSession = this.m;
        if (adSession == null || view == null) {
            return;
        }
        adSession.registerAdView(view);
    }

    @Override // com.thinkup.basead.mm.m
    public final com.thinkup.basead.mm.o0 o0() {
        MediaEvents mediaEvents;
        if (this.m == null || (mediaEvents = this.o0) == null) {
            return null;
        }
        return new o0(mediaEvents);
    }

    @Override // com.thinkup.basead.mm.m
    public final void m(View view) {
        AdSession adSession = this.m;
        if (adSession == null || view == null) {
            return;
        }
        adSession.addFriendlyObstruction(view, FriendlyObstructionPurpose.CLOSE_AD, null);
    }

    @Override // com.thinkup.basead.mm.m
    public final void o() {
        AdSession adSession = this.m;
        if (adSession != null) {
            adSession.start();
        }
    }

    @Override // com.thinkup.basead.mm.m
    public final void o(List<View> list) {
        list.size();
        if (this.m == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            this.m.addFriendlyObstruction(list.get(i), FriendlyObstructionPurpose.OTHER, null);
        }
    }
}
