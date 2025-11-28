package com.thinkup.basead.ui.improveclick;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.GuideToClickView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.mon;
import java.util.Map;

/* loaded from: classes7.dex */
public final class o0 extends m {
    boolean m = false;
    boolean n = false;
    GuideToClickView o;

    private void m() {
        GuideToClickView guideToClickView;
        if (this.mo == null || (guideToClickView = this.o) == null) {
            return;
        }
        mon.o((View) guideToClickView);
        this.mo.addView(this.o, new RelativeLayout.LayoutParams(-1, -1));
    }

    private void n() {
        GuideToClickView guideToClickView = this.o;
        if (guideToClickView != null) {
            guideToClickView.setVisibility(8);
        }
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o() {
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o(Context context, ooo oooVar, oom oomVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, m.o oVar) {
        super.o(context, oooVar, oomVar, viewGroup, relativeLayout, view, i, oVar);
        GuideToClickView guideToClickView = new GuideToClickView(this.o0);
        this.o = guideToClickView;
        guideToClickView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.improveclick.o0.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m.o oVar2 = o0.this.mn;
                if (oVar2 != null) {
                    oVar2.o(1, 12);
                }
            }
        });
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o(int i, Map<String, Object> map) {
        if (i == 103) {
            if (m.o(map) || this.m0 != 1 || this.m || !this.n || this.o == null) {
                return;
            }
            m();
            return;
        }
        if (i == 113) {
            this.m = true;
            GuideToClickView guideToClickView = this.o;
            if (guideToClickView != null) {
                guideToClickView.setVisibility(8);
                return;
            }
            return;
        }
        if (i != 116) {
            switch (i) {
                case 106:
                    if (this.m0 == 3 && com.thinkup.basead.m.oo.m(this.oo)) {
                        m();
                        break;
                    }
                    break;
                case 107:
                case 108:
                    this.n = true;
                    break;
            }
            return;
        }
        if (this.m0 != 3 || com.thinkup.basead.m.oo.m(this.oo)) {
            return;
        }
        m();
    }
}
