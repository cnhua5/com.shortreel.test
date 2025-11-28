package com.thinkup.expressad.video.dynview.mm;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.video.dynview.widget.TUFramLayout;
import com.thinkup.expressad.video.dynview.widget.TULevelLayoutView;
import com.thinkup.expressad.video.dynview.widget.TURelativeLayout;
import com.thinkup.expressad.video.module.TUClickCTAView;
import com.thinkup.expressad.video.widget.SoundImageView;

/* loaded from: classes7.dex */
public final class m {
    private String o = "thinkup_top_play_bg";
    private String m = "thinkup_top_finger_bg";
    private String n = "thinkup_bottom_play_bg";
    private String o0 = "thinkup_bottom_finger_bg";
    private String oo = "thinkup_tv_count";
    private String om = "thinkup_sound_switch";
    private String on = "thinkup_top_control";
    private String m0 = "thinkup_tv_title";
    private String mo = "thinkup_tv_desc";
    private String mm = "thinkup_tv_install";
    private String mn = "thinkup_sv_starlevel";
    private String n0 = "thinkup_sv_heat_count_level";
    private String no = "thinkup_tv_cta";
    private String nm = "thinkup_native_ec_controller";
    private String nn = "thinkup_reward_shape_choice_rl";
    private String o00 = "#FFFFFF";
    private String o0o = "#FF000000";
    private String o0m = "#40000000";
    private String o0n = "#CAEF79";
    private String oo0 = "#2196F3";
    private String ooo = "#402196F3";
    private String oom = "#8FC31F";
    private String oon = "#03A9F4";
    private String om0 = "#FF89C120";
    private String omo = "#FF2BAE5D";
    private boolean omm = false;

    private void m(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(o(this.on));
        if (relativeLayout != null) {
            if (com.thinkup.expressad.video.dynview.o.m.o == 0 && com.thinkup.expressad.video.dynview.o.m.m == 0 && com.thinkup.expressad.video.dynview.o.m.n == 0 && com.thinkup.expressad.video.dynview.o.m.o0 == 0) {
                return;
            }
            relativeLayout.setVisibility(4);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
            alphaAnimation.setDuration(200L);
            relativeLayout.startAnimation(alphaAnimation);
            relativeLayout.setVisibility(0);
        }
    }

    private static void o() {
    }

