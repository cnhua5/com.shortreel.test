package com.thinkup.core.m;

import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUBidRequestInfo;
import com.thinkup.core.api.TUBidRequestInfoListener;
import com.thinkup.core.common.on.mmm;
import com.thinkup.core.common.on.nm;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0om;
import com.thinkup.core.common.ooo.mo0;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.core.common.ooo.ooo;
import com.thinkup.core.o0.n0;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class om {
    public static String o = "om";
    o0om m;
    Map<String, Object> n;
    o o0;

    /* renamed from: com.thinkup.core.m.om$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ o0mm m;
        final /* synthetic */ TUBaseAdAdapter o;

        public AnonymousClass1(TUBaseAdAdapter tUBaseAdAdapter, o0mm o0mmVar) {
            tUBaseAdAdapter = tUBaseAdAdapter;
            o0mmVar = o0mmVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            om.o(om.this, tUBaseAdAdapter, o0mmVar);
        }
    }

    /* renamed from: com.thinkup.core.m.om$2 */
    public class AnonymousClass2 implements TUBidRequestInfoListener {
        final /* synthetic */ o0mm o;

        public AnonymousClass2(o0mm o0mmVar) {
            this.o = o0mmVar;
        }

        @Override // com.thinkup.core.api.TUBidRequestInfoListener
        public final void onFailed(String str) {
            o oVar = om.this.o0;
            if (oVar != null) {
                oVar.onBidTokenObtainFail(str, this.o);
            }
        }

        @Override // com.thinkup.core.api.TUBidRequestInfoListener
        public final void onSuccess(TUBidRequestInfo tUBidRequestInfo) {
            om.o(om.this, this.o, tUBidRequestInfo);
        }
    }

    /* renamed from: com.thinkup.core.m.om$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ o0mm m;
        final /* synthetic */ TUBidRequestInfo o;

        public AnonymousClass3(TUBidRequestInfo tUBidRequestInfo, o0mm o0mmVar) {
            this.o = tUBidRequestInfo;
            this.m = o0mmVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:119:0x00aa A[Catch: all -> 0x005e, TryCatch #2 {all -> 0x005e, blocks: (B:85:0x0000, B:87:0x0004, B:90:0x000c, B:97:0x004e, B:99:0x0057, B:102:0x0061, B:104:0x006d, B:106:0x0075, B:108:0x007f, B:110:0x0085, B:111:0x0087, B:113:0x0099, B:117:0x00a3, B:119:0x00aa, B:121:0x00b4, B:142:0x0113, B:144:0x0118, B:114:0x009b, B:116:0x009f, B:145:0x011d, B:147:0x0128, B:96:0x004b, B:148:0x012e, B:150:0x0134, B:127:0x00c1, B:129:0x00dc, B:130:0x00e2, B:132:0x00e8, B:135:0x00f8, B:137:0x00fc, B:138:0x0103, B:140:0x0107, B:93:0x0031), top: B:160:0x0000, inners: #0, #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:144:0x0118 A[Catch: all -> 0x005e, TryCatch #2 {all -> 0x005e, blocks: (B:85:0x0000, B:87:0x0004, B:90:0x000c, B:97:0x004e, B:99:0x0057, B:102:0x0061, B:104:0x006d, B:106:0x0075, B:108:0x007f, B:110:0x0085, B:111:0x0087, B:113:0x0099, B:117:0x00a3, B:119:0x00aa, B:121:0x00b4, B:142:0x0113, B:144:0x0118, B:114:0x009b, B:116:0x009f, B:145:0x011d, B:147:0x0128, B:96:0x004b, B:148:0x012e, B:150:0x0134, B:127:0x00c1, B:129:0x00dc, B:130:0x00e2, B:132:0x00e8, B:135:0x00f8, B:137:0x00fc, B:138:0x0103, B:140:0x0107, B:93:0x0031), top: B:160:0x0000, inners: #0, #1 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 335
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.m.om.AnonymousClass3.run():void");
        }
    }

    public interface o {
        void onBidTokenObtainFail(String str, o0mm o0mmVar);

        void onBidTokenObtainStart(o0mm o0mmVar, TUBaseAdAdapter tUBaseAdAdapter);

        void onBidTokenObtainSuccess(o0mm o0mmVar, JSONObject jSONObject);
    }

    public om(o0om o0omVar) {
        this.m = o0omVar;
        this.n = o0omVar.o0o;
    }

    private static void m(JSONObject jSONObject, o0mm o0mmVar) {
        if (o0mmVar == null || jSONObject == null || o0mmVar.n0() != 2) {
            return;
        }
        try {
            jSONObject.put("admob_bid_type", o0mmVar.om00());
            jSONObject.put("network_id", o0mmVar.oonn());
        } catch (Throwable unused) {
        }
    }

    public final void o(o0mm o0mmVar, o oVar) {
        this.o0 = oVar;
        nm nmVarO = ooo.o(o0mmVar);
        TUBaseAdAdapter tUBaseAdAdapter = nmVarO != null ? nmVarO.o : null;
        if (tUBaseAdAdapter != null) {
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.m.om.1
                final /* synthetic */ o0mm m;
                final /* synthetic */ TUBaseAdAdapter o;

                public AnonymousClass1(TUBaseAdAdapter tUBaseAdAdapter2, o0mm o0mmVar2) {
                    tUBaseAdAdapter = tUBaseAdAdapter2;
                    o0mmVar = o0mmVar2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    om.o(om.this, tUBaseAdAdapter, o0mmVar);
                }
            });
            return;
        }
        String strO = TUBidRequestInfo.NO_ADAPTER_ERROR_TYPE;
        if (nmVarO != null) {
            strO = nmVarO.o(TUBidRequestInfo.NO_ADAPTER_ERROR_TYPE);
        }
        oVar.onBidTokenObtainFail(strO, o0mmVar2);
    }

    private void o(TUBaseAdAdapter tUBaseAdAdapter, o0mm o0mmVar) {
        try {
            mmm mmmVar = this.m.n;
            TUAdRequest tUAdRequestM = mmmVar != null ? mmmVar.m() : null;
            n0 n0VarO = this.m.nm.o();
            o0om o0omVar = this.m;
            Map<String, Object> mapO = n0VarO.o(o0omVar.oo, o0omVar.o0, o0mmVar, tUAdRequestM);
            com.thinkup.core.common.on.n0 n0VarNmm = this.m.o0n.nmm();
            mo0.o(n0VarNmm, o0mmVar, 0, false);
            o00.o(mapO, n0VarNmm);
            tUBaseAdAdapter.internalGetBidRequestInfo(this.m.m, mapO, this.n, new AnonymousClass2(o0mmVar));
            o oVar = this.o0;
            if (oVar != null) {
                oVar.onBidTokenObtainStart(o0mmVar, tUBaseAdAdapter);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            o oVar2 = this.o0;
            if (oVar2 != null) {
                oVar2.onBidTokenObtainFail(th.getMessage(), o0mmVar);
            }
        }
    }

    private void o(o0mm o0mmVar, TUBidRequestInfo tUBidRequestInfo) {
        com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass3(tUBidRequestInfo, o0mmVar));
    }

    public static /* synthetic */ void o(om omVar, TUBaseAdAdapter tUBaseAdAdapter, o0mm o0mmVar) {
        try {
            mmm mmmVar = omVar.m.n;
            TUAdRequest tUAdRequestM = mmmVar != null ? mmmVar.m() : null;
            n0 n0VarO = omVar.m.nm.o();
            o0om o0omVar = omVar.m;
            Map<String, Object> mapO = n0VarO.o(o0omVar.oo, o0omVar.o0, o0mmVar, tUAdRequestM);
            com.thinkup.core.common.on.n0 n0VarNmm = omVar.m.o0n.nmm();
            mo0.o(n0VarNmm, o0mmVar, 0, false);
            o00.o(mapO, n0VarNmm);
            tUBaseAdAdapter.internalGetBidRequestInfo(omVar.m.m, mapO, omVar.n, omVar.new AnonymousClass2(o0mmVar));
            o oVar = omVar.o0;
            if (oVar != null) {
                oVar.onBidTokenObtainStart(o0mmVar, tUBaseAdAdapter);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            o oVar2 = omVar.o0;
            if (oVar2 != null) {
                oVar2.onBidTokenObtainFail(th.getMessage(), o0mmVar);
            }
        }
    }

    public static /* synthetic */ void o(om omVar, o0mm o0mmVar, TUBidRequestInfo tUBidRequestInfo) {
        com.thinkup.core.common.ooo.m.m.o().o(omVar.new AnonymousClass3(tUBidRequestInfo, o0mmVar));
    }

    public static /* synthetic */ void o(JSONObject jSONObject, o0mm o0mmVar) {
        if (o0mmVar == null || jSONObject == null || o0mmVar.n0() != 2) {
            return;
        }
        try {
            jSONObject.put("admob_bid_type", o0mmVar.om00());
            jSONObject.put("network_id", o0mmVar.oonn());
        } catch (Throwable unused) {
        }
    }
}
