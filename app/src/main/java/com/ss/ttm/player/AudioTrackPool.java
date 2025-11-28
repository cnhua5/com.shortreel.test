package com.ss.ttm.player;

import android.media.AudioTrack;
import com.ss.ttm.utils.AVLogger;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class AudioTrackPool {
    private static final int S_FAIL = -1;
    private static final int S_OK = 0;
    private static final String TAG = "AudioTrackPool";
    private static volatile AudioTrackPool instance;
    private boolean mEnableFrameSamplesCheck;
    private AtomicInteger trackPoolSizeLimit = new AtomicInteger(1);
    private Queue<AudioTrackBuffer> trackPool = new LinkedBlockingQueue();
    private int mMaxUsedCount = TTPlayerConfiger.getValue(50, 20);

    private AudioTrackPool() {
        this.mEnableFrameSamplesCheck = TTPlayerConfiger.getValue(51, 0) != 0;
        setAudioTrackPoolSize(TTPlayerConfiger.getValue(47, 1));
        AVLogger.Debug(TAG, this, "AudioTrackPool log: maxUsedCount:" + this.mMaxUsedCount + ", poolSize:" + this.trackPoolSizeLimit.get());
    }

    public static AudioTrackPool getInstance() {
        if (instance == null) {
            synchronized (AudioTrackPool.class) {
                try {
                    if (instance == null) {
                        instance = new AudioTrackPool();
                        AVLogger.d(TAG, "AudioTrackPool log: Construct AudioTrackPool!");
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public AudioTrackBuffer getReuseAudioTrack(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AudioTrackBuffer next;
        synchronized (this) {
            try {
                if (this.trackPool.isEmpty()) {
                    AVLogger.Debug(TAG, this, "AudioTrackPool log: trackPool is empty!");
                    return null;
                }
                Iterator<AudioTrackBuffer> it = this.trackPool.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (next.streamType == i && next.sampleRate == i2 && next.channelsLayout == i3 && next.audioFormat == i4 && next.trackBufferSize == i5 && next.sessionId == i6 && next.contentType == i7 && (next.frameSamples == i8 || !this.mEnableFrameSamplesCheck)) {
                        this.trackPool.remove(next);
                        break;
                    }
                }
                next = null;
                if (next != null) {
                    if (next.AudioTrack.getPlayState() == 1) {
                        AVLogger.Debug(TAG, this, "AudioTrackPool log: find best-matched AudioTrack: " + next.AudioTrack);
                        return next;
                    }
                    releaseAudioTrack(next.AudioTrack);
                }
                AVLogger.Debug(TAG, this, "AudioTrackPool log: find best-matched AudioTrack fail");
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int pushAudioTrackBack(AudioTrackBuffer audioTrackBuffer) throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AudioTrack audioTrack;
        AudioTrack audioTrack2;
        if (audioTrackBuffer == null || (audioTrack = audioTrackBuffer.AudioTrack) == null) {
            AVLogger.Debug(TAG, this, "AudioTrackPool log: audioTrack is null!");
            return 0;
        }
        int i = audioTrackBuffer.usedCount + 1;
        audioTrackBuffer.usedCount = i;
        if (i > this.mMaxUsedCount) {
            AVLogger.Debug(TAG, this, "AudioTrackPool log: usedCount > maxUsedCount.");
            return -1;
        }
        if (audioTrack.getPlayState() != 1) {
            audioTrackBuffer.AudioTrack.stop();
        }
        setAudioTrackPoolSize(TTPlayerConfiger.getValue(47, 1));
        synchronized (this) {
            try {
                for (AudioTrackBuffer audioTrackBuffer2 : this.trackPool) {
                    if (audioTrackBuffer2.streamType != audioTrackBuffer.streamType || audioTrackBuffer2.sampleRate != audioTrackBuffer.sampleRate || audioTrackBuffer2.channelsLayout != audioTrackBuffer.channelsLayout || audioTrackBuffer2.audioFormat != audioTrackBuffer.audioFormat || audioTrackBuffer2.trackBufferSize != audioTrackBuffer.trackBufferSize || audioTrackBuffer2.sessionId != audioTrackBuffer.sessionId || audioTrackBuffer2.contentType != audioTrackBuffer.contentType || (audioTrackBuffer2.frameSamples != audioTrackBuffer.frameSamples && this.mEnableFrameSamplesCheck)) {
                    }
                    AVLogger.Debug(TAG, this, "AudioTrackPool log: pool has similarity audioTrack.");
                    return -1;
                }
                if (this.trackPool.size() < this.trackPoolSizeLimit.get()) {
                    if (this.trackPool.offer(audioTrackBuffer)) {
                        AVLogger.Debug(TAG, this, "AudioTrackPool log: pushback AudioTrack success! AudioTrack: " + audioTrackBuffer.AudioTrack + ", poolSize: " + this.trackPool.size() + ", usedCount:" + audioTrackBuffer.usedCount);
                    }
                    audioTrack2 = null;
                } else {
                    AudioTrack audioTrack3 = this.trackPool.poll().AudioTrack;
                    if (this.trackPool.offer(audioTrackBuffer)) {
                        AVLogger.Debug(TAG, this, "AudioTrackPool log: pushback AudioTrack success! AudioTrack: " + audioTrackBuffer.AudioTrack + ", poolSize: " + this.trackPool.size() + ", usedCount:" + audioTrackBuffer.usedCount);
                    }
                    audioTrack2 = audioTrack3;
                }
                if (audioTrack2 != null) {
                    releaseAudioTrack(audioTrack2);
                }
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void releaseAudioTrack(final AudioTrack audioTrack) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (audioTrack != null) {
            AVLogger.Debug(TAG, this, "AudioTrackPool log: release AudioTrack task:" + audioTrack);
            try {
                AVThreadPool.addTask(new Runnable() { // from class: com.ss.ttm.player.AudioTrackPool.1
                    @Override // java.lang.Runnable
                    public void run() {
                        audioTrack.flush();
                        audioTrack.release();
                    }
                });
            } catch (Throwable th) {
                AVLogger.Error(TAG, this, "AudioTrackPool log: create close thread fail: " + th);
                audioTrack.flush();
                audioTrack.release();
            }
        }
    }

    public void resetQueue() {
        synchronized (this) {
            try {
                AVLogger.Debug(TAG, this, "AudioTrackPool log: reset queue, size:" + this.trackPool.size());
                if (this.trackPool.isEmpty()) {
                    return;
                }
                this.trackPool.size();
                while (!this.trackPool.isEmpty()) {
                    AudioTrack audioTrack = this.trackPool.poll().AudioTrack;
                    if (audioTrack != null) {
                        releaseAudioTrack(audioTrack);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setAudioTrackPoolSize(int i) {
        AVLogger.d(TAG, "AudioTrackPool log: set audioTrack pool size:" + i);
        this.trackPoolSizeLimit.set(i);
    }
}
