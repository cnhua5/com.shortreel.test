package com.thinkup.core.common.oo0;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdMixBidInfo;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.basead.adx.api.TUAdxSetting;
import com.thinkup.core.common.on.m0o;
import com.thinkup.core.common.on.mnn;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.common.on.nmm;
import com.thinkup.core.common.on.nmn;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.noo;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0n;
import com.thinkup.core.common.on.o0om;
import com.thinkup.core.common.on.ono;
import com.thinkup.core.common.on.oo00;
import com.thinkup.core.common.on.oo0m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.m0n;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.m.o0.n;
import com.thinkup.core.mg.api.MgAdInfo;
import com.thinkup.core.mg.api.MgComparedResult;
import com.thinkup.core.mg.api.MgPreLoadAdRequest;
import com.thinkup.core.o0.n0;
import com.thinkup.core.o0.nm;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class oo {
    public static final int m = 2;
    public static final int m0 = 11;
    public static final int mm = 4;
    public static final int mn = 5;
    public static final int mo = 12;
    public static final int n = 7;
    public static final int n0 = 5;
    public static final int nm = 1;
    public static final int nn = 1;
    public static final int no = 0;
    public static final int o = 1;
    public static final int o0 = 8;
    public static final int o00 = 2;
    public static final int o0m = 1;
    public static final int o0n = 2;
    public static final int o0o = 3;
    public static final int om = 10;
    private static final String om0 = "oo";
    private static String omo = "";
    public static final int on = 3;
    public static final int oo = 9;
    public static final int oo0 = 3;
    public static final int oom = 5;
    public static final int oon = 0;
    public static final int ooo = 4;

    /* renamed from: com.thinkup.core.common.oo0.oo$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ n0 m;
        final /* synthetic */ String m0;
        final /* synthetic */ long mm;
        final /* synthetic */ Map mn;
        final /* synthetic */ String mo;
        final /* synthetic */ String n;
        final /* synthetic */ com.thinkup.core.common.on.m n0;
        final /* synthetic */ String o0;
        final /* synthetic */ boolean om;
        final /* synthetic */ int on;
        final /* synthetic */ ono oo;

        public AnonymousClass1(n0 n0Var, String str, String str2, ono onoVar, boolean z, int i, String str3, String str4, long j, Map map, com.thinkup.core.common.on.m mVar) {
            n0Var = n0Var;
            str = str;
            str = str2;
            onoVar = onoVar;
            z = z;
            i = i;
            str = str3;
            str = str4;
            j = j;
            map = map;
            mVar = mVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            JSONObject jSONObjectO;
            try {
                com.thinkup.core.common.on.o oVar = oVar;
                com.thinkup.core.common.on.n0 n0VarMo = oVar != null ? oVar.mo() : null;
                n0 n0Var = n0Var;
                o0n o0nVar = new o0n(n0Var != null ? String.valueOf(n0Var.o0oo()) : "", n0VarMo != null ? String.valueOf(n0VarMo.n0n()) : "");
                o0nVar.n = "1004632";
                o0nVar.o0 = str;
                o0nVar.oo = str;
                o0nVar.o(n0VarMo);
                if (n0VarMo == null) {
                    o0nVar.o(onoVar);
                }
                if (TextUtils.isEmpty(o0nVar.m0)) {
                    n0 n0Var2 = n0Var;
                    if (n0Var2 != null) {
                        o0nVar.m0 = String.valueOf(n0Var2.o0no());
                    } else {
                        o0nVar.m0 = "0";
                    }
                }
                o0nVar.o00 = z ? "1" : "0";
                o0nVar.o0o = String.valueOf(i);
                o0nVar.o0m = n0VarMo != null ? String.valueOf(n0VarMo.mmm()) : PerfUtils.NATIVE_SECURITY_SESSION_ID;
                o0nVar.o0n = n0VarMo != null ? n0VarMo.mon() : "";
                o0nVar.oo0 = n0VarMo != null ? String.valueOf(n0VarMo.n0n()) : "";
                o0nVar.ooo = n0VarMo != null ? n0VarMo.om0 : "";
                o0nVar.oom = str;
                o0nVar.oon = n0VarMo != null ? n0VarMo.oomn() : str;
                if (n0VarMo == null || TextUtils.equals(str, n0VarMo.oomn())) {
                    o0nVar.om0 = "0";
                } else {
                    o0nVar.om0 = "1";
                }
                if (n0VarMo != null) {
                    o0nVar.omo = n0VarMo.oo0 == 3 ? "1" : "0";
                } else {
                    o0nVar.omo = "0";
                }
                o0nVar.omm = str;
                com.thinkup.core.common.on.o oVar2 = oVar;
                if (oVar2 != null && oVar2.n0() == "3") {
                    o0nVar.on0 = "1";
                }
                long j = j;
                if (j > 0) {
                    o0nVar.omn = String.valueOf(j);
                }
                n0 n0Var3 = n0Var;
                o0nVar.mn = n0Var3 != null ? n0Var3.o00m() : "";
                n0 n0Var4 = n0Var;
                o0nVar.mn0 = n0Var4 != null ? String.valueOf(n0Var4.o0oo()) : "";
                if (n0VarMo != null) {
                    o0nVar.mnm = n0VarMo.oo0n();
                } else {
                    n0 n0Var5 = n0Var;
                    if (n0Var5 != null) {
                        o0nVar.mnm = n0Var5.omn();
                    }
                }
                if (n0VarMo != null) {
                    o0nVar.mnn = n0VarMo.ooo0();
                } else {
                    Map map = map;
                    if (map != null && (obj = map.get(TUAdConst.KEY.CP_PLACEMENT_ID)) != null) {
                        o0nVar.mnn = obj.toString();
                    }
                }
                com.thinkup.core.common.on.m mVar = mVar;
                if (mVar != null) {
                    o0nVar.n0o = mVar.o();
                    o0nVar.n0m = mVar.m();
                    o0nVar.n0n = mVar.n();
                }
                if (n0VarMo != null) {
                    o0nVar.noo = n0VarMo.o0nn();
                } else {
                    Map map2 = map;
                    if (map2 != null && (jSONObjectO = m0n.o(map2)) != null) {
                        o0nVar.noo = jSONObjectO;
                    }
                }
                oo.o(o0nVar);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.thinkup.core.common.oo0.oo$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ String m0;
        final /* synthetic */ String mo;
        final /* synthetic */ String n;
        final /* synthetic */ String o;
        final /* synthetic */ String o0;
        final /* synthetic */ int om;
        final /* synthetic */ boolean on;
        final /* synthetic */ String oo;

        public AnonymousClass2(String str, String str2, String str3, String str4, String str5, int i, boolean z, String str6, String str7) {
            str = str;
            str = str2;
            str = str3;
            str = str4;
            str = str5;
            i = i;
            z = z;
            str = str6;
            str = str7;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean zIsScreenOn;
            o0n o0nVar = new o0n(str, str);
            o0nVar.n = "1004680";
            o0nVar.o0 = str;
            o0nVar.oo = str;
            o0nVar.o00 = str;
            o0nVar.o0o = String.valueOf(i);
            o0nVar.o0m = z ? "1" : "0";
            try {
                zIsScreenOn = ((PowerManager) com.thinkup.core.common.n.o0n.m().on().getSystemService("power")).isScreenOn();
            } catch (Throwable unused) {
                zIsScreenOn = true;
            }
            o0nVar.o0n = zIsScreenOn ? "1" : "0";
            o0nVar.oo0 = o0o.o(com.thinkup.core.common.n.o0n.m().on()) ? "1" : "0";
            o0nVar.ooo = str;
            o0nVar.oom = str;
            oo.o(o0nVar);
        }
    }

    /* renamed from: com.thinkup.core.common.oo0.oo$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ String m0;
        final /* synthetic */ String mm;
        final /* synthetic */ long mn;
        final /* synthetic */ boolean mo;
        final /* synthetic */ oom n;
        final /* synthetic */ String o;
        final /* synthetic */ String o0;
        final /* synthetic */ int om;
        final /* synthetic */ String on;
        final /* synthetic */ int oo;

        public AnonymousClass3(String str, String str2, oom oomVar, String str3, int i, int i2, String str4, String str5, boolean z, String str6, long j) {
            str = str;
            str = str2;
            oomVar = oomVar;
            str = str3;
            i = i;
            i = i2;
            str = str4;
            str = str5;
            z = z;
            str = str6;
            j = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean zIsScreenOn;
            o0n o0nVar = new o0n(str, str);
            o0nVar.n = "1004687";
            com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
            if (mVarM == null || !oo.n(mVarM, o0nVar)) {
                o0nVar.o(oomVar);
                o0nVar.o00 = str;
                o0nVar.o0o = String.valueOf(i);
                o0nVar.o0m = String.valueOf(i);
                boolean zO = true;
                try {
                    zIsScreenOn = ((PowerManager) com.thinkup.core.common.n.o0n.m().on().getSystemService("power")).isScreenOn();
                } catch (Throwable unused) {
                    zIsScreenOn = true;
                }
                boolean zInKeyguardRestrictedInputMode = false;
                try {
                    KeyguardManager keyguardManager = (KeyguardManager) com.thinkup.core.common.n.o0n.m().on().getSystemService("keyguard");
                    if (keyguardManager != null) {
                        zInKeyguardRestrictedInputMode = keyguardManager.inKeyguardRestrictedInputMode();
                    }
                } catch (Throwable unused2) {
                }
                o0nVar.o0n = (zInKeyguardRestrictedInputMode || !zIsScreenOn) ? (zInKeyguardRestrictedInputMode || zIsScreenOn) ? (zInKeyguardRestrictedInputMode && zIsScreenOn) ? "2" : "3" : "1" : "0";
                try {
                    zO = o0o.o(com.thinkup.core.common.n.o0n.m().on());
                } catch (Throwable unused3) {
                }
                o0nVar.oo0 = zO ? "1" : "0";
                o0nVar.ooo = str;
                o0nVar.oom = str;
                o0nVar.oon = z ? "1" : "2";
                if (TextUtils.isEmpty(oo.omo)) {
                    try {
                        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                        long blockSize = statFs.getBlockSize();
                        String unused4 = oo.omo = ((statFs.getAvailableBlocks() * blockSize) / 1048576) + "MB";
                        o0nVar.om0 = oo.omo;
                    } catch (Throwable unused5) {
                    }
                } else {
                    o0nVar.om0 = oo.omo;
                }
                o0nVar.omo = str;
                o0nVar.omm = String.valueOf(j);
                oo.o(o0nVar);
            }
        }
    }

    /* renamed from: com.thinkup.core.common.oo0.oo$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ com.thinkup.core.common.on.n0 m;
        final /* synthetic */ int m0;
        final /* synthetic */ String n;
        final /* synthetic */ int o;
        final /* synthetic */ String o0;
        final /* synthetic */ String om;
        final /* synthetic */ long on;
        final /* synthetic */ String oo;

        public AnonymousClass4(int i, com.thinkup.core.common.on.n0 n0Var, String str, String str2, String str3, String str4, long j, int i2) {
            i = i;
            n0Var = n0Var;
            str = str;
            str = str2;
            str = str3;
            str = str4;
            j = j;
            i = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                o0n o0nVar = new o0n(String.valueOf(i), "");
                o0nVar.n = "1004691";
                o0nVar.o(n0Var);
                com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
                if (mVarM != null && !mVarM.mno() && mVarM.mo() && !oo.n(mVarM, o0nVar)) {
                    o0nVar.o0 = str;
                    o0nVar.oo = str;
                    o0nVar.o(n0Var);
                    o0nVar.o00 = str;
                    o0nVar.o0o = str;
                    long j = j;
                    if (j >= 0) {
                        o0nVar.o0m = String.valueOf(j);
                    }
                    int i = i;
                    if (i > 0) {
                        o0nVar.o0n = String.valueOf(i);
                    }
                    com.thinkup.core.common.nm.o0 o0VarM = com.thinkup.core.common.nm.oo.o().m();
                    if (o0VarM != null) {
                        o0nVar.oo0 = String.valueOf(o0VarM.o());
                        o0nVar.ooo = String.valueOf(o0VarM.oo());
                        o0nVar.oom = String.valueOf(o0VarM.om());
                        o0nVar.oon = String.valueOf(o0VarM.m());
                        o0nVar.om0 = String.valueOf(o0VarM.on());
                        o0nVar.omo = String.valueOf(o0VarM.m0());
                        o0nVar.omm = String.valueOf(o0VarM.n());
                        o0nVar.omn = String.valueOf(o0VarM.o0());
                    }
                    o0nVar.on0 = String.valueOf(com.thinkup.core.common.nm.oo.o().oo());
                    oo.o(o0nVar);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.thinkup.core.common.oo0.oo$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ int m = 1;
        final /* synthetic */ com.thinkup.core.common.mm.oo m0;
        final /* synthetic */ long n;
        final /* synthetic */ boolean o0;
        final /* synthetic */ TUBaseAdAdapter om;
        final /* synthetic */ boolean on;
        final /* synthetic */ String oo;

        public AnonymousClass5(long j, boolean z, String str, TUBaseAdAdapter tUBaseAdAdapter, boolean z2, com.thinkup.core.common.mm.oo ooVar) {
            j = j;
            z = z;
            str = str;
            tUBaseAdAdapter = tUBaseAdAdapter;
            z = z2;
            ooVar = ooVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String string;
            Map<String, Object> networkInfoMap;
            o0n o0nVar = new o0n(n0Var.oon0(), "2");
            o0nVar.n = "1004730";
            o0nVar.o(n0Var);
            o0nVar.o00 = n0Var.mon();
            o0nVar.o0o = String.valueOf(n0Var.nm0());
            o0nVar.o0m = String.valueOf(n0Var.n0n());
            o0nVar.o0n = String.valueOf(this.m);
            o0nVar.oo0 = String.valueOf(j);
            o0nVar.ooo = z ? "1" : "2";
            o0nVar.oom = str;
            TUBaseAdAdapter tUBaseAdAdapter = tUBaseAdAdapter;
            if (tUBaseAdAdapter == null || (networkInfoMap = tUBaseAdAdapter.getNetworkInfoMap()) == null) {
                string = "";
            } else {
                try {
                    string = new JSONObject(networkInfoMap).toString();
                } catch (Throwable unused) {
                }
            }
            o0nVar.oon = string;
            o0nVar.om0 = z ? "1" : "2";
            com.thinkup.core.common.mm.oo ooVar = ooVar;
            if (ooVar instanceof com.thinkup.core.common.o00.oo) {
                com.thinkup.core.common.o00.oo ooVar2 = (com.thinkup.core.common.o00.oo) ooVar;
                o0nVar.omo = String.valueOf(ooVar2.o());
                String strM = ooVar2.m();
                if (!TextUtils.isEmpty(strM)) {
                    o0nVar.omm = strM;
                }
            }
            noo nooVarO0oo = n0Var.o0oo();
            if (nooVarO0oo != null) {
                if (!TextUtils.isEmpty(nooVarO0oo.m())) {
                    o0nVar.omn = nooVarO0oo.m();
                }
                if (!TextUtils.isEmpty(nooVarO0oo.n())) {
                    o0nVar.on0 = nooVarO0oo.n();
                }
            }
            oo.o(o0nVar);
        }
    }

    /* renamed from: com.thinkup.core.common.oo0.oo$6 */
    public class AnonymousClass6 implements Runnable {
        public AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean zO;
            try {
                if (TextUtils.isEmpty(o0nVar.om)) {
                    o0nVar.om = com.thinkup.core.common.n.o0n.m().o0m();
                }
                if (!TextUtils.isEmpty(o0nVar.oo)) {
                    o0nVar.on = com.thinkup.core.common.n.o0n.m().on(o0nVar.oo);
                    oo.n(o0nVar);
                    if (TUAdxSetting.getInstance().isAdxNetworkMode(o0nVar.oo)) {
                        o0nVar.no0 = 1;
                    }
                }
                o0nVar.mm = String.valueOf(System.currentTimeMillis());
                com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
                if (mVarM != null) {
                    zO = oo.o(o0nVar, mVarM);
                    if (oo.n(mVarM, o0nVar)) {
                        return;
                    }
                    if (oo.m(mVarM, o0nVar)) {
                        om.o(com.thinkup.core.common.n.o0n.m().on()).o(o0nVar, zO);
                        return;
                    }
                } else {
                    zO = false;
                }
                o0.o().o(o0nVar, zO);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.thinkup.core.common.oo0.oo$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ String o;

        public AnonymousClass7(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            o0n o0nVarO = o0n.o(str);
            if (TextUtils.isEmpty(o0nVarO.n)) {
                return;
            }
            oo.o(o0nVarO);
        }
    }

    private static void n(com.thinkup.core.common.on.n0 n0Var, String str) {
        try {
            o0n o0nVar = new o0n(n0Var.oon0(), String.valueOf(n0Var.n0n()));
            o0nVar.n = "1004639";
            o0nVar.o(n0Var);
            o0nVar.o00 = String.valueOf(n0Var.n0n());
            o0nVar.o0o = n0Var.mon();
            o0nVar.o0m = String.valueOf(n0Var.mmo());
            o0nVar.o0n = str;
            o0nVar.mn0 = n0Var.oon0();
            o0nVar.mnm = n0Var.oo0n();
            o0nVar.mnn = n0Var.ooo0();
            o0nVar.noo = n0Var.o0nn();
            o(o0nVar);
        } catch (Throwable unused) {
        }
    }

    private static boolean o0(com.thinkup.core.o0.m mVar, o0n o0nVar) {
        Map<String, String> mapO0mn = mVar.o0mn();
        if (mapO0mn == null) {
            return false;
        }
        if (TextUtils.isEmpty(o0nVar.mn0)) {
            return mapO0mn.containsKey(o0nVar.n);
        }
        if (!mapO0mn.containsKey(o0nVar.n)) {
            return false;
        }
        String str = mapO0mn.get(o0nVar.n);
        return !TextUtils.isEmpty(str) && str.contains(o0nVar.mn0);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, AdError adError) {
        o(n0Var, adError, (o0mm) null);
    }

    public static void m(String str, String str2, String str3) {
        m(str, str2, str3, "");
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, AdError adError, o0mm o0mmVar) {
        try {
            o0n o0nVar = new o0n(n0Var.oon0(), null);
            o0nVar.n = "1004630";
            o0nVar.o(n0Var);
            n0 n0VarO = nm.o(com.thinkup.core.common.n.o0n.m().on()).o(n0Var.oomm());
            o0nVar.mn = n0VarO != null ? n0VarO.o00m() : "";
            if (adError != null) {
                o0nVar.o00 = adError.printStackTrace();
                o0nVar.o0o = adError.getCode();
            }
            if (o0mmVar != null) {
                o0nVar.o0m = o0mmVar.onn();
                o0nVar.o0n = String.valueOf(o00.o(o0mmVar));
            }
            o0nVar.mnm = n0Var.oo0n();
            o0nVar.mnn = n0Var.ooo0();
            o0nVar.noo = n0Var.o0nn();
            o(o0nVar);
        } catch (Throwable unused) {
        }
    }

    public static void m(String str, String str2, String str3, String str4) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004647";
        o0nVar.om = str3;
        o0nVar.o00 = str2;
        o0nVar.o0o = str;
        o0nVar.o0m = str4;
        o(o0nVar);
    }

    public static void m(oom oomVar, ooo oooVar, String str, String str2, int i) {
        if (oomVar == null || oooVar == null) {
            return;
        }
        boolean z = i == 0;
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004728";
        o0nVar.o(oomVar);
        o0nVar.o00 = oooVar.oom();
        o0nVar.o0o = String.valueOf(oomVar.nn.onoo());
        o0nVar.o0m = String.valueOf(z ? 1 : 2);
        o0nVar.o0n = str;
        o0nVar.oo0 = str2;
        if (!z) {
            o0nVar.ooo = String.valueOf(i);
        }
        o(o0nVar);
    }

    public static void n(com.thinkup.core.common.on.n0 n0Var, String str, String str2) {
        if (n0Var == null) {
            return;
        }
        o0n o0nVar = new o0n(n0Var.oon0(), String.valueOf(n0Var.n0n()));
        o0nVar.n = "1004750";
        o0nVar.o(n0Var);
        o0nVar.o0 = n0Var.oomn();
        o0nVar.oo = n0Var.oomm();
        o0nVar.mn = n0Var.oomo();
        o0nVar.m0 = String.valueOf(n0Var.no0());
        o0nVar.nn = String.valueOf(n0Var.oom0());
        o0nVar.o00 = String.valueOf(n0Var.n0n());
        o0nVar.o0o = n0Var.mon();
        o0nVar.o0m = String.valueOf(n0Var.oon0());
        o0nVar.o0n = str;
        if (!TextUtils.isEmpty(str2)) {
            o0nVar.oo0 = str2;
        }
        o(o0nVar);
    }

    private static void o(com.thinkup.core.common.on.n0 n0Var, String str, int i, String str2, String str3, int i2, int i3, AdError adError, int i4, double d, long j, int i5, int i6, String str4, String str5, JSONObject jSONObject, int i7, String str6) {
        String platformMSG;
        o0n o0nVar = new o0n(str3, String.valueOf(i));
        o0nVar.n = "1004631";
        o0nVar.o(n0Var);
        o0nVar.o00 = String.valueOf(i);
        o0nVar.o0o = str2;
        o0nVar.o0m = String.valueOf(i2);
        if (!TextUtils.isEmpty(str6)) {
            o0nVar.o0n = "15";
        } else {
            o0nVar.o0n = String.valueOf(i3);
        }
        String strO00m = "";
        o0nVar.oo0 = adError != null ? adError.getPlatformCode() : "";
        if (adError == null) {
            platformMSG = "";
        } else {
            platformMSG = adError.getPlatformMSG();
        }
        o0nVar.ooo = platformMSG;
        o0nVar.oom = String.valueOf(i4);
        o0nVar.oon = String.valueOf(d);
        if (i3 == 0) {
            o0nVar.om0 = String.valueOf(j);
        }
        o0nVar.omo = String.valueOf(i5);
        o0nVar.omm = String.valueOf(i6);
        if (i7 >= -1) {
            o0nVar.omn = String.valueOf(i7);
        }
        n0 n0VarO = nm.o(com.thinkup.core.common.n.o0n.m().on()).o(str);
        if (n0VarO != null) {
            strO00m = n0VarO.o00m();
        }
        o0nVar.mn = strO00m;
        o0nVar.mnm = str4;
        o0nVar.mnn = str5;
        if (jSONObject != null) {
            o0nVar.noo = jSONObject;
        }
        if (n0Var.o0no() > AudioStats.AUDIO_AMPLITUDE_NONE) {
            o0nVar.ono = String.valueOf(n0Var.o0no());
        }
        if (!TextUtils.isEmpty(n0Var.o0nm())) {
            o0nVar.onm = n0Var.o0nm();
        }
        o(o0nVar);
    }

    public static void m(oom oomVar, ooo oooVar, int i, long j, long j2, long j3, long j4) {
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004708";
        o0nVar.o(oomVar);
        o0nVar.o00 = String.valueOf(oomVar.om);
        o0nVar.o0o = oomVar.n;
        o0nVar.o0m = String.valueOf(oomVar.mm);
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            com.thinkup.core.common.on.o00 o00Var = (com.thinkup.core.common.on.o00) oooVar;
            o0nVar.o0n = o00Var.oo0m();
            o0nVar.oo0 = o00Var.oom();
        }
        o0nVar.ooo = String.valueOf(i);
        o0nVar.oom = String.valueOf(j);
        o0nVar.oon = String.format("%.2f", Double.valueOf((j2 / 1024.0d) / 1024.0d));
        o0nVar.om0 = String.valueOf(j3);
        o0nVar.omo = String.format("%.2f", Double.valueOf((j4 / 1024.0d) / 1024.0d));
        oon oonVar = oomVar.nn;
        if (oonVar != null && oonVar.on0o() > 0) {
            o0nVar.omm = String.valueOf(oomVar.nn.on0o());
        }
        o(o0nVar);
    }

    public static void n(ooo oooVar, oom oomVar, int i) {
        if (oooVar == null || oomVar == null) {
            return;
        }
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004768";
        o0nVar.o(oomVar);
        o0nVar.o00 = oooVar.oom();
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            com.thinkup.core.common.on.o00 o00Var = (com.thinkup.core.common.on.o00) oooVar;
            o0nVar.o0o = o00Var.oo0m();
            o0nVar.o0m = String.valueOf(o00Var.o0nm());
        }
        o0nVar.o0n = String.valueOf(i);
        o(o0nVar);
    }

    public static boolean n(com.thinkup.core.o0.m mVar, o0n o0nVar) {
        if (com.thinkup.core.common.n.o0n.m().omm()) {
            return true;
        }
        String strO0nn = mVar.o0nn();
        if (!TextUtils.isEmpty(strO0nn)) {
            String str = o0nVar.mno;
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONArray jSONArray = new JSONArray(strO0nn);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        if (TextUtils.equals(str, jSONArray.optString(i))) {
                            return true;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        Map<String, String> mapO0no = mVar.o0no();
        if (mapO0no == null) {
            return false;
        }
        if (TextUtils.isEmpty(o0nVar.mn0)) {
            return mapO0no.containsKey(o0nVar.n);
        }
        if (mapO0no.containsKey(o0nVar.n)) {
            String str2 = mapO0no.get(o0nVar.n);
            if (!TextUtils.isEmpty(str2) && str2.contains(o0nVar.mn0)) {
                return true;
            }
        }
        return false;
    }

    public static void m(com.thinkup.core.common.on.n0 n0Var, String str, String str2) {
        if (n0Var == null) {
            return;
        }
        o0n o0nVar = new o0n(n0Var.oon0(), String.valueOf(n0Var.n0n()));
        o0nVar.n = "1004745";
        o0nVar.o(n0Var);
        o0nVar.o00 = String.valueOf(n0Var.n0n());
        o0nVar.o0o = n0Var.mon();
        o0nVar.o0m = String.valueOf(n0Var.oon0());
        o0nVar.o0n = str;
        if (!TextUtils.isEmpty(str2)) {
            o0nVar.oo0 = str2;
        }
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, int i, AdError adError) {
        try {
            o(n0Var, n0Var.oomm(), n0Var.n0n(), n0Var.mon(), n0Var.oon0(), -1, i, adError, n0Var.mo0(), n0Var.mom(), 0L, n0Var.non(), n0Var.oo0, n0Var.oo0n(), n0Var.ooo0(), n0Var.o0nn(), n0Var.o00o(), o(adError, n0Var.n0n(), n0Var.oomm(), i));
        } catch (Throwable unused) {
        }
    }

    public static void m(ooo oooVar, oom oomVar, int i) {
        if (oooVar == null || oomVar == null) {
            return;
        }
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004749";
        o0nVar.o(oomVar);
        o0nVar.o00 = oooVar.oom();
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            o0nVar.o0o = ((com.thinkup.core.common.on.o00) oooVar).oo0m();
        }
        o0nVar.o0m = oooVar.m0o();
        o0nVar.o0n = String.valueOf(i);
        o(o0nVar);
    }

    public static void n(o0n o0nVar) {
        n0 n0VarM = nm.o(com.thinkup.core.common.n.o0n.m().on()).m(o0nVar.oo);
        if (n0VarM != null) {
            o0nVar.n00 = n0VarM.oonn();
        }
    }

    public static void m(com.thinkup.core.common.on.n0 n0Var) {
        com.thinkup.core.common.on.m mVarOm = n0Var.om();
        int iMnn = n0Var.mnn();
        n0Var.oomm();
        if (mVarOm == null || !com.thinkup.core.common.oon.o().o(n0Var.oomm())) {
            return;
        }
        o0n o0nVar = new o0n(n0Var.oon0(), null);
        o0nVar.n = "1004754";
        o0nVar.o(n0Var);
        o0nVar.o0 = n0Var.oomn();
        o0nVar.oo = n0Var.oomm();
        o0nVar.m0 = String.valueOf(n0Var.no0());
        o0nVar.nn = String.valueOf(n0Var.oom0());
        o0nVar.o00 = String.valueOf(iMnn);
        o0nVar.o0o = mVarOm.o();
        o0nVar.o0m = mVarOm.o0();
        o0nVar.o0n = String.valueOf(mVarOm.oo());
        o0nVar.oo0 = String.valueOf(mVarOm.mo());
        o0nVar.ooo = String.valueOf(mVarOm.on());
        o0nVar.oom = String.valueOf(mVarOm.om());
        o0nVar.oon = String.valueOf(mVarOm.m0());
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, int i, AdError adError, long j) {
        try {
            o(n0Var, n0Var.oomm(), n0Var.n0n(), n0Var.mon(), n0Var.oon0(), n0Var.mmo(), i, adError, n0Var.mo0(), n0Var.mom(), j, n0Var.non(), n0Var.oo0, n0Var.oo0n(), n0Var.ooo0(), n0Var.o0nn(), n0Var.o00o(), o(adError, n0Var.n0n(), n0Var.oomm(), i));
        } catch (Throwable unused) {
        }
    }

    public static void o(String str, String str2, n0 n0Var, int i, String str3, Map<String, Object> map, ono onoVar) {
        Object objValueOf;
        String strO00m;
        try {
            String strOmn = "";
            o0n o0nVar = new o0n(n0Var != null ? String.valueOf(n0Var.o0oo()) : "", "");
            o0nVar.n = "1004633";
            o0nVar.o(n0Var);
            o0nVar.o(onoVar);
            o0nVar.o0 = str;
            o0nVar.oo = str2;
            o0nVar.m0 = String.valueOf(n0Var != null ? n0Var.o0no() : 0);
            o0nVar.n0 = "0";
            if (n0Var == null) {
                objValueOf = "";
            } else {
                objValueOf = Integer.valueOf(n0Var.nno());
            }
            o0nVar.nn = String.valueOf(objValueOf);
            o0nVar.o00 = String.valueOf(i);
            o0nVar.o0o = str3;
            o0nVar.oo0 = str;
            o0nVar.ooo = "0";
            if (n0Var == null) {
                strO00m = "";
            } else {
                strO00m = n0Var.o00m();
            }
            o0nVar.mn = strO00m;
            if (n0Var != null) {
                strOmn = n0Var.omn();
            }
            o0nVar.mnm = strOmn;
            if (map != null) {
                Object obj = map.get(TUAdConst.KEY.CP_PLACEMENT_ID);
                if (obj != null) {
                    o0nVar.mnn = obj.toString();
                }
                JSONObject jSONObjectO = m0n.o(map);
                if (jSONObjectO != null) {
                    o0nVar.noo = jSONObjectO;
                }
            }
            o(o0nVar);
        } catch (Throwable unused) {
        }
    }

    public static void m(String str, String str2) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004755";
        o0nVar.o00 = str;
        if (!TextUtils.isEmpty(str2)) {
            o0nVar.o0o = str2;
        }
        o(o0nVar);
    }

    public static void m(com.thinkup.core.common.on.n0 n0Var, int i) {
        TUAdRequest tUAdRequestO;
        if (n0Var == null || (tUAdRequestO = n0Var.o()) == null || tUAdRequestO.getPreLoadInfo() == null || tUAdRequestO.getPreLoadInfo().getPreLoadCallbackRegister() == null || tUAdRequestO.getPreLoadInfo().getPreLoadCallbackRegister().getMgAdInfo() == null) {
            return;
        }
        MgPreLoadAdRequest preLoadInfo = tUAdRequestO.getPreLoadInfo();
        MgAdInfo mgAdInfo = preLoadInfo.getPreLoadCallbackRegister().getMgAdInfo();
        int cpEcpmReceiveTime = preLoadInfo.getCpEcpmReceiveTime();
        if (!MgAdInfo.isMgAdInfoValid(mgAdInfo) || cpEcpmReceiveTime > 0) {
            return;
        }
        preLoadInfo.setCpEcpmReceiveTime(i);
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004760";
        o0nVar.o(n0Var);
        o0nVar.o00 = String.valueOf(i);
        MgComparedResult mgComparedResult = tUAdRequestO.getPreLoadInfo().getMgComparedResult();
        o0nVar.o0o = String.valueOf(mgComparedResult != null ? mgComparedResult.getCpCostTime() : 0L);
        double cpPrice = mgComparedResult != null ? mgComparedResult.getCpPrice() : 0.0d;
        if (cpPrice > AudioStats.AUDIO_AMPLITUDE_NONE) {
            o0nVar.o0m = String.valueOf(cpPrice);
        }
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, boolean z) {
        if (com.thinkup.core.common.n.o0n.m().on() == null) {
            return;
        }
        o0n o0nVar = new o0n(n0Var.oon0(), String.valueOf(n0Var.n0n()));
        o0nVar.n = "1004634";
        o0nVar.o(n0Var);
        o0nVar.o00 = String.valueOf(n0Var.n0n());
        o0nVar.o0o = n0Var.mon();
        o0nVar.o0m = String.valueOf(n0Var.mmm());
        o0nVar.o0n = z ? "1" : "0";
        o0nVar.oo0 = String.valueOf(n0Var.onm);
        if (n0Var.n0n() == 66) {
            int iNmn = n0Var.nmn();
            if (iNmn != 0) {
                o0nVar.ooo = String.valueOf(iNmn);
            }
            int iNno = n0Var.nno();
            if (iNno != 0) {
                o0nVar.oon = String.valueOf(iNno);
            }
            int iNnm = n0Var.nnm();
            if (iNnm != 0) {
                o0nVar.om0 = String.valueOf(iNnm);
            }
        }
        o0nVar.oom = n0Var.oon0();
        o0nVar.omo = String.valueOf(n0Var.o0m0());
        o0nVar.omm = String.valueOf(n0Var.o0on());
        o0nVar.omn = String.valueOf(n0Var.o0mo());
        n0 n0VarO = nm.o(com.thinkup.core.common.n.o0n.m().on()).o(n0Var.oomm());
        o0nVar.mn = n0VarO != null ? n0VarO.o00m() : "";
        o0nVar.mn0 = n0Var.oon0();
        o0nVar.mnm = n0Var.oo0n();
        o0nVar.mnn = n0Var.ooo0();
        o0nVar.noo = n0Var.o0nn();
        o(o0nVar);
        m.o().o(o0nVar, n0Var);
    }

    public static void m(com.thinkup.core.common.on.n0 n0Var, String str) {
        o0n o0nVar = new o0n("", "");
        o0nVar.o(n0Var);
        o0nVar.n = "1004767";
        o0nVar.o00 = str;
        o(o0nVar);
    }

    private static boolean m(o0n o0nVar, com.thinkup.core.o0.m mVar) {
        Map<String, String> mapOm;
        if ("1004742".equals(o0nVar.n)) {
            return true;
        }
        if (!TextUtils.isEmpty(o0nVar.n) && !TextUtils.isEmpty(o0nVar.mno) && !TextUtils.isEmpty(o0nVar.mn0) && (mapOm = mVar.om(o0nVar.n)) != null) {
            if (mapOm.containsKey("0")) {
                String str = mapOm.get("0");
                return !TextUtils.isEmpty(str) && str.contains(o0nVar.mn0);
            }
            if (mapOm.containsKey(o0nVar.mno)) {
                String str2 = mapOm.get(o0nVar.mno);
                if (!TextUtils.isEmpty(str2) && str2.contains(o0nVar.mn0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void m(o0n o0nVar) {
        o(o0nVar);
    }

    public static /* synthetic */ boolean m(com.thinkup.core.o0.m mVar, o0n o0nVar) {
        Map<String, String> mapO0mn = mVar.o0mn();
        if (mapO0mn == null) {
            return false;
        }
        if (TextUtils.isEmpty(o0nVar.mn0)) {
            return mapO0mn.containsKey(o0nVar.n);
        }
        if (!mapO0mn.containsKey(o0nVar.n)) {
            return false;
        }
        String str = mapO0mn.get(o0nVar.n);
        return !TextUtils.isEmpty(str) && str.contains(o0nVar.mn0);
    }

    public static void o(String str, String str2, boolean z, int i, n0 n0Var, com.thinkup.core.common.on.o oVar, String str3, String str4, Map<String, Object> map, com.thinkup.core.common.on.m mVar, ono onoVar) {
        o(str, str2, z, i, n0Var, oVar, str3, str4, map, mVar, 0L, onoVar);
    }

    public static void o(String str, String str2, boolean z, int i, n0 n0Var, com.thinkup.core.common.on.o oVar, String str3, String str4, Map<String, Object> map, com.thinkup.core.common.on.m mVar, long j, ono onoVar) {
        try {
            o(new Runnable() { // from class: com.thinkup.core.common.oo0.oo.1
                final /* synthetic */ n0 m;
                final /* synthetic */ String m0;
                final /* synthetic */ long mm;
                final /* synthetic */ Map mn;
                final /* synthetic */ String mo;
                final /* synthetic */ String n;
                final /* synthetic */ com.thinkup.core.common.on.m n0;
                final /* synthetic */ String o0;
                final /* synthetic */ boolean om;
                final /* synthetic */ int on;
                final /* synthetic */ ono oo;

                public AnonymousClass1(n0 n0Var2, String str5, String str22, ono onoVar2, boolean z2, int i2, String str32, String str42, long j2, Map map2, com.thinkup.core.common.on.m mVar2) {
                    n0Var = n0Var2;
                    str = str5;
                    str = str22;
                    onoVar = onoVar2;
                    z = z2;
                    i = i2;
                    str = str32;
                    str = str42;
                    j = j2;
                    map = map2;
                    mVar = mVar2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Object obj;
                    JSONObject jSONObjectO;
                    try {
                        com.thinkup.core.common.on.o oVar2 = oVar;
                        com.thinkup.core.common.on.n0 n0VarMo = oVar2 != null ? oVar2.mo() : null;
                        n0 n0Var2 = n0Var;
                        o0n o0nVar = new o0n(n0Var2 != null ? String.valueOf(n0Var2.o0oo()) : "", n0VarMo != null ? String.valueOf(n0VarMo.n0n()) : "");
                        o0nVar.n = "1004632";
                        o0nVar.o0 = str;
                        o0nVar.oo = str;
                        o0nVar.o(n0VarMo);
                        if (n0VarMo == null) {
                            o0nVar.o(onoVar);
                        }
                        if (TextUtils.isEmpty(o0nVar.m0)) {
                            n0 n0Var22 = n0Var;
                            if (n0Var22 != null) {
                                o0nVar.m0 = String.valueOf(n0Var22.o0no());
                            } else {
                                o0nVar.m0 = "0";
                            }
                        }
                        o0nVar.o00 = z ? "1" : "0";
                        o0nVar.o0o = String.valueOf(i);
                        o0nVar.o0m = n0VarMo != null ? String.valueOf(n0VarMo.mmm()) : PerfUtils.NATIVE_SECURITY_SESSION_ID;
                        o0nVar.o0n = n0VarMo != null ? n0VarMo.mon() : "";
                        o0nVar.oo0 = n0VarMo != null ? String.valueOf(n0VarMo.n0n()) : "";
                        o0nVar.ooo = n0VarMo != null ? n0VarMo.om0 : "";
                        o0nVar.oom = str;
                        o0nVar.oon = n0VarMo != null ? n0VarMo.oomn() : str;
                        if (n0VarMo == null || TextUtils.equals(str, n0VarMo.oomn())) {
                            o0nVar.om0 = "0";
                        } else {
                            o0nVar.om0 = "1";
                        }
                        if (n0VarMo != null) {
                            o0nVar.omo = n0VarMo.oo0 == 3 ? "1" : "0";
                        } else {
                            o0nVar.omo = "0";
                        }
                        o0nVar.omm = str;
                        com.thinkup.core.common.on.o oVar22 = oVar;
                        if (oVar22 != null && oVar22.n0() == "3") {
                            o0nVar.on0 = "1";
                        }
                        long j2 = j;
                        if (j2 > 0) {
                            o0nVar.omn = String.valueOf(j2);
                        }
                        n0 n0Var3 = n0Var;
                        o0nVar.mn = n0Var3 != null ? n0Var3.o00m() : "";
                        n0 n0Var4 = n0Var;
                        o0nVar.mn0 = n0Var4 != null ? String.valueOf(n0Var4.o0oo()) : "";
                        if (n0VarMo != null) {
                            o0nVar.mnm = n0VarMo.oo0n();
                        } else {
                            n0 n0Var5 = n0Var;
                            if (n0Var5 != null) {
                                o0nVar.mnm = n0Var5.omn();
                            }
                        }
                        if (n0VarMo != null) {
                            o0nVar.mnn = n0VarMo.ooo0();
                        } else {
                            Map map2 = map;
                            if (map2 != null && (obj = map2.get(TUAdConst.KEY.CP_PLACEMENT_ID)) != null) {
                                o0nVar.mnn = obj.toString();
                            }
                        }
                        com.thinkup.core.common.on.m mVar2 = mVar;
                        if (mVar2 != null) {
                            o0nVar.n0o = mVar2.o();
                            o0nVar.n0m = mVar.m();
                            o0nVar.n0n = mVar.n();
                        }
                        if (n0VarMo != null) {
                            o0nVar.noo = n0VarMo.o0nn();
                        } else {
                            Map map22 = map;
                            if (map22 != null && (jSONObjectO = m0n.o(map22)) != null) {
                                o0nVar.noo = jSONObjectO;
                            }
                        }
                        oo.o(o0nVar);
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, AdError adError, Map<String, Object> map) {
        if (com.thinkup.core.common.n.o0n.m().on() == null) {
            return;
        }
        o0n o0nVar = new o0n(n0Var.oon0(), String.valueOf(n0Var.n0n()));
        o0nVar.n = "1004636";
        o0nVar.o(n0Var);
        o0nVar.o00 = String.valueOf(n0Var.n0n());
        o0nVar.o0o = n0Var.mon();
        o0nVar.o0m = String.valueOf(n0Var.mmm());
        if (adError != null) {
            o0nVar.o0n = adError.getCode();
            o0nVar.oo0 = adError.getPlatformCode();
            o0nVar.ooo = adError.getPlatformMSG();
        }
        n0 n0VarO = nm.o(com.thinkup.core.common.n.o0n.m().on()).o(n0Var.oomm());
        o0nVar.mn = n0VarO != null ? n0VarO.o00m() : "";
        o0nVar.mn0 = n0Var.oon0();
        if (map != null) {
            try {
                if (map.containsKey("offer_id")) {
                    o0nVar.oom = map.get("offer_id").toString();
                }
                if (map.containsKey(TUAdConst.NETWORK_CUSTOM_KEY.RV_ANIM_TYPE) && n0Var.oon0().equals("1")) {
                    o0nVar.oon = map.get(TUAdConst.NETWORK_CUSTOM_KEY.RV_ANIM_TYPE).toString();
                }
            } catch (Throwable unused) {
            }
        }
        o0nVar.mnm = n0Var.oo0n();
        o0nVar.mnn = n0Var.ooo0();
        o0nVar.noo = n0Var.o0nn();
        o(o0nVar);
    }

    public static void o(String str, String str2, String str3, String str4, String str5, String str6, String str7, TUAdRequest tUAdRequest) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004616";
        o0nVar.o(tUAdRequest);
        o0nVar.oo = str5;
        o0nVar.o00 = str;
        o0nVar.o0o = str2;
        o0nVar.o0m = str3;
        o0nVar.o0n = str4;
        o0nVar.oo0 = str6;
        o0nVar.ooo = str7;
        o0nVar.oom = String.valueOf(o0o.o(com.thinkup.core.common.n.o0n.m().on()) ? 1 : 0);
        o0nVar.oon = String.valueOf(com.thinkup.core.o0.o0.o().om0m());
        o(o0nVar);
    }

    public static void o(String str, String str2, long j, long j2, long j3, TUAdRequest tUAdRequest) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004635";
        o0nVar.o(tUAdRequest);
        if (!TextUtils.isEmpty(str2)) {
            o0nVar.oo = str2;
        }
        o0nVar.o00 = str;
        o0nVar.o0o = String.valueOf(j);
        o0nVar.o0m = String.valueOf(j2);
        o0nVar.o0n = String.valueOf(j3);
        o0nVar.oo0 = String.valueOf(com.thinkup.core.o0.o0.o().om0m());
        o(o0nVar);
    }

    public static void o(String str, String str2, String str3, String str4) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004637";
        o0nVar.oo = str;
        o0nVar.o00 = str2;
        o0nVar.o0o = str3;
        o0nVar.o0m = str4;
        o(o0nVar);
    }

    public static void o(String str, String str2, String str3) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004772";
        o0nVar.o00 = str;
        o0nVar.o0o = str2;
        o0nVar.o0m = str3;
        o(o0nVar);
    }

    public static void o(ooo oooVar, oom oomVar, String str) {
        o(oooVar, oomVar, false, str, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 0L, 0L, 0L, 0);
    }

    public static void o(ooo oooVar, oom oomVar, double d, double d2, long j) {
        o(oooVar, oomVar, true, "", d, d2, j, 0L, 0L, 0);
    }

    public static void o(ooo oooVar, oom oomVar, boolean z, String str, double d, double d2, long j, long j2, long j3, int i) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004764";
        o0nVar.o(oomVar);
        if (oooVar != null) {
            o0nVar.o00 = String.valueOf(oooVar.m());
            if (oooVar instanceof com.thinkup.core.common.on.o00) {
                o0nVar.o0m = ((com.thinkup.core.common.on.o00) oooVar).oo0m();
                o0nVar.o0n = oooVar.oom();
            }
            o0nVar.oo0 = oooVar.onn();
        }
        if (oomVar != null) {
            o0nVar.o0o = String.valueOf(oomVar.mm);
            oon oonVar = oomVar.nn;
            if (oonVar != null) {
                o0nVar.omo = String.valueOf(oonVar.noo());
            }
        }
        o0nVar.ooo = z ? "1" : "2";
        if (!TextUtils.isEmpty(str)) {
            o0nVar.oom = str;
        }
        if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
            o0nVar.oon = String.valueOf(Math.round(d / 1024.0d));
        }
        if (d2 > AudioStats.AUDIO_AMPLITUDE_NONE) {
            o0nVar.om0 = String.valueOf(Math.round(d2 / 1024.0d));
        }
        if (j > 0) {
            o0nVar.omm = String.valueOf(j);
        }
        if (j2 > 0) {
            o0nVar.omn = String.valueOf(j2);
        }
        if (j3 > 0) {
            o0nVar.on0 = String.valueOf(j3);
        }
        if (i > 0) {
            o0nVar.ono = String.valueOf(i);
        }
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var) {
        try {
            o0n o0nVar = new o0n(n0Var.oon0(), String.valueOf(n0Var.n0n()));
            o0nVar.n = "1004640";
            o0nVar.o(n0Var);
            o0nVar.o00 = String.valueOf(n0Var.n0n());
            o0nVar.o0o = n0Var.mon();
            o0nVar.o0m = String.valueOf(n0Var.mmo());
            o0nVar.o0n = String.valueOf(n0Var.noo());
            o0nVar.oo0 = String.valueOf(n0Var.nom());
            o0nVar.mnm = n0Var.oo0n();
            o0nVar.mnn = n0Var.ooo0();
            o0nVar.noo = n0Var.o0nn();
            o0nVar.mn0 = n0Var.oon0();
            o(o0nVar);
        } catch (Throwable unused) {
        }
    }

    public static void o(int i, int i2, int i3, int i4) {
        o0n o0nVar = new o0n(null, String.valueOf(i4));
        o0nVar.n = "1004641";
        o0nVar.o00 = String.valueOf(i);
        o0nVar.o0o = String.valueOf(i2);
        o0nVar.o0m = String.valueOf(i3);
        o0nVar.o0n = String.valueOf(i4);
        o(o0nVar);
    }

    public static void o(String str, String str2, String str3, int i, String str4, long j, long j2, String str5, String str6) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004642";
        o0nVar.o0 = str;
        o0nVar.nom = str5;
        o0nVar.non = str6;
        o0nVar.o00 = str2;
        o0nVar.o0o = str3;
        o0nVar.o0m = String.valueOf(i);
        if (i == 3 || i == 10) {
            o0nVar.o0n = str4;
        } else if (i == 2) {
            o0nVar.oo0 = String.valueOf(j);
            o0nVar.ooo = String.valueOf(j2 / 1024.0f);
        }
        o(o0nVar);
    }

    public static void o(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, int i, String str9, String str10, int i2, long j2, long j3, String str11, String str12) {
        o0n o0nVar = new o0n(null, str3);
        o0nVar.n = "1004711";
        o0nVar.o0 = str;
        o0nVar.nom = str11;
        o0nVar.non = str12;
        o0nVar.oo = str2;
        o0nVar.mm = String.valueOf(j);
        o0nVar.o00 = str3;
        o0nVar.o0o = str4;
        o0nVar.o0m = str5;
        o0nVar.o0n = str6;
        if (!TextUtils.isEmpty(str7)) {
            o0nVar.oo0 = String.valueOf(str7.contains("data/data") ? 1 : 2);
        }
        o0nVar.ooo = str8;
        o0nVar.oom = String.valueOf(i);
        o0nVar.oon = str9;
        if (!"1".equals(str9)) {
            o0nVar.om0 = str10;
        }
        o0nVar.omo = String.valueOf(i2);
        o0nVar.omm = String.valueOf(j2 / 1024.0f);
        o0nVar.omn = String.valueOf(j3);
        o(o0nVar);
    }

    public static void o(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9) {
        o0n o0nVar = new o0n(null, str3);
        o0nVar.n = "1004712";
        o0nVar.o0 = str;
        o0nVar.nom = str8;
        o0nVar.non = str9;
        o0nVar.oo = str2;
        o0nVar.mm = String.valueOf(System.currentTimeMillis());
        o0nVar.o00 = str3;
        o0nVar.o0o = str4;
        o0nVar.o0m = str5;
        o0nVar.o0n = str6;
        o0nVar.oo0 = str7;
        o0nVar.ooo = String.valueOf(i);
        o(o0nVar);
    }

    public static void o(int i, long j, long j2, String str) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004644";
        o0nVar.om = str;
        o0nVar.o00 = String.valueOf(i);
        o0nVar.o0o = String.valueOf(j);
        o0nVar.o0m = String.valueOf(j2);
        o0nVar.o0n = String.valueOf(j2 - j);
        o(o0nVar);
    }

    private static void o(int i, long j, long j2, String str, String str2) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004651";
        o0nVar.om = str;
        o0nVar.o00 = String.valueOf(i);
        o0nVar.o0o = String.valueOf(j2 - j);
        o0nVar.o0m = str2;
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, boolean z, long j, long j2, long j3) {
        try {
            if (com.thinkup.core.common.n.o0n.m().on() == null) {
                return;
            }
            o0n o0nVar = new o0n(n0Var.oon0(), String.valueOf(n0Var.n0n()));
            o0nVar.n = "1004643";
            o0nVar.o(n0Var);
            o0nVar.o00 = n0Var.oon0();
            o0nVar.o0o = String.valueOf(j);
            o0nVar.o0m = String.valueOf(j2);
            o0nVar.o0n = String.valueOf(j3);
            o0nVar.oo0 = String.valueOf(n0Var.n0n());
            o0nVar.ooo = n0Var.mon();
            o0nVar.oom = String.valueOf(n0Var.mmm());
            o0nVar.oon = String.valueOf(n0Var.onm);
            o0nVar.om0 = z ? "1" : "0";
            n0 n0VarO = nm.o(com.thinkup.core.common.n.o0n.m().on()).o(n0Var.oomm());
            o0nVar.mn = n0VarO != null ? n0VarO.o00m() : "";
            o0nVar.mn0 = n0Var.oon0();
            o0nVar.mnm = n0Var.oo0n();
            o0nVar.mnn = n0Var.ooo0();
            o0nVar.noo = n0Var.o0nn();
            o(o0nVar);
        } catch (Throwable unused) {
        }
    }

    public static void o(String str, String str2, String str3, com.thinkup.core.common.on.n0 n0Var, n0 n0Var2, String str4, String str5) {
        try {
            o0n o0nVar = new o0n(n0Var.oon0(), String.valueOf(n0Var.n0n()));
            o0nVar.n = str;
            o0nVar.o(n0Var);
            o0nVar.o0 = n0Var.oomn();
            o0nVar.oo = str2;
            o0nVar.mn = n0Var2 != null ? n0Var2.o00m() : "";
            o0nVar.o00 = String.valueOf(n0Var.n0n());
            o0nVar.o0o = n0Var.mon();
            o0nVar.o0m = n0Var.omm();
            o0nVar.o0n = n0Var.nn();
            o0nVar.oo0 = n0Var.m0o;
            o0nVar.ooo = str4;
            o0nVar.oom = str5;
            o0nVar.oon = str3;
            o0nVar.mnm = n0Var.oo0n();
            o0nVar.mnn = n0Var.ooo0();
            o0nVar.noo = n0Var.o0nn();
            o(o0nVar);
        } catch (Throwable unused) {
        }
    }

    public static void o(oom oomVar, ooo oooVar, int i) {
        try {
            o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
            o0nVar.n = "1004679";
            o0nVar.o(oomVar);
            if (oooVar instanceof com.thinkup.core.common.on.o00) {
                o0nVar.o00 = ((com.thinkup.core.common.on.o00) oooVar).oo0m();
            }
            o0nVar.o0o = oomVar.n;
            o0nVar.o0m = oooVar.oom();
            o0nVar.o0n = String.valueOf(oooVar.m());
            o0nVar.oo0 = oooVar.mn();
            o0nVar.ooo = oooVar.n0();
            o0nVar.oom = String.valueOf(i);
            o(o0nVar);
        } catch (Throwable unused) {
        }
    }

    private static void o(String str, String str2, n0 n0Var, String str3) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004646";
        o0nVar.o0 = str;
        o0nVar.oo = str2;
        o0nVar.m0 = String.valueOf(n0Var.o0no());
        o0nVar.nn = String.valueOf(n0Var.nno());
        o0nVar.mn = n0Var.o00m();
        o0nVar.oon = String.valueOf(str3);
        o(o0nVar);
    }

    public static void o(oom oomVar, ooo oooVar, String str, String str2, String str3, String str4) {
        if (oomVar == null || oooVar == null) {
            return;
        }
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004648";
        o0nVar.o(oomVar);
        o0nVar.o00 = oooVar.oom();
        o0nVar.o0o = String.valueOf(oooVar.m());
        o0nVar.o0m = str;
        o0nVar.o0n = str2;
        o0nVar.oo0 = str3;
        o0nVar.ooo = str4;
        o(o0nVar);
    }

    public static void o(oom oomVar, ooo oooVar, String str, String str2, int i) {
        o(oomVar, oooVar, str, str2, i, 0, "");
    }

    public static void o(oom oomVar, ooo oooVar, String str, String str2, int i, int i2, String str3) {
        if (oomVar == null || oooVar == null) {
            return;
        }
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004650";
        o0nVar.o(oomVar);
        o0nVar.o00 = oooVar.oom();
        o0nVar.o0o = String.valueOf(oooVar.m());
        o0nVar.o0m = str;
        o0nVar.o0n = str2;
        o0nVar.oo0 = String.valueOf(i);
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            o0nVar.oom = String.valueOf(((com.thinkup.core.common.on.o00) oooVar).oo0m());
        }
        o0nVar.oon = String.valueOf(oomVar.mm);
        if (i2 > 0) {
            o0nVar.om0 = String.valueOf(i2);
        }
        o0nVar.omo = str3;
        o(o0nVar);
    }

    public static void o(ooo oooVar, oom oomVar, String str, String str2) {
        if (oooVar == null || oomVar == null) {
            return;
        }
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004652";
        o0nVar.o(oomVar);
        o0nVar.o00 = String.valueOf(oomVar.om);
        o0nVar.o0o = oomVar.n;
        if (oooVar instanceof n0o) {
            o0nVar.o0m = "1";
        } else if (oooVar instanceof com.thinkup.core.common.on.o00) {
            o0nVar.o0m = "2";
        } else if (oooVar instanceof nmn) {
            o0nVar.o0m = "3";
        }
        o0nVar.o0n = str;
        o0nVar.oo0 = str2;
        o0nVar.ooo = oooVar.oom();
        o0nVar.oom = oooVar.oon();
        o0nVar.oon = oooVar.m0n();
        o0nVar.om0 = oooVar.om0();
        o0nVar.omo = oooVar.omo();
        o0nVar.omm = oooVar.omm();
        o0nVar.omn = oooVar.on0();
        o0nVar.on0 = oooVar.onn();
        try {
            if (oooVar instanceof nn0) {
                StringBuilder sb = new StringBuilder();
                String strOomo = ((nn0) oooVar).oomo();
                if (!TextUtils.isEmpty(strOomo)) {
                    JSONArray jSONArray = new JSONArray(strOomo);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        sb.append(jSONArray.optString(i));
                        sb.append(",");
                    }
                    if (sb.length() > 1) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    o0nVar.ono = sb.toString();
                }
            }
        } catch (Throwable unused) {
        }
        o(o0nVar);
    }

    public static void o() {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004657";
        o(o0nVar);
    }

    public static void o(mnn mnnVar, double d, String str, double d2, double d3, double d4, double d5, String str2, String str3, boolean z) {
        o(mnnVar, d, str, d2, d3, d4, d5, str2, str3, z, AudioStats.AUDIO_AMPLITUDE_NONE);
    }

    public static void o(mnn mnnVar, double d, String str, double d2, double d3, double d4, double d5, String str2, String str3, boolean z, double d6) {
        o0n o0nVar = new o0n(String.valueOf(mnnVar.nm()), String.valueOf(mnnVar.mn()));
        o0nVar.n = "1004659";
        o0nVar.o(mnnVar.omm());
        o0nVar.mn = mnnVar.no();
        o0nVar.o00 = String.valueOf(mnnVar.mn());
        o0nVar.o0o = mnnVar.n0();
        o0nVar.o0m = String.valueOf(d);
        o0nVar.o0n = str;
        o0nVar.mnm = mnnVar.nn();
        o0nVar.mnn = mnnVar.o00();
        o0nVar.oo0 = String.valueOf(d2);
        o0nVar.ooo = String.valueOf(d3);
        o0nVar.oom = mnnVar.o0n();
        o0nVar.oon = String.valueOf(mnnVar.oo0());
        o0nVar.om0 = String.valueOf(mnnVar.m0());
        o0nVar.omo = String.valueOf(d4);
        if (mnnVar.o0() != null) {
            o0nVar.omm = mnnVar.o0();
        }
        Double dOom = mnnVar.oom();
        if (dOom != null) {
            o0nVar.omn = String.valueOf(dOom);
        }
        if (mnnVar.mn() == 66 && d5 > AudioStats.AUDIO_AMPLITUDE_NONE) {
            o0nVar.on0 = String.valueOf(d3 / d5);
        }
        o0nVar.ono = mnnVar.on0();
        o0nVar.onm = z ? "1" : null;
        o0nVar.onn = str2;
        if (!TextUtils.isEmpty(str3)) {
            o0nVar.m00 = str3;
        }
        TUAdMixBidInfo.BidEntity bidEntityO = mnnVar.o();
        if (bidEntityO != null) {
            if (!TextUtils.isEmpty(bidEntityO.getAdUserName())) {
                o0nVar.m0o = bidEntityO.getAdUserName();
            }
            if (!TextUtils.isEmpty(bidEntityO.getAdTittle())) {
                o0nVar.m0m = bidEntityO.getAdTittle();
            }
            if (!TextUtils.isEmpty(bidEntityO.getAdPackageName())) {
                o0nVar.mom = bidEntityO.getAdPackageName();
            }
        }
        o0nVar.m0n = String.valueOf(mnnVar.onn());
        MgComparedResult mgComparedResultM00 = mnnVar.m00();
        if (mgComparedResultM00 != null && n.m.o(mnnVar.oon())) {
            o0nVar.mo0 = mgComparedResultM00.isMgWin() ? "1" : "2";
            o0nVar.moo = String.valueOf(mgComparedResultM00.getCpCostTime());
        }
        o0nVar.mon = String.valueOf(mnnVar.m0o());
        o0nVar.mm0 = String.valueOf(mnnVar.m0m());
        if (mnnVar.mn() == 8 && d6 > AudioStats.AUDIO_AMPLITUDE_NONE) {
            o0nVar.mmo = String.valueOf(com.thinkup.core.m.o0.o.o(8, String.valueOf(d6)));
        }
        if (mnnVar.m0n() > AudioStats.AUDIO_AMPLITUDE_NONE) {
            o0nVar.mmm = String.valueOf(mnnVar.m0n());
        }
        if (!TextUtils.isEmpty(mnnVar.mo0())) {
            o0nVar.mmn = mnnVar.mo0();
        }
        o0nVar.noo = mnnVar.o0o();
        o(o0nVar);
    }

    public static void o(o0mm o0mmVar, o0om o0omVar, long j, boolean z, boolean z2) {
        Object objValueOf;
        String strO00m;
        o0n o0nVar = new o0n(String.valueOf(o0omVar.om), String.valueOf(o0mmVar.n0()));
        o0nVar.n = "1004660";
        o0nVar.o(o0mmVar);
        oo00 oo00Var = o0omVar.nm;
        n0 n0VarO = oo00Var != null ? oo00Var.o() : null;
        o0nVar.o0 = o0omVar.o0;
        o0nVar.oo = o0omVar.oo;
        String strOmn = "";
        o0nVar.m0 = String.valueOf(n0VarO != null ? Integer.valueOf(n0VarO.o0no()) : "");
        if (n0VarO == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(n0VarO.nno());
        }
        o0nVar.nn = String.valueOf(objValueOf);
        if (n0VarO == null) {
            strO00m = "";
        } else {
            strO00m = n0VarO.o00m();
        }
        o0nVar.mn = strO00m;
        o0nVar.o00 = String.valueOf(o0mmVar.n0());
        o0nVar.o0o = o0mmVar.onn();
        o0nVar.o0m = z ? "1" : "2";
        o0nVar.o0n = String.valueOf(j);
        o0nVar.oo0 = z2 ? "1" : "2";
        if (n0VarO != null) {
            try {
                strOmn = n0VarO.omn();
            } catch (Throwable unused) {
            }
        }
        o0nVar.mnm = strOmn;
        Map<String, Object> map = o0omVar.n.on;
        if (map != null) {
            try {
                Object obj = map.get(TUAdConst.KEY.CP_PLACEMENT_ID);
                if (obj != null) {
                    o0nVar.mnn = obj.toString();
                }
            } catch (Throwable unused2) {
            }
            try {
                JSONObject jSONObjectO = m0n.o(o0omVar.n.on);
                if (jSONObjectO != null) {
                    o0nVar.noo = jSONObjectO;
                }
            } catch (Throwable unused3) {
            }
        }
        o(o0nVar);
    }

    public static void o(String str, o0mm o0mmVar, boolean z, long j, o0om o0omVar) {
        n0 n0VarO = o0omVar != null ? o0omVar.nm.o() : null;
        o0n o0nVar = new o0n(String.valueOf(o0omVar.om), String.valueOf(o0mmVar.n0()));
        o0nVar.n = "1004665";
        o0nVar.o(o0mmVar);
        o0nVar.oo = str;
        String strOmn = "";
        o0nVar.mn = n0VarO != null ? n0VarO.o00m() : "";
        o0nVar.o00 = String.valueOf(o0mmVar.n0());
        o0nVar.o0o = o0mmVar.onn();
        o0nVar.o0m = String.valueOf(z ? 1 : 2);
        o0nVar.o0n = String.valueOf(j);
        if (n0VarO != null) {
            try {
                strOmn = n0VarO.omn();
            } catch (Throwable unused) {
            }
        }
        o0nVar.mnm = strOmn;
        Map<String, Object> map = o0omVar.n.on;
        if (map != null) {
            try {
                Object obj = map.get(TUAdConst.KEY.CP_PLACEMENT_ID);
                if (obj != null) {
                    o0nVar.mnn = obj.toString();
                }
            } catch (Throwable unused2) {
            }
            try {
                JSONObject jSONObjectO = m0n.o(o0omVar.n.on);
                if (jSONObjectO != null) {
                    o0nVar.noo = jSONObjectO;
                }
            } catch (Throwable unused3) {
            }
        }
        o(o0nVar);
    }

    public static void o(oo0m oo0mVar) {
        if (oo0mVar == null) {
            return;
        }
        o0n o0nVar = new o0n(oo0mVar.no(), String.valueOf(oo0mVar.mn()));
        o0nVar.n = "1004667";
        o0nVar.o(oo0mVar.omo());
        o0nVar.o00 = String.valueOf(oo0mVar.mn());
        o0nVar.o0o = oo0mVar.n0();
        o0nVar.o0m = oo0mVar.on();
        o0nVar.o0n = oo0mVar.m0();
        o0nVar.oo0 = oo0mVar.om();
        o0nVar.ooo = oo0mVar.oo();
        o0nVar.oom = oo0mVar.mm();
        o0nVar.oon = oo0mVar.mo();
        o0nVar.om0 = String.valueOf(oo0mVar.nn());
        o0nVar.omo = String.valueOf(oo0mVar.o00());
        o0nVar.omm = String.valueOf(oo0mVar.o0m());
        o0nVar.omn = String.valueOf(oo0mVar.oo0());
        o0nVar.on0 = String.valueOf(oo0mVar.ooo());
        if (oo0mVar.m() != null) {
            o0nVar.ono = oo0mVar.m();
        }
        Double dN = oo0mVar.n();
        if (dN != null) {
            o0nVar.onm = String.valueOf(dN);
        }
        o0nVar.noo = oo0mVar.nm();
        if (oo0mVar.mn() == 66 && oo0mVar.oon().doubleValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
            o0nVar.onn = String.valueOf(oo0mVar.oo0() / oo0mVar.oon().doubleValue());
        }
        o0nVar.m00 = oo0mVar.on0();
        if (oo0mVar.omo() != null) {
            String strO0mm = oo0mVar.omo().o0mm();
            if (!TextUtils.isEmpty(strO0mm)) {
                o0nVar.m0o = strO0mm;
            }
        }
        MgComparedResult mgComparedResultOno = oo0mVar.ono();
        if (mgComparedResultOno != null && n.m.o(oo0mVar.om0())) {
            MgAdInfo mgAdInfo = mgComparedResultOno.getMgAdInfo();
            o0nVar.m0m = mgAdInfo != null ? String.valueOf(mgAdInfo.getUSDEcpm()) : "0";
            o0nVar.m0n = String.valueOf(mgComparedResultOno.getCpCostTime());
        }
        o0nVar.mo0 = String.valueOf(oo0mVar.o0o());
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, int i, String str, double d, double d2, String str2, String str3, String str4, String str5) {
        o0n o0nVar = new o0n(n0Var.oon0(), String.valueOf(i));
        o0nVar.n = "1004668";
        o0nVar.o(n0Var);
        o0nVar.oo = n0Var.oomm();
        o0nVar.nom = str4;
        o0nVar.non = str5;
        o0nVar.o00 = String.valueOf(i);
        o0nVar.o0o = str;
        o0nVar.o0m = String.valueOf(d);
        o0nVar.o0n = str2;
        o0nVar.oo0 = str3;
        o0nVar.ooo = String.valueOf(d2);
        o0nVar.mn = n0Var.oomo();
        o0nVar.m0 = String.valueOf(n0Var.no0());
        o0nVar.nn = String.valueOf(n0Var.oom0());
        o0nVar.mnm = n0Var.oo0n();
        o0nVar.mnn = n0Var.ooo0();
        o0nVar.noo = n0Var.o0nn();
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, String str, String str2) {
        o0n o0nVar = new o0n(n0Var.oon0(), String.valueOf(n0Var.n0n()));
        o0nVar.n = "1004669";
        o0nVar.o(n0Var);
        o0nVar.o00 = String.valueOf(n0Var.n0n());
        o0nVar.o0o = str;
        o0nVar.o0m = str2;
        o(o0nVar);
    }

    public static void o(oom oomVar, int i, String str, Map<String, JSONArray> map, int i2, int i3, int i4, String str2, int i5, int i6, long j, String str3, int i7, boolean z) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004675";
        o0nVar.o(oomVar);
        o0nVar.o00 = str;
        o0nVar.o0o = String.valueOf(i);
        o0nVar.o0n = String.valueOf(i2);
        o0nVar.oo0 = String.valueOf(i3);
        o0nVar.ooo = String.valueOf(i4);
        o0nVar.oom = str2;
        o0nVar.oon = String.valueOf(i5);
        if (i6 >= 0) {
            o0nVar.om0 = String.valueOf(i6);
        }
        if (j > 0) {
            o0nVar.omo = String.valueOf(j);
        }
        if (!TextUtils.isEmpty(str3)) {
            o0nVar.omm = str3;
        }
        if (i7 > 0) {
            o0nVar.omn = String.valueOf(i7);
        }
        if (map != null && map.size() > 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, JSONArray> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                o0nVar.on0 = jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        if (z) {
            o0nVar.ono = "1";
        }
        o(o0nVar);
    }

    private static void o(String str, String str2, String str3, String str4, String str5, int i, boolean z, String str6, String str7) {
        o(new Runnable() { // from class: com.thinkup.core.common.oo0.oo.2
            final /* synthetic */ String m;
            final /* synthetic */ String m0;
            final /* synthetic */ String mo;
            final /* synthetic */ String n;
            final /* synthetic */ String o;
            final /* synthetic */ String o0;
            final /* synthetic */ int om;
            final /* synthetic */ boolean on;
            final /* synthetic */ String oo;

            public AnonymousClass2(String str42, String str52, String str8, String str22, String str32, int i2, boolean z2, String str72, String str62) {
                str = str42;
                str = str52;
                str = str8;
                str = str22;
                str = str32;
                i = i2;
                z = z2;
                str = str72;
                str = str62;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean zIsScreenOn;
                o0n o0nVar = new o0n(str, str);
                o0nVar.n = "1004680";
                o0nVar.o0 = str;
                o0nVar.oo = str;
                o0nVar.o00 = str;
                o0nVar.o0o = String.valueOf(i);
                o0nVar.o0m = z ? "1" : "0";
                try {
                    zIsScreenOn = ((PowerManager) com.thinkup.core.common.n.o0n.m().on().getSystemService("power")).isScreenOn();
                } catch (Throwable unused) {
                    zIsScreenOn = true;
                }
                o0nVar.o0n = zIsScreenOn ? "1" : "0";
                o0nVar.oo0 = o0o.o(com.thinkup.core.common.n.o0n.m().on()) ? "1" : "0";
                o0nVar.ooo = str;
                o0nVar.oom = str;
                oo.o(o0nVar);
            }
        });
    }

    public static void o(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        o(str, str2, str3, str4, str5, str6, str7, "", "", "", "", 0);
    }

    public static void o(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i) {
        o0n o0nVar = new o0n("", "");
        if (TextUtils.isEmpty(o0nVar.n)) {
            o0nVar.n = "1004685";
        }
        if (!TextUtils.isEmpty(str)) {
            o0nVar.o00 = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            o0nVar.o0o = str2;
        }
        if (!TextUtils.isEmpty(str3)) {
            o0nVar.o0m = str3;
        }
        if (!TextUtils.isEmpty(str4)) {
            o0nVar.o0n = str4;
        }
        if (!TextUtils.isEmpty(str5)) {
            o0nVar.oo0 = str5;
        }
        if (!TextUtils.isEmpty(str6)) {
            o0nVar.ooo = str6;
        }
        if (!TextUtils.isEmpty(str7)) {
            o0nVar.oom = str7;
        }
        if (!TextUtils.isEmpty(str8)) {
            o0nVar.oon = str8;
        }
        if (!TextUtils.isEmpty(str9)) {
            o0nVar.om0 = str9;
        }
        if (!TextUtils.isEmpty(str10)) {
            o0nVar.omo = str10;
        }
        if (!TextUtils.isEmpty(str11)) {
            o0nVar.omm = str11;
        }
        if (i > 0) {
            o0nVar.on0 = String.valueOf(i);
        }
        o0nVar.omn = "300000001";
        o(o0nVar);
    }

    public static void o(String str, String str2, n0 n0Var, String str3, com.thinkup.core.common.on.o oVar, long j, TUAdRequest tUAdRequest) {
        String string;
        if (oVar != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(oVar.mo().n0n());
            string = sb.toString();
        } else {
            string = null;
        }
        o0n o0nVar = new o0n("4", string);
        o0nVar.n = "1004690";
        o0nVar.o(tUAdRequest);
        o0nVar.o(n0Var);
        o0nVar.o0 = str2;
        o0nVar.oo = str;
        if (n0Var != null) {
            o0nVar.nn = String.valueOf(n0Var.nno());
            o0nVar.m0 = String.valueOf(n0Var.o0no());
            o0nVar.mn = n0Var.o00m();
        }
        if (oVar != null) {
            o0nVar.o(oVar.mo());
        }
        o0nVar.o00 = str3;
        if (oVar != null) {
            o0nVar.o0o = oVar.n0();
            o0nVar.o0m = o0nVar.mno;
            o0nVar.o0n = oVar.mo() != null ? oVar.mo().mon() : "";
        }
        o0nVar.oo0 = "1";
        o0nVar.ooo = String.valueOf(j);
        o(o0nVar);
    }

    public static void o(String str, oom oomVar, String str2, String str3, String str4, int i, int i2, String str5, String str6, boolean z, long j) {
        if (com.thinkup.core.common.n.o0n.m().on() == null) {
            return;
        }
        o(new Runnable() { // from class: com.thinkup.core.common.oo0.oo.3
            final /* synthetic */ String m;
            final /* synthetic */ String m0;
            final /* synthetic */ String mm;
            final /* synthetic */ long mn;
            final /* synthetic */ boolean mo;
            final /* synthetic */ oom n;
            final /* synthetic */ String o;
            final /* synthetic */ String o0;
            final /* synthetic */ int om;
            final /* synthetic */ String on;
            final /* synthetic */ int oo;

            public AnonymousClass3(String str32, String str42, oom oomVar2, String str22, int i3, int i22, String str62, String str52, boolean z2, String str7, long j2) {
                str = str32;
                str = str42;
                oomVar = oomVar2;
                str = str22;
                i = i3;
                i = i22;
                str = str62;
                str = str52;
                z = z2;
                str = str7;
                j = j2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean zIsScreenOn;
                o0n o0nVar = new o0n(str, str);
                o0nVar.n = "1004687";
                com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
                if (mVarM == null || !oo.n(mVarM, o0nVar)) {
                    o0nVar.o(oomVar);
                    o0nVar.o00 = str;
                    o0nVar.o0o = String.valueOf(i);
                    o0nVar.o0m = String.valueOf(i);
                    boolean zO = true;
                    try {
                        zIsScreenOn = ((PowerManager) com.thinkup.core.common.n.o0n.m().on().getSystemService("power")).isScreenOn();
                    } catch (Throwable unused) {
                        zIsScreenOn = true;
                    }
                    boolean zInKeyguardRestrictedInputMode = false;
                    try {
                        KeyguardManager keyguardManager = (KeyguardManager) com.thinkup.core.common.n.o0n.m().on().getSystemService("keyguard");
                        if (keyguardManager != null) {
                            zInKeyguardRestrictedInputMode = keyguardManager.inKeyguardRestrictedInputMode();
                        }
                    } catch (Throwable unused2) {
                    }
                    o0nVar.o0n = (zInKeyguardRestrictedInputMode || !zIsScreenOn) ? (zInKeyguardRestrictedInputMode || zIsScreenOn) ? (zInKeyguardRestrictedInputMode && zIsScreenOn) ? "2" : "3" : "1" : "0";
                    try {
                        zO = o0o.o(com.thinkup.core.common.n.o0n.m().on());
                    } catch (Throwable unused3) {
                    }
                    o0nVar.oo0 = zO ? "1" : "0";
                    o0nVar.ooo = str;
                    o0nVar.oom = str;
                    o0nVar.oon = z ? "1" : "2";
                    if (TextUtils.isEmpty(oo.omo)) {
                        try {
                            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                            long blockSize = statFs.getBlockSize();
                            String unused4 = oo.omo = ((statFs.getAvailableBlocks() * blockSize) / 1048576) + "MB";
                            o0nVar.om0 = oo.omo;
                        } catch (Throwable unused5) {
                        }
                    } else {
                        o0nVar.om0 = oo.omo;
                    }
                    o0nVar.omo = str;
                    o0nVar.omm = String.valueOf(j);
                    oo.o(o0nVar);
                }
            }
        });
    }

    public static void o(String str, String str2, String str3, String str4, String str5) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004688";
        if (!TextUtils.isEmpty(str)) {
            o0nVar.oo = str;
        }
        o0nVar.o00 = str2;
        o0nVar.o0o = str3;
        o0nVar.o0m = str4;
        o0nVar.o0n = str5;
        o(o0nVar);
    }

    public static void o(String str, com.thinkup.core.common.on.n0 n0Var, String str2, String str3, String str4, int i, int i2, long j) {
        if (com.thinkup.core.common.n.o0n.m().on() == null) {
            return;
        }
        o(new Runnable() { // from class: com.thinkup.core.common.oo0.oo.4
            final /* synthetic */ com.thinkup.core.common.on.n0 m;
            final /* synthetic */ int m0;
            final /* synthetic */ String n;
            final /* synthetic */ int o;
            final /* synthetic */ String o0;
            final /* synthetic */ String om;
            final /* synthetic */ long on;
            final /* synthetic */ String oo;

            public AnonymousClass4(int i22, com.thinkup.core.common.on.n0 n0Var2, String str22, String str32, String str5, String str42, long j2, int i3) {
                i = i22;
                n0Var = n0Var2;
                str = str22;
                str = str32;
                str = str5;
                str = str42;
                j = j2;
                i = i3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    o0n o0nVar = new o0n(String.valueOf(i), "");
                    o0nVar.n = "1004691";
                    o0nVar.o(n0Var);
                    com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
                    if (mVarM != null && !mVarM.mno() && mVarM.mo() && !oo.n(mVarM, o0nVar)) {
                        o0nVar.o0 = str;
                        o0nVar.oo = str;
                        o0nVar.o(n0Var);
                        o0nVar.o00 = str;
                        o0nVar.o0o = str;
                        long j2 = j;
                        if (j2 >= 0) {
                            o0nVar.o0m = String.valueOf(j2);
                        }
                        int i3 = i;
                        if (i3 > 0) {
                            o0nVar.o0n = String.valueOf(i3);
                        }
                        com.thinkup.core.common.nm.o0 o0VarM = com.thinkup.core.common.nm.oo.o().m();
                        if (o0VarM != null) {
                            o0nVar.oo0 = String.valueOf(o0VarM.o());
                            o0nVar.ooo = String.valueOf(o0VarM.oo());
                            o0nVar.oom = String.valueOf(o0VarM.om());
                            o0nVar.oon = String.valueOf(o0VarM.m());
                            o0nVar.om0 = String.valueOf(o0VarM.on());
                            o0nVar.omo = String.valueOf(o0VarM.m0());
                            o0nVar.omm = String.valueOf(o0VarM.n());
                            o0nVar.omn = String.valueOf(o0VarM.o0());
                        }
                        o0nVar.on0 = String.valueOf(com.thinkup.core.common.nm.oo.o().oo());
                        oo.o(o0nVar);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static void o(oom oomVar, ooo oooVar) {
        if (oooVar == null || oomVar == null || !(oooVar instanceof nn0)) {
            return;
        }
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004697";
        o0nVar.o(oomVar);
        o0nVar.o00 = oooVar.oom();
        o0nVar.o0o = oooVar.oon();
        o0nVar.o0m = ((nn0) oooVar).oo0m();
        o(o0nVar);
    }

    public static void o(String str, String str2, com.thinkup.core.common.on.n0 n0Var, String str3, String str4, n0 n0Var2, boolean z, String str5, String str6, String str7) {
        o0n o0nVar = new o0n(str3, "");
        o0nVar.n = "1004693";
        o0nVar.o(n0Var);
        o0nVar.o0 = str4;
        o0nVar.oo = str;
        if (n0Var2 != null) {
            o0nVar.m0 = String.valueOf(n0Var2.o0no());
            o0nVar.nn = String.valueOf(n0Var2.nno());
            o0nVar.mn = n0Var2.o00m();
        }
        o0nVar.o00 = z ? "1" : "2";
        o0nVar.o0o = str5;
        o0nVar.o0m = str6;
        if (n0Var2 != null) {
            o0nVar.o0n = n0Var2.omo() == 1 ? "1" : "2";
        }
        o0nVar.oo0 = str2;
        o0nVar.ooo = str7;
        o(o0nVar);
    }

    public static void o(String str, String str2, n0 n0Var, com.thinkup.core.common.on.n0 n0Var2, boolean z, boolean z2, boolean z3, String str3, String str4, String str5) {
        o0n o0nVar = new o0n(null, "");
        o0nVar.n = "1004694";
        o0nVar.o(n0Var2);
        o0nVar.o(n0Var);
        o0nVar.o0 = str3;
        o0nVar.oo = str;
        if (n0Var != null) {
            o0nVar.m0 = String.valueOf(n0Var.o0no());
            o0nVar.nn = String.valueOf(n0Var.nno());
            o0nVar.mn = n0Var.o00m();
        }
        o0nVar.n0 = str5;
        o0nVar.o00 = z ? "1" : "0";
        o0nVar.o0o = z3 ? "1" : "0";
        o0nVar.o0m = z2 ? "1" : "0";
        o0nVar.o0n = str2;
        o0nVar.oo0 = str4;
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, n0 n0Var2, String str, String str2, String str3, String str4, String str5) {
        o0n o0nVar = new o0n(null, str);
        o0nVar.n = "1004695";
        o0nVar.o(n0Var);
        if (n0Var2 != null) {
            o0nVar.mn = n0Var2.o00m();
        }
        o0nVar.o00 = str;
        o0nVar.o0o = str2;
        o0nVar.o0m = str3;
        o0nVar.o0n = str4;
        o0nVar.oo0 = str5;
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, n0 n0Var2, String str, String str2, String str3, int i) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004696";
        o0nVar.o(n0Var);
        if (n0Var2 != null) {
            o0nVar.mn = n0Var2.o00m();
        }
        o0nVar.o00 = str;
        o0nVar.o0o = str2;
        o0nVar.o0m = str3;
        o0nVar.o0n = String.valueOf(i);
        o(o0nVar);
    }

    public static void o(oom oomVar, ooo oooVar, int i, boolean z) {
        if (oomVar == null || oooVar == null) {
            return;
        }
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004698";
        o0nVar.o(oomVar);
        o0nVar.o00 = oooVar.oom();
        o0nVar.o0o = oooVar.oon();
        o0nVar.o0m = oooVar instanceof com.thinkup.core.common.on.o00 ? ((com.thinkup.core.common.on.o00) oooVar).oo0m() : "";
        o0nVar.o0n = String.valueOf(oomVar.mm);
        o0nVar.oo0 = String.valueOf(oomVar.o);
        o0nVar.ooo = String.valueOf(i);
        o0nVar.oom = String.valueOf(oomVar.n0);
        if (i != 5) {
            o0nVar.oon = z ? "1" : "2";
        }
        o(o0nVar);
    }

    public static void o(oom oomVar, ooo oooVar, boolean z, int i, int i2, long j, long j2) {
        if (oomVar == null || oooVar == null) {
            return;
        }
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004699";
        o0nVar.o(oomVar);
        o0nVar.o00 = z ? "2" : "1";
        o0nVar.o0o = String.valueOf(i);
        o0nVar.o0m = String.valueOf(j);
        o0nVar.o0n = String.valueOf(j2);
        o0nVar.oo0 = String.valueOf(oomVar.mm);
        o0nVar.ooo = String.valueOf(i2);
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            com.thinkup.core.common.on.o00 o00Var = (com.thinkup.core.common.on.o00) oooVar;
            o0nVar.oom = String.valueOf(o00Var.oo0m());
            o0nVar.oon = String.valueOf(o00Var.oom());
        }
        o(o0nVar);
    }

    public static void o(oom oomVar, int i, String str, JSONArray jSONArray, String str2, int i2) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004700";
        o0nVar.o(oomVar);
        o0nVar.o00 = str;
        o0nVar.o0o = String.valueOf(i);
        o0nVar.o0m = jSONArray != null ? jSONArray.toString() : "";
        o0nVar.o0n = str2;
        o0nVar.oo0 = String.valueOf(i2);
        o(o0nVar);
    }

    public static void o(String str, com.thinkup.core.common.on.n0 n0Var, String str2, Object obj, String str3) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004701";
        o0nVar.o(n0Var);
        o0nVar.oo = str;
        o0nVar.m0 = String.valueOf(n0Var.no0());
        o0nVar.nn = String.valueOf(n0Var.oom0());
        o0nVar.o00 = n0Var.oon0();
        o0nVar.o0o = String.valueOf(n0Var.n0n());
        o0nVar.o0m = n0Var.mon();
        o0nVar.o0n = String.valueOf(n0Var.non());
        o0nVar.oo0 = str2;
        o0nVar.ooo = obj != null ? obj.toString() : "";
        if (!TextUtils.isEmpty(str3)) {
            o0nVar.oom = str3;
        }
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, com.thinkup.core.o0.om omVar, String str, double d, String str2, double d2, String str3) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004702";
        o0nVar.o(n0Var);
        o0nVar.o00 = n0Var.oon0();
        o0nVar.o0o = omVar.o() == 1 ? "1" : "2";
        o0nVar.o0m = String.valueOf(omVar.m());
        o0nVar.o0n = String.valueOf(omVar.n());
        o0nVar.oo0 = String.valueOf(omVar.o0());
        o0nVar.ooo = String.valueOf(omVar.om());
        o0nVar.oom = String.valueOf(omVar.oo());
        o0nVar.oon = str;
        o0nVar.om0 = String.valueOf(d);
        o0nVar.omo = str2;
        o0nVar.omm = String.valueOf(d2);
        if (!TextUtils.isEmpty(str3)) {
            o0nVar.omn = str3;
        }
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.o00 o00Var, oom oomVar, String str, nmm nmmVar, boolean z, int i) {
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), "66");
        o0nVar.n = "1004704";
        o0nVar.o(oomVar);
        o0nVar.o00 = o00Var != null ? o00Var.oom() : "";
        o0nVar.o0o = "2";
        o0nVar.o0m = String.valueOf(oomVar.mm);
        if (!TextUtils.isEmpty(str)) {
            o0nVar.o0n = str;
        }
        o0nVar.oo0 = String.valueOf(nmmVar.m - nmmVar.o);
        o0nVar.ooo = String.valueOf(nmmVar.n - nmmVar.o);
        if (o00Var != null) {
            o0nVar.oom = o00Var.on() == 1 ? "1" : "0";
        } else {
            o0nVar.oom = "0";
        }
        o0nVar.oon = String.valueOf(nmmVar.o());
        o0nVar.om0 = oomVar.o0o ? "1" : "0";
        o0nVar.omo = String.valueOf(nmmVar.m - nmmVar.n);
        o0nVar.omm = z ? "1" : "0";
        if (nmmVar.om > 0 && nmmVar.on > 0) {
            o0nVar.omn = String.valueOf(nmmVar.m());
        }
        o0nVar.on0 = String.valueOf(i);
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, String str, String str2, String str3, String str4, String str5) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004705";
        o0nVar.o(n0Var);
        o0nVar.o00 = String.valueOf(n0Var.n0n());
        o0nVar.o0o = n0Var.mon();
        o0nVar.o0m = str4;
        o0nVar.o0n = str5;
        o0nVar.oo0 = str;
        o0nVar.ooo = str2;
        o0nVar.oom = str3;
        o(o0nVar);
    }

    public static void o(oom oomVar, ooo oooVar, int i, String str) {
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004706";
        o0nVar.o(oomVar);
        o0nVar.o00 = String.valueOf(oomVar.om);
        o0nVar.o0o = oomVar.n;
        o0nVar.o0m = String.valueOf(oomVar.mm);
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            com.thinkup.core.common.on.o00 o00Var = (com.thinkup.core.common.on.o00) oooVar;
            o0nVar.o0n = o00Var.oo0m();
            o0nVar.oo0 = o00Var.oom();
        }
        o0nVar.ooo = String.valueOf(i);
        o0nVar.oom = str;
        o(o0nVar);
    }

    public static void o(oom oomVar, ooo oooVar, int i, long j, long j2, long j3, long j4) {
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004707";
        o0nVar.o(oomVar);
        o0nVar.o00 = String.valueOf(oomVar.om);
        o0nVar.o0o = oomVar.n;
        o0nVar.o0m = String.valueOf(oomVar.mm);
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            com.thinkup.core.common.on.o00 o00Var = (com.thinkup.core.common.on.o00) oooVar;
            o0nVar.o0n = o00Var.oo0m();
            o0nVar.oo0 = o00Var.oom();
        }
        o0nVar.ooo = String.valueOf(i);
        o0nVar.oom = String.valueOf(j);
        o0nVar.oon = String.format("%.2f", Double.valueOf((j2 / 1024.0d) / 1024.0d));
        o0nVar.om0 = String.valueOf(j3);
        o0nVar.omo = String.format("%.2f", Double.valueOf((j4 / 1024.0d) / 1024.0d));
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, String str, String str2, int i) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004709";
        o0nVar.o(n0Var);
        o0nVar.o00 = String.valueOf(n0Var.n0n());
        o0nVar.o0o = n0Var.mon();
        o0nVar.o0m = n0Var.oon0();
        o0nVar.o0n = str;
        o0nVar.oo0 = str2;
        o0nVar.ooo = String.valueOf(i);
        o0nVar.oom = "1";
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, String str, String str2, boolean z) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004710";
        o0nVar.o(n0Var);
        o0nVar.o00 = String.valueOf(n0Var.n0n());
        o0nVar.o0o = n0Var.mon();
        o0nVar.o0m = str;
        o0nVar.o0n = str2;
        o0nVar.oo0 = z ? "1" : "2";
        o(o0nVar);
    }

    public static void o(String str, oom oomVar, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i, int i2) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004713";
        o0nVar.o0 = str;
        o0nVar.oo = str2;
        o0nVar.o(oomVar);
        o0nVar.o00 = str3;
        o0nVar.o0o = str4;
        o0nVar.o0m = str5;
        o0nVar.o0n = str6;
        o0nVar.oo0 = str7;
        o0nVar.ooo = String.valueOf(j);
        o0nVar.oom = String.valueOf(i);
        o0nVar.oon = String.valueOf(i2);
        o(o0nVar);
    }

    public static void o(String str, String str2, o0mm o0mmVar, Double d, Double d2, com.thinkup.core.m.n.o oVar) {
        String strValueOf;
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004716";
        o0nVar.o(o0mmVar);
        o0nVar.o0 = str;
        o0nVar.oo = str2;
        o0nVar.o00 = String.valueOf(o0mmVar.n0());
        o0nVar.o0o = o0mmVar.onn();
        String strO = "";
        o0nVar.o0m = d != null ? String.valueOf(d) : "";
        if (d2 == null) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(d2);
        }
        o0nVar.o0n = strValueOf;
        if (oVar != null) {
            strO = oVar.o();
        }
        o0nVar.oo0 = strO;
        o(o0nVar);
    }

    public static void o(oom oomVar, String str, String str2, String str3, String str4, long j, String str5, String str6, String str7, String str8, String str9, String str10) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004715";
        o0nVar.o(oomVar);
        o0nVar.o00 = str;
        o0nVar.o0o = str2;
        o0nVar.o0m = str3;
        o0nVar.o0n = str4;
        o0nVar.oo0 = String.valueOf(j);
        o0nVar.ooo = str5;
        o0nVar.oom = str6;
        o0nVar.oon = str7;
        o0nVar.om0 = str8;
        o0nVar.omo = str9;
        o0nVar.omm = str10;
        o(o0nVar);
    }

    private static void o(String str, int i, int i2, int i3) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004717";
        o0nVar.o00 = str;
        o0nVar.o0o = String.valueOf(i);
        o0nVar.o0m = String.valueOf(i2);
        o0nVar.o0n = String.valueOf(i3);
        o(o0nVar);
    }

    public static void o(ooo oooVar, oom oomVar, int i) {
        o(oooVar, oomVar, i, false, 0, "", 0, oooVar.o0m() != null ? oooVar.o0m().oono() : 1);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, String str, String str2, String str3) {
        o0n o0nVar = new o0n(null, str);
        o0nVar.n = "1004718";
        o0nVar.o(n0Var);
        o0nVar.o00 = str;
        o0nVar.o0o = str2;
        o0nVar.o0m = str3;
        o(o0nVar);
    }

    public static void o(ooo oooVar, oom oomVar, int i, boolean z, int i2, String str, int i3, int i4) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004719";
        o0nVar.o(oomVar);
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            com.thinkup.core.common.on.o00 o00Var = (com.thinkup.core.common.on.o00) oooVar;
            o0nVar.o00 = o00Var.oo0m();
            o0nVar.o0o = o00Var.oom();
        }
        o0nVar.o0m = z ? "2" : "1";
        if (i2 > 0) {
            o0nVar.o0n = String.valueOf(i2);
            if (!TextUtils.isEmpty(str)) {
                o0nVar.oo0 = str;
            }
            if (i3 > 0) {
                o0nVar.ooo = String.valueOf(i3);
            }
        } else {
            o0nVar.o0n = "1";
        }
        o0nVar.oom = String.valueOf(oomVar.mm);
        if (oooVar != null && oooVar.o0m() != null) {
            o0nVar.oon = oooVar.o0m().mmo();
        }
        o0nVar.om0 = String.valueOf(i);
        o0nVar.omo = String.valueOf(i4);
        o(o0nVar);
    }

    public static void o(oom oomVar, int i, ooo oooVar, long j, long j2) {
        o0n o0nVar = new o0n(String.valueOf(i), null);
        o0nVar.n = "1004721";
        o0nVar.o(oomVar);
        o0nVar.o00 = String.valueOf(j);
        o0nVar.o0o = String.valueOf(j2);
        if (oooVar != null) {
            if (!TextUtils.isEmpty(oooVar.mn0())) {
                o0nVar.o0m = oooVar.mn0();
            }
            o0nVar.o0n = oooVar.m0o();
            o0nVar.oo0 = oooVar.oom();
            if (oooVar instanceof com.thinkup.core.common.on.o00) {
                o0nVar.ooo = ((com.thinkup.core.common.on.o00) oooVar).oo0m();
            }
        }
        o0nVar.oom = String.valueOf(i);
        o(o0nVar);
    }

    public static void o(String str, n0 n0Var, int i, int i2, int i3, TUAdRequest tUAdRequest) {
        o0n o0nVar = new o0n("4", null);
        o0nVar.n = "1004722";
        o0nVar.oo = str;
        o0nVar.o(tUAdRequest);
        o0nVar.o(n0Var);
        if (n0Var != null) {
            o0nVar.mn = n0Var.o00m();
            o0nVar.m0 = String.valueOf(n0Var.o0no());
            o0nVar.nn = String.valueOf(n0Var.nno());
        }
        o0nVar.o00 = String.valueOf(i);
        o0nVar.o0o = String.valueOf(i3);
        o0nVar.o0m = String.valueOf(i2);
        o(o0nVar);
    }

    public static void o(String str, String str2, String str3, double d, String str4, String str5, String str6) {
        o0n o0nVar = new o0n(str3, null);
        o0nVar.n = "1004724";
        o0nVar.oo = str;
        o0nVar.o0 = str2;
        o0nVar.o00 = String.valueOf(System.currentTimeMillis());
        o0nVar.o0o = str3;
        o0nVar.o0m = String.valueOf(d);
        o0nVar.o0n = str4;
        o0nVar.oo0 = str5;
        o0nVar.ooo = str6;
        o(o0nVar);
    }

    public static void o(String str, String str2, String str3, int i, long j, long j2, long j3, long j4, long j5) {
        o0n o0nVar = new o0n(null, "2");
        o0nVar.n = "1004725";
        o0nVar.o00 = str;
        o0nVar.o0o = str3;
        o0nVar.o0m = str2;
        o0nVar.o0n = String.valueOf(i);
        o0nVar.oo0 = String.valueOf(j3);
        o0nVar.ooo = String.valueOf(j4);
        o0nVar.oom = String.valueOf(j);
        o0nVar.oon = String.valueOf(j2);
        o0nVar.om0 = String.valueOf(j5);
        o(o0nVar);
    }

    public static void o(oom oomVar, String str, String str2, String str3, String str4, int i) {
        o0n o0nVar = new o0n(null, "66");
        o0nVar.n = "1004735";
        o0nVar.o(oomVar);
        o0nVar.o00 = str;
        o0nVar.o0o = str2;
        o0nVar.o0m = str3;
        o0nVar.o0n = str4;
        o0nVar.oo0 = String.valueOf(i);
        o(o0nVar);
    }

    public static void o(String str, String str2) {
        boolean zIsEmpty = str.isEmpty();
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004729";
        o0nVar.o00 = Build.MANUFACTURER;
        o0nVar.o0o = !zIsEmpty ? "1" : "2";
        if (!zIsEmpty) {
            o0nVar.o0m = str;
        } else {
            o0nVar.o0n = str2;
        }
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.mm.oo ooVar, boolean z, com.thinkup.core.common.on.n0 n0Var, long j, boolean z2, String str, TUBaseAdAdapter tUBaseAdAdapter) {
        com.thinkup.core.common.ooo.m.m.o().n(new Runnable() { // from class: com.thinkup.core.common.oo0.oo.5
            final /* synthetic */ int m = 1;
            final /* synthetic */ com.thinkup.core.common.mm.oo m0;
            final /* synthetic */ long n;
            final /* synthetic */ boolean o0;
            final /* synthetic */ TUBaseAdAdapter om;
            final /* synthetic */ boolean on;
            final /* synthetic */ String oo;

            public AnonymousClass5(long j2, boolean z22, String str2, TUBaseAdAdapter tUBaseAdAdapter2, boolean z3, com.thinkup.core.common.mm.oo ooVar2) {
                j = j2;
                z = z22;
                str = str2;
                tUBaseAdAdapter = tUBaseAdAdapter2;
                z = z3;
                ooVar = ooVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                Map<String, Object> networkInfoMap;
                o0n o0nVar = new o0n(n0Var.oon0(), "2");
                o0nVar.n = "1004730";
                o0nVar.o(n0Var);
                o0nVar.o00 = n0Var.mon();
                o0nVar.o0o = String.valueOf(n0Var.nm0());
                o0nVar.o0m = String.valueOf(n0Var.n0n());
                o0nVar.o0n = String.valueOf(this.m);
                o0nVar.oo0 = String.valueOf(j);
                o0nVar.ooo = z ? "1" : "2";
                o0nVar.oom = str;
                TUBaseAdAdapter tUBaseAdAdapter2 = tUBaseAdAdapter;
                if (tUBaseAdAdapter2 == null || (networkInfoMap = tUBaseAdAdapter2.getNetworkInfoMap()) == null) {
                    string = "";
                } else {
                    try {
                        string = new JSONObject(networkInfoMap).toString();
                    } catch (Throwable unused) {
                    }
                }
                o0nVar.oon = string;
                o0nVar.om0 = z ? "1" : "2";
                com.thinkup.core.common.mm.oo ooVar2 = ooVar;
                if (ooVar2 instanceof com.thinkup.core.common.o00.oo) {
                    com.thinkup.core.common.o00.oo ooVar22 = (com.thinkup.core.common.o00.oo) ooVar2;
                    o0nVar.omo = String.valueOf(ooVar22.o());
                    String strM = ooVar22.m();
                    if (!TextUtils.isEmpty(strM)) {
                        o0nVar.omm = strM;
                    }
                }
                noo nooVarO0oo = n0Var.o0oo();
                if (nooVarO0oo != null) {
                    if (!TextUtils.isEmpty(nooVarO0oo.m())) {
                        o0nVar.omn = nooVarO0oo.m();
                    }
                    if (!TextUtils.isEmpty(nooVarO0oo.n())) {
                        o0nVar.on0 = nooVarO0oo.n();
                    }
                }
                oo.o(o0nVar);
            }
        }, 13);
    }

    public static void o(String str, String str2, oom oomVar, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, boolean z, boolean z2, String str18, String str19, String str20) {
        o0n o0nVar = new o0n(null, "66");
        o0nVar.n = "1004731";
        o0nVar.o0 = str;
        o0nVar.oo = str2;
        o0nVar.o(oomVar);
        o0nVar.o00 = str3;
        o0nVar.o0o = str4;
        o0nVar.o0m = str6;
        o0nVar.o0n = str7;
        o0nVar.oo0 = str8;
        o0nVar.ooo = str9;
        o0nVar.oom = str10;
        o0nVar.oon = str11;
        o0nVar.om0 = str12;
        o0nVar.omo = str5;
        o0nVar.omm = String.valueOf(i);
        o0nVar.omn = str13;
        o0nVar.on0 = str14;
        o0nVar.ono = str15;
        o0nVar.onm = str16;
        o0nVar.onn = str17;
        o0nVar.m00 = z ? "2" : "1";
        o0nVar.m0o = z2 ? "1" : "2";
        o0nVar.m0m = str18;
        o0nVar.m0n = str19;
        o0nVar.mo0 = str20;
        o(o0nVar);
    }

    public static void o(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004738";
        o0nVar.o00 = str;
        o0nVar.o0o = str2;
        o0nVar.o0m = str3;
        o0nVar.o0n = str4;
        o0nVar.oo0 = str5;
        o0nVar.ooo = str6;
        o0nVar.oom = String.valueOf(SystemClock.elapsedRealtime() - j);
        o(o0nVar);
    }

    public static void o(oom oomVar, ooo oooVar, long j, boolean z, long j2, int i) {
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), "66");
        o0nVar.n = "1004733";
        o0nVar.o(oomVar);
        oon oonVar = oomVar.nn;
        if (oonVar != null) {
            o0nVar.o00 = oonVar.onm0() == 2 ? "1" : "2";
            o0nVar.ooo = String.valueOf(oomVar.nn.onmo());
            o0nVar.oom = String.valueOf(oomVar.nn.onmm());
            o0nVar.om0 = String.valueOf(oomVar.nn.onmn());
            o0nVar.omo = String.valueOf(oomVar.nn.nn());
        }
        o0nVar.o0o = String.valueOf(j);
        o0nVar.o0m = String.valueOf(System.currentTimeMillis() - j);
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            o0nVar.o0n = ((com.thinkup.core.common.on.o00) oooVar).oo0m();
            o0nVar.oo0 = oooVar.oom();
        }
        o0nVar.oon = z ? "1" : "2";
        o0nVar.omm = String.valueOf(j2);
        o0nVar.omn = String.valueOf(i);
        o(o0nVar);
    }

    public static void o(oom oomVar, ooo oooVar, int i, int i2, int i3, boolean z, boolean z2) {
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), "66");
        o0nVar.n = "1004736";
        o0nVar.o(oomVar);
        o0nVar.o00 = String.valueOf(oomVar.mm);
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            o0nVar.o0o = ((com.thinkup.core.common.on.o00) oooVar).oo0m();
            o0nVar.o0m = oooVar.oom();
        }
        o0nVar.o0n = 1 == ((nn0) oooVar).oom0() ? "2" : "1";
        oon oonVar = oomVar.nn;
        if (oonVar != null) {
            o0nVar.oo0 = oonVar.mnn() == 1 ? "1" : "2";
        }
        o0nVar.ooo = i == 1 ? "2" : "1";
        o0nVar.oom = i2 == 1 ? "2" : "1";
        o0nVar.oon = String.valueOf(i3);
        o0nVar.om0 = z ? "1" : "2";
        o0nVar.omo = z2 ? "1" : "2";
        o(o0nVar);
    }

    public static void o(oom oomVar, ooo oooVar, String str) {
        if (oomVar == null || oooVar == null) {
            return;
        }
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), "66");
        o0nVar.n = "1004737";
        o0nVar.o(oomVar);
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            com.thinkup.core.common.on.o00 o00Var = (com.thinkup.core.common.on.o00) oooVar;
            o0nVar.o00 = String.valueOf(o00Var.oo0m());
            o0nVar.o0o = String.valueOf(o00Var.oom());
        }
        o0nVar.o0m = oooVar.nnn();
        o0nVar.o0n = oooVar.o000();
        o0nVar.oo0 = oooVar.o00o();
        o0nVar.ooo = str;
        o0nVar.oom = String.valueOf(oomVar.mm);
        o(o0nVar);
    }

    public static void o(long j, long j2) {
        o0n o0nVar = new o0n("", "");
        o0nVar.n = "1004742";
        o0nVar.o00 = String.valueOf(j);
        o0nVar.o0o = "0";
        o0nVar.o0m = String.valueOf(j2);
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, String str, boolean z) {
        if (n0Var == null) {
            return;
        }
        o0n o0nVar = new o0n(n0Var.oon0(), String.valueOf(n0Var.n0n()));
        o0nVar.n = "1004744";
        o0nVar.o(n0Var);
        o0nVar.o00 = String.valueOf(n0Var.n0n());
        o0nVar.o0o = n0Var.mon();
        o0nVar.o0m = String.valueOf(n0Var.oon0());
        o0nVar.o0n = z ? "1" : "2";
        o0nVar.oo0 = str;
        o0nVar.ooo = com.thinkup.core.common.n.o0n.m().n0o() ? "1" : "2";
        o0nVar.oom = com.thinkup.core.common.n.m.n().o();
        o(o0nVar);
    }

    public static void o(int i) {
        o0n o0nVar = new o0n("", "");
        o0nVar.n = "1004739";
        o0nVar.o00 = String.valueOf(i);
        o(o0nVar);
    }

    public static void o(String str, com.thinkup.core.common.on.n0 n0Var, boolean z, String str2) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004740";
        o0nVar.o(n0Var);
        o0nVar.o00 = str;
        o0nVar.o0m = z ? "1" : "2";
        if (n0Var != null) {
            o0nVar.o0o = String.valueOf(n0Var.n0n());
            o0nVar.o0n = String.valueOf(n0Var.nm0());
            o0nVar.oo0 = n0Var.mon();
        }
        o0nVar.ooo = str2;
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, String str) {
        if (n0Var != null) {
            o0n o0nVar = new o0n(n0Var.oon0(), String.valueOf(n0Var.n0n()));
            o0nVar.n = "1004741";
            o0nVar.o(n0Var);
            o0nVar.o00 = n0Var.mon();
            o0nVar.o0o = "2";
            o0nVar.o0m = String.valueOf(n0Var.n0n());
            o0nVar.o0n = n0Var.oon0();
            o0nVar.oo0 = String.valueOf(n0Var.nm0());
            o0nVar.ooo = str;
            o(o0nVar);
        }
    }

    public static void o(ooo oooVar, oom oomVar, int i, int i2) {
        if (oooVar == null || oomVar == null) {
            return;
        }
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004747";
        o0nVar.o(oomVar);
        o0nVar.o00 = oooVar.oom();
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            o0nVar.o0o = ((com.thinkup.core.common.on.o00) oooVar).oo0m();
        }
        o0nVar.o0m = String.valueOf(i);
        if (i2 > 0) {
            o0nVar.o0n = String.valueOf(i2);
        }
        o0nVar.oo0 = String.valueOf(oooVar.moo());
        o0nVar.ooo = oooVar.m0o();
        o0nVar.oom = oooVar.m0m();
        o(o0nVar);
    }

    public static void o(ooo oooVar, oom oomVar, int i, boolean z, int i2, String str) {
        if (oooVar == null || oomVar == null) {
            return;
        }
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004748";
        o0nVar.o(oomVar);
        o0nVar.o00 = oooVar.oom();
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            o0nVar.o0o = ((com.thinkup.core.common.on.o00) oooVar).oo0m();
        }
        if (TextUtils.isEmpty(str)) {
            o0nVar.o0m = oooVar.m0o();
        } else {
            o0nVar.o0m = str;
        }
        o0nVar.o0n = oooVar.m0m();
        o0nVar.oo0 = String.valueOf(i);
        if (i != 1 && z) {
            o0nVar.ooo = z ? "1" : "2";
        }
        if (i == 3 && i2 > 0) {
            o0nVar.oom = String.valueOf(i2);
        }
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.om omVar, com.thinkup.core.common.on.n0 n0Var) {
        if (omVar == null || n0Var == null) {
            return;
        }
        o0n o0nVar = new o0n(n0Var.oon0(), null);
        o0nVar.n = "1004753";
        o0nVar.o(n0Var);
        o0nVar.o00 = String.valueOf(omVar.mo());
        o0nVar.o0o = String.valueOf(omVar.o());
        o0nVar.o0m = String.valueOf(omVar.m());
        o0nVar.o0n = String.valueOf(omVar.n());
        o0nVar.oo0 = String.valueOf(omVar.o0());
        o0nVar.ooo = String.valueOf(omVar.oo());
        o0nVar.oom = String.valueOf(omVar.om());
        o0nVar.oon = String.valueOf(omVar.on());
        o0nVar.om0 = String.valueOf(omVar.m0());
        o0nVar.omo = String.valueOf(n0Var.o00m());
        omVar.m0();
        omVar.o();
        o(o0nVar);
    }

    public static void o(ooo oooVar, oom oomVar, boolean z, boolean z2) {
        String string;
        if (oooVar == null || oomVar == null) {
            return;
        }
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004751";
        o0nVar.o(oomVar);
        o0nVar.o00 = oooVar.oom();
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            o0nVar.o0o = ((com.thinkup.core.common.on.o00) oooVar).oo0m();
        }
        oon oonVar = oomVar.nn;
        if (oonVar != null) {
            o0nVar.o0m = String.valueOf(oonVar.m000());
            o0nVar.ooo = String.valueOf(oomVar.nn.ooon());
            if (oomVar.nn.ooon() == 2) {
                string = String.valueOf(oomVar.nn.oomm());
            } else if (oomVar.nn.oomo() != null) {
                string = oomVar.nn.oomo().toString();
            } else {
                string = "";
            }
            o0nVar.oom = string;
            o0nVar.oon = String.valueOf(oomVar.nn.m00o());
        }
        o0nVar.o0n = z ? "1" : "2";
        o0nVar.oo0 = z2 ? "1" : "2";
        o(o0nVar);
    }

    public static void o(ooo oooVar, oom oomVar, String str, String str2, List<Boolean> list, int i, boolean z) {
        if (oooVar == null || oomVar == null) {
            return;
        }
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004756";
        o0nVar.o(oomVar);
        o0nVar.o00 = oooVar.oom();
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            o0nVar.o0o = ((com.thinkup.core.common.on.o00) oooVar).oo0m();
        }
        o0nVar.o0m = str;
        o0nVar.o0n = str2;
        o0nVar.oo0 = String.valueOf(oomVar.mm);
        o0nVar.oom = String.valueOf(i);
        if (list != null && list.size() == 5) {
            Boolean bool = list.get(0);
            Boolean bool2 = list.get(1);
            Boolean bool3 = list.get(2);
            Boolean bool4 = list.get(3);
            Boolean bool5 = list.get(4);
            if (bool != null) {
                o0nVar.oon = bool.booleanValue() ? "1" : "2";
            }
            if (bool2 != null) {
                o0nVar.om0 = bool2.booleanValue() ? "1" : "2";
            }
            if (bool3 != null) {
                o0nVar.omo = bool3.booleanValue() ? "1" : "2";
            }
            if (bool4 != null) {
                o0nVar.omm = bool4.booleanValue() ? "1" : "2";
            }
            if (bool5 != null) {
                o0nVar.omn = bool5.booleanValue() ? "1" : "2";
            }
        }
        o0nVar.on0 = z ? "1" : "2";
        o(o0nVar);
    }

    public static void o(int i, int i2, int i3, long j) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004758";
        o0nVar.o00 = String.valueOf(i);
        o0nVar.o0o = String.valueOf(i2);
        o0nVar.o0m = String.valueOf(i3);
        o0nVar.o0n = String.valueOf(j);
        o(o0nVar);
    }

    public static void o(oom oomVar, ooo oooVar, String str, String str2) {
        o(oomVar, oooVar, str, str2, true, "", "");
    }

    public static void o(oom oomVar, ooo oooVar, String str, String str2, boolean z, String str3, String str4) {
        if (oomVar == null || oooVar == null) {
            return;
        }
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), "66");
        o0nVar.n = "1004743";
        o0nVar.o0 = oomVar.o0;
        o0nVar.oo = oomVar.m;
        o0nVar.o(oomVar);
        o0nVar.o00 = str;
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            com.thinkup.core.common.on.o00 o00Var = (com.thinkup.core.common.on.o00) oooVar;
            o0nVar.o0o = String.valueOf(o00Var.oo0m());
            o0nVar.o0m = String.valueOf(o00Var.oom());
        }
        o0nVar.o0n = String.valueOf(oomVar.mm);
        o0nVar.oo0 = str2;
        o0nVar.ooo = z ? "1" : "2";
        o0nVar.oom = str3;
        o0nVar.oon = str4;
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, int i) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004759";
        o0nVar.o(n0Var);
        o0nVar.o00 = i == 7 ? "1" : "2";
        o(o0nVar);
    }

    public static void o(oom oomVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        o0n o0nVarO = o0n.o(str);
        o0nVarO.o(oomVar);
        o(o0nVarO);
    }

    public static void o(ooo oooVar, oom oomVar, long j, long j2) {
        o(oooVar, oomVar, true, j, 0, "", j2);
    }

    public static void o(ooo oooVar, oom oomVar, boolean z, long j, int i, String str, long j2) {
        String string;
        String string2;
        if (oooVar == null || oomVar == null) {
            return;
        }
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004761";
        o0nVar.o(oomVar);
        o0nVar.o00 = oooVar.oom();
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            o0nVar.o0o = ((com.thinkup.core.common.on.o00) oooVar).oo0m();
        }
        o0nVar.o0m = z ? "1" : "2";
        o0nVar.o0n = String.valueOf(j);
        o0nVar.oo0 = oooVar.o00m();
        String string3 = "";
        if (oooVar.o0m() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(oooVar.o0m().m0on());
            string = sb.toString();
        } else {
            string = "";
        }
        o0nVar.ooo = string;
        if (oooVar.o0m() != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(oooVar.o0m().m0oo());
            string2 = sb2.toString();
        } else {
            string2 = "";
        }
        o0nVar.oom = string2;
        if (oooVar.o0m() != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(oooVar.o0m().m0om());
            string3 = sb3.toString();
        }
        o0nVar.oon = string3;
        if (!z) {
            o0nVar.om0 = String.valueOf(i);
            o0nVar.omo = str;
        }
        if (j2 > 0) {
            o0nVar.omm = String.valueOf(j2);
        }
        o(o0nVar);
    }

    public static void o(ooo oooVar, oom oomVar, int i, long j, String str, long j2, long j3, long j4, long j5, long j6) {
        String string;
        String string2;
        if (oooVar == null || oomVar == null) {
            return;
        }
        o0n o0nVar = new o0n(String.valueOf(oomVar.mm), String.valueOf(oomVar.om));
        o0nVar.n = "1004762";
        o0nVar.o(oomVar);
        o0nVar.o00 = oooVar.oom();
        if (oooVar instanceof com.thinkup.core.common.on.o00) {
            o0nVar.o0o = ((com.thinkup.core.common.on.o00) oooVar).oo0m();
        }
        o0nVar.o0m = String.valueOf(i);
        o0nVar.o0n = String.valueOf(j);
        o0nVar.oo0 = oooVar.o00m();
        String string3 = "";
        if (oooVar.o0m() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(oooVar.o0m().m0on());
            string = sb.toString();
        } else {
            string = "";
        }
        o0nVar.ooo = string;
        if (oooVar.o0m() != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(oooVar.o0m().m0oo());
            string2 = sb2.toString();
        } else {
            string2 = "";
        }
        o0nVar.oom = string2;
        if (oooVar.o0m() != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(oooVar.o0m().m0om());
            string3 = sb3.toString();
        }
        o0nVar.oon = string3;
        o0nVar.om0 = str;
        o0nVar.omo = String.valueOf(j2);
        o0nVar.omm = String.valueOf(j3);
        o0nVar.omn = String.valueOf(j4);
        o0nVar.on0 = String.valueOf(j5);
        o0nVar.ono = String.valueOf(j6);
        o(o0nVar);
    }

    public static void o(int i, String str, String str2) {
        o0n o0nVar = new o0n("", "");
        o0nVar.n = "1004765";
        o0nVar.o00 = String.valueOf(i);
        o0nVar.o0o = str;
        o0nVar.o0m = str2;
        o(o0nVar);
    }

    public static void o(com.thinkup.core.common.n0.m.o oVar) {
        if (oVar == null) {
            return;
        }
        o0n o0nVar = new o0n("", "");
        o0nVar.n = "1004766";
        o0nVar.o00 = oVar.o();
        o0nVar.o0o = String.valueOf(oVar.m());
        o0nVar.o0m = String.valueOf(oVar.n());
        o0nVar.o0n = String.valueOf(oVar.om());
        o0nVar.oo0 = String.valueOf(oVar.on());
        o0nVar.ooo = String.valueOf(oVar.o0());
        o0nVar.oom = String.valueOf(oVar.oo());
        o0nVar.oon = oVar.mo();
        o0nVar.om0 = String.valueOf(oVar.mm());
        o0nVar.omo = oVar.n0();
        o0nVar.omm = oVar.no();
        o0nVar.omn = oVar.nm();
        o0nVar.ono = String.valueOf(oVar.o0o());
        Context contextOn = com.thinkup.core.common.n.o0n.m().on();
        if (contextOn != null) {
            o0nVar.on0 = o0o.o(contextOn) ? "1" : "0";
        }
        o(o0nVar);
    }

    public static void o(int i, int i2, String str, long j) {
        o0n o0nVar = new o0n(null, null);
        o0nVar.n = "1004769";
        try {
            o0nVar.o00 = Build.MANUFACTURER;
        } catch (Throwable unused) {
        }
        o0nVar.o0o = String.valueOf(i);
        o0nVar.o0m = String.valueOf(i2);
        if (!TextUtils.isEmpty(str)) {
            o0nVar.o0n = str;
        }
        o0nVar.oo0 = String.valueOf(j);
        o(o0nVar);
    }

    public static void o(o0n o0nVar) {
        if (o0nVar == null || com.thinkup.core.common.n.o0n.m().on() == null) {
            return;
        }
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.oo0.oo.6
            public AnonymousClass6() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean zO;
                try {
                    if (TextUtils.isEmpty(o0nVar.om)) {
                        o0nVar.om = com.thinkup.core.common.n.o0n.m().o0m();
                    }
                    if (!TextUtils.isEmpty(o0nVar.oo)) {
                        o0nVar.on = com.thinkup.core.common.n.o0n.m().on(o0nVar.oo);
                        oo.n(o0nVar);
                        if (TUAdxSetting.getInstance().isAdxNetworkMode(o0nVar.oo)) {
                            o0nVar.no0 = 1;
                        }
                    }
                    o0nVar.mm = String.valueOf(System.currentTimeMillis());
                    com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
                    if (mVarM != null) {
                        zO = oo.o(o0nVar, mVarM);
                        if (oo.n(mVarM, o0nVar)) {
                            return;
                        }
                        if (oo.m(mVarM, o0nVar)) {
                            om.o(com.thinkup.core.common.n.o0n.m().on()).o(o0nVar, zO);
                            return;
                        }
                    } else {
                        zO = false;
                    }
                    o0.o().o(o0nVar, zO);
                } catch (Throwable unused) {
                }
            }
        }, 8);
    }

    public static void o(String str) {
        o(new Runnable() { // from class: com.thinkup.core.common.oo0.oo.7
            final /* synthetic */ String o;

            public AnonymousClass7(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                o0n o0nVarO = o0n.o(str);
                if (TextUtils.isEmpty(o0nVarO.n)) {
                    return;
                }
                oo.o(o0nVarO);
            }
        });
    }

    private static void o(Runnable runnable) {
        com.thinkup.core.common.ooo.m.m.o().m(runnable, 13);
    }

    private static String o(AdError adError, int i, String str, int i2) {
        com.thinkup.core.common.oom.o.m.n nVar;
        m0o m0oVarO;
        if (i2 == 0 && (nVar = (com.thinkup.core.common.oom.o.m.n) com.thinkup.core.common.oom.o.o.o0.o(str, com.thinkup.core.common.oom.o.m.n.class)) != null && adError != null && (m0oVarO = nVar.o()) != null && m0oVarO.oo() != null) {
            return com.thinkup.core.common.oom.o.o0.o.o(adError.getPlatformCode() + "," + adError.getPlatformMSG(), m0oVarO.oo().get(Integer.valueOf(i)));
        }
        return "";
    }

    public static /* synthetic */ boolean o(o0n o0nVar, com.thinkup.core.o0.m mVar) {
        Map<String, String> mapOm;
        if ("1004742".equals(o0nVar.n)) {
            return true;
        }
        if (!TextUtils.isEmpty(o0nVar.n) && !TextUtils.isEmpty(o0nVar.mno) && !TextUtils.isEmpty(o0nVar.mn0) && (mapOm = mVar.om(o0nVar.n)) != null) {
            if (mapOm.containsKey("0")) {
                String str = mapOm.get("0");
                return !TextUtils.isEmpty(str) && str.contains(o0nVar.mn0);
            }
            if (mapOm.containsKey(o0nVar.mno)) {
                String str2 = mapOm.get(o0nVar.mno);
                if (!TextUtils.isEmpty(str2) && str2.contains(o0nVar.mn0)) {
                    return true;
                }
            }
        }
        return false;
    }
}
