package com.thinkup.expressad.videocommon.m;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public class n {
    private static n m = null;
    private static final String o = "DownLoadManager";
    private ConcurrentHashMap<String, CopyOnWriteArrayList<o>> m0;
    private ThreadPoolExecutor n;
    private Map<String, List<Map<String, o>>> om;
    private ConcurrentHashMap<String, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0>> on;
    private boolean o0 = false;
    private ConcurrentHashMap<String, nn> oo = new ConcurrentHashMap<>();

    private n() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 15, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
        this.n = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static n o() {
        if (m == null) {
            synchronized (n.class) {
                try {
                    if (m == null) {
                        m = new n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    private void om(String str) {
        nn nnVarN = n(str);
        if (nnVarN != null) {
            nnVarN.o0();
        }
    }

    private List<Map<String, o>> oo(String str) {
        Map<String, List<Map<String, o>>> map = this.om;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.om.get(str);
    }

    public final CopyOnWriteArrayList<o> m(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<o>> concurrentHashMap = this.m0;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.m0.get(str);
    }

    public final nn n(String str) {
        ConcurrentHashMap<String, nn> concurrentHashMap = this.oo;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.oo.get(str);
    }

    public final void o0(String str) {
        nn nnVarN = n(str);
        if (nnVarN != null) {
            nnVarN.o();
        }
    }

    private o m(int i, String str, boolean z) {
        nn nnVarN = n(str);
        if (nnVarN != null) {
            return nnVarN.m(i, z);
        }
        return null;
    }

    private void o0() {
        ConcurrentHashMap<String, nn> concurrentHashMap = this.oo;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, nn>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                nn value = it.next().getValue();
                if (value != null) {
                    value.m();
                }
            }
        }
    }

    public final void n() {
        ConcurrentHashMap<String, nn> concurrentHashMap = this.oo;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, nn> entry : concurrentHashMap.entrySet()) {
                nn value = entry.getValue();
                String key = entry.getKey();
                try {
                    com.thinkup.expressad.videocommon.oo.o0 o0VarO = com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), key);
                    if (o0VarO != null) {
                        if (o0VarO.m00() == 2) {
                            value.n();
                        } else {
                            value.o();
                        }
                    }
                } catch (Exception e) {
                    e.getMessage();
                    try {
                        if (!TextUtils.isEmpty(key)) {
                            com.thinkup.expressad.om.m.o();
                            com.thinkup.expressad.om.n nVarN = com.thinkup.expressad.om.m.n(com.thinkup.expressad.foundation.m.m.n().om(), key);
                            if (nVarN == null) {
                                nVarN = com.thinkup.expressad.om.n.o0(key);
                            }
                            if (nVarN.no() == 2) {
                                value.n();
                            } else {
                                value.o();
                            }
                        }
                    } catch (Exception e2) {
                        e2.getMessage();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m(java.lang.String r9, boolean r10, int r11, boolean r12, int r13, java.util.List<com.thinkup.expressad.foundation.o0.o0> r14) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.videocommon.m.n.m(java.lang.String, boolean, int, boolean, int, java.util.List):boolean");
    }

    public final o o(String str, String str2) {
        nn nnVarN = n(str);
        if (nnVarN != null) {
            return nnVarN.o(str2);
        }
        return null;
    }

    public final CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> o(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0>> concurrentHashMap = this.on;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.on.get(str);
    }

    public final boolean o(int i, String str, boolean z) {
        try {
            nn nnVarN = n(str);
            if (nnVarN != null) {
                return nnVarN.o(i, z) != null;
            }
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public final boolean o(String str, boolean z, int i, boolean z2, int i2, List<com.thinkup.expressad.foundation.o0.o0> list) {
        return m(str, z, i, z2, i2, list);
    }

    public final nn o(String str, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList, int i, com.thinkup.expressad.videocommon.o0.n nVar) {
        if (TextUtils.isEmpty(str) || copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return null;
        }
        if (this.oo.containsKey(str)) {
            nn nnVar = this.oo.get(str);
            if (i != 94 && i != 287) {
                nnVar.o(nVar);
            } else {
                nnVar.o(copyOnWriteArrayList.get(0).noo(), nVar);
            }
            nnVar.o(copyOnWriteArrayList);
            return nnVar;
        }
        nn nnVar2 = new nn(copyOnWriteArrayList, this.n, str, i);
        if (nVar != null) {
            nnVar2.o(nVar);
        }
        this.oo.put(str, nnVar2);
        return nnVar2;
    }

    private nn o(String str, com.thinkup.expressad.foundation.o0.o0 o0Var, int i, com.thinkup.expressad.videocommon.o0.n nVar) {
        if (TextUtils.isEmpty(str) || o0Var == null) {
            return null;
        }
        if (this.oo.containsKey(str)) {
            nn nnVar = this.oo.get(str);
            if (i != 94 && i != 287) {
                nnVar.o(nVar);
            } else {
                nnVar.o(o0Var.noo(), nVar);
            }
            nnVar.o(o0Var);
            return nnVar;
        }
        nn nnVar2 = new nn(o0Var, this.n, str, i);
        if (nVar != null) {
            nnVar2.o(nVar);
        }
        this.oo.put(str, nnVar2);
        return nnVar2;
    }

    public final void o(boolean z) {
        if (z) {
            if (this.o0) {
                return;
            }
        } else {
            this.o0 = false;
        }
        ConcurrentHashMap<String, nn> concurrentHashMap = this.oo;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, nn>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().o();
            }
        }
    }

    private static void o(nn nnVar, String str) {
        try {
            com.thinkup.expressad.videocommon.oo.o0 o0VarO = com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), str);
            if (o0VarO == null) {
                return;
            }
            if (o0VarO.m00() == 2) {
                nnVar.n();
            } else {
                nnVar.o();
            }
        } catch (Exception e) {
            e.getMessage();
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                com.thinkup.expressad.om.m.o();
                com.thinkup.expressad.om.n nVarN = com.thinkup.expressad.om.m.n(com.thinkup.expressad.foundation.m.m.n().om(), str);
                if (nVarN == null) {
                    nVarN = com.thinkup.expressad.om.n.o0(str);
                }
                if (nVarN.no() == 2) {
                    nnVar.n();
                } else {
                    nnVar.o();
                }
            } catch (Exception e2) {
                e2.getMessage();
            }
        }
    }

    private void m(String str, String str2) {
        nn nnVarN = n(str);
        if (nnVarN != null) {
            try {
                nnVarN.m(str2);
            } catch (Exception unused) {
            }
        }
    }

    public final void m() {
        this.o0 = false;
        ConcurrentHashMap<String, nn> concurrentHashMap = this.oo;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, nn>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                nn value = it.next().getValue();
                if (value != null) {
                    value.n();
                }
            }
        }
    }
}
