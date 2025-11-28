package com.thinkup.core.n.m;

import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class o {
    oo m;
    private final String n = o.class.getSimpleName();
    Map<String, com.thinkup.core.n.o.n> o = new ConcurrentHashMap();

    public o(oo ooVar) {
        this.m = ooVar;
    }

    private com.thinkup.core.n.o.o0 o(String str, int i, com.thinkup.core.o0.om omVar) {
        com.thinkup.core.n.o.n nVar = this.o.get(str);
        int i2 = omVar.o() == 1 ? i : -1;
        if (nVar == null || !nVar.m(omVar) || nVar.o(i2) == null) {
            nVar = new com.thinkup.core.n.o.n();
            nVar.o(omVar);
            int iN = omVar.n();
            long jCurrentTimeMillis = System.currentTimeMillis() - ((omVar.m() * 86400) * 1000);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jCurrentTimeMillis);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            nVar.o(i2, this.m.o(str, i2, calendar.getTimeInMillis(), iN));
            this.o.put(str, nVar);
        } else {
            nVar.n(i);
        }
        return nVar.m(i2);
    }

    private void o(String str, com.thinkup.core.n.o.o oVar) {
        com.thinkup.core.n.o.n nVar = this.o.get(str);
        oVar.o();
        oVar.toString();
        if (nVar != null) {
            nVar.o(oVar);
        }
    }

    private List<com.thinkup.core.n.o.o> o(String str, int i, com.thinkup.core.o0.om omVar, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis() - ((omVar.m() * 86400) * 1000);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return this.m.o(str, i, calendar.getTimeInMillis(), i2);
    }
}
