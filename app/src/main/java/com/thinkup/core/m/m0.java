package com.thinkup.core.m;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.common.m0;
import com.thinkup.core.common.m0.o;
import com.thinkup.core.common.mm;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.mmm;
import com.thinkup.core.common.on.mnn;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0mn;
import com.thinkup.core.common.on.o0om;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.oom.o.o;
import com.thinkup.core.common.ooo.mo0;
import com.thinkup.core.common.ooo.moo;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.core.common.ooo.o0o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class m0 extends com.thinkup.core.common.ooo.m implements mm.m {
    public static final String o = "m0";
    private mm.o m0;
    private long mm;
    private boolean mn;
    private String mo;
    private o0om n0;
    private long nm;
    private long nn;
    private Map<Integer, o> no;
    protected com.thinkup.core.common.m0 o0;
    private List<o0mm> o00;
    private com.thinkup.core.common.o0n.m o0m;
    private String on;
    protected long oo;
    Map<String, n0> m = new ConcurrentHashMap(3);
    com.thinkup.core.common.o0n.m n = new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.core.m.m0.1

        /* renamed from: com.thinkup.core.m.m0$1$1 */
        public class RunnableC05611 implements Runnable {
            public RunnableC05611() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                m0.this.n();
            }
        }

        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.m.m0.1.1
                public RunnableC05611() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    m0.this.n();
                }
            });
        }
    };
    private boolean o0o = false;
    m0.m om = new m0.m() { // from class: com.thinkup.core.m.m0.3
        public AnonymousClass3() {
        }

        @Override // com.thinkup.core.common.m0.m
        public final void o(o oVar, int i) {
            m0.o(m0.this, oVar, i);
        }
    };

    /* renamed from: com.thinkup.core.m.m0$1 */
    public class AnonymousClass1 implements com.thinkup.core.common.o0n.m {

        /* renamed from: com.thinkup.core.m.m0$1$1 */
        public class RunnableC05611 implements Runnable {
            public RunnableC05611() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                m0.this.n();
            }
        }

        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.m.m0.1.1
                public RunnableC05611() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    m0.this.n();
                }
            });
        }
    }

    /* renamed from: com.thinkup.core.m.m0$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Integer m;
        final /* synthetic */ o o;

        public AnonymousClass2(o oVar, Integer num) {
            oVar = oVar;
            num = num;
        }

        @Override // java.lang.Runnable
        public final void run() {
            o oVar = oVar;
            if (oVar != null) {
                oVar.o(m0.this.oo);
                oVar.o(m0.this.mn);
                m0 m0Var = m0.this;
                com.thinkup.core.common.m0 m0Var2 = m0Var.o0;
                if (m0Var2 == null) {
                    m0.o(m0Var, oVar, num.intValue());
                    return;
                }
                o oVar2 = oVar;
                int iIntValue = num.intValue();
                if (oVar2 != null) {
                    m0Var2.new o(oVar2, iIntValue);
                }
            }
        }
    }

    /* renamed from: com.thinkup.core.m.m0$3 */
    public class AnonymousClass3 implements m0.m {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.core.common.m0.m
        public final void o(o oVar, int i) {
            m0.o(m0.this, oVar, i);
        }
    }

    /* renamed from: com.thinkup.core.m.m0$4 */
    public class AnonymousClass4 implements com.thinkup.core.m.m.m {
        final /* synthetic */ int o;

        public AnonymousClass4(int i) {
            this.o = i;
        }

        @Override // com.thinkup.core.m.m.m
        public final void o(o0mm o0mmVar, TUBaseAdAdapter tUBaseAdAdapter) {
            m0.o(m0.this, o0mmVar, tUBaseAdAdapter);
        }

        @Override // com.thinkup.core.m.m.m
        public final void o(List<o0mm> list, List<o0mm> list2) {
            m0.this.m(Integer.valueOf(this.o), list, list2);
            com.thinkup.core.common.m0 m0Var = m0.this.o0;
            if (m0Var != null) {
                m0Var.m();
            }
        }
    }

    /* renamed from: com.thinkup.core.m.m0$5 */
    public class AnonymousClass5 implements com.thinkup.core.common.o0n.m {

        /* renamed from: com.thinkup.core.m.m0$5$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                m0.this.o0();
            }
        }

        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.m.m0.5.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    m0.this.o0();
                }
            });
        }
    }

    /* renamed from: com.thinkup.core.m.m0$6 */
    public class AnonymousClass6 implements Comparator<o0mm> {
        public AnonymousClass6() {
        }

        private static int o(o0mm o0mmVar, o0mm o0mmVar2) {
            return com.thinkup.core.common.ooo.n0.o(o0mmVar, o0mmVar2);
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(o0mm o0mmVar, o0mm o0mmVar2) {
            return com.thinkup.core.common.ooo.n0.o(o0mmVar, o0mmVar2);
        }
    }

    /* renamed from: com.thinkup.core.m.m0$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ n0 m;
        final /* synthetic */ o0mm o;

        public AnonymousClass7(o0mm o0mmVar, n0 n0Var) {
            this.o = o0mmVar;
            this.m = n0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdError errorCode = ErrorCode.getErrorCode(ErrorCode.adSourceBidError, "", this.o.moo());
            if (m0.this.n0.n.o0 != null) {
                if (this.m != null) {
                    m0.this.n0.n.o0.onAdSourceBiddingFail(this.m, errorCode);
                }
                m0.this.m.remove(this.o.onn());
            }
            m0.this.o(this.m, errorCode, o.m.n, this.o);
        }
    }

    /* renamed from: com.thinkup.core.m.m0$8 */
    public class AnonymousClass8 implements Runnable {
        final /* synthetic */ o0mm m;
        final /* synthetic */ n0 o;

        public AnonymousClass8(n0 n0Var, o0mm o0mmVar) {
            this.o = n0Var;
            this.m = o0mmVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (m0.this.n0.n.o0 != null) {
                n0 n0Var = this.o;
                if (n0Var != null) {
                    mo0.o(n0Var, this.m, 0, false);
                    m0.this.n0.n.o0.onAdSourceBiddingFilled(this.o);
                }
                m0.this.m.remove(this.m.onn());
            }
        }
    }

    public m0(o0om o0omVar) {
        this.n0 = o0omVar;
        this.on = o0omVar.oo;
        this.mo = o0omVar.o0;
        this.mm = o0omVar.on;
        this.o0 = o0omVar.m00;
        List<o0mm> list = o0omVar.mm;
        int size = list.size();
        List<o0mm> listO = o0omVar.omo.o();
        if (listO.size() > 0) {
            this.n0.omm = listO.size() + size;
        } else {
            this.n0.omm = size;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        for (int i = 0; i < size; i++) {
            o0mm o0mmVar = list.get(i);
            if (o0mmVar.oom() == 1 || o0mmVar.oom() == 3) {
                if (this.n0.onn == 1 && o0mmVar.oom() == 3) {
                    arrayList3 = arrayList3 == null ? new ArrayList() : arrayList3;
                    arrayList3.add(o0mmVar);
                } else {
                    arrayList.add(o0mmVar);
                }
            } else if (o0mmVar.oom() == 2) {
                arrayList4 = arrayList4 == null ? new ArrayList(size) : arrayList4;
                arrayList4.add(o0mmVar);
            } else if (o0mmVar.oom() == 5) {
                arrayList5 = arrayList5 == null ? new ArrayList(size) : arrayList5;
                arrayList5.add(o0mmVar);
            } else if (o0mmVar.oom() == 6) {
                arrayList6 = arrayList6 == null ? new ArrayList(size) : arrayList6;
                arrayList6.add(o0mmVar);
            } else if (o0mmVar.oom() == 7) {
                arrayList2.add(o0mmVar);
            }
        }
        this.no = new HashMap(5);
        if (arrayList.size() > 0 || arrayList2.size() > 0) {
            this.no.put(1, new mo(o0omVar.o(arrayList, arrayList2), list));
        }
        if (arrayList3 != null && arrayList3.size() > 0) {
            this.no.put(3, new mo(o0omVar.o(arrayList3, null), list));
        }
        if (arrayList4 != null && arrayList4.size() > 0) {
            this.no.put(2, new on(o0omVar.o(arrayList4)));
        }
        if (arrayList5 != null && arrayList5.size() > 0) {
            this.no.put(5, new oo(o0omVar.m(arrayList5)));
        }
        if (arrayList6 == null || arrayList6.size() <= 0) {
            return;
        }
        this.no.put(6, new o0(o0omVar.n(arrayList6)));
    }

    private void oo() {
        this.o0o = this.n0.onm > 0;
        int i = this.n0.onm;
        if (this.o0o) {
            this.o00 = Collections.synchronizedList(new ArrayList());
            this.o0m = new AnonymousClass5();
            com.thinkup.core.common.o0n.o0.o().o(this.o0m, this.n0.onm, false);
        }
    }

    private void m(long j) {
        this.oo = this.n0.mo;
        o0om o0omVar = this.n0;
        mmm mmmVar = o0omVar.n;
        if (mmmVar.mm) {
            int i = mmmVar.m0;
            int iOnnm = o0omVar.nm.o().onnm();
            if (iOnnm > 0 && i > iOnnm) {
                this.oo = i - iOnnm;
            }
        }
        if (this.oo <= 0) {
            this.oo = 2000L;
        }
        this.oo += j;
        com.thinkup.core.common.o0n.o0.o().o(this.n, this.oo, false);
    }

    public synchronized void n() {
        try {
            mm.o oVar = this.m0;
            if (oVar != null) {
                oVar.o(this.mo);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public synchronized void o0() {
        try {
            if (this.o0o) {
                this.o0o = false;
                List<o0mm> list = this.o00;
                if (list != null && list.size() != 0) {
                    Objects.toString(this.o00);
                    ArrayList arrayList = new ArrayList(this.o00);
                    this.o00.clear();
                    mm.o oVar = this.m0;
                    if (oVar != null) {
                        oVar.o(this.mo, arrayList, new ArrayList(1), false);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.thinkup.core.common.mm.m
    public final void o(boolean z) {
        this.mn = z;
    }

    @Override // com.thinkup.core.common.mm.m
    public final void o(mm.o oVar) {
        this.m0 = oVar;
        com.thinkup.core.common.m0 m0Var = this.o0;
        long jN = m0Var == null ? 0L : m0Var.n();
        super.o(this.mm + jN);
        this.oo = this.n0.mo;
        o0om o0omVar = this.n0;
        mmm mmmVar = o0omVar.n;
        if (mmmVar.mm) {
            int i = mmmVar.m0;
            int iOnnm = o0omVar.nm.o().onnm();
            if (iOnnm > 0 && i > iOnnm) {
                this.oo = i - iOnnm;
            }
        }
        if (this.oo <= 0) {
            this.oo = 2000L;
        }
        this.oo += jN;
        com.thinkup.core.common.o0n.o0.o().o(this.n, this.oo, false);
        this.o0o = this.n0.onm > 0;
        int i2 = this.n0.onm;
        if (this.o0o) {
            this.o00 = Collections.synchronizedList(new ArrayList());
            this.o0m = new AnonymousClass5();
            com.thinkup.core.common.o0n.o0.o().o(this.o0m, this.n0.onm, false);
        }
        this.nm = System.currentTimeMillis();
        this.nn = SystemClock.elapsedRealtime();
        HashMap map = new HashMap(this.no);
        com.thinkup.core.common.m0 m0Var2 = this.o0;
        if (m0Var2 != null) {
            m0Var2.o(this.om);
        }
        for (Map.Entry entry : map.entrySet()) {
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.m.m0.2
                final /* synthetic */ Integer m;
                final /* synthetic */ o o;

                public AnonymousClass2(o oVar2, Integer num) {
                    oVar = oVar2;
                    num = num;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o oVar2 = oVar;
                    if (oVar2 != null) {
                        oVar2.o(m0.this.oo);
                        oVar.o(m0.this.mn);
                        m0 m0Var3 = m0.this;
                        com.thinkup.core.common.m0 m0Var22 = m0Var3.o0;
                        if (m0Var22 == null) {
                            m0.o(m0Var3, oVar, num.intValue());
                            return;
                        }
                        o oVar22 = oVar;
                        int iIntValue = num.intValue();
                        if (oVar22 != null) {
                            m0Var22.new o(oVar22, iIntValue);
                        }
                    }
                }
            });
        }
    }

    public synchronized void m(Integer num, List<o0mm> list, List<o0mm> list2) {
        o(num, list, list2);
    }

    @Override // com.thinkup.core.common.ooo.m
    public final void m() {
        HashMap map;
        synchronized (this) {
            map = new HashMap(this.no);
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            o oVar = (o) ((Map.Entry) it.next()).getValue();
            if (oVar != null) {
                oVar.m();
            }
        }
    }

    private void m(o0mm o0mmVar) {
        n0 n0Var = this.m.get(o0mmVar.onn());
        if (n0Var != null) {
            com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass8(n0Var, o0mmVar));
        }
        com.thinkup.core.common.ooo.o0.o().o(n0Var, o0mmVar, 2);
    }

    private void o(o oVar, int i) {
        oVar.o(new AnonymousClass4(i));
    }

    private boolean o(Integer num) {
        o oVar = this.no.get(num);
        if (oVar != null && oVar.o()) {
            this.no.remove(num);
        }
        boolean z = false;
        if (this.no.size() == 0) {
            o();
            com.thinkup.core.common.o0n.o0.o().m(this.n);
            this.o0o = false;
            z = true;
            if (this.o0m != null) {
                com.thinkup.core.common.o0n.o0.o().m(this.o0m);
            }
        }
        return z;
    }

    private void o(String str, o0mm o0mmVar, boolean z) {
        int iO0;
        o0mm o0mmVar2;
        Throwable th;
        String str2;
        if (o0mmVar.oon() == 2) {
            o0mn o0mnVarO = com.thinkup.core.common.o.o().o(str, o0mmVar);
            on0 on0VarN0o = o0mmVar.n0o();
            com.thinkup.core.common.on.o oVarM = null;
            if (o0mnVarO != null) {
                com.thinkup.core.common.on.m0 m0VarO = o0mnVarO.o((on0) null);
                oVarM = m0VarO.m();
                iO0 = m0VarO.o0();
            } else {
                iO0 = 0;
            }
            if (oVarM != null) {
                o0mmVar.oo0m();
            }
            o0mmVar.toString();
            if (oVarM == null || iO0 < o0mmVar.oo0m()) {
                return;
            }
            try {
                double dO = o00.o(oVarM.oo().getUnitGroupInfo());
                if (com.thinkup.core.common.ooo.n0.o(o0mmVar, oVarM.oo().getUnitGroupInfo()) < 0) {
                    o0mmVar.o(o0mmVar, 2, o0mmVar.omo(), 1);
                    return;
                }
                try {
                    o0mm unitGroupInfo = oVarM.oo().getUnitGroupInfo();
                    if (unitGroupInfo.n0o() != null) {
                        try {
                            str2 = unitGroupInfo.n0o().token;
                        } catch (Throwable th2) {
                            th = th2;
                            o0mmVar2 = o0mmVar;
                            th.printStackTrace();
                            o0mmVar2.o(oVarM.oo().getUnitGroupInfo(), 1, o0mmVar2.omo(), z ? 1 : 0);
                        }
                    } else {
                        str2 = "";
                    }
                    if (on0VarN0o == null || TextUtils.equals(on0VarN0o.token, str2)) {
                        o0mmVar2 = o0mmVar;
                    } else {
                        o0mmVar2 = o0mmVar;
                        try {
                            com.thinkup.core.m.o0.n.o(on0VarN0o, new mnn(2, o0mmVar2, this.n0.o0n, dO), true, 26);
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            th.printStackTrace();
                            o0mmVar2.o(oVarM.oo().getUnitGroupInfo(), 1, o0mmVar2.omo(), z ? 1 : 0);
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    o0mmVar2 = o0mmVar;
                }
                o0mmVar2.o(oVarM.oo().getUnitGroupInfo(), 1, o0mmVar2.omo(), z ? 1 : 0);
            } catch (Exception unused) {
            }
        }
    }

    private void o(o0mm o0mmVar, TUBaseAdAdapter tUBaseAdAdapter) {
        n0 n0VarNmm;
        try {
            n0VarNmm = this.n0.o0n.nmm();
            try {
                mo0.o(n0VarNmm, o0mmVar, 0, false);
                n0VarNmm.no(moo.o(o0mmVar, (TUBaseAdAdapter) null));
                String internalNetworkSDKVersion = "";
                if (tUBaseAdAdapter != null) {
                    try {
                        internalNetworkSDKVersion = tUBaseAdAdapter.getInternalNetworkSDKVersion();
                    } catch (Throwable unused) {
                    }
                }
                o0mmVar.omn = internalNetworkSDKVersion;
                this.m.put(o0mmVar.onn(), n0VarNmm);
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            n0VarNmm = null;
        }
        if (o0mmVar.oom() != 7 && tUBaseAdAdapter != null) {
            try {
                if (this.n0.n.o0 != null) {
                    mo0.o(n0VarNmm);
                    this.n0.n.o0.onAdSourceBiddingAttempt(n0VarNmm);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        o(n0VarNmm, (AdError) null, o.m.o, o0mmVar);
        com.thinkup.core.common.ooo.o0.o().o(n0VarNmm, o0mmVar, 1);
    }

    private void o(o0mm o0mmVar) {
        n0 n0Var = this.m.get(o0mmVar.onn());
        if (n0Var != null) {
            com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass7(o0mmVar, n0Var));
        }
    }

    public void o(n0 n0Var, AdError adError, int i, o0mm o0mmVar) {
        String platformCode;
        String platformMSG;
        if (n0Var == null) {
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
            com.thinkup.core.common.on.mo0 mo0VarO = com.thinkup.core.common.on.mo0.o(n0Var, platformCode, platformMSG, i);
            mo0VarO.o(adError != null);
            o0Var.o(mo0VarO);
        }
        o0mmVar.onn();
        o0om o0omVar = this.n0;
        Context contextOn = o0omVar != null ? o0omVar.m : o0n.m().on();
        com.thinkup.core.o.n.o();
        if (i == o.m.o) {
            com.thinkup.core.o.n.o(contextOn, o0mmVar, n0Var.oomm());
        } else if (i == o.m.n) {
            com.thinkup.core.o.n.m(contextOn, o0mmVar, n0Var.oomm());
        }
    }

    private synchronized void o(Integer num, List<o0mm> list, List<o0mm> list2) {
        boolean z;
        try {
            o oVar = this.no.get(num);
            if (oVar != null && oVar.o()) {
                this.no.remove(num);
            }
            if (this.no.size() == 0) {
                o();
                com.thinkup.core.common.o0n.o0.o().m(this.n);
                this.o0o = false;
                if (this.o0m != null) {
                    com.thinkup.core.common.o0n.o0.o().m(this.o0m);
                }
                z = true;
            } else {
                z = false;
            }
            int size = list != null ? list.size() : 0;
            int size2 = list2 != null ? list2.size() : 0;
            if (size > 0 || size2 > 0) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                if (size > 0) {
                    for (int i = 0; i < size; i++) {
                        o0mm o0mmVar = list.get(i);
                        o(this.on, o0mmVar, true);
                        arrayList.add(o0mmVar);
                        arrayList3.add(o0mmVar);
                        n0 n0Var = this.m.get(o0mmVar.onn());
                        if (n0Var != null) {
                            com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass8(n0Var, o0mmVar));
                        }
                        com.thinkup.core.common.ooo.o0.o().o(n0Var, o0mmVar, 2);
                    }
                    list.clear();
                }
                if (size2 > 0) {
                    for (int i2 = 0; i2 < size2; i2++) {
                        o0mm o0mmVar2 = list2.get(i2);
                        if (o0mmVar2 == null) {
                            try {
                                com.thinkup.core.common.oo0.oo.m("Bid Fail AdSource Object is null, currentSize:" + list2.size() + "\n" + o0o.o(new Throwable().getStackTrace()), "Bidding inner error", o0n.m().o0m());
                            } catch (Throwable unused) {
                            }
                        } else {
                            o(this.on, o0mmVar2, false);
                            if (o00.o(o0mmVar2) > AudioStats.AUDIO_AMPLITUDE_NONE && !TextUtils.isEmpty(o0mmVar2.mo0())) {
                                arrayList.add(o0mmVar2);
                            } else {
                                arrayList2.add(o0mmVar2);
                            }
                            arrayList3.add(o0mmVar2);
                            n0 n0Var2 = this.m.get(o0mmVar2.onn());
                            if (n0Var2 != null) {
                                com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass7(o0mmVar2, n0Var2));
                            }
                        }
                    }
                    list2.clear();
                }
                n0 n0VarNmm = this.n0.o0n.nmm();
                long j = this.nm;
                long j2 = this.nn;
                o0om o0omVar = this.n0;
                com.thinkup.core.m.o0.n.o(n0VarNmm, arrayList3, j, j2, o0omVar.oo0, o0omVar.om);
                if (this.o0o) {
                    if (arrayList.size() > 0) {
                        List<o0mm> list3 = this.o00;
                        if (list3 != null) {
                            list3.addAll(arrayList);
                        }
                        arrayList.toString();
                        arrayList.clear();
                    }
                    if (arrayList.size() == 0 && arrayList2.size() == 0) {
                        return;
                    }
                }
                if (z) {
                    List<o0mm> list4 = this.o00;
                    if (list4 != null && list4.size() > 0) {
                        arrayList.addAll(0, this.o00);
                        this.o00.clear();
                    }
                    com.thinkup.core.common.m0 m0Var = this.o0;
                    if (m0Var != null) {
                        m0Var.o();
                    }
                }
                if (arrayList.size() > 1) {
                    Collections.sort(arrayList, new Comparator<o0mm>() { // from class: com.thinkup.core.m.m0.6
                        public AnonymousClass6() {
                        }

                        private static int o(o0mm o0mmVar3, o0mm o0mmVar22) {
                            return com.thinkup.core.common.ooo.n0.o(o0mmVar3, o0mmVar22);
                        }

                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(o0mm o0mmVar3, o0mm o0mmVar22) {
                            return com.thinkup.core.common.ooo.n0.o(o0mmVar3, o0mmVar22);
                        }
                    });
                }
                mm.o oVar2 = this.m0;
                if (oVar2 != null) {
                    oVar2.o(this.mo, arrayList, arrayList2, z);
                }
                if (z) {
                    this.m0 = null;
                }
            }
        } finally {
        }
    }

    public static /* synthetic */ void o(m0 m0Var, o oVar, int i) {
        oVar.o(m0Var.new AnonymousClass4(i));
    }

    public static /* synthetic */ void o(m0 m0Var, o0mm o0mmVar, TUBaseAdAdapter tUBaseAdAdapter) {
        n0 n0VarNmm;
        try {
            n0VarNmm = m0Var.n0.o0n.nmm();
            try {
                mo0.o(n0VarNmm, o0mmVar, 0, false);
                n0VarNmm.no(moo.o(o0mmVar, (TUBaseAdAdapter) null));
                String internalNetworkSDKVersion = "";
                if (tUBaseAdAdapter != null) {
                    try {
                        internalNetworkSDKVersion = tUBaseAdAdapter.getInternalNetworkSDKVersion();
                    } catch (Throwable unused) {
                    }
                }
                o0mmVar.omn = internalNetworkSDKVersion;
                m0Var.m.put(o0mmVar.onn(), n0VarNmm);
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            n0VarNmm = null;
        }
        if (o0mmVar.oom() != 7 && tUBaseAdAdapter != null) {
            try {
                if (m0Var.n0.n.o0 != null) {
                    mo0.o(n0VarNmm);
                    m0Var.n0.n.o0.onAdSourceBiddingAttempt(n0VarNmm);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        m0Var.o(n0VarNmm, (AdError) null, o.m.o, o0mmVar);
        com.thinkup.core.common.ooo.o0.o().o(n0VarNmm, o0mmVar, 1);
    }
}
