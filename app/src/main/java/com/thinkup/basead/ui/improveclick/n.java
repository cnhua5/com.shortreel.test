package com.thinkup.basead.ui.improveclick;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import java.util.Map;

/* loaded from: classes7.dex */
public final class n extends m {
    public static final int m = 3;
    public static final int n = 4;
    public static final int n0 = 5;
    public static final int o = 2;
    boolean nm = false;
    com.thinkup.basead.ui.n.o no;

    public interface o {
        void m();

        View n();

        View o();

        void o(boolean z);

        void o0();
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o(Context context, ooo oooVar, oom oomVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, m.o oVar) {
        super.o(context, oooVar, oomVar, viewGroup, relativeLayout, view, i, oVar);
        int iOono = oomVar.nn.oono();
        if (iOono == 2) {
            this.no = new com.thinkup.basead.ui.n.m(context, oooVar, oomVar, oVar, i, viewGroup);
            return;
        }
        if (iOono == 3) {
            this.no = new com.thinkup.basead.ui.n.n(context, oooVar, oomVar, oVar, i, viewGroup);
        } else if (iOono == 4) {
            this.no = new com.thinkup.basead.ui.n.oo(context, oooVar, oomVar, oVar, i, viewGroup);
        } else {
            if (iOono != 5) {
                return;
            }
            this.no = new com.thinkup.basead.ui.n.o0(context, oooVar, oomVar, oVar, i, viewGroup);
        }
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o(int i, Map<String, Object> map) {
        com.thinkup.basead.ui.n.o oVar;
        if (i == 102) {
            if (this.nm || (oVar = this.no) == null) {
                return;
            }
            oVar.o();
            return;
        }
        if (i == 103) {
            if (!this.nm) {
                com.thinkup.basead.ui.n.o oVar2 = this.no;
                if (oVar2 != null) {
                    oVar2.o(this.mo);
                    return;
                }
                return;
            }
            if (com.thinkup.basead.m.oo.oo(this.oo, this.om)) {
                return;
            }
            com.thinkup.core.common.oo0.oo.o(this.oo, this.om, com.thinkup.basead.m.oo.o(this.om, this.on.getContext()));
            return;
        }
        if (i == 112) {
            o();
            return;
        }
        if (i == 113) {
            this.nm = true;
            com.thinkup.basead.ui.n.o oVar3 = this.no;
            if (oVar3 != null) {
                oVar3.o0();
                return;
            }
            return;
        }
        if (i != 125) {
            return;
        }
        Object obj = map.get(om.o.mm);
        if (((obj == null || !(obj instanceof Integer)) ? 0 : ((Integer) obj).intValue()) == 1) {
            o();
        }
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o() {
        com.thinkup.basead.ui.n.o oVar = this.no;
        if (oVar != null) {
            oVar.oo();
            this.no = null;
        }
    }

    private void o(o oVar) {
        com.thinkup.basead.ui.n.o oVar2 = this.no;
        if (oVar2 != null) {
            oVar2.o(oVar);
        }
    }
}
