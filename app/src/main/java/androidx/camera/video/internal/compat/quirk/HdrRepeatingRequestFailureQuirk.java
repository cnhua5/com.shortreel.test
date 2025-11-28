package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.Quirk;
import com.adjust.sdk.Constants;

/* loaded from: classes.dex */
public class HdrRepeatingRequestFailureQuirk implements Quirk {
    private static boolean isSamsungS25Ultra() {
        return Constants.REFERRER_API_SAMSUNG.equalsIgnoreCase(Build.BRAND) && "pa3q".equalsIgnoreCase(Build.DEVICE);
    }

    public static boolean load() {
        return isSamsungS25Ultra();
    }

    public boolean workaroundBySurfaceProcessing(DynamicRange dynamicRange) {
        return isSamsungS25Ultra() && (dynamicRange != DynamicRange.SDR);
    }
}
