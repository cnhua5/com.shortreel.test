package com.thinkup.basead.ui.improveclick.incentivetask;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;

/* loaded from: classes7.dex */
public class QAIncentiveTaskView extends BaseIncentiveTaskView {
    private TextView m0;
    private ImageView mm;
    private View mo;
    long n;
    private TextView o0;
    private TextView om;
    private TextView on;
    private TextView oo;

    /* renamed from: com.thinkup.basead.ui.improveclick.incentivetask.QAIncentiveTaskView$1 */
    public class AnonymousClass1 implements m.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (QAIncentiveTaskView.this.mm != null) {
                QAIncentiveTaskView.this.mm.setImageBitmap(bitmap);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.improveclick.incentivetask.QAIncentiveTaskView$2 */
    public class AnonymousClass2 implements View.OnClickListener {

        /* renamed from: com.thinkup.basead.ui.improveclick.incentivetask.QAIncentiveTaskView$2$1 */
        public class AnonymousClass1 implements Animation.AnimationListener {
            public AnonymousClass1() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                QAIncentiveTaskView qAIncentiveTaskView = QAIncentiveTaskView.this;
                qAIncentiveTaskView.m.o(qAIncentiveTaskView.n);
                QAIncentiveTaskView.this.m.o();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }
        }

        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            QAIncentiveTaskView.this.m.o(1);
            if (QAIncentiveTaskView.this.mm != null) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.5f, 1.0f);
                alphaAnimation.setDuration(1000L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.QAIncentiveTaskView.2.1
                    public AnonymousClass1() {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        QAIncentiveTaskView qAIncentiveTaskView = QAIncentiveTaskView.this;
                        qAIncentiveTaskView.m.o(qAIncentiveTaskView.n);
                        QAIncentiveTaskView.this.m.o();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }
                });
                if (QAIncentiveTaskView.this.om != null) {
                    QAIncentiveTaskView.this.om.setVisibility(8);
                }
                if (QAIncentiveTaskView.this.on != null) {
                    QAIncentiveTaskView.this.on.setVisibility(8);
                }
                if (QAIncentiveTaskView.this.m0 != null) {
                    QAIncentiveTaskView.this.m0.setVisibility(8);
                }
                QAIncentiveTaskView.this.mm.setVisibility(0);
                QAIncentiveTaskView.this.mm.startAnimation(alphaAnimation);
                QAIncentiveTaskView.this.m();
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.improveclick.incentivetask.QAIncentiveTaskView$3 */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Toast.makeText(QAIncentiveTaskView.this.getContext().getApplicationContext(), o0o.o(QAIncentiveTaskView.this.getContext(), "myoffer_inctask_qa_toast_wrong", "string"), 1).show();
            BaseIncentiveTaskView.o oVar = QAIncentiveTaskView.this.m;
            if (oVar != null) {
                oVar.o(2);
                QAIncentiveTaskView.this.m.o();
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.improveclick.incentivetask.QAIncentiveTaskView$4 */
    public class AnonymousClass4 implements View.OnClickListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseIncentiveTaskView.o oVar = QAIncentiveTaskView.this.m;
            if (oVar != null) {
                oVar.o();
            }
        }
    }

    public QAIncentiveTaskView(Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView
    public void initSetting(ooo oooVar, oon oonVar, long j, BaseIncentiveTaskView.o oVar) {
        super.initSetting(oooVar, oonVar, j, oVar);
        long jOnmm = oonVar.onmm();
        long jNn = oonVar.nn();
        long jMin = (j > 0 ? Math.min(jNn, j) : jNn) - oonVar.onmo();
        if (jOnmm > jMin) {
            jOnmm = jMin;
        }
        if (jOnmm == 0) {
            BaseIncentiveTaskView.o oVar2 = this.m;
            if (oVar2 != null) {
                oVar2.o();
                return;
            }
            return;
        }
        this.n = (j < jNn ? jNn - j : 0L) + jOnmm;
        double d = jOnmm / 1000.0d;
        String str = String.format(getContext().getString(o0o.o(getContext(), "myoffer_inctask_qa_title", "string")), Integer.valueOf((int) Math.ceil(d)));
        String str2 = String.format(getContext().getString(o0o.o(getContext(), "myoffer_inctask_qa_subtitle", "string")), Integer.valueOf((int) Math.ceil(d)));
        TextView textView = this.o0;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.oo;
        if (textView2 != null) {
            textView2.setText(str2);
        }
        if (this.on != null) {
            String strOm0 = !TextUtils.isEmpty(oooVar.om0()) ? oooVar.om0() : !TextUtils.isEmpty(oooVar.omo()) ? oooVar.omo() : "";
            if (!TextUtils.isEmpty(strOm0)) {
                this.on.setText(strOm0);
            }
            this.on.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.QAIncentiveTaskView.2

                /* renamed from: com.thinkup.basead.ui.improveclick.incentivetask.QAIncentiveTaskView$2$1 */
                public class AnonymousClass1 implements Animation.AnimationListener {
                    public AnonymousClass1() {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        QAIncentiveTaskView qAIncentiveTaskView = QAIncentiveTaskView.this;
                        qAIncentiveTaskView.m.o(qAIncentiveTaskView.n);
                        QAIncentiveTaskView.this.m.o();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }
                }

                public AnonymousClass2() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QAIncentiveTaskView.this.m.o(1);
                    if (QAIncentiveTaskView.this.mm != null) {
                        AlphaAnimation alphaAnimation = new AlphaAnimation(0.5f, 1.0f);
                        alphaAnimation.setDuration(1000L);
                        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.QAIncentiveTaskView.2.1
                            public AnonymousClass1() {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationEnd(Animation animation) {
                                QAIncentiveTaskView qAIncentiveTaskView = QAIncentiveTaskView.this;
                                qAIncentiveTaskView.m.o(qAIncentiveTaskView.n);
                                QAIncentiveTaskView.this.m.o();
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationRepeat(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationStart(Animation animation) {
                            }
                        });
                        if (QAIncentiveTaskView.this.om != null) {
                            QAIncentiveTaskView.this.om.setVisibility(8);
                        }
                        if (QAIncentiveTaskView.this.on != null) {
                            QAIncentiveTaskView.this.on.setVisibility(8);
                        }
                        if (QAIncentiveTaskView.this.m0 != null) {
                            QAIncentiveTaskView.this.m0.setVisibility(8);
                        }
                        QAIncentiveTaskView.this.mm.setVisibility(0);
                        QAIncentiveTaskView.this.mm.startAnimation(alphaAnimation);
                        QAIncentiveTaskView.this.m();
                    }
                }
            });
        }
        if (this.m0 != null) {
            if (!TextUtils.isEmpty(oonVar.o0mm())) {
                this.m0.setText(oonVar.o0mm());
            }
            this.m0.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.QAIncentiveTaskView.3
                public AnonymousClass3() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Toast.makeText(QAIncentiveTaskView.this.getContext().getApplicationContext(), o0o.o(QAIncentiveTaskView.this.getContext(), "myoffer_inctask_qa_toast_wrong", "string"), 1).show();
                    BaseIncentiveTaskView.o oVar3 = QAIncentiveTaskView.this.m;
                    if (oVar3 != null) {
                        oVar3.o(2);
                        QAIncentiveTaskView.this.m.o();
                    }
                }
            });
        }
        View view = this.mo;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.QAIncentiveTaskView.4
                public AnonymousClass4() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BaseIncentiveTaskView.o oVar3 = QAIncentiveTaskView.this.m;
                    if (oVar3 != null) {
                        oVar3.o();
                    }
                }
            });
        }
    }

    public QAIncentiveTaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView
    public final void o() {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_inctask_qa", "layout"), this);
        this.o0 = (TextView) findViewById(o0o.o(getContext(), "myoffer_inctask_title", "id"));
        this.oo = (TextView) findViewById(o0o.o(getContext(), "myoffer_inctask_subtitle", "id"));
        this.om = (TextView) findViewById(o0o.o(getContext(), "myoffer_inctask_answer_hint", "id"));
        this.on = (TextView) findViewById(o0o.o(getContext(), "myoffer_inctask_answer_right", "id"));
        this.m0 = (TextView) findViewById(o0o.o(getContext(), "myoffer_inctask_answer_wrong", "id"));
        this.mo = findViewById(o0o.o(getContext(), "myoffer_inctask_close_view", "id"));
        ImageView imageView = (ImageView) findViewById(o0o.o(getContext(), "myoffer_inctask_right_hint", "id"));
        this.mm = imageView;
        if (imageView != null) {
            String strO = o0o.m() ? on.o().o(m.o0.nn) : on.o().o(m.o0.nm);
            if (TextUtils.isEmpty(strO)) {
                return;
            }
            com.thinkup.core.common.res.m.o(o0n.m().on()).o(new oo(3, strO), new m.o() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.QAIncentiveTaskView.1
                public AnonymousClass1() {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str, String str2) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str, Bitmap bitmap) {
                    if (QAIncentiveTaskView.this.mm != null) {
                        QAIncentiveTaskView.this.mm.setImageBitmap(bitmap);
                    }
                }
            });
        }
    }

    public QAIncentiveTaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
