package com.thinkup.basead.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.thinkup.basead.m.oo;
import com.thinkup.basead.ui.animplayerview.BasePlayerView;
import com.thinkup.basead.ui.om.o0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class HalfScreenTUView extends BaseScreenTUView {
    public static final String TAG = "HalfScreenTUView";
    protected o0 nmm;
    protected final int nmn;
    protected View nmo;
    protected final int nn0;
    protected int nnm;
    protected final int nno;

    public HalfScreenTUView(Context context) {
        super(context);
        this.nmn = 1;
        this.nn0 = 2;
        this.nno = 3;
    }

    private boolean nn0() {
        return this.moo.nm() || this.onn <= this.m00;
    }

    private boolean nno() {
        return !oo.o(this.moo);
    }

    public boolean isAttachRoot() {
        return true;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public void m() {
        super.m();
        try {
            nmn();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        o0 o0Var = this.nmm;
        if (o0Var != null) {
            o0Var.o(this.mo).o(new com.thinkup.basead.ui.o0.o() { // from class: com.thinkup.basead.ui.HalfScreenTUView.1
                @Override // com.thinkup.basead.ui.o0.o
                public final void o(int i, int i2) {
                    HalfScreenTUView.this.o(i, i2);
                }
            }).o(getContext(), this.nmo);
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void m0m() {
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public void moo() {
        BaseEndCardView baseEndCardView;
        PanelView panelView = this.o0m;
        if (panelView != null) {
            panelView.notifyHalfScreenEndCardShow();
        }
        BasePlayerView basePlayerViewN0 = this.n00.n0();
        if (this.o0o == null || (baseEndCardView = this.o0n) == null || baseEndCardView.getParent() != null || basePlayerViewN0 == null) {
            return;
        }
        this.o0o.addView(this.o0n, 1, basePlayerViewN0.getLayoutParams());
    }

    public int nmm() {
        int i = this.nnm;
        if (i != 1) {
            return i != 2 ? 4 : 3;
        }
        return 7;
    }

    public void nmn() {
        int i;
        int i2;
        int i3;
        int iO;
        int i4;
        int iO2;
        View viewFindViewById;
        View viewFindViewById2;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.o0m.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.o0o.getLayoutParams();
        int i5 = layoutParams2.leftMargin;
        int i6 = layoutParams2.rightMargin;
        int i7 = layoutParams2.topMargin;
        int i8 = layoutParams2.bottomMargin;
        BasePlayerView basePlayerViewN0 = this.n00.n0();
        RelativeLayout.LayoutParams layoutParams3 = basePlayerViewN0 != null ? (RelativeLayout.LayoutParams) basePlayerViewN0.getLayoutParams() : null;
        int iM = o0o.m(getContext());
        if (iM <= 0) {
            iM = o0o.o(getContext(), 32.0f);
        }
        int i9 = this.nnm;
        if (i9 == 1) {
            if (this.m == 2) {
                i2 = (this.o0 - i7) - i8;
                i3 = (int) (i2 * 1.75f);
                iO = o0o.o(getContext(), 120.0f);
                if (i7 < iM) {
                    layoutParams2.topMargin = (int) (iM * 1.1f);
                }
                layoutParams2.width = i3;
                this.o0o.setLayoutParams(layoutParams2);
            } else if (nn0()) {
                i3 = (this.n - i5) - i6;
                i2 = (int) (i3 / 0.5714286f);
                int i10 = this.o0;
                int i11 = iM * 4;
                if (i10 - i2 < i11) {
                    i2 = i10 - i11;
                }
                iO = o0o.o(getContext(), 240.0f);
            } else {
                i3 = (this.n - i5) - i6;
                i2 = (int) (i3 / 1.032258f);
                iO = o0o.o(getContext(), 120.0f);
            }
            this.oo = i3;
            this.om = i2;
        } else {
            if (i9 != 2) {
                View viewFindViewById3 = this.o0m.findViewById(o0o.o(getContext(), "myoffer_panel_view_blank", "id"));
                i = viewFindViewById3 != null ? ((RelativeLayout.LayoutParams) viewFindViewById3.getLayoutParams()).topMargin : 0;
                if (this.m == 1) {
                    i3 = (this.n - i5) - i6;
                    i2 = (int) (i3 / 1.032258f);
                    this.oo = i3;
                    int i12 = (int) (i3 / 2.0f);
                    this.om = i12;
                    iO = (i2 - i12) + i;
                } else {
                    if (i7 < iM) {
                        i7 = (int) (iM * 1.1f);
                        layoutParams2.topMargin = i7;
                    }
                    i2 = (this.o0 - i7) - i8;
                    i3 = (int) (i2 * 1.032258f);
                    this.oo = i3;
                    int i13 = (int) (i3 / 2.0f);
                    this.om = i13;
                    iO = (i2 - i13) + i;
                    layoutParams2.width = i3;
                    this.o0o.setLayoutParams(layoutParams2);
                }
            } else {
                if (this.m != 1) {
                    if (i7 < iM) {
                        i7 = (int) (iM * 1.1f);
                        layoutParams2.topMargin = i7;
                    }
                    i2 = (this.o0 - i7) - i8;
                    i3 = (int) (i2 * 1.6f);
                    if (this.nmm != null && (iO2 = this.n - (o0o.o(getContext(), 116.0f) * 2)) < i3) {
                        i2 = (int) (iO2 / 1.6f);
                        i3 = iO2;
                    }
                    this.om = i2;
                    int i14 = (int) (i2 * 0.56f);
                    this.oo = i14;
                    i4 = i3 - i14;
                    layoutParams2.width = i3;
                    this.o0o.setLayoutParams(layoutParams2);
                    iO = i2;
                    layoutParams2.width = i3;
                    layoutParams2.height = i2;
                    this.o0o.setLayoutParams(layoutParams2);
                    if (layoutParams3 != null && basePlayerViewN0 != null) {
                        layoutParams3.width = this.oo;
                        layoutParams3.height = this.om;
                        basePlayerViewN0.setLayoutParams(layoutParams3);
                    }
                    layoutParams.width = i4;
                    layoutParams.height = iO;
                    this.o0m.setLayoutParams(layoutParams);
                    if (this.nnm == 2 || this.m != 2) {
                        viewFindViewById = findViewById(o0o.o(getContext(), "myoffer_guide2click_container", "id"));
                        if (viewFindViewById != null && layoutParams3 != null) {
                            viewFindViewById.setLayoutParams(layoutParams3);
                        }
                        viewFindViewById2 = findViewById(o0o.o(getContext(), "myoffer_guide2click_mask", "id"));
                        if (viewFindViewById2 != null || layoutParams3 == null) {
                        }
                        viewFindViewById2.setLayoutParams(layoutParams3);
                        return;
                    }
                    return;
                }
                View viewFindViewById4 = this.o0m.findViewById(o0o.o(getContext(), "myoffer_panel_view_blank", "id"));
                i = viewFindViewById4 != null ? ((RelativeLayout.LayoutParams) viewFindViewById4.getLayoutParams()).topMargin : 0;
                i3 = (this.n - i5) - i6;
                float f = i3;
                int i15 = (int) (f / 0.5714286f);
                int i16 = this.o0;
                int i17 = iM * 4;
                if (i16 - i15 < i17) {
                    i15 = i16 - i17;
                }
                iO = (int) (f / 1.8181819f);
                this.oo = i3;
                this.om = (i15 - iO) + i;
                i2 = i15;
            }
        }
        i4 = i3;
        layoutParams2.width = i3;
        layoutParams2.height = i2;
        this.o0o.setLayoutParams(layoutParams2);
        if (layoutParams3 != null) {
            layoutParams3.width = this.oo;
            layoutParams3.height = this.om;
            basePlayerViewN0.setLayoutParams(layoutParams3);
        }
        layoutParams.width = i4;
        layoutParams.height = iO;
        this.o0m.setLayoutParams(layoutParams);
        if (this.nnm == 2) {
        }
        viewFindViewById = findViewById(o0o.o(getContext(), "myoffer_guide2click_container", "id"));
        if (viewFindViewById != null) {
            viewFindViewById.setLayoutParams(layoutParams3);
        }
        viewFindViewById2 = findViewById(o0o.o(getContext(), "myoffer_guide2click_mask", "id"));
        if (viewFindViewById2 != null) {
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final int no() {
        return this.mo;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public void o() {
        int i = this.nnm;
        if (i == 1) {
            this.nmo = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_half_screen_empty_info", "layout"), this, isAttachRoot());
        } else if (i != 2) {
            this.nmo = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_half_screen_horizontal", "layout"), this, isAttachRoot());
        } else {
            this.nmo = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_half_screen_vertical", "layout"), this, isAttachRoot());
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final int om() {
        return 2;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void omo() {
        super.omo();
        this.mo = nmm();
        if (mn0() != null) {
            mn0().setLayoutType(this.mo);
            if (o(this.mo)) {
                m0o();
            } else {
                mn0().setVisibility(8);
            }
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView, com.thinkup.basead.ui.BaseTUView
    public final void on() {
        super.on();
        if (!oo.o(this.moo) || this.moo.nm()) {
            this.nnm = 1;
        } else if (nn0()) {
            this.nnm = 2;
        } else {
            this.nnm = 3;
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public void ono() {
        super.onm();
        super.m(1);
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView, com.thinkup.basead.ui.BaseTUView
    public RelativeLayout.LayoutParams oo() {
        RelativeLayout relativeLayout = this.o0o;
        if (relativeLayout == null || this.o0m == null) {
            return super.oo();
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.o0m.getLayoutParams();
        int i = (layoutParams.height * 2) / 3;
        BasePlayerView basePlayerViewN0 = this.n00.n0();
        if (basePlayerViewN0 != null) {
            i = (((RelativeLayout.LayoutParams) basePlayerViewN0.getLayoutParams()).height * 2) / 3;
        } else {
            BaseEndCardView baseEndCardView = this.o0n;
            if (baseEndCardView != null) {
                i = (((RelativeLayout.LayoutParams) baseEndCardView.getLayoutParams()).height * 2) / 3;
            }
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        layoutParams3.setMargins(0, i, (this.nnm == 2 && this.m == 2) ? layoutParams2.width : 0, 0);
        return layoutParams3;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public void oon() {
        super.oon();
        if (this.moo.mo0() != 1 || this.moo.n00() <= 0 || this.moo.n0o() <= 0) {
            return;
        }
        this.onn = this.moo.n00();
        this.m00 = this.moo.n0o();
    }

    public HalfScreenTUView(Context context, oom oomVar, ooo oooVar, String str, int i, int i2) {
        super(context, oomVar, oooVar, str, i, i2);
        this.nmn = 1;
        this.nn0 = 2;
        this.nno = 3;
        setId(o0o.o(getContext(), "myoffer_half_screen_view_id", "id"));
        if (oomVar != null) {
            this.nmm = new o0(oooVar, oomVar.nn);
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public boolean o(int i) {
        if (this.moo.nm()) {
            return false;
        }
        return (i == 7 && this.mo0.nn.m0m() == 0) ? false : true;
    }
}
