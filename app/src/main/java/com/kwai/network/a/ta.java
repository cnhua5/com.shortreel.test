package com.kwai.network.a;

import androidx.annotation.FloatRange;
import androidx.camera.video.AudioStats;
import java.util.Random;

/* loaded from: classes6.dex */
public class ta {
    public static final Random a = new Random();

    public static boolean a(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        if (f <= 0.0f) {
            return false;
        }
        return f >= 1.0f || a.nextFloat() <= f;
    }
}
