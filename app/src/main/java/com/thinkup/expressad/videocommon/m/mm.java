package com.thinkup.expressad.videocommon.m;

import android.text.TextUtils;
import com.thinkup.expressad.foundation.o0.o0;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public final class mm {
    private static ConcurrentHashMap<String, Boolean> m = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Boolean> n;
    private ConcurrentHashMap<String, Boolean> o;
    private ConcurrentHashMap<String, Boolean> o0;
    private ConcurrentHashMap<String, Boolean> oo;

    public static final class o {
        public static mm o = new mm(0);

        private o() {
        }
    }

    public /* synthetic */ mm(byte b) {
        this();
    }

    private static boolean m0(String str) {
        File file = new File(com.thinkup.expressad.foundation.on.n.om.m(com.thinkup.expressad.foundation.on.n.n.THINKUP_VC) + File.separator + com.thinkup.expressad.foundation.m0.o00.o0(str));
        try {
            if (file.exists() && file.isFile()) {
                return file.canRead();
            }
            return false;
        } catch (Throwable th) {
            if (!com.thinkup.expressad.m.o) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    public static void n(String str) {
        if (m == null) {
            m = new ConcurrentHashMap<>();
        }
        m.put(str, Boolean.TRUE);
    }

    public static mm o() {
        return o.o;
    }

    private void om(String str) {
        if (this.oo.containsKey(str)) {
            this.oo.remove(str);
        }
    }

    private static boolean on(String str) {
        boolean zO = o(m, str);
        if (zO || com.thinkup.expressad.foundation.on.o0.m.o(com.thinkup.expressad.foundation.m.m.n().oo()).m(str)) {
            return true;
        }
        return zO;
    }

    private void oo(String str) {
        if (this.o0 == null) {
            this.o0 = new ConcurrentHashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.o0.put(str, Boolean.FALSE);
    }

    public final boolean m(String str) {
        if (this.n == null || TextUtils.isEmpty(str) || !this.n.containsKey(str)) {
            return false;
        }
        return this.n.get(str).booleanValue();
    }

    public final boolean o0(String str) {
        if (!TextUtils.isEmpty(str) && this.oo.containsKey(str)) {
            return this.oo.get(str).booleanValue();
        }
        return false;
    }

    private mm() {
        this.o = new ConcurrentHashMap<>();
        this.n = new ConcurrentHashMap<>();
        this.o0 = new ConcurrentHashMap<>();
        this.oo = new ConcurrentHashMap<>();
    }

    public final boolean o(String str) {
        if (this.o == null || TextUtils.isEmpty(str) || !this.o.containsKey(str)) {
            return false;
        }
        return this.o.get(str).booleanValue();
    }

    public final void m(String str, boolean z) {
        if (this.n == null) {
            this.n = new ConcurrentHashMap<>();
        }
        this.n.put(str, Boolean.valueOf(z));
    }

    public final void n(String str, boolean z) {
        if (this.oo == null) {
            this.oo = new ConcurrentHashMap<>();
        }
        this.oo.put(str, Boolean.valueOf(z));
    }

    public final void o(CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList) {
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return;
        }
        Iterator<com.thinkup.expressad.foundation.o0.o0> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            com.thinkup.expressad.foundation.o0.o0 next = it.next();
            if (next != null) {
                m(next);
                oo(next.on00());
            }
        }
    }

    private void m(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        List<o0.n.o> listOm;
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        ConcurrentHashMap<String, Boolean> concurrentHashMap2;
        if (o0Var != null) {
            String strMnm = o0Var.mnm();
            if (!TextUtils.isEmpty(strMnm) && (concurrentHashMap2 = this.o) != null && !concurrentHashMap2.containsKey(strMnm)) {
                this.o.put(strMnm, Boolean.FALSE);
            }
            String strMo0 = o0Var.mo0();
            if (!TextUtils.isEmpty(strMo0) && (concurrentHashMap = this.n) != null && !concurrentHashMap.containsKey(strMo0)) {
                this.n.put(strMo0, Boolean.FALSE);
            }
            o0.n nVarMm0 = o0Var.mm0();
            if (nVarMm0 == null || (listOm = nVarMm0.om()) == null) {
                return;
            }
            for (o0.n.o oVar : listOm) {
                if (oVar != null) {
                    o(oVar.m);
                }
            }
        }
    }

    private void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var != null) {
            m(o0Var);
            oo(o0Var.on00());
        }
    }

    public final void o(String str, boolean z) {
        if (this.o == null) {
            this.o = new ConcurrentHashMap<>();
        }
        this.o.put(str, Boolean.valueOf(z));
    }

    private static void o(List<String> list) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        if (list == null || list.size() == 0) {
            return;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && (concurrentHashMap = m) != null && !concurrentHashMap.containsKey(str)) {
                boolean zM = com.thinkup.expressad.foundation.on.o0.m.o(com.thinkup.expressad.foundation.m.m.n().oo()).m(str);
                if (!TextUtils.isEmpty(str)) {
                    m.put(str, Boolean.valueOf(zM));
                }
            }
        }
    }

    private static boolean o(ConcurrentHashMap<String, Boolean> concurrentHashMap, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (concurrentHashMap != null) {
            if (concurrentHashMap.containsKey(str)) {
                return concurrentHashMap.get(str).booleanValue();
            }
            concurrentHashMap.put(str, Boolean.FALSE);
            return false;
        }
        new ConcurrentHashMap().put(str, Boolean.FALSE);
        return false;
    }

    private boolean o(boolean z, String str) {
        boolean zO = o(this.n, str);
        if (zO || !z || TextUtils.isEmpty(on.o().m(str))) {
            return zO;
        }
        this.n.put(str, Boolean.TRUE);
        return true;
    }

    private static boolean o(o0.n nVar) {
        List<o0.n.o> listOm;
        List<String> list;
        if (nVar != null && (listOm = nVar.om()) != null) {
            for (o0.n.o oVar : listOm) {
                if (oVar != null && (list = oVar.m) != null) {
                    for (String str : list) {
                        boolean zO = o(m, str);
                        if (zO || com.thinkup.expressad.foundation.on.o0.m.o(com.thinkup.expressad.foundation.m.m.n().oo()).m(str)) {
                            zO = true;
                        }
                        if (!zO) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
