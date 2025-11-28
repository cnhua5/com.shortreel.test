package com.thinkup.core.common.on;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class o0mn {
    private String n;
    private final String o = "tpn_thinkup_" + o0mn.class.getSimpleName();
    private int m = 1;
    private ConcurrentHashMap<String, o0o0> o0 = new ConcurrentHashMap<>(3);

    public interface o {
        boolean o(o0o0 o0o0Var);
    }

    public o0mn(String str, String str2) {
        this.n = str + "_" + str2;
    }

    public final synchronized void m(final int i) {
        o(new o() { // from class: com.thinkup.core.common.on.o0mn.3
            @Override // com.thinkup.core.common.on.o0mn.o
            public final boolean o(o0o0 o0o0Var) {
                o0o0Var.o(i);
                return true;
            }
        });
    }

    public final void o(int i) {
        if (i <= 0) {
            return;
        }
        this.m = i;
    }

    public final synchronized void o(String str, o0o0 o0o0Var) {
        this.o0.put(str, o0o0Var);
        o();
    }

    private synchronized void o() {
        try {
            if (this.o0.entrySet() == null) {
                return;
            }
            if (this.o0.size() <= this.m) {
                return;
            }
            this.o0.size();
            final o0o0[] o0o0VarArr = new o0o0[1];
            o(new o() { // from class: com.thinkup.core.common.on.o0mn.1
                @Override // com.thinkup.core.common.on.o0mn.o
                public final boolean o(o0o0 o0o0Var) {
                    o0o0[] o0o0VarArr2 = o0o0VarArr;
                    if (o0o0VarArr2[0] == null) {
                        o0o0VarArr2[0] = o0o0Var;
                    } else if (com.thinkup.core.common.ooo.n0.o(o0o0Var.oo(), o0o0VarArr[0].oo()) <= 0 && (com.thinkup.core.common.ooo.n0.o(o0o0Var.oo(), o0o0VarArr[0].oo()) != 0 || o0o0Var.om() >= o0o0VarArr[0].om())) {
                        return true;
                    }
                    o0o0VarArr[0] = o0o0Var;
                    return true;
                }
            });
            if (this.o0.size() <= this.m) {
                this.o0.size();
            } else if (o0o0VarArr[0] != null) {
                o0o0VarArr[0].o();
                this.o0.remove(o0o0VarArr[0].o());
                o0o0VarArr[0].on();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final m0 o(final on0 on0Var) {
        final m0 m0Var = new m0();
        final ArrayList arrayList = new ArrayList(3);
        m0Var.o = arrayList;
        o(new o() { // from class: com.thinkup.core.common.on.o0mn.2
            @Override // com.thinkup.core.common.on.o0mn.o
            public final boolean o(o0o0 o0o0Var) {
                if (!m0Var.n && o0o0Var.o0()) {
                    m0Var.n = true;
                }
                com.thinkup.core.common.on.o oVarN = o0o0Var.n();
                if (oVarN != null) {
                    if (arrayList.size() != 0) {
                        int i = 0;
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (com.thinkup.core.common.ooo.n0.o(oVarN.oo().getUnitGroupInfo(), ((com.thinkup.core.common.on.o) arrayList.get(i)).oo().getUnitGroupInfo()) < 0) {
                                arrayList.add(i, oVarN);
                                break;
                            }
                            if (i == arrayList.size() - 1) {
                                arrayList.add(oVarN);
                                break;
                            }
                            i++;
                        }
                    } else {
                        arrayList.add(oVarN);
                    }
                    on0 on0VarN0o = oVarN.oo().getUnitGroupInfo().n0o();
                    on0 on0Var2 = on0Var;
                    if (on0Var2 != null && on0VarN0o != null && TextUtils.equals(on0Var2.token, on0VarN0o.token)) {
                        m0Var.m = oVarN;
                    }
                }
                return true;
            }
        });
        return m0Var;
    }

    public final synchronized void o(com.thinkup.core.common.on.o oVar) {
        if (this.o0 == null) {
            return;
        }
        if (oVar != null) {
            o0o0 o0o0Var = this.o0.get(oVar.mo().oomn());
            if (o0o0Var != null) {
                o0o0Var.o(oVar);
                if (o0o0Var.m() == 0) {
                    this.o0.remove(o0o0Var.o());
                    o0o0Var.o();
                }
            }
        }
    }

    private synchronized void o(o oVar) {
        try {
            ConcurrentHashMap<String, o0o0> concurrentHashMap = this.o0;
            if (concurrentHashMap == null) {
                return;
            }
            Set<Map.Entry<String, o0o0>> setEntrySet = concurrentHashMap.entrySet();
            if (setEntrySet == null) {
                return;
            }
            for (Map.Entry<String, o0o0> entry : setEntrySet) {
                o0o0 value = entry.getValue();
                com.thinkup.core.common.on.o oVarN = value.n();
                if (oVarN != null && oVarN.mn()) {
                    entry.getKey();
                    com.thinkup.core.common.ooo.o00.o(value.oo());
                    oVarN.toString();
                    entry.getKey();
                    oVar.o(value);
                } else {
                    entry.getKey();
                    entry.getKey();
                    this.o0.remove(entry.getKey());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
