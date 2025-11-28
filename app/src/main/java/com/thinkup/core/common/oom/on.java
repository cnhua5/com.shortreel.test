package com.thinkup.core.common.oom;

import android.content.Context;
import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TURequestingInfo;
import com.thinkup.core.common.n.mn;
import com.thinkup.core.common.om0;
import com.thinkup.core.common.on.mnn;
import com.thinkup.core.common.on.o00n;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0nm;
import com.thinkup.core.common.on.o0on;
import com.thinkup.core.common.on.omn;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.ooo.mo0;
import com.thinkup.core.common.ooo.n0;
import com.thinkup.core.common.ooo.o00;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class on {
    public static final String o = com.thinkup.core.common.on.class.getSimpleName();
    final int m;
    int n;
    int o0;
    o00n o0m;
    mo o0n;
    o0nm o0o;
    long oo;
    omn oo0;
    double oom;
    private List<o0mm> oon;
    omn ooo;
    volatile int no = 0;
    volatile int nm = 0;
    volatile int nn = 0;
    volatile int o00 = 0;
    List<o0mm> om = Collections.synchronizedList(new ArrayList(5));
    List<o0mm> on = Collections.synchronizedList(new ArrayList(5));
    List<o0mm> m0 = Collections.synchronizedList(new ArrayList(2));
    List<om> mo = Collections.synchronizedList(new ArrayList(2));
    List<o0mm> n0 = Collections.synchronizedList(new ArrayList(2));
    List<o0mm> mm = Collections.synchronizedList(new ArrayList(2));
    List<o0mm> mn = Collections.synchronizedList(new ArrayList(2));

    /* renamed from: com.thinkup.core.common.oom.on$1 */
    public class AnonymousClass1 implements Comparator<TUAdInfo> {
        public AnonymousClass1() {
        }

        private static int o(TUAdInfo tUAdInfo, TUAdInfo tUAdInfo2) {
            if (tUAdInfo.getEcpm() > tUAdInfo2.getEcpm()) {
                return -1;
            }
            return tUAdInfo.getEcpm() < tUAdInfo2.getEcpm() ? 1 : 0;
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(TUAdInfo tUAdInfo, TUAdInfo tUAdInfo2) {
            TUAdInfo tUAdInfo3 = tUAdInfo;
            TUAdInfo tUAdInfo4 = tUAdInfo2;
            if (tUAdInfo3.getEcpm() > tUAdInfo4.getEcpm()) {
                return -1;
            }
            return tUAdInfo3.getEcpm() < tUAdInfo4.getEcpm() ? 1 : 0;
        }
    }

    public on(m0 m0Var) {
        this.n = 1;
        this.om.addAll(m0Var.o0);
        this.mm.addAll(m0Var.om);
        this.mn.addAll(m0Var.on);
        this.oom = m0Var.m0;
        this.n0.addAll(m0Var.o00);
        this.o0n = m0Var.n0;
        this.oo0 = m0Var.nm;
        this.ooo = m0Var.nn;
        this.m = m0Var.n.on();
        this.n = m0Var.n.oo();
        this.o0 = m0Var.n.om();
        this.oo = m0Var.n.mo();
        List<o0mm> list = m0Var.oo;
        if (list != null) {
            this.m0.addAll(list);
        }
        this.oon = Collections.synchronizedList(new ArrayList(3));
        this.o0o = m0Var.mn;
        this.o0m = m0Var.no;
    }

    private double m00() {
        return Math.max(o00.o(om0()), o00.o(omn()));
    }

    private o0mm om0() {
        if (this.om.size() > 0) {
            return this.om.get(0);
        }
        return null;
    }

    private List<o0mm> omm() {
        return this.m0;
    }

    private o0mm omn() {
        o0mm o0mmVar;
        om omVar;
        synchronized (this.mo) {
            try {
                o0mmVar = (this.mo.size() <= 0 || (omVar = this.mo.get(0)) == null) ? null : omVar.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o0mmVar;
    }

    private List<o0mm> omo() {
        return this.on;
    }

    private double on0() {
        return n(false);
    }

    private double onm() {
        return n(true);
    }

    private o0mm onn() {
        return o(true);
    }

    private o0mm ono() {
        return o(false);
    }

    private List<o0mm> oon() {
        return this.om;
    }

    public final omn m() {
        return this.oo0;
    }

    public final void m0() {
        this.m0.clear();
    }

    public final List<om> mm() {
        return this.mo;
    }

    public final boolean mn() {
        List<o0mm> list = this.mm;
        if (list == null && this.mn == null) {
            return true;
        }
        return list.size() == 0 && this.mn.size() == 0;
    }

    public final int mo() {
        return this.mo.size();
    }

    public final int n() {
        return this.om.size();
    }

    public final List<o0mm> n0() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.addAll(this.mm);
        arrayList.addAll(this.mn);
        this.mm.clear();
        this.mn.clear();
        return arrayList;
    }

    public final int nm() {
        return this.nm;
    }

    public final int nn() {
        return this.nn;
    }

    public final int no() {
        return this.no;
    }

    public final mo o() {
        return this.o0n;
    }

    public final int o0() {
        return this.on.size();
    }

    public final o0nm o00() {
        return this.o0o;
    }

    public final omn o0m() {
        return this.ooo;
    }

    public final List<o0mm> o0n() {
        List<o0mm> arrayList;
        int i = this.n;
        if (i == 1 || i == 3) {
            arrayList = new ArrayList<>();
            int iMin = Math.min(this.o0, this.om.size());
            for (int i2 = 0; i2 < iMin; i2++) {
                arrayList.add(this.om.get(i2));
            }
        } else {
            arrayList = i == 2 ? m(1) : null;
        }
        if (arrayList != null) {
            arrayList.size();
        }
        if (arrayList != null && arrayList.size() > 0) {
            this.om.removeAll(arrayList);
        }
        return arrayList;
    }

    public final o00n o0o() {
        return this.o0m;
    }

    public final o0mm om() {
        return this.m0.remove(0);
    }

    public final boolean on() {
        return this.m0.size() == 0 && this.om.size() == 0;
    }

    public final int oo() {
        return this.m0.size();
    }

    public final boolean oo0() {
        return this.om.size() == 0 && this.m0.size() == 0 && this.mo.size() == 0 && this.on.size() == 0;
    }

    public final o0mm oom() {
        o0mm o0mmVarOm0 = om0();
        o0mm o0mmVarOmn = omn();
        return n0.o(o0mmVarOm0, o0mmVarOmn) < 0 ? o0mmVarOm0 : o0mmVarOmn;
    }

    public final boolean ooo() {
        return this.nm < this.o0;
    }

    public static double mm(o0mm o0mmVar) {
        on0 on0VarN0o;
        double dO = o00.o(o0mmVar);
        return (o0mmVar.o0on() && dO == 10000.0d && (on0VarN0o = o0mmVar.n0o()) != null) ? on0VarN0o.nn : dO;
    }

    public static void mo(o0mm o0mmVar) {
        on0 on0VarN0o;
        if (!n0(o0mmVar) || o0mmVar.om0m() == 2 || (on0VarN0o = o0mmVar.n0o()) == null) {
            return;
        }
        o0mmVar.toString();
        com.thinkup.core.m.o0.n.o(on0VarN0o, o0mmVar, 3);
    }

    public final void m(o0mm o0mmVar) {
        this.on.remove(o0mmVar);
    }

    public final void m0(o0mm o0mmVar) {
        synchronized (this.oon) {
            try {
                if (this.oon.size() == 0) {
                    this.oon.add(o0mmVar);
                } else {
                    double dO = o00.o(o0mmVar);
                    int i = 0;
                    while (true) {
                        if (i >= this.oon.size()) {
                            break;
                        }
                        if (dO > o00.o(this.oon.get(i))) {
                            this.oon.add(i, o0mmVar);
                            break;
                        } else {
                            if (i == this.oon.size() - 1) {
                                this.oon.add(o0mmVar);
                                break;
                            }
                            i++;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(o0mm o0mmVar) {
        this.n0.remove(o0mmVar);
    }

    public final void o(List<o0mm> list) {
        this.on.addAll(list);
    }

    public final void o0(o0mm o0mmVar) {
        mo moVar = this.o0n;
        if (moVar != null) {
            moVar.o(o0mmVar);
        }
    }

    public final void om(o0mm o0mmVar) {
        on0 on0VarN0m;
        if (o0mmVar == null || !o0mmVar.oo0() || (on0VarN0m = o0mmVar.n0m()) == null) {
            return;
        }
        on0VarN0m.o(this.oo0);
    }

    public final boolean on(o0mm o0mmVar) {
        omn omnVar = this.oo0;
        boolean z = false;
        if (omnVar != null && o0mmVar != null) {
            o0mm o0mmVarO = omnVar.o();
            if (o0mmVarO == null || n0.o(o0mmVar, o0mmVarO) < 0 || (n0.o(o0mmVar, o0mmVarO) == 0 && o0mmVar.oo0o() < o0mmVarO.oo0o())) {
                z = true;
            }
            if (z) {
                this.oo0.o(o0mmVar);
            }
            if (o0mmVarO == null) {
                return z;
            }
            if (z) {
                this.oo0.m(o0mmVarO);
                return z;
            }
            o0mm o0mmVarM = this.oo0.m();
            if (o0mmVarM == null || n0.o(o0mmVar, o0mmVarM) < 0 || (n0.o(o0mmVar, o0mmVarM) == 0 && o0mmVar.oo0o() < o0mmVarM.oo0o())) {
                this.oo0.m(o0mmVar);
            }
        }
        return z;
    }

    public final void oo(o0mm o0mmVar) {
        on0 on0VarN0o;
        if (o0mmVar == null || !o0mmVar.oo0() || (on0VarN0o = o0mmVar.n0o()) == null) {
            return;
        }
        on0VarN0o.o(this.oo0);
    }

    private boolean mn(o0mm o0mmVar) {
        return o(o0mmVar, true);
    }

    public static String n(List<o0mm> list) {
        String str = "";
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                str = str + ",";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(list.get(i).n0());
            str = str + sb.toString();
        }
        return str;
    }

    public final void m(List<o0mm> list) {
        this.n0.addAll(list);
    }

    public final void o(o0mm o0mmVar) {
        this.on.add(o0mmVar);
    }

    public static void o0(o0mm o0mmVar, com.thinkup.core.common.on.n0 n0Var) {
        if (n0(o0mmVar)) {
            o0mmVar.toString();
            com.thinkup.core.common.on.n0 n0VarNmm = n0Var.nmm();
            on0 on0VarN0o = o0mmVar.n0o();
            if (on0VarN0o != null) {
                com.thinkup.core.m.o0.n.o(on0VarN0o, new mnn(5, o0mmVar, n0VarNmm), true, 24);
            }
        }
    }

    public final List<o0mm> m(int i) {
        List<o0mm> list;
        int iMin;
        if (i != 2) {
            list = this.om;
        } else {
            list = this.m0;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() != 0) {
            int i2 = 0;
            o0mm o0mmVar = list.get(0);
            if (i == 2) {
                arrayList.add(o0mmVar);
            } else {
                o0mm o0mmVarO = o(true);
                int i3 = this.n;
                if (i3 == 1) {
                    int i4 = this.o0 - this.nm;
                    list.size();
                    int iMin2 = Math.min(i4, list.size());
                    if (iMin2 > 0) {
                        while (i2 < iMin2) {
                            o0mm o0mmVar2 = list.get(i2);
                            if (n0.o(o0mmVar2, o0mmVarO) >= 0) {
                                break;
                            }
                            arrayList.add(o0mmVar2);
                            i2++;
                        }
                    }
                } else if (i3 == 2) {
                    boolean z = n0.o(o0mmVar, o0mmVarO) < 0;
                    if (this.o00 == 0 && z) {
                        double dO = o00.o(o0mmVar);
                        int size = list.size();
                        while (i2 < size) {
                            o0mm o0mmVar3 = list.get(i2);
                            if (o00.o(o0mmVar3) == dO) {
                                arrayList.add(o0mmVar3);
                            }
                            i2++;
                        }
                        this.o00 = arrayList.size();
                    }
                } else if (i3 == 3 && this.nm == 0 && (iMin = Math.min(this.o0, list.size())) > 0) {
                    while (i2 < iMin) {
                        o0mm o0mmVar4 = list.get(i2);
                        if (n0.o(o0mmVar4, o0mmVarO) >= 0) {
                            break;
                        }
                        arrayList.add(o0mmVar4);
                        i2++;
                    }
                    arrayList.size();
                }
            }
            if (arrayList.size() > 0) {
                list.removeAll(arrayList);
            }
        }
        return arrayList;
    }

    public final void o(o0mm o0mmVar, int i) {
        synchronized (this.mo) {
            try {
                Iterator<om> it = this.mo.iterator();
                int i2 = 0;
                while (it.hasNext() && n0.o(it.next().o, o0mmVar) < 0) {
                    i2++;
                }
                this.mo.add(i2, new om(o0mmVar, i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final TURequestingInfo oo(o0mm o0mmVar, com.thinkup.core.common.on.n0 n0Var) {
        List listSynchronizedList;
        List listSynchronizedList2;
        synchronized (this.on) {
            try {
                listSynchronizedList = null;
                for (o0mm o0mmVar2 : this.on) {
                    if (n0.o(o0mmVar2, o0mmVar) < 0) {
                        Objects.toString(o0mmVar2);
                        com.thinkup.core.common.on.n0 n0VarNmm = n0Var.nmm();
                        mo0.o(n0VarNmm, o0mmVar2, 0, false);
                        mn mnVarO = mn.o(n0VarNmm, (TUBaseAdAdapter) null, 2);
                        if (mnVarO != null) {
                            if (listSynchronizedList == null) {
                                listSynchronizedList = Collections.synchronizedList(new ArrayList());
                            }
                            listSynchronizedList.add(mnVarO);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (listSynchronizedList != null && listSynchronizedList.size() > 0) {
            Collections.sort(listSynchronizedList, new Comparator<TUAdInfo>() { // from class: com.thinkup.core.common.oom.on.1
                public AnonymousClass1() {
                }

                private static int o(TUAdInfo tUAdInfo, TUAdInfo tUAdInfo2) {
                    if (tUAdInfo.getEcpm() > tUAdInfo2.getEcpm()) {
                        return -1;
                    }
                    return tUAdInfo.getEcpm() < tUAdInfo2.getEcpm() ? 1 : 0;
                }

                @Override // java.util.Comparator
                public final /* synthetic */ int compare(TUAdInfo tUAdInfo, TUAdInfo tUAdInfo2) {
                    TUAdInfo tUAdInfo3 = tUAdInfo;
                    TUAdInfo tUAdInfo4 = tUAdInfo2;
                    if (tUAdInfo3.getEcpm() > tUAdInfo4.getEcpm()) {
                        return -1;
                    }
                    return tUAdInfo3.getEcpm() < tUAdInfo4.getEcpm() ? 1 : 0;
                }
            });
        }
        if (this.n0.size() > 0) {
            synchronized (this.n0) {
                try {
                    listSynchronizedList2 = null;
                    for (o0mm o0mmVar3 : this.n0) {
                        Objects.toString(o0mmVar3);
                        com.thinkup.core.common.on.n0 n0VarNmm2 = n0Var.nmm();
                        mo0.o(n0VarNmm2, o0mmVar3, 0, false);
                        mo0.o(n0VarNmm2);
                        mn mnVarO2 = mn.o(n0VarNmm2, (TUBaseAdAdapter) null);
                        if (mnVarO2 != null) {
                            if (listSynchronizedList2 == null) {
                                listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
                            }
                            listSynchronizedList2.add(mnVarO2);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            listSynchronizedList2 = null;
        }
        if (listSynchronizedList == null && listSynchronizedList2 == null) {
            return null;
        }
        return new o0on(listSynchronizedList, listSynchronizedList2);
    }

    private static boolean n0(o0mm o0mmVar) {
        if (o0mmVar == null) {
            return false;
        }
        int iMo = o0mmVar.mo();
        return iMo == 4 || iMo == 3;
    }

    private double n(boolean z) {
        synchronized (this.oon) {
            try {
                int size = this.oon.size();
                if (size == 0) {
                    return AudioStats.AUDIO_AMPLITUDE_NONE;
                }
                int i = this.m - 1;
                int i2 = size - 1;
                if (z && i2 < i) {
                    return AudioStats.AUDIO_AMPLITUDE_NONE;
                }
                return o00.o(this.oon.get(Math.min(i, i2)));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(int i, int i2) {
        this.no += i;
        if (i2 != 2) {
            this.nm += i;
        } else {
            this.nn += i;
        }
    }

    public final void o(int i) {
        if (this.n == 2 && i == 1) {
            this.o00--;
        }
    }

    public static void n(o0mm o0mmVar, com.thinkup.core.common.on.n0 n0Var) {
        if (o0mmVar != null && o0mmVar.oo0() && o0mmVar.mnn() == 2) {
            o(o0mmVar, n0Var.nmm(), true, 22);
        }
    }

    public static void o(o0mm o0mmVar, com.thinkup.core.common.on.n0 n0Var) {
        on0 on0VarN0m;
        if (o0mmVar == null || !o0mmVar.oo0() || (on0VarN0m = o0mmVar.n0m()) == null) {
            return;
        }
        String errorMsg = on0VarN0m.getErrorMsg();
        if (TextUtils.isEmpty(errorMsg) || !errorMsg.contains("200000")) {
            return;
        }
        com.thinkup.core.m.o0.n.o(on0VarN0m, new mnn(5, o0mmVar, n0Var), true, 31);
    }

    private static void o(on0 on0Var, o0mm o0mmVar, com.thinkup.core.common.on.n0 n0Var) {
        mnn mnnVar = new mnn(6, o0mmVar, n0Var, on0Var.getSortPrice());
        o(mnnVar, o0mmVar);
        com.thinkup.core.m.o0.n.o(on0Var, mnnVar, true, 23);
    }

    private static void o(mnn mnnVar, o0mm o0mmVar) {
        if (o0mmVar != null) {
            int iM0o0 = o0mmVar.m0o0();
            if (iM0o0 == 1) {
                mnnVar.o0(o0mmVar.o0mn());
            } else if (iM0o0 == 2) {
                mnnVar.m(o0mmVar.m0om());
                mnnVar.o0(o0mmVar.m0oo());
            }
        }
    }

    public final o0mm o(boolean z) {
        synchronized (this.oon) {
            try {
                int size = this.oon.size();
                if (size == 0) {
                    return null;
                }
                int i = this.m - 1;
                int i2 = size - 1;
                if (z && i2 < i) {
                    return null;
                }
                o0mm o0mmVar = this.oon.get(Math.min(i, i2));
                o00.o(o0mmVar);
                return o0mmVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void m(o0mm o0mmVar, com.thinkup.core.common.on.n0 n0Var) {
        on0 on0VarN0m;
        if (o0mmVar != null) {
            try {
                if (!o0mmVar.oo0() || (on0VarN0m = o0mmVar.n0m()) == null || n0Var == null) {
                    return;
                }
                if (o0mmVar.omo() == -11) {
                    mnn mnnVar = new mnn(6, o0mmVar, n0Var, on0VarN0m.getSortPrice());
                    o(mnnVar, o0mmVar);
                    com.thinkup.core.m.o0.n.o(on0VarN0m, mnnVar, true, 23);
                } else if (o0mmVar.omo() == -13) {
                    mnn mnnVar2 = new mnn(9, o0mmVar, n0Var, on0VarN0m.getSortPrice());
                    o(mnnVar2, o0mmVar);
                    com.thinkup.core.m.o0.n.o(on0VarN0m, mnnVar2, true, 33);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void o(com.thinkup.core.common.on.n0 n0Var) {
        ArrayList arrayList = new ArrayList(5);
        synchronized (this.oon) {
            o(arrayList, this.oon);
        }
        synchronized (this.on) {
            o(arrayList, this.on);
        }
        Iterator<o0mm> it = arrayList.iterator();
        while (it.hasNext()) {
            o(it.next(), n0Var, false, 21);
        }
    }

    private static void m(on0 on0Var, o0mm o0mmVar, com.thinkup.core.common.on.n0 n0Var) {
        mnn mnnVar = new mnn(9, o0mmVar, n0Var, on0Var.getSortPrice());
        o(mnnVar, o0mmVar);
        com.thinkup.core.m.o0.n.o(on0Var, mnnVar, true, 33);
    }

    public final synchronized void m(o0mm o0mmVar, int i) {
        List<o0mm> list;
        try {
            if (i != 2) {
                list = this.om;
            } else {
                list = this.m0;
            }
            synchronized (list) {
                o00.o(list, o0mmVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void o(o0mm o0mmVar, com.thinkup.core.common.on.n0 n0Var, boolean z, int i) {
        on0 on0VarN0o = o0mmVar.n0o();
        if (on0VarN0o != null) {
            com.thinkup.core.m.o0.n.o(on0VarN0o, new mnn(2, o0mmVar, n0Var), z, i);
        }
    }

    private void o(List<o0mm> list, List<o0mm> list2) {
        int iO0n0;
        int size = list2.size();
        int size2 = this.oon.size();
        for (int i = 0; i < size; i++) {
            o0mm o0mmVar = list2.get(i);
            if (o0mmVar.oo0() && (iO0n0 = o0mmVar.o0n0()) > 0 && iO0n0 <= size2 && n0.o(o0mmVar, this.oon.get(iO0n0 - 1)) > 0) {
                list.add(o0mmVar);
            }
        }
    }

    public final o0mm m(boolean z) {
        o0mm o0mmVarO;
        if (!z || (o0mmVarO = this.oo0.o()) == null) {
            return null;
        }
        if (!o0mmVarO.oo0()) {
            o0mmVarO.toString();
            return null;
        }
        if (o0mmVarO.o0nn() == 1) {
            return null;
        }
        synchronized (this.on) {
            for (o0mm o0mmVar : this.on) {
                if (n0.o(o0mmVar, o0mmVarO) < 0) {
                    o0mmVar.toString();
                    return null;
                }
            }
            synchronized (this.mo) {
                Iterator<om> it = this.mo.iterator();
                while (it.hasNext()) {
                    o0mm o0mmVar2 = it.next().o;
                    if (n0.o(o0mmVar2, o0mmVarO) < 0) {
                        o0mmVar2.toString();
                        return null;
                    }
                }
                o0mmVarO.toString();
                return o0mmVarO;
            }
        }
    }

    public final boolean o(o0mm o0mmVar, boolean z) {
        double dO;
        if (o0mmVar.onnn()) {
            return true;
        }
        double dO2 = o00.o(o0mmVar);
        double dN = n(true);
        synchronized (this.on) {
            try {
                Iterator<o0mm> it = this.on.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        dO = AudioStats.AUDIO_AMPLITUDE_NONE;
                        break;
                    }
                    o0mm next = it.next();
                    dO = o00.o(next);
                    if (z) {
                        if (next.oo0() && dO > o00.o(o0mmVar)) {
                            break;
                        }
                    } else if (dO > o00.o(o0mmVar)) {
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dO2 > Math.max(dN, dO);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean o(com.thinkup.core.common.on.o0mm r4, com.thinkup.core.common.oom.mm r5) {
        /*
            int r0 = r4.nnn()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto La
            r0 = r2
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 == 0) goto L2c
            int r4 = r4.oom()
            if (r4 == r2) goto L25
            r3 = 3
            if (r4 == r3) goto L25
            r3 = 6
            if (r4 == r3) goto L1d
            r3 = 7
            if (r4 == r3) goto L25
            goto L2c
        L1d:
            boolean r4 = r5.on
            if (r4 == 0) goto L22
            return r1
        L22:
            r5.on = r2
            return r0
        L25:
            boolean r4 = r5.om
            if (r4 == 0) goto L2a
            return r1
        L2a:
            r5.om = r2
        L2c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.oom.on.o(com.thinkup.core.common.on.o0mm, com.thinkup.core.common.oom.mm):boolean");
    }

    public final void m(com.thinkup.core.common.on.n0 n0Var) {
        o0mm o0mmVar;
        synchronized (this.om) {
            try {
                for (o0mm o0mmVar2 : this.om) {
                    if (o0mmVar2 != null && o0mmVar2.oo0()) {
                        n(o0mmVar2, n0Var);
                    }
                }
                this.om.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.mo) {
            try {
                for (om omVar : this.mo) {
                    if (omVar != null && (o0mmVar = omVar.o) != null && o0mmVar.oo0()) {
                        n(omVar.o, n0Var);
                    }
                }
                this.mo.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.m0) {
            this.m0.clear();
        }
    }

    public static void o(Context context, String str, String str2, o0mm o0mmVar, o0mm o0mmVar2) {
        o0nm.o oVar;
        o0nm.o oVar2 = null;
        if (o0mmVar != null) {
            o0nm.o oVar3 = new o0nm.o(o0mmVar, o0mmVar.n0o());
            oVar = null;
            oVar2 = oVar3;
        } else {
            oVar = o0mmVar2 != null ? new o0nm.o(o0mmVar2, o0mmVar2.n0o()) : null;
        }
        om0.o(context).o(str, str2, oVar2, oVar);
    }

    public static void o(Context context, String str) {
        om0.o(context).o(str);
    }

    public static void o(String str) {
        com.thinkup.core.common.o0.o().m(str);
    }

    public static boolean o(String str, o0mm o0mmVar, com.thinkup.core.common.on.n0 n0Var) {
        boolean z = false;
        try {
            if (o0mmVar.oo0()) {
                on0 on0VarN0o = o0mmVar.n0o();
                com.thinkup.core.m.n.o().o(str, on0VarN0o);
                if (on0VarN0o != null && on0VarN0o.o()) {
                    z = true;
                }
                if (z && on0VarN0o != null) {
                    com.thinkup.core.m.o0.n.o(on0VarN0o, new mnn(1, o0mmVar, n0Var), true, 25);
                }
            }
        } catch (Throwable unused) {
        }
        return z;
    }

    public final long o(boolean z, long j) {
        if (this.m0.size() <= 0) {
            return -1L;
        }
        if (this.om.size() == 0 && z) {
            return 0L;
        }
        return j;
    }

    public static o0mm o(Map<String, oo> map) {
        o0mm o0mmVar;
        Iterator<Map.Entry<String, oo>> it = map.entrySet().iterator();
        o0mm o0mmVar2 = null;
        if (it != null) {
            while (it.hasNext()) {
                oo value = it.next().getValue();
                if (value != null && !value.mo && (o0mmVar = value.n) != null && (o0mmVar2 == null || n0.o(o0mmVar, o0mmVar2) < 0)) {
                    o0mmVar2 = o0mmVar;
                }
            }
        }
        return o0mmVar2;
    }

    public final boolean o(boolean z, o0mm o0mmVar) {
        o0mm o0mmVar2;
        if (!z) {
            return false;
        }
        synchronized (this.on) {
            try {
                o0mmVar2 = null;
                for (o0mm o0mmVar3 : this.on) {
                    if (n0.o(o0mmVar3, o0mmVar2) < 0) {
                        o0mmVar2 = o0mmVar3;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        o0mm o0mmVarOom = oom();
        if (n0.o(o0mmVar2, o0mmVarOom) >= 0) {
            o0mmVar2 = o0mmVarOom;
        }
        return n0.o(o0mmVar, o0mmVar2) <= 0;
    }

    public final Map<String, Double> o(List<o0mm> list, o0mm o0mmVar) {
        HashMap map = new HashMap();
        double d = this.oom;
        double dO = o00.o(o0mmVar);
        if (dO > d) {
            d = dO;
        }
        if (list != null) {
            for (o0mm o0mmVar2 : list) {
                double dO0mn = o0mmVar2.o0mn();
                String strOnn = o0mmVar2.onn();
                if (dO0mn <= d) {
                    dO0mn = d;
                }
                map.put(strOnn, Double.valueOf(dO0mn));
            }
        }
        return map;
    }
}
