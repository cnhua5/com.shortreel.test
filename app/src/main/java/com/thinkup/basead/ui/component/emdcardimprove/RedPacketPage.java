package com.thinkup.basead.ui.component.emdcardimprove;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.thinkup.basead.ui.o.o.oo;
import com.thinkup.basead.ui.om.m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.ui.component.RoundImageView;
import com.thinkup.expressad.foundation.m0.mn;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class RedPacketPage extends RelativeLayout {
    RelativeLayout m;
    TextView m0;
    ImageView mm;
    ImageView mn;
    TextView mo;
    RoundImageView n;
    ImageView n0;
    TextView nm;
    ValueAnimator nn;
    ImageView no;
    RelativeLayout o;
    RoundImageView o0;
    ValueAnimator o00;
    private oo o0m;
    private List<Integer> o0n;
    m.o o0o;
    TextView om;
    TextView on;
    TextView oo;
    private int oo0;

    /* renamed from: com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage$1, reason: invalid class name */
    public class AnonymousClass1 implements m.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            ImageView imageView = RedPacketPage.this.mn;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage$2, reason: invalid class name */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            m.o oVar = RedPacketPage.this.o0o;
            if (oVar != null) {
                oVar.o(14, 27);
            }
            RedPacketPage.this.stopAnimation();
            if (RedPacketPage.this.oo0 == 1) {
                RedPacketPage.this.mm.setVisibility(8);
                RedPacketPage.this.no.setVisibility(0);
                RedPacketPage redPacketPage = RedPacketPage.this;
                redPacketPage.nn = ValueAnimator.ofInt(0, redPacketPage.o0n.size() - 1);
                RedPacketPage.this.nn.setDuration(r5.o0n.size() * 80);
                RedPacketPage.this.nn.setRepeatCount(1);
                RedPacketPage.this.nn.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage.2.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        RedPacketPage redPacketPage2 = RedPacketPage.this;
                        if (redPacketPage2.no == null || iIntValue >= redPacketPage2.o0n.size()) {
                            return;
                        }
                        RedPacketPage redPacketPage3 = RedPacketPage.this;
                        redPacketPage3.no.setImageResource(((Integer) redPacketPage3.o0n.get(iIntValue)).intValue());
                    }
                });
                RedPacketPage.this.nn.addListener(new AnimatorListenerAdapter() { // from class: com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage.2.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        final int y = (int) RedPacketPage.this.o.getY();
                        RedPacketPage.this.o00 = ValueAnimator.ofInt(0, y);
                        RedPacketPage.this.o00.setDuration(300L);
                        RedPacketPage.this.o00.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage.2.2.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                                float f = -iIntValue;
                                RedPacketPage.this.mn.setTranslationY(f);
                                RedPacketPage.this.n.setTranslationY(f);
                                RedPacketPage.this.oo.setTranslationY(f);
                                RedPacketPage.this.m0.setTranslationY(f);
                                RedPacketPage.this.mn.setTranslationY(f);
                                float f2 = iIntValue;
                                RedPacketPage.this.n0.setTranslationY(f2);
                                RelativeLayout relativeLayout = RedPacketPage.this.m;
                                if (relativeLayout != null) {
                                    relativeLayout.setAlpha(((f2 * 1.0f) / y) * 0.8f);
                                }
                            }
                        });
                        RedPacketPage.this.o00.addListener(new AnimatorListenerAdapter() { // from class: com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage.2.2.2
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator2) {
                                super.onAnimationEnd(animator2);
                                RelativeLayout relativeLayout = RedPacketPage.this.o;
                                if (relativeLayout != null) {
                                    relativeLayout.setVisibility(8);
                                }
                                RelativeLayout relativeLayout2 = RedPacketPage.this.m;
                                if (relativeLayout2 != null) {
                                    relativeLayout2.setAlpha(1.0f);
                                    RedPacketPage.this.m.setVisibility(0);
                                }
                                RedPacketPage redPacketPage2 = RedPacketPage.this;
                                redPacketPage2.o(redPacketPage2.nm);
                            }
                        });
                        RelativeLayout relativeLayout = RedPacketPage.this.m;
                        if (relativeLayout != null) {
                            relativeLayout.setAlpha(0.0f);
                            RedPacketPage.this.m.setVisibility(0);
                        }
                        RedPacketPage.this.o00.start();
                        RedPacketPage.this.no.setVisibility(8);
                    }
                });
                RedPacketPage.this.nn.start();
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage$3, reason: invalid class name */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            m.o oVar = RedPacketPage.this.o0o;
            if (oVar != null) {
                oVar.o(14, 28);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage$4, reason: invalid class name */
    public class AnonymousClass4 implements View.OnClickListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            m.o oVar = RedPacketPage.this.o0o;
            if (oVar != null) {
                oVar.o(14, 29);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage$5, reason: invalid class name */
    public class AnonymousClass5 implements View.OnClickListener {
        public AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            m.o oVar = RedPacketPage.this.o0o;
            if (oVar != null) {
                oVar.o(14, 30);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage$6, reason: invalid class name */
    public class AnonymousClass6 implements View.OnClickListener {
        public AnonymousClass6() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            m.o oVar = RedPacketPage.this.o0o;
            if (oVar != null) {
                oVar.o(14, 31);
            }
        }
    }

    public RedPacketPage(Context context) {
        this(context, null);
    }

    private void n() {
        oo ooVar = this.o0m;
        if (ooVar != null) {
            ooVar.m();
        }
    }

    private void o0() {
        oo ooVar = this.o0m;
        if (ooVar != null) {
            ooVar.n();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            oo ooVar = this.o0m;
            if (ooVar != null) {
                ooVar.n();
                return;
            }
            return;
        }
        oo ooVar2 = this.o0m;
        if (ooVar2 != null) {
            ooVar2.m();
        }
    }

    public void setAdBless(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.m0.setText(str);
        this.mo.setText(str);
    }

    public void setAdIconUrl(final String str) {
        if (this.n == null || this.o0 == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.n.setVisibility(8);
            this.o0.setVisibility(8);
        } else {
            ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
            com.thinkup.core.common.res.m.o(getContext()).o(new com.thinkup.core.common.res.oo(1, str), layoutParams.width, layoutParams.height, new m.o() { // from class: com.thinkup.basead.ui.component.emdcardimprove.RedPacketPage.7
                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str2, String str3) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str2, Bitmap bitmap) {
                    if (TextUtils.equals(str2, str)) {
                        RoundImageView roundImageView = RedPacketPage.this.n;
                        if (roundImageView != null) {
                            roundImageView.setImageBitmap(bitmap);
                        }
                        RoundImageView roundImageView2 = RedPacketPage.this.o0;
                        if (roundImageView2 != null) {
                            roundImageView2.setImageBitmap(bitmap);
                        }
                    }
                }
            });
        }
    }

    public void setAdNotice(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            this.on.setText(str);
        } else if (i == 4) {
            this.on.setText(getResources().getString(o0o.o(getContext(), "myoffer_red_packet_hint_link4_text", "string")));
        }
    }

    public void setAdTitle(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.oo.setText(str);
        this.om.setText(str);
    }

    public void setCTAText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.nm.setText(str);
    }

    public void setOpenIconClickClickAction(int i) {
        this.oo0 = i;
    }

    public void setRedPacketClickListener(m.o oVar) {
        this.o0o = oVar;
    }

    public void stopAnimation() {
        oo ooVar = this.o0m;
        if (ooVar != null) {
            ooVar.o0();
            this.o0m = null;
        }
        ValueAnimator valueAnimator = this.nn;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.nn = null;
        }
        ValueAnimator valueAnimator2 = this.o00;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.o00 = null;
        }
    }

    public RedPacketPage(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void m() {
        this.mm.setOnClickListener(new AnonymousClass2());
        this.o.setOnClickListener(new AnonymousClass3());
        setOnClickListener(new AnonymousClass4());
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        this.nm.setOnClickListener(anonymousClass5);
        this.om.setOnClickListener(anonymousClass5);
        this.o0.setOnClickListener(anonymousClass5);
        this.mo.setOnClickListener(anonymousClass5);
        this.on.setOnClickListener(anonymousClass5);
        this.m.setOnClickListener(new AnonymousClass6());
    }

    public RedPacketPage(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_endcard_improve_red_packet", "layout"), this);
        this.m = (RelativeLayout) findViewById(o0o.o(getContext(), "myoffer_red_packet_receive_page", "id"));
        this.o = (RelativeLayout) findViewById(o0o.o(getContext(), "myoffer_red_packet_cover", "id"));
        this.mn = (ImageView) findViewById(o0o.o(getContext(), "myoffer_red_packet_half_topbg", "id"));
        this.n0 = (ImageView) findViewById(o0o.o(getContext(), "myoffer_red_packet_half_bottombg", "id"));
        this.n = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_icon", "id"));
        this.o0 = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_icon_2", "id"));
        this.oo = (TextView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_title", "id"));
        this.om = (TextView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_title_2", "id"));
        this.m0 = (TextView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_bless", "id"));
        this.mo = (TextView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_bless_2", "id"));
        this.on = (TextView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_hint_link", "id"));
        this.mm = (ImageView) findViewById(o0o.o(getContext(), "myoffer_red_packet_open_icon", "id"));
        this.no = (ImageView) findViewById(o0o.o(getContext(), "myoffer_red_packet_anim_open_icon", "id"));
        this.nm = (TextView) findViewById(o0o.o(getContext(), "myoffer_red_packet_cta", "id"));
        this.n.setRadiusInDip(18);
        this.n.setNeedRadiu(true);
        this.o0.setRadiusInDip(12);
        this.o0.setNeedRadiu(true);
        ArrayList arrayList = new ArrayList();
        this.o0n = arrayList;
        arrayList.add(Integer.valueOf(o0o.o(getContext(), "myoffer_red_packet_frame1", mn.n)));
        this.o0n.add(Integer.valueOf(o0o.o(getContext(), "myoffer_red_packet_frame2", mn.n)));
        this.o0n.add(Integer.valueOf(o0o.o(getContext(), "myoffer_red_packet_frame3", mn.n)));
        this.o0n.add(Integer.valueOf(o0o.o(getContext(), "myoffer_red_packet_frame4", mn.n)));
        this.o0n.add(Integer.valueOf(o0o.o(getContext(), "myoffer_red_packet_frame5", mn.n)));
        this.o0n.add(Integer.valueOf(o0o.o(getContext(), "myoffer_red_packet_frame6", mn.n)));
        o(this.mm);
        this.mm.setOnClickListener(new AnonymousClass2());
        this.o.setOnClickListener(new AnonymousClass3());
        setOnClickListener(new AnonymousClass4());
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        this.nm.setOnClickListener(anonymousClass5);
        this.om.setOnClickListener(anonymousClass5);
        this.o0.setOnClickListener(anonymousClass5);
        this.mo.setOnClickListener(anonymousClass5);
        this.on.setOnClickListener(anonymousClass5);
        this.m.setOnClickListener(new AnonymousClass6());
        String strO = on.o().o(m.o0.o);
        if (TextUtils.isEmpty(strO)) {
            return;
        }
        com.thinkup.core.common.res.m.o(o0n.m().on()).o(new com.thinkup.core.common.res.oo(3, strO), new AnonymousClass1());
    }

    private void o() {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_endcard_improve_red_packet", "layout"), this);
        this.m = (RelativeLayout) findViewById(o0o.o(getContext(), "myoffer_red_packet_receive_page", "id"));
        this.o = (RelativeLayout) findViewById(o0o.o(getContext(), "myoffer_red_packet_cover", "id"));
        this.mn = (ImageView) findViewById(o0o.o(getContext(), "myoffer_red_packet_half_topbg", "id"));
        this.n0 = (ImageView) findViewById(o0o.o(getContext(), "myoffer_red_packet_half_bottombg", "id"));
        this.n = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_icon", "id"));
        this.o0 = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_icon_2", "id"));
        this.oo = (TextView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_title", "id"));
        this.om = (TextView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_title_2", "id"));
        this.m0 = (TextView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_bless", "id"));
        this.mo = (TextView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_bless_2", "id"));
        this.on = (TextView) findViewById(o0o.o(getContext(), "myoffer_red_packet_ad_hint_link", "id"));
        this.mm = (ImageView) findViewById(o0o.o(getContext(), "myoffer_red_packet_open_icon", "id"));
        this.no = (ImageView) findViewById(o0o.o(getContext(), "myoffer_red_packet_anim_open_icon", "id"));
        this.nm = (TextView) findViewById(o0o.o(getContext(), "myoffer_red_packet_cta", "id"));
        this.n.setRadiusInDip(18);
        this.n.setNeedRadiu(true);
        this.o0.setRadiusInDip(12);
        this.o0.setNeedRadiu(true);
        ArrayList arrayList = new ArrayList();
        this.o0n = arrayList;
        arrayList.add(Integer.valueOf(o0o.o(getContext(), "myoffer_red_packet_frame1", mn.n)));
        this.o0n.add(Integer.valueOf(o0o.o(getContext(), "myoffer_red_packet_frame2", mn.n)));
        this.o0n.add(Integer.valueOf(o0o.o(getContext(), "myoffer_red_packet_frame3", mn.n)));
        this.o0n.add(Integer.valueOf(o0o.o(getContext(), "myoffer_red_packet_frame4", mn.n)));
        this.o0n.add(Integer.valueOf(o0o.o(getContext(), "myoffer_red_packet_frame5", mn.n)));
        this.o0n.add(Integer.valueOf(o0o.o(getContext(), "myoffer_red_packet_frame6", mn.n)));
        o(this.mm);
        this.mm.setOnClickListener(new AnonymousClass2());
        this.o.setOnClickListener(new AnonymousClass3());
        setOnClickListener(new AnonymousClass4());
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        this.nm.setOnClickListener(anonymousClass5);
        this.om.setOnClickListener(anonymousClass5);
        this.o0.setOnClickListener(anonymousClass5);
        this.mo.setOnClickListener(anonymousClass5);
        this.on.setOnClickListener(anonymousClass5);
        this.m.setOnClickListener(new AnonymousClass6());
        String strO = on.o().o(m.o0.o);
        if (TextUtils.isEmpty(strO)) {
            return;
        }
        com.thinkup.core.common.res.m.o(o0n.m().on()).o(new com.thinkup.core.common.res.oo(3, strO), new AnonymousClass1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(View view) {
        if (view == null) {
            return;
        }
        oo ooVar = this.o0m;
        if (ooVar != null) {
            ooVar.o0();
        }
        oo ooVar2 = new oo(view);
        this.o0m = ooVar2;
        ooVar2.on();
        this.o0m.o();
    }
}
