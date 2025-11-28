package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.webkit.ProxyConfig;
import com.thinkup.basead.exoplayer.m0.nn;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.mm.o0o;
import com.thinkup.basead.exoplayer.mo;
import com.thinkup.basead.exoplayer.n0.on;
import com.thinkup.basead.exoplayer.o0;
import com.thinkup.basead.exoplayer.onm;
import com.thinkup.basead.exoplayer.oon;
import com.thinkup.basead.m.om;
import com.thinkup.basead.mm.oo;
import com.thinkup.basead.ui.animplayerview.BasePlayerView;
import com.thinkup.core.common.o.nm;
import com.thinkup.core.common.o.nn;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import java.io.File;
import java.util.List;

/* loaded from: classes7.dex */
public class PlayerView extends BasePlayerView {
    public static final String TAG = "PlayerView";
    int m;
    Object m0;
    private int m00;
    private int m0m;
    private int m0n;
    private int m0o;
    private boolean mm0;
    private boolean mmm;
    private boolean mmn;
    private boolean mmo;
    private Handler mn0;
    private Thread mnm;
    private boolean mnn;
    private boolean mno;
    private int mo0;
    private boolean mom;
    private boolean mon;
    private boolean moo;
    int n;
    private boolean n00;
    private oon.n n0m;
    private on n0n;
    private View n0o;
    private final long no0;
    private boolean nom;
    private long noo;
    int o;
    boolean o0;
    String om;
    private onm omn;
    oo on;
    private o0n on0;
    private String onm;
    private String onn;
    private TextureView ono;
    String oo;

