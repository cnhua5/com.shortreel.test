package com.thinkup.core.common.on;

import android.os.Looper;
import android.util.Log;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUBaseAdAdapter;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class o implements Comparable<o> {
    private int m;
    private int m0;
    private boolean mm;
    private long mo;
    private long n;
    private TUBaseAdAdapter o0;
    private int om;
    private long on;
    private BaseAd oo;
    private String o = getClass().getSimpleName();
    private String mn = "1";

    /* renamed from: com.thinkup.core.common.on.o$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (o.this.om <= 0) {
                    if (o.this.o0 != null) {
                        o.this.o0.internalDestory();
                    }
                    if (o.this.oo != null) {
                        o.this.oo.destroy();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private long o0o() {
        return this.on;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(o oVar) {
        o oVar2 = oVar;
        o0mm unitGroupInfo = this.o0.getUnitGroupInfo();
        o0mm unitGroupInfo2 = oVar2.o0.getUnitGroupInfo();
        int iM = com.thinkup.core.common.ooo.n0.m(unitGroupInfo, unitGroupInfo2);
        if (iM < 0) {
            return -1;
        }
        if (iM > 0) {
            return 1;
        }
        int i = unitGroupInfo.no;
        int i2 = unitGroupInfo2.no;
        if (i < i2) {
            return -1;
        }
        if (i != i2) {
            return 1;
        }
        if (m() < oVar2.m()) {
            return -1;
        }
        return m() != oVar2.m() ? 1 : 0;
    }

    public final boolean m0() {
        return this.mm;
    }

    public final boolean mm() {
        return this.n + this.on > System.currentTimeMillis();
    }

    public final boolean mn() {
        return mm() && on();
    }

    public final n0 mo() {
        BaseAd baseAd = this.oo;
        return baseAd != null ? baseAd.getDetail() : this.o0.getTrackingInfo();
    }

    public final String n0() {
        return this.mn;
    }

    public final double nm() {
        return com.thinkup.core.common.ooo.o00.o(this.o0.getUnitGroupInfo());
    }

    public final o0mm nn() {
        return this.o0.getUnitGroupInfo();
    }

    public final synchronized void no() {
        if (this.mm) {
            return;
        }
        this.mm = true;
        if (this.om <= 0) {
            com.thinkup.core.common.n.o0n.m().m(new Runnable() { // from class: com.thinkup.core.common.on.o.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (o.this.om <= 0) {
                            if (o.this.o0 != null) {
                                o.this.o0.internalDestory();
                            }
                            if (o.this.oo != null) {
                                o.this.oo.destroy();
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    public final long o0() {
        return this.n;
    }

    public final TUAdInfo o00() {
        BaseAd baseAd = this.oo;
        TUBaseAdAdapter tUBaseAdAdapter = this.o0;
        if (baseAd != null) {
            return com.thinkup.core.common.n.mn.o(baseAd, tUBaseAdAdapter, 4);
        }
        if (tUBaseAdAdapter != null) {
            return com.thinkup.core.common.n.mn.o(tUBaseAdAdapter, 4);
        }
        return null;
    }

    public final BaseAd om() {
        return this.oo;
    }

    public final boolean on() {
        BaseAd baseAd;
        try {
        } catch (Exception e) {
            Log.e("AdCacheInfo", "isNetworkAdReady()  >>> " + e.getMessage());
        }
        if (this.mm || this.om > 0) {
            return false;
        }
        if (this.o0 != null && (baseAd = this.oo) != null && baseAd.isValid()) {
            return true;
        }
        try {
            if (Looper.myLooper() == null) {
                Looper.prepare();
            }
        } catch (Throwable unused) {
        }
        TUBaseAdAdapter tUBaseAdAdapter = this.o0;
        if (tUBaseAdAdapter != null) {
            return tUBaseAdAdapter.internalIsAdReady();
        }
        return false;
    }

    public final TUBaseAdAdapter oo() {
        return this.o0;
    }

    public String toString() {
        return "AdCacheInfo{UnitGroupInfo:" + this.o0.getUnitGroupInfo().toString() + ", showTime=" + this.om + ", cacheTime=" + this.on + ", upStatus=" + this.m0 + ", upStatusOutDateTime=" + (this.n + this.mo) + ", hasDestroy=" + this.mm + AbstractJsonLexerKt.END_OBJ;
    }

    private int o0(o oVar) {
        o0mm unitGroupInfo = this.o0.getUnitGroupInfo();
        o0mm unitGroupInfo2 = oVar.o0.getUnitGroupInfo();
        int iM = com.thinkup.core.common.ooo.n0.m(unitGroupInfo, unitGroupInfo2);
        if (iM < 0) {
            return -1;
        }
        if (iM > 0) {
            return 1;
        }
        int i = unitGroupInfo.no;
        int i2 = unitGroupInfo2.no;
        if (i < i2) {
            return -1;
        }
        if (i != i2) {
            return 1;
        }
        if (m() < oVar.m()) {
            return -1;
        }
        return m() != oVar.m() ? 1 : 0;
    }

    public final long m() {
        return this.n + this.mo;
    }

    public final int n() {
        return this.om;
    }

    public final boolean o() {
        return this.m0 == 1 && System.currentTimeMillis() - this.n < this.mo;
    }

    public final void m(long j) {
        this.on = j;
    }

    public final void n(long j) {
        this.m0 = 1;
        this.n = j;
    }

    public final void o(long j) {
        this.mo = j;
    }

    public final void o(int i) {
        o0mm unitGroupInfo;
        on0 on0VarN0o;
        this.om = i;
        if (i > 0) {
            this.m0 = 0;
            TUBaseAdAdapter tUBaseAdAdapter = this.o0;
            if (tUBaseAdAdapter == null || (unitGroupInfo = tUBaseAdAdapter.getUnitGroupInfo()) == null || (on0VarN0o = unitGroupInfo.n0o()) == null) {
                return;
            }
            on0VarN0o.o0o();
        }
    }

    public final void o(TUBaseAdAdapter tUBaseAdAdapter) {
        this.o0 = tUBaseAdAdapter;
    }

    public final void o(BaseAd baseAd) {
        this.oo = baseAd;
        TUBaseAdAdapter tUBaseAdAdapter = this.o0;
        if ((!(tUBaseAdAdapter != null) || !(tUBaseAdAdapter.getUnitGroupInfo() != null)) || this.o0.getUnitGroupInfo().ommn() != null) {
            return;
        }
        this.o0.getUnitGroupInfo().o(baseAd);
    }

    public final void o(String str) {
        this.mn = str;
    }
}
