package com.ss.texturerender.overlay;

import java.io.Serializable;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class FrameTimeQueue {
    private LinkedList<FrameTime> mTimeQueue = new LinkedList<>();

    public static class FrameTime implements Serializable {
        public long pts;
        public long updateClockTime;

        public FrameTime(long j, long j2) {
            this.pts = j;
            this.updateClockTime = j2;
        }
    }

    public void add(FrameTime frameTime) {
        this.mTimeQueue.offer(frameTime);
    }

    public void clear() {
        this.mTimeQueue.clear();
    }

    public FrameTime getLast() {
        return this.mTimeQueue.getLast();
    }

    public int getSize() {
        return this.mTimeQueue.size();
    }

    public FrameTime poll(long j) {
        FrameTime frameTimePoll = null;
        while (!this.mTimeQueue.isEmpty()) {
            long j2 = this.mTimeQueue.element().updateClockTime;
            if (j <= j2) {
                if (frameTimePoll == null) {
                    return this.mTimeQueue.poll();
                }
                long j3 = frameTimePoll.updateClockTime;
                if (j > j3) {
                    return j - j3 < j2 - j ? frameTimePoll : this.mTimeQueue.poll();
                }
            }
            frameTimePoll = this.mTimeQueue.poll();
            if (this.mTimeQueue.isEmpty()) {
                return frameTimePoll;
            }
        }
        return null;
    }

    public String toString() {
        String str = "";
        for (int i = 0; i < this.mTimeQueue.size(); i++) {
            str = str + "pts[" + i + "]:" + this.mTimeQueue.get(i).pts + ";";
        }
        return str;
    }
}
