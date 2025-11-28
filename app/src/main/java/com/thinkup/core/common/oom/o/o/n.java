package com.thinkup.core.common.oom.o.o;

import com.thinkup.core.common.on.m0m;
import com.thinkup.core.common.oom.o.o;
import java.util.List;

/* loaded from: classes7.dex */
public class n {
    private static final long m = 3600000;
    private static final long n = 30000;
    private static final String o = "n";
    private volatile List<m0m> o0;

    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(com.thinkup.core.common.on.mo0 r6, com.thinkup.core.common.on.m0n r7, com.thinkup.core.common.on.m0o r8) {
        /*
            r5 = this;
            java.util.List<com.thinkup.core.common.on.m0m> r0 = r5.o0
            if (r0 != 0) goto L17
            monitor-enter(r5)
            java.util.List<com.thinkup.core.common.on.m0m> r0 = r5.o0     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto L13
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList     // Catch: java.lang.Throwable -> L11
            r0.<init>()     // Catch: java.lang.Throwable -> L11
            r5.o0 = r0     // Catch: java.lang.Throwable -> L11
            goto L13
        L11:
            r6 = move-exception
            goto L15
        L13:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L11
            goto L17
        L15:
            monitor-exit(r5)
            throw r6
        L17:
            java.lang.String r0 = r6.o()
            int r1 = r6.o0()
            java.util.List<com.thinkup.core.common.on.m0m> r2 = r5.o0
            com.thinkup.core.common.on.m0m r2 = o(r0, r2)
            int r3 = com.thinkup.core.common.oom.o.o.m.m
            if (r1 == r3) goto L6d
            int r3 = com.thinkup.core.common.oom.o.o.m.n
            if (r1 != r3) goto L76
            java.lang.String r1 = r6.oo()
            java.lang.String r7 = com.thinkup.core.common.oom.o.o0.o.o(r1, r7)
            r6.o(r7)
            boolean r6 = android.text.TextUtils.isEmpty(r7)
            if (r6 != 0) goto L6d
            java.util.List<com.thinkup.core.common.on.m0m> r6 = r5.o0
            r3 = 30000(0x7530, double:1.4822E-319)
            if (r2 == 0) goto L5e
            long r6 = r2.m()
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L52
            r0 = 2
            long r3 = r6 * r0
        L52:
            r6 = 3600000(0x36ee80, double:1.7786363E-317)
            int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r0 < 0) goto L5a
            r3 = r6
        L5a:
            r2.o(r3)
            goto L76
        L5e:
            int r7 = com.thinkup.core.common.oom.o.o.C0550o.m
            com.thinkup.core.common.on.m0m r7 = com.thinkup.core.common.on.m0m.o(r0, r7)
            r7.o(r3)
            if (r6 == 0) goto L76
            r6.add(r7)
            goto L76
        L6d:
            java.util.List<com.thinkup.core.common.on.m0m> r6 = r5.o0
            if (r2 == 0) goto L76
            if (r6 == 0) goto L76
            r6.remove(r2)
        L76:
            java.util.List<com.thinkup.core.common.on.m0m> r6 = r5.o0
            r8.m(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.oom.o.o.n.o(com.thinkup.core.common.on.mo0, com.thinkup.core.common.on.m0n, com.thinkup.core.common.on.m0o):void");
    }

    public final void o() {
        if (this.o0 != null) {
            this.o0.clear();
        }
    }

    private static m0m o(String str, List<m0m> list) {
        if (list != null && !list.isEmpty()) {
            for (m0m m0mVar : list) {
                if (m0mVar.n().equals(str)) {
                    return m0mVar;
                }
            }
        }
        return null;
    }

    private static void o(String str, m0m m0mVar, List<m0m> list) {
        if (m0mVar != null) {
            long jM = m0mVar.m();
            long j = jM > 0 ? 2 * jM : 30000L;
            if (j >= 3600000) {
                j = 3600000;
            }
            m0mVar.o(j);
            return;
        }
        m0m m0mVarO = m0m.o(str, o.C0550o.m);
        m0mVarO.o(30000L);
        if (list != null) {
            list.add(m0mVarO);
        }
    }

    private static void o(m0m m0mVar, List<m0m> list) {
        if (m0mVar == null || list == null) {
            return;
        }
        list.remove(m0mVar);
    }
}
