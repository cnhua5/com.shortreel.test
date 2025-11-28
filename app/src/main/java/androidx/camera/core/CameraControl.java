package androidx.camera.core;

import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.Oo00oOo00o;

/* loaded from: classes.dex */
public interface CameraControl {

    public static final class OperationCanceledException extends Exception {
        public OperationCanceledException(String str) {
            super(str);
        }

        public OperationCanceledException(String str, Throwable th) {
            super(str, th);
        }
    }

    Oo00oOo00o cancelFocusAndMetering();

    default Oo00oOo00o enableLowLightBoostAsync(boolean z) {
        return Futures.immediateFailedFuture(new OperationCanceledException("Not supported!"));
    }

    Oo00oOo00o enableTorch(boolean z);

    Oo00oOo00o setExposureCompensationIndex(int i);

    Oo00oOo00o setLinearZoom(float f);

    default Oo00oOo00o setTorchStrengthLevel(int i) {
        return Futures.immediateFailedFuture(new UnsupportedOperationException("Setting torch strength is not supported on the device."));
    }

    Oo00oOo00o setZoomRatio(float f);

    Oo00oOo00o startFocusAndMetering(FocusMeteringAction focusMeteringAction);
}
