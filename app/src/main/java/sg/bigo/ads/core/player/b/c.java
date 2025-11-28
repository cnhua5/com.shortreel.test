package sg.bigo.ads.core.player.b;

import android.media.MediaPlayer;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.MediaPlayerWrapper;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes7.dex */
public final class c implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener {
    static final AtomicBoolean h = new AtomicBoolean(false);

    @NonNull
    MediaPlayer a;
    String b;

    @Nullable
    a c;
    boolean e;
    boolean f;
    private Surface j;
    private long k;
    private boolean m;
    int d = 0;
    final Runnable g = new Runnable() { // from class: sg.bigo.ads.core.player.b.c.1
        @Override // java.lang.Runnable
        public final void run() {
            if (c.this.c != null) {
                c.this.c.i();
            }
            if (c.this.d == 3 || c.this.d == 4 || c.this.d == 5) {
                return;
            }
            sg.bigo.ads.common.n.d.a(2, c.this.g, 500L);
        }
    };
    private boolean l = false;
    int i = 0;

    public interface a {
        void a(int i, String str, int i2);

        void a(MediaPlayer mediaPlayer, int i);

        boolean a(int i);

        boolean a(int i, int i2);

        void e_();

        void f();

        void g();

        void h();

        void i();

        void j();

        void k();
    }

    public c() {
        this.m = false;
        this.m = i.a.n().a(3);
        g();
    }

    private boolean h() {
        return !this.m || this.i >= 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() throws IllegalStateException {
        try {
            sg.bigo.ads.common.t.a.a(0, 3, MediaPlayerWrapper.TAG, "prepareAsync");
            this.k = SystemClock.elapsedRealtime();
            this.a.prepareAsync();
            return true;
        } catch (Exception e) {
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(10, Log.getStackTraceString(e), this.i);
            }
            b(10);
            sg.bigo.ads.common.t.a.a(0, MediaPlayerWrapper.TAG, "Player prepareAsync failed");
            return false;
        }
    }

