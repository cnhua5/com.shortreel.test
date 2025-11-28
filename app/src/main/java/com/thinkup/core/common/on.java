package com.thinkup.core.common;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.ITUAdFilter;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TURequestingInfo;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.mm;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.o.n;
import com.thinkup.core.common.on.mmm;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0om;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.on.oo00;
import com.thinkup.core.common.oom.o.o;
import com.thinkup.core.common.ooo.mo0;
import com.thinkup.core.common.ooo.moo;
import com.thinkup.core.mg.api.MgComparedResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class on {
    protected WeakReference<Context> m;
    Map<String, Object> m0;
    com.thinkup.core.common.oom.on m0n;
    protected com.thinkup.core.common.o0n.m m0o;
    protected mmm mm;
    double mm0;
    o0mm mmm;
    protected com.thinkup.core.common.n.n mn;
    private m0 mnm;
    com.thinkup.core.common.on.n0 mo;
    n.o mo0;
    o0mm mon;
    protected int n;
    boolean nn;
    boolean o00;
    String o0n;
    protected String om;
    boolean omn;
    protected String on;
    protected oo00 oo;
    int oom;
    int oon;
    long ooo;
    private final String mn0 = getClass().getSimpleName();
    protected String o0 = "";
    boolean n0 = false;
    boolean no = false;
    protected boolean nm = false;
    boolean o0o = false;
    boolean o0m = false;
    Object om0 = new Object();
    o0mm omo = null;
    boolean omm = false;
    o0mm on0 = null;
    o0mm ono = null;
    protected com.thinkup.core.common.o0n.m m00 = null;
    protected com.thinkup.core.common.o0n.m mom = new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.core.common.on.1
        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.core.common.on.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    on.this.o();
                }
            });
        }
    };
    boolean mmo = false;
    boolean mmn = false;
    protected Context o = com.thinkup.core.common.n.o0n.m().on();
    AdError oo0 = ErrorCode.getErrorCode(ErrorCode.noADError, "", "");
    protected Map<String, com.thinkup.core.common.oom.oo> onm = new ConcurrentHashMap();
    List<o0mm> onn = Collections.synchronizedList(new ArrayList(3));
    com.thinkup.core.common.oom.mm m0m = new com.thinkup.core.common.oom.mm();
    List<TUBaseAdAdapter> moo = new ArrayList();
    private final com.thinkup.core.mg.o.o mno = new com.thinkup.core.mg.o.o();

    /* renamed from: com.thinkup.core.common.on$3, reason: invalid class name */
    public class AnonymousClass3 implements com.thinkup.core.common.o0n.m {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            on.this.m00 = null;
            com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.core.common.on.3.1
                @Override // java.lang.Runnable
                public final void run() {
                    on.this.mm();
                }
            }, 2);
        }
    }

    /* renamed from: com.thinkup.core.common.on$4, reason: invalid class name */
    public class AnonymousClass4 implements com.thinkup.core.common.o0n.m {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            on.this.o00();
        }
    }

    public static class o {
        public static final int m = 2;
        public static final int n = 3;
        public static final int o = 1;
        public static final int o0 = 4;
        public static final int oo = 5;
    }

    public on(Context context) {
        this.m = new WeakReference<>(context);
    }

    private static boolean m(int i) {
        return i == 3 || i == 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void mm() {
        try {
            com.thinkup.core.common.on.o oVarOno = ono();
            this.o0m = true;
            if (this.nm || oVarOno == null) {
                return;
            }
            o0mm unitGroupInfo = oVarOno.oo() != null ? oVarOno.oo().getUnitGroupInfo() : null;
            o(unitGroupInfo, com.thinkup.core.common.ooo.o00.o(unitGroupInfo), true);
            o(9, unitGroupInfo);
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void mn() {
        if (this.nn) {
            this.m0n.m(this.mo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004a A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:3:0x0001, B:5:0x0027, B:7:0x0031, B:16:0x004a, B:18:0x0058, B:19:0x0067, B:21:0x006e, B:23:0x0074, B:12:0x003a, B:14:0x0042), top: B:28:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void n0() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.thinkup.core.common.oom.on r0 = r4.m0n     // Catch: java.lang.Throwable -> L38
            r1 = 0
            com.thinkup.core.common.on.o0mm r0 = r0.o(r1)     // Catch: java.lang.Throwable -> L38
            com.thinkup.core.common.on.o0mm r1 = r4.o0n()     // Catch: java.lang.Throwable -> L38
            com.thinkup.core.common.oom.on r2 = r4.m0n     // Catch: java.lang.Throwable -> L38
            r2.no()     // Catch: java.lang.Throwable -> L38
            com.thinkup.core.common.on.oo00 r2 = r4.oo     // Catch: java.lang.Throwable -> L38
            r2.on()     // Catch: java.lang.Throwable -> L38
            com.thinkup.core.common.ooo.n0.o(r0, r1)     // Catch: java.lang.Throwable -> L38
            com.thinkup.core.common.oom.mm r2 = r4.m0m     // Catch: java.lang.Throwable -> L38
            r2.n()     // Catch: java.lang.Throwable -> L38
            com.thinkup.core.common.oom.mm r2 = r4.m0m     // Catch: java.lang.Throwable -> L38
            r2.m()     // Catch: java.lang.Throwable -> L38
            boolean r2 = r4.n0     // Catch: java.lang.Throwable -> L38
            if (r2 == 0) goto L3a
            int r2 = r4.oon     // Catch: java.lang.Throwable -> L38
            com.thinkup.core.common.on.oo00 r3 = r4.oo     // Catch: java.lang.Throwable -> L38
            int r3 = r3.on()     // Catch: java.lang.Throwable -> L38
            if (r2 < r3) goto L3a
            int r0 = com.thinkup.core.common.ooo.n0.o(r0, r1)     // Catch: java.lang.Throwable -> L38
            if (r0 <= 0) goto L4a
            goto L3a
        L38:
            r0 = move-exception
            goto L79
        L3a:
            com.thinkup.core.common.oom.mm r0 = r4.m0m     // Catch: java.lang.Throwable -> L38
            boolean r0 = r0.n()     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L4a
            com.thinkup.core.common.oom.mm r0 = r4.m0m     // Catch: java.lang.Throwable -> L38
            boolean r0 = r0.m()     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L67
        L4a:
            r0 = 1
            r4.nn = r0     // Catch: java.lang.Throwable -> L38
            r4.mn()     // Catch: java.lang.Throwable -> L38
            com.thinkup.core.common.oom.on r0 = r4.m0n     // Catch: java.lang.Throwable -> L38
            int r0 = r0.no()     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L67
            android.content.Context r0 = r4.o     // Catch: java.lang.Throwable -> L38
            java.lang.String r1 = r4.on     // Catch: java.lang.Throwable -> L38
            com.thinkup.core.common.oom.on.o(r0, r1)     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = r4.on     // Catch: java.lang.Throwable -> L38
            com.thinkup.core.common.oom.on.o(r0)     // Catch: java.lang.Throwable -> L38
            r4.o0m()     // Catch: java.lang.Throwable -> L38
        L67:
            r4.o0o()     // Catch: java.lang.Throwable -> L38
            boolean r0 = r4.nn     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L74
            boolean r0 = r4.omm()     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L77
        L74:
            r4.o0m()     // Catch: java.lang.Throwable -> L38
        L77:
            monitor-exit(r4)
            return
        L79:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.n0():void");
    }

    private void nm() {
        if (this.oo.mo() >= 0) {
            this.m00 = new AnonymousClass3();
            this.oo.mo();
            com.thinkup.core.common.o0n.o0.o().o(this.m00, this.oo.mo(), false);
        }
    }

    private com.thinkup.core.common.o0n.m nn() {
        return new AnonymousClass4();
    }

    private void no() {
        if (this.mo0 != null) {
            com.thinkup.core.common.on.n0 n0VarNmm = this.mo.nmm();
            mo0.o(n0VarNmm, this.mo0.o0(), 0, true);
            this.mo0.o(this.om, n0VarNmm);
        }
    }

    public static /* synthetic */ boolean o(int i) {
        return i == 3 || i == 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o00() {
        if (!this.nm && this.m0n.oo() > 0) {
            this.m0o = null;
            o0mm o0mmVarOm = this.m0n.om();
            o0mmVarOm.toString();
            this.m0n.o(o0mmVarOm);
            this.m0n.oo();
            this.m0n.nn();
            m(o0mmVarOm, 2);
        }
    }

    private synchronized void o0m() {
        if (!this.m0m.oo()) {
            this.m0m.oo();
        } else {
            if (this.m0m.m()) {
                return;
            }
            this.m0n.o(this.mo.nmm());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public o0mm o0n() {
        o0mm o0mmVarO;
        if (this.oo.mm() == 2) {
            synchronized (this.onm) {
                o0mmVarO = com.thinkup.core.common.oom.on.o(this.onm);
            }
        } else {
            o0mmVarO = null;
        }
        o0mm o0mmVarOom = this.m0n.oom();
        return com.thinkup.core.common.ooo.n0.o(o0mmVarO, o0mmVarOom) < 0 ? o0mmVarO : o0mmVarOom;
    }

    private synchronized void o0o() {
        final on0 on0VarN0o;
        if (!this.m0m.on() && this.m0m.oo()) {
            if (this.m0m.m()) {
                return;
            }
            if (this.mo.nn0()) {
                return;
            }
            final o0mm o0mmVarM = this.m0n.m(this.n0);
            if (o0mmVarM != null && (on0VarN0o = o0mmVarM.n0o()) != null) {
                this.m0m.m0();
                com.thinkup.core.mg.o.o oVar = this.mno;
                if (oVar != null) {
                    MgComparedResult mgComparedResultO = oVar.o();
                    if (mgComparedResultO == null) {
                        this.mno.o(new com.thinkup.core.mg.o.m() { // from class: com.thinkup.core.common.on.7
                            @Override // com.thinkup.core.mg.o.m
                            public final void o(MgComparedResult mgComparedResult) {
                                on.m(on0VarN0o, o0mmVarM, mgComparedResult);
                            }
                        });
                        return;
                    } else {
                        m(on0VarN0o, o0mmVarM, mgComparedResultO);
                        return;
                    }
                }
                m(on0VarN0o, o0mmVarM, null);
            }
            return;
        }
        this.m0m.on();
        this.m0m.oo();
    }

    private void om0() {
        om((o0mm) null);
    }

    private synchronized boolean omm() {
        this.m0n.n();
        this.m0n.o0();
        this.m0n.oo();
        this.m0n.mo();
        Objects.toString(this.omo);
        Objects.toString(this.mmm);
        Objects.toString(this.ono);
        return this.m0n.oo0();
    }

    private synchronized boolean omn() {
        if (this.m0n.n() == 0) {
            if (this.m0n.o0() == 0) {
                return true;
            }
        }
        return false;
    }

    private void omo() {
        com.thinkup.core.common.on.o oVarOno = ono();
        if (oVarOno == null) {
            om((o0mm) null);
            return;
        }
        o0mm unitGroupInfo = oVarOno.oo() != null ? oVarOno.oo().getUnitGroupInfo() : null;
        o(unitGroupInfo, com.thinkup.core.common.ooo.o00.o(unitGroupInfo), true);
        o(9, unitGroupInfo);
    }

    private void on0() {
        if (this.mom != null) {
            com.thinkup.core.common.o0n.o0.o().m(this.mom);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onm() {
        if (this.moo.size() == 0) {
            return;
        }
        synchronized (this.moo) {
            try {
                Iterator<TUBaseAdAdapter> it = this.moo.iterator();
                while (it.hasNext()) {
                    it.next().destory();
                }
                this.moo.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void onn() {
        if (this.m0n.ooo()) {
            List<o0mm> listM = this.m0n.m(1);
            if (listM.size() > 0) {
                o(listM, 1);
            }
        }
    }

    private com.thinkup.core.common.on.o ono() {
        n.o oVar;
        com.thinkup.core.common.on.o oVarO = com.thinkup.core.common.o.o().o(this.o, this.on);
        return (oVarO == null && (oVar = this.mo0) != null) ? oVar.o() : oVarO;
    }

    private synchronized void oo0() {
        this.m0n.m0();
        if (this.m0o != null) {
            com.thinkup.core.common.o0n.o0.o().m(this.m0o);
            this.m0o = null;
        }
    }

    private synchronized void oom() {
        if (this.n0) {
            if (this.m0m.n()) {
                return;
            }
            o0mm o0mmVar = this.omo;
            if (o0mmVar == null || !o0mmVar.onnn()) {
                List<o0mm> list = this.onn;
                if (list != null && list.size() != 0) {
                    if (this.o00) {
                        return;
                    }
                    this.o00 = true;
                    o(7, this.onn, new mm.o() { // from class: com.thinkup.core.common.on.10
                        @Override // com.thinkup.core.common.mm.o
                        public final void o(String str) {
                        }

                        @Override // com.thinkup.core.common.mm.o
                        public final void o(String str, List<o0mm> list2, List<o0mm> list3, boolean z) {
                            if (on.this.m0m.n()) {
                                String unused = on.this.mn0;
                                for (o0mm o0mmVar2 : list2) {
                                    on.this.m0n.oo(o0mmVar2);
                                    com.thinkup.core.common.oom.on.n(o0mmVar2, on.this.mo);
                                }
                                return;
                            }
                            on onVar = on.this;
                            if (onVar.oon < onVar.oo.on()) {
                                String unused2 = on.this.mn0;
                                on.this.o(list2, (List<o0mm>) null, (List<o0mm>) null, list3);
                                on.this.n0();
                                return;
                            }
                            String unused3 = on.this.mn0;
                            o0mm o0mmVarO = on.this.m0n.o(false);
                            int size = list2.size();
                            ArrayList arrayList = new ArrayList(size);
                            ArrayList arrayList2 = new ArrayList(size);
                            for (int i = 0; i < size; i++) {
                                o0mm o0mmVar3 = list2.get(i);
                                on.this.m0n.oo(o0mmVar3);
                                if (com.thinkup.core.common.ooo.n0.o(o0mmVar3, o0mmVarO) < 0) {
                                    arrayList.add(o0mmVar3);
                                } else {
                                    arrayList2.add(o0mmVar3);
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                o0mm o0mmVar4 = (o0mm) it.next();
                                on.this.o0(o0mmVar4);
                                o0mmVar4.m00(7);
                                on.this.m0n.o(o0mmVar4);
                                on.this.m(o0mmVar4, 5);
                            }
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                com.thinkup.core.common.oom.on.n((o0mm) it2.next(), on.this.mo);
                            }
                        }
                    });
                }
            }
        }
    }

    private boolean oon() {
        if (this.m0o == null || !omn()) {
            return false;
        }
        com.thinkup.core.common.o0n.o0.o().m(this.m0o);
        this.m0o.run();
        this.m0o = null;
        return true;
    }

    private synchronized boolean ooo() {
        if (this.m0n.mn()) {
            return false;
        }
        if (this.m0m.n()) {
            return false;
        }
        o0mm o0mmVar = this.omo;
        if (o0mmVar != null && o0mmVar.onnn()) {
            return false;
        }
        this.m0m.om();
        this.mmn = true;
        List<o0mm> listN0 = this.m0n.n0();
        this.m0n.m(listN0);
        o(8, listN0, new mm.o() { // from class: com.thinkup.core.common.on.9
            @Override // com.thinkup.core.common.mm.o
            public final void o(String str) {
            }

            @Override // com.thinkup.core.common.mm.o
            public final void o(String str, List<o0mm> list, List<o0mm> list2, boolean z) {
                for (o0mm o0mmVar2 : list) {
                    on.this.o0(o0mmVar2);
                    o0mmVar2.m00(8);
                    on.this.m0n.o(o0mmVar2);
                    on.this.m(o0mmVar2, 3);
                }
                if (list2 != null) {
                    Iterator<o0mm> it = list2.iterator();
                    while (it.hasNext()) {
                        on.this.m(it.next());
                    }
                }
                on onVar = on.this;
                onVar.mmn = false;
                onVar.n((com.thinkup.core.common.oom.oo) null);
            }
        });
        return true;
    }

    public final n.o m0() {
        return this.mo0;
    }

    public final com.thinkup.core.o0.n0 mo() {
        return this.oo.o();
    }

    /* renamed from: com.thinkup.core.common.on$6, reason: invalid class name */
    public class AnonymousClass6 implements com.thinkup.core.common.oom.n {
        final /* synthetic */ o0mm o;

        public AnonymousClass6(o0mm o0mmVar) {
            this.o = o0mmVar;
        }

        @Override // com.thinkup.core.common.oom.n
        public final void o(com.thinkup.core.common.on.n0 n0Var) {
            com.thinkup.core.common.oo0.n.o(on.this.o).o(1, n0Var);
            com.thinkup.core.common.ooo.on0.o(n0Var, mo.o0m.o, mo.o0m.nn, "");
        }

        @Override // com.thinkup.core.common.oom.n
        public final void o(com.thinkup.core.common.on.n0 n0Var, TUBaseAdAdapter tUBaseAdAdapter) {
            on.o(on.this, n0Var, tUBaseAdAdapter);
            if (this.o.oono() == 1) {
                on.o(on.this, tUBaseAdAdapter);
            }
        }

        @Override // com.thinkup.core.common.oom.n
        public final void o(TUBaseAdAdapter tUBaseAdAdapter, String str) {
            on.this.o(tUBaseAdAdapter, str);
        }

        @Override // com.thinkup.core.common.oom.n
        public final void o(String str, String str2) {
            on.this.o(str);
            if (this.o.oono() == 1) {
                on.this.onm();
            }
        }

        @Override // com.thinkup.core.common.oom.n
        public final void o(String str, TUBaseAdAdapter tUBaseAdAdapter, o0mm o0mmVar, com.thinkup.core.common.on.o oVar) throws Throwable {
            on.this.o(str, tUBaseAdAdapter, oVar.om(), o0mmVar);
        }

        @Override // com.thinkup.core.common.oom.n
        public final void o(String str, TUBaseAdAdapter tUBaseAdAdapter, BaseAd... baseAdArr) throws Throwable {
            ITUAdFilter iTUAdFilterO0o = com.thinkup.core.common.n.o0n.m().o0o(on.this.on);
            BaseAd baseAd = (baseAdArr == null || baseAdArr.length <= 0) ? null : baseAdArr[0];
            if (iTUAdFilterO0o != null && iTUAdFilterO0o.isAdFilter(com.thinkup.core.common.n.mn.o(tUBaseAdAdapter, 3), baseAd)) {
                com.thinkup.core.common.oom.m mVar = new com.thinkup.core.common.oom.m();
                mVar.n = 8;
                mVar.oo = tUBaseAdAdapter.getTrackingInfo().nom();
                mVar.o0 = ErrorCode.getErrorCode(ErrorCode.adSourceNotFilledError, "", "");
                mVar.om = tUBaseAdAdapter.getTrackingInfo();
                mVar.on = tUBaseAdAdapter.getUnitGroupInfo();
                on.this.o(str, mVar);
            } else {
                on.this.o(str, tUBaseAdAdapter, baseAdArr != null ? Arrays.asList(baseAdArr) : null);
            }
            if (this.o.oono() == 1) {
                on.m(on.this, tUBaseAdAdapter);
            }
        }

        @Override // com.thinkup.core.common.oom.n
        public final void o(String str, TUBaseAdAdapter tUBaseAdAdapter, com.thinkup.core.common.oom.m mVar) {
            on.this.o(str, mVar);
            if (tUBaseAdAdapter == null || tUBaseAdAdapter.getUnitGroupInfo() == null) {
                return;
            }
            tUBaseAdAdapter.getUnitGroupInfo();
            if (this.o.oono() == 1) {
                on.m(on.this, tUBaseAdAdapter);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(o0mm o0mmVar) {
        this.m0n.o0(o0mmVar);
        com.thinkup.core.common.oom.on.o(this.o, this.on, this.om, null, o0mmVar);
        this.m0n.oo(o0mmVar);
        this.m0n.n(o0mmVar);
        on(o0mmVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void om(o0mm o0mmVar) {
        this.nm = true;
        this.no = false;
        if (this.mom != null) {
            com.thinkup.core.common.o0n.o0.o().m(this.mom);
        }
        com.thinkup.core.common.oo0.oo.o(this.mo.nmm(), this.oo0, o0mmVar);
        if (!this.mmo) {
            o(this.oo0);
        }
        om();
    }

    private synchronized void oo(o0mm o0mmVar) {
        o0mmVar.onn();
        if (this.m0m.m()) {
            return;
        }
        if (this.mo.nn0()) {
            return;
        }
        com.thinkup.core.common.oom.on.mo(o0mmVar);
    }

    public final void on() {
        List<com.thinkup.core.common.oom.om> listMm = this.m0n.mm();
        synchronized (listMm) {
            try {
                if (listMm.size() > 0) {
                    o0mm o0mmVarO = listMm.remove(0).o();
                    if (!this.nm || this.oon < this.oo.on() || com.thinkup.core.common.ooo.n0.o(o0mmVarO, this.omo) < 0) {
                        this.m0n.o(o0mmVarO);
                        m(o0mmVarO, 4);
                    }
                }
                if (listMm.size() > 0) {
                    for (com.thinkup.core.common.oom.om omVar : listMm) {
                        o0mm o0mmVarO2 = omVar.o();
                        if (!this.nm || this.oon < this.oo.on() || com.thinkup.core.common.ooo.n0.o(o0mmVarO2, this.omo) < 0) {
                            int iM = omVar.m();
                            if (iM == 1) {
                                o(o0mmVarO2, 1);
                                n(iM);
                            } else if (iM == 2) {
                                o(o0mmVarO2, 2);
                                n(iM);
                            } else if (iM == 3) {
                                this.m0n.o(o0mmVarO2);
                                m(o0mmVarO2, 3);
                            }
                        }
                    }
                }
                listMm.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        n0();
    }

    private synchronized void n(int i) {
        int iNn;
        try {
            if (i != 2) {
                iNn = this.m0n.nm();
            } else {
                iNn = this.m0n.nn();
            }
            if (iNn == 0) {
                o(this.m0n.m(i), i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(o0mm o0mmVar) {
        this.oo0.putNetworkErrorMsg(o0mmVar.onn(), o0mmVar.n0(), o0mmVar.no(), ErrorCode.getErrorCode(ErrorCode.noADError, "", o0mmVar.moo()));
        this.m0n.n(o0mmVar);
    }

    private void n(o0mm o0mmVar) {
        if (o0mmVar != null) {
            try {
                if (o0mmVar.n0() == 22) {
                    this.m0n.om(o0mmVar);
                    com.thinkup.core.common.oom.on.o(o0mmVar, this.mo);
                }
            } catch (Exception unused) {
                return;
            }
        }
        if (o0mmVar != null) {
            if (o0mmVar.omo() == -11 || o0mmVar.omo() == -13) {
                this.m0n.om(o0mmVar);
                com.thinkup.core.common.oom.on.m(o0mmVar, this.mo);
            }
        }
    }

    private synchronized void o0(com.thinkup.core.common.oom.oo ooVar) {
        o0mm o0mmVar;
        TURequestingInfo tURequestingInfoOo;
        if (this.mmo) {
            mmm mmmVar = this.mm;
            if (mmmVar != null) {
                mmmVar.om = null;
            }
            return;
        }
        mmm mmmVar2 = this.mm;
        if (mmmVar2 != null && mmmVar2.om != null) {
            boolean z = true;
            if (this.on0 == null) {
                o0mmVar = this.omo;
            } else if (ooVar == null || ooVar.om() == null || ooVar.n() == null) {
                z = false;
                o0mmVar = null;
            } else {
                o0mm o0mmVarOm = ooVar.om();
                if (com.thinkup.core.common.ooo.n0.o(o0mmVarOm, this.on0) >= 0) {
                    z = false;
                    o0mmVar = o0mmVarOm;
                } else if (ooVar.n().booleanValue()) {
                    ooVar.om().onn();
                    com.thinkup.core.common.ooo.o00.o(o0mmVarOm);
                    o0mmVar = o0mmVarOm;
                } else {
                    ooVar.om().onn();
                    com.thinkup.core.common.ooo.o00.o(o0mmVarOm);
                    z = false;
                    o0mmVar = o0mmVarOm;
                }
            }
            if (z) {
                this.on0 = o0mmVar;
                tURequestingInfoOo = this.m0n.oo(o0mmVar, this.mo);
                if (tURequestingInfoOo != null) {
                    this.mm.om.onAdMultipleLoaded(tURequestingInfoOo);
                }
            } else {
                tURequestingInfoOo = null;
            }
            if (tURequestingInfoOo == null && this.m0n.o(this.n0, this.on0)) {
                this.mm.om.onAdMultipleLoaded(null);
                this.mm.om = null;
            }
        }
    }

    public final void m() {
        long jO = this.m0n.o(this.n0, this.oo.o().moo());
        if (jO > -1) {
            this.m0o = new AnonymousClass4();
        }
        if (this.m0n.on() && this.n0) {
            ooo();
        }
        o(this.m0n.o0n(), 1);
        if (this.m0o != null) {
            com.thinkup.core.common.o0n.o0.o().o(this.m0o, jO, false);
        }
        if (this.mo0 != null) {
            com.thinkup.core.common.on.n0 n0VarNmm = this.mo.nmm();
            mo0.o(n0VarNmm, this.mo0.o0(), 0, true);
            this.mo0.o(this.om, n0VarNmm);
        }
    }

    public final void oo() {
        synchronized (this.om0) {
            this.n0 = true;
            this.o0o = true;
            n((com.thinkup.core.common.oom.oo) null);
            n0();
        }
    }

    public final synchronized void o() {
        ConcurrentHashMap concurrentHashMap;
        try {
            this.m0m.o();
            synchronized (this.onm) {
                concurrentHashMap = new ConcurrentHashMap(this.onm);
            }
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                com.thinkup.core.common.oom.oo ooVar = (com.thinkup.core.common.oom.oo) ((Map.Entry) it.next()).getValue();
                if (ooVar != null) {
                    ooVar.m();
                }
            }
            if (!this.nm) {
                this.nm = true;
                omo();
            }
            n0();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void om() {
        this.mmo = true;
        ooo oooVarO = ooo.o();
        String str = this.on;
        StringBuilder sb = new StringBuilder();
        sb.append(this.oo.o().o0oo());
        om omVarO = oooVarO.o(str, sb.toString());
        if (omVarO != null) {
            omVarO.o(this.om);
            return;
        }
        com.thinkup.core.common.oo0.oo.m("AdManage is null--notifycancel", "Id:" + this.on + "--format:" + this.oo.o().o0oo(), com.thinkup.core.common.n.o0n.m().o0m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        if (r2.o0m == false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void n(com.thinkup.core.common.oom.oo r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            com.thinkup.core.common.on.o0mm r0 = r2.o0n()     // Catch: java.lang.Throwable -> L12
            boolean r1 = r2.omm     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L33
            boolean r1 = r2.n0     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L14
            boolean r1 = r2.o0o     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L1c
            goto L14
        L12:
            r3 = move-exception
            goto L69
        L14:
            com.thinkup.core.common.on.o0mm r1 = r2.omo     // Catch: java.lang.Throwable -> L12
            int r0 = com.thinkup.core.common.ooo.n0.o(r1, r0)     // Catch: java.lang.Throwable -> L12
            if (r0 <= 0) goto L20
        L1c:
            boolean r0 = r2.o0m     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L67
        L20:
            boolean r0 = r2.nm     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L2b
            com.thinkup.core.common.on.o0mm r3 = r2.omo     // Catch: java.lang.Throwable -> L12
            r0 = -1
            r2.o(r0, r3)     // Catch: java.lang.Throwable -> L12
            goto L2e
        L2b:
            r2.o0(r3)     // Catch: java.lang.Throwable -> L12
        L2e:
            r2.oom()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)
            return
        L33:
            boolean r3 = r2.n0     // Catch: java.lang.Throwable -> L12
            if (r3 == 0) goto L67
            boolean r3 = r2.mmn     // Catch: java.lang.Throwable -> L12
            if (r3 == 0) goto L3d
            monitor-exit(r2)
            return
        L3d:
            com.thinkup.core.common.o0n.m r3 = r2.m0o     // Catch: java.lang.Throwable -> L12
            if (r3 == 0) goto L5a
            boolean r3 = r2.omn()     // Catch: java.lang.Throwable -> L12
            if (r3 == 0) goto L5a
            com.thinkup.core.common.o0n.o r3 = com.thinkup.core.common.o0n.o0.o()     // Catch: java.lang.Throwable -> L12
            com.thinkup.core.common.o0n.m r0 = r2.m0o     // Catch: java.lang.Throwable -> L12
            r3.m(r0)     // Catch: java.lang.Throwable -> L12
            com.thinkup.core.common.o0n.m r3 = r2.m0o     // Catch: java.lang.Throwable -> L12
            r3.run()     // Catch: java.lang.Throwable -> L12
            r3 = 0
            r2.m0o = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)
            return
        L5a:
            boolean r3 = r2.omm()     // Catch: java.lang.Throwable -> L12
            if (r3 == 0) goto L67
            boolean r3 = r2.nm     // Catch: java.lang.Throwable -> L12
            if (r3 != 0) goto L67
            r2.omo()     // Catch: java.lang.Throwable -> L12
        L67:
            monitor-exit(r2)
            return
        L69:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.n(com.thinkup.core.common.oom.oo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void oo(int r9) {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "placementId:"
            r0.<init>(r1)
            java.lang.String r1 = r8.on
            r0.append(r1)
            java.lang.String r1 = ";result_callback:success;loadType:"
            r0.append(r1)
            com.thinkup.core.common.on.mmm r1 = r8.mm
            int r1 = r1.n
            r0.append(r1)
            java.lang.String r1 = ";"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Mediation"
            com.thinkup.core.common.ooo.on0.o(r1, r0)
            android.content.Context r0 = r8.o
            com.thinkup.core.common.oom r0 = com.thinkup.core.common.oom.o(r0)
            java.lang.String r1 = r8.on
            java.lang.String r2 = r8.om
            r3 = 1
            r0.o(r1, r2, r3)
            com.thinkup.core.common.on.mmm r0 = r8.mm
            if (r0 == 0) goto L9c
            com.thinkup.core.common.nm r0 = r0.oo
            if (r0 == 0) goto L9c
            r1 = 0
            com.thinkup.core.common.on.oo00 r0 = r8.oo     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L86
            com.thinkup.core.o0.n0 r0 = r0.o()     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L86
            com.thinkup.core.common.ooo r2 = com.thinkup.core.common.ooo.o()     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            java.lang.String r4 = r8.on     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            r5.<init>()     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            com.thinkup.core.common.on.oo00 r6 = r8.oo     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            com.thinkup.core.o0.n0 r6 = r6.o()     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            int r6 = r6.o0oo()     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            r5.append(r6)     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            com.thinkup.core.common.om r2 = r2.o(r4, r5)     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            if (r2 == 0) goto L86
            com.thinkup.core.common.on.n0 r2 = r8.mo     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            com.thinkup.core.common.om.o(r0, r2)     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            com.thinkup.core.common.on.n0 r2 = r8.mo     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            com.thinkup.core.common.om.m(r0, r2)     // Catch: java.lang.Throwable -> L74 com.thinkup.core.common.on.mn -> L76
            goto L86
        L74:
            r0 = move-exception
            goto L83
        L76:
            r0 = move-exception
            com.thinkup.core.common.on.mmm r2 = r8.mm     // Catch: java.lang.Throwable -> L74
            com.thinkup.core.common.nm r4 = r2.oo     // Catch: java.lang.Throwable -> L74
            com.thinkup.core.common.on.oo00 r5 = r8.oo     // Catch: java.lang.Throwable -> L74
            com.thinkup.core.api.AdError r0 = r0.o     // Catch: java.lang.Throwable -> L74
            r4.o(r3, r2, r5, r0)     // Catch: java.lang.Throwable -> L74
            goto L98
        L83:
            r0.printStackTrace()
        L86:
            r8.o0(r1)
            com.thinkup.core.common.on.mmm r0 = r8.mm
            com.thinkup.core.common.nm r2 = r0.oo
            boolean r4 = r8.omn
            if (r4 == 0) goto L92
            goto L93
        L92:
            r3 = 2
        L93:
            com.thinkup.core.common.on.oo00 r4 = r8.oo
            r2.o(r3, r0, r4, r9)
        L98:
            com.thinkup.core.common.on.mmm r9 = r8.mm
            r9.oo = r1
        L9c:
            com.thinkup.core.n.m r2 = com.thinkup.core.n.m.o()
            java.lang.String r3 = r8.on
            java.lang.String r4 = r8.om
            com.thinkup.core.common.on.oo00 r9 = r8.oo
            com.thinkup.core.o0.n0 r9 = r9.o()
            int r5 = r9.o0no()
            com.thinkup.core.common.on.mmm r6 = r8.mm
            com.thinkup.core.common.oom.on r9 = r8.m0n
            com.thinkup.core.common.on.omn r9 = r9.m()
            com.thinkup.core.common.on.o0mm r7 = r9.o()
            r2.o(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.oo(int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(final o0mm o0mmVar, final int i) {
        final com.thinkup.core.common.oom.oo ooVar = new com.thinkup.core.common.oom.oo(o0mmVar, i);
        final String strO = ooVar.o();
        this.onm.put(strO, ooVar);
        this.m0n.o(1, i);
        com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.core.common.on.5
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String string;
                synchronized (on.this) {
                    try {
                        if (on.this.m0m.m()) {
                            on.this.onm.remove(strO);
                            return;
                        }
                        if (moo.o(o0mmVar) && TextUtils.isEmpty(ooo.o().o(on.this.on, o0mmVar.n0()))) {
                            ooo.o().o(on.this.on, o0mmVar.n0(), o0mmVar.o00());
                        }
                        boolean zO = on.o(i);
                        com.thinkup.core.common.on.n0 n0VarNmm = on.this.mo.nmm();
                        if (zO) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(o0mmVar.n0());
                            string = sb.toString();
                        } else {
                            string = on.this.o0n;
                        }
                        n0VarNmm.o0n(string);
                        mo0.o(n0VarNmm, o0mmVar, on.this.oom, true);
                        n0VarNmm.o00(SystemClock.elapsedRealtime() - on.this.ooo);
                        if (on.this.o(n0VarNmm, o0mmVar, i, strO)) {
                            return;
                        }
                        String unused = on.this.mn0;
                        o0mmVar.toString();
                        boolean zO2 = com.thinkup.core.common.oom.on.o(on.this.on, o0mmVar, n0VarNmm);
                        on.this.oom++;
                        if (zO2) {
                            com.thinkup.core.common.oom.m mVar = new com.thinkup.core.common.oom.m();
                            mVar.n = 6;
                            mVar.o0 = ErrorCode.getErrorCode(ErrorCode.noADError, "", "Bid result has expired.");
                            mVar.oo = 0L;
                            mVar.om = n0VarNmm;
                            mVar.on = o0mmVar;
                            on.this.o(strO, mVar);
                            return;
                        }
                        int iO0m0 = o0mmVar.o0m0();
                        if (iO0m0 > 0) {
                            n0VarNmm.oo0 = iO0m0;
                        } else {
                            on onVar = on.this;
                            if (onVar.no && onVar.oon < onVar.oo.on()) {
                                n0VarNmm.oo0 = 5;
                            }
                        }
                        on.o(on.this, ooVar, n0VarNmm, o0mmVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    private void o(Map<String, Object> map) {
        this.m0 = map;
    }

    private void o(com.thinkup.core.common.on.n0 n0Var) {
        this.mo = n0Var;
    }

    private void m(com.thinkup.core.common.on.n0 n0Var, TUBaseAdAdapter tUBaseAdAdapter) {
        com.thinkup.core.common.n.n nVar = this.mn;
        if (nVar != null) {
            nVar.onAdSourceLoadFilled(n0Var);
        }
        o(n0Var, (AdError) null, o.m.m, tUBaseAdAdapter.getUnitGroupInfo());
        com.thinkup.core.common.ooo.o0.o().o(n0Var, tUBaseAdAdapter.getUnitGroupInfo(), 4);
    }

    public final void o(com.thinkup.core.common.n.n nVar) {
        this.mn = nVar;
    }

    public final void o(mmm mmmVar) {
        this.mm = mmmVar;
    }

    private synchronized void o(List<o0mm> list, int i) {
        if (!this.m0m.m() && !this.m0m.n() && list != null && list.size() != 0) {
            this.m0n.o(list);
            this.m0n.o0();
            Iterator<o0mm> it = list.iterator();
            while (it.hasNext()) {
                m(it.next(), i);
            }
        }
    }

    private void on(o0mm o0mmVar) {
        if (o0mmVar != null && com.thinkup.core.common.oom.on.mm(o0mmVar) > com.thinkup.core.common.ooo.o00.o(this.mmm)) {
            o0mmVar.toString();
            this.mmm = o0mmVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o0(int r9) {
        /*
            r8 = this;
            r8.ooo()
            boolean r0 = r8.mmo
            if (r0 != 0) goto Lc4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "placementId:"
            r0.<init>(r1)
            java.lang.String r1 = r8.on
            r0.append(r1)
            java.lang.String r1 = ";result_callback:success;loadType:"
            r0.append(r1)
            com.thinkup.core.common.on.mmm r1 = r8.mm
            int r1 = r1.n
            r0.append(r1)
            java.lang.String r1 = ";"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Mediation"
            com.thinkup.core.common.ooo.on0.o(r1, r0)
            android.content.Context r0 = r8.o
            com.thinkup.core.common.oom r0 = com.thinkup.core.common.oom.o(r0)
            java.lang.String r1 = r8.on
            java.lang.String r2 = r8.om
            r3 = 1
            r0.o(r1, r2, r3)
            com.thinkup.core.common.on.mmm r0 = r8.mm
            if (r0 == 0) goto La3
            com.thinkup.core.common.nm r0 = r0.oo
            if (r0 == 0) goto La3
            r1 = 0
            com.thinkup.core.common.on.oo00 r0 = r8.oo     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L8d
            com.thinkup.core.o0.n0 r0 = r0.o()     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L8d
            com.thinkup.core.common.ooo r2 = com.thinkup.core.common.ooo.o()     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            java.lang.String r4 = r8.on     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            r5.<init>()     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            com.thinkup.core.common.on.oo00 r6 = r8.oo     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            com.thinkup.core.o0.n0 r6 = r6.o()     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            int r6 = r6.o0oo()     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            r5.append(r6)     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            com.thinkup.core.common.om r2 = r2.o(r4, r5)     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            if (r2 == 0) goto L8d
            com.thinkup.core.common.on.n0 r2 = r8.mo     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            com.thinkup.core.common.om.o(r0, r2)     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            com.thinkup.core.common.on.n0 r2 = r8.mo     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            com.thinkup.core.common.om.m(r0, r2)     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            goto L8d
        L7b:
            r0 = move-exception
            goto L8a
        L7d:
            r0 = move-exception
            com.thinkup.core.common.on.mmm r2 = r8.mm     // Catch: java.lang.Throwable -> L7b
            com.thinkup.core.common.nm r4 = r2.oo     // Catch: java.lang.Throwable -> L7b
            com.thinkup.core.common.on.oo00 r5 = r8.oo     // Catch: java.lang.Throwable -> L7b
            com.thinkup.core.api.AdError r0 = r0.o     // Catch: java.lang.Throwable -> L7b
            r4.o(r3, r2, r5, r0)     // Catch: java.lang.Throwable -> L7b
            goto L9f
        L8a:
            r0.printStackTrace()
        L8d:
            r8.o0(r1)
            com.thinkup.core.common.on.mmm r0 = r8.mm
            com.thinkup.core.common.nm r2 = r0.oo
            boolean r4 = r8.omn
            if (r4 == 0) goto L99
            goto L9a
        L99:
            r3 = 2
        L9a:
            com.thinkup.core.common.on.oo00 r4 = r8.oo
            r2.o(r3, r0, r4, r9)
        L9f:
            com.thinkup.core.common.on.mmm r9 = r8.mm
            r9.oo = r1
        La3:
            com.thinkup.core.n.m r2 = com.thinkup.core.n.m.o()
            java.lang.String r3 = r8.on
            java.lang.String r4 = r8.om
            com.thinkup.core.common.on.oo00 r9 = r8.oo
            com.thinkup.core.o0.n0 r9 = r9.o()
            int r5 = r9.o0no()
            com.thinkup.core.common.on.mmm r6 = r8.mm
            com.thinkup.core.common.oom.on r9 = r8.m0n
            com.thinkup.core.common.on.omn r9 = r9.m()
            com.thinkup.core.common.on.o0mm r7 = r9.o()
            r2.o(r3, r4, r5, r6, r7)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.o0(int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m(com.thinkup.core.common.on.on0 r1, com.thinkup.core.common.on.o0mm r2, com.thinkup.core.mg.api.MgComparedResult r3) {
        /*
            if (r3 == 0) goto L13
            boolean r0 = r3.isMgWin()
            if (r0 == 0) goto La
            r3 = 0
            goto L14
        La:
            boolean r3 = r3.isCompared()
            if (r3 == 0) goto L13
            r3 = 34
            goto L14
        L13:
            r3 = 2
        L14:
            if (r3 <= 0) goto L19
            com.thinkup.core.m.o0.n.o(r1, r2, r3)
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.m(com.thinkup.core.common.on.on0, com.thinkup.core.common.on.o0mm, com.thinkup.core.mg.api.MgComparedResult):void");
    }

    private void m(com.thinkup.core.common.oom.oo ooVar) {
        if (ooVar.n() == null || !ooVar.n().booleanValue() || ooVar.oo() == 2 || !ooVar.n().booleanValue()) {
            return;
        }
        this.oon++;
    }

    public final boolean n() {
        if (this.nm) {
            return true;
        }
        return this.n0 && this.m0n.n() == 0 && this.m0n.no() == 0;
    }

    private synchronized void o(o0mm o0mmVar, int i) {
        this.m0n.m(o0mmVar, i);
    }

    private void m(long j) {
        com.thinkup.core.common.o0n.o0.o().o(this.mom, j, false);
    }

    private synchronized void o(o0mm o0mmVar) {
        this.m0n.m(o0mmVar);
    }

    private void m(TUBaseAdAdapter tUBaseAdAdapter) {
        if (tUBaseAdAdapter == null) {
            return;
        }
        synchronized (this.moo) {
            this.moo.remove(tUBaseAdAdapter);
        }
    }

    public final void o(List<o0mm> list, List<o0mm> list2, List<o0mm> list3, List<o0mm> list4) {
        boolean zO;
        String str;
        synchronized (this.om0) {
            if (list2 != null) {
                try {
                    Iterator<o0mm> it = list2.iterator();
                    while (it.hasNext()) {
                        m(it.next());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (list4 != null && !list4.isEmpty()) {
                for (o0mm o0mmVar : list4) {
                    if (o0mmVar != null) {
                        try {
                            if (o0mmVar.n0() == 22) {
                                this.m0n.om(o0mmVar);
                                com.thinkup.core.common.oom.on.o(o0mmVar, this.mo);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (o0mmVar != null && (o0mmVar.omo() == -11 || o0mmVar.omo() == -13)) {
                        this.m0n.om(o0mmVar);
                        com.thinkup.core.common.oom.on.m(o0mmVar, this.mo);
                    }
                }
            }
            if (list3 != null) {
                this.onn.addAll(list3);
            }
            if (list != null && list.size() != 0) {
                this.m0m.om();
                m0 m0Var = this.mnm;
                boolean zOo = m0Var == null ? false : m0Var.oo();
                m0 m0Var2 = this.mnm;
                boolean zO0 = m0Var2 == null ? false : m0Var2.o0();
                if (!this.n0 && zO0 && zOo) {
                    o(list);
                    return;
                }
                o0mm o0mmVar2 = list.get(0);
                boolean zO2 = com.thinkup.core.common.oom.on.o(o0mmVar2, this.m0m);
                if (zOo && !zO0) {
                    zO = this.m0n.o(o0mmVar2, false);
                } else {
                    zO = this.m0n.o(o0mmVar2, true);
                }
                if (zO2 || zO) {
                    if (!this.nm) {
                        str = "1";
                    } else {
                        str = this.no ? "2" : "3";
                    }
                    String str2 = str;
                    String str3 = "1";
                    if (zO2) {
                        str3 = "1";
                    } else if (zO) {
                        str3 = "2";
                    }
                    com.thinkup.core.common.oo0.oo.o(this.mo, o0mmVar2.n0(), o0mmVar2.onn(), com.thinkup.core.common.ooo.o00.o(o0mmVar2), com.thinkup.core.common.ooo.o00.m(o0mmVar2), str2, str3, o0mmVar2.m00o(), o0mmVar2.m00m());
                    if (o0mmVar2.o0on()) {
                        this.mon = o0mmVar2;
                    }
                    o0(o0mmVar2);
                    list.remove(0);
                    this.m0n.o(o0mmVar2);
                    m(o0mmVar2, 3);
                }
                o(list);
                onn();
            }
        }
    }

    public static /* synthetic */ void m(on onVar, TUBaseAdAdapter tUBaseAdAdapter) {
        if (tUBaseAdAdapter != null) {
            synchronized (onVar.moo) {
                onVar.moo.remove(tUBaseAdAdapter);
            }
        }
    }

    public final void o0() {
        this.o0o = true;
        n((com.thinkup.core.common.oom.oo) null);
    }

    private void o(List<o0mm> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        for (o0mm o0mmVar : list) {
            o0(o0mmVar);
            o(o0mmVar, 1);
        }
    }

    public final void o(com.thinkup.core.common.oom.m0 m0Var) {
        this.m0n = new com.thinkup.core.common.oom.on(m0Var);
        this.n0 = m0Var.mo;
        this.om = m0Var.m;
        this.on = m0Var.o;
        this.oo = m0Var.n;
        this.n = m0Var.mm;
        this.o0n = com.thinkup.core.common.oom.on.n(m0Var.o0);
    }

    public final void o(m0 m0Var) {
        this.mnm = m0Var;
        this.ooo = SystemClock.elapsedRealtime();
        com.thinkup.core.common.o0n.o0.o().o(this.mom, this.oo.m0(), false);
        if (this.oo.mo() >= 0) {
            this.m00 = new AnonymousClass3();
            this.oo.mo();
            com.thinkup.core.common.o0n.o0.o().o(this.m00, this.oo.mo(), false);
        }
    }

    private void o(long j) {
        if (this.m0o != null) {
            com.thinkup.core.common.o0n.o0.o().o(this.m0o, j, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean o(com.thinkup.core.common.on.n0 n0Var, o0mm o0mmVar, int i, String str) {
        com.thinkup.core.common.on.on onVarN = ooo.o().n(this.on);
        if (onVarN == null || !onVarN.o(o0mmVar)) {
            return false;
        }
        com.thinkup.core.common.ooo.on0.o(this.on, n0Var, "Can't Load On Showing", o0mmVar, -1, -1);
        com.thinkup.core.common.oo0.oo.o(n0Var, 7, ErrorCode.getErrorCode(ErrorCode.loadInShowingFilter, "", "Can't Load On Showing"));
        ooo.o().o(this.on, onVarN.o(), this.om);
        this.m0n.o(o0mmVar, i);
        o(o0mmVar);
        this.m0n.o(i);
        this.onm.remove(str);
        this.m0n.o(-1, i);
        o(this.m0n.m(i), i);
        return true;
    }

    private void o(com.thinkup.core.common.oom.oo ooVar, com.thinkup.core.common.on.n0 n0Var, o0mm o0mmVar) throws JSONException {
        com.thinkup.core.common.oom.o0 o0Var = new com.thinkup.core.common.oom.o0();
        o0Var.o = this.o;
        o0Var.m = this.m;
        o0Var.n = this.om;
        o0Var.o0 = this.on;
        o0Var.oo = this.oo.o();
        o0Var.om = this.m0;
        o0Var.on = this.oom;
        o0Var.m0 = n0Var;
        o0Var.mo = this.m0n.o0m();
        ooVar.o(o0Var);
        ooVar.o(new AnonymousClass6(o0mmVar));
        ooVar.o(this.ono);
    }

    private void o(com.thinkup.core.common.on.n0 n0Var, TUBaseAdAdapter tUBaseAdAdapter) {
        com.thinkup.core.common.n.n nVar = this.mn;
        if (nVar != null) {
            nVar.onAdSourceAttempt(n0Var);
        }
        if (tUBaseAdAdapter != null) {
            o(n0Var, (AdError) null, o.m.o, tUBaseAdAdapter.getUnitGroupInfo());
        }
        if (tUBaseAdAdapter != null) {
            com.thinkup.core.common.ooo.o0.o().o(n0Var, tUBaseAdAdapter.getUnitGroupInfo(), 3);
        }
    }

    private void o(com.thinkup.core.common.on.n0 n0Var, AdError adError, o0mm o0mmVar) {
        com.thinkup.core.common.n.n nVar = this.mn;
        if (nVar != null) {
            nVar.onAdSourceLoadFail(n0Var, adError);
        }
        o(n0Var, adError, o.m.n, o0mmVar);
    }

    private void o(com.thinkup.core.common.on.n0 n0Var, AdError adError, int i, o0mm o0mmVar) {
        String platformCode;
        String platformMSG;
        if (n0Var == null) {
            return;
        }
        if (n0Var.moo() && i == o.m.o) {
            n0Var.mon();
            return;
        }
        com.thinkup.core.common.oom.o.m.o0 o0Var = (com.thinkup.core.common.oom.o.m.o0) com.thinkup.core.common.oom.o.o.o0.o(n0Var.oomm(), com.thinkup.core.common.oom.o.m.o0.class);
        if (o0Var != null) {
            if (adError != null) {
                platformCode = adError.getPlatformCode();
                platformMSG = adError.getPlatformMSG();
            } else {
                platformCode = "";
                platformMSG = "";
            }
            o0Var.o(com.thinkup.core.common.on.mo0.o(n0Var, platformCode, platformMSG, i));
        }
        com.thinkup.core.o.n.o();
        if (i == o.m.o) {
            com.thinkup.core.o.n.o(this.o, o0mmVar, n0Var.oomm());
            return;
        }
        if (i == o.m.n) {
            com.thinkup.core.o.n.m(this.o, o0mmVar, n0Var.oomm());
        } else if (i == o.m.m) {
            Context context = this.o;
            n0Var.oomm();
            com.thinkup.core.o.n.m(context, o0mmVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(String str, TUBaseAdAdapter tUBaseAdAdapter, BaseAd baseAd, o0mm o0mmVar) throws Throwable {
        try {
            try {
                com.thinkup.core.common.oom.oo ooVarRemove = this.onm.remove(str);
                if (ooVarRemove == null) {
                    return;
                }
                o(ooVarRemove, tUBaseAdAdapter, o0mmVar, tUBaseAdAdapter.getTrackingInfo(), true, baseAd);
                o0mmVar.toString();
                o(o0mmVar);
                oo0();
                m(tUBaseAdAdapter.getTrackingInfo(), tUBaseAdAdapter);
                o0mmVar.onn();
                o(ooVarRemove);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00da A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:20:0x0046, B:22:0x0055, B:24:0x005f, B:27:0x0067, B:29:0x007b, B:31:0x008e, B:33:0x0093, B:35:0x0099, B:37:0x009f, B:39:0x00a7, B:43:0x00b5, B:45:0x00bd, B:48:0x00c9, B:49:0x00d4, B:51:0x00f0, B:50:0x00da, B:30:0x0085, B:56:0x010b), top: B:58:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void o(java.lang.String r11, com.thinkup.core.api.TUBaseAdAdapter r12, java.util.List<? extends com.thinkup.core.api.BaseAd> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.o(java.lang.String, com.thinkup.core.api.TUBaseAdAdapter, java.util.List):void");
    }

    private synchronized void o(o0mm o0mmVar, com.thinkup.core.common.on.n0 n0Var) {
        o0mmVar.onn();
        com.thinkup.core.common.oom.on.o0(o0mmVar, n0Var);
    }

    private void o(com.thinkup.core.common.oom.oo ooVar, TUBaseAdAdapter tUBaseAdAdapter, o0mm o0mmVar, com.thinkup.core.common.on.n0 n0Var, boolean z, BaseAd... baseAdArr) {
        n0Var.no(moo.o(o0mmVar, tUBaseAdAdapter));
        double dO = ooVar.oo() != 2 ? com.thinkup.core.common.ooo.o00.o(o0mmVar) : 0.0d;
        o(o0mmVar, dO, z);
        com.thinkup.core.m.o0.n.o(tUBaseAdAdapter, o0mmVar, n0Var, baseAdArr);
        this.m0n.m0(o0mmVar);
        double d = this.mm0;
        if (d <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            n0Var.oom = 0;
        } else if (d < dO) {
            n0Var.oom = 2;
        } else {
            n0Var.oom = 1;
        }
        com.thinkup.core.common.oom.on.o(this.o, this.on, this.om, o0mmVar, null);
    }

    private void o(com.thinkup.core.common.oom.oo ooVar) {
        boolean zO0 = ooVar.o0();
        if (zO0) {
            this.m0n.o(-1, ooVar.oo());
        }
        m(ooVar);
        n(ooVar);
        if (this.mo0 != null && this.m0n.m().o() != this.mo0.o0() && com.thinkup.core.common.ooo.n0.o(this.omo, this.mo0.o0()) <= 0) {
            com.thinkup.core.common.ooo.o00.o(this.omo);
            com.thinkup.core.common.ooo.o00.o(this.mo0.o0());
            this.mo0.n();
        }
        if (!zO0) {
            n0();
            return;
        }
        ooVar.oo();
        this.m0n.o(ooVar.oo());
        o(this.m0n.m(ooVar.oo()), ooVar.oo());
        n0();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(final int r9, com.thinkup.core.common.on.o0mm r10) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.o(int, com.thinkup.core.common.on.o0mm):void");
    }

    private void o(int i, List<o0mm> list, final mm.o oVar) {
        boolean z = this.mon != null || moo.o(this.onn);
        o0om o0omVar = new o0om();
        o0omVar.m = this.o;
        o0omVar.n = this.mm;
        o0omVar.o0 = this.om;
        o0omVar.oo = this.on;
        o0omVar.om = this.oo.o().o0oo();
        o0omVar.on = this.oo.mn();
        o0omVar.m0 = this.oo.n0();
        mo.o();
        o0omVar.n0 = mo.o(this.oo.o(), z);
        mo.o();
        o0omVar.nn = mo.o(this.oo.o());
        mo.o();
        o0omVar.o00 = mo.m(this.oo.o());
        o0omVar.mm = list;
        o0omVar.nm = this.oo;
        o0omVar.o0n = this.mo;
        o0omVar.o0o = this.m0;
        o0omVar.oom = this.m0n.o00();
        o0omVar.oon = this.m0n.o0o();
        o0omVar.om0 = this.m0n.o0m();
        o0omVar.no = z;
        o0omVar.oo0 = i;
        o0omVar.ooo = this.m0n.o(list, this.mmm);
        o0omVar.omo = this.m0n.o();
        com.thinkup.core.m.m0 m0Var = new com.thinkup.core.m.m0(o0omVar);
        m0Var.o(TUSDK.isNetworkLogDebug());
        m0Var.o(new mm.o() { // from class: com.thinkup.core.common.on.2
            @Override // com.thinkup.core.common.mm.o
            public final void o(String str, List<o0mm> list2, List<o0mm> list3, boolean z2) {
                mm.o oVar2 = oVar;
                if (oVar2 != null) {
                    oVar2.o(str, list2, list3, z2);
                }
            }

            @Override // com.thinkup.core.common.mm.o
            public final void o(String str) {
                mm.o oVar2 = oVar;
                if (oVar2 != null) {
                    oVar2.o(str);
                }
            }
        });
    }

    public final synchronized void o(String str, com.thinkup.core.common.oom.m mVar) {
        try {
            com.thinkup.core.common.on.n0 n0Var = mVar.om;
            o0mm o0mmVar = mVar.on;
            AdError adError = mVar.o0;
            long j = mVar.oo;
            int i = mVar.m0;
            String strMon = n0Var.mon();
            com.thinkup.core.common.oom.oo ooVarRemove = this.onm.remove(str);
            if (ooVarRemove == null) {
                return;
            }
            o0mmVar.toString();
            o(o0mmVar);
            this.oo0.putNetworkErrorMsg(strMon, n0Var.n0n(), n0Var.ooon(), adError);
            if (i == 0) {
                com.thinkup.core.common.oo0.oo.o(n0Var, mVar.n, adError, j);
            } else {
                StringBuilder sb = new StringBuilder("requestId=");
                sb.append(this.om);
                sb.append(", networkFirmId=");
                sb.append(n0Var.n0n());
                sb.append(", adSourceId=");
                sb.append(n0Var.mon());
                sb.append(", format=");
                sb.append(n0Var.oon0());
                on0 on0VarN0o = o0mmVar.n0o();
                if (on0VarN0o != null) {
                    sb.append(", hasShow=");
                    sb.append(on0VarN0o.o00());
                    sb.append(", bidId=");
                    sb.append(on0VarN0o.token);
                    sb.append(", tpBidId=");
                    sb.append(on0VarN0o.on);
                }
                com.thinkup.core.common.oo0.oo.m("unexpected request failed", sb.toString(), com.thinkup.core.common.n.o0n.m().o0m());
            }
            if (j > 0) {
                com.thinkup.core.common.n.n nVar = this.mn;
                if (nVar != null) {
                    nVar.onAdSourceLoadFail(n0Var, adError);
                }
                o(n0Var, adError, o.m.n, o0mmVar);
            }
            com.thinkup.core.common.ooo.on0.o(n0Var, mo.o0m.m, mo.o0m.nm, adError.printStackTrace());
            o(o0mmVar, this.mo);
            o(ooVarRemove);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(String str) {
        if (this.m0m.m()) {
            return;
        }
        o(this.onm.get(str));
    }

    public final synchronized void o(double d, o0mm o0mmVar) {
        try {
            onm();
            if (!this.m0m.on() && o0mmVar != null && o0mmVar.oo0()) {
                this.m0m.m0();
            }
            if (d > this.mm0) {
                this.mm0 = d;
            }
            int iO0oo = this.oo.o().o0oo();
            if (iO0oo == 0 || iO0oo == 2) {
                return;
            }
            this.m0m.o0();
            ooo oooVarO = ooo.o();
            String str = this.on;
            StringBuilder sb = new StringBuilder();
            sb.append(this.oo.o().o0oo());
            om omVarO = oooVarO.o(str, sb.toString());
            if (omVarO != null) {
                omVarO.o(this.om);
            } else {
                com.thinkup.core.common.oo0.oo.m("AdManage is null--notifyimpression", "Id:" + this.on + "--format:" + this.oo.o().o0oo(), com.thinkup.core.common.n.o0n.m().o0m());
            }
            if (!this.nm) {
                o(10, o0mmVar);
            }
            n0();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void o(TUBaseAdAdapter tUBaseAdAdapter, String str) {
        if (tUBaseAdAdapter != null) {
            str.getClass();
            switch (str) {
                case "0":
                    tUBaseAdAdapter.setRequestNum(tUBaseAdAdapter.getUnitGroupInfo().ono());
                    break;
                case "4":
                    tUBaseAdAdapter.setFetchAdTimeout(this.mm.m0);
                    break;
                case "50":
                    com.thinkup.core.common.n.n nVar = this.mm.o0;
                    if (nVar instanceof com.thinkup.core.common.n.o0) {
                        ((com.thinkup.core.common.n.o0) nVar).onPrepareAdapterLoad(tUBaseAdAdapter);
                        break;
                    }
                    break;
            }
        }
    }

    private void o(AdError adError) {
        nm nmVar;
        com.thinkup.core.common.ooo.on0.o("Mediation", "placementId:" + this.on + ";result_callback:fail;loadType:" + this.mm.n + ";");
        oom.o(this.o).o(this.on, this.om, false);
        mmm mmmVar = this.mm;
        if (mmmVar == null || (nmVar = mmmVar.oo) == null) {
            return;
        }
        nmVar.o(2, mmmVar, this.oo, adError);
        this.mm.oo = null;
    }

    private void o(o0mm o0mmVar, double d, boolean z) {
        if (o0mmVar == null) {
            return;
        }
        this.omm = true;
        on(o0mmVar);
        if (d == AudioStats.AUDIO_AMPLITUDE_NONE) {
            if (this.omo == null && (!z || !this.omn)) {
                this.omn = !z;
            }
        } else if (com.thinkup.core.common.ooo.n0.o(o0mmVar, this.omo) < 0) {
            this.omo = o0mmVar;
            if (!z || !this.omn) {
                this.omn = !z;
            }
        }
        o0mm o0mmVar2 = this.ono;
        if (o0mmVar2 == null || com.thinkup.core.common.ooo.n0.o(o0mmVar2, o0mmVar) < 0) {
            this.ono = o0mmVar;
        }
        boolean zOn = this.m0n.on(o0mmVar);
        if (this.nm && this.no && zOn) {
            com.thinkup.core.n.m.o().o(this.on, this.om, this.oo.o().o0no(), this.mm, this.m0n.m().o());
        }
    }

    private void o(TUBaseAdAdapter tUBaseAdAdapter) {
        if (tUBaseAdAdapter == null) {
            return;
        }
        synchronized (this.moo) {
            this.moo.add(tUBaseAdAdapter);
        }
    }

    private String o(com.thinkup.core.common.on.n0 n0Var, o0mm o0mmVar) {
        StringBuilder sb = new StringBuilder("requestId=");
        sb.append(this.om);
        sb.append(", networkFirmId=");
        sb.append(n0Var.n0n());
        sb.append(", adSourceId=");
        sb.append(n0Var.mon());
        sb.append(", format=");
        sb.append(n0Var.oon0());
        on0 on0VarN0o = o0mmVar.n0o();
        if (on0VarN0o != null) {
            sb.append(", hasShow=");
            sb.append(on0VarN0o.o00());
            sb.append(", bidId=");
            sb.append(on0VarN0o.token);
            sb.append(", tpBidId=");
            sb.append(on0VarN0o.on);
        }
        return sb.toString();
    }

    public static /* synthetic */ void o(on onVar, com.thinkup.core.common.oom.oo ooVar, com.thinkup.core.common.on.n0 n0Var, o0mm o0mmVar) throws JSONException {
        com.thinkup.core.common.oom.o0 o0Var = new com.thinkup.core.common.oom.o0();
        o0Var.o = onVar.o;
        o0Var.m = onVar.m;
        o0Var.n = onVar.om;
        o0Var.o0 = onVar.on;
        o0Var.oo = onVar.oo.o();
        o0Var.om = onVar.m0;
        o0Var.on = onVar.oom;
        o0Var.m0 = n0Var;
        o0Var.mo = onVar.m0n.o0m();
        ooVar.o(o0Var);
        ooVar.o(onVar.new AnonymousClass6(o0mmVar));
        ooVar.o(onVar.ono);
    }

    public static /* synthetic */ void o(on onVar, com.thinkup.core.common.on.n0 n0Var, TUBaseAdAdapter tUBaseAdAdapter) {
        com.thinkup.core.common.n.n nVar = onVar.mn;
        if (nVar != null) {
            nVar.onAdSourceAttempt(n0Var);
        }
        if (tUBaseAdAdapter != null) {
            onVar.o(n0Var, (AdError) null, o.m.o, tUBaseAdAdapter.getUnitGroupInfo());
        }
        if (tUBaseAdAdapter != null) {
            com.thinkup.core.common.ooo.o0.o().o(n0Var, tUBaseAdAdapter.getUnitGroupInfo(), 3);
        }
    }

    public static /* synthetic */ void o(on onVar, TUBaseAdAdapter tUBaseAdAdapter) {
        if (tUBaseAdAdapter != null) {
            synchronized (onVar.moo) {
                onVar.moo.add(tUBaseAdAdapter);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void o(com.thinkup.core.common.on r8, int r9) {
        /*
            r8.ooo()
            boolean r0 = r8.mmo
            if (r0 != 0) goto Lc4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "placementId:"
            r0.<init>(r1)
            java.lang.String r1 = r8.on
            r0.append(r1)
            java.lang.String r1 = ";result_callback:success;loadType:"
            r0.append(r1)
            com.thinkup.core.common.on.mmm r1 = r8.mm
            int r1 = r1.n
            r0.append(r1)
            java.lang.String r1 = ";"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Mediation"
            com.thinkup.core.common.ooo.on0.o(r1, r0)
            android.content.Context r0 = r8.o
            com.thinkup.core.common.oom r0 = com.thinkup.core.common.oom.o(r0)
            java.lang.String r1 = r8.on
            java.lang.String r2 = r8.om
            r3 = 1
            r0.o(r1, r2, r3)
            com.thinkup.core.common.on.mmm r0 = r8.mm
            if (r0 == 0) goto La3
            com.thinkup.core.common.nm r0 = r0.oo
            if (r0 == 0) goto La3
            r1 = 0
            com.thinkup.core.common.on.oo00 r0 = r8.oo     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L8d
            com.thinkup.core.o0.n0 r0 = r0.o()     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L8d
            com.thinkup.core.common.ooo r2 = com.thinkup.core.common.ooo.o()     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            java.lang.String r4 = r8.on     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            r5.<init>()     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            com.thinkup.core.common.on.oo00 r6 = r8.oo     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            com.thinkup.core.o0.n0 r6 = r6.o()     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            int r6 = r6.o0oo()     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            r5.append(r6)     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            com.thinkup.core.common.om r2 = r2.o(r4, r5)     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            if (r2 == 0) goto L8d
            com.thinkup.core.common.on.n0 r2 = r8.mo     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            com.thinkup.core.common.om.o(r0, r2)     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            com.thinkup.core.common.on.n0 r2 = r8.mo     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            com.thinkup.core.common.om.m(r0, r2)     // Catch: java.lang.Throwable -> L7b com.thinkup.core.common.on.mn -> L7d
            goto L8d
        L7b:
            r0 = move-exception
            goto L8a
        L7d:
            r0 = move-exception
            com.thinkup.core.common.on.mmm r2 = r8.mm     // Catch: java.lang.Throwable -> L7b
            com.thinkup.core.common.nm r4 = r2.oo     // Catch: java.lang.Throwable -> L7b
            com.thinkup.core.common.on.oo00 r5 = r8.oo     // Catch: java.lang.Throwable -> L7b
            com.thinkup.core.api.AdError r0 = r0.o     // Catch: java.lang.Throwable -> L7b
            r4.o(r3, r2, r5, r0)     // Catch: java.lang.Throwable -> L7b
            goto L9f
        L8a:
            r0.printStackTrace()
        L8d:
            r8.o0(r1)
            com.thinkup.core.common.on.mmm r0 = r8.mm
            com.thinkup.core.common.nm r2 = r0.oo
            boolean r4 = r8.omn
            if (r4 == 0) goto L99
            goto L9a
        L99:
            r3 = 2
        L9a:
            com.thinkup.core.common.on.oo00 r4 = r8.oo
            r2.o(r3, r0, r4, r9)
        L9f:
            com.thinkup.core.common.on.mmm r9 = r8.mm
            r9.oo = r1
        La3:
            com.thinkup.core.n.m r2 = com.thinkup.core.n.m.o()
            java.lang.String r3 = r8.on
            java.lang.String r4 = r8.om
            com.thinkup.core.common.on.oo00 r9 = r8.oo
            com.thinkup.core.o0.n0 r9 = r9.o()
            int r5 = r9.o0no()
            com.thinkup.core.common.on.mmm r6 = r8.mm
            com.thinkup.core.common.oom.on r8 = r8.m0n
            com.thinkup.core.common.on.omn r8 = r8.m()
            com.thinkup.core.common.on.o0mm r7 = r8.o()
            r2.o(r3, r4, r5, r6, r7)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.o(com.thinkup.core.common.on, int):void");
    }
}
