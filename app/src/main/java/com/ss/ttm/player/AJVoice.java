package com.ss.ttm.player;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.SystemClock;
import androidx.annotation.RequiresApi;
import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import com.mbridge.msdk.foundation.download.Command;
import com.ss.ttm.utils.AVLogger;
import com.ss.ttm.utils.Util;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Locale;

@Keep
/* loaded from: classes7.dex */
public class AJVoice implements AudioTrack.OnPlaybackPositionUpdateListener {
    private static final int DISCONTINGUNITY_MS = 200;
    private static final int ERROR_FORMAT_ILLEGAL = -12;
    private static final int ERROR_NULL_BUFFER = -10;
    private static final int ERROR_SIZE_ILLEGAL = -11;
    private static final long FORCE_RESET_WORKAROUND_TIMEOUT_MS = 200;
    private static final int MAX_LATENCY_MS = 5000;
    private static final int MIN_LATENCY_CHECK_MS = 500;
    private static final int MS_UNIT = 1000;
    private static final long RELEASE_WORKAROUND_TIME_MS = 80;
    private static final int SDK_INT = Build.VERSION.SDK_INT;
    private static final int START_NO_SET = -1;
    private static final int S_FAIL = -1;
    private static final int S_OK = 0;
    private static final String TAG = "JAJVoice";
    private static final long TIME_UNSET = -9223372036854775807L;
    private static final int kNoSettingVolume = -1;
    private static String mDeviceName = null;
    private static boolean mNeedReleaseWorkAround = false;
    private AudioTrackPositionTracker audioTrackPositionTracker;
    private byte[] mMinBytes;
    private int mOutputPcmFrameSize;
    private long mRawPlaybackHeadWrapCount;
    private ConditionVariable mReleasingConditionVariable;
    private int mStartMediaTimeMs;
    private AudioTrack mAudioTrack = null;
    private Context mContext = null;
    private int mBlockSize = 2048;
    private int mSampleRate = DefaultEncoderProfilesProvider.DEFAULT_AUDIO_SAMPLE_RATE;
    private int mChannels = 2;
    private int mSampleBytes = 2;
    private int mSampleFormat = 0;
    private int mFrameSamples = 0;
    private AudioManager mAudioManager = null;
    private int mChannelsLayout = 0;
    private int mAudioFormat = 2;
    private float mLeftVolume = -1.0f;
    private int mMaxVolume = 0;
    private volatile boolean mStoped = true;
    private int mSerial = -1;
    private Method getLatencyMethod = null;
    private int mTrackBufferSize = 0;
    private int mLatencyMs = 0;
    private int mBufferSizeMs = 0;
    private long mLastGetLatencyMs = 0;
    private long mWrittenPcmBytes = 0;
    private long lastRawPlaybackHeadPosition = 0;
    private long forceResetWorkaroundTimeMs = -9223372036854775807L;
    private long mStartTime = 0;
    private int mStreamType = 3;
    private int mEnableAudioTrackSmoothClock = 0;
    private int mSessionId = -1;
    private int mContentType = -1;
    private ByteBuffer mPCMFrameBuffer = null;
    private boolean mUseDirectBuffer = false;
    private int mCalibrationType = 0;
    private AudioTrackPool mAudioTrackPool = null;
    private boolean mEnableAudioTrackPool = false;
    private boolean mForceReleaseAudioTrackByPool = false;
    private int mUsedCount = 0;
    private int mErrorOccurred = 0;
    private int mAudioPerformanceMode = 0;
    private boolean mEnableWriteNonBlocking = false;
    private int mMuteOptType = 0;
    private VolumeKeyReceiver mVolumeReceiver = null;
    private boolean mIsSysMute = false;
    private int mDirectBufferSize = 0;
    private boolean mIsSetVolume = false;
    private boolean mEnableFixAudioTrackFlush = false;
    private boolean mEnableAudioTrackCreateOpt = false;
    private AudioLatencyTuner mAudioLatencyTuner = null;
    private int mAvailableSize = -1;

    @Keep
    private long mNativeObject = 0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AJVoiceOptionDef {
    }

