package com.bytedance.sdk.component.bh.fxn.kg.gff;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.bh.fxn.fxn.hm;
import com.bytedance.sdk.component.bh.fxn.rb.rb;
import com.bytedance.sdk.component.bh.fxn.tw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class gff extends HandlerThread implements Handler.Callback {
    private static int rmu = 10;
    private static int ud = 200;
    private volatile int bh;
    private final AtomicInteger ckl;
    private final long dgx;
    private final int dx;
    protected hm fxn;
    private final Object gff;
    private final long hie;
    private com.bytedance.sdk.component.bh.fxn.kg.gff hm;
    private final int iwp;
    private long je;
    private final AtomicInteger jq;
    private volatile boolean kg;
    private final AtomicInteger mvp;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.bh.fxn.hm.fxn> rb;
    private volatile Handler rlu;

    /* renamed from: sg */
    private volatile long f19997sg;
    private volatile long tw;
    private final int ums;
    private final AtomicInteger xdg;
    private final List<com.bytedance.sdk.component.bh.fxn.hm.fxn> zu;

    /* renamed from: com.bytedance.sdk.component.bh.fxn.kg.gff.gff$1 */
    public class AnonymousClass1 extends rb {
        final /* synthetic */ List fxn;
        final /* synthetic */ long gff;
        final /* synthetic */ boolean kg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, List list, boolean z, long j) {
            super(str);
            list = list;
            z = z;
            j = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            gff gffVar = gff.this;
            gffVar.fxn((List<com.bytedance.sdk.component.bh.fxn.hm.fxn>) list, z, j, gffVar.bh);
        }
    }

    /* renamed from: com.bytedance.sdk.component.bh.fxn.kg.gff.gff$2 */
    public class AnonymousClass2 implements com.bytedance.sdk.component.bh.fxn.kg.kg {
        final /* synthetic */ boolean fxn;
        final /* synthetic */ long kg;

        public AnonymousClass2(boolean z, long j) {
            z = z;
            j = j;
        }

        @Override // com.bytedance.sdk.component.bh.fxn.kg.kg
        public void fxn(List<fxn> list) {
            try {
                gff.this.mvp.decrementAndGet();
                if (list == null || list.size() == 0) {
                    return;
                }
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    fxn fxnVar = list.get(i);
                    if (fxnVar != null) {
                        gff.this.fxn(z, fxnVar.fxn(), fxnVar.kg(), j);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.bytedance.sdk.component.bh.fxn.kg.gff.gff$3 */
    public class AnonymousClass3 implements com.bytedance.sdk.component.bh.fxn.kg.kg {
        final /* synthetic */ boolean fxn;
        final /* synthetic */ long kg;

        public AnonymousClass3(boolean z, long j) {
            z = z;
            j = j;
        }

        @Override // com.bytedance.sdk.component.bh.fxn.kg.kg
        public void fxn(List<fxn> list) {
            try {
                gff.this.mvp.decrementAndGet();
                if (list == null || list.size() == 0) {
                    return;
                }
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    fxn fxnVar = list.get(i);
                    if (fxnVar != null) {
                        gff.this.fxn(z, fxnVar.fxn(), fxnVar.kg(), j);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public gff(PriorityBlockingQueue<com.bytedance.sdk.component.bh.fxn.hm.fxn> priorityBlockingQueue) {
        super("csj_log");
        this.kg = true;
        this.gff = new Object();
        this.f19997sg = 0L;
        this.tw = 0L;
        this.jq = new AtomicInteger(0);
        this.hie = 5000L;
        this.dgx = 5000000000L;
        this.mvp = new AtomicInteger(0);
        this.zu = new ArrayList();
        this.ckl = new AtomicInteger(0);
        this.xdg = new AtomicInteger(0);
        this.je = 60000L;
        this.dx = 1;
        this.ums = 2;
        this.iwp = 3;
        this.rb = priorityBlockingQueue;
        this.fxn = new com.bytedance.sdk.component.bh.fxn.fxn.kg();
        if (com.bytedance.sdk.component.bh.fxn.kg.kg()) {
            return;
        }
        long jCkl = tw.sg().xdg().ckl();
        if (jCkl > 0) {
            this.je = jCkl;
        }
    }

    private void bh() {
        com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.iwp(), 1);
        fxn(false);
        com.bytedance.sdk.component.bh.fxn.kg.hm.fxn.gff();
    }

    private void gff() {
        hm();
        com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.yws(), 1);
        gff(1);
    }

    private void hie() {
        long jNanoTime;
        com.bytedance.sdk.component.bh.fxn.kg.hm hmVar;
        if (this.rlu.hasMessages(11)) {
            jq();
        } else {
            rb(1);
        }
        com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn fxnVar = com.bytedance.sdk.component.bh.fxn.kg.hm.hm;
        com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(fxnVar.kg(), 1);
        if (this.bh == 2) {
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(fxnVar.sg(), 1);
            synchronized (this.gff) {
                try {
                    try {
                        long jNanoTime2 = System.nanoTime();
                        this.gff.wait(5000L);
                        jNanoTime = System.nanoTime() - jNanoTime2;
                        hmVar = com.bytedance.sdk.component.bh.fxn.kg.hm.fxn;
                        if (!hmVar.kg) {
                            boolean z = hmVar.gff;
                        }
                    } catch (InterruptedException e) {
                        e.getMessage();
                    }
                    if (jNanoTime < 5000000000L && 5000000000L - jNanoTime >= 50000000) {
                        if (!hmVar.kg && !hmVar.gff) {
                            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(fxnVar.swx(), 1);
                            gff(2);
                            return;
                        }
                        com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(fxnVar.dgx(), 1);
                        return;
                    }
                    com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(fxnVar.hie(), 1);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void hm() {
        if (!isAlive()) {
            com.bytedance.sdk.component.bh.fxn.kg.hm.fxn.hm();
        } else {
            if (fxn()) {
                return;
            }
            gff(6);
        }
    }

    private void jq() {
        try {
            if (this.rb.size() == 0 && this.rlu.hasMessages(11) && fxn()) {
                fxn(false);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void rb() {
        while (fxn()) {
            try {
                com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn fxnVar = com.bytedance.sdk.component.bh.fxn.kg.hm.hm;
                com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(fxnVar.tw(), 1);
                com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVarPoll = this.rb.poll(this.je, TimeUnit.MILLISECONDS);
                int size = this.rb.size();
                if (fxnVarPoll instanceof com.bytedance.sdk.component.bh.fxn.hm.kg) {
                    fxn(fxnVarPoll, size);
                } else if (fxnVarPoll == null) {
                    int iIncrementAndGet = this.jq.incrementAndGet();
                    com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(fxnVar.kee(), 1);
                    if (hm(iIncrementAndGet)) {
                        bh();
                        return;
                    } else if (iIncrementAndGet < 4) {
                        this.bh = 1;
                        kg((com.bytedance.sdk.component.bh.fxn.hm.fxn) null);
                    }
                } else {
                    fxn(fxnVarPoll);
                    kg(fxnVarPoll);
                }
            } catch (Throwable th) {
                th.getMessage();
                com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.qhf(), 1);
            }
        }
    }

    private void sg() throws JSONException {
        if (this.rb.size() >= 100) {
            for (int i = 0; i < 100; i++) {
                com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVarPoll = this.rb.poll();
                if (!(fxnVarPoll instanceof com.bytedance.sdk.component.bh.fxn.hm.kg) && fxnVarPoll != null) {
                    fxn(fxnVarPoll);
                }
            }
        }
    }

    private boolean tw() {
        if (com.bytedance.sdk.component.bh.fxn.kg.hm.fxn.kg) {
            return this.bh == 4 || this.bh == 7 || this.bh == 6 || this.bh == 5 || this.bh == 2;
        }
        return false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        try {
        } catch (Throwable th) {
            th.getMessage();
        }
        if (i == 1) {
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.jq(), 1);
            kg();
            fxn(true);
            rb();
        } else {
            if (i != 2 && i != 3) {
                if (i == 11) {
                    ArrayList arrayList = new ArrayList(this.zu);
                    this.zu.clear();
                    fxn((List<com.bytedance.sdk.component.bh.fxn.hm.fxn>) arrayList, false, "timeout_dispatch");
                    hie();
                }
                return true;
            }
            gff();
        }
        return true;
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        super.onLooperPrepared();
        this.rlu = new Handler(getLooper(), this);
        com.bytedance.sdk.component.bh.fxn.kg.hm.fxn.fxn(this.rlu);
        this.rlu.sendEmptyMessage(1);
    }

    public static void kg(int i) {
        ud = i;
    }

    private void kg() {
        long jRmu = tw.sg().rmu();
        if (jRmu <= 0) {
            return;
        }
        this.fxn.fxn(Integer.MAX_VALUE, jRmu);
    }

    public static void fxn(int i) {
        rmu = i;
    }

    public void gff(int i) {
        try {
            boolean zFxn = fxn(i, com.bytedance.sdk.component.bh.fxn.kg.hm.fxn.kg);
            if (i != 6 && !zFxn) {
                return;
            }
            com.bytedance.sdk.component.bh.fxn.hm.kg kgVar = new com.bytedance.sdk.component.bh.fxn.hm.kg();
            kgVar.kg(i);
            this.rb.add(kgVar);
            rb(3);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private boolean hm(int i) {
        if (i < 4 || this.mvp.get() != 0) {
            return false;
        }
        com.bytedance.sdk.component.bh.fxn.kg.hm hmVar = com.bytedance.sdk.component.bh.fxn.kg.hm.fxn;
        return (hmVar.kg || hmVar.gff) ? false : true;
    }

    private void kg(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar) {
        List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn;
        if (com.bytedance.sdk.component.bh.fxn.gff.fxn.kg() && tw.sg().fxn()) {
            return;
        }
        int i = 0;
        if (tw()) {
            com.bytedance.sdk.component.bh.fxn.gff.fxn.fxn(this.bh);
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.mvp(), 1);
            if (this.rb.size() != 0) {
                return;
            }
            if (!this.rlu.hasMessages(2)) {
                com.bytedance.sdk.component.bh.fxn.kg.hm.fxn.kg = false;
                this.tw = 0L;
                this.f19997sg = 0L;
                this.ckl.set(0);
                this.xdg.set(0);
            } else {
                fxn(false);
                return;
            }
        }
        do {
            boolean zFxn = fxn(this.bh, com.bytedance.sdk.component.bh.fxn.kg.hm.fxn.kg);
            com.bytedance.sdk.component.bh.fxn.gff.fxn.fxn(zFxn, this.bh, fxnVar);
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.rlu(), 1);
            if (zFxn && (listFxn = this.fxn.fxn(this.bh, -1, null)) != null) {
                listFxn.size();
                fxn(listFxn);
            } else {
                jq();
            }
            i++;
            if (!zFxn) {
                return;
            }
        } while (i <= 6);
    }

    public void fxn(boolean z) {
        this.kg = z;
    }

    public boolean fxn() {
        return this.kg;
    }

    public boolean fxn(int i, boolean z) {
        com.bytedance.sdk.component.bh.fxn.rb rbVarXdg = tw.sg().xdg();
        if (rbVarXdg == null || !rbVarXdg.fxn(tw.sg().bh())) {
            return false;
        }
        return this.fxn.fxn(i, z);
    }

    public void fxn(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar, boolean z) {
        if (fxnVar == null) {
            return;
        }
        fxnVar.hm();
        if (z) {
            if (this.rlu != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(fxnVar);
                fxn((List<com.bytedance.sdk.component.bh.fxn.hm.fxn>) arrayList, true, "ignore_result_dispatch");
                return;
            }
            return;
        }
        this.rb.add(fxnVar);
        rb(2);
    }

    private void fxn(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar, int i) throws JSONException {
        this.jq.set(0);
        if (i == 0) {
            this.bh = ((com.bytedance.sdk.component.bh.fxn.hm.kg) fxnVar).dgx();
            if (this.bh != 6) {
                com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.ei(), 1);
                kg(fxnVar);
                return;
            }
            return;
        }
        com.bytedance.sdk.component.bh.fxn.hm.kg kgVar = (com.bytedance.sdk.component.bh.fxn.hm.kg) fxnVar;
        if (kgVar.dgx() == 1) {
            this.bh = 1;
            kg(fxnVar);
        } else if (kgVar.dgx() == 2) {
            sg();
            this.bh = 2;
            kg(fxnVar);
        }
    }

    private void rb(int i) {
        if (!fxn()) {
            if (this.rlu == null) {
                return;
            }
            com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn fxnVar = com.bytedance.sdk.component.bh.fxn.kg.hm.hm;
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(fxnVar.gff(), 1);
            if (this.rlu.hasMessages(1)) {
                return;
            }
            if (i == 1) {
                com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(fxnVar.bh(), 1);
            } else if (i == 2) {
                com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(fxnVar.hm(), 1);
            } else if (i == 3) {
                com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(fxnVar.rb(), 1);
            }
            this.rlu.sendEmptyMessage(1);
            return;
        }
        com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.fxn(), 1);
    }

    private void kg(List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list) {
        this.zu.addAll(list);
        this.zu.size();
        com.bytedance.sdk.component.bh.fxn.rb rbVarXdg = tw.sg().xdg();
        if (rbVarXdg != null && rbVarXdg.mvp() != null) {
            rmu = rbVarXdg.mvp().kg();
        }
        if (this.zu.size() >= rmu) {
            if (this.rlu.hasMessages(11)) {
                this.rlu.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.zu);
            this.zu.clear();
            fxn((List<com.bytedance.sdk.component.bh.fxn.hm.fxn>) arrayList, false, "max_size_dispatch");
            hie();
            return;
        }
        if (this.rb.size() == 0) {
            fxn(false);
            if (this.rlu.hasMessages(11)) {
                this.rlu.removeMessages(11);
            }
            if (this.rlu.hasMessages(1)) {
                this.rlu.removeMessages(1);
            }
            long jFxn = ud;
            if (rbVarXdg != null && rbVarXdg.mvp() != null) {
                jFxn = rbVarXdg.mvp().fxn();
            }
            this.rlu.sendEmptyMessageDelayed(11, jFxn);
            return;
        }
        this.zu.size();
    }

    private void fxn(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar) throws JSONException {
        this.jq.set(0);
        com.bytedance.sdk.component.bh.fxn.kg.hm hmVar = com.bytedance.sdk.component.bh.fxn.kg.hm.fxn;
        if (hmVar.kg) {
            this.bh = 5;
        } else if (hmVar.gff) {
            this.bh = 7;
        } else {
            this.bh = 4;
        }
        com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.fsb(), 1);
        this.fxn.fxn(fxnVar, this.bh);
        com.bytedance.sdk.component.bh.fxn.gff.fxn.sg(fxnVar);
    }

    private void fxn(List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list, String str) {
        fxn(str);
        fxn(list, false, str);
        hie();
    }

    private void fxn(List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list) {
        if (list.size() != 0) {
            com.bytedance.sdk.component.bh.fxn.gff.fxn.fxn(list, this.rb.size());
            if (list.size() <= 1 && !com.bytedance.sdk.component.bh.fxn.gff.fxn.gff()) {
                com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar = list.get(0);
                if (fxnVar != null) {
                    if (fxnVar.rb() == 1) {
                        fxn(list, "highPriority");
                        return;
                    }
                    if (fxnVar.hm() == 0 && fxnVar.rb() == 2) {
                        if (fxnVar.kg() == 3) {
                            fxn(list, "version_v3");
                            return;
                        } else {
                            kg(list);
                            return;
                        }
                    }
                    if (fxnVar.hm() == 1) {
                        fxn(list, "stats");
                        return;
                    } else if (fxnVar.hm() == 3) {
                        fxn(list, "adType_v3");
                        return;
                    } else {
                        if (fxnVar.hm() == 2) {
                            fxn(list, "other");
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            fxn(list, "batchRead");
            return;
        }
        jq();
    }

    private void kg(List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list, boolean z, long j) {
        this.mvp.incrementAndGet();
        com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.qn(), 1);
        try {
            HashMap map = new HashMap();
            Iterator<com.bytedance.sdk.component.bh.fxn.hm.fxn> it = list.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.component.bh.fxn.hm.fxn next = it.next();
                int iHie = next == null ? 0 : next.hie();
                if (map.get(Integer.valueOf(iHie)) == null) {
                    map.put(Integer.valueOf(iHie), new ArrayList());
                }
                ((List) map.get(Integer.valueOf(iHie))).add(next);
            }
            for (Integer num : map.keySet()) {
                if (num.intValue() != 0 && tw.sg().gff() != null && tw.sg().gff().get(num) != null) {
                    tw.sg().gff().get(num).fxn(list, new com.bytedance.sdk.component.bh.fxn.kg.kg() { // from class: com.bytedance.sdk.component.bh.fxn.kg.gff.gff.3
                        final /* synthetic */ boolean fxn;
                        final /* synthetic */ long kg;

                        public AnonymousClass3(boolean z2, long j2) {
                            z = z2;
                            j = j2;
                        }

                        @Override // com.bytedance.sdk.component.bh.fxn.kg.kg
                        public void fxn(List<fxn> list2) {
                            try {
                                gff.this.mvp.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i = 0; i < size; i++) {
                                    fxn fxnVar = list2.get(i);
                                    if (fxnVar != null) {
                                        gff.this.fxn(z, fxnVar.fxn(), fxnVar.kg(), j);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                } else {
                    this.hm.fxn(list, new com.bytedance.sdk.component.bh.fxn.kg.kg() { // from class: com.bytedance.sdk.component.bh.fxn.kg.gff.gff.2
                        final /* synthetic */ boolean fxn;
                        final /* synthetic */ long kg;

                        public AnonymousClass2(boolean z2, long j2) {
                            z = z2;
                            j = j2;
                        }

                        @Override // com.bytedance.sdk.component.bh.fxn.kg.kg
                        public void fxn(List<fxn> list2) {
                            try {
                                gff.this.mvp.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i = 0; i < size; i++) {
                                    fxn fxnVar = list2.get(i);
                                    if (fxnVar != null) {
                                        gff.this.fxn(z, fxnVar.fxn(), fxnVar.kg(), j);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            }
        } catch (Exception e) {
            e.getMessage();
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.qhf(), 1);
            this.mvp.decrementAndGet();
        }
    }

    private void fxn(String str) {
        if (this.rlu.hasMessages(11)) {
            this.rlu.removeMessages(11);
        }
        if (this.zu.size() != 0) {
            ArrayList arrayList = new ArrayList(this.zu);
            this.zu.clear();
            fxn((List<com.bytedance.sdk.component.bh.fxn.hm.fxn>) arrayList, false, "before_".concat(String.valueOf(str)));
            hie();
            arrayList.size();
        }
    }

    private void fxn(List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list, boolean z, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.component.bh.fxn.gff.fxn.fxn(list, this.bh, str);
        com.bytedance.sdk.component.bh.fxn.kg.gff gffVarTw = tw.sg().tw();
        this.hm = gffVarTw;
        if (gffVarTw != null) {
            kg(list, z, jCurrentTimeMillis);
        } else {
            fxn(list, z, jCurrentTimeMillis);
        }
    }

    private void fxn(List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list, boolean z, long j) {
        com.bytedance.sdk.component.bh.fxn.rb rbVarXdg = tw.sg().xdg();
        if (rbVarXdg != null) {
            Executor executorRb = rbVarXdg.rb();
            if (list.get(0).rb() == 1) {
                executorRb = rbVarXdg.hm();
            }
            if (executorRb == null) {
                return;
            }
            this.mvp.incrementAndGet();
            executorRb.execute(new rb("csj_log_upload") { // from class: com.bytedance.sdk.component.bh.fxn.kg.gff.gff.1
                final /* synthetic */ List fxn;
                final /* synthetic */ long gff;
                final /* synthetic */ boolean kg;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(String str, List list2, boolean z2, long j2) {
                    super(str);
                    list = list2;
                    z = z2;
                    j = j2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    gff gffVar = gff.this;
                    gffVar.fxn((List<com.bytedance.sdk.component.bh.fxn.hm.fxn>) list, z, j, gffVar.bh);
                }
            });
        }
    }

    public void fxn(List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list, boolean z, long j, int i) {
        gff gffVar;
        Throwable th;
        kg kgVarFxn;
        kg kgVar;
        try {
            com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar = list.get(0);
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.qn(), 1);
            try {
                if (fxnVar.hm() == 0) {
                    kgVarFxn = tw.rb().fxn(list);
                    fxn(kgVarFxn, list);
                    if (kgVarFxn != null) {
                        com.bytedance.sdk.component.bh.fxn.gff.fxn.fxn(list, kgVarFxn.hm);
                    }
                } else {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<com.bytedance.sdk.component.bh.fxn.hm.fxn> it = list.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next().sg());
                        }
                        jSONObject.put("stats_list", jSONArray);
                    } catch (Exception e) {
                        e.getMessage();
                    }
                    kgVarFxn = tw.rb().fxn(jSONObject);
                }
                kgVar = kgVarFxn;
                this.mvp.decrementAndGet();
                gffVar = this;
            } catch (Throwable th2) {
                th = th2;
                gffVar = this;
                th.getMessage();
                com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.qhf(), 1);
                gffVar.mvp.decrementAndGet();
            }
        } catch (Throwable th3) {
            th = th3;
            gffVar = this;
        }
        try {
            gffVar.fxn(z, kgVar, list, j);
        } catch (Throwable th4) {
            th = th4;
            th = th;
            th.getMessage();
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.qhf(), 1);
            gffVar.mvp.decrementAndGet();
        }
    }

    private void fxn(kg kgVar, List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list) {
        if (kgVar == null || !kgVar.fxn) {
            return;
        }
        List<Object> listFxn = com.bytedance.sdk.component.bh.fxn.kg.fxn();
        if (list == null || listFxn == null || listFxn.size() == 0) {
            return;
        }
        for (com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar : list) {
            if (fxnVar.rb() == 1) {
                com.bytedance.sdk.component.bh.fxn.gff.fxn.fxn(fxnVar);
                com.bytedance.sdk.component.bh.fxn.gff.fxn.rb(fxnVar);
                Iterator<Object> it = listFxn.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    public void fxn(boolean z, kg kgVar, List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list, long j) {
        if (z || kgVar == null) {
            return;
        }
        int i = kgVar.kg;
        int i2 = -2;
        if (kgVar.rb) {
            i = -1;
        } else if (i < 0) {
            i = -2;
        }
        if (i == 510 || i == 511) {
            i = -2;
        }
        if (kgVar.fxn || ((i < 500 || i >= 509) && i <= 513)) {
            i2 = i;
        }
        if (list != null) {
            list.size();
            this.mvp.get();
        }
        fxn(i2, list, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00af A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:71:0x0005, B:74:0x000b, B:121:0x00e4, B:123:0x00e8, B:124:0x00ed, B:84:0x0030, B:86:0x003e, B:90:0x0043, B:92:0x0050, B:94:0x0052, B:96:0x0060, B:97:0x0065, B:98:0x006a, B:100:0x0070, B:102:0x0074, B:104:0x0080, B:105:0x0085, B:107:0x008d, B:108:0x0092, B:109:0x00af, B:111:0x00bd, B:113:0x00bf, B:115:0x00cc, B:117:0x00ce, B:119:0x00dc, B:120:0x00e1, B:127:0x00f4), top: B:131:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x006a A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:71:0x0005, B:74:0x000b, B:121:0x00e4, B:123:0x00e8, B:124:0x00ed, B:84:0x0030, B:86:0x003e, B:90:0x0043, B:92:0x0050, B:94:0x0052, B:96:0x0060, B:97:0x0065, B:98:0x006a, B:100:0x0070, B:102:0x0074, B:104:0x0080, B:105:0x0085, B:107:0x008d, B:108:0x0092, B:109:0x00af, B:111:0x00bd, B:113:0x00bf, B:115:0x00cc, B:117:0x00ce, B:119:0x00dc, B:120:0x00e1, B:127:0x00f4), top: B:131:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fxn(int r6, java.util.List<com.bytedance.sdk.component.bh.fxn.hm.fxn> r7, long r8) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bh.fxn.kg.gff.gff.fxn(int, java.util.List, long):void");
    }

    public void fxn(int i, long j) {
        if (this.rlu == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        if (i == 2) {
            this.rlu.sendMessageDelayed(messageObtain, (((this.ckl.incrementAndGet() - 1) % 4) + 1) * j);
        } else if (i == 3) {
            this.rlu.sendMessageDelayed(messageObtain, (((this.xdg.incrementAndGet() - 1) % 4) + 1) * j);
        }
    }
}
