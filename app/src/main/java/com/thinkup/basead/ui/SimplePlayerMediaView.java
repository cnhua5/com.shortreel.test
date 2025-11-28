package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.thinkup.basead.mm.oo;
import com.thinkup.basead.ui.animplayerview.BasePlayerView;
import com.thinkup.basead.ui.component.o;
import com.thinkup.basead.ui.improveclick.mn;
import com.thinkup.basead.ui.o;
import com.thinkup.core.basead.ui.web.WebProgressBarView;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o.om;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.m;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public class SimplePlayerMediaView extends FrameLayout implements o {
    protected WebProgressBarView m;
    ImageView m0;
    ImageView mm;
    View mn;
    ImageView mo;
    long n;
    View.OnClickListener n0;
    String nm;
    boolean nn;
    boolean no;
    protected com.thinkup.basead.ui.component.o o;
    o.InterfaceC0518o o0;
    boolean o00;
    int o0m;
    private MuteImageView o0n;
    int o0o;
    om.m om;
    private boolean om0;
    private oo omo;
    ImageView on;
    com.thinkup.core.common.ooo.o.n oo;
    private final AtomicBoolean oo0;
    private final String oom;
    private final String oon;
    private final String ooo;

    public SimplePlayerMediaView(@NonNull Context context) {
        this(context, null);
    }

    @Override // com.thinkup.basead.ui.o
    public void destroyPlayerView(int i) {
        com.thinkup.basead.ui.component.o oVar = this.o;
        if (oVar != null) {
            oVar.om(i);
        }
    }

    @Override // com.thinkup.basead.ui.o
    public long getVideoCurrentPosition() {
        com.thinkup.basead.ui.component.o oVar = this.o;
        if (oVar != null) {
            return oVar.mo();
        }
        return 0L;
    }

    @Override // com.thinkup.basead.ui.o
    public void initPlayerView(final ooo oooVar, final oom oomVar, o.InterfaceC0509o interfaceC0509o, oo ooVar) {
        o();
        if (oooVar != null && oooVar.o0m() != null) {
            this.o0m = oooVar.o0m().m0nn();
        }
        this.om = new om.m(this.o0m);
        this.omo = ooVar;
        this.m = (WebProgressBarView) findViewById(o0o.o(getContext(), "myoffer_player_view_progress_bar_id", "id"));
        this.on = (ImageView) findViewById(o0o.o(getContext(), "myoffer_player_view_resume_img_id", "id"));
        this.mo = (ImageView) findViewById(o0o.o(getContext(), "myoffer_player_view_cover_img_id", "id"));
        this.mm = (ImageView) findViewById(o0o.o(getContext(), "myoffer_player_view_cover_icon_id", "id"));
        ImageView imageView = this.on;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.SimplePlayerMediaView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SimplePlayerMediaView simplePlayerMediaView = SimplePlayerMediaView.this;
                    simplePlayerMediaView.no = false;
                    simplePlayerMediaView.on.setVisibility(8);
                    com.thinkup.basead.ui.component.o oVar = SimplePlayerMediaView.this.o;
                    if (oVar != null) {
                        oVar.o0();
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(o0o.o(getContext(), "myoffer_player_view_replay_img_id", "id"));
        this.m0 = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.SimplePlayerMediaView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.thinkup.basead.ui.component.o oVar = SimplePlayerMediaView.this.o;
                    if (oVar != null) {
                        oVar.nm();
                        SimplePlayerMediaView.this.m0.setVisibility(8);
                    }
                }
            });
        }
        this.o0o = oomVar.nn.no0() <= 0 ? 100 : oomVar.nn.no0();
        this.mn = findViewById(o0o.o(getContext(), "myoffer_player_view_fail_id", "id"));
        com.thinkup.basead.ui.component.o oVar = new com.thinkup.basead.ui.component.o(this, oomVar, oooVar);
        this.o = oVar;
        oVar.nn();
        this.o.o(interfaceC0509o);
        this.o.o(new BasePlayerView.o() { // from class: com.thinkup.basead.ui.SimplePlayerMediaView.3
            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void m() {
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void n() {
                WebProgressBarView webProgressBarView;
                SimplePlayerMediaView simplePlayerMediaView = SimplePlayerMediaView.this;
                if (simplePlayerMediaView.n > 0 && (webProgressBarView = simplePlayerMediaView.m) != null) {
                    if (webProgressBarView.getVisibility() != 0) {
                        SimplePlayerMediaView.this.m.setVisibility(0);
                    }
                    SimplePlayerMediaView.this.m.setProgress(100);
                }
                o.InterfaceC0518o interfaceC0518o = SimplePlayerMediaView.this.o0;
                if (interfaceC0518o != null) {
                    interfaceC0518o.onVideoAdComplete();
                }
                ImageView imageView3 = SimplePlayerMediaView.this.m0;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void o(int i) {
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void o0() {
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void om() {
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void oo() {
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void m(int i) {
                SimplePlayerMediaView simplePlayerMediaView;
                View.OnClickListener onClickListener;
                com.thinkup.basead.ui.component.o oVar2;
                if ((SimplePlayerMediaView.this.om0 || oomVar.nn.m0m() == 0) && (onClickListener = (simplePlayerMediaView = SimplePlayerMediaView.this).n0) != null) {
                    onClickListener.onClick(simplePlayerMediaView);
                } else {
                    if (!String.valueOf(oomVar.mm).equals("0") || (oVar2 = SimplePlayerMediaView.this.o) == null || oVar2.mn() || !SimplePlayerMediaView.this.o.mm()) {
                        return;
                    }
                    SimplePlayerMediaView.this.m();
                }
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void o() {
                ImageView imageView3 = SimplePlayerMediaView.this.mo;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                ImageView imageView4 = SimplePlayerMediaView.this.mm;
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
                SimplePlayerMediaView simplePlayerMediaView = SimplePlayerMediaView.this;
                o.InterfaceC0518o interfaceC0518o = simplePlayerMediaView.o0;
                if (interfaceC0518o != null) {
                    interfaceC0518o.onVideoAdStartPlay(simplePlayerMediaView.n);
                }
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void m(long j) {
                WebProgressBarView webProgressBarView;
                SimplePlayerMediaView simplePlayerMediaView = SimplePlayerMediaView.this;
                simplePlayerMediaView.n = j;
                if (j <= 0 || (webProgressBarView = simplePlayerMediaView.m) == null) {
                    return;
                }
                webProgressBarView.setVisibility(0);
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void o(long j) {
                com.thinkup.basead.ui.component.o oVar2;
                WebProgressBarView webProgressBarView;
                SimplePlayerMediaView simplePlayerMediaView = SimplePlayerMediaView.this;
                if (simplePlayerMediaView.n > 0 && (webProgressBarView = simplePlayerMediaView.m) != null) {
                    if (webProgressBarView.getVisibility() != 0) {
                        SimplePlayerMediaView.this.m.setVisibility(0);
                    }
                    SimplePlayerMediaView.this.m.setProgress((int) ((j * 100.0d) / r0.n));
                }
                SimplePlayerMediaView simplePlayerMediaView2 = SimplePlayerMediaView.this;
                o.InterfaceC0518o interfaceC0518o = simplePlayerMediaView2.o0;
                if (interfaceC0518o != null) {
                    interfaceC0518o.onProgressUpdate(j, simplePlayerMediaView2.n);
                }
                ImageView imageView3 = SimplePlayerMediaView.this.m0;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                View view = SimplePlayerMediaView.this.mn;
                if (view != null) {
                    view.setVisibility(8);
                }
                SimplePlayerMediaView simplePlayerMediaView3 = SimplePlayerMediaView.this;
                if (simplePlayerMediaView3.no || (oVar2 = simplePlayerMediaView3.o) == null || simplePlayerMediaView3.om.o(simplePlayerMediaView3, oVar2.n0(), 50, 0)) {
                    return;
                }
                SimplePlayerMediaView.this.o.o0(2);
                SimplePlayerMediaView.this.n();
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void o(com.thinkup.basead.o0.om omVar) {
                o.InterfaceC0518o interfaceC0518o = SimplePlayerMediaView.this.o0;
                if (interfaceC0518o != null) {
                    interfaceC0518o.onVideoError(omVar.o(), omVar.m());
                }
                SimplePlayerMediaView.this.no = true;
                com.thinkup.core.common.oo0.oo.o(oomVar, oooVar, 2, omVar.n());
                if (SimplePlayerMediaView.this.o.mo() > 0) {
                    SimplePlayerMediaView simplePlayerMediaView = SimplePlayerMediaView.this;
                    if (simplePlayerMediaView.m0 != null) {
                        WebProgressBarView webProgressBarView = simplePlayerMediaView.m;
                        if (webProgressBarView != null) {
                            webProgressBarView.setVisibility(8);
                        }
                        SimplePlayerMediaView.this.m0.setVisibility(0);
                        return;
                    }
                }
                View view = SimplePlayerMediaView.this.mn;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
        });
        if (!TextUtils.isEmpty(oooVar.on0()) && this.mo != null) {
            com.thinkup.core.common.res.m.o(getContext()).o(new com.thinkup.core.common.res.oo(1, oooVar.on0()), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new m.o() { // from class: com.thinkup.basead.ui.SimplePlayerMediaView.4
                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str, String str2) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str, Bitmap bitmap) {
                    if (TextUtils.equals(str, oooVar.on0())) {
                        ImageView imageView3 = SimplePlayerMediaView.this.mm;
                        if (imageView3 != null) {
                            imageView3.setVisibility(8);
                        }
                        SimplePlayerMediaView.this.mo.setImageBitmap(bitmap);
                    }
                }
            });
        }
        setAutoPlay(this.nm);
        MuteImageView muteImageView = (MuteImageView) findViewById(o0o.o(getContext(), "myoffer_btn_mute_id", "id"));
        this.o0n = muteImageView;
        if (muteImageView != null) {
            muteImageView.setMute(this.nn);
            this.o0n.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.SimplePlayerMediaView.5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SimplePlayerMediaView simplePlayerMediaView = SimplePlayerMediaView.this;
                    if (simplePlayerMediaView.o == null || simplePlayerMediaView.o0n == null) {
                        return;
                    }
                    if (SimplePlayerMediaView.this.o.om()) {
                        SimplePlayerMediaView.this.o0n.setMute(false);
                        SimplePlayerMediaView.this.o.n(false);
                    } else {
                        SimplePlayerMediaView.this.o0n.setMute(true);
                        SimplePlayerMediaView.this.o.n(true);
                    }
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.thinkup.basead.ui.component.o oVar = this.o;
        if (oVar != null && !this.o00) {
            this.o00 = true;
            oVar.o(this.nn, (List<Bitmap>) null, this.omo);
        }
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.thinkup.core.common.ooo.o.n nVar = this.oo;
        if (nVar != null) {
            nVar.m();
            this.oo = null;
        }
        this.oo0.set(false);
        com.thinkup.basead.ui.component.o oVar = this.o;
        if (oVar != null) {
            oVar.o0(4);
        }
    }

    @Override // com.thinkup.basead.ui.o
    public void pauseVideo() {
        com.thinkup.basead.ui.component.o oVar = this.o;
        if (oVar != null) {
            oVar.o0(3);
        }
    }

    @Override // com.thinkup.basead.ui.o
    public void resumeVideo() {
        com.thinkup.basead.ui.component.o oVar = this.o;
        if (oVar != null) {
            if (this.no || !this.om.o(this, oVar.n0(), 50, 0)) {
                n();
            } else {
                this.o.o0();
            }
        }
    }

    @Override // com.thinkup.basead.ui.o
    public void setAutoPlay(String str) {
        boolean zO0;
        this.nm = str;
        str.getClass();
        zO0 = true;
        switch (str) {
            case "1":
                break;
            case "2":
                zO0 = o0o.o0(getContext());
                break;
            case "3":
            default:
                zO0 = false;
                break;
        }
        if (zO0) {
            return;
        }
        m();
    }

    @Override // com.thinkup.basead.ui.o
    public void setIsMuted(boolean z) {
        this.nn = z;
        MuteImageView muteImageView = this.o0n;
        if (muteImageView != null) {
            muteImageView.setMute(z);
        }
        com.thinkup.basead.ui.component.o oVar = this.o;
        if (oVar != null) {
            oVar.n(z);
        }
    }

    @Override // com.thinkup.basead.ui.o
    public void setPlayerOnClickListener(View.OnClickListener onClickListener) {
        this.n0 = onClickListener;
    }

    @Override // com.thinkup.basead.ui.o
    public void setTUImproveClickViewController(mn mnVar) {
        com.thinkup.basead.ui.component.o oVar = this.o;
        if (oVar != null) {
            oVar.o(mnVar);
        }
    }

    @Override // com.thinkup.basead.ui.o
    public void setVideoListener(o.InterfaceC0518o interfaceC0518o) {
        this.o0 = interfaceC0518o;
    }

    public void setmIsPureMode(boolean z) {
        this.om0 = z;
    }

    public SimplePlayerMediaView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.no = true;
        com.thinkup.basead.ui.component.o oVar = this.o;
        if (oVar != null && oVar.mm()) {
            this.o.o0(1);
        }
        ImageView imageView = this.on;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        if (this.oo == null) {
            int i = this.o0m;
            getContext();
            this.oo = new com.thinkup.core.common.ooo.o.n(i, this.o0o);
        }
        if (this.no || this.oo0.get()) {
            return;
        }
        this.oo0.set(true);
        this.oo.o(this, new com.thinkup.core.common.ooo.o.o() { // from class: com.thinkup.basead.ui.SimplePlayerMediaView.6
            @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
            public final int getImpressionMinPercentageViewed() {
                return 50;
            }

            @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
            public final void recordImpression(View view) {
                com.thinkup.basead.ui.component.o oVar;
                SimplePlayerMediaView.this.oo0.set(false);
                SimplePlayerMediaView simplePlayerMediaView = SimplePlayerMediaView.this;
                if (simplePlayerMediaView.no || (oVar = simplePlayerMediaView.o) == null) {
                    return;
                }
                oVar.o0();
            }
        });
    }

    private void o0() {
        com.thinkup.core.common.ooo.o.n nVar = this.oo;
        if (nVar != null) {
            nVar.m();
            this.oo = null;
        }
        this.oo0.set(false);
    }

    public void o() {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_simple_player_media_ad_view", "layout"), this);
    }

    public SimplePlayerMediaView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.no = false;
        this.oo0 = new AtomicBoolean(false);
        this.ooo = "1";
        this.oom = "2";
        this.oon = "3";
        this.nm = "1";
        this.nn = true;
        this.o00 = false;
        this.o0o = 0;
        this.om0 = false;
        this.o0m = 1;
    }
}
