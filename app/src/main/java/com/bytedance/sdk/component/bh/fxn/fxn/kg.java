package com.bytedance.sdk.component.bh.fxn.fxn;

import com.bytedance.sdk.component.bh.fxn.tw;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes3.dex */
public class kg extends fxn {
    private final hm fxn;
    private final Queue<String> gff;
    private final gff kg;

    public kg() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.gff = concurrentLinkedQueue;
        this.fxn = new bh(concurrentLinkedQueue);
        this.kg = new gff();
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public synchronized void fxn(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar, int i) {
        hm hmVar;
        if (i != 5) {
            try {
                if (tw.sg().xdg().fxn(tw.sg().bh()) && (hmVar = this.fxn) != null && fxnVar != null) {
                    hmVar.fxn(fxnVar, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        gff gffVar = this.kg;
        if (gffVar != null && fxnVar != null) {
            gffVar.fxn(fxnVar, i);
        }
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public synchronized void fxn(int i, List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list) {
        try {
            Iterator<com.bytedance.sdk.component.bh.fxn.hm.fxn> it = list.iterator();
            while (it.hasNext()) {
                this.gff.remove(it.next().gff());
            }
            hm hmVar = this.fxn;
            if (hmVar != null) {
                hmVar.fxn(i, list);
            }
            gff gffVar = this.kg;
            if (gffVar != null) {
                gffVar.fxn(i, list);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0018 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000f, B:66:0x014b, B:69:0x0152, B:70:0x0156, B:72:0x015c, B:76:0x016e, B:11:0x0018, B:13:0x002b, B:15:0x0031, B:16:0x003d, B:18:0x0043, B:21:0x0054, B:22:0x005f, B:24:0x0065, B:25:0x006f, B:27:0x0075, B:29:0x0085, B:30:0x008d, B:31:0x0091, B:33:0x0097, B:34:0x00a5, B:35:0x00b0, B:37:0x00b6, B:38:0x00c4, B:39:0x00c9, B:41:0x00d2, B:43:0x00d8, B:44:0x00db, B:46:0x00e3, B:48:0x00e9, B:49:0x00f2, B:51:0x00f8, B:52:0x0106, B:54:0x010f, B:55:0x0113, B:57:0x0119, B:59:0x0125, B:60:0x0129, B:61:0x0134, B:63:0x013a), top: B:81:0x0001 }] */
    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.bytedance.sdk.component.bh.fxn.hm.fxn> fxn(int r7, int r8, java.util.List<java.lang.String> r9) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bh.fxn.fxn.kg.fxn(int, int, java.util.List):java.util.List");
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public synchronized boolean fxn(int i, boolean z) {
        if (this.fxn.fxn(i, z)) {
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.ci(), 1);
            return true;
        }
        if ((i != 1 && i != 2) || !this.kg.fxn(i, z)) {
            return false;
        }
        com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.rz(), 1);
        return true;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public void fxn(int i, long j) {
        this.kg.fxn(i, j);
        this.fxn.fxn(i, j);
    }
}
