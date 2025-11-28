package com.thinkup.basead.exoplayer;

import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public final class ono {
    public static final ono m;
    public static final ono n;
    public static final ono o;
    public static final ono o0;
    public static final ono oo;
    public final long om;
    public final long on;

    static {
        ono onoVar = new ono(0L, 0L);
        o = onoVar;
        m = new ono(Long.MAX_VALUE, Long.MAX_VALUE);
        n = new ono(Long.MAX_VALUE, 0L);
        o0 = new ono(0L, Long.MAX_VALUE);
        oo = onoVar;
    }

    public ono(long j, long j2) {
        com.thinkup.basead.exoplayer.mn.o.o(j >= 0);
        com.thinkup.basead.exoplayer.mn.o.o(j2 >= 0);
        this.om = j;
        this.on = j2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ono.class == obj.getClass()) {
            ono onoVar = (ono) obj;
            if (this.om == onoVar.om && this.on == onoVar.on) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.om) * 31) + ((int) this.on);
    }
}
