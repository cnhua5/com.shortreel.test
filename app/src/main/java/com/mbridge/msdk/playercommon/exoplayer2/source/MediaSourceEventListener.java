package com.mbridge.msdk.playercommon.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public interface MediaSourceEventListener {

    public static final class EventDispatcher {
        private final CopyOnWriteArrayList<ListenerAndHandler> listenerAndHandlers;

        @Nullable
        public final MediaSource.MediaPeriodId mediaPeriodId;
        private final long mediaTimeOffsetMs;
        public final int windowIndex;

        /* renamed from: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener$EventDispatcher$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ MediaSourceEventListener val$listener;

            public AnonymousClass1(MediaSourceEventListener mediaSourceEventListener) {
                mediaSourceEventListener = mediaSourceEventListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                EventDispatcher eventDispatcher = EventDispatcher.this;
                mediaSourceEventListener.onMediaPeriodCreated(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId);
            }
        }

        /* renamed from: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener$EventDispatcher$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ MediaSourceEventListener val$listener;

            public AnonymousClass2(MediaSourceEventListener mediaSourceEventListener) {
                mediaSourceEventListener = mediaSourceEventListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                EventDispatcher eventDispatcher = EventDispatcher.this;
                mediaSourceEventListener.onMediaPeriodReleased(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId);
            }
        }

        /* renamed from: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener$EventDispatcher$3 */
        public class AnonymousClass3 implements Runnable {
            final /* synthetic */ MediaSourceEventListener val$listener;
            final /* synthetic */ LoadEventInfo val$loadEventInfo;
            final /* synthetic */ MediaLoadData val$mediaLoadData;

            public AnonymousClass3(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
                mediaSourceEventListener = mediaSourceEventListener;
                loadEventInfo = loadEventInfo;
                mediaLoadData = mediaLoadData;
            }

            @Override // java.lang.Runnable
            public void run() {
                MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                EventDispatcher eventDispatcher = EventDispatcher.this;
                mediaSourceEventListener.onLoadStarted(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, loadEventInfo, mediaLoadData);
            }
        }

        /* renamed from: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener$EventDispatcher$4 */
        public class AnonymousClass4 implements Runnable {
            final /* synthetic */ MediaSourceEventListener val$listener;
            final /* synthetic */ LoadEventInfo val$loadEventInfo;
            final /* synthetic */ MediaLoadData val$mediaLoadData;

            public AnonymousClass4(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
                mediaSourceEventListener = mediaSourceEventListener;
                loadEventInfo = loadEventInfo;
                mediaLoadData = mediaLoadData;
            }

            @Override // java.lang.Runnable
            public void run() {
                MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                EventDispatcher eventDispatcher = EventDispatcher.this;
                mediaSourceEventListener.onLoadCompleted(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, loadEventInfo, mediaLoadData);
            }
        }

        /* renamed from: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener$EventDispatcher$5 */
        public class AnonymousClass5 implements Runnable {
            final /* synthetic */ MediaSourceEventListener val$listener;
            final /* synthetic */ LoadEventInfo val$loadEventInfo;
            final /* synthetic */ MediaLoadData val$mediaLoadData;

            public AnonymousClass5(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
                mediaSourceEventListener = mediaSourceEventListener;
                loadEventInfo = loadEventInfo;
                mediaLoadData = mediaLoadData;
            }

            @Override // java.lang.Runnable
            public void run() {
                MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                EventDispatcher eventDispatcher = EventDispatcher.this;
                mediaSourceEventListener.onLoadCanceled(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, loadEventInfo, mediaLoadData);
            }
        }

        /* renamed from: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener$EventDispatcher$6 */
        public class AnonymousClass6 implements Runnable {
            final /* synthetic */ IOException val$error;
            final /* synthetic */ MediaSourceEventListener val$listener;
            final /* synthetic */ LoadEventInfo val$loadEventInfo;
            final /* synthetic */ MediaLoadData val$mediaLoadData;
            final /* synthetic */ boolean val$wasCanceled;

            public AnonymousClass6(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
                mediaSourceEventListener = mediaSourceEventListener;
                loadEventInfo = loadEventInfo;
                mediaLoadData = mediaLoadData;
                iOException = iOException;
                z = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                EventDispatcher eventDispatcher = EventDispatcher.this;
                mediaSourceEventListener.onLoadError(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, loadEventInfo, mediaLoadData, iOException, z);
            }
        }

        /* renamed from: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener$EventDispatcher$7 */
        public class AnonymousClass7 implements Runnable {
            final /* synthetic */ MediaSourceEventListener val$listener;

            public AnonymousClass7(MediaSourceEventListener mediaSourceEventListener) {
                mediaSourceEventListener = mediaSourceEventListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                EventDispatcher eventDispatcher = EventDispatcher.this;
                mediaSourceEventListener.onReadingStarted(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId);
            }
        }

        /* renamed from: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener$EventDispatcher$8 */
        public class AnonymousClass8 implements Runnable {
            final /* synthetic */ MediaSourceEventListener val$listener;
            final /* synthetic */ MediaLoadData val$mediaLoadData;

            public AnonymousClass8(MediaSourceEventListener mediaSourceEventListener, MediaLoadData mediaLoadData) {
                mediaSourceEventListener = mediaSourceEventListener;
                mediaLoadData = mediaLoadData;
            }

            @Override // java.lang.Runnable
            public void run() {
                MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                EventDispatcher eventDispatcher = EventDispatcher.this;
                mediaSourceEventListener.onUpstreamDiscarded(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, mediaLoadData);
            }
        }

        /* renamed from: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener$EventDispatcher$9 */
        public class AnonymousClass9 implements Runnable {
            final /* synthetic */ MediaSourceEventListener val$listener;
            final /* synthetic */ MediaLoadData val$mediaLoadData;

            public AnonymousClass9(MediaSourceEventListener mediaSourceEventListener, MediaLoadData mediaLoadData) {
                mediaSourceEventListener = mediaSourceEventListener;
                mediaLoadData = mediaLoadData;
            }

            @Override // java.lang.Runnable
            public void run() {
                MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                EventDispatcher eventDispatcher = EventDispatcher.this;
                mediaSourceEventListener.onDownstreamFormatChanged(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, mediaLoadData);
            }
        }

        public static final class ListenerAndHandler {
            public final Handler handler;
            public final MediaSourceEventListener listener;

            public ListenerAndHandler(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
                this.handler = handler;
                this.listener = mediaSourceEventListener;
            }
        }

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private long adjustMediaTime(long j) {
            long jUsToMs = C.usToMs(j);
            if (jUsToMs == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.mediaTimeOffsetMs + jUsToMs;
        }

        private void postOrRun(Handler handler, Runnable runnable) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }

        public void addEventListener(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
            Assertions.checkArgument((handler == null || mediaSourceEventListener == null) ? false : true);
            this.listenerAndHandlers.add(new ListenerAndHandler(handler, mediaSourceEventListener));
        }

        public void downstreamFormatChanged(int i, @Nullable Format format, int i2, @Nullable Object obj, long j) {
            downstreamFormatChanged(new MediaLoadData(1, i, format, i2, obj, adjustMediaTime(j), -9223372036854775807L));
        }

        public void loadCanceled(DataSpec dataSpec, int i, long j, long j2, long j3) {
            loadCanceled(dataSpec, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3);
        }

        public void loadCompleted(DataSpec dataSpec, int i, long j, long j2, long j3) {
            loadCompleted(dataSpec, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3);
        }

        public void loadError(DataSpec dataSpec, int i, long j, long j2, long j3, IOException iOException, boolean z) {
            loadError(dataSpec, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3, iOException, z);
        }

        public void loadStarted(DataSpec dataSpec, int i, long j) {
            loadStarted(dataSpec, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j);
        }

        public void mediaPeriodCreated() {
            Assertions.checkState(this.mediaPeriodId != null);
            Iterator<ListenerAndHandler> it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                postOrRun(next.handler, new Runnable() { // from class: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener.EventDispatcher.1
                    final /* synthetic */ MediaSourceEventListener val$listener;

                    public AnonymousClass1(MediaSourceEventListener mediaSourceEventListener) {
                        mediaSourceEventListener = mediaSourceEventListener;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                        EventDispatcher eventDispatcher = EventDispatcher.this;
                        mediaSourceEventListener.onMediaPeriodCreated(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId);
                    }
                });
            }
        }

        public void mediaPeriodReleased() {
            Assertions.checkState(this.mediaPeriodId != null);
            Iterator<ListenerAndHandler> it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                postOrRun(next.handler, new Runnable() { // from class: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener.EventDispatcher.2
                    final /* synthetic */ MediaSourceEventListener val$listener;

                    public AnonymousClass2(MediaSourceEventListener mediaSourceEventListener) {
                        mediaSourceEventListener = mediaSourceEventListener;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                        EventDispatcher eventDispatcher = EventDispatcher.this;
                        mediaSourceEventListener.onMediaPeriodReleased(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId);
                    }
                });
            }
        }

        public void readingStarted() {
            Assertions.checkState(this.mediaPeriodId != null);
            Iterator<ListenerAndHandler> it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                postOrRun(next.handler, new Runnable() { // from class: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener.EventDispatcher.7
                    final /* synthetic */ MediaSourceEventListener val$listener;

                    public AnonymousClass7(MediaSourceEventListener mediaSourceEventListener) {
                        mediaSourceEventListener = mediaSourceEventListener;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                        EventDispatcher eventDispatcher = EventDispatcher.this;
                        mediaSourceEventListener.onReadingStarted(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId);
                    }
                });
            }
        }

        public void removeEventListener(MediaSourceEventListener mediaSourceEventListener) {
            Iterator<ListenerAndHandler> it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                if (next.listener == mediaSourceEventListener) {
                    this.listenerAndHandlers.remove(next);
                }
            }
        }

        public void upstreamDiscarded(int i, long j, long j2) {
            upstreamDiscarded(new MediaLoadData(1, i, null, 3, null, adjustMediaTime(j), adjustMediaTime(j2)));
        }

        @CheckResult
        public EventDispatcher withParameters(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, long j) {
            return new EventDispatcher(this.listenerAndHandlers, i, mediaPeriodId, j);
        }

        private EventDispatcher(CopyOnWriteArrayList<ListenerAndHandler> copyOnWriteArrayList, int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, long j) {
            this.listenerAndHandlers = copyOnWriteArrayList;
            this.windowIndex = i;
            this.mediaPeriodId = mediaPeriodId;
            this.mediaTimeOffsetMs = j;
        }

        public void loadCanceled(DataSpec dataSpec, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            loadCanceled(new LoadEventInfo(dataSpec, j3, j4, j5), new MediaLoadData(i, i2, format, i3, obj, adjustMediaTime(j), adjustMediaTime(j2)));
        }

        public void loadCompleted(DataSpec dataSpec, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            loadCompleted(new LoadEventInfo(dataSpec, j3, j4, j5), new MediaLoadData(i, i2, format, i3, obj, adjustMediaTime(j), adjustMediaTime(j2)));
        }

        public void loadError(DataSpec dataSpec, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
            loadError(new LoadEventInfo(dataSpec, j3, j4, j5), new MediaLoadData(i, i2, format, i3, obj, adjustMediaTime(j), adjustMediaTime(j2)), iOException, z);
        }

        public void loadStarted(DataSpec dataSpec, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3) {
            loadStarted(new LoadEventInfo(dataSpec, j3, 0L, 0L), new MediaLoadData(i, i2, format, i3, obj, adjustMediaTime(j), adjustMediaTime(j2)));
        }

        public void downstreamFormatChanged(MediaLoadData mediaLoadData) {
            Iterator<ListenerAndHandler> it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                postOrRun(next.handler, new Runnable() { // from class: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener.EventDispatcher.9
                    final /* synthetic */ MediaSourceEventListener val$listener;
                    final /* synthetic */ MediaLoadData val$mediaLoadData;

                    public AnonymousClass9(MediaSourceEventListener mediaSourceEventListener, MediaLoadData mediaLoadData2) {
                        mediaSourceEventListener = mediaSourceEventListener;
                        mediaLoadData = mediaLoadData2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                        EventDispatcher eventDispatcher = EventDispatcher.this;
                        mediaSourceEventListener.onDownstreamFormatChanged(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, mediaLoadData);
                    }
                });
            }
        }

        public void upstreamDiscarded(MediaLoadData mediaLoadData) {
            Iterator<ListenerAndHandler> it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                postOrRun(next.handler, new Runnable() { // from class: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener.EventDispatcher.8
                    final /* synthetic */ MediaSourceEventListener val$listener;
                    final /* synthetic */ MediaLoadData val$mediaLoadData;

                    public AnonymousClass8(MediaSourceEventListener mediaSourceEventListener, MediaLoadData mediaLoadData2) {
                        mediaSourceEventListener = mediaSourceEventListener;
                        mediaLoadData = mediaLoadData2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                        EventDispatcher eventDispatcher = EventDispatcher.this;
                        mediaSourceEventListener.onUpstreamDiscarded(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, mediaLoadData);
                    }
                });
            }
        }

        public void loadCanceled(LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            Iterator<ListenerAndHandler> it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                postOrRun(next.handler, new Runnable() { // from class: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener.EventDispatcher.5
                    final /* synthetic */ MediaSourceEventListener val$listener;
                    final /* synthetic */ LoadEventInfo val$loadEventInfo;
                    final /* synthetic */ MediaLoadData val$mediaLoadData;

                    public AnonymousClass5(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo2, MediaLoadData mediaLoadData2) {
                        mediaSourceEventListener = mediaSourceEventListener;
                        loadEventInfo = loadEventInfo2;
                        mediaLoadData = mediaLoadData2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                        EventDispatcher eventDispatcher = EventDispatcher.this;
                        mediaSourceEventListener.onLoadCanceled(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        public void loadCompleted(LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            Iterator<ListenerAndHandler> it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                postOrRun(next.handler, new Runnable() { // from class: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener.EventDispatcher.4
                    final /* synthetic */ MediaSourceEventListener val$listener;
                    final /* synthetic */ LoadEventInfo val$loadEventInfo;
                    final /* synthetic */ MediaLoadData val$mediaLoadData;

                    public AnonymousClass4(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo2, MediaLoadData mediaLoadData2) {
                        mediaSourceEventListener = mediaSourceEventListener;
                        loadEventInfo = loadEventInfo2;
                        mediaLoadData = mediaLoadData2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                        EventDispatcher eventDispatcher = EventDispatcher.this;
                        mediaSourceEventListener.onLoadCompleted(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        public void loadError(LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
            Iterator<ListenerAndHandler> it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                postOrRun(next.handler, new Runnable() { // from class: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener.EventDispatcher.6
                    final /* synthetic */ IOException val$error;
                    final /* synthetic */ MediaSourceEventListener val$listener;
                    final /* synthetic */ LoadEventInfo val$loadEventInfo;
                    final /* synthetic */ MediaLoadData val$mediaLoadData;
                    final /* synthetic */ boolean val$wasCanceled;

                    public AnonymousClass6(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo2, MediaLoadData mediaLoadData2, IOException iOException2, boolean z2) {
                        mediaSourceEventListener = mediaSourceEventListener;
                        loadEventInfo = loadEventInfo2;
                        mediaLoadData = mediaLoadData2;
                        iOException = iOException2;
                        z = z2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                        EventDispatcher eventDispatcher = EventDispatcher.this;
                        mediaSourceEventListener.onLoadError(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, loadEventInfo, mediaLoadData, iOException, z);
                    }
                });
            }
        }

        public void loadStarted(LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            Iterator<ListenerAndHandler> it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler next = it.next();
                postOrRun(next.handler, new Runnable() { // from class: com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener.EventDispatcher.3
                    final /* synthetic */ MediaSourceEventListener val$listener;
                    final /* synthetic */ LoadEventInfo val$loadEventInfo;
                    final /* synthetic */ MediaLoadData val$mediaLoadData;

                    public AnonymousClass3(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo2, MediaLoadData mediaLoadData2) {
                        mediaSourceEventListener = mediaSourceEventListener;
                        loadEventInfo = loadEventInfo2;
                        mediaLoadData = mediaLoadData2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MediaSourceEventListener mediaSourceEventListener = mediaSourceEventListener;
                        EventDispatcher eventDispatcher = EventDispatcher.this;
                        mediaSourceEventListener.onLoadStarted(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }
    }

    public static final class LoadEventInfo {
        public final long bytesLoaded;
        public final DataSpec dataSpec;
        public final long elapsedRealtimeMs;
        public final long loadDurationMs;

        public LoadEventInfo(DataSpec dataSpec, long j, long j2, long j3) {
            this.dataSpec = dataSpec;
            this.elapsedRealtimeMs = j;
            this.loadDurationMs = j2;
            this.bytesLoaded = j3;
        }
    }

    public static final class MediaLoadData {
        public final int dataType;
        public final long mediaEndTimeMs;
        public final long mediaStartTimeMs;

        @Nullable
        public final Format trackFormat;

        @Nullable
        public final Object trackSelectionData;
        public final int trackSelectionReason;
        public final int trackType;

        public MediaLoadData(int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2) {
            this.dataType = i;
            this.trackType = i2;
            this.trackFormat = format;
            this.trackSelectionReason = i3;
            this.trackSelectionData = obj;
            this.mediaStartTimeMs = j;
            this.mediaEndTimeMs = j2;
        }
    }

    void onDownstreamFormatChanged(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData);

    void onLoadCanceled(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    void onLoadCompleted(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    void onLoadError(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z);

    void onLoadStarted(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    void onMediaPeriodCreated(int i, MediaSource.MediaPeriodId mediaPeriodId);

    void onMediaPeriodReleased(int i, MediaSource.MediaPeriodId mediaPeriodId);

    void onReadingStarted(int i, MediaSource.MediaPeriodId mediaPeriodId);

    void onUpstreamDiscarded(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData);
}
