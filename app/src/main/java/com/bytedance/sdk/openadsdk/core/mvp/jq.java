package com.bytedance.sdk.openadsdk.core.mvp;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class jq extends sg {
    private boolean bh;

    @NonNull
    private final MediaEvents rb;

    public jq(@NonNull AdSession adSession, @NonNull AdEvents adEvents, @NonNull View view, @NonNull MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.rb = mediaEvents;
    }

    @Override // com.bytedance.sdk.openadsdk.core.mvp.sg
    public void fxn(boolean z, float f) {
        if (z) {
            this.hm = VastProperties.createVastPropertiesForSkippableMedia(f, true, Position.STANDALONE);
        } else {
            this.hm = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        }
        fxn(2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.mvp.sg
    public void kg(int i) throws JSONException {
        if (fxn()) {
            switch (i) {
                case 0:
                    this.rb.pause();
                    break;
                case 1:
                    this.rb.resume();
                    break;
                case 2:
                case 14:
                    this.rb.skipped();
                    break;
                case 4:
                    this.rb.bufferStart();
                    break;
                case 5:
                    this.rb.bufferFinish();
                    break;
                case 6:
                    this.rb.firstQuartile();
                    break;
                case 7:
                    this.rb.midpoint();
                    break;
                case 8:
                    this.rb.thirdQuartile();
                    break;
                case 9:
                    this.rb.complete();
                    break;
                case 10:
                    this.rb.playerStateChange(PlayerState.FULLSCREEN);
                    break;
                case 11:
                    this.rb.playerStateChange(PlayerState.NORMAL);
                    break;
                case 12:
                    this.rb.volumeChange(this.bh ? 0.0f : 1.0f);
                    break;
                case 13:
                    this.rb.adUserInteraction(InteractionType.CLICK);
                    break;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.mvp.sg
    public void fxn(float f, boolean z) throws JSONException {
        if (fxn()) {
            this.rb.start(f, z ? 0.0f : 1.0f);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.mvp.sg
    public void fxn(boolean z) throws JSONException {
        this.bh = z;
        kg(12);
    }
}
