package com.thinkup.basead.ui.improveclick;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import java.util.Map;

/* loaded from: classes7.dex */
public final class oo extends m {
    com.thinkup.basead.ui.guidetoclickv2.o n;
    boolean o = false;
    boolean m = false;

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o(Context context, ooo oooVar, oom oomVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, m.o oVar) {
        super.o(context, oooVar, oomVar, viewGroup, relativeLayout, view, i, oVar);
        this.n = new com.thinkup.basead.ui.guidetoclickv2.o(context, oooVar, oomVar, i, relativeLayout, view, oVar);
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o(int i, Map<String, Object> map) {
        int i2;
        int i3;
        if (i == 107 || i == 108) {
            if (this.m0 != 1) {
                return;
            }
        } else {
            if (i == 110) {
                com.thinkup.basead.ui.guidetoclickv2.o oVar = this.n;
                if (oVar != null) {
                    if (this.m || (i2 = this.m0) == 1 || i2 == 2) {
                        oVar.o();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 111) {
                com.thinkup.basead.ui.guidetoclickv2.o oVar2 = this.n;
                if (oVar2 != null) {
                    if (this.m || (i3 = this.m0) == 1 || i3 == 2) {
                        oVar2.m();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 113) {
                this.o = true;
            } else {
                if (i == 114) {
                    this.m = true;
                    com.thinkup.basead.ui.guidetoclickv2.o oVar3 = this.n;
                    if (oVar3 != null) {
                        oVar3.o(map);
                        this.n.o();
                        return;
                    }
                    return;
                }
                if (i != 119) {
                    return;
                }
            }
        }
        o();
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o() {
        com.thinkup.basead.ui.guidetoclickv2.o oVar = this.n;
        if (oVar != null) {
            oVar.n();
            this.n = null;
        }
    }
}
