package com.thinkup.core.m;

import android.os.SystemClock;
import android.util.Log;
import com.thinkup.core.api.MediationBidManager;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.on.nm;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0om;
import com.thinkup.core.common.on.om0;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.ooo.ooo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class oo extends o {
    private long om;
    private com.thinkup.core.m.m.m on;
    private String oo;

    public oo(o0om o0omVar) {
        super(o0omVar);
        this.oo = "IH Bidding";
    }

    @Override // com.thinkup.core.m.o
    public final void m() {
        o((List<o0mm>) null, -3);
    }

    @Override // com.thinkup.core.m.o
    public final void o(o0mm o0mmVar, om0 om0Var, long j) {
    }

    private static void m(o0mm o0mmVar, String str, long j, int i) {
        o.o(o0mmVar, str, j, i);
    }

    private void m(o0mm o0mmVar) {
        on0 on0Var = new on0(true, o0mmVar.m0n(), o0mmVar.mo0(), "", "", "", "");
        on0Var.om = o0mmVar.om0() + System.currentTimeMillis();
        on0Var.oo = o0mmVar.om0();
        o(o0mmVar, on0Var);
    }

    @Override // com.thinkup.core.m.o
    public final void o(final com.thinkup.core.m.m.m mVar) throws JSONException {
        this.on = mVar;
        this.om = SystemClock.elapsedRealtime();
        List<o0mm> list = this.o.mm;
        if (TUSDK.isNetworkLogDebug()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("Start IH Bidding List", o.o(list));
            } catch (Exception unused) {
            }
            com.thinkup.core.common.ooo.on0.o(com.thinkup.core.common.ooo.on0.o, jSONObject.toString(), false);
        }
        if (n.o().m() == null) {
            Iterator<o0mm> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                nm nmVarO = ooo.o(it.next());
                TUBaseAdAdapter tUBaseAdAdapter = nmVarO != null ? nmVarO.o : null;
                if (tUBaseAdAdapter != null) {
                    MediationBidManager bidManager = tUBaseAdAdapter.getBidManager();
                    if (bidManager != null) {
                        n.o().o(bidManager);
                    }
                }
            }
        }
        MediationBidManager mediationBidManagerM = n.o().m();
        if (mediationBidManagerM == null) {
            Log.i(com.thinkup.core.common.ooo.on0.o, "No BidManager.");
            o((List<o0mm>) null, -9);
        } else {
            mediationBidManagerM.setBidRequestUrl(this.o.nn);
            mediationBidManagerM.startBid(this.o, new MediationBidManager.BidListener() { // from class: com.thinkup.core.m.oo.1
                @Override // com.thinkup.core.api.MediationBidManager.BidListener
                public final void onBidFail(String str) {
                }

                @Override // com.thinkup.core.api.MediationBidManager.BidListener
                public final void onBidStart(o0mm o0mmVar, TUBaseAdAdapter tUBaseAdAdapter2) {
                    com.thinkup.core.m.m.m mVar2 = mVar;
                    if (mVar2 != null) {
                        mVar2.o(o0mmVar, tUBaseAdAdapter2);
                    }
                }

                @Override // com.thinkup.core.api.MediationBidManager.BidListener
                public final void onBidSuccess(List<o0mm> list2) {
                    oo.this.o(list2, -1);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(List<o0mm> list, int i) {
        try {
            if (this.n.get()) {
                return;
            }
            this.n.set(true);
            List<o0mm> arrayList = list == null ? new ArrayList<>() : list;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.om;
            ArrayList arrayList2 = new ArrayList();
            for (o0mm o0mmVar : this.o.mm) {
                Iterator<o0mm> it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        o0mm next = it.next();
                        if (o0mmVar.onn().equals(next.onn())) {
                            next.oo(jElapsedRealtime);
                            next.mm(0);
                            on0 on0Var = new on0(true, next.m0n(), next.mo0(), "", "", "", "");
                            on0Var.om = next.om0() + System.currentTimeMillis();
                            on0Var.oo = next.om0();
                            o(next, on0Var);
                            break;
                        }
                    } else {
                        if (MediationBidManager.NO_BID_TOKEN_ERROR.equals(o0mmVar.moo())) {
                            m(o0mmVar, "No Bid Info.", 0L, -2);
                        } else {
                            m(o0mmVar, "No Bid Info.", jElapsedRealtime, i);
                        }
                        if (o(o0mmVar, "No Bid Info.", i)) {
                            arrayList.add(o0mmVar);
                        } else {
                            arrayList2.add(o0mmVar);
                        }
                    }
                }
            }
            if (TUSDK.isNetworkLogDebug()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("IH Bidding Success List", o.o(arrayList));
                    jSONObject.put("IH Bidding Fail List", o.o(arrayList2));
                } catch (Exception unused) {
                }
                com.thinkup.core.common.ooo.on0.o(this.oo, jSONObject.toString(), false);
            }
            this.n.set(true);
            com.thinkup.core.m.m.m mVar = this.on;
            if (mVar != null) {
                mVar.o(arrayList, arrayList2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
