package com.chartboost.sdk.impl;

import android.media.MediaPlayer;
import android.os.Build;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.annotation.VisibleForTesting;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.chartboost.sdk.impl.ib;
import com.chartboost.sdk.impl.nb;
import com.chartboost.sdk.impl.o0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ss.texturerender.TextureRenderKeys;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005BÏ\u0001\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010'\u0012\b\u00108\u001a\u0004\u0018\u000106\u0012\b\u0010;\u001a\u0004\u0018\u000109\u0012\u0006\u0010>\u001a\u00020<\u0012$\u0010i\u001a \u0012\u0006\u0012\u0004\u0018\u000109\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020^0gj\u0002`h\u0012f\u0010K\u001ab\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(B\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(C\u0012\u0013\u0012\u00110D¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010F¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020H0?j\u0002`I\u0012\b\b\u0002\u0010E\u001a\u00020D\u0012\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bj\u0010kJ\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001c\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\bJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\bJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\bJ\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0001¢\u0006\u0004\b\u0018\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0001¢\u0006\u0004\b*\u0010\bJ\r\u0010+\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J/\u00101\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0006\u00100\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b3\u0010/R\u0018\u00105\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00104R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00107R\u0018\u0010;\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010:R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010=Rt\u0010K\u001ab\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(B\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(C\u0012\u0013\u0012\u00110D¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010F¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020H0?j\u0002`I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010JR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010LR\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010MR\u0016\u0010O\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010NR\u0016\u0010Q\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010PR\u0016\u0010R\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010PR\u0016\u0010S\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010PR\u0016\u0010T\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010PR\u0016\u0010U\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010PR\u0018\u0010W\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010VR\u0018\u0010Z\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010YR\u0018\u0010]\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010PR\u0016\u0010f\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010e¨\u0006l"}, d2 = {"Lcom/chartboost/sdk/impl/o0;", "Lcom/chartboost/sdk/impl/p0;", "Landroid/view/SurfaceHolder$Callback;", "Lcom/chartboost/sdk/impl/nb$b;", "Lcom/chartboost/sdk/impl/ib$b;", "Lcom/chartboost/sdk/impl/l1;", "", "l", "()V", "i", "o", "", "width", "height", "b", "(II)V", "k", "j", "m", "", "d", "()J", "Lcom/chartboost/sdk/impl/gb;", "asset", "a", "(Lcom/chartboost/sdk/impl/gb;)V", "what", "extra", "c", "play", "pause", "stop", "", CmcdData.STREAMING_FORMAT_HLS, "()Z", "f", "", "g", "()F", "Landroid/media/MediaPlayer;", "mp", "(Landroid/media/MediaPlayer;)V", "n", "e", "Landroid/view/SurfaceHolder;", "holder", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "format", "surfaceChanged", "(Landroid/view/SurfaceHolder;III)V", "surfaceDestroyed", "Landroid/media/MediaPlayer;", "mediaPlayer", "Landroid/view/SurfaceView;", "Landroid/view/SurfaceView;", "surface", "Lcom/chartboost/sdk/impl/q0;", "Lcom/chartboost/sdk/impl/q0;", TextureRenderKeys.KEY_IS_CALLBACK, "Lcom/chartboost/sdk/impl/sa;", "Lcom/chartboost/sdk/impl/sa;", "uiPoster", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "videoAsset", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlinx/coroutines/CoroutineDispatcher;", "coroutineDispatcher", "Lcom/chartboost/sdk/impl/f5;", "fileCache", "Lcom/chartboost/sdk/impl/ib;", "Lcom/chartboost/sdk/internal/video/player/mediaplayer/VideoBufferFactory;", "Lkotlin/jvm/functions/Function4;", "videoBufferFactory", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lcom/chartboost/sdk/impl/f5;", "J", "videoPosition", "Z", "isPrepared", "isStarted", "isPaused", "isBuffering", "isComingFromBackground", "Landroid/view/SurfaceHolder;", "surfaceHolder", "Lcom/chartboost/sdk/impl/u8;", "Lcom/chartboost/sdk/impl/u8;", "randomAccessVideoFile", "p", "Lcom/chartboost/sdk/impl/ib;", "buffer", "Lcom/chartboost/sdk/impl/nb;", "q", "Lcom/chartboost/sdk/impl/nb;", "videoProgressScheduler", "r", "wasMediaStartedForTheFirstTime", "s", "F", "mediaPlayerVolume", "Lkotlin/Function3;", "Lcom/chartboost/sdk/internal/video/player/scheduler/VideoProgressSchedulerFactory;", "videoProgressFactory", "<init>", "(Landroid/media/MediaPlayer;Landroid/view/SurfaceView;Lcom/chartboost/sdk/impl/q0;Lcom/chartboost/sdk/impl/sa;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function4;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/chartboost/sdk/impl/f5;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAdsMediaPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdsMediaPlayer.kt\ncom/chartboost/sdk/internal/video/player/mediaplayer/AdsMediaPlayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,344:1\n1#2:345\n*E\n"})
/* loaded from: classes4.dex */
public final class o0 implements p0, SurfaceHolder.Callback, nb.b, ib.b, l1 {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public MediaPlayer mediaPlayer;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public SurfaceView surface;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public q0 callback;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final sa uiPoster;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function4<VideoAsset, ib.b, CoroutineDispatcher, f5, ib> videoBufferFactory;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CoroutineDispatcher coroutineDispatcher;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final f5 fileCache;

