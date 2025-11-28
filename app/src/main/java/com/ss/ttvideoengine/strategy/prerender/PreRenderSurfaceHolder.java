package com.ss.ttvideoengine.strategy.prerender;

import android.view.Surface;
import androidx.annotation.WorkerThread;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.strategy.source.StrategySource;

/* loaded from: classes7.dex */
public interface PreRenderSurfaceHolder {

    public interface SurfaceListener {
        default void onSurfaceAvailable(Surface surface, int i, int i2) {
        }

        default void onSurfaceDestroyed(Surface surface) {
        }
    }

    @WorkerThread
    void bindVideoEngine(StrategySource strategySource, TTVideoEngine tTVideoEngine);

    @WorkerThread
    Surface getSurface();

    @WorkerThread
    void setSurfaceListener(SurfaceListener surfaceListener);
}
