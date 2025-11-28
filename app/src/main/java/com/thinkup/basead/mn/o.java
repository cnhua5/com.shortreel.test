package com.thinkup.basead.mn;

import com.iab.omid.library.toponad.adsession.AdEvents;
import com.iab.omid.library.toponad.adsession.media.Position;
import com.iab.omid.library.toponad.adsession.media.VastProperties;

/* loaded from: classes7.dex */
public class o implements com.thinkup.basead.mm.o {
    private AdEvents m;
    private final String o = o.class.getSimpleName();

    public o(AdEvents adEvents) {
        this.m = adEvents;
    }

    @Override // com.thinkup.basead.mm.o
    public final void o() {
        AdEvents adEvents = this.m;
        if (adEvents != null) {
            adEvents.impressionOccurred();
        }
    }

    @Override // com.thinkup.basead.mm.o
    public final void o(boolean z) {
        AdEvents adEvents = this.m;
        if (adEvents != null) {
            if (z) {
                this.m.loaded(VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE));
            } else {
                adEvents.loaded();
            }
        }
    }
}
