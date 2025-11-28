package com.ss.texturerender.overlay;

import android.os.SystemClock;
import com.ss.texturerender.TextureRenderLog;

/* loaded from: classes3.dex */
public class NormalClock {
    private int mTexType;
    private final String TAG = TextureRenderLog.getLogTag(this);
    private long mPts = 0;
    private long mUpdateTime = 0;
    private int mStatus = 3;
    private boolean mIsUpdated = false;

    public NormalClock(int i) {
        this.mTexType = -1;
        this.mTexType = i;
    }

    public synchronized long getClock() {
        long j;
        long jElapsedRealtime;
        j = this.mPts;
        jElapsedRealtime = 0;
        if (this.mUpdateTime > 0 && this.mStatus == 1) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.mUpdateTime;
        }
        return j + jElapsedRealtime;
    }

    public synchronized void pause() {
        this.mStatus = 2;
        this.mUpdateTime = 0L;
    }

    public synchronized void start() {
        this.mStatus = 1;
    }

    public synchronized void stop() {
        this.mStatus = 3;
        this.mUpdateTime = 0L;
        this.mIsUpdated = false;
        this.mPts = 0L;
    }

    public synchronized void updateClock(long j) {
        try {
            TextureRenderLog.d(this.mTexType, this.TAG, "updateClock masetr:" + j + " mIsUpdated:" + this.mIsUpdated + " mStatus:" + this.mStatus);
            if (!this.mIsUpdated) {
                this.mIsUpdated = true;
                this.mStatus = 1;
            }
            if (this.mStatus == 1) {
                this.mPts = j;
                this.mUpdateTime = SystemClock.elapsedRealtime();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