    public class VolumeKeyReceiver extends BroadcastReceiver {
        public VolumeKeyReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", 0);
            if (AJVoice.this.mIsSysMute && intExtra > 0) {
                AJVoice.this.mIsSysMute = false;
                AJVoice._onSysVolumeChange(AJVoice.this.mNativeObject, 0);
            } else {
                if (AJVoice.this.mIsSysMute || intExtra != 0) {
                    return;
                }
                AJVoice.this.mIsSysMute = true;
                AJVoice._onSysVolumeChange(AJVoice.this.mNativeObject, 1);
            }
        }
    }

    @CalledByNative
    public AJVoice() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AVLogger.InfoTrackLife(TAG, this, "JAJVoice#^");
        this.mStartMediaTimeMs = -1;
        if (mDeviceName == null) {
            String str = Build.DEVICE;
            mDeviceName = str;
            if (str.equals("OnePlus6T")) {
                AVLogger.Debug(TAG, this, "device need workaround");
                mNeedReleaseWorkAround = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void _onSysVolumeChange(long j, int i);

    private AudioTrack createAudioTrack() {
        int i = Util.SDK_INT;
        return (i < 26 || (this.mAudioPerformanceMode == 0 && !this.mEnableAudioTrackCreateOpt)) ? (i < 21 || (this.mAudioPerformanceMode == 0 && !this.mEnableAudioTrackCreateOpt)) ? createAudioTrackV9() : createAudioTrackV21() : createAudioTrackV26();
    }

    @RequiresApi(api = 21)
    @SuppressLint({"WrongConstant"})
    private AudioTrack createAudioTrackV21() {
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        builder.setLegacyStreamType(this.mStreamType);
        int i = this.mContentType;
        if (i != -1) {
            builder.setContentType(i);
        }
        if (this.mAudioPerformanceMode == 1) {
            builder.setFlags(256);
        }
        AudioAttributes audioAttributesBuild = builder.build();
        AudioFormat audioFormatBuild = new AudioFormat.Builder().setChannelMask(this.mChannelsLayout).setEncoding(this.mAudioFormat).setSampleRate(this.mSampleRate).build();
        int i2 = this.mTrackBufferSize;
        int i3 = this.mSessionId;
        if (i3 == -1) {
            i3 = 0;
        }
        return new AudioTrack(audioAttributesBuild, audioFormatBuild, i2, 1, i3);
    }

    @RequiresApi(api = 26)
    @SuppressLint({"WrongConstant", Command.HTTP_HEADER_RANGE})
    private AudioTrack createAudioTrackV26() throws IllegalArgumentException {
        AudioTrack.Builder builder = new AudioTrack.Builder();
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setUsage(1);
        int i = this.mContentType;
        if (i == -1) {
            i = 3;
        }
        AudioTrack.Builder bufferSizeInBytes = builder.setAudioAttributes(usage.setContentType(i).setLegacyStreamType(this.mStreamType).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(this.mAudioFormat).setSampleRate(this.mSampleRate).setChannelMask(this.mChannelsLayout).build()).setBufferSizeInBytes(this.mTrackBufferSize);
        int i2 = this.mSessionId;
        if (i2 == -1) {
            i2 = 0;
        }
        return bufferSizeInBytes.setSessionId(i2).setPerformanceMode(this.mAudioPerformanceMode).build();
    }

    private AudioTrack createAudioTrackV9() {
        return this.mSessionId == -1 ? new AudioTrack(this.mStreamType, this.mSampleRate, this.mChannelsLayout, this.mAudioFormat, this.mTrackBufferSize, 1) : new AudioTrack(this.mStreamType, this.mSampleRate, this.mChannelsLayout, this.mAudioFormat, this.mTrackBufferSize, 1, this.mSessionId);
    }

    public static int getAudioTrackChannelConfig(int i) {
        switch (i) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                return 6396;
            default:
                return 0;
        }
    }

    public static int getPcmFrameSize(int i, int i2) {
        if (i == 2) {
            return i2 * 2;
        }
        if (i == 3) {
            return i2;
        }
        throw new IllegalArgumentException();
    }

    private long getPlaybackBytes() {
        return getPlaybackHeadPosition() * getPcmFrameSize(this.mAudioFormat, this.mChannels);
    }

    private long getPlaybackHeadPosition() {
        int playState = this.mAudioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = this.mAudioTrack.getPlaybackHeadPosition() & 4294967295L;
        if (playbackHeadPosition == 0 && this.lastRawPlaybackHeadPosition > 0 && playState == 3) {
            if (this.forceResetWorkaroundTimeMs == -9223372036854775807L) {
                this.forceResetWorkaroundTimeMs = SystemClock.elapsedRealtime();
            }
            return this.lastRawPlaybackHeadPosition;
        }
        this.forceResetWorkaroundTimeMs = -9223372036854775807L;
        this.lastRawPlaybackHeadPosition = playbackHeadPosition;
        return playbackHeadPosition;
    }

    private long getPlaybackHeadPositionV2() {
        int playState = this.mAudioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = this.mAudioTrack.getPlaybackHeadPosition() & 4294967295L;
        if (Util.SDK_INT <= 29) {
            if (playbackHeadPosition == 0 && this.lastRawPlaybackHeadPosition > 0 && playState == 3) {
                if (this.forceResetWorkaroundTimeMs == -9223372036854775807L) {
                    this.forceResetWorkaroundTimeMs = SystemClock.elapsedRealtime();
                }
                return this.lastRawPlaybackHeadPosition;
            }
            this.forceResetWorkaroundTimeMs = -9223372036854775807L;
        }
        if (this.lastRawPlaybackHeadPosition > playbackHeadPosition) {
            this.mRawPlaybackHeadWrapCount++;
        }
        this.lastRawPlaybackHeadPosition = playbackHeadPosition;
        return playbackHeadPosition + (this.mRawPlaybackHeadWrapCount << 32);
    }

    private long getPlaybackPositionMs() {
        return (getPlaybackHeadPosition() * 1000) / this.mSampleRate;
    }

    private long getWrittenDurationMs() {
        return ((this.mWrittenPcmBytes / getPcmFrameSize(this.mAudioFormat, this.mChannels)) * 1000) / this.mSampleRate;
    }

    private int initAudioTrack() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.mEnableAudioTrackPool) {
            AudioTrackBuffer reuseAudioTrack = this.mAudioTrackPool.getReuseAudioTrack(this.mStreamType, this.mSampleRate, this.mChannelsLayout, this.mAudioFormat, this.mTrackBufferSize, this.mSessionId, this.mContentType, this.mFrameSamples);
            if (reuseAudioTrack != null) {
                this.mAudioTrack = reuseAudioTrack.AudioTrack;
                this.mUsedCount = reuseAudioTrack.usedCount;
            }
            AVLogger.Debug(TAG, this, "AudioTrackPool log: initAudioTrack, try get reuse AudioTrack: " + this.mAudioTrack);
        }
        if (this.mAudioTrack == null) {
            try {
                this.mAudioTrack = createAudioTrack();
                if (this.mEnableAudioTrackPool) {
                    this.mUsedCount = 0;
                    AVLogger.Debug(TAG, this, "AudioTrackPool log: create new AudioTrack:" + this.mAudioTrack);
                }
            } catch (Throwable th) {
                AVLogger.Error(TAG, this, "create audio track failed ,detail = " + th);
                return -1;
            }
        }
        AudioLatencyTuner audioLatencyTuner = this.mAudioLatencyTuner;
        if (audioLatencyTuner != null) {
            this.mTrackBufferSize = audioLatencyTuner.updateAudioTrack(this.mAudioTrack, this.mOutputPcmFrameSize);
        } else if (this.mCalibrationType > 0) {
            this.mTrackBufferSize = this.mAudioTrack.getBufferSizeInFrames() * this.mOutputPcmFrameSize;
        }
        if (this.mAudioTrack.getState() == 1) {
            return 0;
        }
        try {
            this.mAudioTrack.release();
            this.mAudioTrack = null;
            AudioLatencyTuner audioLatencyTuner2 = this.mAudioLatencyTuner;
            if (audioLatencyTuner2 != null) {
                audioLatencyTuner2.close();
            }
            AVLogger.Error(TAG, this, "create audiotrack but failed to initialize");
            return -3;
        } catch (Exception unused) {
            this.mAudioTrack = null;
            AudioLatencyTuner audioLatencyTuner3 = this.mAudioLatencyTuner;
            if (audioLatencyTuner3 != null) {
                audioLatencyTuner3.close();
            }
            AVLogger.Error(TAG, this, "create audiotrack but failed to initialize");
            return -3;
        } catch (Throwable unused2) {
            this.mAudioTrack = null;
            AudioLatencyTuner audioLatencyTuner4 = this.mAudioLatencyTuner;
            if (audioLatencyTuner4 != null) {
                audioLatencyTuner4.close();
            }
            AVLogger.Error(TAG, this, "create audiotrack but failed to initialize");
            return -3;
        }
    }

    private boolean needsReset() {
        return this.forceResetWorkaroundTimeMs != -9223372036854775807L && this.mWrittenPcmBytes > 0 && SystemClock.elapsedRealtime() - this.forceResetWorkaroundTimeMs >= FORCE_RESET_WORKAROUND_TIMEOUT_MS;
    }

    private int reconfigure() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Context context = this.mContext;
        if (context != null) {
            this.mAudioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            this.mMaxVolume = audioManager.getStreamMaxVolume(this.mStreamType);
            if (this.mMuteOptType == 2) {
                boolean z = getVolume() == 0.0f;
                this.mIsSysMute = z;
                if (z) {
                    _onSysVolumeChange(this.mNativeObject, 1);
                }
                this.mVolumeReceiver = new VolumeKeyReceiver();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                this.mContext.registerReceiver(this.mVolumeReceiver, intentFilter);
            }
        }
        int audioTrackChannelConfig = getAudioTrackChannelConfig(this.mChannels);
        this.mChannelsLayout = audioTrackChannelConfig;
        if (audioTrackChannelConfig == 0) {
            AVLogger.Debug(TAG, this, String.format(Locale.US, "not supoort channel:%d", Integer.valueOf(this.mChannels)));
            return -1;
        }
        int i = this.mSampleBytes;
        if (i == 1) {
            this.mAudioFormat = 3;
        } else {
            if (i != 2) {
                AVLogger.Debug(TAG, this, String.format(Locale.US, "not supoort format:%d", Integer.valueOf(i)));
                return -12;
            }
            this.mAudioFormat = 2;
        }
        AudioLatencyTuner audioLatencyTuner = this.mAudioLatencyTuner;
        if (audioLatencyTuner != null) {
            this.mTrackBufferSize = audioLatencyTuner.getSuggestedInitialSize(this.mSampleRate, audioTrackChannelConfig, this.mAudioFormat, this.mBlockSize);
        } else {
            int minBufferSize = AudioTrack.getMinBufferSize(this.mSampleRate, audioTrackChannelConfig, this.mAudioFormat);
            if (minBufferSize <= 0) {
                AVLogger.Error(TAG, this, "getMinBufferSize failed, trace: sampleRate = " + this.mSampleRate + ", mChannelsLayout = " + this.mChannelsLayout + ", mAudioFormat = " + this.mAudioFormat);
                return minBufferSize;
            }
            this.mTrackBufferSize = minBufferSize;
        }
        this.mDirectBufferSize = this.mTrackBufferSize;
        if (this.mEnableWriteNonBlocking) {
            this.mDirectBufferSize = this.mBlockSize;
        }
        boolean z2 = this.mUseDirectBuffer;
        if (!z2 || Util.SDK_INT < 21) {
            try {
                this.mMinBytes = new byte[this.mDirectBufferSize];
            } catch (OutOfMemoryError unused) {
                AVLogger.Error(TAG, this, "out of memory error when new audio buffer for audiotrack");
                return -10;
            }
        }
        if (z2 && this.mPCMFrameBuffer == null) {
            try {
                this.mPCMFrameBuffer = ByteBuffer.allocateDirect(this.mDirectBufferSize);
            } catch (Exception unused2) {
                AVLogger.Error(TAG, this, "out of memory error when new audio buffer for audiotrack");
                return -10;
            }
        }
        int pcmFrameSize = getPcmFrameSize(this.mAudioFormat, this.mChannels);
        this.mOutputPcmFrameSize = pcmFrameSize;
        this.mBufferSizeMs = ((this.mTrackBufferSize / pcmFrameSize) * 1000) / this.mSampleRate;
        AVLogger.Debug(TAG, this, String.format(Locale.US, "mNativeObject:%d,mBlockSize:%d,mSampleRate:%d,mChannels:%d,mSampBit:%d,minBufSize:%d,mFrameSamples:%d,format:%d", Long.valueOf(this.mNativeObject), Integer.valueOf(this.mBlockSize), Integer.valueOf(this.mSampleRate), Integer.valueOf(this.mChannelsLayout), Integer.valueOf(this.mSampleBytes), Integer.valueOf(this.mTrackBufferSize), Integer.valueOf(this.mFrameSamples), Integer.valueOf(this.mAudioFormat)));
        this.mRawPlaybackHeadWrapCount = 0L;
        return initAudioTrack();
    }

    private int reset() {
        this.mWrittenPcmBytes = 0L;
        this.mLatencyMs = 0;
        this.forceResetWorkaroundTimeMs = -9223372036854775807L;
        this.mLastGetLatencyMs = 0L;
        this.lastRawPlaybackHeadPosition = 0L;
        this.mLeftVolume = -1.0f;
        this.mAvailableSize = -1;
        if (this.mEnableAudioTrackPool && !this.mForceReleaseAudioTrackByPool) {
            AVLogger.Debug(TAG, this, "AudioTrackPool log: reset try pushback AudioTrack: " + this.mAudioTrack);
            try {
                this.mAudioTrack.stop();
            } catch (Throwable th) {
                th.printStackTrace();
                this.mForceReleaseAudioTrackByPool = true;
            }
            if (this.mAudioTrackPool.pushAudioTrackBack(new AudioTrackBuffer(this.mAudioTrack, this.mStreamType, this.mSampleRate, this.mChannelsLayout, this.mAudioFormat, this.mTrackBufferSize, this.mSessionId, this.mContentType, this.mFrameSamples, this.mUsedCount)) == 0) {
                this.mAudioTrack = null;
            }
        }
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null) {
            this.mAudioTrack = null;
            AudioLatencyTuner audioLatencyTuner = this.mAudioLatencyTuner;
            if (audioLatencyTuner != null) {
                audioLatencyTuner.close();
            }
            try {
                audioTrack.flush();
                audioTrack.release();
            } catch (Exception unused) {
            }
        }
        return reconfigure();
    }

    @CalledByNative
    public void close() throws IllegalAccessException, InterruptedException, IllegalArgumentException, InvocationTargetException {
        VolumeKeyReceiver volumeKeyReceiver;
        Context context;
        if (this.mEnableAudioTrackPool && !this.mForceReleaseAudioTrackByPool) {
            if (this.mAudioTrackPool.pushAudioTrackBack(new AudioTrackBuffer(this.mAudioTrack, this.mStreamType, this.mSampleRate, this.mChannelsLayout, this.mAudioFormat, this.mTrackBufferSize, this.mSessionId, this.mContentType, this.mFrameSamples, this.mUsedCount)) == 0) {
                this.mAudioTrack = null;
            }
        }
        if (this.mAudioTrack != null) {
            AudioLatencyTuner audioLatencyTuner = this.mAudioLatencyTuner;
            if (audioLatencyTuner != null) {
                audioLatencyTuner.close();
            }
            final AudioTrack audioTrack = this.mAudioTrack;
            this.mAudioTrack = null;
            try {
                AVThreadPool.addTask(new Runnable() { // from class: com.ss.ttm.player.AJVoice.1
                    @Override // java.lang.Runnable
                    public void run() throws IllegalAccessException, InterruptedException, IllegalArgumentException, InvocationTargetException {
                        AVLogger.Debug(AJVoice.TAG, this, "start release task");
                        AJVoice.this.releaseTrack(audioTrack);
                    }
                });
            } catch (Throwable th) {
                AVLogger.Warn(TAG, this, "create close thread fail = " + th);
                releaseTrack(audioTrack);
            }
        }
        if (this.mMuteOptType == 2 && (volumeKeyReceiver = this.mVolumeReceiver) != null && (context = this.mContext) != null) {
            context.unregisterReceiver(volumeKeyReceiver);
        }
        AVLogger.InfoTrackLife(TAG, this, "JAJVoice#$");
    }

    @CalledByNative
    public void flush() {
        try {
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            if (audioTrackPositionTracker != null) {
                audioTrackPositionTracker.reset();
            }
            this.mStartMediaTimeMs = -1;
            if (this.mCalibrationType >= 1) {
                this.lastRawPlaybackHeadPosition = 0L;
                this.mRawPlaybackHeadWrapCount = 0L;
            }
            this.mAudioTrack.flush();
            this.mAvailableSize = -1;
            if (this.mWrittenPcmBytes > 0) {
                this.mWrittenPcmBytes = 0L;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            this.mForceReleaseAudioTrackByPool = true;
        }
    }

    @CalledByNative
    public void flushAndStop() throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AVLogger.Debug(TAG, this, "flushAndStop");
        this.mStoped = true;
        this.mWrittenPcmBytes = 0L;
        this.forceResetWorkaroundTimeMs = -9223372036854775807L;
        this.mLatencyMs = 0;
        this.mLastGetLatencyMs = 0L;
        this.lastRawPlaybackHeadPosition = 0L;
        this.mRawPlaybackHeadWrapCount = 0L;
        this.mStartMediaTimeMs = -1;
        this.mLeftVolume = -1.0f;
        this.mNativeObject = 0L;
        this.mContext = null;
        try {
            AudioTrack audioTrack = this.mAudioTrack;
            if (audioTrack != null) {
                audioTrack.stop();
            }
        } catch (Exception e) {
            AVLogger.Warn(TAG, this, "flushAndStop failed: " + e);
            this.mErrorOccurred = 1;
        }
    }

    public void flushV2() {
        boolean z;
        try {
            this.mStartMediaTimeMs = -1;
            this.lastRawPlaybackHeadPosition = 0L;
            this.mRawPlaybackHeadWrapCount = 0L;
            if (this.mAudioTrack.getPlayState() == 3) {
                this.mAudioTrack.pause();
                z = true;
            } else {
                z = false;
            }
            this.mAudioTrack.flush();
            if (z && this.mAudioTrack.getPlayState() != 3) {
                this.mAudioTrack.play();
            }
            if (this.mWrittenPcmBytes > 0) {
                this.mWrittenPcmBytes = 0L;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            this.mForceReleaseAudioTrackByPool = true;
        }
    }

    @CalledByNative
    public int getAvailableBufferSize() {
        if (this.mAvailableSize < 0) {
            this.mAvailableSize = this.mTrackBufferSize - ((int) (this.mWrittenPcmBytes - (getPlaybackHeadPositionV2() * this.mOutputPcmFrameSize)));
        }
        return this.mAvailableSize;
    }

    @CalledByNative
    public String getCurrentAudioOutputDeviceName() {
        AudioDeviceInfo routedDevice;
        AudioTrack audioTrack = this.mAudioTrack;
        return (audioTrack == null || (routedDevice = audioTrack.getRoutedDevice()) == null) ? "" : routedDevice.getProductName().toString();
    }

    @CalledByNative
    public int getCurrentAudioOutputDeviceType() {
        AudioDeviceInfo routedDevice;
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack == null || (routedDevice = audioTrack.getRoutedDevice()) == null) {
            return 0;
        }
        return routedDevice.getType();
    }

    @CalledByNative
    public int getCurrentPositionMs() {
        AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
        if (audioTrackPositionTracker != null) {
            return this.mStartMediaTimeMs + ((int) (audioTrackPositionTracker.getCurrentPositionUs(false) / 1000));
        }
        return 0;
    }

    @CalledByNative
    public int getEOSDelayMs() {
        return (int) ((getWrittenDurationMs() - getPlaybackPositionMs()) + (getLatency() > 0 ? this.mLatencyMs - this.mBufferSizeMs : 0L));
    }

    @CalledByNative
    public int getErrorOccurred() {
        return this.mErrorOccurred;
    }

    @CalledByNative
    public int getLatency() {
        if (this.mCalibrationType == 0) {
            getPlaybackHeadPosition();
        }
        if (this.getLatencyMethod != null) {
            long jNanoTime = System.nanoTime() / 1000000;
            if (jNanoTime - this.mLastGetLatencyMs > 500) {
                try {
                    int iIntValue = ((Integer) this.getLatencyMethod.invoke(this.mAudioTrack, null)).intValue();
                    this.mLatencyMs = iIntValue;
                    int iMax = Math.max(iIntValue, 0);
                    this.mLatencyMs = iMax;
                    if (iMax > 5000) {
                        AVLogger.Warn(TAG, this, "Ignoring impossibly large audio latency: " + this.mLatencyMs);
                        this.mLatencyMs = 0;
                    }
                } catch (Exception unused) {
                    this.getLatencyMethod = null;
                }
                this.mLastGetLatencyMs = jNanoTime;
            }
        }
        return this.mLatencyMs;
    }

    @CalledByNative
    public int getMaxVolume() {
        AVLogger.d("ttmn", "getMaxVolume:" + this.mMaxVolume);
        return this.mMaxVolume;
    }

    @CalledByNative
    public ByteBuffer getPCMFrameBuffer() {
        return this.mPCMFrameBuffer;
    }

    @CalledByNative
    public int getSessionId() {
        AudioTrack audioTrack;
        int i = this.mSessionId;
        return (i != -1 || (audioTrack = this.mAudioTrack) == null) ? i : audioTrack.getAudioSessionId();
    }

    @CalledByNative
    public int getTrackBufferSize() {
        return this.mTrackBufferSize;
    }

    @CalledByNative
    public int getUnderRunCount() {
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null) {
            return audioTrack.getUnderrunCount();
        }
        return -1;
    }

    @CalledByNative
    public float getVolume() {
        int streamMaxVolume;
        AudioManager audioManager;
        int streamVolume = 0;
        if (this.mLeftVolume != -1.0f || (audioManager = this.mAudioManager) == null) {
            streamMaxVolume = 0;
        } else {
            try {
                streamMaxVolume = audioManager.getStreamMaxVolume(this.mStreamType);
                try {
                    streamVolume = this.mAudioManager.getStreamVolume(this.mStreamType);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
        }
        if (streamVolume >= 0) {
            return streamVolume;
        }
        if (streamMaxVolume > 0) {
            return streamMaxVolume / 4;
        }
        return 10.0f;
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onMarkerReached(AudioTrack audioTrack) {
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onPeriodicNotification(AudioTrack audioTrack) {
    }

    @CalledByNative
    public int open(long j, Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.mEnableAudioTrackPool) {
            this.mAudioTrackPool = AudioTrackPool.getInstance();
        }
        this.mNativeObject = j;
        AVLogger.Debug(TAG, this, String.format(Locale.US, "native object:%d", Long.valueOf(j)));
        this.mContext = context;
        int iReconfigure = reconfigure();
        if (iReconfigure == 0) {
            float f = this.mLeftVolume;
            if (f != -1.0f) {
                setVolume(f, f);
            }
            try {
                this.getLatencyMethod = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        return iReconfigure;
    }

    @CalledByNative
    public void pause() {
        try {
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            if (audioTrackPositionTracker != null) {
                audioTrackPositionTracker.pause();
            }
            this.mAudioTrack.pause();
        } catch (Throwable th) {
            th.printStackTrace();
            this.mForceReleaseAudioTrackByPool = true;
            this.mErrorOccurred = 1;
        }
    }

    @CalledByNative
    public int reconfigPCMFrameBuffer() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i;
        if (!this.mUseDirectBuffer || (i = this.mDirectBufferSize) <= 0) {
            return 0;
        }
        try {
            this.mPCMFrameBuffer = ByteBuffer.allocateDirect(i);
            return 0;
        } catch (Exception unused) {
            AVLogger.Error(TAG, this, "out of memory error when new audio buffer for audiotrack");
            return -10;
        }
    }

    public void releaseTrack(AudioTrack audioTrack) throws IllegalAccessException, InterruptedException, IllegalArgumentException, InvocationTargetException {
        if (audioTrack == null) {
            return;
        }
        try {
            if (mNeedReleaseWorkAround) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.mStartTime;
                if (jElapsedRealtime <= RELEASE_WORKAROUND_TIME_MS) {
                    Thread.sleep(RELEASE_WORKAROUND_TIME_MS - jElapsedRealtime);
                }
            }
        } catch (Exception unused) {
        }
        try {
            audioTrack.release();
        } catch (Exception e) {
            AVLogger.Warn(TAG, this, "release in invalid state = " + e);
        }
    }

    @CalledByNative
    public void resetQueue() {
        if (this.mEnableAudioTrackPool) {
            this.mAudioTrackPool.resetQueue();
        }
    }

    @CalledByNative
    public void resume() {
        try {
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            if (audioTrackPositionTracker != null) {
                AudioTrack audioTrack = this.mAudioTrack;
                int i = this.mAudioFormat;
                audioTrackPositionTracker.setAudioTrack(audioTrack, i, getPcmFrameSize(i, this.mChannels), this.mTrackBufferSize);
                this.audioTrackPositionTracker.start();
            }
            this.mAudioTrack.play();
        } catch (Throwable th) {
            th.printStackTrace();
            this.mForceReleaseAudioTrackByPool = true;
            this.mErrorOccurred = 1;
        }
    }

    @CalledByNative
    public void setContentType(int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AVLogger.Debug(TAG, this, "setContentType contentType=" + i);
        this.mContentType = i;
        if (reset() == 0) {
            start();
        }
    }

    @CalledByNative
    public void setFloatOption(int i, float f) {
        AudioLatencyTuner audioLatencyTuner;
        AVLogger.Debug(TAG, this, "setAjvoiceOption, key:" + i + ", value:" + f);
        if (i != 11) {
            if (i == 12 && (audioLatencyTuner = this.mAudioLatencyTuner) != null) {
                audioLatencyTuner.setFloatOption(i, f);
                return;
            }
            return;
        }
        AudioLatencyTuner audioLatencyTuner2 = this.mAudioLatencyTuner;
        if (audioLatencyTuner2 != null) {
            audioLatencyTuner2.setFloatOption(i, f);
        }
    }

    @CalledByNative
    public void setIntOption(int i, int i2) {
        AVLogger.Debug(TAG, this, "setAjvoiceOption, key:" + i + ", value:" + i2);
        switch (i) {
            case 1:
                if (Util.SDK_INT >= 21) {
                    this.mEnableAudioTrackSmoothClock = i2;
                    if (i2 > 0) {
                        this.audioTrackPositionTracker = new AudioTrackPositionTracker(null);
                        this.mReleasingConditionVariable = new ConditionVariable(true);
                        break;
                    }
                }
                break;
            case 2:
                this.mCalibrationType = i2;
                break;
            case 3:
                this.mEnableAudioTrackCreateOpt = i2 > 0;
                break;
            case 4:
                this.mEnableWriteNonBlocking = i2 > 0;
                break;
            case 5:
                this.mEnableAudioTrackPool = i2 > 0;
                break;
            case 6:
                this.mEnableFixAudioTrackFlush = i2 > 0;
                break;
            case 7:
                this.mMuteOptType = i2;
                break;
            case 8:
                if (i2 >= 0 && i2 <= 2) {
                    this.mAudioPerformanceMode = i2;
                    break;
                }
                break;
            case 9:
                this.mAudioLatencyTuner = new AudioLatencyTuner();
                break;
            case 10:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                AudioLatencyTuner audioLatencyTuner = this.mAudioLatencyTuner;
                if (audioLatencyTuner != null) {
                    audioLatencyTuner.setIntOption(i, i2);
                    break;
                }
                break;
        }
    }

    @CalledByNative
    public void setPlayerHandler(long j, Context context) {
        this.mNativeObject = j;
        this.mContext = context;
        if (this.mIsSetVolume) {
            setTrackVolume(1.0f, 1.0f);
            this.mIsSetVolume = false;
        }
    }

    @CalledByNative
    public void setSampleInfo(int i, int i2, int i3, int i4, int i5, int i6) {
        this.mSampleRate = i2;
        this.mChannels = i3;
        this.mBlockSize = i4;
        this.mSampleBytes = i6;
        this.mSampleFormat = i;
        this.mFrameSamples = i5;
        AVLogger.Debug(TAG, this, "mBlockSize:" + this.mBlockSize);
    }

    @CalledByNative
    public void setSessionId(int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AVLogger.Debug(TAG, this, "setSessionId : " + i);
        this.mSessionId = i;
        if (reset() == 0) {
            start();
        }
    }

    @CalledByNative
    public void setStreamType(int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AVLogger.Debug(TAG, this, "set Stream type : " + i);
        this.mStreamType = i;
        if (reset() == 0) {
            start();
        }
    }

    @CalledByNative
    public void setTrackVolume(float f, float f2) {
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null) {
            if (f != 1.0f || f2 != 1.0f) {
                this.mIsSetVolume = true;
                this.mForceReleaseAudioTrackByPool = true;
            }
            if (SDK_INT < 21) {
                audioTrack.setStereoVolume(f, f2);
            } else {
                audioTrack.setVolume(f);
            }
        }
    }

    @CalledByNative
    public void setUseDirectBuffer(boolean z) {
        AVLogger.Debug(TAG, this, "useDirectBuffer: " + z);
        this.mUseDirectBuffer = z;
    }

    @CalledByNative
    public void setVolume(float f, float f2) {
        AudioTrack audioTrack;
        try {
            int i = this.mMaxVolume;
            if (i < f) {
                f = i;
            }
            if (f2 != -1048575.0f || (audioTrack = this.mAudioTrack) == null) {
                AudioManager audioManager = this.mAudioManager;
                if (audioManager != null) {
                    audioManager.setStreamVolume(this.mStreamType, (int) f, 0);
                }
            } else {
                this.mForceReleaseAudioTrackByPool = true;
                audioTrack.setStereoVolume(f, f2);
            }
            this.mLeftVolume = f;
        } catch (Exception unused) {
        }
    }

    @CalledByNative
    public int start() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AVLogger.Debug(TAG, this, "start--->");
        if (this.mAudioTrack == null) {
            AVLogger.Error(TAG, this, "audiotrack start before created");
            return -2;
        }
        this.mStoped = false;
        try {
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            if (audioTrackPositionTracker != null) {
                AudioTrack audioTrack = this.mAudioTrack;
                int i = this.mAudioFormat;
                audioTrackPositionTracker.setAudioTrack(audioTrack, i, getPcmFrameSize(i, this.mChannels), this.mTrackBufferSize);
            }
            this.mAudioTrack.play();
            this.mSerial = -1;
            AVLogger.Debug(TAG, this, "end---->");
            if (mNeedReleaseWorkAround) {
                this.mStartTime = SystemClock.elapsedRealtime();
            }
            return 0;
        } catch (Throwable th) {
            AVLogger.Error(TAG, this, "audioTrack start failed = " + th);
            this.mForceReleaseAudioTrackByPool = true;
            this.mErrorOccurred = 1;
            return -3;
        }
    }

    @CalledByNative
    public void stop() {
        AVLogger.Debug(TAG, this, "stop");
        if (this.mStoped) {
            return;
        }
        this.mStoped = true;
        try {
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            if (audioTrackPositionTracker != null) {
                audioTrackPositionTracker.pause();
            }
            if (this.mEnableAudioTrackPool) {
                this.mAudioTrack.stop();
            } else {
                this.mAudioTrack.pause();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            this.mForceReleaseAudioTrackByPool = true;
            this.mErrorOccurred = 1;
        }
        AVLogger.Debug(TAG, this, "stop");
    }

    @CalledByNative
    public int write(byte[] bArr, int i, int i2, int i3) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        if (bArr == null || bArr.length == 0) {
            AVLogger.Error(TAG, this, "buffer is nullpoint");
            return -10;
        }
        int iStart = 0;
        if (this.mStoped) {
            return 0;
        }
        if (this.mSerial != i3) {
            this.mSerial = i3;
            if (this.mWrittenPcmBytes > 0) {
                if (this.mEnableFixAudioTrackFlush) {
                    flushV2();
                } else {
                    this.mAudioTrack.flush();
                }
            }
            z = true;
        } else {
            z = false;
        }
        try {
            int iWrite = this.mEnableWriteNonBlocking ? this.mAudioTrack.write(bArr, i, i2, 1) : this.mAudioTrack.write(bArr, i, i2);
            if (iWrite < 0) {
                AVLogger.Error(TAG, this, "write failed : ret: " + iWrite + ", size = " + i2);
                this.mForceReleaseAudioTrackByPool = true;
                this.mErrorOccurred = 1;
                return iWrite;
            }
            this.mWrittenPcmBytes += iWrite;
            this.mAvailableSize = -1;
            AudioLatencyTuner audioLatencyTuner = this.mAudioLatencyTuner;
            if (audioLatencyTuner != null) {
                this.mTrackBufferSize = audioLatencyTuner.update(getAvailableBufferSize(), z);
            }
            if (needsReset() && reset() == 0) {
                iStart = start();
            }
            return iStart == 0 ? iWrite : iStart;
        } catch (Exception e) {
            AVLogger.Debug(TAG, this, "write fail = " + e);
            e.printStackTrace();
            this.mForceReleaseAudioTrackByPool = true;
            this.mErrorOccurred = 1;
            return -1;
        }
    }

    @CalledByNative
    @RequiresApi(api = 21)
    public int write(byte[] bArr, int i, int i2, int i3, long j) throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (bArr == null || bArr.length == 0) {
            AVLogger.Error(TAG, this, "buffer is nullpoint");
            return -10;
        }
        int iStart = 0;
        if (this.mStoped) {
            return 0;
        }
        if (this.mSerial != i3) {
            this.mSerial = i3;
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            if (audioTrackPositionTracker == null || this.mReleasingConditionVariable == null) {
                if (this.mWrittenPcmBytes > 0) {
                    if (this.mEnableFixAudioTrackFlush) {
                        flushV2();
                    } else {
                        this.mAudioTrack.flush();
                    }
                }
            } else if (this.mWrittenPcmBytes > 0) {
                if (audioTrackPositionTracker.isPlaying()) {
                    this.mAudioTrack.pause();
                }
                this.audioTrackPositionTracker.reset();
                this.mStartMediaTimeMs = -1;
                this.mReleasingConditionVariable.close();
                this.mWrittenPcmBytes = 0L;
                final AudioTrack audioTrack = this.mAudioTrack;
                this.mAudioTrack = null;
                AVThreadPool.addTask(new Runnable() { // from class: com.ss.ttm.player.AJVoice.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AVLogger.Debug(AJVoice.TAG, this, "release old track");
                            audioTrack.flush();
                            audioTrack.release();
                            AVLogger.Debug(AJVoice.TAG, this, "release old track done");
                        } finally {
                            if (AJVoice.this.mReleasingConditionVariable != null) {
                                AJVoice.this.mReleasingConditionVariable.open();
                            }
                        }
                    }
                });
                this.mReleasingConditionVariable.block();
                reconfigure();
                start();
                this.mSerial = i3;
            }
        }
        int i4 = this.mStartMediaTimeMs;
        if (i4 == -1) {
            this.mStartMediaTimeMs = (int) Math.max(0L, j);
        } else {
            long writtenDurationMs = i4 + getWrittenDurationMs();
            if (Math.abs(writtenDurationMs - j) > FORCE_RESET_WORKAROUND_TIMEOUT_MS) {
                AVLogger.Error(TAG, this, "Discontinuity detected [expected " + writtenDurationMs + ", got " + j + "]");
                this.mStartMediaTimeMs = (int) (((long) this.mStartMediaTimeMs) + (j - writtenDurationMs));
            }
        }
        try {
            int iWrite = this.mAudioTrack.write(bArr, i, i2);
            if (iWrite < 0) {
                AVLogger.Error(TAG, this, "write failed : ret: " + iWrite + ", size = " + i2);
                this.mErrorOccurred = 1;
                return iWrite;
            }
            this.mWrittenPcmBytes += iWrite;
            if (needsReset() && reset() == 0) {
                iStart = start();
                this.mSerial = i3;
            }
            return iStart == 0 ? iWrite : iStart;
        } catch (Exception e) {
            AVLogger.Debug(TAG, this, "write fail = " + e);
            e.printStackTrace();
            this.mErrorOccurred = 1;
            return -1;
        }
    }

    @SuppressLint({"NewApi"})
    public int write(ByteBuffer byteBuffer, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (byteBuffer == null) {
            AVLogger.Error(TAG, this, "buffer is nullpoint");
            return -1;
        }
        if (this.mAudioTrack.write(byteBuffer, 0, byteBuffer.capacity()) != byteBuffer.capacity()) {
            return -1;
        }
        byteBuffer.flip();
        return 0;
    }

    @CalledByNative
    public int write(int i, int i2, int i3) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        int iWrite;
        int iStart = 0;
        if (this.mStoped) {
            return 0;
        }
        if (this.mSerial != i3) {
            this.mSerial = i3;
            if (this.mWrittenPcmBytes > 0) {
                if (this.mEnableFixAudioTrackFlush) {
                    flushV2();
                } else {
                    this.mAudioTrack.flush();
                }
            }
            z = true;
        } else {
            z = false;
        }
        try {
            if (this.mEnableWriteNonBlocking) {
                iWrite = this.mAudioTrack.write(this.mPCMFrameBuffer, i2, 1);
            } else if (Util.SDK_INT >= 21) {
                iWrite = this.mAudioTrack.write(this.mPCMFrameBuffer, i2, 0);
            } else {
                this.mPCMFrameBuffer.get(this.mMinBytes, i, i2);
                iWrite = this.mAudioTrack.write(this.mMinBytes, 0, i2);
            }
            if (iWrite < 0) {
                AVLogger.Error(TAG, this, "write failed : ret: " + iWrite + ", size = " + i2);
                this.mForceReleaseAudioTrackByPool = true;
                this.mErrorOccurred = 1;
                return iWrite;
            }
            this.mWrittenPcmBytes += iWrite;
            this.mAvailableSize = -1;
            AudioLatencyTuner audioLatencyTuner = this.mAudioLatencyTuner;
            if (audioLatencyTuner != null) {
                this.mTrackBufferSize = audioLatencyTuner.update(getAvailableBufferSize(), z);
            }
            if (needsReset() && reset() == 0) {
                iStart = start();
            }
            this.mPCMFrameBuffer.clear();
            return iStart == 0 ? iWrite : iStart;
        } catch (Exception e) {
            AVLogger.Debug(TAG, this, "write fail = " + e);
            e.printStackTrace();
            this.mForceReleaseAudioTrackByPool = true;
            this.mErrorOccurred = 1;
            return -1;
        }
    }
}
