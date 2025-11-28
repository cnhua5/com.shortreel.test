package sg.bigo.ads.core.player.b;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.MediaPlayerWrapper;
import java.util.HashMap;
import java.util.Objects;
import sg.bigo.ads.R;
import sg.bigo.ads.common.o;
import sg.bigo.ads.common.utils.s;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.core.player.b.c;

/* loaded from: classes7.dex */
public final class e extends f implements c.a {
    private boolean A;
    private boolean B;
    private int C;
    private boolean D;
    private int E;
    private boolean F;
    private long G;
    private String H;
    private String I;
    private boolean J;
    private boolean K;
    private View L;
    private b M;
    private final TextureView.SurfaceTextureListener N;
    private final View.OnClickListener O;
    private Runnable P;
    int a;
    private int g;
    private int h;
    private g i;

    @Nullable
    private ImageView j;
    private ImageView k;
    private AdImageView l;
    private String m;
    private ProgressBar n;
    private View o;
    private c p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;
    private boolean u;
    private long v;
    private Runnable w;
    private Runnable x;
    private boolean y;
    private boolean z;

    public e(Context context, int i, int i2, @NonNull sg.bigo.ads.api.c.b bVar, @Nullable sg.bigo.ads.core.a.a aVar) {
        sg.bigo.ads.core.a.a aVar2;
        super(context, bVar, aVar);
        this.p = new c();
        this.q = 0;
        this.r = 0;
        this.s = true;
        this.y = false;
        this.z = true;
        this.A = false;
        this.B = false;
        this.D = false;
        this.G = 0L;
        this.H = "";
        this.I = "";
        this.J = true;
        this.K = false;
        TextureView.SurfaceTextureListener surfaceTextureListener = new TextureView.SurfaceTextureListener() { // from class: sg.bigo.ads.core.player.b.e.1
            private long b = SystemClock.elapsedRealtime();

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
                sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "onSurfaceTextureAvailable");
                sg.bigo.ads.common.n.d.a(e.this.x);
                e.this.a(13, SystemClock.elapsedRealtime() - this.b, 0);
                e.this.G = SystemClock.elapsedRealtime();
                e.this.p.a(new Surface(surfaceTexture));
                sg.bigo.ads.core.a.a aVar3 = e.this.e;
                if (aVar3 != null && aVar3.aZ()) {
                    e.this.p.a(e.this.m);
                    e.d(e.this);
                    return;
                }
                sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "real video is not ready, begin to load backup image");
                sg.bigo.ads.core.a.a aVar4 = e.this.e;
                if (aVar4 == null || aVar4.bh() == null) {
                    e.g(e.this);
                    return;
                }
                Pair<Bitmap, String> pairBh = e.this.e.bh();
                if (pairBh != null) {
                    e.this.a((e) pairBh.first);
                    if (e.this.M != null) {
                        e.this.M.a((Bitmap) pairBh.first);
                    }
                }
                e.this.w();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                sg.bigo.ads.common.t.a.b("VideoPlayView", "onSurfaceTextureDestroyed");
                e.this.d(false);
                c cVar = e.this.p;
                try {
                    if (!c.h.get()) {
                        cVar.a.reset();
                    }
                    sg.bigo.ads.common.n.d.a(cVar.g);
                } catch (IllegalStateException e) {
                    c.a aVar3 = cVar.c;
                    if (aVar3 != null) {
                        aVar3.a(11, Log.getStackTraceString(e), cVar.i);
                    }
                    sg.bigo.ads.common.t.a.a(0, MediaPlayerWrapper.TAG, "reset IllegalStateException");
                }
                cVar.f = false;
                cVar.e = false;
                if (!e.this.t) {
                    e eVar = e.this;
                    eVar.f = false;
                    if (eVar.q > 0) {
                        e eVar2 = e.this;
                        eVar2.r = eVar2.q;
                    }
                }
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
                sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "onSurfaceTextureSizeChanged");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        };
        this.N = surfaceTextureListener;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: sg.bigo.ads.core.player.b.e.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (view.getId()) {
                    case 200011:
                        e.this.o();
                        break;
                    case 200012:
                        if (!e.this.F || !e.this.B) {
                            e.this.v();
                            break;
                        }
                        break;
                }
            }
        };
        this.O = onClickListener;
        this.a = 0;
        this.P = new Runnable() { // from class: sg.bigo.ads.core.player.b.e.5
            @Override // java.lang.Runnable
            public final void run() {
                if (e.this.k != null) {
                    e.this.k.setVisibility(8);
                }
            }
        };
        this.I = aVar != null ? aVar.aT() : "";
        if (aVar != null && aVar.bm() != null) {
            this.H = aVar.bm().b;
        }
        w();
        this.v = bVar.f;
        this.t = bVar.e;
        this.g = i;
        this.h = i2;
        int i3 = bVar.a;
        this.u = bVar.b;
        g gVar = new g(this.c, i, i2, i3);
        this.i = gVar;
        u.a(gVar, this, null, -1);
        this.i.setSurfaceTextureListener(surfaceTextureListener);
        sg.bigo.ads.core.a.a aVar3 = this.e;
        if (aVar3 != null && aVar3.x() != 2 && y()) {
            sg.bigo.ads.common.n.d.a(this.x);
            if (this.x == null) {
                this.x = new Runnable() { // from class: sg.bigo.ads.core.player.b.e.4
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalStateException {
                        e.this.x();
                        sg.bigo.ads.core.a.a aVar4 = e.this.e;
                        sg.bigo.ads.core.d.b.a(aVar4, aVar4 != null ? aVar4.aK() : "", 13, "onSurfaceTextureAvailable not called", 0);
                        e.this.a("AdVideoTooLate", new int[]{10311});
                    }
                };
            }
            sg.bigo.ads.common.n.d.a(2, this.x, this.v);
        }
        if (!bVar.g && (aVar2 = this.e) != null && !TextUtils.isEmpty(aVar2.aN())) {
            a((e) o.b(getContext().getApplicationContext(), this.e.aN()));
        }
        this.s = this.p.a(bVar.d);
        if (!bVar.c) {
            int iB = sg.bigo.ads.common.utils.a.b(this.c, R.dimen.bigo_ad_volume_padding);
            ImageView imageView = new ImageView(this.c);
            this.j = imageView;
            imageView.setId(200011);
            this.j.setOnClickListener(onClickListener);
            this.j.setPadding(iB, iB, iB, iB);
            this.j.setImageDrawable(sg.bigo.ads.common.utils.a.a(this.c, this.s ? R.drawable.bigo_ad_ic_media_mute : R.drawable.bigo_ad_ic_media_unmute));
            int iB2 = sg.bigo.ads.common.utils.a.b(this.c, R.dimen.bigo_ad_volume_size) + (iB * 2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iB2, iB2, 85);
            layoutParams.rightMargin = iB;
            layoutParams.bottomMargin = iB;
            this.j.setVisibility(0);
            u.a(this.j, this, layoutParams, -1);
        }
        sg.bigo.ads.core.a.a aVar4 = this.e;
        boolean z = aVar4 != null && aVar4.aO();
        this.F = z;
        if (z) {
            z();
        }
        int iB3 = sg.bigo.ads.common.utils.a.b(this.c, R.dimen.bigo_ad_replay_size);
        sg.bigo.ads.core.a.a aVar5 = this.e;
        if (aVar5 != null && aVar5.x() == 2 && sg.bigo.ads.api.c.b.b() > 0) {
            iB3 = sg.bigo.ads.common.utils.e.a(this.c, sg.bigo.ads.api.c.b.b());
        }
        ImageView imageView2 = new ImageView(this.c);
        this.k = imageView2;
        imageView2.setImageDrawable(sg.bigo.ads.common.utils.a.a(this.c, R.drawable.bigo_ad_ic_media_play));
        this.k.setVisibility(this.t ? 0 : 8);
        u.a(this.k, this, new FrameLayout.LayoutParams(iB3, iB3, 17), -1);
        this.p.c = this;
        setId(200012);
        setOnClickListener(onClickListener);
        b(0);
    }

    private void A() {
        if (this.n == null) {
            z();
        }
        this.n.setVisibility(8);
    }

    private void B() {
        if (this.o == null) {
            this.o = sg.bigo.ads.common.utils.a.a(getContext(), R.layout.bigo_ad_default_loading_layout, null, false);
        }
        View view = this.o;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        sg.bigo.ads.core.a.a aVar;
        int i;
        sg.bigo.ads.core.a.a aVar2 = this.e;
        if (aVar2 == null) {
            return;
        }
        Pair<Bitmap, String> pairBh = aVar2.bh();
        if (this.e.aZ()) {
            aVar = this.e;
            i = 0;
        } else if (pairBh == null) {
            aVar = this.e;
            i = 5;
        } else if (Objects.equals(pairBh.second, this.H)) {
            aVar = this.e;
            i = 1;
        } else {
            if (!Objects.equals(pairBh.second, this.I)) {
                return;
            }
            aVar = this.e;
            i = 2;
        }
        aVar.j(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() throws IllegalStateException {
        this.p.d();
        this.p.e();
    }

    private boolean y() {
        return this.v > 0;
    }

    private void z() {
        Context context = getContext();
        ProgressBar progressBar = new ProgressBar(context);
        this.n = progressBar;
        progressBar.setBackgroundColor(sg.bigo.ads.common.utils.a.c(context, android.R.color.transparent));
        s.a(context, this.n, R.drawable.bigo_ad_progressbar_white);
        this.n.setVisibility(8);
        u.a(this.n, this, new FrameLayout.LayoutParams(-2, -2, 17), -1);
    }

    @Override // sg.bigo.ads.core.player.b.a
    public final void d() throws IllegalStateException {
        sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "destroy player");
        d(false);
        x();
        setOnEventListener(null);
        this.n = null;
        sg.bigo.ads.common.n.d.a(this.w);
    }

    @Override // sg.bigo.ads.core.player.b.c.a
    public final void e_() {
        a("AdVideoStart", (int[]) null);
    }

    @Override // sg.bigo.ads.core.player.b.c.a
    public final void f() throws IllegalStateException {
        sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "onPlay");
        this.t = false;
        int i = this.r;
        if (i > 0) {
            this.p.a(i);
            this.r = -1;
        }
        a("AdVideoPlaying", (int[]) null);
    }

    @Override // sg.bigo.ads.core.player.b.c.a
    public final void g() {
        sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "onPause");
        a("AdVideoPaused", (int[]) null);
    }

    public final int getAdDuration() {
        return this.p.f();
    }

    public final int getAdRemainingTime() {
        return this.p.c();
    }

    public final ImageView getCoverView() {
        return this.l;
    }

    public final int getCurrentPos() {
        return this.q;
    }

    @Override // sg.bigo.ads.core.player.b.a
    public final int getPlayStatus() {
        return this.p.d;
    }

    @Override // sg.bigo.ads.core.player.b.c.a
    public final void h() {
        sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "onStop");
    }

    @Override // sg.bigo.ads.core.player.b.c.a
    public final void j() {
        this.t = true;
        AdImageView adImageView = this.l;
        if (adImageView != null) {
            adImageView.setVisibility(0);
        }
        this.k.setVisibility(this.u ? 8 : 0);
        this.k.setImageDrawable(sg.bigo.ads.common.utils.a.a(this.c, R.drawable.bigo_ad_ic_media_play));
        sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "onCompletion play");
        d(false);
        a("AdVideoComplete", (int[]) null);
    }

    @Override // sg.bigo.ads.core.player.b.c.a
    public final void k() {
        a("AdSizeChange", (int[]) null);
    }

    public final void l() {
        g gVar;
        if (this.e == null || (gVar = this.i) == null || !gVar.isAvailable() || this.K || this.e.bh() == null || this.e.bb()) {
            return;
        }
        Bitmap bitmap = (Bitmap) this.e.bh().first;
        this.K = true;
        B();
        a((e) bitmap);
        c cVar = this.p;
        a("AdBackupImgReady", new int[]{(cVar == null || TextUtils.isEmpty(cVar.b)) ? 0 : 1});
    }

    @Override // sg.bigo.ads.core.player.b.f
    public final boolean n() {
        return this.J;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "onDetachedFromWindow called");
        d(false);
        this.n = null;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "onVisibilityChanged visibility != VISIBLE");
            d(false);
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "onVisibilityChanged visibility == VISIBLE");
            d(true);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        View view;
        FrameLayout.LayoutParams layoutParams;
        super.onWindowVisibilityChanged(i);
        sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "onWindowVisibilityChanged: ".concat(String.valueOf(i)));
        View view2 = this.L;
        if (view2 != null) {
            if (i == 0) {
                u.b(view2);
                view = this.i;
                layoutParams = null;
            } else {
                u.b(this.i);
                view = this.L;
                layoutParams = new FrameLayout.LayoutParams(this.g, this.h);
            }
            u.a(view, this, layoutParams, 0);
        }
    }

    public final void setIVideoPlayerViewListener(b bVar) {
        this.M = bVar;
    }

    @Override // sg.bigo.ads.core.player.b.a
    public final void setMute(boolean z) {
        if (this.s == z) {
            this.z = false;
            return;
        }
        boolean zA = this.p.a(z);
        this.s = zA;
        ImageView imageView = this.j;
        if (imageView != null) {
            imageView.setImageDrawable(sg.bigo.ads.common.utils.a.a(this.c, zA ? R.drawable.bigo_ad_ic_media_mute : R.drawable.bigo_ad_ic_media_unmute));
        }
        if (!this.z && !this.A) {
            a("AdVolumeChange", new int[]{this.s ? 0 : 100});
        } else {
            this.z = false;
            this.A = false;
        }
    }

    public final void setPlayInfo$505cff1c(String str) {
        sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "setPlayInfo path=" + str + ",position=0");
        this.m = str;
        this.q = 0;
    }

    public final void setSeekPos(int i) {
        this.r = i;
    }

    @Override // sg.bigo.ads.core.player.b.f
    public final void setStatPrepareEventOnce(boolean z) {
        this.J = z;
    }

    public static /* synthetic */ void d(e eVar) {
        if (eVar.y()) {
            sg.bigo.ads.common.n.d.a(eVar.w);
            if (eVar.w == null) {
                eVar.w = new Runnable() { // from class: sg.bigo.ads.core.player.b.e.3
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalStateException {
                        e.this.x();
                        e.this.a("AdVideoTooLate", new int[]{MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_LOUDNESS_STRATEGY_3_WINDOW_PEAK});
                    }
                };
            }
            sg.bigo.ads.common.n.d.a(2, eVar.w, eVar.v);
        }
    }

    public static /* synthetic */ void g(e eVar) {
        if (eVar.o == null) {
            eVar.o = sg.bigo.ads.common.utils.a.a(eVar.getContext(), R.layout.bigo_ad_default_loading_layout, null, false);
        }
        View view = eVar.o;
        if (view != null) {
            u.a(view, eVar, new FrameLayout.LayoutParams(-2, -2, 17), -1);
            eVar.o.setVisibility(0);
        }
    }

    @Override // sg.bigo.ads.core.player.b.a
    public final boolean c() {
        return this.s;
    }

    @Override // sg.bigo.ads.core.player.b.f
    public final boolean e() {
        return this.p.e;
    }

    @Override // sg.bigo.ads.core.player.b.c.a
    public final void i() {
        String str;
        int adRemainingTime = getAdRemainingTime();
        if (this.F && (str = this.m) != null && !str.startsWith("file:")) {
            if (this.C == adRemainingTime) {
                if (!this.D) {
                    if (this.n == null) {
                        z();
                    }
                    this.n.setVisibility(0);
                    sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "onBuffering");
                    this.B = true;
                    a("AdVideoBuffering", (int[]) null);
                }
                this.D = true;
            } else {
                if (this.D) {
                    A();
                    sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "onBuffered");
                    this.B = false;
                    a("AdVideoBuffered", (int[]) null);
                }
                this.D = false;
            }
            this.C = adRemainingTime;
        }
        if (this.E <= 0) {
            int adDuration = getAdDuration();
            this.E = adDuration;
            if (adDuration <= 0) {
                return;
            }
        }
        int i = this.E;
        if (adRemainingTime > i) {
            adRemainingTime = i;
        }
        this.q = adRemainingTime;
        a("AdRemainingTimeChange", new int[]{adRemainingTime, i, (int) ((adRemainingTime * 100.0f) / i)});
    }

    public final void m() {
        g gVar;
        if (this.e == null || (gVar = this.i) == null || this.K || !gVar.isAvailable() || this.e.bb()) {
            return;
        }
        this.K = true;
        sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "real video is download success, update media player datasource:  " + this.e.c(getContext()));
        this.p.a(this.e.c(getContext().getApplicationContext()));
    }

    @Override // sg.bigo.ads.api.c.a
    public final void a() {
        c cVar = this.p;
        if (cVar.e && cVar.b()) {
            this.y = false;
            if (this.F) {
                A();
            }
            this.D = false;
            sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "pauseAd called");
        }
    }

    @Override // sg.bigo.ads.core.player.b.a
    public final void b() {
        if (this.f || this.t) {
            sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "tryStartAd, video is completed play, unregister it from list");
            d(false);
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "VideoPlayView", "try start play video ad");
            a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, long j, int i2) {
        sg.bigo.ads.core.a.a aVar = this.e;
        sg.bigo.ads.core.d.b.a(aVar, aVar != null ? aVar.aK() : "", i, j, i2);
    }

    @Override // sg.bigo.ads.core.player.b.c.a
    public final void a(int i, String str, int i2) {
        sg.bigo.ads.core.a.a aVar = this.e;
        sg.bigo.ads.core.d.b.a(aVar, aVar != null ? aVar.aK() : "", i, str, i2);
    }

    @Override // sg.bigo.ads.core.player.b.c.a
    public final void a(android.media.MediaPlayer mediaPlayer, int i) {
        sg.bigo.ads.common.n.d.a(this.w);
        A();
        B();
        boolean z = this.g == 0 && this.h == 0;
        this.g = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this.h = videoHeight;
        if (this.K || (z && this.g > 0 && videoHeight > 0)) {
            g gVar = this.i;
            gVar.a = this.g;
            gVar.b = videoHeight;
            gVar.requestLayout();
        }
        new HashMap();
        if (this.G > 0) {
            a(10, SystemClock.elapsedRealtime() - this.G, i);
            this.G = 0L;
        }
        if (this.J) {
            b(18);
        }
        if (this.y || y()) {
            this.y = false;
            b();
        } else {
            if (this.f || this.t) {
                return;
            }
            d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public <T> void a(T t) {
        if (t == 0) {
            return;
        }
        if (this.l == null) {
            AdImageView adImageView = new AdImageView(this.c);
            this.l = adImageView;
            adImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        u.a(this.l, this, new FrameLayout.LayoutParams(-1, -1, 17), -1);
        boolean z = false;
        if (t instanceof String) {
            String str = (String) t;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.l.setVisibility(0);
            AdImageView adImageView2 = this.l;
            sg.bigo.ads.core.a.a aVar = this.e;
            if (aVar != null && aVar.al()) {
                z = true;
            }
            adImageView2.a(str, z);
            return;
        }
        if (t instanceof Bitmap) {
            Bitmap bitmap = (Bitmap) t;
            this.l.setVisibility(0);
            this.l.setImageBitmap(bitmap);
            ImageView imageView = this.j;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            this.i.a = bitmap.getWidth();
            this.i.b = bitmap.getHeight();
            this.i.requestLayout();
        }
    }

    @Override // sg.bigo.ads.core.player.b.f
    public final void a(boolean z) {
        super.a(z);
        this.f = false;
        if (this.p.e) {
            if (!sg.bigo.ads.common.aa.b.a(getContext().getApplicationContext())) {
                sg.bigo.ads.common.t.a.b("VideoPlayView", "screen is off, start ad cancel");
                return;
            }
            if (this.p.a()) {
                this.E = getAdDuration();
                sg.bigo.ads.core.a.a aVar = this.e;
                if (aVar != null) {
                    aVar.j(0);
                }
            }
            AdImageView adImageView = this.l;
            if (adImageView != null) {
                adImageView.setVisibility(8);
            }
            this.k.setVisibility(8);
            d(true);
            return;
        }
        StringBuilder sb = new StringBuilder("incorrect status, the player is not prepared");
        sb.append(z ? " wating to play" : ", start ad failed");
        sg.bigo.ads.common.t.a.b("VideoPlayView", sb.toString());
        this.y = z;
        int i = this.a;
        if (i < 8) {
            int i2 = i + 1;
            this.a = i2;
            if (i2 == 8) {
                sg.bigo.ads.core.d.b.a(this.e, 3003, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_LOUDNESS_STRATEGY_3_WINDOW_PEAK, "Not prepared, src path = " + this.m);
            }
        }
    }

    @Override // sg.bigo.ads.core.player.b.c.a
    public final boolean a(int i) {
        sg.bigo.ads.common.t.a.a("VideoPlayView", "onInfo called, whatInfo = ".concat(String.valueOf(i)));
        if (i == 3) {
            sg.bigo.ads.common.t.a.a("VideoPlayView", "player pushed first video frame for rendering, video started");
            AdImageView adImageView = this.l;
            if (adImageView != null) {
                adImageView.setVisibility(8);
            }
            ImageView imageView = this.j;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        }
        return false;
    }

    @Override // sg.bigo.ads.core.player.b.c.a
    public final boolean a(int i, int i2) {
        if (i == 100) {
            this.p.e();
            this.p = new c();
        }
        sg.bigo.ads.common.t.a.a(2, "VideoPlayView", "An error occurred during the video playback: ".concat(String.valueOf(i)));
        a("AdError", new int[]{i, i2});
        if (i == -38) {
            sg.bigo.ads.common.t.a.a(0, "VideoPlayView", "onError code = -38, now reset status and init again.Range=" + this.q);
            this.p.a(this.m);
            return true;
        }
        sg.bigo.ads.common.t.a.a(0, "VideoPlayView", "onError code = " + i + ", now reset status and init again.Range=" + this.q);
        if (this.p.c() != 0) {
            return true;
        }
        c cVar = this.p;
        if (cVar.i >= 3) {
            return true;
        }
        cVar.b(15);
        return true;
    }
}
