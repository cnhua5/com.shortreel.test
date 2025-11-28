package com.thinkup.basead.ui.improveclick.incentivetask;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.thinkup.core.common.o0n.n;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public abstract class BaseIncentiveTaskView extends RelativeLayout {
    protected o m;
    n o;

    public interface o {
        void m();

        void o();

        void o(int i);

        void o(long j);
    }

    public BaseIncentiveTaskView(Context context) {
        this(context, null);
    }

    public void initSetting(ooo oooVar, oon oonVar, long j, o oVar) {
        this.m = oVar;
        n nVar = new n(oonVar.onmn(), new Runnable() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView.1
            @Override // java.lang.Runnable
            public final void run() {
                o oVar2 = BaseIncentiveTaskView.this.m;
                if (oVar2 != null) {
                    oVar2.o();
                }
            }
        }, true);
        this.o = nVar;
        nVar.o();
        setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        });
    }

    public final void m() {
        n nVar = this.o;
        if (nVar != null) {
            nVar.n();
        }
    }

    public abstract void o();

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m();
    }

    public void onPause() {
        n nVar = this.o;
        if (nVar != null) {
            nVar.m();
        }
    }

    public void onResume() {
        n nVar = this.o;
        if (nVar != null) {
            nVar.o();
        }
    }

    public void release() {
        m();
    }

    public BaseIncentiveTaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseIncentiveTaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        o();
    }
}
