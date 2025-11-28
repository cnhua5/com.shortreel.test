package com.thinkup.basead.exoplayer.o;

import android.net.NetworkInfo;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m.on;
import com.thinkup.basead.exoplayer.m0.m00;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.m0.oo0;
import com.thinkup.basead.exoplayer.mm.o0;
import com.thinkup.basead.exoplayer.n0.m0;
import com.thinkup.basead.exoplayer.no;
import com.thinkup.basead.exoplayer.o.m;
import com.thinkup.basead.exoplayer.on.om;
import com.thinkup.basead.exoplayer.onn;
import com.thinkup.basead.exoplayer.oom;
import com.thinkup.basead.exoplayer.oon;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes7.dex */
public final class o implements on, oo0, o0.o, m0, com.thinkup.basead.exoplayer.o0.n, om, oon.n {
    private final com.thinkup.basead.exoplayer.mn.n m;

    @Nullable
    private oon oo;
    private final CopyOnWriteArraySet<com.thinkup.basead.exoplayer.o.m> o = new CopyOnWriteArraySet<>();
    private final m o0 = new m();
    private final onn.m n = new onn.m();

    public static final class m {
        private n n;
        private n o0;
        private boolean om;
        private final ArrayList<n> o = new ArrayList<>();
        private final onn.o m = new onn.o();
        private onn oo = onn.o;

        private void mo() {
            if (this.o.isEmpty()) {
                return;
            }
            this.n = this.o.get(0);
        }

        @Nullable
        public final n m() {
            return this.n;
        }

        public final void m0() {
            this.om = false;
            mo();
        }

        @Nullable
        public final n n() {
            return this.o0;
        }

        @Nullable
        public final n o0() {
            if (this.o.isEmpty()) {
                return null;
            }
            return this.o.get(r0.size() - 1);
        }

        public final void om() {
            mo();
        }

        public final void on() {
            this.om = true;
        }

        public final boolean oo() {
            return this.om;
        }

        public final void m(int i, o0n.o oVar) {
            n nVar = new n(i, oVar);
            this.o.remove(nVar);
            if (nVar.equals(this.o0)) {
                this.o0 = this.o.isEmpty() ? null : this.o.get(0);
            }
        }

        public final void n(int i, o0n.o oVar) {
            this.o0 = new n(i, oVar);
        }

        @Nullable
        public final n o() {
            if (this.o.isEmpty() || this.oo.o() || this.om) {
                return null;
            }
            return this.o.get(0);
        }

        @Nullable
        public final o0n.o o(int i) {
            onn onnVar = this.oo;
            if (onnVar == null) {
                return null;
            }
            int iN = onnVar.n();
            o0n.o oVar = null;
            for (int i2 = 0; i2 < this.o.size(); i2++) {
                n nVar = this.o.get(i2);
                int i3 = nVar.m.o;
                if (i3 < iN && this.oo.o(i3, this.m, false).n == i) {
                    if (oVar != null) {
                        return null;
                    }
                    oVar = nVar.m;
                }
            }
            return oVar;
        }

        public final void o(onn onnVar) {
            for (int i = 0; i < this.o.size(); i++) {
                ArrayList<n> arrayList = this.o;
                arrayList.set(i, o(arrayList.get(i), onnVar));
            }
            n nVar = this.o0;
            if (nVar != null) {
                this.o0 = o(nVar, onnVar);
            }
            this.oo = onnVar;
            mo();
        }

        public final void o(int i, o0n.o oVar) {
            this.o.add(new n(i, oVar));
            if (this.o.size() != 1 || this.oo.o()) {
                return;
            }
            mo();
        }

        private n o(n nVar, onn onnVar) {
            int iO;
            return (onnVar.o() || this.oo.o() || (iO = onnVar.o(this.oo.o(nVar.m.o, this.m, true).m)) == -1) ? nVar : new n(onnVar.o(iO, this.m, false).n, nVar.m.o(iO));
        }
    }

    public static final class n {
        public final o0n.o m;
        public final int o;

        public n(int i, o0n.o oVar) {
            this.o = i;
            this.m = oVar;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && n.class == obj.getClass()) {
                n nVar = (n) obj;
                if (this.o == nVar.o && this.m.equals(nVar.m)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (this.o * 31) + this.m.hashCode();
        }
    }

    /* renamed from: com.thinkup.basead.exoplayer.o.o$o, reason: collision with other inner class name */
    public static class C0473o {
        public static o o(@Nullable oon oonVar, com.thinkup.basead.exoplayer.mn.n nVar) {
            return new o(oonVar, nVar);
        }
    }

