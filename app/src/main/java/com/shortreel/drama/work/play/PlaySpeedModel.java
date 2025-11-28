package com.shortreel.drama.work.play;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public class PlaySpeedModel {
    public boolean hasSelect;
    public float speed;

    public PlaySpeedModel(float f, float f2) {
        this.speed = f;
        this.hasSelect = f == f2;
    }
}
