package com.thinkup.core.common.oom;

import androidx.camera.video.AudioStats;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.ooo.n0;
import com.thinkup.core.common.ooo.o00;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class mo {
    private List<o0mm> o;

    public mo(List<o0mm> list) {
        ArrayList arrayList = new ArrayList();
        this.o = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    private static double m(o0mm o0mmVar) {
        return o0mmVar.omno() == 2 ? AudioStats.AUDIO_AMPLITUDE_NONE : o00.o(o0mmVar);
    }

    public final synchronized List<o0mm> o() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.o);
        return arrayList;
    }

    public final synchronized void o(o0mm o0mmVar) {
        List<o0mm> list = this.o;
        if (list != null) {
            if (list.size() == 0) {
                o0mmVar.moo(0);
                this.o.add(o0mmVar);
                o(o0mmVar, 0, null);
                return;
            }
            for (int i = 0; i < this.o.size(); i++) {
                o0mm o0mmVar2 = this.o.get(i);
                if (n0.o(o0mmVar, o0mmVar2) < 0) {
                    o0mmVar.moo(i);
                    this.o.add(i, o0mmVar);
                    o(o0mmVar, i, o0mmVar2);
                    int i2 = i + 1;
                    List<o0mm> list2 = this.o;
                    if (list2 != null && i2 < list2.size()) {
                        while (i2 < list2.size()) {
                            o0mm o0mmVar3 = list2.get(i2);
                            if (o0mmVar3 != null) {
                                o0mmVar3.moo(i2);
                            }
                            i2++;
                        }
                    }
                    return;
                }
            }
            o0mmVar.moo(this.o.size());
            this.o.add(o0mmVar);
            o(o0mmVar, this.o.size() - 1, null);
        }
    }

    private static void o(int i, List<o0mm> list) {
        if (list != null && i < list.size()) {
            while (i < list.size()) {
                o0mm o0mmVar = list.get(i);
                if (o0mmVar != null) {
                    o0mmVar.moo(i);
                }
                i++;
            }
        }
    }

    private void o(o0mm o0mmVar, int i, o0mm o0mmVar2) {
        on0 on0VarN0o;
        on0 on0VarN0o2;
        if (o0mmVar.oo0() && (on0VarN0o2 = o0mmVar.n0o()) != null) {
            if (o0mmVar2 != null) {
                on0VarN0o2.o(o0mmVar2, o00.o(o0mmVar2));
            } else {
                on0VarN0o2.o(o0mmVar, m(o0mmVar));
            }
        }
        if (i > 0) {
            o0mm o0mmVar3 = this.o.get(i - 1);
            if (!o0mmVar3.oo0() || (on0VarN0o = o0mmVar3.n0o()) == null) {
                return;
            }
            on0VarN0o.o(o0mmVar, o00.o(o0mmVar));
        }
    }
}
