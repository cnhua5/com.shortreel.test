package androidx.media3.common;

import android.view.SurfaceView;

/* loaded from: classes.dex */
public interface DebugViewProvider {
    public static final DebugViewProvider NONE = new DebugViewProvider() { // from class: androidx.media3.common.oOooOęoOooOၑę
        @Override // androidx.media3.common.DebugViewProvider
        public final SurfaceView getDebugPreviewSurfaceView(int i, int i2) {
            return DebugViewProvider.m4989oOooOoOooO(i, i2);
        }
    };

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    static /* synthetic */ SurfaceView m4989oOooOoOooO(int i, int i2) {
        return null;
    }

    SurfaceView getDebugPreviewSurfaceView(int i, int i2);
}
