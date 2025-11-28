package com.ss.ttm.player;

import android.media.AudioTrack;

/* loaded from: classes7.dex */
class AudioTrackBuffer {
    AudioTrack AudioTrack;
    int audioFormat;
    int channelsLayout;
    int contentType;
    int frameSamples;
    int sampleRate;
    int sessionId;
    int streamType;
    int trackBufferSize;
    int usedCount;

    public AudioTrackBuffer(AudioTrack audioTrack, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.AudioTrack = audioTrack;
        this.streamType = i;
        this.sampleRate = i2;
        this.channelsLayout = i3;
        this.audioFormat = i4;
        this.trackBufferSize = i5;
        this.sessionId = i6;
        this.contentType = i7;
        this.frameSamples = i8;
        this.usedCount = i9;
    }
}
