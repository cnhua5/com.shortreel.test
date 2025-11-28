package com.thinkup.core.n.o;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.thinkup.core.o0.om;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class n {
    List<o> m;
    Map<Integer, List<o>> n = new ConcurrentHashMap(3);
    om o;

    public final boolean m(om omVar) {
        om omVar2 = this.o;
        return omVar2 != null && omVar2.m() == omVar.m() && this.o.o() == omVar.o() && this.o.n() == omVar.n() && this.o.o0() == omVar.o0();
    }

    public final void n(int i) {
        List<o> listO = o(i);
        if (this.o == null || listO == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - ((this.o.m() * 86400) * 1000);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        Iterator<o> it = listO.iterator();
        while (it.hasNext()) {
            if (it.next().on() < timeInMillis) {
                it.remove();
            }
        }
    }

    public final void o(int i, List<o> list) {
        if (i == -1) {
            this.m = list;
        } else {
            this.n.put(Integer.valueOf(i), list);
        }
    }

    public final List<o> o(int i) {
        if (i == -1) {
            return this.m;
        }
        return this.n.get(Integer.valueOf(i));
    }

    public final void o(om omVar) {
        this.o = omVar;
    }

    private om o() {
        return this.o;
    }

    public final o0 m(int i) {
        List<o> list;
        if (i == -1) {
            list = this.m;
        } else {
            list = this.n.get(Integer.valueOf(i));
        }
        if (list == null || list.size() < this.o.o0()) {
            return null;
        }
        double d = AudioStats.AUDIO_AMPLITUDE_NONE;
        String strO0 = "";
        for (o oVar : list) {
            double dOm = oVar.om();
            if (dOm > d) {
                strO0 = oVar.o0();
                d = dOm;
            }
        }
        return new o0(d, strO0);
    }

    public final void o(o oVar) {
        if (this.o == null) {
            return;
        }
        List<o> list = this.m;
        if (list != null) {
            o(list, oVar);
        }
        List<o> list2 = this.n.get(Integer.valueOf(oVar.o()));
        if (list2 != null) {
            o(list2, oVar);
        }
    }

    private void o(List<o> list, o oVar) {
        Iterator<o> it = list.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (TextUtils.equals(it.next().m(), oVar.m())) {
                    list.set(i, oVar);
                    break;
                }
                i++;
            } else {
                list.add(0, oVar);
                break;
            }
        }
        while (list.size() > this.o.n()) {
            list.remove(list.size() - 1);
        }
    }
}
