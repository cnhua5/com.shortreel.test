package com.thinkup.core.m;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.camera.video.AudioStats;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUBidRequestInfo;
import com.thinkup.core.api.TUBiddingResult;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.mm0;
import com.thinkup.core.common.on.mmm;
import com.thinkup.core.common.on.mnn;
import com.thinkup.core.common.on.nm;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0om;
import com.thinkup.core.common.on.om0;
import com.thinkup.core.common.ooo.mo0;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.core.common.ooo.on0;
import com.thinkup.core.common.ooo.onn;
import com.thinkup.core.common.ooo.oo0;
import com.thinkup.core.common.ooo.ooo;
import com.thinkup.core.o0.n0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class on extends o {
    public static final String oo = "on";
    private long m0;
    private n0 mm;
    private List<TUBaseAdAdapter> mo;
    private List<o0mm> om;
    private com.thinkup.core.m.m.m on;

    /* renamed from: com.thinkup.core.m.on$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] o;

        static {
            int[] iArr = new int[TUAdConst.CURRENCY.values().length];
            o = iArr;
            try {
                iArr[TUAdConst.CURRENCY.RMB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                o[TUAdConst.CURRENCY.RMB_CENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                o[TUAdConst.CURRENCY.USD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public on(o0om o0omVar) {
        super(o0omVar);
        this.om = Collections.synchronizedList(new ArrayList(this.o.mm));
        this.mo = Collections.synchronizedList(new ArrayList());
    }

    @Override // com.thinkup.core.m.o
    public final synchronized void m() throws Throwable {
        try {
            try {
                if (!this.n.get()) {
                    this.n.set(true);
                    ArrayList arrayList = new ArrayList(3);
                    ArrayList arrayList2 = new ArrayList(3);
                    for (o0mm o0mmVar : this.om) {
                        if (o(o0mmVar, "bid timeout", -3)) {
                            arrayList.add(o0mmVar);
                        } else {
                            o(o0mmVar, TUBiddingResult.fail("bid timeout!"), SystemClock.elapsedRealtime() - this.m0, -3, (com.thinkup.core.m.n.m) null, (com.thinkup.core.m.n.o) null);
                            arrayList2.add(o0mmVar);
                        }
                    }
                    this.om.clear();
                    com.thinkup.core.m.m.m mVar = this.on;
                    if (mVar != null) {
                        mVar.o(arrayList, arrayList2);
                    }
                    this.on = null;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // com.thinkup.core.m.o
    public final void o(final com.thinkup.core.m.m.m mVar) {
        this.on = mVar;
        List<o0mm> list = this.o.mm;
        this.m0 = SystemClock.elapsedRealtime();
        for (int i = 0; i < list.size(); i++) {
            final o0mm o0mmVar = list.get(i);
            if (o0mmVar != null) {
                long jOnnm = o0mmVar.onnm();
                if (jOnnm > 0) {
                    com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.m.on.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!on.this.n.get()) {
                                on.this.o(o0mmVar, mVar);
                            } else {
                                String str = on.oo;
                                o0mmVar.onn();
                            }
                        }
                    }, jOnnm);
                } else {
                    o(o0mmVar, mVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(final o0mm o0mmVar, com.thinkup.core.m.m.m mVar) {
        nm nmVarO = ooo.o(o0mmVar);
        TUBaseAdAdapter tUBaseAdAdapter = nmVarO != null ? nmVarO.o : null;
        if (tUBaseAdAdapter == null) {
            String strO = o0mmVar.o0m() + " not exist!";
            if (nmVarO != null) {
                strO = nmVarO.o(strO);
            }
            o(false, TUBiddingResult.fail(strO), o0mmVar, -9, (com.thinkup.core.m.n.m) null, (com.thinkup.core.m.n.o) null);
            return;
        }
        this.mo.add(tUBaseAdAdapter);
        try {
            com.thinkup.core.m.m.n nVar = new com.thinkup.core.m.m.n(tUBaseAdAdapter) { // from class: com.thinkup.core.m.on.2
                private void o(final TUBiddingResult tUBiddingResult, final com.thinkup.core.m.n.m mVar2, final com.thinkup.core.m.n.o oVar) {
                    com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.m.on.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            on.this.o(tUBiddingResult.isSuccessWithUseType(), tUBiddingResult, o0mmVar, on.o(tUBiddingResult), mVar2, oVar);
                        }
                    });
                }

                @Override // com.thinkup.core.api.TUBiddingListener
                public final void onC2SBidResult(TUBiddingResult tUBiddingResult) {
                    TUBaseAdAdapter tUBaseAdAdapter2 = this.n;
                    String internalNetworkSDKVersion = "";
                    if (tUBaseAdAdapter2 != null) {
                        try {
                            internalNetworkSDKVersion = tUBaseAdAdapter2.getInternalNetworkSDKVersion();
                        } catch (Throwable unused) {
                            String str = on.oo;
                        }
                        on.this.mo.remove(this.n);
                        this.n.releaseLoadResource();
                    }
                    o(tUBiddingResult, null, new com.thinkup.core.m.n.o(internalNetworkSDKVersion));
                }

                @Override // com.thinkup.core.api.TUBiddingListener
                public final void onC2SBiddingResultWithCache(TUBiddingResult tUBiddingResult, BaseAd baseAd) {
                    TUBaseAdAdapter tUBaseAdAdapter2 = this.n;
                    String internalNetworkSDKVersion = "";
                    if (tUBaseAdAdapter2 != null) {
                        try {
                            internalNetworkSDKVersion = tUBaseAdAdapter2.getInternalNetworkSDKVersion();
                        } catch (Throwable unused) {
                            String str = on.oo;
                        }
                        on.this.mo.remove(this.n);
                        this.n.releaseLoadResource();
                    }
                    o(tUBiddingResult, new com.thinkup.core.m.n.m(this.n, baseAd), new com.thinkup.core.m.n.o(internalNetworkSDKVersion));
                }
            };
            tUBaseAdAdapter.getInternalNetworkName();
            this.mm = com.thinkup.core.o0.nm.o(this.o.m).o(this.o.oo);
            mmm mmmVar = this.o.n;
            TUAdRequest tUAdRequestM = mmmVar != null ? mmmVar.m() : null;
            n0 n0Var = this.mm;
            o0om o0omVar = this.o;
            Map<String, Object> mapO = n0Var.o(o0omVar.oo, o0omVar.o0, o0mmVar, tUAdRequestM);
            try {
                double dO = com.thinkup.core.m.o0.m.o(this.o, o0mmVar);
                if (dO > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    mapO.put("bid_floor", Double.valueOf(dO * o(o0mmVar)));
                }
            } catch (Throwable th) {
                Log.w(on0.o, "C2S startBidRequest with exception:" + th.getMessage());
            }
            com.thinkup.core.common.on.n0 n0VarNmm = this.o.o0n.nmm();
            mo0.o(n0VarNmm, o0mmVar, 0, false);
            o00.o(mapO, n0VarNmm);
            if (o0mmVar.n0() == 22) {
                com.thinkup.core.common.ooo.om.o(this.mm, mapO, o0mmVar, this.o.om0);
            }
            mmm mmmVar2 = this.o.n;
            Context contextO = mmmVar2 != null ? mmmVar2.o() : null;
            if (contextO == null) {
                contextO = this.o.m;
            }
            boolean zInternalStartBiddingRequest = tUBaseAdAdapter.internalStartBiddingRequest(contextO, mapO, this.o.o0o, new com.thinkup.core.m.m.o(this.o.o0n, o0mmVar.onn(), mapO, nVar));
            if (mVar != null) {
                mVar.o(o0mmVar, tUBaseAdAdapter);
            }
            if (zInternalStartBiddingRequest) {
                return;
            }
            o(TUBiddingResult.fail("This network don't support head bidding in current TopOn's version."), o0mmVar);
        } catch (Throwable th2) {
            th2.printStackTrace();
            o(TUBiddingResult.fail(th2.getMessage()), o0mmVar);
        }
    }

    private static int m(TUBiddingResult tUBiddingResult) {
        if (tUBiddingResult.isSuccessWithUseType()) {
            return 0;
        }
        return TextUtils.equals(tUBiddingResult.errorMsg, TUBidRequestInfo.BID_TYPE_ERROR_TYPE) ? -10 : -1;
    }

    private static boolean m(double d, o0mm o0mmVar) {
        double dOm0n = o0mmVar.om0n();
        return dOm0n <= AudioStats.AUDIO_AMPLITUDE_NONE || d <= dOm0n;
    }

    private boolean o(final o0mm o0mmVar, om0 om0Var, long j, int i, com.thinkup.core.m.n.m mVar, com.thinkup.core.m.n.o oVar) {
        int i2;
        final TUBaseAdAdapter tUBaseAdAdapterO;
        boolean zIsSuccessWithUseType = om0Var.isSuccessWithUseType();
        com.thinkup.core.common.on.on0 on0VarO = o(o0mmVar, om0Var, j, mVar, oVar);
        double price = zIsSuccessWithUseType ? on0VarO.getPrice() : 0.0d;
        boolean zO = o.o(zIsSuccessWithUseType, o0mmVar, on0VarO);
        double dOm0n = o0mmVar.om0n();
        boolean z = dOm0n <= AudioStats.AUDIO_AMPLITUDE_NONE || price <= dOm0n;
        AdError adErrorO = onn.o(0, this.o.o0n, o0mmVar, on0VarO);
        boolean z2 = adErrorO != null;
        if (zIsSuccessWithUseType && !zO && z && !z2) {
            o0mmVar.onn();
            o0mmVar.n0();
            om0Var.getPrice();
            om0Var.getSortPrice();
            om0Var.currency.toString();
            o(o0mmVar, on0VarO);
            String str = mo.o0m.no;
            o0om o0omVar = this.o;
            on0.o(str, o0omVar.oo, o00.om(String.valueOf(o0omVar.om)), o0mmVar);
            return true;
        }
        if (zO) {
            o.o(o0mmVar, TUBidRequestInfo.LESS_THAN_BID_FLOOR_TYPE, j, -11);
            o0mmVar.m(price);
            o0mmVar.oo(on0VarO.getSortPrice());
            o0mmVar.o(on0VarO);
        } else if (z2) {
            o.o(o0mmVar, adErrorO.getPlatformMSG(), j, -13);
            o0mmVar.m(price);
            o0mmVar.oo(on0VarO.getSortPrice());
            o0mmVar.o(on0VarO);
        } else {
            if (z || o0mmVar.n0() != 72) {
                i2 = i;
            } else {
                om0Var.errorMsg = TUBidRequestInfo.JAD_PRICE_EXCEPTION_TYPE;
                i2 = -12;
            }
            o.o(o0mmVar, om0Var.errorMsg, j, i2);
            on0VarO.errorMsg = om0Var.getErrorMsg();
            o0mmVar.o(on0VarO);
        }
        if (mVar != null && (tUBaseAdAdapterO = mVar.o()) != null) {
            o0n.m().m(new Runnable() { // from class: com.thinkup.core.m.on.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        String str2 = on.oo;
                        Objects.toString(tUBaseAdAdapterO);
                        Objects.toString(o0mmVar);
                        TUBaseAdAdapter tUBaseAdAdapter = tUBaseAdAdapterO;
                        if (tUBaseAdAdapter != null) {
                            tUBaseAdAdapter.internalDestory();
                        }
                    } catch (Throwable th) {
                        Log.e(com.thinkup.core.common.n.mo.o0n, "destroy error:" + tUBaseAdAdapterO, th);
                    }
                }
            });
        }
        String str2 = mo.o0m.nm;
        o0om o0omVar2 = this.o;
        on0.o(str2, o0omVar2.oo, o00.om(String.valueOf(o0omVar2.om)), o0mmVar);
        return false;
    }

    private static void o(o0mm o0mmVar, om0 om0Var) {
        if (o0mmVar.n0() == 75) {
            o0mmVar.onn();
            Object extra = om0Var.getExtra();
            if (extra == null) {
                o0mmVar.onn();
                return;
            }
            String str = (String) extra;
            JSONObject jSONObjectOmoo = o0mmVar.omoo();
            if (jSONObjectOmoo != null && !TextUtils.isEmpty(str)) {
                double dOptDouble = jSONObjectOmoo.optDouble(str, AudioStats.AUDIO_AMPLITUDE_NONE);
                if (dOptDouble > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    o0mmVar.onn();
                    om0Var.setSortPrice(dOptDouble);
                    om0Var.setPrice(dOptDouble);
                    return;
                }
                o0mmVar.onn();
                return;
            }
            Objects.toString(jSONObjectOmoo);
            o0mmVar.onn();
        }
    }

    private com.thinkup.core.common.on.on0 o(o0mm o0mmVar, om0 om0Var, long j, com.thinkup.core.m.n.m mVar, com.thinkup.core.m.n.o oVar) {
        double d;
        double dO;
        Double dValueOf;
        o(o0mmVar, om0Var);
        o0mmVar.oo(j);
        o0mmVar.o(om0Var.currency);
        double dO2 = o(om0Var.getSortPrice(), o0mmVar);
        boolean zIsSamePrice = om0Var.isSamePrice();
        double dO3 = zIsSamePrice ? dO2 : o(om0Var.getPrice(), o0mmVar);
        Double dValueOf2 = null;
        if (dO2 <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            StringBuilder sb = new StringBuilder("NetworkName:");
            d = 0.0d;
            sb.append(o0mmVar.no());
            sb.append(",AdSourceId:");
            sb.append(o0mmVar.onn());
            sb.append(" c2s sort price return 0,please check network placement c2s config");
            Log.w(on0.o, sb.toString());
            dValueOf = Double.valueOf(dO2);
            dO = o00.o(o0mmVar);
        } else {
            d = 0.0d;
            dO = dO2;
            dValueOf = null;
        }
        if (dO3 <= d) {
            Log.w(on0.o, "NetworkName:" + o0mmVar.no() + ",AdSourceId:" + o0mmVar.onn() + " c2s real price return 0,please check network placement c2s config");
            dValueOf2 = Double.valueOf(dO3);
            dO3 = o00.o(o0mmVar);
        }
        double d2 = dO3;
        Double d3 = dValueOf2;
        if (dValueOf != null || d3 != null) {
            o0om o0omVar = this.o;
            com.thinkup.core.common.oo0.oo.o(o0omVar.o0, o0omVar.oo, o0mmVar, dValueOf, d3, oVar);
        }
        com.thinkup.core.common.on.on0 on0Var = new com.thinkup.core.common.on.on0(om0Var.isSuccessWithUseType(), dO, d2, om0Var.token, om0Var.winNoticeUrl, om0Var.loseNoticeUrl, om0Var.displayNoticeUrl, "");
        on0Var.n0 = o(o0mmVar);
        TUAdConst.CURRENCY currency = om0Var.currency;
        if (currency != null) {
            on0Var.m = currency.toString();
        }
        on0Var.setExtra(om0Var.getExtra());
        on0Var.setBiddingNotice(om0Var.biddingNotice);
        on0Var.om = o0mmVar.om0() + System.currentTimeMillis();
        on0Var.oo = o0mmVar.om0();
        on0Var.mn = o0mmVar.onn();
        on0Var.o0 = o0mmVar.n0();
        on0Var.o0n = mVar;
        on0Var.oo0 = mVar != null;
        double dO4 = om0Var.originPrice;
        int i = AnonymousClass4.o[om0Var.currency.ordinal()];
        if (i == 1) {
            dO4 = om0Var.originPrice;
        } else if (i == 2) {
            dO4 = om0Var.originPrice / 100.0d;
        } else if (i == 3) {
            dO4 = om0Var.originPrice * oo0.o();
        }
        on0Var.rmbPrice = dO4;
        o(o0mmVar.n0(), on0Var, AudioStats.AUDIO_AMPLITUDE_NONE, zIsSamePrice);
        o((om0) on0Var, o0mmVar);
        return on0Var;
    }

    @Override // com.thinkup.core.m.o
    public final void o(o0mm o0mmVar, om0 om0Var, long j) {
        o(o0mmVar, om0Var, j, -1, (com.thinkup.core.m.n.m) null, (com.thinkup.core.m.n.o) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(boolean z, TUBiddingResult tUBiddingResult, o0mm o0mmVar, int i, com.thinkup.core.m.n.m mVar, com.thinkup.core.m.n.o oVar) {
        boolean z2;
        mm0 mm0VarOmmm;
        mm0 mm0VarOn0o;
        if (z) {
            try {
                n nVarO = n.o();
                String strOnn = o0mmVar.onn();
                ConcurrentHashMap<String, Integer> concurrentHashMap = nVarO.m;
                if (concurrentHashMap != null) {
                    if (concurrentHashMap.get(strOnn + "_c2sfirstStatus") == null) {
                        z2 = true;
                        com.thinkup.core.common.oo0.oo.o(this.o.oo, o0mmVar, z2, SystemClock.elapsedRealtime() - this.m0, this.o);
                    } else {
                        z2 = false;
                        com.thinkup.core.common.oo0.oo.o(this.o.oo, o0mmVar, z2, SystemClock.elapsedRealtime() - this.m0, this.o);
                    }
                } else {
                    z2 = true;
                    com.thinkup.core.common.oo0.oo.o(this.o.oo, o0mmVar, z2, SystemClock.elapsedRealtime() - this.m0, this.o);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        n nVarO2 = n.o();
        String strOnn2 = o0mmVar.onn();
        if (nVarO2.m == null) {
            nVarO2.m = new ConcurrentHashMap<>();
        }
        nVarO2.m.put(strOnn2 + "_c2sfirstStatus", 1);
        if (!this.n.get()) {
            boolean zO = o(o0mmVar, tUBiddingResult, SystemClock.elapsedRealtime() - this.m0, i, mVar, oVar);
            List<o0mm> listSynchronizedList = Collections.synchronizedList(new ArrayList(1));
            listSynchronizedList.add(o0mmVar);
            this.om.remove(o0mmVar);
            if (this.om.size() == 0) {
                this.n.set(true);
            }
            if (this.on != null) {
                if (!zO) {
                    zO = o(o0mmVar, tUBiddingResult.errorMsg, -1);
                }
                if (zO) {
                    n0 n0Var = this.mm;
                    if (n0Var != null && (mm0VarOmmm = o0mmVar.ommm()) != null && (mm0VarOn0o = n0Var.on0o()) != null) {
                        String strN = mm0VarOn0o.n();
                        mm0VarOmmm.n(strN);
                        if (!TextUtils.isEmpty(strN)) {
                            String strOnn3 = o0mmVar.onn();
                            com.thinkup.core.common.o00.m mVarM = com.thinkup.core.common.o00.o.m(strN, strOnn3 + "_" + o0mmVar.m0n() + "_" + this.o.o0);
                            mVarM.m();
                            mm0VarOmmm.m(mVarM.o());
                            com.thinkup.core.common.o00.m mVarM2 = com.thinkup.core.common.o00.o.m(strN, strOnn3 + "_" + o0mmVar.m0() + "_" + this.o.o0);
                            mVarM2.m();
                            mm0VarOmmm.o0(mVarM2.o());
                        }
                    }
                    this.on.o(listSynchronizedList, (List<o0mm>) null);
                    return;
                }
                this.on.o((List<o0mm>) null, listSynchronizedList);
            }
            return;
        }
        com.thinkup.core.common.on.on0 on0VarO = o(o0mmVar, tUBiddingResult, SystemClock.elapsedRealtime() - this.m0, mVar, oVar);
        com.thinkup.core.m.o0.n.o(on0VarO, new mnn(4, o0mmVar, this.o.o0n, on0VarO.getPrice()), true, 29);
    }

    private synchronized void o(TUBiddingResult tUBiddingResult, o0mm o0mmVar) {
        o(false, tUBiddingResult, o0mmVar, -1, (com.thinkup.core.m.n.m) null, (com.thinkup.core.m.n.o) null);
    }

    private static TUBiddingResult o(String str) {
        return TUBiddingResult.fail(str);
    }

    private static void o(om0 om0Var, o0mm o0mmVar) {
        double dOmo0 = o0mmVar.omo0();
        double d = om0Var.originPrice;
        if (dOmo0 > AudioStats.AUDIO_AMPLITUDE_NONE) {
            double d2 = om0Var.originPrice * (1.0d - dOmo0);
            om0Var.setPrice(d2);
            om0Var.setSortPrice(d2);
        }
    }

    private void o(n0 n0Var, o0mm o0mmVar) {
        mm0 mm0VarOmmm;
        mm0 mm0VarOn0o;
        if (n0Var == null || o0mmVar == null || (mm0VarOmmm = o0mmVar.ommm()) == null || (mm0VarOn0o = n0Var.on0o()) == null) {
            return;
        }
        String strN = mm0VarOn0o.n();
        mm0VarOmmm.n(strN);
        if (TextUtils.isEmpty(strN)) {
            return;
        }
        String strOnn = o0mmVar.onn();
        com.thinkup.core.common.o00.m mVarM = com.thinkup.core.common.o00.o.m(strN, strOnn + "_" + o0mmVar.m0n() + "_" + this.o.o0);
        mVarM.m();
        mm0VarOmmm.m(mVarM.o());
        com.thinkup.core.common.o00.m mVarM2 = com.thinkup.core.common.o00.o.m(strN, strOnn + "_" + o0mmVar.m0() + "_" + this.o.o0);
        mVarM2.m();
        mm0VarOmmm.o0(mVarM2.o());
    }

    public static /* synthetic */ int o(TUBiddingResult tUBiddingResult) {
        if (tUBiddingResult.isSuccessWithUseType()) {
            return 0;
        }
        return TextUtils.equals(tUBiddingResult.errorMsg, TUBidRequestInfo.BID_TYPE_ERROR_TYPE) ? -10 : -1;
    }
}
