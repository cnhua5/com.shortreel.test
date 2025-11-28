package com.thinkup.basead.exoplayer.m0;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.nm;
import com.thinkup.basead.exoplayer.m0.o.n;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.m0.oo0;
import com.thinkup.basead.exoplayer.mm.m0;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class nn extends com.thinkup.basead.exoplayer.m0.n implements nm.n {
    public static final int m = 6;
    public static final int n = -1;
    public static final int o = 3;
    public static final int o0 = 1048576;
    private final int m0;
    private final int mm;

    @Nullable
    private final Object mn;
    private final String mo;
    private long n0;
    private boolean no;
    private final m0.o om;
    private final com.thinkup.basead.exoplayer.oo.m0 on;
    private final Uri oo;

    public static final class m extends mn {
        private final o o;

        public m(o oVar) {
            this.o = (o) com.thinkup.basead.exoplayer.mn.o.o(oVar);
        }

        @Override // com.thinkup.basead.exoplayer.m0.mn, com.thinkup.basead.exoplayer.m0.oo0
        public final void o(int i, @Nullable o0n.o oVar, oo0.m mVar, oo0.n nVar, IOException iOException, boolean z) {
        }
    }

    public static final class n implements n.oo {

        @Nullable
        private com.thinkup.basead.exoplayer.oo.m0 m;

        @Nullable
        private String n;
        private final m0.o o;

        @Nullable
        private Object o0;
        private boolean on;
        private int oo = -1;
        private int om = 1048576;

        public n(m0.o oVar) {
            this.o = oVar;
        }

        private n o(com.thinkup.basead.exoplayer.oo.m0 m0Var) {
            com.thinkup.basead.exoplayer.mn.o.m(!this.on);
            this.m = m0Var;
            return this;
        }

        private n m(int i) {
            com.thinkup.basead.exoplayer.mn.o.m(!this.on);
            this.om = i;
            return this;
        }

        private n o(String str) {
            com.thinkup.basead.exoplayer.mn.o.m(!this.on);
            this.n = str;
            return this;
        }

        private n o(Object obj) {
            com.thinkup.basead.exoplayer.mn.o.m(!this.on);
            this.o0 = obj;
            return this;
        }

        private n o(int i) {
            com.thinkup.basead.exoplayer.mn.o.m(!this.on);
            this.oo = i;
            return this;
        }

        @Override // com.thinkup.basead.exoplayer.m0.o.n.oo
        /* renamed from: o */
        public final nn m(Uri uri) {
            this.on = true;
            if (this.m == null) {
                this.m = new com.thinkup.basead.exoplayer.oo.n();
            }
            return new nn(uri, this.o, this.m, this.oo, this.n, this.om, this.o0, (byte) 0);
        }

        @Deprecated
        private nn o(Uri uri, @Nullable Handler handler, @Nullable oo0 oo0Var) {
            nn nnVarM = m(uri);
            if (handler != null && oo0Var != null) {
                nnVarM.o(handler, oo0Var);
            }
            return nnVarM;
        }

        @Override // com.thinkup.basead.exoplayer.m0.o.n.oo
        public final int[] o() {
            return new int[]{3};
        }
    }

    @Deprecated
    public interface o {
        void o();
    }

    public /* synthetic */ nn(Uri uri, m0.o oVar, com.thinkup.basead.exoplayer.oo.m0 m0Var, int i, String str, int i2, Object obj, byte b) {
        this(uri, oVar, m0Var, i, str, i2, obj);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final void m() {
    }

    @Override // com.thinkup.basead.exoplayer.m0.n
    public final void o() {
    }

    @Deprecated
    private nn(Uri uri, m0.o oVar, com.thinkup.basead.exoplayer.oo.m0 m0Var, Handler handler, o oVar2) {
        this(uri, oVar, m0Var, handler, oVar2, null);
    }

    private void m(long j, boolean z) {
        this.n0 = j;
        this.no = z;
        o(new on0(this.n0, this.no, false, this.mn), (Object) null);
    }

    @Override // com.thinkup.basead.exoplayer.m0.n
    public final void o(com.thinkup.basead.exoplayer.m0 m0Var, boolean z) {
        m(this.n0, false);
    }

    @Deprecated
    private nn(Uri uri, m0.o oVar, com.thinkup.basead.exoplayer.oo.m0 m0Var, Handler handler, o oVar2, String str) {
        this(uri, oVar, m0Var, handler, oVar2, str, (byte) 0);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final o0m o(o0n.o oVar, com.thinkup.basead.exoplayer.mm.m mVar) {
        com.thinkup.basead.exoplayer.mn.o.o(oVar.o == 0);
        return new nm(this.oo, this.om.o(), this.on.o(), this.m0, o(oVar), this, mVar, this.mo, this.mm);
    }

    @Deprecated
    private nn(Uri uri, m0.o oVar, com.thinkup.basead.exoplayer.oo.m0 m0Var, Handler handler, o oVar2, String str, byte b) {
        this(uri, oVar, m0Var, -1, str, 1048576, (Object) null);
        if (oVar2 == null || handler == null) {
            return;
        }
        o(handler, new m(oVar2));
    }

    private nn(Uri uri, m0.o oVar, com.thinkup.basead.exoplayer.oo.m0 m0Var, int i, @Nullable String str, int i2, @Nullable Object obj) {
        this.oo = uri;
        this.om = oVar;
        this.on = m0Var;
        this.m0 = i;
        this.mo = str;
        this.mm = i2;
        this.n0 = -9223372036854775807L;
        this.mn = obj;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final void o(o0m o0mVar) {
        ((nm) o0mVar).om();
    }

    @Override // com.thinkup.basead.exoplayer.m0.nm.n
    public final void o(long j, boolean z) {
        if (j == -9223372036854775807L) {
            j = this.n0;
        }
        if (this.n0 == j && this.no == z) {
            return;
        }
        m(j, z);
    }
}
