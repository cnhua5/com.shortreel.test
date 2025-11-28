package com.thinkup.core.common;

import android.content.Context;
import android.util.Log;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.basead.adx.api.TUAdxSetting;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.mmm;
import com.thinkup.core.common.on.o0n0;
import com.thinkup.core.common.on.oo00;
import com.thinkup.core.common.ooo.on0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class nm {
    String m;
    String o;
    private List<com.thinkup.core.common.n.o> oo;
    private final String n = nm.class.getSimpleName();
    private final Object o0 = new Object();
    private com.thinkup.core.common.n.o om = new com.thinkup.core.common.n.o() { // from class: com.thinkup.core.common.nm.1
        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.common.n.o
        public final void onAdLoadFail(AdError adError) {
            synchronized (nm.this.o0) {
                try {
                    Iterator it = nm.this.oo.iterator();
                    while (it.hasNext()) {
                        com.thinkup.core.common.n.o oVar = (com.thinkup.core.common.n.o) it.next();
                        if (oVar != null) {
                            nm nmVar = nm.this;
                            on0.o(nmVar.o, String.valueOf(nmVar.m), mo.o0m.m00, mo.o0m.nm, "returned no eligible ads from any mediated networks. [listener:" + oVar.toString() + "]");
                            oVar.onAdLoadFail(adError);
                            it.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.thinkup.core.common.n.o
        public final void onAdLoaded() {
            synchronized (nm.this.o0) {
                try {
                    if (nm.this.oo != null) {
                        Iterator it = nm.this.oo.iterator();
                        while (it.hasNext()) {
                            com.thinkup.core.common.n.o oVar = (com.thinkup.core.common.n.o) it.next();
                            if (oVar != null) {
                                nm nmVar = nm.this;
                                on0.o(nmVar.o, String.valueOf(nmVar.m), mo.o0m.m00, mo.o0m.no, "[listener:" + oVar.toString() + "]");
                                oVar.onAdLoaded();
                                it.remove();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* renamed from: com.thinkup.core.common.nm$1 */
    public class AnonymousClass1 implements com.thinkup.core.common.n.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.common.n.o
        public final void onAdLoadFail(AdError adError) {
            synchronized (nm.this.o0) {
                try {
                    Iterator it = nm.this.oo.iterator();
                    while (it.hasNext()) {
                        com.thinkup.core.common.n.o oVar = (com.thinkup.core.common.n.o) it.next();
                        if (oVar != null) {
                            nm nmVar = nm.this;
                            on0.o(nmVar.o, String.valueOf(nmVar.m), mo.o0m.m00, mo.o0m.nm, "returned no eligible ads from any mediated networks. [listener:" + oVar.toString() + "]");
                            oVar.onAdLoadFail(adError);
                            it.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.thinkup.core.common.n.o
        public final void onAdLoaded() {
            synchronized (nm.this.o0) {
                try {
                    if (nm.this.oo != null) {
                        Iterator it = nm.this.oo.iterator();
                        while (it.hasNext()) {
                            com.thinkup.core.common.n.o oVar = (com.thinkup.core.common.n.o) it.next();
                            if (oVar != null) {
                                nm nmVar = nm.this;
                                on0.o(nmVar.o, String.valueOf(nmVar.m), mo.o0m.m00, mo.o0m.no, "[listener:" + oVar.toString() + "]");
                                oVar.onAdLoaded();
                                it.remove();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: com.thinkup.core.common.nm$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ om m;
        final /* synthetic */ mmm o;

        public AnonymousClass2(mmm mmmVar, om omVar) {
            mmmVar = mmmVar;
            omVar = omVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            mmm mmmVarN = mmmVar.n();
            mmmVarN.n = 8;
            mmmVarN.oo = null;
            mmmVarN.o0 = null;
            om omVar = omVar;
            Context contextOn = com.thinkup.core.common.n.o0n.m().on();
            nm nmVar = nm.this;
            omVar.o(contextOn, nmVar.m, nmVar.o, mmmVarN, (com.thinkup.core.common.n.o) null);
        }
    }

    private void o(String str, String str2) {
        this.o = str;
        this.m = str2;
    }

    public final void m(com.thinkup.core.common.n.o oVar) {
        synchronized (this.o0) {
            try {
                List<com.thinkup.core.common.n.o> list = this.oo;
                if (list == null) {
                    return;
                }
                list.remove(oVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(com.thinkup.core.common.n.o oVar) {
        synchronized (this.o0) {
            try {
                if (this.oo == null) {
                    this.oo = new ArrayList();
                }
                if (oVar == null) {
                    return;
                }
                Iterator<com.thinkup.core.common.n.o> it = this.oo.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    if (it.next() == oVar) {
                        z = true;
                    }
                }
                if (!z) {
                    this.oo.add(oVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(int i, mmm mmmVar, oo00 oo00Var, int i2) {
        boolean zNn;
        com.thinkup.core.o0.n0 n0VarO0;
        com.thinkup.core.common.nn.o0 o0Var;
        com.thinkup.core.o0.n0 n0VarO;
        com.thinkup.core.o0.n0 n0VarO2;
        String str = mmmVar.o;
        if (oo00Var != null) {
            oo00Var.toString();
        }
        om omVarO = ooo.o().o(this.o, String.valueOf(this.m));
        if (oo00Var != null && i2 != 10 && (n0VarO2 = oo00Var.o()) != null) {
            if (n0VarO2.o00() != 1) {
                oo00Var.toString();
                if (omVarO != null) {
                    omVarO.o(new o0n0(System.currentTimeMillis(), oo00Var.no()), n0VarO2);
                }
            } else if (i == 1) {
                oo00Var.toString();
                if (omVarO != null) {
                    omVarO.o(new o0n0(System.currentTimeMillis(), oo00Var.no()), n0VarO2);
                }
            }
        }
        if (omVarO != null) {
            omVarO.oo();
        }
        boolean z = (i2 == 13 || (n0VarO = com.thinkup.core.o0.nm.o(com.thinkup.core.common.n.o0n.m().on()).o(this.o)) == null || omVarO == null || TUAdxSetting.getInstance().isAdxNetworkMode(this.o) || n0VarO.o00() != 1 || omVarO.n() >= n0VarO.o0o()) ? false : true;
        this.om.onAdLoaded();
        if (mmmVar.n != 9 && i != 3 && z && omVarO != null) {
            oo00Var.toString();
            mmm mmmVarN = mmmVar.n();
            mmmVarN.n = 9;
            mmmVarN.oo = null;
            mmmVarN.o0 = null;
            omVarO.o(com.thinkup.core.common.n.o0n.m().on(), this.m, this.o, mmmVarN, (com.thinkup.core.common.n.o) null);
        }
        if (i == 1 && mmmVar.oo() && omVarO != null && (o0Var = omVarO.mm) != null) {
            o0Var.n();
        }
        if (!mmmVar.o0()) {
            if (oo00Var == null) {
                zNn = i == 3;
            } else {
                zNn = oo00Var.nn();
            }
            if (zNn) {
                com.thinkup.core.o0.nm nmVarO = com.thinkup.core.o0.nm.o(com.thinkup.core.common.n.o0n.m().on());
                n0VarO0 = nmVarO.o0(this.o);
                if (n0VarO0 == null) {
                    n0VarO0 = nmVarO.oo(this.o);
                }
                (n0VarO0 == null ? "本地缓存策略为空" : Integer.valueOf(n0VarO0.omm0())).toString();
                if (n0VarO0 != null) {
                    n0VarO0.omno();
                }
                zNn = n0VarO0 != null && n0VarO0.omno();
            } else {
                n0VarO0 = null;
            }
            if (zNn) {
                int i3 = n0VarO0.om0m() ? 13 : 14;
                om omVarO2 = om.o(mmmVar.o(), this.o, this.m);
                mmm mmmVarN2 = mmmVar.n();
                mmmVarN2.n = i3;
                mmmVarN2.oo = null;
                mmmVarN2.o0 = null;
                omVarO2.o(mmmVar.o(), this.m, this.o, mmmVarN2, (com.thinkup.core.common.n.o) null);
            }
        }
        o(oo00Var, mmmVar);
    }

    public final void o(int i, mmm mmmVar, oo00 oo00Var, AdError adError) {
        boolean zIsMgWin;
        om omVarO = ooo.o().o(this.o, String.valueOf(this.m));
        String str = mmmVar.o;
        if (oo00Var != null) {
            oo00Var.toString();
        }
        try {
            zIsMgWin = mmmVar.m().getPreLoadInfo().getMgComparedResult().isMgWin();
        } catch (Throwable unused) {
            zIsMgWin = false;
        }
        if (oo00Var != null && i == 2 && oo00Var.m() && !zIsMgWin) {
            if (omVarO != null && !ooo.o().oo(this.o)) {
                oo00Var.toString();
                com.thinkup.core.common.n.o0n.m();
                com.thinkup.core.common.n.o0n.m(new Runnable() { // from class: com.thinkup.core.common.nm.2
                    final /* synthetic */ om m;
                    final /* synthetic */ mmm o;

                    public AnonymousClass2(mmm mmmVar2, om omVarO2) {
                        mmmVar = mmmVar2;
                        omVar = omVarO2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        mmm mmmVarN = mmmVar.n();
                        mmmVarN.n = 8;
                        mmmVarN.oo = null;
                        mmmVarN.o0 = null;
                        om omVar = omVar;
                        Context contextOn = com.thinkup.core.common.n.o0n.m().on();
                        nm nmVar = nm.this;
                        omVar.o(contextOn, nmVar.m, nmVar.o, mmmVarN, (com.thinkup.core.common.n.o) null);
                    }
                }, oo00Var.n());
            }
        } else {
            if (oo00Var != null) {
                oo00Var.toString();
            }
            if (i != 3 && omVarO2 != null) {
                omVarO2.om();
            }
            this.om.onAdLoadFail(adError);
        }
        if (omVarO2 != null && mmmVar2.oo()) {
            omVarO2.o(adError);
        }
        if (i != 2 && TUSDK.isNetworkLogDebug()) {
            Log.e(com.thinkup.core.common.n.mo.o0n, "ad load failed: " + this.o + ", " + adError.printStackTrace());
        }
        o(oo00Var, mmmVar2);
    }

    private static void o(oo00 oo00Var, mmm mmmVar) {
        com.thinkup.core.o0.m mVarM;
        com.thinkup.core.common.o0o.on onVarM0;
        if (oo00Var == null || (mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00())) == null || (onVarM0 = mVarM.m0()) == null || !oon.o().o(oo00Var.o())) {
            return;
        }
        oon.o().o(onVarM0, oo00Var.o(), mmmVar);
    }

    private boolean o(om omVar, int i) {
        com.thinkup.core.o0.n0 n0VarO;
        return (i == 13 || (n0VarO = com.thinkup.core.o0.nm.o(com.thinkup.core.common.n.o0n.m().on()).o(this.o)) == null || omVar == null || TUAdxSetting.getInstance().isAdxNetworkMode(this.o) || n0VarO.o00() != 1 || omVar.n() >= n0VarO.o0o()) ? false : true;
    }

    private void o(int i, mmm mmmVar, oo00 oo00Var) {
        boolean zNn;
        com.thinkup.core.o0.n0 n0VarO0;
        if (mmmVar == null || mmmVar.o0()) {
            return;
        }
        boolean z = false;
        if (oo00Var == null) {
            zNn = i == 3;
        } else {
            zNn = oo00Var.nn();
        }
        if (zNn) {
            com.thinkup.core.o0.nm nmVarO = com.thinkup.core.o0.nm.o(com.thinkup.core.common.n.o0n.m().on());
            n0VarO0 = nmVarO.o0(this.o);
            if (n0VarO0 == null) {
                n0VarO0 = nmVarO.oo(this.o);
            }
            (n0VarO0 == null ? "本地缓存策略为空" : Integer.valueOf(n0VarO0.omm0())).toString();
            if (n0VarO0 != null) {
                n0VarO0.omno();
            }
            if (n0VarO0 != null && n0VarO0.omno()) {
                z = true;
            }
            zNn = z;
        } else {
            n0VarO0 = null;
        }
        if (zNn) {
            int i2 = n0VarO0.om0m() ? 13 : 14;
            om omVarO = om.o(mmmVar.o(), this.o, this.m);
            mmm mmmVarN = mmmVar.n();
            mmmVarN.n = i2;
            mmmVarN.oo = null;
            mmmVarN.o0 = null;
            omVarO.o(mmmVar.o(), this.m, this.o, mmmVarN, (com.thinkup.core.common.n.o) null);
        }
    }
}
