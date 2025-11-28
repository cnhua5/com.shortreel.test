package com.thinkup.basead.mn;

import com.iab.omid.library.toponad.adsession.media.InteractionType;
import com.iab.omid.library.toponad.adsession.media.MediaEvents;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class o0 implements com.thinkup.basead.mm.o0 {
    private o m = o.UNKNOWN;
    MediaEvents o;

    public enum o {
        UNKNOWN,
        START,
        FIRST,
        SECOND,
        THIRD;

        private static /* synthetic */ o[] o() {
            return new o[]{UNKNOWN, START, FIRST, SECOND, THIRD};
        }
    }

    public o0(MediaEvents mediaEvents) {
        this.o = mediaEvents;
    }

    @Override // com.thinkup.basead.mm.o0
    public final void m() {
        o oVar;
        if (this.o == null || (oVar = o.SECOND) == this.m || oVar.ordinal() <= this.m.ordinal()) {
            return;
        }
        this.o.midpoint();
        this.m = oVar;
    }

    @Override // com.thinkup.basead.mm.o0
    public final void m0() {
        MediaEvents mediaEvents = this.o;
        if (mediaEvents != null) {
            mediaEvents.bufferFinish();
        }
    }

    @Override // com.thinkup.basead.mm.o0
    public final void mm() throws JSONException {
        MediaEvents mediaEvents = this.o;
        if (mediaEvents != null) {
            mediaEvents.adUserInteraction(InteractionType.CLICK);
        }
    }

    @Override // com.thinkup.basead.mm.o0
    public final void mo() {
        MediaEvents mediaEvents = this.o;
        if (mediaEvents != null) {
            mediaEvents.skipped();
        }
    }

    @Override // com.thinkup.basead.mm.o0
    public final void n() {
        o oVar;
        if (this.o == null || (oVar = o.THIRD) == this.m || oVar.ordinal() <= this.m.ordinal()) {
            return;
        }
        this.o.thirdQuartile();
        this.m = oVar;
    }

    @Override // com.thinkup.basead.mm.o0
    public final void o(float f, float f2) throws JSONException {
        o oVar;
        if (this.o == null || (oVar = o.START) == this.m || oVar.ordinal() <= this.m.ordinal()) {
            return;
        }
        this.o.start(f, f2);
        this.m = oVar;
    }

    @Override // com.thinkup.basead.mm.o0
    public final void o0() {
        MediaEvents mediaEvents = this.o;
        if (mediaEvents != null) {
            mediaEvents.complete();
        }
    }

    @Override // com.thinkup.basead.mm.o0
    public final void om() {
        MediaEvents mediaEvents = this.o;
        if (mediaEvents != null) {
            mediaEvents.resume();
        }
    }

    @Override // com.thinkup.basead.mm.o0
    public final void on() {
        MediaEvents mediaEvents = this.o;
        if (mediaEvents != null) {
            mediaEvents.bufferStart();
        }
    }

    @Override // com.thinkup.basead.mm.o0
    public final void oo() {
        MediaEvents mediaEvents = this.o;
        if (mediaEvents != null) {
            mediaEvents.pause();
        }
    }

    @Override // com.thinkup.basead.mm.o0
    public final void o() {
        o oVar;
        if (this.o == null || (oVar = o.FIRST) == this.m || oVar.ordinal() <= this.m.ordinal()) {
            return;
        }
        this.o.firstQuartile();
        this.m = oVar;
    }

    @Override // com.thinkup.basead.mm.o0
    public final void o(float f) throws JSONException {
        MediaEvents mediaEvents = this.o;
        if (mediaEvents != null) {
            mediaEvents.volumeChange(f);
        }
    }
}
