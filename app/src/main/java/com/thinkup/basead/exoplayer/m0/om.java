package com.thinkup.basead.exoplayer.m0;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.m0.oo0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes7.dex */
public abstract class om<T> extends n {
    private com.thinkup.basead.exoplayer.m0 m;
    private Handler n;
    private final HashMap<T, m> o = new HashMap<>();

    /* renamed from: com.thinkup.basead.exoplayer.m0.om$1 */
    public class AnonymousClass1 implements o0n.m {
        final /* synthetic */ Object o;

        public AnonymousClass1(Object obj) {
            obj = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.thinkup.basead.exoplayer.m0.o0n.m
        public final void o(o0n o0nVar, com.thinkup.basead.exoplayer.onn onnVar, @Nullable Object obj) {
            om.this.o(obj, o0nVar, onnVar, obj);
        }
    }

    public static final class m {
        public final o0n.m m;
        public final oo0 n;
        public final o0n o;

        public m(o0n o0nVar, o0n.m mVar, oo0 oo0Var) {
            this.o = o0nVar;
            this.m = mVar;
            this.n = oo0Var;
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    @CallSuper
    public void m() {
        Iterator<m> it = this.o.values().iterator();
        while (it.hasNext()) {
            it.next().o.m();
        }
    }

    public int o(@Nullable T t, int i) {
        return i;
    }

    public abstract void o(@Nullable T t, o0n o0nVar, com.thinkup.basead.exoplayer.onn onnVar, @Nullable Object obj);

    public final class o implements oo0 {

        @Nullable
        private final T m;
        private oo0.o n;

        public o(@Nullable T t) {
            this.n = om.this.o((o0n.o) null);
            this.m = t;
        }

        private boolean o0(int i, @Nullable o0n.o oVar) {
            o0n.o oVarO;
            if (oVar != null) {
                oVarO = om.this.o((om) this.m, oVar);
                if (oVarO == null) {
                    return false;
                }
            } else {
                oVarO = null;
            }
            int iO = om.this.o((om) this.m, i);
            oo0.o oVar2 = this.n;
            if (oVar2.o == iO && com.thinkup.basead.exoplayer.mn.m00.o(oVar2.m, oVarO)) {
                return true;
            }
            this.n = om.this.o(iO, oVarO);
            return true;
        }

        @Override // com.thinkup.basead.exoplayer.m0.oo0
        public final void m(int i, o0n.o oVar) {
            if (o0(i, oVar)) {
                this.n.m();
            }
        }

        @Override // com.thinkup.basead.exoplayer.m0.oo0
        public final void n(int i, @Nullable o0n.o oVar, oo0.m mVar, oo0.n nVar) {
            if (o0(i, oVar)) {
                this.n.n(mVar, o(nVar));
            }
        }

        @Override // com.thinkup.basead.exoplayer.m0.oo0
        public final void o(int i, o0n.o oVar) {
            if (o0(i, oVar)) {
                this.n.o();
            }
        }

        @Override // com.thinkup.basead.exoplayer.m0.oo0
        public final void m(int i, @Nullable o0n.o oVar, oo0.m mVar, oo0.n nVar) {
            if (o0(i, oVar)) {
                this.n.m(mVar, o(nVar));
            }
        }

        @Override // com.thinkup.basead.exoplayer.m0.oo0
        public final void n(int i, o0n.o oVar) {
            if (o0(i, oVar)) {
                this.n.n();
            }
        }

        @Override // com.thinkup.basead.exoplayer.m0.oo0
        public final void o(int i, @Nullable o0n.o oVar, oo0.m mVar, oo0.n nVar) {
            if (o0(i, oVar)) {
                this.n.o(mVar, o(nVar));
            }
        }

        @Override // com.thinkup.basead.exoplayer.m0.oo0
        public final void m(int i, @Nullable o0n.o oVar, oo0.n nVar) {
            if (o0(i, oVar)) {
                this.n.m(o(nVar));
            }
        }

        @Override // com.thinkup.basead.exoplayer.m0.oo0
        public final void o(int i, @Nullable o0n.o oVar, oo0.m mVar, oo0.n nVar, IOException iOException, boolean z) {
            if (o0(i, oVar)) {
                this.n.o(mVar, o(nVar), iOException, z);
            }
        }

        @Override // com.thinkup.basead.exoplayer.m0.oo0
        public final void o(int i, @Nullable o0n.o oVar, oo0.n nVar) {
            if (o0(i, oVar)) {
                this.n.o(o(nVar));
            }
        }

        private oo0.n o(oo0.n nVar) {
            long jO = om.this.o(nVar.om);
            long jO2 = om.this.o(nVar.on);
            return (jO == nVar.om && jO2 == nVar.on) ? nVar : new oo0.n(nVar.o, nVar.m, nVar.n, nVar.o0, nVar.oo, jO, jO2);
        }
    }

    public long o(long j) {
        return j;
    }

    @Nullable
    public o0n.o o(@Nullable T t, o0n.o oVar) {
        return oVar;
    }

    @Override // com.thinkup.basead.exoplayer.m0.n
    @CallSuper
    public void o(com.thinkup.basead.exoplayer.m0 m0Var, boolean z) {
        this.m = m0Var;
        this.n = new Handler();
    }

    @Override // com.thinkup.basead.exoplayer.m0.n
    @CallSuper
    public void o() {
        for (m mVar : this.o.values()) {
            mVar.o.o(mVar.m);
            mVar.o.o(mVar.n);
        }
        this.o.clear();
        this.m = null;
    }

    public final void o(@Nullable T t, o0n o0nVar) {
        com.thinkup.basead.exoplayer.mn.o.o(!this.o.containsKey(t));
        AnonymousClass1 anonymousClass1 = new o0n.m() { // from class: com.thinkup.basead.exoplayer.m0.om.1
            final /* synthetic */ Object o;

            public AnonymousClass1(Object t2) {
                obj = t2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.thinkup.basead.exoplayer.m0.o0n.m
            public final void o(o0n o0nVar2, com.thinkup.basead.exoplayer.onn onnVar, @Nullable Object obj) {
                om.this.o(obj, o0nVar2, onnVar, obj);
            }
        };
        o oVar = new o(t2);
        this.o.put(t2, new m(o0nVar, anonymousClass1, oVar));
        o0nVar.o(this.n, oVar);
        o0nVar.o(this.m, false, anonymousClass1);
    }

    public final void o(@Nullable T t) {
        m mVarRemove = this.o.remove(t);
        mVarRemove.o.o(mVarRemove.m);
        mVarRemove.o.o(mVarRemove.n);
    }
}
