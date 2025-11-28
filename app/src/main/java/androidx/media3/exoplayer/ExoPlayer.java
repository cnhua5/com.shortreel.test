package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Looper;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Effect;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DefaultLivePlaybackSpeedControl;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.PlayerMessage;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectionArray;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.media3.exoplayer.video.VideoFrameMetadataListener;
import androidx.media3.exoplayer.video.spherical.CameraMotionListener;
import androidx.media3.extractor.DefaultExtractorsFactory;
import com.google.common.base.InterfaceC5165OOoOOOoO;
import com.google.common.base.O0O0oO0O0o;
import java.util.List;

/* loaded from: classes.dex */
public interface ExoPlayer extends Player {
    public static final long DEFAULT_DETACH_SURFACE_TIMEOUT_MS = 2000;
    public static final long DEFAULT_RELEASE_TIMEOUT_MS = 500;

    public interface AudioOffloadListener {
        default void onOffloadedPlayback(boolean z) {
        }

        default void onSleepingForOffloadChanged(boolean z) {
        }
    }

    public static final class Builder {
        O0O0oO0O0o analyticsCollectorFunction;
        AudioAttributes audioAttributes;
        InterfaceC5165OOoOOOoO bandwidthMeterSupplier;
        boolean buildCalled;
        Clock clock;
        final Context context;
        long detachSurfaceTimeoutMs;
        boolean deviceVolumeControlEnabled;
        boolean dynamicSchedulingEnabled;
        long foregroundModeTimeoutMs;
        boolean handleAudioBecomingNoisy;
        boolean handleAudioFocus;
        LivePlaybackSpeedControl livePlaybackSpeedControl;
        InterfaceC5165OOoOOOoO loadControlSupplier;
        Looper looper;
        long maxSeekToPreviousPositionMs;
        InterfaceC5165OOoOOOoO mediaSourceFactorySupplier;
        boolean pauseAtEndOfMediaItems;
        PlaybackLooperProvider playbackLooperProvider;
        String playerName;
        int priority;
        PriorityTaskManager priorityTaskManager;
        long releaseTimeoutMs;
        InterfaceC5165OOoOOOoO renderersFactorySupplier;
        ScrubbingModeParameters scrubbingModeParameters;
        long seekBackIncrementMs;
        long seekForwardIncrementMs;
        SeekParameters seekParameters;
        boolean skipSilenceEnabled;
        SuitableOutputChecker suitableOutputChecker;
        boolean suppressPlaybackOnUnsuitableOutput;
        InterfaceC5165OOoOOOoO trackSelectorSupplier;
        boolean useLazyPreparation;
        boolean usePlatformDiagnostics;
        int videoChangeFrameRateStrategy;
        int videoScalingMode;
        int wakeMode;

