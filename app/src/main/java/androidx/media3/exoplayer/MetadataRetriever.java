package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import androidx.media3.extractor.DefaultExtractorsFactory;
import com.google.common.util.concurrent.AbstractC5249O0oo0O0oo0;
import com.google.common.util.concurrent.InterfaceC5247O0oOOO0oOO;
import com.google.common.util.concurrent.Oo00oOo00o;
import com.google.common.util.concurrent.Oo0o0Oo0o0;
import com.google.common.util.concurrent.OoO0OOoO0O;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class MetadataRetriever implements AutoCloseable {
    public static final int DEFAULT_MAXIMUM_PARALLEL_RETRIEVALS = 5;
    private final List<Oo00oOo00o> allFutures;
    private final Clock clock;
    private MetadataRetrieverInternal internalRetriever;
    private final Object lock;
    private final MediaItem mediaItem;
    private final MediaSource.Factory mediaSourceFactory;
    private OoO0OOoO0O preparationFuture;
    private boolean released;

    public static final class Builder {
        private Clock clock;
        private final Context context;
        private final MediaItem mediaItem;
        private MediaSource.Factory mediaSourceFactory;

        public Builder(Context context, MediaItem mediaItem) {
            this.context = context != null ? context.getApplicationContext() : null;
            this.mediaItem = (MediaItem) Assertions.checkNotNull(mediaItem);
            this.clock = Clock.DEFAULT;
        }

        public MetadataRetriever build() {
            if (this.mediaSourceFactory == null) {
                Assertions.checkStateNotNull(this.context, "Context must be provided if MediaSource.Factory is not set.");
                this.mediaSourceFactory = new DefaultMediaSourceFactory(this.context, new DefaultExtractorsFactory().setMp4ExtractorFlags(6));
            }
            return new MetadataRetriever(this.mediaItem, (MediaSource.Factory) Assertions.checkNotNull(this.mediaSourceFactory), this.clock);
        }

        public Builder setClock(Clock clock) {
            this.clock = (Clock) Assertions.checkNotNull(clock);
            return this;
        }

        public Builder setMediaSourceFactory(MediaSource.Factory factory) {
            this.mediaSourceFactory = (MediaSource.Factory) Assertions.checkNotNull(factory);
            return this;
        }
    }

    public static final class InternalResult {
        public final Timeline timeline;
        public final TrackGroupArray trackGroups;

        public InternalResult(TrackGroupArray trackGroupArray, Timeline timeline) {
            this.trackGroups = trackGroupArray;
            this.timeline = timeline;
        }
    }

    public static final class MetadataRetrieverInternal {
        private static final int MESSAGE_CHECK_FOR_FAILURE = 2;
        private static final int MESSAGE_CONTINUE_LOADING = 3;
        private static final int MESSAGE_PREPARE_SOURCE = 1;
        private static final int MESSAGE_RELEASE = 4;
        private static final SharedWorkerThread SHARED_WORKER_THREAD = new SharedWorkerThread();
        private final MediaItem mediaItem;
        private final MediaSource.Factory mediaSourceFactory;
        private final HandlerWrapper mediaSourceHandler;
        private final OnFailureListener onFailureListener;
        private final OnPreparedListener onPreparedListener;

        public final class MediaSourceHandlerCallback implements Handler.Callback {
            private static final int ERROR_POLL_INTERVAL_MS = 100;
            private MediaPeriod mediaPeriod;
            private MediaSource mediaSource;
            private final MediaSourceCaller mediaSourceCaller = new MediaSourceCaller();
            private boolean released;
            private Timeline timeline;

            public final class MediaSourceCaller implements MediaSource.MediaSourceCaller {
                private boolean mediaPeriodCreated;
                private final MediaPeriodCallback mediaPeriodCallback = new MediaPeriodCallback();
                private final Allocator allocator = new DefaultAllocator(true, 65536);

                public final class MediaPeriodCallback implements MediaPeriod.Callback {
                    private MediaPeriodCallback() {
                    }

                    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
                    public void onPrepared(MediaPeriod mediaPeriod) {
                        MetadataRetrieverInternal.this.onPreparedListener.onPrepared(mediaPeriod.getTrackGroups(), (Timeline) Assertions.checkNotNull(MediaSourceHandlerCallback.this.timeline));
                        MetadataRetrieverInternal.this.mediaSourceHandler.obtainMessage(4).sendToTarget();
                    }

                    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
                    public void onContinueLoadingRequested(MediaPeriod mediaPeriod) {
                        MetadataRetrieverInternal.this.mediaSourceHandler.obtainMessage(3).sendToTarget();
                    }
                }

                public MediaSourceCaller() {
                }

                @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
                public void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline) {
                    MediaSourceHandlerCallback.this.timeline = timeline;
                    if (this.mediaPeriodCreated) {
                        return;
                    }
                    this.mediaPeriodCreated = true;
                    MediaSourceHandlerCallback.this.mediaPeriod = mediaSource.createPeriod(new MediaSource.MediaPeriodId(timeline.getUidOfPeriod(0)), this.allocator, 0L);
                    MediaSourceHandlerCallback.this.mediaPeriod.prepare(this.mediaPeriodCallback, 0L);
                }
            }

            public MediaSourceHandlerCallback() {
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (this.released) {
                    return true;
                }
                int i = message.what;
                if (i == 1) {
                    MediaSource mediaSourceCreateMediaSource = MetadataRetrieverInternal.this.mediaSourceFactory.createMediaSource((MediaItem) message.obj);
                    this.mediaSource = mediaSourceCreateMediaSource;
                    mediaSourceCreateMediaSource.prepareSource(this.mediaSourceCaller, null, PlayerId.UNSET);
                    MetadataRetrieverInternal.this.mediaSourceHandler.sendEmptyMessage(2);
                    return true;
                }
                if (i == 2) {
                    try {
                        MediaPeriod mediaPeriod = this.mediaPeriod;
                        if (mediaPeriod == null) {
                            ((MediaSource) Assertions.checkNotNull(this.mediaSource)).maybeThrowSourceInfoRefreshError();
                        } else {
                            mediaPeriod.maybeThrowPrepareError();
                        }
                        MetadataRetrieverInternal.this.mediaSourceHandler.sendEmptyMessageDelayed(2, 100);
                    } catch (IOException e) {
                        MetadataRetrieverInternal.this.onFailureListener.onFailure(e);
                        MetadataRetrieverInternal.this.mediaSourceHandler.obtainMessage(4).sendToTarget();
                    }
                    return true;
                }
                if (i == 3) {
                    ((MediaPeriod) Assertions.checkNotNull(this.mediaPeriod)).continueLoading(new LoadingInfo.Builder().setPlaybackPositionUs(0L).build());
                    return true;
                }
                if (i != 4) {
                    return false;
                }
                if (this.mediaPeriod != null) {
                    ((MediaSource) Assertions.checkNotNull(this.mediaSource)).releasePeriod(this.mediaPeriod);
                }
                MediaSource mediaSource = this.mediaSource;
                if (mediaSource != null) {
                    mediaSource.releaseSource(this.mediaSourceCaller);
                }
                MetadataRetrieverInternal.this.mediaSourceHandler.removeCallbacksAndMessages(null);
                MetadataRetrieverInternal.SHARED_WORKER_THREAD.removeWorker();
                this.released = true;
                return true;
            }
        }

        public interface OnFailureListener {
            void onFailure(Exception exc);
        }

        public interface OnPreparedListener {
            void onPrepared(TrackGroupArray trackGroupArray, Timeline timeline);
        }

        public MetadataRetrieverInternal(MediaSource.Factory factory, MediaItem mediaItem, Clock clock, OnPreparedListener onPreparedListener, OnFailureListener onFailureListener) {
            this.mediaSourceFactory = factory;
            this.mediaItem = mediaItem;
            this.onPreparedListener = onPreparedListener;
            this.onFailureListener = onFailureListener;
            this.mediaSourceHandler = clock.createHandler(SHARED_WORKER_THREAD.addWorker(), new MediaSourceHandlerCallback());
        }

        public void queueRetrieval() {
            SHARED_WORKER_THREAD.startRetrieval(this);
        }

        public void release() {
            this.mediaSourceHandler.obtainMessage(4).sendToTarget();
        }

        public void start() {
            this.mediaSourceHandler.obtainMessage(1, this.mediaItem).sendToTarget();
        }
    }

    public static final class SharedWorkerThread {
        public static final AtomicInteger MAX_PARALLEL_RETRIEVALS = new AtomicInteger(5);
        private HandlerThread mediaSourceThread;
        private final Deque<MetadataRetrieverInternal> pendingRetrievals = new ArrayDeque();
        private int referenceCount;

        private void maybeStartNewRetrieval() {
            if (!this.pendingRetrievals.isEmpty() && this.referenceCount - this.pendingRetrievals.size() < MAX_PARALLEL_RETRIEVALS.get()) {
                this.pendingRetrievals.removeFirst().start();
            }
        }

        public synchronized Looper addWorker() {
            try {
                if (this.mediaSourceThread == null) {
                    Assertions.checkState(this.referenceCount == 0);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:MetadataRetriever");
                    this.mediaSourceThread = handlerThread;
                    handlerThread.start();
                }
                this.referenceCount++;
            } catch (Throwable th) {
                throw th;
            }
            return ((HandlerThread) Assertions.checkNotNull(this.mediaSourceThread)).getLooper();
        }

        public synchronized void removeWorker() {
            try {
                int i = this.referenceCount - 1;
                this.referenceCount = i;
                if (i == 0) {
                    ((HandlerThread) Assertions.checkNotNull(this.mediaSourceThread)).quit();
                    this.mediaSourceThread = null;
                    this.pendingRetrievals.clear();
                } else {
                    maybeStartNewRetrieval();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void startRetrieval(MetadataRetrieverInternal metadataRetrieverInternal) {
            this.pendingRetrievals.addLast(metadataRetrieverInternal);
            maybeStartNewRetrieval();
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static /* synthetic */ void m5196O0Oo0O0Oo0(MetadataRetriever metadataRetriever, TrackGroupArray trackGroupArray, Timeline timeline) {
        synchronized (metadataRetriever.lock) {
            ((OoO0OOoO0O) Assertions.checkNotNull(metadataRetriever.preparationFuture)).mo11260Ooo00Ooo00(new InternalResult(trackGroupArray, timeline));
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ void m5197oOOoooOOoo(MetadataRetriever metadataRetriever) {
        synchronized (metadataRetriever.lock) {
            try {
                MetadataRetrieverInternal metadataRetrieverInternal = metadataRetriever.internalRetriever;
                if (metadataRetrieverInternal != null) {
                    metadataRetrieverInternal.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ void m5198oOooooOooo(MetadataRetriever metadataRetriever, Exception exc) {
        synchronized (metadataRetriever.lock) {
            ((OoO0OOoO0O) Assertions.checkNotNull(metadataRetriever.preparationFuture)).mo11261Ooo0OOoo0O(exc);
        }
    }

    @Deprecated
    public static Oo00oOo00o retrieveMetadata(Context context, MediaItem mediaItem) {
        return retrieveMetadata(context, mediaItem, Clock.DEFAULT);
    }

    public static void setMaximumParallelRetrievals(int i) {
        Assertions.checkArgument(i >= 1);
        SharedWorkerThread.MAX_PARALLEL_RETRIEVALS.set(i);
    }

    private void startPreparation() {
        if (this.preparationFuture == null) {
            this.preparationFuture = OoO0OOoO0O.m11259Oooo0Oooo0();
            MetadataRetrieverInternal metadataRetrieverInternal = new MetadataRetrieverInternal(this.mediaSourceFactory, this.mediaItem, this.clock, new MetadataRetrieverInternal.OnPreparedListener() { // from class: androidx.media3.exoplayer.oo0ooǸoo0ooໆǸ
                @Override // androidx.media3.exoplayer.MetadataRetriever.MetadataRetrieverInternal.OnPreparedListener
                public final void onPrepared(TrackGroupArray trackGroupArray, Timeline timeline) {
                    MetadataRetriever.m5196O0Oo0O0Oo0(this.f6495oOooOoOooO, trackGroupArray, timeline);
                }
            }, new MetadataRetrieverInternal.OnFailureListener() { // from class: androidx.media3.exoplayer.ooO0OǻooO0O९ǻ
                @Override // androidx.media3.exoplayer.MetadataRetriever.MetadataRetrieverInternal.OnFailureListener
                public final void onFailure(Exception exc) {
                    MetadataRetriever.m5198oOooooOooo(this.f6499oOooOoOooO, exc);
                }
            });
            this.internalRetriever = metadataRetrieverInternal;
            metadataRetrieverInternal.queueRetrieval();
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            try {
                if (this.released) {
                    return;
                }
                this.released = true;
                AbstractC5249O0oo0O0oo0.m11237O000oO000o(this.allFutures).m11243oOooooOooo(new Runnable() { // from class: androidx.media3.exoplayer.ooO0oǼooO0oοǼ
                    @Override // java.lang.Runnable
                    public final void run() {
                        MetadataRetriever.m5197oOOoooOOoo(this.f6500oOOoooOOoo);
                    }
                }, Oo0o0Oo0o0.m11250oOooOoOooO());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Oo00oOo00o retrieveDurationUs() {
        synchronized (this.lock) {
            try {
                if (this.released) {
                    return AbstractC5249O0oo0O0oo0.m11239oOoOoOoO(new IllegalStateException("Retriever is released."));
                }
                Oo00oOo00o oo00oOo00oRetrieveTimeline = retrieveTimeline();
                final OoO0OOoO0O ooO0OOoO0OM11259Oooo0Oooo0 = OoO0OOoO0O.m11259Oooo0Oooo0();
                this.allFutures.add(ooO0OOoO0OM11259Oooo0Oooo0);
                AbstractC5249O0oo0O0oo0.m11240oOooOoOooO(oo00oOo00oRetrieveTimeline, new InterfaceC5247O0oOOO0oOO() { // from class: androidx.media3.exoplayer.MetadataRetriever.3
                    @Override // com.google.common.util.concurrent.InterfaceC5247O0oOOO0oOO
                    public void onFailure(Throwable th) {
                        ooO0OOoO0OM11259Oooo0Oooo0.mo11261Ooo0OOoo0O(th);
                    }

                    @Override // com.google.common.util.concurrent.InterfaceC5247O0oOOO0oOO
                    public void onSuccess(Timeline timeline) {
                        if (timeline.isEmpty()) {
                            ooO0OOoO0OM11259Oooo0Oooo0.mo11260Ooo00Ooo00(-9223372036854775807L);
                        } else {
                            ooO0OOoO0OM11259Oooo0Oooo0.mo11260Ooo00Ooo00(Long.valueOf(timeline.getWindow(0, new Timeline.Window()).getDurationUs()));
                        }
                    }
                }, Oo0o0Oo0o0.m11250oOooOoOooO());
                return ooO0OOoO0OM11259Oooo0Oooo0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Oo00oOo00o retrieveTimeline() {
        synchronized (this.lock) {
            try {
                if (this.released) {
                    return AbstractC5249O0oo0O0oo0.m11239oOoOoOoO(new IllegalStateException("Retriever is released."));
                }
                startPreparation();
                final OoO0OOoO0O ooO0OOoO0OM11259Oooo0Oooo0 = OoO0OOoO0O.m11259Oooo0Oooo0();
                this.allFutures.add(ooO0OOoO0OM11259Oooo0Oooo0);
                AbstractC5249O0oo0O0oo0.m11240oOooOoOooO((Oo00oOo00o) Assertions.checkNotNull(this.preparationFuture), new InterfaceC5247O0oOOO0oOO() { // from class: androidx.media3.exoplayer.MetadataRetriever.2
                    @Override // com.google.common.util.concurrent.InterfaceC5247O0oOOO0oOO
                    public void onFailure(Throwable th) {
                        ooO0OOoO0OM11259Oooo0Oooo0.mo11261Ooo0OOoo0O(th);
                    }

                    @Override // com.google.common.util.concurrent.InterfaceC5247O0oOOO0oOO
                    public void onSuccess(InternalResult internalResult) {
                        ooO0OOoO0OM11259Oooo0Oooo0.mo11260Ooo00Ooo00(internalResult.timeline);
                    }
                }, Oo0o0Oo0o0.m11250oOooOoOooO());
                return ooO0OOoO0OM11259Oooo0Oooo0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Oo00oOo00o retrieveTrackGroups() {
        synchronized (this.lock) {
            try {
                if (this.released) {
                    return AbstractC5249O0oo0O0oo0.m11239oOoOoOoO(new IllegalStateException("Retriever is released."));
                }
                startPreparation();
                final OoO0OOoO0O ooO0OOoO0OM11259Oooo0Oooo0 = OoO0OOoO0O.m11259Oooo0Oooo0();
                this.allFutures.add(ooO0OOoO0OM11259Oooo0Oooo0);
                AbstractC5249O0oo0O0oo0.m11240oOooOoOooO((Oo00oOo00o) Assertions.checkNotNull(this.preparationFuture), new InterfaceC5247O0oOOO0oOO() { // from class: androidx.media3.exoplayer.MetadataRetriever.1
                    @Override // com.google.common.util.concurrent.InterfaceC5247O0oOOO0oOO
                    public void onFailure(Throwable th) {
                        ooO0OOoO0OM11259Oooo0Oooo0.mo11261Ooo0OOoo0O(th);
                    }

                    @Override // com.google.common.util.concurrent.InterfaceC5247O0oOOO0oOO
                    public void onSuccess(InternalResult internalResult) {
                        ooO0OOoO0OM11259Oooo0Oooo0.mo11260Ooo00Ooo00(internalResult.trackGroups);
                    }
                }, Oo0o0Oo0o0.m11250oOooOoOooO());
                return ooO0OOoO0OM11259Oooo0Oooo0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private MetadataRetriever(MediaItem mediaItem, MediaSource.Factory factory, Clock clock) {
        this.mediaItem = mediaItem;
        this.mediaSourceFactory = factory;
        this.clock = clock;
        this.lock = new Object();
        this.allFutures = new ArrayList();
    }

    @Deprecated
    public static Oo00oOo00o retrieveMetadata(MediaSource.Factory factory, MediaItem mediaItem) {
        return retrieveMetadata(factory, mediaItem, Clock.DEFAULT);
    }

    @Deprecated
    public static Oo00oOo00o retrieveMetadata(Context context, MediaItem mediaItem, Clock clock) {
        MetadataRetriever metadataRetrieverBuild = new Builder(context, mediaItem).setClock(clock).build();
        try {
            Oo00oOo00o oo00oOo00oRetrieveTrackGroups = metadataRetrieverBuild.retrieveTrackGroups();
            metadataRetrieverBuild.close();
            return oo00oOo00oRetrieveTrackGroups;
        } catch (Throwable th) {
            if (metadataRetrieverBuild != null) {
                try {
                    metadataRetrieverBuild.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Deprecated
    private static Oo00oOo00o retrieveMetadata(MediaSource.Factory factory, MediaItem mediaItem, Clock clock) {
        MetadataRetriever metadataRetrieverBuild = new Builder(null, mediaItem).setMediaSourceFactory(factory).setClock(clock).build();
        try {
            Oo00oOo00o oo00oOo00oRetrieveTrackGroups = metadataRetrieverBuild.retrieveTrackGroups();
            metadataRetrieverBuild.close();
            return oo00oOo00oRetrieveTrackGroups;
        } catch (Throwable th) {
            if (metadataRetrieverBuild != null) {
                try {
                    metadataRetrieverBuild.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
