package com.ss.ttvideoengine;

import com.ss.ttm.player.LoadControl;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* loaded from: classes7.dex */
public class EngineLoadControl extends LoadControl {
    private static final int CACHE_AUDIO_DURATION_MS = 40;
    private static final int CACHE_VIDEO_DURATION_MS = 30;
    private int mAudioTrackCacheDurationMs;
    private int mRebufferingCount = 0;
    private int mRebufferingDurationInitMs;
    private int mRebufferingDurationMaxMs;
    private float mRebufferingIncFactor;
    private int mRebufferingIncType;
    private int mStartupDurationNonpreloadedMs;
    private int mStartupDurationPreloadedMs;
    private TTVideoEngine mVideoEngine;
    private int mVideoTrackCacheDurationMs;

    public EngineLoadControl(int i, int i2, int i3, int i4, float f, int i5, TTVideoEngine tTVideoEngine) {
        this.mStartupDurationPreloadedMs = i;
        this.mStartupDurationNonpreloadedMs = i2;
        this.mRebufferingDurationInitMs = i3;
        this.mRebufferingDurationMaxMs = i4;
        this.mRebufferingIncFactor = f;
        this.mRebufferingIncType = i5;
        this.mVideoEngine = tTVideoEngine;
    }

    @Override // com.ss.ttm.player.LoadControl
    public int onCodecStackSelected(int i) {
        if (i == 1) {
            return this.mVideoTrackCacheDurationMs;
        }
        if (i != 2) {
            return -1;
        }
        return this.mAudioTrackCacheDurationMs;
    }

    @Override // com.ss.ttm.player.LoadControl
    public int onFilterStackSelected(int i) {
        if (i == 1) {
            return this.mVideoTrackCacheDurationMs;
        }
        if (i != 2) {
            return -1;
        }
        return this.mAudioTrackCacheDurationMs;
    }

    @Override // com.ss.ttm.player.LoadControl
    public int onTrackSelected(int i) {
        if (i == 1) {
            return this.mVideoTrackCacheDurationMs;
        }
        if (i != 2) {
            return -1;
        }
        return this.mAudioTrackCacheDurationMs;
    }

    @Override // com.ss.ttm.player.LoadControl
    public boolean shouldStartPlayback(long j, float f, boolean z) {
        boolean z2;
        boolean z3;
        long jMin;
        if (!z) {
            boolean z4 = this.mVideoEngine.getLongOption(461) > 0;
            boolean z5 = j >= ((long) (z4 ? this.mStartupDurationPreloadedMs : this.mStartupDurationNonpreloadedMs));
            if (z5) {
                TTVideoEngineLog.d("defaultlc", " parameters:  sdp " + this.mStartupDurationPreloadedMs + " sdnp " + this.mStartupDurationNonpreloadedMs + " rdi " + this.mRebufferingDurationInitMs + " rdm " + this.mRebufferingDurationMaxMs + " rif " + this.mRebufferingIncFactor + " rit " + this.mRebufferingIncType);
                StringBuilder sb = new StringBuilder();
                sb.append(" start up:    preloaded ");
                sb.append(z4);
                sb.append(", need buf ");
                sb.append(z4 ? this.mStartupDurationPreloadedMs : this.mStartupDurationNonpreloadedMs);
                sb.append(", now buf ");
                sb.append(j);
                TTVideoEngineLog.d("defaultlc", sb.toString());
            }
            return z5;
        }
        int i = this.mRebufferingIncType;
        if (i == 0) {
            z2 = true;
            z3 = false;
            int i2 = this.mRebufferingDurationInitMs;
            jMin = (long) Math.min(i2 + (this.mRebufferingCount * this.mRebufferingIncFactor * i2), this.mRebufferingDurationMaxMs);
        } else if (i != 1) {
            jMin = this.mRebufferingDurationInitMs;
            z2 = true;
            z3 = false;
        } else {
            z2 = true;
            z3 = false;
            jMin = (long) Math.min(this.mRebufferingDurationInitMs * ((this.mRebufferingIncFactor * Math.log1p(this.mRebufferingCount)) + 1.0d), this.mRebufferingDurationMaxMs);
        }
        if (j < jMin) {
            return z3;
        }
        this.mRebufferingCount++;
        TTVideoEngineLog.d("defaultlc", " parameters:  sdp " + this.mStartupDurationPreloadedMs + " sdnp " + this.mStartupDurationNonpreloadedMs + " rdi " + this.mRebufferingDurationInitMs + " rdm " + this.mRebufferingDurationMaxMs + " rif " + this.mRebufferingIncFactor + " rit " + this.mRebufferingIncType);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" buffer end:  rebuf count ");
        sb2.append(this.mRebufferingCount);
        sb2.append(", need buf ");
        sb2.append(jMin);
        sb2.append(", now buf ");
        sb2.append(j);
        TTVideoEngineLog.d("defaultlc", sb2.toString());
        return z2;
    }
}