    public o(@Nullable oon oonVar, com.thinkup.basead.exoplayer.mn.n nVar) {
        this.oo = oonVar;
        this.m = (com.thinkup.basead.exoplayer.mn.n) com.thinkup.basead.exoplayer.mn.o.o(nVar);
    }

    private m.o m0() {
        return o(this.o0.m());
    }

    private m.o mm() {
        return o(this.o0.n());
    }

    private m.o mn() {
        return o(this.o0.o0());
    }

    private m.o mo() {
        return o(this.o0.o());
    }

    private Set<com.thinkup.basead.exoplayer.o.m> on() {
        return Collections.unmodifiableSet(this.o);
    }

    public final void m(com.thinkup.basead.exoplayer.o.m mVar) {
        this.o.remove(mVar);
    }

    @Override // com.thinkup.basead.exoplayer.m.on
    public final void n(com.thinkup.basead.exoplayer.n.o0 o0Var) {
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o0(oVarMo, 1);
        }
    }

    public final void o(com.thinkup.basead.exoplayer.o.m mVar) {
        this.o.add(mVar);
    }

    @Override // com.thinkup.basead.exoplayer.m.on
    public final void o0(com.thinkup.basead.exoplayer.n.o0 o0Var) {
        m.o oVarM0 = m0();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().oo(oVarM0, 1);
        }
    }

    @Override // com.thinkup.basead.exoplayer.o0.n
    public final void om() {
        m.o oVarMm = mm();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().m0(oVarMm);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon.n
    public final void onLoadingChanged(boolean z) {
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().m(oVarMo, z);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon.n
    public final void onPlaybackParametersChanged(oom oomVar) {
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMo, oomVar);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon.n
    public final void onPlayerError(com.thinkup.basead.exoplayer.on onVar) {
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMo, onVar);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon.n
    public final void onPlayerStateChanged(boolean z, int i) {
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMo, z, i);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon.n
    public final void onPositionDiscontinuity(int i) {
        this.o0.om();
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().m(oVarMo, i);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon.n
    public final void onRepeatModeChanged(int i) {
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().n(oVarMo, i);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon.n
    public final void onSeekProcessed() {
        if (this.o0.oo()) {
            this.o0.m0();
            m.o oVarMo = mo();
            Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
            while (it.hasNext()) {
                it.next().m(oVarMo);
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon.n
    public final void onShuffleModeEnabledChanged(boolean z) {
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMo, z);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon.n
    public final void onTimelineChanged(onn onnVar, @Nullable Object obj, int i) {
        this.o0.o(onnVar);
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMo, i);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon.n
    public final void onTracksChanged(m00 m00Var, com.thinkup.basead.exoplayer.mo.on onVar) {
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMo, onVar);
        }
    }

    @Override // com.thinkup.basead.exoplayer.o0.n
    public final void oo() {
        m.o oVarMm = mm();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().on(oVarMm);
        }
    }

    private void o(oon oonVar) {
        com.thinkup.basead.exoplayer.mn.o.m(this.oo == null);
        this.oo = (oon) com.thinkup.basead.exoplayer.mn.o.o(oonVar);
    }

    public final void m() {
        for (n nVar : new ArrayList(this.o0.o)) {
            m(nVar.o, nVar.m);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.oo0
    public final void n(int i, @Nullable o0n.o oVar, oo0.m mVar, oo0.n nVar) {
        o0(i, oVar);
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public final void o() {
        if (this.o0.oo()) {
            return;
        }
        m.o oVarMo = mo();
        this.o0.on();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMo);
        }
    }

    @Override // com.thinkup.basead.exoplayer.o0.n
    public final void o0() {
        m.o oVarMm = mm();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().om(oVarMm);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m.on
    public final void m(String str, long j, long j2) {
        m.o oVarMm = mm();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMm, 1, str);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.oo0
    public final void n(int i, o0n.o oVar) {
        this.o0.n(i, oVar);
        m.o oVarO0 = o0(i, oVar);
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().oo(oVarO0);
        }
    }

    private m.o o0(int i, @Nullable o0n.o oVar) {
        com.thinkup.basead.exoplayer.mn.o.o(this.oo);
        long jO = this.m.o();
        onn onnVarM00 = this.oo.m00();
        long jO2 = 0;
        if (i == this.oo.o00()) {
            if (oVar != null && oVar.o()) {
                if (this.oo.omm() == oVar.m && this.oo.omn() == oVar.n) {
                    jO2 = this.oo.oo0();
                }
            } else {
                jO2 = this.oo.on0();
            }
        } else if (i < onnVarM00.m() && (oVar == null || !oVar.o())) {
            jO2 = com.thinkup.basead.exoplayer.m.o(onnVarM00.o(i, this.n, false).m0);
        }
        return new m.o(jO, onnVarM00, i, oVar, jO2, this.oo.oo0(), this.oo.ooo() - this.oo.on0());
    }

    private void o(int i, int i2) {
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMo, i, i2);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m.on
    public final void m(no noVar) {
        m.o oVarMm = mm();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMm, 1, noVar);
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.o0.o
    public final void n() {
        o(this.o0.o0());
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private void o(@Nullable NetworkInfo networkInfo) {
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMo, networkInfo);
        }
    }

    @Override // com.thinkup.basead.exoplayer.n0.m0
    public final void m(com.thinkup.basead.exoplayer.n.o0 o0Var) {
        m.o oVarM0 = m0();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().oo(oVarM0, 2);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.oo0
    public final void m(int i, o0n.o oVar) {
        this.o0.m(i, oVar);
        m.o oVarO0 = o0(i, oVar);
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o0(oVarO0);
        }
    }

    @Override // com.thinkup.basead.exoplayer.on.om
    public final void o(com.thinkup.basead.exoplayer.on.o oVar) {
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMo, oVar);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m.on
    public final void o(int i) {
        m.o oVarMm = mm();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().om(oVarMm, i);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.oo0
    public final void m(int i, @Nullable o0n.o oVar, oo0.m mVar, oo0.n nVar) {
        o0(i, oVar);
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.oo0
    public final void m(int i, @Nullable o0n.o oVar, oo0.n nVar) {
        m.o oVarO0 = o0(i, oVar);
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarO0, nVar);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m.on
    public final void o(int i, long j, long j2) {
        m.o oVarMm = mm();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMm, i, j, j2);
        }
    }

    @Override // com.thinkup.basead.exoplayer.n0.m0
    public final void o(com.thinkup.basead.exoplayer.n.o0 o0Var) {
        m.o oVarMo = mo();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o0(oVarMo, 2);
        }
    }

    @Override // com.thinkup.basead.exoplayer.n0.m0
    public final void o(String str, long j, long j2) {
        m.o oVarMm = mm();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMm, 2, str);
        }
    }

    @Override // com.thinkup.basead.exoplayer.n0.m0
    public final void o(no noVar) {
        m.o oVarMm = mm();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMm, 2, noVar);
        }
    }

    @Override // com.thinkup.basead.exoplayer.n0.m0
    public final void o(int i, long j) {
        m.o oVarM0 = m0();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().on(oVarM0, i);
        }
    }

    @Override // com.thinkup.basead.exoplayer.n0.m0
    public final void o(int i, int i2, int i3, float f) {
        m.o oVarMm = mm();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().m(oVarMm, i, i2);
        }
    }

    @Override // com.thinkup.basead.exoplayer.n0.m0
    public final void o(Surface surface) {
        m.o oVarMm = mm();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMm, surface);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.oo0
    public final void o(int i, o0n.o oVar) {
        this.o0.o(i, oVar);
        m.o oVarO0 = o0(i, oVar);
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().n(oVarO0);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.oo0
    public final void o(int i, @Nullable o0n.o oVar, oo0.m mVar, oo0.n nVar) {
        o0(i, oVar);
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.oo0
    public final void o(int i, @Nullable o0n.o oVar, oo0.m mVar, oo0.n nVar, IOException iOException, boolean z) {
        m.o oVarO0 = o0(i, oVar);
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarO0, iOException);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.oo0
    public final void o(int i, @Nullable o0n.o oVar, oo0.n nVar) {
        m.o oVarO0 = o0(i, oVar);
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().m(oVarO0, nVar);
        }
    }

    @Override // com.thinkup.basead.exoplayer.o0.n
    public final void o(Exception exc) {
        m.o oVarMm = mm();
        Iterator<com.thinkup.basead.exoplayer.o.m> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().o(oVarMm, exc);
        }
    }

    private m.o o(@Nullable n nVar) {
        if (nVar == null) {
            int iO00 = ((oon) com.thinkup.basead.exoplayer.mn.o.o(this.oo)).o00();
            return o0(iO00, this.o0.o(iO00));
        }
        return o0(nVar.o, nVar.m);
    }
}
