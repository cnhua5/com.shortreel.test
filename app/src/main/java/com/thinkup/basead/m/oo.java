package com.thinkup.basead.m;

import android.content.Context;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.nmn;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.o00;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public final class oo {
    public static boolean m(ooo oooVar) {
        return oooVar != null && oooVar.nm();
    }

    private static boolean m0(ooo oooVar, oom oomVar) {
        if (oooVar != null && oomVar != null) {
            String strValueOf = String.valueOf(oomVar.mm);
            strValueOf.getClass();
            if (strValueOf.equals("4") && (oooVar instanceof nn0)) {
                boolean z = 1 == ((nn0) oooVar).oom0();
                if (oomVar.nn.omn() == 1 && ((!z && oomVar.nn.onno() == 2) || (z && oomVar.nn.onnm() == 2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean n(ooo oooVar, oom oomVar) {
        oon oonVar;
        if (oomVar != null && (oonVar = oomVar.nn) != null) {
            String strValueOf = String.valueOf(oonVar.onm());
            strValueOf.getClass();
            switch (strValueOf) {
                case "0":
                case "2":
                case "4":
                    if (oooVar != null && oooVar.mom()) {
                        return true;
                    }
                    break;
                default:
                    return false;
            }
        }
        return false;
    }

    public static int o(Context context, ooo oooVar) {
        int iMoo = oooVar.moo();
        return (iMoo == 1 || iMoo == 4) ? o0o.o(context, "myoffer_cta_install_now", "string") : o0o.o(context, "myoffer_cta_learn_more", "string");
    }

    public static int o0(ooo oooVar, oom oomVar) {
        if ((!(oooVar instanceof o00) || TextUtils.isEmpty(((o00) oooVar).o0())) && oooVar != null && oomVar != null) {
            boolean zMom = oooVar.mom();
            boolean z = (TextUtils.isEmpty(oooVar.on0()) && TextUtils.isEmpty(oooVar.o0((ooo) oooVar.o0m()))) ? false : true;
            int iO00n = oooVar.o00n();
            if (iO00n == 3) {
                return zMom ? 7 : 8;
            }
            if (iO00n == 2) {
                return zMom ? 6 : 5;
            }
            if (zMom && z) {
                return 3;
            }
            if (zMom) {
                return 2;
            }
            if (z) {
                return 1;
            }
        }
        return 0;
    }

    public static int om(ooo oooVar, oom oomVar) {
        oon oonVar;
        boolean z = false;
        if (oomVar == null || (oonVar = oomVar.nn) == null || oooVar == null) {
            return 0;
        }
        int i = oomVar.mm;
        int i2 = 4;
        if ((i == 3 || i == 4) && oonVar.oo0n()) {
            return 0;
        }
        String strM0m = oooVar.m0m();
        if (oomVar.nn.m00n() == 1) {
            boolean zIsEmpty = TextUtils.isEmpty(strM0m);
            int i3 = zIsEmpty ? 2 : 1;
            boolean z2 = !zIsEmpty;
            if (!zIsEmpty && !strM0m.startsWith(ProxyConfig.MATCH_HTTP)) {
                z2 = false;
                i3 = 3;
            }
            if (!z2 || oooVar.moo() == 2 || oooVar.moo() == 3) {
                i2 = i3;
                z = z2;
            }
            if (z && TextUtils.isEmpty(oooVar.m0o())) {
                return 5;
            }
            return i2;
        }
        return 0;
    }

    private static boolean on(ooo oooVar, oom oomVar) {
        if (oomVar != null && oooVar != null) {
            String strValueOf = String.valueOf(oomVar.mm);
            strValueOf.getClass();
            if (!strValueOf.equals("1")) {
                if (strValueOf.equals("3")) {
                    return o(oooVar, oomVar);
                }
                return false;
            }
            if (!TextUtils.isEmpty(oooVar.onn())) {
                return true;
            }
        }
        return false;
    }

    public static boolean oo(ooo oooVar, oom oomVar) {
        if (oooVar != null && oomVar != null) {
            String strValueOf = String.valueOf(oomVar.mm);
            strValueOf.getClass();
            if (strValueOf.equals("3") && !o(oooVar, oomVar)) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(ooo oooVar, oom oomVar) {
        if (oooVar != null && oomVar != null) {
            String strValueOf = String.valueOf(oomVar.mm);
            strValueOf.getClass();
            if (strValueOf.equals("4") && oomVar.nn.oo00() > 0 && (!TextUtils.isEmpty(oooVar.on0()) || !TextUtils.isEmpty(oooVar.omm()))) {
                return true;
            }
        }
        return false;
    }

    public static boolean n(ooo oooVar) {
        if (oooVar == null) {
            return false;
        }
        if (oooVar.oo0() != 42) {
            return (oooVar instanceof nmn) && ((nmn) oooVar).o0() == 42;
        }
        return true;
    }

    public static int o(Context context, int i) {
        return (i == 1 || i == 4) ? o0o.o(context, "myoffer_shake_full_title_download_type", "string") : o0o.o(context, "myoffer_shake_full_title", "string");
    }

    public static boolean o(ooo oooVar) {
        return (TextUtils.isEmpty(oooVar.omm()) && TextUtils.isEmpty(oooVar.om0()) && TextUtils.isEmpty(oooVar.omo())) ? false : true;
    }

    public static boolean o(ooo oooVar, oom oomVar) {
        if (oooVar != null && oomVar != null) {
            String strValueOf = String.valueOf(oomVar.mm);
            strValueOf.getClass();
            switch (strValueOf) {
                case "0":
                case "2":
                case "4":
                    if (!oooVar.nm() && oooVar.mom() && com.thinkup.basead.m.n.o0.o(oooVar, oomVar.nn)) {
                        return true;
                    }
                    break;
                case "1":
                    return true;
                case "3":
                    return oooVar.mo0() == 1 && oooVar.mom();
                default:
                    return false;
            }
        }
        return false;
    }

    public static boolean o(oom oomVar) {
        return (oomVar == null || oomVar.nn == null || o0n.m().n("sensor_deny") || !com.thinkup.core.express.n.o.o().m() || oomVar.nn.mnn() != 1) ? false : true;
    }

    public static int o(oom oomVar, Context context) {
        if (oomVar == null) {
            return 1;
        }
        oon oonVar = oomVar.nn;
        if (oonVar != null && oomVar.mm == 4) {
            return oonVar.omn();
        }
        return no.om(context);
    }
}
