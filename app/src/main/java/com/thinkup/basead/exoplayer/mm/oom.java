package com.thinkup.basead.exoplayer.mm;

import android.net.Uri;
import com.thinkup.basead.exoplayer.mm.oo0;
import com.thinkup.basead.exoplayer.mn.m00;
import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class oom<T> implements oo0.n {
    public final int m;
    private final m0 n;
    public final mn o;
    private final o<? extends T> o0;
    private volatile long om;
    private volatile T oo;

    public interface o<T> {
        T o();
    }

    private oom(m0 m0Var, Uri uri, o<? extends T> oVar) {
        this(m0Var, new mn(uri, 3), oVar);
    }

    private T n() {
        return this.oo;
    }

    private long o0() {
        return this.om;
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.n
    public final void m() throws IOException {
        mm mmVar = new mm(this.n, this.o);
        try {
            mmVar.m();
            o<? extends T> oVar = this.o0;
            this.n.o();
            this.oo = oVar.o();
        } finally {
            this.om = mmVar.o();
            m00.o((Closeable) mmVar);
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.n
    public final void o() {
    }

    private oom(m0 m0Var, mn mnVar, o<? extends T> oVar) {
        this.n = m0Var;
        this.o = mnVar;
        this.m = 0;
        this.o0 = oVar;
    }

    private static <T> T o(m0 m0Var, o<? extends T> oVar, Uri uri) throws IOException {
        oom oomVar = new oom(m0Var, uri, oVar);
        oomVar.m();
        return oomVar.oo;
    }
}
