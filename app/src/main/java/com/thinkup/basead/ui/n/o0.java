package com.thinkup.basead.ui.n;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.basead.ui.CountDownView;
import com.thinkup.basead.ui.component.emdcardimprove.SecondEndCardView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.improveclick.n;
import com.thinkup.basead.ui.om.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public final class o0 extends o {
    SecondEndCardView nn;
    com.thinkup.basead.ui.om.o o00;
    boolean o0m;
    boolean o0n;
    int o0o;
    private View oo0;

    /* renamed from: com.thinkup.basead.ui.n.o0$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        final /* synthetic */ ViewGroup o;

        /* renamed from: com.thinkup.basead.ui.n.o0$1$1 */
        public class C05161 implements m.o {
            public C05161() {
            }

            @Override // com.thinkup.basead.ui.om.m.o
            public final void o(int i, int i2) {
                switch (i2) {
                    case 36:
                        break;
                    case 37:
                        if (o0.this.o0o < 2) {
                            return;
                        }
                        break;
                    case 38:
                        if (o0.this.o0o < 3) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
                m.o oVar = o0.this.oo;
                if (oVar != null) {
                    oVar.o(i, i2);
                }
            }
        }

        public AnonymousClass1(ViewGroup viewGroup) {
            viewGroup = viewGroup;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CountDownView countDownView;
            n.o oVar = o0.this.m0;
            if (oVar != null) {
                oVar.o(true);
            }
            SecondEndCardView secondEndCardView = o0.this.nn;
            if (secondEndCardView != null && secondEndCardView.getParent() == null) {
                o0 o0Var = o0.this;
                if (o0Var.o0m) {
                    ViewGroup viewGroup = o0Var.on;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(4);
                        if (o0.this.on.getParent() instanceof ViewGroup) {
                            ((ViewGroup) o0.this.on.getParent()).addView(o0.this.nn, -1, -1);
                        }
                    }
                } else {
                    viewGroup.addView(o0Var.nn, -1, -1);
                }
                o0 o0Var2 = o0.this;
                o0Var2.oo0 = o0Var2.nn;
                o0 o0Var3 = o0.this;
                o0Var3.o00 = new com.thinkup.basead.ui.om.o(o0Var3.m, o0Var3.n);
                o0 o0Var4 = o0.this;
                o0Var4.o00.m(o0Var4.nn);
                o0.this.nn.setSecondECClickListener(new m.o() { // from class: com.thinkup.basead.ui.n.o0.1.1
                    public C05161() {
                    }

                    @Override // com.thinkup.basead.ui.om.m.o
                    public final void o(int i, int i2) {
                        switch (i2) {
                            case 36:
                                break;
                            case 37:
                                if (o0.this.o0o < 2) {
                                    return;
                                }
                                break;
                            case 38:
                                if (o0.this.o0o < 3) {
                                    return;
                                }
                                break;
                            default:
                                return;
                        }
                        m.o oVar2 = o0.this.oo;
                        if (oVar2 != null) {
                            oVar2.o(i, i2);
                        }
                    }
                });
            }
            o0 o0Var5 = o0.this;
            o0Var5.m(o0Var5.n.nn.omon());
            o0 o0Var6 = o0.this;
            if (o0Var6.o0m && (countDownView = o0Var6.nm) != null) {
                mon.o(countDownView);
                ViewGroup.LayoutParams layoutParams = o0.this.nm.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
                layoutParams2.addRule(11);
                layoutParams2.setMargins(0, o0o.o(o0.this.o, 8.0f), o0o.o(o0.this.o, 8.0f), 0);
                o0 o0Var7 = o0.this;
                o0Var7.nn.addCloseView(o0Var7.nm, layoutParams2);
            }
            o0.this.o(true);
        }
    }

    /* renamed from: com.thinkup.basead.ui.n.o0$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o0 o0Var = o0.this;
            if (o0Var.o0n || o0Var.o0o != 4) {
                n.o oVar = o0Var.m0;
                if (oVar != null) {
                    oVar.m();
                    return;
                }
                return;
            }
            m.o oVar2 = o0Var.oo;
            if (oVar2 != null) {
                oVar2.o(1, 39);
            }
        }
    }

    public o0(Context context, ooo oooVar, oom oomVar, m.o oVar, int i, ViewGroup viewGroup) {
        super(context, oooVar, oomVar, oVar, i, viewGroup);
        this.o0o = 1;
    }

    @Override // com.thinkup.basead.ui.n.o
    public final void o0() {
        super.o0();
        this.o0n = true;
    }

    @Override // com.thinkup.basead.ui.n.o
    public final View om() {
        return this.oo0;
    }

    @Override // com.thinkup.basead.ui.n.o
    public final void o(ViewGroup viewGroup) {
        super.o(viewGroup);
        this.oo0 = this.on;
        this.o0o = this.n.nn.omoo();
        SecondEndCardView secondEndCardView = new SecondEndCardView(this.o);
        this.nn = secondEndCardView;
        secondEndCardView.setAdTitle(this.m.om0());
        this.nn.setAdDesc(this.m.omo());
        if (TextUtils.isEmpty(this.m.omm())) {
            this.nn.setAdIcon(this.m.on0());
        } else {
            this.nn.setAdIcon(this.m.omm());
        }
        if (TextUtils.isEmpty(this.m.onm())) {
            SecondEndCardView secondEndCardView2 = this.nn;
            Context context = this.o;
            secondEndCardView2.setCTAText(context.getString(com.thinkup.basead.m.oo.o(context, this.m)));
        } else {
            this.nn.setCTAText(this.m.onm());
        }
        boolean z = this.om != 1;
        this.o0m = z;
        this.nn.addApkComplianceElements(!z);
        if (!this.o0m) {
            this.nn.setBackgroundColor(Color.parseColor("#CC000000"));
        }
        n.o oVar = this.m0;
        View viewN = oVar != null ? oVar.n() : null;
        if (viewN == null) {
            viewN = m();
        }
        if (viewN != null) {
            if ((viewN instanceof TextView) && TextUtils.isEmpty(this.n.nn.on0n())) {
                ((TextView) viewN).setText(o0o.o(this.o, "myoffer_sub_close_default_skip_text", "string"));
            }
            if (viewN instanceof ImageView) {
                viewN.setBackgroundResource(o0o.o(this.o, "myoffer_base_skip_icon", mn.n));
            }
            viewN.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.n.o0.1
                final /* synthetic */ ViewGroup o;

                /* renamed from: com.thinkup.basead.ui.n.o0$1$1 */
                public class C05161 implements m.o {
                    public C05161() {
                    }

                    @Override // com.thinkup.basead.ui.om.m.o
                    public final void o(int i, int i2) {
                        switch (i2) {
                            case 36:
                                break;
                            case 37:
                                if (o0.this.o0o < 2) {
                                    return;
                                }
                                break;
                            case 38:
                                if (o0.this.o0o < 3) {
                                    return;
                                }
                                break;
                            default:
                                return;
                        }
                        m.o oVar2 = o0.this.oo;
                        if (oVar2 != null) {
                            oVar2.o(i, i2);
                        }
                    }
                }

                public AnonymousClass1(ViewGroup viewGroup2) {
                    viewGroup = viewGroup2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CountDownView countDownView;
                    n.o oVar2 = o0.this.m0;
                    if (oVar2 != null) {
                        oVar2.o(true);
                    }
                    SecondEndCardView secondEndCardView3 = o0.this.nn;
                    if (secondEndCardView3 != null && secondEndCardView3.getParent() == null) {
                        o0 o0Var = o0.this;
                        if (o0Var.o0m) {
                            ViewGroup viewGroup2 = o0Var.on;
                            if (viewGroup2 != null) {
                                viewGroup2.setVisibility(4);
                                if (o0.this.on.getParent() instanceof ViewGroup) {
                                    ((ViewGroup) o0.this.on.getParent()).addView(o0.this.nn, -1, -1);
                                }
                            }
                        } else {
                            viewGroup.addView(o0Var.nn, -1, -1);
                        }
                        o0 o0Var2 = o0.this;
                        o0Var2.oo0 = o0Var2.nn;
                        o0 o0Var3 = o0.this;
                        o0Var3.o00 = new com.thinkup.basead.ui.om.o(o0Var3.m, o0Var3.n);
                        o0 o0Var4 = o0.this;
                        o0Var4.o00.m(o0Var4.nn);
                        o0.this.nn.setSecondECClickListener(new m.o() { // from class: com.thinkup.basead.ui.n.o0.1.1
                            public C05161() {
                            }

                            @Override // com.thinkup.basead.ui.om.m.o
                            public final void o(int i, int i2) {
                                switch (i2) {
                                    case 36:
                                        break;
                                    case 37:
                                        if (o0.this.o0o < 2) {
                                            return;
                                        }
                                        break;
                                    case 38:
                                        if (o0.this.o0o < 3) {
                                            return;
                                        }
                                        break;
                                    default:
                                        return;
                                }
                                m.o oVar22 = o0.this.oo;
                                if (oVar22 != null) {
                                    oVar22.o(i, i2);
                                }
                            }
                        });
                    }
                    o0 o0Var5 = o0.this;
                    o0Var5.m(o0Var5.n.nn.omon());
                    o0 o0Var6 = o0.this;
                    if (o0Var6.o0m && (countDownView = o0Var6.nm) != null) {
                        mon.o(countDownView);
                        ViewGroup.LayoutParams layoutParams = o0.this.nm.getLayoutParams();
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
                        layoutParams2.addRule(11);
                        layoutParams2.setMargins(0, o0o.o(o0.this.o, 8.0f), o0o.o(o0.this.o, 8.0f), 0);
                        o0 o0Var7 = o0.this;
                        o0Var7.nn.addCloseView(o0Var7.nm, layoutParams2);
                    }
                    o0.this.o(true);
                }
            });
        }
        this.o0n = false;
    }

    @Override // com.thinkup.basead.ui.n.o
    public final void o(long j) {
        super.o(j);
        if (this.n0 >= this.no) {
            com.thinkup.basead.ui.om.m.o(this.nm, true, this.n, false);
            this.nm.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.n.o0.2
                public AnonymousClass2() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    o0 o0Var = o0.this;
                    if (o0Var.o0n || o0Var.o0o != 4) {
                        n.o oVar = o0Var.m0;
                        if (oVar != null) {
                            oVar.m();
                            return;
                        }
                        return;
                    }
                    m.o oVar2 = o0Var.oo;
                    if (oVar2 != null) {
                        oVar2.o(1, 39);
                    }
                }
            });
        }
    }
}
