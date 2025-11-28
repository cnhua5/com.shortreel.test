package com.bytedance.sdk.shortplay.a.a;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bumptech.glide.O0Oo0O0Oo0;
import com.bytedance.sdk.shortplay.a.d;
import com.bytedance.sdk.shortplay.a.f;
import com.bytedance.sdk.shortplay.a.i;
import com.bytedance.sdk.shortplay.a.l;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.a.p;
import com.bytedance.sdk.shortplay.a.r;
import com.bytedance.sdk.shortplay.api.EpisodeData;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.bytedance.sdk.shortplay.api.view.PSErrorView;
import com.bytedance.sdk.shortplay.api.view.PSPlayLoadingView;
import com.bytedance.sdk.shortplay.api.view.PSSeekBar;
import com.bytedance.sdk.shortplay.api.view.PSVideoProgressBar;
import com.pssdk.publish_module.R$id;
import com.pssdk.publish_module.R$string;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class g extends e implements TextureView.SurfaceTextureListener, r.a, PSSDK.ShortPlayBlockResultListener, PSErrorView.RetryClickListener {
    private final TextView a;
    private final TextView b;
    private final r c;
    private final PSVideoProgressBar d;
    private final PSErrorView e;
    private final ImageView f;
    private final f g;
    private final PSSDK.DetailPageConfig h;
    private final h i;
    private final ImageView j;
    private final PSPlayLoadingView k;
    private final FrameLayout l;
    private final boolean m;
    private boolean n;
    private i o;
    private PSSDK.IControlLoadingView p;
    private View q;
    private int r;

    /* renamed from: com.bytedance.sdk.shortplay.a.a.g$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PSSDK.ControlViewType.values().length];
            a = iArr;
            try {
                iArr[PSSDK.ControlViewType.Like.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[PSSDK.ControlViewType.Collect.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class a implements View.OnClickListener {
        final PSSDK.IControlStatusView a;
        i b;
        private final g c;

        public a(g gVar, PSSDK.IControlStatusView iControlStatusView) {
            this.c = gVar;
            this.a = iControlStatusView;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            EpisodeData episodeData;
            ShortPlay shortPlay;
            PSSDK.IControlStatusView iControlStatusView = this.a;
            i iVar = this.b;
            PSSDK.ControlStatus currentStatus = iControlStatusView.getCurrentStatus(iVar.a, iVar.b.index);
            PSSDK.IControlStatusView iControlStatusView2 = this.a;
            i iVar2 = this.b;
            PSSDK.ControlStatus controlStatusOnClicked = iControlStatusView2.onClicked(iVar2.a, iVar2.b.index, currentStatus);
            if (controlStatusOnClicked == null || controlStatusOnClicked == currentStatus) {
                return;
            }
            int i = AnonymousClass4.a[this.a.getControlViewType().ordinal()];
            int i2 = 0;
            if (i == 1) {
                i iVar3 = this.b;
                long j = iVar3.a.id;
                long j2 = iVar3.b.id;
                PSSDK.ControlStatus controlStatus = PSSDK.ControlStatus.Selected;
                com.bytedance.sdk.shortplay.a.f.a(j, j2, controlStatusOnClicked == controlStatus, null);
                if (controlStatusOnClicked == controlStatus) {
                    episodeData = this.b.b;
                    episodeData.isLiked = true;
                    i2 = episodeData.totalLikeCount + 1;
                } else {
                    episodeData = this.b.b;
                    episodeData.isLiked = false;
                    int i3 = episodeData.totalLikeCount - 1;
                    episodeData.totalLikeCount = i3;
                    if (i3 < 0) {
                    }
                }
                episodeData.totalLikeCount = i2;
            } else if (i == 2) {
                long j3 = this.b.a.id;
                PSSDK.ControlStatus controlStatus2 = PSSDK.ControlStatus.Selected;
                com.bytedance.sdk.shortplay.a.f.a(j3, controlStatusOnClicked == controlStatus2, (PSSDK.ActionResultListener) null);
                if (controlStatusOnClicked == controlStatus2) {
                    shortPlay = this.b.a;
                    shortPlay.isCollected = true;
                    i2 = shortPlay.totalCollectCount + 1;
                } else {
                    shortPlay = this.b.a;
                    shortPlay.isCollected = false;
                    int i4 = shortPlay.totalCollectCount - 1;
                    shortPlay.totalCollectCount = i4;
                    if (i4 < 0) {
                    }
                    this.c.g.notifyItemChanged(this.c.getAdapterPosition() - 1);
                    this.c.g.notifyItemChanged(this.c.getAdapterPosition() + 1);
                }
                shortPlay.totalCollectCount = i2;
                this.c.g.notifyItemChanged(this.c.getAdapterPosition() - 1);
                this.c.g.notifyItemChanged(this.c.getAdapterPosition() + 1);
            }
            PSSDK.IControlStatusView iControlStatusView3 = this.a;
            i iVar4 = this.b;
            ShortPlay shortPlay2 = iVar4.a;
            EpisodeData episodeData2 = iVar4.b;
            iControlStatusView3.setCurrentStatus(shortPlay2, episodeData2.index, controlStatusOnClicked, new PSSDK.StatusExtraInfo(shortPlay2, episodeData2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NonNull View view, f fVar, final PSSDK.DetailPageConfig detailPageConfig, final h hVar) {
        ViewGroup viewGroup;
        super(view);
        this.g = fVar;
        this.h = detailPageConfig;
        this.i = hVar;
        Context context = view.getContext();
        TextureView textureView = (TextureView) view.findViewById(R$id.pssdk_video_texture_view);
        textureView.setSurfaceTextureListener(this);
        this.a = (TextView) view.findViewById(R$id.pssdk_shortplay_title);
        this.b = (TextView) view.findViewById(R$id.pssdk_shortplay_desc);
        r rVar = new r(context, textureView, detailPageConfig, hVar);
        this.c = rVar;
        rVar.c = this;
        PSVideoProgressBar pSVideoProgressBar = (PSVideoProgressBar) view.findViewById(R$id.pssdk_video_progress_bar);
        this.d = pSVideoProgressBar;
        boolean z = detailPageConfig.displayProgressBar;
        this.m = z;
        if (z) {
            pSVideoProgressBar.setSeekBarChangeListener(new PSSeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.shortplay.a.a.g.1
                @Override // com.bytedance.sdk.shortplay.api.view.PSSeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(int i, boolean z2) {
                }

                @Override // com.bytedance.sdk.shortplay.api.view.PSSeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(PSSeekBar pSSeekBar) {
                }

                @Override // com.bytedance.sdk.shortplay.api.view.PSSeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(PSSeekBar pSSeekBar) {
                    g.this.c.a(pSSeekBar.getProgress());
                }
            });
        }
        ((FrameLayout.LayoutParams) pSVideoProgressBar.getLayoutParams()).bottomMargin = p.a(l.a(), detailPageConfig.videoProgressBarMarginToBottom);
        PSErrorView pSErrorView = (PSErrorView) view.findViewById(R$id.pssdk_error_view);
        this.e = pSErrorView;
        pSErrorView.setRetryClickListener(this);
        this.f = (ImageView) view.findViewById(R$id.pssdk_video_cover_item);
        this.j = (ImageView) view.findViewById(R$id.pssdk_item_video_play);
        this.k = (PSPlayLoadingView) view.findViewById(R$id.pssdk_load_view);
        this.l = (FrameLayout) view.findViewById(R$id.fl_custom_view);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.shortplay.a.a.g.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PSSDK.IClickInterceptor iClickInterceptor = detailPageConfig.videoClickInterceptor;
                if (iClickInterceptor != null && iClickInterceptor.onInterceptClick()) {
                    com.bytedance.sdk.shortplay.a.e.a("video click event is intercepted");
                    return;
                }
                if (!g.this.c.d) {
                    g.this.n = false;
                    g.this.a();
                    hVar.c();
                } else if (g.this.c.b()) {
                    g.this.n = true;
                    g.this.c.a();
                } else {
                    g.this.n = false;
                    g.this.c.a(false);
                }
            }
        });
        List<View> listOnObtainPlayerControlViews = hVar.onObtainPlayerControlViews();
        if (listOnObtainPlayerControlViews == null || listOnObtainPlayerControlViews.isEmpty()) {
            return;
        }
        for (View view2 : listOnObtainPlayerControlViews) {
            if (view2 != 0 && view2.getParent() == null) {
                if (view2 instanceof PSSDK.IControlStatusView) {
                    this.l.addView(view2);
                    a aVar = new a(this, (PSSDK.IControlStatusView) view2);
                    view2.setOnClickListener(aVar);
                    view2.setTag(this.l.getId(), aVar);
                } else if (view2 instanceof PSSDK.IControlLoadingView) {
                    if (this.p == null) {
                        ((FrameLayout) view).addView(view2);
                        this.p = (PSSDK.IControlLoadingView) view2;
                    }
                } else if (view2 instanceof PSSDK.IControlView) {
                    if (((PSSDK.IControlView) view2).getControlViewType() == PSSDK.ControlViewType.ERROR_PAGE) {
                        this.q = view2;
                        viewGroup = (FrameLayout) view;
                    } else {
                        viewGroup = this.l;
                    }
                    viewGroup.addView(view2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void m() {
        if (this.l != null) {
            for (int i = 0; i < this.l.getChildCount(); i++) {
                View childAt = this.l.getChildAt(i);
                if (childAt instanceof PSSDK.IControlView) {
                    ShortPlayFragment shortPlayFragmentF = this.i.f();
                    i iVar = this.o;
                    ((PSSDK.IControlView) childAt).bindItemData(shortPlayFragmentF, iVar.a, iVar.b.index);
                }
                if (childAt instanceof PSSDK.IControlStatusView) {
                    Object tag = childAt.getTag(this.l.getId());
                    if (tag instanceof a) {
                        a aVar = (a) tag;
                        i iVar2 = this.o;
                        aVar.b = iVar2;
                        PSSDK.ControlViewType controlViewType = aVar.a.getControlViewType();
                        PSSDK.StatusExtraInfo statusExtraInfo = new PSSDK.StatusExtraInfo(iVar2.a, iVar2.b);
                        int i2 = AnonymousClass4.a[controlViewType.ordinal()];
                        if (i2 == 1) {
                            PSSDK.IControlStatusView iControlStatusView = aVar.a;
                            ShortPlay shortPlay = iVar2.a;
                            EpisodeData episodeData = iVar2.b;
                            iControlStatusView.setCurrentStatus(shortPlay, episodeData.index, episodeData.isLiked ? PSSDK.ControlStatus.Selected : PSSDK.ControlStatus.Normal, statusExtraInfo);
                        } else if (i2 == 2) {
                            PSSDK.IControlStatusView iControlStatusView2 = aVar.a;
                            ShortPlay shortPlay2 = iVar2.a;
                            iControlStatusView2.setCurrentStatus(shortPlay2, iVar2.b.index, shortPlay2.isCollected ? PSSDK.ControlStatus.Selected : PSSDK.ControlStatus.Normal, statusExtraInfo);
                        }
                    }
                }
            }
        }
    }

    private void n() {
        View view = this.q;
        if (view != null) {
            view.setVisibility(8);
        } else {
            this.e.setVisibility(8);
        }
    }

    private void o() {
        Object obj = this.p;
        if (obj == null) {
            this.k.setVisibility(0);
            return;
        }
        if (obj instanceof View) {
            ((View) obj).setVisibility(0);
        }
        this.p.startAnimating();
    }

    private void p() {
        PSSDK.IControlLoadingView iControlLoadingView = this.p;
        if (iControlLoadingView == null) {
            this.k.setVisibility(8);
            return;
        }
        iControlLoadingView.stopAnimating();
        Object obj = this.p;
        if (obj instanceof View) {
            ((View) obj).setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void a_() {
        i iVar;
        this.f.setVisibility(8);
        p();
        h hVar = this.i;
        if (hVar == null || (iVar = this.o) == null) {
            return;
        }
        hVar.onShortPlayPlayed(iVar.a, iVar.b.index);
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void b_() {
        o();
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void d() {
        i iVar;
        h hVar = this.i;
        if (hVar != null && (iVar = this.o) != null) {
            hVar.onVideoPlayCompleted(iVar.a, iVar.b.index);
        }
        if (g()) {
            long jF = this.c.f();
            h hVar2 = this.i;
            com.bytedance.sdk.shortplay.a.d.a(2, jF, hVar2 != null ? hVar2.d() : "", this.o);
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void e() {
        o();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void f() {
        if (this.c.c()) {
            return;
        }
        this.c.a();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final boolean g() {
        r rVar = this.c;
        return rVar != null && rVar.d();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final i h() {
        return this.o;
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void i() {
        if (this.o != null) {
            com.bytedance.sdk.shortplay.a.e.a("stop:  pos=", Integer.valueOf(getAdapterPosition()), ", index = ", Integer.valueOf(this.o.b.index));
        } else {
            com.bytedance.sdk.shortplay.a.e.a("stop:  pos=", Integer.valueOf(getAdapterPosition()), ", episode is null");
        }
        if (g()) {
            long jF = this.c.f();
            h hVar = this.i;
            com.bytedance.sdk.shortplay.a.d.a(3, jF, hVar != null ? hVar.d() : "", this.o);
        }
        this.c.e();
        this.f.setVisibility(0);
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void j() {
        this.n = false;
        a();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void k() {
        if (this.c.c()) {
            return;
        }
        this.n = true;
        this.c.a();
    }

    public final void l() {
        View view = this.q;
        if (view == null) {
            view = this.e;
        }
        view.setVisibility(0);
        p();
    }

    @Override // com.bytedance.sdk.shortplay.api.view.PSErrorView.RetryClickListener
    public final void onClickRetry() {
        n();
        o();
        if (!this.o.a()) {
            this.i.a(this.o);
        } else {
            this.c.a(this.o);
            this.c.a(false);
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayBlockResultListener
    public final void onShortPlayUnlocked() {
        this.c.a(false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        r rVar = this.c;
        Surface surface = new Surface(surfaceTexture);
        rVar.e = surface;
        TTVideoEngine tTVideoEngine = rVar.a;
        if (tTVideoEngine != null) {
            tTVideoEngine.setSurface(surface);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
        i();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a() {
        boolean zE = this.i.e();
        com.bytedance.sdk.shortplay.a.e.a("onVHShow: pos=", Integer.valueOf(getAdapterPosition()), ", pageVisible=", Boolean.valueOf(zE));
        if (!this.n && this.o != null && !this.c.b() && zE) {
            if (!this.o.a()) {
                this.i.a(this.o);
                o();
                n();
                return;
            }
            h hVar = this.i;
            i iVar = this.o;
            boolean zIsNeedBlock = hVar.isNeedBlock(iVar.a, iVar.b.index);
            com.bytedance.sdk.shortplay.a.e.a("onVHShow:  pos=", Integer.valueOf(getAdapterPosition()), ",  index=", Integer.valueOf(this.o.b.index), ", needBlock=", Boolean.valueOf(zIsNeedBlock));
            if (zIsNeedBlock) {
                this.o.h = SystemClock.elapsedRealtime();
                this.i.a(this.o, this);
            } else {
                n();
                o();
                this.c.a(false);
            }
        }
        b(this.g.f);
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void b() {
        if (this.o != null) {
            com.bytedance.sdk.shortplay.a.e.a("destroy:  pos=", Integer.valueOf(getAdapterPosition()), ", index = ", Integer.valueOf(this.o.b.index));
        } else {
            com.bytedance.sdk.shortplay.a.e.a("destroy:  pos=", Integer.valueOf(getAdapterPosition()), ", episode is null");
        }
        i();
        this.o = null;
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void c() {
        p();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a(float f) {
        r rVar = this.c;
        if (rVar == null || rVar.a == null) {
            return;
        }
        PlaybackParams playbackParams = new PlaybackParams();
        playbackParams.setSpeed(f);
        rVar.a.setPlaybackParams(playbackParams);
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void b(int i) {
        if (this.o == null) {
            com.bytedance.sdk.shortplay.a.e.a("onPlayerStateChanged: position = ", Integer.valueOf(getAdapterPosition()), ", state = ", Integer.valueOf(i), ", episode is null");
            return;
        }
        com.bytedance.sdk.shortplay.a.e.a("onPlayerStateChanged: position = ", Integer.valueOf(getAdapterPosition()), ", index = ", Integer.valueOf(this.o.b.index), ", state = ", Integer.valueOf(i));
        if (i == 1) {
            this.n = false;
            this.j.setVisibility(8);
            this.f.setVisibility(8);
            p();
            if (this.m) {
                this.d.showDragState(false);
            }
            h hVar = this.i;
            if (hVar != null) {
                i iVar = this.o;
                hVar.onVideoPlayStateChanged(iVar.a, iVar.b.index, 1);
                return;
            }
            return;
        }
        if (i != 2) {
            this.n = false;
            return;
        }
        this.j.setVisibility(0);
        if (this.m) {
            this.d.showDragState(true);
        }
        h hVar2 = this.i;
        if (hVar2 != null) {
            i iVar2 = this.o;
            hVar2.onVideoPlayStateChanged(iVar2.a, iVar2.b.index, 2);
        }
        if (this.c.d()) {
            long jF = this.c.f();
            h hVar3 = this.i;
            com.bytedance.sdk.shortplay.a.d.a(1, jF, hVar3 != null ? hVar3.d() : "", this.o);
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void c(int i) {
        super.c(i);
        r rVar = this.c;
        if (rVar != null) {
            rVar.a(i);
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void a(final int i) {
        if (this.m) {
            if (n.a()) {
                this.d.setProgressSeconds(i);
            } else {
                n.b(new n.a("setProgress") { // from class: com.bytedance.sdk.shortplay.a.a.g.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.this.d.setProgressSeconds(i);
                    }
                });
            }
        }
    }

    public final void b(boolean z) {
        int i = z ? 0 : 8;
        this.a.setVisibility(i);
        this.b.setVisibility(i);
        if (!this.h.textVisibility.get(2, true)) {
            this.a.setVisibility(8);
        }
        if (!this.h.textVisibility.get(3, true)) {
            this.b.setVisibility(8);
        }
        this.l.setVisibility(i);
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void a(long j) {
        int i = (int) (j / 1000);
        this.r = i;
        if (this.m) {
            this.d.setMaxSeconds(i);
        }
        p();
        h hVar = this.i;
        if (hVar != null) {
            this.c.b(hVar.g());
        }
    }

    private void a(TextView textView, int i) {
        int i2 = this.h.textColors.get(i, 0);
        if (i2 != 0) {
            textView.setTextColor(i2);
        }
        int i3 = this.h.textSizes.get(i, 0);
        if (i3 != 0) {
            textView.setTextSize(i3);
        }
        Typeface typeface = this.h.textTypeFaces.get(i, null);
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a(c cVar, Object obj) {
        Context context;
        int i;
        if (cVar instanceof d) {
            if (obj != null) {
                if (obj instanceof f.a) {
                    m();
                    return;
                }
                return;
            }
            i iVar = ((d) cVar).a;
            this.o = iVar;
            this.n = false;
            this.a.setText(iVar.a.title);
            TextView textView = this.b;
            Context context2 = textView.getContext();
            int i2 = R$string.psssdk_detail_desc;
            if (this.o.a.progressState == 1) {
                context = this.b.getContext();
                i = R$string.psssdk_process_state_end;
            } else {
                context = this.b.getContext();
                i = R$string.psssdk_process_state_not_end;
            }
            textView.setText(context2.getString(i2, context.getString(i), Integer.valueOf(this.o.a.total)));
            a(this.a, 2);
            a(this.b, 3);
            this.d.showDragState(false);
            this.f.setVisibility(0);
            if (this.f.getDrawable() == null) {
                if (TextUtils.isEmpty(this.o.a.coverImage)) {
                    Drawable drawable = this.h.defaultCoverImage;
                    if (drawable != null) {
                        this.f.setImageDrawable(drawable);
                    }
                } else {
                    ((O0Oo0O0Oo0) ((O0Oo0O0Oo0) ComponentCallbacks2C2758oOooooOooo.m6897OOOoOOOo(this.a.getContext()).m6733O0oo0O0oo0(this.o.a.coverImage).m15917O0O0oO0O0o(this.h.defaultCoverImage)).m15953o000Oo000O(this.h.defaultCoverImage)).m6718o0ooo0oo(this.f);
                }
            }
            b(this.g.f);
            this.c.a(this.o);
            if (this.l.getChildCount() > 0) {
                m();
            }
            n();
            this.c.e();
            o();
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void a(PSSDK.VideoPlayInfo videoPlayInfo) {
        i iVar;
        h hVar = this.i;
        if (hVar == null || (iVar = this.o) == null) {
            return;
        }
        hVar.onVideoInfoFetched(iVar.a, iVar.b.index, videoPlayInfo);
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a(final Resolution resolution) {
        TTVideoEngine tTVideoEngine;
        final r rVar = this.c;
        if (resolution == null || (tTVideoEngine = rVar.a) == null) {
            return;
        }
        final Resolution currentResolution = tTVideoEngine.getCurrentResolution();
        if (currentResolution == null || resolution != currentResolution) {
            rVar.a.configResolution(resolution);
            if (rVar.c != null && rVar.f != null) {
                rVar.a(resolution);
            }
            com.bytedance.sdk.shortplay.a.d.a("change_resolution", rVar.b, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.r.6
                @Override // com.bytedance.sdk.shortplay.a.d.a
                public final JSONObject a() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        Resolution resolution2 = currentResolution;
                        jSONObject.put("current_resolution", resolution2 != null ? resolution2.toString(VideoRef.TYPE_VIDEO) : "");
                        jSONObject.put("target_resolution", resolution.toString(VideoRef.TYPE_VIDEO));
                    } catch (JSONException unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void a(Error error) {
        com.bytedance.sdk.shortplay.a.e.a(error);
        l();
        h hVar = this.i;
        if (hVar != null) {
            hVar.onPlayFailed(new PSSDK.ErrorInfo(error.code, error.description));
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a(boolean z) {
        super.a(z);
        r rVar = this.c;
        if (rVar != null) {
            rVar.b(z);
        }
    }
}
