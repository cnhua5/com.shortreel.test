package com.thinkup.basead.exoplayer.o;

import android.net.NetworkInfo;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.m0.oo0;
import com.thinkup.basead.exoplayer.mo.on;
import com.thinkup.basead.exoplayer.no;
import com.thinkup.basead.exoplayer.onn;
import com.thinkup.basead.exoplayer.oom;
import java.io.IOException;

/* loaded from: classes7.dex */
public interface m {

    public static final class o {
        public final onn m;
        public final int n;
        public final long o;

        @Nullable
        public final o0n.o o0;
        public final long om;
        public final long on;
        public final long oo;

        public o(long j, onn onnVar, int i, @Nullable o0n.o oVar, long j2, long j3, long j4) {
            this.o = j;
            this.m = onnVar;
            this.n = i;
            this.o0 = oVar;
            this.oo = j2;
            this.om = j3;
            this.on = j4;
        }
    }

    void m();

    void m(o oVar);

    void m(o oVar, int i);

    void m(o oVar, int i, int i2);

    void m(o oVar, oo0.n nVar);

    void m(o oVar, boolean z);

    void m0(o oVar);

    void n();

    void n(o oVar);

    void n(o oVar, int i);

    void o();

    void o(o oVar);

    void o(o oVar, int i);

    void o(o oVar, int i, int i2);

    void o(o oVar, int i, long j, long j2);

    void o(o oVar, int i, no noVar);

    void o(o oVar, int i, String str);

    void o(o oVar, @Nullable NetworkInfo networkInfo);

    void o(o oVar, Surface surface);

    void o(o oVar, oo0.n nVar);

    void o(o oVar, on onVar);

    void o(o oVar, com.thinkup.basead.exoplayer.on.o oVar2);

    void o(o oVar, com.thinkup.basead.exoplayer.on onVar);

    void o(o oVar, oom oomVar);

    void o(o oVar, IOException iOException);

    void o(o oVar, Exception exc);

    void o(o oVar, boolean z);

    void o(o oVar, boolean z, int i);

    void o0();

    void o0(o oVar);

    void o0(o oVar, int i);

    void om(o oVar);

    void om(o oVar, int i);

    void on(o oVar);

    void on(o oVar, int i);

    void oo(o oVar);

    void oo(o oVar, int i);
}
