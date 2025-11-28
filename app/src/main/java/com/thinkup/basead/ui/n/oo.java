package com.thinkup.basead.ui.n;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.CountDownView;
import com.thinkup.basead.ui.component.emdcardimprove.RPSecondEndCardView;
import com.thinkup.basead.ui.component.emdcardimprove.SecondEndCardView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.improveclick.n;
import com.thinkup.basead.ui.om.m;
import com.thinkup.basead.ui.simpleview.SimplePlayer;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public final class oo extends o {
    ViewGroup nn;
    SimplePlayer o00;
    com.thinkup.basead.ui.om.o o0m;
    int o0n;
    SecondEndCardView o0o;
    private boolean oo0;

    /* renamed from: com.thinkup.basead.ui.n.oo$1 */
    public class AnonymousClass1 implements SimplePlayer.o {

        /* renamed from: com.thinkup.basead.ui.n.oo$1$1 */
        public class ViewOnClickListenerC05171 implements View.OnClickListener {
            public ViewOnClickListenerC05171() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.o oVar = oo.this.m0;
                if (oVar != null) {
                    oVar.m();
                }
            }
        }

        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.ui.simpleview.SimplePlayer.o
        public final void m() {
            SimplePlayer simplePlayer;
            if (!oo.this.oo0 && (simplePlayer = oo.this.o00) != null) {
                mon.o((View) simplePlayer);
            }
            oo.this.oo();
            oo ooVar = oo.this;
            ooVar.nm.refresh(ooVar.no);
            CountDownView countDownView = oo.this.nm;
            if (countDownView != null) {
                countDownView.setVisibility(0);
                oo ooVar2 = oo.this;
                CountDownView countDownView2 = ooVar2.nm;
                Context context = ooVar2.o;
                countDownView2.setCountDownEndDrawable(mon.o(context, o0o.o(context, "myoffer_base_close_icon", mn.n)));
                oo.this.nm.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.n.oo.1.1
                    public ViewOnClickListenerC05171() {
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        n.o oVar = oo.this.m0;
                        if (oVar != null) {
                            oVar.m();
                        }
                    }
                });
            }
        }

        @Override // com.thinkup.basead.ui.simpleview.SimplePlayer.o
        public final void o() {
            oo.o(oo.this);
        }
    }

    /* renamed from: com.thinkup.basead.ui.n.oo$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            m.o oVar = oo.this.oo;
            if (oVar != null) {
                oVar.o(14, 32);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.n.oo$3 */
    public class AnonymousClass3 implements View.OnClickListener {

        /* renamed from: com.thinkup.basead.ui.n.oo$3$1 */
        public class AnonymousClass1 implements View.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.o oVar = oo.this.m0;
                if (oVar != null) {
                    oVar.m();
                }
            }
        }

        /* renamed from: com.thinkup.basead.ui.n.oo$3$2 */
        public class AnonymousClass2 implements m.o {
            public AnonymousClass2() {
            }

            @Override // com.thinkup.basead.ui.om.m.o
            public final void o(int i, int i2) {
                switch (i2) {
                    case 33:
                    case 35:
                        if (oo.this.o0n < 2) {
                            return;
                        }
                        break;
                    case 34:
                        break;
                    default:
                        return;
                }
                m.o oVar = oo.this.oo;
                if (oVar != null) {
                    oVar.o(i, i2);
                }
            }
        }

        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            oo ooVar = oo.this;
            CountDownView countDownView = ooVar.nm;
            Context context = ooVar.o;
            countDownView.setCountDownEndDrawable(mon.o(context, o0o.o(context, "myoffer_base_close_icon", mn.n)));
            oo.this.nm.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.n.oo.3.1
                public AnonymousClass1() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    n.o oVar = oo.this.m0;
                    if (oVar != null) {
                        oVar.m();
                    }
                }
            });
            SimplePlayer simplePlayer = oo.this.o00;
            if (simplePlayer != null) {
                simplePlayer.stopVideo();
            }
            n.o oVar = oo.this.m0;
            if (oVar != null) {
                oVar.o(true);
            }
            SecondEndCardView secondEndCardView = oo.this.o0o;
            if (secondEndCardView != null && secondEndCardView.getParent() == null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                oo ooVar2 = oo.this;
                ooVar2.nn.addView(ooVar2.o0o, 1, layoutParams);
                oo.this.o0o.setSecondECClickListener(new m.o() { // from class: com.thinkup.basead.ui.n.oo.3.2
                    public AnonymousClass2() {
                    }

                    @Override // com.thinkup.basead.ui.om.m.o
                    public final void o(int i, int i2) {
                        switch (i2) {
                            case 33:
                            case 35:
                                if (oo.this.o0n < 2) {
                                    return;
                                }
                                break;
                            case 34:
                                break;
                            default:
                                return;
                        }
                        m.o oVar2 = oo.this.oo;
                        if (oVar2 != null) {
                            oVar2.o(i, i2);
                        }
                    }
                });
            }
            oo ooVar3 = oo.this;
            com.thinkup.basead.ui.om.m.o(ooVar3.nm, true, ooVar3.n, false);
            oo.this.o(true);
        }
    }

    public oo(Context context, ooo oooVar, oom oomVar, m.o oVar, int i, ViewGroup viewGroup) {
        super(context, oooVar, oomVar, oVar, i, viewGroup);
        this.oo0 = false;
        this.o0n = 1;
    }

    public static /* synthetic */ boolean o(oo ooVar) {
        ooVar.oo0 = true;
        return true;
    }

    private void m(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.o).inflate(o0o.o(this.o, "myoffer_include_4_element", "layout"), (ViewGroup) null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        viewGroup.addView(viewInflate, layoutParams);
    }

    @Override // com.thinkup.basead.ui.n.o
    public final void o(ViewGroup viewGroup) {
        String strOmm0;
        super.o(viewGroup);
        this.nn = viewGroup;
        oon oonVarO0m = this.m.o0m();
        if (oonVarO0m != null) {
            strOmm0 = oonVarO0m.omm0();
            this.o0n = oonVarO0m.omno();
        } else {
            strOmm0 = "";
        }
        m(this.n.nn.oonm());
        CountDownView countDownView = this.nm;
        Context context = this.o;
        countDownView.setCountDownEndDrawable(mon.o(context, o0o.o(context, "myoffer_base_skip_icon", mn.n)));
        SimplePlayer simplePlayer = new SimplePlayer(this.o);
        this.o00 = simplePlayer;
        viewGroup.addView(simplePlayer, -1, -1);
        this.o00.load(strOmm0, true);
        this.o00.setSimplePlayerViewListener(new SimplePlayer.o() { // from class: com.thinkup.basead.ui.n.oo.1

            /* renamed from: com.thinkup.basead.ui.n.oo$1$1 */
            public class ViewOnClickListenerC05171 implements View.OnClickListener {
                public ViewOnClickListenerC05171() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    n.o oVar = oo.this.m0;
                    if (oVar != null) {
                        oVar.m();
                    }
                }
            }

            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.ui.simpleview.SimplePlayer.o
            public final void m() {
                SimplePlayer simplePlayer2;
                if (!oo.this.oo0 && (simplePlayer2 = oo.this.o00) != null) {
                    mon.o((View) simplePlayer2);
                }
                oo.this.oo();
                oo ooVar = oo.this;
                ooVar.nm.refresh(ooVar.no);
                CountDownView countDownView2 = oo.this.nm;
                if (countDownView2 != null) {
                    countDownView2.setVisibility(0);
                    oo ooVar2 = oo.this;
                    CountDownView countDownView22 = ooVar2.nm;
                    Context context2 = ooVar2.o;
                    countDownView22.setCountDownEndDrawable(mon.o(context2, o0o.o(context2, "myoffer_base_close_icon", mn.n)));
                    oo.this.nm.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.n.oo.1.1
                        public ViewOnClickListenerC05171() {
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            n.o oVar = oo.this.m0;
                            if (oVar != null) {
                                oVar.m();
                            }
                        }
                    });
                }
            }

            @Override // com.thinkup.basead.ui.simpleview.SimplePlayer.o
            public final void o() {
                oo.o(oo.this);
            }
        });
        this.o00.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.n.oo.2
            public AnonymousClass2() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.o oVar = oo.this.oo;
                if (oVar != null) {
                    oVar.o(14, 32);
                }
            }
        });
        RPSecondEndCardView rPSecondEndCardView = new RPSecondEndCardView(this.o);
        this.o0o = rPSecondEndCardView;
        if (oonVarO0m != null) {
            rPSecondEndCardView.setAdTitle(oonVarO0m.ommm());
            this.o0o.setAdIcon(oonVarO0m.ommo());
            this.o0o.setAdPoster(oonVarO0m.ommn());
            String strOmn0 = oonVarO0m.omn0();
            if (!TextUtils.isEmpty(strOmn0)) {
                this.o0o.setCTAText(strOmn0);
            } else if (this.m.moo() == 4) {
                this.o0o.setCTAText(this.o.getResources().getString(o0o.o(this.o, "myoffer_rp_second_hint_link4_text", "string")));
            }
        }
        this.o0o.setBackgroundColor(Color.parseColor("#CC000000"));
        View viewInflate = LayoutInflater.from(this.o).inflate(o0o.o(this.o, "myoffer_include_4_element", "layout"), (ViewGroup) null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        viewGroup.addView(viewInflate, layoutParams);
        com.thinkup.basead.ui.om.o oVar = new com.thinkup.basead.ui.om.o(this.m, this.n);
        this.o0m = oVar;
        oVar.m(viewGroup);
    }

    @Override // com.thinkup.basead.ui.n.o
    public final void o(long j) {
        super.o(j);
        if (this.n0 >= this.no) {
            com.thinkup.basead.ui.om.m.o(this.nm, true, this.n, false);
            this.nm.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.n.oo.3

                /* renamed from: com.thinkup.basead.ui.n.oo$3$1 */
                public class AnonymousClass1 implements View.OnClickListener {
                    public AnonymousClass1() {
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        n.o oVar = oo.this.m0;
                        if (oVar != null) {
                            oVar.m();
                        }
                    }
                }

                /* renamed from: com.thinkup.basead.ui.n.oo$3$2 */
                public class AnonymousClass2 implements m.o {
                    public AnonymousClass2() {
                    }

                    @Override // com.thinkup.basead.ui.om.m.o
                    public final void o(int i, int i2) {
                        switch (i2) {
                            case 33:
                            case 35:
                                if (oo.this.o0n < 2) {
                                    return;
                                }
                                break;
                            case 34:
                                break;
                            default:
                                return;
                        }
                        m.o oVar2 = oo.this.oo;
                        if (oVar2 != null) {
                            oVar2.o(i, i2);
                        }
                    }
                }

                public AnonymousClass3() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    oo ooVar = oo.this;
                    CountDownView countDownView = ooVar.nm;
                    Context context = ooVar.o;
                    countDownView.setCountDownEndDrawable(mon.o(context, o0o.o(context, "myoffer_base_close_icon", mn.n)));
                    oo.this.nm.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.n.oo.3.1
                        public AnonymousClass1() {
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            n.o oVar = oo.this.m0;
                            if (oVar != null) {
                                oVar.m();
                            }
                        }
                    });
                    SimplePlayer simplePlayer = oo.this.o00;
                    if (simplePlayer != null) {
                        simplePlayer.stopVideo();
                    }
                    n.o oVar = oo.this.m0;
                    if (oVar != null) {
                        oVar.o(true);
                    }
                    SecondEndCardView secondEndCardView = oo.this.o0o;
                    if (secondEndCardView != null && secondEndCardView.getParent() == null) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        oo ooVar2 = oo.this;
                        ooVar2.nn.addView(ooVar2.o0o, 1, layoutParams);
                        oo.this.o0o.setSecondECClickListener(new m.o() { // from class: com.thinkup.basead.ui.n.oo.3.2
                            public AnonymousClass2() {
                            }

                            @Override // com.thinkup.basead.ui.om.m.o
                            public final void o(int i, int i2) {
                                switch (i2) {
                                    case 33:
                                    case 35:
                                        if (oo.this.o0n < 2) {
                                            return;
                                        }
                                        break;
                                    case 34:
                                        break;
                                    default:
                                        return;
                                }
                                m.o oVar2 = oo.this.oo;
                                if (oVar2 != null) {
                                    oVar2.o(i, i2);
                                }
                            }
                        });
                    }
                    oo ooVar3 = oo.this;
                    com.thinkup.basead.ui.om.m.o(ooVar3.nm, true, ooVar3.n, false);
                    oo.this.o(true);
                }
            });
        }
    }
}
