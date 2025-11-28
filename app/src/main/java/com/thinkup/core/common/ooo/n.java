package com.thinkup.core.common.ooo;

import android.text.TextUtils;
import com.thinkup.core.api.TUAdMixBidInfo;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.common.on.mnn;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0mo;
import java.util.List;
import java.util.Objects;

/* loaded from: classes7.dex */
public class n {
    private static volatile n m = null;
    private static final String o = "thinkup_event_listener";

    /* renamed from: com.thinkup.core.common.ooo.n$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ o0mo m;
        final /* synthetic */ int n;
        final /* synthetic */ TUBaseAdAdapter o;

        public AnonymousClass1(TUBaseAdAdapter tUBaseAdAdapter, o0mo o0moVar, int i) {
            tUBaseAdAdapter = tUBaseAdAdapter;
            o0moVar = o0moVar;
            i = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUAdMixBidInfo.XBiddingInfo xBiddingInfo;
            TUAdMixBidInfo.BidEntity biddingInfo;
            try {
                com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
                if (mVarM == null || mVarM.n() == null || !mVarM.n().contains(28) || (xBiddingInfo = TUAdMixBidInfo.getInstance().getXBiddingInfo()) == null || (biddingInfo = xBiddingInfo.getBiddingInfo(com.thinkup.core.common.n.mn.o(tUBaseAdAdapter))) == null) {
                    return;
                }
                String adTittle = biddingInfo.getAdTittle();
                String adUserName = biddingInfo.getAdUserName();
                if (TextUtils.isEmpty(adTittle) && TextUtils.isEmpty(adUserName)) {
                    return;
                }
                List<com.thinkup.core.common.on.o> listO = com.thinkup.core.common.o.o().o(o0moVar.oomm());
                if (listO != null) {
                    listO.size();
                    for (com.thinkup.core.common.on.o oVar : listO) {
                        if (oVar != null && oVar.n() == 0) {
                            com.thinkup.core.common.on.n0 n0VarMo = oVar.mo();
                            o0mm unitGroupInfo = oVar.oo().getUnitGroupInfo();
                            if (unitGroupInfo != null && unitGroupInfo.n0() == 28 && unitGroupInfo.oo0()) {
                                com.thinkup.core.common.on.on0 on0VarN0o = unitGroupInfo.n0o();
                                Objects.toString(on0VarN0o);
                                if (on0VarN0o != null) {
                                    mnn mnnVar = new mnn(8, unitGroupInfo, n0VarMo, o00.o(unitGroupInfo));
                                    mnnVar.o(biddingInfo);
                                    mnnVar.o(i);
                                    com.thinkup.core.m.o0.n.o(on0VarN0o, mnnVar, true, 32);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private n() {
    }

    public static n o() {
        if (m == null) {
            synchronized (n.class) {
                try {
                    if (m == null) {
                        m = new n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public final void m(TUBaseAdAdapter tUBaseAdAdapter) {
        if (tUBaseAdAdapter != null) {
            m(tUBaseAdAdapter, tUBaseAdAdapter.getTrackingInfo());
        }
    }

    public final void m(TUBaseAdAdapter tUBaseAdAdapter, com.thinkup.core.common.on.n0 n0Var) {
        if (tUBaseAdAdapter != null) {
            o(n0Var, tUBaseAdAdapter.getUnitGroupInfo(), tUBaseAdAdapter, 1);
        }
    }

    public final void o(TUBaseAdAdapter tUBaseAdAdapter) {
        if (tUBaseAdAdapter != null) {
            o(tUBaseAdAdapter, tUBaseAdAdapter.getTrackingInfo());
        }
    }

    public final void o(TUBaseAdAdapter tUBaseAdAdapter, com.thinkup.core.common.on.n0 n0Var) {
        if (tUBaseAdAdapter != null) {
            o(n0Var, tUBaseAdAdapter.getUnitGroupInfo(), tUBaseAdAdapter, 0);
        }
    }

    private void o(o0mo o0moVar, o0mm o0mmVar, TUBaseAdAdapter tUBaseAdAdapter, int i) {
        if (o0moVar == null || o0mmVar == null || o0mmVar.n0() == 8) {
            return;
        }
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.ooo.n.1
            final /* synthetic */ o0mo m;
            final /* synthetic */ int n;
            final /* synthetic */ TUBaseAdAdapter o;

            public AnonymousClass1(TUBaseAdAdapter tUBaseAdAdapter2, o0mo o0moVar2, int i2) {
                tUBaseAdAdapter = tUBaseAdAdapter2;
                o0moVar = o0moVar2;
                i = i2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUAdMixBidInfo.XBiddingInfo xBiddingInfo;
                TUAdMixBidInfo.BidEntity biddingInfo;
                try {
                    com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
                    if (mVarM == null || mVarM.n() == null || !mVarM.n().contains(28) || (xBiddingInfo = TUAdMixBidInfo.getInstance().getXBiddingInfo()) == null || (biddingInfo = xBiddingInfo.getBiddingInfo(com.thinkup.core.common.n.mn.o(tUBaseAdAdapter))) == null) {
                        return;
                    }
                    String adTittle = biddingInfo.getAdTittle();
                    String adUserName = biddingInfo.getAdUserName();
                    if (TextUtils.isEmpty(adTittle) && TextUtils.isEmpty(adUserName)) {
                        return;
                    }
                    List<com.thinkup.core.common.on.o> listO = com.thinkup.core.common.o.o().o(o0moVar.oomm());
                    if (listO != null) {
                        listO.size();
                        for (com.thinkup.core.common.on.o oVar : listO) {
                            if (oVar != null && oVar.n() == 0) {
                                com.thinkup.core.common.on.n0 n0VarMo = oVar.mo();
                                o0mm unitGroupInfo = oVar.oo().getUnitGroupInfo();
                                if (unitGroupInfo != null && unitGroupInfo.n0() == 28 && unitGroupInfo.oo0()) {
                                    com.thinkup.core.common.on.on0 on0VarN0o = unitGroupInfo.n0o();
                                    Objects.toString(on0VarN0o);
                                    if (on0VarN0o != null) {
                                        mnn mnnVar = new mnn(8, unitGroupInfo, n0VarMo, o00.o(unitGroupInfo));
                                        mnnVar.o(biddingInfo);
                                        mnnVar.o(i);
                                        com.thinkup.core.m.o0.n.o(on0VarN0o, mnnVar, true, 32);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }, 2);
    }
}
