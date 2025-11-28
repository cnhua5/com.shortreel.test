package com.thinkup.basead.exoplayer.m0;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* loaded from: classes7.dex */
public interface o0n {

    public interface m {
        void o(o0n o0nVar, com.thinkup.basead.exoplayer.onn onnVar, @Nullable Object obj);
    }

    public static final class o {
        public final int m;
        public final int n;
        public final int o;
        public final long o0;

        public o(int i) {
            this(i, -1L);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && o.class == obj.getClass()) {
                o oVar = (o) obj;
                if (this.o == oVar.o && this.m == oVar.m && this.n == oVar.n && this.o0 == oVar.o0) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return ((((((this.o + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31) + this.m) * 31) + this.n) * 31) + ((int) this.o0);
        }

        public final o o(int i) {
            return this.o == i ? this : new o(i, this.m, this.n, this.o0);
        }

        public o(int i, long j) {
            this(i, -1, -1, j);
        }

        public o(int i, int i2, int i3, long j) {
            this.o = i;
            this.m = i2;
            this.n = i3;
            this.o0 = j;
        }

        public final boolean o() {
            return this.m != -1;
        }
    }

    void m();

    o0m o(o oVar, com.thinkup.basead.exoplayer.mm.m mVar);

    void o(Handler handler, oo0 oo0Var);

    void o(o0m o0mVar);

    void o(m mVar);

    void o(oo0 oo0Var);

    void o(com.thinkup.basead.exoplayer.m0 m0Var, boolean z, m mVar);
}
