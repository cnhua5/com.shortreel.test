package com.thinkup.core.common.oo0;

import android.content.Context;
import com.thinkup.core.common.n0.o0.o0;
import com.thinkup.core.common.n0.o0o;
import com.thinkup.core.common.no;
import com.thinkup.core.common.on.o0n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class om extends no<o0n> {
    private static volatile om on;

    private om(Context context) {
        super(context);
    }

    public static om o(Context context) {
        if (on == null) {
            synchronized (om.class) {
                try {
                    if (on == null) {
                        on = new om(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return on;
    }

    @Override // com.thinkup.core.common.no
    public final void o(List<o0n> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<o0n> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().o().toString());
        }
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mVarM != null) {
            if (mVarM.m0o() != 1) {
                com.thinkup.core.common.n0.o0 o0Var = new com.thinkup.core.common.n0.o0(this.o0, mVarM.m0o(), arrayList);
                o0Var.o0n();
                o0Var.o(0, (o0o) null);
                return;
            } else {
                com.thinkup.core.common.n0.o0.o oVar = new com.thinkup.core.common.n0.o0.o(arrayList);
                oVar.o(1, mVarM.m00());
                oVar.o();
                oVar.o((o0.o) null);
                return;
            }
        }
        com.thinkup.core.common.n0.o0 o0Var2 = new com.thinkup.core.common.n0.o0(this.o0, 0, arrayList);
        o0Var2.o0n();
        o0Var2.o(0, (o0o) null);
    }
}
