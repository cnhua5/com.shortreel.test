package com.thinkup.expressad.mbbanner.o.o0;

import android.content.Context;
import android.os.Handler;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.mbbanner.o.m.oo;
import com.thinkup.expressad.mbbanner.o.n.o0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class o {
    private static volatile o m0 = null;
    private static final String o = "o";
    private Context m = o0n.m().on();
    private com.thinkup.expressad.mbbanner.o.oo.o n = new com.thinkup.expressad.mbbanner.o.oo.o();
    private Map<String, oo> o0 = new ConcurrentHashMap();
    private Map<String, Boolean> oo = new ConcurrentHashMap();
    private Map<String, Handler> om = new ConcurrentHashMap();
    private Map<String, Integer> on = new ConcurrentHashMap();

    /* renamed from: com.thinkup.expressad.mbbanner.o.o0.o$1 */
    public class AnonymousClass1 implements o0 {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.mbbanner.o.n.o0
        public final void o(String str) {
            synchronized (o.o()) {
                o.this.oo.put(str, Boolean.FALSE);
            }
        }
    }

    private o() {
    }

    private oo m(String str) {
        if (this.o0.containsKey(str)) {
            return this.o0.get(str);
        }
        String strOm = com.thinkup.expressad.foundation.m.m.n().om();
        com.thinkup.expressad.om.m.o();
        com.thinkup.expressad.om.n nVarN = com.thinkup.expressad.om.m.n(strOm, str);
        if (nVarN == null) {
            nVarN = com.thinkup.expressad.om.n.n(str);
        }
        oo ooVar = new oo(str, "", nVarN.oo0());
        this.o0.put(str, ooVar);
        return ooVar;
    }

    public static o o() {
        if (m0 == null) {
            synchronized (o.class) {
                try {
                    if (m0 == null) {
                        m0 = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m0;
    }

    public final void o(String str, String str2, com.thinkup.expressad.foundation.o0.oo ooVar, com.thinkup.expressad.mbbanner.o.n.m mVar) {
        oo ooVar2;
        Boolean bool;
        synchronized (o()) {
            try {
                if (this.m == null) {
                    com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.omo);
                    nVar.n(str);
                    nVar.m(str2);
                    this.n.o(mVar, nVar);
                    return;
                }
                if (ooVar != null && mVar != null) {
                    Map<String, Boolean> map = this.oo;
                    if (map != null && map.containsKey(str2) && (bool = this.oo.get(str2)) != null && bool.booleanValue()) {
                        com.thinkup.expressad.foundation.oo.n nVar2 = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.o00, "Current unit is loading!");
                        nVar2.n(str);
                        nVar2.m(str2);
                        this.n.o(mVar, nVar2);
                        return;
                    }
                    this.oo.put(str2, Boolean.TRUE);
                    if (this.o0.containsKey(str2)) {
                        ooVar2 = this.o0.get(str2);
                    } else {
                        String strOm = com.thinkup.expressad.foundation.m.m.n().om();
                        com.thinkup.expressad.om.m.o();
                        com.thinkup.expressad.om.n nVarN = com.thinkup.expressad.om.m.n(strOm, str2);
                        if (nVarN == null) {
                            nVarN = com.thinkup.expressad.om.n.n(str2);
                        }
                        oo ooVar3 = new oo(str2, "", nVarN.oo0());
                        this.o0.put(str2, ooVar3);
                        ooVar2 = ooVar3;
                    }
                    new m(this.m, ooVar2, mVar, this.n).o(str2, ooVar, new o0() { // from class: com.thinkup.expressad.mbbanner.o.o0.o.1
                        public AnonymousClass1() {
                        }

                        @Override // com.thinkup.expressad.mbbanner.o.n.o0
                        public final void o(String str3) {
                            synchronized (o.o()) {
                                o.this.oo.put(str3, Boolean.FALSE);
                            }
                        }
                    });
                    return;
                }
                com.thinkup.expressad.foundation.oo.n nVar3 = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.m);
                nVar3.n(str);
                nVar3.m(str2);
                this.n.o(mVar, nVar3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m() {
        Map<String, oo> map = this.o0;
        if (map != null) {
            map.clear();
        }
        Map<String, Boolean> map2 = this.oo;
        if (map2 != null) {
            map2.clear();
        }
        Map<String, Handler> map3 = this.om;
        if (map3 != null) {
            for (Map.Entry<String, Handler> entry : map3.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().removeCallbacksAndMessages(null);
                }
            }
            this.om.clear();
        }
        Map<String, Integer> map4 = this.on;
        if (map4 != null) {
            map4.clear();
        }
    }

    public final void o(String str) {
        if (this.om.containsKey(str)) {
            Handler handler = this.om.get(str);
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.om.remove(str);
        }
    }

    public final void o(int i, String str) {
        Handler handler;
        Handler handler2;
        Handler handler3;
        int iIntValue = this.on.containsKey(str) ? this.on.get(str).intValue() : 0;
        if (i == 1) {
            if (this.om.containsKey(str) && (handler = this.om.get(str)) != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.on.put(str, Integer.valueOf(i));
            return;
        }
        if (i == 2) {
            if (iIntValue == 1) {
                if (this.om.containsKey(str) && (handler2 = this.om.get(str)) != null) {
                    handler2.removeCallbacksAndMessages(null);
                }
                this.on.put(str, Integer.valueOf(i));
                return;
            }
            return;
        }
        if (i == 3) {
            if (iIntValue == 2 || iIntValue == 4) {
                this.on.put(str, 1);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        if (iIntValue == 0) {
            this.on.put(str, 0);
            return;
        }
        if (this.om.containsKey(str) && (handler3 = this.om.get(str)) != null) {
            handler3.removeCallbacksAndMessages(null);
        }
        this.on.put(str, Integer.valueOf(i));
    }
}
