package com.ss.ttm.player;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

@JNINamespace("PLAYER")
/* loaded from: classes7.dex */
public abstract class VoiceTrait extends TraitObject {
    public static final int AV_PCM_FMT_DBL = 4;
    public static final int AV_PCM_FMT_DBLP = 9;
    public static final int AV_PCM_FMT_FLT = 3;
    public static final int AV_PCM_FMT_FLTP = 8;
    public static final int AV_PCM_FMT_NONE = -1;
    public static final int AV_PCM_FMT_S16 = 1;
    public static final int AV_PCM_FMT_S16P = 6;
    public static final int AV_PCM_FMT_S32 = 2;
    public static final int AV_PCM_FMT_S32P = 7;
    public static final int AV_PCM_FMT_U8 = 0;
    public static final int AV_PCM_FMT_U8P = 5;
    public static final int Version0 = 0;

    public static class AudioFrameInfo {
        public ByteBuffer[] mBuffers;
        public int mSamples;
        public long mTimestamp;
    }

    public static class AudioMediaInfo {
        public int mBytePerSample;
        public int mChannels;
        public int mDuration;
        public int mFormat;
        public int mFrameSampleNB;
        public int mIsPacked;
        public int mSampleRate;

        @CalledByNative
        public AudioMediaInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.mSampleRate = i;
            this.mFrameSampleNB = i2;
            this.mBytePerSample = i3;
            this.mChannels = i4;
            this.mFormat = i5;
            this.mIsPacked = i6;
            this.mDuration = i7;
        }
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface Ver {
    }

    @Deprecated
    public VoiceTrait(int i, long j) {
        super(i, j);
    }

    @CalledByNative
    public abstract void audioClose();

    @CalledByNative
    public abstract void audioFlush();

    @CalledByNative
    public abstract int audioOpen(AudioMediaInfo audioMediaInfo);

    @CalledByNative
    public abstract void audioPause();

    @CalledByNative
    public abstract void audioResume();

    @CalledByNative
    public abstract int audioWrite(AudioFrameInfo audioFrameInfo);

    @CalledByNative
    public abstract int getLatency();

    @Deprecated
    public VoiceTrait(int i, int i2, long j) {
        super(i, i2, j);
    }

    public VoiceTrait(@Ver int i) {
        super(1, i, 0L);
    }
}
