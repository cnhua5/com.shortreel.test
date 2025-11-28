package com.thinkup.basead.m;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n0.o0o;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.nno;
import com.thinkup.core.common.on.o00;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public final class m {
    public static final int m = 2;
    public static final int m0 = 8;
    public static final int m00 = 32;
    public static final int m0m = 34;
    public static final int m0n = 35;
    public static final int m0o = 33;
    public static final int mm = 10;
    public static final int mn = 11;
    public static final int mo = 9;
    public static final int mo0 = 36;
    public static final int n = 3;
    public static final int n0 = 12;
    public static final int nm = 14;
    public static final int nn = 15;
    public static final int no = 13;
    public static final int o = 1;
    public static final int o0 = 4;
    public static final int o00 = 16;
    public static final int o0m = 18;
    public static final int o0n = 19;
    public static final int o0o = 17;
    public static final int om = 6;
    public static final int om0 = 24;
    public static final int omm = 26;
    public static final int omn = 27;
    public static final int omo = 25;
    public static final int on = 7;
    public static final int on0 = 28;
    public static final int onm = 30;
    public static final int onn = 31;
    public static final int ono = 29;
    public static final int oo = 5;
    public static final int oo0 = 20;
    public static final int oom = 22;
    public static final int oon = 23;
    public static final int ooo = 21;

    /* renamed from: com.thinkup.basead.m.m$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context m;

        public AnonymousClass1(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (oooVar instanceof nn0) {
                m0.o(context).o();
                m0.o(context).o(oooVar.oom(), oooVar);
            }
        }
    }

    /* renamed from: com.thinkup.basead.m.m$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ ooo m;
        final /* synthetic */ com.thinkup.basead.o0.mm n;
        final /* synthetic */ int o;

        public AnonymousClass2(int i, ooo oooVar, com.thinkup.basead.o0.mm mmVar) {
            i = i;
            oooVar = oooVar;
            mmVar = mmVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Thread.currentThread().getName();
            ooo oooVar = oooVar;
            if (oooVar instanceof n0o) {
                n0o n0oVar = (n0o) oooVar;
                boolean zO = oooVar.o0m() != null ? m.o(i, oooVar.o0m()) : false;
                if (i == 8) {
                    String strOo = n0oVar.oo();
                    if (!TextUtils.isEmpty(strOo)) {
                        new com.thinkup.basead.mo.n(strOo, mmVar.m, zO).o(0, (o0o) null);
                    }
                }
                com.thinkup.basead.mo.m mVar = new com.thinkup.basead.mo.m(i, n0oVar, mmVar.m);
                if (!TextUtils.isEmpty(mVar.nm())) {
                    mVar.o(mmVar.o0);
                    mVar.o(0, (o0o) null);
                }
            } else {
                mm.o(i, (nn0) oooVar, mmVar);
            }
            if (i == 21) {
                ooo oooVar2 = oooVar;
                if (oooVar2 instanceof o00) {
                    o00 o00Var = (o00) oooVar2;
                    if (o00Var.om() == 1) {
                        if (!com.thinkup.core.common.ooo.o0o.o(o0n.m().on().getApplicationContext(), o00Var.m0n())) {
                            o00Var.oo0n();
                            o00Var.m0n();
                        } else {
                            o00Var.oo0n();
                            o00Var.m0n();
                            com.thinkup.core.common.o.o0.o().n(o00Var);
                        }
                    }
                }
            }
        }
    }

    public static boolean o(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.o0.oo ooVar, String str, com.thinkup.core.common.mm.m mVar) {
        try {
            o0m o0mVarN = o0n.m().n();
            String str2 = (ooVar == null || TextUtils.isEmpty(ooVar.n)) ? "" : ooVar.n;
            if (o0mVarN != null && o0mVarN.o()) {
                Context applicationContext = context.getApplicationContext();
                o0mVarN.handleOfferClick(applicationContext, oomVar, oooVar, str, str2, new Runnable() { // from class: com.thinkup.basead.m.m.1
                    final /* synthetic */ Context m;

                    public AnonymousClass1(Context applicationContext2) {
                        context = applicationContext2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (oooVar instanceof nn0) {
                            m0.o(context).o();
                            m0.o(context).o(oooVar.oom(), oooVar);
                        }
                    }
                }, mVar);
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static void o(int i, ooo oooVar, @NonNull com.thinkup.basead.o0.mm mmVar) {
        if (oooVar.n()) {
            return;
        }
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.basead.m.m.2
            final /* synthetic */ ooo m;
            final /* synthetic */ com.thinkup.basead.o0.mm n;
            final /* synthetic */ int o;

            public AnonymousClass2(int i2, ooo oooVar2, com.thinkup.basead.o0.mm mmVar2) {
                i = i2;
                oooVar = oooVar2;
                mmVar = mmVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Thread.currentThread().getName();
                ooo oooVar2 = oooVar;
                if (oooVar2 instanceof n0o) {
                    n0o n0oVar = (n0o) oooVar2;
                    boolean zO = oooVar2.o0m() != null ? m.o(i, oooVar.o0m()) : false;
                    if (i == 8) {
                        String strOo = n0oVar.oo();
                        if (!TextUtils.isEmpty(strOo)) {
                            new com.thinkup.basead.mo.n(strOo, mmVar.m, zO).o(0, (o0o) null);
                        }
                    }
                    com.thinkup.basead.mo.m mVar = new com.thinkup.basead.mo.m(i, n0oVar, mmVar.m);
                    if (!TextUtils.isEmpty(mVar.nm())) {
                        mVar.o(mmVar.o0);
                        mVar.o(0, (o0o) null);
                    }
                } else {
                    mm.o(i, (nn0) oooVar2, mmVar);
                }
                if (i == 21) {
                    ooo oooVar22 = oooVar;
                    if (oooVar22 instanceof o00) {
                        o00 o00Var = (o00) oooVar22;
                        if (o00Var.om() == 1) {
                            if (!com.thinkup.core.common.ooo.o0o.o(o0n.m().on().getApplicationContext(), o00Var.m0n())) {
                                o00Var.oo0n();
                                o00Var.m0n();
                            } else {
                                o00Var.oo0n();
                                o00Var.m0n();
                                com.thinkup.core.common.o.o0.o().n(o00Var);
                            }
                        }
                    }
                }
            }
        }, 2);
    }

    public static boolean o(int i, oon oonVar) {
        return (i == 9 || i == 14) ? oonVar.nm() == 1 : oonVar.no() == 1;
    }

    private static boolean o(ooo oooVar, oon oonVar) {
        if (oooVar instanceof o00) {
            return (oonVar instanceof nno) && ((nno) oonVar).m() == 1;
        }
        if ((oooVar instanceof n0o) && ((n0o) oooVar).o0() == 1) {
            return true;
        }
        return false;
    }

    public static boolean o(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                context.getPackageManager().getApplicationInfo(str, 8192);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean o(Context context, ooo oooVar) {
        if (!TextUtils.isEmpty(oooVar.m0o()) && com.thinkup.core.basead.o.n.o(context, oooVar.m0o(), oooVar.o0n0())) {
            return true;
        }
        if (TextUtils.isEmpty(oooVar.m0n())) {
            return false;
        }
        return com.thinkup.core.basead.o.n.m(context, oooVar.m0n());
    }

    private static void o(ooo oooVar) {
        if (oooVar instanceof o00) {
            o00 o00Var = (o00) oooVar;
            if (o00Var.om() == 1) {
                if (com.thinkup.core.common.ooo.o0o.o(o0n.m().on().getApplicationContext(), o00Var.m0n())) {
                    o00Var.oo0n();
                    o00Var.m0n();
                    com.thinkup.core.common.o.o0.o().n(o00Var);
                } else {
                    o00Var.oo0n();
                    o00Var.m0n();
                }
            }
        }
    }
}
