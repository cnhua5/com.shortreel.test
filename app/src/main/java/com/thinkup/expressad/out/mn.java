package com.thinkup.expressad.out;

/* loaded from: classes7.dex */
public final class mn {

    public interface m {
        void m();

        void n();

        void o();

        void o0();

        void oo();
    }

    public interface n {
        void m(com.thinkup.expressad.out.oo ooVar);

        void m(com.thinkup.expressad.out.oo ooVar, String str);

        boolean m();

        void n();

        void n(com.thinkup.expressad.out.oo ooVar);

        void o(com.thinkup.expressad.foundation.o0.o0 o0Var, String str);

        void o(com.thinkup.expressad.out.oo ooVar);

        void o(com.thinkup.expressad.out.oo ooVar, String str);

        void o0(com.thinkup.expressad.out.oo ooVar);
    }

    public interface o {
        void o();
    }

    public static class o0 {
        private int m;
        private int o;

        private o0(int i, int i2) {
            this.o = i;
            this.m = i2;
        }

        private int m() {
            return this.m;
        }

        private int o() {
            return this.o;
        }

        private void m(int i) {
            this.m = i;
        }

        private void o(int i) {
            this.o = i;
        }
    }

    public interface oo extends n {
        void o();
    }
}
