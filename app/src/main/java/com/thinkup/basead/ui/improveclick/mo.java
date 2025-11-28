package com.thinkup.basead.ui.improveclick;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.BaseShakeView;
import com.thinkup.basead.ui.ShakeNativeBorderThumbView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.ooo.o0o;
import java.util.Map;

/* loaded from: classes7.dex */
public final class mo extends m {
    BaseShakeView m;
    BaseShakeView o;
    long o00;
    private final int o0o = 12;
    private final int o0m = 252;
    private final int o0n = 132;
    private final int oo0 = 48;
    private final int ooo = 86;
    private boolean oom = false;
    final long n = 3000;
    final long n0 = 500;
    boolean no = false;
    boolean nm = false;
    boolean nn = false;

    private void m(Map<String, Object> map) {
        BaseShakeView baseShakeView;
        View view = this.mm;
        int iIndexOfChild = (view == null || this.on.indexOfChild(view) <= 0) ? -1 : this.on.indexOfChild(this.mm);
        int i = this.m0;
        RelativeLayout relativeLayout = null;
        if (i == 1 || i == 2) {
            try {
                relativeLayout = (RelativeLayout) this.on.findViewById(o0o.o(this.o0, "myoffer_end_card_id", "id"));
            } catch (Throwable unused) {
            }
            BaseShakeView baseShakeView2 = this.o;
            if (baseShakeView2 != null) {
                mon.o((View) baseShakeView2);
                this.o.setVisibility(8);
                if (relativeLayout != null) {
                    relativeLayout.addView(this.o);
                    return;
                } else {
                    this.on.addView(this.o, iIndexOfChild);
                    return;
                }
            }
            return;
        }
        if (i == 3) {
            BaseShakeView baseShakeView3 = this.o;
            if (baseShakeView3 != null) {
                mon.o((View) baseShakeView3);
                this.o.setVisibility(0);
                if (iIndexOfChild > 0) {
                    iIndexOfChild++;
                }
                this.on.addView(this.o, iIndexOfChild);
                return;
            }
            return;
        }
        if (i != 5 && i != 6) {
            if (i == 100 && (baseShakeView = this.o) != null) {
                mon.o((View) baseShakeView);
                this.o.setVisibility(0);
                this.on.addView(this.o);
                return;
            }
            return;
        }
        BaseShakeView baseShakeView4 = this.o;
        if (baseShakeView4 != null) {
            mon.o((View) baseShakeView4);
            Object obj = map != null ? map.get(om.o.m) : null;
            if (obj != null && (obj instanceof ViewGroup)) {
                BaseShakeView baseShakeView5 = this.o;
                if (baseShakeView5 instanceof ShakeNativeBorderThumbView) {
                    ((ShakeNativeBorderThumbView) baseShakeView5).changeBackground();
                    if (obj instanceof FrameLayout) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        this.o.setLayoutParams(layoutParams);
                    }
                }
                ((ViewGroup) obj).addView(this.o);
                return;
            }
            if (this.on.getMeasuredWidth() < m0.o().o(this.o0) || this.on.getMeasuredHeight() < m0.o().m(this.o0)) {
                Object obj2 = map.get(om.o.n);
                if (obj2 == null || !(obj2 instanceof com.thinkup.basead.on.om)) {
                    return;
                }
                ((com.thinkup.basead.on.om) obj2).onTUImproveClickViewRenderFail(1);
                return;
            }
            if (this.on instanceof FrameLayout) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 21;
                this.o.setLayoutParams(layoutParams2);
            }
            this.on.addView(this.o);
        }
    }

    private void n() {
        if (this.o == null || this.m == null || this.oom || !om()) {
            return;
        }
        this.oom = true;
        this.o.setVisibility(0);
        this.o.postDelayed(new Runnable() { // from class: com.thinkup.basead.ui.improveclick.mo.1
            @Override // java.lang.Runnable
            public final void run() {
                if (mo.this.om()) {
                    try {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.2f);
                        valueAnimatorOfFloat.setDuration(500L);
                        valueAnimatorOfFloat.setRepeatCount(1);
                        valueAnimatorOfFloat.setRepeatMode(2);
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.thinkup.basead.ui.improveclick.mo.1.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                if (mo.this.m != null) {
                                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    mo moVar = mo.this;
                                    if (moVar.o != null && moVar.m.getParent() == null) {
                                        mo.this.o.setAlpha(fFloatValue);
                                    }
                                    if (mo.this.m.getParent() != null) {
                                        mo.this.m.setAlpha(fFloatValue);
                                    }
                                }
                            }
                        });
                        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.thinkup.basead.ui.improveclick.mo.1.2
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                                int iIndexOfChild;
                                super.onAnimationRepeat(animator);
                                try {
                                    mo moVar = mo.this;
                                    if (moVar.m == null || !moVar.om()) {
                                        return;
                                    }
                                    mon.o((View) mo.this.m);
                                    mo moVar2 = mo.this;
                                    RelativeLayout relativeLayout = (RelativeLayout) moVar2.on.findViewById(o0o.o(moVar2.o0, "myoffer_end_card_id", "id"));
                                    if (relativeLayout != null) {
                                        relativeLayout.addView(mo.this.m);
                                    } else {
                                        mo moVar3 = mo.this;
                                        View view = moVar3.mm;
                                        if (view == null || moVar3.on.indexOfChild(view) <= 0) {
                                            iIndexOfChild = -1;
                                        } else {
                                            mo moVar4 = mo.this;
                                            iIndexOfChild = moVar4.on.indexOfChild(moVar4.mm);
                                        }
                                        mo moVar5 = mo.this;
                                        moVar5.on.addView(moVar5.m, iIndexOfChild);
                                    }
                                    mo.this.m.setAlpha(0.2f);
                                    mo.this.o.setVisibility(8);
                                } catch (Throwable unused) {
                                }
                            }
                        });
                        valueAnimatorOfFloat.start();
                    } catch (Throwable unused) {
                        if (mo.this.om()) {
                            BaseShakeView baseShakeView = mo.this.m;
                            if (baseShakeView == null || baseShakeView.getParent() == null) {
                                mo.this.o.setVisibility(0);
                            } else {
                                mo.this.o.setVisibility(8);
                                mo.this.m.setVisibility(0);
                            }
                        }
                    }
                }
            }
        }, 3000L);
    }

    private void o0() {
        oo();
        if (this.m == null || this.m0 != 1 || com.thinkup.basead.m.oo.m(this.oo) || com.thinkup.basead.m.oo.o(this.oo)) {
            return;
        }
        if (this.om.nn.m0m() == 0 || no.om(this.o0) == 2) {
            this.m.setAlpha(1.0f);
            this.m.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean om() {
        return (this.m0 == 1 && com.thinkup.basead.m.oo.o(this.oo, this.om) && this.no) ? false : true;
    }

    private void oo() {
        BaseShakeView baseShakeView = this.o;
        if (baseShakeView != null) {
            baseShakeView.setVisibility(8);
        }
        BaseShakeView baseShakeView2 = this.m;
        if (baseShakeView2 != null) {
            baseShakeView2.setVisibility(8);
        }
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o() {
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x018c  */
    @Override // com.thinkup.basead.ui.improveclick.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(android.content.Context r14, com.thinkup.core.common.on.ooo r15, com.thinkup.core.common.on.oom r16, android.view.ViewGroup r17, android.widget.RelativeLayout r18, android.view.View r19, int r20, com.thinkup.basead.ui.improveclick.m.o r21) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.improveclick.mo.o(android.content.Context, com.thinkup.core.common.on.ooo, com.thinkup.core.common.on.oom, android.view.ViewGroup, android.widget.RelativeLayout, android.view.View, int, com.thinkup.basead.ui.improveclick.m$o):void");
    }

    public final boolean m() {
        if (!com.thinkup.basead.ui.om.m.o(this.o00, this.om)) {
            return false;
        }
        int i = this.m0;
        if (i == 1 || i == 2) {
            return this.nm;
        }
        return (i == 3 && this.nn) ? false : true;
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o(int i, Map<String, Object> map) {
        BaseShakeView baseShakeView;
        if (i != 102) {
            if (i != 103) {
                if (i == 105) {
                    oo();
                    return;
                }
                if (i == 106) {
                    if (this.m0 == 3 && com.thinkup.basead.m.oo.m(this.oo)) {
                        m(map);
                        return;
                    }
                    return;
                }
                if (i != 118) {
                    if (i == 119) {
                        oo();
                        return;
                    }
                    if (i == 303) {
                        if (this.m0 == 100) {
                            m(map);
                            return;
                        }
                        return;
                    }
                    if (i != 304) {
                        switch (i) {
                            case 110:
                                this.nm = true;
                                break;
                            case 111:
                                this.nm = false;
                                break;
                            case 112:
                                break;
                            default:
                                switch (i) {
                                    case 114:
                                        this.o00 = System.currentTimeMillis();
                                        Object obj = map.get(om.o.o);
                                        boolean z = (obj instanceof Integer) && ((Integer) obj).intValue() == 1;
                                        if (z && (baseShakeView = this.m) != null) {
                                            ViewGroup.LayoutParams layoutParams = baseShakeView.getLayoutParams();
                                            int iO = o0o.o(this.o0, 12.0f);
                                            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                                                ((RelativeLayout.LayoutParams) layoutParams).setMargins(iO, 0, 0, o0o.o(this.o0, 48.0f));
                                            }
                                        }
                                        int i2 = this.m0;
                                        if (i2 == 1) {
                                            m(map);
                                            n();
                                            break;
                                        } else if (!z && (i2 != 2 || com.thinkup.basead.m.oo.o(this.oo))) {
                                            int i3 = this.m0;
                                            if (i3 == 5 || i3 == 6) {
                                                m(map);
                                                break;
                                            }
                                        } else {
                                            m(map);
                                            n();
                                            break;
                                        }
                                        break;
                                    case 115:
                                        this.nn = true;
                                        break;
                                    case 116:
                                        if (this.m0 == 3 && !com.thinkup.basead.m.oo.m(this.oo)) {
                                            m(map);
                                            break;
                                        }
                                        break;
                                }
                        }
                        return;
                    }
                    if (this.m0 != 100) {
                        return;
                    }
                } else if (this.m0 != 3 || !com.thinkup.basead.m.oo.m(this.oo, this.om)) {
                    return;
                }
            } else if (!m.o(map)) {
                return;
            }
            oo();
            return;
        }
        this.no = true;
        if (this.m0 == 1 && com.thinkup.basead.m.oo.o(this.oo, this.om)) {
            oo();
            if (this.m == null || this.m0 != 1 || com.thinkup.basead.m.oo.m(this.oo) || com.thinkup.basead.m.oo.o(this.oo)) {
                return;
            }
            if (this.om.nn.m0m() == 0 || no.om(this.o0) == 2) {
                this.m.setAlpha(1.0f);
                this.m.setVisibility(0);
            }
        }
    }

    private void o(BaseShakeView baseShakeView, boolean z) {
        if (z) {
            baseShakeView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.improveclick.mo.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.o oVar = mo.this.mn;
                    if (oVar != null) {
                        oVar.o(1, 5);
                    }
                }
            });
        }
        baseShakeView.setOnShakeListener(new BaseShakeView.o() { // from class: com.thinkup.basead.ui.improveclick.mo.3
            @Override // com.thinkup.basead.ui.BaseShakeView.o
            public final boolean o() {
                if (!mo.this.m()) {
                    return false;
                }
                m.o oVar = mo.this.mn;
                if (oVar == null) {
                    return true;
                }
                oVar.o(4, 5);
                return true;
            }
        }, this.om.nn);
    }
}