    private void o0(View view, com.thinkup.expressad.video.dynview.n nVar) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(o(this.nm));
        if (relativeLayout != null) {
            if (nVar.oo() == 1) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(layoutParams.leftMargin + com.thinkup.expressad.video.dynview.o.m.o, layoutParams.topMargin + com.thinkup.expressad.video.dynview.o.m.n, layoutParams.rightMargin + com.thinkup.expressad.video.dynview.o.m.m, layoutParams.bottomMargin + com.thinkup.expressad.video.dynview.o.m.o0);
                relativeLayout.setLayoutParams(layoutParams);
                return;
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.setMargins(layoutParams2.leftMargin + com.thinkup.expressad.video.dynview.o.m.o, layoutParams2.topMargin + com.thinkup.expressad.video.dynview.o.m.n, layoutParams2.rightMargin + com.thinkup.expressad.video.dynview.o.m.m, layoutParams2.bottomMargin + com.thinkup.expressad.video.dynview.o.m.o0);
            relativeLayout.setLayoutParams(layoutParams2);
        }
    }

    public final void n(View view, com.thinkup.expressad.video.dynview.n nVar) {
        if (view == null || nVar == null) {
            return;
        }
        if (view.getContext() != null) {
            this.omm = false;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(o(this.mn));
            View viewFindViewById = view.findViewById(o(this.no));
            if (linearLayout != null && (linearLayout instanceof TULevelLayoutView)) {
                if (nVar.oo() == 1) {
                    linearLayout.setOrientation(1);
                } else {
                    linearLayout.setOrientation(0);
                }
            }
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(o(this.nm));
            if (relativeLayout != null) {
                if (nVar.oo() == 1) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.setMargins(layoutParams.leftMargin + com.thinkup.expressad.video.dynview.o.m.o, layoutParams.topMargin + com.thinkup.expressad.video.dynview.o.m.n, layoutParams.rightMargin + com.thinkup.expressad.video.dynview.o.m.m, layoutParams.bottomMargin + com.thinkup.expressad.video.dynview.o.m.o0);
                    relativeLayout.setLayoutParams(layoutParams);
                } else {
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                    layoutParams2.setMargins(layoutParams2.leftMargin + com.thinkup.expressad.video.dynview.o.m.o, layoutParams2.topMargin + com.thinkup.expressad.video.dynview.o.m.n, layoutParams2.rightMargin + com.thinkup.expressad.video.dynview.o.m.m, layoutParams2.bottomMargin + com.thinkup.expressad.video.dynview.o.m.o0);
                    relativeLayout.setLayoutParams(layoutParams2);
                }
            }
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof TextView) {
                    TextView textView = (TextView) viewFindViewById;
                    textView.setTextColor(Color.parseColor(this.o00));
                    textView.setTextSize(22.0f);
                    com.thinkup.expressad.video.dynview.mo.m.o.o(viewFindViewById, 1.0f, nVar.mo() == 1302 ? 25 : 5, this.o0n, new String[]{this.om0, this.omo}, GradientDrawable.Orientation.LEFT_RIGHT);
                }
                int iMo = nVar.mo();
                if (iMo == 404 || iMo == 704 || iMo == 1402) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    new com.thinkup.expressad.video.dynview.m0.m();
                    animatorSet.playTogether(com.thinkup.expressad.video.dynview.m0.m.n(viewFindViewById));
                    animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.thinkup.expressad.video.dynview.mm.m.1
                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                        }
                    });
                    if (view instanceof TUFramLayout) {
                        ((TUFramLayout) view).setAnimatorSet(animatorSet);
                    }
                    if (view instanceof TURelativeLayout) {
                        ((TURelativeLayout) view).setAnimatorSet(animatorSet);
                    }
                }
            }
        }
        new com.thinkup.expressad.video.dynview.m0.m();
        com.thinkup.expressad.video.dynview.m0.m.oo(view);
    }

    public final void o(View view) {
        ObjectAnimator objectAnimatorO;
        ObjectAnimator objectAnimatorM;
        ObjectAnimator objectAnimatorO2;
        if (view == null || !(view instanceof TUFramLayout)) {
            return;
        }
        TUFramLayout tUFramLayout = (TUFramLayout) view;
        AnimatorSet animatorSet = new AnimatorSet();
        if (view.getContext() != null) {
            this.omm = false;
            ImageView imageView = (ImageView) view.findViewById(o(this.o));
            ImageView imageView2 = (ImageView) view.findViewById(o(this.m));
            ImageView imageView3 = (ImageView) view.findViewById(o(this.n));
            ImageView imageView4 = (ImageView) view.findViewById(o(this.o0));
            ObjectAnimator objectAnimatorM2 = null;
            if (imageView != null) {
                new com.thinkup.expressad.video.dynview.m0.m();
                objectAnimatorO = com.thinkup.expressad.video.dynview.m0.m.o(imageView);
            } else {
                objectAnimatorO = null;
            }
            if (imageView2 != null) {
                new com.thinkup.expressad.video.dynview.m0.m();
                objectAnimatorM = com.thinkup.expressad.video.dynview.m0.m.m(imageView2);
            } else {
                objectAnimatorM = null;
            }
            if (imageView3 != null) {
                new com.thinkup.expressad.video.dynview.m0.m();
                objectAnimatorO2 = com.thinkup.expressad.video.dynview.m0.m.o(imageView3);
            } else {
                objectAnimatorO2 = null;
            }
            if (imageView4 != null) {
                new com.thinkup.expressad.video.dynview.m0.m();
                objectAnimatorM2 = com.thinkup.expressad.video.dynview.m0.m.m(imageView4);
            }
            if (objectAnimatorO == null || objectAnimatorO2 == null || objectAnimatorM == null || objectAnimatorM2 == null) {
                return;
            }
            animatorSet.playTogether(objectAnimatorO, objectAnimatorO2, objectAnimatorM, objectAnimatorM2);
            tUFramLayout.setAnimatorSet(animatorSet);
        }
    }

    public final void m(View view, com.thinkup.expressad.video.dynview.n nVar) {
        Context context;
        int iM;
        if (view == null || nVar == null || (context = view.getContext()) == null) {
            return;
        }
        if (nVar.oo() == 1) {
            view.setBackgroundDrawable(context.getResources().getDrawable(mn.o(context, this.nn, mn.n)));
            TextView textView = (TextView) view.findViewById(o(this.m0));
            if (textView != null) {
                textView.setTextColor(Color.parseColor(this.o0o));
            }
            TextView textView2 = (TextView) view.findViewById(o(this.mo));
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor(this.o0o));
            }
            iM = oom.m(context, 2.0f);
        } else {
            iM = oom.m(context, 10.0f);
            view.getBackground().setAlpha(100);
        }
        int iM2 = oom.m(context, 8.0f);
        View viewFindViewById = view.findViewById(o(this.mm));
        if (viewFindViewById != null) {
            if (nVar.om() != null && (nVar.om() instanceof TUClickCTAView)) {
                new com.thinkup.expressad.video.dynview.m0.m();
                ((TUClickCTAView) nVar.om()).setObjectAnimator(com.thinkup.expressad.video.dynview.m0.m.n(viewFindViewById));
            }
            if (viewFindViewById instanceof TextView) {
                TextView textView3 = (TextView) viewFindViewById;
                textView3.setTextColor(Color.parseColor(this.o00));
                textView3.setTextSize(15.0f);
                String str = this.oom;
                String str2 = this.o0n;
                com.thinkup.expressad.video.dynview.mo.m.o.o(textView3, 1.0f, 5.0f, str2, new String[]{str, str2}, GradientDrawable.Orientation.LEFT_RIGHT);
            }
        }
        if (view.getLayoutParams() == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(iM, iM, iM, iM2);
            layoutParams.height = oom.m(context, 60.0f);
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(android.view.View r12, com.thinkup.expressad.video.dynview.n r13) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.dynview.mm.m.o(android.view.View, com.thinkup.expressad.video.dynview.n):void");
    }

    private static int m(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    private void o(Context context, View view, com.thinkup.expressad.video.dynview.n nVar) {
        SoundImageView soundImageView = (SoundImageView) view.findViewById(o(this.om));
        int iM = oom.m(context, 60.0f);
        int iM2 = oom.m(context, 10.0f);
        if (soundImageView != null) {
            nVar.oo();
            ((FrameLayout.LayoutParams) soundImageView.getLayoutParams()).setMargins(iM2, 0, 0, iM);
        }
    }

    private static int o(String str) {
        return mn.o(o0n.m().on(), str, "id");
    }
}
