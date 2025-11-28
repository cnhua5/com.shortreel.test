package com.thinkup.core.common.oo0;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n0.o0.o0;
import com.thinkup.core.common.n0.o0o;
import com.thinkup.core.common.n0.oom;
import com.thinkup.core.common.no;
import com.thinkup.core.common.o00;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0mo;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.oon;
import com.thinkup.core.common.ooo;
import com.thinkup.core.common.ooo.moo;
import com.thinkup.core.o0.nm;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public class n extends no<com.thinkup.core.common.on.no> {
    private static volatile n on;

    /* renamed from: com.thinkup.core.common.oo0.n$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ o0mo m;
        final /* synthetic */ o0mm n;
        final /* synthetic */ int o;
        final /* synthetic */ long o0;

        public AnonymousClass1(int i, o0mo o0moVar, o0mm o0mmVar, long j) {
            i = i;
            o0moVar = o0moVar;
            o0mmVar = o0mmVar;
            j = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.common.on.no noVarO = n.o(n.this, i, o0moVar, o0mmVar, j);
            if (noVarO == null) {
                return;
            }
            n.super.o((n) noVarO, n.m(i, o0moVar));
        }
    }

    private n(Context context) {
        super(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.thinkup.core.common.on.no m(int r20, com.thinkup.core.common.on.o0mo r21, com.thinkup.core.common.on.o0mm r22, long r23) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.oo0.n.m(int, com.thinkup.core.common.on.o0mo, com.thinkup.core.common.on.o0mm, long):com.thinkup.core.common.on.no");
    }

    private static boolean n(int i, o0mo o0moVar) {
        if (!(o0moVar instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) o0moVar;
        if (n0Var.n0n() == 67) {
            return true;
        }
        if (n0Var.n0n() == 0 || TextUtils.isEmpty(o0moVar.oon0())) {
            return false;
        }
        if (!TextUtils.isEmpty(n0Var.o0mm()) || !TextUtils.isEmpty(n0Var.o0mn())) {
            return true;
        }
        Map<String, String> mapO = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00()).o(i);
        if (mapO != null) {
            if (mapO.containsKey("0")) {
                String str = mapO.get("0");
                return !TextUtils.isEmpty(str) && str.contains(o0moVar.oon0());
            }
            if (mapO.containsKey(String.valueOf(n0Var.n0n()))) {
                String str2 = mapO.get(String.valueOf(n0Var.n0n()));
                if (!TextUtils.isEmpty(str2) && str2.contains(o0moVar.oon0())) {
                    return true;
                }
            }
        }
        return false;
    }

    private static void o0(int i, o0mo o0moVar) {
        if (4 == i && (o0moVar instanceof n0)) {
            o00.o();
            o00.o((n0) o0moVar);
        }
    }

    private static void oo(int i, o0mo o0moVar) {
        if (o0moVar instanceof n0) {
            if (i == 4) {
                n0 n0Var = (n0) o0moVar;
                n0Var.no();
                ooo.o().m(o0moVar.oomm(), o0moVar.oomn(), n0Var.mon());
            } else if (i == 6) {
                ((n0) o0moVar).nm();
            } else if (i == 10) {
                n0 n0Var2 = (n0) o0moVar;
                com.thinkup.core.common.oo.o(o0moVar.oo00(), com.thinkup.core.common.oo.n, n0Var2);
                o(o0moVar);
                oo.m(n0Var2, 1);
            } else if (i == 21) {
                o0n.m().mno();
            }
            m.o().o(i, (n0) o0moVar);
        }
    }

    public static n o(Context context) {
        if (on == null) {
            synchronized (n.class) {
                try {
                    if (on == null) {
                        on = new n(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return on;
    }

    public final void o(int i, o0mo o0moVar) {
        o(i, o0moVar, null, -1L);
    }

    public final void o(int i, o0mo o0moVar, o0mm o0mmVar) {
        o(i, o0moVar, o0mmVar, -1L);
    }

    public final void o(int i, o0mo o0moVar, o0mm o0mmVar, long j) {
        if (o0moVar == null) {
            return;
        }
        synchronized (o0moVar) {
            o(i, o0mmVar, true);
            oo(i, o0moVar);
        }
        Handler handler = this.oo;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.thinkup.core.common.oo0.n.1
                final /* synthetic */ o0mo m;
                final /* synthetic */ o0mm n;
                final /* synthetic */ int o;
                final /* synthetic */ long o0;

                public AnonymousClass1(int i2, o0mo o0moVar2, o0mm o0mmVar2, long j2) {
                    i = i2;
                    o0moVar = o0moVar2;
                    o0mmVar = o0mmVar2;
                    j = j2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    com.thinkup.core.common.on.no noVarO = n.o(n.this, i, o0moVar, o0mmVar, j);
                    if (noVarO == null) {
                        return;
                    }
                    n.super.o((n) noVarO, n.m(i, o0moVar));
                }
            });
        }
    }

    private static void n(int i, o0mo o0moVar, o0mm o0mmVar) {
        if (i == 4) {
            if (o0moVar instanceof n0) {
                if (o0mmVar != null) {
                    n0 n0Var = (n0) o0moVar;
                    com.thinkup.core.n.o.o().o(n0Var, o0mmVar);
                    if (o0mmVar.n00() && o0mmVar.ooom() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                        n0Var.oo(o0mmVar.ooom());
                    }
                }
                n0 n0Var2 = (n0) o0moVar;
                if (n0Var2.mo() == 2) {
                    oon.o().o(o0moVar.oomm(), n0Var2.o());
                }
                com.thinkup.core.common.o0.o().o(o0moVar.oomm(), o0moVar.oomn(), n0Var2.mon());
            }
            com.thinkup.core.n.m.o().o(o0moVar, o0mmVar);
        }
    }

    private static void o(int i, o0mm o0mmVar, boolean z) {
        if (o0mmVar != null) {
            int iN0 = o0mmVar.n0();
            if (z) {
                if (iN0 == 79 || (iN0 == 50 && o0mmVar.ono0() == 1)) {
                    o(i, o0mmVar);
                    return;
                }
                return;
            }
            if (iN0 == 79) {
                return;
            }
            if (iN0 == 50 && o0mmVar.ono0() == 1) {
                return;
            }
            o(i, o0mmVar);
        }
    }

    private static void o(int i, o0mm o0mmVar) {
        if (i == 13) {
            on0 on0VarN0o = o0mmVar != null ? o0mmVar.n0o() : null;
            if (on0VarN0o != null) {
                com.thinkup.core.m.o0.n.o(on0VarN0o, o0mmVar, 1);
            }
        }
    }

    private static boolean o(int i, o0mo o0moVar, com.thinkup.core.o0.m mVar) {
        if (o0n.m().omm()) {
            return true;
        }
        String strO0nm = mVar.o0nm();
        if (!TextUtils.isEmpty(strO0nm) && (o0moVar instanceof n0)) {
            try {
                JSONArray jSONArray = new JSONArray(strO0nm);
                int length = jSONArray.length();
                String strValueOf = String.valueOf(((n0) o0moVar).n0n());
                for (int i2 = 0; i2 < length; i2++) {
                    if (TextUtils.equals(strValueOf, jSONArray.optString(i2))) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        Map<String, String> mapO0n0 = mVar.o0n0();
        if (mapO0n0 != null && mapO0n0.containsKey(String.valueOf(i))) {
            String str = mapO0n0.get(String.valueOf(i));
            if (!TextUtils.isEmpty(str)) {
                String strOon0 = o0moVar.oon0();
                if (TextUtils.isEmpty(strOon0) || str.contains(strOon0)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.thinkup.core.common.no
    public final void o(List<com.thinkup.core.common.on.no> list) {
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00());
        if (mVarM != null) {
            int iM0o = mVarM.m0o();
            if (iM0o == 1) {
                com.thinkup.core.common.n0.o0.om omVar = new com.thinkup.core.common.n0.o0.om(list);
                omVar.o(1, mVarM.m00());
                omVar.o((o0.o) null);
                return;
            } else {
                if (iM0o != 2) {
                    new oom(this.o0, mVarM.m0o(), list).o(0, (o0o) null);
                    return;
                }
                new oom(this.o0, mVarM.m0o(), list).o(0, (o0o) null);
                com.thinkup.core.common.n0.o0.om omVar2 = new com.thinkup.core.common.n0.o0.om(list);
                omVar2.o(2, mVarM.m00());
                omVar2.o((o0.o) null);
                return;
            }
        }
        new oom(this.o0, 0, list).o(0, (o0o) null);
    }

    private void m(int i, o0mo o0moVar, o0mm o0mmVar) {
        n0 n0Var;
        String strOomm;
        com.thinkup.core.o0.n0 n0VarO;
        List<String> listMno;
        List<com.thinkup.core.common.on.o> listO;
        on0 on0VarN0o;
        if (i == 4) {
            on0 on0VarN0o2 = o0mmVar != null ? o0mmVar.n0o() : null;
            if (on0VarN0o2 != null) {
                com.thinkup.core.m.o0.n.o(on0VarN0o2, true, on0VarN0o2.getSortPrice(), true, false);
            }
            if (!(o0moVar instanceof n0) || (n0VarO = nm.o(this.o0).o((strOomm = (n0Var = (n0) o0moVar).oomm()))) == null || (listMno = n0VarO.mno()) == null || listMno.size() == 0 || (listO = com.thinkup.core.common.o.o().o(strOomm)) == null) {
                return;
            }
            for (com.thinkup.core.common.on.o oVar : listO) {
                if (oVar != null && oVar.n() == 0) {
                    n0 n0VarMo = oVar.mo();
                    o0mm unitGroupInfo = oVar.oo().getUnitGroupInfo();
                    boolean zO0n = (!moo.m(unitGroupInfo) || unitGroupInfo.n0o() == null) ? false : unitGroupInfo.n0o().o0n();
                    if (listMno.contains(String.valueOf(unitGroupInfo.n0())) && !TextUtils.equals(n0Var.om0(), n0VarMo.om0()) && (on0VarN0o = unitGroupInfo.n0o()) != null) {
                        com.thinkup.core.m.o0.n.o(on0VarN0o, false, com.thinkup.core.common.ooo.o00.o(o0mmVar), n0Var.mo0() == 1, zO0n);
                    }
                }
            }
        }
    }

    private void o(n0 n0Var, o0mm o0mmVar) {
        List<String> listMno;
        List<com.thinkup.core.common.on.o> listO;
        on0 on0VarN0o;
        String strOomm = n0Var.oomm();
        com.thinkup.core.o0.n0 n0VarO = nm.o(this.o0).o(strOomm);
        if (n0VarO == null || (listMno = n0VarO.mno()) == null || listMno.size() == 0 || (listO = com.thinkup.core.common.o.o().o(strOomm)) == null) {
            return;
        }
        for (com.thinkup.core.common.on.o oVar : listO) {
            if (oVar != null && oVar.n() == 0) {
                n0 n0VarMo = oVar.mo();
                o0mm unitGroupInfo = oVar.oo().getUnitGroupInfo();
                boolean zO0n = (!moo.m(unitGroupInfo) || unitGroupInfo.n0o() == null) ? false : unitGroupInfo.n0o().o0n();
                if (listMno.contains(String.valueOf(unitGroupInfo.n0())) && !TextUtils.equals(n0Var.om0(), n0VarMo.om0()) && (on0VarN0o = unitGroupInfo.n0o()) != null) {
                    com.thinkup.core.m.o0.n.o(on0VarN0o, false, com.thinkup.core.common.ooo.o00.o(o0mmVar), n0Var.mo0() == 1, zO0n);
                }
            }
        }
    }

    public static /* synthetic */ boolean m(int i, o0mo o0moVar) {
        if (o0moVar instanceof n0) {
            n0 n0Var = (n0) o0moVar;
            if (n0Var.n0n() == 67) {
                return true;
            }
            if (n0Var.n0n() != 0 && !TextUtils.isEmpty(o0moVar.oon0())) {
                if (!TextUtils.isEmpty(n0Var.o0mm()) || !TextUtils.isEmpty(n0Var.o0mn())) {
                    return true;
                }
                Map<String, String> mapO = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00()).o(i);
                if (mapO != null) {
                    if (mapO.containsKey("0")) {
                        String str = mapO.get("0");
                        return !TextUtils.isEmpty(str) && str.contains(o0moVar.oon0());
                    }
                    if (mapO.containsKey(String.valueOf(n0Var.n0n()))) {
                        String str2 = mapO.get(String.valueOf(n0Var.n0n()));
                        return !TextUtils.isEmpty(str2) && str2.contains(o0moVar.oon0());
                    }
                }
            }
        }
        return false;
    }

    private static void o(o0mo o0moVar) {
        if (o0moVar instanceof n0) {
            oo.m((n0) o0moVar);
        }
    }

    public static /* synthetic */ com.thinkup.core.common.on.no o(n nVar, int i, o0mo o0moVar, o0mm o0mmVar, long j) {
        n0 n0Var;
        String strOomm;
        com.thinkup.core.o0.n0 n0VarO;
        List<String> listMno;
        List<com.thinkup.core.common.on.o> listO;
        on0 on0VarN0o;
        o(i, o0mmVar, false);
        if (i == 4) {
            on0 on0VarN0o2 = o0mmVar != null ? o0mmVar.n0o() : null;
            if (on0VarN0o2 != null) {
                com.thinkup.core.m.o0.n.o(on0VarN0o2, true, on0VarN0o2.getSortPrice(), true, false);
            }
            if ((o0moVar instanceof n0) && (n0VarO = nm.o(nVar.o0).o((strOomm = (n0Var = (n0) o0moVar).oomm()))) != null && (listMno = n0VarO.mno()) != null && listMno.size() != 0 && (listO = com.thinkup.core.common.o.o().o(strOomm)) != null) {
                for (com.thinkup.core.common.on.o oVar : listO) {
                    if (oVar != null && oVar.n() == 0) {
                        n0 n0VarMo = oVar.mo();
                        o0mm unitGroupInfo = oVar.oo().getUnitGroupInfo();
                        boolean zO0n = (!moo.m(unitGroupInfo) || unitGroupInfo.n0o() == null) ? false : unitGroupInfo.n0o().o0n();
                        if (listMno.contains(String.valueOf(unitGroupInfo.n0())) && !TextUtils.equals(n0Var.om0(), n0VarMo.om0()) && (on0VarN0o = unitGroupInfo.n0o()) != null) {
                            com.thinkup.core.m.o0.n.o(on0VarN0o, false, com.thinkup.core.common.ooo.o00.o(o0mmVar), n0Var.mo0() == 1, zO0n);
                        }
                    }
                }
            }
        }
        if (i == 4) {
            if (o0moVar instanceof n0) {
                if (o0mmVar != null) {
                    n0 n0Var2 = (n0) o0moVar;
                    com.thinkup.core.n.o.o().o(n0Var2, o0mmVar);
                    if (o0mmVar.n00() && o0mmVar.ooom() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                        n0Var2.oo(o0mmVar.ooom());
                    }
                }
                n0 n0Var3 = (n0) o0moVar;
                if (n0Var3.mo() == 2) {
                    oon.o().o(o0moVar.oomm(), n0Var3.o());
                }
                com.thinkup.core.common.o0.o().o(o0moVar.oomm(), o0moVar.oomn(), n0Var3.mon());
            }
            com.thinkup.core.n.m.o().o(o0moVar, o0mmVar);
        }
        if (i == 6 && (o0moVar instanceof n0)) {
            com.thinkup.core.common.o0.o().m(o0moVar.oomm(), o0moVar.oomn(), ((n0) o0moVar).mon());
        }
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00());
        com.thinkup.core.common.on.no noVar = new com.thinkup.core.common.on.no();
        noVar.o = i;
        noVar.m = o0moVar;
        noVar.n = j > 0 ? j : System.currentTimeMillis();
        com.thinkup.core.common.o0o.o(o0n.m().on()).o(i, noVar, mVarM);
        if (4 == i && (o0moVar instanceof n0)) {
            o00.o();
            o00.o((n0) o0moVar);
        }
        if (o(i, o0moVar, mVarM)) {
            return null;
        }
        return noVar;
    }
}
