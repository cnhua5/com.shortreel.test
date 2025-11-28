package com.thinkup.basead.ui.improveclick.incentivetask;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.thinkup.basead.ui.SimpleGuideToClickView;
import com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0n;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.core.common.ui.component.RoundImageView;

/* loaded from: classes7.dex */
public class CountDownSkipIncentiveTaskView extends BaseIncentiveTaskView {
    private ImageView m0;
    private boolean mm;
    private o0n mo;
    SimpleGuideToClickView n;
    private TextView o0;
    private TextView om;
    private RoundImageView on;
    private TextView oo;

    /* renamed from: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView$2 */
    public class AnonymousClass2 implements m.o {
        final /* synthetic */ String o;

        public AnonymousClass2(String str) {
            str = str;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (!TextUtils.equals(str, str) || CountDownSkipIncentiveTaskView.this.on == null) {
                return;
            }
            CountDownSkipIncentiveTaskView.this.on.setImageBitmap(bitmap);
        }
    }

    /* renamed from: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView$3 */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws Throwable {
            view.setOnClickListener(null);
            CountDownSkipIncentiveTaskView.this.m();
            BaseIncentiveTaskView.o oVar = CountDownSkipIncentiveTaskView.this.m;
            if (oVar != null) {
                oVar.m();
            }
            CountDownSkipIncentiveTaskView.n(CountDownSkipIncentiveTaskView.this);
            if (CountDownSkipIncentiveTaskView.this.mo != null) {
                CountDownSkipIncentiveTaskView.this.mo.m();
            } else {
                CountDownSkipIncentiveTaskView.this.n();
            }
            SimpleGuideToClickView simpleGuideToClickView = CountDownSkipIncentiveTaskView.this.n;
            if (simpleGuideToClickView != null) {
                simpleGuideToClickView.setVisibility(8);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView$4 */
    public class AnonymousClass4 implements View.OnClickListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseIncentiveTaskView.o oVar = CountDownSkipIncentiveTaskView.this.m;
            if (oVar != null) {
                oVar.o();
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView$5 */
    public class AnonymousClass5 implements m.o {
        final /* synthetic */ ImageView o;

        public AnonymousClass5(ImageView imageView) {
            imageView = imageView;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            ImageView imageView = imageView;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView$6 */
    public class AnonymousClass6 implements View.OnClickListener {
        public AnonymousClass6() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseIncentiveTaskView.o oVar = CountDownSkipIncentiveTaskView.this.m;
            if (oVar != null) {
                oVar.o(-1L);
                CountDownSkipIncentiveTaskView.this.m.o();
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView$7 */
    public class AnonymousClass7 implements View.OnClickListener {
        public AnonymousClass7() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseIncentiveTaskView.o oVar = CountDownSkipIncentiveTaskView.this.m;
            if (oVar != null) {
                oVar.o(-1L);
                CountDownSkipIncentiveTaskView.this.m.o();
            }
        }
    }

    public CountDownSkipIncentiveTaskView(Context context) {
        super(context);
        this.mm = false;
    }

    public static /* synthetic */ boolean n(CountDownSkipIncentiveTaskView countDownSkipIncentiveTaskView) {
        countDownSkipIncentiveTaskView.mm = true;
        return true;
    }

    @Override // com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView
    public void initSetting(ooo oooVar, oon oonVar, long j, BaseIncentiveTaskView.o oVar) {
        TextView textView;
        RoundImageView roundImageView;
        super.initSetting(oooVar, oonVar, j, oVar);
        long jNn = j;
        if (jNn <= 0 || jNn >= oonVar.nn()) {
            jNn = oonVar.nn();
        }
        long jOnmo = jNn - oonVar.onmo();
        long jOnmm = oonVar.onmm();
        if (jOnmm < jOnmo) {
            String str = String.format(getContext().getString(o0o.o(getContext(), "myoffer_inctask_cts_hint", "string")), Integer.valueOf((int) Math.ceil(jOnmm / 1000.0d)));
            TextView textView2 = this.o0;
            if (textView2 != null) {
                textView2.setText(str);
            }
            this.mo = new o0n(jOnmm) { // from class: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView.1
                public AnonymousClass1(long jOnmm2) {
                    super(jOnmm2);
                }

                @Override // com.thinkup.core.common.ooo.o0n
                public final void o(long j2) {
                    if (CountDownSkipIncentiveTaskView.this.om != null) {
                        CountDownSkipIncentiveTaskView.this.om.setText(String.format(CountDownSkipIncentiveTaskView.this.getContext().getString(o0o.o(CountDownSkipIncentiveTaskView.this.getContext(), "myoffer_inctask_cts_time", "string")), Integer.valueOf((int) Math.ceil(j2 / 1000.0d))));
                    }
                }

                @Override // com.thinkup.core.common.ooo.o0n
                public final void o() {
                    if (CountDownSkipIncentiveTaskView.this.mm) {
                        CountDownSkipIncentiveTaskView.this.n();
                    } else {
                        CountDownSkipIncentiveTaskView.n(CountDownSkipIncentiveTaskView.this);
                    }
                }
            };
        } else {
            String string = getContext().getString(o0o.o(getContext(), "myoffer_inctask_cts_hint2", "string"));
            TextView textView3 = this.o0;
            if (textView3 != null) {
                textView3.setText(string);
            }
        }
        String strOmm = oooVar.omm();
        if (!TextUtils.isEmpty(strOmm) && (roundImageView = this.on) != null) {
            roundImageView.setNeedRadiu(true);
            this.on.setRadiusInDip(20);
            m.o(getContext()).o(new oo(1, strOmm), new m.o() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView.2
                final /* synthetic */ String o;

                public AnonymousClass2(String strOmm2) {
                    str = strOmm2;
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str2, String str22) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str2, Bitmap bitmap) {
                    if (!TextUtils.equals(str2, str) || CountDownSkipIncentiveTaskView.this.on == null) {
                        return;
                    }
                    CountDownSkipIncentiveTaskView.this.on.setImageBitmap(bitmap);
                }
            });
        }
        if (!TextUtils.isEmpty(oooVar.om0()) && (textView = this.oo) != null) {
            textView.setText(oooVar.om0());
            this.oo.setVisibility(0);
        }
        TextView textView4 = this.om;
        if (textView4 != null) {
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView.3
                public AnonymousClass3() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Throwable {
                    view.setOnClickListener(null);
                    CountDownSkipIncentiveTaskView.this.m();
                    BaseIncentiveTaskView.o oVar2 = CountDownSkipIncentiveTaskView.this.m;
                    if (oVar2 != null) {
                        oVar2.m();
                    }
                    CountDownSkipIncentiveTaskView.n(CountDownSkipIncentiveTaskView.this);
                    if (CountDownSkipIncentiveTaskView.this.mo != null) {
                        CountDownSkipIncentiveTaskView.this.mo.m();
                    } else {
                        CountDownSkipIncentiveTaskView.this.n();
                    }
                    SimpleGuideToClickView simpleGuideToClickView = CountDownSkipIncentiveTaskView.this.n;
                    if (simpleGuideToClickView != null) {
                        simpleGuideToClickView.setVisibility(8);
                    }
                }
            });
        }
        ImageView imageView = this.m0;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView.4
                public AnonymousClass4() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseIncentiveTaskView.o oVar2 = CountDownSkipIncentiveTaskView.this.m;
                    if (oVar2 != null) {
                        oVar2.o();
                    }
                }
            });
        }
        SimpleGuideToClickView simpleGuideToClickView = this.n;
        if (simpleGuideToClickView != null) {
            simpleGuideToClickView.init(o0o.o(getContext(), "myoffer_simple_guide_to_click_s", "layout"), o0o.o(getContext(), 4.0f), o0o.o(getContext(), 6.0f), o0o.o(getContext(), 8.0f), o0o.o(getContext(), 12.0f));
            ImageView imageView2 = (ImageView) this.n.findViewById(o0o.o(getContext(), "myoffer_guide_to_click_finger", "id"));
            if (imageView2 != null) {
                String strO = on.o().o(m.o0.mn);
                if (TextUtils.isEmpty(strO)) {
                    return;
                }
                com.thinkup.core.common.res.m.o(com.thinkup.core.common.n.o0n.m().on()).o(new oo(3, strO), new m.o() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView.5
                    final /* synthetic */ ImageView o;

                    public AnonymousClass5(ImageView imageView22) {
                        imageView = imageView22;
                    }

                    @Override // com.thinkup.core.common.res.m.o
                    public final void onFail(String str2, String str22) {
                    }

                    @Override // com.thinkup.core.common.res.m.o
                    public final void onSuccess(String str2, Bitmap bitmap) {
                        ImageView imageView3 = imageView;
                        if (imageView3 != null) {
                            imageView3.setImageBitmap(bitmap);
                        }
                    }
                });
            }
        }
    }

    @Override // com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView
    public void onPause() {
        super.onPause();
        this.mm = false;
    }

    @Override // com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView
    public void onResume() {
        super.onResume();
        if (this.mm) {
            n();
        } else {
            this.mm = true;
        }
    }

    @Override // com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView
    public void release() {
        super.release();
        o0n o0nVar = this.mo;
        if (o0nVar != null) {
            o0nVar.n();
            this.mo = null;
        }
    }

    public void n() {
        TextView textView = this.o0;
        if (textView != null) {
            textView.setText(getContext().getString(o0o.o(getContext(), "myoffer_inctask_cts_completed", "string")));
        }
        TextView textView2 = this.om;
        if (textView2 != null) {
            textView2.setText(getContext().getString(o0o.o(getContext(), "myoffer_inctask_cts_completed_cta", "string")));
            this.om.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView.6
                public AnonymousClass6() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseIncentiveTaskView.o oVar = CountDownSkipIncentiveTaskView.this.m;
                    if (oVar != null) {
                        oVar.o(-1L);
                        CountDownSkipIncentiveTaskView.this.m.o();
                    }
                }
            });
        }
        ImageView imageView = this.m0;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView.7
                public AnonymousClass7() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseIncentiveTaskView.o oVar = CountDownSkipIncentiveTaskView.this.m;
                    if (oVar != null) {
                        oVar.o(-1L);
                        CountDownSkipIncentiveTaskView.this.m.o();
                    }
                }
            });
        }
    }

    @Override // com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView
    public final void o() {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_inctask_count_down_skip", "layout"), this);
        this.o0 = (TextView) findViewById(o0o.o(getContext(), "myoffer_inctask_title", "id"));
        this.oo = (TextView) findViewById(o0o.o(getContext(), "myoffer_inctask_desc", "id"));
        this.om = (TextView) findViewById(o0o.o(getContext(), "myoffer_inctask_cta", "id"));
        this.on = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_inctask_icon", "id"));
        this.m0 = (ImageView) findViewById(o0o.o(getContext(), "myoffer_inctask_close_view", "id"));
        this.n = (SimpleGuideToClickView) findViewById(o0o.o(getContext(), "myoffer_g2c_item_g2c_fingerview", "id"));
    }

    public CountDownSkipIncentiveTaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mm = false;
    }

    /* renamed from: com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView$1 */
    public class AnonymousClass1 extends o0n {
        public AnonymousClass1(long jOnmm2) {
            super(jOnmm2);
        }

        @Override // com.thinkup.core.common.ooo.o0n
        public final void o(long j2) {
            if (CountDownSkipIncentiveTaskView.this.om != null) {
                CountDownSkipIncentiveTaskView.this.om.setText(String.format(CountDownSkipIncentiveTaskView.this.getContext().getString(o0o.o(CountDownSkipIncentiveTaskView.this.getContext(), "myoffer_inctask_cts_time", "string")), Integer.valueOf((int) Math.ceil(j2 / 1000.0d))));
            }
        }

        @Override // com.thinkup.core.common.ooo.o0n
        public final void o() {
            if (CountDownSkipIncentiveTaskView.this.mm) {
                CountDownSkipIncentiveTaskView.this.n();
            } else {
                CountDownSkipIncentiveTaskView.n(CountDownSkipIncentiveTaskView.this);
            }
        }
    }

    public CountDownSkipIncentiveTaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mm = false;
    }
}
