package com.thinkup.basead.ui.n;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.basead.ui.CountDownView;
import com.thinkup.basead.ui.GuideToClickView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.improveclick.n;
import com.thinkup.basead.ui.simpleview.SimpleCircleView;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.mon;

/* loaded from: classes7.dex */
public final class m extends o {
    private GuideToClickView nn;
    private SimpleCircleView o00;

    /* renamed from: com.thinkup.basead.ui.n.m$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            m mVar = m.this;
            m.o oVar = mVar.oo;
            if (oVar != null) {
                oVar.o(14, 26);
            } else {
                mVar.o0();
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.n.m$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            n.o oVar = m.this.m0;
            if (oVar != null) {
                oVar.m();
            }
        }
    }

    public m(Context context, ooo oooVar, oom oomVar, m.o oVar, int i, ViewGroup viewGroup) {
        super(context, oooVar, oomVar, oVar, i, viewGroup);
    }

    @Override // com.thinkup.basead.ui.n.o
    public final void o(ViewGroup viewGroup) {
        super.o(viewGroup);
        this.o00 = new SimpleCircleView(this.o);
        GuideToClickView guideToClickView = new GuideToClickView(this.o);
        this.nn = guideToClickView;
        guideToClickView.hideBackground();
        viewGroup.addView(this.o00, -1, -1);
        viewGroup.addView(this.nn, -1, -1);
        m(this.n.nn.oonm());
        this.nn.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.n.m.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m mVar = m.this;
                m.o oVar = mVar.oo;
                if (oVar != null) {
                    oVar.o(14, 26);
                } else {
                    mVar.o0();
                }
            }
        });
        n.o oVar = this.m0;
        if (oVar != null) {
            oVar.o(true);
        }
    }

    @Override // com.thinkup.basead.ui.n.o
    public final void o0() {
        super.o0();
        GuideToClickView guideToClickView = this.nn;
        if (guideToClickView != null) {
            mon.o((View) guideToClickView);
        }
        SimpleCircleView simpleCircleView = this.o00;
        if (simpleCircleView != null) {
            mon.o(simpleCircleView);
        }
        n();
        CountDownView countDownView = this.nm;
        if (countDownView != null) {
            countDownView.refresh(this.no);
            this.nm.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.n.m.2
                public AnonymousClass2() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    n.o oVar = m.this.m0;
                    if (oVar != null) {
                        oVar.m();
                    }
                }
            });
        }
        n.o oVar = this.m0;
        if (oVar != null) {
            oVar.o(false);
        }
    }
}
