package androidx.media3.exoplayer.drm;

import android.net.Uri;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.common.util.concurrent.OoO0OOoO0O;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public final class OfflineLicenseHelper {
    private static final Format FORMAT_WITH_EMPTY_DRM_INIT_DATA = new Format.Builder().setDrmInitData(new DrmInitData(new DrmInitData.SchemeData[0])).build();
    private final ConditionVariable drmListenerConditionVariable;
    private final DefaultDrmSessionManager drmSessionManager;
    private final DrmSessionEventListener.EventDispatcher eventDispatcher;
    private final Handler handler;
    private final HandlerThread handlerThread;

    public OfflineLicenseHelper(DefaultDrmSessionManager defaultDrmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        this.drmSessionManager = defaultDrmSessionManager;
        this.eventDispatcher = eventDispatcher;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:OfflineLicenseHelper");
        this.handlerThread = handlerThread;
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper());
        this.drmListenerConditionVariable = new ConditionVariable();
        eventDispatcher.addEventListener(new Handler(handlerThread.getLooper()), new DrmSessionEventListener() { // from class: androidx.media3.exoplayer.drm.OfflineLicenseHelper.1
            @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
            public void onDrmKeysLoaded(int i, MediaSource.MediaPeriodId mediaPeriodId) {
                OfflineLicenseHelper.this.drmListenerConditionVariable.open();
            }

            @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
            public void onDrmKeysRemoved(int i, MediaSource.MediaPeriodId mediaPeriodId) {
                OfflineLicenseHelper.this.drmListenerConditionVariable.open();
            }

            @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
            public void onDrmKeysRestored(int i, MediaSource.MediaPeriodId mediaPeriodId) {
                OfflineLicenseHelper.this.drmListenerConditionVariable.open();
            }

            @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
            public void onDrmSessionManagerError(int i, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
                OfflineLicenseHelper.this.drmListenerConditionVariable.open();
            }
        });
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static /* synthetic */ void m5342O000oO000o(OfflineLicenseHelper offlineLicenseHelper, OoO0OOoO0O ooO0OOoO0O, DrmSession drmSession) {
        offlineLicenseHelper.getClass();
        try {
            ooO0OOoO0O.mo11260Ooo00Ooo00((Pair) Assertions.checkNotNull(WidevineUtil.getLicenseDurationRemainingSec(drmSession)));
        } finally {
            try {
            } finally {
            }
        }
    }

    private DrmSession acquireFirstSessionOnHandlerThread(final int i, final byte[] bArr, final Format format) throws DrmSession.DrmSessionException {
        Assertions.checkNotNull(format.drmInitData);
        final OoO0OOoO0O ooO0OOoO0OM11259Oooo0Oooo0 = OoO0OOoO0O.m11259Oooo0Oooo0();
        this.drmListenerConditionVariable.close();
        this.handler.post(new Runnable() { // from class: androidx.media3.exoplayer.drm.OOoOŽOOoOࣗŽ
            @Override // java.lang.Runnable
            public final void run() {
                OfflineLicenseHelper.m5343oOOoooOOoo(this.f6354oOOoooOOoo, i, bArr, ooO0OOoO0OM11259Oooo0Oooo0, format);
            }
        });
        try {
            final DrmSession drmSession = (DrmSession) ooO0OOoO0OM11259Oooo0Oooo0.get();
            this.drmListenerConditionVariable.block();
            final OoO0OOoO0O ooO0OOoO0OM11259Oooo0Oooo02 = OoO0OOoO0O.m11259Oooo0Oooo0();
            this.handler.post(new Runnable() { // from class: androidx.media3.exoplayer.drm.Oo00oƀOo00oરƀ
                @Override // java.lang.Runnable
                public final void run() {
                    OfflineLicenseHelper.m5345oOooOoOooO(this.f6357oOOoooOOoo, drmSession, ooO0OOoO0OM11259Oooo0Oooo02);
                }
            });
            try {
                if (ooO0OOoO0OM11259Oooo0Oooo02.get() == null) {
                    return drmSession;
                }
                throw ((DrmSession.DrmSessionException) ooO0OOoO0OM11259Oooo0Oooo02.get());
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        } catch (InterruptedException | ExecutionException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private byte[] acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread(int i, byte[] bArr, Format format) throws DrmSession.DrmSessionException {
        final DrmSession drmSessionAcquireFirstSessionOnHandlerThread = acquireFirstSessionOnHandlerThread(i, bArr, format);
        final OoO0OOoO0O ooO0OOoO0OM11259Oooo0Oooo0 = OoO0OOoO0O.m11259Oooo0Oooo0();
        this.handler.post(new Runnable() { // from class: androidx.media3.exoplayer.drm.Oo0OoƃOo0Oo෦ƃ
            @Override // java.lang.Runnable
            public final void run() {
                OfflineLicenseHelper.m5344oOoOoOoO(this.f6362oOOoooOOoo, ooO0OOoO0OM11259Oooo0Oooo0, drmSessionAcquireFirstSessionOnHandlerThread);
            }
        });
        try {
            try {
                return (byte[]) Assertions.checkNotNull((byte[]) ooO0OOoO0OM11259Oooo0Oooo0.get());
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        } finally {
            releaseManagerOnHandlerThread();
        }
    }

    public static OfflineLicenseHelper newWidevineInstance(MediaItem.DrmConfiguration drmConfiguration, DataSource.Factory factory, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        Assertions.checkArgument(drmConfiguration.scheme.equals(C.WIDEVINE_UUID));
        return newWidevineInstance(((Uri) Assertions.checkNotNull(drmConfiguration.licenseUri)).toString(), drmConfiguration.forceDefaultLicenseUri, drmConfiguration.licenseRequestHeaders, factory, null, eventDispatcher);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ void m5343oOOoooOOoo(OfflineLicenseHelper offlineLicenseHelper, int i, byte[] bArr, OoO0OOoO0O ooO0OOoO0O, Format format) {
        offlineLicenseHelper.getClass();
        try {
            offlineLicenseHelper.drmSessionManager.setPlayer((Looper) Assertions.checkNotNull(Looper.myLooper()), PlayerId.UNSET);
            offlineLicenseHelper.drmSessionManager.prepare();
            try {
                offlineLicenseHelper.drmSessionManager.setMode(i, bArr);
                ooO0OOoO0O.mo11260Ooo00Ooo00((DrmSession) Assertions.checkNotNull(offlineLicenseHelper.drmSessionManager.acquireSession(offlineLicenseHelper.eventDispatcher, format)));
            } finally {
            }
        } catch (Throwable th) {
            ooO0OOoO0O.mo11261Ooo0OOoo0O(th);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ void m5344oOoOoOoO(OfflineLicenseHelper offlineLicenseHelper, OoO0OOoO0O ooO0OOoO0O, DrmSession drmSession) {
        offlineLicenseHelper.getClass();
        try {
            ooO0OOoO0O.mo11260Ooo00Ooo00(drmSession.getOfflineLicenseKeySetId());
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m5345oOooOoOooO(OfflineLicenseHelper offlineLicenseHelper, DrmSession drmSession, OoO0OOoO0O ooO0OOoO0O) {
        offlineLicenseHelper.getClass();
        try {
            DrmSession.DrmSessionException error = drmSession.getError();
            if (drmSession.getState() == 1) {
                drmSession.release(offlineLicenseHelper.eventDispatcher);
                offlineLicenseHelper.drmSessionManager.release();
            }
            ooO0OOoO0O.mo11260Ooo00Ooo00(error);
        } catch (Throwable th) {
            ooO0OOoO0O.mo11261Ooo0OOoo0O(th);
            drmSession.release(offlineLicenseHelper.eventDispatcher);
            offlineLicenseHelper.drmSessionManager.release();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ void m5346oOooooOooo(OfflineLicenseHelper offlineLicenseHelper, OoO0OOoO0O ooO0OOoO0O) {
        offlineLicenseHelper.getClass();
        try {
            offlineLicenseHelper.drmSessionManager.release();
            ooO0OOoO0O.mo11260Ooo00Ooo00(null);
        } catch (Throwable th) {
            ooO0OOoO0O.mo11261Ooo0OOoo0O(th);
        }
    }

    private void releaseManagerOnHandlerThread() {
        final OoO0OOoO0O ooO0OOoO0OM11259Oooo0Oooo0 = OoO0OOoO0O.m11259Oooo0Oooo0();
        this.handler.post(new Runnable() { // from class: androidx.media3.exoplayer.drm.Oo0OOƂOo0OOஐƂ
            @Override // java.lang.Runnable
            public final void run() {
                OfflineLicenseHelper.m5346oOooooOooo(this.f6359oOOoooOOoo, ooO0OOoO0OM11259Oooo0Oooo0);
            }
        });
        try {
            ooO0OOoO0OM11259Oooo0Oooo0.get();
        } catch (InterruptedException | ExecutionException e) {
            throw new IllegalStateException(e);
        }
    }

    public synchronized byte[] downloadLicense(Format format) throws DrmSession.DrmSessionException {
        Assertions.checkArgument(format.drmInitData != null);
        return acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread(2, null, format);
    }

    public synchronized Pair<Long, Long> getLicenseDurationRemainingSec(byte[] bArr) throws DrmSession.DrmSessionException {
        final OoO0OOoO0O ooO0OOoO0OM11259Oooo0Oooo0;
        Assertions.checkNotNull(bArr);
        try {
            final DrmSession drmSessionAcquireFirstSessionOnHandlerThread = acquireFirstSessionOnHandlerThread(1, bArr, FORMAT_WITH_EMPTY_DRM_INIT_DATA);
            ooO0OOoO0OM11259Oooo0Oooo0 = OoO0OOoO0O.m11259Oooo0Oooo0();
            this.handler.post(new Runnable() { // from class: androidx.media3.exoplayer.drm.OOo0ŻOOo0૭Ż
                @Override // java.lang.Runnable
                public final void run() {
                    OfflineLicenseHelper.m5342O000oO000o(this.f6349oOOoooOOoo, ooO0OOoO0OM11259Oooo0Oooo0, drmSessionAcquireFirstSessionOnHandlerThread);
                }
            });
            try {
                try {
                } catch (InterruptedException | ExecutionException e) {
                    throw new IllegalStateException(e);
                }
            } finally {
                releaseManagerOnHandlerThread();
            }
        } catch (DrmSession.DrmSessionException e2) {
            if (e2.getCause() instanceof KeysExpiredException) {
                return Pair.create(0L, 0L);
            }
            throw e2;
        }
        return (Pair) ooO0OOoO0OM11259Oooo0Oooo0.get();
    }

    public void release() {
        this.handlerThread.quit();
    }

    public synchronized void releaseLicense(byte[] bArr) throws DrmSession.DrmSessionException {
        Assertions.checkNotNull(bArr);
        acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread(3, bArr, FORMAT_WITH_EMPTY_DRM_INIT_DATA);
    }

    public synchronized byte[] renewLicense(byte[] bArr) throws DrmSession.DrmSessionException {
        Assertions.checkNotNull(bArr);
        return acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread(2, bArr, FORMAT_WITH_EMPTY_DRM_INIT_DATA);
    }

    public static OfflineLicenseHelper newWidevineInstance(String str, DataSource.Factory factory, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        return newWidevineInstance(str, false, factory, eventDispatcher);
    }

    public static OfflineLicenseHelper newWidevineInstance(String str, boolean z, DataSource.Factory factory, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        return newWidevineInstance(str, z, factory, null, eventDispatcher);
    }

    public static OfflineLicenseHelper newWidevineInstance(String str, boolean z, DataSource.Factory factory, Map<String, String> map, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        return newWidevineInstance(str, z, null, factory, map, eventDispatcher);
    }

    private static OfflineLicenseHelper newWidevineInstance(String str, boolean z, Map<String, String> map, DataSource.Factory factory, Map<String, String> map2, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        HttpMediaDrmCallback httpMediaDrmCallback = new HttpMediaDrmCallback(str, z, factory);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpMediaDrmCallback.setKeyRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        return new OfflineLicenseHelper(new DefaultDrmSessionManager.Builder().setKeyRequestParameters(map2).build(httpMediaDrmCallback), eventDispatcher);
    }
}
