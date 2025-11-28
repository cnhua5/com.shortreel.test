package com.kwai.network.a;

import android.media.MediaPlayer;
import androidx.annotation.WorkerThread;

/* loaded from: classes6.dex */
public class xp {
    public static final xp b = new xp();
    public MediaPlayer a;

    @WorkerThread
    public synchronized void a() {
    }

    public synchronized void b() {
        try {
            MediaPlayer mediaPlayer = this.a;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                this.a.release();
            }
            this.a = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
