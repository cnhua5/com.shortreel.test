package com.thinkup.basead.exoplayer;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.om0;
import com.thinkup.basead.exoplayer.onn;
import com.thinkup.basead.exoplayer.oon;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* loaded from: classes7.dex */
final class mm implements m0 {
    private static final String oon = "ExoPlayerImpl";
    private final onn.o m00;
    private boolean m0m;
    private int m0n;
    private final ArrayDeque<o> m0o;
    private oom mm0;
    private ooo mmm;
    private int mmn;

    @Nullable
    private on mmo;
    private int mn0;
    private long mno;
    private boolean mo0;
    private boolean mom;
    private boolean mon;
    private int moo;
    private final omo[] om0;
    private final com.thinkup.basead.exoplayer.mo.mo omm;
    private final Handler omn;
    private final com.thinkup.basead.exoplayer.mo.m0 omo;
    private final mn on0;
    private final CopyOnWriteArraySet<oon.n> onm;
    private final onn.m onn;
    private final Handler ono;

    public static final class o {
        private final Set<oon.n> m;
        private final boolean m0;
        private final boolean mm;
        private final boolean mn;
        private final boolean mo;
        private final com.thinkup.basead.exoplayer.mo.m0 n;
        private final boolean n0;
        private final ooo o;
        private final boolean o0;
        private final int om;
        private final boolean on;
        private final int oo;

        public o(ooo oooVar, ooo oooVar2, Set<oon.n> set, com.thinkup.basead.exoplayer.mo.m0 m0Var, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
            this.o = oooVar;
            this.m = set;
            this.n = m0Var;
            this.o0 = z;
            this.oo = i;
            this.om = i2;
            this.on = z2;
            this.m0 = z3;
            this.mo = z4 || oooVar2.om != oooVar.om;
            this.mm = (oooVar2.o == oooVar.o && oooVar2.m == oooVar.m) ? false : true;
            this.mn = oooVar2.on != oooVar.on;
            this.n0 = oooVar2.mo != oooVar.mo;
        }

        public final void o() {
            if (this.mm || this.om == 0) {
                for (oon.n nVar : this.m) {
                    ooo oooVar = this.o;
                    nVar.onTimelineChanged(oooVar.o, oooVar.m, this.om);
                }
            }
            if (this.o0) {
                Iterator<oon.n> it = this.m.iterator();
                while (it.hasNext()) {
                    it.next().onPositionDiscontinuity(this.oo);
                }
            }
            if (this.n0) {
                this.n.o(this.o.mo.o0);
                for (oon.n nVar2 : this.m) {
                    ooo oooVar2 = this.o;
                    nVar2.onTracksChanged(oooVar2.m0, oooVar2.mo.n);
                }
            }
            if (this.mn) {
                Iterator<oon.n> it2 = this.m.iterator();
                while (it2.hasNext()) {
                    it2.next().onLoadingChanged(this.o.on);
                }
            }
            if (this.mo) {
                Iterator<oon.n> it3 = this.m.iterator();
                while (it3.hasNext()) {
                    it3.next().onPlayerStateChanged(this.m0, this.o.om);
                }
            }
            if (this.on) {
                Iterator<oon.n> it4 = this.m.iterator();
                while (it4.hasNext()) {
                    it4.next().onSeekProcessed();
                }
            }
        }
    }

