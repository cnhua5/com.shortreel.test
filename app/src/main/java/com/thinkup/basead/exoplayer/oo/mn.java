package com.thinkup.basead.exoplayer.oo;

import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public interface mn {

    public static final class m implements mn {
        private final o m;
        private final long o;

        private m(long j) {
            this(j, 0L);
        }

        @Override // com.thinkup.basead.exoplayer.oo.mn
        public final long m() {
            return this.o;
        }

        @Override // com.thinkup.basead.exoplayer.oo.mn
        public final boolean o() {
            return false;
        }

        public m(long j, long j2) {
            this.o = j;
            this.m = new o(j2 == 0 ? n0.o : new n0(0L, j2));
        }

        @Override // com.thinkup.basead.exoplayer.oo.mn
        public final o o(long j) {
            return this.m;
        }
    }

    public static final class o {
        public final n0 m;
        public final n0 o;

        public o(n0 n0Var) {
            this(n0Var, n0Var);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && o.class == obj.getClass()) {
                o oVar = (o) obj;
                if (this.o.equals(oVar.o) && this.m.equals(oVar.m)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (this.o.hashCode() * 31) + this.m.hashCode();
        }

        public final String toString() {
            String str;
            StringBuilder sb = new StringBuilder("[");
            sb.append(this.o);
            if (this.o.equals(this.m)) {
                str = "";
            } else {
                str = ", " + this.m;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public o(n0 n0Var, n0 n0Var2) {
            this.o = (n0) com.thinkup.basead.exoplayer.mn.o.o(n0Var);
            this.m = (n0) com.thinkup.basead.exoplayer.mn.o.o(n0Var2);
        }
    }

    long m();

    o o(long j);

    boolean o();
}
