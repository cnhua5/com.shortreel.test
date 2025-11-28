package com.thinkup.expressad.reward.m;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.reward.m.o;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public class m extends Handler {
    private final o m;
    private final String o;

    public m(o oVar) {
        super(Looper.getMainLooper());
        this.o = m.class.getSimpleName();
        this.m = oVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        Object obj = message.obj;
        CopyOnWriteArrayList<o0> copyOnWriteArrayListMm = this.m.mm();
        List<o0> listMn = this.m.mn();
        com.thinkup.expressad.reward.o.o0 o0VarN0 = this.m.n0();
        boolean zN = this.m.n();
        String strOo = this.m.oo();
        String strO0 = this.m.o0();
        o.n nVarMo = this.m.mo();
        com.thinkup.expressad.videocommon.o0.o oVarM0 = this.m.m0();
        this.m.on();
        this.m.om();
        com.thinkup.expressad.videocommon.oo.o0 o0VarM = this.m.m();
        if (i == 8) {
            if (copyOnWriteArrayListMm == null || copyOnWriteArrayListMm.size() <= 0) {
                return;
            }
            boolean z = (listMn == null || listMn.size() <= 0) ? false : !TextUtils.isEmpty(listMn.get(0).o0m0());
            int iO0om = copyOnWriteArrayListMm.get(0).o0om();
            if (o0VarN0 != null && o0VarN0.o(copyOnWriteArrayListMm, z, iO0om)) {
                if (nVarMo == null || !zN) {
                    return;
                }
                nVarMo.o(strOo, strO0);
                return;
            }
            if (nVarMo == null || !zN) {
                return;
            }
            com.thinkup.expressad.videocommon.o.n(strO0);
            com.thinkup.expressad.videocommon.o.m();
            nVarMo.o("load timeout");
            return;
        }
        if (i == 9) {
            if (oVarM0 == null || !zN) {
                return;
            }
            try {
                oVarM0.m();
                return;
            } catch (Throwable th) {
                if (com.thinkup.expressad.m.o) {
                    th.printStackTrace();
                    return;
                }
                return;
            }
        }
        if (i != 1001002) {
            switch (i) {
                case 16:
                case 18:
                    if (oVarM0 != null && zN) {
                        String string = obj instanceof String ? obj.toString() : "";
                        com.thinkup.expressad.videocommon.o.n(strO0);
                        com.thinkup.expressad.videocommon.o.m();
                        try {
                            oVarM0.o(string);
                            break;
                        } catch (Throwable th2) {
                            if (com.thinkup.expressad.m.o) {
                                th2.printStackTrace();
                                return;
                            }
                            return;
                        }
                    }
                    break;
            }
            return;
        }
        if (o0VarM != null) {
            o0VarM.mno();
        }
        if (o0VarN0 != null) {
            if (o0VarN0.n()) {
                if (nVarMo != null) {
                    try {
                        CopyOnWriteArrayList<o0> copyOnWriteArrayListOm = o0VarN0.om();
                        if (copyOnWriteArrayListOm != null) {
                            copyOnWriteArrayListOm.size();
                        }
                    } catch (Throwable th3) {
                        th3.getMessage();
                    }
                    nVarMo.m(strOo, strO0);
                    return;
                }
                return;
            }
            if (!o0VarN0.om(false)) {
                if (o0VarN0.om(true)) {
                    if (!o0VarN0.n()) {
                        o0VarN0.oo(true);
                        return;
                    }
                    if (nVarMo != null) {
                        o0VarN0.o0(true);
                        try {
                            CopyOnWriteArrayList<o0> copyOnWriteArrayListOm2 = o0VarN0.om();
                            if (copyOnWriteArrayListOm2 != null) {
                                copyOnWriteArrayListOm2.size();
                            }
                        } catch (Throwable th4) {
                            th4.getMessage();
                        }
                        nVarMo.m(strOo, strO0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (o0VarN0.n()) {
                if (nVarMo != null) {
                    o0VarN0.o0(false);
                    try {
                        CopyOnWriteArrayList<o0> copyOnWriteArrayListOm3 = o0VarN0.om();
                        if (copyOnWriteArrayListOm3 != null) {
                            copyOnWriteArrayListOm3.size();
                        }
                    } catch (Throwable th5) {
                        th5.getMessage();
                    }
                    nVarMo.m(strOo, strO0);
                    return;
                }
                return;
            }
            o0VarN0.oo(false);
            if (o0VarN0.om(true)) {
                if (!o0VarN0.n()) {
                    o0VarN0.oo(true);
                    return;
                }
                if (nVarMo != null) {
                    o0VarN0.o0(true);
                    try {
                        CopyOnWriteArrayList<o0> copyOnWriteArrayListOm4 = o0VarN0.om();
                        if (copyOnWriteArrayListOm4 != null) {
                            copyOnWriteArrayListOm4.size();
                        }
                    } catch (Throwable th6) {
                        th6.getMessage();
                    }
                    nVarMo.m(strOo, strO0);
                }
            }
        }
    }
}