    public final int c() {
        try {
            if (this.e) {
                return this.a.getCurrentPosition();
            }
            sg.bigo.ads.common.t.a.a(0, MediaPlayerWrapper.TAG, "getCurrentPosition failed，not initialize or release already");
            return 0;
        } catch (IllegalStateException e) {
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(5, Log.getStackTraceString(e), this.i);
            }
            sg.bigo.ads.common.t.a.a(0, MediaPlayerWrapper.TAG, "getCurrentPosition IllegalStateException");
            return 0;
        }
    }

    public final boolean d() throws IllegalStateException {
        try {
            this.a.stop();
            sg.bigo.ads.common.n.d.a(this.g);
            this.d = 4;
            sg.bigo.ads.common.t.a.a(0, 3, MediaPlayerWrapper.TAG, "stop play");
            a aVar = this.c;
            if (aVar != null) {
                aVar.h();
            }
            return true;
        } catch (IllegalStateException e) {
            a aVar2 = this.c;
            if (aVar2 != null) {
                aVar2.a(6, Log.getStackTraceString(e), this.i);
            }
            sg.bigo.ads.common.t.a.a(1, MediaPlayerWrapper.TAG, "Failed to stop video: " + e.getMessage());
            return false;
        }
    }

    public final void e() {
        try {
            this.a.release();
            h.set(true);
            sg.bigo.ads.common.n.d.a(this.g);
        } catch (IllegalStateException e) {
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(7, Log.getStackTraceString(e), this.i);
            }
            sg.bigo.ads.common.t.a.a(0, MediaPlayerWrapper.TAG, "player release IllegalStateException");
        }
        this.d = 0;
        this.e = false;
        sg.bigo.ads.common.t.a.a(0, 3, MediaPlayerWrapper.TAG, "player release called");
    }

    public final int f() {
        try {
            if (this.e) {
                return this.a.getDuration();
            }
            sg.bigo.ads.common.t.a.a(0, MediaPlayerWrapper.TAG, "getDuration failed，not initialize or release already");
            return 0;
        } catch (IllegalStateException e) {
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(8, Log.getStackTraceString(e), this.i);
            }
            sg.bigo.ads.common.t.a.a(0, MediaPlayerWrapper.TAG, "getDuration IllegalStateException");
            return 0;
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        sg.bigo.ads.common.t.a.a(0, 3, MediaPlayerWrapper.TAG, "onBufferingUpdate percent = ".concat(String.valueOf(i)));
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        sg.bigo.ads.common.n.d.a(this.g);
        a aVar = this.c;
        if (aVar != null) {
            this.d = 5;
            aVar.j();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        a aVar;
        if (h() && (aVar = this.c) != null) {
            return aVar.a(i, i2);
        }
        sg.bigo.ads.common.n.d.a(this.g);
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        a aVar = this.c;
        if (aVar != null) {
            return aVar.a(i);
        }
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        if (!this.f) {
            sg.bigo.ads.common.t.a.b(MediaPlayerWrapper.TAG, "Surface is not available, do prepare cancel");
            return;
        }
        this.d = 1;
        this.e = true;
        sg.bigo.ads.common.t.a.a(0, 3, MediaPlayerWrapper.TAG, "onPrepared called cost = " + (SystemClock.elapsedRealtime() - this.k));
        a aVar = this.c;
        if (aVar != null) {
            aVar.a(mediaPlayer, this.i);
        }
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.a = new MediaPlayer();
        h.set(false);
        this.a.setOnCompletionListener(this);
        this.a.setOnErrorListener(this);
        this.a.setOnInfoListener(this);
        this.a.setOnPreparedListener(this);
        this.a.setOnVideoSizeChangedListener(this);
        this.a.setOnBufferingUpdateListener(this);
    }

    public final void a(Surface surface) {
        try {
            this.j = surface;
            this.a.setSurface(surface);
            this.f = true;
        } catch (Exception e) {
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(12, Log.getStackTraceString(e), this.i);
            }
            b(12);
            sg.bigo.ads.common.t.a.a(0, MediaPlayerWrapper.TAG, "setSurface IllegalStateException");
        }
    }

    public final void b(final int i) {
        if (!this.m) {
            sg.bigo.ads.common.t.a.a(0, 3, MediaPlayerWrapper.TAG, "createMediaPlayerWhenException switch is off");
            return;
        }
        int i2 = this.i;
        if (i2 >= 3) {
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(i, "retry times has reached limit", i2);
            }
            sg.bigo.ads.common.t.a.a(0, 3, MediaPlayerWrapper.TAG, "createMediaPlayer times reach the limit(3 times), stop creating");
            return;
        }
        this.i = i2 + 1;
        sg.bigo.ads.common.t.a.a(0, 3, MediaPlayerWrapper.TAG, "start to create mediaPlayer, retry time: " + this.i);
        e();
        sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.core.player.b.c.3
            @Override // java.lang.Runnable
            public final void run() {
                c.this.g();
                int i3 = i;
                if (i3 != 9 && i3 != 10) {
                    if (i3 == 12) {
                        c cVar = c.this;
                        cVar.a(cVar.j);
                        return;
                    } else if (i3 != 15) {
                        return;
                    }
                }
                c cVar2 = c.this;
                cVar2.a(cVar2.j);
                c cVar3 = c.this;
                cVar3.a(cVar3.b);
            }
        });
    }

    public final void a(final String str) {
        if (q.a((CharSequence) str)) {
            sg.bigo.ads.common.t.a.a(0, MediaPlayerWrapper.TAG, "invalidate file path, set data source failed");
        } else {
            this.b = str;
            sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.player.b.c.2
                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException {
                    if (c.this.b(str)) {
                        c.this.i();
                    }
                }
            });
        }
    }

    public final boolean b() throws IllegalStateException {
        try {
            this.a.pause();
            sg.bigo.ads.common.n.d.a(this.g);
            this.d = 3;
            sg.bigo.ads.common.t.a.a(0, 3, MediaPlayerWrapper.TAG, "pauseAd play");
            a aVar = this.c;
            if (aVar != null) {
                aVar.g();
            }
            return true;
        } catch (IllegalStateException e) {
            a aVar2 = this.c;
            if (aVar2 != null) {
                aVar2.a(4, Log.getStackTraceString(e), this.i);
            }
            sg.bigo.ads.common.t.a.a(1, MediaPlayerWrapper.TAG, "Failed to pause video: " + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(@NonNull String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            if (!this.f) {
                sg.bigo.ads.common.t.a.b(MediaPlayerWrapper.TAG, "Surface is not available, setDataSource cancel");
                return false;
            }
            sg.bigo.ads.common.t.a.a(0, 3, MediaPlayerWrapper.TAG, "player setDataSource, path = ".concat(String.valueOf(str)));
            this.a.reset();
            this.a.setDataSource(str);
            return true;
        } catch (Exception e) {
            sg.bigo.ads.common.t.a.a(0, MediaPlayerWrapper.TAG, "Player setDataSource failed");
            if (this.c != null) {
                if (h()) {
                    sg.bigo.ads.common.t.a.b(MediaPlayerWrapper.TAG, "setDataSource called onError");
                    this.c.a(1, -1004);
                }
                this.c.a(9, Log.getStackTraceString(e), this.i);
            }
            b(9);
            return false;
        }
    }

    public final boolean a() throws IllegalStateException {
        try {
            if (this.e && this.f) {
                if (this.a.isPlaying()) {
                    sg.bigo.ads.common.t.a.a(0, 3, MediaPlayerWrapper.TAG, "startAd but is playing, return.");
                    return true;
                }
                this.a.start();
                if (!this.l) {
                    this.l = true;
                    a aVar = this.c;
                    if (aVar != null) {
                        aVar.e_();
                    }
                }
                this.d = 2;
                sg.bigo.ads.common.t.a.a(0, 3, MediaPlayerWrapper.TAG, "startAd play called ");
                sg.bigo.ads.common.n.d.a(this.g);
                sg.bigo.ads.common.n.d.a(2, this.g);
                a aVar2 = this.c;
                if (aVar2 != null) {
                    aVar2.f();
                }
                return true;
            }
            sg.bigo.ads.common.t.a.b(MediaPlayerWrapper.TAG, "Surface is not available or player unprepared, do start play cancel");
            return false;
        } catch (IllegalStateException e) {
            a aVar3 = this.c;
            if (aVar3 != null) {
                aVar3.a(3, Log.getStackTraceString(e), this.i);
            }
            sg.bigo.ads.common.t.a.a(1, MediaPlayerWrapper.TAG, "Failed to play video: " + e.getMessage());
            return false;
        }
    }

    public final boolean a(int i) throws IllegalStateException {
        try {
            sg.bigo.ads.common.t.a.a(0, 3, MediaPlayerWrapper.TAG, "seekTo : ".concat(String.valueOf(i)));
            this.a.seekTo(i);
            return true;
        } catch (IllegalStateException e) {
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(1, Log.getStackTraceString(e), this.i);
            }
            sg.bigo.ads.common.t.a.a(1, MediaPlayerWrapper.TAG, "The video failed to seek:" + e.getMessage());
            return false;
        }
    }

    public final boolean a(boolean z) {
        try {
            if (z) {
                this.a.setVolume(0.0f, 0.0f);
                return z;
            }
            this.a.setVolume(1.0f, 1.0f);
            return z;
        } catch (IllegalStateException e) {
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(14, Log.getStackTraceString(e), this.i);
            }
            sg.bigo.ads.common.t.a.a(1, MediaPlayerWrapper.TAG, "The video failed to set volume: " + e.getMessage());
            return z;
        }
    }
}
