package com.thinkup.core.common.oom;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUCustomLoadListener;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n.oom;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.nm;
import com.thinkup.core.common.on.o00o;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0mn;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.ooo;
import com.thinkup.core.common.ooo.mo0;
import com.thinkup.core.common.ooo.moo;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.network.admob.AdmobTUConst;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class oo {
    public static final String o = "oo";
    String m;
    n m0;
    boolean mm;
    long mn;
    boolean mo;
    o0mm n;
    long n0;
    com.thinkup.core.common.o0n.m nm;
    o0 nn;
    com.thinkup.core.common.o0n.m no;
    n0 o0;
    Boolean o00;
    String o0m;
    boolean o0n;
    int o0o;
    int om;
    TUBaseAdAdapter on;
    String oo;

    /* renamed from: com.thinkup.core.common.oom.oo$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ o0mm m;
        final /* synthetic */ Map n;
        final /* synthetic */ TUBaseAdAdapter o;

        public AnonymousClass1(TUBaseAdAdapter tUBaseAdAdapter, o0mm o0mmVar, Map map) {
            this.o = tUBaseAdAdapter;
            this.m = o0mmVar;
            this.n = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context contextO = oo.o(oo.this);
            if (contextO == null) {
                if (oo.this.m0 != null) {
                    m mVar = new m();
                    mVar.n = 0;
                    mVar.oo = SystemClock.elapsedRealtime() - oo.this.mn;
                    mVar.o0 = ErrorCode.getErrorCode(ErrorCode.adapterInnerError, "", "Request Context is null! Please check the Ad init Context.");
                    oo.this.o(this.o, mVar);
                    return;
                }
                return;
            }
            oo.o(oo.this, contextO, this.m, this.o);
            try {
                Map<String, Object> mapMm = oo.this.mm();
                oo.this.on = this.o;
                com.thinkup.core.common.nm.oo.o().n();
                TUBaseAdAdapter tUBaseAdAdapter = this.o;
                Map<String, Object> map = this.n;
                oo ooVar = oo.this;
                tUBaseAdAdapter.internalLoad(contextO, map, mapMm, new com.thinkup.core.common.oom.o(ooVar.o0, ooVar.oo, this.n, new o(ooVar, ooVar, this.o, (byte) 0)));
                n0 trackingInfo = this.o.getTrackingInfo();
                String internalNetworkPlacementId = this.o.getInternalNetworkPlacementId();
                if (!TextUtils.isEmpty(internalNetworkPlacementId)) {
                    trackingInfo.no(internalNetworkPlacementId);
                }
                n nVar = oo.this.m0;
                if (nVar != null) {
                    nVar.o(trackingInfo, this.o);
                }
            } catch (Throwable th) {
                m mVar2 = new m();
                mVar2.n = 0;
                mVar2.oo = SystemClock.elapsedRealtime() - oo.this.mn;
                mVar2.o0 = ErrorCode.getErrorCode(ErrorCode.adapterInnerError, "", th.getMessage());
                oo.this.o(this.o, mVar2);
            }
        }
    }

    /* renamed from: com.thinkup.core.common.oom.oo$2 */
    public class AnonymousClass2 implements com.thinkup.core.common.o0n.m {

        /* renamed from: com.thinkup.core.common.oom.oo$2$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                oo.this.no();
            }
        }

        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.common.oom.oo.2.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    oo.this.no();
                }
            });
        }
    }

    /* renamed from: com.thinkup.core.common.oom.oo$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ TUBaseAdAdapter o;

        public AnonymousClass3(TUBaseAdAdapter tUBaseAdAdapter) {
            tUBaseAdAdapter = tUBaseAdAdapter;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                TUBaseAdAdapter tUBaseAdAdapter = tUBaseAdAdapter;
                if (tUBaseAdAdapter != null) {
                    tUBaseAdAdapter.internalDestory();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public class o implements TUCustomLoadListener {
        oo m;
        TUBaseAdAdapter o;

        /* renamed from: com.thinkup.core.common.oom.oo$o$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (o.this) {
                    try {
                        o oVar = o.this;
                        oo ooVar = oVar.m;
                        if (ooVar != null && oVar.o != null) {
                            ooVar.o00();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* renamed from: com.thinkup.core.common.oom.oo$o$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ BaseAd[] o;

            public AnonymousClass2(BaseAd[] baseAdArr) {
                baseAdArr = baseAdArr;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUBaseAdAdapter tUBaseAdAdapter;
                synchronized (o.this) {
                    try {
                        o oVar = o.this;
                        oo ooVar = oVar.m;
                        if (ooVar != null && (tUBaseAdAdapter = oVar.o) != null) {
                            ooVar.o(tUBaseAdAdapter, baseAdArr);
                            o oVar2 = o.this;
                            oVar2.m = null;
                            oVar2.o = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* renamed from: com.thinkup.core.common.oom.oo$o$3 */
        public class AnonymousClass3 implements Runnable {
            final /* synthetic */ String m;
            final /* synthetic */ String o;

            public AnonymousClass3(String str, String str2) {
                str = str;
                str = str2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (o.this) {
                    try {
                        o oVar = o.this;
                        if (oVar.m != null && oVar.o != null) {
                            m mVar = new m();
                            mVar.n = 0;
                            mVar.o0 = ErrorCode.getErrorCode(ErrorCode.noADError, str, str);
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            o oVar2 = o.this;
                            mVar.oo = jElapsedRealtime - oo.this.mn;
                            oVar2.m.o(oVar2.o, mVar);
                            o oVar3 = o.this;
                            oVar3.m = null;
                            oVar3.o = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public /* synthetic */ o(oo ooVar, oo ooVar2, TUBaseAdAdapter tUBaseAdAdapter, byte b) {
            this(ooVar2, tUBaseAdAdapter);
        }

        @Override // com.thinkup.core.api.TUCustomLoadListener
        public final void onAdCacheLoaded(BaseAd... baseAdArr) {
            com.thinkup.core.common.nm.oo.o().o0();
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.common.oom.oo.o.2
                final /* synthetic */ BaseAd[] o;

                public AnonymousClass2(BaseAd[] baseAdArr2) {
                    baseAdArr = baseAdArr2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUBaseAdAdapter tUBaseAdAdapter;
                    synchronized (o.this) {
                        try {
                            o oVar = o.this;
                            oo ooVar = oVar.m;
                            if (ooVar != null && (tUBaseAdAdapter = oVar.o) != null) {
                                ooVar.o(tUBaseAdAdapter, baseAdArr);
                                o oVar2 = o.this;
                                oVar2.m = null;
                                oVar2.o = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }

        @Override // com.thinkup.core.api.TUCustomLoadListener
        public final void onAdDataLoaded() {
            oo.o0(oo.this);
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.common.oom.oo.o.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (o.this) {
                        try {
                            o oVar = o.this;
                            oo ooVar = oVar.m;
                            if (ooVar != null && oVar.o != null) {
                                ooVar.o00();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }

        @Override // com.thinkup.core.api.TUCustomLoadListener
        public final void onAdLoadError(String str, String str2) {
            com.thinkup.core.common.nm.oo.o().o0();
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.common.oom.oo.o.3
                final /* synthetic */ String m;
                final /* synthetic */ String o;

                public AnonymousClass3(String str3, String str22) {
                    str = str3;
                    str = str22;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (o.this) {
                        try {
                            o oVar = o.this;
                            if (oVar.m != null && oVar.o != null) {
                                m mVar = new m();
                                mVar.n = 0;
                                mVar.o0 = ErrorCode.getErrorCode(ErrorCode.noADError, str, str);
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                o oVar2 = o.this;
                                mVar.oo = jElapsedRealtime - oo.this.mn;
                                oVar2.m.o(oVar2.o, mVar);
                                o oVar3 = o.this;
                                oVar3.m = null;
                                oVar3.o = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }

        private o(oo ooVar, TUBaseAdAdapter tUBaseAdAdapter) {
            this.m = ooVar;
            this.o = tUBaseAdAdapter;
        }
    }

    public oo(o0mm o0mmVar, int i) {
        this.n = o0mmVar;
        this.o0o = i;
        this.oo = o0mmVar.onn();
        this.o0m = this.oo + "_" + hashCode();
    }

    private void m0() {
        if (this.nm != null) {
            com.thinkup.core.common.o0n.o0.o().m(this.nm);
            this.nm = null;
        }
    }

    public Map<String, Object> mm() {
        Map<String, Object> map = this.nn.om;
        if (map == null) {
            return new HashMap(2);
        }
        if (this.n.n0() == 2) {
            Object obj = map.get(AdmobTUConst.CONTENT_URLS);
            String string = "";
            try {
                Object obj2 = map.get(AdmobTUConst.CONTENT_KEYWORDS);
                if (obj2 instanceof List) {
                    string = obj2.toString();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if ((obj instanceof List) || !TextUtils.isEmpty(string)) {
                com.thinkup.core.common.oo0.oo.o(this.m, this.o0, AdmobTUConst.CONTENT_URLS, obj, string);
            }
        }
        return map;
    }

    private Context mn() {
        Context contextMon = this.nn.m.get();
        if (!(contextMon instanceof Activity)) {
            contextMon = o0n.m().mon();
        }
        if (TUSDK.isNetworkLogDebug()) {
            Log.d(o, "requestContext = ".concat(String.valueOf(contextMon)));
        }
        return contextMon;
    }

    private Map<String, Object> mo() throws JSONException {
        o0 o0Var = this.nn;
        com.thinkup.core.o0.n0 n0Var = o0Var.oo;
        String str = o0Var.n;
        if (n0Var == null) {
            return new HashMap();
        }
        n0 n0Var2 = this.o0;
        Map<String, Object> mapO = n0Var.o(this.m, str, this.n, n0Var2 != null ? n0Var2.o() : null);
        int iN0 = this.n.n0();
        if (iN0 == 2) {
            com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(this.nn.o).m(o0n.m().o00());
            if (mVarM != null) {
                mapO.put(mo.oon.nm, Boolean.valueOf(mVarM.oom() == 1));
            }
            if (n0Var.n0() == 1) {
                mapO.put(mo.oon.o0o, Integer.valueOf(n0Var.n0()));
            } else {
                mapO.put(mo.oon.o0o, Integer.valueOf(this.n.oo0n()));
            }
        } else if (iN0 == 6) {
            JSONObject jSONObjectO = o00.o(this.nn.o, str, this.m, n0Var.o0oo(), this.om);
            if (n0Var.oonm() == 1) {
                mapO.put("tp_info", jSONObjectO.toString());
            }
        } else if (iN0 == 22) {
            com.thinkup.core.common.ooo.om.o(n0Var, mapO, this.n, this.nn.mo);
        } else if (iN0 == 76) {
            mapO.put("internal_vast_load_timeout", Long.valueOf(this.n.on0()));
        }
        if (!moo.o(this.n) || this.nn.oo.oomo() != 1) {
            return mapO;
        }
        o00o o00oVarO = com.thinkup.core.o.o.o(this.nn.o).o(this.m, this.nn.oo.o0oo());
        mapO.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_LOAD_SEQ, Integer.valueOf(o00oVarO != null ? o00oVarO.n : 0));
        synchronized (ooo.o().o(this.m)) {
            try {
                String strO = ooo.o().o(this.m, this.n.n0());
                if (!TextUtils.isEmpty(strO)) {
                    mapO.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.CONTENT, strO);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mapO;
    }

    private boolean n0() {
        return !this.o0n || this.mm || o0m();
    }

    private com.thinkup.core.common.o0n.m nm() {
        return new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.core.common.oom.oo.2

            /* renamed from: com.thinkup.core.common.oom.oo$2$1 */
            public class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    oo.this.no();
                }
            }

            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.common.oom.oo.2.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        oo.this.no();
                    }
                });
            }
        };
    }

    private void nn() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.mn;
        this.n0 = j;
        n0 n0Var = this.o0;
        if (n0Var != null) {
            n0Var.o0m(j);
            this.o0.n0(jElapsedRealtime);
        }
    }

    public synchronized void no() {
        if (n0()) {
            return;
        }
        this.mo = true;
        String str = this.oo;
        n nVar = this.m0;
        if (nVar != null) {
            nVar.o(this.o0m, str);
        }
    }

    public synchronized void o00() {
        on();
    }

    private boolean o0m() {
        return this.o00 != null;
    }

    private long o0n() {
        return this.mn;
    }

    private void o0o() {
        this.on = null;
    }

    private void on() {
        if (this.no != null) {
            com.thinkup.core.common.o0n.o0.o().m(this.no);
            this.no = null;
        }
    }

    private boolean oo0() {
        return this.mo;
    }

    public final boolean o0() {
        return (o0m() && this.mo) ? false : true;
    }

    public final o0mm om() {
        return this.n;
    }

    private void m(long j) {
        if (j == -1) {
            return;
        }
        this.no = nm();
        com.thinkup.core.common.o0n.o0.o().o(this.no, j, false);
    }

    public static /* synthetic */ void o0(oo ooVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - ooVar.mn;
        ooVar.n0 = j;
        n0 n0Var = ooVar.o0;
        if (n0Var != null) {
            n0Var.o0m(j);
            ooVar.o0.n0(jElapsedRealtime);
        }
    }

    public final Boolean n() {
        return this.o00;
    }

    public final String o() {
        return this.o0m;
    }

    public final int oo() {
        return this.o0o;
    }

    public final void o(o0 o0Var) {
        this.nn = o0Var;
        this.m = o0Var.o0;
        this.o0 = o0Var.m0;
        this.om = o0Var.on;
    }

    public final synchronized void m() {
        if (n0()) {
            return;
        }
        this.o00 = Boolean.FALSE;
        this.mm = true;
        m mVar = new m();
        mVar.n = 0;
        mVar.oo = SystemClock.elapsedRealtime() - this.mn;
        mVar.o0 = ErrorCode.getErrorCode(ErrorCode.timeOutError, "", "");
        o(this.on, mVar);
    }

    public final void o(n nVar) {
        this.m0 = nVar;
    }

    public final void o(o0mm o0mmVar) throws JSONException {
        boolean z;
        com.thinkup.core.common.on.o oVarOo;
        BaseAd baseAdM;
        TUBaseAdAdapter tUBaseAdAdapterO;
        nm nmVarO;
        String strO;
        boolean z2 = true;
        this.o0n = true;
        on0 on0VarN0o = this.n.n0o();
        if (on0VarN0o != null && on0VarN0o.o00()) {
            if (this.m0 != null) {
                m mVar = new m();
                mVar.n = 0;
                mVar.oo = 0L;
                mVar.o0 = ErrorCode.getErrorCode(ErrorCode.biddingResultHasShow, "", "Bidding result has been used");
                mVar.m0 = 1;
                o((TUBaseAdAdapter) null, mVar);
                return;
            }
            return;
        }
        if (this.n.oo0() && this.n.n0o() != null && !TextUtils.isEmpty(this.nn.n)) {
            this.n.n0o().m(this.nn.n);
        }
        o0mn o0mnVarO = com.thinkup.core.common.o.o().o(this.m, this.n);
        if (o0mnVarO != null) {
            com.thinkup.core.common.on.m0 m0VarO = o0mnVarO.o(this.n.n0o());
            int iO0 = m0VarO.o0();
            if (this.n.o0n() == 1) {
                oVarOo = m0VarO.oo();
                if (oVarOo != null) {
                    this.n.toString();
                    z = true;
                } else {
                    z = false;
                }
            } else {
                com.thinkup.core.common.on.o oVarO = m0VarO.o();
                if (!m0VarO.n() || oVarO == null) {
                    z = false;
                    oVarOo = oVarO;
                } else {
                    if (com.thinkup.core.common.ooo.n0.o(this.n, o0mmVar) >= 0) {
                        o00.o(o0mmVar);
                        this.n.toString();
                    } else {
                        if (iO0 >= this.n.oo0m()) {
                            this.n.toString();
                        }
                        z = false;
                        oVarOo = oVarO;
                    }
                    z = true;
                    oVarOo = oVarO;
                }
            }
            this.n.toString();
        } else {
            this.n.toString();
            z = false;
            oVarOo = null;
        }
        if (z) {
            n nVar = this.m0;
            if (nVar != null) {
                nVar.o(oVarOo.oo().getTrackingInfo(), oVarOo.oo());
            }
            this.n.toString();
            o(oVarOo.oo(), this.n, oVarOo);
            return;
        }
        this.n.toString();
        if (on0VarN0o == null || !on0VarN0o.oo0) {
            z2 = false;
            baseAdM = null;
            tUBaseAdAdapterO = null;
        } else {
            com.thinkup.core.m.n.m mVar2 = on0VarN0o.o0n;
            if (mVar2 != null) {
                tUBaseAdAdapterO = mVar2.o();
                baseAdM = mVar2.m();
            } else {
                baseAdM = null;
                tUBaseAdAdapterO = null;
            }
            on0VarN0o.o0n = null;
        }
        if (tUBaseAdAdapterO != null || z2) {
            nmVarO = null;
        } else {
            nmVarO = com.thinkup.core.common.ooo.ooo.o(this.n);
            tUBaseAdAdapterO = nmVarO != null ? nmVarO.o : null;
        }
        if (tUBaseAdAdapterO == null) {
            if (this.m0 != null) {
                m mVar3 = new m();
                mVar3.n = 0;
                mVar3.oo = z2 ? this.n.ooo() : 0L;
                if (z2) {
                    strO = "";
                } else {
                    strO = this.n.o0m() + " does not exist!";
                }
                if (nmVarO != null) {
                    strO = nmVarO.o(strO);
                }
                mVar3.o0 = ErrorCode.getErrorCode(z2 ? ErrorCode.c2sBiddingCacheError : ErrorCode.adapterNotExistError, "", strO);
                o((TUBaseAdAdapter) null, mVar3);
                return;
            }
            return;
        }
        n0 n0VarO = mo0.o(tUBaseAdAdapterO, this.o0, this.n);
        this.o0 = n0VarO;
        n0VarO.no(moo.o(this.n, (TUBaseAdAdapter) null));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mn = jElapsedRealtime;
        this.o0.o(jElapsedRealtime);
        n nVar2 = this.m0;
        if (nVar2 != null) {
            nVar2.o(tUBaseAdAdapterO, String.valueOf(this.nn.oo.o0oo()));
        }
        n nVar3 = this.m0;
        if (nVar3 != null) {
            nVar3.o(this.o0);
        }
        long jMon = this.n.mon();
        if (jMon != -1) {
            this.no = nm();
            com.thinkup.core.common.o0n.o0.o().o(this.no, jMon, false);
        }
        long jOn0 = this.n.on0();
        if (jOn0 != -1) {
            this.nm = nm();
            com.thinkup.core.common.o0n.o0.o().o(this.nm, jOn0, false);
        }
        Context context = this.nn.m.get();
        if (context != null && (context instanceof Activity)) {
            tUBaseAdAdapterO.refreshActivityContext((Activity) context);
        }
        if (z2) {
            n nVar4 = this.m0;
            if (nVar4 != null) {
                nVar4.o(this.o0, tUBaseAdAdapterO);
            }
            if (baseAdM != null) {
                o(tUBaseAdAdapterO, baseAdM);
                return;
            } else {
                o(tUBaseAdAdapterO, new BaseAd[0]);
                return;
            }
        }
        o0mm o0mmVar2 = this.n;
        Map<String, Object> mapMo = mo();
        String strValueOf = String.valueOf(this.nn.oo.o0oo());
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(tUBaseAdAdapterO, o0mmVar2, mapMo);
        if (TextUtils.equals(strValueOf, "2")) {
            o0n.m().m(anonymousClass1);
        } else {
            com.thinkup.core.common.ooo.m.m.o().m(anonymousClass1);
        }
    }

    private void o(long j) {
        if (j == -1) {
            return;
        }
        this.nm = nm();
        com.thinkup.core.common.o0n.o0.o().o(this.nm, j, false);
    }

    private void o(TUBaseAdAdapter tUBaseAdAdapter, o0mm o0mmVar) throws JSONException {
        Map<String, Object> mapMo = mo();
        String strValueOf = String.valueOf(this.nn.oo.o0oo());
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(tUBaseAdAdapter, o0mmVar, mapMo);
        if (TextUtils.equals(strValueOf, "2")) {
            o0n.m().m(anonymousClass1);
        } else {
            com.thinkup.core.common.ooo.m.m.o().m(anonymousClass1);
        }
    }

    private void o(Context context, o0mm o0mmVar, TUBaseAdAdapter tUBaseAdAdapter) {
        if (com.thinkup.core.o0.m.omm0()) {
            oom oomVarO = oom.o(o0n.m().on());
            try {
                boolean zM = oomVarO.m(o0mmVar.n0());
                if (oomVarO.m(o0mmVar.n0(), zM) && tUBaseAdAdapter.internalSetUserDataConsent(context, zM, TUSDK.isEUTraffic(this.nn.o))) {
                    oomVarO.o(o0mmVar.n0(), zM);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private void o(TUBaseAdAdapter tUBaseAdAdapter) {
        this.on = tUBaseAdAdapter;
    }

    public synchronized void o(TUBaseAdAdapter tUBaseAdAdapter, BaseAd... baseAdArr) {
        try {
            if (n0()) {
                return;
            }
            o0mm unitGroupInfo = tUBaseAdAdapter.getUnitGroupInfo();
            long jOoo = unitGroupInfo.oom() == 2 ? unitGroupInfo.ooo() : 0L;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.o0.o0n((jElapsedRealtime - this.mn) + jOoo);
            this.o0.no(jElapsedRealtime);
            on();
            m0();
            this.on = null;
            this.o00 = Boolean.TRUE;
            if (this.mo) {
                this.o0.ooo = 1;
            }
            n nVar = this.m0;
            if (nVar != null) {
                nVar.o(this.o0m, tUBaseAdAdapter, baseAdArr);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void o(TUBaseAdAdapter tUBaseAdAdapter, o0mm o0mmVar, com.thinkup.core.common.on.o oVar) {
        try {
            if (n0()) {
                return;
            }
            on();
            m0();
            this.on = null;
            this.o00 = Boolean.TRUE;
            if (this.mo) {
                this.o0.ooo = 1;
            }
            n nVar = this.m0;
            if (nVar != null) {
                nVar.o(this.o0m, tUBaseAdAdapter, o0mmVar, oVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void o(TUBaseAdAdapter tUBaseAdAdapter, m mVar) {
        try {
            if (n0()) {
                return;
            }
            on();
            m0();
            if (tUBaseAdAdapter != null) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.core.common.oom.oo.3
                    final /* synthetic */ TUBaseAdAdapter o;

                    public AnonymousClass3(TUBaseAdAdapter tUBaseAdAdapter2) {
                        tUBaseAdAdapter = tUBaseAdAdapter2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            TUBaseAdAdapter tUBaseAdAdapter2 = tUBaseAdAdapter;
                            if (tUBaseAdAdapter2 != null) {
                                tUBaseAdAdapter2.internalDestory();
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            }
            this.on = null;
            this.o00 = Boolean.FALSE;
            boolean z = this.mm;
            if (z) {
                this.o0.ooo = 2;
            } else if (this.mo) {
                this.o0.ooo = 1;
            }
            if (!z) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.thinkup.core.common.n.o().o(this.oo, jCurrentTimeMillis);
                com.thinkup.core.common.n.o().o(this.oo, jCurrentTimeMillis, mVar.o0);
            }
            mVar.om = this.o0;
            mVar.on = this.n;
            n nVar = this.m0;
            if (nVar != null) {
                nVar.o(this.o0m, tUBaseAdAdapter2, mVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ Context o(oo ooVar) {
        Context contextMon = ooVar.nn.m.get();
        if (!(contextMon instanceof Activity)) {
            contextMon = o0n.m().mon();
        }
        if (TUSDK.isNetworkLogDebug()) {
            Log.d(o, "requestContext = ".concat(String.valueOf(contextMon)));
        }
        return contextMon;
    }

    public static /* synthetic */ void o(oo ooVar, Context context, o0mm o0mmVar, TUBaseAdAdapter tUBaseAdAdapter) {
        if (com.thinkup.core.o0.m.omm0()) {
            oom oomVarO = oom.o(o0n.m().on());
            try {
                boolean zM = oomVarO.m(o0mmVar.n0());
                if (oomVarO.m(o0mmVar.n0(), zM) && tUBaseAdAdapter.internalSetUserDataConsent(context, zM, TUSDK.isEUTraffic(ooVar.nn.o))) {
                    oomVarO.o(o0mmVar.n0(), zM);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
