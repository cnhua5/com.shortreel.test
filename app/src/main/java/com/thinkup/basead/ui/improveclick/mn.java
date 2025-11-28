package com.thinkup.basead.ui.improveclick;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.thinkup.basead.ui.improveclick.n;
import com.thinkup.basead.ui.specialnote.BaseSpecialNoteView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.nn;
import com.thinkup.core.common.ooo.o0o;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class mn {
    protected static final String m = "key_has_endcard_improve";
    private boolean mo;
    ViewGroup n;
    ooo o0;
    private int om;
    private List<m> on;
    oom oo;
    private final String o = getClass().getSimpleName();
    private Map<String, Object> m0 = new HashMap();

    /* renamed from: com.thinkup.basead.ui.improveclick.mn$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ mm o;

        public AnonymousClass1(mm mmVar) {
            mmVar = mmVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseSpecialNoteView baseSpecialNoteView;
            ViewGroup.LayoutParams layoutParamsO = mn.this.o();
            if (mmVar == null || mn.this.o() == null || (baseSpecialNoteView = mmVar.o) == null) {
                return;
            }
            baseSpecialNoteView.setLayoutParams(layoutParamsO);
        }
    }

    /* renamed from: com.thinkup.basead.ui.improveclick.mn$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ int o;

        public AnonymousClass2(int i) {
            i = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            mn.this.m(i);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:171:0x003e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0081 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public mn(android.view.ViewGroup r17, com.thinkup.core.common.on.ooo r18, com.thinkup.core.common.on.oom r19, int r20, com.thinkup.basead.ui.improveclick.m.o r21) {
        /*
            Method dump skipped, instructions count: 800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.improveclick.mn.<init>(android.view.ViewGroup, com.thinkup.core.common.on.ooo, com.thinkup.core.common.on.oom, int, com.thinkup.basead.ui.improveclick.m$o):void");
    }

    public void m(int i) {
        List<m> list = this.on;
        if (list == null || list.size() <= 0) {
            return;
        }
        com.thinkup.core.common.ooo.m.m.o();
        if (!com.thinkup.core.common.ooo.m.m.m()) {
            o0n.m().m(new Runnable() { // from class: com.thinkup.basead.ui.improveclick.mn.2
                final /* synthetic */ int o;

                public AnonymousClass2(int i2) {
                    i = i2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    mn.this.m(i);
                }
            });
            return;
        }
        HashMap map = new HashMap();
        Map<String, Object> map2 = this.m0;
        if (map2 != null) {
            map.putAll(map2);
        }
        map.put(m, Boolean.valueOf(this.mo));
        Iterator<m> it = this.on.iterator();
        while (it.hasNext()) {
            it.next().o(i2, map);
        }
    }

    private boolean m0() {
        if (com.thinkup.basead.m.oo.o(this.oo)) {
            ooo oooVar = this.o0;
            oom oomVar = this.oo;
            if (oooVar != null && oomVar != null) {
                String strValueOf = String.valueOf(oomVar.mm);
                strValueOf.getClass();
                if (strValueOf.equals("4") && (oooVar instanceof nn0)) {
                    boolean z = 1 == ((nn0) oooVar).oom0();
                    if (oomVar.nn.omn() != 1 || ((z || oomVar.nn.onno() != 2) && (!z || oomVar.nn.onnm() != 2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    private boolean mm() {
        oom oomVar = this.oo;
        boolean z = oomVar.mm == 1 && (oomVar.nn.o0on() != 1 || TextUtils.isEmpty(this.oo.nn.o0mo())) && this.oo.nn.onm0() != 1;
        return (z && this.oo.nn.onm0() == 2) ? o0o.m() ? com.thinkup.core.common.ooo.on.o().m(m.o0.nn) : com.thinkup.core.common.ooo.on.o().m(m.o0.nm) : z;
    }

    private boolean mn() {
        if (this.oo.nn.onn0() != 1) {
            oom oomVar = this.oo;
            int i = oomVar.mm;
            if (i != 3) {
                if (i == 4 && oomVar.nn.onn0() == 2 && !com.thinkup.basead.m.oo.o(this.oo)) {
                    return !(TextUtils.isEmpty(this.o0.m0m()) && TextUtils.isEmpty(this.o0.m0o())) && com.thinkup.core.common.ooo.on.o().m(m.o0.m);
                }
                return false;
            }
            if (oomVar.nn.onn0() == 2) {
                if (com.thinkup.basead.m.oo.o(this.oo)) {
                    return false;
                }
                return !(TextUtils.isEmpty(this.o0.m0m()) && TextUtils.isEmpty(this.o0.m0o())) && com.thinkup.core.common.ooo.on.o().m(m.o0.m);
            }
            if (this.oo.nn.onn0() == 3 && this.om == 2 && this.oo.nn.o0om() != 1) {
                return true;
            }
        }
        return false;
    }

    private boolean mo() {
        return this.oo.nn.o0on() == 1;
    }

    private mm n() {
        List<m> list = this.on;
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (m mVar : this.on) {
            if (mVar instanceof mm) {
                return (mm) mVar;
            }
        }
        return null;
    }

    private n o0() {
        List<m> list = this.on;
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (m mVar : this.on) {
            if (mVar instanceof n) {
                return (n) mVar;
            }
        }
        return null;
    }

    private boolean om() {
        oon oonVar = this.oo.nn;
        return oonVar.nmm() || oonVar.nmn() || oonVar.nn0();
    }

    private boolean on() {
        return this.oo.nn.o0n() == 1 && com.thinkup.core.common.ooo.on.o().m(m.o0.mo);
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0056 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:253:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int oo() {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.improveclick.mn.oo():int");
    }

    public abstract ViewGroup.LayoutParams o();

    public final void o(long j) {
        mm mmVarN = n();
        if (mmVarN != null) {
            mmVarN.o(j);
        }
    }

    public final void o(int i) {
        if ((i == 103 || i == 118) && !this.mo && !com.thinkup.basead.m.oo.oo(this.o0, this.oo)) {
            com.thinkup.core.common.oo0.oo.o(this.o0, this.oo, com.thinkup.basead.m.oo.o(this.oo, this.n.getContext()));
        }
        m(i);
    }

    private boolean n(int i) {
        if (i == 2) {
            return this.oo.nn.oono() == 5;
        }
        if (i != 1) {
            return false;
        }
        int iOono = this.oo.nn.oono();
        if (iOono != 2 && iOono != 3 && iOono != 4) {
            return iOono == 5;
        }
        boolean zOo = com.thinkup.basead.m.oo.oo(this.o0, this.oo);
        boolean zM = !zOo;
        if (this.oo.nn.oono() == 4 && !zOo) {
            if (TextUtils.isEmpty(this.oo.nn.omm0())) {
                zM = false;
            } else {
                zM = com.thinkup.core.common.res.o0.o(this.n.getContext()).m(3, nn.o(this.oo.nn.omm0()));
                this.oo.nn.omm0();
            }
        }
        if (zM) {
            if (this.oo.nn.oono() == 3) {
                zM = com.thinkup.core.common.ooo.on.o().m(m.o0.o);
            }
            if (this.oo.nn.oono() == 2) {
                zM = com.thinkup.core.common.ooo.on.o().m(m.o0.mo);
            }
            if (this.oo.nn.oono() == 4) {
                zM = com.thinkup.core.common.ooo.on.o().m(m.o0.o00);
            }
        }
        if (zM && TextUtils.equals(String.valueOf(this.oo.mm), "1") && TextUtils.isEmpty(this.o0.onn())) {
            if (this.oo.nn.o00m() == 1) {
                zM = false;
            }
            if (this.oo.nn.o00n() == 1) {
                return false;
            }
        }
        return zM;
    }

    public final void o(Map<String, Object> map) {
        if (map != null) {
            this.m0.putAll(map);
        }
    }

    public final void o(n.o oVar) {
        n nVar;
        com.thinkup.basead.ui.n.o oVar2;
        List<m> list = this.on;
        if (list == null || list.size() <= 0) {
            nVar = null;
        } else {
            for (m mVar : this.on) {
                if (mVar instanceof n) {
                    nVar = (n) mVar;
                    break;
                }
            }
            nVar = null;
        }
        if (nVar == null || (oVar2 = nVar.no) == null) {
            return;
        }
        oVar2.o(oVar);
    }

    public final Map<String, Object> m() {
        return this.m0;
    }
}
