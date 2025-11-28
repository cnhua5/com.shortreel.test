package com.thinkup.basead.exoplayer.m0;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.o0m;
import com.thinkup.basead.exoplayer.m0.om0;
import com.thinkup.basead.exoplayer.m0.oo0;
import com.thinkup.basead.exoplayer.mm.oo0;
import com.thinkup.basead.exoplayer.oo.mn;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes7.dex */
final class nm implements o0m, om0.m, oo0.o<o>, oo0.o0, com.thinkup.basead.exoplayer.oo.on {
    private static final long o = 10000;
    private final Uri m;

    @Nullable
    private final String m0;
    private boolean m00;
    private long m0m;
    private final m mn;
    private final long mo;
    private boolean mo0;
    private boolean mom;
    private boolean mon;
    private int moo;
    private final com.thinkup.basead.exoplayer.mm.m0 n;
    private final int o0;

    @Nullable
    private o0m.o o00;
    private com.thinkup.basead.exoplayer.oo.mn o0o;
    private final n om;
    private boolean om0;
    private int omm;
    private m00 omn;
    private boolean omo;
    private final com.thinkup.basead.exoplayer.mm.m on;
    private boolean[] onm;
    private boolean[] onn;
    private boolean[] ono;
    private final oo0.o oo;
    private boolean oo0;
    private int oom;
    private boolean oon;
    private boolean ooo;
    private final com.thinkup.basead.exoplayer.mm.oo0 mm = new com.thinkup.basead.exoplayer.mm.oo0("Loader:ExtractorMediaPeriod");
    private final com.thinkup.basead.exoplayer.mn.om n0 = new com.thinkup.basead.exoplayer.mn.om();
    private final Runnable no = new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.nm.1
        @Override // java.lang.Runnable
        public final void run() {
            nm.o(nm.this);
        }
    };
    private final Runnable nm = new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.nm.2
        @Override // java.lang.Runnable
        public final void run() {
            if (nm.this.mon) {
                return;
            }
            nm.this.o00.o((o0m.o) nm.this);
        }
    };
    private final Handler nn = new Handler();
    private int[] o0n = new int[0];
    private om0[] o0m = new om0[0];
    private long m0n = -9223372036854775807L;
    private long m0o = -1;
    private long on0 = -9223372036854775807L;

    public interface n {
        void o(long j, boolean z);
    }

    public final class o implements oo0.n {
        private final Uri m;
        private com.thinkup.basead.exoplayer.mm.mn mm;
        private long mo;
        private final com.thinkup.basead.exoplayer.mm.m0 n;
        private long n0;
        private final m o0;
        private volatile boolean on;
        private final com.thinkup.basead.exoplayer.mn.om oo;
        private final com.thinkup.basead.exoplayer.oo.mm om = new com.thinkup.basead.exoplayer.oo.mm();
        private boolean m0 = true;
        private long mn = -1;

        public o(Uri uri, com.thinkup.basead.exoplayer.mm.m0 m0Var, m mVar, com.thinkup.basead.exoplayer.mn.om omVar) {
            this.m = (Uri) com.thinkup.basead.exoplayer.mn.o.o(uri);
            this.n = (com.thinkup.basead.exoplayer.mm.m0) com.thinkup.basead.exoplayer.mn.o.o(m0Var);
            this.o0 = (m) com.thinkup.basead.exoplayer.mn.o.o(mVar);
            this.oo = omVar;
        }

        @Override // com.thinkup.basead.exoplayer.mm.oo0.n
        public final void m() throws Throwable {
            long jN;
            com.thinkup.basead.exoplayer.oo.m mVar;
            int iO = 0;
            while (iO == 0 && !this.on) {
                com.thinkup.basead.exoplayer.oo.m mVar2 = null;
                try {
                    jN = this.om.o;
                    com.thinkup.basead.exoplayer.mm.mn mnVar = new com.thinkup.basead.exoplayer.mm.mn(this.m, jN, nm.this.m0);
                    this.mm = mnVar;
                    long jO = this.n.o(mnVar);
                    this.mn = jO;
                    if (jO != -1) {
                        this.mn = jO + jN;
                    }
                    mVar = new com.thinkup.basead.exoplayer.oo.m(this.n, jN, this.mn);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    com.thinkup.basead.exoplayer.oo.oo ooVarO = this.o0.o(mVar, this.n.o());
                    if (this.m0) {
                        ooVarO.o(jN, this.mo);
                        this.m0 = false;
                    }
                    while (iO == 0 && !this.on) {
                        this.oo.n();
                        iO = ooVarO.o(mVar, this.om);
                        if (mVar.n() > nm.this.mo + jN) {
                            jN = mVar.n();
                            this.oo.m();
                            nm.this.nn.post(nm.this.nm);
                        }
                    }
                    if (iO == 1) {
                        iO = 0;
                    } else {
                        this.om.o = mVar.n();
                        this.n0 = this.om.o - this.mm.oo;
                    }
                    com.thinkup.basead.exoplayer.mn.m00.o(this.n);
                } catch (Throwable th2) {
                    th = th2;
                    mVar2 = mVar;
                    if (iO != 1 && mVar2 != null) {
                        this.om.o = mVar2.n();
                        this.n0 = this.om.o - this.mm.oo;
                    }
                    com.thinkup.basead.exoplayer.mn.m00.o(this.n);
                    throw th;
                }
            }
        }

        public final void o(long j, long j2) {
            this.om.o = j;
            this.mo = j2;
            this.m0 = true;
        }

        @Override // com.thinkup.basead.exoplayer.mm.oo0.n
        public final void o() {
            this.on = true;
        }
    }

    public final class o0 implements omo {
        private final int m;

        public o0(int i) {
            this.m = i;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final boolean m() {
            return nm.this.o(this.m);
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final void n() throws IOException {
            nm.this.m0();
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final int o(com.thinkup.basead.exoplayer.nm nmVar, com.thinkup.basead.exoplayer.n.oo ooVar, boolean z) {
            return nm.this.o(this.m, nmVar, ooVar, z);
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final int o(long j) {
            return nm.this.o(this.m, j);
        }
    }

    public nm(Uri uri, com.thinkup.basead.exoplayer.mm.m0 m0Var, com.thinkup.basead.exoplayer.oo.oo[] ooVarArr, int i, oo0.o oVar, n nVar, com.thinkup.basead.exoplayer.mm.m mVar, @Nullable String str, int i2) {
        this.m = uri;
        this.n = m0Var;
        this.o0 = i;
        this.oo = oVar;
        this.om = nVar;
        this.on = mVar;
        this.m0 = str;
        this.mo = i2;
        this.mn = new m(ooVarArr, this);
        this.oom = i == -1 ? 3 : i;
        oVar.o();
    }

    private boolean mm() {
        return this.om0 || nn();
    }

    private void mn() {
        if (this.mon || this.ooo || this.o0o == null || !this.oo0) {
            return;
        }
        for (om0 om0Var : this.o0m) {
            if (om0Var.om() == null) {
                return;
            }
        }
        this.n0.m();
        int length = this.o0m.length;
        onn[] onnVarArr = new onn[length];
        this.onm = new boolean[length];
        this.ono = new boolean[length];
        this.onn = new boolean[length];
        this.on0 = this.o0o.m();
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                break;
            }
            com.thinkup.basead.exoplayer.no noVarOm = this.o0m[i].om();
            onnVarArr[i] = new onn(noVarOm);
            String str = noVarOm.m0;
            if (!com.thinkup.basead.exoplayer.mn.nn.m(str) && !com.thinkup.basead.exoplayer.mn.nn.o(str)) {
                z = false;
            }
            this.onm[i] = z;
            this.m00 = z | this.m00;
            i++;
        }
        this.omn = new m00(onnVarArr);
        if (this.o0 == -1 && this.m0o == -1 && this.o0o.m() == -9223372036854775807L) {
            this.oom = 6;
        }
        this.ooo = true;
        this.om.o(this.on0, this.o0o.o());
        this.o00.o((o0m) this);
    }

    private void n0() {
        o oVar = new o(this.m, this.n, this.mn, this.n0);
        if (this.ooo) {
            com.thinkup.basead.exoplayer.mn.o.m(nn());
            long j = this.on0;
            if (j != -9223372036854775807L && this.m0n >= j) {
                this.mom = true;
                this.m0n = -9223372036854775807L;
                return;
            } else {
                oVar.o(this.o0o.o(this.m0n).o.n, this.m0n);
                this.m0n = -9223372036854775807L;
            }
        }
        this.moo = no();
        this.oo.o(oVar.mm, 1, -1, null, 0, null, oVar.mo, this.on0, this.mm.o(oVar, this, this.oom));
    }

    private long nm() {
        long jMax = Long.MIN_VALUE;
        for (om0 om0Var : this.o0m) {
            jMax = Math.max(jMax, om0Var.on());
        }
        return jMax;
    }

    private boolean nn() {
        return this.m0n != -9223372036854775807L;
    }

    private int no() {
        int iM = 0;
        for (om0 om0Var : this.o0m) {
            iM += om0Var.m();
        }
        return iM;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final void a_(long j) {
    }

    @Override // com.thinkup.basead.exoplayer.oo.on
    public final void c_() {
        this.oo0 = true;
        this.nn.post(this.no);
    }

    public final void m0() throws IOException {
        this.mm.o(this.oom);
    }

    @Override // com.thinkup.basead.exoplayer.m0.om0.m
    public final void mo() {
        this.nn.post(this.no);
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.o
    public final /* synthetic */ int o(oo0.n nVar, long j, long j2, IOException iOException) {
        com.thinkup.basead.exoplayer.oo.mn mnVar;
        o oVar = (o) nVar;
        boolean z = iOException instanceof m0o;
        this.oo.o(oVar.mm, 1, -1, null, 0, null, oVar.mo, this.on0, j, j2, oVar.n0, iOException, z);
        o(oVar);
        if (z) {
            return 3;
        }
        int iNo = no();
        boolean z2 = iNo > this.moo;
        if (this.m0o == -1 && ((mnVar = this.o0o) == null || mnVar.m() == -9223372036854775807L)) {
            if (this.ooo && !mm()) {
                this.mo0 = true;
                return 2;
            }
            this.om0 = this.ooo;
            this.m0m = 0L;
            this.moo = 0;
            for (om0 om0Var : this.o0m) {
                om0Var.o();
            }
            oVar.o(0L, 0L);
        } else {
            this.moo = iNo;
        }
        return z2 ? 1 : 0;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final m00 m() {
        return this.omn;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final boolean n(long j) {
        if (this.mom || this.mo0) {
            return false;
        }
        if (this.ooo && this.omm == 0) {
            return false;
        }
        boolean zO = this.n0.o();
        if (this.mm.o()) {
            return zO;
        }
        n0();
        return true;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final long o0() {
        long jNm;
        if (this.mom) {
            return Long.MIN_VALUE;
        }
        if (nn()) {
            return this.m0n;
        }
        if (this.m00) {
            int length = this.o0m.length;
            jNm = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (this.onm[i]) {
                    jNm = Math.min(jNm, this.o0m[i].on());
                }
            }
        } else {
            jNm = nm();
        }
        return jNm == Long.MIN_VALUE ? this.m0m : jNm;
    }

    public final void om() {
        if (this.ooo) {
            for (om0 om0Var : this.o0m) {
                om0Var.mm();
            }
        }
        this.mm.o(this);
        this.nn.removeCallbacksAndMessages(null);
        this.o00 = null;
        this.mon = true;
        this.oo.m();
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.o0
    public final void on() {
        for (om0 om0Var : this.o0m) {
            om0Var.o();
        }
        this.mn.o();
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final long oo() {
        if (this.omm == 0) {
            return Long.MIN_VALUE;
        }
        return o0();
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long m(long j) {
        if (!this.o0o.o()) {
            j = 0;
        }
        this.m0m = j;
        this.om0 = false;
        if (nn() || !o0(j)) {
            this.mo0 = false;
            this.m0n = j;
            this.mom = false;
            if (this.mm.o()) {
                this.mm.m();
                return j;
            }
            for (om0 om0Var : this.o0m) {
                om0Var.o();
            }
        }
        return j;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long n() {
        if (!this.omo) {
            this.oo.n();
            this.omo = true;
        }
        if (!this.om0) {
            return -9223372036854775807L;
        }
        if (!this.mom && no() <= this.moo) {
            return -9223372036854775807L;
        }
        this.om0 = false;
        return this.m0m;
    }

    public static final class m {
        private final com.thinkup.basead.exoplayer.oo.on m;
        private com.thinkup.basead.exoplayer.oo.oo n;
        private final com.thinkup.basead.exoplayer.oo.oo[] o;

        public m(com.thinkup.basead.exoplayer.oo.oo[] ooVarArr, com.thinkup.basead.exoplayer.oo.on onVar) {
            this.o = ooVarArr;
            this.m = onVar;
        }

        public final com.thinkup.basead.exoplayer.oo.oo o(com.thinkup.basead.exoplayer.oo.om omVar, Uri uri) throws m0o {
            com.thinkup.basead.exoplayer.oo.oo ooVar = this.n;
            if (ooVar != null) {
                return ooVar;
            }
            com.thinkup.basead.exoplayer.oo.oo[] ooVarArr = this.o;
            int length = ooVarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                com.thinkup.basead.exoplayer.oo.oo ooVar2 = ooVarArr[i];
                try {
                    if (ooVar2.o(omVar)) {
                        this.n = ooVar2;
                        omVar.o();
                        break;
                    }
                } catch (EOFException unused) {
                } catch (Throwable th) {
                    omVar.o();
                    throw th;
                }
                omVar.o();
                i++;
            }
            com.thinkup.basead.exoplayer.oo.oo ooVar3 = this.n;
            if (ooVar3 != null) {
                ooVar3.o(this.m);
                return this.n;
            }
            throw new m0o("None of the available extractors (" + com.thinkup.basead.exoplayer.mn.m00.o(this.o) + ") could read the stream.", uri);
        }

        public final void o() {
            if (this.n != null) {
                this.n = null;
            }
        }
    }

    private void n(int i) {
        if (this.mo0 && this.onm[i] && !this.o0m[i].n()) {
            this.m0n = 0L;
            this.mo0 = false;
            this.om0 = true;
            this.m0m = 0L;
            this.moo = 0;
            for (om0 om0Var : this.o0m) {
                om0Var.o();
            }
            this.o00.o((o0m.o) this);
        }
    }

    private boolean o0(long j) {
        int length = this.o0m.length;
        for (int i = 0; i < length; i++) {
            om0 om0Var = this.o0m[i];
            om0Var.mo();
            if (om0Var.o(j, false) == -1 && (this.onm[i] || !this.m00)) {
                return false;
            }
        }
        return true;
    }

    private void m(int i) {
        if (this.onn[i]) {
            return;
        }
        com.thinkup.basead.exoplayer.no noVarO = this.omn.o(i).o(0);
        this.oo.o(com.thinkup.basead.exoplayer.mn.nn.o0(noVarO.m0), noVarO, 0, (Object) null, this.m0m);
        this.onn[i] = true;
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.o
    public final /* synthetic */ void o(oo0.n nVar, long j, long j2) {
        o oVar = (o) nVar;
        if (this.on0 == -9223372036854775807L) {
            long jNm = nm();
            long j3 = jNm == Long.MIN_VALUE ? 0L : jNm + 10000;
            this.on0 = j3;
            this.om.o(j3, this.o0o.o());
        }
        this.oo.o(oVar.mm, 1, -1, null, 0, null, oVar.mo, this.on0, j, j2, oVar.n0);
        o(oVar);
        this.mom = true;
        this.o00.o((o0m.o) this);
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.o
    public final /* synthetic */ void o(oo0.n nVar, long j, long j2, boolean z) {
        o oVar = (o) nVar;
        this.oo.m(oVar.mm, 1, -1, null, 0, null, oVar.mo, this.on0, j, j2, oVar.n0);
        if (z) {
            return;
        }
        o(oVar);
        for (om0 om0Var : this.o0m) {
            om0Var.o();
        }
        if (this.omm > 0) {
            this.o00.o((o0m.o) this);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o(o0m.o oVar, long j) {
        this.o00 = oVar;
        this.n0.o();
        n0();
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o() throws IOException {
        m0();
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long o(com.thinkup.basead.exoplayer.mo.om[] omVarArr, boolean[] zArr, omo[] omoVarArr, boolean[] zArr2, long j) {
        com.thinkup.basead.exoplayer.mo.om omVar;
        com.thinkup.basead.exoplayer.mn.o.m(this.ooo);
        int i = this.omm;
        int i2 = 0;
        for (int i3 = 0; i3 < omVarArr.length; i3++) {
            omo omoVar = omoVarArr[i3];
            if (omoVar != null && (omVarArr[i3] == null || !zArr[i3])) {
                int i4 = ((o0) omoVar).m;
                com.thinkup.basead.exoplayer.mn.o.m(this.ono[i4]);
                this.omm--;
                this.ono[i4] = false;
                omoVarArr[i3] = null;
            }
        }
        boolean z = !this.oon ? j == 0 : i != 0;
        for (int i5 = 0; i5 < omVarArr.length; i5++) {
            if (omoVarArr[i5] == null && (omVar = omVarArr[i5]) != null) {
                com.thinkup.basead.exoplayer.mn.o.m(omVar.on() == 1);
                com.thinkup.basead.exoplayer.mn.o.m(omVar.m(0) == 0);
                int iO = this.omn.o(omVar.om());
                com.thinkup.basead.exoplayer.mn.o.m(!this.ono[iO]);
                this.omm++;
                this.ono[iO] = true;
                omoVarArr[i5] = new o0(iO);
                zArr2[i5] = true;
                if (!z) {
                    om0 om0Var = this.o0m[iO];
                    om0Var.mo();
                    z = om0Var.o(j, true) == -1 && om0Var.oo() != 0;
                }
            }
        }
        if (this.omm == 0) {
            this.mo0 = false;
            this.om0 = false;
            if (this.mm.o()) {
                om0[] om0VarArr = this.o0m;
                int length = om0VarArr.length;
                while (i2 < length) {
                    om0VarArr[i2].mm();
                    i2++;
                }
                this.mm.m();
            } else {
                om0[] om0VarArr2 = this.o0m;
                int length2 = om0VarArr2.length;
                while (i2 < length2) {
                    om0VarArr2[i2].o();
                    i2++;
                }
            }
        } else if (z) {
            j = m(j);
            while (i2 < omoVarArr.length) {
                if (omoVarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.oon = true;
        return j;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o(long j, boolean z) {
        int length = this.o0m.length;
        for (int i = 0; i < length; i++) {
            this.o0m[i].o(j, z, this.ono[i]);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long o(long j, com.thinkup.basead.exoplayer.ono onoVar) {
        if (!this.o0o.o()) {
            return 0L;
        }
        mn.o oVarO = this.o0o.o(j);
        return com.thinkup.basead.exoplayer.mn.m00.o(j, onoVar, oVarO.o.m, oVarO.m.m);
    }

    public final boolean o(int i) {
        if (mm()) {
            return false;
        }
        return this.mom || this.o0m[i].n();
    }

    public final int o(int i, com.thinkup.basead.exoplayer.nm nmVar, com.thinkup.basead.exoplayer.n.oo ooVar, boolean z) {
        if (mm()) {
            return -3;
        }
        int iO = this.o0m[i].o(nmVar, ooVar, z, this.mom, this.m0m);
        if (iO == -4) {
            m(i);
            return iO;
        }
        if (iO == -3) {
            n(i);
        }
        return iO;
    }

    public final int o(int i, long j) {
        int iMn = 0;
        if (mm()) {
            return 0;
        }
        om0 om0Var = this.o0m[i];
        if (this.mom && j > om0Var.on()) {
            iMn = om0Var.mn();
        } else {
            int iO = om0Var.o(j, true);
            if (iO != -1) {
                iMn = iO;
            }
        }
        if (iMn > 0) {
            m(i);
            return iMn;
        }
        n(i);
        return iMn;
    }

    private void o(o oVar, long j, long j2) {
        if (this.on0 == -9223372036854775807L) {
            long jNm = nm();
            long j3 = jNm == Long.MIN_VALUE ? 0L : jNm + 10000;
            this.on0 = j3;
            this.om.o(j3, this.o0o.o());
        }
        this.oo.o(oVar.mm, 1, -1, null, 0, null, oVar.mo, this.on0, j, j2, oVar.n0);
        o(oVar);
        this.mom = true;
        this.o00.o((o0m.o) this);
    }

    private void o(o oVar, long j, long j2, boolean z) {
        this.oo.m(oVar.mm, 1, -1, null, 0, null, oVar.mo, this.on0, j, j2, oVar.n0);
        if (z) {
            return;
        }
        o(oVar);
        for (om0 om0Var : this.o0m) {
            om0Var.o();
        }
        if (this.omm > 0) {
            this.o00.o((o0m.o) this);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oo.on
    public final com.thinkup.basead.exoplayer.oo.no o(int i, int i2) {
        int length = this.o0m.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (this.o0n[i3] == i) {
                return this.o0m[i3];
            }
        }
        om0 om0Var = new om0(this.on);
        om0Var.o(this);
        int i4 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.o0n, i4);
        this.o0n = iArrCopyOf;
        iArrCopyOf[length] = i;
        om0[] om0VarArr = (om0[]) Arrays.copyOf(this.o0m, i4);
        this.o0m = om0VarArr;
        om0VarArr[length] = om0Var;
        return om0Var;
    }

    @Override // com.thinkup.basead.exoplayer.oo.on
    public final void o(com.thinkup.basead.exoplayer.oo.mn mnVar) {
        this.o0o = mnVar;
        this.nn.post(this.no);
    }

    private void o(o oVar) {
        if (this.m0o == -1) {
            this.m0o = oVar.mn;
        }
    }

    private boolean o(o oVar, int i) {
        com.thinkup.basead.exoplayer.oo.mn mnVar;
        if (this.m0o == -1 && ((mnVar = this.o0o) == null || mnVar.m() == -9223372036854775807L)) {
            if (this.ooo && !mm()) {
                this.mo0 = true;
                return false;
            }
            this.om0 = this.ooo;
            this.m0m = 0L;
            this.moo = 0;
            for (om0 om0Var : this.o0m) {
                om0Var.o();
            }
            oVar.o(0L, 0L);
            return true;
        }
        this.moo = i;
        return true;
    }

    private static boolean o(IOException iOException) {
        return iOException instanceof m0o;
    }

    private int o(o oVar, long j, long j2, IOException iOException) {
        com.thinkup.basead.exoplayer.oo.mn mnVar;
        boolean z = iOException instanceof m0o;
        this.oo.o(oVar.mm, 1, -1, null, 0, null, oVar.mo, this.on0, j, j2, oVar.n0, iOException, z);
        o(oVar);
        if (z) {
            return 3;
        }
        int iNo = no();
        boolean z2 = iNo > this.moo;
        if (this.m0o == -1 && ((mnVar = this.o0o) == null || mnVar.m() == -9223372036854775807L)) {
            if (this.ooo && !mm()) {
                this.mo0 = true;
                return 2;
            }
            this.om0 = this.ooo;
            this.m0m = 0L;
            this.moo = 0;
            for (om0 om0Var : this.o0m) {
                om0Var.o();
            }
            oVar.o(0L, 0L);
        } else {
            this.moo = iNo;
        }
        return z2 ? 1 : 0;
    }

    public static /* synthetic */ void o(nm nmVar) {
        if (nmVar.mon || nmVar.ooo || nmVar.o0o == null || !nmVar.oo0) {
            return;
        }
        for (om0 om0Var : nmVar.o0m) {
            if (om0Var.om() == null) {
                return;
            }
        }
        nmVar.n0.m();
        int length = nmVar.o0m.length;
        onn[] onnVarArr = new onn[length];
        nmVar.onm = new boolean[length];
        nmVar.ono = new boolean[length];
        nmVar.onn = new boolean[length];
        nmVar.on0 = nmVar.o0o.m();
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                break;
            }
            com.thinkup.basead.exoplayer.no noVarOm = nmVar.o0m[i].om();
            onnVarArr[i] = new onn(noVarOm);
            String str = noVarOm.m0;
            if (!com.thinkup.basead.exoplayer.mn.nn.m(str) && !com.thinkup.basead.exoplayer.mn.nn.o(str)) {
                z = false;
            }
            nmVar.onm[i] = z;
            nmVar.m00 = z | nmVar.m00;
            i++;
        }
        nmVar.omn = new m00(onnVarArr);
        if (nmVar.o0 == -1 && nmVar.m0o == -1 && nmVar.o0o.m() == -9223372036854775807L) {
            nmVar.oom = 6;
        }
        nmVar.ooo = true;
        nmVar.om.o(nmVar.on0, nmVar.o0o.o());
        nmVar.o00.o((o0m) nmVar);
    }
}
