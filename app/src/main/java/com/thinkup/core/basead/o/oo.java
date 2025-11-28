package com.thinkup.core.basead.o;

import android.util.Log;
import com.thinkup.core.basead.adx.api.ITUAdxHandler;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.on0;

/* loaded from: classes7.dex */
public final class oo implements ITUAdxHandler {
    public static String o = "tpn_thinkup_adx_handler";
    private on0 m;
    private o0mm n;
    private n0 o0;
    private boolean om;
    private boolean oo;

    /* renamed from: com.thinkup.core.basead.o.oo$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] o;

        static {
            int[] iArr = new int[ITUAdxHandler.LOSS_REASON.values().length];
            o = iArr;
            try {
                iArr[ITUAdxHandler.LOSS_REASON.LOSS_TO_AUCTION_FLOOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                o[ITUAdxHandler.LOSS_REASON.LOSS_TO_HIGHER_BID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                o[ITUAdxHandler.LOSS_REASON.LOSS_TO_NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public oo(on0 on0Var, o0mm o0mmVar, n0 n0Var) {
        this.m = on0Var;
        this.n = o0mmVar;
        this.o0 = n0Var;
    }

    @Override // com.thinkup.core.basead.adx.api.ITUAdxHandler
    public final synchronized void destroy() {
        if (this.om) {
            Log.e(o, "destroy: has call destroy(), do nothing");
            return;
        }
        this.om = true;
        Log.i(o, "destroy, placementId: " + this.o0.oomm() + ", adSourceId: " + this.n.onn());
        try {
            com.thinkup.core.common.o.o().o(this.o0.oomm(), this.n, this.o0.oomn());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6 A[Catch: all -> 0x0071, PHI: r2
  0x00d6: PHI (r2v7 java.lang.String) = (r2v6 java.lang.String), (r2v5 java.lang.String), (r2v8 java.lang.String), (r2v8 java.lang.String) binds: [B:45:0x00d3, B:39:0x00b0, B:41:0x00cc, B:42:0x00ce] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0071, blocks: (B:22:0x0061, B:30:0x0078, B:32:0x0087, B:34:0x0091, B:35:0x0095, B:37:0x009f, B:46:0x00d6, B:45:0x00d3, B:38:0x00ae, B:40:0x00b2, B:42:0x00ce), top: B:56:0x0061, outer: #2, inners: #1 }] */
    @Override // com.thinkup.core.basead.adx.api.ITUAdxHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void notifyLose(com.thinkup.core.basead.adx.api.ITUAdxHandler.LOSS_REASON r7, double r8, java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.basead.o.oo.notifyLose(com.thinkup.core.basead.adx.api.ITUAdxHandler$LOSS_REASON, double, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007b A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:17:0x002d, B:19:0x0036, B:27:0x0052, B:29:0x005c, B:30:0x0060, B:32:0x006a, B:24:0x004c, B:34:0x007b, B:35:0x0085, B:37:0x0089, B:38:0x008c, B:21:0x003e), top: B:48:0x002d, outer: #2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:17:0x002d, B:19:0x0036, B:27:0x0052, B:29:0x005c, B:30:0x0060, B:32:0x006a, B:24:0x004c, B:34:0x007b, B:35:0x0085, B:37:0x0089, B:38:0x008c, B:21:0x003e), top: B:48:0x002d, outer: #2, inners: #1 }] */
    @Override // com.thinkup.core.basead.adx.api.ITUAdxHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void notifyWin(java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.oo     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L11
            java.lang.String r7 = com.thinkup.core.basead.o.oo.o     // Catch: java.lang.Throwable -> Le
            java.lang.String r0 = "notifyWin: win or loss has been sent, do anything"
            android.util.Log.e(r7, r0)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r6)
            return
        Le:
            r7 = move-exception
            goto L99
        L11:
            r0 = 1
            r6.oo = r0     // Catch: java.lang.Throwable -> Le
            com.thinkup.core.common.on.on0 r0 = r6.m     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L97
            com.thinkup.core.common.on.o0mm r0 = r6.n     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L1e
            goto L97
        L1e:
            java.lang.String r0 = com.thinkup.core.basead.o.oo.o     // Catch: java.lang.Throwable -> Le
            java.lang.String r1 = "notifyWin, extraMap: "
            java.lang.String r2 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> Le
            java.lang.String r1 = r1.concat(r2)     // Catch: java.lang.Throwable -> Le
            android.util.Log.i(r0, r1)     // Catch: java.lang.Throwable -> Le
            com.thinkup.core.common.on.on0 r0 = r6.m     // Catch: java.lang.Throwable -> L50
            com.thinkup.core.common.on.o0mm r1 = r6.n     // Catch: java.lang.Throwable -> L50
            java.lang.String r2 = ""
            r3 = 0
            if (r7 == 0) goto L79
            java.lang.String r4 = "second_price"
            java.lang.Object r4 = r7.get(r4)     // Catch: java.lang.Throwable -> L50
            if (r4 == 0) goto L52
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L4b
            double r4 = java.lang.Double.parseDouble(r4)     // Catch: java.lang.Throwable -> L4b
            java.lang.Double r3 = java.lang.Double.valueOf(r4)     // Catch: java.lang.Throwable -> L4b
            goto L52
        L4b:
            r4 = move-exception
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L50
            goto L52
        L50:
            r7 = move-exception
            goto L92
        L52:
            java.lang.String r4 = "bidding_name"
            java.lang.Object r4 = r7.get(r4)     // Catch: java.lang.Throwable -> L50
            boolean r5 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L50
            if (r5 == 0) goto L60
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> L50
        L60:
            java.lang.String r4 = "waterfall_info"
            java.lang.Object r7 = r7.get(r4)     // Catch: java.lang.Throwable -> L50
            boolean r4 = r7 instanceof java.lang.String     // Catch: java.lang.Throwable -> L50
            if (r4 == 0) goto L79
            com.thinkup.core.common.o0 r4 = com.thinkup.core.common.o0.o()     // Catch: java.lang.Throwable -> L50
            com.thinkup.core.common.on.n0 r5 = r6.o0     // Catch: java.lang.Throwable -> L50
            java.lang.String r5 = r5.oomm()     // Catch: java.lang.Throwable -> L50
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L50
            r4.o(r5, r7)     // Catch: java.lang.Throwable -> L50
        L79:
            if (r3 != 0) goto L85
            double r2 = com.thinkup.core.common.ooo.o00.o(r1)     // Catch: java.lang.Throwable -> L50
            java.lang.Double r3 = java.lang.Double.valueOf(r2)     // Catch: java.lang.Throwable -> L50
            java.lang.String r2 = "TopOn"
        L85:
            com.thinkup.core.common.on.oo0m r7 = r0.oom     // Catch: java.lang.Throwable -> L50
            if (r7 == 0) goto L8c
            r7.o(r3, r2)     // Catch: java.lang.Throwable -> L50
        L8c:
            r7 = 4
            com.thinkup.core.m.o0.n.o(r0, r1, r7)     // Catch: java.lang.Throwable -> L50
            monitor-exit(r6)
            return
        L92:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> Le
            monitor-exit(r6)
            return
        L97:
            monitor-exit(r6)
            return
        L99:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Le
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.basead.o.oo.notifyWin(java.util.Map):void");
    }
}
