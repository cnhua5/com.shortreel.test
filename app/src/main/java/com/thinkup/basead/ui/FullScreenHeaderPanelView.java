package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.core.common.ui.component.RoundImageView;

/* loaded from: classes7.dex */
public class FullScreenHeaderPanelView extends RelativeLayout {
    protected oom m;
    private ScanningAnimButton m0;
    private final View.OnClickListener mm;
    private RoundImageView mo;
    protected oon n;
    protected ooo o;
    protected o o0;
    private TextView om;
    private TextView on;
    private View oo;

    /* renamed from: com.thinkup.basead.ui.FullScreenHeaderPanelView$2, reason: invalid class name */
    public class AnonymousClass2 implements m.o {
        final /* synthetic */ String o;

        public AnonymousClass2(String str) {
            this.o = str;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, this.o)) {
                FullScreenHeaderPanelView.this.mo.setImageBitmap(bitmap);
            }
        }
    }

    public interface o {
        void o();
    }

    public FullScreenHeaderPanelView(Context context) {
        super(context);
        this.mm = new View.OnClickListener() { // from class: com.thinkup.basead.ui.FullScreenHeaderPanelView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o oVar;
                oon oonVar = FullScreenHeaderPanelView.this.n;
                if (oonVar != null) {
                    if (oonVar.m0m() != 1) {
                        o oVar2 = FullScreenHeaderPanelView.this.o0;
                        if (oVar2 != null) {
                            oVar2.o();
                            return;
                        }
                        return;
                    }
                    if (FullScreenHeaderPanelView.this.m0 == null || view != FullScreenHeaderPanelView.this.m0 || (oVar = FullScreenHeaderPanelView.this.o0) == null) {
                        return;
                    }
                    oVar.o();
                }
            }
        };
        o();
    }

    public void initSetting(ooo oooVar, oom oomVar, o oVar) {
        this.o = oooVar;
        this.m = oomVar;
        this.n = oomVar.nn;
        this.o0 = oVar;
        String strOmm = oooVar.omm();
        if (TextUtils.isEmpty(strOmm)) {
            strOmm = this.o.on0();
        }
        if (TextUtils.isEmpty(strOmm)) {
            this.mo.setVisibility(8);
        } else {
            this.mo.setVisibility(0);
            int iO = o0o.o(getContext(), 42.0f);
            com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, strOmm), iO, iO, new AnonymousClass2(strOmm));
        }
        if (this.m0 != null) {
            if (TextUtils.isEmpty(this.o.onm())) {
                this.m0.setText(com.thinkup.basead.m.oo.o(getContext(), this.o));
            } else {
                this.m0.setText(this.o.onm());
            }
            this.m0.startAnimation(this.m.nn.ooo0());
        }
        if (TextUtils.isEmpty(this.o.om0())) {
            this.om.setVisibility(8);
        } else {
            this.om.setVisibility(0);
            this.om.setText(this.o.om0());
        }
        if (TextUtils.isEmpty(this.o.omo())) {
            this.on.setVisibility(8);
        } else {
            this.on.setVisibility(0);
            this.on.setText(this.o.omo());
        }
    }

    private void m() {
        String strOmm = this.o.omm();
        if (TextUtils.isEmpty(strOmm)) {
            strOmm = this.o.on0();
        }
        if (TextUtils.isEmpty(strOmm)) {
            this.mo.setVisibility(8);
        } else {
            this.mo.setVisibility(0);
            int iO = o0o.o(getContext(), 42.0f);
            com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, strOmm), iO, iO, new AnonymousClass2(strOmm));
        }
        if (this.m0 != null) {
            if (TextUtils.isEmpty(this.o.onm())) {
                this.m0.setText(com.thinkup.basead.m.oo.o(getContext(), this.o));
            } else {
                this.m0.setText(this.o.onm());
            }
            this.m0.startAnimation(this.m.nn.ooo0());
        }
        if (TextUtils.isEmpty(this.o.om0())) {
            this.om.setVisibility(8);
        } else {
            this.om.setVisibility(0);
            this.om.setText(this.o.om0());
        }
        if (TextUtils.isEmpty(this.o.omo())) {
            this.on.setVisibility(8);
        } else {
            this.on.setVisibility(0);
            this.on.setText(this.o.omo());
        }
    }

    private void o() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_full_screen_top_panel", "layout"), (ViewGroup) this, true);
        this.oo = viewInflate;
        this.mo = (RoundImageView) viewInflate.findViewById(o0o.o(getContext(), "myoffer_full_screen_top_banner_icon", "id"));
        this.m0 = (ScanningAnimButton) this.oo.findViewById(o0o.o(getContext(), "myoffer_full_screen_top_banner_cta", "id"));
        this.om = (TextView) this.oo.findViewById(o0o.o(getContext(), "myoffer_full_screen_top_banner_title", "id"));
        this.on = (TextView) this.oo.findViewById(o0o.o(getContext(), "myoffer_full_screen_top_banner_desc", "id"));
        RoundImageView roundImageView = this.mo;
        if (roundImageView != null) {
            roundImageView.setNeedRadiu(true);
            this.mo.setRadiusInDip(12);
        }
        ScanningAnimButton scanningAnimButton = this.m0;
        if (scanningAnimButton != null) {
            scanningAnimButton.setOnClickListener(this.mm);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(o0o.o(getContext(), 12.0f));
        setBackground(gradientDrawable);
        setOnClickListener(this.mm);
    }

    public FullScreenHeaderPanelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mm = new View.OnClickListener() { // from class: com.thinkup.basead.ui.FullScreenHeaderPanelView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o oVar;
                oon oonVar = FullScreenHeaderPanelView.this.n;
                if (oonVar != null) {
                    if (oonVar.m0m() != 1) {
                        o oVar2 = FullScreenHeaderPanelView.this.o0;
                        if (oVar2 != null) {
                            oVar2.o();
                            return;
                        }
                        return;
                    }
                    if (FullScreenHeaderPanelView.this.m0 == null || view != FullScreenHeaderPanelView.this.m0 || (oVar = FullScreenHeaderPanelView.this.o0) == null) {
                        return;
                    }
                    oVar.o();
                }
            }
        };
        o();
    }

    public FullScreenHeaderPanelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mm = new View.OnClickListener() { // from class: com.thinkup.basead.ui.FullScreenHeaderPanelView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o oVar;
                oon oonVar = FullScreenHeaderPanelView.this.n;
                if (oonVar != null) {
                    if (oonVar.m0m() != 1) {
                        o oVar2 = FullScreenHeaderPanelView.this.o0;
                        if (oVar2 != null) {
                            oVar2.o();
                            return;
                        }
                        return;
                    }
                    if (FullScreenHeaderPanelView.this.m0 == null || view != FullScreenHeaderPanelView.this.m0 || (oVar = FullScreenHeaderPanelView.this.o0) == null) {
                        return;
                    }
                    oVar.o();
                }
            }
        };
        o();
    }
}
