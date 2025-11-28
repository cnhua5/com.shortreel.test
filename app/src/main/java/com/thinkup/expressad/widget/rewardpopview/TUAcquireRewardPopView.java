package com.thinkup.expressad.widget.rewardpopview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.GravityCompat;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.widget.rewardpopview.TUGradientAndShadowTextView;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* loaded from: classes7.dex */
public class TUAcquireRewardPopView extends RelativeLayout {
    private n m;
    private int m0;
    private boolean mm;
    private TextView mn;
    private boolean mo;
    private AnimationSet n;
    private final View.OnClickListener n0;
    private Runnable nm;
    private View.OnTouchListener nn;
    private Runnable no;
    private final String o;
    private float o0;
    private final View.OnClickListener o00;
    private final View.OnClickListener o0o;
    private float om;
    private float on;
    private float oo;

    /* renamed from: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView$1, reason: invalid class name */
    public class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            TUAcquireRewardPopView.o(TUAcquireRewardPopView.this, view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            if (TUAcquireRewardPopView.this.n != null) {
                TUAcquireRewardPopView.this.n.cancel();
            }
        }
    }

    /* renamed from: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView$3, reason: invalid class name */
    public class AnonymousClass3 implements View.OnAttachStateChangeListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            TUAcquireRewardPopView.this.setLongClickable(true);
            TUAcquireRewardPopView tUAcquireRewardPopView = TUAcquireRewardPopView.this;
            tUAcquireRewardPopView.setOnTouchListener(tUAcquireRewardPopView.nn);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView$4, reason: invalid class name */
    public class AnonymousClass4 implements Animation.AnimationListener {
        final /* synthetic */ View o;

        public AnonymousClass4(View view) {
            this.o = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            this.o.startAnimation(TUAcquireRewardPopView.this.n);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView$5, reason: invalid class name */
    public class AnonymousClass5 implements Animation.AnimationListener {
        final /* synthetic */ AlphaAnimation m;
        final /* synthetic */ View o;

        public AnonymousClass5(View view, AlphaAnimation alphaAnimation) {
            this.o = view;
            this.m = alphaAnimation;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            this.o.startAnimation(this.m);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public TUAcquireRewardPopView(Context context) {
        super(context);
        this.o = "TUAcquireRewardPopView";
        this.o0 = 0.0f;
        this.oo = 0.0f;
        this.om = 0.0f;
        this.on = 0.0f;
        this.n0 = new View.OnClickListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TUAcquireRewardPopView tUAcquireRewardPopView = TUAcquireRewardPopView.this;
                tUAcquireRewardPopView.removeCallbacks(tUAcquireRewardPopView.no);
                String str = (String) view.getTag();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean zContains = TUAcquireRewardPopView.this.m.o0o.contains(str);
                TUAcquireRewardPopView tUAcquireRewardPopView2 = TUAcquireRewardPopView.this;
                View viewOo = zContains ? TUAcquireRewardPopView.oo(tUAcquireRewardPopView2) : TUAcquireRewardPopView.om(tUAcquireRewardPopView2);
                View childAt = TUAcquireRewardPopView.this.getChildAt(0);
                if (childAt != null) {
                    TUAcquireRewardPopView.o(TUAcquireRewardPopView.this, childAt, viewOo);
                }
                if (TUAcquireRewardPopView.this.m.mnm != null) {
                    if (zContains) {
                        TUAcquireRewardPopView.this.m.mnm.o(TUAcquireRewardPopView.this.m.oo);
                    } else {
                        TUAcquireRewardPopView.this.m.mnm.o();
                    }
                }
                TUAcquireRewardPopView tUAcquireRewardPopView3 = TUAcquireRewardPopView.this;
                tUAcquireRewardPopView3.postDelayed(tUAcquireRewardPopView3.nm, 2000L);
            }
        };
        this.no = new Runnable() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.7
            @Override // java.lang.Runnable
            public final void run() {
                if (TUAcquireRewardPopView.this.m0 > 0) {
                    TUAcquireRewardPopView.mm(TUAcquireRewardPopView.this);
                    TUAcquireRewardPopView tUAcquireRewardPopView = TUAcquireRewardPopView.this;
                    tUAcquireRewardPopView.postDelayed(tUAcquireRewardPopView.no, 1000L);
                } else {
                    if (TUAcquireRewardPopView.this.m.mnm != null) {
                        TUAcquireRewardPopView.this.m.mnm.o();
                    }
                    TUAcquireRewardPopView.mo(TUAcquireRewardPopView.this);
                    TUAcquireRewardPopView.this.setVisibility(8);
                    TUAcquireRewardPopView.this.removeAllViews();
                }
            }
        };
        this.nm = new Runnable() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.8
            @Override // java.lang.Runnable
            public final void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.8.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        TUAcquireRewardPopView.mo(TUAcquireRewardPopView.this);
                        TUAcquireRewardPopView.this.setVisibility(8);
                        TUAcquireRewardPopView.this.removeAllViews();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }
                });
                TUAcquireRewardPopView.this.startAnimation(alphaAnimation);
            }
        };
        this.nn = new View.OnTouchListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.9
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    TUAcquireRewardPopView.this.o0 = motionEvent.getX();
                    TUAcquireRewardPopView.this.oo = motionEvent.getY();
                } else if (action != 1) {
                    if (action == 2) {
                        TUAcquireRewardPopView.this.om = motionEvent.getX();
                        TUAcquireRewardPopView.this.on = motionEvent.getY();
                    }
                } else if (TUAcquireRewardPopView.this.om <= TUAcquireRewardPopView.this.o0) {
                    o oVar = TUAcquireRewardPopView.this.m.mnm;
                    float unused = TUAcquireRewardPopView.this.o0;
                    float unused2 = TUAcquireRewardPopView.this.oo;
                    oVar.m();
                } else if (Math.abs(TUAcquireRewardPopView.this.om - TUAcquireRewardPopView.this.o0) <= 50.0f || Math.abs(TUAcquireRewardPopView.this.on - TUAcquireRewardPopView.this.oo) >= 100.0f) {
                    o oVar2 = TUAcquireRewardPopView.this.m.mnm;
                    float unused3 = TUAcquireRewardPopView.this.o0;
                    float unused4 = TUAcquireRewardPopView.this.oo;
                    oVar2.m();
                } else {
                    if (TUAcquireRewardPopView.this.mm) {
                        return false;
                    }
                    TUAcquireRewardPopView tUAcquireRewardPopView = TUAcquireRewardPopView.this;
                    tUAcquireRewardPopView.removeCallbacks(tUAcquireRewardPopView.no);
                    TUAcquireRewardPopView.o00(TUAcquireRewardPopView.this);
                    View viewOo = TUAcquireRewardPopView.oo(TUAcquireRewardPopView.this);
                    View childAt = TUAcquireRewardPopView.this.getChildAt(0);
                    if (childAt != null) {
                        TUAcquireRewardPopView.o(TUAcquireRewardPopView.this, childAt, viewOo);
                    }
                    if (TUAcquireRewardPopView.this.m.mnm != null) {
                        TUAcquireRewardPopView.this.m.mnm.o(TUAcquireRewardPopView.this.m.oo);
                    }
                    TUAcquireRewardPopView tUAcquireRewardPopView2 = TUAcquireRewardPopView.this;
                    tUAcquireRewardPopView2.postDelayed(tUAcquireRewardPopView2.nm, 2000L);
                }
                return false;
            }
        };
        this.o00 = new View.OnClickListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (TUAcquireRewardPopView.this.m.mnm != null) {
                    o oVar = TUAcquireRewardPopView.this.m.mnm;
                    float unused = TUAcquireRewardPopView.this.o0;
                    float unused2 = TUAcquireRewardPopView.this.oo;
                    oVar.m();
                }
            }
        };
        this.o0o = new View.OnClickListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (TUAcquireRewardPopView.this.m.mnm != null) {
                    TUAcquireRewardPopView.this.m.mnm.o();
                }
                TUAcquireRewardPopView.mo(TUAcquireRewardPopView.this);
                TUAcquireRewardPopView.this.setVisibility(8);
                TUAcquireRewardPopView.this.removeAllViews();
            }
        };
    }

    public static /* synthetic */ int mm(TUAcquireRewardPopView tUAcquireRewardPopView) {
        int i = tUAcquireRewardPopView.m0;
        tUAcquireRewardPopView.m0 = i - 1;
        return i;
    }

    public static /* synthetic */ boolean mo(TUAcquireRewardPopView tUAcquireRewardPopView) {
        tUAcquireRewardPopView.mo = false;
        return false;
    }

    public static /* synthetic */ boolean o00(TUAcquireRewardPopView tUAcquireRewardPopView) {
        tUAcquireRewardPopView.mm = true;
        return true;
    }

    public static /* synthetic */ View om(TUAcquireRewardPopView tUAcquireRewardPopView) {
        LinearLayout linearLayout = new LinearLayout(tUAcquireRewardPopView.getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TUGradientAndShadowTextView.o oVar = new TUGradientAndShadowTextView.o();
        n nVar = tUAcquireRewardPopView.m;
        oVar.o = nVar.mon;
        oVar.m = nVar.mm0;
        oVar.n = nVar.mmo;
        TUGradientAndShadowTextView tUGradientAndShadowTextView = new TUGradientAndShadowTextView(tUAcquireRewardPopView.getContext(), oVar);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, oom.m(tUAcquireRewardPopView.getContext(), 12.0f));
        layoutParams2.gravity = 1;
        tUGradientAndShadowTextView.setGravity(17);
        tUGradientAndShadowTextView.setLayoutParams(layoutParams2);
        tUGradientAndShadowTextView.setText(String.format(" %s ", tUAcquireRewardPopView.m.n0));
        linearLayout.addView(tUGradientAndShadowTextView);
        GradientDrawable gradientDrawableO = o(new int[]{11573888, -5203328, -5203328, 11573888}, GradientDrawable.Orientation.LEFT_RIGHT);
        TextView textView = new TextView(tUAcquireRewardPopView.getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        textView.setLayoutParams(layoutParams3);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setTextColor(tUAcquireRewardPopView.m.onm);
        textView.setText(String.format(tUAcquireRewardPopView.m.no, ""));
        int iM = oom.m(tUAcquireRewardPopView.getContext(), 6.0f);
        int iM2 = oom.m(tUAcquireRewardPopView.getContext(), 32.0f);
        textView.setPadding(iM2, iM, iM2, iM);
        textView.setBackgroundDrawable(gradientDrawableO);
        linearLayout.addView(textView);
        return linearLayout;
    }

    public static /* synthetic */ View oo(TUAcquireRewardPopView tUAcquireRewardPopView) {
        LinearLayout linearLayout = new LinearLayout(tUAcquireRewardPopView.getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TUGradientAndShadowTextView.o oVar = new TUGradientAndShadowTextView.o();
        n nVar = tUAcquireRewardPopView.m;
        oVar.o = nVar.m00;
        oVar.m = nVar.m0o;
        oVar.n = nVar.m0m;
        TUGradientAndShadowTextView tUGradientAndShadowTextView = new TUGradientAndShadowTextView(tUAcquireRewardPopView.getContext(), oVar);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, oom.m(tUAcquireRewardPopView.getContext(), 12.0f));
        layoutParams2.gravity = 1;
        tUGradientAndShadowTextView.setLayoutParams(layoutParams2);
        n nVar2 = tUAcquireRewardPopView.m;
        int i = nVar2.n;
        String str = i == 1 ? nVar2.mm : i == 2 ? nVar2.o00 : "";
        tUGradientAndShadowTextView.setGravity(17);
        tUGradientAndShadowTextView.setText(String.format(" %s ", str));
        linearLayout.addView(tUGradientAndShadowTextView);
        GradientDrawable gradientDrawableO = o(new int[]{16626264, -1860022, -1860022, 15968336}, GradientDrawable.Orientation.LEFT_RIGHT);
        TextView textView = new TextView(tUAcquireRewardPopView.getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        textView.setLayoutParams(layoutParams3);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setTextColor(tUAcquireRewardPopView.m.ono);
        n nVar3 = tUAcquireRewardPopView.m;
        textView.setText(String.format(nVar3.mn, Integer.valueOf(nVar3.oo)));
        int iM = oom.m(tUAcquireRewardPopView.getContext(), 6.0f);
        int iM2 = oom.m(tUAcquireRewardPopView.getContext(), 32.0f);
        textView.setPadding(iM2, iM, iM2, iM);
        textView.setBackgroundDrawable(gradientDrawableO);
        linearLayout.addView(textView);
        return linearLayout;
    }

    public void init(n nVar) {
        View viewO;
        if (nVar == null) {
            return;
        }
        this.m = nVar;
        if (nVar.n == 1) {
            ArrayList<String> arrayList = new ArrayList<>();
            n nVar2 = this.m;
            if (nVar2 != null) {
                List<String> list = nVar2.o0o;
                if (list != null) {
                    arrayList.addAll(list);
                }
                if (this.m.o0m != null) {
                    int iNextInt = new Random().nextInt(this.m.o0m.size());
                    if (iNextInt > this.m.o0m.size() - 1) {
                        iNextInt = 0;
                    }
                    arrayList.add(this.m.o0m.get(iNextInt));
                }
            }
            viewO = o(arrayList);
            if (this.m.om) {
                setOnClickListener(this.o00);
            }
        } else {
            viewO = null;
        }
        if (this.m.n == 2) {
            int iM = oom.m(getContext(), 290.0f);
            LinearLayout linearLayout = new LinearLayout(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM, -2);
            layoutParams.addRule(13);
            linearLayout.setLayoutParams(layoutParams);
            linearLayout.setOrientation(1);
            TUGradientAndShadowTextView.o oVar = new TUGradientAndShadowTextView.o();
            n nVar3 = this.m;
            oVar.o = nVar3.m00;
            oVar.m = nVar3.m0o;
            oVar.n = nVar3.m0m;
            oVar.o0 = 30;
            TUGradientAndShadowTextView tUGradientAndShadowTextView = new TUGradientAndShadowTextView(getContext(), oVar);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins(0, 0, 0, oom.m(getContext(), 12.0f));
            layoutParams2.gravity = 1;
            tUGradientAndShadowTextView.setLayoutParams(layoutParams2);
            tUGradientAndShadowTextView.setText(String.format(" %s ", this.m.nm));
            tUGradientAndShadowTextView.setGravity(17);
            linearLayout.addView(tUGradientAndShadowTextView);
            GradientDrawable gradientDrawableO = o(new int[]{16626264, -1860022, -1860022, 15968336}, GradientDrawable.Orientation.LEFT_RIGHT);
            this.mn = new TextView(getContext());
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 1;
            layoutParams3.setMargins(0, 0, 0, oom.m(getContext(), 25.0f));
            this.mn.setLayoutParams(layoutParams3);
            this.mn.setTextSize(12.0f);
            this.mn.setGravity(17);
            this.mn.setTextColor(this.m.ono);
            TextView textView = this.mn;
            n nVar4 = this.m;
            textView.setText(String.format(nVar4.nn, Integer.valueOf(nVar4.oo)));
            int iM2 = oom.m(getContext(), 6.0f);
            int iM3 = oom.m(getContext(), 32.0f);
            this.mn.setPadding(iM3, iM2, iM3, iM2);
            this.mn.setBackgroundDrawable(gradientDrawableO);
            linearLayout.addView(this.mn);
            View imageView = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.gravity = 1;
            imageView.setLayoutParams(layoutParams4);
            imageView.setBackgroundResource(getResources().getIdentifier("thinkup_slide_rightarrow", mn.n, com.thinkup.expressad.foundation.m.m.n().m()));
            linearLayout.addView(imageView);
            View imageView2 = new ImageView(getContext());
            imageView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            imageView2.setBackgroundResource(getResources().getIdentifier("thinkup_slide_hand", mn.n, com.thinkup.expressad.foundation.m.m.n().m()));
            linearLayout.addView(imageView2);
            imageView2.addOnAttachStateChangeListener(new AnonymousClass1());
            linearLayout.addOnAttachStateChangeListener(new AnonymousClass3());
            viewO = linearLayout;
        }
        if (viewO != null) {
            setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            setBackgroundColor(this.m.onn);
            addView(viewO);
            int i = this.m.o0;
            if (i > 0) {
                this.m0 = i;
                post(this.no);
                this.mo = true;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.no);
    }

    public void onPause() {
        if (!this.mo || this.m0 <= 0) {
            return;
        }
        removeCallbacks(this.no);
    }

    public void onResume() {
        if (!this.mo || this.m0 <= 0) {
            return;
        }
        post(this.no);
    }

    public void onStop() {
        if (!this.mo || this.m0 <= 0) {
            return;
        }
        removeCallbacks(this.no);
    }

    public void onTimeLessThanReduce(int i) {
        n nVar = this.m;
        nVar.oo = i;
        TextView textView = this.mn;
        if (textView != null) {
            textView.setText(String.format(nVar.mo, Integer.valueOf(i)));
        }
    }

    private View m() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TUGradientAndShadowTextView.o oVar = new TUGradientAndShadowTextView.o();
        n nVar = this.m;
        oVar.o = nVar.mon;
        oVar.m = nVar.mm0;
        oVar.n = nVar.mmo;
        TUGradientAndShadowTextView tUGradientAndShadowTextView = new TUGradientAndShadowTextView(getContext(), oVar);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, oom.m(getContext(), 12.0f));
        layoutParams2.gravity = 1;
        tUGradientAndShadowTextView.setGravity(17);
        tUGradientAndShadowTextView.setLayoutParams(layoutParams2);
        tUGradientAndShadowTextView.setText(String.format(" %s ", this.m.n0));
        linearLayout.addView(tUGradientAndShadowTextView);
        GradientDrawable gradientDrawableO = o(new int[]{11573888, -5203328, -5203328, 11573888}, GradientDrawable.Orientation.LEFT_RIGHT);
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        textView.setLayoutParams(layoutParams3);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setTextColor(this.m.onm);
        textView.setText(String.format(this.m.no, ""));
        int iM = oom.m(getContext(), 6.0f);
        int iM2 = oom.m(getContext(), 32.0f);
        textView.setPadding(iM2, iM, iM2, iM);
        textView.setBackgroundDrawable(gradientDrawableO);
        linearLayout.addView(textView);
        return linearLayout;
    }

    private View n() {
        int iM = oom.m(getContext(), 290.0f);
        LinearLayout linearLayout = new LinearLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TUGradientAndShadowTextView.o oVar = new TUGradientAndShadowTextView.o();
        n nVar = this.m;
        oVar.o = nVar.m00;
        oVar.m = nVar.m0o;
        oVar.n = nVar.m0m;
        oVar.o0 = 30;
        TUGradientAndShadowTextView tUGradientAndShadowTextView = new TUGradientAndShadowTextView(getContext(), oVar);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, oom.m(getContext(), 12.0f));
        layoutParams2.gravity = 1;
        tUGradientAndShadowTextView.setLayoutParams(layoutParams2);
        tUGradientAndShadowTextView.setText(String.format(" %s ", this.m.nm));
        tUGradientAndShadowTextView.setGravity(17);
        linearLayout.addView(tUGradientAndShadowTextView);
        GradientDrawable gradientDrawableO = o(new int[]{16626264, -1860022, -1860022, 15968336}, GradientDrawable.Orientation.LEFT_RIGHT);
        this.mn = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        layoutParams3.setMargins(0, 0, 0, oom.m(getContext(), 25.0f));
        this.mn.setLayoutParams(layoutParams3);
        this.mn.setTextSize(12.0f);
        this.mn.setGravity(17);
        this.mn.setTextColor(this.m.ono);
        TextView textView = this.mn;
        n nVar2 = this.m;
        textView.setText(String.format(nVar2.nn, Integer.valueOf(nVar2.oo)));
        int iM2 = oom.m(getContext(), 6.0f);
        int iM3 = oom.m(getContext(), 32.0f);
        this.mn.setPadding(iM3, iM2, iM3, iM2);
        this.mn.setBackgroundDrawable(gradientDrawableO);
        linearLayout.addView(this.mn);
        View imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 1;
        imageView.setLayoutParams(layoutParams4);
        imageView.setBackgroundResource(getResources().getIdentifier("thinkup_slide_rightarrow", mn.n, com.thinkup.expressad.foundation.m.m.n().m()));
        linearLayout.addView(imageView);
        View imageView2 = new ImageView(getContext());
        imageView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        imageView2.setBackgroundResource(getResources().getIdentifier("thinkup_slide_hand", mn.n, com.thinkup.expressad.foundation.m.m.n().m()));
        linearLayout.addView(imageView2);
        imageView2.addOnAttachStateChangeListener(new AnonymousClass1());
        linearLayout.addOnAttachStateChangeListener(new AnonymousClass3());
        return linearLayout;
    }

    private View o(ArrayList<String> arrayList) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(oom.m(getContext(), 290.0f), -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.setClickable(true);
        n nVar = this.m;
        int i = nVar.o0n;
        int i2 = nVar.oo0;
        int i3 = nVar.ooo;
        int i4 = nVar.oom;
        int[] iArr = {i, i2};
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        GradientDrawable gradientDrawableO = o(iArr, orientation);
        gradientDrawableO.setCornerRadius(oom.m(getContext(), 12.0f));
        GradientDrawable gradientDrawableO2 = o(new int[]{i3, i4}, orientation);
        gradientDrawableO2.setCornerRadius(oom.m(getContext(), 12.0f));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawableO, gradientDrawableO2});
        layerDrawable.setLayerInset(1, 5, 5, 5, 5);
        linearLayout.setBackgroundDrawable(layerDrawable);
        ImageView imageView = new ImageView(getContext());
        int iM = oom.m(getContext(), 20.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iM, iM);
        layoutParams2.gravity = GravityCompat.END;
        layoutParams2.setMargins(0, 13, 13, 0);
        imageView.setLayoutParams(layoutParams2);
        imageView.setImageResource(getResources().getIdentifier("thinkup_reward_popview_close", mn.n, com.thinkup.expressad.foundation.m.m.n().m()));
        imageView.setOnClickListener(this.o0o);
        linearLayout.addView(imageView);
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        int iM2 = oom.m(getContext(), 18.0f);
        layoutParams3.setMargins(iM2, 5, iM2, oom.m(getContext(), 12.0f));
        textView.setLayoutParams(layoutParams3);
        textView.setText(this.m.m0);
        textView.setTextColor(this.m.omo);
        textView.setTextSize(18.0f);
        textView.setGravity(17);
        linearLayout.addView(textView);
        if (arrayList.size() > 1) {
            int iM3 = oom.m(getContext(), 8.0f);
            int iM4 = oom.m(getContext(), 24.0f);
            int iM5 = oom.m(getContext(), 30.0f);
            int iM6 = oom.m(getContext(), 12.0f);
            int iM7 = oom.m(getContext(), 40.0f);
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                boolean zContains = this.m.o0o.contains(arrayList.get(i5));
                TextView textView2 = new TextView(getContext());
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams4.gravity = 1;
                layoutParams4.setMargins(iM5, iM6, iM5, 0);
                textView2.setPadding(iM4, iM3, iM4, iM3);
                textView2.setLayoutParams(layoutParams4);
                textView2.setText(arrayList.get(i5));
                textView2.setSingleLine(true);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setTag(arrayList.get(i5));
                textView2.setTextSize(17.0f);
                textView2.setGravity(17);
                n nVar2 = this.m;
                textView2.setTextColor(zContains ? nVar2.omn : nVar2.on0);
                n nVar3 = this.m;
                int i6 = zContains ? nVar3.oon : nVar3.om0;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(i6);
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(iM7);
                textView2.setBackgroundDrawable(gradientDrawable);
                textView2.setOnClickListener(this.n0);
                linearLayout.addView(textView2);
            }
        }
        this.mn = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        int iM8 = oom.m(getContext(), 16.0f);
        int iM9 = oom.m(getContext(), 18.0f);
        layoutParams5.setMargins(iM9, iM8, iM9, iM8);
        layoutParams5.gravity = 1;
        this.mn.setLayoutParams(layoutParams5);
        TextView textView3 = this.mn;
        n nVar4 = this.m;
        textView3.setText(String.format(nVar4.mo, Integer.valueOf(nVar4.oo)));
        this.mn.setTextColor(this.m.omm);
        this.mn.setGravity(17);
        this.mn.setTextSize(12.0f);
        linearLayout.addView(this.mn);
        return linearLayout;
    }

    private ArrayList<String> o0() {
        ArrayList<String> arrayList = new ArrayList<>();
        n nVar = this.m;
        if (nVar != null) {
            List<String> list = nVar.o0o;
            if (list != null) {
                arrayList.addAll(list);
            }
            if (this.m.o0m != null) {
                int iNextInt = new Random().nextInt(this.m.o0m.size());
                if (iNextInt > this.m.o0m.size() - 1) {
                    iNextInt = 0;
                }
                arrayList.add(this.m.o0m.get(iNextInt));
            }
        }
        return arrayList;
    }

    public TUAcquireRewardPopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = "TUAcquireRewardPopView";
        this.o0 = 0.0f;
        this.oo = 0.0f;
        this.om = 0.0f;
        this.on = 0.0f;
        this.n0 = new View.OnClickListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TUAcquireRewardPopView tUAcquireRewardPopView = TUAcquireRewardPopView.this;
                tUAcquireRewardPopView.removeCallbacks(tUAcquireRewardPopView.no);
                String str = (String) view.getTag();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean zContains = TUAcquireRewardPopView.this.m.o0o.contains(str);
                TUAcquireRewardPopView tUAcquireRewardPopView2 = TUAcquireRewardPopView.this;
                View viewOo = zContains ? TUAcquireRewardPopView.oo(tUAcquireRewardPopView2) : TUAcquireRewardPopView.om(tUAcquireRewardPopView2);
                View childAt = TUAcquireRewardPopView.this.getChildAt(0);
                if (childAt != null) {
                    TUAcquireRewardPopView.o(TUAcquireRewardPopView.this, childAt, viewOo);
                }
                if (TUAcquireRewardPopView.this.m.mnm != null) {
                    if (zContains) {
                        TUAcquireRewardPopView.this.m.mnm.o(TUAcquireRewardPopView.this.m.oo);
                    } else {
                        TUAcquireRewardPopView.this.m.mnm.o();
                    }
                }
                TUAcquireRewardPopView tUAcquireRewardPopView3 = TUAcquireRewardPopView.this;
                tUAcquireRewardPopView3.postDelayed(tUAcquireRewardPopView3.nm, 2000L);
            }
        };
        this.no = new Runnable() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.7
            @Override // java.lang.Runnable
            public final void run() {
                if (TUAcquireRewardPopView.this.m0 > 0) {
                    TUAcquireRewardPopView.mm(TUAcquireRewardPopView.this);
                    TUAcquireRewardPopView tUAcquireRewardPopView = TUAcquireRewardPopView.this;
                    tUAcquireRewardPopView.postDelayed(tUAcquireRewardPopView.no, 1000L);
                } else {
                    if (TUAcquireRewardPopView.this.m.mnm != null) {
                        TUAcquireRewardPopView.this.m.mnm.o();
                    }
                    TUAcquireRewardPopView.mo(TUAcquireRewardPopView.this);
                    TUAcquireRewardPopView.this.setVisibility(8);
                    TUAcquireRewardPopView.this.removeAllViews();
                }
            }
        };
        this.nm = new Runnable() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.8
            @Override // java.lang.Runnable
            public final void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.8.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        TUAcquireRewardPopView.mo(TUAcquireRewardPopView.this);
                        TUAcquireRewardPopView.this.setVisibility(8);
                        TUAcquireRewardPopView.this.removeAllViews();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }
                });
                TUAcquireRewardPopView.this.startAnimation(alphaAnimation);
            }
        };
        this.nn = new View.OnTouchListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.9
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    TUAcquireRewardPopView.this.o0 = motionEvent.getX();
                    TUAcquireRewardPopView.this.oo = motionEvent.getY();
                } else if (action != 1) {
                    if (action == 2) {
                        TUAcquireRewardPopView.this.om = motionEvent.getX();
                        TUAcquireRewardPopView.this.on = motionEvent.getY();
                    }
                } else if (TUAcquireRewardPopView.this.om <= TUAcquireRewardPopView.this.o0) {
                    o oVar = TUAcquireRewardPopView.this.m.mnm;
                    float unused = TUAcquireRewardPopView.this.o0;
                    float unused2 = TUAcquireRewardPopView.this.oo;
                    oVar.m();
                } else if (Math.abs(TUAcquireRewardPopView.this.om - TUAcquireRewardPopView.this.o0) <= 50.0f || Math.abs(TUAcquireRewardPopView.this.on - TUAcquireRewardPopView.this.oo) >= 100.0f) {
                    o oVar2 = TUAcquireRewardPopView.this.m.mnm;
                    float unused3 = TUAcquireRewardPopView.this.o0;
                    float unused4 = TUAcquireRewardPopView.this.oo;
                    oVar2.m();
                } else {
                    if (TUAcquireRewardPopView.this.mm) {
                        return false;
                    }
                    TUAcquireRewardPopView tUAcquireRewardPopView = TUAcquireRewardPopView.this;
                    tUAcquireRewardPopView.removeCallbacks(tUAcquireRewardPopView.no);
                    TUAcquireRewardPopView.o00(TUAcquireRewardPopView.this);
                    View viewOo = TUAcquireRewardPopView.oo(TUAcquireRewardPopView.this);
                    View childAt = TUAcquireRewardPopView.this.getChildAt(0);
                    if (childAt != null) {
                        TUAcquireRewardPopView.o(TUAcquireRewardPopView.this, childAt, viewOo);
                    }
                    if (TUAcquireRewardPopView.this.m.mnm != null) {
                        TUAcquireRewardPopView.this.m.mnm.o(TUAcquireRewardPopView.this.m.oo);
                    }
                    TUAcquireRewardPopView tUAcquireRewardPopView2 = TUAcquireRewardPopView.this;
                    tUAcquireRewardPopView2.postDelayed(tUAcquireRewardPopView2.nm, 2000L);
                }
                return false;
            }
        };
        this.o00 = new View.OnClickListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (TUAcquireRewardPopView.this.m.mnm != null) {
                    o oVar = TUAcquireRewardPopView.this.m.mnm;
                    float unused = TUAcquireRewardPopView.this.o0;
                    float unused2 = TUAcquireRewardPopView.this.oo;
                    oVar.m();
                }
            }
        };
        this.o0o = new View.OnClickListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (TUAcquireRewardPopView.this.m.mnm != null) {
                    TUAcquireRewardPopView.this.m.mnm.o();
                }
                TUAcquireRewardPopView.mo(TUAcquireRewardPopView.this);
                TUAcquireRewardPopView.this.setVisibility(8);
                TUAcquireRewardPopView.this.removeAllViews();
            }
        };
    }

    public TUAcquireRewardPopView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = "TUAcquireRewardPopView";
        this.o0 = 0.0f;
        this.oo = 0.0f;
        this.om = 0.0f;
        this.on = 0.0f;
        this.n0 = new View.OnClickListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TUAcquireRewardPopView tUAcquireRewardPopView = TUAcquireRewardPopView.this;
                tUAcquireRewardPopView.removeCallbacks(tUAcquireRewardPopView.no);
                String str = (String) view.getTag();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean zContains = TUAcquireRewardPopView.this.m.o0o.contains(str);
                TUAcquireRewardPopView tUAcquireRewardPopView2 = TUAcquireRewardPopView.this;
                View viewOo = zContains ? TUAcquireRewardPopView.oo(tUAcquireRewardPopView2) : TUAcquireRewardPopView.om(tUAcquireRewardPopView2);
                View childAt = TUAcquireRewardPopView.this.getChildAt(0);
                if (childAt != null) {
                    TUAcquireRewardPopView.o(TUAcquireRewardPopView.this, childAt, viewOo);
                }
                if (TUAcquireRewardPopView.this.m.mnm != null) {
                    if (zContains) {
                        TUAcquireRewardPopView.this.m.mnm.o(TUAcquireRewardPopView.this.m.oo);
                    } else {
                        TUAcquireRewardPopView.this.m.mnm.o();
                    }
                }
                TUAcquireRewardPopView tUAcquireRewardPopView3 = TUAcquireRewardPopView.this;
                tUAcquireRewardPopView3.postDelayed(tUAcquireRewardPopView3.nm, 2000L);
            }
        };
        this.no = new Runnable() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.7
            @Override // java.lang.Runnable
            public final void run() {
                if (TUAcquireRewardPopView.this.m0 > 0) {
                    TUAcquireRewardPopView.mm(TUAcquireRewardPopView.this);
                    TUAcquireRewardPopView tUAcquireRewardPopView = TUAcquireRewardPopView.this;
                    tUAcquireRewardPopView.postDelayed(tUAcquireRewardPopView.no, 1000L);
                } else {
                    if (TUAcquireRewardPopView.this.m.mnm != null) {
                        TUAcquireRewardPopView.this.m.mnm.o();
                    }
                    TUAcquireRewardPopView.mo(TUAcquireRewardPopView.this);
                    TUAcquireRewardPopView.this.setVisibility(8);
                    TUAcquireRewardPopView.this.removeAllViews();
                }
            }
        };
        this.nm = new Runnable() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.8
            @Override // java.lang.Runnable
            public final void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.8.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        TUAcquireRewardPopView.mo(TUAcquireRewardPopView.this);
                        TUAcquireRewardPopView.this.setVisibility(8);
                        TUAcquireRewardPopView.this.removeAllViews();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }
                });
                TUAcquireRewardPopView.this.startAnimation(alphaAnimation);
            }
        };
        this.nn = new View.OnTouchListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.9
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    TUAcquireRewardPopView.this.o0 = motionEvent.getX();
                    TUAcquireRewardPopView.this.oo = motionEvent.getY();
                } else if (action != 1) {
                    if (action == 2) {
                        TUAcquireRewardPopView.this.om = motionEvent.getX();
                        TUAcquireRewardPopView.this.on = motionEvent.getY();
                    }
                } else if (TUAcquireRewardPopView.this.om <= TUAcquireRewardPopView.this.o0) {
                    o oVar = TUAcquireRewardPopView.this.m.mnm;
                    float unused = TUAcquireRewardPopView.this.o0;
                    float unused2 = TUAcquireRewardPopView.this.oo;
                    oVar.m();
                } else if (Math.abs(TUAcquireRewardPopView.this.om - TUAcquireRewardPopView.this.o0) <= 50.0f || Math.abs(TUAcquireRewardPopView.this.on - TUAcquireRewardPopView.this.oo) >= 100.0f) {
                    o oVar2 = TUAcquireRewardPopView.this.m.mnm;
                    float unused3 = TUAcquireRewardPopView.this.o0;
                    float unused4 = TUAcquireRewardPopView.this.oo;
                    oVar2.m();
                } else {
                    if (TUAcquireRewardPopView.this.mm) {
                        return false;
                    }
                    TUAcquireRewardPopView tUAcquireRewardPopView = TUAcquireRewardPopView.this;
                    tUAcquireRewardPopView.removeCallbacks(tUAcquireRewardPopView.no);
                    TUAcquireRewardPopView.o00(TUAcquireRewardPopView.this);
                    View viewOo = TUAcquireRewardPopView.oo(TUAcquireRewardPopView.this);
                    View childAt = TUAcquireRewardPopView.this.getChildAt(0);
                    if (childAt != null) {
                        TUAcquireRewardPopView.o(TUAcquireRewardPopView.this, childAt, viewOo);
                    }
                    if (TUAcquireRewardPopView.this.m.mnm != null) {
                        TUAcquireRewardPopView.this.m.mnm.o(TUAcquireRewardPopView.this.m.oo);
                    }
                    TUAcquireRewardPopView tUAcquireRewardPopView2 = TUAcquireRewardPopView.this;
                    tUAcquireRewardPopView2.postDelayed(tUAcquireRewardPopView2.nm, 2000L);
                }
                return false;
            }
        };
        this.o00 = new View.OnClickListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (TUAcquireRewardPopView.this.m.mnm != null) {
                    o oVar = TUAcquireRewardPopView.this.m.mnm;
                    float unused = TUAcquireRewardPopView.this.o0;
                    float unused2 = TUAcquireRewardPopView.this.oo;
                    oVar.m();
                }
            }
        };
        this.o0o = new View.OnClickListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (TUAcquireRewardPopView.this.m.mnm != null) {
                    TUAcquireRewardPopView.this.m.mnm.o();
                }
                TUAcquireRewardPopView.mo(TUAcquireRewardPopView.this);
                TUAcquireRewardPopView.this.setVisibility(8);
                TUAcquireRewardPopView.this.removeAllViews();
            }
        };
    }

    @RequiresApi(api = 21)
    public TUAcquireRewardPopView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.o = "TUAcquireRewardPopView";
        this.o0 = 0.0f;
        this.oo = 0.0f;
        this.om = 0.0f;
        this.on = 0.0f;
        this.n0 = new View.OnClickListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TUAcquireRewardPopView tUAcquireRewardPopView = TUAcquireRewardPopView.this;
                tUAcquireRewardPopView.removeCallbacks(tUAcquireRewardPopView.no);
                String str = (String) view.getTag();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean zContains = TUAcquireRewardPopView.this.m.o0o.contains(str);
                TUAcquireRewardPopView tUAcquireRewardPopView2 = TUAcquireRewardPopView.this;
                View viewOo = zContains ? TUAcquireRewardPopView.oo(tUAcquireRewardPopView2) : TUAcquireRewardPopView.om(tUAcquireRewardPopView2);
                View childAt = TUAcquireRewardPopView.this.getChildAt(0);
                if (childAt != null) {
                    TUAcquireRewardPopView.o(TUAcquireRewardPopView.this, childAt, viewOo);
                }
                if (TUAcquireRewardPopView.this.m.mnm != null) {
                    if (zContains) {
                        TUAcquireRewardPopView.this.m.mnm.o(TUAcquireRewardPopView.this.m.oo);
                    } else {
                        TUAcquireRewardPopView.this.m.mnm.o();
                    }
                }
                TUAcquireRewardPopView tUAcquireRewardPopView3 = TUAcquireRewardPopView.this;
                tUAcquireRewardPopView3.postDelayed(tUAcquireRewardPopView3.nm, 2000L);
            }
        };
        this.no = new Runnable() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.7
            @Override // java.lang.Runnable
            public final void run() {
                if (TUAcquireRewardPopView.this.m0 > 0) {
                    TUAcquireRewardPopView.mm(TUAcquireRewardPopView.this);
                    TUAcquireRewardPopView tUAcquireRewardPopView = TUAcquireRewardPopView.this;
                    tUAcquireRewardPopView.postDelayed(tUAcquireRewardPopView.no, 1000L);
                } else {
                    if (TUAcquireRewardPopView.this.m.mnm != null) {
                        TUAcquireRewardPopView.this.m.mnm.o();
                    }
                    TUAcquireRewardPopView.mo(TUAcquireRewardPopView.this);
                    TUAcquireRewardPopView.this.setVisibility(8);
                    TUAcquireRewardPopView.this.removeAllViews();
                }
            }
        };
        this.nm = new Runnable() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.8
            @Override // java.lang.Runnable
            public final void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.8.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        TUAcquireRewardPopView.mo(TUAcquireRewardPopView.this);
                        TUAcquireRewardPopView.this.setVisibility(8);
                        TUAcquireRewardPopView.this.removeAllViews();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }
                });
                TUAcquireRewardPopView.this.startAnimation(alphaAnimation);
            }
        };
        this.nn = new View.OnTouchListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.9
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    TUAcquireRewardPopView.this.o0 = motionEvent.getX();
                    TUAcquireRewardPopView.this.oo = motionEvent.getY();
                } else if (action != 1) {
                    if (action == 2) {
                        TUAcquireRewardPopView.this.om = motionEvent.getX();
                        TUAcquireRewardPopView.this.on = motionEvent.getY();
                    }
                } else if (TUAcquireRewardPopView.this.om <= TUAcquireRewardPopView.this.o0) {
                    o oVar = TUAcquireRewardPopView.this.m.mnm;
                    float unused = TUAcquireRewardPopView.this.o0;
                    float unused2 = TUAcquireRewardPopView.this.oo;
                    oVar.m();
                } else if (Math.abs(TUAcquireRewardPopView.this.om - TUAcquireRewardPopView.this.o0) <= 50.0f || Math.abs(TUAcquireRewardPopView.this.on - TUAcquireRewardPopView.this.oo) >= 100.0f) {
                    o oVar2 = TUAcquireRewardPopView.this.m.mnm;
                    float unused3 = TUAcquireRewardPopView.this.o0;
                    float unused4 = TUAcquireRewardPopView.this.oo;
                    oVar2.m();
                } else {
                    if (TUAcquireRewardPopView.this.mm) {
                        return false;
                    }
                    TUAcquireRewardPopView tUAcquireRewardPopView = TUAcquireRewardPopView.this;
                    tUAcquireRewardPopView.removeCallbacks(tUAcquireRewardPopView.no);
                    TUAcquireRewardPopView.o00(TUAcquireRewardPopView.this);
                    View viewOo = TUAcquireRewardPopView.oo(TUAcquireRewardPopView.this);
                    View childAt = TUAcquireRewardPopView.this.getChildAt(0);
                    if (childAt != null) {
                        TUAcquireRewardPopView.o(TUAcquireRewardPopView.this, childAt, viewOo);
                    }
                    if (TUAcquireRewardPopView.this.m.mnm != null) {
                        TUAcquireRewardPopView.this.m.mnm.o(TUAcquireRewardPopView.this.m.oo);
                    }
                    TUAcquireRewardPopView tUAcquireRewardPopView2 = TUAcquireRewardPopView.this;
                    tUAcquireRewardPopView2.postDelayed(tUAcquireRewardPopView2.nm, 2000L);
                }
                return false;
            }
        };
        this.o00 = new View.OnClickListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (TUAcquireRewardPopView.this.m.mnm != null) {
                    o oVar = TUAcquireRewardPopView.this.m.mnm;
                    float unused = TUAcquireRewardPopView.this.o0;
                    float unused2 = TUAcquireRewardPopView.this.oo;
                    oVar.m();
                }
            }
        };
        this.o0o = new View.OnClickListener() { // from class: com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (TUAcquireRewardPopView.this.m.mnm != null) {
                    TUAcquireRewardPopView.this.m.mnm.o();
                }
                TUAcquireRewardPopView.mo(TUAcquireRewardPopView.this);
                TUAcquireRewardPopView.this.setVisibility(8);
                TUAcquireRewardPopView.this.removeAllViews();
            }
        };
    }

    private View o() {
        String str;
        LinearLayout linearLayout = new LinearLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TUGradientAndShadowTextView.o oVar = new TUGradientAndShadowTextView.o();
        n nVar = this.m;
        oVar.o = nVar.m00;
        oVar.m = nVar.m0o;
        oVar.n = nVar.m0m;
        TUGradientAndShadowTextView tUGradientAndShadowTextView = new TUGradientAndShadowTextView(getContext(), oVar);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, oom.m(getContext(), 12.0f));
        layoutParams2.gravity = 1;
        tUGradientAndShadowTextView.setLayoutParams(layoutParams2);
        n nVar2 = this.m;
        int i = nVar2.n;
        if (i == 1) {
            str = nVar2.mm;
        } else if (i == 2) {
            str = nVar2.o00;
        } else {
            str = "";
        }
        tUGradientAndShadowTextView.setGravity(17);
        tUGradientAndShadowTextView.setText(String.format(" %s ", str));
        linearLayout.addView(tUGradientAndShadowTextView);
        GradientDrawable gradientDrawableO = o(new int[]{16626264, -1860022, -1860022, 15968336}, GradientDrawable.Orientation.LEFT_RIGHT);
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        textView.setLayoutParams(layoutParams3);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setTextColor(this.m.ono);
        n nVar3 = this.m;
        textView.setText(String.format(nVar3.mn, Integer.valueOf(nVar3.oo)));
        int iM = oom.m(getContext(), 6.0f);
        int iM2 = oom.m(getContext(), 32.0f);
        textView.setPadding(iM2, iM, iM2, iM);
        textView.setBackgroundDrawable(gradientDrawableO);
        linearLayout.addView(textView);
        return linearLayout;
    }

    private LayerDrawable o(int i, int i2, int i3, int i4) {
        int[] iArr = {i, i2};
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        GradientDrawable gradientDrawableO = o(iArr, orientation);
        gradientDrawableO.setCornerRadius(oom.m(getContext(), 12.0f));
        GradientDrawable gradientDrawableO2 = o(new int[]{i3, i4}, orientation);
        gradientDrawableO2.setCornerRadius(oom.m(getContext(), 12.0f));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawableO, gradientDrawableO2});
        layerDrawable.setLayerInset(1, 5, 5, 5, 5);
        return layerDrawable;
    }

    private static GradientDrawable o(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(i2);
        return gradientDrawable;
    }

    private static GradientDrawable o(int[] iArr, GradientDrawable.Orientation orientation) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(iArr);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(orientation);
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    private void o(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 0.8f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(1000L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(1000L);
        AnimationSet animationSet = new AnimationSet(true);
        this.n = animationSet;
        animationSet.addAnimation(translateAnimation);
        this.n.addAnimation(alphaAnimation);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(1000L);
        alphaAnimation2.setAnimationListener(new AnonymousClass4(view));
        this.n.setAnimationListener(new AnonymousClass5(view, alphaAnimation2));
        view.startAnimation(this.n);
    }

    private void o(View view, View view2) {
        removeView(view);
        addView(view2);
    }

    public static /* synthetic */ void o(TUAcquireRewardPopView tUAcquireRewardPopView, View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 0.8f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(1000L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(1000L);
        AnimationSet animationSet = new AnimationSet(true);
        tUAcquireRewardPopView.n = animationSet;
        animationSet.addAnimation(translateAnimation);
        tUAcquireRewardPopView.n.addAnimation(alphaAnimation);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(1000L);
        alphaAnimation2.setAnimationListener(tUAcquireRewardPopView.new AnonymousClass4(view));
        tUAcquireRewardPopView.n.setAnimationListener(tUAcquireRewardPopView.new AnonymousClass5(view, alphaAnimation2));
        view.startAnimation(tUAcquireRewardPopView.n);
    }

    public static /* synthetic */ void o(TUAcquireRewardPopView tUAcquireRewardPopView, View view, View view2) {
        tUAcquireRewardPopView.removeView(view);
        tUAcquireRewardPopView.addView(view2);
    }
}
