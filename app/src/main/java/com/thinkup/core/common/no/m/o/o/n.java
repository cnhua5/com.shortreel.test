package com.thinkup.core.common.no.m.o.o;

import com.mbridge.msdk.foundation.download.Command;
import com.thinkup.core.common.no.m.m00;
import com.thinkup.core.common.no.m.onm;
import com.thinkup.core.common.no.m.ooo;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class n {
    public final m00 m;
    public final onm o;

    public static class o {
        final onm m;
        private Date m0;
        private long mm;
        private String mn;
        private long mo;
        final m00 n;
        private int n0;
        final long o;
        private Date o0;
        private Date om;
        private String on;
        private String oo;

        public o(long j, onm onmVar, m00 m00Var) {
            this.n0 = -1;
            this.o = j;
            this.m = onmVar;
            this.n = m00Var;
            if (m00Var != null) {
                this.mo = m00Var.n0();
                this.mm = m00Var.no();
                ooo oooVarOm = m00Var.om();
                int iO = oooVarOm.o();
                for (int i = 0; i < iO; i++) {
                    String strO = oooVarOm.o(i);
                    String strM = oooVarOm.m(i);
                    if ("Date".equalsIgnoreCase(strO)) {
                        this.o0 = com.thinkup.core.common.no.m.o.n.o0.o(strM);
                        this.oo = strM;
                    } else if ("Expires".equalsIgnoreCase(strO)) {
                        this.m0 = com.thinkup.core.common.no.m.o.n.o0.o(strM);
                    } else if ("Last-Modified".equalsIgnoreCase(strO)) {
                        this.om = com.thinkup.core.common.no.m.o.n.o0.o(strM);
                        this.on = strM;
                    } else if (Command.HTTP_HEADER_ETAG.equalsIgnoreCase(strO)) {
                        this.mn = strM;
                    } else if ("Age".equalsIgnoreCase(strO)) {
                        this.n0 = com.thinkup.core.common.no.m.o.n.oo.m(strM, -1);
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private com.thinkup.core.common.no.m.o.o.n m() {
            /*
                Method dump skipped, instructions count: 453
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.o.n.o.m():com.thinkup.core.common.no.m.o.o.n");
        }

        private long n() {
            if (this.n.mn().n() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.n());
            }
            if (this.m0 != null) {
                Date date = this.o0;
                long time = this.m0.getTime() - (date != null ? date.getTime() : this.mm);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.om != null && this.n.o().o().mn() == null) {
                Date date2 = this.o0;
                long time2 = (date2 != null ? date2.getTime() : this.mo) - this.om.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
            }
            return 0L;
        }

        private static boolean o(onm onmVar) {
            return (onmVar.o("If-Modified-Since") == null && onmVar.o("If-None-Match") == null) ? false : true;
        }

        private long o0() {
            Date date = this.o0;
            long jMax = date != null ? Math.max(0L, this.mm - date.getTime()) : 0L;
            int i = this.n0;
            if (i != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
            }
            long j = this.mm;
            return jMax + (j - this.mo) + (this.o - j);
        }

        private boolean oo() {
            return this.n.mn().n() == -1 && this.m0 == null;
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x017d  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x01c1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.thinkup.core.common.no.m.o.o.n o() {
            /*
                Method dump skipped, instructions count: 478
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.o.n.o.o():com.thinkup.core.common.no.m.o.o.n");
        }
    }

    public n(onm onmVar, m00 m00Var) {
        this.o = onmVar;
        this.m = m00Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.mn().o0() == false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean o(com.thinkup.core.common.no.m.m00 r3, com.thinkup.core.common.no.m.onm r4) {
        /*
            int r0 = r3.n()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L59
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L59
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L59
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L59
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L59
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L59
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L59
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L59
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L59
            switch(r0) {
                case 300: goto L59;
                case 301: goto L59;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L58
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.o(r0)
            if (r0 != 0) goto L59
            com.thinkup.core.common.no.m.o0 r0 = r3.mn()
            int r0 = r0.n()
            r1 = -1
            if (r0 != r1) goto L59
            com.thinkup.core.common.no.m.o0 r0 = r3.mn()
            boolean r0 = r0.oo()
            if (r0 != 0) goto L59
            com.thinkup.core.common.no.m.o0 r0 = r3.mn()
            boolean r0 = r0.o0()
            if (r0 != 0) goto L59
        L58:
            return r2
        L59:
            com.thinkup.core.common.no.m.o0 r3 = r3.mn()
            boolean r3 = r3.m()
            if (r3 != 0) goto L6f
            com.thinkup.core.common.no.m.o0 r3 = r4.om()
            boolean r3 = r3.m()
            if (r3 != 0) goto L6f
            r3 = 1
            return r3
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.o.n.o(com.thinkup.core.common.no.m.m00, com.thinkup.core.common.no.m.onm):boolean");
    }
}