    @SuppressLint({"HandlerLeak"})
    public mm(omo[] omoVarArr, com.thinkup.basead.exoplayer.mo.m0 m0Var, o00 o00Var, com.thinkup.basead.exoplayer.mn.n nVar) {
        Log.i(oon, "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.8.4] [" + m00.oo + "]");
        com.thinkup.basead.exoplayer.mn.o.m(omoVarArr.length > 0);
        this.om0 = (omo[]) com.thinkup.basead.exoplayer.mn.o.o(omoVarArr);
        this.omo = (com.thinkup.basead.exoplayer.mo.m0) com.thinkup.basead.exoplayer.mn.o.o(m0Var);
        this.m0m = false;
        this.m0n = 0;
        this.mo0 = false;
        this.onm = new CopyOnWriteArraySet<>();
        com.thinkup.basead.exoplayer.mo.mo moVar = new com.thinkup.basead.exoplayer.mo.mo(new omn[omoVarArr.length], new com.thinkup.basead.exoplayer.mo.om[omoVarArr.length], null);
        this.omm = moVar;
        this.onn = new onn.m();
        this.m00 = new onn.o();
        this.mm0 = oom.o;
        Handler handler = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()) { // from class: com.thinkup.basead.exoplayer.mm.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                mm.this.o(message);
            }
        };
        this.omn = handler;
        this.mmm = new ooo(onn.o, 0L, com.thinkup.basead.exoplayer.m0.m00.o, moVar);
        this.m0o = new ArrayDeque<>();
        mn mnVar = new mn(omoVarArr, m0Var, moVar, o00Var, this.m0m, this.m0n, this.mo0, handler, this, nVar);
        this.on0 = mnVar;
        this.ono = new Handler(mnVar.m());
    }

    private boolean m0m() {
        return this.mmm.o.o() || this.moo > 0;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final oon.on m() {
        return null;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final boolean m0() {
        return this.mo0;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final onn m00() {
        return this.mmm.o;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final Object m0o() {
        return this.mmm.m;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void mm() {
        m(o00());
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final oom mn() {
        return this.mm0;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final boolean mo() {
        return this.mmm.on;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final oon.oo n() {
        return null;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    @Nullable
    public final Object n0() {
        int iO00 = o00();
        if (iO00 > this.mmm.o.m()) {
            return null;
        }
        return this.mmm.o.o(iO00, this.onn, true).o;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void nm() {
        Log.i(oon, "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.8.4] [" + m00.oo + "] [" + n0.o() + "]");
        this.on0.o();
        this.omn.removeCallbacksAndMessages(null);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int nn() {
        return m0m() ? this.mn0 : this.mmm.n.o;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void no() {
        n(false);
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final Looper o() {
        return this.on0.m();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int o0() {
        return this.mmm.om;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int o00() {
        if (m0m()) {
            return this.mmn;
        }
        ooo oooVar = this.mmm;
        return oooVar.o.o(oooVar.n.o, this.m00, false).n;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int o0m() {
        onn onnVar = this.mmm.o;
        if (onnVar.o()) {
            return -1;
        }
        return onnVar.m(o00(), this.m0n, this.mo0);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final long o0n() {
        onn onnVar = this.mmm.o;
        if (onnVar.o()) {
            return -9223372036854775807L;
        }
        if (!omo()) {
            return m.o(onnVar.o(o00(), this.onn, false).mo);
        }
        o0n.o oVar = this.mmm.n;
        onnVar.o(oVar.o, this.m00, false);
        return m.o(this.m00.n(oVar.m, oVar.n));
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int o0o() {
        onn onnVar = this.mmm.o;
        if (onnVar.o()) {
            return -1;
        }
        return onnVar.o(o00(), this.m0n, this.mo0);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final boolean om() {
        return this.m0m;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final boolean om0() {
        onn onnVar = this.mmm.o;
        return !onnVar.o() && onnVar.o(o00(), this.onn, false).o0;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int omm() {
        if (omo()) {
            return this.mmm.n.m;
        }
        return -1;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int omn() {
        if (omo()) {
            return this.mmm.n.n;
        }
        return -1;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final boolean omo() {
        return !m0m() && this.mmm.n.o();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int on() {
        return this.m0n;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final long on0() {
        if (!omo()) {
            return oo0();
        }
        ooo oooVar = this.mmm;
        oooVar.o.o(oooVar.n.o, this.m00, false);
        return this.m00.o() + m.o(this.mmm.oo);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final com.thinkup.basead.exoplayer.m0.m00 onm() {
        return this.mmm.m0;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final com.thinkup.basead.exoplayer.mo.on onn() {
        return this.mmm.mo.n;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int ono() {
        return this.om0.length;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    @Nullable
    public final on oo() {
        return this.mmo;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final long oo0() {
        return m0m() ? this.mno : m(this.mmm.mm);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int oom() {
        long jOoo = ooo();
        long jO0n = o0n();
        if (jOoo == -9223372036854775807L || jO0n == -9223372036854775807L) {
            return 0;
        }
        if (jO0n == 0) {
            return 100;
        }
        return m00.o((int) ((jOoo * 100) / jO0n), 0, 100);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final boolean oon() {
        onn onnVar = this.mmm.o;
        return !onnVar.o() && onnVar.o(o00(), this.onn, false).oo;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final long ooo() {
        return m0m() ? this.mno : m(this.mmm.mn);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void m(oon.n nVar) {
        this.onm.remove(nVar);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void n(boolean z) {
        if (z) {
            this.mmo = null;
        }
        ooo oooVarO = o(z, z, 1);
        this.moo++;
        this.on0.n(z);
        o(oooVarO, false, 4, 1, false, false);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void o(oon.n nVar) {
        this.onm.add(nVar);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void m(boolean z) {
        if (this.mo0 != z) {
            this.mo0 = z;
            this.on0.m(z);
            Iterator<oon.n> it = this.onm.iterator();
            while (it.hasNext()) {
                it.next().onShuffleModeEnabledChanged(z);
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final void o(com.thinkup.basead.exoplayer.m0.o0n o0nVar) {
        o(o0nVar, true, true);
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final void o(com.thinkup.basead.exoplayer.m0.o0n o0nVar, boolean z, boolean z2) {
        this.mmo = null;
        ooo oooVarO = o(z, z2, 2);
        this.mom = true;
        this.moo++;
        this.on0.o(o0nVar, z, z2);
        o(oooVarO, false, 4, 1, false, false);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int n(int i) {
        return this.om0[i].o();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void m(int i) {
        o(i, -9223372036854775807L);
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final void m(m0.n... nVarArr) {
        ArrayList<om0> arrayList = new ArrayList();
        for (m0.n nVar : nVarArr) {
            arrayList.add(o(nVar.o).o(nVar.m).o(nVar.n).mo());
        }
        boolean z = false;
        for (om0 om0Var : arrayList) {
            boolean z2 = true;
            while (z2) {
                try {
                    om0Var.mn();
                    z2 = false;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (TimeoutException e) {
                    e.getMessage();
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void o(boolean z) {
        if (this.m0m != z) {
            this.m0m = z;
            this.on0.o(z);
            o(this.mmm, false, 4, 1, false, true);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void o(int i) {
        if (this.m0n != i) {
            this.m0n = i;
            this.on0.o(i);
            Iterator<oon.n> it = this.onm.iterator();
            while (it.hasNext()) {
                it.next().onRepeatModeChanged(i);
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void o(long j) {
        o(o00(), j);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void o(int i, long j) {
        long jM;
        int i2;
        onn onnVar = this.mmm.o;
        if (i >= 0 && (onnVar.o() || i < onnVar.m())) {
            this.mon = true;
            this.moo++;
            if (omo()) {
                Log.w(oon, "seekTo ignored because an ad is playing");
                this.omn.obtainMessage(0, 1, -1, this.mmm).sendToTarget();
                return;
            }
            this.mmn = i;
            if (onnVar.o()) {
                this.mno = j == -9223372036854775807L ? 0L : j;
                this.mn0 = 0;
                i2 = i;
            } else {
                if (j == -9223372036854775807L) {
                    jM = onnVar.o(i, this.onn, false).m0;
                } else {
                    jM = m.m(j);
                }
                long j2 = jM;
                i2 = i;
                Pair<Integer, Long> pairO = onnVar.o(this.onn, this.m00, i2, j2);
                this.mno = m.o(j2);
                this.mn0 = ((Integer) pairO.first).intValue();
            }
            this.on0.o(onnVar, i2, m.m(j));
            Iterator<oon.n> it = this.onm.iterator();
            while (it.hasNext()) {
                it.next().onPositionDiscontinuity(1);
            }
            return;
        }
        throw new nn(onnVar, i, j);
    }

    private long m(long j) {
        long jO = m.o(j);
        if (this.mmm.n.o()) {
            return jO;
        }
        ooo oooVar = this.mmm;
        oooVar.o.o(oooVar.n.o, this.m00, false);
        return jO + this.m00.o();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void o(@Nullable oom oomVar) {
        if (oomVar == null) {
            oomVar = oom.o;
        }
        this.on0.m(oomVar);
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final void o(@Nullable ono onoVar) {
        if (onoVar == null) {
            onoVar = ono.oo;
        }
        this.on0.o(onoVar);
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final void o(m0.n... nVarArr) {
        for (m0.n nVar : nVarArr) {
            o(nVar.o).o(nVar.m).o(nVar.n).mo();
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final om0 o(om0.m mVar) {
        return new om0(this.on0, mVar, this.mmm.o, o00(), this.ono);
    }

    public final void o(Message message) {
        int i;
        boolean z;
        int i2 = message.what;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    on onVar = (on) message.obj;
                    this.mmo = onVar;
                    Iterator<oon.n> it = this.onm.iterator();
                    while (it.hasNext()) {
                        it.next().onPlayerError(onVar);
                    }
                    return;
                }
                throw new IllegalStateException();
            }
            oom oomVar = (oom) message.obj;
            if (this.mm0.equals(oomVar)) {
                return;
            }
            this.mm0 = oomVar;
            Iterator<oon.n> it2 = this.onm.iterator();
            while (it2.hasNext()) {
                it2.next().onPlaybackParametersChanged(oomVar);
            }
            return;
        }
        ooo oooVarO = (ooo) message.obj;
        int i3 = message.arg1;
        int i4 = message.arg2;
        boolean z2 = i4 != -1;
        int i5 = this.moo - i3;
        this.moo = i5;
        if (i5 == 0) {
            if (oooVarO.o0 == -9223372036854775807L) {
                oooVarO = oooVarO.o(oooVarO.n, 0L, oooVarO.oo);
            }
            ooo oooVar = oooVarO;
            if ((!this.mmm.o.o() || this.mom) && oooVar.o.o()) {
                this.mn0 = 0;
                this.mmn = 0;
                this.mno = 0L;
            }
            if (this.mom) {
                z = false;
                i = 0;
            } else {
                i = 2;
                z = false;
            }
            boolean z3 = this.mon;
            this.mom = z;
            this.mon = z;
            o(oooVar, z2, i4, i, z3, false);
        }
    }

    private void o(ooo oooVar, int i, boolean z, int i2) {
        int i3 = this.moo - i;
        this.moo = i3;
        if (i3 == 0) {
            ooo oooVarO = oooVar.o0 == -9223372036854775807L ? oooVar.o(oooVar.n, 0L, oooVar.oo) : oooVar;
            if ((!this.mmm.o.o() || this.mom) && oooVarO.o.o()) {
                this.mn0 = 0;
                this.mmn = 0;
                this.mno = 0L;
            }
            int i4 = this.mom ? 0 : 2;
            boolean z2 = this.mon;
            this.mom = false;
            this.mon = false;
            o(oooVarO, z, i2, i4, z2, false);
        }
    }

    private ooo o(boolean z, boolean z2, int i) {
        if (z) {
            this.mmn = 0;
            this.mn0 = 0;
            this.mno = 0L;
        } else {
            this.mmn = o00();
            this.mn0 = nn();
            this.mno = oo0();
        }
        onn onnVar = z2 ? onn.o : this.mmm.o;
        Object obj = z2 ? null : this.mmm.m;
        ooo oooVar = this.mmm;
        return new ooo(onnVar, obj, oooVar.n, oooVar.o0, oooVar.oo, i, false, z2 ? com.thinkup.basead.exoplayer.m0.m00.o : oooVar.m0, z2 ? this.omm : oooVar.mo);
    }

    private void o(ooo oooVar, boolean z, int i, int i2, boolean z2, boolean z3) {
        boolean zIsEmpty = this.m0o.isEmpty();
        this.m0o.addLast(new o(oooVar, this.mmm, this.onm, this.omo, z, i, i2, z2, this.m0m, z3));
        this.mmm = oooVar;
        if (zIsEmpty) {
            while (!this.m0o.isEmpty()) {
                this.m0o.peekFirst().o();
                this.m0o.removeFirst();
            }
        }
    }
}
