package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.basead.ui.om.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class LetterFullScreenTUView extends FullScreenTUView {
    com.thinkup.basead.m.o0.o nn0;
    int nnm;
    int nnn;
    int nno;
    int o000;
    int o00m;
    int o00o;

    public LetterFullScreenTUView(Context context) {
        super(context);
        this.nno = o0o.o(getContext(), 13.0f);
        this.nnm = o0o.o(getContext(), 60.0f);
        this.nnn = o0o.o(getContext(), 53.0f);
        this.o000 = o0o.o(getContext(), 17.0f);
    }

    private void nmn() {
        this.nno = (this.n - ((int) (((this.o0 - this.nnn) - this.nnm) * 0.49714285714285716d))) / 2;
    }

    @Override // com.thinkup.basead.ui.FullScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final void m() {
        this.nno = (this.n - ((int) (((this.o0 - this.nnn) - this.nnm) * 0.49714285714285716d))) / 2;
        super.m();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.o0o.getLayoutParams();
        int i = this.o000;
        layoutParams.setMargins(i, this.nnm, i, this.nnn);
        int i2 = this.nno;
        setPadding(i2, 0, i2, 0);
    }

    @Override // com.thinkup.basead.ui.FullScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final void m0() {
        super.m0();
        com.thinkup.basead.m.o0.o oVar = new com.thinkup.basead.m.o0.o(getContext());
        this.nn0 = oVar;
        oVar.o(this.moo, this.mo0, new m.o() { // from class: com.thinkup.basead.ui.LetterFullScreenTUView.2
            @Override // com.thinkup.basead.ui.om.m.o
            public final void o(int i, int i2) {
                LetterFullScreenTUView.this.o(i, i2);
            }
        });
        this.nn0.o(this, this.o0o.getId());
        this.nn0.o(this.n - (this.nno * 2));
        this.o00o = (this.n - (this.nno * 2)) - (this.o000 * 2);
        if (!o(this.mo)) {
            this.o00m = this.nn0.m();
            this.o00o = ((this.o00o + this.nn0.o()) - this.o00m) - this.nn0.m();
        }
        this.mnn = this.nn0.o0();
    }

    @Override // com.thinkup.basead.ui.FullScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final void m0o() {
        if (o(this.mo)) {
            super.m0o();
        } else {
            mn0().setVisibility(8);
        }
    }

    @Override // com.thinkup.basead.ui.FullScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final void mom() {
        super.mom();
        Drawable drawableM = this.o0n.m();
        if (drawableM != null) {
            setBackgroundDrawable(drawableM);
        }
    }

    @Override // com.thinkup.basead.ui.FullScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final void moo() {
        nmm();
        if (o(this.mo)) {
            PanelView panelViewMn0 = mn0();
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) panelViewMn0.getLayoutParams();
            layoutParams.addRule(3, this.o0n.getId());
            layoutParams.height = -2;
            layoutParams.bottomMargin = this.nn0.m();
            layoutParams.addRule(12, 0);
            panelViewMn0.setPadding(0, o0o.o(getContext(), 30.0f), 0, (((this.nn0.m() / 129) * 69) + this.nn0.o()) - layoutParams.bottomMargin);
            panelViewMn0.setBackgroundColor(-1);
            this.o0n.getLayoutParams().height = this.o00o;
        } else {
            ((RelativeLayout.LayoutParams) this.o0n.getLayoutParams()).bottomMargin = this.o00m;
            this.o0n.getLayoutParams().height = this.o00o;
            this.o0n.setPadding(0, 0, 0, (this.nn0.o() - this.o00m) - this.nn0.m());
            m0m();
        }
        this.nn0.o(this.o0o);
    }

    @Override // com.thinkup.basead.ui.FullScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final int no() {
        return this.mo;
    }

    @Override // com.thinkup.basead.ui.FullScreenTUView, com.thinkup.basead.ui.BaseTUView
    public final void o() {
        oon oonVar;
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_letter_full_screen", "layout"), this);
        setGravity(13);
        oom oomVar = this.mo0;
        if (oomVar == null || (oonVar = oomVar.nn) == null || oonVar.m0m() != 0) {
            return;
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.LetterFullScreenTUView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LetterFullScreenTUView.this.o(1, 7);
            }
        });
    }

    @Override // com.thinkup.basead.ui.FullScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final void omo() {
        this.mo = 9;
        PanelView panelViewMn0 = mn0();
        if (panelViewMn0 != null) {
            panelViewMn0.setLayoutType(this.mo);
            ((LinearLayout.LayoutParams) panelViewMn0.findViewById(o0o.o(getContext(), "myoffer_iv_banner_icon", "id")).getLayoutParams()).bottomMargin = o0o.o(getContext(), 30.0f);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(1140850688);
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView, com.thinkup.basead.ui.BaseTUView
    public final RelativeLayout.LayoutParams oo() {
        int i = (this.o00o * 2) / 3;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, i, 0, 0);
        return layoutParams;
    }

    public LetterFullScreenTUView(Context context, oom oomVar, ooo oooVar, String str, int i, int i2) {
        super(context, oomVar, oooVar, str, i, i2);
        this.nno = o0o.o(getContext(), 13.0f);
        this.nnm = o0o.o(getContext(), 60.0f);
        this.nnn = o0o.o(getContext(), 53.0f);
        this.o000 = o0o.o(getContext(), 17.0f);
        if (this.n0o != null) {
            HashMap map = new HashMap();
            map.put(om.o.o, 1);
            this.n0o.o(map);
        }
    }

    @Override // com.thinkup.basead.ui.FullScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final boolean o(int i) {
        if (this.moo.nm()) {
            return false;
        }
        return (TextUtils.isEmpty(this.moo.omm()) && TextUtils.isEmpty(this.moo.om0()) && TextUtils.isEmpty(this.moo.omo())) ? false : true;
    }
}
