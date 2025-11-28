package com.bytedance.sdk.openadsdk;

import androidx.camera.video.AudioStats;

/* loaded from: classes4.dex */
public class TTImage {
    private final int fxn;
    private final String gff;
    private double hm;
    private final int kg;

    public TTImage(int i, int i2, String str, double d) {
        this.fxn = i;
        this.kg = i2;
        this.gff = str;
        this.hm = d;
    }

    public double getDuration() {
        return this.hm;
    }

    public int getHeight() {
        return this.fxn;
    }

    public String getImageUrl() {
        return this.gff;
    }

    public int getWidth() {
        return this.kg;
    }

    public boolean isValid() {
        String str;
        return this.fxn > 0 && this.kg > 0 && (str = this.gff) != null && str.length() > 0;
    }

    public TTImage(int i, int i2, String str) {
        this(i, i2, str, AudioStats.AUDIO_AMPLITUDE_NONE);
    }
}
