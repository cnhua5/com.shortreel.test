package com.ss.ttvideoengine;

import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import com.ss.ttm.player.LoadControl;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.log.PortraitNetworkScore;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* loaded from: classes7.dex */
public class DynamicLoadControl extends LoadControl {
    private static final int CACHE_AUDIO_DURATION_MS = 40;
    private static final int CACHE_VIDEO_DURATION_MS = 30;
    private int mAudioTrackCacheDurationMs;
    private float mBeta;
    private int mCostTimeMaxMs;
    private float mGamma;
    protected MediaPlayer mMediaPlayer;
    private int mRebufferingDurationInitMs;
    private int mRebufferingDurationMaxMs;
    private float mRebufferingIncFactor;
    private int mRebufferingIncType;
    private int mRebufferingTimeEarlyMs;
    private int mStartupDurationMaxMs;
    private int mStartupDurationMinMs;
    private TTVideoEngine mVideoEngine;
    private int mVideoTrackCacheDurationMs;
    private int mRebufferingCount = 0;
    private long mNeedBuffer = 2000;
    private boolean mFirstCallBack = true;
    private boolean mIfStartup = true;
    private int mCaseType = 0;
    private int mCallbackCount = 0;

    public DynamicLoadControl(int i, int i2, int i3, int i4, float f, float f2, int i5, int i6, float f3, int i7, @NonNull TTVideoEngine tTVideoEngine) {
        this.mStartupDurationMinMs = i;
        this.mStartupDurationMaxMs = i2;
        this.mRebufferingTimeEarlyMs = i3;
        this.mCostTimeMaxMs = i4;
        this.mBeta = f;
        this.mGamma = f2;
        this.mRebufferingDurationInitMs = i5;
        this.mRebufferingDurationMaxMs = i6;
        this.mRebufferingIncFactor = f3;
        this.mRebufferingIncType = i7;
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
        long jMin;
        int i;
        boolean z2;
        boolean z3;
        long jMin2;
        if (z) {
            int i2 = this.mRebufferingIncType;
            if (i2 == 0) {
                z2 = true;
                z3 = false;
                int i3 = this.mRebufferingDurationInitMs;
                jMin2 = (long) Math.min(i3 + (this.mRebufferingCount * this.mRebufferingIncFactor * i3), this.mRebufferingDurationMaxMs);
            } else if (i2 == 1) {
                z2 = true;
                z3 = false;
                jMin2 = (long) Math.min(this.mRebufferingDurationInitMs * ((this.mRebufferingIncFactor * Math.log1p(this.mRebufferingCount)) + 1.0d), this.mRebufferingDurationMaxMs);
            } else if (i2 != 2) {
                jMin2 = this.mRebufferingDurationInitMs;
                z2 = true;
                z3 = false;
            } else {
                int i4 = this.mRebufferingDurationMaxMs;
                z2 = true;
                z3 = false;
                jMin2 = (long) (((i4 + r6) / 2.0d) - ((((i4 + r6) / 2.0d) - this.mRebufferingDurationInitMs) * Math.cos((this.mRebufferingIncFactor * 6.283185307179586d) * this.mRebufferingCount)));
            }
            if (j < jMin2) {
                return z3;
            }
            this.mRebufferingCount++;
            TTVideoEngineLog.d("dynamiclc", " parameters:  rdi " + this.mRebufferingDurationInitMs + ", rdm " + this.mRebufferingDurationMaxMs + ", rif " + this.mRebufferingIncFactor + ", rit " + this.mRebufferingIncType);
            StringBuilder sb = new StringBuilder();
            sb.append(" buffer end:  rebuf count ");
            sb.append(this.mRebufferingCount);
            sb.append(", need buf ");
            sb.append(jMin2);
            sb.append(", now buf ");
            sb.append(j);
            TTVideoEngineLog.d("dynamiclc", sb.toString());
            return z2;
        }
        if (this.mFirstCallBack) {
            long lastTargetBitrate = (long) (PortraitNetworkScore.getInstance().getLastTargetBitrate() >= AudioStats.AUDIO_AMPLITUDE_NONE ? PortraitNetworkScore.getInstance().getLastTargetBitrate() * 1024.0d * 1024.0d : -1.0d);
            MediaPlayer mediaPlayer = this.mVideoEngine.getMediaPlayer();
            long longOption = mediaPlayer != null ? mediaPlayer.getLongOption(171, -1L) : -1L;
            if (this.mIfStartup) {
                longOption = (long) (longOption * (this.mBeta + (this.mGamma * Math.exp(1.0d - ((this.mRebufferingTimeEarlyMs * 1.0d) / 1000.0d)))));
            }
            float f2 = (lastTargetBitrate * 1.0f) / longOption;
            int i5 = this.mRebufferingTimeEarlyMs;
            float f3 = ((i5 - j) * 1.0f) / (i5 + this.mCostTimeMaxMs);
            TTVideoEngineLog.d("dynamiclc", " targetBitrate: " + lastTargetBitrate + ", videoBitrate: " + longOption + ", rate: " + f2 + ", threshold: " + f3);
            int i6 = this.mRebufferingTimeEarlyMs;
            if (j >= i6) {
                jMin = this.mStartupDurationMinMs;
                i = 1;
            } else if (lastTargetBitrate <= 0 || longOption <= 0) {
                jMin = (long) Math.min(Math.max((1.0f - f3) * i6, this.mStartupDurationMinMs), this.mStartupDurationMaxMs);
                i = 5;
            } else if (f2 >= 1.0f) {
                jMin = this.mStartupDurationMinMs;
                i = 2;
            } else if (f2 >= 1.0f || f2 < f3) {
                jMin = (long) Math.min(Math.max((1.0f - f3) * i6, this.mStartupDurationMinMs), this.mStartupDurationMaxMs);
                i = 4;
            } else {
                jMin = (long) Math.min(Math.max((1.0f - f2) * i6, this.mStartupDurationMinMs), this.mStartupDurationMaxMs);
                i = 3;
            }
            this.mNeedBuffer = jMin;
            this.mCaseType = i;
            this.mFirstCallBack = false;
        } else {
            jMin = this.mNeedBuffer;
        }
        boolean z4 = j >= jMin;
        this.mCallbackCount++;
        if (z4) {
            TTVideoEngineLog.d("dynamiclc", " parameters:  D_min " + this.mStartupDurationMinMs + ", D_max " + this.mStartupDurationMaxMs + ", T_min " + this.mRebufferingTimeEarlyMs + ", C_max " + this.mCostTimeMaxMs);
            TTVideoEngineLog.d("dynamiclc", " start up: ifstartup " + this.mIfStartup + ", case " + this.mCaseType + ", need buf " + jMin + ", now buf " + j + ", callback count " + this.mCallbackCount);
            this.mFirstCallBack = true;
            this.mIfStartup = false;
            this.mCallbackCount = 0;
        }
        return z4;
    }
}
