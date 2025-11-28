package com.thinkup.basead.exoplayer;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.m00;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes7.dex */
public interface oon {
    public static final int m0 = 1;
    public static final int mm = 3;
    public static final int mn = 4;
    public static final int mo = 2;
    public static final int n0 = 0;
    public static final int nm = 2;
    public static final int nn = 0;
    public static final int no = 1;
    public static final int o00 = 1;
    public static final int o0m = 3;
    public static final int o0n = 4;
    public static final int o0o = 2;
    public static final int oo0 = 0;
    public static final int oom = 2;
    public static final int ooo = 1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface m {
    }

    public interface n {
        void onLoadingChanged(boolean z);

        void onPlaybackParametersChanged(oom oomVar);

        void onPlayerError(com.thinkup.basead.exoplayer.on onVar);

        void onPlayerStateChanged(boolean z, int i);

        void onPositionDiscontinuity(int i);

        void onRepeatModeChanged(int i);

        void onSeekProcessed();

        void onShuffleModeEnabledChanged(boolean z);

        void onTimelineChanged(onn onnVar, @Nullable Object obj, int i);

        void onTracksChanged(m00 m00Var, com.thinkup.basead.exoplayer.mo.on onVar);
    }

    public static abstract class o implements n {
        @Deprecated
        private static void o() {
        }

        @Override // com.thinkup.basead.exoplayer.oon.n
        public void onLoadingChanged(boolean z) {
        }

        @Override // com.thinkup.basead.exoplayer.oon.n
        public void onPlaybackParametersChanged(oom oomVar) {
        }

        @Override // com.thinkup.basead.exoplayer.oon.n
        public void onPlayerError(com.thinkup.basead.exoplayer.on onVar) {
        }

        @Override // com.thinkup.basead.exoplayer.oon.n
        public void onPlayerStateChanged(boolean z, int i) {
        }

        @Override // com.thinkup.basead.exoplayer.oon.n
        public void onPositionDiscontinuity(int i) {
        }

        @Override // com.thinkup.basead.exoplayer.oon.n
        public void onRepeatModeChanged(int i) {
        }

        @Override // com.thinkup.basead.exoplayer.oon.n
        public void onSeekProcessed() {
        }

        @Override // com.thinkup.basead.exoplayer.oon.n
        public void onShuffleModeEnabledChanged(boolean z) {
        }

        @Override // com.thinkup.basead.exoplayer.oon.n
        public void onTimelineChanged(onn onnVar, @Nullable Object obj, int i) {
        }

        @Override // com.thinkup.basead.exoplayer.oon.n
        public void onTracksChanged(m00 m00Var, com.thinkup.basead.exoplayer.mo.on onVar) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface o0 {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface om {
    }

    public interface on {
        void m(Surface surface);

        void m(SurfaceHolder surfaceHolder);

        void m(SurfaceView surfaceView);

        void m(TextureView textureView);

        void m(com.thinkup.basead.exoplayer.n0.on onVar);

        int m0m();

        void m0n();

        void o(Surface surface);

        void o(SurfaceHolder surfaceHolder);

        void o(SurfaceView surfaceView);

        void o(TextureView textureView);

        void o(com.thinkup.basead.exoplayer.n0.on onVar);

        void o0(int i);
    }

    public interface oo {
    }

    @Nullable
    on m();

    void m(int i);

    void m(n nVar);

    void m(boolean z);

    boolean m0();

    onn m00();

    @Nullable
    Object m0o();

    void mm();

    oom mn();

    boolean mo();

    int n(int i);

    @Nullable
    oo n();

    void n(boolean z);

    @Nullable
    Object n0();

    void nm();

    int nn();

    void no();

    void o(int i);

    void o(int i, long j);

    void o(long j);

    void o(@Nullable oom oomVar);

    void o(n nVar);

    void o(boolean z);

    int o0();

    int o00();

    int o0m();

    long o0n();

    int o0o();

    boolean om();

    boolean om0();

    int omm();

    int omn();

    boolean omo();

    int on();

    long on0();

    m00 onm();

    com.thinkup.basead.exoplayer.mo.on onn();

    int ono();

    @Nullable
    com.thinkup.basead.exoplayer.on oo();

    long oo0();

    int oom();

    boolean oon();

    long ooo();
}
