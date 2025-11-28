package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.oo;
import com.thinkup.basead.ui.component.CTAButtonLayout;
import com.thinkup.basead.ui.om.o0;
import com.thinkup.core.api.TUSDKGlobalSetting;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o.om;
import com.thinkup.core.common.ooo.o0o;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public abstract class BaseSplashTUView extends BaseTUView {
    private long m;
    private final int m0;
    private AtomicInteger mo;
    private long n;
    protected CloseFrameLayout nm;
    protected ViewGroup nn;
    protected TextView no;
    private om.m o;
    private boolean o0;
    protected String o00;
    protected volatile boolean o0m;
    protected com.thinkup.basead.on.o o0n;
    protected Timer o0o;
    private final int om;
    protected o0 om0;
    protected com.thinkup.basead.ui.om.o omm;
    boolean omn;
    protected int omo;
    private final int on;
    boolean on0;
    boolean onm;
    boolean ono;
    private Map<String, Object> oo;
    protected n oo0;
    protected oo oom;
    protected final View.OnClickListener oon;
    final long ooo;

    /* renamed from: com.thinkup.basead.ui.BaseSplashTUView$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseSplashTUView baseSplashTUView = BaseSplashTUView.this;
            View view2 = baseSplashTUView.mnn;
            if (view2 == null || view2 != view) {
                baseSplashTUView.o(1, 2);
            } else {
                baseSplashTUView.o(1, 1);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseSplashTUView$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (BaseSplashTUView.this.mo0.nn.omm() == 0 || BaseSplashTUView.this.ono) {
                BaseSplashTUView.this.o(true, 1);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseSplashTUView$3 */
    public class AnonymousClass3 extends TimerTask {

        /* renamed from: com.thinkup.basead.ui.BaseSplashTUView$3$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (BaseSplashTUView.this.m > 0) {
                    BaseSplashTUView baseSplashTUView = BaseSplashTUView.this;
                    baseSplashTUView.o(baseSplashTUView.m);
                    BaseSplashTUView.this.m -= 1000;
                    return;
                }
                if (!BaseSplashTUView.this.needShowSplashEndCard()) {
                    BaseSplashTUView.o0(BaseSplashTUView.this);
                    return;
                }
                BaseSplashTUView baseSplashTUView2 = BaseSplashTUView.this;
                baseSplashTUView2.onSplashEndCardCountDownTick(baseSplashTUView2.n);
                BaseSplashTUView.this.n -= 1000;
                if (BaseSplashTUView.this.n <= 0) {
                    BaseSplashTUView.o0(BaseSplashTUView.this);
                }
            }
        }

        public AnonymousClass3() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            BaseSplashTUView baseSplashTUView = BaseSplashTUView.this;
            if (!mon.o(baseSplashTUView, baseSplashTUView.o)) {
                if (BaseSplashTUView.this.mo.compareAndSet(2, 3)) {
                    BaseSplashTUView.this.a_(111);
                }
            } else {
                BaseSplashTUView.this.post(new Runnable() { // from class: com.thinkup.basead.ui.BaseSplashTUView.3.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (BaseSplashTUView.this.m > 0) {
                            BaseSplashTUView baseSplashTUView2 = BaseSplashTUView.this;
                            baseSplashTUView2.o(baseSplashTUView2.m);
                            BaseSplashTUView.this.m -= 1000;
                            return;
                        }
                        if (!BaseSplashTUView.this.needShowSplashEndCard()) {
                            BaseSplashTUView.o0(BaseSplashTUView.this);
                            return;
                        }
                        BaseSplashTUView baseSplashTUView22 = BaseSplashTUView.this;
                        baseSplashTUView22.onSplashEndCardCountDownTick(baseSplashTUView22.n);
                        BaseSplashTUView.this.n -= 1000;
                        if (BaseSplashTUView.this.n <= 0) {
                            BaseSplashTUView.o0(BaseSplashTUView.this);
                        }
                    }
                });
                if (BaseSplashTUView.this.mo.compareAndSet(3, 2)) {
                    BaseSplashTUView.this.a_(110);
                }
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseSplashTUView$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseSplashTUView.this.o(true, 6);
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseSplashTUView$5 */
    public class AnonymousClass5 implements Runnable {
        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseSplashTUView.this.oo0.n();
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseSplashTUView$6 */
    public class AnonymousClass6 implements View.OnClickListener {
        public AnonymousClass6() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseSplashTUView.this.no();
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseSplashTUView$7 */
    public class AnonymousClass7 implements oo.o {
        public AnonymousClass7() {
        }

        @Override // com.thinkup.basead.oo.o
        public final void m() {
            BaseSplashTUView.this.a_(110);
        }

        @Override // com.thinkup.basead.oo.o
        public final void o() {
        }
    }

    public BaseSplashTUView(Context context) {
        super(context);
        this.o00 = "Skip";
        this.ooo = 1000L;
        this.m = 5000L;
        this.n = 5000L;
        this.o0 = false;
        this.oon = new View.OnClickListener() { // from class: com.thinkup.basead.ui.BaseSplashTUView.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseSplashTUView baseSplashTUView = BaseSplashTUView.this;
                View view2 = baseSplashTUView.mnn;
                if (view2 == null || view2 != view) {
                    baseSplashTUView.o(1, 2);
                } else {
                    baseSplashTUView.o(1, 1);
                }
            }
        };
        this.omo = 2;
        this.om = 1;
        this.on = 2;
        this.m0 = 3;
        this.mo = new AtomicInteger(1);
        this.omn = false;
        this.on0 = false;
        this.ono = false;
    }

    private void m0() {
        this.nm.setVisibility(0);
        this.nm.setOnClickListener(new AnonymousClass2());
        this.ono = false;
        Timer timer = new Timer();
        this.o0o = timer;
        timer.schedule(new AnonymousClass3(), 1000L, 1000L);
        o(this.m);
        this.m -= 1000;
    }

    private void n0() {
        o(true, 2);
        this.no.setText(this.o00);
        this.ono = true;
    }

    public static /* synthetic */ void o0(BaseSplashTUView baseSplashTUView) {
        baseSplashTUView.o(true, 2);
        baseSplashTUView.no.setText(baseSplashTUView.o00);
        baseSplashTUView.ono = true;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public void a_(int i) {
        super.a_(i);
        if (i == 110) {
            this.mo.set(2);
        } else {
            if (i != 111) {
                return;
            }
            this.mo.set(3);
        }
    }

    public void beforeSplashEndCardShow() {
        a_(118);
        Map<String, Object> map = this.oo;
        if (map != null) {
            map.put(m.C0541m.o0, 1);
        }
    }

    public void checkSkipViewLocation() {
        try {
            ViewGroup.LayoutParams layoutParams = this.no.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                int iM = ((FrameLayout.LayoutParams) layoutParams).topMargin + o0o.m(getContext());
                int[] iArr = new int[2];
                this.no.getLocationOnScreen(iArr);
                int i = iArr[1];
                if (i < iM) {
                    int i2 = iM - i;
                    ViewParent parent = this.no.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).setPadding(((ViewGroup) parent).getPaddingLeft(), ((ViewGroup) parent).getPaddingTop() + i2, ((ViewGroup) parent).getPaddingRight(), ((ViewGroup) parent).getPaddingBottom());
                    }
                    View viewFindViewById = findViewById(o0o.o(getContext(), "myoffer_btn_mute_id", "id"));
                    if (viewFindViewById != null && (viewFindViewById.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
                        layoutParams2.topMargin += i2;
                        viewFindViewById.setLayoutParams(layoutParams2);
                    }
                    View viewFindViewById2 = findViewById(o0o.o(getContext(), "myoffer_feedback_ll_id", "id"));
                    if (viewFindViewById2 == null || !(viewFindViewById2.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                        return;
                    }
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) viewFindViewById2.getLayoutParams();
                    layoutParams3.topMargin += i2;
                    viewFindViewById2.setLayoutParams(layoutParams3);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public void destroy() {
        super.destroy();
        this.o0n = null;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void f_() {
        this.omn = true;
        com.thinkup.basead.on.o oVar = this.o0n;
        if (oVar != null) {
            oVar.onAdShow(new mm());
        }
    }

    public void mm() {
        int size = this.mn0.size();
        for (int i = 0; i < size; i++) {
            View view = this.mn0.get(i);
            if (view != null) {
                view.setOnClickListener(this.oon);
            }
        }
        ViewGroup viewGroup = this.nn;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.BaseSplashTUView.6
                public AnonymousClass6() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BaseSplashTUView.this.no();
                }
            });
        }
    }

    public boolean mn() {
        return false;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void n0o() {
        super.n0o();
        o(on.o(on.mn, on.nmn));
    }

    public boolean needShowSplashEndCard() {
        return (!this.mmm || this.o0) && com.thinkup.basead.m.oo.m(this.moo, this.mo0);
    }

    public final void nm() {
        Timer timer = this.o0o;
        if (timer != null) {
            timer.cancel();
        }
        this.o0o = null;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void nn() {
        if (this.moo instanceof nn0) {
            if (this.oo0 == null) {
                this.oo0 = new n(this);
            }
            this.oo0.m();
        }
    }

    public final void no() {
        a_(111);
        if (this.oom == null) {
            this.oom = new oo();
        }
        this.oom.o(getContext(), this.moo, this.mo0, new oo.o() { // from class: com.thinkup.basead.ui.BaseSplashTUView.7
            public AnonymousClass7() {
            }

            @Override // com.thinkup.basead.oo.o
            public final void m() {
                BaseSplashTUView.this.a_(110);
            }

            @Override // com.thinkup.basead.oo.o
            public final void o() {
            }
        });
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o00() {
        if (!(this.moo instanceof nn0) || this.oo0 == null) {
            return;
        }
        post(new Runnable() { // from class: com.thinkup.basead.ui.BaseSplashTUView.5
            public AnonymousClass5() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseSplashTUView.this.oo0.n();
            }
        });
    }

    public final boolean o0o() {
        return com.thinkup.basead.ui.om.m.o(this.noo, this.mo0) && !this.o0m;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public int om() {
        return 3;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public void on() {
        super.on();
        oom oomVar = this.mo0;
        if (oomVar != null) {
            this.om0 = new o0(this.moo, oomVar.nn);
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.thinkup.basead.ui.BaseTUView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o(false, 3);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        checkSkipViewLocation();
    }

    public void onSplashEndCardCountDownTick(long j) {
        this.o0 = true;
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (z) {
            a_(110);
        } else {
            a_(111);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (Build.VERSION.SDK_INT < 28) {
            if (z) {
                a_(110);
            } else {
                a_(111);
            }
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0 || this.on0) {
            return;
        }
        this.on0 = true;
        if (this.onm) {
            return;
        }
        this.nm.setVisibility(0);
        this.nm.setOnClickListener(new AnonymousClass2());
        this.ono = false;
        Timer timer = new Timer();
        this.o0o = timer;
        timer.schedule(new AnonymousClass3(), 1000L, 1000L);
        o(this.m);
        this.m -= 1000;
    }

    public void setAdExtraInfoMap(Map<String, Object> map) {
        this.oo = map;
    }

    public void setDontCountDown(boolean z) {
        CloseFrameLayout closeFrameLayout;
        this.onm = z;
        if (!z || (closeFrameLayout = this.nm) == null) {
            return;
        }
        closeFrameLayout.setVisibility(8);
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final RelativeLayout.LayoutParams oo() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (this.mo0.nn.omn() == 2) {
            layoutParams.addRule(11);
            layoutParams.addRule(12);
            layoutParams.setMargins(0, 0, 0, o0o.o(getContext(), 154.0f));
            return layoutParams;
        }
        int measuredHeight = (getMeasuredHeight() * 2) / 3;
        layoutParams.addRule(11);
        layoutParams.setMargins(0, measuredHeight, 0, 0);
        return layoutParams;
    }

    private void m() {
        if (this.on0) {
            return;
        }
        this.on0 = true;
        if (this.onm) {
            return;
        }
        this.nm.setVisibility(0);
        this.nm.setOnClickListener(new AnonymousClass2());
        this.ono = false;
        Timer timer = new Timer();
        this.o0o = timer;
        timer.schedule(new AnonymousClass3(), 1000L, 1000L);
        o(this.m);
        this.m -= 1000;
    }

    public final void o(com.thinkup.basead.o0.om omVar) {
        if (this.omn) {
            return;
        }
        this.omn = true;
        com.thinkup.basead.on.o oVar = this.o0n;
        if (oVar != null) {
            oVar.onShowFailed(omVar);
        }
    }

    public void o(long j) {
        if (this.mo0.nn.omm() == 0) {
            this.no.setText((j / 1000) + "s | " + this.o00);
            return;
        }
        this.no.setText((j / 1000) + " s");
    }

    public void o(boolean z, int i) {
        oon oonVar;
        oon oonVar2;
        com.thinkup.basead.ui.component.o oVar;
        nm();
        if (!((i != 2 && i != 7) || (oonVar = this.mo0.nn) == null || oonVar.m0mm() == 1) || this.o0m) {
            return;
        }
        if (i == 2 && mn()) {
            Map<String, Object> map = this.oo;
            if (map != null) {
                map.put(m.C0541m.n, 1);
                return;
            }
            return;
        }
        this.o0m = true;
        this.omo = i;
        if (i == 6 && (oVar = this.n00) != null) {
            oVar.n();
        }
        if (i == 1 && this.ono && (oonVar2 = this.mo0.nn) != null && oonVar2.m0mm() != 1) {
            i = 11;
        }
        a_(115);
        if (!this.omn) {
            o(on.o(on.mn, "SplashView not showing on screen."));
        }
        com.thinkup.core.common.oo0.oo.o(this.moo, this.mo0, this.non, this.nom);
        Map<String, Object> map2 = this.oo;
        if (map2 != null) {
            map2.put(m.C0541m.o, Integer.valueOf(i));
            this.oo.put(m.C0541m.m, Boolean.valueOf(z));
        }
        com.thinkup.basead.on.o oVar2 = this.o0n;
        if (oVar2 != null) {
            oVar2.onAdClosed();
        }
    }

    public BaseSplashTUView(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.on.o oVar) {
        Drawable directlySplashAdCTAButtongBgDrawable;
        super(context, oomVar, oooVar);
        this.o00 = "Skip";
        this.ooo = 1000L;
        this.m = 5000L;
        this.n = 5000L;
        this.o0 = false;
        this.oon = new View.OnClickListener() { // from class: com.thinkup.basead.ui.BaseSplashTUView.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseSplashTUView baseSplashTUView = BaseSplashTUView.this;
                View view2 = baseSplashTUView.mnn;
                if (view2 == null || view2 != view) {
                    baseSplashTUView.o(1, 2);
                } else {
                    baseSplashTUView.o(1, 1);
                }
            }
        };
        this.omo = 2;
        int iM0nn = 1;
        this.om = 1;
        this.on = 2;
        this.m0 = 3;
        this.mo = new AtomicInteger(1);
        this.omn = false;
        this.on0 = false;
        this.ono = false;
        if (oooVar != null && oooVar.o0m() != null) {
            iM0nn = oooVar.o0m().m0nn();
        }
        this.o = new om.m(iM0nn);
        this.o0n = oVar;
        this.o00 = getResources().getString(o0o.o(getContext(), "myoffer_splash_skip_text", "string"));
        this.no = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_skip", "id"));
        this.nm = (CloseFrameLayout) findViewById(o0o.o(getContext(), "myoffer_splash_skip_area", "id"));
        this.nn = (ViewGroup) findViewById(o0o.o(getContext(), "myoffer_feedback_ll_id", "id"));
        this.m = this.mo0.nn.om0();
        this.o0m = false;
        o((m) this.nm, false);
        if (oooVar.m() == 4) {
            try {
                View view = this.mnn;
                if (view != null && (view instanceof CTAButtonLayout) && (directlySplashAdCTAButtongBgDrawable = TUSDKGlobalSetting.getDirectlySplashAdCTAButtongBgDrawable()) != null) {
                    ((CTAButtonLayout) this.mnn).changeMajorButtonBackground(directlySplashAdCTAButtongBgDrawable);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        this.n = this.mo0.nn.oo00();
        com.thinkup.basead.ui.om.o oVar2 = new com.thinkup.basead.ui.om.o(this.moo, this.mo0);
        this.omm = oVar2;
        oVar2.m(this);
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o(mm mmVar) {
        com.thinkup.basead.on.o oVar = this.o0n;
        if (oVar != null) {
            oVar.onAdClick(mmVar);
        }
        ooo oooVar = this.moo;
        if (oooVar == null || oooVar.o0m() == null || !this.moo.o0m().oo0n()) {
            return;
        }
        o0n.m().m(new Runnable() { // from class: com.thinkup.basead.ui.BaseSplashTUView.4
            public AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseSplashTUView.this.o(true, 6);
            }
        });
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o(boolean z) {
        com.thinkup.basead.on.o oVar = this.o0n;
        if (oVar != null) {
            oVar.onDeeplinkCallback(z);
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o(int i, int i2) {
        super.o(i, i2);
        o((m) this.nm, true);
    }
}
