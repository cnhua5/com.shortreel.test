package com.thinkup.core.common.no.m;

import com.applovin.shadow.okhttp3.HttpUrl;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class o0n extends onn {
    private static final om0 o = om0.o("application/x-www-form-urlencoded");
    private final List<String> m;
    private final List<String> n;

    public static final class o {
        private final List<String> m;
        private final Charset n;
        private final List<String> o;

        public o() {
            this(null);
        }

        private o m(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str2 == null) {
                throw new NullPointerException("value == null");
            }
            this.o.add(oom.o(str, HttpUrl.FORM_ENCODE_SET, true, this.n));
            this.m.add(oom.o(str2, HttpUrl.FORM_ENCODE_SET, true, this.n));
            return this;
        }

        private o o(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str2 == null) {
                throw new NullPointerException("value == null");
            }
            this.o.add(oom.o(str, HttpUrl.FORM_ENCODE_SET, false, this.n));
            this.m.add(oom.o(str2, HttpUrl.FORM_ENCODE_SET, false, this.n));
            return this;
        }

        private o(Charset charset) {
            this.o = new ArrayList();
            this.m = new ArrayList();
            this.n = charset;
        }

        private o0n o() {
            return new o0n(this.o, this.m);
        }
    }

    public o0n(List<String> list, List<String> list2) {
        this.m = com.thinkup.core.common.no.m.o.n.o(list);
        this.n = com.thinkup.core.common.no.m.o.n.o(list2);
    }

    private int n() {
        return this.m.size();
    }

    private String o(int i) {
        return this.m.get(i);
    }

    private String o0(int i) {
        return oom.o(this.n.get(i), true);
    }

    @Override // com.thinkup.core.common.no.m.onn
    public final long m() {
        return o((com.thinkup.core.common.no.n.o0) null, true);
    }

    private String m(int i) {
        return oom.o(this.m.get(i), true);
    }

    private String n(int i) {
        return this.n.get(i);
    }

    @Override // com.thinkup.core.common.no.m.onn
    public final om0 o() {
        return o;
    }

    @Override // com.thinkup.core.common.no.m.onn
    public final void o(com.thinkup.core.common.no.n.o0 o0Var) {
        o(o0Var, false);
    }

    private long o(com.thinkup.core.common.no.n.o0 o0Var, boolean z) {
        com.thinkup.core.common.no.n.n nVarN;
        if (z) {
            nVarN = new com.thinkup.core.common.no.n.n();
        } else {
            nVarN = o0Var.n();
        }
        int size = this.m.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                nVarN.n0(38);
            }
            nVarN.m(this.m.get(i));
            nVarN.n0(61);
            nVarN.m(this.n.get(i));
        }
        if (!z) {
            return 0L;
        }
        long jM = nVarN.m();
        nVarN.omm();
        return jM;
    }
}
