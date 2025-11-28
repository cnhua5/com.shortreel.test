package com.thinkup.basead.m0.o;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.basead.m.n.n;
import com.thinkup.basead.m.om;
import com.thinkup.basead.o0.n;
import com.thinkup.basead.o0.on;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.n0m;
import com.thinkup.core.common.on.n0n;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.o0.n0;
import com.thinkup.core.o0.nm;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class o {
    private static o o;
    private Context m;

    /* renamed from: com.thinkup.basead.m0.o.o$1 */
    public class AnonymousClass1 implements Comparator<n> {
        public AnonymousClass1() {
        }

        private static int o(n nVar, n nVar2) {
            return Integer.valueOf(nVar.o0).compareTo(Integer.valueOf(nVar2.o0));
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(n nVar, n nVar2) {
            return Integer.valueOf(nVar.o0).compareTo(Integer.valueOf(nVar2.o0));
        }
    }

    private o(Context context) {
        this.m = context.getApplicationContext();
    }

    public static o o(Context context) {
        if (o == null) {
            o = new o(context);
        }
        return o;
    }

    public final void o(n0m n0mVar) {
        List<n0o> listNoo;
        n0n n0nVarNo0;
        n0 n0VarO = nm.o(this.m).o(n0mVar.m);
        if (n0VarO == null || (listNoo = n0VarO.noo()) == null || (n0nVarNo0 = n0VarO.no0()) == null) {
            return;
        }
        om.o();
        int size = listNoo.size();
        for (int i = 0; i < size; i++) {
            oom oomVar = new oom();
            oomVar.nn = n0nVarNo0;
            TUAdRequest tUAdRequest = n0mVar.o;
            if (tUAdRequest != null) {
                oomVar.ooo = tUAdRequest.getChannelSource();
            }
            om.o(n0mVar.m, true, listNoo.get(i), oomVar, null);
        }
    }

    public final n0o o(String str, String str2) {
        n0 n0VarO = nm.o(this.m).o(str);
        if (n0VarO == null) {
            return null;
        }
        return n0VarO.m(str2);
    }

    public final String o(String str) {
        n0 n0VarO = nm.o(this.m).o(str);
        if (n0VarO == null) {
            return "";
        }
        List<n0o> listNoo = n0VarO.noo();
        ArrayList arrayList = new ArrayList();
        if (listNoo == null || listNoo.size() == 0) {
            return "";
        }
        for (int size = listNoo.size() - 1; size >= 0; size--) {
            n0o n0oVar = listNoo.get(size);
            om.o();
            if (!om.o(n0oVar, n0VarO.o0oo(), n0VarO.no0())) {
                listNoo.remove(size);
            } else {
                arrayList.add(m.o(this.m).o0(n0oVar));
            }
        }
        if (arrayList.size() == 0) {
            return "";
        }
        Collections.sort(arrayList, new Comparator<n>() { // from class: com.thinkup.basead.m0.o.o.1
            public AnonymousClass1() {
            }

            private static int o(n nVar, n nVar2) {
                return Integer.valueOf(nVar.o0).compareTo(Integer.valueOf(nVar2.o0));
            }

            @Override // java.util.Comparator
            public final /* synthetic */ int compare(n nVar, n nVar2) {
                return Integer.valueOf(nVar.o0).compareTo(Integer.valueOf(nVar2.o0));
            }
        });
        return ((n) arrayList.get(0)).o;
    }

    public final void o(String str, n0o n0oVar, oom oomVar, n.m mVar) {
        if (o(n0oVar)) {
            mVar.o(on.o(on.m0, on.mon));
            return;
        }
        if (m.o(this.m).m(n0oVar)) {
            mVar.o(on.o(on.oo, on.m00));
        } else if (m.o(this.m).n(n0oVar)) {
            mVar.o(on.o(on.om, on.m0o));
        } else {
            om.o();
            om.o(str, n0oVar, oomVar, mVar);
        }
    }

    private static boolean o(n0o n0oVar) {
        List<String> listMn = o0n.m().mn();
        if (listMn == null) {
            return false;
        }
        Iterator<String> it = listMn.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(n0oVar.m0n(), it.next())) {
                return true;
            }
        }
        return false;
    }

    public final boolean o(n0o n0oVar, oom oomVar, boolean z) {
        if (this.m == null || n0oVar == null || o(n0oVar)) {
            return false;
        }
        if (z) {
            om.o();
            return om.o(n0oVar, oomVar);
        }
        if (!m.o(this.m).m(n0oVar) && !m.o(this.m).n(n0oVar)) {
            om.o();
            if (om.o(n0oVar, oomVar)) {
                return true;
            }
        }
        return false;
    }
}
