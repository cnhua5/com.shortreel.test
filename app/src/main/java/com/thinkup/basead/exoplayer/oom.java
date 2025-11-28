package com.thinkup.basead.exoplayer;

import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* loaded from: classes7.dex */
public final class oom {
    public static final oom o = new oom(1.0f);
    public final float m;
    public final float n;
    public final boolean o0;
    private final int oo;

    public oom(float f) {
        this(f, 1.0f, false);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oom.class == obj.getClass()) {
            oom oomVar = (oom) obj;
            if (this.m == oomVar.m && this.n == oomVar.n && this.o0 == oomVar.o0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Float.floatToRawIntBits(this.m) + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31) + Float.floatToRawIntBits(this.n)) * 31) + (this.o0 ? 1 : 0);
    }

    public final long o(long j) {
        return j * this.oo;
    }

    public oom(float f, float f2) {
        this(f, f2, false);
    }

    public oom(float f, float f2, boolean z) {
        com.thinkup.basead.exoplayer.mn.o.o(f > 0.0f);
        com.thinkup.basead.exoplayer.mn.o.o(f2 > 0.0f);
        this.m = f;
        this.n = f2;
        this.o0 = z;
        this.oo = Math.round(f * 1000.0f);
    }
}
