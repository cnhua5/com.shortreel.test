package com.thinkup.basead.exoplayer.m0;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.m0.oo0;
import com.thinkup.basead.exoplayer.mm.m0;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class onm extends com.thinkup.basead.exoplayer.m0.n {
    public static final int o = 3;
    private final com.thinkup.basead.exoplayer.mm.mn m;
    private final com.thinkup.basead.exoplayer.onn m0;
    private final m0.o n;
    private final com.thinkup.basead.exoplayer.no o0;
    private final int om;
    private final boolean on;
    private final long oo;

    public static final class m extends mn {
        private final int m;
        private final o o;

        public m(o oVar, int i) {
            this.o = (o) com.thinkup.basead.exoplayer.mn.o.o(oVar);
            this.m = i;
        }

        @Override // com.thinkup.basead.exoplayer.m0.mn, com.thinkup.basead.exoplayer.m0.oo0
        public final void o(int i, @Nullable o0n.o oVar, oo0.m mVar, oo0.n nVar, IOException iOException, boolean z) {
        }
    }

    @Deprecated
    public interface o {
        void o();
    }

    public /* synthetic */ onm(Uri uri, m0.o oVar, com.thinkup.basead.exoplayer.no noVar, long j, int i, boolean z, Object obj, byte b) {
        this(uri, oVar, noVar, j, i, z, obj);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final void m() {
    }

    @Override // com.thinkup.basead.exoplayer.m0.n
    public final void o() {
    }

    public static final class n {
        private int m = 3;
        private boolean n;
        private final m0.o o;
        private boolean o0;

        @Nullable
        private Object oo;

        private n(m0.o oVar) {
            this.o = (m0.o) com.thinkup.basead.exoplayer.mn.o.o(oVar);
        }

        private n o(Object obj) {
            com.thinkup.basead.exoplayer.mn.o.m(!this.o0);
            this.oo = obj;
            return this;
        }

        private n o(int i) {
            com.thinkup.basead.exoplayer.mn.o.m(!this.o0);
            this.m = i;
            return this;
        }

        private n o(boolean z) {
            com.thinkup.basead.exoplayer.mn.o.m(!this.o0);
            this.n = z;
            return this;
        }

        private onm o(Uri uri, com.thinkup.basead.exoplayer.no noVar, long j) {
            this.o0 = true;
            return new onm(uri, this.o, noVar, j, this.m, this.n, this.oo, (byte) 0);
        }

        @Deprecated
        private onm o(Uri uri, com.thinkup.basead.exoplayer.no noVar, long j, @Nullable Handler handler, @Nullable oo0 oo0Var) {
            this.o0 = true;
            onm onmVar = new onm(uri, this.o, noVar, j, this.m, this.n, this.oo, (byte) 0);
            if (handler != null && oo0Var != null) {
                onmVar.o(handler, oo0Var);
            }
            return onmVar;
        }
    }

    @Deprecated
    private onm(Uri uri, m0.o oVar, com.thinkup.basead.exoplayer.no noVar, long j) {
        this(uri, oVar, noVar, j, (byte) 0);
    }

    @Override // com.thinkup.basead.exoplayer.m0.n
    public final void o(com.thinkup.basead.exoplayer.m0 m0Var, boolean z) {
        o(this.m0, (Object) null);
    }

    @Deprecated
    private onm(Uri uri, m0.o oVar, com.thinkup.basead.exoplayer.no noVar, long j, byte b) {
        this(uri, oVar, noVar, j, 3, false, null);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final o0m o(o0n.o oVar, com.thinkup.basead.exoplayer.mm.m mVar) {
        com.thinkup.basead.exoplayer.mn.o.o(oVar.o == 0);
        return new ono(this.m, this.n, this.o0, this.oo, this.om, o(oVar), this.on);
    }

    @Deprecated
    private onm(Uri uri, m0.o oVar, com.thinkup.basead.exoplayer.no noVar, long j, int i, Handler handler, o oVar2, int i2, boolean z) {
        this(uri, oVar, noVar, j, i, z, null);
        if (handler == null || oVar2 == null) {
            return;
        }
        o(handler, new m(oVar2, i2));
    }

    private onm(Uri uri, m0.o oVar, com.thinkup.basead.exoplayer.no noVar, long j, int i, boolean z, @Nullable Object obj) {
        this.n = oVar;
        this.o0 = noVar;
        this.oo = j;
        this.om = i;
        this.on = z;
        this.m = new com.thinkup.basead.exoplayer.mm.mn(uri);
        this.m0 = new on0(j, true, false, obj);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final void o(o0m o0mVar) {
        ((ono) o0mVar).om();
    }
}
