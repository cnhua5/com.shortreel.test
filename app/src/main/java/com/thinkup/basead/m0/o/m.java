package com.thinkup.basead.m0.o;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.basead.o0.n;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.o0.n0;
import com.thinkup.core.o0.nm;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public final class m {
    private static m o;
    private Context m;
    private ConcurrentHashMap<String, n> o0 = new ConcurrentHashMap<>();
    private SimpleDateFormat n = new SimpleDateFormat("yyyyMMdd");

    /* renamed from: com.thinkup.basead.m0.o.m$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ n o;

        public AnonymousClass1(n nVar) {
            nVar = nVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.basead.n.o.o(m.this.m).n(nVar.om);
            com.thinkup.basead.n.o.o(m.this.m).o(nVar);
        }
    }

    private m(Context context) {
        this.m = context.getApplicationContext();
    }

    public final boolean m(n0o n0oVar) {
        n nVarO0 = o0(n0oVar);
        int i = n0oVar.n;
        return i != -1 && nVarO0.o0 >= i;
    }

    public final boolean n(n0o n0oVar) {
        return System.currentTimeMillis() - o0(n0oVar).oo <= n0oVar.o0;
    }

    public final n o0(n0o n0oVar) {
        String str = this.n.format(new Date(System.currentTimeMillis()));
        n nVarO = this.o0.get(n0oVar.oom());
        if (nVarO == null) {
            nVarO = com.thinkup.basead.n.o.o(this.m).o(n0oVar.oom());
            if (nVarO == null) {
                nVarO = new n();
                nVarO.o = n0oVar.oom();
                nVarO.m = n0oVar.n;
                nVarO.n = n0oVar.o0;
                nVarO.oo = 0L;
                nVarO.o0 = 0;
                nVarO.om = str;
            }
            this.o0.put(n0oVar.oom(), nVarO);
        }
        if (!TextUtils.equals(str, nVarO.om)) {
            nVarO.om = str;
            nVarO.o0 = 0;
        }
        return nVarO;
    }

    public static m o(Context context) {
        if (o == null) {
            o = new m(context);
        }
        return o;
    }

    public final void o(n0o n0oVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.n.format(new Date(jCurrentTimeMillis));
        n nVarO0 = o0(n0oVar);
        if (nVarO0.om.equals(str)) {
            nVarO0.o0++;
        } else {
            nVarO0.o0 = 1;
            nVarO0.om = str;
        }
        nVarO0.oo = jCurrentTimeMillis;
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.basead.m0.o.m.1
            final /* synthetic */ n o;

            public AnonymousClass1(n nVarO02) {
                nVar = nVarO02;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.thinkup.basead.n.o.o(m.this.m).n(nVar.om);
                com.thinkup.basead.n.o.o(m.this.m).o(nVar);
            }
        }, 2);
    }

    public final String o() {
        List<n> listM = com.thinkup.basead.n.o.o(this.m).m(this.n.format(new Date(System.currentTimeMillis())));
        JSONArray jSONArray = new JSONArray();
        if (listM != null) {
            Iterator<n> it = listM.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().o);
            }
        }
        return jSONArray.toString();
    }

    public final boolean o(String str) {
        List<n0o> listNoo;
        n0 n0VarO = nm.o(this.m).o(str);
        if (n0VarO == null || (listNoo = n0VarO.noo()) == null || listNoo.size() <= 0) {
            return false;
        }
        Iterator<n0o> it = listNoo.iterator();
        while (it.hasNext()) {
            if (!m(it.next())) {
                return false;
            }
        }
        return true;
    }
}
