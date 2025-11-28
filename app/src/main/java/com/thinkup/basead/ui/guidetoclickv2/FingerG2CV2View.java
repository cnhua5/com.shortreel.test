package com.thinkup.basead.ui.guidetoclickv2;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.thinkup.basead.ui.GuideToClickView;
import com.thinkup.basead.ui.improveclick.m;

/* loaded from: classes7.dex */
public class FingerG2CV2View extends BaseG2CV2View {
    GuideToClickView o0;
    int oo;

    public FingerG2CV2View(Context context) {
        super(context);
        this.oo = 501;
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o(int i, int i2) {
        setGravity(17);
        GuideToClickView guideToClickView = new GuideToClickView(getContext());
        this.o0 = guideToClickView;
        guideToClickView.setFingerViewMode(this.oo);
        addView(this.o0, -2, -2);
        setClipChildren(false);
        if (this.n != null) {
            setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.FingerG2CV2View.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.o oVar = FingerG2CV2View.this.n;
                    if (oVar != null) {
                        oVar.o(11, 20);
                    }
                }
            });
        }
    }

    public void setFingerViewMode(int i) {
        if (i == 503) {
            setBackgroundColor(Color.parseColor("#66000000"));
        }
        this.oo = i;
        GuideToClickView guideToClickView = this.o0;
        if (guideToClickView != null) {
            guideToClickView.setFingerViewMode(i);
        }
    }
}
