package com.thinkup.basead.ui.component.emdcardimprove;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.ScanningAnimButton;
import com.thinkup.basead.ui.o.o.oo;
import com.thinkup.basead.ui.om.m;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ui.component.RoundImageView;

/* loaded from: classes7.dex */
public class RPSecondEndCardView extends SecondEndCardView {
    private oo mo;

    public RPSecondEndCardView(Context context) {
        super(context);
    }

    private void o0() {
        oo ooVar = this.mo;
        if (ooVar != null) {
            ooVar.m();
        }
    }

    private void oo() {
        oo ooVar = this.mo;
        if (ooVar != null) {
            ooVar.n();
        }
    }

    @Override // com.thinkup.basead.ui.component.emdcardimprove.SecondEndCardView
    public final void m() {
        RelativeLayout relativeLayout = this.o;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.component.emdcardimprove.RPSecondEndCardView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.o oVar = RPSecondEndCardView.this.on;
                    if (oVar != null) {
                        oVar.o(15, 33);
                    }
                }
            });
        }
        ScanningAnimButton scanningAnimButton = this.om;
        if (scanningAnimButton != null) {
            scanningAnimButton.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.component.emdcardimprove.RPSecondEndCardView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.o oVar = RPSecondEndCardView.this.on;
                    if (oVar != null) {
                        oVar.o(15, 34);
                    }
                }
            });
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.component.emdcardimprove.RPSecondEndCardView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.o oVar = RPSecondEndCardView.this.on;
                if (oVar != null) {
                    oVar.o(15, 35);
                }
            }
        });
    }

    @Override // com.thinkup.basead.ui.component.emdcardimprove.SecondEndCardView
    public final int n() {
        return o0o.o(getContext(), "myoffer_endcard_improve_rp_second_endcard", "layout");
    }

    @Override // com.thinkup.basead.ui.component.emdcardimprove.SecondEndCardView
    public final void o() {
        super.o();
        RoundImageView roundImageView = this.m;
        if (roundImageView != null) {
            roundImageView.setRadiusInDip(12);
        }
    }

    @Override // com.thinkup.basead.ui.component.emdcardimprove.SecondEndCardView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ScanningAnimButton scanningAnimButton = this.om;
        if (scanningAnimButton != null) {
            oo ooVar = this.mo;
            if (ooVar != null) {
                ooVar.o0();
            }
            oo ooVar2 = new oo(scanningAnimButton);
            this.mo = ooVar2;
            ooVar2.o();
        }
    }

    @Override // com.thinkup.basead.ui.component.emdcardimprove.SecondEndCardView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            oo ooVar = this.mo;
            if (ooVar != null) {
                ooVar.n();
                return;
            }
            return;
        }
        oo ooVar2 = this.mo;
        if (ooVar2 != null) {
            ooVar2.m();
        }
    }

    public void stopAnimation() {
        oo ooVar = this.mo;
        if (ooVar != null) {
            ooVar.o0();
            this.mo = null;
        }
    }

    public RPSecondEndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RPSecondEndCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    private void o(View view) {
        if (view == null) {
            return;
        }
        oo ooVar = this.mo;
        if (ooVar != null) {
            ooVar.o0();
        }
        oo ooVar2 = new oo(view);
        this.mo = ooVar2;
        ooVar2.o();
    }
}