    /* renamed from: h, reason: from kotlin metadata */
    public long videoPosition;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isPrepared;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean isStarted;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean isPaused;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isBuffering;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isComingFromBackground;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public SurfaceHolder surfaceHolder;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public u8 randomAccessVideoFile;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public ib buffer;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final nb videoProgressScheduler;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean wasMediaStartedForTheFirstTime;

    /* renamed from: s, reason: from kotlin metadata */
    public float mediaPlayerVolume;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, o0.class, "startMediaPlayer", "startMediaPlayer$ChartboostMonetization_9_8_3_productionRelease()V", 0);
        }

        public final void a() throws IllegalStateException {
            ((o0) this.receiver).n();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws IllegalStateException {
            a();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o0(@Nullable MediaPlayer mediaPlayer, @Nullable SurfaceView surfaceView, @Nullable q0 q0Var, @NotNull sa uiPoster, @NotNull Function3<? super q0, ? super nb.b, ? super sa, ? extends nb> videoProgressFactory, @NotNull Function4<? super VideoAsset, ? super ib.b, ? super CoroutineDispatcher, ? super f5, ib> videoBufferFactory, @NotNull CoroutineDispatcher coroutineDispatcher, @NotNull f5 fileCache) {
        Intrinsics.checkNotNullParameter(uiPoster, "uiPoster");
        Intrinsics.checkNotNullParameter(videoProgressFactory, "videoProgressFactory");
        Intrinsics.checkNotNullParameter(videoBufferFactory, "videoBufferFactory");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(fileCache, "fileCache");
        this.mediaPlayer = mediaPlayer;
        this.surface = surfaceView;
        this.callback = q0Var;
        this.uiPoster = uiPoster;
        this.videoBufferFactory = videoBufferFactory;
        this.coroutineDispatcher = coroutineDispatcher;
        this.fileCache = fileCache;
        this.surfaceHolder = surfaceView != null ? surfaceView.getHolder() : null;
        this.videoProgressScheduler = videoProgressFactory.invoke(this.callback, this, uiPoster);
    }

    private final void b(int width, int height) {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer == null) {
            return;
        }
        SurfaceView surfaceView = this.surface;
        int videoHeight = mediaPlayer.getVideoHeight();
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        ub.a(surfaceView, mediaPlayer2 != null ? mediaPlayer2.getVideoWidth() : 1, videoHeight, width, height);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    @Override // com.chartboost.sdk.impl.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(@org.jetbrains.annotations.NotNull com.chartboost.sdk.impl.VideoAsset r5) {
        /*
            r4 = this;
            java.lang.String r0 = "asset"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "asset() - asset: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r1 = 2
            r2 = 0
            com.chartboost.sdk.impl.b7.a(r0, r2, r1, r2)
            android.media.MediaPlayer r0 = r4.mediaPlayer
            if (r0 == 0) goto L42
            kotlin.jvm.functions.Function4<com.chartboost.sdk.impl.gb, com.chartboost.sdk.impl.ib$b, kotlinx.coroutines.CoroutineDispatcher, com.chartboost.sdk.impl.f5, com.chartboost.sdk.impl.ib> r0 = r4.videoBufferFactory
            kotlinx.coroutines.CoroutineDispatcher r1 = r4.coroutineDispatcher
            com.chartboost.sdk.impl.f5 r3 = r4.fileCache
            java.lang.Object r5 = r0.invoke(r5, r4, r1, r3)
            com.chartboost.sdk.impl.ib r5 = (com.chartboost.sdk.impl.ib) r5
            r4.buffer = r5
            if (r5 == 0) goto L34
            com.chartboost.sdk.impl.u8 r5 = r5.d()
            goto L35
        L34:
            r5 = r2
        L35:
            r4.randomAccessVideoFile = r5
            android.view.SurfaceHolder r5 = r4.surfaceHolder
            if (r5 == 0) goto L40
            r5.addCallback(r4)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L40:
            if (r2 != 0) goto L4d
        L42:
            com.chartboost.sdk.impl.q0 r5 = r4.callback
            if (r5 == 0) goto L4d
            java.lang.String r0 = "Missing media player during startMediaPlayer"
            r5.a(r0)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L4d:
            r5 = 0
            r4.wasMediaStartedForTheFirstTime = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.sdk.impl.o0.a(com.chartboost.sdk.impl.gb):void");
    }

    @VisibleForTesting
    public final void c(int what, int extra) throws IllegalStateException {
        b7.b("MediaPlayer error: " + ("error: " + what + " extra: " + extra), null, 2, null);
        if (this.isPrepared) {
            e();
        }
    }

    @Override // com.chartboost.sdk.impl.nb.b
    public long d() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer == null) {
            return 0L;
        }
        long currentPosition = mediaPlayer.getCurrentPosition();
        this.videoPosition = currentPosition;
        return currentPosition;
    }

    public final void e() throws IllegalStateException {
        if (!this.isStarted || this.isBuffering) {
            return;
        }
        ib ibVar = this.buffer;
        if (ibVar != null) {
            ibVar.a();
        }
        this.isBuffering = false;
        q0 q0Var = this.callback;
        if (q0Var != null) {
            q0Var.a();
        }
        pause();
        ib ibVar2 = this.buffer;
        if (ibVar2 != null) {
            ibVar2.c();
        }
    }

    @Override // com.chartboost.sdk.impl.p0
    public void f() {
        this.mediaPlayerVolume = 0.0f;
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        }
    }

    @Override // com.chartboost.sdk.impl.p0
    /* renamed from: g, reason: from getter */
    public float getMediaPlayerVolume() {
        return this.mediaPlayerVolume;
    }

    @Override // com.chartboost.sdk.impl.p0
    /* renamed from: h, reason: from getter */
    public boolean getWasMediaStartedForTheFirstTime() {
        return this.wasMediaStartedForTheFirstTime;
    }

    public final void i() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.callback = null;
        this.mediaPlayer = null;
        this.surfaceHolder = null;
        this.surface = null;
        this.buffer = null;
    }

    public final void j() {
        this.videoProgressScheduler.a();
    }

    public final void k() {
        nb.a.a(this.videoProgressScheduler, 0L, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a A[Catch: IOException -> 0x0015, TryCatch #0 {IOException -> 0x0015, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:9:0x000f, B:19:0x0029, B:14:0x001a, B:16:0x001e), top: B:27:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l() throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException {
        /*
            r3 = this;
            r0 = 0
            com.chartboost.sdk.impl.u8 r1 = r3.randomAccessVideoFile     // Catch: java.io.IOException -> L15
            if (r1 == 0) goto L1a
            java.io.FileDescriptor r1 = r1.getFd()     // Catch: java.io.IOException -> L15
            if (r1 == 0) goto L1a
            android.media.MediaPlayer r2 = r3.mediaPlayer     // Catch: java.io.IOException -> L15
            if (r2 == 0) goto L17
            r2.setDataSource(r1)     // Catch: java.io.IOException -> L15
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.io.IOException -> L15
            goto L18
        L15:
            r1 = move-exception
            goto L30
        L17:
            r1 = r0
        L18:
            if (r1 != 0) goto L27
        L1a:
            com.chartboost.sdk.impl.q0 r1 = r3.callback     // Catch: java.io.IOException -> L15
            if (r1 == 0) goto L26
            java.lang.String r2 = "Missing video asset"
            r1.a(r2)     // Catch: java.io.IOException -> L15
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.io.IOException -> L15
            goto L27
        L26:
            r1 = r0
        L27:
            if (r1 != 0) goto L44
            java.lang.String r1 = "MediaPlayer missing callback on error"
            r2 = 2
            com.chartboost.sdk.impl.b7.b(r1, r0, r2, r0)     // Catch: java.io.IOException -> L15
            return
        L30:
            com.chartboost.sdk.impl.q0 r2 = r3.callback
            if (r2 == 0) goto L3d
            java.lang.String r0 = r1.toString()
            r2.a(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L3d:
            if (r0 != 0) goto L44
            java.lang.String r0 = "MediaPlayer missing callback on IOException"
            com.chartboost.sdk.impl.b7.b(r0, r1)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.sdk.impl.o0.l():void");
    }

    public final void m() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: o0OoOƺo0OoOပƺ.O0Oo0ũO0Oo0ಒũ
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) throws IllegalStateException {
                    this.f17108oOOoooOOoo.a(mediaPlayer2);
                }
            });
            mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: o0OoOƺo0OoOပƺ.O0OooūO0Oooېū
                @Override // android.media.MediaPlayer.OnInfoListener
                public final boolean onInfo(MediaPlayer mediaPlayer2, int i, int i2) {
                    return o0.a(this.f17109oOOoooOOoo, mediaPlayer2, i, i2);
                }
            });
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: o0OoOƺo0OoOပƺ.O0o00ŬO0o00̹Ŭ
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) throws IllegalStateException {
                    o0.a(this.f17110oOOoooOOoo, mediaPlayer2);
                }
            });
            mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: o0OoOƺo0OoOပƺ.O0o0OŮO0o0OࢎŮ
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                    return o0.b(this.f17111oOOoooOOoo, mediaPlayer2, i, i2);
                }
            });
        }
    }

    public final void n() throws IllegalStateException {
        Unit unit;
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.start();
                this.wasMediaStartedForTheFirstTime = true;
                k();
                q0 q0Var = this.callback;
                if (q0Var != null) {
                    q0Var.b();
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    mediaPlayer.seekTo(this.videoPosition, 3);
                } else {
                    mediaPlayer.seekTo((int) this.videoPosition);
                }
                unit = Unit.INSTANCE;
            } catch (IllegalStateException e) {
                q0 q0Var2 = this.callback;
                if (q0Var2 != null) {
                    q0Var2.a(e.toString());
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
            }
            if (unit != null) {
                return;
            }
        }
        q0 q0Var3 = this.callback;
        if (q0Var3 != null) {
            q0Var3.a("Missing video player during startVideoPlayer");
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public final void o() {
        this.uiPoster.a(500L, new a(this));
    }

    @Override // com.chartboost.sdk.impl.p0
    public void pause() throws IllegalStateException {
        b7.a("pause()", (Throwable) null, 2, (Object) null);
        if (this.isPrepared && this.isStarted) {
            ib ibVar = this.buffer;
            if (ibVar != null) {
                ibVar.e();
            }
            j();
            try {
                MediaPlayer mediaPlayer = this.mediaPlayer;
                if (mediaPlayer != null) {
                    mediaPlayer.pause();
                }
            } catch (Exception e) {
                q0 q0Var = this.callback;
                if (q0Var != null) {
                    q0Var.a(e.toString());
                }
            }
            this.videoPosition = d();
            this.isStarted = false;
            this.isPaused = true;
        }
    }

    @Override // com.chartboost.sdk.impl.p0
    public void play() {
        b7.a("play()", (Throwable) null, 2, (Object) null);
        if (this.isPrepared && !this.isStarted) {
            o();
        }
        this.isStarted = true;
        this.isPaused = this.isComingFromBackground;
        this.isComingFromBackground = false;
    }

    @Override // com.chartboost.sdk.impl.p0
    public void stop() throws IllegalStateException, IOException {
        b7.a("stop()", (Throwable) null, 2, (Object) null);
        if (this.isPrepared) {
            ib ibVar = this.buffer;
            if (ibVar != null) {
                ibVar.e();
            }
            this.buffer = null;
            this.videoPosition = 0L;
            j();
            try {
                MediaPlayer mediaPlayer = this.mediaPlayer;
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                }
            } catch (Exception e) {
                q0 q0Var = this.callback;
                if (q0Var != null) {
                    q0Var.a(e.toString());
                }
            }
            this.isStarted = false;
            this.isPaused = false;
            u8 u8Var = this.randomAccessVideoFile;
            if (u8Var != null) {
                u8Var.a();
            }
            this.randomAccessVideoFile = null;
            i();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(@NotNull SurfaceHolder holder, int format, int width, int height) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(@NotNull SurfaceHolder holder) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.isPaused) {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setDisplay(holder);
            }
            play();
            return;
        }
        try {
            m();
            l();
            MediaPlayer mediaPlayer2 = this.mediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.prepareAsync();
            }
            MediaPlayer mediaPlayer3 = this.mediaPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.setDisplay(holder);
            }
        } catch (Exception e) {
            b7.b("SurfaceCreated exception", e);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(@NotNull SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setDisplay(null);
        }
    }

    @Override // com.chartboost.sdk.impl.p0
    public void c() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.chartboost.sdk.impl.ib.b
    public void b() throws IllegalStateException, IOException, IllegalArgumentException {
        this.isStarted = true;
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        }
        l();
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 != null) {
            mediaPlayer2.prepareAsync();
        }
        q0 q0Var = this.callback;
        if (q0Var != null) {
            q0Var.c();
        }
    }

    public static final boolean b(o0 this$0, MediaPlayer mediaPlayer, int i, int i2) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.c(i, i2);
        return true;
    }

    public /* synthetic */ o0(MediaPlayer mediaPlayer, SurfaceView surfaceView, q0 q0Var, sa saVar, Function3 function3, Function4 function4, CoroutineDispatcher coroutineDispatcher, f5 f5Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new MediaPlayer() : mediaPlayer, surfaceView, q0Var, saVar, function3, function4, (i & 64) != 0 ? Dispatchers.getMain() : coroutineDispatcher, f5Var);
    }

    @Override // com.chartboost.sdk.impl.l1
    public void a() {
        this.isComingFromBackground = true;
    }

    public final void a(@NotNull MediaPlayer mp) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(mp, "mp");
        this.isBuffering = false;
        int duration = mp.getDuration();
        SurfaceView surfaceView = this.surface;
        int width = surfaceView != null ? surfaceView.getWidth() : 0;
        SurfaceView surfaceView2 = this.surface;
        b(width, surfaceView2 != null ? surfaceView2.getHeight() : 0);
        q0 q0Var = this.callback;
        if (q0Var != null) {
            q0Var.b(duration);
        }
        this.isPrepared = true;
        ib ibVar = this.buffer;
        if (ibVar != null) {
            ibVar.a(duration);
        }
        if (this.isStarted) {
            n();
        }
    }

    @Override // com.chartboost.sdk.impl.l9
    public void a(int width, int height) {
        b(height, width);
    }

    public static final boolean a(o0 this$0, MediaPlayer mediaPlayer, int i, int i2) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if ((i != 805 && i != 804) || i2 != -1004) {
            return true;
        }
        this$0.e();
        return true;
    }

    public static final void a(o0 this$0, MediaPlayer mediaPlayer) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.videoPosition >= mediaPlayer.getDuration() - (mediaPlayer.getDuration() * 0.05d)) {
            q0 q0Var = this$0.callback;
            if (q0Var != null) {
                q0Var.d();
                return;
            }
            return;
        }
        this$0.e();
    }
}