    /* renamed from: com.thinkup.basead.ui.PlayerView$2, reason: invalid class name */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (((BasePlayerView) PlayerView.this).oon != null) {
                ((BasePlayerView) PlayerView.this).oon.m(1);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.PlayerView$4, reason: invalid class name */
    public class AnonymousClass4 extends oon.o {
        public AnonymousClass4() {
        }

        @Override // com.thinkup.basead.exoplayer.oon.o, com.thinkup.basead.exoplayer.oon.n
        public final void onPlayerError(com.thinkup.basead.exoplayer.on onVar) {
            boolean z;
            long jOo0;
            String str;
            super.onPlayerError(onVar);
            String str2 = "Play error and ExoPlayer have not message.";
            if (onVar != null) {
                int i = onVar.o0;
                z = true;
                if (i != 0) {
                    if (i == 1) {
                        str2 = "Play error, because have a RendererException.";
                    } else if (i == 2) {
                        str2 = "Play error, because have a UnexpectedException.";
                    }
                    z = false;
                } else {
                    str2 = "Play error, because have a SourceException.";
                }
                if (onVar.getCause() != null && !TextUtils.isEmpty(onVar.getCause().getMessage())) {
                    str2 = str2 + ",eception:" + onVar.getCause().getMessage();
                }
            } else {
                z = false;
            }
            PlayerView playerView = PlayerView.this;
            if (playerView.o0 && z) {
                playerView.om = str2;
                String str3 = PlayerView.TAG;
                PlayerView playerView2 = PlayerView.this;
                playerView2.o0 = false;
                PlayerView.mon(playerView2);
                return;
            }
            playerView.o0();
            if (((BasePlayerView) PlayerView.this).oon != null) {
                try {
                    jOo0 = PlayerView.this.omn.oo0();
                } catch (Throwable unused) {
                    jOo0 = 0;
                }
                String str4 = jOo0 <= 0 ? com.thinkup.basead.o0.on.o00 : com.thinkup.basead.o0.on.mn;
                String str5 = "videoUrl:" + PlayerView.this.onn + ",readyRate:" + PlayerView.this.n + ",cdRate:" + PlayerView.this.m + ",play process:" + jOo0;
                if (TextUtils.isEmpty(PlayerView.this.om)) {
                    str = str5 + ",localFileErrorMsg:" + str2;
                } else {
                    str = str5 + ",localFileErrorMsg:" + PlayerView.this.om + ",errorMsg:" + str2;
                }
                if (PlayerView.this.mmm) {
                    PlayerView.this.o(com.thinkup.basead.o0.on.o(str4, com.thinkup.basead.o0.on.m0n.concat(String.valueOf(str))));
                } else {
                    PlayerView.this.o(com.thinkup.basead.o0.on.o(str4, com.thinkup.basead.o0.on.mmn.concat(String.valueOf(str))));
                }
            }
        }

        @Override // com.thinkup.basead.exoplayer.oon.o, com.thinkup.basead.exoplayer.oon.n
        public final void onPlayerStateChanged(boolean z, int i) {
            super.onPlayerStateChanged(z, i);
            String str = PlayerView.TAG;
            if (i == 2) {
                if (!PlayerView.this.mmn) {
                    PlayerView.this.mmn = true;
                    PlayerView.mn0(PlayerView.this);
                }
                PlayerView playerView = PlayerView.this;
                PlayerView.m(playerView, playerView.omn.o0n());
                return;
            }
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                PlayerView.this.o0();
                if (((BasePlayerView) PlayerView.this).oo0) {
                    return;
                }
                PlayerView.n0n(PlayerView.this);
                PlayerView playerView2 = PlayerView.this;
                playerView2.m00 = playerView2.m0o;
                if (((BasePlayerView) PlayerView.this).oon != null) {
                    ((BasePlayerView) PlayerView.this).oon.n();
                }
                PlayerView.this.o(206);
                PlayerView.this.m0();
                return;
            }
            if (!PlayerView.this.mmm) {
                PlayerView.this.mmn = false;
                PlayerView playerView3 = PlayerView.this;
                playerView3.m0o = (int) playerView3.omn.o0n();
                PlayerView.n(PlayerView.this, r3.m0o);
                if (((BasePlayerView) PlayerView.this).oon != null) {
                    ((BasePlayerView) PlayerView.this).oon.m(PlayerView.this.m0o);
                }
                PlayerView.this.m0m = Math.round(r3.m0o * 0.25f);
                PlayerView.this.m0n = Math.round(r3.m0o * 0.5f);
                PlayerView.this.mo0 = Math.round(r3.m0o * 0.75f);
                PlayerView.m(PlayerView.this, r3.m0o);
                PlayerView.n00(PlayerView.this);
            }
            if (PlayerView.this.m00 > 0 && Math.abs(PlayerView.this.m00 - PlayerView.this.omn.oo0()) > 500) {
                PlayerView.this.omn.o(PlayerView.this.m00);
            }
            if (PlayerView.this.isPlaying()) {
                PlayerView.this.n();
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.PlayerView$5, reason: invalid class name */
    public class AnonymousClass5 implements on {
        public AnonymousClass5() {
        }

        @Override // com.thinkup.basead.exoplayer.n0.on
        public final void o() {
        }

        @Override // com.thinkup.basead.exoplayer.n0.on
        public final void o(int i, int i2) {
            PlayerView playerView = PlayerView.this;
            playerView.autoFitVideoSize(i, i2, playerView.ono);
        }
    }

    public PlayerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.onm = "";
        this.onn = "";
        this.m00 = -1;
        this.mm0 = false;
        this.mmo = false;
        this.mmm = false;
        this.mmn = false;
        this.m = 0;
        this.n = 0;
        this.o0 = false;
        this.oo = "";
        this.om = "";
        this.no0 = 5000L;
        this.noo = 0L;
        this.m0 = new Object();
        this.nom = true;
        setSaveEnabled(true);
        this.mn0 = new Handler(Looper.getMainLooper()) { // from class: com.thinkup.basead.ui.PlayerView.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (((BasePlayerView) PlayerView.this).oon == null) {
                    return;
                }
                PlayerView.this.m00 = message.what;
                if (!PlayerView.this.mmo && !((BasePlayerView) PlayerView.this).oo0) {
                    PlayerView.o0(PlayerView.this);
                    if (((BasePlayerView) PlayerView.this).oon != null) {
                        ((BasePlayerView) PlayerView.this).oon.o();
                    }
                    PlayerView.this.o(202);
                }
                if (((BasePlayerView) PlayerView.this).oon != null) {
                    ((BasePlayerView) PlayerView.this).oon.o(PlayerView.this.m00);
                }
                if (!PlayerView.this.moo && PlayerView.this.m00 >= PlayerView.this.m0m) {
                    PlayerView.n0(PlayerView.this);
                    if (((BasePlayerView) PlayerView.this).oon != null) {
                        ((BasePlayerView) PlayerView.this).oon.o(25);
                    }
                    PlayerView.this.o(203);
                } else if (!PlayerView.this.mom && PlayerView.this.m00 >= PlayerView.this.m0n) {
                    PlayerView.o0o(PlayerView.this);
                    if (((BasePlayerView) PlayerView.this).oon != null) {
                        ((BasePlayerView) PlayerView.this).oon.o(50);
                    }
                    PlayerView.this.o(204);
                } else if (!PlayerView.this.mon && PlayerView.this.m00 >= PlayerView.this.mo0) {
                    PlayerView.oom(PlayerView.this);
                    if (((BasePlayerView) PlayerView.this).oon != null) {
                        ((BasePlayerView) PlayerView.this).oon.o(75);
                    }
                    PlayerView.this.o(205);
                }
                if (PlayerView.this.nom || !PlayerView.this.n00) {
                    return;
                }
                int i = PlayerView.this.m00;
                PlayerView playerView = PlayerView.this;
                if (i < playerView.o || ((BasePlayerView) playerView).oon == null) {
                    return;
                }
                PlayerView.on0(PlayerView.this);
                ((BasePlayerView) PlayerView.this).oon.om();
            }
        };
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
    }

