package com.thinkup.core.common.no.o;

import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: classes7.dex */
public final class n {
    private static volatile n o;
    private volatile mo[] n;
    private volatile mn o0 = null;
    private mo oo = null;
    private final mm<String, n0[]> m = new mm<>();

    private n() {
    }

    private synchronized void n() {
        this.m.clear();
    }

    public static n o() {
        if (o == null) {
            synchronized (n.class) {
                try {
                    if (o == null) {
                        o = new n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    public final synchronized boolean m() {
        if (this.n != null) {
            if (this.n.length > 0) {
                return true;
            }
        }
        return false;
    }

    private static String[] m(n0[] n0VarArr) {
        if (n0VarArr == null || n0VarArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(n0VarArr.length);
        for (n0 n0Var : n0VarArr) {
            arrayList.add(n0Var.on);
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.thinkup.core.common.no.o.n0[] n(com.thinkup.core.common.no.o.m0 r15) throws java.net.UnknownHostException {
        /*
            r14 = this;
            com.thinkup.core.common.no.o.mm<java.lang.String, com.thinkup.core.common.no.o.n0[]> r0 = r14.m
            java.lang.String r1 = r15.o
            java.lang.Object r0 = r0.get(r1)
            com.thinkup.core.common.no.o.n0[] r0 = (com.thinkup.core.common.no.o.n0[]) r0
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L49
            int r3 = r0.length
            if (r3 != 0) goto L12
            goto L49
        L12:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r0.length
            r3.<init>(r4)
            int r4 = r0.length
            r5 = r1
        L1a:
            if (r5 >= r4) goto L43
            r6 = r0[r5]
            if (r6 == 0) goto L40
            java.lang.String r7 = r6.on
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 != 0) goto L40
            long r7 = java.lang.System.currentTimeMillis()
            r9 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 / r9
            int r9 = r6.mo
            r10 = -1
            if (r9 == r10) goto L3d
            long r10 = r6.mm
            long r12 = (long) r9
            long r10 = r10 + r12
            int r7 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r7 > 0) goto L3d
            goto L40
        L3d:
            r3.add(r6)
        L40:
            int r5 = r5 + 1
            goto L1a
        L43:
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L4b
        L49:
            r3 = r2
            goto L57
        L4b:
            int r4 = r3.size()
            com.thinkup.core.common.no.o.n0[] r4 = new com.thinkup.core.common.no.o.n0[r4]
            java.lang.Object[] r3 = r3.toArray(r4)
            com.thinkup.core.common.no.o.n0[] r3 = (com.thinkup.core.common.no.o.n0[]) r3
        L57:
            if (r3 == 0) goto L5d
            int r4 = r3.length
            if (r4 <= 0) goto L5d
            return r3
        L5d:
            com.thinkup.core.common.no.o.mo[] r3 = r14.n
            if (r3 == 0) goto Lbf
            com.thinkup.core.common.no.o.mo[] r3 = r14.n
            int r3 = r3.length
            if (r3 == 0) goto Lbf
            com.thinkup.core.common.no.o.mo[] r3 = r14.n
            int r4 = r3.length
        L69:
            if (r1 >= r4) goto L7d
            r5 = r3[r1]
            com.thinkup.core.common.no.o.n0[] r0 = r5.o(r15)     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L7a
            int r6 = r0.length     // Catch: java.lang.Exception -> L79
            if (r6 <= 0) goto L7a
            r14.oo = r5     // Catch: java.lang.Exception -> L79
            goto L7d
        L79:
            r2 = move-exception
        L7a:
            int r1 = r1 + 1
            goto L69
        L7d:
            if (r0 == 0) goto L9a
            int r1 = r0.length
            if (r1 != 0) goto L83
            goto L9a
        L83:
            com.thinkup.core.common.no.o.n0[] r0 = o(r0)
            int r1 = r0.length
            if (r1 == 0) goto L92
            com.thinkup.core.common.no.o.mm<java.lang.String, com.thinkup.core.common.no.o.n0[]> r1 = r14.m
            java.lang.String r15 = r15.o
            r1.put(r15, r0)
            return r0
        L92:
            java.net.UnknownHostException r15 = new java.net.UnknownHostException
            java.lang.String r0 = "no A/AAAA records"
            r15.<init>(r0)
            throw r15
        L9a:
            java.net.UnknownHostException r0 = new java.net.UnknownHostException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r15 = r15.o
            r1.append(r15)
            java.lang.String r15 = " "
            r1.append(r15)
            if (r2 == 0) goto Lb2
            java.lang.String r15 = r2.getMessage()
            goto Lb4
        Lb2:
            java.lang.String r15 = ""
        Lb4:
            r1.append(r15)
            java.lang.String r15 = r1.toString()
            r0.<init>(r15)
            throw r0
        Lbf:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "no resolver"
            r15.<init>(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.o.n.n(com.thinkup.core.common.no.o.m0):com.thinkup.core.common.no.o.n0[]");
    }

    public final synchronized void o(mn mnVar, mo[] moVarArr) {
        if (mnVar == null) {
            try {
                mnVar = mn.mm;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.o0 = mnVar;
        this.n = moVarArr;
    }

    private n0[] m(String str) {
        return m(new m0(str));
    }

    private n0[] m(m0 m0Var) throws IOException {
        if (m0Var != null) {
            String str = m0Var.o;
            if (str != null && !str.trim().isEmpty()) {
                if (o(m0Var.o)) {
                    return new n0[]{new n0(m0Var.o, 1, -1, new Date().getTime(), 0, "")};
                }
                return n(m0Var);
            }
            throw new IllegalArgumentException("empty domain " + m0Var.o);
        }
        throw new IOException("null domain");
    }

    private static n0[] o(n0[] n0VarArr) {
        ArrayList arrayList = new ArrayList(n0VarArr.length);
        for (n0 n0Var : n0VarArr) {
            if (n0Var != null && (n0Var.o() || n0Var.m())) {
                arrayList.add(n0Var);
            }
        }
        return (n0[]) arrayList.toArray(new n0[arrayList.size()]);
    }

    private static boolean o(String str) {
        if (str == null || str.length() < 7 || str.length() > 15 || str.contains("-")) {
            return false;
        }
        try {
            int iIndexOf = str.indexOf(46);
            if (iIndexOf != -1 && Integer.parseInt(str.substring(0, iIndexOf)) > 255) {
                return false;
            }
            int i = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(46, i);
            if (iIndexOf2 != -1 && Integer.parseInt(str.substring(i, iIndexOf2)) > 255) {
                return false;
            }
            int i2 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(46, i2);
            if (iIndexOf3 != -1 && Integer.parseInt(str.substring(i2, iIndexOf3)) > 255 && Integer.parseInt(str.substring(iIndexOf3 + 1, str.length() - 1)) > 255) {
                if (str.charAt(str.length() - 1) != '.') {
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized com.thinkup.core.common.no.o.no o(com.thinkup.core.common.no.o.m0 r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            com.thinkup.core.common.no.o.n0[] r7 = r6.m(r7)     // Catch: java.lang.Throwable -> L21
            r0 = 0
            r1 = 0
            if (r7 == 0) goto L29
            int r2 = r7.length     // Catch: java.lang.Throwable -> L21
            if (r2 != 0) goto Ld
            goto L29
        Ld:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L21
            int r3 = r7.length     // Catch: java.lang.Throwable -> L21
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L21
            int r3 = r7.length     // Catch: java.lang.Throwable -> L21
            r4 = r0
        L15:
            if (r4 >= r3) goto L23
            r5 = r7[r4]     // Catch: java.lang.Throwable -> L21
            java.lang.String r5 = r5.on     // Catch: java.lang.Throwable -> L21
            r2.add(r5)     // Catch: java.lang.Throwable -> L21
            int r4 = r4 + 1
            goto L15
        L21:
            r7 = move-exception
            goto L59
        L23:
            int r7 = r2.size()     // Catch: java.lang.Throwable -> L21
            if (r7 != 0) goto L2b
        L29:
            r7 = r1
            goto L37
        L2b:
            int r7 = r2.size()     // Catch: java.lang.Throwable -> L21
            java.lang.String[] r7 = new java.lang.String[r7]     // Catch: java.lang.Throwable -> L21
            java.lang.Object[] r7 = r2.toArray(r7)     // Catch: java.lang.Throwable -> L21
            java.lang.String[] r7 = (java.lang.String[]) r7     // Catch: java.lang.Throwable -> L21
        L37:
            if (r7 == 0) goto L57
            int r2 = r7.length     // Catch: java.lang.Throwable -> L21
            if (r2 != 0) goto L3d
            goto L57
        L3d:
            int r1 = r7.length     // Catch: java.lang.Throwable -> L21
            java.net.InetAddress[] r1 = new java.net.InetAddress[r1]     // Catch: java.lang.Throwable -> L21
        L40:
            int r2 = r7.length     // Catch: java.lang.Throwable -> L21
            if (r0 >= r2) goto L4e
            r2 = r7[r0]     // Catch: java.lang.Throwable -> L21
            java.net.InetAddress r2 = java.net.InetAddress.getByName(r2)     // Catch: java.lang.Throwable -> L21
            r1[r0] = r2     // Catch: java.lang.Throwable -> L21
            int r0 = r0 + 1
            goto L40
        L4e:
            com.thinkup.core.common.no.o.no r7 = new com.thinkup.core.common.no.o.no     // Catch: java.lang.Throwable -> L21
            com.thinkup.core.common.no.o.mo r0 = r6.oo     // Catch: java.lang.Throwable -> L21
            r7.<init>(r1, r0)     // Catch: java.lang.Throwable -> L21
            monitor-exit(r6)
            return r7
        L57:
            monitor-exit(r6)
            return r1
        L59:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L21
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.o.n.o(com.thinkup.core.common.no.o.m0):com.thinkup.core.common.no.o.no");
    }

    private static n0[] n(n0[] n0VarArr) {
        if (n0VarArr == null || n0VarArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(n0VarArr.length);
        for (n0 n0Var : n0VarArr) {
            if (n0Var != null && !TextUtils.isEmpty(n0Var.on)) {
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                int i = n0Var.mo;
                if (i == -1 || n0Var.mm + i > jCurrentTimeMillis) {
                    arrayList.add(n0Var);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (n0[]) arrayList.toArray(new n0[arrayList.size()]);
    }
}
