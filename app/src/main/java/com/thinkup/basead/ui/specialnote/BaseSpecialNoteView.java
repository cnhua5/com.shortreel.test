package com.thinkup.basead.ui.specialnote;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Html;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.thinkup.basead.m.mn;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.o.n;
import com.thinkup.core.common.ooo.o.om;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public abstract class BaseSpecialNoteView extends LinearLayout {
    public static final long SEPECIAL_NOTE_INTERVAL_TIME = 500;
    final long m;
    o m0;
    n mm;
    om.m mn;
    Runnable mo;
    final int n;
    TextView n0;
    String nm;
    private View nn;
    TextView no;
    final String o;
    long o0;
    private int o00;
    private boolean o0o;
    long om;
    long on;
    long oo;

    /* renamed from: com.thinkup.basead.ui.specialnote.BaseSpecialNoteView$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseSpecialNoteView.o(BaseSpecialNoteView.this);
        }
    }

    /* renamed from: com.thinkup.basead.ui.specialnote.BaseSpecialNoteView$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* renamed from: com.thinkup.basead.ui.specialnote.BaseSpecialNoteView$3 */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseSpecialNoteView.this.release();
        }
    }

    /* renamed from: com.thinkup.basead.ui.specialnote.BaseSpecialNoteView$4 */
    public class AnonymousClass4 extends com.thinkup.core.common.ooo.o.o {
        public AnonymousClass4() {
        }

        @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
        public final int getImpressionMinPercentageViewed() {
            return 50;
        }

        @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
        public final void recordImpression(View view) {
            BaseSpecialNoteView.this.oo();
        }
    }

    /* renamed from: com.thinkup.basead.ui.specialnote.BaseSpecialNoteView$5 */
    public class AnonymousClass5 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass5() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseSpecialNoteView.this.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.thinkup.basead.ui.specialnote.BaseSpecialNoteView$6 */
    public class AnonymousClass6 extends AnimatorListenerAdapter {
        final /* synthetic */ ValueAnimator o;

        public AnonymousClass6(ValueAnimator valueAnimator) {
            valueAnimator = valueAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            BaseSpecialNoteView.this.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            BaseSpecialNoteView.this.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            BaseSpecialNoteView.this.setVisibility(0);
        }
    }

    public interface o {
        void o(int i);
    }

    public BaseSpecialNoteView(Context context) {
        super(context);
        this.o = getClass().getSimpleName();
        this.m = 500L;
        this.n = 50;
        this.nm = "";
        this.o0o = false;
    }

    private void m0() {
        if (this.oo > 0) {
            if (getVisibility() == 0) {
                setVisibility(4);
                return;
            }
            return;
        }
        long j = this.on;
        if (j <= 0) {
            mo();
            return;
        }
        this.n0.setText(Html.fromHtml(String.format(this.nm, Integer.valueOf(((int) (j / 1000)) + 1))));
        if (getVisibility() != 0) {
            this.o0o = true;
            n();
        }
    }

    private boolean mm() {
        View view = this.nn;
        if (view != null && view.getParent() != null) {
            Object parent = this.nn.getParent();
            if (parent instanceof View) {
                return this.mn.o((View) parent, this.nn, 50, 0);
            }
        }
        return false;
    }

    private void mn() {
        this.oo = this.o0;
        this.on = this.om;
        setVisibility(4);
        this.o0o = false;
    }

    private void mo() {
        if (this.nn == null) {
            return;
        }
        int i = this.o00;
        o oVar = this.m0;
        if (oVar != null) {
            oVar.o(i);
        }
        release();
    }

    private void om() {
        View view = this.nn;
        if (view == null) {
            return;
        }
        this.mm.o(view, new AnonymousClass4());
    }

    private void on() {
        if (getWindowVisibility() == 0) {
            if (mm()) {
                long j = this.oo;
                if (j > 0) {
                    this.oo = j - 500;
                } else {
                    long j2 = this.on;
                    if (j2 > 0) {
                        this.on = j2 - 500;
                    }
                }
                m0();
                oo();
                return;
            }
        } else if (o0()) {
            mn();
        }
        View view = this.nn;
        if (view != null) {
            this.mm.o(view, new AnonymousClass4());
        }
    }

    public void oo() {
        if (this.m0 == null) {
            return;
        }
        postDelayed(this.mo, 500L);
    }

    public boolean hasBeenShow() {
        return this.o0o;
    }

    public void initSetting(View view, int i, o oVar, long j, long j2) {
        this.o00 = i;
        o();
        m();
        setVisibility(4);
        this.mm = mn.o().m();
        this.mn = mn.o().n();
        this.nn = view;
        this.m0 = oVar;
        this.o0 = j;
        this.om = j2;
        this.oo = j;
        this.on = j2;
        this.mo = new Runnable() { // from class: com.thinkup.basead.ui.specialnote.BaseSpecialNoteView.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseSpecialNoteView.o(BaseSpecialNoteView.this);
            }
        };
        setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.specialnote.BaseSpecialNoteView.2
            public AnonymousClass2() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
            }
        });
        TextView textView = this.no;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.specialnote.BaseSpecialNoteView.3
                public AnonymousClass3() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BaseSpecialNoteView.this.release();
                }
            });
        }
        TextView textView2 = this.n0;
        if (textView2 != null) {
            textView2.setText(Html.fromHtml(String.format(this.nm, Integer.valueOf(((int) (this.on / 1000)) + 1))));
        }
    }

    public abstract void m();

    public void n() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.2f, 1.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.thinkup.basead.ui.specialnote.BaseSpecialNoteView.5
            public AnonymousClass5() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseSpecialNoteView.this.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.thinkup.basead.ui.specialnote.BaseSpecialNoteView.6
            final /* synthetic */ ValueAnimator o;

            public AnonymousClass6(ValueAnimator valueAnimatorOfFloat2) {
                valueAnimator = valueAnimatorOfFloat2;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                BaseSpecialNoteView.this.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                BaseSpecialNoteView.this.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                BaseSpecialNoteView.this.setVisibility(0);
            }
        });
        valueAnimatorOfFloat2.start();
    }

    public void o() {
        this.nm = getContext().getString(o0o.o(o0n.m().on(), "myoffer_special_note_delay_click", "string"));
    }

    public abstract boolean o0();

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        resume();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pause();
    }

    public void pause() {
        setVisibility(4);
        Runnable runnable = this.mo;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        View view = this.nn;
        if (view != null) {
            this.mm.o(view);
        }
    }

    public void release() {
        if (this.m0 != null) {
            pause();
            this.m0 = null;
            this.nn = null;
        }
    }

    public void reset(int i, long j, long j2) {
        this.o00 = i;
        this.o0 = j;
        this.om = j2;
        mn();
    }

    public void resume() {
        if (mm()) {
            m0();
        }
        oo();
    }

    public static /* synthetic */ void o(BaseSpecialNoteView baseSpecialNoteView) {
        if (baseSpecialNoteView.getWindowVisibility() == 0) {
            if (baseSpecialNoteView.mm()) {
                long j = baseSpecialNoteView.oo;
                if (j > 0) {
                    baseSpecialNoteView.oo = j - 500;
                } else {
                    long j2 = baseSpecialNoteView.on;
                    if (j2 > 0) {
                        baseSpecialNoteView.on = j2 - 500;
                    }
                }
                baseSpecialNoteView.m0();
                baseSpecialNoteView.oo();
                return;
            }
        } else if (baseSpecialNoteView.o0()) {
            baseSpecialNoteView.mn();
        }
        View view = baseSpecialNoteView.nn;
        if (view != null) {
            baseSpecialNoteView.mm.o(view, baseSpecialNoteView.new AnonymousClass4());
        }
    }

    public BaseSpecialNoteView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = getClass().getSimpleName();
        this.m = 500L;
        this.n = 50;
        this.nm = "";
        this.o0o = false;
    }
}
