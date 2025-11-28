package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.thinkup.basead.m.oo;
import com.thinkup.basead.ui.BaseShakeView;
import com.thinkup.basead.ui.component.CTAButtonLayout;
import com.thinkup.basead.ui.component.RoundFrameLayout;
import com.thinkup.basead.ui.om.m;
import com.thinkup.basead.ui.om.o0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.ui.component.RoundImageView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class PanelView extends RelativeLayout {
    public static final int TYPE_FULL_SCREEN_BANNER = 0;
    public static final int TYPE_FULL_SCREEN_EMPTY_INFO = 8;
    public static final int TYPE_FULL_SCREEN_ENDCARD_HORIZONTAL_LANDSCAPE = 6;
    public static final int TYPE_FULL_SCREEN_ENDCARD_HORIZONTAL_PORTRAIT = 1;
    public static final int TYPE_FULL_SCREEN_ENDCARD_VERTICAL_LANDSCAPE = 2;
    public static final int TYPE_FULL_SCREEN_ENDCARD_VERTICAL_PORTRAIT = 5;
    public static final int TYPE_HALF_SCREEN_EMPTY_INFO = 7;
    public static final int TYPE_HALF_SCREEN_HORIZONTAL = 4;
    public static final int TYPE_HALF_SCREEN_VERTICAL = 3;
    public static final int TYPE_LETTER = 9;
    private View m;
    private BaseShakeView m0;
    private int mm;
    private oon mn;
    private o mo;
    private ImageView n;
    private oom n0;
    private int nm;
    private boolean nn;
    private ooo no;
    protected boolean o;
    private ImageView o0;
    private boolean o00;
    private List<View> o0m;
    private o0 o0n;
    private boolean o0o;
    private TextView om;
    private CTAButtonLayout on;
    private TextView oo;
    private View oo0;
    private final View.OnClickListener ooo;

    /* renamed from: com.thinkup.basead.ui.PanelView$2, reason: invalid class name */
    public class AnonymousClass2 implements com.thinkup.basead.ui.o0.o {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.ui.o0.o
        public final void o(int i, int i2) {
            if (PanelView.this.mo != null) {
                PanelView.this.mo.o(i, i2);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.PanelView$3, reason: invalid class name */
    public class AnonymousClass3 implements BaseShakeView.o {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.basead.ui.BaseShakeView.o
        public final boolean o() {
            if (PanelView.this.mo != null) {
                return PanelView.this.mo.o();
            }
            return false;
        }
    }

    /* renamed from: com.thinkup.basead.ui.PanelView$4, reason: invalid class name */
    public class AnonymousClass4 implements m.o {
        final /* synthetic */ String o;

        public AnonymousClass4(String str) {
            this.o = str;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, this.o)) {
                PanelView.this.n.setImageBitmap(bitmap);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.PanelView$5, reason: invalid class name */
    public class AnonymousClass5 implements m.o {
        public AnonymousClass5() {
        }

        @Override // com.thinkup.basead.ui.om.m.o
        public final void o(int i, int i2) {
            if (PanelView.this.mo != null) {
                PanelView.this.mo.o(i, i2);
            }
        }
    }

    public interface o {
        void o(int i, int i2);

        boolean o();
    }

    public PanelView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.nm = 0;
        this.nn = false;
        this.o00 = false;
        this.o0o = false;
        this.o = false;
        this.ooo = new View.OnClickListener() { // from class: com.thinkup.basead.ui.PanelView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PanelView.this.mn != null) {
                    if (PanelView.this.mn.m0m() == 1) {
                        if (view != PanelView.this.on || PanelView.this.mo == null) {
                            return;
                        }
                        PanelView.this.mo.o(1, 1);
                        return;
                    }
                    if (PanelView.this.mo != null) {
                        if (view == PanelView.this.on) {
                            PanelView.this.mo.o(1, 1);
                        } else if (PanelView.this.m0 == null || view != PanelView.this.m0) {
                            PanelView.this.mo.o(1, 2);
                        } else {
                            PanelView.this.mo.o(1, 11);
                        }
                    }
                }
            }
        };
    }

    private boolean m0() {
        ooo oooVar = this.no;
        return (oooVar == null || TextUtils.isEmpty(oooVar.omm())) ? false : true;
    }

    private void om() {
        if (this.n != null) {
            if (!this.no.n()) {
                this.n.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.n);
        }
        if (this.oo != null) {
            if (!this.no.n()) {
                this.oo.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.oo);
        }
        if (this.om != null) {
            if (!this.no.n()) {
                this.om.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.om);
        }
        if (this.on != null) {
            if (!this.no.n()) {
                this.on.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.on);
        }
        if (this.o0 != null) {
            if (!this.no.n()) {
                this.o0.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.o0);
        }
        if (this.m0 != null && this.o0o && !this.no.n()) {
            this.m0.setOnClickListener(this.ooo);
            this.m0.setOnShakeListener(new AnonymousClass3(), this.mn);
        }
        View viewFindViewById = this.m.findViewById(o0o.o(getContext(), "myoffer_panel_view_blank", "id"));
        if (viewFindViewById != null) {
            if (!this.no.n()) {
                viewFindViewById.setOnClickListener(this.ooo);
            }
            this.o0m.add(viewFindViewById);
        } else {
            if (!this.no.n()) {
                this.m.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.m);
        }
    }

    private boolean on() {
        return m0() || this.oo0 != null;
    }

    public View getCTAButton() {
        return this.on;
    }

    public List<View> getClickViews() {
        return this.o0m;
    }

    public View getDescView() {
        return this.om;
    }

    public View getIconView() {
        ImageView imageView = this.n;
        View view = this.oo0;
        return view != null ? view : imageView;
    }

    public View getShakeView() {
        return this.m0;
    }

    public View getTitleView() {
        return this.oo;
    }

    public void init(ooo oooVar, oom oomVar, int i, boolean z, o oVar) {
        this.mo = oVar;
        this.mm = i;
        this.no = oooVar;
        this.n0 = oomVar;
        this.mn = oomVar.nn;
        this.o0o = z;
        this.nn = oooVar.mnm();
        this.o00 = this.mn.omo() == 1;
        this.o0m = new ArrayList();
        this.o0n = new o0(oooVar, this.mn);
    }

    public void notifyHalfScreenEndCardShow() {
        this.o = true;
        CTAButtonLayout cTAButtonLayout = this.on;
        if (cTAButtonLayout != null) {
            cTAButtonLayout.initSetting(this.no, this.n0, true, new m.o() { // from class: com.thinkup.basead.ui.PanelView.6
                @Override // com.thinkup.basead.ui.om.m.o
                public final void o(int i, int i2) {
                    if (PanelView.this.mo != null) {
                        PanelView.this.mo.o(i, i2);
                    }
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setBaseAdIconView(View view) {
        this.oo0 = view;
    }

    public void setLayoutType(int i) {
        ViewGroup viewGroup;
        int iIndexOfChild;
        BaseShakeView baseShakeView;
        this.nm = i;
        switch (i) {
            case 1:
                if (!on()) {
                    this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_endcard_portrait_without_icon", "layout"), (ViewGroup) this, true);
                    break;
                } else {
                    this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_endcard_horizontal_portrait", "layout"), (ViewGroup) this, true);
                    break;
                }
            case 2:
            case 6:
                if (!on()) {
                    this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_endcard_landscape_without_icon", "layout"), (ViewGroup) this, true);
                    break;
                } else {
                    this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_endcard_landscape", "layout"), (ViewGroup) this, true);
                    break;
                }
            case 3:
                if (this.mm != 1) {
                    if (!on()) {
                        this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_vertical_without_icon", "layout"), (ViewGroup) this, true);
                        break;
                    } else {
                        this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_vertical", "layout"), (ViewGroup) this, true);
                        break;
                    }
                } else if (!on()) {
                    this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_horizontal_without_icon", "layout"), (ViewGroup) this, true);
                    break;
                } else {
                    this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_horizontal", "layout"), (ViewGroup) this, true);
                    break;
                }
            case 4:
                if (!on()) {
                    this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_horizontal_without_icon", "layout"), (ViewGroup) this, true);
                    break;
                } else {
                    this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_horizontal", "layout"), (ViewGroup) this, true);
                    break;
                }
            case 5:
                if (!on()) {
                    this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_endcard_portrait_without_icon", "layout"), (ViewGroup) this, true);
                    break;
                } else {
                    this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_endcard_vertical_portrait", "layout"), (ViewGroup) this, true);
                    break;
                }
            case 7:
                this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_empty_info", "layout"), (ViewGroup) this, true);
                break;
            case 8:
                this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_full_screen_empty_info", "layout"), (ViewGroup) this, true);
                break;
            case 9:
                this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_letter", "layout"), (ViewGroup) this, true);
                break;
            default:
                if (!on()) {
                    this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_bottom_banner_without_icon", "layout"), (ViewGroup) this, true);
                    break;
                } else {
                    this.m = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_panel_view_bottom_banner", "layout"), (ViewGroup) this, true);
                    break;
                }
        }
        this.o = (i == 1 || i == 2 || i == 5 || i == 6 || i == 9) && !oo.oo(this.no, this.n0);
        this.o0m.clear();
        this.n = (ImageView) this.m.findViewById(o0o.o(getContext(), "myoffer_iv_banner_icon", "id"));
        this.oo = (TextView) this.m.findViewById(o0o.o(getContext(), "myoffer_tv_banner_title", "id"));
        this.om = (TextView) this.m.findViewById(o0o.o(getContext(), "myoffer_tv_banner_desc", "id"));
        this.on = (CTAButtonLayout) this.m.findViewById(o0o.o(getContext(), "myoffer_panel_cta_layout", "id"));
        this.o0 = (ImageView) this.m.findViewById(o0o.o(getContext(), "myoffer_ad_logo", "id"));
        try {
            BaseShakeView baseShakeView2 = (BaseShakeView) this.m.findViewById(o0o.o(getContext(), "myoffer_shake_hint_text", "id"));
            this.m0 = baseShakeView2;
            baseShakeView2.setShakeSetting(this.n0.nn, this.no.moo());
            this.m0.startShakeIconAnimation();
        } catch (Throwable unused) {
        }
        if (this.o0o && (baseShakeView = this.m0) != null && this.nm != 8) {
            baseShakeView.setVisibility(0);
        }
        ooo oooVar = this.no;
        ImageView imageView = this.n;
        if (imageView != null) {
            View view = this.oo0;
            if (view == null) {
                String strOmm = oooVar.omm();
                if (!TextUtils.isEmpty(strOmm)) {
                    ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
                    com.thinkup.core.common.res.m.o(getContext()).o(new com.thinkup.core.common.res.oo(1, strOmm), layoutParams.width, layoutParams.height, new AnonymousClass4(strOmm));
                }
            } else if (imageView != null && view != null) {
                imageView.setVisibility(0);
                view.setVisibility(0);
                ViewParent parent = imageView.getParent();
                if ((parent instanceof ViewGroup) && (iIndexOfChild = (viewGroup = (ViewGroup) parent).indexOfChild(imageView)) >= 0) {
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    mon.o(imageView);
                    mon.o(view);
                    RoundFrameLayout roundFrameLayout = new RoundFrameLayout(getContext());
                    int i2 = this.nm;
                    if (i2 == 2 || i2 == 6) {
                        roundFrameLayout.setRadius(8);
                    } else {
                        roundFrameLayout.setRadius(12);
                    }
                    roundFrameLayout.addView(view);
                    viewGroup.addView(roundFrameLayout, iIndexOfChild, layoutParams2);
                    roundFrameLayout.setId(imageView.getId());
                    if (view instanceof ImageView) {
                        this.n = (ImageView) view;
                    }
                }
            }
            if (!on()) {
                this.n.setVisibility(8);
            }
        }
        if (this.om != null) {
            if (TextUtils.isEmpty(oooVar.omo())) {
                this.om.setVisibility(8);
            } else {
                this.om.setText(oooVar.omo());
            }
        }
        if (this.oo != null) {
            if (TextUtils.isEmpty(oooVar.om0())) {
                this.oo.setVisibility(8);
            } else {
                this.oo.setText(oooVar.om0());
            }
        }
        CTAButtonLayout cTAButtonLayout = this.on;
        if (cTAButtonLayout != null) {
            cTAButtonLayout.initSetting(oooVar, this.n0, this.o, new AnonymousClass5());
            int i3 = this.nm;
            if (i3 == 8 || i3 == 7) {
                this.on.changeMinorButtonStyle();
            }
        }
        new com.thinkup.basead.ui.om.o(oooVar, this.n0).m(this);
        if (this.n != null) {
            if (!this.no.n()) {
                this.n.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.n);
        }
        if (this.oo != null) {
            if (!this.no.n()) {
                this.oo.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.oo);
        }
        if (this.om != null) {
            if (!this.no.n()) {
                this.om.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.om);
        }
        if (this.on != null) {
            if (!this.no.n()) {
                this.on.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.on);
        }
        if (this.o0 != null) {
            if (!this.no.n()) {
                this.o0.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.o0);
        }
        if (this.m0 != null && this.o0o && !this.no.n()) {
            this.m0.setOnClickListener(this.ooo);
            this.m0.setOnShakeListener(new AnonymousClass3(), this.mn);
        }
        View viewFindViewById = this.m.findViewById(o0o.o(getContext(), "myoffer_panel_view_blank", "id"));
        if (viewFindViewById != null) {
            if (!this.no.n()) {
                viewFindViewById.setOnClickListener(this.ooo);
            }
            this.o0m.add(viewFindViewById);
        } else {
            if (!this.no.n()) {
                this.m.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.m);
        }
        ImageView imageView2 = this.n;
        if (imageView2 instanceof RoundImageView) {
            ((RoundImageView) imageView2).setNeedRadiu(true);
            int i4 = this.nm;
            if (i4 == 2 || i4 == 6) {
                ((RoundImageView) this.n).setRadiusInDip(8);
            } else {
                ((RoundImageView) this.n).setRadiusInDip(12);
            }
            this.n.invalidate();
        }
        o0 o0Var = this.o0n;
        if (o0Var != null) {
            o0Var.o(this.nm).o(new AnonymousClass2()).o(getContext(), this.m);
        }
    }

    private void m() {
        ViewGroup viewGroup;
        int iIndexOfChild;
        BaseShakeView baseShakeView;
        this.o0m.clear();
        this.n = (ImageView) this.m.findViewById(o0o.o(getContext(), "myoffer_iv_banner_icon", "id"));
        this.oo = (TextView) this.m.findViewById(o0o.o(getContext(), "myoffer_tv_banner_title", "id"));
        this.om = (TextView) this.m.findViewById(o0o.o(getContext(), "myoffer_tv_banner_desc", "id"));
        this.on = (CTAButtonLayout) this.m.findViewById(o0o.o(getContext(), "myoffer_panel_cta_layout", "id"));
        this.o0 = (ImageView) this.m.findViewById(o0o.o(getContext(), "myoffer_ad_logo", "id"));
        try {
            BaseShakeView baseShakeView2 = (BaseShakeView) this.m.findViewById(o0o.o(getContext(), "myoffer_shake_hint_text", "id"));
            this.m0 = baseShakeView2;
            baseShakeView2.setShakeSetting(this.n0.nn, this.no.moo());
            this.m0.startShakeIconAnimation();
        } catch (Throwable unused) {
        }
        if (this.o0o && (baseShakeView = this.m0) != null && this.nm != 8) {
            baseShakeView.setVisibility(0);
        }
        ooo oooVar = this.no;
        ImageView imageView = this.n;
        if (imageView != null) {
            View view = this.oo0;
            if (view == null) {
                String strOmm = oooVar.omm();
                if (!TextUtils.isEmpty(strOmm)) {
                    ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
                    com.thinkup.core.common.res.m.o(getContext()).o(new com.thinkup.core.common.res.oo(1, strOmm), layoutParams.width, layoutParams.height, new AnonymousClass4(strOmm));
                }
            } else if (imageView != null && view != null) {
                imageView.setVisibility(0);
                view.setVisibility(0);
                ViewParent parent = imageView.getParent();
                if ((parent instanceof ViewGroup) && (iIndexOfChild = (viewGroup = (ViewGroup) parent).indexOfChild(imageView)) >= 0) {
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    mon.o(imageView);
                    mon.o(view);
                    RoundFrameLayout roundFrameLayout = new RoundFrameLayout(getContext());
                    int i = this.nm;
                    if (i == 2 || i == 6) {
                        roundFrameLayout.setRadius(8);
                    } else {
                        roundFrameLayout.setRadius(12);
                    }
                    roundFrameLayout.addView(view);
                    viewGroup.addView(roundFrameLayout, iIndexOfChild, layoutParams2);
                    roundFrameLayout.setId(imageView.getId());
                    if (view instanceof ImageView) {
                        this.n = (ImageView) view;
                    }
                }
            }
            if (!on()) {
                this.n.setVisibility(8);
            }
        }
        if (this.om != null) {
            if (TextUtils.isEmpty(oooVar.omo())) {
                this.om.setVisibility(8);
            } else {
                this.om.setText(oooVar.omo());
            }
        }
        if (this.oo != null) {
            if (TextUtils.isEmpty(oooVar.om0())) {
                this.oo.setVisibility(8);
            } else {
                this.oo.setText(oooVar.om0());
            }
        }
        CTAButtonLayout cTAButtonLayout = this.on;
        if (cTAButtonLayout != null) {
            cTAButtonLayout.initSetting(oooVar, this.n0, this.o, new AnonymousClass5());
            int i2 = this.nm;
            if (i2 == 8 || i2 == 7) {
                this.on.changeMinorButtonStyle();
            }
        }
        new com.thinkup.basead.ui.om.o(oooVar, this.n0).m(this);
        if (this.n != null) {
            if (!this.no.n()) {
                this.n.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.n);
        }
        if (this.oo != null) {
            if (!this.no.n()) {
                this.oo.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.oo);
        }
        if (this.om != null) {
            if (!this.no.n()) {
                this.om.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.om);
        }
        if (this.on != null) {
            if (!this.no.n()) {
                this.on.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.on);
        }
        if (this.o0 != null) {
            if (!this.no.n()) {
                this.o0.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.o0);
        }
        if (this.m0 != null && this.o0o && !this.no.n()) {
            this.m0.setOnClickListener(this.ooo);
            this.m0.setOnShakeListener(new AnonymousClass3(), this.mn);
        }
        View viewFindViewById = this.m.findViewById(o0o.o(getContext(), "myoffer_panel_view_blank", "id"));
        if (viewFindViewById != null) {
            if (!this.no.n()) {
                viewFindViewById.setOnClickListener(this.ooo);
            }
            this.o0m.add(viewFindViewById);
        } else {
            if (!this.no.n()) {
                this.m.setOnClickListener(this.ooo);
            }
            this.o0m.add(this.m);
        }
        ImageView imageView2 = this.n;
        if (imageView2 instanceof RoundImageView) {
            ((RoundImageView) imageView2).setNeedRadiu(true);
            int i3 = this.nm;
            if (i3 == 2 || i3 == 6) {
                ((RoundImageView) this.n).setRadiusInDip(8);
            } else {
                ((RoundImageView) this.n).setRadiusInDip(12);
            }
            this.n.invalidate();
        }
        o0 o0Var = this.o0n;
        if (o0Var != null) {
            o0Var.o(this.nm).o(new AnonymousClass2()).o(getContext(), this.m);
        }
    }

    private void n() {
        ImageView imageView = this.n;
        if (imageView instanceof RoundImageView) {
            ((RoundImageView) imageView).setNeedRadiu(true);
            int i = this.nm;
            if (i == 2 || i == 6) {
                ((RoundImageView) this.n).setRadiusInDip(8);
            } else {
                ((RoundImageView) this.n).setRadiusInDip(12);
            }
            this.n.invalidate();
        }
    }

    private boolean o() {
        return this.nn && !this.o00;
    }

    private void o0() {
        BaseShakeView baseShakeView;
        if (!this.o0o || (baseShakeView = this.m0) == null || this.nm == 8) {
            return;
        }
        baseShakeView.setVisibility(0);
    }

    private void oo() {
        BaseShakeView baseShakeView;
        this.o0m.clear();
        this.n = (ImageView) this.m.findViewById(o0o.o(getContext(), "myoffer_iv_banner_icon", "id"));
        this.oo = (TextView) this.m.findViewById(o0o.o(getContext(), "myoffer_tv_banner_title", "id"));
        this.om = (TextView) this.m.findViewById(o0o.o(getContext(), "myoffer_tv_banner_desc", "id"));
        this.on = (CTAButtonLayout) this.m.findViewById(o0o.o(getContext(), "myoffer_panel_cta_layout", "id"));
        this.o0 = (ImageView) this.m.findViewById(o0o.o(getContext(), "myoffer_ad_logo", "id"));
        try {
            BaseShakeView baseShakeView2 = (BaseShakeView) this.m.findViewById(o0o.o(getContext(), "myoffer_shake_hint_text", "id"));
            this.m0 = baseShakeView2;
            baseShakeView2.setShakeSetting(this.n0.nn, this.no.moo());
            this.m0.startShakeIconAnimation();
        } catch (Throwable unused) {
        }
        if (!this.o0o || (baseShakeView = this.m0) == null || this.nm == 8) {
            return;
        }
        baseShakeView.setVisibility(0);
    }

    private void o(ooo oooVar) {
        ViewGroup viewGroup;
        int iIndexOfChild;
        ImageView imageView = this.n;
        if (imageView != null) {
            View view = this.oo0;
            if (view == null) {
                String strOmm = oooVar.omm();
                if (!TextUtils.isEmpty(strOmm)) {
                    ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
                    com.thinkup.core.common.res.m.o(getContext()).o(new com.thinkup.core.common.res.oo(1, strOmm), layoutParams.width, layoutParams.height, new AnonymousClass4(strOmm));
                }
            } else if (imageView != null && view != null) {
                imageView.setVisibility(0);
                view.setVisibility(0);
                ViewParent parent = imageView.getParent();
                if ((parent instanceof ViewGroup) && (iIndexOfChild = (viewGroup = (ViewGroup) parent).indexOfChild(imageView)) >= 0) {
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    mon.o(imageView);
                    mon.o(view);
                    RoundFrameLayout roundFrameLayout = new RoundFrameLayout(getContext());
                    int i = this.nm;
                    if (i != 2 && i != 6) {
                        roundFrameLayout.setRadius(12);
                    } else {
                        roundFrameLayout.setRadius(8);
                    }
                    roundFrameLayout.addView(view);
                    viewGroup.addView(roundFrameLayout, iIndexOfChild, layoutParams2);
                    roundFrameLayout.setId(imageView.getId());
                    if (view instanceof ImageView) {
                        this.n = (ImageView) view;
                    }
                }
            }
            if (!on()) {
                this.n.setVisibility(8);
            }
        }
        if (this.om != null) {
            if (!TextUtils.isEmpty(oooVar.omo())) {
                this.om.setText(oooVar.omo());
            } else {
                this.om.setVisibility(8);
            }
        }
        if (this.oo != null) {
            if (!TextUtils.isEmpty(oooVar.om0())) {
                this.oo.setText(oooVar.om0());
            } else {
                this.oo.setVisibility(8);
            }
        }
        CTAButtonLayout cTAButtonLayout = this.on;
        if (cTAButtonLayout != null) {
            cTAButtonLayout.initSetting(oooVar, this.n0, this.o, new AnonymousClass5());
            int i2 = this.nm;
            if (i2 == 8 || i2 == 7) {
                this.on.changeMinorButtonStyle();
            }
        }
        new com.thinkup.basead.ui.om.o(oooVar, this.n0).m(this);
    }

    private void o(ImageView imageView, View view) {
        ViewGroup viewGroup;
        int iIndexOfChild;
        if (imageView == null || view == null) {
            return;
        }
        imageView.setVisibility(0);
        view.setVisibility(0);
        ViewParent parent = imageView.getParent();
        if (!(parent instanceof ViewGroup) || (iIndexOfChild = (viewGroup = (ViewGroup) parent).indexOfChild(imageView)) < 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        mon.o(imageView);
        mon.o(view);
        RoundFrameLayout roundFrameLayout = new RoundFrameLayout(getContext());
        int i = this.nm;
        if (i != 2 && i != 6) {
            roundFrameLayout.setRadius(12);
        } else {
            roundFrameLayout.setRadius(8);
        }
        roundFrameLayout.addView(view);
        viewGroup.addView(roundFrameLayout, iIndexOfChild, layoutParams);
        roundFrameLayout.setId(imageView.getId());
        if (view instanceof ImageView) {
            this.n = (ImageView) view;
        }
    }

    private void o(RoundFrameLayout roundFrameLayout) {
        int i = this.nm;
        if (i != 2 && i != 6) {
            roundFrameLayout.setRadius(12);
        } else {
            roundFrameLayout.setRadius(8);
        }
    }

    private boolean o(int i) {
        return (i == 1 || i == 2 || i == 5 || i == 6 || i == 9) && !oo.oo(this.no, this.n0);
    }
}
