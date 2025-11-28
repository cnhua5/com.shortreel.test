package com.thinkup.basead.ui.om;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.BaseSdkSplashTUView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public final class o0 {
    public static final int m = -101;
    public static final int n = -102;
    public static final int o = -100;
    private View m0;
    private View mm;
    private View mn;
    private View mo;
    private View n0;
    private View nm;
    private com.thinkup.basead.ui.o0.o nn;
    private View no;
    private final ooo<?> o0;
    private int om;
    private View on;
    private final oon oo;

    public o0(ooo<?> oooVar, oon oonVar) {
        this.o0 = oooVar;
        this.oo = oonVar;
    }

    private void m(Context context) {
        View viewFindViewById = this.on.findViewById(o0o.o(context, "myoffer_include_invalid_button_full_screen", "id"));
        this.n0 = viewFindViewById;
        if (viewFindViewById == null) {
            this.n0 = this.on.findViewById(o0o.o(context, "myoffer_fl_invalid_btn", "id"));
        }
        this.m0 = this.on.findViewById(o0o.o(context, "myoffer_splash_ad_bottom_container", "id"));
        this.mn = this.on.findViewById(o0o.o(context, "myoffer_ll_top_content", "id"));
        this.mo = this.on.findViewById(o0o.o(context, "myoffer_panel_cta_layout", "id"));
        this.mm = this.on.findViewById(o0o.o(context, "myoffer_shake_hint_text", "id"));
        this.nm = this.on.findViewById(o0o.o(context, "myoffer_ll_title_desc_container", "id"));
        View view = this.n0;
        if (view != null) {
            this.no = view.findViewById(o0o.o(context, "myoffer_invalid_btn", "id"));
        }
    }

    public final o0 o(int i) {
        this.om = i;
        return this;
    }

    public final o0 o(com.thinkup.basead.ui.o0.o oVar) {
        this.nn = oVar;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0343  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(android.content.Context r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 1002
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.om.o0.o(android.content.Context, android.view.View):void");
    }

    private static void m(Context context, View view, float f) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).topMargin = o0o.o(context, f);
        } else if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).topMargin = o0o.o(context, f);
        }
    }

    public final void m() {
        o0n.m().m(new Runnable() { // from class: com.thinkup.basead.ui.om.o0.4
            @Override // java.lang.Runnable
            public final void run() {
                if (o0.this.n0 != null) {
                    o0.this.n0.setVisibility(0);
                }
            }
        });
    }

    private void o(Context context) {
        if (this.mo == null) {
            this.mo = this.on.findViewById(o0o.o(context, "myoffer_splash_ad_cta_layout", "id"));
        }
        if (this.mm == null) {
            this.mm = this.on.findViewById(o0o.o(context, "myoffer_shake_view", "id"));
        }
        if (BaseSdkSplashTUView.isSinglePicture(this.o0, this.oo)) {
            this.n0.setPadding(0, o0o.o(context, 26.0f), 0, 0);
            o(context, this.mo, 100.0f);
            o(context, this.mm, 100.0f);
        } else if (this.oo.omn() == 2) {
            this.n0.setPadding(0, 0, 0, 0);
            View view = this.no;
            if (view != null && view.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams = this.no.getLayoutParams();
                layoutParams.height = o0o.o(context, 46.0f);
                this.no.setLayoutParams(layoutParams);
                this.no.setPadding(o0o.o(context, 31.0f), o0o.o(context, 13.0f), o0o.o(context, 33.0f), o0o.o(context, 13.0f));
                this.no.setBackgroundResource(o0o.o(context, "myoffer_invalid_button_shape_radius_24", mn.n));
            }
            View view2 = this.nm;
            if (view2 != null && view2.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams2 = this.nm.getLayoutParams();
                if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                    layoutParams3.addRule(0, o0o.o(context, "myoffer_fl_invalid_btn", "id"));
                    layoutParams3.rightMargin = o0o.o(context, 10.0f);
                    this.nm.setLayoutParams(layoutParams3);
                }
                this.nm.setPadding(0, 0, 0, 0);
            }
        } else {
            this.n0.setPadding(0, o0o.o(context, 26.0f), 0, 0);
            View view3 = this.m0;
            if (view3 != null) {
                view3.setPadding(0, o0o.o(context, 25.0f), 0, 0);
            }
        }
        this.n0.setVisibility(0);
        o(false);
    }

    private void o(boolean z) {
        View view;
        if (z && (view = this.no) != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.om.o0.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    if (o0.this.nn != null) {
                        o0.this.nn.o(10, 14);
                    }
                }
            });
            return;
        }
        View view2 = this.n0;
        if (view2 == null) {
            return;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.om.o0.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                if (o0.this.nn != null) {
                    o0.this.nn.o(10, 14);
                }
            }
        });
    }

    private static void o(Context context, View view, float f) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = o0o.o(context, f);
        } else if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).bottomMargin = o0o.o(context, f);
        }
    }

    private static int o(Context context, float f) {
        return o0o.o(context, f);
    }

    public final void o() {
        o0n.m().m(new Runnable() { // from class: com.thinkup.basead.ui.om.o0.3
            @Override // java.lang.Runnable
            public final void run() {
                if (o0.this.n0 != null) {
                    o0.this.n0.setVisibility(8);
                }
            }
        });
    }
}
