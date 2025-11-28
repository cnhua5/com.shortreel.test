package com.chartboost.sdk.impl;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.chartboost.sdk.impl.nb;
import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.C4784O0oo0O0oo0;
import com.google.android.exoplayer2.C4863o0ooOo0ooO;
import com.google.android.exoplayer2.C4870oO00ooO00o;
import com.google.android.exoplayer2.C4906oo0O0oo0O0;
import com.google.android.exoplayer2.InterfaceC4786O0oooO0ooo;
import com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O;
import com.google.android.exoplayer2.O0oO0o;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.audio.C4810oOooOoOooO;
import com.ss.texturerender.TextureRenderKeys;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p084OOoO0OOoO0.O00ooO00oo;
import p110Oo0OOo0O.C1177Oo0OoOo0Oo;
import p184o00Oo00O.Oo0OOOo0OO;

@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005Bc\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012$\u0010\u0015\u001a \u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00130\u0012j\u0002`\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001dH\u0016¢\u0006\u0004\b&\u0010!J\u000f\u0010'\u001a\u00020\u001dH\u0016¢\u0006\u0004\b'\u0010!J\u000f\u0010(\u001a\u00020\u001dH\u0016¢\u0006\u0004\b(\u0010!J\u000f\u0010)\u001a\u00020\u001dH\u0016¢\u0006\u0004\b)\u0010!J\u000f\u0010*\u001a\u00020\"H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/H\u0016¢\u0006\u0004\b\u001e\u00102J\u0017\u00105\u001a\u00020\u001d2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J/\u00108\u001a\u00020\u001d2\u0006\u00104\u001a\u0002032\u0006\u00107\u001a\u00020/2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u001d2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b:\u00106J\u0017\u0010<\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020/H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010!J\u0015\u0010C\u001a\u0004\u0018\u00010B*\u00020\u001bH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u001dH\u0002¢\u0006\u0004\bE\u0010!J\u000f\u0010F\u001a\u00020\u001dH\u0002¢\u0006\u0004\bF\u0010!J\u000f\u0010G\u001a\u00020\u001dH\u0002¢\u0006\u0004\bG\u0010!J\u000f\u0010H\u001a\u00020\u001dH\u0002¢\u0006\u0004\bH\u0010!J#\u0010C\u001a\u00020\u001d2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020/H\u0002¢\u0006\u0004\bC\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010IR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010JR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010KR\u001b\u0010O\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010M\u001a\u0004\bC\u0010NR\u001b\u0010R\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010M\u001a\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010SR\u0016\u0010U\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010S¨\u0006V"}, d2 = {"Lcom/chartboost/sdk/impl/m0;", "Lcom/chartboost/sdk/impl/p0;", "Landroid/view/SurfaceHolder$Callback;", "Lcom/google/android/exoplayer2/oo0Oǳoo0Oಪǳ$oOOooşoOOooವş;", "Lcom/chartboost/sdk/impl/nb$b;", "Lcom/chartboost/sdk/impl/l1;", "Landroid/content/Context;", "context", "Lcom/chartboost/sdk/impl/v4;", "exoPlayerFactory", "Lcom/chartboost/sdk/impl/y4;", "exoPlayerMediaItemFactory", "Landroid/view/SurfaceView;", "surfaceView", "Lcom/chartboost/sdk/impl/q0;", TextureRenderKeys.KEY_IS_CALLBACK, "Lcom/chartboost/sdk/impl/sa;", "uiPoster", "Lkotlin/Function3;", "Lcom/chartboost/sdk/impl/nb;", "Lcom/chartboost/sdk/internal/video/player/scheduler/VideoProgressSchedulerFactory;", "videoProgressFactory", "<init>", "(Landroid/content/Context;Lcom/chartboost/sdk/impl/v4;Lcom/chartboost/sdk/impl/y4;Landroid/view/SurfaceView;Lcom/chartboost/sdk/impl/q0;Lcom/chartboost/sdk/impl/sa;Lkotlin/jvm/functions/Function3;)V", "", "d", "()J", "Lcom/chartboost/sdk/impl/gb;", "asset", "", "a", "(Lcom/chartboost/sdk/impl/gb;)V", "play", "()V", "", "isPlaying", "onIsPlayingChanged", "(Z)V", "pause", "stop", "f", "c", CmcdData.STREAMING_FORMAT_HLS, "()Z", "", "g", "()F", "", "width", "height", "(II)V", "Landroid/view/SurfaceHolder;", "holder", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "format", "surfaceChanged", "(Landroid/view/SurfaceHolder;III)V", "surfaceDestroyed", "playbackState", "onPlaybackStateChanged", "(I)V", "Lcom/google/android/exoplayer2/PlaybackException;", "error", "onPlayerError", "(Lcom/google/android/exoplayer2/PlaybackException;)V", "Lcom/google/android/exoplayer2/o0ooOǇo0ooO݁Ǉ;", "b", "(Lcom/chartboost/sdk/impl/gb;)Lcom/google/android/exoplayer2/o0ooOǇo0ooO݁Ǉ;", "k", "l", "j", "i", "Lcom/chartboost/sdk/impl/y4;", "Landroid/view/SurfaceView;", "Lcom/chartboost/sdk/impl/q0;", "Lcom/google/android/exoplayer2/O0oooŷO0oooـŷ;", "Lkotlin/Lazy;", "()Lcom/google/android/exoplayer2/O0oooŷO0oooـŷ;", "exoPlayer", "e", "()Lcom/chartboost/sdk/impl/nb;", "videoProgressScheduler", "Z", "wasMediaStartedForTheFirstTime", "isComingFromBackground", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class m0 implements p0, SurfaceHolder.Callback, InterfaceC4909oo0Ooo0O.oOOoooOOoo, nb.b, l1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final y4 exoPlayerMediaItemFactory;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SurfaceView surfaceView;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final q0 callback;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy exoPlayer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy videoProgressScheduler;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean wasMediaStartedForTheFirstTime;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isComingFromBackground;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/google/android/exoplayer2/O0oooŷO0oooـŷ;", "a", "()Lcom/google/android/exoplayer2/O0oooŷO0oooـŷ;"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function0<InterfaceC4786O0oooO0ooo> {
        public final /* synthetic */ v4 b;
        public final /* synthetic */ m0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(v4 v4Var, m0 m0Var) {
            super(0);
            this.b = v4Var;
            this.c = m0Var;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC4786O0oooO0ooo invoke() {
            InterfaceC4786O0oooO0ooo interfaceC4786O0oooO0oooA = this.b.a();
            interfaceC4786O0oooO0oooA.mo9054oOooooOooo(this.c);
            return interfaceC4786O0oooO0oooA;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/chartboost/sdk/impl/nb;", "a", "()Lcom/chartboost/sdk/impl/nb;"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function0<nb> {
        public final /* synthetic */ Function3<q0, nb.b, sa, nb> b;
        public final /* synthetic */ m0 c;
        public final /* synthetic */ sa d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super q0, ? super nb.b, ? super sa, ? extends nb> function3, m0 m0Var, sa saVar) {
            super(0);
            this.b = function3;
            this.c = m0Var;
            this.d = saVar;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nb invoke() {
            return this.b.invoke(this.c.callback, this.c, this.d);
        }
    }

    public m0(@NotNull Context context, @NotNull v4 exoPlayerFactory, @NotNull y4 exoPlayerMediaItemFactory, @NotNull SurfaceView surfaceView, @Nullable q0 q0Var, @NotNull sa uiPoster, @NotNull Function3<? super q0, ? super nb.b, ? super sa, ? extends nb> videoProgressFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exoPlayerFactory, "exoPlayerFactory");
        Intrinsics.checkNotNullParameter(exoPlayerMediaItemFactory, "exoPlayerMediaItemFactory");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(uiPoster, "uiPoster");
        Intrinsics.checkNotNullParameter(videoProgressFactory, "videoProgressFactory");
        this.exoPlayerMediaItemFactory = exoPlayerMediaItemFactory;
        this.surfaceView = surfaceView;
        this.callback = q0Var;
        this.exoPlayer = LazyKt.lazy(new a(exoPlayerFactory, this));
        this.videoProgressScheduler = LazyKt.lazy(new b(videoProgressFactory, this, uiPoster));
    }

    @Override // com.chartboost.sdk.impl.l9
    public void a(int width, int height) {
    }

    public final InterfaceC4786O0oooO0ooo b() {
        return (InterfaceC4786O0oooO0ooo) this.exoPlayer.getValue();
    }

    @Override // com.chartboost.sdk.impl.p0
    public void c() {
        b().setVolume(1.0f);
    }

    @Override // com.chartboost.sdk.impl.nb.b
    public long d() {
        return b().getCurrentPosition();
    }

    public final nb e() {
        return (nb) this.videoProgressScheduler.getValue();
    }

    @Override // com.chartboost.sdk.impl.p0
    public void f() {
        b().setVolume(0.0f);
    }

    @Override // com.chartboost.sdk.impl.p0
    /* renamed from: g */
    public float getMediaPlayerVolume() {
        return b().getVolume();
    }

    @Override // com.chartboost.sdk.impl.p0
    /* renamed from: h, reason: from getter */
    public boolean getWasMediaStartedForTheFirstTime() {
        return this.wasMediaStartedForTheFirstTime;
    }

    public final void i() {
        stop();
        l();
        q0 q0Var = this.callback;
        if (q0Var != null) {
            q0Var.d();
        }
    }

    public final void j() {
        a(this, 0, 0, 3, null);
        q0 q0Var = this.callback;
        if (q0Var != null) {
            q0Var.c();
        }
        q0 q0Var2 = this.callback;
        if (q0Var2 != null) {
            q0Var2.b(b().getDuration());
        }
    }

    public final void k() {
        nb.a.a(e(), 0L, 1, null);
    }

    public final void l() {
        e().a();
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C4810oOooOoOooO c4810oOooOoOooO) {
        super.onAudioAttributesChanged(c4810oOooOoOooO);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
        super.onAudioSessionIdChanged(i);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(InterfaceC4909oo0Ooo0O.C4911oOooooOooo c4911oOooooOooo) {
        super.onAvailableCommandsChanged(c4911oOooooOooo);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onCues(O00ooO00oo o00ooO00oo) {
        super.onCues(o00ooO00oo);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(C4784O0oo0O0oo0 c4784O0oo0O0oo0) {
        super.onDeviceInfoChanged(c4784O0oo0O0oo0);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
        super.onDeviceVolumeChanged(i, z);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onEvents(InterfaceC4909oo0Ooo0O interfaceC4909oo0Ooo0O, InterfaceC4909oo0Ooo0O.oOoOoOoO oooooooo) {
        super.onEvents(interfaceC4909oo0Ooo0O, oooooooo);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
        super.onIsLoadingChanged(z);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public void onIsPlayingChanged(boolean isPlaying) {
        b7.a("onIsPlayingChanged() - isPlaying: " + isPlaying, (Throwable) null, 2, (Object) null);
        if (!isPlaying) {
            l();
            return;
        }
        this.wasMediaStartedForTheFirstTime = true;
        q0 q0Var = this.callback;
        if (q0Var != null) {
            q0Var.b();
        }
        k();
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
        super.onLoadingChanged(z);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
        super.onMaxSeekToPreviousPositionChanged(j);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onMediaItemTransition(@androidx.annotation.Nullable C4863o0ooOo0ooO c4863o0ooOo0ooO, int i) {
        super.onMediaItemTransition(c4863o0ooOo0ooO, i);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(C4870oO00ooO00o c4870oO00ooO00o) {
        super.onMediaMetadataChanged(c4870oO00ooO00o);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onMetadata(com.google.android.exoplayer2.metadata.Metadata metadata) {
        super.onMetadata(metadata);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        super.onPlayWhenReadyChanged(z, i);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(C4906oo0O0oo0O0 c4906oo0O0oo0O0) {
        super.onPlaybackParametersChanged(c4906oo0O0oo0O0);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public void onPlaybackStateChanged(int playbackState) {
        b7.a("onPlaybackStateChanged() - playbackState: " + n0.b(playbackState), (Throwable) null, 2, (Object) null);
        if (playbackState == 2) {
            q0 q0Var = this.callback;
            if (q0Var != null) {
                q0Var.a();
                return;
            }
            return;
        }
        if (playbackState == 3) {
            j();
        } else {
            if (playbackState != 4) {
                return;
            }
            i();
        }
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        super.onPlaybackSuppressionReasonChanged(i);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public void onPlayerError(@NotNull PlaybackException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        b7.b("ExoPlayer error", error);
        stop();
        q0 q0Var = this.callback;
        if (q0Var != null) {
            String message = error.getMessage();
            if (message == null) {
                message = "No error message from ExoPlayer";
            }
            q0Var.a(message);
        }
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(@androidx.annotation.Nullable PlaybackException playbackException) {
        super.onPlayerErrorChanged(playbackException);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
        super.onPlayerStateChanged(z, i);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(C4870oO00ooO00o c4870oO00ooO00o) {
        super.onPlaylistMetadataChanged(c4870oO00ooO00o);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
        super.onPositionDiscontinuity(i);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
        super.onRenderedFirstFrame();
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i) {
        super.onRepeatModeChanged(i);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
        super.onSeekBackIncrementChanged(j);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
        super.onSeekForwardIncrementChanged(j);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    @Deprecated
    public /* bridge */ /* synthetic */ void onSeekProcessed() {
        super.onSeekProcessed();
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        super.onShuffleModeEnabledChanged(z);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        super.onSkipSilenceEnabledChanged(z);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        super.onSurfaceSizeChanged(i, i2);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onTimelineChanged(AbstractC4930oooooooooo abstractC4930oooooooooo, int i) {
        super.onTimelineChanged(abstractC4930oooooooooo, i);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(C1177Oo0OoOo0Oo c1177Oo0OoOo0Oo) {
        super.onTrackSelectionParametersChanged(c1177Oo0OoOo0Oo);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onTracksChanged(O0oO0o o0oO0o) {
        super.onTracksChanged(o0oO0o);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onVideoSizeChanged(Oo0OOOo0OO oo0OOOo0OO) {
        super.onVideoSizeChanged(oo0OOOo0OO);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
        super.onVolumeChanged(f);
    }

    @Override // com.chartboost.sdk.impl.p0
    public void pause() {
        b7.a("pause()", (Throwable) null, 2, (Object) null);
        b().pause();
    }

    @Override // com.chartboost.sdk.impl.p0
    public void play() {
        b7.a("play()", (Throwable) null, 2, (Object) null);
        b().setVideoSurfaceView(this.surfaceView);
        b().play();
        this.isComingFromBackground = false;
    }

    @Override // com.chartboost.sdk.impl.p0
    public void stop() {
        b7.a("stop()", (Throwable) null, 2, (Object) null);
        if (b().isPlaying()) {
            b().stop();
        }
        b().release();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(@NotNull SurfaceHolder holder, int format, int width, int height) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(@NotNull SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        b7.a("surfaceCreated()", (Throwable) null, 2, (Object) null);
        if (this.isComingFromBackground) {
            play();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(@NotNull SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        b7.a("surfaceDestroyed()", (Throwable) null, 2, (Object) null);
    }

    public final void b(int width, int height) {
        ub.a(this.surfaceView, a5.b(b()), a5.a(b()), width, height);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(List list) {
        super.onCues(list);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O.oOOoooOOoo
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(InterfaceC4909oo0Ooo0O.O000oO000o o000oO000o, InterfaceC4909oo0Ooo0O.O000oO000o o000oO000o2, int i) {
        super.onPositionDiscontinuity(o000oO000o, o000oO000o2, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0039  */
    @Override // com.chartboost.sdk.impl.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(@org.jetbrains.annotations.NotNull com.chartboost.sdk.impl.VideoAsset r4) {
        /*
            r3 = this;
            java.lang.String r0 = "asset"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "asset() - asset: "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r1 = 0
            r2 = 2
            com.chartboost.sdk.impl.b7.a(r0, r1, r2, r1)
            com.google.android.exoplayer2.o0ooOǇo0ooO݁Ǉ r4 = r3.b(r4)
            if (r4 == 0) goto L39
            com.google.android.exoplayer2.O0oooŷO0oooـŷ r0 = r3.b()
            r0.mo8276oOooOoOooO(r4)
            r0.prepare()
            android.view.SurfaceView r4 = r3.surfaceView
            android.view.SurfaceHolder r4 = r4.getHolder()
            if (r4 == 0) goto L39
            r4.addCallback(r3)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            goto L3a
        L39:
            r4 = r1
        L3a:
            if (r4 != 0) goto L48
            com.chartboost.sdk.impl.q0 r4 = r3.callback
            java.lang.String r0 = "Error retrieving media item"
            if (r4 == 0) goto L45
            r4.a(r0)
        L45:
            com.chartboost.sdk.impl.b7.b(r0, r1, r2, r1)
        L48:
            r4 = 0
            r3.wasMediaStartedForTheFirstTime = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.sdk.impl.m0.a(com.chartboost.sdk.impl.gb):void");
    }

    public final C4863o0ooOo0ooO b(VideoAsset videoAsset) {
        C4863o0ooOo0ooO c4863o0ooOo0ooOA = this.exoPlayerMediaItemFactory.a(videoAsset);
        b7.a("VideoAsset.toMediaItem() - " + c4863o0ooOo0ooOA, (Throwable) null, 2, (Object) null);
        return c4863o0ooOo0ooOA;
    }

    public /* synthetic */ m0(Context context, v4 v4Var, y4 y4Var, SurfaceView surfaceView, q0 q0Var, sa saVar, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new v4(context, null, null, null, 14, null) : v4Var, y4Var, surfaceView, (i & 16) != 0 ? null : q0Var, saVar, function3);
    }

    public static /* synthetic */ void a(m0 m0Var, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = m0Var.surfaceView.getWidth();
        }
        if ((i3 & 2) != 0) {
            i2 = m0Var.surfaceView.getHeight();
        }
        m0Var.b(i, i2);
    }

    @Override // com.chartboost.sdk.impl.l1
    public void a() {
        this.isComingFromBackground = true;
    }
}
