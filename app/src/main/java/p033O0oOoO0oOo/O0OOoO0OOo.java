package p033O0oOoO0oOo;

import android.os.Build;
import androidx.core.graphics.BlendModeCompat;

/* renamed from: O0oOoųO0oOoৈų.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes3.dex */
public enum O0OOoO0OOo {
    NORMAL,
    MULTIPLY,
    SCREEN,
    OVERLAY,
    DARKEN,
    LIGHTEN,
    COLOR_DODGE,
    COLOR_BURN,
    HARD_LIGHT,
    SOFT_LIGHT,
    DIFFERENCE,
    EXCLUSION,
    HUE,
    SATURATION,
    COLOR,
    LUMINOSITY,
    ADD,
    HARD_MIX;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public BlendModeCompat m600oOooooOooo() {
        int iOrdinal = ordinal();
        if (iOrdinal == 1) {
            return Build.VERSION.SDK_INT >= 29 ? BlendModeCompat.MULTIPLY : BlendModeCompat.MODULATE;
        }
        if (iOrdinal == 2) {
            return BlendModeCompat.SCREEN;
        }
        if (iOrdinal == 3) {
            return BlendModeCompat.OVERLAY;
        }
        if (iOrdinal == 4) {
            return BlendModeCompat.DARKEN;
        }
        if (iOrdinal == 5) {
            return BlendModeCompat.LIGHTEN;
        }
        if (iOrdinal != 16) {
            return null;
        }
        return BlendModeCompat.PLUS;
    }
}
