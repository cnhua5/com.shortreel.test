package androidx.camera.core.imagecapture;

import androidx.camera.core.impl.CaptureConfig;
import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.List;

/* loaded from: classes.dex */
public interface ImageCaptureControl {
    void lockFlashMode();

    Oo00oOo00o submitStillCaptureRequests(List<CaptureConfig> list);

    void unlockFlashMode();
}
