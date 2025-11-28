package com.thinkup.core.mg.o;

import android.os.SystemClock;
import androidx.camera.video.AudioStats;
import com.thinkup.core.common.on.mmm;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.mg.api.MgAdInfo;
import com.thinkup.core.mg.api.MgComparedResult;
import com.thinkup.core.mg.api.MgPreLoadAdRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes7.dex */
public class o {
    private static final String o = "o";
    private final AtomicBoolean m = new AtomicBoolean(false);
    private final Object n = new Object();
    private final AtomicReference<MgComparedResult> oo = new AtomicReference<>();
    private final List<m> o0 = new ArrayList(2);

    private static boolean o(int i) {
        return i == 0 || i == 9 || i == 8 || i == 5;
    }

    private static boolean m(mmm mmmVar, o0mm o0mmVar) {
        MgPreLoadAdRequest preLoadInfo;
        return (o0mmVar == null || mmmVar == null || mmmVar.m() == null || (preLoadInfo = mmmVar.m().getPreLoadInfo()) == null || !preLoadInfo.isEnableCpEcpm()) ? false : true;
    }

    public final void o(m mVar) {
        synchronized (this.n) {
            this.o0.add(mVar);
        }
    }

    private o0mm m(o0mm o0mmVar) {
        MgComparedResult mgComparedResultO = o();
        if (o00.o(o0mmVar) > ((mgComparedResultO == null || mgComparedResultO.getMgAdInfo() == null) ? AudioStats.AUDIO_AMPLITUDE_NONE : mgComparedResultO.getMgAdInfo().getUSDEcpm())) {
            return o0mmVar;
        }
        return null;
    }

    private void o(MgComparedResult mgComparedResult) {
        ArrayList<m> arrayList;
        this.oo.set(mgComparedResult);
        if (this.o0.isEmpty() || !this.m.compareAndSet(false, true)) {
            return;
        }
        o0o.o(Thread.currentThread().getStackTrace());
        if (mgComparedResult == null) {
            mgComparedResult = MgComparedResult.create();
        }
        synchronized (this.n) {
            arrayList = new ArrayList(this.o0);
            this.o0.clear();
        }
        if (arrayList.isEmpty()) {
            return;
        }
        for (m mVar : arrayList) {
            if (mVar != null) {
                mVar.o(mgComparedResult);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(MgPreLoadAdRequest mgPreLoadAdRequest, o0mm o0mmVar, MgAdInfo mgAdInfo, long j, boolean z) {
        MgComparedResult mgComparedResultCreate = MgComparedResult.create(o0mmVar, mgAdInfo, j > 0 ? SystemClock.elapsedRealtime() - j : 0L, z);
        if (mgPreLoadAdRequest != null) {
            mgPreLoadAdRequest.setMgComparedResult(mgComparedResultCreate);
        }
        o0o.o(Thread.currentThread().getStackTrace());
        o(mgComparedResultCreate);
    }

    public final MgComparedResult o() {
        return this.oo.get();
    }

    private boolean o(o0mm o0mmVar) {
        MgComparedResult mgComparedResultO = o();
        if (mgComparedResultO != null && mgComparedResultO.isMgWin()) {
            double uSDEcpm = mgComparedResultO.getMgAdInfo() != null ? mgComparedResultO.getMgAdInfo().getUSDEcpm() : 0.0d;
            if (uSDEcpm > AudioStats.AUDIO_AMPLITUDE_NONE && o00.o(o0mmVar) < uSDEcpm) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0024 A[Catch: all -> 0x001e, TRY_LEAVE, TryCatch #1 {all -> 0x001e, blocks: (B:5:0x0005, B:8:0x000c, B:10:0x0016, B:16:0x0024, B:21:0x0037, B:24:0x0040, B:27:0x0047, B:29:0x004d), top: B:42:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x002c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(com.thinkup.core.common.on.mmm r9, final com.thinkup.core.common.on.o0mm r10) {
        /*
            r8 = this;
            r0 = 0
            if (r10 == 0) goto L22
            if (r9 == 0) goto L22
            com.thinkup.core.api.TUAdRequest r1 = r9.m()     // Catch: java.lang.Throwable -> L1e
            if (r1 != 0) goto Lc
            goto L22
        Lc:
            com.thinkup.core.api.TUAdRequest r1 = r9.m()     // Catch: java.lang.Throwable -> L1e
            com.thinkup.core.mg.api.MgPreLoadAdRequest r1 = r1.getPreLoadInfo()     // Catch: java.lang.Throwable -> L1e
            if (r1 == 0) goto L22
            boolean r1 = r1.isEnableCpEcpm()     // Catch: java.lang.Throwable -> L1e
            if (r1 == 0) goto L22
            r0 = 1
            goto L22
        L1e:
            r0 = move-exception
            r9 = r0
            r1 = r8
            goto L72
        L22:
            if (r0 != 0) goto L2c
            com.thinkup.core.mg.api.MgComparedResult r9 = com.thinkup.core.mg.api.MgComparedResult.create()     // Catch: java.lang.Throwable -> L1e
            r8.o(r9)     // Catch: java.lang.Throwable -> L1e
            return
        L2c:
            com.thinkup.core.api.TUAdRequest r9 = r9.m()     // Catch: java.lang.Throwable -> L6f
            com.thinkup.core.mg.api.MgPreLoadAdRequest r2 = r9.getPreLoadInfo()     // Catch: java.lang.Throwable -> L6f
            r9 = 0
            if (r2 == 0) goto L3d
            com.thinkup.core.mg.api.MgPreLoadCallbackRegister r0 = r2.getPreLoadCallbackRegister()     // Catch: java.lang.Throwable -> L1e
            r6 = r0
            goto L3e
        L3d:
            r6 = r9
        L3e:
            if (r6 == 0) goto L44
            com.thinkup.core.mg.api.MgAdInfo r9 = r6.getMgAdInfo()     // Catch: java.lang.Throwable -> L1e
        L44:
            r4 = r9
            if (r6 == 0) goto L63
            boolean r9 = com.thinkup.core.mg.api.MgAdInfo.isMgAdInfoValid(r4)     // Catch: java.lang.Throwable -> L1e
            if (r9 != 0) goto L63
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L1e
            com.thinkup.core.mg.o.o$1 r0 = new com.thinkup.core.mg.o.o$1     // Catch: java.lang.Throwable -> L1e
            r1 = r8
            r3 = r10
            r0.<init>()     // Catch: java.lang.Throwable -> L1e
            r6.registerPreLoadCallback(r0)     // Catch: java.lang.Throwable -> L1e
            long r9 = r2.getCpEcpmTimeout()     // Catch: java.lang.Throwable -> L1e
            r6.startTimeoutCountDown(r9)     // Catch: java.lang.Throwable -> L1e
            return
        L63:
            r3 = r10
            r5 = 0
            r7 = 0
            r1 = r8
            r1.o(r2, r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L6c
            return
        L6c:
            r0 = move-exception
        L6d:
            r9 = r0
            goto L72
        L6f:
            r0 = move-exception
            r1 = r8
            goto L6d
        L72:
            r9.getMessage()
            com.thinkup.core.mg.api.MgComparedResult r9 = com.thinkup.core.mg.api.MgComparedResult.create()
            r8.o(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.mg.o.o.o(com.thinkup.core.common.on.mmm, com.thinkup.core.common.on.o0mm):void");
    }
}
