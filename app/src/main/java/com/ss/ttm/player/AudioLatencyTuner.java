package com.ss.ttm.player;

import android.media.AudioTrack;
import androidx.annotation.RequiresApi;
import com.ss.ttm.utils.AVLogger;

/* loaded from: classes7.dex */
public class AudioLatencyTuner {
    private static final int STATE_LOWERING = 1;
    private static final int STATE_PRIMING = 0;
    private static final int STATE_RAISING = 2;
    private static final int STATE_STABLE = 3;
    private static final String TAG = "AudioLatencyTuner";
    private int mPreviousUnderrunCount;
    private float mSuggestedInitialSizeRate = 1.0f;
    private boolean mEnableInitialSizeAdaptFrameSize = false;
    private AudioTrack mAudioTrack = null;
    private int mOutputPcmFrameSize = 0;
    private int mInitialSize = 0;
    private int mActualSize = 0;
    private float mActualSizeRate = 1.0f;
    private boolean mEnableChangeSize = false;
    private int mChangeSizeRate = 2;
    private boolean mEnableAutoUpdateSize = false;
    private int mFramesPerBlock = 64;
    private int mPrimingThreshold = 8;
    private int mState = 0;
    private int mStableStopUpdateThresh = 0;
    private int mAutoUpdateSizeStableNum = 0;
    private int mGlobalUpdateSizeMode = 0;
    private boolean mAudioTrackWillBlock = true;
    private int mAudioTrackBlockCount = 0;

    public AudioLatencyTuner() {
        AVLogger.Debug(TAG, this, "AudioLatencyTuner log: Construct AudioLatencyTuner");
    }

    @RequiresApi(api = 24)
    private boolean incrementThreshold(int i) {
        int bufferSizeInFrames = this.mAudioTrack.getBufferSizeInFrames();
        int i2 = this.mFramesPerBlock;
        this.mActualSize = this.mAudioTrack.setBufferSizeInFrames(((bufferSizeInFrames / i2) + i) * i2) * this.mOutputPcmFrameSize;
        AVLogger.Debug(TAG, this, "AudioLatencyTuner log: Buffer size changed from " + (this.mOutputPcmFrameSize * bufferSizeInFrames) + " to " + this.mActualSize);
        return this.mActualSize == bufferSizeInFrames * this.mOutputPcmFrameSize;
    }

    public void close() {
        if (this.mGlobalUpdateSizeMode > 0 && this.mState == 3) {
            TTPlayerConfiger.setValue(74, this.mActualSize);
        }
        this.mAudioTrack = null;
    }

    public int getSuggestedInitialSize(int i, int i2, int i3, int i4) {
        int minBufferSize = (int) (AudioTrack.getMinBufferSize(i, i2, i3) * this.mSuggestedInitialSizeRate);
        if (this.mEnableInitialSizeAdaptFrameSize) {
            minBufferSize = ((minBufferSize / i4) + 1) * i4;
        }
        this.mInitialSize = minBufferSize;
        AVLogger.Debug(TAG, this, "AudioLatencyTuner log: return initialSize:" + this.mInitialSize);
        return this.mInitialSize;
    }

    public void setFloatOption(int i, float f) {
        if (i == 11) {
            this.mSuggestedInitialSizeRate = f;
        } else {
            if (i != 12) {
                return;
            }
            this.mActualSizeRate = f;
        }
    }

    public void setIntOption(int i, int i2) {
        if (i == 10) {
            this.mEnableInitialSizeAdaptFrameSize = i2 > 0;
            return;
        }
        switch (i) {
            case 13:
                this.mEnableChangeSize = i2 > 0;
                break;
            case 14:
                this.mChangeSizeRate = i2;
                break;
            case 15:
                this.mEnableAutoUpdateSize = i2 > 0;
                break;
            case 16:
                this.mPrimingThreshold = i2;
                break;
            case 17:
                this.mStableStopUpdateThresh = i2;
                break;
            case 18:
                this.mGlobalUpdateSizeMode = i2;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d0, code lost:
    
        r1 = 2;
     */
    @androidx.annotation.RequiresApi(api = 24)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int update(int r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AudioLatencyTuner.update(int, boolean):int");
    }

    @RequiresApi(api = 24)
    public int updateAudioTrack(AudioTrack audioTrack, int i) {
        if (audioTrack == null) {
            return -1;
        }
        this.mAudioTrack = audioTrack;
        this.mOutputPcmFrameSize = i;
        int value = TTPlayerConfiger.getValue(74, 0);
        if (this.mGlobalUpdateSizeMode <= 0 || value <= 0) {
            this.mActualSize = this.mAudioTrack.setBufferSizeInFrames((int) ((this.mInitialSize * this.mActualSizeRate) / this.mOutputPcmFrameSize)) * this.mOutputPcmFrameSize;
        } else {
            this.mActualSize = this.mAudioTrack.setBufferSizeInFrames(value / this.mOutputPcmFrameSize) * this.mOutputPcmFrameSize;
            if (this.mGlobalUpdateSizeMode == 2) {
                this.mState = 3;
            }
        }
        AVLogger.Debug(TAG, this, "AudioLatencyTuner log: update audioTrack:" + this.mAudioTrack + ", actualSize:" + this.mActualSize);
        return this.mActualSize;
    }
}