    public static /* synthetic */ void mn0(PlayerView playerView) {
        View view = playerView.n0o;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public static /* synthetic */ void mon(PlayerView playerView) {
        BasePlayerView.o oVar = playerView.oon;
        if (oVar != null) {
            oVar.om();
        }
        playerView.omn.o(playerView.on0);
    }

    public static /* synthetic */ boolean n0(PlayerView playerView) {
        playerView.moo = true;
        return true;
    }

    public static /* synthetic */ boolean n00(PlayerView playerView) {
        playerView.mmm = true;
        return true;
    }

    public static /* synthetic */ boolean n0n(PlayerView playerView) {
        playerView.oo0 = true;
        return true;
    }

    public static /* synthetic */ boolean o0o(PlayerView playerView) {
        playerView.mom = true;
        return true;
    }

    public static /* synthetic */ boolean on0(PlayerView playerView) {
        playerView.n00 = false;
        return false;
    }

    public static /* synthetic */ boolean oom(PlayerView playerView) {
        playerView.mon = true;
        return true;
    }

    public void autoFitVideoSize(int i, int i2, View view) {
        float fMax = Math.max(i / view.getMeasuredWidth(), i2 / view.getMeasuredHeight());
        int iCeil = (int) Math.ceil(r4 / fMax);
        int iCeil2 = (int) Math.ceil(r5 / fMax);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = iCeil;
        layoutParams.height = iCeil2;
        view.setLayoutParams(layoutParams);
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public long getCurrentPosition() {
        return Math.max(this.m00, 0);
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public long getVideoLength() {
        onm onmVar = this.omn;
        return onmVar != null ? onmVar.o0n() : this.m0o;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public boolean hasVideo() {
        return this.mnn;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void init(ooo oooVar, oom oomVar, boolean z, List<Bitmap> list, oo ooVar) {
        super.init(oooVar, oomVar, z, list, ooVar);
        this.on = ooVar;
        n(z);
        initMuteStatus(z);
        setVideoRateConfig(oooVar.o0m().noo(), oooVar.o0m().nom());
        load(oooVar.onn(), false);
    }

    public void initMuteStatus(boolean z) {
        this.mno = z;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public boolean isMute() {
        return this.mno;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public boolean isPlaying() {
        onm onmVar = this.omn;
        return onmVar != null && onmVar.mo0();
    }

    public void load(String str, boolean z) {
        this.onn = str;
        om.o();
        this.onm = om.o(4, str);
        if (!new File(this.onm).exists() && TextUtils.isEmpty(this.onn)) {
            o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mn, com.thinkup.basead.o0.on.mmm));
            return;
        }
        this.mnn = true;
        if (this.ono == null) {
            TextureView textureView = new TextureView(getContext());
            this.ono = textureView;
            textureView.setKeepScreenOn(true);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            removeAllViews();
            addView(this.ono, layoutParams);
        }
        if (this.omn == null) {
            this.omn = mo.o(new com.thinkup.basead.exoplayer.om(getContext()), new com.thinkup.basead.exoplayer.mo.n(), new o0());
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            this.n0m = anonymousClass4;
            this.omn.o(anonymousClass4);
            AnonymousClass5 anonymousClass5 = new AnonymousClass5();
            this.n0n = anonymousClass5;
            this.omn.o(anonymousClass5);
            this.omn.o(this.mno ? 0.0f : 1.0f);
            this.omn.o(z);
            o(om(), false);
        }
        setOnClickListener(new AnonymousClass2());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.omm) {
            return;
        }
        release(5);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        try {
            Bundle bundle = (Bundle) parcelable;
            Parcelable parcelable2 = bundle.getParcelable("superState");
            if (parcelable2 == null) {
                super.onRestoreInstanceState(parcelable);
                return;
            }
            super.onRestoreInstanceState(parcelable2);
            this.m00 = bundle.getInt("savePosition");
            this.moo = bundle.getBoolean("saveVideoPlay25");
            this.mom = bundle.getBoolean("saveVideoPlay50");
            this.mon = bundle.getBoolean("saveVideoPlay75");
            this.mmo = bundle.getBoolean("saveIsVideoStart");
            this.oo0 = bundle.getBoolean("saveIsVideoPlayCompletion");
            this.mno = bundle.getBoolean("saveIsMute");
            this.n00 = bundle.getBoolean("saveVideoNeedResumeByCdRate");
            onm onmVar = this.omn;
            if (onmVar != null) {
                onmVar.o(this.mno ? 0.0f : 1.0f);
            }
            bundle.toString();
        } catch (Throwable unused) {
            super.onRestoreInstanceState(parcelable);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        try {
            Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
            Bundle bundle = new Bundle();
            bundle.putParcelable("superState", parcelableOnSaveInstanceState);
            bundle.putInt("savePosition", this.m00);
            bundle.putBoolean("saveVideoPlay25", this.moo);
            bundle.putBoolean("saveVideoPlay50", this.mom);
            bundle.putBoolean("saveVideoPlay75", this.mon);
            bundle.putBoolean("saveIsVideoStart", this.mmo);
            bundle.putBoolean("saveIsVideoPlayCompletion", this.oo0);
            bundle.putBoolean("saveIsMute", this.mno);
            bundle.putBoolean("saveVideoNeedResumeByCdRate", this.n00);
            bundle.toString();
            return bundle;
        } catch (Throwable unused) {
            return super.onSaveInstanceState();
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void pause() {
        if (isPlaying()) {
            o(207);
        }
        o0();
        onm onmVar = this.omn;
        if (onmVar != null) {
            onmVar.o(false);
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void rePlayVideo() {
        if (this.omn != null) {
            this.m00 = 0;
            this.mmo = false;
            this.oo0 = false;
            synchronized (this.m0) {
                this.on = null;
            }
            o(om(), true);
            start();
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void release(final int i) {
        final long currentPosition = getCurrentPosition();
        final long videoLength = getVideoLength();
        o0();
        m0();
        if (!this.oo0) {
            o(211);
        }
        onm onmVar = this.omn;
        if (onmVar != null) {
            if (onmVar.mo0()) {
                this.omn.no();
            }
            oon.n nVar = this.n0m;
            if (nVar != null) {
                this.omn.m(nVar);
            }
            on onVar = this.n0n;
            if (onVar != null) {
                this.omn.m(onVar);
            }
            this.omn.nm();
            this.omn = null;
        }
        Handler handler = this.mn0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.mmm = false;
        if (!this.nom) {
            com.thinkup.core.common.res.m.n.o().o0(this.onn);
        }
        ooo oooVar = this.om0;
        if (oooVar == null || !oooVar.n()) {
            com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.basead.ui.PlayerView.6
                @Override // java.lang.Runnable
                public final void run() {
                    long jOo;
                    long jO0;
                    nm nmVarO;
                    if (((BasePlayerView) PlayerView.this).omo == null || ((BasePlayerView) PlayerView.this).om0 == null) {
                        return;
                    }
                    if (((BasePlayerView) PlayerView.this).om0 == null || (nmVarO = nn.o().o(((BasePlayerView) PlayerView.this).om0.onn())) == null) {
                        jOo = 0;
                        jO0 = 0;
                    } else {
                        jOo = nmVarO.oo();
                        jO0 = nmVarO.o0();
                    }
                    com.thinkup.core.common.oo0.oo.m(((BasePlayerView) PlayerView.this).omo, ((BasePlayerView) PlayerView.this).om0, i, currentPosition, jOo, videoLength, jO0);
                }
            }, 8);
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void setListener(BasePlayerView.o oVar) {
        this.oon = oVar;
    }

    public void setLoadingView(View view) {
        this.n0o = view;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void setMute(boolean z) {
        this.mno = z;
        if (z) {
            onm onmVar = this.omn;
            if (onmVar != null) {
                onmVar.o(0.0f);
            }
            BasePlayerView.o oVar = this.oon;
            if (oVar != null) {
                oVar.o0();
            }
        } else {
            onm onmVar2 = this.omn;
            if (onmVar2 != null) {
                onmVar2.o(1.0f);
            }
            BasePlayerView.o oVar2 = this.oon;
            if (oVar2 != null) {
                oVar2.oo();
            }
        }
        n(z);
        o(212);
    }

    public void setVideoRateConfig(int i, int i2) {
        this.n = i;
        this.m = i2;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void start() {
        View view = this.n0o;
        if (view != null) {
            view.setVisibility(8);
        }
        if (!isPlaying()) {
            o(208);
        }
        onm onmVar = this.omn;
        if (onmVar != null) {
            onmVar.o(true);
        }
        n();
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void stop() {
        onm onmVar = this.omn;
        if (onmVar != null) {
            onmVar.no();
        }
        m0();
    }

    private void mm() {
        synchronized (this.m0) {
            this.on = null;
        }
    }

    private void mo() {
        BasePlayerView.o oVar = this.oon;
        if (oVar != null) {
            oVar.om();
        }
        this.omn.o(this.on0);
    }

    public static /* synthetic */ boolean o0(PlayerView playerView) {
        playerView.mmo = true;
        return true;
    }

    private void on() {
        if (this.ono == null) {
            TextureView textureView = new TextureView(getContext());
            this.ono = textureView;
            textureView.setKeepScreenOn(true);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            removeAllViews();
            addView(this.ono, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0() {
        this.mm0 = false;
        this.mnm = null;
        this.noo = 0L;
    }

    private String om() {
        if (new File(this.onm).exists()) {
            return this.onm;
        }
        return this.onn;
    }

    private boolean oo() {
        if (!new File(this.onm).exists() && TextUtils.isEmpty(this.onn)) {
            return true;
        }
        this.mnn = true;
        return false;
    }

    private void m() {
        View view = this.n0o;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        if (this.mnm != null) {
            return;
        }
        this.mm0 = true;
        this.noo = 0L;
        Thread thread = new Thread(new Runnable() { // from class: com.thinkup.basead.ui.PlayerView.3
            @Override // java.lang.Runnable
            public final void run() {
                while (PlayerView.this.mm0) {
                    if (((BasePlayerView) PlayerView.this).oo0 || !PlayerView.this.isPlaying() || PlayerView.this.mn0 == null) {
                        if (PlayerView.this.noo == 0) {
                            PlayerView.this.noo = SystemClock.elapsedRealtime();
                        }
                        try {
                            Thread.sleep(10L);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        if (SystemClock.elapsedRealtime() - PlayerView.this.noo > 5000 && PlayerView.this.noo != 0) {
                            if (((BasePlayerView) PlayerView.this).oon != null) {
                                com.thinkup.core.common.n.o0n.m().m(new Runnable() { // from class: com.thinkup.basead.ui.PlayerView.3.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        PlayerView.this.m(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mn, "Video player error!Buffer timeout"));
                                    }
                                });
                            }
                            PlayerView.this.o0();
                        }
                    } else {
                        PlayerView.this.noo = 0L;
                        try {
                            PlayerView.this.mn0.sendEmptyMessage((int) PlayerView.this.omn.oo0());
                        } catch (Throwable unused) {
                        }
                        try {
                            Thread.sleep(200L);
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                }
            }
        });
        this.mnm = thread;
        thread.setName("thinkup_type_player_progress");
        this.mnm.start();
    }

    private void m(boolean z) {
        if (this.omn == null) {
            this.omn = mo.o(new com.thinkup.basead.exoplayer.om(getContext()), new com.thinkup.basead.exoplayer.mo.n(), new o0());
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            this.n0m = anonymousClass4;
            this.omn.o(anonymousClass4);
            AnonymousClass5 anonymousClass5 = new AnonymousClass5();
            this.n0n = anonymousClass5;
            this.omn.o(anonymousClass5);
            this.omn.o(this.mno ? 0.0f : 1.0f);
            this.omn.o(z);
            o(om(), false);
        }
    }

    private void o() {
        View view = this.n0o;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private void o(long j) {
        BasePlayerView.o oVar;
        if (this.nom) {
            return;
        }
        int i = this.n;
        if (i > 0 && i < 100) {
            if (this.m > i) {
                this.m = i / 2;
            }
            if (this.m == 0) {
                this.o = 0;
                this.n00 = true;
            } else if (j > 0) {
                this.o = Math.round(((r0 * 1.0f) / 100.0f) * j) - 2000;
                this.n00 = true;
            }
            if (this.o > 0 || !this.n00 || (oVar = this.oon) == null) {
                return;
            }
            this.n00 = false;
            oVar.om();
            return;
        }
        this.n00 = false;
    }

    private void n(boolean z) {
        synchronized (this.m0) {
            try {
                oo ooVar = this.on;
                if (ooVar != null) {
                    ooVar.o(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void n(PlayerView playerView, long j) {
        synchronized (playerView.m0) {
            try {
                oo ooVar = playerView.on;
                if (ooVar != null) {
                    ooVar.o(j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void m(long j) {
        synchronized (this.m0) {
            try {
                oo ooVar = this.on;
                if (ooVar != null) {
                    ooVar.o(j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void m(PlayerView playerView, long j) {
        BasePlayerView.o oVar;
        if (playerView.nom) {
            return;
        }
        int i = playerView.n;
        if (i > 0 && i < 100) {
            if (playerView.m > i) {
                playerView.m = i / 2;
            }
            if (playerView.m == 0) {
                playerView.o = 0;
                playerView.n00 = true;
            } else if (j > 0) {
                playerView.o = Math.round(((r0 * 1.0f) / 100.0f) * j) - 2000;
                playerView.n00 = true;
            }
            if (playerView.o > 0 || !playerView.n00 || (oVar = playerView.oon) == null) {
                return;
            }
            playerView.n00 = false;
            oVar.om();
            return;
        }
        playerView.n00 = false;
    }

    private void o(String str, boolean z) {
        while (true) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (this.omn == null) {
                    o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mn, "Player show fail with some internal error"));
                    return;
                }
                this.o0 = TextUtils.equals(str, this.onm);
                if (TextUtils.equals(str, this.onn) && this.n > 0) {
                    if (z) {
                        com.thinkup.core.common.oo0.oo.m("Video Play Fail:Play Network Url", "AdxPlayer videoUrl:" + str + ",readyRate:" + this.n + ",maxVideoCacheSize:" + nn.o().n() + ",lastRecycleCheckDownloadedFileSize:" + nn.o().o0() + ",isChaoDi:true,ChaoDiThrowableMsg:" + this.oo, com.thinkup.core.common.n.o0n.m().o0m());
                    } else {
                        com.thinkup.core.common.oo0.oo.m("Video Play Fail:Play Network Url", "AdxPlayer videoUrl:" + str + ",readyRate:" + this.n + ",maxVideoCacheSize:" + nn.o().n() + ",lastRecycleCheckDownloadedFileSize:" + nn.o().o0(), com.thinkup.core.common.n.o0n.m().o0m());
                    }
                }
                Uri uri = Uri.parse(str);
                if (str.toLowerCase().startsWith(ProxyConfig.MATCH_HTTP)) {
                    this.on0 = new nn.n(new o0o("TU_ExoPlayer")).m(uri);
                    this.nom = true;
                } else {
                    this.on0 = new nn.n(new com.thinkup.basead.exoplayer.mm.nn(getContext(), "TU_ExoPlayer")).m(uri);
                    this.nom = false;
                }
                this.omn.o(this.ono);
                this.omn.o(this.on0);
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                if (TextUtils.equals(str, this.onn) || z) {
                    o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mn, th.getMessage()));
                } else {
                    this.oo = th.getMessage();
                    str = this.onn;
                    z = true;
                }
            }
        }
        o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mn, th.getMessage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(int i) {
        synchronized (this.m0) {
            try {
                oo ooVar = this.on;
                if (ooVar != null) {
                    ooVar.o(i, (View) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(boolean z) {
        if (!new File(this.onm).exists() && TextUtils.isEmpty(this.onn)) {
            o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mn, com.thinkup.basead.o0.on.mmm));
            return;
        }
        this.mnn = true;
        if (this.ono == null) {
            TextureView textureView = new TextureView(getContext());
            this.ono = textureView;
            textureView.setKeepScreenOn(true);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            removeAllViews();
            addView(this.ono, layoutParams);
        }
        if (this.omn == null) {
            this.omn = mo.o(new com.thinkup.basead.exoplayer.om(getContext()), new com.thinkup.basead.exoplayer.mo.n(), new o0());
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            this.n0m = anonymousClass4;
            this.omn.o(anonymousClass4);
            AnonymousClass5 anonymousClass5 = new AnonymousClass5();
            this.n0n = anonymousClass5;
            this.omn.o(anonymousClass5);
            this.omn.o(this.mno ? 0.0f : 1.0f);
            this.omn.o(z);
            o(om(), false);
        }
        setOnClickListener(new AnonymousClass2());
    }
}
