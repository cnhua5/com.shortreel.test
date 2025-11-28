package com.kwai.network.library.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.VideoSize;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.SimpleCache;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import com.kwai.network.a.c9;
import com.kwai.network.a.d0;
import com.kwai.network.a.nd;
import com.kwai.network.a.qr;
import com.kwai.network.a.rr;
import com.kwai.network.a.sr;
import com.kwai.network.library.keep.IKeepListener;
import java.lang.ref.WeakReference;
import java.util.Objects;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class ExoMediaPlayer extends qr {

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Player.Listener f13349oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final Object f13350oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final ExoPlayer f13351oOooooOooo;

    @SuppressLint({"UnsafeOptInUsageError"})
    public static class ExoPlayerListener implements IKeepListener {
        public final WeakReference<ExoMediaPlayer> a;

        public ExoPlayerListener(@NonNull ExoMediaPlayer exoMediaPlayer) {
            this.a = new WeakReference<>(exoMediaPlayer);
        }

        @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player.Listener
        @Keep
        public void onPlaybackStateChanged(int i) {
            nd.d("ks_ad_video_log", "playback state changed is " + i);
            ExoMediaPlayer exoMediaPlayer = this.a.get();
            if (exoMediaPlayer != null && i == 4) {
                nd.d("ks_ad_video_log", "notifyOnCompletion");
                d0.a.b bVar = exoMediaPlayer.h;
                if (bVar != null) {
                    bVar.a(exoMediaPlayer);
                }
            }
        }

        @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player.Listener
        @Keep
        public void onPlayerError(@NonNull PlaybackException playbackException) throws JSONException {
            ExoMediaPlayer exoMediaPlayer = this.a.get();
            if (exoMediaPlayer == null) {
                return;
            }
            nd.d(playbackException.getCause());
            int i = playbackException.errorCode;
            exoMediaPlayer.a(i, i);
        }

        @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player.Listener
        @Keep
        public void onPositionDiscontinuity(@NonNull Player.PositionInfo positionInfo, @NonNull Player.PositionInfo positionInfo2, int i) {
            ExoMediaPlayer exoMediaPlayer = this.a.get();
            if (exoMediaPlayer != null && i == 1) {
                nd.d("ks_ad_video_log", "notifyOnSeekComplete");
                d0.a.f fVar = exoMediaPlayer.j;
                if (fVar != null) {
                    fVar.a(exoMediaPlayer);
                }
            }
        }

        @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player.Listener
        @Keep
        public void onRenderedFirstFrame() throws JSONException {
            ExoMediaPlayer exoMediaPlayer = this.a.get();
            if (exoMediaPlayer == null || exoMediaPlayer.d) {
                return;
            }
            exoMediaPlayer.i();
            exoMediaPlayer.h();
        }

        @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player.Listener
        @Keep
        public void onSeekBackIncrementChanged(long j) {
            nd.d("ks_ad_video_log", "onSeekBackIncrementChanged " + j);
        }

        @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player.Listener
        @Keep
        public void onSeekForwardIncrementChanged(long j) {
            nd.d("ks_ad_video_log", "onSeekForwardIncrementChanged " + j);
        }

        @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player.Listener
        @Keep
        public void onVideoSizeChanged(@NonNull VideoSize videoSize) {
            ExoMediaPlayer exoMediaPlayer = this.a.get();
            if (exoMediaPlayer == null) {
                return;
            }
            int i = videoSize.width;
            int i2 = videoSize.height;
            d0.a.g gVar = exoMediaPlayer.k;
            if (gVar != null) {
                gVar.a(exoMediaPlayer, i, i2, 0, 0);
            }
        }

        public /* synthetic */ ExoPlayerListener(ExoMediaPlayer exoMediaPlayer, oOooOoOooO oooooooooo) {
            this(exoMediaPlayer);
        }
    }

    public ExoMediaPlayer(Context context) {
        super(context);
        Object obj = new Object();
        this.f13350oOooOoOooO = obj;
        synchronized (obj) {
            this.f13351oOooooOooo = new ExoPlayer.Builder(context).build();
        }
        this.f13349oOoOoOoO = new ExoPlayerListener();
        m11897oOoOoOoO();
    }

    @Override // com.kwai.network.a.d0.a
    public void a(float f, float f2) {
        if (this.d) {
            this.f13351oOooooOooo.setVolume(f);
        }
    }

    @Override // com.kwai.network.a.d0.a
    public void b() {
        if (this.d) {
            this.f13351oOooooOooo.pause();
        }
    }

    @Override // com.kwai.network.a.d0.a
    public int c() {
        if (this.d) {
            return this.f13351oOooooOooo.getVideoSize().height;
        }
        return 0;
    }

    @Override // com.kwai.network.a.qr, com.kwai.network.a.d0.a
    public void d() throws JSONException {
        ExoPlayer exoPlayer;
        super.d();
        try {
            nd.d("ks_ad_video_log", "play video url " + this.c);
            if (sr.a()) {
                MediaSource mediaSourceM11899oOooooOooo = m11899oOooooOooo(this.c);
                if (mediaSourceM11899oOooooOooo != null) {
                    this.f13351oOooooOooo.setMediaSource(mediaSourceM11899oOooooOooo, true);
                    this.f13351oOooooOooo.prepare();
                } else {
                    nd.d("ks_ad_video_log", "mediaSource == null url " + this.c);
                    exoPlayer = this.f13351oOooooOooo;
                }
            } else {
                exoPlayer = this.f13351oOooooOooo;
            }
            exoPlayer.setMediaItem(m11898oOooOoOooO(this.c));
            this.f13351oOooooOooo.prepare();
        } catch (Exception e) {
            e.printStackTrace();
            sr.a(rr.b.a, e.getMessage());
            int i = rr.b.a;
            a(i, i);
        }
    }

    @Override // com.kwai.network.a.d0.a
    public long e() {
        if (this.d) {
            return this.f13351oOooooOooo.getDuration();
        }
        return 0L;
    }

    @Override // com.kwai.network.a.d0.a
    public int f() {
        if (this.d) {
            return this.f13351oOooooOooo.getVideoSize().width;
        }
        return 0;
    }

    @Override // com.kwai.network.a.d0.a
    public long g() {
        if (this.d) {
            return this.f13351oOooooOooo.getCurrentPosition();
        }
        return 0L;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final void m11897oOoOoOoO() {
        this.f13351oOooooOooo.addListener(this.f13349oOoOoOoO);
    }

    /* renamed from: oOooOęoOooOၑę */
    public final MediaItem m11898oOooOoOooO(String str) {
        return MediaItem.fromUri(str);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final MediaSource m11899oOooooOooo(String str) {
        try {
            nd.a("ExoMediaPlayerCache", "buildMediaSource " + str);
            MediaItem mediaItemFromUri = MediaItem.fromUri(Uri.parse(str));
            DefaultDataSource.Factory factory = new DefaultDataSource.Factory(this.a, new DefaultHttpDataSource.Factory().setAllowCrossProtocolRedirects(true));
            CacheDataSource.Factory factory2 = new CacheDataSource.Factory();
            SimpleCache simpleCacheA = c9.a(this.a);
            Objects.requireNonNull(simpleCacheA);
            return new ProgressiveMediaSource.Factory(factory2.setCache(simpleCacheA).setUpstreamDataSourceFactory(factory).setFlags(2)).createMediaSource(mediaItemFromUri);
        } catch (Exception e) {
            nd.d("ExoMediaPlayer", e.getMessage());
            return null;
        }
    }

    @Override // com.kwai.network.a.d0.a
    public void release() {
        this.f13351oOooooOooo.release();
        j();
    }

    @Override // com.kwai.network.a.d0.a
    public void start() {
        this.e = true;
        if (!this.d || this.f13351oOooooOooo.isPlaying()) {
            return;
        }
        this.f13351oOooooOooo.play();
    }

    @Override // com.kwai.network.a.d0.a
    public void a(long j) {
        if (this.d) {
            this.f13351oOooooOooo.seekTo(this.f13351oOooooOooo.getDuration() != 0 ? Math.min(Math.max(0L, j), e()) : 0L);
        }
    }

    @Override // com.kwai.network.a.d0.a
    public void a(Surface surface) {
        synchronized (this.f13350oOooOoOooO) {
            this.f13351oOooooOooo.setVideoSurface(surface);
        }
    }

    @Override // com.kwai.network.a.d0.a
    public boolean a() {
        if (this.d) {
            return this.f13351oOooooOooo.isPlaying();
        }
        return false;
    }
}
