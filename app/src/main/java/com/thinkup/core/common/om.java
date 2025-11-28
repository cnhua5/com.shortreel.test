package com.thinkup.core.common;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.camera.video.AudioStats;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUAdStatusInfo;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.basead.adx.api.TUAdxSetting;
import com.thinkup.core.common.m0;
import com.thinkup.core.common.mm;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.o.n;
import com.thinkup.core.common.on.mmm;
import com.thinkup.core.common.on.o00m;
import com.thinkup.core.common.on.o00n;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0n0;
import com.thinkup.core.common.on.o0nm;
import com.thinkup.core.common.on.o0om;
import com.thinkup.core.common.on.omn;
import com.thinkup.core.common.on.ono;
import com.thinkup.core.common.on.oo00;
import com.thinkup.core.common.ooo.mo0;
import com.thinkup.core.common.ooo.on0;
import com.thinkup.core.common.ooo.onn;
import com.thinkup.core.debugger.CoreDebuggerManager;
import com.thinkup.core.o0.nm;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class om {
    protected String m;
    com.thinkup.core.common.nn.o0 mm;
    com.thinkup.core.common.nn.n mo;
    private boolean nm;
    private long nn;
    protected Context o;
    protected boolean o0;
    private mmm o0m;
    private TUAdRequest o0o;
    nm on;
    private final String n0 = om.class.getSimpleName();
    protected String oo = "";
    private String no = "";
    private boolean o00 = false;
    protected int om = 1;
    m0.o0 mn = new m0.o0() { // from class: com.thinkup.core.common.om.5
        public AnonymousClass5() {
        }

        @Override // com.thinkup.core.common.m0.o0
        public final void o(on onVar) {
            if (onVar != null) {
                onVar.m();
            }
        }
    };
    protected ConcurrentHashMap<String, on> n = new ConcurrentHashMap<>(5);
    final List<o0n0> m0 = Collections.synchronizedList(new ArrayList(2));

    /* renamed from: com.thinkup.core.common.om$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ long m0;
        final /* synthetic */ String n;
        final /* synthetic */ mmm o;
        final /* synthetic */ com.thinkup.core.common.n.o o0;
        final /* synthetic */ Map om;
        final /* synthetic */ int[] on;
        final /* synthetic */ Context oo;

        public AnonymousClass1(mmm mmmVar, String str, String str2, com.thinkup.core.common.n.o oVar, Context context, Map map, int[] iArr, long j) {
            mmmVar = mmmVar;
            str = str;
            str = str2;
            oVar = oVar;
            context = context;
            map = map;
            iArr = iArr;
            j = j;
        }

        /* JADX WARN: Removed duplicated region for block: B:257:0x019e A[PHI: r0 r8
  0x019e: PHI (r0v55 com.thinkup.core.o0.n0) = (r0v54 com.thinkup.core.o0.n0), (r0v54 com.thinkup.core.o0.n0), (r0v124 com.thinkup.core.o0.n0) binds: [B:240:0x0163, B:241:0x0165, B:255:0x0195] A[DONT_GENERATE, DONT_INLINE]
  0x019e: PHI (r8v3 long) = (r8v2 long), (r8v2 long), (r8v13 long) binds: [B:240:0x0163, B:241:0x0165, B:255:0x0195] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 1132
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.om.AnonymousClass1.run():void");
        }
    }

    /* renamed from: com.thinkup.core.common.om$3 */
    public class AnonymousClass3 implements com.thinkup.core.common.oom.m.m {
        final /* synthetic */ Context m;
        final /* synthetic */ String n;
        final /* synthetic */ mmm o;
        final /* synthetic */ String o0;
        final /* synthetic */ com.thinkup.core.common.on.n0 om;
        final /* synthetic */ com.thinkup.core.o0.n0 oo;

        public AnonymousClass3(mmm mmmVar, Context context, String str, String str2, com.thinkup.core.o0.n0 n0Var, com.thinkup.core.common.on.n0 n0Var2) {
            this.o = mmmVar;
            this.m = context;
            this.n = str;
            this.o0 = str2;
            this.oo = n0Var;
            this.om = n0Var2;
        }

        @Override // com.thinkup.core.common.oom.m.m
        public final void o() {
            com.thinkup.core.common.on.om omVar = this.o.no;
            if (omVar != null) {
                omVar.on(System.currentTimeMillis());
            }
            om.m(om.this, this.m, this.n, this.o0, this.oo, this.om, this.o);
        }
    }

    /* renamed from: com.thinkup.core.common.om$5 */
    public class AnonymousClass5 implements m0.o0 {
        public AnonymousClass5() {
        }

        @Override // com.thinkup.core.common.m0.o0
        public final void o(on onVar) {
            if (onVar != null) {
                onVar.m();
            }
        }
    }

    /* renamed from: com.thinkup.core.common.om$6 */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ String o;

        public AnonymousClass6(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            on onVar = om.this.n.get(str);
            if (onVar != null) {
                onVar.on();
            }
        }
    }

    /* renamed from: com.thinkup.core.common.om$7 */
    public class AnonymousClass7 implements com.thinkup.core.common.n.o {
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ com.thinkup.core.common.n.o[] o;
        final /* synthetic */ String o0;
        final /* synthetic */ com.thinkup.core.o0.n0 om;
        final /* synthetic */ mmm oo;

        public AnonymousClass7(com.thinkup.core.common.n.o[] oVarArr, String str, String str2, String str3, mmm mmmVar, com.thinkup.core.o0.n0 n0Var) {
            this.o = oVarArr;
            this.m = str;
            this.n = str2;
            this.o0 = str3;
            this.oo = mmmVar;
            this.om = n0Var;
        }

        @Override // com.thinkup.core.common.n.o
        public final void onAdLoadFail(AdError adError) {
            if (this.o[0] != null) {
                com.thinkup.core.common.oo0.oo.o(this.m, this.n, (com.thinkup.core.common.on.n0) null, this.o0, this.oo.o, this.om, false, "0", "0", "");
                this.o[0].onAdLoadFail(adError);
            }
        }

        @Override // com.thinkup.core.common.n.o
        public final void onAdLoaded() {
            if (this.o[0] != null) {
                com.thinkup.core.common.oo0.oo.o(this.m, this.n, (com.thinkup.core.common.on.n0) null, this.o0, this.oo.o, this.om, true, "0", "1", "");
                this.o[0].onAdLoaded();
            }
        }
    }

    /* renamed from: com.thinkup.core.common.om$8 */
    public class AnonymousClass8 implements com.thinkup.core.common.n.o {
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ String o;
        final /* synthetic */ mmm o0;
        final /* synthetic */ com.thinkup.core.common.n.o[] om;
        final /* synthetic */ Context on;
        final /* synthetic */ com.thinkup.core.o0.n0 oo;

        public AnonymousClass8(String str, String str2, String str3, mmm mmmVar, com.thinkup.core.o0.n0 n0Var, com.thinkup.core.common.n.o[] oVarArr, Context context) {
            this.o = str;
            this.m = str2;
            this.n = str3;
            this.o0 = mmmVar;
            this.oo = n0Var;
            this.om = oVarArr;
            this.on = context;
        }

        @Override // com.thinkup.core.common.n.o
        public final void onAdLoadFail(AdError adError) {
            com.thinkup.core.common.on.o oVarM = om.m(this.on, this.m, this.n, this.o0);
            if (oVarM == null) {
                oon.o().m(this.m, this.o0.m());
                com.thinkup.core.common.oo0.oo.o(this.o, this.m, (com.thinkup.core.common.on.n0) null, this.n, this.o0.o, this.oo, false, "0", "0", "");
                com.thinkup.core.common.n.o oVar = this.om[0];
                if (oVar != null) {
                    oVar.onAdLoadFail(adError);
                    return;
                }
                return;
            }
            on0.o("Shared", "placementId:" + this.o + ";result_callback:success;");
            com.thinkup.core.common.on.n0 n0VarMo = oVarM.mo();
            com.thinkup.core.common.oo0.oo.o(this.o, this.m, n0VarMo, this.n, this.o0.o, this.oo, true, "1", "0", n0VarMo != null ? n0VarMo.oomn() : "");
            com.thinkup.core.common.n.o oVar2 = this.om[0];
            if (oVar2 != null) {
                oVar2.onAdLoaded();
            }
        }

        @Override // com.thinkup.core.common.n.o
        public final void onAdLoaded() {
            com.thinkup.core.common.oo0.oo.o(this.o, this.m, (com.thinkup.core.common.on.n0) null, this.n, this.o0.o, this.oo, true, "2", "1", "");
            com.thinkup.core.common.n.o oVar = this.om[0];
            if (oVar != null) {
                oVar.onAdLoaded();
            }
        }
    }

    /* renamed from: com.thinkup.core.common.om$9 */
    public class AnonymousClass9 implements Comparator<com.thinkup.core.common.on.o> {
        public AnonymousClass9() {
        }

        private static int o(com.thinkup.core.common.on.o oVar, com.thinkup.core.common.on.o oVar2) {
            return com.thinkup.core.common.ooo.n0.o(oVar.nn(), oVar2.nn());
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(com.thinkup.core.common.on.o oVar, com.thinkup.core.common.on.o oVar2) {
            return com.thinkup.core.common.ooo.n0.o(oVar.nn(), oVar2.nn());
        }
    }

    private om(Context context, String str) {
        this.o = context.getApplicationContext();
        this.m = str;
        if (com.thinkup.core.common.n.o0n.m().on() == null) {
            com.thinkup.core.common.n.o0n.m().o(this.o);
        }
    }

    public static /* synthetic */ boolean m0(om omVar) {
        omVar.nm = false;
        return false;
    }

    private boolean mn() {
        return System.currentTimeMillis() - this.nn <= 2000;
    }

    public static /* synthetic */ long mo(om omVar) {
        omVar.nn = 0L;
        return 0L;
    }

    private mmm n0() {
        return this.o0m;
    }

    public boolean nm() {
        com.thinkup.core.common.nn.o0 o0Var = this.mm;
        return o0Var != null && o0Var.m();
    }

    private void nn() {
        com.thinkup.core.common.nn.o0 o0Var = this.mm;
        if (o0Var != null) {
            o0Var.o0();
        }
    }

    private boolean no() {
        return !TextUtils.isEmpty(this.oo);
    }

    private void o00() {
        com.thinkup.core.common.nn.o0 o0Var = this.mm;
        if (o0Var != null) {
            o0Var.n();
        }
    }

    public final int n() {
        List<o0n0> list = this.m0;
        int i = 0;
        if (list == null) {
            return 0;
        }
        synchronized (list) {
            try {
                Iterator<o0n0> it = this.m0.iterator();
                while (it.hasNext()) {
                    o0n0 next = it.next();
                    if (next == null || !next.o()) {
                        it.remove();
                    } else {
                        i++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    /* renamed from: com.thinkup.core.common.om$2 */
    public class AnonymousClass2 implements nm.m {
        final /* synthetic */ String m;
        final /* synthetic */ mmm n;
        final /* synthetic */ com.thinkup.core.common.on.n0 o;
        final /* synthetic */ String o0;

        public AnonymousClass2(com.thinkup.core.common.on.n0 n0Var, String str, mmm mmmVar, String str2) {
            this.o = n0Var;
            this.m = str;
            this.n = mmmVar;
            this.o0 = str2;
        }

        @Override // com.thinkup.core.o0.nm.m
        public final void m() {
            com.thinkup.core.common.on.n0 n0Var = this.o;
            if (n0Var != null) {
                n0Var.mo(SystemClock.elapsedRealtime());
            }
        }

        @Override // com.thinkup.core.o0.nm.m
        public final void o() {
            com.thinkup.core.common.on.n0 n0Var = this.o;
            if (n0Var != null) {
                n0Var.m0(SystemClock.elapsedRealtime());
            }
        }

        @Override // com.thinkup.core.o0.nm.m
        public final void m(com.thinkup.core.o0.n0 n0Var) {
            if (n0Var.ommm()) {
                return;
            }
            om.this.m();
        }

        @Override // com.thinkup.core.o0.nm.m
        public final void o(com.thinkup.core.o0.n0 n0Var) {
            com.thinkup.core.common.on.n0 n0Var2;
            String unused = om.this.n0;
            if (n0Var != null) {
                n0Var.mo();
            }
            synchronized (om.this) {
                try {
                    mo0.o(this.o, n0Var);
                    if (!TextUtils.equals(String.valueOf(n0Var != null ? n0Var.o0oo() : 0), this.m)) {
                        AdError errorCode = ErrorCode.getErrorCode("3003", "", "Format corresponding to API: " + com.thinkup.core.common.ooo.o00.om(this.m) + ", Format corresponding to placement strategy: " + com.thinkup.core.common.ooo.o00.om(String.valueOf(n0Var.o0oo())));
                        om.this.o(this.n, errorCode);
                        this.o.m(false);
                        com.thinkup.core.common.oo0.oo.o(this.o, errorCode);
                        om.this.o0 = false;
                        return;
                    }
                    if (n0Var != null && (n0Var2 = this.o) != null) {
                        n0Var2.mm(SystemClock.elapsedRealtime());
                        if (n0Var.m0mn()) {
                            this.o.o(2);
                        } else {
                            this.o.o(1);
                        }
                    }
                    long j = 0;
                    long jM0mo = n0Var != null ? n0Var.m0mo() : 0L;
                    int iM0mm = n0Var != null ? n0Var.m0mm() : 0;
                    com.thinkup.core.common.on.om omVar = this.n.no;
                    if (omVar != null) {
                        if (n0Var == null || n0Var.m0mn()) {
                            j = jM0mo;
                        }
                        omVar.oo(j);
                        omVar.om(System.currentTimeMillis());
                        omVar.o(iM0mm);
                    }
                    om omVar2 = om.this;
                    om.o(omVar2, omVar2.o, omVar2.m, this.o0, n0Var, this.o, this.n);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.thinkup.core.o0.nm.m
        public final void o(AdError adError) {
            String str = mo.o0m.nm;
            String str2 = om.this.m;
            String strOm = com.thinkup.core.common.ooo.o00.om(this.m);
            String strPrintStackTrace = adError.printStackTrace();
            if (TUSDK.isNetworkLogDebug()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("action", mo.o0m.onn);
                    jSONObject.put("result", str);
                    jSONObject.put("placementId", str2);
                    jSONObject.put("adtype", strOm);
                    jSONObject.put("errorMsg", strPrintStackTrace);
                    on0.o("tpn_thinkup_network", jSONObject.toString(), TextUtils.equals(mo.o0m.nm, str));
                } catch (Throwable unused) {
                }
            }
            if (adError.getCode().equals(ErrorCode.statuError)) {
                adError = ErrorCode.getErrorCode("3001", adError.getPlatformCode(), adError.getPlatformMSG());
            }
            this.o.mom(5);
            om.this.o(true, this.o, adError, this.n);
        }
    }

    public final void m() {
        synchronized (this.m0) {
            this.m0.clear();
        }
    }

    public final String m0() {
        return this.oo;
    }

    public final void mm() {
        try {
            ooo.o().o(this.m, com.thinkup.core.common.ooo.o00.o(new Throwable().getStackTrace()));
        } catch (Throwable unused) {
        }
    }

    public final TUAdRequest mo() {
        return this.o0o;
    }

    public final void o0() {
        List<o0n0> list = this.m0;
        if (list != null) {
            synchronized (list) {
                try {
                    this.m0.size();
                    if (this.m0.size() > 0) {
                        this.m0.remove(0);
                    }
                    this.m0.size();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void om() {
        com.thinkup.core.o0.n0 n0VarM = com.thinkup.core.o0.nm.o(this.o).m(this.m);
        if (this.nm || n0VarM == null) {
            return;
        }
        this.nm = true;
        this.nn = System.currentTimeMillis();
    }

    public final boolean on() {
        on onVar;
        if (this.o0) {
            return true;
        }
        return (TextUtils.isEmpty(this.oo) || (onVar = this.n.get(this.oo)) == null || onVar.n()) ? false : true;
    }

    public final void oo() {
        this.nm = false;
        this.nn = 0L;
        this.o00 = false;
    }

    public final on m(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.n.get(str);
    }

    private void m(Context context, String str, String str2, com.thinkup.core.o0.n0 n0Var, com.thinkup.core.common.on.n0 n0Var2, mmm mmmVar) {
        boolean z;
        boolean z2;
        boolean z3;
        o0mm o0mmVar;
        mmm mmmVar2;
        boolean z4;
        boolean z5;
        List<o0mm> list;
        o00n o00nVar;
        omn omnVar;
        on onVar;
        boolean z6;
        omn omnVar2;
        n0Var.omn();
        String str3 = str;
        String str4 = str2;
        com.thinkup.core.common.oo0.oo.o("1", n0Var2, str4, str3, "", 0, n0Var.o0oo(), 0L);
        oo00 oo00Var = new oo00(mmmVar, n0Var);
        if (n0Var2 != null) {
            n0Var2.on(oo00Var.oo());
            n0Var2.m0(oo00Var.om());
        }
        try {
            try {
                try {
                    if (n0Var.on0m()) {
                        o(n0Var, n0Var2);
                        m(n0Var, n0Var2);
                        o00m o00mVarO = onn.o(n0Var, n0Var2);
                        com.thinkup.core.common.on.n0 n0VarN = o00mVarO.n();
                        if (o00mVarO.m() == 0) {
                            try {
                                n0VarN.mom(5);
                                if (o00mVarO.o().onm() == 1) {
                                    throw new com.thinkup.core.common.on.mn(ErrorCode.getErrorCode(ErrorCode.noAdsourceConfigInDebugerMode, "", ""), "No Adsource.");
                                }
                                throw new com.thinkup.core.common.on.mn(ErrorCode.getErrorCode(ErrorCode.noAdsourceConfig, "", ""), "No Adsource.");
                            } catch (Throwable th) {
                                th = th;
                                z = true;
                                o(z, n0Var2, th, mmmVar);
                                return;
                            }
                        }
                        if (o00mVarO.mo()) {
                            boolean zMn = o00mVarO.mn();
                            ArrayList arrayList = new ArrayList(1);
                            onn.m(o00mVarO, arrayList);
                            List<o0mm> listO0 = o00mVarO.o0();
                            if (listO0 != null && !listO0.isEmpty()) {
                                onn.o(n0Var, o00mVarO.n(), listO0);
                            }
                            List<o0mm> listO = onn.o(o00mVarO, o00mVarO.o0());
                            o.o().m(str3);
                            boolean z7 = arrayList.size() > 0;
                            boolean z8 = !z7 && (o00mVarO.oo() == null || o00mVarO.oo().size() == 0);
                            n0Var2.on(SystemClock.elapsedRealtime());
                            if (z8 && ((listO == null || listO.size() == 0) && ((o00mVarO.om() == null || o00mVarO.om().size() == 0) && ((o00mVarO.on() == null || o00mVarO.on().size() == 0) && (o00mVarO.m0() == null || o00mVarO.m0().size() == 0))))) {
                                AdError errorCode = ErrorCode.getErrorCode(ErrorCode.noAvailableAdsource, "", "");
                                n0Var2.mom(6);
                                o(true, n0Var2, errorCode, mmmVar);
                                this.o0 = false;
                                return;
                            }
                            com.thinkup.core.o.n.o();
                            com.thinkup.core.o.n.m(this.o, str3, n0Var);
                            Map<String, Object> mapM = ooo.o().m(this.m);
                            Map<String, o0nm> map = om0.o(this.o).o;
                            o0nm o0nmVarRemove = map != null ? map.remove(str3) : null;
                            o00n o00nVarO = oom.o(this.o).o(str3, str4);
                            omn omnVarO = o0.o().o(str3);
                            omn omnVar3 = new omn(str4);
                            boolean z9 = z8;
                            o0.o().o(this.m, omnVar3);
                            n0Var2.m(true);
                            n0Var2.on0(oo00Var.om());
                            on onVar2 = new on(mmmVar.o());
                            onVar2.m0 = mapM;
                            onVar2.mo = n0Var2;
                            onVar2.o(mmmVar);
                            onVar2.o(mmmVar.o0);
                            this.oo = str4;
                            this.no = n0Var2.oo0n();
                            List<o0mm> listO2 = com.thinkup.core.o0.ooo.o(n0Var, n0Var.n0n());
                            if (listO2.size() > 0) {
                                z3 = false;
                                o0mmVar = listO2.get(0);
                            } else {
                                z3 = false;
                                o0mmVar = null;
                            }
                            if (o0mmVar != null) {
                                for (o0mm o0mmVar2 : o00mVarO.oo()) {
                                    on onVar3 = onVar2;
                                    if (o0mmVar2.onn().equals(o0mmVar.onn())) {
                                        String str5 = str3;
                                        String str6 = str4;
                                        boolean z10 = z9;
                                        z4 = zMn;
                                        z5 = z10;
                                        o00nVar = o00nVarO;
                                        list = listO;
                                        omnVar = omnVar3;
                                        onVar = onVar3;
                                        z6 = false;
                                        omnVar2 = omnVarO;
                                        n.o oVarO = com.thinkup.core.common.o.n.o().o(context, str5, str6, o0mmVar2, n0Var, mapM, this.o0o);
                                        str3 = str5;
                                        str4 = str6;
                                        if (oVarO != null) {
                                            o0mm o0mmVarO0 = oVarO.o0();
                                            AdError adErrorO = onn.o(0, n0Var2, o0mmVarO0, (com.thinkup.core.common.on.om0) null);
                                            Objects.toString(adErrorO);
                                            if (adErrorO != null) {
                                                com.thinkup.core.common.o.n.o().o(str3, o0mmVarO0.onn());
                                            } else {
                                                onVar.mo0 = oVarO;
                                            }
                                            n0Var2.oo(SystemClock.elapsedRealtime());
                                        }
                                        boolean z11 = z4;
                                        z9 = z5;
                                        zMn = z11;
                                        listO = list;
                                        z3 = z6;
                                        onVar2 = onVar;
                                        omnVar3 = omnVar;
                                        omnVarO = omnVar2;
                                        o00nVarO = o00nVar;
                                    } else {
                                        boolean z12 = z9;
                                        z4 = zMn;
                                        z5 = z12;
                                        list = listO;
                                        o00nVar = o00nVarO;
                                        omnVar = omnVar3;
                                        onVar = onVar3;
                                        z6 = false;
                                        omnVar2 = omnVarO;
                                    }
                                    boolean z112 = z4;
                                    z9 = z5;
                                    zMn = z112;
                                    listO = list;
                                    z3 = z6;
                                    onVar2 = onVar;
                                    omnVar3 = omnVar;
                                    omnVarO = omnVar2;
                                    o00nVarO = o00nVar;
                                }
                            }
                            boolean z13 = z9;
                            boolean z14 = zMn;
                            boolean z15 = z3;
                            List<o0mm> list2 = listO;
                            o00n o00nVar2 = o00nVarO;
                            omn omnVar4 = omnVarO;
                            omn omnVar5 = omnVar3;
                            on onVar4 = onVar2;
                            com.thinkup.core.common.oo0.n.o(this.o).o(10, n0Var2);
                            Double[] dArr = new Double[1];
                            Boolean boolOnom = n0Var.onom();
                            if (o00mVarO.mm() || (boolOnom != null && boolOnom.booleanValue())) {
                                com.thinkup.core.common.on.o oVarO2 = o.o().o(context, str3);
                                if (oVarO2 != null) {
                                    dArr[z15 ? 1 : 0] = Double.valueOf(oVarO2.nm());
                                }
                            }
                            o00mVarO.mm();
                            com.thinkup.core.common.oom.mo moVar = new com.thinkup.core.common.oom.mo(list2);
                            com.thinkup.core.common.oom.m0 m0Var = new com.thinkup.core.common.oom.m0();
                            m0Var.o = str3;
                            m0Var.m = str4;
                            m0Var.n = oo00Var;
                            m0Var.o0 = list2;
                            m0Var.oo = o00mVarO.m0();
                            m0Var.mo = z13;
                            m0Var.mm = n0Var2.ooom();
                            m0Var.mn = o0nmVarRemove;
                            m0Var.no = o00nVar2;
                            m0Var.n0 = moVar;
                            m0Var.nn = omnVar4;
                            m0Var.nm = omnVar5;
                            m0Var.om = o00mVarO.om();
                            m0Var.on = o00mVarO.on();
                            Double d = dArr[z15 ? 1 : 0];
                            m0Var.m0 = d != null ? d.doubleValue() : AudioStats.AUDIO_AMPLITUDE_NONE;
                            m0Var.o00 = o00mVarO.oo();
                            onVar4.o(m0Var);
                            this.n.put(str4, onVar4);
                            com.thinkup.core.common.on.om omVar = mmmVar.no;
                            if (omVar != null) {
                                omVar.m0(System.currentTimeMillis());
                            }
                            com.thinkup.core.common.oo0.oo.o(mmmVar.no, n0Var2);
                            m0 m0Var2 = new m0(str3);
                            onVar4.o(m0Var2);
                            m0Var2.o(n0Var, z14);
                            m0Var2.o(this.mn);
                            m0Var2.o(onVar4);
                            this.o0 = z15;
                            if (z13) {
                                mmmVar2 = mmmVar;
                            } else {
                                mmmVar2 = mmmVar;
                                com.thinkup.core.common.ooo.m.m.o().m(new AnonymousClass4(context, mmmVar, str4, str3, n0Var, z7, o00mVarO.oo(), oo00Var, n0Var2, o0nmVarRemove, o00nVar2, omnVar4, moVar, boolOnom, dArr, z14, m0Var2, onVar4));
                            }
                            int i = mmmVar2.n;
                            if (i == 0 || i == 3) {
                                oon.o().o(n0Var, 15, mmmVar2, n0Var2);
                                return;
                            }
                            return;
                        }
                        n0VarN.mom(6);
                        AdError errorCode2 = ErrorCode.getErrorCode(ErrorCode.noAvailableAdsource, "", "");
                        throw new com.thinkup.core.common.on.mn(errorCode2, errorCode2.printStackTrace());
                    }
                    n0Var2.mom(5);
                    throw new com.thinkup.core.common.on.mn(ErrorCode.getErrorCode(ErrorCode.placementAdClose, "", ""), "Strategy is close.");
                } catch (com.thinkup.core.common.on.mn e) {
                    e = e;
                    z2 = true;
                    o(z2, n0Var2, e, mmmVar);
                }
            } catch (Throwable th2) {
                th = th2;
                z = true;
            }
        } catch (com.thinkup.core.common.on.mn e2) {
            e = e2;
            z2 = true;
        }
    }

    public final void o(com.thinkup.core.common.nn.n nVar) {
        this.mo = nVar;
    }

    private void o(com.thinkup.core.common.nn.o0 o0Var) {
        this.mm = o0Var;
    }

    private static void n(com.thinkup.core.o0.n0 n0Var, com.thinkup.core.common.on.n0 n0Var2) {
        if (n0Var.on0m()) {
            return;
        }
        n0Var2.mom(5);
        throw new com.thinkup.core.common.on.mn(ErrorCode.getErrorCode(ErrorCode.placementAdClose, "", ""), "Strategy is close.");
    }

    private List<com.thinkup.core.common.on.o> o0(Context context) {
        if (o(false, false, (ono) null)) {
            return null;
        }
        return o.o().o(context, this.m, false, false, true, (ono) null);
    }

    public final com.thinkup.core.common.nn.o0 o() {
        return this.mm;
    }

    public static om o(Context context, String str, String str2) {
        om omVarO = ooo.o().o(str, str2);
        if (omVarO != null) {
            return omVarO;
        }
        synchronized (om.class) {
            if (omVarO == null) {
                try {
                    omVarO = new om(context, str);
                    int iHashCode = str2.hashCode();
                    if (iHashCode != 49) {
                        if (iHashCode == 51 && str2.equals("3")) {
                            omVarO.mm = new com.thinkup.core.common.nn.o(str, str2);
                        }
                        ooo.o().o(str, str2, omVarO);
                    } else {
                        if (str2.equals("1")) {
                            omVarO.mm = new com.thinkup.core.common.nn.o(str, str2);
                        }
                        ooo.o().o(str, str2, omVarO);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return omVarO;
    }

    /* renamed from: com.thinkup.core.common.om$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ mmm m;
        final /* synthetic */ oo00 m0;
        final /* synthetic */ o0nm mm;
        final /* synthetic */ o00n mn;
        final /* synthetic */ com.thinkup.core.common.on.n0 mo;
        final /* synthetic */ String n;
        final /* synthetic */ omn n0;
        final /* synthetic */ Boolean nm;
        final /* synthetic */ Double[] nn;
        final /* synthetic */ com.thinkup.core.common.oom.mo no;
        final /* synthetic */ Context o;
        final /* synthetic */ String o0;
        final /* synthetic */ boolean o00;
        final /* synthetic */ on o0m;
        final /* synthetic */ m0 o0o;
        final /* synthetic */ boolean om;
        final /* synthetic */ List on;
        final /* synthetic */ com.thinkup.core.o0.n0 oo;

        public AnonymousClass4(Context context, mmm mmmVar, String str, String str2, com.thinkup.core.o0.n0 n0Var, boolean z, List list, oo00 oo00Var, com.thinkup.core.common.on.n0 n0Var2, o0nm o0nmVar, o00n o00nVar, omn omnVar, com.thinkup.core.common.oom.mo moVar, Boolean bool, Double[] dArr, boolean z2, m0 m0Var, on onVar) {
            this.o = context;
            this.m = mmmVar;
            this.n = str;
            this.o0 = str2;
            this.oo = n0Var;
            this.om = z;
            this.on = list;
            this.m0 = oo00Var;
            this.mo = n0Var2;
            this.mm = o0nmVar;
            this.mn = o00nVar;
            this.n0 = omnVar;
            this.no = moVar;
            this.nm = bool;
            this.nn = dArr;
            this.o00 = z2;
            this.o0o = m0Var;
            this.o0m = onVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Double d;
            try {
                o0om o0omVar = new o0om();
                o0omVar.m = this.o;
                o0omVar.n = this.m;
                o0omVar.o0 = this.n;
                o0omVar.oo = this.o0;
                o0omVar.om = this.oo.o0oo();
                o0omVar.on = this.oo.nom();
                o0omVar.m0 = this.oo.n00();
                o0omVar.mo = this.oo.onn();
                mo.o();
                o0omVar.n0 = mo.o(this.oo, this.om);
                mo.o();
                o0omVar.nn = mo.o(this.oo);
                mo.o();
                o0omVar.o00 = mo.m(this.oo);
                o0omVar.mm = this.on;
                o0omVar.nm = this.m0;
                o0omVar.o0n = this.mo;
                o0omVar.oom = this.mm;
                o0omVar.oon = this.mn;
                o0omVar.om0 = this.n0;
                o0omVar.o0o = ooo.o().m(om.this.m);
                o0omVar.no = this.om;
                mmm mmmVar = this.m;
                if (mmmVar.n == 8) {
                    o0omVar.oo0 = 7;
                }
                o0omVar.omo = this.no;
                o0omVar.omn = mmmVar.n0;
                o0omVar.on0 = o0.o().n(om.this.m);
                Boolean bool = this.nm;
                int iOnno = 0;
                if (bool != null && bool.booleanValue() && (d = this.nn[0]) != null) {
                    o0omVar.ono = d.doubleValue();
                }
                if (this.o00 && this.oo.onno() > 0) {
                    iOnno = this.oo.onno();
                }
                o0omVar.onm = iOnno;
                o0omVar.onn = this.oo.m0om();
                o0omVar.m00 = this.o0o;
                com.thinkup.core.m.m0 m0Var = new com.thinkup.core.m.m0(o0omVar);
                m0Var.o(TUSDK.isNetworkLogDebug());
                m0Var.o(new mm.o() { // from class: com.thinkup.core.common.om.4.1
                    public AnonymousClass1() {
                    }

                    @Override // com.thinkup.core.common.mm.o
                    public final void o(String str, List<o0mm> list, List<o0mm> list2, boolean z) {
                        boolean zO0 = AnonymousClass4.this.m0.o0();
                        ArrayList arrayList = null;
                        for (o0mm o0mmVar : list2) {
                            if (zO0 && (o0mmVar.oom() == 1 || o0mmVar.oom() == 3)) {
                                if (o0mmVar.no0() != 1) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList(4);
                                    }
                                    o0mmVar.m00(7);
                                    arrayList.add(o0mmVar);
                                }
                            }
                            if (!zO0 && o0mmVar.ooo() != 0) {
                                n nVarO = n.o();
                                nVarO.n.put(o0mmVar.onn(), Long.valueOf(System.currentTimeMillis()));
                            }
                        }
                        AnonymousClass4.this.o0m.o(list, list2, arrayList, list2);
                        if (z) {
                            AnonymousClass4.this.o0m.oo();
                        }
                    }

                    @Override // com.thinkup.core.common.mm.o
                    public final void o(String str) {
                        AnonymousClass4.this.o0m.o0();
                    }
                });
            } catch (Throwable th) {
                com.thinkup.core.common.oo0.oo.m("notifyBiddingFinish error", th.getMessage() + ", " + com.thinkup.core.common.ooo.o0o.o(th.getStackTrace()), com.thinkup.core.common.n.o0n.m().o0m());
                this.o0m.oo();
            }
        }

        /* renamed from: com.thinkup.core.common.om$4$1 */
        public class AnonymousClass1 implements mm.o {
            public AnonymousClass1() {
            }

            @Override // com.thinkup.core.common.mm.o
            public final void o(String str, List<o0mm> list, List<o0mm> list2, boolean z) {
                boolean zO0 = AnonymousClass4.this.m0.o0();
                ArrayList arrayList = null;
                for (o0mm o0mmVar : list2) {
                    if (zO0 && (o0mmVar.oom() == 1 || o0mmVar.oom() == 3)) {
                        if (o0mmVar.no0() != 1) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(4);
                            }
                            o0mmVar.m00(7);
                            arrayList.add(o0mmVar);
                        }
                    }
                    if (!zO0 && o0mmVar.ooo() != 0) {
                        n nVarO = n.o();
                        nVarO.n.put(o0mmVar.onn(), Long.valueOf(System.currentTimeMillis()));
                    }
                }
                AnonymousClass4.this.o0m.o(list, list2, arrayList, list2);
                if (z) {
                    AnonymousClass4.this.o0m.oo();
                }
            }

            @Override // com.thinkup.core.common.mm.o
            public final void o(String str) {
                AnonymousClass4.this.o0m.o0();
            }
        }
    }

    private List<com.thinkup.core.common.on.o> n(Context context) {
        return o.o().o(context, this.m, false, false, true, (ono) null);
    }

    public final void n(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.om.6
            final /* synthetic */ String o;

            public AnonymousClass6(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                on onVar = om.this.n.get(str);
                if (onVar != null) {
                    onVar.on();
                }
            }
        }, 2);
    }

    public static /* synthetic */ void n(om omVar) {
        com.thinkup.core.common.nn.o0 o0Var = omVar.mm;
        if (o0Var != null) {
            o0Var.o0();
        }
    }

    public final void o(o0n0 o0n0Var, com.thinkup.core.o0.n0 n0Var) {
        com.thinkup.core.o0.n0 n0VarO = com.thinkup.core.o0.nm.o(com.thinkup.core.common.n.o0n.m().on()).o(this.m);
        if (n0VarO != null) {
            if (n0Var == null) {
                return;
            }
            if (!TextUtils.equals(n0VarO.o00m(), n0Var.o00m()) && !n0VarO.ommm()) {
                return;
            }
        }
        synchronized (this.m0) {
            this.m0.add(o0n0Var);
        }
    }

    public final void o(String str) {
        this.n.remove(str);
    }

    public final void o(String str, double d, o0mm o0mmVar) {
        on onVar = this.n.get(str);
        if (onVar != null) {
            onVar.o(d, o0mmVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(android.content.Context r13, java.lang.String r14, java.lang.String r15, com.thinkup.core.common.on.mmm r16, com.thinkup.core.common.n.o r17) {
        /*
            r12 = this;
            r2 = r16
            com.thinkup.core.common.n.o0n r0 = com.thinkup.core.common.n.o0n.m()
            boolean r0 = r0.omm()
            r1 = 1
            if (r0 != 0) goto L13
            com.thinkup.core.common.n.o0n r0 = com.thinkup.core.common.n.o0n.m()
            r0.n = r1
        L13:
            long r3 = android.os.SystemClock.elapsedRealtime()
            if (r2 == 0) goto L23
            long r5 = r2.nm
            r7 = 0
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 == 0) goto L23
            r9 = r5
            goto L24
        L23:
            r9 = r3
        L24:
            com.thinkup.core.common.ooo r0 = com.thinkup.core.common.ooo.o()
            java.util.Map r7 = r0.m(r15)
            int[] r8 = new int[r1]
            r0 = 0
            r8[r0] = r0
            java.lang.String r1 = "ofm_tid_key"
            boolean r3 = r7.containsKey(r1)
            if (r3 == 0) goto L45
            java.lang.Object r1 = r7.get(r1)     // Catch: java.lang.Throwable -> L45
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L45
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L45
            r8[r0] = r1     // Catch: java.lang.Throwable -> L45
        L45:
            int r0 = r2.n
            if (r0 == 0) goto L4c
            r1 = 3
            if (r0 != r1) goto L6f
        L4c:
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            com.thinkup.core.common.ooo r1 = com.thinkup.core.common.ooo.o()
            r1.o(r15, r0)
            java.lang.String r1 = "4"
            boolean r1 = android.text.TextUtils.equals(r14, r1)
            if (r1 != 0) goto L6f
            com.thinkup.core.common.ooo r1 = com.thinkup.core.common.ooo.o()
            org.json.JSONObject r0 = com.thinkup.core.common.ooo.o00.o(r0)
            r1.o(r15, r0)
        L6f:
            com.thinkup.core.common.ooo.m.m r11 = com.thinkup.core.common.ooo.m.m.o()
            com.thinkup.core.common.om$1 r0 = new com.thinkup.core.common.om$1
            r1 = r12
            r6 = r13
            r4 = r14
            r3 = r15
            r5 = r17
            r0.<init>()
            r13 = 2
            r11.m(r0, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.om.o(android.content.Context, java.lang.String, java.lang.String, com.thinkup.core.common.on.mmm, com.thinkup.core.common.n.o):void");
    }

    private void o(Context context, String str, String str2, com.thinkup.core.o0.n0 n0Var, mmm mmmVar, com.thinkup.core.common.on.n0 n0Var2, String str3, String str4, int i, boolean z) {
        com.thinkup.core.o0.nm.o(context).o(n0Var, str, str2, this.m, mmmVar.on, new AnonymousClass2(n0Var2, str3, mmmVar, str4), i, z, mmmVar.m());
    }

    private void o(Context context, String str, String str2, com.thinkup.core.o0.n0 n0Var, com.thinkup.core.common.on.n0 n0Var2, mmm mmmVar) {
        if (n0Var2 != null) {
            n0Var2.om(SystemClock.elapsedRealtime());
        }
        com.thinkup.core.common.oom.m.m0 m0Var = new com.thinkup.core.common.oom.m.m0(context, str, n0Var, new AnonymousClass3(mmmVar, context, str, str2, n0Var, n0Var2));
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new com.thinkup.core.common.oom.m.oo());
        new com.thinkup.core.common.oom.m.on(arrayList, m0Var, 0).o(m0Var);
    }

    private static void o(o00m o00mVar) {
        com.thinkup.core.common.on.n0 n0VarN = o00mVar.n();
        if (o00mVar.m() == 0) {
            n0VarN.mom(5);
            if (o00mVar.o().onm() == 1) {
                throw new com.thinkup.core.common.on.mn(ErrorCode.getErrorCode(ErrorCode.noAdsourceConfigInDebugerMode, "", ""), "No Adsource.");
            }
            throw new com.thinkup.core.common.on.mn(ErrorCode.getErrorCode(ErrorCode.noAdsourceConfig, "", ""), "No Adsource.");
        }
        if (o00mVar.mo()) {
            return;
        }
        n0VarN.mom(6);
        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.noAvailableAdsource, "", "");
        throw new com.thinkup.core.common.on.mn(errorCode, errorCode.printStackTrace());
    }

    public static void o(com.thinkup.core.o0.n0 n0Var, com.thinkup.core.common.on.n0 n0Var2) {
        int iO = com.thinkup.core.o.o.o(com.thinkup.core.common.n.o0n.m().on()).o(n0Var, n0Var2.oomm());
        if (iO != -1) {
            String str = ErrorCode.outOfCapError;
            if (iO != 2) {
                switch (iO) {
                    case 7:
                        str = ErrorCode.outOfCapError_day_Global;
                        break;
                    case 8:
                        str = ErrorCode.outOfCapError_day_Format;
                        break;
                    case 9:
                        str = ErrorCode.outOfCapError_hour_Global;
                        break;
                    case 10:
                        str = ErrorCode.outOfCapError_hour_Format;
                        break;
                }
            }
            n0Var2.mom(1);
            throw new com.thinkup.core.common.on.mn(ErrorCode.getErrorCode(str, "", ""), "Capping.");
        }
    }

    public void o(boolean z, com.thinkup.core.common.on.n0 n0Var, Throwable th, mmm mmmVar) {
        AdError errorCode;
        if (th instanceof com.thinkup.core.common.on.mn) {
            errorCode = ((com.thinkup.core.common.on.mn) th).o;
        } else {
            errorCode = ErrorCode.getErrorCode(ErrorCode.exception, "", th.getMessage());
        }
        o(z, n0Var, errorCode, mmmVar);
    }

    public void o(boolean z, com.thinkup.core.common.on.n0 n0Var, AdError adError, mmm mmmVar) {
        this.o0 = false;
        n0Var.m(false);
        if (z) {
            com.thinkup.core.common.oo0.n.o(this.o).o(10, n0Var);
            com.thinkup.core.common.oo0.oo.o(n0Var, adError);
        }
        o(mmmVar, adError);
    }

    public final void o(com.thinkup.core.common.on.o oVar) {
        List<o0n0> list;
        if (oVar == null || (list = this.m0) == null) {
            return;
        }
        synchronized (list) {
            try {
                if (this.m0.size() > 0) {
                    this.m0.remove(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final TUAdStatusInfo o(Context context, Map<String, Object> map) {
        boolean zOn = on();
        ono onoVar = new ono();
        onoVar.o(map);
        onoVar.o(this.o0o);
        com.thinkup.core.common.on.o oVarM = m(context, true, false, onoVar);
        TUAdStatusInfo tUAdStatusInfo = new TUAdStatusInfo(zOn, oVarM != null, oVarM != null ? oVarM.o00() : null);
        if (this.mm != null && System.currentTimeMillis() - this.nn > 2000 && o(tUAdStatusInfo, 5) && (n() <= 0 || !tUAdStatusInfo.isReady())) {
            com.thinkup.core.common.nn.o0 o0Var = this.mm;
            o0Var.o(context, ((com.thinkup.core.common.nn.o) o0Var).o(), 5);
        }
        return tUAdStatusInfo;
    }

    public final List<TUAdInfo> o(Context context, ono onoVar) {
        List<com.thinkup.core.common.on.o> listO0 = o0(context);
        if (listO0 == null || listO0.size() <= 0) {
            return null;
        }
        return o(onoVar, listO0);
    }

    private static List<TUAdInfo> o(ono onoVar, List<com.thinkup.core.common.on.o> list) {
        com.thinkup.core.common.on.n0 detail;
        com.thinkup.core.common.on.n0 trackingInfo;
        ArrayList arrayList = new ArrayList(3);
        if (list != null && list.size() > 0) {
            Iterator<com.thinkup.core.common.on.o> it = list.iterator();
            com.thinkup.core.common.on.m mVarM = null;
            while (it.hasNext()) {
                com.thinkup.core.common.on.o next = it.next();
                if (onoVar != null) {
                    mVarM = onoVar.m();
                }
                BaseAd baseAdOm = next != null ? next.om() : null;
                TUBaseAdAdapter tUBaseAdAdapterOo = next != null ? next.oo() : null;
                if (baseAdOm != null) {
                    if (mVarM != null && (detail = baseAdOm.getDetail()) != null) {
                        detail.o(mVarM);
                    }
                    arrayList.add(com.thinkup.core.common.n.mn.o(baseAdOm, tUBaseAdAdapterOo, 4));
                } else if (tUBaseAdAdapterOo != null) {
                    if (mVarM != null && (trackingInfo = tUBaseAdAdapterOo.getTrackingInfo()) != null) {
                        trackingInfo.o(mVarM);
                    }
                    arrayList.add(com.thinkup.core.common.n.mn.o(tUBaseAdAdapterOo, 4));
                }
            }
        }
        return arrayList;
    }

    public final com.thinkup.core.common.on.o o(Context context, boolean z, boolean z2, ono onoVar) {
        if (o(z2, z, onoVar)) {
            return null;
        }
        return o.o().o(context, this.m, z, z2, onoVar);
    }

    private boolean o(boolean z, boolean z2, ono onoVar) {
        Map<String, Object> mapO = onoVar != null ? onoVar.o() : null;
        com.thinkup.core.common.on.m mVarM = onoVar != null ? onoVar.m() : null;
        com.thinkup.core.o0.n0 n0VarO = com.thinkup.core.o0.nm.o(com.thinkup.core.common.n.o0n.m().on()).o(this.m);
        String str = TextUtils.isEmpty(this.oo) ? "" : this.oo;
        if (n0VarO == null) {
            n0VarO = com.thinkup.core.o0.nm.o(this.o).o(this.m);
        }
        com.thinkup.core.o0.n0 n0Var = n0VarO;
        if (n0Var == null) {
            if (z) {
                com.thinkup.core.common.oo0.oo.o(str, this.m, n0Var, 4, "", mapO, onoVar);
            } else if (z2) {
                com.thinkup.core.common.oo0.oo.o(str, this.m, false, 4, n0Var, (com.thinkup.core.common.on.o) null, "", "", mapO, mVarM, onoVar);
            }
            return true;
        }
        com.thinkup.core.o.o0.o();
        int iO = com.thinkup.core.o.o0.o(this.m, n0Var);
        if (iO != -1) {
            if (z) {
                com.thinkup.core.common.oo0.oo.o(str, this.m, n0Var, iO, "", mapO, onoVar);
            } else if (z2) {
                com.thinkup.core.common.oo0.oo.o(str, this.m, false, iO, n0Var, (com.thinkup.core.common.on.o) null, "", "", mapO, mVarM, onoVar);
            }
            return true;
        }
        int iO2 = com.thinkup.core.o.o.o(this.o).o(n0Var, this.m);
        if (iO2 == -1) {
            return false;
        }
        if (z) {
            com.thinkup.core.common.oo0.oo.o(str, this.m, n0Var, iO2, "", mapO, onoVar);
        } else if (z2) {
            com.thinkup.core.common.oo0.oo.o(str, this.m, false, iO2, n0Var, (com.thinkup.core.common.on.o) null, "", "", mapO, mVarM, onoVar);
        }
        return true;
    }

    public static void m(com.thinkup.core.o0.n0 n0Var, com.thinkup.core.common.on.n0 n0Var2) {
        com.thinkup.core.o.o0.o();
        int iO = com.thinkup.core.o.o0.o(n0Var2.oomm(), n0Var);
        if (iO != -1) {
            n0Var2.mom(2);
            String str = ErrorCode.inPacingError;
            if (iO != 3) {
                if (iO == 11) {
                    str = ErrorCode.inPacingError_Global;
                } else if (iO == 12) {
                    str = ErrorCode.inPacingError_Format;
                }
            }
            throw new com.thinkup.core.common.on.mn(ErrorCode.getErrorCode(str, "", ""), "Pacing.");
        }
    }

    public final void m(Context context, String str, String str2, mmm mmmVar, com.thinkup.core.common.n.o oVar) {
        String str3;
        if (oon.o().m()) {
            com.thinkup.core.o0.n0 n0VarO = com.thinkup.core.o0.nm.o(context).o(this.m);
            if (n0VarO != null && oon.o().o(this.m)) {
                Log.w(com.thinkup.core.common.n.mo.o0n, "Forbidden placement");
                if (oVar != null) {
                    oVar.onAdLoadFail(ErrorCode.getErrorCode(ErrorCode.sharedPlacementIdError, "", ""));
                    return;
                }
                return;
            }
            if (oon.o().o(n0VarO)) {
                String strOoo = n0VarO.ooo();
                com.thinkup.core.common.on.m mVar = new com.thinkup.core.common.on.m();
                o(mVar, str2, n0VarO);
                mmmVar.mo = mVar;
                com.thinkup.core.common.n.o[] oVarArr = {oVar};
                if (n0VarO.omo() == 1) {
                    com.thinkup.core.common.on.o oVarM = m(context, strOoo, str, mmmVar);
                    if (oVarM != null) {
                        String strOomn = "";
                        str3 = strOoo;
                        String strO = com.thinkup.core.common.ooo.o00.o(context);
                        mmmVar.o = strO;
                        on0.o("Shared", "placementId:" + str2 + ";result_callback:success;");
                        com.thinkup.core.common.on.n0 n0VarMo = oVarM.mo();
                        if (n0VarMo != null) {
                            strOomn = n0VarMo.oomn();
                        }
                        com.thinkup.core.common.oo0.oo.o(str2, str3, n0VarMo, str, strO, n0VarO, true, "1", "2", strOomn);
                        com.thinkup.core.common.n.o oVar2 = oVarArr[0];
                        if (oVar2 != null) {
                            oVar2.onAdLoaded();
                        }
                        oVarArr[0] = null;
                    } else {
                        str3 = strOoo;
                        oon.o().m(str3, mmmVar.m());
                    }
                    o(context, str, str2, mmmVar, new AnonymousClass7(oVarArr, str2, str3, str, mmmVar, n0VarO));
                    return;
                }
                o(context, str, str2, mmmVar, new AnonymousClass8(str2, strOoo, str, mmmVar, n0VarO, oVarArr, context));
                return;
            }
        }
        o(context, str, str2, mmmVar, oVar);
    }

    private void o(String str, com.thinkup.core.common.n.o oVar) {
        com.thinkup.core.common.nn.n nVar = this.mo;
        if (nVar != null) {
            nVar.o(str, oVar);
        }
    }

    public final void o(mmm mmmVar, AdError adError) {
        nm nmVar = this.on;
        if (nmVar != null) {
            nmVar.o(1, mmmVar, (oo00) null, adError);
        }
    }

    public final boolean o(TUAdStatusInfo tUAdStatusInfo, int i) {
        com.thinkup.core.o0.n0 n0VarO = com.thinkup.core.o0.nm.o(com.thinkup.core.common.n.o0n.m().on()).o(this.m);
        if ((n0VarO != null && n() >= n0VarO.o0o() && tUAdStatusInfo != null && tUAdStatusInfo.isReady()) || TUAdxSetting.getInstance().isAdxNetworkMode(this.m)) {
            return false;
        }
        if (i == 6 || i == 18) {
            int iOn = n0VarO.on();
            if (iOn != -1) {
                if (iOn == 1) {
                    return false;
                }
                if (i == 6 && iOn == 2) {
                    return true;
                }
                return i == 18 && iOn == 3;
            }
            if (i == 18) {
                return false;
            }
        }
        if (!nm()) {
            return n0VarO != null && n0VarO.o00n() == 1;
        }
        if (o(i, n0VarO != null ? n0VarO.m00o() : null)) {
            return true;
        }
        return n0VarO != null && n0VarO.o00n() == 1 && (i == 5 || i == 6 || i == 7);
    }

    private boolean o(int i, List<String> list) {
        com.thinkup.core.common.nn.o0 o0Var = this.mm;
        if (o0Var != null) {
            return o0Var.o(i, list);
        }
        return true;
    }

    public final void o(AdError adError) {
        com.thinkup.core.common.nn.o0 o0Var = this.mm;
        if (o0Var != null) {
            o0Var.o(adError, this.om, o((TUAdStatusInfo) null, 4));
        }
    }

    private static String o(com.thinkup.core.common.on.oom oomVar) {
        return oomVar.m + oomVar.n + oomVar.om + System.currentTimeMillis();
    }

    public static String o(String str, String str2, String str3) {
        return str + str2 + str3 + System.currentTimeMillis();
    }

    public final List<TUAdInfo> o(Context context) {
        List<com.thinkup.core.common.on.o> listO0 = null;
        if (oon.o().m()) {
            com.thinkup.core.o0.n0 n0VarO = com.thinkup.core.o0.nm.o(context).o(this.m);
            if (n0VarO != null && oon.o().o(this.m)) {
                Log.w(com.thinkup.core.common.n.mo.o0n, "Forbidden placement");
                return null;
            }
            if (oon.o().o(n0VarO)) {
                String strOoo = n0VarO.ooo();
                oon.o();
                om omVarO = oon.o(strOoo, String.valueOf(n0VarO.o0oo()));
                ono onoVar = new ono();
                com.thinkup.core.common.on.m mVar = new com.thinkup.core.common.on.m();
                if (omVarO != null) {
                    o(mVar, this.m, n0VarO);
                    onoVar.o(mVar);
                    onoVar.o(omVarO.o0o);
                    listO0 = omVarO.o0(context);
                }
                List<com.thinkup.core.common.on.o> listO02 = o0(context);
                if (listO0 == null) {
                    return o(onoVar, listO02);
                }
                if (listO02 != null && listO02.size() != 0) {
                    listO02.addAll(listO0);
                    Collections.sort(listO02, new AnonymousClass9());
                    return o(onoVar, listO02);
                }
                return o(onoVar, listO0);
            }
        }
        return o(context, (ono) null);
    }

    public final com.thinkup.core.common.on.o m(Context context, boolean z, boolean z2, ono onoVar) {
        if (oon.o().m()) {
            com.thinkup.core.o0.n0 n0VarO = com.thinkup.core.o0.nm.o(context).o(this.m);
            if (n0VarO != null && oon.o().o(this.m)) {
                Log.w(com.thinkup.core.common.n.mo.o0n, "Forbidden placement");
                return null;
            }
            if (n0VarO != null && oon.o().o(n0VarO)) {
                return o(context, z, z2, onoVar, this, n0VarO);
            }
        }
        return o(context, z, z2, onoVar);
    }

    public final List<com.thinkup.core.common.on.o> m(Context context) {
        com.thinkup.core.o0.n0 n0VarO;
        List<com.thinkup.core.common.on.o> listN;
        try {
            List<com.thinkup.core.common.on.o> listN2 = n(context);
            ArrayList arrayList = new ArrayList();
            if (listN2 != null) {
                listN2.size();
                arrayList.addAll(listN2);
            }
            if (oon.o().m() && (n0VarO = com.thinkup.core.o0.nm.o(context).o(this.m)) != null && oon.o().o(n0VarO)) {
                String strOoo = n0VarO.ooo();
                int iO0oo = n0VarO.o0oo();
                oon.o();
                om omVarO = oon.o(strOoo, String.valueOf(iO0oo));
                if (omVarO != null && (listN = omVarO.n(context)) != null && !listN.isEmpty()) {
                    listN.size();
                    arrayList.addAll(listN);
                }
            }
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void o(Context context, String str, String str2, mmm mmmVar, com.thinkup.core.common.n.o oVar, om omVar, com.thinkup.core.o0.n0 n0Var) {
        String strOomn;
        String strOoo = n0Var.ooo();
        com.thinkup.core.common.on.m mVar = new com.thinkup.core.common.on.m();
        o(mVar, str2, n0Var);
        mmmVar.mo = mVar;
        com.thinkup.core.common.n.o[] oVarArr = {oVar};
        if (n0Var.omo() == 1) {
            com.thinkup.core.common.on.o oVarM = m(context, strOoo, str, mmmVar);
            if (oVarM != null) {
                String strO = com.thinkup.core.common.ooo.o00.o(context);
                mmmVar.o = strO;
                on0.o("Shared", "placementId:" + str2 + ";result_callback:success;");
                com.thinkup.core.common.on.n0 n0VarMo = oVarM.mo();
                if (n0VarMo != null) {
                    strOomn = n0VarMo.oomn();
                } else {
                    strOomn = "";
                }
                com.thinkup.core.common.oo0.oo.o(str2, strOoo, n0VarMo, str, strO, n0Var, true, "1", "2", strOomn);
                com.thinkup.core.common.n.o oVar2 = oVarArr[0];
                if (oVar2 != null) {
                    oVar2.onAdLoaded();
                }
                oVarArr[0] = null;
            } else {
                oon.o().m(strOoo, mmmVar.m());
            }
            omVar.o(context, str, str2, mmmVar, new AnonymousClass7(oVarArr, str2, strOoo, str, mmmVar, n0Var));
            return;
        }
        omVar.o(context, str, str2, mmmVar, new AnonymousClass8(str2, strOoo, str, mmmVar, n0Var, oVarArr, context));
    }

    public static com.thinkup.core.common.on.o m(Context context, String str, String str2, mmm mmmVar) {
        oon.o();
        om omVarO = oon.o(str, str2);
        if (omVarO == null) {
            return null;
        }
        ono onoVar = new ono();
        onoVar.o(mmmVar.on);
        onoVar.o(mmmVar.mo);
        onoVar.o(mmmVar.m());
        return omVarO.o(context, true, false, onoVar);
    }

    public static /* synthetic */ void m(om omVar, Context context, String str, String str2, com.thinkup.core.o0.n0 n0Var, com.thinkup.core.common.on.n0 n0Var2, mmm mmmVar) {
        boolean z;
        boolean z2;
        boolean z3;
        o0mm o0mmVar;
        mmm mmmVar2;
        boolean z4;
        boolean z5;
        List<o0mm> list;
        o00n o00nVar;
        omn omnVar;
        on onVar;
        boolean z6;
        omn omnVar2;
        n0Var.omn();
        String str3 = str;
        String str4 = str2;
        com.thinkup.core.common.oo0.oo.o("1", n0Var2, str4, str3, "", 0, n0Var.o0oo(), 0L);
        oo00 oo00Var = new oo00(mmmVar, n0Var);
        if (n0Var2 != null) {
            n0Var2.on(oo00Var.oo());
            n0Var2.m0(oo00Var.om());
        }
        try {
            try {
                try {
                    if (n0Var.on0m()) {
                        o(n0Var, n0Var2);
                        m(n0Var, n0Var2);
                        o00m o00mVarO = onn.o(n0Var, n0Var2);
                        com.thinkup.core.common.on.n0 n0VarN = o00mVarO.n();
                        if (o00mVarO.m() == 0) {
                            try {
                                n0VarN.mom(5);
                                if (o00mVarO.o().onm() == 1) {
                                    throw new com.thinkup.core.common.on.mn(ErrorCode.getErrorCode(ErrorCode.noAdsourceConfigInDebugerMode, "", ""), "No Adsource.");
                                }
                                throw new com.thinkup.core.common.on.mn(ErrorCode.getErrorCode(ErrorCode.noAdsourceConfig, "", ""), "No Adsource.");
                            } catch (Throwable th) {
                                th = th;
                                z = true;
                                omVar.o(z, n0Var2, th, mmmVar);
                                return;
                            }
                        }
                        if (o00mVarO.mo()) {
                            boolean zMn = o00mVarO.mn();
                            ArrayList arrayList = new ArrayList(1);
                            onn.m(o00mVarO, arrayList);
                            List<o0mm> listO0 = o00mVarO.o0();
                            if (listO0 != null && !listO0.isEmpty()) {
                                onn.o(n0Var, o00mVarO.n(), listO0);
                            }
                            List<o0mm> listO = onn.o(o00mVarO, o00mVarO.o0());
                            o.o().m(str3);
                            boolean z7 = arrayList.size() > 0;
                            boolean z8 = !z7 && (o00mVarO.oo() == null || o00mVarO.oo().size() == 0);
                            n0Var2.on(SystemClock.elapsedRealtime());
                            if (z8 && ((listO == null || listO.size() == 0) && ((o00mVarO.om() == null || o00mVarO.om().size() == 0) && ((o00mVarO.on() == null || o00mVarO.on().size() == 0) && (o00mVarO.m0() == null || o00mVarO.m0().size() == 0))))) {
                                AdError errorCode = ErrorCode.getErrorCode(ErrorCode.noAvailableAdsource, "", "");
                                n0Var2.mom(6);
                                omVar.o(true, n0Var2, errorCode, mmmVar);
                                omVar.o0 = false;
                                return;
                            }
                            com.thinkup.core.o.n.o();
                            com.thinkup.core.o.n.m(omVar.o, str3, n0Var);
                            Map<String, Object> mapM = ooo.o().m(omVar.m);
                            Map<String, o0nm> map = om0.o(omVar.o).o;
                            o0nm o0nmVarRemove = map != null ? map.remove(str3) : null;
                            o00n o00nVarO = oom.o(omVar.o).o(str3, str4);
                            omn omnVarO = o0.o().o(str3);
                            omn omnVar3 = new omn(str4);
                            boolean z9 = z8;
                            o0.o().o(omVar.m, omnVar3);
                            n0Var2.m(true);
                            n0Var2.on0(oo00Var.om());
                            on onVar2 = new on(mmmVar.o());
                            onVar2.m0 = mapM;
                            onVar2.mo = n0Var2;
                            onVar2.o(mmmVar);
                            onVar2.o(mmmVar.o0);
                            omVar.oo = str4;
                            omVar.no = n0Var2.oo0n();
                            List<o0mm> listO2 = com.thinkup.core.o0.ooo.o(n0Var, n0Var.n0n());
                            if (listO2.size() > 0) {
                                z3 = false;
                                o0mmVar = listO2.get(0);
                            } else {
                                z3 = false;
                                o0mmVar = null;
                            }
                            if (o0mmVar != null) {
                                for (o0mm o0mmVar2 : o00mVarO.oo()) {
                                    on onVar3 = onVar2;
                                    if (o0mmVar2.onn().equals(o0mmVar.onn())) {
                                        String str5 = str3;
                                        String str6 = str4;
                                        boolean z10 = z9;
                                        z4 = zMn;
                                        z5 = z10;
                                        o00nVar = o00nVarO;
                                        list = listO;
                                        omnVar = omnVar3;
                                        onVar = onVar3;
                                        z6 = false;
                                        omnVar2 = omnVarO;
                                        n.o oVarO = com.thinkup.core.common.o.n.o().o(context, str5, str6, o0mmVar2, n0Var, mapM, omVar.o0o);
                                        str3 = str5;
                                        str4 = str6;
                                        if (oVarO != null) {
                                            o0mm o0mmVarO0 = oVarO.o0();
                                            AdError adErrorO = onn.o(0, n0Var2, o0mmVarO0, (com.thinkup.core.common.on.om0) null);
                                            Objects.toString(adErrorO);
                                            if (adErrorO != null) {
                                                com.thinkup.core.common.o.n.o().o(str3, o0mmVarO0.onn());
                                            } else {
                                                onVar.mo0 = oVarO;
                                            }
                                            n0Var2.oo(SystemClock.elapsedRealtime());
                                        }
                                        boolean z11 = z4;
                                        z9 = z5;
                                        zMn = z11;
                                        listO = list;
                                        z3 = z6;
                                        onVar2 = onVar;
                                        omnVar3 = omnVar;
                                        omnVarO = omnVar2;
                                        o00nVarO = o00nVar;
                                    } else {
                                        boolean z12 = z9;
                                        z4 = zMn;
                                        z5 = z12;
                                        list = listO;
                                        o00nVar = o00nVarO;
                                        omnVar = omnVar3;
                                        onVar = onVar3;
                                        z6 = false;
                                        omnVar2 = omnVarO;
                                    }
                                    boolean z112 = z4;
                                    z9 = z5;
                                    zMn = z112;
                                    listO = list;
                                    z3 = z6;
                                    onVar2 = onVar;
                                    omnVar3 = omnVar;
                                    omnVarO = omnVar2;
                                    o00nVarO = o00nVar;
                                }
                            }
                            boolean z13 = z9;
                            boolean z14 = zMn;
                            boolean z15 = z3;
                            List<o0mm> list2 = listO;
                            o00n o00nVar2 = o00nVarO;
                            omn omnVar4 = omnVarO;
                            omn omnVar5 = omnVar3;
                            on onVar4 = onVar2;
                            com.thinkup.core.common.oo0.n.o(omVar.o).o(10, n0Var2);
                            Double[] dArr = new Double[1];
                            Boolean boolOnom = n0Var.onom();
                            if (o00mVarO.mm() || (boolOnom != null && boolOnom.booleanValue())) {
                                com.thinkup.core.common.on.o oVarO2 = o.o().o(context, str3);
                                if (oVarO2 != null) {
                                    dArr[z15 ? 1 : 0] = Double.valueOf(oVarO2.nm());
                                }
                            }
                            o00mVarO.mm();
                            com.thinkup.core.common.oom.mo moVar = new com.thinkup.core.common.oom.mo(list2);
                            com.thinkup.core.common.oom.m0 m0Var = new com.thinkup.core.common.oom.m0();
                            m0Var.o = str3;
                            m0Var.m = str4;
                            m0Var.n = oo00Var;
                            m0Var.o0 = list2;
                            m0Var.oo = o00mVarO.m0();
                            m0Var.mo = z13;
                            m0Var.mm = n0Var2.ooom();
                            m0Var.mn = o0nmVarRemove;
                            m0Var.no = o00nVar2;
                            m0Var.n0 = moVar;
                            m0Var.nn = omnVar4;
                            m0Var.nm = omnVar5;
                            m0Var.om = o00mVarO.om();
                            m0Var.on = o00mVarO.on();
                            Double d = dArr[z15 ? 1 : 0];
                            m0Var.m0 = d != null ? d.doubleValue() : AudioStats.AUDIO_AMPLITUDE_NONE;
                            m0Var.o00 = o00mVarO.oo();
                            onVar4.o(m0Var);
                            omVar.n.put(str4, onVar4);
                            com.thinkup.core.common.on.om omVar2 = mmmVar.no;
                            if (omVar2 != null) {
                                omVar2.m0(System.currentTimeMillis());
                            }
                            com.thinkup.core.common.oo0.oo.o(mmmVar.no, n0Var2);
                            m0 m0Var2 = new m0(str3);
                            onVar4.o(m0Var2);
                            m0Var2.o(n0Var, z14);
                            m0Var2.o(omVar.mn);
                            m0Var2.o(onVar4);
                            omVar.o0 = z15;
                            if (z13) {
                                mmmVar2 = mmmVar;
                            } else {
                                mmmVar2 = mmmVar;
                                com.thinkup.core.common.ooo.m.m.o().m(omVar.new AnonymousClass4(context, mmmVar, str4, str3, n0Var, z7, o00mVarO.oo(), oo00Var, n0Var2, o0nmVarRemove, o00nVar2, omnVar4, moVar, boolOnom, dArr, z14, m0Var2, onVar4));
                            }
                            int i = mmmVar2.n;
                            if (i == 0 || i == 3) {
                                oon.o().o(n0Var, 15, mmmVar2, n0Var2);
                                return;
                            }
                            return;
                        }
                        n0VarN.mom(6);
                        AdError errorCode2 = ErrorCode.getErrorCode(ErrorCode.noAvailableAdsource, "", "");
                        throw new com.thinkup.core.common.on.mn(errorCode2, errorCode2.printStackTrace());
                    }
                    n0Var2.mom(5);
                    throw new com.thinkup.core.common.on.mn(ErrorCode.getErrorCode(ErrorCode.placementAdClose, "", ""), "Strategy is close.");
                } catch (com.thinkup.core.common.on.mn e) {
                    e = e;
                    z2 = true;
                    omVar.o(z2, n0Var2, e, mmmVar);
                }
            } catch (Throwable th2) {
                th = th2;
                z = true;
            }
        } catch (com.thinkup.core.common.on.mn e2) {
            e = e2;
            z2 = true;
        }
    }

    private com.thinkup.core.common.on.o o(Context context, boolean z, boolean z2, ono onoVar, om omVar, com.thinkup.core.o0.n0 n0Var) {
        com.thinkup.core.common.on.o oVarO;
        boolean z3;
        String strOomn;
        String strValueOf;
        com.thinkup.core.common.on.n0 n0VarMo;
        boolean z4;
        String str;
        boolean z5;
        com.thinkup.core.common.on.o oVar;
        String str2;
        com.thinkup.core.common.on.n0 n0Var2;
        String strOoo = n0Var.ooo();
        int iO0oo = n0Var.o0oo();
        oon.o();
        om omVarO = oon.o(strOoo, String.valueOf(iO0oo));
        if (omVarO != null) {
            com.thinkup.core.common.on.m mVar = new com.thinkup.core.common.on.m();
            o(mVar, this.m, n0Var);
            if (onoVar != null) {
                onoVar.o(mVar);
                onoVar.o(omVarO.o0o);
            }
            oVarO = omVarO.o(context, z, z2, onoVar);
            if (oVarO != null) {
                mo0.o(this.m, n0Var, oVarO.mo());
            }
        } else {
            oVarO = null;
        }
        com.thinkup.core.common.on.o oVarO2 = omVar.o(context, z, z2, onoVar);
        String strOomn2 = "";
        if (oVarO2 == null) {
            z3 = false;
            strOomn = "";
            strValueOf = strOomn;
            n0VarMo = null;
        } else {
            n0VarMo = oVarO2.mo();
            if (n0VarMo == null) {
                strOomn = "";
                strValueOf = strOomn;
                n0VarMo = null;
            } else {
                strOomn = n0VarMo.oomn();
                strValueOf = String.valueOf(n0VarMo.mnn());
            }
            z3 = true;
        }
        if (oVarO != null) {
            com.thinkup.core.common.on.n0 n0VarMo2 = oVarO.mo();
            if (n0VarMo2 != null) {
                strOomn2 = n0VarMo2.oomn();
            }
            z4 = false;
            str = strOoo;
            z5 = true;
        } else {
            oon.o().m(strOoo, omVar.o0o);
            oon.o().o(n0Var, 17, omVar.o0m, n0VarMo);
            z4 = false;
            str = strOoo;
            z5 = false;
        }
        if (oVarO != null) {
            if (oVarO2 != null) {
                if (com.thinkup.core.common.ooo.n0.o(oVarO.nn(), oVarO2.nn()) < 0) {
                    oVarO.nm();
                    oVarO2.nm();
                } else {
                    oVarO.nm();
                    oVarO2.nm();
                    oVar = oVarO2;
                }
            }
            oVar = oVarO;
        } else {
            oVar = oVarO2;
        }
        String str3 = this.m;
        com.thinkup.core.common.on.n0 n0VarMo3 = oVar != null ? oVar.mo() : null;
        if (z3 || z5) {
            com.thinkup.core.common.on.n0 n0Var3 = n0VarMo3;
            str2 = strOomn2;
            n0Var2 = n0Var3;
            z4 = true;
        } else {
            com.thinkup.core.common.on.n0 n0Var4 = n0VarMo3;
            str2 = strOomn2;
            n0Var2 = n0Var4;
        }
        com.thinkup.core.common.oo0.oo.o(str3, str, n0Var, n0Var2, z4, z3, z5, strOomn, str2, strValueOf);
        return oVar;
    }

    private List<TUAdInfo> o(Context context, om omVar, com.thinkup.core.o0.n0 n0Var) {
        List<com.thinkup.core.common.on.o> listO0;
        String strOoo = n0Var.ooo();
        oon.o();
        om omVarO = oon.o(strOoo, String.valueOf(n0Var.o0oo()));
        ono onoVar = new ono();
        com.thinkup.core.common.on.m mVar = new com.thinkup.core.common.on.m();
        if (omVarO != null) {
            o(mVar, this.m, n0Var);
            onoVar.o(mVar);
            onoVar.o(omVarO.o0o);
            listO0 = omVarO.o0(context);
        } else {
            listO0 = null;
        }
        List<com.thinkup.core.common.on.o> listO02 = omVar.o0(context);
        if (listO0 == null) {
            return o(onoVar, listO02);
        }
        if (listO02 != null && listO02.size() != 0) {
            listO02.addAll(listO0);
            Collections.sort(listO02, new AnonymousClass9());
            return o(onoVar, listO02);
        }
        return o(onoVar, listO0);
    }

    private static void o(com.thinkup.core.common.on.m mVar, String str, com.thinkup.core.o0.n0 n0Var) {
        mVar.o(str, n0Var.o0no(), n0Var.nno());
    }

    private com.thinkup.core.o0.n0 o(boolean z, Map<String, Object> map) {
        if (!z && map != null) {
            Object obj = map.get(CoreDebuggerManager.o);
            if (obj instanceof com.thinkup.core.o0.n0) {
                return (com.thinkup.core.o0.n0) obj;
            }
        }
        return null;
    }

    public static /* synthetic */ boolean o(om omVar) {
        return !TextUtils.isEmpty(omVar.oo);
    }

    public static /* synthetic */ com.thinkup.core.o0.n0 o(om omVar, boolean z, Map map) {
        if (z || map == null) {
            return null;
        }
        Object obj = map.get(CoreDebuggerManager.o);
        String str = omVar.n0;
        if (obj instanceof com.thinkup.core.o0.n0) {
            return (com.thinkup.core.o0.n0) obj;
        }
        return null;
    }

    public static /* synthetic */ void o(om omVar, Context context, String str, String str2, com.thinkup.core.o0.n0 n0Var, mmm mmmVar, com.thinkup.core.common.on.n0 n0Var2, String str3, String str4, int i, boolean z) {
        com.thinkup.core.o0.nm.o(context).o(n0Var, str, str2, omVar.m, mmmVar.on, omVar.new AnonymousClass2(n0Var2, str3, mmmVar, str4), i, z, mmmVar.m());
    }

    public static /* synthetic */ void o(om omVar, Context context, String str, String str2, com.thinkup.core.o0.n0 n0Var, com.thinkup.core.common.on.n0 n0Var2, mmm mmmVar) {
        if (n0Var2 != null) {
            n0Var2.om(SystemClock.elapsedRealtime());
        }
        com.thinkup.core.common.oom.m.m0 m0Var = new com.thinkup.core.common.oom.m.m0(context, str, n0Var, omVar.new AnonymousClass3(mmmVar, context, str, str2, n0Var, n0Var2));
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new com.thinkup.core.common.oom.m.oo());
        new com.thinkup.core.common.oom.m.on(arrayList, m0Var, 0).o(m0Var);
    }
}
