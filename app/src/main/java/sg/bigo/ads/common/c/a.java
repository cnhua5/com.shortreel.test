package sg.bigo.ads.common.c;

import android.graphics.Bitmap;
import androidx.annotation.FloatRange;
import androidx.camera.video.AudioStats;

/* loaded from: classes8.dex */
public interface a {
    void a();

    void a(Bitmap bitmap, Bitmap bitmap2);

    boolean a(Bitmap bitmap, @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 25.0d) float f);
}