        public Builder(final Context context) {
            this(context, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.OOo0ŻOOo0૭Ż
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5132oOooooOooo(context);
                }
            }, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.OOoOŽOOoOࣗŽ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5111O000oO000o(context);
                }
            });
        }

        /* renamed from: O000oŠO000o͗Š */
        public static /* synthetic */ MediaSource.Factory m5111O000oO000o(Context context) {
            return new DefaultMediaSourceFactory(context, new DefaultExtractorsFactory());
        }

        /* renamed from: O00ooťO00ooӂť */
        public static /* synthetic */ RenderersFactory m5112O00ooO00oo(RenderersFactory renderersFactory) {
            return renderersFactory;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public static /* synthetic */ LoadControl m5113O0O0oO0O0o(LoadControl loadControl) {
            return loadControl;
        }

        /* renamed from: O0OOoŨO0OOoચŨ */
        public static /* synthetic */ MediaSource.Factory m5114O0OOoO0OOo(MediaSource.Factory factory) {
            return factory;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public static /* synthetic */ BandwidthMeter m5115O0Oo0O0Oo0(BandwidthMeter bandwidthMeter) {
            return bandwidthMeter;
        }

        /* renamed from: O0OooūO0Oooېū */
        public static /* synthetic */ MediaSource.Factory m5116O0OooO0Ooo(MediaSource.Factory factory) {
            return factory;
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public static /* synthetic */ RenderersFactory m5117O0o00O0o00(Context context) {
            return new DefaultRenderersFactory(context);
        }

        /* renamed from: O0o0oůO0o0oͻů */
        public static /* synthetic */ TrackSelector m5119O0o0oO0o0o(TrackSelector trackSelector) {
            return trackSelector;
        }

        /* renamed from: O0oO0űO0oO0ƙű */
        public static /* synthetic */ RenderersFactory m5120O0oO0O0oO0(RenderersFactory renderersFactory) {
            return renderersFactory;
        }

        /* renamed from: O0oOOŲO0oOOࢲŲ */
        public static /* synthetic */ AnalyticsCollector m5121O0oOOO0oOO(AnalyticsCollector analyticsCollector, Clock clock) {
            return analyticsCollector;
        }

        /* renamed from: O0oOoųO0oOoৈų */
        public static /* synthetic */ MediaSource.Factory m5122O0oOoO0oOo(MediaSource.Factory factory) {
            return factory;
        }

        /* renamed from: O0oo0ŴO0oo0ဉŴ */
        public static /* synthetic */ RenderersFactory m5123O0oo0O0oo0(RenderersFactory renderersFactory) {
            return renderersFactory;
        }

        /* renamed from: O0oooŷO0oooـŷ */
        public static /* synthetic */ TrackSelector m5124O0oooO0ooo(TrackSelector trackSelector) {
            return trackSelector;
        }

        /* renamed from: O0ooŵO0ooॷŵ */
        public static /* synthetic */ AnalyticsCollector m5125O0ooO0oo(AnalyticsCollector analyticsCollector, Clock clock) {
            return analyticsCollector;
        }

        /* renamed from: OOOoźOOOoօź */
        public static /* synthetic */ BandwidthMeter m5126OOOoOOOo(BandwidthMeter bandwidthMeter) {
            return bandwidthMeter;
        }

        /* renamed from: OOo0ŻOOo0૭Ż */
        public static /* synthetic */ TrackSelector m5127OOo0OOo0(Context context) {
            return new DefaultTrackSelector(context);
        }

        /* renamed from: OOoOŽOOoOࣗŽ */
        public static /* synthetic */ LoadControl m5128OOoOOOoO(LoadControl loadControl) {
            return loadControl;
        }

        /* renamed from: oOOooşoOOooವş */
        public static /* synthetic */ MediaSource.Factory m5129oOOoooOOoo(Context context) {
            return new DefaultMediaSourceFactory(context, new DefaultExtractorsFactory());
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public static /* synthetic */ MediaSource.Factory m5130oOoOoOoO(MediaSource.Factory factory) {
            return factory;
        }

        /* renamed from: oOooOęoOooOၑę */
        public static /* synthetic */ RenderersFactory m5131oOooOoOooO(RenderersFactory renderersFactory) {
            return renderersFactory;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public static /* synthetic */ RenderersFactory m5132oOooooOooo(Context context) {
            return new DefaultRenderersFactory(context);
        }

        public ExoPlayer build() {
            Assertions.checkState(!this.buildCalled);
            this.buildCalled = true;
            return new ExoPlayerImpl(this, null);
        }

        public SimpleExoPlayer buildSimpleExoPlayer() {
            Assertions.checkState(!this.buildCalled);
            this.buildCalled = true;
            return new SimpleExoPlayer(this);
        }

        public Builder experimentalSetDynamicSchedulingEnabled(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.dynamicSchedulingEnabled = z;
            return this;
        }

        public Builder experimentalSetForegroundModeTimeoutMs(long j) {
            Assertions.checkState(!this.buildCalled);
            this.foregroundModeTimeoutMs = j;
            return this;
        }

        public Builder setAnalyticsCollector(final AnalyticsCollector analyticsCollector) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(analyticsCollector);
            this.analyticsCollectorFunction = new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.OOOoźOOOoօź
                @Override // com.google.common.base.O0O0oO0O0o
                public final Object apply(Object obj) {
                    return ExoPlayer.Builder.m5125O0ooO0oo(analyticsCollector, (Clock) obj);
                }
            };
            return this;
        }

        public Builder setAudioAttributes(AudioAttributes audioAttributes, boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.audioAttributes = (AudioAttributes) Assertions.checkNotNull(audioAttributes);
            this.handleAudioFocus = z;
            return this;
        }

        public Builder setBandwidthMeter(final BandwidthMeter bandwidthMeter) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(bandwidthMeter);
            this.bandwidthMeterSupplier = new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.OoO0OƌOoO0Oҏƌ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5126OOOoOOOo(bandwidthMeter);
                }
            };
            return this;
        }

        public Builder setClock(Clock clock) {
            Assertions.checkState(!this.buildCalled);
            this.clock = clock;
            return this;
        }

        public Builder setDetachSurfaceTimeoutMs(long j) {
            Assertions.checkState(!this.buildCalled);
            this.detachSurfaceTimeoutMs = j;
            return this;
        }

        public Builder setDeviceVolumeControlEnabled(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.deviceVolumeControlEnabled = z;
            return this;
        }

        public Builder setHandleAudioBecomingNoisy(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.handleAudioBecomingNoisy = z;
            return this;
        }

        public Builder setLivePlaybackSpeedControl(LivePlaybackSpeedControl livePlaybackSpeedControl) {
            Assertions.checkState(!this.buildCalled);
            this.livePlaybackSpeedControl = (LivePlaybackSpeedControl) Assertions.checkNotNull(livePlaybackSpeedControl);
            return this;
        }

        public Builder setLoadControl(final LoadControl loadControl) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(loadControl);
            this.loadControlSupplier = new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.O0oooŷO0oooـŷ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5113O0O0oO0O0o(loadControl);
                }
            };
            return this;
        }

        public Builder setLooper(Looper looper) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(looper);
            this.looper = looper;
            return this;
        }

        public Builder setMaxSeekToPreviousPositionMs(long j) {
            Assertions.checkArgument(j >= 0);
            Assertions.checkState(!this.buildCalled);
            this.maxSeekToPreviousPositionMs = j;
            return this;
        }

        public Builder setMediaSourceFactory(final MediaSource.Factory factory) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(factory);
            this.mediaSourceFactorySupplier = new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.OoooOƟOoooOˡƟ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5114O0OOoO0OOo(factory);
                }
            };
            return this;
        }

        public Builder setName(String str) {
            Assertions.checkState(!this.buildCalled);
            this.playerName = str;
            return this;
        }

        public Builder setPauseAtEndOfMediaItems(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.pauseAtEndOfMediaItems = z;
            return this;
        }

        public Builder setPlaybackLooper(Looper looper) {
            Assertions.checkState((this.buildCalled || looper == Looper.getMainLooper()) ? false : true);
            this.playbackLooperProvider = new PlaybackLooperProvider(looper);
            return this;
        }

        public Builder setPlaybackLooperProvider(PlaybackLooperProvider playbackLooperProvider) {
            Assertions.checkState(!this.buildCalled);
            this.playbackLooperProvider = playbackLooperProvider;
            return this;
        }

        public Builder setPriority(int i) {
            Assertions.checkState(!this.buildCalled);
            this.priority = i;
            return this;
        }

        public Builder setPriorityTaskManager(PriorityTaskManager priorityTaskManager) {
            Assertions.checkState(!this.buildCalled);
            this.priorityTaskManager = priorityTaskManager;
            return this;
        }

        public Builder setReleaseTimeoutMs(long j) {
            Assertions.checkState(!this.buildCalled);
            this.releaseTimeoutMs = j;
            return this;
        }

        public Builder setRenderersFactory(final RenderersFactory renderersFactory) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(renderersFactory);
            this.renderersFactorySupplier = new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.Oo00oƀOo00oરƀ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5131oOooOoOooO(renderersFactory);
                }
            };
            return this;
        }

        public Builder setScrubbingModeParameters(ScrubbingModeParameters scrubbingModeParameters) {
            Assertions.checkState(!this.buildCalled);
            this.scrubbingModeParameters = (ScrubbingModeParameters) Assertions.checkNotNull(scrubbingModeParameters);
            return this;
        }

        public Builder setSeekBackIncrementMs(long j) {
            Assertions.checkArgument(j > 0);
            Assertions.checkState(!this.buildCalled);
            this.seekBackIncrementMs = j;
            return this;
        }

        public Builder setSeekForwardIncrementMs(long j) {
            Assertions.checkArgument(j > 0);
            Assertions.checkState(!this.buildCalled);
            this.seekForwardIncrementMs = j;
            return this;
        }

        public Builder setSeekParameters(SeekParameters seekParameters) {
            Assertions.checkState(!this.buildCalled);
            this.seekParameters = (SeekParameters) Assertions.checkNotNull(seekParameters);
            return this;
        }

        public Builder setSkipSilenceEnabled(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.skipSilenceEnabled = z;
            return this;
        }

        public Builder setSuitableOutputChecker(SuitableOutputChecker suitableOutputChecker) {
            Assertions.checkState(!this.buildCalled);
            this.suitableOutputChecker = suitableOutputChecker;
            return this;
        }

        public Builder setSuppressPlaybackOnUnsuitableOutput(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.suppressPlaybackOnUnsuitableOutput = z;
            return this;
        }

        public Builder setTrackSelector(final TrackSelector trackSelector) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(trackSelector);
            this.trackSelectorSupplier = new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.OooooƞOooooלƞ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5119O0o0oO0o0o(trackSelector);
                }
            };
            return this;
        }

        public Builder setUseLazyPreparation(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.useLazyPreparation = z;
            return this;
        }

        public Builder setUsePlatformDiagnostics(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.usePlatformDiagnostics = z;
            return this;
        }

        public Builder setVideoChangeFrameRateStrategy(int i) {
            Assertions.checkState(!this.buildCalled);
            this.videoChangeFrameRateStrategy = i;
            return this;
        }

        public Builder setVideoScalingMode(int i) {
            Assertions.checkState(!this.buildCalled);
            this.videoScalingMode = i;
            return this;
        }

        public Builder setWakeMode(int i) {
            Assertions.checkState(!this.buildCalled);
            this.wakeMode = i;
            return this;
        }

        public Builder(final Context context, final RenderersFactory renderersFactory) {
            this(context, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.Oo0o0ƄOo0o0కƄ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5123O0oo0O0oo0(renderersFactory);
                }
            }, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.Oo0oOƆOo0oOࡂƆ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5129oOOoooOOoo(context);
                }
            });
            Assertions.checkNotNull(renderersFactory);
        }

        public Builder(final Context context, final MediaSource.Factory factory) {
            this(context, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.Oooo0ƜOooo0भƜ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5117O0o00O0o00(context);
                }
            }, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.OoooƝOoooैƝ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5130oOoOoOoO(factory);
                }
            });
            Assertions.checkNotNull(factory);
        }

        public Builder(Context context, final RenderersFactory renderersFactory, final MediaSource.Factory factory) {
            this(context, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.Oo0OOƂOo0OOஐƂ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5112O00ooO00oo(renderersFactory);
                }
            }, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.Oo0OoƃOo0Oo෦ƃ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5116O0OooO0Ooo(factory);
                }
            });
            Assertions.checkNotNull(renderersFactory);
            Assertions.checkNotNull(factory);
        }

        public Builder(Context context, final RenderersFactory renderersFactory, final MediaSource.Factory factory, final TrackSelector trackSelector, final LoadControl loadControl, final BandwidthMeter bandwidthMeter, final AnalyticsCollector analyticsCollector) {
            this(context, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.OoO0ƊOoO0јƊ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5120O0oO0O0oO0(renderersFactory);
                }
            }, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.OoO0oƋOoO0oǯƋ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5122O0oOoO0oOo(factory);
                }
            }, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.OoOO0ƏOoOO0ҞƏ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5124O0oooO0ooo(trackSelector);
                }
            }, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.OoOoƒOoOoतƒ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5128OOoOOOoO(loadControl);
                }
            }, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.OoOoOƓOoOoOಢƓ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5115O0Oo0O0Oo0(bandwidthMeter);
                }
            }, new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.OoOooƔOoOooғƔ
                @Override // com.google.common.base.O0O0oO0O0o
                public final Object apply(Object obj) {
                    return ExoPlayer.Builder.m5121O0oOOO0oOO(analyticsCollector, (Clock) obj);
                }
            });
            Assertions.checkNotNull(renderersFactory);
            Assertions.checkNotNull(factory);
            Assertions.checkNotNull(trackSelector);
            Assertions.checkNotNull(bandwidthMeter);
            Assertions.checkNotNull(analyticsCollector);
        }

        private Builder(final Context context, InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO, InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO2) {
            this(context, interfaceC5165OOoOOOoO, interfaceC5165OOoOOOoO2, new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.Ooo00ƕOoo00ชƕ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return ExoPlayer.Builder.m5127OOo0OOo0(context);
                }
            }, new C2022Ooo0OOoo0O(), new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.exoplayer.Ooo0oƘOoo0oฑƘ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return DefaultBandwidthMeter.getSingletonInstance(context);
                }
            }, new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.OooOoƛOooOo߰ƛ
                @Override // com.google.common.base.O0O0oO0O0o
                public final Object apply(Object obj) {
                    return new DefaultAnalyticsCollector((Clock) obj);
                }
            });
        }

        private Builder(Context context, InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO, InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO2, InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO3, InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO4, InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO5, O0O0oO0O0o o0O0oO0O0o) {
            this.context = (Context) Assertions.checkNotNull(context);
            this.renderersFactorySupplier = interfaceC5165OOoOOOoO;
            this.mediaSourceFactorySupplier = interfaceC5165OOoOOOoO2;
            this.trackSelectorSupplier = interfaceC5165OOoOOOoO3;
            this.loadControlSupplier = interfaceC5165OOoOOOoO4;
            this.bandwidthMeterSupplier = interfaceC5165OOoOOOoO5;
            this.analyticsCollectorFunction = o0O0oO0O0o;
            this.looper = Util.getCurrentOrMainLooper();
            this.audioAttributes = AudioAttributes.DEFAULT;
            this.wakeMode = 0;
            this.videoScalingMode = 1;
            this.videoChangeFrameRateStrategy = 0;
            this.useLazyPreparation = true;
            this.seekParameters = SeekParameters.DEFAULT;
            this.seekBackIncrementMs = 5000L;
            this.seekForwardIncrementMs = 15000L;
            this.maxSeekToPreviousPositionMs = 3000L;
            this.scrubbingModeParameters = ScrubbingModeParameters.DEFAULT;
            this.livePlaybackSpeedControl = new DefaultLivePlaybackSpeedControl.Builder().build();
            this.clock = Clock.DEFAULT;
            this.releaseTimeoutMs = 500L;
            this.detachSurfaceTimeoutMs = 2000L;
            this.usePlatformDiagnostics = true;
            this.playerName = "";
            this.priority = -1000;
            this.suitableOutputChecker = new DefaultSuitableOutputChecker();
        }
    }

    public static class PreloadConfiguration {
        public static final PreloadConfiguration DEFAULT = new PreloadConfiguration(-9223372036854775807L);
        public final long targetPreloadDurationUs;

        public PreloadConfiguration(long j) {
            this.targetPreloadDurationUs = j;
        }
    }

    void addAnalyticsListener(AnalyticsListener analyticsListener);

    void addAudioOffloadListener(AudioOffloadListener audioOffloadListener);

    void addMediaSource(int i, MediaSource mediaSource);

    void addMediaSource(MediaSource mediaSource);

    void addMediaSources(int i, List<MediaSource> list);

    void addMediaSources(List<MediaSource> list);

    void clearAuxEffectInfo();

    void clearCameraMotionListener(CameraMotionListener cameraMotionListener);

    void clearVideoFrameMetadataListener(VideoFrameMetadataListener videoFrameMetadataListener);

    PlayerMessage createMessage(PlayerMessage.Target target);

    AnalyticsCollector getAnalyticsCollector();

    DecoderCounters getAudioDecoderCounters();

    Format getAudioFormat();

    int getAudioSessionId();

    Clock getClock();

    @Deprecated
    TrackGroupArray getCurrentTrackGroups();

    @Deprecated
    TrackSelectionArray getCurrentTrackSelections();

    boolean getPauseAtEndOfMediaItems();

    Looper getPlaybackLooper();

    @Override // androidx.media3.common.Player
    ExoPlaybackException getPlayerError();

    PreloadConfiguration getPreloadConfiguration();

    Renderer getRenderer(int i);

    int getRendererCount();

    int getRendererType(int i);

    ScrubbingModeParameters getScrubbingModeParameters();

    default Renderer getSecondaryRenderer(int i) {
        return null;
    }

    SeekParameters getSeekParameters();

    ShuffleOrder getShuffleOrder();

    boolean getSkipSilenceEnabled();

    TrackSelector getTrackSelector();

    int getVideoChangeFrameRateStrategy();

    DecoderCounters getVideoDecoderCounters();

    Format getVideoFormat();

    int getVideoScalingMode();

    boolean isReleased();

    boolean isScrubbingModeEnabled();

    boolean isSleepingForOffload();

    boolean isTunnelingEnabled();

    @Deprecated
    void prepare(MediaSource mediaSource);

    @Deprecated
    void prepare(MediaSource mediaSource, boolean z, boolean z2);

    @Override // androidx.media3.common.Player
    void release();

    void removeAnalyticsListener(AnalyticsListener analyticsListener);

    void removeAudioOffloadListener(AudioOffloadListener audioOffloadListener);

    @Override // androidx.media3.common.Player
    void replaceMediaItem(int i, MediaItem mediaItem);

    @Override // androidx.media3.common.Player
    void replaceMediaItems(int i, int i2, List<MediaItem> list);

    void setAudioSessionId(int i);

    void setAuxEffectInfo(AuxEffectInfo auxEffectInfo);

    void setCameraMotionListener(CameraMotionListener cameraMotionListener);

    void setForegroundMode(boolean z);

    void setHandleAudioBecomingNoisy(boolean z);

    void setImageOutput(ImageOutput imageOutput);

    void setMediaSource(MediaSource mediaSource);

    void setMediaSource(MediaSource mediaSource, long j);

    void setMediaSource(MediaSource mediaSource, boolean z);

    void setMediaSources(List<MediaSource> list);

    void setMediaSources(List<MediaSource> list, int i, long j);

    void setMediaSources(List<MediaSource> list, boolean z);

    void setPauseAtEndOfMediaItems(boolean z);

    void setPreferredAudioDevice(AudioDeviceInfo audioDeviceInfo);

    void setPreloadConfiguration(PreloadConfiguration preloadConfiguration);

    void setPriority(int i);

    void setPriorityTaskManager(PriorityTaskManager priorityTaskManager);

    void setScrubbingModeEnabled(boolean z);

    void setScrubbingModeParameters(ScrubbingModeParameters scrubbingModeParameters);

    void setSeekParameters(SeekParameters seekParameters);

    void setShuffleOrder(ShuffleOrder shuffleOrder);

    void setSkipSilenceEnabled(boolean z);

    void setVideoChangeFrameRateStrategy(int i);

    void setVideoEffects(List<Effect> list);

    void setVideoFrameMetadataListener(VideoFrameMetadataListener videoFrameMetadataListener);

    void setVideoScalingMode(int i);

    void setWakeMode(int i);
}
