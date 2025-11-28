package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraManager;
import android.util.Log;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.CameraManagerCompat;
import androidx.camera.core.CameraIdentifier;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.AbstractCameraPresenceSource;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/camera/camera2/internal/Camera2PresenceSource;", "Landroidx/camera/core/impl/AbstractCameraPresenceSource;", "Landroidx/camera/camera2/internal/compat/CameraManagerCompat;", "cameraManager", "Ljava/util/concurrent/Executor;", "systemCallbackExecutor", "<init>", "(Landroidx/camera/camera2/internal/compat/CameraManagerCompat;Ljava/util/concurrent/Executor;)V", "Lcom/google/common/util/concurrent/Oo00oƀOo00oરƀ;", "", "fetchDataAndForget", "(Lcom/google/common/util/concurrent/Oo00oƀOo00oરƀ;)V", "startMonitoring", "()V", "stopMonitoring", "", "Landroidx/camera/core/CameraIdentifier;", "fetchData", "()Lcom/google/common/util/concurrent/Oo00oƀOo00oરƀ;", "Landroidx/camera/camera2/internal/compat/CameraManagerCompat;", "Ljava/util/concurrent/Executor;", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", "systemAvailabilityCallback", "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;", "Companion", "camera-camera2_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Camera2PresenceSource extends AbstractCameraPresenceSource {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "Camera2PresenceSrc";
    private final CameraManagerCompat cameraManager;
    private CameraManager.AvailabilityCallback systemAvailabilityCallback;
    private final Executor systemCallbackExecutor;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/internal/Camera2PresenceSource$Companion;", "", "<init>", "()V", "TAG", "", "camera-camera2_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public Camera2PresenceSource(CameraManagerCompat cameraManager, Executor systemCallbackExecutor) {
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(systemCallbackExecutor, "systemCallbackExecutor");
        this.cameraManager = cameraManager;
        this.systemCallbackExecutor = systemCallbackExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object fetchData$lambda$3(final Camera2PresenceSource camera2PresenceSource, final CallbackToFutureAdapter.Completer completer) {
        Intrinsics.checkNotNullParameter(completer, "completer");
        camera2PresenceSource.systemCallbackExecutor.execute(new Runnable() { // from class: androidx.camera.camera2.internal.ooO00ǒooO00Οǒ
            @Override // java.lang.Runnable
            public final void run() {
                Camera2PresenceSource.fetchData$lambda$3$lambda$2(this.f5129oOOoooOOoo, completer);
            }
        });
        return "FetchData for CameraAvailability";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchData$lambda$3$lambda$2(Camera2PresenceSource camera2PresenceSource, CallbackToFutureAdapter.Completer completer) {
        try {
            String[] cameraIdList = camera2PresenceSource.cameraManager.getCameraIdList();
            Intrinsics.checkNotNullExpressionValue(cameraIdList, "getCameraIdList(...)");
            ArrayList arrayList = new ArrayList(cameraIdList.length);
            for (String str : cameraIdList) {
                CameraIdentifier.Companion companion = CameraIdentifier.INSTANCE;
                Intrinsics.checkNotNull(str);
                arrayList.add(CameraIdentifier.Companion.create$default(companion, str, null, null, 6, null));
            }
            Log.d(TAG, "[FetchData] Refreshed camera list: " + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
            camera2PresenceSource.updateData(arrayList);
            completer.set(arrayList);
        } catch (CameraAccessExceptionCompat e) {
            Log.e(TAG, "[FetchData] Failed to get camera list for refresh.", e);
            CameraUnavailableException cameraUnavailableExceptionCreateFrom = CameraUnavailableExceptionHelper.createFrom(e);
            Intrinsics.checkNotNullExpressionValue(cameraUnavailableExceptionCreateFrom, "createFrom(...)");
            camera2PresenceSource.updateError(cameraUnavailableExceptionCreateFrom);
            completer.setException(cameraUnavailableExceptionCreateFrom);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchDataAndForget(Oo00oOo00o oo00oOo00o) {
        Futures.transformAsyncOnCompletion(oo00oOo00o);
    }

    @Override // androidx.camera.core.impl.AbstractCameraPresenceSource, androidx.camera.core.impl.Observable
    public Oo00oOo00o fetchData() {
        Oo00oOo00o future = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.camera2.internal.oO0OoǓoO0Oo̯Ǔ
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return Camera2PresenceSource.fetchData$lambda$3(this.f5072oOooOoOooO, completer);
            }
        });
        Intrinsics.checkNotNullExpressionValue(future, "getFuture(...)");
        return future;
    }

    @Override // androidx.camera.core.impl.AbstractCameraPresenceSource
    public void startMonitoring() {
        if (this.systemAvailabilityCallback != null) {
            Log.w(TAG, "Monitoring already started. Unregistering existing callback.");
            stopMonitoring();
        }
        Log.i(TAG, "Starting system availability monitoring.");
        CameraManager.AvailabilityCallback availabilityCallback = new CameraManager.AvailabilityCallback() { // from class: androidx.camera.camera2.internal.Camera2PresenceSource.startMonitoring.1
            @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
            public void onCameraAccessPrioritiesChanged() {
                Log.d(Camera2PresenceSource.TAG, "System onCameraAccessPrioritiesChanged.");
                Camera2PresenceSource camera2PresenceSource = Camera2PresenceSource.this;
                camera2PresenceSource.fetchDataAndForget(camera2PresenceSource.fetchData());
            }

            @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
            public void onCameraAvailable(String cameraId) {
                Intrinsics.checkNotNullParameter(cameraId, "cameraId");
                Log.d(Camera2PresenceSource.TAG, "System onCameraAvailable: " + cameraId);
                Camera2PresenceSource camera2PresenceSource = Camera2PresenceSource.this;
                camera2PresenceSource.fetchDataAndForget(camera2PresenceSource.fetchData());
            }

            @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
            public void onCameraUnavailable(String cameraId) {
                Intrinsics.checkNotNullParameter(cameraId, "cameraId");
                Log.d(Camera2PresenceSource.TAG, "System onCameraUnavailable: " + cameraId);
                Camera2PresenceSource camera2PresenceSource = Camera2PresenceSource.this;
                camera2PresenceSource.fetchDataAndForget(camera2PresenceSource.fetchData());
            }
        };
        this.systemAvailabilityCallback = availabilityCallback;
        CameraManagerCompat cameraManagerCompat = this.cameraManager;
        Executor executor = this.systemCallbackExecutor;
        Intrinsics.checkNotNull(availabilityCallback);
        cameraManagerCompat.registerAvailabilityCallback(executor, availabilityCallback);
        fetchDataAndForget(fetchData());
    }

    @Override // androidx.camera.core.impl.AbstractCameraPresenceSource
    public void stopMonitoring() {
        Log.i(TAG, "Stopping system availability monitoring.");
        CameraManager.AvailabilityCallback availabilityCallback = this.systemAvailabilityCallback;
        if (availabilityCallback != null) {
            try {
                try {
                    this.cameraManager.unregisterAvailabilityCallback(availabilityCallback);
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e) {
                    Log.w(TAG, "Failed to unregister system availability callback.", e);
                }
            } finally {
                this.systemAvailabilityCallback = null;
            }
        }
    }
}
