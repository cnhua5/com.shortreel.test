package com.thinkup.basead.exoplayer;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.om0;
import com.thinkup.basead.exoplayer.oon;

/* loaded from: classes7.dex */
public interface m0 extends oon {

    @Deprecated
    public static final int m = 2;

    @Deprecated
    public static final int n = 3;

    @Deprecated
    public static final int o = 1;

    @Deprecated
    public static final int o0 = 4;

    @Deprecated
    public static final int om = 1;

    @Deprecated
    public static final int on = 2;

    @Deprecated
    public static final int oo = 0;

    @Deprecated
    public interface m extends om0.m {
    }

    @Deprecated
    public static final class n {
        public final int m;
        public final Object n;
        public final om0.m o;

        @Deprecated
        private n(om0.m mVar, int i, Object obj) {
            this.o = mVar;
            this.m = i;
            this.n = obj;
        }
    }

    @Deprecated
    public interface o extends oon.n {
    }

    @Deprecated
    void m(n... nVarArr);

    Looper o();

    om0 o(om0.m mVar);

    void o(com.thinkup.basead.exoplayer.m0.o0n o0nVar);

    void o(com.thinkup.basead.exoplayer.m0.o0n o0nVar, boolean z, boolean z2);

    void o(@Nullable ono onoVar);

    @Deprecated
    void o(n... nVarArr);
}
