package com.thinkup.basead.exoplayer.mo;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.onn;
import com.thinkup.basead.exoplayer.no;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class m implements om {
    private final long[] m;
    protected final int m0;
    protected final int[] mo;
    private int n;
    private final no[] o;
    protected final onn on;

    public static final class o implements Comparator<no> {
        private o() {
        }

        private static int o(no noVar, no noVar2) {
            return noVar2.o0 - noVar.o0;
        }

        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(no noVar, no noVar2) {
            return noVar2.o0 - noVar.o0;
        }

        public /* synthetic */ o(byte b) {
            this();
        }
    }

    public m(onn onnVar, int... iArr) {
        int i = 0;
        byte b = 0;
        com.thinkup.basead.exoplayer.mn.o.m(iArr.length > 0);
        this.on = (onn) com.thinkup.basead.exoplayer.mn.o.o(onnVar);
        int length = iArr.length;
        this.m0 = length;
        this.o = new no[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.o[i2] = onnVar.o(iArr[i2]);
        }
        Arrays.sort(this.o, new o(b == true ? 1 : 0));
        this.mo = new int[this.m0];
        while (true) {
            int i3 = this.m0;
            if (i >= i3) {
                this.m = new long[i3];
                return;
            } else {
                this.mo[i] = onnVar.o(this.o[i]);
                i++;
            }
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            m mVar = (m) obj;
            if (this.on == mVar.on && Arrays.equals(this.mo, mVar.mo)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.n == 0) {
            this.n = (System.identityHashCode(this.on) * 31) + Arrays.hashCode(this.mo);
        }
        return this.n;
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final int m(int i) {
        return this.mo[i];
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final no m0() {
        return this.o[m()];
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final int mo() {
        return this.mo[m()];
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final int n(int i) {
        for (int i2 = 0; i2 < this.m0; i2++) {
            if (this.mo[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public void o() {
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final onn om() {
        return this.on;
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final int on() {
        return this.mo.length;
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final void oo() {
    }

    public final boolean m(int i, long j) {
        return this.m[i] > j;
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public void o(float f) {
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final no o(int i) {
        return this.o[i];
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final int o(no noVar) {
        for (int i = 0; i < this.m0; i++) {
            if (this.o[i] == noVar) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public int o(long j, List<? extends com.thinkup.basead.exoplayer.m0.m.mo> list) {
        return list.size();
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final boolean o(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zM = m(i, jElapsedRealtime);
        int i2 = 0;
        while (i2 < this.m0 && !zM) {
            zM = (i2 == i || m(i2, jElapsedRealtime)) ? false : true;
            i2++;
        }
        if (!zM) {
            return false;
        }
        long[] jArr = this.m;
        jArr[i] = Math.max(jArr[i], jElapsedRealtime + j);
        return true;
    }
}
