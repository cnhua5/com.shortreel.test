package com.thinkup.basead.exoplayer;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.o.o;

/* loaded from: classes7.dex */
public abstract class onn {
    public static final onn o = new onn() { // from class: com.thinkup.basead.exoplayer.onn.1
        @Override // com.thinkup.basead.exoplayer.onn
        public final int m() {
            return 0;
        }

        @Override // com.thinkup.basead.exoplayer.onn
        public final int n() {
            return 0;
        }

        @Override // com.thinkup.basead.exoplayer.onn
        public final int o(Object obj) {
            return -1;
        }

        @Override // com.thinkup.basead.exoplayer.onn
        public final m o(int i, m mVar, boolean z, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.thinkup.basead.exoplayer.onn
        public final o o(int i, o oVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }
    };

    public static final class o {
        public Object m;
        public int n;
        public Object o;
        public long o0;
        private com.thinkup.basead.exoplayer.m0.o.o om;
        private long oo;

        private long om() {
            return this.o0;
        }

        private long oo() {
            return com.thinkup.basead.exoplayer.m.o(this.o0);
        }

        public final long m() {
            return this.oo;
        }

        public final int n() {
            return this.om.on;
        }

        public final o o(Object obj, Object obj2, long j, long j2) {
            return o(obj, obj2, 0, j, j2, com.thinkup.basead.exoplayer.m0.o.o.om);
        }

        public final int o0(int i) {
            return this.om.mo[i].o;
        }

        public final int m(int i) {
            return this.om.mo[i].o(-1);
        }

        public final boolean n(int i) {
            return !this.om.mo[i].o();
        }

        public final o o(Object obj, Object obj2, int i, long j, long j2, com.thinkup.basead.exoplayer.m0.o.o oVar) {
            this.o = obj;
            this.m = obj2;
            this.n = i;
            this.o0 = j;
            this.oo = j2;
            this.om = oVar;
            return this;
        }

        public final long o0() {
            return this.om.mm;
        }

        public final long n(int i, int i2) {
            o.C0465o c0465o = this.om.mo[i];
            if (c0465o.o != -1) {
                return c0465o.o0[i2];
            }
            return -9223372036854775807L;
        }

        public final int m(long j) {
            com.thinkup.basead.exoplayer.m0.o.o oVar = this.om;
            int i = 0;
            while (true) {
                long[] jArr = oVar.m0;
                if (i >= jArr.length) {
                    break;
                }
                long j2 = jArr[i];
                if (j2 == Long.MIN_VALUE || (j < j2 && oVar.mo[i].o())) {
                    break;
                }
                i++;
            }
            if (i < oVar.m0.length) {
                return i;
            }
            return -1;
        }

        public final boolean m(int i, int i2) {
            o.C0465o c0465o = this.om.mo[i];
            return (c0465o.o == -1 || c0465o.n[i2] == 0) ? false : true;
        }

        public final long o() {
            return com.thinkup.basead.exoplayer.m.o(this.oo);
        }

        public final long o(int i) {
            return this.om.m0[i];
        }

        public final int o(int i, int i2) {
            return this.om.mo[i].o(i2);
        }

        public final int o(long j) {
            com.thinkup.basead.exoplayer.m0.o.o oVar = this.om;
            int length = oVar.m0.length - 1;
            while (length >= 0) {
                long j2 = oVar.m0[length];
                if (j2 != Long.MIN_VALUE && j2 <= j) {
                    break;
                }
                length--;
            }
            if (length < 0 || !oVar.mo[length].o()) {
                return -1;
            }
            return length;
        }
    }

    public abstract int m();

    public int m(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == m(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == m(z) ? o(z) : i - 1;
        }
        throw new IllegalStateException();
    }

    public abstract int n();

    public abstract int o(Object obj);

    public abstract m o(int i, m mVar, boolean z, long j);

    public abstract o o(int i, o oVar, boolean z);

    public final boolean o() {
        return m() == 0;
    }

    public int o(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == o(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == o(z) ? m(z) : i + 1;
        }
        throw new IllegalStateException();
    }

    public int m(boolean z) {
        return o() ? -1 : 0;
    }

    public final boolean m(int i, o oVar, m mVar, int i2, boolean z) {
        return o(i, oVar, mVar, i2, z) == -1;
    }

    public int o(boolean z) {
        if (o()) {
            return -1;
        }
        return m() - 1;
    }

    private m o(int i, m mVar) {
        return o(i, mVar, false);
    }

    public final m o(int i, m mVar, boolean z) {
        return o(i, mVar, z, 0L);
    }

    public final Pair<Integer, Long> o(m mVar, o oVar, int i, long j) {
        return o(mVar, oVar, i, j, 0L);
    }

    public static final class m {
        public long m;
        public long m0;
        public long mm;
        public long mo;
        public long n;

        @Nullable
        public Object o;
        public boolean o0;
        public int om;
        public int on;
        public boolean oo;

        private long m() {
            return this.m0;
        }

        private long n() {
            return com.thinkup.basead.exoplayer.m.o(this.mo);
        }

        private long o0() {
            return this.mo;
        }

        private long om() {
            return this.mm;
        }

        private long oo() {
            return com.thinkup.basead.exoplayer.m.o(this.mm);
        }

        public final m o(@Nullable Object obj, long j, long j2, boolean z, boolean z2, long j3, long j4, long j5) {
            this.o = obj;
            this.m = j;
            this.n = j2;
            this.o0 = z;
            this.oo = z2;
            this.m0 = j3;
            this.mo = j4;
            this.om = 0;
            this.on = 0;
            this.mm = j5;
            return this;
        }

        private long o() {
            return com.thinkup.basead.exoplayer.m.o(this.m0);
        }
    }

    public final Pair<Integer, Long> o(m mVar, o oVar, int i, long j, long j2) {
        com.thinkup.basead.exoplayer.mn.o.o(i, m());
        o(i, mVar, false, j2);
        if (j == -9223372036854775807L) {
            j = mVar.m0;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = mVar.om;
        long j3 = mVar.mm + j;
        long j4 = o(i2, oVar, false).o0;
        while (j4 != -9223372036854775807L && j3 >= j4 && i2 < mVar.on) {
            j3 -= j4;
            i2++;
            j4 = o(i2, oVar, false).o0;
        }
        return Pair.create(Integer.valueOf(i2), Long.valueOf(j3));
    }

    private o o(int i, o oVar) {
        return o(i, oVar, false);
    }

    public final int o(int i, o oVar, m mVar, int i2, boolean z) {
        int i3 = o(i, oVar, false).n;
        if (o(i3, mVar, false).on != i) {
            return i + 1;
        }
        int iO = o(i3, i2, z);
        if (iO == -1) {
            return -1;
        }
        return o(iO, mVar, false).om;
    }
}
