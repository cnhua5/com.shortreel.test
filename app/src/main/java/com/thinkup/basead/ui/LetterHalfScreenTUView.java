package com.thinkup.basead.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.animplayerview.BasePlayerView;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.basead.ui.om.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class LetterHalfScreenTUView extends HalfScreenTUView {
    com.thinkup.basead.m.o0.o nnn;
    int o000;
    int o00o;

    /* renamed from: com.thinkup.basead.ui.LetterHalfScreenTUView$2, reason: invalid class name */
    public class AnonymousClass2 implements m.o {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.ui.om.m.o
        public final void o(int i, int i2) {
            LetterHalfScreenTUView.this.o(i, i2);
        }
    }

    public LetterHalfScreenTUView(Context context) {
        super(context);
    }

    private void nn0() {
        this.nnn.o(this.moo, this.mo0, new AnonymousClass2());
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final void m() {
        oon oonVar;
        super.m();
        oom oomVar = this.mo0;
        if (oomVar == null || (oonVar = oomVar.nn) == null || oonVar.m0m() != 0) {
            return;
        }
        this.o0o.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.LetterHalfScreenTUView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LetterHalfScreenTUView.this.o(1, 7);
            }
        });
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void m0() {
        super.m0();
        com.thinkup.basead.m.o0.o oVar = new com.thinkup.basead.m.o0.o(getContext());
        this.nnn = oVar;
        oVar.o((RelativeLayout) this.o0o.getParent(), this.o0o.getId());
        this.mnn = this.nnn.o0();
        this.nnn.o(this.moo, this.mo0, new AnonymousClass2());
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void m0o() {
        if (o(this.mo)) {
            super.m0o();
        } else {
            mn0().setVisibility(8);
        }
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final void moo() {
        BasePlayerView basePlayerViewN0 = this.n00.n0();
        if (basePlayerViewN0 != null) {
            this.o0n.setPadding(basePlayerViewN0.getPaddingLeft(), basePlayerViewN0.getPaddingTop(), basePlayerViewN0.getPaddingRight(), basePlayerViewN0.getPaddingBottom());
        }
        super.moo();
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView
    public final int nmm() {
        return 9;
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView
    public final void nmn() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.o0m.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.o0o.getLayoutParams();
        BasePlayerView basePlayerViewN0 = this.n00.n0();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) basePlayerViewN0.getLayoutParams();
        int i = this.n;
        int i2 = (i - layoutParams2.leftMargin) - layoutParams2.rightMargin;
        int i3 = this.o000;
        int i4 = i2 - (i3 * 2);
        this.oo = i4;
        this.om = i4;
        this.nnn.o(i - (i3 * 2));
        int iO = this.nnn.o();
        layoutParams2.width = -1;
        layoutParams2.height = -2;
        this.o0o.setLayoutParams(layoutParams2);
        layoutParams3.width = this.oo;
        layoutParams3.height = this.om;
        basePlayerViewN0.setLayoutParams(layoutParams3);
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.topMargin = this.om;
        layoutParams.bottomMargin = this.nnn.m();
        this.o0m.setLayoutParams(layoutParams);
        PanelView panelView = this.o0m;
        panelView.setPadding(panelView.getPaddingLeft(), this.o0m.getPaddingTop(), this.o0m.getPaddingRight(), (iO - this.nnn.m()) + o0o.o(getContext(), 9.0f));
        if (!o(this.mo)) {
            layoutParams3.bottomMargin = this.nnn.m();
            layoutParams3.height = (this.om + this.nnn.o()) - (this.nnn.m() * 2);
            basePlayerViewN0.setLayoutParams(layoutParams3);
            basePlayerViewN0.setPadding(basePlayerViewN0.getPaddingLeft(), basePlayerViewN0.getPaddingTop(), basePlayerViewN0.getPaddingRight(), this.nnn.o() - (this.nnn.m() * 2));
        }
        this.o00o = layoutParams3.height;
        this.nnn.o(this.o0o);
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView, com.thinkup.basead.ui.BaseTUView
    public final void o() {
        this.o000 = o0o.o(getContext(), 38.0f);
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_half_screen_letter_vertical", "layout"), this);
        int i = this.o000;
        setPadding(i, 0, i, 0);
        setBackgroundResource(o0o.o(getContext(), "dailog_background_color", "color"));
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView, com.thinkup.basead.ui.BaseScreenTUView, com.thinkup.basead.ui.BaseTUView
    public final RelativeLayout.LayoutParams oo() {
        int i = (this.o00o * 2) / 3;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, i, 0, 0);
        return layoutParams;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void oom() {
        super.oom();
        com.thinkup.basead.m.o0.o oVar = this.nnn;
        if (oVar != null) {
            oVar.n();
        }
    }

    public LetterHalfScreenTUView(Context context, oom oomVar, ooo oooVar, String str, int i, int i2) {
        super(context, oomVar, oooVar, str, i, i2);
        if (this.n0o != null) {
            HashMap map = new HashMap();
            map.put(om.o.o, 1);
            this.n0o.o(map);
        }
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final boolean o(int i) {
        if (this.moo.nm()) {
            return false;
        }
        return (TextUtils.isEmpty(this.moo.omm()) && TextUtils.isEmpty(this.moo.om0()) && TextUtils.isEmpty(this.moo.omo())) ? false : true;
    }
}
