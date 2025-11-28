package com.thinkup.core.common.o0m.o;

import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes7.dex */
final class m {

    /* renamed from: com.thinkup.core.common.o0m.o.m$m, reason: collision with other inner class name */
    public static abstract class AbstractC0544m {
        int o;

        public abstract byte o();

        public abstract boolean o(AbstractC0544m abstractC0544m);
    }

    public static class m0 extends mm {
        com.thinkup.core.common.o0m.o.o.m m;

        public m0(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final byte o() {
            return (byte) 8;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final boolean o(AbstractC0544m abstractC0544m) {
            return abstractC0544m.o() == 8 && Objects.equals(((m0) abstractC0544m).n, this.n);
        }
    }

    public static abstract class mm extends AbstractC0544m {
        Object n;
        int o0;
        boolean om;
        int oo;

        public mm(int i, int i2, Object obj, int i3, boolean z) {
            this.o0 = i;
            this.o = i2;
            this.n = obj;
            this.oo = i3;
            this.om = z;
        }
    }

    public static class mo extends mm {
        public mo(int i, int i2, String str, int i3, boolean z) {
            super(i, i2, str, i3, z);
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final byte o() {
            return (byte) 6;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final boolean o(AbstractC0544m abstractC0544m) {
            if (abstractC0544m.o() != 6) {
                return false;
            }
            mo moVar = (mo) abstractC0544m;
            return moVar.om == this.om && Objects.equals(moVar.n, this.n);
        }
    }

    public static class n extends AbstractC0544m {
        boolean m;

        public n(int i, boolean z) {
            this.o = i;
            this.m = z;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final byte o() {
            return (byte) 1;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final boolean o(AbstractC0544m abstractC0544m) {
            return abstractC0544m.o() == 1 && ((n) abstractC0544m).m == this.m;
        }
    }

    public static class o extends mm {
        public o(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final byte o() {
            return (byte) 7;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final boolean o(AbstractC0544m abstractC0544m) {
            if (abstractC0544m.o() != 7) {
                return false;
            }
            Object obj = ((o) abstractC0544m).n;
            Object obj2 = this.n;
            if (obj2 == obj) {
                return true;
            }
            if (obj2 != null && obj != null) {
                if (obj2 instanceof String) {
                    return obj2.equals(obj);
                }
                if ((obj2 instanceof byte[]) && (obj instanceof byte[])) {
                    return Arrays.equals((byte[]) obj2, (byte[]) obj);
                }
            }
            return false;
        }
    }

    public static class o0 extends AbstractC0544m {
        double m;

        public o0(int i, double d) {
            this.o = i;
            this.m = d;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final byte o() {
            return (byte) 5;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final boolean o(AbstractC0544m abstractC0544m) {
            return abstractC0544m.o() == 5 && ((o0) abstractC0544m).m == this.m;
        }
    }

    public static class om extends AbstractC0544m {
        int m;

        public om(int i, int i2) {
            this.o = i;
            this.m = i2;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final byte o() {
            return (byte) 2;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final boolean o(AbstractC0544m abstractC0544m) {
            return abstractC0544m.o() == 2 && ((om) abstractC0544m).m == this.m;
        }
    }

    public static class on extends AbstractC0544m {
        long m;

        public on(int i, long j) {
            this.o = i;
            this.m = j;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final byte o() {
            return (byte) 4;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final boolean o(AbstractC0544m abstractC0544m) {
            return abstractC0544m.o() == 4 && ((on) abstractC0544m).m == this.m;
        }
    }

    public static class oo extends AbstractC0544m {
        float m;

        public oo(int i, float f) {
            this.o = i;
            this.m = f;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final byte o() {
            return (byte) 3;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0544m
        public final boolean o(AbstractC0544m abstractC0544m) {
            return abstractC0544m.o() == 3 && ((oo) abstractC0544m).m == this.m;
        }
    }
}
