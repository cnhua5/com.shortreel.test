package com.thinkup.core.m;

import android.text.TextUtils;
import com.thinkup.core.api.MediationBidManager;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.on0;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public final class n {
    private static n oo;
    ConcurrentHashMap<String, Integer> m;
    private MediationBidManager om;
    private final String o0 = n.class.getSimpleName();
    ConcurrentHashMap<String, on0> o = new ConcurrentHashMap<>();
    List<Integer> n = new CopyOnWriteArrayList();

    private n() {
    }

    public static n o() {
        if (oo == null) {
            oo = new n();
        }
        return oo;
    }

    public final MediationBidManager m() {
        return this.om;
    }

    private boolean m(String str) {
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.m;
        if (concurrentHashMap == null) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("_c2sfirstStatus");
        return concurrentHashMap.get(sb.toString()) == null;
    }

    public final boolean m(int i) {
        boolean z;
        synchronized (this.n) {
            z = !this.n.contains(Integer.valueOf(i));
        }
        return z;
    }

    private void o(String str, o0mm o0mmVar, on0 on0Var) {
        this.o.put(str + on0Var.mn, on0Var);
        if (o0mmVar.o0om()) {
            com.thinkup.core.common.o.o.o().o(str, on0Var);
        }
    }

    public final void o(String str, on0 on0Var) {
        if (on0Var == null) {
            return;
        }
        on0 on0Var2 = this.o.get(str + on0Var.mn);
        if (on0Var2 == null || !TextUtils.equals(on0Var.token, on0Var2.token)) {
            return;
        }
        this.o.remove(str + on0Var.mn);
    }

    public final on0 o(String str, o0mm o0mmVar) {
        on0 on0VarO = this.o.get(str + o0mmVar.onn());
        if (o0mmVar.o0om() && on0VarO == null) {
            on0VarO = com.thinkup.core.common.o.o.o().o(str, o0mmVar.onn());
            if (on0VarO != null) {
                o0mmVar.toString();
                this.o.put(str + o0mmVar.onn(), on0VarO);
                return on0VarO;
            }
            o0mmVar.toString();
        }
        return on0VarO;
    }

    public final void o(MediationBidManager mediationBidManager) {
        this.om = mediationBidManager;
    }

    private void o(String str) {
        if (this.m == null) {
            this.m = new ConcurrentHashMap<>();
        }
        this.m.put(str + "_c2sfirstStatus", 1);
    }

    public final void o(int i) {
        synchronized (this.n) {
            try {
                if (!this.n.contains(Integer.valueOf(i))) {
                    this.n.add(Integer.valueOf(i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
